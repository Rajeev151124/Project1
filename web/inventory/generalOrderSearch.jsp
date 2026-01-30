<%@page import="com.google.gson.JsonArray"%>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@ page import="com.cgsl.neura.bean.EpisodeDetailsTbl" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.bean.EpisodeServiceRenderedTbl" %>
<%@ page import="com.cgsl.neura.bean.EpisodeDetailsTbl" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<%@ page import="com.cgsl.neura.bean.MasterStoreTbl"%>
<%@ page import=" java.lang.Math" %>
<%@page import="com.cgsl.neura.bean.GeneralOrderConsumptionTbl"%>
<%@ page import="com.cgsl.neura.bean.StoreUserAssignTbl"%>
<jsp:useBean id="epForm" class="com.cgsl.neura.bean.EpisodeServiceRenderedTbl" scope="page" />
<% Utility util = Utility.getInstance(); 
   UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
   ArrayList list	=	new ArrayList();
   ArrayList salesList	=	new ArrayList();
   String storeDesc="";
   String patId="";
   String fromDate1 = "";
   String toDate1 = "";
    String fromDate2 = "";
   String toDate2 = "";
   SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
   HttpSession	session1					=	request.getSession(false);
	String userName		=	session1.getAttribute("LoginUser").toString();
	%>

