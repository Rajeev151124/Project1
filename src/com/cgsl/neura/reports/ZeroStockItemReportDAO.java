package com.cgsl.neura.reports;

import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.InventoryBatchTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;

public class ZeroStockItemReportDAO {

	Utility	util				 =	new Utility();
	org.apache.log4j.Logger log	 =	Logger.getLogger(ZeroStockItemReportDAO.class);
	SimpleDateFormat sdf		=	new SimpleDateFormat("yyyy-MM-dd");
	java.util.Date serDate = new java.util.Date(System.currentTimeMillis());
	
	public ArrayList searchZeroStock(Integer genericId,String material,Integer store,Integer loc,String fromMrp,String toMrp,Integer reportType,String dosage,Date userEneteredDate,Integer locId,Integer locId1,Integer userLocId,Integer isAdmin,Integer locationSize,String masterLocationListSize){
		boolean firstClause 		        = 	true;
		ArrayList<InventoryBatchTbl> list	= 	new ArrayList<InventoryBatchTbl>();
		Session session 			        = 	HibernateUtil.getSessionFactory().openSession();
		//String dt1      = "";
		//String serDate1 = "";
		try {
			//dt1 =  sdf.format(dt);
			//serDate1 = sdf.format(serDate);
			//if(dt1.equals(serDate1)) {
			
			Date today = sdf.parse(sdf.format(serDate));
			session.beginTransaction();
			StringBuffer queryBuf  = new StringBuffer("");
			
			Calendar cal1 = Calendar.getInstance();
	        Calendar cal2 = Calendar.getInstance();
	        cal1.setTime(today);
	        if(userEneteredDate!=null){
	        	 cal2.setTime(userEneteredDate);
	        }
	           //queryBuf  	= 	queryBuf.append("select i.msMatServiceHeaderSpTbl.materialServiceSpId,i.msMatServiceHeaderSpTbl.materialDesc,( select inv.msMatServiceHeaderSpTbl.masterMoleculeTbl.moleculeDesc from InventoryBatchTbl inv where inv.msMatServiceHeaderSpTbl.materialServiceSpId=i.msMatServiceHeaderSpTbl.materialServiceSpId and inv.batchNo=i.batchNo and inv.masterStoreTbl.storeId=i.masterStoreTbl.storeId and inv.materialDocumentId=i.materialDocumentId and inv.expDate=i.expDate ),i.batchNo,i.expDate,i.quantity,i.masterStoreTbl.storeDesc,i.masterLocationTbl.locationDesc,i.mrp,i.msMatServiceHeaderSpTbl.masterBaseUnitTbl.baseUnitDesc,i.msMatServiceHeaderSpTbl.msFormOfDosageSpTbl.formOfDosageSpDesc,i.msMatServiceHeaderSpTbl.rackNo from InventoryBatchTbl i");
					//queryBuf  	= 	queryBuf.append("select i.msMatServiceHeaderSpTbl.materialServiceSpId,i.msMatServiceHeaderSpTbl.materialDesc,i.msMatServiceHeaderSpTbl.masterMoleculeTbl.moleculeDesc, sum(i.quantity),i.masterStoreTbl.storeDesc,i.masterLocationTbl.locationDesc,i.msMatServiceHeaderSpTbl.masterBaseUnitTbl.baseUnitDesc,i.msMatServiceHeaderSpTbl.msFormOfDosageSpTbl.formOfDosageSpDesc from InventoryBatchTbl i");
					queryBuf  	= 	queryBuf.append("SELECT i.msMatServiceHeaderSpTbl.materialServiceSpId,ms.materialDesc,mole.moleculeDesc,SUM(i.quantity),"+
							  " str.storeDesc,loc.locationDesc,base.baseUnitDesc,dos.formOfDosageSpDesc FROM InventoryBatchTbl i,"+
							  "  MsMatServiceHeaderSpTbl ms,MasterMoleculeTbl mole,MasterBaseUnitTbl base,MsFormOfDosageSpTbl dos,"+
							  "  MasterStoreTbl str, MasterLocationTbl loc WHERE i.msMatServiceHeaderSpTbl.materialServiceSpId = ms.materialServiceSpId"+
							  "  AND ms.masterMoleculeTbl.moleculeId = mole.moleculeId AND ms.masterBaseUnitTbl.baseUnitId = base.baseUnitId"+
							  "  AND ms.msFormOfDosageSpTbl.formOfDosageSpId = dos.formOfDosageSpId AND i.masterStoreTbl.storeId = str.storeId"+
                              "  AND i.masterLocationTbl.locationId = loc.locationId AND to_char(i.expDate) >= '"+util.getCurrentServerDate()+"' AND i.msMatServiceHeaderSpTbl.deleteFlag=0 ");
				if(store !=null && store>0){
					queryBuf.append(" AND i.masterStoreTbl.storeId='"+store+"'"); 
					firstClause 		= 	false;
				}
				if(material !=null && !material.equals("")){
					queryBuf.append(" AND i.msMatServiceHeaderSpTbl.materialServiceSpId='"+material+"'");
				    firstClause 		= 	false;
				}
				if(isAdmin!=0){//super admin
					  if(locationSize==(Integer.parseInt(masterLocationListSize))){//locations equal
						//  queryBuf.append(firstClause ? " where " : " and ");
						queryBuf.append(" AND i.masterLocationTbl.locationId in ('"+locId+"','"+locId1+"') ");
						firstClause 		= 	false;
			    	  }else if(locationSize!=(Integer.parseInt(masterLocationListSize))){//locations not equal
			    		//  queryBuf.append(firstClause ? " where " : " and ");
						queryBuf.append(" AND i.masterLocationTbl.locationId = "+locId+" ");
						firstClause 		= 	false;
			    	  }
					}else{
						//queryBuf.append(firstClause ? " where " : " and ");
			    		queryBuf.append(" AND i.masterLocationTbl.locationId = "+userLocId+" ");
			    		firstClause 		= 	false;
			    	}
				queryBuf  	= 	queryBuf.append(" GROUP BY i.msMatServiceHeaderSpTbl.materialServiceSpId,"+
						  "  ms.materialDesc, mole.moleculeDesc, str.storeDesc,loc.locationDesc,base.baseUnitDesc,dos.formOfDosageSpDesc having SUM(i.quantity)=0");
			Query qry = session.createQuery(queryBuf.toString());
			list = (ArrayList) qry.list();
			//session.getTransaction().commit();
		}catch(Exception e){
			//session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return list;
	}

	}
