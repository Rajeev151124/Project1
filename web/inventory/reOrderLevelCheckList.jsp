
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.InventoryBatchTbl" %>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Date"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<%@ page import="javax.servlet.http.HttpSession" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="com.cgsl.neura.bean.EmpDetailsTbl" %>
<%@ page import="java.util.Vector"%>
<%@ page import="java.util.StringTokenizer"%>
<jsp:useBean id="userForm" class="com.cgsl.neura.bean.UserProfilesTbl" scope="page" />
<%	TokenProcessor tp		=	TokenProcessor.getInstance();
    Utility util 			= 	Utility.getInstance();
	HttpSession userSession	=	request.getSession(false);
	SimpleDateFormat sdf	=	new SimpleDateFormat("yyyy-MM-dd");
	SimpleDateFormat sdf1   =   new SimpleDateFormat("dd-MM-yyyy");
	Integer loginUserId	= 0;
	Integer locationValue=0;
	Integer superAdmin=0;
	String multiLocationId="";
	String locationListSize="";
	if(userSession.getAttribute("LoginDetails") != null) {
		userForm = (UserProfilesTbl)userSession.getAttribute("LoginDetails");
		loginUserId = userForm.getUserId();
		EmpDetailsTbl empBean = (EmpDetailsTbl) util.getObject("EmpDetailsTbl", "employeeId",userForm.getEmpDetailsTbl().getEmployeeId().toString(), 0, 0);
		if(empBean!=null && empBean.getIsAdmin()!=null){
			superAdmin = empBean.getIsAdmin();
			locationListSize = util.getLocationListSize();
			
		}
		if(userForm.getMasterLocationTbl()!=null && userForm.getMasterLocationTbl().getLocationId()!=null){
		locationValue = userForm.getMasterLocationTbl().getLocationId();
		}
	}
	tp.saveToken(request);
	HttpSession	session1					=	request.getSession(false);
	String userName		=	session1.getAttribute("LoginUser").toString();
	String locationCode = "";
	String seldate = "";
	if(userForm!=null && userForm.getMasterLocationTbl()!=null){
		locationCode = userForm.getMasterLocationTbl().getLocationCode();
	}
	%>
	<head>
		<script>
			$(function() {
				$('#fromDate').datepicker({ 
					changeMonth: true,
					changeYear: true,
					yearRange: "-100:+100",
					dateFormat: 'dd/mm/yy',
				});
				$('#toDate').datepicker({ 
					changeMonth: true,
					changeYear: true,
					yearRange: "-100:+100",
					dateFormat: 'dd/mm/yy',
				});
			});			
		
			function set(target) {
				document.searchForm.dispatch.value	=	target;	
			}
			function disableMenuItems1(){
				if(document.getElementById("storeId").value!=''){
					$("#storeId option[value='"+document.getElementById("storeId").value+"']").attr("selected","selected");
					$("#storeId option[value!='"+document.getElementById("storeId").value+"']").attr("disabled","disabled");
					
				}
			}
			
			$(document).ready(function () {
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
				//$('#location').val('<%=locationCode%>');
				<%	Integer usernamee			=	0;	
						HttpSession userses		=	request.getSession(false);
						UserProfilesTbl userr	=	(UserProfilesTbl)userses.getAttribute("LoginDetails");
						if(userr != null && userr.getMasterStoreTbl()!=null && userr.getMasterStoreTbl().getStoreId()!=null) {
							usernamee 			=	userr.getMasterStoreTbl().getStoreId();
						   
						}if(usernamee!= null && usernamee>0) { %>	
							$("#storeId").val('<%=usernamee%>');
							disableMenuItems1();
					<%	}%>
				<%	
					ArrayList<Object[]> list	=	new ArrayList<Object[]>();
					if(request.getAttribute("list")!=null){
						list	=	(ArrayList)request.getAttribute("list");%>
						document.getElementById('reOrderCheckListTbl').style.display="table";
						searchStockOverview(); 
				<%	}if(request.getAttribute("selectedDate")!=null){
				 		seldate = sdf.format(request.getAttribute("selectedDate"));%>
						document.getElementById('fromDate').value = '<%=seldate%>';
                   <%}if(request.getAttribute("selectedDate")!=null){
				 		seldate = sdf.format(request.getAttribute("selectedDate"));%>
						document.getElementById('toDate').value = '<%=seldate%>';							
				<%	}if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status");   	%>
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Stock Overview Report', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
				<%	}%>
				<%Vector listOfParamVec = new Vector();
		                   String[] multiLocations=multiLocationId.split("@");
						   Integer multiLocationsSize = multiLocations.length;
						   String locId = locationValue.toString();
						  if(superAdmin!=0){//super admin
							 if(multiLocationsSize!=Integer.parseInt(locationListSize)){//locations not equal
								 StringTokenizer str = new StringTokenizer(locId,",");
							        while(str.hasMoreTokens()){
								    listOfParamVec.add(str.nextToken());
							     }
							 }else {//locations equal
						    }
						  } else{ 
							   StringTokenizer str = new StringTokenizer(locId,",");
							    while(str.hasMoreTokens()){
								listOfParamVec.add(str.nextToken());
						  }
						  }
		                %>
			});	
			
			function searchStockOverview(){
				$("#reOrderCheckListTbl").dataTable( {
								"oTableTools": {
									"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
									"aButtons": [
										"copy",
										"csv",
										{
											"sExtends": "pdf",
											"sTitle": "Reorder Level CheckList",
											"sPdfOrientation": "landscape",
											"sPdfMessage": "Reorder Level CheckList."
										},
										{
											"sExtends": "xls",
											"sTitle": "Reorder Level CheckList",											
										},
										
										"print"
									]
								},
								"sDom": 'W <"clear">lfrtip',
								"bJQueryUI": true,
								"sPaginationType": "full_numbers",
								"aoColumns": [	{ "sName": "SNo" },
								              	{ "sName": "storeId" },
								              	{ "sName": "material_id" },
												{ "sName": "material_name" },
												{ "sName": "min_qty" },
												{ "sName": "max_qty" },
												{ "sName": "current_qty" },
												{ "sName": "req_qty" },
												{ "sName": "gen_by" },
												{ "sName": "gen_dateTime" }
												
											 ],
												"fnFooterCallback" : function(nRow, aaData, iStart,iEnd, aiDisplay) {
													var row = aiDisplay.toString().split(",");
													var qtyAmt = 0;
													var mrp	   = 0;
													if (row.length >= 1 && aiDisplay.toString() != "") {
														for ( var i = 0; i < row.length; i++) {
															qtyAmt += aaData[row[i]][4] * 1;
															mrp += aaData[row[i]][5] * 1;
														}
														//document.getElementById("qtyAmt").innerHTML = qtyAmt;
														//document.getElementById("mrpTot").innerHTML = mrp.toFixed(2);
													}
												}
																	
											});
							}
			
			$(function() {
				$( "#materialName" ).autocomplete({
					minLength: 2,
					source: "ajaxAction.do?dispatch=getMaterialsByGeneric&isStockable=yes",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 600
						});					
					},
					select: function( event, ui ) {
						if(document.getElementById('materialName').value!=""){
							$( "#materialName" ).val( ui.item.name);
							$( "#materialServiceSpId" ).val( ui.item.code);
						}else{
							document.getElementById("materialName").value='';
							document.getElementById("materialServiceSpId").value='';
							jQuery.blockUI( { 
								theme:     true, 
								title:    'Stock Overview Report', 
								message:  'Please Select Location', 
								timeout:   2000 
							});
						}
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("materialName").value='';
							document.getElementById("materialServiceSpId").value='';
							return false;
						}else{
							document.getElementById("materialName").readOnly=true;
						}
					}
				}).data( "uiAutocomplete" )._renderItem = function( ul, item ) {
					return $( "<li>" )
					.append( "<a>" + item.name +"</a>" )
					.appendTo( ul );
					
				};	
			});
			
			function resetFields(){
				document.getElementById('storeId').value="";
				document.getElementById('materialName').value="";
				document.getElementById('materialServiceSpId').value="";
				document.getElementById("minQty").value=='';
				document.getElementById("maxQty").value=='';
				document.getElementById("fromMrp").value=='';
				document.getElementById("frDate").value=='';
				document.getElementById("toDate").value=='';
				document.getElementById('materialName').readOnly=false;
			}
			function checkMandatory(){
				//alert("checkMandatory");
				
				if(document.getElementById("materialName").value==''&& document.getElementById("storeId").value==''
					&& document.getElementById("minQty").value=='' && document.getElementById("maxQty").value==''
					&& document.getElementById("frDate").value=='' && document.getElementById("toDate").value==''){
				   
					jQuery.blockUI( { 
						theme:     true, 
						title:    'ReOrder Check List', 
						message:  'Please select atleast one selection criteria', 
						timeout:   3000 
					}); 
					return false;
				}else{
					return true;
				}
			}
	</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper_report">
				<div style="" id="titletxt">
					<h3>Reorder Level CheckList</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="reOrderLevelCheckListAction.do" method="post">		
					<table>
					<tr>	
                            <td align="right">Location<span class="mandatory">*</span></td>
	<% 							Hashtable ht9			= util.getLocationList();
								ArrayList listOfIds9	=	(ArrayList) ht9.get("Ids");
								int listSize9			=	0;
									listSize9			=	listOfIds9.size();
								if(listOfIds9 != null ){
								}		%>
							<td>
								<select id="locationIdForResDrugs" name="locationIdForResDrugs" style="background-color: #ECF6C3;width:160px;" class="input_field_mdropdown validate[required]">
	<%								 try{
										String id=""; String desc="";
										if(listOfIds9!=null){
											for(int i=0;i<listOfIds9.size();i++){
												id =listOfIds9.get(i).toString();
												desc = ht9.get(Integer.parseInt(id)).toString();
											 if(superAdmin!=0 && multiLocationsSize==Integer.parseInt(locationListSize)){ %>
													<option value="<%=id%>" > <%=desc%></option>
	<% 											}else if(listOfParamVec.contains(id)){%>
													<option  selected="true" value="<%=id%>" > <%=desc%></option>
	<% 											}else if(!listOfParamVec.contains(id)){%>
													<option  disabled="true" value="<%=id%>" > <%=desc%></option>
	<% 											}else {%>
													<option value="<%=id%>" > <%=desc%></option>
	<%											}
											} 
										}
									} catch(Exception e){ e.printStackTrace();}  %>  
								</select> 
							</td>					
							<td align="right" style="width:130px;"> Storage Location</td>							
							<td>
								<select name="storeId" id="storeId" style="background-color: #ECF6C3;width:160px;" class=" input_field_ldropdown validate[optional]" >
									<option value="">Select</option>
							<%		try {

										Hashtable ht		= 	util.getStoreList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										Integer id			=	0;
	                                    int locId1 = 	0;
                                         int storeId			=	0;
										String desc			=	"";
                                      if(superAdmin!=0 && multiLocationsSize==Integer.parseInt(locationListSize)){
											locId1			=	userForm.getMasterLocationTbl().getLocationId();
											listOfIds 		=	(ArrayList)ht.get("Ids");
										} else {
											locId1			=	userForm.getMasterLocationTbl().getLocationId();
											ht				=	util.getStroesByLocation(locId1);
											listOfIds 		=	(ArrayList)ht.get("Ids");
										}             
                               
										if(listOfIds != null){for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();
												if(id == storeId) {   %>
													<option value="<%=id%>" selected><%=desc%></option>
					<%							} else {   			%>
													<option value="<%=id%>"><%=desc%></option>
					<%					  		}
									  		}
										}
                                         ht.clear();
									}catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
								</select>
							</td>
							<td align="right">Material Name</td>
							<td><input type="text" id="materialName" name="materialName"  style="background-color: #ECF6C3;width:160px;" class="input_field_large validate[optional]"/>								
							</td>
							<td align="right">Material Id</td>
							<td><input type="text" id="materialServiceSpId" name="materialServiceSpId"  style="background-color: #ECF6C3;width:160px;" class="input_field_large validate[optional]"/>								
							</td>
					        
						</tr>
						<tr>
							<td id="fromDateLbl" align="right" colspan="1">From Date</td>
							<td id="fromDateTxt"><input type="text" id="fromDate" name="fromDate" style="background-color: #ECF6C3;;width:160px;" class="input_field_medium validate[custom[custdate],maxSize[10]] input-text datepicker]" /></td>
							<input type="hidden" name="frDate" id="frDate"/></td>
							<td id="toDateLbl" align="right" colspan="1">To Date</td>
							<td id="fromDateTxt"><input type="text" id="toDate" name="toDate" style="background-color: #ECF6C3;;width:160px;" class="input_field_medium validate[custom[custdate],future[#fromDate],maxSize[10]] input-text datepicker]" /></td>
							<input type="hidden" name="tDate" id="tDate"/></td>					
							<td align="right" style="width:150px;">Min Qty-Max QtyRange</td>
							<td>
								<input type="text" name="minQty" id="minQty" style="background-color: #ECF6C3;width:72px;"  maxlength="10" class="input_field_medium validate[optional,custom[integer]]" />&nbsp;-&nbsp;
								<input type="text" name="maxQty" id="maxQty"  style="background-color: #ECF6C3;width:73px;" maxlength="10" class="input_field_medium validate[optional,custom[integer]]"/>
							</td>
                            								  
							<th class="tblFooters" style="padding-left:15px;">
								<input type="submit" id="search" name="search" value="Search" onclick="set('SearchReOrderLevelCheckList');return checkMandatory();" />
									<input type="reset" id="reset" name="reset" value="Reset" onClick="resetFields()"/>
									<input type="hidden" id="location" name="location"/>
									<input type="hidden" id="dispatch" name="dispatch" />
							</th>
						</tr>
					</table>			
					<div id="demo_jui">
						<table id="reOrderCheckListTbl" style="display:none" class="display">
							<thead>
								<tr>
									<th>S.No</th>
									<th>Store</th>
									<th>Material ID</th>
									<th>Material Name</th>
									<th>Min Qty</th>
									<th>Max Qty</th>								
									<th>Current Qty</th>
									<th>Required Qty</th>
								    <th>Generated By</th>									
									<th>Generated DateTime</th>
									
								</tr>
							</thead>
							<tbody>
		          		<% if(list!=null && list.size()>0){
								int size	=	list.size();
								for(int i = 0; i < size; i++){ 					    	  
									Object[] ed	=	(Object[])list.get(i);		%>
									<tr>
									<%	if(ed!=null){%>
											<td><%=i+1%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(ed[0]!=null && !ed[0].equals("")){%>
											<td><%=ed[0]%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(ed[1]!=null && !ed[1].equals("")){%>
											<td><%=ed[1]%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(ed[2]!=null && !ed[2].equals("") && !ed[2].equals("a")){%>
											<td><%=ed[2]%></td>
									<%	}else{%>
											<td></td>
									<%	}if(ed[3]!=null && !ed[3].equals("") && !ed[3].equals("a")){%>
											<td><%=ed[3]%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(ed[4]!=null && !ed[4].equals("") && !ed[4].equals("a")){%>
											<td><%=ed[4]%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(ed[5]!=null && !ed[5].equals("")){%>
										<td><%=ed[5]%></td>
									 <%	}else{%>
										<td></td>
									<%	}
										if(ed[3]!=null && ed[5]!=null){
										int reqQty = Integer.parseInt(ed[3].toString())-Integer.parseInt(ed[5].toString());%>										
										<td><%=reqQty%></td>
									 <%	}else{%>
										<td></td>
									<%	}
										if(ed[6]!=null && !ed[6].equals("")){%>
										<td><%=ed[6]%></td>
									 <%	}else{%>
										<td></td>
									<%	}
										if(ed[7]!=null && !ed[7].equals("")){%>
										<td><%=sdf1.format(ed[7])%></td>
									 <%	}else{%>
										<td></td>
									<%	}%>									
									</tr>
							<% 	 }list.clear();
							}  %>
						</tbody>
						<!-- <tfoot><tr><td></td><td></td>
								  <td></td>
								  <td align="right"><b>Total</b></td><td id="qtyAmt" align="left" style="font-weight:bold;"></td>
								  <td align="left"><b>Total</b></td>
								  <td id="mrpTot" align="left" style="font-weight:bold;"></td>							  
								</tr>
							</tfoot> -->
					</table>
				</div>
				<style type="text/css">
					#reOrderCheckListTbl td, th {
						font-size: 10px;
					}
				</style>
			</form>
		</div>
	</div>
</body>