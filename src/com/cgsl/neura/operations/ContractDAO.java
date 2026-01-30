package com.cgsl.neura.operations;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.VendorContractHeaderTbl;
import com.cgsl.neura.bean.VendorContractItemTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;

/**
 * Jan 11, 2013
 * @author anil.kumar
 * @version
 */
@SuppressWarnings({"unchecked","rawtypes"})
public class ContractDAO{
	org.apache.log4j.Logger log				=	Logger.getLogger(ContractDAO.class);
  	/**
  	 * @param id
  	 * @param condition
  	 * @return list
  	 */
  	public ArrayList getContractItemList(String id,String condition){
  		ArrayList list						=	new ArrayList();
  		try{
  			Session session 				= 	HibernateUtil.getSessionFactory().getCurrentSession();
  			session.beginTransaction();
  			if(condition.equals("pr")){
  				list						=	(ArrayList)session.createQuery("from PurchaseRequistionItemTbl p where p.purchaseRequistionTbl.prId='"+id+"'").list();
  			}else if(condition.equals("rfq")){
  				list						=	(ArrayList)session.createQuery("from RequestForQuotationItemTbl p where p.requestForQuotationTbl.rfqId='"+id+"'").list();
  			}
  			session.getTransaction().commit();
  		}catch(Exception e){
  			log.error(e);
  			e.printStackTrace();
  		}
  		return list;
  	}
  	/**
  	 * @param id
  	 * @return VendorContractHeaderTbl object
  	 */
  	public VendorContractHeaderTbl getContractHeader(String id){
  		VendorContractHeaderTbl bean		=	new VendorContractHeaderTbl();
  		try{
  			Session session 				= 	HibernateUtil.getSessionFactory().getCurrentSession();
  			session.beginTransaction();
  			bean							=	(VendorContractHeaderTbl)session.createQuery("from VendorContractHeaderTbl p where p.contractId='"+id+"'").uniqueResult();
  			session.getTransaction().commit();
  		}catch(Exception e){
  			e.printStackTrace();
  			log.error(e);
  		}
  		return bean;
  	}
  	/**
  	 * @param id
  	 * @return list
  	 */
  	public ArrayList contractLineItemSearch(String id){
  		ArrayList list						=	new ArrayList();
  		try{
  			Session session 				= 	HibernateUtil.getSessionFactory().getCurrentSession();
  			session.beginTransaction();
  			list							=	(ArrayList)session.createQuery("from VendorContractItemTbl p where p.vendorContractHeaderTbl.contractId='"+id+"'").list();
  			session.getTransaction().commit();
  		}catch(Exception e){
  			log.error(e);
  			e.printStackTrace();
  		}
  		return list;
  	}
  	/**
  	 * @param id
  	 * @return list
  	 */
  	public ArrayList contractConditionItemList(String id){
  		ArrayList list						=	new ArrayList();
  		try{
  			Session session 				= 	HibernateUtil.getSessionFactory().getCurrentSession();
  			session.beginTransaction();
  			list							=	(ArrayList)session.createQuery("from VendorContractConditionDetailsTbl p where p.vendorContractHeaderTbl.contractId='"+id+"' order by p.lineItemNo").list();
  			session.getTransaction().commit();
  		}catch(Exception e){
  			log.error(e);
  			e.printStackTrace();
  		}
  		return list;
  	}
  	/**
  	 * @param id
  	 * @return list
  	 */
  	public ArrayList search(){
  		ArrayList list						=	new ArrayList();
  		try{
  			Session session 				= 	HibernateUtil.getSessionFactory().getCurrentSession();
  			session.beginTransaction();
  			list							=	(ArrayList)session.createQuery("from VendorContractItemTbl p where p.vendorContractHeaderTbl.contractId not in (select d.documentId from PurchaseOrderItemTbl d)").list();
  			session.getTransaction().commit();
  		}catch(Exception e){
  			log.error(e);
  			e.printStackTrace();
  		}
  		return list;
  	}
  	public EntityWithPageCount searchContract(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		List<VendorContractItemTbl> screeningList = 	null;
		List<VendorContractItemTbl> screeningListSize = 	null;
		try{
			Session session  			=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from VendorContractItemTbl e where e.vendorContractHeaderTbl.contractId not in (select d.documentId from PurchaseOrderItemTbl d)");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ");
				queryBuf.append(" ((UPPER(e.vendorContractHeaderTbl.contractId) like '%"+searchString+"%') or (UPPER(e.vendorContractHeaderTbl.generatedDate) like '%"+searchString+"%') or (UPPER(e.msMatServiceHeaderSpTbl.materialServiceSpId) like '%"+searchString+"%') or (UPPER(e.msMatServiceHeaderSpTbl.materialServiceDesc) like '%"+searchString+"%') or (UPPER(e.masterMaterialGroupSpTbl.materialGroupSpDesc) like '%"+searchString+"%') or (UPPER(e.masterLocationTbl.locationDesc) like '%"+searchString+"%') or (UPPER(e.masterStoreTbl.storeDesc) like '%"+searchString+"%'))");
			}
			
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by e.vendorContractHeaderTbl.contractId "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by e.vendorContractHeaderTbl.generatedDate "+sortDirection+"");
					break;
			}
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<VendorContractItemTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
}