package com.cgsl.neura.operations;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFFont;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.upload.FormFile;
import org.apache.struts.util.TokenProcessor;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.DiscardItemsTbl;
import com.cgsl.neura.bean.InventoryBatchTbl;
import com.cgsl.neura.bean.MasterLocationTbl;
import com.cgsl.neura.bean.MasterStoreTbl;
import com.cgsl.neura.bean.PatientPrescribeDrugsTbl;
import com.cgsl.neura.bean.StockReconciliation;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.NeuraConstants;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
@SuppressWarnings({"unchecked","rawtypes","deprecation","unlikely-arg-type"})
public class stockReconciliationDBAction extends DispatchAction{
	Utility	util				=	Utility.getInstance();
	Session session  	=	HibernateUtil.getSessionFactory().openSession();
	@SuppressWarnings({ "unused", "unchecked", "rawtypes" })
	public ActionForward stockrecon(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		try{
			InventoryBatchTbl inv                           = null;
			StockReconciliation sr                  = new StockReconciliation();
			long Quantity							=	0l;
			long totalQuantity						=	0l;
			long issuedQty							= 	0l;
			int countrows							=	0;
			HttpSession session			=	request.getSession(false);
			UserProfilesTbl user		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy				=	user.getUserName()+"-";
			boolean approveReconiliation=  Boolean.valueOf(request.getParameter("approveFlag"));
			boolean approveReconiliationForExcel =  Boolean.valueOf(request.getParameter("approveExcelFlag"));
			if(user.getEmpDetailsTbl()!=null ){
				genBy				=	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
		    //Integer storeId                   = user.getMasterStoreTbl().getStoreId();
			Integer storeId=0;
			if(request.getParameter("fromStore")!=null && !request.getParameter("fromStore").equals("")){
				storeId=Integer.parseInt(request.getParameter("fromStore"));
			}
			Integer locId=0;
			if(request.getParameter("location")!=null && !request.getParameter("location").equals("")){
				locId=Integer.parseInt(request.getParameter("location"));
			}
			long serverTime 					=	System.currentTimeMillis();
			java.util.Date resultdate 			=	new java.util.Date(serverTime);
			SimpleDateFormat expiryDate				=	new SimpleDateFormat("dd/MM/yyyy");
			Integer reconciliationMaxId =0;
			if(!approveReconiliation){
				reconciliationMaxId = util.getMaxId("StockReconciliation","reconciliationId");
				if(reconciliationMaxId>=1)
					reconciliationMaxId = reconciliationMaxId+1;
				else
					reconciliationMaxId = 1;
			}
			if(request.getParameter("matTblLength")!=null && !request.getParameter("matTblLength").equals("")){
					countrows	=	Integer.parseInt(request.getParameter("matTblLength"));
					long issueQty						=	0l;
					String transferItemId = "";
					String result 	=	"";
					for(int i=1;i<=countrows;i++){
						issueQty =	0l;
						transferItemId = "";
						Quantity = 0l;
						if(request.getParameter("check"+i)!=null && !request.getParameter("check"+i).equals("")){
							
							if(request.getParameter("materialDesc"+i)!=null && !request.getParameter("materialDesc"+i).equals("")){
								//issueitemBean.setMaterialDesc(request.getParameter("materialDesc"+i));
							}
							if(request.getParameter("materialName"+i)!=null && !request.getParameter("materialName"+i).equals("")){
								//issueitemBean.setMaterialDesc(request.getParameter("materialName"+i));
							}
							if(request.getParameter("UOM"+i)!=null && !request.getParameter("UOM"+i).equals("")){
							}
							if(request.getParameter("reqdQuant"+i)!=null && !request.getParameter("reqdQuant"+i).equals("")
								&& request.getParameter("UOM"+i)!=null && !request.getParameter("UOM"+i).equals("") && request.getParameter("materialName"+i)!=null && !request.getParameter("materialName"+i).equals("") ){
		 						//issueQty=getIssueQty(itemsId);
								Session session1  	=	HibernateUtil.getSessionFactory().openSession();
								try{
									 session1.beginTransaction();
									 ArrayList<Object> al = null;
									 Integer b = 0;
									 StringBuffer sd = new StringBuffer(" select material_document_id,exp_date from inventory_batch_tbl where material_service_sp_id='"+request.getParameter("materialName"+i)+"' and store_id='"+storeId+"' and batch_no='"+request.getParameter("UOM"+i)+"'");
									 if(approveReconiliation){
										   	 Query query =null;
											 
							    			if(request.getParameter("mDocId"+i)!=null && !request.getParameter("mDocId"+i).equalsIgnoreCase("")){
							    				query = session1.createSQLQuery("update inventory_batch_tbl set quantity='"+request.getParameter("reqdQuant"+i)+"' where material_service_sp_id ='"+request.getParameter("materialName"+i)+"' and batch_no='"+request.getParameter("UOM"+i)+"' and store_id='"+storeId+"' and material_document_id='"+request.getParameter("mDocId"+i)+"'");
							    			}else{
												 query = session1.createSQLQuery("update inventory_batch_tbl set quantity='"+request.getParameter("reqdQuant"+i)+"' where material_service_sp_id ='"+request.getParameter("materialName"+i)+"' and batch_no='"+request.getParameter("UOM"+i)+"' and store_id='"+storeId+"' ");
							    			}
							    			query.executeUpdate();
							    			session1.getTransaction().commit();
							    		    request.setAttribute("status","Quantity updated sucessfully");
									 }
				    					 al =   (ArrayList<Object>) session1.createSQLQuery(sd.toString()).list();
				    					 Iterator it = al.iterator();
				    					 String a1 = "";
					    					Date a2 = null;
					    					Integer a3 =  0;
								    	 while(it.hasNext()){
								    		 Object [] bean = (Object[]) it.next();
								    		 if(bean[0]!=null && !bean[0].equals("")){
								    			  a1 =  bean[0].toString();
								    		 }
								    		 if(bean[1]!=null && !bean[1].equals("")){
								    			  a2 = (Date) bean[1];
								    		 }
								    	 }
								    	 result = request.getParameter("quantOnHand"+i);
								    	 Integer result1 = Integer.parseInt(request.getParameter("reqdQuant"+i));
				    				sr.setBatchNo(request.getParameter("UOM"+i));
				    				sr.setMaterialServiceSpId(request.getParameter("materialName"+i));
				    				sr.setMaterialDesc(util.getMaterialNameFromMaterialId(request.getParameter("materialName"+i)));
				    				sr.setMaterialdocid(a1);
				    				sr.setGeneratedBy(genBy);
				    				sr.setGeneratedDate(resultdate);
				    				sr.setGeneratedTime(resultdate);
				    				if(result.length()>0 && !result.equalsIgnoreCase(""))
				    				sr.setQuantity(Integer.parseInt(result));
				    				sr.setStoreId(storeId);
				    				if(request.getParameter("stockId"+i) != null && !"".equalsIgnoreCase(request.getParameter("stockId"+i))){
				    					sr.setStockid(Integer.parseInt(request.getParameter("stockId"+i)));
				    				}if(request.getParameter("reconciliationId") != null && !"".equalsIgnoreCase(request.getParameter("reconciliationId"))){
				    					sr.setReconciliationId(Integer.parseInt(request.getParameter("reconciliationId")));
				    				}else{
				    					sr.setReconciliationId(reconciliationMaxId);
				    				}
				    				sr.setLocationId(locId);	//Naveen			    				
				    				sr.setProductionDate(a2);
				    				sr.setIssueQuantity(result1);
				    				boolean flag =false;
				    				boolean flag1 =false;
				    				if(approveReconiliation){
				    					sr.setApprovalFlag("1");
				    					flag1 = util.update(sr);
				    				}else{
				    					sr.setApprovalFlag("0");
				    					flag = util.save(sr);
				    				}
				    				
				    				if(flag){
				    					 request.setAttribute("status","Quantity saved sucessfully");
				    				}
				    				if(flag1){
				    					 request.setAttribute("status","Quantity Approved sucessfully");
				    				}
								}catch(Exception e){
	                    			util.printStackTraceMessage(e);
	                    			log.error(e);
	                    			session1.getTransaction().rollback();
	                            }
			                    finally{
			                    	if(session1.isOpen())
			                    	{
			            				session1.close();
			            			}
			                    }
							}
						}
					}
				}
			}catch(Exception e){
				util.printStackTraceMessage(e);
				request.setAttribute("status","Failed To Update");
				log.error(e);
			}
		return mapping.findForward("success");
	}
	/**
	 * Feb 27 & 29 2021
	 * @author Gopi Chintha
	 * @version
	 * added for ulti items excel upload
	 */
public ActionForward saveFromExcelSheet(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
	
	try{
		StockReconciliation bean 				= 	(StockReconciliation) form;
		TokenProcessor tp		=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			HttpSession session							=	request.getSession(false);
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy				=	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null ){
				genBy				=	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			SimpleDateFormat  sdf4  = new SimpleDateFormat("yyyy-MM-dd");
			SimpleDateFormat  sdf5  = new SimpleDateFormat("dd-MMM-yyyy");
			java.util.Date resultdate 	=	new java.util.Date(System.currentTimeMillis());
			Utility 	util					=	Utility.getInstance();
			String materialId			=	"";
			String batchNo				=	"";
			String storeValue			=	"";
			int storeId					=	0;
			String expDate				=	"";
			String qtyValue				=	"";
			int qty						=	0;
			String throwAlert			=	"";
			FileOutputStream outputStream= null;
			FileInputStream fis = null;
			boolean	updateFlag			=	false;
			boolean validCheck			=	true;
			boolean flagSave			=	false;
			
			
			
			synchronized (this) {
				try{
					Map<String, String> dataRowMap = new HashMap<String, String>();
					if(bean!=null && bean.getFile()!=null && !bean.getFile().equals("")){
						FormFile myFile 					= 	bean.getFile();
						 String fileName = myFile.getFileName();
						 String filePath = request.getSession().getServletContext().getRealPath("/") + "Upload";
							  File folder = new File(filePath);
								if (!folder.exists()) {
									folder.mkdir();
								}
							  File newFile = new File(filePath, fileName);							 
						      outputStream = new FileOutputStream(newFile);
						      outputStream.write(myFile.getFileData());
						if(myFile != null && !myFile.getFileName().equals("")) {
							File file = new File(filePath+"/"+fileName);
							 long bytesLength = newFile.length();
							  double fleSizBytesKB = bytesLength/1024.0;
							  double fileSizeInMB = fleSizBytesKB/1024.0;
							  System.out.println("FIleSIZE in MB===>"+fileSizeInMB);
							  if(fileSizeInMB>6.0){
								  request.setAttribute("Alert", "File Size is Accepted Upto 5MB");
							    	return mapping.findForward("success");
							  }
						    fis = new FileInputStream(file);
						    String fileExtenstion = fileName.substring(fileName.lastIndexOf(".") + 1,
						    		fileName.length());
						    XSSFWorkbook wb = null;   
						    Sheet sheet = null;
						    HSSFWorkbook workbook = null;
						    if("xlsx".equalsIgnoreCase(fileExtenstion)){
						    	  wb = new XSSFWorkbook(fis);   
								  sheet = wb.getSheetAt(0);
						    }
						    if("xls".equalsIgnoreCase(fileExtenstion)){
						    	workbook = new HSSFWorkbook(fis);   
						    	sheet = workbook.getSheetAt(0);
						    }
						   
						    //varshini
						    if(sheet!=null && (sheet.getLastRowNum()==0 || sheet.getRow(0)== null)){
						    	request.setAttribute("Alert", "File should not be empty");
						    	return mapping.findForward("success");
						    }
						    Pattern regex = Pattern.compile("[$&+,:;=\\\\?@#|/'<>.^*()%!-]");

						     
						    for (int rowIndex = 0; rowIndex <= sheet.getLastRowNum(); rowIndex++) {
						    	Row row = null;
						    	if(sheet != null){
						    		row =  sheet.getRow(rowIndex);
						    	}
						    	
							  	  if (row != null && !row.equals("") && !row.getCell(1).toString().equals("")) {	
							  		  if(rowIndex==0){
							  			String sno = row.getCell(0).getStringCellValue();
							  			String matId = row.getCell(1).getStringCellValue();
							  			String batchNumber = row.getCell(2).getStringCellValue();
							  			String storeNumber = row.getCell(3).getStringCellValue();
							  			String updateQuty = row.getCell(4).getStringCellValue();
							  			String expriryDate = row.getCell(5).getStringCellValue();
							  			
							  			if(!("S_NO".equalsIgnoreCase(sno) && "MATERIAL_ID".equalsIgnoreCase(matId)
							  					&& "BATCH_NO".equalsIgnoreCase(batchNumber)
							  					&& "STORE_ID".equalsIgnoreCase(storeNumber)
							  					&& "UPDATED_QTY".equalsIgnoreCase(updateQuty)
							  					&& "EXPIRY_DATE".equalsIgnoreCase(expriryDate))
							  				){
							  				request.setAttribute("Alert", "Invalid Data Template Uploaded, Please Refer Sample Template");
							  				return mapping.findForward("success");
							  			}
							  			continue;
							  		}
							  		InventoryBatchTbl ibTbl0	= null;
							  		if(row.getCell(1)!=null && !row.getCell(1).equals("")){
							  			materialId	=	row.getCell(1).getStringCellValue();
							  			if (regex.matcher(materialId).find()) {
							  				request.setAttribute("Alert", "Invalid Data Found  For Material Id : "+materialId);
							  				return mapping.findForward("success");
									    }
							  			ibTbl0 =(InventoryBatchTbl)util.getObject("InventoryBatchTbl", "msMatServiceHeaderSpTbl.materialServiceSpId", materialId,0,0);
							  			if(ibTbl0==null) {
							  			request.setAttribute("Alert", "No Data Found For Material Id : "+materialId);
						  				return mapping.findForward("success");
							  			}
							  		}
							  		if(row.getCell(2)!=null && !row.getCell(2).equals("")){							  			
							  			batchNo		=	row.getCell(2).toString();
							  			if(batchNo.length()>2 && batchNo.substring(batchNo.length()-2,batchNo.length()).equals(".0")){
							  				batchNo		=	batchNo.substring(0,batchNo.length()-2);
							  			}
							  		}
							  		if(row.getCell(3)!=null && !row.getCell(3).equals("")){
							  			storeValue	=	row.getCell(3).toString();
							  			if(storeValue!=null && !storeValue.equalsIgnoreCase(""))
							  			try{
							  				
							  				if(storeValue.length()>2 && storeValue.substring(storeValue.length()-2,storeValue.length()).equals(".0")){
							  					storeId		=	Integer.parseInt(storeValue.substring(0, storeValue.length()-2));
							  					storeValue = storeValue.substring(0, storeValue.length()-2);
								  			}else{
								  				Integer.parseInt(storeValue);
								  			}
							  			}catch(Exception ex){
							  				request.setAttribute("Alert", "Invalid Data Found  For StoreId"+storeValue);
							  				return mapping.findForward("success");
							  			}
									  	
							  		}
							  		if(row.getCell(4)!=null && !row.getCell(4).equals("")){
							  			qtyValue		=	row.getCell(4).toString();
							  			if(qtyValue!=null && !qtyValue.equalsIgnoreCase("")) {
								  			try{
								  				if(qtyValue.substring(qtyValue.length()-2,qtyValue.length()).equals(".0")){
									  				qtyValue = qtyValue.substring(0,qtyValue.length()-2);
									  	        }
								  			}catch(Exception ex){
								  				request.setAttribute("Alert", "Invalid Data Found  For Quantity"+qtyValue);
								  				return mapping.findForward("success");
								  			}
							  			}
							  			
							  			if (!util.isNumber(qtyValue)) {
							  				request.setAttribute("Alert", "Invalid Data Found  For Quantity : "+qtyValue);
							  				return mapping.findForward("success");
							  			}
							  			
							  			
							  		if(row.getCell(5)!=null && !row.getCell(5).equals("")){
							  			expDate		=	row.getCell(5).toString();
							  			if(expDate!=null && !expDate.equalsIgnoreCase(""))
							  			try{
							  			}catch(Exception ex){
							  				request.setAttribute("Alert", "Invalid Data Found  For ExpiryDate"+expDate);
							  				return mapping.findForward("success");
							  			}
							  			
							  		}
							  	
							  		}
							  		String rowMapKey = "";
							  		if(storeId>0){
							  			rowMapKey = materialId+"-"+batchNo+"-"+""+storeId+"-"+expDate;
							  		}else{
							  			rowMapKey = materialId+"-"+batchNo+"-"+expDate;
							  		}
							  		 
							  		if(rowMapKey != "" && dataRowMap.containsKey(rowMapKey)){
							  			request.setAttribute("Alert", "Duplicate Data Found for MaterialId, BatchNo, StoreId, ExpiryDate combination "+rowMapKey);
							  			return mapping.findForward("success");
							  		}else{
							  			if(rowMapKey != ""){
							  				dataRowMap.put(rowMapKey, rowMapKey);
							  			}
							  			
							  		}
							  		Date finalExp=sdf5.parse(expDate);
							  		String valueExp=sdf4.format(finalExp);
							  		if(materialId!=null && batchNo!=null && storeValue!=null && expDate!=null && qtyValue!=null && qty>=0){
							  			InventoryBatchTbl ibTbl =(InventoryBatchTbl)util.getObjectWithFourConditions("InventoryBatchTbl", "msMatServiceHeaderSpTbl.materialServiceSpId", materialId, "batchNo", batchNo, "masterStoreTbl.storeId", storeValue,"expDate",valueExp);
								  		 if(ibTbl==null){
								  			request.setAttribute("Alert", "No data found for material Id :"+materialId);
								  			return mapping.findForward("success");
								  		  }
								  	  }
							  	}
							  	 
						    }
						    for (int rowIndex = 1; rowIndex <= sheet.getLastRowNum(); rowIndex++) {
						    	Row row = null;
						    	if(sheet != null){
						    		row =  sheet.getRow(rowIndex);
						    	}
						    		
							  	  if (row != null && !row.equals("") && !row.getCell(1).toString().equals("")) {
							  		updateFlag			=	false; 
							  		if(row.getCell(0)!=null && !row.getCell(0).equals("")){
							  		}
							  		if(row.getCell(1)!=null && !row.getCell(1).equals("")){
							  			materialId	=	row.getCell(1).getStringCellValue();
							  		}else{
							  			validCheck=false;
							  			rowIndex=sheet.getLastRowNum();
							  		}
							  		if(validCheck && row.getCell(2)!=null && !row.getCell(2).equals("")){
							  			batchNo		=	row.getCell(2).toString();
							  			if(batchNo.length()>2 && batchNo.substring(batchNo.length()-2,batchNo.length()).equals(".0")){
							  				batchNo		=	batchNo.substring(0,batchNo.length()-2);
							  			}
							  		}
							  		if(validCheck && row.getCell(3)!=null && !row.getCell(3).equals("")){
							  			storeValue	=	row.getCell(3).toString();
							  			if(storeValue.length()>2 && storeValue.substring(storeValue.length()-2,storeValue.length()).equals(".0")){
							  				storeId		=	Integer.parseInt(storeValue.substring(0, storeValue.length()-2));
							  				storeValue = storeValue.substring(0, storeValue.length()-2);
							  			}
							  			
							  		}
							  		if(validCheck && row.getCell(4)!=null && !row.getCell(4).equals("")){
							  			qtyValue		=	row.getCell(4).toString();
							  			
							  			if(qtyValue.length()>2 && qtyValue.substring(qtyValue.length()-2,qtyValue.length()).equals(".0")){
							  				qtyValue		=	row.getCell(4).toString();
							  		}
							  		if(validCheck && row.getCell(5)!=null && !row.getCell(5).equals("")){
							  			expDate		=	row.getCell(5).toString();
							  		}
							  		
							  		boolean flag2=util.isNumber(qtyValue);
							  		if(qtyValue!=null && !qtyValue.equalsIgnoreCase("") && flag2)
									  	qty 			=	Integer.parseInt(qtyValue);
							  		}
							  		InventoryBatchTbl ibTbl =null;
							  		int quantiyInitial=0;
							  		Date FinalExp=sdf5.parse(expDate);
							  		String valueExp=sdf4.format(FinalExp);
							  		
							  		if(FinalExp.before(resultdate)){
							  			request.setAttribute("Alert", "Date expired for material"+materialId);
							  			return mapping.findForward("success");
							  		}
								  	if(validCheck && materialId!=null && batchNo!=null && storeValue!=null && expDate!=null && qtyValue!=null && qty>=0){
								  		 ibTbl =(InventoryBatchTbl)util.getObjectWithFourConditions("InventoryBatchTbl", "msMatServiceHeaderSpTbl.materialServiceSpId", materialId, "batchNo", batchNo, "masterStoreTbl.storeId", storeValue,"expDate",valueExp);
								  		 if(ibTbl!=null){
								  			quantiyInitial=ibTbl.getQuantity();
								  			ibTbl.setQuantity(qty);
								  			ibTbl.setUpdatedBy(user.getUserName());
								  			ibTbl.setUpdatedDate(resultdate);
								  			updateFlag	=	util.update(ibTbl);
								  		  }
								  	  }
								  	  if(updateFlag){
								  		flagSave=true;
								  		StockReconciliation sr                  = new StockReconciliation();
								  		sr.setBatchNo(ibTbl.getBatchNo());
					    				sr.setMaterialServiceSpId(ibTbl.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId());
					    				sr.setMaterialdocid(ibTbl.getMaterialDocumentId());
					    				sr.setGeneratedBy(genBy);
					    				sr.setGeneratedDate(resultdate);
					    				sr.setGeneratedTime(resultdate);
					    				sr.setQuantity(quantiyInitial);
					    				sr.setStoreId(ibTbl.getMasterStoreTbl().getStoreId());
					    				sr.setProductionDate(new Date(expDate));
					    				sr.setIssueQuantity(qty);
					    				util.save(sr);
								  	  }
								  	  if(validCheck && !updateFlag){
								  		throwAlert=materialId+","+throwAlert;
								  	  }
						         }
					  	    }
					    	myFile.destroy();
					    	if(file.delete())
					    		folder.delete();
					  	  }
					   }
			    	}catch(FileNotFoundException e){
			    		util.printStackTraceMessage(e);
			    		request.setAttribute("Alert", "Please Upload a File ");
			    		log.error(e);
			    	}
					finally{
					if (outputStream != null) {
						if(throwAlert!=null && !throwAlert.equalsIgnoreCase("")){
							request.setAttribute("Alert", "List Of Items Not Saved ["+throwAlert.substring(0,throwAlert.length()-1)+"]");
						}else{
							if(updateFlag || flagSave){
								request.setAttribute("Alert", "Quantity Updated Successfully");
							}
						}
						System.out.println(throwAlert);
				        outputStream.close();
						}
							if(fis != null) {
								fis.close();
							}
						}
					}
				}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
 		return mapping.findForward("success");
	}
//Added code for Update mrp by vittal
public ActionForward updateMrp(final ActionMapping mapping, final ActionForm form, final HttpServletRequest request, final HttpServletResponse response) throws Exception {
    stockReconciliationDBAction.log.info((Object)"-----: update mrp Method :-----");
    try {
        int countrows = 0;
        final HttpSession session = request.getSession(false);
        final UserProfilesTbl user = (UserProfilesTbl)session.getAttribute("LoginDetails");
        String genBy = user.getUserName() + "-";
        if (user.getEmpDetailsTbl() != null) {
            genBy += this.util.getDoctorFullName(user.getEmpDetailsTbl());
        }
      
        Integer locId = 0;
        if (request.getParameter("location") != null && !request.getParameter("location").equals("")) {
            locId = Integer.parseInt(request.getParameter("location"));
        }
        final long serverTime = System.currentTimeMillis();
        final Date resultdate = new Date(serverTime);
        final SimpleDateFormat expiryDate = new SimpleDateFormat("yyyy-MM-dd");
        if (request.getParameter("matTblLength") != null && !request.getParameter("matTblLength").equals("")) {
            countrows = Integer.parseInt(request.getParameter("matTblLength"));
            for (int i = 1; i <= countrows; ++i) {
                if (request.getParameter("check" + i) != null && !request.getParameter("check" + i).equals("")) {
                    if (request.getParameter("materialDesc" + i) == null || !request.getParameter("materialDesc" + i).equals("")) {}
                    if (request.getParameter("materialName" + i) == null || !request.getParameter("materialName" + i).equals("")) {}
                    if (request.getParameter("UOM" + i) == null || !request.getParameter("UOM" + i).equals("")) {}
                    if (request.getParameter("expDate" + i) == null || !request.getParameter("expDate" + i).equals("")) {}
                    if (request.getParameter("reqdQuant" + i) != null && !request.getParameter("reqdQuant" + i).equals("") && request.getParameter("UOM" + i) != null && !request.getParameter("UOM" + i).equals("") && request.getParameter("materialName" + i) != null && !request.getParameter("materialName" + i).equals("")) {
                        final Session session2 = (Session)HibernateUtil.getSessionFactory().openSession();
                        try {
                            session2.beginTransaction();
                            Query query = null;
                            Query query1 = null;
                               query = (Query)session2.createSQLQuery("update inventory_batch_tbl set mrp='" + (request.getParameter("reqdQuant" + i)) + "', updated_date='" + new SimpleDateFormat("yyyy-MM-dd hh:mm:ss").format(resultdate) + "',updated_by='" + genBy + "' where material_service_sp_id ='" + request.getParameter("materialName" + i) + "' and batch_no='" + request.getParameter("UOM" + i) + "' and exp_date='"+expiryDate.format(new SimpleDateFormat("dd-MM-yyyy").parse(request.getParameter("expDate" + i)))+"'  and location_id='"+locId+"' ");

								query1 = (Query)session2.createSQLQuery("update goods_receive_item_tbl set mrp='" + (request.getParameter("reqdQuant" + i)) + "' "
		+ " where material_service_sp_id ='" + request.getParameter("materialName" + i) + "'"
				+ " and batch_no='" + request.getParameter("UOM" + i) + "' and expiry_date='"+expiryDate.format(new SimpleDateFormat("dd-MM-yyyy").parse(request.getParameter("expDate" + i)))+"' and location_id='"+locId+"' ");
                            	query.executeUpdate();
                            	query1.executeUpdate();
                            	request.setAttribute("status", (Object)"MRP updated sucessfully");
                            session2.getTransaction().commit();
                        }
                        catch (Exception e) {
                        	request.setAttribute("status", (Object)"Faied to update the MRP");
                            this.util.printStackTraceMessage(e);
                            stockReconciliationDBAction.log.error((Object)e);
                            session2.getTransaction().rollback();
                        }
                        finally {
                            if (session2.isOpen()) {
                                session2.close();
                            }
                        }
                    }
                }
            }
        }
    }
    catch (Exception e2) {
        this.util.printStackTraceMessage(e2);
        request.setAttribute("status", (Object)"Failed To Update");
        stockReconciliationDBAction.log.error((Object)e2);
    }
    return mapping.findForward("success");
}
// Added by varshini for export sample template
public ActionForward downloadSampleExcelTemplate(ActionMapping mapping, ActionForm form,HttpServletRequest request, HttpServletResponse response) throws Exception {
	try {
		XSSFWorkbook workbook = new XSSFWorkbook();
        XSSFSheet sheet = 	null;
	       if(request.getParameter("transcationName")!=null && request.getParameter("transcationName").equalsIgnoreCase("stockReconciliation")){
			  sheet			=	workbook.createSheet("StockReconciliationTemplate");
	      }
        
        Row headerRow = sheet.createRow(0);
        
        CellStyle headerStyle = workbook.createCellStyle();
        headerStyle.setAlignment(CellStyle.ALIGN_CENTER);
        headerStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
        headerStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
        headerStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
        headerStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
        headerStyle.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
        headerStyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
        
        XSSFFont headerFont = workbook.createFont();
        headerFont.setFontHeightInPoints((short) 12);
        headerFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
        headerStyle.setFont(headerFont);
       if(request.getParameter("transcationName")!=null && request.getParameter("transcationName").equalsIgnoreCase("stockReconciliation")){
			  int i=0;
		        for (String header : NeuraConstants.Stock_Reconciliation_Template) {
		        	Cell headerCell = headerRow.createCell(i);
		            headerCell.setCellValue(header);
		            headerCell.setCellStyle(headerStyle);
		        	i++;
				}
		        
		        //Setting Auto Column Width
		        for (int j = 0; j < NeuraConstants.Stock_Reconciliation_Template.size(); j++) {
		            sheet.autoSizeColumn(j);
		            sheet.setColumnWidth(j,sheet.getColumnWidth(j)*17/10);
		        }
		        
				response.setHeader("Content-Disposition", "attachment; filename=Stock_Reconciliation_Template.xlsx");
	      }
        ServletOutputStream out = response.getOutputStream();
        workbook.write(out);
        out.flush();
        out.close();
	} catch (Exception e) {
		log.error(e);
		util.printStackTraceMessage(e);
	}
	if(!response.isCommitted()){
    	return mapping.findForward("success");
    } else {
    	return null;
    }
}
public ActionForward reset(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception  {
	return mapping.findForward("success");
}
//Added By Ashok for stock reconciliation Approval 
@SuppressWarnings("unchecked")
public ActionForward searchReconciliationsItems(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
	
	String fromDate1=request.getParameter("fromDate");
	String toDate1=request.getParameter("toDate");
	
	Date fromDate=null;
	Date toDate=null;
	SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy");
	
	Integer locationId=0;
	Integer empTypeId=0;
	int isAdmin=0;
	HttpSession session						=	request.getSession(false);
	UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
	if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
		locationId	=	user.getMasterLocationTbl().getLocationId();
		if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getIsAdmin()!=null && user.getEmpDetailsTbl().getIsAdmin()==1){
			isAdmin=1;
		}
	}
	
	if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterEmpTypeTbl()!=null && user.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId()!=null){
		empTypeId	=	user.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId();
	}
	if(fromDate1!=null && !fromDate1.equals("")){
		fromDate=util.convertStringToDateFormat(fromDate1);
	}
	if(toDate1!=null && !toDate1.equals("")){
		toDate=util.convertStringToDateFormat(toDate1);
	}
	Collection<StockReconciliation> list	=	new ArrayList<StockReconciliation>();
	JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
	String sEcho 			= 	param.sEcho;
	long pageNo				=	0;
	if(param.iDisplayStart==0){
		pageNo				=	1;
	}else{
		pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
	}
	EntityWithPageCount ep	=	searchStockReconciliationItems(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,empTypeId,locationId,isAdmin);
	list					=	ep.getObjects();
	int iTotalRecords; // total number of records (unfiltered)
	int iTotalDisplayRecords; //value will be set when code filters patient by keyword
	JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
	iTotalRecords 			= 	ep.getPageCount();//list.size();
	iTotalDisplayRecords 	= 	ep.getPageCount();

