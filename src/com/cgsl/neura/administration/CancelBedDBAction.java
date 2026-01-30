package com.cgsl.neura.administration;

import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.hibernate.Session;

import com.cgsl.neura.bean.BookBedTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.MasterBedTbl;
import com.cgsl.neura.bean.TurnAroundNurseTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
@SuppressWarnings({"unchecked"})
public class CancelBedDBAction extends DispatchAction{
	org.apache.log4j.Logger log					=	Logger.getLogger(CancelBedDBAction.class);
	CancelBedDAO dao 							= 	new CancelBedDAO();
	BookBedDAO bdao 							= 	new BookBedDAO();
	Utility util 								= 	Utility.getInstance();
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return list
	 * @throws Exception
	 */
	public ActionForward searchCanceledBedWL(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		int floorId = 0;
		int nursingId = 0;
		String patientID	=	"";
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		SimpleDateFormat sdf1 = new SimpleDateFormat(util.getDateFormat());
		SimpleDateFormat dateAndTime = new SimpleDateFormat("dd/MM/yyyy HH:mm");
		if(request.getParameter("nursingId")!=null && !request.getParameter("nursingId").equals("Select") && !request.getParameter("nursingId").equals("")){   //sohaib
			nursingId = Integer.parseInt(request.getParameter("nursingId"));
		}
		if(request.getParameter("floorId")!=null && !request.getParameter("floorId").equals("")){
			floorId = Integer.parseInt(request.getParameter("floorId"));
		}
		if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
			patientID = request.getParameter("patientId");
		}
		Collection<BookBedTbl> list	=	new ArrayList<BookBedTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchBedsForCancel(nursingId,floorId,patientID, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
				for(BookBedTbl bookBed : list) {
					JsonArray row 	= 	new JsonArray();
					//TAT ID
					if(bookBed.getTurnAroundNurseTbl()!=null){
						row.add(new JsonPrimitive(bookBed.getTurnAroundNurseTbl().getTatNurseId()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(bookBed.getPatientDetailsTbl()!=null){
						//Patient Id
						row.add(new JsonPrimitive(bookBed.getPatientDetailsTbl().getPatientId()));
						//Patient Name
						row.add(new JsonPrimitive(util.getPatientFullName(bookBed.getPatientDetailsTbl())));
						//Age
						if(bookBed.getPatientDetailsTbl().getDob()!=null){
							String[] splited = util.convertDatetoAge(sdf1.format(sdf.parse(bookBed.getPatientDetailsTbl().getDob().toString()))).split("\\s+");//Split the string by Spaces
							if(splited.length>=2){
								row.add(new JsonPrimitive(splited[0]+" "+splited[1]));
							}else {
								row.add(new JsonPrimitive("0 yrs"));
							}
						}else{
							row.add(new JsonPrimitive(""));
						}
						//Gender
						if(bookBed.getPatientDetailsTbl().getMasterGenderTbl()!=null && !bookBed.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equals("")){
							row.add(new JsonPrimitive(bookBed.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()));
						}else{
							row.add(new JsonPrimitive(""));
						}
					}else{
						row.add(new JsonPrimitive(""));
						row.add(new JsonPrimitive(""));
						row.add(new JsonPrimitive(""));
						row.add(new JsonPrimitive(""));
					}
					//Bed Booking Date
					row.add(new JsonPrimitive(dateAndTime.format(bookBed.getGeneratedTime())));
					//Bed Name
					if(bookBed.getMasterBedTbl()!=null){
						row.add(new JsonPrimitive(bookBed.getMasterBedTbl().getBedName()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Room Name
					if(bookBed.getMasterRateTypeTbl()!=null){
						row.add(new JsonPrimitive(bookBed.getMasterRateTypeTbl().getRateTypeDesc()));
					}else{   
						row.add(new JsonPrimitive(""));
					}
					//Floor
					if(bookBed.getMasterBedTbl()!=null && bookBed.getMasterBedTbl().getNursingCategoryTbl()!=null && bookBed.getMasterBedTbl().getNursingCategoryTbl().getMasterFloorTbl()!=null && bookBed.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl()!=null){
						row.add(new JsonPrimitive(bookBed.getMasterBedTbl().getNursingCategoryTbl().getMasterFloorTbl().getFloorDesc()+"/"+bookBed.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationDesc()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(bookBed.getEpisodeDetailsTbl()!=null){
						row.add(new JsonPrimitive(bookBed.getEpisodeDetailsTbl().getEpisodeId()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Cancel Button
					row.add(new JsonPrimitive(""));
					//BedId
					if(bookBed.getMasterBedTbl()!=null){
						row.add(new JsonPrimitive(bookBed.getMasterBedTbl().getBedId()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//BookingId
					row.add(new JsonPrimitive(bookBed.getBookingId()));
					
					data.add(row);
				}
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
			PrintWriter out 	= 	response.getWriter();
			out.flush();
			if(!response.isCommitted()) {
				return mapping.findForward("success");
			} else {
				return null;
			}
		} catch (JsonIOException e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	public ActionForward cancelBed(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {		
    	Session hibernateSession = null;
    	try{
    		hibernateSession = HibernateUtil.getSessionFactory().openSession();
			hibernateSession.beginTransaction();
    		HttpSession session			=	request.getSession(false);
    		UserProfilesTbl user		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
    		String genBy				=	user.getUserName()+"-";
    		if(user.getEmpDetailsTbl()!=null){
    			genBy =	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
    		}
    		java.util.Date resultdate =	new java.util.Date(System.currentTimeMillis());
    		TurnAroundNurseTbl turn = null;
    		MasterBedTbl bed = null;
    		EpisodeDetailsTbl episode = null;
    		List<EpisodeServiceRenderedTbl> epiServList = null;
    		String episodeId = "";
    		String bookingId = "";
    		String message = "";
    		bookingId = request.getParameter("bookingId");
    		if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
    			episodeId = request.getParameter("episodeId");
    		}
    		String remarks = request.getParameter("reasonForCancellation");
    		BookBedTbl bookBed = (BookBedTbl)util.getObjectWithTwoConditions("BookBedTbl", "bookingId", bookingId, "", "");
    		if(bookBed!=null){
    			if(bookBed.getMasterBedTbl()!=null){
    				bed = bookBed.getMasterBedTbl();
    			}
    			if(bookBed.getTurnAroundNurseTbl()!=null){
    				turn = bookBed.getTurnAroundNurseTbl();
    			}
    			bookBed.setCancelFlag((byte)1);
    			bookBed.setRemarks(remarks);
    			bookBed.setCancelledBy(genBy);
    			bookBed.setCancelledDate(resultdate);
    			util.updateWithOutCommit(bookBed, hibernateSession);
    		}
    		if(bed!=null){
    			bed.setCurrentStatus("A");
    			util.updateWithOutCommit(bed, hibernateSession);
    		}
    		if(turn!=null){
    			turn.setStatus("Bed Cancelled");
    			util.updateWithOutCommit(turn, hibernateSession);
    		}
    		message = "Bed Cancelled Successfully";
    		if(episodeId!=null && !episodeId.equals("")){
    			epiServList = util.tableDetails("EpisodeServiceRenderedTbl", "episodeDetailsTbl.episodeId", episodeId);
    			if(epiServList!=null && epiServList.size()>0){
    				for (EpisodeServiceRenderedTbl episodeServiceRenderedTbl : epiServList) {
    					episode = episodeServiceRenderedTbl.getEpisodeDetailsTbl();
    					episodeServiceRenderedTbl.setDeleteFlag((byte)0);
    					episodeServiceRenderedTbl.setReasonForServiceCancel(remarks);
        				util.updateWithOutCommit(episodeServiceRenderedTbl, hibernateSession);
					}
    			}
    			if(episode!=null){
    				episode.setStatus("close");
    				util.updateWithOutCommit(episode, hibernateSession);
    			}else {
    				String episodeType = util.getEpisodeTypeFromEpisodeID(episodeId);
    				if(episodeType!=null && !episodeType.equals("") && episodeType.equals("emg")) {
    					episode = (EpisodeDetailsTbl) util.getObject("EpisodeDetailsTbl", "episodeId", episodeId, 0, 0);
    					if(episode!=null) {
    						episode.setStatus("close");
    	    				util.updateWithOutCommit(episode, hibernateSession);
    					}
    				}
    			}
    			message = "Bed Cancelled and Encounter is Closed  Successfully";
    		}
    		request.setAttribute("status",message);
    		hibernateSession.getTransaction().commit();
    	}catch(Exception e){
    		util.printStackTraceMessage(e);
    		hibernateSession.getTransaction().rollback();
    		log.error(e);
    	}finally{
			if(hibernateSession!=null && hibernateSession.isOpen()){
				hibernateSession.close();
			}
		}
		return mapping.findForward("success");
	}
	
}
