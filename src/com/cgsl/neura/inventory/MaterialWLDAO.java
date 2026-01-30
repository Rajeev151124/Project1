package com.cgsl.neura.inventory;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.IndentIssueItemTbl;
import com.cgsl.neura.bean.StockReturnItemTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","unlikely-arg-type"})
public class MaterialWLDAO {
	org.apache.log4j.Logger log		=	Logger.getLogger(MaterialWLDAO.class);
	Utility 	util				=	Utility.getInstance();
	
	public EntityWithPageCount searchSubStoreIndent(Date fromDate,Date toDate,String fromStore,String toStore,Long indentID,String status,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat,Integer loginUserStoreCode) {
		SimpleDateFormat sdf						=	new SimpleDateFormat(datFormat);
		List<Object[]> screeningList		= 	null;
		Date   tDate = null;
		int listSize							=	0;
		boolean Clause = true;
		boolean countClause = true;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select p.masterStoreTblforfromstore.storeDesc,p.masterStoreTblfortostore.storeDesc,p.loginBy,p.approvedBy,p.indentHeaderId,p.generatedTime,p.status,p.rejectedReasons,(select min(e.generatedTime) from IndentIssueHeaderTbl e where e.indentHeaderTbl.indentHeaderId=p.indentHeaderId),p.remarks,p.subStoreStatus from IndentHeaderTbl p where p.status in ('Issued','Partial Issued','Rejected','DisApprove') and p.masterStoreTblforfromstore.storeId='"+loginUserStoreCode+"'");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and p.generatedDate >= '"+sdf.format(fromDate)+"' and p.generatedDate <= '"+sdf.format(tDate)+"'");
				Clause = false;
			}else{
				queryBuf.append(" and p.generatedDate >= '"+util.getCurrentServerDate()+"'");
				Clause = false;
			}
			if(fromStore!=null && !fromStore.equals("")){
				queryBuf.append(Clause ? " where " : " and ");
				queryBuf.append("  p.masterStoreTblforfromstore.storeId='"+fromStore+"' ");
				Clause = false;
			}
			if(toStore!=null && !toStore.equals("")){
				queryBuf.append(Clause ? " where " : " and ");
				queryBuf.append("  p.masterStoreTblfortostore.storeId='"+toStore+"' ");
				Clause = false;
			}
			if(indentID!=null && indentID>0){
				queryBuf.append(Clause ? " where " : " and ");
				queryBuf.append(" p.indentHeaderId='"+indentID+"'");
				Clause = false;
			}
			if(status!=null && !status.equals("")){
				queryBuf.append(Clause ? " where " : " and ");
				queryBuf.append("  p.status='"+status+"' ");
				Clause = false;
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ( ("+util.getTimeFunction()+"(p.indentHeaderId) like '%"+searchString+"%')  or (UPPER(p.masterStoreTblforfromstore.storeDesc) like '%"+searchString+"%') or (UPPER(p.masterStoreTblfortostore.storeDesc) like '%"+searchString+"%') or (UPPER(p.approvedBy) like '%"+searchString+"%') or (UPPER(p.status) like '%"+searchString+"%') or (UPPER(p.subStoreStatus) like '%"+searchString+"%') )");
				Clause = false;
			}
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by p.indentHeaderId "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by p.masterStoreTblforfromstore.storeDesc "+sortDirection+"");
					break;	
				case 2:
					queryBuf.append(" order by p.masterStoreTblfortostore.storeDesc "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by p.loginBy "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by p.approvedBy "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by p.generatedTime "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by p.subStoreStatus "+sortDirection+"");
					break;	
				case 7:
					queryBuf.append(" order by p.rejectedReasons  "+sortDirection+"");
					break;
			}
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(p.indentHeaderId) from IndentHeaderTbl p where p.cancelledFlag=0 and p.status in ('Issued','Partial Issued','Rejected') and p.masterStoreTblforfromstore.storeId='"+loginUserStoreCode+"'");
			
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(" and  p.generatedDate >= '"+sdf.format(fromDate)+"' and p.generatedDate <= '"+sdf.format(tDate)+"'");
				countClause = false;
			}else{
				queryBuf1.append(" and p.generatedDate >= '"+util.getCurrentServerDate()+"'");
				countClause = false;
			}
			if(fromStore!=null && !fromStore.equals("")){
				queryBuf1.append(countClause ? " where " : " and ");
				queryBuf1.append("  p.masterStoreTblforfromstore.storeId='"+fromStore+"' ");
				countClause = false;
			}
			if(toStore!=null && !toStore.equals("")){
				queryBuf1.append(countClause ? " where " : " and ");
				queryBuf1.append("  p.masterStoreTblfortostore.storeId='"+toStore+"' ");
				countClause = false;
			}
			if(indentID!=null && indentID>0){
				queryBuf1.append(countClause ? " where " : " and ");
				queryBuf1.append(" p.indentHeaderId='"+indentID+"'");
				countClause = false;
			}
			if(status!=null && !status.equals("")){
				queryBuf1.append(countClause ? " where " : " and ");
				queryBuf1.append(" p.status='"+status+"' ");
				countClause = false;
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and ( ("+util.getTimeFunction()+"(p.indentHeaderId) like '%"+searchString+"%')  or (UPPER(p.masterStoreTblforfromstore.storeDesc) like '%"+searchString+"%') or (UPPER(p.masterStoreTblfortostore.storeDesc) like '%"+searchString+"%') or (UPPER(p.approvedBy) like '%"+searchString+"%') or (UPPER(p.status) like '%"+searchString+"%') or (UPPER(p.subStoreStatus) like '%"+searchString+"%') )");
				countClause = false;
			}
			
			Long size				=   (Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			
			if(size!=null){
				listSize			=	size.intValue();
			}
			String query			=	queryBuf.toString();
			
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<Object[]>) qry.list();
			
			session.getTransaction().commit();
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return new EntityWithPageCount(screeningList,listSize);
	}
	
	public EntityWithPageCount searchReturn(Date fromDate,Date toDate,String fromStore,String toStore,Long returnID,String status,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat,Integer loginUserStoreCode) {
		SimpleDateFormat sdf						=	new SimpleDateFormat(datFormat);
		List<Object[]> screeningList		= 	null;
		Date   tDate = null;
		int listSize							=	0;
		boolean Clause = true;
		boolean countClause = true;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select (select sum(pp.returnQuantity) from StockReturnItemTbl pp where pp.stockReturnHeaderTbl.returnHeaderId=p.returnHeaderId),p.loginBy,p.approvedBy,p.masterStoreTblforfromstore.storeDesc,p.masterStoreTblfortostore.storeDesc,p.returnHeaderId,p.generatedTime,p.remarks,p.status,p.mainstoreStatus,p.rejectedReason from StockReturnHeaderTbl p where cancelFlag=0 and p.status in ('Pending','Approved','Partial Approved','Partial Accepted','Rejected') and p.masterStoreTblforfromstore.storeId='"+loginUserStoreCode+"'");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and p.generatedDate >= '"+sdf.format(fromDate)+"' and p.generatedDate <= '"+sdf.format(tDate)+"'");
				Clause = false;
			}else{
				queryBuf.append(" and p.generatedDate >= '"+util.getCurrentServerDate()+"'");
				Clause = false;
			}
			if(fromStore!=null && !fromStore.equals("")){
				queryBuf.append(Clause ? " where " : " and ");
				queryBuf.append(" p.masterStoreTblforfromstore.storeId='"+fromStore+"' ");
				Clause = false;
			}
			if(toStore!=null && !toStore.equals("")){
				queryBuf.append(Clause ? " where " : " and ");
				queryBuf.append(" p.masterStoreTblfortostore.storeId='"+toStore+"' ");
				Clause = false;
			}
			if(returnID!=null && returnID>0){
				queryBuf.append(Clause ? " where " : " and ");
				queryBuf.append(" p.returnHeaderId='"+returnID+"'");
				Clause = false;
			}
			if(status!=null && !status.equals("")){
				queryBuf.append(Clause ? " where " : " and ");
				queryBuf.append(" p.status='"+status+"' ");
				Clause = false;
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ( ("+util.getTimeFunction()+"(p.returnHeaderId) like '%"+searchString+"%')  or (UPPER(p.approvedBy) like '%"+searchString+"%') or (UPPER(p.masterStoreTblforfromstore.storeDesc) like '%"+searchString+"%') or (UPPER(p.masterStoreTblfortostore.storeDesc) like '%"+searchString+"%') or (UPPER(p.status) like '%"+searchString+"%') or (UPPER(p.mainstoreStatus) like '%"+searchString+"%') )");
				Clause = false;
			}
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by p.returnHeaderId "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by p.loginBy "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by p.approvedBy "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by p.masterStoreTblforfromstore.storeDesc "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by p.masterStoreTblfortostore.storeDesc "+sortDirection+"");
					break;	
				case 5:
					queryBuf.append(" order by p.returnQuantity "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by p.generatedTime "+sortDirection+"");
					break;
				case 7:
					queryBuf.append(" order by  p.remarks "+sortDirection+"");
					break;
				case 8:
					queryBuf.append(" order by p.status "+sortDirection+"");
					break;	
				case 9:
					queryBuf.append(" order by p.rejectedReason  "+sortDirection+"");
					break;
			}
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(p.returnHeaderId) from StockReturnHeaderTbl p where cancelFlag=0 and p.status in ('Pending','Approved','Partial Approved','Partial Accepted','Rejected') and p.masterStoreTblforfromstore.storeId='"+loginUserStoreCode+"'");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(" and p.generatedDate >= '"+sdf.format(fromDate)+"' and p.generatedDate <= '"+sdf.format(tDate)+"' ");
				countClause = false;
			}else{
				queryBuf1.append(" and p.generatedDate >= '"+util.getCurrentServerDate()+"' ");
				countClause = false;
			}
			if(fromStore!=null && !fromStore.equals("")){
				queryBuf1.append(countClause ? " where " : " and ");
				queryBuf1.append(" p.masterStoreTblforfromstore.storeId='"+fromStore+"' ");
				countClause = false;
			}
			if(toStore!=null && !toStore.equals("")){
				queryBuf1.append(countClause ? " where " : " and ");
				queryBuf1.append(" p.masterStoreTblfortostore.storeId='"+toStore+"' ");
				countClause = false;
			}
			if(returnID!=null && returnID>0){
				queryBuf1.append(countClause ? " where " : " and ");
				queryBuf1.append(" p.returnHeaderId='"+returnID+"'");
				countClause = false;
			}
			if(status!=null && !status.equals("")){
				queryBuf1.append(countClause ? " where " : " and ");
				queryBuf1.append(" p.status='"+status+"' ");
				countClause = false;
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and ( ("+util.getTimeFunction()+"(p.returnHeaderId) like '%"+searchString+"%')  or (UPPER(p.approvedBy) like '%"+searchString+"%') or (UPPER(p.masterStoreTblforfromstore.storeDesc) like '%"+searchString+"%') or (UPPER(p.masterStoreTblfortostore.storeDesc) like '%"+searchString+"%') or (UPPER(p.status) like '%"+searchString+"%') or (UPPER(p.mainstoreStatus) like '%"+searchString+"%') )");
				Clause = false;
			}
			Long size				=   (Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(size!=null){
				listSize			=	size.intValue();
			}
			String query			=	queryBuf.toString();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<Object[]>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return new EntityWithPageCount(screeningList,listSize);
	}
	//shravani
	public ArrayList<IndentIssueItemTbl> displayCreateIndent(long indentHeaderId)	{
		ArrayList<IndentIssueItemTbl> list 	=	new ArrayList<IndentIssueItemTbl>();
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			Query objqry 		= 	session.createQuery("from IndentIssueItemTbl e where e.indentIssueHeaderTbl.indentHeaderTbl.indentHeaderId='"+indentHeaderId+"' and e.approvestatus is null");
			list 				=	(ArrayList<IndentIssueItemTbl>) objqry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			session.getTransaction().rollback();
			log.error(e);
	     }finally{
			if(session.isOpen()){
				session.close();
			}
	     }
		return list;	
	}
	//shravani
	public ArrayList<StockReturnItemTbl> displayStockReturn(long returnHeaderId){
		ArrayList<StockReturnItemTbl> list 	=	new ArrayList<StockReturnItemTbl>();
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String qry 			= 	("from StockReturnItemTbl e where e.stockReturnHeaderTbl.returnHeaderId='"+returnHeaderId+"' and e.approveFlag='0' ");
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<StockReturnItemTbl>) objqry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			session.getTransaction().rollback();
			log.error(e);
	     }finally{
			if(session.isOpen()){
				session.close();
			}
	     }
		return list;	
	}
	public EntityWithPageCount searchSubStoreStock(Date fromDate,Date toDate,String fromStore,Long materialId,String materialdesc,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat) {
		SimpleDateFormat sdf				=	new SimpleDateFormat(datFormat);
		List<Object[]> screeningList		= 	null;
		Date   tDate 						= 	null;
		int listSize						=	0;
		boolean Clause = true;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select e.msMatServiceHeaderSpTbl.materialServiceSpId,e.msMatServiceHeaderSpTbl.materialDesc,e.quantityOnHand,e.batchNum,e.mrp from IndentIssueItemTbl e");
			
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" where e.indentIssueHeaderTbl.generatedDate >= '"+sdf.format(fromDate)+"' and   e.indentIssueHeaderTbl.generatedDate <= '"+sdf.format(tDate)+"'");
				Clause = false;
			}else{
				queryBuf.append(" where e.indentIssueHeaderTbl.generatedDate >= '"+util.getCurrentServerDate()+"'");
				Clause = false;
			}
			
			if(fromStore!=null && !fromStore.equals("")){
				queryBuf.append(Clause ? " where " : " and ");
				queryBuf.append("e.indentIssueHeaderTbl.masterStoreTblforfromstore.storeId='"+fromStore+"' ");
				Clause = false;
			}
			if(materialId!=null && !materialId.equals("")){
				queryBuf.append(Clause ? " where " : " and ");
				queryBuf.append(" e.msMatServiceHeaderSpTbl.materialServiceSpId='"+materialId+"'");
				Clause = false;
			}
			if(materialdesc!=null && !materialdesc.equals("")){
				queryBuf.append(Clause ? " where " : " and ");
				queryBuf.append(" e.msMatServiceHeaderSpTbl.materialServiceSpId='"+materialdesc+"' ");
				Clause = false;
			}
			
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and((UPPER(e.msMatServiceHeaderSpTbl.materialServiceSpId) like '%"+searchString+"%')  or (UPPER(e.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%'))");
			}
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by e.msMatServiceHeaderSpTbl.materialServiceSpId "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by e.msMatServiceHeaderSpTbl.materialDesc "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.quantityOnHand "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.batchNum "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.mrp "+sortDirection+"");
					break;
			}
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(e.msMatServiceHeaderSpTbl.materialServiceSpId) from IndentIssueItemTbl e");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(" where   e.indentIssueHeaderTbl.generatedDate >= '"+sdf.format(fromDate)+"' and e.indentIssueHeaderTbl.generatedDate <= '"+sdf.format(tDate)+"'");
				Clause = false;
			}else{
				queryBuf1.append(" where  e.indentIssueHeaderTbl.generatedDate >= '"+util.getCurrentServerDate()+"'");
				Clause = false;
			}
			
			if(fromStore!=null && !fromStore.equals("")){
				queryBuf1.append(Clause ? " where " : " and ");
				queryBuf1.append("e.indentIssueHeaderTbl.masterStoreTblfortostore.storeId='"+fromStore+"' ");
				Clause = false;
			}
			if(materialId!=null && !materialId.equals("")){
				queryBuf1.append(Clause ? " where " : " and ");
				queryBuf1.append(" e.msMatServiceHeaderSpTbl.materialServiceSpId='"+materialId+"'");
				Clause = false;
			}
			if(materialdesc!=null && !materialdesc.equals("")){
				queryBuf1.append(Clause ? " where " : " and ");
				queryBuf1.append(" e.msMatServiceHeaderSpTbl.materialServiceSpId='"+materialdesc+"' ");
				Clause = false;
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ((UPPER(e.msMatServiceHeaderSpTbl.materialServiceSpId) like '%"+searchString+"%')  or (UPPER(e.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%'))");
			}
			Long size				=   (Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(size!=null){
				listSize			=	size.intValue();
			}
			String query			=	queryBuf.toString();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<Object[]>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return new EntityWithPageCount(screeningList,listSize);
	}
}

	