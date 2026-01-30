package com.cgsl.neura.finance;

import java.util.ArrayList;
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
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.utility.Utility;

@SuppressWarnings({"unchecked","unlikely-arg-type"})
public class RtChangeServicePriceDBAction extends DispatchAction {
	org.apache.log4j.Logger		log	=	Logger.getLogger(RtChangeServicePriceDBAction.class);
	RtChangeServicePriceDAO		dao	=	new RtChangeServicePriceDAO();
	Utility util=Utility.getInstance();
	public  ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		ArrayList<EpisodeServiceRenderedTbl>	list	=	null;
		try{
			String patientId	=	request.getParameter("patientId");
			String episodeId	=	request.getParameter("episodeId");
			String episodeType	=	request.getParameter("episodeType");
			String payerType	=	util.getPatientPayerType(patientId, episodeId);
			list				=	dao.getServiceList(patientId,episodeId,episodeType);
			String bedname		="";
			String docName		="";
			Date adate			=null;
			Double deposit=0.0;
			Double dueAmount=0.0;
			Double totalAmount=0.0;
			Double advanceAmount=0.0;
			Double approvlaAmount=0.0;
			Double dicsount=0.0;
			Double sum=dao.getDrugsSum(episodeId);
			Double chemoSum=dao.getChemoDrugsSum(episodeId);
			Double otSum=dao.getOtDrugsSum(episodeId);
			String whitecardNo="";
			String bedCategory		=	"";
			String bedNameCategory  =	"";
			String md				=	"";
			deposit			=	dao.getDeposit(patientId);
			advanceAmount	=	dao.getAdvance(patientId,episodeId);
			approvlaAmount  =   dao.getApprovalAmount(patientId, episodeId);
			dicsount		=   dao.getDiscount(patientId, episodeId);
			whitecardNo		=   dao.getWhiteCardNumber(patientId);
			bedname			=   dao.getBedName(patientId, episodeId);
			totalAmount		=   dao.getTotAmount(patientId,episodeId);
			docName			=   dao.getDocName(patientId,episodeId);
			dueAmount		=   totalAmount-advanceAmount-dicsount; 
			bedCategory		=	dao.getBedCategory(patientId, episodeId);
			md				=	dao.getMdStatus(patientId, episodeId);
					
			bedNameCategory	=	bedname+"-"+bedCategory;
			
			
			if(list != null && list.size()>0){
				request.setAttribute("list", list);
				request.setAttribute("payerType", payerType);
				request.setAttribute("bedname", bedNameCategory);
				request.setAttribute("deposit", deposit);
				request.setAttribute("advanceAmount", advanceAmount);
				request.setAttribute("approvlaAmount", approvlaAmount);
				request.setAttribute("dicsount", dicsount);
				request.setAttribute("whitecardNo", whitecardNo);
				request.setAttribute("totalAmount", totalAmount);
				request.setAttribute("dueAmount", dueAmount);
				request.setAttribute("docName", docName);
				request.setAttribute("adate", adate);
				request.setAttribute("md", md);
				if(sum!=null && !sum.equals("") && sum>0){
					request.setAttribute("sum", sum);
				}
				if(chemoSum!=null && !chemoSum.equals("") && chemoSum>0){
					request.setAttribute("chemoSum", chemoSum);
				}
				if(otSum!=null && !otSum.equals("") && otSum>0){
					request.setAttribute("otSum", otSum);
				}
			}else{
				request.setAttribute("status", "There is No Record With This Search Criteria");
			}
			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	public  ActionForward updatePrice(ActionMapping mapping,ActionForm form, HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		try{
			Integer	noServices	=	0;
			String	patientId	=	"";
			String	episodeId	=	"";
			HttpSession session =	request.getSession(false);
			UserProfilesTbl user=(UserProfilesTbl)session.getAttribute("LoginDetails");
			PatientDetailsTbl pat			=	null;
			EpisodeDetailsTbl epd			=	null;
			EmpDetailsTbl conEmp				=	null;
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
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				pat				=	new PatientDetailsTbl();
				patientId		=	request.getParameter("patientId");
				pat.setPatientId(request.getParameter("patientId"));
			}
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
				epd             = 	new EpisodeDetailsTbl();
				epd.setEpisodeId(request.getParameter("episodeId"));
				episodeId		=	request.getParameter("episodeId");
			}
			if(request.getParameter("noofServices")!=null && !request.getParameter("noofServices").equals("")){
				noServices	=	Integer.parseInt(request.getParameter("noofServices"));
			}
			boolean	flag	=	false;
			String episodeType="";
			ArrayList<EpisodeServiceRenderedTbl> discList	=	new ArrayList<EpisodeServiceRenderedTbl>();
			for(int i=1;i<=noServices;i++){
				if(request.getParameter("serviceRenderId"+i)!=null && !request.getParameter("serviceRenderId"+i).equals("")){
					EpisodeServiceRenderedTbl bean		=	(EpisodeServiceRenderedTbl)util.getObject("EpisodeServiceRenderedTbl", "serviceRenderedId", "", Integer.parseInt(request.getParameter("serviceRenderId"+i)), 0);
					if(bean.getEpisodeDetailsTbl().getEpisodeType()!=null){
						episodeType=bean.getEpisodeDetailsTbl().getEpisodeType();
					}
					if(request.getParameter("serviceRenderId"+i)!=null && !request.getParameter("serviceRenderId"+i).equals("")){
						bean.setServiceRenderedId(Integer.parseInt(request.getParameter("serviceRenderId"+i)));
					}
					if(conEmp==null){
						conEmp=bean.getEpisodeDetailsTbl().getEmpDetailsTbl();
					}
					boolean serviceAliasFlag=false;
					boolean serviceCodeFlag=false;
					boolean servicePriceFlag=false;
					if(bean.getServiceAlias()!=null && !bean.getServiceAlias().equalsIgnoreCase(request.getParameter("modifySerAlias"+i))){
						serviceAliasFlag=true;
					}
					if(bean.getServiceCode()!=null && !bean.getServiceCode().equalsIgnoreCase(request.getParameter("modifySerCode"+i))){
						serviceCodeFlag=true;
					}
					double modifySerP = 0.0;
					if(request.getParameter("modifySerPrice"+i)!=null && !request.getParameter("modifySerPrice"+i).equals("")){
						modifySerP =	Double.parseDouble(request.getParameter("modifySerPrice"+i));
					}
					if(bean.getServicePrice()!=modifySerP){ 
						servicePriceFlag=true;
					}
					if(servicePriceFlag && bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("BEDC000001")){
						bean.setRoomCharges(0.00);
						bean.setMedicalSupportFacility(0.00);
						bean.setAddnlMedicalSupportFacility(0.00);
						bean.setNursingCare(0.00);
						bean.setAddnlNursingCare(0.00);
						bean.setLuxuryTaxAmount(0.00);
					}
					if(serviceAliasFlag || serviceCodeFlag || servicePriceFlag){
						bean.setUpdatedBy(genBy);
						bean.setUpdatedDate(new Date(System.currentTimeMillis()));
					}
					bean.setServiceCode(request.getParameter("modifySerCode"+i));
					bean.setServiceAlias(request.getParameter("modifySerAlias"+i));
					bean.setServicePrice(modifySerP);
					if(request.getParameter("deleteService"+i)!=null && !request.getParameter("deleteService"+i).equals("")){
						bean.setDeleteFlag((byte)0);
					}
					bean.setDiscountHeaderTbl(null);
					bean.setDiscountFlag((byte)0);
					flag=util.update(bean);
					if(episodeType.equalsIgnoreCase("emg") && (bean.getDeleteFlag()==0 ||  servicePriceFlag)){
						discList.add(bean);
					}
				}
			}
			if(episodeType.equalsIgnoreCase("rtd")){
				dao.deleteDiscountAntPaymentApportionmentItems(patientId,episodeId);
			}
			
			if(flag){
				request.setAttribute("status", "Services Updated Successfully");
			}else{
				request.setAttribute("status", "Failed to Modify Services");
			}
			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	
	
}
