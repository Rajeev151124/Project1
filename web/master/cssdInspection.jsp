<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.DecontaminationZoneTbl"%>
<%@ page import="com.cgsl.neura.bean.InspectionAssemblyZoneTbl"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.Date"%>
<%@ page import="java.text.SimpleDateFormat"%>

<%	Utility util = Utility.getInstance();
	SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	HttpSession session1							=	request.getSession(false);
	UserProfilesTbl user	=	(UserProfilesTbl)session1.getAttribute("LoginDetails");
	InspectionAssemblyZoneTbl inspectionBean = new InspectionAssemblyZoneTbl();
	DecontaminationZoneTbl decontaminationBean = new DecontaminationZoneTbl();%>
	<head>
		<style>
		html, body {
  overflow-y: auto;
}
</style>
		<script>
			
			<%	TokenProcessor tp		=	TokenProcessor.getInstance();
				tp.saveToken(request);%>
				
				function printPatient(inspectionId) {		
					var queryString 	= 	"";					 
						queryString 		= 	queryString +"inspectionId="+inspectionId+"";   
						MM_openBrWindows('inspectionBarCodeForIssue.jsp?'+queryString,'','width=750,height=900');	
					
				}
				function MM_openBrWindows(theURL,winName,features) { 	
					targetWin 			= 	window.open(theURL,winName,features);
					if(targetWin != null ) {
						targetWin.focus();
					}	
				}

				
				
			function loadValues() {
				<% 	long serverTime 					=	System.currentTimeMillis(); // Get current server time.
						java.util.Date resultdate 			=	new java.util.Date(serverTime);
						String currentDate					=	sdf.format(resultdate);	
						if(request.getAttribute("batchNo") != null && !request.getAttribute("batchNo").equals("")) {
							String batchNo = (String)request.getAttribute("batchNo");
							batchNo = batchNo.replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("'","*-*");%>
							var batchNo1 = '<%=batchNo%>';
							/*while(batchNo1.contains('br/>')  || batchNo1.contains('*-*')) {
								batchNo1 = batchNo1.replace('<br/>', '\n');
								batchNo1 = batchNo1.replace('*-*', "'");
							}*/
							while(batchNo1.indexOf('<br/>') != -1) {
								batchNo1 = batchNo1.replace('<br/>', '\n');
											batchNo1 = batchNo1.replace('*-*', "'");
							}
							document.getElementById("batchNo").value = batchNo1;
							document.getElementById("batchNo").readOnly   = true;
						<%}
				if(request.getAttribute("inspectionBean") != null && !request.getAttribute("inspectionBean").equals("")) {
				inspectionBean = (InspectionAssemblyZoneTbl)request.getAttribute("inspectionBean");%>
				document.getElementById("inspectionId").value		=	'<%=inspectionBean.getInspId()%>';
				<%	if(inspectionBean.getCssdRequestDetailsTbl().getMasterSetTbl()!=null){ 
					System.out.println("raj1"+inspectionBean.getMasterSetTbl().getSetId());%>
					document.getElementById("setId").value		=	'<%=inspectionBean.getCssdRequestDetailsTbl().getMasterSetTbl().getSetId()%>';
					document.getElementById("setId").readOnly   = true;
				<%  }if(inspectionBean.getMasterSetTbl()!=null){ %>
					document.getElementById("setCode").value	=	'<%=inspectionBean.getMasterSetTbl().getSetCode()%>';
					document.getElementById("setCode").readOnly = true;
				<%  }if(inspectionBean.getCssdRequestDetailsTbl().getMasterSetTbl()!=null){ %>
					document.getElementById("setName").value	=	'<%=inspectionBean.getCssdRequestDetailsTbl().getMasterSetTbl().getSetDesc()%>';
					document.getElementById("setName").readOnly   = true;
				<%	}if(inspectionBean.getQty()!=null){%>
					document.getElementById("qty").value	=	'<%=inspectionBean.getQty()%>';
					document.getElementById("qty").readOnly   = true;
				<%}if(inspectionBean.getPerformBy()!=null){%>
					document.getElementById("receivedBy").value	=	'<%=inspectionBean.getPerformBy()%>';
					document.getElementById("receivedBy").readOnly   = true;
				<%}if(user!=null && user.getEmpDetailsTbl()!=null){ %>
					document.getElementById("loginBy").value		=	'<%=user.getUserName()+"-"+user.getEmpDetailsTbl().getFirstName()+" "+user.getEmpDetailsTbl().getLastName()%>';
					document.getElementById("loginBy").readOnly   = true;
				<%  }if(currentDate!=null){ %>
					document.getElementById("operatedDate").value	=	'<%=currentDate%>';	
					document.getElementById("operatedDate").readOnly   = true;
				<%}if(inspectionBean.getNote()!=null){%>
					document.getElementById("note").value	=	'<%=inspectionBean.getNote()%>';
					document.getElementById("note").readOnly   = true;
				<%}if(inspectionBean.getComments()!=null){%>
					document.getElementById("comments").value	=	'<%=inspectionBean.getComments()%>';
					//document.getElementById("comments").readOnly   = true;
				 <%}if(inspectionBean.getCssdRequestDetailsTbl().getRequestId()!=null){%>
				   document.getElementById("requestId").value	=	'<%=inspectionBean.getCssdRequestDetailsTbl().getRequestId()%>';       
			<%   }%>
		
				<%	}else if(request.getAttribute("decontaminationBean") != null && !request.getAttribute("decontaminationBean").equals("")){
				decontaminationBean = (DecontaminationZoneTbl)request.getAttribute("decontaminationBean");%>
				document.getElementById("decontaminationId").value		=	'<%=decontaminationBean.getDecontId()%>';
				<%if(decontaminationBean.getCssdRequestDetailsTbl().getMasterSetTbl()!=null){ 
					System.out.println("raj1"+decontaminationBean.getMasterSetTbl().getSetId());%>
					document.getElementById("setId").value		=	'<%=decontaminationBean.getCssdRequestDetailsTbl().getMasterSetTbl().getSetId()%>';
					document.getElementById("setId").readOnly   = true;
				<%  }if(decontaminationBean.getMasterSetTbl()!=null){ %>
					document.getElementById("setCode").value	=	'<%=decontaminationBean.getMasterSetTbl().getSetCode()%>';
					document.getElementById("setCode").readOnly = true;
				<%  }if(decontaminationBean.getCssdRequestDetailsTbl().getMasterSetTbl()!=null){ %>
					document.getElementById("setName").value	=	'<%=decontaminationBean.getCssdRequestDetailsTbl().getMasterSetTbl().getSetDesc()%>';
					document.getElementById("setName").readOnly   = true;
				<%	}if(decontaminationBean.getQty()!=null){%>
					document.getElementById("qty").value	=	'<%=decontaminationBean.getQty()%>';
					document.getElementById("qty").readOnly   = true;
				<%}if(decontaminationBean.getOperatedBy()!=null){%>
					document.getElementById("receivedBy").value	=	'<%=decontaminationBean.getOperatedBy()%>';
					document.getElementById("receivedBy").readOnly   = true;
				<%}if(user!=null && user.getEmpDetailsTbl()!=null){ %>
					document.getElementById("loginBy").value		=	'<%=user.getUserName()+"-"+user.getEmpDetailsTbl().getFirstName()+" "+user.getEmpDetailsTbl().getLastName()%>';
					document.getElementById("loginBy").readOnly   = true;
				<%  }if(currentDate!=null){ %>
					document.getElementById("operatedDate").value	=	'<%=currentDate%>';	
					document.getElementById("operatedDate").readOnly   = true;
				<%}if(decontaminationBean.getComments()!=null){%>
					document.getElementById("note").value	=	'<%=decontaminationBean.getComments()%>';
					document.getElementById("note").readOnly   = true;
				 <%}if(decontaminationBean.getCssdRequestDetailsTbl().getRequestId()!=null){%>
				   document.getElementById("requestId").value	=	'<%=decontaminationBean.getCssdRequestDetailsTbl().getRequestId()%>';       
			<%   }
			  }%>
		}
		
			
			$(function() {
				$('#fromDate').datepicker({
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
				});
				$('#toDate').datepicker({
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
				});
				// $('#dateOfBirth').datepicker().change(function(){console.log('Kiran');});
			    $('#expiryDate').datepicker({ 
					minDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true
				});			
			});
			
			$(document).ready(function(){
				$("#saveForm").validationEngine();
				<%	if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status"); 
						System.out.println("**************status************"+status);
						if(request.getAttribute("inspectionIds")!= null){
							String inspectionId=request.getAttribute("inspectionIds").toString();
							System.out.println("**************inspectionId************"+inspectionId);%>
							/* alert("inspectionId"+inspectionId); */
							printPatient(<%=inspectionId%>);
					<%	}%>
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Inspection/Assembly', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
				<%	}	%>
				loadValues();
							$('#batchNo').on('keypress', function (e) {
    var ingnore_key_codes = [34, 39,92,96,45,124,126,60,62 ];
    if ($.inArray(e.which, ingnore_key_codes) >= 0) {
        e.preventDefault();
    } else {
        $(".error").hide();
    }
});
	$('#comments').on('keypress', function (e) {
    var ingnore_key_codes = [34, 39,92,96,124,126,60,62 ];
    if ($.inArray(e.which, ingnore_key_codes) >= 0) {
        e.preventDefault();
    } else {
        $(".error").hide();
    }
});
$("#save").click(function(){
	document.getElementById("save").style.pointerEvents = "none";
						 setTimeout(function () {          
                         document.getElementById("save").style.pointerEvents = "unset";
						}, 2000);
});
				
			});
			
			
			$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#setName" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchCssdMaterials",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 350
						});					
						},		
					select: function( event, ui ) {
						$(" #setId ").val( ui.item.id );
						$(" #setName ").val( ui.item.name );
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("setName").value='';
							document.getElementById("setId").value='';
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
			$(function () {
				$("#add").click(function() {
				 if(document.getElementById("setId").value==""){
					 jQuery.blockUI({ 
							theme:     true, 
							title:    'Request Cssd', 
							message:  "Please Select SetId", 
							timeout:   2000 
							});
						return false;
					 }		
					if(document.getElementById("setId").value !="") {
						var setId	=	document.getElementById("setId").value;
						var oTable1 = $("#cssdMaterialTbl").dataTable();
						oTable1.fnDestroy();
						oTable		=	$("#cssdMaterialTbl").dataTable({
													"bServerSide": true,
													"sAjaxSource": "cssdWlAction.do?dispatch=searchCssdMaterials&setId="+setId,
													"bProcessing": true,
													"sPaginationType": "full_numbers",
													"bJQueryUI": true,
													"aoColumns": [	{	"sName":"Sno"},
																	{	"sName":"Details"},
																	{  "sName": "Reference" },
																	{  "sName": "quantity" }
												
																]
													
										} );
						
					}
				});
			});
		function getExpDate(str)	{
		var packageType	  		=	str;
		//fieldName	 		= 	expDate;		
		xmlHttp				=	GetXmlHttpObject();
		if(xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url1        =   "ajaxAction.do?dispatch=getExpDateFromPkgTbl&packageType="+packageType;
			xmlHttp.onreadystatechange	=	dateChanged;
			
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
	function GetXmlHttpObject() {
		var xmlHttp			=	null;
		try {
			// Firefox, Opera 8.0+, Safari
			xmlHttp			=	new XMLHttpRequest();
		}catch(e){
			// Internet Explorer
			try{
				xmlHttp		=	new ActiveXObject("Msxml2.XMLHTTP");
			}catch(e){
				//alert("Microsoft.XMLHTTP");
				xmlHttp		=	new ActiveXObject("Microsoft.XMLHTTP");
			}
		}	
		return xmlHttp;
	}
	function dateChanged(){
		if (xmlHttp.readyState==4) { 
			var results												=	xmlHttp.responseText;	
			if(results!=null){
				document.getElementById('expiryDate').value											=	results;
				//var items											=	results.childNodes[0].nodeValue.split(":");
			}
			jQuery.unblockUI();	
		}
	}
			function set(target){
				document.saveForm.dispatch.value=target;
				$('#saveForm').trigger('submit');				
			}
			function calculateTime() {
			   var startTime = $('#startTime').val();
			   var endTime = $('#endTime').val();

			   var startTimeArray = startTime.split(":");
			   var startInputHrs = parseInt(startTimeArray[0]);
			   var startInputMins = parseInt(startTimeArray[1]);

			   var endTimeArray = endTime.split(":");
			   var endInputHrs = parseInt(endTimeArray[0]);
			   var endInputMins = parseInt(endTimeArray[1]);

			   var startMin = startInputHrs*60 + startInputMins;
			   var endMin = endInputHrs*60 + endInputMins;

			   var result;

			   if (endMin < startMin) {
				   var minutesPerDay = 24*60; 
				   result = minutesPerDay - startMin;  // Minutes till midnight
				   result += endMin; // Minutes in the next day
			   } else {
				  result = endMin - startMin;
			   }

			   var minutesElapsed = result % 60;
			   var hoursElapsed = (result - minutesElapsed) / 60;
			   var elapsedTime = hoursElapsed + ":" + (minutesElapsed < 10 ? '0'+minutesElapsed : minutesElapsed)
			  // alert ( "Elapsed Time : " + hoursElapsed + ":" + (minutesElapsed < 10 ?
				//		'0'+minutesElapsed : minutesElapsed) ) ;
				console.log(elapsedTime);
				if(elapsedTime === "0:00")
				{
					jQuery.blockUI({ 
						theme:     true, 
						message:  'Start and End time should not be same', 
						timeout:   2000 
					});
					$("#endTime").val("");
				} else if(minutesElapsed > 15)
				{
					jQuery.blockUI({ 
						theme:     true, 
						message:  'End Time should not be greater than 15 minutes', 
						timeout:   2000 
					});
					$("#endTime").val("");
				}
			}
			function enable(val){
				if(val=='No'){
					//document.getElementById('passRow').style.display = "table-row";
					document.getElementById('passRow').style.display = "none";
					document.getElementById("yes").checked = false;
				}else{
					document.getElementById('passRow').style.display = "table-row";
					//document.getElementById('passRow').style.display = "none";
					document.getElementById("no").checked = false;
				}
			}	
		</script>		
	</head>
	<body>	
	<div id="content">            
        <div id="wrapper">
			<div style="" id="titletxt">
               <h3>Inspection/Assembly Zone</h3> 
            </div>
			<form id="saveForm" name="saveForm" action="cssdWlAction.do" method="post" >
				<table width="100%" border="0">
						<td colspan="2"> 
							
						<table width="100%" border="0">
						
								<tr >
									<td  width="25%" align="right">Set Name </td>
									<td  width="25%" ><input type="text" id="setName" name="setName" style="text-transform:capitalize;"  class="input_field_medium validate[required,maxSize[40]]" maxlength="40" /> 
									<input type="button" name="add" id="add" value="Fetch"></td>
									<td width="25%" align="right">Rejected by</td>
									<td  width="25%" ><input type="text" id="receivedBy" name="receivedBy"  style="text-transform:capitalize;"   /> </td>
													
								</tr>
								<tr>
									<td  width="25%" align="right">Set Code </td>
									<td  width="25%"> <input type="hidden" id="setId" name="setId" style="text-transform:capitalize;" /> <input type="text" id="setCode" name="setCode" style="text-transform:capitalize;" /></td>
									<td width="25%" align="right">Performed By</td>
									<td  width="25%" ><input type="text" id="loginBy" name="loginBy"  style="text-transform:capitalize;"  /></td>
									
									<td></td>
								</tr>
								<tr>
									<td   align="right">Qty</td>
									<td  width="25%"> <input type="text" id="qty" name="qty" style="text-transform:capitalize;" /> </td>
									<td  width="25%" align="right">Operated Date & Time</td>
									<td  width="25%"><input type="text" id="operatedDate" name="operatedDate"  style="text-transform:capitalize;" /></td>
										  
									<td></td>
								</tr>
							
								<tr>
									<td align="right">Comments <span class="mandatory">*</span></td>
									<td  width="3%"> <textarea id="comments" name="comments"  class="input_field_medium validate[required,maxSize[40]]" cols="17" rows="3" style="text-transform:capitalize;"></textarea> 
									<td align="right">Note</td>
									<td><textarea id="note" name="note" cols="17" rows="3" style="text-transform:capitalize;"   readOnly ></textarea></td>
									<td></td>
								</tr>
								<tr>
									<td colspan="3" align="right"> Quality Inspected <span class="mandatory">*</span></td>
									<td colspan="2" >
										<input type="radio" id= "yes" value="Yes" name="status" onclick="enable(this.value)" class="input_field validate[required]" >
										<label for = "form1_no" >Yes</label>
										<input type="radio" id= "no" value="No" name="status" onclick="enable(this.value)" class="input_field validate[required]" >
										<label for = "form2_yes" >No</label>
								</td>
								</tr>
								<tr id="passRow" style="display:none">
									<td colspan="6">
										<table width="100%" >
											<tr>
												<td width="76%"  align="right" >Qty Indicator<span class="mandatory">*</span></td>
												<td  width="24%" >
												<select name="qtyIndicator" id="qtyIndicator" class="input_field_mdropdown validate[required]" maxlength="40" />	
												<option  value="">Select</option>
												<% 		try {
																Hashtable ht		= 	util.getMasterIndicator();
																	ArrayList listOfIds =	(ArrayList) ht.get("Ids");
																	String  id			=   "";
																	String desc			=	"";
																	for(int i=0;i<listOfIds.size();i++) {
																		id 				= listOfIds.get(i).toString();
																		desc 			= 	ht.get(id).toString();%>
																		<option value="<%=id%>" > 
																		<%=desc.toUpperCase()%>
																		</option>			 
													<%				}
																}
															 catch(Exception ex) {
																ex.printStackTrace();
															} 	%>
												</select>									
												</td>
											</tr>
											<tr>
												<td  width="76%" align="right">Packaging type<span class="mandatory">*</span></td>
												<td  width="24%" >
												<select name="packageType" id="packageType" class="input_field_mdropdown validate[required]" onChange="getExpDate(this.value)">	
												<option  value="">Select</option>
											<% 		try {
													Hashtable ht		= 	util.getMasterPackaging();
													ArrayList listOfIds =	(ArrayList) ht.get("Ids");
													String  id			=   "";
													String desc			=	"";
													for(int i=0;i<listOfIds.size();i++) {
															id 				= listOfIds.get(i).toString();
															desc 			= 	ht.get(id).toString();%>
													<option value="<%=id%>" > <%=desc.toUpperCase()%></option>			 
											<%	 	}
												}
												catch(Exception ex) {
												ex.printStackTrace();
												} 	%>
												</select>
												</td>
											</tr>
											<tr>
												<td  width="76%" align="right">Expiry Date</td>
												<td width="24%"><input align="left" type="text" id="expiryDate" name="expiryDate"  style="text-transform:capitalize;pointer-events: none;" class="input_field_medium validate[required,maxSize[40]]" maxlength="40" readOnly /></td>
											</tr>
											<tr>
												<td  width="76%" align="right">Batch No.<span class="mandatory">*</span></td>
												<!-- <td  width="24%"> <input type="text" id="batchNo" name="batchNo" style="text-transform:capitalize;" class="input_field_mdropdown validate[required]" />
												</td>-->
												<td width="24%"><textarea id="batchNo" name="batchNo"  cols="17" readOnly ></textarea></td>
											</tr>
										</table>
									</td>
								</tr>
								 <tr height="auto">
						            <td colspan="2" valign="top">
						            	<table id="cssdMaterialTbl" width="100%">
							            	<thead>
									          <tr class="hder" >
										      <th>SNo</th>
										      <th>Details</th>
										      <th>Reference</th>
										      <th>Quantity</th>
									        </tr>
								          </thead>
										  <input name="matTblLength" id="matTblLength" type="hidden" value="0" />
							        </table>
						          </td>
								</tr>
						</table> 
				</table><br><br><br>
				<table width="100%">
					<tr>
						<th class="tblFooters" align="right" colSpan="4">
							&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;
							<input type="submit" name="save" id="save" value="Save" onClick="set('saveInspection');">
							<input type="hidden" name="dispatch" id="dispatch"/>
							<input type="hidden" name="requestId" id="requestId"/>
							<input type="hidden" name="inspectionId" id="inspectionId"/>
							<input type="hidden" name="decontaminationId" id="decontaminationId"/>
						</th>
					</tr>
				</table>
			</form>	
			
		</div>
	</div>
	</body>