	try {
		JsonObject jsonResponse = 	new JsonObject();			
		jsonResponse.addProperty("sEcho", sEcho);
		jsonResponse.addProperty("iTotalRecords", iTotalRecords);
		jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
		int i=1;
		for(StockReconciliation sr : list) {
			JsonArray row 	= 	new JsonArray();
			row.add(new JsonPrimitive(i));
			
			if(sr.getReconciliationId() != null && !sr.getReconciliationId().equals("")) {
				row.add(new JsonPrimitive(sr.getReconciliationId()));
			}else{
				row.add(new JsonPrimitive(""));
			}
			if(sr.getStoreId()!=null && sr.getStoreId() !=null){
				MasterStoreTbl mstbl = (MasterStoreTbl)util.getObjectWithTwoConditionsUniqueResult("MasterStoreTbl", "storeId", sr.getStoreId().toString(), "", "");
				row.add(new JsonPrimitive(mstbl.getStoreDesc()));
			}else{
				row.add(new JsonPrimitive(""));
			}
			if(sr.getLocationId()!=null && sr.getLocationId() !=null){
				MasterLocationTbl loctbl = (MasterLocationTbl)util.getObjectWithTwoConditionsUniqueResult("MasterLocationTbl", "locationId", sr.getLocationId().toString(), "", "");
				row.add(new JsonPrimitive(loctbl.getLocationDesc()));
			}else{
				row.add(new JsonPrimitive(""));
			}
			if(sr.getGeneratedBy()!=null && sr.getGeneratedBy() !=null){
				row.add(new JsonPrimitive(sr.getGeneratedBy()));
			}else{
				row.add(new JsonPrimitive(""));
			}
			if(sr.getGeneratedDate()!=null && sr.getGeneratedDate() !=null){
				row.add(new JsonPrimitive(sdf.format(sr.getGeneratedDate())));
			}else{
				row.add(new JsonPrimitive(""));
			}
			
			data.add(row);
			i++;
		}
		jsonResponse.add("aaData", data);
		response.getWriter().print(jsonResponse.toString());
		response.setContentType("text/html");
	    PrintWriter out 	= 	response.getWriter();
	    out.flush();
	    if(!response.isCommitted()) {
	    	return mapping.findForward("opsuccess");
	    } else {
	    	return null;
	    }	
	} catch (JsonIOException e) {
		log.error(e);
		response.setContentType("text/html");
		response.getWriter().print(e.getMessage());
		return mapping.findForward("success");
	}
}

