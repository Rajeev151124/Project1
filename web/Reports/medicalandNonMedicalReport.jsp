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
				<%	
					ArrayList<Object[]> list	=	new ArrayList<Object[]>();
					if(request.getAttribute("list")!=null){
						list	=	(ArrayList)request.getAttribute("list");%>
						document.getElementById('medicalNonMedicalReport').style.display="table";
						searchStockOverview(); 
				<%	}if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status");   	%>
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Medical & Non-Medical Report', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
				<%	}%>
			});	
			
			function searchStockOverview() {
				$("#medicalNonMedicalReport").dataTable( {
								"oTableTools": {
									"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
									"aButtons": [
										"copy",
										"csv",
										{
											"sExtends": "pdf",
											"sTitle": "Medical & Non-Medical Report",
											"sPdfOrientation": "landscape",
											"sPdfMessage": "Medical & Non-Medical Report."
										},
										{
											"sExtends": "xls",
											"sTitle": "Medical & Non-Medical Report",											
										},
										
										"print"
									]
								},
								"sDom": 'W T<"clear">lfrtip',
								"bJQueryUI": true,
								"sPaginationType": "full_numbers",
								"aoColumns": [	{ "sName": "SNo" },
								              	{ "sName": "material_id" },
												{ "sName": "material_name" },
												{ "sName": "molecule_name" },
												{ "sName": "batchno" },
												{ "sName": "expdate" },
												{ "sName": "quantity" },
												{ "sName": "store" },												
												{ "sName": "mrp"},
												{ "sName": "uom"}
											 ],
												"fnFooterCallback" : function(nRow, aaData, iStart,iEnd, aiDisplay) {
													var row = aiDisplay.toString().split(",");
													var qtyAmt = 0;
													var mrp	   = 0;
													if (row.length >= 1 && aiDisplay.toString() != "") {
														for ( var i = 0; i < row.length; i++) {
															qtyAmt += aaData[row[i]][6] * 1;
															mrp += aaData[row[i]][8] * 1;
														}
														document.getElementById("qtyAmt").innerHTML = qtyAmt;
														document.getElementById("mrpTot").innerHTML = mrp.toFixed(2);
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
							$( "#materialDesc" ).val( ui.item.name);
							$( "#materialId" ).val( ui.item.code);						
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
				document.getElementById('store').value="";
				document.getElementById('materialDesc').value="";
				document.getElementById('materialId').value="";
				document.getElementById('materialDesc').readOnly=false;
			}
			function checkMandatory(){				
				if(document.getElementById("materialDesc").value=='' && document.getElementById("store").value=='' ){
				   
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Medical & Non-Medical Report', 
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
					<h3>Medical & Non-Medical Report</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="MedicalandNonMedicalReportAction.do" method="post">		
					<table>
						<td align="right" colspan="3">Report Type:</td>
							<td>
							    <select id="reportType" name="reportType"  style="background-color: #ECF6C3;width:120px;" class="input_field_mdropdown">
								   <option value="">Select</option>
								   <option value="1">Medical Wise </option>
								   <option value="2">Non-Medical Wise </option>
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
					        <th class="tblFooters" align="right" colspan="2">
								<input type="submit" id="search" name="search" value="Search" onclick="set('medicialNonMedicialReport');return checkMandatory();" />
									<input type="reset" id="reset" name="reset" value="Reset" onClick="resetFields()"/>
									<input type="hidden" id="dispatch" name="dispatch" />
									<input  type="hidden" id="genericName" name="genericName"  value= "">
							</th>
						
					</table>
					
					<div id="demo_jui">
						<table id="medicalNonMedicalReport" style="display:none" class="display">
							<thead>
								<tr>
									<th>S.No</th>
									<th>Material ID</th>
									<th>Material Name</th>
									<th>Material Type</th>
									<th>Batch no</th>
									<th>ExpDate</th>
								    <th>Quantity</th>
									<th>Store</th>									
									<th>Costing Price</th>
									<th>Uom</th>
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
									<%	}%>									
									</tr>
							<% 	 }list.clear();
							}  %>
						</tbody>
						<tfoot><tr><td></td><td></td>
								  <td></td>
								  <td></td><td></td><td align="right"><b>Total</b></td><td id="qtyAmt" align="left" style="font-weight:bold;"></td>
								  <td align="right"><b>Total</b></td>
								  <td id="mrpTot" align="left" style="font-weight:bold;"></td><td></td>								  
								</tr>
							</tfoot>
					</table>
				</div>
				<style type="text/css">
					#medicalNonMedicalReport td, th {
						font-size: 10px;
					}
				</style>
			</form>
		</div>
	</div>
</body>