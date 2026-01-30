   
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Date"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%
	TokenProcessor tp		=	TokenProcessor.getInstance();
	Utility util 			= 	Utility.getInstance();
	SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdf1	=	new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdfDate=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	Date d = new Date();
	String currDate=sdf.format(d);
	tp.saveToken(request);
	
%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.EmpDetailsTbl" scope="page" />

<head>
		<script language="javaScript" type="text/javascript" src="js/dateValidate.js"></script>
		<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
        <script type="text/javascript">
			
			
        $("#complaintRecording tbody tr").live('click',function (event) {
			$(oTable.fnSettings().aoData).each(function () {
				$(this.nTr).removeClass('row_selected');
			});
			$(event.target.parentNode).addClass('row_selected');
			var aData = oTable.fnGetData(this); 
			
		});

				 function sampl(aData){
			 	if (null != aData) { 
					document.getElementById("complaintNo").value	=	aData[0];
					document.searchForm.dispatch.value	=	'display';
					$('#searchForm').trigger('submit');
				} 
				}
                            
      $(function() {
				$( "#dialog_form" ).dialog({
					autoOpen: false,
					height: 180,
					width: 375,
					modal: true,
					buttons: {
						Cancel: function() {
							$( this ).dialog( "close" );
						},
						"OK": function() {
							var flag = $("#dialForm").validationEngine('validate');								
							if(flag){
								document.getElementById("reasonForCancellation").value=document.getElementById("reason").value;
								document.getElementById("complaint").value=document.getElementById("complaintNum").value;
								var complaintId=document.getElementById("complaint").value;
								var cancelReason	=	document.getElementById("reasonForCancellation").value;
								if(document.getElementById("reasonForCancellation").value==""){
									alert('Please Enter Reason For Cancellation');
								}else{
									setForCancel(complaintId,cancelReason);
									$( this ).dialog( "close" );
								}
							}	
						}
					},
					close: function() {
					
					}
				});
			});
			function setForCancel(complaintId,reason){
				var jqxhr = $.post("searchUpdateComplaintAction.do?dispatch=complaintCancel", {type: "data", complaintId:complaintId,CancelReason:reason,success: function (data) {	}	})
							.done(function(responseText) { 
								oTable.fnDraw();
								jQuery.blockUI( { 
									theme:     true, 
									title:    'complaint Cancel Worklist', 
									message:  responseText, 
									timeout:   2000 
								});
							})
			}
			function reasonForCanc(complaint){
				$('#dialog_form').empty();
				var hElement = document.createElement("h3");
					hElement.innerHTML ="Reason For Cancellation";
				var divTag1 = document.createElement("div");
					divTag1.className = 'formContainer';
				var ccLabel = document.createElement("div");
					ccLabel.className = 'label';
					ccLabel.setAttribute("style","margin-top:30px");
					ccLabel.innerHTML = "Reason";
				var divTag2 = document.createElement("div");
					divTag2.className = 'formContainer';
				var ccElement = document.createElement("input");
					ccElement.setAttribute("type", "text");
					ccElement.setAttribute("name", "reason");
					ccElement.setAttribute("id", "reason");
					ccElement.setAttribute("class", "validate[required]");
			
				var ccHidElement1 = document.createElement("input");
					ccHidElement1.setAttribute("type", "hidden");
					ccHidElement1.setAttribute("name", "complaintNum");
					ccHidElement1.setAttribute("id","complaintNum" );
					ccHidElement1.setAttribute("value", complaint);
				var formEl = document.createElement("form");
					formEl.setAttribute("name","dialForm");
					formEl.setAttribute("id","dialForm");
				ccLabel.appendChild(ccElement);
				ccLabel.appendChild(ccHidElement1);
				divTag1.appendChild(ccLabel);
				formEl.appendChild(divTag1);
					
				$('#dialog_form').append(formEl);
			
				$("#dialForm").validationEngine();
				$( "#dialog_form" ).dialog( "open" );
				
			}
			$(function() {
				
				$('#fromDate').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
				});
				$('#toDate').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
				});
				
			});
			function search(){
			var fromDept 		= 	$('#fromDept').val();
			if((fromDept == 0 || fromDept==""|| fromDept=="null")){
				
			}else{
				 gridRefresh();
			}
		}
			<%	Integer usernamee			=	0;	%>
		$(document).ready(function () {
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});	
				$('#fromDate').val('<%=currDate%>');
				$('#toDate').val('<%=currDate%>');
				<%	 usernamee			=	0;	
		HttpSession userses1		=	request.getSession(false);
		UserProfilesTbl userr	=	(UserProfilesTbl)userses1.getAttribute("LoginDetails");
		if(userr != null) {
			usernamee 			=	userr.getEmpDetailsTbl().getMasterDepartmentTblByDeptId().getDeptId();
		}if(usernamee!= null) { %>	
			$("#fromDept").val('<%=usernamee%>');
			$("#fromDept option[value!='<%=usernamee%>']").attr("disabled","disabled");
    <%	}%>
	gridRefresh();
			});	
			var oTable;
			function gridRefresh(){
				var fromDate=document.getElementById('fromDate').value;
				var toDate=document.getElementById('toDate').value;
				var fromDept=document.getElementById("fromDept").value;
				var oTable1 = $("#complaintRecording").dataTable();
			   oTable1.fnDestroy();
				oTable	=	$("#complaintRecording").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "searchUpdateComplaintAction.do?dispatch=searchComplaintRecordingDetails&fromDate="+fromDate+"&toDate="+toDate+"&fromDept="+fromDept,
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"fnRowCallback": function( nRow, aData, iDisplayIndex,iDisplayIndexFull) {
											if(aData[0] != "" & aData[0] != "0" & aData[5]!="Close" & aData[5]!="Cancel"){
												$('td:eq(9)', nRow).html('<a href="#fractionDetailsAction"> Update </a>'),
												$('td:eq(9)', nRow).addClass('clickable').click(function() {
													
												var url='searchUpdateComplaint.jsp?complaintNumber='+aData[0];
												var targetWin = window.open(url,'_blank','scrollbars=yes,width:1500,height:1500;');
												location.reload(true)
												});
								         }	
									},
								"aoColumns": [	{  "sName": "complaint_no"},
												{  "sName": "complaint_desc" },
												{  "sName": "from_dept" },
												{ "sName": "to_dept" },
												{ "sName": "equipment_name" },
												{ "sName": "status" },
												{ "sName": "remarks_abt_complaint"},
												{  "sName": "complaint_raised_by" },
												{  "sName": "complaint_date_time" },
												{ "sName": "update"},
												{
													"aTargets": [0],
													"fnCreatedCell" : function(nTd, sData, oData, iRow, iCol){
														if(oData[5]!="Close" & oData[5]!="Cancel"){
															var b = $('<button style="margin:0">Cancel</button>');
															b.button();
															b.on('click',function(){
																var complaint=oData[0];
																reasonForCanc(complaint);
																return false;
															});
															$(nTd).empty();
															$(nTd).prepend(b);
														}
													}
												},
											]
							});
			}
				$('#search').live('click', function (event) {
			var formStatus = $('#searchForm').validationEngine('validate');
			if(formStatus) {
				gridRefresh();
			}
		});
		</script>
    </head>
	<body id="dt_example">
	<div id="dialog_form" title="Please Enter Remarks Here"></div>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Search/Update Complaint</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="searchUpdateComplaintAction.do" method="post">			
					<div id="container">
					<div>
						<table width="100%">
								<tr>
									<td>From Date<span class="mandatory">*</span></td>
									<td><input type="text" id="fromDate" readOnly  name="fromDate" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker" /></td>
									<td>To Date<span class="mandatory">*</span></td>
									<td><input type="text" id="toDate" readOnly  name="toDate" class="input_field_medium validate[required,custom[custdate],future[#fromDate],past[now]] text-input datepicker" /></td>
									<td>From Dept</td>
									<td>
									<select id="fromDept" name="fromDept" class="input_field_mdropdown validate[optional]" >
												<option value="">Select</option>
								<% try{
												 Hashtable ht= util.getDepartmentList();
												 ArrayList listOfIds =(ArrayList)ht.get("Ids");
												 Integer id=0; String desc="";
												 int deptid=0;
												 if(form.getMasterDepartmentTblByDeptId()!= null) {
													 deptid		=	form.getMasterDepartmentTblByDeptId().getDeptId(); 
												}
												 for(int i=0;i<listOfIds.size();i++){
													id = Integer.parseInt(listOfIds.get(i).toString());
													desc = ht.get(id).toString();
													if(id==deptid ){%>
														   <option selected="true" value="<%=id%>"> <%=desc%></option>
												 <% }else{ %>
															  <option value="<%=id%>"> <%=desc%></option>
												  <% }	
											  } }catch(Exception ex){ex.printStackTrace();} %>	
										</select>
									</td>
									<td align="right"><input type="button" id="search" name="search" value="Search" /></td>
								</tr>
								<input type="hidden" name="reasonForCancellation" id="reasonForCancellation" />
								<input type="hidden" name="dispatch" id="dispatch"/>
                                <input type="hidden" name="complaint" id="complaint"/>		
							</table></div>
						<div id="demo_jui">
							<table id="complaintRecording" class="display" width="100%" >
								<thead>
									<tr>
									    <th width="1%">Complaint No</th>
										<th width="100%">Complaint Description</th>
										<th width="25%">From Department</th>
										<th width="25%">To Department</th>
										<th width="25%">Equipment Name </th>
										<th width="25%">Status</th>
										<th width="25%">Remarks Abt Complaint</th>
										<th width="25%">Complaint Raised By</th>
										<th width="25%">Complaint Date & Time</th>
										<th width="25%">Update </th>
										<th width="25%">Cancel</th>
									</tr>
								</thead>
								<tbody> </tbody>
								<input type="hidden" name="complaintNo" id="complaintNo"/>		
								<input type="hidden" name="complaint" id="complaint"/>		
							<input type="hidden" name="fromDept" id="fromDept"/>		
								<input type="hidden" name="toDept" id="toDept"/>		
									<input type="hidden" name="equipmentName" id="equipmentName"/>			
									<input type="hidden" name="complaintReportedTech" id="complaintReportedTech"/>	
									<input type="hidden" name="complaintDesc" id="complaintDesc"/>		
										<input type="hidden" name="dateTime" id="dateTime"/>
										<input type="hidden" name="username" id="username"/>		
										<input type="hidden" name="remarks" id="remarks"/>	
										<input type="hidden" name="suggestions" id="suggestions"/>	
<input type="hidden" name="complaintNumber" id="complaintNumber"/>								
							</table>
						</div>
					</div>	
					
					
				</form>
			</div>
		</div>
    </body>