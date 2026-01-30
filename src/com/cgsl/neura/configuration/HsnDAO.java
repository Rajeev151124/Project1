package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterHsnGroupTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
@SuppressWarnings({"unchecked",	"rawtypes"})
public class HsnDAO {
org.apache.log4j.Logger log	=	Logger.getLogger(HsnDAO.class);
	

	public boolean checkAvailable(MasterHsnGroupTbl bean) {
		
		ArrayList<MasterHsnGroupTbl> list 	= 	new ArrayList<MasterHsnGroupTbl>();
		 Session session = 	HibernateUtil.getSessionFactory().openSession();
		 boolean flag   = false;
		  try{
			  session.beginTransaction();
			    String code 	 	= 	bean.getHsnGrpCode().toUpperCase();
				String hsnGrpDesc	=	bean.getHsnGrpDesc().toUpperCase();
				//String qry			=	"";
				//qry					=	"from MasterHsnGroupTbl e where  UPPER(e.hsnGrpDesc)='"+hsnGrpDesc+"'";
				StringBuffer qry			=	new StringBuffer();
				if(bean.getHsnGrpId() !=null){
					
					qry.append("select hsnGrpId from MasterHsnGroupTbl e where ((UPPER(e.hsnGrpCode)='"+ code+"') or (UPPER(hsnGrpDesc)='"+hsnGrpDesc+"')) and hsnGrpId!="+bean.getHsnGrpId()+"");
				}else{
					
					qry.append("select hsnGrpId from MasterHsnGroupTbl e where (UPPER(e.hsnGrpCode)='"+ code+"') or (UPPER(hsnGrpDesc)='"+hsnGrpDesc+"')");
				}
				Query objqry 		= 	session.createQuery(qry.toString());
				list 				=	(ArrayList) objqry.list();
				if(list!=null && list.size()>0){
					flag   	= 	false; 
				}else{
					flag	=	true;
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
		  return flag;	
		}
	public EntityWithPageCount search(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<MasterHsnGroupTbl> screeningList = 	null;
		int size	=	0;
		Session session							=	HibernateUtil.getSessionFactory().openSession();
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterHsnGroupTbl e ");
			
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.hsnGrpDesc) like '%"+searchString+"%') or (UPPER(e.hsnGrpCode) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%') or (UPPER(e.updatedBy) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}			
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by e.hsnGrpId "+sortDirection);
					break;
				case 1:
					queryBuf.append(" order by e.hsnGrpCode "+sortDirection);
					break;
				case 2:
					queryBuf.append(" order by e.hsnGrpDesc "+sortDirection);
					break;
				case 3:
					queryBuf.append(" order by e.generatedBy "+sortDirection);
					break;
				case 4:
					queryBuf.append(" order by e.updatedBy "+sortDirection);
					break;
				case 5:
					queryBuf.append(" order by e.generatedDate "+sortDirection);
					break;								
				case 6:
					queryBuf.append(" order by e.updatedDateTime "+sortDirection);
					break;								
				
			}
			
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.hsnGrpId) from MasterHsnGroupTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" (UPPER(e.hsnGrpDesc) like '%"+searchString+"%')  or (UPPER(e.hsnGrpCode) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%') or (UPPER(e.updatedBy) like '%"+searchString+"%')");
				firstClause1 		= 	false;
			}
			
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize != null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<MasterHsnGroupTbl>) qry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
	     }finally{
			if(session.isOpen()){
				session.close();
			}
	     }
		return new EntityWithPageCount(screeningList, size);
	}
	
	public ArrayList<MasterHsnGroupTbl> display(int hsnGrpId)	{
		
		Session session = null;
		ArrayList<MasterHsnGroupTbl> list 	=	new ArrayList<MasterHsnGroupTbl>();
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			String qry 			= 	"from MasterHsnGroupTbl e where e.hsnGrpId='"+hsnGrpId+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterHsnGroupTbl>) objqry.list();
			session.getTransaction().commit();
		} catch (Exception e) {	
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;	
	}
}