@SuppressWarnings({ "rawtypes", "unchecked" })
public EntityWithPageCount searchStockReconciliationItems(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,int empTypeId,int isAdmin,int locationId) {
	
	
	SimpleDateFormat sdf				=	new SimpleDateFormat("yyyy-MM-dd");		
	Date currDate						=	new Date();
	List screeningList 					= 	null;
	List screeningListFinal 			=	new ArrayList(); 	
	List<StockReconciliation> screeningListSize = 	null;
	Date   tDate = null;
	if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
		Calendar cal2					=	Calendar.getInstance();
		cal2.setTime(toDate);
		cal2.add(Calendar.DAY_OF_YEAR, 1);
		tDate=cal2.getTime();
	}
	Session session  	=	HibernateUtil.getSessionFactory().openSession();
	try{			
		session.beginTransaction();			
		StringBuffer queryBuf			=	new StringBuffer("select DISTINCT  s.reconciliationId,s.storeId,s.locationId,s.generatedBy,s.generatedDate from StockReconciliation s where s.approvalFlag='0' "); 
		
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			queryBuf.append("and  date(s.generatedDate) >= '"+sdf.format(fromDate)+"' and date(s.generatedDate) < '"+sdf.format(tDate)+"'");
		    
		}else{
			queryBuf.append("and"+util.getDateFunction()+"(date(s.generatedDate)) = '"+sdf.format(currDate)+"'");
		}
		if(locationId!=0 ){
			queryBuf.append(" and s.locationId = '"+locationId+"' ");
		}
		if(searchString!=null && !searchString.equals("")){
			queryBuf.append(" and ((UPPER(to_char(s.reconciliationId)) like '%"+searchString+"%') or (UPPER(s.generatedBy) like '%"+searchString+"%') or (UPPER(to_char(s.storeId)) like '%"+searchString+"%') or (UPPER(to_char(s.locationId)) like '%"+searchString+"%') or (UPPER(s.generatedBy) like '%"+searchString+"%') )");
		}
		queryBuf.append(" group by s.reconciliationId,s.generatedBy,s.storeId,s.generatedDate,s.locationId ");
		
		
		switch(sortColumn) {
				case 0:   
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by s.reconciliationId "+sortD+"");
					break;
				case 1:
					queryBuf.append(" order by s.storeId "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by s.locationId "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by s.generatedDate "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by s.generatedBy "+sortDirection+"");
					break;	
		}
		
		String query			=	queryBuf.toString();
		
		screeningListSize = session.createQuery(query).list();
		
		Query qry = session.createQuery(query).setMaxResults(pageSize);
		
		qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
		
		screeningList = (List) qry.list();
		if(screeningList!=null && screeningList.size()>0){
			StockReconciliation	reconTbl	=	null;
			for (int i = 0; i < screeningList.size(); i++) {
				Object[] obj	=	(Object[])screeningList.get(i);
				if(obj!=null && obj.length >0){
					reconTbl	=	new StockReconciliation();
					if(obj[0]!=null && obj[0]!=""){
						reconTbl.setReconciliationId(Integer.parseInt(obj[0].toString()));
					}if(obj[1]!=null && obj[1]!=""){
						reconTbl.setStoreId(Integer.parseInt(obj[1].toString()));
				    }
					if(obj[2]!=null && obj[2]!=""){
						reconTbl.setLocationId(Integer.parseInt(obj[2].toString()));
				    }
					if(obj[3]!=null && obj[3]!=""){
						reconTbl.setGeneratedBy(obj[3].toString());
					}
					if(obj[4]!=null && obj[4]!="" && !obj[4].equals("")){
						reconTbl.setGeneratedDate((Date)obj[4]);
					}
					
					screeningListFinal.add(reconTbl);
				}
			}
		}
		session.getTransaction().commit();
	} catch(Exception e) { 
		session.getTransaction().rollback();
		log.error(e);
	}finally{
		if(session.isOpen()){
			session.close();
		}
	}
	return new EntityWithPageCount(screeningListFinal, screeningListSize.size());
}

