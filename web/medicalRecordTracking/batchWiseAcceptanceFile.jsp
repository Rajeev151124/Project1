<%@ page import="java.util.Date"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<%@ page import="java.util.Hashtable"%>
<%@page import="com.cgsl.neura.utility.Utility"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.bean.FileTrackingTbl" %>
<%@ page import="com.cgsl.neura.medicalRecordTracking.MedicalRecordTrackingDAO"%>

<% Utility util = Utility.getInstance(); 
SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");%>
<%HttpSession session1	=	request.getSession(false);
  UserProfilesTbl user	=	(UserProfilesTbl)session1.getAttribute("LoginDetails");
		
  	Integer locationVal		= 	0;
		if(user.getMasterFileLocationTbl()!=null && user.getMasterFileLocationTbl().getFileLocationId()!=null){
			locationVal		= 	user.getMasterFileLocationTbl().getFileLocationId();
			
		}%>
	<head>
		<script language="javaScript" type="text/javascript" src="js/dateValidate.js"></script>
		<script type="text/javascript">
		<%MedicalRecordTrackingDAO   dao = new MedicalRecordTrackingDAO();
		String locationId	=	"0";%>
			$(function() {
				$('#fromDate').datepicker({ 
					maxDate: new Date,
					changeMonth: true,
					changeYear: true,
					dateFormat: 'dd/mm/yy',
					onSelect: checkGreaterDate,
				});
				$('#toDate').datepicker({ 
					maxDate: new Date,
					changeMonth: true,
					changeYear: true,
					dateFormat: 'dd/mm/yy',
					onSelect: checkGreaterDate,
				});
			});
					
	function set(target) {
			var flag	=	$("#searchForm").validationEngine('validate');
			if(flag){
				var fromDate	=	document.getElementById("fromDate").value;
				var toDate	=	document.getElementById("toDate").value;
				var reportDesc	=	document.getElementById("reportCategory").value;
				document.searchForm.dispatch.value	=	target;
				document.searchForm.submit();
			}

		}
			
	/* Ajax Data grid*/
			var oTable;
			var test=[];
			var locTest=[];
			$(document).ready(function () {
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
		<%		Date fromDate			= null;
				Date toDate			= null;
				int count=0;
				int countAcc=0;
						String reportCategory	= "";
		            ArrayList<FileTrackingTbl> list		= new ArrayList<FileTrackingTbl>();
					if(request.getAttribute("secretaryList")!=null){
						list	=	(ArrayList)request.getAttribute("secretaryList");
						%>
					
				 document.getElementById('medicalRecords').style.display = "block";
			     document.getElementById('accept').style.display = "block"; 
				
				
				<%	}if(request.getAttribute("fromDate")!=null && !request.getAttribute("fromDate").equals("")){
							fromDate	=	(Date)request.getAttribute("fromDate");%>
							document.getElementById('fromDate').value='<%=sdf1.format(fromDate)%>';
							//document.getElementById('frDate').value='<%=sdf.format(fromDate)%>';
					<%	}if(request.getAttribute("toDate")!=null && !request.getAttribute("toDate").equals("")){
							toDate	=	(Date)request.getAttribute("toDate");%>
							document.getElementById('toDate').value='<%=sdf1.format(toDate)%>';
							//document.getElementById('tDate').value='<%=sdf.format(toDate)%>';
					<%	}if(request.getAttribute("reportCategory")!=null && !request.getAttribute("reportCategory").equals("")){
							reportCategory	=	(String)request.getAttribute("reportCategory");%>
							$("#reportCategory option[value='<%=reportCategory%>']").attr("selected","selected");
					<%	}if(!reportCategory.equals("") && reportCategory.equals("IssuedByOther")){%>
						    searchFileTracking(); 
							document.getElementById('fileTracking').style.display	=	"table";
							   
					<%	}if(!reportCategory.equals("") && reportCategory.equals("Accepted")){%>
						    searchFileTrackingAccepted(); 
							document.getElementById('fileTrackingAccepted').style.display	=	"table";
					
					<%	}%>

			});	
		
		
