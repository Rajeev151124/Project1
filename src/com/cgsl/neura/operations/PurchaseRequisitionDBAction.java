package com.cgsl.neura.operations;

import java.awt.Color;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Random;
import java.util.StringTokenizer;
import java.util.Vector;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.util.TokenProcessor;

import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.MasterAccountAssignmentTbl;
import com.cgsl.neura.bean.MasterBuyingGroupTbl;
import com.cgsl.neura.bean.MasterItemCategoryTbl;
import com.cgsl.neura.bean.MasterLocationTbl;
/*import com.cgsl.neura.bean.MasterServiceMaterialGroupTbl;*/
import com.cgsl.neura.bean.MasterMaterialGroupSpTbl;
import com.cgsl.neura.bean.MasterPurchaseUnitTbl;
import com.cgsl.neura.bean.MasterStoreTbl;
import com.cgsl.neura.bean.MasterUomTbl;
/*import com.cgsl.neura.bean.MasterMaterialServiceHeaderTbl;*/
import com.cgsl.neura.bean.MsMatServiceHeaderSpTbl;
import com.cgsl.neura.bean.PurchaseRequistionItemTbl;
import com.cgsl.neura.bean.PurchaseRequistionTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.Image;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Rectangle;
import com.lowagie.text.pdf.PdfContentByte;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfReader;
import com.lowagie.text.pdf.PdfStamper;
import com.lowagie.text.pdf.PdfWriter;
@SuppressWarnings({"unchecked","rawtypes","deprecation"})
public class PurchaseRequisitionDBAction  extends DispatchAction  {
	org.apache.log4j.Logger log				=	Logger.getLogger(PurchaseRequisitionDBAction.class);
	Utility util 							= 	Utility.getInstance();
	PurchaseRequisitionDAO dao              =   new PurchaseRequisitionDAO();
	MasterAccountAssignmentTbl   maa    	=	new MasterAccountAssignmentTbl();
    MasterBuyingGroupTbl   mbg          	= 	new MasterBuyingGroupTbl(); 
	MasterItemCategoryTbl  mic          	=	new MasterItemCategoryTbl();
	MasterLocationTbl      mlt          	=	new MasterLocationTbl();
	MsMatServiceHeaderSpTbl mmsh 			=	new MsMatServiceHeaderSpTbl();
	MasterUomTbl          mut           	=	new MasterUomTbl();
	EmpDetailsTbl         edt           	=	new EmpDetailsTbl();
	MasterStoreTbl        mst           	=	new MasterStoreTbl();
	MasterPurchaseUnitTbl  mpct         	=	new MasterPurchaseUnitTbl();
	MasterMaterialGroupSpTbl msmg  			=	new MasterMaterialGroupSpTbl();
	SimpleDateFormat sdf					=	new SimpleDateFormat("yyyy-MM-dd");	
	
