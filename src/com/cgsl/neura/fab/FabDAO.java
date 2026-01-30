package com.cgsl.neura.fab;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.SQLQuery;
import org.hibernate.Session;

import com.cgsl.neura.bean.FABIssueToLocationTbl;
import com.cgsl.neura.bean.FABLocationTbl;
import com.cgsl.neura.bean.FABRefillingTbl;
import com.cgsl.neura.bean.FabIssueReportVO;
import com.cgsl.neura.bean.FabStockReport;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

public class FabDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(FabDAO.class);
	Utility util						=	Utility.getInstance();
	SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());

	public boolean  checkAvailableFabLoc(String fabLocation) {
		log.info("-----: checkAvailableLocation Method :-----");
		ArrayList list1 	 = 	new ArrayList();
		boolean flag1    =   false;
		boolean flag     =   false;
		Utility	util							=	new Utility();
		Session session  =   null;
		String loc=fabLocation.toUpperCase();
		try {
			session = HibernateUtil.getSessionFactory().openSession();		
			session.beginTransaction();
			
			StringBuffer qry1		=   new StringBuffer();
            qry1.append(" select fabLocation from FABLocationTbl e where e.fabLocation ='"+loc+"' ");		
			Query objqry1		    = 	session.createQuery(qry1.toString());
			list1 				    =	(ArrayList) objqry1.list();
			if(list1!=null && list1.size()>0){
				flag1   	=  false; 
			}else{
				flag1	=  true; 
			}
			
			session.getTransaction().commit();
		}catch(Exception e){
			    flag   	= 	flag1; 
			    util.printStackTraceMessage(e);
			    log.error(e);
				session.getTransaction().rollback();
				session.getTransaction().commit();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}		
		return flag1;
	}	
	
	public boolean  checkAvailableFab(String fabNo, String fabLocation) {
		log.info("-----: checkAvailableLocation Method :-----");
		ArrayList list 	 = 	new ArrayList();
		ArrayList list1 	 = 	new ArrayList();
		boolean flag     =   false;
		boolean flag1    =   false;
		Utility	util							=	new Utility();
		Session session  =   null;
		boolean checkFlag=false;
		String loc=fabLocation.toUpperCase();
		try {
			session = HibernateUtil.getSessionFactory().openSession();		
			session.beginTransaction();
			StringBuffer qry		=   new StringBuffer();
            qry.append(" select fabNo from FABLocationTbl e where e.fabNo='"+fabNo+"' ");		
			Query objqry 		    = 	session.createQuery(qry.toString());
			list 				    =	(ArrayList) objqry.list();
			if(list!=null && list.size()>0){
				flag   	=  false; 
			}else{
				flag	=  true; 
			}
			StringBuffer qry1		=   new StringBuffer();
            qry1.append(" select fabLocation from FABLocationTbl e where e.fabLocation='"+loc+"' ");		
			Query objqry1		    = 	session.createQuery(qry1.toString());
			list1 				    =	(ArrayList) objqry1.list();
			if(list1!=null && list1.size()>0){
				flag1   	=  false; 
			}else{
				flag1	=  true; 
			}
			if(flag && flag1){
			    checkFlag=true;
			}
			session.getTransaction().commit();
		}catch(Exception e){
			    flag   	= 	checkFlag; 
			    util.printStackTraceMessage(e);
			    log.error(e);
				session.getTransaction().rollback();
				session.getTransaction().commit();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}		
		return checkFlag;
	}	
	public EntityWithPageCount search(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,Integer locId) {
		log.info("-----: search FAB Method :-----");
		List<FABLocationTbl> screeningList = 	null;
		int size	=	0;
		 sortDirection=sortDirection.equals("asc") ? "desc" : "asc";
		Session session = null;
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			StringBuffer queryBuf    =  null;
			StringBuffer queryBuf1   = null;
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			if(locId==1001 || locId == 1006){
			 queryBuf  		= 	new StringBuffer("from FABLocationTbl e where (e.masterLocationTbl.locationId='"+locId+"'or e.masterLocationTbl.locationId is null) ");
			}else if(locId==1005 || locId==1004){
				 queryBuf  		= 	new StringBuffer("from FABLocationTbl e where (e.masterLocationTbl.locationId in ('1004','1005')  or e.masterLocationTbl.locationId is null) ");
			}
			if(searchString!=null && !searchString.equals("")){
				
				queryBuf.append(" and (UPPER(e.fabNo) like '%"+searchString+"%' or UPPER(e.masterLocationTbl.locationDesc) like '%"+searchString+"%' or UPPER(e.fabLocation) like '%"+searchString+"%') )");
				firstClause 		= 	false;
			}
			queryBuf.append(" order by e.generatedDate "+sortDirection+" ");
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.generatedDate "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.fabLocation "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.generatedBy "+sortDirection+"");
					break;
				case 4:
					
					queryBuf.append(" order by e.fabNo "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.updatedDate "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by e.updatedBy "+sortDirection+"");
				
			}
			if(locId==1001 || locId == 1006){
			 queryBuf1  		= 	new StringBuffer(" select count(e.fabNo) from FABLocationTbl e where (e.masterLocationTbl.locationId='"+locId+"'or e.masterLocationTbl.locationId is null) ");
			}else if(locId==1005 || locId==1004){
				 queryBuf1  		= 	new StringBuffer(" select count(e.fabNo) from FABLocationTbl e where (e.masterLocationTbl.locationId in ('1004','1005') or e.masterLocationTbl.locationId is null) ");

			}
			
			 if(searchString!=null && !searchString.equals("")){
			
				queryBuf1.append(" and  (UPPER(e.fabNo) like '%"+searchString+"%' or UPPER(e.masterLocationTbl.locationDesc) like '%"+searchString+"%' or UPPER(e.fabLocation) like '%"+searchString+"%')");
				firstClause1 		= 	false;
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<FABLocationTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList,size);
	}
	public EntityWithPageCount searchFABRefilling(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,Integer locId) {
		log.info("-----: searchFABRefilling  Method :-----");
		List<FABRefillingTbl> screeningList = 	null;
		List<FABRefillingTbl>	screeningListSize  = 	null;
		int size	=	0;
		Session session = null;
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select distinct(e.fabNo.fabNo), e.fabLocation,e.genBy,e.genDate,e.updateBy,e.updatedDate from FABRefillingTbl e where e.approveFlag='0' and (e.masterLocationTbl.locationId='"+locId+"' or e.masterLocationTbl.locationId is null) ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and e.genDate >= '"+sdf.format(fromDate)+"' and e.genDate < '"+sdf.format(tDate)+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" ((UPPER(e.fabNo.fabNo) like '%"+searchString+"%') or (UPPER(e.fabLocation) like '%"+searchString+"%') )");
				firstClause 		= 	false;
			}
			
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.fabNo.fabNo "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.fabLocation "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.generatedBy "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.generatedDate "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.updatedDate "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by e.updatedBy "+sortDirection+"");
				
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.fabNo.fabNo) from FABRefillingTbl e where e.approveFlag='0' and (e.masterLocationTbl.locationId='"+locId+"' or e.masterLocationTbl.locationId is null)");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(" and e.genDate >= '"+sdf.format(fromDate)+"' and e.genDate < '"+sdf.format(tDate)+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" ((UPPER(e.fabNo.fabNo) like '%"+searchString+"%') or (UPPER(e.fabLocation) like '%"+searchString+"%'))");
				firstClause1 		= 	false;
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<FABRefillingTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList,screeningListSize.size());
	}
	public ArrayList<FABLocationTbl> displayFAB(String fabNo)	{
		log.info("-----: displayFAB Method :-----");
		Session session = null;
		ArrayList<FABLocationTbl> list 	= 	new ArrayList<FABLocationTbl>();
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			String qry 			= 	"from FABLocationTbl where fabNo='"+fabNo+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<FABLocationTbl>) objqry.list();
			session.getTransaction().commit();
		} catch (Exception e) {	
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;	
	}
	
	public ArrayList<FABRefillingTbl> displayFABRefilling(String fabNo)	{
		log.info("-----: displayFAB Method :-----");
		Session session = null;
		ArrayList<FABRefillingTbl> list 	= 	new ArrayList<FABRefillingTbl>();
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			String qry 			= 	"from FABRefillingTbl where fabNo.fabNo='"+fabNo+"' and approveFlag='0' ";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<FABRefillingTbl>) objqry.list();
			session.getTransaction().commit();
		} catch (Exception e) {	
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;	
	}
	public boolean updateFabLocation(String fabNo,String fabLocation){  	
		log.info("-------updateFabLocation---------");
		//Session session 	= 	null;
		String loc=fabLocation.toUpperCase();
		Session		session  		=	HibernateUtil.getSessionFactory().openSession();
		boolean  flag              = 	false;    
		try{
			session.beginTransaction();
		   session.createQuery("update FABLocationTbl b set b.fabLocation='"+loc+"' where b.fabNo='"+fabNo+"' ").executeUpdate(); 
		   session.getTransaction().commit();
		   flag=true;
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		
		return flag;
	}
	/*public String fetchItemCode(String fabNo) {
		log.info("-----: fetch Method :-----");
		ArrayList list              			 =   null;
		String comNo=null;
		//Long comNo1=0l;
		try{
			Session session  	=	HibernateUtil.getSessionFactory().openSession();
			 session.beginTransaction();
			 comNo =	 (String) session.createQuery("select b.fabLocation from FABLocationTbl b where b.fabNo='"+fabNo+"' ").uniqueResult();
			 if(comNo==null){
				 comNo=101;
			 }else{
				 comNo=comNo+1;
			 }
			 session.close();} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		return comNo;
	}*/
	public ArrayList<FabIssueReportVO> fabReport(Date fromDate,Date toDate){
		log.info("------------------fabReport method in dao----------------");
		List<FABIssueToLocationTbl> list	=	 null;
		ArrayList<FabIssueReportVO> 	finalList	= new 	ArrayList<FabIssueReportVO>();	
		Session session = null;
		session 	= 	HibernateUtil.getSessionFactory().openSession();
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		SimpleDateFormat sdft				=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");

		try{	
			session.beginTransaction();
			long serverTime 					=	System.currentTimeMillis(); // Get current server time.
			StringBuffer queryBuf	=	new StringBuffer(" from FABIssueToLocationTbl p ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				
				queryBuf.append(" where p.issuedDate >= '"+sdf.format(fromDate)+"' and p.issuedDate< '"+sdf.format(tDate)+"'");
			}
				
				list		=	(ArrayList<FABIssueToLocationTbl>)session.createQuery(queryBuf.toString()).list();
				for(FABIssueToLocationTbl f:list){
					FabIssueReportVO vo	=	new FabIssueReportVO();
					if(f.getFabNo()!=null && f.getFabNo().getFabNo()!=null){
						vo.setFabNo(f.getFabNo().getFabNo());
					}else {
						vo.setFabNo("");
					}
					if(f.getFabLocation()!=null){
						vo.setFabLocation(f.getFabLocation());
					}else {
						vo.setFabLocation("");
					}
					if(f.getIssuedBy()!=null){
						vo.setIssuedBy(f.getIssuedBy());
					}else {
						vo.setIssuedBy("");
					}
					if(f.getIssuedDate()!=null){
						vo.setIssuedDateTime(sdft.format(f.getIssuedDate()));
					}
					if(f.getReceivedBy()!=null){
						vo.setReceivedBy(f.getReceivedBy());
					}else{
						vo.setReceivedBy("");
					}
					if(f.getReceivedDate()!=null){
						vo.setReceivedDateTime(sdft.format(f.getReceivedDate()));
					}
					if( f.getFabNo() !=null && f.getFabNo().getMasterLocationTbl()!=null && f.getFabNo().getMasterLocationTbl().getLocationId()!=null ){
						vo.setLocation(f.getFabNo().getMasterLocationTbl().getLocationDesc());
					}else {
						vo.setLocation("");
					}
					finalList.add(vo);
				}
				log.info("===========================list size"+list.size());
				session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return finalList;
	}
	public ArrayList<FabStockReport> fabReport1(Date fromDate,Date toDate){
		log.info("------------------fabReport method in dao----------------");
		List<FABRefillingTbl> list	=	 null;
		ArrayList<FabStockReport> 	finalList	= new 	ArrayList<FabStockReport>();	
		Session session = null;
		session 	= 	HibernateUtil.getSessionFactory().openSession();
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		SimpleDateFormat sdft				=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");

		try{	
			session.beginTransaction();
			long serverTime 					=	System.currentTimeMillis(); // Get current server time.
			StringBuffer queryBuf	=	new StringBuffer(" from FABRefillingTbl p ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				
				queryBuf.append(" where p.genDate >= '"+sdf.format(fromDate)+"' and p.genDate< '"+sdf.format(tDate)+"'");
			}
				
				list		=	(ArrayList<FABRefillingTbl>)session.createQuery(queryBuf.toString()).list();
				for(FABRefillingTbl f:list){
					FabStockReport fsr	=	new FabStockReport();
					if(f.getFabNo()!=null && f.getFabNo().getFabNo()!=null){
						fsr.setFabNo(f.getFabNo().getFabNo());
					}else {
						fsr.setFabNo("");
					}
					if(f.getFabLocation()!=null){
						fsr.setFabLocation(f.getFabLocation());
					}else {
						fsr.setFabLocation("");
					}
					if(f.getRequiredQty()!=null){
						fsr.setQuantity(f.getRequiredQty());
					}else {
						fsr.setQuantity(null);
					}
					if(f.getMaterialId()!=null && f.getMaterialId().getMaterialServiceSpId()!=null){
						fsr.setMaterialId(f.getMaterialId().getMaterialServiceSpId());
					}else{
						fsr.setMaterialId("");
					}
					if(f.getMaterialDesc()!=null){
						fsr.setMaterialDesc(f.getMaterialDesc());
					}else{
						fsr.setMaterialDesc("");
					}
					if(f.getGenBy()!=null){
						fsr.setGeneratedBy(f.getGenBy());
					}else{
						fsr.setGeneratedBy("");
					}
					if(f.getGenDate()!=null){
						fsr.setGeneratedDate(sdft.format(f.getGenDate()));
					}
					if( f.getFabNo() !=null && f.getFabNo().getMasterLocationTbl()!=null && f.getFabNo().getMasterLocationTbl().getLocationId()!=null ){
						fsr.setLocation(f.getFabNo().getMasterLocationTbl().getLocationDesc());
					}else {
						fsr.setLocation("");
					}
					finalList.add(fsr);
				}
				log.info("===========================list size"+list.size());
				session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return finalList;
	}

	@SuppressWarnings("unchecked")
	public ArrayList<Object[]> fabReport2(Date fromDate, Date toDate) {
		log.info("--------: getmonthlyCeoDashBoardValues method Started :-------");
		ArrayList<Object[]> list     	= 	new ArrayList<Object[]>();	
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
			Date date				=	new Date(System.currentTimeMillis());
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
			}
			//SQLQuery query			=	session.createSQLQuery("select f.fab_no,f.fab_location,f.updated_date,f.updated_by from fab_location_tbl f left join fab_refilling_tbl g on f.fab_no = g.fab_no where g.fab_no is null and f.updated_date between '"+S1+"' and '"+S2+"' ");
			//SQLQuery query			=	session.createSQLQuery("select fab_no,fab_location,updated_date,updated_by from fab_refilling_tbl where trunc(UPDATED_DATE) between '"+S1+"' and '"+S2+"' and approve_flag='1' and fab_no not in (select fab_no from fab_issue_location_tbl where trunc(issued_date) between '"+S1+"' and '"+S2+"')");
			SQLQuery query			=	session.createSQLQuery("select fab_no,fab_location,GENERATED_BY,GENERATED_DATE,LOCATION_ID from fab_location_tbl where fab_no is not null  and fab_no not in(select fab_no from fab_issue_location_tbl where trunc(issued_date) between '"+S1+"' and '"+S2+"')");
			list                    =   (ArrayList<Object[]>)query.list();
			session.getTransaction().commit();
		}catch (Exception e) { 
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return list;
	}
	
}
