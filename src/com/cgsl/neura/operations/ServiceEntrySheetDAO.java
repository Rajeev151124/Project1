package com.cgsl.neura.operations;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterCostCenterTbl;
import com.cgsl.neura.bean.MasterGlAccountTbl;
import com.cgsl.neura.bean.PurchaseOrderItemTbl;
import com.cgsl.neura.bean.ServiceEntrySheetItemTbl;
import com.cgsl.neura.bean.ServiceEntrySheetVO;
import com.cgsl.neura.bean.ServiceSearchVO;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","rawtypes"})
public class ServiceEntrySheetDAO {
	       Utility util = Utility.getInstance();
	       org.apache.log4j.Logger log	=	Logger.getLogger(ServiceEntrySheetDAO.class);
	public ArrayList ServiceSearch(String poid) {
		   ArrayList list1=new ArrayList();
		   Session session = null;
		   try{
			   session = HibernateUtil.getSessionFactory().openSession();
	   		   session.beginTransaction();
	   		   String qry	=	"from PurchaseOrderItemTbl po where po.masterItemCategoryTbl.itemCategoryId=1002 and po.purchaseOrderTbl.poId='"+poid+"'";
	   		   Query query	=	session.createQuery(qry);
	   		   Iterator it =query.iterate();
	   		   while (it.hasNext()) {
	   			   	PurchaseOrderItemTbl type = (PurchaseOrderItemTbl) it.next();
	   			   	ServiceSearchVO list =	new ServiceSearchVO();
	   			   	list.setPo_id(type.getPurchaseOrderTbl().getPoId());
	   			   	list.setLineItemNo(type.getLineItemNo());
	   			   	list.setMaterialid(type.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().toString());
	   			   	list.setMatdesc(type.getMaterialServiceDesc());
	   			   	list.setGrossprice(Double.parseDouble(type.getPrice().toString()));
	   			   	list.setUomdesc(type.getMasterUomTbl().getUomDesc());
	   			   	list.setUomid(type.getMasterUomTbl().getUomId().toString());
	   			 list1.add(list);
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
		return list1;
	}
	
	public void getListItems(HttpServletRequest request) {    
			HttpSession sess=request.getSession(false);          
			ArrayList glaccountlist=new ArrayList();
			ArrayList costcenterlist=new ArrayList();
			Session session1 = null;
			try {
				ServiceEntrySheetVO gllist=null;
				ServiceEntrySheetVO costlist=null;	
				session1 = HibernateUtil.getSessionFactory().openSession();
				session1.beginTransaction();
				String glString = "from MasterGlAccountTbl";
				Query query	=	session1.createQuery(glString);
		   		Iterator it =query.iterate();
		   		while (it.hasNext()) {
		   			   MasterGlAccountTbl gl =(MasterGlAccountTbl)it.next();
		   			   gllist=new ServiceEntrySheetVO();
		   			   gllist.setGlAccountId(gl.getGlAccountId().toString());
		   			   gllist.setGlAccountDesc(gl.getGlAccountShortDesc());
					   glaccountlist.add(gllist);
		   		}
		   		String costCrString = "from MasterCostCenterTbl";
				Query query2	=	session1.createQuery(costCrString);
		   		Iterator it2 =query2.iterate();
		   		while (it2.hasNext()) {
		   			   MasterCostCenterTbl cost =(MasterCostCenterTbl)it2.next();
		   			   costlist=new ServiceEntrySheetVO();
		   			   costlist.setCostcenterId(cost.getCostCenterId().toString());
		   			   costlist.setCostcenterDesc(cost.getCostCenterShortDesc());
		   			   costcenterlist.add(costlist);
		   	   }  
		       session1.getTransaction().commit();
			   sess.setAttribute("costcenterlist",costcenterlist);
		       sess.setAttribute("glaccountlist",glaccountlist);
		  }catch(Exception e){
			session1.getTransaction().rollback();
			log.error(e);
		  }finally{
			  if(session1.isOpen()){
				  session1.close();
			  }
		  }
	}
	
	
	public ArrayList serviceSheetSearch(String entryno,HttpServletRequest request) {
			ServiceEntrySheetVO list=null;
		    ArrayList fetchlist=new ArrayList();
		    ServiceEntrySheetVO bean = new ServiceEntrySheetVO();
		    Session session = HibernateUtil.getSessionFactory().openSession();
		    try {
				 session.beginTransaction();
				 String qString	=	"select i.purchaseOrderTbl.poId,i.serviceEntrySheetHeaderTbl.entrySheetNo,i.lineItemNo," +
									"i.masterCostCenterTbl.costCenterId,i.serviceEntrySheetHeaderTbl.approval,i.serviceEntrySheetHeaderTbl.generatedBy,i.serviceEntrySheetHeaderTbl.generatedDate," +
									"i.serviceEntrySheetHeaderTbl.generatedTime,p.msMatServiceHeaderSpTbl.materialServiceSpId," +
									"p.msMatServiceHeaderSpTbl.materialDesc,i.poQuantity,p.masterUomTbl.uomId,p.price,p.masterUomTbl.uomDesc " +
									" from PurchaseOrderItemTbl p,ServiceEntrySheetItemTbl i where i.serviceEntrySheetHeaderTbl.entrySheetNo='"+entryno+"' and i.lineItemNo=p.lineItemNo " +
									"and i.purchaseOrderTbl.poId=p.purchaseOrderTbl.poId and  i.serviceEntrySheetHeaderTbl.approval=0";
				ArrayList  arrayList	=(ArrayList)session.createQuery(qString).list();
				for (int i = 0; i < arrayList.size(); i++) {
					Object[] objects	=(Object[])arrayList.get(i);
					list=new ServiceEntrySheetVO();
					list.setPo_id(objects[0].toString());
					list.setEntrysheetno(objects[1].toString());
					list.setLineItemNo(Integer.parseInt(objects[2].toString()));
					//list.setGlAccountId(objects[3].toString());
					list.setCostcenterId(objects[3].toString());
					if(objects[4].equals(1)){
						list.setApproval(true);
						bean.setApproval(true);
					}else{
						list.setApproval(false);
						bean.setApproval(false);
					}
					list.setMaterialid(objects[8].toString());
					list.setMatdesc(objects[9].toString());
					list.setQuantity(Integer.parseInt(objects[10].toString()));
					list.setGrossprice(Double.parseDouble(objects[12].toString()));
					list.setUomdesc(objects[13].toString());
					bean.setPo_id(objects[0].toString());
					fetchlist.add(list);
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
			 request.setAttribute("ServiceSheetSearchForm",bean);
			return fetchlist;
   }
	
	public EntityWithPageCount search(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		List<ServiceEntrySheetItemTbl> screeningList = 	null;
		List<ServiceEntrySheetItemTbl> screeningListSize = 	null;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try{
			boolean firstClause 		= 	true;
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from ServiceEntrySheetItemTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.serviceEntrySheetHeaderTbl.entrySheetNo) like '%"+searchString+"%') or (UPPER(e.purchaseOrderTbl.poId) like '%"+searchString+"%') or (UPPER(e.poQuantity) like '%"+searchString+"%') or (UPPER(e.serviceEntrySheetHeaderTbl.generatedDate) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by e.serviceEntrySheetHeaderTbl.entrySheetNo "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by e.purchaseOrderTbl.poId "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.serviceEntrySheetHeaderTbl.generatedDate "+sortDirection+"");
					break;	
			}
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<ServiceEntrySheetItemTbl>) qry.list();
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
