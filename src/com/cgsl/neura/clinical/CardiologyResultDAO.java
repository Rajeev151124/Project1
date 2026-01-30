package com.cgsl.neura.clinical;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import org.apache.log4j.Logger;
import org.hibernate.Session;

import com.cgsl.neura.bean.CardiologyPatientAcknowledgementTbl;
import com.cgsl.neura.bean.CardiologyPatientResultTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"rawtypes","unchecked"})

public class CardiologyResultDAO {
	org.apache.log4j.Logger log					=	Logger.getLogger(CardiologyResultDAO.class);	
	Utility util 								=	Utility.getInstance();
	
	
	public ArrayList  searchCardilogyResultPending(String patientID,Date fdate,Date tdate,String deptId,String testName,String status) {
		
		ArrayList<CardiologyPatientAcknowledgementTbl>	sampleList=null;		
		ArrayList<CardiologyPatientResultTbl>	list		=	new ArrayList<CardiologyPatientResultTbl>();
		Session session  		=	HibernateUtil.getSessionFactory().openSession();
		SimpleDateFormat sdf1					=   new SimpleDateFormat("yyyy-MM-dd");
		try{
			session.beginTransaction();
		    StringBuffer queryBuf  		= 	new StringBuffer("from CardiologyPatientAcknowledgementTbl r where r.episodeServiceRenderedTbl.deleteFlag='1' and  r.isResultEntered!='1' and r.acknRejected!='1'" );	
		    if(fdate!=null && tdate!=null) {
				queryBuf.append(" and  "+util.getDateFunction()+"(r.generatedDate) between '"+sdf1.format(fdate)+"' and '"+sdf1.format(tdate)+"' ");
			}
			if(patientID!=null && !patientID.equals("")) {
				queryBuf.append(" and  r.patientDetailsTbl.patientId='"+patientID+"' ");
			}
			if(testName!=null && !testName.equals("")) {
				queryBuf.append("and r.msMatServiceHeaderSpTbl.materialServiceSpId='"+testName+"'");
			}
			queryBuf.append(" and r.patientAcknowledgementId not in(select rd.radiologyPatientAcknowledgementTbl.patientAcknowledgementId from CardiologyPatientResultTbl rd ) ");
			
			sampleList = (ArrayList<CardiologyPatientAcknowledgementTbl >)session.createQuery(queryBuf.toString()).list();
			
			
			for(CardiologyPatientAcknowledgementTbl rpaTbl:sampleList){
				CardiologyPatientResultTbl rprTbl=new CardiologyPatientResultTbl();
				rprTbl.setStatus("Acknowledge");
				rprTbl.setResult("Enter Result");
				rprTbl.setUniqueID(rpaTbl.getPatientAcknowledgementId());
				rprTbl.setPatientDetailsTbl(rpaTbl.getPatientDetailsTbl());
				rprTbl.setEpisodeDetailsTbl(rpaTbl.getEpisodeDetailsTbl());
				rprTbl.setRadiologyPatientAcknowledgementTbl(rpaTbl);
				list.add(rprTbl);			
			}
			
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return list;
	}
	public ArrayList  searchCardilogyResult(String patientID,Date fdate,Date tdate,String deptId,String testName,String status) {
		
		ArrayList<CardiologyPatientResultTbl>	sampleList=null;		
		ArrayList<CardiologyPatientResultTbl>	list		=	new ArrayList<CardiologyPatientResultTbl>();
		Session session  		=	HibernateUtil.getSessionFactory().openSession();
		SimpleDateFormat sdf1					=   new SimpleDateFormat("yyyy-MM-dd");
		try{
			session.beginTransaction();
		    StringBuffer queryBuf  		= 	new StringBuffer("from CardiologyPatientResultTbl  r where r.radiologyPatientAcknowledgementTbl.episodeServiceRenderedTbl.deleteFlag='1'" );	
		    if(fdate!=null && tdate!=null) {
				queryBuf.append(" and  "+util.getDateFunction()+"(r.generatedDate) between '"+sdf1.format(fdate)+"' and '"+sdf1.format(tdate)+"' ");
			}
			if(patientID!=null && !patientID.equals("")) {
				queryBuf.append(" and  r.patientDetailsTbl.patientId='"+patientID+"' ");
			}
			if(testName!=null && !testName.equals("")) {
				queryBuf.append("and r.radiologyPatientAcknowledgementTbl.msMatServiceHeaderSpTbl.materialServiceSpId='"+testName+"'");
			}
			
			sampleList = (ArrayList<CardiologyPatientResultTbl >)session.createQuery(queryBuf.toString()).list();
			
			for(CardiologyPatientResultTbl rprTbl:sampleList){
				ArrayList authList=new ArrayList();
				rprTbl.setUniqueID(rprTbl.getPatientResultId());
				if(rprTbl.getRadiologyPatientAcknowledgementTbl()!=null&& rprTbl.getRadiologyPatientAcknowledgementTbl().getMasterRadiologyTestTypeTbl()!=null){
					rprTbl.setTestType(rprTbl.getRadiologyPatientAcknowledgementTbl().getMasterRadiologyTestTypeTbl().getTestTypeDesc());
				}else{
					rprTbl.setTestType("");
				}
					
				if(rprTbl.getRadiologyPatientAcknowledgementTbl()!=null&&rprTbl.getRadiologyPatientAcknowledgementTbl().getMsMatServiceHeaderSpTbl()!=null){
				rprTbl.setTestName(rprTbl.getRadiologyPatientAcknowledgementTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc());
				}else{
					rprTbl.setTestName("");
				}
					
				authList=(ArrayList)session.createQuery("from CardiologyPatientResultAuthorizationTbl r where r.radiologyPatientResultTbl.patientResultId='"+rprTbl.getPatientResultId()+"' and r.isAuthorised = true ").list();
				if(authList!=null && authList.size()>0){
					rprTbl.setStatus("Result Entered");
					rprTbl.setResult("Display Result");
				}else{
					rprTbl.setStatus("Result Entered");
					rprTbl.setResult("Edit Entered Result");
				}
				list.add(rprTbl);			
			}
			
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		
		return list;
	}
	
}
