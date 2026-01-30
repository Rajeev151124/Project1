package com.cgsl.neura.clinical;


import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import org.apache.log4j.Logger;
import org.hibernate.Session;

import com.cgsl.neura.bean.BookBedTbl;
import com.cgsl.neura.bean.LaborCheckListTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","unlikely-arg-type","rawtypes"})

public class LaborCheckListDAO {
	Utility util				=	Utility.getInstance();
	org.apache.log4j.Logger log = 	Logger.getLogger(LaborCheckListDAO.class);
	
	public LaborCheckListTbl getPatientDetails(String patid,String epiId) {
		
		BookBedTbl 		   bed 	=	new BookBedTbl();
		LaborCheckListTbl  bean	=	null;
		Session session1 = HibernateUtil.getSessionFactory().openSession();
		try{			
			session1.beginTransaction();
			Date todayDate=new Date();
			SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd");
			bed = (BookBedTbl)session1.createQuery("from BookBedTbl b where b.patientDetailsTbl.patientId='"+patid+"' and b.episodeDetailsTbl.episodeId='"+epiId+"' and b.patientDetailsTbl.masterGenderTbl.genderDesc='Female'  and b.dateFrom<='"+sdf.format(todayDate)+"' and b.dateTo>='"+sdf.format(todayDate)+"'  and b.episodeDetailsTbl.status='open'").uniqueResult();//  util.getlaborChecklist(patid,EpisodeId,sdf.format(todayDate));
			if(bed!=null){
				bean	= new LaborCheckListTbl();
				if(bed.getPatientDetailsTbl()!=null && bed.getPatientDetailsTbl().getPatientId()!=null){
					bean.setPatientDetailsTbl(bed.getPatientDetailsTbl());
				}
				if(bed.getEpisodeDetailsTbl()!=null && bed.getEpisodeDetailsTbl().getEpisodeId()!=null ){	
					bean.setEpisodeDetailsTbl(bed.getEpisodeDetailsTbl());
				}
				if(bed.getEpisodeDetailsTbl().getMasterDepartmentTbl()!=null && bed.getEpisodeDetailsTbl().getMasterDepartmentTbl().getDeptId()!=null){
					bean.setMasterDepartmentTbl((bed.getEpisodeDetailsTbl().getMasterDepartmentTbl()));
				}
				if(bed.getEmpDetailsTbl()!=null && bed.getEmpDetailsTbl().getEmployeeId()!=null){
					bean.setEmpDetailsTblByConsultantId(bed.getEmpDetailsTbl());
				}
				if(bed.getMasterBedTbl()!=null && bed.getMasterBedTbl().getBedId()!=null){
					bean.setMasterBedTbl(bed.getMasterBedTbl());
				}
			}
			session1.getTransaction().commit();
		}catch(Exception e){
			session1.getTransaction().rollback();
			log.error(e);
		}
		finally {
		         if(session1.isOpen()){
			session1.close();
		         }
		}
		return bean ;  
	}
	
	public boolean getFemaleStatus(String id){
		
		boolean flag = false;;
		try {
			flag=util.getFemaleStatus(id);
			
		} catch (Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		return flag;
	}
	
	public ArrayList<LaborCheckListTbl> search(Date fromDate,Date toDate){
		
		ArrayList<LaborCheckListTbl> list=new ArrayList<LaborCheckListTbl>();		
		SimpleDateFormat sdf		=	new SimpleDateFormat("yyyy-MM-dd");
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{						
			session.beginTransaction();
			String qry="from LaborCheckListTbl p   ";
			if(fromDate!=null && !fromDate.equals("")&& toDate!=null && !toDate.equals("")){
				qry= qry+" where p.generatedDate between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"'";
			}
			qry=qry+ " order by p.laborCheckListId desc"; 
			list=(ArrayList<LaborCheckListTbl>)session.createQuery(qry).list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
		         if(session.isOpen()){
			session.close();
		         }
		}
		return list;
	}
	
	public boolean laborCheckListAvailability(LaborCheckListTbl bean){
		
		boolean flag=false;		 
		ArrayList list						=	new ArrayList();
		Session session  						=	HibernateUtil.getSessionFactory().openSession();	
		try{					
			session.beginTransaction();
			if(bean.getLaborCheckListId() != null && bean.getLaborCheckListId() != "") {
				list				=	(ArrayList)session.createQuery("from LaborCheckListTbl a where laborCheckListId!='"+bean.getLaborCheckListId()+"'  and a.patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"' and a.episodeDetailsTbl.episodeId='"+bean.getEpisodeDetailsTbl().getEpisodeId()+"'").list();
			} else {
				list				=	(ArrayList)session.createQuery("from LaborCheckListTbl a where  a.patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"' and a.episodeDetailsTbl.episodeId='"+bean.getEpisodeDetailsTbl().getEpisodeId()+"' ").list();
			}			
			if(list.size()>0) {
				flag					=	true;
			}
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
		         if(session.isOpen()){
			session.close();
		         }
		}
		return flag;
	}
	
}
