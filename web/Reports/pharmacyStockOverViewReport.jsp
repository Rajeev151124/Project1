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
<%@ page import="java.text.DecimalFormat"%>

<jsp:useBean id="userForm" class="com.cgsl.neura.bean.UserProfilesTbl" scope="page" />
<%	Utility util 			= 	Utility.getInstance();
	HttpSession userSession	=	request.getSession(false);
	SimpleDateFormat sdf	=	new SimpleDateFormat("yyyy-MM-dd");
	SimpleDateFormat sdf1   =   new SimpleDateFormat("dd-MM-yyyy");
	if(userSession.getAttribute("LoginDetails") != null) {
		userForm = (UserProfilesTbl)userSession.getAttribute("LoginDetails");
	}
	String locationCode = "";
	if(userForm!=null && userForm.getMasterLocationTbl()!=null){
		locationCode = userForm.getMasterLocationTbl().getLocationCode();
	}
	%>
	<head>
		<script>	
			function set(target) {
				document.searchForm.dispatch.value	=	target;	
			}
			
			$(document).ready(function () {
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
				$('#location').val('<%=locationCode%>');
				<%	
					ArrayList<Object[]> list	=	new ArrayList<Object[]>();
					if(request.getAttribute("list")!=null){
						list	=	(ArrayList)request.getAttribute("list");%>						
						document.getElementById('pharmacyStockOverviewTbl').style.display="table";
						searchPharmacyStockOverview(); 
				<%	}if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status");   	%>
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Pharmacy Stock Overview Report', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
				<%	}%>
			});	
			
			function searchPharmacyStockOverview(){
				$("#pharmacyStockOverviewTbl").dataTable( {
								"oTableTools": {
									"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
									"aButtons": [
										"copy",
										"csv",
										{
											"sExtends": "pdf",
											"sTitle": "Pharmacy Stock Overview Report",
											"sPdfOrientation": "landscape",
											"sPdfMessage": "Pharmacy Stock Overview Report"
										},
										{
											"sExtends": "xls",
											"sTitle": "Pharmacy ",											
										},
										
										"print"
									]
								},
								"sDom": 'W T<"clear">lfrtip',
								"bJQueryUI": true,
								"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
								"sPaginationType": "full_numbers",
								"aoColumns": [	{ "sName": "SNo" },
								              	{ "sName": "material_id" },
												{ "sName": "material_name" },
												{ "sName": "molecule_name" },
												{ "sName": "batchno" },
												{ "sName": "expdate" },
												{ "sName": "quantity" },
												{ "sName": "store" },
												{ "sName": "location" },
												{ "sName": "mrp"},
												{ "sName": "uom"},
												{ "sName": "costing Price"},
												{ "sName": "stock  value"}
											 ],
												"fnFooterCallback" : function(nRow, aaData, iStart,iEnd, aiDisplay) {
													var row = aiDisplay.toString().split(",");
													var qtyAmt = 0;
													if (row.length >= 1 && aiDisplay.toString() != "") {
														for ( var i = 0; i < row.length; i++) {
															qtyAmt += aaData[row[i]][12] * 1;
															
														}
														document.getElementById("qtyAmt").innerHTML = qtyAmt.toFixed(2);
													}
												}
																	
											});
							}
			
			$(function() {
				$( "#materialDesc" ).autocomplete({
					minLength: 2,
					source: "ajaxAction.do?dispatch=getMaterialsByGeneric&generic="+document.getElementById('genericName').value+"&isStockable=yes",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 600
						});					
					},
					select: function( event, ui ) {
						if(document.getElementById('location').value!=""){
							$( "#materialDesc" ).val( ui.item.name);
							$( "#materialId" ).val( ui.item.code);
						}else{
							document.getElementById("materialDesc").value='';
							document.getElementById("materialId").value='';
							jQuery.blockUI( { 
								theme:     true, 
								title:    'Pharmacy Stock Over View', 
								message:  'Please Select Location', 
								timeout:   2000 
							});
						}
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("materialDesc").value='';
							document.getElementById("materialId").value='';
							return false;
						}else{
							document.getElementById("materialDesc").readOnly=true;
						}
					}
				}).data( "uiAutocomplete" )._renderItem = function( ul, item ) {
					return $( "<li>" )
					.append( "<a>" + item.name +"</a>" )
					.appendTo( ul );
					
				};	
			});
			
			function resetFields(){
				//document.getElementById('location').value="";
				//document.getElementById('locationDesc').value="";
				//document.getElementById('locationDesc').readOnly=false;
				document.getElementById('store').value="";
				//document.getElementById('storeDesc').value="";
				//document.getElementById('storeDesc').readOnly=false;
				document.getElementById('materialDesc').value="";
				document.getElementById('materialId').value="";
				document.getElementById('materialDesc').readOnly=false;
			}
			function checkMandatory(){
				//alert("checkMandatory");
				
				if(document.getElementById("genericName").value=='' && document.getElementById("materialDesc").value==''&& document.getElementById("store").value==''
					&& document.getElementById("fromQuantity").value=='' && document.getElementById("toQuantity").value==''
					&& document.getElementById("fromMrp").value=='' && document.getElementById("toMrp").value==''){
				   
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Pharmacy Stock Over View Report', 
						message:  'Please select atleast one selection criteria', 
						timeout:   3000 
					}); 
					return false;
				}else{
					return true;
				}
			}
			
			function exportToExcelFun(val) {
			str="pharmacyStockOverview";
				if(val=="1"){
						$j('#pharmacyStockOverviewTbl').table2excel({
							include: ".noExl",
							name: "Excel Document Name",
							filename: val +  str.toUpperCase()
									+ "  From Date  "
									+ "  To Date  "
									+  ".xls",
							fileext: ".xls",
							exclude_img: true,
							exclude_links: true,
							exclude_inputs: true
							
						});
				}
			
			
			if(val=="2"){
						$j('#pharmacyStockOverviewTbl').table2excel({
							include: ".noExl",
							name: "Excel Document Name",
							filename: val +  str.toUpperCase()
									+ "  From Date  "
									+ "  To Date  "
									+  ".xls",
							fileext: ".xls",
							exclude_img: true,
							exclude_links: true,
							exclude_inputs: true
							
						});
				}
			
			}
		
	</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper_report">
				<div style="" id="titletxt">
					<h3>Pharmacy Stock Overview Report</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="pharmacyStockOverViewReportAction.do" method="post">		
					<table>
						<td align="right" colspan="3">Report Type:</td>
							<td>
							    <select id="reportType" name="reportType"  style="background-color: #ECF6C3;width:120px;" class="input_field_mdropdown">
								   <option value="1">Detail Wise </option>
								   <option value="2">Product Wise </option>
								</select> 
							</td>
							
					</br>
						<tr>
							<td>
								Generic Name</td>
								<td>
								<select id="genericName" name="genericName"  style="background-color: #ECF6C3;width:120px;" class="input_field_mdropdown">
									<option value="">Select</option>
									<%		try {
										Hashtable ht		= 	util.getMoleculeDetailList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										Integer id			=	0;
										String desc			=	"";
										if(listOfIds != null && listOfIds.size()>0){
											int listOfIdsSize	=	listOfIds.size();
											for(int i=0;i<listOfIdsSize;i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();	%>
												<option value="<%=id%>"> <%=desc%></option>				 
									<%				}
											}ht.clear();
										}catch(Exception ex) {
											ex.printStackTrace();
										} 	%>
								</select>
							</td>
							<td>Material Name</td>
									<td><input type="text" id="materialDesc" name="materialDesc"  style="background-color: #ECF6C3;width:160px;" class="input_field_large validate[optional]"/>
								<input type="hidden" id="materialId" name="materialId" />
							</td>
							<td>  Storage Location</td>
							<td>
								<select name="store" id="store" style="background-color: #ECF6C3;width:180px;" class=" input_field_ldropdown validate[optional]" >
									<option value="">Select</option>
							<%		try {
										Hashtable ht		= 	util.getStoreList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										Integer id			=	0;
										String desc			=	"";
										if(listOfIds != null && listOfIds.size()>0){
											int listOfIdsSize	=	listOfIds.size();
											for(int i=0;i<listOfIdsSize;i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();	%>
												<option value="<%=id%>"> <%=desc%></option>				 
							<%				}
										}ht.clear();
									}catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
								</select>
							</td>
					        <td>Location<span class="mandatory">*</span></td>
					         <td>
								<select name="location" id="location" style="background-color: #ECF6C3;width:180px;" class=" input_field_ldropdown validate[required]" >
									<!--<option value="">Select</option>-->
								<%	try {
										Hashtable ht		= 	util.getLocationList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										Integer id			=	0;
										String desc			=	"";
										if(listOfIds != null && listOfIds.size()>0){
											int listOfIdsSize	=	listOfIds.size();
											for(int i=0;i<listOfIdsSize;i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();	%>
												<option value="<%=id%>"> <%=desc%></option>					 
							<%				}
										}ht.clear();
									}catch(Exception ex) {
										ex.printStackTrace();
									} 	%>	
								</select>
							</td>
						</tr>
					</table>
				<table width="100%">								
						<tr>
							<td align="right">Quantity-Range</td>
							<td>
								<input type="text" name="fromQuantity" id="fromQuantity" style="background-color: #ECF6C3;width:100px;"  class="input_field_medium validate[optional,custom[integer]]" />&nbsp;-&nbsp;
								<input type="text" name="toQuantity" id="toQuantity"  style="background-color: #ECF6C3;width:100px;" class="input_field_medium validate[optional,custom[integer]]"/>
							</td>
							<td align="right">MRP-Range</td>
							<td>
								<input type="text" name="fromMrp" id="fromMrp" style="background-color: #ECF6C3;width:100px;"  class="input_field_medium validate[optional,custom[amount]]" />&nbsp;-&nbsp;
								<input type="text" name="toMrp" id="toMrp"  style="background-color: #ECF6C3;width:100px;" class="input_field_medium validate[optional,custom[amount]]"/>
							</td>
						
							<th class="tblFooters" align="right" colspan="2">
								<input type="submit" id="search" name="search" value="Search" onclick="set('pharmacyStockOverview');return checkMandatory();" />
									<input type="reset" id="reset" name="reset" value="Reset" onClick="resetFields()"/>
									<input type="button" id="exportToExcel" name="exportToExcel"  value="Excel" align="right" style="text-align: right;float:right;" onclick="exportToExcelFun(document.getElementById('reportType').value)">							
									<input type="hidden" id="location" name="location"/>
									<input type="hidden" id="dispatch" name="dispatch" />
							</th>
						</tr>
					</table>			
					<div id="demo_jui">
						<table id="pharmacyStockOverviewTbl" style="display:none" class="display">
							<thead>
								<tr>
									<th>S.No</th>
									<th>Material ID</th>
									<th>Material Name</th>
									<th>Molecule Name</th>
									<th>Batch no</th>
									<th>ExpDate</th>
								    <th>Quantity</th>
									<th>Store</th>
									<th>Location</th>
									<th>Mrp</th>
									<th>Uom</th>
									<th>Costing Price</th>
									<th>Stock Value</th>
								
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
											<td><%=sdf1.format(ed[4])%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(ed[5]!=null && !ed[5].equals("")){%>
										<td><%=ed[5]%></td>
									 <%	}else{%>
										<td></td>
									<%	}
										if(ed[6]!=null && !ed[6].equals("")){%>
										<td><%=ed[6]%></td>
									 <%	}else{%>
										<td></td>
									<%	}
										if(ed[7]!=null && !ed[7].equals("")){%>
										<td><%=ed[7]%></td>
									 <%	}else{%>
										<td></td>
									<%	}
										if(ed[8]!=null && !ed[8].equals("")){%>
										<td><%=ed[8]%></td>
									 <%	}else{%>
										<td></td>
									<%	}
										if(ed[9]!=null && !ed[9].equals("")){%>
										<td><%=ed[9]%></td>
									 <%	}else{%>
										<td></td>
									<%	}
										if(ed[10]!=null && !ed[10].equals("")){%>
										<td align="middle"><%=ed[10]%></td>
									 <%	}else{%>
										<td></td>
									<%	}
									if(ed[5]!=null && !ed[5].equals("") && ed[10]!=null && !ed[10].equals("")){
										Double t =0.0;
										DecimalFormat df = new DecimalFormat("#.##");      
	                                      
										t = Double.parseDouble(ed[5].toString())* Double.parseDouble(ed[10].toString());
										t = Double.valueOf(df.format(t));%>
										<td><%=t%></td>
										
									 <%	}else{%>
										<td></td>
									<%	}%>									
									</tr>
							<% 	 }
							} %>
						</tbody>					
						<tfoot><tr><td></td><td></td>
								  <td></td>
								  <td></td><td></td>
								  <td></td><td></td>
								  <td></td><td></td><td></td><td></td><td align="center"><b>Total</b></td><td id="qtyAmt" align="left" style="font-weight:bold;"></td>								  
								</tr>
							</tfoot>
					</table>
				</div>
				<style type="text/css">
					#pharmacyStockOverviewTbl td, th {
						font-size: 10px;
					}
				</style>
			</form>
		</div>
	</div>
</body>