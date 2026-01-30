package com.cgsl.neura.hr;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

import org.apache.log4j.Logger;
import org.hibernate.Session;

import com.cgsl.neura.administration.RosterDAO;
import com.cgsl.neura.hrBean.HrEmpRoasterDetailTbl;
import com.cgsl.neura.hrBean.HrEmpRoasterHeaderTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","rawtypes"})
public class HrEmployeeRoasterDAO {
	org.apache.log4j.Logger log				=	Logger.getLogger(RosterDAO.class);	
	Utility	util							=	Utility.getInstance();
	
	public int checkingRosterNew1(HrEmpRoasterHeaderTbl roastervo,String day,String fDate,String tDate,HrEmpRoasterDetailTbl detail) {
		
		SimpleDateFormat sdfd	=	new SimpleDateFormat(util.getDateFormat());
		Session session     	= 	HibernateUtil.getSessionFactory().openSession();
		int val  				= 	0;
		try {	
			session.beginTransaction();
	     	String arrFrom[] 	= fDate.split("/");
			String arrTo[]   	= tDate.split("/");					
			
			Calendar from 		= Calendar.getInstance();
			Calendar to 		= Calendar.getInstance();
			from.set(Integer.parseInt(arrFrom[2]),Integer.parseInt(arrFrom[1])-1,Integer.parseInt(arrFrom[0]));
			to.set(Integer.parseInt(arrTo[2]),Integer.parseInt(arrTo[1])-1,Integer.parseInt(arrTo[0]));			
			to.add(Calendar.DATE, 1);
			
			Date dFrom	=	from.getTime();
			Date dTo	=	to.getTime();
			
			Long size  = (Long)session.createQuery("select count(rosterDetailId) from HrEmpRoasterDetailTbl b where b.hrEmpRoasterHeaderTbl.employeeProfDetailsTbl.employeeId ='"+roastervo.getEmployeeProfDetailsTbl().getEmployeeId()+"' and b.rosterDate >= '"+sdfd.format(dFrom)+"' and b.rosterDate < '"+sdfd.format(dTo)+"' and dayId='"+day+"' ").uniqueResult();
			
			if(size!=null && size.longValue()>0l) {
				val = 1;
			}
			session.getTransaction().commit();
		} catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return val;		
	}
	
	
	 /**
		 * @param fromDate
		 * @param toDate
		 * @return
		 */
		public ArrayList getDates(String fromDate,String toDate) {
			 
			 ArrayList list=new ArrayList();
			 String arrFrom[] =fromDate.split("/");
			 String arrTo[] = toDate.split("/");
			 Calendar from = Calendar.getInstance();
			 Calendar to = Calendar.getInstance();
			 from.set(Integer.parseInt(arrFrom[2]),Integer.parseInt(arrFrom[1])-1,Integer.parseInt(arrFrom[0]));
			 to.set(Integer.parseInt(arrTo[2]),Integer.parseInt(arrTo[1])-1,Integer.parseInt(arrTo[0]));			
			 long days = util.getDateDiffInDays(from.getTimeInMillis(),to.getTimeInMillis());
			 					
			 Date dt=from.getTime();
			 int ii = 0;					
			 for(int i=0; i<=days;i++){
				 HrEmpRoasterHeaderTbl vo=new HrEmpRoasterHeaderTbl();
				 String DATE_FORMAT = "dd-MM-yyyy";
				 java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat(DATE_FORMAT);
				 sdf.format(dt);
				 vo.setDate(dt);										
				 list.add(ii,vo);					
				 Calendar c = Calendar.getInstance();
				 c.setTime(dt);
				 c.add(Calendar.DATE,1);
				 dt = c.getTime();					
			 }
			 return list;		
		}
		
