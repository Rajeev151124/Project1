package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterSetTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

/**
 * @author shravani
 *
 */
@SuppressWarnings({"unchecked"})
public class SetDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(SetDAO.class);
	Utility util = Utility.getInstance();
	

	/**
	 * To Check  code Available 
	 * @param bean
	 * @return
	 */
	public ArrayList<MasterSetTbl> checkAvailable(MasterSetTbl bean) {
		
		ArrayList<MasterSetTbl> list 	= 	new ArrayList<MasterSetTbl>();
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String qry			=	"";
			if(bean!=null){
				if(bean.getSetId()!=null){
					qry					=	"from  MasterSetTbl e where ((UPPER(e.setCode)='"+bean.getSetCode().toUpperCase()+"') or (UPPER(e.setDesc)='"+bean.getSetDesc().toUpperCase()+"')) and e.setId!="+bean.getSetId();
				}else{
					qry					=	"from  MasterSetTbl e where (UPPER(e.setCode)='"+bean.getSetCode().toUpperCase()+"') or (UPPER(e.setDesc)='"+bean.getSetDesc().toUpperCase()+"')";
				}
				
				Query objqry 		= 	session.createQuery(qry);
				list 				=	(ArrayList<MasterSetTbl>) objqry.list();
			}
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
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
	 * To Displaymaterial based on  id
	 * @param reactionId
	 * @author shravani
	 * @return
	 */
	public ArrayList<MasterSetTbl> display(long setId)	{
		
		ArrayList<MasterSetTbl> list 	=	new ArrayList<MasterSetTbl>();
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String qry 			= 	"from MasterSetTbl e where e.setId='"+setId+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterSetTbl>) objqry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			session.getTransaction().rollback();
			log.error(e);
	     }finally{
			if(session.isOpen()){
				session.close();
			}
	     }
		return list;	
	}

	public EntityWithPageCount search(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<MasterSetTbl> screeningList 		= 	null;
		List<MasterSetTbl> screeningListSize 	= 	null;
		Session session  						=	HibernateUtil.getSessionFactory().openSession();
		try{
			boolean firstClause 		= 	true;
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterSetTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.setDesc) like '%"+searchString+"%') or (UPPER(e.setCode) like '%"+searchString+"%') or (UPPER(e.masterSterilizationTbl.sterlDesc) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.setCode "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.setDesc "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.masterSterilizationTbl.sterlId "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.generatedBy "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.updatedBy "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by e.generatedDate "+sortDirection+"");
					break;
				default:
					queryBuf.append(" order by e.setId desc");
					break;
			}
			String query			=	queryBuf.toString();
			
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<MasterSetTbl>) qry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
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
