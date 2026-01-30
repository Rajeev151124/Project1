package com.cgsl.neura.inventory;

import java.awt.Color;
import java.io.FileOutputStream;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Random;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.InventoryBatchTbl;
import com.cgsl.neura.bean.MasterLocationTbl;
import com.cgsl.neura.bean.MasterStoreTbl;
import com.cgsl.neura.bean.MasterUomTbl;
import com.cgsl.neura.bean.MaterialTransferHeaderTbl;
import com.cgsl.neura.bean.MaterialTransferIssueHeaderTbl;
import com.cgsl.neura.bean.MaterialTransferIssueItemTbl;
import com.cgsl.neura.bean.MaterialTransferItemTbl;
import com.cgsl.neura.bean.MaterialTransferReturnHeaderTbl;
import com.cgsl.neura.bean.MaterialTransferReturnItemTbl;
import com.cgsl.neura.bean.MsMatServiceHeaderSpTbl;
import com.cgsl.neura.bean.StockReturnItemTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.dao.UtilityDAO;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.Image;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Rectangle;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
@SuppressWarnings({"unchecked","rawtypes","deprecation","unlikely-arg-type"})
public class StoreToStoreDAO {
	org.apache.log4j.Logger log		=	Logger.getLogger(StoreToStoreDAO.class);
	Utility 	util				=	Utility.getInstance();
	
		public EntityWithPageCount TransferWL(Date fromDate,Date toDate,String fromStore,String toStore,Long transferID,String status,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat,Integer loginUserStoreCode,Integer userId) {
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
				//StringBuffer queryBuf  		= 	new StringBuffer("select i.transferHeaderId,i.masterFromStoreTblByFromSubStoreId.storeDesc,i.masterFromStoreTblByToSubStoreId.storeDesc,i.generatedBy,i.loginBy,i.generatedTime,i.status,i.remarks,i.tostoreStatus from MaterialTransferHeaderTbl  i where  i.status in ('pending','Issued','Partial Issued') and i.tostoreStatus!='Cancelled' and i.masterFromStoreTblByToSubStoreId.storeId='"+loginUserStoreCode+"'" );
				StringBuffer queryBuf  		= 	new StringBuffer("select i.transferHeaderId,i.masterFromStoreTblByFromSubStoreId.storeDesc,i.masterFromStoreTblByToSubStoreId.storeDesc,i.generatedBy,i.loginBy,i.generatedTime,i.status,i.remarks,i.tostoreStatus from MaterialTransferHeaderTbl  i where  i.status in ('pending','Issued','Partial Issued') and i.tostoreStatus!='Cancelled' and i.masterFromStoreTblByToSubStoreId.storeId='"+loginUserStoreCode+"'" );
				//StringBuffer queryBuf  		= 	new StringBuffer("select i.transferHeaderId,i.masterFromStoreTblByFromSubStoreId.storeDesc,i.masterFromStoreTblByToSubStoreId.storeDesc,i.loginBy,i.generatedTime,i.status,i.remarks,i.tostoreStatus from MaterialTransferHeaderTbl  i where  i.status in ('pending','Issued','Partial Issued') and (i.masterFromStoreTblByToSubStoreId.storeId in (select e.masterStoreTbl.storeId from StoreUserAssignTbl e where e.userProfilesTbl.userId='"+userId+"') or i.masterFromStoreTblByToSubStoreId.storeId="+loginUserStoreCode+")");//='"+loginUserStoreCode+"'" );	
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					queryBuf.append(" and i.generatedDate >= '"+sdf.format(fromDate)+"' and   i.generatedDate <= '"+sdf.format(tDate)+"'");
					Clause = false;
				}else{
					queryBuf.append(" and i.generatedDate >= '"+util.getCurrentServerDate()+"'");
					Clause = false;
				}
				if(fromStore!=null && !fromStore.equals("")){
					queryBuf.append(Clause ? " where " : " and ");
					queryBuf.append(" i.masterFromStoreTblByFromSubStoreId.storeId='"+fromStore+"' ");
					Clause = false;
				}
				if(toStore!=null && !toStore.equals("")){
					queryBuf.append(Clause ? " where " : " and ");
					queryBuf.append("i.masterFromStoreTblByToSubStoreId.storeId='"+toStore+"' ");
					Clause = false;
				}
				if(transferID!=null && !transferID.equals("") && transferID!=0){
					queryBuf.append(Clause ? " where " : " and ");
					queryBuf.append(" i.transferHeaderId='"+transferID+"'");
					Clause = false;
				}
				if(status!=null && !status.equals("")){
					queryBuf.append(Clause ? " where " : " and ");
					queryBuf.append(" i.status='"+status+"' ");
					Clause = false;
				}
				
