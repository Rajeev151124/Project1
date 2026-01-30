<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.InventoryBatchTbl" %>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Date"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="java.text.DecimalFormat" %>
<%@ page import="com.cgsl.neura.bean.EmpDetailsTbl" %>
<%@ page import="java.util.Vector"%>
<%@ page import="java.util.StringTokenizer"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<%@ page import="javax.servlet.http.HttpSession" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Hashtable"%>
<jsp:useBean id="userForm" class="com.cgsl.neura.bean.UserProfilesTbl" scope="page" />
<%	Utility util 			= 	Utility.getInstance();
    Integer locationValue=0;
	Integer superAdmin=0; 
    Integer loginUserId	= 0; 
	String multiLocationId="";
	String locationListSize="";
	HttpSession userSession	=	request.getSession(false);
	SimpleDateFormat sdf	=	new SimpleDateFormat("yyyy-MM-dd");
	SimpleDateFormat sdf1   =   new SimpleDateFormat("dd-MM-yyyy");
	if(userSession.getAttribute("LoginDetails") != null) {
		userForm = (UserProfilesTbl)userSession.getAttribute("LoginDetails");
        loginUserId = userForm.getUserId();
		EmpDetailsTbl empBean = (EmpDetailsTbl) util.getObject("EmpDetailsTbl", "employeeId",userForm.getEmpDetailsTbl().getEmployeeId().toString(), 0, 0);
		if(empBean!=null && empBean.getIsAdmin()!=null){
			superAdmin = empBean.getIsAdmin();
			multiLocationId = userForm.getMasterLocationTbl().getLocationId().toString();
			locationListSize = util.getLocationListSize();
		}
		if(userForm.getMasterLocationTbl()!=null && userForm.getMasterLocationTbl().getLocationId()!=null){
			locationValue = userForm.getMasterLocationTbl().getLocationId();
		}
	}
	String locationCode = "";
	String seldate = "";
	if(userForm!=null && userForm.getMasterLocationTbl()!=null){
		locationCode = userForm.getMasterLocationTbl().getLocationCode();
	}
	DecimalFormat df = new DecimalFormat("#.##");
