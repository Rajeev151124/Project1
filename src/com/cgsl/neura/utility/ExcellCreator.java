package com.cgsl.neura.utility;

import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.LinkedHashMap;

import javax.servlet.http.HttpServletRequest;

import org.apache.log4j.Logger;
import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFFont;
import org.apache.poi.hssf.usermodel.HSSFRichTextString;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Workbook;

import com.cgsl.neura.bean.AuditLogTbl;
import com.cgsl.neura.bean.BedChargesVO;
import com.cgsl.neura.bean.DailyCollectionVO;
import com.cgsl.neura.bean.DischargeHeaderTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.IPDischagePendingReportVO;
import com.cgsl.neura.bean.InventoryBatchTbl;
import com.cgsl.neura.bean.PatientMainMenuVO;
import com.cgsl.neura.bean.PatientServiceWiseGstTbl;
import com.cgsl.neura.bean.PharmacyVO;
import com.cgsl.neura.bean.SalesReportVO;
import com.cgsl.neura.login.ExpiryDateCheck;

@SuppressWarnings({"unchecked","rawtypes","unlikely-arg-type","static-access"})
public class ExcellCreator {
	org.apache.log4j.Logger	log					=	Logger.getLogger(ExcellCreator.class);
	HSSFWorkbook workbook2 = new HSSFWorkbook();
	Utility util=Utility.getInstance();
	private String patientId;
	private String nDaysId;
	public HSSFWorkbook generatePrintForCashInExcell(PatientMainMenuVO bean,HttpServletRequest request){
		
		try{
			DecimalFormat df     	= 	new DecimalFormat("#0.00");
			SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
			String prepareBy		=	util.getLastUpdatedBy(bean.getEpisodeId());
			if(prepareBy!=null && !prepareBy.equalsIgnoreCase("")){
			}else{
				prepareBy=bean.getDischargeBy();
			}
			String 	receiptId	=	"";
			String encType		=	"";
			double balanceAmount=	0.00;
			if(bean.getReceiptNo()!=null && !bean.getReceiptNo().equals("")){
				receiptId		=		bean.getReceiptNo();
			}else if(bean.getDischargeTime()!=null && !bean.getDischargeTime().equals("")){
				receiptId		=		util.getInvoiceNo(bean.getEpisodeId(), "patient");
			}
			if(bean.getEpisodeType().equalsIgnoreCase("ipd")){
				encType="IN-PATIENT";
			}else{
				encType="DAY CARE";
			}
			String headerName	=	"";
			if(receiptId!=null && !receiptId.equals("")){
				headerName			=	encType+" FINAL BILL";
			}else{
				headerName			=	encType+" INTERIM BILL" ;
			}
			HSSFSheet sheet1 = workbook2.createSheet("IP Bill");
			sheet1.setColumnWidth(1, 4000);
			sheet1.setColumnWidth(2, 5000);
			sheet1.setColumnWidth(3, 3500);
			sheet1.setColumnWidth(4, 2000);
			sheet1.setColumnWidth(6, 6200);
			sheet1.setColumnWidth(7, 5000);
			HSSFRow row1 = sheet1.createRow(3);
			HSSFCell cell1 = row1.createCell(3);
			cell1.setCellValue(new HSSFRichTextString(headerName));
			// Style Font in cell1
			HSSFCellStyle cellStyle = workbook2.createCellStyle();
			HSSFFont hSSFFont = workbook2.createFont();
			hSSFFont.setFontName(HSSFFont.FONT_ARIAL);
			hSSFFont.setFontHeightInPoints((short) 16);
			hSSFFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
			hSSFFont.setColor(HSSFColor.GREEN.index);
			cellStyle.setFont(hSSFFont);
			//cellStyle.setLocked(true);
			cell1.setCellStyle(cellStyle);
			// Styles for below cells
			HSSFCellStyle style = workbook2.createCellStyle();
			Font font = workbook2.createFont();
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			style.setFont(font);
			style.setWrapText(true);
			// For Patient Details row2
			HSSFRow row2 = sheet1.createRow(5);
			row2.setHeightInPoints(20);
			HSSFCell cell2 = row2.createCell(1);
			cell2.setCellValue(new HSSFRichTextString("Patient ID"));
			cell2.setCellStyle(style);
			HSSFCell cell22 = row2.createCell(2);
			cell22.setCellValue(new HSSFRichTextString(bean.getPatientId()));
			cell22.setCellStyle(style);
			// For Patient Details row3
			HSSFRow row3 = sheet1.createRow(6);
			row3.setHeightInPoints(20);
			HSSFCell cell3 = row3.createCell(1);
			cell3.setCellValue(new HSSFRichTextString("Admission No"));
			cell3.setCellStyle(style);
			HSSFCell cell33 = row3.createCell(2);
			cell33.setCellValue(new HSSFRichTextString(bean.getEpisodeId()));
			cell33.setCellStyle(style);
			// For Patient Details row4
			HSSFRow row4 = sheet1.createRow(7);
			row4.setHeightInPoints(30);
			HSSFCell cell4 = row4.createCell(1);
			cell4.setCellValue(new HSSFRichTextString("Patient Name"));
			cell4.setCellStyle(style);
			
			HSSFCell cell44 = row4.createCell(2);
			cell44.setCellValue(new HSSFRichTextString(bean.getPatientName()));
			cell44.setCellStyle(style);
			// For Patient Details row5
			HSSFRow row5 = sheet1.createRow(8);
			row5.setHeightInPoints(20);
			HSSFCell cell5 = row5.createCell(1);
			cell5.setCellValue(new HSSFRichTextString("Admission Date"));
			cell5.setCellStyle(style);
			
			HSSFCell cell55 = row5.createCell(2);
			cell55.setCellValue(new HSSFRichTextString(bean.getAdmitDate()+" "+bean.getAdmitTime()));
			cell55.setCellStyle(style);
			// For Patient Details row5
			HSSFRow row6 = sheet1.createRow(9);
			row6.setHeightInPoints(30);
			HSSFCell cell6 = row6.createCell(1);
			cell6.setCellValue(new HSSFRichTextString("Doctor Name"));
			cell6.setCellStyle(style);
			
			HSSFCell cell66 = row6.createCell(2);
			cell66.setCellValue(new HSSFRichTextString(bean.getConsultingDr()));
			cell66.setCellStyle(style);
			// For Patient Details row5
			HSSFRow row7 = sheet1.createRow(10);
			row7.setHeightInPoints(30);
			HSSFCell cell7 = row7.createCell(1);
			cell7.setCellValue(new HSSFRichTextString("Speciality"));
			cell7.setCellStyle(style);
			
			HSSFCell cell77 = row7.createCell(2);
			cell77.setCellValue(new HSSFRichTextString(bean.getDepartmentName()));
			cell77.setCellStyle(style);
			
			HSSFCell cell8 = row2.createCell(6);
			cell8.setCellValue(new HSSFRichTextString("Bill No"));
			cell8.setCellStyle(style);
			
			HSSFCell cell88 = row2.createCell(7);
			cell88.setCellValue(new HSSFRichTextString(receiptId));
			cell88.setCellStyle(style);
			
			HSSFCell cell9 = row3.createCell(6);
			cell9.setCellValue(new HSSFRichTextString("Bill Date"));
			cell9.setCellStyle(style);
			
			HSSFCell cell99 = row3.createCell(7);
			cell99.setCellValue(new HSSFRichTextString(bean.getDischargeDate()));
			cell99.setCellStyle(style);
			
			HSSFCell cell10 = row4.createCell(6);
			cell10.setCellValue(new HSSFRichTextString("Age/Gender"));
			cell10.setCellStyle(style);
			
			HSSFCell cell101 = row4.createCell(7);
			cell101.setCellValue(new HSSFRichTextString(bean.getAge()+"/"+bean.getGender()));
			cell101.setCellStyle(style);
			
			HSSFCell cell11 = row5.createCell(6);
			cell11.setCellValue(new HSSFRichTextString("Discharge Date"));
			cell11.setCellStyle(style);
			
			HSSFCell cell111 = row5.createCell(7);
			cell111.setCellValue(new HSSFRichTextString(bean.getMedicalDischargeDate()));
			cell111.setCellStyle(style);
			
			HSSFCell cell12 = row6.createCell(6);
			cell12.setCellValue(new HSSFRichTextString("Bed Cat/Bed No"));
			cell12.setCellStyle(style);
			
			HSSFCell cell222 = row6.createCell(7);
			cell222.setCellValue(new HSSFRichTextString(bean.getRoomName()+"/"+bean.getBedName()));
			cell222.setCellStyle(style);
			
			HSSFCell cell13 = row7.createCell(6);
			cell13.setCellValue(new HSSFRichTextString("Payer"));
			cell13.setCellStyle(style);
			
			HSSFCell cell333 = row7.createCell(7);
			cell333.setCellValue(new HSSFRichTextString(bean.getPayerGroupName()));
			cell333.setCellStyle(style);
			
			//Style for row12
			HSSFCellStyle cellStyle2 = workbook2.createCellStyle();
			cellStyle2.setBorderBottom(HSSFCellStyle.BORDER_THICK);
			cellStyle2.setBottomBorderColor(IndexedColors.BLUE.getIndex());
			HSSFFont hSSFFont2 = workbook2.createFont();
			hSSFFont2.setFontName(HSSFFont.FONT_ARIAL);
			hSSFFont2.setFontHeightInPoints((short) 16);
			hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
			hSSFFont2.setColor(HSSFColor.GREEN.index);
			cellStyle2.setFont(hSSFFont2);
			cellStyle2.setBorderTop(HSSFCellStyle.BORDER_THICK);
			cellStyle2.setTopBorderColor(IndexedColors.BLUE.getIndex());
			HSSFRow row12=sheet1.createRow(12);
			row12.setHeightInPoints(30);
			row12.setRowStyle(cellStyle2);
			
			HSSFCell cell14 = row12.createCell(1);
			cell14.setCellValue(new HSSFRichTextString("DESCRIPTION"));
			cell14.setCellStyle(cellStyle2);
			
			HSSFCell cell15 = row12.createCell(3);
			cell15.setCellValue(new HSSFRichTextString("Date"));
			cell15.setCellStyle(cellStyle2);
			
			HSSFCell cell16 = row12.createCell(4);
			cell16.setCellValue(new HSSFRichTextString("QTY"));
			cell16.setCellStyle(cellStyle2);
			
			HSSFCell cell17 = row12.createCell(5);
			cell17.setCellValue(new HSSFRichTextString("RATE"));
			cell17.setCellStyle(cellStyle2);
			
			HSSFCell cell18 = row12.createCell(6);
			cell18.setCellValue(new HSSFRichTextString("CODE"));
			cell18.setCellStyle(cellStyle2);
			
			HSSFCell cell19 = row12.createCell(7);
			cell19.setCellValue(new HSSFRichTextString("AMOUNT"));
			cell19.setCellStyle(cellStyle2);
			
			LinkedHashMap<String,ArrayList> ht		=	util.getDetailsForIPPrint(bean.getEpisodeId());
			Iterator en			=	ht.keySet().iterator();
			
			HSSFCellStyle styleBed=workbook2.createCellStyle();
			HSSFFont styleBedFont = workbook2.createFont();
			styleBedFont.setFontName(HSSFFont.FONT_ARIAL);
			styleBedFont.setFontHeightInPoints((short) 12);
			styleBedFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
			styleBedFont.setColor(HSSFColor.BLACK.index);
			styleBed.setFont(styleBedFont);
			
			int lastRow=sheet1.getLastRowNum()+1;
			while(en.hasNext()) {
				String groupId=en.next().toString();
				double subTotal=0.00;
				if(groupId.equalsIgnoreCase("116")){
					ArrayList<EpisodeServiceRenderedTbl> bedPriceList				=	ht.get(groupId);
					ArrayList<EpisodeServiceRenderedTbl> emgBedList=null;
					emgBedList	=new ArrayList<EpisodeServiceRenderedTbl>();
					ArrayList<EpisodeServiceRenderedTbl> ipBedList=null;
					ipBedList	=new ArrayList<EpisodeServiceRenderedTbl>();
					ArrayList<EpisodeServiceRenderedTbl> othBedList=null;
					othBedList	=new ArrayList<EpisodeServiceRenderedTbl>();
					for(EpisodeServiceRenderedTbl ep:bedPriceList){
						if(ep.getMsServicePackRateTbl()!=null && ep.getMsServicePackRateTbl().getMasterRateTypeTbl()!=null && ep.getMsServicePackRateTbl().getMasterRateTypeTbl().getEpisodeType()!=null && ep.getMsServicePackRateTbl().getMasterRateTypeTbl().getEpisodeType().equalsIgnoreCase("emg")){
							emgBedList.add(ep);
						}else if(ep.getMsMatServiceHeaderSpTbl()!=null && ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("BEDC000001")){
							ipBedList.add(ep);
						}else{
							othBedList.add(ep);
						}
					}
					int bedCount=0;
					
					for(EpisodeServiceRenderedTbl ep:emgBedList){
						if(ep.getConfirmedQty()*ep.getServicePrice()>0){
							if(bedCount==0){
								HSSFRow rowbed=sheet1.createRow(lastRow++);
								HSSFCell cellBed=rowbed.createCell(1);
								cellBed.setCellValue(new HSSFRichTextString(ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc().toUpperCase()));
								cellBed.setCellStyle(styleBed);
								
								bedCount++;
							}
							HSSFRow rowbed11=sheet1.createRow(lastRow++);
							
							HSSFCell cellBed11=rowbed11.createCell(1);
							cellBed11.setCellValue(new HSSFRichTextString(ep.getServiceAlias()));
							
							HSSFCell cellBed12=rowbed11.createCell(3);
							cellBed12.setCellValue(new HSSFRichTextString(sdf1.format(ep.getGeneratedDate())));
							
							HSSFCell cellBed13=rowbed11.createCell(4);
							cellBed13.setCellValue(new HSSFRichTextString(ep.getConfirmedQty().toString()));
							
							HSSFCell cellBed14=rowbed11.createCell(5);
							cellBed14.setCellValue(new HSSFRichTextString(df.format(ep.getServicePrice())));
							
							HSSFCell cellBed15=rowbed11.createCell(6);
							cellBed15.setCellValue(new HSSFRichTextString(ep.getServiceCode()));
							
							HSSFCell cellBed16=rowbed11.createCell(7);
							cellBed16.setCellValue(new HSSFRichTextString(df.format(ep.getConfirmedQty()*ep.getServicePrice())));
							
							subTotal=subTotal+(ep.getConfirmedQty()*ep.getServicePrice());
						}
					}
					Hashtable<String,ArrayList< BedChargesVO>> bedHt=null;
					if(bean.getPayerGroupName().equalsIgnoreCase("SELF") || bean.getPayerGroupName().equalsIgnoreCase("CASH")){
						bedHt=util.getRateTypeWiseBedChargesForSelf(ipBedList);
					}else{
						bedHt=util.getRateTypeWiseBedChargesForPayer(ipBedList);
					}
					Iterator it=bedHt.keySet().iterator();
					while(it.hasNext()){
						if(bedCount==0){
							HSSFRow rowbed=sheet1.createRow(lastRow++);
							HSSFCell cellBed=rowbed.createCell(1);
							cellBed.setCellValue(new HSSFRichTextString("PATIENT ROOMS".toUpperCase()));
							cellBed.setCellStyle(styleBed);
					
							bedCount++;
						}
						ArrayList<BedChargesVO> bedList= bedHt.get(it.next());
						for(BedChargesVO bedVO:bedList){
							if(bedVO.getQuantity()*bedVO.getPrice()>0){
								
								HSSFRow rowbed111=sheet1.createRow(lastRow++);
								HSSFCell cellBed111=rowbed111.createCell(1);
								cellBed111.setCellValue(new HSSFRichTextString(bedVO.getName().toUpperCase()));
								
								HSSFCell cellBed121=rowbed111.createCell(3);
								cellBed121.setCellValue(new HSSFRichTextString(""));
								
								HSSFCell cellBed131=rowbed111.createCell(4);
								cellBed131.setCellValue(new HSSFRichTextString(bedVO.getQuantity().toString()));
								
								HSSFCell cellBed141=rowbed111.createCell(5);
								cellBed141.setCellValue(new HSSFRichTextString(df.format(bedVO.getPrice())));
								
								HSSFCell cellBed151=rowbed111.createCell(6);
								cellBed151.setCellValue(new HSSFRichTextString(bedVO.getServiceCode()));
								
								HSSFCell cellBed161=rowbed111.createCell(7);
								cellBed161.setCellValue(new HSSFRichTextString(df.format(bedVO.getQuantity()*bedVO.getPrice())));
								
								subTotal=subTotal+(bedVO.getQuantity()*bedVO.getPrice());
							}
						}
					}
					for(EpisodeServiceRenderedTbl ep:othBedList){
						if(ep.getConfirmedQty()*ep.getServicePrice()>0){
							if(bedCount==0){	
								HSSFRow rowbed=sheet1.createRow(lastRow++);
								HSSFCell cellBed=rowbed.createCell(1);
								cellBed.setCellValue(new HSSFRichTextString(ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc().toUpperCase()));
								cellBed.setCellStyle(styleBed);
								
								bedCount++;
							}
							HSSFRow rowbed45=sheet1.createRow(lastRow++);
							
							HSSFCell cellBed45=rowbed45.createCell(1);
							cellBed45.setCellValue(new HSSFRichTextString(ep.getServiceAlias()));
							
							HSSFCell cellBed46=rowbed45.createCell(3);
							cellBed46.setCellValue(new HSSFRichTextString(sdf1.format(ep.getGeneratedDate())));
							
							HSSFCell cellBed47=rowbed45.createCell(4);
							cellBed47.setCellValue(new HSSFRichTextString(ep.getConfirmedQty().toString()));
							
							HSSFCell cellBed48=rowbed45.createCell(5);
							cellBed48.setCellValue(new HSSFRichTextString(df.format(ep.getServicePrice())));
							
							HSSFCell cellBed49=rowbed45.createCell(6);
							cellBed49.setCellValue(new HSSFRichTextString(ep.getServiceCode()));
							
							HSSFCell cellBed499=rowbed45.createCell(7);
							cellBed499.setCellValue(new HSSFRichTextString(df.format(ep.getConfirmedQty()*ep.getServicePrice())));
							
							subTotal=subTotal+(ep.getConfirmedQty()*ep.getServicePrice());
						}
					}
				}else if(groupId.equalsIgnoreCase("166")){
					ArrayList<EpisodeServiceRenderedTbl> pharmacyList =	ht.get(groupId);
					int serCount=0;
					Hashtable<String,ArrayList<PharmacyVO>> pharHt = null;
					pharHt = util.getStoreWisePharmacy(pharmacyList);
					Iterator it = pharHt.keySet().iterator();
					while(it.hasNext()){
						String storeDesc = it.next().toString();
						if(serCount==0){
							HSSFRow rowbed=sheet1.createRow(lastRow++);
							HSSFCell cellBed=rowbed.createCell(1);
							cellBed.setCellValue(new HSSFRichTextString("PHARMACY"));
							cellBed.setCellStyle(styleBed);
							serCount++;
						}
						if(storeDesc!=null && !storeDesc.equals("")){
							HSSFRow rowbed=sheet1.createRow(lastRow++);
							HSSFCell cellBed=rowbed.createCell(1);
							cellBed.setCellValue(new HSSFRichTextString(storeDesc.toUpperCase()));
							cellBed.setCellStyle(styleBed);
						}
						ArrayList<PharmacyVO> pharmacyStoreWiseList = pharHt.get(storeDesc);
						for(PharmacyVO vo:pharmacyStoreWiseList){
							if(vo.getQuantity()*vo.getPrice()>0){
								HSSFRow rowbed111=sheet1.createRow(lastRow++);
								HSSFCell cellBed111=rowbed111.createCell(1);
								cellBed111.setCellValue(new HSSFRichTextString(vo.getMaterialDesc().toUpperCase()));
								
								HSSFCell cellBed121=rowbed111.createCell(3);
								cellBed121.setCellValue(new HSSFRichTextString(sdf1.format(vo.getGenDate())));
								
								HSSFCell cellBed131=rowbed111.createCell(4);
								cellBed131.setCellValue(new HSSFRichTextString(vo.getQuantity().toString()));
								
								HSSFCell cellBed141=rowbed111.createCell(5);
								cellBed141.setCellValue(new HSSFRichTextString(df.format(vo.getPrice())));
								
								HSSFCell cellBed151=rowbed111.createCell(6);
								cellBed151.setCellValue(new HSSFRichTextString(vo.getServiceCode()));
								
								HSSFCell cellBed161=rowbed111.createCell(7);
								cellBed161.setCellValue(new HSSFRichTextString(df.format(vo.getQuantity()*vo.getPrice())));
								
								subTotal=subTotal+(vo.getQuantity()*vo.getPrice());
							}
						}
					}
				}else{
					ArrayList<EpisodeServiceRenderedTbl> serviceList				=	ht.get(groupId);
					int serCount=0;
					for(EpisodeServiceRenderedTbl ep:serviceList){
						if(ep.getConfirmedQty()*ep.getServicePrice()>0){
							if(serCount==0){
								HSSFRow rowbed=sheet1.createRow(lastRow++);
								HSSFCell cellBed=rowbed.createCell(1);
								cellBed.setCellValue(new HSSFRichTextString(ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc().toUpperCase()));
								cellBed.setCellStyle(styleBed);
								serCount++;
							}
							String genDate		=	"";
							String serviceAlias	=	"";
							String serviceCode	=	"";
							if(ep.getGeneratedDate()!=null){
								genDate=sdf1.format(ep.getGeneratedDate());
							}
							if(ep.getMsMatServiceHeaderSpTbl()!=null && ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("DROP000021")){
								if(ep.getEmpDetailsTblOnBehalfOrderBy()!=null){
									if(ep.getEmpDetailsTblOnBehalfOrderBy()!=null && ep.getEmpDetailsTblOnBehalfOrderBy().getMasterTitleTbl()!=null){
										serviceAlias	=	ep.getEmpDetailsTblOnBehalfOrderBy().getMasterTitleTbl().getTitleDesc();
									}
									if(ep.getEmpDetailsTblOnBehalfOrderBy()!=null && ep.getEmpDetailsTblOnBehalfOrderBy().getFirstName()!=null){
										serviceAlias	=	serviceAlias+" "+ep.getEmpDetailsTblOnBehalfOrderBy().getFirstName();
									}
									if(ep.getEmpDetailsTblOnBehalfOrderBy()!=null && ep.getEmpDetailsTblOnBehalfOrderBy().getMiddleName()!=null){
										serviceAlias	=	serviceAlias+" "+ep.getEmpDetailsTblOnBehalfOrderBy().getMiddleName();
									}
									if(ep.getEmpDetailsTblOnBehalfOrderBy()!=null && ep.getEmpDetailsTblOnBehalfOrderBy().getLastName()!=null){
										serviceAlias	=	serviceAlias+" "+ep.getEmpDetailsTblOnBehalfOrderBy().getLastName();
									}
									if(ep.getEmpDetailsTblOnBehalfOrderBy().getMasterDepartmentTblByDeptId()!=null){
										serviceAlias	=	serviceAlias+","+ep.getEmpDetailsTblOnBehalfOrderBy().getMasterDepartmentTblByDeptId().getDepartmentDesc();
									}
								}else{
									if(ep.getServiceAlias()!=null){
										serviceAlias=ep.getServiceAlias();
									}else{
										serviceAlias=ep.getMsMatServiceHeaderSpTbl().getMaterialDesc();
									}
								}
							}else{
								if(ep.getServiceAlias()!=null && !ep.getServiceAlias().equals("")){
									serviceAlias=ep.getServiceAlias();
								}else{
									serviceAlias=ep.getMsMatServiceHeaderSpTbl().getMaterialDesc();
								}
							}
							if(ep.getServiceCode()!=null){
								serviceCode=ep.getServiceCode();
							}
							HSSFRow rowbed45=sheet1.createRow(lastRow++);
							
							HSSFCell cellBed45=rowbed45.createCell(1);
							cellBed45.setCellValue(new HSSFRichTextString(serviceAlias));
							
							HSSFCell cellBed46=rowbed45.createCell(3);
							cellBed46.setCellValue(new HSSFRichTextString(genDate));
							
							HSSFCell cellBed47=rowbed45.createCell(4);
							cellBed47.setCellValue(new HSSFRichTextString(ep.getConfirmedQty().toString()));
							
							HSSFCell cellBed48=rowbed45.createCell(5);
							cellBed48.setCellValue(new HSSFRichTextString(df.format(ep.getServicePrice())));
							
							HSSFCell cellBed49=rowbed45.createCell(6);
							cellBed49.setCellValue(new HSSFRichTextString(serviceCode));
							
							HSSFCell cellBed499=rowbed45.createCell(7);
							cellBed499.setCellValue(new HSSFRichTextString(df.format(ep.getConfirmedQty()*ep.getServicePrice())));			subTotal=subTotal+(ep.getConfirmedQty()*ep.getServicePrice());
						}
					}
				}
				if(subTotal>0){
					HSSFRow rowbed55=sheet1.createRow(lastRow++);
					HSSFCell cellBed55=rowbed55.createCell(6);
					cellBed55.setCellValue(new HSSFRichTextString("SUBTOTAL"));
					cellBed55.setCellStyle(styleBed);
					HSSFCell cellBed56=rowbed55.createCell(7);
					cellBed56.setCellValue(new HSSFRichTextString(df.format(subTotal)));
				}
			}
			HSSFRow rowbed61=sheet1.createRow(lastRow++);
			HSSFCell cellBed56=rowbed61.createCell(6);
			cellBed56.setCellValue(new HSSFRichTextString("TOTAL AMOUNT "));
			cellBed56.setCellStyle(styleBed);
			
			
			//GST start here
			ArrayList finalList = new ArrayList();
			finalList = util.getTableDetailsOrderByFourConditions("EpisodeServiceRenderedTbl", "episodeDetailsTbl.episodeId", bean.getEpisodeId(), "msMatServiceHeaderSpTbl.masterMaterialGroupSpTbl.materialGroupSpId", "116", "serviceAvail", "1", "deleteFlag", "1", "serviceRenderedId");				
			Iterator serIt	=	finalList.iterator();
			double cgst=0.00;
			double sgst=0.00;
			double gst=0.00;
			while (serIt.hasNext()) {
				EpisodeServiceRenderedTbl  type = (EpisodeServiceRenderedTbl) serIt.next();
				PatientServiceWiseGstTbl type1		=	(PatientServiceWiseGstTbl)util.getObject("PatientServiceWiseGstTbl", "episodeServiceRenderedTbl.serviceRenderedId", "", type.getServiceRenderedId(), 0);

				if(type1!=null && type1.getCgstPercentage()>0 && type1.getSgstPercentage()>0 && type.getServicePrice()>4999 && type.getMasterBedTbl().getNursingCategoryTbl()!=null 
						&& type.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl()!=null && 
								type.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeCode()!=null &&
					!type.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeCode().equalsIgnoreCase("ICU")
					&& !type.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeCode().equals("NICU") && !type.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeCode().equals("SUTE") &&
					!type.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeCode().equals("MBWO")){
					cgst=cgst+type1.getCgstPercentage();
					sgst=sgst+type1.getSgstPercentage();
					gst=cgst+sgst;
				}
			}
			
			HSSFCell cellBed57=rowbed61.createCell(7);
			cellBed57.setCellValue(new HSSFRichTextString((df.format(Math.round(bean.getBillAmount()-gst)))));
			if(bean.getDiscAmount()>0){
				
				HSSFRow rowbed62=sheet1.createRow(lastRow++);
				HSSFCell cellBed566=rowbed62.createCell(6);
				cellBed566.setCellValue(new HSSFRichTextString("DISCOUNT AMOUNT "));
				cellBed566.setCellStyle(styleBed);
				
				HSSFCell cellBed577=rowbed62.createCell(7);
				cellBed577.setCellValue(new HSSFRichTextString(df.format(Math.round(bean.getDiscAmount()))));
				
			}
			HSSFRow rowbed63=sheet1.createRow(lastRow++);
			
			HSSFCell cellBed566=rowbed63.createCell(6);
			cellBed566.setCellValue(new HSSFRichTextString("NET PAYABLE "));
			cellBed566.setCellStyle(styleBed);
			
			HSSFCell cellBed577=rowbed63.createCell(7);
			cellBed577.setCellValue(new HSSFRichTextString(df.format(Math.round((bean.getBillAmount()-bean.getDiscAmount())))));
			
			HSSFRow rowbed64=sheet1.createRow(lastRow++);
			HSSFCell cellBed64=rowbed64.createCell(6);
			cellBed64.setCellValue(new HSSFRichTextString("RECEIPT "));
			cellBed64.setCellStyle(styleBed);
			
			HSSFCell cellBed578=rowbed64.createCell(7);
			cellBed578.setCellValue(new HSSFRichTextString(df.format(Math.round(bean.getAmtReceived()))));
			if(bean.getLessRefund()>0){
				HSSFRow rowbed65=sheet1.createRow(lastRow++);
				
				HSSFCell cellBed65=rowbed65.createCell(6);
				cellBed65.setCellValue(new HSSFRichTextString("REFUND "));
				cellBed65.setCellStyle(styleBed);
				
				HSSFCell cellBed579=rowbed65.createCell(7);
				cellBed579.setCellValue(new HSSFRichTextString(df.format(Math.round(bean.getLessRefund()))));
			}
			balanceAmount	=	(bean.getBillAmount()+bean.getLessRefund())	-(bean.getAmtReceived()+bean.getDiscAmount());	
			HSSFRow rowbed65=sheet1.createRow(lastRow++);
			HSSFCell cellBed66=rowbed65.createCell(6);
			cellBed66.setCellValue(new HSSFRichTextString("BALANCE AMOUNT "));
			cellBed66.setCellStyle(styleBed);
			
			HSSFCell cellBed579=rowbed65.createCell(7);
			cellBed579.setCellValue(new HSSFRichTextString(df.format(Math.round(balanceAmount))));
		
			HSSFRow rowbed66=sheet1.createRow(lastRow+3);
			HSSFCell cellBed67=rowbed66.createCell(2);
			cellBed67.setCellValue(new HSSFRichTextString("PREPARED BY "));
			cellBed67.setCellStyle(styleBed);
			
			HSSFCell cellBed68=rowbed66.createCell(3);
			cellBed68.setCellValue(new HSSFRichTextString(prepareBy));
			
			
			HSSFCell cellBed69=rowbed66.createCell(6);
			cellBed69.setCellValue(new HSSFRichTextString("AUTHENTICATED BY "));
			cellBed69.setCellStyle(styleBed);
			
			HSSFCell cellBed70=rowbed66.createCell(7);
			cellBed70.setCellValue(new HSSFRichTextString(bean.getDischargeBy()));
	
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return workbook2;
	}
	//added by varshini
    public HSSFWorkbook generatePrintForPayerInExcell(PatientMainMenuVO bean,HttpServletRequest request){
		
		try{
			DecimalFormat df     	= 	new DecimalFormat("#0.00");
			SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
			String prepareBy		=	util.getLastUpdatedBy(bean.getEpisodeId());
			if(prepareBy!=null && !prepareBy.equalsIgnoreCase("")){
			}else{
				prepareBy=bean.getDischargeBy();
			}
			String 	receiptId	=	"";
			String encType		=	"";
			double balanceAmount=	0.00;
			if(bean.getReceiptNo()!=null && !bean.getReceiptNo().equals("")){
				receiptId		=		bean.getReceiptNo();
			}else if(bean.getDischargeTime()!=null && !bean.getDischargeTime().equals("")){
				receiptId		=		util.getInvoiceNo(bean.getEpisodeId(), "patient");
			}
			if(bean.getEpisodeType().equalsIgnoreCase("ipd")){
				encType="IN-PATIENT";
			}else{
				encType="DAY CARE";
			}
			String headerName	=	"";
			if(receiptId!=null && !receiptId.equals("")){
				headerName			=	encType+" FINAL BILL";
			}else{
				headerName			=	encType+" INTERIM BILL" ;
			}
			HSSFSheet sheet1 = workbook2.createSheet("IP Bill");
			sheet1.setColumnWidth(1, 4000);
			sheet1.setColumnWidth(2, 5000);
			sheet1.setColumnWidth(3, 3500);
			sheet1.setColumnWidth(4, 2000);
			sheet1.setColumnWidth(6, 6200);
			sheet1.setColumnWidth(7, 5000);
			HSSFRow row1 = sheet1.createRow(3);
			HSSFCell cell1 = row1.createCell(3);
			cell1.setCellValue(new HSSFRichTextString(headerName));
			// Style Font in cell1
			HSSFCellStyle cellStyle = workbook2.createCellStyle();
			HSSFFont hSSFFont = workbook2.createFont();
			hSSFFont.setFontName(HSSFFont.FONT_ARIAL);
			hSSFFont.setFontHeightInPoints((short) 16);
			hSSFFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
			hSSFFont.setColor(HSSFColor.GREEN.index);
			cellStyle.setFont(hSSFFont);
			//cellStyle.setLocked(true);
			cell1.setCellStyle(cellStyle);
			// Styles for below cells
			HSSFCellStyle style = workbook2.createCellStyle();
			Font font = workbook2.createFont();
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			style.setFont(font);
			style.setWrapText(true);
			// For Patient Details row2
			HSSFRow row2 = sheet1.createRow(5);
			row2.setHeightInPoints(20);
			HSSFCell cell2 = row2.createCell(1);
			cell2.setCellValue(new HSSFRichTextString("Patient ID"));
			cell2.setCellStyle(style);
			HSSFCell cell22 = row2.createCell(2);
			cell22.setCellValue(new HSSFRichTextString(bean.getPatientId()));
			cell22.setCellStyle(style);
			// For Patient Details row3
			HSSFRow row3 = sheet1.createRow(6);
			row3.setHeightInPoints(20);
			HSSFCell cell3 = row3.createCell(1);
			cell3.setCellValue(new HSSFRichTextString("Admission No"));
			cell3.setCellStyle(style);
			HSSFCell cell33 = row3.createCell(2);
			cell33.setCellValue(new HSSFRichTextString(bean.getEpisodeId()));
			cell33.setCellStyle(style);
			// For Patient Details row4
			HSSFRow row4 = sheet1.createRow(7);
			row4.setHeightInPoints(30);
			HSSFCell cell4 = row4.createCell(1);
			cell4.setCellValue(new HSSFRichTextString("Patient Name"));
			cell4.setCellStyle(style);
			
			HSSFCell cell44 = row4.createCell(2);
			cell44.setCellValue(new HSSFRichTextString(bean.getPatientName()));
			cell44.setCellStyle(style);
			// For Patient Details row5
			HSSFRow row5 = sheet1.createRow(8);
			row5.setHeightInPoints(20);
			HSSFCell cell5 = row5.createCell(1);
			cell5.setCellValue(new HSSFRichTextString("Admission Date"));
			cell5.setCellStyle(style);
			
			HSSFCell cell55 = row5.createCell(2);
			cell55.setCellValue(new HSSFRichTextString(bean.getAdmitDate()+" "+bean.getAdmitTime()));
			cell55.setCellStyle(style);
			// For Patient Details row5
			HSSFRow row6 = sheet1.createRow(9);
			row6.setHeightInPoints(30);
			HSSFCell cell6 = row6.createCell(1);
			cell6.setCellValue(new HSSFRichTextString("Doctor Name"));
			cell6.setCellStyle(style);
			
			HSSFCell cell66 = row6.createCell(2);
			cell66.setCellValue(new HSSFRichTextString(bean.getConsultingDr()));
			cell66.setCellStyle(style);
			// For Patient Details row5
			HSSFRow row7 = sheet1.createRow(10);
			row7.setHeightInPoints(30);
			HSSFCell cell7 = row7.createCell(1);
			cell7.setCellValue(new HSSFRichTextString("Speciality"));
			cell7.setCellStyle(style);
			
			HSSFCell cell77 = row7.createCell(2);
			cell77.setCellValue(new HSSFRichTextString(bean.getDepartmentName()));
			cell77.setCellStyle(style);
			
			HSSFCell cell8 = row2.createCell(6);
			cell8.setCellValue(new HSSFRichTextString("Bill No"));
			cell8.setCellStyle(style);
			
			HSSFCell cell88 = row2.createCell(7);
			cell88.setCellValue(new HSSFRichTextString(receiptId));
			cell88.setCellStyle(style);
			
			HSSFCell cell9 = row3.createCell(6);
			cell9.setCellValue(new HSSFRichTextString("Bill Date"));
			cell9.setCellStyle(style);
			
			HSSFCell cell99 = row3.createCell(7);
			cell99.setCellValue(new HSSFRichTextString(bean.getDischargeDate()));
			cell99.setCellStyle(style);
			
			HSSFCell cell10 = row4.createCell(6);
			cell10.setCellValue(new HSSFRichTextString("Age/Gender"));
			cell10.setCellStyle(style);
			
			HSSFCell cell101 = row4.createCell(7);
			cell101.setCellValue(new HSSFRichTextString(bean.getAge()+"/"+bean.getGender()));
			cell101.setCellStyle(style);
			
			HSSFCell cell11 = row5.createCell(6);
			cell11.setCellValue(new HSSFRichTextString("Discharge Date"));
			cell11.setCellStyle(style);
			
			HSSFCell cell111 = row5.createCell(7);
			cell111.setCellValue(new HSSFRichTextString(bean.getMedicalDischargeDate()));
			cell111.setCellStyle(style);
			
			HSSFCell cell12 = row6.createCell(6);
			cell12.setCellValue(new HSSFRichTextString("Bed Cat/Bed No"));
			cell12.setCellStyle(style);
			
			HSSFCell cell222 = row6.createCell(7);
			cell222.setCellValue(new HSSFRichTextString(bean.getRoomName()+"/"+bean.getBedName()));
			cell222.setCellStyle(style);
			
			HSSFCell cell13 = row7.createCell(6);
			cell13.setCellValue(new HSSFRichTextString("Payer"));
			cell13.setCellStyle(style);
			
			HSSFCell cell333 = row7.createCell(7);
			cell333.setCellValue(new HSSFRichTextString(bean.getPayerGroupName()));
			cell333.setCellStyle(style);
			
			//Style for row12
			HSSFCellStyle cellStyle2 = workbook2.createCellStyle();
			cellStyle2.setBorderBottom(HSSFCellStyle.BORDER_THICK);
			cellStyle2.setBottomBorderColor(IndexedColors.BLUE.getIndex());
			HSSFFont hSSFFont2 = workbook2.createFont();
			hSSFFont2.setFontName(HSSFFont.FONT_ARIAL);
			hSSFFont2.setFontHeightInPoints((short) 16);
			hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
			hSSFFont2.setColor(HSSFColor.GREEN.index);
			cellStyle2.setFont(hSSFFont2);
			cellStyle2.setBorderTop(HSSFCellStyle.BORDER_THICK);
			cellStyle2.setTopBorderColor(IndexedColors.BLUE.getIndex());
			HSSFRow row12=sheet1.createRow(12);
			row12.setHeightInPoints(30);
			row12.setRowStyle(cellStyle2);
			
			HSSFCell cell14 = row12.createCell(1);
			cell14.setCellValue(new HSSFRichTextString("DESCRIPTION"));
			cell14.setCellStyle(cellStyle2);
			
			HSSFCell cell15 = row12.createCell(3);
			cell15.setCellValue(new HSSFRichTextString("Date"));
			cell15.setCellStyle(cellStyle2);
			
			HSSFCell cell16 = row12.createCell(4);
			cell16.setCellValue(new HSSFRichTextString("QTY"));
			cell16.setCellStyle(cellStyle2);
			
			HSSFCell cell17 = row12.createCell(5);
			cell17.setCellValue(new HSSFRichTextString("RATE"));
			cell17.setCellStyle(cellStyle2);
			
			HSSFCell cell18 = row12.createCell(6);
			cell18.setCellValue(new HSSFRichTextString("CODE"));
			cell18.setCellStyle(cellStyle2);
			
			HSSFCell cell19 = row12.createCell(7);
			cell19.setCellValue(new HSSFRichTextString("AMOUNT"));
			cell19.setCellStyle(cellStyle2);
			
			//LinkedHashMap<String,ArrayList> ht		=	util.getDetailsForIPPrint(bean.getEpisodeId());
			LinkedHashMap<String,ArrayList> ht		=	util.getDetailsForIPPayerPrint(bean.getEpisodeId());
			Iterator en			=	ht.keySet().iterator();
			
			HSSFCellStyle styleBed=workbook2.createCellStyle();
			HSSFFont styleBedFont = workbook2.createFont();
			styleBedFont.setFontName(HSSFFont.FONT_ARIAL);
			styleBedFont.setFontHeightInPoints((short) 12);
			styleBedFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
			styleBedFont.setColor(HSSFColor.BLACK.index);
			styleBed.setFont(styleBedFont);
			
			int lastRow=sheet1.getLastRowNum()+1;
			while(en.hasNext()) {
				String groupId=en.next().toString();
				double subTotal=0.00;
				if(groupId.equalsIgnoreCase("116")){
					ArrayList<EpisodeServiceRenderedTbl> bedPriceList				=	ht.get(groupId);
					ArrayList<EpisodeServiceRenderedTbl> emgBedList=null;
					emgBedList	=new ArrayList<EpisodeServiceRenderedTbl>();
					ArrayList<EpisodeServiceRenderedTbl> ipBedList=null;
					ipBedList	=new ArrayList<EpisodeServiceRenderedTbl>();
					ArrayList<EpisodeServiceRenderedTbl> othBedList=null;
					othBedList	=new ArrayList<EpisodeServiceRenderedTbl>();
					for(EpisodeServiceRenderedTbl ep:bedPriceList){
						if(ep.getMsServicePackRateTbl()!=null && ep.getMsServicePackRateTbl().getMasterRateTypeTbl()!=null && ep.getMsServicePackRateTbl().getMasterRateTypeTbl().getEpisodeType()!=null && ep.getMsServicePackRateTbl().getMasterRateTypeTbl().getEpisodeType().equalsIgnoreCase("emg")){
							emgBedList.add(ep);
						}else if(ep.getMsMatServiceHeaderSpTbl()!=null && ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("BEDC000001")){
							ipBedList.add(ep);
						}else{
							othBedList.add(ep);
						}
					}
					int bedCount=0;
					
					for(EpisodeServiceRenderedTbl ep:emgBedList){
						if(ep.getConfirmedQty()*ep.getServicePrice()>0){
							if(bedCount==0){
								HSSFRow rowbed=sheet1.createRow(lastRow++);
								HSSFCell cellBed=rowbed.createCell(1);
								cellBed.setCellValue(new HSSFRichTextString(ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc().toUpperCase()));
								cellBed.setCellStyle(styleBed);
								
								bedCount++;
							}
							HSSFRow rowbed11=sheet1.createRow(lastRow++);
							
							HSSFCell cellBed11=rowbed11.createCell(1);
							cellBed11.setCellValue(new HSSFRichTextString(ep.getServiceAlias()));
							
							HSSFCell cellBed12=rowbed11.createCell(3);
							cellBed12.setCellValue(new HSSFRichTextString(sdf1.format(ep.getGeneratedDate())));
							
							HSSFCell cellBed13=rowbed11.createCell(4);
							cellBed13.setCellValue(new HSSFRichTextString(ep.getConfirmedQty().toString()));
							
							HSSFCell cellBed14=rowbed11.createCell(5);
							cellBed14.setCellValue(new HSSFRichTextString(df.format(ep.getServicePrice())));
							
							HSSFCell cellBed15=rowbed11.createCell(6);
							cellBed15.setCellValue(new HSSFRichTextString(ep.getServiceCode()));
							
							HSSFCell cellBed16=rowbed11.createCell(7);
							cellBed16.setCellValue(new HSSFRichTextString(df.format(ep.getConfirmedQty()*ep.getServicePrice())));
							
							subTotal=subTotal+(ep.getConfirmedQty()*ep.getServicePrice());
						}
					}
					Hashtable<String,ArrayList< BedChargesVO>> bedHt=null;
					if(bean.getPayerGroupName().equalsIgnoreCase("SELF") || bean.getPayerGroupName().equalsIgnoreCase("CASH")){
						bedHt=util.getRateTypeWiseBedChargesForSelf(ipBedList);
					}else{
						bedHt=util.getRateTypeWiseBedChargesForPayer(ipBedList);
					}
					Iterator it=bedHt.keySet().iterator();
					while(it.hasNext()){
						if(bedCount==0){
							HSSFRow rowbed=sheet1.createRow(lastRow++);
							HSSFCell cellBed=rowbed.createCell(1);
							cellBed.setCellValue(new HSSFRichTextString("PATIENT ROOMS".toUpperCase()));
							cellBed.setCellStyle(styleBed);
					
							bedCount++;
						}
						ArrayList<BedChargesVO> bedList= bedHt.get(it.next());
						for(BedChargesVO bedVO:bedList){
							if(bedVO.getQuantity()*bedVO.getPrice()>0){
								
								HSSFRow rowbed111=sheet1.createRow(lastRow++);
								HSSFCell cellBed111=rowbed111.createCell(1);
								cellBed111.setCellValue(new HSSFRichTextString(bedVO.getName().toUpperCase()));
								
								HSSFCell cellBed121=rowbed111.createCell(3);
								cellBed121.setCellValue(new HSSFRichTextString(""));
								
								HSSFCell cellBed131=rowbed111.createCell(4);
								cellBed131.setCellValue(new HSSFRichTextString(bedVO.getQuantity().toString()));
								
								HSSFCell cellBed141=rowbed111.createCell(5);
								cellBed141.setCellValue(new HSSFRichTextString(df.format(bedVO.getPrice())));
								
								HSSFCell cellBed151=rowbed111.createCell(6);
								cellBed151.setCellValue(new HSSFRichTextString(bedVO.getServiceCode()));
								
								HSSFCell cellBed161=rowbed111.createCell(7);
								cellBed161.setCellValue(new HSSFRichTextString(df.format(bedVO.getQuantity()*bedVO.getPrice())));
								
								subTotal=subTotal+(bedVO.getQuantity()*bedVO.getPrice());
							}
						}
					}
					for(EpisodeServiceRenderedTbl ep:othBedList){
						if(ep.getConfirmedQty()*ep.getServicePrice()>0){
							if(bedCount==0){	
								HSSFRow rowbed=sheet1.createRow(lastRow++);
								HSSFCell cellBed=rowbed.createCell(1);
								cellBed.setCellValue(new HSSFRichTextString(ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc().toUpperCase()));
								cellBed.setCellStyle(styleBed);
								
								bedCount++;
							}
							HSSFRow rowbed45=sheet1.createRow(lastRow++);
							
							HSSFCell cellBed45=rowbed45.createCell(1);
							cellBed45.setCellValue(new HSSFRichTextString(ep.getServiceAlias()));
							
							HSSFCell cellBed46=rowbed45.createCell(3);
							cellBed46.setCellValue(new HSSFRichTextString(sdf1.format(ep.getGeneratedDate())));
							
							HSSFCell cellBed47=rowbed45.createCell(4);
							cellBed47.setCellValue(new HSSFRichTextString(ep.getConfirmedQty().toString()));
							
							HSSFCell cellBed48=rowbed45.createCell(5);
							cellBed48.setCellValue(new HSSFRichTextString(df.format(ep.getServicePrice())));
							
							HSSFCell cellBed49=rowbed45.createCell(6);
							cellBed49.setCellValue(new HSSFRichTextString(ep.getServiceCode()));
							
							HSSFCell cellBed499=rowbed45.createCell(7);
							cellBed499.setCellValue(new HSSFRichTextString(df.format(ep.getConfirmedQty()*ep.getServicePrice())));
							
							subTotal=subTotal+(ep.getConfirmedQty()*ep.getServicePrice());
						}
					}
				}else if(groupId.equalsIgnoreCase("166")){
					ArrayList<EpisodeServiceRenderedTbl> pharmacyList =	ht.get(groupId);
					int serCount=0;
					Hashtable<String,ArrayList<PharmacyVO>> pharHt = null;
					pharHt = util.getStoreWisePharmacy(pharmacyList);
					Iterator it = pharHt.keySet().iterator();
					while(it.hasNext()){
						String storeDesc = it.next().toString();
						if(serCount==0){
							HSSFRow rowbed=sheet1.createRow(lastRow++);
							HSSFCell cellBed=rowbed.createCell(1);
							cellBed.setCellValue(new HSSFRichTextString("PHARMACY"));
							cellBed.setCellStyle(styleBed);
							serCount++;
						}
						if(storeDesc!=null && !storeDesc.equals("")){
							HSSFRow rowbed=sheet1.createRow(lastRow++);
							HSSFCell cellBed=rowbed.createCell(1);
							cellBed.setCellValue(new HSSFRichTextString(storeDesc.toUpperCase()));
							cellBed.setCellStyle(styleBed);
						}
						ArrayList<PharmacyVO> pharmacyStoreWiseList = pharHt.get(storeDesc);
						for(PharmacyVO vo:pharmacyStoreWiseList){
							if(vo.getQuantity()*vo.getPrice()>=0){
								HSSFRow rowbed111=sheet1.createRow(lastRow++);
								HSSFCell cellBed111=rowbed111.createCell(1);
								cellBed111.setCellValue(new HSSFRichTextString(vo.getMaterialDesc().toUpperCase()));
								
								HSSFCell cellBed121=rowbed111.createCell(3);
								cellBed121.setCellValue(new HSSFRichTextString(sdf1.format(vo.getGenDate())));
								
								HSSFCell cellBed131=rowbed111.createCell(4);
								cellBed131.setCellValue(new HSSFRichTextString(vo.getQuantity().toString()));
								
								HSSFCell cellBed141=rowbed111.createCell(5);
								cellBed141.setCellValue(new HSSFRichTextString(df.format(vo.getPrice())));
								
								HSSFCell cellBed151=rowbed111.createCell(6);
								cellBed151.setCellValue(new HSSFRichTextString(vo.getServiceCode()));
								
								HSSFCell cellBed161=rowbed111.createCell(7);
								cellBed161.setCellValue(new HSSFRichTextString(df.format(vo.getQuantity()*vo.getPrice())));
								
								subTotal=subTotal+(vo.getQuantity()*vo.getPrice());
							}
						}
					}
				}else{
					ArrayList<EpisodeServiceRenderedTbl> serviceList				=	ht.get(groupId);
					int serCount=0;
					for(EpisodeServiceRenderedTbl ep:serviceList){
						if(ep.getConfirmedQty()*ep.getServicePrice()>=0){
							if(serCount==0){
								HSSFRow rowbed=sheet1.createRow(lastRow++);
								HSSFCell cellBed=rowbed.createCell(1);
								cellBed.setCellValue(new HSSFRichTextString(ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc().toUpperCase()));
								cellBed.setCellStyle(styleBed);
								serCount++;
							}
							String genDate		=	"";
							String serviceAlias	=	"";
							String serviceCode	=	"";
							if(ep.getGeneratedDate()!=null){
								genDate=sdf1.format(ep.getGeneratedDate());
							}
							if(ep.getMsMatServiceHeaderSpTbl()!=null && ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("DROP000021")){
								if(ep.getEmpDetailsTblOnBehalfOrderBy()!=null){
									if(ep.getEmpDetailsTblOnBehalfOrderBy()!=null && ep.getEmpDetailsTblOnBehalfOrderBy().getMasterTitleTbl()!=null){
										serviceAlias	=	ep.getEmpDetailsTblOnBehalfOrderBy().getMasterTitleTbl().getTitleDesc();
									}
									if(ep.getEmpDetailsTblOnBehalfOrderBy()!=null && ep.getEmpDetailsTblOnBehalfOrderBy().getFirstName()!=null){
										serviceAlias	=	serviceAlias+" "+ep.getEmpDetailsTblOnBehalfOrderBy().getFirstName();
									}
									if(ep.getEmpDetailsTblOnBehalfOrderBy()!=null && ep.getEmpDetailsTblOnBehalfOrderBy().getMiddleName()!=null){
										serviceAlias	=	serviceAlias+" "+ep.getEmpDetailsTblOnBehalfOrderBy().getMiddleName();
									}
									if(ep.getEmpDetailsTblOnBehalfOrderBy()!=null && ep.getEmpDetailsTblOnBehalfOrderBy().getLastName()!=null){
										serviceAlias	=	serviceAlias+" "+ep.getEmpDetailsTblOnBehalfOrderBy().getLastName();
									}
									if(ep.getEmpDetailsTblOnBehalfOrderBy().getMasterDepartmentTblByDeptId()!=null){
										serviceAlias	=	serviceAlias+","+ep.getEmpDetailsTblOnBehalfOrderBy().getMasterDepartmentTblByDeptId().getDepartmentDesc();
									}
								}else{
									if(ep.getServiceAlias()!=null){
										serviceAlias=ep.getServiceAlias();
									}else{
										serviceAlias=ep.getMsMatServiceHeaderSpTbl().getMaterialDesc();
									}
								}
							}else{
								if(ep.getServiceAlias()!=null && !ep.getServiceAlias().equals("")){
									serviceAlias=ep.getServiceAlias();
								}else{
									serviceAlias=ep.getMsMatServiceHeaderSpTbl().getMaterialDesc();
								}
							}
							if(ep.getServiceCode()!=null){
								serviceCode=ep.getServiceCode();
							}
							HSSFRow rowbed45=sheet1.createRow(lastRow++);
							
							HSSFCell cellBed45=rowbed45.createCell(1);
							cellBed45.setCellValue(new HSSFRichTextString(serviceAlias));
							
							HSSFCell cellBed46=rowbed45.createCell(3);
							cellBed46.setCellValue(new HSSFRichTextString(genDate));
							
							HSSFCell cellBed47=rowbed45.createCell(4);
							cellBed47.setCellValue(new HSSFRichTextString(ep.getConfirmedQty().toString()));
							
							HSSFCell cellBed48=rowbed45.createCell(5);
							cellBed48.setCellValue(new HSSFRichTextString(df.format(ep.getServicePrice())));
							
							HSSFCell cellBed49=rowbed45.createCell(6);
							cellBed49.setCellValue(new HSSFRichTextString(serviceCode));
							
							HSSFCell cellBed499=rowbed45.createCell(7);
							cellBed499.setCellValue(new HSSFRichTextString(df.format(ep.getConfirmedQty()*ep.getServicePrice())));			subTotal=subTotal+(ep.getConfirmedQty()*ep.getServicePrice());
						}
					}
				}
				if(subTotal>0){
					HSSFRow rowbed55=sheet1.createRow(lastRow++);
					HSSFCell cellBed55=rowbed55.createCell(6);
					cellBed55.setCellValue(new HSSFRichTextString("SUBTOTAL"));
					cellBed55.setCellStyle(styleBed);
					HSSFCell cellBed56=rowbed55.createCell(7);
					cellBed56.setCellValue(new HSSFRichTextString(df.format(subTotal)));
				}
			}
			HSSFRow rowbed61=sheet1.createRow(lastRow++);
			HSSFCell cellBed56=rowbed61.createCell(6);
			cellBed56.setCellValue(new HSSFRichTextString("TOTAL AMOUNT "));
			cellBed56.setCellStyle(styleBed);
			
			
			//GST start here
			ArrayList finalList = new ArrayList();
			finalList = util.getTableDetailsOrderByFourConditions("EpisodeServiceRenderedTbl", "episodeDetailsTbl.episodeId", bean.getEpisodeId(), "msMatServiceHeaderSpTbl.masterMaterialGroupSpTbl.materialGroupSpId", "116", "serviceAvail", "1", "deleteFlag", "1", "serviceRenderedId");				
			Iterator serIt	=	finalList.iterator();
			double cgst=0.00;
			double sgst=0.00;
			double gst=0.00;
			while (serIt.hasNext()) {
				EpisodeServiceRenderedTbl  type = (EpisodeServiceRenderedTbl) serIt.next();
				PatientServiceWiseGstTbl type1		=	(PatientServiceWiseGstTbl)util.getObject("PatientServiceWiseGstTbl", "episodeServiceRenderedTbl.serviceRenderedId", "", type.getServiceRenderedId(), 0);

				if(type1!=null && type1.getCgstPercentage()>0 && type1.getSgstPercentage()>0 && type.getServicePrice()>4999 && type.getMasterBedTbl().getNursingCategoryTbl()!=null 
						&& type.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl()!=null && 
								type.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeCode()!=null &&
					!type.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeCode().equalsIgnoreCase("ICU")
					&& !type.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeCode().equals("NICU") && !type.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeCode().equals("SUTE") &&
					!type.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeCode().equals("MBWO")){
					cgst=cgst+type1.getCgstPercentage();
					sgst=sgst+type1.getSgstPercentage();
					gst=cgst+sgst;
				}
			}
			
			HSSFCell cellBed57=rowbed61.createCell(7);
			cellBed57.setCellValue(new HSSFRichTextString((df.format(Math.round(bean.getBillAmount()-gst)))));
			if(bean.getDiscAmount()>0){
				
				HSSFRow rowbed62=sheet1.createRow(lastRow++);
				HSSFCell cellBed566=rowbed62.createCell(6);
				cellBed566.setCellValue(new HSSFRichTextString("DISCOUNT AMOUNT "));
				cellBed566.setCellStyle(styleBed);
				
				HSSFCell cellBed577=rowbed62.createCell(7);
				cellBed577.setCellValue(new HSSFRichTextString(df.format(Math.round(bean.getDiscAmount()))));
				
			}
			HSSFRow rowbed63=sheet1.createRow(lastRow++);
			
			HSSFCell cellBed566=rowbed63.createCell(6);
			cellBed566.setCellValue(new HSSFRichTextString("NET PAYABLE "));
			cellBed566.setCellStyle(styleBed);
			
			HSSFCell cellBed577=rowbed63.createCell(7);
			cellBed577.setCellValue(new HSSFRichTextString(df.format(Math.round((bean.getBillAmount()-bean.getDiscAmount())))));
			
			HSSFRow rowbed64=sheet1.createRow(lastRow++);
			HSSFCell cellBed64=rowbed64.createCell(6);
			cellBed64.setCellValue(new HSSFRichTextString("RECEIPT "));
			cellBed64.setCellStyle(styleBed);
			
			HSSFCell cellBed578=rowbed64.createCell(7);
			cellBed578.setCellValue(new HSSFRichTextString(df.format(Math.round(bean.getAmtReceived()))));
			if(bean.getLessRefund()>0){
				HSSFRow rowbed65=sheet1.createRow(lastRow++);
				
				HSSFCell cellBed65=rowbed65.createCell(6);
				cellBed65.setCellValue(new HSSFRichTextString("REFUND "));
				cellBed65.setCellStyle(styleBed);
				
				HSSFCell cellBed579=rowbed65.createCell(7);
				cellBed579.setCellValue(new HSSFRichTextString(df.format(Math.round(bean.getLessRefund()))));
			}
			balanceAmount	=	(bean.getBillAmount()+bean.getLessRefund())	-(bean.getAmtReceived()+bean.getDiscAmount());	
			HSSFRow rowbed65=sheet1.createRow(lastRow++);
			HSSFCell cellBed66=rowbed65.createCell(6);
			cellBed66.setCellValue(new HSSFRichTextString("BALANCE AMOUNT "));
			cellBed66.setCellStyle(styleBed);
			
			HSSFCell cellBed579=rowbed65.createCell(7);
			cellBed579.setCellValue(new HSSFRichTextString(df.format(Math.round(balanceAmount))));
		
			HSSFRow rowbed66=sheet1.createRow(lastRow+3);
			HSSFCell cellBed67=rowbed66.createCell(2);
			cellBed67.setCellValue(new HSSFRichTextString("PREPARED BY "));
			cellBed67.setCellStyle(styleBed);
			
			HSSFCell cellBed68=rowbed66.createCell(3);
			cellBed68.setCellValue(new HSSFRichTextString(prepareBy));
			
			
			HSSFCell cellBed69=rowbed66.createCell(6);
			cellBed69.setCellValue(new HSSFRichTextString("AUTHENTICATED BY "));
			cellBed69.setCellStyle(styleBed);
			
			HSSFCell cellBed70=rowbed66.createCell(7);
			cellBed70.setCellValue(new HSSFRichTextString(bean.getDischargeBy()));
	
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return workbook2;
	}
	public HSSFWorkbook DischargeSummaryExcell(String patientId,String episodeId,HttpServletRequest request){
		SimpleDateFormat sdfvt 	= 	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		SimpleDateFormat sdf 	= 	new SimpleDateFormat("dd/MM/yyyy");
		EpisodeDetailsTbl epForm = null;
		String patFullName = "";
		String doctorName = "";
		String admissionDateTime="";
		String dischargeDate="";
		String generatedBy="";
		Date age2=null;
		String age="";
		String gender  =  "";
		DischargeHeaderTbl bean = (DischargeHeaderTbl)util.getObjectWithTwoConditions("DischargeHeaderTbl", "patientDetailsTbl.patientId",patientId, "episodeDetailsTbl.episodeId",episodeId);
		epForm    =  (EpisodeDetailsTbl)util.getObject("EpisodeDetailsTbl", "episodeId", episodeId, 0, 0l);
		try{
			String prepareBy		=	util.getLastUpdatedBy(bean.getEpisodeDetailsTbl().getEpisodeId());
			if(prepareBy!=null && !prepareBy.equalsIgnoreCase("")){
			}else{
				prepareBy=bean.getGeneratedBy();
			}
			if(epForm.getPatientDetailsTbl().getMasterTitleTbl()!=null){
				patFullName = epForm.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc();
			}
			if(epForm.getPatientDetailsTbl().getFirstName()!=null){
				patFullName = patFullName+" "+epForm.getPatientDetailsTbl().getFirstName();
			}
			if(epForm.getPatientDetailsTbl().getMiddleName()!=null){
				patFullName = patFullName+" "+epForm.getPatientDetailsTbl().getMiddleName();
			}
			if(epForm.getPatientDetailsTbl().getLastName()!=null){
				patFullName = patFullName+" "+epForm.getPatientDetailsTbl().getLastName();
			}
			if(epForm.getEmpDetailsTbl()!=null){
				
				if(epForm.getEmpDetailsTbl().getMasterTitleTbl()!=null && epForm.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc()!=null){
					doctorName = epForm.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
				}
				if(epForm.getEmpDetailsTbl().getFirstName()!=null){
					doctorName = doctorName+" "+epForm.getEmpDetailsTbl().getFirstName();
				}
				if(epForm.getEmpDetailsTbl().getMiddleName()!=null){
					doctorName = doctorName+" "+epForm.getEmpDetailsTbl().getMiddleName();
				}
				if(epForm.getEmpDetailsTbl().getLastName()!=null){
					doctorName = doctorName+" "+epForm.getEmpDetailsTbl().getLastName();
				}
			}
			if(epForm.getGeneratedTime()!= null) {
				admissionDateTime  = sdfvt.format(epForm.getGeneratedTime());
			}
			if(epForm!=null && epForm.getPatientDetailsTbl()!=null && epForm.getPatientDetailsTbl().getMasterGenderTbl()!=null && epForm.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()!=null )
			{
				gender = epForm.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
			}
			if(epForm.getPatientDetailsTbl().getDob()!=null){
				age2 = epForm.getPatientDetailsTbl().getDob();
				
				age=new SimpleDateFormat(util.getDateFormat()).format(age2);
				age=util.convertDatetoAge(age);
			}
			if(bean.getGeneratedBy()!=null && bean!=null)
			{
				generatedBy=bean.getGeneratedBy();
			}
			if(epForm!=null && epForm.getMedDischargeDate()!=null){
			
			       dischargeDate=sdfvt.format(epForm.getFinanceDischargeDate());
			}
			HSSFSheet sheet1 = workbook2.createSheet("Discharge Summary");
			sheet1.setColumnWidth(1, 8500);
			sheet1.setColumnWidth(2, 8500);
			sheet1.setColumnWidth(3, 3500);
			sheet1.setColumnWidth(4, 2000);
			sheet1.setColumnWidth(6, 6200);
			sheet1.setColumnWidth(7, 5000);
			HSSFRow row1 = sheet1.createRow(3);
			HSSFCell cell1 = row1.createCell(3);
			cell1.setCellValue(new HSSFRichTextString());
			// Style Font in cell1
			HSSFCellStyle cellStyle = workbook2.createCellStyle();
			HSSFFont hSSFFont = workbook2.createFont();
			hSSFFont.setFontName(HSSFFont.FONT_ARIAL);
			hSSFFont.setFontHeightInPoints((short) 16);
			hSSFFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
			hSSFFont.setColor(HSSFColor.GREEN.index);
			cellStyle.setFont(hSSFFont);
			//cellStyle.setLocked(true);
			cell1.setCellStyle(cellStyle);
			// Styles for below cells
			HSSFCellStyle style = workbook2.createCellStyle();
			Font font = workbook2.createFont();
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			style.setFont(font);
			style.setWrapText(true);
			// For Patient Details row2
			HSSFRow row2 = sheet1.createRow(5);
			row2.setHeightInPoints(20);
			HSSFCell cell2 = row2.createCell(1);
			cell2.setCellValue(new HSSFRichTextString("Patient ID"));
			cell2.setCellStyle(style);
			HSSFCell cell22 = row2.createCell(2);
			cell22.setCellValue(new HSSFRichTextString(bean.getPatientDetailsTbl().getPatientId()));
			cell22.setCellStyle(style);
			// For Patient Details row3
			HSSFRow row3 = sheet1.createRow(6);
			row3.setHeightInPoints(20);
			HSSFCell cell3 = row3.createCell(1);
			cell3.setCellValue(new HSSFRichTextString("Admission No"));
			cell3.setCellStyle(style);
			HSSFCell cell33 = row3.createCell(2);
			cell33.setCellValue(new HSSFRichTextString(bean.getEpisodeDetailsTbl().getEpisodeId()));
			cell33.setCellStyle(style);
			// For Patient Details row4
			HSSFRow row4 = sheet1.createRow(7);
			row4.setHeightInPoints(30);
			HSSFCell cell4 = row4.createCell(1);
			cell4.setCellValue(new HSSFRichTextString("Patient Name"));
			cell4.setCellStyle(style);
			
			HSSFCell cell44 = row4.createCell(2);
			cell44.setCellValue(new HSSFRichTextString(patFullName));
			cell44.setCellStyle(style);
			// For Patient Details row5
			HSSFRow row5 = sheet1.createRow(8);
			row5.setHeightInPoints(20);
			HSSFCell cell5 = row5.createCell(1);
			cell5.setCellValue(new HSSFRichTextString("Admission Date"));
			cell5.setCellStyle(style);
			
			HSSFCell cell55 = row5.createCell(2);
			cell55.setCellValue(new HSSFRichTextString(admissionDateTime));
			cell55.setCellStyle(style);
			// For Patient Details row5
			HSSFRow row6 = sheet1.createRow(9);
			row6.setHeightInPoints(30);
			HSSFCell cell6 = row6.createCell(1);
			cell6.setCellValue(new HSSFRichTextString("Doctor Name"));
			cell6.setCellStyle(style);
			
			HSSFCell cell66 = row6.createCell(2);
			cell66.setCellValue(new HSSFRichTextString(doctorName));
			cell66.setCellStyle(style);
			// For Patient Details row5
			HSSFRow row7 = sheet1.createRow(10);
			row7.setHeightInPoints(30);
			HSSFCell cell7 = row7.createCell(1);
			cell7.setCellValue(new HSSFRichTextString("Speciality"));
			cell7.setCellStyle(style);
			
			HSSFCell cell77 = row7.createCell(2);
			cell77.setCellValue(new HSSFRichTextString(epForm.getMasterDepartmentTbl().getDepartmentDesc()));
			cell77.setCellStyle(style);
			
			HSSFCell cell8 = row2.createCell(6);
			cell8.setCellValue(new HSSFRichTextString("VisitType"));
			cell8.setCellStyle(style);
			
			HSSFCell cell88 = row2.createCell(7);
			cell88.setCellValue(new HSSFRichTextString(epForm.getEpisodeType()));
			cell88.setCellStyle(style);
			
			HSSFCell cell9 = row3.createCell(6);
			cell9.setCellValue(new HSSFRichTextString("Gender"));
			cell9.setCellStyle(style);
			
			HSSFCell cell99 = row3.createCell(7);
			cell99.setCellValue(new HSSFRichTextString(gender));
			cell99.setCellStyle(style);
			
			HSSFCell cell10 = row4.createCell(6);
			cell10.setCellValue(new HSSFRichTextString("Age"));
			cell10.setCellStyle(style);
			
			HSSFCell cell101 = row4.createCell(7);
			cell101.setCellValue(new HSSFRichTextString(age));
			cell101.setCellStyle(style);
			
			HSSFCell cell11 = row5.createCell(6);
			cell11.setCellValue(new HSSFRichTextString("Discharge Date"));
			cell11.setCellStyle(style);
			
			HSSFCell cell111 = row5.createCell(7);
			cell111.setCellValue(new HSSFRichTextString(dischargeDate));
			cell111.setCellStyle(style);
			
			HSSFCell cell12 = row6.createCell(6);
			cell12.setCellValue(new HSSFRichTextString(""));
			cell12.setCellStyle(style);
			
			HSSFCell cell222 = row6.createCell(7);
			cell222.setCellValue(new HSSFRichTextString(epForm.getRoomName()+""+epForm.getBedName()));
			cell222.setCellStyle(style);
			HSSFCell cell13 = row7.createCell(6);
			cell13.setCellValue(new HSSFRichTextString(""));
			cell13.setCellStyle(style);
			
			HSSFCell cell333 = row7.createCell(7);
			cell333.setCellValue(new HSSFRichTextString());
			cell333.setCellStyle(style);
			
			HSSFCellStyle cellStyle2 = workbook2.createCellStyle();
			cellStyle2.setBorderBottom(HSSFCellStyle.BORDER_THICK);
			cellStyle2.setBottomBorderColor(IndexedColors.BLUE.getIndex());
			HSSFFont hSSFFont2 = workbook2.createFont();
			hSSFFont2.setFontName(HSSFFont.FONT_ARIAL);
			hSSFFont2.setFontHeightInPoints((short) 16);
			hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
			hSSFFont2.setColor(HSSFColor.GREEN.index);
			cellStyle2.setFont(hSSFFont2);
			cellStyle2.setBorderTop(HSSFCellStyle.BORDER_THICK);
			cellStyle2.setTopBorderColor(IndexedColors.BLUE.getIndex());
			HSSFRow row12=sheet1.createRow(12);
			row12.setHeightInPoints(30);
			row12.setRowStyle(cellStyle2);
			
			HSSFCell cell14 = row12.createCell(1);
			cell14.setCellValue(new HSSFRichTextString("Discharge Summary"));
			cell14.setCellStyle(cellStyle2);
			
			HSSFCell cell15 = row12.createCell(3);
			cell15.setCellValue(new HSSFRichTextString());
			cell15.setCellStyle(cellStyle2);
			
			HSSFCell cell16 = row12.createCell(4);
			cell16.setCellValue(new HSSFRichTextString());
			cell16.setCellStyle(cellStyle2);
			
			HSSFCell cell17 = row12.createCell(5);
			cell17.setCellValue(new HSSFRichTextString());
			cell17.setCellStyle(cellStyle2);
			
			HSSFCell cell18 = row12.createCell(6);
			cell18.setCellValue(new HSSFRichTextString());
			cell18.setCellStyle(cellStyle2);
			
			HSSFCell cell19 = row12.createCell(7);
			cell19.setCellValue(new HSSFRichTextString());
			cell19.setCellStyle(cellStyle2);
			
			if(bean!=null && bean.getDateOfSurgery()!=null && !bean.getDateOfSurgery().equals(""))
			{
			HSSFRow row21 = sheet1.createRow(14);
			row21.setHeightInPoints(30);
			HSSFCell cell21 = row21.createCell(1);
			cell21.setCellValue(new HSSFRichTextString("Date of Surgery / procedure : "));
			cell21.setCellStyle(style);
			HSSFCell cell211 = row21.createCell(2);
			cell211.setCellValue(new HSSFRichTextString(sdf.format(bean.getDateOfSurgery())));
			cell211.setCellStyle(style);
			}
			
			
			if(bean.getReferringDoctor()!=null && bean!=null && !bean.getReferringDoctor().equals(""))
			{
			HSSFRow row31 = sheet1.createRow(15);
			row31.setHeightInPoints(30);
			HSSFCell cell31 = row31.createCell(1);
			cell31.setCellValue(new HSSFRichTextString("Consultants : "));
			cell31.setCellStyle(style);
			HSSFCell cell311 = row31.createCell(2);
			cell311.setCellValue(new HSSFRichTextString(bean.getReferringDoctor()));
			cell311.setCellStyle(style);
			}
			
			if(bean.getReasonForAdm()!=null && bean!=null && !bean.getReasonForAdm().equals(""))
			{   
			HSSFRow row41 = sheet1.createRow(16);
			row41.setHeightInPoints(30);
			HSSFCell cell41 = row41.createCell(1);
			cell41.setCellValue(new HSSFRichTextString("Complaints and History of Presenting illness : "));
			cell41.setCellStyle(style);
			HSSFCell cell411 = row41.createCell(2);
			cell411.setCellValue(new HSSFRichTextString(bean.getReasonForAdm()));
			cell411.setCellStyle(style);
			}
			
			if(bean.getFinalDiag()!=null && bean!=null && !bean.getFinalDiag().equals(""))
			{ 
			HSSFRow row51 = sheet1.createRow(17);
			row51.setHeightInPoints(30);
			HSSFCell cell51 = row51.createCell(1);
			cell51.setCellValue(new HSSFRichTextString("Diagnosis at Discharge : "));
			cell51.setCellStyle(style);
			HSSFCell cell511 = row51.createCell(2);
			cell511.setCellValue(new HSSFRichTextString(bean.getFinalDiag()));
			cell511.setCellStyle(style);
			}
			
			
			if(bean.getProcedure()!=null && bean!=null && !bean.getProcedure().equals(""))
			{ 
			HSSFRow row61 = sheet1.createRow(18);
			row61.setHeightInPoints(30);
			HSSFCell cell61 = row61.createCell(1);
			cell61.setCellValue(new HSSFRichTextString("procedure(s) / Surgeries : "));
			cell61.setCellStyle(style);
			HSSFCell cell611 = row61.createCell(2);
			cell611.setCellValue(new HSSFRichTextString(bean.getProcedure()));
			cell611.setCellStyle(style);
			}
			
			
			if(bean.getPresentation()!=null && bean!=null && !bean.getPresentation().equals(""))
			{ 
			HSSFRow row71 = sheet1.createRow(19);
			row71.setHeightInPoints(30);
			HSSFCell cell71 = row71.createCell(1);
			cell71.setCellValue(new HSSFRichTextString("Hx of Presentation : "));
			cell71.setCellStyle(style);
			HSSFCell cell711 = row71.createCell(2);
			cell711.setCellValue(new HSSFRichTextString(bean.getPresentation()));
			cell711.setCellStyle(style);
			}
			
			
			if(bean.getPastMedical()!=null && bean!=null && !bean.getPastMedical().equals(""))
			{ 
			HSSFRow row81 = sheet1.createRow(20);
			row81.setHeightInPoints(30);
			HSSFCell cell81 = row81.createCell(1);
			cell81.setCellValue(new HSSFRichTextString("Past Med/Surg Hx : "));
			cell81.setCellStyle(style);
			HSSFCell cell811 = row81.createCell(2);
			cell811.setCellValue(new HSSFRichTextString(bean.getPastMedical()));
			cell811.setCellStyle(style);
			}
			
			
			
			if(bean.getAllergies()!=null && bean!=null && !bean.getAllergies().equals(""))
			{
			HSSFRow row91 = sheet1.createRow(21);
			row91.setHeightInPoints(30);
			HSSFCell cell91 = row91.createCell(1);
			cell91.setCellValue(new HSSFRichTextString("Allergies : "));
			cell91.setCellStyle(style);
			HSSFCell cell911 = row91.createCell(2);
			cell911.setCellValue(new HSSFRichTextString(bean.getAllergies()));
			cell911.setCellStyle(style);
			}
			
			
			if(bean.getPhysicalExam()!=null && bean!=null && !bean.getPhysicalExam().equals(""))
			{
			HSSFRow row101 = sheet1.createRow(22);
			row101.setHeightInPoints(30);
			HSSFCell cell1011 = row101.createCell(1);
			cell1011.setCellValue(new HSSFRichTextString("Physical / Systemic Examination : "));
			cell1011.setCellStyle(style);
			HSSFCell cell10111 = row101.createCell(2);
			cell10111.setCellValue(new HSSFRichTextString(bean.getPhysicalExam()));
			cell10111.setCellStyle(style);
			}
			
			if(bean.getHospitalCourse()!=null && bean!=null && !bean.getHospitalCourse().equals(""))
			{
			HSSFRow row111 = sheet1.createRow(23);
			row111.setHeightInPoints(30);
			HSSFCell cell1111 = row111.createCell(1);
			cell1111.setCellValue(new HSSFRichTextString("Hospital course/Treatment Given : "));
			cell1111.setCellStyle(style);
			HSSFCell cell11111 = row111.createCell(2);
			cell11111.setCellValue(new HSSFRichTextString(bean.getHospitalCourse()));
			cell11111.setCellStyle(style);
			}
			
			
			HSSFRow row121 = sheet1.createRow(24);
			row121.setHeightInPoints(30);
			HSSFCell cell1211 = row121.createCell(1);
			cell1211.setCellValue(new HSSFRichTextString("Key Test Results"));
			cell1211.setCellStyle(style);
			
			if(bean.getLabResults()!=null && bean!=null && !bean.getLabResults().equals(""))
			{
			HSSFRow row131 = sheet1.createRow(25);
			row131.setHeightInPoints(30);
			HSSFCell cell1311 = row131.createCell(1);
			cell1311.setCellValue(new HSSFRichTextString("Lab Results : "));
			cell1311.setCellStyle(style);
			HSSFCell cell13111 = row131.createCell(2);
			cell13111.setCellValue(new HSSFRichTextString(bean.getLabResults()));
			cell13111.setCellStyle(style);
			}
			
			
			if(bean.getRadResults()!=null && bean!=null && !bean.getRadResults().equals(""))
			{
			HSSFRow row141 = sheet1.createRow(26);
			row141.setHeightInPoints(30);
			HSSFCell cell1411 = row141.createCell(1);
			cell1411.setCellValue(new HSSFRichTextString("Radiology Results : "));
			cell1411.setCellStyle(style);
			HSSFCell cell14111 = row141.createCell(2);
			cell14111.setCellValue(new HSSFRichTextString(bean.getRadResults()));
			cell14111.setCellStyle(style);
			}
			
			
			if(bean.getDiagTests()!=null && bean!=null && !bean.getDiagTests().equals(""))
			{
			HSSFRow row151 = sheet1.createRow(27);
			row151.setHeightInPoints(30);
			HSSFCell cell1511 = row151.createCell(1);
			cell1511.setCellValue(new HSSFRichTextString("Other Diagnostic Tests : "));
			cell1511.setCellStyle(style);
			HSSFCell cell15111 = row151.createCell(2);
			cell15111.setCellValue(new HSSFRichTextString(bean.getDiagTests()));
			cell15111.setCellStyle(style);
			}
			
			HSSFRow row161 = sheet1.createRow(28);
			row161.setHeightInPoints(30);
			HSSFCell cell1611 = row161.createCell(1);
			cell1611.setCellValue(new HSSFRichTextString("Condition at Discharge "));
			cell1611.setCellStyle(style);
			
			if(bean.getConditionAtDischarge()!=null && bean!=null && !bean.getConditionAtDischarge().equals(""))
			{
			HSSFRow row171 = sheet1.createRow(29);
			row171.setHeightInPoints(30);
			HSSFCell cell1711 = row171.createCell(1);
			cell1711.setCellValue(new HSSFRichTextString("Condition at Discharge : "));
			cell1711.setCellStyle(style);
			HSSFCell cell17111 = row171.createCell(2);
			cell17111.setCellValue(new HSSFRichTextString(bean.getConditionAtDischarge()));
			cell17111.setCellStyle(style);
			}
			
			HSSFRow row181 = sheet1.createRow(30);
			row181.setHeightInPoints(30);
			HSSFCell cell1811 = row181.createCell(1);
			cell1811.setCellValue(new HSSFRichTextString("Medications at Discharge "));
			cell1811.setCellStyle(style);
			if(bean.getMedications()!=null && bean!=null && !bean.getMedications().equals(""))
			{
			HSSFRow row191 = sheet1.createRow(31);
			row191.setHeightInPoints(30);
			HSSFCell cell1911 = row191.createCell(1);
			cell1911.setCellValue(new HSSFRichTextString("Medications : "));
			cell1911.setCellStyle(style);
			HSSFCell cell19111 = row191.createCell(2);
			cell19111.setCellValue(new HSSFRichTextString(bean.getMedications()));
			cell19111.setCellStyle(style);
			}
			
			HSSFRow row201 = sheet1.createRow(32);
			row201.setHeightInPoints(30);
			HSSFCell cell2011 = row201.createCell(1);
			cell2011.setCellValue(new HSSFRichTextString("Patient Instructions "));
			cell2011.setCellStyle(style);
			
			
			if(bean.getDietary()!=null && bean!=null  && !bean.getDietary().equals(""))
			{
			HSSFRow row211 = sheet1.createRow(33);
			row211.setHeightInPoints(30);
			HSSFCell cell2111 = row211.createCell(1);
			cell2111.setCellValue(new HSSFRichTextString("Dietary/Activity/Others : "));
			cell2111.setCellStyle(style);
			HSSFCell cell21111 = row211.createCell(2);
			cell21111.setCellValue(new HSSFRichTextString(bean.getDietary()));
			cell21111.setCellStyle(style);
			}
			
			if(bean.getRemarks()!=null && bean!=null && !bean.getRemarks().equals(""))
			{
			HSSFRow row221 = sheet1.createRow(34);
			row221.setHeightInPoints(30);
			HSSFCell cell2211 = row221.createCell(1);
			cell2211.setCellValue(new HSSFRichTextString("Remarks : "));
			cell2211.setCellStyle(style);
			HSSFCell cell22111 = row221.createCell(2);
			cell22111.setCellValue(new HSSFRichTextString(bean.getRemarks()));
			cell22111.setCellStyle(style);
			}
			
			HSSFRow row231 = sheet1.createRow(35);
			row231.setHeightInPoints(30);
			HSSFCell cell2311 = row231.createCell(1);
			cell2311.setCellValue(new HSSFRichTextString("Follow up Advice  "));
			cell2311.setCellStyle(style);
			
			if(bean.getPendingInvest()!=null && bean!=null && !bean.getPendingInvest().equals(""))
			{
			HSSFRow row241 = sheet1.createRow(36);
			row241.setHeightInPoints(30);
			HSSFCell cell2411 = row241.createCell(1);
			cell2411.setCellValue(new HSSFRichTextString("Pending Investigations : "));
			cell2411.setCellStyle(style);
			HSSFCell cell24111 = row241.createCell(2);
			cell24111.setCellValue(new HSSFRichTextString(bean.getPendingInvest()));
			cell24111.setCellStyle(style);
			}
			
			if(bean.getAppointment()!=null && bean!=null && !bean.getAppointment().equals(""))
			{
			HSSFRow row251 = sheet1.createRow(37);
			row251.setHeightInPoints(30);
			HSSFCell cell2511 = row251.createCell(1);
			cell2511.setCellValue(new HSSFRichTextString("Follow up Appointment : "));
			cell2511.setCellStyle(style);
			HSSFCell cell25111 = row251.createCell(2);
			cell25111.setCellValue(new HSSFRichTextString(sdf.format(bean.getAppointment())));
			cell25111.setCellStyle(style);
			}
			
			if(bean.getDescription()!=null && bean!=null && !bean.getDescription().equals(""))
			{
			HSSFRow row261 = sheet1.createRow(38);
			row261.setHeightInPoints(30);
			HSSFCell cell2611 = row261.createCell(1);
			cell2611.setCellValue(new HSSFRichTextString("Follow up Appointment Remarks : "));
			cell2611.setCellStyle(style);
			HSSFCell cell26111 = row261.createCell(2);
			cell26111.setCellValue(new HSSFRichTextString(bean.getDescription()));
			cell26111.setCellStyle(style);
			}
			
			HSSFRow row271 = sheet1.createRow(39);
			row271.setHeightInPoints(30);
			HSSFCell cell2711 = row271.createCell(1);
			cell2711.setCellValue(new HSSFRichTextString("Note is Signed By : "));
			cell2711.setCellStyle(style);
			HSSFCell cell27111 = row271.createCell(2);
			cell27111.setCellValue(new HSSFRichTextString(doctorName));
			cell27111.setCellStyle(style);
			
			
			HSSFRow row291 = sheet1.createRow(42);
			row271.setHeightInPoints(30);
			HSSFCell cell2811 = row291.createCell(1);
			cell2811.setCellValue(new HSSFRichTextString("PREPARED BY: "));
			cell2811.setCellStyle(style);
			HSSFCell cell28111 = row291.createCell(2);
			cell28111.setCellValue(new HSSFRichTextString(generatedBy));
			cell28111.setCellStyle(style);
			
			
			HSSFCell cell2911 = row291.createCell(6);
			cell2911.setCellValue(new HSSFRichTextString("Generated Date"));
			cell2911.setCellStyle(style);
			
			HSSFCell cell3011 = row291.createCell(7);
			cell3011.setCellValue(new HSSFRichTextString(sdfvt.format(bean.getGeneratedDate())));
			cell3011.setCellStyle(style);
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return workbook2;
	}
	
	// start by amulya
		public HSSFWorkbook generateItemWiseReportExcel(ArrayList list,HttpServletRequest request) {
			try {

				String patientId                = "";
				String patientName              = "";
				String age                      = "";
				String episodeId                = "";
				String consultantName           = "";
				String superSpeciality          = "";
				String serviceName              = "";
				String price                    = "";
				String visitType                = "";
				String generatedBy              = "";
				String generatedTime            = "";
				String materialName             = "";
				String patientName1             = "";

				String materialId               = "";
				String materialGroupSpId        = "";
				String deptId                   = "";
				double Price                    = 0.00;
				String fromDate1                = "";
				String toDate1                  = "";
				String deptDesc                 = "";
				String materialGroupSpDesc      = "";
				String materialServiceSpDesc    = "";

				if (request.getParameter("fromDate") != null) {
					fromDate1 = request.getParameter("fromDate");
				}
				if (request.getParameter("toDate") != null) {
					toDate1 = request.getParameter("toDate");
				}
				if (fromDate1 != null && !fromDate1.equals("")) {
				}
				if (toDate1 != null && !toDate1.equals("")) {
				}

				if (request.getParameter("materialId") != null && !request.getParameter("materialId").equals("")) {

					materialId = request.getParameter("materialId");
					materialServiceSpDesc = util.getSingleColumnFromTblWithTwoConditions("materialDesc", "MsMatServiceHeaderSpTbl","materialServiceSpId", materialId, "", "");
				}

				if (request.getParameter("materialGroup") != null && !request.getParameter("materialGroup").equals("")) {
					materialGroupSpId = request.getParameter("materialGroup");
					materialGroupSpDesc = util.getSingleColumnFromTblWithTwoConditions("materialGroupSpDesc","MasterMaterialGroupSpTbl","materialGroupSpId", materialGroupSpId, "", "");
				}

				if (request.getParameter("deptId") != null	&& !request.getParameter("deptId").equals("")) {
					deptId = request.getParameter("deptId");
					deptDesc = util.getSingleColumnFromTblWithTwoConditions("departmentDesc", "MasterDepartmentTbl", "deptId",deptId, "", "");

				}
				String header = "Item Wise Report ";

				HSSFSheet sheet1 = workbook2.createSheet("generateItemWiseReportExcel");
				sheet1.setColumnWidth(1, 3000);
				sheet1.setColumnWidth(2, 5000);
				sheet1.setColumnWidth(3, 5000);
				sheet1.setColumnWidth(4, 5000);
				sheet1.setColumnWidth(5, 5000);
				sheet1.setColumnWidth(6, 5000);
				sheet1.setColumnWidth(7, 5000);
				sheet1.setColumnWidth(8, 5000);
				sheet1.setColumnWidth(9, 5000);
				sheet1.setColumnWidth(10, 5000);
				sheet1.setColumnWidth(11, 5000);
				sheet1.setColumnWidth(12, 5000);
				
				HSSFRow row1 = sheet1.createRow(1);
				HSSFCell cell1 = row1.createCell(4);
				cell1.setCellValue(new HSSFRichTextString(header));
				HSSFCellStyle cellStyle = workbook2.createCellStyle();
				HSSFFont hSSFFont = workbook2.createFont();
				hSSFFont.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont.setColor(HSSFColor.BLACK.index);
				cellStyle.setFont(hSSFFont);
				cell1.setCellStyle(cellStyle);
				// Style for row12
				HSSFCellStyle cellStyle2 = workbook2.createCellStyle();
				cellStyle2.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setBottomBorderColor(IndexedColors.BLACK.getIndex());//
				HSSFFont hSSFFont2 = workbook2.createFont();
				hSSFFont2.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont2.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle2.setFont(hSSFFont2);
				cellStyle2.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFCellStyle style = workbook2.createCellStyle();
				Font font = workbook2.createFont();
				font.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style.setFont(font);

				HSSFRow row2 = sheet1.createRow(2);
				row2.setHeightInPoints(40);

				row2.setRowStyle(cellStyle2);
				HSSFCell cell10 = row2.createCell(3);
				cell10.setCellValue(new HSSFRichTextString("From Date"));
				cell10.setCellStyle(cellStyle2);

				HSSFCell cell11 = row2.createCell(4);
				cell11.setCellValue(new HSSFRichTextString(fromDate1.toString()));
				cell11.setCellStyle(cellStyle2);

				HSSFCell cell12 = row2.createCell(5);
				cell12.setCellValue(new HSSFRichTextString("To Date"));
				cell12.setCellStyle(cellStyle2);

				HSSFCell cell13 = row2.createCell(6);
				cell13.setCellValue(new HSSFRichTextString(toDate1.toString()));
				cell13.setCellStyle(cellStyle2);

				HSSFCell cell14 = row2.createCell(7);
				cell14.setCellValue(new HSSFRichTextString("Super Speciality"));
				cell14.setCellStyle(cellStyle2);

				HSSFCell cell15 = row2.createCell(8);
				cell15.setCellValue(new HSSFRichTextString(materialGroupSpDesc.toString()));
				cell15.setCellStyle(cellStyle2);

				HSSFCell cell16 = row2.createCell(9);
				cell16.setCellValue(new HSSFRichTextString("Speciality"));
				cell16.setCellStyle(cellStyle2);

				HSSFCell cell17 = row2.createCell(10);
				cell17.setCellValue(new HSSFRichTextString(deptDesc.toString()));
				cell17.setCellStyle(cellStyle2);

				HSSFCell cell18 = row2.createCell(11);
				cell18.setCellValue(new HSSFRichTextString("Material Name"));
				cell18.setCellStyle(cellStyle2);

				HSSFCell cell19 = row2.createCell(12);
				cell19.setCellValue(new HSSFRichTextString(materialServiceSpDesc.toString()));
				cell19.setCellStyle(cellStyle2);

				HSSFRow row3 = sheet1.createRow(3);
				row3.setHeightInPoints(30);
				row3.setRowStyle(cellStyle2);

				HSSFCell cell20 = row3.createCell(0);
				cell20.setCellValue(new HSSFRichTextString("S.No"));
				cell20.setCellStyle(cellStyle2);

				HSSFCell cell21 = row3.createCell(1);
				cell21.setCellValue(new HSSFRichTextString("PatientId"));
				cell21.setCellStyle(cellStyle2);

				HSSFCell cell22 = row3.createCell(2);
				cell22.setCellValue(new HSSFRichTextString("PatientName"));
				cell22.setCellStyle(cellStyle2);

				HSSFCell cell23 = row3.createCell(3);
				cell23.setCellValue(new HSSFRichTextString("Age"));
				cell23.setCellStyle(cellStyle2);

				HSSFCell cell24 = row3.createCell(4);
				cell24.setCellValue(new HSSFRichTextString("EpisodeId"));
				cell24.setCellStyle(cellStyle2);

				HSSFCell cell25 = row3.createCell(5);
				cell25.setCellValue(new HSSFRichTextString("Consultant Name"));
				cell25.setCellStyle(cellStyle2);

				HSSFCell cell26 = row3.createCell(6);
				cell26.setCellValue(new HSSFRichTextString("Super Specilaity"));
				cell26.setCellStyle(cellStyle2);

				HSSFCell cell27 = row3.createCell(7);
				cell27.setCellValue(new HSSFRichTextString("Speciality"));
				cell27.setCellStyle(cellStyle2);

				HSSFCell cell28 = row3.createCell(8);
				cell28.setCellValue(new HSSFRichTextString("ServiceName"));
				cell28.setCellStyle(cellStyle2);

				HSSFCell cell29 = row3.createCell(9);
				cell29.setCellValue(new HSSFRichTextString("Price"));
				cell29.setCellStyle(cellStyle2);

				HSSFCell cell30 = row3.createCell(10);
				cell30.setCellValue(new HSSFRichTextString("VisitType"));
				cell30.setCellStyle(cellStyle2);

				HSSFCell cell31 = row3.createCell(11);
				cell31.setCellValue(new HSSFRichTextString("Generated By"));
				cell31.setCellStyle(cellStyle2);

				HSSFCell cell32 = row3.createCell(12);
				cell32.setCellValue(new HSSFRichTextString("Generated Time"));
				cell32.setCellStyle(cellStyle2);

				HSSFCellStyle styleBed = workbook2.createCellStyle();
				HSSFFont styleBedFont = workbook2.createFont();
				styleBedFont.setFontName(HSSFFont.FONT_ARIAL);
				styleBedFont.setFontHeightInPoints((short) 12);
				styleBedFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				styleBedFont.setColor(HSSFColor.BLACK.index);
				styleBed.setFont(styleBedFont);

				int lastRow = sheet1.getLastRowNum() + 1;
				Integer sNo = 0;

				Iterator itr = list.iterator();

				if (list != null && list.size() > 0) {

					
					while (itr.hasNext()) {
						sNo = sNo + 1;
						Object obj[] = (Object[]) itr.next();

						if (obj != null) {
							if (obj.length > 0 && obj[0] != null) {
								patientId = obj[0].toString();
							}
							if (obj.length > 1 && obj[1] != null) {
								patientName = obj[1].toString();
							}
							if (obj.length > 11 && obj[11] != null) {
								age = util.convertDatetoAge(obj[11].toString());
							}

							if (obj.length > 2 && obj[2] != null) {
								episodeId = obj[2].toString();
							}
							if (obj.length > 3 && obj[3] != null) {
								consultantName = obj[3].toString();
							}
							if (obj.length > 4 && obj[4] != null) {
								superSpeciality = obj[4].toString();
							}
							if (obj.length > 5 && obj[5] != null) {
								serviceName = obj[5].toString();
							}
							if (obj.length > 6 && obj[6] != null) {
								materialName = obj[6].toString();
							}
							if (obj.length > 7 && obj[7] != null) {
								price = obj[7].toString();
							}
							if (obj.length > 8 && obj[8] != null) {
								visitType = obj[8].toString();
							}
							if (obj.length > 9 && obj[9] != null) {
								generatedBy = obj[9].toString();
							}
							if (obj.length > 10 && obj[10] != null) {
								generatedTime = obj[10].toString();
							}

						}
						if (price != null && !price.equals("")) {
							Price = Double.parseDouble(price)+ Price;

						}
						
						HSSFRow row13 = sheet1.createRow(lastRow++);
						row13.setHeightInPoints(30);

						HSSFCell cell154 = row13.createCell(0);
						cell154.setCellValue(new HSSFRichTextString(sNo.toString()));

						HSSFCell cell155 = row13.createCell(1);
						cell155.setCellValue(new HSSFRichTextString(patientId.toString()));

						HSSFCell cell156 = row13.createCell(2);
						cell156.setCellValue(new HSSFRichTextString(patientName.toString() + " " + patientName1.toString()));

						HSSFCell cell157 = row13.createCell(3);
						cell157.setCellValue(new HSSFRichTextString(age.toString()));

						HSSFCell cell158 = row13.createCell(4);
						cell158.setCellValue(new HSSFRichTextString(episodeId.toString()));

						HSSFCell cell159 = row13.createCell(5);
						cell159.setCellValue(new HSSFRichTextString(consultantName.toString()));

						HSSFCell cell160 = row13.createCell(6);
						cell160.setCellValue(new HSSFRichTextString(superSpeciality.toString()));

						HSSFCell cell161 = row13.createCell(7);
						cell161.setCellValue(new HSSFRichTextString(serviceName.toString()));

						HSSFCell cell162 = row13.createCell(8);
						cell162.setCellValue(new HSSFRichTextString(materialName.toString()));

						HSSFCell cell163 = row13.createCell(9);
						cell163.setCellValue(new HSSFRichTextString(price.toString()));

						HSSFCell cell164 = row13.createCell(10);
						cell164.setCellValue(new HSSFRichTextString(visitType.toString()));

						HSSFCell cell165 = row13.createCell(11);
						cell165.setCellValue(new HSSFRichTextString(generatedBy.toString()));

						HSSFCell cell166 = row13.createCell(12);
						cell166.setCellValue(new HSSFRichTextString(generatedTime.toString()));
					}
				} else {
					HSSFRow row4 = sheet1.createRow(4);
					row3.setHeightInPoints(30);
					row3.setRowStyle(cellStyle2);

					HSSFCell cell33 = row4.createCell(6);
					cell33.setCellValue(new HSSFRichTextString("No       Data       Available"));
					cell33.setCellStyle(cellStyle2);
				}
				HSSFCellStyle style22 = workbook2.createCellStyle();
				Font fon22t = workbook2.createFont();
				fon22t.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style22.setFont(font);
				style22.setWrapText(false);

				HSSFCellStyle cellStyle22 = workbook2.createCellStyle();
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBottomBorderColor(IndexedColors.BLACK.getIndex());

				HSSFFont hSSFFont22 = workbook2.createFont();
				hSSFFont22.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle22.setFont(hSSFFont2);
				cellStyle22.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFRow row35 = sheet1.createRow(lastRow + 1);
				row35.setRowStyle(cellStyle22);
				
				HSSFCell cell157 = row35.createCell(8);
				cell157.setCellValue(new HSSFRichTextString(String.valueOf("TOTAL")));
				cell157.setCellStyle(cellStyle22);

				HSSFCell cell158 = row35.createCell(9);
				cell158.setCellValue(new HSSFRichTextString(String.valueOf(Price)));
				cell158.setCellStyle(cellStyle2);

			} catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return workbook2;

		}
		public HSSFWorkbook generatePharmacySaleReportExcel(ArrayList list,HttpServletRequest request) {
			try {
				String petientID                             = "";
				String pateintName                           = "";
				String practitioner                          = "";
				String department                            = "";
				String materialName                          = "";
				String quantity                              = "";
				String totalAmount                           = "";
				String genericName                           = "";
				String batchNo                               = "";
				String nursingStation                        = "";
				String floor                                 = "";
				String date                                  = "";
				String generatedBy                           = "";
				String pateintName1                          = "";
				DecimalFormat df 							 = new DecimalFormat("#0.00");
				double TotalAmount                           = 0.00;
				String fromDate1                             = "";
				String toDate1                               = "";
				SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
				if (request.getParameter("fromDate") != null) {
					fromDate1 = request.getParameter("fromDate");
				}
				if (request.getParameter("toDate") != null) {
					toDate1 = request.getParameter("toDate");
				}
				if (fromDate1 != null && !fromDate1.equals("")) {
				}
				if (toDate1 != null && !toDate1.equals("")) {
				}

				String header = "Pharmacy Sale Report ";

				HSSFSheet sheet1 = workbook2.createSheet("generatePharmacySaleReportExcel");
				sheet1.setColumnWidth(1, 3000);
				sheet1.setColumnWidth(2, 5000);
				sheet1.setColumnWidth(3, 5000);
				sheet1.setColumnWidth(4, 5000);
				sheet1.setColumnWidth(5, 5000);
				sheet1.setColumnWidth(6, 5000);
				sheet1.setColumnWidth(7, 5000);
				sheet1.setColumnWidth(8, 5000);
				sheet1.setColumnWidth(9, 5000);
				sheet1.setColumnWidth(10, 5000);
				sheet1.setColumnWidth(11, 5000);
				sheet1.setColumnWidth(12, 5000);
				HSSFRow row1 = sheet1.createRow(1);
				HSSFCell cell1 = row1.createCell(4);
				cell1.setCellValue(new HSSFRichTextString(header));
				HSSFCellStyle cellStyle = workbook2.createCellStyle();
				HSSFFont hSSFFont = workbook2.createFont();
				hSSFFont.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont.setColor(HSSFColor.BLACK.index);
				cellStyle.setFont(hSSFFont);
				cell1.setCellStyle(cellStyle);
				// Style for row12
				HSSFCellStyle cellStyle2 = workbook2.createCellStyle();
				cellStyle2.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setBottomBorderColor(IndexedColors.BLACK.getIndex());//
				HSSFFont hSSFFont2 = workbook2.createFont();
				hSSFFont2.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont2.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle2.setFont(hSSFFont2);
				cellStyle2.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFCellStyle style = workbook2.createCellStyle();
				Font font = workbook2.createFont();
				font.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style.setFont(font);

				HSSFRow row2 = sheet1.createRow(2);
				row2.setHeightInPoints(40);

				row2.setRowStyle(cellStyle2);
				HSSFCell cell10 = row2.createCell(3);
				cell10.setCellValue(new HSSFRichTextString("From Date"));
				cell10.setCellStyle(cellStyle2);

				HSSFCell cell11 = row2.createCell(4);
				cell11.setCellValue(new HSSFRichTextString(fromDate1.toString()));
				cell11.setCellStyle(cellStyle2);

				HSSFCell cell12 = row2.createCell(5);
				cell12.setCellValue(new HSSFRichTextString("To Date"));
				cell12.setCellStyle(cellStyle2);

				HSSFCell cell13 = row2.createCell(6);
				cell13.setCellValue(new HSSFRichTextString(toDate1.toString()));
				cell13.setCellStyle(cellStyle2);

				HSSFRow row3 = sheet1.createRow(3);
				row3.setHeightInPoints(30);
				row3.setRowStyle(cellStyle2);

				HSSFCell cell20 = row3.createCell(0);
				cell20.setCellValue(new HSSFRichTextString("S.No"));
				cell20.setCellStyle(cellStyle2);

				HSSFCell cell21 = row3.createCell(1);
				cell21.setCellValue(new HSSFRichTextString("petient ID"));
				cell21.setCellStyle(cellStyle2);

				HSSFCell cell22 = row3.createCell(2);
				cell22.setCellValue(new HSSFRichTextString("Patient Name"));
				cell22.setCellStyle(cellStyle2);

				HSSFCell cell23 = row3.createCell(3);
				cell23.setCellValue(new HSSFRichTextString("Practitioner"));
				cell23.setCellStyle(cellStyle2);

				HSSFCell cell24 = row3.createCell(4);
				cell24.setCellValue(new HSSFRichTextString("Department"));
				cell24.setCellStyle(cellStyle2);

				HSSFCell cell25 = row3.createCell(5);
				cell25.setCellValue(new HSSFRichTextString("Material Name"));
				cell25.setCellStyle(cellStyle2);

				HSSFCell cell26 = row3.createCell(6);
				cell26.setCellValue(new HSSFRichTextString("Quantity"));
				cell26.setCellStyle(cellStyle2);

				HSSFCell cell27 = row3.createCell(7);
				cell27.setCellValue(new HSSFRichTextString("Total Amount"));
				cell27.setCellStyle(cellStyle2);

				HSSFCell cell28 = row3.createCell(8);
				cell28.setCellValue(new HSSFRichTextString("Generic Name"));
				cell28.setCellStyle(cellStyle2);

				HSSFCell cell29 = row3.createCell(9);
				cell29.setCellValue(new HSSFRichTextString("Batch No"));
				cell29.setCellStyle(cellStyle2);

				HSSFCell cell30 = row3.createCell(10);
				cell30.setCellValue(new HSSFRichTextString("Nursing Station"));
				cell30.setCellStyle(cellStyle2);

				HSSFCell cell31 = row3.createCell(11);
				cell31.setCellValue(new HSSFRichTextString("Floor"));
				cell31.setCellStyle(cellStyle2);

				HSSFCell cell32 = row3.createCell(12);
				cell32.setCellValue(new HSSFRichTextString("Date"));
				cell32.setCellStyle(cellStyle2);

				HSSFCell cell33 = row3.createCell(13);
				cell33.setCellValue(new HSSFRichTextString("Generated By"));
				cell33.setCellStyle(cellStyle2);

				HSSFCellStyle styleBed = workbook2.createCellStyle();
				HSSFFont styleBedFont = workbook2.createFont();
				styleBedFont.setFontName(HSSFFont.FONT_ARIAL);
				styleBedFont.setFontHeightInPoints((short) 12);
				styleBedFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				styleBedFont.setColor(HSSFColor.BLACK.index);
				styleBed.setFont(styleBedFont);

				int lastRow = sheet1.getLastRowNum() + 1;
				Integer sNo = 0;

				Iterator itr = list.iterator();

				if (list != null && list.size() > 0) {

					
					while (itr.hasNext()) {
						sNo = sNo + 1;
						Object obj[] = (Object[]) itr.next();

						if (obj != null) {
							if (obj.length > 0 && obj[0] != null) {
								petientID = obj[0].toString();
							}
							if (obj.length > 1 && obj[1] != null) {
								pateintName = obj[1].toString();
							}
							if (obj.length > 2 && obj[2] != null) {
								practitioner = obj[2].toString();
							}

							if (obj.length > 3 && obj[3] != null) {
								department = obj[3].toString();
							}
							if (obj.length > 4 && obj[4] != null) {
								materialName = obj[4].toString();
							}
							if (obj.length > 5 && obj[5] != null) {
								quantity = obj[5].toString();
							}
							if (obj.length > 6 && obj[6] != null) {
								totalAmount = obj[6].toString();
							} else {
								totalAmount = "";
							}
							if (obj.length > 7 && obj[7] != null) {
								genericName = obj[7].toString();
							}
							if (obj.length > 8 && obj[8] != null) {
								batchNo = obj[8].toString();
							}
							if (obj.length > 9 && obj[9] != null) {
								nursingStation = obj[9].toString();
							}
							if (obj.length > 10 && obj[10] != null) {
								floor = obj[10].toString();
							}
							if (obj.length > 11 && obj[11] != null) {
								date = sdf.format((Date)obj[11]);
							}
							if (obj.length > 12 && obj[12] != null) {
								generatedBy = obj[12].toString();
							}
						}
						if (totalAmount != null && !totalAmount.equals("")) {
							TotalAmount = Double.parseDouble(totalAmount)+ TotalAmount;
						}
						HSSFRow row13 = sheet1.createRow(lastRow++);
						row13.setHeightInPoints(30);

						HSSFCell cell154 = row13.createCell(0);
						cell154.setCellValue(new HSSFRichTextString(sNo.toString()));

						HSSFCell cell155 = row13.createCell(1);
						cell155.setCellValue(new HSSFRichTextString(petientID.toString()));

						HSSFCell cell156 = row13.createCell(2);
						cell156.setCellValue(new HSSFRichTextString(pateintName.toString() + " " + pateintName1.toString()));

						HSSFCell cell157 = row13.createCell(3);
						cell157.setCellValue(new HSSFRichTextString(practitioner.toString()));

						HSSFCell cell158 = row13.createCell(4);
						cell158.setCellValue(new HSSFRichTextString(department.toString()));

						HSSFCell cell159 = row13.createCell(5);
						cell159.setCellValue(new HSSFRichTextString(materialName.toString()));

						HSSFCell cell160 = row13.createCell(6);
						cell160.setCellValue(new HSSFRichTextString(quantity.toString()));

						HSSFCell cell161 = row13.createCell(7);
						cell161.setCellValue(new HSSFRichTextString(totalAmount.toString()));

						HSSFCell cell162 = row13.createCell(8);
						cell162.setCellValue(new HSSFRichTextString(genericName.toString()));

						HSSFCell cell163 = row13.createCell(9);
						cell163.setCellValue(new HSSFRichTextString(batchNo.toString()));

						HSSFCell cell164 = row13.createCell(10);
						cell164.setCellValue(new HSSFRichTextString(nursingStation.toString()));

						HSSFCell cell165 = row13.createCell(11);
						cell165.setCellValue(new HSSFRichTextString(floor.toString()));

						HSSFCell cell166 = row13.createCell(12);
						cell166.setCellValue(new HSSFRichTextString(date));

						HSSFCell cell167 = row13.createCell(13);
						cell167.setCellValue(new HSSFRichTextString(generatedBy.toString()));

					}
				} else {
					HSSFRow row4 = sheet1.createRow(4);
					row3.setHeightInPoints(30);
					row3.setRowStyle(cellStyle2);

					HSSFCell cell34 = row4.createCell(6);
					cell34.setCellValue(new HSSFRichTextString("No       Data       Available"));
					cell34.setCellStyle(cellStyle2);
				}

				HSSFCellStyle style22 = workbook2.createCellStyle();
				Font fon22t = workbook2.createFont();
				fon22t.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style22.setFont(font);
				style22.setWrapText(false);

				HSSFCellStyle cellStyle22 = workbook2.createCellStyle();
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBottomBorderColor(IndexedColors.BLACK.getIndex());

				HSSFFont hSSFFont22 = workbook2.createFont();
				hSSFFont22.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle22.setFont(hSSFFont2);
				cellStyle22.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFRow row35 = sheet1.createRow(lastRow + 1);
				row35.setRowStyle(cellStyle2);
				HSSFCell cell157 = row35.createCell(6);
				cell157.setCellValue(new HSSFRichTextString("TotalAmount"));
				cell157.setCellStyle(cellStyle2);
				HSSFCell cell158 = row35.createCell(7);
				cell158.setCellValue(new HSSFRichTextString(String.valueOf(df.format(TotalAmount))));
				cell158.setCellStyle(cellStyle2);
			} catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return workbook2;

		}
		public HSSFWorkbook generateItemWiseGoodsIssueReportExcel(ArrayList list,HttpServletRequest request) {
			try {
				String gINNO                                   = "";
				String toStore                                 = "";
				String itemDesc                                = "";
				String bachNo                                  = "";
				String expDate                                 = "";
				String issuedQty                               = "";
				String totalAmount                             = "";
				String issuedDate                              = "";
				String issuedBy                                = "";
				DecimalFormat df     	                       = 	new DecimalFormat("#0.00");

				double IssuedQty1                              = 0.00;
				double TotalAmount                             = 0.00;
				String materialServiceId                       = "";
				String storeId                                 = "";
				String storeDesc                               = "";
				String materialDesc							   = "";
				String fromDate1                               = "";
				String toDate1                                 = "";
				if (request.getParameter("fromDate") != null) {
					fromDate1 = request.getParameter("fromDate");
				}
				if (request.getParameter("toDate") != null) {
					toDate1 = request.getParameter("toDate");
				}
				if (fromDate1 != null && !fromDate1.equals("")) {
				}
				if (toDate1 != null && !toDate1.equals("")) {
				}

				if(request.getParameter("storeId")!=null && !request.getParameter("storeId").equals("")){
					storeId		=	request.getParameter("storeId");
					storeDesc = util.getSingleColumnFromTblWithTwoConditions("storeDesc", "MasterStoreTbl ", "storeId", storeId, "","");
				}else{
					storeId = "";
				}
	    		if(request.getParameter("materialId")!=null && !request.getParameter("materialId").equals("")){
					materialServiceId		=	request.getParameter("materialId");
					materialDesc = util.getSingleColumnFromTblWithTwoConditions("materialDesc", "MsMatServiceHeaderSpTbl ", "materialServiceSpId", materialServiceId, "","");
					
				}
				String header = "Item Wise Goods Issue Report ";

				HSSFSheet sheet1 = workbook2.createSheet("generateItemWiseGoodsIssueReportExcel");
				
				sheet1.setColumnWidth(1, 3000);
				sheet1.setColumnWidth(2, 5000);
				sheet1.setColumnWidth(3, 5000);
				sheet1.setColumnWidth(4, 5000);
				sheet1.setColumnWidth(5, 5000);
				sheet1.setColumnWidth(6, 5000);
				sheet1.setColumnWidth(7, 5000);
				sheet1.setColumnWidth(8, 5000);
				sheet1.setColumnWidth(9, 5000);
				sheet1.setColumnWidth(10, 5000);

				HSSFRow row1 = sheet1.createRow(1);
				HSSFCell cell1 = row1.createCell(4);
				cell1.setCellValue(new HSSFRichTextString(header));
				HSSFCellStyle cellStyle = workbook2.createCellStyle();
				HSSFFont hSSFFont = workbook2.createFont();
				hSSFFont.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont.setColor(HSSFColor.BLACK.index);
				cellStyle.setFont(hSSFFont);
				cell1.setCellStyle(cellStyle);
				// Style for row12
				HSSFCellStyle cellStyle2 = workbook2.createCellStyle();
				cellStyle2.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setBottomBorderColor(IndexedColors.BLACK.getIndex());//
				HSSFFont hSSFFont2 = workbook2.createFont();
				hSSFFont2.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont2.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle2.setFont(hSSFFont2);
				cellStyle2.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFCellStyle style = workbook2.createCellStyle();
				Font font = workbook2.createFont();
				font.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style.setFont(font);

				HSSFRow row2 = sheet1.createRow(2);
				row2.setHeightInPoints(40);

				row2.setRowStyle(cellStyle2);
				HSSFCell cell10 = row2.createCell(3);
				cell10.setCellValue(new HSSFRichTextString("From Date"));
				cell10.setCellStyle(cellStyle2);

				HSSFCell cell11 = row2.createCell(4);
				cell11.setCellValue(new HSSFRichTextString(fromDate1.toString()));
				cell11.setCellStyle(cellStyle2);

				HSSFCell cell12 = row2.createCell(5);
				cell12.setCellValue(new HSSFRichTextString("To Date"));
				cell12.setCellStyle(cellStyle2);

				HSSFCell cell13 = row2.createCell(6);
				cell13.setCellValue(new HSSFRichTextString(toDate1.toString()));
				cell13.setCellStyle(cellStyle2);

				HSSFCell cell14 = row2.createCell(7);
				cell14.setCellValue(new HSSFRichTextString("Material Name"));
				cell14.setCellStyle(cellStyle2);

				HSSFCell cell15 = row2.createCell(8);
				cell15.setCellValue(new HSSFRichTextString(materialDesc.toString()));
				cell15.setCellStyle(cellStyle2);

				HSSFCell cell16 = row2.createCell(9);
				cell16.setCellValue(new HSSFRichTextString("Storage Location"));
				cell16.setCellStyle(cellStyle2);

				HSSFCell cell17 = row2.createCell(10);
				cell17.setCellValue(new HSSFRichTextString(storeDesc.toString()));
				cell17.setCellStyle(cellStyle2);

				HSSFRow row3 = sheet1.createRow(3);
				row3.setHeightInPoints(30);
				row3.setRowStyle(cellStyle2);

				HSSFCell cell20 = row3.createCell(0);
				cell20.setCellValue(new HSSFRichTextString("S.No"));
				cell20.setCellStyle(cellStyle2);

				HSSFCell cell21 = row3.createCell(1);
				cell21.setCellValue(new HSSFRichTextString("GIN NO"));
				cell21.setCellStyle(cellStyle2);

				HSSFCell cell22 = row3.createCell(2);
				cell22.setCellValue(new HSSFRichTextString("To Store"));
				cell22.setCellStyle(cellStyle2);

				HSSFCell cell23 = row3.createCell(3);
				cell23.setCellValue(new HSSFRichTextString("Item Desc"));
				cell23.setCellStyle(cellStyle2);

				HSSFCell cell24 = row3.createCell(4);
				cell24.setCellValue(new HSSFRichTextString("Bach No"));
				cell24.setCellStyle(cellStyle2);

				HSSFCell cell25 = row3.createCell(5);
				cell25.setCellValue(new HSSFRichTextString(" Exp date"));
				cell25.setCellStyle(cellStyle2);

				HSSFCell cell26 = row3.createCell(6);
				cell26.setCellValue(new HSSFRichTextString("Issued Qty"));
				cell26.setCellStyle(cellStyle2);

				HSSFCell cell27 = row3.createCell(7);
				cell27.setCellValue(new HSSFRichTextString("Total Amount"));
				cell27.setCellStyle(cellStyle2);

				HSSFCell cell28 = row3.createCell(8);
				cell28.setCellValue(new HSSFRichTextString("Issued Date"));
				cell28.setCellStyle(cellStyle2);

				HSSFCell cell29 = row3.createCell(9);
				cell29.setCellValue(new HSSFRichTextString("Issued By"));
				cell29.setCellStyle(cellStyle2);

				HSSFCellStyle styleBed = workbook2.createCellStyle();
				HSSFFont styleBedFont = workbook2.createFont();
				styleBedFont.setFontName(HSSFFont.FONT_ARIAL);
				styleBedFont.setFontHeightInPoints((short) 12);
				styleBedFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				styleBedFont.setColor(HSSFColor.BLACK.index);
				styleBed.setFont(styleBedFont);

				int lastRow = sheet1.getLastRowNum() + 1;
				Integer sNo = 0;

				Iterator itr = list.iterator();

				if (list != null && list.size() > 0) {

					
					while (itr.hasNext()) {
						sNo = sNo + 1;
						Object obj[] = (Object[]) itr.next();

						    if (obj != null) {
							if (obj.length > 1 && obj[0] != null) {
								gINNO = obj[0].toString();
							}
							if (obj.length > 1 && obj[1] != null) {
								toStore = obj[1].toString();
							}
							if (obj.length > 2 && obj[2] != null) {
								itemDesc = obj[2].toString();
							}

							if (obj.length > 3 && obj[3] != null) {
								bachNo = obj[3].toString();
							}
							if (obj.length > 4 && obj[4] != null) {
								expDate = obj[4].toString();
							}
							if (obj.length > 5 && obj[5] != null) {
								issuedQty = obj[5].toString();
							}
							if (obj.length > 6 && obj[6] != null) {
								totalAmount = obj[6].toString();

							}
							if (obj.length > 7 && obj[7] != null) {
								issuedDate = obj[7].toString();
							}
							if (obj.length > 8 && obj[8] != null) {
								issuedBy = obj[8].toString();
							}

						}
						if (totalAmount != null && !totalAmount.equals("")) {
							TotalAmount = Double.parseDouble(totalAmount)+ TotalAmount;
						}
						if (issuedQty != null && !issuedQty.equals("")) {
							IssuedQty1 = Double.parseDouble(issuedQty) + IssuedQty1;
						}
						HSSFRow row13 = sheet1.createRow(lastRow++);
						row13.setHeightInPoints(30);

						HSSFCell cell154 = row13.createCell(0);
						cell154.setCellValue(new HSSFRichTextString(sNo.toString()));

						HSSFCell cell155 = row13.createCell(1);
						cell155.setCellValue(new HSSFRichTextString(gINNO.toString()));

						HSSFCell cell156 = row13.createCell(2);
						cell156.setCellValue(new HSSFRichTextString(toStore.toString()));

						HSSFCell cell157 = row13.createCell(3);
						cell157.setCellValue(new HSSFRichTextString(itemDesc.toString()));

						HSSFCell cell158 = row13.createCell(4);
						cell158.setCellValue(new HSSFRichTextString(bachNo.toString()));

						HSSFCell cell159 = row13.createCell(5);
						cell159.setCellValue(new HSSFRichTextString(expDate.toString()));

						HSSFCell cell160 = row13.createCell(6);
						cell160.setCellValue(new HSSFRichTextString(issuedQty.toString()));

						HSSFCell cell161 = row13.createCell(7);
						cell161.setCellValue(new HSSFRichTextString(totalAmount.toString()));

						HSSFCell cell162 = row13.createCell(8);
						cell162.setCellValue(new HSSFRichTextString(issuedDate.toString()));

						HSSFCell cell163 = row13.createCell(9);
						cell163.setCellValue(new HSSFRichTextString(issuedBy.toString()));
					}
				} else {
					HSSFRow row4 = sheet1.createRow(4);
					row3.setHeightInPoints(30);
					row3.setRowStyle(cellStyle2);

					HSSFCell cell30 = row4.createCell(6);
					cell30.setCellValue(new HSSFRichTextString("No       Data       Available"));
					cell30.setCellStyle(cellStyle2);
				}

				HSSFCellStyle style22 = workbook2.createCellStyle();
				Font fon22t = workbook2.createFont();
				fon22t.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style22.setFont(font);
				style22.setWrapText(false);

				HSSFCellStyle cellStyle22 = workbook2.createCellStyle();
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBottomBorderColor(IndexedColors.BLACK.getIndex());

				HSSFFont hSSFFont22 = workbook2.createFont();
				hSSFFont22.setFontName(HSSFFont.FONT_ARIAL);
				
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle22.setFont(hSSFFont2);
				cellStyle22.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFRow row35 = sheet1.createRow(lastRow + 1);
				row35.setRowStyle(cellStyle2);
				HSSFCell cell156 = row35.createCell(6);
				cell156.setCellValue(new HSSFRichTextString(String.valueOf(IssuedQty1)));
				cell156.setCellStyle(cellStyle2);

				HSSFCell cell158 = row35.createCell(7);
				cell158.setCellValue(new HSSFRichTextString(String.valueOf(df.format(TotalAmount))));
				cell158.setCellStyle(cellStyle2);

			} catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return workbook2;

		}

		public HSSFWorkbook generateOPPaymentDetailsReportExcel(ArrayList list,HttpServletRequest request) {
			try {
				String patientId 							= "";
				String patientName 							= "";
				String episodeId 							= "";
				String billAmount							= "";
				String receivedAmount 						= "";
				String outstandingAmount 					= "";
				String discountAmount 						= "";
				String refundAmount 						= "";
				String generatedDate 						= "";
				double BillAmount 							= 0.00;
				double ReceivedAmount 						= 0.00;
				double OutstandingAmount 					= 0.00;
				double DiscountAmount 						= 0.00;
				double RefundAmount 						= 0.00;

				DecimalFormat df 							= new DecimalFormat("####0.00");

				String fromDate1 							= "";
				String toDate1 								= "";
				if (request.getParameter("fromDate") != null) {
					fromDate1 = request.getParameter("fromDate");
				}
				if (request.getParameter("toDate") != null) {
					toDate1 = request.getParameter("toDate");
				}
				String header = "OP Payment Details Report ";

				HSSFSheet sheet1 = workbook2.createSheet("generateOPPaymentDetailsReportExcel");
				
				sheet1.setColumnWidth(1, 3000);
				sheet1.setColumnWidth(2, 5000);
				sheet1.setColumnWidth(3, 5000);
				sheet1.setColumnWidth(4, 5000);
				sheet1.setColumnWidth(5, 5000);
				sheet1.setColumnWidth(6, 5000);
				sheet1.setColumnWidth(7, 5000);
				sheet1.setColumnWidth(8, 5000);
				sheet1.setColumnWidth(9, 5000);
				sheet1.setColumnWidth(10, 5000);
				sheet1.setColumnWidth(11, 5000);

				HSSFRow row1 = sheet1.createRow(1);
				HSSFCell cell1 = row1.createCell(4);
				cell1.setCellValue(new HSSFRichTextString(header));
				HSSFCellStyle cellStyle = workbook2.createCellStyle();
				HSSFFont hSSFFont = workbook2.createFont();
				hSSFFont.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont.setColor(HSSFColor.BLACK.index);
				cellStyle.setFont(hSSFFont);
				cell1.setCellStyle(cellStyle);
				// Style for row12
				HSSFCellStyle cellStyle2 = workbook2.createCellStyle();
				cellStyle2.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setBottomBorderColor(IndexedColors.BLACK.getIndex());//
				HSSFFont hSSFFont2 = workbook2.createFont();
				hSSFFont2.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont2.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle2.setFont(hSSFFont2);
				cellStyle2.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFCellStyle style = workbook2.createCellStyle();
				Font font = workbook2.createFont();
				font.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style.setFont(font);

				HSSFRow row2 = sheet1.createRow(2);
				row2.setHeightInPoints(40);

				row2.setRowStyle(cellStyle2);
				HSSFCell cell10 = row2.createCell(3);
				cell10.setCellValue(new HSSFRichTextString("From Date"));
				cell10.setCellStyle(cellStyle2);

				HSSFCell cell11 = row2.createCell(4);
				cell11.setCellValue(new HSSFRichTextString(fromDate1.toString()));
				cell11.setCellStyle(cellStyle2);

				HSSFCell cell12 = row2.createCell(5);
				cell12.setCellValue(new HSSFRichTextString("To Date"));
				cell12.setCellStyle(cellStyle2);

				HSSFCell cell13 = row2.createCell(6);
				cell13.setCellValue(new HSSFRichTextString(toDate1.toString()));
				cell13.setCellStyle(cellStyle2);

				HSSFRow row3 = sheet1.createRow(3);
				row3.setHeightInPoints(30);
				row3.setRowStyle(cellStyle2);

				HSSFCell cell20 = row3.createCell(0);
				cell20.setCellValue(new HSSFRichTextString("S.No"));
				cell20.setCellStyle(cellStyle2);

				HSSFCell cell21 = row3.createCell(1);
				cell21.setCellValue(new HSSFRichTextString("Patient Id"));
				cell21.setCellStyle(cellStyle2);

				HSSFCell cell22 = row3.createCell(2);
				cell22.setCellValue(new HSSFRichTextString("Patient Name"));
				cell22.setCellStyle(cellStyle2);

				HSSFCell cell23 = row3.createCell(3);
				cell23.setCellValue(new HSSFRichTextString("Episode Id"));
				cell23.setCellStyle(cellStyle2);

				HSSFCell cell25 = row3.createCell(4);
				cell25.setCellValue(new HSSFRichTextString(" Bill Amount"));
				cell25.setCellStyle(cellStyle2);

				HSSFCell cell26 = row3.createCell(5);
				cell26.setCellValue(new HSSFRichTextString("Received Amount"));
				cell26.setCellStyle(cellStyle2);

				HSSFCell cell27 = row3.createCell(6);
				cell27.setCellValue(new HSSFRichTextString("Outstanding Amount"));
				cell27.setCellStyle(cellStyle2);

				HSSFCell cell28 = row3.createCell(7);
				cell28.setCellValue(new HSSFRichTextString("Discount Amount"));
				cell28.setCellStyle(cellStyle2);

				HSSFCell cell29 = row3.createCell(8);
				cell29.setCellValue(new HSSFRichTextString("Refund Amount"));
				cell29.setCellStyle(cellStyle2);

				HSSFCell cell30 = row3.createCell(9);
				cell30.setCellValue(new HSSFRichTextString("Generated Date"));
				cell30.setCellStyle(cellStyle2);

				HSSFCellStyle styleBed = workbook2.createCellStyle();
				HSSFFont styleBedFont = workbook2.createFont();
				styleBedFont.setFontName(HSSFFont.FONT_ARIAL);
				styleBedFont.setFontHeightInPoints((short) 12);
				styleBedFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				styleBedFont.setColor(HSSFColor.BLACK.index);
				styleBed.setFont(styleBedFont);

				int lastRow = sheet1.getLastRowNum() + 1;
				Integer sNo = 0;

				Iterator itr = list.iterator();

				if (list != null && list.size() > 0) {

					
					while (itr.hasNext()) {
						sNo = sNo + 1;
						Object obj[] = (Object[]) itr.next();

						    if (obj != null) {
							if (obj.length > 1 && obj[0] != null) {
								patientId = obj[0].toString();
							}
							if (obj.length > 1 && obj[1] != null) {
								patientName = obj[1].toString();
							}
							if (obj.length > 2 && obj[2] != null) {
								episodeId = obj[2].toString();
							}

							
							if (obj.length > 3 && obj[3] != null) {
								billAmount = obj[3].toString();
							}
							if (obj.length > 4 && obj[4] != null) {
								receivedAmount = obj[4].toString();
							}
							if (obj.length > 5 && obj[5] != null) {
								outstandingAmount = obj[5].toString();
							} else {
								outstandingAmount = "";
							}
							if (obj.length > 6 && obj[6] != null) {
								discountAmount = obj[6].toString();
							} else {
								discountAmount = "";
							}
							if (obj.length > 7 && obj[7] != null) {
								refundAmount = obj[7].toString();
							} else {
								refundAmount = "";
							}
							if (obj.length > 8 && obj[8] != null) {
								generatedDate = obj[8].toString();
							}

						}

						
						if (billAmount != null && !billAmount.equals("")) {
							BillAmount = Double.parseDouble(billAmount)+ BillAmount;
						}

						if (receivedAmount != null && !receivedAmount.equals("")) {
							ReceivedAmount = Double.parseDouble(receivedAmount)+ ReceivedAmount;
						}

						if (outstandingAmount != null
								&& !outstandingAmount.equals("")) {
							OutstandingAmount = Double.parseDouble(outstandingAmount)+ OutstandingAmount;
						}

						if (discountAmount != null && !discountAmount.equals("")) {
							DiscountAmount = Double.parseDouble(discountAmount)+ DiscountAmount;
						}

						if (refundAmount != null && !refundAmount.equals("")) {
							RefundAmount = Double.parseDouble(refundAmount)+ RefundAmount;
						}
						HSSFRow row13 = sheet1.createRow(lastRow++);
						row13.setHeightInPoints(30);
						

						HSSFCell cell154 = row13.createCell(0);
						cell154.setCellValue(new HSSFRichTextString(sNo.toString()));

						HSSFCell cell155 = row13.createCell(1);
						cell155.setCellValue(new HSSFRichTextString(patientId.toString()));

						HSSFCell cell156 = row13.createCell(2);
						cell156.setCellValue(new HSSFRichTextString(patientName.toString()));

						HSSFCell cell157 = row13.createCell(3);
						cell157.setCellValue(new HSSFRichTextString(episodeId.toString()));


						HSSFCell cell159 = row13.createCell(4);
						cell159.setCellValue(new HSSFRichTextString(billAmount.toString()));

						HSSFCell cell160 = row13.createCell(5);
						cell160.setCellValue(new HSSFRichTextString(receivedAmount.toString()));

						HSSFCell cell161 = row13.createCell(6);
						cell161.setCellValue(new HSSFRichTextString(outstandingAmount.toString()));

						HSSFCell cell162 = row13.createCell(7);
						cell162.setCellValue(new HSSFRichTextString(discountAmount.toString()));

						HSSFCell cell163 = row13.createCell(8);
						cell163.setCellValue(new HSSFRichTextString(refundAmount.toString()));

						HSSFCell cell164 = row13.createCell(9);
						cell164.setCellValue(new HSSFRichTextString(generatedDate.toString()));

					}
				} else {
					HSSFRow row4 = sheet1.createRow(4);
					row3.setHeightInPoints(30);
					row3.setRowStyle(cellStyle2);

					HSSFCell cell31 = row4.createCell(6);
					cell31.setCellValue(new HSSFRichTextString(
							"No       Data       Available"));
					cell31.setCellStyle(cellStyle2);
				}

				HSSFCellStyle style22 = workbook2.createCellStyle();
				Font fon22t = workbook2.createFont();
				fon22t.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style22.setFont(font);
				style22.setWrapText(false);

				HSSFCellStyle cellStyle22 = workbook2.createCellStyle();
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBottomBorderColor(IndexedColors.BLACK.getIndex());

				HSSFFont hSSFFont22 = workbook2.createFont();
				hSSFFont22.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle22.setFont(hSSFFont2);
				cellStyle22.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFRow row35 = sheet1.createRow(lastRow + 1);
				row35.setRowStyle(cellStyle2);
				HSSFCell cell164 = row35.createCell(3);
				cell164.setCellValue(new HSSFRichTextString("Total"));
				cell164.setCellStyle(cellStyle2);

		

				HSSFCell cell166 = row35.createCell(4);
				cell166.setCellValue(new HSSFRichTextString(String.valueOf(df.format(BillAmount))));
				cell166.setCellStyle(cellStyle2);

				HSSFCell cell167 = row35.createCell(5);
				cell167.setCellValue(new HSSFRichTextString(String.valueOf(df.format(ReceivedAmount))));
				cell167.setCellStyle(cellStyle2);

				HSSFCell cell168 = row35.createCell(6);
				cell168.setCellValue(new HSSFRichTextString(String.valueOf(df.format(OutstandingAmount))));
				cell168.setCellStyle(cellStyle2);

				HSSFCell cell169 = row35.createCell(7);
				cell169.setCellValue(new HSSFRichTextString(String.valueOf(df.format(DiscountAmount))));
				cell169.setCellStyle(cellStyle2);

				HSSFCell cell170 = row35.createCell(8);
				cell170.setCellValue(new HSSFRichTextString(String.valueOf(df.format(RefundAmount))));

			} catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return workbook2;
		}

		public HSSFWorkbook generateadmissionReportExcel(ArrayList list,HttpServletRequest request) {
			try {
				String patientID 							= "";
				String patientName							= "";
				String encounterID 							= "";
				String admissionDate 						= "";
				String speciality 							= "";
				String consultantName 						= "";
				String refDoctor 							= "";
				String details 								= "";
				String roomType 							= "";
				String bedName	 							= "";
				String location 							= "";
				String city 								= "";
				String district 							= "";
				String state 								= "";
				String country 								= "";
				String payer 								= "";

				String fromDate1 							= "";
				String toDate1 								= "";
				if (request.getParameter("fromDate") != null) {
					fromDate1 = request.getParameter("fromDate");
				}
				if (request.getParameter("toDate") != null) {
					toDate1 = request.getParameter("toDate");
				}
				if (fromDate1 != null && !fromDate1.equals("")) {
				}
				if (toDate1 != null && !toDate1.equals("")) {
				}

				String header = "Admission Report ";

				HSSFSheet sheet1 = workbook2.createSheet("generateadmissionReportExcel");
				
				sheet1.setColumnWidth(1, 3000);
				sheet1.setColumnWidth(2, 5000);
				sheet1.setColumnWidth(3, 5000);
				sheet1.setColumnWidth(4, 5000);
				sheet1.setColumnWidth(5, 5000);
				sheet1.setColumnWidth(6, 5000);
				sheet1.setColumnWidth(7, 5000);
				sheet1.setColumnWidth(8, 5000);
				sheet1.setColumnWidth(9, 5000);
				sheet1.setColumnWidth(10, 5000);
				sheet1.setColumnWidth(11, 5000);
				sheet1.setColumnWidth(12, 5000);
				sheet1.setColumnWidth(13, 5000);
				sheet1.setColumnWidth(14, 5000);
				sheet1.setColumnWidth(15, 5000);
				sheet1.setColumnWidth(16, 5000);
				sheet1.setColumnWidth(17, 5000);

				HSSFRow row1 = sheet1.createRow(1);
				HSSFCell cell1 = row1.createCell(4);
				cell1.setCellValue(new HSSFRichTextString(header));
				HSSFCellStyle cellStyle = workbook2.createCellStyle();
				HSSFFont hSSFFont = workbook2.createFont();
				hSSFFont.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont.setColor(HSSFColor.BLACK.index);
				cellStyle.setFont(hSSFFont);
				cell1.setCellStyle(cellStyle);
				// Style for row12
				HSSFCellStyle cellStyle2 = workbook2.createCellStyle();
				cellStyle2.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setBottomBorderColor(IndexedColors.BLACK.getIndex());//
				HSSFFont hSSFFont2 = workbook2.createFont();
				hSSFFont2.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont2.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle2.setFont(hSSFFont2);
				cellStyle2.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFCellStyle style = workbook2.createCellStyle();
				Font font = workbook2.createFont();
				font.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style.setFont(font);

				HSSFRow row2 = sheet1.createRow(2);
				row2.setHeightInPoints(40);

				row2.setRowStyle(cellStyle2);
				HSSFCell cell10 = row2.createCell(3);
				cell10.setCellValue(new HSSFRichTextString("From Date"));
				cell10.setCellStyle(cellStyle2);

				HSSFCell cell11 = row2.createCell(4);
				cell11.setCellValue(new HSSFRichTextString(fromDate1.toString()));
				cell11.setCellStyle(cellStyle2);

				HSSFCell cell12 = row2.createCell(5);
				cell12.setCellValue(new HSSFRichTextString("To Date"));
				cell12.setCellStyle(cellStyle2);

				HSSFCell cell13 = row2.createCell(6);
				cell13.setCellValue(new HSSFRichTextString(toDate1.toString()));
				cell13.setCellStyle(cellStyle2);

				HSSFRow row3 = sheet1.createRow(3);
				row3.setHeightInPoints(30);
				row3.setRowStyle(cellStyle2);

				HSSFCell cell20 = row3.createCell(0);
				cell20.setCellValue(new HSSFRichTextString("S.No"));
				cell20.setCellStyle(cellStyle2);

				HSSFCell cell21 = row3.createCell(1);
				cell21.setCellValue(new HSSFRichTextString("Patient ID"));
				cell21.setCellStyle(cellStyle2);

				HSSFCell cell22 = row3.createCell(2);
				cell22.setCellValue(new HSSFRichTextString("Patient Name"));
				cell22.setCellStyle(cellStyle2);

				HSSFCell cell23 = row3.createCell(3);
				cell23.setCellValue(new HSSFRichTextString("Encounter ID"));
				cell23.setCellStyle(cellStyle2);

				HSSFCell cell24 = row3.createCell(4);
				cell24.setCellValue(new HSSFRichTextString("Admission Date"));
				cell24.setCellStyle(cellStyle2);

				HSSFCell cell25 = row3.createCell(5);
				cell25.setCellValue(new HSSFRichTextString(" Speciality"));
				cell25.setCellStyle(cellStyle2);

				HSSFCell cell26 = row3.createCell(6);
				cell26.setCellValue(new HSSFRichTextString("Consultant name"));
				cell26.setCellStyle(cellStyle2);

				HSSFCell cell27 = row3.createCell(7);
				cell27.setCellValue(new HSSFRichTextString("Ref Doctor"));
				cell27.setCellStyle(cellStyle2);

				HSSFCell cell28 = row3.createCell(8);
				cell28.setCellValue(new HSSFRichTextString("Details"));
				cell28.setCellStyle(cellStyle2);

				HSSFCell cell29 = row3.createCell(9);
				cell29.setCellValue(new HSSFRichTextString("Room Type"));
				cell29.setCellStyle(cellStyle2);

				HSSFCell cell30 = row3.createCell(10);
				cell30.setCellValue(new HSSFRichTextString("Bed Name"));
				cell30.setCellStyle(cellStyle2);

				HSSFCell cell31 = row3.createCell(11);
				cell31.setCellValue(new HSSFRichTextString("Location"));
				cell31.setCellStyle(cellStyle2);

				HSSFCell cell32 = row3.createCell(12);
				cell32.setCellValue(new HSSFRichTextString("City"));
				cell32.setCellStyle(cellStyle2);

				HSSFCell cell33 = row3.createCell(13);
				cell33.setCellValue(new HSSFRichTextString("District"));
				cell33.setCellStyle(cellStyle2);

				HSSFCell cell34 = row3.createCell(14);
				cell34.setCellValue(new HSSFRichTextString("State"));
				cell34.setCellStyle(cellStyle2);

				HSSFCell cell35 = row3.createCell(15);
				cell35.setCellValue(new HSSFRichTextString("Country"));
				cell35.setCellStyle(cellStyle2);

				HSSFCell cell36 = row3.createCell(16);
				cell36.setCellValue(new HSSFRichTextString("Payer"));
				cell36.setCellStyle(cellStyle2);

				HSSFCellStyle styleBed = workbook2.createCellStyle();
				HSSFFont styleBedFont = workbook2.createFont();
				styleBedFont.setFontName(HSSFFont.FONT_ARIAL);
				styleBedFont.setFontHeightInPoints((short) 12);
				styleBedFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				styleBedFont.setColor(HSSFColor.BLACK.index);
				styleBed.setFont(styleBedFont);

				int lastRow = sheet1.getLastRowNum() + 1;
				Integer sNo = 0;

				Iterator itr = list.iterator();

				if (list != null && list.size() > 0) {

					while (itr.hasNext()) {
						sNo = sNo + 1;
						Object obj[] = (Object[]) itr.next();

						if (obj != null) {
							if (obj.length > 1 && obj[0] != null) {
								patientID = obj[0].toString();
							}
							if (obj.length > 1 && obj[1] != null) {
								patientName = obj[1].toString();
							}
							if (obj.length > 2 && obj[2] != null) {
								encounterID = obj[2].toString();
							}

							if (obj.length > 3 && obj[3] != null) {
								admissionDate = obj[3].toString();
							}
							if (obj.length > 4 && obj[4] != null) {
								speciality = obj[4].toString();
							}
							if (obj.length > 5 && obj[5] != null) {
								consultantName = obj[5].toString();
							}
							if (obj.length > 6 && obj[6] != null) {
								refDoctor = obj[6].toString();

							}
							if (obj.length > 7 && obj[7] != null) {
								details = obj[7].toString();
							}
							if (obj.length > 9 && obj[9] != null) {
								roomType = obj[9].toString();
							}

							if (obj.length > 8 && obj[8] != null) {
								bedName = obj[8].toString();
							}
							if (obj.length > 10 && obj[10] != null) {
								location = obj[10].toString();
							}
							if (obj.length > 11 && obj[11] != null) {
								city = obj[11].toString();
							}
							if (obj.length > 12 && obj[12] != null) {
								district = obj[12].toString();
							}
							if (obj.length > 13 && obj[13] != null) {
								state = obj[13].toString();
							}
							if (obj.length > 14 && obj[14] != null) {
								country = obj[14].toString();
							}
							if (obj.length > 15 && obj[15] != null) {
								payer = obj[15].toString();
							}
						}

						HSSFRow row13 = sheet1.createRow(lastRow++);
						row13.setHeightInPoints(30);

						HSSFCell cell154 = row13.createCell(0);
						cell154.setCellValue(new HSSFRichTextString(sNo.toString()));

						HSSFCell cell155 = row13.createCell(1);
						cell155.setCellValue(new HSSFRichTextString(patientID.toString()));

						HSSFCell cell156 = row13.createCell(2);
						cell156.setCellValue(new HSSFRichTextString(patientName.toString()));

						HSSFCell cell157 = row13.createCell(3);
						cell157.setCellValue(new HSSFRichTextString(encounterID.toString()));

						HSSFCell cell158 = row13.createCell(4);
						cell158.setCellValue(new HSSFRichTextString(admissionDate.toString()));

						HSSFCell cell159 = row13.createCell(5);
						cell159.setCellValue(new HSSFRichTextString(speciality.toString()));

						HSSFCell cell160 = row13.createCell(6);
						cell160.setCellValue(new HSSFRichTextString(consultantName.toString()));

						HSSFCell cell161 = row13.createCell(7);
						cell161.setCellValue(new HSSFRichTextString(refDoctor.toString()));

						HSSFCell cell162 = row13.createCell(8);
						cell162.setCellValue(new HSSFRichTextString(details.toString()));

						HSSFCell cell163 = row13.createCell(9);
						cell163.setCellValue(new HSSFRichTextString(roomType.toString()));

						HSSFCell cell164 = row13.createCell(10);
						cell164.setCellValue(new HSSFRichTextString(bedName.toString()));

						HSSFCell cell165 = row13.createCell(11);
						cell165.setCellValue(new HSSFRichTextString(location.toString()));

						HSSFCell cell166 = row13.createCell(12);
						cell166.setCellValue(new HSSFRichTextString(city.toString()));

						HSSFCell cell167 = row13.createCell(13);
						cell167.setCellValue(new HSSFRichTextString(district.toString()));

						HSSFCell cell168 = row13.createCell(14);
						cell168.setCellValue(new HSSFRichTextString(state.toString()));

						HSSFCell cell169 = row13.createCell(15);
						cell169.setCellValue(new HSSFRichTextString(country.toString()));

						HSSFCell cell170 = row13.createCell(16);
						cell170.setCellValue(new HSSFRichTextString(payer.toString()));
					}
				} else {
					HSSFRow row4 = sheet1.createRow(4);
					row3.setHeightInPoints(30);
					row3.setRowStyle(cellStyle2);

					HSSFCell cell37 = row4.createCell(6);
					cell37.setCellValue(new HSSFRichTextString("No       Data       Available"));
					cell37.setCellStyle(cellStyle2);
				}

				HSSFCellStyle style22 = workbook2.createCellStyle();
				Font fon22t = workbook2.createFont();
				fon22t.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style22.setFont(font);
				style22.setWrapText(false);

				HSSFCellStyle cellStyle22 = workbook2.createCellStyle();
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBottomBorderColor(IndexedColors.BLACK.getIndex());

				HSSFFont hSSFFont22 = workbook2.createFont();
				hSSFFont22.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);

				cellStyle22.setFont(hSSFFont2);
				cellStyle22.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setTopBorderColor(IndexedColors.BLACK.getIndex());
			} catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);

			}
			return workbook2;
		}

		public HSSFWorkbook generatedischargeReportExcel(ArrayList list,HttpServletRequest request) {
			try {
				String patientID 							= "";
				String patientName 							= "";
				String encounterID 							= "";
				String admissionDate 						= "";
				String dischargeDate 						= "";
				String speciality 							= "";
				String consultantName 						= "";
				String refDoctor 							= "";
				String details	 							= "";
				String roomType 							= "";
				String bedName 								= "";
				String location 							= "";
				String city 								= "";
				String district 							= "";
				String state 								= "";
				String country 								= "";
				String payer 								= "";
				String billNo 								= "";
				String totalBillAmount 						= "";
				String discount 							= "";
				String pharmacy 							= "";
				double TotalBillAmount 						= 0.00;
				double Discount 							= 0.00;
				double Pharamcy 							= 0.00;

				String fromDate1 							= "";
				String toDate1 								= "";
				if (request.getParameter("fromDate") != null) {
					fromDate1 = request.getParameter("fromDate");
				}
				if (request.getParameter("toDate") != null) {
					toDate1 = request.getParameter("toDate");
				}
				if (fromDate1 != null && !fromDate1.equals("")) {
				}
				if (toDate1 != null && !toDate1.equals("")) {
				}

				String header = "Discharge Report ";

				HSSFSheet sheet1 = workbook2.createSheet("generatedischargeReportExcel");
				
				sheet1.setColumnWidth(1, 3000);
				sheet1.setColumnWidth(2, 5000);
				sheet1.setColumnWidth(3, 5000);
				sheet1.setColumnWidth(4, 5000);
				sheet1.setColumnWidth(5, 5000);
				sheet1.setColumnWidth(6, 5000);
				sheet1.setColumnWidth(7, 5000);
				sheet1.setColumnWidth(8, 5000);
				sheet1.setColumnWidth(9, 5000);
				sheet1.setColumnWidth(10, 5000);
				sheet1.setColumnWidth(11, 5000);
				sheet1.setColumnWidth(12, 5000);
				sheet1.setColumnWidth(13, 5000);
				sheet1.setColumnWidth(14, 5000);
				sheet1.setColumnWidth(15, 5000);
				sheet1.setColumnWidth(16, 5000);
				sheet1.setColumnWidth(17, 5000);
				sheet1.setColumnWidth(18, 5000);
				sheet1.setColumnWidth(19, 5000);
				sheet1.setColumnWidth(20, 5000);

				HSSFRow row1 = sheet1.createRow(1);
				HSSFCell cell1 = row1.createCell(4);
				cell1.setCellValue(new HSSFRichTextString(header));
				HSSFCellStyle cellStyle = workbook2.createCellStyle();
				HSSFFont hSSFFont = workbook2.createFont();
				hSSFFont.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont.setColor(HSSFColor.BLACK.index);
				cellStyle.setFont(hSSFFont);
				cell1.setCellStyle(cellStyle);
				// Style for row12
				HSSFCellStyle cellStyle2 = workbook2.createCellStyle();
				cellStyle2.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setBottomBorderColor(IndexedColors.BLACK.getIndex());//
				HSSFFont hSSFFont2 = workbook2.createFont();
				hSSFFont2.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont2.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle2.setFont(hSSFFont2);
				cellStyle2.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFCellStyle style = workbook2.createCellStyle();
				Font font = workbook2.createFont();
				font.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style.setFont(font);

				HSSFRow row2 = sheet1.createRow(2);
				row2.setHeightInPoints(40);

				row2.setRowStyle(cellStyle2);
				HSSFCell cell10 = row2.createCell(3);
				cell10.setCellValue(new HSSFRichTextString("From Date"));
				cell10.setCellStyle(cellStyle2);

				HSSFCell cell11 = row2.createCell(4);
				cell11.setCellValue(new HSSFRichTextString(fromDate1.toString()));
				cell11.setCellStyle(cellStyle2);

				HSSFCell cell12 = row2.createCell(5);
				cell12.setCellValue(new HSSFRichTextString("To Date"));
				cell12.setCellStyle(cellStyle2);

				HSSFCell cell13 = row2.createCell(6);
				cell13.setCellValue(new HSSFRichTextString(toDate1.toString()));
				cell13.setCellStyle(cellStyle2);

				HSSFRow row3 = sheet1.createRow(3);
				row3.setHeightInPoints(30);
				row3.setRowStyle(cellStyle2);

				HSSFCell cell20 = row3.createCell(0);
				cell20.setCellValue(new HSSFRichTextString("S.No"));
				cell20.setCellStyle(cellStyle2);

				HSSFCell cell21 = row3.createCell(1);
				cell21.setCellValue(new HSSFRichTextString("Patient ID"));
				cell21.setCellStyle(cellStyle2);

				HSSFCell cell22 = row3.createCell(2);
				cell22.setCellValue(new HSSFRichTextString("Patient Name"));
				cell22.setCellStyle(cellStyle2);

				HSSFCell cell23 = row3.createCell(3);
				cell23.setCellValue(new HSSFRichTextString("Encounter ID"));
				cell23.setCellStyle(cellStyle2);

				HSSFCell cell24 = row3.createCell(4);
				cell24.setCellValue(new HSSFRichTextString("Admission Date"));
				cell24.setCellStyle(cellStyle2);

				HSSFCell cell25 = row3.createCell(5);
				cell25.setCellValue(new HSSFRichTextString(" Discharge Date"));
				cell25.setCellStyle(cellStyle2);

				HSSFCell cell26 = row3.createCell(6);
				cell26.setCellValue(new HSSFRichTextString("Speciality"));
				cell26.setCellStyle(cellStyle2);

				HSSFCell cell27 = row3.createCell(7);
				cell27.setCellValue(new HSSFRichTextString("Consultant name"));
				cell27.setCellStyle(cellStyle2);

				HSSFCell cell28 = row3.createCell(8);
				cell28.setCellValue(new HSSFRichTextString("Ref Doctor"));
				cell28.setCellStyle(cellStyle2);

				HSSFCell cell29 = row3.createCell(9);
				cell29.setCellValue(new HSSFRichTextString("Details"));
				cell29.setCellStyle(cellStyle2);

				HSSFCell cell30 = row3.createCell(10);
				cell30.setCellValue(new HSSFRichTextString("Room Type"));
				cell30.setCellStyle(cellStyle2);

				HSSFCell cell31 = row3.createCell(11);
				cell31.setCellValue(new HSSFRichTextString("Bed Name"));
				cell31.setCellStyle(cellStyle2);

				HSSFCell cell32 = row3.createCell(12);
				cell32.setCellValue(new HSSFRichTextString("Location"));
				cell32.setCellStyle(cellStyle2);

				HSSFCell cell33 = row3.createCell(13);
				cell33.setCellValue(new HSSFRichTextString("City"));
				cell33.setCellStyle(cellStyle2);

				HSSFCell cell34 = row3.createCell(14);
				cell34.setCellValue(new HSSFRichTextString("District"));
				cell34.setCellStyle(cellStyle2);

				HSSFCell cell35 = row3.createCell(15);
				cell35.setCellValue(new HSSFRichTextString("State"));
				cell35.setCellStyle(cellStyle2);

				HSSFCell cell36 = row3.createCell(16);
				cell36.setCellValue(new HSSFRichTextString("Country"));
				cell36.setCellStyle(cellStyle2);

				HSSFCell cell37 = row3.createCell(17);
				cell37.setCellValue(new HSSFRichTextString("Payer"));
				cell37.setCellStyle(cellStyle2);

				HSSFCell cell38 = row3.createCell(18);
				cell38.setCellValue(new HSSFRichTextString("Bill No"));
				cell38.setCellStyle(cellStyle2);

				HSSFCell cell39 = row3.createCell(19);
				cell39.setCellValue(new HSSFRichTextString("Total Bill Amount(Rs.)"));
				cell39.setCellStyle(cellStyle2);

				HSSFCell cell40 = row3.createCell(20);
				cell40.setCellValue(new HSSFRichTextString("Discount"));
				cell40.setCellStyle(cellStyle2);

				HSSFCell cell41 = row3.createCell(21);
				cell41.setCellValue(new HSSFRichTextString("Pharamcy"));
				cell41.setCellStyle(cellStyle2);

				HSSFCellStyle styleBed = workbook2.createCellStyle();
				HSSFFont styleBedFont = workbook2.createFont();
				styleBedFont.setFontName(HSSFFont.FONT_ARIAL);
				styleBedFont.setFontHeightInPoints((short) 12);
				styleBedFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				styleBedFont.setColor(HSSFColor.BLACK.index);
				styleBed.setFont(styleBedFont);

				int lastRow = sheet1.getLastRowNum() + 1;
				Integer sNo = 0;

				Iterator itr = list.iterator();

				if (list != null && list.size() > 0) {

					while (itr.hasNext()) {
						sNo = sNo + 1;
						Object obj[] = (Object[]) itr.next();

						if (obj != null) {
							if (obj.length > 1 && obj[0] != null) {
								patientID = obj[0].toString();
							}
							if (obj.length > 1 && obj[1] != null) {
								patientName = obj[1].toString();
							}
							if (obj.length > 2 && obj[2] != null) {
								encounterID = obj[2].toString();
							}
							if (obj.length > 3 && obj[3] != null) {
								admissionDate = obj[3].toString();
							}
							if (obj.length > 4 && obj[4] != null) {
								dischargeDate = obj[4].toString();
							}
							if (obj.length > 5 && obj[5] != null) {
								speciality = obj[5].toString();
							}
							if (obj.length > 6 && obj[6] != null) {
								consultantName = obj[6].toString();
							}
							if (obj.length > 7 && obj[7] != null) {
								refDoctor = obj[7].toString();

							}
							if (obj.length > 8 && obj[8] != null) {
								details = obj[8].toString();
							}
							if (obj.length > 9 && obj[9] != null) {
								roomType = obj[9].toString();
							}

							if (obj.length > 10 && obj[10] != null) {
								bedName = obj[10].toString();
							}
							if (obj.length > 11 && obj[11] != null) {
								location = obj[11].toString();
							}
							if (obj.length > 12 && obj[12] != null) {
								city = obj[12].toString();
							}
							if (obj.length > 13 && obj[13] != null) {
								district = obj[13].toString();
							}
							if (obj.length > 14 && obj[14] != null) {
								state = obj[14].toString();
							}
							if (obj.length > 15 && obj[15] != null) {
								country = obj[15].toString();
							}
							if (obj.length > 16 && obj[16] != null) {
								payer = obj[16].toString();
							}
							if (obj.length > 17 && obj[17] != null) {
								billNo = obj[17].toString();
							}
							if (obj.length > 18 && obj[18] != null) {
								totalBillAmount = obj[18].toString();
							}
							if (obj.length > 19 && obj[19] != null) {
								discount = obj[19].toString();
							}
							if (obj.length > 20 && obj[20] != null) {
								pharmacy = obj[20].toString();
							}
						}
						if (totalBillAmount != null && !totalBillAmount.equals("")) {
							TotalBillAmount = Double.parseDouble(totalBillAmount)+ TotalBillAmount;

						}

						if (discount != null && !discount.equals("")) {
							Discount = Double.parseDouble(discount) + Discount;

						}

						if (pharmacy != null && !pharmacy.equals("")) {
							Pharamcy = Double.parseDouble(pharmacy) + Pharamcy;

						}

						HSSFRow row13 = sheet1.createRow(lastRow++);
						row13.setHeightInPoints(30);
						

						HSSFCell cell154 = row13.createCell(0);
						cell154.setCellValue(new HSSFRichTextString(sNo.toString()));
						

						HSSFCell cell155 = row13.createCell(1);
						cell155.setCellValue(new HSSFRichTextString(patientID.toString()));
						

						HSSFCell cell156 = row13.createCell(2);
						cell156.setCellValue(new HSSFRichTextString(patientName.toString()));

						HSSFCell cell157 = row13.createCell(3);
						cell157.setCellValue(new HSSFRichTextString(encounterID.toString()));

						HSSFCell cell158 = row13.createCell(4);
						cell158.setCellValue(new HSSFRichTextString(admissionDate.toString()));

						HSSFCell cell159 = row13.createCell(5);
						cell159.setCellValue(new HSSFRichTextString(dischargeDate.toString()));

						HSSFCell cell160 = row13.createCell(6);
						cell160.setCellValue(new HSSFRichTextString(speciality.toString()));

						HSSFCell cell161 = row13.createCell(7);
						cell161.setCellValue(new HSSFRichTextString(consultantName.toString()));

						HSSFCell cell162 = row13.createCell(8);
						cell162.setCellValue(new HSSFRichTextString(refDoctor.toString()));

						HSSFCell cell163 = row13.createCell(9);
						cell163.setCellValue(new HSSFRichTextString(details.toString()));

						HSSFCell cell164 = row13.createCell(10);
						cell164.setCellValue(new HSSFRichTextString(roomType.toString()));

						HSSFCell cell165 = row13.createCell(11);
						cell165.setCellValue(new HSSFRichTextString(bedName.toString()));

						HSSFCell cell166 = row13.createCell(12);
						cell166.setCellValue(new HSSFRichTextString(location.toString()));

						HSSFCell cell167 = row13.createCell(13);
						cell167.setCellValue(new HSSFRichTextString(city.toString()));

						HSSFCell cell168 = row13.createCell(14);
						cell168.setCellValue(new HSSFRichTextString(district.toString()));

						HSSFCell cell169 = row13.createCell(15);
						cell169.setCellValue(new HSSFRichTextString(state.toString()));

						HSSFCell cell170 = row13.createCell(16);
						cell170.setCellValue(new HSSFRichTextString(country.toString()));

						HSSFCell cell171 = row13.createCell(17);
						cell171.setCellValue(new HSSFRichTextString(payer.toString()));

						HSSFCell cell172 = row13.createCell(18);
						cell172.setCellValue(new HSSFRichTextString(billNo.toString()));

						HSSFCell cell173 = row13.createCell(19);
						cell173.setCellValue(new HSSFRichTextString(totalBillAmount.toString()));

						HSSFCell cell174 = row13.createCell(20);
						cell174.setCellValue(new HSSFRichTextString(discount.toString()));

						HSSFCell cell175 = row13.createCell(21);
						cell175.setCellValue(new HSSFRichTextString(pharmacy.toString()));
					}
				} else {
					HSSFRow row4 = sheet1.createRow(4);
					row3.setHeightInPoints(30);
					row3.setRowStyle(cellStyle2);

					HSSFCell cell42 = row4.createCell(6);
					cell42.setCellValue(new HSSFRichTextString("No       Data       Available"));
					cell42.setCellStyle(cellStyle2);
				}

				HSSFCellStyle style22 = workbook2.createCellStyle();
				Font fon22t = workbook2.createFont();
				fon22t.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style22.setFont(font);
				style22.setWrapText(false);

				HSSFCellStyle cellStyle22 = workbook2.createCellStyle();
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBottomBorderColor(IndexedColors.BLACK.getIndex());

				HSSFFont hSSFFont22 = workbook2.createFont();
				hSSFFont22.setFontName(HSSFFont.FONT_ARIAL);
				
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);

				cellStyle22.setFont(hSSFFont2);
				cellStyle22.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				
				
				cellStyle22.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFRow row5 = sheet1.createRow(lastRow + 1);
				row5.setRowStyle(cellStyle2);
				
				HSSFCell cell164 = row5.createCell(18);
				cell164.setCellValue(new HSSFRichTextString("Total"));
				cell164.setCellStyle(cellStyle2);

				HSSFCell cell165 = row5.createCell(19);
				cell165.setCellValue(new HSSFRichTextString(String.valueOf(TotalBillAmount)));
				cell165.setCellStyle(cellStyle2);

				HSSFCell cell166 = row5.createCell(20);
				cell166.setCellValue(new HSSFRichTextString(String.valueOf(Discount)));
				cell166.setCellStyle(cellStyle2);

				HSSFCell cell167 = row5.createCell(21);
				cell167.setCellValue(new HSSFRichTextString(String.valueOf(Pharamcy)));
				cell167.setCellStyle(cellStyle2);

			} catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);

			}
			return workbook2;
		}

		public HSSFWorkbook generateopConsultationReportExcel(ArrayList list,HttpServletRequest request) {
			try {

				

				String patientID 							= "";
				String patientName 							= "";
				String encounterID 							= "";
				String date 								= "";
				String speciality 							= "";
				String consultantName 						= "";
				String refDoctor 							= "";
				String deatils 								= "";
				String location 							= "";
				String city 								= "";
				String district 							= "";
				String state 								= "";
				String country 								= "";
				String payer 								= "";
				String firstVisit 							= "";
				String paidFollowUp 						= "";
				String freeFollowUp 						= "";
				String consultationFee 						= "";
				String discount 							= "";

				double ConsultationFee 						= 0.00;
				double Discount 							= 0.00;

				String fromDate1 							= "";
				String toDate1 								= "";
				if (request.getParameter("fromDate") != null) {
					fromDate1 = request.getParameter("fromDate");
				}
				if (request.getParameter("toDate") != null) {
					toDate1 = request.getParameter("toDate");
				}
				
				String header = "Op Consultation Report ";

				HSSFSheet sheet1 = workbook2.createSheet("generateopConsultationReportExcel");
				
				sheet1.setColumnWidth(1, 3000);
				sheet1.setColumnWidth(2, 5000);
				sheet1.setColumnWidth(3, 5000);
				sheet1.setColumnWidth(4, 5000);
				sheet1.setColumnWidth(5, 5000);
				sheet1.setColumnWidth(6, 5000);
				sheet1.setColumnWidth(7, 5000);
				sheet1.setColumnWidth(8, 5000);
				sheet1.setColumnWidth(9, 5000);
				sheet1.setColumnWidth(10, 5000);
				sheet1.setColumnWidth(11, 5000);
				sheet1.setColumnWidth(12, 5000);
				sheet1.setColumnWidth(13, 5000);
				sheet1.setColumnWidth(14, 5000);
				sheet1.setColumnWidth(15, 5000);
				sheet1.setColumnWidth(16, 5000);
				sheet1.setColumnWidth(17, 5000);
				sheet1.setColumnWidth(18, 5000);
				sheet1.setColumnWidth(19, 5000);
				sheet1.setColumnWidth(20, 5000);

				HSSFRow row1 = sheet1.createRow(1);
				HSSFCell cell1 = row1.createCell(4);
				cell1.setCellValue(new HSSFRichTextString(header));
				HSSFCellStyle cellStyle = workbook2.createCellStyle();
				HSSFFont hSSFFont = workbook2.createFont();
				hSSFFont.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont.setColor(HSSFColor.BLACK.index);
				cellStyle.setFont(hSSFFont);
				cell1.setCellStyle(cellStyle);
				// Style for row12
				HSSFCellStyle cellStyle2 = workbook2.createCellStyle();
				cellStyle2.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setBottomBorderColor(IndexedColors.BLACK.getIndex());//
				HSSFFont hSSFFont2 = workbook2.createFont();
				hSSFFont2.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont2.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle2.setFont(hSSFFont2);
				cellStyle2.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFCellStyle style = workbook2.createCellStyle();
				Font font = workbook2.createFont();
				font.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style.setFont(font);

				HSSFRow row2 = sheet1.createRow(2);
				row2.setHeightInPoints(40);

				row2.setRowStyle(cellStyle2);
				HSSFCell cell10 = row2.createCell(3);
				cell10.setCellValue(new HSSFRichTextString("From Date"));
				cell10.setCellStyle(cellStyle2);

				HSSFCell cell11 = row2.createCell(4);
				cell11.setCellValue(new HSSFRichTextString(fromDate1.toString()));
				cell11.setCellStyle(cellStyle2);

				HSSFCell cell12 = row2.createCell(5);
				cell12.setCellValue(new HSSFRichTextString("To Date"));
				cell12.setCellStyle(cellStyle2);

				HSSFCell cell13 = row2.createCell(6);
				cell13.setCellValue(new HSSFRichTextString(toDate1.toString()));
				cell13.setCellStyle(cellStyle2);

				HSSFRow row3 = sheet1.createRow(3);
				row3.setHeightInPoints(30);
				row3.setRowStyle(cellStyle2);

				HSSFCell cell20 = row3.createCell(0);
				cell20.setCellValue(new HSSFRichTextString("S.No"));
				cell20.setCellStyle(cellStyle2);

				HSSFCell cell21 = row3.createCell(1);
				cell21.setCellValue(new HSSFRichTextString("Patient ID"));
				cell21.setCellStyle(cellStyle2);

				HSSFCell cell22 = row3.createCell(2);
				cell22.setCellValue(new HSSFRichTextString("Patient Name"));
				cell22.setCellStyle(cellStyle2);

				HSSFCell cell23 = row3.createCell(3);
				cell23.setCellValue(new HSSFRichTextString("Encounter ID"));
				cell23.setCellStyle(cellStyle2);

				HSSFCell cell24 = row3.createCell(4);
				cell24.setCellValue(new HSSFRichTextString(" Date"));
				cell24.setCellStyle(cellStyle2);

				HSSFCell cell25 = row3.createCell(5);
				cell25.setCellValue(new HSSFRichTextString("Speciality"));
				cell25.setCellStyle(cellStyle2);

				HSSFCell cell26 = row3.createCell(6);
				cell26.setCellValue(new HSSFRichTextString("Consultant name"));
				cell26.setCellStyle(cellStyle2);

				HSSFCell cell27 = row3.createCell(7);
				cell27.setCellValue(new HSSFRichTextString("Ref Doctor"));
				cell27.setCellStyle(cellStyle2);

				HSSFCell cell28 = row3.createCell(8);
				cell28.setCellValue(new HSSFRichTextString("Deatils"));
				cell28.setCellStyle(cellStyle2);

				HSSFCell cell29 = row3.createCell(9);
				cell29.setCellValue(new HSSFRichTextString("Location"));
				cell29.setCellStyle(cellStyle2);

				HSSFCell cell30 = row3.createCell(10);
				cell30.setCellValue(new HSSFRichTextString("City"));
				cell30.setCellStyle(cellStyle2);

				HSSFCell cell31 = row3.createCell(11);
				cell31.setCellValue(new HSSFRichTextString("District"));
				cell31.setCellStyle(cellStyle2);

				HSSFCell cell32 = row3.createCell(12);
				cell32.setCellValue(new HSSFRichTextString("State"));
				cell32.setCellStyle(cellStyle2);

				HSSFCell cell33 = row3.createCell(13);
				cell33.setCellValue(new HSSFRichTextString("Country"));
				cell33.setCellStyle(cellStyle2);

				HSSFCell cell34 = row3.createCell(14);
				cell34.setCellValue(new HSSFRichTextString("Payer"));
				cell34.setCellStyle(cellStyle2);

				HSSFCell cell35 = row3.createCell(15);
				cell35.setCellValue(new HSSFRichTextString("First Visit"));
				cell35.setCellStyle(cellStyle2);

				HSSFCell cell36 = row3.createCell(16);
				cell36.setCellValue(new HSSFRichTextString("Paid Follow Up"));
				cell36.setCellStyle(cellStyle2);

				HSSFCell cell37 = row3.createCell(17);
				cell37.setCellValue(new HSSFRichTextString("Free Follow Up"));
				cell37.setCellStyle(cellStyle2);

				HSSFCell cell38 = row3.createCell(18);
				cell38.setCellValue(new HSSFRichTextString("ConsultationFee"));
				cell38.setCellStyle(cellStyle2);

				HSSFCell cell39 = row3.createCell(19);
				cell39.setCellValue(new HSSFRichTextString("Discount"));
				cell39.setCellStyle(cellStyle2);

				HSSFCellStyle styleBed = workbook2.createCellStyle();
				HSSFFont styleBedFont = workbook2.createFont();
				styleBedFont.setFontName(HSSFFont.FONT_ARIAL);
				styleBedFont.setFontHeightInPoints((short) 12);
				styleBedFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				styleBedFont.setColor(HSSFColor.BLACK.index);
				styleBed.setFont(styleBedFont);

				int lastRow = sheet1.getLastRowNum() + 1;
				Integer sNo = 0;

				Iterator itr = list.iterator();

				if (list != null && list.size() > 0) {

					while (itr.hasNext()) {
						sNo = sNo + 1;
						Object obj[] = (Object[]) itr.next();

						if (obj != null) {
							if (obj.length > 1 && obj[0] != null) {
								patientID = obj[0].toString();
							}
							if (obj.length > 1 && obj[1] != null) {
								patientName = obj[1].toString();
							}
							if (obj.length > 2 && obj[2] != null) {
								encounterID = obj[2].toString();
							}
							if (obj.length > 3 && obj[3] != null) {
								date = obj[3].toString();
							}
							if (obj.length > 4 && obj[4] != null) {
								speciality = obj[4].toString();
							}

							if (obj.length > 5 && obj[5] != null) {
								consultantName = obj[5].toString();
							}
							if (obj.length > 6 && obj[6] != null) {
								refDoctor = obj[6].toString();
							}
							if (obj.length > 7 && obj[7] != null) {
								deatils = obj[7].toString();
							}

							if (obj.length > 8 && obj[8] != null) {
								location = obj[8].toString();
							}
							if (obj.length > 9 && obj[9] != null) {
								city = obj[9].toString();
							}
							if (obj.length > 10 && obj[10] != null) {
								district = obj[10].toString();
							}else{
								district="";
							}
							if (obj.length > 11 && obj[11] != null) {
								state = obj[11].toString();
							}
							if (obj.length > 12 && obj[12] != null) {
								country = obj[12].toString();
							}
							if (obj.length > 13 && obj[13] != null) {
								payer = obj[13].toString();
							}
							if (obj.length > 14 && obj[14] != null) {
								firstVisit = obj[14].toString();
							}
							if (obj.length > 15 && obj[15] != null) {
								paidFollowUp = obj[15].toString();
							}
							if (obj.length > 16 && obj[16] != null) {
								freeFollowUp = obj[16].toString();
							}
							if (obj.length > 17 && obj[17] != null) {
								consultationFee = obj[17].toString();
							}
							if (obj.length > 18 && obj[18] != null) {
								discount = obj[18].toString();
							}
						}
						if (consultationFee != null && !consultationFee.equals("")) {
							ConsultationFee = Double.parseDouble(consultationFee)+ ConsultationFee;
						}
						if (discount != null && !discount.equals("")) {
							Discount = Double.parseDouble(discount) + Discount;
						}

						HSSFRow row13 = sheet1.createRow(lastRow++);
						row13.setHeightInPoints(30);
						

						HSSFCell cell154 = row13.createCell(0);
						cell154.setCellValue(new HSSFRichTextString(sNo.toString()));
						

						HSSFCell cell155 = row13.createCell(1);
						cell155.setCellValue(new HSSFRichTextString(patientID.toString()));
						

						HSSFCell cell156 = row13.createCell(2);
						cell156.setCellValue(new HSSFRichTextString(patientName.toString()));

						HSSFCell cell157 = row13.createCell(3);
						cell157.setCellValue(new HSSFRichTextString(encounterID.toString()));

						HSSFCell cell158 = row13.createCell(4);
						cell158.setCellValue(new HSSFRichTextString(date.toString()));

						HSSFCell cell159 = row13.createCell(5);
						cell159.setCellValue(new HSSFRichTextString(speciality.toString()));

						HSSFCell cell161 = row13.createCell(6);
						cell161.setCellValue(new HSSFRichTextString(consultantName.toString()));

						HSSFCell cell162 = row13.createCell(7);
						cell162.setCellValue(new HSSFRichTextString(refDoctor.toString()));

						HSSFCell cell163 = row13.createCell(8);
						cell163.setCellValue(new HSSFRichTextString(deatils.toString()));

						HSSFCell cell164 = row13.createCell(9);
						cell164.setCellValue(new HSSFRichTextString(location.toString()));

						HSSFCell cell165 = row13.createCell(10);
						cell165.setCellValue(new HSSFRichTextString(city.toString()));

						HSSFCell cell166 = row13.createCell(11);
						cell166.setCellValue(new HSSFRichTextString(district.toString()));

						HSSFCell cell167 = row13.createCell(12);
						cell167.setCellValue(new HSSFRichTextString(state.toString()));

						HSSFCell cell168 = row13.createCell(13);
						cell168.setCellValue(new HSSFRichTextString(country.toString()));

						HSSFCell cell169 = row13.createCell(14);
						cell169.setCellValue(new HSSFRichTextString(payer.toString()));

						HSSFCell cell170 = row13.createCell(15);
						cell170.setCellValue(new HSSFRichTextString(firstVisit.toString()));

						HSSFCell cell171 = row13.createCell(16);
						cell171.setCellValue(new HSSFRichTextString(paidFollowUp.toString()));

						HSSFCell cell172 = row13.createCell(17);
						cell172.setCellValue(new HSSFRichTextString(freeFollowUp.toString()));

						HSSFCell cell173 = row13.createCell(18);
						cell173.setCellValue(new HSSFRichTextString(consultationFee.toString()));

						HSSFCell cell174 = row13.createCell(19);
						cell174.setCellValue(new HSSFRichTextString(discount.toString()));
					}
				} else {
					HSSFRow row4 = sheet1.createRow(4);
					row3.setHeightInPoints(30);
					row3.setRowStyle(cellStyle2);

					HSSFCell cell40 = row4.createCell(6);
					cell40.setCellValue(new HSSFRichTextString("No       Data       Available"));
					cell40.setCellStyle(cellStyle2);
				}

				HSSFCellStyle style22 = workbook2.createCellStyle();
				Font fon22t = workbook2.createFont();
				fon22t.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style22.setFont(font);
				style22.setWrapText(false);

				HSSFCellStyle cellStyle22 = workbook2.createCellStyle();
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBottomBorderColor(IndexedColors.BLACK.getIndex());

				HSSFFont hSSFFont22 = workbook2.createFont();
				hSSFFont22.setFontName(HSSFFont.FONT_ARIAL);
				
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);

				cellStyle22.setFont(hSSFFont2);
				cellStyle22.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				
				
				cellStyle22.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFRow row35 = sheet1.createRow(lastRow + 1);
				row35.setRowStyle(cellStyle2);
				
				HSSFCell cell164 = row35.createCell(17);
				cell164.setCellValue(new HSSFRichTextString("Total"));
				cell164.setCellStyle(cellStyle2);

				HSSFCell cell165 = row35.createCell(18);
				cell165.setCellValue(new HSSFRichTextString(String.valueOf(ConsultationFee)));
				cell165.setCellStyle(cellStyle2);

				HSSFCell cell166 = row35.createCell(19);
				cell166.setCellValue(new HSSFRichTextString(String.valueOf(Discount)));
				cell166.setCellStyle(cellStyle2);

			} catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);

			}
			return workbook2;
		}

		public Workbook generateopDiagnosticReportExcel(ArrayList list,HttpServletRequest request) {
			try {
				

				String patientID 							= "";
				String patientName 							= "";
				String encounterID 							= "";
				String date 								= "";
				String speciality 							= "";
				String consultantName 						= "";
				String refDoctor 							= "";
				String details 								= "";
				String location 							= "";
				String city 								= "";
				String district 							= "";
				String state 								= "";
				String country 								= "";
				String payer 								= "";
				String billAmount 							= "";

				double BillAmount 							= 0.00;

				String fromDate1 							= "";
				String toDate1 								= "";
				if (request.getParameter("fromDate") != null) {
					fromDate1 = request.getParameter("fromDate");
				}
				if (request.getParameter("toDate") != null) {
					toDate1 = request.getParameter("toDate");
				}
				
				String header = "Op Diagnostic Report ";

				HSSFSheet sheet1 = workbook2.createSheet("generateopDiagnosticReport");
				
				sheet1.setColumnWidth(1, 3000);
				sheet1.setColumnWidth(2, 5000);
				sheet1.setColumnWidth(3, 5000);
				sheet1.setColumnWidth(4, 5000);
				sheet1.setColumnWidth(5, 5000);
				sheet1.setColumnWidth(6, 5000);
				sheet1.setColumnWidth(7, 5000);
				sheet1.setColumnWidth(8, 5000);
				sheet1.setColumnWidth(9, 5000);
				sheet1.setColumnWidth(10, 5000);
				sheet1.setColumnWidth(11, 5000);
				sheet1.setColumnWidth(12, 5000);
				sheet1.setColumnWidth(13, 5000);
				sheet1.setColumnWidth(14, 5000);
				sheet1.setColumnWidth(15, 5000);
				sheet1.setColumnWidth(16, 5000);

				HSSFRow row1 = sheet1.createRow(1);
				HSSFCell cell1 = row1.createCell(4);
				cell1.setCellValue(new HSSFRichTextString(header));
				HSSFCellStyle cellStyle = workbook2.createCellStyle();
				HSSFFont hSSFFont = workbook2.createFont();
				hSSFFont.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont.setColor(HSSFColor.BLACK.index);
				cellStyle.setFont(hSSFFont);
				cell1.setCellStyle(cellStyle);
				// Style for row12
				HSSFCellStyle cellStyle2 = workbook2.createCellStyle();
				cellStyle2.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setBottomBorderColor(IndexedColors.BLACK.getIndex());//
				HSSFFont hSSFFont2 = workbook2.createFont();
				hSSFFont2.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont2.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle2.setFont(hSSFFont2);
				cellStyle2.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFCellStyle style = workbook2.createCellStyle();
				Font font = workbook2.createFont();
				font.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style.setFont(font);

				HSSFRow row2 = sheet1.createRow(2);
				row2.setHeightInPoints(40);

				row2.setRowStyle(cellStyle2);
				HSSFCell cell10 = row2.createCell(3);
				cell10.setCellValue(new HSSFRichTextString("From Date"));
				cell10.setCellStyle(cellStyle2);

				HSSFCell cell11 = row2.createCell(4);
				cell11.setCellValue(new HSSFRichTextString(fromDate1.toString()));
				cell11.setCellStyle(cellStyle2);

				HSSFCell cell12 = row2.createCell(5);
				cell12.setCellValue(new HSSFRichTextString("To Date"));
				cell12.setCellStyle(cellStyle2);

				HSSFCell cell13 = row2.createCell(6);
				cell13.setCellValue(new HSSFRichTextString(toDate1.toString()));
				cell13.setCellStyle(cellStyle2);

				HSSFRow row3 = sheet1.createRow(3);
				row3.setHeightInPoints(30);
				row3.setRowStyle(cellStyle2);

				HSSFCell cell20 = row3.createCell(0);
				cell20.setCellValue(new HSSFRichTextString("S.No"));
				cell20.setCellStyle(cellStyle2);

				HSSFCell cell21 = row3.createCell(1);
				cell21.setCellValue(new HSSFRichTextString("Patient ID"));
				cell21.setCellStyle(cellStyle2);

				HSSFCell cell22 = row3.createCell(2);
				cell22.setCellValue(new HSSFRichTextString("Patient Name"));
				cell22.setCellStyle(cellStyle2);

				HSSFCell cell23 = row3.createCell(3);
				cell23.setCellValue(new HSSFRichTextString("Encounter ID"));
				cell23.setCellStyle(cellStyle2);

				HSSFCell cell24 = row3.createCell(4);
				cell24.setCellValue(new HSSFRichTextString(" Date"));
				cell24.setCellStyle(cellStyle2);

				HSSFCell cell25 = row3.createCell(5);
				cell25.setCellValue(new HSSFRichTextString("Speciality"));
				cell25.setCellStyle(cellStyle2);

				HSSFCell cell26 = row3.createCell(6);
				cell26.setCellValue(new HSSFRichTextString("Consultant name"));
				cell26.setCellStyle(cellStyle2);

				HSSFCell cell27 = row3.createCell(7);
				cell27.setCellValue(new HSSFRichTextString("Ref Doctor"));
				cell27.setCellStyle(cellStyle2);

				HSSFCell cell28 = row3.createCell(8);
				cell28.setCellValue(new HSSFRichTextString("Details"));
				cell28.setCellStyle(cellStyle2);

				HSSFCell cell29 = row3.createCell(9);
				cell29.setCellValue(new HSSFRichTextString("Location"));
				cell29.setCellStyle(cellStyle2);

				HSSFCell cell30 = row3.createCell(10);
				cell30.setCellValue(new HSSFRichTextString("City"));
				cell30.setCellStyle(cellStyle2);

				HSSFCell cell31 = row3.createCell(11);
				cell31.setCellValue(new HSSFRichTextString("District"));
				cell31.setCellStyle(cellStyle2);

				HSSFCell cell32 = row3.createCell(12);
				cell32.setCellValue(new HSSFRichTextString("State"));
				cell32.setCellStyle(cellStyle2);

				HSSFCell cell33 = row3.createCell(13);
				cell33.setCellValue(new HSSFRichTextString("Country"));
				cell33.setCellStyle(cellStyle2);

				HSSFCell cell34 = row3.createCell(14);
				cell34.setCellValue(new HSSFRichTextString("Payer"));
				cell34.setCellStyle(cellStyle2);

				HSSFCell cell35 = row3.createCell(15);
				cell35.setCellValue(new HSSFRichTextString("Bill Amount"));
				cell35.setCellStyle(cellStyle2);

				HSSFCellStyle styleBed = workbook2.createCellStyle();
				HSSFFont styleBedFont = workbook2.createFont();
				styleBedFont.setFontName(HSSFFont.FONT_ARIAL);
				styleBedFont.setFontHeightInPoints((short) 12);
				styleBedFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				styleBedFont.setColor(HSSFColor.BLACK.index);
				styleBed.setFont(styleBedFont);

				int lastRow = sheet1.getLastRowNum() + 1;
				Integer sNo = 0;

				Iterator itr = list.iterator();

				if (list != null && list.size() > 0) {

					while (itr.hasNext()) {
						sNo = sNo + 1;
						Object obj[] = (Object[]) itr.next();

						if (obj != null) {
							if (obj.length > 1 && obj[0] != null) {
								patientID = obj[0].toString();
							}
							if (obj.length > 1 && obj[1] != null) {
								patientName = obj[1].toString();
							}
							if (obj.length > 2 && obj[2] != null) {
								encounterID = obj[2].toString();
							}
							if (obj.length > 3 && obj[3] != null) {
								date = obj[3].toString();
							}
							if (obj.length > 4 && obj[4] != null) {
								speciality = obj[4].toString();
							}

							if (obj.length > 5 && obj[5] != null) {
								consultantName = obj[5].toString();
							}
							if (obj.length > 6 && obj[6] != null) {
								refDoctor = obj[6].toString();
							}
							if (obj.length > 7 && obj[7] != null) {
								details = obj[7].toString();
							}

							if (obj.length > 8 && obj[8] != null) {
								location = obj[8].toString();
							}
							if (obj.length > 9 && obj[9] != null) {
								city = obj[9].toString();
							}
							if (obj.length > 10 && obj[10] != null) {
								district = obj[10].toString();
							}else{
								district="";
							}
							if (obj.length > 11 && obj[11] != null) {
								state = obj[11].toString();
							}
							if (obj.length > 12 && obj[12] != null) {
								country = obj[12].toString();
							}
							if (obj.length > 13 && obj[13] != null) {
								payer = obj[13].toString();
							}
							if (obj.length > 14 && obj[14] != null) {
								billAmount = obj[14].toString();
							}

						}
						if (billAmount != null && !billAmount.equals("")) {
							BillAmount = Double.parseDouble(billAmount)
									+ BillAmount;

						}

						HSSFRow row13 = sheet1.createRow(lastRow++);
						row13.setHeightInPoints(30);
						

						HSSFCell cell154 = row13.createCell(0);
						cell154.setCellValue(new HSSFRichTextString(sNo.toString()));
						

						HSSFCell cell155 = row13.createCell(1);
						cell155.setCellValue(new HSSFRichTextString(patientID.toString()));
						

						HSSFCell cell156 = row13.createCell(2);
						cell156.setCellValue(new HSSFRichTextString(patientName.toString()));

						HSSFCell cell157 = row13.createCell(3);
						cell157.setCellValue(new HSSFRichTextString(encounterID.toString()));

						HSSFCell cell158 = row13.createCell(4);
						cell158.setCellValue(new HSSFRichTextString(date.toString()));

						HSSFCell cell159 = row13.createCell(5);
						cell159.setCellValue(new HSSFRichTextString(speciality.toString()));

						HSSFCell cell161 = row13.createCell(6);
						cell161.setCellValue(new HSSFRichTextString(consultantName.toString()));

						HSSFCell cell162 = row13.createCell(7);
						cell162.setCellValue(new HSSFRichTextString(refDoctor.toString()));

						HSSFCell cell163 = row13.createCell(8);
						cell163.setCellValue(new HSSFRichTextString(details.toString()));

						HSSFCell cell164 = row13.createCell(9);
						cell164.setCellValue(new HSSFRichTextString(location.toString()));

						HSSFCell cell165 = row13.createCell(10);
						cell165.setCellValue(new HSSFRichTextString(city.toString()));

						HSSFCell cell166 = row13.createCell(11);
						cell166.setCellValue(new HSSFRichTextString(district.toString()));

						HSSFCell cell167 = row13.createCell(12);
						cell167.setCellValue(new HSSFRichTextString(state.toString()));

						HSSFCell cell168 = row13.createCell(13);
						cell168.setCellValue(new HSSFRichTextString(country.toString()));

						HSSFCell cell169 = row13.createCell(14);
						cell169.setCellValue(new HSSFRichTextString(payer.toString()));

						HSSFCell cell170 = row13.createCell(15);
						cell170.setCellValue(new HSSFRichTextString(billAmount.toString()));

					}
				} else {
					HSSFRow row4 = sheet1.createRow(4);
					row3.setHeightInPoints(30);
					row3.setRowStyle(cellStyle2);

					HSSFCell cell36 = row4.createCell(6);
					cell36.setCellValue(new HSSFRichTextString("No       Data       Available"));
					cell36.setCellStyle(cellStyle2);
				}

				HSSFCellStyle style22 = workbook2.createCellStyle();
				Font fon22t = workbook2.createFont();
				fon22t.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style22.setFont(font);
				style22.setWrapText(false);

				HSSFCellStyle cellStyle22 = workbook2.createCellStyle();
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBottomBorderColor(IndexedColors.BLACK.getIndex());

				HSSFFont hSSFFont22 = workbook2.createFont();
				hSSFFont22.setFontName(HSSFFont.FONT_ARIAL);
				
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);

				cellStyle22.setFont(hSSFFont2);
				cellStyle22.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				
				
				cellStyle22.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFRow row35 = sheet1.createRow(lastRow + 1);
				row35.setRowStyle(cellStyle2);
				HSSFCell cell164 = row35.createCell(14);
				cell164.setCellValue(new HSSFRichTextString("Total"));
				cell164.setCellStyle(cellStyle2);
				
				HSSFCell cell165 = row35.createCell(15);
				cell165.setCellValue(new HSSFRichTextString(String	.valueOf(BillAmount)));
				cell165.setCellStyle(cellStyle2);

			} catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);

			}
			return workbook2;
		}

		public HSSFWorkbook generateretailSalesReportExcel(ArrayList list,HttpServletRequest request) {
			try {
				

				String patientID 							= "";
				String patientName 							= "";
				String mobile 								= "";
				String practitioner 						= "";
				String billNumber 							= "";
				String totalAmount 							= "";
				String paymentMode 							= "";
				String generatedBy 							= "";
				String dateTime 							= "";
				String patientName1 						= "";

				double TotalAmount 							= 0.00;
				DecimalFormat df 							= new DecimalFormat("#0.00");
				String fromDate1 							= "";
				String toDate1 								= "";
				if (request.getParameter("fromDate") != null) {
					fromDate1 = request.getParameter("fromDate");
				}
				if (request.getParameter("toDate") != null) {
					toDate1 = request.getParameter("toDate");
				}
				
				String header = "Retail Sales Report ";

				HSSFSheet sheet1 = workbook2.createSheet("generateretailSalesReportExcel");
				
				sheet1.setColumnWidth(1, 3000);
				sheet1.setColumnWidth(2, 5000);
				sheet1.setColumnWidth(3, 5000);
				sheet1.setColumnWidth(4, 5000);
				sheet1.setColumnWidth(5, 5000);
				sheet1.setColumnWidth(6, 5000);
				sheet1.setColumnWidth(7, 5000);
				sheet1.setColumnWidth(8, 5000);
				sheet1.setColumnWidth(9, 5000);

				HSSFRow row1 = sheet1.createRow(1);
				HSSFCell cell1 = row1.createCell(4);
				cell1.setCellValue(new HSSFRichTextString(header));
				HSSFCellStyle cellStyle = workbook2.createCellStyle();
				HSSFFont hSSFFont = workbook2.createFont();
				hSSFFont.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont.setColor(HSSFColor.BLACK.index);
				cellStyle.setFont(hSSFFont);
				cell1.setCellStyle(cellStyle);
				// Style for row12
				HSSFCellStyle cellStyle2 = workbook2.createCellStyle();
				cellStyle2.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setBottomBorderColor(IndexedColors.BLACK.getIndex());//
				HSSFFont hSSFFont2 = workbook2.createFont();
				hSSFFont2.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont2.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle2.setFont(hSSFFont2);
				cellStyle2.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFCellStyle style = workbook2.createCellStyle();
				Font font = workbook2.createFont();
				font.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style.setFont(font);

				HSSFRow row2 = sheet1.createRow(2);
				row2.setHeightInPoints(40);

				row2.setRowStyle(cellStyle2);
				HSSFCell cell10 = row2.createCell(3);
				cell10.setCellValue(new HSSFRichTextString("From Date"));
				cell10.setCellStyle(cellStyle2);

				HSSFCell cell11 = row2.createCell(4);
				cell11.setCellValue(new HSSFRichTextString(fromDate1.toString()));
				cell11.setCellStyle(cellStyle2);

				HSSFCell cell12 = row2.createCell(5);
				cell12.setCellValue(new HSSFRichTextString("To Date"));
				cell12.setCellStyle(cellStyle2);

				HSSFCell cell13 = row2.createCell(6);
				cell13.setCellValue(new HSSFRichTextString(toDate1.toString()));
				cell13.setCellStyle(cellStyle2);

				HSSFRow row3 = sheet1.createRow(3);
				row3.setHeightInPoints(30);
				row3.setRowStyle(cellStyle2);

				HSSFCell cell20 = row3.createCell(0);
				cell20.setCellValue(new HSSFRichTextString("S.No"));
				cell20.setCellStyle(cellStyle2);

				HSSFCell cell21 = row3.createCell(1);
				cell21.setCellValue(new HSSFRichTextString("Patient ID"));
				cell21.setCellStyle(cellStyle2);

				HSSFCell cell22 = row3.createCell(2);
				cell22.setCellValue(new HSSFRichTextString("Patient Name"));
				cell22.setCellStyle(cellStyle2);

				HSSFCell cell23 = row3.createCell(3);
				cell23.setCellValue(new HSSFRichTextString("Mobile"));
				cell23.setCellStyle(cellStyle2);

				HSSFCell cell24 = row3.createCell(4);
				cell24.setCellValue(new HSSFRichTextString("Practitioner"));
				cell24.setCellStyle(cellStyle2);

				HSSFCell cell25 = row3.createCell(5);
				cell25.setCellValue(new HSSFRichTextString("Bill Number"));
				cell25.setCellStyle(cellStyle2);

				HSSFCell cell26 = row3.createCell(6);
				cell26.setCellValue(new HSSFRichTextString("Total Amount(Rs.)"));
				cell26.setCellStyle(cellStyle2);

				HSSFCell cell27 = row3.createCell(7);
				cell27.setCellValue(new HSSFRichTextString("Payment Mode"));
				cell27.setCellStyle(cellStyle2);

				HSSFCell cell28 = row3.createCell(8);
				cell28.setCellValue(new HSSFRichTextString("Generated By"));
				cell28.setCellStyle(cellStyle2);

				HSSFCell cell29 = row3.createCell(9);
				cell29.setCellValue(new HSSFRichTextString("Date/Time"));
				cell29.setCellStyle(cellStyle2);

				HSSFCellStyle styleBed = workbook2.createCellStyle();
				HSSFFont styleBedFont = workbook2.createFont();
				styleBedFont.setFontName(HSSFFont.FONT_ARIAL);
				styleBedFont.setFontHeightInPoints((short) 12);
				styleBedFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				styleBedFont.setColor(HSSFColor.BLACK.index);
				styleBed.setFont(styleBedFont);

				int lastRow = sheet1.getLastRowNum() + 1;
				Integer sNo = 0;

				Iterator itr = list.iterator();

				if (list != null && list.size() > 0) {

					while (itr.hasNext()) {
						sNo = sNo + 1;
						Object obj[] = (Object[]) itr.next();

						if (obj != null) {
							if (obj.length > 1 && obj[0] != null) {
								patientID = obj[0].toString();
							}
							if (obj.length > 1 && obj[1] != null) {
								patientName = (String) obj[1];
							}
							if (obj.length > 2 && obj[2] != null) {
								patientName = patientName + " " + (String) obj[2];
							}
							if (obj.length > 7 && obj[7] != null) {
								mobile = obj[7].toString();
							}else{
								mobile="";
							}
							if (obj.length > 3 && obj[3] != null) {
								practitioner = obj[3].toString();
							}
							if (obj.length > 4 && obj[4] != null) {
								billNumber = obj[4].toString();
							}
							if (obj.length > 5 && obj[5] != null) {
								totalAmount = df.format(obj[5]).toString();
							}

							if (obj.length > 9 && obj[9] != null) {
								paymentMode = obj[9].toString();

							}
							if (obj.length > 8 && obj[8] != null) {
								generatedBy = obj[8].toString();
							}
							if (obj.length > 6 && obj[6] != null) {
								dateTime = obj[6].toString();
							}
						}

						if (totalAmount != null && !totalAmount.equals("")) {
							TotalAmount = Double.parseDouble(totalAmount)+ TotalAmount;
						}
						HSSFRow row13 = sheet1.createRow(lastRow++);
						row13.setHeightInPoints(30);
						

						HSSFCell cell154 = row13.createCell(0);
						cell154.setCellValue(new HSSFRichTextString(sNo.toString()));
						

						HSSFCell cell155 = row13.createCell(1);
						cell155.setCellValue(new HSSFRichTextString(patientID.toString()));
						

						HSSFCell cell156 = row13.createCell(2);
						cell156.setCellValue(new HSSFRichTextString(patientName.toString() + " " + patientName1.toString()));

						HSSFCell cell157 = row13.createCell(3);
						cell157.setCellValue(new HSSFRichTextString(mobile.toString()));

						HSSFCell cell158 = row13.createCell(4);
						cell158.setCellValue(new HSSFRichTextString(practitioner.toString()));

						HSSFCell cell159 = row13.createCell(5);
						cell159.setCellValue(new HSSFRichTextString(billNumber.toString()));

						HSSFCell cell160 = row13.createCell(6);
						cell160.setCellValue(new HSSFRichTextString(totalAmount.toString()));

						HSSFCell cell161 = row13.createCell(7);
						cell161.setCellValue(new HSSFRichTextString(paymentMode.toString()));

						HSSFCell cell162 = row13.createCell(8);
						cell162.setCellValue(new HSSFRichTextString(generatedBy.toString()));

						HSSFCell cell163 = row13.createCell(9);
						cell163.setCellValue(new HSSFRichTextString(dateTime.toString()));
					}
				} else {
					HSSFRow row4 = sheet1.createRow(4);
					row3.setHeightInPoints(30);
					row3.setRowStyle(cellStyle2);

					HSSFCell cell30 = row4.createCell(6);
					cell30.setCellValue(new HSSFRichTextString("No       Data       Available"));
					cell30.setCellStyle(cellStyle2);
				}

				HSSFCellStyle style22 = workbook2.createCellStyle();
				Font fon22t = workbook2.createFont();
				fon22t.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style22.setFont(font);
				style22.setWrapText(false);

				HSSFCellStyle cellStyle22 = workbook2.createCellStyle();
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBottomBorderColor(IndexedColors.BLACK.getIndex());

				HSSFFont hSSFFont22 = workbook2.createFont();
				hSSFFont22.setFontName(HSSFFont.FONT_ARIAL);
				
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle22.setFont(hSSFFont2);
				cellStyle22.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				
				
				cellStyle22.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFRow row35 = sheet1.createRow(lastRow + 1);
				row35.setRowStyle(cellStyle2);
				HSSFCell cell157 = row35.createCell(5);
				cell157.setCellValue(new HSSFRichTextString("TotalAmount"));
				cell157.setCellStyle(cellStyle2);
				HSSFCell cell158 = row35.createCell(6);
				cell158.setCellValue(new HSSFRichTextString(String.valueOf(TotalAmount)));
				cell158.setCellStyle(cellStyle2);
				
			} catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return workbook2;

		}

		public HSSFWorkbook generateipdDispndDetailedReportExcel(ArrayList list,HttpServletRequest request) {
			try {
				

				String patientID 							= "";
				String patientName 							= "";
				String department 							= "";
				String materialDescription 					= "";
				String quantity 							= "";
				String totalAmount 							= "";
				String genericName 							= "";
				String batchNo 								= "";
				String nursingStation 						= "";
				String floorNo 								= "";
				String date 								= "";
				String userName 							= "";
				String title 								= "";
				String pracName 							= "";

				double TotalAmount 							= 0.00;
				String fromDate1 							= "";
				String toDate1 								= "";
				if (request.getParameter("fromDate") != null) {
					fromDate1 = request.getParameter("fromDate");
				}
				if (request.getParameter("toDate") != null) {
					toDate1 = request.getParameter("toDate");
				}
				String header = "Ipd Dispensed Detailed Report ";

				HSSFSheet sheet1 = workbook2.createSheet("generateipdDispndDetailedReportExcel");
				
				sheet1.setColumnWidth(1, 3000);
				sheet1.setColumnWidth(2, 5000);
				sheet1.setColumnWidth(3, 5000);
				sheet1.setColumnWidth(4, 5000);
				sheet1.setColumnWidth(5, 5000);
				sheet1.setColumnWidth(6, 5000);
				sheet1.setColumnWidth(7, 5000);
				sheet1.setColumnWidth(8, 5000);
				sheet1.setColumnWidth(9, 5000);
				sheet1.setColumnWidth(10, 5000);
				sheet1.setColumnWidth(11, 5000);
				sheet1.setColumnWidth(12, 5000);
				sheet1.setColumnWidth(13, 5000);

				HSSFRow row1 = sheet1.createRow(1);
				HSSFCell cell1 = row1.createCell(4);
				cell1.setCellValue(new HSSFRichTextString(header));
				HSSFCellStyle cellStyle = workbook2.createCellStyle();
				HSSFFont hSSFFont = workbook2.createFont();
				hSSFFont.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont.setColor(HSSFColor.BLACK.index);
				cellStyle.setFont(hSSFFont);
				cell1.setCellStyle(cellStyle);
				// Style for row12
				HSSFCellStyle cellStyle2 = workbook2.createCellStyle();
				cellStyle2.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setBottomBorderColor(IndexedColors.BLACK.getIndex());//
				HSSFFont hSSFFont2 = workbook2.createFont();
				hSSFFont2.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont2.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle2.setFont(hSSFFont2);
				cellStyle2.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFCellStyle style = workbook2.createCellStyle();
				Font font = workbook2.createFont();
				font.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style.setFont(font);

				HSSFRow row2 = sheet1.createRow(2);
				row2.setHeightInPoints(40);

				row2.setRowStyle(cellStyle2);
				HSSFCell cell10 = row2.createCell(3);
				cell10.setCellValue(new HSSFRichTextString("From Date"));
				cell10.setCellStyle(cellStyle2);

				HSSFCell cell11 = row2.createCell(4);
				cell11.setCellValue(new HSSFRichTextString(fromDate1.toString()));
				cell11.setCellStyle(cellStyle2);

				HSSFCell cell12 = row2.createCell(5);
				cell12.setCellValue(new HSSFRichTextString("To Date"));
				cell12.setCellStyle(cellStyle2);

				HSSFCell cell13 = row2.createCell(6);
				cell13.setCellValue(new HSSFRichTextString(toDate1.toString()));
				cell13.setCellStyle(cellStyle2);

				HSSFRow row3 = sheet1.createRow(3);
				row3.setHeightInPoints(30);
				row3.setRowStyle(cellStyle2);

				HSSFCell cell20 = row3.createCell(0);
				cell20.setCellValue(new HSSFRichTextString("S.No"));
				cell20.setCellStyle(cellStyle2);

				HSSFCell cell21 = row3.createCell(1);
				cell21.setCellValue(new HSSFRichTextString("Patient ID"));
				cell21.setCellStyle(cellStyle2);

				HSSFCell cell22 = row3.createCell(2);
				cell22.setCellValue(new HSSFRichTextString("Patient Name"));
				cell22.setCellStyle(cellStyle2);

				HSSFCell cell23 = row3.createCell(3);
				cell23.setCellValue(new HSSFRichTextString("Practitioner"));
				cell23.setCellStyle(cellStyle2);

				HSSFCell cell24 = row3.createCell(4);
				cell24.setCellValue(new HSSFRichTextString("Department"));
				cell24.setCellStyle(cellStyle2);

				HSSFCell cell25 = row3.createCell(5);
				cell25.setCellValue(new HSSFRichTextString("Material Description"));
				cell25.setCellStyle(cellStyle2);

				HSSFCell cell26 = row3.createCell(6);
				cell26.setCellValue(new HSSFRichTextString("Quantity"));
				cell26.setCellStyle(cellStyle2);

				HSSFCell cell27 = row3.createCell(7);
				cell27.setCellValue(new HSSFRichTextString("Total Amount(Rs.)"));
				cell27.setCellStyle(cellStyle2);

				HSSFCell cell28 = row3.createCell(8);
				cell28.setCellValue(new HSSFRichTextString("Generic Name"));
				cell28.setCellStyle(cellStyle2);

				HSSFCell cell29 = row3.createCell(9);
				cell29.setCellValue(new HSSFRichTextString("Batch No"));
				cell29.setCellStyle(cellStyle2);

				HSSFCell cell30 = row3.createCell(10);
				cell30.setCellValue(new HSSFRichTextString("Nursing Station(code)"));
				cell30.setCellStyle(cellStyle2);

				HSSFCell cell31 = row3.createCell(11);
				cell31.setCellValue(new HSSFRichTextString("Floor No"));
				cell31.setCellStyle(cellStyle2);

				HSSFCell cell32 = row3.createCell(12);
				cell32.setCellValue(new HSSFRichTextString("Date"));
				cell32.setCellStyle(cellStyle2);

				HSSFCell cell33 = row3.createCell(13);
				cell33.setCellValue(new HSSFRichTextString("user Name"));
				cell33.setCellStyle(cellStyle2);

				HSSFCellStyle styleBed = workbook2.createCellStyle();
				HSSFFont styleBedFont = workbook2.createFont();
				styleBedFont.setFontName(HSSFFont.FONT_ARIAL);
				styleBedFont.setFontHeightInPoints((short) 12);
				styleBedFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				styleBedFont.setColor(HSSFColor.BLACK.index);
				styleBed.setFont(styleBedFont);

				int lastRow = sheet1.getLastRowNum() + 1;
				Integer sNo = 0;

				Iterator itr = list.iterator();

				if (list != null && list.size() > 0) {

					
					while (itr.hasNext()) {
						sNo = sNo + 1;
						Object obj[] = (Object[]) itr.next();

						if (obj != null) {
							if (obj.length > 1 && obj[0] != null) {
								patientID = obj[0].toString();
							}
							if (obj.length > 1 && obj[1] != null) {
								patientName = (String) obj[1];
							}
							if (obj.length > 2 && obj[2] != null) {
								patientName = patientName + " " + (String) obj[2];
							}
							if (obj.length > 15 && obj[15] != null) {
								title = obj[15].toString();
							}

							if (obj.length > 3 && obj[3] != null) {
								pracName = (String) obj[3];
							}
							if (obj.length > 4 && obj[4] != null) {
								pracName = pracName + " " + (String) obj[4];
							}
							if (obj.length > 5 && obj[5] != null) {
								department = obj[5].toString();
							}

							if (obj.length > 6 && obj[6] != null) {
								materialDescription = obj[6].toString();

							}
							pracName =title+" "+pracName;
							if (obj.length > 14 && obj[14] != null) {
								quantity = obj[14].toString();
							}
							if (obj.length > 7 && obj[7] != null) {
								totalAmount = obj[7].toString();
							}
							if (obj.length > 8 && obj[8] != null) {
								genericName = obj[8].toString();
							}

							if (obj.length > 9 && obj[9] != null) {
								batchNo = obj[9].toString();
							}
							if (obj.length > 10 && obj[10] != null) {
								nursingStation = obj[10].toString();
							}
							if (obj.length > 11 && obj[11] != null) {
								floorNo = obj[11].toString();

							}
							if (obj.length > 13 && obj[13] != null) {
								date = obj[13].toString();
							}
							if (obj.length > 12 && obj[12] != null) {
								userName = obj[12].toString();

							}
						}
						if (totalAmount != null && !totalAmount.equals("")) {
							TotalAmount = Double.parseDouble(totalAmount)+ TotalAmount;
						}
						HSSFRow row13 = sheet1.createRow(lastRow++);
						row13.setHeightInPoints(30);
						

						HSSFCell cell154 = row13.createCell(0);
						cell154.setCellValue(new HSSFRichTextString(sNo.toString()));
						

						HSSFCell cell155 = row13.createCell(1);
						cell155.setCellValue(new HSSFRichTextString(patientID.toString()));
						

						HSSFCell cell156 = row13.createCell(2);
						cell156.setCellValue(new HSSFRichTextString(patientName.toString()));
						
						HSSFCell cell157 = row13.createCell(3);
						cell157.setCellValue(new HSSFRichTextString(pracName.toString()));

						HSSFCell cell158 = row13.createCell(4);
						cell158.setCellValue(new HSSFRichTextString(department.toString()));

						HSSFCell cell159 = row13.createCell(5);
						cell159.setCellValue(new HSSFRichTextString(materialDescription.toString()));

						HSSFCell cell160 = row13.createCell(6);
						cell160.setCellValue(new HSSFRichTextString(quantity.toString()));

						HSSFCell cell161 = row13.createCell(7);
						cell161.setCellValue(new HSSFRichTextString(totalAmount.toString()));

						HSSFCell cell162 = row13.createCell(8);
						cell162.setCellValue(new HSSFRichTextString(genericName.toString()));

						HSSFCell cell163 = row13.createCell(9);
						cell163.setCellValue(new HSSFRichTextString(batchNo.toString()));

						HSSFCell cell164 = row13.createCell(10);
						cell164.setCellValue(new HSSFRichTextString(nursingStation.toString()));

						HSSFCell cell165 = row13.createCell(11);
						cell165.setCellValue(new HSSFRichTextString(floorNo.toString()));

						HSSFCell cell166 = row13.createCell(12);
						cell166.setCellValue(new HSSFRichTextString(date.toString()));

						HSSFCell cell167 = row13.createCell(13);
						cell167.setCellValue(new HSSFRichTextString(userName.toString()));
					}
				} else {
					HSSFRow row4 = sheet1.createRow(4);
					row3.setHeightInPoints(30);
					row3.setRowStyle(cellStyle2);

					HSSFCell cell34 = row4.createCell(6);
					cell34.setCellValue(new HSSFRichTextString("No       Data       Available"));
					cell34.setCellStyle(cellStyle2);
				}

				HSSFCellStyle style22 = workbook2.createCellStyle();
				Font fon22t = workbook2.createFont();
				fon22t.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style22.setFont(font);
				style22.setWrapText(false);

				HSSFCellStyle cellStyle22 = workbook2.createCellStyle();
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBottomBorderColor(IndexedColors.BLACK.getIndex());

				HSSFFont hSSFFont22 = workbook2.createFont();
				hSSFFont22.setFontName(HSSFFont.FONT_ARIAL);
				
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle22.setFont(hSSFFont2);
				cellStyle22.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				
				
				cellStyle22.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFRow row35 = sheet1.createRow(lastRow + 1);
				
				row35.setRowStyle(cellStyle2);
				HSSFCell cell157 = row35.createCell(6);
				cell157.setCellValue(new HSSFRichTextString("TotalAmount"));
				cell157.setCellStyle(cellStyle2);
				HSSFCell cell158 = row35.createCell(7);
				cell158.setCellValue(new HSSFRichTextString(String.valueOf(TotalAmount)));
				cell158.setCellStyle(cellStyle2);
			} catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return workbook2;

		}

		public Workbook generateAllDoctorAndSpecialityWiseDetailedRevForOPD(ArrayList list, HttpServletRequest request2) {
			try {
				

				String patientID 							= "";
				String episodeId 							= "";
				String patientName 							= "";
				String doctorId 							= "";
				String doctorName 							= "";
				String billId 								= "";
				String laboratoryAmt 						= "";
				String consultationAmt	 					= "";
				String radiologyAmt 						= "";
				String cardialogyAmt 						= "";
				String medicalCapitalsAmt 					= "";
				String pharmacyAmt 							= "";
				String commonServicesAmt 					= "";
				String neuroSciencesAmt 					= "";
				String othersAmt 							= "";
				String billAmt 								= "";
				String discountAmt 							= "";
				String refundAmt 							= "";
				String netAmt 								= "";

				double LaboratoryAmt 						= 0.00;
				double RadiologyAmt 						= 0.00;
				double CardialogyAmt 						= 0.00;
				double MedicalCapitalsAmt 					= 0.00;
				double PharmacyAmt 							= 0.00;
				double CommonServicesAmt 					= 0.00;
				double NeuroSciencesAmt 					= 0.00;
				double OthersAmt 							= 0.00;
				double BillAmt 								= 0.00;
				double DiscountAmt 							= 0.00;
				double RefundAmt 							= 0.00;
				double NetAmt 								= 0.00;
				DecimalFormat df     	                    = 	new DecimalFormat("#0.00");
				String fromDate1 							= "";
				String toDate1 								= "";
				if (request2.getParameter("fromDate") != null) {
					fromDate1 = request2.getParameter("fromDate");
				}
				if (request2.getParameter("toDate") != null) {
					toDate1 = request2.getParameter("toDate");
				}
				
				String header = "All Doctor And Speciality Wise Detailed Rev For OPD Report";

				HSSFSheet sheet1 = workbook2.createSheet("generateAllDoctorAndSpecialityWiseDetailedRevForOPD");
				
				sheet1.setColumnWidth(1, 3000);
				sheet1.setColumnWidth(2, 5000);
				sheet1.setColumnWidth(3, 5000);
				sheet1.setColumnWidth(4, 5000);
				sheet1.setColumnWidth(5, 5000);
				sheet1.setColumnWidth(6, 5000);
				sheet1.setColumnWidth(7, 5000);
				sheet1.setColumnWidth(8, 5000);
				sheet1.setColumnWidth(9, 5000);
				sheet1.setColumnWidth(10, 5000);
				sheet1.setColumnWidth(11, 5000);
				sheet1.setColumnWidth(12, 5000);
				sheet1.setColumnWidth(13, 5000);
				sheet1.setColumnWidth(14, 5000);
				sheet1.setColumnWidth(15, 5000);
				sheet1.setColumnWidth(16, 5000);
				sheet1.setColumnWidth(17, 5000);
				sheet1.setColumnWidth(18, 5000);
				sheet1.setColumnWidth(19, 5000);

				HSSFRow row1 = sheet1.createRow(1);
				HSSFCell cell1 = row1.createCell(4);
				cell1.setCellValue(new HSSFRichTextString(header));
				HSSFCellStyle cellStyle = workbook2.createCellStyle();
				HSSFFont hSSFFont = workbook2.createFont();
				hSSFFont.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont.setColor(HSSFColor.BLACK.index);
				cellStyle.setFont(hSSFFont);
				cell1.setCellStyle(cellStyle);
				// Style for row12
				HSSFCellStyle cellStyle2 = workbook2.createCellStyle();
				cellStyle2.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setBottomBorderColor(IndexedColors.BLACK.getIndex());//
				HSSFFont hSSFFont2 = workbook2.createFont();
				hSSFFont2.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont2.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle2.setFont(hSSFFont2);
				cellStyle2.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFCellStyle style = workbook2.createCellStyle();
				Font font = workbook2.createFont();
				font.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style.setFont(font);

				HSSFRow row2 = sheet1.createRow(2);
				row2.setHeightInPoints(40);

				row2.setRowStyle(cellStyle2);
				HSSFCell cell10 = row2.createCell(3);
				cell10.setCellValue(new HSSFRichTextString("From Date"));
				cell10.setCellStyle(cellStyle2);

				HSSFCell cell11 = row2.createCell(4);
				cell11.setCellValue(new HSSFRichTextString(fromDate1.toString()));
				cell11.setCellStyle(cellStyle2);

				HSSFCell cell12 = row2.createCell(5);
				cell12.setCellValue(new HSSFRichTextString("To Date"));
				cell12.setCellStyle(cellStyle2);

				HSSFCell cell13 = row2.createCell(6);
				cell13.setCellValue(new HSSFRichTextString(toDate1.toString()));
				cell13.setCellStyle(cellStyle2);

				HSSFRow row3 = sheet1.createRow(3);
				row3.setHeightInPoints(30);
				row3.setRowStyle(cellStyle2);

				HSSFCell cell20 = row3.createCell(0);
				cell20.setCellValue(new HSSFRichTextString("S.No"));
				cell20.setCellStyle(cellStyle2);

				HSSFCell cell21 = row3.createCell(1);
				cell21.setCellValue(new HSSFRichTextString("PatientId"));
				cell21.setCellStyle(cellStyle2);

				HSSFCell cell22 = row3.createCell(2);
				cell22.setCellValue(new HSSFRichTextString("EpisodeId"));
				cell22.setCellStyle(cellStyle2);

				HSSFCell cell23 = row3.createCell(3);
				cell23.setCellValue(new HSSFRichTextString("PatientName"));
				cell23.setCellStyle(cellStyle2);

				HSSFCell cell24 = row3.createCell(4);
				cell24.setCellValue(new HSSFRichTextString("DoctorId"));
				cell24.setCellStyle(cellStyle2);

				HSSFCell cell25 = row3.createCell(5);
				cell25.setCellValue(new HSSFRichTextString("DoctorName"));
				cell25.setCellStyle(cellStyle2);

				HSSFCell cell26 = row3.createCell(6);
				cell26.setCellValue(new HSSFRichTextString("Bill Id"));
				cell26.setCellStyle(cellStyle2);

				HSSFCell cell27 = row3.createCell(7);
				cell27.setCellValue(new HSSFRichTextString("Laboratory Amt"));
				cell27.setCellStyle(cellStyle2);

				HSSFCell cell28 = row3.createCell(8);
				cell28.setCellValue(new HSSFRichTextString("Consultation Amt"));
				cell28.setCellStyle(cellStyle2);

				HSSFCell cell29 = row3.createCell(9);
				cell29.setCellValue(new HSSFRichTextString("Radiology Amt"));
				cell29.setCellStyle(cellStyle2);

				HSSFCell cell30 = row3.createCell(10);
				cell30.setCellValue(new HSSFRichTextString("Cardialogy Amt"));
				cell30.setCellStyle(cellStyle2);

				HSSFCell cell31 = row3.createCell(11);
				cell31.setCellValue(new HSSFRichTextString("MedicalCapitals Amt"));
				cell31.setCellStyle(cellStyle2);

				HSSFCell cell32 = row3.createCell(12);
				cell32.setCellValue(new HSSFRichTextString("Pharmacy Amt"));
				cell32.setCellStyle(cellStyle2);

				HSSFCell cell33 = row3.createCell(13);
				cell33.setCellValue(new HSSFRichTextString("Common Services Amt"));
				cell33.setCellStyle(cellStyle2);

				HSSFCell cell34 = row3.createCell(14);
				cell34.setCellValue(new HSSFRichTextString("Neuro Sciences Amt"));
				cell34.setCellStyle(cellStyle2);

				HSSFCell cell35 = row3.createCell(15);
				cell35.setCellValue(new HSSFRichTextString("OthersAmt"));
				cell35.setCellStyle(cellStyle2);

				HSSFCell cell36 = row3.createCell(16);
				cell36.setCellValue(new HSSFRichTextString("Bill Amt"));
				cell36.setCellStyle(cellStyle2);

				HSSFCell cell37 = row3.createCell(17);
				cell37.setCellValue(new HSSFRichTextString("Discount Amt"));
				cell37.setCellStyle(cellStyle2);

				HSSFCell cell38 = row3.createCell(18);
				cell38.setCellValue(new HSSFRichTextString("Refund Amt"));
				cell38.setCellStyle(cellStyle2);

				HSSFCell cell39 = row3.createCell(19);
				cell39.setCellValue(new HSSFRichTextString("Net Amt"));
				cell39.setCellStyle(cellStyle2);

				HSSFCellStyle styleBed = workbook2.createCellStyle();
				HSSFFont styleBedFont = workbook2.createFont();
				styleBedFont.setFontName(HSSFFont.FONT_ARIAL);
				styleBedFont.setFontHeightInPoints((short) 12);
				styleBedFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				styleBedFont.setColor(HSSFColor.BLACK.index);
				styleBed.setFont(styleBedFont);

				int lastRow = sheet1.getLastRowNum() + 1;
				Integer sNo = 0;
				
				Iterator itr = list.iterator();
				if (list != null && list.size() > 0) {

					
					while (itr.hasNext()) {
						sNo = sNo + 1;
						Object obj[] = (Object[]) itr.next();
						if (obj != null) {
							if (obj.length > 0 && obj[0] != null) {
								patientID = obj[0].toString();
							} else {
								patientID = "";
							}
							if (obj.length > 1 && obj[1] != null) {
								episodeId = obj[1].toString();
							} else {
								episodeId = "";
							}
							if (obj.length > 2 && obj[2] != null) {
								patientName = obj[2].toString();
							} else {
								patientName = "";
							}
							if (obj.length > 3 && obj[3] != null) {
								doctorId = obj[3].toString();
							} else {
								doctorId = "";
							}

							if (obj.length > 4 && obj[4] != null) {
								doctorName = obj[4].toString();
							} else {
								doctorName = "";
							}
							if (obj.length > 5 && obj[5] != null) {
								billId = obj[5].toString();
							} else {
								billId = "";
							}
							if (obj.length > 6 && obj[6] != null) {
								laboratoryAmt = obj[6].toString();
							} else {
								laboratoryAmt = "";
							}

							if (obj.length > 7 && obj[7] != null) {
								consultationAmt = obj[7].toString();

							} else {
								consultationAmt = "";
							}
							if (obj.length > 8 && obj[8] != null) {
								radiologyAmt = obj[8].toString();
							} else {
								radiologyAmt = "";
							}
							if (obj.length > 9 && obj[9] != null) {
								cardialogyAmt = obj[9].toString();
							} else {
								cardialogyAmt = "";
							}
							if (obj.length > 10 && obj[10] != null) {
								medicalCapitalsAmt = obj[10].toString();
							} else {
								medicalCapitalsAmt = "";
							}

							if (obj.length > 11 && obj[11] != null) {
								pharmacyAmt = obj[11].toString();
							} else {
								pharmacyAmt = "";
							}
							if (obj.length > 12 && obj[12] != null) {
								commonServicesAmt = obj[12].toString();
							} else {
								commonServicesAmt = "";
							}
							if (obj.length > 13 && obj[13] != null) {
								neuroSciencesAmt = obj[13].toString();

							} else {
								neuroSciencesAmt = "";
							}
							if (obj.length > 14 && obj[14] != null) {
								othersAmt = obj[14].toString();
							} else {
								othersAmt = "";
							}
							if (obj.length > 15 && obj[15] != null) {
								billAmt = df.format(obj[15]).toString();

							} else {
								billAmt = "";
							}
							if (obj.length > 16 && obj[16] != null) {
								discountAmt = obj[16].toString();

							} else {
								discountAmt = "";
							}
							if (obj.length > 17 && obj[17] != null) {
								refundAmt = obj[17].toString();

							} else {
								refundAmt = "";
							}
							if (obj.length > 18 && obj[18] != null) {
								netAmt =  df.format(obj[18]).toString();

							} else {
								netAmt = "";
							}

						}
						if (laboratoryAmt != null && !laboratoryAmt.equals("")) {
							LaboratoryAmt = Double.parseDouble(laboratoryAmt)+ LaboratoryAmt;
						}
						if (radiologyAmt != null && !radiologyAmt.equals("")) {
							RadiologyAmt = Double.parseDouble(radiologyAmt)+ RadiologyAmt;
						}
						if (cardialogyAmt != null && !cardialogyAmt.equals("")) {
							CardialogyAmt = Double.parseDouble(cardialogyAmt)+ CardialogyAmt;
						}
						if (medicalCapitalsAmt != null&& !medicalCapitalsAmt.equals("")) {
							MedicalCapitalsAmt = Double.parseDouble(medicalCapitalsAmt)+ MedicalCapitalsAmt;
						}
						if (pharmacyAmt != null && !pharmacyAmt.equals("")) {
							PharmacyAmt = Double.parseDouble(pharmacyAmt)+ PharmacyAmt;
						}
						if (commonServicesAmt != null&& !commonServicesAmt.equals("")) {
							CommonServicesAmt = Double.parseDouble(commonServicesAmt)+ CommonServicesAmt;
						}
						if (neuroSciencesAmt != null&& !neuroSciencesAmt.equals("")) {
							NeuroSciencesAmt = Double.parseDouble(neuroSciencesAmt)+ NeuroSciencesAmt;
						}
						if (othersAmt != null && !othersAmt.equals("")) {
							OthersAmt = Double.parseDouble(othersAmt) + OthersAmt;
						}
						if (billAmt != null && !billAmt.equals("")) {
							BillAmt = Double.parseDouble(billAmt) + BillAmt;
						}
						if (discountAmt != null && !discountAmt.equals("")) {
							DiscountAmt = Double.parseDouble(discountAmt)+ DiscountAmt;
						}
						if (refundAmt != null && !refundAmt.equals("")) {
							RefundAmt = Double.parseDouble(refundAmt) + RefundAmt;
						}
						if (netAmt != null && !netAmt.equals("")) {
							NetAmt = Double.parseDouble(netAmt) + NetAmt;
						}

						HSSFRow row13 = sheet1.createRow(lastRow++);
						row13.setHeightInPoints(30);
						

						HSSFCell cell154 = row13.createCell(0);
						cell154.setCellValue(new HSSFRichTextString(sNo.toString()));
						

						HSSFCell cell155 = row13.createCell(1);
						cell155.setCellValue(new HSSFRichTextString(patientID.toString()));
						

						HSSFCell cell156 = row13.createCell(2);
						cell156.setCellValue(new HSSFRichTextString(episodeId.toString()));

						HSSFCell cell157 = row13.createCell(3);
						cell157.setCellValue(new HSSFRichTextString(patientName.toString()));

						HSSFCell cell158 = row13.createCell(4);
						cell158.setCellValue(new HSSFRichTextString(doctorId.toString()));

						HSSFCell cell159 = row13.createCell(5);
						cell159.setCellValue(new HSSFRichTextString(doctorName.toString()));

						HSSFCell cell160 = row13.createCell(6);
						cell160.setCellValue(new HSSFRichTextString(billId.toString()));

						HSSFCell cell161 = row13.createCell(7);
						cell161.setCellValue(new HSSFRichTextString(laboratoryAmt.toString()));

						HSSFCell cell162 = row13.createCell(8);
						cell162.setCellValue(new HSSFRichTextString(consultationAmt.toString()));

						HSSFCell cell163 = row13.createCell(9);
						cell163.setCellValue(new HSSFRichTextString(radiologyAmt.toString()));

						HSSFCell cell164 = row13.createCell(10);
						cell164.setCellValue(new HSSFRichTextString(cardialogyAmt.toString()));

						HSSFCell cell165 = row13.createCell(11);
						cell165.setCellValue(new HSSFRichTextString(medicalCapitalsAmt.toString()));

						HSSFCell cell166 = row13.createCell(12);
						cell166.setCellValue(new HSSFRichTextString(pharmacyAmt.toString()));

						HSSFCell cell167 = row13.createCell(13);
						cell167.setCellValue(new HSSFRichTextString(commonServicesAmt.toString()));

						HSSFCell cell168 = row13.createCell(14);
						cell168.setCellValue(new HSSFRichTextString(neuroSciencesAmt.toString()));

						HSSFCell cell169 = row13.createCell(15);
						cell169.setCellValue(new HSSFRichTextString(othersAmt.toString()));

						HSSFCell cell170 = row13.createCell(16);
						cell170.setCellValue(new HSSFRichTextString(billAmt.toString()));

						HSSFCell cell171 = row13.createCell(17);
						cell171.setCellValue(new HSSFRichTextString(discountAmt.toString()));

						HSSFCell cell172 = row13.createCell(18);
						cell172.setCellValue(new HSSFRichTextString(refundAmt.toString()));

						HSSFCell cell173 = row13.createCell(19);
						cell173.setCellValue(new HSSFRichTextString(netAmt.toString()));
					}
				}

				HSSFCellStyle style22 = workbook2.createCellStyle();
				Font fon22t = workbook2.createFont();
				fon22t.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style22.setFont(font);
				style22.setWrapText(false);

				HSSFCellStyle cellStyle22 = workbook2.createCellStyle();
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBottomBorderColor(IndexedColors.BLACK.getIndex());

				HSSFFont hSSFFont22 = workbook2.createFont();
				hSSFFont22.setFontName(HSSFFont.FONT_ARIAL);
				
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle22.setFont(hSSFFont2);
				cellStyle22.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				
				
				cellStyle22.setTopBorderColor(IndexedColors.BLACK.getIndex());
				/*
				 * HSSFRow row12=sheet1.createRow(12); row12.setHeightInPoints(30);
				 * row12.setRowStyle(cellStyle2);
				 */
				HSSFRow row35 = sheet1.createRow(lastRow + 1);
				
				row35.setRowStyle(cellStyle22);
				
				HSSFCell cell157 = row35.createCell(6);
				cell157.setCellValue(new HSSFRichTextString("GrandTotal"));
				cell157.setCellStyle(cellStyle2);

				HSSFCell cell158 = row35.createCell(7);
				cell158.setCellValue(new HSSFRichTextString(String.valueOf(LaboratoryAmt)));
				cell158.setCellStyle(cellStyle2);

				HSSFCell cell159 = row35.createCell(8);
				cell159.setCellValue(new HSSFRichTextString(String.valueOf(RadiologyAmt)));
				cell159.setCellStyle(cellStyle2);

				HSSFCell cell160 = row35.createCell(9);
				cell160.setCellValue(new HSSFRichTextString(String.valueOf(CardialogyAmt)));
				cell160.setCellStyle(cellStyle2);

				HSSFCell cell161 = row35.createCell(10);
				cell161.setCellValue(new HSSFRichTextString(String.valueOf(MedicalCapitalsAmt)));
				cell161.setCellStyle(cellStyle2);

				HSSFCell cell162 = row35.createCell(11);
				cell162.setCellValue(new HSSFRichTextString(String.valueOf(PharmacyAmt)));
				cell162.setCellStyle(cellStyle2);

				HSSFCell cell163 = row35.createCell(12);
				cell163.setCellValue(new HSSFRichTextString(String.valueOf(CommonServicesAmt)));
				cell163.setCellStyle(cellStyle2);

				HSSFCell cell164 = row35.createCell(13);
				cell164.setCellValue(new HSSFRichTextString(String.valueOf(NeuroSciencesAmt)));
				cell164.setCellStyle(cellStyle2);

				HSSFCell cell165 = row35.createCell(14);
				cell165.setCellValue(new HSSFRichTextString(String.valueOf(OthersAmt)));
				cell165.setCellStyle(cellStyle2);

				HSSFCell cell166 = row35.createCell(15);
				cell166.setCellValue(new HSSFRichTextString(String.valueOf(BillAmt)));
				cell166.setCellStyle(cellStyle2);

				HSSFCell cell167 = row35.createCell(16);
				cell167.setCellValue(new HSSFRichTextString(String.valueOf(DiscountAmt)));
				cell167.setCellStyle(cellStyle2);

				HSSFCell cell168 = row35.createCell(17);
				cell168.setCellValue(new HSSFRichTextString(String.valueOf(RefundAmt)));
				cell168.setCellStyle(cellStyle2);

				HSSFCell cell169 = row35.createCell(18);
				cell169.setCellValue(new HSSFRichTextString(String.valueOf(NetAmt)));
				cell169.setCellStyle(cellStyle2);
			} catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return workbook2;
		}

		public HSSFWorkbook generategetAllDoctorAndSpecialityWiseDetailedRevForIPD(ArrayList list, HttpServletRequest request) {
			try {
				

				String episodeId 							= "";
				String patientName 							= "";
				String doctorId 							= "";
				String doctorName							= "";
				String billId 								= "";
				String laboratoryAmt 						= "";
				String consultationAmt 						= "";
				String patientRoomsAmt 						= "";
				String radiologyAmt 						= "";
				String cardialogyAmt 						= "";
				String medicalCapitalsAmt 					= "";
				String pharmacyAmt 							= "";
				String commonServicesAmt 					= "";
				String neuroSciencesAmt 					= "";

				String othersAmt 							= "";
				String billAmt 								= "";
				String discountAmt 							= "";
				String refundAmt 							= "";
				String netAmt 								= "";
				DecimalFormat df     	                    = 	new DecimalFormat("#0.00");
				double LaboratoryAmt 						= 0.00;
				double RadiologyAmt 						= 0.00;
				double ConsultationAmt 						= 0.00;
				double PatientRoomsAmt 						= 0.00;
				double CardialogyAmt 						= 0.00;
				double MedicalCapitalsAmt					= 0.00;
				double PharmacyAmt 							= 0.00;
				double CommonServicesAmt 					= 0.00;
				double NeuroSciencesAmt 					= 0.00;
				double OthersAmt 							= 0.00;
				double BillAmt 								= 0.00;
				double DiscountAmt 							= 0.00;
				double RefundAmt 							= 0.00;
				double NetAmt 								= 0.00;
				String fromDate1 							= "";
				String toDate1 								= "";
				if (request.getParameter("fromDate") != null) {
					fromDate1 = request.getParameter("fromDate");
				}
				if (request.getParameter("toDate") != null) {
					toDate1 = request.getParameter("toDate");
				}
				
				String header = "All Doctor And Speciality Wise Detailed Rev For IPD Report";

				HSSFSheet sheet1 = workbook2.createSheet("generateAllDoctorAndSpecialityWiseDetailedRevForIPD");
				
				sheet1.setColumnWidth(1, 3000);
				sheet1.setColumnWidth(2, 5000);
				sheet1.setColumnWidth(3, 5000);
				sheet1.setColumnWidth(4, 5000);
				sheet1.setColumnWidth(5, 5000);
				sheet1.setColumnWidth(6, 5000);
				sheet1.setColumnWidth(7, 5000);
				sheet1.setColumnWidth(8, 5000);
				sheet1.setColumnWidth(9, 5000);
				sheet1.setColumnWidth(10, 5000);
				sheet1.setColumnWidth(11, 5000);
				sheet1.setColumnWidth(12, 5000);
				sheet1.setColumnWidth(13, 5000);
				sheet1.setColumnWidth(14, 5000);
				sheet1.setColumnWidth(15, 5000);
				sheet1.setColumnWidth(16, 5000);
				sheet1.setColumnWidth(17, 5000);
				sheet1.setColumnWidth(18, 5000);
				sheet1.setColumnWidth(19, 5000);
				sheet1.setColumnWidth(20, 5000);

				HSSFRow row1 = sheet1.createRow(1);
				HSSFCell cell1 = row1.createCell(4);
				cell1.setCellValue(new HSSFRichTextString(header));
				HSSFCellStyle cellStyle = workbook2.createCellStyle();
				HSSFFont hSSFFont = workbook2.createFont();
				hSSFFont.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont.setColor(HSSFColor.BLACK.index);
				cellStyle.setFont(hSSFFont);
				cell1.setCellStyle(cellStyle);
				// Style for row12
				HSSFCellStyle cellStyle2 = workbook2.createCellStyle();
				cellStyle2.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setBottomBorderColor(IndexedColors.BLACK.getIndex());//
				HSSFFont hSSFFont2 = workbook2.createFont();
				hSSFFont2.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont2.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle2.setFont(hSSFFont2);
				cellStyle2.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFCellStyle style = workbook2.createCellStyle();
				Font font = workbook2.createFont();
				font.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style.setFont(font);

				HSSFRow row2 = sheet1.createRow(2);
				row2.setHeightInPoints(40);

				row2.setRowStyle(cellStyle2);
				HSSFCell cell10 = row2.createCell(3);
				cell10.setCellValue(new HSSFRichTextString("From Date"));
				cell10.setCellStyle(cellStyle2);

				HSSFCell cell11 = row2.createCell(4);
				cell11.setCellValue(new HSSFRichTextString(fromDate1.toString()));
				cell11.setCellStyle(cellStyle2);

				HSSFCell cell12 = row2.createCell(5);
				cell12.setCellValue(new HSSFRichTextString("To Date"));
				cell12.setCellStyle(cellStyle2);

				HSSFCell cell13 = row2.createCell(6);
				cell13.setCellValue(new HSSFRichTextString(toDate1.toString()));
				cell13.setCellStyle(cellStyle2);

				HSSFRow row3 = sheet1.createRow(3);
				row3.setHeightInPoints(30);
				row3.setRowStyle(cellStyle2);

				HSSFCell cell20 = row3.createCell(0);
				cell20.setCellValue(new HSSFRichTextString("S.No"));
				cell20.setCellStyle(cellStyle2);

				HSSFCell cell21 = row3.createCell(1);
				cell21.setCellValue(new HSSFRichTextString("PatientId"));
				cell21.setCellStyle(cellStyle2);

				HSSFCell cell22 = row3.createCell(2);
				cell22.setCellValue(new HSSFRichTextString("EpisodeId"));
				cell22.setCellStyle(cellStyle2);

				HSSFCell cell23 = row3.createCell(3);
				cell23.setCellValue(new HSSFRichTextString("PatientName"));
				cell23.setCellStyle(cellStyle2);

				HSSFCell cell24 = row3.createCell(4);
				cell24.setCellValue(new HSSFRichTextString("DoctorId"));
				cell24.setCellStyle(cellStyle2);

				HSSFCell cell25 = row3.createCell(5);
				cell25.setCellValue(new HSSFRichTextString("DoctorName"));
				cell25.setCellStyle(cellStyle2);

				HSSFCell cell26 = row3.createCell(6);
				cell26.setCellValue(new HSSFRichTextString("Bill Id"));
				cell26.setCellStyle(cellStyle2);

				HSSFCell cell27 = row3.createCell(7);
				cell27.setCellValue(new HSSFRichTextString("Laboratory Amt"));
				cell27.setCellStyle(cellStyle2);

				HSSFCell cell28 = row3.createCell(8);
				cell28.setCellValue(new HSSFRichTextString("Consultation Amt"));
				cell28.setCellStyle(cellStyle2);

				HSSFCell cell29 = row3.createCell(9);
				cell29.setCellValue(new HSSFRichTextString("Patient Rooms Amt"));
				cell29.setCellStyle(cellStyle2);

				HSSFCell cell30 = row3.createCell(10);
				cell30.setCellValue(new HSSFRichTextString("RadiologyAmt"));
				cell30.setCellStyle(cellStyle2);

				HSSFCell cell31 = row3.createCell(11);
				cell31.setCellValue(new HSSFRichTextString("Cardialogy Amt"));
				cell31.setCellStyle(cellStyle2);

				HSSFCell cell32 = row3.createCell(12);
				cell32.setCellValue(new HSSFRichTextString("MedicalCapitals Amt"));
				cell32.setCellStyle(cellStyle2);

				HSSFCell cell33 = row3.createCell(13);
				cell33.setCellValue(new HSSFRichTextString("Pharmacy Amt"));
				cell33.setCellStyle(cellStyle2);

				HSSFCell cell34 = row3.createCell(14);
				cell34.setCellValue(new HSSFRichTextString("Common Services Amt"));
				cell34.setCellStyle(cellStyle2);

				HSSFCell cell35 = row3.createCell(15);
				cell35.setCellValue(new HSSFRichTextString("NeuroSciences Amt"));
				cell35.setCellStyle(cellStyle2);

				HSSFCell cell36 = row3.createCell(16);
				cell36.setCellValue(new HSSFRichTextString("OthersAmt"));
				cell36.setCellStyle(cellStyle2);

				HSSFCell cell37 = row3.createCell(17);
				cell37.setCellValue(new HSSFRichTextString("Bill Amt"));
				cell37.setCellStyle(cellStyle2);

				HSSFCell cell38 = row3.createCell(18);
				cell38.setCellValue(new HSSFRichTextString("Discount Amt"));
				cell38.setCellStyle(cellStyle2);

				HSSFCell cell39 = row3.createCell(19);
				cell39.setCellValue(new HSSFRichTextString("Refund Amt"));
				cell39.setCellStyle(cellStyle2);

				HSSFCell cell40 = row3.createCell(20);
				cell40.setCellValue(new HSSFRichTextString("Net Amt"));
				cell40.setCellStyle(cellStyle2);

				HSSFCellStyle styleBed = workbook2.createCellStyle();
				HSSFFont styleBedFont = workbook2.createFont();
				styleBedFont.setFontName(HSSFFont.FONT_ARIAL);
				styleBedFont.setFontHeightInPoints((short) 12);
				styleBedFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				styleBedFont.setColor(HSSFColor.BLACK.index);
				styleBed.setFont(styleBedFont);

				int lastRow = sheet1.getLastRowNum() + 1;
				Integer sNo = 0;

				Iterator itr = list.iterator();

				if (list != null && list.size() > 0) {

					
					while (itr.hasNext()) {
						sNo = sNo + 1;
						Object obj[] = (Object[]) itr.next();

						if (obj != null) {
							if (obj.length > 1 && obj[0] != null) {
								patientId = obj[0].toString();
							}
							if (obj.length > 1 && obj[1] != null) {
								episodeId = obj[1].toString();
							}
							if (obj.length > 2 && obj[2] != null) {
								patientName = obj[2].toString();
							}
							if (obj.length > 3 && obj[3] != null) {
								doctorId = obj[3].toString();
							}

							if (obj.length > 4 && obj[4] != null) {
								doctorName = obj[4].toString();
							}
							if (obj.length > 5 && obj[5] != null) {
								billId = obj[5].toString();
							}
							if (obj.length > 6 && obj[6] != null) {
								laboratoryAmt = obj[6].toString();
							}

							if (obj.length > 7 && obj[7] != null) {
								consultationAmt = obj[7].toString();

							}
							if (obj.length > 8 && obj[8] != null) {
								patientRoomsAmt = obj[8].toString();
							}
							if (obj.length > 9 && obj[9] != null) {
								radiologyAmt = obj[9].toString();
							}
							if (obj.length > 10 && obj[10] != null) {
								cardialogyAmt = obj[10].toString();
							}
							if (obj.length > 11 && obj[11] != null) {
								medicalCapitalsAmt = obj[11].toString();
							}

							if (obj.length > 12 && obj[12] != null) {
								pharmacyAmt = obj[12].toString();
							}
							if (obj.length > 13 && obj[13] != null) {
								commonServicesAmt = obj[13].toString();
							}
							if (obj.length > 14 && obj[14] != null) {
								neuroSciencesAmt = obj[14].toString();

							}
							if (obj.length > 15 && obj[15] != null) {
								othersAmt = obj[15].toString();
							}
							if (obj.length > 16 && obj[16] != null) {
								billAmt = obj[16].toString();

							}
							if (obj.length > 17 && obj[17] != null) {
								discountAmt = obj[17].toString();

							}
							if (obj.length > 18 && obj[18] != null) {
								refundAmt = obj[18].toString();

							}
							if (obj.length > 19 && obj[19] != null) {
								netAmt = obj[19].toString();

							}

						}
						if (laboratoryAmt != null && !laboratoryAmt.equals("")) {
							LaboratoryAmt = Double.parseDouble(laboratoryAmt)+ LaboratoryAmt;
						}
						if (consultationAmt != null && !consultationAmt.equals("")) {
							ConsultationAmt = Double.parseDouble(consultationAmt)+ ConsultationAmt;
						}
						if (patientRoomsAmt != null && !patientRoomsAmt.equals("")) {
							PatientRoomsAmt = Double.parseDouble(patientRoomsAmt)+ PatientRoomsAmt;
						}
						if (radiologyAmt != null && !radiologyAmt.equals("")) {
							RadiologyAmt = Double.parseDouble(radiologyAmt)+ RadiologyAmt;
						}
						if (cardialogyAmt != null && !cardialogyAmt.equals("")) {
							CardialogyAmt = Double.parseDouble(cardialogyAmt)+ CardialogyAmt;
						}
						if (medicalCapitalsAmt != null&& !medicalCapitalsAmt.equals("")) {
							MedicalCapitalsAmt = Double.parseDouble(medicalCapitalsAmt)+ MedicalCapitalsAmt;
						}
						if (pharmacyAmt != null && !pharmacyAmt.equals("")) {
							PharmacyAmt = Double.parseDouble(pharmacyAmt)+ PharmacyAmt;
						}
						if (commonServicesAmt != null&& !commonServicesAmt.equals("")) {
							CommonServicesAmt = Double.parseDouble(commonServicesAmt)+ CommonServicesAmt;
						}
						if (neuroSciencesAmt != null&& !neuroSciencesAmt.equals("")) {
							NeuroSciencesAmt = Double.parseDouble(neuroSciencesAmt)+ NeuroSciencesAmt;
						}
						if (othersAmt != null && !othersAmt.equals("")) {
							OthersAmt = Double.parseDouble(othersAmt) + OthersAmt;
						}
						if (billAmt != null && !billAmt.equals("")) {
							BillAmt = Double.parseDouble(billAmt) + BillAmt;
						}
						if (discountAmt != null && !discountAmt.equals("")) {
							DiscountAmt = Double.parseDouble(discountAmt)+ DiscountAmt;
						}
						if (refundAmt != null && !refundAmt.equals("")) {
							RefundAmt = Double.parseDouble(refundAmt) + RefundAmt;
						}
						if (netAmt != null && !netAmt.equals("")) {
							NetAmt = Double.parseDouble(netAmt) + NetAmt;
						}

						HSSFRow row13 = sheet1.createRow(lastRow++);
						row13.setHeightInPoints(30);
						

						HSSFCell cell154 = row13.createCell(0);
						cell154.setCellValue(new HSSFRichTextString(sNo.toString()));
						

						HSSFCell cell155 = row13.createCell(1);
						cell155.setCellValue(new HSSFRichTextString(patientId.toString()));
						

						HSSFCell cell156 = row13.createCell(2);
						cell156.setCellValue(new HSSFRichTextString(episodeId.toString()));

						HSSFCell cell157 = row13.createCell(3);
						cell157.setCellValue(new HSSFRichTextString(patientName.toString()));

						HSSFCell cell158 = row13.createCell(4);
						cell158.setCellValue(new HSSFRichTextString(doctorId.toString()));

						HSSFCell cell159 = row13.createCell(5);
						cell159.setCellValue(new HSSFRichTextString(doctorName.toString()));

						HSSFCell cell160 = row13.createCell(6);
						cell160.setCellValue(new HSSFRichTextString(billId.toString()));

						HSSFCell cell161 = row13.createCell(7);
						cell161.setCellValue(new HSSFRichTextString(laboratoryAmt.toString()));

						HSSFCell cell162 = row13.createCell(8);
						cell162.setCellValue(new HSSFRichTextString(consultationAmt.toString()));

						HSSFCell cell163 = row13.createCell(9);
						cell163.setCellValue(new HSSFRichTextString(patientRoomsAmt.toString()));

						HSSFCell cell164 = row13.createCell(10);
						cell164.setCellValue(new HSSFRichTextString(radiologyAmt.toString()));

						HSSFCell cell165 = row13.createCell(11);
						cell165.setCellValue(new HSSFRichTextString(cardialogyAmt.toString()));

						HSSFCell cell166 = row13.createCell(12);
						cell166.setCellValue(new HSSFRichTextString(medicalCapitalsAmt.toString()));

						HSSFCell cell167 = row13.createCell(13);
						cell167.setCellValue(new HSSFRichTextString(pharmacyAmt.toString()));

						HSSFCell cell168 = row13.createCell(14);
						cell168.setCellValue(new HSSFRichTextString(commonServicesAmt.toString()));

						HSSFCell cell169 = row13.createCell(15);
						cell169.setCellValue(new HSSFRichTextString(neuroSciencesAmt.toString()));

						HSSFCell cell170 = row13.createCell(16);
						cell170.setCellValue(new HSSFRichTextString(othersAmt.toString()));

						HSSFCell cell171 = row13.createCell(17);
						cell171.setCellValue(new HSSFRichTextString(billAmt.toString()));

						HSSFCell cell172 = row13.createCell(18);
						cell172.setCellValue(new HSSFRichTextString(discountAmt.toString()));

						HSSFCell cell173 = row13.createCell(19);
						cell173.setCellValue(new HSSFRichTextString(refundAmt.toString()));

						HSSFCell cell174 = row13.createCell(20);
						cell174.setCellValue(new HSSFRichTextString(netAmt.toString()));
					}
				} else {
					HSSFRow row4 = sheet1.createRow(4);
					row3.setHeightInPoints(30);
					row3.setRowStyle(cellStyle2);

					HSSFCell cell41 = row4.createCell(6);
					cell41.setCellValue(new HSSFRichTextString("No       Data       Available"));
					cell41.setCellStyle(cellStyle2);
				}

				HSSFCellStyle style22 = workbook2.createCellStyle();
				Font fon22t = workbook2.createFont();
				fon22t.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style22.setFont(font);
				style22.setWrapText(false);

				HSSFCellStyle cellStyle22 = workbook2.createCellStyle();
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBottomBorderColor(IndexedColors.BLACK.getIndex());

				HSSFFont hSSFFont22 = workbook2.createFont();
				hSSFFont22.setFontName(HSSFFont.FONT_ARIAL);
				
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle22.setFont(hSSFFont2);
				cellStyle22.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				
				
				cellStyle22.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFRow row5 = sheet1.createRow(lastRow + 1);
				
				row5.setRowStyle(cellStyle2);
				HSSFCell cell157 = row5.createCell(6);
				cell157.setCellValue(new HSSFRichTextString("GrandTotal"));
				cell157.setCellStyle(cellStyle2);

				HSSFCell cell158 = row5.createCell(7);
				cell158.setCellValue(new HSSFRichTextString(String.valueOf(df.format(LaboratoryAmt))));
				cell158.setCellStyle(cellStyle2);

				HSSFCell cell159 = row5.createCell(8);
				cell159.setCellValue(new HSSFRichTextString(String.valueOf(df.format(ConsultationAmt))));
				cell159.setCellStyle(cellStyle2);

				HSSFCell cell160 = row5.createCell(9);
				cell160.setCellValue(new HSSFRichTextString(String.valueOf(df.format(PatientRoomsAmt))));
				cell160.setCellStyle(cellStyle2);

				HSSFCell cell161 = row5.createCell(10);
				cell161.setCellValue(new HSSFRichTextString(String.valueOf(df.format(RadiologyAmt))));
				cell161.setCellStyle(cellStyle2);

				HSSFCell cell162 = row5.createCell(11);
				cell162.setCellValue(new HSSFRichTextString(String.valueOf(df.format(CardialogyAmt))));
				cell162.setCellStyle(cellStyle2);

				HSSFCell cell163 = row5.createCell(12);
				cell163.setCellValue(new HSSFRichTextString(String.valueOf(df.format(MedicalCapitalsAmt))));
				cell163.setCellStyle(cellStyle2);

				HSSFCell cell164 = row5.createCell(13);
				cell164.setCellValue(new HSSFRichTextString(String.valueOf(df.format(PharmacyAmt))));
				cell164.setCellStyle(cellStyle2);

				HSSFCell cell165 = row5.createCell(14);
				cell165.setCellValue(new HSSFRichTextString(String.valueOf(df.format(CommonServicesAmt))));
				cell165.setCellStyle(cellStyle2);

				HSSFCell cell166 = row5.createCell(15);
				cell166.setCellValue(new HSSFRichTextString(String.valueOf(df.format(NeuroSciencesAmt))));
				cell166.setCellStyle(cellStyle2);

				HSSFCell cell167 = row5.createCell(16);
				cell167.setCellValue(new HSSFRichTextString(String.valueOf(df.format(OthersAmt))));
				cell167.setCellStyle(cellStyle2);

				HSSFCell cell168 = row5.createCell(17);
				cell168.setCellValue(new HSSFRichTextString(String.valueOf(df.format(BillAmt))));
				cell168.setCellStyle(cellStyle2);

				HSSFCell cell169 = row5.createCell(18);
				cell169.setCellValue(new HSSFRichTextString(String.valueOf(df.format(DiscountAmt))));
				cell169.setCellStyle(cellStyle2);

				HSSFCell cell170 = row5.createCell(19);
				cell170.setCellValue(new HSSFRichTextString(String.valueOf(df.format(RefundAmt))));
				cell170.setCellStyle(cellStyle2);

				HSSFCell cell171 = row5.createCell(20);
				cell171.setCellValue(new HSSFRichTextString(String.valueOf(df.format(NetAmt))));
				cell171.setCellStyle(cellStyle2);
			} catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return workbook2;
		}

		
		public Workbook generateopdRetailReturnsDrugReportExcel(ArrayList list,HttpServletRequest request) {
			try {
				

				String patientId 							= "";
				String patientName 							= "";
				String billNo 								= "";
				String totalAmount 							= "";
				String reason 								= "";
				String date 								= "";
				String userName 							= "";

				double TotalAmount 							= 0.00;
				DecimalFormat df 							= new DecimalFormat("#0.00");
				String fromDate1 							= "";
				String toDate1 								= "";
				if (request.getParameter("fromDate") != null) {
					fromDate1 = request.getParameter("fromDate");
				}
				if (request.getParameter("toDate") != null) {
					toDate1 = request.getParameter("toDate");
				}
				
				String header = "Opd Retail Returns Drug Report ";

				HSSFSheet sheet1 = workbook2.createSheet("generateopdRetailReturnsDrugReportExcel");
				
				sheet1.setColumnWidth(1, 3000);
				sheet1.setColumnWidth(2, 5000);
				sheet1.setColumnWidth(3, 5000);
				sheet1.setColumnWidth(4, 5000);
				sheet1.setColumnWidth(5, 5000);
				sheet1.setColumnWidth(6, 5000);
				sheet1.setColumnWidth(7, 5000);

				HSSFRow row1 = sheet1.createRow(1);
				HSSFCell cell1 = row1.createCell(4);
				cell1.setCellValue(new HSSFRichTextString(header));
				HSSFCellStyle cellStyle = workbook2.createCellStyle();
				HSSFFont hSSFFont = workbook2.createFont();
				hSSFFont.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont.setColor(HSSFColor.BLACK.index);
				cellStyle.setFont(hSSFFont);
				cell1.setCellStyle(cellStyle);
				// Style for row12
				HSSFCellStyle cellStyle2 = workbook2.createCellStyle();
				cellStyle2.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setBottomBorderColor(IndexedColors.BLACK.getIndex());//
				HSSFFont hSSFFont2 = workbook2.createFont();
				hSSFFont2.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont2.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle2.setFont(hSSFFont2);
				cellStyle2.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFCellStyle style = workbook2.createCellStyle();
				Font font = workbook2.createFont();
				font.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style.setFont(font);

				HSSFRow row2 = sheet1.createRow(2);
				row2.setHeightInPoints(40);

				row2.setRowStyle(cellStyle2);
				HSSFCell cell10 = row2.createCell(3);
				cell10.setCellValue(new HSSFRichTextString("From Date"));
				cell10.setCellStyle(cellStyle2);

				HSSFCell cell11 = row2.createCell(4);
				cell11.setCellValue(new HSSFRichTextString(fromDate1.toString()));
				cell11.setCellStyle(cellStyle2);

				HSSFCell cell12 = row2.createCell(5);
				cell12.setCellValue(new HSSFRichTextString("To Date"));
				cell12.setCellStyle(cellStyle2);

				HSSFCell cell13 = row2.createCell(6);
				cell13.setCellValue(new HSSFRichTextString(toDate1.toString()));
				cell13.setCellStyle(cellStyle2);

				HSSFRow row3 = sheet1.createRow(3);
				row3.setHeightInPoints(30);
				row3.setRowStyle(cellStyle2);

				HSSFCell cell20 = row3.createCell(0);
				cell20.setCellValue(new HSSFRichTextString("S.No"));
				cell20.setCellStyle(cellStyle2);

				HSSFCell cell21 = row3.createCell(1);
				cell21.setCellValue(new HSSFRichTextString("Patient ID"));
				cell21.setCellStyle(cellStyle2);

				HSSFCell cell22 = row3.createCell(2);
				cell22.setCellValue(new HSSFRichTextString("Patient Name"));
				cell22.setCellStyle(cellStyle2);

				HSSFCell cell23 = row3.createCell(3);
				cell23.setCellValue(new HSSFRichTextString("Bill No"));
				cell23.setCellStyle(cellStyle2);

				HSSFCell cell24 = row3.createCell(4);
				cell24.setCellValue(new HSSFRichTextString("Total Amount(Rs.)"));
				cell24.setCellStyle(cellStyle2);

				HSSFCell cell25 = row3.createCell(5);
				cell25.setCellValue(new HSSFRichTextString("Reason"));
				cell25.setCellStyle(cellStyle2);

				HSSFCell cell26 = row3.createCell(6);
				cell26.setCellValue(new HSSFRichTextString("Date"));
				cell26.setCellStyle(cellStyle2);

				HSSFCell cell27 = row3.createCell(7);
				cell27.setCellValue(new HSSFRichTextString("User Name"));
				cell27.setCellStyle(cellStyle2);

				HSSFCellStyle styleBed = workbook2.createCellStyle();
				HSSFFont styleBedFont = workbook2.createFont();
				styleBedFont.setFontName(HSSFFont.FONT_ARIAL);
				styleBedFont.setFontHeightInPoints((short) 12);
				styleBedFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				styleBedFont.setColor(HSSFColor.BLACK.index);
				styleBed.setFont(styleBedFont);

				int lastRow = sheet1.getLastRowNum() + 1;
				Integer sNo = 0;

				Iterator itr = list.iterator();

				if (list != null && list.size() > 0) {

					
					while (itr.hasNext()) {
						sNo = sNo + 1;
						Object obj[] = (Object[]) itr.next();

						if (obj != null) {
							if (obj.length > 1 && obj[0] != null) {
								patientId = obj[0].toString();
							}
							if (obj.length > 1 && obj[1] != null) {
								patientName = obj[1].toString();
							}
							if (obj.length > 2 && obj[2] != null) {
								patientName = patientName + " " + (String) obj[2];
							}

							if (obj.length > 3 && obj[3] != null) {
								billNo = obj[3].toString();
							}

							if (obj.length > 4 && obj[4] != null) {
								totalAmount = obj[4].toString();
							}
							if (obj.length > 5 && obj[5] != null) {
								reason = obj[5].toString();
							}
							if (obj.length > 6 && obj[6] != null) {
								date = obj[6].toString();
							}

							if (obj.length > 7 && obj[7] != null) {
								userName = obj[7].toString();
							}
						}
						if (totalAmount != null && !totalAmount.equals("")) {
							TotalAmount = Double.parseDouble(totalAmount)+ TotalAmount;
						}
						HSSFRow row13 = sheet1.createRow(lastRow++);
						row13.setHeightInPoints(30);
						

						HSSFCell cell154 = row13.createCell(0);
						cell154.setCellValue(new HSSFRichTextString(sNo.toString()));

						HSSFCell cell155 = row13.createCell(1);
						cell155.setCellValue(new HSSFRichTextString(patientId.toString()));

						HSSFCell cell156 = row13.createCell(2);
						cell156.setCellValue(new HSSFRichTextString(patientName.toString()));

						HSSFCell cell157 = row13.createCell(3);
						cell157.setCellValue(new HSSFRichTextString(billNo.toString()));

						HSSFCell cell158 = row13.createCell(4);
						cell158.setCellValue(new HSSFRichTextString(totalAmount.toString()));

						HSSFCell cell159 = row13.createCell(5);
						cell159.setCellValue(new HSSFRichTextString(reason.toString()));

						HSSFCell cell160 = row13.createCell(6);
						cell160.setCellValue(new HSSFRichTextString(date.toString()));

						HSSFCell cell161 = row13.createCell(7);
						cell161.setCellValue(new HSSFRichTextString(userName.toString()));

					}
				} else {
					HSSFRow row4 = sheet1.createRow(4);
					row3.setHeightInPoints(30);
					row3.setRowStyle(cellStyle2);

					HSSFCell cell28 = row4.createCell(6);
					cell28.setCellValue(new HSSFRichTextString("No       Data       Available"));
					cell28.setCellStyle(cellStyle2);
				}

				HSSFCellStyle style22 = workbook2.createCellStyle();
				Font fon22t = workbook2.createFont();
				fon22t.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style22.setFont(font);
				style22.setWrapText(false);

				HSSFCellStyle cellStyle22 = workbook2.createCellStyle();
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBottomBorderColor(IndexedColors.BLACK.getIndex());

				HSSFFont hSSFFont22 = workbook2.createFont();
				hSSFFont22.setFontName(HSSFFont.FONT_ARIAL);
				
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle22.setFont(hSSFFont2);
				cellStyle22.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				
				
				cellStyle22.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFRow row35 = sheet1.createRow(lastRow + 1);
				
				row35.setRowStyle(cellStyle2);
				HSSFCell cell157 = row35.createCell(3);
				cell157.setCellValue(new HSSFRichTextString("TotalAmount"));
				cell157.setCellStyle(cellStyle2);
				HSSFCell cell158 = row35.createCell(4);
				cell158.setCellValue(new HSSFRichTextString(String.valueOf(df.format(TotalAmount))));
				cell158.setCellStyle(cellStyle2);
			} catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return workbook2;
		}

		public Workbook generateipdRetailReturnsDrugReportExcel(ArrayList list,HttpServletRequest request) {
			try {
				

				String patientId 							= "";
				String patientName 							= "";
				String materialDescription 					= "";
				String nursingStation 						= "";
				String floor 								= "";
				String returnQuantity 						= "";
				String totalAmount 							= "";
				String returnDateTime 						= "";

				double TotalAmount 							= 0.00;
				DecimalFormat df     	                    = 	new DecimalFormat("#0.00");
				String fromDate1 							= "";
				String toDate1 								= "";
				if (request.getParameter("fromDate") != null) {
					fromDate1 = request.getParameter("fromDate");
				}
				if (request.getParameter("toDate") != null) {
					toDate1 = request.getParameter("toDate");
				}
				

				String header = "Ipd Returns Drug Report ";

				HSSFSheet sheet1 = workbook2.createSheet("generateipdRetailReturnsDrugReportExcel");
				
				sheet1.setColumnWidth(1, 3000);
				sheet1.setColumnWidth(2, 5000);
				sheet1.setColumnWidth(3, 5000);
				sheet1.setColumnWidth(4, 5000);
				sheet1.setColumnWidth(5, 5000);
				sheet1.setColumnWidth(6, 5000);
				sheet1.setColumnWidth(7, 5000);
				sheet1.setColumnWidth(8, 5000);
				sheet1.setColumnWidth(9, 5000);

				HSSFRow row1 = sheet1.createRow(1);
				HSSFCell cell1 = row1.createCell(4);
				cell1.setCellValue(new HSSFRichTextString(header));
				HSSFCellStyle cellStyle = workbook2.createCellStyle();
				HSSFFont hSSFFont = workbook2.createFont();
				hSSFFont.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont.setColor(HSSFColor.BLACK.index);
				cellStyle.setFont(hSSFFont);
				cell1.setCellStyle(cellStyle);
				// Style for row12
				HSSFCellStyle cellStyle2 = workbook2.createCellStyle();
				cellStyle2.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setBottomBorderColor(IndexedColors.BLACK.getIndex());//
				HSSFFont hSSFFont2 = workbook2.createFont();
				hSSFFont2.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont2.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle2.setFont(hSSFFont2);
				cellStyle2.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFCellStyle style = workbook2.createCellStyle();
				Font font = workbook2.createFont();
				font.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style.setFont(font);

				HSSFRow row2 = sheet1.createRow(2);
				row2.setHeightInPoints(40);

				row2.setRowStyle(cellStyle2);
				HSSFCell cell10 = row2.createCell(3);
				cell10.setCellValue(new HSSFRichTextString("From Date"));
				cell10.setCellStyle(cellStyle2);

				HSSFCell cell11 = row2.createCell(4);
				cell11.setCellValue(new HSSFRichTextString(fromDate1.toString()));
				cell11.setCellStyle(cellStyle2);

				HSSFCell cell12 = row2.createCell(5);
				cell12.setCellValue(new HSSFRichTextString("To Date"));
				cell12.setCellStyle(cellStyle2);

				HSSFCell cell13 = row2.createCell(6);
				cell13.setCellValue(new HSSFRichTextString(toDate1.toString()));
				cell13.setCellStyle(cellStyle2);

				HSSFRow row3 = sheet1.createRow(3);
				row3.setHeightInPoints(30);
				row3.setRowStyle(cellStyle2);

				HSSFCell cell20 = row3.createCell(0);
				cell20.setCellValue(new HSSFRichTextString("S.No"));
				cell20.setCellStyle(cellStyle2);

				HSSFCell cell21 = row3.createCell(1);
				cell21.setCellValue(new HSSFRichTextString("Patient ID"));
				cell21.setCellStyle(cellStyle2);

				HSSFCell cell22 = row3.createCell(2);
				cell22.setCellValue(new HSSFRichTextString("Patient Name"));
				cell22.setCellStyle(cellStyle2);

				HSSFCell cell23 = row3.createCell(3);
				cell23.setCellValue(new HSSFRichTextString("Material Description "));
				cell23.setCellStyle(cellStyle2);

				HSSFCell cell24 = row3.createCell(4);
				cell24.setCellValue(new HSSFRichTextString("Nursing Station(code)"));
				cell24.setCellStyle(cellStyle2);

				HSSFCell cell25 = row3.createCell(5);
				cell25.setCellValue(new HSSFRichTextString("Floor"));
				cell25.setCellStyle(cellStyle2);

				HSSFCell cell26 = row3.createCell(6);
				cell26.setCellValue(new HSSFRichTextString("Return Quantity"));
				cell26.setCellStyle(cellStyle2);

				HSSFCell cell27 = row3.createCell(7);
				cell27.setCellValue(new HSSFRichTextString("Total Amount(Rs.)"));
				cell27.setCellStyle(cellStyle2);

				HSSFCell cell28 = row3.createCell(8);
				cell28.setCellValue(new HSSFRichTextString("Return Date&Time"));
				cell28.setCellStyle(cellStyle2);

				HSSFCellStyle styleBed = workbook2.createCellStyle();
				HSSFFont styleBedFont = workbook2.createFont();
				styleBedFont.setFontName(HSSFFont.FONT_ARIAL);
				styleBedFont.setFontHeightInPoints((short) 12);
				styleBedFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				styleBedFont.setColor(HSSFColor.BLACK.index);
				styleBed.setFont(styleBedFont);

				int lastRow = sheet1.getLastRowNum() + 1;
				Integer sNo = 0;

				Iterator itr = list.iterator();

				if (list != null && list.size() > 0) {

					
					while (itr.hasNext()) {
						sNo = sNo + 1;
						Object obj[] = (Object[]) itr.next();

						if (obj != null) {
							if (obj.length > 1 && obj[0] != null) {
								patientId = obj[0].toString();
							}
							if (obj.length > 1 && obj[1] != null) {
								patientName = obj[1].toString();
							}
							if (obj.length > 2 && obj[2] != null) {
								patientName = patientName + " " + (String) obj[2];
							}

							if (obj.length > 3 && obj[3] != null) {
								materialDescription = obj[3].toString();
							}

							if (obj.length > 4 && obj[4] != null) {
								nursingStation = obj[4].toString();
							}
							if (obj.length > 5 && obj[5] != null) {
								floor = obj[5].toString();
							}
							if (obj.length > 6 && obj[6] != null) {
								returnQuantity = obj[6].toString();
							}

							if (obj.length > 7 && obj[7] != null) {
								totalAmount = obj[7].toString();
							}

							if (obj.length > 8 && obj[8] != null) {
								returnDateTime = obj[8].toString();
							}
						}
						if (totalAmount != null && !totalAmount.equals("")) {
							TotalAmount = Double.parseDouble(totalAmount)+ TotalAmount;
						}
						HSSFRow row13 = sheet1.createRow(lastRow++);
						row13.setHeightInPoints(30);
						

						HSSFCell cell154 = row13.createCell(0);
						cell154.setCellValue(new HSSFRichTextString(sNo.toString()));

						HSSFCell cell155 = row13.createCell(1);
						cell155.setCellValue(new HSSFRichTextString(patientId.toString()));

						HSSFCell cell156 = row13.createCell(2);
						cell156.setCellValue(new HSSFRichTextString(patientName.toString()));

						HSSFCell cell157 = row13.createCell(3);
						cell157.setCellValue(new HSSFRichTextString(materialDescription.toString()));

						HSSFCell cell158 = row13.createCell(4);
						cell158.setCellValue(new HSSFRichTextString(nursingStation.toString()));

						HSSFCell cell159 = row13.createCell(5);
						cell159.setCellValue(new HSSFRichTextString(floor.toString()));

						HSSFCell cell160 = row13.createCell(6);
						cell160.setCellValue(new HSSFRichTextString(returnQuantity.toString()));

						HSSFCell cell161 = row13.createCell(7);
						cell161.setCellValue(new HSSFRichTextString(totalAmount.toString()));

						HSSFCell cell162 = row13.createCell(8);
						cell162.setCellValue(new HSSFRichTextString(returnDateTime.toString()));

					}
				} else {
					HSSFRow row4 = sheet1.createRow(4);
					row3.setHeightInPoints(30);
					row3.setRowStyle(cellStyle2);

					HSSFCell cell29 = row4.createCell(6);
					cell29.setCellValue(new HSSFRichTextString("No       Data       Available"));
					cell29.setCellStyle(cellStyle2);
				}
				HSSFCellStyle style22 = workbook2.createCellStyle();
				Font fon22t = workbook2.createFont();
				fon22t.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style22.setFont(font);
				style22.setWrapText(false);

				HSSFCellStyle cellStyle22 = workbook2.createCellStyle();
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBottomBorderColor(IndexedColors.BLACK.getIndex());

				HSSFFont hSSFFont22 = workbook2.createFont();
				hSSFFont22.setFontName(HSSFFont.FONT_ARIAL);
				
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle22.setFont(hSSFFont2);
				cellStyle22.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				
				
				cellStyle22.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFRow row35 = sheet1.createRow(lastRow + 1);
				
				row35.setRowStyle(cellStyle2);
				HSSFCell cell157 = row35.createCell(6);
				cell157.setCellValue(new HSSFRichTextString("TotalAmount"));
				cell157.setCellStyle(cellStyle2);
				
				HSSFCell cell158 = row35.createCell(7);
				cell158.setCellValue(new HSSFRichTextString(String.valueOf(df.format(TotalAmount))));
				cell158.setCellStyle(cellStyle2);
			} catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return workbook2;
		}

		public Workbook generateNonMovableStockReportExcel(ArrayList list,HttpServletRequest request) {
			try {
				

				String materialId 							= "";
				String materialName 						= "";
				String moleculeDesc 						= "";
				String batchNo 								= "";
				String expDate 								= "";
				String quantity 							= "";
				String mrp 									= "";
				String total 								= "";
				String generatedDate 						= "";
				String generatedBy 							= "";
				String grnStoreId	 						= "";
				String storeDesc 							= "";
				String fromDate1 							= "";
				String toDate1 								= "";

				if (request.getParameter("fromDate") != null) {
					fromDate1 = request.getParameter("fromDate");
				}
				if (request.getParameter("toDate") != null) {
					toDate1 = request.getParameter("toDate");
				}
				
				if (request.getParameter("grnStoreId") != null&& !request.getParameter("grnStoreId").equals("")) {
					grnStoreId = request.getParameter("grnStoreId");
					storeDesc = util.getSingleColumnFromTblWithTwoConditions("storeDesc", "MasterStoreTbl ", "storeId", grnStoreId,"", "");
				}

				if (request.getParameter("nDays") != null&& !request.getParameter("nDays").equals("")) {
					nDaysId = request.getParameter("nDays");
				}

				String header 							= "Non Movable Stock Report ";

				HSSFSheet sheet1 = workbook2.createSheet("generateNonMovableStockReportExcel");
				
				sheet1.setColumnWidth(1, 3000);
				sheet1.setColumnWidth(2, 5000);
				sheet1.setColumnWidth(3, 5000);
				sheet1.setColumnWidth(4, 5000);
				sheet1.setColumnWidth(5, 5000);
				sheet1.setColumnWidth(6, 5000);
				sheet1.setColumnWidth(7, 5000);
				sheet1.setColumnWidth(8, 5000);
				sheet1.setColumnWidth(9, 5000);
				sheet1.setColumnWidth(10, 5000);
				sheet1.setColumnWidth(11, 5000);
				sheet1.setColumnWidth(12, 5000);
				sheet1.setColumnWidth(13, 5000);

				HSSFRow row1 = sheet1.createRow(1);
				HSSFCell cell1 = row1.createCell(4);
				cell1.setCellValue(new HSSFRichTextString(header));
				HSSFCellStyle cellStyle = workbook2.createCellStyle();
				HSSFFont hSSFFont = workbook2.createFont();
				hSSFFont.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont.setColor(HSSFColor.BLACK.index);
				cellStyle.setFont(hSSFFont);
				cell1.setCellStyle(cellStyle);
				// Style for row12
				HSSFCellStyle cellStyle2 = workbook2.createCellStyle();
				cellStyle2.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setBottomBorderColor(IndexedColors.BLACK.getIndex());//
				HSSFFont hSSFFont2 = workbook2.createFont();
				hSSFFont2.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont2.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle2.setFont(hSSFFont2);
				cellStyle2.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFCellStyle style = workbook2.createCellStyle();
				Font font = workbook2.createFont();
				font.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style.setFont(font);

				HSSFRow row2 = sheet1.createRow(2);
				row2.setHeightInPoints(40);

				row2.setRowStyle(cellStyle2);
				HSSFCell cell10 = row2.createCell(3);
				cell10.setCellValue(new HSSFRichTextString("From Date"));
				cell10.setCellStyle(cellStyle2);

				HSSFCell cell11 = row2.createCell(4);
				cell11.setCellValue(new HSSFRichTextString(fromDate1.toString()));
				cell11.setCellStyle(cellStyle2);

				HSSFCell cell12 = row2.createCell(5);
				cell12.setCellValue(new HSSFRichTextString("To Date"));
				cell12.setCellStyle(cellStyle2);

				HSSFCell cell13 = row2.createCell(6);
				cell13.setCellValue(new HSSFRichTextString(toDate1.toString()));
				cell13.setCellStyle(cellStyle2);

				HSSFCell cell16 = row2.createCell(9);
				cell16.setCellValue(new HSSFRichTextString("Storage Location"));
				cell16.setCellStyle(cellStyle2);

				HSSFCell cell17 = row2.createCell(10);
				cell17.setCellValue(new HSSFRichTextString(storeDesc));
				cell17.setCellStyle(cellStyle2);

				HSSFCell cell18 = row2.createCell(11);
				cell18.setCellValue(new HSSFRichTextString("Noof days"));
				cell18.setCellStyle(cellStyle2);

				HSSFCell cell19 = row2.createCell(12);
				cell19.setCellValue(new HSSFRichTextString(nDaysId.toString()));
				cell19.setCellStyle(cellStyle2);

				HSSFRow row3 = sheet1.createRow(3);
				row3.setHeightInPoints(30);
				row3.setRowStyle(cellStyle2);

				HSSFCell cell20 = row3.createCell(0);
				cell20.setCellValue(new HSSFRichTextString("S.No"));
				cell20.setCellStyle(cellStyle2);

				HSSFCell cell21 = row3.createCell(1);
				cell21.setCellValue(new HSSFRichTextString("Material Id"));
				cell21.setCellStyle(cellStyle2);

				HSSFCell cell22 = row3.createCell(2);
				cell22.setCellValue(new HSSFRichTextString("Material Name"));
				cell22.setCellStyle(cellStyle2);

				HSSFCell cell23 = row3.createCell(3);
				cell23.setCellValue(new HSSFRichTextString("Molecule Desc"));
				cell23.setCellStyle(cellStyle2);

				HSSFCell cell24 = row3.createCell(4);
				cell24.setCellValue(new HSSFRichTextString("Batch No"));
				cell24.setCellStyle(cellStyle2);

				HSSFCell cell25 = row3.createCell(5);
				cell25.setCellValue(new HSSFRichTextString("Exp date"));
				cell25.setCellStyle(cellStyle2);

				HSSFCell cell26 = row3.createCell(6);
				cell26.setCellValue(new HSSFRichTextString("Quantity"));
				cell26.setCellStyle(cellStyle2);

				HSSFCell cell27 = row3.createCell(7);
				cell27.setCellValue(new HSSFRichTextString("MRP"));
				cell27.setCellStyle(cellStyle2);

				HSSFCell cell28 = row3.createCell(8);
				cell28.setCellValue(new HSSFRichTextString("Store Desc"));
				cell28.setCellStyle(cellStyle2);

				HSSFCell cell29 = row3.createCell(9);
				cell29.setCellValue(new HSSFRichTextString("Total"));
				cell29.setCellStyle(cellStyle2);

				HSSFCell cell30 = row3.createCell(10);
				cell30.setCellValue(new HSSFRichTextString("Generated Date"));
				cell30.setCellStyle(cellStyle2);

				HSSFCell cell31 = row3.createCell(11);
				cell31.setCellValue(new HSSFRichTextString("Generated  By"));
				cell31.setCellStyle(cellStyle2);

				HSSFCellStyle styleBed = workbook2.createCellStyle();
				HSSFFont styleBedFont = workbook2.createFont();
				styleBedFont.setFontName(HSSFFont.FONT_ARIAL);
				styleBedFont.setFontHeightInPoints((short) 12);
				styleBedFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				styleBedFont.setColor(HSSFColor.BLACK.index);
				styleBed.setFont(styleBedFont);

				int lastRow = sheet1.getLastRowNum() + 1;
				Integer sNo=0;
				

				if (list != null && list.size() > 0) {
					for (int i = 0; i < list.size(); i++) {
						sNo = sNo+1;
						Object[] obj = (Object[]) list.get(i);
						i = i + 1;

						if (obj != null) {
							if (obj.length > 1 && obj[0] != null) {
								materialId = obj[0].toString();
							}
							if (obj.length > 1 && obj[1] != null) {
								materialName = obj[1].toString();
							}
							if (obj.length > 2 && obj[2] != null) {
								moleculeDesc = obj[2].toString();
							}

							if (obj.length > 3 && obj[3] != null) {
								batchNo = obj[3].toString();
							}
							if (obj.length > 4 && obj[4] != null) {
								expDate = obj[4].toString();
							}
							if (obj.length > 5 && obj[5] != null) {
								quantity = obj[5].toString();
							}
							if (obj.length > 6 && obj[6] != null) {
								mrp = obj[6].toString();

							}
							if (obj.length > 7 && obj[7] != null) {
								storeDesc = obj[7].toString();
							}
							if (obj.length > 8 && obj[8] != null) {
								total = obj[8].toString();
							}
							if (obj.length > 9 && obj[9] != null) {
								generatedDate = obj[9].toString();
							}
							if (obj.length > 10 && obj[10] != null) {
								generatedBy = obj[10].toString();
							}

						}

						HSSFRow row13 = sheet1.createRow(lastRow++);
						row13.setHeightInPoints(30);
						

						HSSFCell cell154 = row13.createCell(0);
						cell154.setCellValue(new HSSFRichTextString(sNo.toString()));
						

						HSSFCell cell155 = row13.createCell(1);
						cell155.setCellValue(new HSSFRichTextString(materialId.toString()));
						

						HSSFCell cell156 = row13.createCell(2);
						cell156.setCellValue(new HSSFRichTextString(materialName.toString()));

						HSSFCell cell157 = row13.createCell(3);
						cell157.setCellValue(new HSSFRichTextString(moleculeDesc.toString()));

						HSSFCell cell158 = row13.createCell(4);
						cell158.setCellValue(new HSSFRichTextString(batchNo.toString()));

						HSSFCell cell159 = row13.createCell(5);
						cell159.setCellValue(new HSSFRichTextString(expDate.toString()));

						HSSFCell cell160 = row13.createCell(6);
						cell160.setCellValue(new HSSFRichTextString(quantity.toString()));

						HSSFCell cell161 = row13.createCell(7);
						cell161.setCellValue(new HSSFRichTextString(mrp.toString()));

						HSSFCell cell162 = row13.createCell(8);
						cell162.setCellValue(new HSSFRichTextString(storeDesc.toString()));

						HSSFCell cell163 = row13.createCell(9);
						cell163.setCellValue(new HSSFRichTextString(total.toString()));

						HSSFCell cell164 = row13.createCell(10);
						cell164.setCellValue(new HSSFRichTextString(generatedDate.toString()));

						HSSFCell cell165 = row13.createCell(11);
						cell165.setCellValue(new HSSFRichTextString(generatedBy.toString()));
					}
				} else {
					HSSFRow row4 = sheet1.createRow(4);
					row3.setHeightInPoints(30);
					row3.setRowStyle(cellStyle2);

					HSSFCell cell32 = row4.createCell(6);
					cell32.setCellValue(new HSSFRichTextString("No       Data       Available"));
					cell32.setCellStyle(cellStyle2);
				}

				HSSFCellStyle style22 = workbook2.createCellStyle();
				Font fon22t = workbook2.createFont();
				fon22t.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style22.setFont(font);
				style22.setWrapText(false);

				HSSFCellStyle cellStyle22 = workbook2.createCellStyle();
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBottomBorderColor(IndexedColors.BLACK.getIndex());

				HSSFFont hSSFFont22 = workbook2.createFont();
				hSSFFont22.setFontName(HSSFFont.FONT_ARIAL);
				
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle22.setFont(hSSFFont2);
				cellStyle22.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				
				
				cellStyle22.setTopBorderColor(IndexedColors.BLACK.getIndex());

			} catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return workbook2;

		}

		public HSSFWorkbook generateluxuryTaxReportExcel(ArrayList list,HttpServletRequest request) {
			try {
				
				String patientId 							= "";
				String patientName 							= "";
				String episodeId 							= "";
				String bedCategory 							= "";
				String conformQty 							= "";
				String servicePrice 						= "";
				String luxuryTaxAmt 						= "";
				String serviceAllas 						= "";
				String generatedBy 							= "";
				String generatedDate 						= "";
				double LuxuryTaxAmt 						= 0.00;
				String fromDate1 							= "";
				String toDate1 								= "";
				if (request.getParameter("fromDate") != null) {
					fromDate1 = request.getParameter("fromDate");
				}
				if (request.getParameter("toDate") != null) {
					toDate1 = request.getParameter("toDate");
				}
				
				String header 							= "Luxury Tax Report";

				HSSFSheet sheet1 = workbook2.createSheet("generateluxuryTaxReportExcel");

				sheet1.setColumnWidth(1, 3000);
				sheet1.setColumnWidth(2, 5000);
				sheet1.setColumnWidth(3, 5000);
				sheet1.setColumnWidth(4, 5000);
				sheet1.setColumnWidth(5, 5000);
				sheet1.setColumnWidth(6, 5000);
				sheet1.setColumnWidth(7, 5000);
				sheet1.setColumnWidth(8, 5000);
				sheet1.setColumnWidth(9, 5000);
				sheet1.setColumnWidth(10, 5000);
				sheet1.setColumnWidth(11, 5000);

				HSSFRow row1 = sheet1.createRow(1);
				HSSFCell cell1 = row1.createCell(4);
				cell1.setCellValue(new HSSFRichTextString(header));
				HSSFCellStyle cellStyle = workbook2.createCellStyle();
				HSSFFont hSSFFont = workbook2.createFont();
				hSSFFont.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont.setColor(HSSFColor.BLACK.index);
				cellStyle.setFont(hSSFFont);
				cell1.setCellStyle(cellStyle);
				// Style for row12
				HSSFCellStyle cellStyle2 = workbook2.createCellStyle();
				cellStyle2.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setBottomBorderColor(IndexedColors.BLACK.getIndex());//
				HSSFFont hSSFFont2 = workbook2.createFont();
				hSSFFont2.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont2.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle2.setFont(hSSFFont2);
				cellStyle2.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFCellStyle style = workbook2.createCellStyle();
				Font font = workbook2.createFont();
				font.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style.setFont(font);

				HSSFRow row2 = sheet1.createRow(2);
				row2.setHeightInPoints(40);

				row2.setRowStyle(cellStyle2);
				HSSFCell cell10 = row2.createCell(3);
				cell10.setCellValue(new HSSFRichTextString("From Date"));
				cell10.setCellStyle(cellStyle2);

				HSSFCell cell11 = row2.createCell(4);
				cell11.setCellValue(new HSSFRichTextString(fromDate1.toString()));
				cell11.setCellStyle(cellStyle2);

				HSSFCell cell12 = row2.createCell(5);
				cell12.setCellValue(new HSSFRichTextString("To Date"));
				cell12.setCellStyle(cellStyle2);

				HSSFCell cell13 = row2.createCell(6);
				cell13.setCellValue(new HSSFRichTextString(toDate1.toString()));
				cell13.setCellStyle(cellStyle2);

				HSSFRow row3 = sheet1.createRow(3);
				row3.setHeightInPoints(30);
				row3.setRowStyle(cellStyle2);

				HSSFCell cell20 = row3.createCell(0);
				cell20.setCellValue(new HSSFRichTextString("S.No"));
				cell20.setCellStyle(cellStyle2);

				HSSFCell cell21 = row3.createCell(1);
				cell21.setCellValue(new HSSFRichTextString("Patient Id"));
				cell21.setCellStyle(cellStyle2);

				HSSFCell cell22 = row3.createCell(2);
				cell22.setCellValue(new HSSFRichTextString("Patient Name"));
				cell22.setCellStyle(cellStyle2);

				HSSFCell cell23 = row3.createCell(3);
				cell23.setCellValue(new HSSFRichTextString("Episode Id"));
				cell23.setCellStyle(cellStyle2);

				HSSFCell cell24 = row3.createCell(4);
				cell24.setCellValue(new HSSFRichTextString("Bed Category"));
				cell24.setCellStyle(cellStyle2);

				HSSFCell cell25 = row3.createCell(5);
				cell25.setCellValue(new HSSFRichTextString("Conform Qty"));
				cell25.setCellStyle(cellStyle2);

				HSSFCell cell26 = row3.createCell(6);
				cell26.setCellValue(new HSSFRichTextString("Service Price"));
				cell26.setCellStyle(cellStyle2);

				HSSFCell cell27 = row3.createCell(7);
				cell27.setCellValue(new HSSFRichTextString("Luxury Tax Amt"));
				cell27.setCellStyle(cellStyle2);

				HSSFCell cell28 = row3.createCell(8);
				cell28.setCellValue(new HSSFRichTextString("Service Allas"));
				cell28.setCellStyle(cellStyle2);

				HSSFCell cell29 = row3.createCell(9);
				cell29.setCellValue(new HSSFRichTextString("Generated By"));
				cell29.setCellStyle(cellStyle2);

				HSSFCell cell30 = row3.createCell(10);
				cell30.setCellValue(new HSSFRichTextString("Generated Date"));
				cell30.setCellStyle(cellStyle2);

				HSSFCellStyle styleBed = workbook2.createCellStyle();
				HSSFFont styleBedFont = workbook2.createFont();
				styleBedFont.setFontName(HSSFFont.FONT_ARIAL);
				styleBedFont.setFontHeightInPoints((short) 12);
				styleBedFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				styleBedFont.setColor(HSSFColor.BLACK.index);
				styleBed.setFont(styleBedFont);

				int lastRow = sheet1.getLastRowNum() + 1;
				Integer sNo = 0;

				Iterator itr = list.iterator();

				if (list != null && list.size() > 0) {

					
					while (itr.hasNext()) {
						sNo = sNo + 1;
						Object obj[] = (Object[]) itr.next();

						if (obj != null) {
							if (obj.length > 1 && obj[0] != null) {
								patientId = obj[0].toString();
							}
							if (obj.length > 1 && obj[1] != null) {
								patientName = obj[1].toString() + " "+ obj[2].toString();
							} else {
								patientName = "";
							}
							if (obj.length > 3 && obj[3] != null) {
								episodeId = obj[3].toString();
							}

							if (obj.length > 4 && obj[4] != null) {
								bedCategory = obj[4].toString();
							}
							if (obj.length > 5 && obj[5] != null) {
								conformQty = obj[5].toString();
							}
							if (obj.length > 6 && obj[6] != null) {
								servicePrice = obj[6].toString();
							}

							if (obj.length > 7 && obj[7] != null) {
								luxuryTaxAmt = obj[7].toString();
							}

							if (obj.length > 8 && obj[8] != null) {
								serviceAllas = obj[8].toString();
							} else {
								serviceAllas = "";
							}
							if (obj.length > 9 && obj[9] != null) {
								generatedBy = obj[9].toString();
							}
							if (obj.length > 10 && obj[10] != null) {
								generatedDate = obj[10].toString();
							}
						}
						if (luxuryTaxAmt != null && !luxuryTaxAmt.equals("")) {
							LuxuryTaxAmt = Double.parseDouble(luxuryTaxAmt)+ LuxuryTaxAmt;
						}
						HSSFRow row13 = sheet1.createRow(lastRow++);
						row13.setHeightInPoints(30);
						

						HSSFCell cell154 = row13.createCell(0);
						cell154.setCellValue(new HSSFRichTextString(sNo.toString()));

						HSSFCell cell155 = row13.createCell(1);
						cell155.setCellValue(new HSSFRichTextString(patientId.toString()));

						HSSFCell cell156 = row13.createCell(2);
						cell156.setCellValue(new HSSFRichTextString(patientName.toString()));

						HSSFCell cell157 = row13.createCell(3);
						cell157.setCellValue(new HSSFRichTextString(episodeId.toString()));

						HSSFCell cell158 = row13.createCell(4);
						cell158.setCellValue(new HSSFRichTextString(bedCategory.toString()));

						HSSFCell cell159 = row13.createCell(5);
						cell159.setCellValue(new HSSFRichTextString(conformQty.toString()));

						HSSFCell cell160 = row13.createCell(6);
						cell160.setCellValue(new HSSFRichTextString(servicePrice.toString()));

						HSSFCell cell161 = row13.createCell(7);
						cell161.setCellValue(new HSSFRichTextString(luxuryTaxAmt.toString()));

						HSSFCell cell162 = row13.createCell(8);
						cell162.setCellValue(new HSSFRichTextString(serviceAllas.toString()));

						HSSFCell cell163 = row13.createCell(9);
						cell163.setCellValue(new HSSFRichTextString(generatedBy.toString()));

						HSSFCell cell164 = row13.createCell(10);
						cell164.setCellValue(new HSSFRichTextString(generatedDate.toString()));
					}
				} else {
					HSSFRow row4 = sheet1.createRow(4);
					row3.setHeightInPoints(30);
					row3.setRowStyle(cellStyle2);

					HSSFCell cell31 = row4.createCell(6);
					cell31.setCellValue(new HSSFRichTextString("No       Data       Available"));
					cell31.setCellStyle(cellStyle2);
				}

				HSSFCellStyle style22 = workbook2.createCellStyle();
				Font fon22t = workbook2.createFont();
				fon22t.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style22.setFont(font);
				style22.setWrapText(false);

				HSSFCellStyle cellStyle22 = workbook2.createCellStyle();
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBottomBorderColor(IndexedColors.BLACK.getIndex());

				HSSFFont hSSFFont22 = workbook2.createFont();
				hSSFFont22.setFontName(HSSFFont.FONT_ARIAL);
				
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle22.setFont(hSSFFont2);
				cellStyle22.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				
				
				cellStyle22.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFRow row35 = sheet1.createRow(lastRow + 1);
				
				row35.setRowStyle(cellStyle2);

				HSSFCell cell158 = row35.createCell(7);
				cell158.setCellValue(new HSSFRichTextString(String.valueOf(LuxuryTaxAmt)));
				cell158.setCellStyle(cellStyle2);
			} catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return workbook2;
		}

		public Workbook generateCanceledServiceReportExcel(ArrayList list,HttpServletRequest request) {
			try {
				

				String patientId 							= "";
				String patientName 							= "";
				String encounterId 							= "";
				String date 								= "";
				String contactNumber 						= "";
				String investigationGroup 					= "";
				String investigationsOrdered 				= "";
				String referralDoctor 						= "";
				String reasonForCancel 						= "";
				String userName 							= "";
				String cancelledDateTime 					= "";
				String cancelledBy 							= "";

				String fromDate1 							= "";
				String toDate1 								= "";
				
				if (request.getParameter("fromDate") != null) {
					fromDate1 = request.getParameter("fromDate");
				}
				if (request.getParameter("toDate") != null) {
					toDate1 = request.getParameter("toDate");
				}

				String header 							= "Canceled Service Report";

				HSSFSheet sheet1 = workbook2.createSheet("generateCanceledServiceReportExcel");

				sheet1.setColumnWidth(1, 3000);
				sheet1.setColumnWidth(2, 5000);
				sheet1.setColumnWidth(3, 5000);
				sheet1.setColumnWidth(4, 5000);
				sheet1.setColumnWidth(5, 5000);
				sheet1.setColumnWidth(6, 5000);
				sheet1.setColumnWidth(7, 5000);
				sheet1.setColumnWidth(8, 5000);
				sheet1.setColumnWidth(9, 5000);
				sheet1.setColumnWidth(10, 5000);
				sheet1.setColumnWidth(11, 5000);
				sheet1.setColumnWidth(12, 5000);
				sheet1.setColumnWidth(13, 5000);

				HSSFRow row1 = sheet1.createRow(1);
				HSSFCell cell1 = row1.createCell(4);
				cell1.setCellValue(new HSSFRichTextString(header));
				HSSFCellStyle cellStyle = workbook2.createCellStyle();
				HSSFFont hSSFFont = workbook2.createFont();
				hSSFFont.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont.setColor(HSSFColor.BLACK.index);
				cellStyle.setFont(hSSFFont);
				cell1.setCellStyle(cellStyle);
				// Style for row12
				HSSFCellStyle cellStyle2 = workbook2.createCellStyle();
				cellStyle2.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setBottomBorderColor(IndexedColors.BLACK.getIndex());//
				HSSFFont hSSFFont2 = workbook2.createFont();
				hSSFFont2.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont2.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle2.setFont(hSSFFont2);
				cellStyle2.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFCellStyle style = workbook2.createCellStyle();
				Font font = workbook2.createFont();
				font.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style.setFont(font);

				HSSFRow row2 = sheet1.createRow(2);
				row2.setHeightInPoints(40);

				row2.setRowStyle(cellStyle2);
				HSSFCell cell10 = row2.createCell(3);
				cell10.setCellValue(new HSSFRichTextString("From Date"));
				cell10.setCellStyle(cellStyle2);

				HSSFCell cell11 = row2.createCell(4);
				cell11.setCellValue(new HSSFRichTextString(fromDate1.toString()));
				cell11.setCellStyle(cellStyle2);

				HSSFCell cell12 = row2.createCell(5);
				cell12.setCellValue(new HSSFRichTextString("To Date"));
				cell12.setCellStyle(cellStyle2);

				HSSFCell cell13 = row2.createCell(6);
				cell13.setCellValue(new HSSFRichTextString(toDate1.toString()));
				cell13.setCellStyle(cellStyle2);

				HSSFRow row3 = sheet1.createRow(3);
				row3.setHeightInPoints(30);
				row3.setRowStyle(cellStyle2);

				HSSFCell cell20 = row3.createCell(0);
				cell20.setCellValue(new HSSFRichTextString("S.No"));
				cell20.setCellStyle(cellStyle2);

				HSSFCell cell21 = row3.createCell(1);
				cell21.setCellValue(new HSSFRichTextString("Patient Id"));
				cell21.setCellStyle(cellStyle2);

				HSSFCell cell22 = row3.createCell(2);
				cell22.setCellValue(new HSSFRichTextString("Patient Name"));
				cell22.setCellStyle(cellStyle2);

				HSSFCell cell23 = row3.createCell(3);
				cell23.setCellValue(new HSSFRichTextString("Encounter Id"));
				cell23.setCellStyle(cellStyle2);

				HSSFCell cell24 = row3.createCell(4);
				cell24.setCellValue(new HSSFRichTextString("Date"));
				cell24.setCellStyle(cellStyle2);

				HSSFCell cell25 = row3.createCell(5);
				cell25.setCellValue(new HSSFRichTextString("Contact Number"));
				cell25.setCellStyle(cellStyle2);

				HSSFCell cell26 = row3.createCell(6);
				cell26.setCellValue(new HSSFRichTextString("Investigation Group"));
				cell26.setCellStyle(cellStyle2);

				HSSFCell cell27 = row3.createCell(7);
				cell27.setCellValue(new HSSFRichTextString("Investigations Ordered"));
				cell27.setCellStyle(cellStyle2);

				HSSFCell cell28 = row3.createCell(8);
				cell28.setCellValue(new HSSFRichTextString("Referrall"));
				cell28.setCellStyle(cellStyle2);

				HSSFCell cell29 = row3.createCell(9);
				cell29.setCellValue(new HSSFRichTextString("Reason For Cancel"));
				cell29.setCellStyle(cellStyle2);

				HSSFCell cell30 = row3.createCell(10);
				cell30.setCellValue(new HSSFRichTextString("User Name"));
				cell30.setCellStyle(cellStyle2);

				HSSFCell cell31 = row3.createCell(11);
				cell31.setCellValue(new HSSFRichTextString("Cancelled Date&Time"));
				cell31.setCellStyle(cellStyle2);

				HSSFCell cell32 = row3.createCell(12);
				cell32.setCellValue(new HSSFRichTextString("Cancelled By"));
				cell32.setCellStyle(cellStyle2);

				HSSFCellStyle styleBed = workbook2.createCellStyle();
				HSSFFont styleBedFont = workbook2.createFont();
				styleBedFont.setFontName(HSSFFont.FONT_ARIAL);
				styleBedFont.setFontHeightInPoints((short) 12);
				styleBedFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				styleBedFont.setColor(HSSFColor.BLACK.index);
				styleBed.setFont(styleBedFont);

				int lastRow = sheet1.getLastRowNum() + 1;
				Integer sNo = 0;

				Iterator itr = list.iterator();

				if (list != null && list.size() > 0) {

					
					while (itr.hasNext()) {
						sNo = sNo + 1;
						Object obj[] = (Object[]) itr.next();

						if (obj != null) {
							if (obj.length > 1 && obj[0] != null) {
								patientId = obj[0].toString();
							}
							if (obj.length > 1 && obj[1] != null) {
								patientName = obj[1].toString();
							}

							if (obj.length > 2 && obj[2] != null) {
								encounterId = obj[2].toString();
							}

							if (obj.length > 3 && obj[3] != null) {
								date = obj[3].toString();
							}
							if (obj.length > 4 && obj[4] != null) {
								contactNumber = obj[4].toString();
							}
							if (obj.length > 5 && obj[5] != null) {
								investigationGroup = obj[5].toString();
							}

							if (obj.length > 6 && obj[6] != null) {
								investigationsOrdered = obj[6].toString();
							}

							if (obj.length > 7 && obj[7] != null) {
								referralDoctor = obj[7].toString();
							}

							if (obj.length > 8 && obj[8] != null) {
								reasonForCancel = obj[8].toString();
							}
							if (obj.length > 9 && obj[9] != null) {
								userName = obj[9].toString();
							}
							if (obj.length > 10 && obj[10] != null) {
								cancelledDateTime = obj[10].toString();
							}
							if (obj.length > 11 && obj[11] != null) {
								cancelledBy = obj[11].toString();
							}
						}

						HSSFRow row13 = sheet1.createRow(lastRow++);
						row13.setHeightInPoints(30);
						

						HSSFCell cell154 = row13.createCell(0);
						cell154.setCellValue(new HSSFRichTextString(sNo.toString()));

						HSSFCell cell155 = row13.createCell(1);
						cell155.setCellValue(new HSSFRichTextString(patientId.toString()));

						HSSFCell cell156 = row13.createCell(2);
						cell156.setCellValue(new HSSFRichTextString(patientName.toString()));

						HSSFCell cell157 = row13.createCell(3);
						cell157.setCellValue(new HSSFRichTextString(encounterId.toString()));

						HSSFCell cell158 = row13.createCell(4);
						cell158.setCellValue(new HSSFRichTextString(date.toString()));

						HSSFCell cell159 = row13.createCell(5);
						cell159.setCellValue(new HSSFRichTextString(contactNumber.toString()));

						HSSFCell cell160 = row13.createCell(6);
						cell160.setCellValue(new HSSFRichTextString(investigationGroup.toString()));

						HSSFCell cell161 = row13.createCell(7);
						cell161.setCellValue(new HSSFRichTextString(investigationsOrdered.toString()));

						HSSFCell cell162 = row13.createCell(8);
						cell162.setCellValue(new HSSFRichTextString(referralDoctor.toString()));

						HSSFCell cell163 = row13.createCell(9);
						cell163.setCellValue(new HSSFRichTextString(reasonForCancel.toString()));

						HSSFCell cell164 = row13.createCell(10);
						cell164.setCellValue(new HSSFRichTextString(userName.toString()));

						HSSFCell cell165 = row13.createCell(11);
						cell165.setCellValue(new HSSFRichTextString(cancelledDateTime.toString()));

						HSSFCell cell166 = row13.createCell(12);
						cell166.setCellValue(new HSSFRichTextString(cancelledBy.toString()));
					}
				} else {
					HSSFRow row4 = sheet1.createRow(4);
					row3.setHeightInPoints(30);
					row3.setRowStyle(cellStyle2);

					HSSFCell cell33 = row4.createCell(6);
					cell33.setCellValue(new HSSFRichTextString("No       Data       Available"));
					cell33.setCellStyle(cellStyle2);
				}

				HSSFCellStyle style22 = workbook2.createCellStyle();
				Font fon22t = workbook2.createFont();
				fon22t.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style22.setFont(font);
				style22.setWrapText(false);

				HSSFCellStyle cellStyle22 = workbook2.createCellStyle();
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBottomBorderColor(IndexedColors.BLACK.getIndex());

				HSSFFont hSSFFont22 = workbook2.createFont();
				hSSFFont22.setFontName(HSSFFont.FONT_ARIAL);
				
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle22.setFont(hSSFFont2);
				cellStyle22.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				
				
				cellStyle22.setTopBorderColor(IndexedColors.BLACK.getIndex());
			} catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return workbook2;
		}

		public Workbook generatePharmacyStockOverview(ArrayList<InventoryBatchTbl> list, HttpServletRequest request) {
			try {
				

				String materialID 							= "";
				String materialName 						= "";
				String moleculeName 						= "";
				String batchNo 								= "";
				String expDate 								= "";
				String quantity 							= "";
				String store 								= "";
				String location 							= "";
				String mrp 									= "";
				String uom 									= "";
				String costingPrice 						= "";
				SimpleDateFormat sdf2		     =	new SimpleDateFormat("yyyy-MM-dd");
				double Quantity 							= 0.00;
				Date fromDate			      	     = null;
				
				if(request.getParameter("fromDate")!=null && !request.getParameter("fromDate").equals("")){
					fromDate		  =	sdf2.parse(request.getParameter("fromDate"));
				}
				
				String header 								= "Pharmacy Stock Overview Report";


				HSSFSheet sheet1 = workbook2.createSheet("generatePharmacyStockOverview");

				sheet1.setColumnWidth(1, 3000);
				sheet1.setColumnWidth(2, 5000);
				sheet1.setColumnWidth(3, 5000);
				sheet1.setColumnWidth(4, 5000);
				sheet1.setColumnWidth(5, 5000);
				sheet1.setColumnWidth(6, 5000);
				sheet1.setColumnWidth(7, 5000);
				sheet1.setColumnWidth(8, 5000);
				sheet1.setColumnWidth(9, 5000);
				sheet1.setColumnWidth(10, 5000);
				sheet1.setColumnWidth(11, 5000);

				HSSFRow row1 = sheet1.createRow(1);
				HSSFCell cell1 = row1.createCell(4);
				cell1.setCellValue(new HSSFRichTextString(header));
				HSSFCellStyle cellStyle = workbook2.createCellStyle();
				HSSFFont hSSFFont = workbook2.createFont();
				hSSFFont.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont.setColor(HSSFColor.BLACK.index);
				cellStyle.setFont(hSSFFont);
				cell1.setCellStyle(cellStyle);
				// Style for row12
				HSSFCellStyle cellStyle2 = workbook2.createCellStyle();
				cellStyle2.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setBottomBorderColor(IndexedColors.BLACK.getIndex());//
				HSSFFont hSSFFont2 = workbook2.createFont();
				hSSFFont2.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont2.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle2.setFont(hSSFFont2);
				cellStyle2.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFCellStyle style = workbook2.createCellStyle();
				Font font = workbook2.createFont();
				font.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style.setFont(font);

				HSSFRow row2 = sheet1.createRow(2);
				row2.setHeightInPoints(40);

				row2.setRowStyle(cellStyle2);
				HSSFCell cell10 = row2.createCell(3);
				cell10.setCellValue(new HSSFRichTextString("From Date"));
				cell10.setCellStyle(cellStyle2);

				HSSFCell cell11 = row2.createCell(4);
				cell11.setCellValue(new HSSFRichTextString(fromDate.toString()));
				cell11.setCellStyle(cellStyle2);

				HSSFRow row3 = sheet1.createRow(3);
				row3.setHeightInPoints(30);
				row3.setRowStyle(cellStyle2);

				HSSFCell cell20 = row3.createCell(0);
				cell20.setCellValue(new HSSFRichTextString("S.No"));
				cell20.setCellStyle(cellStyle2);

				HSSFCell cell21 = row3.createCell(1);
				cell21.setCellValue(new HSSFRichTextString("Material ID"));
				cell21.setCellStyle(cellStyle2);

				HSSFCell cell22 = row3.createCell(2);
				cell22.setCellValue(new HSSFRichTextString("Material Name"));
				cell22.setCellStyle(cellStyle2);

				HSSFCell cell23 = row3.createCell(3);
				cell23.setCellValue(new HSSFRichTextString("Molecule Name"));
				cell23.setCellStyle(cellStyle2);

				HSSFCell cell24 = row3.createCell(4);
				cell24.setCellValue(new HSSFRichTextString("Batch no"));
				cell24.setCellStyle(cellStyle2);

				HSSFCell cell25 = row3.createCell(5);
				cell25.setCellValue(new HSSFRichTextString("ExpDate"));
				cell25.setCellStyle(cellStyle2);

				HSSFCell cell26 = row3.createCell(6);
				cell26.setCellValue(new HSSFRichTextString("Quantity"));
				cell26.setCellStyle(cellStyle2);

				HSSFCell cell27 = row3.createCell(7);
				cell27.setCellValue(new HSSFRichTextString("Store"));
				cell27.setCellStyle(cellStyle2);

				HSSFCell cell28 = row3.createCell(8);
				cell28.setCellValue(new HSSFRichTextString("Location"));
				cell28.setCellStyle(cellStyle2);

				HSSFCell cell29 = row3.createCell(9);
				cell29.setCellValue(new HSSFRichTextString("Mrp"));
				cell29.setCellStyle(cellStyle2);

				HSSFCell cell30 = row3.createCell(10);
				cell30.setCellValue(new HSSFRichTextString("Uom"));
				cell30.setCellStyle(cellStyle2);

				HSSFCell cell31 = row3.createCell(11);
				cell31.setCellValue(new HSSFRichTextString("Costing Price"));
				cell31.setCellStyle(cellStyle2);

				HSSFCellStyle styleBed = workbook2.createCellStyle();
				HSSFFont styleBedFont = workbook2.createFont();
				styleBedFont.setFontName(HSSFFont.FONT_ARIAL);
				styleBedFont.setFontHeightInPoints((short) 12);
				styleBedFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				styleBedFont.setColor(HSSFColor.BLACK.index);
				styleBed.setFont(styleBedFont);

				int lastRow = sheet1.getLastRowNum() + 1;
				Integer sNo = 0;

				Iterator itr = list.iterator();

				if (list != null && list.size() > 0) {

					
					while (itr.hasNext()) {
						sNo = sNo + 1;
						Object obj[] = (Object[]) itr.next();
	                       
							if (obj.length > 0 && obj[0] != null) {
								materialID = obj[0].toString();
							}
							if (obj.length > 1 && obj[1] != null) {
								materialName = obj[1].toString();
							}

							if (obj[2] != null && !obj[2].equals("")&& !obj[2].equals("a")) {
								moleculeName = obj[2].toString();
							} else {
								moleculeName = "";
							}
							if (obj[3] != null && !obj[3].equals("")&& !obj[3].equals("a")) {
								batchNo = obj[3].toString();
							} else {
								batchNo = "";
							}
							if (obj[4] != null && !obj[4].equals("")&& !obj[4].equals("a")) {
								expDate = obj[4].toString();
							} else {
								expDate = "";
							}
							if (obj.length > 5 && obj[5] != null) {
								quantity = obj[5].toString();
							}

							if (obj.length > 6 && obj[6] != null) {
								store = obj[6].toString();
							}

							if (obj.length > 7 && obj[7] != null) {
								location = obj[7].toString();
							}

							if (obj.length > 8 && obj[8] != null) {
								mrp = obj[8].toString();
							}
							if (obj.length > 9 && obj[9] != null) {
								uom = obj[9].toString();
							}
							if (obj.length > 10 && obj[10] != null) {
								costingPrice = obj[10].toString();
							}

						if (quantity != null && !quantity.equals("")) {
							Quantity = Double.parseDouble(quantity) + Quantity;
						}

						HSSFRow row13 = sheet1.createRow(lastRow++);
						row13.setHeightInPoints(30);
						

						HSSFCell cell154 = row13.createCell(0);
						cell154.setCellValue(new HSSFRichTextString(sNo.toString()));

						HSSFCell cell155 = row13.createCell(1);
						cell155.setCellValue(new HSSFRichTextString(materialID.toString()));

						HSSFCell cell156 = row13.createCell(2);
						cell156.setCellValue(new HSSFRichTextString(materialName.toString()));

						HSSFCell cell157 = row13.createCell(3);
						cell157.setCellValue(new HSSFRichTextString(moleculeName.toString()));

						HSSFCell cell158 = row13.createCell(4);
						cell158.setCellValue(new HSSFRichTextString(batchNo.toString()));

						HSSFCell cell159 = row13.createCell(5);
						cell159.setCellValue(new HSSFRichTextString(expDate.toString()));

						HSSFCell cell160 = row13.createCell(6);
						cell160.setCellValue(new HSSFRichTextString(quantity.toString()));

						HSSFCell cell161 = row13.createCell(7);
						cell161.setCellValue(new HSSFRichTextString(store.toString()));

						HSSFCell cell162 = row13.createCell(8);
						cell162.setCellValue(new HSSFRichTextString(location.toString()));

						HSSFCell cell163 = row13.createCell(9);
						cell163.setCellValue(new HSSFRichTextString(mrp.toString()));

						HSSFCell cell164 = row13.createCell(10);
						cell164.setCellValue(new HSSFRichTextString(uom.toString()));

						HSSFCell cell165 = row13.createCell(11);
						cell165.setCellValue(new HSSFRichTextString(costingPrice.toString()));

					}
				} else {
					HSSFRow row4 = sheet1.createRow(4);
					row4.setHeightInPoints(30);
					row4.setRowStyle(cellStyle2);

					HSSFCell cell32 = row4.createCell(6);
					cell32.setCellValue(new HSSFRichTextString("No       Data       Available"));
					cell32.setCellStyle(cellStyle2);
				}

				HSSFCellStyle style22 = workbook2.createCellStyle();
				Font fon22t = workbook2.createFont();
				fon22t.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style22.setFont(font);
				style22.setWrapText(false);

				HSSFCellStyle cellStyle22 = workbook2.createCellStyle();
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBottomBorderColor(IndexedColors.BLACK.getIndex());

				HSSFFont hSSFFont22 = workbook2.createFont();
				hSSFFont22.setFontName(HSSFFont.FONT_ARIAL);
				
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle22.setFont(hSSFFont2);
				cellStyle22.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				
				
				cellStyle22.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFRow row35 = sheet1.createRow(lastRow + 1);
				
				row35.setRowStyle(cellStyle2);

				HSSFCell cell157 = row35.createCell(5);
				cell157.setCellValue(new HSSFRichTextString(String.valueOf("Total")));
				cell157.setCellStyle(cellStyle22);

				HSSFCell cell158 = row35.createCell(6);
				cell158.setCellValue(new HSSFRichTextString(String.valueOf(Quantity)));
				cell158.setCellStyle(cellStyle2);

			} catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return workbook2;
		}
		public Workbook generateRoomAllocationTrackSheetExcel(ArrayList list,HttpServletRequest request) {
			try {
				String patientId 							= "";
				String patName 								= "";
				String encounterId 							= "";
				String doa 									= "";
				String consultant 							= "";
				String optedFor 							= "";
				String allotted 							= "";
				String roomNo 								= "";
				String cashCredit 							= "";
				String remarks 								= "";
				String sdf2 								= "";
				String pat1 								= "";

				String fromDate1 							= "";
				String toDate1 								= "";

				if (request.getParameter("fromDate") != null) {
					fromDate1 = request.getParameter("fromDate");
				}
				if (request.getParameter("toDate") != null) {
					toDate1 = request.getParameter("toDate");
				}
				String header 							= "Room Allocation Track Sheet Report";

																// time.
				HSSFSheet sheet1 = workbook2.createSheet("generateRoomAllocationTrackSheetExcel");
				
				sheet1.setColumnWidth(1, 3000);
				sheet1.setColumnWidth(2, 5000);
				sheet1.setColumnWidth(3, 5000);
				sheet1.setColumnWidth(4, 5000);
				sheet1.setColumnWidth(5, 5000);
				sheet1.setColumnWidth(6, 5000);
				sheet1.setColumnWidth(7, 5000);
				sheet1.setColumnWidth(8, 5000);
				sheet1.setColumnWidth(9, 5000);
				sheet1.setColumnWidth(10, 5000);

				HSSFRow row1 = sheet1.createRow(1);
				HSSFCell cell1 = row1.createCell(4);
				cell1.setCellValue(new HSSFRichTextString(header));
				HSSFCellStyle cellStyle = workbook2.createCellStyle();
				HSSFFont hSSFFont = workbook2.createFont();
				hSSFFont.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont.setColor(HSSFColor.BLACK.index);
				cellStyle.setFont(hSSFFont);
				cell1.setCellStyle(cellStyle);
				// Style for row12
				HSSFCellStyle cellStyle2 = workbook2.createCellStyle();
				cellStyle2.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setBottomBorderColor(IndexedColors.BLACK.getIndex());//
				HSSFFont hSSFFont2 = workbook2.createFont();
				hSSFFont2.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont2.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle2.setFont(hSSFFont2);
				cellStyle2.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFCellStyle style = workbook2.createCellStyle();
				Font font = workbook2.createFont();
				font.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style.setFont(font);

				HSSFRow row2 = sheet1.createRow(2);
				row2.setHeightInPoints(40);

				row2.setRowStyle(cellStyle2);
				HSSFCell cell10 = row2.createCell(3);
				cell10.setCellValue(new HSSFRichTextString("From Date"));
				cell10.setCellStyle(cellStyle2);

				HSSFCell cell11 = row2.createCell(4);
				cell11.setCellValue(new HSSFRichTextString(fromDate1.toString()));
				cell11.setCellStyle(cellStyle2);

				HSSFCell cell12 = row2.createCell(5);
				cell12.setCellValue(new HSSFRichTextString("To Date"));
				cell12.setCellStyle(cellStyle2);

				HSSFCell cell13 = row2.createCell(6);
				cell13.setCellValue(new HSSFRichTextString(toDate1.toString()));
				cell13.setCellStyle(cellStyle2);

				HSSFRow row3 = sheet1.createRow(3);
				row3.setHeightInPoints(30);
				row3.setRowStyle(cellStyle2);

				HSSFCell cell20 = row3.createCell(0);
				cell20.setCellValue(new HSSFRichTextString("S.No"));
				cell20.setCellStyle(cellStyle2);

				HSSFCell cell21 = row3.createCell(1);
				cell21.setCellValue(new HSSFRichTextString("Patient Id"));
				cell21.setCellStyle(cellStyle2);

				HSSFCell cell22 = row3.createCell(2);
				cell22.setCellValue(new HSSFRichTextString("Patient Name"));
				cell22.setCellStyle(cellStyle2);

				HSSFCell cell23 = row3.createCell(3);
				cell23.setCellValue(new HSSFRichTextString("Encounter Id"));
				cell23.setCellStyle(cellStyle2);

				HSSFCell cell24 = row3.createCell(4);
				cell24.setCellValue(new HSSFRichTextString("DOA"));
				cell24.setCellStyle(cellStyle2);

				HSSFCell cell25 = row3.createCell(5);
				cell25.setCellValue(new HSSFRichTextString("Consultant"));
				cell25.setCellStyle(cellStyle2);

				HSSFCell cell26 = row3.createCell(6);
				cell26.setCellValue(new HSSFRichTextString("Opted for"));
				cell26.setCellStyle(cellStyle2);

				HSSFCell cell27 = row3.createCell(7);
				cell27.setCellValue(new HSSFRichTextString("Allotted"));
				cell27.setCellStyle(cellStyle2);

				HSSFCell cell28 = row3.createCell(8);
				cell28.setCellValue(new HSSFRichTextString("Room No"));
				cell28.setCellStyle(cellStyle2);

				HSSFCell cell29 = row3.createCell(9);
				cell29.setCellValue(new HSSFRichTextString("Cash/Credit"));
				cell29.setCellStyle(cellStyle2);

				HSSFCell cell30 = row3.createCell(10);
				cell30.setCellValue(new HSSFRichTextString("Remarks"));
				cell30.setCellStyle(cellStyle2);

				HSSFCellStyle styleBed = workbook2.createCellStyle();
				HSSFFont styleBedFont = workbook2.createFont();
				styleBedFont.setFontName(HSSFFont.FONT_ARIAL);
				styleBedFont.setFontHeightInPoints((short) 12);
				styleBedFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				styleBedFont.setColor(HSSFColor.BLACK.index);
				styleBed.setFont(styleBedFont);

				int lastRow = sheet1.getLastRowNum() + 1;
				Integer sNo = 0;

				Iterator itr = list.iterator();

				if (list != null && list.size() > 0) {

					
					while (itr.hasNext()) {
						sNo = sNo + 1;
						Object obj[] = (Object[]) itr.next();

						if (obj != null) {
							if (obj.length > 0 && obj[0] != null) {
								patientId = obj[0].toString();
							}
							if (obj[1] != null) {
								patName = obj[1].toString();
							}
							if (obj.length > 2 && obj[2] != null) {
								patName = patName + " " + obj[2].toString();
							}
							if (obj.length > 3 && obj[3] != null) {
								encounterId = obj[3].toString();
							}

							if (obj.length > 4 && obj[4] != null) {
								doa = sdf2.format(obj[4].toString());
							}
							if (obj.length > 5 && obj[5] != null) {
								consultant = obj[5].toString();
							}
							if (obj.length > 6 && obj[6] != null) {
								consultant = consultant + " " + obj[6].toString();
							}
							if (obj.length > 7 && obj[7] != null) {
								optedFor = obj[7].toString();
							}
							if (obj.length > 8 && obj[8] != null) {
								allotted = obj[8].toString();
							}
							if (obj.length > 9 && obj[9] != null) {
								roomNo = obj[9].toString();
							}
							if (obj.length > 10 && obj[10] != null) {
								cashCredit = obj[10].toString();
							}
						}

						HSSFRow row13 = sheet1.createRow(lastRow++);
						row13.setHeightInPoints(30);
						

						HSSFCell cell154 = row13.createCell(0);
						cell154.setCellValue(new HSSFRichTextString(sNo.toString()));
						

						HSSFCell cell155 = row13.createCell(1);
						cell155.setCellValue(new HSSFRichTextString(patientId.toString()));
						

						HSSFCell cell156 = row13.createCell(2);
						cell156.setCellValue(new HSSFRichTextString(patName.toString() + " " + pat1.toString()));

						HSSFCell cell157 = row13.createCell(3);
						cell157.setCellValue(new HSSFRichTextString(encounterId.toString()));

						HSSFCell cell158 = row13.createCell(4);
						cell158.setCellValue(new HSSFRichTextString(doa.toString()));

						HSSFCell cell159 = row13.createCell(5);
						cell159.setCellValue(new HSSFRichTextString(consultant.toString()));

						HSSFCell cell160 = row13.createCell(6);
						cell160.setCellValue(new HSSFRichTextString(optedFor.toString()));

						HSSFCell cell161 = row13.createCell(7);
						cell161.setCellValue(new HSSFRichTextString(allotted.toString()));

						HSSFCell cell162 = row13.createCell(8);
						cell162.setCellValue(new HSSFRichTextString(roomNo.toString()));

						HSSFCell cell163 = row13.createCell(9);
						cell163.setCellValue(new HSSFRichTextString(cashCredit.toString()));

						HSSFCell cell164 = row13.createCell(10);
						cell164.setCellValue(new HSSFRichTextString(remarks.toString()));

					}
				} else {
					HSSFRow row4 = sheet1.createRow(4);
					row3.setHeightInPoints(30);
					row3.setRowStyle(cellStyle2);

					HSSFCell cell31 = row4.createCell(6);
					cell31.setCellValue(new HSSFRichTextString("No       Data       Available"));
					cell31.setCellStyle(cellStyle2);
				}

				HSSFCellStyle style22 = workbook2.createCellStyle();
				Font fon22t = workbook2.createFont();
				fon22t.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style22.setFont(font);
				style22.setWrapText(false);

				HSSFCellStyle cellStyle22 = workbook2.createCellStyle();
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBottomBorderColor(IndexedColors.BLACK.getIndex());

				HSSFFont hSSFFont22 = workbook2.createFont();
				hSSFFont22.setFontName(HSSFFont.FONT_ARIAL);
				
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle22.setFont(hSSFFont2);
				cellStyle22.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				
				
				cellStyle22.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFRow row35 = sheet1.createRow(lastRow + 1);
				
				row35.setRowStyle(cellStyle22);

			} catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return workbook2;

		}

		public HSSFWorkbook generatebedStatisticsReportExcel(ArrayList list,HttpServletRequest request) {
			try {
				

				String floor 							= "";
				String roomCategory 					= "";
				String total 							= "";
				String available 						= "";
				String booked 							= "";
				String maintenance 						= "";
				String occupied 						= "";

				String header 							= "Bed Statistics Report ";


				HSSFSheet sheet1 = workbook2.createSheet("generatebedStatisticsReportExcel");
				
				sheet1.setColumnWidth(1, 3000);
				sheet1.setColumnWidth(2, 5000);
				sheet1.setColumnWidth(3, 5000);
				sheet1.setColumnWidth(4, 5000);
				sheet1.setColumnWidth(5, 5000);
				sheet1.setColumnWidth(6, 5000);
				sheet1.setColumnWidth(7, 5000);
				sheet1.setColumnWidth(8, 5000);

				HSSFRow row1 = sheet1.createRow(1);
				HSSFCell cell1 = row1.createCell(4);
				cell1.setCellValue(new HSSFRichTextString(header));
				HSSFCellStyle cellStyle = workbook2.createCellStyle();
				HSSFFont hSSFFont = workbook2.createFont();
				hSSFFont.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont.setColor(HSSFColor.BLACK.index);
				cellStyle.setFont(hSSFFont);
				cell1.setCellStyle(cellStyle);
				// Style for row12
				HSSFCellStyle cellStyle2 = workbook2.createCellStyle();
				cellStyle2.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setBottomBorderColor(IndexedColors.BLACK.getIndex());//
				HSSFFont hSSFFont2 = workbook2.createFont();
				hSSFFont2.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont2.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle2.setFont(hSSFFont2);
				cellStyle2.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFCellStyle style = workbook2.createCellStyle();
				Font font = workbook2.createFont();
				font.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style.setFont(font);

				HSSFRow row2 = sheet1.createRow(2);
				row2.setHeightInPoints(40);
				row2.setRowStyle(cellStyle2);

				HSSFCell cell21 = row2.createCell(0);
				cell21.setCellValue(new HSSFRichTextString("Floor"));
				cell21.setCellStyle(cellStyle2);

				HSSFCell cell22 = row2.createCell(1);
				cell22.setCellValue(new HSSFRichTextString("Room Category"));
				cell22.setCellStyle(cellStyle2);

				HSSFCell cell23 = row2.createCell(2);
				cell23.setCellValue(new HSSFRichTextString("Total"));
				cell23.setCellStyle(cellStyle2);

				HSSFCell cell24 = row2.createCell(3);
				cell24.setCellValue(new HSSFRichTextString("Available"));
				cell24.setCellStyle(cellStyle2);

				HSSFCell cell25 = row2.createCell(4);
				cell25.setCellValue(new HSSFRichTextString("Booked"));
				cell25.setCellStyle(cellStyle2);

				HSSFCell cell26 = row2.createCell(5);
				cell26.setCellValue(new HSSFRichTextString("Maintenance"));
				cell26.setCellStyle(cellStyle2);

				HSSFCell cell27 = row2.createCell(6);
				cell27.setCellValue(new HSSFRichTextString("occupied"));
				cell27.setCellStyle(cellStyle2);

				HSSFCellStyle styleBed = workbook2.createCellStyle();
				HSSFFont styleBedFont = workbook2.createFont();
				styleBedFont.setFontName(HSSFFont.FONT_ARIAL);
				styleBedFont.setFontHeightInPoints((short) 12);
				styleBedFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				styleBedFont.setColor(HSSFColor.BLACK.index);
				styleBed.setFont(styleBedFont);

				int lastRow = sheet1.getLastRowNum() + 1;
				Integer sNo = 0;

				Iterator itr = list.iterator();

				if (list != null && list.size() > 0) {

					
					while (itr.hasNext()) {
						sNo = sNo + 1;
						Object obj[] = (Object[]) itr.next();

						if (obj != null) {
							if (obj.length > 0 && obj[0] != null) {
								floor = obj[0].toString();
							}
							if (obj.length > 1 && obj[1] != null) {
								roomCategory = obj[1].toString();
							}

							if (obj.length > 2 && obj[2] != null) {
								total = obj[2].toString();
							}

							if (obj.length > 3 && obj[3] != null) {
								available = obj[3].toString();
							}

							if (obj.length > 4 && obj[4] != null) {
								booked = obj[4].toString();
							}
							if (obj.length > 5 && obj[5] != null) {
								maintenance = obj[5].toString();
							}
							if (obj.length > 6 && obj[6] != null) {
								occupied = obj[6].toString();
							}

						}

						HSSFRow row13 = sheet1.createRow(lastRow++);
						row13.setHeightInPoints(30);
						

						HSSFCell cell155 = row13.createCell(0);
						cell155.setCellValue(new HSSFRichTextString(floor.toString()));
						

						HSSFCell cell156 = row13.createCell(1);
						cell156.setCellValue(new HSSFRichTextString(roomCategory.toString()));

						HSSFCell cell157 = row13.createCell(2);
						cell157.setCellValue(new HSSFRichTextString(total.toString()));

						HSSFCell cell158 = row13.createCell(3);
						cell158.setCellValue(new HSSFRichTextString(available.toString()));

						HSSFCell cell159 = row13.createCell(4);
						cell159.setCellValue(new HSSFRichTextString(booked.toString()));

						HSSFCell cell160 = row13.createCell(5);
						cell160.setCellValue(new HSSFRichTextString(maintenance.toString()));

						HSSFCell cell161 = row13.createCell(6);
						cell161.setCellValue(new HSSFRichTextString(occupied.toString()));

					}
				} else {
					HSSFRow row4 = sheet1.createRow(4);
					row2.setHeightInPoints(30);
					row2.setRowStyle(cellStyle2);

					HSSFCell cell28 = row4.createCell(6);
					cell28.setCellValue(new HSSFRichTextString("No       Data       Available"));
					cell28.setCellStyle(cellStyle2);
				}

				HSSFCellStyle style22 = workbook2.createCellStyle();
				Font fon22t = workbook2.createFont();
				fon22t.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style22.setFont(font);
				style22.setWrapText(false);

				HSSFCellStyle cellStyle22 = workbook2.createCellStyle();
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBottomBorderColor(IndexedColors.BLACK.getIndex());

				HSSFFont hSSFFont22 = workbook2.createFont();
				hSSFFont22.setFontName(HSSFFont.FONT_ARIAL);
				
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle22.setFont(hSSFFont2);
				cellStyle22.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				
				
				cellStyle22.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFRow row35 = sheet1.createRow(lastRow + 1);
				
				row35.setRowStyle(cellStyle22);

			} catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return workbook2;

		}

		public HSSFWorkbook generatebedCategoryWiseOccupancyReportExcel(ArrayList list, HttpServletRequest request) {
			try {
				

				String roomCategory 							= "";
				String total 									= "";
				int Total 										= 0;
				String available 								= "";
				int Available 									= 0;
				String booked 									= "";
				int Booked 										= 0;
				String maintenance 								= "";
				int Maintenance 								= 0;
				String occupied 								= "";
				int Occupied 									= 0;

				String header 									= "Bed Category Wise Occupancy Report ";

				HSSFSheet sheet1 = workbook2.createSheet("generatebedCategoryWiseOccupancyReportExcel");
				
				sheet1.setColumnWidth(1, 3000);
				sheet1.setColumnWidth(2, 5000);
				sheet1.setColumnWidth(3, 5000);
				sheet1.setColumnWidth(4, 5000);
				sheet1.setColumnWidth(5, 5000);
				sheet1.setColumnWidth(6, 5000);
				sheet1.setColumnWidth(7, 5000);
				sheet1.setColumnWidth(8, 5000);

				HSSFRow row1 = sheet1.createRow(1);
				HSSFCell cell1 = row1.createCell(4);
				cell1.setCellValue(new HSSFRichTextString(header));
				HSSFCellStyle cellStyle = workbook2.createCellStyle();
				HSSFFont hSSFFont = workbook2.createFont();
				hSSFFont.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont.setColor(HSSFColor.BLACK.index);
				cellStyle.setFont(hSSFFont);
				cell1.setCellStyle(cellStyle);
				// Style for row12
				HSSFCellStyle cellStyle2 = workbook2.createCellStyle();
				cellStyle2.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setBottomBorderColor(IndexedColors.BLACK.getIndex());//
				HSSFFont hSSFFont2 = workbook2.createFont();
				hSSFFont2.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont2.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle2.setFont(hSSFFont2);
				cellStyle2.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFCellStyle style = workbook2.createCellStyle();
				Font font = workbook2.createFont();
				font.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style.setFont(font);

				HSSFRow row2 = sheet1.createRow(2);
				row2.setHeightInPoints(40);
				row2.setRowStyle(cellStyle2);
				
				HSSFCell cell22 = row2.createCell(0);
				cell22.setCellValue(new HSSFRichTextString("Room Category"));
				cell22.setCellStyle(cellStyle2);

				HSSFCell cell23 = row2.createCell(1);
				cell23.setCellValue(new HSSFRichTextString("Available"));
				cell23.setCellStyle(cellStyle2);

				HSSFCell cell24 = row2.createCell(2);
				cell24.setCellValue(new HSSFRichTextString("Booked"));
				cell24.setCellStyle(cellStyle2);

				HSSFCell cell25 = row2.createCell(3);
				cell25.setCellValue(new HSSFRichTextString("Maintenance"));
				cell25.setCellStyle(cellStyle2);

				HSSFCell cell26 = row2.createCell(4);
				cell26.setCellValue(new HSSFRichTextString("occupied"));
				cell26.setCellStyle(cellStyle2);

				HSSFCell cell27 = row2.createCell(5);
				cell27.setCellValue(new HSSFRichTextString("Total"));
				cell27.setCellStyle(cellStyle2);

				HSSFCellStyle styleBed = workbook2.createCellStyle();
				HSSFFont styleBedFont = workbook2.createFont();
				styleBedFont.setFontName(HSSFFont.FONT_ARIAL);
				styleBedFont.setFontHeightInPoints((short) 12);
				styleBedFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				styleBedFont.setColor(HSSFColor.BLACK.index);
				styleBed.setFont(styleBedFont);

				int lastRow = sheet1.getLastRowNum() + 1;
				Integer sNo = 0;

				Iterator itr = list.iterator();

				if (list != null && list.size() > 0) {

					
					while (itr.hasNext()) {
						sNo = sNo + 1;
						Object obj[] = (Object[]) itr.next();
						if (obj != null) {
							if (obj.length > 0 && obj[0] != null) {
								roomCategory = obj[0].toString();
							}

							if (obj.length > 1 && obj[1] != null) {
								available = obj[1].toString();
							}

							if (obj.length > 2 && obj[2] != null) {
								booked = obj[2].toString();
							}

							if (obj.length > 3 && obj[3] != null) {
								maintenance = obj[3].toString();
							}
							if (obj.length > 4 && obj[4] != null) {
								occupied = obj[4].toString();
							}
							if (obj.length > 5 && obj[5] != null) {
								total = obj[5].toString();
							}

						}
						if (available != null && !available.equals("")) {
							Available = Integer.parseInt(available) + Available;

						}

						if (booked != null && !booked.equals("")) {
							Booked = Integer.parseInt(booked) + Booked;

						}

						if (maintenance != null && !maintenance.equals("")) {
							Maintenance = Integer.parseInt(maintenance)+ Maintenance;

						}
						if (occupied != null && !occupied.equals("")) {
							Occupied = Integer.parseInt(occupied) + Occupied;

						}

						if (total != null && !total.equals("")) {
							Total = Integer.parseInt(total) + Total;
						}

						HSSFRow row13 = sheet1.createRow(lastRow++);
						row13.setHeightInPoints(30);
						

						HSSFCell cell156 = row13.createCell(0);
						cell156.setCellValue(new HSSFRichTextString(roomCategory.toString()));

						HSSFCell cell157 = row13.createCell(1);
						cell157.setCellValue(new HSSFRichTextString(available.toString()));

						HSSFCell cell158 = row13.createCell(2);
						cell158.setCellValue(new HSSFRichTextString(booked.toString()));

						HSSFCell cell159 = row13.createCell(3);
						cell159.setCellValue(new HSSFRichTextString(maintenance.toString()));

						HSSFCell cell160 = row13.createCell(4);
						cell160.setCellValue(new HSSFRichTextString(occupied.toString()));

						HSSFCell cell161 = row13.createCell(5);
						cell161.setCellValue(new HSSFRichTextString(total.toString()));

					}
				} else {
					HSSFRow row4 = sheet1.createRow(4);
					row2.setHeightInPoints(30);
					row2.setRowStyle(cellStyle2);

					HSSFCell cell28 = row4.createCell(6);
					cell28.setCellValue(new HSSFRichTextString("No       Data       Available"));
					cell28.setCellStyle(cellStyle2);
				}

				HSSFCellStyle style22 = workbook2.createCellStyle();
				Font fon22t = workbook2.createFont();
				fon22t.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style22.setFont(font);
				style22.setWrapText(false);

				HSSFCellStyle cellStyle22 = workbook2.createCellStyle();
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBottomBorderColor(IndexedColors.BLACK.getIndex());

				HSSFFont hSSFFont22 = workbook2.createFont();
				hSSFFont22.setFontName(HSSFFont.FONT_ARIAL);
				
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle22.setFont(hSSFFont2);
				cellStyle22.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				
				
				cellStyle22.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFRow row35 = sheet1.createRow(lastRow + 1);
				
				row35.setRowStyle(cellStyle2);
				HSSFCell cell157 = row35.createCell(0);
				cell157.setCellValue(new HSSFRichTextString("Total"));
				cell157.setCellStyle(cellStyle2);

				HSSFCell cell158 = row35.createCell(2);
				cell158.setCellValue(new HSSFRichTextString(String.valueOf(Available)));
				cell158.setCellStyle(cellStyle2);

				HSSFCell cell159 = row35.createCell(3);
				cell159.setCellValue(new HSSFRichTextString(String.valueOf(Booked)));
				cell159.setCellStyle(cellStyle2);

				HSSFCell cell160 = row35.createCell(4);
				cell160.setCellValue(new HSSFRichTextString(String.valueOf(Maintenance)));
				cell160.setCellStyle(cellStyle2);

				HSSFCell cell161 = row35.createCell(5);
				cell161.setCellValue(new HSSFRichTextString(String.valueOf(Occupied)));
				cell161.setCellStyle(cellStyle2);

				HSSFCell cell162 = row35.createCell(6);
				cell162.setCellValue(new HSSFRichTextString(String.valueOf(Total)));
				cell162.setCellStyle(cellStyle2);

			} catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return workbook2;

		}

		public HSSFWorkbook generateopdDispndReportExcel(ArrayList list,HttpServletRequest request) {
			try {
				

				String patientID               = "";
				String patientName             = "";
				String practitioner            = "";
				String department              = "";
				String date                    = "";
				String totalAmount             = "";

				double TotalAmount             = 0.00;
				String fromDate1               = "";
				String toDate1                 = "";

				if (request.getParameter("fromDate") != null) {
					fromDate1 = request.getParameter("fromDate");
				}
				if (request.getParameter("toDate") != null) {
					toDate1 = request.getParameter("toDate");
				}

				String header 							= "Opd Dispensed Report ";

				HSSFSheet sheet1 = workbook2.createSheet("opdDispndReportExcel");

				sheet1.setColumnWidth(1, 3000);
				sheet1.setColumnWidth(2, 5000);
				sheet1.setColumnWidth(3, 5000);
				sheet1.setColumnWidth(4, 5000);
				sheet1.setColumnWidth(5, 5000);
				sheet1.setColumnWidth(6, 5000);
				sheet1.setColumnWidth(7, 5000);

				HSSFRow row1 = sheet1.createRow(1);
				HSSFCell cell1 = row1.createCell(4);
				cell1.setCellValue(new HSSFRichTextString(header));
				HSSFCellStyle cellStyle = workbook2.createCellStyle();
				HSSFFont hSSFFont = workbook2.createFont();
				hSSFFont.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont.setColor(HSSFColor.BLACK.index);
				cellStyle.setFont(hSSFFont);
				cell1.setCellStyle(cellStyle);
				// Style for row12
				HSSFCellStyle cellStyle2 = workbook2.createCellStyle();
				cellStyle2.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setBottomBorderColor(IndexedColors.BLACK.getIndex());//
				HSSFFont hSSFFont2 = workbook2.createFont();
				hSSFFont2.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont2.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle2.setFont(hSSFFont2);
				cellStyle2.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFCellStyle style = workbook2.createCellStyle();
				Font font = workbook2.createFont();
				font.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style.setFont(font);

				HSSFRow row2 = sheet1.createRow(2);
				row2.setHeightInPoints(40);

				row2.setRowStyle(cellStyle2);
				HSSFCell cell10 = row2.createCell(3);
				cell10.setCellValue(new HSSFRichTextString("From Date"));
				cell10.setCellStyle(cellStyle2);

				HSSFCell cell11 = row2.createCell(4);
				cell11.setCellValue(new HSSFRichTextString(fromDate1.toString()));
				cell11.setCellStyle(cellStyle2);

				HSSFCell cell12 = row2.createCell(5);
				cell12.setCellValue(new HSSFRichTextString("To Date"));
				cell12.setCellStyle(cellStyle2);

				HSSFCell cell13 = row2.createCell(6);
				cell13.setCellValue(new HSSFRichTextString(toDate1.toString()));
				cell13.setCellStyle(cellStyle2);

				HSSFRow row3 = sheet1.createRow(3);
				row3.setHeightInPoints(30);
				row3.setRowStyle(cellStyle2);

				HSSFCell cell20 = row3.createCell(0);
				cell20.setCellValue(new HSSFRichTextString("S.No"));
				cell20.setCellStyle(cellStyle2);

				HSSFCell cell21 = row3.createCell(1);
				cell21.setCellValue(new HSSFRichTextString("Patient ID"));
				cell21.setCellStyle(cellStyle2);

				HSSFCell cell22 = row3.createCell(2);
				cell22.setCellValue(new HSSFRichTextString("Patient Name"));
				cell22.setCellStyle(cellStyle2);

				HSSFCell cell23 = row3.createCell(3);
				cell23.setCellValue(new HSSFRichTextString("Practitioner"));
				cell23.setCellStyle(cellStyle2);

				HSSFCell cell24 = row3.createCell(4);
				cell24.setCellValue(new HSSFRichTextString("Department"));
				cell24.setCellStyle(cellStyle2);

				HSSFCell cell25 = row3.createCell(5);
				cell25.setCellValue(new HSSFRichTextString("Date"));
				cell25.setCellStyle(cellStyle2);

				HSSFCell cell26 = row3.createCell(6);
				cell26.setCellValue(new HSSFRichTextString("Total Amount(Rs.)"));
				cell26.setCellStyle(cellStyle2);

				HSSFCellStyle styleBed = workbook2.createCellStyle();
				HSSFFont styleBedFont = workbook2.createFont();
				styleBedFont.setFontName(HSSFFont.FONT_ARIAL);
				styleBedFont.setFontHeightInPoints((short) 12);
				styleBedFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				styleBedFont.setColor(HSSFColor.BLACK.index);
				styleBed.setFont(styleBedFont);

				int lastRow = sheet1.getLastRowNum() + 1;
				Integer sNo = 0;

				Iterator itr = list.iterator();

				if (list != null && list.size() > 0) {

					
					while (itr.hasNext()) {
						sNo = sNo + 1;
						Object obj[] = (Object[]) itr.next();
						if (obj != null) {
							if (obj[0] != null) {
								patientID = obj[0].toString();
							} else {
							}
							if (obj[1] != null) {
							if (obj[2] != null) {
								patientName = obj[1].toString() + " "+ obj[2].toString();
							} else {
								patientName = obj[1].toString();
							}
							} else {
							}
							String title = "";
							String docName = "";
							if (obj.length > 8 && obj[8] != null) {
								title = obj[8].toString();
							}
							if (obj.length > 3 && obj[3] != null) {
								docName = (String) obj[3];
							}
							if (obj.length > 4 && obj[4] != null) {
								docName = docName + " " + (String) obj[4];
							}
							practitioner = title + " " + docName;
							if (obj.length > 5 && obj[5] != null) {
								department = obj[5].toString();
							} else {
								department = "";
							}
							if (obj.length > 6 && obj[6] != null) {
								date = util.convertDateFormat((Date) obj[6]);
							} else {
								date = "";
							}
							if (obj.length > 7 && obj[7] != null) {
								totalAmount = obj[7].toString();
							}
						}

						if (totalAmount != null && !totalAmount.equals("")) {
							TotalAmount = Double.parseDouble(totalAmount)+ TotalAmount;
						}
						HSSFRow row13 = sheet1.createRow(lastRow++);
						row13.setHeightInPoints(30);
						

						HSSFCell cell154 = row13.createCell(0);
						cell154.setCellValue(new HSSFRichTextString(sNo.toString()));

						HSSFCell cell155 = row13.createCell(1);
						cell155.setCellValue(new HSSFRichTextString(patientID.toString()));

						HSSFCell cell156 = row13.createCell(2);
						cell156.setCellValue(new HSSFRichTextString(patientName.toString()));

						HSSFCell cell157 = row13.createCell(3);
						cell157.setCellValue(new HSSFRichTextString(practitioner.toString()));

						HSSFCell cell158 = row13.createCell(4);
						cell158.setCellValue(new HSSFRichTextString(department.toString()));

						HSSFCell cell159 = row13.createCell(5);
						cell159.setCellValue(new HSSFRichTextString(date.toString()));

						HSSFCell cell160 = row13.createCell(6);
						cell160.setCellValue(new HSSFRichTextString(totalAmount.toString()));

					}
				} else {
					HSSFRow row4 = sheet1.createRow(4);
					row3.setHeightInPoints(30);
					row3.setRowStyle(cellStyle2);

					HSSFCell cell27 = row4.createCell(6);
					cell27.setCellValue(new HSSFRichTextString("No       Data       Available"));
					cell27.setCellStyle(cellStyle2);
				}

				HSSFCellStyle style22 = workbook2.createCellStyle();
				Font fon22t = workbook2.createFont();
				fon22t.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style22.setFont(font);
				style22.setWrapText(false);

				HSSFCellStyle cellStyle22 = workbook2.createCellStyle();
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBottomBorderColor(IndexedColors.BLACK.getIndex());

				HSSFFont hSSFFont22 = workbook2.createFont();
				hSSFFont22.setFontName(HSSFFont.FONT_ARIAL);
				
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle22.setFont(hSSFFont2);
				cellStyle22.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				
				
				cellStyle22.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFRow row35 = sheet1.createRow(lastRow + 1);
				
				row35.setRowStyle(cellStyle2);

				HSSFCell cell157 = row35.createCell(5);
				cell157.setCellValue(new HSSFRichTextString(String.valueOf("Total")));
				cell157.setCellStyle(cellStyle22);

				HSSFCell cell158 = row35.createCell(6);
				cell158.setCellValue(new HSSFRichTextString(String.valueOf(TotalAmount)));
				cell158.setCellStyle(cellStyle2);

			} catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return workbook2;
		}

		public HSSFWorkbook generateipdDispndReportExcel(ArrayList list,HttpServletRequest request) {
			try {
				

				String patientID               = "";
				String patientName             = "";
				String nursingStation          = "";
				String floor                   = "";
				String practitioner            = "";
				String department              = "";
				String date                    = "";
				String totalAmount             = "";

				DecimalFormat df 			   = new DecimalFormat("#0.00");
				double TotalAmount 			   = 0.00;
				String fromDate1               = "";
				String toDate1 				   = "";
				
				if (request.getParameter("fromDate") != null) {
					fromDate1 = request.getParameter("fromDate");
				}
				if (request.getParameter("toDate") != null) {
					toDate1 = request.getParameter("toDate");
				}

				String header 					= "Ipd Dispensed Report ";

				HSSFSheet sheet1 = workbook2.createSheet("ipdDispndReportExcel");

				sheet1.setColumnWidth(1, 3000);
				sheet1.setColumnWidth(2, 5000);
				sheet1.setColumnWidth(3, 5000);
				sheet1.setColumnWidth(4, 5000);
				sheet1.setColumnWidth(5, 5000);
				sheet1.setColumnWidth(6, 5000);
				sheet1.setColumnWidth(7, 5000);
				sheet1.setColumnWidth(8, 5000);
				sheet1.setColumnWidth(9, 5000);

				HSSFRow row1 = sheet1.createRow(1);
				HSSFCell cell1 = row1.createCell(4);
				cell1.setCellValue(new HSSFRichTextString(header));
				HSSFCellStyle cellStyle = workbook2.createCellStyle();
				HSSFFont hSSFFont = workbook2.createFont();
				hSSFFont.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont.setColor(HSSFColor.BLACK.index);
				cellStyle.setFont(hSSFFont);
				cell1.setCellStyle(cellStyle);
				// Style for row12
				HSSFCellStyle cellStyle2 = workbook2.createCellStyle();
				cellStyle2.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setBottomBorderColor(IndexedColors.BLACK.getIndex());//
				HSSFFont hSSFFont2 = workbook2.createFont();
				hSSFFont2.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont2.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle2.setFont(hSSFFont2);
				cellStyle2.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFCellStyle style = workbook2.createCellStyle();
				Font font = workbook2.createFont();
				font.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style.setFont(font);

				HSSFRow row2 = sheet1.createRow(2);
				row2.setHeightInPoints(40);

				row2.setRowStyle(cellStyle2);
				HSSFCell cell10 = row2.createCell(3);
				cell10.setCellValue(new HSSFRichTextString("From Date"));
				cell10.setCellStyle(cellStyle2);

				HSSFCell cell11 = row2.createCell(4);
				cell11.setCellValue(new HSSFRichTextString(fromDate1.toString()));
				cell11.setCellStyle(cellStyle2);

				HSSFCell cell12 = row2.createCell(5);
				cell12.setCellValue(new HSSFRichTextString("To Date"));
				cell12.setCellStyle(cellStyle2);

				HSSFCell cell13 = row2.createCell(6);
				cell13.setCellValue(new HSSFRichTextString(toDate1.toString()));
				cell13.setCellStyle(cellStyle2);

				HSSFRow row3 = sheet1.createRow(3);
				row3.setHeightInPoints(30);
				row3.setRowStyle(cellStyle2);

				HSSFCell cell20 = row3.createCell(0);
				cell20.setCellValue(new HSSFRichTextString("S.No"));
				cell20.setCellStyle(cellStyle2);

				HSSFCell cell21 = row3.createCell(1);
				cell21.setCellValue(new HSSFRichTextString("Patient ID"));
				cell21.setCellStyle(cellStyle2);

				HSSFCell cell22 = row3.createCell(2);
				cell22.setCellValue(new HSSFRichTextString("Patient Name"));
				cell22.setCellStyle(cellStyle2);

				HSSFCell cell23 = row3.createCell(3);
				cell23.setCellValue(new HSSFRichTextString("Nursing Station"));
				cell23.setCellStyle(cellStyle2);

				HSSFCell cell24 = row3.createCell(4);
				cell24.setCellValue(new HSSFRichTextString("Floor"));
				cell24.setCellStyle(cellStyle2);

				HSSFCell cell25 = row3.createCell(5);
				cell25.setCellValue(new HSSFRichTextString("Practitioner"));
				cell25.setCellStyle(cellStyle2);

				HSSFCell cell26 = row3.createCell(6);
				cell26.setCellValue(new HSSFRichTextString("Departemnt"));
				cell26.setCellStyle(cellStyle2);

				HSSFCell cell27 = row3.createCell(7);
				cell27.setCellValue(new HSSFRichTextString("Date"));
				cell27.setCellStyle(cellStyle2);

				HSSFCell cell28 = row3.createCell(8);
				cell28.setCellValue(new HSSFRichTextString("Total Amount(Rs.)"));
				cell28.setCellStyle(cellStyle2);

				HSSFCellStyle styleBed = workbook2.createCellStyle();
				HSSFFont styleBedFont = workbook2.createFont();
				styleBedFont.setFontName(HSSFFont.FONT_ARIAL);
				styleBedFont.setFontHeightInPoints((short) 12);
				styleBedFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				styleBedFont.setColor(HSSFColor.BLACK.index);
				styleBed.setFont(styleBedFont);

				int lastRow = sheet1.getLastRowNum() + 1;
				Integer sNo = 0;

				Iterator itr = list.iterator();

				if (list != null && list.size() > 0) {

					
					while (itr.hasNext()) {
						sNo = sNo + 1;
						Object obj[] = (Object[]) itr.next();
						if (obj != null) {
						} else {
						}
						if(obj[0]!=null){
							patientID	=obj[0].toString();
			            }else{
				            patientID="";	
					    }
					    if(obj.length>1 && obj[1]!=null){
							patientName = (String) obj[1];
						}
						if(obj.length>2 && obj[2]!=null){
							patientName	=	patientName + " "+ (String)obj[2];
						}
						patientName=patientName;
					
						if(obj.length>8 && obj[8]!=null){
							nursingStation=obj[8].toString();
						}else{
							
						}
						if(obj.length>9 && obj[9]!=null){
							floor=obj[9].toString();
					    }else{
					    }
						String title		=	"";
						String presBy		=	"";
						if(obj.length>10 && obj[10]!=null){
							title	=	obj[10].toString();
						}
						if(obj.length>3 && obj[3]!=null){
							presBy	=	(String)obj[3];
						}if(obj.length>4 && obj[4]!=null){
							presBy	=	presBy + " "+ (String)obj[4];
						}
						practitioner=title+" "+presBy;
						if(obj.length>5 && obj[5]!=null){
							department=obj[5].toString();
					    }else{
					    }
						if (obj.length > 6 && obj[6] != null) {
							date = util.convertDateFormat((Date) obj[6]);
						} else {
						}
						if(obj.length>7 && obj[7]!=null){
							String amt	=	df.format(obj[7]).toString();
							totalAmount=amt;
						} else {
							totalAmount = "0.00";
						}

						if (totalAmount != null && !totalAmount.equals("")) {
							TotalAmount = Double.parseDouble(totalAmount)+ TotalAmount;

						}
						HSSFRow row13 = sheet1.createRow(lastRow++);
						row13.setHeightInPoints(30);
						

						HSSFCell cell154 = row13.createCell(0);
						cell154.setCellValue(new HSSFRichTextString(sNo.toString()));

						HSSFCell cell155 = row13.createCell(1);
						cell155.setCellValue(new HSSFRichTextString(patientID.toString()));

						HSSFCell cell156 = row13.createCell(2);
						cell156.setCellValue(new HSSFRichTextString(patientName.toString()));

						HSSFCell cell157 = row13.createCell(3);
						cell157.setCellValue(new HSSFRichTextString(nursingStation.toString()));

						HSSFCell cell158 = row13.createCell(4);
						cell158.setCellValue(new HSSFRichTextString(floor.toString()));

						HSSFCell cell159 = row13.createCell(5);
						cell159.setCellValue(new HSSFRichTextString(practitioner.toString()));

						HSSFCell cell160 = row13.createCell(6);
						cell160.setCellValue(new HSSFRichTextString(department.toString()));

						HSSFCell cell161 = row13.createCell(7);
						cell161.setCellValue(new HSSFRichTextString(date.toString()));

						HSSFCell cell162 = row13.createCell(8);
						cell162.setCellValue(new HSSFRichTextString(totalAmount.toString()));

					}
				} else {
					HSSFRow row4 = sheet1.createRow(4);
					row3.setHeightInPoints(30);
					row3.setRowStyle(cellStyle2);

					HSSFCell cell29 = row4.createCell(6);
					cell29.setCellValue(new HSSFRichTextString("No       Data       Available"));
					cell29.setCellStyle(cellStyle2);
				}
				HSSFCellStyle style22 = workbook2.createCellStyle();
				Font fon22t = workbook2.createFont();
				fon22t.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style22.setFont(font);
				style22.setWrapText(false);

				HSSFCellStyle cellStyle22 = workbook2.createCellStyle();
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBottomBorderColor(IndexedColors.BLACK.getIndex());

				HSSFFont hSSFFont22 = workbook2.createFont();
				hSSFFont22.setFontName(HSSFFont.FONT_ARIAL);
				
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle22.setFont(hSSFFont2);
				cellStyle22.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				
				
				cellStyle22.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFRow row35 = sheet1.createRow(lastRow + 1);
				
				row35.setRowStyle(cellStyle2);

				HSSFCell cell157 = row35.createCell(7);
				cell157.setCellValue(new HSSFRichTextString(String.valueOf("Total")));
				cell157.setCellStyle(cellStyle22);

				HSSFCell cell158 = row35.createCell(8);
				cell158.setCellValue(new HSSFRichTextString(String.valueOf(df.format(TotalAmount))));
				cell158.setCellStyle(cellStyle2);

			} catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return workbook2;
		}

		public HSSFWorkbook generateopdDispndDetailedReportExcel(ArrayList list,HttpServletRequest request) {
			try {
				

				String patientID 							= "";
				String patientName 							= "";
				String practitioner 						= "";
				String department 							= "";
				String drug 								= "";
				String genericName 							= "";
				String batchNo 								= "";
				String totalAmount 							= "";
				String billNumber 							= "";
				String date 								= "";
				String givenBy 								= "";

				String fromDate1 							= "";
				String toDate1 								= "";
				
				if (request.getParameter("fromDate") != null) {
					fromDate1 = request.getParameter("fromDate");
				}
				if (request.getParameter("toDate") != null) {
					toDate1 = request.getParameter("toDate");
				}
				String header 						= "Opd Dispensed Detailed Report ";

				HSSFSheet sheet1 = workbook2.createSheet("opdDispndDetailedReportExcel");
				
				sheet1.setColumnWidth(1, 3000);
				sheet1.setColumnWidth(2, 5000);
				sheet1.setColumnWidth(3, 5000);
				sheet1.setColumnWidth(4, 5000);
				sheet1.setColumnWidth(5, 5000);
				sheet1.setColumnWidth(6, 5000);
				sheet1.setColumnWidth(7, 5000);
				sheet1.setColumnWidth(8, 5000);
				sheet1.setColumnWidth(9, 5000);
				sheet1.setColumnWidth(10, 5000);
				sheet1.setColumnWidth(11, 5000);

				HSSFRow row1 = sheet1.createRow(1);
				HSSFCell cell1 = row1.createCell(4);
				cell1.setCellValue(new HSSFRichTextString(header));
				HSSFCellStyle cellStyle = workbook2.createCellStyle();
				HSSFFont hSSFFont = workbook2.createFont();
				hSSFFont.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont.setColor(HSSFColor.BLACK.index);
				cellStyle.setFont(hSSFFont);
				cell1.setCellStyle(cellStyle);
				// Style for row12
				HSSFCellStyle cellStyle2 = workbook2.createCellStyle();
				cellStyle2.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setBottomBorderColor(IndexedColors.BLACK.getIndex());//
				HSSFFont hSSFFont2 = workbook2.createFont();
				hSSFFont2.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont2.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle2.setFont(hSSFFont2);
				cellStyle2.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFCellStyle style = workbook2.createCellStyle();
				Font font = workbook2.createFont();
				font.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style.setFont(font);

				HSSFRow row2 = sheet1.createRow(2);
				row2.setHeightInPoints(40);

				row2.setRowStyle(cellStyle2);
				HSSFCell cell10 = row2.createCell(3);
				cell10.setCellValue(new HSSFRichTextString("From Date"));
				cell10.setCellStyle(cellStyle2);

				HSSFCell cell11 = row2.createCell(4);
				cell11.setCellValue(new HSSFRichTextString(fromDate1.toString()));
				cell11.setCellStyle(cellStyle2);

				HSSFCell cell12 = row2.createCell(5);
				cell12.setCellValue(new HSSFRichTextString("To Date"));
				cell12.setCellStyle(cellStyle2);

				HSSFCell cell13 = row2.createCell(6);
				cell13.setCellValue(new HSSFRichTextString(toDate1.toString()));
				cell13.setCellStyle(cellStyle2);

				HSSFRow row3 = sheet1.createRow(3);
				row3.setHeightInPoints(30);
				row3.setRowStyle(cellStyle2);

				HSSFCell cell20 = row3.createCell(0);
				cell20.setCellValue(new HSSFRichTextString("S.No"));
				cell20.setCellStyle(cellStyle2);

				HSSFCell cell21 = row3.createCell(1);
				cell21.setCellValue(new HSSFRichTextString("Patient ID"));
				cell21.setCellStyle(cellStyle2);

				HSSFCell cell22 = row3.createCell(2);
				cell22.setCellValue(new HSSFRichTextString("Patient Name"));
				cell22.setCellStyle(cellStyle2);

				HSSFCell cell23 = row3.createCell(3);
				cell23.setCellValue(new HSSFRichTextString("Practitioner"));
				cell23.setCellStyle(cellStyle2);

				HSSFCell cell24 = row3.createCell(4);
				cell24.setCellValue(new HSSFRichTextString("Drug"));
				cell24.setCellStyle(cellStyle2);

				HSSFCell cell25 = row3.createCell(5);
				cell25.setCellValue(new HSSFRichTextString("Department"));
				cell25.setCellStyle(cellStyle2);

				HSSFCell cell26 = row3.createCell(6);
				cell26.setCellValue(new HSSFRichTextString("Generic Name"));
				cell26.setCellStyle(cellStyle2);

				HSSFCell cell27 = row3.createCell(7);
				cell27.setCellValue(new HSSFRichTextString("Batch No"));
				cell27.setCellStyle(cellStyle2);

				HSSFCell cell28 = row3.createCell(8);
				cell28.setCellValue(new HSSFRichTextString("Total Amount(Rs.)"));
				cell28.setCellStyle(cellStyle2);

				HSSFCell cell29 = row3.createCell(9);
				cell29.setCellValue(new HSSFRichTextString("Bill Number"));
				cell29.setCellStyle(cellStyle2);

				HSSFCell cell30 = row3.createCell(10);
				cell30.setCellValue(new HSSFRichTextString("Date"));
				cell30.setCellStyle(cellStyle2);

				HSSFCell cell31 = row3.createCell(11);
				cell31.setCellValue(new HSSFRichTextString("Given By"));
				cell31.setCellStyle(cellStyle2);

				HSSFCellStyle styleBed = workbook2.createCellStyle();
				HSSFFont styleBedFont = workbook2.createFont();
				styleBedFont.setFontName(HSSFFont.FONT_ARIAL);
				styleBedFont.setFontHeightInPoints((short) 12);
				styleBedFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				styleBedFont.setColor(HSSFColor.BLACK.index);
				styleBed.setFont(styleBedFont);

				int lastRow = sheet1.getLastRowNum() + 1;
				Integer sNo = 0;

				Iterator itr = list.iterator();

				if (list != null && list.size() > 0) {

					
					while (itr.hasNext()) {
						sNo = sNo + 1;
						Object obj[] = (Object[]) itr.next();

						if (obj != null) {
							if (obj.length > 1 && obj[0] != null) {
								patientID = obj[0].toString();
							}
							if (obj.length > 1 && obj[1] != null) {
								patientName = (String) obj[1];
							}
							if (obj.length > 2 && obj[2] != null) {
								patientName = patientName + " " + (String) obj[2];
							}
							String employeeName = "";
							String title = "";
							if (obj.length > 13 && obj[13] != null) {
								title = (String) obj[13];
							}
							if (obj.length > 3 && obj[3] != null) {
								employeeName = (String) obj[3];
							}
							if (obj.length > 4 && obj[4] != null) {
								employeeName = employeeName + " " + (String) obj[4];
							}
							practitioner = title + " " + employeeName;

							if (obj.length > 5 && obj[5] != null) {
								department = obj[5].toString();
							}

							if (obj.length > 6 && obj[6] != null) {
								drug = obj[6].toString();
							}

							if (obj.length > 7 && obj[7] != null) {
								genericName = obj[7].toString();
							}
							if (obj.length > 8 && obj[8] != null) {
								batchNo = obj[8].toString();
							}
							if (obj.length > 9 && obj[9] != null) {
								totalAmount = obj[9].toString();
							}
							if (obj.length > 10 && obj[10] != null) {
								billNumber = obj[10].toString();
							}
							if (obj.length > 11 && obj[11] != null) {
								date = obj[11].toString();
							}
							if (obj.length > 12 && obj[12] != null) {
								givenBy = obj[12].toString();
							}
						    }

						HSSFRow row13 = sheet1.createRow(lastRow++);
						row13.setHeightInPoints(30);
						

						HSSFCell cell154 = row13.createCell(0);
						cell154.setCellValue(new HSSFRichTextString(sNo.toString()));
						

						HSSFCell cell155 = row13.createCell(1);
						cell155.setCellValue(new HSSFRichTextString(patientID.toString()));
						

						HSSFCell cell156 = row13.createCell(2);
						cell156.setCellValue(new HSSFRichTextString(patientName.toString()));

						HSSFCell cell157 = row13.createCell(3);
						cell157.setCellValue(new HSSFRichTextString(practitioner.toString()));

						HSSFCell cell158 = row13.createCell(4);
						cell158.setCellValue(new HSSFRichTextString(department.toString()));

						HSSFCell cell159 = row13.createCell(5);
						cell159.setCellValue(new HSSFRichTextString(drug.toString()));

						HSSFCell cell160 = row13.createCell(6);
						cell160.setCellValue(new HSSFRichTextString(genericName.toString()));

						HSSFCell cell161 = row13.createCell(7);
						cell161.setCellValue(new HSSFRichTextString(batchNo.toString()));

						HSSFCell cell162 = row13.createCell(8);
						cell162.setCellValue(new HSSFRichTextString(totalAmount.toString()));

						HSSFCell cell163 = row13.createCell(9);
						cell163.setCellValue(new HSSFRichTextString(billNumber.toString()));

						HSSFCell cell164 = row13.createCell(10);
						cell164.setCellValue(new HSSFRichTextString(date.toString()));

						HSSFCell cell165 = row13.createCell(11);
						cell165.setCellValue(new HSSFRichTextString(givenBy.toString()));

					}
				    } else {
					HSSFRow row4 = sheet1.createRow(4);
					row3.setHeightInPoints(30);
					row3.setRowStyle(cellStyle2);

					HSSFCell cell32 = row4.createCell(6);
					cell32.setCellValue(new HSSFRichTextString("No       Data       Available"));
					cell32.setCellStyle(cellStyle2);
				}

				HSSFCellStyle style22 = workbook2.createCellStyle();
				Font fon22t = workbook2.createFont();
				fon22t.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style22.setFont(font);
				style22.setWrapText(false);

				HSSFCellStyle cellStyle22 = workbook2.createCellStyle();
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBottomBorderColor(IndexedColors.BLACK.getIndex());

				HSSFFont hSSFFont22 = workbook2.createFont();
				hSSFFont22.setFontName(HSSFFont.FONT_ARIAL);
				
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle22.setFont(hSSFFont2);
				cellStyle22.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				
				
				cellStyle22.setTopBorderColor(IndexedColors.BLACK.getIndex());

			} catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return workbook2;

		}

		public Workbook generateipdPrescVsDispExcel(ArrayList list,HttpServletRequest request) {
			try {
				

				String patientID                          = "";
				String patientName                        = "";
				String nursingStation                     = "";
				String floor                              = "";
				String practitioner                       = "";
				String department                         = "";
				String prescribedDrug                     = "";
				String qty                                = "";
				String prescribedDateTime                 = "";
				String dispensedDrug                      = "";
				String qty1                               = "";
				String dispensedDateTime                  = "";
				String pendingQty                         = "";
				String batchNo                            = "";
				String expDate                            = "";
				String totalAmount                        = "";
				DecimalFormat df                          = new DecimalFormat("#0.00");

				double TotalAmount                        = 0.00;
				String fromDate1                          = "";
				String toDate1                            = "";
				
				if (request.getParameter("fromDate") != null) {
					fromDate1 = request.getParameter("fromDate");
				}
				if (request.getParameter("toDate") != null) {
					toDate1 = request.getParameter("toDate");
				}
			
				String header = "Ipd Prescription Vs Dispensed Report ";

				SimpleDateFormat sdf = new SimpleDateFormat("dd:MMM:yyyy");

				HSSFSheet sheet1 = workbook2.createSheet("ipdPrescVsDispExcel");

				sheet1.setColumnWidth(1, 3000);
				sheet1.setColumnWidth(2, 5000);
				sheet1.setColumnWidth(3, 5000);
				sheet1.setColumnWidth(4, 5000);
				sheet1.setColumnWidth(5, 5000);
				sheet1.setColumnWidth(6, 5000);
				sheet1.setColumnWidth(7, 5000);
				sheet1.setColumnWidth(8, 5000);
				sheet1.setColumnWidth(9, 5000);
				sheet1.setColumnWidth(10, 5000);
				sheet1.setColumnWidth(11, 5000);
				sheet1.setColumnWidth(12, 5000);
				sheet1.setColumnWidth(13, 5000);
				sheet1.setColumnWidth(14, 5000);
				sheet1.setColumnWidth(15, 5000);
				sheet1.setColumnWidth(16, 5000);
				sheet1.setColumnWidth(17, 5000);

				HSSFRow row1 = sheet1.createRow(1);
				HSSFCell cell1 = row1.createCell(4);
				cell1.setCellValue(new HSSFRichTextString(header));
				HSSFCellStyle cellStyle = workbook2.createCellStyle();
				HSSFFont hSSFFont = workbook2.createFont();
				hSSFFont.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont.setColor(HSSFColor.BLACK.index);
				cellStyle.setFont(hSSFFont);
				cell1.setCellStyle(cellStyle);
				// Style for row12
				HSSFCellStyle cellStyle2 = workbook2.createCellStyle();
				cellStyle2.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setBottomBorderColor(IndexedColors.BLACK.getIndex());//
				HSSFFont hSSFFont2 = workbook2.createFont();
				hSSFFont2.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont2.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle2.setFont(hSSFFont2);
				cellStyle2.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFCellStyle style = workbook2.createCellStyle();
				Font font = workbook2.createFont();
				font.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style.setFont(font);

				HSSFRow row2 = sheet1.createRow(2);
				row2.setHeightInPoints(40);

				row2.setRowStyle(cellStyle2);
				HSSFCell cell10 = row2.createCell(3);
				cell10.setCellValue(new HSSFRichTextString("From Date"));
				cell10.setCellStyle(cellStyle2);

				HSSFCell cell11 = row2.createCell(4);
				cell11.setCellValue(new HSSFRichTextString(fromDate1.toString()));
				cell11.setCellStyle(cellStyle2);

				HSSFCell cell12 = row2.createCell(5);
				cell12.setCellValue(new HSSFRichTextString("To Date"));
				cell12.setCellStyle(cellStyle2);

				HSSFCell cell13 = row2.createCell(6);
				cell13.setCellValue(new HSSFRichTextString(toDate1.toString()));
				cell13.setCellStyle(cellStyle2);

				HSSFRow row3 = sheet1.createRow(3);
				row3.setHeightInPoints(30);
				row3.setRowStyle(cellStyle2);

				HSSFCell cell20 = row3.createCell(0);
				cell20.setCellValue(new HSSFRichTextString("S.No"));
				cell20.setCellStyle(cellStyle2);

				HSSFCell cell21 = row3.createCell(1);
				cell21.setCellValue(new HSSFRichTextString("Patient ID"));
				cell21.setCellStyle(cellStyle2);

				HSSFCell cell22 = row3.createCell(2);
				cell22.setCellValue(new HSSFRichTextString("Patient Name"));
				cell22.setCellStyle(cellStyle2);

				HSSFCell cell23 = row3.createCell(3);
				cell23.setCellValue(new HSSFRichTextString("Nursing Station( code )"));
				cell23.setCellStyle(cellStyle2);

				HSSFCell cell24 = row3.createCell(4);
				cell24.setCellValue(new HSSFRichTextString("Floor"));
				cell24.setCellStyle(cellStyle2);

				HSSFCell cell25 = row3.createCell(5);
				cell25.setCellValue(new HSSFRichTextString("Practitioner"));
				cell25.setCellStyle(cellStyle2);

				HSSFCell cell26 = row3.createCell(6);
				cell26.setCellValue(new HSSFRichTextString("Department"));
				cell26.setCellStyle(cellStyle2);

				HSSFCell cell27 = row3.createCell(7);
				cell27.setCellValue(new HSSFRichTextString("Prescribed Drug"));
				cell27.setCellStyle(cellStyle2);

				HSSFCell cell28 = row3.createCell(8);
				cell28.setCellValue(new HSSFRichTextString("Qty"));
				cell28.setCellStyle(cellStyle2);

				HSSFCell cell29 = row3.createCell(9);
				cell29.setCellValue(new HSSFRichTextString("Prescribed Date/Time"));
				cell29.setCellStyle(cellStyle2);

				HSSFCell cell30 = row3.createCell(10);
				cell30.setCellValue(new HSSFRichTextString("Dispensed Drug"));
				cell30.setCellStyle(cellStyle2);

				HSSFCell cell31 = row3.createCell(11);
				cell31.setCellValue(new HSSFRichTextString("Qty"));
				cell31.setCellStyle(cellStyle2);

				HSSFCell cell32 = row3.createCell(12);
				cell32.setCellValue(new HSSFRichTextString("Dispensed Date/Time"));
				cell32.setCellStyle(cellStyle2);

				HSSFCell cell33 = row3.createCell(13);
				cell33.setCellValue(new HSSFRichTextString("Pending Qty"));
				cell33.setCellStyle(cellStyle2);

				HSSFCell cell34 = row3.createCell(14);
				cell34.setCellValue(new HSSFRichTextString("Batch No"));
				cell34.setCellStyle(cellStyle2);

				HSSFCell cell35 = row3.createCell(15);
				cell35.setCellValue(new HSSFRichTextString("Exp Date"));
				cell35.setCellStyle(cellStyle2);

				HSSFCell cell36 = row3.createCell(16);
				cell36.setCellValue(new HSSFRichTextString("Total Amount(Rs.)"));
				cell36.setCellStyle(cellStyle2);

				HSSFCellStyle styleBed = workbook2.createCellStyle();
				HSSFFont styleBedFont = workbook2.createFont();
				styleBedFont.setFontName(HSSFFont.FONT_ARIAL);
				styleBedFont.setFontHeightInPoints((short) 12);
				styleBedFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				styleBedFont.setColor(HSSFColor.BLACK.index);
				styleBed.setFont(styleBedFont);

				int lastRow = sheet1.getLastRowNum() + 1;
				Integer sNo = 0;

				Iterator itr = list.iterator();

				if (list != null && list.size() > 0) {

					
					while (itr.hasNext()) {
						sNo = sNo + 1;
						Object obj[] = (Object[]) itr.next();

						if (obj.length > 0 && obj[0] != null) {
							patientID = obj[0].toString();
						}
						if (obj.length > 1 && obj[1] != null) {
							patientName = (String) obj[1];
						}
						if (obj.length > 2 && obj[2] != null) {
							patientName = patientName + " " + (String) obj[2];
						} else {
							patientName = "";
						}
						if (obj.length > 6 && obj[6] != null) {
							nursingStation = obj[6].toString();
						} else {
							nursingStation = "";
						}
						if (obj.length > 7 && obj[7] != null) {
							floor = obj[7].toString();
						} else {
							floor = "";
						}
						String employeeName = "";
						String title = "";
						if (obj.length > 19 && obj[19] != null) {
							title = (String) obj[19];
						}
						if (obj.length > 3 && obj[3] != null) {
							employeeName = (String) obj[3];
						}
						if (obj.length > 4 && obj[4] != null) {
							employeeName = employeeName + " " + (String) obj[4];
						}
						practitioner = title + " " + employeeName;

						if (obj.length > 5 && obj[5] != null) {
							department = obj[5].toString();
						}
						
						if (obj.length > 8 && obj[8] != null) {
							prescribedDrug = obj[8].toString();
						}if(obj.length>9 && obj[9]!=null){
							qty=obj[9].toString();
				        }else{
					       qty="";			
					    }
						if (obj.length > 10 && obj[10] != null) {
							prescribedDateTime = obj[10].toString();
						}
						if (obj.length > 11 && obj[11] != null) {
							dispensedDrug = obj[11].toString();
						}
						if (obj.length > 12 && obj[12] != null) {
							qty1 = obj[12].toString();
						}
						if (obj.length > 13 && obj[13] != null) {
							dispensedDateTime = obj[13].toString();
						}
						if (obj.length > 14 && obj[14] != null) {
							pendingQty = obj[14].toString();
						}
						if (obj.length > 15 && obj[15] != null) {
							batchNo = obj[15].toString();
						}
						if (obj.length > 16 && obj[16] != null) {
							expDate = sdf.format((Date) obj[16]);
						}
						if (obj.length > 17 && obj[17] != null) {
							totalAmount = df.format(obj[17]).toString();
						} else {
							totalAmount = "0.00";
						}
						if (totalAmount != null && !totalAmount.equals("")) {
							TotalAmount = Double.parseDouble(totalAmount)+ TotalAmount;
						}
						HSSFRow row13 = sheet1.createRow(lastRow++);
						row13.setHeightInPoints(30);
						

						HSSFCell cell154 = row13.createCell(0);
						cell154.setCellValue(new HSSFRichTextString(sNo.toString()));

						HSSFCell cell155 = row13.createCell(1);
						cell155.setCellValue(new HSSFRichTextString(patientID.toString()));

						HSSFCell cell156 = row13.createCell(2);
						cell156.setCellValue(new HSSFRichTextString(patientName.toString()));

						HSSFCell cell157 = row13.createCell(3);
						cell157.setCellValue(new HSSFRichTextString(nursingStation.toString()));

						HSSFCell cell158 = row13.createCell(4);
						cell158.setCellValue(new HSSFRichTextString(floor.toString()));

						HSSFCell cell159 = row13.createCell(5);
						cell159.setCellValue(new HSSFRichTextString(practitioner.toString()));

						HSSFCell cell160 = row13.createCell(6);
						cell160.setCellValue(new HSSFRichTextString(department.toString()));

						HSSFCell cell161 = row13.createCell(7);
						cell161.setCellValue(new HSSFRichTextString(prescribedDrug.toString()));

						HSSFCell cell162 = row13.createCell(8);
						cell162.setCellValue(new HSSFRichTextString(qty.toString()));

						HSSFCell cell163 = row13.createCell(9);
						cell163.setCellValue(new HSSFRichTextString(prescribedDateTime.toString()));

						HSSFCell cell164 = row13.createCell(10);
						cell164.setCellValue(new HSSFRichTextString(dispensedDrug.toString()));

						HSSFCell cell165 = row13.createCell(11);
						cell165.setCellValue(new HSSFRichTextString(qty1.toString()));

						HSSFCell cell166 = row13.createCell(12);
						cell166.setCellValue(new HSSFRichTextString(dispensedDateTime.toString()));

						HSSFCell cell167 = row13.createCell(13);
						cell167.setCellValue(new HSSFRichTextString(pendingQty.toString()));

						HSSFCell cell168 = row13.createCell(14);
						cell168.setCellValue(new HSSFRichTextString(batchNo.toString()));

						HSSFCell cell169 = row13.createCell(15);
						cell169.setCellValue(new HSSFRichTextString(expDate.toString()));

						HSSFCell cell170 = row13.createCell(16);
						cell170.setCellValue(new HSSFRichTextString(totalAmount.toString()));
					}
				    } else {
					HSSFRow row4 = sheet1.createRow(4);
					row3.setHeightInPoints(30);
					row3.setRowStyle(cellStyle2);

					HSSFCell cell37 = row4.createCell(6);
					cell37.setCellValue(new HSSFRichTextString("No       Data       Available"));
					cell37.setCellStyle(cellStyle2);
				    }

				HSSFCellStyle style22 = workbook2.createCellStyle();
				Font fon22t = workbook2.createFont();
				fon22t.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style22.setFont(font);
				style22.setWrapText(false);

				HSSFCellStyle cellStyle22 = workbook2.createCellStyle();
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBottomBorderColor(IndexedColors.BLACK.getIndex());

				HSSFFont hSSFFont22 = workbook2.createFont();
				hSSFFont22.setFontName(HSSFFont.FONT_ARIAL);
				
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle22.setFont(hSSFFont2);
				cellStyle22.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				
				
				cellStyle22.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFRow row35 = sheet1.createRow(lastRow + 1);
				
				row35.setRowStyle(cellStyle2);

				HSSFCell cell157 = row35.createCell(15);
				cell157.setCellValue(new HSSFRichTextString(String.valueOf("Total")));
				cell157.setCellStyle(cellStyle22);

				HSSFCell cell158 = row35.createCell(16);
				cell158.setCellValue(new HSSFRichTextString(String.valueOf(TotalAmount)));
				cell158.setCellStyle(cellStyle2);

			} catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return workbook2;
		}

		public HSSFWorkbook generateopdDrugsPendingExcel(ArrayList list,HttpServletRequest request) {
			try {
				

				String patientID 							= "";
				String patientName 							= "";
				String practitioner 						= "";
				String department 							= "";
				String pendingDrug 							= "";
				String quantity 							= "";
				String date 								= "";

				String fromDate1 							= "";
				String toDate1 								= "";
				
				if (request.getParameter("fromDate") != null) {
					fromDate1 = request.getParameter("fromDate");
				}
				if (request.getParameter("toDate") != null) {
					toDate1 = request.getParameter("toDate");
				}

				String header 								= "Opd Drugs Pending Report";

				SimpleDateFormat sdf = new SimpleDateFormat("dd:MMM:yyyy");
				HSSFSheet sheet1 = workbook2.createSheet("generateopdDrugsPendingExcel");
				
				sheet1.setColumnWidth(1, 3000);
				sheet1.setColumnWidth(2, 5000);
				sheet1.setColumnWidth(3, 5000);
				sheet1.setColumnWidth(4, 5000);
				sheet1.setColumnWidth(5, 5000);
				sheet1.setColumnWidth(6, 5000);
				sheet1.setColumnWidth(7, 5000);
				sheet1.setColumnWidth(8, 5000);

				HSSFRow row1 = sheet1.createRow(1);
				HSSFCell cell1 = row1.createCell(4);
				cell1.setCellValue(new HSSFRichTextString(header));
				HSSFCellStyle cellStyle = workbook2.createCellStyle();
				HSSFFont hSSFFont = workbook2.createFont();
				hSSFFont.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont.setColor(HSSFColor.BLACK.index);
				cellStyle.setFont(hSSFFont);
				cell1.setCellStyle(cellStyle);
				// Style for row12
				HSSFCellStyle cellStyle2 = workbook2.createCellStyle();
				cellStyle2.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setBottomBorderColor(IndexedColors.BLACK.getIndex());//
				HSSFFont hSSFFont2 = workbook2.createFont();
				hSSFFont2.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont2.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle2.setFont(hSSFFont2);
				cellStyle2.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFCellStyle style = workbook2.createCellStyle();
				Font font = workbook2.createFont();
				font.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style.setFont(font);

				HSSFRow row2 = sheet1.createRow(2);
				row2.setHeightInPoints(40);

				row2.setRowStyle(cellStyle2);
				HSSFCell cell10 = row2.createCell(3);
				cell10.setCellValue(new HSSFRichTextString("From Date"));
				cell10.setCellStyle(cellStyle2);

				HSSFCell cell11 = row2.createCell(4);
				cell11.setCellValue(new HSSFRichTextString(fromDate1.toString()));
				cell11.setCellStyle(cellStyle2);

				HSSFCell cell12 = row2.createCell(5);
				cell12.setCellValue(new HSSFRichTextString("To Date"));
				cell12.setCellStyle(cellStyle2);

				HSSFCell cell13 = row2.createCell(6);
				cell13.setCellValue(new HSSFRichTextString(toDate1.toString()));
				cell13.setCellStyle(cellStyle2);

				HSSFRow row3 = sheet1.createRow(3);
				row3.setHeightInPoints(30);
				row3.setRowStyle(cellStyle2);

				HSSFCell cell20 = row3.createCell(0);
				cell20.setCellValue(new HSSFRichTextString("S.No"));
				cell20.setCellStyle(cellStyle2);

				HSSFCell cell21 = row3.createCell(1);
				cell21.setCellValue(new HSSFRichTextString("Patient ID"));
				cell21.setCellStyle(cellStyle2);

				HSSFCell cell22 = row3.createCell(2);
				cell22.setCellValue(new HSSFRichTextString("Patient Name"));
				cell22.setCellStyle(cellStyle2);

				HSSFCell cell23 = row3.createCell(3);
				cell23.setCellValue(new HSSFRichTextString("Practitioner"));
				cell23.setCellStyle(cellStyle2);

				HSSFCell cell24 = row3.createCell(4);
				cell24.setCellValue(new HSSFRichTextString("Department"));
				cell24.setCellStyle(cellStyle2);

				HSSFCell cell25 = row3.createCell(5);
				cell25.setCellValue(new HSSFRichTextString("Pending Drug"));
				cell25.setCellStyle(cellStyle2);

				HSSFCell cell26 = row3.createCell(6);
				cell26.setCellValue(new HSSFRichTextString("Quantity"));
				cell26.setCellStyle(cellStyle2);

				HSSFCell cell27 = row3.createCell(7);
				cell27.setCellValue(new HSSFRichTextString("Date"));
				cell27.setCellStyle(cellStyle2);

				HSSFCellStyle styleBed = workbook2.createCellStyle();
				HSSFFont styleBedFont = workbook2.createFont();
				styleBedFont.setFontName(HSSFFont.FONT_ARIAL);
				styleBedFont.setFontHeightInPoints((short) 12);
				styleBedFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				styleBedFont.setColor(HSSFColor.BLACK.index);
				styleBed.setFont(styleBedFont);

				int lastRow = sheet1.getLastRowNum() + 1;
				Integer sNo = 0;

				Iterator itr = list.iterator();

				if (list != null && list.size() > 0) {

					
					while (itr.hasNext()) {
						sNo = sNo + 1;
						Object obj[] = (Object[]) itr.next();
						    {
							if (obj.length > 0 && obj[0] != null) {
								patientID = obj[0].toString();
							} else {
							}
							if (obj.length > 1 && obj[1] != null) {
								patientName = (String) obj[1];
							}
							if (obj.length > 2 && obj[2] != null) {
								patientName = patientName + " " + (String) obj[2];
							}
							   patientName = patientName;
							   String employeeName = "";
							   String title = "";
							if (obj.length > 9 && obj[9] != null) {
								title = (String) obj[9];
							}
							if (obj.length > 3 && obj[3] != null) {
								employeeName = (String) obj[3];
							}
							if (obj.length > 4 && obj[4] != null) {
								employeeName = employeeName + " " + (String) obj[4];
							}
							    practitioner = title + " " + employeeName;

							if (obj.length > 5 && obj[5] != null) {
								department = obj[5].toString();
							} else {
							}
							if (obj.length > 6 && obj[6] != null) {
								pendingDrug = obj[6].toString();
							} else {
							}
							if (obj.length > 7 && obj[7] != null) {
								quantity = obj[7].toString();
							} else {
							}
							if (obj.length > 8 && obj[8] != null) {
								date = sdf.format((Date) obj[8]);
							} else {
							}
						    }

						HSSFRow row13 = sheet1.createRow(lastRow++);
						row13.setHeightInPoints(30);
						

						HSSFCell cell154 = row13.createCell(0);
						cell154.setCellValue(new HSSFRichTextString(sNo.toString()));
						

						HSSFCell cell155 = row13.createCell(1);
						cell155.setCellValue(new HSSFRichTextString(patientID.toString()));
						

						HSSFCell cell156 = row13.createCell(2);
						cell156.setCellValue(new HSSFRichTextString(patientName.toString()));

						HSSFCell cell157 = row13.createCell(3);
						cell157.setCellValue(new HSSFRichTextString(practitioner.toString()));

						HSSFCell cell158 = row13.createCell(4);
						cell158.setCellValue(new HSSFRichTextString(department.toString()));

						HSSFCell cell159 = row13.createCell(5);
						cell159.setCellValue(new HSSFRichTextString(pendingDrug.toString()));

						HSSFCell cell160 = row13.createCell(6);
						cell160.setCellValue(new HSSFRichTextString(quantity.toString()));

						HSSFCell cell161 = row13.createCell(7);
						cell161.setCellValue(new HSSFRichTextString(date.toString()));
					}
				    } else {
					    HSSFRow row4 = sheet1.createRow(4);
					    row3.setHeightInPoints(30);
					    row3.setRowStyle(cellStyle2);

					   HSSFCell cell28 = row4.createCell(6);
					   cell28.setCellValue(new HSSFRichTextString("No       Data       Available"));
					   cell28.setCellStyle(cellStyle2);
				}
				HSSFCellStyle style22 = workbook2.createCellStyle();
				Font fon22t = workbook2.createFont();
				fon22t.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style22.setFont(font);
				style22.setWrapText(false);

				HSSFCellStyle cellStyle22 = workbook2.createCellStyle();
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBottomBorderColor(IndexedColors.BLACK.getIndex());

				HSSFFont hSSFFont22 = workbook2.createFont();
				hSSFFont22.setFontName(HSSFFont.FONT_ARIAL);
				
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle22.setFont(hSSFFont2);
				cellStyle22.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				
				
				cellStyle22.setTopBorderColor(IndexedColors.BLACK.getIndex());

			} catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return workbook2;

		}

		public Workbook generateipdDrugsPendingExcel(ArrayList list,HttpServletRequest request) {
			try {
				

				String patientID 						= "";
				String patientName 						= "";
				String nursingStation 					= "";
				String floor 							= "";
				String practitioner 					= "";
				String department 						= "";
				String pendingDrug 						= "";
				String quantity 						= "";
				String date 							= "";

				String fromDate1 						= "";
				String toDate1 							= "";
				
				if (request.getParameter("fromDate") != null) {
					fromDate1 = request.getParameter("fromDate");
				}
				if (request.getParameter("toDate") != null) {
					toDate1 = request.getParameter("toDate");
				}
				String header 							= "Ipd Drugs Pending Report ";

				SimpleDateFormat sdf = new SimpleDateFormat("dd:MMM:yyyy");

				HSSFSheet sheet1 = workbook2.createSheet("generateipdDrugsPendingExcel");
				
				sheet1.setColumnWidth(1, 3000);
				sheet1.setColumnWidth(2, 5000);
				sheet1.setColumnWidth(3, 5000);
				sheet1.setColumnWidth(4, 5000);
				sheet1.setColumnWidth(5, 5000);
				sheet1.setColumnWidth(6, 5000);
				sheet1.setColumnWidth(7, 5000);
				sheet1.setColumnWidth(8, 5000);
				sheet1.setColumnWidth(9, 5000);
				sheet1.setColumnWidth(10, 5000);

				HSSFRow row1 = sheet1.createRow(1);
				HSSFCell cell1 = row1.createCell(4);
				cell1.setCellValue(new HSSFRichTextString(header));
				HSSFCellStyle cellStyle = workbook2.createCellStyle();
				HSSFFont hSSFFont = workbook2.createFont();
				hSSFFont.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont.setColor(HSSFColor.BLACK.index);
				cellStyle.setFont(hSSFFont);
				cell1.setCellStyle(cellStyle);
				// Style for row12
				HSSFCellStyle cellStyle2 = workbook2.createCellStyle();
				cellStyle2.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setBottomBorderColor(IndexedColors.BLACK.getIndex());//
				HSSFFont hSSFFont2 = workbook2.createFont();
				hSSFFont2.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont2.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle2.setFont(hSSFFont2);
				cellStyle2.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFCellStyle style = workbook2.createCellStyle();
				Font font = workbook2.createFont();
				font.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style.setFont(font);

				HSSFRow row2 = sheet1.createRow(2);
				row2.setHeightInPoints(40);

				row2.setRowStyle(cellStyle2);
				HSSFCell cell10 = row2.createCell(3);
				cell10.setCellValue(new HSSFRichTextString("From Date"));
				cell10.setCellStyle(cellStyle2);

				HSSFCell cell11 = row2.createCell(4);
				cell11.setCellValue(new HSSFRichTextString(fromDate1.toString()));
				cell11.setCellStyle(cellStyle2);

				HSSFCell cell12 = row2.createCell(5);
				cell12.setCellValue(new HSSFRichTextString("To Date"));
				cell12.setCellStyle(cellStyle2);

				HSSFCell cell13 = row2.createCell(6);
				cell13.setCellValue(new HSSFRichTextString(toDate1.toString()));
				cell13.setCellStyle(cellStyle2);

				HSSFRow row3 = sheet1.createRow(3);
				row3.setHeightInPoints(30);
				row3.setRowStyle(cellStyle2);

				HSSFCell cell20 = row3.createCell(0);
				cell20.setCellValue(new HSSFRichTextString("S.No"));
				cell20.setCellStyle(cellStyle2);

				HSSFCell cell21 = row3.createCell(1);
				cell21.setCellValue(new HSSFRichTextString("Patient ID"));
				cell21.setCellStyle(cellStyle2);

				HSSFCell cell22 = row3.createCell(2);
				cell22.setCellValue(new HSSFRichTextString("Patient Name"));
				cell22.setCellStyle(cellStyle2);

				HSSFCell cell23 = row3.createCell(3);
				cell23.setCellValue(new HSSFRichTextString("Nursing Station(code)"));
				cell23.setCellStyle(cellStyle2);

				HSSFCell cell24 = row3.createCell(4);
				cell24.setCellValue(new HSSFRichTextString("Floor"));
				cell24.setCellStyle(cellStyle2);

				HSSFCell cell25 = row3.createCell(5);
				cell25.setCellValue(new HSSFRichTextString("Practitioner"));
				cell25.setCellStyle(cellStyle2);

				HSSFCell cell26 = row3.createCell(6);
				cell26.setCellValue(new HSSFRichTextString("Department"));
				cell26.setCellStyle(cellStyle2);

				HSSFCell cell27 = row3.createCell(7);
				cell27.setCellValue(new HSSFRichTextString("Pending Drug"));
				cell27.setCellStyle(cellStyle2);

				HSSFCell cell28 = row3.createCell(8);
				cell28.setCellValue(new HSSFRichTextString("Quantity"));
				cell28.setCellStyle(cellStyle2);

				HSSFCell cell29 = row3.createCell(9);
				cell29.setCellValue(new HSSFRichTextString("Date"));
				cell29.setCellStyle(cellStyle2);

				HSSFCellStyle styleBed = workbook2.createCellStyle();
				HSSFFont styleBedFont = workbook2.createFont();
				styleBedFont.setFontName(HSSFFont.FONT_ARIAL);
				styleBedFont.setFontHeightInPoints((short) 12);
				styleBedFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				styleBedFont.setColor(HSSFColor.BLACK.index);
				styleBed.setFont(styleBedFont);

				int lastRow = sheet1.getLastRowNum() + 1;
				Integer sNo = 0;

				Iterator itr = list.iterator();

				if (list != null && list.size() > 0) {

					
					while (itr.hasNext()) {
						sNo = sNo + 1;
						Object obj[] = (Object[]) itr.next();

						{
							if (obj.length > 0 && obj[0] != null) {
								patientID = obj[0].toString();
							} else {
							}
							if (obj.length > 1 && obj[1] != null) {
								patientName = (String) obj[1];
							}
							if (obj.length > 2 && obj[2] != null) {
								patientName = patientName + " " + (String) obj[2];
							}
							patientName = patientName;

							if (obj.length > 6 && obj[6] != null) {
								nursingStation = obj[6].toString();
							} else {
							}
							if (obj.length > 7 && obj[7] != null) {
								floor = obj[7].toString();
							} else {
							}
							    String employeeName = "";
							    String title = "";
							if (obj.length > 11 && obj[11] != null) {
								title = (String) obj[11];
							}
							if (obj.length > 3 && obj[3] != null) {
								employeeName = (String) obj[3];
							}
							if (obj.length > 4 && obj[4] != null) {
								employeeName = employeeName + " " + (String) obj[4];
							}
							practitioner = title + " " + employeeName;

							if (obj.length > 5 && obj[5] != null) {
								department = obj[5].toString();
							} else {
							}
							if (obj.length > 8 && obj[8] != null) {
								pendingDrug = obj[8].toString();
							} else {
							}
							if (obj.length > 9 && obj[9] != null) {
								quantity = obj[9].toString();
							} else {
							}
							if (obj.length > 10 && obj[10] != null) {
								date = sdf.format((Date) obj[10]);
							} else {
							}
						    }

						HSSFRow row13 = sheet1.createRow(lastRow++);
						row13.setHeightInPoints(30);
						

						HSSFCell cell154 = row13.createCell(0);
						cell154.setCellValue(new HSSFRichTextString(sNo.toString()));
						

						HSSFCell cell155 = row13.createCell(1);
						cell155.setCellValue(new HSSFRichTextString(patientID.toString()));
						

						HSSFCell cell156 = row13.createCell(2);
						cell156.setCellValue(new HSSFRichTextString(patientName.toString()));

						HSSFCell cell157 = row13.createCell(3);
						cell157.setCellValue(new HSSFRichTextString(nursingStation.toString()));

						HSSFCell cell158 = row13.createCell(4);
						cell158.setCellValue(new HSSFRichTextString(floor.toString()));

						HSSFCell cell159 = row13.createCell(5);
						cell159.setCellValue(new HSSFRichTextString(practitioner.toString()));

						HSSFCell cell160 = row13.createCell(6);
						cell160.setCellValue(new HSSFRichTextString(department.toString()));

						HSSFCell cell161 = row13.createCell(7);
						cell161.setCellValue(new HSSFRichTextString(pendingDrug.toString()));

						HSSFCell cell162 = row13.createCell(8);
						cell162.setCellValue(new HSSFRichTextString(quantity.toString()));

						HSSFCell cell163 = row13.createCell(9);
						cell163.setCellValue(new HSSFRichTextString(date.toString()));
				        }
				        } else {
					    HSSFRow row4 = sheet1.createRow(4);
					    row3.setHeightInPoints(30);
					    row3.setRowStyle(cellStyle2);

					    HSSFCell cell30 = row4.createCell(6);
					    cell30.setCellValue(new HSSFRichTextString("No       Data       Available"));
					    cell30.setCellStyle(cellStyle2);
				}

				HSSFCellStyle style22 = workbook2.createCellStyle();
				Font fon22t = workbook2.createFont();
				fon22t.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style22.setFont(font);
				style22.setWrapText(false);

				HSSFCellStyle cellStyle22 = workbook2.createCellStyle();
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBottomBorderColor(IndexedColors.BLACK.getIndex());

				HSSFFont hSSFFont22 = workbook2.createFont();
				hSSFFont22.setFontName(HSSFFont.FONT_ARIAL);
				
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle22.setFont(hSSFFont2);
				cellStyle22.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				
				
				cellStyle22.setTopBorderColor(IndexedColors.BLACK.getIndex());

			} catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return workbook2;

		}

		public HSSFWorkbook generateopdDiscountSalesReportExcel(ArrayList list,HttpServletRequest request) {
			try {
				

				String patientID 							= "";
				String patientName 							= "";
				String practitioner 						= "";
				String department 							= "";
				String billNumber 							= "";
				String totalAmount 							= "";
				String discountAmount 						= "";
				String reason 								= "";
				String date 								= "";
				String userName 							= "";
				DecimalFormat df 							= new DecimalFormat("#0.00");

				double TotalAmount 							= 0.00;
				double DiscountAmount 						= 0.00;

				String fromDate1 							= "";
				String toDate1 								= "";
				
				if (request.getParameter("fromDate") != null) {
					fromDate1 = request.getParameter("fromDate");
				}
				if (request.getParameter("toDate") != null) {
					toDate1 = request.getParameter("toDate");
				}
				String header 						= "Opd Discount Sales Report ";

																SimpleDateFormat sdf = new SimpleDateFormat("dd:MMM:yyyy");
				HSSFSheet sheet1 = workbook2.createSheet("generateopdDiscountSalesReportExcel");
				
				sheet1.setColumnWidth(1, 3000);
				sheet1.setColumnWidth(2, 5000);
				sheet1.setColumnWidth(3, 5000);
				sheet1.setColumnWidth(4, 5000);
				sheet1.setColumnWidth(5, 5000);
				sheet1.setColumnWidth(6, 5000);
				sheet1.setColumnWidth(7, 5000);
				sheet1.setColumnWidth(8, 5000);
				sheet1.setColumnWidth(9, 5000);
				sheet1.setColumnWidth(10, 5000);
				sheet1.setColumnWidth(11, 5000);

				HSSFRow row1 = sheet1.createRow(1);
				HSSFCell cell1 = row1.createCell(4);
				cell1.setCellValue(new HSSFRichTextString(header));
				HSSFCellStyle cellStyle = workbook2.createCellStyle();
				HSSFFont hSSFFont = workbook2.createFont();
				hSSFFont.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont.setColor(HSSFColor.BLACK.index);
				cellStyle.setFont(hSSFFont);
				cell1.setCellStyle(cellStyle);
				// Style for row12
				HSSFCellStyle cellStyle2 = workbook2.createCellStyle();
				cellStyle2.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setBottomBorderColor(IndexedColors.BLACK.getIndex());//
				HSSFFont hSSFFont2 = workbook2.createFont();
				hSSFFont2.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont2.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle2.setFont(hSSFFont2);
				cellStyle2.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFCellStyle style = workbook2.createCellStyle();
				Font font = workbook2.createFont();
				font.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style.setFont(font);

				HSSFRow row2 = sheet1.createRow(2);
				row2.setHeightInPoints(40);

				row2.setRowStyle(cellStyle2);
				HSSFCell cell10 = row2.createCell(3);
				cell10.setCellValue(new HSSFRichTextString("From Date"));
				cell10.setCellStyle(cellStyle2);

				HSSFCell cell11 = row2.createCell(4);
				cell11.setCellValue(new HSSFRichTextString(fromDate1.toString()));
				cell11.setCellStyle(cellStyle2);

				HSSFCell cell12 = row2.createCell(5);
				cell12.setCellValue(new HSSFRichTextString("To Date"));
				cell12.setCellStyle(cellStyle2);

				HSSFCell cell13 = row2.createCell(6);
				cell13.setCellValue(new HSSFRichTextString(toDate1.toString()));
				cell13.setCellStyle(cellStyle2);

				HSSFRow row3 = sheet1.createRow(3);
				row3.setHeightInPoints(30);
				row3.setRowStyle(cellStyle2);

				HSSFCell cell20 = row3.createCell(0);
				cell20.setCellValue(new HSSFRichTextString("S.No"));
				cell20.setCellStyle(cellStyle2);

				HSSFCell cell21 = row3.createCell(1);
				cell21.setCellValue(new HSSFRichTextString("Patient ID"));
				cell21.setCellStyle(cellStyle2);

				HSSFCell cell22 = row3.createCell(2);
				cell22.setCellValue(new HSSFRichTextString("Patient Name"));
				cell22.setCellStyle(cellStyle2);

				HSSFCell cell25 = row3.createCell(3);
				cell25.setCellValue(new HSSFRichTextString("Practitioner"));
				cell25.setCellStyle(cellStyle2);

				HSSFCell cell26 = row3.createCell(4);
				cell26.setCellValue(new HSSFRichTextString("Department"));
				cell26.setCellStyle(cellStyle2);

				HSSFCell cell27 = row3.createCell(5);
				cell27.setCellValue(new HSSFRichTextString("Bill Number"));
				cell27.setCellStyle(cellStyle2);

				HSSFCell cell28 = row3.createCell(6);
				cell28.setCellValue(new HSSFRichTextString("Total Amount(Rs.)"));
				cell28.setCellStyle(cellStyle2);

				HSSFCell cell29 = row3.createCell(7);
				cell29.setCellValue(new HSSFRichTextString("Discount Amount(Rs.)"));
				cell29.setCellStyle(cellStyle2);

				HSSFCell cell30 = row3.createCell(8);
				cell30.setCellValue(new HSSFRichTextString("Reason"));
				cell30.setCellStyle(cellStyle2);

				HSSFCell cell31 = row3.createCell(9);
				cell31.setCellValue(new HSSFRichTextString("Date"));
				cell31.setCellStyle(cellStyle2);

				HSSFCell cell32 = row3.createCell(10);
				cell32.setCellValue(new HSSFRichTextString("User Name"));
				cell32.setCellStyle(cellStyle2);

				HSSFCellStyle styleBed = workbook2.createCellStyle();
				HSSFFont styleBedFont = workbook2.createFont();
				styleBedFont.setFontName(HSSFFont.FONT_ARIAL);
				styleBedFont.setFontHeightInPoints((short) 12);
				styleBedFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				styleBedFont.setColor(HSSFColor.BLACK.index);
				styleBed.setFont(styleBedFont);

				int lastRow = sheet1.getLastRowNum() + 1;
				Integer sNo = 0;

				Iterator itr = list.iterator();

				if (list != null && list.size() > 0) {

					
					while (itr.hasNext()) {
						sNo = sNo + 1;
						Object obj[] = (Object[]) itr.next();

						{
							if (obj.length > 0 && obj[0] != null) {
								patientID = obj[0].toString();
							} else {
							}
							if (obj.length > 1 && obj[1] != null) {
								patientName = (String) obj[1];
							}
							if (obj.length > 2 && obj[2] != null) {
								patientName = patientName + " " + (String) obj[2];
							}
							    patientName = patientName;
							    String employeeName = "";
							    String title = "";
							if (obj.length > 12 && obj[12] != null) {
								title = (String) obj[12];
							}
							if (obj.length > 3 && obj[3] != null) {
								employeeName = (String) obj[3];
							}
							if (obj.length > 4 && obj[4] != null) {
								employeeName = employeeName + " " + (String) obj[4];
							}
							practitioner = title + " " + employeeName;

							if (obj.length > 5 && obj[5] != null) {
								department = obj[5].toString();
							} else {
							}
							if (obj.length > 6 && obj[6] != null) {
								billNumber = obj[6].toString();
							} else {
							}
							if (obj.length > 7 && obj[7] != null) {
								totalAmount = df.format(obj[7]).toString();
							} else {
							}
							if (obj.length > 8 && obj[8] != null) {
								discountAmount = df.format(obj[8]).toString();
							} else {
							}
							if (obj.length > 9 && obj[9] != null) {
								reason = obj[9].toString();
							} else {
							}
							if (obj.length > 10 && obj[10] != null) {
								date = sdf.format((Date) obj[10]);
							} else {
							}
							if (obj.length > 11 && obj[11] != null) {
								userName = obj[11].toString();
							} else {
							}
						    }
						    if (totalAmount != null && !totalAmount.equals("")) {
							TotalAmount = Double.parseDouble(totalAmount)+ TotalAmount;
						    }
						    if (discountAmount != null && !discountAmount.equals("")) {
							DiscountAmount = Double.parseDouble(discountAmount)+ DiscountAmount;
						    }
						HSSFRow row13 = sheet1.createRow(lastRow++);
						row13.setHeightInPoints(30);
					

						HSSFCell cell154 = row13.createCell(0);
						cell154.setCellValue(new HSSFRichTextString(sNo.toString()));
						
						HSSFCell cell155 = row13.createCell(1);
						cell155.setCellValue(new HSSFRichTextString(patientID.toString()));

						HSSFCell cell156 = row13.createCell(2);
						cell156.setCellValue(new HSSFRichTextString(patientName.toString()));

						HSSFCell cell159 = row13.createCell(3);
						cell159.setCellValue(new HSSFRichTextString(practitioner.toString()));

						HSSFCell cell160 = row13.createCell(4);
						cell160.setCellValue(new HSSFRichTextString(department.toString()));

						HSSFCell cell161 = row13.createCell(5);
						cell161.setCellValue(new HSSFRichTextString(billNumber.toString()));

						HSSFCell cell162 = row13.createCell(6);
						cell162.setCellValue(new HSSFRichTextString(totalAmount.toString()));

						HSSFCell cell163 = row13.createCell(7);
						cell163.setCellValue(new HSSFRichTextString(discountAmount.toString()));

						HSSFCell cell164 = row13.createCell(8);
						cell164.setCellValue(new HSSFRichTextString(reason.toString()));

						HSSFCell cell165 = row13.createCell(9);
						cell165.setCellValue(new HSSFRichTextString(date.toString()));

						HSSFCell cell166 = row13.createCell(10);
						cell166.setCellValue(new HSSFRichTextString(userName.toString()));
					    }
				        } else {
					   HSSFRow row4 = sheet1.createRow(4);
					   row3.setHeightInPoints(30);
					   row3.setRowStyle(cellStyle2);

					HSSFCell cell33 = row4.createCell(6);
					cell33.setCellValue(new HSSFRichTextString("No       Data       Available"));
					cell33.setCellStyle(cellStyle2);
				   }
				HSSFCellStyle style22 = workbook2.createCellStyle();
				Font fon22t = workbook2.createFont();
				fon22t.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style22.setFont(font);
				style22.setWrapText(false);

				HSSFCellStyle cellStyle22 = workbook2.createCellStyle();
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBottomBorderColor(IndexedColors.BLACK.getIndex());

				HSSFFont hSSFFont22 = workbook2.createFont();
				hSSFFont22.setFontName(HSSFFont.FONT_ARIAL);
				
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle22.setFont(hSSFFont2);
				cellStyle22.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				
				
				cellStyle22.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFRow row35 = sheet1.createRow(lastRow + 1);
				
				row35.setRowStyle(cellStyle2);

				HSSFCell cell157 = row35.createCell(5);
				cell157.setCellValue(new HSSFRichTextString(String.valueOf("TotalAmount")));
				cell157.setCellStyle(cellStyle22);

				HSSFCell cell158 = row35.createCell(6);
				cell158.setCellValue(new HSSFRichTextString(String.valueOf(df.format(TotalAmount))));
				cell158.setCellStyle(cellStyle2);

				HSSFCell cell159 = row35.createCell(7);
				cell159.setCellValue(new HSSFRichTextString(String.valueOf(df.format(DiscountAmount))));
				cell159.setCellStyle(cellStyle2);

			   } catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
			  }
			    return workbook2;
		      }

		public HSSFWorkbook generateretailDiscountSalesReportExcel(ArrayList list,HttpServletRequest request) {
			try {
				

				String patientID 							= "";
				String patientName 							= "";
				String billNumber 							= "";
				String totalAmount 							= "";
				String discountAmount 						= "";
				String reason 								= "";
				String date 								= "";
				String userName 							= "";
				DecimalFormat df 							= new DecimalFormat("#0.00");

				double TotalAmount 							= 0.00;
				double DiscountAmount 						= 0.00;

				String fromDate1 							= "";
				String toDate1 								= "";
				
				if (request.getParameter("fromDate") != null) {
					fromDate1 = request.getParameter("fromDate");
				}
				if (request.getParameter("toDate") != null) {
					toDate1 = request.getParameter("toDate");
				}

				String header 						= "Retail Discount Sales Report ";

				SimpleDateFormat sdf = new SimpleDateFormat("dd:MMM:yyyy");

				HSSFSheet sheet1 = workbook2.createSheet("generateretailDiscountSalesReportExcel");
				
				sheet1.setColumnWidth(1, 3000);
				sheet1.setColumnWidth(2, 5000);
				sheet1.setColumnWidth(3, 5000);
				sheet1.setColumnWidth(4, 5000);
				sheet1.setColumnWidth(5, 5000);
				sheet1.setColumnWidth(6, 5000);
				sheet1.setColumnWidth(7, 5000);
				sheet1.setColumnWidth(8, 5000);
				sheet1.setColumnWidth(9, 5000);

				HSSFRow row1 = sheet1.createRow(1);
				HSSFCell cell1 = row1.createCell(4);
				cell1.setCellValue(new HSSFRichTextString(header));
				HSSFCellStyle cellStyle = workbook2.createCellStyle();
				HSSFFont hSSFFont = workbook2.createFont();
				hSSFFont.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont.setColor(HSSFColor.BLACK.index);
				cellStyle.setFont(hSSFFont);
				cell1.setCellStyle(cellStyle);
				// Style for row12
				HSSFCellStyle cellStyle2 = workbook2.createCellStyle();
				cellStyle2.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setBottomBorderColor(IndexedColors.BLACK.getIndex());//
				HSSFFont hSSFFont2 = workbook2.createFont();
				hSSFFont2.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont2.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle2.setFont(hSSFFont2);
				cellStyle2.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFCellStyle style = workbook2.createCellStyle();
				Font font = workbook2.createFont();
				font.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style.setFont(font);

				HSSFRow row2 = sheet1.createRow(2);
				row2.setHeightInPoints(40);

				row2.setRowStyle(cellStyle2);
				HSSFCell cell10 = row2.createCell(3);
				cell10.setCellValue(new HSSFRichTextString("From Date"));
				cell10.setCellStyle(cellStyle2);

				HSSFCell cell11 = row2.createCell(4);
				cell11.setCellValue(new HSSFRichTextString(fromDate1.toString()));
				cell11.setCellStyle(cellStyle2);

				HSSFCell cell12 = row2.createCell(5);
				cell12.setCellValue(new HSSFRichTextString("To Date"));
				cell12.setCellStyle(cellStyle2);

				HSSFCell cell13 = row2.createCell(6);
				cell13.setCellValue(new HSSFRichTextString(toDate1.toString()));
				cell13.setCellStyle(cellStyle2);

				HSSFRow row3 = sheet1.createRow(3);
				row3.setHeightInPoints(30);
				row3.setRowStyle(cellStyle2);

				HSSFCell cell20 = row3.createCell(0);
				cell20.setCellValue(new HSSFRichTextString("S.No"));
				cell20.setCellStyle(cellStyle2);

				HSSFCell cell21 = row3.createCell(1);
				cell21.setCellValue(new HSSFRichTextString("Patient ID"));
				cell21.setCellStyle(cellStyle2);

				HSSFCell cell22 = row3.createCell(2);
				cell22.setCellValue(new HSSFRichTextString("Patient Name"));
				cell22.setCellStyle(cellStyle2);

				HSSFCell cell23 = row3.createCell(3);
				cell23.setCellValue(new HSSFRichTextString("Bill Number"));
				cell23.setCellStyle(cellStyle2);

				HSSFCell cell24 = row3.createCell(4);
				cell24.setCellValue(new HSSFRichTextString("Total Amount(Rs.)"));
				cell24.setCellStyle(cellStyle2);

				HSSFCell cell25 = row3.createCell(5);
				cell25.setCellValue(new HSSFRichTextString("Discount Amount(Rs.)"));
				cell25.setCellStyle(cellStyle2);

				HSSFCell cell26 = row3.createCell(6);
				cell26.setCellValue(new HSSFRichTextString("Reason"));
				cell26.setCellStyle(cellStyle2);

				HSSFCell cell27 = row3.createCell(7);
				cell27.setCellValue(new HSSFRichTextString("Date"));
				cell27.setCellStyle(cellStyle2);

				HSSFCell cell28 = row3.createCell(8);
				cell28.setCellValue(new HSSFRichTextString("User Name"));
				cell28.setCellStyle(cellStyle2);

				HSSFCellStyle styleBed = workbook2.createCellStyle();
				HSSFFont styleBedFont = workbook2.createFont();
				styleBedFont.setFontName(HSSFFont.FONT_ARIAL);
				styleBedFont.setFontHeightInPoints((short) 12);
				styleBedFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				styleBedFont.setColor(HSSFColor.BLACK.index);
				styleBed.setFont(styleBedFont);

				int lastRow = sheet1.getLastRowNum() + 1;
				Integer sNo = 0;

				Iterator itr = list.iterator();

				if (list != null && list.size() > 0) {

					
					while (itr.hasNext()) {
						sNo = sNo + 1;
						Object obj[] = (Object[]) itr.next();

						{
							if (obj.length > 0 && obj[0] != null) {
								patientID = obj[0].toString();
							} else {
							}
							if (obj.length > 1 && obj[1] != null) {
								patientName = (String) obj[1];
							}
							if (obj.length > 2 && obj[2] != null) {
								patientName = patientName + " " + (String) obj[2];
							}
							    patientName = patientName;
							if (obj.length > 3 && obj[3] != null) {
								billNumber = obj[3].toString();
							} else {
								billNumber="";
							}
							if (obj.length > 4 && obj[4] != null) {
								totalAmount = df.format(obj[4]).toString();
							} else {
							}
							if (obj.length > 5 && obj[5] != null) {
								discountAmount = df.format(obj[5]).toString();
							} else {
							}
							if (obj.length > 6 && obj[6] != null) {
								reason = obj[6].toString();
							} else {
							}
							if (obj.length > 7 && obj[7] != null) {
								date = sdf.format((Date) obj[7]);
							} else {
							}
							if (obj.length > 8 && obj[8] != null) {
								userName = obj[8].toString();
							} else {
							}
						    }
						if (totalAmount != null && !totalAmount.equals("")) {
							TotalAmount = Double.parseDouble(totalAmount)+ TotalAmount;
						}
						if (discountAmount != null && !discountAmount.equals("")) {
							DiscountAmount = Double.parseDouble(discountAmount)+ DiscountAmount;
						}
						HSSFRow row13 = sheet1.createRow(lastRow++);
						row13.setHeightInPoints(30);
						

						HSSFCell cell154 = row13.createCell(0);
						cell154.setCellValue(new HSSFRichTextString(sNo.toString()));
						

						HSSFCell cell155 = row13.createCell(1);
						cell155.setCellValue(new HSSFRichTextString(patientID.toString()));
						

						HSSFCell cell156 = row13.createCell(2);
						cell156.setCellValue(new HSSFRichTextString(patientName.toString()));

						HSSFCell cell157 = row13.createCell(3);
						cell157.setCellValue(new HSSFRichTextString(billNumber.toString()));

						HSSFCell cell158 = row13.createCell(4);
						cell158.setCellValue(new HSSFRichTextString(totalAmount.toString()));

						HSSFCell cell159 = row13.createCell(5);
						cell159.setCellValue(new HSSFRichTextString(discountAmount.toString()));

						HSSFCell cell160 = row13.createCell(6);
						cell160.setCellValue(new HSSFRichTextString(reason.toString()));

						HSSFCell cell161 = row13.createCell(7);
						cell161.setCellValue(new HSSFRichTextString(date.toString()));

						HSSFCell cell162 = row13.createCell(8);
						cell162.setCellValue(new HSSFRichTextString(userName.toString()));
			            }
				        } else {
					   HSSFRow row4 = sheet1.createRow(4);
					   row3.setHeightInPoints(30);
					   row3.setRowStyle(cellStyle2);

					HSSFCell cell29 = row4.createCell(6);
					cell29.setCellValue(new HSSFRichTextString("No       Data       Available"));
					cell29.setCellStyle(cellStyle2);
				   }
				HSSFCellStyle style22 = workbook2.createCellStyle();
				Font fon22t = workbook2.createFont();
				fon22t.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style22.setFont(font);
				style22.setWrapText(false);

				HSSFCellStyle cellStyle22 = workbook2.createCellStyle();
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBottomBorderColor(IndexedColors.BLACK.getIndex());

				HSSFFont hSSFFont22 = workbook2.createFont();
				hSSFFont22.setFontName(HSSFFont.FONT_ARIAL);
				
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle22.setFont(hSSFFont2);
				cellStyle22.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				
				
				cellStyle22.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFRow row35 = sheet1.createRow(lastRow + 1);
				
				row35.setRowStyle(cellStyle2);

				HSSFCell cell157 = row35.createCell(3);
				cell157.setCellValue(new HSSFRichTextString(String.valueOf("TotalAmount")));
				cell157.setCellStyle(cellStyle22);

				HSSFCell cell158 = row35.createCell(4);
				cell158.setCellValue(new HSSFRichTextString(String.valueOf(df.format(TotalAmount))));
				cell158.setCellStyle(cellStyle2);

				HSSFCell cell159 = row35.createCell(5);
				cell159.setCellValue(new HSSFRichTextString(String.valueOf(df.format(DiscountAmount))));
				cell159.setCellStyle(cellStyle2);

			} catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return workbook2;
		    }

		public HSSFWorkbook generateretailPrescriptionReportExcel(ArrayList list,HttpServletRequest request) {
			try {
				

				String patientID 							= "";
				String patientName 							= "";
				String mobile 								= "";
				String practitioner 						= "";
				String materialDescription 					= "";
				String genericName 							= "";
				String quantity 							= "";
				String batchNo 								= "";
				String billNumber 							= "";
				String totalAmount 							= "";
				String date 								= "";
				DecimalFormat df 							= new DecimalFormat("#0.00");

				double TotalAmount 							= 0.00;

				String fromDate1 							= "";
				String toDate1 								= "";
				
				if (request.getParameter("fromDate") != null) {
					fromDate1 = request.getParameter("fromDate");
				}
				if (request.getParameter("toDate") != null) {
					toDate1 = request.getParameter("toDate");
				}

				String header 								= "Retail Prescription Report ";

																// time.

				SimpleDateFormat sdf = new SimpleDateFormat("dd:MMM:yyyy");

				HSSFSheet sheet1 = workbook2.createSheet("generateretailPrescriptionReportExcel");
				
				sheet1.setColumnWidth(1, 3000);
				sheet1.setColumnWidth(2, 5000);
				sheet1.setColumnWidth(3, 5000);
				sheet1.setColumnWidth(4, 5000);
				sheet1.setColumnWidth(5, 5000);
				sheet1.setColumnWidth(6, 5000);
				sheet1.setColumnWidth(7, 5000);
				sheet1.setColumnWidth(8, 5000);
				sheet1.setColumnWidth(9, 5000);
				sheet1.setColumnWidth(10, 5000);
				sheet1.setColumnWidth(11, 5000);

				HSSFRow row1 = sheet1.createRow(1);
				HSSFCell cell1 = row1.createCell(4);
				cell1.setCellValue(new HSSFRichTextString(header));
				HSSFCellStyle cellStyle = workbook2.createCellStyle();
				HSSFFont hSSFFont = workbook2.createFont();
				hSSFFont.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont.setColor(HSSFColor.BLACK.index);
				cellStyle.setFont(hSSFFont);
				cell1.setCellStyle(cellStyle);
				// Style for row12
				HSSFCellStyle cellStyle2 = workbook2.createCellStyle();
				cellStyle2.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setBottomBorderColor(IndexedColors.BLACK.getIndex());//
				HSSFFont hSSFFont2 = workbook2.createFont();
				hSSFFont2.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont2.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle2.setFont(hSSFFont2);
				cellStyle2.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFCellStyle style = workbook2.createCellStyle();
				Font font = workbook2.createFont();
				font.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style.setFont(font);

				HSSFRow row2 = sheet1.createRow(2);
				row2.setHeightInPoints(40);

				row2.setRowStyle(cellStyle2);
				HSSFCell cell10 = row2.createCell(3);
				cell10.setCellValue(new HSSFRichTextString("From Date"));
				cell10.setCellStyle(cellStyle2);

				HSSFCell cell11 = row2.createCell(4);
				cell11.setCellValue(new HSSFRichTextString(fromDate1.toString()));
				cell11.setCellStyle(cellStyle2);

				HSSFCell cell12 = row2.createCell(5);
				cell12.setCellValue(new HSSFRichTextString("To Date"));
				cell12.setCellStyle(cellStyle2);

				HSSFCell cell13 = row2.createCell(6);
				cell13.setCellValue(new HSSFRichTextString(toDate1.toString()));
				cell13.setCellStyle(cellStyle2);

				HSSFRow row3 = sheet1.createRow(3);
				row3.setHeightInPoints(30);
				row3.setRowStyle(cellStyle2);

				HSSFCell cell20 = row3.createCell(0);
				cell20.setCellValue(new HSSFRichTextString("S.No"));
				cell20.setCellStyle(cellStyle2);

				HSSFCell cell21 = row3.createCell(1);
				cell21.setCellValue(new HSSFRichTextString("Patient ID"));
				cell21.setCellStyle(cellStyle2);

				HSSFCell cell22 = row3.createCell(2);
				cell22.setCellValue(new HSSFRichTextString("Patient Name"));
				cell22.setCellStyle(cellStyle2);

				HSSFCell cell23 = row3.createCell(3);
				cell23.setCellValue(new HSSFRichTextString("Mobile"));
				cell23.setCellStyle(cellStyle2);

				HSSFCell cell24 = row3.createCell(4);
				cell24.setCellValue(new HSSFRichTextString("Practitioner"));
				cell24.setCellStyle(cellStyle2);

				HSSFCell cell25 = row3.createCell(5);
				cell25.setCellValue(new HSSFRichTextString("Material Description"));
				cell25.setCellStyle(cellStyle2);

				HSSFCell cell26 = row3.createCell(6);
				cell26.setCellValue(new HSSFRichTextString("Generic Name"));
				cell26.setCellStyle(cellStyle2);

				HSSFCell cell27 = row3.createCell(7);
				cell27.setCellValue(new HSSFRichTextString("Quantity"));
				cell27.setCellStyle(cellStyle2);

				HSSFCell cell28 = row3.createCell(8);
				cell28.setCellValue(new HSSFRichTextString("Batch No"));
				cell28.setCellStyle(cellStyle2);

				HSSFCell cell29 = row3.createCell(9);
				cell29.setCellValue(new HSSFRichTextString("Bill Number"));
				cell29.setCellStyle(cellStyle2);

				HSSFCell cell30 = row3.createCell(10);
				cell30.setCellValue(new HSSFRichTextString("Total Amount(Rs.)"));
				cell30.setCellStyle(cellStyle2);

				HSSFCell cell31 = row3.createCell(11);
				cell31.setCellValue(new HSSFRichTextString("Date"));
				cell31.setCellStyle(cellStyle2);

				HSSFCellStyle styleBed = workbook2.createCellStyle();
				HSSFFont styleBedFont = workbook2.createFont();
				styleBedFont.setFontName(HSSFFont.FONT_ARIAL);
				styleBedFont.setFontHeightInPoints((short) 12);
				styleBedFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				styleBedFont.setColor(HSSFColor.BLACK.index);
				styleBed.setFont(styleBedFont);

				int lastRow = sheet1.getLastRowNum() + 1;
				Integer sNo = 0;

				Iterator itr = list.iterator();

				if (list != null && list.size() > 0) {

					
					while (itr.hasNext()) {
						sNo = sNo + 1;
						Object obj[] = (Object[]) itr.next();

						{
							if (obj.length > 0 && obj[0] != null) {
								patientID = obj[0].toString();
							} else {
							}
							if (obj.length > 1 && obj[1] != null) {
								patientName = (String) obj[1];
							}
							if (obj.length > 2 && obj[2] != null) {
								patientName = patientName + " " + (String) obj[2];
							}
							    patientName = patientName;
							if (obj.length > 3 && obj[3] != null) {
								mobile = obj[3].toString();
							} else {
								mobile = "";
							}
							if (obj.length > 4 && obj[4] != null) {
								practitioner = obj[4].toString();
							} else {
							}
							if (obj.length > 5 && obj[5] != null) {
								materialDescription = obj[5].toString();
							} else {

							}
							if (obj.length > 6 && obj[6] != null) {
								genericName = obj[6].toString();
							} else {
							}
							if (obj.length > 11 && obj[11] != null) {
								quantity = obj[11].toString();
							} else {
							}
							if (obj.length > 7 && obj[7] != null) {
								batchNo = obj[7].toString();
							} else {
							}
							if (obj.length > 8 && obj[8] != null) {
								billNumber = obj[8].toString();
							} else {
							}
							if (obj.length > 9 && obj[9] != null) {
								totalAmount = df.format(obj[9]).toString();
							} else {
							}
							if (obj.length > 10 && obj[10] != null) {
								date = sdf.format((Date) obj[10]);
							} else {
							}
						    }
						    if (totalAmount != null && !totalAmount.equals("")) {
							TotalAmount = Double.parseDouble(totalAmount)+ TotalAmount;
						    }

						HSSFRow row13 = sheet1.createRow(lastRow++);
						row13.setHeightInPoints(30);
						

						HSSFCell cell154 = row13.createCell(0);
						cell154.setCellValue(new HSSFRichTextString(sNo.toString()));
						

						HSSFCell cell155 = row13.createCell(1);
						cell155.setCellValue(new HSSFRichTextString(patientID.toString()));
						

						HSSFCell cell156 = row13.createCell(2);
						cell156.setCellValue(new HSSFRichTextString(patientName.toString()));

						HSSFCell cell157 = row13.createCell(3);
						cell157.setCellValue(new HSSFRichTextString(mobile.toString()));

						HSSFCell cell158 = row13.createCell(4);
						cell158.setCellValue(new HSSFRichTextString(practitioner.toString()));

						HSSFCell cell159 = row13.createCell(5);
						cell159.setCellValue(new HSSFRichTextString(materialDescription.toString()));

						HSSFCell cell160 = row13.createCell(6);
						cell160.setCellValue(new HSSFRichTextString(genericName.toString()));

						HSSFCell cell161 = row13.createCell(7);
						cell161.setCellValue(new HSSFRichTextString(quantity.toString()));

						HSSFCell cell162 = row13.createCell(8);
						cell162.setCellValue(new HSSFRichTextString(batchNo.toString()));

						HSSFCell cell163 = row13.createCell(9);
						cell163.setCellValue(new HSSFRichTextString(billNumber.toString()));

						HSSFCell cell164 = row13.createCell(10);
						cell164.setCellValue(new HSSFRichTextString(totalAmount.toString()));

						HSSFCell cell165 = row13.createCell(11);
						cell165.setCellValue(new HSSFRichTextString(date.toString()));
					   }
				       } else {
					    HSSFRow row4 = sheet1.createRow(4);
					    row3.setHeightInPoints(30);
					    row3.setRowStyle(cellStyle2);

					HSSFCell cell32 = row4.createCell(6);
					cell32.setCellValue(new HSSFRichTextString("No       Data       Available"));
					cell32.setCellStyle(cellStyle2);
				    }
				HSSFCellStyle style22 = workbook2.createCellStyle();
				Font fon22t = workbook2.createFont();
				fon22t.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style22.setFont(font);
				style22.setWrapText(false);

				HSSFCellStyle cellStyle22 = workbook2.createCellStyle();
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBottomBorderColor(IndexedColors.BLACK.getIndex());

				HSSFFont hSSFFont22 = workbook2.createFont();
				hSSFFont22.setFontName(HSSFFont.FONT_ARIAL);
				
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle22.setFont(hSSFFont2);
				cellStyle22.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				
				
				cellStyle22.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFRow row35 = sheet1.createRow(lastRow + 1);
				
				row35.setRowStyle(cellStyle2);

				HSSFCell cell157 = row35.createCell(9);
				cell157.setCellValue(new HSSFRichTextString(String.valueOf("TotalAmount")));
				cell157.setCellStyle(cellStyle22);

				HSSFCell cell158 = row35.createCell(10);
				cell158.setCellValue(new HSSFRichTextString(String.valueOf(df.format(TotalAmount))));
				cell158.setCellStyle(cellStyle2);

			} catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return workbook2;
		    }

		public HSSFWorkbook generateopdRetailReturnsBillReportExcel(ArrayList list,HttpServletRequest request) {
			try {
				

				String patientID 							= "";
				String patientName 							= "";
				String billNo 								= "";
				String totalAmount 							= "";
				String date 								= "";
				String userName 							= "";

				DecimalFormat df 							= new DecimalFormat("#0.00");

				double TotalAmount 							= 0.00;

				String fromDate1 							= "";
				String toDate1 								= "";
				
				if (request.getParameter("fromDate") != null) {
					fromDate1 = request.getParameter("fromDate");
				}
				if (request.getParameter("toDate") != null) {
					toDate1 = request.getParameter("toDate");
				}
				String header 								= "Opd Retail Returns Bill Report  ";

				SimpleDateFormat sdf = new SimpleDateFormat("dd:MMM:yyyy");

				HSSFSheet sheet1 = workbook2.createSheet("generateopdRetailReturnsBillReportExcel");
				
				sheet1.setColumnWidth(1, 3000);
				sheet1.setColumnWidth(2, 5000);
				sheet1.setColumnWidth(3, 5000);
				sheet1.setColumnWidth(4, 5000);
				sheet1.setColumnWidth(5, 5000);
				sheet1.setColumnWidth(6, 5000);
				sheet1.setColumnWidth(7, 5000);

				HSSFRow row1 = sheet1.createRow(1);
				HSSFCell cell1 = row1.createCell(4);
				cell1.setCellValue(new HSSFRichTextString(header));
				HSSFCellStyle cellStyle = workbook2.createCellStyle();
				HSSFFont hSSFFont = workbook2.createFont();
				hSSFFont.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont.setColor(HSSFColor.BLACK.index);
				cellStyle.setFont(hSSFFont);
				cell1.setCellStyle(cellStyle);
				// Style for row12
				HSSFCellStyle cellStyle2 = workbook2.createCellStyle();
				cellStyle2.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setBottomBorderColor(IndexedColors.BLACK.getIndex());//
				HSSFFont hSSFFont2 = workbook2.createFont();
				hSSFFont2.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont2.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle2.setFont(hSSFFont2);
				cellStyle2.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFCellStyle style = workbook2.createCellStyle();
				Font font = workbook2.createFont();
				font.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style.setFont(font);

				HSSFRow row2 = sheet1.createRow(2);
				row2.setHeightInPoints(40);

				row2.setRowStyle(cellStyle2);
				HSSFCell cell10 = row2.createCell(3);
				cell10.setCellValue(new HSSFRichTextString("From Date"));
				cell10.setCellStyle(cellStyle2);

				HSSFCell cell11 = row2.createCell(4);
				cell11.setCellValue(new HSSFRichTextString(fromDate1.toString()));
				cell11.setCellStyle(cellStyle2);

				HSSFCell cell12 = row2.createCell(5);
				cell12.setCellValue(new HSSFRichTextString("To Date"));
				cell12.setCellStyle(cellStyle2);

				HSSFCell cell13 = row2.createCell(6);
				cell13.setCellValue(new HSSFRichTextString(toDate1.toString()));
				cell13.setCellStyle(cellStyle2);

				HSSFRow row3 = sheet1.createRow(3);
				row3.setHeightInPoints(30);
				row3.setRowStyle(cellStyle2);

				HSSFCell cell20 = row3.createCell(0);
				cell20.setCellValue(new HSSFRichTextString("S.No"));
				cell20.setCellStyle(cellStyle2);

				HSSFCell cell21 = row3.createCell(1);
				cell21.setCellValue(new HSSFRichTextString("Patient ID"));
				cell21.setCellStyle(cellStyle2);

				HSSFCell cell22 = row3.createCell(2);
				cell22.setCellValue(new HSSFRichTextString("Patient Name"));
				cell22.setCellStyle(cellStyle2);

				HSSFCell cell23 = row3.createCell(3);
				cell23.setCellValue(new HSSFRichTextString("Bill No"));
				cell23.setCellStyle(cellStyle2);

				HSSFCell cell24 = row3.createCell(4);
				cell24.setCellValue(new HSSFRichTextString("Total Amount(Rs.)"));
				cell24.setCellStyle(cellStyle2);

				HSSFCell cell25 = row3.createCell(5);
				cell25.setCellValue(new HSSFRichTextString("Date"));
				cell25.setCellStyle(cellStyle2);

				HSSFCell cell26 = row3.createCell(6);
				cell26.setCellValue(new HSSFRichTextString("User Name"));
				cell26.setCellStyle(cellStyle2);

				HSSFCellStyle styleBed = workbook2.createCellStyle();
				HSSFFont styleBedFont = workbook2.createFont();
				styleBedFont.setFontName(HSSFFont.FONT_ARIAL);
				styleBedFont.setFontHeightInPoints((short) 12);
				styleBedFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				styleBedFont.setColor(HSSFColor.BLACK.index);
				styleBed.setFont(styleBedFont);

				int lastRow = sheet1.getLastRowNum() + 1;
				Integer sNo = 0;

				Iterator itr = list.iterator();

				if (list != null && list.size() > 0) {

					
					while (itr.hasNext()) {
						sNo = sNo + 1;
						Object obj[] = (Object[]) itr.next();

						{
							if (obj.length > 0 && obj[0] != null) {
								patientID = obj[0].toString();
							} else {
							}
							if (obj.length > 1 && obj[1] != null) {
								patientName = (String) obj[1];
							}
							if (obj.length > 2 && obj[2] != null) {
								patientName = patientName + " " + (String) obj[2];
							}
							    patientName = patientName;

							if (obj.length > 3 && obj[3] != null) {
								billNo = obj[3].toString();
							} else {
							}
							if (obj.length > 4 && obj[4] != null) {
								totalAmount = df.format(obj[4]).toString();
							} else {
							}
							if (obj.length > 5 && obj[5] != null) {
								date = sdf.format((Date) obj[5]);
							} else {
							}
							if (obj.length > 6 && obj[6] != null) {
								userName = obj[6].toString();
							} else {
							}
						    }
						   if (totalAmount != null && !totalAmount.equals("")) {
							TotalAmount = Double.parseDouble(totalAmount)+ TotalAmount;
						    }

						HSSFRow row13 = sheet1.createRow(lastRow++);
						row13.setHeightInPoints(30);
						

						HSSFCell cell154 = row13.createCell(0);
						cell154.setCellValue(new HSSFRichTextString(sNo.toString()));
						

						HSSFCell cell155 = row13.createCell(1);
						cell155.setCellValue(new HSSFRichTextString(patientID.toString()));
						

						HSSFCell cell156 = row13.createCell(2);
						cell156.setCellValue(new HSSFRichTextString(patientName.toString()));

						HSSFCell cell157 = row13.createCell(3);
						cell157.setCellValue(new HSSFRichTextString(billNo.toString()));

						HSSFCell cell158 = row13.createCell(4);
						cell158.setCellValue(new HSSFRichTextString(totalAmount.toString()));

						HSSFCell cell159 = row13.createCell(5);
						cell159.setCellValue(new HSSFRichTextString(date.toString()));

						HSSFCell cell160 = row13.createCell(6);
						cell160.setCellValue(new HSSFRichTextString(userName.toString()));
					   }
				       } else {
					   HSSFRow row4 = sheet1.createRow(4);
					  row3.setHeightInPoints(30);
					  row3.setRowStyle(cellStyle2);

					HSSFCell cell27 = row4.createCell(6);
					cell27.setCellValue(new HSSFRichTextString("No       Data       Available"));
					cell27.setCellStyle(cellStyle2);
				   }
				HSSFCellStyle style22 = workbook2.createCellStyle();
				Font fon22t = workbook2.createFont();
				fon22t.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style22.setFont(font);
				style22.setWrapText(false);

				HSSFCellStyle cellStyle22 = workbook2.createCellStyle();
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBottomBorderColor(IndexedColors.BLACK.getIndex());

				HSSFFont hSSFFont22 = workbook2.createFont();
				hSSFFont22.setFontName(HSSFFont.FONT_ARIAL);
				
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle22.setFont(hSSFFont2);
				cellStyle22.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				
				
				cellStyle22.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFRow row35 = sheet1.createRow(lastRow + 1);
				
				row35.setRowStyle(cellStyle2);

				HSSFCell cell157 = row35.createCell(3);
				cell157.setCellValue(new HSSFRichTextString(String
						.valueOf("TotalAmount")));
				cell157.setCellStyle(cellStyle22);

				HSSFCell cell158 = row35.createCell(4);
				cell158.setCellValue(new HSSFRichTextString(String
						.valueOf(TotalAmount)));
				cell158.setCellStyle(cellStyle2);

			} catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return workbook2;
		}

		public HSSFWorkbook generateMaterialExpiryReport(ArrayList list,HttpServletRequest request) {
			try {
				

				String materialID 							= "";
				String materialName 						= "";
				String batchNo 								= "";
				String expiryDate 							= "";
				String quantity 							= "";
				String mrp 									= "";
				String store 								= "";
				String location 							= "";
				String productionDate 						= "";
				String generatedBy 							= "";
				String generatedTime	 					= "";

				String validFrom1 							= "";
				String validTo1 							= "";

				if (request.getParameter("validFrom") != null) {
					validFrom1 = request.getParameter("validFrom");
				}
				if (request.getParameter("validTo") != null) {
					validTo1 = request.getParameter("validTo");
				}
				
				String header 							= "Near Expiry Report  ";
																// time.
				SimpleDateFormat sdf = new SimpleDateFormat("dd:MMM:yyyy");
				
				HSSFSheet sheet1 = workbook2.createSheet("generateMaterialExpiryReport");
				
				sheet1.setColumnWidth(1, 3000);
				sheet1.setColumnWidth(2, 5000);
				sheet1.setColumnWidth(3, 5000);
				sheet1.setColumnWidth(4, 5000);
				sheet1.setColumnWidth(5, 5000);
				sheet1.setColumnWidth(6, 5000);
				sheet1.setColumnWidth(7, 5000);
				sheet1.setColumnWidth(8, 5000);
				sheet1.setColumnWidth(9, 5000);
				sheet1.setColumnWidth(10, 5000);
				sheet1.setColumnWidth(11, 5000);

				HSSFRow row1 = sheet1.createRow(1);
				HSSFCell cell1 = row1.createCell(4);
				cell1.setCellValue(new HSSFRichTextString(header));
				HSSFCellStyle cellStyle = workbook2.createCellStyle();
				HSSFFont hSSFFont = workbook2.createFont();
				hSSFFont.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont.setColor(HSSFColor.BLACK.index);
				cellStyle.setFont(hSSFFont);
				cell1.setCellStyle(cellStyle);
				// Style for row12
				HSSFCellStyle cellStyle2 = workbook2.createCellStyle();
				cellStyle2.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setBottomBorderColor(IndexedColors.BLACK.getIndex());//
				HSSFFont hSSFFont2 = workbook2.createFont();
				hSSFFont2.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont2.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle2.setFont(hSSFFont2);
				cellStyle2.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFCellStyle style = workbook2.createCellStyle();
				Font font = workbook2.createFont();
				font.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style.setFont(font);

				HSSFRow row2 = sheet1.createRow(2);
				row2.setHeightInPoints(40);

				row2.setRowStyle(cellStyle2);
				HSSFCell cell10 = row2.createCell(3);
				cell10.setCellValue(new HSSFRichTextString("valid from"));
				cell10.setCellStyle(cellStyle2);

				HSSFCell cell11 = row2.createCell(4);
				cell11.setCellValue(new HSSFRichTextString(validFrom1.toString()));
				cell11.setCellStyle(cellStyle2);

				HSSFCell cell12 = row2.createCell(5);
				cell12.setCellValue(new HSSFRichTextString("valid to"));
				cell12.setCellStyle(cellStyle2);

				HSSFCell cell13 = row2.createCell(6);
				cell13.setCellValue(new HSSFRichTextString(validTo1.toString()));
				cell13.setCellStyle(cellStyle2);

				HSSFRow row3 = sheet1.createRow(3);
				row3.setHeightInPoints(30);
				row3.setRowStyle(cellStyle2);

				HSSFCell cell21 = row3.createCell(0);
				cell21.setCellValue(new HSSFRichTextString("MaterialId"));
				cell21.setCellStyle(cellStyle2);

				HSSFCell cell22 = row3.createCell(1);
				cell22.setCellValue(new HSSFRichTextString("MaterialName"));
				cell22.setCellStyle(cellStyle2);

				HSSFCell cell23 = row3.createCell(2);
				cell23.setCellValue(new HSSFRichTextString("BatchNo"));
				cell23.setCellStyle(cellStyle2);

				HSSFCell cell24 = row3.createCell(3);
				cell24.setCellValue(new HSSFRichTextString("Expiry Date"));
				cell24.setCellStyle(cellStyle2);

				HSSFCell cell25 = row3.createCell(4);
				cell25.setCellValue(new HSSFRichTextString("Quantity"));
				cell25.setCellStyle(cellStyle2);

				HSSFCell cell26 = row3.createCell(5);
				cell26.setCellValue(new HSSFRichTextString("Mrp"));
				cell26.setCellStyle(cellStyle2);

				HSSFCell cell27 = row3.createCell(6);
				cell27.setCellValue(new HSSFRichTextString("Store"));
				cell27.setCellStyle(cellStyle2);

				HSSFCell cell28 = row3.createCell(7);
				cell28.setCellValue(new HSSFRichTextString("Location"));
				cell28.setCellStyle(cellStyle2);

				HSSFCell cell29 = row3.createCell(8);
				cell29.setCellValue(new HSSFRichTextString("Production Date"));
				cell29.setCellStyle(cellStyle2);

				HSSFCell cell30 = row3.createCell(9);
				cell30.setCellValue(new HSSFRichTextString("Generated By"));
				cell30.setCellStyle(cellStyle2);

				HSSFCell cell31 = row3.createCell(10);
				cell31.setCellValue(new HSSFRichTextString("Generated Time"));
				cell31.setCellStyle(cellStyle2);

				HSSFCellStyle styleBed = workbook2.createCellStyle();
				HSSFFont styleBedFont = workbook2.createFont();
				styleBedFont.setFontName(HSSFFont.FONT_ARIAL);
				styleBedFont.setFontHeightInPoints((short) 12);
				styleBedFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				styleBedFont.setColor(HSSFColor.BLACK.index);
				styleBed.setFont(styleBedFont);

				int lastRow = sheet1.getLastRowNum() + 1;
				Iterator itr = list.iterator();

				if (list != null && list.size() > 0) {
					
					while (itr.hasNext()) {

						Object obj[] = (Object[]) itr.next();
						if (obj != null) {
							if (obj.length > 1 && obj[0] != null) {
								materialID = obj[0].toString();
							}
							if (obj.length > 1 && obj[1] != null) {
								materialName = obj[1].toString();
							}
							if (obj.length > 2 && obj[2] != null) {
								batchNo = obj[2].toString();
							}
							if (obj.length > 3 && obj[3] != null) {
								expiryDate = sdf.format((Date) obj[3]);
							}
							if (obj.length > 4 && obj[4] != null) {
								quantity = obj[4].toString();
							}
							if (obj.length > 5 && obj[5] != null) {
								mrp = obj[5].toString();
							}
							if (obj.length > 6 && obj[6] != null) {
								store = obj[6].toString();
							}
							if (obj.length > 7 && obj[7] != null) {
								location = obj[6].toString();
							}
							if (obj.length > 8 && obj[8] != null) {
								productionDate = sdf.format((Date) obj[8]);
							}
							if (obj.length > 9 && obj[9] != null) {
								generatedBy = obj[9].toString();
							}
							if (obj.length > 10 && obj[10] != null) {
								generatedTime = obj[10].toString();
							} else {
								generatedTime = "";
							}
						    }

						HSSFRow row13 = sheet1.createRow(lastRow++);
						row13.setHeightInPoints(30);
						
						HSSFCell cell155 = row13.createCell(0);
						cell155.setCellValue(new HSSFRichTextString(materialID.toString()));
						

						HSSFCell cell156 = row13.createCell(1);
						cell156.setCellValue(new HSSFRichTextString(materialName.toString()));

						HSSFCell cell157 = row13.createCell(2);
						cell157.setCellValue(new HSSFRichTextString(batchNo.toString()));

						HSSFCell cell158 = row13.createCell(3);
						cell158.setCellValue(new HSSFRichTextString(expiryDate.toString()));

						HSSFCell cell159 = row13.createCell(4);
						cell159.setCellValue(new HSSFRichTextString(quantity.toString()));

						HSSFCell cell160 = row13.createCell(5);
						cell160.setCellValue(new HSSFRichTextString(mrp.toString()));

						HSSFCell cell161 = row13.createCell(6);
						cell161.setCellValue(new HSSFRichTextString(store.toString()));

						HSSFCell cell162 = row13.createCell(7);
						cell162.setCellValue(new HSSFRichTextString(location.toString()));

						HSSFCell cell163 = row13.createCell(8);
						cell163.setCellValue(new HSSFRichTextString(productionDate.toString()));

						HSSFCell cell164 = row13.createCell(9);
						cell164.setCellValue(new HSSFRichTextString(generatedBy.toString()));

						HSSFCell cell165 = row13.createCell(10);
						cell165.setCellValue(new HSSFRichTextString(generatedTime.toString()));
					   }
				       } else {
					HSSFRow row4 = sheet1.createRow(4);
					row3.setHeightInPoints(30);
					row3.setRowStyle(cellStyle2);

					HSSFCell cell32 = row4.createCell(6);
					cell32.setCellValue(new HSSFRichTextString("No       Data       Available"));
					cell32.setCellStyle(cellStyle2);
				}
				HSSFCellStyle style22 = workbook2.createCellStyle();
				Font fon22t = workbook2.createFont();
				fon22t.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style22.setFont(font);
				style22.setWrapText(false);

				HSSFCellStyle cellStyle22 = workbook2.createCellStyle();
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBottomBorderColor(IndexedColors.BLACK.getIndex());

				HSSFFont hSSFFont22 = workbook2.createFont();
				hSSFFont22.setFontName(HSSFFont.FONT_ARIAL);
				
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle22.setFont(hSSFFont2);
				cellStyle22.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				
				
				cellStyle22.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFRow row35 = sheet1.createRow(lastRow + 1);
				
				row35.setRowStyle(cellStyle2);

			} catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return workbook2;
		}

		public HSSFWorkbook generateGRNReportExcel(ArrayList list,HttpServletRequest request) {
			try {
				

				String purchaseOrderDate 						= "";
				String purchaseNumber 							= "";
				String challan 									= "";
				String vendor 									= "";
				String materialGroup 							= "";
				String drugId 									= "";
				String drugName 								= "";
				String grn 										= "";
				String batchNo 									= "";
				String expiryDate 								= "";
				String quantity 								= "";
				String costingPrice 							= "";
				String discountAmount 							= "";
				String amountWithoutVat 						= "";
				String vatPercentage 							= "";
				String vatAmount 								= "";
				String totalAmount 								= "";
				String mrp 										= "";
				String generatedBy 								= "";
				String store 									= "";
				String grnStoreId 								= "";
				String storeDesc 								= "";
				
				double CostingPrice 							= 0.00;
				double DiscountAmount 							= 0.00;
				double AmountWithoutVat 						=  0.00;
				double VatPercentage 							=  0.00;
				double VatAmount 								=  0.00;
				double Mrp 										=  0.00;
				DecimalFormat df     	                        = 	new DecimalFormat("#0.00");
				double TotalAmount 								= 0.00;
				
				String fromDate1 								= "";
				String toDate1 									= "";
				
				if (request.getParameter("fromDate") != null) {
					fromDate1 = request.getParameter("fromDate");
				}
				if (request.getParameter("toDate") != null) {
					toDate1 = request.getParameter("toDate");
				}

				if (request.getParameter("grnStoreId") != null && !request.getParameter("grnStoreId").equals("")) {

					grnStoreId = request.getParameter("grnStoreId");
					storeDesc = util.getSingleColumnFromTblWithTwoConditions("storeDesc", "MasterStoreTbl", "storeId", grnStoreId,"", "");
				}
				String header 						= "GRN Detail Report";

				HSSFSheet sheet1 = workbook2.createSheet("generateGRNDetailReportExcel");
				
				sheet1.setColumnWidth(1, 3000);
				sheet1.setColumnWidth(2, 5000);
				sheet1.setColumnWidth(3, 5000);
				sheet1.setColumnWidth(4, 5000);
				sheet1.setColumnWidth(5, 5000);
				sheet1.setColumnWidth(6, 5000);
				sheet1.setColumnWidth(7, 5000);
				sheet1.setColumnWidth(8, 5000);
				sheet1.setColumnWidth(9, 5000);
				sheet1.setColumnWidth(10, 5000);
				sheet1.setColumnWidth(11, 5000);
				sheet1.setColumnWidth(12, 5000);
				sheet1.setColumnWidth(13, 5000);
				sheet1.setColumnWidth(14, 5000);
				sheet1.setColumnWidth(15, 5000);
				sheet1.setColumnWidth(16, 5000);
				sheet1.setColumnWidth(17, 5000);
				sheet1.setColumnWidth(18, 5000);
				sheet1.setColumnWidth(19, 5000);
				sheet1.setColumnWidth(20, 5000);
				sheet1.setColumnWidth(21, 5000);
				

				HSSFRow row1 = sheet1.createRow(1);
				HSSFCell cell1 = row1.createCell(4);
				cell1.setCellValue(new HSSFRichTextString(header));
				HSSFCellStyle cellStyle = workbook2.createCellStyle();
				HSSFFont hSSFFont = workbook2.createFont();
				hSSFFont.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont.setColor(HSSFColor.BLACK.index);
				cellStyle.setFont(hSSFFont);
				cell1.setCellStyle(cellStyle);
				// Style for row12
				HSSFCellStyle cellStyle2 = workbook2.createCellStyle();
				cellStyle2.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setBottomBorderColor(IndexedColors.BLACK.getIndex());//
				HSSFFont hSSFFont2 = workbook2.createFont();
				hSSFFont2.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont2.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle2.setFont(hSSFFont2);
				cellStyle2.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFCellStyle style = workbook2.createCellStyle();
				Font font = workbook2.createFont();
				font.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style.setFont(font);

				HSSFRow row2 = sheet1.createRow(2);
				row2.setHeightInPoints(40);

				row2.setRowStyle(cellStyle2);
				HSSFCell cell10 = row2.createCell(3);
				cell10.setCellValue(new HSSFRichTextString("From Date"));
				cell10.setCellStyle(cellStyle2);

				HSSFCell cell11 = row2.createCell(4);
				cell11.setCellValue(new HSSFRichTextString(fromDate1.toString()));
				cell11.setCellStyle(cellStyle2);

				HSSFCell cell12 = row2.createCell(5);
				cell12.setCellValue(new HSSFRichTextString("To Date"));
				cell12.setCellStyle(cellStyle2);

				HSSFCell cell13 = row2.createCell(6);
				cell13.setCellValue(new HSSFRichTextString(toDate1.toString()));
				cell13.setCellStyle(cellStyle2);

				HSSFCell cell14 = row2.createCell(7);
				cell14.setCellValue(new HSSFRichTextString("Storage Location"));
				cell14.setCellStyle(cellStyle2);

				HSSFCell cell15 = row2.createCell(8);
				cell15.setCellValue(new HSSFRichTextString(storeDesc.toString()));
				cell15.setCellStyle(cellStyle2);

				HSSFRow row3 = sheet1.createRow(3);
				row3.setHeightInPoints(30);
				row3.setRowStyle(cellStyle2);

				HSSFCell cell21 = row3.createCell(0);
				cell21.setCellValue(new HSSFRichTextString("PURCHASE ORDER DATE"));
				cell21.setCellStyle(cellStyle2);

				HSSFCell cell22 = row3.createCell(1);
				cell22.setCellValue(new HSSFRichTextString("PURCHASE NUMBER"));
				cell22.setCellStyle(cellStyle2);

				HSSFCell cell23 = row3.createCell(2);
				cell23.setCellValue(new HSSFRichTextString("CHALLAN"));
				cell23.setCellStyle(cellStyle2);

				HSSFCell cell24 = row3.createCell(3);
				cell24.setCellValue(new HSSFRichTextString("VENDOR"));
				cell24.setCellStyle(cellStyle2);

				HSSFCell cell25 = row3.createCell(4);
				cell25.setCellValue(new HSSFRichTextString("Material Group"));
				cell25.setCellStyle(cellStyle2);

				HSSFCell cell26 = row3.createCell(5);
				cell26.setCellValue(new HSSFRichTextString("DRUG ID"));
				cell26.setCellStyle(cellStyle2);

				HSSFCell cell27 = row3.createCell(6);
				cell27.setCellValue(new HSSFRichTextString("DRUG NAME"));
				cell27.setCellStyle(cellStyle2);

				HSSFCell cell28 = row3.createCell(7);
				cell28.setCellValue(new HSSFRichTextString("GRN"));
				cell28.setCellStyle(cellStyle2);

				HSSFCell cell29 = row3.createCell(8);
				cell29.setCellValue(new HSSFRichTextString("GRN DATE"));
				cell29.setCellStyle(cellStyle2);

				HSSFCell cell30 = row3.createCell(9);
				cell30.setCellValue(new HSSFRichTextString("BATCH NO"));
				cell30.setCellStyle(cellStyle2);

				HSSFCell cell31 = row3.createCell(10);
				cell31.setCellValue(new HSSFRichTextString("EXPIRY DATE"));
				cell31.setCellStyle(cellStyle2);

				HSSFCell cell32 = row3.createCell(11);
				cell32.setCellValue(new HSSFRichTextString("QUANTITY"));
				cell32.setCellStyle(cellStyle2);

				HSSFCell cell33 = row3.createCell(12);
				cell33.setCellValue(new HSSFRichTextString("COSTING PRICE"));
				cell33.setCellStyle(cellStyle2);

				HSSFCell cell34 = row3.createCell(13);
				cell34.setCellValue(new HSSFRichTextString("DISCOUNT AMOUNT"));
				cell34.setCellStyle(cellStyle2);

				HSSFCell cell35 = row3.createCell(14);
				cell35.setCellValue(new HSSFRichTextString("AMOUNT WITHOUT VAT"));
				cell35.setCellStyle(cellStyle2);

				HSSFCell cell36 = row3.createCell(15);
				cell36.setCellValue(new HSSFRichTextString("VAT PERCENTAGE"));
				cell36.setCellStyle(cellStyle2);

				HSSFCell cell37 = row3.createCell(16);
				cell37.setCellValue(new HSSFRichTextString("VAT AMOUNT"));
				cell37.setCellStyle(cellStyle2);

				HSSFCell cell38 = row3.createCell(17);
				cell38.setCellValue(new HSSFRichTextString("TOTAL AMOUNT"));
				cell38.setCellStyle(cellStyle2);

				HSSFCell cell39 = row3.createCell(18);
				cell39.setCellValue(new HSSFRichTextString("MRP"));
				cell39.setCellStyle(cellStyle2);

				HSSFCell cell40 = row3.createCell(19);
				cell40.setCellValue(new HSSFRichTextString("GENERATED BY"));
				cell40.setCellStyle(cellStyle2);

				HSSFCell cell41 = row3.createCell(20);
				cell41.setCellValue(new HSSFRichTextString("STORE"));
				cell41.setCellStyle(cellStyle2);

				HSSFCellStyle styleBed = workbook2.createCellStyle();
				HSSFFont styleBedFont = workbook2.createFont();
				styleBedFont.setFontName(HSSFFont.FONT_ARIAL);
				styleBedFont.setFontHeightInPoints((short) 12);
				styleBedFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				styleBedFont.setColor(HSSFColor.BLACK.index);
				styleBed.setFont(styleBedFont);

				int lastRow = sheet1.getLastRowNum() + 1;
				Integer sNo = 0;

				Iterator itr = list.iterator();

				if (list != null && list.size() > 0) {

					
					while (itr.hasNext()) {
						sNo = sNo + 1;
						Object obj[] = (Object[]) itr.next();

						if (obj != null) {
			
								if (obj.length > 0 && obj[0] != null) {
									purchaseOrderDate = obj[0].toString();
								}
								if (obj.length > 1 && obj[1] != null) {
									purchaseNumber = obj[1].toString();
								}
								if (obj.length > 2 && obj[2] != null) {
									challan = obj[2].toString();
								}

								if (obj.length > 3 && obj[3] != null) {
									vendor = obj[3].toString();
								}
								if (obj.length > 20 && obj[20] != null) {
									materialGroup = obj[20].toString();
								}
								if (obj.length > 4 && obj[4] != null) {
									drugId = obj[4].toString();
								}
								if (obj.length > 5 && obj[5] != null) {
									drugName = obj[5].toString();
								} else {
									totalAmount = "";
								}
								if (obj.length > 6 && obj[6] != null) {
									grn = obj[6].toString();
								}
								if (obj.length > 8 && obj[8] != null) {
									batchNo = obj[8].toString();
								}
								if (obj.length > 9 && obj[9] != null) {
									expiryDate = obj[9].toString();
								}
								if (obj.length > 10 && obj[10] != null) {
									quantity = obj[10].toString();
								}
								if (obj.length > 11 && obj[11] != null) {
									costingPrice = obj[11].toString();
								}
								if (obj.length > 12 && obj[12] != null) {
									discountAmount = obj[12].toString();
								}
								if (obj.length > 13 && obj[13] != null) {
									amountWithoutVat = obj[13].toString();
								}
								if (obj.length > 14 && obj[14] != null) {
									vatPercentage = obj[14].toString();
								}
								if (obj.length > 15 && obj[15] != null) {
									vatAmount = obj[15].toString();
								}
								if (obj.length > 16 && obj[16] != null) {
									totalAmount = obj[16].toString();
								}
								if (obj.length > 17 && obj[17] != null) {
									mrp = obj[17].toString();
								}
								if (obj.length > 18 && obj[18] != null) {
									generatedBy = obj[18].toString();
								}
								if (obj.length > 19 && obj[19] != null) {
									store = obj[19].toString();
								}
							}
				
							if (totalAmount != null && !totalAmount.equals("")) {
								TotalAmount = Double.parseDouble(totalAmount)+ TotalAmount;
							}
							if (costingPrice != null && !costingPrice.equals("")) {
								CostingPrice = Double.parseDouble(costingPrice)+ CostingPrice;
							}
							if (discountAmount != null && !discountAmount.equals("")) {
								DiscountAmount = Double.parseDouble(discountAmount)+ DiscountAmount;
							}
							if (amountWithoutVat != null && !amountWithoutVat.equals("")) {
								AmountWithoutVat = Double.parseDouble(amountWithoutVat)+ AmountWithoutVat;
							}
							if (vatPercentage != null && !vatPercentage.equals("")) {
								VatPercentage = Double.parseDouble(vatPercentage)+ VatPercentage;
							}

							if (vatAmount != null && !vatAmount.equals("")) {
								VatAmount = Double.parseDouble(vatAmount)+ VatAmount;
							}
							if (totalAmount != null && !totalAmount.equals("")) {
								TotalAmount = Double.parseDouble(totalAmount)+ TotalAmount;
							}
							if (mrp != null && !mrp.equals("")) {
								Mrp = Double.parseDouble(mrp) + Mrp;
							}
						    
						HSSFRow row13 = sheet1.createRow(lastRow++);
						row13.setHeightInPoints(30);
						

						
						HSSFCell cell155 = row13.createCell(0);
						cell155.setCellValue(new HSSFRichTextString(purchaseOrderDate.toString()));
						

						HSSFCell cell156 = row13.createCell(1);
						cell156.setCellValue(new HSSFRichTextString(purchaseNumber.toString()));

						HSSFCell cell157 = row13.createCell(2);
						cell157.setCellValue(new HSSFRichTextString(challan.toString()));

						HSSFCell cell158 = row13.createCell(3);
						cell158.setCellValue(new HSSFRichTextString(vendor.toString()));

						HSSFCell cell159 = row13.createCell(4);
						cell159.setCellValue(new HSSFRichTextString(materialGroup.toString()));

						HSSFCell cell160 = row13.createCell(5);
						cell160.setCellValue(new HSSFRichTextString(drugId.toString()));

						HSSFCell cell161 = row13.createCell(6);
						cell161.setCellValue(new HSSFRichTextString(drugName.toString()));

						HSSFCell cell162 = row13.createCell(7);
						cell162.setCellValue(new HSSFRichTextString(grn.toString()));

						HSSFCell cell163 = row13.createCell(8);
						cell163.setCellValue(new HSSFRichTextString(batchNo.toString()));

						HSSFCell cell164 = row13.createCell(9);
						cell164.setCellValue(new HSSFRichTextString(batchNo.toString()));

						HSSFCell cell165 = row13.createCell(10);
						cell165.setCellValue(new HSSFRichTextString(expiryDate.toString()));

						HSSFCell cell166 = row13.createCell(11);
						cell166.setCellValue(new HSSFRichTextString(quantity.toString()));

						HSSFCell cell167 = row13.createCell(12);
						cell167.setCellValue(new HSSFRichTextString(costingPrice.toString()));

						HSSFCell cell168 = row13.createCell(13);
						cell168.setCellValue(new HSSFRichTextString(discountAmount.toString()));

						HSSFCell cell169 = row13.createCell(14);
						cell169.setCellValue(new HSSFRichTextString(amountWithoutVat.toString()));

						HSSFCell cell170 = row13.createCell(15);
						cell170.setCellValue(new HSSFRichTextString(vatPercentage.toString()));

						HSSFCell cell171 = row13.createCell(16);
						cell171.setCellValue(new HSSFRichTextString(vatAmount.toString()));

						HSSFCell cell172 = row13.createCell(17);
						cell172.setCellValue(new HSSFRichTextString(totalAmount.toString()));

						HSSFCell cell173 = row13.createCell(18);
						cell173.setCellValue(new HSSFRichTextString(mrp.toString()));

						HSSFCell cell174 = row13.createCell(19);
						cell174.setCellValue(new HSSFRichTextString(generatedBy.toString()));

						HSSFCell cell175 = row13.createCell(20);
						cell175.setCellValue(new HSSFRichTextString(store.toString()));
					}
		       } else {
					HSSFRow row4 = sheet1.createRow(4);
					row3.setHeightInPoints(30);
					row3.setRowStyle(cellStyle2);

					HSSFCell cell42 = row4.createCell(6);
					cell42.setCellValue(new HSSFRichTextString("No       Data       Available"));
					cell42.setCellStyle(cellStyle2);
				}

				HSSFCellStyle style22 = workbook2.createCellStyle();
				Font fon22t = workbook2.createFont();
				fon22t.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style22.setFont(font);
				style22.setWrapText(false);

				HSSFCellStyle cellStyle22 = workbook2.createCellStyle();
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBottomBorderColor(IndexedColors.BLACK.getIndex());

				HSSFFont hSSFFont22 = workbook2.createFont();
				hSSFFont22.setFontName(HSSFFont.FONT_ARIAL);
				
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle22.setFont(hSSFFont2);
				cellStyle22.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				
				
				cellStyle22.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFRow row35 = sheet1.createRow(lastRow + 1);
				
				row35.setRowStyle(cellStyle2);
				HSSFCell cell157 = row35.createCell(11);
				cell157.setCellValue(new HSSFRichTextString("Total"));
				cell157.setCellStyle(cellStyle2);
				
				HSSFCell cell158 = row35.createCell(12);
				cell158.setCellValue(new HSSFRichTextString(String.valueOf(df.format(CostingPrice))));
				cell158.setCellStyle(cellStyle2);
				
				HSSFCell cell159 = row35.createCell(13);
				cell159.setCellValue(new HSSFRichTextString(String.valueOf(df.format(DiscountAmount))));
				cell159.setCellStyle(cellStyle2);
				
				HSSFCell cell160 = row35.createCell(14);
				cell160.setCellValue(new HSSFRichTextString(String.valueOf(df.format(AmountWithoutVat))));
				cell160.setCellStyle(cellStyle2);
				
				HSSFCell cell161 = row35.createCell(15);
				cell161.setCellValue(new HSSFRichTextString(String.valueOf(df.format(VatPercentage))));
				cell161.setCellStyle(cellStyle2);
				
				HSSFCell cell162 = row35.createCell(16);
				cell162.setCellValue(new HSSFRichTextString(String.valueOf(df.format(VatAmount))));
				cell162.setCellStyle(cellStyle2);
				
				HSSFCell cell163 = row35.createCell(17);
				cell163.setCellValue(new HSSFRichTextString(String.valueOf(df.format(TotalAmount))));
				cell163.setCellStyle(cellStyle2);
				
				HSSFCell cell164 = row35.createCell(18);
				cell164.setCellValue(new HSSFRichTextString(String.valueOf(df.format(Mrp))));
				cell164.setCellStyle(cellStyle2);
				
		} catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return workbook2;
		   }
		   
		
		public Workbook generateProductInwardOutwardReportExcel(ArrayList list,HttpServletRequest request) {
			try {
				

				String materialName 							= "";
				String transcationNo 							= "";
				String date 									= "";
				String invoicePatientName 						= "";
				String vendorStore 								= "";
				String quantity 								= "";
				String costPrice 								= "";
				String amount 									= "";
				String mrp 										= "";
				String storeDesc 								= "";
				String grnStoreId 								= "";
				
				String fromDate1 								= "";
				String toDate1 									= "";
				
				if (request.getParameter("fromDate") != null) {
					fromDate1 = request.getParameter("fromDate");
				}
				if (request.getParameter("toDate") != null) {
					toDate1 = request.getParameter("toDate");
				}
				if (request.getParameter("grnStoreId") != null && !request.getParameter("grnStoreId").equals("")) {

					grnStoreId = request.getParameter("grnStoreId");
					storeDesc = util.getSingleColumnFromTblWithTwoConditions("storeDesc", "MasterStoreTbl ", "storeId", grnStoreId,"", "");
				}
				String header                = "Product In ward Out ward Report  ";

				long serverTime = System.currentTimeMillis(); // Get current server
																// time.

				SimpleDateFormat sdf = new SimpleDateFormat("dd:MMM:yyyy");

				java.util.Date resultDate = new java.util.Date(serverTime);
				date = sdf.format(resultDate);
				
				HSSFSheet sheet1 = workbook2.createSheet("generateProductInwardOutwardReportExcel");
				
				sheet1.setColumnWidth(1, 3000);
				sheet1.setColumnWidth(2, 5000);
				sheet1.setColumnWidth(3, 5000);
				sheet1.setColumnWidth(4, 5000);
				sheet1.setColumnWidth(5, 5000);
				sheet1.setColumnWidth(6, 5000);
				sheet1.setColumnWidth(7, 5000);
				sheet1.setColumnWidth(8, 5000);
				sheet1.setColumnWidth(9, 5000);
				sheet1.setColumnWidth(10, 5000);

				HSSFRow row1 = sheet1.createRow(1);
				HSSFCell cell1 = row1.createCell(4);
				cell1.setCellValue(new HSSFRichTextString(header));
				HSSFCellStyle cellStyle = workbook2.createCellStyle();
				HSSFFont hSSFFont = workbook2.createFont();
				hSSFFont.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont.setColor(HSSFColor.BLACK.index);
				cellStyle.setFont(hSSFFont);
				cell1.setCellStyle(cellStyle);
				// Style for row12
				HSSFCellStyle cellStyle2 = workbook2.createCellStyle();
				cellStyle2.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setBottomBorderColor(IndexedColors.BLACK.getIndex());//
				HSSFFont hSSFFont2 = workbook2.createFont();
				hSSFFont2.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont2.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle2.setFont(hSSFFont2);
				cellStyle2.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFCellStyle style = workbook2.createCellStyle();
				Font font = workbook2.createFont();
				font.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style.setFont(font);

				HSSFRow row2 = sheet1.createRow(2);
				row2.setHeightInPoints(40);

				row2.setRowStyle(cellStyle2);
				HSSFCell cell10 = row2.createCell(3);
				cell10.setCellValue(new HSSFRichTextString("From Date"));
				cell10.setCellStyle(cellStyle2);

				HSSFCell cell11 = row2.createCell(4);
				cell11.setCellValue(new HSSFRichTextString(fromDate1.toString()));
				cell11.setCellStyle(cellStyle2);

				HSSFCell cell12 = row2.createCell(5);
				cell12.setCellValue(new HSSFRichTextString("To Date"));
				cell12.setCellStyle(cellStyle2);

				HSSFCell cell13 = row2.createCell(6);
				cell13.setCellValue(new HSSFRichTextString(toDate1.toString()));
				cell13.setCellStyle(cellStyle2);

				HSSFCell cell20 = row2.createCell(13);
				cell20.setCellValue(new HSSFRichTextString("Storage Location"));
				cell20.setCellStyle(cellStyle2);

				HSSFCell cell21 = row2.createCell(14);
				cell21.setCellValue(new HSSFRichTextString(storeDesc.toString()));
				cell21.setCellStyle(cellStyle2);

				HSSFRow row3 = sheet1.createRow(3);
				row3.setHeightInPoints(30);
				row3.setRowStyle(cellStyle2);

				HSSFCell cell22 = row3.createCell(0);
				cell22.setCellValue(new HSSFRichTextString("S.No"));
				cell22.setCellStyle(cellStyle2);

				HSSFCell cell23 = row3.createCell(1);
				cell23.setCellValue(new HSSFRichTextString("Material Name"));
				cell23.setCellStyle(cellStyle2);

				HSSFCell cell24 = row3.createCell(2);
				cell24.setCellValue(new HSSFRichTextString("Transcation No"));
				cell24.setCellStyle(cellStyle2);

				HSSFCell cell25 = row3.createCell(3);
				cell25.setCellValue(new HSSFRichTextString("Date"));
				cell25.setCellStyle(cellStyle2);

				HSSFCell cell26 = row3.createCell(4);
				cell26.setCellValue(new HSSFRichTextString("Invoice/Patient Name"));
				cell26.setCellStyle(cellStyle2);

				HSSFCell cell27 = row3.createCell(5);
				cell27.setCellValue(new HSSFRichTextString("Vendor/Store"));
				cell27.setCellStyle(cellStyle2);

				HSSFCell cell28 = row3.createCell(6);
				cell28.setCellValue(new HSSFRichTextString("Quantity"));
				cell28.setCellStyle(cellStyle2);

				HSSFCell cell29 = row3.createCell(7);
				cell29.setCellValue(new HSSFRichTextString("Cost Price"));
				cell29.setCellStyle(cellStyle2);

				HSSFCell cell30 = row3.createCell(8);
				cell30.setCellValue(new HSSFRichTextString("Amount"));
				cell30.setCellStyle(cellStyle2);

				HSSFCell cell31 = row3.createCell(9);
				cell31.setCellValue(new HSSFRichTextString("MRP"));
				cell31.setCellStyle(cellStyle2);

				HSSFCellStyle styleBed = workbook2.createCellStyle();
				HSSFFont styleBedFont = workbook2.createFont();
				styleBedFont.setFontName(HSSFFont.FONT_ARIAL);
				styleBedFont.setFontHeightInPoints((short) 12);
				styleBedFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				styleBedFont.setColor(HSSFColor.BLACK.index);
				styleBed.setFont(styleBedFont);

				int lastRow = sheet1.getLastRowNum() + 1;
				Integer sNo = 0;

				Iterator itr = list.iterator();

				if (list != null && list.size() > 0) {

					
					while (itr.hasNext()) {
						sNo = sNo + 1;
						Object obj[] = (Object[]) itr.next();

						if (obj != null) {
							if (obj.length > 0 && obj[0] != null) {
								materialName = obj[0].toString();
							}
							if (obj.length > 1 && obj[1] != null) {
								transcationNo = obj[1].toString();
							}
							if (obj.length > 2 && obj[2] != null) {
								date = util.convertDatetoAge(obj[2].toString());
							}
							if (obj.length > 3 && obj[3] != null) {
								invoicePatientName = obj[3].toString();
							}
							if (obj.length > 4 && obj[4] != null) {
								vendorStore = obj[4].toString();
							}
							if (obj.length > 5 && obj[5] != null) {
								quantity = obj[5].toString();
							}
							if (obj.length > 6 && obj[6] != null) {
								costPrice = obj[6].toString();
							}
							if (obj.length > 7 && obj[7] != null) {
								amount = obj[7].toString();
							}
							if (obj.length > 8 && obj[8] != null) {
								mrp = obj[8].toString();
							}
						    }

						HSSFRow row13 = sheet1.createRow(lastRow++);
						row13.setHeightInPoints(30);
						

						HSSFCell cell154 = row13.createCell(0);
						cell154.setCellValue(new HSSFRichTextString(sNo.toString()));
						

						HSSFCell cell155 = row13.createCell(1);
						cell155.setCellValue(new HSSFRichTextString(materialName.toString()));
						

						HSSFCell cell156 = row13.createCell(2);
						cell156.setCellValue(new HSSFRichTextString(transcationNo.toString()));

						HSSFCell cell157 = row13.createCell(3);
						cell157.setCellValue(new HSSFRichTextString(date.toString()));

						HSSFCell cell158 = row13.createCell(4);
						cell158.setCellValue(new HSSFRichTextString(invoicePatientName.toString()));

						HSSFCell cell159 = row13.createCell(5);
						cell159.setCellValue(new HSSFRichTextString(vendorStore.toString()));

						HSSFCell cell160 = row13.createCell(6);
						cell160.setCellValue(new HSSFRichTextString(quantity.toString()));

						HSSFCell cell161 = row13.createCell(7);
						cell161.setCellValue(new HSSFRichTextString(costPrice.toString()));

						HSSFCell cell162 = row13.createCell(8);
						cell162.setCellValue(new HSSFRichTextString(amount.toString()));

						HSSFCell cell163 = row13.createCell(9);
						cell163.setCellValue(new HSSFRichTextString(mrp.toString()));
					    }
				        } else {
					HSSFRow row4 = sheet1.createRow(4);
					row3.setHeightInPoints(30);
					row3.setRowStyle(cellStyle2);

					HSSFCell cell32 = row4.createCell(6);
					cell32.setCellValue(new HSSFRichTextString("No       Data       Available"));
					cell32.setCellStyle(cellStyle2);
				}
				HSSFCellStyle style22 = workbook2.createCellStyle();
				Font fon22t = workbook2.createFont();
				fon22t.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style22.setFont(font);
				style22.setWrapText(false);

				HSSFCellStyle cellStyle22 = workbook2.createCellStyle();
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBottomBorderColor(IndexedColors.BLACK.getIndex());

				HSSFFont hSSFFont22 = workbook2.createFont();
				hSSFFont22.setFontName(HSSFFont.FONT_ARIAL);
				
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle22.setFont(hSSFFont2);
				cellStyle22.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				
				
				cellStyle22.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFRow row35 = sheet1.createRow(lastRow + 1);
				
				row35.setRowStyle(cellStyle22);

			  } catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
			 }
			  return workbook2;
		    }

		public Workbook generateGrnReturnReportExcel(ArrayList list,HttpServletRequest request) {
			try {
				

				String sno 							= "";
				String poID 						= "";
				String grnId 						= "";
				String storeName 					= "";
				String vendorName 					= "";
				String materialServiceId 			= "";
				String materialServiceName 			= "";
				String returnAmount 				= "";
				String reasonForReturn 				= "";
				String generatedBy 					= "";
				String generatedDateTime 			= "";

				String fromDate1 					= "";
				String toDate1 						= "";
				
				if (request.getParameter("fromDate") != null) {
					fromDate1 = request.getParameter("fromDate");
				}
				if (request.getParameter("toDate") != null) {
					toDate1 = request.getParameter("toDate");
				}
				String header 							= " Grn Return Report ";

				HSSFSheet sheet1 = workbook2.createSheet("generateGrnReturnReportExcel");
				
				sheet1.setColumnWidth(1, 3000);
				sheet1.setColumnWidth(2, 5000);
				sheet1.setColumnWidth(3, 5000);
				sheet1.setColumnWidth(4, 5000);
				sheet1.setColumnWidth(5, 5000);
				sheet1.setColumnWidth(6, 5000);
				sheet1.setColumnWidth(7, 5000);
				sheet1.setColumnWidth(8, 5000);
				sheet1.setColumnWidth(9, 5000);
				sheet1.setColumnWidth(10, 5000);
				sheet1.setColumnWidth(11, 5000);

				HSSFRow row1 = sheet1.createRow(1);
				HSSFCell cell1 = row1.createCell(4);
				cell1.setCellValue(new HSSFRichTextString(header));
				HSSFCellStyle cellStyle = workbook2.createCellStyle();
				HSSFFont hSSFFont = workbook2.createFont();
				hSSFFont.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont.setColor(HSSFColor.BLACK.index);
				cellStyle.setFont(hSSFFont);
				cell1.setCellStyle(cellStyle);
				// Style for row12
				HSSFCellStyle cellStyle2 = workbook2.createCellStyle();
				cellStyle2.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setBottomBorderColor(IndexedColors.BLACK.getIndex());//
				HSSFFont hSSFFont2 = workbook2.createFont();
				hSSFFont2.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont2.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle2.setFont(hSSFFont2);
				cellStyle2.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFCellStyle style = workbook2.createCellStyle();
				Font font = workbook2.createFont();
				font.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style.setFont(font);

				HSSFRow row2 = sheet1.createRow(2);
				row2.setHeightInPoints(40);

				row2.setRowStyle(cellStyle2);
				HSSFCell cell10 = row2.createCell(3);
				cell10.setCellValue(new HSSFRichTextString("From Date"));
				cell10.setCellStyle(cellStyle2);

				HSSFCell cell11 = row2.createCell(4);
				cell11.setCellValue(new HSSFRichTextString(fromDate1.toString()));
				cell11.setCellStyle(cellStyle2);

				HSSFCell cell12 = row2.createCell(5);
				cell12.setCellValue(new HSSFRichTextString("To Date"));
				cell12.setCellStyle(cellStyle2);

				HSSFCell cell13 = row2.createCell(6);
				cell13.setCellValue(new HSSFRichTextString(toDate1.toString()));
				cell13.setCellStyle(cellStyle2);

				HSSFRow row3 = sheet1.createRow(3);
				row3.setHeightInPoints(30);
				row3.setRowStyle(cellStyle2);

				HSSFCell cell20 = row3.createCell(0);
				cell20.setCellValue(new HSSFRichTextString("S.No"));
				cell20.setCellStyle(cellStyle2);

				HSSFCell cell21 = row3.createCell(1);
				cell21.setCellValue(new HSSFRichTextString("Po ID"));
				cell21.setCellStyle(cellStyle2);

				HSSFCell cell22 = row3.createCell(2);
				cell22.setCellValue(new HSSFRichTextString("Grn Id"));
				cell22.setCellStyle(cellStyle2);

				HSSFCell cell23 = row3.createCell(3);
				cell23.setCellValue(new HSSFRichTextString("Store Name"));
				cell23.setCellStyle(cellStyle2);

				HSSFCell cell24 = row3.createCell(4);
				cell24.setCellValue(new HSSFRichTextString("Vendor Name"));
				cell24.setCellStyle(cellStyle2);

				HSSFCell cell25 = row3.createCell(5);
				cell25.setCellValue(new HSSFRichTextString("Material Service Id"));
				cell25.setCellStyle(cellStyle2);

				HSSFCell cell26 = row3.createCell(6);
				cell26.setCellValue(new HSSFRichTextString("material service Name"));
				cell26.setCellStyle(cellStyle2);

				HSSFCell cell27 = row3.createCell(7);
				cell27.setCellValue(new HSSFRichTextString("Return Amount"));
				cell27.setCellStyle(cellStyle2);

				HSSFCell cell28 = row3.createCell(8);
				cell28.setCellValue(new HSSFRichTextString("Reason For Return"));
				cell28.setCellStyle(cellStyle2);

				HSSFCell cell29 = row3.createCell(9);
				cell29.setCellValue(new HSSFRichTextString("Generated By"));
				cell29.setCellStyle(cellStyle2);

				HSSFCell cell30 = row3.createCell(10);
				cell30.setCellValue(new HSSFRichTextString("Generated Date:Time"));
				cell30.setCellStyle(cellStyle2);

				HSSFCellStyle styleBed = workbook2.createCellStyle();
				HSSFFont styleBedFont = workbook2.createFont();
				styleBedFont.setFontName(HSSFFont.FONT_ARIAL);
				styleBedFont.setFontHeightInPoints((short) 12);
				styleBedFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				styleBedFont.setColor(HSSFColor.BLACK.index);
				styleBed.setFont(styleBedFont);

				int lastRow = sheet1.getLastRowNum() + 1;

				Iterator itr = list.iterator();

				if (list != null && list.size() > 0) {

					
					while (itr.hasNext()) {
						Object obj[] = (Object[]) itr.next();
						if (obj != null) {

							if (obj.length > 0 && obj[0] != null) {
								sno = obj[0].toString();
							}
							if (obj.length > 1 && obj[1] != null) {
								poID = obj[1].toString();
							}
							if (obj.length > 2 && obj[2] != null) {
								grnId = obj[2].toString();
							}
							if (obj.length > 3 && obj[3] != null) {
								storeName = obj[3].toString();
							}
							if (obj.length > 4 && obj[4] != null) {
								vendorName = obj[4].toString();
							}
							if (obj.length > 5 && obj[5] != null) {
								materialServiceId = obj[5].toString();
							}
							if (obj.length > 6 && obj[6] != null) {
								materialServiceName = obj[6].toString();
							}
							if (obj.length > 7 && obj[7] != null) {
								returnAmount = obj[7].toString();
							}
							if (obj.length > 8 && obj[8] != null) {
								reasonForReturn = obj[8].toString();
							}
							if (obj.length > 9 && obj[9] != null) {
								generatedBy = obj[9].toString();
							}
							if (obj.length > 10 && obj[10] != null) {
								generatedDateTime = obj[10].toString();
							}
						    }

						HSSFRow row13 = sheet1.createRow(lastRow++);
						row13.setHeightInPoints(30);
						

						HSSFCell cell154 = row13.createCell(0);
						cell154.setCellValue(new HSSFRichTextString(sno.toString()));
						

						HSSFCell cell155 = row13.createCell(1);
						cell155.setCellValue(new HSSFRichTextString(poID.toString()));
						

						HSSFCell cell156 = row13.createCell(2);
						cell156.setCellValue(new HSSFRichTextString(grnId.toString()));

						HSSFCell cell157 = row13.createCell(3);
						cell157.setCellValue(new HSSFRichTextString(storeName.toString()));

						HSSFCell cell158 = row13.createCell(4);
						cell158.setCellValue(new HSSFRichTextString(vendorName.toString()));

						HSSFCell cell159 = row13.createCell(5);
						cell159.setCellValue(new HSSFRichTextString(materialServiceId.toString()));

						HSSFCell cell160 = row13.createCell(6);
						cell160.setCellValue(new HSSFRichTextString(materialServiceName.toString()));

						HSSFCell cell161 = row13.createCell(7);
						cell161.setCellValue(new HSSFRichTextString(returnAmount.toString()));

						HSSFCell cell162 = row13.createCell(8);
						cell162.setCellValue(new HSSFRichTextString(reasonForReturn.toString()));

						HSSFCell cell163 = row13.createCell(9);
						cell163.setCellValue(new HSSFRichTextString(generatedBy.toString()));

						HSSFCell cell164 = row13.createCell(10);
						cell164.setCellValue(new HSSFRichTextString(generatedDateTime.toString()));
					}
				    } else {
					HSSFRow row4 = sheet1.createRow(4);
					row3.setHeightInPoints(30);
					row3.setRowStyle(cellStyle2);

					HSSFCell cell31 = row4.createCell(6);
					cell31.setCellValue(new HSSFRichTextString("No       Data       Available"));
					cell31.setCellStyle(cellStyle2);
				}

				HSSFCellStyle style22 = workbook2.createCellStyle();
				Font fon22t = workbook2.createFont();
				fon22t.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style22.setFont(font);
				style22.setWrapText(false);

				HSSFCellStyle cellStyle22 = workbook2.createCellStyle();
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBottomBorderColor(IndexedColors.BLACK.getIndex());

				HSSFFont hSSFFont22 = workbook2.createFont();
				hSSFFont22.setFontName(HSSFFont.FONT_ARIAL);
				
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle22.setFont(hSSFFont2);
				cellStyle22.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				
				
				cellStyle22.setTopBorderColor(IndexedColors.BLACK.getIndex());
				
				HSSFRow row35 = sheet1.createRow(lastRow + 1);
				
				row35.setRowStyle(cellStyle2);

				HSSFCell cell157 = row35.createCell(6);
				cell157.setCellValue(new HSSFRichTextString(String.valueOf("Total:")));
				cell157.setCellStyle(cellStyle22);

			} catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return workbook2;
		}

		public Workbook generateGRNSummaryReportExcel(ArrayList list,HttpServletRequest request) {
			try {
				

				String grnNo 							= "";
				String poNo 							= "";
				String vendor 							= "";
				String store 							= "";
				String invoiceNo 						= "";
				String amount 							= "";
				String genBy 							= "";
				String genDateTime 						= "";
				double Amount 							= 0.00;
				DecimalFormat df 						= new DecimalFormat("#0.00");

				String fromDate1 						= "";
				String toDate1 							= "";
				
				if (request.getParameter("fromDate") != null) {
					fromDate1 = request.getParameter("fromDate");
				}
				if (request.getParameter("toDate") != null) {
					toDate1 = request.getParameter("toDate");
				}

				String header 						= "GRN Report ";

				HSSFSheet sheet1 = workbook2.createSheet("generateGRNReportExcel");
				
				sheet1.setColumnWidth(1, 3000);
				sheet1.setColumnWidth(2, 5000);
				sheet1.setColumnWidth(3, 5000);
				sheet1.setColumnWidth(4, 5000);
				sheet1.setColumnWidth(5, 5000);
				sheet1.setColumnWidth(6, 5000);
				sheet1.setColumnWidth(7, 5000);
				sheet1.setColumnWidth(8, 5000);
				sheet1.setColumnWidth(9, 5000);

				HSSFRow row1 = sheet1.createRow(1);
				HSSFCell cell1 = row1.createCell(4);
				cell1.setCellValue(new HSSFRichTextString(header));
				HSSFCellStyle cellStyle = workbook2.createCellStyle();
				HSSFFont hSSFFont = workbook2.createFont();
				hSSFFont.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont.setColor(HSSFColor.BLACK.index);
				cellStyle.setFont(hSSFFont);
				cell1.setCellStyle(cellStyle);
				// Style for row12
				HSSFCellStyle cellStyle2 = workbook2.createCellStyle();
				cellStyle2.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setBottomBorderColor(IndexedColors.BLACK.getIndex());//
				HSSFFont hSSFFont2 = workbook2.createFont();
				hSSFFont2.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont2.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle2.setFont(hSSFFont2);
				cellStyle2.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFCellStyle style = workbook2.createCellStyle();
				Font font = workbook2.createFont();
				font.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style.setFont(font);

				HSSFRow row2 = sheet1.createRow(2);
				row2.setHeightInPoints(40);

				row2.setRowStyle(cellStyle2);
				HSSFCell cell10 = row2.createCell(3);
				cell10.setCellValue(new HSSFRichTextString("From Date"));
				cell10.setCellStyle(cellStyle2);

				HSSFCell cell11 = row2.createCell(4);
				cell11.setCellValue(new HSSFRichTextString(fromDate1.toString()));
				cell11.setCellStyle(cellStyle2);

				HSSFCell cell12 = row2.createCell(5);
				cell12.setCellValue(new HSSFRichTextString("To Date"));
				cell12.setCellStyle(cellStyle2);

				HSSFCell cell13 = row2.createCell(6);
				cell13.setCellValue(new HSSFRichTextString(toDate1.toString()));
				cell13.setCellStyle(cellStyle2);

				HSSFRow row3 = sheet1.createRow(3);
				row3.setHeightInPoints(30);
				row3.setRowStyle(cellStyle2);

				HSSFCell cell20 = row3.createCell(0);
				cell20.setCellValue(new HSSFRichTextString("GRN.No."));
				cell20.setCellStyle(cellStyle2);

				HSSFCell cell21 = row3.createCell(1);
				cell21.setCellValue(new HSSFRichTextString("Po No."));
				cell21.setCellStyle(cellStyle2);

				HSSFCell cell22 = row3.createCell(2);
				cell22.setCellValue(new HSSFRichTextString("Vendor"));
				cell22.setCellStyle(cellStyle2);

				HSSFCell cell23 = row3.createCell(3);
				cell23.setCellValue(new HSSFRichTextString("Store"));
				cell23.setCellStyle(cellStyle2);

				HSSFCell cell24 = row3.createCell(4);
				cell24.setCellValue(new HSSFRichTextString("Invoice No."));
				cell24.setCellStyle(cellStyle2);

				HSSFCell cell25 = row3.createCell(5);
				cell25.setCellValue(new HSSFRichTextString(" Amount(Rs.)"));
				cell25.setCellStyle(cellStyle2);

				HSSFCell cell26 = row3.createCell(6);
				cell26.setCellValue(new HSSFRichTextString("Gen By"));
				cell26.setCellStyle(cellStyle2);

				HSSFCell cell27 = row3.createCell(7);
				cell27.setCellValue(new HSSFRichTextString("Gen Date:Time"));
				cell27.setCellStyle(cellStyle2);

				HSSFCellStyle styleBed = workbook2.createCellStyle();
				HSSFFont styleBedFont = workbook2.createFont();
				styleBedFont.setFontName(HSSFFont.FONT_ARIAL);
				styleBedFont.setFontHeightInPoints((short) 12);
				styleBedFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				styleBedFont.setColor(HSSFColor.BLACK.index);
				styleBed.setFont(styleBedFont);

				int lastRow = sheet1.getLastRowNum() + 1;

				Iterator itr = list.iterator();

				if (list != null && list.size() > 0) {

					while (itr.hasNext()) {

						Object obj[] = (Object[]) itr.next();

						if (obj != null) {
							if (obj.length > 1 && obj[0] != null) {
								grnNo = obj[0].toString();
							}
							if (obj.length > 1 && obj[1] != null) {
								poNo = obj[1].toString();
							}
							if (obj.length > 2 && obj[2] != null) {
								vendor = obj[2].toString();
							}
							if (obj.length > 3 && obj[3] != null) {
								store = obj[3].toString();
							}
							if (obj.length > 4 && obj[4] != null) {
								invoiceNo = obj[4].toString();
							}
							if (obj.length > 5 && obj[5] != null) {
								amount = obj[5].toString();
							}
							if (obj.length > 6 && obj[6] != null) {
								genBy = obj[6].toString();
							}
							if (obj.length > 7 && obj[7] != null) {
								genDateTime = obj[7].toString();
							}
						    }
						    if (amount != null && !amount.equals("")) {
							Amount = Double.parseDouble(amount) + Amount;
						    }
						HSSFRow row13 = sheet1.createRow(lastRow++);
						row13.setHeightInPoints(30);
						

						HSSFCell cell155 = row13.createCell(0);
						cell155.setCellValue(new HSSFRichTextString(grnNo.toString()));
						

						HSSFCell cell156 = row13.createCell(1);
						cell156.setCellValue(new HSSFRichTextString(poNo.toString()));

						HSSFCell cell157 = row13.createCell(2);
						cell157.setCellValue(new HSSFRichTextString(vendor.toString()));

						HSSFCell cell158 = row13.createCell(3);
						cell158.setCellValue(new HSSFRichTextString(store.toString()));

						HSSFCell cell159 = row13.createCell(4);
						cell159.setCellValue(new HSSFRichTextString(invoiceNo.toString()));

						HSSFCell cell160 = row13.createCell(5);
						cell160.setCellValue(new HSSFRichTextString(amount.toString()));

						HSSFCell cell161 = row13.createCell(6);
						cell161.setCellValue(new HSSFRichTextString(genBy.toString()));

						HSSFCell cell162 = row13.createCell(7);
						cell162.setCellValue(new HSSFRichTextString(genDateTime.toString()));
					   }
				       } else {
					HSSFRow row4 = sheet1.createRow(4);
					row3.setHeightInPoints(30);
					row3.setRowStyle(cellStyle2);

					HSSFCell cell28 = row4.createCell(6);
					cell28.setCellValue(new HSSFRichTextString("No       Data       Available"));
					cell28.setCellStyle(cellStyle2);
				}
				HSSFCellStyle style22 = workbook2.createCellStyle();
				Font fon22t = workbook2.createFont();
				fon22t.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style22.setFont(font);
				style22.setWrapText(false);

				HSSFCellStyle cellStyle22 = workbook2.createCellStyle();
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBottomBorderColor(IndexedColors.BLACK.getIndex());

				HSSFFont hSSFFont22 = workbook2.createFont();
				hSSFFont22.setFontName(HSSFFont.FONT_ARIAL);
				
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);

				cellStyle22.setFont(hSSFFont2);
				cellStyle22.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				
				
				cellStyle22.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFRow row35 = sheet1.createRow(lastRow + 1);
				
				row35.setRowStyle(cellStyle2);

				HSSFCell cell157 = row35.createCell(4);
				cell157.setCellValue(new HSSFRichTextString(String.valueOf("Total")));
				cell157.setCellStyle(cellStyle22);

				HSSFCell cell158 = row35.createCell(5);
				cell158.setCellValue(new HSSFRichTextString(String.valueOf(df.format(Amount))));
				cell158.setCellStyle(cellStyle2);
			} catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return workbook2;
		}

		public Workbook generateGeneralOrderSalesReportExcel(ArrayList list,HttpServletRequest request) {
			try {
				

				String patientId 							= "";
				String patientName 							= "";
				String episodeId 						    = "";
				String materialServiceId 					= "";
				String materialServiceName 					= "";
				String confirmedQty 						= "";
				String mrp 									= "";
				String total 								= "";
				String batchNo 								= "";
				String expDate 								= "";
				String generatedDateTime 					= "";
				String generatedBy 							= "";
				String store 								= "";
				String storeDesc 							= "";
				String fromDate1 							= "";
				String toDate1 								= "";
				
				if (request.getParameter("fromDate") != null) {
					fromDate1 = request.getParameter("fromDate");
				}
				if (request.getParameter("toDate") != null) {
					toDate1 = request.getParameter("toDate");
				}

				if (request.getParameter("store") != null && !request.getParameter("store").equals("")) {

					store = request.getParameter("store");
					storeDesc = util.getSingleColumnFromTblWithTwoConditions("storeDesc", "MasterStoreTbl ", "storeId", store, "","");
				}

				String header 							= "General Order Sales Report ";

				HSSFSheet sheet1 = workbook2.createSheet("generateGeneralOrderSalesReportExcel");
				
				sheet1.setColumnWidth(1, 3000);
				sheet1.setColumnWidth(2, 5000);
				sheet1.setColumnWidth(3, 5000);
				sheet1.setColumnWidth(4, 5000);
				sheet1.setColumnWidth(5, 5000);
				sheet1.setColumnWidth(6, 5000);
				sheet1.setColumnWidth(7, 5000);
				sheet1.setColumnWidth(8, 5000);
				sheet1.setColumnWidth(9, 5000);
				sheet1.setColumnWidth(10, 5000);
				sheet1.setColumnWidth(11, 5000);
				sheet1.setColumnWidth(12, 5000);
				sheet1.setColumnWidth(13, 5000);

				HSSFRow row1 = sheet1.createRow(1);
				HSSFCell cell1 = row1.createCell(4);
				cell1.setCellValue(new HSSFRichTextString(header));
				HSSFCellStyle cellStyle = workbook2.createCellStyle();
				HSSFFont hSSFFont = workbook2.createFont();
				hSSFFont.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont.setColor(HSSFColor.BLACK.index);
				cellStyle.setFont(hSSFFont);
				cell1.setCellStyle(cellStyle);
				// Style for row12
				HSSFCellStyle cellStyle2 = workbook2.createCellStyle();
				cellStyle2.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setBottomBorderColor(IndexedColors.BLACK.getIndex());//
				HSSFFont hSSFFont2 = workbook2.createFont();
				hSSFFont2.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont2.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle2.setFont(hSSFFont2);
				cellStyle2.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFCellStyle style = workbook2.createCellStyle();
				Font font = workbook2.createFont();
				font.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style.setFont(font);

				HSSFRow row2 = sheet1.createRow(2);
				row2.setHeightInPoints(40);

				row2.setRowStyle(cellStyle2);
				HSSFCell cell10 = row2.createCell(3);
				cell10.setCellValue(new HSSFRichTextString("From Date"));
				cell10.setCellStyle(cellStyle2);

				HSSFCell cell11 = row2.createCell(4);
				cell11.setCellValue(new HSSFRichTextString(fromDate1.toString()));
				cell11.setCellStyle(cellStyle2);

				HSSFCell cell12 = row2.createCell(5);
				cell12.setCellValue(new HSSFRichTextString("To Date"));
				cell12.setCellStyle(cellStyle2);

				HSSFCell cell13 = row2.createCell(6);
				cell13.setCellValue(new HSSFRichTextString(toDate1.toString()));
				cell13.setCellStyle(cellStyle2);

				HSSFCell cell14 = row2.createCell(7);
				cell14.setCellValue(new HSSFRichTextString("Storage Location"));
				cell14.setCellStyle(cellStyle2);

				HSSFCell cell15 = row2.createCell(8);
				cell15.setCellValue(new HSSFRichTextString(storeDesc));
				cell15.setCellStyle(cellStyle2);

				HSSFRow row3 = sheet1.createRow(3);
				row3.setHeightInPoints(30);
				row3.setRowStyle(cellStyle2);

				HSSFCell cell20 = row3.createCell(0);
				cell20.setCellValue(new HSSFRichTextString("Sno"));
				cell20.setCellStyle(cellStyle2);

				HSSFCell cell21 = row3.createCell(1);
				cell21.setCellValue(new HSSFRichTextString("PatientId"));
				cell21.setCellStyle(cellStyle2);

				HSSFCell cell22 = row3.createCell(2);
				cell22.setCellValue(new HSSFRichTextString("Patient Name"));
				cell22.setCellStyle(cellStyle2);

				HSSFCell cell23 = row3.createCell(3);
				cell23.setCellValue(new HSSFRichTextString("EpisodeId"));
				cell23.setCellStyle(cellStyle2);

				HSSFCell cell24 = row3.createCell(4);
				cell24.setCellValue(new HSSFRichTextString("Material Service Id"));
				cell24.setCellStyle(cellStyle2);

				HSSFCell cell25 = row3.createCell(5);
				cell25.setCellValue(new HSSFRichTextString(" Material Service Name"));
				cell25.setCellStyle(cellStyle2);

				HSSFCell cell26 = row3.createCell(6);
				cell26.setCellValue(new HSSFRichTextString("ConfirmedQTY"));
				cell26.setCellStyle(cellStyle2);

				HSSFCell cell27 = row3.createCell(7);
				cell27.setCellValue(new HSSFRichTextString("MRP"));
				cell27.setCellStyle(cellStyle2);

				HSSFCell cell28 = row3.createCell(8);
				cell28.setCellValue(new HSSFRichTextString("Total"));
				cell28.setCellStyle(cellStyle2);

				HSSFCell cell29 = row3.createCell(9);
				cell29.setCellValue(new HSSFRichTextString("BatchNo"));
				cell29.setCellStyle(cellStyle2);

				HSSFCell cell30 = row3.createCell(10);
				cell30.setCellValue(new HSSFRichTextString("Exp Date"));
				cell30.setCellStyle(cellStyle2);

				HSSFCell cell31 = row3.createCell(11);
				cell31.setCellValue(new HSSFRichTextString("Genrated Date:Time"));
				cell31.setCellStyle(cellStyle2);

				HSSFCell cell32 = row3.createCell(12);
				cell32.setCellValue(new HSSFRichTextString("Generated By"));
				cell32.setCellStyle(cellStyle2);

				HSSFCellStyle styleBed = workbook2.createCellStyle();
				HSSFFont styleBedFont = workbook2.createFont();
				styleBedFont.setFontName(HSSFFont.FONT_ARIAL);
				styleBedFont.setFontHeightInPoints((short) 12);
				styleBedFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				styleBedFont.setColor(HSSFColor.BLACK.index);
				styleBed.setFont(styleBedFont);

				int lastRow = sheet1.getLastRowNum() + 1;
				Integer sNo = 0;

				Iterator itr = list.iterator();

				if (list != null && list.size() > 0) {

					
					while (itr.hasNext()) {
						sNo = sNo + 1;

						Object obj[] = (Object[]) itr.next();
						
						if (obj.length > 0 && obj[0] != null) {
							patientId = obj[0].toString();
						}
						if (obj.length > 1 && obj[1] != null) {
							patientName = (String) obj[1];
						}
						if (obj.length > 2 && obj[2] != null) {
							patientName = patientName + " " + (String) obj[2];
						}
						if (obj.length > 3 && obj[3] != null) {
							episodeId = obj[3].toString();
						}
						if (obj.length > 4 && obj[4] != null) {
							materialServiceId = obj[4].toString();
						}
						if (obj.length > 5 && obj[5] != null) {
							materialServiceName = obj[5].toString();
						}
						if (obj.length > 6 && obj[6] != null) {
							confirmedQty = obj[6].toString();
						}
						if (obj.length > 7 && obj[7] != null) {
							mrp = obj[7].toString();
						}
						if (obj.length > 8 && obj[8] != null) {
							total = obj[8].toString();
						}
						if (obj.length > 9 && obj[9] != null) {
							batchNo = obj[9].toString();
						}
						if (obj.length > 10 && obj[10] != null) {
							expDate = obj[10].toString();
						}
						if (obj.length > 11 && obj[11] != null) {
							generatedDateTime =  obj[11].toString();
						}
						if (obj.length > 12 && obj[12] != null) {
							generatedBy = obj[12].toString();
						}

						HSSFRow row13 = sheet1.createRow(lastRow++);
						row13.setHeightInPoints(30);
						
						HSSFCell cell155 = row13.createCell(0);
						cell155.setCellValue(new HSSFRichTextString(sNo.toString()));
						
						HSSFCell cell156 = row13.createCell(1);
						cell156.setCellValue(new HSSFRichTextString(patientId.toString()));
						

						HSSFCell cell157 = row13.createCell(2);
						cell157.setCellValue(new HSSFRichTextString(patientName.toString()));

						HSSFCell cell158 = row13.createCell(3);
						cell158.setCellValue(new HSSFRichTextString(episodeId.toString()));

						HSSFCell cell159 = row13.createCell(4);
						cell159.setCellValue(new HSSFRichTextString(materialServiceId.toString()));

						HSSFCell cell160 = row13.createCell(5);
						cell160.setCellValue(new HSSFRichTextString(materialServiceName.toString()));

						HSSFCell cell161 = row13.createCell(6);
						cell161.setCellValue(new HSSFRichTextString(confirmedQty.toString()));

						HSSFCell cell162 = row13.createCell(7);
						cell162.setCellValue(new HSSFRichTextString(mrp.toString()));

						HSSFCell cell163 = row13.createCell(8);
						cell163.setCellValue(new HSSFRichTextString(total.toString()));

						HSSFCell cell164 = row13.createCell(9);
						cell164.setCellValue(new HSSFRichTextString(batchNo.toString()));

						HSSFCell cell165 = row13.createCell(10);
						cell165.setCellValue(new HSSFRichTextString(expDate.toString()));

						HSSFCell cell166 = row13.createCell(11);
						cell166.setCellValue(new HSSFRichTextString(generatedDateTime.toString()));

						HSSFCell cell167 = row13.createCell(12);
						cell167.setCellValue(new HSSFRichTextString(generatedBy.toString()));
					}
				   } else {
					HSSFRow row4 = sheet1.createRow(4);
					row3.setHeightInPoints(30);
					row3.setRowStyle(cellStyle2);

					HSSFCell cell33 = row4.createCell(5);
					cell33.setCellValue(new HSSFRichTextString("No       Data       Available"));
					cell33.setCellStyle(cellStyle2);
				}
				HSSFCellStyle style22 = workbook2.createCellStyle();
				Font fon22t = workbook2.createFont();
				fon22t.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style22.setFont(font);
				style22.setWrapText(false);

				HSSFCellStyle cellStyle22 = workbook2.createCellStyle();
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBottomBorderColor(IndexedColors.BLACK.getIndex());

				HSSFFont hSSFFont22 = workbook2.createFont();
				hSSFFont22.setFontName(HSSFFont.FONT_ARIAL);
				
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);

				cellStyle22.setFont(hSSFFont2);
				cellStyle22.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				
				
				cellStyle22.setTopBorderColor(IndexedColors.BLACK.getIndex());

			} catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return workbook2;
		}

		public HSSFWorkbook generateFastMovableItemReportExcel(ArrayList list,HttpServletRequest request) {
			try {
				

				String materialId 							= "";
				String materialDesc 						= "";
				String totalQty 							= "";
				String store 								= "";
				String storeDesc 							= "";
				String storeIdForFastM 					    = "";
				Integer qty 							    = 0;
				String fromDate1 							= "";
				String toDate1 								= "";
				
				if (request.getParameter("fromDate") != null) {
					fromDate1 = request.getParameter("fromDate");
				}
				if (request.getParameter("toDate") != null) {
					toDate1 = request.getParameter("toDate");
				}
				
				if (request.getParameter("storeIdForFastMovable") != null && !request.getParameter("storeIdForFastMovable").equals("")) {
					storeIdForFastM = request.getParameter("storeIdForFastMovable");
				
					storeDesc = util.getSingleColumnFromTblWithTwoConditions("storeDesc", "MasterStoreTbl ", "storeId", storeIdForFastM, "","");
				}

				if (request.getParameter("quantity") != null && !request.getParameter("quantity").equals("")) {
					qty = Integer.parseInt(request.getParameter("quantity"));
					
				}
				String header 							= "Fast Movable Item Report";

				HSSFSheet sheet1 = workbook2.createSheet("generateFastMovableItemReportExcel");
				
				sheet1.setColumnWidth(1, 3000);
				sheet1.setColumnWidth(2, 5000);
				sheet1.setColumnWidth(3, 5000);
				sheet1.setColumnWidth(4, 5000);
				sheet1.setColumnWidth(5, 5000);

				HSSFRow row1 = sheet1.createRow(1);
				HSSFCell cell1 = row1.createCell(4);
				cell1.setCellValue(new HSSFRichTextString(header));
				HSSFCellStyle cellStyle = workbook2.createCellStyle();
				HSSFFont hSSFFont = workbook2.createFont();
				hSSFFont.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont.setColor(HSSFColor.BLACK.index);
				cellStyle.setFont(hSSFFont);
				cell1.setCellStyle(cellStyle);
				// Style for row12
				HSSFCellStyle cellStyle2 = workbook2.createCellStyle();
				cellStyle2.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setBottomBorderColor(IndexedColors.BLACK.getIndex());//
				HSSFFont hSSFFont2 = workbook2.createFont();
				hSSFFont2.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont2.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle2.setFont(hSSFFont2);
				cellStyle2.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFCellStyle style = workbook2.createCellStyle();
				Font font = workbook2.createFont();
				font.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style.setFont(font);

				HSSFRow row2 = sheet1.createRow(2);
				row2.setHeightInPoints(40);

				row2.setRowStyle(cellStyle2);
				HSSFCell cell10 = row2.createCell(3);
				cell10.setCellValue(new HSSFRichTextString("From Date"));
				cell10.setCellStyle(cellStyle2);

				HSSFCell cell11 = row2.createCell(4);
				cell11.setCellValue(new HSSFRichTextString(fromDate1.toString()));
				cell11.setCellStyle(cellStyle2);

				HSSFCell cell12 = row2.createCell(5);
				cell12.setCellValue(new HSSFRichTextString("To Date"));
				cell12.setCellStyle(cellStyle2);

				HSSFCell cell13 = row2.createCell(6);
				cell13.setCellValue(new HSSFRichTextString(toDate1.toString()));
				cell13.setCellStyle(cellStyle2);

				HSSFCell cell14 = row2.createCell(7);
				cell14.setCellValue(new HSSFRichTextString("Store"));
				cell14.setCellStyle(cellStyle2);

				HSSFCell cell15 = row2.createCell(8);
				cell15.setCellValue(new HSSFRichTextString(storeDesc.toString()));
				cell15.setCellStyle(cellStyle2);

				HSSFCell cell16 = row2.createCell(9);
				cell16.setCellValue(new HSSFRichTextString("Quantity"));
				cell16.setCellStyle(cellStyle2);

				HSSFCell cell17 = row2.createCell(10);
				cell17.setCellValue(new HSSFRichTextString(qty.toString()));
				cell17.setCellStyle(cellStyle2);

				HSSFRow row3 = sheet1.createRow(3);
				row3.setHeightInPoints(30);
				row3.setRowStyle(cellStyle2);

				HSSFCell cell20 = row3.createCell(0);
				cell20.setCellValue(new HSSFRichTextString("S.No"));
				cell20.setCellStyle(cellStyle2);

				HSSFCell cell21 = row3.createCell(1);
				cell21.setCellValue(new HSSFRichTextString("Material ID"));
				cell21.setCellStyle(cellStyle2);

				HSSFCell cell22 = row3.createCell(2);
				cell22.setCellValue(new HSSFRichTextString("Material Desc"));
				cell22.setCellStyle(cellStyle2);

				HSSFCell cell23 = row3.createCell(3);
				cell23.setCellValue(new HSSFRichTextString("Total Qty"));
				cell23.setCellStyle(cellStyle2);

				HSSFCell cell24 = row3.createCell(4);
				cell24.setCellValue(new HSSFRichTextString("Store "));
				cell24.setCellStyle(cellStyle2);

				HSSFCellStyle styleBed = workbook2.createCellStyle();
				HSSFFont styleBedFont = workbook2.createFont();
				styleBedFont.setFontName(HSSFFont.FONT_ARIAL);
				styleBedFont.setFontHeightInPoints((short) 12);
				styleBedFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				styleBedFont.setColor(HSSFColor.BLACK.index);
				styleBed.setFont(styleBedFont);

				int lastRow = sheet1.getLastRowNum() + 1;
				Integer sNo = 0;

				Iterator itr = list.iterator();

				if (list != null && list.size() > 0) {

					while (itr.hasNext()) {
						sNo = sNo + 1;
						Object obj[] = (Object[]) itr.next();

						if (obj != null) {
							if (obj.length > 0 && obj[0] != null) {
								materialId = obj[0].toString();
							}
							if (obj.length > 1 && obj[1] != null) {
								materialDesc = obj[1].toString();
							}
							if (obj.length > 2 && obj[2] != null) {
								totalQty = obj[2].toString();
							}

							if (obj.length > 3 && obj[3] != null) {
								store = obj[3].toString();
							}
						    }

						HSSFRow row13 = sheet1.createRow(lastRow++);
						row13.setHeightInPoints(30);
						

						HSSFCell cell154 = row13.createCell(0);
						cell154.setCellValue(new HSSFRichTextString(sNo.toString()));
						

						HSSFCell cell155 = row13.createCell(1);
						cell155.setCellValue(new HSSFRichTextString(materialId.toString()));
						

						HSSFCell cell156 = row13.createCell(2);
						cell156.setCellValue(new HSSFRichTextString(materialDesc.toString()));

						HSSFCell cell157 = row13.createCell(3);
						cell157.setCellValue(new HSSFRichTextString(totalQty.toString()));

						HSSFCell cell158 = row13.createCell(4);
						cell158.setCellValue(new HSSFRichTextString(store.toString()));
					}
				    } else {
					HSSFRow row4 = sheet1.createRow(4);
					row3.setHeightInPoints(30);
					row3.setRowStyle(cellStyle2);

					HSSFCell cell25 = row4.createCell(6);
					cell25.setCellValue(new HSSFRichTextString("No       Data       Available"));
					cell25.setCellStyle(cellStyle2);
				}
				HSSFCellStyle style22 = workbook2.createCellStyle();
				Font fon22t = workbook2.createFont();
				fon22t.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style22.setFont(font);
				style22.setWrapText(false);

				HSSFCellStyle cellStyle22 = workbook2.createCellStyle();
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBottomBorderColor(IndexedColors.BLACK.getIndex());

				HSSFFont hSSFFont22 = workbook2.createFont();
				hSSFFont22.setFontName(HSSFFont.FONT_ARIAL);
				
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);

				cellStyle22.setFont(hSSFFont2);
				cellStyle22.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				
				
				cellStyle22.setTopBorderColor(IndexedColors.BLACK.getIndex());
			} catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return workbook2;
		}

		public Workbook generateCurrentInPatientCheckListExcel(ArrayList list,HttpServletRequest request) {
			try {
				

				String patientId 							= "";
				String patientName 							= "";
				String encounterId 							= "";
				String patientCategory 						= "";
				String gender 								= "";
				String nationality 							= "";
				String admissionDateTime 					= "";
				String nursingStation 						= "";
				String specialityAttendingPractioner 		= "";
				String specialityAdmittingPractioner 		= "";
				String floor 								= "";
				String roomType 							= "";
				String bedNo 								= "";

				String fromDate1 							= "";
				String toDate1 								= "";
				
				if (request.getParameter("fromDate") != null) {
					fromDate1 = request.getParameter("fromDate");
				}
				if (request.getParameter("toDate") != null) {
					toDate1 = request.getParameter("toDate");
				}

				String header = "Current In Patient Check List Report";

				HSSFSheet sheet1 = workbook2.createSheet("generateCurrentInPatientCheckListExcel");
				
				sheet1.setColumnWidth(1, 3000);
				sheet1.setColumnWidth(2, 5000);
				sheet1.setColumnWidth(3, 5000);
				sheet1.setColumnWidth(4, 5000);
				sheet1.setColumnWidth(5, 5000);
				sheet1.setColumnWidth(6, 5000);
				sheet1.setColumnWidth(7, 5000);
				sheet1.setColumnWidth(8, 5000);
				sheet1.setColumnWidth(9, 5000);
				sheet1.setColumnWidth(10, 5000);
				sheet1.setColumnWidth(11, 5000);
				sheet1.setColumnWidth(12, 5000);
				sheet1.setColumnWidth(13, 5000);
				sheet1.setColumnWidth(14, 5000);

				HSSFRow row1 = sheet1.createRow(1);
				HSSFCell cell1 = row1.createCell(4);
				cell1.setCellValue(new HSSFRichTextString(header));
				HSSFCellStyle cellStyle = workbook2.createCellStyle();
				HSSFFont hSSFFont = workbook2.createFont();
				hSSFFont.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont.setColor(HSSFColor.BLACK.index);
				cellStyle.setFont(hSSFFont);
				cell1.setCellStyle(cellStyle);
				// Style for row12
				HSSFCellStyle cellStyle2 = workbook2.createCellStyle();
				cellStyle2.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setBottomBorderColor(IndexedColors.BLACK.getIndex());//
				HSSFFont hSSFFont2 = workbook2.createFont();
				hSSFFont2.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont2.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle2.setFont(hSSFFont2);
				cellStyle2.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFCellStyle style = workbook2.createCellStyle();
				Font font = workbook2.createFont();
				font.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style.setFont(font);

				HSSFRow row2 = sheet1.createRow(2);
				row2.setHeightInPoints(40);

				row2.setRowStyle(cellStyle2);
				HSSFCell cell10 = row2.createCell(3);
				cell10.setCellValue(new HSSFRichTextString("From Date"));
				cell10.setCellStyle(cellStyle2);

				HSSFCell cell11 = row2.createCell(4);
				cell11.setCellValue(new HSSFRichTextString(fromDate1.toString()));
				cell11.setCellStyle(cellStyle2);

				HSSFCell cell12 = row2.createCell(5);
				cell12.setCellValue(new HSSFRichTextString("To Date"));
				cell12.setCellStyle(cellStyle2);

				HSSFCell cell13 = row2.createCell(6);
				cell13.setCellValue(new HSSFRichTextString(toDate1.toString()));
				cell13.setCellStyle(cellStyle2);

				HSSFRow row3 = sheet1.createRow(3);
				row3.setHeightInPoints(30);
				row3.setRowStyle(cellStyle2);

				HSSFCell cell20 = row3.createCell(0);
				cell20.setCellValue(new HSSFRichTextString("S.No"));
				cell20.setCellStyle(cellStyle2);

				HSSFCell cell21 = row3.createCell(1);
				cell21.setCellValue(new HSSFRichTextString("Patient ID"));
				cell21.setCellStyle(cellStyle2);

				HSSFCell cell22 = row3.createCell(2);
				cell22.setCellValue(new HSSFRichTextString("Patient Name"));
				cell22.setCellStyle(cellStyle2);

				HSSFCell cell23 = row3.createCell(3);
				cell23.setCellValue(new HSSFRichTextString("Encounter ID"));
				cell23.setCellStyle(cellStyle2);

				HSSFCell cell24 = row3.createCell(4);
				cell24.setCellValue(new HSSFRichTextString("Patient Category "));
				cell24.setCellStyle(cellStyle2);

				HSSFCell cell25 = row3.createCell(5);
				cell25.setCellValue(new HSSFRichTextString("Gender"));
				cell25.setCellStyle(cellStyle2);

				HSSFCell cell26 = row3.createCell(6);
				cell26.setCellValue(new HSSFRichTextString("Nationality"));
				cell26.setCellStyle(cellStyle2);

				HSSFCell cell27 = row3.createCell(7);
				cell27.setCellValue(new HSSFRichTextString("Admission Date & Time"));
				cell27.setCellStyle(cellStyle2);

				HSSFCell cell28 = row3.createCell(8);
				cell28.setCellValue(new HSSFRichTextString("Nursing Station(Code)"));
				cell28.setCellStyle(cellStyle2);

				HSSFCell cell29 = row3.createCell(9);
				cell29.setCellValue(new HSSFRichTextString("Speciality/Attending Practioner"));
				cell29.setCellStyle(cellStyle2);

				HSSFCell cell30 = row3.createCell(10);
				cell30.setCellValue(new HSSFRichTextString("Speciality/Admitting Practioner"));
				cell30.setCellStyle(cellStyle2);

				HSSFCell cell31 = row3.createCell(11);
				cell31.setCellValue(new HSSFRichTextString("Floor"));
				cell31.setCellStyle(cellStyle2);

				HSSFCell cell32 = row3.createCell(12);
				cell32.setCellValue(new HSSFRichTextString("Room Type"));
				cell32.setCellStyle(cellStyle2);

				HSSFCell cell33 = row3.createCell(13);
				cell33.setCellValue(new HSSFRichTextString("Bed No"));
				cell33.setCellStyle(cellStyle2);

				HSSFCellStyle styleBed = workbook2.createCellStyle();
				HSSFFont styleBedFont = workbook2.createFont();
				styleBedFont.setFontName(HSSFFont.FONT_ARIAL);
				styleBedFont.setFontHeightInPoints((short) 12);
				styleBedFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				styleBedFont.setColor(HSSFColor.BLACK.index);
				styleBed.setFont(styleBedFont);

				int lastRow = sheet1.getLastRowNum() + 1;
				Integer sNo = 0;

				Iterator itr = list.iterator();

				if (list != null && list.size() > 0) {
					while (itr.hasNext()) {
						sNo = sNo + 1;
						Object obj[] = (Object[]) itr.next();
						if (obj != null) {
							if (obj.length > 0 && obj[0] != null) {
								patientId = obj[0].toString();
							}
							if (obj.length > 1 && obj[1] != null) {
								patientName = obj[1].toString();
							}
							if (obj.length > 2 && obj[2] != null) {
								encounterId = obj[2].toString();
							}
							if (obj.length > 3 && obj[3] != null) {
								patientCategory = obj[3].toString();
							}
							if (obj.length > 4 && obj[4] != null) {
								gender = obj[4].toString();
							if (!gender.equals("")) {
							if (gender.equalsIgnoreCase("Male")) {
							} else {
							}
							}
							}
							if (obj.length > 5 && obj[5] != null) {
								nationality = obj[5].toString();
							}
							if (obj.length > 6 && obj[6] != null) {
								admissionDateTime =  obj[6].toString();
							}
							if (obj.length > 7 && obj[7] != null) {
								nursingStation = obj[7].toString();
							}
							if (obj.length > 8 && obj[8] != null && obj.length > 9 && obj[9] != null) {
								specialityAttendingPractioner = obj[8].toString() + "/" + obj[9].toString();
							}
							if (obj.length > 10 && obj[10] != null && obj.length > 11 && obj[11] != null) {
								specialityAdmittingPractioner = obj[10].toString() + "/" + obj[11].toString();
							}
							if (obj.length > 12 && obj[12] != null) {
								floor = obj[12].toString();
							}
							if (obj.length > 13 && obj[13] != null) {
								roomType = obj[13].toString();
							}
							if (obj.length > 14 && obj[14] != null) {
								bedNo = obj[14].toString();
							}
						    }
						HSSFRow row13 = sheet1.createRow(lastRow++);
						row13.setHeightInPoints(30);
						

						HSSFCell cell154 = row13.createCell(0);
						cell154.setCellValue(new HSSFRichTextString(sNo.toString()));
						

						HSSFCell cell155 = row13.createCell(1);
						cell155.setCellValue(new HSSFRichTextString(patientId.toString()));
						

						HSSFCell cell156 = row13.createCell(2);
						cell156.setCellValue(new HSSFRichTextString(patientName.toString()));

						HSSFCell cell157 = row13.createCell(3);
						cell157.setCellValue(new HSSFRichTextString(encounterId.toString()));

						HSSFCell cell158 = row13.createCell(4);
						cell158.setCellValue(new HSSFRichTextString(patientCategory.toString()));

						HSSFCell cell159 = row13.createCell(5);
						cell159.setCellValue(new HSSFRichTextString(gender.toString()));

						HSSFCell cell160 = row13.createCell(6);
						cell160.setCellValue(new HSSFRichTextString(nationality.toString()));

						HSSFCell cell161 = row13.createCell(7);
						cell161.setCellValue(new HSSFRichTextString(admissionDateTime.toString()));

						HSSFCell cell162 = row13.createCell(8);
						cell162.setCellValue(new HSSFRichTextString(nursingStation.toString()));

						HSSFCell cell163 = row13.createCell(9);
						cell163.setCellValue(new HSSFRichTextString(specialityAttendingPractioner.toString()));

						HSSFCell cell164 = row13.createCell(10);
						cell164.setCellValue(new HSSFRichTextString(specialityAdmittingPractioner.toString()));

						HSSFCell cell165 = row13.createCell(11);
						cell165.setCellValue(new HSSFRichTextString(floor.toString()));

						HSSFCell cell166 = row13.createCell(12);
						cell166.setCellValue(new HSSFRichTextString(roomType.toString()));

						HSSFCell cell167 = row13.createCell(13);
						cell167.setCellValue(new HSSFRichTextString(bedNo.toString()));
					 }
				     } else {
					HSSFRow row4 = sheet1.createRow(4);
					row3.setHeightInPoints(30);
					row3.setRowStyle(cellStyle2);

					HSSFCell cell35 = row4.createCell(6);
					cell35.setCellValue(new HSSFRichTextString("No       Data       Available"));
					cell35.setCellStyle(cellStyle2);
				}
				HSSFCellStyle style22 = workbook2.createCellStyle();
				Font fon22t = workbook2.createFont();
				fon22t.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style22.setFont(font);
				style22.setWrapText(false);

				HSSFCellStyle cellStyle22 = workbook2.createCellStyle();
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBottomBorderColor(IndexedColors.BLACK.getIndex());

				HSSFFont hSSFFont22 = workbook2.createFont();
				hSSFFont22.setFontName(HSSFFont.FONT_ARIAL);
				
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);

				cellStyle22.setFont(hSSFFont2);
				cellStyle22.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				
				
				cellStyle22.setTopBorderColor(IndexedColors.BLACK.getIndex());
			} catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return workbook2;
		}

		
		public Workbook generateExternalReferralsReportExcel(ArrayList list,HttpServletRequest request) {
			try {
				

				String patientId 							= "";
				String patientName 							= "";
				String encounterOPIP 						= "";
				String date 								= "";
				String referredByExternalSource 			= "";
				String referredTo 							= "";
				String speciality 							= "";

				String fromDate1 							= "";
				String toDate1	 							= "";
			
				if (request.getParameter("fromDate") != null) {
					fromDate1 = request.getParameter("fromDate");
				}
				if (request.getParameter("toDate") != null) {
					toDate1 = request.getParameter("toDate");
				}
				
				String header 							= "External Referrals Report";

				SimpleDateFormat sdf = new SimpleDateFormat("dd:MMM:yyyy");

				HSSFSheet sheet1 = workbook2.createSheet("generateExternalReferralsReportExcel");
				
				sheet1.setColumnWidth(1, 3000);
				sheet1.setColumnWidth(2, 5000);
				sheet1.setColumnWidth(3, 5000);
				sheet1.setColumnWidth(4, 5000);
				sheet1.setColumnWidth(5, 5000);
				sheet1.setColumnWidth(6, 5000);
				sheet1.setColumnWidth(7, 5000);

				HSSFRow row1 = sheet1.createRow(1);
				HSSFCell cell1 = row1.createCell(4);
				cell1.setCellValue(new HSSFRichTextString(header));
				HSSFCellStyle cellStyle = workbook2.createCellStyle();
				HSSFFont hSSFFont = workbook2.createFont();
				hSSFFont.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont.setColor(HSSFColor.BLACK.index);
				cellStyle.setFont(hSSFFont);
				cell1.setCellStyle(cellStyle);
				// Style for row12
				HSSFCellStyle cellStyle2 = workbook2.createCellStyle();
				cellStyle2.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setBottomBorderColor(IndexedColors.BLACK.getIndex());//
				HSSFFont hSSFFont2 = workbook2.createFont();
				hSSFFont2.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont2.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle2.setFont(hSSFFont2);
				cellStyle2.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFCellStyle style = workbook2.createCellStyle();
				Font font = workbook2.createFont();
				font.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style.setFont(font);

				HSSFRow row2 = sheet1.createRow(2);
				row2.setHeightInPoints(40);

				row2.setRowStyle(cellStyle2);
				HSSFCell cell10 = row2.createCell(3);
				cell10.setCellValue(new HSSFRichTextString("From Date"));
				cell10.setCellStyle(cellStyle2);

				HSSFCell cell11 = row2.createCell(4);
				cell11.setCellValue(new HSSFRichTextString(fromDate1.toString()));
				cell11.setCellStyle(cellStyle2);

				HSSFCell cell12 = row2.createCell(5);
				cell12.setCellValue(new HSSFRichTextString("To Date"));
				cell12.setCellStyle(cellStyle2);

				HSSFCell cell13 = row2.createCell(6);
				cell13.setCellValue(new HSSFRichTextString(toDate1.toString()));
				cell13.setCellStyle(cellStyle2);

				HSSFRow row3 = sheet1.createRow(3);
				row3.setHeightInPoints(30);
				row3.setRowStyle(cellStyle2);

				HSSFCell cell20 = row3.createCell(0);
				cell20.setCellValue(new HSSFRichTextString("S.No"));
				cell20.setCellStyle(cellStyle2);

				HSSFCell cell21 = row3.createCell(1);
				cell21.setCellValue(new HSSFRichTextString("Patient ID"));
				cell21.setCellStyle(cellStyle2);

				HSSFCell cell22 = row3.createCell(2);
				cell22.setCellValue(new HSSFRichTextString("Patient Name"));
				cell22.setCellStyle(cellStyle2);

				HSSFCell cell23 = row3.createCell(3);
				cell23.setCellValue(new HSSFRichTextString("Encounter-OP/IP"));
				cell23.setCellStyle(cellStyle2);

				HSSFCell cell24 = row3.createCell(4);
				cell24.setCellValue(new HSSFRichTextString("Date"));
				cell24.setCellStyle(cellStyle2);

				HSSFCell cell25 = row3.createCell(5);
				cell25.setCellValue(new HSSFRichTextString("Referred By-ExternalSource"));
				cell25.setCellStyle(cellStyle2);

				HSSFCell cell26 = row3.createCell(6);
				cell26.setCellValue(new HSSFRichTextString("Referred To"));
				cell26.setCellStyle(cellStyle2);

				HSSFCell cell27 = row3.createCell(7);
				cell27.setCellValue(new HSSFRichTextString("Speciality"));
				cell27.setCellStyle(cellStyle2);

				HSSFCellStyle styleBed = workbook2.createCellStyle();
				HSSFFont styleBedFont = workbook2.createFont();
				styleBedFont.setFontName(HSSFFont.FONT_ARIAL);
				styleBedFont.setFontHeightInPoints((short) 12);
				styleBedFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				styleBedFont.setColor(HSSFColor.BLACK.index);
				styleBed.setFont(styleBedFont);

				int lastRow = sheet1.getLastRowNum() + 1;
				Integer sNo = 0;

				Iterator itr = list.iterator();

				if (list != null && list.size() > 0) {

					
					while (itr.hasNext()) {
						sNo = sNo + 1;
						Object obj[] = (Object[]) itr.next();

						if (obj != null) {
							if (obj.length > 0 && obj[0] != null) {
								patientId = obj[0].toString();
							}
							if (obj.length > 1 && obj[1] != null) {
								patientName = obj[1].toString();
							}
							if (obj.length > 2 && obj[2] != null) {
								encounterOPIP = obj[2].toString();
							}
							if (obj.length > 3 && obj[3] != null) {
								date = sdf.format((Date) obj[3]);
							} else {
							}
							if (obj.length > 4 && obj[4] != null) {
								referredByExternalSource = obj[4].toString();
							}
							if (obj.length > 5 && obj[5] != null) {
								referredTo = obj[5].toString();
							}
							if (obj.length > 6 && obj[6] != null) {
								speciality = obj[6].toString();
							}
						    }

						HSSFRow row13 = sheet1.createRow(lastRow++);
						row13.setHeightInPoints(30);
						

						HSSFCell cell154 = row13.createCell(0);
						cell154.setCellValue(new HSSFRichTextString(sNo.toString()));
						

						HSSFCell cell155 = row13.createCell(1);
						cell155.setCellValue(new HSSFRichTextString(patientId.toString()));
						

						HSSFCell cell156 = row13.createCell(2);
						cell156.setCellValue(new HSSFRichTextString(patientName.toString()));

						HSSFCell cell157 = row13.createCell(3);
						cell157.setCellValue(new HSSFRichTextString(encounterOPIP.toString()));

						HSSFCell cell158 = row13.createCell(4);
						cell158.setCellValue(new HSSFRichTextString(date.toString()));

						HSSFCell cell159 = row13.createCell(5);
						cell159.setCellValue(new HSSFRichTextString(referredByExternalSource.toString()));

						HSSFCell cell160 = row13.createCell(6);
						cell160.setCellValue(new HSSFRichTextString(referredTo.toString()));

						HSSFCell cell161 = row13.createCell(7);
						cell161.setCellValue(new HSSFRichTextString(speciality.toString()));
					}
				    } else {
					HSSFRow row4 = sheet1.createRow(4);
					row3.setHeightInPoints(30);
					row3.setRowStyle(cellStyle2);

					HSSFCell cell28 = row4.createCell(6);
					cell28.setCellValue(new HSSFRichTextString("No       Data       Available"));
					cell28.setCellStyle(cellStyle2);
				}

				HSSFCellStyle style22 = workbook2.createCellStyle();
				Font fon22t = workbook2.createFont();
				fon22t.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style22.setFont(font);
				style22.setWrapText(false);

				HSSFCellStyle cellStyle22 = workbook2.createCellStyle();
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBottomBorderColor(IndexedColors.BLACK.getIndex());

				HSSFFont hSSFFont22 = workbook2.createFont();
				hSSFFont22.setFontName(HSSFFont.FONT_ARIAL);
				
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle22.setFont(hSSFFont2);
				cellStyle22.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				
				
				cellStyle22.setTopBorderColor(IndexedColors.BLACK.getIndex());

			} catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return workbook2;
		}

		public Workbook generatePatientAuditLogReportExcel(ArrayList list,HttpServletRequest request) {
			try {
				

				String patientId 							= "";
				String fieldName 							= "";
				String oldValue 							= "";
				String newValue 							= "";
				String generatedDate 						= "";
				String updatedBy 							= "";

				if (request.getParameter("patientId") != null&& !request.getParameter("patientId").equals("")) {
					patientId = request.getParameter("patientId");
				}
				String header 								= "Patient Audit Log Report";

				HSSFSheet sheet1 = workbook2.createSheet("generatePatientAuditLogReportExcel");
				
				sheet1.setColumnWidth(1, 3000);
				sheet1.setColumnWidth(2, 5000);
				sheet1.setColumnWidth(3, 5000);
				sheet1.setColumnWidth(4, 5000);
				sheet1.setColumnWidth(5, 5000);
				sheet1.setColumnWidth(6, 5000);
				sheet1.setColumnWidth(7, 5000);

				HSSFRow row1 = sheet1.createRow(1);
				HSSFCell cell1 = row1.createCell(4);
				cell1.setCellValue(new HSSFRichTextString(header));
				HSSFCellStyle cellStyle = workbook2.createCellStyle();
				HSSFFont hSSFFont = workbook2.createFont();
				hSSFFont.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont.setColor(HSSFColor.BLACK.index);
				cellStyle.setFont(hSSFFont);
				cell1.setCellStyle(cellStyle);
				// Style for row12
				HSSFCellStyle cellStyle2 = workbook2.createCellStyle();
				cellStyle2.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setBottomBorderColor(IndexedColors.BLACK.getIndex());//
				HSSFFont hSSFFont2 = workbook2.createFont();
				hSSFFont2.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont2.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle2.setFont(hSSFFont2);
				cellStyle2.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFCellStyle style = workbook2.createCellStyle();
				Font font = workbook2.createFont();
				font.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style.setFont(font);

				HSSFRow row2 = sheet1.createRow(2);
				row2.setHeightInPoints(40);

				HSSFCell cell18 = row2.createCell(3);
				cell18.setCellValue(new HSSFRichTextString("Patient Id"));
				cell18.setCellStyle(cellStyle2);

				HSSFCell cell19 = row2.createCell(4);
				cell19.setCellValue(new HSSFRichTextString(patientId.toString()));
				cell19.setCellStyle(cellStyle2);

				HSSFRow row3 = sheet1.createRow(3);
				row3.setHeightInPoints(30);
				row3.setRowStyle(cellStyle2);

				HSSFCell cell20 = row3.createCell(0);
				cell20.setCellValue(new HSSFRichTextString("S.No"));
				cell20.setCellStyle(cellStyle2);

				HSSFCell cell21 = row3.createCell(1);
				cell21.setCellValue(new HSSFRichTextString("Patient ID"));
				cell21.setCellStyle(cellStyle2);

				HSSFCell cell22 = row3.createCell(2);
				cell22.setCellValue(new HSSFRichTextString("Field Name"));
				cell22.setCellStyle(cellStyle2);

				HSSFCell cell23 = row3.createCell(3);
				cell23.setCellValue(new HSSFRichTextString("Old Value"));
				cell23.setCellStyle(cellStyle2);

				HSSFCell cell24 = row3.createCell(4);
				cell24.setCellValue(new HSSFRichTextString("New Value"));
				cell24.setCellStyle(cellStyle2);

				HSSFCell cell25 = row3.createCell(5);
				cell25.setCellValue(new HSSFRichTextString("Generated Date"));
				cell25.setCellStyle(cellStyle2);

				HSSFCell cell26 = row3.createCell(6);
				cell26.setCellValue(new HSSFRichTextString("Updated By"));
				cell26.setCellStyle(cellStyle2);

				HSSFCellStyle styleBed = workbook2.createCellStyle();
				HSSFFont styleBedFont = workbook2.createFont();
				styleBedFont.setFontName(HSSFFont.FONT_ARIAL);
				styleBedFont.setFontHeightInPoints((short) 12);
				styleBedFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				styleBedFont.setColor(HSSFColor.BLACK.index);
				styleBed.setFont(styleBedFont);

				int lastRow = sheet1.getLastRowNum() + 1;
				Integer sNo = 0;
				// 
				Iterator itr = list.iterator();
				if (list != null && list.size() > 0) {

					while (itr.hasNext()) {
						sNo = sNo + 1;
					AuditLogTbl 	auditLogObj	=	(AuditLogTbl)itr.next();
					if (auditLogObj.getPrimarykeyValue() != null && !auditLogObj.getPrimarykeyValue().equals("")) {
						patientId = auditLogObj.getPrimarykeyValue();
					} else {
						patientId="";
					}
					if (auditLogObj.getFieldName() != null && !auditLogObj.getFieldName().equals("")) {
						fieldName = auditLogObj.getFieldName();
					} else {
						fieldName="";
					}
					if (auditLogObj.getOldValue() != null && !auditLogObj.getOldValue().equals("")) {
						oldValue = auditLogObj.getOldValue();
					} else {
	                    oldValue="";
					}
					if (auditLogObj.getNewValue() != null && !auditLogObj.getNewValue().equals("")) {
						newValue = auditLogObj.getNewValue();
					} else {
	                    newValue="";
					}
					if(auditLogObj.getTimeStamp1()!=null){
					    generatedDate=auditLogObj.getTimeStamp1();
			        }else{
			        	generatedDate="";
			        }
					if (auditLogObj.getUpdatedBy() != null && !auditLogObj.getUpdatedBy().equals("")) {
						updatedBy = auditLogObj.getUpdatedBy();
					} else {
						updatedBy="";
					}

					HSSFRow row13 = sheet1.createRow(lastRow++);
					row13.setHeightInPoints(30);
					

					HSSFCell cell154 = row13.createCell(0);
					cell154.setCellValue(new HSSFRichTextString(sNo.toString()));
					

					HSSFCell cell155 = row13.createCell(1);
					cell155.setCellValue(new HSSFRichTextString(patientId.toString()));
					

					HSSFCell cell156 = row13.createCell(2);
					cell156.setCellValue(new HSSFRichTextString(fieldName.toString()));

					HSSFCell cell157 = row13.createCell(3);
					cell157.setCellValue(new HSSFRichTextString(oldValue.toString()));

					HSSFCell cell158 = row13.createCell(4);
					cell158.setCellValue(new HSSFRichTextString(newValue.toString()));

					HSSFCell cell159 = row13.createCell(5);
					cell159.setCellValue(new HSSFRichTextString(generatedDate.toString()));

					HSSFCell cell160 = row13.createCell(6);
					cell160.setCellValue(new HSSFRichTextString(updatedBy.toString()));
				}}

				HSSFCellStyle style22 = workbook2.createCellStyle();
				Font fon22t = workbook2.createFont();
				fon22t.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style22.setFont(font);
				style22.setWrapText(false);

				HSSFCellStyle cellStyle22 = workbook2.createCellStyle();
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBottomBorderColor(IndexedColors.BLACK.getIndex());

				HSSFFont hSSFFont22 = workbook2.createFont();
				hSSFFont22.setFontName(HSSFFont.FONT_ARIAL);
				
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle22.setFont(hSSFFont2);
				cellStyle22.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				
				
				cellStyle22.setTopBorderColor(IndexedColors.BLACK.getIndex());

			} catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return workbook2;
		}

		public Workbook generateRegistrationDiscountReportExcel(ArrayList list,HttpServletRequest request) {
			try {
				

				String patientId 							= "";
				String patientName 							= "";
				String gender 								= "";
				String age 									= "";
				String mobile 								= "";
				String paidAmount 							= "";
				String discountAmount 						= "";
				String discountRemarks 						= "";
				String generatedBy 							= "";
				String generatedDate 						= "";
	            double PaidAmount							= 0.00;
				double DiscountAmount 						= 0.00;
				String fromDate1 							= "";
				String toDate1 								= "";
				
				if (request.getParameter("fromDate") != null) {
					fromDate1 = request.getParameter("fromDate");
				}
				if (request.getParameter("toDate") != null) {
					toDate1 = request.getParameter("toDate");
				}
				
				String header 								= "Registration Discount Report";

				HSSFSheet sheet1 = workbook2.createSheet("generateRegistrationDiscountReportExcel");
				
				sheet1.setColumnWidth(1, 3000);
				sheet1.setColumnWidth(2, 5000);
				sheet1.setColumnWidth(3, 5000);
				sheet1.setColumnWidth(4, 5000);
				sheet1.setColumnWidth(5, 5000);
				sheet1.setColumnWidth(6, 5000);
				sheet1.setColumnWidth(7, 5000);
				sheet1.setColumnWidth(8, 5000);
				sheet1.setColumnWidth(9, 5000);
				sheet1.setColumnWidth(10, 5000);
				sheet1.setColumnWidth(11, 5000);

				HSSFRow row1 = sheet1.createRow(1);
				HSSFCell cell1 = row1.createCell(4);
				cell1.setCellValue(new HSSFRichTextString(header));
				HSSFCellStyle cellStyle = workbook2.createCellStyle();
				HSSFFont hSSFFont = workbook2.createFont();
				hSSFFont.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont.setColor(HSSFColor.BLACK.index);
				cellStyle.setFont(hSSFFont);
				cell1.setCellStyle(cellStyle);
				// Style for row12
				HSSFCellStyle cellStyle2 = workbook2.createCellStyle();
				cellStyle2.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setBottomBorderColor(IndexedColors.BLACK.getIndex());//
				HSSFFont hSSFFont2 = workbook2.createFont();
				hSSFFont2.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont2.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle2.setFont(hSSFFont2);
				cellStyle2.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFCellStyle style = workbook2.createCellStyle();
				Font font = workbook2.createFont();
				font.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style.setFont(font);

				HSSFRow row2 = sheet1.createRow(2);
				row2.setHeightInPoints(40);

				row2.setRowStyle(cellStyle2);
				HSSFCell cell10 = row2.createCell(3);
				cell10.setCellValue(new HSSFRichTextString("From Date"));
				cell10.setCellStyle(cellStyle2);

				HSSFCell cell11 = row2.createCell(4);
				cell11.setCellValue(new HSSFRichTextString(fromDate1.toString()));
				cell11.setCellStyle(cellStyle2);

				HSSFCell cell12 = row2.createCell(5);
				cell12.setCellValue(new HSSFRichTextString("To Date"));
				cell12.setCellStyle(cellStyle2);

				HSSFCell cell13 = row2.createCell(6);
				cell13.setCellValue(new HSSFRichTextString(toDate1.toString()));
				cell13.setCellStyle(cellStyle2);

				HSSFRow row3 = sheet1.createRow(3);
				row3.setHeightInPoints(30);
				row3.setRowStyle(cellStyle2);

				HSSFCell cell20 = row3.createCell(0);
				cell20.setCellValue(new HSSFRichTextString("S.No"));
				cell20.setCellStyle(cellStyle2);

				HSSFCell cell21 = row3.createCell(1);
				cell21.setCellValue(new HSSFRichTextString("Patient ID"));
				cell21.setCellStyle(cellStyle2);

				HSSFCell cell22 = row3.createCell(2);
				cell22.setCellValue(new HSSFRichTextString("Patient Name"));
				cell22.setCellStyle(cellStyle2);

				HSSFCell cell23 = row3.createCell(3);
				cell23.setCellValue(new HSSFRichTextString("Gender"));
				cell23.setCellStyle(cellStyle2);

				HSSFCell cell24 = row3.createCell(4);
				cell24.setCellValue(new HSSFRichTextString("Age"));
				cell24.setCellStyle(cellStyle2);

				HSSFCell cell25 = row3.createCell(5);
				cell25.setCellValue(new HSSFRichTextString("Mobile"));
				cell25.setCellStyle(cellStyle2);

				HSSFCell cell26 = row3.createCell(6);
				cell26.setCellValue(new HSSFRichTextString("Paid Amount"));
				cell26.setCellStyle(cellStyle2);

				HSSFCell cell27 = row3.createCell(7);
				cell27.setCellValue(new HSSFRichTextString("Discount Amount"));
				cell27.setCellStyle(cellStyle2);

				HSSFCell cell28 = row3.createCell(8);
				cell28.setCellValue(new HSSFRichTextString("Discount Remarks"));
				cell28.setCellStyle(cellStyle2);

				HSSFCell cell29 = row3.createCell(9);
				cell29.setCellValue(new HSSFRichTextString("Generated By"));
				cell29.setCellStyle(cellStyle2);

				HSSFCell cell30 = row3.createCell(10);
				cell30.setCellValue(new HSSFRichTextString("Generated Date"));
				cell30.setCellStyle(cellStyle2);

				HSSFCellStyle styleBed = workbook2.createCellStyle();
				HSSFFont styleBedFont = workbook2.createFont();
				styleBedFont.setFontName(HSSFFont.FONT_ARIAL);
				styleBedFont.setFontHeightInPoints((short) 12);
				styleBedFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				styleBedFont.setColor(HSSFColor.BLACK.index);
				styleBed.setFont(styleBedFont);

				int lastRow = sheet1.getLastRowNum() + 1;
				Integer sNo = 0;

				Iterator itr = list.iterator();

				if (list != null && list.size() > 0) {

					
					while (itr.hasNext()) {
						sNo = sNo + 1;
						Object obj[] = (Object[]) itr.next();

						if (obj != null) {
							if (obj.length > 0 && obj[0] != null) {
								patientId = obj[0].toString();
							}
							if (obj.length > 1 && obj[1] != null) {
								patientName = obj[1].toString();
							}
							if (obj.length > 2 && obj[2] != null) {
								gender = obj[2].toString();
							}
							if (obj.length > 3 && obj[3] != null) {
								age =  obj[3].toString();
							}
							if (obj.length > 4 && obj[4] != null) {
								mobile = obj[4].toString();
							}
							if (obj.length > 5 && obj[5] != null) {
								paidAmount = obj[5].toString();
							}
							if (obj.length > 6 && obj[6] != null) {
								discountAmount = obj[6].toString();
							}
							if (obj.length > 7 && obj[7] != null) {
								discountRemarks = obj[7].toString();
							}
							if (obj.length > 8 && obj[8] != null) {
								generatedBy = obj[8].toString();
							}
							if (obj.length > 9 && obj[9] != null) {
								generatedDate = obj[9].toString();
							}
						    }
						    if (paidAmount != null && !paidAmount.equals("")) {
							    PaidAmount = Double.parseDouble(paidAmount)+ PaidAmount;
						    }
						    if (discountAmount != null && !discountAmount.equals("")) {
							    DiscountAmount = Double.parseDouble(discountAmount)+ DiscountAmount;
						    }
						
						HSSFRow row13 = sheet1.createRow(lastRow++);
						row13.setHeightInPoints(30);
						

						HSSFCell cell154 = row13.createCell(0);
						cell154.setCellValue(new HSSFRichTextString(sNo.toString()));
						

						HSSFCell cell155 = row13.createCell(1);
						cell155.setCellValue(new HSSFRichTextString(patientId.toString()));
						

						HSSFCell cell156 = row13.createCell(2);
						cell156.setCellValue(new HSSFRichTextString(patientName.toString()));

						HSSFCell cell157 = row13.createCell(3);
						cell157.setCellValue(new HSSFRichTextString(gender.toString()));

						HSSFCell cell158 = row13.createCell(4);
						cell158.setCellValue(new HSSFRichTextString(age.toString()));

						HSSFCell cell159 = row13.createCell(5);
						cell159.setCellValue(new HSSFRichTextString(mobile.toString()));

						HSSFCell cell160 = row13.createCell(6);
						cell160.setCellValue(new HSSFRichTextString(paidAmount.toString()));

						HSSFCell cell161 = row13.createCell(7);
						cell161.setCellValue(new HSSFRichTextString(discountAmount.toString()));

						HSSFCell cell162 = row13.createCell(8);
						cell162.setCellValue(new HSSFRichTextString(discountRemarks.toString()));

						HSSFCell cell163 = row13.createCell(9);
						cell163.setCellValue(new HSSFRichTextString(generatedBy.toString()));

						HSSFCell cell164 = row13.createCell(10);
						cell164.setCellValue(new HSSFRichTextString(generatedDate.toString()));
					    }
				        } else {
					HSSFRow row4 = sheet1.createRow(4);
					row3.setHeightInPoints(30);
					row3.setRowStyle(cellStyle2);

					HSSFCell cell31 = row4.createCell(6);
					cell31.setCellValue(new HSSFRichTextString("No       Data       Available"));
					cell31.setCellStyle(cellStyle2);
				}
				HSSFCellStyle style22 = workbook2.createCellStyle();
				Font fon22t = workbook2.createFont();
				fon22t.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style22.setFont(font);
				style22.setWrapText(false);

				HSSFCellStyle cellStyle22 = workbook2.createCellStyle();
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBottomBorderColor(IndexedColors.BLACK.getIndex());

				HSSFFont hSSFFont22 = workbook2.createFont();
				hSSFFont22.setFontName(HSSFFont.FONT_ARIAL);
				
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle22.setFont(hSSFFont2);
				cellStyle22.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				
				
				cellStyle22.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFRow row35 = sheet1.createRow(lastRow + 1);
				
				row35.setRowStyle(cellStyle2);
				HSSFCell cell157 = row35.createCell(5);
				cell157.setCellValue(new HSSFRichTextString("Total"));
				cell157.setCellStyle(cellStyle2);

				HSSFCell cell158 = row35.createCell(6);
				cell158.setCellValue(new HSSFRichTextString(String.valueOf(PaidAmount)));
				cell158.setCellStyle(cellStyle2);
				
				HSSFCell cell159 = row35.createCell(7);
				cell159.setCellValue(new HSSFRichTextString(String.valueOf(DiscountAmount)));
				cell159.setCellStyle(cellStyle2);

			} catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return workbook2;
		}

		public Workbook generateopdPrescVsDispExcel(ArrayList list,HttpServletRequest request) {
			try {

				

				String patientID 							= "";
				String patientName 							= "";
				String practitioner 						= "";
				String department 							= "";
				String prescribedDrug 						= "";
				String qty 									= "";
				String prescribedDateTime 					= "";
				String dispensedDrug 						= "";
				String batchNo 								= "";
				String expDate 								= "";
				String dispensedDateTime 					= "";
				String pendingQty 							= "";
				String totalAmount 							= "";
				String employeeName 						= "";
				String title 								= "";
				double TotalAmount 							= 0.00;
				DecimalFormat df 							= new DecimalFormat("#0.00");
				String fromDate1 							= "";
				String toDate1 								= "";
			
				if (request.getParameter("fromDate") != null) {
					fromDate1 = request.getParameter("fromDate");
				}
				if (request.getParameter("toDate") != null) {
					toDate1 = request.getParameter("toDate");
				}
				
				String header 									= "Opd Prescription Vs Dispensed Report";


				HSSFSheet sheet1 = workbook2.createSheet("generateopdPrescVsDispExcel");
				
				sheet1.setColumnWidth(1, 3000);
				sheet1.setColumnWidth(2, 5000);
				sheet1.setColumnWidth(3, 5000);
				sheet1.setColumnWidth(4, 5000);
				sheet1.setColumnWidth(5, 5000);
				sheet1.setColumnWidth(6, 5000);
				sheet1.setColumnWidth(7, 5000);
				sheet1.setColumnWidth(8, 5000);
				sheet1.setColumnWidth(9, 5000);
				sheet1.setColumnWidth(10, 5000);
				sheet1.setColumnWidth(11, 5000);
				sheet1.setColumnWidth(12, 5000);
				sheet1.setColumnWidth(13, 5000);
				sheet1.setColumnWidth(14, 5000);
				sheet1.setColumnWidth(15, 5000);

				HSSFRow row1 = sheet1.createRow(1);
				HSSFCell cell1 = row1.createCell(4);
				cell1.setCellValue(new HSSFRichTextString(header));
				HSSFCellStyle cellStyle = workbook2.createCellStyle();
				HSSFFont hSSFFont = workbook2.createFont();
				hSSFFont.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont.setColor(HSSFColor.BLACK.index);
				cellStyle.setFont(hSSFFont);
				cell1.setCellStyle(cellStyle);
				// Style for row12
				HSSFCellStyle cellStyle2 = workbook2.createCellStyle();
				cellStyle2.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setBottomBorderColor(IndexedColors.BLACK.getIndex());//
				HSSFFont hSSFFont2 = workbook2.createFont();
				hSSFFont2.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont2.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle2.setFont(hSSFFont2);
				cellStyle2.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFCellStyle style = workbook2.createCellStyle();
				Font font = workbook2.createFont();
				font.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style.setFont(font);

				HSSFRow row2 = sheet1.createRow(2);
				row2.setHeightInPoints(40);

				row2.setRowStyle(cellStyle2);
				HSSFCell cell10 = row2.createCell(3);
				cell10.setCellValue(new HSSFRichTextString("From Date"));
				cell10.setCellStyle(cellStyle2);

				HSSFCell cell11 = row2.createCell(4);
				cell11.setCellValue(new HSSFRichTextString(fromDate1.toString()));
				cell11.setCellStyle(cellStyle2);

				HSSFCell cell12 = row2.createCell(5);
				cell12.setCellValue(new HSSFRichTextString("To Date"));
				cell12.setCellStyle(cellStyle2);

				HSSFCell cell13 = row2.createCell(6);
				cell13.setCellValue(new HSSFRichTextString(toDate1.toString()));
				cell13.setCellStyle(cellStyle2);

				HSSFRow row3 = sheet1.createRow(3);
				row3.setHeightInPoints(30);
				row3.setRowStyle(cellStyle2);

				HSSFCell cell20 = row3.createCell(0);
				cell20.setCellValue(new HSSFRichTextString("S.No"));
				cell20.setCellStyle(cellStyle2);

				HSSFCell cell21 = row3.createCell(1);
				cell21.setCellValue(new HSSFRichTextString("Patient ID"));
				cell21.setCellStyle(cellStyle2);

				HSSFCell cell22 = row3.createCell(2);
				cell22.setCellValue(new HSSFRichTextString("Patient Name"));
				cell22.setCellStyle(cellStyle2);

				HSSFCell cell23 = row3.createCell(3);
				cell23.setCellValue(new HSSFRichTextString("Practitioner"));
				cell23.setCellStyle(cellStyle2);

				HSSFCell cell24 = row3.createCell(4);
				cell24.setCellValue(new HSSFRichTextString("Department"));
				cell24.setCellStyle(cellStyle2);

				HSSFCell cell25 = row3.createCell(5);
				cell25.setCellValue(new HSSFRichTextString(" Prescribed Drug"));
				cell25.setCellStyle(cellStyle2);

				HSSFCell cell26 = row3.createCell(6);
				cell26.setCellValue(new HSSFRichTextString("Qty"));
				cell26.setCellStyle(cellStyle2);

				HSSFCell cell27 = row3.createCell(7);
				cell27.setCellValue(new HSSFRichTextString("Prescribed Date/Time"));
				cell27.setCellStyle(cellStyle2);

				HSSFCell cell28 = row3.createCell(8);
				cell28.setCellValue(new HSSFRichTextString("Dispensed Drug"));
				cell28.setCellStyle(cellStyle2);

				HSSFCell cell29 = row3.createCell(9);
				cell29.setCellValue(new HSSFRichTextString("Qty"));
				cell29.setCellStyle(cellStyle2);

				HSSFCell cell30 = row3.createCell(10);
				cell30.setCellValue(new HSSFRichTextString("Batch No"));
				cell30.setCellStyle(cellStyle2);

				HSSFCell cell31 = row3.createCell(11);
				cell31.setCellValue(new HSSFRichTextString("Exp Date"));
				cell31.setCellStyle(cellStyle2);

				HSSFCell cell32 = row3.createCell(12);
				cell32.setCellValue(new HSSFRichTextString("Dispensed Date/Time"));
				cell32.setCellStyle(cellStyle2);

				HSSFCell cell33 = row3.createCell(13);
				cell33.setCellValue(new HSSFRichTextString("Pending Qty"));
				cell33.setCellStyle(cellStyle2);

				HSSFCell cell34 = row3.createCell(14);
				cell34.setCellValue(new HSSFRichTextString("Total Amount( Rs. )"));
				cell34.setCellStyle(cellStyle2);

				HSSFCellStyle styleBed = workbook2.createCellStyle();
				HSSFFont styleBedFont = workbook2.createFont();
				styleBedFont.setFontName(HSSFFont.FONT_ARIAL);
				styleBedFont.setFontHeightInPoints((short) 12);
				styleBedFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				styleBedFont.setColor(HSSFColor.BLACK.index);
				styleBed.setFont(styleBedFont);

				int lastRow = sheet1.getLastRowNum() + 1;
				Integer sNo = 0;

				Iterator itr = list.iterator();

				if (list != null && list.size() > 0) {

					while (itr.hasNext()) {
						sNo = sNo + 1;
						Object obj[] = (Object[]) itr.next();

						if (obj != null) {
							if (obj.length > 1 && obj[0] != null) {
								patientID = obj[0].toString();
							}
							if (obj.length > 1 && obj[1] != null) {
								patientName = (String) obj[1];
							}
							if (obj.length > 2 && obj[2] != null) {
								patientName = patientName + " " + (String) obj[2];
							}
							if (obj.length > 16 && obj[16] != null) {
								title = (String) obj[16];
							}
							if (obj.length > 3 && obj[3] != null) {
								employeeName = (String) obj[3];
							}
							if (obj.length > 4 && obj[4] != null) {
								employeeName = employeeName + " " + (String) obj[4];
							}
							    practitioner = title + " " + employeeName;
							if (obj.length > 5 && obj[5] != null) {
								department = obj[5].toString();
							} else {
								department = "";
							}
							if (obj.length > 6 && obj[6] != null) {
								prescribedDrug = obj[6].toString();
							} else {
								prescribedDrug = "";
							}
							if (obj.length > 7 && obj[7] != null) {
								qty = obj[7].toString();
							} else {
								qty = "";
							}
							if (obj.length > 8 && obj[8] != null) {
								prescribedDateTime =  obj[8].toString();
							} else {
								prescribedDateTime = "";
							}
							if (obj.length > 9 && obj[9] != null) {
								dispensedDrug = obj[9].toString();
							} else {
								dispensedDrug = "";
							}
							if (obj.length > 10 && obj[10] != null) {
								qty = obj[10].toString();
							} else {
								qty = "";
							}
							if (obj.length > 11 && obj[11] != null) {
								batchNo = obj[11].toString();
							} else {
								batchNo = "";
							}
							if (obj.length > 14 && obj[14] != null) {
								expDate = obj[12].toString();
							} else {
								expDate = "";
							}
							if (obj.length > 15 && obj[15] != null) {
								dispensedDateTime = obj[13].toString();
							} else {
								dispensedDateTime = "";
							}
							if (obj.length > 15 && obj[15] != null) {
								pendingQty = obj[15].toString();
							} else {
								pendingQty = "";
							}
							if (obj.length > 14 && obj[14] != null) {
								totalAmount = df.format(obj[14]).toString();
							} else {
								totalAmount = "";
							}
						    }
						if (totalAmount != null && !totalAmount.equals("")) {
							TotalAmount = Double.parseDouble(totalAmount)+ TotalAmount;
						}
						HSSFRow row13 = sheet1.createRow(lastRow++);
						row13.setHeightInPoints(30);
						

						HSSFCell cell154 = row13.createCell(0);
						cell154.setCellValue(new HSSFRichTextString(sNo.toString()));
						

						HSSFCell cell155 = row13.createCell(1);
						cell155.setCellValue(new HSSFRichTextString(patientID.toString()));
						

						HSSFCell cell156 = row13.createCell(2);
						cell156.setCellValue(new HSSFRichTextString(patientName.toString()));

						HSSFCell cell157 = row13.createCell(3);
						cell157.setCellValue(new HSSFRichTextString(practitioner.toString()));

						HSSFCell cell158 = row13.createCell(4);
						cell158.setCellValue(new HSSFRichTextString(department.toString()));

						HSSFCell cell159 = row13.createCell(5);
						cell159.setCellValue(new HSSFRichTextString(prescribedDrug.toString()));

						HSSFCell cell160 = row13.createCell(6);
						cell160.setCellValue(new HSSFRichTextString(qty.toString()));

						HSSFCell cell161 = row13.createCell(7);
						cell161.setCellValue(new HSSFRichTextString(prescribedDateTime.toString()));

						HSSFCell cell162 = row13.createCell(8);
						cell162.setCellValue(new HSSFRichTextString(dispensedDrug.toString()));

						HSSFCell cell163 = row13.createCell(9);
						cell163.setCellValue(new HSSFRichTextString(qty.toString()));

						HSSFCell cell164 = row13.createCell(10);
						cell164.setCellValue(new HSSFRichTextString(batchNo.toString()));

						HSSFCell cell165 = row13.createCell(11);
						cell165.setCellValue(new HSSFRichTextString(expDate.toString()));

						HSSFCell cell166 = row13.createCell(12);
						cell166.setCellValue(new HSSFRichTextString(dispensedDateTime.toString()));

						HSSFCell cell167 = row13.createCell(13);
						cell167.setCellValue(new HSSFRichTextString(pendingQty.toString()));

						HSSFCell cell168 = row13.createCell(14);
						cell168.setCellValue(new HSSFRichTextString(totalAmount.toString()));
					}
				    } else {
					HSSFRow row4 = sheet1.createRow(4);
					row3.setHeightInPoints(30);
					row3.setRowStyle(cellStyle2);

					HSSFCell cell37 = row4.createCell(6);
					cell37.setCellValue(new HSSFRichTextString("No       Data       Available"));
					cell37.setCellStyle(cellStyle2);
				    }

				HSSFCellStyle style22 = workbook2.createCellStyle();
				Font fon22t = workbook2.createFont();
				fon22t.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style22.setFont(font);
				style22.setWrapText(false);

				HSSFCellStyle cellStyle22 = workbook2.createCellStyle();
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBottomBorderColor(IndexedColors.BLACK.getIndex());

				HSSFFont hSSFFont22 = workbook2.createFont();
				hSSFFont22.setFontName(HSSFFont.FONT_ARIAL);
				
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);

				cellStyle22.setFont(hSSFFont2);
				cellStyle22.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				
				
				cellStyle22.setTopBorderColor(IndexedColors.BLACK.getIndex());
				HSSFRow row35 = sheet1.createRow(lastRow + 1);
				
				row35.setRowStyle(cellStyle2);

				HSSFCell cell157 = row35.createCell(13);
				cell157.setCellValue(new HSSFRichTextString(String.valueOf("Total")));
				cell157.setCellStyle(cellStyle22);

				HSSFCell cell158 = row35.createCell(14);
				cell158.setCellValue(new HSSFRichTextString(String.valueOf(df.format(TotalAmount))));
				cell158.setCellStyle(cellStyle2);
			    } catch (Exception e) {
				   util.printStackTraceMessage(e);
				   log.error(e);
			}
			return workbook2;
		}

		public Workbook generateAdmissionsIPDEncounterReportExcel(ArrayList list,HttpServletRequest request) {
			try {
				

				String patientId                                        = "";
				String episodeId                                        = "";
				String patientName                                      = "";
				String gender                                           = "";
				String nationality                                      = "";
				String admissionDateTime                                = "";
				String admissionType                                    = "";
				String attendingPractitioner                            = "";
				String speciality                                       = "";
				String referralSource                                   = "";
				String payer                                            = "";
				String patientCategory                                  = "";
				String floor                                            = "";
				String roomType                                         = "";
				String bedNo                                            = "";

				String fromDate1                                        = "";
				String toDate1                                          = "";
				
				if (request.getParameter("fromDate") != null) {
					fromDate1 = request.getParameter("fromDate");
				}
				if (request.getParameter("toDate") != null) {
					toDate1 = request.getParameter("toDate");
				}
				
				String header 											  = "Admissions IPD Encounter Report";

				HSSFSheet sheet1 = workbook2.createSheet("generateAdmissionsIPDEncounterReportExcel");
				
				sheet1.setColumnWidth(1,  3000);
				sheet1.setColumnWidth(2,  5000);
				sheet1.setColumnWidth(3,  5000);
				sheet1.setColumnWidth(4,  5000);
				sheet1.setColumnWidth(5,  5000);
				sheet1.setColumnWidth(6,  5000);
				sheet1.setColumnWidth(7,  5000);
				sheet1.setColumnWidth(8,  5000);
				sheet1.setColumnWidth(9,  5000);
				sheet1.setColumnWidth(10, 5000);
				sheet1.setColumnWidth(11, 5000);
				sheet1.setColumnWidth(12, 5000);
				sheet1.setColumnWidth(13, 5000);
				sheet1.setColumnWidth(14, 5000);
				sheet1.setColumnWidth(15, 5000);
				sheet1.setColumnWidth(16, 5000);

				HSSFRow row1 = sheet1.createRow(1);
				HSSFCell cell1 = row1.createCell(4);
				cell1.setCellValue(new HSSFRichTextString(header));
				HSSFCellStyle cellStyle = workbook2.createCellStyle();
				HSSFFont hSSFFont = workbook2.createFont();
				hSSFFont.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont.setColor(HSSFColor.BLACK.index);
				cellStyle.setFont(hSSFFont);
				cell1.setCellStyle(cellStyle);
				// Style for row12
				HSSFCellStyle cellStyle2 = workbook2.createCellStyle();
				cellStyle2.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setBottomBorderColor(IndexedColors.BLACK.getIndex());//
				HSSFFont hSSFFont2 = workbook2.createFont();
				hSSFFont2.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont2.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle2.setFont(hSSFFont2);
				cellStyle2.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFCellStyle style = workbook2.createCellStyle();
				Font font = workbook2.createFont();
				font.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style.setFont(font);

				HSSFRow row2 = sheet1.createRow(2);
				row2.setHeightInPoints(40);

				row2.setRowStyle(cellStyle2);
				HSSFCell cell10 = row2.createCell(3);
				cell10.setCellValue(new HSSFRichTextString("From Date"));
				cell10.setCellStyle(cellStyle2);

				HSSFCell cell11 = row2.createCell(4);
				cell11.setCellValue(new HSSFRichTextString(fromDate1.toString()));
				cell11.setCellStyle(cellStyle2);

				HSSFCell cell12 = row2.createCell(5);
				cell12.setCellValue(new HSSFRichTextString("To Date"));
				cell12.setCellStyle(cellStyle2);

				HSSFCell cell13 = row2.createCell(6);
				cell13.setCellValue(new HSSFRichTextString(toDate1.toString()));
				cell13.setCellStyle(cellStyle2);

				HSSFRow row3 = sheet1.createRow(3);
				row3.setHeightInPoints(30);
				row3.setRowStyle(cellStyle2);

				HSSFCell cell20 = row3.createCell(0);
				cell20.setCellValue(new HSSFRichTextString("S.No"));
				cell20.setCellStyle(cellStyle2);

				HSSFCell cell21 = row3.createCell(1);
				cell21.setCellValue(new HSSFRichTextString("Patient ID"));
				cell21.setCellStyle(cellStyle2);

				HSSFCell cell22 = row3.createCell(2);
				cell22.setCellValue(new HSSFRichTextString("Episode ID"));
				cell22.setCellStyle(cellStyle2);

				HSSFCell cell23 = row3.createCell(3);
				cell23.setCellValue(new HSSFRichTextString("Patient Name"));
				cell23.setCellStyle(cellStyle2);

				HSSFCell cell24 = row3.createCell(4);
				cell24.setCellValue(new HSSFRichTextString("Gender"));
				cell24.setCellStyle(cellStyle2);

				HSSFCell cell25 = row3.createCell(5);
				cell25.setCellValue(new HSSFRichTextString("Nationality"));
				cell25.setCellStyle(cellStyle2);

				HSSFCell cell26 = row3.createCell(6);
				cell26.setCellValue(new HSSFRichTextString("Admission Date/Time"));
				cell26.setCellStyle(cellStyle2);

				HSSFCell cell27 = row3.createCell(7);
				cell27.setCellValue(new HSSFRichTextString("Admission Type"));
				cell27.setCellStyle(cellStyle2);

				HSSFCell cell28 = row3.createCell(8);
				cell28.setCellValue(new HSSFRichTextString("Attending Practitioner"));
				cell28.setCellStyle(cellStyle2);

				HSSFCell cell29 = row3.createCell(9);
				cell29.setCellValue(new HSSFRichTextString("Speciality"));
				cell29.setCellStyle(cellStyle2);

				HSSFCell cell30 = row3.createCell(10);
				cell30.setCellValue(new HSSFRichTextString("Referral Source"));
				cell30.setCellStyle(cellStyle2);

				HSSFCell cell31 = row3.createCell(11);
				cell31.setCellValue(new HSSFRichTextString("Payer"));
				cell31.setCellStyle(cellStyle2);

				HSSFCell cell32 = row3.createCell(12);
				cell32.setCellValue(new HSSFRichTextString("Patient Category"));
				cell32.setCellStyle(cellStyle2);

				HSSFCell cell33 = row3.createCell(13);
				cell33.setCellValue(new HSSFRichTextString("Floor"));
				cell33.setCellStyle(cellStyle2);

				HSSFCell cell34 = row3.createCell(14);
				cell34.setCellValue(new HSSFRichTextString("Room Type"));
				cell34.setCellStyle(cellStyle2);

				HSSFCell cell35 = row3.createCell(15);
				cell35.setCellValue(new HSSFRichTextString("Bed No"));
				cell35.setCellStyle(cellStyle2);

				HSSFCellStyle styleBed = workbook2.createCellStyle();
				HSSFFont styleBedFont = workbook2.createFont();
				styleBedFont.setFontName(HSSFFont.FONT_ARIAL);
				styleBedFont.setFontHeightInPoints((short) 12);
				styleBedFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				styleBedFont.setColor(HSSFColor.BLACK.index);
				styleBed.setFont(styleBedFont);

				int lastRow = sheet1.getLastRowNum() + 1;
				Integer sNo = 0;

				Iterator itr = list.iterator();

				if (list != null && list.size() > 0) {

					
					while (itr.hasNext()) {
						sNo = sNo + 1;
						Object obj[] = (Object[]) itr.next();

						if (obj != null) {
							if (obj.length > 0 && obj[0] != null) {
								patientId = obj[0].toString();
							} else {
								patientId = "";
							}
							if (obj.length > 1 && obj[1] != null) {
								episodeId = obj[1].toString();
							} else {
								episodeId = "";
							}
							if(obj.length>2 && obj[2]!=null){
							patientName=obj[2].toString();
						    }else{
							patientName="";
						    }
							if (obj.length > 3 && obj[3] != null) {
								gender = obj[3].toString();
							if (!gender.equals("")) {
							if (gender.equalsIgnoreCase("Male")) {
							} else {
							}
							} else {
							}
							} else {
								gender = "";
							}
							if (obj.length > 4 && obj[4] != null) {
								nationality = obj[4].toString();
							} else {
								nationality = "";
							}
							if (obj.length > 6 && obj[6] != null) {
								admissionDateTime = obj[6].toString();
							} else {
							}
							if (obj.length > 7 && obj[7] != null) {
								admissionType = obj[7].toString();
							} else {
								admissionType = "";
							}
							if (obj.length > 8 && obj[8] != null) {
								attendingPractitioner = obj[8].toString();
							} else {
								attendingPractitioner = "";
							}
							if (obj.length > 9 && obj[9] != null) {
								speciality = obj[9].toString();
							}
							if (obj.length > 10 && obj[10] != null) {
								referralSource = obj[10].toString();
							}
							if (obj.length > 11 && obj[11] != null) {
								payer = obj[11].toString();
							}
							if (obj.length > 12 && obj[12] != null) {
								patientCategory = obj[12].toString();
							}
							if (obj.length > 13 && obj[13] != null) {
								floor = obj[13].toString();
							}
							if (obj.length > 14 && obj[14] != null) {
								roomType = obj[14].toString();
							}
							if (obj.length > 15 && obj[15] != null) {
								bedNo = obj[15].toString();
							}
						    }

						HSSFRow row13 = sheet1.createRow(lastRow++);
						row13.setHeightInPoints(30);
						

						HSSFCell cell154 = row13.createCell(0);
						cell154.setCellValue(new HSSFRichTextString(sNo.toString()));
						

						HSSFCell cell155 = row13.createCell(1);
						cell155.setCellValue(new HSSFRichTextString(patientId.toString()));
						

						HSSFCell cell156 = row13.createCell(2);
						cell156.setCellValue(new HSSFRichTextString(episodeId.toString()));

						HSSFCell cell157 = row13.createCell(3);
						cell157.setCellValue(new HSSFRichTextString(patientName.toString()));

						HSSFCell cell158 = row13.createCell(4);
						cell158.setCellValue(new HSSFRichTextString(gender.toString()));

						HSSFCell cell159 = row13.createCell(5);
						cell159.setCellValue(new HSSFRichTextString(nationality.toString()));

						HSSFCell cell160 = row13.createCell(6);
						cell160.setCellValue(new HSSFRichTextString(admissionDateTime.toString()));

						HSSFCell cell161 = row13.createCell(7);
						cell161.setCellValue(new HSSFRichTextString(admissionType.toString()));

						HSSFCell cell162 = row13.createCell(8);
						cell162.setCellValue(new HSSFRichTextString(attendingPractitioner.toString()));

						HSSFCell cell163 = row13.createCell(9);
						cell163.setCellValue(new HSSFRichTextString(speciality.toString()));

						HSSFCell cell164 = row13.createCell(10);
						cell164.setCellValue(new HSSFRichTextString(referralSource.toString()));

						HSSFCell cell165 = row13.createCell(11);
						cell165.setCellValue(new HSSFRichTextString(payer.toString()));

						HSSFCell cell166 = row13.createCell(12);
						cell166.setCellValue(new HSSFRichTextString(patientCategory.toString()));

						HSSFCell cell167 = row13.createCell(13);
						cell167.setCellValue(new HSSFRichTextString(floor.toString()));

						HSSFCell cell168 = row13.createCell(14);
						cell168.setCellValue(new HSSFRichTextString(roomType.toString()));

						HSSFCell cell169 = row13.createCell(15);
						cell169.setCellValue(new HSSFRichTextString(bedNo.toString()));
					    }
				        } else {
					HSSFRow row4 = sheet1.createRow(4);
					row3.setHeightInPoints(30);
					row3.setRowStyle(cellStyle2);

					HSSFCell cell36 = row4.createCell(6);
					cell36.setCellValue(new HSSFRichTextString("No       Data       Available"));
					cell36.setCellStyle(cellStyle2);
				    }

				HSSFCellStyle style22 = workbook2.createCellStyle();
				Font fon22t = workbook2.createFont();
				fon22t.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style22.setFont(font);
				style22.setWrapText(false);

				HSSFCellStyle cellStyle22 = workbook2.createCellStyle();
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBottomBorderColor(IndexedColors.BLACK.getIndex());

				HSSFFont hSSFFont22 = workbook2.createFont();
				hSSFFont22.setFontName(HSSFFont.FONT_ARIAL);
				
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle22.setFont(hSSFFont2);
				cellStyle22.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				
				
				cellStyle22.setTopBorderColor(IndexedColors.BLACK.getIndex());

			} catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return workbook2;
		}

		public Workbook generateRegistrationOverDueReportExcel(ArrayList list,HttpServletRequest request) {
			try {
				

				String patientId 							= "";
				String patientName 							= "";
				String patAge 								= "";
				String mobileNo 							= "";
				String emailAddress 						= "";
				String registratinDate 						= "";

				String fromDate1 							= "";
				String toDate1 								= "";
			
				if (request.getParameter("fromDate") != null) {
					fromDate1 = request.getParameter("fromDate");
				}
				if (request.getParameter("toDate") != null) {
					toDate1 = request.getParameter("toDate");
				}
				
				String header 								= "Registration Over Due Report";

				HSSFSheet sheet1 = workbook2.createSheet("generateRegistrationOverDueReportExcel");
				
				sheet1.setColumnWidth(1, 3000);
				sheet1.setColumnWidth(2, 5000);
				sheet1.setColumnWidth(3, 5000);
				sheet1.setColumnWidth(4, 5000);
				sheet1.setColumnWidth(5, 5000);
				sheet1.setColumnWidth(6, 5000);
				sheet1.setColumnWidth(7, 5000);

				HSSFRow row1 = sheet1.createRow(1);
				HSSFCell cell1 = row1.createCell(4);
				cell1.setCellValue(new HSSFRichTextString(header));
				HSSFCellStyle cellStyle = workbook2.createCellStyle();
				HSSFFont hSSFFont = workbook2.createFont();
				hSSFFont.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont.setColor(HSSFColor.BLACK.index);
				cellStyle.setFont(hSSFFont);
				cell1.setCellStyle(cellStyle);
				// Style for row12
				HSSFCellStyle cellStyle2 = workbook2.createCellStyle();
				cellStyle2.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setBottomBorderColor(IndexedColors.BLACK.getIndex());//
				HSSFFont hSSFFont2 = workbook2.createFont();
				hSSFFont2.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont2.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle2.setFont(hSSFFont2);
				cellStyle2.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFCellStyle style = workbook2.createCellStyle();
				Font font = workbook2.createFont();
				font.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style.setFont(font);

				HSSFRow row2 = sheet1.createRow(2);
				row2.setHeightInPoints(40);

				row2.setRowStyle(cellStyle2);
				HSSFCell cell10 = row2.createCell(3);
				cell10.setCellValue(new HSSFRichTextString("From Date"));
				cell10.setCellStyle(cellStyle2);

				HSSFCell cell11 = row2.createCell(4);
				cell11.setCellValue(new HSSFRichTextString(fromDate1.toString()));
				cell11.setCellStyle(cellStyle2);

				HSSFCell cell12 = row2.createCell(5);
				cell12.setCellValue(new HSSFRichTextString("To Date"));
				cell12.setCellStyle(cellStyle2);

				HSSFCell cell13 = row2.createCell(6);
				cell13.setCellValue(new HSSFRichTextString(toDate1.toString()));
				cell13.setCellStyle(cellStyle2);

				HSSFRow row3 = sheet1.createRow(3);
				row3.setHeightInPoints(30);
				row3.setRowStyle(cellStyle2);

				HSSFCell cell20 = row3.createCell(0);
				cell20.setCellValue(new HSSFRichTextString("S.No"));
				cell20.setCellStyle(cellStyle2);

				HSSFCell cell21 = row3.createCell(1);
				cell21.setCellValue(new HSSFRichTextString("Patient ID"));
				cell21.setCellStyle(cellStyle2);

				HSSFCell cell22 = row3.createCell(2);
				cell22.setCellValue(new HSSFRichTextString("Patient Name"));
				cell22.setCellStyle(cellStyle2);

				HSSFCell cell23 = row3.createCell(3);
				cell23.setCellValue(new HSSFRichTextString("Age"));
				cell23.setCellStyle(cellStyle2);

				HSSFCell cell24 = row3.createCell(4);
				cell24.setCellValue(new HSSFRichTextString("mobile No"));
				cell24.setCellStyle(cellStyle2);

				HSSFCell cell25 = row3.createCell(5);
				cell25.setCellValue(new HSSFRichTextString("Email Address"));
				cell25.setCellStyle(cellStyle2);

				HSSFCell cell26 = row3.createCell(6);
				cell26.setCellValue(new HSSFRichTextString("Registratin Date"));
				cell26.setCellStyle(cellStyle2);

				HSSFCellStyle styleBed = workbook2.createCellStyle();
				HSSFFont styleBedFont = workbook2.createFont();
				styleBedFont.setFontName(HSSFFont.FONT_ARIAL);
				styleBedFont.setFontHeightInPoints((short) 12);
				styleBedFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				styleBedFont.setColor(HSSFColor.BLACK.index);
				styleBed.setFont(styleBedFont);

				int lastRow = sheet1.getLastRowNum() + 1;
				Integer sNo = 0;

				Iterator itr = list.iterator();

				if (list != null && list.size() > 0) {

					
					while (itr.hasNext()) {
						sNo = sNo + 1;
						Object obj[] = (Object[]) itr.next();
						if (obj != null) {
							if (obj.length > 0 && obj[0] != null) {
								patientId = obj[0].toString();
							}
							if (obj.length > 1 && obj[1] != null) {
								patientName = (String) obj[1];
							}
							if (obj.length > 2 && obj[2] != null) {
								patientName = patientName + " " + (String) obj[2];
							}
							if (obj.length > 3 && obj[3] != null) {
								patAge = util.convertDatetoAge(obj[3].toString());
							} else {
								patAge = "";
							}
							if (obj.length > 4 && obj[4] != null) {
								mobileNo = obj[4].toString();
							} else {
								mobileNo = "";
							}
							if (obj.length > 5 && obj[5] != null) {
								emailAddress = obj[5].toString();
							} else {
								emailAddress = "";
							}
							if (obj.length > 6 && obj[6] != null) {
								registratinDate = (obj[6]).toString();
							} else {
								registratinDate = "";
							}
						    }

						HSSFRow row13 = sheet1.createRow(lastRow++);
						row13.setHeightInPoints(30);
						

						HSSFCell cell154 = row13.createCell(0);
						cell154.setCellValue(new HSSFRichTextString(sNo.toString()));
						

						HSSFCell cell155 = row13.createCell(1);
						cell155.setCellValue(new HSSFRichTextString(patientId.toString()));
						

						HSSFCell cell156 = row13.createCell(2);
						cell156.setCellValue(new HSSFRichTextString(patientName.toString()));

						HSSFCell cell157 = row13.createCell(3);
						cell157.setCellValue(new HSSFRichTextString(patAge.toString()));

						HSSFCell cell158 = row13.createCell(4);
						cell158.setCellValue(new HSSFRichTextString(mobileNo.toString()));

						HSSFCell cell159 = row13.createCell(5);
						cell159.setCellValue(new HSSFRichTextString(emailAddress.toString()));

						HSSFCell cell160 = row13.createCell(6);
						cell160.setCellValue(new HSSFRichTextString(registratinDate.toString()));
					    }
				        } else {
					HSSFRow row4 = sheet1.createRow(4);
					row3.setHeightInPoints(30);
					row3.setRowStyle(cellStyle2);

					HSSFCell cell33 = row4.createCell(6);
					cell33.setCellValue(new HSSFRichTextString("No       Data       Available"));
					cell33.setCellStyle(cellStyle2);
				}
				HSSFCellStyle style22 = workbook2.createCellStyle();
				Font fon22t = workbook2.createFont();
				fon22t.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style22.setFont(font);
				style22.setWrapText(false);

				HSSFCellStyle cellStyle22 = workbook2.createCellStyle();
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBottomBorderColor(IndexedColors.BLACK.getIndex());

				HSSFFont hSSFFont22 = workbook2.createFont();
				hSSFFont22.setFontName(HSSFFont.FONT_ARIAL);
				
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle22.setFont(hSSFFont2);
				cellStyle22.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				
				
				cellStyle22.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFRow row35 = sheet1.createRow(lastRow + 1);
				
				row35.setRowStyle(cellStyle22);

			} catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return workbook2;
		    }

		public Workbook generateTotalSalesReportExcel(ArrayList list,HttpServletRequest request) {
			try {
				

				String patientId 							= "";
				String patientName 							= "";
				String encounterId 							= "";
				String billNo 								= "";
				String billDate 							= "";
				String payer 								= "";
				String billType 							= "";
				String billAmount 							= "";
				String discount 							= "";
				String refundAmount 						= "";
				String netAmount 							= "";
				String paidAmount 							= "";
				String outStandingAmount 					= "";
				String patientContribution 					= "";
				String payerContribution 					= "";
				DecimalFormat df 							= new DecimalFormat("#0.00");

				double BillAmount 							= 0.00;
				double Discount 							= 0.00;
				double RefundAmount 						= 0.00;
				double NetAmount 							= 0.00;
				double PaidAmount 							= 0.00;
				double OutStandingAmount 					= 0.00;
				double PatientContribution 					= 0.00;
				double PayerContribution 					= 0.00;

				String fromDate1 							= "";
				String toDate1 								= "";
				
				if (request.getParameter("fromDate") != null) {
					fromDate1 = request.getParameter("fromDate");
				}
				if (request.getParameter("toDate") != null) {
					toDate1 = request.getParameter("toDate");
				}
				String header 								= "Total Sales Report";

				HSSFSheet sheet1 = workbook2.createSheet("generateTotalSalesReportExcel");
				
				sheet1.setColumnWidth(1, 3000);
				sheet1.setColumnWidth(2, 5000);
				sheet1.setColumnWidth(3, 5000);
				sheet1.setColumnWidth(4, 5000);
				sheet1.setColumnWidth(5, 5000);
				sheet1.setColumnWidth(6, 5000);
				sheet1.setColumnWidth(7, 5000);
				sheet1.setColumnWidth(8, 5000);
				sheet1.setColumnWidth(9, 5000);
				sheet1.setColumnWidth(10, 5000);
				sheet1.setColumnWidth(11, 5000);
				sheet1.setColumnWidth(12, 5000);
				sheet1.setColumnWidth(13, 5000);
				sheet1.setColumnWidth(14, 5000);
				sheet1.setColumnWidth(15, 5000);
				sheet1.setColumnWidth(16, 5000);

				HSSFRow row1 = sheet1.createRow(1);
				HSSFCell cell1 = row1.createCell(4);
				cell1.setCellValue(new HSSFRichTextString(header));
				HSSFCellStyle cellStyle = workbook2.createCellStyle();
				HSSFFont hSSFFont = workbook2.createFont();
				hSSFFont.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont.setColor(HSSFColor.BLACK.index);
				cellStyle.setFont(hSSFFont);
				cell1.setCellStyle(cellStyle);
				// Style for row12
				HSSFCellStyle cellStyle2 = workbook2.createCellStyle();
				cellStyle2.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setBottomBorderColor(IndexedColors.BLACK.getIndex());//
				HSSFFont hSSFFont2 = workbook2.createFont();
				hSSFFont2.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont2.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle2.setFont(hSSFFont2);
				cellStyle2.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFCellStyle style = workbook2.createCellStyle();
				Font font = workbook2.createFont();
				font.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style.setFont(font);

				HSSFRow row2 = sheet1.createRow(2);
				row2.setHeightInPoints(40);

				row2.setRowStyle(cellStyle2);
				HSSFCell cell10 = row2.createCell(3);
				cell10.setCellValue(new HSSFRichTextString("From Date"));
				cell10.setCellStyle(cellStyle2);

				HSSFCell cell11 = row2.createCell(4);
				cell11.setCellValue(new HSSFRichTextString(fromDate1.toString()));
				cell11.setCellStyle(cellStyle2);

				HSSFCell cell12 = row2.createCell(5);
				cell12.setCellValue(new HSSFRichTextString("To Date"));
				cell12.setCellStyle(cellStyle2);

				HSSFCell cell13 = row2.createCell(6);
				cell13.setCellValue(new HSSFRichTextString(toDate1.toString()));
				cell13.setCellStyle(cellStyle2);

				HSSFRow row3 = sheet1.createRow(3);
				row3.setHeightInPoints(30);
				row3.setRowStyle(cellStyle2);

				HSSFCell cell20 = row3.createCell(0);
				cell20.setCellValue(new HSSFRichTextString("S.No"));
				cell20.setCellStyle(cellStyle2);

				HSSFCell cell21 = row3.createCell(1);
				cell21.setCellValue(new HSSFRichTextString("Patient ID"));
				cell21.setCellStyle(cellStyle2);

				HSSFCell cell22 = row3.createCell(2);
				cell22.setCellValue(new HSSFRichTextString("Patient Name"));
				cell22.setCellStyle(cellStyle2);

				HSSFCell cell23 = row3.createCell(3);
				cell23.setCellValue(new HSSFRichTextString("Encounter ID"));
				cell23.setCellStyle(cellStyle2);

				HSSFCell cell24 = row3.createCell(4);
				cell24.setCellValue(new HSSFRichTextString("Bill No"));
				cell24.setCellStyle(cellStyle2);

				HSSFCell cell25 = row3.createCell(5);
				cell25.setCellValue(new HSSFRichTextString("Bill Date"));
				cell25.setCellStyle(cellStyle2);

				HSSFCell cell26 = row3.createCell(6);
				cell26.setCellValue(new HSSFRichTextString("Payer"));
				cell26.setCellStyle(cellStyle2);

				HSSFCell cell27 = row3.createCell(7);
				cell27.setCellValue(new HSSFRichTextString("Bill Type"));
				cell27.setCellStyle(cellStyle2);

				HSSFCell cell28 = row3.createCell(8);
				cell28.setCellValue(new HSSFRichTextString("Bill_Amount(Rs.)"));
				cell28.setCellStyle(cellStyle2);

				HSSFCell cell29 = row3.createCell(9);
				cell29.setCellValue(new HSSFRichTextString("Discount(Rs.)"));
				cell29.setCellStyle(cellStyle2);

				HSSFCell cell30 = row3.createCell(10);
				cell30.setCellValue(new HSSFRichTextString("Refund Amount(Rs.)"));
				cell30.setCellStyle(cellStyle2);

				HSSFCell cell31 = row3.createCell(11);
				cell31.setCellValue(new HSSFRichTextString("Net Amount(Rs.)"));
				cell31.setCellStyle(cellStyle2);

				HSSFCell cell32 = row3.createCell(12);
				cell32.setCellValue(new HSSFRichTextString("Paid Amount(Rs.)"));
				cell32.setCellStyle(cellStyle2);

				HSSFCell cell33 = row3.createCell(13);
				cell33.setCellValue(new HSSFRichTextString("Outstanding Amount(Rs.)"));
				cell33.setCellStyle(cellStyle2);

				HSSFCell cell34 = row3.createCell(14);
				cell34.setCellValue(new HSSFRichTextString("Patient Contribution(Rs.)"));
				cell34.setCellStyle(cellStyle2);

				HSSFCell cell35 = row3.createCell(15);
				cell35.setCellValue(new HSSFRichTextString("Payer Contribution(Rs.)"));
				cell35.setCellStyle(cellStyle2);

				HSSFCellStyle styleBed = workbook2.createCellStyle();
				HSSFFont styleBedFont = workbook2.createFont();
				styleBedFont.setFontName(HSSFFont.FONT_ARIAL);
				styleBedFont.setFontHeightInPoints((short) 12);
				styleBedFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				styleBedFont.setColor(HSSFColor.BLACK.index);
				styleBed.setFont(styleBedFont);

				int lastRow = sheet1.getLastRowNum() + 1;
				Integer sNo=0;
			
				for (int i = 0; i < list.size(); i++) {
					sNo = sNo + 1;
					DailyCollectionVO bean = (DailyCollectionVO) list.get(i);

					if (bean.getPatientId() != null) {
						patientId = bean.getPatientId();
					} else {
						patientId = "";
					}
					if (bean.getPatName() != null) {
						patientName = bean.getPatName();
					} else {
						patientName = "";
					}

					if (bean.getEpisodeId() != null) {
						encounterId = bean.getEpisodeId();
					} else {
						encounterId = "";
					}
					if (bean.getBillNO() != null) {
						billNo = bean.getBillNO();
					} else {
						billNo = "";
					}
					if (bean.getBillDate() != null) {
						billDate = bean.getBillDate();
					} else {
						billDate = "";
					}
					    if (bean.getPayerType() != null) {
						int PayerTypeLength = bean.getPayerType().length();
					if (PayerTypeLength > 7) {
						payer = bean.getPayerType().substring(0, 7);
					} else {
						payer = bean.getPayerType();
					}
					} else {
						payer = "";
					}
					if (bean.getBillType() != null) {
						billType = bean.getBillType();
					} else {
						billType = "";
					}
					if (bean.getBillAmount() != null) {
						billAmount = df.format(bean.getBillAmount());
					} else {
						billAmount = "0.00";
					}
					if (bean.getDiscount() != null) {
						discount = df.format(bean.getDiscount());
					} else {
						discount = "0.00";
					}
					if (bean.getCancelAmount() != null) {
						refundAmount = df.format(bean.getCancelAmount());
					} else {
						refundAmount = "0.00";
					}
					if (bean.getNetAmt() != null) {
						netAmount = df.format(bean.getNetAmt());
					} else {
						netAmount = "0.00";
					}
					if (bean.getPaidAmt() != null) {
						paidAmount = df.format(bean.getPaidAmt());
					} else {
						paidAmount = "0.00";
					}
					if (bean.getOutStandAmt() != null) {
						outStandingAmount = df.format(bean.getOutStandAmt());
					} else {
						outStandingAmount = "0.00";
					}
					if (bean.getPatientContribution() != null) {
						patientContribution = df.format(bean.getPatientContribution());
					} else {
						patientContribution = "0.00";
					}
					if (bean.getPayerContribution() != null) {
						payerContribution = df.format(bean.getPayerContribution());
					} else {
						payerContribution = "0.00";
					}
					if (billAmount != null && !billAmount.equals("")) {
						BillAmount = Double.parseDouble(billAmount) + BillAmount;
					}
					if (discount != null && !discount.equals("")) {
						Discount = Double.parseDouble(discount) + Discount;
					}
					if (refundAmount != null && !refundAmount.equals("")) {
						RefundAmount = Double.parseDouble(refundAmount)+ RefundAmount;
					}
					if (netAmount != null && !netAmount.equals("")) {
						NetAmount = Double.parseDouble(netAmount) + NetAmount;
					}

					if (paidAmount != null && !paidAmount.equals("")) {
						PaidAmount = Double.parseDouble(paidAmount) + PaidAmount;
					}
					if (outStandingAmount != null && !outStandingAmount.equals("")) {
						OutStandingAmount = Double.parseDouble(outStandingAmount)+ OutStandingAmount;
					}
					if (patientContribution != null && !patientContribution.equals("")) {
						PatientContribution = Double.parseDouble(patientContribution)+ PatientContribution;
					}
					if (payerContribution != null && !payerContribution.equals("")) {
						PayerContribution = Double.parseDouble(payerContribution)+ PayerContribution;
					}

					HSSFRow row13 = sheet1.createRow(lastRow++);
					row13.setHeightInPoints(30);
					
					HSSFCell cell154 = row13.createCell(0);
					cell154.setCellValue(new HSSFRichTextString(sNo.toString()));

					HSSFCell cell155 = row13.createCell(1);
					cell155.setCellValue(new HSSFRichTextString(patientId.toString()));
					

					HSSFCell cell156 = row13.createCell(2);
					cell156.setCellValue(new HSSFRichTextString(patientName.toString()));

					HSSFCell cell157 = row13.createCell(3);
					cell157.setCellValue(new HSSFRichTextString(encounterId.toString()));

					HSSFCell cell158 = row13.createCell(4);
					cell158.setCellValue(new HSSFRichTextString(billNo.toString()));

					HSSFCell cell159 = row13.createCell(5);
					cell159.setCellValue(new HSSFRichTextString(billDate.toString()));

					HSSFCell cell160 = row13.createCell(6);
					cell160.setCellValue(new HSSFRichTextString(payer.toString()));

					HSSFCell cell161 = row13.createCell(7);
					cell161.setCellValue(new HSSFRichTextString(billType.toString()));

					HSSFCell cell162 = row13.createCell(8);
					cell162.setCellValue(new HSSFRichTextString(billAmount.toString()));

					HSSFCell cell163 = row13.createCell(9);
					cell163.setCellValue(new HSSFRichTextString(discount.toString()));

					HSSFCell cell164 = row13.createCell(10);
					cell164.setCellValue(new HSSFRichTextString(refundAmount.toString()));

					HSSFCell cell165 = row13.createCell(11);
					cell165.setCellValue(new HSSFRichTextString(netAmount.toString()));

					HSSFCell cell166 = row13.createCell(12);
					cell166.setCellValue(new HSSFRichTextString(paidAmount.toString()));

					HSSFCell cell167 = row13.createCell(13);
					cell167.setCellValue(new HSSFRichTextString(outStandingAmount.toString()));

					HSSFCell cell168 = row13.createCell(14);
					cell168.setCellValue(new HSSFRichTextString(patientContribution.toString()));

					HSSFCell cell169 = row13.createCell(15);
					cell169.setCellValue(new HSSFRichTextString(payerContribution.toString()));

				}

				HSSFCellStyle style22 = workbook2.createCellStyle();
				Font fon22t = workbook2.createFont();
				fon22t.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style22.setFont(font);
				style22.setWrapText(false);

				HSSFCellStyle cellStyle22 = workbook2.createCellStyle();
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBottomBorderColor(IndexedColors.BLACK.getIndex());

				HSSFFont hSSFFont22 = workbook2.createFont();
				hSSFFont22.setFontName(HSSFFont.FONT_ARIAL);
				
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle22.setFont(hSSFFont2);
				cellStyle22.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				
				
				cellStyle22.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFRow row35 = sheet1.createRow(lastRow + 1);
				
				row35.setRowStyle(cellStyle2);

				HSSFCell cell158 = row35.createCell(8);
				cell158.setCellValue(new HSSFRichTextString(String.valueOf(df.format(BillAmount))));
				cell158.setCellStyle(cellStyle2);

				HSSFCell cell159 = row35.createCell(9);
				cell159.setCellValue(new HSSFRichTextString(String.valueOf(df.format(Discount))));
				cell159.setCellStyle(cellStyle2);

				HSSFCell cell160 = row35.createCell(10);
				cell160.setCellValue(new HSSFRichTextString(String.valueOf(df.format(RefundAmount))));
				cell160.setCellStyle(cellStyle2);

				HSSFCell cell161 = row35.createCell(11);
				cell161.setCellValue(new HSSFRichTextString(String.valueOf(df.format(NetAmount))));
				cell161.setCellStyle(cellStyle2);

				HSSFCell cell162 = row35.createCell(12);
				cell162.setCellValue(new HSSFRichTextString(String.valueOf(df.format(PaidAmount))));
				cell162.setCellStyle(cellStyle2);

				HSSFCell cell163 = row35.createCell(13);
				cell163.setCellValue(new HSSFRichTextString(String.valueOf(df.format(OutStandingAmount))));
				cell163.setCellStyle(cellStyle2);

				HSSFCell cell164 = row35.createCell(14);
				cell164.setCellValue(new HSSFRichTextString(String.valueOf(df.format(PatientContribution))));
				cell164.setCellStyle(cellStyle2);

				HSSFCell cell165 = row35.createCell(15);
				cell165.setCellValue(new HSSFRichTextString(String.valueOf(df.format(PayerContribution))));
				cell165.setCellStyle(cellStyle2);
				
			} catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return workbook2;

		}

		public Workbook generateDiscountCancelRefundReportExcel(ArrayList list,HttpServletRequest request) {
			try {
				

				String patientId 							= "";
				String patientName 							= "";
				String age 									= "";
				String encounterId 							= "";
				String type 								= "";
				String amount 								= "";
				String generatedDate 						= "";
				String generatedBy 							= "";

				DecimalFormat df 							= new DecimalFormat("#0.00");

				double Amount 								= 0.00;

				String fromDate1 							= "";
				String toDate1 								= "";
				
				if (request.getParameter("fromDate") != null) {
					fromDate1 = request.getParameter("fromDate");
				}
				if (request.getParameter("toDate") != null) {
					toDate1 = request.getParameter("toDate");
				}
				String header 								= "Discount Cancel Refund Report";

				HSSFSheet sheet1 = workbook2.createSheet("generateDiscountCancelRefundReportExcel");
				
				sheet1.setColumnWidth(1, 3000);
				sheet1.setColumnWidth(2, 5000);
				sheet1.setColumnWidth(3, 5000);
				sheet1.setColumnWidth(4, 5000);
				sheet1.setColumnWidth(5, 5000);
				sheet1.setColumnWidth(6, 5000);
				sheet1.setColumnWidth(7, 5000);
				sheet1.setColumnWidth(8, 5000);
				sheet1.setColumnWidth(9, 5000);

				HSSFRow row1 = sheet1.createRow(1);
				HSSFCell cell1 = row1.createCell(4);
				cell1.setCellValue(new HSSFRichTextString(header));
				HSSFCellStyle cellStyle = workbook2.createCellStyle();
				HSSFFont hSSFFont = workbook2.createFont();
				hSSFFont.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont.setColor(HSSFColor.BLACK.index);
				cellStyle.setFont(hSSFFont);
				cell1.setCellStyle(cellStyle);
				// Style for row12
				HSSFCellStyle cellStyle2 = workbook2.createCellStyle();
				cellStyle2.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setBottomBorderColor(IndexedColors.BLACK.getIndex());//
				HSSFFont hSSFFont2 = workbook2.createFont();
				hSSFFont2.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont2.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle2.setFont(hSSFFont2);
				cellStyle2.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFCellStyle style = workbook2.createCellStyle();
				Font font = workbook2.createFont();
				font.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style.setFont(font);

				HSSFRow row2 = sheet1.createRow(2);
				row2.setHeightInPoints(40);

				row2.setRowStyle(cellStyle2);
				HSSFCell cell10 = row2.createCell(3);
				cell10.setCellValue(new HSSFRichTextString("From Date"));
				cell10.setCellStyle(cellStyle2);

				HSSFCell cell11 = row2.createCell(4);
				cell11.setCellValue(new HSSFRichTextString(fromDate1.toString()));
				cell11.setCellStyle(cellStyle2);

				HSSFCell cell12 = row2.createCell(5);
				cell12.setCellValue(new HSSFRichTextString("To Date"));
				cell12.setCellStyle(cellStyle2);

				HSSFCell cell13 = row2.createCell(6);
				cell13.setCellValue(new HSSFRichTextString(toDate1.toString()));
				cell13.setCellStyle(cellStyle2);

				HSSFRow row3 = sheet1.createRow(3);
				row3.setHeightInPoints(30);
				row3.setRowStyle(cellStyle2);

				HSSFCell cell20 = row3.createCell(0);
				cell20.setCellValue(new HSSFRichTextString("S.No"));
				cell20.setCellStyle(cellStyle2);

				HSSFCell cell21 = row3.createCell(1);
				cell21.setCellValue(new HSSFRichTextString("Patient ID"));
				cell21.setCellStyle(cellStyle2);

				HSSFCell cell22 = row3.createCell(2);
				cell22.setCellValue(new HSSFRichTextString("Patient Name"));
				cell22.setCellStyle(cellStyle2);

				HSSFCell cell23 = row3.createCell(3);
				cell23.setCellValue(new HSSFRichTextString("Age"));
				cell23.setCellStyle(cellStyle2);

				HSSFCell cell24 = row3.createCell(4);
				cell24.setCellValue(new HSSFRichTextString("Encounter ID"));
				cell24.setCellStyle(cellStyle2);

				HSSFCell cell25 = row3.createCell(5);
				cell25.setCellValue(new HSSFRichTextString("Type"));
				cell25.setCellStyle(cellStyle2);

				HSSFCell cell26 = row3.createCell(6);
				cell26.setCellValue(new HSSFRichTextString("Amount"));
				cell26.setCellStyle(cellStyle2);

				HSSFCell cell27 = row3.createCell(7);
				cell27.setCellValue(new HSSFRichTextString("Generated Date"));
				cell27.setCellStyle(cellStyle2);

				HSSFCell cell28 = row3.createCell(8);
				cell28.setCellValue(new HSSFRichTextString("Generated By"));
				cell28.setCellStyle(cellStyle2);

				HSSFCellStyle styleBed = workbook2.createCellStyle();
				HSSFFont styleBedFont = workbook2.createFont();
				styleBedFont.setFontName(HSSFFont.FONT_ARIAL);
				styleBedFont.setFontHeightInPoints((short) 12);
				styleBedFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				styleBedFont.setColor(HSSFColor.BLACK.index);
				styleBed.setFont(styleBedFont);

				int lastRow = sheet1.getLastRowNum() + 1;
				Integer sNo = 0;
				
				if (list != null && list.size() > 0) {
						
					for (int i = 0; i < list.size(); i++) {
						sNo = sNo + 1;
						SalesReportVO vo = (SalesReportVO) list.get(i);
						if (vo.getPatientId() != null && !vo.getPatientId().equals("")) {
							patientId = vo.getPatientId();
						} else {
							patientId = "";
						}
						if (vo.getPatientName() != null	&& !vo.getPatientName().equals("")) {
								patientName = vo.getPatientName();
						} else {
							patientName = "";
						}
						if (vo.getAge() != null && !vo.getAge().equals("")) {
							age = vo.getAge();
						} else {
							age = "";
						}
						if (vo.getEpisodeId() != null && !vo.getEpisodeId().equals("")) {
							encounterId = vo.getEpisodeId();
						} else {
							encounterId = "";
						}
						if (vo.getType() != null && !vo.getType().equals("")) {
							type = vo.getType();
						} else {
							type = "";
						}
						if (vo.getAmount() != null) {
							amount = df.format(vo.getAmount());
						} else {
							amount = "0.00";
						}
						if (vo.getGeneratedDate() != null && !vo.getGeneratedDate().equals("")) {
							generatedDate = vo.getGeneratedDate();
						} else {
							generatedDate = "";
						}
						if (vo.getGeneratedBy() != null && !vo.getGeneratedBy().equals("")) {
							generatedBy = vo.getGeneratedBy();
						} else {
							generatedBy = "";
						}
						if (amount != null && !amount.equals("")) {
							Amount = Double.parseDouble(amount) + Amount;
						}
						HSSFRow row13 = sheet1.createRow(lastRow++);
						row13.setHeightInPoints(30);
						
						HSSFCell cell154 = row13.createCell(0);
						cell154.setCellValue(new HSSFRichTextString(sNo.toString()));

						HSSFCell cell155 = row13.createCell(1);
						cell155.setCellValue(new HSSFRichTextString(patientId.toString()));
						

						HSSFCell cell156 = row13.createCell(2);
						cell156.setCellValue(new HSSFRichTextString(patientName.toString()));

						HSSFCell cell157 = row13.createCell(3);
						cell157.setCellValue(new HSSFRichTextString(age.toString()));

						HSSFCell cell158 = row13.createCell(4);
						cell158.setCellValue(new HSSFRichTextString(encounterId.toString()));

						HSSFCell cell159 = row13.createCell(5);
						cell159.setCellValue(new HSSFRichTextString(type.toString()));

						HSSFCell cell160 = row13.createCell(6);
						cell160.setCellValue(new HSSFRichTextString(amount.toString()));

						HSSFCell cell161 = row13.createCell(7);
						cell161.setCellValue(new HSSFRichTextString(generatedDate.toString()));

						HSSFCell cell162 = row13.createCell(8);
						cell162.setCellValue(new HSSFRichTextString(generatedBy.toString()));
					    }
				        } else {

					HSSFRow row4 = sheet1.createRow(4);
					row4.setHeightInPoints(30);
					row4.setRowStyle(cellStyle2);

					HSSFCell cell201 = row4.createCell(0);
					cell201.setCellValue(new HSSFRichTextString("No Data Available"));
					cell201.setCellStyle(cellStyle2);
				}
				HSSFCellStyle style22 = workbook2.createCellStyle();
				Font fon22t = workbook2.createFont();
				fon22t.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style22.setFont(font);
				style22.setWrapText(false);

				HSSFCellStyle cellStyle22 = workbook2.createCellStyle();
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBottomBorderColor(IndexedColors.BLACK.getIndex());

				HSSFFont hSSFFont22 = workbook2.createFont();
				hSSFFont22.setFontName(HSSFFont.FONT_ARIAL);
				
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle22.setFont(hSSFFont2);
				cellStyle22.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				
				
				cellStyle22.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFRow row35 = sheet1.createRow(lastRow + 1);
				
				row35.setRowStyle(cellStyle2);

				HSSFCell cell157 = row35.createCell(5);
				cell157.setCellValue(new HSSFRichTextString("Total"));
				cell157.setCellStyle(cellStyle2);

				HSSFCell cell158 = row35.createCell(6);
				cell158.setCellValue(new HSSFRichTextString(String.valueOf(df.format(Amount))));
				cell158.setCellStyle(cellStyle2);

		} catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return workbook2;
	}

		public Workbook generatePaymentModeDetailsReportExcel(ArrayList list, HttpServletRequest request) {
			try {
				

				String patientId                         = "";
				String patientName                       = "";
				String encounterId                       = "";
				String recieptId                         = "";
				String paymentType                       = "";
				String amount                            = "";
				String batchNo                           = "";
				String paymentModeDesc                   = "";
				String bank                              = "";
				String cardHolderName                    = "";
				String cardNo                            = "";
				String cardType                          = "";
				String approvalNo                        = "";
				String tidNo                             = "";
				String remarks                           = "";
				String eftRef                            = "";
				
				String fromDate1                         = "";
				String toDate1                           = "";
				
				if (request.getParameter("fromDate") != null) {
					fromDate1 = request.getParameter("fromDate");
				}
				if (request.getParameter("toDate") != null) {
					toDate1 = request.getParameter("toDate");
				}
				String header                             = "Payment Mode Details Report";

				HSSFSheet sheet1 = workbook2.createSheet("generatePaymentModeDetailsReportExcel");
				
				sheet1.setColumnWidth(1,  3000);
				sheet1.setColumnWidth(2,  5000);
				sheet1.setColumnWidth(3,  5000);
				sheet1.setColumnWidth(4,  5000);
				sheet1.setColumnWidth(5,  5000);
				sheet1.setColumnWidth(6,  5000);
				sheet1.setColumnWidth(7,  5000);
				sheet1.setColumnWidth(8,  5000);
				sheet1.setColumnWidth(9,  5000);
				sheet1.setColumnWidth(10, 5000);
				sheet1.setColumnWidth(11, 5000);
				sheet1.setColumnWidth(12, 5000);
				sheet1.setColumnWidth(13, 5000);
				sheet1.setColumnWidth(14, 5000);
				sheet1.setColumnWidth(15, 5000);
				sheet1.setColumnWidth(16, 5000);
				sheet1.setColumnWidth(17, 5000);
				

				HSSFRow row1 = sheet1.createRow(1);
				HSSFCell cell1 = row1.createCell(4);
				cell1.setCellValue(new HSSFRichTextString(header));
				HSSFCellStyle cellStyle = workbook2.createCellStyle();
				HSSFFont hSSFFont = workbook2.createFont();
				hSSFFont.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont.setColor(HSSFColor.BLACK.index);
				cellStyle.setFont(hSSFFont);
				cell1.setCellStyle(cellStyle);
				// Style for row12
				HSSFCellStyle cellStyle2 = workbook2.createCellStyle();
				cellStyle2.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setBottomBorderColor(IndexedColors.BLACK.getIndex());//
				HSSFFont hSSFFont2 = workbook2.createFont();
				hSSFFont2.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont2.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle2.setFont(hSSFFont2);
				cellStyle2.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFCellStyle style = workbook2.createCellStyle();
				Font font = workbook2.createFont();
				font.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style.setFont(font);

				HSSFRow row2 = sheet1.createRow(2);
				row2.setHeightInPoints(40);

				row2.setRowStyle(cellStyle2);
				HSSFCell cell10 = row2.createCell(3);
				cell10.setCellValue(new HSSFRichTextString("From Date"));
				cell10.setCellStyle(cellStyle2);

				HSSFCell cell11 = row2.createCell(4);
				cell11.setCellValue(new HSSFRichTextString(fromDate1.toString()));
				cell11.setCellStyle(cellStyle2);

				HSSFCell cell12 = row2.createCell(5);
				cell12.setCellValue(new HSSFRichTextString("To Date"));
				cell12.setCellStyle(cellStyle2);

				HSSFCell cell13 = row2.createCell(6);
				cell13.setCellValue(new HSSFRichTextString(toDate1.toString()));
				cell13.setCellStyle(cellStyle2);

				HSSFRow row3 = sheet1.createRow(3);
				row3.setHeightInPoints(30);
				row3.setRowStyle(cellStyle2);

				HSSFCell cell20 = row3.createCell(0);
				cell20.setCellValue(new HSSFRichTextString("S.No"));
				cell20.setCellStyle(cellStyle2);

				HSSFCell cell21 = row3.createCell(1);
				cell21.setCellValue(new HSSFRichTextString("Patient Id"));
				cell21.setCellStyle(cellStyle2);

				HSSFCell cell22 = row3.createCell(2);
				cell22.setCellValue(new HSSFRichTextString("Patient Name"));
				cell22.setCellStyle(cellStyle2);

				HSSFCell cell23 = row3.createCell(3);
				cell23.setCellValue(new HSSFRichTextString("Encounter Id"));
				cell23.setCellStyle(cellStyle2);

				HSSFCell cell24 = row3.createCell(4);
				cell24.setCellValue(new HSSFRichTextString("Reciept Id"));
				cell24.setCellStyle(cellStyle2);

				HSSFCell cell25 = row3.createCell(5);
				cell25.setCellValue(new HSSFRichTextString("Payment Type"));
				cell25.setCellStyle(cellStyle2);

				HSSFCell cell26 = row3.createCell(6);
				cell26.setCellValue(new HSSFRichTextString("Amount"));
				cell26.setCellStyle(cellStyle2);

				HSSFCell cell27 = row3.createCell(7);
				cell27.setCellValue(new HSSFRichTextString("Batch No"));
				cell27.setCellStyle(cellStyle2);

				HSSFCell cell28 = row3.createCell(8);
				cell28.setCellValue(new HSSFRichTextString("Payment Mode Desc"));
				cell28.setCellStyle(cellStyle2);
				
				HSSFCell cell29 = row3.createCell(9);
				cell29.setCellValue(new HSSFRichTextString("Bank"));
				cell29.setCellStyle(cellStyle2);
				
				HSSFCell cell30 = row3.createCell(10);
				cell30.setCellValue(new HSSFRichTextString("Card Holder Name"));
				cell30.setCellStyle(cellStyle2);
				
				HSSFCell cell31= row3.createCell(11);
				cell31.setCellValue(new HSSFRichTextString("Card No"));
				cell31.setCellStyle(cellStyle2);
				
				HSSFCell cell32 = row3.createCell(12);
				cell32.setCellValue(new HSSFRichTextString("Card Type"));
				cell32.setCellStyle(cellStyle2);
				
				HSSFCell cell33 = row3.createCell(13);
				cell33.setCellValue(new HSSFRichTextString("Approval No"));
				cell33.setCellStyle(cellStyle2);
				
				HSSFCell cell34 = row3.createCell(14);
				cell34.setCellValue(new HSSFRichTextString("TID No"));
				cell34.setCellStyle(cellStyle2);
				
				HSSFCell cell35= row3.createCell(15);
				cell35.setCellValue(new HSSFRichTextString("Remarks"));
				cell35.setCellStyle(cellStyle2);
				
				HSSFCell cell36 = row3.createCell(16);
				cell36.setCellValue(new HSSFRichTextString("EFT REF"));
				cell36.setCellStyle(cellStyle2);

				HSSFCellStyle styleBed = workbook2.createCellStyle();
				HSSFFont styleBedFont = workbook2.createFont();
				styleBedFont.setFontName(HSSFFont.FONT_ARIAL);
				styleBedFont.setFontHeightInPoints((short) 12);
				styleBedFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				styleBedFont.setColor(HSSFColor.BLACK.index);
				styleBed.setFont(styleBedFont);

				int lastRow = sheet1.getLastRowNum() + 1;
				Integer sNo = 0;

				Iterator itr = list.iterator();

				if (list != null && list.size() > 0) {

					
					while (itr.hasNext()) {
						sNo = sNo + 1;
						Object obj[] = (Object[]) itr.next();
						
						if(obj!=null){

							if(obj.length>0 && obj[0]!=null){
							     patientId = obj [0].toString();
						    }else{
							     patientId = "";
						    }
							if(obj.length>1 && obj[1]!=null){
								 patientName = obj [1].toString();
							}else{
								 patientName = "";
							}
							if(obj.length>2 && obj[2]!=null){
								 encounterId = obj [2].toString();
							}else{
								 encounterId = "";
							}
							if(obj.length>3 && obj[3]!=null){
								 recieptId = obj [3].toString();
							}else{
								 recieptId = "";
							}
							if(obj.length>4 && obj[4]!=null){
								 paymentType = obj [4].toString();
							}else{
								 paymentType = "";
							}
							if(obj.length>5 && obj[5]!=null){
								 amount = obj [5].toString();
							}else{
								 amount = "";
							}
							if(obj.length>6 && obj[6]!=null){
								 batchNo = obj [6].toString();
							}else{
								 batchNo = "";
							}
							if(obj.length>7 && obj[7]!=null){
								 paymentModeDesc = obj [7].toString();
							}else{
								 paymentModeDesc = "";
							}
							if(obj.length>8 && obj[8]!=null){
								 bank = obj [8].toString();
							}else{
								 bank = "";
							}
							if(obj.length>9 && obj[9]!=null){
								 cardHolderName = obj [9].toString();
							}else{
								 cardHolderName = "";
							}
							if(obj.length>10 && obj[10]!=null){
								 cardNo = obj [10].toString();
							}else{
								 cardNo = "";
							}
							if(obj.length>11 && obj[11]!=null){
								 cardType = obj [11].toString();
							}else{
								 cardType = "";
							}
							if(obj.length>12 && obj[12]!=null){
								 approvalNo = obj [12].toString();
							}else{
								 approvalNo = "";
							}
							if(obj.length>13 && obj[13]!=null){
								 tidNo = obj [13].toString();
							}else{
								 tidNo = "";
							}
							if(obj.length>14 && obj[14]!=null){
								 remarks = obj [14].toString();
							}else{
								 remarks = "";
							}
							if(obj.length>15 && obj[15]!=null){
								 eftRef = obj [15].toString();
							}else{
								 eftRef = "";
							}
						    }
						HSSFRow row13 = sheet1.createRow(lastRow++);
						row13.setHeightInPoints(30);
						
						HSSFCell cell154 = row13.createCell(0);
						cell154.setCellValue(new HSSFRichTextString(sNo.toString()));
						
						HSSFCell cell155 = row13.createCell(1);
						cell155.setCellValue(new HSSFRichTextString(patientId.toString()));
						

						HSSFCell cell156 = row13.createCell(2);
						cell156.setCellValue(new HSSFRichTextString(patientName.toString()));

						HSSFCell cell157 = row13.createCell(3);
						cell157.setCellValue(new HSSFRichTextString(encounterId.toString()));

						HSSFCell cell158 = row13.createCell(4);
						cell158.setCellValue(new HSSFRichTextString(recieptId.toString()));

						HSSFCell cell159 = row13.createCell(5);
						cell159.setCellValue(new HSSFRichTextString(paymentType.toString()));

						HSSFCell cell160 = row13.createCell(6);
						cell160.setCellValue(new HSSFRichTextString(amount.toString()));

						HSSFCell cell161 = row13.createCell(7);
						cell161.setCellValue(new HSSFRichTextString(batchNo.toString()));

						HSSFCell cell162 = row13.createCell(8);
						cell162.setCellValue(new HSSFRichTextString(paymentModeDesc.toString()));
						
						HSSFCell cell163 = row13.createCell(9);
						cell163.setCellValue(new HSSFRichTextString(bank.toString()));
						
						HSSFCell cell164 = row13.createCell(10);
						cell164.setCellValue(new HSSFRichTextString(cardHolderName.toString()));
						
						HSSFCell cell165 = row13.createCell(11);
						cell165.setCellValue(new HSSFRichTextString(cardNo.toString()));
						
						HSSFCell cell166 = row13.createCell(12);
						cell166.setCellValue(new HSSFRichTextString(cardType.toString()));
						
						HSSFCell cell167 = row13.createCell(13);
						cell167.setCellValue(new HSSFRichTextString(approvalNo.toString()));
						
						HSSFCell cell168 = row13.createCell(14);
						cell168.setCellValue(new HSSFRichTextString(tidNo.toString()));
						
						HSSFCell cell169 = row13.createCell(15);
						cell169.setCellValue(new HSSFRichTextString(remarks.toString()));
						
						HSSFCell cell170 = row13.createCell(16);
						cell170.setCellValue(new HSSFRichTextString(eftRef.toString()));

					}
				    } else {

					HSSFRow row4 = sheet1.createRow(4);
					row4.setHeightInPoints(30);
					row4.setRowStyle(cellStyle2);

					HSSFCell cell201 = row4.createCell(0);
					cell201.setCellValue(new HSSFRichTextString("No Data Available"));
					cell201.setCellStyle(cellStyle2);
				}
				HSSFCellStyle style22 = workbook2.createCellStyle();
				Font fon22t = workbook2.createFont();
				fon22t.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style22.setFont(font);
				style22.setWrapText(false);

				HSSFCellStyle cellStyle22 = workbook2.createCellStyle();
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBottomBorderColor(IndexedColors.BLACK.getIndex());

				HSSFFont hSSFFont22 = workbook2.createFont();
				hSSFFont22.setFontName(HSSFFont.FONT_ARIAL);
				
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle22.setFont(hSSFFont2);
				cellStyle22.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				
				
				cellStyle22.setTopBorderColor(IndexedColors.BLACK.getIndex());

			} catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return workbook2;
		   }

		public Workbook generateSalesReportExcel(ArrayList list,HttpServletRequest request) {
			try {
				String patientId                         = "";
				String patientName                       = "";
				String encounterId                       = "";
				String invNo                             = "";
				String invoiceDate                       = "";
				String deptName                          = "";
				String serviceName                       = "";
				String doctorName                        = "";
				String doctorId                          = "";
				String billAmount                        = "";
				
				double BillAmount                        = 0.00;
				DecimalFormat df     	                 = 	new DecimalFormat("#0.00");
				String fromDate1                         = "";
				String toDate1                           = "";
				
				if (request.getParameter("fromDate") != null) {
					fromDate1 = request.getParameter("fromDate");
				}
				if (request.getParameter("toDate") != null) {
					toDate1 = request.getParameter("toDate");
				}
				String header                            = "Sales Report";

				HSSFSheet sheet1 = workbook2.createSheet("generateSalesReportExcel");
				sheet1.setColumnWidth(1, 3000);
				sheet1.setColumnWidth(2, 5000);
				sheet1.setColumnWidth(3, 5000);
				sheet1.setColumnWidth(4, 5000);
				sheet1.setColumnWidth(5, 5000);
				sheet1.setColumnWidth(6, 5000);
				sheet1.setColumnWidth(7, 5000);
				sheet1.setColumnWidth(8, 5000);
				sheet1.setColumnWidth(9, 5000);
				sheet1.setColumnWidth(10,5000);
				sheet1.setColumnWidth(11,5000);
				
				
				HSSFRow row1 = sheet1.createRow(1);
				HSSFCell cell1 = row1.createCell(4);
				cell1.setCellValue(new HSSFRichTextString(header));
				HSSFCellStyle cellStyle = workbook2.createCellStyle();
				HSSFFont hSSFFont = workbook2.createFont();
				hSSFFont.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont.setColor(HSSFColor.BLACK.index);
				cellStyle.setFont(hSSFFont);
				cell1.setCellStyle(cellStyle);
				// Style for row12
				HSSFCellStyle cellStyle2 = workbook2.createCellStyle();
				cellStyle2.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setBottomBorderColor(IndexedColors.BLACK.getIndex());//
				HSSFFont hSSFFont2 = workbook2.createFont();
				hSSFFont2.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont2.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle2.setFont(hSSFFont2);
				cellStyle2.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFCellStyle style = workbook2.createCellStyle();
				Font font = workbook2.createFont();
				font.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style.setFont(font);

				HSSFRow row2 = sheet1.createRow(2);
				row2.setHeightInPoints(40);

				row2.setRowStyle(cellStyle2);
				HSSFCell cell10 = row2.createCell(3);
				cell10.setCellValue(new HSSFRichTextString("From Date"));
				cell10.setCellStyle(cellStyle2);

				HSSFCell cell11 = row2.createCell(4);
				cell11.setCellValue(new HSSFRichTextString(fromDate1.toString()));
				cell11.setCellStyle(cellStyle2);

				HSSFCell cell12 = row2.createCell(5);
				cell12.setCellValue(new HSSFRichTextString("To Date"));
				cell12.setCellStyle(cellStyle2);

				HSSFCell cell13 = row2.createCell(6);
				cell13.setCellValue(new HSSFRichTextString(toDate1.toString()));
				cell13.setCellStyle(cellStyle2);

				HSSFRow row3 = sheet1.createRow(3);
				row3.setHeightInPoints(30);
				row3.setRowStyle(cellStyle2);

				HSSFCell cell20 = row3.createCell(0);
				cell20.setCellValue(new HSSFRichTextString("S.No"));
				cell20.setCellStyle(cellStyle2);

				HSSFCell cell21 = row3.createCell(1);
				cell21.setCellValue(new HSSFRichTextString("Patient Id"));
				cell21.setCellStyle(cellStyle2);

				HSSFCell cell22 = row3.createCell(2);
				cell22.setCellValue(new HSSFRichTextString("Patient Name"));
				cell22.setCellStyle(cellStyle2);

				HSSFCell cell23 = row3.createCell(3);
				cell23.setCellValue(new HSSFRichTextString("Encounter Id"));
				cell23.setCellStyle(cellStyle2);

				HSSFCell cell24 = row3.createCell(4);
				cell24.setCellValue(new HSSFRichTextString("Inv No"));
				cell24.setCellStyle(cellStyle2);

				HSSFCell cell25 = row3.createCell(5);
				cell25.setCellValue(new HSSFRichTextString("Invoice Date"));
				cell25.setCellStyle(cellStyle2);

				HSSFCell cell26 = row3.createCell(6);
				cell26.setCellValue(new HSSFRichTextString("Dept Name"));
				cell26.setCellStyle(cellStyle2);

				HSSFCell cell27 = row3.createCell(7);
				cell27.setCellValue(new HSSFRichTextString("Service Name"));
				cell27.setCellStyle(cellStyle2);

				HSSFCell cell28 = row3.createCell(8);
				cell28.setCellValue(new HSSFRichTextString("Doctor Name"));
				cell28.setCellStyle(cellStyle2);
				
				HSSFCell cell29 = row3.createCell(9);
				cell29.setCellValue(new HSSFRichTextString("Doctor Id"));
				cell29.setCellStyle(cellStyle2);
				
				HSSFCell cell30 = row3.createCell(10);
				cell30.setCellValue(new HSSFRichTextString("Bill Amount( Rs.)"));
				cell30.setCellStyle(cellStyle2);
				
				HSSFCellStyle styleBed = workbook2.createCellStyle();
				HSSFFont styleBedFont = workbook2.createFont();
				styleBedFont.setFontName(HSSFFont.FONT_ARIAL);
				styleBedFont.setFontHeightInPoints((short) 12);
				styleBedFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				styleBedFont.setColor(HSSFColor.BLACK.index);
				styleBed.setFont(styleBedFont);

				int lastRow = sheet1.getLastRowNum() + 1;
				if( list!=null && list.size()>0){
					Integer sNo = 0;
				
					for(int i=0;i<list.size();i++){
						sNo = sNo + 1;
						SalesReportVO	bean	=	(SalesReportVO)list.get(i);	
						
							if(bean.getPatientId()!=null){
							       patientId=bean.getPatientId();
						    }else{
							       patientId="";
						    }
							if(bean.getPatientName()!=null){
							       patientName=bean.getPatientName();
						    }else{
								   patientName = "";
							}
							if(bean.getEpisodeId()!=null ){
							       encounterId=bean.getEpisodeId();
						    }else{
								   encounterId = "";
							}
							if(bean.getInvoiceNo()!=null){
							       invNo=bean.getInvoiceNo();
						    }else{
								   invNo = "";
							}
							if(bean.getGeneratedDate()!=null){
							       invoiceDate=bean.getGeneratedDate();
						    }else{
								   invoiceDate = "";
							}
							if(bean.getSpecialityName()!=null ){
							       deptName=bean.getSpecialityName();
					        }else{
								   deptName = "";
							}
							if(bean.getServiceName()!=null){
							       serviceName=bean.getServiceName();
						    }else{
								   serviceName = "";
							}
							if(bean.getDoctorName()!=null){
							       doctorName=bean.getDoctorName();
					        }else{
								   doctorName = "";
							}
							if(bean.getDoctorId()!=null){
							       doctorId=bean.getDoctorId();
						    }else{
								   doctorId = "";
							}
							if(bean.getAmount()!=null){	
							       billAmount=df.format(bean.getAmount());
					        }else{
								   billAmount = "";
							}
							if (billAmount != null && !billAmount.equals("")) {
								BillAmount = Double.parseDouble(billAmount)+ BillAmount;
							}
						HSSFRow row13 = sheet1.createRow(lastRow++);
						row13.setHeightInPoints(30);
						
						HSSFCell cell154 = row13.createCell(0);
						cell154.setCellValue(new HSSFRichTextString(sNo.toString()));
						
						HSSFCell cell155 = row13.createCell(1);
						cell155.setCellValue(new HSSFRichTextString(patientId.toString()));
						

						HSSFCell cell156 = row13.createCell(2);
						cell156.setCellValue(new HSSFRichTextString(patientName.toString()));

						HSSFCell cell157 = row13.createCell(3);
						cell157.setCellValue(new HSSFRichTextString(encounterId.toString()));

						HSSFCell cell158 = row13.createCell(4);
						cell158.setCellValue(new HSSFRichTextString(invNo.toString()));

						HSSFCell cell159 = row13.createCell(5);
						cell159.setCellValue(new HSSFRichTextString(invoiceDate.toString()));

						HSSFCell cell160 = row13.createCell(6);
						cell160.setCellValue(new HSSFRichTextString(deptName.toString()));

						HSSFCell cell161 = row13.createCell(7);
						cell161.setCellValue(new HSSFRichTextString(serviceName.toString()));

						HSSFCell cell162 = row13.createCell(8);
						cell162.setCellValue(new HSSFRichTextString(doctorName.toString()));
						
						HSSFCell cell163 = row13.createCell(9);
						cell163.setCellValue(new HSSFRichTextString(doctorId.toString()));
						
						HSSFCell cell164 = row13.createCell(10);
						cell164.setCellValue(new HSSFRichTextString(billAmount.toString()));
						
					}
				    } else {

					HSSFRow row4 = sheet1.createRow(4);
					row4.setHeightInPoints(30);
					row4.setRowStyle(cellStyle2);

					HSSFCell cell201 = row4.createCell(0);
					cell201.setCellValue(new HSSFRichTextString("No Data Available"));
					cell201.setCellStyle(cellStyle2);
				}
		
				HSSFCellStyle style22 = workbook2.createCellStyle();
				Font fon22t = workbook2.createFont();
				fon22t.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style22.setFont(font);
				style22.setWrapText(false);

				HSSFCellStyle cellStyle22 = workbook2.createCellStyle();
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBottomBorderColor(IndexedColors.BLACK.getIndex());

				HSSFFont hSSFFont22 = workbook2.createFont();
				hSSFFont22.setFontName(HSSFFont.FONT_ARIAL);
				
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle22.setFont(hSSFFont2);
				cellStyle22.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				
				
				cellStyle22.setTopBorderColor(IndexedColors.BLACK.getIndex());
				
				HSSFRow row35 = sheet1.createRow(lastRow + 1);
				
				row35.setRowStyle(cellStyle2);

				HSSFCell cell157 = row35.createCell(9);
				cell157.setCellValue(new HSSFRichTextString(String.valueOf("Grand Total")));
				cell157.setCellStyle(cellStyle22);

				HSSFCell cell158 = row35.createCell(10);
				cell158.setCellValue(new HSSFRichTextString(String.valueOf(BillAmount)));
				cell158.setCellStyle(cellStyle2);
	 

			} catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return workbook2;

		}

		public Workbook generateIPDischargeReportExcel(ArrayList list,HttpServletRequest request) {
			try {
				

				String patientId                         = "";
				String patientName                       = "";
				String encounterId                       = "";
				String admissionDate                     = "";
				String dischargeDate                     = "";
				String payer                             = "";
				String billNo                            = "";
				String totalBillAmount                   = "";
				String paidAmount                        = "";
				String discount                          = "";
				String refund                            = "";
				String balance                           = "";
				String patientContribution               = "";
				String payerContribution                 = "";
				String userName                          = "";
				
				double TotalBillAmount                   = 0.00;
				double PaidAmount                        = 0.00;
				double Discount                          = 0.00;
				double Refund                            = 0.00;
				double Balance                           = 0.00;
				double PatientContribution               = 0.00;
				double PayerContribution                 = 0.00;
				DecimalFormat df     	                 = 	new DecimalFormat("#0.00");
				String fromDate1                         = "";
				String toDate1                           = "";
			
				if (request.getParameter("fromDate") != null) {
					fromDate1 = request.getParameter("fromDate");
				}
				if (request.getParameter("toDate") != null) {
					toDate1 = request.getParameter("toDate");
				}
				String header                              = "IP Discharge Report";

				HSSFSheet sheet1 = workbook2.createSheet("generateIPDischargeReportExcel");
				
				sheet1.setColumnWidth(1, 3000);
				sheet1.setColumnWidth(2, 5000);
				sheet1.setColumnWidth(3, 5000);
				sheet1.setColumnWidth(4, 5000);
				sheet1.setColumnWidth(5, 5000);
				sheet1.setColumnWidth(6, 5000);
				sheet1.setColumnWidth(7, 5000);
				sheet1.setColumnWidth(8, 5000);
				sheet1.setColumnWidth(9, 5000);
				sheet1.setColumnWidth(10, 5000);
				sheet1.setColumnWidth(11, 5000);
				sheet1.setColumnWidth(12, 5000);
				sheet1.setColumnWidth(13, 5000);
				sheet1.setColumnWidth(14, 5000);
				sheet1.setColumnWidth(15, 5000);
				sheet1.setColumnWidth(16, 5000);
				
				HSSFRow row1 = sheet1.createRow(1);
				HSSFCell cell1 = row1.createCell(4);
				cell1.setCellValue(new HSSFRichTextString(header));
				HSSFCellStyle cellStyle = workbook2.createCellStyle();
				HSSFFont hSSFFont = workbook2.createFont();
				hSSFFont.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont.setColor(HSSFColor.BLACK.index);
				cellStyle.setFont(hSSFFont);
				cell1.setCellStyle(cellStyle);
				// Style for row12
				HSSFCellStyle cellStyle2 = workbook2.createCellStyle();
				cellStyle2.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setBottomBorderColor(IndexedColors.BLACK.getIndex());//
				HSSFFont hSSFFont2 = workbook2.createFont();
				hSSFFont2.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont2.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle2.setFont(hSSFFont2);
				cellStyle2.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFCellStyle style = workbook2.createCellStyle();
				Font font = workbook2.createFont();
				font.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style.setFont(font);

				HSSFRow row2 = sheet1.createRow(2);
				row2.setHeightInPoints(40);

				row2.setRowStyle(cellStyle2);
				HSSFCell cell10 = row2.createCell(3);
				cell10.setCellValue(new HSSFRichTextString("From Date"));
				cell10.setCellStyle(cellStyle2);

				HSSFCell cell11 = row2.createCell(4);
				cell11.setCellValue(new HSSFRichTextString(fromDate1.toString()));
				cell11.setCellStyle(cellStyle2);

				HSSFCell cell12 = row2.createCell(5);
				cell12.setCellValue(new HSSFRichTextString("To Date"));
				cell12.setCellStyle(cellStyle2);

				HSSFCell cell13 = row2.createCell(6);
				cell13.setCellValue(new HSSFRichTextString(toDate1.toString()));
				cell13.setCellStyle(cellStyle2);

				HSSFRow row3 = sheet1.createRow(3);
				row3.setHeightInPoints(30);
				row3.setRowStyle(cellStyle2);

				HSSFCell cell20 = row3.createCell(0);
				cell20.setCellValue(new HSSFRichTextString("S.No"));
				cell20.setCellStyle(cellStyle2);

				HSSFCell cell21 = row3.createCell(1);
				cell21.setCellValue(new HSSFRichTextString("Patient Id"));
				cell21.setCellStyle(cellStyle2);

				HSSFCell cell22 = row3.createCell(2);
				cell22.setCellValue(new HSSFRichTextString("Patient Name"));
				cell22.setCellStyle(cellStyle2);

				HSSFCell cell23 = row3.createCell(3);
				cell23.setCellValue(new HSSFRichTextString("Encounter Id"));
				cell23.setCellStyle(cellStyle2);

				HSSFCell cell24 = row3.createCell(4);
				cell24.setCellValue(new HSSFRichTextString("Admission Date"));
				cell24.setCellStyle(cellStyle2);

				HSSFCell cell25 = row3.createCell(5);
				cell25.setCellValue(new HSSFRichTextString("Discharge Date"));
				cell25.setCellStyle(cellStyle2);

				HSSFCell cell26 = row3.createCell(6);
				cell26.setCellValue(new HSSFRichTextString("Payer"));
				cell26.setCellStyle(cellStyle2);

				HSSFCell cell27 = row3.createCell(7);
				cell27.setCellValue(new HSSFRichTextString("Bill No"));
				cell27.setCellStyle(cellStyle2);

				HSSFCell cell28 = row3.createCell(8);
				cell28.setCellValue(new HSSFRichTextString("Total Bill Amount"));
				cell28.setCellStyle(cellStyle2);
				
				HSSFCell cell29 = row3.createCell(9);
				cell29.setCellValue(new HSSFRichTextString("Paid Amount"));
				cell29.setCellStyle(cellStyle2);
				
				HSSFCell cell30 = row3.createCell(10);
				cell30.setCellValue(new HSSFRichTextString("Discount"));
				cell30.setCellStyle(cellStyle2);
				
				HSSFCell cell31= row3.createCell(11);
				cell31.setCellValue(new HSSFRichTextString("Refund"));
				cell31.setCellStyle(cellStyle2);
				
				HSSFCell cell32 = row3.createCell(12);
				cell32.setCellValue(new HSSFRichTextString("Balance"));
				cell32.setCellStyle(cellStyle2);
				
				HSSFCell cell33 = row3.createCell(13);
				cell33.setCellValue(new HSSFRichTextString("Patient Contribution"));
				cell33.setCellStyle(cellStyle2);
				
				HSSFCell cell34= row3.createCell(14);
				cell34.setCellValue(new HSSFRichTextString("Payer Contribution"));
				cell34.setCellStyle(cellStyle2);
				
				HSSFCell cell35 = row3.createCell(15);
				cell35.setCellValue(new HSSFRichTextString("User Name"));
				cell35.setCellStyle(cellStyle2);
				
				HSSFCellStyle styleBed = workbook2.createCellStyle();
				HSSFFont styleBedFont = workbook2.createFont();
				styleBedFont.setFontName(HSSFFont.FONT_ARIAL);
				styleBedFont.setFontHeightInPoints((short) 12);
				styleBedFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				styleBedFont.setColor(HSSFColor.BLACK.index);
				styleBed.setFont(styleBedFont);

				int lastRow = sheet1.getLastRowNum() + 1;
				Integer sNo = 0;

				Iterator itr = list.iterator();

				if (list != null && list.size() > 0) {

					
					while (itr.hasNext()) {
						sNo = sNo + 1;
						Object obj[] = (Object[]) itr.next();

						if (obj.length > 0 && obj[0] != null) {
							patientId = obj[0].toString();
						}else{
							patientId ="";
						}
						if (obj.length > 1 && obj[1] != null) {
							patientName = obj[1].toString();
						}else{
							patientName ="";
						}
						if (obj.length > 2 && obj[2] != null) {
							encounterId = obj[2].toString();
						}else{
							encounterId ="";
						}
						if (obj.length > 3 && obj[3] != null) {
							admissionDate = obj[3].toString();
						}else{
							admissionDate ="";
						}
						if (obj.length > 4 && obj[4] != null) {
							dischargeDate = obj[4].toString();
						}else{
							dischargeDate ="";
						}
						if (obj.length > 5 && obj[5] != null) {
							payer = obj[5].toString();
						}else{
							payer ="";
						}
						if (obj.length > 6 && obj[6] != null) {
							billNo = obj[6].toString();
						}else{
							billNo ="";
						}
						if (obj.length > 7 && obj[7] != null) {
							totalBillAmount = df.format(obj[7]);
						}else{
							totalBillAmount ="";
						}
						if (obj.length > 8 && obj[8] != null) {
							paidAmount = df.format(obj[8]);
						}else{
							paidAmount ="";
						}
						if (obj.length > 9 && obj[9] != null) {
							discount = df.format(obj[9]);
						}else{
							discount ="";
						}
						if (obj.length > 10 && obj[10] != null) {
							refund = df.format(obj[10]);
						}else{
							refund ="";
						}
						if (obj.length > 11 && obj[11] != null) {
							balance = df.format(obj[11]);
						}else{
							balance ="";
						}
						if (obj.length > 12 && obj[12] != null) {
							patientContribution = df.format(obj[12]);
						}else{
							patientContribution ="";
						}
						if (obj.length > 13 && obj[13] != null) {
							payerContribution = df.format(obj[13]);
						}else{
							payerContribution ="";
						}
						if (obj.length > 14 && obj[14] != null) {
							userName = obj[14].toString();
						}else{
							userName ="";
						}
							
							if (totalBillAmount != null && !totalBillAmount.equals("")) {
								TotalBillAmount = Double.parseDouble(totalBillAmount)+ TotalBillAmount;

							}
							
							if (paidAmount != null && !paidAmount.equals("")) {
								PaidAmount = Double.parseDouble(paidAmount)+ PaidAmount;

							}
							
							if (discount != null && !discount.equals("")) {
								Discount = Double.parseDouble(discount)+ Discount;

							}
							
							if (refund != null && !refund.equals("")) {
								Refund = Double.parseDouble(refund)+ Refund;

							}
							
							if (balance != null && !balance.equals("")) {
								Balance = Double.parseDouble(balance)+ Balance;

							}
							
							if (patientContribution != null && !patientContribution.equals("")) {
								PatientContribution = Double.parseDouble(patientContribution)+ PatientContribution;

							}
							
							if (payerContribution != null && !payerContribution.equals("")) {
								PayerContribution = Double.parseDouble(payerContribution)+ PayerContribution;

							}
						HSSFRow row13 = sheet1.createRow(lastRow++);
						row13.setHeightInPoints(30);
						
						HSSFCell cell154 = row13.createCell(0);
						cell154.setCellValue(new HSSFRichTextString(sNo.toString()));
						
						HSSFCell cell155 = row13.createCell(1);
						cell155.setCellValue(new HSSFRichTextString(patientId.toString()));
						

						HSSFCell cell156 = row13.createCell(2);
						cell156.setCellValue(new HSSFRichTextString(patientName.toString()));

						HSSFCell cell157 = row13.createCell(3);
						cell157.setCellValue(new HSSFRichTextString(encounterId.toString()));

						HSSFCell cell158 = row13.createCell(4);
						cell158.setCellValue(new HSSFRichTextString(admissionDate.toString()));

						HSSFCell cell159 = row13.createCell(5);
						cell159.setCellValue(new HSSFRichTextString(dischargeDate.toString()));

						HSSFCell cell160 = row13.createCell(6);
						cell160.setCellValue(new HSSFRichTextString(payer.toString()));

						HSSFCell cell161 = row13.createCell(7);
						cell161.setCellValue(new HSSFRichTextString(billNo.toString()));

						HSSFCell cell162 = row13.createCell(8);
						cell162.setCellValue(new HSSFRichTextString(totalBillAmount.toString()));
						
						HSSFCell cell163 = row13.createCell(9);
						cell163.setCellValue(new HSSFRichTextString(paidAmount.toString()));
						
						HSSFCell cell164 = row13.createCell(10);
						cell164.setCellValue(new HSSFRichTextString(discount.toString()));
						
						HSSFCell cell165 = row13.createCell(11);
						cell165.setCellValue(new HSSFRichTextString(refund.toString()));
						
						HSSFCell cell166 = row13.createCell(12);
						cell166.setCellValue(new HSSFRichTextString(balance.toString()));
						
						HSSFCell cell167 = row13.createCell(13);
						cell167.setCellValue(new HSSFRichTextString(patientContribution.toString()));
						
						HSSFCell cell168 = row13.createCell(14);
						cell168.setCellValue(new HSSFRichTextString(payerContribution.toString()));
						
						HSSFCell cell169 = row13.createCell(15);
						cell169.setCellValue(new HSSFRichTextString(userName.toString()));
						
					}
				    } else {

					HSSFRow row4 = sheet1.createRow(4);
					row4.setHeightInPoints(30);
					row4.setRowStyle(cellStyle2);

					HSSFCell cell201 = row4.createCell(0);
					cell201.setCellValue(new HSSFRichTextString("No Data Available"));
					cell201.setCellStyle(cellStyle2);
				}
		
				HSSFCellStyle style22 = workbook2.createCellStyle();
				Font fon22t = workbook2.createFont();
				fon22t.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style22.setFont(font);
				style22.setWrapText(false);

				HSSFCellStyle cellStyle22 = workbook2.createCellStyle();
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBottomBorderColor(IndexedColors.BLACK.getIndex());

				HSSFFont hSSFFont22 = workbook2.createFont();
				hSSFFont22.setFontName(HSSFFont.FONT_ARIAL);
				
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle22.setFont(hSSFFont2);
				cellStyle22.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				
				
				cellStyle22.setTopBorderColor(IndexedColors.BLACK.getIndex());
				
				HSSFRow row35 = sheet1.createRow(lastRow + 1);
				
				row35.setRowStyle(cellStyle2);

				HSSFCell cell157 = row35.createCell(7);
				cell157.setCellValue(new HSSFRichTextString(String.valueOf("Total")));
				cell157.setCellStyle(cellStyle22);

				HSSFCell cell158 = row35.createCell(8);
				cell158.setCellValue(new HSSFRichTextString(String.valueOf(df.format(TotalBillAmount))));
				cell158.setCellStyle(cellStyle2);

				
				HSSFCell cell159 = row35.createCell(9);
				cell159.setCellValue(new HSSFRichTextString(String.valueOf(df.format(PaidAmount))));
				cell159.setCellStyle(cellStyle2);
				
				HSSFCell cell160 = row35.createCell(10);
				cell160.setCellValue(new HSSFRichTextString(String.valueOf(df.format(Discount))));
				cell160.setCellStyle(cellStyle2);
				
				HSSFCell cell161 = row35.createCell(11);
				cell161.setCellValue(new HSSFRichTextString(String.valueOf(df.format(Refund))));
				cell161.setCellStyle(cellStyle2);
				
				HSSFCell cell162 = row35.createCell(12);
				cell162.setCellValue(new HSSFRichTextString(String.valueOf(df.format(Balance))));
				cell162.setCellStyle(cellStyle2);
				
				HSSFCell cell163 = row35.createCell(13);
				cell163.setCellValue(new HSSFRichTextString(String.valueOf(df.format(PatientContribution))));
				cell163.setCellStyle(cellStyle2);
				
				HSSFCell cell164 = row35.createCell(14);
				cell164.setCellValue(new HSSFRichTextString(String.valueOf(df.format(PayerContribution))));
				cell164.setCellStyle(cellStyle2);
	 
	                  

			} catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return workbook2;

		}

		public Workbook generateIpDischargeListReportExcel(ArrayList list, HttpServletRequest request) {
			try {
				

				String patientId                         = "";
				String patientName                       = "";
				String encounterId                       = "";
				String gender                            = "";
				String Age                               = "";
				String adminDateTime                     = "";
				String dischDateTime                     = "";
				String admissionType                     = "";
				String dischargeType                     = "";
				String speciality                        = "";
				String attendingPractitioner             = "";
				String nursingStation                    = "";
				String roomTypeBedNo                     = "";
				long los                                 = 0l;
				String fromDate1                         = "";
				String toDate1                           = "";
				
				SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
				if (request.getParameter("fromDate") != null) {
					fromDate1 = request.getParameter("fromDate");
				}
				if (request.getParameter("toDate") != null) {
					toDate1 = request.getParameter("toDate");
				}
				String header                                = "Ip Discharge List Report";

				HSSFSheet sheet1 = workbook2.createSheet("generateIpDischargeListReportExcel");
				
				sheet1.setColumnWidth(1,  3000);
				sheet1.setColumnWidth(2,  5000);
				sheet1.setColumnWidth(3,  5000);
				sheet1.setColumnWidth(4,  5000);
				sheet1.setColumnWidth(5,  5000);
				sheet1.setColumnWidth(6,  5000);
				sheet1.setColumnWidth(7,  5000);
				sheet1.setColumnWidth(8,  5000);
				sheet1.setColumnWidth(9,  5000);
				sheet1.setColumnWidth(10, 5000);
				sheet1.setColumnWidth(11, 5000);
				sheet1.setColumnWidth(12, 5000);
				sheet1.setColumnWidth(13, 5000);
				sheet1.setColumnWidth(14, 5000);
				sheet1.setColumnWidth(15, 5000);
				
				
				HSSFRow row1 = sheet1.createRow(1);
				HSSFCell cell1 = row1.createCell(4);
				cell1.setCellValue(new HSSFRichTextString(header));
				HSSFCellStyle cellStyle = workbook2.createCellStyle();
				HSSFFont hSSFFont = workbook2.createFont();
				hSSFFont.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont.setColor(HSSFColor.BLACK.index);
				cellStyle.setFont(hSSFFont);
				cell1.setCellStyle(cellStyle);
				// Style for row12
				HSSFCellStyle cellStyle2 = workbook2.createCellStyle();
				cellStyle2.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setBottomBorderColor(IndexedColors.BLACK.getIndex());//
				HSSFFont hSSFFont2 = workbook2.createFont();
				hSSFFont2.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont2.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle2.setFont(hSSFFont2);
				cellStyle2.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFCellStyle style = workbook2.createCellStyle();
				Font font = workbook2.createFont();
				font.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style.setFont(font);

				HSSFRow row2 = sheet1.createRow(2);
				row2.setHeightInPoints(40);

				row2.setRowStyle(cellStyle2);
				HSSFCell cell10 = row2.createCell(3);
				cell10.setCellValue(new HSSFRichTextString("From Date"));
				cell10.setCellStyle(cellStyle2);

				HSSFCell cell11 = row2.createCell(4);
				cell11.setCellValue(new HSSFRichTextString(fromDate1.toString()));
				cell11.setCellStyle(cellStyle2);

				HSSFCell cell12 = row2.createCell(5);
				cell12.setCellValue(new HSSFRichTextString("To Date"));
				cell12.setCellStyle(cellStyle2);

				HSSFCell cell13 = row2.createCell(6);
				cell13.setCellValue(new HSSFRichTextString(toDate1.toString()));
				cell13.setCellStyle(cellStyle2);

				HSSFRow row3 = sheet1.createRow(3);
				row3.setHeightInPoints(30);
				row3.setRowStyle(cellStyle2);

				HSSFCell cell20 = row3.createCell(0);
				cell20.setCellValue(new HSSFRichTextString("S.No"));
				cell20.setCellStyle(cellStyle2);

				HSSFCell cell21 = row3.createCell(1);
				cell21.setCellValue(new HSSFRichTextString("Patient ID"));
				cell21.setCellStyle(cellStyle2);

				HSSFCell cell22 = row3.createCell(2);
				cell22.setCellValue(new HSSFRichTextString("Patient Name"));
				cell22.setCellStyle(cellStyle2);

				HSSFCell cell23 = row3.createCell(3);
				cell23.setCellValue(new HSSFRichTextString("Encounter ID"));
				cell23.setCellStyle(cellStyle2);

				HSSFCell cell24 = row3.createCell(4);
				cell24.setCellValue(new HSSFRichTextString("Gender"));
				cell24.setCellStyle(cellStyle2);

				HSSFCell cell25 = row3.createCell(5);
				cell25.setCellValue(new HSSFRichTextString("Age"));
				cell25.setCellStyle(cellStyle2);

				HSSFCell cell26 = row3.createCell(6);
				cell26.setCellValue(new HSSFRichTextString("Admin Date Time"));
				cell26.setCellStyle(cellStyle2);

				HSSFCell cell27 = row3.createCell(7);
				cell27.setCellValue(new HSSFRichTextString("Disch Date Time"));
				cell27.setCellStyle(cellStyle2);

				HSSFCell cell28 = row3.createCell(8);
				cell28.setCellValue(new HSSFRichTextString("Admission Type"));
				cell28.setCellStyle(cellStyle2);
				
				HSSFCell cell29 = row3.createCell(9);
				cell29.setCellValue(new HSSFRichTextString("Discharge Type"));
				cell29.setCellStyle(cellStyle2);
				
				HSSFCell cell30 = row3.createCell(10);
				cell30.setCellValue(new HSSFRichTextString("Speciality"));
				cell30.setCellStyle(cellStyle2);
				
				HSSFCell cell31= row3.createCell(11);
				cell31.setCellValue(new HSSFRichTextString("Attending Practitioner"));
				cell31.setCellStyle(cellStyle2);
				
				HSSFCell cell32 = row3.createCell(12);
				cell32.setCellValue(new HSSFRichTextString("nursing Station( Code )"));
				cell32.setCellStyle(cellStyle2);
				
				HSSFCell cell33 = row3.createCell(13);
				cell33.setCellValue(new HSSFRichTextString("RoomType/BedNo"));
				cell33.setCellStyle(cellStyle2);
				
				HSSFCell cell34= row3.createCell(14);
				cell34.setCellValue(new HSSFRichTextString("LOS"));
				cell34.setCellStyle(cellStyle2);
				
				HSSFCellStyle styleBed = workbook2.createCellStyle();
				HSSFFont styleBedFont = workbook2.createFont();
				styleBedFont.setFontName(HSSFFont.FONT_ARIAL);
				styleBedFont.setFontHeightInPoints((short) 12);
				styleBedFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				styleBedFont.setColor(HSSFColor.BLACK.index);
				styleBed.setFont(styleBedFont);

				int lastRow = sheet1.getLastRowNum() + 1;
				Integer sNo = 0;

				 if( list!=null && list.size()>0){ 
				for (int i = 0; i < list.size(); i++){
					 sNo=sNo+1;
					Date admittedDate	=	null;
					Date disChargeDate	=	null;
					Object[] obj	=	(Object[])list.get(i);
					
					    if(obj!=null){
					    }
						if(obj.length>0 && obj[0]!=null){
						     patientId=obj[0].toString();
				        }else{
					         patientId = "";
				        }
						if(obj.length>1 && obj[1]!=null){
							patientName = (String) obj[1];
						}
						if(obj.length>2 && obj[2]!=null){
							patientName	=	patientName + " "+ (String)obj[2];
						}else{
							patientName=patientName;
						}
						if(obj.length>3 && obj[3]!=null){
						    encounterId=obj[3].toString();
					    }else{
						    encounterId = "";
				        }
						   
						if(obj.length>4 && obj[4]!=null){
						if(obj[4].toString().equals("Male")){
							gender	=	"M";
						}else if(obj[4].toString().equals("Female")){
							gender	=	"F";
						}
						    gender=gender;
						}else{
						gender="";
					    }
						if(obj.length>5&& obj[5]!=null){
							
							SimpleDateFormat sdfdate = new SimpleDateFormat(util.getDateFormat());
							Age	=	util.convertDatetoAge(sdfdate.format((Date)obj[5]));
							String[] splited = Age.split("\\s+");
							if(splited.length>=2){
								Age = (splited[0]+" "+splited[1]);
							}
						}else{
						}
						if(obj.length>6 && obj[6]!=null){
							admittedDate	=	(Date)obj[6];
							adminDateTime=((Date)obj[6]).toString();
						}else{
							adminDateTime="";
						}
						if(obj.length>7 && obj[7]!=null){
							disChargeDate	=	(Date)obj[7];
							dischDateTime=((Date)obj[7]).toString();
						}else{
							dischDateTime="";
						}if(obj.length>8 && obj[8]!=null){
							admissionType=obj[8].toString();
						}else{
							admissionType="";
						}
						dischargeType="Finance";
						if(obj.length>9 && obj[9]!=null){
					     speciality	=obj[9].toString();
				         }else{
					     speciality="";
					    }String docName	=	"";
						if(obj.length>10 && obj[10]!=null){
							docName = (String) obj[10];
						}
						if(obj.length>11 && obj[11]!=null){
							docName	=	docName + " "+ (String)obj[11];
						}
						attendingPractitioner=docName;
								
						if(obj.length>12 && obj[12]!=null){
							nursingStation=obj[12].toString();
						}else{
							nursingStation ="";
					    }
							String RoomType	=	"";
						    String BedNo	=	"";
						if(obj.length>13 && obj[13]!=null){
							RoomType	=	obj[13].toString()+"/";
						}
					    if(obj.length>14 && obj[14]!=null){
							BedNo	=	RoomType + " "+ (String)obj[14];
						}
						if(BedNo!=null && !BedNo.equals("")){
							roomTypeBedNo=BedNo;
						}else if(RoomType!=null && !RoomType.equals("")){
							roomTypeBedNo=RoomType;
						}else{
						}
						if(admittedDate!=null && disChargeDate!=null){
							Calendar currCal 	  =	 Calendar.getInstance();
							currCal.setTime(disChargeDate);
							currCal.add( Calendar.DAY_OF_YEAR, 1);
							Date nextDay 		= 	currCal.getTime();
							Date d1	=	sdf1.parse(sdf1.format(admittedDate));
							Date d2	=	sdf1.parse(sdf1.format(nextDay));
							long e	=	ExpiryDateCheck.dateDifferenceWithOrderDate(d1, d2);
							if(e!=0){
							los=Long.valueOf(e);
						}else{			
		                los=1;
						}
						}
						HSSFRow row13 = sheet1.createRow(lastRow++);
						row13.setHeightInPoints(30);
						
						HSSFCell cell154 = row13.createCell(0);
						cell154.setCellValue(new HSSFRichTextString(sNo.toString()));
						
						HSSFCell cell155 = row13.createCell(1);
						cell155.setCellValue(new HSSFRichTextString(patientId.toString()));
						

						HSSFCell cell156 = row13.createCell(2);
						cell156.setCellValue(new HSSFRichTextString(patientName.toString()));

						HSSFCell cell157 = row13.createCell(3);
						cell157.setCellValue(new HSSFRichTextString(encounterId.toString()));

						HSSFCell cell158 = row13.createCell(4);
						cell158.setCellValue(new HSSFRichTextString(gender.toString()));

						HSSFCell cell159 = row13.createCell(5);
						cell159.setCellValue(new HSSFRichTextString(Age.toString()));

						HSSFCell cell160 = row13.createCell(6);
						cell160.setCellValue(new HSSFRichTextString(adminDateTime.toString()));

						HSSFCell cell161 = row13.createCell(7);
						cell161.setCellValue(new HSSFRichTextString(dischDateTime.toString()));

						HSSFCell cell162 = row13.createCell(8);
						cell162.setCellValue(new HSSFRichTextString(admissionType.toString()));
						
						HSSFCell cell163 = row13.createCell(9);
						cell163.setCellValue(new HSSFRichTextString(dischargeType.toString()));
						
						HSSFCell cell164 = row13.createCell(10);
						cell164.setCellValue(new HSSFRichTextString(speciality.toString()));
						
						HSSFCell cell165 = row13.createCell(11);
						cell165.setCellValue(new HSSFRichTextString(attendingPractitioner.toString()));
						
						HSSFCell cell166 = row13.createCell(12);
						cell166.setCellValue(new HSSFRichTextString(nursingStation.toString()));
						
						HSSFCell cell167 = row13.createCell(13);
						cell167.setCellValue(new HSSFRichTextString(roomTypeBedNo.toString()));
						
						HSSFCell cell168 = row13.createCell(14);
						cell168.setCellValue(new HSSFRichTextString(Long.toString(los)));
						}
				        }
				        else {
					HSSFRow row4 = sheet1.createRow(4);
					row3.setHeightInPoints(30);
					row3.setRowStyle(cellStyle2);

					HSSFCell cell36 = row4.createCell(6);
					cell36.setCellValue(new HSSFRichTextString("No       Data       Available"));
					cell36.setCellStyle(cellStyle2);
				}

				HSSFCellStyle style22 = workbook2.createCellStyle();
				Font fon22t = workbook2.createFont();
				fon22t.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style22.setFont(font);
				style22.setWrapText(false);

				HSSFCellStyle cellStyle22 = workbook2.createCellStyle();
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBottomBorderColor(IndexedColors.BLACK.getIndex());

				HSSFFont hSSFFont22 = workbook2.createFont();
				hSSFFont22.setFontName(HSSFFont.FONT_ARIAL);
				
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle22.setFont(hSSFFont2);
				cellStyle22.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				
				
				cellStyle22.setTopBorderColor(IndexedColors.BLACK.getIndex());
				
				} catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return workbook2;
		}

		public Workbook generateIPDischargePendingReportExcel(ArrayList list, HttpServletRequest request) {
			try {
				

				String patientId                         = "";
				String patientName                       = "";
				String consultingDoctorName              = "";
				String Age                               = "";
				String admissionDate                     = "";
				String nursingStation                    = "";
				long days                                = 0l;
				String payer                             = "";
				String totalBillAmt                      = "";
				String intBillAmt                        = "";
				String discount                          = "";
				String payerCorporatePay                 = "";
				String deposit                           = "";
				String balance                           = "";
				DecimalFormat df     	                 = 	new DecimalFormat("#0.00");
				
				double TotalBillAmt                      = 0.00;
				double Discount                          = 0.00;
				double IntBillAmt                        = 0.00;
		        double PayerCorporatePay                 = 0.00;
			    double Deposit                           = 0.00;
				double Balance                           = 0.00;
				String fromDate1                         = "";
				String toDate1                           = "";
				
				if (request.getParameter("fromDate") != null) {
					fromDate1 = request.getParameter("fromDate");
				}
				if (request.getParameter("toDate") != null) {
					toDate1 = request.getParameter("toDate");
				}
				String header                             = "IP Discharge Pending Report";

				HSSFSheet sheet1 = workbook2.createSheet("generateIPDischargePendingReportExcel");
				
				sheet1.setColumnWidth(1,  3000);
				sheet1.setColumnWidth(2,  5000);
				sheet1.setColumnWidth(3,  5000);
				sheet1.setColumnWidth(4,  5000);
				sheet1.setColumnWidth(5,  5000);
				sheet1.setColumnWidth(6,  5000);
				sheet1.setColumnWidth(7,  5000);
				sheet1.setColumnWidth(8,  5000);
				sheet1.setColumnWidth(9,  5000);
				sheet1.setColumnWidth(10, 5000);
				sheet1.setColumnWidth(11, 5000);
				sheet1.setColumnWidth(12, 5000);
				sheet1.setColumnWidth(13, 5000);
				sheet1.setColumnWidth(14, 5000);
				sheet1.setColumnWidth(15, 5000);
				
				
				HSSFRow row1 = sheet1.createRow(1);
				HSSFCell cell1 = row1.createCell(4);
				cell1.setCellValue(new HSSFRichTextString(header));
				HSSFCellStyle cellStyle = workbook2.createCellStyle();
				HSSFFont hSSFFont = workbook2.createFont();
				hSSFFont.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont.setColor(HSSFColor.BLACK.index);
				cellStyle.setFont(hSSFFont);
				cell1.setCellStyle(cellStyle);
				// Style for row12
				HSSFCellStyle cellStyle2 = workbook2.createCellStyle();
				cellStyle2.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setBottomBorderColor(IndexedColors.BLACK.getIndex());//
				HSSFFont hSSFFont2 = workbook2.createFont();
				hSSFFont2.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont2.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle2.setFont(hSSFFont2);
				cellStyle2.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFCellStyle style = workbook2.createCellStyle();
				Font font = workbook2.createFont();
				font.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style.setFont(font);

				HSSFRow row2 = sheet1.createRow(2);
				row2.setHeightInPoints(40);

				row2.setRowStyle(cellStyle2);
				HSSFCell cell10 = row2.createCell(3);
				cell10.setCellValue(new HSSFRichTextString("From Date"));
				cell10.setCellStyle(cellStyle2);

				HSSFCell cell11 = row2.createCell(4);
				cell11.setCellValue(new HSSFRichTextString(fromDate1.toString()));
				cell11.setCellStyle(cellStyle2);

				HSSFCell cell12 = row2.createCell(5);
				cell12.setCellValue(new HSSFRichTextString("To Date"));
				cell12.setCellStyle(cellStyle2);

				HSSFCell cell13 = row2.createCell(6);
				cell13.setCellValue(new HSSFRichTextString(toDate1.toString()));
				cell13.setCellStyle(cellStyle2);

				HSSFRow row3 = sheet1.createRow(3);
				row3.setHeightInPoints(30);
				row3.setRowStyle(cellStyle2);

				HSSFCell cell20 = row3.createCell(0);
				cell20.setCellValue(new HSSFRichTextString("S.No"));
				cell20.setCellStyle(cellStyle2);

				HSSFCell cell21 = row3.createCell(1);
				cell21.setCellValue(new HSSFRichTextString("Patient Id"));
				cell21.setCellStyle(cellStyle2);

				HSSFCell cell22 = row3.createCell(2);
				cell22.setCellValue(new HSSFRichTextString("Patient Name"));
				cell22.setCellStyle(cellStyle2);

				HSSFCell cell23 = row3.createCell(3);
				cell23.setCellValue(new HSSFRichTextString("Consulting Doctor Name"));
				cell23.setCellStyle(cellStyle2);

				HSSFCell cell24 = row3.createCell(4);
				cell24.setCellValue(new HSSFRichTextString("Age"));
				cell24.setCellStyle(cellStyle2);

				HSSFCell cell25 = row3.createCell(5);
				cell25.setCellValue(new HSSFRichTextString("Admission date"));
				cell25.setCellStyle(cellStyle2);

				HSSFCell cell26 = row3.createCell(6);
				cell26.setCellValue(new HSSFRichTextString("Nursing Station/Bed"));
				cell26.setCellStyle(cellStyle2);

				HSSFCell cell27 = row3.createCell(7);
				cell27.setCellValue(new HSSFRichTextString("Days"));
				cell27.setCellStyle(cellStyle2);

				HSSFCell cell28 = row3.createCell(8);
				cell28.setCellValue(new HSSFRichTextString("Payer"));
				cell28.setCellStyle(cellStyle2);
				
				HSSFCell cell29 = row3.createCell(9);
				cell29.setCellValue(new HSSFRichTextString("Total Bill Amt( Rs.)"));
				cell29.setCellStyle(cellStyle2);
				
				HSSFCell cell30 = row3.createCell(10);
				cell30.setCellValue(new HSSFRichTextString("Discount(Rs.)"));
				cell30.setCellStyle(cellStyle2);
				
				HSSFCell cell31= row3.createCell(11);
				cell31.setCellValue(new HSSFRichTextString("Int.Bill Amt( Rs.)"));
				cell31.setCellStyle(cellStyle2);
				
				HSSFCell cell32= row3.createCell(12);
				cell32.setCellValue(new HSSFRichTextString("Payer/Corporate Pay(Rs.)"));
				cell32.setCellStyle(cellStyle2);
				
				HSSFCell cell33 = row3.createCell(13);
				cell33.setCellValue(new HSSFRichTextString("Deposit"));
				cell33.setCellStyle(cellStyle2);
				
				HSSFCell cell34 = row3.createCell(14);
				cell34.setCellValue(new HSSFRichTextString("Balance"));
				cell34.setCellStyle(cellStyle2);
				
				HSSFCellStyle styleBed = workbook2.createCellStyle();
				HSSFFont styleBedFont = workbook2.createFont();
				styleBedFont.setFontName(HSSFFont.FONT_ARIAL);
				styleBedFont.setFontHeightInPoints((short) 12);
				styleBedFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				styleBedFont.setColor(HSSFColor.BLACK.index);
				styleBed.setFont(styleBedFont);

				int lastRow = sheet1.getLastRowNum() + 1;
				Integer sNo = 0;

				/*Iterator itr = list.iterator();*/

				for(int i = 0; i < list.size(); i++){
				sNo=	sNo+1;
					IPDischagePendingReportVO obj	=	(IPDischagePendingReportVO)list.get(i);
					patientId=obj.getPatientId();
					patientName=obj.getPatientName();
					consultingDoctorName=obj.getDoctorName();
					
					if(obj.getAge()!=null && !obj.getAge().equals("")){
						String age	=	obj.getAge();
						int age3=0;
						int age4=0;
						int age5=0;
						if(age.contains("Yrs")){
							String age2[]= age.split("Yrs");
							age3=Integer.parseInt(age2[0].trim());
							Age=age3+"Y";
						}else if(age.contains("Yr")){
							String age2[]= age.split("Yr");
							age3=Integer.parseInt(age2[0].trim());
							Age=age3+"Y";
					 }else if(age.contains("Mons")){
							String age2[]= age.split("Mons");
							age4=Integer.parseInt(age2[0].trim());
							Age=age4+"M";
							
					}else if(age.contains("Mon")){
							String age2[]= age.split("Mon");
							age4=Integer.parseInt(age2[0].trim());
							Age=age4+"M";
						}else if(age.contains("Days")){
							String age2[]= age.split("Days");
							age5=Integer.parseInt(age2[0].trim());
							Age=age5+"D";
						}else if(age.contains("Day")){
							String age2[]= age.split("Day");
							age5=Integer.parseInt(age2[0].trim());
							Age=age5+"D";
						}else{Age="";}
					}
				
					admissionDate  = obj.getAdmitDate();
			        nursingStation = obj.getNursingStation()+"/";
				    days           =  obj.getDays();
				   if(obj.getPayerName()!=null && !obj.getPayerName().equals("")){
					   int payerLen	=	obj.getPayerName().length();
				   if(payerLen>7){
					   payer	=obj.getPayerName().substring(0,7);
				   }else{
					  payer	=obj.getPayerName();
				   }}
				    totalBillAmt          =  df.format(obj.getTotalBillAmt());
			        intBillAmt            =	 df.format(obj.getPatientAmount());
				    discount              =  df.format(obj.getDiscountAmount());
			        payerCorporatePay	  =  df.format(obj.getPayerAmount());
			        deposit	              =  df.format(obj.getPaidAmount());
				    balance               =  df.format(obj.getBalanceAmount());
				    
				    if (totalBillAmt != null && !totalBillAmt.equals("")) {
				    	TotalBillAmt = Double.parseDouble(totalBillAmt)+ TotalBillAmt;

					}
				    if (discount != null && !discount.equals("")) {
				    	Discount = Double.parseDouble(discount)+ Discount;

					}
				    if (intBillAmt != null && !intBillAmt.equals("")) {
				    	IntBillAmt = Double.parseDouble(intBillAmt)+ IntBillAmt;

					}
				    if (payerCorporatePay != null && !payerCorporatePay.equals("")) {
				    	PayerCorporatePay = Double.parseDouble(payerCorporatePay)+ PayerCorporatePay;

					}
				    if (deposit != null && !deposit.equals("")) {
				    	Deposit = Double.parseDouble(deposit)+ Deposit;

					}
				    if (balance != null && !balance.equals("")) {
				    	Balance = Double.parseDouble(balance)+ Balance;

					}
						HSSFRow row13 = sheet1.createRow(lastRow++);
						row13.setHeightInPoints(30);
						
						HSSFCell cell154 = row13.createCell(0);
						cell154.setCellValue(new HSSFRichTextString(sNo.toString()));
						
						HSSFCell cell155 = row13.createCell(1);
						cell155.setCellValue(new HSSFRichTextString(patientId.toString()));
						

						HSSFCell cell156 = row13.createCell(2);
						cell156.setCellValue(new HSSFRichTextString(patientName.toString()));

						HSSFCell cell157 = row13.createCell(3);
						cell157.setCellValue(new HSSFRichTextString(consultingDoctorName.toString()));

						HSSFCell cell158 = row13.createCell(4);
						cell158.setCellValue(new HSSFRichTextString(Age.toString()));

						HSSFCell cell159 = row13.createCell(5);
						cell159.setCellValue(new HSSFRichTextString(admissionDate.toString()));

						HSSFCell cell160 = row13.createCell(6);
						cell160.setCellValue(new HSSFRichTextString(nursingStation.toString()));

						HSSFCell cell161 = row13.createCell(7);
						cell161.setCellValue(new HSSFRichTextString(Long.toString(days)));

						HSSFCell cell162 = row13.createCell(8);
						cell162.setCellValue(new HSSFRichTextString(payer.toString()));
						
						HSSFCell cell163 = row13.createCell(9);
						cell163.setCellValue(new HSSFRichTextString(totalBillAmt.toString()));
						
						HSSFCell cell164 = row13.createCell(10);
						cell164.setCellValue(new HSSFRichTextString(discount.toString()));
						
						HSSFCell cell165 = row13.createCell(11);
						cell165.setCellValue(new HSSFRichTextString(intBillAmt.toString()));
						
						HSSFCell cell166 = row13.createCell(12);
						cell166.setCellValue(new HSSFRichTextString(payerCorporatePay.toString()));
						
						HSSFCell cell167 = row13.createCell(13);
						cell167.setCellValue(new HSSFRichTextString(deposit.toString()));
						
						HSSFCell cell168 = row13.createCell(14);
						cell168.setCellValue(new HSSFRichTextString(balance.toString()));
				}
				    
				HSSFCellStyle style22 = workbook2.createCellStyle();
				Font fon22t = workbook2.createFont();
				fon22t.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style22.setFont(font);
				style22.setWrapText(false);

				HSSFCellStyle cellStyle22 = workbook2.createCellStyle();
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBottomBorderColor(IndexedColors.BLACK.getIndex());

				HSSFFont hSSFFont22 = workbook2.createFont();
				hSSFFont22.setFontName(HSSFFont.FONT_ARIAL);
				
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle22.setFont(hSSFFont2);
				cellStyle22.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				
				
				cellStyle22.setTopBorderColor(IndexedColors.BLACK.getIndex());
				
				HSSFRow row35 = sheet1.createRow(lastRow + 1);
				
				row35.setRowStyle(cellStyle2);

				HSSFCell cell157 = row35.createCell(8);
				cell157.setCellValue(new HSSFRichTextString(String.valueOf("Total")));
				cell157.setCellStyle(cellStyle22);

				HSSFCell cell158 = row35.createCell(9);
				cell158.setCellValue(new HSSFRichTextString(String.valueOf(df.format(TotalBillAmt))));
				cell158.setCellStyle(cellStyle2);
				
				HSSFCell cell159 = row35.createCell(10);
				cell159.setCellValue(new HSSFRichTextString(String.valueOf(df.format(Discount))));
				cell159.setCellStyle(cellStyle2);
				
				HSSFCell cell160 = row35.createCell(11);
				cell160.setCellValue(new HSSFRichTextString(String.valueOf(df.format(IntBillAmt))));
				cell160.setCellStyle(cellStyle2);
				
				HSSFCell cell161 = row35.createCell(12);
				cell161.setCellValue(new HSSFRichTextString(String.valueOf(df.format(PayerCorporatePay))));
				cell161.setCellStyle(cellStyle2);
				
				HSSFCell cell162 = row35.createCell(13);
				cell162.setCellValue(new HSSFRichTextString(String.valueOf(df.format(Deposit))));
				cell162.setCellStyle(cellStyle2);
				
				HSSFCell cell163 = row35.createCell(14);
				cell163.setCellValue(new HSSFRichTextString(String.valueOf(df.format(Balance))));
				cell163.setCellStyle(cellStyle2);
				
			} catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return workbook2;
		}

		public Workbook generateAllDoctorsWiseDailyRevenueForOpdExcel(ArrayList list, HttpServletRequest request) {
			try {
				

				String patientID                               = "";
				String patientName                             = "";
				String encounterId                             = "";
				String doctorName                              = "";
				String specialty                               = "";
				String billNo                                  = "";
				String BillAmount                              = "";
				String Discount                                = "";
				String cancellation                            = "";
				String NetAmount                               = "";
				String userName                                = "";
				String Bamt                                    = "";
				
				String dis                                     = "";
			
				String cancel                                  = "";
				double BillAmountTotal                         = 0.00;
				double DiscountTotal                           = 0.00;
				double CancellationTotal                       = 0.00;
				double TotalNetAmount                          = 0.00;
				
				DecimalFormat df     	                       = new DecimalFormat("#0.00");
				String fromDate1                               = "";
				String toDate1                                 = "";
				
				if (request.getParameter("fromDate") != null) {
					fromDate1 = request.getParameter("fromDate");
				}
				if (request.getParameter("toDate") != null) {
					toDate1 = request.getParameter("toDate");
				}
				String header                                     = "All Doctors Wise Daily Rev For Opd Report";

				HSSFSheet sheet1 = workbook2.createSheet("generateAllDoctorsWiseDailyRevenueForOpdExcel");
				
				sheet1.setColumnWidth(1,  3000);
				sheet1.setColumnWidth(2,  5000);
				sheet1.setColumnWidth(3,  5000);
				sheet1.setColumnWidth(4,  5000);
				sheet1.setColumnWidth(5,  5000);
				sheet1.setColumnWidth(6,  5000);
				sheet1.setColumnWidth(7,  5000);
				sheet1.setColumnWidth(8,  5000);
				sheet1.setColumnWidth(9,  5000);
				sheet1.setColumnWidth(10, 5000);
				sheet1.setColumnWidth(11, 5000);
				sheet1.setColumnWidth(12, 5000);
				

				HSSFRow row1 = sheet1.createRow(1);
				HSSFCell cell1 = row1.createCell(4);
				cell1.setCellValue(new HSSFRichTextString(header));
				HSSFCellStyle cellStyle = workbook2.createCellStyle();
				HSSFFont hSSFFont = workbook2.createFont();
				hSSFFont.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont.setColor(HSSFColor.BLACK.index);
				cellStyle.setFont(hSSFFont);
				cell1.setCellStyle(cellStyle);
				// Style for row12
				HSSFCellStyle cellStyle2 = workbook2.createCellStyle();
				cellStyle2.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setBottomBorderColor(IndexedColors.BLACK.getIndex());//
				HSSFFont hSSFFont2 = workbook2.createFont();
				hSSFFont2.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont2.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle2.setFont(hSSFFont2);
				cellStyle2.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFCellStyle style = workbook2.createCellStyle();
				Font font = workbook2.createFont();
				font.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style.setFont(font);

				HSSFRow row2 = sheet1.createRow(2);
				row2.setHeightInPoints(40);

				row2.setRowStyle(cellStyle2);
				HSSFCell cell10 = row2.createCell(3);
				cell10.setCellValue(new HSSFRichTextString("From Date"));
				cell10.setCellStyle(cellStyle2);

				HSSFCell cell11 = row2.createCell(4);
				cell11.setCellValue(new HSSFRichTextString(fromDate1.toString()));
				cell11.setCellStyle(cellStyle2);

				HSSFCell cell12 = row2.createCell(5);
				cell12.setCellValue(new HSSFRichTextString("To Date"));
				cell12.setCellStyle(cellStyle2);

				HSSFCell cell13 = row2.createCell(6);
				cell13.setCellValue(new HSSFRichTextString(toDate1.toString()));
				cell13.setCellStyle(cellStyle2);

				HSSFRow row3 = sheet1.createRow(3);
				row3.setHeightInPoints(30);
				row3.setRowStyle(cellStyle2);

				HSSFCell cell20 = row3.createCell(0);
				cell20.setCellValue(new HSSFRichTextString("S.No"));
				cell20.setCellStyle(cellStyle2);

				HSSFCell cell21 = row3.createCell(1);
				cell21.setCellValue(new HSSFRichTextString("Patient ID"));
				cell21.setCellStyle(cellStyle2);

				HSSFCell cell22 = row3.createCell(2);
				cell22.setCellValue(new HSSFRichTextString("Patient Name"));
				cell22.setCellStyle(cellStyle2);

				HSSFCell cell23 = row3.createCell(3);
				cell23.setCellValue(new HSSFRichTextString("Encounter ID"));
				cell23.setCellStyle(cellStyle2);

				HSSFCell cell24 = row3.createCell(4);
				cell24.setCellValue(new HSSFRichTextString("Doctor Name"));
				cell24.setCellStyle(cellStyle2);

				HSSFCell cell25 = row3.createCell(5);
				cell25.setCellValue(new HSSFRichTextString("Specialty"));
				cell25.setCellStyle(cellStyle2);

				HSSFCell cell26 = row3.createCell(6);
				cell26.setCellValue(new HSSFRichTextString("Bill No"));
				cell26.setCellStyle(cellStyle2);

				HSSFCell cell27 = row3.createCell(7);
				cell27.setCellValue(new HSSFRichTextString("Bill Amount(Rs.)"));
				cell27.setCellStyle(cellStyle2);

				HSSFCell cell28 = row3.createCell(8);
				cell28.setCellValue(new HSSFRichTextString("Discount(Rs.)"));
				cell28.setCellStyle(cellStyle2);

				HSSFCell cell29 = row3.createCell(9);
				cell29.setCellValue(new HSSFRichTextString("Cancellation(Rs.)"));
				cell29.setCellStyle(cellStyle2);

				HSSFCell cell30 = row3.createCell(10);
				cell30.setCellValue(new HSSFRichTextString("Net Amount(Rs.)"));
				cell30.setCellStyle(cellStyle2);

				HSSFCell cell31 = row3.createCell(11);
				cell31.setCellValue(new HSSFRichTextString("User Name"));
				cell31.setCellStyle(cellStyle2);

				

				HSSFCellStyle styleBed = workbook2.createCellStyle();
				HSSFFont styleBedFont = workbook2.createFont();
				styleBedFont.setFontName(HSSFFont.FONT_ARIAL);
				styleBedFont.setFontHeightInPoints((short) 12);
				styleBedFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				styleBedFont.setColor(HSSFColor.BLACK.index);
				styleBed.setFont(styleBedFont);
							
				int lastRow = sheet1.getLastRowNum() + 1;
				Integer sNo = 0;

				Iterator itr = list.iterator();

				Double totalBillAmount	    =	0.00;
				   Double totalDisAmount	=	0.00;
				   Double totalRefundAmount	=	0.00;
				   Double totalNetAmount	=	0.00;
				if (list != null && list.size() > 0) {
					while (itr.hasNext()) {
						sNo = sNo + 1;
						Object obj[] = (Object[]) itr.next();

					Double netAmount	=	0.00;
					Double billAmount	=	0.00;
					Double disAmount	=	0.00;
					Double refundAmount	=	0.00;
					String docName		=	"";
						if(obj.length>5 && obj[5]!=null){
							docName = (String) obj[5];
						}
						if(obj.length>6 && obj[6]!=null){
							docName	=	docName + " "+ (String)obj[6];
						}
						if(obj!=null){
						}
						if(obj.length>0 && obj[0]!=null){
							patientID=obj[0].toString();
						}else{
							patientID="";	
					    }
						
						if(obj.length>2 && obj[2]!=null){
							patientName = (String) obj[2];
						}
						if(obj.length>3 && obj[3]!=null){
							patientName	=	patientName + " "+ (String)obj[3];
						}
						patientName=patientName;

						if(obj.length>1 && obj[1]!=null){
							encounterId	=obj[1].toString();
				        }else{
				        	encounterId="";
					    }
						    doctorName=docName;
						if(obj.length>11 && obj[11]!=null){
							specialty=obj[11].toString();
				        }else{
				        	specialty="";
				        }
						if(obj.length>7 && obj[7]!=null){
						    billNo=obj[7].toString();
					    }else{
						    billNo="";
					    }
						if(obj.length>8 && obj[8]!=null){
							billAmount		=	Double.parseDouble(obj[8].toString());
							totalBillAmount = totalBillAmount+billAmount;
							Bamt = df.format(obj[8]).toString();
							BillAmount=Bamt;
						}else{
							BillAmount="0.00";
						}
						if(obj.length>9 && obj[9]!=null){
							disAmount		=	Double.parseDouble(obj[9].toString());
							totalDisAmount	=	totalDisAmount+disAmount;
							dis = df.format(obj[9]).toString();
							Discount = dis;
						}else{
							Discount="0.00";
						}
						if(obj.length>10 && obj[10]!=null){
							refundAmount		=	Double.parseDouble(obj[10].toString());
							totalRefundAmount	=	totalRefundAmount+refundAmount;
							cancel = df.format(obj[10]).toString();
						    cancellation	=cancel;
						}else{
							cancellation="0.00";
						}
						netAmount		=	billAmount-disAmount-refundAmount;
						totalNetAmount	=	totalNetAmount+netAmount;
						NetAmount	=(totalNetAmount).toString();
					    if(obj.length>12 && obj[12]!=null){
						     userName	=(obj[12].toString());
				        }else{
			                 userName="";
	                     }
					    if (BillAmount != null && !BillAmount.equals("")) {
					    	BillAmountTotal = Double.parseDouble(BillAmount)+ BillAmountTotal;
						}
					    if (Discount != null && !Discount.equals("")) {
							DiscountTotal = Double.parseDouble(Discount)+ DiscountTotal;
						}
					    if (cancellation != null && !cancellation.equals("")) {
							CancellationTotal = Double.parseDouble(cancellation)+ CancellationTotal;
						}
					    if (NetAmount != null && !NetAmount.equals("")) {
							 TotalNetAmount = Double.parseDouble(NetAmount)+ TotalNetAmount;
						}
					    
					 
						HSSFRow row13 = sheet1.createRow(lastRow++);
						row13.setHeightInPoints(30);
						

						HSSFCell cell154 = row13.createCell(0);
						cell154.setCellValue(new HSSFRichTextString(sNo.toString()));
						

						HSSFCell cell155 = row13.createCell(1);
						cell155.setCellValue(new HSSFRichTextString(patientID.toString()));
						

						HSSFCell cell156 = row13.createCell(2);
						cell156.setCellValue(new HSSFRichTextString(patientName.toString()));

						HSSFCell cell157 = row13.createCell(3);
						cell157.setCellValue(new HSSFRichTextString(encounterId.toString()));

						HSSFCell cell158 = row13.createCell(4);
						cell158.setCellValue(new HSSFRichTextString(doctorName.toString()));

						HSSFCell cell159 = row13.createCell(5);
						cell159.setCellValue(new HSSFRichTextString(specialty.toString()));

						HSSFCell cell160 = row13.createCell(6);
						cell160.setCellValue(new HSSFRichTextString(billNo.toString()));

						HSSFCell cell161 = row13.createCell(7);
						cell161.setCellValue(new HSSFRichTextString(billAmount.toString()));

						HSSFCell cell162 = row13.createCell(8);
						cell162.setCellValue(new HSSFRichTextString(Discount.toString()));

						HSSFCell cell163 = row13.createCell(9);
						cell163.setCellValue(new HSSFRichTextString(cancellation.toString()));

						HSSFCell cell164 = row13.createCell(10);
						cell164.setCellValue(new HSSFRichTextString(NetAmount.toString()));

						HSSFCell cell165 = row13.createCell(11);
						cell165.setCellValue(new HSSFRichTextString(userName.toString()));

					}
				    } else {
					HSSFRow row4 = sheet1.createRow(4);
					row3.setHeightInPoints(30);
					row3.setRowStyle(cellStyle2);

					HSSFCell cell41 = row4.createCell(6);
					cell41.setCellValue(new HSSFRichTextString("No       Data       Available"));
					cell41.setCellStyle(cellStyle2);
				   }

				HSSFCellStyle style22 = workbook2.createCellStyle();
				Font fon22t = workbook2.createFont();
				fon22t.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style22.setFont(font);
				style22.setWrapText(false);

				HSSFCellStyle cellStyle22 = workbook2.createCellStyle();
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBottomBorderColor(IndexedColors.BLACK.getIndex());

				HSSFFont hSSFFont22 = workbook2.createFont();
				hSSFFont22.setFontName(HSSFFont.FONT_ARIAL);
				
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle22.setFont(hSSFFont2);
				cellStyle22.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				
				
				cellStyle22.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFRow row35 = sheet1.createRow(lastRow + 1);
				
				row35.setRowStyle(cellStyle2);
				HSSFCell cell157 = row35.createCell(6);
				cell157.setCellValue(new HSSFRichTextString("GrandTotal"));
				cell157.setCellStyle(cellStyle2);

				HSSFCell cell158 = row35.createCell(7);
				cell158.setCellValue(new HSSFRichTextString(String.valueOf(BillAmountTotal)));
				cell158.setCellStyle(cellStyle2);

				HSSFCell cell159 = row35.createCell(8);
				cell159.setCellValue(new HSSFRichTextString(String.valueOf(DiscountTotal)));
				cell159.setCellStyle(cellStyle2);

				HSSFCell cell160 = row35.createCell(9);
				cell160.setCellValue(new HSSFRichTextString(String.valueOf(CancellationTotal)));
				cell160.setCellStyle(cellStyle2);

				HSSFCell cell161 = row35.createCell(10);
				cell161.setCellValue(new HSSFRichTextString(String.valueOf(TotalNetAmount)));
				cell161.setCellStyle(cellStyle2);

				
			} catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return workbook2;
		}

		public Workbook generateAllDoctorsWiseDailyRevenueForOpdOutStandingExcel(ArrayList list, HttpServletRequest request) {
			try {
				

				String patientID                               = "";
				String patientName                             = "";
				String encounterId                             = "";
				String doctorName                              = "";
				String specialty                               = "";
				String outstandingAmount                       = "";
				String authorizedBy                            = "";
				DecimalFormat df     	                       = new DecimalFormat("#0.00");
				String fromDate1                               = "";
				String toDate1                                 = "";
				
				if (request.getParameter("fromDate") != null) {
					fromDate1 = request.getParameter("fromDate");
				}
				if (request.getParameter("toDate") != null) {
					toDate1 = request.getParameter("toDate");
				}
				String header                                  = "All Doctors Wise Daily Rev For Opd OutStdng Report";

				HSSFSheet sheet1 = workbook2.createSheet("generateAllDoctorsWiseDailyRevenueForOpdOutStandingExcel");
				
				sheet1.setColumnWidth(1, 3000);
				sheet1.setColumnWidth(2, 5000);
				sheet1.setColumnWidth(3, 5000);
				sheet1.setColumnWidth(4, 5000);
				sheet1.setColumnWidth(5, 5000);
				sheet1.setColumnWidth(6, 5000);
				sheet1.setColumnWidth(7, 5000);
				sheet1.setColumnWidth(8, 5000);
				sheet1.setColumnWidth(9, 5000);
				sheet1.setColumnWidth(10, 5000);
				sheet1.setColumnWidth(11, 5000);
				sheet1.setColumnWidth(12, 5000);
				

				HSSFRow row1 = sheet1.createRow(1);
				HSSFCell cell1 = row1.createCell(4);
				cell1.setCellValue(new HSSFRichTextString(header));
				HSSFCellStyle cellStyle = workbook2.createCellStyle();
				HSSFFont hSSFFont = workbook2.createFont();
				hSSFFont.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont.setColor(HSSFColor.BLACK.index);
				cellStyle.setFont(hSSFFont);
				cell1.setCellStyle(cellStyle);
				// Style for row12
				HSSFCellStyle cellStyle2 = workbook2.createCellStyle();
				cellStyle2.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setBottomBorderColor(IndexedColors.BLACK.getIndex());//
				HSSFFont hSSFFont2 = workbook2.createFont();
				hSSFFont2.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont2.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle2.setFont(hSSFFont2);
				cellStyle2.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFCellStyle style = workbook2.createCellStyle();
				Font font = workbook2.createFont();
				font.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style.setFont(font);

				HSSFRow row2 = sheet1.createRow(2);
				row2.setHeightInPoints(40);

				row2.setRowStyle(cellStyle2);
				HSSFCell cell10 = row2.createCell(3);
				cell10.setCellValue(new HSSFRichTextString("From Date"));
				cell10.setCellStyle(cellStyle2);

				HSSFCell cell11 = row2.createCell(4);
				cell11.setCellValue(new HSSFRichTextString(fromDate1.toString()));
				cell11.setCellStyle(cellStyle2);

				HSSFCell cell12 = row2.createCell(5);
				cell12.setCellValue(new HSSFRichTextString("To Date"));
				cell12.setCellStyle(cellStyle2);

				HSSFCell cell13 = row2.createCell(6);
				cell13.setCellValue(new HSSFRichTextString(toDate1.toString()));
				cell13.setCellStyle(cellStyle2);

				HSSFRow row3 = sheet1.createRow(3);
				row3.setHeightInPoints(30);
				row3.setRowStyle(cellStyle2);

				HSSFCell cell20 = row3.createCell(0);
				cell20.setCellValue(new HSSFRichTextString("S.No"));
				cell20.setCellStyle(cellStyle2);

				HSSFCell cell21 = row3.createCell(1);
				cell21.setCellValue(new HSSFRichTextString("Patient ID"));
				cell21.setCellStyle(cellStyle2);

				HSSFCell cell22 = row3.createCell(2);
				cell22.setCellValue(new HSSFRichTextString("Patient Name"));
				cell22.setCellStyle(cellStyle2);

				HSSFCell cell23 = row3.createCell(3);
				cell23.setCellValue(new HSSFRichTextString("Encounter ID"));
				cell23.setCellStyle(cellStyle2);

				HSSFCell cell24 = row3.createCell(4);
				cell24.setCellValue(new HSSFRichTextString("Doctor Name"));
				cell24.setCellStyle(cellStyle2);

				HSSFCell cell25 = row3.createCell(5);
				cell25.setCellValue(new HSSFRichTextString("Specialty"));
				cell25.setCellStyle(cellStyle2);

				HSSFCell cell26 = row3.createCell(6);
				cell26.setCellValue(new HSSFRichTextString("Outstanding Amount(Rs.)"));
				cell26.setCellStyle(cellStyle2);

				HSSFCell cell27 = row3.createCell(7);
				cell27.setCellValue(new HSSFRichTextString("Authorized By"));
				cell27.setCellStyle(cellStyle2);

				HSSFCellStyle styleBed = workbook2.createCellStyle();
				HSSFFont styleBedFont = workbook2.createFont();
				styleBedFont.setFontName(HSSFFont.FONT_ARIAL);
				styleBedFont.setFontHeightInPoints((short) 12);
				styleBedFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				styleBedFont.setColor(HSSFColor.BLACK.index);
				styleBed.setFont(styleBedFont);
							
				int lastRow = sheet1.getLastRowNum() + 1;
				Integer sNo = 0;

				Iterator itr = list.iterator();
				Double totOutStdAmount	=	0.00;
				if (list != null && list.size() > 0) {
					while (itr.hasNext()) {
						sNo = sNo + 1;
						Object obj[] = (Object[]) itr.next();
						Double	outStdAmount	=	0.00;
							if(obj!=null){
							}
							if(obj.length>0 && obj[0]!=null){
								  patientID=obj[0].toString();
						    }else{
							     patientID="";	
					        }
						    if(obj.length>2 && obj[2]!=null){
							     patientName = (String) obj[2];
						    }
						    if(obj.length>3 && obj[3]!=null){
							     patientName	=	patientName + " "+ (String)obj[3];
						    }
						         patientName=patientName;
						    if(obj.length>1 && obj[1]!=null){
							    encounterId	=obj[1].toString();
				           }else{
				        	encounterId="";
					       }
						       
							if(obj.length>4 && obj[4]!=null){
								doctorName =  obj[4].toString();
							}
							if(obj.length>5 && obj[5]!=null){
								doctorName	=	doctorName + " "+ obj[5].toString();
							}
							doctorName=doctorName;
							
							if(obj.length>6 && obj[6]!=null){
							    specialty=obj[6].toString();
						    }else{
						    	specialty="";
						    }
							
							if(obj.length>7 && obj[7]!=null){
								outStdAmount	=	Double.parseDouble(obj[7].toString());
								totOutStdAmount	=	totOutStdAmount+outStdAmount;
								outstandingAmount=df.format(outStdAmount);
							}else{
							outstandingAmount=	"0.00";
							}
							if(obj.length>8 && obj[8]!=null){
						            authorizedBy	=obj[8].toString();
				            }else{
			            	authorizedBy="";
			                }
					   
					    if (outstandingAmount != null && !outstandingAmount.equals("")) {
					    	totOutStdAmount = Double.parseDouble(outstandingAmount)+ totOutStdAmount;
						}
					 
						HSSFRow row13 = sheet1.createRow(lastRow++);
						row13.setHeightInPoints(30);
						

						HSSFCell cell154 = row13.createCell(0);
						cell154.setCellValue(new HSSFRichTextString(sNo.toString()));
						

						HSSFCell cell155 = row13.createCell(1);
						cell155.setCellValue(new HSSFRichTextString(patientID.toString()));
						

						HSSFCell cell156 = row13.createCell(2);
						cell156.setCellValue(new HSSFRichTextString(patientName.toString()));

						HSSFCell cell157 = row13.createCell(3);
						cell157.setCellValue(new HSSFRichTextString(encounterId.toString()));

						HSSFCell cell158 = row13.createCell(4);
						cell158.setCellValue(new HSSFRichTextString(doctorName.toString()));

						HSSFCell cell159 = row13.createCell(5);
						cell159.setCellValue(new HSSFRichTextString(specialty.toString()));

						HSSFCell cell160 = row13.createCell(6);
						cell160.setCellValue(new HSSFRichTextString(outstandingAmount.toString()));

						HSSFCell cell161 = row13.createCell(7);
						cell161.setCellValue(new HSSFRichTextString(authorizedBy.toString()));

					}
				    } else {
					HSSFRow row4 = sheet1.createRow(4);
					row3.setHeightInPoints(30);
					row3.setRowStyle(cellStyle2);

					HSSFCell cell41 = row4.createCell(6);
					cell41.setCellValue(new HSSFRichTextString("No       Data       Available"));
					cell41.setCellStyle(cellStyle2);
				}

				HSSFCellStyle style22 = workbook2.createCellStyle();
				Font fon22t = workbook2.createFont();
				fon22t.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style22.setFont(font);
				style22.setWrapText(false);

				HSSFCellStyle cellStyle22 = workbook2.createCellStyle();
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBottomBorderColor(IndexedColors.BLACK.getIndex());

				HSSFFont hSSFFont22 = workbook2.createFont();
				hSSFFont22.setFontName(HSSFFont.FONT_ARIAL);
				
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle22.setFont(hSSFFont2);
				cellStyle22.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				
				
				cellStyle22.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFRow row35 = sheet1.createRow(lastRow + 1);
				
				row35.setRowStyle(cellStyle2);
				HSSFCell cell157 = row35.createCell(5);
				cell157.setCellValue(new HSSFRichTextString("Total"));
				cell157.setCellStyle(cellStyle2);

				HSSFCell cell158 = row35.createCell(6);
				cell158.setCellValue(new HSSFRichTextString(String.valueOf(totOutStdAmount)));
				cell158.setCellStyle(cellStyle2);
			} catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return workbook2;
		}

		public Workbook generateDailyCollectionReportExcel(ArrayList list,HttpServletRequest request) {
			try {
				
	           
				String patientID                               = "";
				String patientName                             = "";
				String encounterId                             = "";
				String specialty                               = "";
				String billNo                                  = "";
				String deposit                                 = "";
				String settledAgainstBill                      = "";
				String paidAgainstCreditBill                   = "";
				String paidAmount                              = "";
				String paymentMode                             = "";
				String billDate                       		   = "";
				String collectedBy                             = "";
				String invNo                                   = "";
				DecimalFormat df     	                       = new DecimalFormat("#0.00");
				String fromDate1                               = "";
				String toDate1                                 = "";
				
				double Deposit = 0.00;
				double SettledAgainstBill= 0.00;
				double PaidAgainstCreditBill = 0.00;
				double PaidAmount = 0.00;
				

				if (request.getParameter("fromDate") != null) {
					fromDate1 = request.getParameter("fromDate");
				}
				if (request.getParameter("toDate") != null) {
					toDate1 = request.getParameter("toDate");
				}
				String header                                  = "Daily Collection Report";

				HSSFSheet sheet1 = workbook2.createSheet("generateDailyCollectionReportExcel");
				
				sheet1.setColumnWidth(1, 3000);
				sheet1.setColumnWidth(2, 5000);
				sheet1.setColumnWidth(3, 5000);
				sheet1.setColumnWidth(4, 5000);
				sheet1.setColumnWidth(5, 5000);
				sheet1.setColumnWidth(6, 5000);
				sheet1.setColumnWidth(7, 5000);
				sheet1.setColumnWidth(8, 5000);
				sheet1.setColumnWidth(9, 5000);
				sheet1.setColumnWidth(10, 5000);
				sheet1.setColumnWidth(11, 5000);
				sheet1.setColumnWidth(12, 5000);
				sheet1.setColumnWidth(13, 5000);
				sheet1.setColumnWidth(14, 5000);
				

				HSSFRow row1 = sheet1.createRow(1);
				HSSFCell cell1 = row1.createCell(4);
				cell1.setCellValue(new HSSFRichTextString(header));
				HSSFCellStyle cellStyle = workbook2.createCellStyle();
				HSSFFont hSSFFont = workbook2.createFont();
				hSSFFont.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont.setColor(HSSFColor.BLACK.index);
				cellStyle.setFont(hSSFFont);
				cell1.setCellStyle(cellStyle);
				// Style for row12
				HSSFCellStyle cellStyle2 = workbook2.createCellStyle();
				cellStyle2.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setBottomBorderColor(IndexedColors.BLACK.getIndex());//
				HSSFFont hSSFFont2 = workbook2.createFont();
				hSSFFont2.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont2.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle2.setFont(hSSFFont2);
				cellStyle2.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setTopBorderColor(IndexedColors.BLACK.getIndex());

				HSSFCellStyle style = workbook2.createCellStyle();
				Font font = workbook2.createFont();
				font.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style.setFont(font);

				HSSFRow row2 = sheet1.createRow(2);
				row2.setHeightInPoints(40);

				row2.setRowStyle(cellStyle2);
				HSSFCell cell10 = row2.createCell(3);
				cell10.setCellValue(new HSSFRichTextString("From Date"));
				cell10.setCellStyle(cellStyle2);

				HSSFCell cell11 = row2.createCell(4);
				cell11.setCellValue(new HSSFRichTextString(fromDate1.toString()));
				cell11.setCellStyle(cellStyle2);

				HSSFCell cell12 = row2.createCell(5);
				cell12.setCellValue(new HSSFRichTextString("To Date"));
				cell12.setCellStyle(cellStyle2);

				HSSFCell cell13 = row2.createCell(6);
				cell13.setCellValue(new HSSFRichTextString(toDate1.toString()));
				cell13.setCellStyle(cellStyle2);

				HSSFRow row3 = sheet1.createRow(3);
				row3.setHeightInPoints(30);
				row3.setRowStyle(cellStyle2);

				HSSFCell cell20 = row3.createCell(0);
				cell20.setCellValue(new HSSFRichTextString("S.No"));
				cell20.setCellStyle(cellStyle2);

				HSSFCell cell21 = row3.createCell(1);
				cell21.setCellValue(new HSSFRichTextString("Patient ID"));
				cell21.setCellStyle(cellStyle2);

				HSSFCell cell22 = row3.createCell(2);
				cell22.setCellValue(new HSSFRichTextString("Patient Name"));
				cell22.setCellStyle(cellStyle2);

				HSSFCell cell23 = row3.createCell(3);
				cell23.setCellValue(new HSSFRichTextString("Encounter ID"));
				cell23.setCellStyle(cellStyle2);

				HSSFCell cell24 = row3.createCell(4);
				cell24.setCellValue(new HSSFRichTextString("Specilalty"));
				cell24.setCellStyle(cellStyle2);

				HSSFCell cell25 = row3.createCell(5);
				cell25.setCellValue(new HSSFRichTextString("Bill No"));
				cell25.setCellStyle(cellStyle2);

				HSSFCell cell26 = row3.createCell(6);
				cell26.setCellValue(new HSSFRichTextString("Deposit (Rs.)"));
				cell26.setCellStyle(cellStyle2);

				HSSFCell cell27 = row3.createCell(7);
				cell27.setCellValue(new HSSFRichTextString("Settled Against Bill(Rs.)"));
				cell27.setCellStyle(cellStyle2);
				
				HSSFCell cell28 = row3.createCell(8);
				cell28.setCellValue(new HSSFRichTextString("Paid Against Credit Bill(Rs.)"));
				cell28.setCellStyle(cellStyle2);
				
				HSSFCell cell29 = row3.createCell(9);
				cell29.setCellValue(new HSSFRichTextString("Paid Amount(Rs.)"));
				cell29.setCellStyle(cellStyle2);
				
				HSSFCell cell30 = row3.createCell(10);
				cell30.setCellValue(new HSSFRichTextString("Payment Mode"));
				cell30.setCellStyle(cellStyle2);
				
				HSSFCell cell31 = row3.createCell(11);
				cell31.setCellValue(new HSSFRichTextString("Bill Date"));
				cell31.setCellStyle(cellStyle2);
				
				HSSFCell cell32 = row3.createCell(12);
				cell32.setCellValue(new HSSFRichTextString("Collected By"));
				cell32.setCellStyle(cellStyle2);
				
				HSSFCell cell33 = row3.createCell(13);
				cell33.setCellValue(new HSSFRichTextString("Inv No(SAP)"));
				cell33.setCellStyle(cellStyle2);
				
				
				HSSFCellStyle styleBed = workbook2.createCellStyle();
				HSSFFont styleBedFont = workbook2.createFont();
				styleBedFont.setFontName(HSSFFont.FONT_ARIAL);
				styleBedFont.setFontHeightInPoints((short) 12);
				styleBedFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				styleBedFont.setColor(HSSFColor.BLACK.index);
				styleBed.setFont(styleBedFont);
							
				int lastRow = sheet1.getLastRowNum() + 1;
				Integer sNo = 0;
				
				if(list!=null && list.size()>0){ 
						for (int i = 0; i <list.size(); i++){
							sNo = sNo + 1;
							DailyCollectionVO vo	=	(DailyCollectionVO)list.get(i);	
					  	if(vo!=null){
						}else{
						}
				        if(vo.getPatientId()!=null && !vo.getPatientId().equals("")){
							patientID=vo.getPatientId();
						}else{
							patientID="";
						}if(vo.getPatName()!=null && !vo.getPatName().equals("")){
							patientName=vo.getPatName();
						}else{
							patientName="";
						}if(vo.getEpisodeId()!=null && !vo.getEpisodeId().equals("")){
						encounterId=vo.getEpisodeId();
						}else{
							encounterId="";
						}if(vo.getSpeciality()!=null && !vo.getSpeciality().equals("")){
							specialty=vo.getSpeciality();
						}else{
							specialty="";
						}if(vo.getBillNO()!=null && !vo.getBillNO().equals("")){
							billNo=vo.getBillNO();
						}else{
							billNo="";
						}if(vo.getDeposit()!=null){
							deposit=df.format(vo.getDeposit());
						}else{
							deposit="0.00";
						}if(vo.getInComingPay()!=null){
							settledAgainstBill=df.format(vo.getInComingPay());
						}else{
							settledAgainstBill="0.00";
						}if(vo.getCreditPay()!=null){
							paidAgainstCreditBill=df.format(vo.getCreditPay());
						}else{
							paidAgainstCreditBill="0.00";
						}if(vo.getPaidAmount()!=null){
							paidAmount=df.format(vo.getPaidAmount());
						}else{
							paidAmount="0.00";
						}if(vo.getPaymentMode()!=null){
							paymentMode=vo.getPaymentMode();
						}else{
							paymentMode="";
						}if(vo.getBillDate()!=null){
							billDate=vo.getBillDate();
						}else{
							billDate="";
						}
					if(vo.getUserName()!=null){
						collectedBy=vo.getUserName();
						}else{
							collectedBy="";
						}if(vo.getInvoiceBillNo()!=null){
							invNo=vo.getInvoiceBillNo();
						}else{
							invNo="";	
						}
		 		
					    if (deposit != null && !deposit.equals("")) {
					    	Deposit = Double.parseDouble(deposit)+ Deposit;
						}
					    if (settledAgainstBill != null && !settledAgainstBill.equals("")) {
					    	SettledAgainstBill = Double.parseDouble(settledAgainstBill) + SettledAgainstBill;
						}
					    if (paidAgainstCreditBill != null && !paidAgainstCreditBill.equals("")) {
					    	PaidAgainstCreditBill = Double.parseDouble(paidAgainstCreditBill) + PaidAgainstCreditBill;
						}
					    if (paidAmount != null && !paidAmount.equals("")) {
					    	PaidAmount = Double.parseDouble(paidAmount) + PaidAmount;
						}
					   
						HSSFRow row13 = sheet1.createRow(lastRow++);
						row13.setHeightInPoints(30);

						HSSFCell cell154 = row13.createCell(0);
						cell154.setCellValue(new HSSFRichTextString(sNo.toString()));

						HSSFCell cell155 = row13.createCell(1);
						cell155.setCellValue(new HSSFRichTextString(patientID.toString()));

						HSSFCell cell156 = row13.createCell(2);
						cell156.setCellValue(new HSSFRichTextString(patientName.toString()));

						HSSFCell cell157 = row13.createCell(3);
						cell157.setCellValue(new HSSFRichTextString(encounterId.toString()));

						HSSFCell cell158 = row13.createCell(4);
						cell158.setCellValue(new HSSFRichTextString(specialty.toString()));

						HSSFCell cell159 = row13.createCell(5);
						cell159.setCellValue(new HSSFRichTextString(billNo.toString()));

						HSSFCell cell160 = row13.createCell(6);
						cell160.setCellValue(new HSSFRichTextString(deposit.toString()));

						HSSFCell cell161 = row13.createCell(7);
						cell161.setCellValue(new HSSFRichTextString(settledAgainstBill.toString()));
						
						HSSFCell cell162 = row13.createCell(8);
						cell162.setCellValue(new HSSFRichTextString(paidAgainstCreditBill.toString()));
						
						HSSFCell cell163 = row13.createCell(9);
						cell163.setCellValue(new HSSFRichTextString(paidAmount.toString()));
						
						HSSFCell cell164 = row13.createCell(10);
						cell164.setCellValue(new HSSFRichTextString(paymentMode.toString()));
						
						HSSFCell cell165 = row13.createCell(11);
						cell165.setCellValue(new HSSFRichTextString(billDate.toString()));
						
						HSSFCell cell166 = row13.createCell(12);
						cell166.setCellValue(new HSSFRichTextString(collectedBy.toString()));
						
						HSSFCell cell167= row13.createCell(13);
						cell167.setCellValue(new HSSFRichTextString(invNo.toString()));
						}	
				        } 

				HSSFCellStyle style22 = workbook2.createCellStyle();
				Font fon22t = workbook2.createFont();
				fon22t.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style22.setFont(font);
				style22.setWrapText(false);

				HSSFCellStyle cellStyle22 = workbook2.createCellStyle();
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBottomBorderColor(IndexedColors.BLACK.getIndex());

				HSSFFont hSSFFont22 = workbook2.createFont();
				hSSFFont22.setFontName(HSSFFont.FONT_ARIAL);
				
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle22.setFont(hSSFFont2);
				cellStyle22.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				
				
				cellStyle22.setTopBorderColor(IndexedColors.BLACK.getIndex());
				
				HSSFRow row35 = sheet1.createRow(lastRow + 1);
				
				row35.setRowStyle(cellStyle2);
				HSSFCell cell157 = row35.createCell(5);
				cell157.setCellValue(new HSSFRichTextString("Grand Total"));
				cell157.setCellStyle(cellStyle2);

				HSSFCell cell158 = row35.createCell(6);
				cell158.setCellValue(new HSSFRichTextString(String.valueOf(Deposit)));
				cell158.setCellStyle(cellStyle2);
				
				HSSFCell cell159 = row35.createCell(7);
				cell159.setCellValue(new HSSFRichTextString(String.valueOf(SettledAgainstBill)));
				cell159.setCellStyle(cellStyle2);
				
				HSSFCell cell160 = row35.createCell(8);
				cell160.setCellValue(new HSSFRichTextString(String.valueOf(PaidAgainstCreditBill)));
				cell160.setCellStyle(cellStyle2);
				
				HSSFCell cell161 = row35.createCell(9);
				cell161.setCellValue(new HSSFRichTextString(String.valueOf(PaidAmount)));
				cell161.setCellStyle(cellStyle2);
			} catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return workbook2;
		}
		@SuppressWarnings("rawtypes")
		public HSSFWorkbook generateComplaintGivenBetweenPeriodOfTimeExcel(ArrayList list,HttpServletRequest request){
			log.info("-----: generateComplaintGivenBetweenPeriodOfTimeExcel Method :-----");
			try{
				log.info("------------------generateComplaintGivenBetweenPeriodOfTimeExcel method-------------------------");
			
				String	ComplaintNo		=	"";
				String	ComplaintDesc		=	"";
				String	FromDept		=	"";
				String	ComplaintGivenBy		=	"";
				String	ToDept		=	"";
				String	RecorderdDateTime		=	"";
				String  ResolvedDateTime		=	"";
				String	TatDiff		=	"";
				String	Remarks		=	"";
				String  Status      ="";
				String  StatusRemarks ="";
			    String UpdatedBy="";
			    String UpdatedDateTime="";
			    String InprocessBy="";
			    String PendingBy="";
			    String PendingWithVendor="";
			    String CloseBy="";
			    
				String fromDate1				=	"";
	    		String toDate1					=	"";
	    	   
	    		if(request.getParameter("fromDate")!=null){
	    			fromDate1		=	request.getParameter("fromDate");
	    		}
	    		if(request.getParameter("toDate")!=null){
	    			toDate1			=	request.getParameter("toDate");
	    		}
	    		
			
			String 	header			=	"COMPLAINT GIVEN BETWEEN PERIOD OF TIME";	
		
				HSSFSheet sheet1 = workbook2.createSheet("COMPLAINT GIVEN BETWEEN PERIOD OF TIME");
				sheet1.setColumnWidth(1, 3000);
				sheet1.setColumnWidth(2, 4000);
				sheet1.setColumnWidth(3, 8000);
				sheet1.setColumnWidth(5, 12000);
				sheet1.setColumnWidth(4, 12000);
				sheet1.setColumnWidth(6, 10000);
				sheet1.setColumnWidth(7, 8000);
				sheet1.setColumnWidth(8, 8000);
				sheet1.setColumnWidth(9, 7000);
				sheet1.setColumnWidth(10, 8000);
				sheet1.setColumnWidth(11, 5000);
				sheet1.setColumnWidth(12, 8000);
				sheet1.setColumnWidth(13, 10000);
				sheet1.setColumnWidth(14, 8000);
				sheet1.setColumnWidth(15, 8000);
				sheet1.setColumnWidth(16, 8000);
				sheet1.setColumnWidth(17, 8000);
				
				HSSFRow row1 = sheet1.createRow(1);
				HSSFCell cell1 = row1.createCell(4);
				cell1.setCellValue(new HSSFRichTextString(header));
				HSSFCellStyle cellStyle = workbook2.createCellStyle();
				HSSFFont hSSFFont = workbook2.createFont();
				hSSFFont.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont.setColor(HSSFColor.BLACK.index);
				cellStyle.setFont(hSSFFont);
				cell1.setCellStyle(cellStyle);
				HSSFCellStyle cellStyle2 = workbook2.createCellStyle();
				cellStyle2.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setBottomBorderColor(IndexedColors.BLACK.getIndex());
				HSSFFont hSSFFont2 = workbook2.createFont();
				hSSFFont2.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont2.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle2.setFont(hSSFFont2);
				cellStyle2.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setTopBorderColor(IndexedColors.BLACK.getIndex());
				
				HSSFCellStyle style = workbook2.createCellStyle();
				Font font = workbook2.createFont();
				font.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style.setFont(font);
				
				HSSFRow row2=sheet1.createRow(2);
				row2.setHeightInPoints(30);
				row2.setRowStyle(cellStyle2);
				
				HSSFCell cell12 = row2.createCell(3);
				cell12.setCellValue(new HSSFRichTextString("From Date"));
				cell12.setCellStyle(cellStyle2);
				
				HSSFCell cell13 = row2.createCell(4);
				cell13.setCellValue(new HSSFRichTextString(fromDate1.toString()));
				cell13.setCellStyle(cellStyle2);
				
				HSSFCell cell14 = row2.createCell(5);
				cell14.setCellValue(new HSSFRichTextString("To Date"));
				cell14.setCellStyle(cellStyle2);
				
				HSSFCell cell15 = row2.createCell(6);
				cell15.setCellValue(new HSSFRichTextString(toDate1.toString()));
				cell15.setCellStyle(cellStyle2);
				
				HSSFRow row3=sheet1.createRow(3);
				row3.setHeightInPoints(30);
				row3.setRowStyle(cellStyle2);
			
				HSSFCell cell16 = row3.createCell(1);
				cell16.setCellValue(new HSSFRichTextString("SNo"));
				cell16.setCellStyle(cellStyle2);
				
				HSSFCell cell17 = row3.createCell(2);
				cell17.setCellValue(new HSSFRichTextString("Complaint No"));
				cell17.setCellStyle(cellStyle2);
				
				HSSFCell cell18 = row3.createCell(3);
				cell18.setCellValue(new HSSFRichTextString("Complaint Desc"));
				cell18.setCellStyle(cellStyle2);
				
	  			HSSFCell cell19 = row3.createCell(4);
				cell19.setCellValue(new HSSFRichTextString("From Department"));
				cell19.setCellStyle(cellStyle2);
				
				HSSFCell cell20 = row3.createCell(5);
				cell20.setCellValue(new HSSFRichTextString("To Department"));
				cell20.setCellStyle(cellStyle2);
				
				HSSFCell cell21 = row3.createCell(6);
				cell21.setCellValue(new HSSFRichTextString("Complaint Given By"));
				cell21.setCellStyle(cellStyle2);
				
				HSSFCell cell22 = row3.createCell(7);
				cell22.setCellValue(new HSSFRichTextString("Recorded Date & Time"));
				cell22.setCellStyle(cellStyle2);
				
				HSSFCell cell23 = row3.createCell(8);
				cell23.setCellValue(new HSSFRichTextString("Resolved Date & Time"));
				cell23.setCellStyle(cellStyle2);
				
				HSSFCell cell24 = row3.createCell(9);
				cell24.setCellValue(new HSSFRichTextString("TAT Difference "));
				cell24.setCellStyle(cellStyle2);
				
				HSSFCell cell25 = row3.createCell(10);
				cell25.setCellValue(new HSSFRichTextString("Complaint Remarks"));
				cell25.setCellStyle(cellStyle2);
				
				HSSFCell cell26 = row3.createCell(11);
				cell26.setCellValue(new HSSFRichTextString("Status"));
				cell26.setCellStyle(cellStyle2);
				

				HSSFCell cell27 = row3.createCell(12);
				cell27.setCellValue(new HSSFRichTextString("Status Remarks"));
				cell27.setCellStyle(cellStyle2);
				
				HSSFCell cell28 = row3.createCell(13);
				cell28.setCellValue(new HSSFRichTextString("Updated By"));
				cell28.setCellStyle(cellStyle2);
				
				HSSFCell cell29 = row3.createCell(14);
				cell29.setCellValue(new HSSFRichTextString("Updated Date Time"));
				cell29.setCellStyle(cellStyle2);
				
				HSSFCell cell30 = row3.createCell(15);
				cell30.setCellValue(new HSSFRichTextString("InProcess By"));
				cell30.setCellStyle(cellStyle2);
				
				HSSFCell cell31 = row3.createCell(16);
				cell31.setCellValue(new HSSFRichTextString("Pending By"));
				cell31.setCellStyle(cellStyle2);
				
				HSSFCell cell32 = row3.createCell(17);
				cell32.setCellValue(new HSSFRichTextString("Pending With Vendor By"));
				cell32.setCellStyle(cellStyle2);
				
				HSSFCell cell33 = row3.createCell(18);
				cell33.setCellValue(new HSSFRichTextString("Close By"));
				cell33.setCellStyle(cellStyle2);
				
				HSSFCellStyle styleBed=workbook2.createCellStyle();
				HSSFFont styleBedFont = workbook2.createFont();
				styleBedFont.setFontName(HSSFFont.FONT_ARIAL);
				styleBedFont.setFontHeightInPoints((short) 12);
				styleBedFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				styleBedFont.setColor(HSSFColor.BLACK.index);
				styleBed.setFont(styleBedFont);
				
				int lastRow=sheet1.getLastRowNum()+1;
				Integer sNo=0;
				Iterator itr= list.iterator();
				if(list!=null && list.size()>0){
					
					while(itr.hasNext()){
						sNo = sNo+1;
						Object obj[]	=	(Object[])itr.next();
						if(obj!=null){
							if(obj.length>0 && obj[0]!=null){
								ComplaintNo=obj[0].toString();
							}
							if(obj.length>1 && obj[1]!=null){
								ComplaintDesc=obj[1].toString();
							}
							if(obj.length>2 && obj[2]!=null){
							FromDept=obj[2].toString();
							}
	                       if(obj.length>3 && obj[3]!=null){
								ToDept=obj[3].toString();
							}
							if(obj.length>4 && obj[4]!=null){
								ComplaintGivenBy=obj[4].toString();
							}
							if(obj.length>5 && obj[5]!=null){
								RecorderdDateTime=obj[5].toString();
							}
							if(obj.length>6 && obj[6]!=null){
								ResolvedDateTime=obj[6].toString();
							}
							if(obj.length>7 && obj[7]!=null){
								TatDiff=obj[7].toString();
							}
							if(obj.length>8 && obj[8]!=null){
								Remarks=obj[8].toString();
							}
							if(obj.length>9 && obj[9]!=null){
								Status=obj[9].toString();
							}
							if(obj.length>10 && obj[10]!=null){
								StatusRemarks=obj[10].toString();
							}
							if(obj.length>11 && obj[11]!=null){
								UpdatedBy=obj[11].toString();
							}
							if(obj.length>12 && obj[12]!=null){
								UpdatedDateTime=obj[12].toString();
							}
							if(obj.length>13 && obj[13]!=null){
								InprocessBy=obj[13].toString();
							}
							if(obj.length>14 && obj[14]!=null){
								PendingBy=obj[14].toString();
							}
							if(obj.length>15 && obj[15]!=null){
								PendingWithVendor=obj[15].toString();
							}
							if(obj.length>16 && obj[16]!=null){
								CloseBy=obj[16].toString();
							}
						}
					
						HSSFRow row13=sheet1.createRow(lastRow++);
						row13.setHeightInPoints(30);
						
						HSSFCell cell154 = row13.createCell(1);
						cell154.setCellValue(new HSSFRichTextString(sNo.toString()));
						
						HSSFCell cell155 = row13.createCell(2);
						cell155.setCellValue(new HSSFRichTextString(ComplaintNo.toString()));
						
						HSSFCell cell156 = row13.createCell(3);
						cell156.setCellValue(new HSSFRichTextString(ComplaintDesc.toString()));
				
						HSSFCell cell157 = row13.createCell(4);
						cell157.setCellValue(new HSSFRichTextString(FromDept.toString()));
						
						HSSFCell cell158 = row13.createCell(5);
						cell158.setCellValue(new HSSFRichTextString(ToDept.toString()));
						
						HSSFCell cell159 = row13.createCell(6);
						cell159.setCellValue(new HSSFRichTextString(ComplaintGivenBy.toString()));
						
						HSSFCell cell160 = row13.createCell(7);
						cell160.setCellValue(new HSSFRichTextString(RecorderdDateTime.toString()));
						
						HSSFCell cell161 = row13.createCell(8);
						cell161.setCellValue(new HSSFRichTextString(ResolvedDateTime.toString()));
						
						HSSFCell cell162 = row13.createCell(9);
						cell162.setCellValue(new HSSFRichTextString(TatDiff.toString()));
						
						HSSFCell cell163 = row13.createCell(10);
						cell163.setCellValue(new HSSFRichTextString(Remarks.toString()));
						
						HSSFCell cell164 = row13.createCell(11);
						cell164.setCellValue(new HSSFRichTextString(Status.toString()));
						
						HSSFCell cell165 = row13.createCell(12);
						cell165.setCellValue(new HSSFRichTextString(StatusRemarks.toString()));
						
						HSSFCell cell166 = row13.createCell(13);
						cell166.setCellValue(new HSSFRichTextString(UpdatedBy.toString()));
		
						HSSFCell cell167 = row13.createCell(14);
						cell167.setCellValue(new HSSFRichTextString(UpdatedDateTime.toString()));
						
						HSSFCell cell168 = row13.createCell(15);
						cell168.setCellValue(new HSSFRichTextString(InprocessBy.toString()));
						
						HSSFCell cell169 = row13.createCell(16);
						cell169.setCellValue(new HSSFRichTextString(PendingBy.toString()));
						
						HSSFCell cell170 = row13.createCell(17);
						cell170.setCellValue(new HSSFRichTextString(PendingWithVendor.toString()));
						
						HSSFCell cell171 = row13.createCell(18);
						cell171.setCellValue(new HSSFRichTextString(CloseBy.toString()));
					}
				}else{
					HSSFRow row4=sheet1.createRow(4);
					row3.setHeightInPoints(30);
					row3.setRowStyle(cellStyle2);
					
					HSSFCell cell34=row4.createCell(6);
					cell34.setCellValue(new HSSFRichTextString("No Data Available"));
					cell34.setCellStyle(cellStyle2);
				}
				HSSFCellStyle style22 = workbook2.createCellStyle();
				Font fon22t = workbook2.createFont();
				fon22t.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style22.setFont(font);
				style22.setWrapText(false);
				
				HSSFCellStyle cellStyle22 = workbook2.createCellStyle();
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBottomBorderColor(IndexedColors.BLACK.getIndex());
				
				HSSFFont hSSFFont22 = workbook2.createFont();
				hSSFFont22.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle22.setFont(hSSFFont2);
				cellStyle22.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setTopBorderColor(IndexedColors.BLACK.getIndex());	
				HSSFRow row35 = sheet1.createRow(lastRow+1);
				row35.setRowStyle(cellStyle22);
				
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return workbook2;
		}	
		@SuppressWarnings("rawtypes")
		public HSSFWorkbook generateBioMedicalReportExcel(ArrayList list,HttpServletRequest request){
			log.info("-----: generateBioMedicalReportExcel Method :-----");
			try{
				log.info("------------------generateBioMedicalReportExcel method-------------------------");
			
				
				String	ComplaintNo		=	"";
				String	ComplaintDesc		=	"";
				String	FromDept		=	"";
				String	ComplaintGivenBy		=	"";
				String	ToDept		=	"";
				String	RecorderdDateTime		=	"";
				String  ResolvedDateTime		=	"";
				String	TatDiff		=	"";
				String	EquipmentDesc		=	"";
				String	Status		=	"";
				String	ComplaintRemarks		=	"";
				String	StatusRemarks		=	"";
				
				String fromDate1				=	"";
	    		String toDate1					=	"";
	    	   
	    		if(request.getParameter("fromDate")!=null){
	    			fromDate1		=	request.getParameter("fromDate");
	    		}
	    		if(request.getParameter("toDate")!=null){
	    			toDate1			=	request.getParameter("toDate");
	    		}
	    		
	 			
			String 	header			=	"BIO MEDICAL REPORT";	
			
				HSSFSheet sheet1 = workbook2.createSheet("BIO MEDICAL REPORT");
				sheet1.setColumnWidth(1, 2000);
				sheet1.setColumnWidth(2, 4000);
				sheet1.setColumnWidth(3, 8000);
				sheet1.setColumnWidth(5, 12000);
				sheet1.setColumnWidth(4, 12000);
				sheet1.setColumnWidth(6, 12000);
				sheet1.setColumnWidth(7, 8000);
				sheet1.setColumnWidth(8, 7000);
				sheet1.setColumnWidth(9, 8000);
				sheet1.setColumnWidth(10, 7000);
				sheet1.setColumnWidth(11, 7000);
				sheet1.setColumnWidth(12, 5000);
				sheet1.setColumnWidth(13, 8000);
				sheet1.setColumnWidth(14, 8000);
				
				HSSFRow row1 = sheet1.createRow(1);
				HSSFCell cell1 = row1.createCell(4);
				cell1.setCellValue(new HSSFRichTextString(header));
				HSSFCellStyle cellStyle = workbook2.createCellStyle();
				HSSFFont hSSFFont = workbook2.createFont();
				hSSFFont.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont.setColor(HSSFColor.BLACK.index);
				cellStyle.setFont(hSSFFont);
				cell1.setCellStyle(cellStyle);
				HSSFCellStyle cellStyle2 = workbook2.createCellStyle();
				cellStyle2.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setBottomBorderColor(IndexedColors.BLACK.getIndex());
				HSSFFont hSSFFont2 = workbook2.createFont();
				hSSFFont2.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont2.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle2.setFont(hSSFFont2);
				cellStyle2.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setTopBorderColor(IndexedColors.BLACK.getIndex());
				
				HSSFCellStyle style = workbook2.createCellStyle();
				Font font = workbook2.createFont();
				font.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style.setFont(font);
				
				HSSFRow row2=sheet1.createRow(2);
				row2.setHeightInPoints(30);
				row2.setRowStyle(cellStyle2);
				
				
				HSSFCell cell12 = row2.createCell(3);
				cell12.setCellValue(new HSSFRichTextString("From Date"));
				cell12.setCellStyle(cellStyle2);
				
				HSSFCell cell13 = row2.createCell(4);
				cell13.setCellValue(new HSSFRichTextString(fromDate1.toString()));
				cell13.setCellStyle(cellStyle2);
				
				HSSFCell cell14 = row2.createCell(5);
				cell14.setCellValue(new HSSFRichTextString("To Date"));
				cell14.setCellStyle(cellStyle2);
				
				HSSFCell cell15 = row2.createCell(6);
				cell15.setCellValue(new HSSFRichTextString(toDate1.toString()));
				cell15.setCellStyle(cellStyle2);
				
				HSSFRow row3=sheet1.createRow(3);
				row3.setHeightInPoints(30);
				row3.setRowStyle(cellStyle2);
			
				HSSFCell cell16 = row3.createCell(1);
				cell16.setCellValue(new HSSFRichTextString("SNo"));
				cell16.setCellStyle(cellStyle2);
				
				HSSFCell cell17 = row3.createCell(2);
				cell17.setCellValue(new HSSFRichTextString("Complaint No"));
				cell17.setCellStyle(cellStyle2);
				
				HSSFCell cell18 = row3.createCell(3);
				cell18.setCellValue(new HSSFRichTextString("Complaint Desc"));
				cell18.setCellStyle(cellStyle2);
				
	  			HSSFCell cell19 = row3.createCell(4);
				cell19.setCellValue(new HSSFRichTextString("From Department"));
				cell19.setCellStyle(cellStyle2);
				
				HSSFCell cell20 = row3.createCell(5);
				cell20.setCellValue(new HSSFRichTextString("To Department"));
				cell20.setCellStyle(cellStyle2);
				
				HSSFCell cell21 = row3.createCell(6);
				cell21.setCellValue(new HSSFRichTextString("Equipment Description"));
				cell21.setCellStyle(cellStyle2);
				
				HSSFCell cell22 = row3.createCell(7);
				cell22.setCellValue(new HSSFRichTextString("Complaint Given By"));
				cell22.setCellStyle(cellStyle2);
				
				HSSFCell cell23 = row3.createCell(8);
				cell23.setCellValue(new HSSFRichTextString("Recorded Date & Time"));
				cell23.setCellStyle(cellStyle2);
				
				HSSFCell cell24 = row3.createCell(9);
				cell24.setCellValue(new HSSFRichTextString("Resolved Date & Time"));
				cell24.setCellStyle(cellStyle2);
				
				HSSFCell cell25 = row3.createCell(10);
				cell25.setCellValue(new HSSFRichTextString("TAT Difference "));
				cell25.setCellStyle(cellStyle2);
			
				HSSFCell cell26 = row3.createCell(11);
				cell26.setCellValue(new HSSFRichTextString("Status"));
				cell26.setCellStyle(cellStyle2);
				
				HSSFCell cell27 = row3.createCell(12);
				cell27.setCellValue(new HSSFRichTextString("Complaint Remarks"));
				cell27.setCellStyle(cellStyle2);
				
				HSSFCell cell28 = row3.createCell(13);
				cell28.setCellValue(new HSSFRichTextString("Status Remarks"));
				cell28.setCellStyle(cellStyle2);
				
				
				HSSFCellStyle styleBed=workbook2.createCellStyle();
				HSSFFont styleBedFont = workbook2.createFont();
				styleBedFont.setFontName(HSSFFont.FONT_ARIAL);
				styleBedFont.setFontHeightInPoints((short) 12);
				styleBedFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				styleBedFont.setColor(HSSFColor.BLACK.index);
				styleBed.setFont(styleBedFont);
				
				int lastRow=sheet1.getLastRowNum()+1;
				Integer sNo=0;
				Iterator itr= list.iterator();
				if(list!=null && list.size()>0){
				
					while(itr.hasNext()){
						sNo = sNo+1;
						Object obj[]	=	(Object[])itr.next();
						if(obj!=null){
							if(obj.length>0 && obj[0]!=null){
								ComplaintNo=obj[0].toString();
							}
							if(obj.length>1 && obj[1]!=null){
								ComplaintDesc=obj[1].toString();
							}
							if(obj.length>2 && obj[2]!=null){
								FromDept=obj[2].toString();
							}
							if(obj.length>3 && obj[3]!=null){
								
								ToDept=obj[3].toString();
							}
							if(obj.length>4 && obj[4]!=null){
								EquipmentDesc=obj[4].toString();
							}
							if(obj.length>5 && obj[5]!=null){
								ComplaintGivenBy=obj[5].toString();
							}
							if(obj.length>6 && obj[6]!=null){
								RecorderdDateTime=obj[6].toString();
							}
							if(obj.length>7 && obj[7]!=null){
								ResolvedDateTime=obj[7].toString();
							}
							if(obj.length>8 && obj[8]!=null){
								TatDiff=obj[8].toString();
							}
							if(obj.length>9 && obj[9]!=null){
								Status=obj[9].toString();
							}
							if(obj.length>10 && obj[10]!=null){
								ComplaintRemarks=obj[10].toString();
							}
							if(obj.length>11 && obj[11]!=null){
								StatusRemarks=obj[11].toString();
							}
							
							
						}
					

						HSSFRow row13=sheet1.createRow(lastRow++);
						row13.setHeightInPoints(30);
						
						HSSFCell cell154 = row13.createCell(1);
						cell154.setCellValue(new HSSFRichTextString(sNo.toString()));
						
						HSSFCell cell155 = row13.createCell(2);
						cell155.setCellValue(new HSSFRichTextString(ComplaintNo.toString()));
						
						HSSFCell cell156 = row13.createCell(3);
						cell156.setCellValue(new HSSFRichTextString(ComplaintDesc.toString()));
				
						HSSFCell cell157 = row13.createCell(4);
						cell157.setCellValue(new HSSFRichTextString(FromDept.toString()));
						
						HSSFCell cell158 = row13.createCell(5);
						cell158.setCellValue(new HSSFRichTextString(ToDept.toString()));
						
						HSSFCell cell159 = row13.createCell(6);
						cell159.setCellValue(new HSSFRichTextString(EquipmentDesc.toString()));
						
						HSSFCell cell160 = row13.createCell(7);
						cell160.setCellValue(new HSSFRichTextString(ComplaintGivenBy.toString()));
						
						HSSFCell cell161 = row13.createCell(8);
						cell161.setCellValue(new HSSFRichTextString(RecorderdDateTime.toString()));
						
						HSSFCell cell162 = row13.createCell(9);
						cell162.setCellValue(new HSSFRichTextString(ResolvedDateTime.toString()));
						
						HSSFCell cell163 = row13.createCell(10);
						cell163.setCellValue(new HSSFRichTextString(TatDiff.toString()));
		
						HSSFCell cell164 = row13.createCell(11);
						cell164.setCellValue(new HSSFRichTextString(Status.toString()));
						
						HSSFCell cell165 = row13.createCell(12);
						cell165.setCellValue(new HSSFRichTextString(ComplaintRemarks.toString()));
						
						HSSFCell cell166 = row13.createCell(13);
						cell166.setCellValue(new HSSFRichTextString(StatusRemarks.toString()));
						
						
					}
				}else{
					HSSFRow row4=sheet1.createRow(4);
					row3.setHeightInPoints(30);
					row3.setRowStyle(cellStyle2);
					
					HSSFCell cell31=row4.createCell(6);
					cell31.setCellValue(new HSSFRichTextString("No Data Available"));
					cell31.setCellStyle(cellStyle2);
				}
				HSSFCellStyle style22 = workbook2.createCellStyle();
				Font fon22t = workbook2.createFont();
				fon22t.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style22.setFont(font);
				style22.setWrapText(false);
				
				HSSFCellStyle cellStyle22 = workbook2.createCellStyle();
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBottomBorderColor(IndexedColors.BLACK.getIndex());
				
				HSSFFont hSSFFont22 = workbook2.createFont();
				hSSFFont22.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle22.setFont(hSSFFont2);
				cellStyle22.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setTopBorderColor(IndexedColors.BLACK.getIndex());			
			
				HSSFRow row35 = sheet1.createRow(lastRow+1);
				row35.setRowStyle(cellStyle22);
				

			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return workbook2;
		}
		@SuppressWarnings("rawtypes")
		public HSSFWorkbook generateComplaintCancelledReportExcel(ArrayList list,HttpServletRequest request){
			log.info("-----: generateComplaintCancelledReportExcel Method :-----");
			try{
				log.info("------------------generateComplaintCancelledReportExcel method-------------------------");
				
				String	ComplaintNo		=	"";
				String	ComplaintDesc		=	"";
				String	FromDepartment		=	"";
				String	ComplaintGivenBy		=	"";
				String	ToDepartment		=	"";
				String	RecorderdDateTime		=	"";
				String	Status		=	"";
				String	CancelledBy		=	"";
				String	EquipmentDescription		=	"";
				String	Remarks		=	"";
				String CancelledDate="";
				
				String fromDate1				=	"";
	    		String toDate1					=	"";
	    	  
	    		if(request.getParameter("fromDate")!=null){
	    			fromDate1		=	request.getParameter("fromDate");
	    		}
	    		if(request.getParameter("toDate")!=null){
	    			toDate1			=	request.getParameter("toDate");
	    		}
	    	
	 			
			String 	header			=	"COMPLAINT CANCELLED REPORT";	
				HSSFSheet sheet1 = workbook2.createSheet("COMPLAINT CANCELLED REPORT");
				sheet1.setColumnWidth(1, 3000);
				sheet1.setColumnWidth(2, 3000);
				sheet1.setColumnWidth(3, 9000);
				sheet1.setColumnWidth(5, 9000);
				sheet1.setColumnWidth(4, 9000);
				sheet1.setColumnWidth(6, 9000);
				sheet1.setColumnWidth(7, 8000);
				sheet1.setColumnWidth(8, 7000);
				sheet1.setColumnWidth(9, 3000);
				sheet1.setColumnWidth(10, 9000);
				sheet1.setColumnWidth(11, 8000);
				
				HSSFRow row1 = sheet1.createRow(1);
				HSSFCell cell1 = row1.createCell(4);
				cell1.setCellValue(new HSSFRichTextString(header));
				HSSFCellStyle cellStyle = workbook2.createCellStyle();
				HSSFFont hSSFFont = workbook2.createFont();
				hSSFFont.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont.setColor(HSSFColor.BLACK.index);
				cellStyle.setFont(hSSFFont);
				cell1.setCellStyle(cellStyle);
				HSSFCellStyle cellStyle2 = workbook2.createCellStyle();
				cellStyle2.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setBottomBorderColor(IndexedColors.BLACK.getIndex());
				HSSFFont hSSFFont2 = workbook2.createFont();
				hSSFFont2.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont2.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle2.setFont(hSSFFont2);
				cellStyle2.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setTopBorderColor(IndexedColors.BLACK.getIndex());
				
				HSSFCellStyle style = workbook2.createCellStyle();
				Font font = workbook2.createFont();
				font.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style.setFont(font);
				
				HSSFRow row2=sheet1.createRow(2);
				row2.setHeightInPoints(30);
				row2.setRowStyle(cellStyle2);
				
				HSSFCell cell12 = row2.createCell(3);
				cell12.setCellValue(new HSSFRichTextString("From Date"));
				cell12.setCellStyle(cellStyle2);
				
				HSSFCell cell13 = row2.createCell(4);
				cell13.setCellValue(new HSSFRichTextString(fromDate1.toString()));
				cell13.setCellStyle(cellStyle2);
				
				HSSFCell cell14 = row2.createCell(5);
				cell14.setCellValue(new HSSFRichTextString("To Date"));
				cell14.setCellStyle(cellStyle2);
				
				HSSFCell cell15 = row2.createCell(6);
				cell15.setCellValue(new HSSFRichTextString(toDate1.toString()));
				cell15.setCellStyle(cellStyle2);
				
				HSSFRow row3=sheet1.createRow(3);
				row3.setHeightInPoints(30);
				row3.setRowStyle(cellStyle2);
			
				HSSFCell cell16 = row3.createCell(1);
				cell16.setCellValue(new HSSFRichTextString("SNo"));
				cell16.setCellStyle(cellStyle2);
				
				HSSFCell cell17 = row3.createCell(2);
				cell17.setCellValue(new HSSFRichTextString("Complaint No"));
				cell17.setCellStyle(cellStyle2);
				
				HSSFCell cell18 = row3.createCell(3);
				cell18.setCellValue(new HSSFRichTextString("Complaint Desc"));
				cell18.setCellStyle(cellStyle2);
				
	  			HSSFCell cell19 = row3.createCell(4);
				cell19.setCellValue(new HSSFRichTextString("From Department"));
				cell19.setCellStyle(cellStyle2);
				
				HSSFCell cell20 = row3.createCell(5);
				cell20.setCellValue(new HSSFRichTextString("To Department"));
				cell20.setCellStyle(cellStyle2);
				
				HSSFCell cell21 = row3.createCell(6);
				cell21.setCellValue(new HSSFRichTextString("Equipment Description"));
				cell21.setCellStyle(cellStyle2);
				
				HSSFCell cell22 = row3.createCell(7);
				cell22.setCellValue(new HSSFRichTextString("Complaint Given By"));
				cell22.setCellStyle(cellStyle2);
			
				
				HSSFCell cell23 = row3.createCell(8);
				cell23.setCellValue(new HSSFRichTextString("Recorded Date & Time"));
				cell23.setCellStyle(cellStyle2);
				
				HSSFCell cell24 = row3.createCell(9);
				cell24.setCellValue(new HSSFRichTextString("Status"));
				cell24.setCellStyle(cellStyle2);
				
				HSSFCell cell25 = row3.createCell(10);
				cell25.setCellValue(new HSSFRichTextString("Cancelled By"));
				cell25.setCellStyle(cellStyle2);
				
				HSSFCell cell26 = row3.createCell(11);
				cell26.setCellValue(new HSSFRichTextString("Cancelled Date"));
				cell26.setCellStyle(cellStyle2);
				
				HSSFCell cell27 = row3.createCell(12);
				cell27.setCellValue(new HSSFRichTextString("Remarks"));
				cell27.setCellStyle(cellStyle2);
				
				HSSFCellStyle styleBed=workbook2.createCellStyle();
				HSSFFont styleBedFont = workbook2.createFont();
				styleBedFont.setFontName(HSSFFont.FONT_ARIAL);
				styleBedFont.setFontHeightInPoints((short) 12);
				styleBedFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				styleBedFont.setColor(HSSFColor.BLACK.index);
				styleBed.setFont(styleBedFont);
				
				int lastRow=sheet1.getLastRowNum()+1;
				Integer sNo=0;
				Iterator itr= list.iterator();
				if(list!=null && list.size()>0){
					
					while(itr.hasNext()){
						sNo = sNo+1;
						Object obj[]	=	(Object[])itr.next();
						if(obj!=null){
							if(obj.length>0 && obj[0]!=null){
								ComplaintNo=obj[0].toString();
							}
							if(obj.length>1 && obj[1]!=null){
								ComplaintDesc=obj[1].toString();
							}
							if(obj.length>2 && obj[2]!=null){
								FromDepartment=obj[2].toString();
							}
							if(obj.length>3 && obj[3]!=null){
								ToDepartment=obj[3].toString();
							}
							if(obj.length>4 && obj[4]!=null){
								EquipmentDescription=obj[4].toString();
							}
							if(obj.length>5 && obj[5]!=null){
								ComplaintGivenBy=obj[5].toString();
							}
						
							if(obj.length>6 && obj[6]!=null){
								RecorderdDateTime=obj[6].toString();
							}
							if(obj.length>7 && obj[7]!=null){
								Status=obj[7].toString();
							}
							if(obj.length>8 && obj[8]!=null){
								CancelledBy=obj[8].toString();
							}
							if(obj.length>9 && obj[9]!=null){
								CancelledDate=obj[9].toString();
							}
							if(obj.length>10 && obj[10]!=null){
								Remarks=obj[10].toString();
							}
							
						}
				
						HSSFRow row13=sheet1.createRow(lastRow++);
						row13.setHeightInPoints(30);
						
						HSSFCell cell154 = row13.createCell(1);
						cell154.setCellValue(new HSSFRichTextString(sNo.toString()));
						
						HSSFCell cell155 = row13.createCell(2);
						cell155.setCellValue(new HSSFRichTextString(ComplaintNo.toString()));
						
						HSSFCell cell156 = row13.createCell(3);
						cell156.setCellValue(new HSSFRichTextString(ComplaintDesc.toString()));
				
						HSSFCell cell157 = row13.createCell(4);
						cell157.setCellValue(new HSSFRichTextString(FromDepartment.toString()));
						
						HSSFCell cell158 = row13.createCell(5);
						cell158.setCellValue(new HSSFRichTextString(ToDepartment.toString()));
						
						HSSFCell cell159 = row13.createCell(6);
						cell159.setCellValue(new HSSFRichTextString(EquipmentDescription.toString()));
						
						HSSFCell cell160 = row13.createCell(7);
						cell160.setCellValue(new HSSFRichTextString(ComplaintGivenBy.toString()));
						
						HSSFCell cell161 = row13.createCell(8);
						cell161.setCellValue(new HSSFRichTextString(RecorderdDateTime.toString()));
						
						HSSFCell cell162 = row13.createCell(9);
						cell162.setCellValue(new HSSFRichTextString(Status.toString()));
						
						HSSFCell cell163 = row13.createCell(10);
						cell163.setCellValue(new HSSFRichTextString(CancelledBy.toString()));
						
						HSSFCell cell164 = row13.createCell(11);
						cell164.setCellValue(new HSSFRichTextString(CancelledDate.toString()));
						
						HSSFCell cell165 = row13.createCell(12);
						cell165.setCellValue(new HSSFRichTextString(Remarks.toString()));
					}
				}else{
					HSSFRow row4=sheet1.createRow(4);
					row3.setHeightInPoints(30);
					row3.setRowStyle(cellStyle2);
					
					HSSFCell cell31=row4.createCell(6);
					cell31.setCellValue(new HSSFRichTextString("No Data Available"));
					cell31.setCellStyle(cellStyle2);
				}
				HSSFCellStyle style22 = workbook2.createCellStyle();
				Font fon22t = workbook2.createFont();
				fon22t.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style22.setFont(font);
				style22.setWrapText(false);
				
				HSSFCellStyle cellStyle22 = workbook2.createCellStyle();
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBottomBorderColor(IndexedColors.BLACK.getIndex());
				
				HSSFFont hSSFFont22 = workbook2.createFont();
				hSSFFont22.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle22.setFont(hSSFFont2);
				cellStyle22.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setTopBorderColor(IndexedColors.BLACK.getIndex());			
			
				HSSFRow row35 = sheet1.createRow(lastRow+1);
				row35.setRowStyle(cellStyle22);
				
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return workbook2;
		}
		@SuppressWarnings("rawtypes")
		public HSSFWorkbook generatePMSSchedulingReportExcel(ArrayList list,HttpServletRequest request){
			log.info("-----: generatePMSSchedulingReportExcel Method :-----");
			try{
				log.info("------------------generatePMSSchedulingReportExcel method-------------------------");
			
				String	EquipmentCode		=	"";
				String	EquipmentDescription		=	"";
				String	Model		=	"";
				String	SerialNo		=	"";
				String	Manufacturer		=	"";
				String	Dealer		=	"";
				String	PMSSchedule		=	"";
				String	PMSStatus		=	"";
				String	PMSScheduleDateTime		=	"";
				String PMSScheduleDoneBy="";
				String UpdatedBy="";
				String UpdateDateTime="";
				String CancelBy="";
				String CancelRemarks="";
				String CancelDate="";
				
				String fromDate1				=	"";
	    		String toDate1					=	"";
	    	   
	    		if(request.getParameter("fromDate")!=null){
	    			fromDate1		=	request.getParameter("fromDate");
	    		}
	    		if(request.getParameter("toDate")!=null){
	    			toDate1			=	request.getParameter("toDate");
	    		}
	    		
	 			
			String 	header			=	"PMS SCHEDULING REPORT";	
		
				HSSFSheet sheet1 = workbook2.createSheet("PMS SCHEDULING REPORT");
				sheet1.setColumnWidth(1, 5000);
				sheet1.setColumnWidth(2, 3000);
				sheet1.setColumnWidth(3, 8000);
				sheet1.setColumnWidth(5, 5000);
				sheet1.setColumnWidth(4, 5000);
				sheet1.setColumnWidth(6, 8000);
				sheet1.setColumnWidth(7, 3000);
				sheet1.setColumnWidth(8, 5000);
				sheet1.setColumnWidth(9, 7000);
				sheet1.setColumnWidth(10, 7000);
				sheet1.setColumnWidth(11, 8000);
				sheet1.setColumnWidth(12, 3000);
				sheet1.setColumnWidth(13, 5000);
				sheet1.setColumnWidth(14, 7000);
				sheet1.setColumnWidth(15, 7000);
				sheet1.setColumnWidth(16, 8000);
				sheet1.setColumnWidth(17, 3000);
				HSSFRow row1 = sheet1.createRow(1);
				HSSFCell cell1 = row1.createCell(4);
				cell1.setCellValue(new HSSFRichTextString(header));
				HSSFCellStyle cellStyle = workbook2.createCellStyle();
				HSSFFont hSSFFont = workbook2.createFont();
				hSSFFont.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont.setColor(HSSFColor.BLACK.index);
				cellStyle.setFont(hSSFFont);
				cell1.setCellStyle(cellStyle);
				HSSFCellStyle cellStyle2 = workbook2.createCellStyle();
				cellStyle2.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setBottomBorderColor(IndexedColors.BLACK.getIndex());
				HSSFFont hSSFFont2 = workbook2.createFont();
				hSSFFont2.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont2.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle2.setFont(hSSFFont2);
				cellStyle2.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setTopBorderColor(IndexedColors.BLACK.getIndex());
				
				HSSFCellStyle style = workbook2.createCellStyle();
				Font font = workbook2.createFont();
				font.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style.setFont(font);
				
				HSSFRow row2=sheet1.createRow(2);
				row2.setHeightInPoints(30);
				row2.setRowStyle(cellStyle2);
				
				
				HSSFCell cell12 = row2.createCell(3);
				cell12.setCellValue(new HSSFRichTextString("From Date"));
				cell12.setCellStyle(cellStyle2);
				
				HSSFCell cell13 = row2.createCell(4);
				cell13.setCellValue(new HSSFRichTextString(fromDate1.toString()));
				cell13.setCellStyle(cellStyle2);
				
				HSSFCell cell14 = row2.createCell(5);
				cell14.setCellValue(new HSSFRichTextString("To Date"));
				cell14.setCellStyle(cellStyle2);
				
				HSSFCell cell15 = row2.createCell(6);
				cell15.setCellValue(new HSSFRichTextString(toDate1.toString()));
				cell15.setCellStyle(cellStyle2);
				
				HSSFRow row3=sheet1.createRow(3);
				row3.setHeightInPoints(30);
				row3.setRowStyle(cellStyle2);
			
				HSSFCell cell16 = row3.createCell(1);
				cell16.setCellValue(new HSSFRichTextString("SNo"));
				cell16.setCellStyle(cellStyle2);
				
				HSSFCell cell17 = row3.createCell(2);
				cell17.setCellValue(new HSSFRichTextString("Equipment Code"));
				cell17.setCellStyle(cellStyle2);
				
				HSSFCell cell18 = row3.createCell(3);
				cell18.setCellValue(new HSSFRichTextString("Equipment Description"));
				cell18.setCellStyle(cellStyle2);
				
	  			HSSFCell cell19 = row3.createCell(4);
				cell19.setCellValue(new HSSFRichTextString("Model"));
				cell19.setCellStyle(cellStyle2);
				
				HSSFCell cell20 = row3.createCell(5);
				cell20.setCellValue(new HSSFRichTextString("Serial No"));
				cell20.setCellStyle(cellStyle2);
				
				HSSFCell cell21 = row3.createCell(6);
				cell21.setCellValue(new HSSFRichTextString("Manufacturer"));
				cell21.setCellStyle(cellStyle2);
				
				HSSFCell cell22 = row3.createCell(7);
				cell22.setCellValue(new HSSFRichTextString("Dealer"));
				cell22.setCellStyle(cellStyle2);
				
				HSSFCell cell23 = row3.createCell(8);
				cell23.setCellValue(new HSSFRichTextString("PMS Schedule"));
				cell23.setCellStyle(cellStyle2);
				
				HSSFCell cell24 = row3.createCell(9);
				cell24.setCellValue(new HSSFRichTextString("PMS Status"));
				cell24.setCellStyle(cellStyle2);
				
				HSSFCell cell25 = row3.createCell(10);
				cell25.setCellValue(new HSSFRichTextString("PMS Schedule Date & Time"));
				cell25.setCellStyle(cellStyle2);
			
				HSSFCell cell26 = row3.createCell(11);
				cell26.setCellValue(new HSSFRichTextString("PMS Schedule By"));
				cell26.setCellStyle(cellStyle2);

				HSSFCell cell27 = row3.createCell(12);
				cell27.setCellValue(new HSSFRichTextString("Updated By"));
				cell27.setCellStyle(cellStyle2);

				HSSFCell cell28 = row3.createCell(13);
				cell28.setCellValue(new HSSFRichTextString("Updated Date Time By"));
				cell28.setCellStyle(cellStyle2);

				HSSFCell cell29 = row3.createCell(14);
				cell29.setCellValue(new HSSFRichTextString("Cancel By"));
				cell29.setCellStyle(cellStyle2);

				HSSFCell cell30 = row3.createCell(15);
				cell30.setCellValue(new HSSFRichTextString("Cancel Remarks"));
				cell30.setCellStyle(cellStyle2);
				
				HSSFCell cell31 = row3.createCell(16);
				cell31.setCellValue(new HSSFRichTextString("Cancel Date Time"));
				cell31.setCellStyle(cellStyle2);
				
				
				HSSFCellStyle styleBed=workbook2.createCellStyle();
				HSSFFont styleBedFont = workbook2.createFont();
				styleBedFont.setFontName(HSSFFont.FONT_ARIAL);
				styleBedFont.setFontHeightInPoints((short) 12);
				styleBedFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				styleBedFont.setColor(HSSFColor.BLACK.index);
				styleBed.setFont(styleBedFont);
				
				int lastRow=sheet1.getLastRowNum()+1;
				Integer sNo=0;
				Iterator itr= list.iterator();
				if(list!=null && list.size()>0){
					
					while(itr.hasNext()){
						sNo = sNo+1;
						Object obj[]	=	(Object[])itr.next();
						if(obj!=null){
							if(obj.length>0 && obj[0]!=null){
								EquipmentCode=obj[0].toString();
							}
							if(obj.length>1 && obj[1]!=null){
								EquipmentDescription=obj[1].toString();
							}
							if(obj.length>2 && obj[2]!=null){
								Model=obj[2].toString();
							}
							if(obj.length>3 && obj[3]!=null){
								SerialNo=obj[3].toString();
							}
							if(obj.length>4 && obj[4]!=null){
								Manufacturer=obj[4].toString();
							}
							if(obj.length>5 && obj[5]!=null){
								Dealer=obj[5].toString();
							}
							if(obj.length>6 && obj[6]!=null){
								PMSSchedule=obj[6].toString();
							}
							if(obj.length>7 && obj[7]!=null){
								PMSStatus=obj[7].toString();
							}
							if(obj.length>8 && obj[8]!=null){
								PMSScheduleDateTime=obj[8].toString();
							}
							if(obj.length>9 && obj[9]!=null){
								PMSScheduleDoneBy=obj[9].toString();
							}
							if(obj.length>10 && obj[10]!=null){
								UpdatedBy=obj[10].toString();
							}
							if(obj.length>11 && obj[11]!=null){
								UpdateDateTime=obj[11].toString();
							}
							if(obj.length>12 && obj[12]!=null){
								CancelBy=obj[12].toString();
							}
							if(obj.length>13 && obj[13]!=null){
								CancelRemarks=obj[13].toString();
							}
							if(obj.length>14 && obj[14]!=null){
								CancelDate=obj[14].toString();
							}
						}
						HSSFRow row13=sheet1.createRow(lastRow++);
						row13.setHeightInPoints(30);
						
						HSSFCell cell154 = row13.createCell(1);
						cell154.setCellValue(new HSSFRichTextString(sNo.toString()));
						
						HSSFCell cell155 = row13.createCell(2);
						cell155.setCellValue(new HSSFRichTextString(EquipmentCode.toString()));
						
						HSSFCell cell156 = row13.createCell(3);
						cell156.setCellValue(new HSSFRichTextString(EquipmentDescription.toString()));
				
						HSSFCell cell157 = row13.createCell(4);
						cell157.setCellValue(new HSSFRichTextString(Model.toString()));
						
						HSSFCell cell158 = row13.createCell(5);
						cell158.setCellValue(new HSSFRichTextString(SerialNo.toString()));
						
						HSSFCell cell159 = row13.createCell(6);
						cell159.setCellValue(new HSSFRichTextString(Manufacturer.toString()));
						
						HSSFCell cell160 = row13.createCell(7);
						cell160.setCellValue(new HSSFRichTextString(Dealer.toString()));
						
						HSSFCell cell161 = row13.createCell(8);
						cell161.setCellValue(new HSSFRichTextString(PMSSchedule.toString()));
						
						HSSFCell cell162 = row13.createCell(9);
						cell162.setCellValue(new HSSFRichTextString(PMSStatus.toString()));
						
						HSSFCell cell163 = row13.createCell(10);
						cell163.setCellValue(new HSSFRichTextString(PMSScheduleDateTime.toString()));
						
						HSSFCell cell164 = row13.createCell(11);
						cell164.setCellValue(new HSSFRichTextString(PMSScheduleDoneBy.toString()));
						
						HSSFCell cell165 = row13.createCell(12);
						cell165.setCellValue(new HSSFRichTextString(UpdatedBy.toString()));
						
						HSSFCell cell166 = row13.createCell(13);
						cell166.setCellValue(new HSSFRichTextString(UpdateDateTime.toString()));
						
						HSSFCell cell167 = row13.createCell(14);
						cell167.setCellValue(new HSSFRichTextString(CancelBy.toString()));
						
						HSSFCell cell168 = row13.createCell(15);
						cell168.setCellValue(new HSSFRichTextString(CancelRemarks.toString()));
						
						HSSFCell cell169= row13.createCell(16);
						cell169.setCellValue(new HSSFRichTextString(CancelDate.toString()));
					}
				}else{
					HSSFRow row4=sheet1.createRow(4);
					row3.setHeightInPoints(30);
					row3.setRowStyle(cellStyle2);
					
					HSSFCell cell32=row4.createCell(6);
					cell32.setCellValue(new HSSFRichTextString("No Data Available"));
					cell32.setCellStyle(cellStyle2);
				}
				HSSFCellStyle style22 = workbook2.createCellStyle();
				Font fon22t = workbook2.createFont();
				fon22t.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style22.setFont(font);
				style22.setWrapText(false);
				
				HSSFCellStyle cellStyle22 = workbook2.createCellStyle();
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBottomBorderColor(IndexedColors.BLACK.getIndex());
				
				HSSFFont hSSFFont22 = workbook2.createFont();
				hSSFFont22.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle22.setFont(hSSFFont2);
				cellStyle22.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setTopBorderColor(IndexedColors.BLACK.getIndex());			
				
				HSSFRow row35 = sheet1.createRow(lastRow+1);
				row35.setRowStyle(cellStyle22);
				
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return workbook2;
		}
		@SuppressWarnings("rawtypes")
		public HSSFWorkbook generatePMSServiceReportExcel(ArrayList list,HttpServletRequest request){
			log.info("-----: generatePMSServiceReportExcel Method :-----");
			try{
				log.info("------------------generatePMSServiceReportExcel method-------------------------");
				String	EquipmentCode		=	"";
				String	EquipmentDescription		=	"";
				String	Model		=	"";
				String	SerialNo		=	"";
				String	PMSSchedule		=	"";
				String	PMSStatus		=	"";
				String	Remarks		=	"";
				String	AccessoriesUsed		=	"";
				String	SparesReplaced		=	"";
				String	ConsumablesUsed		=	"";
				String	DownTime		=	"";
				String	ServiceDoneBy		=	"";
				
				String fromDate1				=	"";
	    		String toDate1					=	"";
	    	   
	    		if(request.getParameter("fromDate")!=null){
	    			fromDate1		=	request.getParameter("fromDate");
	    		}
	    		if(request.getParameter("toDate")!=null){
	    			toDate1			=	request.getParameter("toDate");
	    		}
	    		
			String 	header			=	"PMS SERVICE REPORT";	
		
				HSSFSheet sheet1 = workbook2.createSheet("PMS SERVICE REPORT");
				sheet1.setColumnWidth(1, 5000);
				sheet1.setColumnWidth(2, 8000);
				sheet1.setColumnWidth(3, 5000);
				sheet1.setColumnWidth(5, 5000);
				sheet1.setColumnWidth(4, 5000);
				sheet1.setColumnWidth(6, 3000);
				sheet1.setColumnWidth(7, 5000);
				sheet1.setColumnWidth(8, 5000);
				sheet1.setColumnWidth(9, 5000);
				sheet1.setColumnWidth(10, 5000);
				sheet1.setColumnWidth(11, 3000);
				sheet1.setColumnWidth(12, 8000);
				HSSFRow row1 = sheet1.createRow(1);
				HSSFCell cell1 = row1.createCell(4);
				cell1.setCellValue(new HSSFRichTextString(header));
				HSSFCellStyle cellStyle = workbook2.createCellStyle();
				HSSFFont hSSFFont = workbook2.createFont();
				hSSFFont.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont.setColor(HSSFColor.BLACK.index);
				cellStyle.setFont(hSSFFont);
				cell1.setCellStyle(cellStyle);
				HSSFCellStyle cellStyle2 = workbook2.createCellStyle();
				cellStyle2.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setBottomBorderColor(IndexedColors.BLACK.getIndex());
				HSSFFont hSSFFont2 = workbook2.createFont();
				hSSFFont2.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont2.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle2.setFont(hSSFFont2);
				cellStyle2.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle2.setTopBorderColor(IndexedColors.BLACK.getIndex());
				
				HSSFCellStyle style = workbook2.createCellStyle();
				Font font = workbook2.createFont();
				font.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style.setFont(font);
				
				HSSFRow row2=sheet1.createRow(2);
				row2.setHeightInPoints(30);
				row2.setRowStyle(cellStyle2);
				
				
				HSSFCell cell12 = row2.createCell(3);
				cell12.setCellValue(new HSSFRichTextString("From Date"));
				cell12.setCellStyle(cellStyle2);
				
				HSSFCell cell13 = row2.createCell(4);
				cell13.setCellValue(new HSSFRichTextString(fromDate1.toString()));
				cell13.setCellStyle(cellStyle2);
				
				HSSFCell cell14 = row2.createCell(5);
				cell14.setCellValue(new HSSFRichTextString("To Date"));
				cell14.setCellStyle(cellStyle2);
				
				HSSFCell cell15 = row2.createCell(6);
				cell15.setCellValue(new HSSFRichTextString(toDate1.toString()));
				cell15.setCellStyle(cellStyle2);
				
				HSSFRow row3=sheet1.createRow(3);
				row3.setHeightInPoints(30);
				row3.setRowStyle(cellStyle2);
			
				HSSFCell cell16 = row3.createCell(1);
				cell16.setCellValue(new HSSFRichTextString("SNo"));
				cell16.setCellStyle(cellStyle2);
				
				HSSFCell cell17 = row3.createCell(2);
				cell17.setCellValue(new HSSFRichTextString("Equipment Code"));
				cell17.setCellStyle(cellStyle2);
				
				HSSFCell cell18 = row3.createCell(3);
				cell18.setCellValue(new HSSFRichTextString("Equipment Description"));
				cell18.setCellStyle(cellStyle2);
				
	  			HSSFCell cell19 = row3.createCell(4);
				cell19.setCellValue(new HSSFRichTextString("Model"));
				cell19.setCellStyle(cellStyle2);
				
				HSSFCell cell20 = row3.createCell(5);
				cell20.setCellValue(new HSSFRichTextString("Serial No"));
				cell20.setCellStyle(cellStyle2);
				
				HSSFCell cell21 = row3.createCell(6);
				cell21.setCellValue(new HSSFRichTextString("PMS Schedule"));
				cell21.setCellStyle(cellStyle2);
				
				HSSFCell cell22 = row3.createCell(7);
				cell22.setCellValue(new HSSFRichTextString("PMS Status"));
				cell22.setCellStyle(cellStyle2);
				
				HSSFCell cell23 = row3.createCell(8);
				cell23.setCellValue(new HSSFRichTextString("Remarks"));
				cell23.setCellStyle(cellStyle2);
				
				HSSFCell cell24 = row3.createCell(9);
				cell24.setCellValue(new HSSFRichTextString("Accessories Used"));
				cell24.setCellStyle(cellStyle2);
				
				HSSFCell cell25 = row3.createCell(10);
				cell25.setCellValue(new HSSFRichTextString("Spares Replaced"));
				cell25.setCellStyle(cellStyle2);
			
				HSSFCell cell26 = row3.createCell(11);
				cell26.setCellValue(new HSSFRichTextString("Consumables Used"));
				cell26.setCellStyle(cellStyle2);
			
				HSSFCell cell27 = row3.createCell(12);
				cell27.setCellValue(new HSSFRichTextString("Down Time"));
				cell27.setCellStyle(cellStyle2);
				
				HSSFCell cell28 = row3.createCell(13);
				cell28.setCellValue(new HSSFRichTextString("Service Done By"));
				cell28.setCellStyle(cellStyle2);
				
				HSSFCellStyle styleBed=workbook2.createCellStyle();
				HSSFFont styleBedFont = workbook2.createFont();
				styleBedFont.setFontName(HSSFFont.FONT_ARIAL);
				styleBedFont.setFontHeightInPoints((short) 12);
				styleBedFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				styleBedFont.setColor(HSSFColor.BLACK.index);
				styleBed.setFont(styleBedFont);
				
				int lastRow=sheet1.getLastRowNum()+1;
				Integer sNo=0;
				Iterator itr= list.iterator();
				if(list!=null && list.size()>0){
					
					while(itr.hasNext()){
						sNo = sNo+1;
						Object obj[]	=	(Object[])itr.next();
						if(obj!=null){
							if(obj.length>0 && obj[0]!=null){
								EquipmentCode=obj[0].toString();
							}
							if(obj.length>1 && obj[1]!=null){
								EquipmentDescription=obj[1].toString();
							}
							if(obj.length>2 && obj[2]!=null){
								Model=obj[2].toString();
							}
							if(obj.length>3 && obj[3]!=null){
								SerialNo=obj[3].toString();
							}
							if(obj.length>4 && obj[4]!=null){
								PMSSchedule=obj[4].toString();
							}
							if(obj.length>5 && obj[5]!=null){
								PMSStatus=obj[5].toString();
							}
							if(obj.length>6 && obj[6]!=null){
								Remarks=obj[6].toString();
							}
							if(obj.length>7 && obj[7]!=null){
								AccessoriesUsed=obj[7].toString();
							}
							if(obj.length>8 && obj[8]!=null){
								SparesReplaced=obj[8].toString();
							}
							if(obj.length>9 && obj[9]!=null){
								ConsumablesUsed=obj[9].toString();
							}
							if(obj.length>10 && obj[10]!=null){
								DownTime=obj[10].toString();
							}
							if(obj.length>11 && obj[11]!=null){
								ServiceDoneBy=obj[11].toString();
							}
						}
						
						HSSFRow row13=sheet1.createRow(lastRow++);
						row13.setHeightInPoints(30);
						
						HSSFCell cell154 = row13.createCell(1);
						cell154.setCellValue(new HSSFRichTextString(sNo.toString()));
						
						HSSFCell cell155 = row13.createCell(2);
						cell155.setCellValue(new HSSFRichTextString(EquipmentCode.toString()));
						
						HSSFCell cell156 = row13.createCell(3);
						cell156.setCellValue(new HSSFRichTextString(EquipmentDescription.toString()));
				
						HSSFCell cell157 = row13.createCell(4);
						cell157.setCellValue(new HSSFRichTextString(Model.toString()));
						
						HSSFCell cell158 = row13.createCell(5);
						cell158.setCellValue(new HSSFRichTextString(SerialNo.toString()));
						
						HSSFCell cell159 = row13.createCell(6);
						cell159.setCellValue(new HSSFRichTextString(PMSSchedule.toString()));
						
						HSSFCell cell160 = row13.createCell(7);
						cell160.setCellValue(new HSSFRichTextString(PMSStatus.toString()));
						
						HSSFCell cell161 = row13.createCell(8);
						cell161.setCellValue(new HSSFRichTextString(Remarks.toString()));
						
						HSSFCell cell162 = row13.createCell(9);
						cell162.setCellValue(new HSSFRichTextString(AccessoriesUsed.toString()));
		
						HSSFCell cell163 = row13.createCell(10);
						cell163.setCellValue(new HSSFRichTextString(SparesReplaced.toString()));
						
						HSSFCell cell164 = row13.createCell(11);
						cell164.setCellValue(new HSSFRichTextString(ConsumablesUsed.toString()));
						
						HSSFCell cell165 = row13.createCell(12);
						cell165.setCellValue(new HSSFRichTextString(DownTime.toString()));
						
						HSSFCell cell166 = row13.createCell(13);
						cell166.setCellValue(new HSSFRichTextString(ServiceDoneBy.toString()));
						
					}
				}else{
					HSSFRow row4=sheet1.createRow(4);
					row3.setHeightInPoints(30);
					row3.setRowStyle(cellStyle2);
					
					HSSFCell cell31=row4.createCell(6);
					cell31.setCellValue(new HSSFRichTextString("No Data Available"));
					cell31.setCellStyle(cellStyle2);
				}
				HSSFCellStyle style22 = workbook2.createCellStyle();
				Font fon22t = workbook2.createFont();
				fon22t.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				style22.setFont(font);
				style22.setWrapText(false);
				
				HSSFCellStyle cellStyle22 = workbook2.createCellStyle();
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBottomBorderColor(IndexedColors.BLACK.getIndex());
				
				HSSFFont hSSFFont22 = workbook2.createFont();
				hSSFFont22.setFontName(HSSFFont.FONT_ARIAL);
				hSSFFont.setFontHeightInPoints((short) 12);
				hSSFFont2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				hSSFFont2.setColor(HSSFColor.BLACK.index);
				cellStyle22.setFont(hSSFFont2);
				cellStyle22.setBorderTop(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setBorderBottom(HSSFCellStyle.BORDER_THICK);
				cellStyle22.setTopBorderColor(IndexedColors.BLACK.getIndex());			
			
				HSSFRow row35 = sheet1.createRow(lastRow+1);
				row35.setRowStyle(cellStyle22);
				
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return workbook2;
		}
}
