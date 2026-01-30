package com.cgsl.neura.inventory;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.GeneralOrderConsumptionTbl;
import com.cgsl.neura.bean.IndentVO;
import com.cgsl.neura.bean.InventoryBatchTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","rawtypes","unlikely-arg-type"})
public class IndentDAO {
	Utility util				=	Utility.getInstance();
	org.apache.log4j.Logger log	=	Logger.getLogger(IndentDAO.class);	
	SimpleDateFormat sdf		=	new SimpleDateFormat("yyyy-MM-dd");
	public Integer getPatientCategory(String patientId) {		
		Session session 				= 	null;
		Integer id         				=   0;
		try {
			session  					=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			id							=	(Integer)session.createQuery("select p.masterPatientcategoryTbl.patientCategoryId from PatientDetailsTbl p where p.patientId='"+patientId+"'").uniqueResult();	
			session.getTransaction().commit();
		}catch (Exception e) {	
			session.getTransaction().rollback();
			log.error(e);
	    }finally{
	    	if(session.isOpen()){
	    		session.close();
	    	}
	    }
		return id;
	}
	
	public String getProfitCenter(String materialServiceId) {
		String profitCenter	=	"";
		Session session	=	null;
		try {
			session 					=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			profitCenter 	=	(String)session.createQuery("select e.msProfitCenterSpTbl.profitCenterSpId from MsPcPlantAssgnSpTbl e where e.msMatServiceHeaderSpTbl.materialServiceSpId='"+materialServiceId+"'").uniqueResult();
			session.getTransaction().commit();
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
			
		}finally{
	    	if(session.isOpen()){
	    		session.close();
	    	}
	    }
		return profitCenter;
	}
	public String updateIndentMaterialStockForSaleRConsumption(ArrayList list,String storeId,String genBy){
		boolean save				=	false;
		int totalOrderQty			=	0;
		String indentClearenceNo 	=	"";
		try{
	        for(int i=0;i<list.size();i++){
	        	IndentVO	bean	=	(IndentVO)list.get(i);
	        	totalOrderQty		=	getTotalQty(bean.getMaterialId(),bean.getBatchNo(),storeId);
	        	if(totalOrderQty>0 && totalOrderQty>=bean.getReqQuant()){
		        	long updatedQty		=	totalOrderQty-(bean.getReqQuant().longValue());
		        	if(i<=list.size()){
		        		save	=	stockIssue(bean.getMaterialId(),bean.getBatchNo(),bean.getReqQuant().longValue(),storeId,updatedQty);
		        	}
	        	}
	        }
	        if(save==true){
	        	 indentClearenceNo	=	"Success";
	        }else{
	        	indentClearenceNo	=	"Failure";
	        }
	    }catch(Exception e){
	    	e.printStackTrace();
			log.error(e);
		}
		return indentClearenceNo;
	}
	
