package com.cgsl.neura.clinical;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.MasterAmtContrastTbl;
import com.cgsl.neura.bean.MasterCancerHistoryTbl;
import com.cgsl.neura.bean.MasterContrastTypeTbl;
import com.cgsl.neura.bean.MasterFilmSizeTbl;
import com.cgsl.neura.bean.MasterFilmTypeTbl;
import com.cgsl.neura.bean.MasterPostProcedureComplicationsTbl;
import com.cgsl.neura.bean.MasterVendorTbl;
import com.cgsl.neura.bean.MsMatServiceHeaderSpTbl;
import com.cgsl.neura.bean.NuclearMedPatAckTbl;
import com.cgsl.neura.bean.NuclearMedPatResultAuthTbl;
import com.cgsl.neura.bean.NuclearMedPatientResultTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked"})

public class NuclearMedicineDBAction extends DispatchAction {
	
	org.apache.log4j.Logger log					=	Logger.getLogger(NuclearMedicineDBAction.class);	
	NecularMedicineDAO   nuclearMdDao           =	new NecularMedicineDAO();
	Utility util								=	Utility.getInstance();
	

	public ActionForward searchAcknowledge(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		try{
			ArrayList<NuclearMedPatAckTbl> samplenuclearMdList	=	new ArrayList<NuclearMedPatAckTbl>();
			String patID	=	"";
			Date fDate	=	null;
			Date tDate	=	null;
			String testTypeID	=	"";
			String episodeType = "";
			String testName = "";
			String status	=	"";
			if(request.getParameter("patientID")!=null && !request.getParameter("patientID").equals("")){
				patID		=	request.getParameter("patientID");
			}
			if(request.getParameter("dateFrom")!=null && !request.getParameter("dateFrom").equals("")){
				fDate		=	util.convertStringToDateFormat(request.getParameter("dateFrom"));
			}
			if(request.getParameter("dateTo")!=null && !request.getParameter("dateTo").equals("")){
				tDate		=	util.convertStringToDateFormat(request.getParameter("dateTo"));
			}
			if(request.getParameter("testTypeID")!=null && !request.getParameter("testTypeID").equals("")){
				testTypeID		=	request.getParameter("testTypeID");
			}
			if(request.getParameter("episodeType")!=null && !request.getParameter("episodeType").equals("")){
				episodeType		=	request.getParameter("episodeType");
			}
			if(request.getParameter("testNameID")!=null && !request.getParameter("testNameID").equals("")){
				testName		=	request.getParameter("testNameID");
			}
			if(request.getParameter("status")!=null && !request.getParameter("status").equals("")){
				status		=	request.getParameter("status");
				
			}
			if(status.equalsIgnoreCase("Pending")){
				samplenuclearMdList	=	nuclearMdDao.searchNuclearMdPending(patID, fDate, tDate, testTypeID,episodeType,testName, status);
			}else if(status.equalsIgnoreCase("Acknowledged")){
				samplenuclearMdList	=	nuclearMdDao.searchNuclearMdAcknowledge(patID, fDate, tDate, testTypeID,episodeType,testName, status);
			}
			else if(status.equalsIgnoreCase("Rejected")){
				samplenuclearMdList	=	nuclearMdDao.searchNuclearMdRejectionList(patID, fDate, tDate, testTypeID,episodeType,testName, status);
			}
			else if(status.equalsIgnoreCase("All")){
				samplenuclearMdList	=nuclearMdDao.searchNuclearMdPending(patID, fDate, tDate, testTypeID,episodeType,testName, status);
				
				samplenuclearMdList.addAll(nuclearMdDao.searchNuclearMdAcknowledge(patID, fDate, tDate, testTypeID,episodeType,testName, status));
				
				samplenuclearMdList.addAll(nuclearMdDao.searchNuclearMdRejectionList(patID, fDate, tDate, testTypeID,episodeType,testName, status));
			}
			
			if(samplenuclearMdList!=null && samplenuclearMdList.size()>0){
				request.setAttribute("NuclearMedSampList", samplenuclearMdList);
				
			}else{
				request.setAttribute("status","No Records Found");
			}
			
			request.setAttribute("PatId",patID);
			request.setAttribute("nuclearMdfromDate",fDate);
			request.setAttribute("nuclearMdtoDate",tDate);
			request.setAttribute("nuclearMdepisodeType",episodeType);
			request.setAttribute("testName",testName);
			request.setAttribute("statusType",request.getParameter("status"));
			request.setAttribute("ACK","ACK");
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	public ActionForward saveNuclearMedAknowledge(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception {
		
		
		boolean saveAckflag	=	false;
		int       j         =   0;
		try{
			int tableLength	=	0;
			if(request.getParameter("containerDetailsTblLength")!=null && !request.getParameter("containerDetailsTblLength").equals("")){
				tableLength	=	Integer.parseInt(request.getParameter("containerDetailsTblLength"));
			}
			HttpSession userSession	=	request.getSession(false);
			UserProfilesTbl user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
			String genBy				=	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
				genBy				=	genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
				genBy				=	genBy+" "+user.getEmpDetailsTbl().getFirstName();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMiddleName()!=null){
				genBy				=	genBy+" "+user.getEmpDetailsTbl().getMiddleName();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
				genBy				=	genBy+" "+user.getEmpDetailsTbl().getLastName();
			}
			
			for (int i = 1; i <= tableLength; i++) {
				if(request.getParameter("labcheckID"+i)!=null && request.getParameter("labcheckID"+i).equalsIgnoreCase("on")){
					
					NuclearMedPatAckTbl nmpTbl=new NuclearMedPatAckTbl();
					//EncounterId					
					EpisodeDetailsTbl edTbl=null;
					if(request.getParameter("episodeId"+i)!=null && !request.getParameter("episodeId"+i).equals("")){
						
						edTbl		=	new EpisodeDetailsTbl();
						edTbl.setEpisodeId(request.getParameter("episodeId"+i));
					}
					nmpTbl.setEpisodeDetailsTbl(edTbl);	
					
					//Patient Id
					PatientDetailsTbl pdTbl=null;
					if(request.getParameter("patientId"+i)!=null && !request.getParameter("patientId"+i).equals("")){	
						
						pdTbl=new PatientDetailsTbl();
						pdTbl.setPatientId(request.getParameter("patientId"+i));
					}
					nmpTbl.setPatientDetailsTbl(pdTbl);
					
					//History Id
					MasterCancerHistoryTbl mchTbl=null;
					if(request.getParameter("historyID"+i)!=null && !request.getParameter("historyID"+i).equals("")){
						
						mchTbl=new MasterCancerHistoryTbl();
						mchTbl.setCancerId(Integer.parseInt(request.getParameter("historyID"+i)));
					}
					nmpTbl.setMasterCancerHistoryTbl(mchTbl);
					//ServiceRenderedId
					EpisodeServiceRenderedTbl esTbl=null;
					if(request.getParameter("serviceRenderedID"+i)!=null && !request.getParameter("serviceRenderedID"+i).equals("")){
						
						esTbl=	new EpisodeServiceRenderedTbl();
						esTbl.setServiceRenderedId(Integer.parseInt(request.getParameter("serviceRenderedID"+i)));
					}
					nmpTbl.setEpisodeServiceRenderedTbl(esTbl);
					
					MsMatServiceHeaderSpTbl ms=null;
					if(request.getParameter("serviceName"+i)!=null && !request.getParameter("serviceName"+i).equals("")){
						
						ms=	new MsMatServiceHeaderSpTbl();
						ms.setMaterialServiceSpId(request.getParameter("serviceName"+i));
					}
					nmpTbl.setMsMatServiceHeaderSpTbl(ms);
					//TestTypeId
					
					
					//VendorId
					MasterVendorTbl mvTbl=null;
					if(request.getParameter("vendorID"+i)!=null && !request.getParameter("vendorID"+i).equals("")){
						
						mvTbl=	new MasterVendorTbl();
						mvTbl.setVendorId(request.getParameter("vendorID"+i));					
					}
					nmpTbl.setMasterVendorTbl(mvTbl);
					//acknowledgementID
					if(request.getParameter("acknowledgementID"+i)!=null && !request.getParameter("acknowledgementID"+i).equals("")){	
						
						nmpTbl.setAckStatus(request.getParameter("acknowledgementID"+i));
					}
					if(request.getParameter("outSouuce"+i)!=null && request.getParameter("outSouuce"+i).equalsIgnoreCase("on")){
						nmpTbl.setIsOutsourced((byte)1);
					}else{
						nmpTbl.setIsOutsourced((byte)0);
					}
					nmpTbl.setAcknRejected((byte)0);
					nmpTbl.setIsInstructed((byte)0);
					nmpTbl.setIsResultEntered((byte)0);
					long serverTime 					=	System.currentTimeMillis(); // Get current server time.
					java.util.Date resultdate 			=	new java.util.Date(serverTime);
					nmpTbl.setGeneratedDate(resultdate);
					nmpTbl.setGeneratedBy(genBy);
					nmpTbl.setGeneratedTime(resultdate);
					
					if(request.getParameter("intrnVal"+i)!=null && !request.getParameter("intrnVal"+i).equals("")){
					     nmpTbl.setInternalNumber(request.getParameter("intrnVal"+i));
					}
					
			    	int year = Calendar.getInstance().get(Calendar.YEAR);
			    	synchronized (this) {
			    		String id = util.getCurrentRunningNumberForNuclear(2423,year,user.getMasterServiceEntityTbl().getServiceEntityId());
			    		
			    		
						if(id!=null && !id.equals("")){
							nmpTbl.setPatAckId(id);
							saveAckflag=nuclearMdDao.save(nmpTbl);
							if(saveAckflag){
								
								util.updateCurrentRunningNumberForNuclear(2423, year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
								nuclearMdDao.updateEpisodeServiceRendered(request.getParameter("serviceRenderedID"+i),"Acknowledged");
								request.setAttribute("SRID"+i, request.getParameter("serviceRenderedID"+i));
								
							}
						}
			    	}
			    	j=i;
				}
			}
			if(saveAckflag){
				request.setAttribute("status","Acknowledgement Done Successfully");
				request.setAttribute("size",j);
	
			}else{
				request.setAttribute("status","Waiting State");
	
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			request.setAttribute("status","Transaction Failed");
			log.error(e);
		}
		return mapping.findForward("success");
	}
	public ActionForward display(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception {
		
		
		if(request.getParameter("patientResultId")	 != null && !request.getParameter("patientResultId").equals("")) {
		}
		return mapping.findForward("display");
	}
	
	public ActionForward resultSave(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
			
		
		try{
			NuclearMedPatientResultTbl nuclearMdVO 	=	(NuclearMedPatientResultTbl)form;
			EpisodeDetailsTbl epd				=	new EpisodeDetailsTbl();
			PatientDetailsTbl pat				=	new PatientDetailsTbl();
			NuclearMedPatAckTbl mdAck			=   new NuclearMedPatAckTbl();
			MasterFilmTypeTbl fType				=	new MasterFilmTypeTbl();
			MasterFilmSizeTbl fSize				=	new MasterFilmSizeTbl();
			MasterAmtContrastTbl amtCon			=	new MasterAmtContrastTbl();
			MasterContrastTypeTbl cons			=	new MasterContrastTypeTbl();
			EmpDetailsTbl tEmp					=	new EmpDetailsTbl();
			EmpDetailsTbl aEmp					=	new EmpDetailsTbl();
			MasterPostProcedureComplicationsTbl proc=new MasterPostProcedureComplicationsTbl();
			HttpSession session=request.getSession(false);
			UserProfilesTbl user				=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy				=	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
				genBy				=	genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
				genBy				=	genBy+" "+user.getEmpDetailsTbl().getFirstName();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMiddleName()!=null){
				genBy				=	genBy+" "+user.getEmpDetailsTbl().getMiddleName();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
				genBy				=	genBy+" "+user.getEmpDetailsTbl().getLastName();
			}
			int year 							= 	Calendar.getInstance().get(Calendar.YEAR);
			if(request.getParameter("patientID")!=null && !request.getParameter("patientID").equals("")){
				pat.setPatientId(request.getParameter("patientID"));
				nuclearMdVO.setPatientDetailsTbl(pat);
			}
			if(request.getParameter("episodeID")!=null && !request.getParameter("episodeID").equals("")){
				epd.setEpisodeId(request.getParameter("episodeID"));
				nuclearMdVO.setEpisodeDetailsTbl(epd);
			}
			if(request.getParameter("acknowledgementID")!=null && !request.getParameter("acknowledgementID").equals("")){
				mdAck.setPatAckId((request.getParameter("acknowledgementID")));
				nuclearMdVO.setNuclearMedPatAckTbl(mdAck);
			}
			if(request.getParameter("filmUsed")!=null && !request.getParameter("filmUsed").equals("")){
				fType.setFilmTypeId(Integer.parseInt(request.getParameter("filmUsed")));
				nuclearMdVO.setMasterFilmTypeTbl(fType);
			}
			if(request.getParameter("filmSize")!=null && !request.getParameter("filmSize").equals("")){
				fSize.setFilmSizeId(Integer.parseInt(request.getParameter("filmSize")));
				nuclearMdVO.setMasterFilmSizeTbl(fSize);
			}
			if(request.getParameter("amount")!=null && !request.getParameter("amount").equals("")){
				amtCon.setId(Integer.parseInt(request.getParameter("amount")));
				nuclearMdVO.setMasterAmtContrastTbl(amtCon);
			}
			if(request.getParameter("contrastType")!=null && !request.getParameter("contrastType").equals("")){
				cons.setContrastId(Integer.parseInt(request.getParameter("contrastType")));
				nuclearMdVO.setMasterContrastTypeTbl(cons);
			}
			if(request.getParameter("techID")!=null && !request.getParameter("techID").equals("")){
				tEmp.setEmployeeId(Long.parseLong(request.getParameter("techID")));
				nuclearMdVO.setEmpDetailsTblByTechnicianId(tEmp);
			}
			if(request.getParameter("anesthetistID")!=null && !request.getParameter("anesthetistID").equals("")){
				aEmp.setEmployeeId(Long.parseLong(request.getParameter("anesthetistID")));
				nuclearMdVO.setEmpDetailsTblByAnesthesistId(aEmp);
			}
			if(request.getParameter("postProcedural")!=null && !request.getParameter("postProcedural").equals("")){
				proc.setComplicationId(Integer.parseInt(request.getParameter("postProcedural")));
				nuclearMdVO.setMasterPostProcComplTbl(proc);
			}
			if(request.getParameter("report")!=null && !request.getParameter("report").equals("")){
				nuclearMdVO.setImpression(request.getParameter("report"));
			}
			if(request.getParameter("contrast")!=null && !request.getParameter("contrast").equals(""))
				nuclearMdVO.setContrastUsed(true);
			else
				nuclearMdVO.setContrastUsed(false);
			if(request.getParameter("sensitive")!=null && !request.getParameter("sensitive").equals(""))
				nuclearMdVO.setSensitiveResult(true);
			else
				nuclearMdVO.setSensitiveResult(false);
			if(request.getParameter("voice")!=null && !request.getParameter("voice").equals(""))
				nuclearMdVO.setVoiceRecorded(true);
			else
				nuclearMdVO.setVoiceRecorded(false);
			nuclearMdVO.setGeneratedBy(genBy);
			nuclearMdVO.setGeneratedDate(new Date());
			nuclearMdVO.setGeneratedTime(new Date());
			if(!request.getParameter("resultID").equals("") && request.getParameter("resultID")!=null){
				
				
				nuclearMdVO.setUniqueID(request.getParameter("resultID"));
				nuclearMdVO.setPatientResultId(request.getParameter("resultID"));
				nuclearMdDao.updateNMResultAuthorization(nuclearMdVO);
				boolean flag=util.update(nuclearMdVO);
				if (flag){
					request.setAttribute("saved","saved");
					request.setAttribute("Message","Result ID "+nuclearMdVO.getUniqueID()+" successfully updated for Patient ID "+nuclearMdVO.getPatientDetailsTbl().getPatientId());
					String epiSerRenID = util.getIDFromDesc("patAckId", "episodeServiceRenderedTbl.serviceRenderedId", "NuclearMedPatAckTbl", request.getParameter("acknowledgementID"));
					if(epiSerRenID!=null){
						nuclearMdDao.updateEpisodeServiceRenderedForNuclearResult(epiSerRenID,"Authorised");
					}
				}else{
					request.setAttribute("Message","Result not saved");
				}
			}else{
				
				NuclearMedPatAckTbl nackVO = new NuclearMedPatAckTbl();
				Byte b=1;
				nackVO.setIsResultEntered(b);
				nackVO.setPatAckId(request.getParameter("acknowledgementID"));
				
				String id 					= 	util.getCurrentRunningNumber(2427,year,user.getMasterServiceEntityTbl().getServiceEntityId());
				if(id!=null && id!=""){
					nuclearMdVO.setPatientResultId(id);
					boolean flag=util.save(nuclearMdVO);
					if(flag){
						util.updateCurrentRunningNumber(2427,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
						request.setAttribute("Message","Result ID "+nuclearMdVO.getUniqueID()+" successfully generated for Patient ID "+nuclearMdVO.getPatientDetailsTbl().getPatientId());
						request.setAttribute("saved","saved");
						nuclearMdDao.updateAckknowledgement(nackVO);
						String epiSerRenID = util.getIDFromDesc("patAckId", "episodeServiceRenderedTbl.serviceRenderedId", "NuclearMedPatAckTbl", request.getParameter("acknowledgementID"));
						if(epiSerRenID!=null){
							nuclearMdDao.updateEpisodeServiceRenderedForNuclearResult(epiSerRenID,"ResultEntered");
						}
					}else{
						request.setAttribute("Message","Result not saved");
					}
				}
				
			}
			session.setAttribute("radioResultEntryList",null);
			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}
	public ActionForward updateResult(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		try{
			NuclearMedPatientResultTbl nuclearMdVO 	=	(NuclearMedPatientResultTbl)form;
			EpisodeDetailsTbl epd				=	new EpisodeDetailsTbl();
			PatientDetailsTbl pat				=	new PatientDetailsTbl();
			NuclearMedPatAckTbl nmdAck			=new NuclearMedPatAckTbl();
			MasterFilmTypeTbl fType				=	new MasterFilmTypeTbl();
			MasterFilmSizeTbl fSize				=	new MasterFilmSizeTbl();
			MasterAmtContrastTbl amtCon			=	new MasterAmtContrastTbl();
			MasterContrastTypeTbl cons			=	new MasterContrastTypeTbl();
			EmpDetailsTbl tEmp					=	new EmpDetailsTbl();
			EmpDetailsTbl aEmp					=	new EmpDetailsTbl();
			MasterPostProcedureComplicationsTbl proc=new MasterPostProcedureComplicationsTbl();
			HttpSession session=request.getSession(false);
			UserProfilesTbl user				=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy				=	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
				genBy				=	genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
				genBy				=	genBy+" "+user.getEmpDetailsTbl().getFirstName();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMiddleName()!=null){
				genBy				=	genBy+" "+user.getEmpDetailsTbl().getMiddleName();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
				genBy				=	genBy+" "+user.getEmpDetailsTbl().getLastName();
			}
			if(request.getParameter("patientID")!=null && !request.getParameter("patientID").equals("")){
				pat.setPatientId(request.getParameter("patientID"));
				nuclearMdVO.setPatientDetailsTbl(pat);
			}
			if(request.getParameter("episodeID")!=null && !request.getParameter("episodeID").equals("")){
				epd.setEpisodeId(request.getParameter("episodeID"));
				nuclearMdVO.setEpisodeDetailsTbl(epd);
			}
			if(request.getParameter("acknowledgementID")!=null && !request.getParameter("acknowledgementID").equals("")){
				nmdAck.setPatAckId(request.getParameter("acknowledgementID"));
				nuclearMdVO.setNuclearMedPatAckTbl(nmdAck);
			}
			if(request.getParameter("filmUsed")!=null && !request.getParameter("filmUsed").equals("")){
				fType.setFilmTypeId(Integer.parseInt(request.getParameter("filmUsed")));
				nuclearMdVO.setMasterFilmTypeTbl(fType);
			}
			if(request.getParameter("filmSize")!=null && !request.getParameter("filmSize").equals("")){
				fSize.setFilmSizeId(Integer.parseInt(request.getParameter("filmSize")));
				nuclearMdVO.setMasterFilmSizeTbl(fSize);
			}
			if(request.getParameter("amount")!=null && !request.getParameter("amount").equals("")){
				amtCon.setId(Integer.parseInt(request.getParameter("amount")));
				nuclearMdVO.setMasterAmtContrastTbl(amtCon);
			}
			if(request.getParameter("contrastType")!=null && !request.getParameter("contrastType").equals("")){
				cons.setContrastId(Integer.parseInt(request.getParameter("contrastType")));
				nuclearMdVO.setMasterContrastTypeTbl(cons);
			}
			if(request.getParameter("techID")!=null && !request.getParameter("techID").equals("")){
				tEmp.setEmployeeId(Long.parseLong(request.getParameter("techID")));
				nuclearMdVO.setEmpDetailsTblByTechnicianId(tEmp);
			}
			if(request.getParameter("anesthetistID")!=null && !request.getParameter("anesthetistID").equals("")){
				aEmp.setEmployeeId(Long.parseLong(request.getParameter("anesthetistID")));
				nuclearMdVO.setEmpDetailsTblByAnesthesistId(aEmp);
			}
			if(request.getParameter("postProcedural")!=null && !request.getParameter("postProcedural").equals("")){
				proc.setComplicationId(Integer.parseInt(request.getParameter("postProcedural")));
				nuclearMdVO.setMasterPostProcComplTbl(proc);
			}
			if(request.getParameter("report")!=null && !request.getParameter("report").equals("")){
				nuclearMdVO.setResult(request.getParameter("report"));
			}
			if(request.getParameter("contrast")!=null && !request.getParameter("contrast").equals(""))
				nuclearMdVO.setContrastUsed(true);
			else
				nuclearMdVO.setContrastUsed(false);
			if(request.getParameter("sensitive")!=null && !request.getParameter("sensitive").equals(""))
				nuclearMdVO.setSensitiveResult(true);
			else
				nuclearMdVO.setSensitiveResult(false);
			if(request.getParameter("voice")!=null && !request.getParameter("voice").equals(""))
				nuclearMdVO.setVoiceRecorded(true);
			else
				nuclearMdVO.setVoiceRecorded(false);
			nuclearMdVO.setGeneratedBy(genBy);
			nuclearMdVO.setGeneratedDate(new Date());
			nuclearMdVO.setGeneratedTime(new Date());
			if(!request.getParameter("resultID").equals("") && request.getParameter("resultID")!=null){
				nuclearMdVO.setUniqueID(request.getParameter("resultID"));
				nuclearMdVO.setPatientResultId(request.getParameter("resultID"));
				boolean flag=util.update(nuclearMdVO);
				if (flag){
					request.setAttribute("saved","saved");
					request.setAttribute("Message","Result ID "+nuclearMdVO.getUniqueID()+" successfully updated for Patient ID "+nuclearMdVO.getPatientDetailsTbl().getPatientId());
				}else{
					request.setAttribute("Message","Result not updated");
				}
			}
			session.setAttribute("radioResultEntryList",null);
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}
	public ActionForward nuclearMdauthsearch(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		
		ArrayList<NuclearMedPatientResultTbl> nuearMdAuthList	=	new ArrayList<NuclearMedPatientResultTbl>();
		ArrayList<NuclearMedPatientResultTbl> sampleradiologyListExt	=	new ArrayList<NuclearMedPatientResultTbl>();
		ArrayList<NuclearMedPatientResultTbl> sampleradiologyListExt1	=	new ArrayList<NuclearMedPatientResultTbl>();
		try{
			String patID	=	"";
			Date fDate	=	null;
			Date tDate	=	null;
			String deptID	=	"";
			String testName = "";
			String status	=	"";
			if(request.getParameter("patientID")!=null && !request.getParameter("patientID").equals("")){
				patID		=	request.getParameter("patientID");
			}
			if(request.getParameter("dateFrom")!=null && !request.getParameter("dateFrom").equals("")){
				fDate		=	util.convertStringToDateFormat(request.getParameter("dateFrom"));
			}
			if(request.getParameter("dateTo")!=null && !request.getParameter("dateTo").equals("")){
				tDate		=	util.convertStringToDateFormat(request.getParameter("dateTo"));
			}
			if(request.getParameter("deptId")!=null && !request.getParameter("deptId").equals("")){
				deptID		=	request.getParameter("deptId");
			}
			if(request.getParameter("testNameID")!=null && !request.getParameter("testNameID").equals("")){
				testName		=	request.getParameter("testNameID");
			}
			if(request.getParameter("status")!=null && !request.getParameter("status").equals("")){
				status		=	request.getParameter("status");
			}
				if(status.equalsIgnoreCase("ResultEntered")){
					nuearMdAuthList 			         =  nuclearMdDao.nuclearMdauthsearch(patID,fDate,tDate,deptID,testName,status);
			 	}
				if(status.equalsIgnoreCase("Authorized")){
	 				  nuearMdAuthList 		=	nuclearMdDao.nuclearMdautherizedsearch(patID,fDate,tDate,deptID,testName,status);
				}
				if(status.equalsIgnoreCase("De-Authorized")){
					nuearMdAuthList 	=  nuclearMdDao.nuclearMDedAuthsearch(patID,fDate,tDate,deptID,testName,status);
		 		}
				if(status.equalsIgnoreCase("All")){
					nuearMdAuthList 			         =  nuclearMdDao.nuclearMdauthsearch(patID,fDate,tDate,deptID,testName,status);
					sampleradiologyListExt           =  nuclearMdDao.nuclearMdautherizedsearch(patID,fDate,tDate,deptID,testName,status);
					for(NuclearMedPatientResultTbl rprTbl:sampleradiologyListExt)
					{
						nuearMdAuthList.add(rprTbl);
					}
					sampleradiologyListExt1          =  nuclearMdDao.nuclearMDedAuthsearch(patID,fDate,tDate,deptID,testName,status);
					for(NuclearMedPatientResultTbl rprTbl:sampleradiologyListExt1)
					{
						nuearMdAuthList.add(rprTbl);
					}
		 		}
		 		if(nuearMdAuthList.size()!=0){
		 				request.setAttribute("nuearMdAuthList",nuearMdAuthList);
		 		}else{
		 			request.setAttribute("Message","No result found");
		 		}
		 		request.setAttribute("PatId",patID);
				request.setAttribute("nuclearMdfromDate",fDate);
				request.setAttribute("nuclearMdtoDate", tDate);
				request.setAttribute("nuclearMdtestName", testName);
				
				request.setAttribute("statusType", request.getParameter("status"));
				request.setAttribute("AUTH","AUTH");
			}catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
				e.printStackTrace();
			}
			return mapping.findForward("success");
	}
	
	public ActionForward resultDeauthorised(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		
		try{
			int tableLength	=	0;
			if(request.getParameter("containerDetailsTblLength")!=null && !request.getParameter("containerDetailsTblLength").equals("")){
				tableLength	=	Integer.parseInt(request.getParameter("containerDetailsTblLength"));
			}
			HttpSession userSession	=	request.getSession(false);
			UserProfilesTbl user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
			String genBy				=	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
				genBy				=	genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
				genBy				=	genBy+" "+user.getEmpDetailsTbl().getFirstName();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMiddleName()!=null){
				genBy				=	genBy+" "+user.getEmpDetailsTbl().getMiddleName();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
				genBy				=	genBy+" "+user.getEmpDetailsTbl().getLastName();
			}
			for (int i = 1; i <= tableLength; i++) {
				
				if(request.getParameter("authCheckId"+i)!=null && request.getParameter("authCheckId"+i).equalsIgnoreCase("on")){
					NuclearMedPatResultAuthTbl  bean    =   new NuclearMedPatResultAuthTbl();
					NuclearMedPatientResultTbl   npr                 =   new NuclearMedPatientResultTbl();
					npr.setPatientResultId(request.getParameter("resultId"+i));
					bean.setNuclearMedPatientResultTbl(npr);
					
					if(request.getParameter("reasonDeAuth"+i)!=null){
						bean.setReasonDeAuthorised(request.getParameter("reasonDeAuth"+i));
					}
					if(request.getParameter("finalCmt"+i)!=null){
						bean.setFinalComment(request.getParameter("finalCmt"+i));
					}
					if(request.getParameter("status").equalsIgnoreCase("ResultEntered")){
						bean.setAuthorised(false);
						
						long serverTime 					=	System.currentTimeMillis(); // Get current server time.
						java.util.Date resultdate 			=	new java.util.Date(serverTime);
						bean.setGeneratedDate(resultdate);
						bean.setGeneratedBy(genBy);
						bean.setGeneratedTime(resultdate);
						int year = Calendar.getInstance().get(Calendar.YEAR);
						synchronized (this) {
							String id 			=	util.getCurrentRunningNumber(2428,year,user.getMasterServiceEntityTbl().getServiceEntityId());
							if(id!=null && !id.equals("")){
								bean.setId(id);
							    boolean saveflag	=	util.save(bean);
							    if(saveflag){
								   util.updateCurrentRunningNumber(2428,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
								   request.setAttribute("Message","Result successfully De-Authorised");
								   
								   String epiSerRenID = util.getIDFromDesc("patientResultId", "nuclearMedPatAckTbl.episodeServiceRenderedTbl.serviceRenderedId", "NuclearMedPatientResultTbl",request.getParameter("resultId"+i));
									if(epiSerRenID!=null){
									 nuclearMdDao.updateEpisodeServiceRendered(epiSerRenID,"De-Authorised");
									}
							   }else{
									request.setAttribute("Message","Waiting State");
							   }
						   }
						}
					}else{
						if(nuclearMdDao.updateAuthorisation(bean)){
						    request.setAttribute("Message","Result successfully De-Authorised");
						    String epiSerRenID = util.getIDFromDesc("patientResultId", "nuclearMedPatAckTbl.episodeServiceRenderedTbl.serviceRenderedId", "NuclearMedPatientResultTbl",request.getParameter("resultId"+i));
							if(epiSerRenID!=null){
								 nuclearMdDao.updateEpisodeServiceRendered(epiSerRenID,"De-Authorised");
							}
						}else{
							request.setAttribute("Message","Waiting State");
						}
				   } 
				}
			}		
	    }catch (Exception e) {
			 util.printStackTraceMessage(e);
				log.error(e);
			e.printStackTrace();
		}

		    request.setAttribute("statusType", request.getParameter("status"));
			return mapping.findForward("success");
	     }
	
	
	public ActionForward nuclearMdauthsave(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		   
		   
		   UserProfilesTbl  user=null;
		   try{
				int tableLength	=	0;
				if(request.getParameter("containerDetailsTblLength")!=null && !request.getParameter("containerDetailsTblLength").equals("")){
					tableLength	=	Integer.parseInt(request.getParameter("containerDetailsTblLength"));
				}
				HttpSession userSession	=	request.getSession(false);
				user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
				if(userSession.getAttribute("LoginUser") != null) {
				}
				if(userSession.getAttribute("LoginDetails") != null) {
					user=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
				}
				String genBy				=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
					genBy				=	genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getFirstName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMiddleName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getMiddleName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getLastName();
				}
				
				for (int i = 1; i <= tableLength; i++) {
					if(request.getParameter("authCheckId"+i)!=null && request.getParameter("authCheckId"+i).equalsIgnoreCase("on")){
						NuclearMedPatResultAuthTbl  bean    =   new NuclearMedPatResultAuthTbl();
						NuclearMedPatientResultTbl   npr                 =   new NuclearMedPatientResultTbl();
						npr.setPatientResultId(request.getParameter("resultId"+i));
						
						bean.setNuclearMedPatientResultTbl(npr);
						bean.setAuthorised(true);
						if(request.getParameter("finalCmt"+i)!=null){
							bean.setFinalComment(request.getParameter("finalCmt"+i));
						}
						long serverTime 					=	System.currentTimeMillis(); // Get current server time.
						java.util.Date resultdate 			=	new java.util.Date(serverTime);
						bean.setGeneratedDate(resultdate);
						bean.setGeneratedBy(genBy);
						bean.setGeneratedTime(resultdate);
						bean.setUserProfilesTbl(user);
						int year = Calendar.getInstance().get(Calendar.YEAR);
						synchronized (this) {
							String id 			=	util.getCurrentRunningNumber(2428,year,user.getMasterServiceEntityTbl().getServiceEntityId());
							if(id!=null && !id.equals("")){
								bean.setId(id);
							    boolean saveflag	=	util.save(bean);
							    if(saveflag){
							    	
								   util.updateCurrentRunningNumber(2428,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
								   request.setAttribute("Message","Result successfully Authorised");
								   String epiSerRenID = util.getIDFromDesc("patientResultId", "nuclearMedPatAckTbl.episodeServiceRenderedTbl.serviceRenderedId", "NuclearMedPatientResultTbl",request.getParameter("resultId"+i));
									if(epiSerRenID!=null){
									 nuclearMdDao.updateEpisodeServiceRendered(epiSerRenID,"Authorised");
									}
							   }else{
									request.setAttribute("Message","Waiting State");
							   }
						   }
						}	
						
					}
				}
			}catch (Exception e) {
				   util.printStackTraceMessage(e);
				   request.setAttribute("Message","Transaction Failed");
					log.error(e);
				   e.printStackTrace();
			   }

		   request.setAttribute("statusType", request.getParameter("status"));
		   return mapping.findForward("success");
		}   
		
	public ActionForward nuclearMdPrintSearch(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		ArrayList<NuclearMedPatientResultTbl>	nuclearMdPrintSearch	=	new ArrayList<NuclearMedPatientResultTbl>();
		ArrayList<NuclearMedPatientResultTbl>	nuclearMdPrintSearch3	=	new ArrayList<NuclearMedPatientResultTbl>();
		ArrayList<NuclearMedPatientResultTbl>	nuclearMdPrintSearch2	=	new ArrayList<NuclearMedPatientResultTbl>();
		ArrayList<NuclearMedPatientResultTbl>	nuclearMdPrintSearch1	=	new ArrayList<NuclearMedPatientResultTbl>();
		try{
			
			String patID	=	"";
			Date fDate	=	null;
			Date tDate	=	null;
			String deptID	=	"";
			String testName = "";
			String status	=	"";
			if(request.getParameter("patientID")!=null && !request.getParameter("patientID").equals("")){
				patID		=	request.getParameter("patientID");
			}
			if(request.getParameter("dateFrom")!=null && !request.getParameter("dateFrom").equals("")){
				fDate		=	util.convertStringToDateFormat(request.getParameter("dateFrom"));
			}
			if(request.getParameter("dateTo")!=null && !request.getParameter("dateTo").equals("")){
				tDate		=	util.convertStringToDateFormat(request.getParameter("dateTo"));
			}
			if(request.getParameter("deptId")!=null && !request.getParameter("deptId").equals("")){
				deptID		=	request.getParameter("deptId");
			}
			if(request.getParameter("testNameID")!=null && !request.getParameter("testNameID").equals("")){
				testName		=	request.getParameter("testNameID");
			}
			if(request.getParameter("status")!=null && !request.getParameter("status").equals("")){
				status		=	request.getParameter("status");
			}
			
			if(status.equals("Printable")){
				
				nuclearMdPrintSearch 				= 	nuclearMdDao.nuclearMdPrintSearch(patID,fDate,tDate,deptID,testName,status);
		    }else{
		    	   nuclearMdPrintSearch 			= 	nuclearMdDao.nuclearMdackpendingsearch(patID,fDate,tDate,deptID,testName,status,request);
				   nuclearMdPrintSearch3 			= 	nuclearMdDao.nuclearMdresultacksearch(patID,fDate,tDate,deptID,testName,status);
				   for(NuclearMedPatientResultTbl rprTbl:nuclearMdPrintSearch3)
					   nuclearMdPrintSearch.add(rprTbl);
				   nuclearMdPrintSearch2 			=	nuclearMdDao.nuclearMdautherizedsearch(patID,fDate,tDate,deptID,testName,status);
				   for(NuclearMedPatientResultTbl rprTbl:nuclearMdPrintSearch2)
					   nuclearMdPrintSearch.add(rprTbl);
				   nuclearMdPrintSearch1 			= 	nuclearMdDao.nuclearMDedAuthsearch(patID,fDate,tDate,deptID,testName,status);
				   for(NuclearMedPatientResultTbl rprTbl:nuclearMdPrintSearch1)
					   nuclearMdPrintSearch.add(rprTbl);
				}
			request.setAttribute("PatId",patID);
			request.setAttribute("nuclearMedicinefromDate",fDate);
			request.setAttribute("nuclearMedicinetoDate", tDate);
			request.setAttribute("nuclearMedicinetestName", testName);
			request.setAttribute("nuclearMedicinePrintSearch", nuclearMdPrintSearch);
			request.setAttribute("SC",status);
		}catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("success");
	 }
	
	//added by venky :Nuclear Medicine Rejection
	public ActionForward rejectAknowledge(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception {
		
		
		String patID	=	"";
		Date	 fDate	=	null;
		Date 	tDate	=	null;
		String deptID	=	"";
		if(request.getParameter("patientID")!=null && !request.getParameter("patientID").equals("")){
			patID		=	request.getParameter("patientID");
		}
		if(request.getParameter("dateFrom")!=null && !request.getParameter("dateFrom").equals("")){
			fDate		=	util.convertStringToDateFormat(request.getParameter("dateFrom"));
			
		}
		if(request.getParameter("dateTo")!=null && !request.getParameter("dateTo").equals("")){
			tDate		=	util.convertStringToDateFormat(request.getParameter("dateTo"));
		}
		if(request.getParameter("deptId")!=null && !request.getParameter("deptId").equals("")){
			deptID		=	request.getParameter("deptId");
		}
		if(request.getParameter("status")!=null && !request.getParameter("status").equals("")){
			
		}
		
		boolean saveRejflag	=	false;
		try{
			int tableLength	=	0;
			if(request.getParameter("containerDetailsTblLength")!=null && !request.getParameter("containerDetailsTblLength").equals("")){
				tableLength	=	Integer.parseInt(request.getParameter("containerDetailsTblLength"));
			}
			HttpSession userSession	=	request.getSession(false);
			UserProfilesTbl user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
			String genBy				=	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
				genBy				=	genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
				genBy				=	genBy+" "+user.getEmpDetailsTbl().getFirstName();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMiddleName()!=null){
				genBy				=	genBy+" "+user.getEmpDetailsTbl().getMiddleName();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
				genBy				=	genBy+" "+user.getEmpDetailsTbl().getLastName();
			}
			
			for (int i = 1; i <= tableLength; i++) {
				if(request.getParameter("labcheckID"+i)!=null && request.getParameter("labcheckID"+i).equalsIgnoreCase("on")){
					
					if(request.getParameter("acknowledgementID"+i)!=null && request.getParameter("acknowledgementID"+i).equalsIgnoreCase("Acknowledge")){
						saveRejflag	=	nuclearMdDao.updateRejAckmnt(request.getParameter("patientId"+i), request.getParameter("episodeId"+i), request.getParameter("orderId"+i), request.getParameter("serviceRenderedID"+i),request.getParameter("outSouuce"+i),request.getParameter("vendorID"+i),genBy,request.getParameter("rejectionID"+i));
					}
					if(saveRejflag){
					   nuclearMdDao.updateEpisodeServiceRenderedForRej(request.getParameter("patientId"+i), request.getParameter("episodeId"+i), request.getParameter("orderId"+i), request.getParameter("serviceRenderedID"+i));
					}
				}
			}
			if(saveRejflag){
				request.setAttribute("status","Sample Rejected Successfully");
			}else{
				request.setAttribute("status","Waiting State");
			}
			request.setAttribute("PatId",patID);
			request.setAttribute("labfromDate",fDate);
			request.setAttribute("labtoDate", tDate);
			request.setAttribute("labdeptID", deptID);
			request.setAttribute("statusType", request.getParameter("status"));
		}catch(Exception e){
			util.printStackTraceMessage(e);
			request.setAttribute("status","Transaction Failed");
			log.error(e);
		}
		return mapping.findForward("success");
	}
	

}
