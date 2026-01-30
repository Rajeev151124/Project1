package com.cgsl.neura.operations;

import java.awt.Color;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.commons.codec.binary.Base64;
import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.BookBedTbl;
import com.cgsl.neura.bean.DrugsReturnVO;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.IPDPharmacyWorkListVO;
import com.cgsl.neura.bean.InventoryBatchTbl;
import com.cgsl.neura.bean.PharStockIssueHeaderTbl;
import com.cgsl.neura.bean.PharmacyStockIssueItemTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.Image;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Rectangle;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

/**
 * May 17, 2014
 * @author anil.kumar
 * @version
 */
@SuppressWarnings({"unchecked","rawtypes","deprecation","unlikely-arg-type"})
public class IPPharmacyStockReturnDAO{
	org.apache.log4j.Logger log				=	Logger.getLogger(IPPharmacyStockReturnDAO.class);
	Utility util 							= Utility.getInstance();
	
	/**
	 * @param bean
	 * @return
	 */
	public EpisodeDetailsTbl getEpisodeDetails(EpisodeDetailsTbl bean) {
		Session session 	 		= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			bean								=	(EpisodeDetailsTbl)session.createQuery("from EpisodeDetailsTbl ed WHERE ed.patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"' AND ed.episodeId='"+bean.getEpisodeId()+"' and ed.status='open' ORDER BY ed.episodeId desc").uniqueResult();
			session.getTransaction().commit();
		} catch (Exception e) {	
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return bean;
	}
	
	/**
	 * @param bean
	 * @return
	 */
	public ArrayList<PharmacyStockIssueItemTbl> getPharmacyItemsForReturn(EpisodeDetailsTbl bean){
		ArrayList<PharmacyStockIssueItemTbl> list= new ArrayList<PharmacyStockIssueItemTbl>();;
		Session session 	 		= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			list=(ArrayList<PharmacyStockIssueItemTbl>)session.createQuery("from PharmacyStockIssueItemTbl e where e.pharStockIssueHeaderTbl.episodeDetailsTbl.episodeId='"+bean.getEpisodeId()+"' and e.episodeServiceRenderedTbl.deleteFlag=1 and e.confirmQuantity!=e.returnQuantity and e.totalReturnFlag=0").list();
			session.getTransaction().commit();
		}catch (Exception e) {	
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
	 * @param issueId
	 * @param lineNo
	 * @param returnQty
	 * @return
	 */
	public boolean updateReturnQuantity(String issueId,int lineNo,int returnQty){
		boolean flag=false;
		Session session 	 		= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			session.createQuery("update PharmacyStockIssueItemTbl set returnQuantity="+returnQty+", returnFlag='0' where pharStockIssueHeaderTbl.stockIssueId='"+issueId+"' and lineItemNo="+lineNo+"  ").executeUpdate();
			flag=true;
			session.getTransaction().commit();
		}catch (Exception e) {	
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return flag;
	}
	//Added By Bimal
	public boolean updateIPpharmacyReturn(String stockId,int lineNo){
		boolean flag=false;
		Session session 	 		= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			session.createQuery("update PharmacyStockIssueItemTbl set returnQuantity=0.0 where pharStockIssueHeaderTbl.stockIssueId='"+stockId+"' and lineItemNo="+lineNo+"  ").executeUpdate();
			flag=true;
			session.getTransaction().commit();
		}catch (Exception e) {	
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return flag;
	}
	/**
	 * @param fromDate
	 * @param toDate
	 * @param pageNo
	 * @param pageSize
	 * @param searchString
	 * @param sortColumn
	 * @param sortDirection
	 * @param count
	 * @param datFormat
	 * @return
	 */
	public EntityWithPageCount searchPharmacyStockReturnConfirm(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat) {
		List<PharmacyStockIssueItemTbl> screeningList		= 	null;
		int size									=	0;
		Session session 	 		= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from PharmacyStockIssueItemTbl e where e.returnFlag=0 and e.returnQuantity!=0 and e.pharStockIssueHeaderTbl.episodeDetailsTbl.episodeType in ('ipd','dac','emg') and e.pharStockIssueHeaderTbl.episodeDetailsTbl.status='open' ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ((UPPER(e.pharStockIssueHeaderTbl.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.pharStockIssueHeaderTbl.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.pharStockIssueHeaderTbl.patientDetailsTbl.lastName) like '%"+searchString+"%')  or (UPPER(e.pharStockIssueHeaderTbl.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%') or (UPPER(e.batchNo) like '%"+searchString+"%'))");
			}
			
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.pharStockIssueHeaderTbl.patientDetailsTbl.patientId "+sortD+"");
					break;
				case 1:
					queryBuf.append(" order by e.pharStockIssueHeaderTbl.patientDetailsTbl.firstName "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.pharStockIssueHeaderTbl.episodeDetailsTbl.episodeId "+sortDirection+"");
					break;	
				case 3:
					queryBuf.append(" order by e.msMatServiceHeaderSpTbl.materialDesc "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.batchNo "+sortDirection+"");
					break;
			}
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(*) from PharmacyStockIssueItemTbl e where e.returnFlag=0 and e.returnQuantity!=0 and e.pharStockIssueHeaderTbl.episodeDetailsTbl.episodeType in ('ipd','dac','emg') and e.pharStockIssueHeaderTbl.episodeDetailsTbl.status='open' ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and ((UPPER(e.pharStockIssueHeaderTbl.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.pharStockIssueHeaderTbl.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.pharStockIssueHeaderTbl.patientDetailsTbl.lastName) like '%"+searchString+"%')  or (UPPER(e.pharStockIssueHeaderTbl.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%') or (UPPER(e.batchNo) like '%"+searchString+"%'))");
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query			=	queryBuf.toString();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<PharmacyStockIssueItemTbl>) qry.list();
			session.getTransaction().commit();
		} catch (Exception e) {	
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, size);
	}
	
	/**
	 * @param issueId
	 * @param lineNo
	 * @param returnQty
	 * @param renderedId
	 * @return
	 */
	public boolean updateReturnQuantityConfirm(String issueId,int lineNo,int returnQty,int renderedId,String cancelNo,Date resultdate){
		boolean flag=false;
		Session session 	 		= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			PharmacyStockIssueItemTbl pitem = (PharmacyStockIssueItemTbl)util.getObjectWithTwoConditions("PharmacyStockIssueItemTbl","pharStockIssueHeaderTbl.stockIssueId", issueId, "lineItemNo", String.valueOf(lineNo));
			if(pitem!=null){
				pitem.setReturnFlag((byte)1);
				pitem.setCancellationDocumentNo(cancelNo);
				pitem.setReturnDrugTime(resultdate);
				//gst code
				Double rateWithoutGst=0.0;
				Double cgPer=0.0;
				Double sgPer=0.0;
				Double igPer=0.0;
				Integer patQty=0;//Remaining Qty with patient
				Double cgAmt=0.0;
				Double sgAmt=0.0;
				Double igAmt=0.0;
				Integer remquan=0;
				if(pitem.getCgstTaxId()!=null){
					cgPer = pitem.getCgstTaxId().getTaxRate();
				}
				if(pitem.getSgstTaxId()!=null){
					sgPer = pitem.getSgstTaxId().getTaxRate();
				}
				if(pitem.getIgstTaxId()!=null){
					igPer = pitem.getIgstTaxId().getTaxRate();
				}
				if(pitem.getRateWiseAmt()!=null){
					rateWithoutGst=pitem.getRateWiseAmt();
				}
				if(pitem.getConfirmQuantity()!=null){
				}
				if(pitem.getRemainingQuantity()!=null){
					remquan =pitem.getRemainingQuantity();
				}
				
				patQty = remquan-returnQty;
				if(patQty==0){
					pitem.setTotalReturnFlag((byte)1);
				}
				cgAmt= (rateWithoutGst*cgPer/100)*patQty;
				sgAmt= (rateWithoutGst*sgPer/100)*patQty;
				igAmt= (rateWithoutGst*igPer/100)*patQty;
				pitem.setCgstItemAmt(cgAmt);
				pitem.setSgstItemAmt(sgAmt);
				pitem.setIgstItemAmt(igAmt);
				pitem.setRemainingQuantity(patQty);
				util.update(pitem);
				
			}
			
			flag=true;
			if(flag){
				ArrayList<PharmacyStockIssueItemTbl> list	=	 (ArrayList<PharmacyStockIssueItemTbl>) session.createQuery("from PharmacyStockIssueItemTbl pi WHERE pi.pharStockIssueHeaderTbl.stockIssueId='"+issueId+"' ").list();
				Double totgst =0.0;
				for(PharmacyStockIssueItemTbl phitm : list) {
					Double cgamt=0.0;
					Double sgamt=0.0;
					Double igamt=0.0;
					if(phitm.getCgstItemAmt()!=null && !phitm.getCgstItemAmt().equals("")){
						cgamt = phitm.getCgstItemAmt();
					}
					if(phitm.getSgstItemAmt()!=null && !phitm.getSgstItemAmt().equals("")){
						sgamt = phitm.getSgstItemAmt();
					}
					if(phitm.getIgstItemAmt()!=null && !phitm.getIgstItemAmt().equals("")){
						igamt = phitm.getIgstItemAmt();
					}
					totgst=totgst+cgamt+sgamt+igamt;
				}
				PharStockIssueHeaderTbl phead =  (PharStockIssueHeaderTbl)util.getObjectWithTwoConditions("PharStockIssueHeaderTbl","stockIssueId", issueId, "", "");
				phead.setGstTotAmt(totgst);
				util.update(phead);
			}
			session.getTransaction().commit();
		}catch (Exception e) {
			e.printStackTrace();
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return flag;
	}
	
	public boolean checkeReturnQuantity(String issueId,int lineNo){
		boolean flag		=	false;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			Long size		=	(Long)session.createQuery("select count(*) from PharmacyStockIssueItemTbl where returnFlag='1' and pharStockIssueHeaderTbl.stockIssueId='"+issueId+"' and lineItemNo="+lineNo+" ").uniqueResult();
			if(size!=null && size>0){
				flag		=	true;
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
		return flag;
	}
	
	/**
	 * @param issueId
	 * @param lineNo
	 * @param returnQty
	 * @param renderedId
	 * @return
	 */
	public Object getHeaderDetails(String issueId){
		Object[] obj	=	null;	
		Session session = 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			obj			=	(Object[])session.createQuery("select masterLocationTbl.locationId,masterStoreTbl.storeId,patientDetailsTbl.patientId,episodeDetailsTbl.episodeId from PharmacyStockIssueHeaderTbl where stockIssueId='"+issueId+"' ").uniqueResult();
			session.getTransaction().commit();
		}catch (Exception e) {	
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return obj;
	}
	//Added by rajababu for ipd return
	public String updateStockAndPrice(ArrayList list){
		Session session = HibernateUtil.getSessionFactory().openSession();
		String stockUpdatingNo = "";
		String expDatefinal        = "";
		String expdate             = "";
		try {
			session.beginTransaction();	
			SimpleDateFormat  sdf1  = new SimpleDateFormat("yyyy-MM-dd"); 
			if(list!=null && list.size()>0){
				DrugsReturnVO bean =	null;
		        for(int i=0;i<list.size();i++){
		        	bean = (DrugsReturnVO)list.get(i);
		        	if(bean.getExpDate()!=null && !bean.getExpDate().equals("")){
						expdate                 =  bean.getExpDate();
						Date expDate            =  sdf1.parse(expdate);
						expDatefinal            =  sdf1.format(expDate);	
					}
		        	InventoryBatchTbl inv = (InventoryBatchTbl)session.createQuery("from InventoryBatchTbl inv  where inv.msMatServiceHeaderSpTbl.materialServiceSpId='"+bean.getMaterialDocumentId()+"' and  inv.batchNo='"+bean.getBatchNo()+"' and inv.masterStoreTbl.storeId='"+bean.getStorageLoc()+"' and inv.masterLocationTbl.locationId='"+bean.getLocationCode()+"' and inv.expDate='"+expDatefinal+"'").setMaxResults(1).uniqueResult();
		        	if(inv!=null){
		        		stockUpdatingNo = inv.getMaterialDocumentId()+"@"+bean.getReturningQuantity();
		        		inv.setQuantity(inv.getQuantity()+bean.getReturningQuantity());
		        		util.update(inv);
		        	}
		        }
			}
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
            session.getTransaction().rollback();			
		}
		finally{
			if(session.isOpen()){session.close();}
		}
		return stockUpdatingNo;
	}	
	//end by rajababu for ipd return
	
	public String checkMedicalDischargeStatus(String episodeId) {
		String dischargeId = "";
		Session session = null;
		try{
			if(episodeId!=null && !episodeId.equals("")){
				session = HibernateUtil.getSessionFactory().getCurrentSession();			
				session.beginTransaction();
				dischargeId =	(String)session.createQuery("select dischargeId from MedicalDischargeDetailsTbl where episodeDetailsTbl.episodeId='"+episodeId+"' and cancelFlag='0' ").uniqueResult();
				session.getTransaction().commit();
			}
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return dischargeId;
	}
	public String printForIPDPharmacyStockReturnRequest(String patientId,String episodeId,ArrayList<IPDPharmacyWorkListVO> itemList,HttpServletRequest request){
		SimpleDateFormat sdf		=	new SimpleDateFormat(util.getDateFormat());
		SimpleDateFormat sdf2		=	new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat sdf3		=	new SimpleDateFormat("dd-HH-mm");
		Date genDate				=	new Date(System.currentTimeMillis());
		HttpSession userSession	 	=	request.getSession(false);
		UserProfilesTbl user		=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
		BookBedTbl	bookBed			=	null;
		String pdfId			=	sdf3.format(genDate);
		Session session = HibernateUtil.getSessionFactory().openSession();
		try{
			String patientName 		= 	"";
			String age 				=	"";
			String roomAndBed 		= 	"";
			String floorAndNursing 	= 	"";
			String admDate 			= 	"";
			String gender           =	"";
			String EmpCode          =   "";
			byte[] barcode1;
            String barCodeConvert =null;
            int deptId2					= 0;
            String   empId=    "";
			if(user!=null){
				EmpCode=user.getEmpDetailsTbl().getEmpCode();
			}
			if(patientId!=null && !patientId.equals("") && episodeId!=null && !episodeId.equals("") ){
				bookBed = (BookBedTbl)util.getObjectWithTwoConditions("BookBedTbl", "patientDetailsTbl.patientId", patientId, "episodeDetailsTbl.episodeId", episodeId);
				if(bookBed.getPatientDetailsTbl()!=null){
					patientName = util.getPatientFullName(bookBed.getPatientDetailsTbl());
					if(bookBed.getPatientDetailsTbl().getDob()!=null){
						age = util.convertDatetoAge(sdf.format(bookBed.getPatientDetailsTbl().getDob()));
					}
					if(bookBed.getPatientDetailsTbl().getMasterGenderTbl()!=null){
						gender 	=	bookBed.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
					}
				}
				if(bookBed.getMasterRateTypeTbl()!=null){
					roomAndBed = bookBed.getMasterRateTypeTbl().getRateTypeDesc();
				}
				if(bookBed.getMasterBedTbl()!=null){
					roomAndBed = roomAndBed+"/"+bookBed.getMasterBedTbl().getBedName();
				}
				if(bookBed.getMasterBedTbl()!=null && bookBed.getMasterBedTbl().getNursingCategoryTbl()!=null && bookBed.getMasterBedTbl().getNursingCategoryTbl().getMasterFloorTbl()!=null){
					floorAndNursing = bookBed.getMasterBedTbl().getNursingCategoryTbl().getMasterFloorTbl().getFloorDesc();
				}
				if(bookBed.getMasterBedTbl()!=null && bookBed.getMasterBedTbl().getNursingCategoryTbl()!=null && bookBed.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl()!=null){
					floorAndNursing = floorAndNursing+"/"+bookBed.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationDesc();
				}
				if(bookBed.getEpisodeDetailsTbl()!=null){
					admDate = sdf2.format(bookBed.getEpisodeDetailsTbl().getGeneratedDate());
				}
			}
			//pdf code
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str 				=	 request.getRealPath("/")+"/Prints/PharmacyReturnRequest"+pdfId+".pdf";
			PdfWriter.getInstance(document,new FileOutputStream(str));
			document.open();
			//barcode code
			if(bookBed!=null){
				if(deptId2!=0){
      				deptId2=bookBed.getEpisodeDetailsTbl().getMasterDepartmentTbl().getDeptId();
      				}
				if(empId!=null){
				 empId=bookBed.getEmpDetailsTbl().getEmpCode();
			   }
			}
			//Added for barcode by srikar
			 //barcode start here 
                   float[] widthBar={1f};
                   PdfPTable tableBar = new PdfPTable(widthBar);
                   tableBar.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
                   tableBar.setWidthPercentage(100);
                   if(bookBed.getPatientDetailsTbl().getBarcode()!=null && !bookBed.getPatientDetailsTbl().getBarcode().equals("")){			
       				 barcode1=Base64.encodeBase64(bookBed.getPatientDetailsTbl().getBarcode());
                        barCodeConvert = new String(barcode1); 
                    byte[] imgCodeDecode = Base64.decodeBase64(barCodeConvert.getBytes()); 
                   Image barCodeImage =Image.getInstance(imgCodeDecode);
                   barCodeImage.scaleToFit(150, 100);
                   PdfPCell  tableBar1  =new PdfPCell(barCodeImage);
                   tableBar1.setFixedHeight(25);
   				tableBar1.setPaddingTop(2);
   				tableBar1.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
   				tableBar1.disableBorderSide(Rectangle.BOX);
   				tableBar.addCell(tableBar1);
                PdfPCell  tableBar2  =new PdfPCell(new Paragraph(patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
                tableBar2.disableBorderSide(Rectangle.BOX);
   				tableBar2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
   				tableBar2.setPaddingTop(0);
   				tableBar2.setPaddingRight(60);
   				tableBar.addCell(tableBar2);
                }
               //barcode end here
			// logo and address by Rahiman 
			 float[] widthsH={1f};
       	        PdfPTable tableH = new PdfPTable(widthsH);
       	        tableH.getDefaultCell().setBorder(Rectangle.BOX);
       	        tableH.setWidthPercentage(105);
	    	Image qrimgH;
	    	int dept=1525;
		 	if(deptId2 == dept ) {    
		 		qrimgH = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
            }else{
            	qrimgH = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
		    }
			qrimgH.scaleToFit(520, 720);
       			qrimgH.setAbsolutePosition(10, 500); 
       			qrimgH.setLeft(0f);
       			qrimgH.setAlignment(Image.ALIGN_LEFT);
       			PdfPCell n11HHImg = new PdfPCell();
       	    	n11HHImg.setBorder(PdfPCell.NO_BORDER);
       	    	n11HHImg.setFixedHeight(85f);
       	    	n11HHImg.addElement(qrimgH);
       	    	tableH.addCell(n11HHImg);
			
			Paragraph pa = new Paragraph(util.getHospitalFullName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
			pa.setAlignment(Element.ALIGN_CENTER);
			
			
			
			Paragraph pa11 = new Paragraph(util.getStreetAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa11.setAlignment(Element.ALIGN_CENTER);
			
			Paragraph pa12 = new Paragraph(util.getMainAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa12.setAlignment(Element.ALIGN_CENTER);
			
			PdfPCell n1M1 	= 	new PdfPCell();
			n1M1.setBorder(PdfPCell.NO_BORDER);
			n1M1.addElement(pa);	
			n1M1.addElement(pa11);	
			n1M1.addElement(pa12);
			//tableH.addCell(n1M1);
			PdfPCell n11HHImg1 = new PdfPCell();
	    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
			tableH.addCell(n11HHImg1);
		    document.add(tableH);
			
			String subHeader	=	"IP PHARMACY RETURN PRINT";
			Paragraph pForm1	=	new Paragraph(subHeader ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
			pForm1.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(pForm1);
			document.add(tableBar);
			document.add(new Paragraph("\n"));
			
			float[] widths={0.24f,0.04f,0.35f,0.28f,0.04f,0.35f};
			PdfPTable table = new PdfPTable(widths);
			table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table.setWidthPercentage(100);
			
			PdfPCell  a1 = new PdfPCell(new Paragraph("Patient Name" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  a2 = new PdfPCell(new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  a3 = new PdfPCell(new Paragraph(""+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  a4 = new PdfPCell(new Paragraph("Patient Id" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  a5 = new PdfPCell(new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  a6 = new PdfPCell(new Paragraph(""+patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			a1.disableBorderSide(Rectangle.BOX);
			a2.disableBorderSide(Rectangle.BOX);
			a3.disableBorderSide(Rectangle.BOX);
			a4.disableBorderSide(Rectangle.BOX);
			a5.disableBorderSide(Rectangle.BOX);
			a6.disableBorderSide(Rectangle.BOX);
			table.addCell(a1);
			table.addCell(a2);
			table.addCell(a3);
			table.addCell(a4);
			table.addCell(a5);
			table.addCell(a6);
			
			PdfPCell  b1 = new PdfPCell(new Paragraph("Age/Gender" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  b2 = new PdfPCell(new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  b3 = new PdfPCell(new Paragraph(""+age+"/"+gender,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  b4 = new PdfPCell(new Paragraph("Episode Id" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  b5 = new PdfPCell(new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  b6 = new PdfPCell(new Paragraph(""+episodeId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			b1.disableBorderSide(Rectangle.BOX);
			b2.disableBorderSide(Rectangle.BOX);
			b3.disableBorderSide(Rectangle.BOX);
			b4.disableBorderSide(Rectangle.BOX);
			b5.disableBorderSide(Rectangle.BOX);
			b6.disableBorderSide(Rectangle.BOX);
			table.addCell(b1);
			table.addCell(b2);
			table.addCell(b3);
			table.addCell(b4);
			table.addCell(b5);
			table.addCell(b6);
			
			PdfPCell  c1 = new PdfPCell(new Paragraph("Floor/NS" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  c2 = new PdfPCell(new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  c3 = new PdfPCell(new Paragraph(""+floorAndNursing,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  c4 = new PdfPCell(new Paragraph("Room/Bed No." ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  c5 = new PdfPCell(new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  c6 = new PdfPCell(new Paragraph(""+roomAndBed,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			c1.disableBorderSide(Rectangle.BOX);
			c2.disableBorderSide(Rectangle.BOX);
			c3.disableBorderSide(Rectangle.BOX);
			c4.disableBorderSide(Rectangle.BOX);
			c5.disableBorderSide(Rectangle.BOX);
			c6.disableBorderSide(Rectangle.BOX);
			table.addCell(c1);
			table.addCell(c2);
			table.addCell(c3);
			table.addCell(c4);
			table.addCell(c5);
			table.addCell(c6);
			
			PdfPCell  d1 = new PdfPCell(new Paragraph("Admission Date" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  d2 = new PdfPCell(new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  d3 = new PdfPCell(new Paragraph(""+admDate,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  d4 = new PdfPCell(new Paragraph("Return Request Date" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  d5 = new PdfPCell(new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  d6 = new PdfPCell(new Paragraph(""+sdf2.format(genDate),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			d1.disableBorderSide(Rectangle.BOX);
			d2.disableBorderSide(Rectangle.BOX);
			d3.disableBorderSide(Rectangle.BOX);
			d4.disableBorderSide(Rectangle.BOX);
			d5.disableBorderSide(Rectangle.BOX);
			d6.disableBorderSide(Rectangle.BOX);
			table.addCell(d1);
			table.addCell(d2);
			table.addCell(d3);
			table.addCell(d4);
			table.addCell(d5);
			table.addCell(d6);
			
			document.add(table);
			document.add(new Paragraph("__________________________________________________________________________"));

			float[] widths1={0.1f,0.2f,0.25f,0.25f,0.25f,0.25f,0.25f,0.2f,0.25f};
			PdfPTable table1 = new PdfPTable(widths1);
			table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table1.setWidthPercentage(100);
			PdfPCell  e0 = new PdfPCell(new Paragraph("S.No" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  e1 = new PdfPCell(new Paragraph("Drug Name" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  e11 = new PdfPCell(new Paragraph("Batch No" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  e2 = new PdfPCell(new Paragraph("Ordered Qty" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  e3 = new PdfPCell(new Paragraph("Ordered By" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  e4 = new PdfPCell(new Paragraph("Issued Qty" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  e5 = new PdfPCell(new Paragraph("Issued By" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  e6 = new PdfPCell(new Paragraph("MRP" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  e7 = new PdfPCell(new Paragraph("Return Qty" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			e0.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e1.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e11.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e4.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e6.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e7.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e0.disableBorderSide(Rectangle.BOX);
			e1.disableBorderSide(Rectangle.BOX);
			e11.disableBorderSide(Rectangle.BOX);
			e2.disableBorderSide(Rectangle.BOX);
			e3.disableBorderSide(Rectangle.BOX);
			e4.disableBorderSide(Rectangle.BOX);
			e5.disableBorderSide(Rectangle.BOX);
			e6.disableBorderSide(Rectangle.BOX);
			e7.disableBorderSide(Rectangle.BOX);
			table1.addCell(e0);
			table1.addCell(e1);
			table1.addCell(e11);
			table1.addCell(e2);
			table1.addCell(e3);
			table1.addCell(e4);
			table1.addCell(e5);
			table1.addCell(e6);
			table1.addCell(e7);
			document.add(table1);
			document.add(new Paragraph("__________________________________________________________________________"));
			
			PdfPTable table3 = new PdfPTable(widths1);
			table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table3.setWidthPercentage(100);
			ArrayList<PharmacyStockIssueItemTbl> list = null;
			if(itemList!=null && itemList.size()>0){
				ArrayList<String> issueIdList = new ArrayList<String>();
				ArrayList<Integer> lineItemList = new ArrayList<Integer>();
				for (IPDPharmacyWorkListVO vo : itemList) {
					issueIdList.add(vo.getStockIssueId());
					lineItemList.add(vo.getLineItemNo());
				}
				session.beginTransaction();
				list = (ArrayList<PharmacyStockIssueItemTbl>)session.createQuery("from PharmacyStockIssueItemTbl where returnFlag=0 and returnQuantity>0 and pharStockIssueHeaderTbl.stockIssueId in (:issueIds) and lineItemNo in (:lineItems)").setParameterList("issueIds", issueIdList).setParameterList("lineItems", lineItemList).list();
				session.getTransaction().commit();
				if(list!=null && list.size()>0){
					int i=1;
					int retQty = 0;
					for (PharmacyStockIssueItemTbl bean : list) {
						retQty = 0;
						PdfPCell f0 =	new PdfPCell(new  Paragraph(""+i,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
						PdfPCell f1 =	new PdfPCell(new  Paragraph(""+bean.getMsMatServiceHeaderSpTbl().getMaterialDesc(),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
						PdfPCell f11 =	new PdfPCell(new  Paragraph(""+bean.getBatchNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
						PdfPCell f2 =	new PdfPCell(new  Paragraph(""+bean.getEpisodeServiceRenderedTbl().getQuantity(),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
						PdfPCell f3 =	new PdfPCell(new  Paragraph(""+bean.getEpisodeServiceRenderedTbl().getGeneratedBy(),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
						PdfPCell f4 =	new PdfPCell(new  Paragraph(""+bean.getEpisodeServiceRenderedTbl().getConfirmedQty(),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
						PdfPCell f5 =	new PdfPCell(new  Paragraph(""+bean.getPharStockIssueHeaderTbl().getGeneratedBy(),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
						PdfPCell f6 =	new PdfPCell(new  Paragraph(""+bean.getEpisodeServiceRenderedTbl().getServicePrice(),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
						if(bean.getReturnQuantity()!=null){
							retQty = bean.getReturnQuantity();
						}
						PdfPCell f7 =	new PdfPCell(new  Paragraph(""+retQty,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
						f0.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						f1.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						f11.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						f2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						f3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						f4.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						f5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						f6.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						f7.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						f0.disableBorderSide(Rectangle.BOX);
						f1.disableBorderSide(Rectangle.BOX);
						f11.disableBorderSide(Rectangle.BOX);
						f2.disableBorderSide(Rectangle.BOX);
						f3.disableBorderSide(Rectangle.BOX);
						f4.disableBorderSide(Rectangle.BOX);
						f5.disableBorderSide(Rectangle.BOX);
						f6.disableBorderSide(Rectangle.BOX);
						f7.disableBorderSide(Rectangle.BOX);
						table3.addCell(f0);
						table3.addCell(f1);
						table3.addCell(f11);
						table3.addCell(f2);
						table3.addCell(f3);
						table3.addCell(f4);
						table3.addCell(f5);
						table3.addCell(f6);
						table3.addCell(f7);
						i++;
					}
					document.add(table3);
					document.add(new Paragraph("__________________________________________________________________________"));
				}
			}
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			
			float[] widths2={0.20f,0.45f,0.30f,0.35f};
			PdfPTable table2 = new PdfPTable(widths2);
			table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table2.setWidthPercentage(100);
			
			PdfPCell  g1 = new PdfPCell(new Paragraph("Printed By :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  g2 = new PdfPCell(new Paragraph(""+EmpCode,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  g3 = new PdfPCell(new Paragraph("Return Request By :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  g4 = new PdfPCell(new Paragraph(""+empId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			g1.disableBorderSide(Rectangle.BOX);
			g2.disableBorderSide(Rectangle.BOX);
			g3.disableBorderSide(Rectangle.BOX);
			g4.disableBorderSide(Rectangle.BOX);
			table2.addCell(g1);
			table2.addCell(g2);
			table2.addCell(g3);
			table2.addCell(g4);
			PdfPCell  g5 = new PdfPCell(new Paragraph("Printed Date :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  g6 = new PdfPCell(new Paragraph(""+sdf2.format(genDate),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  g7 = new PdfPCell(new Paragraph("Return Request Date :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  g8 = new PdfPCell(new Paragraph(""+sdf2.format(genDate),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			g5.disableBorderSide(Rectangle.BOX);
			g6.disableBorderSide(Rectangle.BOX);
			g7.disableBorderSide(Rectangle.BOX);
			g8.disableBorderSide(Rectangle.BOX);
			table2.addCell(g5);
			table2.addCell(g6);
			table2.addCell(g7);
			table2.addCell(g8);
			document.add(table2);
			
			document.close();
			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.equals(e);
		}finally {
			   if(session.isOpen()){
				   session.close();
			   }
			}
		return pdfId;
	}
}