function searchFileTracking(){
	     document.getElementById("medicalRecords").style.visibility = "hidden";
	var i=0;
				oTable	= $("#fileTracking").dataTable( {
								"fnRowCallback": function( nRow, aData, iDisplayIndex,iDisplayIndexFull) {
					 if(aData[0]!="" & aData[0]!=0){
						// alert("ji"+aData[1]);
							//alert("=========="+accpId);
						 $('td:eq(15)', nRow).html('<input type="checkbox" id="check" name="check" >' );     
					}
									return nRow;
								},  
								"bJQueryUI": true,
								"sPaginationType": "full_numbers",
								 "aoColumns": [	{  "sName": "Sno"},
								                   {  "sName": "Id"},
													{ "sName": "patId" },
													{ "sName": "pat_name"},
													{ "sName": "fromLocationId",bVisible:false},
													{ "sName": "fromLocationdesc"},
													{ "sName": "toLocationId",bVisible:false},
													{ "sName": "toLocationdesc"},													
													{ "sName": "fromGenBy"},
													{ "sName": "toGenBy"},													
													{ "sName": "status"},		
													{ "sName": "empId",bVisible:false},
													{ "sName": "empName"},
													{ "sName": "fromGenDate"},
													{ "sName": "toGenDate"},
													{
												    "bUseRendered": false,
												    "fnRender" : function ( oObj ) {
														
													return '<input type="checkbox" id='+"checkId"+ ++i +'  value='+oObj.aData[1]+' onclick="accepted(value,checked); checked"> ';
														
												    },
												    sClass: 'center', 
												    "aTargets": [ 0 ],
												
													} 
												] 
													
							});
														document.getElementById('fileTracking_filter').style.display="none";

			}
	function accepted(value,t){
			//alert(index+"--"+t+"------"+value);
			//alert("ll");
			fileId=value;
			if(t==true){
				test.push(fileId);
			}else{
				//alert("jj");
				var index = test.indexOf(value);
				test.splice(index,1);	
			}
			console.log(test);
			
		}
				<% String fileId="";%>
			
	
	function set1(target) {
		if(confirm("Do You Want to accept")==true){
		document.getElementById("accept").disabled=true;
			var flag	=	$("#searchForm").validationEngine('validate');
			if(test.length>0 && flag){
					
					var jqxhr = $.post("batchUpdationAction.do?dispatch=fileAcceptBatchWise&fileNo="+test, {type: "data",success: function (data) {	}	})
											.done(function(responseText){
																					if(responseText!=null && responseText!=undefined ){
																			  	/* jQuery.blockUI( { 
			                                                                                theme:     true, 
			                                                                               title:    'Batch Updation', 
																							message:  responseText, 
																							timeout:   4000 
																						}); */
																						alert(responseText);
																						 set('searchForSecretaryWL1'); 
																					}
			})
		}else{
			jQuery.blockUI( { 
						theme:     true, 
						title:    'Batch Updation', 
						 message:  "please select atleast one row",
						timeout:   3000 
					});
					document.getElementById('accept').disabled=false;
					return false;
		}
		
	}else{
		// set('searchForSecretaryWL1'); 
		for(var i=1;i <= (row-1);i++){
				var accpted;
		       var checked=false;
			 
				 accpted=document.getElementById('checkId'+i).value;
			    document.getElementById('checkboxall').checked=false;
			    document.getElementById('checkId'+i).checked=false;
				 accepted(accpted,checked);
		}
	}
	}
	
	function searchFileTrackingAccepted(){
		     
			 if(<%=locationVal%>!=50){
				 //alert("--if");
				  document.getElementById("accept").style.visibility = "hidden";
				   document.getElementById("medicalRecords").style.visibility = "block";
			 }else{
				   document.getElementById("accept").style.visibility = "hidden";
				   document.getElementById("medicalRecords").disabled=true;
			 }
	    var i=0;
				oTable	= $("#fileTrackingAccepted").dataTable( {
								"fnRowCallback": function( nRow, aData, iDisplayIndex,iDisplayIndexFull) {
					 if(aData[0]!="" & aData[0]!=0){
						 $('td:eq(15)', nRow).html('<input type="checkbox" id="checkval" name="check" >' );     
					}
									return nRow;
								},  
								"bJQueryUI": true,
								"sPaginationType": "full_numbers",
								 "aoColumns": [	{  "sName": "Sno"},
								                   {  "sName": "Id",bVisible:false },
													{ "sName": "patId" },
													{ "sName": "pat_name"},
													{ "sName": "fromLocationId",bVisible:false},
													{ "sName": "fromLocationdesc"},
													{ "sName": "toLocationId",bVisible:false},
													{ "sName": "toLocationdesc"},													
													{ "sName": "fromGenBy"},
													{ "sName": "toGenBy"},													
													{ "sName": "status"},		
													{ "sName": "empId",bVisible:false},
													{ "sName": "empName"},
													{ "sName": "fromGenDate"},
													{ "sName": "toGenDate"},
													{
												    "bUseRendered": false,
												    "fnRender" : function ( oObj ) {
													return '<input type="checkbox" id='+"checkAcc"+ ++i +' value='+oObj.aData[1]+' onclick="accepted(value,checked);fromLoc('+oObj.aData[4]+'); checked"> ';
														
												    },
												    sClass: 'center', 
												    "aTargets": [ 0 ],
												
													} 
												] 
													
							});
														 document.getElementById('fileTrackingAccepted_filter').style.display="none";

			}

		<% String locId="";%>
		function fromLoc(fromId){
		//	alert("--------------"+fromId);
			locId=fromId;
			
		}
	function setMed(target) {
		
		document.getElementById("medicalRecords").disabled=true;
			var flag	=	$("#searchForm").validationEngine('validate');
			if(test.length>0 && flag){
				var jqxhr = $.post("batchUpdationAction.do?dispatch=transferToOtherLocationInBatchWise&fileTrackingNumber="+test+"&fromLocationId="+locId, {type: "data",success: function (data) {	}	})
											.done(function(responseText){
																					if(responseText!=null && responseText!=undefined ){
																			   	jQuery.blockUI( { 
			                                                                                theme:     true, 
			                                                                               title:    'Batch Updation', 
																							message:  responseText, 
																							timeout:   4000 
																						}); 
																						 set('searchForSecretaryWL1'); 
																					}
			})
			}else{
				
				jQuery.blockUI( { 
						theme:     true, 
						title:    'Batch Updation', 
						 message:  "please select atleast one row",
						timeout:   3000 
					});
					document.getElementById('medicalRecords').disabled=false;
					return false;
			}
		}
	
		var row;
		
	function allCheckBox(){
		test=[];
		//document.getElementById('fileTracking_filter').style.display="none";
		
        var matTblLen=document.getElementById('matTblLength1').value;
		var accpted;
		var checked;
		row=  document.getElementById("fileTracking").rows.length; 
		//alert("==roe"+row);
		//alert("page"+document.getElementById('fileTracking').value);
		for(var i=1;i <= (row-1);i++){
			 if(!document.getElementById('checkboxall').checked){
		//alert("uncheck"+document.getElementById('checkId'+i).checked);
		//document.getElementById('fileTracking_filter').style.display="block";
				document.getElementById('checkId'+i).checked=false;
				accpted=document.getElementById('checkId'+i).value;
				checked=document.getElementById('checkboxall').checked;
			    accepted(accpted,checked);
			
			}
			else{
				//alert("check"+document.getElementById('checkId'+i).value);
					 accpted=document.getElementById('checkId'+i).value;
				
				 checked=document.getElementById('checkboxall').checked;
				 document.getElementById('checkId'+i).checked=true;
				 //alert("nn"+accpted);
				 accepted(accpted,checked);
			}
		}
		
			}
	
	function allCheckBoxAccpt(){
		
		test=[];
		//document.getElementById('fileTrackingAccepted_filter').style.display="none";
        var matTblLen=document.getElementById('matTblLength').value;
		var accpted;
		var checked;
		var sno;
		var loc=document.getElementById("fileLocation").value;
		//alert("----------"+loc);
		row=  document.getElementById("fileTrackingAccepted").rows.length; 
		for(var i=1;i <= (row-1);i++){
				if(!document.getElementById('checkboxallAccpt').checked){
					//alert("hi");
				//document.getElementById('fileTrackingAccepted_filter').style.display="block";
				document.getElementById('checkAcc'+i).checked=false;
				accpted=document.getElementById('checkAcc'+i).value;
				checked=document.getElementById('checkboxallAccpt').checked;
			    accepted(accpted,checked);
					fromLoc(loc);
			}
			else{
				accpted=document.getElementById('checkAcc'+i).value;
				checked=document.getElementById('checkboxallAccpt').checked;
				document.getElementById('checkAcc'+i).checked=true;
			    accepted(accpted,checked);
				fromLoc(loc);
			}	
				}
			}

	
