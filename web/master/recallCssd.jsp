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
								title:    'Recall Set', 
								message:  '<%=status%>', 
								timeout:   2000 
							});
					<%	}	%>
					loadValues();
					$('#recallComments').on('keypress', function (e) {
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
						
							<%}if(requestSetBean.getRequestBy()!=null){%>
								document.getElementById("recalledBy").value	=	'<%=requestSetBean.getRequestBy()%>';
								document.getElementById("recalledBy").readOnly   = true;
							<%}if(requestSetBean.getMasterSterilizationTbl()!=null){%>
								document.getElementById("typeSterilizationDesc").value	=	'<%=requestSetBean.getMasterSterilizationTbl().getSterlDesc()%>';
								document.getElementById("typeSterilizationDesc").readOnly   = true;
							<%}if(requestSetBean.getRequestId()!=null){%>
							   document.getElementById("requestId").value	=	'<%=requestSetBean.getRequestId()%>';       
							<%}if(requestSetBean.getIssuedBy()!=null){%>
								document.getElementById("issuedBy").value	=	'<%=requestSetBean.getIssuedBy()%>';
								document.getElementById("issuedBy").readOnly   = true; 
							<%}if(requestSetBean.getIssuedQty()!=null){%>
								document.getElementById("issuedQty").value	=	'<%=requestSetBean.getIssuedQty()%>';
								document.getElementById("issuedQty").readOnly   = true;
							<%}if(requestSetBean.getBatchNo()!=null){
									String batchNo	=	"";
									batchNo = requestSetBean.getBatchNo().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("'","*-*");%>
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
							<% }
						}
					}%>
						
			}				  
			
		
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
					}
				});
			});
			
			
			
			function enable(val){
				if(val=='recall'){
					document.getElementById('reasonRow').style.display = "table-row";
					document.getElementById("recall").checked = true;
				}else{
					document.getElementById('reasonRow').style.display = "none";
					document.getElementById("recall").checked = false;
				}
			}
			
			function set(target){
				document.saveForm.dispatch.value=target;
				$('#saveForm').trigger('submit');				
			}
			
		</script>		
	</head>
	<body>	
		<div id="content">            
			<div id="wrapper">
			<div style="" id="titletxt">
             
						<h3>Recall For Set</h3>
		 
            </div>
			<form id="saveForm" name="saveForm" action="cssdWlAction.do" method="post">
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
							<td  width="25%" align="right">Type Of Sterilization<span class="mandatory">*</span> </td>
							<td  width="25%" ><input type="hidden" id="typeSterilization" name="typeSterilization"    readOnly /> <input type="text" id="typeSterilizationDesc" name="typeSterilizationDesc"  class="input_field_medium validate[required,maxSize[40]]" maxlength="40" style="text-transform:capitalize;" readonly  /></td>
						</tr>
						<tr>
							<td  width="25%" align="right">Quantity<span class="mandatory">*</span> </td>
							<td  width="25%" ><input type="text" id="quantity" name="quantity" style="text-transform:capitalize;"  class="input_field_medium validate[required,custom[onlyNumbers],maxSize[3]]" maxlength="3" /> </td>
							<td  width="25%" align="right">Recalled by </td>
								<%	 String username			=	"";	
									 String name				=	"";
									 String designation		=	"";
									 HttpSession userses		=	request.getSession(false);
									 UserProfilesTbl user	=	(UserProfilesTbl)userses.getAttribute("LoginDetails");
									 if(user != null) {
										 username 			=	user.getUserName();
							  
								   }%>
							<td  width="25%" ><input type="text" id="recalledBy" value="<%=username%>" name="recalledBy" style="text-transform:capitalize;" class="input_field_medium validate[optional]" maxlength="40" readOnly /></td>
						</tr>
						
						<tr>
								<td   align="right">Issued Quantity</td>
								<td  width="25%" ><input type="text" id="issuedQty" name="issuedQty" /> </td>
								<td   align="right">IssuedBy</td>
								<td  width="25%" ><input type="text" id="issuedBy" name="issuedBy" /> </td>
						</tr>
						
						<tr>
								<td width="25%" align="right">Batch No.</td>
								<!-- <td  width="25%" ><input type="text" id="batchNo" name="batchNo"   /> </td>-->
								<td width="25%"><textarea id="batchNo" name="batchNo"  cols="17" readOnly ></textarea></td>
								
									
						</tr>
						<tr>	
								<td></td>
								<td>		
									<input type="radio" id= "recall" value="recall" name="status" onclick="enable(this.value)" class="input_field validate[required]"/>
									<label for = "form1_yes" >Recall Set</label>
								</td>
						</tr>
						<tr id="reasonRow" style="display:none">
							  <td align="right">Reason<span class="mandatory">*</span></td>
							  <td> <textarea id="recallComments" name="recallComments" class="input_field validate[required]" rows="3" cols="17" ></textarea></td> 
						</tr>
							
					           <tr height="auto">
						            <td colspan="2" valign="top">
						            	<table id="cssdMaterialTbl" width="100%">
							            	<thead>
												<tr class="hder" valign="top">
												  <th>Sno</th>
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
								<input type="submit" name="save" id="save" value="Recall" onClick="set('saveRecallSet');">
								
								<input type="hidden" id="dispatch" name="dispatch" />
								<input type="hidden" name="requestId" id="requestId"/>
								<input type="hidden" name="setId" id="setId"/>
						</th>
					</tr>
					</table>				 
			</form>
	</body>