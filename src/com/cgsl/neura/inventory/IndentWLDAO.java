package com.cgsl.neura.inventory;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.IndentHeaderTbl;
import com.cgsl.neura.bean.IndentIssueItemTbl;
import com.cgsl.neura.bean.IndentItemTbl;
import com.cgsl.neura.bean.StockReturnItemTbl;
import com.cgsl.neura.inventory.IndentWLDAO;

import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","unlikely-arg-type"})
public class IndentWLDAO {
	org.apache.log4j.Logger log		=	Logger.getLogger(IndentWLDAO.class);
	Utility 	util				=	Utility.getInstance();
	
	//pallavi
	public EntityWithPageCount searchIndentWL(Date fromDate,Date toDate,String fromStore,String toStore,Long indentID,String status,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat,Integer loginUserStoreCode) {
		
		SimpleDateFormat sdf				=	new SimpleDateFormat(datFormat);
		List<Object[]> screeningList		= 	null;
		Date   tDate 						= 	null;
		int listSize						=	0;
		boolean Clause 						= 	true;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			
			
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			StringBuffer queryBuf  			= 	new StringBuffer("select i.indentHeaderId,i.masterStoreTblforfromstore.storeDesc,i.masterStoreTblfortostore.storeDesc,i.loginBy,i.approvedBy,i.generatedTime,i.status,i.rejectedReasons,(select min (e.generatedTime) from IndentIssueHeaderTbl e where e.indentHeaderTbl.indentHeaderId=i.indentHeaderId),i.remarks,(select sum (e.issueQty) from IndentItemTbl e where e.indentHeaderTbl.indentHeaderId=i.indentHeaderId) from IndentHeaderTbl i where i.status in ('pending','Issued','Partial Issued','Rejected') and i.masterStoreTblfortostore.storeId='"+loginUserStoreCode+"'");
		
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and i.generatedDate >= '"+sdf.format(fromDate)+"' and   i.generatedDate <= '"+sdf.format(tDate)+"'");
				Clause = false;
			}else{
				queryBuf.append(" and i.generatedDate >= '"+util.getCurrentServerDate()+"'");
				Clause = false;
			}
			