</script>
	</head>
	<body id="dt_example">
		<div id="content">
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Batch Updation</h3>
				</div>
				<form id="searchForm" name="searchForm" action="batchUpdationAction.do" method="post">
					<table>
						<tr>
							<td  align="left" >From Date</td>
							<td align="left">
								<input type="text" class="input_field_medium validate[custom[custdate],maxSize[10]] input-text datepicker]" onblur="checkGreaterDate();"  id="fromDate" name="fromDate" maxlength="10" size="10" value="" />
							</td>
							<td  align="left" >To Date</td>
							<td>	
								<input type="text" class="input_field_medium validate[custom[custdate],maxSize[10]] input-text datepicker]" onblur="checkGreaterDate();" id="toDate" name="toDate" maxlength="10" size="10" value="" />
							</td>
							<td align="right"><label id="location" >Location</label><span class="mandatory">*</span></td>
							<td>
								<select id="fileLocation" name="fileLocation" class="input_field_mdropdown validate[required]" >
									<option value="">Select</option>
											<% try {		
															
															if(user.getMasterFileLocationTbl()!=null && user.getMasterFileLocationTbl().getFileLocationId()!=null){
															locationId		= 	user.getMasterFileLocationTbl().getFileLocationId().toString();
															}
															Hashtable ht		= 	util.getFromFileLocation(locationId);
															ArrayList listOfIds =	(ArrayList) ht.get("Ids");
															String  id			=   "";
															String desc			=	"";
															for(int i=0;i<listOfIds.size();i++) {						
																id 				= listOfIds.get(i).toString();
																desc 			= 	ht.get(id).toString();
																%>
																<option value="<%=id%>" selected > <%=desc%></option>
											<%				}
														} catch (Exception e) {
															e.printStackTrace();
														} 	%>
								</select>
							</td>
							<td align="left" width="45%">Status<span class="mandatory">*</span>
						   <select name="reportCategory" id="reportCategory" class="input_field_mdropdown validate[required]"  >
							<option value="">Select</option>
							<option value="IssuedByOther">Issued By Other</option>
							<option value="Accepted">Accepted</option>
							</select></td>
							<td align="right"><input type="button" name="search" id="search" value="Search" onClick="set('searchForSecretaryWL1');"/></td>
								<input type="hidden" name="fileTrackingId" id="fileTrackingId" />
						</tr>
					</table>
							<table id="fileTracking" style="display:none"  class="display" width="100%">
								<thead>
									<tr><th>S no</th>
										<th>ID</th>
										<th>Patient Id</th>
										<th>Patient Name</th>
										<th>fromLocationId</th>
										<th>Requested Location</th>
										<th>ToLocationId</th>
										<th>To Location</th>
										<th>Requested by</th>
										<th>Issued by</th>
										<th>Status</th>
										<th>Requested doctor id</th>
										<th>Requested doctor</th>
										<th>Requested Date</th>										
										<th>Issued Date</th>
										<th>Check All<input type="checkbox" id="checkboxall" name="checkboxall" onclick='allCheckBox();'></th>
									</tr>
								</thead>
								<tbody> 
								<% 	if(!reportCategory.equals("") && reportCategory.equals("IssuedByOther") && list!=null && list.size()>0){ 
											int i=1;
											
										for(FileTrackingTbl ftl : list){
											
												Integer fileAvailLocId =  dao.fileCurrentLocation(ftl.getPatientDetailsTbl().getPatientId());
												String status="";
								if(fileAvailLocId!=null && !fileAvailLocId.toString().equals(locationId) && (ftl.getStatus().equals("returned to MRD") || ftl.getStatus().equals("accepted") || ftl.getStatus().equals("accepted and transfered"))){
						//
					            }else{
						              if(ftl.getStatus()!=null && !ftl.getStatus().equals("")){
						                   if(locationId!=null &&  ftl.getMasterFileLocationTblFromLocation()!=null && ftl.getMasterFileLocationTblFromLocation().getFileLocationId()!=null && locationId.equals(ftl.getMasterFileLocationTblFromLocation().getFileLocationId().toString()) && ftl.getStatus().toString().equals("request")){
						                    status="requested by me";
					                         }else if(fileAvailLocId!=null && fileAvailLocId.toString().equals(locationId) && locationId!=null &&  ftl.getMasterFileLocationTblToLocation()!=null && ftl.getMasterFileLocationTblToLocation().getFileLocationId()!=null && locationId.equals(ftl.getMasterFileLocationTblToLocation().getFileLocationId().toString()) && ftl.getStatus().toString().equals("issued")){
						                    status="issued by me";    
						                   }else{
							                  if(ftl.getStatus().toString().equals("request")){
							              	status="requested by other";
							                 }else if(ftl.getStatus().toString().equals("issued")){
									           status="issued by other";
							             }else{
									           status=ftl.getStatus();
							                }
						                   }
					            }else{
						               status="";
					              }%>
					           
								<%if(status!=null && ! status.equals("") && status.equals("issued by other")){
									count=count+1;%>
									
										<tr>
										<td align="center"><%=i++%></td>
								<%		if(ftl.getFileTrackingId()!=null && !ftl.getFileTrackingId().equals("")){%>
									<td><%=ftl.getFileTrackingId().toString()%></td>
									<%	}else{ %>
									<td></td>
									<%	}if(ftl.getPatientDetailsTbl().getPatientId()!=null && !ftl.getPatientDetailsTbl().getPatientId().equals("")){%>
									<td><%=ftl.getPatientDetailsTbl().getPatientId().toString()%></td>
									<%	}else{ %>
									<td></td>
									<%	}if(ftl.getPatientDetailsTbl()!=null &&ftl.getPatientDetailsTbl().getFirstName()!=null && !ftl.getPatientDetailsTbl().getFirstName().equals("")){%>
									<td><%=ftl.getPatientDetailsTbl().getFirstName().toString()+" "+ftl.getPatientDetailsTbl().getLastName().toString()%></td>
								<%	}else{%>
									<td></td>
								<%	}				
									if(ftl.getMasterFileLocationTblFromLocation()!=null && ftl.getMasterFileLocationTblFromLocation().getFileLocationId()!=null && !ftl.getMasterFileLocationTblFromLocation().getFileLocationId().equals("")){%>
										<td><%=ftl.getMasterFileLocationTblFromLocation().getFileLocationId()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(ftl.getMasterFileLocationTblFromLocation()!=null && ftl.getMasterFileLocationTblFromLocation().getLocationDesc()!=null && !ftl.getMasterFileLocationTblFromLocation().getLocationDesc().equals("")){%>
										<td><%=ftl.getMasterFileLocationTblFromLocation().getLocationDesc().toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(ftl.getMasterFileLocationTblToLocation()!=null && ftl.getMasterFileLocationTblToLocation().getFileLocationId()!=null && !ftl.getMasterFileLocationTblToLocation().getFileLocationId().equals("")){%>
										<td><%=ftl.getMasterFileLocationTblToLocation().getFileLocationId().toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(ftl.getMasterFileLocationTblToLocation()!=null && ftl.getMasterFileLocationTblToLocation().getLocationDesc()!=null && !ftl.getMasterFileLocationTblToLocation().getLocationDesc().equals("")){%>
										<td><%=ftl.getMasterFileLocationTblToLocation().getLocationDesc().toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(ftl.getFromGeneratedBy()!=null && !ftl.getFromGeneratedBy().equals("")){%>
										<td><%=ftl.getFromGeneratedBy().toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(ftl.getToGeneratedBy()!=null && !ftl.getToGeneratedBy().equals("")){%>
										<td><%=ftl.getToGeneratedBy().toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(status!=null && !status.equals("") && status.equals("issued by other")){%>
										<td><%=status%></td>
								<%	}else{%>
										<td></td>
								<%	}if(ftl.getEmpDetailsTbl()!=null && ftl.getEmpDetailsTbl().getEmployeeId()!=null && !ftl.getEmpDetailsTbl().getEmployeeId().equals("")){%>
										<td><%=ftl.getEmpDetailsTbl().getEmployeeId().toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(ftl.getEmpDetailsTbl()!=null && ftl.getEmpDetailsTbl().getFirstName()!=null && !ftl.getEmpDetailsTbl().getFirstName().equals("")){
								%>
										<td><%=ftl.getEmpDetailsTbl().getFirstName().toString()+" "+ftl.getEmpDetailsTbl().getMiddleName().toString()+" "+ftl.getEmpDetailsTbl().getLastName().toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(ftl.getFromGeneratedTime()!=null && !ftl.getFromGeneratedTime().equals("")){%>
										<td><%=ftl.getFromGeneratedTime().toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(ftl.getToGeneratedTime()!=null && !ftl.getToGeneratedTime().equals("")){%>
										<td><%=ftl.getToGeneratedTime().toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
										if(ftl.getFileTrackingId()!=null && !ftl.getFileTrackingId().equals("")){%>
									<td></td>
									<%	}else{ %>
									<td></td>
									<%	}			%>
										</tr>
												<%}%>
											<%	}%>
												<%}%>
								  <%}%>
						
						        </tbody>
									<input name="matTblLength1" id="matTblLength1" type="hidden" value="<%=count%>" />
							</table>
							
					
							<table id="fileTrackingAccepted" style="display:none"  class="display" width="100%">
								<thead>
									<tr><th>S no</th>
										<th>ID</th>
										<th>Patient Id</th>
										<th>Patient Name</th>
										<th>fromLocationId</th>
										<th>Requested Location</th>
										<th>ToLocationId</th>
										<th>To Location</th>
										<th>Requested by</th>
										<th>Issued by</th>
										<th>Status</th>
										<th>Requested doctor id</th>
										<th>Requested doctor</th>
										<th>Requested Date</th>										
										<th>Issued Date</th>
										<th>Check All<input type="checkbox" id="checkboxallAccpt" name="checkboxallAccpt" value="" onclick='allCheckBoxAccpt();'></th>
										
									</tr>
								</thead>
								<tbody> 
								<% 	if(!reportCategory.equals("") && reportCategory.equals("Accepted") && list!=null && list.size()>0){ 
								//System.out.println("-------------"+list.size());
											int i=1;
											String status="";
							for(FileTrackingTbl ftl : list){
									Integer fileAvailLocId =  dao.fileCurrentLocation(ftl.getPatientDetailsTbl().getPatientId());
                                  if(fileAvailLocId!=null && !fileAvailLocId.toString().equals(locationId) && (ftl.getStatus().equals("returned to MRD") || ftl.getStatus().equals("accepted") || ftl.getStatus().equals("accepted and transfered"))){
						//
					            }else{
						              if(ftl.getStatus()!=null && !ftl.getStatus().equals("") && ftl.getStatus().equals("accepted")){
						          status="accepted";
								  }else{
									  status="";
								  }
								%>			
					              <%if(status!=null && ! status.equals("") && status.equals("accepted")){
									  countAcc=countAcc+1;%>	
					                   <tr>
										<td align="center"><%=i++%></td>
								<%		if(ftl.getFileTrackingId()!=null && !ftl.getFileTrackingId().equals("")){%>
									<td><%=ftl.getFileTrackingId().toString()%></td>
									<%	}else{ %>
									<td></td>
									<%	}if(ftl.getPatientDetailsTbl().getPatientId()!=null && !ftl.getPatientDetailsTbl().getPatientId().equals("")){%>
									<td><%=ftl.getPatientDetailsTbl().getPatientId().toString()%></td>
									<%	}else{ %>
									<td></td>
									<%	}if(ftl.getPatientDetailsTbl()!=null &&ftl.getPatientDetailsTbl().getFirstName()!=null && !ftl.getPatientDetailsTbl().getFirstName().equals("")){%>
									<td><%=ftl.getPatientDetailsTbl().getFirstName().toString()+" "+ftl.getPatientDetailsTbl().getLastName().toString()%></td>
								<%	}else{%>
									<td></td>
								<%	}				
									if(ftl.getMasterFileLocationTblFromLocation()!=null && ftl.getMasterFileLocationTblFromLocation().getFileLocationId()!=null && !ftl.getMasterFileLocationTblFromLocation().getFileLocationId().equals("")){%>
										<td><%=ftl.getMasterFileLocationTblFromLocation().getFileLocationId()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(ftl.getMasterFileLocationTblFromLocation()!=null && ftl.getMasterFileLocationTblFromLocation().getLocationDesc()!=null && !ftl.getMasterFileLocationTblFromLocation().getLocationDesc().equals("")){%>
										<td><%=ftl.getMasterFileLocationTblFromLocation().getLocationDesc().toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(ftl.getMasterFileLocationTblToLocation()!=null && ftl.getMasterFileLocationTblToLocation().getFileLocationId()!=null && !ftl.getMasterFileLocationTblToLocation().getFileLocationId().equals("")){%>
										<td><%=ftl.getMasterFileLocationTblToLocation().getFileLocationId().toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(ftl.getMasterFileLocationTblToLocation()!=null && ftl.getMasterFileLocationTblToLocation().getLocationDesc()!=null && !ftl.getMasterFileLocationTblToLocation().getLocationDesc().equals("")){%>
										<td><%=ftl.getMasterFileLocationTblToLocation().getLocationDesc().toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(ftl.getFromGeneratedBy()!=null && !ftl.getFromGeneratedBy().equals("")){%>
										<td><%=ftl.getFromGeneratedBy().toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(ftl.getToGeneratedBy()!=null && !ftl.getToGeneratedBy().equals("")){%>
										<td><%=ftl.getToGeneratedBy().toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(ftl.getStatus()!=null && !ftl.getStatus().equals("") && ftl.getStatus().equals("accepted")){%>
										<td><%=ftl.getStatus()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(ftl.getEmpDetailsTbl()!=null && ftl.getEmpDetailsTbl().getEmployeeId()!=null && !ftl.getEmpDetailsTbl().getEmployeeId().equals("")){%>
										<td><%=ftl.getEmpDetailsTbl().getEmployeeId().toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(ftl.getEmpDetailsTbl()!=null && ftl.getEmpDetailsTbl().getFirstName()!=null && !ftl.getEmpDetailsTbl().getFirstName().equals("")){%>
										<td><%=ftl.getEmpDetailsTbl().getFirstName().toString()+" "+ftl.getEmpDetailsTbl().getMiddleName().toString()+" "+ftl.getEmpDetailsTbl().getLastName().toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(ftl.getFromGeneratedTime()!=null && !ftl.getFromGeneratedTime().equals("")){%>
										<td><%=ftl.getFromGeneratedTime().toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(ftl.getToGeneratedTime()!=null && !ftl.getToGeneratedTime().equals("")){%>
										<td><%=ftl.getToGeneratedTime().toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
										if(ftl.getFileTrackingId()!=null && !ftl.getFileTrackingId().equals("")){%>
									<td></td>
									<%	}else{ %>
									<td></td>
									<%	}%>
									</tr>
										<%}%>
										<%}%>
												<%}%>
								  <%}%>
						        </tbody>
								<input name="matTblLength" id="matTblLength" type="hidden" value="<%=countAcc%>" />
							</table>
                           <input type="button" name="medicalRecords" style="display:none" id="medicalRecords" value="Transfer To Medical Records" onClick="setMed();"/>
					<input type="button" name="accept" style="display:none" id="accept" value="Accept" onClick="set1();"/>
					<input type="hidden" name="dispatch" id="dispatch"/>
						
				</form>
			</div>
		</div>
		
	</body>