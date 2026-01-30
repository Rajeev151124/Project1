<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.HashMap"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.bean.NurseActivityTbl"%>
<%@ page import="com.cgsl.neura.bean.PatientCareTbl"%>
<%@ page import="com.cgsl.neura.bean.NursingNotesTbl"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="org.hibernate.Session"%>
<%@page import="com.cgsl.neura.utility.Utility"%>
<%@page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@page import="com.cgsl.neura.bean.NurseIpInstructionTbl"%>
<%@ page import="java.util.Date"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%Utility util=Utility.getInstance();
	String userName			=	"";
    HttpSession userSession	=	request.getSession(false);
    if(userSession.getAttribute("LoginUser") != null) {
		userName			=	userSession.getAttribute("LoginUser").toString();
    }
	SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
	Date d = new Date();
	String currDate=sdf.format(d);
	%>

<!DOCTYPE html>
 <jsp:useBean id="nurseBean" class="com.cgsl.neura.bean.NursingNotesTbl" scope="page" />  
 
<html xmlns="http://www.w3.org/1999/xhtml">
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
		<title>..:: Neura - Nursing Notes ::..</title>
		<script type="text/javaScript" src="js/ajax.js"></script>
		
	<script>
		function set(target) {
			document.insertForm.dispatch.value=target;
		}
	
		$(document).ready(function() {		
			$("#insertForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
                  window.onload = function(){
                  document.getElementById('search').click();
                 }	
            $('#fromDate').datepicker({	dateFormat: 'dd/mm/yy'});
			$('#toDate').datepicker({ dateFormat: 'dd/mm/yy'});				 
	  });	
		window.onload = function() {
		<% 	if(request.getAttribute("status")!=null){
				String status=(String)request.getAttribute("status");%>
				jQuery.blockUI({ 
						theme:     true, 
						title:    'Nursing Notes', 
						message:  '<%=status%>', 
						timeout:   3000 
				});
		<%	}%>
		}
	
		
		function deleteRecordFromIPInstTable(index) {
			document.getElementById('ipInstDel' + index).onclick			=	"";
			$('<div></div>').appendTo('body')
				.html('<div><h6><br> Do you want to Delete?</h6></div>')
				.dialog({
					modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
					width: 'auto', resizable: false,
					buttons: {
						No: function () {
							$(this).dialog("close");
							document.getElementById('ipInstDel' + index).onclick			=	function(){deleteRecordFromIPInstTable(index)};
						},
						Yes: function () {
							var length  	= 	document.getElementById('ipinsttablelength').value;
							document.getElementById("tblIPInst").deleteRow(index);
							for(var i=index+1;i<=length;i++) {
								(function(i) {
									var j	=	i-1;
									document.getElementById('patientId'+i).id		=	'patientId'+ j;
									document.getElementById('patientId'+j).name	=	'patientId'+ j;
									document.getElementById('plannedCare'+i).id		=	'plannedCare' + j;
									document.getElementById('plannedCare'+j).name	=	'plannedCare' + j;
									document.getElementById('uom' + i).id				=	'uom' + j;
									document.getElementById('uom' + j).name			=	'uom' + j;
									document.getElementById('intraval' + i).id			=	'intraval' + j;
									document.getElementById('intraval' + j).name		=	'intraval' + j;
									document.getElementById('noOfEntries' + i).id		=	'noOfEntries' + j;
									document.getElementById('noOfEntries' + j).name		=	'noOfEntries' + j;
									document.getElementById('dateNtime' + i).id			=	'dateNtime' + j;
									document.getElementById('dateNtime' + j).name		=	'dateNtime' + j;
									document.getElementById('userName' + i).id		=	'userName' + j;
									document.getElementById('userName' + j).name	=	'userName' + j;
									document.getElementById('evaluation' + i).id		=	'evaluation' + j;
									document.getElementById('evaluation' + j).name	=	'evaluation' + j;
									document.getElementById('ipInstDel' + i).id			=	'ipInstDel' + j;
									document.getElementById('ipInstDel' + j).name		=	'ipInstDel' + j;
									document.getElementById('ipSno' + i).id				=	'ipSno' + j;
									document.getElementById('ipSno' + j).name			=	'ipSno' + j;
									document.getElementById('ipSno' + j).innerHTML 		=	j;
									document.getElementById('ipInstDel' + j).onclick	=	function(){deleteRecordFromIPInstTable(j)};
								}(i));
									
							}
							document.getElementById('ipinsttablelength').value			=	length-1;
							if(document.getElementById('ipinsttablelength').value == 0) {
								document.getElementById("tblIPInst").deleteRow(0);
							}
							$(this).remove();
						}
					},
					close: function (event, ui) {
						$(this).remove();
						if(document.getElementById('ipinsttablelength').value != 0){
							document.getElementById('ipInstDel' + index).onclick			=	function(){deleteRecordFromIPInstTable(index)};
						}
					}
				});
		}
		
		function getDueData() {
			var fromDate=document.getElementById("fromDate").value;
			var toDate=document.getElementById("toDate").value;
			var dueTable1 = $("#careDue").dataTable();
			dueTable1.fnDestroy();
			dueTable		=	$("#careDue").dataTable( {
												"bServerSide": true,
												"sAjaxSource": "nursingNotesAction.do?dispatch=opSearchCareDue&nursingCategoryAssgnId="+document.getElementById("nursingCategoryAssgnId").value+"&fromDate="+fromDate+"&toDate="+toDate+"",
												"bProcessing": true,
												"sPaginationType": "full_numbers",
												"bJQueryUI": true,
												"aoColumns": [	{  "sName": "id",bVisible:false },
																{  "sName": "patientId" },
																{ "sName": "first_name" },
																{ "sName": "episodeId"},
																{ "sName": "dueInst"},
																{ "sName": "UOM"},
																{ "sName": "itemName"},
																{ "sName": "instructions"},
																{ "sName": "roa"},
																{ "sName": "dosage"},
																{ "sName": "intervel"},
																{ "sName": "noOfEntry"},
																{ "sName": "instBy"},
																{ "sName": "instBy"},
																{ "sName": "date&Time"},
																{ "sName": "evaluation",bSortable:false}
															]
												
								} ).makeEditable({
										sUpdateURL: "nursingNotesAction.do?dispatch=dueSearchUpdateOp",
										fnOnEdited: function(status)
										{ 	
											getDoneData(); 
										},
										"aoColumns": [
											null,
											null,
											null,
											null,
											null,
											null,
											null,
											null,
											null,
											null,
											null,
											null,
											null,
											null,
											{
												tooltip: 'Double Click to enter the evaluation of patient',
												loadtext: 'loading...',
												type: 'textarea',
												onkeypress: function(){console.log("onkeypress on 177 line");
														if(event.keyCode == 34) {//double quotes
										                    event.keyCode = 0;
										                    return false;
									                    }
									                    if(event.keyCode == 39) {//single quotes
										                    event.keyCode = 0;
										                    return false;
									                    }
														if (event.keyCode === 60 || event.keyCode === 62) {//<,> symbols
														    event.keyCode = 0;
															return false;
									                    }
														if (event.keyCode === 92 ) {
														    event.keyCode = 0;
															return false;
									                    }
														if (event.keyCode === 96 ) {
														    event.keyCode = 0;
															return false;
									                    }
														if (event.keyCode === 124 ) {
														    event.keyCode = 0;
															return false;
									                    }
														if (event.keyCode === 126  ) {
														    event.keyCode = 0;
															return false;
									                    }
														if (event.keyCode === 47  ) {
														    event.keyCode = 0;
															return false;
									                    }
													},
												//onblur: 'cancel',
												//onsubmit: function(){console.log("onSubmit")},
												submit: 'Confirm',
												//cssclass: "required"
												
											}
											
										]
									});
			//setTimeout(getDueData, 240000); // schedule next refresh after 15sec
			
		}
		function dateFormat(date, format) {
					// Calculate date parts and replace instances in format string accordingly
					format = format.replace("DD", (date.getDate() < 10 ? '0' : '') + date.getDate()); // Pad with '0' if needed
					format = format.replace("MM", (date.getMonth() < 9 ? '0' : '') + (date.getMonth() + 1)); // Months are zero-based
					format = format.replace("YYYY", date.getFullYear());
					return format;
				}
		function getDoneData() {
			var fromDate=document.getElementById("fromDate").value;
			var toDate=document.getElementById("toDate").value;
			var dueTable1 = $("#careDone").dataTable();
			dueTable1.fnDestroy();
			dueTable		=	$("#careDone").dataTable( {
												"bServerSide": true,
												"sAjaxSource": "nursingNotesAction.do?dispatch=opSearchCareDone&nursingCategoryAssgnId="+document.getElementById("nursingCategoryAssgnId").value+"&fromDate="+fromDate+"&toDate="+toDate+"",
												"bProcessing": true,
												"sPaginationType": "full_numbers",
												"bJQueryUI": true,
												"aoColumns": [	
																{  "sName": "id" },
																{ "sName": "first_name" },
																{ "sName": "episodeId"},
																{ "sName": "nurseActId"},
																{ "sName": "doneInst"},
																{ "sName": "UOM"},
																{ "sName": "itemName"},
																{ "sName": "instructions"},
																{ "sName": "roa"},
																{ "sName": "dosage"},
																{ "sName": "intervel"},
																{ "sName": "noOfEntry"},
																{ "sName": "instBy"},
																{ "sName": "userName"},
																{ "sName": "date&Time",bSortable:false},
																{"sName" :"evaluation"},
																{"sName" :"evaluation"}
															 ]
							} );
		}
		$('#search').live('click', function (event) {
			var formStatus = $('#insertForm').validationEngine('validate');
						if(formStatus) {
						
			var nursingId = $('#nursingCategoryAssgnId').val();
			if(nursingId == 0 || nursingId==""|| nursingId=="null"){
				document.getElementById("visible").style.display = 'inline';
				getDueData();
				getDoneData();
			}else{
				document.getElementById("visible").style.display = 'inline';
				getDueData();
				getDoneData();
						}}
		});	
		/*function deleteRow1(){
			var rows = document.getElementById('tableTotalCount').value;
			document.getElementById("deletecount").value = 0;
			var tbl=document.getElementById("tblPatient");
			for(var i=1;i<=rows;i++){
				if(document.getElementById("checkBtn"+i)!=undefined){
					if(document.getElementById("checkBtn"+i).checked==true){
						var delRow =  document.getElementById("checkBtn"+i).value;
						var deleteCount = document.getElementById("deletecount").value;
						tbl.deleteRow(delRow-deleteCount);
						deleteCount = parseInt(deleteCount) + 1;
						document.getElementById("deletecount").value = deleteCount;
					}
				}
			}
			document.getElementById("buttonsTable").style.display="none";
		}*/
		$(function(){
			  var myTable=$('#careDue').dataTable();			  
			  $('myTable.dataTables_filter input')
				.unbind('keyup change')
				.bind('keyup change', function(e){
					if( /[!@#$%^&*()_='",]/.test($(this).val()) ) {						
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Nursing Notes', 
							message:  'Special symbols are not allowed', 
							timeout:   2000 
						});
						$(this).val("");
						return false;
					}else {
						myTable.fnFilter($(this).val());
					}
				});
			  


			  var myTable1=$('#careDone').dataTable();
			  $('myTable1.dataTables_filter input')
				.unbind('keyup change')
				.bind('keyup change', function(e){
					if( /[!@#$%^&*()_='",]/.test($(this).val()) ) {						
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Nursing Notes', 
							message:  'Special symbols are not allowed', 
							timeout:   2000 
						});
						$(this).val("");
						return false;
					}else {
						myTable1.fnFilter($(this).val());
					}
				});
			});
		
	</script>
	    <script language="javaScript" type="text/javaScript" src="js/validations.js"></script>
	</head> 
