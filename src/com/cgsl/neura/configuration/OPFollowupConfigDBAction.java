package com.cgsl.neura.configuration;

import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.lang3.StringUtils;
import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.util.TokenProcessor;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.bean.MasterFollowupTypeTbl;
import com.cgsl.neura.bean.MasterLocationTbl;
import com.cgsl.neura.bean.MasterServiceEntityTbl;
import com.cgsl.neura.bean.OPFollowupConfigTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.lowagie.text.pdf.hyphenation.TernaryTree.Iterator;

public class OPFollowupConfigDBAction extends DispatchAction {

	org.apache.log4j.Logger log = Logger.getLogger(OPFollowupConfigDBAction.class);
	// ArrayList all = new ArrayList();
	OPFollowupConfigDAO dao = new OPFollowupConfigDAO();
	Utility util = Utility.getInstance();
	SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

	public ActionForward save(ActionMapping mapping, ActionForm form, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		int department = 0;
		long doctor = 0l;
		TokenProcessor tp = TokenProcessor.getInstance();
		boolean flag = true; /// need to change it to false
		try {
			if (tp.isTokenValid(request, true)) {
				OPFollowupConfigTbl bean = (OPFollowupConfigTbl) form;
				// OPFollowupConfigTbl bean1 = new OPFollowupConfigTbl();
				MasterServiceEntityTbl ser = null;
				MasterLocationTbl loc = null;
				MasterDepartmentTbl dept = null;
				EmpDetailsTbl emp = null;
				MasterFollowupTypeTbl followuptype = null;
				HttpSession session = request.getSession(false);
				UserProfilesTbl user = (UserProfilesTbl) session.getAttribute("LoginDetails");
				String genBy = util.getDoctorFullName(user.getEmpDetailsTbl());
				long serverTime = System.currentTimeMillis(); // Get current server time.
				java.util.Date resultdate = new java.util.Date(serverTime);
				bean.setGeneratedDateTime(resultdate);
				bean.setGeneratedBy(genBy);
				bean.setUpdatedBy(null);
				bean.setUpdatedDateTime(null);
				if (StringUtils.isNotBlank(request.getParameter("serviceEntityId"))) {
					ser = new MasterServiceEntityTbl();
					ser.setServiceEntityId(Integer.parseInt(request.getParameter("serviceEntityId")));
					bean.setMasterServiceEntityTbl(ser);
				}
				if (StringUtils.isNotBlank(request.getParameter("locationId"))) {
					loc = new MasterLocationTbl();
					loc.setLocationId(Integer.parseInt(request.getParameter("locationId")));
					bean.setMasterLocationTbl(loc);
				}
				if (StringUtils.isNotBlank(request.getParameter("followupType"))) {
					followuptype = new MasterFollowupTypeTbl();
					followuptype.setOpFollowupTypeId(Integer.parseInt(request.getParameter("followupType")));
					bean.setMasterFollowupTypeTbl(followuptype);
				}
				if (StringUtils.isNotBlank(request.getParameter("speciality"))) {
					dept = new MasterDepartmentTbl();
					dept.setDeptId(Integer.parseInt(request.getParameter("speciality")));
					bean.setMasterDepartmentTbl(dept);
				}
				if (StringUtils.isNotBlank(request.getParameter("practitioner"))) {
					emp = new EmpDetailsTbl();
					emp.setEmployeeId(Long.parseLong(request.getParameter("practitioner")));
					bean.setEmpDetailsTbl(emp);
				}
				if (StringUtils.isNotBlank(request.getParameter("discount"))) {
					bean.setDiscountPercentage(Integer.parseInt(request.getParameter("discount")));
				}
				if (StringUtils.isNotBlank(request.getParameter("validity"))) {
					bean.setValidity(Integer.parseInt(request.getParameter("validity")));
				}
				if (StringUtils.isNotBlank(request.getParameter("noOfVisits"))) {
					bean.setNumberOfVisits(Integer.parseInt(request.getParameter("noOfVisits")));
				}
				if (StringUtils.isNotBlank(request.getParameter("discount"))) {
					bean.setDiscountPercentage(Integer.parseInt(request.getParameter("discount")));
				}
				if (StringUtils.isNotBlank(request.getParameter("configStatus"))) {
					if (request.getParameter("configStatus").equals("1")) {
						bean.setStatus((byte) 1);
					} else {
						bean.setStatus((byte) 0);
					}
				}

				// Check if the configuration already exists with the same doctor, specialty,
				// and service group
				if (checkDuplicateConfiguration(bean)) {
					request.setAttribute("OPfollowupConfigurationStatus",
							"OP followup Configuration already exists for this combination.");
				} else {
					// No duplicate found, proceed with saving

					makeNullForSpecialyandEmpWhenServiceGroupCase(bean);
					makeNullForSpecialyandEmpWhenSpecility(bean);
					boolean saveflag = util.save(bean);

					if (saveflag) {
						request.setAttribute("OPfollowupConfigurationStatus",
								"OP followup Configuration saved successfully");
					} else {
						request.setAttribute("OPfollowupConfigurationStatus",
								"Failed to create OP followup Configuration");
					}
				} /*
					 * else { request.setAttribute("status",
					 * "OP followup Configuration Already Exist"); }
					 */
			} else {
				request.setAttribute("status", "resubmit");
				return mapping.findForward("reSubmit");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}

	private void makeNullForSpecialyandEmpWhenServiceGroupCase(OPFollowupConfigTbl bean) {
		if (bean.getMasterFollowupTypeTbl().getOpFollowupTypeId() == 1001) {//service group desn't have below details, so making it to null
			bean.setMasterDepartmentTbl(null);
			bean.setEmpDetailsTbl(null);
		}
	}
	private void makeNullForSpecialyandEmpWhenSpecility(OPFollowupConfigTbl bean) {
		if (bean.getMasterFollowupTypeTbl().getOpFollowupTypeId() == 1002) {// Specility
			//bean.setMasterDepartmentTbl(null);
			bean.setEmpDetailsTbl(null);
		}
	}


	private boolean checkDuplicateConfiguration(OPFollowupConfigTbl bean) {
		boolean exists = false;
		try {
			if (bean.getMasterFollowupTypeTbl() != null) {
				String query = "SELECT count(*) FROM OPFollowupConfigTbl config ";
				if (bean.getMasterFollowupTypeTbl().getOpFollowupTypeId().intValue() == 1001) { // service group
					query = query + "where config.masterFollowupTypeTbl.opFollowupTypeId = '1001'";
				}
				if (bean.getMasterFollowupTypeTbl().getOpFollowupTypeId().intValue() == 1002) { // speciality
					query = query
							+ "where config.masterFollowupTypeTbl.opFollowupTypeId = '1002' and config.masterDepartmentTbl.deptId = "
							+ bean.getMasterDepartmentTbl().getDeptId();
				}
				if (bean.getMasterFollowupTypeTbl().getOpFollowupTypeId().intValue() == 1003) { // doctor
					query = query + "where config.masterDepartmentTbl.deptId = "
							+ bean.getMasterDepartmentTbl().getDeptId() + "and config.empDetailsTbl.employeeId ="
							+ bean.getEmpDetailsTbl().getEmployeeId();
				}

				Session session = HibernateUtil.getSessionFactory().openSession();
				session.beginTransaction();
				// Create a query using Hibernate or JPA to fetch the count of matching records
				Query hqlQuery = session.createQuery(query);
				// hqlQuery.setParameter("doctorId", bean.getEmpDetailsTbl().getEmployeeId());
				// hqlQuery.setParameter("specialtyId",
				// bean.getMasterDepartmentTbl().getDeptId());
				// hqlQuery.setParameter("serviceGroupId",
				// bean.getMasterServiceEntityTbl().getServiceEntityId());

				Long count = (Long) hqlQuery.uniqueResult();

				if (count != null && count > 0) {
					exists = true; // Duplicate configuration found
				}
				session.getTransaction().commit();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return exists;
	}

	public ActionForward updateRecord(ActionMapping mapping, ActionForm form, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		boolean flag = false;
		MasterServiceEntityTbl MasterServiceEntityTbl = null;
		MasterLocationTbl MasterLocationTbl = null;
		MasterFollowupTypeTbl masterFollowupTypeTbl = null;
		MasterDepartmentTbl masterDepartmentTbl = null;
		EmpDetailsTbl empDetailsTbl = null;
		HttpSession session = request.getSession(false);
		UserProfilesTbl user = (UserProfilesTbl) session.getAttribute("LoginDetails");
		String genBy = util.getDoctorFullName(user.getEmpDetailsTbl());
		try {
			OPFollowupConfigTbl bean = (OPFollowupConfigTbl) form;
			OPFollowupConfigTbl existingRecord = (OPFollowupConfigTbl) util.getObject("OPFollowupConfigTbl",
					"opFollowupId", bean.getOpFollowupId().toString(), 0, 0l);

			if (existingRecord != null) {

				if (request.getParameter("serviceEntityId") != null
						&& !request.getParameter("serviceEntityId").equals("")) {
					MasterServiceEntityTbl = new MasterServiceEntityTbl();
					MasterServiceEntityTbl
							.setServiceEntityId(Integer.parseInt(request.getParameter("serviceEntityId")));
					bean.setMasterServiceEntityTbl(MasterServiceEntityTbl);
				}
				if (request.getParameter("locationId") != null && !request.getParameter("locationId").equals("")) {
					MasterLocationTbl = new MasterLocationTbl();
					MasterLocationTbl.setLocationId(Integer.parseInt(request.getParameter("locationId")));
					bean.setMasterLocationTbl(MasterLocationTbl);
				}

				if (request.getParameter("followupType") != null && !request.getParameter("followupType").equals("")) {
					masterFollowupTypeTbl = new MasterFollowupTypeTbl();
					masterFollowupTypeTbl.setOpFollowupTypeId(Integer.parseInt(request.getParameter("followupType")));
					bean.setMasterFollowupTypeTbl(masterFollowupTypeTbl);
				}

				if (request.getParameter("speciality") != null && !request.getParameter("speciality").equals("")) {
					masterDepartmentTbl = new MasterDepartmentTbl();
					masterDepartmentTbl.setDeptId(Integer.parseInt(request.getParameter("speciality")));
					bean.setMasterDepartmentTbl(masterDepartmentTbl);
				}
				if (request.getParameter("practitioner") != null && !request.getParameter("practitioner").equals("")) {
					empDetailsTbl = new EmpDetailsTbl();
					empDetailsTbl.setEmployeeId(Long.parseLong(request.getParameter("practitioner")));
					bean.setEmpDetailsTbl(empDetailsTbl);
				}
				if (request.getParameter("discount") != null && !request.getParameter("discount").equals("")) {
					bean.setDiscountPercentage(Integer.parseInt(request.getParameter("discount")));
				}
				if (request.getParameter("validity") != null && !request.getParameter("validity").equals("")) {
					bean.setValidity(Integer.parseInt(request.getParameter("validity")));
				}

				if (request.getParameter("noOfVisits") != null && !request.getParameter("noOfVisits").equals("")) {
					bean.setNumberOfVisits(Integer.parseInt(request.getParameter("noOfVisits")));
				}
				if (request.getParameter("configStatus") != null
						&& !request.getParameter("configStatus").equalsIgnoreCase("")
						&& request.getParameter("configStatus").equalsIgnoreCase("1")) {
					bean.setStatus((byte) 1);
				} else {
					bean.setStatus((byte) 0);
				}
				bean.setUpdatedBy(genBy);
				bean.setUpdatedDateTime(new java.util.Date(System.currentTimeMillis()));

				bean.setGeneratedBy(existingRecord.getGeneratedBy());
				bean.setGeneratedDateTime(existingRecord.getGeneratedDateTime());

				Integer currentFollowupId = bean.getMasterFollowupTypeTbl().getOpFollowupTypeId();
				Integer oldFollowupId = existingRecord.getMasterFollowupTypeTbl().getOpFollowupTypeId();
				boolean isDuplicateConfigFound = false;
				boolean isUpdate = false;
				if (currentFollowupId.intValue() == 1003) { // doctor
					if (isCurrentAndOldEmpAndSpecialitySameWhenFollowupTypeisDoctor(bean, existingRecord,
							currentFollowupId)) {
						// flag = util.update(bean);
						isUpdate = true;
					} else if (checkDuplicateConfiguration(bean)) {
						isDuplicateConfigFound = true;
						request.setAttribute("OPfollowupConfigurationStatus",
								"OP followup Configuration already exists for this combination.");
					} else {
						isUpdate = true;
					}

				} else if (currentFollowupId.intValue() == oldFollowupId.intValue()) {
					// flag = util.update(bean);
					isUpdate = true;
				} else if (checkDuplicateConfiguration(bean)) {
					isDuplicateConfigFound = true;
					request.setAttribute("OPfollowupConfigurationStatus",
							"OP followup Configuration already exists for this combination.");
				} else {
					// flag = util.update(bean);
					isUpdate = true;
				}
				if (isUpdate && !isDuplicateConfigFound) {
					makeNullForSpecialyandEmpWhenServiceGroupCase(bean);
					makeNullForSpecialyandEmpWhenSpecility(bean);
					flag = util.update(bean);
				}

				if (flag) {
					request.setAttribute("OPfollowupConfigurationStatus",
							"OP followup Configuration updated successfully");
				} else if (isDuplicateConfigFound) {
					request.setAttribute("OPfollowupConfigurationStatus",
							"OP followup Configuration already exists for this combination.");
				}
			} else {
				request.setAttribute("status", "OP followup Configuration not found for update");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}

	private boolean isCurrentAndOldEmpAndSpecialitySameWhenFollowupTypeisDoctor(OPFollowupConfigTbl bean,
			OPFollowupConfigTbl existingRecord, Integer currentFollowupId) {
		return bean.getEmpDetailsTbl().getEmployeeId().intValue() == existingRecord.getEmpDetailsTbl().getEmployeeId()
				.intValue()
				&& bean.getMasterDepartmentTbl().getDeptId().intValue() == existingRecord.getMasterDepartmentTbl()
						.getDeptId().intValue();
	}

	public ActionForward searchOPFollowupConfig(ActionMapping mapping, ActionForm form, HttpServletRequest request,
			HttpServletResponse response) throws Exception {

		Collection<OPFollowupConfigTbl> list = new ArrayList<OPFollowupConfigTbl>();
		JQueryDataTableParamModel param = DataTablesParamUtility.getParam(request);
		String sEcho = param.sEcho;
		long pageNo = 0;
		if (param.iDisplayStart == 0) {
			pageNo = 1;
		} else {
			pageNo = (param.iDisplayStart / param.iDisplayLength) + 1;
		}
		EntityWithPageCount ep = dao.search(pageNo, param.iDisplayLength, param.sSearch, param.iSortColumnIndex,
				param.sSortDirection, param.sEcho);
		list = ep.getObjects();// dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; // value will be set when code filters patient by keyword
		JsonArray data = new JsonArray(); // data that will be shown in the table
		iTotalRecords = ep.getPageCount();// list.size();
		iTotalDisplayRecords = ep.getPageCount();
		List<OPFollowupConfigTbl> locations = new LinkedList<OPFollowupConfigTbl>();
		for (OPFollowupConfigTbl l : list) {
			if (l.getMasterDepartmentTbl() != null && l.getMasterDepartmentTbl().getDepartmentDesc().toLowerCase().contains(param.sSearch.toLowerCase()) || l.getMasterLocationTbl() != null && l.getMasterLocationTbl().getLocationDesc().toLowerCase()
							.contains(param.sSearch.toLowerCase()) || (l.getEmpDetailsTbl() != null && (l.getEmpDetailsTbl().getFirstName().toLowerCase().contains(param.sSearch.toLowerCase())
							|| l.getEmpDetailsTbl().getLastName().toLowerCase().contains(param.sSearch.toLowerCase()))) || l.getGeneratedBy().contains(param.sSearch.toLowerCase()) || l.getMasterFollowupTypeTbl() != null && l.getMasterFollowupTypeTbl().getFollowupTypeDesc().toLowerCase().contains(param.sSearch.toLowerCase())) {
				locations.add(l); // add location that matches given search criterion
			}
		}
		iTotalDisplayRecords = locations.size(); // number of locations that match search criterion should be returned
		final int sortColumnIndex = param.iSortColumnIndex;
		final int sortDirection = param.sSortDirection.equals("asc") ? -1 : 1;

		if (locations.size() < param.iDisplayStart + param.iDisplayLength) {
			locations = locations.subList(param.iDisplayStart, locations.size());
		} else {
			locations = locations.subList(param.iDisplayStart, param.iDisplayStart + param.iDisplayLength);
		}
		try {
			JsonObject jsonResponse = new JsonObject();
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			for (OPFollowupConfigTbl l : list) {
				JsonArray row = new JsonArray();
				if (l.getOpFollowupId() > 0) {
					row.add(new JsonPrimitive(l.getOpFollowupId()));
				} else {
					row.add(new JsonPrimitive(StringUtils.EMPTY));
				}
				if (l.getMasterFollowupTypeTbl() != null
						&& StringUtils.isNotBlank(l.getMasterFollowupTypeTbl().getFollowupTypeDesc())) {// add master
																										// followupTypeDesc
																										// as first col
																										// here
					row.add(new JsonPrimitive(l.getMasterFollowupTypeTbl().getFollowupTypeDesc()));
				} else {
					row.add(new JsonPrimitive(StringUtils.EMPTY));
				}
				if (l.getMasterDepartmentTbl() != null
						&& StringUtils.isNotBlank(l.getMasterDepartmentTbl().getDepartmentDesc())) {
					row.add(new JsonPrimitive(l.getMasterDepartmentTbl().getDepartmentDesc()));
				} else {
					row.add(new JsonPrimitive(StringUtils.EMPTY));
				}
				if (l.getEmpDetailsTbl() != null && !l.getEmpDetailsTbl().equals("")) {
					row.add(new JsonPrimitive(util.getDoctorFullNameWithoutQualification(l.getEmpDetailsTbl())));
				} else {
					row.add(new JsonPrimitive(StringUtils.EMPTY));
				}
				if (l.getMasterLocationTbl() != null
						&& StringUtils.isNotBlank(l.getMasterLocationTbl().getLocationDesc())) { // need to add full
																									// name
					row.add(new JsonPrimitive(l.getMasterLocationTbl().getLocationDesc()));
				} else {
					row.add(new JsonPrimitive(StringUtils.EMPTY));
				}
				if (l.getMasterServiceEntityTbl() != null
						&& StringUtils.isNotBlank(l.getMasterServiceEntityTbl().getServiceEntityDesc())) {
					row.add(new JsonPrimitive(l.getMasterServiceEntityTbl().getServiceEntityDesc()));
				} else {
					row.add(new JsonPrimitive(StringUtils.EMPTY));
				}
				if (StringUtils.isNotBlank(l.getGeneratedBy())) {
					row.add(new JsonPrimitive(l.getGeneratedBy()));
				} else {
					row.add(new JsonPrimitive(StringUtils.EMPTY));
				}
				if (l.getGeneratedDateTime() != null) {
					row.add(new JsonPrimitive(sdf.format(l.getGeneratedDateTime())));
				} else {
					row.add(new JsonPrimitive(StringUtils.EMPTY));
				}
				if (l.getStatus() > 0) {
					row.add(new JsonPrimitive("Active"));
				} else {
					row.add(new JsonPrimitive("InActive"));
				}

				data.add(row);
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
			PrintWriter out = response.getWriter();
			out.flush();
			if (!response.isCommitted()) {
				return mapping.findForward("success");
			} else {
				return null;
			}
		} catch (JsonIOException e) {
			util.printStackTraceMessage(e);
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}

	// display the records in search/update
	public ActionForward display(ActionMapping mapping, ActionForm form, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		String opFollowupId = request.getParameter("opFollowupId");
		try {
			if (opFollowupId != null && !opFollowupId.isEmpty()) {
				ArrayList<OPFollowupConfigTbl> configList = dao.displayOPFollowupConfig(Integer.parseInt(opFollowupId));
				java.util.Iterator<OPFollowupConfigTbl> it = configList.iterator();

				while (it.hasNext()) {
					OPFollowupConfigTbl vo = (OPFollowupConfigTbl) it.next();
					request.setAttribute("EnityFormBean", vo);
					request.setAttribute("buttonText", "update");
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return mapping.findForward("display");
	}

}
