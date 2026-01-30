package com.cgsl.neura.operations;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.PurchaseRequistionItemTbl;
import com.cgsl.neura.bean.RequestForQuotationItemTbl;
import com.cgsl.neura.bean.RequestForQuotationTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

/**
 * Jan 9, 2013
 * @author anil.kumar
 * @version
 */
@SuppressWarnings({"unchecked","rawtypes"})
public class RequestForQuotationDAO {
	Utility util 				= 	Utility.getInstance();
	org.apache.log4j.Logger log	=	Logger.getLogger(RequestForQuotationDAO.class);
	/**
	 * @param bean
	 * @return list
	 */
	public ArrayList<PurchaseRequistionItemTbl> selectPurchaserequestDetails(RequestForQuotationTbl bean) {
		ArrayList<PurchaseRequistionItemTbl> prList=new ArrayList<PurchaseRequistionItemTbl>();
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			prList=(ArrayList<PurchaseRequistionItemTbl>)session.createQuery("from PurchaseRequistionItemTbl p where p.purchaseRequistionTbl.prId='"+bean.getDocumentId()+"'").list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return prList;
	}
	
	public ArrayList validRFQ(String rfqId) {
		ArrayList list 	= 	new ArrayList();
		Session session = 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String qry			=	"from RequestForQuotationTbl where rfqId='"+rfqId+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList) objqry.list();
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
	
	/**
	 * @param bean
	 * @return list
	 */
	public ArrayList<RequestForQuotationItemTbl> rfqForDisplay(RequestForQuotationTbl bean) {
		ArrayList<RequestForQuotationItemTbl> list=new ArrayList<RequestForQuotationItemTbl>();
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			list=(ArrayList<RequestForQuotationItemTbl>)session.createQuery("from RequestForQuotationItemTbl p where p.requestForQuotationTbl.rfqId='"+bean.getRfqId()+"'").list();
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
	/**
  	 * @param id
  	 * @return list
  	 */
  	public ArrayList search(){
  		ArrayList list						=	new ArrayList();
  		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
  		try{
  			session.beginTransaction();
  			list							=	(ArrayList)session.createQuery("from RequestForQuotationItemTbl p where p.requestForQuotationTbl.rfqId not in (select d.documentId from PurchaseOrderItemTbl d) and p.requestForQuotationTbl.rfqId not in (select d.documentId from VendorContractHeaderTbl d)").list();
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
  	
  	public EntityWithPageCount searchRFQ(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		List<RequestForQuotationItemTbl> screeningList = 	null;
		List<RequestForQuotationItemTbl> screeningListSize = 	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from RequestForQuotationItemTbl e where e.requestForQuotationTbl.rfqId not in (select d.documentId from PurchaseOrderItemTbl d) and e.requestForQuotationTbl.rfqId not in (select d.documentId from VendorContractHeaderTbl d) ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ");
				queryBuf.append(" ((UPPER(e.requestForQuotationTbl.rfqId) like '%"+searchString+"%') or (UPPER(e.requestForQuotationTbl.generatedDate) like '%"+searchString+"%') or (UPPER(e.msMatServiceHeaderSpTbl.materialServiceSpId) like '%"+searchString+"%') or (UPPER(e.materialServiceDesc) like '%"+searchString+"%') or (UPPER(e.requestForQuotationTbl.masterVendorTbl.vendorDesc) like '%"+searchString+"%') or (UPPER(e.masterLocationTbl.locationDesc) like '%"+searchString+"%') or (UPPER(e.masterStoreTbl.storeDesc) like '%"+searchString+"%') or (UPPER(e.requestForQuotationTbl.collectiveNo) like '%"+searchString+"%'))");
			}
			
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by e.requestForQuotationTbl.rfqId "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by e.requestForQuotationTbl.generatedDate "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.msMatServiceHeaderSpTbl.materialServiceSpId "+sortDirection+"");
					break;	
				case 3:
					queryBuf.append(" order by e.materialServiceDesc "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.requestForQuotationTbl.masterVendorTbl.vendorDesc "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.masterLocationTbl.locationDesc "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by e.masterStoreTbl.storeDesc "+sortDirection+"");
					break;	
			}
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<RequestForQuotationItemTbl>) qry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
}