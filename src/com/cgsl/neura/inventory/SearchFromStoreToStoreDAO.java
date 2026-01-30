package com.cgsl.neura.inventory;

import java.awt.Color;
import java.io.FileOutputStream;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.MaterialTransferHeaderTbl;
import com.cgsl.neura.bean.MaterialTransferIssueItemTbl;
import com.cgsl.neura.bean.MaterialTransferItemTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.reports.FrontOfficeReportsDAO;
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
import java.util.Random;
@SuppressWarnings({"unchecked","deprecation","unlikely-arg-type"})
public class SearchFromStoreToStoreDAO {
	
	org.apache.log4j.Logger log			=	Logger.getLogger(FrontOfficeReportsDAO.class);
	Utility util						=	Utility.getInstance();
	
	public EntityWithPageCount searchStoreWise(Date fromDate,Date toDate,String fromStore,String status,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat,Integer loginUserStoreCode) {
			SimpleDateFormat sdf				=	new SimpleDateFormat(datFormat);
			List<Object[]> screeningList		= 	null;
			Date   tDate 						= 	null;
			int listSize						=	0;
			boolean Clause = true;
			boolean countClause = true;
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				
				
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
				tDate=cal2.getTime();
			}
			Session session  			=	HibernateUtil.getSessionFactory().openSession();
			try{			
				session.beginTransaction();
				StringBuffer queryBuf  			= 	new StringBuffer("select i.transferHeaderId,i.masterFromStoreTblByFromSubStoreId.storeDesc," +
						"i.masterFromStoreTblByToSubStoreId.storeDesc,i.tostoreStatus,i.status,i.generatedBy," +
						"i.generatedTime,i.masterFromStoreTblByFromSubStoreId.storeId" +
						" from MaterialTransferHeaderTbl i  ");
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					queryBuf.append(Clause ? " where " : " and ");
					queryBuf.append("  i.generatedDate >= '"+sdf.format(fromDate)+"' and   i.generatedDate <= '"+sdf.format(tDate)+"'");
					Clause = false;
				}else{
					queryBuf.append("  i.generatedDate >= '"+util.getCurrentServerDate()+"'");
					Clause = false;
				}
				if(fromStore!=null && !fromStore.equals("")){
					queryBuf.append(Clause ? " where " : " and ");
					queryBuf.append(" i.masterFromStoreTblByFromSubStoreId.storeId='"+fromStore+"' ");
					Clause = false;
				}
				
				if(searchString!=null && !searchString.equals("")){
					int transId = 0;
					try{
						transId = Integer.parseInt(searchString);
					}catch(Exception exception){
						System.out.println(exception.getMessage());
					}
					queryBuf.append(Clause ? " where " : " and ");
					queryBuf.append("  (  (i.transferHeaderId='"+transId+"') or  (UPPER(i.masterFromStoreTblByFromSubStoreId.storeDesc) like '%"+searchString+"%') or (UPPER(i.masterFromStoreTblByToSubStoreId.storeDesc) like '%"+searchString+"%') or (UPPER(i.status) like '%"+searchString+"%') or (UPPER(i.tostoreStatus) like '%"+searchString+"%') or (UPPER(i.generatedBy) like '%"+searchString+"%') )");
				    Clause = false ; 
				}
			
