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
		<script language="javaScript" type="text/javascript" src="js/episodeajax.js"></script>
        <script type="text/javascript">
			
		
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
								document.getElementById("statRemarks").value=document.getElementById("remarks").value;
								document.getElementById("complaint").value=document.getElementById("comp").value;
								var complaintId=document.getElementById("complaint").value;
								
								var statusremarks	=	document.getElementById("statRemarks").value;
								if(document.getElementById("statRemarks").value==""){
									alert('Please Enter Remarks');
								}else{
									setForCancel(complaintId,statusremarks);
									$( this ).dialog( "close" );
								}
							}	
						}
					},
					close: function() {
					
					}
				});
			});
			function setForCancel(complaintId,statusremarks){
				var jqxhr = $.post("searchUpdateComplaintAction.do?dispatch=statusRemarks", {type: "data", complaintId:complaintId,statusremarks:statusremarks,success: function (data) {	}	})
							.done(function(responseText) { 
								oTable.fnDraw();
								jQuery.blockUI( { 
									theme:     true, 
									title:    'Remarks Saved succesfully', 
									message:  responseText, 
									timeout:   2000 
								});
							})
			}
			function reasonForCanc(complaint){
				$('#dialog_form').empty();
				var hElement = document.createElement("h3");
					hElement.innerHTML ="Remarks";
				var divTag1 = document.createElement("div");
					divTag1.className = 'formContainer';
				var ccLabel = document.createElement("div");
					ccLabel.className = 'label';
					ccLabel.setAttribute("style","margin-top:30px");
					ccLabel.innerHTML = "Remarks";
				var divTag2 = document.createElement("div");
					divTag2.className = 'formContainer';
				var ccElement = document.createElement("input");
					ccElement.setAttribute("type", "text");
					ccElement.setAttribute("maxlength", "500");
					ccElement.setAttribute("name", "remarks");
					ccElement.setAttribute("id", "remarks");
					ccElement.setAttribute("class", "validate[required]");
				var ccHidElement1 = document.createElement("input");
					ccHidElement1.setAttribute("type", "hidden");
					ccHidElement1.setAttribute("name", "comp");
					ccHidElement1.setAttribute("id","comp" );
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
				gridRefresh();	
			});
			function search(){
			var toDept 		= 	$('#toDept').val();
			if((toDept == 0 || toDept==""|| toDept=="null")){
				
			}else{
				 gridRefresh();
			}
		}	
	
			function gridRefresh(){
				var fromDate=document.getElementById('fromDate').value;
				var toDate=document.getElementById('toDate').value;
				var toDept=	document.getElementById("toDept").value;
				var oTable1 = $("#complaintRecording").dataTable();
			   oTable1.fnDestroy();
				oTable	=	$("#complaintRecording").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "searchUpdateComplaintAction.do?dispatch=searchComplaintDetails&fromDate="+fromDate+"&toDate="+toDate+"&toDept="+toDept,
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"aoColumns": [	{ "sName": "complaint_no"},
								                { "sName": "complaint_desc",},
												{ "sName": "equipment_name"},
								                {  "sName": "from_dept" },
												{ "sName": "to_dept" },
												
												
												{
														"aTargets": [0],
														"fnCreatedCell" : function(nTd, sData, oData, iRow, iCol){
															if((oData[5]=="Pending") || (oData[5]=="Pending With Vendor") || (oData[5]=="Close")){
																var b = $('<button style="margin:0;height:50px;font-size:8pt;">' + oData[5] + '</button>');
																b.button();
																b.on('click',function(){
																	var complaint=oData[0];
																reasonForCanc(complaint);
																return false;
																});
																$(nTd).empty();
																$(nTd).prepend(b);
															}
														},
														"bSortable": false
													},
												{ "sName": "remarks"},
												{ "sName": "complaint_given_by"},
												{ "sName": "complaint_date_time"},
												
															
											 ],
											 			 
								"fnDrawCallback": function() {
																$('#complaintRecording tr').on('mouseenter', function (e) {
																	var data = "";
																	if ( typeof oTable != 'undefined' ) {
																		data = oTable.fnGetData(this);
																		if(data!=null){
																			if(data[5]=="In Process"){
																	                $('#myMenu').enableContextMenuItems('#Pending,#Close,#PendingWithVendor,#TransferToOtherDept');	
																					}
																					else if(data[5]=="Pending"){
																	                $('#myMenu').enableContextMenuItems('#Close,#PendingWithVendor,#InProcess,#TransferToOtherDept');	
																					}
																					else if(data[5]=="Close"){
																					$('#myMenu').disableContextMenuItems('#Close,#InProcess,#Pending,#PendingWithVendor,#TransferToOtherDept');
																					}
																					else if(data[5]=="Pending With Vendor"){
																	                $('#myMenu').enableContextMenuItems('#Pending,#Close,#InProcess,#TransferToOtherDept');	
																					}
																					else if(data[5]=="Open"){
																					$('#myMenu').disableContextMenuItems('#Close');
																	                $('#myMenu').enableContextMenuItems('#InProcess,#Pending,#PendingWithVendor,#TransferToOtherDept');	
																					}
																		}
																	};
																			$(this).contextMenu({
																				menu: 'myMenu',
																				data:data															
																			},
																			function (action, el, pos, data) {
																				if((action == "InProcess") || (action == "Pending") || (action == "Close") || (action == "PendingWithVendor")){
																var jqxhr = $.post("searchUpdateComplaintAction.do?dispatch=getStatusDetails", {type: "data", complaintId:data[0],value:action,success: function (data){} })
                                                                 .done(function(responseText) {																 
																		if(responseText == "Complaint Status Changed succesfully") {
																			oTable.fnDraw();	
																				
																		}
																 })
															}if(action=="TransferToOtherDept"){
															   var url='transferComplaintToOtherDept.jsp?complaintNo='+data[0];
												               var targetWin = window.open(url,'_blank','scrollbars=yes,width=1500,height=1500;'); 
															   location.reload(true)
															}
															});
															
														}); 
													 $('#myMenu tr').on('mouseout', function (e) {
													 $(".contextMenu").hide();
												    });
											}
																	
									});
																
							}
			  function refresh(){
				gridRefresh();	
			}
				
		 	$("#complaintRecording tbody tr").live('click',function (event) {
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
				var aData = oTable.fnGetData(this); 
				if (null != aData) { }
			});
		   $('#search').live('click', function (event) {
			var formStatus = $('#searchForm').validationEngine('validate');
			if(formStatus) {
				gridRefresh();
			}
		});
		var oTable;
	<%	Integer usernamee			=	0;	
	    Integer roleId              =   0;        %>
		$(document).ready(function () {
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});	
				$('#fromDate').val('<%=currDate%>');
				$('#toDate').val('<%=currDate%>');
				<%	 usernamee			=	0;	
		HttpSession userses1		=	request.getSession(false);
		UserProfilesTbl userr	=	(UserProfilesTbl)userses1.getAttribute("LoginDetails");
		 			roleId	=	userr.getEmpDetailsTbl().getMasterRoleTbl().getRoleId();
		if(userr != null && roleId!=1332) {
			usernamee 			=	userr.getEmpDetailsTbl().getMasterDepartmentTblByDeptId().getDeptId();
		
		}if(usernamee!= null && roleId!=1332) { %>	
			$("#toDept").val('<%=usernamee%>');
			$("#toDept option[value!='<%=usernamee%>']").attr("disabled","disabled");
    <%	}%>
			});	
			
		</script>
    </head>
	<body id="dt_example">
	<div id="dialog_form" title="Please Enter Remarks Here"></div>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Complaint Resolving Worklist</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="searchUpdateComplaintAction.do" method="post">			
					<div id="container">
					<div>
						<table width="100%">
								<tr>
									<td>From Date<span class="mandatory">*</span></td>
									<td><input type="text" id="fromDate" readOnly  name="fromDate" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker"  /></td>
									<td>To Date<span class="mandatory">*</span></td>
									<td><input type="text" id="toDate" readOnly  name="toDate" class="input_field_medium validate[required,custom[custdate],future[#fromDate],past[now]] text-input datepicker" /></td>
									<td>To Dept</td>
									<td>
									<select id="toDept" name="toDept" class="input_field_mdropdown validate[optional]">
										<option value="<%=usernamee%>">Select</option>
								<% try{
												 Hashtable ht= util.getFromComplaintDepartmentList();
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
								<input type="hidden" name="statRemarks" id="statRemarks" />
						    	<input type="hidden" name="dispatch" id="dispatch"/>
                                <input type="hidden" name="complaint" id="complaint"/>	
                                <input type="hidden" name="complaintNo" id="complaintNo"/>									
							</table></div>
						  <div id="demo_jui">
							<table id="complaintRecording" class="display" width="100%">
								<thead>
									<tr><th width="25%">Complaint No</th>
									    <th width="25%">Complaint Description</th>
										<th width="25%">Equipment Name</th>
									    <th width="25%">From Department</th>
										<th width="25%">To Department</th>
										<th width="25%">Status</th>
										<th width="25%">Remarks</th>
										<th width="25%">Complaint Given By</th>
										<th width="25%">Complaint Date & time</th>
										
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>	
				</form>
			</div>
		</div>
		<ul id="myMenu" class="contextMenu">
		<li ><a href="#TransferToOtherDept">Transfer To Other Dept</a></li>
			<li ><a href="#InProcess">In Process </a></li>
			<li ><a href="#Pending">Pending</a></li>
			<li><a href="#PendingWithVendor">Pending With Vendor</a></li>
 		<li ><a href="#Close">Close</a></li>
		
		</ul>	
    </body>