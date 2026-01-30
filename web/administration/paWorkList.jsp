<%@ page import="java.util.Date"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%! @SuppressWarnings("rawtypes") %>
<% Utility util = Utility.getInstance(); %>
	<head>
		<script type="text/javascript" src="js/ajax.js"></script>
		<script language="javascript" type="text/javascript" src="js/episodeajax.js"></script>
		<script type="text/javascript">
			$(function() {
				
				$( "#dialog-form" ).dialog({
					autoOpen: false,
					height: 180,
					width: 350,
					modal: true,
					buttons: {
						Cancel: function() {
							$( this ).dialog( "close" );
						},
						"Reassign": function() {
							console.log($("#ccName").val());
							var docId=$("#ccName").val();
							//alert(docId);
							
							      

							       
									if(docId!=""){
										var tat	=$("#tatId").val()
										var jqxhr = $.post("praWorkListAction.do?dispatch=reassignPractionar", {type: "data", id:tat,value:docId,success: function (data){} })
													.done(function(responseText) {
														if(responseText == "success") {
															grid_refresh();
														} 
													})
									$(this).dialog("close")}else{
										  $('#ccName').css('border', '2px solid red');

        // Show an alert
        alert("Please select a doctor before proceeding.");
									};
						}
					},
					close: function() {
						$(this).dialog("close");
					}
				});
			});
			
			function reassignPract(tatId,deptId,empId,medDiscpId){
				console.log("deptid----"+deptId+"---empId----"+empId+"----medicalDisciplineId----"+medDiscpId);
				$('#dialog-form').empty();
				var hElement = document.createElement("h3");
					hElement.innerHTML ="Doctor Reassignment";
				var divTag1 = document.createElement("div");
					divTag1.className = 'formContainer';
				var ccLabel = document.createElement("div");
					ccLabel.className = 'label';
					ccLabel.innerHTML = "Doctor Name";
				var divTag2 = document.createElement("div");
					divTag2.className = 'formContainer';
				var ccElement = document.createElement("select");
					ccElement.setAttribute("name", "ccName");
					ccElement.setAttribute("id", "ccName");
					ccElement.setAttribute("onfocus","getDoctorListByDeptAndMedicine(this.id,'"+deptId+"','"+empId+"','"+medDiscpId+"')");
					ccElement.setAttribute("onchange","getDoctorAvailCheck(this.value)");
				var ccHidElement = document.createElement("input");
					ccHidElement.setAttribute("type", "hidden");
					ccHidElement.setAttribute("name", "tatId");
					ccHidElement.setAttribute("id", "tatId");
					ccHidElement.setAttribute("value", tatId);	
				var ccOption = document.createElement("option");
					ccOption.setAttribute("value", "");
					//ccElement.setAttribute("id", "ccName");
				ccElement.appendChild(ccOption);	
				var formEl = document.createElement("form");
					formEl.setAttribute("name","saveForm");
					formEl.setAttribute("id","saveForm");
					formEl.setAttribute("method","POST");
				ccLabel.appendChild(ccElement);
				ccLabel.appendChild(ccHidElement);
				divTag1.appendChild(ccLabel);
				formEl.appendChild(divTag1);
				formEl.appendChild(divTag2);
				$('#dialog-form').append(formEl);
				//$("select[name='ccName'] option[value='"+empId+"']").attr("disabled", true);
				$( "#dialog-form" ).dialog( "open" );
			 }
			function getDoctorAvailCheck(empId){
				/*var jqxhr = $.post("ajaxAction.do?dispatch=doctorStatuswithdate&empId="+empId,{type: "data",success: function (data) {	}	})
				.done(function(responseText) { 
					if(responseText=="A"){
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Doctor availability', 
							message:  "Doctor is on Leave", 
							timeout:   3000 
						});
						document.getElementById("ccName").value	=	"";
					}
				})*/
			}
			function getDoctorListByDeptAndMedicine(ccName,deptId,empId,medDecId) {
				fieldName 			= 	ccName;
				xmlHttp				=	GetXmlHttpObject();
				if (xmlHttp == null) {
					alert ("Your browser does not support AJAX!");
					return;
				} else {
					var url        	=   "ajaxAction.do?dispatch=getDeptwiseoctorListByMedicalDescipline&depId="+deptId+"&empId="+empId+"&medDiscpId="+medDecId+"";
					xmlHttp.onreadystatechange	=	stateChangedCC;
					xmlHttp.open("GET",url,true);
					xmlHttp.send(null);
					jQuery.blockUI({ css: { border: 'none',
											padding: '10px',
											backgroundColor: '#000',
											'-webkit-border-radius': '10px',
											'-moz-border-radius': '10px',
											opacity: .5,
											color: '#fff'
										} });
				}
			}

			function grid_refresh() {
				var deptId=document.getElementById('deptIdAttending').value;
				var docId=document.getElementById('consultingDoctorAttending').value;
				var patId = document.getElementById('patientId').value;
				var medicalDisciplineId=document.getElementById('medicalDiscipline').value;
				document.getElementById('legendId').style.display='table';
				document.getElementById('patient').style.display='table';
				var oTable1 = $("#patient").dataTable();
				oTable1.fnDestroy();
				oTable		=	$("#patient").dataTable( {
									"bServerSide": true,
									 
									"sAjaxSource": "paWorkListAction.do?dispatch=paSearch&deptId="+deptId+"&docId="+docId+"&medicalDisciplineId="+medicalDisciplineId+"&patId="+patId+"",
									"bProcessing": true,
									"sPaginationType": "full_numbers",
									"aLengthMenu": [ [10,25, 50, 100,-1], [10,25, 50, 100, "ALL"]],
									"bJQueryUI": true,
									"aaSorting": [[ 12, "desc" ]],
									"aoColumns": [	{  "sName": "Id",bVisible:false },
													{  "sName": "patientQ"},
													{ "sName": "patId"},
													{ "sName": "pat_name "},
													{ "sName": "episodeId"},
													{ "sName": "speciality"},
													{ "sName": "doctor name"},
													{ "sName": "Action"},
													{ "sName": "staus"},
													{ "sName": "episode_status"},
													{ "sName": "appointment_time"},
													{ "sName": "episode_genTime"},
													{ "sName": "visit_type"},
													{
														"aTargets": [0],
														"fnCreatedCell" : function(nTd, sData, oData, iRow, iCol){
															if(oData[7]!="Pending"){
																var b = $('<button style="margin:0;height:25px;font-size:8pt;">Vitals</button>');
																b.button();
																b.on('click',function(){
																	var url='vitalsSFS.jsp?purpose=clinicalRecord&vitaltype=normal&patientID='+oData[2]+'&episodeId='+oData[4];
																	//var targetWin = window.open(url,'_blank','scrollbars=yes;dialogWidth:1060; dialogHeight:650; dialogLeft:300px;');
																	var targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1366,height=580,left=0,top=0');
																	return false;
																});
																$(nTd).empty();
																$(nTd).prepend(b);
															}
														},
														"bSortable": false
													},
													{
														"aTargets": [0],
														"fnCreatedCell" : function(nTd, sData, oData, iRow, iCol){
															if(oData[7]!="Pending"){
																var b = $('<button style="margin:0;height:25px;font-size:8pt;">Allergies</button>');
																b.button();
																b.on('click',function(){
																	var url='patientAllergySFS.jsp?purpose=clinicalRecord&patientID='+oData[2]+'&episodeId='+oData[4];
																	var targetWin = window.open(url,'Rahiman','scrollbars=yes;dialogWidth:1060; dialogHeight:650; dialogLeft:300px;');
																	return false;
																});
																$(nTd).empty();
																$(nTd).prepend(b);
															}
														},
														"bSortable": false
													},
													{ "sName": "deptId",bVisible:false},
													{ "sName": "empId",bVisible:false }
												 ],
												 
												"fnRowCallback": function( nRow, aData, iDisplayIndex ) {
													//kapil  visit type color														
														if(aData[12]=="First Visit"){
															$('td', nRow).css("background-color", "#9FF4C8");//Green
														}else if(aData[12]!="First Visit"){
															$('td', nRow).css("background-color", "#FDACB4");//RED
														}
														if(aData[8]=="Start Consultation "){
																if(aData[2] !== "" && aData[2] !== ""){
															$('td:eq(1)', nRow).html('<a href="#ClinicalRecord">' + aData[2] + '</a>');
															$('td:eq(1)', nRow).addClass('clickable').click(function(event) {
																event.preventDefault();
																var url = 'doctorWorkListAction.do?dispatch=dwlClinicalRecord&patientId=' + aData[2] + '&episodeId=' + aData[4] + '&tatId=' + aData[0];
																if (!window.targetWin || window.targetWin.closed) {
															window.targetWin = window.open(url, 'Rahiman', 'scrollbars=yes,width=1300,height=650');
														} else {
															window.targetWin.location.href = url;
															window.targetWin.focus();
															}
														});
													}

														}
													},
												"fnDrawCallback": function () {
												 	$('#patient tr').on('mouseover', function (e) {
														var data = "";
														if ( typeof oTable != 'undefined' ) {
															data=oTable.fnGetData(this);
															if(data!=null){
																if(data[7]=="Pending"){
																	$('#myMenu').disableContextMenuItems('#pending');
																	$('#myMenu').enableContextMenuItems('#arrived,#preConsultation,#inProgress,#checkOut,#reassignPractitioner');	
																}else if(data[7]=="Arrived"){
																	$('#myMenu').disableContextMenuItems('#pending,#arrived');
																	$('#myMenu').enableContextMenuItems('#preConsultation,#inProgress,#checkOut,#reassignPractitioner');
																}else if(data[7]=="Pre-consultation Evaluation"){
																	$('#myMenu').disableContextMenuItems('#pending,#arrived,#preConsultation');
																	$('#myMenu').enableContextMenuItems('#inProgress,#checkOut,#reassignPractitioner');
																}else if(data[7]=="Consultation in progress"){
																	$('#myMenu').disableContextMenuItems('#pending,#arrived,#preConsultation,#inProgress,#reassignPractitioner');
																	$('#myMenu').enableContextMenuItems('#checkOut');
																}else if(data[7]=="Cross Referral"){
																	$('#myMenu').disableContextMenuItems('#pending');
																	$('#myMenu').enableContextMenuItems('#arrived,#preConsultation,#inProgress,#checkOut,#reassignPractitionar,#crossReferral');	
																}else if(data[7]=="Check out"){
																	$('#myMenu').disableContextMenuItems('#pending,#arrived,#preConsultation,#inProgress,#reassignPractitioner,#checkOut');
																}
															}
														};
														$(this).contextMenu({
															menu: 'myMenu',
															data:data															
														}, 
														function (action, el, pos, data) {
															//console.log(data);		
															if(action!="reassignPractitioner"){
																var jqxhr = $.post("praWorkListAction.do?dispatch=paSearchUpdate", {type: "data", id:data[0],value:action,success: function (data){} })
																	.done(function(responseText) { 
																		if(responseText == "success") {
																			//grid_refresh();
																			oTable.fnDraw();
																		} 
																	})
																	//data[7]="Test";
															}else{
																//alert("mm"+medicalDisciplineId);
																reassignPract(data[0],data[15],data[16],data[17]);
															}
															if(action=="crossReferral"){
																// alert("====vv=========="+data[0]+"ppppppp"+data[2]+"oooooooo"+data[4]);
														     	refferalSearch(data[0],data[2],data[4]);
															}		
														});
													});
													 /*  $('#patient tr').on('mouseout', function (e) {
														  $(".contextMenu").hide();
													 });  */
												}
								} )
				//setTimeout(grid_refresh, 240000); // schedule next refresh after 15sec
				
			}
			
			function refresh(){
				grid_refresh();	
			}
			$('#patient tbody tr').live('click', function (event) {
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					//console.log("5-----"+aData[5]);
				}
			});
			
			$('#searchPaWl').live('click', function (event) {
				var flag=$("#searchForm").validationEngine('validate');
				if(flag){
					var deptId=document.getElementById('deptIdAttending').value;
					var patId = document.getElementById('patientId').value;
					/* if(patId=="" && deptId==""){
						jQuery.blockUI({ 
								theme:     true, 
								title:    'OP Worklist Search', 
								message:  'Please select PatientId or speciality', 
								timeout:   2000 
							});
							return false;
					} */
					grid_refresh();
				}
				 var myTable=$('#patient').dataTable();			  
				  $('.dataTables_filter input')
					.unbind('keyup change')
					.bind('keyup change', function(e){
						if( /[!@#$%^&*()_='",]/.test($(this).val()) ) {						
							jQuery.blockUI({ 
								theme:     true, 
								title:    'OP Worklist Search', 
								message:  'Special symbols are not allowed', 
								timeout:   2000 
							});
							$(this).val("");
							return false;
						}else {
							myTable.fnFilter($(this).val());
						}
					});
				
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				$("#deptIdAttending option[value='1525']").hide();
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
				grid_refresh();
		<%		if(request.getAttribute("status")!=null){
					String status=(String)request.getAttribute("status");%>
					jQuery.blockUI( {
						theme:     true,
						title:    'Doctor Woklist',
						message:  '<%=status%>',
						timeout:   2000
					});
		<%		}	%>
			});
			
			$(function() {
			var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
			previousValue = "";
			$( "#patientId" ).autocomplete({
				minLength: 3,
				source: "ajaxAction.do?dispatch=searchOpenEpisode",
				open: function(event, ui) {
					$(this).autocomplete("widget").css({
						"width": 600
					});					
					},		
				select: function( event, ui ) {
					$(" #patientId ").val( ui.item.id );
					document.getElementById("patientId").readOnly=false;
					$(" #episodeId ").val( ui.item.episode );
					//document.getElementById("episodeId").readOnly=true;
					return false;
				},
				change: function( event, ui ) {
					if(ui.item==null){
						document.getElementById("patientId").value='';
						//document.getElementById("episodeId").value='';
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
				.append( "<a>" + item.id + "-" + item.name + "-" + item.gender+ "-" + item.age+"-" + item.mobile+ "-" +item.episode+ "-" +item.openDate+ "</a>" )
				.appendTo( ul );
				
			};	
			
		});
			function getRoasterDocotrsList(ccName,deptId) {
			    if(deptId==""){ //Added condition for select option in Speciality dropdown
				return false;
				}
			//alert("664"+deptId);
			fieldName 			= 	ccName;
			var dept			=	deptId;
			//var episodeType		=	document.getElementById("episodeType").value;
			xmlHttp				=	GetXmlHttpObject();
			if (xmlHttp == null) {
				alert ("Your browser does not support AJAX!");
				return;
			} else {
				
					var url        	=   "ajaxAction.do?dispatch=getDoctorListForDeptIpd&id="+dept;
					//alert("678");
				}
				
				xmlHttp.onreadystatechange	=	stateChangedDoc;
				xmlHttp.open("GET",url,true);
				xmlHttp.send(null);
				jQuery.blockUI({ css: { border: 'none',
										padding: '10px',
										backgroundColor: '#000',
										'-webkit-border-radius': '10px',
										'-moz-border-radius': '10px',
										opacity: .5,
										color: '#fff'
									} });
			}
		function stateChangedDoc() { 
			if (xmlHttp.readyState == 4) { 
				var combo					=	document.getElementById(fieldName);
				combo.options.length		=	0;
				var results					=	xmlHttp.responseXML.getElementsByTagName("tag")[0];
				if(results.childNodes[0] != null) { 
					var items			=	results.childNodes[0].nodeValue.split(",");
					var count			=	items.length;
					var i				=	0;
					var j				=	1;
					combo.options[0] 	= 	new Option('','');
					while(i < count) {				
						var m 			= 	new Option(items[i+1],items[i]);
						combo.options[j]=	m;
						if(stateValue!="" && stateValue == items[i+1]){
							combo.options[j].selected 	= 	true;
						}
						i 				= 	i + 2;
						j 				= 	j + 1;
					}
					jQuery.unblockUI();
				}else{
					//alert('Rostering Not Done For Doctor');
					jQuery.blockUI( { 
				            theme:     true, 
				            title:    'Episode', 
				            message:  'No doctors are assigned to this department', 
				            timeout:   3000 
				        });
				}
				//jQuery.unblockUI();
			}
		}
		
		function getDeptList(val){
				document.getElementById('deptIdAttending').value="";
				document.getElementById('consultingDoctorAttending').value="";
				getDepartmentListFromMedicalDiscipline(val,'deptIdAttending');
			}
		function changeDepartmentSelection(val){
				//alert("jiii"+val);
				getMasterTableIdsAndNamesForDeptAndMedDescId(val,'consultingDoctorAttending');
			}
function getDepartmentListFromMedicalDiscipline(str,serId)	{
		var disId	  		=	str;
		fieldName	 		= 	serId;		
		xmlHttp				=	GetXmlHttpObject();
		if(xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url1        =   "ajaxAction.do?dispatch=getDepartmentListFromMedicalDiscipline&id="+disId;
			xmlHttp.onreadystatechange	=	stateChanged;
			xmlHttp.open("GET",url1,true);
			xmlHttp.send(null);
			jQuery.blockUI({ css: { 
				border: 'none', 
				padding: '10px', 
				backgroundColor: '#000', 
				'-webkit-border-radius': '10px', 
				'-moz-border-radius': '10px', 
				opacity: .5, 
				color: '#fff'
			} });
		}
	}
	function getMasterTableIdsAndNamesForDeptAndMedDescId(str,serId)	{
		console.log("---------episodeajax------");
		var disId	  		=	str;
		fieldName	 		= 	serId;
		var medicalDisciplineId	=	document.getElementById('medicalDiscipline').value;
		xmlHttp				=	GetXmlHttpObject();
		if(xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url1        =   "ajaxAction.do?dispatch=getMasterTableIdsAndNamesForDeptAndMedDescId&id="+disId+"&medicalDisciplineId="+medicalDisciplineId;
			xmlHttp.onreadystatechange	=	stateChanged;
			xmlHttp.open("GET",url1,true);
			xmlHttp.send(null);
			jQuery.blockUI({ css: { 
				border: 'none', 
				padding: '10px', 
				backgroundColor: '#000', 
				'-webkit-border-radius': '10px', 
				'-moz-border-radius': '10px', 
				opacity: .5, 
				color: '#fff'
			} });
		}
	}
	function refferalSearch(tatId,id,epiId){
		//alert("===ref======"+tatId+"--id---"+id+"--000epid00--"+epiId);
		var url='crossReferral.do?dispatch=fetchForCrossReferral&patientId='+id+'&episodeId='+epiId+'&tatId='+tatId;
		var targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');

	}
		</script>
	</head>
	<body id="dt_example">
		<div id="content">
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>OP Worklist</h3>
				</div>
				<form id="searchForm" name="searchForm" action="doctorWorkListAction.do" method="post">
					<div id="container">
						<div id="demo_jui">
							<table>
								<tr>
									<td align="right" style="white-space: nowrap; width: auto;">Patient ID</td>
									<td >
										<input type="text" 	class="input_field_medium validate[optional,custom[onlyLetterNumber]]" id="patientId" maxlength="14" size="20" name="patientId"  />

									</td>
									<td align="right" style="white-space: nowrap; width: auto;">Medical Discipline</td>
							     <td>
								<select id="medicalDiscipline" name="medicalDiscipline" class="input_field_mdropdown" onchange="getDeptList(this.value,'deptIdAttending');">
									<option value="">Select</option>
				<% 					try {
										Hashtable ht		= 	util.getMedicalDisiciplineList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										int id				=	0; 
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();%>
												<option value="<%=id%>"> <%=desc%></option>					 
				<%							}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
								</select>
							</td>
									<td align="right" style="white-space: nowrap; width: auto;"><label id="speDeptChange" >Medical Speciality</label></td>
									<td>
								<select id="deptIdAttending" name="deptIdAttending" class="input_field_mdropdown" onchange="changeDepartmentSelection(this.value,'consultingDoctorAttending');">
									<option value="">Select</option>
				<% 					try {
										
										
										Hashtable ht		= 	util.getDepartmentListFromMedicalDiscipline(0);
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										int id				=	0; 
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 		Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();
												%>
													<option value="<%=id%>"> <%=desc%></option>						 
				<%							}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									}%>
								</select>
							</td>
									<td align="right" style="white-space: nowrap; width: auto;"><label id="speDocChange" >Consulting Doctor</label></td>
									<td>
								<select id="consultingDoctorAttending" name="consultingDoctorAttending" class="input_field_mdropdown">
									<option value="">Select</option>
				<% 						try {
										
										
										Hashtable ht		= 	util.getEmployeeLists();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										int id				=	0; 
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 		Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();
												%>
													<option value="<%=id%>"> <%=desc%></option>						 
				<%							}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									}%>
								</select>
							</td>
									<td><input type="button" name="searchPaWl" id="searchPaWl" value="Search"/></td>
								</tr>
							</table>
							<table id="legendId" width="100%" style="display:none;">
								<tbody>
									<tr align="left">
										<td>
											<fieldset class="step">
												<legend id='worklistLabelText'>OP WorkList
												<a style="float:right;" href="javascript:refresh();" ><b>Refresh</b></a></legend>
											</fieldset>
										</td>
									</tr>
								</tbody>
							</table>
							<table id="patient" class="display" style="display:none;" width="100%">
								<thead>
									<tr width="100%">
										<th >ID</th>
										<th>Patient Q</th>
										<th>Patient Id</th>
										<th>Patient Name </th>
										<th>Encounter Id</th>
										<th>Speciality</th>
										<th>Doctor Name </th>
										<th>Action</th>
										<th>Status</th>
										<th>Encounter Status</th>
										<th>Appt Time</th>
										<th>Regn Time</th>
										<th>Visit Type</th>
										<th>Vitals</th>
										<th>Allergies</th>
										<th>Dept Id</th>
										<th>Emp Id</th>										
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
				</form>
			</div>
		</div>
		<div id="dialog-form" title="Reassign Doctor">
			
		</div>
		<ul id="myMenu" class="contextMenu">
			<li ><a href="#pending">Pending</a></li>
			<li ><a href="#arrived">Arrived</a></li>
			<li ><a href="#reassignPractitioner">Reassign practitioner</a></li>
			<li ><a href="#preConsultation">Pre-consultation Evaluation</a></li>
			<li><a href="#crossReferral">Cross Referral</a></li>
			<li ><a href="#inProgress">Consultation in progress</a></li>
			<li ><a href="#checkOut">Check out</a></li>     
		</ul>
	</body>