				switch(sortColumn) {
					case 0:
						String sortD=sortDirection.equals("asc") ? "desc" : "asc";
						queryBuf.append(" order by i.transferHeaderId "+sortD+"");
						break;	
						
					case 1:
						queryBuf.append(" order by i.masterFromStoreTblByFromSubStoreId.storeDesc "+sortDirection+"");
						break;
					case 2:
						queryBuf.append(" order by i.masterFromStoreTblByToSubStoreId.storeDesc "+sortDirection+"");
						break;
					case 3:
						queryBuf.append(" order by i.status "+sortDirection+"");
						break;
					case 4:
						queryBuf.append(" order by i.tostoreStatus "+sortDirection+"");
						break;
					case 5:
						queryBuf.append(" order by i.generatedBy "+sortDirection+"");
						break;
					case 6:
						queryBuf.append(" order by i.generatedTime "+sortDirection+"");
						break;						
						
				}                                                    
				StringBuffer queryBuf1  		= 	new StringBuffer("select count(i.transferHeaderId)  from MaterialTransferHeaderTbl  i   " );	
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					queryBuf1.append(countClause ? " where " : " and ");
					queryBuf1.append("  i.generatedDate >= '"+sdf.format(fromDate)+"' and i.generatedDate <= '"+sdf.format(tDate)+"'");
					countClause = false;
				}else{
					queryBuf1.append("  i.generatedDate >= '"+util.getCurrentServerDate()+"'");
					countClause = false;
				}
				if(fromStore!=null && !fromStore.equals("")){
					queryBuf1.append(Clause ? " where " : " and ");
					queryBuf1.append(" i.masterFromStoreTblByFromSubStoreId.storeId='"+fromStore+"' ");
					countClause = false;
				}
				
				
				if(searchString!=null && !searchString.equals("")){
					int transId = 0;
					try{
						transId = Integer.parseInt(searchString);
					}catch(Exception exception){
						System.out.println(exception.getMessage());
					}
					queryBuf1.append(" and ( (i.transferHeaderId='"+transId+"') or (UPPER(i.masterFromStoreTblByFromSubStoreId.storeDesc) like '%"+searchString+"%') or (UPPER(i.masterFromStoreTblByToSubStoreId.storeDesc) like '%"+searchString+"%') or (UPPER(i.status) like '%"+searchString+"%') or (UPPER(i.tostoreStatus) like '%"+searchString+"%')  or (UPPER(i.generatedBy) like '%"+searchString+"%')  )");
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

	
	
	//added by suresh
	public String printFormStoreDetails(String id,HttpServletRequest request,String EmpCode, String generatedBy ){		
		Session session  = HibernateUtil.getSessionFactory().openSession();
		ArrayList<MaterialTransferItemTbl> materialsList = null;
		ArrayList<MaterialTransferIssueItemTbl> materialItemList = null;
		SimpleDateFormat sdf    = new SimpleDateFormat("dd/MM/yyyy HH:mm");
		SimpleDateFormat sdf1    = new SimpleDateFormat("dd/MM/yyyy");
		DecimalFormat df		=	new DecimalFormat("0.00");
		Calendar	cal	 		=	Calendar.getInstance();
		cal.getTime();
		String patientId					=	"";
		String episodeId					=	"";
		try{
			session.beginTransaction();
			int sNo					=	0;
			String fromStore		=	"";
			String toStore			=	"";
			String reqBy			=	"";
			Date reqDate			=   null;
			Date issueDate			=   null;
			double netAmt			=	0.00;
			MaterialTransferHeaderTbl hdr = null;
			String   empId=    "";			
			try{
				hdr = (MaterialTransferHeaderTbl)util.getObjectWithTwoConditions("MaterialTransferHeaderTbl", "transferHeaderId", id, "", "");
				if(hdr!=null){
					if(hdr.getStatus()!=null && hdr.getStatus().trim().equalsIgnoreCase("pending") && hdr.getTostoreStatus()!=null && hdr.getTostoreStatus().trim().equalsIgnoreCase("pending")){
						materialsList = (ArrayList<MaterialTransferItemTbl>) session.createQuery("from MaterialTransferItemTbl m where m.materialTransferHeaderTbl.transferHeaderId=:ID").setParameter("ID", Long.parseLong(id)).list();
						if(materialsList!=null && materialsList.size()>0){
							for (int i = 0; i < materialsList.size(); i++) {
								MaterialTransferItemTbl stockItem = materialsList.get(i);
								if(stockItem.getMaterialTransferHeaderTbl()!=null &&stockItem.getMaterialTransferHeaderTbl()!=null 
									 &&stockItem.getMaterialTransferHeaderTbl().getMasterFromStoreTblByFromSubStoreId()!=null &&
									   stockItem.getMaterialTransferHeaderTbl().getMasterFromStoreTblByFromSubStoreId().getStoreDesc()!=null)
								{
								   fromStore = stockItem.getMaterialTransferHeaderTbl().getMasterFromStoreTblByFromSubStoreId().getStoreDesc();
								}	
								if(stockItem.getMaterialTransferHeaderTbl()!=null && stockItem.getMaterialTransferHeaderTbl()!=null 
										 && stockItem.getMaterialTransferHeaderTbl().getMasterFromStoreTblByToSubStoreId()!=null &&
										   stockItem.getMaterialTransferHeaderTbl().getMasterFromStoreTblByToSubStoreId().getStoreDesc()!=null)
								{
								   toStore = stockItem.getMaterialTransferHeaderTbl().getMasterFromStoreTblByToSubStoreId().getStoreDesc();
								}	
								if(stockItem.getMaterialTransferHeaderTbl()!=null && stockItem.getMaterialTransferHeaderTbl()!=null && stockItem.getMaterialTransferHeaderTbl().getGeneratedBy()!=null)
								{
									reqBy = stockItem.getMaterialTransferHeaderTbl().getGeneratedBy();
								}
								if(stockItem.getMaterialTransferHeaderTbl()!=null && stockItem.getMaterialTransferHeaderTbl()!=null && stockItem.getMaterialTransferHeaderTbl().getGeneratedTime()!=null)
								{
									reqDate = stockItem.getMaterialTransferHeaderTbl().getGeneratedTime();
								}
								
								if(stockItem.getMaterialTransferHeaderTbl()!=null && stockItem.getMaterialTransferHeaderTbl().getGeneratedTime()!=null)
								{
									issueDate = stockItem.getMaterialTransferHeaderTbl().getGeneratedTime();
								}
								if(stockItem.getRemarks()!=null)
								{
								}
								
								break;
							}
						}
					}else{
						materialItemList = (ArrayList<MaterialTransferIssueItemTbl>) session.createQuery("from MaterialTransferIssueItemTbl m where m.materialTransferIssueHeaderTbl.materialTransferHeaderTbl.transferHeaderId=:ID").setParameter("ID", Long.parseLong(id)).list();
						if(materialItemList!=null && materialItemList.size()>0){
							for (int i = 0; i < materialItemList.size(); i++) {
								MaterialTransferIssueItemTbl stockItem = materialItemList.get(i);
								if(stockItem.getMaterialTransferItemTbl()!=null &&stockItem.getMaterialTransferItemTbl().getMaterialTransferHeaderTbl()!=null 
									 &&stockItem.getMaterialTransferItemTbl().getMaterialTransferHeaderTbl().getMasterFromStoreTblByFromSubStoreId()!=null &&
									   stockItem.getMaterialTransferItemTbl().getMaterialTransferHeaderTbl().getMasterFromStoreTblByFromSubStoreId().getStoreDesc()!=null)
								{
								   fromStore = stockItem.getMaterialTransferItemTbl().getMaterialTransferHeaderTbl().getMasterFromStoreTblByFromSubStoreId().getStoreDesc();
								}	
								if(stockItem.getMaterialTransferItemTbl()!=null && stockItem.getMaterialTransferItemTbl().getMaterialTransferHeaderTbl()!=null 
										 && stockItem.getMaterialTransferItemTbl().getMaterialTransferHeaderTbl().getMasterFromStoreTblByToSubStoreId()!=null &&
										   stockItem.getMaterialTransferItemTbl().getMaterialTransferHeaderTbl().getMasterFromStoreTblByToSubStoreId().getStoreDesc()!=null)
								{
								   toStore = stockItem.getMaterialTransferItemTbl().getMaterialTransferHeaderTbl().getMasterFromStoreTblByToSubStoreId().getStoreDesc();
								}	
								if(stockItem.getMaterialTransferItemTbl()!=null && stockItem.getMaterialTransferItemTbl().getMaterialTransferHeaderTbl()!=null && stockItem.getMaterialTransferItemTbl().getMaterialTransferHeaderTbl().getGeneratedBy()!=null)
								{
									reqBy = stockItem.getMaterialTransferItemTbl().getMaterialTransferHeaderTbl().getGeneratedBy();
								}
								if(stockItem.getMaterialTransferItemTbl()!=null && stockItem.getMaterialTransferItemTbl().getMaterialTransferHeaderTbl()!=null && stockItem.getMaterialTransferItemTbl().getMaterialTransferHeaderTbl().getGeneratedTime()!=null)
								{
									reqDate = stockItem.getMaterialTransferItemTbl().getMaterialTransferHeaderTbl().getGeneratedTime();
								}
								
								if(stockItem.getMaterialTransferIssueHeaderTbl()!=null && stockItem.getMaterialTransferIssueHeaderTbl().getGeneratedTime()!=null)
								{
									issueDate = stockItem.getMaterialTransferIssueHeaderTbl().getGeneratedTime();
								}
								if(stockItem.getRemarks()!=null)
								{
								}
								break;
							}
						}
						
					}
				}
				session.getTransaction().commit();
			}catch(Exception e){
					util.printStackTraceMessage(e);
					log.error(e);
			}
			//pdf code
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String path 			=	request.getRealPath("/");
			String str 				=	 path;
			str 					=	 str+"/Prints/GoodsIssueOrder"+id+".pdf";
			PdfWriter.getInstance(document,new FileOutputStream(str));
			document.open();
			EpisodeDetailsTbl episodeDetailsTbl =(EpisodeDetailsTbl)util.getObjectWithTwoConditions("EpisodeDetailsTbl", "episodeId", episodeId, "patientDetailsTbl.patientId", patientId);
			if(episodeDetailsTbl!=null){
				if(empId!=null){
				empId=episodeDetailsTbl.getEmpDetailsTbl().getEmpCode();
				}
			}
			// logo and address by Rahiman 
			 float[] widthsH={1f};
       	        PdfPTable tableH = new PdfPTable(widthsH);
       	        tableH.getDefaultCell().setBorder(Rectangle.BOX);
       	        tableH.setWidthPercentage(105);
       	    	Image qrimgH;
       			qrimgH = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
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
		    
			Paragraph pForm3			=	new Paragraph("Goods Issue Note(GIN)" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
			pForm3.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(pForm3);
			
			document.add(new Paragraph("\n"));
			
			float[] widths1={0.25f,0.55f,0.30f,0.55f};
			PdfPTable table1 = new PdfPTable(widths1);
			table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table1.setWidthPercentage(100);
			
			Paragraph a1 =	new Paragraph("GIN No" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.BOLD,Color.BLACK));
			Paragraph a2 =	new  Paragraph(": "+id,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
			Paragraph a3 =	new Paragraph("GIN Date " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.BOLD,Color.BLACK));
			Paragraph a4 = null;
			if(issueDate!=null){
				a4 =	new Paragraph(": "+sdf1.format(issueDate) ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
			}else{
				a4 =	new Paragraph(": "+"",FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
			}
			
			table1.addCell(a1);
			table1.addCell(a2);
			table1.addCell(a3);
			table1.addCell(a4);
			
			Paragraph a9 =	new Paragraph("Stock Point" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.BOLD,Color.BLACK));
			Paragraph a10 =	new Paragraph(": "+toStore ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
			Paragraph a11 =	new  Paragraph("To Department",FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.BOLD,Color.BLACK));
			Paragraph a12 =	new  Paragraph(": "+fromStore,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
			table1.addCell(a9);
			table1.addCell(a10);
			table1.addCell(a11);
			table1.addCell(a12);
			

			Paragraph a13 =	new Paragraph("Requested By" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.BOLD,Color.BLACK));
			Paragraph a14 =	new Paragraph(": "+reqBy ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
			Paragraph a15 =	new  Paragraph("Requested Date",FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.BOLD,Color.BLACK));
			Paragraph a16 = null ;
			if(reqDate!=null){
				a16 =	new Paragraph(": "+sdf1.format(reqDate) ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
			}else{
				a16 =	new Paragraph(": "+"",FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
			}			
			table1.addCell(a13);
			table1.addCell(a14);
			table1.addCell(a15);
			table1.addCell(a16);
			
			Paragraph a5 =	new Paragraph("Status" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.BOLD,Color.BLACK));
			Paragraph a6 = null;
			if(hdr!=null && hdr.getTostoreStatus()!=null && (hdr.getTostoreStatus().trim().equalsIgnoreCase("Acknowledged"))){
				a6 =	new Paragraph(": Approverd" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
			}else if(hdr!=null && hdr.getTostoreStatus()!=null && (hdr.getTostoreStatus().trim().equalsIgnoreCase("Partial Acknowledged"))){
				a6 =	new Paragraph(": Partial Approverd" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
			}else{
				a6 =	new Paragraph(": Not Approverd" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
			}
			
			Paragraph a7 =	new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.BOLD,Color.BLACK));
			Paragraph a8 =	new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
			table1.addCell(a5);
			table1.addCell(a6);
			table1.addCell(a7);
			table1.addCell(a8);
			
			document.add(table1);
			document.add(new Paragraph("\n"));
			PdfPTable table2	=	null;
			float[] widths11={0.20f,0.90f,0.50f,0.50f,0.50f,0.50f,0.50f,0.50f};
			table2 = new PdfPTable(widths11);
			table2.setWidthPercentage(100);
			
			PdfPCell  b1 = new PdfPCell(new Paragraph("S.No" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
			PdfPCell  b2 = new PdfPCell(new Paragraph("Item Desc" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			PdfPCell  b3 = new PdfPCell(new Paragraph("Req Qty" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			PdfPCell  b31 = new PdfPCell(new Paragraph("Issued Qty" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			PdfPCell  b4 = new PdfPCell(new Paragraph("Batch No" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			PdfPCell  b5 = new PdfPCell(new Paragraph("Exp Date" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			PdfPCell  b6 = new PdfPCell(new Paragraph("Sale Rate" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			PdfPCell  b7 = new PdfPCell(new Paragraph("Sale Value" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
		
			b1.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			b2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			b3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			b31.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			b4.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			b5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			b6.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			b7.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
		
			table2.addCell(b1);
			table2.addCell(b2);
			table2.addCell(b3);
			table2.addCell(b31);
			table2.addCell(b4);
			table2.addCell(b5);
			table2.addCell(b6);
			table2.addCell(b7);
				
			
			
			if(materialItemList!=null && materialItemList.size()>0){
				for (int i = 0; i < materialItemList.size(); i++) {
					String itemDesc			=	"";
					Long qty				=	0L;
					Long issuedQty			=	0L;
					String batchNo 			=	"";
					Date expiryDate			=	null;
					Double mrp				=	0.00;
					Double saleValue		=	0.00;
					
					MaterialTransferIssueItemTbl stockItem = materialItemList.get(i);
					sNo = sNo+1;
					PdfPCell  e10 = new PdfPCell(new Paragraph(""+sNo ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
					
					//material description
					if(stockItem.getMaterialDesc()!=null && !stockItem.getMaterialDesc().equals("")){
						itemDesc	 	=	stockItem.getMaterialDesc();
				    }
					PdfPCell  e11 = new PdfPCell(new Paragraph(""+itemDesc ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
					
					//Requested Quantity
					if(stockItem.getMaterialTransferItemTbl()!=null && stockItem.getMaterialTransferItemTbl().getQty()!=null){
						qty = stockItem.getMaterialTransferItemTbl().getQty();
					}
					PdfPCell  e12 = new PdfPCell(new Paragraph(""+qty ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
					//Issued Quantity
					if(stockItem.getIssuedQty()!=null){
						issuedQty = stockItem.getIssuedQty();
					}
					PdfPCell  e123 = new PdfPCell(new Paragraph(""+issuedQty ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
					
					
					//batchno
					if(stockItem.getBatchNo()!=null && !stockItem.getBatchNo().equals("")){
					 	batchNo	 	=	stockItem.getBatchNo();
					}
					PdfPCell  e13 = new PdfPCell(new Paragraph(""+batchNo ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				
					//expiry date	
					if(stockItem.getExpiryDate()!=null){
					   	expiryDate			=	stockItem.getExpiryDate();
					}
				    PdfPCell  e14 = new PdfPCell(new Paragraph(""+sdf1.format(expiryDate) ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				 
				     //sale rate(Mrp)
					 if(stockItem.getMrp()!=null){
					    	mrp	=	stockItem.getMrp();
					 }
					 PdfPCell  e15 = new PdfPCell(new Paragraph(""+mrp ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				
				    
				    //sale value
				   
				    if(mrp!=null && issuedQty !=null){
				    	saleValue =	issuedQty*mrp;
					}
				    PdfPCell  e16 = new PdfPCell(new Paragraph(""+df.format(saleValue) ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				
				    e10.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				    e11.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e12.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e123.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e13.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e14.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e15.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e16.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e10.disableBorderSide(Rectangle.BOX);
					e11.disableBorderSide(Rectangle.BOX);
					e12.disableBorderSide(Rectangle.BOX);
					e123.disableBorderSide(Rectangle.BOX);
					e13.disableBorderSide(Rectangle.BOX);
					e14.disableBorderSide(Rectangle.BOX);
					e15.disableBorderSide(Rectangle.BOX);
					e16.disableBorderSide(Rectangle.BOX);
					
					table2.addCell(e10);
					table2.addCell(e11);
					table2.addCell(e12);
					table2.addCell(e123);
					table2.addCell(e13);
					table2.addCell(e14);
					table2.addCell(e15);
					table2.addCell(e16);
					netAmt = netAmt + saleValue;
				}
			}else if(materialsList!=null && materialsList.size()>0){
				for (int i = 0; i < materialsList.size(); i++) {
					String itemDesc			=	"";
					Long qty				=	0L;
					
					MaterialTransferItemTbl stockItem = materialsList.get(i);
					sNo = sNo+1;
					PdfPCell  e10 = new PdfPCell(new Paragraph(""+sNo ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
					
					//material description
					if(stockItem.getMsMatServiceHeaderSpTbl().getMaterialDesc()!=null && !stockItem.getMsMatServiceHeaderSpTbl().getMaterialDesc().equals("")){
						itemDesc	 	=	stockItem.getMsMatServiceHeaderSpTbl().getMaterialDesc();
				    }
					PdfPCell  e11 = new PdfPCell(new Paragraph(""+itemDesc ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
					//Requested Quantity
					if(stockItem.getQty()!=null){
						qty = stockItem.getQty();
					}
					PdfPCell  e12 = new PdfPCell(new Paragraph(""+qty ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
					
					PdfPCell  e123 = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
					PdfPCell  e13 = new PdfPCell(new Paragraph("" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				    PdfPCell  e14 = new PdfPCell(new Paragraph("" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
					PdfPCell  e15 = new PdfPCell(new Paragraph("" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				    PdfPCell  e16 = new PdfPCell(new Paragraph("" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				
				    e10.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				    e11.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e12.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e123.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e13.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e14.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e15.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e16.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e10.disableBorderSide(Rectangle.BOX);
					e11.disableBorderSide(Rectangle.BOX);
					e12.disableBorderSide(Rectangle.BOX);
					e123.disableBorderSide(Rectangle.BOX);
					e13.disableBorderSide(Rectangle.BOX);
					e14.disableBorderSide(Rectangle.BOX);
					e15.disableBorderSide(Rectangle.BOX);
					e16.disableBorderSide(Rectangle.BOX);
					
					table2.addCell(e10);
					table2.addCell(e11);
					table2.addCell(e12);
					table2.addCell(e123);
					table2.addCell(e13);
					table2.addCell(e14);
					table2.addCell(e15);
					table2.addCell(e16);
				}
				
			}
			
			document.add(table2);
			document.add(new Paragraph("__________________________________________________________________________"));
			document.add(new Paragraph("\n"));
		
			float[] widths12 = {0.20f,0.90f,0.50f,0.50f,0.50f,0.80f,0.50f};
			PdfPTable table3 = new PdfPTable(widths12);        
			table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table3.setWidthPercentage(100);
			PdfPCell  m1  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  m2  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  m3  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  m4  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  m5  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  m6  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  m7  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			m1.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			m6.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
			m7.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			m1.disableBorderSide(Rectangle.BOX);
			m2.disableBorderSide(Rectangle.BOX);
			m3.disableBorderSide(Rectangle.BOX);
			m4.disableBorderSide(Rectangle.BOX);
			m5.disableBorderSide(Rectangle.BOX);
			m6.disableBorderSide(Rectangle.BOX);
			m7.disableBorderSide(Rectangle.BOX);
			table3.addCell(m1);
			table3.addCell(m2);
			table3.addCell(m3);
			table3.addCell(m4);
			table3.addCell(m5);
			table3.addCell(m6);
			table3.addCell(m7);
			document.add(table3);
			
			document.add(new Paragraph("\n"));
			
			float[] widthsDR112={0.40f};
			PdfPTable table212 = new PdfPTable(widthsDR112);
			table212.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table212.setWidthPercentage(100);
			Paragraph r11 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
			
			
			Paragraph r21 = null ;
			if(issueDate!=null){
				r21 =	new  Paragraph("Print Date & Time : "+sdf.format(issueDate),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
			}else{
				r21 =	new  Paragraph("Print Date & Time : ",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
			}	
			
			Paragraph r31 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
			table212.addCell(r11);
			table212.addCell(r21);
			table212.addCell(r31);
			document.add(table212);
			
			document.add(new Paragraph("\n"));
			
			
			float[] widthsDR12={0.07f,0.13f,0.07f,0.15f};
			PdfPTable table22 = new PdfPTable(widthsDR12);
			table22.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table22.setWidthPercentage(100);
			
			if(materialItemList!=null && materialItemList.size()>0){
				HttpSession session1 = request.getSession(false);
				UserProfilesTbl user = null;
				if (session1 != null) {
				    user = (UserProfilesTbl) session1.getAttribute("LoginDetails");
				}
				String Emp = "";
				if (user != null && user.getEmpDetailsTbl() != null && user.getEmpDetailsTbl().getEmpCode() != null) {
				    Emp = user.getEmpDetailsTbl().getEmpCode();
				} else {
				    Emp = "";
				}
			Paragraph r1 =new  Paragraph("Issued By:",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
			Paragraph r2 = new Paragraph(""+Emp,FontFactory.getFont(FontFactory.TIMES_ROMAN, 10, Font.NORMAL, Color.BLACK));
			Paragraph r3 =new  Paragraph("Received By:",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
			Paragraph r4 =new  Paragraph(""+generatedBy,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
			table22.addCell(r1);
			table22.addCell(r2);
			table22.addCell(r3);
			table22.addCell(r4);
			document.add(table22);
			}else if(materialsList!=null && materialsList.size()>0){
			
			Paragraph r1 =new  Paragraph("Issued By:",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
			Paragraph r2 = new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN, 10, Font.NORMAL, Color.BLACK));
			Paragraph r3 =new  Paragraph("Received By:",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
			Paragraph r4 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
			table22.addCell(r1);
			table22.addCell(r2);
			table22.addCell(r3);
			table22.addCell(r4);
			document.add(table22);
			}
			document.close();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}finally{
			if(session.isOpen()){
			if(materialItemList != null) {
				materialItemList.clear();
			}else{
				materialsList.clear();
				session.close();
			}
		}
	}
		return id;
	}
	public String cancelRequestForStoreToStore(String transferHeaderId,String reason,HttpServletRequest request) {
		String msg = "failure";
		String genBy = "";
		HttpSession userSession = request.getSession(false);
		UserProfilesTbl user = (UserProfilesTbl)userSession.getAttribute("LoginDetails");
		try {
			if(user!=null && user.getEmpDetailsTbl()!=null){
				genBy = user.getUserName()+"-"+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			MaterialTransferHeaderTbl mat = (MaterialTransferHeaderTbl)util.getObjectWithTwoConditions("MaterialTransferHeaderTbl", "transferHeaderId", transferHeaderId, "", "");
			if(mat!=null){
				mat.setCancelledFlag("1");
				mat.setCancelReason(reason);
				mat.setCancelledBy(genBy);
				mat.setTostoreStatus("Cancelled");
				util.update(mat);
				msg = "success";
			}
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return msg;
	}
	
	//Added by Srikar for Acknowledge Print
	@SuppressWarnings({ "unchecked", "deprecation" })
	public String printFormStoreDetailsAck(String id,HttpServletRequest request){
		log.info("-----: printFormStoreDetailsAck Method :-----");
		Session session  = HibernateUtil.getSessionFactory().openSession();
		ArrayList<MaterialTransferItemTbl> materialsList = null;
		ArrayList<MaterialTransferIssueItemTbl> materialItemList = null;
		ArrayList<MaterialTransferIssueItemTbl> materialItemListDis = null;
		SimpleDateFormat sdf    = new SimpleDateFormat("dd/MM/yyyy HH:mm");
		SimpleDateFormat sdf1    = new SimpleDateFormat("dd/MM/yyyy");
		DecimalFormat df		=	new DecimalFormat("0.00");
		Calendar	cal	 		=	Calendar.getInstance();
		cal.getTime();
		Random random = new Random();
		int random4Digits = random.nextInt(9000)+1000;
		try{
			session.beginTransaction();
			int sNo					=	0;
			String fromStore		=	"";
			String toStore			=	"";
			String reqBy			=	"";
			String indentBy			=	"";
			Date reqDate			=   null;
			Date issueDate			=   null;
			double netAmt			=	0.00;
			double netAmtD			=	0.00;
			MaterialTransferHeaderTbl hdr = null;
			try{
				hdr = (MaterialTransferHeaderTbl)util.getObjectWithTwoConditions("MaterialTransferHeaderTbl", "transferHeaderId", id, "", "");
				if(hdr!=null){
					if(hdr.getStatus()!=null && hdr.getStatus().trim().equalsIgnoreCase("pending") && hdr.getTostoreStatus()!=null && hdr.getTostoreStatus().trim().equalsIgnoreCase("pending")){
						//materialsList = (ArrayList<MaterialTransferItemTbl>) session.createQuery("from MaterialTransferItemTbl m where  m.disapprovalStatus is null and m.disApproveFlag=0 and m.approveDate is not null and m.materialTransferHeaderTbl.transferHeaderId=:ID").setParameter("ID", Long.parseLong(id)).list();
						materialsList = (ArrayList<MaterialTransferItemTbl>) session.createQuery("from MaterialTransferItemTbl m where  m.disapprovalStatus is null  and m.materialTransferHeaderTbl.transferHeaderId=:ID").setParameter("ID", Long.parseLong(id)).list();
						
						if(materialsList!=null && materialsList.size()>0){
							for (int i = 0; i < materialsList.size(); i++) {
								MaterialTransferItemTbl stockItem = materialsList.get(i);
								if(stockItem.getMaterialTransferHeaderTbl()!=null &&stockItem.getMaterialTransferHeaderTbl()!=null 
									 &&stockItem.getMaterialTransferHeaderTbl().getMasterFromStoreTblByFromSubStoreId()!=null &&
									   stockItem.getMaterialTransferHeaderTbl().getMasterFromStoreTblByFromSubStoreId().getStoreDesc()!=null)
								{
								   fromStore = stockItem.getMaterialTransferHeaderTbl().getMasterFromStoreTblByFromSubStoreId().getStoreDesc();
								}	
								if(stockItem.getMaterialTransferHeaderTbl()!=null && stockItem.getMaterialTransferHeaderTbl()!=null 
										 && stockItem.getMaterialTransferHeaderTbl().getMasterFromStoreTblByToSubStoreId()!=null &&
										   stockItem.getMaterialTransferHeaderTbl().getMasterFromStoreTblByToSubStoreId().getStoreDesc()!=null)
								{
								   toStore = stockItem.getMaterialTransferHeaderTbl().getMasterFromStoreTblByToSubStoreId().getStoreDesc();
								}	
								if(stockItem.getMaterialTransferHeaderTbl()!=null && stockItem.getMaterialTransferHeaderTbl()!=null && stockItem.getMaterialTransferHeaderTbl().getGeneratedBy()!=null)
								{
									reqBy = stockItem.getMaterialTransferHeaderTbl().getGeneratedBy();
								}
								if(stockItem.getMaterialTransferHeaderTbl()!=null && stockItem.getMaterialTransferHeaderTbl()!=null && stockItem.getMaterialTransferHeaderTbl().getGeneratedTime()!=null)
								{
									reqDate = stockItem.getMaterialTransferHeaderTbl().getGeneratedTime();
								}
								
								if(stockItem.getMaterialTransferHeaderTbl()!=null && stockItem.getMaterialTransferHeaderTbl().getGeneratedTime()!=null)
								{
									issueDate = stockItem.getMaterialTransferHeaderTbl().getGeneratedTime();
								}
								if(stockItem.getRemarks()!=null)
								{
								}
								break;
							}
						}
					}else{
						materialItemList = (ArrayList<MaterialTransferIssueItemTbl>) session.createQuery("from MaterialTransferIssueItemTbl m where  m.disApproveFlag=0 and m.approveDate is not null and  m.materialTransferIssueHeaderTbl.materialTransferHeaderTbl.transferHeaderId=:ID").setParameter("ID", Long.parseLong(id)).list();
						if(materialItemList!=null && materialItemList.size()>0){
							for (int i = 0; i < materialItemList.size(); i++) {
								MaterialTransferIssueItemTbl stockItem = materialItemList.get(i);
								if(stockItem.getMaterialTransferItemTbl()!=null &&stockItem.getMaterialTransferItemTbl().getMaterialTransferHeaderTbl()!=null 
									 &&stockItem.getMaterialTransferItemTbl().getMaterialTransferHeaderTbl().getMasterFromStoreTblByFromSubStoreId()!=null &&
									   stockItem.getMaterialTransferItemTbl().getMaterialTransferHeaderTbl().getMasterFromStoreTblByFromSubStoreId().getStoreDesc()!=null)
								{
								   fromStore = stockItem.getMaterialTransferItemTbl().getMaterialTransferHeaderTbl().getMasterFromStoreTblByFromSubStoreId().getStoreDesc();
								}	
								if(stockItem.getMaterialTransferItemTbl()!=null && stockItem.getMaterialTransferItemTbl().getMaterialTransferHeaderTbl()!=null 
										 && stockItem.getMaterialTransferItemTbl().getMaterialTransferHeaderTbl().getMasterFromStoreTblByToSubStoreId()!=null &&
										   stockItem.getMaterialTransferItemTbl().getMaterialTransferHeaderTbl().getMasterFromStoreTblByToSubStoreId().getStoreDesc()!=null)
								{
								   toStore = stockItem.getMaterialTransferItemTbl().getMaterialTransferHeaderTbl().getMasterFromStoreTblByToSubStoreId().getStoreDesc();
								}	
								if(stockItem.getMaterialTransferItemTbl()!=null && stockItem.getMaterialTransferItemTbl().getMaterialTransferHeaderTbl()!=null && stockItem.getMaterialTransferItemTbl().getMaterialTransferHeaderTbl().getGeneratedBy()!=null)
								{
									reqBy = stockItem.getMaterialTransferItemTbl().getMaterialTransferHeaderTbl().getGeneratedBy();
								}
								if(stockItem.getMaterialTransferItemTbl()!=null && stockItem.getMaterialTransferItemTbl().getMaterialTransferHeaderTbl()!=null && stockItem.getMaterialTransferItemTbl().getMaterialTransferHeaderTbl().getGeneratedTime()!=null)
								{
									reqDate = stockItem.getMaterialTransferItemTbl().getMaterialTransferHeaderTbl().getGeneratedTime();
								}
								
								if(stockItem.getMaterialTransferIssueHeaderTbl()!=null && stockItem.getMaterialTransferIssueHeaderTbl().getGeneratedTime()!=null)
								{
									issueDate = stockItem.getMaterialTransferIssueHeaderTbl().getGeneratedTime();
								}
								if(stockItem.getRemarks()!=null)
								{
								}
								if(stockItem.getMaterialTransferItemTbl()!=null && stockItem.getMaterialTransferItemTbl().getMaterialTransferHeaderTbl()!=null && stockItem.getMaterialTransferItemTbl().getMaterialTransferHeaderTbl().getLoginBy()!=null)
								{
									indentBy = stockItem.getMaterialTransferIssueHeaderTbl().getGeneratedBy();
								}
								break;
							}
						}
						materialItemListDis = (ArrayList<MaterialTransferIssueItemTbl>) session.createQuery("from MaterialTransferIssueItemTbl m where  m.disApproveFlag=1 and m.disApproveDate is not null and  m.materialTransferIssueHeaderTbl.materialTransferHeaderTbl.transferHeaderId=:ID").setParameter("ID", Long.parseLong(id)).list();
						if(materialItemListDis!=null && materialItemListDis.size()>0){
							for (int i = 0; i < materialItemListDis.size(); i++) {
								MaterialTransferIssueItemTbl stockItem = materialItemListDis.get(i);
								if(stockItem.getMaterialTransferItemTbl()!=null &&stockItem.getMaterialTransferItemTbl().getMaterialTransferHeaderTbl()!=null 
									 &&stockItem.getMaterialTransferItemTbl().getMaterialTransferHeaderTbl().getMasterFromStoreTblByFromSubStoreId()!=null &&
									   stockItem.getMaterialTransferItemTbl().getMaterialTransferHeaderTbl().getMasterFromStoreTblByFromSubStoreId().getStoreDesc()!=null)
								{
								   fromStore = stockItem.getMaterialTransferItemTbl().getMaterialTransferHeaderTbl().getMasterFromStoreTblByFromSubStoreId().getStoreDesc();
								}	
								if(stockItem.getMaterialTransferItemTbl()!=null && stockItem.getMaterialTransferItemTbl().getMaterialTransferHeaderTbl()!=null 
										 && stockItem.getMaterialTransferItemTbl().getMaterialTransferHeaderTbl().getMasterFromStoreTblByToSubStoreId()!=null &&
										   stockItem.getMaterialTransferItemTbl().getMaterialTransferHeaderTbl().getMasterFromStoreTblByToSubStoreId().getStoreDesc()!=null)
								{
								   toStore = stockItem.getMaterialTransferItemTbl().getMaterialTransferHeaderTbl().getMasterFromStoreTblByToSubStoreId().getStoreDesc();
								}	
								if(stockItem.getMaterialTransferItemTbl()!=null && stockItem.getMaterialTransferItemTbl().getMaterialTransferHeaderTbl()!=null && stockItem.getMaterialTransferItemTbl().getMaterialTransferHeaderTbl().getGeneratedBy()!=null)
								{
									reqBy = stockItem.getMaterialTransferItemTbl().getMaterialTransferHeaderTbl().getGeneratedBy();
								}
								if(stockItem.getMaterialTransferItemTbl()!=null && stockItem.getMaterialTransferItemTbl().getMaterialTransferHeaderTbl()!=null && stockItem.getMaterialTransferItemTbl().getMaterialTransferHeaderTbl().getGeneratedTime()!=null)
								{
									reqDate = stockItem.getMaterialTransferItemTbl().getMaterialTransferHeaderTbl().getGeneratedTime();
								}
								
								if(stockItem.getMaterialTransferIssueHeaderTbl()!=null && stockItem.getMaterialTransferIssueHeaderTbl().getGeneratedTime()!=null)
								{
									issueDate = stockItem.getMaterialTransferIssueHeaderTbl().getGeneratedTime();
								}
								if(stockItem.getRemarks()!=null)
								{
								}
								if(stockItem.getMaterialTransferItemTbl()!=null && stockItem.getMaterialTransferItemTbl().getMaterialTransferHeaderTbl()!=null && stockItem.getMaterialTransferItemTbl().getMaterialTransferHeaderTbl().getLoginBy()!=null)
								{
									indentBy = stockItem.getMaterialTransferIssueHeaderTbl().getGeneratedBy();
								}
								break;
							}
						}
					}
				}
				session.getTransaction().commit();
			}catch(Exception e){
					util.printStackTraceMessage(e);
					log.error(e);
			}
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String path 			=	request.getRealPath("/");
			String str 				=	 path;
			
			str 					=	 str+"/Prints/GoodsIssueOrderAck"+random4Digits+id+".pdf";
			PdfWriter.getInstance(document,new FileOutputStream(str));
			document.open();
			
			// logo and address by Rahiman 
			 float[] widthsH={1f};
      	        PdfPTable tableH = new PdfPTable(widthsH);
      	        tableH.getDefaultCell().setBorder(Rectangle.BOX);
      	        tableH.setWidthPercentage(105);
      	    	Image qrimgH;
      			qrimgH = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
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
			
			Paragraph pForm3			=	new Paragraph("Accepted By JIMS" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
			pForm3.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(pForm3);
			
			document.add(new Paragraph("\n"));
			float[] widths1={0.25f,0.55f,0.30f,0.55f};
			PdfPTable table1 = new PdfPTable(widths1);
			table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table1.setWidthPercentage(100);
			
			Paragraph a1 =	new Paragraph("GIN No" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.BOLD,Color.BLACK));
			Paragraph a2 =	new  Paragraph(": "+id,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
			Paragraph a3 =	new Paragraph("GIN Date " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.BOLD,Color.BLACK));
			Paragraph a4 = null;
			if(issueDate!=null){
				a4 =	new Paragraph(": "+sdf1.format(issueDate) ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
			}else{
				a4 =	new Paragraph(": "+"",FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
			}
			
			table1.addCell(a1);
			table1.addCell(a2);
			table1.addCell(a3);
			table1.addCell(a4);
			
			Paragraph a9 =	new Paragraph("Stock Point" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.BOLD,Color.BLACK));
			Paragraph a10 =	new Paragraph(": "+toStore ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
			Paragraph a11 =	new  Paragraph("To Department",FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.BOLD,Color.BLACK));
			Paragraph a12 =	new  Paragraph(": "+fromStore,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
			table1.addCell(a9);
			table1.addCell(a10);
			table1.addCell(a11);
			table1.addCell(a12);
			

			Paragraph a13 =	new Paragraph("Requested By" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.BOLD,Color.BLACK));
			Paragraph a14 =	new Paragraph(": "+reqBy ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
			Paragraph a15 =	new  Paragraph("Requested Date",FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.BOLD,Color.BLACK));
			Paragraph a16 = null ;
			if(reqDate!=null){
				a16 =	new Paragraph(": "+sdf1.format(reqDate) ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
			}else{
				a16 =	new Paragraph(": "+"",FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
			}			
			table1.addCell(a13);
			table1.addCell(a14);
			table1.addCell(a15);
			table1.addCell(a16);
			
			Paragraph a5 =	new Paragraph("Status" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.BOLD,Color.BLACK));
			Paragraph a6 = null;
			if(hdr!=null && hdr.getTostoreStatus()!=null && (hdr.getTostoreStatus().trim().equalsIgnoreCase("pending"))){
				a6 =	new Paragraph(": Pending" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
			}else if(hdr!=null && hdr.getTostoreStatus()!=null && (hdr.getTostoreStatus().trim().equalsIgnoreCase("Acknowledged"))){
				a6 =	new Paragraph(": Approved" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
			}else if(hdr!=null && hdr.getTostoreStatus()!=null && (hdr.getTostoreStatus().trim().equalsIgnoreCase("Partial Acknowledged"))){
				a6 =	new Paragraph(": Partial Approved" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
			}else{
				a6 =	new Paragraph(": DisApproved" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
			}
			
			Paragraph a7 =	new  Paragraph("Issued By" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.BOLD,Color.BLACK));
			Paragraph a8 =	new  Paragraph(": "+indentBy ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
			table1.addCell(a5);
			table1.addCell(a6);
			table1.addCell(a7);
			table1.addCell(a8);
			
			document.add(table1);
			
			PdfPTable table2	=	null;
			float[] widths11={0.20f,0.90f,0.50f,0.50f,0.50f,0.50f,0.50f,0.50f};
			table2 = new PdfPTable(widths11);
			table2.setWidthPercentage(100);
			Paragraph pForm31			=	new Paragraph("List Of Approved Items " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
			pForm31.setAlignment(Paragraph.ALIGN_LEFT);
			document.add(pForm31);
			document.add(new Paragraph("\n"));
			PdfPCell  b1 = new PdfPCell(new Paragraph("Sl.No" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			PdfPCell  b2 = new PdfPCell(new Paragraph("Item Desc" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			PdfPCell  b3 = new PdfPCell(new Paragraph("Req Qty" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			PdfPCell  b31 = new PdfPCell(new Paragraph("Issued Qty" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			PdfPCell  b4 = new PdfPCell(new Paragraph("Batch No" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			PdfPCell  b5 = new PdfPCell(new Paragraph("Exp Date" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			PdfPCell  b6 = new PdfPCell(new Paragraph("Sale Rate" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			PdfPCell  b7 = new PdfPCell(new Paragraph("Sale Value" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
		
			b1.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			b2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			b3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			b31.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			b4.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			b5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			b6.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			b7.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
		
			table2.addCell(b1);
			table2.addCell(b2);
			table2.addCell(b3);
			table2.addCell(b31);
			table2.addCell(b4);
			table2.addCell(b5);
			table2.addCell(b6);
			table2.addCell(b7);
				
			
			
			if(materialItemList!=null && materialItemList.size()>0){
				for (int i = 0; i < materialItemList.size(); i++) {
					String itemDesc			=	"";
					Long qty				=	0L;
					Long issuedQty			=	0L;
					String batchNo 			=	"";
					Date expiryDate			=	null;
					Double mrp				=	0.00;
					Double saleValue		=	0.00;
					
					MaterialTransferIssueItemTbl stockItem = materialItemList.get(i);
					sNo = sNo+1;
					PdfPCell  e10 = new PdfPCell(new Paragraph(""+sNo ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
					
					if(stockItem.getMaterialDesc()!=null && !stockItem.getMaterialDesc().equals("")){
						itemDesc	 	=	stockItem.getMaterialDesc();
				    }
					PdfPCell  e11 = new PdfPCell(new Paragraph(""+itemDesc ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
					
					if(stockItem.getMaterialTransferItemTbl()!=null && stockItem.getMaterialTransferItemTbl().getQty()!=null){
						qty = stockItem.getMaterialTransferItemTbl().getQty();
					}
					PdfPCell  e12 = new PdfPCell(new Paragraph(""+qty ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
					if(stockItem.getIssuedQty()!=null){
						issuedQty = stockItem.getIssuedQty();
					}
					PdfPCell  e123 = new PdfPCell(new Paragraph(""+issuedQty ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
					
					
					if(stockItem.getBatchNo()!=null && !stockItem.getBatchNo().equals("")){
					 	batchNo	 	=	stockItem.getBatchNo();
					}
					PdfPCell  e13 = new PdfPCell(new Paragraph(""+batchNo ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				
					if(stockItem.getExpiryDate()!=null){
					   	expiryDate			=	stockItem.getExpiryDate();
					}
				    PdfPCell  e14 = new PdfPCell(new Paragraph(""+sdf1.format(expiryDate) ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				 
					 if(stockItem.getMrp()!=null){
					    	mrp	=	stockItem.getMrp();
					 }
					 PdfPCell  e15 = new PdfPCell(new Paragraph(""+mrp ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				
				    if(mrp!=null && issuedQty !=null){
				    	saleValue =	issuedQty*mrp;
					}
				    PdfPCell  e16 = new PdfPCell(new Paragraph(""+df.format(saleValue) ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				
				    e10.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				    e11.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e12.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e123.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e13.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e14.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e15.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e16.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e10.disableBorderSide(Rectangle.BOX);
					e11.disableBorderSide(Rectangle.BOX);
					e12.disableBorderSide(Rectangle.BOX);
					e123.disableBorderSide(Rectangle.BOX);
					e13.disableBorderSide(Rectangle.BOX);
					e14.disableBorderSide(Rectangle.BOX);
					e15.disableBorderSide(Rectangle.BOX);
					e16.disableBorderSide(Rectangle.BOX);
					
					table2.addCell(e10);
					table2.addCell(e11);
					table2.addCell(e12);
					table2.addCell(e123);
					table2.addCell(e13);
					table2.addCell(e14);
					table2.addCell(e15);
					table2.addCell(e16);
					netAmt = netAmt + saleValue;
				}
			}else if(materialsList!=null && materialsList.size()>0){
				for (int i = 0; i < materialsList.size(); i++) {
					String itemDesc			=	"";
					Long qty				=	0L;
					
					MaterialTransferItemTbl stockItem = materialsList.get(i);
					sNo = sNo+1;
					PdfPCell  e10 = new PdfPCell(new Paragraph(""+sNo ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
					
					if(stockItem.getMsMatServiceHeaderSpTbl().getMaterialDesc()!=null && !stockItem.getMsMatServiceHeaderSpTbl().getMaterialDesc().equals("")){
						itemDesc	 	=	stockItem.getMsMatServiceHeaderSpTbl().getMaterialDesc();
				    }
					PdfPCell  e11 = new PdfPCell(new Paragraph(""+itemDesc ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
					if(stockItem.getQty()!=null){
						qty = stockItem.getQty();
					}
					PdfPCell  e12 = new PdfPCell(new Paragraph(""+qty ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
					
					PdfPCell  e123 = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
					PdfPCell  e13 = new PdfPCell(new Paragraph("" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				    PdfPCell  e14 = new PdfPCell(new Paragraph("" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
					PdfPCell  e15 = new PdfPCell(new Paragraph("" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				    PdfPCell  e16 = new PdfPCell(new Paragraph("" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				
				    e10.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				    e11.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e12.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e123.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e13.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e14.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e15.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e16.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e10.disableBorderSide(Rectangle.BOX);
					e11.disableBorderSide(Rectangle.BOX);
					e12.disableBorderSide(Rectangle.BOX);
					e123.disableBorderSide(Rectangle.BOX);
					e13.disableBorderSide(Rectangle.BOX);
					e14.disableBorderSide(Rectangle.BOX);
					e15.disableBorderSide(Rectangle.BOX);
					e16.disableBorderSide(Rectangle.BOX);
					
					table2.addCell(e10);
					table2.addCell(e11);
					table2.addCell(e12);
					table2.addCell(e123);
					table2.addCell(e13);
					table2.addCell(e14);
					table2.addCell(e15);
					table2.addCell(e16);
				}
				
			}

			document.add(table2);
			
			float[] widthsDR1121={0.20f,0.45f,0.20f};
			PdfPTable table2123 = new PdfPTable(widthsDR1121);
			table2123.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table2123.setWidthPercentage(100);
			Paragraph r112 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
			Paragraph r113 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
			
			Paragraph r212 = null ;
			if(netAmt!=0.00){
				r212 =	new  Paragraph("Total Amount:   "+df.format(netAmt),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
			}
			
			table2123.addCell(r112);
			table2123.addCell(r113);
			table2123.addCell(r212);
			
			document.add(table2123);
			document.add(new Paragraph("__________________________________________________________________________"));
			
			document.add(new Paragraph("\n"));
			PdfPTable table31	=	null;
			float[] widths112={0.20f,0.90f,0.50f,0.50f,0.50f,0.50f,0.50f,0.50f};
			table31 = new PdfPTable(widths112);
			table31.setWidthPercentage(100);
			Paragraph pForm311			=	new Paragraph("List Of DisApproved Items " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
			pForm311.setAlignment(Paragraph.ALIGN_LEFT);
			document.add(pForm311);
			document.add(new Paragraph("\n"));
			PdfPCell  b11 = new PdfPCell(new Paragraph("Sl.No" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			PdfPCell  b21 = new PdfPCell(new Paragraph("Item Desc" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			PdfPCell  b311 = new PdfPCell(new Paragraph("Req Qty" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			PdfPCell  b3111 = new PdfPCell(new Paragraph("DisApproved Qty" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			PdfPCell  b41 = new PdfPCell(new Paragraph("Batch No" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			PdfPCell  b51 = new PdfPCell(new Paragraph("Exp Date" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			PdfPCell  b61 = new PdfPCell(new Paragraph("Sale Rate" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			PdfPCell  b71 = new PdfPCell(new Paragraph("Sale Value" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
		
			b11.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			b21.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			b311.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			b3111.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			b41.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			b51.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			b61.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			b71.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
		
			table31.addCell(b11);
			table31.addCell(b21);
			table31.addCell(b311);
			table31.addCell(b3111);
			table31.addCell(b41);
			table31.addCell(b51);
			table31.addCell(b61);
			table31.addCell(b71);
				
			
			
			if(materialItemListDis!=null && materialItemListDis.size()>0){
				for (int i = 0; i < materialItemListDis.size(); i++) {
					String itemDescD			=	"";
					Long qtyD				=	0L;
					Long issuedQtyD			=	0L;
					String batchNoD 			=	"";
					Date expiryDateD			=	null;
					Double mrpD				=	0.00;
					Double saleValueD		=	0.00;
					
					MaterialTransferIssueItemTbl stockItemD = materialItemListDis.get(i);
					sNo = sNo+1;
					PdfPCell  e101 = new PdfPCell(new Paragraph(""+sNo ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
					
					if(stockItemD.getMaterialDesc()!=null && !stockItemD.getMaterialDesc().equals("")){
						itemDescD	 	=	stockItemD.getMaterialDesc();
				    }
					PdfPCell  e111 = new PdfPCell(new Paragraph(""+itemDescD ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
					
					if(stockItemD.getMaterialTransferItemTbl()!=null && stockItemD.getMaterialTransferItemTbl().getQty()!=null){
						qtyD = stockItemD.getMaterialTransferItemTbl().getQty();
					}
					PdfPCell  e121 = new PdfPCell(new Paragraph(""+qtyD ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
					if(stockItemD.getIssuedQty()!=null){
						issuedQtyD = stockItemD.getIssuedQty();
					}
					PdfPCell  e1231 = new PdfPCell(new Paragraph(""+issuedQtyD ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
					
					
					if(stockItemD.getBatchNo()!=null && !stockItemD.getBatchNo().equals("")){
					 	batchNoD	 	=	stockItemD.getBatchNo();
					}
					PdfPCell  e131 = new PdfPCell(new Paragraph(""+batchNoD ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				
					if(stockItemD.getExpiryDate()!=null){
					   	expiryDateD			=	stockItemD.getExpiryDate();
					}
				    PdfPCell  e141 = new PdfPCell(new Paragraph(""+sdf1.format(expiryDateD) ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				 
					 if(stockItemD.getMrp()!=null){
					    	mrpD	=	stockItemD.getMrp();
					 }
					 PdfPCell  e151 = new PdfPCell(new Paragraph(""+mrpD ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				
				    if(mrpD!=null && issuedQtyD !=null){
				    	saleValueD =	issuedQtyD*mrpD;
					}
				    PdfPCell  e161 = new PdfPCell(new Paragraph(""+df.format(saleValueD) ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				
				    e101.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				    e111.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e121.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e1231.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e131.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e141.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e151.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e161.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e101.disableBorderSide(Rectangle.BOX);
					e111.disableBorderSide(Rectangle.BOX);
					e121.disableBorderSide(Rectangle.BOX);
					e1231.disableBorderSide(Rectangle.BOX);
					e131.disableBorderSide(Rectangle.BOX);
					e141.disableBorderSide(Rectangle.BOX);
					e151.disableBorderSide(Rectangle.BOX);
					e161.disableBorderSide(Rectangle.BOX);
					
					table31.addCell(e101);
					table31.addCell(e111);
					table31.addCell(e121);
					table31.addCell(e1231);
					table31.addCell(e131);
					table31.addCell(e141);
					table31.addCell(e151);
					table31.addCell(e161);
					netAmtD = netAmtD + saleValueD;
				}
			}else if(materialsList!=null && materialsList.size()>0){
				for (int i = 0; i < materialsList.size(); i++) {
					String itemDescD			=	"";
					Long qtyD				=	0L;
					
					MaterialTransferItemTbl stockItemD = materialsList.get(i);
					sNo = sNo+1;
					PdfPCell  e101 = new PdfPCell(new Paragraph(""+sNo ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
					
					if(stockItemD.getMsMatServiceHeaderSpTbl().getMaterialDesc()!=null && !stockItemD.getMsMatServiceHeaderSpTbl().getMaterialDesc().equals("")){
						itemDescD	 	=	stockItemD.getMsMatServiceHeaderSpTbl().getMaterialDesc();
				    }
					PdfPCell  e111 = new PdfPCell(new Paragraph(""+itemDescD ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
					if(stockItemD.getQty()!=null){
						qtyD = stockItemD.getQty();
					}
					PdfPCell  e121 = new PdfPCell(new Paragraph(""+qtyD ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
					
					PdfPCell  e1231 = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
					PdfPCell  e131 = new PdfPCell(new Paragraph("" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				    PdfPCell  e141 = new PdfPCell(new Paragraph("" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
					PdfPCell  e151 = new PdfPCell(new Paragraph("" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				    PdfPCell  e161 = new PdfPCell(new Paragraph("" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				
				    e101.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				    e111.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e121.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e1231.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e131.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e141.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e151.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e161.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e101.disableBorderSide(Rectangle.BOX);
					e111.disableBorderSide(Rectangle.BOX);
					e121.disableBorderSide(Rectangle.BOX);
					e1231.disableBorderSide(Rectangle.BOX);
					e131.disableBorderSide(Rectangle.BOX);
					e141.disableBorderSide(Rectangle.BOX);
					e151.disableBorderSide(Rectangle.BOX);
					e161.disableBorderSide(Rectangle.BOX);
					
					table31.addCell(e101);
					table31.addCell(e111);
					table31.addCell(e121);
					table31.addCell(e1231);
					table31.addCell(e131);
					table31.addCell(e141);
					table31.addCell(e151);
					table31.addCell(e161);
				}
				
			}

			document.add(table31);
			
			float[] widthsDR11212={0.20f,0.45f,0.20f};
			PdfPTable table3123 = new PdfPTable(widthsDR11212);
			table3123.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table3123.setWidthPercentage(100);
			Paragraph r1121 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
			Paragraph r1131 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
			
			Paragraph r2121 = null ;
			if(netAmtD!=0.00){
				r2121 =	new  Paragraph("Total Amount:   "+df.format(netAmtD),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
			}
			
			table3123.addCell(r112);
			table3123.addCell(r1131);
			table3123.addCell(r2121);
			
			document.add(table3123);
			document.add(new Paragraph("__________________________________________________________________________"));
		
			float[] widths12 = {0.20f,0.90f,0.50f,0.50f,0.50f,0.80f,0.50f};
			PdfPTable table3 = new PdfPTable(widths12);        
			table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table3.setWidthPercentage(100);
			PdfPCell  m1  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  m2  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  m3  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  m4  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  m5  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  m6  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  m7  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			m1.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			m6.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
			m7.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			m1.disableBorderSide(Rectangle.BOX);
			m2.disableBorderSide(Rectangle.BOX);
			m3.disableBorderSide(Rectangle.BOX);
			m4.disableBorderSide(Rectangle.BOX);
			m5.disableBorderSide(Rectangle.BOX);
			m6.disableBorderSide(Rectangle.BOX);
			m7.disableBorderSide(Rectangle.BOX);
			table3.addCell(m1);
			table3.addCell(m2);
			table3.addCell(m3);
			table3.addCell(m4);
			table3.addCell(m5);
			table3.addCell(m6);
			table3.addCell(m7);
			document.add(table3);
			
			document.add(new Paragraph("\n"));
			
			float[] widthsDR112={0.40f};
			PdfPTable table212 = new PdfPTable(widthsDR112);
			table212.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table212.setWidthPercentage(100);
			Paragraph r11 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
			
			
			Paragraph r21 = null ;
			if(issueDate!=null){
				r21 =	new  Paragraph("Issued date and Time : "+sdf.format(issueDate),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
			}else{
				r21 =	new  Paragraph("Issued date and Time : ",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
			}	
			
			Paragraph r31 =new  Paragraph("Acknowledgement Print",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK));
			table212.addCell(r11);
			table212.addCell(r21);
			
			table212.addCell(r31);
			document.add(table212);
			
			document.add(new Paragraph("\n"));
			float[] widthsDR12={0.40f,0.30f,0.15f};
			PdfPTable table22 = new PdfPTable(widthsDR12);
			table22.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table22.setWidthPercentage(100);
			document.add(table22);
			document.close();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}finally{
			if(session.isOpen()){
			if(materialItemList != null) {
				materialItemList.clear();
			}else{
				materialsList.clear();
				session.close();
			}
		}
	}
		return random4Digits+id;
	}
}
