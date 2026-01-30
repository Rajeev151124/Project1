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
<%@ page import="com.cgsl.neura.bean.MasterLocationTbl"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="org.hibernate.Session"%>
<%@page import="com.cgsl.neura.utility.Utility"%>
<%@page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@page import="com.cgsl.neura.bean.NurseIpInstructionTbl"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="java.util.Date"%>

<%Utility util=Utility.getInstance();
HttpSession session1				=	request.getSession(false);
UserProfilesTbl user			=	(UserProfilesTbl)session1.getAttribute("LoginDetails");
MasterLocationTbl mlt =null;
				Integer locId=0;
				if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
				locId=user.getMasterLocationTbl().getLocationId();
				}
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
		$('#patientId').live('click', function (event) {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#patientId" ).autocomplete({
				minLength: 3,
				source: "ajaxAction.do?dispatch=getBookBedDetailsByNursingId&nursingCategoryAssgnId="+document.getElementById("nursingCategoryAssgnId").value,
				open: function(event, ui) {
				$(this).autocomplete("widget").css({
					"width": 500
				});					
				},
				select: function( event, ui ) {
					$(" #patientId ").val( ui.item.id );
					document.getElementById("patientId").readOnly=true;
					$(" #episodeId ").val( ui.item.episodeId );
					document.getElementById("episodeId").readOnly=true;
					return false;
				},
				change: function( event, ui ) {
					if(ui.item==null){
						document.getElementById("patientId").value='';
						document.getElementById("episodeId").value='';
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
				.append( "<a>" + item.id + "-" + item.name +"-"+item.nursingDesc+"-"+item.rateType+"-"+item.episodeId+"</a>" )
				.appendTo( ul );
				
			};	
		});
		
		var rowValue=0;
		$('#add').live('click', function (event) {
			var pId = $('#patientId').val();
			var plannCareId = $('#plannedCare').val();
			if(pId == 0 || pId==""|| pId=="null"){
			jQuery.blockUI({ 
							theme:     true, 
							title:    'Nursing Notes', 
							message:  'Please Select Patient Id', 
							timeout:   2000 
						});
			}else if(plannCareId == 0 || plannCareId==""|| plannCareId=="null"){
				jQuery.blockUI({ 
							theme:     true, 
							title:    'Nursing Notes', 
							message:  'Please Select Planned Care', 
							timeout:   2000 
						});
			}else{
				var flag="false";
				if(document.getElementById('plannedCare').value == ""){
					alert("Select IP Instruction to nurse");
					flag = "true";
				}
				if (document.getElementById('ipinsttablelength').value>=1) {
					
					var a=document.getElementById('ipinsttablelength').value;
					var b;
					for(b=1;b<=a;b++) {
						if( (document.getElementById('plannedCare'+b).value) == (document.getElementById('plannedCare').value) ) {
							alert('Record Already there, Update that Record');
							flag="true";
						}
					}
				}
				if (flag!="true") {
					var mlastRow=document.getElementById('tblIPInst').rows.length-1;
					var aRow1 = document.getElementById('txtRow1'+mlastRow);
					var tbl = document.getElementById('tblIPInst');
					var lastRow = tbl.rows.length;
					var iteration = lastRow;
					var row = tbl.insertRow(lastRow);
					if(lastRow ==0)
						$(row).addClass('hder');
					var flag="flase";
					if(mlastRow==-1) {
						var cell0 = row.insertCell(0);
						var textNode = document.createTextNode('S.No.');
						cell0.appendChild(textNode);
						
						var cell2 = row.insertCell(1);
						var textNode = document.createTextNode('Patient Id');
						cell2.className	=	"hder";
						cell2.appendChild(textNode);
					  
						var cell3 = row.insertCell(2);
						var textNode = document.createTextNode('Planned Care Inst.');
						cell3.className	=	"hder";
						cell3.appendChild(textNode);
					  
						var cell4 = row.insertCell(3);
						var textNode = document.createTextNode('UOM');
						cell4.className	=	"hder";
						cell4.appendChild(textNode);
					  
						var cell5 = row.insertCell(4);
						var textNode = document.createTextNode('Interval');
						cell5.className	=	"hder";
						cell5.appendChild(textNode);
					  
						var cell6 = row.insertCell(5);
						var textNode = document.createTextNode('No Of Entries');
						cell6.className	=	"hder";
						cell6.appendChild(textNode);
					  
						var cell7 = row.insertCell(6);
						var textNode = document.createTextNode('Date');
						cell7.className	=	"hder";
						cell7.appendChild(textNode);
						
						var cell8 = row.insertCell(7);
						var textNode = document.createTextNode('User Name');
						cell8.className	=	"hder";
						cell8.appendChild(textNode);
						
						var cell9 = row.insertCell(8);
						var sp = document.createElement("span");
						sp.className="mandatory";
						var sptxt = document.createTextNode("*");
						sp.appendChild(sptxt);
						var textNode = document.createTextNode('Evaluation');
						cell9.className	=	"hder";
						cell9.appendChild(textNode);
						cell9.appendChild(sp);
						
						var cell10 = row.insertCell(9);
						var textNode = document.createTextNode('Delete');
						cell10.appendChild(textNode);
						
						var iteration = 1;
						var row = tbl.insertRow(1);
						mlastRow=0;
					}
					document.getElementById('ipinsttablelength').value=iteration;
					if(mlastRow>=0) {
						// if there's no header row in the table, then iteration = lastRow + 1 
						// create a new cell  --0 or Index
						var cell0 = row.insertCell(0);
						var el0=document.createElement("div");
						el0.id="ipSno"+iteration;
						el0.name="ipSno"+iteration;
						var textNode = document.createTextNode(iteration);
						el0.appendChild(textNode);
						cell0.appendChild(el0);
						
						// create a new cell  --2
						var cell2 = row.insertCell(1);
						var patientId = document.getElementById('patientId').value;
						var el2d=document.createElement("div");
						var el2 = document.createTextNode(patientId);
						el2d.name = 'patientId'+iteration;
						el2d.id = 'patientId'+iteration;
						el2d.appendChild(el2);
						cell2.appendChild(el2d); 
						//var el2h = document.createElement('input');
						//el2h.type = 'hidden';
						//el2h.name = 'hpatientId';
						//el2h.id = 'hpatientId';
						//el2h.setAttribute('value',document.getElementById('patientId').value);
						//cell2.appendChild(el2h); 
						
						var obj 		= 	document.getElementById('plannedCare');
						for(var i=0;i< obj.options.length;i++) {
							if(obj.options[i].selected) {
								var planedCare 	= 	obj.options[i].text;
							}
						}
						// create a new cell   --3
						var cell3 = row.insertCell(2);
						var el3 		=	document.createTextNode(planedCare);
						cell3.appendChild(el3); 
						var el3h = document.createElement('input');
						el3h.type = 'hidden';
						el3h.name = 'plannedCare' + iteration;
						el3h.id = 'plannedCare' + iteration;
						el3h.setAttribute('value',document.getElementById('plannedCare').value);
						cell3.appendChild(el3h);
						
						// create a new cell   --4
						var cell4 = row.insertCell(3);
						var el4=document.createElement('SELECT');
						el4.name = 'uom' + iteration;
						el4.id = 'uom' + iteration;
						//var objOption = document.createElement('option') ;  
						//objOption.text="Select..."; 
						//objOption.value="";
						//el4.options.add(objOption) 
						var objOption1 = document.createElement('option') ;  
						objOption1.text="Days"; 
						objOption1.value="1007";
						el4.options.add(objOption1) 
						cell4.appendChild(el4);
						
						// create a new cell   --5
						var cell5 = row.insertCell(4);
						var el5=document.createElement('SELECT');
						el5.name = 'intraval' + iteration;
						el5.id = 'intraval' + iteration;
						var objOption = document.createElement('option') ;  
						objOption.text="1"; 
						objOption.value="1";
						el5.options.add(objOption) 
						cell5.appendChild(el5); 
						
						// create a new cell   --6
						var cell6 = row.insertCell(5);
						var el6=document.createElement('SELECT');
						el6.name = 'noOfEntries' + iteration;
						el6.id = 'noOfEntries' + iteration;
						var objOption = document.createElement('option') ;  
						objOption.text="1"; 
						objOption.value="1";
						el6.options.add(objOption) 
						cell6.appendChild(el6);
						
						// create a new cell   --7
						var cell7 = row.insertCell(6);
						var el7 = document.createElement('input');
						el7.type = 'text';
						el7.name = 'dateNtime' + iteration;
						el7.id = 'dateNtime' + iteration;
						el7.size = 15;
						el7.readOnly = true;
						el7.onblur=function(){checkDate(el7.name); }
						var stamp = new Date();
						el7.setAttribute('value', ((stamp.getDate() < 10 ? '0' : '') + stamp.getDate())+"/"+((stamp.getMonth() < 9 ? '0' : '') + (stamp.getMonth() + 1))+"/"+(stamp.getFullYear())+" "+stamp.getHours()+":"+((stamp.getMinutes() < 10 ? '0' : '') + stamp.getMinutes()) );
						cell7.appendChild(el7);
						el7.onkeypress=function(){
							return validateDateField(event);
						} 
						el7.maxlength = 15;
						//   el7.disabled = true;
						
						// create a new cell  --8
						var cell8 = row.insertCell(7);
						userName = document.getElementById('userName').value;
						var el8 		=	document.createTextNode(userName);
						cell8.appendChild(el8); 
						var el8h = document.createElement('input');
						el8h.type = 'hidden';
						el8h.name = 'userName' + iteration;
						el8h.id = 'userName' + iteration;
						el8h.value=document.getElementById('userName').value;
						cell8.appendChild(el8h);
						
						// create a new cell  --9
						var cell9 = row.insertCell(8);
						var el9 = document.createElement('textarea');
						el9.name = 'evaluation' + iteration;
						el9.id = 'evaluation' + iteration;
						el9.className='input_field_color validate[required]';
						//el9.setAttribute('class','input_field_color validate[required]');
						//el9.className	=	"input_field_small validate[required]";
						el9.style.width ='178px';
						el9.style.height= '27px';
						el9.style.overflow="auto";
						el9.cols= 8;
						el9.style.overflow="auto";
						cell9.appendChild(el9); 
						
						//create new cell for delete
						var cell10 = row.insertCell(9);
						var el10 = document.createElement('img');
						el10.name = 'ipInstDel' + iteration;
						el10.id = 'ipInstDel' + iteration;
						el10.src="images/delete.png";
						el10.onclick = function(){deleteRecordFromIPInstTable(iteration)};
						cell10.appendChild(el10);
						$("select[name='plannedCare'] option[value='']").attr("selected", true);
					}
				}
				$("#insertForm").validationEngine();
			}
		});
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
			var fromDate  =	document.getElementById('fromDate').value;
			var toDate  = document.getElementById('toDate').value;
			var dueTable1 = $("#careDue").dataTable();
			dueTable1.fnDestroy();
			dueTable		=	$("#careDue").dataTable( {
												"bServerSide": true,
												"sAjaxSource": "nursingNotesAction.do?dispatch=searchCareDue&nursingCategoryAssgnId="+document.getElementById("nursingCategoryAssgnId").value+"&fromDate="+fromDate+"&toDate="+toDate,
												"bProcessing": true,
												"sPaginationType": "full_numbers",
												"bJQueryUI": true,
												"aoColumns": [	{  "sName": "id",bVisible:false },
																{  "sName": "patientId" },
																{ "sName": "first_name" },
																{ "sName": "episodeId"},
																{ "sName": "dueInst"},
																{ "sName": "UOM",bSortable:false},
																{ "sName": "itemName"},
																{ "sName": "instructions"},
																{ "sName": "roa"},
																{ "sName": "dosage"},
																{ "sName": "intervel"},
																{ "sName": "noOfEntry"},
																{ "sName": "instBy"},
																{ "sName": "instBy"},
																{ "sName": "date&Time",bSortable:false},
																{ "sName": "evaluation",bSortable:false}
															]
												
								} ).makeEditable({
										sUpdateURL: "nursingNotesAction.do?dispatch=dueSearchUpdate",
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
												//onblur: 'cancel',
												//onsubmit: function(){console.log("onSubmit")},
												submit: 'Confirm',
												//cssclass: "required"
												
											}
											
										]
									});
			//setTimeout(getDueData, 240000); // schedule next refresh after 15sec
			
		}
		function getDoneData() {
			var fromDate  =	document.getElementById('fromDate').value;
			var toDate  = document.getElementById('toDate').value;
			var dueTable1 = $("#careDone").dataTable();
			dueTable1.fnDestroy();
			dueTable		=	$("#careDone").dataTable( {
												"bServerSide": true,
												"sAjaxSource": "nursingNotesAction.do?dispatch=searchCareDone&nursingCategoryAssgnId="+document.getElementById("nursingCategoryAssgnId").value+"&fromDate="+fromDate+"&toDate="+toDate,
												"bProcessing": true,
												"sPaginationType": "full_numbers",
												"bJQueryUI": true,
												"aoColumns": [	
																{  "sName": "id" },
																{ "sName": "first_name" },
																{ "sName": "episodeId"},
																{ "sName": "nurseActId"},
																{ "sName": "doneInst"},
																{ "sName": "UOM",bSortable:false},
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
				jQuery.blockUI({ 
							theme:     true, 
							title:    'Nursing Notes', 
							message:  'Please Select Nursing Station', 
							timeout:   2000 
						});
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
		function resetServiceValues(){
			document.getElementById("patientId").value='';
			document.getElementById("patientId").readOnly=false;
		}
		$('#save').live('click', function (event) {
			
			var flag = $("#insertForm").validationEngine('validate');								
			if(flag){
				var jqxhr = $.post("nursingNotesAction.do?dispatch=saveCareGiven",$("#insertForm" ).serialize(),{type: "data",success: function (data){} })
				.done(function(responseText) { 
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Nursing Notes', 
						message:  responseText, 
						timeout:   3000 
					});	
					document.getElementById("visible").style.display = 'inline';
					getDueData();
					getDoneData();
					$('#tblIPInst').empty();
					$("#ipinsttablelength").val("");
					$('#patientId').val("");
					$('#plannedCare').val("");
					document.getElementById("patientId").readOnly = false;
					//$('#insertForm')[0].reset();
				})
			}
			
		});	
		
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
				<h3>IP Instructions</h3>
			</div>
			<form id="insertForm" name="insertForm"action="nursingNotesAction.do" method="post">
				<div id="container">
					<div id="demo_jui">
						<table width="100%">
							<tbody>
							<tr>
								<td >From Date : -
				<input class="input_field_medium validate[custom[custdate]] text-input datepicker" type="text" id="fromDate" name="fromDate" value='<%=currDate%>' />
									To Date : -
									<input  class="input_field_medium validate[custom[custdate],future[#fromDate]] text-input datepicker" type="text" id="toDate" name="toDate" value='<%=currDate%>' />
									
								
									Nursing Station<span class="mandatory">*</span>
									
										<select name="nursingCategoryAssgnId" id="nursingCategoryAssgnId" class="input_field_mdropdown validate[required]" >
											<option value="">Select</option>
											<% try{
												Hashtable ht= util.getNursingStationCategoryListForEvalu(locId);
												ArrayList listOfIds =(ArrayList)ht.get("Ids");
												int id=0; String desc="";int contId=0;
												//int id=0; int contId=0;
												if(listOfIds!=null){
													for(int i=0;i< listOfIds.size();i++){
														id = Integer.parseInt(listOfIds.get(i).toString());
														desc = ht.get(id).toString();%>
														<option value="<%=id%>"><%=desc%></option>
										<% 			} 
												}
											}catch(Exception ex){}%>
										</select>&nbsp;
										<input type="button" id="search" name="search" value="Search">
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
						<!--  	<table width="100%">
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
												<legend>Planned Care</legend>
											</fieldset>
										</td>
									</tr>
								</tbody>
							</table>
							<table id="careGiven" class="display" width="100%">
								<TR>
									<td align = "right">Patient Id<span class="mandatory">*</span></td>
									<td><input type="text" id="patientId" name="patientId" class="input_field_medium validate[required]"/>
										<input type="button" id="patClear" name="patClear" value="Clear" onclick="resetServiceValues()"/>
										<input type="hidden" id="episodeId" name="episodeId" />
									</td>
									<TD>Planned Care Inst.&nbsp;
									 <select id="plannedCare" name="plannedCare">
										<option value="">Select...</option>
									<%-- <% 	try{
											Hashtable ht= util.getCareTypes();
											ArrayList listOfIds =(ArrayList)ht.get("Ids");
											int id=0; String desc="";
											for(int i=0;i<listOfIds.size();i++){
												id = Integer.parseInt(listOfIds.get(i).toString());
												desc = ht.get(id).toString();  %>
												<option  value="<%=id%>"> <%=desc%></option>
									 <% 	}
										}catch(Exception ex){} %> --%>
										</select>
										<input type="button" id="add" name="add" value="Add">
									</TD>
									
								</TR>
							</table>
							 
							<table class="odd" id="tblIPInst" border="0" width="100%">
								  
							</table>
							<input type="hidden" name="ipinsttablelength" id="ipinsttablelength" />
							<table>	
								<tr>
									<td align="right"> 
										<input type="button" name="save" id="save" value="Confirm" />  
									</td>
								</tr>
							</table>-->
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