package com.cgsl.neura.integration;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.json.simple.JSONArray;
import org.apache.log4j.Logger;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.json.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.LabIntegrationResponseTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.PaymentDetailsTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.finance.PaymentDBAction;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.PropertiesCache;
import com.cgsl.neura.utility.Utility;
import com.fasterxml.jackson.databind.ObjectMapper;


public class LabIntegration {
	org.apache.log4j.Logger log	=	Logger.getLogger(LabIntegration.class);
	Utility util 				= 	Utility.getInstance();
	PropertiesCache props = PropertiesCache.getInstance();

	public String getValidToken() {
		HttpURLConnection connection = null;
		try {
			String urlString = props.getProperty("lab_integration_auth_url");
			String username = props.getProperty("lab_integration_auth_username");
			String password = props.getProperty("lab_integration_auth_password");

			if (urlString == null || username == null || password == null) {
				log.error("Missing authentication configuration.");
				return null;
			}

			URL url = new URL(urlString);
			connection = (HttpURLConnection) url.openConnection();
			connection.setRequestMethod("POST");
			connection.setDoOutput(true);
			//connection.setConnectTimeout(2000); // 5 sec timeout
			//connection.setReadTimeout(2000);
			connection.setRequestProperty("User-Agent", "Mozilla/5.0");
			connection.setRequestProperty("Content-Type", "application/json");

			JSONObject jsonRequest = new JSONObject();
			jsonRequest.put("username", username);
			jsonRequest.put("password", password);

			try (OutputStream os = connection.getOutputStream()) {
				byte[] input = jsonRequest.toString().getBytes(StandardCharsets.UTF_8);
				os.write(input);
			}

			int statusCode = connection.getResponseCode();
			InputStream is = (statusCode == HttpURLConnection.HTTP_OK) ? connection.getInputStream()
					: connection.getErrorStream();

			StringBuilder responseBuilder = new StringBuilder();
			try (BufferedReader reader = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {
				String line;
				while ((line = reader.readLine()) != null) {
					responseBuilder.append(line);
				}
			}

			JSONObject jsonResponse = new JSONObject(responseBuilder.toString());
			String token = jsonResponse.optString("token", null);

			if (token != null) {
				log.info("Access token retrieved successfully.");
			} else {
				log.warn("Token not found in the response.");
			}

			return token;

		} catch (Exception e) {
			log.error("Error while fetching access token: ", e);
			return null;
		} finally {
			if (connection != null) {
				connection.disconnect();
			}
		}
	}

	public List<Integer> sendServiceRegistartionData(UserProfilesTbl user, PaymentDetailsTbl pbean, ArrayList serviceList,
			Map<String, List<EpisodeServiceRenderedTbl>> groupedServices) {
		List<Integer> postedServiceRenderedIds = new ArrayList<>();
		Utility util = Utility.getInstance();
		String genBy = user.getUserName() + "-";
		String userBy = "";
		if (user.getEmpDetailsTbl() != null && user.getEmpDetailsTbl().getMasterTitleTbl() != null) {
			genBy = genBy + user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
		}
		if (user.getEmpDetailsTbl() != null && user.getEmpDetailsTbl().getFirstName() != null) {
			genBy = genBy + " " + user.getEmpDetailsTbl().getFirstName();
			userBy = user.getEmpDetailsTbl().getFirstName();
		}
		if (user.getEmpDetailsTbl() != null && user.getEmpDetailsTbl().getMiddleName() != null) {
			genBy = genBy + " " + user.getEmpDetailsTbl().getMiddleName();
		}
		if (user.getEmpDetailsTbl() != null && user.getEmpDetailsTbl().getLastName() != null) {
			genBy = genBy + " " + user.getEmpDetailsTbl().getLastName();
			userBy = userBy + " " + user.getEmpDetailsTbl().getFirstName();
		}
		// final String locationcd = "MMH0039";
		// final String clientcd = "REF99375";
		String locationcd = props.getProperty("lab_integration_location_code");
		String clientcd = props.getProperty("lab_integration_client_code");
		String response = null;
		try {
			String accessToken = getValidToken();
			String urlString = props.getProperty("lab_integration_order_creation_url");

			LinkedHashMap<String, Object> jsonMap = new LinkedHashMap<>();
			List<LinkedHashMap<String, Object>> serviceListLoop = new ArrayList<>();
			for (Map.Entry<String, List<EpisodeServiceRenderedTbl>> entry : groupedServices.entrySet()) {
				URL url = new URL(urlString);
				HttpURLConnection connection = (HttpURLConnection) url.openConnection();
				connection.setRequestMethod("POST");
				connection.setRequestProperty("User-Agent", "Mozilla");
				connection.setRequestProperty("Content-Type", "application/json");
				connection.setRequestProperty("Authorization", "Bearer " + accessToken);
				connection.setDoOutput(true);
				String customerName = "";
				String dob = "";
				String gender = null;
				String titleName = null;
				String firstName = null;
				String lastName = null;
				String mobile = null;
				String email = null;

				String patientId = "";
				if (pbean.getPatientDetailsTbl().getPatientId() != null
						&& !pbean.getPatientDetailsTbl().getPatientId().equals("")) {
					patientId = pbean.getPatientDetailsTbl().getPatientId();
				}
				if (patientId != null) {
					PatientDetailsTbl patDetailsTbl = (PatientDetailsTbl) util.getObject("PatientDetailsTbl",
							"patientId", patientId, 0, 0l);
					if (patDetailsTbl != null) {

						titleName = (patDetailsTbl.getMasterTitleTbl() != null
								&& patDetailsTbl.getMasterTitleTbl().getTitleDesc() != null
										? patDetailsTbl.getMasterTitleTbl().getTitleDesc()
										: "");
						firstName = (patDetailsTbl != null && patDetailsTbl.getFirstName() != null
								? patDetailsTbl.getFirstName()
								: "");
						lastName = (patDetailsTbl != null && patDetailsTbl.getLastName() != null
								? patDetailsTbl.getLastName()
								: "");
						customerName = firstName.concat(" ").concat(lastName);
						gender = (patDetailsTbl.getMasterGenderTbl() != null
								&& patDetailsTbl.getMasterGenderTbl().getGenderDesc() != null
										? patDetailsTbl.getMasterGenderTbl().getGenderDesc()
										: "");
						if (patDetailsTbl.getDob() != null) {
							SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd");
							dob = sdf1.format(patDetailsTbl.getDob());
						} else {
							dob = null;
						}
						mobile = (patDetailsTbl != null && patDetailsTbl.getMobile() != null ? patDetailsTbl.getMobile()
								: "");
						email = (patDetailsTbl != null && patDetailsTbl.getEmail() != null ? patDetailsTbl.getEmail()
								: "");
					}
				}
				String hlmmrnno = (pbean.getPatientDetailsTbl() != null
						&& pbean.getPatientDetailsTbl().getPatientId() != null
								? pbean.getPatientDetailsTbl().getPatientId()
								: "");
				String hlmvisitno = (pbean.getEpisodeDetailsTbl() != null
						&& pbean.getEpisodeDetailsTbl().getEpisodeId() != null
								? pbean.getEpisodeDetailsTbl().getEpisodeId()
								: "");
				String mobilePhone = (pbean.getPatientDetailsTbl() != null
						&& pbean.getPatientDetailsTbl().getMobile() != null ? pbean.getPatientDetailsTbl().getMobile()
								: "");
				String emailid = (pbean.getPatientDetailsTbl() != null
						&& pbean.getPatientDetailsTbl().getEmail() != null ? pbean.getPatientDetailsTbl().getEmail()
								: "");
				String consultingDr= (pbean!=null && pbean.getConsultingDr()!=null ? pbean.getConsultingDr() :"");
					
				jsonMap.put("locationcd", locationcd);
				jsonMap.put("clientcd", clientcd);
				jsonMap.put("hlmmrnno", hlmmrnno);
				jsonMap.put("hlmvisitno", hlmvisitno);
				jsonMap.put("title", titleName);
				jsonMap.put("customername", customerName);
				jsonMap.put("dob", dob);
				jsonMap.put("gender", gender);
				jsonMap.put("street1", "");
				jsonMap.put("street2", "");
				jsonMap.put("citycode", "");
				jsonMap.put("statecode", "");
				jsonMap.put("countrycode", "");
				jsonMap.put("mobilePhone", mobilePhone);
				jsonMap.put("emailid", emailid);
				jsonMap.put("channel", "");
				jsonMap.put("refdoctorname", consultingDr);
				jsonMap.put("refdoctormobileno", "");
				jsonMap.put("refdoctoremail", "");
				String hlmbillno = entry.getKey();
				List<EpisodeServiceRenderedTbl> services = entry.getValue();
				jsonMap.put("hlmbillno", hlmbillno);
				log.info("Order ID: " + hlmbillno);

				for (EpisodeServiceRenderedTbl service : services) {
					LinkedHashMap<String, Object> service1 = new LinkedHashMap<>();
					String serviceCode = service.getMsMatServiceHeaderSpTbl() != null
							&& service.getMsMatServiceHeaderSpTbl().getLaboratoryMaterialId() != null
									? service.getMsMatServiceHeaderSpTbl().getLaboratoryMaterialId()
									: service.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
					String serviceName = service != null && service.getServiceAlias() != null
							? service.getServiceAlias()
							: service.getMsMatServiceHeaderSpTbl().getMaterialDesc();
					service1.put("Servicecode", serviceCode);
					service1.put("ServiceName", serviceName);
					service1.put("ServicePrice", "");
					service1.put("barcodeno", "");
					serviceListLoop.add(service1);
					jsonMap.put("Service", serviceListLoop);
				}
				jsonMap.put("totalamount", "");
				jsonMap.put("discountamount", "");
				jsonMap.put("smpcolDt", "");
				jsonMap.put("comments", "");
				jsonMap.put("trfpdfurl", "");
				jsonMap.put("prescptionurl", "");

				ObjectMapper mapper = new ObjectMapper();
				String jsonInputString = mapper.writeValueAsString(jsonMap);

				try (OutputStream os = connection.getOutputStream()) {
					byte[] input = jsonInputString.getBytes(StandardCharsets.UTF_8);
					os.write(input, 0, input.length);
				}

				int responseCode = connection.getResponseCode();
				log.info("Response Code: " + responseCode);

				BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
				String inputLine;
				StringBuffer res = new StringBuffer();

				while ((inputLine = in.readLine()) != null) {
					res.append(inputLine);
				}
				in.close();

				log.info("Response: " + res.toString());
				response = res.toString();
				serviceListLoop.clear();
				JSONParser parser = new JSONParser();
				org.json.simple.JSONObject jsonResponse = (org.json.simple.JSONObject) parser.parse(response);
				log.info("Parsed Response: " + jsonResponse);
				String message = (String) jsonResponse.get("message");
				String slimsorderNo = (String) jsonResponse.get("slimsorderNo");
				Boolean status = (Boolean) jsonResponse.get("status");
				if (slimsorderNo != null && !slimsorderNo.isEmpty() && Boolean.TRUE.equals(status)) {
					List<LabIntegrationResponseTbl> batchList = new ArrayList<>();
					prepareServicesForLabIntegration(serviceListLoop, services);
					prepareLabIntegrationResponseTbl(postedServiceRenderedIds, genBy, locationcd, clientcd,
							serviceListLoop, customerName, dob, gender, hlmmrnno, hlmvisitno, mobilePhone, emailid,
							consultingDr, hlmbillno, message, slimsorderNo, status, batchList);
					List<LabIntegrationResponseTbl> saveBatch = saveBatch(batchList);
					updateEpisodeServiceRenderedBatch(saveBatch);
				}
				
				serviceListLoop.clear();
				response = jsonResponse.toString();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return postedServiceRenderedIds;

	}

	private void prepareServicesForLabIntegration(List<LinkedHashMap<String, Object>> serviceListLoop,
			List<EpisodeServiceRenderedTbl> services) {
		for (EpisodeServiceRenderedTbl service : services) {
			LinkedHashMap<String, Object> service1 = new LinkedHashMap<>();
			String serviceCode = service.getMsMatServiceHeaderSpTbl() != null
					&& service.getMsMatServiceHeaderSpTbl().getLaboratoryMaterialId() != null
							? service.getMsMatServiceHeaderSpTbl().getLaboratoryMaterialId()
							: service.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
			String serviceName = service != null && service.getServiceAlias() != null
					? service.getServiceAlias()
					: service.getMsMatServiceHeaderSpTbl().getMaterialDesc();
					Integer serviceRenderedId = service != null && service.getServiceRenderedId() != null
							? service.getServiceRenderedId()
							: null;
			service1.put("Servicecode", serviceCode);
			service1.put("ServiceName", serviceName);
			service1.put("ServicePrice", "");
			service1.put("barcodeno", "");
			service1.put("ServiceRenderedId", serviceRenderedId);
			serviceListLoop.add(service1);
		}
	}

	private void prepareLabIntegrationResponseTbl(List<Integer> postedServiceRenderedIds, String genBy,
			String locationcd, String clientcd, List<LinkedHashMap<String, Object>> serviceListLoop,
			String customerName, String dob, String gender, String hlmmrnno, String hlmvisitno, String mobilePhone,
			String emailid, String consultingDr, String hlmbillno, String message, String slimsorderNo, Boolean status,
			List<LabIntegrationResponseTbl> batchList) {
		for (LinkedHashMap<String, Object> serviceItemLoop : serviceListLoop) {
			LabIntegrationResponseTbl labIntegrationResponseTbl = new LabIntegrationResponseTbl();
			labIntegrationResponseTbl.setSlimsOrderNo(slimsorderNo);
			labIntegrationResponseTbl.setStatus(status);
			labIntegrationResponseTbl.setMessage(message);
			labIntegrationResponseTbl.setPatientId(hlmmrnno);
			labIntegrationResponseTbl.setBillNo(hlmbillno);
			labIntegrationResponseTbl.setVisitNo(hlmvisitno);
			labIntegrationResponseTbl.setCustomerName(customerName);
			labIntegrationResponseTbl.setDob(dob);
			labIntegrationResponseTbl.setGender(gender);
			labIntegrationResponseTbl.setMobile(mobilePhone);
			labIntegrationResponseTbl.setEmail(emailid);
			labIntegrationResponseTbl.setServiceCode((String) serviceItemLoop.get("Servicecode"));
			labIntegrationResponseTbl.setServiceName((String) serviceItemLoop.get("ServiceName"));
			labIntegrationResponseTbl.setServiceRenderedId((Integer) serviceItemLoop.get("ServiceRenderedId"));
			labIntegrationResponseTbl.setConsultingDr(consultingDr);
			labIntegrationResponseTbl.setLocationCode(locationcd);
			labIntegrationResponseTbl.setClientCode(clientcd);
			labIntegrationResponseTbl.setGeneratedBy(genBy);
			LocalDate localDate = LocalDate.now();
			Date sqlDate = java.sql.Date.valueOf(localDate);
			labIntegrationResponseTbl.setGeneratedDate(sqlDate);
			LocalDateTime now = LocalDateTime.now();
			Date timestamp = java.sql.Timestamp.valueOf(now);
			labIntegrationResponseTbl.setGeneratedTime(timestamp);
			batchList.add(labIntegrationResponseTbl);
			//util.save(labIntegrationResponseTbl);
			postedServiceRenderedIds.add(labIntegrationResponseTbl.getServiceRenderedId());
		}
	}
	public String fetchOrderStatus(String hlmbillno,String serviceCd) {
		
		String apiUrl=props.getProperty("lab_integration_order_status_url");
		String queryParams = String.format("?hlmbillno=%s&ServiceCd=%s", hlmbillno, serviceCd);
		String fullUrl = apiUrl + queryParams;
		try {
			String accessToken =getValidToken();
			URL url = new URL(fullUrl);
			HttpURLConnection connection = (HttpURLConnection) url.openConnection();
			connection.setRequestMethod("GET");
			connection.setRequestProperty("Accept", "application/json");
			connection.setRequestProperty("Authorization", "Bearer " + accessToken);
			int statusCode = connection.getResponseCode();
			BufferedReader reader = new BufferedReader(new InputStreamReader(
                    statusCode == 200 ? connection.getInputStream() : connection.getErrorStream()
            ));
			StringBuilder responseBuilder = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                responseBuilder.append(line);
            }
            reader.close();
            if (statusCode == 200) {
            	JSONParser parser = new JSONParser();
            	JSONObject data = new JSONObject(responseBuilder.toString());

                JSONObject jsonResponse = new JSONObject();
                jsonResponse.put("code", 200);
                jsonResponse.put("message", "success");
                jsonResponse.put("hlmmrnno", data.optString("hlmmrnno", "UMR1831971"));
                jsonResponse.put("hlmbillno", data.optString("hlmbillno", hlmbillno));
                jsonResponse.put("ServiceCd", data.optString("ServiceCd", serviceCd));
                jsonResponse.put("ServiceName", data.optString("ServiceName", "Complete Urine Examination (CUE)"));
                jsonResponse.put("ServiceStatus", data.optString("ServiceStatus", "Bill Done"));
                jsonResponse.put("status", true);
                return jsonResponse.toString();
            }
            else {
                JSONObject errorResponse = new JSONObject();
                errorResponse.put("code", 401);
                errorResponse.put("message", "status fetching failed");
                errorResponse.put("status", false);
                return errorResponse.toString();
            }
		} catch (Exception e) {
			JSONObject errorResponse = new JSONObject();
            errorResponse.put("code", 500);
            errorResponse.put("message", "Exception: " + e.getMessage());
            errorResponse.put("status", false);
            return errorResponse.toString();
//			e.printStackTrace();
		}
	}

	public String sendServiceDataForIp(UserProfilesTbl user, HttpServletRequest request,
			Map<String, List<EpisodeServiceRenderedTbl>> groupedServices) {
		Utility util = Utility.getInstance();
		String genBy = user.getUserName() + "-";
		String userBy = "";
		if (user.getEmpDetailsTbl() != null && user.getEmpDetailsTbl().getMasterTitleTbl() != null) {
			genBy = genBy + user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
		}
		if (user.getEmpDetailsTbl() != null && user.getEmpDetailsTbl().getFirstName() != null) {
			genBy = genBy + " " + user.getEmpDetailsTbl().getFirstName();
			userBy = user.getEmpDetailsTbl().getFirstName();
		}
		if (user.getEmpDetailsTbl() != null && user.getEmpDetailsTbl().getMiddleName() != null) {
			genBy = genBy + " " + user.getEmpDetailsTbl().getMiddleName();
		}
		if (user.getEmpDetailsTbl() != null && user.getEmpDetailsTbl().getLastName() != null) {
			genBy = genBy + " " + user.getEmpDetailsTbl().getLastName();
			userBy = userBy + " " + user.getEmpDetailsTbl().getFirstName();
		}

		String locationcd = props.getProperty("lab_integration_location_code");
		String clientcd = props.getProperty("lab_integration_client_code");
		String response = null;
		try {
			String accessToken = getValidToken();
			String urlString = props.getProperty("lab_integration_order_creation_url");
			LinkedHashMap<String, Object> jsonMap = new LinkedHashMap<>();
			List<LinkedHashMap<String, Object>> serviceListLoop = new ArrayList<>();
			for (Map.Entry<String, List<EpisodeServiceRenderedTbl>> entry : groupedServices.entrySet()) {
				URL url = new URL(urlString);
				HttpURLConnection connection = (HttpURLConnection) url.openConnection();
				connection.setRequestMethod("POST");
				connection.setRequestProperty("User-Agent", "Mozilla");
				connection.setRequestProperty("Content-Type", "application/json");
				connection.setRequestProperty("Authorization", "Bearer " + accessToken);
				;
				connection.setDoOutput(true);

				String titleName = null;
				String firstName = null;
				String lastName = null;
				String middleName = null;
				String gender = null;
				String dob1 = null;
				String mobile = null;
				String email = null;
				String hlmmrnno = "";
				String customerName = "";
				String dob = "";

				String patientId = "";
				if (request.getParameter("patientId") != null && !request.getParameter("patientId").equals("")) {
					patientId = request.getParameter("patientId");
				}

				if (patientId != null) {
					PatientDetailsTbl patDetailsTbl = (PatientDetailsTbl) util.getObject("PatientDetailsTbl",
							"patientId", patientId, 0, 0l);
					if (patDetailsTbl != null) {

						if (patDetailsTbl.getMasterGenderTbl().getGenderDesc() != null) {
							gender = patDetailsTbl.getMasterGenderTbl().getGenderDesc();

						} else {
							gender = "";
						}
						if (patDetailsTbl.getDob() != null) {
							SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

							dob1 = sdf.format(patDetailsTbl.getDob());

						} else {
							dob1 = null;
						}
						if (patDetailsTbl.getMobile() != null) {
							mobile = patDetailsTbl.getMobile();
						} else {
							mobile = "";
						}
						if (patDetailsTbl.getEmail() != null) {
							email = patDetailsTbl.getEmail();
						} else {
							email = "";
						}
						hlmmrnno = (patDetailsTbl != null && patDetailsTbl.getPatientId() != null
								? patDetailsTbl.getPatientId()
								: "");
						titleName = (patDetailsTbl.getMasterTitleTbl() != null
								&& patDetailsTbl.getMasterTitleTbl().getTitleDesc() != null
										? patDetailsTbl.getMasterTitleTbl().getTitleDesc()
										: "");
						firstName = (patDetailsTbl != null && patDetailsTbl.getFirstName() != null
								? patDetailsTbl.getFirstName()
								: "");
						lastName = (patDetailsTbl != null && patDetailsTbl.getLastName() != null
								? patDetailsTbl.getLastName()
								: "");
						customerName = firstName.concat(" ").concat(lastName);
						if (patDetailsTbl.getDob() != null) {
							SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd");
							dob = sdf1.format(patDetailsTbl.getDob());
						} else {
							dob = null;
						}
						mobile = (patDetailsTbl != null && patDetailsTbl.getMobile() != null ? patDetailsTbl.getMobile()
								: "");
						email = (patDetailsTbl != null && patDetailsTbl.getEmail() != null ? patDetailsTbl.getEmail()
								: "");
					}
				}
				String hlmvisitno = "";
				if (request.getParameter("episodeId") != null && !request.getParameter("episodeId").equals("")) {
					hlmvisitno = request.getParameter("episodeId");
				}
				jsonMap.put("locationcd", locationcd);
				jsonMap.put("clientcd", clientcd);
				jsonMap.put("hlmmrnno", hlmmrnno);
				String hlmbillno = entry.getKey();
				List<EpisodeServiceRenderedTbl> services = entry.getValue();
				jsonMap.put("hlmbillno", hlmbillno);
				jsonMap.put("hlmvisitno", hlmvisitno);
				jsonMap.put("title", titleName);
				jsonMap.put("customername", customerName);
				jsonMap.put("dob", dob);
				jsonMap.put("gender", gender);
				jsonMap.put("street1", "");
				jsonMap.put("street2", "");
				jsonMap.put("citycode", "");
				jsonMap.put("statecode", "");
				jsonMap.put("countrycode", "");
				jsonMap.put("mobilePhone", mobile);
				jsonMap.put("emailid", email);
				jsonMap.put("channel", "");
				jsonMap.put("refdoctorname", "");
				jsonMap.put("refdoctormobileno", "");
				jsonMap.put("refdoctoremail", "");

				for (EpisodeServiceRenderedTbl service : services) {
					LinkedHashMap<String, Object> service1 = new LinkedHashMap<>();
					String serviceCode = service.getMsMatServiceHeaderSpTbl() != null
							&& service.getMsMatServiceHeaderSpTbl().getLaboratoryMaterialId() != null
									? service.getMsMatServiceHeaderSpTbl().getLaboratoryMaterialId()
									: service.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
					String serviceName = service != null && service.getServiceAlias() != null
							? service.getServiceAlias()
							: service.getMsMatServiceHeaderSpTbl().getMaterialDesc();
					service1.put("Servicecode", serviceCode);
					service1.put("ServiceName", serviceName);
					service1.put("ServicePrice", "");
					service1.put("barcodeno", "");
					serviceListLoop.add(service1);
					jsonMap.put("Service", serviceListLoop);
				}

				jsonMap.put("totalamount", "");
				jsonMap.put("discountamount", "");
				jsonMap.put("smpcolDt", "");
				jsonMap.put("comments", "");
				jsonMap.put("trfpdfurl", "");
				jsonMap.put("prescptionurl", "");

				ObjectMapper mapper = new ObjectMapper();
				String jsonInputString = mapper.writeValueAsString(jsonMap);
				try (OutputStream os = connection.getOutputStream()) {
					byte[] input = jsonInputString.getBytes(StandardCharsets.UTF_8);
					os.write(input, 0, input.length);
				}

				int responseCode = connection.getResponseCode();
				log.info("Response Code: " + responseCode);
				BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
				String inputLine;
				StringBuffer res = new StringBuffer();

				while ((inputLine = in.readLine()) != null) {
					res.append(inputLine);
				}
				in.close();

				log.info("Response: " + res.toString());
				response = res.toString();

				JSONParser parser = new JSONParser();
				org.json.simple.JSONObject jsonResponse = (org.json.simple.JSONObject) parser.parse(response);
				log.info("Parsed Response: " + jsonResponse);
				String message = (String) jsonResponse.get("message");
				String slimsorderNo = (String) jsonResponse.get("slimsorderNo");
				Boolean status = (Boolean) jsonResponse.get("status");
				if (slimsorderNo != null && !slimsorderNo.isEmpty() && Boolean.TRUE.equals(status)) {
					for (LinkedHashMap<String, Object> serviceItemLoop : serviceListLoop) {
						LabIntegrationResponseTbl labIntegrationResponseTbl = new LabIntegrationResponseTbl();
						labIntegrationResponseTbl.setSlimsOrderNo(slimsorderNo);
						labIntegrationResponseTbl.setStatus(status);
						labIntegrationResponseTbl.setMessage(message);
						labIntegrationResponseTbl.setPatientId(hlmmrnno);
						labIntegrationResponseTbl.setBillNo(hlmbillno);
						labIntegrationResponseTbl.setVisitNo(hlmvisitno);
						labIntegrationResponseTbl.setCustomerName(customerName);
						labIntegrationResponseTbl.setDob(dob);
						labIntegrationResponseTbl.setGender(gender);
						labIntegrationResponseTbl.setMobile(mobile);
						labIntegrationResponseTbl.setEmail(email);
						labIntegrationResponseTbl.setServiceCode((String) serviceItemLoop.get("Servicecode"));
						labIntegrationResponseTbl.setServiceName((String) serviceItemLoop.get("ServiceName"));
						labIntegrationResponseTbl.setLocationCode(locationcd);
						labIntegrationResponseTbl.setClientCode(clientcd);
						labIntegrationResponseTbl.setGeneratedBy(genBy);
						LocalDate localDate = LocalDate.now();
						Date sqlDate = java.sql.Date.valueOf(localDate);
						labIntegrationResponseTbl.setGeneratedDate(sqlDate);
						LocalDateTime now = LocalDateTime.now();
						Date timestamp = java.sql.Timestamp.valueOf(now);
						labIntegrationResponseTbl.setGeneratedTime(timestamp);
						util.save(labIntegrationResponseTbl);
					}
				}
				serviceListLoop.clear();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return response;

	}
	
	public List<LabIntegrationResponseTbl> saveBatch(List<LabIntegrationResponseTbl> responses) {
	    Session session = HibernateUtil.getSessionFactory().openSession();
	    Transaction tx = session.beginTransaction();
	    List<LabIntegrationResponseTbl> savedEntities = new ArrayList<>();
	    int batchSize = 50; // You can tune this based on performance
	    for (int i = 0; i < responses.size(); i++) {
	    	 LabIntegrationResponseTbl entity = responses.get(i);
	    	session.save(entity);
	    	savedEntities.add(entity);
	        if (i % batchSize == 0 && i > 0) {
	            session.flush();
	            session.clear();
	        }
	    }

	    tx.commit();
	    session.close();
	    return savedEntities;
	}
	
	public void updateEpisodeServiceRenderedBatch(List<LabIntegrationResponseTbl> savedEntities) {
	    Session session = HibernateUtil.getSessionFactory().openSession();
	    Transaction tx = session.beginTransaction();

	    int batchSize = 50;

	    for (int i = 0; i < savedEntities.size(); i++) {
	        LabIntegrationResponseTbl entity = savedEntities.get(i);
	        Integer serviceRenderedId = entity.getServiceRenderedId();
	        Long labIntegrationId = entity.getExtLabId();

	        // Load and update
	        EpisodeServiceRenderedTbl episodeServiceRenderedTbl = (EpisodeServiceRenderedTbl) session.get(EpisodeServiceRenderedTbl.class, serviceRenderedId);
	        if (episodeServiceRenderedTbl != null) {
	        	episodeServiceRenderedTbl.setServiceAvail((byte)1);
	        	episodeServiceRenderedTbl.setConfirmedQty(1);
	        	episodeServiceRenderedTbl.setExtLabId(labIntegrationId);
	            session.update(episodeServiceRenderedTbl);
	        }

	        if (i % batchSize == 0 && i > 0) {
	            session.flush();
	            session.clear();
	        }
	    }

	    tx.commit();
	    session.close();
	}

}