%>
<head>
	<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
	<script>
		$(function() {
			$('#fromDate').datepicker({
				maxDate: new Date,
				minDate: '2017-05-05',
				dateFormat: 'yy-mm-dd',
				changeMonth: true,
				changeYear: true,
			});
		});	
		function set(target) {
			document.searchForm.dispatch.value	=	target;	
		}
		$(document).ready(function () {
			$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
				$('#location').val('<%=locationCode%>');
				<%	ArrayList<Object[]> list	=	new ArrayList<Object[]>();
					if(request.getAttribute("list")!=null){
						list	=	(ArrayList)request.getAttribute("list");%>
						document.getElementById('zeroStock').style.display="table";
						searchStockOverview(); 
				<%	}if(request.getAttribute("selectedDate")!=null){
				 		seldate = sdf.format(request.getAttribute("selectedDate"));%>
						document.getElementById('fromDate').value = '<%=seldate%>';						
				<%	}if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status");   	%>
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Zero Stock Item Report', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
				<%	}%>
                <%	Vector listOfParamVec = new Vector();
		            	String[] multiLocations=multiLocationId.split("@");
						Integer multiLocationsSize = multiLocations.length;
						String locId = locationValue.toString();
						if(superAdmin!=0){//super admin
							if(multiLocationsSize!=Integer.parseInt(locationListSize)){//locations not equal
								StringTokenizer str = new StringTokenizer(locId,",");
							    while(str.hasMoreTokens()){
									listOfParamVec.add(str.nextToken());
								}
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
				$("#zeroStock").dataTable( {
					"oTableTools": {
					"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
					"aButtons": [
						"copy",
						"csv",
							{
								"sExtends": "pdf",
								"sTitle": "Stock Overview Report",
								"sPdfOrientation": "landscape",
								"sPdfMessage": "Stock Overview Report."
							},
							{
								"sExtends": "xls",
								"sTitle": "Stock Overview Report",											
							},
							"print"
						]
					},
					"sDom": 'W <"clear">lfrtip',
					"bJQueryUI": true,
					"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
					"sPaginationType": "full_numbers",
					"aoColumns": [	{ "sName": "SNo" },
						{ "sName": "material_id" },
						{ "sName": "material_name" },
						{ "sName": "form_of_dosage" },
						{ "sName": "molecule_name" },
						{ "sName": "quantity" },
						{ "sName": "store" },
						{ "sName": "location" }
					],
					"fnFooterCallback" : function(nRow, aaData, iStart,iEnd, aiDisplay) {
						var row = aiDisplay.toString().split(",");
						var quantity  = 0;
						if (row.length >= 1 && aiDisplay.toString() != "") {
							for ( var i = 0; i < row.length; i++) {
								quantity   += aaData[row[i]][5] * 1;
							}
							document.getElementById("quantity").innerHTML = quantity;
						}else{
							document.getElementById("quantity").innerHTML = 0;
						}
					}
				});
			}
			$(function() {
				$( "#materialDesc" ).autocomplete({
					minLength: 2,
					source: "ajaxAction.do?dispatch=getMaterialsByGeneric&generic="+"&isStockable=yes",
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
								title:    'Stock Overview Report', 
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
				document.getElementById('store').value="";
				document.getElementById('materialDesc').value="";
				document.getElementById('materialId').value="";
				document.getElementById('materialDesc').readOnly=false;
			}
			function checkMandatory(){
				if(document.getElementById("materialDesc").value==''&& document.getElementById("store").value==''){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'stock over view', 
						message:  'Please select atleast one selection criteria', 
						timeout:   3000 
					}); 
					return false;
				}else{
					return true;
				}
			}
			
			function exportToExcelFun() {
				$j('#zeroStock').table2excel({
					include: ".noExl",
					name: "Zero Stock Item report",
					filename: "Zero Stock Item report",
					fileext: ".xls",
					exclude_img: true,
					exclude_links: true,
					exclude_inputs: true
				});
			}
	</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper_report">
				<div style="" id="titletxt">
					<h3>Zero Stock Item Report</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="zeroStockItemReportAction.do" method="post">		
					<table>
						<tr>
							<td>Material Name</td>
							<td><input type="text" id="materialDesc" name="materialDesc"  style="background-color: #ECF6C3;width:160px;" class="input_field_large validate[optional]"/>
								<input type="hidden" id="materialId" name="materialId" />
							</td>
							
					         <td align="right">Location <span class="mandatory">*</span></td>
	<% 							Hashtable ht3			= util.getLocationList();
								ArrayList listOfIds3 	=	(ArrayList) ht3.get("Ids");
								int listSize1			=	0;
								if(listOfIds3 != null ){
									listSize1			=	listOfIds3.size();
								}		%>
					         <td>
								<select id="locationId" name="locationId"  style="background-color: #ECF6C3;width:180px;" onchange="getStoreByLocation(this.value,'store');" class="input_field_mdropdown validate[required]">
	                                         <option value="">Select</option>
	<%								 try{
										String id=""; String desc="";
										if(listOfIds3!=null){
											for(int i=0;i<listOfIds3.size();i++){
												id =listOfIds3.get(i).toString();
												desc = ht3.get(Integer.parseInt(id)).toString();
												 if(superAdmin!=0 && multiLocationsSize==Integer.parseInt(locationListSize)){ %>
												 	<option value="<%=id%>" > <%=desc%></option>
		<% 										 }else if(listOfParamVec.contains(id)){%>
												 	<option  value="<%=id%>" > <%=desc%></option>
		<% 										 }else if(!listOfParamVec.contains(id)){%>
												 	<option  disabled="true" value="<%=id%>" > <%=desc%></option>
		<% 										 }else {%>
												 	<option value="<%=id%>" > <%=desc%></option>
		<%										 }
											} 
										}
									} catch(Exception e){ e.printStackTrace();}  %>  
								</select> 
							</td>
							<td>  Storage Location<span class="mandatory">*</span></td>
							<td>
								<select name="store" id="store" style="background-color: #ECF6C3;width:180px;" class=" input_field_ldropdown validate[required]" >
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
                               
										if(listOfIds != null){
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();
												if(id == storeId) {   %>
													<option value="<%=id%>" selected><%=desc%></option>
						<%						} else {   			%>
													<option value="<%=id%>"><%=desc%></option>
						<%					  	}
										  	}
										}
                                         ht.clear();
									}catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
								</select>
							</td>
						</tr>
					</table>
				<table width="100%">								
					<tr>
						<th class="tblFooters" align="right" colspan="2">
							<input type="submit" id="search" name="search" value="Search" onclick="set('zeroStock');return checkMandatory();" />
							<input type="reset" id="reset" name="reset" value="Reset" onClick="resetFields()"/>
							<input type="button" id="exportToExcel" name="exportToExcel"  value="Excel" align="right" style="text-align: right;float:right;" onclick="exportToExcelFun()">
							<input type="hidden" id="location" name="location"/>
							<input type="hidden" id="dispatch" name="dispatch" />
						</th>
					</tr>
				</table>			
				<div id="demo_jui">
					<table id="zeroStock" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No</th>
								<th>Material ID</th>
								<th>Material Name</th>
								<th>Form Of Dosage</th>
								<th>Molecule Name</th>
								<th>Quantity</th>
								<th>Store</th>
								<th>Location</th>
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
										if(ed[7]!=null && !ed[7].equals("")){%>
											<td><%=ed[7]%></td>
									<%	}else{%>
											<td></td>
									<%  }if(ed[2]!=null && !ed[2].equals("")){%>
											<td><%=ed[2]%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(ed[3]!=null && !ed[3].equals("")){%>
										<td><%=ed[3]%></td>
									 <%	}else{%>
										<td></td>
									<%	}
										if(ed[4]!=null && !ed[4].equals("")){%>
										<td><%=ed[4]%></td>
									 <%	}else{%>
										<td></td>
									<%	}
										if(ed[5]!=null && !ed[5].equals("") ){%>
										<td><%=ed[5]%></td>
									 <%	}else{%>
										<td></td>
									<%	} %>									
									</tr>
							<% 	 }list.clear();
							}  %>
						</tbody>
						<tfoot><td></td><td></td><td></td><td></td><td align="right"><b>Total:</b></td><td id="quantity"  style="font-weight:bold;"></td><td></td><td></td></tfoot>
					</table>
				</div>
				<style type="text/css">
					#zeroStock td, th {
						font-size: 10px;
					}
				</style>
			</form>
		</div>
	</div>
</body>