@SuppressWarnings("rawtypes")
public ActionForward displayReconciliationItems(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
	String reconciliationId			=	request.getParameter("reconciliationId");
	ArrayList arrayList 	=	util.tableDetailsList("StockReconciliation", "reconciliationId",reconciliationId,"approvalFlag","0","","");
	request.setAttribute("reconciliationItemsBean", arrayList);
	request.setAttribute("buttonText",new String("update"));						
	return mapping.findForward("display");
}

//Added By Ashok

@SuppressWarnings("unused")
public ActionForward saveDiscardItems(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
	try{
		DiscardItemsTbl dit                  	= new DiscardItemsTbl();
		long Quantity							=	0l;
		long totalQuantity						=	0l;
		long issuedQty							= 	0l;
		int countrows							=	0;
		HttpSession session			=	request.getSession(false);
		UserProfilesTbl user		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		String genBy				=	user.getUserName()+"-";
		SimpleDateFormat sdf						=	new SimpleDateFormat("dd/MM/yyyy");
		if(user.getEmpDetailsTbl()!=null ){
			genBy				=	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
		}
		Integer storeId=0;
		Integer locId=0;
		String disMethod="";
		String comments="";
		long serverTime 					=	System.currentTimeMillis();
		java.util.Date resultdate 			=	new java.util.Date(serverTime);
		//SimpleDateFormat expiryDate				=	new SimpleDateFormat("dd/MM/yyyy");
		
			if(request.getParameter("matTblLength")!=null && !request.getParameter("matTblLength").equals("")){
				countrows	=	Integer.parseInt(request.getParameter("matTblLength"));
				long issueQty						=	0l;
				String transferItemId = "";
				String result 	=	"";
				boolean flag = false;
				if(request.getParameter("fromStore")!=null && !request.getParameter("fromStore").equals("")){
					storeId=Integer.parseInt(request.getParameter("fromStore"));
				}
				if(request.getParameter("location")!=null && !request.getParameter("location").equals("")){
					locId=Integer.parseInt(request.getParameter("location"));
				}
				if(request.getParameter("discardMethod")!=null && !request.getParameter("discardMethod").equals("")){
					disMethod=request.getParameter("discardMethod");
				}
				if(request.getParameter("comments")!=null && !request.getParameter("comments").equals("")){
					comments=request.getParameter("comments");
				}
				Integer discardMaId=util.getMaxId("DiscardItemsTbl","discardId");
				
				if(discardMaId>=1)
					discardMaId=discardMaId+1;
				else
					discardMaId=1;
				
				for(int i=1;i<=countrows;i++){
					issueQty =	0l;
					transferItemId = "";
					Quantity = 0l;
					
					if(request.getParameter("check"+i)!=null && !request.getParameter("check"+i).equals("")){
						
						if(request.getParameter("materialDesc"+i)!=null && !request.getParameter("materialDesc"+i).equals("")){
							dit.setMaterialDesc(request.getParameter("materialDesc"+i));
						}
						if(request.getParameter("materialName"+i)!=null && !request.getParameter("materialName"+i).equals("")){
							dit.setMaterialServiceSpId(request.getParameter("materialName"+i));
						}
						if(request.getParameter("mDocId"+i)!=null && !request.getParameter("mDocId"+i).equals("")){
							dit.setMaterialDocId(request.getParameter("mDocId"+i));
						}
						if(request.getParameter("UOM"+i)!=null && !request.getParameter("UOM"+i).equals("")){
							dit.setBatchNo(request.getParameter("UOM"+i));
						}
						if(request.getParameter("expDate"+i)!=null && !request.getParameter("expDate"+i).equals("")){
							dit.setExpiryDate(sdf.parse(request.getParameter("expDate"+i)));
						}
						if(request.getParameter("quantOnHand"+i)!=null && !request.getParameter("quantOnHand"+i).equals("")){
							dit.setExistingQty(Integer.parseInt(request.getParameter("quantOnHand"+i)));
						}
						if(request.getParameter("reqdQuant"+i)!=null && !request.getParameter("reqdQuant"+i).equals("")){
							dit.setDiscardedQty(Integer.parseInt(request.getParameter("reqdQuant"+i)));
						}
						dit.setStoreId(storeId);
						MasterLocationTbl m = new MasterLocationTbl();
						m.setLocationId(locId);
						dit.setMasterLocationTbl(m);
						dit.setDiscardMethod(disMethod);
						dit.setComments(comments);
						dit.setGeneratedBy(genBy);
						dit.setGeneratedDate(resultdate);
						dit.setGeneratedTime(resultdate);
						dit.setAprrovalFlag(0);
						dit.setDiscardId(discardMaId);
			    		flag = util.save(dit);
				}
					}
				if(flag){
					 request.setAttribute("status"," Items Discarded Sucessfully");
				}
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			request.setAttribute("status","Failed To Save");
			log.error(e);
		}
	return mapping.findForward("success");
}
@SuppressWarnings("unchecked")
public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
	
	String fromDate1=request.getParameter("fromDate");
	String toDate1=request.getParameter("toDate");
	Date fromDate=null;
	Date toDate=null;
	SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy");
	
	Integer locationId=0;
	Integer empTypeId=0;
	int isAdmin=0;
	HttpSession session						=	request.getSession(false);
	UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
	if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
		locationId	=	user.getMasterLocationTbl().getLocationId();
		if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getIsAdmin()!=null && user.getEmpDetailsTbl().getIsAdmin()==1){
			isAdmin=1;
		}
	}
	if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterEmpTypeTbl()!=null && user.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId()!=null){
		empTypeId	=	user.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId();
	}
	if(fromDate1!=null && !fromDate1.equals("")){
		fromDate=util.convertStringToDateFormat(fromDate1);
	}
	if(toDate1!=null && !toDate1.equals("")){
		toDate=util.convertStringToDateFormat(toDate1);
	}
	Collection<DiscardItemsTbl> list	=	new ArrayList<DiscardItemsTbl>();
	JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
	String sEcho 			= 	param.sEcho;
	long pageNo				=	0;
	if(param.iDisplayStart==0){
		pageNo				=	1;
	}else{
		pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
	}
	EntityWithPageCount ep	=	searchDiscardItemWL(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,locationId,empTypeId,isAdmin);
	list					=	ep.getObjects();
	int iTotalRecords; // total number of records (unfiltered)
	int iTotalDisplayRecords; //value will be set when code filters patient by keyword
	JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
	iTotalRecords 			= 	ep.getPageCount();//list.size();
	iTotalDisplayRecords 	= 	ep.getPageCount();

	try {
		JsonObject jsonResponse = 	new JsonObject();			
		jsonResponse.addProperty("sEcho", sEcho);
		jsonResponse.addProperty("iTotalRecords", iTotalRecords);
		jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
		int i=1;
		for(DiscardItemsTbl ed : list) {
			JsonArray row 	= 	new JsonArray();
			row.add(new JsonPrimitive(i));
			
			if(ed.getDiscardId() != null && !ed.getDiscardId().equals("")) {
				row.add(new JsonPrimitive(ed.getDiscardId()));
			}else{
				row.add(new JsonPrimitive(""));
			}
			if(ed.getStoreId()!=null && ed.getStoreId() !=null){
				MasterStoreTbl mstbl = (MasterStoreTbl)util.getObjectWithTwoConditionsUniqueResult("MasterStoreTbl", "storeId", ed.getStoreId().toString(), "", "");
				row.add(new JsonPrimitive(mstbl.getStoreDesc()));
			}else{
				row.add(new JsonPrimitive(""));
			}
			if(ed.getDiscardMethod()!=null && ed.getDiscardMethod() !=null){
				row.add(new JsonPrimitive(ed.getDiscardMethod()));
			}else{
				row.add(new JsonPrimitive(""));
			}
			if(ed.getGeneratedBy()!=null && ed.getGeneratedBy() !=null){
				row.add(new JsonPrimitive(ed.getGeneratedBy()));
			}else{
				row.add(new JsonPrimitive(""));
			}
			if(ed.getGeneratedTime()!=null && ed.getGeneratedTime() !=null){
				row.add(new JsonPrimitive(sdf.format(ed.getGeneratedTime())));
			}else{
				row.add(new JsonPrimitive(""));
			}
			if(ed.getStoreId()!=null && ed.getStoreId() !=null){
				row.add(new JsonPrimitive(ed.getStoreId()));
			}else{
				row.add(new JsonPrimitive(""));
			}
			
			data.add(row);
			i++;
		}
		jsonResponse.add("aaData", data);
		response.getWriter().print(jsonResponse.toString());
		response.setContentType("text/html");
	    PrintWriter out 	= 	response.getWriter();
	    out.flush();
	    if(!response.isCommitted()) {
	    	return mapping.findForward("opsuccess");
	    } else {
	    	return null;
	    }	
	} catch (JsonIOException e) {
		log.error(e);
		response.setContentType("text/html");
		response.getWriter().print(e.getMessage());
		return mapping.findForward("opsuccess");
	}
}
@SuppressWarnings({ "unchecked", "rawtypes" })
public EntityWithPageCount searchDiscardItemWL(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,int locationId,int empTypeId,int isAdmin) {
	
	
	SimpleDateFormat sdf				=	new SimpleDateFormat("yyyy-MM-dd");		
	Date currDate						=	new Date();
	List screeningList 					= 	null;
	List screeningListFinal 			=	new ArrayList(); 	
	List<PatientPrescribeDrugsTbl> screeningListSize = 	null;
	Date   tDate = null;
	if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
		Calendar cal2					=	Calendar.getInstance();
		cal2.setTime(toDate);
		cal2.add(Calendar.DAY_OF_YEAR, 1);
		tDate=cal2.getTime();
	}
	Session session  	=	HibernateUtil.getSessionFactory().openSession();
	try{			
		session.beginTransaction();			
		StringBuffer queryBuf			=	new StringBuffer("select DISTINCT  e.discardId,e.storeId,e.discardMethod,e.generatedBy,e.generatedDate from DiscardItemsTbl e where e.aprrovalFlag=0 "); 
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			queryBuf.append(" and date(e.generatedDate) >= '"+sdf.format(fromDate)+"' and date(e.generatedDate) < '"+sdf.format(tDate)+"'");
		}else{
			queryBuf.append(" and ("+util.getDateFunction()+"(date(e.generatedDate)) = '"+sdf.format(currDate)+"') ");
		}
		if(locationId!=0 &&  isAdmin!=1){
			queryBuf.append(" and e.masterLocationTbl.locationId = '"+locationId+"' ");
		}
		if(searchString!=null && !searchString.equals("")){
			queryBuf.append(" and ((UPPER(to_char(e.discardId)) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%') or (UPPER(to_char(e.storeId)) like '%"+searchString+"%') or (UPPER(e.discardMethod) like '%"+searchString+"%')  or (UPPER(e.generatedBy) like '%"+searchString+"%') or (UPPER(to_char(e.generatedTime)) like '%"+searchString+"%') )");
		}
		queryBuf.append(" group by e.discardId,e.generatedBy,e.storeId,e.generatedDate,e.discardMethod,e.generatedDate,e.generatedTime ");
		
		switch(sortColumn) {
			case 0:
				String sortD=sortDirection.equals("asc") ? "desc" : "asc";
				queryBuf.append(" order by e.discardId "+sortD+"");
				break;
			case 1:
				queryBuf.append(" order by e.generatedDate "+sortDirection+"");
				break;
			case 2:
				queryBuf.append(" order by e.generatedTime "+sortDirection+"");
				break;	
			case 3:
				queryBuf.append(" order by e.storeId "+sortDirection+"");
				break;
			case 4:
				queryBuf.append(" order by e.discardMethod "+sortDirection+"");
				break;	
			case 5:
				queryBuf.append(" order by e.generatedBy "+sortDirection+"");
				break;	
		}
		
		String query			=	queryBuf.toString();
		screeningListSize=session.createQuery(query).list();
		Query qry = session.createQuery(query).setMaxResults(pageSize);
		qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
		screeningList = (List) qry.list();
		if(screeningList!=null && screeningList.size()>0){
			
			DiscardItemsTbl	dit	=	null;
			for (int i = 0; i < screeningList.size(); i++) {
				Object[] obj	=	(Object[])screeningList.get(i);
				if(obj!=null && obj.length >0){
					dit	=	new DiscardItemsTbl();
					
					if(obj[0]!=null && obj[0]!=""){
						dit.setDiscardId(Integer.parseInt(obj[0].toString()));
						if(obj[1]!=null && obj[1]!=""){
							dit.setStoreId(Integer.parseInt(obj[1].toString()));
						}
						if(obj[2]!=null && obj[2]!=""){
							dit.setDiscardMethod(obj[2].toString());
						}
						if(obj[3]!=null && obj[3]!=""){
							dit.setGeneratedBy(obj[3].toString());
						}
						if(obj[4]!=null && obj[4]!=""){
							dit.setGeneratedTime((Date)obj[4]);
						}
					}
					screeningListFinal.add(dit);
				}
			}
		}
		session.getTransaction().commit();
	} catch(Exception e) { 
		session.getTransaction().rollback();
		log.error(e);
	}finally{
		if(session.isOpen()){
			session.close();
		}
	}
	return new EntityWithPageCount(screeningListFinal, screeningListSize.size());
}
@SuppressWarnings({ "rawtypes", "unused" })
public ActionForward display(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
	DiscardItemsTbl bean		=   new DiscardItemsTbl();
	String discardId			=	request.getParameter("discardId");
	ArrayList arrayList 	=	util.tableDetails("DiscardItemsTbl", "discardId",discardId );
	request.setAttribute("discardItemsBean", arrayList);
	request.setAttribute("buttonText",new String("update"));						
	return mapping.findForward("display");
}

