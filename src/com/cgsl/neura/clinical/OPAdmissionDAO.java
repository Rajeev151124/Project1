package com.cgsl.neura.clinical;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionMapping;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.DiscountHeaderTbl;
import com.cgsl.neura.bean.DiscountServiceDetailsTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.MasterMaterialGroupSpTbl;
import com.cgsl.neura.bean.MsMatServiceHeaderSpTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.finance.DiscountTypeDao;
import com.cgsl.neura.finance.PaymentDAO;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

@SuppressWarnings({"unchecked","unlikely-arg-type","rawtypes"})
public class OPAdmissionDAO {
	Utility util							=	Utility.getInstance();
	org.apache.log4j.Logger log				=	Logger.getLogger(OPAdmissionDAO.class);
	PaymentDAO dao									=	new PaymentDAO();
	LabRadiologyXmlCreator xmlDao					=	new LabRadiologyXmlCreator();
	DiscountTypeDao pDao = new DiscountTypeDao();
	  String prefix = util.getPrefix();
	public String saveDiscount(String patientId,String episodeId,HttpServletRequest request,HttpServletResponse response,ActionMapping mapping,double amount,double discAmt1,String authorised,String remarks,int noServices,EpisodeServiceRenderedTbl orderVO) throws IOException,ServletException {		
			
			Utility util 			= 	Utility.getInstance();
			boolean flag2           =   false;
			ArrayList serList 		= 	new ArrayList();
			boolean updFlag 		= 	false;
			String id               =   "";
			HttpSession session		=	request.getSession(false);
			int year 				= 	Calendar.getInstance().get(Calendar.YEAR);
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			EpisodeServiceRenderedTbl  episode    = new EpisodeServiceRenderedTbl();
			DiscountServiceDetailsTbl cc 		= 	new DiscountServiceDetailsTbl();
			EpisodeServiceRenderedTbl desrVO1 	= 	new EpisodeServiceRenderedTbl();
			DiscountHeaderTbl discvo 		= 	new DiscountHeaderTbl();
			PatientDetailsTbl pat 	=	new PatientDetailsTbl();
			MasterMaterialGroupSpTbl  maGroup	=	null;
			String discountId="";
			try {
				double totalFinalDisAmt		=	0.00;
				double price=0.00;
				int qty	=0;
				double tempDiscAmt=0.00;
				
							pat.setPatientId(patientId);
							discvo.setPatientDetailsTbl(pat);
							String genBy				=	user.getUserName()+"-";
							if(user.getEmpDetailsTbl()!=null){
								genBy				=	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
							}
							discvo.setGeneratedBy(genBy);
							Date date				=	new Date();					
							Calendar cal 			= 	Calendar.getInstance();
							discvo.setGeneratedDate(date);
							discvo.setGeneratedTime(cal.getTime());
							tempDiscAmt		=	discAmt1;
							discvo.setTotalDiscountAmount(discAmt1);				
							discvo.setAuthorisedBy(authorised);
							discvo.setRemarks(remarks);
							discvo.setIsMultipleDiscount((byte)0);			
							EpisodeDetailsTbl  epi 	= 	new EpisodeDetailsTbl();
							epi.setEpisodeId(episodeId);
							discvo.setEpisodeDetailsTbl(epi);
						    discvo.setDiscountOn("TBA");
						    discvo.setBillFlag("prebill");
							id = util.getCurrentRunningNumber(1029,year,user.getMasterServiceEntityTbl().getServiceEntityId());				
							discvo.setDiscountId(id);	
							discountId=id;
							boolean flag  			= 	pDao.insertintoDischeader(discvo);
							if(flag) {
								util.updateCurrentRunningNumber(1029,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
							}
							if(flag) {	
									    cc.setDiscountHeaderTbl(discvo);
									    if(orderVO.getMasterMaterialGroupSpTbl()!=null && orderVO.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()!=null){
									    maGroup =   new MasterMaterialGroupSpTbl();
										maGroup.setMaterialGroupSpId(orderVO.getMasterMaterialGroupSpTbl().getMaterialGroupSpId());
										cc.setMasterMaterialGroupSpTbl(maGroup);
							            }
									    if(orderVO.getMsMatServiceHeaderSpTbl()!=null && orderVO.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()!=null){
										MsMatServiceHeaderSpTbl	service	=	new	MsMatServiceHeaderSpTbl();
										service.setMaterialServiceSpId(orderVO.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId());
										cc.setMsMatServiceHeaderSpTbl(service);
									    }
									    if(orderVO.getServiceRenderedId()!=null){
									    	episode.setServiceRenderedId(orderVO.getServiceRenderedId());
									    }
										cc.setEpisodeServiceRenderedTbl(episode);
									
										price	=	orderVO.getServicePrice();
										qty	    =	orderVO.getQuantity();
									
									double percentage	=	((price*qty)/amount)*100;//discount calculation
									double disc			=	(discAmt1*percentage)/100;
									double roundOffDis	=	 Math.round(disc*100.0)/100.0;
									tempDiscAmt			=	tempDiscAmt	-	roundOffDis;
									tempDiscAmt		=	 Math.round(tempDiscAmt*100.0)/100.0;
									roundOffDis		=	roundOffDis + tempDiscAmt;
									totalFinalDisAmt	=	totalFinalDisAmt	+ roundOffDis;
									cc.setDiscountPercentage(percentage);
									cc.setDiscountAmount(roundOffDis);//discount per service
									desrVO1.setDiscountFlag((byte)1);
									desrVO1.setDiscountHeaderTbl(discvo);						 	
									updFlag	=	pDao.save(cc);
									serList.add(episode);
								
								if(updFlag){
									flag2 = pDao.updateServRenderedTable(serList,desrVO1);
								}
							}
						if(flag2) {				
							request.setAttribute("status", "Saved Sucessfully "+id);
							request.setAttribute("payDivPatientId",patientId);
							request.setAttribute("payDivEpisodeId",episodeId);
						}else{
							request.setAttribute("status", "Saving Failed "+id);
						}
			}catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return discountId;
		}
	  public EntityWithPageCount searchEpisode(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat) {
			
			SimpleDateFormat sdf						=	new SimpleDateFormat(datFormat);
			//List<EpisodeDetailsTbl> screeningList		= 	null;
			List<Object[]> screeningList		= 	null;
			int size									=	0;
			Date   tDate = null;
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
				tDate=cal2.getTime();
			}
			Session session  			=	HibernateUtil.getSessionFactory().openSession();
			try{						
				session.beginTransaction(); 
				StringBuffer queryBuf  		= 	new StringBuffer("select e.generatedDate,e.patientDetailsTbl.patientId,concat(e.patientDetailsTbl.firstName,concat(e.patientDetailsTbl.middleName),concat(e.patientDetailsTbl.lastName)),e.episodeId,e.episodeType,e.generatedDate,e.status,e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patienGroup,e.remarks from EpisodeDetailsTbl e where episodeType='opd' ");
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					queryBuf.append(" and e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
				}
				if(searchString!=null && !searchString.equals("")){
					queryBuf.append(" and ");
					queryBuf.append(" ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%')  or (UPPER(e.episodeId) like '%"+searchString+"%') or (UPPER(e.episodeType) like '%"+searchString+"%') or (UPPER(e.status) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%'))");
				}
				
				switch(sortColumn) {
					case 0:
						String sortD=sortDirection.equals("asc") ? "desc" : "asc";
						queryBuf.append(" order by e.generatedDate "+sortD+"");
						break;
					case 1:
						queryBuf.append(" order by e.patientDetailsTbl.patientId "+sortDirection+"");
						break;
					case 2:
						queryBuf.append(" order by e.patientDetailsTbl.firstName "+sortDirection+"");
						break;	
					case 3:
						queryBuf.append(" order by e.episodeId "+sortDirection+"");
						break;
					case 4:
						queryBuf.append(" order by e.episodeType "+sortDirection+"");
						break;
					case 5:
						queryBuf.append(" order by e.generatedDate "+sortDirection+"");
						break;	
					case 6:
						queryBuf.append(" order by e.status "+sortDirection+"");
						break;
					case 7:
						queryBuf.append(" order by e.patientDetailsTbl.masterGenderTbl.genderDesc "+sortDirection+"");
						break;
					case 8:
						queryBuf.append(" order by e.patienGroup "+sortDirection+"");
						break;
				}
				String query			=	queryBuf.toString();
				StringBuffer queryBuf1  		= 	new StringBuffer("select count(e.episodeId) from EpisodeDetailsTbl e where episodeType='opd'");
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					queryBuf1.append(" and e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
				}
				if(searchString!=null && !searchString.equals("")){
					queryBuf1.append(" and ");
					queryBuf1.append(" ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%')  or (UPPER(e.episodeId) like '%"+searchString+"%') or (UPPER(e.episodeType) like '%"+searchString+"%') or (UPPER(e.status) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%'))");
				}
				Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
				if(listSize!=null){
					size	=	listSize.intValue();
				}
				Query qry = session.createQuery(query).setMaxResults(pageSize);
				qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
				screeningList = (List<Object[]>) qry.list();
				session.getTransaction().commit();
			} catch(Exception e){
				session.getTransaction().rollback();
				log.error(e);
			}
			finally {
		         if(session.isOpen()){
	        	 	session.close();
		         }
			}
			return new EntityWithPageCount(screeningList, size);
		}
}