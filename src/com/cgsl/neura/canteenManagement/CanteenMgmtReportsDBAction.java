package com.cgsl.neura.canteenManagement;

//Method for canteen scroll report by spandana
import java.awt.Color;
import java.io.FileOutputStream;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

import com.cgsl.neura.bean.CanteenMgmtHeaderTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.login.LoginUserInfo;
import com.cgsl.neura.utility.Utility;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Rectangle;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

		public class CanteenMgmtReportsDBAction extends DispatchAction {
			
			CanteenMgmtReportsDAO dao     				=   new CanteenMgmtReportsDAO();
			Utility	util							=	new Utility();
			org.apache.log4j.Logger log				=	Logger.getLogger(CanteenMgmtReportsDBAction.class);
			
			public ActionForward displayScrollReport(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
				log.info("----------------displayScrollReport method----------------");
				Date fromDate			=	null;
				Date toDate				=	null;
				Date fromDateWithTime	= null ;
		    	Date toDateWithTime		= null ;
				String fromDate1		=	"";
				String toDate1			=	"";
				boolean  flag			=	 false;
				ArrayList<CanteenMgmtHeaderTbl> list = null;
				SimpleDateFormat fsdf = new SimpleDateFormat("dd/MM/yyyy HH:mm");
				try{
					long serverTime 					=	System.currentTimeMillis(); // Get current server time.
					java.util.Date currentDate 			=	new java.util.Date(serverTime);
			    	if(request.getParameter("fromDate")!=null){
			    		fromDate1		=	request.getParameter("fromDate");
			    	}
			    	if(request.getParameter("toDate")!=null){
			    		toDate1			=	request.getParameter("toDate");
			    	}
			    	if(fromDate1 != null && !fromDate1.equals("")) {
			    		fromDate			=	util.convertStringToDateFormat(fromDate1);
			    	}
			    	if(toDate1 != null && !toDate1.equals("")) {
			    		toDate				=	util.convertStringToDateFormat(toDate1);
			    	}
			    	/*if(request.getParameter("fromTime")!=null && !request.getParameter("fromTime").equals("")){
			    		fromDateWithTime = fsdf.parse(fromDate1+" "+request.getParameter("fromTime"));
			    	}else{
			    		
			    	}
			    	if(request.getParameter("toTime")!=null && !request.getParameter("toTime").equals("")){
			    		toDateWithTime = fsdf.parse(toDate1+" "+request.getParameter("toTime"));
			    	}else{
			    		
			    	}*/
			    	if(request.getParameter("fromTime")!=null && !request.getParameter("fromTime").equals("")){
			    		fromDateWithTime = fsdf.parse(fromDate1+" "+request.getParameter("fromTime"));
			    	}else{
			    		fromDateWithTime = fsdf.parse(fromDate1+" "+"00:01");
			    	}
			    	if(request.getParameter("toTime")!=null && !request.getParameter("toTime").equals("")){
			    		toDateWithTime = fsdf.parse(toDate1+" "+request.getParameter("toTime"));
			    	}else{
			    		toDateWithTime = fsdf.parse(toDate1+" "+"23:59");
			    	}
			    	
			    	HttpSession session		=	request.getSession(false);
					UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
					String genBy = user.getUserName();
					SimpleDateFormat	sdf	=	new SimpleDateFormat(util.getDateFormat());
					SimpleDateFormat	sdf1=	new SimpleDateFormat("dd-MMM-yy hh:mm:ss aa");
					DecimalFormat df     	= 	new DecimalFormat("#0.00");
					String genByy			=	user.getUserName()+"-";
					if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
						genByy				=	genByy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
					}
					if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
						genByy				=	genByy+" "+user.getEmpDetailsTbl().getFirstName();
					}
					if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMiddleName()!=null){
						genByy				=	genByy+" "+user.getEmpDetailsTbl().getMiddleName();
					}
					if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
						genByy				=	genByy+" "+user.getEmpDetailsTbl().getLastName();
					}
					list  =dao.getScrollReportData(fromDate,toDate,genByy,fromDateWithTime,toDateWithTime);
					if(list!=null && list.size()>0){
						flag	=	true;
						//scroll report detailed
						com.lowagie.text.Document document 	=	 new com.lowagie.text.Document(PageSize.A4.rotate(), 50, 50, 30, 30);
						String str 		=	 request.getRealPath("/");
						log.info("real path"+str);
						str 			=	 str+"/Prints/CanteenPayment.pdf";
						PdfWriter.getInstance(document,new FileOutputStream(str));
						document.open();
						document.add(new Paragraph("\n"));
						
						String header	=	util.getHospitalFullName();
						Paragraph pForm			=	new Paragraph(header ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						pForm.setAlignment(Paragraph.ALIGN_CENTER);
						document.add(pForm);
						String subHeader	=	"Canteen-Scroll-Report";
						Paragraph pForm1			=	new Paragraph(subHeader ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
						pForm1.setAlignment(Paragraph.ALIGN_CENTER);
						document.add(pForm1);
						document.add(new Paragraph("\n"));
						float[] widths={0.10f,0.10f,0.60f,0.10f,0.10f};
						PdfPTable table = new PdfPTable(widths);
						table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table.setWidthPercentage(100);
						String userName1 = genBy.substring(0,genBy.length()-1);//Remove last character from username means '%'
						PdfPCell a1 =	new PdfPCell(new Paragraph("Cashier Id" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
						PdfPCell a2 =	new PdfPCell(new Paragraph(""+genBy,FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell a3 =	new PdfPCell(new Paragraph("" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
						PdfPCell a4 =	new PdfPCell(new Paragraph("Report Date",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
						PdfPCell a5 =	new PdfPCell(new Paragraph(""+sdf1.format(currentDate),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						a1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						a2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						a3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						a4.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						a5.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						a1.disableBorderSide(Rectangle.BOX);
						a2.disableBorderSide(Rectangle.BOX);
						a3.disableBorderSide(Rectangle.BOX);
						a4.disableBorderSide(Rectangle.BOX);
						a5.disableBorderSide(Rectangle.BOX);
						table.addCell(a1);
						table.addCell(a2);
						table.addCell(a3);
						table.addCell(a4);
						table.addCell(a5);
						document.add(new Paragraph("\n"));
						
						PdfPCell b1 =	new PdfPCell(new  Paragraph("From Date",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
						PdfPCell b2 =	new PdfPCell(new  Paragraph(""+sdf.format(fromDate),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell b3 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
						PdfPCell b4 =	new PdfPCell(new  Paragraph("To Date",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
						PdfPCell b5 =	new PdfPCell(new  Paragraph(""+sdf.format(toDate),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						b1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						b2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						b3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						b4.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						b5.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						b1.disableBorderSide(Rectangle.BOX);
						b2.disableBorderSide(Rectangle.BOX);
						b3.disableBorderSide(Rectangle.BOX);
						b4.disableBorderSide(Rectangle.BOX);
						b5.disableBorderSide(Rectangle.BOX);
						table.addCell(b1);
						table.addCell(b2);
						table.addCell(b3);
						table.addCell(b4);
						table.addCell(b5);
						document.add(table);
						
						
						float[] widths2={0.1265f,0.0625f,0.0625f,0.05f,0.0625f,0.05f,0.10f,0.05f,0.0625f/*,0.0625f,0.0625f,0.05f,0.05f,0.05f,0.05f,0.05f,0.05f,0.0625f*/};
						float[] widths1={0.0640f,0.0625f,0.0625f,0.0625f,0.05f,0.0625f,0.05f,0.05f,0.05f,0.05f,0.0625f/*,0.0625f,0.05f,0.05f,0.05f,0.05f,0.05f,0.05f,0.0625f*/};
						
						PdfPTable table1 = new PdfPTable(widths1);
						table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table1.setWidthPercentage(100);
						PdfPCell c1 =	new PdfPCell(new  Paragraph("Invoice No",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
						PdfPCell c111 =	new PdfPCell(new  Paragraph("Payment Mode",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
						PdfPCell c112 =	new PdfPCell(new  Paragraph("Total Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
						PdfPCell c2 =	new PdfPCell(new  Paragraph("Discount Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
						PdfPCell c3 =	new PdfPCell(new  Paragraph("Total Cgst",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
						PdfPCell c4 =	new PdfPCell(new  Paragraph("Total Sgst",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
						PdfPCell c5 =	new PdfPCell(new  Paragraph("Grand Total",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
						PdfPCell c6 =	new PdfPCell(new  Paragraph("Refund Amt",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
						
						PdfPCell c9 =	new PdfPCell(new  Paragraph("Payment Status",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
						
						PdfPCell c7 =	new PdfPCell(new  Paragraph("Generated By",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
						PdfPCell c8 =	new PdfPCell(new  Paragraph("Generated Date",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
						
						c1.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						c111.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						c112.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						c2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						c3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						c4.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						c5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						c6.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						c9.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						c7.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						c8.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						
						table1.addCell(c1);
						table1.addCell(c111);
						table1.addCell(c112);
						table1.addCell(c2);
						table1.addCell(c3);
						table1.addCell(c4);
						table1.addCell(c5);
						table1.addCell(c6);
						table1.addCell(c9);
						table1.addCell(c7);
						table1.addCell(c8);
						document.add(table1);
						
						
						PdfPTable opdTable = new PdfPTable(widths1);
						opdTable.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						opdTable.setWidthPercentage(100);
						Double totAmt =0.0;
						Double totCgstAmt =0.0;
						Double totSgstAmt =0.0;
						Double totRefAmt =0.0;
						Double totDisAmt =0.0;
						Double grandTotalAmt =0.0;
						
						for(CanteenMgmtHeaderTbl vo : list){
							if(vo.getPayMode().toString().equalsIgnoreCase("cash") || vo.getPayMode().toString().equalsIgnoreCase("card") ){
							if(vo.getTotalAmt()!=null){
								totAmt = totAmt+vo.getTotalAmt();
							}
							if(vo.getDisAmt()!=null){
								totDisAmt = totDisAmt+vo.getDisAmt();
							}
							if(vo.getTotalCgstAmt()!=null){
								totCgstAmt = totCgstAmt+vo.getTotalCgstAmt();
							}
							if(vo.getTotalSgstAmt()!=null){
								totSgstAmt = totSgstAmt+vo.getTotalSgstAmt();
							}
							if(vo.getGrandTotalAmt()!=null){
								grandTotalAmt=grandTotalAmt+vo.getGrandTotalAmt();
							}
							if(vo.getRefundAmt()!=null){
								totRefAmt = totRefAmt+vo.getRefundAmt();
							}
							////System.out.println("--------chinni--------------"+vo.getCanteenMgmtHdrId());
							PdfPCell d1 =	new PdfPCell(new  Paragraph(""+vo.getCanteenMgmtHdrId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
							PdfPCell d111 =	null;
							PdfPCell d112 =	null;
							PdfPCell d2 =	null;
							PdfPCell d3 = null;
							PdfPCell d4 = null;
							PdfPCell d5 = null;
							PdfPCell d6 = null;
							PdfPCell d9 = null;
							PdfPCell d7 = null;
							PdfPCell d8 = null;
							
							if(vo.getPayMode()!=null && !vo.getPayMode().equals("")){
								d111 =	new PdfPCell(new  Paragraph(""+vo.getPayMode(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
							}else{
								d111 =	new PdfPCell(new  Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
							}
							if(vo.getTotalAmt()!=null && !vo.getTotalAmt().equals("")){
								d112 =	new PdfPCell(new  Paragraph(""+vo.getTotalAmt(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
							}else{
								d112 =	new PdfPCell(new  Paragraph("0.00",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
							}
							
							if(vo.getDisAmt()!=null && !vo.getDisAmt().equals("")){
								d2 =	new PdfPCell(new  Paragraph(""+vo.getDisAmt(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
							}else{
								d2 =	new PdfPCell(new  Paragraph("0.00",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
							}
							if(vo.getTotalCgstAmt()!=null && !vo.getTotalCgstAmt().equals("")){
								d3 =	new PdfPCell(new  Paragraph(""+vo.getTotalCgstAmt(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
							}else{
								d3 =	new PdfPCell(new  Paragraph("0.00",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
							}
							if(vo.getTotalSgstAmt()!=null && !vo.getTotalSgstAmt().equals("")){
								d4 =	new PdfPCell(new  Paragraph(""+vo.getTotalSgstAmt(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
							}else{
								d4 =	new PdfPCell(new  Paragraph("0.00",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
							}
							if(vo.getGrandTotalAmt()!=null && !vo.getGrandTotalAmt().equals("")){
								d5 =	new PdfPCell(new  Paragraph(""+vo.getGrandTotalAmt(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
							}else{
								d5 =	new PdfPCell(new  Paragraph("0.00",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
							}
							
							if(vo.getRefundAmt()!=null && !vo.getRefundAmt().equals("")){
								d6 =	new PdfPCell(new  Paragraph(""+vo.getRefundAmt(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
							}else{
								d6 =	new PdfPCell(new  Paragraph("0.00",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
							}
							
							if(vo.getPayStatus()!=null && !vo.getPayStatus().equals("")){
								d9 =	new PdfPCell(new  Paragraph(""+vo.getPayStatus(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
							}else{
								d9 =	new PdfPCell(new  Paragraph("0.00",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
							}
							
							d7=	new PdfPCell(new  Paragraph(""+vo.getGeneratedBy(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
							
							d8 =	new PdfPCell(new  Paragraph(""+vo.getGeneratedDateTime(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
							
							d1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
							d111.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
							d112.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
							d2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
							d3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
							d4.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
							d5.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
							d6.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
							d9.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
							d7.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
							d8.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							
							opdTable.addCell(d1);
							opdTable.addCell(d111);
							opdTable.addCell(d112);
							opdTable.addCell(d2);
							opdTable.addCell(d3);
							opdTable.addCell(d4);
							opdTable.addCell(d5);
							opdTable.addCell(d6);
							opdTable.addCell(d9);
							opdTable.addCell(d7);
							opdTable.addCell(d8);
						}
						}

						document.add(opdTable);
						
					
						PdfPTable opdTable2 = new PdfPTable(widths2);
						opdTable2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						opdTable2.setWidthPercentage(100);
						
						PdfPCell e1 =	new PdfPCell(new  Paragraph("Total",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
						
						PdfPCell e3 =	new PdfPCell(new  Paragraph(""+df.format(totAmt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
						PdfPCell e4 =	new PdfPCell(new  Paragraph(""+df.format(totDisAmt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
						PdfPCell e5 =	new PdfPCell(new  Paragraph(""+df.format(totCgstAmt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
						PdfPCell e6 =	new PdfPCell(new  Paragraph(""+df.format(totSgstAmt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
						PdfPCell e7 =	new PdfPCell(new  Paragraph(""+df.format(grandTotalAmt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
						PdfPCell e8 =	new PdfPCell(new  Paragraph(""+df.format(totRefAmt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
						PdfPCell e9 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
						PdfPCell e10 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
						
					
						e1.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						
						e3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						e4.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						e5.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						e6.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						e7.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						e8.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						e9.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						e10.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						
						opdTable2.addCell(e1);
					
						opdTable2.addCell(e3);
						opdTable2.addCell(e4);
						opdTable2.addCell(e5);
						opdTable2.addCell(e6);
						opdTable2.addCell(e7);
						opdTable2.addCell(e8);
						opdTable2.addCell(e9);
						opdTable2.addCell(e10);
						
						document.add(opdTable2);
						document.add(new Paragraph("\n"));
						
						PdfPTable opdTable01 = new PdfPTable(widths1);
						opdTable01.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						opdTable01.setWidthPercentage(100);
						Double totAmts =0.0;
						Double totCgstAmts =0.0;
						Double totSgstAmts =0.0;
						Double totRefAmts =0.0;
						Double totDisAmts =0.0;
						Double grandTotalAmts =0.0;
						
						for(CanteenMgmtHeaderTbl vo : list){
							if(vo.getPayMode().toString().equalsIgnoreCase("credit")){
							if(vo.getTotalAmt()!=null){
								totAmts = totAmts+vo.getTotalAmt();
							}
							if(vo.getDisAmt()!=null){
								totDisAmts = totDisAmts+vo.getDisAmt();
							}
							if(vo.getTotalCgstAmt()!=null){
								totCgstAmts = totCgstAmts+vo.getTotalCgstAmt();
							}
							if(vo.getTotalSgstAmt()!=null){
								totSgstAmts = totSgstAmts+vo.getTotalSgstAmt();
							}
							if(vo.getGrandTotalAmt()!=null){
								grandTotalAmts=grandTotalAmts+vo.getGrandTotalAmt();
							}
							if(vo.getRefundAmt()!=null){
								totRefAmts = totRefAmts+vo.getRefundAmt();
							}
							////System.out.println("--------chinni--------------"+vo.getCanteenMgmtHdrId());
							PdfPCell d1 =	new PdfPCell(new  Paragraph(""+vo.getCanteenMgmtHdrId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
							PdfPCell d111 =	null;
							PdfPCell d112 =	null;
							PdfPCell d2 =	null;
							PdfPCell d3 = null;
							PdfPCell d4 = null;
							PdfPCell d5 = null;
							PdfPCell d6 = null;
							PdfPCell d9 = null;
							PdfPCell d7 = null;
							PdfPCell d8 = null;
							
							if(vo.getPayMode()!=null && !vo.getPayMode().equals("")){
								d111 =	new PdfPCell(new  Paragraph(""+vo.getPayMode(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
							}else{
								d111 =	new PdfPCell(new  Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
							}
							if(vo.getTotalAmt()!=null && !vo.getTotalAmt().equals("")){
								d112 =	new PdfPCell(new  Paragraph(""+vo.getTotalAmt(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
							}else{
								d112 =	new PdfPCell(new  Paragraph("0.00",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
							}
							
							if(vo.getDisAmt()!=null && !vo.getDisAmt().equals("")){
								d2 =	new PdfPCell(new  Paragraph(""+vo.getDisAmt(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
							}else{
								d2 =	new PdfPCell(new  Paragraph("0.00",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
							}
							if(vo.getTotalCgstAmt()!=null && !vo.getTotalCgstAmt().equals("")){
								d3 =	new PdfPCell(new  Paragraph(""+vo.getTotalCgstAmt(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
							}else{
								d3 =	new PdfPCell(new  Paragraph("0.00",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
							}
							if(vo.getTotalSgstAmt()!=null && !vo.getTotalSgstAmt().equals("")){
								d4 =	new PdfPCell(new  Paragraph(""+vo.getTotalSgstAmt(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
							}else{
								d4 =	new PdfPCell(new  Paragraph("0.00",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
							}
							if(vo.getGrandTotalAmt()!=null && !vo.getGrandTotalAmt().equals("")){
								d5 =	new PdfPCell(new  Paragraph(""+vo.getGrandTotalAmt(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
							}else{
								d5 =	new PdfPCell(new  Paragraph("0.00",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
							}
							
							if(vo.getRefundAmt()!=null && !vo.getRefundAmt().equals("")){
								d6 =	new PdfPCell(new  Paragraph(""+vo.getRefundAmt(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
							}else{
								d6 =	new PdfPCell(new  Paragraph("0.00",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
							}
							
							if(vo.getPayStatus()!=null && !vo.getPayStatus().equals("")){
								d9 =	new PdfPCell(new  Paragraph(""+vo.getPayStatus(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
							}else{
								d9 =	new PdfPCell(new  Paragraph("0.00",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
							}
							
							d7=	new PdfPCell(new  Paragraph(""+vo.getGeneratedBy(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
							
							d8 =	new PdfPCell(new  Paragraph(""+vo.getGeneratedDateTime(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
							
							d1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
							d111.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
							d112.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
							d2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
							d3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
							d4.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
							d5.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
							d6.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
							d9.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
							d7.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
							d8.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							
							opdTable01.addCell(d1);
							opdTable01.addCell(d111);
							opdTable01.addCell(d112);
							opdTable01.addCell(d2);
							opdTable01.addCell(d3);
							opdTable01.addCell(d4);
							opdTable01.addCell(d5);
							opdTable01.addCell(d6);
							opdTable01.addCell(d9);
							opdTable01.addCell(d7);
							opdTable01.addCell(d8);
							}
						}
						Paragraph regForm1			=	new Paragraph("Customer Payments:-" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
						regForm1	.setAlignment(Paragraph.ALIGN_LEFT);
						document.add(regForm1);
						document.add(new Paragraph("\n"));
						document.add(table1);
						document.add(opdTable01);
						
						PdfPTable opdTable02 = new PdfPTable(widths2);
						opdTable02.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						opdTable02.setWidthPercentage(100);
						
						PdfPCell e01 =	new PdfPCell(new  Paragraph("Total",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
						
						PdfPCell e02 =	new PdfPCell(new  Paragraph(""+df.format(totAmts),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
						PdfPCell e03 =	new PdfPCell(new  Paragraph(""+df.format(totDisAmts),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
						PdfPCell e04 =	new PdfPCell(new  Paragraph(""+df.format(totCgstAmts),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
						PdfPCell e05 =	new PdfPCell(new  Paragraph(""+df.format(totSgstAmts),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
						PdfPCell e06 =	new PdfPCell(new  Paragraph(""+df.format(grandTotalAmts),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
						PdfPCell e07 =	new PdfPCell(new  Paragraph(""+df.format(totRefAmts),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
						PdfPCell e08 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
						PdfPCell e09 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
						
					
						e01.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						
						e02.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						e03.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						e04.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						e05.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						e06.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						e07.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						e08.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						e09.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						
						opdTable02.addCell(e01);
					
						opdTable02.addCell(e02);
						opdTable02.addCell(e03);
						opdTable02.addCell(e04);
						opdTable02.addCell(e05);
						opdTable02.addCell(e06);
						opdTable02.addCell(e07);
						opdTable02.addCell(e08);
						opdTable02.addCell(e09);
						
						document.add(opdTable02);
						document.add(new Paragraph("\n"));
					
					
					document.close();
				}
					if(flag){
						request.setAttribute("open", "open");
					}else{
						request.setAttribute("status", "No records found");
					}
				}catch(Exception e){
					util.printStackTraceMessage(e);
					log.error(e);
				}
				return mapping.findForward("success");
				
			}
		

		//reports
		public ActionForward searchCanteenReport(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
			log.info("-----: searchReport Method in Action :-----"+LoginUserInfo.getUserInfo(request));
			String fromDate1		=	"";
			String toDate1			=	"";
			Date fromDate			=	null;
			Date toDate				=	null;
			ArrayList list			=	null;
			String reportCategory	=	"";
			SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
		    try{
		    	
		    	if(request.getParameter("fromDate")!=null){
		    		fromDate1		=	request.getParameter("fromDate");
		    	}
		    	if(request.getParameter("toDate")!=null){
		    		toDate1			=	request.getParameter("toDate");
		    	}
		    
		    	if(fromDate1 != null && !fromDate1.equals("")) {
		    		fromDate			=	util.convertStringToDateFormat(fromDate1);
		    	}
		    	if(toDate1 != null && !toDate1.equals("")) {
		    		toDate				=	util.convertStringToDateFormat(toDate1);
		    	}
		    	if(request.getParameter("reportCategory")!=null){
		    	reportCategory=request.getParameter("reportCategory").trim();
		    	}
		    	if(reportCategory.equals("saleReport")){
			    	list	=	dao.searchReport(fromDate,toDate);
			    }
			    if(reportCategory.equals("refundReport")){
			    	list	=	dao.searchReport1(fromDate,toDate);
			    }
			    if(reportCategory.equals("invoiceReport")){
			    	list	=	dao.searchReport2(fromDate,toDate);
			    }
			    if(reportCategory.equals("creditReport")){
			    	list	=	dao.searchReport3(fromDate,toDate);
			    }
		    	if(list!=null && list.size()>0){
			    	request.setAttribute("reportCategoryList", list);
		    	}else{
		    		request.setAttribute("status", "No records found");
		    	}
		    	request.setAttribute("fromDate", fromDate);
		    	request.setAttribute("toDate", toDate);
		    	request.setAttribute("reportCategory", reportCategory);
		    	request.setAttribute("reportCategoryList", list);
		    }catch(Exception e){
		    	util.printStackTraceMessage(e);
		    	log.error(e);
			}
		    return mapping.findForward("success");
		}

		public enum ReportCategory1 {
			saleReport,
			refundReport,
			invoiceReport,
			creditReport
			
		}

}