				if(searchString!=null && !searchString.equals("")){
					queryBuf.append(" and ( ("+util.getTimeFunction()+"(i.transferHeaderId) like '%"+searchString+"%')  or (UPPER(i.masterFromStoreTblByFromSubStoreId.storeDesc) like '%"+searchString+"%') or (UPPER(i.masterFromStoreTblByToSubStoreId.storeDesc) like '%"+searchString+"%') or (UPPER(i.status) like '%"+searchString+"%') or (UPPER(i.tostoreStatus) like '%"+searchString+"%') or (UPPER(i.loginBy) like '%"+searchString+"%') or (UPPER(i.remarks) like '%"+searchString+"%') )");
				}
				switch(sortColumn) {
					case 0:
						queryBuf.append(" order by i.transferHeaderId "+sortDirection+"");
						break;
					case 1:
						queryBuf.append(" order by i.masterFromStoreTblByFromSubStoreId.storeDesc "+sortDirection+"");
						break;
					case 2:
						queryBuf.append(" order by i.masterFromStoreTblByToSubStoreId.storeDesc "+sortDirection+"");
						break;
					case 3:
						queryBuf.append(" order by i.genertedBy "+sortDirection+"");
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
				}
				StringBuffer queryBuf1  		= 	new StringBuffer("select count(i.transferHeaderId)  from MaterialTransferHeaderTbl  i where  i.status in ('pending','Issued','Partial Issued') and i.tostoreStatus!='Cancelled' and i.masterFromStoreTblByToSubStoreId.storeId='"+loginUserStoreCode+"'" );	
				//StringBuffer queryBuf1  		= 	new StringBuffer("select count(i.transferHeaderId)  from MaterialTransferHeaderTbl  i where  i.status in ('pending','Issued','Partial Issued') and (i.masterFromStoreTblByToSubStoreId.storeId in (select e.masterStoreTbl.storeId from StoreUserAssignTbl e where e.userProfilesTbl.userId='"+userId+"') or i.masterFromStoreTblByToSubStoreId.storeId="+loginUserStoreCode+")" );	
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					queryBuf1.append(" and   i.generatedDate >= '"+sdf.format(fromDate)+"' and i.generatedDate <= '"+sdf.format(tDate)+"'");
					Clause = false;
				}else{
					queryBuf1.append(" and  i.generatedDate >= '"+util.getCurrentServerDate()+"'");
					Clause = false;
				}
				if(fromStore!=null && !fromStore.equals("")){
					
					queryBuf1.append(Clause ? " where " : " and ");
					queryBuf1.append(" i.masterFromStoreTblByFromSubStoreId.storeDesc='"+fromStore+"' ");
					Clause = false;
				}
				if(toStore!=null && !toStore.equals("")){
					queryBuf1.append(Clause ? " where " : " and ");
					queryBuf1.append("i.masterFromStoreTblByToSubStoreId.storeDesc='"+toStore+"' ");
					Clause = false;
				}
				if(transferID!=null && !transferID.equals("") && transferID!=0){
					queryBuf1.append(Clause ? " where " : " and ");
					queryBuf1.append(" i.transferHeaderId='"+transferID+"'");
					Clause = false;
				}
				if(status!=null && !status.equals("")){
					queryBuf1.append(Clause ? " where " : " and ");
					queryBuf1.append(" i.status='"+status+"' ");
					Clause = false;
				}
				if(searchString!=null && !searchString.equals("")){
					queryBuf1.append(" and ( ("+util.getTimeFunction()+"(i.transferHeaderId) like '%"+searchString+"%')  or (UPPER(i.masterFromStoreTblByFromSubStoreId.storeDesc) like '%"+searchString+"%') or (UPPER(i.masterFromStoreTblByToSubStoreId.storeDesc) like '%"+searchString+"%') or (UPPER(i.status) like '%"+searchString+"%') or (UPPER(i.tostoreStatus) like '%"+searchString+"%') or (UPPER(i.loginBy) like '%"+searchString+"%') or (UPPER(i.remarks) like '%"+searchString+"%') )");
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
		
		//Dharani
		public EntityWithPageCount TransferApproveWL(Date fromDate,Date toDate,String fromStore,String toStore,Long transferID,String status,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat,Integer loginUserStoreCode,Integer userId) {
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
			//	StringBuffer queryBuf  		= 	new StringBuffer("select i.transferHeaderId,i.masterFromStoreTblByFromSubStoreId.storeDesc,i.masterFromStoreTblByToSubStoreId.storeDesc,i.loginBy,i.generatedTime,i.status,i.remarks,i.tostoreStatus from MaterialTransferHeaderTbl  i where  i.status in ('Issued','Partial Issued') and i.tostoreStatus in ('intrasit','Partial Acknowledged') and i.masterFromStoreTblByFromSubStoreId.storeId='"+loginUserStoreCode+"'" );
			//	StringBuffer queryBuf  		= 	new StringBuffer("select i.transferHeaderId,i.masterFromStoreTblByFromSubStoreId.storeDesc,i.masterFromStoreTblByToSubStoreId.storeDesc,i.loginBy,i.generatedTime,i.status,i.remarks,i.tostoreStatus from MaterialTransferHeaderTbl  i where  i.status in ('pending','Issued','Partial Issued') and i.masterFromStoreTblByFromSubStoreId.storeId='"+loginUserStoreCode+"'" );
				StringBuffer queryBuf  		= 	new StringBuffer("select i.transferHeaderId,i.masterFromStoreTblByFromSubStoreId.storeDesc,i.masterFromStoreTblByToSubStoreId.storeDesc,i.loginBy,i.generatedTime,i.status,i.remarks,i.tostoreStatus from MaterialTransferHeaderTbl  i where  i.status in ('pending','Issued','Partial Issued') and ( i.masterFromStoreTblByFromSubStoreId.storeId in (select e.masterStoreTbl.storeId from StoreUserAssignTbl e where e.userProfilesTbl.userId='"+userId+"') or i.masterFromStoreTblByFromSubStoreId.storeId='"+loginUserStoreCode+"')" );
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					queryBuf.append(" and i.generatedDate >= '"+sdf.format(fromDate)+"' and   i.generatedDate <= '"+sdf.format(tDate)+"'");
					Clause = false;
				}else{
					queryBuf.append(" and i.generatedDate >= '"+util.getCurrentServerDate()+"'");
					Clause = false;
				}
				if(fromStore!=null && !fromStore.equals("")){
					queryBuf.append(Clause ? " where " : " and ");
					queryBuf.append(" i.masterFromStoreTblByFromSubStoreId.storeId='"+fromStore+"' ");
					Clause = false;
				}
				if(toStore!=null && !toStore.equals("")){
					queryBuf.append(Clause ? " where " : " and ");
					queryBuf.append("i.masterFromStoreTblByToSubStoreId.storeCode='"+toStore+"' ");
					Clause = false;
				}
				if(transferID!=null && !transferID.equals("") && transferID!=0){
					queryBuf.append(Clause ? " where " : " and ");
					queryBuf.append(" i.transferHeaderId='"+transferID+"'");
					Clause = false;
				}
				if(status!=null && !status.equals("")){
					queryBuf.append(Clause ? " where " : " and ");
					queryBuf.append(" i.status='"+status+"' ");
					Clause = false;
				}
				
				if(searchString!=null && !searchString.equals("")){
					queryBuf.append(" and ( ("+util.getTimeFunction()+"(i.transferHeaderId) like '%"+searchString+"%')  or (UPPER(i.masterFromStoreTblByFromSubStoreId.storeDesc) like '%"+searchString+"%') or (UPPER(i.masterFromStoreTblByToSubStoreId.storeDesc) like '%"+searchString+"%') or (UPPER(i.loginBy) like '%"+searchString+"%') or (UPPER(i.status) like '%"+searchString+"%') or (UPPER(i.tostoreStatus) like '%"+searchString+"%')  )");
				}
				switch(sortColumn) {
					case 0:
						queryBuf.append(" order by i.transferHeaderId "+sortDirection+"");
						break;
					case 1:
						queryBuf.append(" order by i.masterFromStoreTblByFromSubStoreId.storeDesc "+sortDirection+"");
						break;
					
					case 2:
						queryBuf.append(" order by i.masterFromStoreTblByToSubStoreId.storeDesc "+sortDirection+"");
						break;
					case 3:
						queryBuf.append(" order by i.approvedBy "+sortDirection+"");
						break;
					case 4:
						queryBuf.append(" order by i.generatedDate "+sortDirection+"");
						break;
					case 5:
						queryBuf.append(" order by i.status "+sortDirection+"");
						break;
				}
				//StringBuffer queryBuf1  		= 	new StringBuffer("select count(i.transferHeaderId)  from MaterialTransferHeaderTbl  i where  i.status in ('pending','Issued','Partial Issued') and i.masterFromStoreTblByFromSubStoreId.storeId='"+loginUserStoreCode+"'" );	
				StringBuffer queryBuf1  		= 	new StringBuffer("select count(i.transferHeaderId)  from MaterialTransferHeaderTbl  i where  i.status in ('Issued','Partial Issued') and (i.masterFromStoreTblByToSubStoreId.storeId in (select e.masterStoreTbl.storeId from StoreUserAssignTbl e where e.userProfilesTbl.userId='"+userId+"') or i.masterFromStoreTblByToSubStoreId.storeId="+loginUserStoreCode+")" );	
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					queryBuf1.append(" and   i.generatedDate >= '"+sdf.format(fromDate)+"' and i.generatedDate <= '"+sdf.format(tDate)+"'");
					Clause = false;
				}else{
					queryBuf1.append(" and  i.generatedDate >= '"+util.getCurrentServerDate()+"'");
					Clause = false;
				}
				if(fromStore!=null && !fromStore.equals("")){
					queryBuf1.append(Clause ? " where " : " and ");
					queryBuf1.append(" i.masterFromStoreTblByFromSubStoreId.storeDesc='"+fromStore+"' ");
					Clause = false;
				}
				if(toStore!=null && !toStore.equals("")){
					queryBuf1.append(Clause ? " where " : " and ");
					queryBuf1.append("i.masterFromStoreTblByToSubStoreId.storeDesc='"+toStore+"' ");
					Clause = false;
				}
				if(transferID!=null && !transferID.equals("") && transferID!=0){
					queryBuf1.append(Clause ? " where " : " and ");
					queryBuf1.append(" i.transferHeaderId='"+transferID+"'");
					Clause = false;
				}
				if(status!=null && !status.equals("")){
					queryBuf1.append(Clause ? " where " : " and ");
					queryBuf1.append(" i.status='"+status+"' ");
					Clause = false;
				}
				if(searchString!=null && !searchString.equals("")){
					queryBuf1.append(" and ( ("+util.getTimeFunction()+"(i.transferHeaderId) like '%"+searchString+"%')  or (UPPER(i.masterFromStoreTblByFromSubStoreId.storeDesc) like '%"+searchString+"%') or (UPPER(i.masterFromStoreTblByToSubStoreId.storeDesc) like '%"+searchString+"%') or (UPPER(i.loginBy) like '%"+searchString+"%') or (UPPER(i.status) like '%"+searchString+"%') or (UPPER(i.tostoreStatus) like '%"+searchString+"%')  )");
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
		public ArrayList<MaterialTransferItemTbl> displayTransferIndent(long transferHeaderId)	{
			ArrayList<MaterialTransferItemTbl> list 	=	new ArrayList<MaterialTransferItemTbl>();
			Session session 							= 	HibernateUtil.getSessionFactory().openSession();
			try {
				session.beginTransaction();	
				String qry 			= 	"from MaterialTransferItemTbl i where i.materialTransferHeaderTbl.transferHeaderId='"+transferHeaderId+"' and i.approveFlag='0'";
				Query objqry 		= 	session.createQuery(qry);
				list 				=	(ArrayList<MaterialTransferItemTbl>) objqry.list();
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
		public ArrayList<MaterialTransferIssueItemTbl> displayStoreTransferIndent(long transferHeaderId)	{
			ArrayList<MaterialTransferIssueItemTbl> list 	=	new ArrayList<MaterialTransferIssueItemTbl>();
			Session session 				= 	HibernateUtil.getSessionFactory().openSession();
			try {
				session.beginTransaction();	
				String qry 			= 	"from MaterialTransferIssueItemTbl i where i.materialTransferIssueHeaderTbl.materialTransferHeaderTbl.transferHeaderId='"+transferHeaderId+"' and i.aknowledgeFlag='0' and NVL(i.disApproveFlag,0)!='1' ";
				Query objqry 		= 	session.createQuery(qry);
				list 				=	(ArrayList<MaterialTransferIssueItemTbl>) objqry.list();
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
		
		public EntityWithPageCount searchReturnForSubstore(Date fromDate,Date toDate,String fromStore,String toStore,Long returnID,String status,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat,Integer loginUserStoreCode,Integer userId) {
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
				StringBuffer queryBuf  		= 	new StringBuffer("select s.returnHeaderId,s.returnBy,s.approvedBy,s.masterStoreTblforfromstore.storeDesc,s.masterStoreTblfortostore.storeDesc,s.generatedTime,s.remarks,s.remarksByMainStore,s.status,s.mainstoreStatus from StockReturnHeaderTbl s where s.status in ('Approved','Partial Approved','Rejected') and s.masterStoreTblfortostore.storeId!=1001 ");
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
					queryBuf.append(" and ( ("+util.getTimeFunction()+"(s.returnHeaderId) like '%"+searchString+"%')  or (UPPER(s.returnBy) like '%"+searchString+"%') or (UPPER(s.approvedBy) like '%"+searchString+"%') or (UPPER(s.masterStoreTblforfromstore.storeDesc) like '%"+searchString+"%') or (UPPER(s.masterStoreTblfortostore.storeDesc) like '%"+searchString+"%') or (UPPER(s.status) like '%"+searchString+"%') or (UPPER(s.mainstoreStatus) like '%"+searchString+"%') )");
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
				StringBuffer queryBuf1  		= 	new StringBuffer("select count(s.returnHeaderId) from StockReturnHeaderTbl s where s.status in ('Approved','Partial Approved','Rejected') and s.masterStoreTblfortostore.storeId !=1001 ");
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
					queryBuf1.append(" and ( ("+util.getTimeFunction()+"(s.returnHeaderId) like '%"+searchString+"%')  or (UPPER(s.returnBy) like '%"+searchString+"%') or (UPPER(s.approvedBy) like '%"+searchString+"%') or (UPPER(s.masterStoreTblforfromstore.storeDesc) like '%"+searchString+"%') or (UPPER(s.masterStoreTblfortostore.storeDesc) like '%"+searchString+"%') or (UPPER(s.status) like '%"+searchString+"%') or (UPPER(s.mainstoreStatus) like '%"+searchString+"%') )");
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
		//added by varshini 
		public String printForMaterialIssue(String id,HttpServletRequest request,String EmpCode){
			Session session  = HibernateUtil.getSessionFactory().openSession();
			ArrayList<MaterialTransferIssueItemTbl> materialItemList = null;
			SimpleDateFormat sdf    = new SimpleDateFormat("dd/MM/yyyy HH:mm");
			SimpleDateFormat sdf1    = new SimpleDateFormat("dd/MM/yyyy");
			DecimalFormat df		=	new DecimalFormat("0.00");
			Date 		date		=	new Date();
			Calendar	cal	 		=	Calendar.getInstance();
			cal.getTime();
			Random random = new Random();
			int random4Digits = random.nextInt(9000)+1000;
			try{
				session.beginTransaction();
				int sNo					=	0;
				String fromStore		=	"";
				String toStore			=	"";
				String reqBy			=	"";
				Date reqDate			=   null;
				Date issueDate			=   null;
				double netAmt			=	0.00;
				try{
					materialItemList = (ArrayList<MaterialTransferIssueItemTbl>) session.createQuery("from MaterialTransferIssueItemTbl m where m.materialTransferIssueHeaderTbl.materialTransferHeaderTbl.transferHeaderId=:ID").setParameter("ID", Long.parseLong(id)).list();
					for (int i = 0; i < materialItemList.size(); i++) {
						MaterialTransferIssueItemTbl stockItem = materialItemList.get(i);
						if(stockItem.getMaterialTransferItemTbl()!=null &&stockItem.getMaterialTransferItemTbl().getMaterialTransferHeaderTbl()!=null 
							 &&stockItem.getMaterialTransferItemTbl().getMaterialTransferHeaderTbl().getMasterFromStoreTblByFromSubStoreId()!=null &&
							   stockItem.getMaterialTransferItemTbl().getMaterialTransferHeaderTbl().getMasterFromStoreTblByFromSubStoreId().getStoreDesc()!=null)
						{
						   fromStore = stockItem.getMaterialTransferItemTbl().getMaterialTransferHeaderTbl().getMasterFromStoreTblByFromSubStoreId().getStoreDesc();
						}	
						if(stockItem.getMaterialTransferItemTbl()!=null && stockItem.getMaterialTransferItemTbl().getMaterialTransferHeaderTbl()!=null 
								 && stockItem.getMaterialTransferItemTbl().getMaterialTransferHeaderTbl().getMasterFromStoreTblByToSubStoreId()!=null &&
								   stockItem.getMaterialTransferItemTbl().getMaterialTransferHeaderTbl().getMasterFromStoreTblByToSubStoreId().getStoreDesc()!=null)
						{
						   toStore = stockItem.getMaterialTransferItemTbl().getMaterialTransferHeaderTbl().getMasterFromStoreTblByToSubStoreId().getStoreDesc();
						}	
						if(stockItem.getMaterialTransferItemTbl()!=null && stockItem.getMaterialTransferItemTbl().getMaterialTransferHeaderTbl()!=null && stockItem.getMaterialTransferItemTbl().getMaterialTransferHeaderTbl().getGeneratedBy()!=null)
						{
							reqBy = stockItem.getMaterialTransferItemTbl().getMaterialTransferHeaderTbl().getGeneratedBy();
						}
						if(stockItem.getMaterialTransferItemTbl()!=null && stockItem.getMaterialTransferItemTbl().getMaterialTransferHeaderTbl()!=null && stockItem.getMaterialTransferItemTbl().getMaterialTransferHeaderTbl().getGeneratedTime()!=null)
						{
							reqDate = stockItem.getMaterialTransferItemTbl().getMaterialTransferHeaderTbl().getGeneratedTime();
						}
						
						if(stockItem.getMaterialTransferIssueHeaderTbl()!=null && stockItem.getMaterialTransferIssueHeaderTbl().getGeneratedTime()!=null)
						{
							issueDate = stockItem.getMaterialTransferIssueHeaderTbl().getGeneratedTime();
						}
						if(stockItem.getRemarks()!=null)
						{
						}
						break;
					}
				}catch(Exception e){
						util.printStackTraceMessage(e);
						log.error(e);
				}finally{
					if(session.isOpen()){session.close();}
				}
				//pdf code
				com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
				String path 			=	request.getRealPath("/");
				String str 				=	 path;
				str 					=	 str+"/Prints/GoodsIssueOrder"+random4Digits+id+".pdf";
				PdfWriter.getInstance(document,new FileOutputStream(str));
				document.open();
				
				// logo and address by Rahiman 
			 float[] widthsH={1f};
       	        PdfPTable tableH = new PdfPTable(widthsH);
       	        tableH.getDefaultCell().setBorder(Rectangle.BOX);
       	        tableH.setWidthPercentage(105);
       	    	Image qrimgH;
       			qrimgH = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
       			qrimgH.scaleToFit(520, 720);
       			qrimgH.setAbsolutePosition(10, 500); 
       			qrimgH.setLeft(0f);
       			qrimgH.setAlignment(Image.ALIGN_LEFT);
       			PdfPCell n11HHImg = new PdfPCell();
       	    	n11HHImg.setBorder(PdfPCell.NO_BORDER);
       	    	n11HHImg.setFixedHeight(85f);
       	    	n11HHImg.addElement(qrimgH);
       	    	tableH.addCell(n11HHImg);
				
				Paragraph pa = new Paragraph(util.getHospitalFullName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
				pa.setAlignment(Element.ALIGN_CENTER);
				
				Paragraph pa1 = new Paragraph(util.getStreetAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				pa1.setAlignment(Element.ALIGN_CENTER);
				
				Paragraph pa11 = new Paragraph(util.getMainAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				pa11.setAlignment(Element.ALIGN_CENTER);
				
				Paragraph pa12 = new Paragraph(util.getCinNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				pa12.setAlignment(Element.ALIGN_CENTER);
				
				PdfPCell n1M1 	= 	new PdfPCell();
				n1M1.setBorder(PdfPCell.NO_BORDER);
				n1M1.addElement(pa);	
				n1M1.addElement(pa1);	
				n1M1.addElement(pa11);	
				n1M1.addElement(pa12);
				//tableH.addCell(n1M1);
				PdfPCell n11HHImg1 = new PdfPCell();
		    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
				tableH.addCell(n11HHImg1);
			    document.add(tableH);
			    
				Paragraph pForm3			=	new Paragraph("Goods Issue Note(GIN)" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
				pForm3.setAlignment(Paragraph.ALIGN_CENTER);
				document.add(pForm3);
				
				document.add(new Paragraph("\n"));
				
				float[] widths1={0.25f,0.55f,0.30f,0.55f};
				PdfPTable table1 = new PdfPTable(widths1);
				table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table1.setWidthPercentage(100);
				
				Paragraph a1 =	new Paragraph("GIN No" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.BOLD,Color.BLACK));
				Paragraph a2 =	new  Paragraph(": "+id,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
				Paragraph a3 =	new Paragraph("GIN Date " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.BOLD,Color.BLACK));
				Paragraph a4 = new Paragraph();
				if(reqDate!=null && !reqDate.equals("")){
					 a4=	new Paragraph(": "+sdf1.format(reqDate) ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
				}else{
					 a4=	new Paragraph(": " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
				}
				
				table1.addCell(a1);
				table1.addCell(a2);
				table1.addCell(a3);
				table1.addCell(a4);
				
				Paragraph a9 =	new Paragraph("Stock Point" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.BOLD,Color.BLACK));
				Paragraph a10 =	new Paragraph(": "+toStore ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
				Paragraph a11 =	new  Paragraph("To Department",FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.BOLD,Color.BLACK));
				Paragraph a12 =	new  Paragraph(": "+fromStore,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
				table1.addCell(a9);
				table1.addCell(a10);
				table1.addCell(a11);
				table1.addCell(a12);
				

				Paragraph a13 =	new Paragraph("Requested By" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.BOLD,Color.BLACK));
				Paragraph a14 =	new Paragraph(": "+reqBy ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
				Paragraph a15 =	new  Paragraph("Requested Date",FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.BOLD,Color.BLACK));
				//Paragraph a16 =	new  Paragraph(": "+sdf.format(reqDate),FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
				Paragraph a16 = new Paragraph();
				if(reqDate!=null && !reqDate.equals("")){
					a16=	new Paragraph(": "+sdf1.format(reqDate) ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
				}else{
					a16=	new Paragraph(": " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
				}
				table1.addCell(a13);
				table1.addCell(a14);
				table1.addCell(a15);
				table1.addCell(a16);
				
				Paragraph a5 =	new Paragraph("Status" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.BOLD,Color.BLACK));
				Paragraph a6 =	new Paragraph(": Not Approverd" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
				Paragraph a7 =	new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.BOLD,Color.BLACK));
				Paragraph a8 =	new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
				table1.addCell(a5);
				table1.addCell(a6);
				table1.addCell(a7);
				table1.addCell(a8);
				
				document.add(table1);
				document.add(new Paragraph("\n"));
				PdfPTable table2	=	null;
				float[] widths11={0.20f,0.90f,0.50f,0.50f,0.50f,0.50f,0.50f,0.50f};
				table2 = new PdfPTable(widths11);
				table2.setWidthPercentage(100);
				
				PdfPCell  b1 = new PdfPCell(new Paragraph("S.No" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
				PdfPCell  b2 = new PdfPCell(new Paragraph("Item Desc" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
				PdfPCell  b3 = new PdfPCell(new Paragraph("Req Qty" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
				PdfPCell  b31 = new PdfPCell(new Paragraph("Issued Qty" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
				PdfPCell  b4 = new PdfPCell(new Paragraph("Batch No" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
				PdfPCell  b5 = new PdfPCell(new Paragraph("Exp Date" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
				PdfPCell  b6 = new PdfPCell(new Paragraph("Sale Rate" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
				PdfPCell  b7 = new PdfPCell(new Paragraph("Sale Value" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			
				b1.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				b2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				b3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				b31.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				b4.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				b5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				b6.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				b7.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			
				table2.addCell(b1);
				table2.addCell(b2);
				table2.addCell(b3);
				table2.addCell(b31);
				table2.addCell(b4);
				table2.addCell(b5);
				table2.addCell(b6);
				table2.addCell(b7);
					
				
				
				if(materialItemList!=null && materialItemList.size()>0){
					for (int i = 0; i < materialItemList.size(); i++) {
						String itemDesc			=	"";
						Long qty				=	0L;
						Long issuedQty			=	0L;
						String batchNo 			=	"";
						Date expiryDate			=	null;
						Double mrp				=	0.00;
						Double saleValue		=	0.00;
						
						MaterialTransferIssueItemTbl stockItem = materialItemList.get(i);
						sNo = sNo+1;
						PdfPCell  e10 = new PdfPCell(new Paragraph(""+sNo ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						
						//material description
						if(stockItem.getMaterialDesc()!=null && !stockItem.getMaterialDesc().equals("")){
							itemDesc	 	=	stockItem.getMaterialDesc();
					    }
						PdfPCell  e11 = new PdfPCell(new Paragraph(""+itemDesc ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
						
						//Requested Quantity
						if(stockItem.getMaterialTransferItemTbl()!=null && stockItem.getMaterialTransferItemTbl().getQty()!=null){
							qty = stockItem.getMaterialTransferItemTbl().getQty();
						}
						PdfPCell  e12 = new PdfPCell(new Paragraph(""+qty ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
						//Issued Quantity
						if(stockItem.getIssuedQty()!=null){
							issuedQty = stockItem.getIssuedQty();
						}
						PdfPCell  e123 = new PdfPCell(new Paragraph(""+issuedQty ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
						
						
						//batchno
						if(stockItem.getBatchNo()!=null && !stockItem.getBatchNo().equals("")){
						 	batchNo	 	=	stockItem.getBatchNo();
						}
						PdfPCell  e13 = new PdfPCell(new Paragraph(""+batchNo ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
					
						//expiry date	
						if(stockItem.getExpiryDate()!=null){
						   	expiryDate			=	stockItem.getExpiryDate();
						}
					    PdfPCell  e14 = new PdfPCell(new Paragraph(""+sdf1.format(expiryDate) ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
					 
					     //sale rate(Mrp)
						 if(stockItem.getMrp()!=null){
						    	mrp	=	stockItem.getMrp();
						 }
						 PdfPCell  e15 = new PdfPCell(new Paragraph(""+mrp ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
					
					    
					    //sale value
					   
					    if(mrp!=null && issuedQty !=null){
					    	saleValue =	issuedQty*mrp;
						}
					    PdfPCell  e16 = new PdfPCell(new Paragraph(""+df.format(saleValue) ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
					
					    e10.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					    e11.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						e12.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						e123.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						e13.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						e14.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						e15.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						e16.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						e10.disableBorderSide(Rectangle.BOX);
						e11.disableBorderSide(Rectangle.BOX);
						e12.disableBorderSide(Rectangle.BOX);
						e123.disableBorderSide(Rectangle.BOX);
						e13.disableBorderSide(Rectangle.BOX);
						e14.disableBorderSide(Rectangle.BOX);
						e15.disableBorderSide(Rectangle.BOX);
						e16.disableBorderSide(Rectangle.BOX);
						
						table2.addCell(e10);
						table2.addCell(e11);
						table2.addCell(e12);
						table2.addCell(e123);
						table2.addCell(e13);
						table2.addCell(e14);
						table2.addCell(e15);
						table2.addCell(e16);
						netAmt = netAmt + saleValue;
					}
				}
				
				document.add(table2);
				document.add(new Paragraph("__________________________________________________________________________"));
				document.add(new Paragraph("\n"));
			
				float[] widths12 = {0.20f,0.90f,0.50f,0.50f,0.50f,0.80f,0.50f};
				PdfPTable table3 = new PdfPTable(widths12);        
				table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table3.setWidthPercentage(100);
				PdfPCell  m1  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				PdfPCell  m2  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				PdfPCell  m3  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				PdfPCell  m4  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				PdfPCell  m5  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				PdfPCell  m6  =new PdfPCell(new Paragraph("Total Sale value(Rs)",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
				PdfPCell  m7  =new PdfPCell(new Paragraph(""+df.format(netAmt),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
				m1.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				m6.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				m7.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				m1.disableBorderSide(Rectangle.BOX);
				m2.disableBorderSide(Rectangle.BOX);
				m3.disableBorderSide(Rectangle.BOX);
				m4.disableBorderSide(Rectangle.BOX);
				m5.disableBorderSide(Rectangle.BOX);
				m6.disableBorderSide(Rectangle.BOX);
				m7.disableBorderSide(Rectangle.BOX);
				table3.addCell(m1);
				table3.addCell(m2);
				table3.addCell(m3);
				table3.addCell(m4);
				table3.addCell(m5);
				table3.addCell(m6);
				table3.addCell(m7);
				document.add(table3);
				
				//document.add(new Paragraph("\n"));
				document.add(new Paragraph("\n"));
				
				float[] widthsDR112={0.40f};
				PdfPTable table212 = new PdfPTable(widthsDR112);
				table212.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table212.setWidthPercentage(100);
				Paragraph r11 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
				Paragraph r21 =new  Paragraph("Print Date & Time : "+sdf.format(issueDate),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
				Paragraph r31 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
				table212.addCell(r11);
				table212.addCell(r21);
				table212.addCell(r31);
				document.add(table212);
				
				document.add(new Paragraph("\n"));
				float[] widthsDR12={0.07f,0.13f,0.07f,0.15f};
				PdfPTable table22 = new PdfPTable(widthsDR12);
				table22.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table22.setWidthPercentage(100);
				
				if(materialItemList!=null && materialItemList.size()>0){
					HttpSession session1 = request.getSession(false);
					UserProfilesTbl user = null;
					if (session1 != null) {
					    user = (UserProfilesTbl) session1.getAttribute("LoginDetails");
					}
					String Emp = "";
					if (user != null && user.getEmpDetailsTbl() != null && user.getEmpDetailsTbl().getEmpCode() != null) {
					    Emp = user.getEmpDetailsTbl().getEmpCode();
					} else {
					    Emp = "";
					}
				Paragraph r1 =new  Paragraph("Issued By:",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
				Paragraph r2 = new Paragraph(""+Emp,FontFactory.getFont(FontFactory.TIMES_ROMAN, 10, Font.NORMAL, Color.BLACK));
				Paragraph r3 =new  Paragraph("Received By:",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
				Paragraph r4 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
				table22.addCell(r1);
				table22.addCell(r2);
				table22.addCell(r3);
				table22.addCell(r4);
				document.add(table22);
				}else{
				Paragraph r1 =new  Paragraph("Issued By:",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
				Paragraph r2 = new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN, 10, Font.NORMAL, Color.BLACK));
				Paragraph r3 =new  Paragraph("Received By:",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
				Paragraph r4 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
				table22.addCell(r1);
				table22.addCell(r2);
				table22.addCell(r3);
				table22.addCell(r4);
				document.add(table22);
				}
				document.close();
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
			}finally{
				if(session.isOpen()){
					materialItemList.clear();
					session.close();
				}
			}
			return random4Digits+id;
		}
		public String disApproveStoreToStoreTransfer(String storeId,String transferHeaderId,ArrayList list){
			String transferStr =	"";
			Session session = HibernateUtil.getSessionFactory().openSession();
			SimpleDateFormat dateFormatter	=	new SimpleDateFormat("yyyy-MM-dd");
			try{
				session.beginTransaction();
				for(int i=0;i<list.size();i++){
		        	MaterialTransferIssueItemTbl bean = (MaterialTransferIssueItemTbl)list.get(i);
		        	InventoryBatchTbl inv = (InventoryBatchTbl)session.createQuery("from InventoryBatchTbl inv where inv.msMatServiceHeaderSpTbl.materialServiceSpId='"+bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()+"' and inv.batchNo='"+bean.getBatchNo()+"' and inv.masterStoreTbl.storeId='"+storeId+"' and date(inv.expDate)='"+dateFormatter.format(bean.getExpiryDate())+"' ").setMaxResults(1).uniqueResult();
		        	if(inv!=null){
		        		inv.setQuantity(inv.getQuantity()+bean.getIssuedQty().intValue());
		        	}
		        	session.update(inv);
		        	session.update(bean);
		        }
				Long totalOrderedQty = (Long)session.createQuery("select sum(qty) from MaterialTransferItemTbl where materialTransferHeaderTbl.transferHeaderId="+transferHeaderId+" ").uniqueResult();
				Long totalDisapprovedQty = (Long)session.createQuery("select sum(issuedQty) from MaterialTransferIssueItemTbl where materialTransferItemTbl.materialTransferHeaderTbl.transferHeaderId="+transferHeaderId+" and disApproveFlag=1 ").uniqueResult();
				if(totalOrderedQty!=null && totalOrderedQty>0 && totalDisapprovedQty!=null && totalDisapprovedQty>0){
					if(totalOrderedQty.intValue() == totalDisapprovedQty.intValue()){
						session.createQuery("update MaterialTransferHeaderTbl set tostoreStatus='DisApproved' where transferHeaderId="+transferHeaderId+" ").executeUpdate();
					}
				}
				session.getTransaction().commit();
				transferStr	=	"Success";
		    }catch(Exception e){
		    	transferStr	=	"Failure";
		    	util.printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}finally {
				   if(session.isOpen()){
					   session.close();
				   }
				}
			return transferStr;
		}
		public Object getObjectWithTwoConditions(String tblName,String columnName,String id,String columntwo ,String lId){
			Object obj					=	null;
			boolean firstClause 		= 	true;
			Session session 			= 	HibernateUtil.getSessionFactory().openSession();
			try {
				session.beginTransaction();
				StringBuffer queryBuf  	= 	new StringBuffer(" from "+tblName+" ");
				if(columnName!=null && !columnName.equals("") && id != null &&  !id.equals("")){
					queryBuf.append(" where "+columnName+"='"+id+"'");
				    firstClause 		= 	false;
				}
				if(columntwo !=null && !columntwo.equals("") && lId!=null){
					queryBuf.append(firstClause ? " where " : " and ");
					queryBuf.append(" "+columntwo+"='"+lId+"'");
					firstClause 		= 	false;
				}
				if((id != null &&  !id.equals("")) || (lId != null &&  !lId.equals("")) ){
					String hqlQuery 		= 	queryBuf.toString();
					obj						=	new Object();
					obj 					= 	session.createQuery(hqlQuery).uniqueResult();	
				}
				session.getTransaction().commit();
			} catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}finally{
				if(session.isOpen()){
					session.close();
				}
			}
			return obj;
		}
		public String issueIndentForStoreToStoreTransfer(ArrayList<MaterialTransferItemTbl> itemList,ArrayList<MaterialTransferIssueItemTbl> issueItemList,MaterialTransferIssueHeaderTbl issueHdrBean,MaterialTransferHeaderTbl trnsfrHdrBean,String storeId){
			SimpleDateFormat dateFormatter	=	new SimpleDateFormat("yyyy-MM-dd");
			ArrayList<String> nonUpdatedList = new ArrayList<String>();
			String indentClearenceNo =	"";
			Session session = null;
			try{
				session = HibernateUtil.getSessionFactory().openSession();
				session.beginTransaction();
				
				if(issueHdrBean.getTransferIssueHeaderId()==null){
					util.save(issueHdrBean);
				}else{
					util.update(issueHdrBean);
				}
				for(int i=0;i<issueItemList.size();i++){
					MaterialTransferIssueItemTbl bean	=	(MaterialTransferIssueItemTbl)issueItemList.get(i);
					bean.setMaterialTransferIssueHeaderTbl(issueHdrBean);
					InventoryBatchTbl inv = (InventoryBatchTbl)session.createQuery("from InventoryBatchTbl inv where inv.msMatServiceHeaderSpTbl.materialServiceSpId='"+bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()+"' and inv.batchNo='"+bean.getBatchNo()+"' and inv.masterStoreTbl.storeId='"+storeId+"' and date(inv.expDate)='"+dateFormatter.format(bean.getExpiryDate())+"' ").setMaxResults(1).uniqueResult();
		        	if(inv!=null && inv.getQuantity()>=bean.getIssuedQty()){
		        		inv.setQuantity(inv.getQuantity()-bean.getIssuedQty().intValue());
		        		util.update(inv);
		        		util.save(bean);
		        	}else{
		        		nonUpdatedList.add(bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId());
		        	}
				}
				for(int i=0;i<itemList.size();i++){
					MaterialTransferItemTbl bean	=	(MaterialTransferItemTbl)itemList.get(i);
					if(nonUpdatedList.contains(bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId())){
						//We are not updating material item if qty is not updated for that material in inventory.
					}else{
						util.update(bean);
					}
				}
				//Updating status in Header table
				if(trnsfrHdrBean!=null ){
					Long totalOrderedQty = 0l;
					Long totalIssuedQty = 0l;
					totalOrderedQty = (Long)session.createQuery("select sum(s.qty) from MaterialTransferItemTbl s where s.materialTransferHeaderTbl.transferHeaderId="+trnsfrHdrBean.getTransferHeaderId()+" ").uniqueResult();
					totalIssuedQty = (Long)session.createQuery("select sum(s.issuedQty) from MaterialTransferIssueItemTbl s where s.materialTransferIssueHeaderTbl.materialTransferHeaderTbl.transferHeaderId="+trnsfrHdrBean.getTransferHeaderId()+" ").uniqueResult();
					if(totalOrderedQty!=null && totalIssuedQty!=null){
						if(totalOrderedQty.longValue() == totalIssuedQty.longValue()){
							trnsfrHdrBean.setStatus("Issued");
						}else if(totalOrderedQty>totalIssuedQty){
							trnsfrHdrBean.setStatus("Partial Issued");
						}
						String toStoreStatus	=	trnsfrHdrBean.getTostoreStatus().trim();
						if(toStoreStatus.equalsIgnoreCase("pending")){
							trnsfrHdrBean.setTostoreStatus("intrasit");
						}
						util.update(trnsfrHdrBean);
					}
				}
				
				session.getTransaction().commit();
		        indentClearenceNo	=	"Success";
		    }catch(Exception e){
		    	indentClearenceNo	=	"Failure";
		    	util.printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}finally{
				if(session!=null && session.isOpen()){
					session.close();
				}
			}
			return indentClearenceNo;
		}
		
		public String acknowledgeIndentForStoreToStoreTransfer(ArrayList<MaterialTransferIssueItemTbl> issueItemList,MaterialTransferIssueHeaderTbl issueHdrBean,String genBy,Date genDate,String storeId,int serviceEntityId,int locationId,HttpServletRequest request){
			SimpleDateFormat dateFormatter	=	new SimpleDateFormat("yyyy-MM-dd");
			String indentClearenceNo =	"";
			Session session = null;
			String id = "";
			boolean documentFlag = true;
			InventoryBatchTbl invBatchTbl = null;
			MasterLocationTbl locationTbl = null;
			MasterStoreTbl storeTbl = null;
			MsMatServiceHeaderSpTbl msmatTbl = null;
			MasterUomTbl uomTbl = null;
			try{
				session = HibernateUtil.getSessionFactory().openSession();
				session.beginTransaction();
				
				for(int i=0;i<issueItemList.size();i++){
					MaterialTransferIssueItemTbl bean	=	(MaterialTransferIssueItemTbl)issueItemList.get(i);
					//from InventoryBatchTbl inv where inv.msMatServiceHeaderSpTbl.materialServiceSpId='"+bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()+"' and inv.batchNo='"+bean.getBatchNo()+"' and inv.masterLocationTbl.locationId='"+locationId+"' and inv.masterStoreTbl.storeId='"+storeId+"' and trunc(inv.expDate)='"+dateFormatter.format(bean.getExpiryDate())+"' ").setMaxResults(1).uniqueResult();
					InventoryBatchTbl inv = (InventoryBatchTbl)session.createQuery("from InventoryBatchTbl inv where inv.msMatServiceHeaderSpTbl.materialServiceSpId='"+bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()+"' and inv.batchNo='"+bean.getBatchNo()+"' and inv.masterLocationTbl.locationId='"+locationId+"'   and inv.masterStoreTbl.storeId='"+storeId+"' and date(inv.expDate)='"+dateFormatter.format(bean.getExpiryDate())+"' ").setMaxResults(1).uniqueResult();
		        	if(inv!=null){
		        		inv.setQuantity(inv.getQuantity()+bean.getApprovedQty().intValue());
		        		session.update(inv);
		        		session.update(bean);
		        	}else{
		        		if(documentFlag){
		        			UtilityDAO utilDao = UtilityDAO.getInstance();
		        			int year = Calendar.getInstance().get(Calendar.YEAR);
		        			id = utilDao.getCurrentRunningAndUpdateNumberGrnOthers(2532,year,serviceEntityId,""); //2532 -- GDIN
		        			documentFlag = false;
		        			
		        			storeTbl	=	new MasterStoreTbl();
		        			storeTbl.setStoreId(Integer.parseInt(storeId));
		        		}
	        			invBatchTbl	= 	new InventoryBatchTbl();
	        			invBatchTbl.setMaterialDocumentId(id);
	        			invBatchTbl.setBatchNo(bean.getBatchNo());
	        			invBatchTbl.setProductionDate(bean.getMfgDate());
	        			invBatchTbl.setQuantity(Integer.parseInt(bean.getApprovedQty().toString()));
	        			invBatchTbl.setExpDate(bean.getExpiryDate());
	        			invBatchTbl.setIssueQuantity(0);
	        			locationTbl	=	new MasterLocationTbl();
	        			locationTbl.setLocationId(locationId);
	        			invBatchTbl.setMasterLocationTbl(locationTbl);
	        			invBatchTbl.setMasterStoreTbl(storeTbl);
	        			if(bean.getMsMatServiceHeaderSpTbl()!=null){
		        			msmatTbl	=	new MsMatServiceHeaderSpTbl();
		        			msmatTbl.setMaterialServiceSpId(bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId());
	        			}
	        			invBatchTbl.setMsMatServiceHeaderSpTbl(msmatTbl);
	        			if(bean.getExpiryDate()!=null){
	        				invBatchTbl.setExpDate(bean.getExpiryDate());
	        			}
	        			invBatchTbl.setMrp(bean.getMrp());
	        			uomTbl	=	new MasterUomTbl();
	        			uomTbl.setUomId(Integer.parseInt(bean.getMasterUomTbl().getUomId().toString().trim()));
	        			invBatchTbl.setMasterUomTbl(uomTbl);
	        			invBatchTbl.setGeneratedBy(genBy);
	        			invBatchTbl.setGeneratedDate(genDate);
	        			invBatchTbl.setProductionDate(genDate);
	        			invBatchTbl.setGeneratedTime(genDate);
	        			invBatchTbl.setIsSale((byte)1);
	        			
	        			session.save(invBatchTbl);
	        			session.update(bean);
		        	}
				}
				if(issueHdrBean!=null && issueHdrBean.getMaterialTransferHeaderTbl()!=null){
					MaterialTransferHeaderTbl header =  issueHdrBean.getMaterialTransferHeaderTbl();
					Long totalOrderedQty = 0l;
					Long totalAcknowledgedQty = 0l;
					totalOrderedQty = (Long)session.createQuery("select sum(s.qty) from MaterialTransferItemTbl s where s.materialTransferHeaderTbl.transferHeaderId="+issueHdrBean.getMaterialTransferHeaderTbl().getTransferHeaderId()+" ").uniqueResult();
					totalAcknowledgedQty = (Long)session.createQuery("select sum(s.approvedQty) from MaterialTransferIssueItemTbl s where s.materialTransferIssueHeaderTbl.materialTransferHeaderTbl.transferHeaderId="+issueHdrBean.getMaterialTransferHeaderTbl().getTransferHeaderId()+" ").uniqueResult();
					if(totalOrderedQty!=null && totalAcknowledgedQty!=null){
						if(totalAcknowledgedQty.longValue() == totalOrderedQty.longValue()){
							header.setTostoreStatus("Acknowledged");
						}else if(totalOrderedQty>totalAcknowledgedQty){
							header.setTostoreStatus("Partial Acknowledged");
						}
						session.update(header);
					}
				}
				session.getTransaction().commit();
		        indentClearenceNo	=	"success";
		    }catch(Exception e){
		    	indentClearenceNo	=	"Failure";
		    	util.printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}finally{
				if(session!=null && session.isOpen()){
					session.close();
				}
			}
			return indentClearenceNo;
		}
		public String saveReturnStoreToStore(MaterialTransferReturnHeaderTbl bean,ArrayList<MaterialTransferReturnItemTbl> returnItemList){
			Session session = null;
			String id = "";
			try{
				session = HibernateUtil.getSessionFactory().openSession();
				session.beginTransaction();
				if(bean!=null && returnItemList!=null){
					session.save(bean);
					id = bean.getTransferReturnHeaderId().toString();
					for (MaterialTransferReturnItemTbl returnItem : returnItemList) {
						returnItem.setMaterialTransferReturnHeaderTbl(bean);
						session.save(returnItem);
						if(returnItem.getTransferReturnItemId() != null && !returnItem.getTransferReturnItemId().equals("")) {
							id = id + "#" + returnItem.getTransferReturnItemId();
						}
					}
				}
				session.getTransaction().commit();
		    }catch(Exception e){
		    	util.printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}finally{
				if(session!=null && session.isOpen()){
					session.close();
				}
			}
			return id;
		}
		public String printForMaterialReturn(String id,HttpServletRequest request){
			Session session  = HibernateUtil.getSessionFactory().openSession();
			String EmpCode    =   "";
			HttpSession userSession			=	request.getSession(false);
			UserProfilesTbl user		=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
			String genBy				=	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null){
				genBy =	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			if(user!=null){
				EmpCode=user.getEmpDetailsTbl().getEmpCode();
			}
			ArrayList<MaterialTransferReturnItemTbl> returnItemList = null;
			SimpleDateFormat sdf    = 	new SimpleDateFormat("dd/MM/yyyy HH:mm");
			SimpleDateFormat sdf1   = 	new SimpleDateFormat("dd/MM/yyyy");
			Date genDate			=	new Date(System.currentTimeMillis());
			try{
				session.beginTransaction();
				returnItemList = (ArrayList<MaterialTransferReturnItemTbl>) session.createQuery("from MaterialTransferReturnItemTbl m where m.materialTransferReturnHeaderTbl.transferReturnHeaderId=:ID").setParameter("ID", Long.parseLong(id)).list();
				session.getTransaction().commit();
				if(returnItemList!=null && returnItemList.size()>0){
					String fromStore = "";
					String toStore = "";
					String status = "";
					String requestedBy = "";
					String approvedBy = "";
					Date returnDate = null;
					for (MaterialTransferReturnItemTbl bean : returnItemList) {
						if(bean.getMaterialTransferReturnHeaderTbl()!=null){
							if(bean.getMaterialTransferReturnHeaderTbl().getMasterStoreTblByFromStoreId()!=null){
								fromStore = bean.getMaterialTransferReturnHeaderTbl().getMasterStoreTblByFromStoreId().getStoreDesc();
							}
							if(bean.getMaterialTransferReturnHeaderTbl().getMasterStoreTblByToStoreId()!=null){
								toStore = bean.getMaterialTransferReturnHeaderTbl().getMasterStoreTblByToStoreId().getStoreDesc();
							}
							if(bean.getMaterialTransferReturnHeaderTbl().getStatus()!=null){
								status = bean.getMaterialTransferReturnHeaderTbl().getStatus();
							}
							if(bean.getMaterialTransferReturnHeaderTbl().getGeneratedBy()!=null){
								requestedBy = bean.getMaterialTransferReturnHeaderTbl().getGeneratedBy();
							}
							returnDate = bean.getMaterialTransferReturnHeaderTbl().getGeneratedDate();
							if(bean.getApprovedBy()!=null){
								approvedBy = bean.getApprovedBy();
							}
						}
						break;
					}
					//pdf code
					com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
					String path 			=	request.getRealPath("/");
					String str 				=	 path;
					str 					=	 str+"/Prints/MaterialTransferReturn"+id+".pdf";
					PdfWriter.getInstance(document,new FileOutputStream(str));
					document.open();
					
					// logo and address by Rahiman 
			 float[] widthsH={1f};
       	        PdfPTable tableH = new PdfPTable(widthsH);
       	        tableH.getDefaultCell().setBorder(Rectangle.BOX);
       	        tableH.setWidthPercentage(105);
       	    	Image qrimgH;
       			qrimgH = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
       			qrimgH.scaleToFit(520, 720);
       			qrimgH.setAbsolutePosition(10, 500); 
       			qrimgH.setLeft(0f);
       			qrimgH.setAlignment(Image.ALIGN_LEFT);
       			PdfPCell n11HHImg = new PdfPCell();
       	    	n11HHImg.setBorder(PdfPCell.NO_BORDER);
       	    	n11HHImg.setFixedHeight(85f);
       	    	n11HHImg.addElement(qrimgH);
       	    	tableH.addCell(n11HHImg);
					
					Paragraph pa = new Paragraph(util.getHospitalFullName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
					pa.setAlignment(Element.ALIGN_CENTER);
					
					Paragraph pa1 = new Paragraph(util.getStreetAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
					pa1.setAlignment(Element.ALIGN_CENTER);
					
					Paragraph pa11 = new Paragraph(util.getMainAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
					pa11.setAlignment(Element.ALIGN_CENTER);
					
					Paragraph pa12 = new Paragraph(util.getCinNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
					pa12.setAlignment(Element.ALIGN_CENTER);
					
					PdfPCell n1M1 	= 	new PdfPCell();
					n1M1.setBorder(PdfPCell.NO_BORDER);
					n1M1.addElement(pa);	
					n1M1.addElement(pa1);	
					n1M1.addElement(pa11);	
					n1M1.addElement(pa12);
					//tableH.addCell(n1M1);
					PdfPCell n11HHImg1 = new PdfPCell();
			    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
					tableH.addCell(n11HHImg1);
				    document.add(tableH);
				    
					Paragraph pForm3			=	new Paragraph("Departmental Return" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
					pForm3.setAlignment(Paragraph.ALIGN_CENTER);
					document.add(pForm3);
					
					document.add(new Paragraph("\n"));
					
					float[] widths1={0.30f,0.55f,0.30f,0.55f};
					PdfPTable table1 = new PdfPTable(widths1);
					table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					table1.setWidthPercentage(100);
					
					Paragraph a1 =	new Paragraph("Return No" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.BOLD,Color.BLACK));
					Paragraph a2 =	new  Paragraph(": "+id,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
					Paragraph a3 =	new Paragraph("Return Date " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.BOLD,Color.BLACK));
					Paragraph a4=	new Paragraph(": "+sdf1.format(returnDate) ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
					table1.addCell(a1);
					table1.addCell(a2);
					table1.addCell(a3);
					table1.addCell(a4);
					
					Paragraph a9 =	new Paragraph("Requested Store" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.BOLD,Color.BLACK));
					Paragraph a10 =	new Paragraph(": "+fromStore ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
					Paragraph a11 =	new  Paragraph("Approved Store",FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.BOLD,Color.BLACK));
					Paragraph a12 =	new  Paragraph(": "+toStore,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
					table1.addCell(a9);
					table1.addCell(a10);
					table1.addCell(a11);
					table1.addCell(a12);
					

					Paragraph a13 =	new Paragraph("Requested By" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.BOLD,Color.BLACK));
					Paragraph a14 =	new Paragraph(": "+requestedBy ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
					Paragraph a15 =	new  Paragraph("Approved By",FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.BOLD,Color.BLACK));
					Paragraph a16 =	new  Paragraph(": "+approvedBy,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
					table1.addCell(a13);
					table1.addCell(a14);
					table1.addCell(a15);
					table1.addCell(a16);
					
					Paragraph a5 =	new Paragraph("Status" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.BOLD,Color.BLACK));
					Paragraph a6 =	new Paragraph(": "+status ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
					Paragraph a7 =	new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.BOLD,Color.BLACK));
					Paragraph a8 =	new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
					table1.addCell(a5);
					table1.addCell(a6);
					table1.addCell(a7);
					table1.addCell(a8);
					
					document.add(table1);
					document.add(new Paragraph("\n"));
					PdfPTable table2	=	null;
					float[] widths11={0.20f,0.90f,0.50f,0.50f,0.50f,0.50f};
					table2 = new PdfPTable(widths11);
					table2.setWidthPercentage(100);
					
					PdfPCell  b1 = new PdfPCell(new Paragraph("S.No" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
					PdfPCell  b2 = new PdfPCell(new Paragraph("Item Desc" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
					PdfPCell  b3 = new PdfPCell(new Paragraph("Issued Qty" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
					PdfPCell  b31 = new PdfPCell(new Paragraph("Returned Qty" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
					PdfPCell  b4 = new PdfPCell(new Paragraph("Batch No" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
					PdfPCell  b5 = new PdfPCell(new Paragraph("Exp Date" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
				
					b1.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					b2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					b3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					b31.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					b4.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					b5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				
					table2.addCell(b1);
					table2.addCell(b2);
					table2.addCell(b3);
					table2.addCell(b31);
					table2.addCell(b4);
					table2.addCell(b5);
					
					int i=1;
					for (MaterialTransferReturnItemTbl returnItem : returnItemList) {
						PdfPCell  e10 = new PdfPCell(new Paragraph(""+i ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						PdfPCell  e11 = null;
						if(returnItem.getMsMatServiceHeaderSpTbl()!=null){
							e11 = new PdfPCell(new Paragraph(""+returnItem.getMsMatServiceHeaderSpTbl().getMaterialDesc() ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
						}
						PdfPCell  e12 = null;
						if(returnItem.getMaterialTransferIssueItemTbl()!=null){
							e12 = new PdfPCell(new Paragraph(""+returnItem.getMaterialTransferIssueItemTbl().getIssuedQty() ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
						}
						PdfPCell  e123 = null;
						if(returnItem.getReturnApprovalQty()!=null && returnItem.getReturnApprovalQty()>0){
							e123 = new PdfPCell(new Paragraph(""+returnItem.getReturnApprovalQty() ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
						}else if(returnItem.getReturnRequestQty()!=null){
							e123 = new PdfPCell(new Paragraph(""+returnItem.getReturnRequestQty() ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
						}else {
							e123 = new PdfPCell(new Paragraph("" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
							
						}
						PdfPCell  e13 = null;
						if(returnItem.getMaterialTransferIssueItemTbl()!=null && returnItem.getMaterialTransferIssueItemTbl().getBatchNo()!=null){
							e13 = new PdfPCell(new Paragraph(""+returnItem.getMaterialTransferIssueItemTbl().getBatchNo() ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
						}
						PdfPCell  e14 = null;
						if(returnItem.getMaterialTransferIssueItemTbl()!=null && returnItem.getMaterialTransferIssueItemTbl().getExpiryDate()!=null){
							e14 = new PdfPCell(new Paragraph(""+sdf1.format(returnItem.getMaterialTransferIssueItemTbl().getExpiryDate()) ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
						}
						i++;
						e10.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					    e11.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						e12.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						e123.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						e13.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						e14.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						e10.disableBorderSide(Rectangle.BOX);
						e11.disableBorderSide(Rectangle.BOX);
						e12.disableBorderSide(Rectangle.BOX);
						e123.disableBorderSide(Rectangle.BOX);
						e13.disableBorderSide(Rectangle.BOX);
						e14.disableBorderSide(Rectangle.BOX);
						
						table2.addCell(e10);
						table2.addCell(e11);
						table2.addCell(e12);
						table2.addCell(e123);
						table2.addCell(e13);
						table2.addCell(e14);
					}
					
					document.add(table2);
					document.add(new Paragraph("__________________________________________________________________________"));
					document.add(new Paragraph("\n"));
					
					float[] widthsDR12={0.50f,0.50f};
					PdfPTable table22 = new PdfPTable(widthsDR12);
					table22.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					table22.setWidthPercentage(100);
					Paragraph r1 =new  Paragraph("Print Date : "+sdf.format(genDate),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
					Paragraph r2 =new  Paragraph("Printed By : "+EmpCode,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
					r2.setAlignment(Paragraph.ALIGN_RIGHT);
					table22.addCell(r1);
					table22.addCell(r2);
					document.add(table22);
					document.close();
				}
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
			}finally{
				if(session.isOpen()){
					returnItemList.clear();
					session.close();
				}
			}
			return id;
		}
		public EntityWithPageCount searchReturnStoreToStore(Date fromDate,Date toDate,String status,Integer loginUserStoreCode) {
			SimpleDateFormat sdf				=	new SimpleDateFormat(util.getDateFormat());
			//List<Object[]> screeningList		= 	null;
			Collection<Object[]> screeningList	=	new ArrayList<Object[]>();
			Date   tDate 						= 	null;
			int listSize						=	0;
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
				/*StringBuffer queryBuf  			= 	new StringBuffer("select i.transferReturnHeaderId,i.masterStoreTblByFromStoreId.storeDesc," +
						"i.masterStoreTblByToStoreId.storeDesc,i.status,i.generatedBy,i.generatedDate from MaterialTransferReturnHeaderTbl i  ");
				if(loginUserStoreCode!=null){//Dont want to show the records to users who are not belongs to any store
					queryBuf.append(Clause ? " where " : " and ");
					queryBuf.append(" i.masterStoreTblByToStoreId.storeId="+loginUserStoreCode+" ");
					Clause = false;
				}
				if(status!=null && !status.equals("")){
					queryBuf.append(Clause ? " where " : " and ");
					queryBuf.append(" i.status='"+status+"' ");
					Clause = false;
				}
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					queryBuf.append(Clause ? " where " : " and ");
					queryBuf.append("  date(i.generatedDate) >= '"+sdf.format(fromDate)+"' and   date(i.generatedDate) <= '"+sdf.format(tDate)+"'");
					Clause = false;
				}else{
					queryBuf.append(Clause ? " where " : " and ");
					queryBuf.append("  date(i.generatedDate) >= '"+util.getCurrentServerDate()+"'");
					Clause = false;
				}
				
				
				if(searchString!=null && !searchString.equals("")){
					queryBuf.append(Clause ? " where " : " and ");
					queryBuf.append("  (  (UPPER(i.masterStoreTblByFromStoreId.storeDesc) like '%"+searchString+"%') or (UPPER(i.masterStoreTblByToStoreId.storeDesc) like '%"+searchString+"%') or (UPPER(i.status) like '%"+searchString+"%') or  (UPPER(i.generatedBy) like '%"+searchString+"%') )");
				    Clause = false ; 
				}
			
				switch(sortColumn) {
					case 0:
						String sortD=sortDirection.equals("asc") ? "desc" : "asc";
						queryBuf.append(" order by i.transferReturnHeaderId "+sortD+"");
						break;	
						
					case 1:
						queryBuf.append(" order by i.masterStoreTblByFromStoreId.storeDesc "+sortDirection+"");
						break;
					case 2:
						queryBuf.append(" order by i.masterStoreTblByToStoreId.storeDesc "+sortDirection+"");
						break;
					case 3:
						queryBuf.append(" order by i.status "+sortDirection+"");
						break;
					case 4:
						queryBuf.append(" order by i.generatedBy "+sortDirection+"");
						break;
					case 5:
						queryBuf.append(" order by i.generatedDate"+sortDirection+"");
						break;						
						
				}                                                    
				StringBuffer queryBuf1  		= 	new StringBuffer("select count(i.transferReturnHeaderId)  from MaterialTransferReturnHeaderTbl  i   " );	
				if(loginUserStoreCode>0){
					queryBuf1.append(countClause ? " where " : " and ");
					queryBuf1.append(" i.masterStoreTblByToStoreId.storeId="+loginUserStoreCode+" ");
					countClause = false;
				}
				if(status!=null && !status.equals("")){
					queryBuf1.append(countClause ? " where " : " and ");
					queryBuf1.append(" i.status='"+status+"' ");
					countClause = false;
				}
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					queryBuf1.append(countClause ? " where " : " and ");
					queryBuf1.append("  date(i.generatedDate) >= '"+sdf.format(fromDate)+"' and   date(i.generatedDate) <= '"+sdf.format(tDate)+"'");
					countClause = false;
				}else{
					queryBuf1.append(countClause ? " where " : " and ");
					queryBuf1.append("  date(i.generatedDate) >= '"+util.getCurrentServerDate()+"'");
					countClause = false;
				}
				
				
				if(searchString!=null && !searchString.equals("")){
					queryBuf1.append(countClause ? " where " : " and ");
					queryBuf1.append("  (  (UPPER(i.masterStoreTblByFromStoreId.storeDesc) like '%"+searchString+"%') or (UPPER(i.masterStoreTblByToStoreId.storeDesc) like '%"+searchString+"%') or (UPPER(i.status) like '%"+searchString+"%') or  (UPPER(i.generatedBy) like '%"+searchString+"%') )");
					countClause = false ; 
				}
				Long size				=   (Long)session.createQuery(queryBuf1.toString()).uniqueResult();
				if(size!=null){
					listSize			=	size.intValue();
				}
				String query			=	queryBuf.toString();
				Query qry = session.createQuery(query).setMaxResults(pageSize);*/
				Query qry = null;
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("") && loginUserStoreCode > 0 && status!=null && !status.equals("")) {
					qry = session.createSQLQuery("select * from table(stock_return_report('"+sdf.format(fromDate)+"','"+sdf.format(toDate)+"','"+loginUserStoreCode+"','"+status+"'))");
				}else if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("") && loginUserStoreCode > 0) {
					qry = session.createSQLQuery("select * from table(stock_return_report('"+sdf.format(fromDate)+"','"+sdf.format(toDate)+"','"+loginUserStoreCode+"',null))");
				}else{
					qry = session.createSQLQuery("select * from table(stock_return_report('"+sdf.format(util.getCurrentServerDate())+"','"+sdf.format(util.getCurrentServerDate())+"',null, null))");
				}
				//qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
				screeningList = (ArrayList) qry.list();
				//list = (ArrayList) query.list();
				if(screeningList != null && screeningList.size() > 0)
					listSize = screeningList.size();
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
		public ArrayList<MaterialTransferReturnItemTbl> displayReturnTransfer(long transferReturnHeaderId)	{
			ArrayList<MaterialTransferReturnItemTbl> list 	=	new ArrayList<MaterialTransferReturnItemTbl>();
			Session session = HibernateUtil.getSessionFactory().openSession();
			try {
				session.beginTransaction();	
				Query objqry 		= 	session.createQuery("from MaterialTransferReturnItemTbl i where i.materialTransferReturnHeaderTbl.transferReturnHeaderId='"+transferReturnHeaderId+"' and i.isApproved=0 and i.isDisApproved=0 ");
				list 				=	(ArrayList<MaterialTransferReturnItemTbl>) objqry.list();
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
		public String approveReturnForStoreToStoreTransfer(ArrayList<MaterialTransferReturnItemTbl> returnItemList,MaterialTransferReturnHeaderTbl returnHdrBean,int totalCount,int checkedCount ){
			SimpleDateFormat dateFormatter	=	new SimpleDateFormat("yyyy-MM-dd");
			String indentClearenceNo =	"";
			Session session = null;
			int fromStoreId = 0;
			int toStoreId = 0;
			long totalReturnQty = 0;
			long totalReturnApprovedQty = 0;
			int updatedCount = 0;
			try{
				session = HibernateUtil.getSessionFactory().openSession();
				session.beginTransaction();
				if(returnHdrBean!=null){
					fromStoreId = returnHdrBean.getMasterStoreTblByFromStoreId().getStoreId();
					toStoreId = returnHdrBean.getMasterStoreTblByToStoreId().getStoreId();
				}
				for(int i=0;i<returnItemList.size();i++){
					MaterialTransferReturnItemTbl bean	=	(MaterialTransferReturnItemTbl)returnItemList.get(i);
					//InventoryBatchTbl fromInv = (InventoryBatchTbl)session.createQuery("from InventoryBatchTbl inv where inv.msMatServiceHeaderSpTbl.materialServiceSpId='"+bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()+"' and inv.batchNo='"+bean.getMaterialTransferIssueItemTbl().getBatchNo()+"' and inv.masterStoreTbl.storeId="+fromStoreId+" and inv.expDate='"+dateFormatter.format(bean.getMaterialTransferIssueItemTbl().getExpiryDate())+"' ").setMaxResults(1).uniqueResult();
					InventoryBatchTbl toInv = (InventoryBatchTbl)session.createQuery("from InventoryBatchTbl inv where inv.msMatServiceHeaderSpTbl.materialServiceSpId='"+bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()+"' and inv.batchNo='"+bean.getMaterialTransferIssueItemTbl().getBatchNo()+"' and inv.masterStoreTbl.storeId="+toStoreId+" and inv.expDate='"+dateFormatter.format(bean.getMaterialTransferIssueItemTbl().getExpiryDate())+"' ").setMaxResults(1).uniqueResult();
		        	//if(fromInv!=null && fromInv.getQuantity()>=bean.getReturnApprovalQty().intValue()){
		        		//fromInv.setQuantity(fromInv.getQuantity()-bean.getReturnApprovalQty().intValue());
		        		if(toInv!=null){
			        		toInv.setQuantity(toInv.getQuantity()+bean.getReturnApprovalQty().intValue());
			        		//session.update(fromInv);
			        		session.update(bean);
			        		session.update(toInv);
			        		
			        		if(bean.getReturnRequestQty()!=null){
								totalReturnQty = totalReturnQty+bean.getReturnRequestQty();
							}
							if(bean.getReturnApprovalQty()!=null){
								totalReturnApprovedQty = totalReturnApprovedQty+bean.getReturnApprovalQty();
							}
							updatedCount++;
			        	}
		        	//}
				}
				if(returnHdrBean!=null && updatedCount>0){
					returnHdrBean.setStatus("Approved");
					if( (totalReturnQty!=totalReturnApprovedQty) || (totalCount!=checkedCount) ){
						returnHdrBean.setStatus("Partial Approved");
					}
					session.update(returnHdrBean);
					indentClearenceNo	=	"success";
				}else{
					indentClearenceNo	=	"No Rows Found";
				}
				session.getTransaction().commit();
		    }catch(Exception e){
		    	indentClearenceNo	=	"Failure";
		    	util.printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}finally{
				if(session!=null && session.isOpen()){
					session.close();
				}
			}
			return indentClearenceNo;
		}

		public ArrayList getIndentMaterialApproveStatus(String fromStore,String toStore) {
			ArrayList list = null;
			Session session = HibernateUtil.getSessionFactory().openSession(); 
			try {
				list = new ArrayList();
				session.beginTransaction();
				long serverTime 					=	System.currentTimeMillis(); // Get current server time.
				java.util.Date resultdate 			=	new java.util.Date(serverTime);
				Utility 	util					=	Utility.getInstance();
				SimpleDateFormat sdf	            =	new SimpleDateFormat(util.getDateFormat());
  				list = (ArrayList) session.createQuery("select i.status,i.tostoreStatus from MaterialTransferHeaderTbl  i where i.status in ('Issued','Partial Issued') and i.tostoreStatus='intrasit' and i.masterFromStoreTblByToSubStoreId.storeId='"+toStore+"' and i.masterFromStoreTblByFromSubStoreId.storeId='"+fromStore+"'" ).list();
				session.getTransaction().commit();
			} catch (Exception e) {
				e.printStackTrace();
				log.error(e);
				session.getTransaction().rollback();
			} finally {
				if (session.isOpen()) {
					session.close();
				}
			}
			return list;
		}
		public String saveFromStoreToStore(ArrayList<MaterialTransferItemTbl> transferItemList){
			Session session = null;
			String id = "";
			try{
				session = HibernateUtil.getSessionFactory().openSession();
				session.beginTransaction();
				//if(bean!=null && returnItemList!=null){
					//session.save(bean);
					//id = bean.getTransferReturnHeaderId().toString();
					for (MaterialTransferItemTbl transferItem : transferItemList) {
						 session.save(transferItem);
						if(transferItem.getTransferItemId() != null && !transferItem.getTransferItemId().equals("")) {
							if(!id.equals("")) {
								id = id + "#" + transferItem.getTransferItemId().toString() ;
							}else {
								id = transferItem.getTransferItemId().toString();
							}
							
						}
					}
				//}
				session.getTransaction().commit();
		    }catch(Exception e){
		    	util.printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}finally{
				if(session!=null && session.isOpen()){
					session.close();
				}
			}
			return id;
		}
}
