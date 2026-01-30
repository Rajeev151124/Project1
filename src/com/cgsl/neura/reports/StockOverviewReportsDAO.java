package com.cgsl.neura.reports;

import java.text.DecimalFormat;
import java.util.ArrayList;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.InventoryBatchTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","rawtypes"})
public class StockOverviewReportsDAO {

	Utility	util				 =	Utility.getInstance();
	org.apache.log4j.Logger log	 =	Logger.getLogger(StockOverviewReportsDAO.class);
	
	
	public ArrayList searchStockOverview(Integer genericId,String material,Integer store,Integer loc,String fromQuantity,String toQuantity,String fromMrp,String toMrp,Integer reportType){
		boolean firstClause 		        = 	true;
		ArrayList<InventoryBatchTbl> list	= 	new ArrayList<InventoryBatchTbl>();
		Session session 			        = 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  = new StringBuffer("");
			if(reportType!=null && reportType == 1){
				queryBuf  	= 	queryBuf.append("select i.msMatServiceHeaderSpTbl.materialServiceSpId,i.msMatServiceHeaderSpTbl.materialDesc,( select inv.msMatServiceHeaderSpTbl.masterMoleculeTbl.moleculeDesc from InventoryBatchTbl inv where inv.msMatServiceHeaderSpTbl.materialServiceSpId=i.msMatServiceHeaderSpTbl.materialServiceSpId and inv.batchNo=i.batchNo and inv.masterStoreTbl.storeId=i.masterStoreTbl.storeId and inv.materialDocumentId=i.materialDocumentId and inv.expDate=i.expDate ),i.batchNo,i.expDate,i.quantity,i.masterStoreTbl.storeDesc,i.masterLocationTbl.locationDesc,i.mrp,i.msMatServiceHeaderSpTbl.masterBaseUnitTbl.baseUnitDesc from InventoryBatchTbl i");
			}else{
				queryBuf  	= 	queryBuf.append("select i.msMatServiceHeaderSpTbl.materialServiceSpId,i.msMatServiceHeaderSpTbl.materialDesc,'a','a','a',sum(i.quantity),i.masterStoreTbl.storeDesc,i.masterLocationTbl.locationDesc,i.mrp,i.msMatServiceHeaderSpTbl.masterBaseUnitTbl.baseUnitDesc from InventoryBatchTbl i");
			}	
			if(genericId !=null && genericId>0){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" i.msMatServiceHeaderSpTbl.masterMoleculeTbl.moleculeId='"+genericId+"'");
			    firstClause 		= 	false;
			}
			if(material !=null && !material.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" i.msMatServiceHeaderSpTbl.materialServiceSpId='"+material+"'");
			    firstClause 		= 	false;
			}
			if(store !=null && store>0){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" i.masterStoreTbl.storeId='"+store+"'"); 
				firstClause 		= 	false;
			}
			if(loc !=null && loc>0){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" i.masterLocationTbl.locationId='"+loc+"'");
				firstClause 		= 	false;
			}
			if(fromQuantity !=null && toQuantity !=null && !fromQuantity.equals("") && !toQuantity.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append("( i.quantity between '"+fromQuantity+"' and '"+toQuantity+"')");
				firstClause 		= 	false;
			}else{
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" i.quantity>0");
				firstClause 		= 	false;
			}
			queryBuf.append(firstClause ? " where " : " and ");
			queryBuf.append(" i.expDate>'"+util.getCurrentServerDate()+"' ");
			firstClause 		= 	false;
			if(fromMrp !=null && !fromMrp.equals("") && toMrp !=null && !toMrp.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (i.mrp between '"+fromMrp+"' and '"+toMrp+"') ");
				firstClause 		= 	false;
			}
			
			if(reportType!=null && reportType==1){
			}else{
				queryBuf.append(" group by i.msMatServiceHeaderSpTbl.materialServiceSpId,i.msMatServiceHeaderSpTbl.materialDesc,i.masterStoreTbl.storeDesc,i.masterLocationTbl.locationDesc,i.mrp,i.msMatServiceHeaderSpTbl.masterBaseUnitTbl.baseUnitDesc ");
			}
			Query qry = session.createQuery(queryBuf.toString());
			list = (ArrayList) qry.list();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	
	
	public ArrayList searchPharmacyStockOverview(Integer genericId,String material,Integer store,Integer loc,String fromQuantity,String toQuantity,String fromMrp,String toMrp,Integer reportType){
		boolean firstClause 		        = 	true;
		ArrayList<Object[]> list	= 	new ArrayList<Object[]>();
		Session session 			        = 	HibernateUtil.getSessionFactory().openSession();
		ArrayList<Object[]> finalList = null;
		try {
			
			session.beginTransaction();
			StringBuffer queryBuf  = new StringBuffer("");
			if(reportType!=null && reportType == 1){
				queryBuf  	= 	queryBuf.append("select i.msMatServiceHeaderSpTbl.materialServiceSpId,i.msMatServiceHeaderSpTbl.materialDesc,( select inv.msMatServiceHeaderSpTbl.masterMoleculeTbl.moleculeDesc from InventoryBatchTbl inv where inv.msMatServiceHeaderSpTbl.materialServiceSpId=i.msMatServiceHeaderSpTbl.materialServiceSpId and inv.batchNo=i.batchNo and inv.masterStoreTbl.storeId=i.masterStoreTbl.storeId and inv.materialDocumentId=i.materialDocumentId and inv.expDate=i.expDate ),i.batchNo,i.expDate,i.quantity,i.masterStoreTbl.storeDesc,i.masterLocationTbl.locationDesc,i.mrp,i.msMatServiceHeaderSpTbl.masterBaseUnitTbl.baseUnitDesc,i.quantity from InventoryBatchTbl i");
			}else{
				queryBuf  	= 	queryBuf.append("select i.msMatServiceHeaderSpTbl.materialServiceSpId,i.msMatServiceHeaderSpTbl.materialDesc,'a','a','a',sum(i.quantity),i.masterStoreTbl.storeDesc,i.masterLocationTbl.locationDesc,i.mrp,i.msMatServiceHeaderSpTbl.masterBaseUnitTbl.baseUnitDesc,i.quantity from InventoryBatchTbl i");
			}
			
			queryBuf.append(firstClause ? " where " : " and ");
			queryBuf.append(" i.msMatServiceHeaderSpTbl.deleteFlag='0'");
		    firstClause 		= 	false;
		    
		    if(genericId !=null && genericId>0){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" i.msMatServiceHeaderSpTbl.masterMoleculeTbl.moleculeId='"+genericId+"'");
			    firstClause 		= 	false;
			}
			if(material !=null && !material.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" i.msMatServiceHeaderSpTbl.materialServiceSpId='"+material+"'");
			    firstClause 		= 	false;
			}
			if(store !=null && store>0){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" i.masterStoreTbl.storeId='"+store+"'"); 
				firstClause 		= 	false;
			}
			if(loc !=null && loc>0){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" i.masterLocationTbl.locationId='"+loc+"'");
				firstClause 		= 	false;
			}
			if(fromQuantity !=null && toQuantity !=null && !fromQuantity.equals("") && !toQuantity.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append("( i.quantity between '"+fromQuantity+"' and '"+toQuantity+"')");
				firstClause 		= 	false;
			}else{
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" i.quantity>0");
				firstClause 		= 	false;
			}
			
			queryBuf.append(firstClause ? " where " : " and ");
			queryBuf.append(" i.expDate>'"+util.getCurrentServerDate()+"' ");
			firstClause 		= 	false;
			
			if(fromMrp !=null && !fromMrp.equals("") && toMrp !=null && !toMrp.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (i.mrp between '"+fromMrp+"' and '"+toMrp+"') ");
				firstClause 		= 	false;
			}
			if(reportType!=null && reportType==1){
			}else{
				queryBuf.append(" group by i.msMatServiceHeaderSpTbl.materialServiceSpId,i.msMatServiceHeaderSpTbl.materialDesc,i.masterStoreTbl.storeDesc,i.masterLocationTbl.locationDesc,i.quantity,i.mrp,i.expDate,i.msMatServiceHeaderSpTbl.masterBaseUnitTbl.baseUnitDesc ");
			}
			
			Query qry = session.createQuery(queryBuf.toString());
			list = (ArrayList<Object[]>) qry.list();
			String costPrice	=	"";
			
			if(list!=null && list.size()>0){
				finalList = new ArrayList<Object[]>();
				for (Object[] objs : list) {
			    	if(objs[0]!=null && objs[3]!=null){
			    		costPrice	=	getCostingPrice(objs[0].toString(),objs[3].toString());
			    		if(costPrice!=null && !costPrice.equals("")){
			    			objs[10] = costPrice;
			    		}else {
			    			objs[10] = "";
			    		}
			    		finalList.add(objs);
			    	}
				}
			}
		    
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return finalList;
	}
	
	
	public String getCostingPrice(String materialServiceSpId,String batchNo){
		
		String costPrice = "";
		Session session = HibernateUtil.getSessionFactory().openSession();
		DecimalFormat df     	= 	new DecimalFormat("#0.00");
		try {
			session.beginTransaction();
			Object obj[] = (Object[])session.createQuery("select g.purcRate,g.pack from GoodsReceiveItemTbl g where  g.msMatServiceHeaderSpTbl.materialServiceSpId='"+materialServiceSpId+"' and  g.batchNo='"+batchNo+"' order by g.goodsReceiveHeaderTbl.materialDocumentId desc").setMaxResults(1).uniqueResult();
			if(obj!=null && obj[0]!=null && obj[1]!=null){
				Double costPrice1 = Double.parseDouble(obj[0].toString())/Integer.parseInt(obj[1].toString());
				if(costPrice1!=null){
					costPrice = String.valueOf(df.format(costPrice1));
				}
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
			e.printStackTrace();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return costPrice;
	}
	
}
