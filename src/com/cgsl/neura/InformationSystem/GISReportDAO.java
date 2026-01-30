package com.cgsl.neura.InformationSystem;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Session;

import com.cgsl.neura.bean.GISReportVO;
import com.cgsl.neura.login.HibernateUtil;

@SuppressWarnings({"unchecked","rawtypes"})
public class GISReportDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(GISReportDAO.class);
	public ArrayList getGISValuesForDiseases(){
		ArrayList list			=	new ArrayList();
		try{
			Session session		= 	HibernateUtil.getSessionFactory().getCurrentSession();
			session.beginTransaction();
			List gisList 		= 	(ArrayList)session.createQuery("select count(p.patientDetailsTbl.patientId),p.description,p.patientDetailsTbl.masterStateTbl.stateDesc from PatientDiagnosisTbl p where p.diagnosisType='Final' and p.masterIcdCodesTbl.icdCodeId in(1000000004,1000000062,1000000364)  group by p.masterIcdCodesTbl.icdCodeId,p.patientDetailsTbl.masterStateTbl.stateId order by p.description").list();
			Iterator it			=	gisList.iterator();
			while (it.hasNext()){
				Object[] obj	=	(Object[])it.next();
				GISReportVO vo	=	new GISReportVO();
				vo.setCount(Integer.parseInt(obj[0].toString()));
				String[] disease=	obj[1].toString().split(" ");
				vo.setDisease(disease[0]);
				vo.setState(obj[2].toString());
				list.add(vo);
			}
			session.getTransaction().commit();
		}catch(Exception e){
			e.printStackTrace();
			log.error(e);
		}
		return list;
	}
	//New changes to drill down....
	public ArrayList getCityCountForDiseases(String state, String disease)
	{
		ArrayList list=new ArrayList();
		try{
			Session session		= 	HibernateUtil.getSessionFactory().getCurrentSession();
			session.beginTransaction();
			
			List cityList 		= 	(ArrayList)session.createQuery("select p.patientDetailsTbl.corrCity, count(p.patientDetailsTbl.patientId) from PatientDiagnosisTbl p where p.diagnosisType='Final' and p.patientDetailsTbl.corrCity in('hyderabad','vishakapatnam','nellore') and p.patientDetailsTbl.masterStateTbl.stateDesc='"+state+"' and p.description like '%"+disease+"%' group by p.patientDetailsTbl.corrCity").list();
			Iterator it			=	cityList.iterator();
			while (it.hasNext()){
				Object[] obj	=	(Object[])it.next();
				GISReportVO ivo	=	new GISReportVO();
				ivo.setCount(Integer.parseInt(obj[1].toString()));
				ivo.setDisease(disease);
				ivo.setState(obj[0].toString());//saving city
				list.add(ivo);
				
			}
			session.getTransaction().commit();
		}catch(Exception e){
			e.printStackTrace();
			log.error(e);
		}
		
		return list;
	}
}