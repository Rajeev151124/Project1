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
<%@ page import="com.cgsl.neura.bean.RfqQuotationConditionTbl" %> 
<jsp:useBean id="qbean" class="com.cgsl.neura.bean.RequestForQuotationTbl" scope="page" />
<%  Utility util = Utility.getInstance(); %>	
<%HttpSession userses1=request.getSession(false);%>
<% 	TokenProcessor tp		=	TokenProcessor.getInstance();
	tp.saveToken(request); %>
	 <html>
		 <head>
			<title>..::Quotation ::..</title>
			<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>						
				<script language="javascript" type="text/javascript">
				
					function removeValidations(val,l,i) {
						var condQuantity = 'condQuantity'+l+i;
						var amt		='amount'+l+i;
						if(val == false) {
							$('#'+condQuantity).removeClass('validate[required,custom[onlyNumbers],maxSize[4]]');
							$('#'+amt).removeClass('validate[required,custom[amount],maxSize[10]]');
						} else {
							$('#'+condQuantity).addClass('validate[required,custom[onlyNumbers],maxSize[4]]');
							$('#'+amt).addClass('validate[required,custom[amount],maxSize[10]]');
						}
					}
					 var rowValue=0;
					function addRowToPTable(line) {
						 var mlastRow=document.getElementById('pr'+line).rows.length;
						var tbl = document.getElementById('pr'+line);
						var lastRow = tbl.rows.length-1;
						// if there's no header row in the table, then iteration = lastRow + 1
						var iteration = lastRow-1;
						var row = tbl.insertRow(lastRow);

						// create a new cell  --0 or Index
						//var cell0 = row.insertCell(0);
						// var textNode = document.createTextNode(iteration);
						// cell0.appendChild(textNode);
					 
						// create a new cell  --0
						var cell0 = row.insertCell(0);
						var textNode = document.createTextNode(iteration);
						var el0 = document.createElement('input');
						el0.type = 'Checkbox';
						el0.name = 'condline' + line+iteration;
						el0.id = 'condline' + line+iteration;
						el0.value=iteration;
						el0.size = 11;
						el0.checked='checked';
						el0.onclick= function() { removeValidations(this.checked,line,iteration)};
						cell0.appendChild(textNode);
						cell0.appendChild(el0);

						// create a new cell  --1
						var cell1 = row.insertCell(1);
						var el1 = document.createElement('input');
						el1.type = 'text';
						el1.name = 'condQuantity' + line+iteration;
						el1.id = 'condQuantity' + line+iteration;
						el1.size = 8;
						el1.maxLength=8;
						el1.className	=	"input_field_medium validate[required,custom[onlyNumbers],maxSize[4]]";
						cell1.appendChild(el1);
				  
						// create a new cell  --2
						var cell2 = row.insertCell(2);
						var el2 = document.createTextNode(' ') ;
						var e22 = document.createElement('input');
						e22.type = 'hidden';
						e22.name = 'rfqConditionId' + line+iteration;
						e22.id = 'rfqConditionId' + line+iteration;
						e22.value='';
						cell2.appendChild(el2);
						cell2.appendChild(e22);
					   // create a new cell   --3
						var cell3 = row.insertCell(3);
						var el3 = document.createElement('input') ;
						el3.type = 'text';
						el3.name = 'amount' + line+iteration;
						el3.id = 'amount' + line+iteration;
						el3.size = 8;   
						el3.maxLength=8;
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

					function mandatory()
					{
						var rfqId= document.getElementById("rfqId").value;
						if(rfqId=="")
						{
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
						if (NN4||NN6)
						{
							LEFT=evt.screenX;
							TOP=evt.screenY-10;
						}
						else
						{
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
									var date1=document.quotationDisplayForm.deadDate.value;
									var date2=document.getElementById('delDate'+a).value;
									if(date1!="" && date2=="")
									{
										alert("Deleivery Date");
										document.quotationDisplayForm.delDate+a.focus();
										return false;
									}
									if(date2!="" && date1=="")
									{
										alert("Enter DeadLine Date");
										document.quotationDisplayForm.deadDate.focus();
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
										alert("Deleivery Date should be greater than DeadLine Date");
										return false;
									}
									else
									return true;
								}
							}
						}
					}	

					function viewHistory()	{
						var value=document.getElementById('rfqId').value;
						targetWin = window.open('changeHistory.jsp?name=RFQ ID&id='+value,'127','width=500,height=300')
						targetWin.focus();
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
										}
									int totalLines=itemList.size();
								for(int k=1;k<=totalLines;k++)
								{
						%>
									if('conditionTab'+line != 'conditionTab<%=k%>')
									{
										document.getElementById('conditionTab<%=k%>').style.display="none";
									}
							
						<%		}					%>
						document.getElementById('conditionTab'+line).style.display="inline";
						
					}

					function set1(target)
					{
						document.quotationDisplayForm.dispatch.value=target;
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
						if(!flag){
							alert('Atleast one item to be selected');
							return false;
							}
						document.quotationDisplayForm.dispatch.value=target;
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
						$("#quotationDisplayForm").validationEngine();
					<%	if(request.getAttribute("Message") != null) {
							String status 	=	(String) request.getAttribute("Message");   	%>
							jQuery.blockUI( { 
								theme:     true, 
								title:    'Quotation ', 
								message:  '<%=status%>', 
								timeout:   2000 
							});
					<%	} if(request.getAttribute("pbean")!=null){
							qbean = (RequestForQuotationTbl)request.getAttribute("pbean");		
						}
						String rfqId="";
						if(qbean!=null){
							if(qbean.getRfqId()!=null){ 
								if(!qbean.getRfqId().equals("0")) {
									rfqId =qbean.getRfqId();  
								}   
							}	
						}	if(request.getAttribute("abc")!=null) {	%>
							document.getElementById("rfqId").readOnly = true;
							document.getElementById("rfqsearch").style.display="none";
					<%	}	%>	
				});				
					
			</script>
		</head>
		<body>
			<div id="content">            
				 <div id="wrapper">
					 <div style="" id="titletxt">
						<h3>Change/Update Quotation</h3>    
					</div>
			<FORM name="quotationDisplayForm" id ="quotationDisplayForm" method="post" action="displayQuotation.do">
						<table width="100%">
							<tbody>
								<tr>   
									<td width=50%  colspan="2" align=center >RFQ No<span class="mandatory">*</span>
										<input type="text" id="rfqId" name="rfqId" value="<%= rfqId%>" maxLength="14" /><input type="button"id="rfqsearch" name="rfqsearch" value="...." onclick="MM_openBrWindow2('rfqSearch.jsp?lno=1','123','width=850,height=650')"/> &nbsp;
										<input type="submit" id="search" name="search"  value="Fetch Details" onclick=" set1('displayQuotation');"/>
									</td>
								</tr>
						</table>
