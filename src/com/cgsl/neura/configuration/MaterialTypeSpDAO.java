package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MsMaterialTypeSpTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","rawtypes"})
public class MaterialTypeSpDAO {
	/**
     * @param Checking Duplication of values in the Group Table .
     * @return boolean.
     */
	Utility util 							= 	Utility.getInstance();
	org.apache.log4j.Logger log	=	Logger.getLogger(MaterialTypeSpDAO.class);
	public boolean checkMaterialTypeAvailability(MsMaterialTypeSpTbl bean) {
		
		ArrayList list 	 = 	new ArrayList();
		boolean flag     =   false;
		Session session  =   null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();		
			session.beginTransaction();
			String code				= 	bean.getMaterialTypeSpCode().toUpperCase();
			String description		= 	bean.getMaterialTypeSpDesc().toUpperCase();	
			StringBuffer qry		= new StringBuffer();
			if(bean.getMaterialTypeSpId()!= null){
                 qry.append(" select materialTypeSpId from MsMaterialTypeSpTbl e where ((UPPER(e.materialTypeSpCode)='"+ code+"') or (UPPER(materialTypeSpDesc)='"+description+"')) and materialTypeSpId !="+bean.getMaterialTypeSpId()+" ");		
			}else{
			   qry.append("select materialTypeSpId from MsMaterialTypeSpTbl e where (UPPER(e.materialTypeSpCode)='"+ code+"') or (UPPER(materialTypeSpDesc)='"+description+"') ");
			}
			Query objqry 		    = 	session.createQuery(qry.toString());
			list 				    =	(ArrayList) objqry.list();
			if(list!=null && list.size()>0){
				flag   	=  false; 
			}else{
				flag	=  true; 
			}
			session.getTransaction().commit();
		}catch(Exception e){
			    flag   	= 	false; 
			    util.printStackTraceMessage(e);
			    log.error(e);
				session.getTransaction().rollback();
				session.getTransaction().commit();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}		
		return flag;
	}	
	
	
	public EntityWithPageCount search(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<MsMaterialTypeSpTbl> screeningList      = 	null;
		List<MsMaterialTypeSpTbl> screeningListSize  = 	null;
		Session session                              =  null;
		try{
			boolean firstClause 		= 	true;
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MsMaterialTypeSpTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.materialTypeSpCode) like '%"+searchString+"%') or (UPPER(e.materialTypeSpDesc) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%') or (UPPER(e.updatedBy) like '%"+searchString+"%')");
				firstClause  = 	false;
			}
			String sortD=sortDirection.equals("asc") ? "desc" : "asc";
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.materialTypeSpCode "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.materialTypeSpDesc "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.generatedBy "+sortDirection+"");
					break;	
				case 4:
					queryBuf.append(" order by e.updatedBy "+sortDirection+"");
					break;	
				case 5:
					queryBuf.append(" order by e.generatedDate "+sortD+"");
					break;			
				case 6:
					queryBuf.append(" order by e.updatedDate "+sortDirection+"");
					break;					
			}
			String query       =	queryBuf.toString();
			screeningListSize  =    session.createQuery(query).list();
			Query qry          =    session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList      = (List<MsMaterialTypeSpTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
}