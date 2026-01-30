package com.cgsl.neura.clinical;

import java.io.StringWriter;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.LabCommentsTbl;
import com.cgsl.neura.bean.LabOrganResultTbl;
import com.cgsl.neura.bean.LabResultMcTbl;
import com.cgsl.neura.bean.LabResultTempTbl;
import com.cgsl.neura.bean.LabSampleMcTbl;
import com.cgsl.neura.bean.LaboratoryVO;
import com.cgsl.neura.bean.MasterAntibioticsTbl;
import com.cgsl.neura.bean.MasterCollectionRouteTbl;
import com.cgsl.neura.bean.MasterCollectionSiteTbl;
import com.cgsl.neura.bean.MasterContainerTypeTbl;
import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.bean.MasterOrganismTbl;
import com.cgsl.neura.bean.MasterTestParametersTbl;
import com.cgsl.neura.bean.MasterTestTbl;
import com.cgsl.neura.bean.MsMatServiceHeaderSpTbl;
import com.cgsl.neura.bean.PackageGroupTestTbl;
import com.cgsl.neura.bean.ParametersValueTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.dao.UtilityDAO;
import com.cgsl.neura.login.ExpiryDateCheck;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

/**
 * Nov 26, 2014
 * @author Govindaraju V
 * @version
 */
@SuppressWarnings({"unchecked","unlikely-arg-type","rawtypes"})