@SuppressWarnings("unused")
public ActionForward approveDiscardedItems(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
	try{
		DiscardItemsTbl dit                  	= new DiscardItemsTbl();
		InventoryBatchTbl inv                  	= new InventoryBatchTbl();
		long Quantity							=	0l;
		long totalQuantity						=	0l;
		long issuedQty							= 	0l;
		int countrows							=	0;
		HttpSession session			=	request.getSession(false);
		UserProfilesTbl user		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		String genBy				=	user.getUserName()+"-";
		if(user.getEmpDetailsTbl()!=null ){
			genBy				=	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
		}
		Integer storeId=0;
		Integer locId=0;
		String disMethod="";
		String comments="";
		long serverTime 					=	System.currentTimeMillis();
		java.util.Date resultdate 			=	new java.util.Date(serverTime);
		
			if(request.getParameter("matTblLength")!=null && !request.getParameter("matTblLength").equals("")){
				countrows	=	Integer.parseInt(request.getParameter("matTblLength"));
				long issueQty						=	0l;
				String transferItemId = "";
				String result 	=	"";
				String discardId	="";
				boolean flag = false;
				boolean flagOne = false;
				if(request.getParameter("fromStore")!=null && !request.getParameter("fromStore").equals("")){
					storeId=Integer.parseInt(request.getParameter("fromStore"));
				}
				if(request.getParameter("location")!=null && !request.getParameter("location").equals("")){
					locId=Integer.parseInt(request.getParameter("location"));
				}
				if(request.getParameter("discardMethod")!=null && !request.getParameter("discardMethod").equals("")){
					disMethod=request.getParameter("discardMethod");
				}
				if(request.getParameter("comments")!=null && !request.getParameter("comments").equals("")){
					comments=request.getParameter("comments");
				}
				if(request.getParameter("discardId")!=null && !request.getParameter("discardId").equals("")){
					discardId=request.getParameter("discardId");
				}
				
				for(int i=1;i<=countrows;i++){
					issueQty =	0l;
					transferItemId = "";
					Quantity = 0l;
					String materialServiceSpId="";
					String batchNo="";
					String materialDocId="";
					String discardedQty="";
					if(request.getParameter("check"+i)!=null && !request.getParameter("check"+i).equals("")){
						
						if(request.getParameter("materialName"+i)!=null && !request.getParameter("materialName"+i).equals("")){
							materialServiceSpId	=	(request.getParameter("materialName"+i));
						}
						if(request.getParameter("UOM"+i)!=null && !request.getParameter("UOM"+i).equals("")){
							batchNo 	=	(request.getParameter("UOM"+i));
						}
						if(request.getParameter("mDocId"+i)!=null && !request.getParameter("mDocId"+i).equals("")){
							materialDocId	=	(request.getParameter("mDocId"+i));
						}
						if(request.getParameter("reqdQuant"+i)!=null && !request.getParameter("reqdQuant"+i).equals("")){
							discardedQty	=	request.getParameter("reqdQuant"+i);
						}
						dit=(DiscardItemsTbl)util.getObjectWithFourConditions("DiscardItemsTbl", "discardId", discardId.toString(), "materialServiceSpId", materialServiceSpId,"batchNo",batchNo,"materialDocId",materialDocId);
						if(dit!=null && !dit.equals("")){
							dit.setAprrovalFlag(1);
							dit.setDiscardedQty(Integer.parseInt(discardedQty));
							dit.setComments(comments);
							flag = util.update(dit);
						}if(flag){
							inv=(InventoryBatchTbl)util.getObjectWithFourConditions("InventoryBatchTbl", "masterStoreTbl.storeId", dit.getStoreId().toString(), "msMatServiceHeaderSpTbl.materialServiceSpId", dit.getMaterialServiceSpId(),"batchNo",dit.getBatchNo(),"materialDocumentId",dit.getMaterialDocId());
							if(inv!=null && !inv.equals("")){
								inv.setQuantity(inv.getQuantity()-dit.getDiscardedQty());
								inv.setUpdatedBy(genBy);
								inv.setUpdatedDate(resultdate);
								flagOne = util.update(inv);
								
							}
						}
					}
				}
				if(flagOne){
					 request.setAttribute("status"," Discarded Items Approved Sucessfully");
				}
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			request.setAttribute("status","Failed To Approved");
			log.error(e);
		}
	return mapping.findForward("success");
}
















}