<%
				if(request.getAttribute("abc")!=null)
				{
					int i=0;
					if(itemList.size()>0 )
					{
%>	
						<table width="100%" border="0" >
							<tbody>	 
								<tr  height="20">
									<td width="25%" align=right ><strong>Service Entity</strong>
									</td>
									<td width="25%"><%=qbean.getMasterServiceEntityTbl().getServiceEntityDesc()%>
									</td>
									<td align=left width="25%" ><strong>Purchasing Unit</strong>
									</td>
									<td width="25%"><%=qbean.getMasterPurchaseUnitTbl().getPurchaseUnitDesc()%></td>
								</tr>
	
								<tr  height="20">
									<td align=right ><strong>Buying Group</strong>
									</td>
									<td> <%=qbean.getMasterBuyingGroupTbl().getBuyingGroupDesc()%>
									</td>
									  
									<td align=left ><strong>Collective No</strong>
									</td>
						<%     if(qbean.getCollectiveNo()!=null) { %>			
									<td><%=qbean.getCollectiveNo()  %></td>
						<%     }  %>				
								</tr>		
	
								<tr  height="20">
									<td align=right ><strong>Vendor</strong>
									</td>
									<td><%=qbean.getMasterVendorTbl().getVendorDesc()%>
									</td>
									  
									<td align=left><strong>Deadline Date</strong>
									</td>
									<td> <%=util.convertDateFormat(qbean.getDeadlineDate())%>
									</td>
								</tr>	
	
								<tr  height="20">
									<td align=right ><strong>RFQ Date</strong></td>
									<td> <%=util.convertDateFormat( qbean.getGeneratedDate())%></td>	
									<td>&nbsp;</td>
									<td>&nbsp;</td>
								</tr> 
									<input type="hidden" name="deadDate" id="deadDate" value="<%=qbean.getDeadlineDate()%>"/>
							</tbody>
						</table>
					<div style="width:100%; height:200px; overflow:scroll; border:1px solid"> 	
						<table width=100% border="0">
							<tbody>
									<TR  class="hder">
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
									Iterator it = itemList.iterator();
									 while(it.hasNext())
									 {
										RequestForQuotationItemTbl bean= (RequestForQuotationItemTbl)it.next();
										i++;
%>
											<TR>
												<input type="hidden" name="rfq" value="<%= rfqId%>"/>
												<input type="hidden" name="lineNo<%=i%>" value="<%=bean.getLineItemNo() %>"/>
												<td><%=i%></td>
												<td>
													<input type="checkbox" checked  name="line<%=i%>" id="line<%=i%>" />
												</td>
												<td>
													<input type="button" name="Condition<%=i%>" id="Condition<%=i%>" value=".."  onclick="conditionCheck(<%=i%>)" />
												</td>
											<%       if(bean.getMasterAccountAssignmentTbl()!=null){       %>				
												<td>
													<%= bean.getMasterAccountAssignmentTbl().getAccountAssignmentDesc()%>
												</td>
											<%        } else { %>
													<td>&nbsp;</td>

											<%		}	if(bean.getMasterItemCategoryTbl()!=null){			%>		
												<td>
													<%=bean.getMasterItemCategoryTbl().getItemCategoryDesc()%>
												</td>
										<%        } else { %>
													<td>&nbsp;</td>
											<%		}  if(bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()!=null){              %>					
												<td>
													<%=bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()%>
												</td>
											<%        } else { %>
													<td>&nbsp;</td>
											<%		} %>				
												<td>
													<%=bean.getMaterialServiceDesc() %>
												</td>
												<td>
													<input type="text"  id="quantity<%=i%>" name="quantity<%=i%>" size="6" value="<%=bean.getQuantity() %>"  class="input_field_medium validate[required,custom[onlyNumbers],maxSize[4]]"/>
												</td>
												<td>
													<input type="text" id="price<%=i%>" name="price<%=i%>" size="6" value="<%=bean.getPrice()%>" class="input_field_medium validate[required,custom[amount],maxSize[10]]"/>
												</td>
								<%       	 if(bean.getMasterUomTbl()!=null){				  %>						
												<td>
													<%=  bean.getMasterUomTbl().getUomDesc() %>
												</td>
									<%   	} else { %>
													<td>&nbsp;</td>
									<%		}   %>	
												<script>$(function(){
													$(function() {
													   $('#delDate<%=i%>').datepicker({ 
														  minDate: 0,
															dateFormat: 'dd/mm/yy',
															
													   });
													});
												});//]]></script>
												
												<td>
													<input type="text"  name="delDate<%=i%>" id="delDate<%=i%>" size="10" value="<%=util.convertDateFormat(bean.getDeliveryDate()) %>">
												</td>
										<%   if(bean.getMasterMaterialGroupSpTbl() !=null) {         %>				
												<td>
													<%=bean.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc()%>
												</td>
										<%   	} else { %>
													<td>&nbsp;</td>
									<%		}   if(bean.getMasterLocationTbl()!=null){    %>				
												<td>
													<%= bean.getMasterLocationTbl().getLocationDesc() %>
												</td>
									   <%    } else { %>
													<td>&nbsp;</td>
									<%		}  %> 			
												<td>
													<select id="store<%=i%>" name="store<%=i%>" onchange="checkMaterialRecord(this.value,'<%=bean.getMasterLocationTbl().getLocationId() %>','<%=bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()%>','store<%=i%>')">
														<option  value="">Select...</option>		
<% 											 		 	try{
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
											</TR>
<%						}
					}      					        %>	
							</tbody>
						</table>
					</div>
					

<%				}				%>
<%					int i=0;
					int conditionLine=-1;
					ArrayList condList=new ArrayList();
					if(request.getAttribute("condList")!=null)
					{
						condList=(ArrayList)request.getAttribute("condList");
						System.out.println("***** condList 222: ****"+condList);	
					}
					if(itemList.size()>0 )
					{
						Iterator it = itemList.iterator();
						while(it.hasNext())
						{
							RequestForQuotationItemTbl cbean= (RequestForQuotationItemTbl)it.next();
							if(conditionLine!=cbean.getLineItemNo())
							{
								conditionLine=cbean.getLineItemNo();
								i++;
%>
								<span id="conditionTab<%=i%>" style="display:none">
									<table id="pr<%=i%>" width=100% border="0" >
										<tbody>
											
											<tr align="center">
													<td colspan="9" align="left"><fieldset class="step"><legend>Conditions for Line Item&nbsp;<%=i%></legend></fieldset></td>
											</tr>
											<TR class="hder" >
												<th></th>
												<th>Quantity</th>
												<th>UOM </th>
												<th>Amount</th>
												<th>Unit</th>
												<th>Per</th>
												<th>UOM</th>
												<th>Validity From</th>
												<th>Validity To</th>
											</TR>
<%											int count=0;
											boolean lineFlag=false;
											Iterator it2 = condList.iterator();
											while(it2.hasNext())
											{
												RfqQuotationConditionTbl cbean1= (RfqQuotationConditionTbl)it2.next();
												int main=cbean.getLineItemNo();
												int subItem=cbean1.getLineItemNo();
												if(main==subItem)
												{
													lineFlag=true;
													count++;
%>
														<TR>
															<td>
																<%=count%><input type="checkbox" checked name="condline<%=i%><%=count%>" id="condline<%=i%><%=count%>" onclick="removeValidations(this.checked,<%=i%>,<%=count%>)"/>
															</td>
																<input type="hidden" id="rfqConditionId<%=i%><%=count%>" name="rfqConditionId<%=i%><%=count%>" size="4" value="<%= cbean1.getRfqCondId()%>"/>
															<td>
																<input type="text" id="condQuantity<%=i%><%=count%>" name="condQuantity<%=i%><%=count%>" size="8" maxlength="8"  value="<%= cbean1.getQuantity()%>"  class="input_field_medium validate[required,custom[onlyNumbers],maxSize[4]]"/>
															</td>
															<td>
													<%		if(count==1){   %>
																<%= cbean1.getMasterUomTblByUomId().getUomDesc()%>
													<%		}else{             %>
																&nbsp;
													<%			}				%>
															</td>
																<input type="hidden" id="condUnitOfMeas<%=i%><%=count%>" name="condUnitOfMeas<%=i%><%=count%>" size="12" value="<%= cbean1.getMasterUomTblByUomId().getUomId()%>"/>
															<td>
																<input type="text" id="amount<%=i%><%=count%>" name="amount<%=i%><%=count%>" size="8" maxlength="8"  value="<%=cbean1.getAmount() %>"   class="input_field_medium validate[required,custom[amount],maxSize[10]]"/>
															</td>
															<td>
									<%							if(count==1){%><%= cbean1.getUnit()%>
									<%							}else{								%>
																		&nbsp;
									<%							}									%>
															</td>
															<td>
									<%								if(count==1){%><%= cbean1.getPer()%>
									<%								}else{                            %>
																		&nbsp;
									<%								}				%>
															</td>
															<td>
																<%if(count==1){%><%= cbean1.getMasterUomTblByUomId().getUomDesc()%>
									<%							}else{				%>
																&nbsp;
									<%								}				%>
															</td>
															<td>
																<%if(count==1){%>
																		<input type="text" id="valFromDate<%=i%><%=count%>" name="valFromDate<%=i%><%=count%>" size="10" readonly value="<%=util.convertDateFormat(cbean1.getValidFromDate())%>"/>
																		<%}else{%>
																	&nbsp;
									<%							}		%>
															</td>
															<td>
																<%if(count==1){%>
																	<input type="text" id="valToDate<%=i%><%=count%>" name="valToDate<%=i%><%=count%>" size="10" readonly value="<%=util.convertDateFormat(cbean1.getValidToDate())%>"/>
																	<%}else{%>
																&nbsp;
									<%							}		%>
															</td>
																	<input type="hidden" id="condiLine<%=i%><%=count%>" name="condiLine<%=i%><%=count%>" size="12" value="<%=cbean.getLineItemNo()%>"/>
														</TR>
			<%									}	
											}
											if(!lineFlag)
											{				
			%>
														<TR>
															<td>
																<input type="checkbox" checked="checked"  name="txtRow1<%=i%>1" id="txtRow1<%=i%>1" >
															</td>
															<td>
																<input type="text" name="condQuantity<%=i%>1" id="condQuantity<%=i%>1" size="8" maxlength="8" />
															</td>
															<td>
																<input type="text" name="hcondUnitOfMeas<%=i%>1" id="hcondUnitOfMeas<%=i%>1" size="8" maxlength="8" readonly value="<%=cbean.getMasterUomTbl().getUomDesc()%>" /><input type="hidden" name="hcondUnitOfMeasID<%=i%>1" id="hcondUnitOfMeasID<%=i%>1" size="8" maxlength="8" readonly value="<%=cbean.getMasterUomTbl().getUomDesc()%>" />
															</td>
															<td>
																<input type="text" name="amount<%=i%>1" id="amount<%=i%>1" size="8" maxlength="8" />
															</td>
															<td>INR</td>
															<td>1</td>
															<td>
																<input type="text" size="8" maxlength="8" readonly value="<%= cbean.getMasterUomTbl().getUomDesc()%>" />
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
			<%								}								%>

													   <TR>
														<TH class=tblFooters align=right  colSpan=9>
															<input id="CmdAdd" type="button" value="Add" onClick="addRowToPTable(<%=i%>);" />
														  &nbsp;
														</TH>
															<input type="hidden" name="tablelength<%=i%>" id="tablelength<%=i%>" value="<%=count%>"/>
														</TR>
														<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
										</tbody>
									</table>
								</span>
								<table width="100%">
								   <TR>
										<TH class=tblFooters align=right >
											<INPUT type="submit" name="update" value="Update" onclick="return set('updateQuotation')">&nbsp;
											<input type="button" value="View History" onClick="viewHistory()" >
										</TH>
									</TR>
								</table>
								
<%							}
						}
					}			%>
					
						<input type="hidden" name="dispatch" value="error"/>
			</FORM>
		</div>
	</div>	
	</body>
</html>