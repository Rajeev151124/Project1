<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@page import="com.cgsl.neura.bean.CssdRequestDetailsTbl"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.Date"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%	Utility util = Utility.getInstance();
	SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	SimpleDateFormat upSdf=new SimpleDateFormat("dd/MM/yyyy");
	HttpSession session1							=	request.getSession(false);
	UserProfilesTbl user	=	(UserProfilesTbl)session1.getAttribute("LoginDetails");	
	ArrayList<CssdRequestDetailsTbl> sendList = null;%>
	<head>
		<style>
			#linkColor{
				color:#6A5ACD;
			}
		</style>
		<style>
		html, body {
  overflow-y: auto;
}
</style>
		<script type="text/javaScript" src="js/ajax.js"></script>
		<script type="text/javascript" src="js/validations.js"></script>
		<script>
		
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
		
		$(document).ready(function(){
				$("#saveForm").validationEngine();
				<%	if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status");  %>
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Return sets', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
				<%	}
					if(request.getAttribute("buttonText") != null) {%>
						document.getElementById("usedQtyId").style.display	=	"none";
						document.getElementById("ReturnedId").style.display	=	"none";
						document.getElementById("ReturnedIdBy").style.display	=	"none";
						document.getElementById("requestedId").style.display	=	"none";
						document.getElementById("requestedIdBy").style.display	=	"none";
						document.getElementById("issuedId").style.display	=	"none";
						document.getElementById("issuedIdBy").style.display	=	"none";
					<%}%>
				loadValues();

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
$("#recallSent").click(function(){
	document.getElementById("recallSent").style.pointerEvents = "none";
						 setTimeout(function () {          
                         document.getElementById("recallSent").style.pointerEvents = "unset";
						}, 2000);
});
			});
		
		
		function loadValues() {
					<% 	long serverTime 					=	System.currentTimeMillis(); // Get current server time.
						java.util.Date resultdate 			=	new java.util.Date(serverTime);
						String currentDate					=	sdf.format(resultdate);		
						if(request.getAttribute("itemBean") != null && !request.getAttribute("itemBean").equals("")) {
							sendList = (ArrayList<CssdRequestDetailsTbl>)request.getAttribute("itemBean");
							for(CssdRequestDetailsTbl sendTbl:sendList){System.out.println("------sendList-----------"+sendList);
									if(sendTbl.getMasterSetTbl()!=null){ %>
										document.getElementById("setId").value		=	'<%=sendTbl.getMasterSetTbl().getSetId()%>';
										document.getElementById("setId").readOnly   = true;
								<%	}if(sendTbl.getMasterSetTbl()!=null){ %>
										document.getElementById("setCode").value		=	'<%=sendTbl.getMasterSetTbl().getSetCode()%>';
										document.getElementById("setCode").readOnly   = true;
								<%  }if(sendTbl.getMasterSetTbl()!=null){System.out.println("shravani"+sendTbl.getMasterSetTbl().getSetDesc()); %>
										document.getElementById("setName").value	=	'<%=sendTbl.getMasterSetTbl().getSetDesc()%>';
										document.getElementById("setName").readOnly   = true;
								<% 	}if(sendTbl.getMasterNursingStationTbl()!=null){ System.out.println("shravani dep"+sendTbl.getMasterNursingStationTbl().getNursingStationId()); %>
										$("#departmentName option[value='<%=sendTbl.getMasterNursingStationTbl().getNursingStationId()%>']").attr("selected",true);
									  	$("#departmentName option[value!='<%=sendTbl.getMasterNursingStationTbl().getNursingStationId()%>']").attr("disabled","disabled");
								<%	}if(sendTbl.getMasterSterilizationTbl()!=null){%>
										document.getElementById("typeSterilizationDesc").value	=	'<%=sendTbl.getMasterSterilizationTbl().getSterlDesc()%>';
										document.getElementById("typeSterilizationDesc").readOnly   = true;		
								<%	}if(sendTbl.getRequestQty()!=null){%>
										document.getElementById("requiredQty").value	=	'<%=sendTbl.getRequestQty()%>';
										document.getElementById("requiredQty").readOnly   = true;
								<%}
								if(sendTbl.getIssuedQty()!=null){%>
									document.getElementById("issuedQty").value	=	'<%=sendTbl.getIssuedQty()%>';
									document.getElementById("issuedQty").readOnly   = true;
								<%}
								if(sendTbl.getBatchNo()!=null){
									String batchNo	=	"";
									batchNo = sendTbl.getBatchNo().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("'","*-*");%>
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
								if(sendTbl.getRequestBy()!=null){%>
									document.getElementById("requestedBy").value	=	'<%=sendTbl.getRequestBy()%>';
									document.getElementById("requestedBy").readOnly   = true;
								<%}
								if(sendTbl.getIssuedBy()!=null){%>
									document.getElementById("issuedBy").value	=	'<%=sendTbl.getIssuedBy()%>';
									document.getElementById("issuedBy").readOnly   = true;
								<%}
								if(user!=null && user.getEmpDetailsTbl()!=null){ %>
								//Modified by srikar for (WARD WISE SET DETAIL REPORT Received by name is not displaying fully.)
									document.getElementById("loginBy").value		=	'<%=user.getUserName()+"-"+user.getEmpDetailsTbl().getFirstName()+" "+user.getEmpDetailsTbl().getLastName()%>';//End 
									document.getElementById("loginBy").readOnly   = true;
								<%}
								 if(sendTbl.getRequestId()!=null){%>
								   document.getElementById("requestId").value	=	'<%=sendTbl.getRequestId()%>'; 
								<%}
							}		
					}%>
		    }
		
			$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#setName" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchReceiveMaterials",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 600
						});					
						},		
					select: function( event, ui ) {
						$(" #id").val( ui.item.id);
						$(" #setName").val( ui.item.name);
						$(" #deptName").val( ui.item.deptName);
						$(" #requestedBy").val( ui.item.requestBy);
						$(" #requiredQty").val( ui.item.requiredQty);
						$(" #issuedBy").val( ui.item.issuedBy);
						$(" #issuedQty").val( ui.item.issuedQty);
						$(" #batchNo").val( ui.item.batchNo);
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("setName").value='';
							document.getElementById("id").value='';
							document.getElementById("deptName").value='';
							document.getElementById("requestedBy").value='';
							document.getElementById("requiredQty").value='';
							document.getElementById("issuedBy").value='';
							document.getElementById("issuedQty").value='';
							document.getElementById("batchNo").value='';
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
													"sAjaxSource": "requestCssdAction.do?dispatch=searchCssdMaterials&setId="+setId,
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
			function chkQty(){
				var issuedQuant	=	document.getElementById("issuedQty").value;
				var usedquant	=	document.getElementById("usedQty").value;
				var nonusedQty	= 	document.getElementById("nonusedQty").value;
				var totalQty	=	parseInt(usedquant)+parseInt(nonusedQty);
				if(parseInt(totalQty)>parseInt(issuedQuant)){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Return For Set', 
						message:  'Sum of Used Qty and non used Qty should be less than Issued Quantity ', 
						timeout:   3000 
					});
					//document.getElementById("issuedqty").value="";
					document.getElementById("save").disabled=true;
					return false;
				}else if(parseInt(totalQty)<parseInt(issuedQuant)){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Return For Set', 
						message:  'Sum of Used Qty and non used Qty should be less than Issued Quantity ', 
						timeout:   3000 
					});
					document.getElementById("save").disabled=true;
					//document.getElementById("issuedqty").value="";
					return false;
				}
				else{
					document.getElementById("save").disabled=false;
				}
				
			}
			function set(target){
				document.saveForm.dispatch.value=target;
				$('#saveForm').trigger('submit');				
			}
			function Validate(event) {
                var regex = new RegExp("[0-9]");
                var key = String.fromCharCode(event.charCode ? event.which : event.charCode);
                if (!regex.test(key)) {
                        event.preventDefault();
                        return false;
                }
            }
					function Calculation() {
						var aRow1 = document.getElementById('issuedQty').value;
						var aRow2 = document.getElementById('usedQty').value;
						if (aRow1 !== "" && aRow2 !== "") {
							var issued = parseFloat(aRow1);
							var used = parseFloat(aRow2);
							if (isNaN(issued) || isNaN(used)) {
								//alert("Please enter valid numbers.");
								return;
							}
							if (used > issued) {
								alert("Used quantity cannot be greater than issued quantity.");
								document.getElementById('usedQty').value = "";
								document.getElementById('nonusedQty').value = "";
								return;
							}
							var nonUsed = issued - used;
							if (!isNaN(nonUsed)) {
								document.getElementById('nonusedQty').value = nonUsed;
							}
						} else {
							if (aRow2 === "") {
								document.getElementById('nonusedQty').value = "";
							}
						}
					}

		</script>		
	</head>
	<body>	
		<div id="content">            
         <div id="wrapper">
			<div style="" id="titletxt">
               <%	if(request.getAttribute("buttonText") != null) {	%> 
						<h3>Recall set Send To Cssd</h3> 
						   										   
			  <% 	}else{%>
						<h3>Return To Cssd</h3>
									
			 <% 	}%>   
            </div>
		
            <form id="saveForm" name="saveForm" action="departmentNursingWLAction.do" method="post" >
				<table width="100%" border="0">
					<td colspan="2"> 
								<table width="100%">
									<tbody>
										<tr align="left">
										</tr>
									</tbody>
								</table>    
								<table width="100%">
									<tr >
										<td width="50%" align="right">
											<span class="mandatory"></span>
										</td>
										
									</tr>  
								</table>
						<table width="100%" border="0">
								<tr>
									<td  width="25%" align="right">Set Name</td>
									<td  width="25%" ><input type="text" id="setName" name="setName"  /> 
									<input type="button" name="add" id="add" value="Fetch"></td>
									<td></td>
									<td width="25%" align="right">Ward Name</td>
									<td  width="25%" >
										<select name="departmentName" id="departmentName" class="input_field_mdropdown validate[required]">	
											<option  value="">Select</option>
											<% try {	    
												Hashtable ht		= 	util.getWardNames();
												ArrayList listOfIds =	(ArrayList) ht.get("Ids");
												String  id			=   "";
												String desc			=	"";
												for(int i=0;i<listOfIds.size();i++) {
													id 				= listOfIds.get(i).toString();
													desc 			= 	ht.get(id).toString();%>
													<option value="<%=id%>" > <%=desc%></option>
											<%	}
										} catch (Exception e) {
											e.printStackTrace();
										} 	%>
										</select>								
									</td>				
								</tr>
								 <tr>
									<td  width="25%" align="right">Set Id </td>
									<td  width="25%" ><input type="hidden" id="setId" name="setId" /> <input type="text" id="setCode" name="setCode" class="input_field_medium validate[required,maxSize[40]]" maxlength="40" readOnly /> </td>
									<td></td>
									<td  width="25%" align="right">Type Of Sterilization<span class="mandatory">*</span> </td>
									<td  width="25%" ><input type="hidden" id="typeSterilization" name="typeSterilization"   readOnly /> <input type="text" id="typeSterilizationDesc" name="typeSterilizationDesc"  class="input_field_medium validate[required,maxSize[40]]" maxlength="40"  style="text-transform:capitalize;" readOnly  /></td>
									
									
								</tr>
								<tr>
									<td   align="right">Req.Quantity</td>
									<td  width="25%" ><input type="text" id="requiredQty" name="requiredQty" /> </td>
									<td></td>
									<td id="requestedId" width="25%" align="right">Requested By</td>
									<td id="requestedIdBy" width="25%"> <input type="text" id="requestedBy" name="requestedBy"  /> </td>
									<%	if(request.getAttribute("buttonText") != null) {	
											%>
											
												<td width="25%" align="right">Recall By</td>
												<td width="25%" ><input type="text" id="loginBy" name="loginBy" /> </td>
										  
																					
								<% 		
								    } %>
								</tr>
								
								<tr>	
									<td   align="right">Issued Quantity</td>
									<td  width="25%" ><input type="text" id="issuedQty" name="issuedQty" /> </td>
									<td></td>
									<td  id="issuedId" align="right">IssuedBy</td>
									<td  id="issuedIdBy" width="25%" ><input type="text" id="issuedBy" name="issuedBy" /> </td>
								</tr>
								<tr id ="usedQtyId">	
									<td   align="right">Used Quantity<span class="mandatory">*</span></td>
									<td  width="25%" ><input type="text" id="usedQty" name="usedQty" class="input_field validate[required,custom[integer]]" maxlength='5' onkeypress="return Validate(event)" onblur="Calculation()" /> </td>
									<td></td>
									<td  align="right">Non Used Quantity<span class="mandatory">*</span></td>
									<td  width="25%" ><input type="text" id="nonusedQty" name="nonusedQty" Onblur="chkQty();" class="input_field validate[required,custom[integer]]" maxlength='5' readOnly /></td>
								</tr>
								<tr>
										<td width="25%" align="right">Batch No.</td>
										<!-- <td  width="25%" ><input type="text" id="batchNo" name="batchNo"   /> </td>-->
										<td width="25%"><textarea id="batchNo" name="batchNo"  cols="17.5" readOnly ></textarea></td>
										<td></td>
										<td id ="ReturnedId" width="25%" align="right">Returned By</td>
										<td id="ReturnedIdBy" width="25%" ><input type="text" id="loginBy" name="loginBy"   /> </td>
								</tr>
								<%	if(request.getAttribute("buttonText") != null) {	
											%>
											<tr>
												<td width="25%" align="right">Comments<span class="mandatory">*</span></td>
												<td width="25%" ><textarea id="comments" name="comments" cols="17" rows="3" class="input_field_medium validate[required]"  ></textarea>
										   </tr>
																					
								<% 		
								    } %>
								 <tr height="auto">
						            <td colspan="2" valign="top">
						            	<table id="cssdMaterialTbl" width="100%">
												<thead>
												  <tr class="hder" >
												  <th>S.No</th>
												  <th>Details</th>
												  <th>Reference</th>
												  <th>Quantity</th>
												</tr>
											  </thead>
										</table>
									</td>
					          </tr>
						</table>
					</td>
				</table>
				<br><br><br>
				<table width="100%">
					
					<tr>
						<th class="tblFooters" align="right" colSpan="4">
						&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;
						<%	if(request.getAttribute("buttonText") != null ) {	
								if(request.getAttribute("buttonText").equals("Issued")){
								
								}else{%>
									<input type="submit" name="recallSent" id="recallSent" value="RecallSent" onclick="set('saveRecallToCSSD')" /> 
							<%	}
							} else {%>
								<input type="button" name="save" id="save" value="Save" onClick="set('saveReturnToCSSD');">
						<%	}%>	
						<input type="hidden" name="requestId" id="requestId"/>	
						<input type="hidden" name="dispatch" id="dispatch"/>
						</th>
					</tr>
				</table>
			</form>	
		</div>
	</body>