<html>
	<head>
		<link href="css/tab.webfx.css " type="text/css" rel="stylesheet">
		<script language="javaScript" type="text/javaScript" src="js/tabpane.js"></script>
		<script type="text/javascript" src="js/validations.js"></script>
		<script type="text/javascript" src="js/ajax.js"></script>
		<script type="text/javascript" src="js/pdfmake.js"></script>
		<script type="text/javascript"src="js/vfs_fonts.js"></script>
		<script type="text/javascript"src="js/generic.js"></script>
		<style>
			A:link {color:black;}
			A:visited {color:black;}
			A:active {color:black;}
			A:hover {color: red;}
		</style>
		<script>
			$(document).ready(function() {
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
				document.getElementById("material1").addEventListener("keypress", function(event) {
					if (event.key === "Enter") {
						event.preventDefault(); // Prevent form submission or new line
					}
				});
				document.getElementById("material2").addEventListener("keypress", function(event) {
					if (event.key === "Enter") {
						event.preventDefault(); // Prevent form submission or new line
					}
				});
				document.getElementById("material3").addEventListener("keypress", function(event) {
					if (event.key === "Enter") {
						event.preventDefault(); // Prevent form submission or new line
					}
				});
				<% 	String tabName = "";
					if(request.getAttribute("consumptionList")!=null){
						list	=	(ArrayList)request.getAttribute("consumptionList");
						if(request.getAttribute("storeDesc")!=null){
							storeDesc	=	(String)request.getAttribute("storeDesc");
						}
						if(request.getAttribute("tabName")!=null){
							tabName = (String)request.getAttribute("tabName");
						}
						if(request.getAttribute("frmConDate")!=null){
							//System.out.println("******vars*******"+request.getAttribute("frmConDate"));
							fromDate2 = (String)request.getAttribute("frmConDate");
						}
						if(request.getAttribute("toConDate")!=null){
							toDate2 = (String)request.getAttribute("toConDate");
						}%>
					
					
				<%      if(tabName.equalsIgnoreCase("PatientConsumptions")){%>
							getPatConsumptionData('<%=userName%>');
							$('#frmDateCon').val('<%=fromDate2%>');
							$('#toDateCon').val('<%=toDate2%>');
							$("#fromStore2 option[value='<%=storeDesc%>']").attr("selected","selected");
							document.getElementById('patconsumptionTbl').style.display	=	"table";
							document.getElementById('deptconsumptionTbl').style.display	=	"none";
				<%		}else if(tabName.equalsIgnoreCase("DepartmentalConsumptions")){%>
							getDeptConsumptionData('<%=userName%>');
							$('#frmDateDeptCon').val('<%=fromDate2%>');
							$('#toDateDeptCon').val('<%=toDate2%>');
							$("#fromStore3 option[value='<%=storeDesc%>']").attr("selected","selected");
							document.getElementById('deptconsumptionTbl').style.display	=	"table";
							document.getElementById('patconsumptionTbl').style.display	=	"none";
				<%		} %>
				<%	}
					if(request.getAttribute("saleMaterialList")!=null){
						salesList	=	(ArrayList)request.getAttribute("saleMaterialList");
						if(request.getAttribute("patientId")!=null){
							patId = (String)request.getAttribute("patientId");
						}
						if(request.getAttribute("fromDate")!=null){
							fromDate1 = (String)request.getAttribute("fromDate");
						}
						if(request.getAttribute("toDate")!=null){
							toDate1 = (String)request.getAttribute("toDate");
						}%>
						$('#patientId').val('<%=patId%>');
						$('#frmDate').val('<%=fromDate1%>');
						$('#toDate').val('<%=toDate1%>');
						
						getSalesMaterialData('<%=userName%>');
						document.getElementById('saleTbl').style.display			=	"table";
						document.getElementById('deptconsumptionTbl').style.display	=	"none";
						document.getElementById('patconsumptionTbl').style.display	=	"none";
				<%	}%>
				loadValues();
			});
			
			function loadValues(){
				<%	Integer usernamee			=	0;	
					HttpSession userses			=	request.getSession(false);
					UserProfilesTbl userr		=	(UserProfilesTbl)userses.getAttribute("LoginDetails");
					if(userr != null && userr.getMasterStoreTbl()!=null ) {
						usernamee 				=	userr.getMasterStoreTbl().getStoreId();
					   
				}if(usernamee!= null) { %>	
					$("#fromStore1").val('<%=usernamee%>');
					$("#fromStore2").val('<%=usernamee%>');
					$("#fromStore3").val('<%=usernamee%>');
					disableMenuItems();
			<%	}else{%>
			disableMenuItems2();
			<%}%>
			}
			function set(target){
				document.searchForm.dispatch.value	=	target;
			}
			function disableMenuItems(){
				if(document.getElementById("fromStore1").value!=''){
					$("#fromStore1 option[value='"+document.getElementById("fromStore1").value+"']").attr("selected","selected");
					$("#fromStore1 option[value!='"+document.getElementById("fromStore1").value+"']").attr("disabled","disabled");
					<%
					
		HttpSession userses2		=	request.getSession(false);
		UserProfilesTbl userr2	=	(UserProfilesTbl)userses2.getAttribute("LoginDetails");
					ArrayList adda=util.tableDetails("StoreUserAssignTbl","userProfilesTbl.userId",userr2.getUserId().toString()); 
					if(adda!=null && adda.size()>0){
						
						Iterator it = adda.iterator();
						while(it.hasNext()){
							StoreUserAssignTbl test = (StoreUserAssignTbl)it.next();%>
							
							$("#fromStore1 option[value='"+<%=test.getMasterStoreTbl().getStoreId()%>+"']").attr("disabled",false);
					
					<%	}
					}
					%>
				}
				if(document.getElementById("fromStore2").value!=''){
					$("#fromStore2 option[value='"+document.getElementById("fromStore2").value+"']").attr("selected","selected");
					$("#fromStore2 option[value!='"+document.getElementById("fromStore2").value+"']").attr("disabled","disabled");
					<%
					
		HttpSession userses3		=	request.getSession(false);
		UserProfilesTbl userr3	=	(UserProfilesTbl)userses3.getAttribute("LoginDetails");
					ArrayList adda1=util.tableDetails("StoreUserAssignTbl","userProfilesTbl.userId",userr3.getUserId().toString()); 
					if(adda1!=null && adda1.size()>0){
						
						Iterator it1 = adda1.iterator();
						while(it1.hasNext()){
							StoreUserAssignTbl testt = (StoreUserAssignTbl)it1.next();%>
							
							$("#fromStore2 option[value='"+<%=testt.getMasterStoreTbl().getStoreId()%>+"']").attr("disabled",false);
					
					<%	}
					}
					%>
				}
				if(document.getElementById("fromStore3").value!=''){
					$("#fromStore3 option[value='"+document.getElementById("fromStore3").value+"']").attr("selected","selected");
					$("#fromStore3 option[value!='"+document.getElementById("fromStore3").value+"']").attr("disabled","disabled");
					<%
					
		HttpSession userses4		=	request.getSession(false);
		UserProfilesTbl userr4	=	(UserProfilesTbl)userses4.getAttribute("LoginDetails");
					ArrayList adda2=util.tableDetails("StoreUserAssignTbl","userProfilesTbl.userId",userr4.getUserId().toString()); 
					if(adda2!=null && adda2.size()>0){
						
						Iterator it2 = adda2.iterator();
						while(it2.hasNext()){
							StoreUserAssignTbl test2 = (StoreUserAssignTbl)it2.next();%>
							
							$("#fromStore3 option[value='"+<%=test2.getMasterStoreTbl().getStoreId()%>+"']").attr("disabled",false);
					
					<%	}
					}
					%>
				}
			}
			function disableMenuItems2(){
				$("#fromStore1 option[value!='"+document.getElementById("fromStore").value+"']").attr("disabled","disabled");
				$("#fromStore2 option[value!='"+document.getElementById("fromStore").value+"']").attr("disabled","disabled");
				$("#fromStore3 option[value!='"+document.getElementById("fromStore").value+"']").attr("disabled","disabled");
				<%
					
		HttpSession userses5		=	request.getSession(false);
		UserProfilesTbl userr5	=	(UserProfilesTbl)userses5.getAttribute("LoginDetails");
					ArrayList adda3=util.tableDetails("StoreUserAssignTbl","userProfilesTbl.userId",userr5.getUserId().toString()); 
					if(adda3!=null && adda3.size()>0){
						
						Iterator it3 = adda3.iterator();
						while(it3.hasNext()){
							StoreUserAssignTbl test1 = (StoreUserAssignTbl)it3.next();%>
							
							$("#fromStore1 option[value='"+<%=test1.getMasterStoreTbl().getStoreId()%>+"']").attr("disabled",false);
							$("#fromStore2 option[value='"+<%=test1.getMasterStoreTbl().getStoreId()%>+"']").attr("disabled",false);
							$("#fromStore2 option[value='"+<%=test1.getMasterStoreTbl().getStoreId()%>+"']").attr("disabled",false);
					
					<%	}
					}
					%>
			}
			
			function exportToExcelFun() {
			$j('#saleTbl').table2excel({
							include: ".noExl",
							name: "Excel Document Name",
							filename: "General Order Sale"
									+ "  From Date  "
									+ document.getElementById('frmDate').value
									+ "  To Date  "
									+ document.getElementById('toDate').value+ ".xls",
							fileext: ".xls",
							exclude_img: true,
							exclude_links: true,
							exclude_inputs: true
							
						});
				
			}
			
			function exportToExcelFun1(){
						$j('#patconsumptionTbl').table2excel({
						include: ".noExl",
							name: "Excel Document Name",
							filename: "Patient Consumptions" 
									+ "  From Date  "
									+ document.getElementById('frmDateCon').value
									+ "  To Date  "
									+ document.getElementById('toDateCon').value+ ".xls",
							fileext: ".xls",
							exclude_img: true,
							exclude_links: true,
							exclude_inputs: true
						});
						}
						
			function exportToExcelFun2() {
				$j('#deptconsumptionTbl').table2excel({
				include: ".noExl",
					name: "Excel Document Name",
					filename: "Departmental Consumptions" 
							+ "  From Date  "
							+ document.getElementById('frmDate').value
							+ "  To Date  "
							+ document.getElementById('toDate').value+ ".xls",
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
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>General Order Search</h3>
				</div> 
				<form name="searchForm" id="searchForm"  method="post" action="generalOrder.do">
					<div class="webfx-main-body">
						<!-- begin tab pane -->
						<div class="tab-pane" id="article-tab">
							<script type="text/javascript">
								tabPane = new WebFXTabPane( document.getElementById( "article-tab" ), true );
							</script>
							<!--  BEGIN OF Sale Search  -->
							<div class="tab-page" id="usage-page" >
								<h2 id="tab1" class="tab">Sale</h2>
								<script type="text/javascript">
									tabPane.addTabPage( document.getElementById( "usage-page" ) );
								</script>
								<script>
									function addRowToSaleTableFromAjax(target){
										var temp	=	"false";
										var fdate	=	document.getElementById('frmDate').value;
										var tdate	=	document.getElementById('toDate').value;
										var toDate	=	new Date();
										var fromDate	=	new Date();
										if(document.getElementById('patientId').value=="" && fdate=="" && tdate=="" && document.getElementById('fromStore1').value=="" && document.getElementById('material1').value==""){
											jQuery.blockUI({ 
												theme:     true, 
												title:    'General Order Search', 
												message:  'Please Select any Search Criteria', 
												timeout:   2000 
											});
											return false;
										}else if(fdate!='' && tdate==""){
											jQuery.blockUI({ 
												theme:     true, 
												title:    'General Order Search', 
												message:  'Please Provide To Date', 
												timeout:   2000 
											});
											temp	=	"true";
											return false;
										}else if(fdate=='' && tdate!=""){
											jQuery.blockUI({ 
												theme:     true, 
												title:    'General Order Search', 
												message:  'Please Provide From Date', 
												timeout:   2000 
											});
											temp	=	"true";
											return false;
										}
										if(fdate!='' && tdate!=''){
											var frmArr = fdate.split("/");
											fromDate.setFullYear(frmArr[2],frmArr[1]-1,frmArr[0]);
											var toArr = tdate.split("/");
											toDate.setFullYear(toArr[2],toArr[1]-1,toArr[0]);
											if(toDate.getTime() < fromDate.getTime()){
												jQuery.blockUI({ 
													theme:     true, 
													title:    'General Order Search', 
													message:  'To Date Should Be Greater Than From Date', 
													timeout:   2000 
												});
												temp	=	"true";
												return false;
											}
										}
										if(temp!="true"){
											document.searchForm.dispatch.value	=	target;
										}
									}
								var str;
								function getSalesMaterialData(user){
									    str = 'Sale general order';
										$("#pdf").click(function()
										{
											generatePDF(true,str+' ','From : '+ document.getElementById('frmDate').value +'  To : '+document.getElementById('toDate').value,'#saleTbl',user);
										});
										$("#saleTbl").dataTable( {
													"oTableTools": {
														"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
														"aButtons": [
															//"copy",
															//"csv",
															"xls",
															{
																"sExtends": "pdf",
																"sPdfOrientation": "landscape",
																"sPdfMessage": "Sales Material List"
															},
															//"print"
														]
													},
													"sDom": 'W T<"clear">lfrtip',
													"bJQueryUI": true,
													"sPaginationType": "full_numbers",
													"aoColumns": [	{ "sName": "sNo" },
																	{ "sName": "patientId" },
																	{ "sName": "episodeId" },
																	{ "sName": "bedName" },
																	{ "sName": "nursingName" },
																	{ "sName": "procedureName" },
																	{ "sName": "materialId" },
																	{ "sName": "materialId" },
																	{ "sName": "store" },
																	{ "sName": "orderedQty"},
																	{ "sName": "returnedQty"},
																	{ "sName": "mrp"},
																	{ "sName": "netPrice"},
																	{ "sName": "orderedDate",bSortable:false},
																	{ "sName": "orderedBy"}
																],
													"fnFooterCallback": function ( nRow, aaData, iStart, iEnd, aiDisplay ) {
														var row	= aiDisplay.toString().split(",");
														var Total = 0.00;
														var TotalQuant = 0;
														if(row.length>=1 && aiDisplay.toString()!=""){
															for ( var i=0 ; i<row.length; i++ )
															{	
																Total += (aaData[row[i]][12])*1;
																TotalQuant += (aaData[row[i]][10])*1;
															}
															document.getElementById("totalNP").innerHTML = Total.toFixed(2);
															document.getElementById("totalQuant").innerHTML = TotalQuant;
														}
													}
										});
										
									}
									function resetServiceValues(){
										document.getElementById("patientId").value='';
										document.getElementById("patientId").readOnly=false;
										
										document.getElementById("consumptionPatId").value='';
										document.getElementById("consumptionPatId").readOnly=false;
									}
									function resetServiceValues2(){
										document.getElementById("material1").value='';
										document.getElementById("material1").readOnly=false;
										
										document.getElementById("material2").value='';
										document.getElementById("material2").readOnly=false;
										
										document.getElementById("material3").value='';
										document.getElementById("material3").readOnly=false;
									}
									
									$(function() {
										var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
										previousValue = "";
										$( "#patientId" ).autocomplete({
											minLength: 3,
											//source: "ajaxAction.do?dispatch=searchPatient",
											source: "ajaxAction.do?dispatch=searchOpenEpisodeForGeneralOrder",
											
											open: function(event, ui) {
												$(this).autocomplete("widget").css({
													"width": 600
												});					
												},
											select: function( event, ui ) {
												$(" #patientId ").val( ui.item.id );
												document.getElementById("patientId").readOnly=true;
												return false;
											},
											change: function( event, ui ) {
												if(ui.item==null){
													document.getElementById("patientId").value='';
													return false;
												}
											}
										}).keyup(function() {
											var isValid = false;
											for (i in validOptions) {
												if (validOptions[i]==(this.value.slice(-1))) {
													isValid = true;
												}
											}
											if (isValid) {
												this.value = previousValue
											} else {
												previousValue = this.value;
											}
										}).data( "uiAutocomplete" )._renderItem = function( ul, item ) {
											return $( "<li>" )
											.append( "<a>" + item.id + "-" + item.name + "-" + item.gender+ "-" + item.age+"-" + item.mobile+"</a>" )
											.appendTo( ul );
											
										};	
										
									});
									$(function() {
										var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
										previousValue = "";
										$( "#material1" ).autocomplete({
											minLength: 3,
											source: "ajaxAction.do?dispatch=searchIndentGeneralOrderMaterials",
											open: function(event, ui) {
												$(this).autocomplete("widget").css({
													"width": 600
												});					
												},
											select: function( event, ui ) {
												$(" #material1 ").val( ui.item.id );
												$(" #materialName ").val( ui.item.name );
												document.getElementById("material1").readOnly=true;
												return false;
											},
											change: function( event, ui ) {
												if(ui.item==null){
													document.getElementById("material1").value='';
													return false;
												}
											}
										}).keyup(function() {
											var isValid = false;
											for (i in validOptions) {
												if (validOptions[i]==(this.value.slice(-1))) {
													isValid = true;
												}
											}
											if (isValid) {
												this.value = previousValue
											} else {
												previousValue = this.value;
											}
										}).data( "uiAutocomplete" )._renderItem = function( ul, item ) {
											return $( "<li>" )
											.append( "<a>" + item.id + "-" + item.name +"</a>" )
											.appendTo( ul );
											
										};	
										
									});
									
									$(function() {
										$('#frmDate').datepicker({ 
											maxDate: new Date,
											dateFormat: 'dd/mm/yy',
											changeMonth: true,
											changeYear: true,
											yearRange: "-100:+0"
									   });
									   
									   $('#toDate').datepicker({ 
											maxDate: new Date,
											dateFormat: 'dd/mm/yy',
											changeMonth: true,
											changeYear: true,
											yearRange: "-100:+0"
									   });
								   });
								</script>
								<table width="100%" border="0">
									<tr>
										<td width="100%">
											<table width="100%">
												<tr>
													<td width="50%" align="right">Patient ID</td>
													<td>
														<input type="text" id="patientId" name="patientId" class="input_field_medium validate[]" />
														<input type="button" id="patClear" name="patClear" value="Clear" onclick="resetServiceValues()"/>
														
													</td>
												</tr>
												<tr>
													<td width="50%" align="right"> From Store</td>
													<td><select name="fromStore1" id="fromStore1" class="input_field_mdropdown">
															<option value="">Select</option>
														 <% try {	    
												Hashtable ht		= 	util.getStoreList();
												ArrayList listOfIds =	(ArrayList) ht.get("Ids");
												Integer id			=	0;
												int locId1 = 	0;
                                                int storeId			=	0;
												String desc			=	"";
												 if(userr.getMasterLocationTbl() != null) {
											locId1			=	userr.getMasterLocationTbl().getLocationId();
											ht			=	util.getStroesByLocation(locId1);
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
										} catch (Exception e) {
											e.printStackTrace();
										} 	%>
														</select></td>
												</tr>
												<tr>
													<td width="50%" align="right">Materials </td>
													<td>
														<input type="text" id="material1" name="material1" class="input_field_medium" />
														<input type="button" id="matClear1" name="matClear1" value="Clear" onclick="resetServiceValues2()"/>
													</td>
												</tr>
												<tr>
													<td width="50%" align="right">Date [From - To] </td>
													<td>
														<input  class="input_field_medium validate[custom[custdate],past[now]] text-input datepicker" type="text" id="frmDate" name="frmDate"  / > - 
														<input  class="input_field_medium validate[custom[custdate],future[#frmDate]] text-input datepicker" type="text" id="toDate" name="toDate"  / >  
														<input type="submit" name="add" value="Search" onclick=" return addRowToSaleTableFromAjax('searchMaterialForSale');"/>
														<input type="button" name="PDF" id="pdf" value="PDF to Print" align="right" style="text-align: right;float:right;"/>
														<input type="button" id="exportToExcel" name="exportToExcel"  value="Excel" align="right" style="text-align: right;float:right;" onclick="exportToExcelFun()">
												</tr>
											<!--<tr>
													<td width="50%" align="right">
														<input type="checkbox" name="check1" value="check1"/>Returns
													</td>
												</tr>-->
											</table>
										</td>
									</tr>
								</table>
								<table id="saleTbl" class="display" width="100%" style="display:none">
									<thead>
										<tr>
											<th>S.No</th>
											<th>Patient ID</th>
											<th>Encounter ID</th>
											<th>Bed Name</th>
											<th>NursingStation Name</th>
											<th>Procedure Description</th>
											<th>Material ID</th>
											<th>Material Description</th>
											<th>From Store</th>
											<th>Ordered Quantity</th>
											<th>Returned Quantity</th>
											<th>MRP</th>
											<th>Net Price</th>
											<th>Ordered Date</th>
											<th>Ordered By</th>
										</tr>
									</thead>
									<tbody>
										<% 	if(salesList!=null && salesList.size()>0){ 
												for(int i = 0; i < salesList.size(); i++){
													EpisodeServiceRenderedTbl obj	=	(EpisodeServiceRenderedTbl)salesList.get(i);%>
													<tr>
															<td align="center"><%=i+1%></td>
														<%	if(obj.getPatientDetailsTbl()!=null){%>
																<td><%=obj.getPatientDetailsTbl().getPatientId()%></td>
														<%	}else{%>
																<td></td>
														<%	}
															if(obj.getEpisodeDetailsTbl()!=null){%>
																<td><%=obj.getEpisodeDetailsTbl().getEpisodeId()%></td>
														<%	}else{%>
																<td></td>
														<%	}
															if(obj.getBedName()!=null){%>
																<td><%=obj.getBedName()%></td>
														<%	}else{%>
																<td></td>
														<%	}
															if(obj.getNursingStationName()!=null){%>
																<td><%=obj.getNursingStationName()%></td>
														<%	}else{%>
																<td></td>
														<%	}
															if(obj.getMsMatServiceHeaderSpTblByProcedureId()!=null){%>
																<td><%=obj.getMsMatServiceHeaderSpTblByProcedureId().getMaterialDesc()%></td>
														<%	}else{%>
																<td></td>
														<%	}
															if(obj.getMsMatServiceHeaderSpTbl()!=null){%>
																<td><%=obj.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()%></td>
														<%	}else{%>
																<td></td>
														<%	}
															if(obj.getMsMatServiceHeaderSpTbl()!=null){%>
																<td><%=obj.getMsMatServiceHeaderSpTbl().getMaterialDesc()%></td>
														<%	}else{%>
																<td></td>
														<%	}
															if(obj.getMasterStoreTbl()!=null){%>
																<td><%=obj.getMasterStoreTbl().getStoreDesc()%></td>
														<%	}else{%>
																<td></td>
														<%	}
															if(obj.getQuantity()!=null){%>
																<td><%=obj.getQuantity()%></td>
														<%	}else{%>
																<td></td>
														<%	}
															if(obj.getReturnQty()!=null){%>
																<td><%=obj.getReturnQty()%></td>
														<%	}else{%>
																<td></td>
														<%	}
															if(obj.getServicePrice()!=null){%>
																<td><%=obj.getServicePrice()%></td>
														<%	}else{%>
																<td></td>
														<%	}
															if(obj.getServicePrice()!=null && obj.getQuantity()!=null){%>
																<td><%=Math.round(obj.getServicePrice()*obj.getQuantity()*100.00)/100.00%></td>
														<%	}else{%>
																<td></td>
														<%	}
															if(obj.getGeneratedTime()!=null){%>
																<td><%=sdf.format(obj.getGeneratedTime())%></td>
														<%	}else{%>
																<td></td>
														<%	}	
															if(obj.getGeneratedBy()!=null){%>
																<td><%=obj.getGeneratedBy()%></td>
														<%	}else{%>
																<td></td>
														<%	}	%>
														
													</tr>
											  <%}%>
												<tfoot>
													<tr>
														<td></td>
														<td></td>
														<td></td>
														<td></td>
														<td></td>
														<td></td>
														<td></td>
														<td></td>
														<td></td>
														<td><b>Total</b></td>
														<td id="totalQuant" style="font-weight:bold;" align="left"></td>
														<td></td>
														<td id="totalNP" style="font-weight:bold;" align="right"></td>
														<td></td>
														<td></td>
													</tr>
												</tfoot>
												
									<%		}%>
									</tbody>
								</table>
								
							</div>
							<!--  END OF Sale Search TAB    --><!--  BEGIN OF Patient Consumption  -->
							<div class="tab-page" id="api-page">
								<h2 id="tab2" class="tab">Patient Consumptions</h2>
								<script type="text/javascript">
									tabPane.addTabPage( document.getElementById( "api-page" ) );
								</script>
								<script>
									function addRowToConsumptionTableFromAjax(target){
										var temp1	=	"false";
										var fdate1	=	document.getElementById('frmDateCon').value;
										var patId	=	document.getElementById('consumptionPatId').value;
										var tdate1	=	document.getElementById('toDateCon').value;
										var toDate1	=	new Date();
										var fromDate1	=	new Date();
										if(document.getElementById('frmDateCon').value=="" && document.getElementById('toDateCon').value=="" && document.getElementById('fromStore2').value=="" && patId=="" && document.getElementById('material2').value=="" ){
											jQuery.blockUI({ 
												theme:     true, 
												title:    'General Order Search', 
												message:  'Please Select Patient ID or Store OR From Date', 
												timeout:   2000 
											});
											$('#consumptionTbl_wrapper').empty();
											return false;
										}else{
											if(fdate1!='' && tdate1==""){
												jQuery.blockUI({ 
													theme:     true, 
													title:    'General Order Search', 
													message:  'Please Provide To Date', 
													timeout:   2000 
												});
												temp1	=	"true";
												$('#consumptionTbl_wrapper').empty();
												return false;
											}
											if(fdate1!='' && tdate1!=''){
												var frmArr1 = fdate1.split("/");
												fromDate1.setFullYear(frmArr1[2],frmArr1[1]-1,frmArr1[0]);
												var toArr1 = tdate1.split("/");
												toDate1.setFullYear(toArr1[2],toArr1[1]-1,toArr1[0]);
												if(toDate1.getTime() < fromDate1.getTime()){
													jQuery.blockUI({ 
														theme:     true, 
														title:    'General Order Search', 
														message:  'To Date Should Be Greater Than From Date', 
														timeout:   2000 
													});
													temp1	=	"true";
													$('#consumptionTbl_wrapper').empty();
													return false;
												}
											}
											if(temp1!="true"){
												document.searchForm.tabName.value	='PatientConsumptions';
												document.searchForm.dispatch.value	=	target;
											}
										}	
									}
									var patstr;
									function getPatConsumptionData(user){
										patstr = 'Patient Consumption general order';
										
										$("#patpdf").click(function()
										{
											generatePDF(true,patstr+' ','From : '+document.getElementById('frmDateCon').value +'  To : '+document.getElementById('toDateCon').value,'#patconsumptionTbl',user);
										});
										$("#patconsumptionTbl").dataTable( {
													"oTableTools": {
														"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
														"aButtons": [
															//"copy",
															//"csv",
															"xls",
															{
																"sExtends": "pdf",
																"sPdfOrientation": "landscape",
																"sPdfMessage": "Consumption List"
															},
															//"print"
														]
													},
													"sDom": 'W T<"clear">lfrtip',
													"bJQueryUI": true,
													"sPaginationType": "full_numbers",
													"aoColumns": [	{  "sName": "sNo" },
																	{  "sName": "patId" },
																	{  "sName": "materialId" },
																	{  "sName": "materialDesc" },
																	{  "sName": "procedureName"},
																	{ "sName": "FromStore"},
																	{ "sName": "orderedQty"},
																	{ "sName":  "returnQty"},
																	{ "sName": "orderedDate",bSortable:false},
																	{ "sName": "orderedBy"}
																]
										});
									}
									
									$(function() {
										$('#frmDateCon').datepicker({ 
											maxDate: new Date,
											dateFormat: 'dd/mm/yy',
											changeMonth: true,
											changeYear: true,
											yearRange: "-100:+0"
									   });
									   $('#toDateCon').datepicker({ 
											maxDate: new Date,
											dateFormat: 'dd/mm/yy',
											changeMonth: true,
											changeYear: true,
											yearRange: "-100:+0"
									   });
								   });
								    $(function() {
										var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
										previousValue = "";
										$( "#consumptionPatId" ).autocomplete({
											minLength: 3,
											source: "ajaxAction.do?dispatch=searchPatient",
											open: function(event, ui) {
												$(this).autocomplete("widget").css({
													"width": 600
												});					
												},
											select: function( event, ui ) {
												$(" #consumptionPatId ").val( ui.item.id );
												document.getElementById("consumptionPatId").readOnly=true;
												return false;
											},
											change: function( event, ui ) {
												if(ui.item==null){
													document.getElementById("consumptionPatId").value='';
													return false;
												}
											}
										}).keyup(function() {
											var isValid = false;
											for (i in validOptions) {
												if (validOptions[i]==(this.value.slice(-1))) {
													isValid = true;
												}
											}
											if (isValid) {
												this.value = previousValue
											} else {
												previousValue = this.value;
											}
										}).data( "uiAutocomplete" )._renderItem = function( ul, item ) {
											return $( "<li>" )
											.append( "<a>" + item.id + "-" + item.name + "-" + item.gender+ "-" + item.age+"-" + item.mobile+"</a>" )
											.appendTo( ul );
										};	
									});
																	
									$(function() {
										var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
										previousValue = "";
										$( "#material2" ).autocomplete({
											minLength: 3,
											source: "ajaxAction.do?dispatch=searchIndentGeneralOrderMaterials",
											open: function(event, ui) {
												$(this).autocomplete("widget").css({
													"width": 600
												});					
												},
											select: function( event, ui ) {
												$(" #material2 ").val( ui.item.id );
												$(" #materialName ").val( ui.item.name );
												document.getElementById("material2").readOnly=true;
												return false;
											},
											change: function( event, ui ) {
												if(ui.item==null){
													document.getElementById("material2").value='';
													return false;
												}
											}
										}).keyup(function() {
											var isValid = false;
											for (i in validOptions) {
												if (validOptions[i]==(this.value.slice(-1))) {
													isValid = true;
												}
											}
											if (isValid) {
												this.value = previousValue
											} else {
												previousValue = this.value;
											}
										}).data( "uiAutocomplete" )._renderItem = function( ul, item ) {
											return $( "<li>" )
											.append( "<a>" + item.id + "-" + item.name +"</a>" )
											.appendTo( ul );
											
										};	
									});
								</script>
								<table width="100%" border="0">
									<tr>
										<td width="100%">
											<table width="100%">
												<tr id="conspatId">
													<td width="50%" align="right">Patient ID </td>
													<td>
														<input type="text" id="consumptionPatId" name="consumptionPatId" class="input_field_medium" />
														<input type="button" id="consumptionPatClear" name="consumptionPatClear" value="Clear" onclick="resetServiceValues()"/>
													</td>
												</tr>
												<tr>
													<td width="50%" align="right"> From Store</td>
													<td>
													<select name="fromStore2" id="fromStore2" class="input_field_mdropdown">
															<option value="">Select</option>
														<% try {	    
												Hashtable ht		= 	util.getStoreList();
												ArrayList listOfIds =	(ArrayList) ht.get("Ids");
												Integer id			=	0;
												int locId1 = 	0;
                                                int storeId			=	0;
												String desc			=	"";
												 if(userr.getMasterLocationTbl() != null) {
											locId1			=	userr.getMasterLocationTbl().getLocationId();
											ht			=	util.getStroesByLocation(locId1);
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
										} catch (Exception e) {
											e.printStackTrace();
										} 	%>
														</select>
													</td>
												</tr>
												<tr>
													<td width="50%" align="right">Materials </td>
													<td>
														<input type="text" id="material2" name="material2" class="input_field_medium" />
														<input type="button" id="matClear2" name="matClear2" value="Clear" onclick="resetServiceValues2()"/>
														<input type="button" name="PDF" id="patpdf" value="PDF to Print" align="right" style="text-align: right;float:right;"/>
													<input id="exportToExcel" name="exportToExcel" value="Excel" style="text-align: right;float:right;" onclick="exportToExcelFun1()" align="right" type="button">
													</td>
												</tr>
												<tr>
													<td width="50%" align="right">Date [From - To]</td>
													<td>
														<input  class="input_field_medium validate[custom[custdate],past[now]] text-input datepicker" type="text" id="frmDateCon" name="frmDateCon" / > - 
														<input  class="input_field_medium validate[custom[custdate],future[#frmDateCon]] text-input datepicker" type="text" id="toDateCon" name="toDateCon"  / >  
														<input type="submit" name="addCon" value="Search" onclick=" return addRowToConsumptionTableFromAjax('searchMaterialForConsumption');"/>
													</td>
												</tr>
											</table>
										</td>
									</tr>
								<!-- <tr>
										<td width="50%" align="right">
											<input type="checkbox" name="check2" value="check2" />Returns
										</td>
									</tr>-->
								</table>
								<table id="patconsumptionTbl" class="display" width="100%" style="display:none">
									<thead>
										<tr>
											<th>S.No</th>
											<th>Patient ID</th>
											<th>Material ID</th>
											<th>Material Description</th>
											<th>Procedure Description</th>
											<th>From Store</th>
											<th>Ordered Quantity</th>
											<th>Return Quantity</th>
											<th>Ordered Date</th>
											<th>Ordered By</th>
										</tr>
									</thead>
									<tbody>
										<% 	if(list!=null && list.size()>0){ 
												for(int i = 0; i < list.size(); i++){
													GeneralOrderConsumptionTbl obj	=	(GeneralOrderConsumptionTbl)list.get(i);
													if(obj.getPatientDetailsTbl()!=null && obj.getPatientDetailsTbl().getPatientId()!=null){%>
														<tr>
															<td align="center"><%=i+1%></td>
															<td><%=obj.getPatientDetailsTbl().getPatientId()%></td>
														<%	if(obj.getMsMatServiceHeaderSpTblByMaterialServiceSpId().getMaterialServiceSpId()!=null){%>
																<td><%=obj.getMsMatServiceHeaderSpTblByMaterialServiceSpId().getMaterialServiceSpId()%></td>
														<%	}else{%>
																<td></td>
														<%	}
															if(obj.getMsMatServiceHeaderSpTblByMaterialServiceSpId().getMaterialDesc()!=null){%>
																<td><%=obj.getMsMatServiceHeaderSpTblByMaterialServiceSpId().getMaterialDesc()%></td>
														<%	}else{%>
																<td></td>
														<%	}
															if(obj.getProcedureName()!=null){%>
																<td><%=obj.getProcedureName()%></td>
														<%	}else{%>
																<td></td>
														<%	}
															if(obj.getMasterStoreTbl().getStoreDesc()!=null){%>
																<td><%=obj.getMasterStoreTbl().getStoreDesc()%></td>
														<%	}else{%>
																<td></td>
														<%	}
															if(obj.getRequiredQty()!=null){%>
																<td><%=obj.getRequiredQty()%></td>
														<%	}else{%>
																<td></td>
														<%	}
															if(obj.getReturnQty()!=null){%>
																<td><%=obj.getReturnQty()%></td>
														<%	}else{%>
																<td></td>
														<%	}
															if(obj.getGeneratedDate()!=null){%>
																<td><%=sdf.format(obj.getGeneratedDate())%></td>
														<%	}else{%>
																<td></td>
														<%	}
															if(obj.getGeneratedBy()!=null){%>
																<td><%=obj.getGeneratedBy()%></td>
														<%	}else{%>
																<td></td>
														<%	}	%>
														
														</tr>
											  <%	}
											  }%>
												
									<%		}%>
									</tbody>
								</table>
							</div>
							<!--  END OF Patient Consumption TAB  --><!--  BEGIN OF Departmental Consumption  -->
							<div class="tab-page" id="third-page">
								<h2 id="tab3" class="tab">Departmental Consumptions</h2>
								<script type="text/javascript">
									tabPane.addTabPage( document.getElementById( "third-page" ) );
								</script>
								<script>
									$(function() {
										$('#frmDateDeptCon').datepicker({ 
											maxDate: new Date,
											dateFormat: 'dd/mm/yy',
											changeMonth: true,
											changeYear: true,
											yearRange: "-100:+0"
									   });
									   $('#toDateDeptCon').datepicker({ 
											maxDate: new Date,
											dateFormat: 'dd/mm/yy',
											changeMonth: true,
											changeYear: true,
											yearRange: "-100:+0"
									   });
								   });
								
									function addRowToConsumptionTableFromAjax1(target){
										var temp1	=	"false";
										var fdate1	=	document.getElementById('frmDateDeptCon').value;
										var frmStore=	document.getElementById('fromStore3').value;
										var tdate1	=	document.getElementById('toDateDeptCon').value;
										var toDate1	=	new Date();
										var fromDate1	=	new Date();
										if(document.getElementById('frmDateDeptCon').value=="" && document.getElementById('fromStore3').value==""){
											jQuery.blockUI({ 
												theme:     true, 
												title:    'General Order Search', 
												message:  'Please Select FromStore or Store OR From Date', 
												timeout:   2000 
											});
											$('#consumptionTbl_wrapper').empty();
											return false;
										}else{
											if(fdate1!='' && tdate1==""){
												jQuery.blockUI({ 
													theme:     true, 
													title:    'General Order Search', 
													message:  'Please Provide To Date', 
													timeout:   2000 
												});
												temp1	=	"true";
												$('#consumptionTbl_wrapper').empty();
												return false;
											}
											if(fdate1!='' && tdate1!=''){
												var frmArr1 = fdate1.split("/");
												fromDate1.setFullYear(frmArr1[2],frmArr1[1]-1,frmArr1[0]);
												var toArr1 = tdate1.split("/");
												toDate1.setFullYear(toArr1[2],toArr1[1]-1,toArr1[0]);
												if(toDate1.getTime() < fromDate1.getTime()){
													jQuery.blockUI({ 
														theme:     true, 
														title:    'General Order Search', 
														message:  'To Date Should Be Greater Than From Date', 
														timeout:   2000 
													});
													temp1	=	"true";
													$('#consumptionTbl_wrapper').empty();
													return false;
												}
											}
											if(temp1!="true"){
												document.searchForm.tabName.value	='DepartmentalConsumptions';
												document.searchForm.dispatch.value	=	target;
											}
										}	
									}
									var deptStr;
									function getDeptConsumptionData(user){
										deptStr = 'Department Consumption general order';
										$("#deptPdf").click(function()
										{
											generatePDF(true,deptStr+' ','From : '+ document.getElementById('frmDateCon').value +'  To : '+document.getElementById('toDateCon').value,'#deptconsumptionTbl',user);
										});
										$("#deptconsumptionTbl").dataTable( {
													"oTableTools": {
														"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
														"aButtons": [
															//"copy",
															//"csv",
															"xls",
															{
																"sExtends": "pdf",
																"sPdfOrientation": "landscape",
																"sPdfMessage": "Departmental Consumption List"
															},
															//"print"
														]
													},
													"sDom": 'W T<"clear">lfrtip',
													"bJQueryUI": true,
													"sPaginationType": "full_numbers",
													"aoColumns": [	{  "sName": "sNo" },
																//	{  "sName": "patId",bVisible:false},
																	{  "sName": "materialId" },
																	{  "sName": "materialDesc" },
																	{ "sName": "fromStore"},
																	{ "sName":  "orderedQty"},
																	{ "sName": "returnQty"},
																	{ "sName": "orderedDate",bSortable:false},
																	{ "sName": "orderedBy"}
																]
										});
										
									}
									$(function() {
										var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
										previousValue = "";
										$( "#material3" ).autocomplete({
											minLength: 3,
											source: "ajaxAction.do?dispatch=searchIndentGeneralOrderMaterials",
											open: function(event, ui) {
												$(this).autocomplete("widget").css({
													"width": 600
												});					
												},
											select: function( event, ui ) {
												$(" #material3 ").val( ui.item.id );
												$(" #materialName ").val( ui.item.name );
												document.getElementById("material3").readOnly=true;
												return false;
											},
											change: function( event, ui ) {
												if(ui.item==null){
													document.getElementById("material3").value='';
													return false;
												}
											}
										}).keyup(function() {
											var isValid = false;
											for (i in validOptions) {
												if (validOptions[i]==(this.value.slice(-1))) {
													isValid = true;
												}
											}
											if (isValid) {
												this.value = previousValue
											} else {
												previousValue = this.value;
											}
										}).data( "uiAutocomplete" )._renderItem = function( ul, item ) {
											return $( "<li>" )
											.append( "<a>" + item.id + "-" + item.name +"</a>" )
											.appendTo( ul );
											
										};	
										
									});
								</script>
								<table width="100%" border="0">
									<tr>
										<td width="100%">
											<table width="100%">
												<tr>
													<td width="50%" align="right"> From Store</td>
													<td><select name="fromStore3" id="fromStore3" class="input_field_mdropdown">
															<option value="">Select</option>
														<% try {	    
												Hashtable ht		= 	util.getStoreList();
												ArrayList listOfIds =	(ArrayList) ht.get("Ids");
												Integer id			=	0;
												int locId1 = 	0;
                                                int storeId			=	0;
												String desc			=	"";
												 if(userr.getMasterLocationTbl() != null) {
											locId1			=	userr.getMasterLocationTbl().getLocationId();
											ht			=	util.getStroesByLocation(locId1);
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
										} catch (Exception e) {
											e.printStackTrace();
										} 	%>
														</select></td>
												</tr>
												<tr>
													<td width="50%" align="right">Materials </td>
													<td>
														<input type="text" id="material3" name="material3" class="input_field_medium" />
														<input type="button" id="matClear3" name="matClear3" value="Clear" onclick="resetServiceValues2()"/>
														<input type="button" name="PDF" id="deptPdf" value="PDF to Print" align="right" style="text-align: right;float:right;"/>
														<input id="exportToExcel" name="exportToExcel" value="Excel" style="text-align: right;float:right;" onclick="exportToExcelFun2()" align="right" type="button">
													</td>
												</tr>
												<tr>
													<td width="50%" align="right">Date [From - To]</td>
													<td>
														<input  class="input_field_medium validate[custom[custdate],past[now]] text-input datepicker" type="text" id="frmDateDeptCon" name="frmDateDeptCon" / > - 
														<input  class="input_field_medium validate[custom[custdate],future[#frmDateCon]] text-input datepicker" type="text" id="toDateDeptCon" name="toDateDeptCon"  / >  
														<input type="submit" name="addCon" value="Search" onclick=" return addRowToConsumptionTableFromAjax1('searchMaterialForConsumption');"/>
													</td>
												</tr>
											</table>
										</td>
									</tr>
								<!--<tr>
										<td width="50%" align="right">
											<input type="checkbox" name="check3" value="check3"/>Returns
										</td>
									</tr>-->
								</table>
								<table id="deptconsumptionTbl" class="display" width="100%" style="display:none">
									<thead>
										<tr>
											<th>S.No</th>
											<!-- <th>Patient ID</th> -->
											<th>Material ID</th>
											<th>Material Description</th>
											<th>From Store</th>
											<th>Ordered Quantity</th>
											<th>Returned Quantity</th>
											<th>Ordered Date</th>
											<th>Ordered By</th>
										</tr>
									</thead>
									<tbody>
									<% 		if(list!=null && list.size()>0){ 
												for(int i = 0; i < list.size(); i++){
													GeneralOrderConsumptionTbl obj	=	(GeneralOrderConsumptionTbl)list.get(i);
													if(obj.getPatientDetailsTbl()!=null && obj.getPatientDetailsTbl().getPatientId()!=null){
													
													}else{%>
														<tr>
															<td align="center"><%=i+1%></td>
															<!-- <td></td> -->
														<%	if(obj.getMsMatServiceHeaderSpTblByMaterialServiceSpId().getMaterialServiceSpId()!=null){%>
																<td><%=obj.getMsMatServiceHeaderSpTblByMaterialServiceSpId().getMaterialServiceSpId()%></td>
														<%	}else{%>
																<td></td>
														<%	}
															if(obj.getMsMatServiceHeaderSpTblByMaterialServiceSpId().getMaterialDesc()!=null){%>
																<td><%=obj.getMsMatServiceHeaderSpTblByMaterialServiceSpId().getMaterialDesc()%></td>
														<%	}else{%>
																<td></td>
														<%	}	
															if(obj.getMasterStoreTbl().getStoreDesc()!=null){%>
																<td><%=obj.getMasterStoreTbl().getStoreDesc()%></td>
														<%	}else{%>
																<td></td>
														<%	}
															if(obj.getRequiredQty()!=null){%>
																<td><%=obj.getRequiredQty()%></td>
														<%	}else{%>
																<td></td>
														<%	}
															if(obj.getReturnQty()!=null){%>
																<td><%=obj.getReturnQty()%></td>
														<%	}else{%>
																<td></td>
														<%	}
															if(obj.getGeneratedDate()!=null){%>
																<td><%=sdf.format(obj.getGeneratedDate())%></td>
														<%	}else{%>
																<td></td>
														<%	}
															if(obj.getGeneratedBy()!=null){%>
																<td><%=obj.getGeneratedBy()%></td>
														<%	}else{%>
																<td></td>
														<%	}	%>
														
														</tr>
													
												<%	}
												}%>
												
									<%		}%>
									</tbody>
								</table>
							</div>
							<!--  END OF Departmental Consumption TAB  -->
						</div>
					</div>
					<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>" value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
					<input type="hidden" id="dispatch" name="dispatch" />
					<input type="hidden" id="tabName" name="tabName" />
				</form>
			</div>
		</div>
	</body>
</html>	