package com.cgsl.neura.operations;

import java.util.ArrayList;

import org.apache.log4j.Logger;
import org.hibernate.Session;

import com.cgsl.neura.bean.MRPReportVO;
/*import com.cgsl.neura.bean.MasterMaterialServiceHeaderTbl;*/
import com.cgsl.neura.bean.MsMatServiceHeaderSpTbl;
import com.cgsl.neura.bean.MasterStoreTbl;
import com.cgsl.neura.bean.PurchaseRequistionItemTbl;
import com.cgsl.neura.bean.PurchaseRequistionTbl;
import com.cgsl.neura.bean.ReservationHeaderTbl;
import com.cgsl.neura.bean.ReservationItemTbl;
import com.cgsl.neura.login.HibernateUtil;

@SuppressWarnings({"unchecked","rawtypes"})
public class MRPDao {
	org.apache.log4j.Logger log					=	Logger.getLogger(MRPDao.class);
	public ArrayList storesBylocation(MRPReportVO mrpvo){
		ArrayList stores = new ArrayList();
		Session session = null;
		try{
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			String sql 	= 	"select sa.masterStoreTbl.storeId from StoreAssignmentTbl sa where sa.masterLocationTbl.locationId="+mrpvo.getLocation();
			ArrayList list = (ArrayList)session.createQuery(sql).list();
			for (int i = 0; i < list.size(); i++) {
				mrpvo = new MRPReportVO();
				mrpvo.setStoreid(list.get(i).toString());
				stores.add(mrpvo);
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
		return stores;
	}
 
	public ArrayList StoreList(MRPReportVO mrpvo){
		ArrayList storeList=new ArrayList();
		Session session = null;
		try{
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			String sql 	= 	"select storeId,storeDesc,centeralStore from MasterStoreTbl where storeId="+mrpvo.getStoreid();
			ArrayList list = (ArrayList)session.createQuery(sql).list();
			for (int i = 0; i < list.size(); i++) {
				mrpvo = new MRPReportVO();
				Object[] obj = (Object[])(list.get(i));
				mrpvo.setStoreid(obj[0].toString());
				mrpvo.setStoredesc(obj[1].toString());
				mrpvo.setCentralstore(obj[2].toString());
				storeList.add(mrpvo);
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
		return storeList;
	}
	
	public ArrayList StoreListByID(String storeid,String matid,String location){
		ArrayList storeItems=new ArrayList();
       	MRPReportVO mrpvo=null;
       	String sql="";
       	if(matid.equals("")){
       		sql	=	"select a.msMatServiceHeaderSpTbl.materialServiceSpId,a.masterStoreTbl.storeId,a.storeReorderLevel,a.replenishmentQuality,a.totalStock,b.masterServiceMaterialTypeTbl.serviceMaterialTypeId,b.masterBaseUnitTbl.baseUnitId,c.masterLotsizeTbl.lotSizeId from MasterMaterialStoreTbl a ,msMatServiceHeaderSpTbl b, MasterMaterialMrpTbl c where a.masterStoreTbl.storeId="+storeid+" and a.MsMatServiceHeaderSpTbl.MaterialServiceSpId=b.materialServiceId and  a.masterLocationTbl.locationId="+location+" and a.masterLocationTbl.locationId=b.masterLocationTbl.locationId and a.msMatServiceHeaderSpTbl.materialServiceSpId=c.msMatServiceHeaderSpTbl.materialServiceSpId";
       	}else{
       		sql	=	"select a.msMatServiceHeaderSpTbl.materialServiceSpId,a.masterStoreTbl.storeId,a.storeReorderLevel,a.replenishmentQuality,a.totalStock,b.masterServiceMaterialTypeTbl.serviceMaterialTypeId,b.masterBaseUnitTbl.baseUnitId,c.masterLotsizeTbl.lotSizeId from MasterMaterialStoreTbl a ,MsMatServiceHeaderSpTbl b, MasterMaterialMrpTbl c where a.masterStoreTbl.storeId="+storeid+" and a.msMatServiceHeaderSpTbl.materialServiceSpId=c.msMatServiceHeaderSpTbl.materialServiceSpId and a.msMatServiceHeaderSpTbl.materialServiceSpId=b.materialServiceId and a.masterLocationTbl.locationId="+location+" and a.masterLocationTbl.locationId=b.masterLocationTbl.locationId and a.msMatServiceHeaderSpTbl.materialServiceSpId="+matid;	
       	}
       	Session session = null;
       	try{
       		session = HibernateUtil.getSessionFactory().openSession();
	   	    session.beginTransaction();
	   	    ArrayList list = (ArrayList)session.createQuery(sql).list();
	   	    for (int i = 0; i < list.size(); i++) {
	   	    	mrpvo = new MRPReportVO();
	   	    	Object[] obj = (Object[])(list.get(i));
	   	    	mrpvo.setMaterialid(obj[0].toString());
	   	    	mrpvo.setStoreid(obj[1].toString());
	   	    	mrpvo.setReorderpint(obj[2].toString());
	   	    	mrpvo.setReplinishqty(obj[3].toString());
	   	    	if(obj[4]!=null && !obj[4].equals("")){
	   	    		mrpvo.setTotalstock(obj[4].toString());	 
	   	    	}else {
	   	    		mrpvo.setTotalstock(null);	
	   	    	}
	   	    	mrpvo.setMattypeid(obj[5].toString());
	   	    	mrpvo.setBaseUnit(obj[6].toString());
	   	    	mrpvo.setLotsizeID(obj[7].toString());
	   	    	storeItems.add(mrpvo);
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
       	return storeItems;
	}
    
	public Long ReservationList(String matid,String storeid){
		Long qtysum=0L;
		Session 	session	=	null;
		try{
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			String	sql	=	"select sum(qantity) from ReservationItemTbl i where i.MsMatServiceHeaderSpTbl.MaterialServiceSpId="+matid+" and i.masterStoreTblByItem.storeId="+storeid;
			qtysum	=	(Long)session.createQuery(sql).uniqueResult();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return qtysum;
	}
   
	public ArrayList ReservedList(String matid,String StoreID){
		ArrayList reservationList=new ArrayList();
    	Session session = null;
		try{
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			String sql="select i.reservationHeaderTbl.reservationId,i.msMatServiceHeaderSpTbl.materialServiceSpId,qantity,i.masterStoreTblByItem.storeId from ReservationItemTbl i where i.msMatServiceHeaderSpTbl.materialServiceSpId="+matid+" and i.masterStoreTblByItem.storeId="+StoreID;
			ArrayList list = (ArrayList)session.createQuery(sql).list();
	   	    for (int i = 0; i < list.size(); i++) {
	   	    	ReservationItemTbl res = new ReservationItemTbl();
	   	    	MsMatServiceHeaderSpTbl mmsh = new MsMatServiceHeaderSpTbl();
	   	    	ReservationHeaderTbl rehead  = new ReservationHeaderTbl();
	   	    	Object[] obj = (Object[])(list.get(i));
	   	    	rehead.setReservationId(obj[0].toString());
	   	    	res.setReservationHeaderTbl(rehead);
	   	    	mmsh.setMaterialServiceSpId((obj[1].toString()));
	   	    	res.setMsMatServiceHeaderSpTbl(mmsh);
	   	    	res.setQantity(Integer.parseInt(obj[2].toString()));
	   	    	MasterStoreTbl store = new MasterStoreTbl();
	   	    	store.setStoreId(Integer.parseInt(obj[3].toString()));
	   	    	res.setMasterStoreTblByItem(store);
	   	    	reservationList.add(res);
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
		return reservationList;
	} 

	public ArrayList MaterialTimeList(String matid){
		ArrayList matTimeList=new ArrayList();
    	MRPReportVO mrpvo=null;
    	Session session = null;
		try{
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			if(matid!=null && !matid.equals("")){
				String qry	=	"select m.grProcessingTime,m.plannedDeliveryTime,m.purchaseProcessingTime from MasterMaterialMrpTbl m where m.msMatServiceHeaderSpTbl.materialServiceSpId="+matid;
				ArrayList list = (ArrayList)session.createQuery(qry).list();
	   	  	    for (int i = 0; i < list.size(); i++) {
	   	  	    	mrpvo = new MRPReportVO();
	   	  	    	Object[] obj = (Object[])(list.get(i));
	   	  	    	if(obj[1]!=null){
	   	  	    		mrpvo.setPlandeltime(obj[1].toString());
	   	  	    	}else {
	   	  	    		mrpvo.setPlandeltime("0");
	   	  	    	}
	   	  	    	if(obj[2]!=null){
	   	  	    		mrpvo.setPurprocetime(obj[2].toString());
	   	  	    	}else {
	   	  	    		mrpvo.setPurprocetime("0");
	   	  	    	}
	   	  	    	if(obj[0]!=null){
	   	  	    		mrpvo.setGrProcessTime(obj[0].toString());
	   	  	    	}else {
	   	  	    		mrpvo.setGrProcessTime("0");
	   	  	    	}
	   	  	    	matTimeList.add(mrpvo);
	   	  	    }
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
		return matTimeList;
	}
    
	public ArrayList CentralStoreListById(String storeid,String matid,String location){
    	ArrayList storeItems=new ArrayList();
    	MRPReportVO mrpvo=null;
    	String sql="";
    	if(matid.equals("")){
    		sql="select a.msMatServiceHeaderSpTbl.materialServiceSpId,c.masterLotsizeTbl.lotSizeId,a.totalStock,b.masterServiceMaterialTypeTbl.serviceMaterialTypeId,b.masterStoreTbl.storeId,c.maxStockLevel,c.recorderPoint,b.masterMaterialGroupSpTbl.materialGroupSpId from MasterMaterialGeneralTbl a,msMatServiceHeaderSpTbl b, MasterMaterialMrpTbl c where b.masterStoreTbl.storeId="+storeid+" and a.msMatServiceHeaderSpTbl.materialServiceSpId=c.msMatServiceHeaderSpTbl.materialServiceSpId and  a.msMatServiceHeaderSpTbl.materialServiceSpId=b.materialServiceId and a.masterLocationTbl.locationId=b.masterLocationTbl.locationId and a.masterLocationTbl.locationId=c.masterLocationTbl.locationId";
    	}else{
    		sql="select a.msMatServiceHeaderSpTbl.materialServiceSpId,c.masterLotsizeTbl.lotSizeId,a.totalStock,b.masterServiceMaterialTypeTbl.serviceMaterialTypeId,b.masterStoreTbl.storeId,c.maxStockLevel,c.recorderPoint,b.masterMaterialGroupSpTbl.materialGroupSpId from MasterMaterialGeneralTbl a,msMatServiceHeaderSpTbl b, MasterMaterialMrpTbl c where b.masterStoreTbl.storeId="+storeid+" and a.msMatServiceHeaderSpTbl.materialServiceSpId=c.msMatServiceHeaderSpTbl.materialServiceSpId and a.msMatServiceHeaderSpTbl.materialServiceSpId=b.materialServiceId and a.masterLocationTbl.locationId=b.masterLocationTbl.locationId and a.masterLocationTbl.locationId=c.masterLocationTbl.locationId and b.masterLocationTbl.locationId="+location+"  and b.materialServiceId="+matid;
    	}
    	Session session = null;
		try{
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			ArrayList list = (ArrayList)session.createQuery(sql).list();
	   	    for (int i = 0; i < list.size(); i++) {
	   	    	mrpvo = new MRPReportVO();
	   	    	Object[] obj = (Object[])(list.get(i));
	   	    	mrpvo.setMaterialid(obj[0].toString());
	   	    	if(obj[1]!=null && !obj[1].equals("")){
	   	    		mrpvo.setLotsizeID(obj[1].toString());
	   	    	}else {
	   	    		mrpvo.setLotsizeID(null);	
	   	    	}
	   	    	if(obj[2]!=null && !obj[2].equals("")){
	   	    		mrpvo.setTotalstock(obj[2].toString());
	   	    	}else {
	   	    		mrpvo.setTotalstock(null);	
	   	    	}
	   	    	mrpvo.setMattypeid(obj[3].toString());
	   	    	mrpvo.setStoreid(obj[4].toString());
	   	    	if(obj[5]!=null && !obj[5].equals("")){
	   	    		mrpvo.setReplinishqty(obj[5].toString());
	   	    	}else {
	   	    		mrpvo.setReplinishqty(null);
	   	    	}
	   	    	if(obj[6]!=null && !obj[6].equals("")){
	   	    		mrpvo.setReorderpint(obj[6].toString());
	   	    	}else {
	   	    		mrpvo.setReorderpint(null);
	   	    	}	
	   	    	mrpvo.setMatGrpId(obj[7].toString());
	   	    	storeItems.add(mrpvo);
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
		return storeItems;
	}
    
	public ArrayList PRListbyMatid(String matid){
       	ArrayList prlist=new ArrayList();
       	PurchaseRequistionItemTbl prlinevo=null;
       	Session session = null;
       	Long qty = 0L;
       	String qry=	"";
		try{
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			if(matid!=null && !matid.equals("")){
				qry 	=	"select sum(quantity) from PurchaseRequistionItemTbl p where p.msMatServiceHeaderSpTbl.materialServiceSpId="+matid;
				qty			=	(Long)session.createQuery(qry).uniqueResult();
				if(qty!=null){
					prlinevo=new PurchaseRequistionItemTbl();
					prlinevo.setQuantityL(qty);
					prlist.add(prlinevo);
				}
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
		return prlist;
	}

	public ArrayList getOldPRList(String matid){
    	ArrayList oldPRList = new ArrayList();
    	Session session = null;
    	String qry ="";
    	try{
    		session = HibernateUtil.getSessionFactory().openSession();
    		session.beginTransaction();
    		if(matid!=null && !matid.equals("")){
    			qry ="select p.purchaseRequistionTbl.prId,p.msMatServiceHeaderSpTbl.materialServiceSpId,p.quantity,p.masterStoreTbl.storeId  from  PurchaseRequistionItemTbl p where p.msMatServiceHeaderSpTbl.materialServiceSpId ="+matid; 
    			ArrayList list = (ArrayList)session.createQuery(qry).list();
    			if(list!=null && list.size()>0){
    				for (int i = 0; i < list.size(); i++) {
    					PurchaseRequistionItemTbl pr	=	new PurchaseRequistionItemTbl();
    					PurchaseRequistionTbl     p  =   new PurchaseRequistionTbl();
    					MasterStoreTbl 		 store	=	new MasterStoreTbl();
    					MsMatServiceHeaderSpTbl h	 = new MsMatServiceHeaderSpTbl();
    					Object[] obj = (Object[])(list.get(i));
    					p.setPrId(obj[0].toString());
    					pr.setPurchaseRequistionTbl(p);
    					h.setMaterialServiceSpId((obj[1].toString()));
    					pr.setMsMatServiceHeaderSpTbl(h);
    					//pr.setQuantity(Integer.parseInt(obj[2].toString()));
    					store.setStoreId(Integer.parseInt(obj[3].toString()));
    					pr.setMasterStoreTbl(store);
    					oldPRList.add(pr);
    				}
    			}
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
    	return oldPRList;
    }
    
}