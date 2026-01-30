package com.cgsl.neura.administration;

import java.util.List;
import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;
import com.cgsl.neura.bean.BookBedTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
@SuppressWarnings({"unchecked"})
public class CancelBedDAO{
	org.apache.log4j.Logger log					=	Logger.getLogger(CancelBedDAO.class);
	/**
	 * @param seabean
	 * @param tablename
	 * @return list
	 */
	public EntityWithPageCount searchBedsForCancel(int nursingId,int floorId,String patId, Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		List<BookBedTbl> screeningList 	= 	null;
		int size	=	0;
		Session session  				=	HibernateUtil.getSessionFactory().openSession();		
		try{				
			session.beginTransaction();
			StringBuffer queryBuf  				= 	new StringBuffer("from BookBedTbl b where  b.cancelFlag=0 and b.masterBedTbl.currentStatus='B' and (b.episodeDetailsTbl.episodeId is null or b.turnAroundNurseTbl.status='Bed Assigned')");
			StringBuffer queryBuf1  			= 	new StringBuffer("select count(b.bookingId) from BookBedTbl b where  b.cancelFlag=0 and b.masterBedTbl.currentStatus='B' and (b.episodeDetailsTbl.episodeId is null or b.turnAroundNurseTbl.status='Bed Assigned') ");
			if(patId!=null && !patId.equals("")){
				queryBuf.append(" and  b.patientDetailsTbl.patientId='"+patId+"' ");
				queryBuf1.append(" and  b.patientDetailsTbl.patientId='"+patId+"' ");
			}
			if(nursingId !=0){
				queryBuf.append(" and b.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationId="+nursingId+" ");
				queryBuf1.append(" and b.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationId="+nursingId+" ");
			}
			if(floorId!=0){
				queryBuf.append(" and  b.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorId="+floorId+" ");
				queryBuf1.append(" and  b.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorId="+floorId+" ");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ((UPPER(b.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(b.patientDetailsTbl.lastName) like '%"+searchString+"%') or " +
						"(UPPER(b.masterRateTypeTbl.rateTypeDesc) like '%"+searchString+"%') or" +
								" (UPPER(b.masterBedTbl.bedName) like '%"+searchString+"%') " +
								" or (UPPER(b.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%') " +
								" or (UPPER(b.patientDetailsTbl.patientId) like '%"+searchString+"%'))");
				queryBuf1.append(" and ((UPPER(b.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(b.patientDetailsTbl.lastName) like '%"+searchString+"%') or " +
						"(UPPER(b.masterRateTypeTbl.rateTypeDesc) like '%"+searchString+"%') or" +
								" (UPPER(b.masterBedTbl.bedName) like '%"+searchString+"%') " +
								" or (UPPER(b.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%')" +
								" or (UPPER(b.patientDetailsTbl.patientId) like '%"+searchString+"%'))");
			}
			
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by b.turnAroundNurseTbl.tatNurseId "+sortD+"");
					break;
				case 1:
					queryBuf.append(" order by b.patientDetailsTbl.patientId "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by b.patientDetailsTbl.firstName "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by b.patientDetailsTbl.masterGenderTbl.genderDesc "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by b.masterBedTbl.bedName "+sortDirection+"");
					break;
				case 7:
					queryBuf.append(" order by b.masterRateTypeTbl.rateTypeDesc "+sortDirection+"");
					break;
				case 8:
					queryBuf.append(" order by b.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorDesc "+sortDirection+"");
					break;
				case 9:
					queryBuf.append(" order by b.episodeDetailsTbl.episodeId "+sortDirection+"");
					break;
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<BookBedTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
		         if(session.isOpen()){
			session.close();
		         }
		}
		return new EntityWithPageCount(screeningList, size);
	}
}