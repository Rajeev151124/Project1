package com.cgsl.neura.operations;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Session;

import com.cgsl.neura.bean.QuotationVO;
import com.cgsl.neura.bean.RequestForQuotationItemTbl;
import com.cgsl.neura.login.HibernateUtil;
@SuppressWarnings({"unchecked","rawtypes","unlikely-arg-type"})
public class PricingComparisionDAO {
	
	ArrayList rfq = new ArrayList();
	org.apache.log4j.Logger log						=	Logger.getLogger(PricingComparisionDAO.class);
	public ArrayList getRFQByPR(QuotationVO qvo){
		ArrayList rfqlist = new ArrayList();
		String sql="";
		Session session = HibernateUtil.getSessionFactory().openSession();
		if(!qvo.getFromprid().equals("") && !qvo.getToprid().equals("")){
			sql="select r.rfqId from RequestForQuotationTbl r where r.documentId between '"+qvo.getFromprid()+"' and '"+qvo.getToprid()+"' order by r.rfqId";
		}else{
			if(!qvo.getFromprid().equals("")){
				sql="select r.rfqId from RequestForQuotationTbl r where r.documentId='"+qvo.getFromprid()+"'";
			}
			if(!qvo.getToprid().equals("")){
				sql="select r.rfqId from RequestForQuotationTbl r where r.documentId='"+qvo.getToprid()+"'";
			}
		}
		try{
			session.beginTransaction();
			List lit =session.createQuery(sql).list();
			for (int i = 0; i < lit.size(); i++) {
				if(lit.get(i)!=null){
					rfqlist.add(lit.get(i));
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
		return rfqlist;
	}
	
	public ArrayList getRFQList(String rfqid){
			ArrayList rfq = new ArrayList();
			String sql="";
			Session session = HibernateUtil.getSessionFactory().openSession();
			sql="from RequestForQuotationItemTbl r where r.requestForQuotationTbl.rfqId='"+rfqid+"'";
			try{
				session.beginTransaction();
				Iterator it =session.createQuery(sql).list().iterator();
				while (it.hasNext()) {
					QuotationVO qvo = new QuotationVO();
					RequestForQuotationItemTbl type = (RequestForQuotationItemTbl) it.next();
					if(type.getPrice()!=null && !type.getPrice().equals("")){
						qvo.setPrice(type.getPrice().toString());
					}
					if(type.getDeliveryDate()!=null && !type.getDeliveryDate().equals("")){
						qvo.setDeliveryDate(type.getDeliveryDate().toString());
					}
					if(type.getMsMatServiceHeaderSpTbl()!=null && type.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()!=null){
						qvo.setMaterialid(type.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().toString());
					}
					if(type.getRequestForQuotationTbl()!=null && type.getRequestForQuotationTbl().getMasterVendorTbl()!=null){
						qvo.setVendorid(type.getRequestForQuotationTbl().getMasterVendorTbl().getVendorId().toString());
					}
					rfq.add(qvo);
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
		return rfq;
	}
	
	public ArrayList GetRF_QList(QuotationVO vo){
			String sql="";
			ArrayList rfq_list = new ArrayList();
			Session session = HibernateUtil.getSessionFactory().openSession();
			sql="from RequestForQuotationItemTbl r where r.requestForQuotationTbl.rfqId >='"+vo.getFromrfqid()+"' and r.requestForQuotationTbl.rfqId <='"+vo.getTorfqid()+"'";
			try{
				session.beginTransaction();
				Iterator it =session.createQuery(sql).list().iterator();
				while (it.hasNext()) {
					QuotationVO qvo = new QuotationVO();
					RequestForQuotationItemTbl type = (RequestForQuotationItemTbl) it.next();
					if(type.getPrice()!=null && !type.getPrice().equals("")){
						qvo.setPrice(type.getPrice().toString());
					}
					if(type.getDeliveryDate()!=null && !type.getDeliveryDate().equals("")){
						qvo.setDeliveryDate(type.getDeliveryDate().toString());
					}
					if(type.getMsMatServiceHeaderSpTbl()!=null && type.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()!=null){
						qvo.setMaterialid(type.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().toString());
					}
					if(type.getRequestForQuotationTbl()!=null && type.getRequestForQuotationTbl().getMasterVendorTbl()!=null){
						qvo.setVendorid(type.getRequestForQuotationTbl().getMasterVendorTbl().getVendorId().toString());
					}
					rfq_list.add(qvo);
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
		return rfq_list;
	}
	
  public ArrayList GetRFQListByCollectiveNo(QuotationVO vo){
	  
	  String sql="";
		ArrayList rfq_list = new ArrayList();
		Session session = HibernateUtil.getSessionFactory().openSession();
		sql="from RequestForQuotationItemTbl r where r.requestForQuotationTbl.collectiveNo = "+vo.getCollectiveNo();
		try{
			session.beginTransaction();
			Iterator it =session.createQuery(sql).list().iterator();
			while (it.hasNext()) {
				QuotationVO qvo = new QuotationVO();
				RequestForQuotationItemTbl type = (RequestForQuotationItemTbl) it.next();
				if(type.getPrice()!=null && !type.getPrice().equals("")){
					qvo.setPrice(type.getPrice().toString());
				}
				if(type.getDeliveryDate()!=null && !type.getDeliveryDate().equals("")){
					qvo.setDeliveryDate(type.getDeliveryDate().toString());
				}
				if(type.getMsMatServiceHeaderSpTbl()!=null && type.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()!=null){
					qvo.setMaterialid(type.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().toString());
				}
				if(type.getRequestForQuotationTbl()!=null && type.getRequestForQuotationTbl().getMasterVendorTbl()!=null && type.getRequestForQuotationTbl().getMasterVendorTbl().getVendorId()!=null){
					qvo.setVendorid(type.getRequestForQuotationTbl().getMasterVendorTbl().getVendorId().toString());
				}
				if(type.getRequestForQuotationTbl()!=null && type.getRequestForQuotationTbl().getRfqId()!=null){
					qvo.setFromrfqid(type.getRequestForQuotationTbl().getRfqId());
				}
				rfq_list.add(qvo);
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
	return rfq_list;
  }
}
