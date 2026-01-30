package com.cgsl.neura.clinical;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import org.apache.log4j.Logger;
import org.hibernate.Session;

import com.cgsl.neura.bean.NuclearMedPatAckTbl;
import com.cgsl.neura.bean.NuclearMedPatientResultTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","rawtypes"})

public class NuclearMdResultDAO {
	org.apache.log4j.Logger log					=	Logger.getLogger(NuclearMdResultDAO.class);	
	Utility util 								=	Utility.getInstance();
	
	
	public ArrayList  searchNuclearMdResultPending(String patientID,Date fdate,Date tdate,String deptId,String testName,String status) {
		
		ArrayList<NuclearMedPatAckTbl>	sampleList=null;		
		ArrayList<NuclearMedPatientResultTbl>	list		=	new ArrayList<NuclearMedPatientResultTbl>();
		Session session  		=	HibernateUtil.getSessionFactory().openSession();
		SimpleDateFormat sdf1					=   new SimpleDateFormat("yyyy-MM-dd");
		try{
			session.beginTransaction();
		    StringBuffer queryBuf  		= 	new StringBuffer("from NuclearMedPatAckTbl nm where nm.episodeServiceRenderedTbl.deleteFlag='1'" );	
		    if(fdate!=null && tdate!=null) {
				queryBuf.append(" and  "+util.getDateFunction()+"(nm.generatedDate) between '"+sdf1.format(fdate)+"' and '"+sdf1.format(tdate)+"' ");
			}
			if(patientID!=null && !patientID.equals("")) {
				queryBuf.append(" and  nm.patientDetailsTbl.patientId='"+patientID+"' ");
			}
			if(testName!=null && !testName.equals("")) {
				queryBuf.append("and nm.msMatServiceHeaderSpTbl.materialServiceSpId='"+testName+"'");
			}
			queryBuf.append(" and nm.patAckId not in(select nd.nuclearMedPatAckTbl.patAckId from NuclearMedPatientResultTbl nd ) ");
			
			sampleList = (ArrayList<NuclearMedPatAckTbl >)session.createQuery(queryBuf.toString()).list();
			
			
			for(NuclearMedPatAckTbl npaTbl:sampleList){
				NuclearMedPatientResultTbl nprTbl=new NuclearMedPatientResultTbl();
				nprTbl.setStatus("Acknowledge");
				nprTbl.setResult("Enter Result");
				nprTbl.setUniqueID(npaTbl.getPatAckId());
				nprTbl.setPatientDetailsTbl(npaTbl.getPatientDetailsTbl());
				nprTbl.setEpisodeDetailsTbl(npaTbl.getEpisodeDetailsTbl());
				nprTbl.setNuclearMedPatAckTbl(npaTbl);
				list.add(nprTbl);			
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
	public ArrayList  searchNecularMdResult(String patientID,Date fdate,Date tdate,String deptId,String testName,String status) {
		
		ArrayList<NuclearMedPatientResultTbl>	sampleList=null;		
		ArrayList<NuclearMedPatientResultTbl>	list		=	new ArrayList<NuclearMedPatientResultTbl>();
		Session session  		=	HibernateUtil.getSessionFactory().openSession();
		SimpleDateFormat sdf1					=   new SimpleDateFormat("yyyy-MM-dd");
		try{
			session.beginTransaction();
		    StringBuffer queryBuf  		= 	new StringBuffer("from NuclearMedPatientResultTbl  nm where nm.nuclearMedPatAckTbl.episodeServiceRenderedTbl.deleteFlag='1'" );	
		    if(fdate!=null && tdate!=null) {
				queryBuf.append(" and  "+util.getDateFunction()+"(nm.generatedDate) between '"+sdf1.format(fdate)+"' and '"+sdf1.format(tdate)+"' ");
			}
			if(patientID!=null && !patientID.equals("")) {
				queryBuf.append(" and  nm.patientDetailsTbl.patientId='"+patientID+"' ");
			}
			if(testName!=null && !testName.equals("")) {
				queryBuf.append("and nm.nuclearMedPatAckTbl.msMatServiceHeaderSpTbl.materialServiceSpId='"+testName+"'");
			}
			
			sampleList = (ArrayList<NuclearMedPatientResultTbl >)session.createQuery(queryBuf.toString()).list();
			
			for(NuclearMedPatientResultTbl nprTbl:sampleList){
				ArrayList authList=new ArrayList();
				nprTbl.setUniqueID(nprTbl.getPatientResultId());
				if(nprTbl.getNuclearMedPatAckTbl()!=null&& nprTbl.getNuclearMedPatAckTbl().getMsMatServiceHeaderSpTbl()!=null){
					nprTbl.setTestType(nprTbl.getNuclearMedPatAckTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc());
				}else{
					nprTbl.setTestType("");
				}
					
				if(nprTbl.getNuclearMedPatAckTbl()!=null&& nprTbl.getNuclearMedPatAckTbl().getMsMatServiceHeaderSpTbl()!=null){
				nprTbl.setTestName(nprTbl.getNuclearMedPatAckTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc());
				}else{
					nprTbl.setTestName("");
				}
					
				authList=(ArrayList)session.createQuery("from NuclearMedPatResultAuthTbl n where n.nuclearMedPatientResultTbl.patientResultId='"+nprTbl.getPatientResultId()+"'").list();
				if(authList!=null && authList.size()>0){
					nprTbl.setStatus("Result Entered");
					nprTbl.setResult("Display Result");
				}else{
					nprTbl.setStatus("Result Entered");
					nprTbl.setResult("Edit Entered Result");
				}
				list.add(nprTbl);			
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