	//Added For Indent
	public boolean stockIssue(String matId,String batchNo,long issueQty,String storeId,long updatedQty) {
		boolean flag 						= 	false;
		Session session					= 	HibernateUtil.getSessionFactory().openSession();
		try {			
			session.beginTransaction();
			String hqlQuery 				= 	"update InventoryBatchTbl inv set inv.quantity='"+updatedQty+"' where inv.msMatServiceHeaderSpTbl.materialServiceSpId='"+matId+"' and inv.batchNo='"+batchNo+"' and inv.masterStoreTbl.storeId='"+storeId+"'";
			Query queryobj 					=	session.createQuery(hqlQuery);
			int i 							=	queryobj.executeUpdate();
			session.getTransaction().commit();
			if(i>0) {
				flag 						=	true;
			}
		} catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
		         if(session.isOpen()){
			session.close();
		         }
		}
		return flag;
	}
	
	public Integer getTotalQty(String matId,String batchNo,String storeId){
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		int ihbean	=	0;
		try {
			session.beginTransaction();
			Object obj								=	(Object)session.createQuery("select inv.quantity from InventoryBatchTbl inv where inv.msMatServiceHeaderSpTbl.materialServiceSpId='"+matId+"' and inv.batchNo='"+batchNo+"' and inv.masterStoreTbl.storeId='"+storeId+"'").uniqueResult();
			if(obj!=null && !obj.toString().equals("")){
				ihbean	=	Integer.parseInt(obj.toString());
			}
			session.getTransaction().commit();
		}catch (Exception e) {	
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return ihbean;
	}
	public String returnIndentMaterialStockForSaleRConsumption(ArrayList list,String storeId,String genBy){
		boolean save				=	false;
		int totalOrderQty			=	0;
		String indentClearenceNo 	=	"";
		try{
	        for(int i=0;i<list.size();i++){
	        	
	        	IndentVO	bean	=	(IndentVO)list.get(i);
	        	totalOrderQty		=	getTotalQty(bean.getMaterialId(),bean.getBatchNo(),storeId);
	        	long updatedQty		=	totalOrderQty+(bean.getRetQuant().longValue());
	        	if(i<=list.size()){
	        			save	=	stockIssue(bean.getMaterialId(),bean.getBatchNo(),bean.getRetQuant().longValue(),storeId,updatedQty);
	        	}
	        }
	        if(save==true){
	        	 indentClearenceNo	=	"Success";
	        }else{
	        	indentClearenceNo	=	"Failure";
	        }
	    }catch(Exception e){
	    	e.printStackTrace();
			log.error(e);
		}
		return indentClearenceNo;
	}
	public EntityWithPageCount searchIndent(Date fromDate,Date toDate,String fromStore,Long indentID,String status,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat,Integer loginUserStoreCode) {
		SimpleDateFormat sdf				=	new SimpleDateFormat(datFormat);
		List<Object[]> screeningList		= 	null;
		Date   tDate 						= 	null;
		int listSize						=	0;
		boolean Clause = true;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			
			
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			StringBuffer queryBuf  			= 	new StringBuffer("select i.indentHeaderTbl.indentHeaderId,i.msMatServiceHeaderSpTbl.materialServiceSpId,i.description,i.msMatServiceHeaderSpTbl.masterBaseUnitTbl.baseUnitDesc,i.requiredQuantity,i.generatedTime,i.generatedBy,i.indentHeaderTbl.masterStoreTblforfromstore.storeDesc,i.issueQty from IndentItemTbl i where i.indentHeaderTbl.status in ('pending','Issued','Partial Issued','Rejected') ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and i.generatedDate >= '"+sdf.format(fromDate)+"' and   i.generatedDate <= '"+sdf.format(tDate)+"'");
				Clause = false;
			}else{
				queryBuf.append(" and i.generatedDate >= '"+util.getCurrentServerDate()+"'");
				Clause = false;
			}
			if(fromStore!=null && !fromStore.equals("")){
				queryBuf.append(Clause ? " where " : " and ");
				queryBuf.append(" i.store='"+fromStore+"' ");
				Clause = false;
			}
			if(indentID!=null && !indentID.equals("") && indentID!=0){
				queryBuf.append(Clause ? " where " : " and ");
				queryBuf.append(" i.indentHeaderTbl.indentHeaderId='"+indentID+"'");
				Clause = false;
			}
			if(searchString!=null && !searchString.equals("")){
				//queryBuf.append(" and((UPPER(i.masterFromStoreTbl.storeDesc) like '%"+searchString+"%') or (UPPER(i.masterToStoreTbl.storeDesc) like '%"+searchString+"%') or (UPPER(i.indentHeaderId) like '%"+searchString+"%')   or (UPPER(i.status) like '%"+searchString+"%'))");
				queryBuf.append(" and ( ("+util.getTimeFunction()+"(i.indentHeaderTbl.indentHeaderId) like '%"+searchString+"%') or (UPPER(i.msMatServiceHeaderSpTbl.materialServiceSpId) like '%"+searchString+"%') or (UPPER(i.description) like '%"+searchString+"%') or (UPPER(i.msMatServiceHeaderSpTbl.masterBaseUnitTbl.baseUnitDesc) like '%"+searchString+"%') or (UPPER(i.indentHeaderTbl.masterStoreTblforfromstore.storeDesc) like '%"+searchString+"%')  )");
			}
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by i.indentHeaderTbl.indentHeaderId "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by i.msMatServiceHeaderSpTbl.materialServiceSpId "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by i.msMatServiceHeaderSpTbl.masterBaseUnitTbl.baseUnitDesc "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by i.msMatServiceHeaderSpTbl.masterBaseUnitTbl.baseUnitDesc  "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by i.requiredQuantity "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by i.generatedDate "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by i.generatedBy "+sortDirection+"");
					break;
				case 7:
					queryBuf.append(" order by i.indentHeaderTbl.masterStoreTblforfromstore.storeDesc"+sortDirection+"");
					break;
				case 8:
					queryBuf.append(" order by  i.issueQty "+sortDirection+"");
					break;
			}
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(i.indentItemId)  from IndentItemTbl  i where  i.indentHeaderTbl.status in ('pending','Issued','Partial Issued','Rejected') " );	
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(" and   i.generatedDate >= '"+sdf.format(fromDate)+"' and i.generatedDate <= '"+sdf.format(tDate)+"'");
				Clause = false;
			}else{
				queryBuf1.append(" and  i.generatedDate >= '"+util.getCurrentServerDate()+"'");
				Clause = false;
			}
			if(fromStore!=null && !fromStore.equals("")){
				queryBuf1.append(Clause ? " where " : " and ");
				queryBuf1.append(" i.store='"+fromStore+"' ");
				Clause = false;
			}
			
			if(indentID!=null && !indentID.equals("") && indentID!=0){
				queryBuf1.append(Clause ? " where " : " and ");
				queryBuf1.append(" i.indentHeaderTbl.indentHeaderId='"+indentID+"'");
				Clause = false;
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and ( ("+util.getTimeFunction()+"(i.indentHeaderTbl.indentHeaderId) like '%"+searchString+"%') or (UPPER(i.msMatServiceHeaderSpTbl.materialServiceSpId) like '%"+searchString+"%') or (UPPER(i.description) like '%"+searchString+"%') or (UPPER(i.msMatServiceHeaderSpTbl.masterBaseUnitTbl.baseUnitDesc) like '%"+searchString+"%') or (UPPER(i.indentHeaderTbl.masterStoreTblforfromstore.storeDesc) like '%"+searchString+"%')  )");
			}
			
			Long size				=   (Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(size!=null){
				listSize			=	size.intValue();
			}
			String query			=	queryBuf.toString();
			
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			
			screeningList = (List<Object[]>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		
		return new EntityWithPageCount(screeningList,listSize);
	}
	
	public String  saveAndUpdateStockOfGeneralOrderProcess(ArrayList<IndentVO> list,ArrayList<GeneralOrderConsumptionTbl> gocList,ArrayList<EpisodeServiceRenderedTbl> epsList,String storeId) {
		String status = "Issued Successfully";
		Session session = HibernateUtil.getSessionFactory().openSession();
		ArrayList<String> negativeList = new ArrayList<String>();
		ArrayList<Integer> serviceIdsList = new ArrayList<Integer>();
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd");
		String expDate = "";
		try {
			session.beginTransaction();
			if(list!=null && list.size()>0){
				for (IndentVO bean : list) {
					expDate = sdf1.format(sdf.parse(bean.getExpDate()));
					InventoryBatchTbl inventory = (InventoryBatchTbl)session.createQuery("from InventoryBatchTbl inv where inv.msMatServiceHeaderSpTbl.materialServiceSpId='"+bean.getMaterialId()+"' and inv.batchNo='"+bean.getBatchNo()+"' and inv.masterStoreTbl.storeId='"+storeId+"' and inv.expDate='"+expDate+"' ").setMaxResults(1).uniqueResult();
					if(inventory!=null && inventory.getQuantity()>=bean.getReqQuant()){
						inventory.setQuantity(inventory.getQuantity()-bean.getReqQuant());
						session.update(inventory);
					}else{
						negativeList.add(bean.getMaterialId());
						if(status.equalsIgnoreCase("Issued Successfully")){
							status = status+" except the following materials "+bean.getMaterialName();
						}else{
							status = status+", "+bean.getMaterialName();
						}
						
					}
				}
			}
			if(epsList!=null && epsList.size()>0){
				for(EpisodeServiceRenderedTbl esr:epsList){
					if(esr.getMsMatServiceHeaderSpTbl()!=null && negativeList!=null && negativeList.size()>0 && negativeList.contains(esr.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId())){
						//for this related MaterialId stock was not updated so we are not saving that materialId info in EpisodeServiceRenderedTbl
					}else{
						session.save(esr);
						serviceIdsList.add(esr.getServiceRenderedId());
					}
				}
			}
			if(gocList!=null && gocList.size()>0){
				int i	=	0;
				EpisodeServiceRenderedTbl	epi	=	null;
				for(GeneralOrderConsumptionTbl gocl:gocList){
					if(gocl.getMsMatServiceHeaderSpTblByMaterialServiceSpId()!=null && negativeList!=null && negativeList.size()>0 && negativeList.contains(gocl.getMsMatServiceHeaderSpTblByMaterialServiceSpId().getMaterialServiceSpId())){
						
					}else{
						if(serviceIdsList!=null && serviceIdsList.size()>0){
							epi	=	new EpisodeServiceRenderedTbl();
							epi.setServiceRenderedId(serviceIdsList.get(i));
						}
						gocl.setEpisodeServiceRenderedTbl(epi);
						session.save(gocl);
						i++;
					}
				}
			}
			session.getTransaction().commit();
		} catch(Exception e) {
			status = "Failed to Issue";
			util.printStackTraceMessage(e);
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return status;
	}
}