package com.cgsl.neura.operations;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import org.apache.log4j.Logger;
import org.hibernate.Session;

/*import com.cgsl.neura.bean.MasterMaterialServiceHeaderTbl;*/
import com.cgsl.neura.bean.MsMatServiceHeaderSpTbl;
import com.cgsl.neura.bean.StockReservationHeaderTbl;
import com.cgsl.neura.bean.StockReservationItemTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","rawtypes"})
public class StockRequisitionDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(StockRequisitionDAO.class);
		Utility util = Utility.getInstance();
	public ArrayList searchStocks(StockReservationHeaderTbl reserve) {
		ArrayList listStock=new ArrayList();	
		ArrayList list	=	new ArrayList();
		Session session	=	null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			Date	date	=	new Date();
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
			if(reserve!=null){
				String sql	=	"select e.patientDetailsTbl.patientId,e.episodeDetailsTbl.episodeId,e.msMatServiceHeaderSpTbl.materialServiceSpId,e.msMatServiceHeaderSpTbl.materialDesc,e.masterMaterialGroupSpTbl.materialGroupSpId,e.quantity,s.totalStock from EpisodeServiceRenderedTbl e,MasterMaterialStoreTbl s,BookBedTbl b where e.patientDetailsTbl.patientId=b.patientDetailsTbl.patientId and b.patientDetailsTbl.patientId='"+reserve.getPatientDetailsTbl().getPatientId()+"' and e.episodeDetailsTbl.episodeId=b.episodeDetailsTbl.episodeId and b.episodeDetailsTbl.episodeId='"+reserve.getEpisodeDetailsTbl().getEpisodeId()+"' and e.msMatServiceHeaderSpTbl.materialServiceSpId=s.msMatServiceHeaderSpTbl.materialServiceSpId  and e.masterMaterialGroupSpTbl.materialGroupSpId="+reserve.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()+" and s.masterStoreTbl.storeCode =(select k.masterWardTbl.wardCode from BookBedTbl k where '"+sdf.format(date)+"' between k.dateFrom and k.dateTo and s.totalStock<=s.storeReorderLevel or s.storeReorderLevel=0 and k.episodeDetailsTbl.episodeId='"+reserve.getEpisodeDetailsTbl().getEpisodeId()+"' and k.patientDetailsTbl.patientId='"+reserve.getPatientDetailsTbl().getPatientId()+"' group by s.masterStoreTbl.storeCode)"; 
				list	=	(ArrayList)session.createQuery(sql).list();
			}
			if(list!=null && list.size()>0){
				StockReservationItemTbl item	=	null;
				MsMatServiceHeaderSpTbl mat	=	null;
				for (int i = 0; i < list.size(); i++) {
					item	=	new StockReservationItemTbl();
					mat	=	new MsMatServiceHeaderSpTbl();
					Object[] obj	=	(Object[])list.get(i);
					mat.setMaterialServiceSpId((obj[2].toString()));
					mat.setMaterialDesc(obj[3].toString());
					item.setMsMatServiceHeaderSpTbl(mat);
					item.setAvailableQuantity(Integer.parseInt(obj[6].toString()));						 
					item.setOrderedQuantity(Integer.parseInt(obj[5].toString()));
					listStock.add(item);	 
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
		return listStock;
	}

}//End class.