public class LabInterFaceDAO {
	Utility util 					= 	Utility.getInstance();
	UtilityDAO udao 				= 	UtilityDAO.getInstance();
	SimpleDateFormat sdfGlobal	 	=	new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdf			=	new SimpleDateFormat("MM/dd/yyyy hh:mma");
	SimpleDateFormat sdf1			=	new SimpleDateFormat("dd/MM/yyyy");
	org.apache.log4j.Logger log		=	Logger.getLogger(LabInterFaceDAO.class);
	
	
	public String sampleCollectionXMLCreation(ArrayList<LaboratoryVO> list,HttpServletRequest request) {
		
		
		String xmlData	=	"";
		String computerName = "";
		String remoteAddress = request.getRemoteAddr();
		InetAddress inetAddress;
		try {
			inetAddress = InetAddress.getByName(remoteAddress);
			computerName = inetAddress.getHostName();
		} catch (UnknownHostException e) {
			util.printStackTraceMessage(e);
			e.printStackTrace();
		}
		try {
			DocumentBuilderFactory docFactory = DocumentBuilderFactory.newInstance();
			DocumentBuilder docBuilder = docFactory.newDocumentBuilder();
		
			Document doc = docBuilder.newDocument();
			Element HL7Message= doc.createElement("SampleCollection");
			doc.appendChild(HL7Message);
			if(list!=null && list.size()>0){
				
				for (LaboratoryVO vo	:list) {
					
					Element MSH = doc.createElement("SampleInformation");
					HL7Message.appendChild(MSH);
					
					Element patElement = doc.createElement("PatientID");
					patElement.appendChild(doc.createTextNode(vo.getPatientId()));
					MSH.appendChild(patElement);
					
					Element epiElement = doc.createElement("EpisodeID");
					epiElement.appendChild(doc.createTextNode(vo.getEpisodeId()));
					MSH.appendChild(epiElement);
					
					Element orderElement = doc.createElement("OrderID");
					orderElement.appendChild(doc.createTextNode(vo.getOrderId()));
					MSH.appendChild(orderElement);
					
					Element conElement = doc.createElement("ContainerID");
					conElement.appendChild(doc.createTextNode(vo.getContainerID()));
					MSH.appendChild(conElement);
					
					Element conNameElement = doc.createElement("ContainerName");
					conNameElement.appendChild(doc.createTextNode(vo.getContainerName()));
					MSH.appendChild(conNameElement);
					
					Element sysElement = doc.createElement("SystemName");
					
					sysElement.appendChild(doc.createTextNode(computerName));
					MSH.appendChild(sysElement);
				}
			}
			TransformerFactory transformerFactory = TransformerFactory.newInstance();
			Transformer transformer = transformerFactory.newTransformer();
			StringWriter writer = new StringWriter();
			transformer.transform(new DOMSource(doc), new StreamResult(writer));
			xmlData = writer.getBuffer().toString();
			

		 } catch (Exception pce) {
			util.printStackTraceMessage(pce);
			log.error(pce);
		 } 
		 return xmlData;
	}
	public boolean saveCollectedSample(ArrayList<LaboratoryVO> sampleList,HttpServletRequest request,Hashtable ht ){
		
		
		boolean flag				= 	false;
		try{
			LabSampleMcTbl bean		= 	null;
			MsMatServiceHeaderSpTbl panelBean	=	null;
			MsMatServiceHeaderSpTbl groupBean	=	null;
			MasterTestTbl testBean				=	null;
			EpisodeServiceRenderedTbl epSer		=	null;
			EmpDetailsTbl	emp					=	null;
			MasterCollectionRouteTbl route		=	null;
			MasterContainerTypeTbl container	=	null;
			MasterCollectionSiteTbl	csite		=	null;
			EpisodeDetailsTbl episode			=	null;
			PatientDetailsTbl pat				=	null;
			MasterTestParametersTbl	param		=	null;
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
			for (LaboratoryVO vo	: sampleList) {
				bean		= 	new LabSampleMcTbl();
				panelBean	=	new MsMatServiceHeaderSpTbl();
				groupBean	=	new MsMatServiceHeaderSpTbl();
				testBean	=	new MasterTestTbl();
				epSer		=	new EpisodeServiceRenderedTbl();
				emp			=	new EmpDetailsTbl();
				route		=	new MasterCollectionRouteTbl();
				container	=	new MasterContainerTypeTbl();
				csite		= 	new MasterCollectionSiteTbl();
				episode		=	new EpisodeDetailsTbl();
				pat			=	new PatientDetailsTbl();
				param		=	new MasterTestParametersTbl();
				pat.setPatientId(vo.getPatientId());
				bean.setPatientDetailsTbl(pat);
				episode.setEpisodeId(vo.getEpisodeId());
				bean.setEpisodeDetailsTbl(episode);
				bean.setOrderID(vo.getOrderId());
				bean.setBarcodeID(vo.getBarcodeId());
				String serRenID	=	vo.getServiceRenderID().substring(3);
				epSer.setServiceRenderedId(Integer.parseInt(serRenID));
				bean.setEpisodeServiceRenderedTbl(epSer);
				if(vo.getPanelID()!=null && !vo.getPanelID().equals("")){
					panelBean.setMaterialServiceSpId(vo.getPanelID());
					bean.setMsMatServiceHeaderSpTblPanel(panelBean);
				}
				if(vo.getGroupID()!=null && !vo.getGroupID().equals("")){
					groupBean.setMaterialServiceSpId(vo.getGroupID());
					bean.setMsMatServiceHeaderSpTblGroup(groupBean);
				}
				String testId	=	util.getIDFromDesc("msMatServiceHeaderSpTbl.materialServiceSpId", "testId", "MasterTestTbl", vo.getTestID());
			   testBean.setTestId(Integer.parseInt(testId));
				bean.setMasterTestTbl(testBean);
				container.setContainerTypeId(Integer.parseInt(vo.getContainerID()));
				bean.setMasterContainerTypeTbl(container);
				param.setTestParamId(Integer.parseInt(vo.getParameterID()));
				bean.setMasterTestParametersTbl(param);
			    if(vo.getCollectedDateAndTime()!=null && !vo.getCollectedDateAndTime().equals("")){
			    	
			    	bean.setDateOfCollection(sdf.parse(vo.getCollectedDateAndTime()));
			    	bean.setTimeOfCollection(sdf.parse(vo.getCollectedDateAndTime()));
			    	
			    }
			    emp.setEmployeeId(user.getEmpDetailsTbl().getEmployeeId());
				bean.setEmpDetailsTbl(emp);
			    String[] siteRoute	=	((String) ht.get(vo.getContainerID())).split("@");
				if(siteRoute!=null && siteRoute.length>0){
					if(siteRoute[0]!=null && !siteRoute[0].equals("")){
						csite.setCollectionSiteId(Integer.parseInt(siteRoute[0]));
						bean.setMasterCollectionSiteTbl(csite);
					}
					if(siteRoute.length>1 && siteRoute[1]!=null && !siteRoute[1].equals("")){
						route.setCollectionRouteId(Integer.parseInt(siteRoute[1]));
						bean.setMasterCollectionRouteTbl(route);
					}
				}
				bean.setIsAcknowledged(false);
				if(vo.getPriority()!=null && !vo.getPriority().equals("")){
					bean.setPriority(vo.getPriority());
				}
				bean.setIsAcknowledged(false);
				bean.setIsOutsource(false);
				if(vo.getRank()!=null && !vo.getRank().equals("")){
					bean.setRank(Double.parseDouble(vo.getRank()));
				}else{
					bean.setRank(0.0);
				}
				bean.setSampleCollectedBy(genBy);
				synchronized (this) {
					flag	=	save(bean);
				}
			/*	if(flag){
					try{
							epSer.setSampCollect((byte)1);
							epSer.setServiceAvail((byte)1);
							epSer.setConfirmedQty(1);
						
						 util.update(epSer);
					}catch(Exception e){
						e.printStackTrace();
						log.error(e);
					}
				}*/
				
			}//for end
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return flag;
	}
	
	public EntityWithPageCount searchSample(String patientID,String episodeID,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat) {
		
		List<LabSampleMcTbl> screeningList		= 	null;
		List<LabSampleMcTbl> finalList 	= 	new ArrayList<LabSampleMcTbl>();
		Session session  			=	HibernateUtil.getSessionFactory().openSession();	
		try{
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from LabSampleMcTbl e ");
			boolean firstClause 		= 	true;	
			if(patientID != null && !patientID.equals("") && episodeID != null && !episodeID.equals("")) {
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" e.patientDetailsTbl.patientId='"+patientID+"'  and e.episodeDetailsTbl.episodeId='"+episodeID+"' ");
				firstClause 		= 	false;
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%')  or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.orderID) like '%"+searchString+"%') or (UPPER(e.barcodeID) like '%"+searchString+"%') )");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.dateOfCollection "+sortD+"");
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
		
			}
			String query			=	queryBuf.toString();
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(e.sampleId) from LabSampleMcTbl e ");
			boolean firstClause1=true;
			if(patientID != null && !patientID.equals("") && episodeID != null && !episodeID.equals("")) {
				queryBuf.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" e.patientDetailsTbl.patientId='"+patientID+"'  and e.episodeDetailsTbl.episodeId='"+episodeID+"' ");
				firstClause1 		= 	false;
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%')  or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.orderID) like '%"+searchString+"%') or (UPPER(e.barcodeID) like '%"+searchString+"%') )");
				firstClause1 		= 	false;
			}
			
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
			}
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<LabSampleMcTbl>) qry.list();
			session.getTransaction().commit();
			Hashtable ht			=	new Hashtable();
			for (LabSampleMcTbl lab :screeningList) {
				if(ht.containsKey(lab.getEpisodeServiceRenderedTbl().getServiceRenderedId())){
				} else {
					 ht.put(lab.getEpisodeServiceRenderedTbl().getServiceRenderedId(),lab);
				}	
			}
			if(ht!=null && ht.size()>0){
				finalList	=	new ArrayList<LabSampleMcTbl>( ht.values());
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return new EntityWithPageCount(finalList, finalList.size());
	}
	
	public ArrayList searchAcknowkedge(String patientID,Date fdate,Date tdate,String deptId,String serviceId,String status) {
		ArrayList<LabSampleMcTbl>	sampleList	=	new ArrayList<LabSampleMcTbl>();
		ArrayList	list		=	new ArrayList();
		ArrayList	list1		=	new ArrayList();
		Hashtable ht			=	new Hashtable();
		Session session  		=	HibernateUtil.getSessionFactory().openSession();
		
		SimpleDateFormat sdf					=	new SimpleDateFormat(util.getDateFormat());
		try{
			session.beginTransaction();
		    StringBuffer queryBuf  		= 	new StringBuffer("from LabSampleMcTbl e where e.episodeServiceRenderedTbl.deleteFlag='1' " );	
		    if(fdate!=null && tdate!=null) {
				queryBuf.append(" and  "+util.getDateFunction()+"(e.dateOfCollection) between '"+sdf.format(fdate)+"' and '"+sdf.format(tdate)+"' ");
			}
			if(patientID!=null && !patientID.equals("")) {
				queryBuf.append(" and  e.patientDetailsTbl.patientId='"+patientID+"' ");
			}
			if(deptId!=null && !deptId.equals("")) {
				queryBuf.append(" and  e.episodeServiceRenderedTbl.masterDepartmentTbl.deptId='"+Integer.parseInt(deptId)+"' ");
			}
			if(serviceId!=null && !serviceId.equals("")) {
				queryBuf.append(" and  e.episodeServiceRenderedTbl.msMatServiceHeaderSpTbl.materialServiceSpId='"+serviceId+"' ");
			}
			if((fdate!=null && tdate!=null)|| (deptId!=null && !deptId.equals("")) || (serviceId!=null && !serviceId.equals("")) ||(patientID!=null && !patientID.equals(""))){
				if(!status.equals("")){
			    	if(status.equals("Collected")){
			    		queryBuf.append(" and e.isAcknowledged='0' and e.isOutsource='0' and e.isRejected='0' "); 
			    	}else if(status.equals("Acknowledge")){
			    		queryBuf.append(" and e.isAcknowledged='1' and e.isOutsource='0' "); 
			    	}else if(status.equals("Outsourced")){
			    		queryBuf.append(" and  e.isOutsource='1' "); 
					}else if(status.equals("Rejected")){
						queryBuf.append(" and  e.isRejected='1' ");
					}else if(status.equals("All")){
						
					}
			    }
				
				list = (ArrayList)session.createQuery(queryBuf.toString()).list();
				
			}
			if (list != null && list.size() > 0) {
				Iterator tit			=	list.iterator();
				while(tit.hasNext()) {
					LabSampleMcTbl lab		=	(LabSampleMcTbl)tit.next();
					/*boolean isRecordPresent = util.isRecordPresentInLabResultMcTbl(lab);
					if(ht.containsKey(lab.getEpisodeServiceRenderedTbl().getServiceRenderedId()) ){
					} else if(!isRecordPresent){*/
						ht.put(lab.getEpisodeServiceRenderedTbl().getServiceRenderedId(),lab);
					//}
				}
			}
			session.getTransaction().commit();
			if(ht!=null && ht.size()>0){
				Collection<LabSampleMcTbl> clo	=	ht.values();
				sampleList	=	new ArrayList<LabSampleMcTbl>(clo);
			}
			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return sampleList;
	}
	
	
	/**
	 * to Update Bed Details
	 * @param patId
	 * @param epiId
	 * @param bookId
	 * @return
	 */
	public boolean updateAckSample(String patId,String epiId,String orderID,String serviceRendId,String outSource ,String vendorID,String genBY,String UniqueNumber) {
		
		boolean flag 					= 	false;
		Session session					= 	HibernateUtil.getSessionFactory().openSession();
		try {
			String hqlQuery 				=	"";
			long serverTime 				=	System.currentTimeMillis(); // Get current server time.
			java.util.Date resultdate 		=	new java.util.Date(serverTime);
			SimpleDateFormat sdf			=	new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			session.beginTransaction();
			if(outSource!=null && !outSource.equals("")){
				hqlQuery 				= 	"update LabSampleMcTbl l set l.isAcknowledged = '1' , l.isOutsource='1' ,l.masterVendorTbl.vendorId='"+vendorID+"' ,l.dateOfAck='"+sdf.format(resultdate)+"',l.labUniqueVal='"+UniqueNumber+"' where l.patientDetailsTbl.patientId = '"+patId+"' and l.episodeDetailsTbl.episodeId = '"+epiId+"' and l.orderID='"+orderID+"' and l.episodeServiceRenderedTbl.serviceRenderedId='"+serviceRendId+"' ";
			}else{
				hqlQuery 				= 	"update LabSampleMcTbl l set l.isAcknowledged = '1' , l.isOutsource='0' ,l.dateOfAck='"+sdf.format(resultdate)+"' , l.acknowledgedBy='"+genBY+"',l.labUniqueVal='"+UniqueNumber+"' where l.patientDetailsTbl.patientId = '"+patId+"' and l.episodeDetailsTbl.episodeId = '"+epiId+"' and l.orderID='"+orderID+"' and l.episodeServiceRenderedTbl.serviceRenderedId="+serviceRendId+"   ";
			}
			Query queryobj 					=	session.createQuery(hqlQuery);
			int i 							=	queryobj.executeUpdate();
			session.getTransaction().commit();
			if(i>0) {
				flag 						=	true;
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return flag;
	}
	
	/**
	 * to Reject Lab sample after ack
	 * @param patId
	 * @param epiId
	 * @param bookId
	 * @return
	 */
	public boolean updateRejAckSample(String patId,String epiId,String orderID,String serviceRendId,String outSource ,String vendorID,String rejBY,String rejecId ) {
		
		boolean flag 					= 	false;
		Session session					= 	HibernateUtil.getSessionFactory().openSession();
		try {
			String hqlQuery 				=	"";
			String Acknowledgment			=	"";
			long serverTime 				=	System.currentTimeMillis(); // Get current server time.
			java.util.Date resultdate 		=	new java.util.Date(serverTime);
			SimpleDateFormat sdf			=	new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			session.beginTransaction();
			if(outSource!=null && !outSource.equals("") && Acknowledgment!=null && !Acknowledgment.equals("")){
				hqlQuery 				= 	"update  LabSampleMcTbl l set l.isRejected = '1' , l.isAcknowledged = '0' , l.isOutsource='1' ,l.masterVendorTbl.vendorId='"+vendorID+"' ,l.dateOfRej='"+sdf.format(resultdate)+"',l.labSampleRejReasonTbl.rejectionId='"+rejecId+"' where l.patientDetailsTbl.patientId = '"+patId+"' and l.episodeDetailsTbl.episodeId = '"+epiId+"' and l.orderID='"+orderID+"' and l.episodeServiceRenderedTbl.serviceRenderedId="+serviceRendId+"";
			}else{
				hqlQuery 				= 	"update LabSampleMcTbl l set l.isRejected = '1' , l.isAcknowledged = '0' , l.isOutsource='0' ,l.dateOfRej='"+sdf.format(resultdate)+"' , l.rejectedBy='"+rejBY+"', l.labSampleRejReasonTbl.rejectionId='"+rejecId+"' where l.patientDetailsTbl.patientId = '"+patId+"' and l.episodeDetailsTbl.episodeId = '"+epiId+"' and l.orderID='"+orderID+"' and l.episodeServiceRenderedTbl.serviceRenderedId="+serviceRendId+"";
			}
		
			Query queryobj 					=	session.createQuery(hqlQuery);
		
			int i 							=	queryobj.executeUpdate();
			session.getTransaction().commit();
			if(i>0) {
				flag 						=	true;
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return flag;
	}
	
	/**
	 * to Update Bed Details
	 * @param patId
	 * @param epiId
	 * @param bookId
	 * @return
	 */
	public boolean updateEpisodeServiceRendered(String patId,String epiId,String orderID,String serviceRendId ) {
		
		boolean flag 						= 	false;
		Session session					= 	HibernateUtil.getSessionFactory().openSession();
		try {
			String hqlQuery 				=	"";
			session.beginTransaction();
			hqlQuery 						= 	"update EpisodeServiceRenderedTbl l set l.serviceAvail = '1',l.confirmedQty=1  where l.patientDetailsTbl.patientId = '"+patId+"' and l.serviceRenderedId='"+serviceRendId+"' and l.deleteFlag='1'";
			Query queryobj 					=	session.createQuery(hqlQuery);
			int i 							=	queryobj.executeUpdate();
			session.getTransaction().commit();
			if(i>0) {
				flag 						=	true;
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return flag;
	}
	
	/**
	 * to Update Bed Details
	 * @param patId
	 * @param epiId
	 * @param bookId
	 * @return
	 */
	public boolean updateEpisodeServiceRenderedForRej(String patId,String epiId,String orderID,String serviceRendId) {
		
		boolean flag 						= 	false;
		Session session					= 	HibernateUtil.getSessionFactory().openSession();
		try {
			String hqlQuery 				=	"";
			session.beginTransaction();
			hqlQuery 						= 	"update EpisodeServiceRenderedTbl l set l.serviceAvail = '0',l.confirmedQty=0  where l.patientDetailsTbl.patientId = '"+patId+"' and l.serviceRenderedId='"+serviceRendId+"' and l.deleteFlag='1'";
			
			Query queryobj 					=	session.createQuery(hqlQuery);
		
			int i 							=	queryobj.executeUpdate();
			session.getTransaction().commit();
			if(i>0) {
				flag 						=	true;
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return flag;
	}
	
	//vijay kumar M
	
	public Boolean checkResult(String serviceRenId){
		
		
		boolean serid	=	false;
		Session session  	=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			StringBuffer qry	=	new StringBuffer("select a.resultId from LabResultMcTbl a where  a.episodeServiceRenderedTbl.serviceRenderedId='"+serviceRenId+"' and a.cancelResult=1");
			List list				=	session.createQuery(qry.toString()).setMaxResults(1).list();
			if(list!=null && list.size()>0){
				serid	=	true;
			}
			session.getTransaction().commit();
		}catch(Exception e){
			e.printStackTrace();
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){session.close();}
		}
		return serid;
	}
	
	public ArrayList searchLabResult(String patientID,Date fdate,Date tdate,String deptId,String serviceId,String status) {
		ArrayList<LabResultMcTbl>	resultList	=	new ArrayList<LabResultMcTbl>();
		ArrayList	list		=	new ArrayList();
		Hashtable ht			=	new Hashtable();
		Session session  			=	HibernateUtil.getSessionFactory().openSession();	
		SimpleDateFormat sdf					=	new SimpleDateFormat(util.getDateFormat());
		try{
			session.beginTransaction();                                                                            
			StringBuffer queryBuf  		= 	new StringBuffer("from LabResultMcTbl e where  e.authorization='0' and e.cancelResult=0 " );
					
			if(fdate!=null && tdate!=null) {
				queryBuf.append(" and  "+util.getDateFunction()+"(e.generatedDate) between '"+sdf.format(fdate)+"' and '"+sdf.format(tdate)+"' ");
			}
			if(patientID!=null && !patientID.equals("")) {
				queryBuf.append(" and e.patientDetailsTbl.patientId='"+patientID+"' ");
			}
			if(deptId!=null && !deptId.equals("")) {
				queryBuf.append(" and  e.episodeServiceRenderedTbl.masterDepartmentTbl.deptId='"+Integer.parseInt(deptId)+"' ");
			}
			if(serviceId!=null && !serviceId.equals("")) {
				queryBuf.append(" and  e.episodeServiceRenderedTbl.msMatServiceHeaderSpTbl.materialServiceSpId='"+serviceId+"' ");
			}
			queryBuf.append(" order by e.patientDetailsTbl.patientId ,e.episodeServiceRenderedTbl.generatedTime");
			if((fdate!=null && tdate!=null)|| (deptId!=null && !deptId.equals(""))|| (serviceId!=null && !serviceId.equals(""))||(patientID!=null && !patientID.equals(""))){
				list = (ArrayList)session.createQuery(queryBuf.toString()).list();
				
			}
			session.getTransaction().commit();
			if (list != null && list.size() > 0) {
				Iterator tit			=	list.iterator();
				while(tit.hasNext()) {
					LabResultMcTbl lab		=	(LabResultMcTbl)tit.next();
					if(ht.containsKey(lab.getEpisodeServiceRenderedTbl().getServiceRenderedId())){
						LabResultMcTbl reLab		=	(LabResultMcTbl)ht.get(lab.getEpisodeServiceRenderedTbl().getServiceRenderedId());
						ArrayList<MasterDepartmentTbl> addDeptList	=	reLab.getDeptList();
						if(!addDeptList.contains(lab.getMasterTestTbl().getMsMatServiceHeaderSpTbl().getMasterDepartmentTbl())){
							
							addDeptList.add(lab.getMasterTestTbl().getMsMatServiceHeaderSpTbl().getMasterDepartmentTbl());
							reLab.setDeptList(addDeptList);
						}
						ht.put(lab.getEpisodeServiceRenderedTbl().getServiceRenderedId(),reLab);
					} else {
						ArrayList<MasterDepartmentTbl> deptList	=	new ArrayList<MasterDepartmentTbl>();
						deptList.add(lab.getMasterTestTbl().getMsMatServiceHeaderSpTbl().getMasterDepartmentTbl());
						lab.setDeptList(deptList);
						ht.put(lab.getEpisodeServiceRenderedTbl().getServiceRenderedId(),lab);
					}
				}
			}
			
			if(ht!=null && ht.size()>0){
				Collection<LabResultMcTbl> clo	=	ht.values();
				for (LabResultMcTbl res:clo) {
					res.setStatus("Result Entered");
					resultList.add(res);
				}
			}
			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return resultList;
	}
	
	public ArrayList searchAcknowkedgeResult(String patientID,Date fdate,Date tdate,String deptId,String serviceId,String status) {
		ArrayList<LabSampleMcTbl>	sampleList	=	new ArrayList<LabSampleMcTbl>();
		ArrayList	list		=	new ArrayList();
		Hashtable ht			=	new Hashtable();
		
		SimpleDateFormat sdf					=	new SimpleDateFormat(util.getDateFormat());
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from LabSampleMcTbl e where e.isAcknowledged='1' and e.sampleId not in (select r.labSampleMcTbl.sampleId from LabResultMcTbl r  where r.patientDetailsTbl.patientId=e.patientDetailsTbl.patientId and r.cancelResult=0 )");
			if(fdate!=null && tdate!=null) {
				queryBuf.append(" and  "+util.getDateFunction()+"(e.dateOfCollection) between '"+sdf.format(fdate)+"' and '"+sdf.format(tdate)+"' ");
			}
			if(patientID!=null && !patientID.equals("")) {
				queryBuf.append(" and  e.patientDetailsTbl.patientId='"+patientID+"' ");
			}
			if(deptId!=null && !deptId.equals("")) {
				queryBuf.append("  and e.episodeServiceRenderedTbl.masterDepartmentTbl.deptId='"+Integer.parseInt(deptId)+"' ");
			}
			if(serviceId!=null && !serviceId.equals("")) {
				queryBuf.append(" and  e.episodeServiceRenderedTbl.msMatServiceHeaderSpTbl.materialServiceSpId='"+serviceId+"' ");
			}
			queryBuf.append("  order by e.patientDetailsTbl.patientId ,e.episodeServiceRenderedTbl.generatedTime");
			if((fdate!=null && tdate!=null)|| (deptId!=null && !deptId.equals(""))|| (serviceId!=null && !serviceId.equals(""))||(patientID!=null && !patientID.equals(""))){
				list = (ArrayList)session.createQuery(queryBuf.toString()).list();	
				
			}
			session.getTransaction().commit();
			if (list != null && list.size() > 0) {
				Iterator tit			=	list.iterator();
				while(tit.hasNext()) {
					LabSampleMcTbl lab		=	(LabSampleMcTbl)tit.next();
					if(ht.containsKey(lab.getEpisodeServiceRenderedTbl().getServiceRenderedId())){
						LabResultMcTbl reLab		=	(LabResultMcTbl)ht.get(lab.getEpisodeServiceRenderedTbl().getServiceRenderedId());
						ArrayList<MasterDepartmentTbl> addDeptList	=	reLab.getDeptList();
						if(!addDeptList.contains(lab.getMasterTestTbl().getMsMatServiceHeaderSpTbl().getMasterDepartmentTbl())){
							
							addDeptList.add(lab.getMasterTestTbl().getMsMatServiceHeaderSpTbl().getMasterDepartmentTbl());
							reLab.setDeptList(addDeptList);
						}
						ht.put(lab.getEpisodeServiceRenderedTbl().getServiceRenderedId(),reLab);
					} else {
						
						LabResultMcTbl reLab				=	new LabResultMcTbl();
						reLab.setPatientDetailsTbl(lab.getPatientDetailsTbl());
						reLab.setEpisodeDetailsTbl(lab.getEpisodeDetailsTbl());
						reLab.setEpisodeServiceRenderedTbl(lab.getEpisodeServiceRenderedTbl());
						reLab.setMasterTestTbl(lab.getMasterTestTbl());
						reLab.setOrderId(lab.getOrderID());
						reLab.setStatus("Acknowledged");
						reLab.setBarcodeId(lab.getBarcodeID());
						if(lab.getPstatus()!=null){
						  reLab.setPstatus(lab.getPstatus());
						}
						if(lab.getEmpDetailsTblForPStaus()!=null){
							String fullname = "";
							if(lab.getEmpDetailsTblForPStaus().getMasterTitleTbl()!=null){
							   fullname = lab.getEmpDetailsTblForPStaus().getMasterTitleTbl().getTitleDesc();
							}
							if(lab.getEmpDetailsTblForPStaus().getFirstName()!=null){
								fullname = fullname+" "+lab.getEmpDetailsTblForPStaus().getFirstName();
							}
							if(lab.getEmpDetailsTblForPStaus().getMiddleName()!=null){
								fullname = fullname+" "+lab.getEmpDetailsTblForPStaus().getMiddleName();
							}
							if(lab.getEmpDetailsTblForPStaus().getLastName()!=null){
								fullname = fullname+" "+lab.getEmpDetailsTblForPStaus().getLastName();
							}
							reLab.setEmployeeName(fullname);
						}
						ArrayList<MasterDepartmentTbl> deptList	=	new ArrayList<MasterDepartmentTbl>();
						deptList.add(lab.getMasterTestTbl().getMsMatServiceHeaderSpTbl().getMasterDepartmentTbl());
						reLab.setDeptList(deptList);
						ht.put(lab.getEpisodeServiceRenderedTbl().getServiceRenderedId(),reLab);
					}
				}
			}
			if(ht!=null && ht.size()>0){
				sampleList	=	new ArrayList<LabSampleMcTbl>(ht.values());
			}
			
			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return sampleList;
	}
	
	public ArrayList searchsavedLabResult(String patientID,String episodeID,String orderId,String SerRenId,String testDept) {
		ArrayList	list		=	new ArrayList();
		
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from LabResultMcTbl e where e.authorization='0' and  e.cancelResult=0 " );
			if(!patientID.equals("") && !episodeID.equals("") && !orderId.equals("") && !SerRenId.equals("") ){
				queryBuf.append(" and e.patientDetailsTbl.patientId='"+patientID+"' and e.episodeDetailsTbl.episodeId='"+episodeID+"' and e.episodeServiceRenderedTbl.serviceRenderedId='"+SerRenId+"' and e.orderId='"+orderId+"' "); 
			}
			if(!testDept.equals("")){
				queryBuf.append(" and e.masterTestTbl.msMatServiceHeaderSpTbl.masterDepartmentTbl.deptId="+testDept);
			}
			queryBuf.append(" order by e.rank asc ");
			
			list = (ArrayList)session.createQuery(queryBuf.toString()).list();
			if(list!=null && list.size()>0){
				Iterator it = list.iterator();
				while (it.hasNext()) {
					LabResultMcTbl res = (LabResultMcTbl) it.next();
					String gender	=	"";
					if(res.getPatientDetailsTbl()!=null && res.getPatientDetailsTbl().getMasterGenderTbl()!=null){
						gender	=	res.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
					}
					
					Object[] obj 	= 	(Object[])session.createQuery("select a.generatedDate,a.manualResult from LabResultMcTbl a where a.resultId!='"+res.getResultId()+"' and a.masterTestTbl.testId='"+res.getMasterTestTbl().getTestId()+"' and  a.patientDetailsTbl.patientId='"+res.getPatientDetailsTbl().getPatientId()+"' and a.masterTestParametersTbl.testParamId='"+res.getMasterTestParametersTbl().getTestParamId()+"'  order by resultId desc").setMaxResults(1).uniqueResult();
					
						if(obj!=null && obj.length>1){
						if(obj[0]!=null && !obj[0].equals("")){
							res.setPreviousDate(sdf1.format((Date)obj[0]));
						}
						if(obj[1]!=null && !obj[1].equals("")){
							res.setPreviousResult(obj[1].toString());
						}
				    }
						//session.getTransaction().commit();
					ArrayList<ParametersValueTbl> paramList	=	getParameterValues(res.getMasterTestParametersTbl().getTestParamId(),gender,res.getPatientDetailsTbl().getDob(),session,res.getEpisodeServiceRenderedTbl().getGeneratedDate());
					if(paramList!=null && paramList.size()>0){
	  					res.setParamValuesList(paramList);
	  				}
				}
			}
			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	public ArrayList searchOfflieResult(String patientID,String episodeID,String orderId,String SerRenId,String testDept) {
		
		ArrayList<LabResultMcTbl>	sampleList	=	new ArrayList<LabResultMcTbl>();
		ArrayList	list		=	new ArrayList();
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from LabSampleMcTbl e where e.sampleId not in (select r.labSampleMcTbl.sampleId from LabResultMcTbl r  where r.patientDetailsTbl.patientId=e.patientDetailsTbl.patientId and r.cancelResult=0 ) " );
			if(!patientID.equals("") && !episodeID.equals("") && !orderId.equals("") && !SerRenId.equals("") ){
				queryBuf.append(" and e.patientDetailsTbl.patientId='"+patientID+"' and e.episodeDetailsTbl.episodeId='"+episodeID+"' and e.episodeServiceRenderedTbl.serviceRenderedId='"+SerRenId+"' and e.orderID='"+orderId+"'"); 
			}
			if(!testDept.equals("")){
				queryBuf.append(" and e.masterTestTbl.msMatServiceHeaderSpTbl.masterDepartmentTbl.deptId="+testDept);
			}
			queryBuf.append(" order by e.rank asc ");
			
			list = (ArrayList)session.createQuery(queryBuf.toString()).list();
			
			if (list != null && list.size() > 0) {
				Iterator tit			=	list.iterator();
				while(tit.hasNext()) {
					LabSampleMcTbl lab		=	(LabSampleMcTbl)tit.next();
					LabResultMcTbl reLab	=	new LabResultMcTbl();
					reLab.setLabSampleMcTbl(lab);
					reLab.setPatientDetailsTbl(lab.getPatientDetailsTbl());
					reLab.setEpisodeDetailsTbl(lab.getEpisodeDetailsTbl());
					reLab.setEpisodeServiceRenderedTbl(lab.getEpisodeServiceRenderedTbl());
					reLab.setOrderId(lab.getOrderID());
					reLab.setBarcodeId(lab.getBarcodeID());
					reLab.setMsMatServiceHeaderSpTblByMaterialPanelSpId(lab.getMsMatServiceHeaderSpTblPanel());
					reLab.setMsMatServiceHeaderSpTblByMatTestGroupSpId(lab.getMsMatServiceHeaderSpTblGroup());
					reLab.setMasterTestTbl(lab.getMasterTestTbl());
					reLab.setMasterTestParametersTbl(lab.getMasterTestParametersTbl());
					reLab.setRank(lab.getRank());
					reLab.setHistoPStatus(lab.getPstatus());
					String gender	=	"";
					if(lab.getPatientDetailsTbl()!=null && lab.getPatientDetailsTbl().getMasterGenderTbl()!=null){
						gender	=	lab.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
					}
					StringBuffer query	=	new StringBuffer("select result,machineName,status from LabResultTempTbl c where c.manualResult IS NOT NULL");
					if(lab.getMsMatServiceHeaderSpTblPanel()!=null && lab.getMsMatServiceHeaderSpTblPanel().getMaterialServiceSpId()!=null && !lab.getMsMatServiceHeaderSpTblPanel().getMaterialServiceSpId().equals("") ){
						
						
						query.append(" and c.materialPanelSpId = '"+lab.getMsMatServiceHeaderSpTblPanel().getMaterialServiceSpId()+"' ");
					}
					if(lab.getMsMatServiceHeaderSpTblGroup() !=null && lab.getMsMatServiceHeaderSpTblGroup().getMaterialServiceSpId()!=null && !lab.getMsMatServiceHeaderSpTblGroup().getMaterialServiceSpId().equals("") ){
						
						query.append(" and c.matTestGroupSpId = '"+lab.getMsMatServiceHeaderSpTblGroup().getMaterialServiceSpId()+"' ");
					}
					
					if(lab.getMasterTestTbl() !=null && lab.getMasterTestTbl().getTestId()!=null && !lab.getMasterTestTbl().getTestId().equals("") ){
						query.append(" and c.testId = "+lab.getMasterTestTbl().getTestId()+" ");
					}
					
					if(lab.getMasterTestParametersTbl() !=null && lab.getMasterTestParametersTbl().getTestParamId()!=null && !lab.getMasterTestParametersTbl().getTestParamId().equals("") ){
						query.append(" and c.testParamId = "+lab.getMasterTestParametersTbl().getTestParamId()+" ");
					}
					
					if(lab.getEpisodeServiceRenderedTbl()!=null && lab.getEpisodeServiceRenderedTbl().getServiceRenderedId()!=null){
						query.append(" and c.serviceRenderedId = "+lab.getEpisodeServiceRenderedTbl().getServiceRenderedId()+" ");
					}
					
					if(lab.getOrderID()!=null && lab.getOrderID()!=null){
						query.append(" and c.orderId = '"+lab.getOrderID()+"' ");
					}
					query.append(" order by c.resultTempId desc");
					ArrayList resultList	=	(ArrayList)session.createQuery(query.toString()).setMaxResults(1).list();
					
					if(resultList!=null && resultList.size()>0){
						for(int i=0;i<resultList.size();i++){
							Object[] resObj	=	(Object[])resultList.get(i);
							if(resObj!=null && resObj[0]!=null){
								reLab.setManualResult(resObj[0].toString());
								reLab.setResult(resObj[0].toString());
							}
							if(resObj!=null && resObj[1]!=null){
								reLab.setMachineName(resObj[1].toString());
							}
							if(resObj!=null && resObj[2]!=null){
								reLab.setStatus(resObj[2].toString());
							}
						}
					}
					
					Object[] obj 	= 	(Object[])session.createQuery("select a.generatedDate,a.manualResult from LabResultMcTbl a where  a.masterTestTbl.testId='"+lab.getMasterTestTbl().getTestId()+"' and  a.patientDetailsTbl.patientId='"+lab.getPatientDetailsTbl().getPatientId()+"' and a.masterTestParametersTbl.testParamId='"+lab.getMasterTestParametersTbl().getTestParamId()+"'  order by resultId desc").setMaxResults(1).uniqueResult();
					
					if(obj!=null && obj.length>1){
						if(obj[0]!=null && !obj[0].equals("")){
							reLab.setPreviousDate(sdf1.format((Date)obj[0]));
						}
						if(obj[1]!=null && !obj[1].equals("")){
							reLab.setPreviousResult(obj[1].toString());
						}
				    }
					//session.getTransaction().commit();
					ArrayList<ParametersValueTbl> paramList	=	getParameterValues(lab.getMasterTestParametersTbl().getTestParamId(),gender,lab.getPatientDetailsTbl().getDob(),session,lab.getEpisodeServiceRenderedTbl().getGeneratedDate());
					if(paramList!=null && paramList.size()>0){
	  					reLab.setParamValuesList(paramList);
	  				}
					sampleList.add(reLab);
				}
			}
			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return sampleList;
	}
	
	/**
	 * @param result 
	 * @param resultID
	 * @return
	 */
	public boolean updateLabResult(String manualResult,String resultID) {
		
		boolean flag 						= 	false;
		Session session					= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			Query queryobj 					=	session.createQuery("update LabResultMcTbl l set l.manualResult = '"+manualResult+"'  where l.resultId='"+resultID+"'");
			int i 							=	queryobj.executeUpdate();
			
			session.getTransaction().commit();
			if(i>0) {
				flag 						=	true;
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return flag;
	}
	
	//Authorised search
	public ArrayList searchResultAuth(String patientID,Date fdate,Date tdate,String deptId,String serviceId,String status,UserProfilesTbl user) {
		
		ArrayList<LabSampleMcTbl>	sampleList	=	new ArrayList<LabSampleMcTbl>();
		ArrayList	list		=	new ArrayList();
		Hashtable   ht			=	new Hashtable();
		boolean firstClause		=	true;
		SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
		Session session  	=	HibernateUtil.getSessionFactory().openSession();	
		try{
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from LabResultMcTbl l ");
			if(fdate!=null && tdate!=null) {
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" "+util.getDateFunction()+"(l.generatedDate) between '"+sdf.format(fdate)+"' and '"+sdf.format(tdate)+"'");
				firstClause 		= 	false;
			}
			if(patientID!=null && !patientID.equals("")) {
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" l.patientDetailsTbl.patientId='"+patientID+"' ");
				firstClause 		= 	false;
			}
			if(deptId!=null && !deptId.equals("")) {
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append("  l.episodeServiceRenderedTbl.masterDepartmentTbl.deptId='"+Integer.parseInt(deptId)+"' ");
				firstClause 		= 	false;
			}
			if(serviceId!=null && !serviceId.equals("")) {
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append("  l.episodeServiceRenderedTbl.msMatServiceHeaderSpTbl.materialServiceSpId='"+serviceId+"' ");
				firstClause 		= 	false;
			}
			if((fdate!=null && tdate!=null)|| (deptId!=null && !deptId.equals(""))||(serviceId!=null && !serviceId.equals(""))||(patientID!=null && !patientID.equals(""))){	
				if(status.equalsIgnoreCase("ResultEntered")){
					
					queryBuf.append(" and  l.authorization=0 and l.isRecord='0' and l.deAuthorization=0 ");
				}else if(status.equalsIgnoreCase("ResultAuthorised")){
					
					queryBuf.append(" and  l.authorization=1 and l.deAuthorization=0 ");
				} else if(status.equalsIgnoreCase("ResultDe-Authorised")){
					queryBuf.append(" and ( l.authorization=0 and l.deAuthorization=1 )");
				}
				String roleId	=	"";
				if(user!=null && user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterRoleTbl()!=null){
					roleId		=	user.getEmpDetailsTbl().getMasterRoleTbl().getRoleId().toString();
				}
				//For allowing HOD emp type and HOD role type to view all test for patients and for rest of employee only their department tests
				//if it is role ID is 1341 it is lab HOD
				if(user!=null && user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterDepartmentTblByDeptId()!=null && !user.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpFlag().equalsIgnoreCase("Laboratory HOD") && !roleId.equals("1341")){
					queryBuf.append(" and l.masterTestTbl.msMatServiceHeaderSpTbl.masterDepartmentTbl.deptId="+user.getEmpDetailsTbl().getMasterDepartmentTblByDeptId().getDeptId()); 
				}
				queryBuf.append("  order by l.patientDetailsTbl.patientId ,l.episodeServiceRenderedTbl.generatedTime ");
				
				list = (ArrayList)session.createQuery(queryBuf.toString()).list();
				
			}
			session.getTransaction().commit();
			 if (list != null && list.size() > 0) {
				Iterator tit			=	list.iterator();
				while(tit.hasNext()) {
					LabResultMcTbl lab		=	(LabResultMcTbl)tit.next();
					if(lab.getEpisodeServiceRenderedTbl()!=null){
						if(ht.containsKey(lab.getEpisodeServiceRenderedTbl().getServiceRenderedId())){
						} else {
							 if(status.equalsIgnoreCase("ResultEntered") && lab.getAuthorization()==0l && lab.getDeAuthorization()==0l){
							    	lab.setStatus("Result Entered");
							    }else if(status.equalsIgnoreCase("ResultAuthorised") && lab.getAuthorization()==1l && lab.getDeAuthorization()==0l){							    
							    	lab.setStatus("Result Authorised");
							    }else if(status.equalsIgnoreCase("ResultDe-Authorised") && lab.getAuthorization()==0l && lab.getDeAuthorization()==1l){							    
						    		lab.setStatus("Result De-Authorised");
							    }
							 ht.put(lab.getEpisodeServiceRenderedTbl().getServiceRenderedId(),lab);
						}
					}
				}
			}
			if(ht!=null && ht.size()>0){
				sampleList	=	new ArrayList<LabSampleMcTbl>(ht.values());
			}
			
			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return sampleList;
	}
	
	
	// Vijay Kumar M
	
	public boolean updateHistoPStatus(String pstatus,Long employeeId,Long sampleId){
		
		boolean flag 						= 	false;
		Session session					= 	HibernateUtil.getSessionFactory().openSession();
		try {
			Query queryobj          = null;
			session.beginTransaction();
			if(employeeId!=0){
			   queryobj 					=	session.createQuery("update LabSampleMcTbl l set l.pstatus = '"+pstatus+"',l.empDetailsTblForPStaus.employeeId="+employeeId+"  where l.sampleId='"+sampleId+"'");
			}else{
			   queryobj 					=	session.createQuery("update LabSampleMcTbl l set l.pstatus = '"+pstatus+"'  where l.sampleId='"+sampleId+"'");
			}
			int i 							=	queryobj.executeUpdate();
			session.getTransaction().commit();
			if(i>0) {
				flag 						=	true;
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return flag;
	}
	
	//Aswini
	public ArrayList searcBulkhLabResultAuthForSave(String patientID,String episodeID,UserProfilesTbl user){
		ArrayList	bulkResultList		=	new ArrayList();
		
		Session session  			=	HibernateUtil.getSessionFactory().openSession();	
		try{
			session.beginTransaction();
			if(!patientID.equals("") && !episodeID.equals("")){
				bulkResultList.clear();
				
				StringBuffer queryBuf  		= 	new StringBuffer("from LabResultMcTbl lrmt where  lrmt.masterTestParametersTbl.resultType='Value' and lrmt.episodeDetailsTbl.episodeId='"+episodeID+"' and lrmt.patientDetailsTbl.patientId='"+patientID+"' and lrmt.authorization=0 and lrmt.msMatServiceHeaderSpTblByMatTestGroupSpId.materialServiceSpId IS NULL" );
						
				
				bulkResultList = (ArrayList)session.createQuery(queryBuf.toString()).list();	
			
			}
			
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return bulkResultList;
	}
	
	public ArrayList searchLabResultAuthForSave(String patientID,String episodeID,String orderId,String SerRenId,UserProfilesTbl user) {
		ArrayList	list		=	new ArrayList();
		ArrayList	finList		=	new ArrayList();
		
		Session session  			=	HibernateUtil.getSessionFactory().openSession();	
		try{
			session.beginTransaction();
			if(!patientID.equals("") && !episodeID.equals("") && !orderId.equals("") && !SerRenId.equals("") ){
				StringBuffer queryBuf  		= 	new StringBuffer("from LabResultMcTbl e where  e.patientDetailsTbl.patientId='"+patientID+"' and e.episodeDetailsTbl.episodeId='"+episodeID+"' and e.episodeServiceRenderedTbl.serviceRenderedId='"+SerRenId+"' and e.orderId='"+orderId+"' order by e.rank asc "); 
				
				list = (ArrayList)session.createQuery(queryBuf.toString()).list();
				if(list!=null && list.size()>0){
					Iterator it = list.iterator();
					while (it.hasNext()) {
						LabResultMcTbl res = (LabResultMcTbl) it.next();
						
						String roleId	=	"";
						//For allowing HOD emp type and HOD role type to view all test for patients and for rest of employee only their department tests
						if(user!=null && user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterRoleTbl()!=null){
							roleId		=	user.getEmpDetailsTbl().getMasterRoleTbl().getRoleId().toString();
							
							//if it is 1157 it lab HOD
						}
						
						if(res.getMasterTestTbl().getMsMatServiceHeaderSpTbl().getMasterDepartmentTbl().getDeptId().toString().equalsIgnoreCase(user.getEmpDetailsTbl().getMasterDepartmentTblByDeptId().getDeptId().toString()) || user.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpFlag().equalsIgnoreCase("Laboratory HOD") || roleId.equals("1157") ){
							
							String gender	=	"";
							if(res.getPatientDetailsTbl()!=null && res.getPatientDetailsTbl().getMasterGenderTbl()!=null){
								gender	=	res.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
							}
							Object[] obj 	= 	(Object[])session.createQuery("select a.generatedDate,a.manualResult,a.resultId,a.microcheck from LabResultMcTbl a where a.resultId!='"+res.getResultId()+"' and a.episodeServiceRenderedTbl.orderId!='"+orderId+"'  and a.masterTestTbl.testId='"+res.getMasterTestTbl().getTestId()+"' and  a.patientDetailsTbl.patientId='"+res.getPatientDetailsTbl().getPatientId()+"' and a.masterTestParametersTbl.testParamId='"+res.getMasterTestParametersTbl().getTestParamId()+"'  order by resultId desc").setMaxResults(1).uniqueResult();
							
							if(obj!=null && obj.length>1){
								if(obj[0]!=null && !obj[0].equals("")){
									res.setPreviousDate(sdf1.format((Date)obj[0]));
								}
								if(obj[1]!=null && !obj[1].equals("")){
									res.setPreviousResult(obj[1].toString());
								}
								if(obj[2]!=null && !obj[2].equals("")){
									res.setPreResultId(obj[2].toString());
								}
								if(obj[3]!=null && !obj[3].equals("")){
									res.setPreResultMicroCheck(Byte.parseByte(obj[3].toString()));
								}
						    }
							ArrayList<LabOrganResultTbl> organAntiResultList = util.tableDetailsOrderById("LabOrganResultTbl", "labResultMcTbl", res.getResultId().toString(), "labOrganResultId");
							if(organAntiResultList!=null && organAntiResultList.size()>0){
			  					res.setOrganAntiResultList(organAntiResultList);
			  				}
							//session.getTransaction().commit();
							ArrayList<ParametersValueTbl> paramList	=	getParameterValues(res.getMasterTestParametersTbl().getTestParamId(),gender,res.getPatientDetailsTbl().getDob(),session,res.getEpisodeServiceRenderedTbl().getGeneratedDate());
							if(paramList!=null && paramList.size()>0){
			  					res.setParamValuesList(paramList);
			  				}
							finList.add(res);
						}//End of matching with user dept
					}
				}
			}
			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return finList;
	}
	
	//print search
	public ArrayList searchPrintResult(String patientID,Date fdate,Date tdate,String deptId,String serviceId,String orderId) {
		ArrayList	list			=	null;
		boolean firstClause			=	true;
		ArrayList<LabResultMcTbl>	resultLisst		=	new ArrayList<LabResultMcTbl>();
		
		SimpleDateFormat sdf		=	new SimpleDateFormat(util.getDateFormat());
		Session session  			=	HibernateUtil.getSessionFactory().openSession();	
		try{
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select sum(l.authorization),count(l.episodeServiceRenderedTbl.serviceRenderedId),l.episodeServiceRenderedTbl.serviceRenderedId,l.episodeServiceRenderedTbl.serviceAlias,l.patientDetailsTbl.patientId,l.episodeDetailsTbl.episodeId,l.orderId,l.patientDetailsTbl.firstName,l.episodeServiceRenderedTbl.generatedTime,l.patientDetailsTbl.lastName,l.patientDetailsTbl.middleName,l.episodeServiceRenderedTbl.masterDepartmentTbl.deptId,l.episodeServiceRenderedTbl.msMatServiceHeaderSpTbl.mtposMara from LabResultMcTbl l ");
			if(fdate!=null && tdate!=null) {
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" "+util.getDateFunction()+"(l.generatedDate) between '"+sdf.format(fdate)+"' and '"+sdf.format(tdate)+"'");
				firstClause 		= 	false;
			}
			if(patientID!=null && !patientID.equals("")) {
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" l.patientDetailsTbl.patientId='"+patientID+"' ");
				firstClause 		= 	false;
			}
			if(deptId!=null && !deptId.equals("")) {
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append("  l.episodeServiceRenderedTbl.masterDepartmentTbl.deptId='"+Integer.parseInt(deptId)+"' ");
				firstClause 		= 	false;
			}
			if(serviceId!=null && !serviceId.equals("")) {
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" l.episodeServiceRenderedTbl.msMatServiceHeaderSpTbl.materialServiceSpId='"+serviceId+"' ");
				firstClause 		= 	false;
			}
			if(orderId!=null && !orderId.equals("")) {
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" l.episodeServiceRenderedTbl.orderId='"+orderId+"' ");
				firstClause 		= 	false;
			}
			queryBuf.append("  group by l.episodeServiceRenderedTbl.serviceRenderedId,l.episodeServiceRenderedTbl.masterDepartmentTbl.deptId,l.episodeServiceRenderedTbl.msMatServiceHeaderSpTbl.mtposMara,l.episodeServiceRenderedTbl.generatedTime , l.episodeServiceRenderedTbl.serviceAlias,l.patientDetailsTbl.patientId,l.patientDetailsTbl.firstName,l.patientDetailsTbl.lastName,l.patientDetailsTbl.middleName ,l.episodeDetailsTbl.episodeId,l.orderId order by l.patientDetailsTbl.patientId ,l.episodeServiceRenderedTbl.generatedTime, l.episodeServiceRenderedTbl.masterDepartmentTbl.deptId desc ");
			list = (ArrayList)session.createQuery(queryBuf.toString()).list();
			session.getTransaction().commit();
			if(list!=null && list.size()>0){
				Iterator it = list.iterator();
				PatientDetailsTbl pat				=	null;
				EpisodeDetailsTbl episode 			=	null;
				EpisodeServiceRenderedTbl serRen	=	null;
				LabResultMcTbl lab					=	null;
				session.beginTransaction();
				while (it.hasNext()) {
					lab		=	new LabResultMcTbl();
					pat		=	new PatientDetailsTbl();
					episode	=	new EpisodeDetailsTbl();
					serRen	=	new EpisodeServiceRenderedTbl();
					Object[] object = (Object[]) it.next();
					try{
				
					    Object[] obj 	= 	(Object[])session.createQuery("select distinct(l.episodeServiceRenderedTbl.serviceRenderedId),l.printIssuedTo,l.printCount from LabResultMcTbl l where l.episodeServiceRenderedTbl.serviceRenderedId='"+object[2].toString()+"' and l.episodeServiceRenderedTbl.orderId='"+object[6].toString()+"' ").setMaxResults(1).uniqueResult();
					    
					  if(object[0]!=null && !object[0].equals("") ){
							if(Integer.parseInt(object[0].toString())==Integer.parseInt(object[1].toString())){
								if(obj[2]!=null && Integer.parseInt(obj[2].toString())>0){
									lab.setStatus("Issued");
								}else{
								    lab.setStatus("Authorized");
								}
							}else {
								lab.setStatus("Pending");
							}
						}
					    
					    
					    if(obj[1]!=null && !obj[1].equals("") ){
							lab.setPrintIssuedTo(obj[1].toString());
						}
					}catch(Exception e){
						e.printStackTrace();
					}
					
					if(object[2]!=null && !object[2].equals("") ){
						serRen.setServiceRenderedId(Integer.parseInt(object[2].toString()));
						if(object[3]!=null && !object[3].equals("")){
							serRen.setServiceAlias(object[3].toString());
						}else{
							serRen.setServiceAlias("");
						}
					}
					if(object[8]!=null && !object[8].equals("") ){
						serRen.setGeneratedTime((Date)object[8]);
					}
					lab.setEpisodeServiceRenderedTbl(serRen);
					if(object[4]!=null && !object[4].equals("") ){
						pat.setPatientId(object[4].toString());
						if(object[7]!=null && !object[7].equals("") ){
							pat.setFirstName(object[7].toString());
						}
						if(object[9]!=null && !object[9].equals("") ){
							pat.setLastName(object[9].toString());
						}
						if(object[10]!=null && !object[10].equals("") ){
							pat.setMiddleName(object[10].toString());
						}
					}
					lab.setPatientDetailsTbl(pat);
					if(object[5]!=null && !object[5].equals("") ){
						episode.setEpisodeId(object[5].toString());
					}
					lab.setEpisodeDetailsTbl(episode);
					if(object[6]!=null && !object[6].equals("") ){
						lab.setOrderId(object[6].toString());
					}
					
					if(object[11]!=null && !object[11].equals("") ){
						lab.setDeptIDprint(Integer.parseInt(object[11].toString()));
					}
					if(object[12]!=null && !object[12].equals("") ){
						lab.setMtposmara(object[12].toString());
					}
					
					resultLisst.add(lab);
				}
				session.getTransaction().commit();
			}
			
		
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return resultLisst;
	}
		public ArrayList getServiceList(String patientID,String episodeID,String orderId,String barcodeId,String SerRenId) {
			ArrayList<LabResultMcTbl>	list		=	null;
			
			Session session  			=	HibernateUtil.getSessionFactory().openSession();	
			try{
				session.beginTransaction();
				if(!patientID.equals("") && !episodeID.equals("") && !orderId.equals("") && !SerRenId.equals("") ){
					StringBuffer queryBuf  		= 	new StringBuffer("from LabResultMcTbl e where  e.patientDetailsTbl.patientId='"+patientID+"' and e.episodeDetailsTbl.episodeId='"+episodeID+"' and e.episodeServiceRenderedTbl.serviceRenderedId='"+SerRenId+"' and e.orderId='"+orderId+"' order by e.msMatServiceHeaderSpTblByMaterialPanelSpId.materialServiceSpId,e.msMatServiceHeaderSpTblByMatTestGroupSpId.materialServiceSpId,e.masterTestTbl.testId");
					list = (ArrayList<LabResultMcTbl>)session.createQuery(queryBuf.toString()).list();
				}
				session.getTransaction().commit();
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
			}finally {
				if(session.isOpen()){
					session.close();
				}
			}
			return list;
		}
		
		public ArrayList getServiceListByDept(String patientID,String episodeID,String orderId,String barcodeId,String SerRenId,String deptID) {
			ArrayList<LabResultMcTbl>	list		=	null;
			
			Session session  			=	HibernateUtil.getSessionFactory().openSession();
			try{
				session.beginTransaction();
				if(!patientID.equals("") && !episodeID.equals("") && !orderId.equals("") && !SerRenId.equals("") ){
					StringBuffer queryBuf  		= 	new StringBuffer("from LabResultMcTbl e where  e.patientDetailsTbl.patientId='"+patientID+"' and e.episodeDetailsTbl.episodeId='"+episodeID+"' and e.episodeServiceRenderedTbl.serviceRenderedId='"+SerRenId+"' and e.orderId='"+orderId+"' order by e.rank,e.msMatServiceHeaderSpTblByMaterialPanelSpId.materialServiceSpId,e.msMatServiceHeaderSpTblByMatTestGroupSpId.materialServiceSpId,e.masterTestTbl.testId asc ");
					list = (ArrayList<LabResultMcTbl>)session.createQuery(queryBuf.toString()).list();
				}
				session.getTransaction().commit();
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
			}finally {
				if(session.isOpen()){
					session.close();
				}
			}
			return list;
		}
		
		public ArrayList getDepartmentsFromServiceList(String patientID,String episodeID,String orderId,String barcodeId,String SerRenId) {
			ArrayList	list		=	null;
			
			Session session  			=	HibernateUtil.getSessionFactory().openSession();	
			try{
				session.beginTransaction();
				if(!patientID.equals("") && !episodeID.equals("") && !orderId.equals("") && !SerRenId.equals("") ){
					
					StringBuffer queryBuf  		= 	new StringBuffer("select e.masterTestTbl.msMatServiceHeaderSpTbl.masterDepartmentTbl.deptId from LabResultMcTbl e where  e.patientDetailsTbl.patientId='"+patientID+"' and e.episodeDetailsTbl.episodeId='"+episodeID+"' and e.episodeServiceRenderedTbl.serviceRenderedId='"+SerRenId+"' and e.orderId='"+orderId+"' group by e.masterTestTbl.msMatServiceHeaderSpTbl.masterDepartmentTbl.deptId ");
					list = (ArrayList)session.createQuery(queryBuf.toString()).list();
				}
				session.getTransaction().commit();
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
			}finally {
				if(session.isOpen()){
					session.close();
				}
			}
			return list;
		}
		
		public ArrayList getParameterValuesOld(Integer paramId,String gender,Date patDate,Session session,Date serviceOrderedDate) {
			
			ArrayList<ParametersValueTbl> finalParamList	= 	new ArrayList<ParametersValueTbl>();
			
			try{
				ArrayList testList	=	new ArrayList();
				testList.add(823);//823	Red blood cell count
				testList.add(468);//468	Haemoglobin 
				testList.add(822);//822	Hematocrit 
				testList.add(824);//824	MCV
				testList.add(825);//825	MCH
				testList.add(830);//830	MCHC
				testList.add(836);//836	Neutrophils
				testList.add(837);//837	Lymphocytes
				testList.add(839);//839	Monocytes
				testList.add(840);//840	Eosinophils
				testList.add(841);//841	Basophils
				testList.add(785);//785	Platelet Count 
				testList.add(835);//835	White Blood cell count
				
				
				ArrayList<ParametersValueTbl> paramList	= (ArrayList<ParametersValueTbl>)session.createQuery("from ParametersValueTbl a where a.masterTestParametersTbl.testParamId="+paramId +" order by parametersValueId").list();
				
				Iterator it1 =	paramList.iterator();
				Long diffDays  = 0l;
				Calendar currCal 	  =	 Calendar.getInstance();
				currCal.setTime(serviceOrderedDate);
				currCal.add( Calendar.DAY_OF_YEAR, 1);
				Date nextDay 		= 	currCal.getTime();
				diffDays  =  ExpiryDateCheck.dateDifferenceWithOrderDate(patDate,nextDay);
				
				while (it1.hasNext()) {
					long fromAge	=	0;
					long toAge		=	0;
					ParametersValueTbl type = (ParametersValueTbl) it1.next();
  				    	if( type!=null && type.getUnitFromAge()!=null && type.getFromAge()!=null){
		  				    if(type.getUnitFromAge().equalsIgnoreCase("day(s)")){
		  				    	fromAge	=	type.getFromAge();
		  				    	
		  				    }
		  				    if(type.getUnitFromAge().equalsIgnoreCase("week(s)")){
		  				    	fromAge	=	type.getFromAge()*7;
		  				    	
		  				    }
		  				    if(type.getUnitFromAge().equalsIgnoreCase("month(s)")){
		  				    	fromAge	=	type.getFromAge()*30;
		  				    	
		  				    }
		  				    if(type.getUnitFromAge().equalsIgnoreCase("year(s)")){
		  				    	fromAge	=	type.getFromAge()*365;
		  				    	
		  				    }
  				    	}
  				    	if(type!=null && type.getUnitToAge()!=null && type.getToAge()!=null){
		  				    if(type.getUnitToAge().equalsIgnoreCase("day(s)")){
		  				    	toAge	=	type.getToAge();
		  				    	
		  				    }
		  				    if(type.getUnitToAge().equalsIgnoreCase("week(s)")){
		  				
		  				    	toAge	=	type.getToAge()*7;
		  				    	
		  				    }
		  				    if(type.getUnitToAge().equalsIgnoreCase("month(s)")){
		  				    	toAge	=	type.getToAge()*30;
		  				   	
		  				    }
		  				    if(type.getUnitToAge().equalsIgnoreCase("year(s)")){
		  				    	toAge	=	type.getToAge()*365;
		  				    	
		  				    }
  				    	}
  				    if(testList.contains(paramId)){
	  				    if((fromAge<diffDays && diffDays<toAge) || (type!=null && type.getMasterHumanTypeTbl()!=null)){
	  				    	if(type!=null && type.getMasterHumanTypeTbl()!=null && fromAge>=(13*365 )){
	  				    		if(diffDays>=(13*365 ) && type.getMasterHumanTypeTbl().getHumanTypeDesc().equalsIgnoreCase(gender) && gender.equalsIgnoreCase("Female")){
	  				    			finalParamList.add(type);
	  				    		}else if(diffDays>=(13*365 ) && type.getMasterHumanTypeTbl().getHumanTypeDesc().equalsIgnoreCase(gender) && gender.equalsIgnoreCase("Male")){
	  				    			finalParamList.add(type);
	  				    		}
	  				    	}else if(fromAge<diffDays && diffDays<toAge){
	  				    		finalParamList.add(type);
	  				    	}else if(diffDays>=0 && diffDays<=15){
	  				    		finalParamList.add(type);
	  				    	}
	  				    }
  				    }else{
					if((fromAge<diffDays && diffDays<toAge) && (type!=null && type.getMasterHumanTypeTbl()!=null)){
  				    		if(type.getMasterHumanTypeTbl().getHumanTypeDesc().equalsIgnoreCase(gender) && (fromAge<diffDays && diffDays<toAge) ){
  				    			
  				    			finalParamList.add(type);
  				    		}
  				    	}else{
	  				    	 if((fromAge<diffDays && diffDays<toAge) || (type!=null && type.getMasterHumanTypeTbl()!=null)){
	 	  				    	if(type!=null && type.getMasterHumanTypeTbl()!=null ){
	 	  				    		
	 	  				    		if(type.getMasterHumanTypeTbl().getHumanTypeDesc().equalsIgnoreCase(gender)&& fromAge==0 && toAge==0){
	 	  				    			
	 	  				    			finalParamList.add(type);
	 	  				    		}else if(fromAge>=(18*365 ) &&  type.getMasterHumanTypeTbl().getHumanTypeDesc().equalsIgnoreCase("Adult")){
	 	  				    			
	 	  				    			finalParamList.add(type);
	 	  				    		}else if(fromAge<=30 && type.getMasterHumanTypeTbl().getHumanTypeDesc().equalsIgnoreCase("Newborn") ){
	 	  				    			
	 	  				    			finalParamList.add(type);
	 	  				    		}else if((fromAge>=31 && fromAge<=(365)) &&  type.getMasterHumanTypeTbl().getHumanTypeDesc().equalsIgnoreCase("Infant") ){
	 	  				    			
	 	  				    			finalParamList.add(type);
	 	  				    		}else if((fromAge>(365) && fromAge<(18*365)) && type.getMasterHumanTypeTbl().getHumanTypeDesc().equalsIgnoreCase("Children")){
	 	  				    			
	 	  				    			finalParamList.add(type);
	 	  				    		}
	 	  				    	}else{//age based adding
	 	  				    		
	 	  				    		finalParamList.add(type);
	 	  				    	}
	 	  				    }
  				        }	 
  				    }
				}
				testList.clear();
				if(finalParamList!=null && finalParamList.size()==0){
					Iterator it2 =	paramList.iterator();
					while (it2.hasNext()) {
						ParametersValueTbl type = (ParametersValueTbl) it2.next();
						finalParamList.add(type);
					}
				}
  				
			} catch(Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return finalParamList;
		}
		
		
		//new parameters method
		
		public ArrayList getParameterValues(Integer paramId,String gender,Date patDate,Session session,Date serviceOrderedDate) {
			
			ArrayList<ParametersValueTbl> finalParamList	= 	new ArrayList<ParametersValueTbl>();
			
			try{
				session.beginTransaction();
				ArrayList testList	=	new ArrayList();
				testList.add(823);//823	Red blood cell count
				testList.add(468);//468	Haemoglobin 
				testList.add(822);//822	Hematocrit 
				testList.add(824);//824	MCV
				testList.add(825);//825	MCH
				testList.add(830);//830	MCHC
				testList.add(836);//836	Neutrophils
				testList.add(837);//837	Lymphocytes
				testList.add(839);//839	Monocytes
				testList.add(840);//840	Eosinophils
				testList.add(841);//841	Basophils
				testList.add(785);//785	Platelet Count 
				testList.add(835);//835	White Blood cell count
				
				ArrayList<ParametersValueTbl> paramList	= (ArrayList<ParametersValueTbl>)session.createQuery("from ParametersValueTbl a where a.masterTestParametersTbl.testParamId="+paramId +" order by parametersValueId").list();
								session.getTransaction().commit();
				Iterator it1 =	paramList.iterator();
				Long diffDays  = 0l;
				Calendar currCal 	  =	 Calendar.getInstance();
				currCal.setTime(serviceOrderedDate);
				Date nextDay 		= 	currCal.getTime();
				diffDays  =  ExpiryDateCheck.DifferenceWithOrderDate(patDate,nextDay);
				Double age = (double) diffDays;
				boolean checkAge = true;
				while (it1.hasNext()) {
					long fromAge	=	0;
					long toAge		=	0;
					ParametersValueTbl type = (ParametersValueTbl) it1.next();
  				    	if( type!=null && type.getUnitFromAge()!=null && type.getFromAge()!=null){
		  				    if(type.getUnitFromAge().equalsIgnoreCase("day(s)")){
		  				    	fromAge	=	type.getFromAge();
		  				    	
		  				    }
		  				    if(type.getUnitFromAge().equalsIgnoreCase("week(s)")){
		  				    	fromAge	=	type.getFromAge()*7;
		  				    	
		  				    }
		  				    if(type.getUnitFromAge().equalsIgnoreCase("month(s)")){
		  				    	fromAge	=	type.getFromAge()*30;
		  				    	
		  				    }
		  				    if(type.getUnitFromAge().equalsIgnoreCase("year(s)")){
		  				    	fromAge	=	type.getFromAge()*365;
		  				    	
		  				    }
  				    	}
  				    	if(type!=null && type.getUnitToAge()!=null && type.getToAge()!=null){
		  				    if(type.getUnitToAge().equalsIgnoreCase("day(s)")){
		  				    	toAge	=	type.getToAge();
		  				    	
		  				    }
		  				    if(type.getUnitToAge().equalsIgnoreCase("week(s)")){
		  				
		  				    	toAge	=	type.getToAge()*7;
		  				    	
		  				    }
		  				    if(type.getUnitToAge().equalsIgnoreCase("month(s)")){
		  				    	toAge	=	type.getToAge()*30;
		  				   	
		  				    }
		  				    if(type.getUnitToAge().equalsIgnoreCase("year(s)")){
		  				    	toAge	=	type.getToAge()*365;
		  				    	
		  				    }
  				    	}
  				    //if(testList.contains(paramId)){
  				    	//if(diffDays>=fromAge && diffDays<=toAge && (type!=null && type.getMasterHumanTypeTbl()!=null)){
  				    		if(type!=null && type.getMasterHumanTypeTbl()!=null && type.getMasterHumanTypeTbl().getHumanTypeDesc().equalsIgnoreCase(gender)){
  				    			if(type.getOperator1()!=null && type.getOperator2()!=null && type.getFromAge()!=null && type.getToAge()!=null) {
  				    				checkAge = util.checkAgeFormTestParameters(type, age, gender);
  				    				if(checkAge) {
  				    					finalParamList.add(type);
  				    					break;
  				    				}
  				    			}
  				    		}
  				    	/*else{
  				    	//if(diffDays>=fromAge && diffDays<=toAge && (type!=null && type.getMasterHumanTypeTbl()!=null)){
  				    		if(type!=null && type.getMasterHumanTypeTbl()!=null && type.getMasterHumanTypeTbl().getHumanTypeDesc().equalsIgnoreCase(gender)){
  				    			finalParamList.add(type);
  				    		}
  				    	//}
  				    	}*/
  				    //}
				}
				testList.clear();
				if(finalParamList!=null && finalParamList.size()==0){
					Iterator it2 =	paramList.iterator();
					while (it2.hasNext()) {
						ParametersValueTbl type = (ParametersValueTbl) it2.next();
						checkAge = util.checkAgeFormTestParameters(type, age, gender);
		    			if(checkAge) {
						finalParamList.add(type);
		    			break;
		    			}else {
		    				type.setValue1(0.0);
		    				type.setValue2(0.0);
		    				finalParamList.add(type);
			    			//break;
		    			}
					}
				}
  				
			} catch(Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return finalParamList;
		}
		
		public void updatePrintCount(Long printCount,Integer servicRenId,String issuedTo){
			
			
			Session session 	= 	null;
			session  					=	HibernateUtil.getSessionFactory().openSession();
			try{
				session.beginTransaction();
				String usql					=	"update LabResultMcTbl l set printCount='"+printCount+"',printIssuedTo='"+issuedTo+"' where l.episodeServiceRenderedTbl.serviceRenderedId='"+servicRenId+"'";
			    session.createQuery(usql).executeUpdate(); 
				
				session.getTransaction().commit();
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
			}finally {
				if(session.isOpen()){
					session.close();
				}
			}
		}
			
		public ArrayList searchLabResultAuthView(String patientID,Date fdate,Date tdate,String deptId,String serviceId,String status) {
			
			ArrayList<LabResultMcTbl>	resultList	=	new ArrayList<LabResultMcTbl>();
			ArrayList	list		=	new ArrayList();
			Hashtable ht			=	new Hashtable();
			Session session  			=	HibernateUtil.getSessionFactory().openSession();	
			SimpleDateFormat sdf					=	new SimpleDateFormat(util.getDateFormat());
			try{
				session.beginTransaction();
				StringBuffer queryBuf  		= 	new StringBuffer("from LabResultMcTbl e where  e.authorization='1' and e.isRecord='0' " );
				if(fdate!=null && tdate!=null) {
					queryBuf.append(" and  "+util.getDateFunction()+"(e.generatedDate) between '"+sdf.format(fdate)+"' and '"+sdf.format(tdate)+"' ");
				}
				if(patientID!=null && !patientID.equals("")) {
					queryBuf.append(" and e.patientDetailsTbl.patientId='"+patientID+"' ");
				}
				if(deptId!=null && !deptId.equals("")) {
					queryBuf.append(" and  e.episodeServiceRenderedTbl.masterDepartmentTbl.deptId='"+Integer.parseInt(deptId)+"' ");
				}
				if(serviceId!=null && !serviceId.equals("")) {
					queryBuf.append(" and  e.episodeServiceRenderedTbl.msMatServiceHeaderSpTbl.materialServiceSpId='"+serviceId+"' ");
				}
				queryBuf.append(" order by e.patientDetailsTbl.patientId ,e.episodeServiceRenderedTbl.generatedTime");
				if((fdate!=null && tdate!=null)|| (deptId!=null && !deptId.equals(""))||(serviceId!=null && !serviceId.equals(""))||(patientID!=null && !patientID.equals(""))){
					
					list = (ArrayList)session.createQuery(queryBuf.toString()).list();
					
				}
				if (list != null && list.size() > 0) {
					Iterator tit			=	list.iterator();
					while(tit.hasNext()) {
						LabResultMcTbl lab		=	(LabResultMcTbl)tit.next();
						if(ht.containsKey(lab.getEpisodeServiceRenderedTbl().getServiceRenderedId())){
							LabResultMcTbl reLab		=	(LabResultMcTbl)ht.get(lab.getEpisodeServiceRenderedTbl().getServiceRenderedId());
							ArrayList<MasterDepartmentTbl> addDeptList	=	reLab.getDeptList();
							if(!addDeptList.contains(lab.getMasterTestTbl().getMsMatServiceHeaderSpTbl().getMasterDepartmentTbl())){
								
								addDeptList.add(lab.getMasterTestTbl().getMsMatServiceHeaderSpTbl().getMasterDepartmentTbl());
								reLab.setDeptList(addDeptList);
							}
							ht.put(lab.getEpisodeServiceRenderedTbl().getServiceRenderedId(),reLab);
						} else {
							ArrayList<MasterDepartmentTbl> deptList	=	new ArrayList<MasterDepartmentTbl>();
							deptList.add(lab.getMasterTestTbl().getMsMatServiceHeaderSpTbl().getMasterDepartmentTbl());
							lab.setDeptList(deptList);
							ht.put(lab.getEpisodeServiceRenderedTbl().getServiceRenderedId(),lab);
						}
					}
				}
				session.getTransaction().commit();
				if(ht!=null && ht.size()>0){
					Collection<LabResultMcTbl> clo	=	ht.values();
					for (LabResultMcTbl res:clo) {
						res.setStatus("Result Authorized");
						resultList.add(res);
					}
				}
				
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}
			finally {
				if(session.isOpen()){session.close();}
			}
			return resultList;
		}
		
		public ArrayList searchsavedLabResultAuthDisp(String patientID,String episodeID,String orderId,String SerRenId,String testDept) {
			ArrayList	list		=	new ArrayList();
			
			Session session  			=	HibernateUtil.getSessionFactory().openSession();
			try{
				session.beginTransaction();
				StringBuffer queryBuf  		= 	new StringBuffer("from LabResultMcTbl e where e.authorization='1' " );
				if(!patientID.equals("") && !episodeID.equals("") && !orderId.equals("") && !SerRenId.equals("") ){
					queryBuf.append(" and e.patientDetailsTbl.patientId='"+patientID+"' and e.episodeDetailsTbl.episodeId='"+episodeID+"' and e.episodeServiceRenderedTbl.serviceRenderedId='"+SerRenId+"' and e.orderId='"+orderId+"' "); 
				}
				if(!testDept.equals("")){
					queryBuf.append(" and e.masterTestTbl.msMatServiceHeaderSpTbl.masterDepartmentTbl.deptId="+testDept);
				}
				queryBuf.append(" order by e.rank asc ");
				
				list = (ArrayList)session.createQuery(queryBuf.toString()).list();
				if(list!=null && list.size()>0){
					Iterator it = list.iterator();
					while (it.hasNext()) {
						LabResultMcTbl res = (LabResultMcTbl) it.next();
						String gender	=	"";
						if(res.getPatientDetailsTbl()!=null && res.getPatientDetailsTbl().getMasterGenderTbl()!=null){
							gender	=	res.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
						}
						
						Object[] obj 	= 	(Object[])session.createQuery("select a.generatedDate,a.manualResult from LabResultMcTbl a where a.resultId!='"+res.getResultId()+"' and a.masterTestTbl.testId='"+res.getMasterTestTbl().getTestId()+"' and  a.patientDetailsTbl.patientId='"+res.getPatientDetailsTbl().getPatientId()+"' and a.masterTestParametersTbl.testParamId='"+res.getMasterTestParametersTbl().getTestParamId()+"'  order by resultId desc").setMaxResults(1).uniqueResult();
						
						
						if(obj!=null && obj.length>1){
							if(obj[0]!=null && !obj[0].equals("")){
								res.setPreviousDate(sdf1.format((Date)obj[0]));
							}
							if(obj[1]!=null && !obj[1].equals("")){
								res.setPreviousResult(obj[1].toString());
							}
					    }
						//session.getTransaction().commit();
						ArrayList<ParametersValueTbl> paramList	=	getParameterValues(res.getMasterTestParametersTbl().getTestParamId(),gender,res.getPatientDetailsTbl().getDob(),session,res.getEpisodeServiceRenderedTbl().getGeneratedDate());
						if(paramList!=null && paramList.size()>0){
		  					res.setParamValuesList(paramList);
		  				}
					}
				}
				
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}
			finally {
				if(session.isOpen()){session.close();}
			}
			return list;
		}
		//Microbiology
		
		public ArrayList searchOfflieResultMicro(String patientID,String episodeID,String orderId,String SerRenId,String testDept) {
			
			ArrayList<LabResultMcTbl>	sampleList	=	new ArrayList<LabResultMcTbl>();
			ArrayList	list		=	new ArrayList();
			Session session  			=	HibernateUtil.getSessionFactory().openSession();
			try{
				session.beginTransaction();
				StringBuffer queryBuf  		= 	new StringBuffer("from LabSampleMcTbl e where  e.sampleId not in (select r.labSampleMcTbl.sampleId from LabResultMcTbl r  where r.patientDetailsTbl.patientId=e.patientDetailsTbl.patientId and r.cancelResult=0 ) " );
				if(!patientID.equals("") && !episodeID.equals("") && !orderId.equals("") && !SerRenId.equals("") ){
					queryBuf.append(" and e.patientDetailsTbl.patientId='"+patientID+"' and e.episodeDetailsTbl.episodeId='"+episodeID+"' and e.episodeServiceRenderedTbl.serviceRenderedId='"+SerRenId+"' and e.orderID='"+orderId+"'"); 
				}
				if(!testDept.equals("")){
					queryBuf.append(" and e.masterTestTbl.msMatServiceHeaderSpTbl.masterDepartmentTbl.deptId="+testDept);
				}
				queryBuf.append(" order by e.rank asc ");
				
				list = (ArrayList)session.createQuery(queryBuf.toString()).list();
				
				if (list != null && list.size() > 0) {
					Iterator tit			=	list.iterator();
					while(tit.hasNext()) {
						LabSampleMcTbl lab		=	(LabSampleMcTbl)tit.next();
						LabResultMcTbl reLab	=	new LabResultMcTbl();
						reLab.setLabSampleMcTbl(lab);
						reLab.setPatientDetailsTbl(lab.getPatientDetailsTbl());
						reLab.setEpisodeDetailsTbl(lab.getEpisodeDetailsTbl());
						reLab.setEpisodeServiceRenderedTbl(lab.getEpisodeServiceRenderedTbl());
						reLab.setOrderId(lab.getOrderID());
						reLab.setBarcodeId(lab.getBarcodeID());
						reLab.setMsMatServiceHeaderSpTblByMaterialPanelSpId(lab.getMsMatServiceHeaderSpTblPanel());
						reLab.setMsMatServiceHeaderSpTblByMatTestGroupSpId(lab.getMsMatServiceHeaderSpTblGroup());
						reLab.setMasterTestTbl(lab.getMasterTestTbl());
						reLab.setMasterTestParametersTbl(lab.getMasterTestParametersTbl());
						reLab.setRank(lab.getRank());
						String gender	=	"";
						if(lab.getPatientDetailsTbl()!=null && lab.getPatientDetailsTbl().getMasterGenderTbl()!=null){
							gender	=	lab.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
						}
						StringBuffer query	=	new StringBuffer("select result,machineName,status,organismCode,antibioticCode,micResult from LabResultTempTbl c where c.manualResult IS NOT NULL");
						if(lab.getMsMatServiceHeaderSpTblPanel()!=null && lab.getMsMatServiceHeaderSpTblPanel().getMaterialServiceSpId()!=null && !lab.getMsMatServiceHeaderSpTblPanel().getMaterialServiceSpId().equals("") ){
							query.append(" and c.materialPanelSpId = '"+lab.getMsMatServiceHeaderSpTblPanel().getMaterialServiceSpId()+"' ");
						}
						if(lab.getMsMatServiceHeaderSpTblGroup() !=null && lab.getMsMatServiceHeaderSpTblGroup().getMaterialServiceSpId()!=null && !lab.getMsMatServiceHeaderSpTblGroup().getMaterialServiceSpId().equals("") ){
							query.append(" and c.matTestGroupSpId = '"+lab.getMsMatServiceHeaderSpTblGroup().getMaterialServiceSpId()+"' ");
						}
						
						if(lab.getMasterTestTbl() !=null && lab.getMasterTestTbl().getTestId()!=null && !lab.getMasterTestTbl().getTestId().equals("") ){
							query.append(" and c.testId = "+lab.getMasterTestTbl().getTestId()+" ");
						}
						
						if(lab.getMasterTestParametersTbl() !=null && lab.getMasterTestParametersTbl().getTestParamId()!=null && !lab.getMasterTestParametersTbl().getTestParamId().equals("") ){
							query.append(" and c.testParamId = "+lab.getMasterTestParametersTbl().getTestParamId()+" ");
						}
						
						if(lab.getEpisodeServiceRenderedTbl()!=null && lab.getEpisodeServiceRenderedTbl().getServiceRenderedId()!=null){
							query.append(" and c.serviceRenderedId = "+lab.getEpisodeServiceRenderedTbl().getServiceRenderedId()+" ");
						}
						
						if(lab.getOrderID()!=null && lab.getOrderID()!=null){
							query.append(" and c.orderId = '"+lab.getOrderID()+"' ");
						}
						query.append(" order by c.resultTempId desc");
						ArrayList resultList	=	(ArrayList)session.createQuery(query.toString()).list();
						
						LabOrganResultTbl labOrg	=	null;
						int jSize	=	0;
						ArrayList<LabOrganResultTbl> organAntiResultList	= null;
						if(resultList!=null && resultList.size()>0){
							jSize	=	resultList.size();
							organAntiResultList	=	new ArrayList<LabOrganResultTbl>();
							for(int i=0;i<jSize; i++){
								Object[] resObj	=	(Object[])resultList.get(i);
								if(resObj!=null && resObj[3]!=null && resObj[4]!=null && !resObj[3].toString().equals("") && !resObj[4].toString().equals("")){
									reLab.setMicrocheck((byte)1);
								    labOrg =	new LabOrganResultTbl();
									if(resObj!=null && resObj[0]!=null){
										labOrg.setResult(resObj[0].toString());
									}
									MasterOrganismTbl organ = (MasterOrganismTbl) util.getObject("MasterOrganismTbl", "organismCode", resObj[3].toString(), 0, 0);
									labOrg.setMasterOrganismTbl(organ);
									MasterAntibioticsTbl antibio = (MasterAntibioticsTbl) util.getObject("MasterAntibioticsTbl", "antibioticsCode", resObj[4].toString(), 0, 0);
									labOrg.setMasterAntibioticsTbl(antibio);
									if(resObj[5]!=null){
										labOrg.setMic(resObj[5].toString());
									}
									organAntiResultList.add(labOrg);
								}else{
									reLab.setManualResult(resObj[0].toString());
									reLab.setResult(resObj[0].toString());
									reLab.setMicrocheck((byte)0);
								}
								if(resObj!=null && resObj[1]!=null){
									reLab.setMachineName(resObj[1].toString());
								}
								if(resObj!=null && resObj[2]!=null){
									reLab.setStatus(resObj[2].toString());
								}
							}
						}
						reLab.setOrganAntiResultList(organAntiResultList);
						
						Object[] obj 	= 	(Object[])session.createQuery("select a.generatedDate,a.resultId from LabResultMcTbl a where  a.masterTestTbl.testId='"+lab.getMasterTestTbl().getTestId()+"' and  a.patientDetailsTbl.patientId='"+lab.getPatientDetailsTbl().getPatientId()+"' and a.masterTestParametersTbl.testParamId='"+lab.getMasterTestParametersTbl().getTestParamId()+"'  order by resultId desc").setMaxResults(1).uniqueResult();
						
						
						if(obj!=null && obj.length>1){
							if(obj[0]!=null && !obj[0].equals("")){
								reLab.setPreviousDate(sdf1.format((Date)obj[0]));
							}
							if(obj[1]!=null && !obj[1].equals("")){
								reLab.setPreResultId(obj[1].toString());
							}
					    }
						//session.getTransaction().commit();
						ArrayList<ParametersValueTbl> paramList	=	getParameterValues(lab.getMasterTestParametersTbl().getTestParamId(),gender,lab.getPatientDetailsTbl().getDob(),session,lab.getEpisodeServiceRenderedTbl().getGeneratedDate());
						if(paramList!=null && paramList.size()>0){
		  					reLab.setParamValuesList(paramList);
		  				}
						sampleList.add(reLab);
					}
				}
				
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}
			finally {
				if(session.isOpen()){session.close();}
			}
			return sampleList;
		}
		
		public ArrayList searchsavedLabResultMicro(String patientID,String episodeID,String orderId,String SerRenId,String testDept) {
			ArrayList	list		=	new ArrayList();
			
			Session session  			=	HibernateUtil.getSessionFactory().openSession();
			try{
				session.beginTransaction();
				StringBuffer queryBuf  		= 	new StringBuffer("from LabResultMcTbl e where e.authorization='0' and  e.cancelResult=0 " );
				if(!patientID.equals("") && !episodeID.equals("") && !orderId.equals("") && !SerRenId.equals("") ){
					queryBuf.append(" and e.patientDetailsTbl.patientId='"+patientID+"' and e.episodeDetailsTbl.episodeId='"+episodeID+"' and e.episodeServiceRenderedTbl.serviceRenderedId='"+SerRenId+"' and e.orderId='"+orderId+"' "); 
				}
				if(!testDept.equals("")){
					queryBuf.append(" and e.masterTestTbl.msMatServiceHeaderSpTbl.masterDepartmentTbl.deptId="+testDept);
				}
				queryBuf.append(" order by e.rank asc ");
				
				list = (ArrayList)session.createQuery(queryBuf.toString()).list();
				if(list!=null && list.size()>0){
					Iterator it = list.iterator();
					while (it.hasNext()) {
						LabResultMcTbl res = (LabResultMcTbl) it.next();
						String gender	=	"";
						if(res.getPatientDetailsTbl()!=null && res.getPatientDetailsTbl().getMasterGenderTbl()!=null){
							gender	=	res.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
						}
						Object[] obj 	= 	(Object[])session.createQuery("select a.generatedDate,a.resultId from LabResultMcTbl a where a.resultId!='"+res.getResultId()+"' and a.masterTestTbl.testId='"+res.getMasterTestTbl().getTestId()+"' and  a.patientDetailsTbl.patientId='"+res.getPatientDetailsTbl().getPatientId()+"' and a.masterTestParametersTbl.testParamId='"+res.getMasterTestParametersTbl().getTestParamId()+"'  order by resultId desc").setMaxResults(1).uniqueResult();
											
						if(obj!=null && obj.length>1){
							if(obj[0]!=null && !obj[0].equals("")){
								res.setPreviousDate(sdf1.format((Date)obj[0]));
							}
							if(obj[1]!=null && !obj[1].equals("")){
								res.setPreResultId(obj[1].toString());
							}
					    }
						
						ArrayList<LabOrganResultTbl> organAntiResultList = util.tableDetailsOrderById("LabOrganResultTbl", "labResultMcTbl", res.getResultId().toString(), "labOrganResultId");
						
						if(organAntiResultList!=null && organAntiResultList.size()>0){
		  					res.setOrganAntiResultList(organAntiResultList);
		  				}
						//session.getTransaction().commit();
						ArrayList<ParametersValueTbl> paramList	=	getParameterValues(res.getMasterTestParametersTbl().getTestParamId(),gender,res.getPatientDetailsTbl().getDob(),session,res.getEpisodeServiceRenderedTbl().getGeneratedDate());
						if(paramList!=null && paramList.size()>0){
		  					res.setParamValuesList(paramList);
		  				}
					}
				}
				
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}
			finally {
				if(session.isOpen()){session.close();}
			}
			return list;
		}
		public ArrayList searchsavedLabResultAuthDispMicro(String patientID,String episodeID,String orderId,String SerRenId,String testDept) {
			ArrayList	list		=	new ArrayList();
			
			Session session  			=	HibernateUtil.getSessionFactory().openSession();
			try{
				session.beginTransaction();
				StringBuffer queryBuf  		= 	new StringBuffer("from LabResultMcTbl e where e.authorization='1' " );
				if(!patientID.equals("") && !episodeID.equals("") && !orderId.equals("") && !SerRenId.equals("") ){
					queryBuf.append(" and e.patientDetailsTbl.patientId='"+patientID+"' and e.episodeDetailsTbl.episodeId='"+episodeID+"' and e.episodeServiceRenderedTbl.serviceRenderedId='"+SerRenId+"' and e.orderId='"+orderId+"' "); 
				}
				if(!testDept.equals("")){
					queryBuf.append(" and e.masterTestTbl.msMatServiceHeaderSpTbl.masterDepartmentTbl.deptId="+testDept);
				}
				queryBuf.append(" order by e.rank asc ");
				
				list = (ArrayList)session.createQuery(queryBuf.toString()).list();
				if(list!=null && list.size()>0){
					Iterator it = list.iterator();
					while (it.hasNext()) {
						LabResultMcTbl res = (LabResultMcTbl) it.next();
						String gender	=	"";
						if(res.getPatientDetailsTbl()!=null && res.getPatientDetailsTbl().getMasterGenderTbl()!=null){
							gender	=	res.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
						}
						
						Object[] obj 	= 	(Object[])session.createQuery("select a.generatedDate,a.resultId from LabResultMcTbl a where a.resultId!='"+res.getResultId()+"' and a.masterTestTbl.testId='"+res.getMasterTestTbl().getTestId()+"' and  a.patientDetailsTbl.patientId='"+res.getPatientDetailsTbl().getPatientId()+"' and a.masterTestParametersTbl.testParamId='"+res.getMasterTestParametersTbl().getTestParamId()+"'  order by resultId desc").setMaxResults(1).uniqueResult();
						
						if(obj!=null && obj.length>1){
							if(obj[0]!=null && !obj[0].equals("")){
								res.setPreviousDate(sdf1.format((Date)obj[0]));
							}
							if(obj[1]!=null && !obj[1].equals("")){
								res.setPreResultId(obj[1].toString());
							}
					    }
						ArrayList<LabOrganResultTbl> organAntiResultList = util.tableDetailsOrderById("LabOrganResultTbl", "labResultMcTbl", res.getResultId().toString(), "labOrganResultId");
						
						if(organAntiResultList!=null && organAntiResultList.size()>0){
		  					res.setOrganAntiResultList(organAntiResultList);
		  				}
						//session.getTransaction().commit();
						ArrayList<ParametersValueTbl> paramList	=	getParameterValues(res.getMasterTestParametersTbl().getTestParamId(),gender,res.getPatientDetailsTbl().getDob(),session,res.getEpisodeServiceRenderedTbl().getGeneratedDate());
						if(paramList!=null && paramList.size()>0){
		  					res.setParamValuesList(paramList);
		  				}
					}
				}
				
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}
			finally {
				if(session.isOpen()){session.close();}
			}
			return list;
		}
		/** Govind
	     * @param saving object into table .
	     * @return boolean.
	     */
		public boolean save(Object bean) {
			
			boolean flag 					= 	false;
			Session session 	 		= 	HibernateUtil.getSessionFactory().openSession();
			try {
				session.beginTransaction();	
				session.save(bean);
				session.getTransaction().commit();
				flag 						= 	true;
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
	            session.getTransaction().rollback();			
			}
			finally{
				 if(session.isOpen()){session.close();}
			}
			return flag;
		}
		
		public String saveCollectedSample(ArrayList<PackageGroupTestTbl> sampleList,String collSite,String collRout,HttpServletRequest request,String samplecollectremarks){
			
			
			boolean flag				= 	false;
			String barcodeID            = "";
			try{
				LabSampleMcTbl bean		= 	null;
				LabResultTempTbl TempTbl =  null;
				MasterCollectionRouteTbl route				=	null;
				MasterCollectionSiteTbl	csite				=	null;
				MasterTestParametersTbl	param				=	null;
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
				int year 									=	Calendar.getInstance().get(Calendar.YEAR);
				String id	=	"";
				synchronized (this) {
					id	=	util.getCurrentRunningNumber(1026,year,user.getMasterServiceEntityTbl().getServiceEntityId());
					
					util.updateCurrentRunningNumber(1026,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
				}
				for (PackageGroupTestTbl vo	: sampleList) {
					bean		= 	new LabSampleMcTbl();
					TempTbl     =   new LabResultTempTbl();
					bean.setPatientDetailsTbl(vo.getPatientDetailsTbl());
					TempTbl.setPatientId(vo.getPatientDetailsTbl().getPatientId());
					bean.setEpisodeDetailsTbl(vo.getEpisodeDetailsTbl());
					TempTbl.setEpisodeId(vo.getEpisodeDetailsTbl().getEpisodeId());
					bean.setBarcodeID(vo.getSmpBarcodeId());//last hav to set from num range
					TempTbl.setBarcodeId(vo.getSmpBarcodeId());
					bean.setEpisodeServiceRenderedTbl(vo.getEpisodeServiceRenderedTbl());
					TempTbl.setServiceRenderedId(vo.getEpisodeServiceRenderedTbl().getServiceRenderedId());
					if(vo.getMsMatServiceHeaderSpTblByMsPanelId()!=null){
						bean.setMsMatServiceHeaderSpTblPanel(vo.getMsMatServiceHeaderSpTblByMsPanelId());
						TempTbl.setMaterialPanelSpId(vo.getMsMatServiceHeaderSpTblByMsPanelId().getMaterialServiceSpId());
					}
					if(vo.getMsMatServiceHeaderSpTblByMsGroupId()!=null){
						bean.setMsMatServiceHeaderSpTblGroup(vo.getMsMatServiceHeaderSpTblByMsGroupId());
						TempTbl.setMatTestGroupSpId(vo.getMsMatServiceHeaderSpTblByMsGroupId().getMaterialServiceSpId());
					}
					
					//for Single Laboratory Service
					if(vo.getMsMatServiceHeaderSpTblByMsTestId()!=null){
						TempTbl.setMachineID(vo.getMsMatServiceHeaderSpTblByMsTestId().getMachineID());
						TempTbl.setMachineCode(vo.getMsMatServiceHeaderSpTblByMsTestId().getMachineServiceCode());
						TempTbl.setMachineName(vo.getMsMatServiceHeaderSpTblByMsTestId().getMachineServiceName());
						
						TempTbl.setMachineID2(vo.getMsMatServiceHeaderSpTblByMsTestId().getMachineID2());
						TempTbl.setMachineCode2(vo.getMsMatServiceHeaderSpTblByMsTestId().getMachineServiceCode2());
						TempTbl.setMachineName2(vo.getMsMatServiceHeaderSpTblByMsTestId().getMachineServiceName2());
						TempTbl.setVitrousFlagStatus('N');
					}
					
					if(vo.getOrderId()!=null){
						bean.setOrderID(vo.getOrderId());
						TempTbl.setOrderId(vo.getOrderId());
					}
					if(vo.getVolumeRequired()!=null && !vo.getVolumeRequired().equals("")){
						bean.setVolumeRequried(vo.getVolumeRequired());
					}
					if(vo.getRank()!=null && !vo.getRank().equals("")){
						bean.setRank(Double.parseDouble(vo.getRank()));
					}
					MasterTestTbl testBean	=	(MasterTestTbl) util.getObject("MasterTestTbl", "msMatServiceHeaderSpTbl.materialServiceSpId",vo.getMsMatServiceHeaderSpTblByMsTestId().getMaterialServiceSpId(), 0, 0l);
					bean.setMasterTestTbl(testBean);
					TempTbl.setTestId(testBean.getTestId());
					bean.setMasterContainerTypeTbl(vo.getMasterContainerTypeTbl());
					//from assignment table
				
					Integer param1	=	getParamID(testBean.getTestId());
				
					if(param1!=null && param1!=0){
						param		=	new MasterTestParametersTbl();
						param.setTestParamId(param1);
					}
					bean.setMasterTestParametersTbl(param);
					if(param!=null){
						TempTbl.setTestParamId(param.getTestParamId());
					}
					long serverTime 		=	System.currentTimeMillis(); // Get current server time.
					Date date 				=	new Date(serverTime);
					Calendar cal 			= Calendar.getInstance();
					bean.setDateOfCollection(date);
					TempTbl.setGeneratedDate(date);
			    	bean.setTimeOfCollection(cal.getTime());
			    	TempTbl.setGeneratedTime(cal.getTime());
					bean.setEmpDetailsTbl(user.getEmpDetailsTbl());
					
					if(collSite!=null && !collSite.equals("")){
						csite		= 	new MasterCollectionSiteTbl();
						
						csite.setCollectionSiteId(Integer.parseInt(collSite));
					}
					bean.setMasterCollectionSiteTbl(csite);
					
					if(collRout!=null && !collRout.equals("")){
						route		=	new MasterCollectionRouteTbl();
						
						route.setCollectionRouteId(Integer.parseInt(collRout));
					}
					bean.setMasterCollectionRouteTbl(route);
					bean.setIsAcknowledged(false);
					
					bean.setIsAcknowledged(false);
					bean.setIsOutsource(false);
					bean.setIsRejected(false);
					
					bean.setSampleCollectedBy(genBy);
					TempTbl.setGeneratedBy(genBy);
						bean.setBarcodeID(id);
						TempTbl.setBarcodeId(id);
						if(samplecollectremarks!=null && !samplecollectremarks.equals("")){
							bean.setSampleCollectRemarks(samplecollectremarks);
						}
						//Pathology PStatus 
						bean.setPstatus("Pending");
						boolean isRecordPresent = util.isRecordPresentInLabSampleMcTbl(bean);
						if(!isRecordPresent) {
						flag	=	save(bean);
						
						if(flag){
							updateBarCodeInPackGrpTestTbl(vo.getPackageGroupTestId(),id);
						/*	EpisodeServiceRenderedTbl epSer		=	null;
							try{
								epSer = new EpisodeServiceRenderedTbl();
								epSer = vo.getEpisodeServiceRenderedTbl();
								epSer.setSampCollect((byte)1);
								String epdType = "ipd emg dac";
								if(epSer.getEpisodeDetailsTbl()!=null&&epSer.getEpisodeDetailsTbl().getEpisodeType()!=null&&epdType.contains(epSer.getEpisodeDetailsTbl().getEpisodeType().toString())){
									epSer.setServiceAvail((byte)1);
									epSer.setConfirmedQty(1);
								}
								  util.update(epSer);
							}catch(Exception e){
								e.printStackTrace();
								log.error(e);
							}*/
						}
					save(TempTbl);
						}
						
				}//for end
				//barcode purpose
				if(flag){
					barcodeID	=	id;
				}else{
					barcodeID	=	"";
				}
			}catch(Exception e){
				e.printStackTrace();
				log.error(e);
			}
			return barcodeID;
		}
		
		public ArrayList<PackageGroupTestTbl> getPendingOrderList(String patientId,String episodeId,String orderId,Integer contId){
			ArrayList<PackageGroupTestTbl> list	=	new ArrayList<PackageGroupTestTbl>();
			Session session  	=	HibernateUtil.getSessionFactory().openSession();
			try{
				session.beginTransaction();
				StringBuffer qry	=	new StringBuffer("from PackageGroupTestTbl p where p.patientDetailsTbl.patientId='"+patientId+"' and" +
						" p.episodeDetailsTbl.episodeId='"+episodeId+"' and p.orderId='"+orderId+"' and p.masterContainerTypeTbl.containerTypeId='"+contId+"'");
				list				=	(ArrayList<PackageGroupTestTbl>)session.createQuery(qry.toString()).list();
				
				session.getTransaction().commit();
			}catch(Exception e){
				e.printStackTrace();
				session.getTransaction().rollback();
			}finally{
				if(session.isOpen()){session.close();}
			}
			return list;
		}
		public Integer getParamID(Integer testId){
			
			Integer param	=	0;
			Session session  	=	HibernateUtil.getSessionFactory().openSession();
			try{
				session.beginTransaction();
				StringBuffer qry	=	new StringBuffer("select a.masterTestParametersTbl.testParamId from AssignParametersTbl a where  a.masterTestTbl.testId='"+testId+"'");
				
				List list				=	session.createQuery(qry.toString()).setMaxResults(1).list();
				
				if(list!=null && list.size()>0){
					param	=	Integer.parseInt(list.get(0).toString());
				}
				
				
				session.getTransaction().commit();
			}catch(Exception e){
				e.printStackTrace();
				session.getTransaction().rollback();
			}finally{
				if(session.isOpen()){session.close();}
			}
			return param;
		}
		//update barcodeId in packageGroupTestTbl
		public boolean	updateBarCodeInPackGrpTestTbl(Integer packId,String id){
			Boolean flag	=	false;
			Session session  	=	HibernateUtil.getSessionFactory().openSession();	
			try{
				session.beginTransaction();
				StringBuffer qry	=	new StringBuffer("update PackageGroupTestTbl p set p.smpBarcodeId='"+id+"' where p.packageGroupTestId='"+packId+"' ");
				int i	=	session.createQuery(qry.toString()).executeUpdate();
				session.getTransaction().commit();
				
				if(i!=0){
					flag	=	true;
				}
			}catch(Exception e){
				e.printStackTrace();
				session.getTransaction().rollback();
			}finally{
				if(session.isOpen()){session.close();}
			}
			return flag;
		}
		public ArrayList<PackageGroupTestTbl> getPendingOrderList(String episodeId,String patientId,String orderId){
			ArrayList<PackageGroupTestTbl> list	=	new ArrayList<PackageGroupTestTbl>();
			Session session  	=	HibernateUtil.getSessionFactory().openSession();
			try{
				session.beginTransaction();
				StringBuffer qry	=	new StringBuffer("from PackageGroupTestTbl p where p.patientDetailsTbl.patientId='"+patientId+"' and p.episodeDetailsTbl.episodeId='"+episodeId+"' and p.orderId='"+orderId+"'");
				list				=	(ArrayList<PackageGroupTestTbl>)session.createQuery(qry.toString()).list();
				
				session.getTransaction().commit();
			}catch(Exception e){
				e.printStackTrace();
				session.getTransaction().rollback();
			}finally{
				if(session.isOpen()){session.close();}
			}
			return list;
		}
		
		public ArrayList<EpisodeServiceRenderedTbl> getDetailedList(String episodeId,String patientId,String orderId){
			ArrayList<EpisodeServiceRenderedTbl> list	=	new ArrayList<EpisodeServiceRenderedTbl>();
			Session session  	=	HibernateUtil.getSessionFactory().openSession();
			try{
				session.beginTransaction();
				StringBuffer qry	=	new StringBuffer("from EpisodeServiceRenderedTbl p where p.patientDetailsTbl.patientId='"+patientId+"' and p.episodeDetailsTbl.episodeId='"+episodeId+"' and p.orderId='"+orderId+"' and p.masterMaterialGroupSpTbl.materialGroupSpId='29' and p.deleteFlag='1' ");
				list				=	(ArrayList<EpisodeServiceRenderedTbl>)session.createQuery(qry.toString()).list();
				
				session.getTransaction().commit();
			}catch(Exception e){
				e.printStackTrace();
				session.getTransaction().rollback();
			}finally{
				if(session.isOpen()){session.close();}
			}
			return list;
		}
		
		public String getGroupSubHeading(String groupId,Integer testId){
			String subHeading	=	"";
			Session session  	=	HibernateUtil.getSessionFactory().openSession();
			try{
				session.beginTransaction();
				StringBuffer qry	=	new StringBuffer("select p.masterSubPanelTbl.description from MasterTestgroupTestTbl p where p.masterTestgroupTbl.msMatServiceHeaderSpTbl.materialServiceSpId='"+groupId+"' and p.masterTestTbl.testId='"+testId+"' and p.masterSubPanelTbl.subPanelId is not null ");
				subHeading				=	(String)session.createQuery(qry.toString()).setMaxResults(1).uniqueResult();
			
				session.getTransaction().commit();
			}catch(Exception e){
				e.printStackTrace();
				session.getTransaction().rollback();
			}finally{
				 if(session.isOpen()){session.close();}
			}
			return subHeading;
		}
		
		public ArrayList searchLabResultVerified(String patientID,Date fdate,Date tdate,String deptId,String serviceId,String status) {
			
			ArrayList<LabResultMcTbl>	resultList	=	new ArrayList<LabResultMcTbl>();
			ArrayList	list		=	new ArrayList();
			Hashtable ht			=	new Hashtable();
			Session session  			=	HibernateUtil.getSessionFactory().openSession();	
			SimpleDateFormat sdf					=	new SimpleDateFormat(util.getDateFormat());
			try{
				session.beginTransaction();
				StringBuffer queryBuf  		= 	new StringBuffer("from LabResultMcTbl e where  e.authorization='1' and e.isRecord='0' " );
				if(fdate!=null && tdate!=null) {
					queryBuf.append(" and  "+util.getDateFunction()+"(e.generatedDate) between '"+sdf.format(fdate)+"' and '"+sdf.format(tdate)+"' ");
				}
				if(patientID!=null && !patientID.equals("")) {
					queryBuf.append(" and e.patientDetailsTbl.patientId='"+patientID+"' ");
				}
				if(deptId!=null && !deptId.equals("")) {
					queryBuf.append(" and  e.episodeServiceRenderedTbl.masterDepartmentTbl.deptId='"+Integer.parseInt(deptId)+"' ");
				}
				if(serviceId!=null && !serviceId.equals("")) {
					queryBuf.append(" and  e.episodeServiceRenderedTbl.msMatServiceHeaderSpTbl.materialServiceSpId='"+serviceId+"' ");
				}
				queryBuf.append(" order by e.patientDetailsTbl.patientId ,e.episodeServiceRenderedTbl.generatedTime");
				if((fdate!=null && tdate!=null)|| (deptId!=null && !deptId.equals(""))||(serviceId!=null && !serviceId.equals(""))||(patientID!=null && !patientID.equals(""))){
					
					list = (ArrayList)session.createQuery(queryBuf.toString()).list();
					
				}
				if (list != null && list.size() > 0) {
					Iterator tit			=	list.iterator();
					while(tit.hasNext()) {
						LabResultMcTbl lab		=	(LabResultMcTbl)tit.next();
						if(ht.containsKey(lab.getEpisodeServiceRenderedTbl().getServiceRenderedId())){
							LabResultMcTbl reLab		=	(LabResultMcTbl)ht.get(lab.getEpisodeServiceRenderedTbl().getServiceRenderedId());
							ArrayList<MasterDepartmentTbl> addDeptList	=	reLab.getDeptList();
							if(!addDeptList.contains(lab.getMasterTestTbl().getMsMatServiceHeaderSpTbl().getMasterDepartmentTbl())){
								
								addDeptList.add(lab.getMasterTestTbl().getMsMatServiceHeaderSpTbl().getMasterDepartmentTbl());
								reLab.setDeptList(addDeptList);
							}
							ht.put(lab.getEpisodeServiceRenderedTbl().getServiceRenderedId(),reLab);
						} else {
							ArrayList<MasterDepartmentTbl> deptList	=	new ArrayList<MasterDepartmentTbl>();
							deptList.add(lab.getMasterTestTbl().getMsMatServiceHeaderSpTbl().getMasterDepartmentTbl());
							lab.setDeptList(deptList);
							ht.put(lab.getEpisodeServiceRenderedTbl().getServiceRenderedId(),lab);
						}
					}
				}
				session.getTransaction().commit();
				if(ht!=null && ht.size()>0){
					Collection<LabResultMcTbl> clo	=	ht.values();
					for (LabResultMcTbl res:clo) {
						res.setStatus("Result Authorized");
						resultList.add(res);
					}
				}
				
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}
			finally {
				if(session.isOpen()){session.close();}
			}
			return resultList;
		}
		
		
		public Boolean deleteResult(String resultId,Integer serviceRenId){
			
			
			boolean serid	=	false;
			Session session  	=	HibernateUtil.getSessionFactory().openSession();
			try{
				session.beginTransaction();
				Query qry	=	 session.createQuery("delete  from LabResultMcTbl a where a.resultId="+resultId+" and  a.episodeServiceRenderedTbl.serviceRenderedId="+serviceRenId);
				int list				=	qry.executeUpdate();
				if(list>0 ){
					serid	=	true;
				}
				session.getTransaction().commit();
			}catch(Exception e){
				e.printStackTrace();
				session.getTransaction().rollback();
			}finally{
				if(session.isOpen()){session.close();}
			}
			return serid;
		}
		
		public ArrayList searchPendingPrintResult(String patientID,Date fdate,Date tdate,String deptId,String serviceId,String orderId) {
			ArrayList	list			=	null;
			boolean firstClause			=	true;
			ArrayList<LabResultMcTbl>	resultLisst		=	new ArrayList<LabResultMcTbl>();
			
			SimpleDateFormat sdf		=	new SimpleDateFormat(util.getDateFormat());
			Session session  			=	HibernateUtil.getSessionFactory().openSession();	
			try{
				session.beginTransaction();
				StringBuffer queryBuf  		= 	new StringBuffer("select sum(l.authorization),count(l.episodeServiceRenderedTbl.serviceRenderedId),l.episodeServiceRenderedTbl.serviceRenderedId,l.episodeServiceRenderedTbl.serviceAlias,l.patientDetailsTbl.patientId,l.episodeDetailsTbl.episodeId,l.orderId,l.patientDetailsTbl.firstName,l.episodeServiceRenderedTbl.generatedTime,l.patientDetailsTbl.lastName,l.patientDetailsTbl.middleName,l.episodeServiceRenderedTbl.masterDepartmentTbl.deptId,l.episodeServiceRenderedTbl.msMatServiceHeaderSpTbl.mtposMara from LabResultMcTbl l ");
				if(fdate!=null && tdate!=null) {
					queryBuf.append(firstClause ? " where " : " and ");
					queryBuf.append(" "+util.getDateFunction()+"(l.generatedDate) between '"+sdf.format(fdate)+"' and '"+sdf.format(tdate)+"'");
					firstClause 		= 	false;
				}
				if(patientID!=null && !patientID.equals("")) {
					queryBuf.append(firstClause ? " where " : " and ");
					queryBuf.append(" l.patientDetailsTbl.patientId='"+patientID+"' ");
					firstClause 		= 	false;
				}
				if(deptId!=null && !deptId.equals("")) {
					queryBuf.append(firstClause ? " where " : " and ");
					queryBuf.append("  l.episodeServiceRenderedTbl.masterDepartmentTbl.deptId='"+Integer.parseInt(deptId)+"' ");
					firstClause 		= 	false;
				}
				if(serviceId!=null && !serviceId.equals("")) {
					queryBuf.append(firstClause ? " where " : " and ");
					queryBuf.append(" l.episodeServiceRenderedTbl.msMatServiceHeaderSpTbl.materialServiceSpId='"+serviceId+"' ");
					firstClause 		= 	false;
				}
				if(orderId!=null && !orderId.equals("")) {
					queryBuf.append(firstClause ? " where " : " and ");
					queryBuf.append(" l.episodeServiceRenderedTbl.orderId='"+orderId+"' ");
					firstClause 		= 	false;
				}
				queryBuf.append("  group by l.episodeServiceRenderedTbl.serviceRenderedId,l.episodeServiceRenderedTbl.masterDepartmentTbl.deptId,l.episodeServiceRenderedTbl.msMatServiceHeaderSpTbl.mtposMara,l.episodeServiceRenderedTbl.generatedTime , l.episodeServiceRenderedTbl.serviceAlias,l.patientDetailsTbl.patientId,l.patientDetailsTbl.firstName,l.patientDetailsTbl.lastName,l.patientDetailsTbl.middleName ,l.episodeDetailsTbl.episodeId,l.orderId order by l.patientDetailsTbl.patientId ,l.episodeServiceRenderedTbl.generatedTime desc ");
				list = (ArrayList)session.createQuery(queryBuf.toString()).list();
				session.getTransaction().commit();
				if(list!=null && list.size()>0){
					Iterator it = list.iterator();
					PatientDetailsTbl pat				=	null;
					EpisodeDetailsTbl episode 			=	null;
					EpisodeServiceRenderedTbl serRen	=	null;
					LabResultMcTbl lab					=	null;
					session.beginTransaction();
					while (it.hasNext()) {
						lab		=	new LabResultMcTbl();
						pat		=	new PatientDetailsTbl();
						episode	=	new EpisodeDetailsTbl();
						serRen	=	new EpisodeServiceRenderedTbl();
						Object[] object = (Object[]) it.next();
						try{
					
						    Object[] obj 	= 	(Object[])session.createQuery("select distinct(l.episodeServiceRenderedTbl.serviceRenderedId),l.printIssuedTo,l.printCount from LabResultMcTbl l where l.episodeServiceRenderedTbl.serviceRenderedId='"+object[2].toString()+"' and l.episodeServiceRenderedTbl.orderId='"+object[6].toString()+"' ").setMaxResults(1).uniqueResult();
						    
						  if(object[0]!=null && !object[0].equals("") ){
								if(Integer.parseInt(object[0].toString())==Integer.parseInt(object[1].toString())){
									if(obj[2]!=null && Integer.parseInt(obj[2].toString())>0){
										lab.setStatus("Issued");
									}else{
									    lab.setStatus("Authorized");
									}
								}else {
									lab.setStatus("Pending");
								}
							}
						    
						    
						    if(obj[1]!=null && !obj[1].equals("") ){
								lab.setPrintIssuedTo(obj[1].toString());
							}
						}catch(Exception e){
							e.printStackTrace();
						}
						if(object[2]!=null && !object[2].equals("") ){
							serRen.setServiceRenderedId(Integer.parseInt(object[2].toString()));
							if(object[3]!=null && !object[3].equals("")){
								serRen.setServiceAlias(object[3].toString());
							}else{
								serRen.setServiceAlias("");
							}
						}
						if(object[8]!=null && !object[8].equals("") ){
							serRen.setGeneratedTime((Date)object[8]);
						}
						lab.setEpisodeServiceRenderedTbl(serRen);
						if(object[4]!=null && !object[4].equals("") ){
							pat.setPatientId(object[4].toString());
							if(object[7]!=null && !object[7].equals("") ){
								pat.setFirstName(object[7].toString());
							}
							if(object[9]!=null && !object[9].equals("") ){
								pat.setLastName(object[9].toString());
							}
							if(object[10]!=null && !object[10].equals("") ){
								pat.setMiddleName(object[10].toString());
							}
						}
						lab.setPatientDetailsTbl(pat);
						if(object[5]!=null && !object[5].equals("") ){
							episode.setEpisodeId(object[5].toString());
						}
						lab.setEpisodeDetailsTbl(episode);
						if(object[6]!=null && !object[6].equals("") ){
							lab.setOrderId(object[6].toString());
						}
						if(object[11]!=null && !object[11].equals("") ){
							lab.setDeptIDprint(Integer.parseInt(object[11].toString()));
						}
						if(object[12]!=null && !object[12].equals("") ){
							lab.setMtposmara(object[12].toString());
						}
						
						if(lab.getStatus().toString().equals("Pending")){
						resultLisst.add(lab);
						}
					}
					session.getTransaction().commit();
				}
				
			
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}
			finally {
				if(session.isOpen()){session.close();}
			}
			return resultLisst;
		}
		
		
		
		
		
		public boolean updateBloodBankStatus(String pstatus,Long serviceRenderedId){
			boolean flag 						= 	false;
			Session session					= 	HibernateUtil.getSessionFactory().openSession();
			SimpleDateFormat sdf			=	new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			long serverTime 				=	System.currentTimeMillis();
			Date date 						=	new Date(serverTime);
			String date1					=	sdf.format(date);
			
			try {
				Query queryobj          = null;
				session.beginTransaction();
				   if(pstatus.equalsIgnoreCase("Acknowledgement")){
					   queryobj 					=	session.createQuery("update EpisodeServiceRenderedTbl e set e.serviceAvail = '1',e.confirmedQty=1 ,e.status = '"+pstatus+"',e.updatedDate = '"+date1+"' where e.serviceRenderedId='"+serviceRenderedId+"'");
				   }else{
					   queryobj 					=	session.createQuery("update EpisodeServiceRenderedTbl e set e.status = '"+pstatus+"' where e.serviceRenderedId='"+serviceRenderedId+"'");
					   
				   }
				
				int i 							=	queryobj.executeUpdate();
				session.getTransaction().commit();
				if(i>0) {
					flag 						=	true;
				}
			}catch(Exception e){
				session.getTransaction().rollback();
				util.printStackTraceMessage(e);
				log.error(e);
			}
			finally {
				if(session.isOpen()){
					session.clear();session.close();
					}
			}
			return flag;
		}	
		
		public ArrayList getServiceListByDeptWithEditor(String patientID,String episodeID,String orderId,String barcodeId,String SerRenId,String deptID) {
			ArrayList<LabResultMcTbl>	list		=	null;
			Session session  			=	HibernateUtil.getSessionFactory().openSession();
			try{
				session.beginTransaction();
				if(!patientID.equals("") && !episodeID.equals("") && !orderId.equals("") && !SerRenId.equals("") ){
					StringBuffer queryBuf  		= 	new StringBuffer("from LabResultMcTbl e where  e.patientDetailsTbl.patientId='"+patientID+"' and e.episodeDetailsTbl.episodeId='"+episodeID+"' and e.episodeServiceRenderedTbl.serviceRenderedId='"+SerRenId+"' and e.orderId='"+orderId+"' and e.masterTestTbl.msMatServiceHeaderSpTbl.masterDepartmentTbl.deptId="+deptID+" order by e.rank,e.msMatServiceHeaderSpTblByMaterialPanelSpId.materialServiceSpId,e.msMatServiceHeaderSpTblByMatTestGroupSpId.materialServiceSpId,e.masterTestTbl.testId asc ");
					list = (ArrayList<LabResultMcTbl>)session.createQuery(queryBuf.toString()).list();
				}
				session.getTransaction().commit();
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
			}finally {
				if(session.isOpen()){
					session.close();
				}
			}
			return list;
		}
		public ArrayList searchPrintResult22(String patientID,Date fdate,Date tdate,String deptId,String serviceId,String orderId) {
			ArrayList	list			=	null;
	 		boolean firstClause			=	true;
			PatientDetailsTbl pat				=	null;
			EpisodeDetailsTbl episode 			=	null;
			EpisodeServiceRenderedTbl serRen	=	null;
			MsMatServiceHeaderSpTbl	msBean		=	null;
			LabResultMcTbl lab					=	null;
			ArrayList<LabResultMcTbl>	resultLisst		=	new ArrayList<LabResultMcTbl>();
			StringBuffer queryBuf 	=	null;
			Object[] obj 			=	null;
			Object[] object 		=	null;
			
			SimpleDateFormat sdf		=	new SimpleDateFormat(util.getDateFormat());
			Session session  			=	HibernateUtil.getSessionFactory().openSession();	
			try{
				session.beginTransaction();
				
			    queryBuf  		= 	new StringBuffer("select sum(l.isAcknowledged),count(l.episodeServiceRenderedTbl.serviceRenderedId),l.episodeServiceRenderedTbl.serviceRenderedId,l.episodeServiceRenderedTbl.serviceAlias,l.patientDetailsTbl.patientId,l.episodeDetailsTbl.episodeId,l.orderID,l.patientDetailsTbl.firstName,l.episodeServiceRenderedTbl.generatedTime,l.patientDetailsTbl.lastName,l.patientDetailsTbl.middleName,l.episodeServiceRenderedTbl.masterDepartmentTbl.deptId,l.episodeServiceRenderedTbl.msMatServiceHeaderSpTbl.mtposMara,l.episodeServiceRenderedTbl.sampCollect,l.episodeServiceRenderedTbl.deleteFlag,l.episodeServiceRenderedTbl.msMatServiceHeaderSpTbl.materialServiceSpId,l.isRejected,l.episodeServiceRenderedTbl.pkgflag,l.episodeServiceRenderedTbl.cancelledRemarks from LabSampleMcTbl l ");
				if(fdate!=null && tdate!=null) {
					queryBuf.append(firstClause ? " where " : " and ");
					queryBuf.append(" "+util.getDateFunction()+"(l.dateOfCollection) between '"+sdf.format(fdate)+"' and '"+sdf.format(tdate)+"'");
					firstClause 		= 	false;
				}
				if(patientID!=null && !patientID.equals("")) {
					queryBuf.append(firstClause ? " where " : " and ");
					queryBuf.append(" l.patientDetailsTbl.patientId='"+patientID+"' ");
					firstClause 		= 	false;
				}
				if(deptId!=null && !deptId.equals("")) {
					queryBuf.append(firstClause ? " where " : " and ");
					queryBuf.append("  l.episodeServiceRenderedTbl.masterDepartmentTbl.deptId='"+Integer.parseInt(deptId)+"' ");
					firstClause 		= 	false;
				}
				if(serviceId!=null && !serviceId.equals("")) {
					queryBuf.append(firstClause ? " where " : " and ");
					queryBuf.append(" l.episodeServiceRenderedTbl.msMatServiceHeaderSpTbl.materialServiceSpId='"+serviceId+"' ");
					firstClause 		= 	false;
				}
				if(orderId!=null && !orderId.equals("")) {
					queryBuf.append(firstClause ? " where " : " and ");
					queryBuf.append(" l.episodeServiceRenderedTbl.orderId='"+orderId+"' ");
					firstClause 		= 	false;
				}
				queryBuf.append("  group by l.episodeServiceRenderedTbl.serviceRenderedId,l.episodeServiceRenderedTbl.masterDepartmentTbl.deptId,l.episodeServiceRenderedTbl.msMatServiceHeaderSpTbl.mtposMara,l.episodeServiceRenderedTbl.generatedTime , l.episodeServiceRenderedTbl.serviceAlias,l.patientDetailsTbl.patientId,l.patientDetailsTbl.firstName,l.patientDetailsTbl.lastName,l.patientDetailsTbl.middleName ,l.episodeDetailsTbl.episodeId,l.orderID,l.episodeServiceRenderedTbl.sampCollect,l.episodeServiceRenderedTbl.deleteFlag,l.episodeServiceRenderedTbl.msMatServiceHeaderSpTbl.materialServiceSpId,l.isRejected,l.episodeServiceRenderedTbl.pkgflag,l.episodeServiceRenderedTbl.cancelledRemarks order by l.patientDetailsTbl.patientId ,l.episodeServiceRenderedTbl.generatedTime desc");
				list = (ArrayList)session.createQuery(queryBuf.toString()).list();
				session.getTransaction().commit();
				if(list!=null && list.size()>0){
					Iterator it = list.iterator();
					session.beginTransaction();
					while (it.hasNext()) {
						lab		=	new LabResultMcTbl();
						pat		=	new PatientDetailsTbl();
						episode	=	new EpisodeDetailsTbl();
						serRen	=	new EpisodeServiceRenderedTbl();
						msBean	=	new MsMatServiceHeaderSpTbl();
						object = (Object[]) it.next();
						
						try{
					
						    obj 	= 	(Object[])session.createQuery("select distinct(l.episodeServiceRenderedTbl.serviceRenderedId),l.printIssuedTo,l.printCount,l.secLevAuthCheck,l.userProfilesTblByUserSecondAuthBy.userId,l.resultId,l.authorization from LabResultMcTbl l where l.episodeServiceRenderedTbl.serviceRenderedId='"+object[2].toString()+"' and l.episodeServiceRenderedTbl.orderId='"+object[6].toString()+"'").setMaxResults(1).uniqueResult();
						    if(obj!=null){
						    if(obj[5].toString()!=null &&!obj[5].toString().equals("") ){
						    if(object[0]!=null && !object[0].equals("") ){
								if(Integer.parseInt(obj[6].toString())>0){
									if(obj[2]!=null && Integer.parseInt(obj[2].toString())>0){
										lab.setStatus("Issued");
									}else if(obj[3]!=null && Integer.parseInt(obj[3].toString())>0){
										if(obj[4]!=null && !obj[4].toString().equals("")){
											lab.setStatus("SecLevAuthorized");
										}else{
											lab.setStatus("SecAuthPending");
										}
									}else{
										lab.setStatus("Authorized");
									}
								}else {
									lab.setStatus("Result Entered");
								}
							}
						    }
						    }else{
					    		if((object[16].toString()!=null && object[16].toString().equals("true")) || (object[14].toString()!=null && Integer.parseInt(object[14].toString())==0)){
					    			if(object[17]!=null && object[17].toString()!=null && object[17].toString().equals("Y")){
					    				if(object[0] != null && object[0].toString()!=null && object[0].toString().equals("true")){
								    		lab.setStatus("Acknowledged");
								    	}else if(object[14] != null && object[14].toString()!=null && Integer.parseInt(object[14].toString())==0 && object[18]!=null && object[18].toString()!=null && !object[18].toString().equals("")){
								    		lab.setStatus("Cancelled");
								    	}else if(object[16] != null && object[16].toString()!=null && object[16].toString().equals("true")){
								    		lab.setStatus("Rejected");
								    	}else if(object[13] != null && object[13].toString()!=null && Integer.parseInt(object[13].toString())>0){
								    		lab.setStatus("Sample Collected");
								    	}
					    			}else{
					    				if(object[14] != null && object[14].toString()!=null && Integer.parseInt(object[14].toString())==0){
						    				lab.setStatus("Cancelled");
						    			}else{
						    				lab.setStatus("Rejected");
						    			}
					    			}
					    		}else{
							    	if(object[0] != null && object[0].toString()!=null && object[0].toString().equals("true")){
							    		lab.setStatus("Acknowledged");
							    	}else{
							    		if(object[13] != null && object[13].toString()!=null && Integer.parseInt(object[13].toString())>0){
							    		lab.setStatus("Sample Collected");
							    		}
							    	}
							    	
						    	}
						    }
						    if(obj!=null && obj[1]!=null && !obj[1].equals("") ){
								lab.setPrintIssuedTo(obj[1].toString());
							}
						}catch(Exception e){
							e.printStackTrace();
						}
						
						if(object[2]!=null && !object[2].equals("") ){
							serRen.setServiceRenderedId(Integer.parseInt(object[2].toString()));
							if(object[3]!=null && !object[3].equals("")){
								serRen.setServiceAlias(object[3].toString());
							}else{
								serRen.setServiceAlias("");
							}
						}
						if(object[8]!=null && !object[8].equals("") ){
							serRen.setGeneratedTime((Date)object[8]);
						}
						if(object[15]!=null && !object[15].equals("") ){
							msBean.setMaterialServiceSpId(object[15].toString());
							serRen.setMsMatServiceHeaderSpTbl(msBean);
						}
						lab.setEpisodeServiceRenderedTbl(serRen);
						if(object[4]!=null && !object[4].equals("") ){
							pat.setPatientId(object[4].toString());
	 						if(object[7]!=null && !object[7].equals("") ){
								pat.setFirstName(object[7].toString());
							}
							if(object[9]!=null && !object[9].equals("") ){
								pat.setLastName(object[9].toString());
							}
							if(object[10]!=null && !object[10].equals("") ){
								pat.setMiddleName(object[10].toString());
							}
						}
						lab.setPatientDetailsTbl(pat);
						if(object[5]!=null && !object[5].equals("") ){
							episode.setEpisodeId(object[5].toString());
						}
						lab.setEpisodeDetailsTbl(episode);
						if(object[6]!=null && !object[6].equals("") ){
							lab.setOrderId(object[6].toString());
						}
						
						if(object[11]!=null && !object[11].equals("") ){
							lab.setDeptIDprint(Integer.parseInt(object[11].toString()));
						}
						if(object[12]!=null && !object[12].equals("") ){
							lab.setMtposmara(object[12].toString());
						}
						
						resultLisst.add(lab);
					}
					session.getTransaction().commit();
				}
			}catch(Exception e){
				session.getTransaction().rollback();
				util.printStackTraceMessage(e);
				log.error(e);
			}
			finally {
				if(session.isOpen()){
					session.clear();session.close();
					}
				if(list!=null && list.size()>0){
					list = null;
				}
				pat				=	null;
				episode 		=	null;
				serRen			=	null;
				msBean			=	null;
				lab				=	null;
				queryBuf		=	null;
				obj				=	null;
				object 			= 	null;
			}
			return resultLisst;
		}
		public void updateIssuedTo(Integer servicRenId,String issuedTo){
			Session session 	= 	null;
		   
			session  					=	HibernateUtil.getSessionFactory().openSession();
			try{
				session.beginTransaction();
				String usql					=	"update LabResultMcTbl l set printIssuedTo='"+issuedTo+"' where l.episodeServiceRenderedTbl.serviceRenderedId='"+servicRenId+"'";
			session.createQuery(usql).executeUpdate(); 
			
				session.getTransaction().commit();
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
			}finally {
				if(session.isOpen()){
					session.clear();session.close();
				}
			}
		}
		public ArrayList getServiceListByDeptForFrozenReports(String patientID,String episodeID,String orderId,String barcodeId,String SerRenId,String deptID) {
			ArrayList<LabResultMcTbl>	list		=	null;
			
			Session session  			=	HibernateUtil.getSessionFactory().openSession();
			try{
				session.beginTransaction();
				if(!patientID.equals("") && !episodeID.equals("")){
					StringBuffer queryBuf  		= 	new StringBuffer("from LabResultMcTbl e where  e.patientDetailsTbl.patientId='"+patientID+"' and e.authorization=1 and e.episodeServiceRenderedTbl.serviceRenderedId in(select eps.serviceRenderedId from EpisodeServiceRenderedTbl eps where eps.msMatServiceHeaderSpTbl.materialServiceSpId in ('PA0052','PA0053','PA0581','PA0582')) and e.masterTestTbl.msMatServiceHeaderSpTbl.masterDepartmentTbl.deptId=1222 order by e.generatedTime desc ");
					list = (ArrayList<LabResultMcTbl>)session.createQuery(queryBuf.toString()).setMaxResults(1).list();
				}
				session.getTransaction().commit();
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
			}finally {
				if(session.isOpen()){
					session.clear();session.close();
				}
			}
			return list;
		}
		public LabCommentsTbl comments(String materialTestId,String grpId) {
			Session session 				= 	null;
			LabCommentsTbl bean1=null;
			try {
				session 					= 	HibernateUtil.getSessionFactory().openSession();
				session.beginTransaction();	
					bean1						=	(LabCommentsTbl)session.createQuery("from LabCommentsTbl m where m.materialId='"+grpId+"' ").setMaxResults(1).uniqueResult();
				if(bean1==null){
					bean1						=	(LabCommentsTbl)session.createQuery("from LabCommentsTbl m where m.materialId='"+materialTestId+"' ").setMaxResults(1).uniqueResult();
				}
				
				session.getTransaction().commit();  
			}catch(Exception e){
				session.getTransaction().rollback();
				log.error(e);
			}finally{
		    	 if(session.isOpen()){
		    		 session.clear();session.close();
		    	 }
		     }
			return bean1;
		}
}