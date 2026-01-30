package com.cgsl.neura.reports;

import java.util.ArrayList;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.InventoryBatchTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;

public class MedicalandNonMedicalReportDAO {

	Utility	util				 =	new Utility();
	org.apache.log4j.Logger log	 =	Logger.getLogger(MedicalandNonMedicalReportDAO.class);
	
	
	public ArrayList searchMedicalNonMedicalReport(String material,Integer store,Integer reportType){
		ArrayList<InventoryBatchTbl> list	= 	new ArrayList<InventoryBatchTbl>();
		Session session 			        = 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  = new StringBuffer("");
			if(reportType!=null && reportType == 1){
				queryBuf  	= 	queryBuf.append("select i.msMatServiceHeaderSpTbl.materialServiceSpId,i.msMatServiceHeaderSpTbl.materialDesc,( select inv.msMatServiceHeaderSpTbl.msMaterialTypeSpTbl.materialTypeSpDesc from InventoryBatchTbl inv where inv.msMatServiceHeaderSpTbl.materialServiceSpId=i.msMatServiceHeaderSpTbl.materialServiceSpId and inv.batchNo=i.batchNo and inv.masterStoreTbl.storeId=i.masterStoreTbl.storeId and inv.materialDocumentId=i.materialDocumentId and inv.expDate=i.expDate ),i.batchNo,i.expDate,i.quantity,i.masterStoreTbl.storeDesc,i.mrp,i.msMatServiceHeaderSpTbl.masterBaseUnitTbl.baseUnitDesc from InventoryBatchTbl i where i.msMatServiceHeaderSpTbl.msMaterialTypeSpTbl = '1018'  ");
			}else{
				queryBuf  	= 	queryBuf.append("select i.msMatServiceHeaderSpTbl.materialServiceSpId,i.msMatServiceHeaderSpTbl.materialDesc,( select inv.msMatServiceHeaderSpTbl.msMaterialTypeSpTbl.materialTypeSpDesc from InventoryBatchTbl inv where inv.msMatServiceHeaderSpTbl.materialServiceSpId=i.msMatServiceHeaderSpTbl.materialServiceSpId and inv.batchNo=i.batchNo and inv.masterStoreTbl.storeId=i.masterStoreTbl.storeId and inv.materialDocumentId=i.materialDocumentId and inv.expDate=i.expDate ),i.batchNo,i.expDate,i.quantity,i.masterStoreTbl.storeDesc,i.mrp,i.msMatServiceHeaderSpTbl.masterBaseUnitTbl.baseUnitDesc from InventoryBatchTbl i where i.msMatServiceHeaderSpTbl.msMaterialTypeSpTbl = '1019' ");
			}	
			if(material !=null && !material.equals("")){
				queryBuf.append("and i.msMatServiceHeaderSpTbl.materialServiceSpId='"+material+"'");
			}
			if(store !=null && store>0){
				queryBuf.append("and i.masterStoreTbl.storeId='"+store+"'"); 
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
	
}
