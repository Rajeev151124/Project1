<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.HashMap"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.bean.RequestForQuotationTbl" %>
<%@ page import="com.cgsl.neura.bean.RequestForQuotationItemTbl" %> 
<%  Utility util = Utility.getInstance(); %>	
<jsp:useBean id="qbean" class="com.cgsl.neura.bean.RequestForQuotationTbl" scope="page" />
<%HttpSession userses1=request.getSession(false);%>
			<!DOCTYPE html>
			<html xmlns="http://www.w3.org/1999/xhtml">
			<head>
			<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
			<title>..::Quotation ::..</title>
			 <script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
			 <script language="javascript" type="text/javascript">

			 <%
			 	TokenProcessor tp		=	TokenProcessor.getInstance();
			 	tp.saveToken(request);
			 %>
						var rowValue=0;
						function addRowToPTable(line) 
						{
							var uom		=	document.getElementById('hcondUnitOfMeas'+line+'1').value;
							var uomID	=	document.getElementById('hcondUnitOfMeasID'+line+'1').value;
							var mlastRow =	document.getElementById('pr'+line).rows.length;
							var tbl 	=	document.getElementById('pr'+line);
							var lastRow =	tbl.rows.length-1;
							 // if there's no header row in the table, then iteration = lastRow + 1
							var iteration = lastRow-1;
							var row 	=   tbl.insertRow(lastRow);

							  // create a new cell  --0 or Index
							  //var cell0 = row.insertCell(0);
							 // var textNode = document.createTextNode(iteration);
							 // cell0.appendChild(textNode);
							 
							  // create a new cell  --0
							  var cell0 = row.insertCell(0);
							  var el0 = document.createElement('input');
							  el0.type = 'Checkbox';
							  el0.name = 'txtRow1' + line+iteration;
							  el0.id = 'txtRow1' + line+iteration;
							  el0.value=iteration;
							  el0.size = 11;
							  cell0.appendChild(el0);
							  el0.checked='checked';
							   
								// create a new cell  --1
							  var cell1 = row.insertCell(1);
							  var el1 = document.createElement('input');
							  el1.type = 'text';
							  el1.name = 'condQuantity' + line+iteration;
							  el1.id = 'condQuantity' + line+iteration;
							  el1.size = 8;
							  el1.className	=	"input_field_medium validate[required,custom[onlyNumbers],maxSize[4]]";
							  cell1.appendChild(el1);

							  
								// create a new cell  --2
							  var cell2 = row.insertCell(2);
							  var el2h = document.createElement('input');
							  el2h.type = 'hidden';
										  el2h.name = 'hcondUnitOfMeasID' + line+iteration;
										  el2h.id = 'hcondUnitOfMeasID' + line+iteration;
										  el2h.value = uomID;
							  var el2 = document.createTextNode(' ') ;
							  cell2.appendChild(el2);
								cell2.appendChild(el2h);
								
							   // create a new cell   --3
							  var cell3 = row.insertCell(3);
							  var el3 = document.createElement('input') ;
							  el3.name = 'amount' + line+iteration;
							  el3.id = 'amount' + line+iteration;
							  el3.size = 8;
							  el3.className	=	"input_field_medium validate[required,custom[amount],maxSize[10]]";
							  cell3.appendChild(el3) 
							  							 
							   // create a new cell   --4
							  var cell4 = row.insertCell(4);
							  var el4 = document.createTextNode(" ");
							  cell4.appendChild(el4);
							 

							  // create a new cell   --5
							  var cell5 = row.insertCell(5);
							  var el5 = document.createTextNode(' ');
							  cell5.appendChild(el5);
							  
							 
							  // create a new cell  --6
							  var cell6 = row.insertCell(6);
							  var el6 = document.createTextNode(' ') ;
							  cell6.appendChild(el6);
							
														   
							  // create a new cell   --7
							  var cell7 = row.insertCell(7);
							  var el7 = document.createTextNode(' ');
							   cell7.appendChild(el7);
							 
							 // create a new cell  --8
							  var cell8 = row.insertCell(8);
							  var el8 = document.createTextNode(' ');
							  cell8.appendChild(el8);
							  
							  document.getElementById('tablelength'+line).value=iteration; 
						}
						
						function displayErrorMessage(val)  
						{ 
							alert(val);
						}
						
							window.onload = function() {
								<%		
									if(request.getAttribute("Message") != null) {
											String status 	=	(String) request.getAttribute("Message");   	%>
											jQuery.blockUI( { 
									            theme:     true, 
									            title:    'Quotation ', 
									            message:  '<%=status%>', 
									            timeout:   2000 
									        });
								<%		}	%>
										loadValues();
									}
									
				function loadValues() {
			<%
					if(request.getAttribute("pbean")!=null){
						qbean = (RequestForQuotationTbl)request.getAttribute("pbean");		
						  if(qbean.getDeadlineDate()!=null) {  %>
							$("#deadDate").val('<%=qbean.getDeadlineDate()%>') ;	
			<%		  }
					}		%> 
				} 		
						
						function mandatory()
						{
							var rfqId= document.getElementById("rfqId").value;
							if(rfqId==""){
								alert(" Enter RFQ No");
								document.getElementById("rfqId").focus();
								return false;
								}
						}

						var ControlToSet;
						var theForm = document.frm;
						var CalWidth=180;
						var StartYear = "";
						var EndYear = "";
						var FormatAs;
						var NN4 = (navigator.appName.indexOf("Netscape")>=0&& !document.getElementById)? true : false;
						var NN6 = (document.getElementById && navigator.appName.indexOf("Netscape")>=0 )? true: false;
						var TOP;
						var LEFT;
						
						if(NN4)document.captureEvents(Event.MOUSEMOVE);
						
						document.onmousemove = LogPosition;
	
						function LogPosition(evt)
						{
							if (NN4||NN6){
								LEFT=evt.screenX;
								TOP=evt.screenY-10;
							}
							else{
								LEFT=event.screenX;
								TOP=event.screenY-10;
							}
						}
	
						function ShowCalendar(CONTROL,START_YEAR,END_YEAR,FORMAT)
						{
							ControlToSet = eval(CONTROL);
							StartYear = START_YEAR;
							EndYear = END_YEAR;
							FormatAs = FORMAT;
							
							var strFeatures = "width=" + CalWidth + ",height=140" + ",left=" + LEFT + ",top=" + TOP;
							var CalWindow = window.open("img/HTMLCalendar.htm","Calendar", strFeatures)
							CalWindow.focus();
						} //End Function
	
						function SetDate(DATE)
						{
							if(ControlToSet)
							{
								ControlToSet.value = DATE; 
							}
							ControlToSet = null;
							StartYear = null;
							EndYear = null;
							FormatAs = null;
						}

						function datecheck()
						{ 
						   var len=document.getElementById('listSize').value;
						   
							for(var a=1;a<=len;a++)
							{
								 if(document.getElementById('line'+a)!=null)
								 {
									 if(document.getElementById('line'+a).checked)
									 {
										var date1=document.quotationForm.deadDate.value;
										var date2=document.getElementById('delDate'+a).value;
										if(date1!="" && date2=="")
										{
											alert("Deleivery Date");
											document.quotationForm.delDate+a.focus();
											return false;
										}
										if(date2!="" && date1=="")
										{
											alert("Enter DeadLine Date");
											document.quotationForm.deadDate.focus();
											return false;
										}
										var day1;
										var day2;
										var month1;
										var month2;
										var year1;
										var year2;
										var date1array=new Array();
										date1array=date1.split('/');
										day1=date1array[0];
										month1=date1array[1];
										year1=date1array[2];
										var date2array=new Array();
										date2array=date2.split('/');
										day2=date2array[0];
										month2=date2array[1];
										year2=date2array[2];
										var date11=new Date(year1,month1-1,day1);
										var date22=new Date(year2,month2-1,day2);
									 
										var today=new Date();
										if (date11.getTime()>date22.getTime())
										{
											alert("Deleivery Date should be greater than Deleivery Date");
											return false;
										}
										else
											return true;
									}
								}
							}
						}	

						function RemoveLastRow()
						{
						  	var tbl=document.getElementById('pr');
							var mlastRow=document.getElementById('pr').rows.length-1;
							if(rowValue!=0)
							{
								if(mlastRow >=2)
								{
									var r=confirm("Are you sure!To delete the row");
									if(r==true )
									{
										tbl.deleteRow(rowValue);
										rowValue =0;
										var count = parseInt(document.getElementById("tablelength").value);
										count =parseInt(count) - 1;
										//	alert("Count : "+count);
										document.getElementById("tablelength").value = count;
									 
								   }
								}
							}
							else 
								 alert("please select a row");
						}

						function conditionCheck(line)
						{
							document.getElementById("conditionTab"+line).style.display="inline";	
						<%
							ArrayList itemList=new ArrayList();
							if(request.getAttribute("itemList")!=null){
								itemList =(ArrayList)request.getAttribute("itemList");
								userses1.setAttribute("itemList",itemList);
							}
							int totalLines=itemList.size();
							for(int k=1;k<=totalLines;k++)
							{  										
								System.out.println("-------conditionCheck in JSP-----");								 %>
										
								if('conditionTab'+line != 'conditionTab<%=k%>')
								{
									document.getElementById('conditionTab<%=k%>').style.display="none";
								}
								
					<%		}		%>
							document.getElementById('conditionTab'+line).style.display="inline";
							
						}
	
						function set1(target)
						{
							document.quotationForm.dispatch.value=target;
						}

						function set(target)
						{
							
							var flag=false;
							var a=document.getElementById('listSize').value;
							for(var i=1;i<=a;i++)
							{
								if(document.getElementById('line'+i)!=null)
								{
									if(document.getElementById('line'+i).checked)
									{
										flag=true;
										if(document.getElementById('quantity'+i).value=="" || document.getElementById('quantity'+i).value=="0")
										{
											alert('Enter Quantity for Line Item '+i);
											document.getElementById('quantity'+i).focus();
											return false;
										}
										if(document.getElementById('price'+i).value=="" || document.getElementById('price'+i).value=="0")
										{
											alert('Enter Price for Line Item '+i);
											document.getElementById('price'+i).focus();
											return false;
										}
										if(document.getElementById('delDate'+i).value=="")
										{
											alert('Enter Delivery Date for Line Item '+i);
											document.getElementById('delDate'+i).focus();
											return false;
										}
									}		
								}
							}
							if(!datecheck())
								return false;
							if(!flag)
								return false;

							for(var i=1;i<=a;i++)
							{
								var b=document.getElementById('tablelength'+i).value;
								for(var j=1;j<=b;j++)
								{
									if(document.getElementById('txtRow1'+i+j)!=null)
									{
										 if(document.getElementById('txtRow1'+i+j).checked)
										 {
											if(document.getElementById('condQuantity'+i+j).value=="" && document.getElementById('amount'+i+j).value!="")
											{
												alert('Enter Quantity for Condition Line Item '+i);
												document.getElementById('condQuantity'+i+j).focus();
												return false;
											}

											if(document.getElementById('condQuantity'+i+j).value!="" && document.getElementById('amount'+i+j).value=="")
											{
												alert('Enter Amount for Condition Line Item '+i);
												document.getElementById('amount'+i+j).focus();
												return false;
											}
										
											if((document.getElementById('condQuantity'+i+j).value!="" || document.getElementById('condQuantity'+i+j).value!="0")
													&& (document.getElementById('amount'+i+j).value!="" || document.getElementById('amount'+i+j).value!="0"))
											{	
												if(document.getElementById('valFromDate'+i+'1').value=="")
												{
													alert('Enter Validity From Date for Condition Line Item '+i);
													document.getElementById('valFromDate'+i+'1').focus();
													return false;
												}
												if(document.getElementById('valToDate'+i+'1').value=="")
												{
													alert('Enter Validity To Date for Condition Line Item '+i);
													document.getElementById('valToDate'+i+'1').focus();
													return false;
												}
											}
										}
									}
								}
							}

								document.quotationForm.dispatch.value=target;
						}
  
						function MM_openBrWindow2(theURL,winName,features) 
						{ //v2.0
							targetWin = window.open(theURL,winName,features);
							targetWin.focus();
						}
						function GetValueFromChild2(myValue)
						{
							document.getElementById('rfqId').value = myValue;
							document.getElementById('rfqId').focus();
						}

						$(document).ready(function(){
							$("#quotationForm").validationEngine();
						});
 	 
			</script>
	</head>
		
			<%
				String msg="";
				if(request.getAttribute("Message")!=null){
					msg=request.getAttribute("Message").toString();
				}
				if(!msg.equals("")){
			%>
		<body>
			<%
				}
				else{
							%>
		</body>
	<body>
<%					}				%>
		 <div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Create Quotation </h3>    
				</div>	
			<FORM name="quotationForm" id="quotationForm" method="post" action="fetchQuotation.do">
				<table width="100%" border="0">
					<tbody>
			<%
							String rfqId="";
							if(qbean!=null){
								 if(qbean.getRfqId()!=null){ 
								if(!qbean.getRfqId().equals("0")){
									rfqId =qbean.getRfqId(); 
									 System.out.println("-------rfqId in JSP ----");
								 }
							  }
							}   
										%>
							<tr>   
								<td width=50%  colspan="2" align=center >RFQ No.<span class="mandatory">*</span>
									<input type="text" id="rfqId" name="rfqId" value="<%=rfqId%>" maxLength="14" /><input type="button" name="rfqsearch" value="...." onclick="MM_openBrWindow2('rfqSearch.jsp?lno=0','123','width=850,height=650')"/> &nbsp;
									<input type="submit" id="search" name="search"  value="Display Details" onclick=" set1('fetchQuotation');"/>
								</td>
							</tr>
	
					</tbody>	
				</table>
			<%
				if(request.getAttribute("abc")!=null)
				{
				  System.out.println("-------ABC  in JSP :::: ----");
				  System.out.println("-------ABC  in JSP itemList length:::: ----"+itemList.size());
					if(itemList.size()>0 )
					{           
					   System.out.println("------ITEMLIST In LOOP:-");                                           			%>
						<table width="100%" border="0" >
							<tbody>	
								<tr height="20">
										<td width="25%" align=right ><strong>Service Entity</strong></td>
					<%       if(qbean.getMasterServiceEntityTbl()!=null)	{     	 %>					
										<td width="25%"><%=qbean.getMasterServiceEntityTbl().getServiceEntityDesc()%></td>
					<%        }             System.out.println("-------getMasterServiceEntityTbl JSP ");      %>					
										<td align=left width="25%" ><strong>Purchasing Unit</strong> </td>
				   <%        if(qbean.getMasterPurchaseUnitTbl()!=null){								
				   			 System.out.println("-------getMasterPurchaseUnitTbl JSP "); 									  %>						
										<td width="25%"><%=qbean.getMasterPurchaseUnitTbl().getPurchaseUnitDesc()%></td>
				   <%		}		 %>					
								</tr>
										
								<tr  height="20">
										<td align=right ><strong>Buying Group</strong></td>
					<% 		if( qbean.getMasterBuyingGroupTbl()!=null){                                                  %>
										<td> <%=qbean.getMasterBuyingGroupTbl().getBuyingGroupDesc() %></td>
					<%        }																							 %>			     		
										<td align=left ><strong>Collective No</strong></td>
					<%      if(qbean.getCollectiveNo()!=null){															 %>					
										<td><%=qbean.getCollectiveNo()%></td>	
					<%       } 																							 %>					
								</tr>		
										
								<tr  height="20">
										<td align=right ><strong>Vendor</strong></td>
					<%        if(qbean.getMasterVendorTbl()!=null){   													  %>					
										<td><%=qbean.getMasterVendorTbl().getVendorDesc()%></td>
					<%        } 																						   %>					
										<td align=left><strong>Deadline Date</strong></td>
									   <td> <%=util.convertDateFormat( qbean.getDeadlineDate())%></td>
								</tr>	
										
								<tr  height="20">
											<td align=right ><strong>RFQ Date</strong></td>
										   <td> <%=util.convertDateFormat( qbean.getGeneratedDate())%></td>	
											<td>&nbsp;</td>
											<td>&nbsp;</td>
								</tr> 
									<input type="hidden" name="deadDate" id="deadDate" />
							</tbody>
						</table>

						<div style="width:100%; height:200px; overflow:scroll; border:1px solid"> 		
							<table width=100% border="0">
								<tbody>
									<TR class="hder">
										<th colspan=2>S.No</th>
										<th>Condition</th>
										<th>Acct Assign</th>
										<th>Item Category</th>
										<th>Material Id</th>
										<th>Material Description</th>
										<th>Quantity</th>
										<th>Price</th>
										<th>Order Unit</th>
										<th>Delivery Date</th>
										<th>Material Group </th>
										<th>Location</th>
										<th>Store</th>
									</TR>
										 <input type="hidden" name="listSize" id="listSize" value="<%=itemList.size()%>"/>
					<%
								String disabled="";
								int i=0;
								Iterator it = itemList.iterator();
								 while(it.hasNext())
								{
								     System.out.println("-------while JSP :"); 	
									disabled="";
									RequestForQuotationItemTbl bean= (RequestForQuotationItemTbl)it.next();
									if(bean.isIsUpdate())	//	"bean.getIsUpdate()") ramesh
									{
										disabled="disabled";
									}
									i++;						%>
																	
										<TR>
												<input type="hidden" name="rfq" value="<%=bean.getRequestForQuotationTbl().getRfqId() %>"/><input type="hidden" name="lineNo<%=i%>" value="<%=bean.getLineItemNo()%>"/>
											<td><%=i%></td>
											<td>
							<%					if(disabled.equals("disabled"))  {   %>
													<input type="checkbox" checked <%=disabled%> name="line" id="line" />
							<%					}		else {        					%>	
															<input type="checkbox" checked <%=disabled%> name="line<%=i%>" id="line<%=i%>" />
							<%					}										%>
											</td>
											<td>
												<input type="button" name="Condition<%=i%>" <%=disabled%> id="Condition<%=i%>" value=".."  onclick="conditionCheck(<%=i%>)" />
											</td>
							<%       if(bean.getMasterAccountAssignmentTbl()!=null){       %>				
											<td>
												<%= bean.getMasterAccountAssignmentTbl().getAccountAssignmentDesc()%>
											</td>
							<%        } else { %>
											<td>
												&nbsp;
											</td>
							<%			}	if(bean.getMasterItemCategoryTbl()!=null){			%>				
											<td>
												<%= bean.getMasterItemCategoryTbl().getItemCategoryDesc()%>
											</td>
							<%        } else { %>
											<td>
												&nbsp;
											</td>
							<%			} if(bean.getMsMatServiceHeaderSpTbl() != null) {   
											if(bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId() != null) { %>				
											<td>
												<%=bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId() %>
											</td>
							<%        } } else { %>
											<td>
												&nbsp;
											</td>
							<%			} %>				
											<td>
												<%=bean.getMaterialServiceDesc() %>
											</td>
											<td>
												<input type="text" <%=disabled%> id="quantity<%=i%>" name="quantity<%=i%>" class="validate[custom[onlyNumbers],maxSize[4]]" size="6" value="<%=bean.getQuantity() %>"  />
											</td>
										<%	if(bean.getPrice()!=null){%>
											<td>
												<input type="text" <%=disabled%> id="price<%=i%>" name="price<%=i%>" class="validate[custom[amount],maxSize[10]]" size="6" value="<%=bean.getPrice() %>"/>
											</td><%}else{%>
											<td>
												<input type="text" <%=disabled%> id="price<%=i%>" name="price<%=i%>" class="validate[custom[amount],maxSize[10]]" size="6"/>
											</td>
											<%}%>
						<%       	 if(bean.getMasterUomTbl()!=null){				  %>			
											<td>
												<%=  bean.getMasterUomTbl().getUomDesc()%>
											</td>
							<%   	} else { %>
											<td>
												&nbsp;
											</td>
							<%			} %>	
											<script>$(function(){
													$(function() {
													   $('#delDate<%=i%>').datepicker({ 
														  minDate: 0,
															dateFormat: 'dd/mm/yy',
															
													   });
													});
												});//]]></script>
											<td>
												<input type="text" <%=disabled%> name="delDate<%=i%>" id="delDate<%=i%>" size="10" value="<%= util.convertDateFormat(bean.getDeliveryDate()) %>">
											</td>
									<%   if(bean.getMasterMaterialGroupSpTbl() != null) { %>		
											<td>
												<%=bean.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc()%>
											</td>
									<%        } else { %>
											<td>
												&nbsp;
											</td>
									<%		} if(bean.getMasterLocationTbl()!=null){    %>		
											<td>
												<%=bean.getMasterLocationTbl().getLocationDesc()    %>
											</td>
									<%        } else { %>
											<td>
												&nbsp;
											</td>
							<%			}   %>		
											<td>
												<select id="store<%=i%>" name="store<%=i%>" onchange="checkMaterialRecord(this.value,'<%=bean.getMasterLocationTbl().getLocationId() %>','<%=bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()%>','store<%=i%>')">
												<option  value="">Select...</option>		
													<% 			try{
																			Hashtable ht		= 	util.getStoreListFromLocationId(bean.getMasterLocationTbl().getLocationId());
																			ArrayList listOfIds =	(ArrayList) ht.get("Ids");
																			Integer id			=	0;
																			String desc			=	"";
																			int	 storeId 		= 	0;
																			if(bean.getMasterStoreTbl() != null) {
																				storeId			=   bean.getMasterStoreTbl().getStoreId();  
																			}
																			if(listOfIds != null) {
																			 System.out.println("-------StoreID JSP :"+storeId); 
																				for(int j=0;j<listOfIds.size();j++) {
																					id 			= 	Integer.parseInt(listOfIds.get(j).toString());
																					desc 		= 	ht.get(id).toString();
																					 System.out.println("-------ID JSP :"+id); 
																					if(storeId == id) {  %>
																						<option value="<%=id%>" selected="selected"> <%=desc%></option>
															<%						} else {  %>
																						<option value="<%=id%>" > <%=desc%></option>
															<%						}
																				} 
																			}
																		} catch (Exception e) {
																					e.printStackTrace();
																				}	%>
													 </select>
											</td>
												 <select id="matGrp<%=i%>" name="matGrp<%=i%>" style="display:none">
												 </select>
										</TR>
					  <%		System.out.println("-------While LOOP ENding  JSP:"); 		}  												%>
									   &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
								</tbody>
							</table>
						</div>
						
		<%		System.out.println("-------END of the ITERator JSP :"); 	}	
				}			%>
			<%
				int i=0;
				if(itemList.size()>0 )
				 {
				 	System.out.println("---II itemLIST  JSP :"); 
				 	System.out.println("---II itemLIST size JSP :"+itemList.size());
				   Iterator it = itemList.iterator();
				    while(it.hasNext())
					{
							System.out.println("---II WHILE LOOP size JSP :");
					RequestForQuotationItemTbl bean= (RequestForQuotationItemTbl)it.next();
					i++;
												%>
						<span id="conditionTab<%=i%>" style="display:none">
							 <table id="pr<%=i%>"  width=100% >
								<tbody  >
										<tr align="center">
											<td colspan="9" align="left"><fieldset class="step"><legend>Conditions for Line Item&nbsp;<%=i%></legend></fieldset></td>
										</tr>
										<TR class="hder" >
											<th>&nbsp;</th>
											<th>Quantity</th>
											<th>UOM </th>
											<th>Amount</th>
											<th>Unit</th>
											<th>Per</th>
											<th>UOM</th>
											<th>Validity From</th>
											<th>Validity To</th>
										</TR>
										
										<TR>
											<td>
												<input type="checkbox" checked="checked"  name="txtRow1<%=i%>1" id="txtRow1<%=i%>1">
											</td>
											<td>
												<input type="text" name="condQuantity<%=i%>1" id="condQuantity<%=i%>1" size="8" maxlength="4" class="validate[custom[onlyNumbers],maxSize[4]]" />
											</td>
											<td>
												<input type="text" name="hcondUnitOfMeas<%=i%>1" id="hcondUnitOfMeas<%=i%>1" size="8" maxlength="8" readonly value="<%= bean.getMasterUomTbl().getUomDesc()%>" />
												<input type="hidden" name="hcondUnitOfMeasID<%=i%>1" id="hcondUnitOfMeasID<%=i%>1" size="8" maxlength="8" readonly value="<%= bean.getMasterUomTbl().getUomId()%>" />
											</td>
											<td>
												<input type="text" name="amount<%=i%>1" id="amount<%=i%>1" size="8" maxlength="8" class="validate[custom[amount],maxSize[10]]"/>
											</td>
											<td>INR</td>
											<td>1</td>
											<td>
												<input type="text" size="8" maxlength="8" readonly value="<%=bean.getMasterUomTbl().getUomDesc()%>" />
											</td>
											<td>
												<input type="text" name="valFromDate<%=i%>1" id="valFromDate<%=i%>1" size="10" maxlength="10" readonly value="<%=util.convertDateFormat(qbean.getGeneratedDate())%>"/>
											</td>
											<script>$(function(){
													$(function() {
													   $('#valToDate<%=i%>1').datepicker({ 
														  minDate: 0,
															dateFormat: 'dd/mm/yy',
															
													   });
													});
												});//]]></script>
											<td>
												<input type="text" name="valToDate<%=i%>1" id="valToDate<%=i%>1" size="10" maxlength="10" />
											</td>
										</TR>
										&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
										 <TR>
											<TH class=tblFooters align=right 
											  colSpan=9>
												<input id="CmdAdd" type="button" value="Add" onClick="addRowToPTable(<%=i%>);"/>
												&nbsp;
											</TH>
												 <input type="hidden" name="tablelength<%=i%>" id="tablelength<%=i%>" value="1"/>
										</TR>
								</tbody>
							</table>
						</span>
						<table width="100%">
							 <TR>
								<TH class=tblFooters align=right>
									 <INPUT type="submit" name="save" value="Save" onclick="return set('saveQuotation')">&nbsp;
								</TH>
							</TR>
						</table>
		<%      System.out.println("---II  END OF WHILE JSP :");	 }
				System.out.println("---II END OF TERator JSP :");		}      %>
				<input type="hidden" name="dispatch" value="error"/>
				<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
		</FORM>
	</div>
	</div>
	</body>
</html>