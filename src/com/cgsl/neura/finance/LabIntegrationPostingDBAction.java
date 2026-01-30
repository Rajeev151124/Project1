package com.cgsl.neura.finance;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.json.simple.parser.JSONParser;

import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.LabIntegrationResponseTbl;
import com.cgsl.neura.bean.PharStockIssueHeaderTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.dto.MaterialDTO;
import com.cgsl.neura.integration.LabIntegration;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.PropertiesCache;
import com.cgsl.neura.utility.Utility;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

public class LabIntegrationPostingDBAction extends DispatchAction{

	org.apache.log4j.Logger log	=	Logger.getLogger(LabIntegrationPostingDBAction.class);
	Utility util									=	Utility.getInstance();
	LabIntegrationPostingDAO dao									=	new LabIntegrationPostingDAO();
	PropertiesCache props = PropertiesCache.getInstance();
	LabIntegration labIntegration = new LabIntegration();
	
	public ActionForward searchBillReprint1(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		//log.info("-----: searchBillReprint1 Method :-----"+LoginUserInfo.getUserInfo(request));
		String fromDate1=request.getParameter("fromDate");
		String toDate1=request.getParameter("toDate");
		
		Date fromDate			=	null;
		Date toDate				=	null;
		String patId	=	"";
		SimpleDateFormat sdf1	=	new SimpleDateFormat(util.getDateFormat());
		if(fromDate1!=null && !fromDate1.equals("")){
			fromDate=util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1!=null && !toDate1.equals("")){
			toDate=util.convertStringToDateFormat(toDate1);
		}
		if(request.getParameter("patId")!=null && !request.getParameter("patId").equalsIgnoreCase("")){
			patId=request.getParameter("patId");
		}
		Collection<PharStockIssueHeaderTbl> list	=	new ArrayList<PharStockIssueHeaderTbl>();
		JQueryDataTableParamModel param 			= 	DataTablesParamUtility.getParam(request);
		String sEcho 								= 	param.sEcho;
		long pageNo									=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchBillReprint1(fromDate, toDate,patId, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();
		int iTotalRecords;
		int iTotalDisplayRecords; 
		JsonArray data 			= 	new JsonArray();
		iTotalRecords 			= 	ep.getPageCount();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse = 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			if(list!=null && list.size()>0){
				Iterator it = list.iterator();
				while(it.hasNext()){
					Object obj[] = (Object[])it.next();
					JsonArray row 	= 	new JsonArray();
					String patientId = obj[0].toString();
					
					if(obj.length>=1 && obj[0]!=null){
						row.add(new JsonPrimitive(obj[0].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(obj.length>=2 && obj[1]!=null){
						row.add(new JsonPrimitive(obj[1].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(obj.length>=3 && obj[2]!=null){
						row.add(new JsonPrimitive(obj[2].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					
					if(obj.length>=4 && obj[3]!=null){
						row.add(new JsonPrimitive(obj[3].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(obj.length>=5 && obj[4]!=null){
						row.add(new JsonPrimitive(obj[4].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					row.add(new JsonPrimitive(""));
					row.add(new JsonPrimitive(""));
					data.add(row);
				}
			}
		
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 	= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()) {
		    	return mapping.findForward("success1");
		    } else {
		    	return null;
		    }	
		} catch (JsonIOException e) {
			util.printStackTraceMessage(e);
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure1");
		}finally{
			if(list!=null && list.size()>0){
				list.clear();
			}
			sdf1=null;
			ep=null;
			fromDate1=null;
			toDate1=null;
		}
	}

	public ActionForward searchPreviousEncounter(ActionMapping mapping, ActionForm form, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		Collection<MaterialDTO> list = new ArrayList<MaterialDTO>();
		String patId = request.getParameter("patientId");

		JQueryDataTableParamModel param = DataTablesParamUtility.getParam(request);
		String sEcho = param.sEcho;
		long pageNo = 0;
		if (param.iDisplayStart == 0) {
			pageNo = 1;
		} else {
			pageNo = (param.iDisplayStart / param.iDisplayLength) + 1;
		}
		EntityWithPageCount ep = dao.searchPreviousEncounters(patId, pageNo, param.iDisplayLength, param.sSearch,
				param.iSortColumnIndex, param.sSortDirection, param.sEcho);
		list = ep.getObjects();// dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; // value will be set when code filters patient by keyword
		JsonArray data = new JsonArray(); // data that will be shown in the table
		iTotalRecords = ep.getPageCount();// list.size();
		iTotalDisplayRecords = ep.getPageCount();

		try {
			JsonObject jsonResponse = new JsonObject();
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
			int i = 1;
			for (MaterialDTO dto : list) {
				JsonArray row = new JsonArray();
				row.add(new JsonPrimitive(i));
				i++;
				// episode id
				row.add(new JsonPrimitive(dto.getLaboratoryMaterialId() != null ? dto.getLaboratoryMaterialId() : ""));

				// emp details first name
				row.add(new JsonPrimitive(dto.getMaterialServiceSpId() != null ? dto.getMaterialServiceSpId() : ""));

				// material description
				row.add(new JsonPrimitive(dto.getMaterialDesc() != null ? dto.getMaterialDesc() : ""));
				data.add(row);
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
			PrintWriter out = response.getWriter();
			out.flush();
			if (!response.isCommitted()) {
				return mapping.findForward("labIntegrationServices");
			} else {
				return null;
			}
		} catch (JsonIOException e) {
			log.error(e);
			util.printStackTraceMessage(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	public ActionForward labServicesReposting(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		log.info("method from reposting");
		HttpSession userSession			=	request.getSession(false);
		UserProfilesTbl user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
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
		final String orderId=request.getParameter("orderId");
		List<EpisodeServiceRenderedTbl> servicesForLabReposting = dao.getServicesForLabReposting(orderId);
		log.info(servicesForLabReposting);
		String locationcd = props.getProperty("lab_integration_location_code");
		String clientcd = props.getProperty("lab_integration_client_code");
		String urlString = props.getProperty("lab_integration_order_creation_url");
		String accessToken=labIntegration.getValidToken();
		String responseMessage="";
		String patientId = "";
		String titleName = null;
		String firstName = null;
		String lastName = null;
		String customerName = "";
		String gender = null;
		String dob = "";
		String mobile = null;
		String email = null;
		String consultingDr="";
		String hlmmrnno="";
		String hlmvisitno="";
		String hlmbillno="";
		LinkedHashMap<String, Object> jsonMap = new LinkedHashMap<>();
		List<LinkedHashMap<String, Object>> serviceListLoop = new ArrayList<>();
		for (EpisodeServiceRenderedTbl service : servicesForLabReposting) {
			LinkedHashMap<String, Object> service1 = new LinkedHashMap<>();
			String serviceCode = service.getMsMatServiceHeaderSpTbl() != null
					&& service.getMsMatServiceHeaderSpTbl().getLaboratoryMaterialId() != null
							? service.getMsMatServiceHeaderSpTbl().getLaboratoryMaterialId()
							: service.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
			String serviceName = service != null && service.getServiceAlias() != null ? service.getServiceAlias()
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
			//jsonMap.put("Service", serviceListLoop);
		}
		
		for (EpisodeServiceRenderedTbl esrt : servicesForLabReposting) {

			if (esrt.getPatientDetailsTbl() != null && esrt.getPatientDetailsTbl().getPatientId() != null) {
				patientId = esrt.getPatientDetailsTbl().getPatientId();
			}
			titleName = (esrt.getPatientDetailsTbl().getMasterTitleTbl() != null
					&& esrt.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc() != null
							? esrt.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc()
							: "");
			firstName = (esrt.getPatientDetailsTbl() != null && esrt.getPatientDetailsTbl().getFirstName() != null
					? esrt.getPatientDetailsTbl().getFirstName()
					: "");
			lastName = (esrt.getPatientDetailsTbl() != null && esrt.getPatientDetailsTbl().getLastName() != null
					? esrt.getPatientDetailsTbl().getLastName()
					: "");
			customerName = firstName.concat(" ").concat(lastName);
			gender = (esrt.getPatientDetailsTbl().getMasterGenderTbl() != null
					&& esrt.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc() != null
							? esrt.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()
							: "");
			if (esrt.getPatientDetailsTbl().getDob() != null) {
				SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd");
				dob = sdf1.format(esrt.getPatientDetailsTbl().getDob());
			} else {
				dob = null;
			}
			mobile = (esrt.getPatientDetailsTbl() != null && esrt.getPatientDetailsTbl().getMobile() != null
					? esrt.getPatientDetailsTbl().getMobile()
					: "");
			email = (esrt.getPatientDetailsTbl() != null && esrt.getPatientDetailsTbl().getEmail() != null
					? esrt.getPatientDetailsTbl().getEmail()
					: "");
			hlmmrnno = (esrt.getPatientDetailsTbl() != null && esrt.getPatientDetailsTbl().getPatientId() != null
					? esrt.getPatientDetailsTbl().getPatientId()
					: "");
			hlmvisitno = (esrt.getEpisodeDetailsTbl() != null && esrt.getEpisodeDetailsTbl().getEpisodeId() != null
					? esrt.getEpisodeDetailsTbl().getEpisodeId()
					: "");
			if (esrt != null && esrt.getEmpDetailsTblOnBehalfOrderBy() != null) {
				consultingDr = util.getDoctorFullName(esrt.getEmpDetailsTblOnBehalfOrderBy());
			}
			hlmbillno = (esrt.getOrderId() != null ? esrt.getOrderId() : "");
			break;
		}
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
				jsonMap.put("mobilePhone", mobile);
				jsonMap.put("emailid", email);
				jsonMap.put("channel", "");
				jsonMap.put("refdoctorname", consultingDr);
				jsonMap.put("refdoctormobileno", "");
				jsonMap.put("refdoctoremail", "");
				jsonMap.put("totalamount", "");
				jsonMap.put("discountamount", "");
				jsonMap.put("smpcolDt", "");
				jsonMap.put("comments", "");
				jsonMap.put("trfpdfurl", "");
				jsonMap.put("prescptionurl", "");
				jsonMap.put("hlmbillno", hlmbillno);
				jsonMap.put("Service", serviceListLoop);
				ObjectMapper mapper = new ObjectMapper();
				String jsonInputString = mapper.writeValueAsString(jsonMap);
				
				URL url = new URL(urlString);
				HttpURLConnection connection = (HttpURLConnection) url.openConnection();
				connection.setRequestMethod("POST");
				connection.setRequestProperty("User-Agent", "Mozilla");
				connection.setRequestProperty("Content-Type", "application/json");
				connection.setRequestProperty("Authorization", "Bearer " + accessToken);
				connection.setDoOutput(true);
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
				//serviceListLoop.clear();
				JSONParser parser = new JSONParser();
				org.json.simple.JSONObject jsonResponse = (org.json.simple.JSONObject) parser.parse(res.toString());
				String message = (String) jsonResponse.get("message");
				String slimsorderNo = (String) jsonResponse.get("slimsorderNo");
				Boolean status = (Boolean) jsonResponse.get("status");
				if(!slimsorderNo.startsWith("JIMS")) {
					responseMessage = "Bill Already Submitted";
				}
				else if (slimsorderNo != null && !slimsorderNo.isEmpty() && Boolean.TRUE.equals(status)) {
					List<LabIntegrationResponseTbl> batchList = new ArrayList<>();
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
					}
					List<LabIntegrationResponseTbl> saveBatch = labIntegration.saveBatch(batchList);
					labIntegration.updateEpisodeServiceRenderedBatch(saveBatch);
					responseMessage="Posted Successfully";
				}
		
		response.setContentType("application/json");
		//response.getWriter().print("{\"message\":"+responseMessage+"}");
		response.getWriter().print("{\"message\":\"" + responseMessage + "\"}");
	    PrintWriter out 				= 	response.getWriter();
	    out.flush();
		return mapping.findForward(null);
		
	}
	
}
