package com.cgsl.neura.clinical;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.bean.MasterWardTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.PatientIoDetailsTbl;
import com.cgsl.neura.bean.PatientIoTimingTbl;
@SuppressWarnings({"unchecked","rawtypes"})

public class NursingIODefaultAction {
	org.apache.log4j.Logger log				=	Logger.getLogger(NursingIODefaultAction.class);
	ArrayList list							=	new ArrayList();
	ArrayList list1							=	new ArrayList();
	PatientIoTimingTbl cnio					=	new PatientIoTimingTbl();
 public ActionForward execute(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
	 	
	 	try{
	 			String timeFrom             = "";
	 			String timeTo               = "";
	 			String recIntrl             = "";
	 			String patid                = ""; 
	 			String epid                 = ""; 
	 			String deptid               = "";
	 			String ward                 = "";
	 			String conid                = "";
	 			String recdate				= "";
	 			if(request.getParameter("frmTime")!=null && !request.getParameter("frmTime").equalsIgnoreCase("") ){
	 				 timeFrom=request.getParameter("frmTime");
	 			 }
	 			if(request.getParameter("toTim")!=null && !request.getParameter("toTim").equalsIgnoreCase("") ){
	 				 timeTo=request.getParameter("toTim");
	 			 }	
	 			if(request.getParameter("recIntr")!=null && !request.getParameter("recIntr").equalsIgnoreCase("") ){
	 				recIntrl=request.getParameter("recIntr");
	 			 } 
	 			if(request.getParameter("recdate")!=null && !request.getParameter("recdate").equalsIgnoreCase("") ){
	 				 recdate=request.getParameter("recdate");
	 			 }
	 			if(request.getParameter("patid")!=null && !request.getParameter("patid").equalsIgnoreCase("") ){
	 				 patid=request.getParameter("patid");
	 			 }
	 			if(request.getParameter("epid")!=null && !request.getParameter("epid").equalsIgnoreCase("") ){
	 				 epid=request.getParameter("epid");
	 			 }
	 			if(request.getParameter("nursid")!=null && !request.getParameter("nursid").equalsIgnoreCase("") ){
	 			 }
	 			if(request.getParameter("conid")!=null && !request.getParameter("conid").equalsIgnoreCase("") ){
	 				 conid=request.getParameter("conid");
	 			 }
	 			if(request.getParameter("deptid")!=null && !request.getParameter("deptid").equalsIgnoreCase("") ){
	 				 deptid=request.getParameter("deptid");
	 			 }
	 			if(request.getParameter("dept")!=null && !request.getParameter("dept").equalsIgnoreCase("") ){
	 			 }
	 			if(request.getParameter("ward")!=null && !request.getParameter("ward").equalsIgnoreCase("") ){
	 				 ward=request.getParameter("ward");
	 			 }
	 			if(request.getParameter("wardid")!=null && !request.getParameter("wardid").equalsIgnoreCase("") ){
	 			 }
	 			if(request.getParameter("doctor")!=null && !request.getParameter("doctor").equalsIgnoreCase("") ){
	 			 }
	 			if(request.getParameter("bedno")!=null && !request.getParameter("bedno").equalsIgnoreCase("") ){
	 			 }
	 			if(request.getParameter("bed")!=null && !request.getParameter("bed").equalsIgnoreCase("") ){
	 			 }
	 			String frmTim1				=	timeFrom;
		 		String  timeFrom1 			=	timeFrom;
		 		String timeTo1 				=	timeTo;
		 		StringTokenizer st 			=	new StringTokenizer(timeFrom,".");
		 		if(st.hasMoreTokens()){
		 			timeFrom 				=	st.nextToken();
		 		}
		 		String minFtime				=	"0";
		 		if(st.hasMoreTokens()){
		 			minFtime 				=	st.nextToken();
		 		}
		 		StringTokenizer st1 		=	new StringTokenizer(timeTo,".");
		 		if(st1.hasMoreTokens()){
		 			timeTo 					=	st1.nextToken();
		 		}
		 		String minTtime				=	"0";
		 		if(st1.hasMoreTokens()){
		 			minTtime 				=	st1.nextToken();
		 		} 
		 		float frmTim				=	Float.parseFloat(timeFrom)*60;
		 		frmTim 						=	frmTim + Float.parseFloat(minFtime);
		 		float toTim					=	Float.parseFloat(timeTo)*60;	
		 		timeTo 						=	timeTo + Float.parseFloat(minTtime);
		 		float recIntr				=	Float.parseFloat(recIntrl);
		 		
		 		
		 		float diff					=	toTim-frmTim;
		 		float div					=	diff/recIntr;
		 		float tTime					=	frmTim;
		 		cnio.   setFromTime(frmTim1);
		 		list.add(cnio);
		 		list1.add(frmTim1);
		 		for(int i=0;i<div;i++){
		 			PatientIoTimingTbl cnio1=	new PatientIoTimingTbl();
		 				tTime				=	tTime+recIntr;
		 				frmTim				=	(int)tTime/60;
		 				int fMin			=	(int)tTime%60;
		 				int ftime 			=	(int)frmTim;
		 				String cTime		=	ftime+":"+fMin;
		 				cnio1.setFromTime(cTime);
		 				list.add(cnio1);
		 				list1.add(cTime);
		 		}
		 		request.setAttribute("List",list);	
		 		request.setAttribute("list1",list1);
		 		if(list.size()!=0){
		 			PatientDetailsTbl pd    =  new PatientDetailsTbl();   
		 			PatientIoDetailsTbl rbean= new PatientIoDetailsTbl();
		 			EpisodeDetailsTbl edt    = new EpisodeDetailsTbl();
		 			EmpDetailsTbl   emp      = new EmpDetailsTbl();
		 			MasterDepartmentTbl  mdt = new MasterDepartmentTbl();
		 			MasterWardTbl       mwt  = new MasterWardTbl();
		 			SimpleDateFormat sdf		=	new SimpleDateFormat("yyyy-MM-dd");
 					 {
 						 if(!patid.equalsIgnoreCase("")){
 							 pd.setPatientId(patid);
 							 rbean.setPatientDetailsTbl(pd);
 						 }
 						 if(!epid.equalsIgnoreCase("")){
 							 edt.setEpisodeId(epid);
 							 rbean.setEpisodeDetailsTbl(edt);
 						 }
 						 if(!conid.equalsIgnoreCase("")){
 							 emp.setEmployeeId(Long.parseLong(conid));
 							 rbean.setEmpDetailsTblByNurseId(emp);
 						 }
 						if(!deptid.equalsIgnoreCase("")){
 							 mdt.setDeptId(Integer.parseInt(deptid));
 							 rbean.setMasterDepartmentTbl(mdt);
						 }
 						if(!ward.equalsIgnoreCase("")){
 							mwt.setWardId(Integer.parseInt(ward));
							 rbean.setMasterWardTbl(mwt);
						 }
 						if(!timeFrom1.equalsIgnoreCase("")){
 							rbean.setFromTime(timeFrom1);
						 }
 						if(!timeTo1.equalsIgnoreCase("")){
 							rbean.setToTime(timeTo1)  ;
						 }
 						if(!recIntrl.equalsIgnoreCase("")){
 							rbean.setRecordingInterval(recIntrl);
						 }
 						if(!recIntrl.equalsIgnoreCase("")){
 							rbean.setRecordingInterval(recIntrl);
						 }
 						if(!recdate.equalsIgnoreCase("")){
 							rbean.setRecordingDate(sdf.parse(recdate));
						 }
 						request.setAttribute("nurseio", rbean);
 					}
		 		}			
	 	}catch (Exception e) {
            e.printStackTrace();
            log.error(e);
	 	}
	 	return mapping.findForward("success");
		}
	}	
		 		
		 		