<body id="dt_example">
	<div id="content">
		<div id="wrapper">
			<div style="" id="titletxt">
				<h3>OP Instructions</h3>
			</div>
			<form id="insertForm" name="insertForm"action="opNursingNotesAction.do" method="post">
				<div id="container">
					<div id="demo_jui">
						<table width="100%">
							<tbody>
							
								<tr >
								<td align="left">From Date : -
				<input class="input_field_medium validate[required,custom[custdate]] text-input datepicker" type="text" id="fromDate" name="fromDate" value='<%=currDate%>'/>
									To Date : -
									<input  class="input_field_medium validate[required,custom[custdate],future[#fromDate]] text-input datepicker" type="text" id="toDate" name="toDate" value='<%=currDate%>'/>
									<input type="button" id="search" name="search" value="Search"/></td>
							
									<td align="left" >
										<select name="nursingCategoryAssgnId" id="nursingCategoryAssgnId" style="display:none">
											<option value="">Select</option>
											<% try{
												Hashtable ht= util.getNursingStationCategoryList();
												ArrayList listOfIds =(ArrayList)ht.get("Ids");
												int id=0; String desc="";int contId=0;
												//int id=0; int contId=0;
												if(listOfIds!=null){
													for(int i=0;i< listOfIds.size();i++){
														id = Integer.parseInt(listOfIds.get(i).toString());
														desc = ht.get(id).toString();%>
														<option value="<%=id%>">  <%=desc%></option>
										<% 			} 
												}
											}catch(Exception ex){}%>
										</select>&nbsp;
										<input type="button" id="search" style="display:none">
									</td>
								</tr>
							</tbody>
						</table>
						<div id="visible" style="display:none">
							<table width="100%">
								<tbody>
									<tr align="left">
										<td>
											<fieldset class="step">
												<legend>Care Due</legend>
											</fieldset>
										</td>
									</tr>
								</tbody>
							</table>
							<table id="careDue" class="display" width="100%">
								<thead>
									<tr>
										<th>Id</th>
										<th>Patient Id</th>
										<th>Patient Name</th>
										<th>Visit ID</th>
										<th>Due Inst.</th>
										<th>Description</th>
										<th>Item Name</th>
										<th>Instructions</th>
										<th>ROA</th>
										<th>Dosage</th>
										<th>Interval</th>
										<th>No.of Entries</th>
										<th>Instructed By</th>
										<th>Instructed Date</th>
										<th>Date & Time</th>
										<th>Evaluation<div style="color:#FF0000;display:inline">*</div></th>
										
									</tr>
								</thead>
								<tbody>
								</tbody>
							</table>
							<table width="100%">
								<tbody>
									<tr align="left">
										<td></td>
									</tr>
								</tbody>
							</table>
							<table width="100%">
								<tbody>
									<tr align="left">
										<td>
											<fieldset class="step">
												<legend>Care Done</legend>
											</fieldset>
										</td>
									</tr>
								</tbody>
							</table>
							<table id="careDone" class="display" width="100%">
								<thead>
									<tr>
										<th>Patient Id</th>
										<th>Patient Name</th>
										<th>Visit ID</th>
										<th>Nurse Activity ID</th>
										<th>Done Inst.</th>
										<th>Description</th>
										<th>Item Name</th>
										<th>Instructions</th>
										<th>ROA</th>
										<th>Dosage</th>
										<th>Interval</th>
										<th>No.of Entries</th>
										<th>Instructed By</th>
										<th>User Name</th>
										<th>Date & Time</th>
										<th>Evaluation</th>
										<th>Instructed Date</th>
									</tr>
								</thead>
								<tbody>
								</tbody>
							</table>
							<table width="100%">
								<tbody>
									<tr align="left">
										<td></td>
									</tr>
								</tbody>
							</table>
						</div>
						<table class="odd" id="tblPatient" border="1" width="100%">
							<input type="hidden" name="dispatch" id="dispatch" />
							<!--<input type="hidden" name="tablelength" id="tablelength" />  
							<input type="hidden" name="count" id="count" />  
							<input type="hidden" name="deletecount" id="deletecount" value="0"/> 
							<input type="hidden" name="tableTotalCount" id="tableTotalCount" value="0"/> -->
							<input type="hidden" name="userName" id="userName" value="<%=userName%>"/> 
						</table>
						<!--
						<table class="odd" id="buttonsTable"  width="100%" style="display:none">
							<tr>
								<td align="left" colspan="2">
									<input name="save" type="button" id="save" value="Confirm"/>
									<input type="button" name="delete" id="delete" value="Delete" onclick="deleteRow1()"/>  
								</td>
							</tr>
						</table>-->	
					</div>
				</div>
			</form>
		</div>
	</div>
</body>