		public ArrayList getRosterDtsForSingleUpdate(String empId,String fromDate,String toDate,String datFormat) {
			ArrayList<HrEmpRoasterDetailTbl> list				=	  	   new ArrayList<HrEmpRoasterDetailTbl>();
			Session session 			=	  	HibernateUtil.getSessionFactory().openSession();
			try {
				session.beginTransaction();	
				StringBuffer queryBuf  	= 	new StringBuffer("from  HrEmpRoasterDetailTbl m where m.hrEmpRoasterHeaderTbl.employeeProfDetailsTbl.employeeId='"+empId+"' and (m.rosterDate) between '"+fromDate+"' and '"+toDate+"'  order by rosterDate");
				list 					=    (ArrayList)session.createQuery(queryBuf.toString()).setMaxResults(40).list();
				session.getTransaction().commit();
			    }catch(Exception e){
			    	log.error(e);
			    }finally{
			    	 if(session.isOpen()){session.close();}
			    }
			return list;		
		}
		public ArrayList<String> getRosterIdList(Date frmDte,Date toDte,String s1) {
			
			ArrayList<String> list			=	new ArrayList<String>();
			Session session 				= 	null;
			SimpleDateFormat sdf 			= 	new SimpleDateFormat(util.getDateFormat());
			try {
				session  					=	HibernateUtil.getSessionFactory().openSession();	
				session.beginTransaction();
				if(toDte!=null){
					Calendar cal			=	Calendar.getInstance();
					cal.setTime(toDte);
					cal.add(Calendar.DAY_OF_YEAR, 1);
					Date tDate	=	cal.getTime();
					String qry	=	"select hrEmpRoasterHeaderTbl.rosterId from HrEmpRoasterDetailTbl r where r.hrEmpRoasterHeaderTbl.employeeProfDetailsTbl.employeeId=UPPER('"+s1+"') and r.rosterDate >= '"+sdf.format(frmDte)+"' and r.rosterDate < '"+sdf.format(tDate)+"' ";
					list		=	(ArrayList<String>)session.createQuery(qry).list();
				}
				session.getTransaction().commit();		
			}catch(Exception e){
				session.getTransaction().rollback();
				log.error(e);
			}finally{
				if(session.isOpen()){
					session.close();
				}
			}
			return list;
		}
		public boolean updateRoster(String rosterId,HrEmpRoasterDetailTbl bean) {
			boolean headerFlag		=	false;
			Session session 		= 	HibernateUtil.getSessionFactory().openSession();
			SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat()+" hh:mm:ss");
			try {
				session.beginTransaction();	
				StringBuffer query	=	new StringBuffer("update HrEmpRoasterDetailTbl r set r.rosterFromTime='"+sdf.format(bean.getRosterFromTime())+"',r.rosterToTime='"+sdf.format(bean.getRosterToTime())+"',r.masterShiftTimingTbl.empShiftId='"+bean.getMasterShiftTimingTbl().getEmpShiftId()+"' ");
				if(bean.getBreakFromTime()!=null && bean.getBreakToTime()!=null){
					query.append(" ,r.breakFromTime='"+sdf.format(bean.getBreakFromTime())+"',r.breakToTime='"+sdf.format(bean.getBreakToTime())+"' ");
				}else{ 
					query.append(" ,r.breakFromTime="+null+",r.breakToTime="+null+" ");
				}
				query.append(" where r.hrEmpRoasterHeaderTbl.rosterId in ('"+rosterId+"') ");

				Integer itemCount	=	session.createQuery(query.toString()).executeUpdate();
				
				if(itemCount!=null && itemCount.intValue()>0){
					StringBuffer query1	=	new StringBuffer("update HrEmpRoasterHeaderTbl r set r.fromTime='"+sdf.format(bean.getRosterFromTime())+"',r.toTime='"+sdf.format(bean.getRosterToTime())+"',r.masterShiftTimingTbl.empShiftId='"+bean.getMasterShiftTimingTbl().getEmpShiftId()+"' where r.rosterId in ('"+rosterId+"') ");
					Integer headerCount	=	session.createQuery(query1.toString()).executeUpdate();
					
					if(headerCount!=null && headerCount.intValue()>0){
						headerFlag		=	true;
						session.getTransaction().commit();
					}else{
						session.getTransaction().rollback();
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
			return headerFlag;
		}

}
