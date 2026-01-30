package com.cgsl.neura.operations;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.poi.xssf.usermodel.XSSFRow;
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

import com.cgsl.neura.bean.InventoryBatchTbl;
import com.cgsl.neura.bean.StockReconciliation;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;

@SuppressWarnings({"unchecked","rawtypes","unlikely-arg-type"})
public class SCREENRECONCILIATIONDBAction extends DispatchAction{
	Utility	util				=	Utility.getInstance();
	Session session  	=	HibernateUtil.getSessionFactory().openSession();

	public ActionForward stockrecon(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		try{
			StockReconciliation sr                  = new StockReconciliation();
			int countrows							=	0;
			HttpSession session			=	request.getSession(false);
			UserProfilesTbl user		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy				=	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null ){
				genBy				=	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
		    Integer storeId                   = user.getMasterStoreTbl().getStoreId();
			long serverTime 					=	System.currentTimeMillis();
			java.util.Date resultdate 			=	new java.util.Date(serverTime);
			if(request.getParameter("matTblLength")!=null && !request.getParameter("matTblLength").equals("")){
					countrows	=	Integer.parseInt(request.getParameter("matTblLength"));
					String result 	=	"";
					for(int i=1;i<=countrows;i++){
						if(request.getParameter("check"+i)!=null && !request.getParameter("check"+i).equals("")){
							if(request.getParameter("reqdQuant"+i)!=null && !request.getParameter("reqdQuant"+i).equals("") && request.getParameter("UOM"+i)!=null && !request.getParameter("UOM"+i).equals("") && request.getParameter("materialName"+i)!=null && !request.getParameter("materialName"+i).equals("") ){
								Session session1  	=	HibernateUtil.getSessionFactory().openSession();
								try{
									 session1.beginTransaction();
									 ArrayList<Object> al = null;
								   	 Query query =null;
									 StringBuffer sd = new StringBuffer(" select material_document_id,exp_date from inventory_batch_tbl where material_service_sp_id='"+request.getParameter("materialName"+i)+"' and store_id='"+storeId+"' and batch_no='"+request.getParameter("UOM"+i)+"'");
				    			if(request.getParameter("mDocId"+i)!=null && !request.getParameter("mDocId"+i).equalsIgnoreCase("")){
				    				query = session1.createSQLQuery("update inventory_batch_tbl set quantity='"+request.getParameter("reqdQuant"+i)+"' where material_service_sp_id ='"+request.getParameter("materialName"+i)+"' and batch_no='"+request.getParameter("UOM"+i)+"' and store_id='"+storeId+"' and material_document_id='"+request.getParameter("mDocId"+i)+"'");
				    			}else{
									 query = session1.createSQLQuery("update inventory_batch_tbl set quantity='"+request.getParameter("reqdQuant"+i)+"' where material_service_sp_id ='"+request.getParameter("materialName"+i)+"' and batch_no='"+request.getParameter("UOM"+i)+"' and store_id='"+storeId+"' ");
				    			}
									 query.executeUpdate();
				    				 session1.getTransaction().commit();
				    				 request.setAttribute("status","Quantity updated sucessfully");
				    					 al =   (ArrayList<Object>) session1.createSQLQuery(sd.toString()).list();
				    					 Iterator it = al.iterator();
				    					 String a1 = "";
					    					Date a2 = null;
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
				    				sr.setMaterialdocid(a1);
				    				sr.setGeneratedBy(genBy);
				    				sr.setGeneratedDate(resultdate);
				    				if(result.length()>0 && !result.equalsIgnoreCase(""))
				    				sr.setQuantity(Integer.parseInt(result));
				    				sr.setStoreId(storeId);
				    				sr.setProductionDate(a2);
				    				sr.setIssueQuantity(result1);
				    				boolean flag = util.save(sr);
				    				if(flag){
				    					 request.setAttribute("status","Quantity saved sucessfully");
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
			java.util.Date resultdate 	=	new java.util.Date(System.currentTimeMillis());
			String serNo				=	"";
			String materialId			=	"";
			String batchNo				=	"";
			String storeValue			=	"";
			String expDate				=	"";
			String qtyValue				=	"";
			int qty						=	0;
			String throwAlert			=	"";
			FileOutputStream outputStream= null;
			FileInputStream fis = null;
			boolean	updateFlag			=	false;
			boolean validCheck			=	true;
			synchronized (this) {
				try{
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
						    fis = new FileInputStream(file);
						    XSSFWorkbook wb = new XSSFWorkbook(fis);   
						    XSSFSheet sheet = wb.getSheetAt(0);
						    for (int rowIndex = 1; rowIndex <= sheet.getLastRowNum(); rowIndex++) {
						    	XSSFRow row = sheet.getRow(rowIndex);
							  	  if (row != null && !row.equals("")) {
							  		updateFlag			=	false; 
							  		if(row.getCell(0)!=null && !row.getCell(0).equals("")){
							  			 serNo			=	row.getCell(0).getRawValue();
							  			if(serNo!=null && !serNo.equalsIgnoreCase("")) {
										}
							  		}
							  		if(row.getCell(1)!=null && !row.getCell(1).equals("")){
							  			materialId	=	row.getCell(1).getStringCellValue();
							  		}else{
							  			validCheck=false;
							  		}
							  		if(validCheck && row.getCell(2)!=null && !row.getCell(2).equals("")){
							  			batchNo		=	row.getCell(2).toString();
							  			if(batchNo.length()>2 && batchNo.substring(batchNo.length()-2,batchNo.length()).equals(".0")){
							  				batchNo		=	row.getCell(2).getRawValue();
							  			}
							  		}
							  		if(validCheck && row.getCell(3)!=null && !row.getCell(3).equals("")){
							  			storeValue	=	row.getCell(3).getRawValue();
							  			if(storeValue!=null && !storeValue.equalsIgnoreCase("")) {
										}
							  		}
							  		if(validCheck && row.getCell(4)!=null && !row.getCell(4).equals("")){
							  			expDate		=	row.getCell(4).toString();
							  		}
							  		if(validCheck && row.getCell(5)!=null && !row.getCell(5).equals("")){
							  			qtyValue		=	row.getCell(5).toString();
							  			
							  			if(qtyValue.length()>2 && qtyValue.substring(qtyValue.length()-2,qtyValue.length()).equals(".0")){
							  				qtyValue		=	row.getCell(5).getRawValue();
							  			}
							  		boolean flag2=util.isNumber(qtyValue);
							  		if(qtyValue!=null && !qtyValue.equalsIgnoreCase("") && flag2)
									  	qty 			=	Integer.parseInt(qtyValue);
							  		}
								  	  if(materialId!=null && batchNo!=null && storeValue!=null && expDate!=null && qtyValue!=null && qty>=0){
								  		 InventoryBatchTbl ibTbl =(InventoryBatchTbl)util.getObjectWithFourConditions("InventoryBatchTbl", "msMatServiceHeaderSpTbl.materialServiceSpId", materialId, "batchNo", batchNo, "masterStoreTbl.storeId", storeValue,"expDate",expDate);
								  		 if(ibTbl!=null){
								  			ibTbl.setQuantity(qty);
								  			ibTbl.setUpdatedBy(user.getUserName());
								  			ibTbl.setUpdatedDate(resultdate);
								  			updateFlag	=	util.update(ibTbl);
								  		  }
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
			    	}catch(Exception e){
			    		util.printStackTraceMessage(e);
			    		log.error(e);
			    	}
					finally{
					if (outputStream != null) {
						if(throwAlert!=null && !throwAlert.equalsIgnoreCase("")){
							request.setAttribute("Alert", "List Of Items Not Saved ["+throwAlert.substring(0,throwAlert.length()-1)+"]");
						}else{
							if(updateFlag){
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
}