	public ActionForward printPR(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		try{
			String prId 								= 	request.getParameter("prId");
			String duplicateprId 								= 	request.getParameter("duplicateprintId");
			Random random = new Random();
			int random4Digits = random.nextInt(9000)+1000;
			if(request.getParameter("fromDate")!=null && !request.getParameter("fromDate").equals("")){
				request.setAttribute("fromDate",request.getParameter("fromDate"));
			}
			if(request.getParameter("toDate")!=null && !request.getParameter("toDate").equals("")){
				request.setAttribute("toDate",request.getParameter("toDate"));
			}
			if(request.getParameter("prId")!=null && !request.getParameter("prId").equals("")){
				request.setAttribute("prId",request.getParameter("prId"));
			}
			PurchaseRequistionTbl pbean 	= 	null;
			pbean					=	dao.searchPurchaseOrderHeaderPR(prId);
			DecimalFormat df 		= 	new DecimalFormat("#0.00");
			SimpleDateFormat sd		=	new SimpleDateFormat("dd/MM/yyyy");
			String genDate		=	"";
			if(pbean!=null && pbean.getGeneratedDate()!=null){
				genDate = sd.format(pbean.getGeneratedDate());
			}
			ArrayList polist 		= 	dao.searchPurchaseorderItemListPR(prId);
			Document document 		= 	new Document(PageSize.A4, 50, 50, 30, 30);
			String path 		=	request.getRealPath("/");
			String str 					= 	path+"/Prints/PO"+random4Digits+prId+".pdf";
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
			
			Paragraph pa1 = new Paragraph(util.getStreetAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa1.setAlignment(Element.ALIGN_CENTER);
			
			Paragraph pa11 = new Paragraph(util.getMainAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa11.setAlignment(Element.ALIGN_CENTER);
			
			Paragraph pa12 = new Paragraph(util.getPhoneNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa12.setAlignment(Element.ALIGN_CENTER);
			PdfPCell n1M1 	= 	new PdfPCell();
			n1M1.setBorder(PdfPCell.NO_BORDER);
			n1M1.addElement(pa);
			n1M1.addElement(pa1);	
			n1M1.addElement(pa11);	
			n1M1.addElement(pa12);
			//tableH.addCell(n1M1);
			PdfPCell n11HHImg1 = new PdfPCell();
	    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
			tableH.addCell(n11HHImg1);
		    document.add(tableH);
			document.add(new Paragraph("\n"));
			float[] widths1={0.70f,0.30f};
			PdfPTable table1 = new PdfPTable(widths1);
			table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table1.setWidthPercentage(100);
			
			String storeName="";
			if(polist!=null && polist.size()>0){
				java.util.Iterator it 		= 	polist.iterator();
				PurchaseRequistionItemTbl bean 	= 	null;
				while(it.hasNext()){
							bean 				= 	(PurchaseRequistionItemTbl)it.next();
							if(bean!=null && bean.getMasterStoreTbl()!=null && bean.getMasterStoreTbl().getStoreDesc()!=null){
								storeName=bean.getMasterStoreTbl().getStoreDesc().toUpperCase();
							}
							break;
						}
				}
			
			Paragraph a3 =	new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
			Paragraph a4 =	new  Paragraph("Date:"+genDate,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
			a4.setAlignment(Paragraph.ALIGN_RIGHT);
			table1.addCell(a3);
			table1.addCell(a4);
			
			Paragraph a5 =	new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
			Paragraph a6 =	new  Paragraph("PR NO :"+prId,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
			table1.addCell(a5);
			table1.addCell(a6);
			
			Paragraph a7 =	new Paragraph("CIN:"+util.getCinNo() ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
			Paragraph a8 =	new  Paragraph("STORE:"+storeName,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.BOLD,Color.BLACK));
			table1.addCell(a7);
			table1.addCell(a8);
			
			
			
			document.add(table1);
			document.add(new Paragraph("\n"));
			
			Paragraph pa10 = new Paragraph("Purchase Requisition" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
			pa10.setAlignment(Element.ALIGN_CENTER);
			document.add(pa10);
			document.add(new Paragraph("\n"));
			PdfPTable table8;
			PdfPTable table3;
				float[] widths111={0.10f,0.25f,0.25f,0.25f,0.18f,0.20f,0.25f,0.18f,0.18f,0.18f,0.18f,0.25f,0.18f};
				table8 = new PdfPTable(widths111);
				table8.setWidthPercentage(100);
				table3 = new PdfPTable(widths111);
				table3.setWidthPercentage(100);
			
			
			
			PdfPCell  e1 = new PdfPCell(new Paragraph("S.No",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			
			PdfPCell  e2 = new PdfPCell(new Paragraph("Material Id",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			
			PdfPCell  e3 = new PdfPCell(new Paragraph("Material Desc",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			
			PdfPCell  e322 = new PdfPCell(new Paragraph("Last Vendor Name",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			
			PdfPCell  e31 = new PdfPCell(new Paragraph("Req Qty",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			
			PdfPCell  e310 = new PdfPCell(new Paragraph("Current Stock",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			
			PdfPCell  e3031a = new PdfPCell(new Paragraph("Sold Qty Last FY" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			
			PdfPCell  e321 = new PdfPCell(new Paragraph("Pack",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			
			PdfPCell  e331 = new PdfPCell(new Paragraph("Tot Qty" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			
			PdfPCell  e3031 = new PdfPCell(new Paragraph("MRP" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			
			PdfPCell  e32 = new PdfPCell(new Paragraph("RC Value",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			
			PdfPCell  e3031b = new PdfPCell(new Paragraph("Non Rc Approved Price" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			
			PdfPCell  e33 = new PdfPCell(new Paragraph("Total Value" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			
			e1.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e322.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e31.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e310.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e3031a.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e321.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e331.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e3031.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e32.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e3031b.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e33.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			
			table8.addCell(e1);
			table8.addCell(e2);
			table8.addCell(e3);
			table8.addCell(e322);
			table8.addCell(e31);
			table8.addCell(e310);
			table8.addCell(e3031a);
			table8.addCell(e321);
			table8.addCell(e331);
			table8.addCell(e3031);
			table8.addCell(e32);
			table8.addCell(e3031b);
			table8.addCell(e33);
			
			document.add(table8);
		
			double  	grandTotal   	=	0.00;
			String 		totalqty    	= 	"";
			
			if(polist!=null && polist.size()>0){
					java.util.Iterator it 		= 	polist.iterator();
					PurchaseRequistionItemTbl bean 	= 	null;
					int i 						=	1;
					Integer 	pack     		= 	0; 
					while(it.hasNext()){
						String matDesc		=	"";
						String matDesc1		=	"";
						double quantity		=	0.0;
						double rate			=	0.0;
						double totQty   	= 	0.0;
						double mrp   	= 	0.0;
						double rcAppAmt =  0.000;
						int soldQty=0;
						String vendor="";
						int	Stock=0;
									
						bean 				= 	(PurchaseRequistionItemTbl)it.next();
						if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()!=null){
							matDesc1	=	bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
						}
						if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getMaterialDesc()!=null){
							matDesc	=	bean.getMsMatServiceHeaderSpTbl().getMaterialDesc();
						}	
						if(bean.getVendorDesc()!=null){
							vendor	=	bean.getVendorDesc();
						}
						if(bean.getStock()!=null){
							Stock	=	bean.getStock();
						}
						if(bean.getQuantity()!=null){
							quantity	=	bean.getQuantity();
						}
						if(bean.getPack()!=null){
							pack	=	bean.getPack();
						}
						if(bean.getTotQty()!=null){
							totQty	=	bean.getTotQty();
						}
						if(bean.getMrp()!=null){
							mrp	=	bean.getMrp();
						}
						if(bean.getPrice()!=null){
							rate	=	bean.getPrice();
						}
						if(bean.getTotvalue()!=null){
							totalqty	=	bean.getTotvalue();
						}
						if(bean.getRcApprovedPrice()!=null){
							rcAppAmt=bean.getRcApprovedPrice();
						}
						if(bean.getSoldQty()!=null){
							soldQty=bean.getSoldQty();
						}
						PdfPCell f0 =	new PdfPCell(new  Paragraph(""+i,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
						
						PdfPCell f1 =	new PdfPCell(new  Paragraph(""+matDesc1,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
						
						PdfPCell f2 =	new PdfPCell(new  Paragraph(""+matDesc,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
						
						PdfPCell f27 =	new PdfPCell(new  Paragraph(""+vendor,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
						
						PdfPCell f22 =	new PdfPCell(new  Paragraph(""+quantity,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
						
						PdfPCell f242 =	new PdfPCell(new  Paragraph(""+Stock,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
						
						PdfPCell f311 =	new PdfPCell(new  Paragraph(""+pack,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
						
						PdfPCell f3111 =	new PdfPCell(new  Paragraph(""+totQty,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
						
						PdfPCell f3111a =	new PdfPCell(new  Paragraph(""+soldQty,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
						
						PdfPCell f3111b =	new PdfPCell(new  Paragraph(""+rcAppAmt,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
						
						PdfPCell f31011 =	new PdfPCell(new  Paragraph(""+mrp,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
						
						PdfPCell f3 =	new PdfPCell(new  Paragraph(""+rate,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				
						PdfPCell f5 =	new PdfPCell(new  Paragraph(""+totalqty,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
						
						f0.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						f1.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						f2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						f27.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						f22.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						f242.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						f311.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						f3111.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						f3111a.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						f3111b.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						f31011.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						f3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						f5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						
						table3.addCell(f0);
						table3.addCell(f1);
						table3.addCell(f2);
						table3.addCell(f27);
						table3.addCell(f22);
						table3.addCell(f242);
						table3.addCell(f3111a);
						table3.addCell(f311);
						table3.addCell(f3111);
						table3.addCell(f31011);
						table3.addCell(f3);
						table3.addCell(f3111b);
						table3.addCell(f5);
						
						i++;
						grandTotal=grandTotal+Double.parseDouble(totalqty);
					}
					document.add(table3);
					document.add(new Paragraph("\n"));
			}
			document.add(new Paragraph("\n"));
			
			document.add(new Paragraph("\n"));
		
			
			
			float[] widthsDR1={0.40f};
			PdfPTable table21 = new PdfPTable(widthsDR1);        
			table21.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table21.setWidthPercentage(100);
			
			PdfPCell  m21  =new PdfPCell(new Paragraph("Total Amount(Rs) :"+df.format(grandTotal),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			m21.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			m21.disableBorderSide(Rectangle.BOX);
			table21.addCell(m21);
			document.add(table21);
			
			
			Paragraph pForm2			=	new Paragraph(util.getHospitalFullName() ,FontFactory.getFont(FontFactory.TIMES_ROMAN,13,Font.BOLD,Color.BLACK));
			pForm2.setAlignment(Paragraph.ALIGN_LEFT);
			document.add(pForm2);
			
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			
			float[] widthsDR={1.50f,1.50f,1.50f};
			PdfPTable table2 = new PdfPTable(widthsDR);        
			table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table2.setWidthPercentage(100);
			
			Paragraph pForm3			=	new Paragraph("Issued By" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
			pForm3.setAlignment(Paragraph.ALIGN_LEFT);
			table2.addCell(pForm3);
			
			Paragraph pForm31			=	new Paragraph("Recommended By" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
			pForm3.setAlignment(Paragraph.ALIGN_CENTER);
			table2.addCell(pForm31);
			
			Paragraph pForm311			=	new Paragraph("Approved By" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
			pForm3.setAlignment(Paragraph.ALIGN_RIGHT);
			table2.addCell(pForm311);
			document.add(table2);
			document.close();
			PdfReader reader	=	new PdfReader(str);
            int numberOfPages	=	reader.getNumberOfPages();
            String	path2 		=	 request.getRealPath("/");
			String	str1 		=	 path2+"/Prints/PaymentWaterMark"+random4Digits+prId+".pdf";
            PdfStamper stamp = new PdfStamper(reader, new FileOutputStream(str1));
            int i = 0;
            
            String	str2			=	path+"/images/duplicate_watermark.jpg";
            Image waterMarkImage	=	Image.getInstance(str2);
            waterMarkImage.setAbsolutePosition(180f,350f);
            waterMarkImage.scalePercent(30f);
            PdfContentByte add_watermark;            
            while (i < numberOfPages) {
              i++;
              add_watermark = stamp.getUnderContent(i);
              add_watermark.addImage(waterMarkImage);
            }
            stamp.close();
           if(duplicateprId!=null && !duplicateprId.equals("")) {
        	   request.setAttribute("printDuplicatePoId",random4Digits+prId);
           }else {
        	   request.setAttribute("printPoId",random4Digits+prId);
        	   
           }
			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			request.setAttribute("status","Failed to print purchase order");
		}
		request.setAttribute("Display","nodisplay");
		 return mapping.findForward("success1"); 
	}
	
  public ActionForward save(ActionMapping mapping, ActionForm form, HttpServletRequest request,HttpServletResponse response)throws Exception{
	  	try{
	  		TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
		  		PurchaseRequistionTbl prvo      =  new PurchaseRequistionTbl();
				HttpSession userSession			=	request.getSession(false);
				UserProfilesTbl user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
				String genBy				=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
					genBy				=	genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getFirstName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMiddleName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getMiddleName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getLastName();
				}
				Date date						=	new Date();
				Calendar cal 					=	Calendar.getInstance();
		  		prvo.setGeneratedBy(genBy);
		  		prvo.setGeneratedDate(date);
		  		prvo.setGeneratedTime(cal.getTime());
		  		if(request.getParameter("reqName")!=null && !request.getParameter("reqName").equalsIgnoreCase("")){
		  			prvo.setRequisitionerName(request.getParameter("reqName"));
		  		}
		  		int year 						=	Calendar.getInstance().get(Calendar.YEAR);
		  		String id = "";
		  		synchronized(this){
		  			id	=	util.getCurrentRunningNumberAndUpdateWithYearForERP(1056,year,user.getMasterServiceEntityTbl().getServiceEntityId(),"");
		  		}
		  		int totRows	=	0;
				if(request.getParameter("tablelength")!=null && !request.getParameter("tablelength").equals("")){
				   totRows = Integer.parseInt(request.getParameter("tablelength"));
				}
				PurchaseRequistionItemTbl  prlinevo = (PurchaseRequistionItemTbl)form;
		  		if(id!=null && !id.equalsIgnoreCase("")){
					prvo.setPrId(id);
					boolean saveflag				=	util.save(prvo);
					if(saveflag){
						
					for(int k=1;k<=totRows;k++){
						//if(request.getParameter("txtRow"+k)!=null && request.getParameter("txtRow"+k).equals("on")){
							prlinevo.setLineItemNo(k);
				  		if(request.getParameter("account"+k)!=null && !request.getParameter("account"+k).equals("")){
							maa.setAccountAssignmentId(Integer.parseInt(request.getParameter("account"+k)));
							prlinevo.setMasterAccountAssignmentTbl(maa);
						}
				  		prlinevo.setItemStatus((byte)0);
				  		if(request.getParameter("buygrp"+k)!=null && !request.getParameter("buygrp"+k).equals("")){
				  			mbg.setBuyingGroupId(Integer.parseInt(request.getParameter("buygrp"+k)));
				  			prlinevo.setMasterBuyingGroupTbl(mbg);
						} if(request.getParameter("deliverydate"+k)!=null && request.getParameter("deliverydate"+k)!=null){
							prlinevo.setDeliveryDate (util.convertStringToDateFormat(request.getParameter("deliverydate"+k))); 
						} if(request.getParameter("item"+k)!=null && !request.getParameter("item"+k).equals("")){
				  			mic.setItemCategoryId(Integer.parseInt(request.getParameter("item"+k)));
				  			prlinevo.setMasterItemCategoryTbl(mic);
						}
						mlt.setLocationId(1001);
			  			prlinevo.setMasterLocationTbl(mlt);
				  		if(request.getParameter("loc"+k)!=null && !request.getParameter("loc"+k).equals("") && !request.getParameter("loc"+k).equals("Select....")){
				  			mlt.setLocationId(Integer.parseInt(request.getParameter("loc"+k)));
				  			prlinevo.setMasterLocationTbl(mlt);
						} if(request.getParameter("matid"+k)!=null && !request.getParameter("matid"+k).equals("")){
							mmsh.setMaterialServiceSpId(request.getParameter("matid"+k));
							prlinevo.setMsMatServiceHeaderSpTbl(mmsh);
						} if(request.getParameter("matdesc"+k)!=null && !request.getParameter("matdesc"+k).equals("")){
							prlinevo.setServiceMaterialDesc(request.getParameter("matdesc"+k));
						} if( request.getParameter("uom"+k)!=null &&  !request.getParameter("uom"+k).equals("")){
				  			mut.setUomId(Integer.parseInt(request.getParameter("uom"+k)));
				  			prlinevo.setMasterUomTbl(mut);
						} if(request.getParameter("mrp"+k)!=null && !request.getParameter("mrp"+k).equals("")){
				  			edt.setEmployeeId(Long.parseLong(request.getParameter("mrp"+k)));
				  			prlinevo.setEmpDetailsTbl(edt);
						} 
						if(request.getParameter("pack"+k)!=null && !request.getParameter("pack"+k).equals("")){
							prlinevo.setPack(Integer.parseInt(request.getParameter("pack"+k)));
						}else{
							prlinevo.setPack(0);
						}
						if(request.getParameter("stock"+k)!=null && !request.getParameter("stock"+k).equals("")){
							prlinevo.setStock(Integer.parseInt(request.getParameter("stock"+k)));
						}else{
							prlinevo.setStock(0);
						}
						if(request.getParameter("matMrp"+k)!=null && !request.getParameter("matMrp"+k).equals("")){
							prlinevo.setMrp(Double.parseDouble(request.getParameter("matMrp"+k)));
						}else{
							prlinevo.setMrp(0.0);
						}
						if(request.getParameter("previousVendor"+k)!=null && !request.getParameter("previousVendor"+k).equals("")){
							prlinevo.setVendorDesc(request.getParameter("previousVendor"+k));
						}else{
							prlinevo.setVendorDesc("");
						}
						if(request.getParameter("soldQty"+k)!=null && !request.getParameter("soldQty"+k).equals("")){
							prlinevo.setSoldQty(Integer.parseInt(request.getParameter("soldQty"+k)));
						}else{
							prlinevo.setSoldQty(0);
						}
						if(request.getParameter("rcApprovedPrice"+k)!=null && !request.getParameter("rcApprovedPrice"+k).equals("")){
							prlinevo.setRcApprovedPrice(Double.parseDouble(request.getParameter("rcApprovedPrice"+k)));
						}else{
							prlinevo.setRcApprovedPrice(0.0);
						}
						//Tot Qty
						if(request.getParameter("totQty"+k)!=null && !request.getParameter("totQty"+k).equals("")){
							prlinevo.setTotQty(Double.parseDouble(request.getParameter("totQty"+k)));
						}else{
							prlinevo.setTotQty(0.00);
						}if(request.getParameter("price"+k)!=null && !request.getParameter("price"+k).equalsIgnoreCase("")){
							prlinevo.setPrice(Double.parseDouble(request.getParameter("price"+k)));
						} if(request.getParameter("matgrpid"+k)!=null && !request.getParameter("matgrpid"+k).equals("")){
				  			msmg.setMaterialGroupSpId(Long.parseLong(request.getParameter("matgrpid"+k)));
				  			prlinevo.setMasterMaterialGroupSpTbl(msmg);
						} if(request.getParameter("quantity"+k)!=null && !request.getParameter("quantity"+k).equalsIgnoreCase("") ){
							prlinevo.setQuantity(Double.parseDouble(request.getParameter("quantity"+k)));
						} if(request.getParameter("store"+k)!=null && !request.getParameter("store"+k).equals("")){
							mst.setStoreId(Integer.parseInt(request.getParameter("store"+k)));
							prlinevo.setMasterStoreTbl(mst);
						} if(request.getParameter("purchasingUnit"+k)!=null && !request.getParameter("purchasingUnit"+k).equals("")){
								mpct.setPurchaseUnitId(Integer.parseInt(request.getParameter("purchasingUnit"+k)));	
								prlinevo.setMasterPurchaseUnitTbl(mpct);
						} if(request.getParameter("totvalue"+k)!=null && !request.getParameter("totvalue"+k).equals("") ){
							prlinevo.setTotvalue(request.getParameter("totvalue"+k));
						}if(prvo.getPrId()!=null && !prvo.getPrId().equals("")){
							prlinevo.setPurchaseRequistionTbl(prvo);//  setPrId(prvo.getPrId());
							prlinevo.setStatus("Manual");
							util.save(prlinevo);
							//setting ipaddres of system in tbl by kapil
							prvo.setIpAddress(Utility.getClientIpAddress(request));
						
						}
					}
					if(prvo.getPrId() !=null && !prlinevo.getPurchaseRequistionTbl().getPrId().equalsIgnoreCase("")){
						request.setAttribute("Message","PR ID "+prvo.getPrId()+" generated successfully");
					}
					}else{
						request.setAttribute("Message","Failed to save Purchase Requisition");
					}
			  }else{
					request.setAttribute("Message","Failed to generate Purchase Requisition Id");
				}
				request.setAttribute("Display","nodisplay");
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}	
	  	}catch (Exception e) {
	  		util.printStackTraceMessage(e);
			log.error(e);
	  	}
	  	return mapping.findForward("success");
  }
  
  private boolean setValuesToBean(PurchaseRequistionItemTbl prlinevo, HttpServletRequest request,String prvo, int i, int j) {
  		boolean flag 				=	true;
  		try{
			if(request.getParameter("account"+i)!=null && !request.getParameter("account"+i).equals("")){
				maa.setAccountAssignmentId(Integer.parseInt(request.getParameter("account"+i)));
				prlinevo.setMasterAccountAssignmentTbl(maa);
			} if( request.getParameter("buygrp"+i)!=null && !request.getParameter("buygrp"+i).equals("")){
				mbg.setBuyingGroupId(Integer.parseInt(request.getParameter("buygrp"+i)));
				prlinevo.setMasterBuyingGroupTbl(mbg);
			} if(request.getParameter("deliverydate"+i)!=null && request.getParameter("deliverydate"+i)!=null){
				prlinevo.setDeliveryDate (util.convertStringToDateFormat(request.getParameter("deliverydate"+i))); 
			} if(request.getParameter("item"+i)!=null && !request.getParameter("item"+i).equals("")){
				mic.setItemCategoryId(Integer.parseInt(request.getParameter("item"+i)));
				prlinevo.setMasterItemCategoryTbl(mic);
			} if(request.getParameter("loc"+i)!=null && !request.getParameter("loc"+i).equals("") && !request.getParameter("loc"+i).equals("Select....")){
				mlt.setLocationId(Integer.parseInt(request.getParameter("loc"+i)));
				prlinevo.setMasterLocationTbl(mlt);
			}else{
				mlt.setLocationId(1001);
				prlinevo.setMasterLocationTbl(mlt);
			} if(request.getParameter("matgrpid"+i)!=null && !request.getParameter("matgrpid"+i).equals("")){
				msmg.setMaterialGroupSpId(Long.parseLong(request.getParameter("matgrpid"+i)));
				prlinevo.setMasterMaterialGroupSpTbl(msmg);
			} if(request.getParameter("matid"+i)!=null && !request.getParameter("matid"+i).equals("")){
				mmsh.setMaterialServiceSpId(request.getParameter("matid"+i));
				prlinevo.setMsMatServiceHeaderSpTbl(mmsh);
			} if(request.getParameter("matdesc"+i)!=null && !request.getParameter("matdesc"+i).equals("")){
				prlinevo.setServiceMaterialDesc(request.getParameter("matdesc"+i));
			} if(request.getParameter("mrp"+i)!=null && !request.getParameter("mrp"+i).equals("")){
				edt.setEmployeeId(Long.parseLong(request.getParameter("mrp"+i)));
				prlinevo.setEmpDetailsTbl(edt);
			} if(request.getParameter("price"+i)!=null && !request.getParameter("price"+i).equalsIgnoreCase("")){
				prlinevo.setPrice(Double.parseDouble(request.getParameter("price"+i)));
			} if(request.getParameter("quantity"+i)!=null && !request.getParameter("quantity"+i).equalsIgnoreCase("") ){
				//prlinevo.setQuantity(Integer.parseInt(request.getParameter("quantity"+i)));
			} if(request.getParameter("store"+i)!=null && !request.getParameter("store"+i).equals("")){
				mst.setStoreId(Integer.parseInt(request.getParameter("store"+i)));
				prlinevo.setMasterStoreTbl(mst);
			} if(request.getParameter("purchasingUnit"+i)!=null && !request.getParameter("purchasingUnit"+i).equals("")){
				mpct.setPurchaseUnitId(Integer.parseInt(request.getParameter("purchasingUnit"+i)));	
				prlinevo.setMasterPurchaseUnitTbl(mpct);
			} if(request.getParameter("totvalue"+i)!=null && !request.getParameter("totvalue"+i).equals("") ){
				prlinevo.setTotvalue(request.getParameter("totvalue"+i));
			} if( request.getParameter("uom"+i)!=null &&  !request.getParameter("uom"+i).equals("")){
				mut.setUomId(Integer.parseInt(request.getParameter("uom"+i)));
				prlinevo.setMasterUomTbl(mut);
			}
			//newly added
			if(request.getParameter("pack"+i)!=null && !request.getParameter("pack"+i).equals("")){
				prlinevo.setPack(Integer.parseInt(request.getParameter("pack"+i)));
			}else{
				prlinevo.setPack(0);
			}
			if(request.getParameter("stock"+i)!=null && !request.getParameter("stock"+i).equals("")){
				prlinevo.setStock(Integer.parseInt(request.getParameter("stock"+i)));
			}else{
				prlinevo.setStock(0);
			}
			if(request.getParameter("matMrp"+i)!=null && !request.getParameter("matMrp"+i).equals("")){
				prlinevo.setMrp(Double.parseDouble(request.getParameter("matMrp"+i)));
			}else{
				prlinevo.setMrp(0.0);
			}
			if(request.getParameter("previousVendor"+i)!=null && !request.getParameter("previousVendor"+i).equals("")){
				prlinevo.setVendorDesc(request.getParameter("previousVendor"+i));
			}else{
				prlinevo.setVendorDesc("");
			}
			if(request.getParameter("soldQty"+i)!=null && !request.getParameter("soldQty"+i).equals("")){
				prlinevo.setSoldQty(Integer.parseInt(request.getParameter("soldQty"+i)));
			}else{
				prlinevo.setSoldQty(0);
			}
			if(request.getParameter("rcApprovedPrice"+i)!=null && !request.getParameter("rcApprovedPrice"+i).equals("")){
				prlinevo.setRcApprovedPrice(Double.parseDouble(request.getParameter("rcApprovedPrice"+i)));
			}else{
				prlinevo.setRcApprovedPrice(0.0);
			}
			if(request.getParameter("quantity"+i)!=null && !request.getParameter("quantity"+i).equalsIgnoreCase("") ){
				prlinevo.setQuantity(Double.parseDouble(request.getParameter("quantity"+i)));
			}
			
			if(request.getParameter("totQty"+i)!=null && !request.getParameter("totQty"+i).equals("")){
				prlinevo.setTotQty(Double.parseDouble(request.getParameter("totQty"+i)));
			}else{
				prlinevo.setTotQty(0.00);
			}
			
			prlinevo.setItemStatus((byte)0);
			if(j==0){
				prlinevo.setLineItemNo(i);
			}else{
			    prlinevo.setLineItemNo(j);
			}	    
			prlinevo.setStatus("Manual");
  		} catch (Exception e) {
  			util.printStackTraceMessage(e);
			log.error(e);
  			flag = false;
  			return flag;
  		}
  		return flag;
	}
	
	public ActionForward searchPurchaseRequisition(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		Collection<PurchaseRequistionItemTbl> list	=	new ArrayList<PurchaseRequistionItemTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchPR(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		
		try {
			JsonObject jsonResponse 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			for(PurchaseRequistionItemTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(l.getPurchaseRequistionTbl().getPrId()));
				if(l.getPurchaseRequistionTbl().getGeneratedDate()!=null){
					String date=util.convertDateFormat(l.getPurchaseRequistionTbl().getGeneratedDate());
					row.add(new JsonPrimitive(date));
				}else{
					row.add(new JsonPrimitive(""));
				} if(l.getMsMatServiceHeaderSpTbl()!=null && !l.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equals("")){
					row.add(new JsonPrimitive(l.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()));
				}else{
					row.add(new JsonPrimitive(""));
				} if(l.getServiceMaterialDesc()!=null){
					row.add(new JsonPrimitive(l.getServiceMaterialDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				} 
				if(l.getMsMatServiceHeaderSpTbl()!=null && l.getMsMatServiceHeaderSpTbl().getHsnCode()!=null ){//hsnCode-4
					row.add(new JsonPrimitive(l.getMsMatServiceHeaderSpTbl().getHsnCode()));
				}else{
					row.add(new JsonPrimitive(""));
				}if(l.getMasterMaterialGroupSpTbl()!=null){
					row.add(new JsonPrimitive(l.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				} if(l.getMasterLocationTbl() !=null){
					row.add(new JsonPrimitive(l.getMasterLocationTbl().getLocationDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				} if(l.getMasterStoreTbl()  !=null){
					row.add(new JsonPrimitive(l.getMasterStoreTbl().getStoreDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				data.add(row);
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
		    	return mapping.findForward("success");
		    } else {
		    	return null;
		    }	
		} catch (JsonIOException e) {
			util.printStackTraceMessage(e);
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	public ActionForward FetchData(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		 try{
			 ArrayList	 list 				=	new ArrayList();
			 String prid						   =	"";
			 if(request.getParameter("prno")!=null && !request.getParameter("prno").equalsIgnoreCase("")){
				 prid=request.getParameter("prno"); 
				 request.setAttribute("PRID",prid);
				 request.setAttribute("Display","display");
			 }
			 list						=	dao.validPR(prid);
			 if(list.size() > 0){
				 String name 							= 	util.getNameFromPurchaseRequistion(prid);// getNameFromPurchaseRequistion(prid);
				 ArrayList prlist						=	dao.lineItemsFromDB(prid);
				 request.setAttribute("LineItems",prlist);
				 request.setAttribute("ReqName",name);		 
				 if(prlist!=null && prlist.size()>0){
					 request.setAttribute("TotalLineItems",prlist.size());
				 }
			 } else {
				 request.setAttribute("Message","PR Number is Not Valid");
			 }
		 }catch (Exception e) {
			 util.printStackTraceMessage(e);
				log.error(e);
		 }
		 return mapping.findForward("success");
	   }
	 
	 public ActionForward update(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		 try{
			 TokenProcessor tp		=	TokenProcessor.getInstance();
			 if(tp.isTokenValid(request,true)) {
		   		int count					=	0;
		   		int length					=	0;
		   		String  prno       			=	"";
		   		String name        			=	"";
		   		PurchaseRequistionTbl prt 	=	new PurchaseRequistionTbl();
		   		if(request.getParameter("prno")!=null && !request.getParameter("prno").equalsIgnoreCase("")){
		   			 prno					=	request.getParameter("prno");
		   			 prt.setPrId(prno);
		   		} if(request.getParameter("reqName")!=null && !request.getParameter("reqName").equalsIgnoreCase("")){
		    	    name 					=	request.getParameter("reqName");
		        } if(!prno.equalsIgnoreCase("")&&!name.equalsIgnoreCase("")){
		        	dao.updateHeader(prno, name);
		        } if(request.getParameter("tablelength")!=null && !request.getParameter("tablelength").equalsIgnoreCase("")){
		        	count					=	Integer.parseInt(request.getParameter("tablelength"));
		        } if(request.getParameter("length")!=null && !request.getParameter("length").equalsIgnoreCase("")){
		        	length					=	Integer.parseInt(request.getParameter("length"));
		        }
		        length 						=	length + 1;
		        Vector vec 					=	new Vector();
		        String deleteItems			=	"";
		        if(request.getParameter("displayDelete")!=null){
		    		deleteItems  			=	request.getParameter("displayDelete");
		    		if(!deleteItems.equals("")){
	    				StringTokenizer st =	new StringTokenizer(deleteItems,"/");
	    				while(st.hasMoreTokens()){
	    					String str 	 =	st.nextToken().trim();
	    					vec.add(str);
	    				}
		    		}
		    	}
		        PurchaseRequistionItemTbl prlineVO = new PurchaseRequistionItemTbl();
		        if(request.getParameter("lineItemsList")!=null){
		        	prlineVO.setPurchaseRequistionTbl(prt);
					deleteItems 	 		=	request.getParameter("lineItemsList");
					if(!deleteItems.equals("")){
						StringTokenizer st = new StringTokenizer(deleteItems,"/");
						while(st.hasMoreTokens()){
							String str = st.nextToken().trim();
							if(vec.contains(str)){
								dao.updateStatusToDB(prno,str);
							}else{
								setValuesToBean(prlineVO,request,prno,new Integer(str).intValue(),0);
								util.update(prlineVO);			 // UpdatePRtoDB(prlineVO);
							}
						}
					}
				}
		        int j 						=	length;
		        while(length<=count){
		        	boolean flag 			=	setValuesToBean(prlineVO,request,prno,length,j);
		        	if(flag==true){
		        		prlineVO.setPurchaseRequistionTbl(prt);
		        		util.save(prlineVO);
		        		j++;
		        	}
		        	length++;
		        }
		        request.setAttribute("Message","PR ID "+prno+"  Updated successfully"); 
		        request.setAttribute("Display","nodisplay");
			 }else{
				 request.setAttribute("status","resubmit");
				 return mapping.findForward("reSubmit");
			 }    
		 }catch (Exception e) {
			 util.printStackTraceMessage(e);
				log.error(e);
		 }
		 return mapping.findForward("success"); 
	 } 
	 
	/**
	 * To Reset the PR Details.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward reset(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		request.setAttribute("Display","nodisplay");
		return mapping.findForward("success");
	}
	
	public ActionForward prReprintSearch(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		String fromDate1=request.getParameter("fromDate");
		String toDate1=request.getParameter("toDate");
		Date fromDate=null;
		Date toDate=null;
		if(fromDate1!=null && !fromDate1.equals("")){
			fromDate=util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1!=null && !toDate1.equals("")){
			toDate=util.convertStringToDateFormat(toDate1);
		}
		Collection<PurchaseRequistionTbl> list	=	new ArrayList<PurchaseRequistionTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.prReprintSearch(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();//episode.size(); // number of episodes that match search criterion should be returned
		try {
			JsonObject jsonResponse 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			JsonArray row 				=null;
			if(list!=null && list.size()>0){
				for(PurchaseRequistionTbl l : list) {
					row 				= 	new JsonArray();
					row.add(new JsonPrimitive(l.getPrId()));
					if(l.getRequisitionerName()!=null){
						row.add(new JsonPrimitive(l.getRequisitionerName()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					row.add(new JsonPrimitive(l.getGeneratedBy()));
					row.add(new JsonPrimitive(""));
					row.add(new JsonPrimitive(""));
					data.add(row);
				}
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
		    	return mapping.findForward("success");
		    } else {
		    	return null;
		    }	
		} catch (JsonIOException e) {
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}

}