			if(fromStore!=null && !fromStore.equals("")){
				queryBuf.append(Clause ? " where " : " and ");
				queryBuf.append(" i.masterStoreTblforfromstore.storeId='"+fromStore+"' ");
				Clause = false;
			}
			if(toStore!=null && !toStore.equals("")){
				queryBuf.append(Clause ? " where " : " and ");
				queryBuf.append("i.masterStoreTblfortostore.storeId='"+toStore+"' ");
				Clause = false;
			}
			if(indentID!=null && !toStore.equals("")){
				queryBuf.append(Clause ? " where " : " and ");
				queryBuf.append(" i.indentHeaderId='"+indentID+"'");
				Clause = false;
			}
			if(status!=null && !status.equals("")){
				queryBuf.append(Clause ? " where " : " and ");
				queryBuf.append(" i.status='"+status+"' ");
				Clause = false;
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ( ("+util.getTimeFunction()+"(i.indentHeaderId) like '%"+searchString+"%')  or (UPPER(i.masterStoreTblforfromstore.storeDesc) like '%"+searchString+"%') or (UPPER(i.masterStoreTblfortostore.storeDesc) like '%"+searchString+"%') or (UPPER(i.approvedBy) like '%"+searchString+"%') or (UPPER(i.status) like '%"+searchString+"%')  or (UPPER(i.loginBy) like '%"+searchString+"%') )");
			}
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by i.indentHeaderId "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by i.masterStoreTblforfromstore.storeDesc "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by i.masterStoreTblfortostore.storeDesc "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by i.loginBy "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by i.approvedBy "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by i.generatedTime "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by i.status "+sortDirection+"");
					break;
				case 8:
					queryBuf.append(" order by i.rejectedReasons "+sortDirection+"");
					break;
			}
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(i.indentHeaderId) from IndentHeaderTbl i where i.status in ('pending','Issued','Partial Issued','Partial Approved','Rejected') and i.masterStoreTblfortostore.storeId='"+loginUserStoreCode+"'");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(" and   i.generatedDate >= '"+sdf.format(fromDate)+"' and i.generatedDate <= '"+sdf.format(tDate)+"'");
				Clause = false;
			}else{
				queryBuf1.append(" and  i.generatedDate >= '"+util.getCurrentServerDate()+"'");
				Clause = false;
			}
			if(fromStore!=null && !fromStore.equals("")){
				
				queryBuf1.append(Clause ? " where " : " and ");
				queryBuf1.append(" i.masterStoreTblforfromstore.storeId='"+fromStore+"' ");
				Clause = false;
			}
			if(toStore!=null && !toStore.equals("")){
				queryBuf1.append(Clause ? " where " : " and ");
				queryBuf1.append("i.masterStoreTblfortostore.storeId='"+toStore+"' ");
				Clause = false;
			}
			if(indentID!=null && !toStore.equals("")){
				queryBuf1.append(Clause ? " where " : " and ");
				queryBuf1.append(" i.indentHeaderId='"+indentID+"'");
				Clause = false;
			}
			if(status!=null && !status.equals("")){
				queryBuf1.append(Clause ? " where " : " and ");
				queryBuf1.append(" i.status='"+status+"' ");
				Clause = false;
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and ( ("+util.getTimeFunction()+"(i.indentHeaderId) like '%"+searchString+"%')  or (UPPER(i.masterStoreTblforfromstore.storeDesc) like '%"+searchString+"%') or (UPPER(i.masterStoreTblfortostore.storeDesc) like '%"+searchString+"%') or (UPPER(i.approvedBy) like '%"+searchString+"%') or (UPPER(i.status) like '%"+searchString+"%')  or (UPPER(i.loginBy) like '%"+searchString+"%') )");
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
	//pallavi
	public IndentHeaderTbl getIssueIndentDetails(IndentHeaderTbl ihbean) {
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			ihbean								=	(IndentHeaderTbl)session.createQuery("FROM IndentHeaderTbl i WHERE i.indentHeaderId='"+ihbean.getIndentHeaderId()+"' ORDER BY i.indentHeaderId desc").uniqueResult();
			session.getTransaction().commit();
		}catch (Exception e) {	
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return ihbean;
	}
	public ArrayList<IndentItemTbl> getCreateIndentDetails(long indentHeaderId)	{
		ArrayList<IndentItemTbl> list 	=	new ArrayList<IndentItemTbl>();
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String qry 			= 	"from IndentItemTbl e where e.indentHeaderTbl.indentHeaderId='"+indentHeaderId+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<IndentItemTbl>) objqry.list();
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
	
	//pallavi
	public ArrayList<StockReturnItemTbl> displayStockReturn(long returnHeaderId)	{
		ArrayList<StockReturnItemTbl> list 	=	new ArrayList<StockReturnItemTbl>();
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			//String qry 			= 	"from IndentItemTbl e where e.indentItemId='"+indentItemId+"'";
			String qry 			= 	"from StockReturnItemTbl e where e.stockReturnHeaderTbl.returnHeaderId='"+returnHeaderId+"'";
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
	public EntityWithPageCount searchReturn(Date fromDate,Date toDate,String fromStore,String toStore,Long returnID,String status,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat,Integer loginUserStoreCode) {
		SimpleDateFormat sdf						=	new SimpleDateFormat(datFormat);
		List<Object[]> screeningList				= 	null;
		Date   tDate 								= 	null;
		int listSize								=	0;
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
			StringBuffer queryBuf  		= 	new StringBuffer("select s.returnHeaderId,s.returnBy,s.approvedBy,s.masterStoreTblforfromstore.storeDesc,s.masterStoreTblfortostore.storeDesc,s.generatedTime,s.remarks,s.remarksByMainStore,s.status,s.mainstoreStatus from StockReturnHeaderTbl s where s.status in ('Approved','Partial Approved','Rejected') ");
			
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and  s.generatedDate >= '"+sdf.format(fromDate)+"' and   s.generatedDate <= '"+sdf.format(tDate)+"'");
				Clause = false;
			}else{
				queryBuf.append(" and s.generatedDate >= '"+util.getCurrentServerDate()+"'");
				Clause = false;
			}
			if(fromStore!=null && !fromStore.equals("")){
				
				queryBuf.append(Clause ? " where " : " and ");
				queryBuf.append(" s.masterStoreTblforfromstore.storeId='"+fromStore+"' ");
				Clause = false;
			}
			if(toStore!=null && !toStore.equals("")){
				
				queryBuf.append(Clause ? " where " : " and ");
				queryBuf.append(" s.masterStoreTblfortostore.storeId='"+toStore+"' ");
				Clause = false;
			}
			if(returnID!=null && returnID>0){
				queryBuf.append(Clause ? " where " : " and ");
				queryBuf.append(" s.returnHeaderId='"+returnID+"'");
				Clause = false;
			}
			if(status!=null && !status.equals("")){
				queryBuf.append(Clause ? " where " : " and ");
				queryBuf.append(" s.status='"+status+"' ");
				Clause = false;
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ( ("+util.getTimeFunction()+"(s.returnHeaderId) like '%"+searchString+"%')  or (UPPER(s.returnBy) like '%"+searchString+"%') or (UPPER(s.approvedBy) like '%"+searchString+"%') or (UPPER(s.masterStoreTblforfromstore.storeDesc) like '%"+searchString+"%') or (UPPER(s.masterStoreTblfortostore.storeDesc) like '%"+searchString+"%') or (UPPER(s.mainstoreStatus) like '%"+searchString+"%') or (UPPER(s.status) like '%"+searchString+"%') )");
			}
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by s.returnHeaderId "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by s.returnBy "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by s.approvedBy "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by s.masterStoreTblforfromstore.storeDesc "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by s.masterStoreTblfortostore.storeDesc "+sortDirection+"");
					break;	
				case 5:
					queryBuf.append(" order by s.generatedTime "+sortDirection+"");
					break;
				case 6:
					queryBuf.append("order by s.remarks "+sortDirection+"");
					break;
				case 7:
					queryBuf.append(" order by s.status "+sortDirection+"");
					break;
				case 8:
					queryBuf.append(" order by s.returnReason "+sortDirection+"");
					break;	
				case 9:
					queryBuf.append(" order by s.rejectedReason  "+sortDirection+"");
					break;
			}
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(s.returnHeaderId) from StockReturnHeaderTbl s where s.status in ('Approved','Partial Approved','Rejected') and s.masterStoreTblfortostore.storeId=1001 ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(" and s.generatedDate >= '"+sdf.format(fromDate)+"' and s.generatedDate <= '"+sdf.format(tDate)+"'");
				countClause = false;
			}else{
				queryBuf1.append("and  s.generatedDate >= '"+util.getCurrentServerDate()+"'");
				countClause = false;
			}
			if(fromStore!=null && !fromStore.equals("")){
				queryBuf1.append(countClause ? " where " : " and ");
				queryBuf1.append(" s.masterStoreTblforfromstore.storeId='"+fromStore+"' ");
				countClause = false;
			}
			if(toStore!=null && !toStore.equals("")){
				queryBuf1.append(countClause ? " where " : " and ");
				queryBuf1.append(" s.masterStoreTblfortostore.storeId='"+toStore+"' ");
				countClause = false;
			}
			if(returnID!=null && returnID>0){
				queryBuf1.append(countClause ? " where " : " and ");
				queryBuf1.append(" s.returnHeaderId='"+returnID+"'");
				countClause = false;
			}
			if(status!=null && !status.equals("")){
				queryBuf1.append(countClause ? " where " : " and ");
				queryBuf1.append(" s.status='"+status+"' ");
				countClause = false;
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and ( ("+util.getTimeFunction()+"(s.returnHeaderId) like '%"+searchString+"%')  or (UPPER(s.returnBy) like '%"+searchString+"%') or (UPPER(s.approvedBy) like '%"+searchString+"%') or (UPPER(s.masterStoreTblforfromstore.storeDesc) like '%"+searchString+"%') or (UPPER(s.masterStoreTblfortostore.storeDesc) like '%"+searchString+"%') or (UPPER(s.mainstoreStatus) like '%"+searchString+"%') or (UPPER(s.status) like '%"+searchString+"%') )");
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
	public ArrayList<IndentItemTbl> display(long indentHeaderId)	{
		ArrayList<IndentItemTbl> list 	=	new ArrayList<IndentItemTbl>();
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String qry 			= 	"from IndentItemTbl e where e.indentHeaderTbl.indentHeaderId='"+indentHeaderId+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<IndentItemTbl>) objqry.list();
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
	public ArrayList<StockReturnItemTbl> returndisplay(long returnHeaderId)	{
		ArrayList<StockReturnItemTbl> list 	=	new ArrayList<StockReturnItemTbl>();
		Session session 					= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String qry 			= 	"from StockReturnItemTbl e where e.stockReturnHeaderTbl.returnHeaderId='"+returnHeaderId+"'";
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
	public EntityWithPageCount searchMainStorestock(Date fromDate,Date toDate,String toStore,Long materialId,String materialdesc,String batchno,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat) {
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
			StringBuffer queryBuf  		= 	new StringBuffer("select i.msMatServiceHeaderSpTbl.materialServiceSpId,i.msMatServiceHeaderSpTbl.materialDesc,i.quantityOnHand,i.batchNum,i.mrp from IndentIssueItemTbl i");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" where i.indentIssueHeaderTbl.generatedTime >= '"+sdf.format(fromDate)+"' and   i.indentIssueHeaderTbl.generatedTime <= '"+sdf.format(tDate)+"'");
				Clause = false;
			}else{
				queryBuf.append(" where i.indentIssueHeaderTbl.generatedDate >= '"+util.getCurrentServerDate()+"'");
				Clause = false;
			}
			
			if(toStore!=null && !toStore.equals("")){
				queryBuf.append(Clause ? " where " : " and ");
				queryBuf.append("i.indentIssueHeaderTbl.masterStoreTblfortostore.storeId='"+toStore+"' ");
				Clause = false;
			}
			if(materialId!=null && !toStore.equals("")){
				queryBuf.append(Clause ? " where " : " and ");
				queryBuf.append(" i.msMatServiceHeaderSpTbl.materialServiceSpId='"+materialId+"'");
				Clause = false;
			}
			if(materialdesc!=null && !materialdesc.equals("")){
				queryBuf.append(Clause ? " where " : " and ");
				queryBuf.append(" i.msMatServiceHeaderSpTbl.materialDesc='"+materialdesc+"' ");
				Clause = false;
			}
			
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and((UPPER(i.msMatServiceHeaderSpTbl.materialServiceSpId) like '%"+searchString+"%')  or (UPPER(i.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%'))");
			}
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by i.msMatServiceHeaderSpTbl.materialServiceSpId "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by i.msMatServiceHeaderSpTbl.materialDesc "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by i.quantityOnHand "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by i.batchNum "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by i.mrp "+sortDirection+"");
					break;
			}
			queryBuf.append(" group by i.msMatServiceHeaderSpTbl.materialServiceSpId,i.msMatServiceHeaderSpTbl.materialDesc,i.quantityOnHand,i.batchNum,i.mrp ");
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(i.msMatServiceHeaderSpTbl.materialServiceSpId) from IndentIssueItemTbl i");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(" where   i.indentIssueHeaderTbl.generatedTime >= '"+sdf.format(fromDate)+"' and i.indentIssueHeaderTbl.generatedTime <= '"+sdf.format(tDate)+"'");
				Clause = false;
			}else{
				queryBuf1.append(" where  i.indentIssueHeaderTbl.generatedDate >= '"+util.getCurrentServerDate()+"'");
				Clause = false;
			}
			
			if(toStore!=null && !toStore.equals("")){
				queryBuf1.append(Clause ? " where " : " and ");
				queryBuf1.append("i.indentIssueHeaderTbl.masterStoreTblfortostore.storeId='"+toStore+"' ");
				Clause = false;
			}
			if(materialId!=null && !toStore.equals("")){
				queryBuf1.append(Clause ? " where " : " and ");
				queryBuf1.append(" i.msMatServiceHeaderSpTbl.materialServiceSpId='"+materialId+"'");
				Clause = false;
			}
			if(materialdesc!=null && !materialdesc.equals("")){
				queryBuf1.append(Clause ? " where " : " and ");
				queryBuf1.append(" i.msMatServiceHeaderSpTbl.materialDesc='"+materialdesc+"' ");
				Clause = false;
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and ((UPPER(i.msMatServiceHeaderSpTbl.materialServiceSpId) like '%"+searchString+"%')  or (UPPER(i.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%'))");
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
	public ArrayList<StockReturnItemTbl> getReturnsReceiveDetails(long returnHeaderId)	{
		ArrayList<StockReturnItemTbl> list 	=	new ArrayList<StockReturnItemTbl>();
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String qry 			= 	("from StockReturnItemTbl e where e.stockReturnHeaderTbl.returnHeaderId='"+returnHeaderId+"' and e.deleteFlag='0' and e.acceptFlag='0' and e.approveFlag='1' ");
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
	public String getExpiryDate(IndentIssueItemTbl itemBean){
		Date expDate1 = null;
		String expDate = "";
		Session session = HibernateUtil.getSessionFactory().openSession();
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		try {
			session.beginTransaction();	
			Object obj = session.createQuery("select expDate from InventoryBatchTbl where quantity='"+itemBean.getStock()+"' and batchNo='"+itemBean.getBatchNum()+"' and mrp='"+itemBean.getMrp()+"' and productionDate='"+sdf.format(itemBean.getMfgDate())+"' and msMatServiceHeaderSpTbl.materialServiceSpId='"+itemBean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()+"' ").uniqueResult();
			if(obj!=null){
				expDate1 = (Date)obj;
				expDate = new SimpleDateFormat("dd/MM/yyyy").format(expDate1);
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	     }
		return expDate;
	}
	
}
