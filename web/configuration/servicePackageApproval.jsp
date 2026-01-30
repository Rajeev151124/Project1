<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MsServicePackAprvTbl" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.text.SimpleDateFormat" %> 

<% Utility util				 =  Utility.getInstance(); 
   SimpleDateFormat sdf		 =	new SimpleDateFormat("dd/MM/yyyy");
   TokenProcessor tp		 =	TokenProcessor.getInstance();
   tp.saveToken(request);
%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.MsServicePackAprvTbl" scope="page" />
	<head>
		<script type="text/javascript" src="js/ajax.js"></script>
		<script>
			function set(target) {
				document.saveForm.dispatch.value	=	target;	
			}
			
			function loadValues() {
				<%		if(request.getAttribute("formBean") != null) {
							form 	=	(MsServicePackAprvTbl) request.getAttribute("formBean");
							if(form!=null){	
								
								if(form.getServicePackAprvId()!=null) {      %>
									$("#servicePackAppId").val('<%=form.getServicePackAprvId()%>');
				<%				}if(form.getMsServicePackRateTbl()!=null) {      %>
									$("#servicePackRateId").val('<%=form.getMsServicePackRateTbl().getServicePackRateId()%>');
				<%				}if(form.getMsServicePackRateTbl().getMsMatServiceHeaderSpTbl()!=null) {      %>
									$("#servicePackRateDesc").val('<%=form.getMsServicePackRateTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()%>');
									document.getElementById("servicePackRateDesc").readOnly=true;
				<%				}if(form.getMasterRateTbl()!=null) {  %>
									$("#rateId option[value='<%=form.getMasterRateTbl().getRateId()%>']").attr("selected","selected");
									$("#rateId option[value!='<%=form.getMasterRateTbl().getRateId()%>']").attr("disabled","disabled");
									$("#payerId option[value!='']").attr("disabled","disabled");
				<%				}if(form.getMsCustomerSpTbl()!=null) {  %>
									$("#payerId option[value='<%=form.getMsCustomerSpTbl().getCustomerSpCode()%>']").attr("selected","selected");
									$("#payerId option[value!='<%=form.getMsCustomerSpTbl().getCustomerSpCode()%>']").attr("disabled","disabled");
									$("#rateId option[value!='']").attr("disabled","disabled");
				<%				}if(form.getIsApproved() != null && form.getIsApproved().equalsIgnoreCase("y")) {  %>
// 									document.getElementById("approved1").click();
									$('input:radio[name=approved]:nth(0)').attr('checked',true);
// 									$('input:radio[name=approved]')[0].checked = true;
				<%				}else{%>
// 									document.getElementById("approved2").click();
									$('input:radio[name=approved]:nth(1)').attr('checked',true);
// 									$('input:radio[name=approved]')[1].checked = true;
				<%				}%>
				<%			}
						} %>
			}
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			<%	if(request.getAttribute("status") != null) {
					String status 				=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Condition Records service', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
			<%	}  %>
				loadValues();
			});
			
			function disableOnChange(value,str){
				if(value == "" && str == 'payerId'){
					document.getElementById('rateId').disabled=false;
				}else if(value != "" && str == 'payerId'){
					document.getElementById('rateId').disabled=true;
					document.getElementById('rateId').value="";
				}
				if(value == "" && str == 'rateId'){
					document.getElementById('payerId').disabled=false;
				}else if(value != "" && str == 'rateId'){
					document.getElementById('payerId').disabled=true;
					document.getElementById('payerId').value="";
				}
			}
			
			$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#servicePackRateDesc" ).autocomplete({
					minLength: 0,
					source: "ajaxAction.do?dispatch=searchTempSrvcPack",
					select: function( event, ui ) {
						$( "#servicePackRateId" ).val( ui.item.id );
						$( "#servicePackRateDesc" ).val( ui.item.servicePackageDesc );
						document.getElementById("servicePackRateId").readOnly=true;
						document.getElementById("servicePackRateDesc").readOnly=true;
						document.getElementById('rateId').disabled=false;
						document.getElementById('payerId').disabled=false;
						if(ui.item.rateId!=""){
							$( "#payerId" ).attr( "disabled","disabled" );
							$("#payerId option[value='']").attr("selected","selected");
							$("#rateId option[value='"+ui.item.rateId+"']").attr("selected","selected");
							$("#rateId option[value!='"+ui.item.rateId+"']").attr("disabled","disabled");
						}else{
							$("#rateId option[value='']").attr("selected","selected");
							$( "#rateId" ).attr( "disabled","disabled" );
							//$( "#payerId" ).val( ui.item.payerId );
							$("#payerId option[value='"+ui.item.payerId+"']").attr("selected","selected");
							$("#payerId option[value!='"+ui.item.payerId+"']").attr("disabled","disabled");
							
						}
// 						$( "#rateId" ).val( ui.item.rateId );
// 						$("#rateId option[value='ui.item.rateId']").attr("selected","selected");
// // 						$("#rateId option[value!='ui.item.rateId']").attr("disabled","disabled");
// 						$( "#payerId" ).val( ui.item.payerId );
// 						$("#payerId option[value='ui.item.rateId']").attr("selected","selected");
// // 						$("#payerId option[value!='ui.item.rateId']").attr("disabled","disabled");
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("servicePackRateId").value='';
							document.getElementById("rateId").value='';
							document.getElementById("payerId").value='';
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
					.append( "<a>" + item.servicePackageDesc + " - " + item.rateDesc + " - " + item.payerDesc + "</a>" )
					.appendTo( ul );
					
				};	
			});
			
			function resetServiceValue(){
				document.getElementById("servicePackRateId").value='';
				document.getElementById("servicePackRateId").readOnly=false;
				document.getElementById("servicePackRateDesc").value='';
				document.getElementById("servicePackRateDesc").readOnly=false;
				document.getElementById("rateId").value='';
				document.getElementById("payerId").value='';
			}
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Service Package Approval</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="servicePackApprovalAction.do" method="post">			
					<table width="100%">
						<tr>
							<input type="hidden" id="servicePackAppId" name="servicePackAppId"/>
							<td align="right">Service Package<span class="mandatory">*</span></td>
							<td align="left">
								<input type="text" name="servicePackRateDesc" id="servicePackRateDesc" size="50" class="input_field_medium validate[required]"/><input type="button" id="servPackClear" name="servPackClear" value="Clear" onclick="resetServiceValue()"/>	
							</td>
						</tr>
						<tr>
							<td align="right">Rate</td>
							<td align="left">
								<select id="rateId" name="rateId" onchange="disableOnChange(this.value,'rateId');" class="input_field_mdropdown">
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getRateList();
										ArrayList listOfIds =	(ArrayList) ht.get("Ids");
										Integer id			=	0;
										String desc			=	"";
										int rateId			= 	0;											
										if(form.getMasterRateTbl() != null) {
											rateId		=	form.getMasterRateTbl().getRateId(); 
										} 
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();
												if(rateId == id) {  %>
													<option value="<%=id%>" selected="selected"> <%=desc%></option>
					<%							} else {  %>
													<option value="<%=id%>" > <%=desc%></option>
					<%							}
											} 
										}
									} catch (Exception e) {
										e.printStackTrace();
									}	%>
								</select>
							</td>
						</tr>
						<tr>
							<td align="right">Payer</td>							
							<td align="left">
								<select id="payerId" name="payerId" onchange="disableOnChange(this.value,'payerId');" class="input_field_mdropdown">
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getCustomerList();
										ArrayList listOfIds = 	(ArrayList)ht.get("Ids");
										String payerId		=	null;
										String id			=	null; 
										String desc			=	"";
										if(form.getMsCustomerSpTbl()!= null) {
											payerId	=	form.getMsCustomerSpTbl().getCustomerSpCode(); 
										}
										
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	listOfIds.get(i).toString();
												desc 		= 	ht.get(id).toString();
												if(id.equals(payerId)) {   %>
													<option value="<%=id%>" selected><%=desc%></option>
					<%							} else {   			%>
													<option value="<%=id%>"><%=desc%></option>
					<%					  		}
											}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									}	%>
								</select>
							</td>
						</tr>	
						<tr>
							<td align="right">Approved<span class="mandatory">*</span></td>
							<td>
							<input id="approved1" type="radio" name="approved" checked value="Y"/>Approved
							<input id="approved2" type="radio" name="approved" value="N"/>Not Approved
							</td>	
						</tr>
						<tr>
							<th class="tblFooters" align="right" colspan="2">
					<%			if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("update")) {	%>
										<input type="submit" id="update" name="update" value="Update" onclick="set('update')" />
										<input type="button" id="reset" name="reset" value="Reset" onclick="loadValues();"/>
					<%				}
								} else {	%>
									<input type="submit" id="save" name="save" value="Save" onclick="set('save');" />
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
					<% 			}  	%>
								<input type="hidden" id="dispatch" name="dispatch"/>
								<input type="hidden" id="servicePackRateId" name="servicePackRateId"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>