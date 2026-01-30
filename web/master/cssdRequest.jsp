<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.Date"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="com.cgsl.neura.bean.CssdRequestDetailsTbl"%>
<%@ page import="com.cgsl.neura.bean.MasterSetTbl"%>
<%@ page import="com.cgsl.neura.bean.MasterFromStoreTbl"%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.CssdRequestDetailsTbl" scope="page" />
<%	Utility util = Utility.getInstance();
	SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	SimpleDateFormat upSdf=new SimpleDateFormat("dd/MM/yyyy");
	//ServletContext sc		=	application.getServletContext();
	ArrayList<CssdRequestDetailsTbl> requestList = new ArrayList<CssdRequestDetailsTbl>();	%>
	<head>
		<style>
		html, body {
		overflow-y: auto;
		}
	</style>
		<script>
			function closeWin(){
					if(wind && wind.open() && !wind.closed)wind.close();
				}
				$(document).ready(function(){
					$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
					<%	if(request.getAttribute("status") != null) {
							String status 	=	(String) request.getAttribute("status");  %>
							jQuery.blockUI( { 
								theme:     true, 
								title:    'Issued Cssd', 
								message:  '<%=status%>', 
								timeout:   2000 
							});
					<%	}	%>
					loadValues();
					$('#comments').on('keypress', function (e) {
    var ingnore_key_codes = [34, 39,92,96, 124,126,60,62 ];
    if ($.inArray(e.which, ingnore_key_codes) >= 0) {
        e.preventDefault();
    } else {
        $(".error").hide();
    }
});
$("#issue").click(function(){
	document.getElementById("issue").style.pointerEvents = "none";
						 setTimeout(function () {          
                         document.getElementById("issue").style.pointerEvents = "unset";
						}, 2000);
});


if("<%=request.getAttribute("buttonText")%>"=="RecallSucess" || "<%=request.getAttribute("buttonText")%>"=="Recall"){
				document.getElementById("issue").style.display="none";
			}

				});
			
			function loadValues() {
				<% if(request.getAttribute("requestCssdDisplay") != null && !request.getAttribute("requestCssdDisplay").equals("")) {
						requestList = (ArrayList<CssdRequestDetailsTbl>)request.getAttribute("requestCssdDisplay");
						for(CssdRequestDetailsTbl requestSetBean:requestList){
							if(requestSetBean.getMasterSetTbl().getSetId()!=null){ %>
								document.getElementById("setId").value		=	'<%=requestSetBean.getMasterSetTbl().getSetId()%>';
								document.getElementById("setId").readOnly   = true;
							<%	}if(requestSetBean.getMasterSetTbl()!=null){ %>
								document.getElementById("setCode").value		=	'<%=requestSetBean.getMasterSetTbl().getSetCode()%>';
								document.getElementById("setCode").readOnly   = true;
							<%  }if(requestSetBean.getSetName()!=null){ %>
								document.getElementById("setName").value	=	'<%=requestSetBean.getSetName()%>';
								document.getElementById("setName").readOnly   = true;
							<% 	}if(requestSetBean.getMasterNursingStationTbl().getNursingStationDesc()!=null){ %>
								$("select[name='departmentName'] option[value='<%=requestSetBean.getMasterNursingStationTbl().getNursingStationId()%>']").attr("selected", true);
								$("select[name='departmentName'] option[value!='<%=requestSetBean.getMasterNursingStationTbl().getNursingStationId()%>']").attr("disabled","disabled");
							<%	}if(requestSetBean.getRequestQty()!=null){%>
								document.getElementById("quantity").value	=	'<%=requestSetBean.getRequestQty()%>';
								document.getElementById("quantity").readOnly   = true;
							<%}if(requestSetBean.getComments()!=null){%>
								document.getElementById("note").value	=	'<%=requestSetBean.getComments()%>';
								document.getElementById("note").readOnly   = true;
							<%}if(requestSetBean.getRequestBy()!=null){%>
								document.getElementById("requestedBy").value	=	'<%=requestSetBean.getRequestBy()%>';
								document.getElementById("requestedBy").readOnly   = true;
							<%}if(requestSetBean.getMasterSterilizationTbl()!=null){%>
							  document.getElementById("typeSterilizationDesc").value	=	'<%=requestSetBean.getMasterSterilizationTbl().getSterlDesc()%>';
								document.getElementById("typeSterilizationDesc").readOnly   = true;
							<%}if(requestSetBean.getRequestId()!=null){%>
							   document.getElementById("requestId").value	=	'<%=requestSetBean.getRequestId()%>';       
							<% }if(requestSetBean.getCheckFlag()!=null){%>
							   document.getElementById("checkId").style.display	=	"none";       
							<% }
						}
					}%>
						
			}	
			//sohaib
			$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
			$('#save').live('click', function (event) {
				var flag = $("#saveForm").validationEngine('validate');
					if(document.getElementById("setId").value=='' || document.getElementById("setName").value==''|| document.getElementById("departmentName").value=='' || document.getElementById("typeSterilization").value=='' || document.getElementById("quantity").value=='' ){
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Request Cssd', 
							message:  "Please Select Mandatory Field", 
							timeout:   2000 
							});
							return false;
					}
						if(flag){
							document.getElementById("save").disabled = true;
							var jqxhr = $.post("requestCssdAction.do?dispatch=saveCssdRequest",$("#saveForm").serialize(), {type: "data",success: function (data) {	}	})
										.done(function(responseText) { 
											var temp	=	responseText.split("$");
												jQuery.blockUI( { 
													theme:     true, 
													title:    'Request Cssd', 
													message:  "Cssd Request Raised with Request Number :"+responseText, 
													timeout:   2000 
												});
												//var timer=setInterval(function () {Timer()}, 2000);
												document.getElementById("save").disabled = false;
												$('#saveForm')[0].reset();
												$("#cssdMaterialTbl").empty();
										}) 
						}else{
						document.getElementById("save").disabled = false;
						}
				
			});
		
			$(function() {
				var validOptions = ["'","|","\\","~","`"];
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
							$(" #setCode ").val( ui.item.code );
							$(" #setName ").val( ui.item.name );
							$(" #typeSterilizationDesc ").val( ui.item.ster );
							$(" #typeSterilization ").val( ui.item.sterId );
							return false;
						},
						change: function( event, ui ) {
							if(ui.item==null){
								document.getElementById("setName").value='';
								document.getElementById("setCode").value='';
								document.getElementById("setId").value='';
								document.getElementById("typeSterilization").value='';
								document.getElementById("typeSterilizationDesc").value='';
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
						.append( "<a>" + item.code + "-" + item.name +"</a>" )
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
										var myTable=$('#cssdMaterialTbl').dataTable();                          
				                        $('.dataTables_filter input')
				                              .unbind('keyup change')
				                              .bind('keyup change', function(e){
				                                      if( /[']/.test($(this).val()) ) {                                                
				                                              $(this).val("");
				                                              return false;
				                                      }else {
				                                              myTable.fnFilter($(this).val());
				                                      }
				                          });
					}
				});
			});
			function chkQty(){
				var quant	=	document.getElementById("quantity").value;
				var issuedQuant=	document.getElementById("issuedqty").value;
				if(issuedQuant<=0){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Request For Set', 
						message:  'Issued Quantity should not be zero ', 
						timeout:   2000 
					});
					document.getElementById("issue").disabled=true;
					return false;
				}else if(parseInt(issuedQuant)>parseInt(quant)){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Request For Set', 
						message:  'Issued Quantity should be less than RequestedQuantity ', 
						timeout:   2000 
					});
					//document.getElementById("issuedqty").value="";
					document.getElementById("issue").disabled=true;
					return false;
				}else
				{
					document.getElementById("issue").disabled=false;
				}
				getBatchNo();		
			} 
			function chkQty1(){
				var quant	=	document.getElementById("quantity").value;
				if(quant<=0){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Request For Set', 
						message:  'Quantity should not be zero ', 
						timeout:   2000 
					});
					document.getElementById("save").disabled=true;
					return false;
					
				}
				else
				{
					document.getElementById("save").disabled=false;
				}
					
			}
		
		
			function getBatchNo(){
				var setId = document.getElementById('setId').value;
				var issuedqty = document.getElementById('issuedqty').value;	
				var jqxhr = $.post("ajaxAction.do?dispatch=getCssdBatchNo&setId="+setId+"&issuedqty="+issuedqty, $( "#saveForm" ).serialize(),{type: "data",success: function (data) {	}	})
			
				.done(function(responseText) {	
					if(responseText!=""){
						if(responseText.startsWith("Available")){
							jQuery.blockUI( { 
								theme:     true, 
								title:    'Issue For Set', 
								message:  responseText, 
								timeout:   3000 
							});
							document.getElementById('issuedqty').value='';
							return false;
						}else{
							document.getElementById('batchNo').value = responseText;
							document.getElementById('batchNo').readOnly = true;
						}
					}else{
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Issue For Set', 
							message:  'There is no stock for this Set', 
							timeout:   3000 
						});
						document.getElementById("issue").disabled = true;
						return false;
					}
				}) 
					
			}
			function resetServiceValues(){
				document.getElementById("departmentName").value='';
				document.getElementById("departmentName").readOnly=false;
			}
			function alphanumeric(inputtxt)  
			{   
				var letters = /^[0-9a-zA-Z]+$/;  
				if(inputtxt.value.match(letters))  
				{  
				alert('Your registration number have accepted : you can try another');  
				document.form1.requestedBy.focus();  
				return true;  
				}  
				else  
				{  
				alert('Please input alphanumeric characters only');  
				return false;  
				}  
			} 
			
			function Set(target){
				if( document.getElementById("issuedqty").value==""){
					jQuery.blockUI({
							theme:     true, 
							title:    'Request Cssd', 
							message:  "Please Select Issued Quantity", 
							timeout:   2000 
					});
				}else{
				   document.saveForm.dispatch.value=target;		
				   $('#saveForm').trigger('submit');	
				}					
			}
			function resetServiceValuess(){
				location.reload();
			}
			
		</script>		
	</head>
	<body>	
		<div id="content">            
			<div id="wrapper">
			<div style="" id="titletxt">
               <%	if(request.getAttribute("buttonText") != null) {	%> 
						<h3>Issue Items</h3> 
						   										   
			  <% 	}else{%>
						<h3>Request For Set</h3>
									
			 <% 	}%>    
            </div>
			<form id="saveForm" name="saveForm" action="requestCssdAction.do" method="post">
				<table width="100%" border="0">
					<table width="100%" border="0">
						<tr>
							<td  width="25%" align="right">Set Name<span class="mandatory">*</span> </td>
							<td  width="25%" ><input type="text" id="setName" name="setName" style="text-transform:capitalize;"  class="input_field_medium validate[required,maxSize[40]]" maxlength="40" /> 
							<input type="button" name="add" id="add" value="Fetch"></td>
							<td width="25%" align="right">Ward Name<span class="mandatory">*</span></td>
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
									}catch (Exception e) {
										e.printStackTrace();
									} 	%>
								</select>
							</td>
						</tr>
						<tr>
							<td  width="25%" align="right">Set Code<span class="mandatory">*</span> </td>
							<td  width="25%" ><input type="hidden" id="setId" name="setId"  /> <input type="text" id="setCode" name="setCode" class="input_field_medium validate[required,maxSize[40]]" maxlength="40" readOnly /> </td>
							<td  width="25%" align="right">Type of Sterilization<span class="mandatory">*</span> </td>
							<td  width="25%" ><input type="hidden" id="typeSterilization" name="typeSterilization"    readOnly /> <input type="text" id="typeSterilizationDesc" name="typeSterilizationDesc"  class="input_field_medium validate[required,maxSize[40]]" maxlength="40" style="text-transform:capitalize;" readonly  /></td>
						</tr>
						<tr>
							<td  width="25%" align="right">Quantity<span class="mandatory">*</span> </td>
							<!--sohaib-->
							<td  width="25%" ><input type="text" id="quantity" name="quantity" style="text-transform:capitalize;"  class="input_field_medium validate[required,custom[onlyNumbers],maxSize[3]]" maxlength="3" Onblur="chkQty1();" oninput="this.value = this.value.replace(/[^0-9]/g, '');"/> </td>
							<td  width="25%" align="right">Requested By </td>
								<%	 String username			=	"";	
									 String name				=	"";
									 String designation		=	"";
									 HttpSession userses		=	request.getSession(false);
									 UserProfilesTbl user	=	(UserProfilesTbl)userses.getAttribute("LoginDetails");
									 if(user != null) {
										 username 			=	user.getUserName();
										 name 				= user.getEmpDetailsTbl().getFirstName()+" "+user.getEmpDetailsTbl().getMiddleName()+ " "+user.getEmpDetailsTbl().getLastName();
							  
								   }%>
							<td  width="25%" ><input type="text" id="requestedBy" value="<%=username%> - <%=name%> " name="requestedBy" style="text-transform:capitalize;" onclick="alphanumeric(document.form1.requestedBy)" maxlength="40" readOnly /></td>
						</tr>
						<tr> 
							<td width="25%" align="right">Comments<span class="mandatory">*</span> </td>
							<td width="25%" ><textarea id="comments" name="comments" cols="17" rows="3" class="input_field_medium validate[required]"  ></textarea>
							</td>
							
						<%	if(request.getAttribute("buttonText") != null) {	
											%>
							<td align="right">Note</td>
							<td  width="25%" ><textarea id="note" name="note" cols="17" rows="3" class="input_field_medium validate[required]"  ></textarea></td>
						<%} %>
						</tr>
						<tr id="checkId">
							<td></td>
							<td>
								<input type="checkbox" name="check" id="check" >Immediate Required Set
							</td>
							<td></td>
							<td></td>
						</tr>
						<tr>
							<%	if(request.getAttribute("buttonText") != null) {	
											%>
											<tr>										
												<td  width="25%" align="right">Issued Quantity<span class="mandatory">*</span> </td>
												<td  width="25%" ><input type="text" id="issuedqty" name="issuedqty" style="text-transform:capitalize;"  class="input_field_medium validate[required,custom[onlyNumbers],maxSize[40]]" maxlength="40" Onblur="chkQty();" oninput="this.value = this.value.replace(/[^0-9]/g, '');"  /> </td>	
												<td  width="25%" align="right">Issued By<span class="mandatory"></span> </td>
												<td  width="25%" ><input type="text" id="IssuedBy" value="<%=username%> - <%=name%> " name="IssuedBy" style="text-transform:capitalize;"  class="input_field_medium validate[required,maxSize[40]]" maxlength="40" readOnly /> </td>
										   </tr>	
										   <tr>
												
												<td  width="25%" align="right">Batch No - Qty<span class="mandatory">*</span> </td>
												<!-- <td  width="25%" ><input type="text" id="batchNo" name="batchNo" style="text-transform:capitalize;"  class="input_field_medium validate[required,maxSize[40]]" maxlength="40" /> </td>	-->
												<td><textarea id="batchNo" name="batchNo"  cols="17" readOnly ></textarea></td>
											</tr>									
								<% 		
								    } %>
						
							
					           <tr height="auto">
						            <td colspan="2" valign="top">
						            	<table id="cssdMaterialTbl" width="100%">
							            	<thead>
												<tr class="hder" valign="top">
												  <th>S.No.</th>
												  <th>Details</th>
												  <th>Reference</th>
												  <th>Quantity</th>
												</tr>
								          </thead>
										  <tbody></tbody>
										</table>
									</td>
								</tr>							
								<tr>
									<th class="tblFooters" align="right" colSpan="4">
									&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;
									<%	if(request.getAttribute("buttonText") != null ) {	
											if(request.getAttribute("buttonText").equals("Issued")){
											
											}else{%>
												<input type="submit" name="issue" id="issue" value="Issue" onclick="Set('issueRequestCssd')" /> 
										<%	}
										} else {%>
											<input type="button" name="save" id="save" value="Save">
											<!--sohaib -->
											<!-- <input type="reset" id="reset1" name="reset1" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');" />-->
											<input type="reset" id="reset1" name="reset1" value="Reset" onclick="resetServiceValuess()" />
									<%	}%>	
									<input type="hidden" name="requestId" id="requestId"/>	
									<input type="hidden" name="dispatch" id="dispatch"/>
									</th>
								</tr>
					</table>				 
			</form>
	</body>