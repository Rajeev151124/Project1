<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MsCustomerSpTbl"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util = Utility.getInstance(); %>
<jsp:useBean id="form" class="com.cgsl.neura.bean.MsCustomerSpTbl" scope="page"/>
	<head>
		<style>
                .pointerEvents{
                pointer-events:none !important;
                }
		</style>
		<script type="text/javaScript" src="js/ajax.js"></script>
		<script>
		
			function set(target) {
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                  $('.addPointerEvents').removeClass('pointerEvents');
                   }, 3000)
				document.saveForm.dispatch.value	=	target;
			}			
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function viewHistory() {
				var value	=	document.getElementById('customerSpCode').value;
				targetWin = window.open('changeViewHistory.jsp?name=Customer ID&id='+value+'&tbl=ms_customer_sp_tbl','127','width=500,height=300')
				targetWin.focus();
			}
			
			/* function fillCorporateDetails(value) {
				if(value == true) {
					document.getElementById("corHsno").value		=	document.getElementById("customerHsno").value;
					document.getElementById("corStreet").value		=	document.getElementById("street").value;
					document.getElementById("corCity").value		=	document.getElementById("city").value;
					document.getElementById("corPostalCode").value	=	document.getElementById("pinCode").value;
					var caCountries 								= 	document.getElementById("country");
					var value 										= 	caCountries.options[caCountries.selectedIndex].value;
					document.getElementById("corCountry").options[caCountries.selectedIndex].selected 	= 	true;
					var caStates 									= 	document.getElementById("state");
					var stateValue 									= 	caStates.options[caStates.selectedIndex].text;
					getStatesandSelect(value,'corState',stateValue);
					document.getElementById("corTelephone").value	=	document.getElementById("telephone").value;
					document.getElementById("corMobile").value		=	document.getElementById("phone").value;
					document.getElementById("corFax").value			=	document.getElementById("fax").value;
					document.getElementById("corEmailId").value		=	document.getElementById("email").value;
				} else {
					document.getElementById("corHsno").value		=	"";
					document.getElementById("corStreet").value		=	"";
					document.getElementById("corCity").value		=	"";
					document.getElementById("corPostalCode").value	=	"";
					document.getElementById("corCountry").options[0].selected 	= 	true;
					if(document.getElementById("corState").selectedIndex != -1) {
						document.getElementById("corState").options[0].selected = 	true;
					}
					document.getElementById("corTelephone").value	=	"";
					document.getElementById("corMobile").value		=	"";
					document.getElementById("corFax").value			=	"";
					document.getElementById("corEmailId").value		=	"";
				}
			} */

			function loadValues() { 
		<%		if(request.getAttribute("formBean") != null) {
					form 			=	(MsCustomerSpTbl)request.getAttribute("formBean"); %>
		<%			if(form.getCustomerSpCode()!= null &&  !form.getCustomerSpCode().equals("")) {
						if(request.getAttribute("exist") != null){%>
							document.getElementById("customerSpCode").value			=	'<%=form.getCustomerSpCode()%>';
		<%				}else{%>
							document.getElementById("customerSpCode").value			=	'<%=form.getCustomerSpCode()%>';
							document.getElementById("customerSpCode").readOnly=true;
		<%				}
					}%>
					<% if(form.getMsCustAcctGrpSpTbl()!=null){%>
						$("select[name='customerGroup'] option[value='<%=form.getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode()%>']").attr("selected", true);
					<%		}else{%>
								$("select[name='customerGroup'] option[value='']").attr("selected", true);
					<%		}
					if(form.getName1()!=null && !form.getName1().equals("")){%>
					document.getElementById("name1").value		=	'<%=form.getName1()%>';
					<%}if(form.getStreet()!=null && !form.getStreet().equals("")){%>			
					document.getElementById("street").value				=	'<%=form.getStreet()%>';
					<%}if(form.getStreet()!=null && !form.getStreet().equals("")){%>
					document.getElementById("city").value				=	'<%=form.getCity()%>';
					<%}if(form.getPincode()!=null && !form.getPincode().equals("")){%>
					document.getElementById("pincode").value			=	'<%=form.getPincode()%>';
					<%} if(form.getMasterCountryTbl()!=null){%>
							$("select[name='country'] option[value='<%=form.getMasterCountryTbl().getCountryDesc()%>']").attr("selected", true);
					<%		}else{%>
								$("select[name='country'] option[value='']").attr("selected", true);
					<%		}if(form.getMasterStateTbl()!=null){%>
							$("select[name='state'] option[value='<%=form.getMasterStateTbl().getStateDesc()%>']").attr("selected", true);
					<%		}else{%>
								$("select[name='state'] option[value='']").attr("selected", true);
					<%		}
					if(form.getMobile()!=null){%>
					document.getElementById("mobile").value			=	'<%=form.getMobile()%>';
					<%}%> 
		<%	}%>
			}
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
		<%		if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Customer Master', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
		<%		}  %>
				loadValues();
			});
			
			/* function mandatoryCheck(val) {
				if(val == "Telephone") {
					$('.telemd span').remove();
					$('.telemd').append("<span class='mandatory'>*</span>");
					$('.mobmd span').remove();
				    $('.faxmd span').remove();
				    $('.emailmd span').remove();
					$('#telephone').addClass("validate[required]");
					$('#phone').removeClass("validate[required]");
					$('#fax').removeClass("validate[required]");
					$('#email').removeClass("validate[required]");
				} else if(val == "Mobile") {
					$('.mobmd span').remove();
					$('.mobmd').append("<span class='mandatory'>*</span>");
					$('.telemd span').remove();				  
				    $('.faxmd span').remove();
				    $('.emailmd span').remove();
					$('#telephone').removeClass("validate[required]");
					$('#phone').addClass("validate[required]");
					$('#fax').removeClass("validate[required]");
					$('#email').removeClass("validate[required]");					
				} else if(val == "Fax") {
					$('.faxmd span').remove();
					$('.faxmd').append("<span class='mandatory'>*</span>");
					$('.telemd span').remove();
				    $('.mobmd span').remove();				  
				    $('.emailmd span').remove();
					$('#telephone').removeClass("validate[required]");
					$('#phone').removeClass("validate[required]");
					$('#fax').addClass("validate[required]");
					$('#email').removeClass("validate[required]");
				} else if(val == "Email") {
					$('.emailmd span').remove();
					$('.emailmd').append("<span class='mandatory'>*</span>");
					$('.telemd span').remove();
				    $('.mobmd span').remove();
				    $('.faxmd span').remove();	
					$('#telephone').removeClass("validate[required]");
					$('#phone').removeClass("validate[required]");
					$('#fax').removeClass("validate[required]");
					$('#email').addClass("validate[required]");
				} else {
					$('.telemd span').remove();
					$('.mobmd span').remove();
				    $('.faxmd span').remove();
				    $('.emailmd span').remove();
					$('#telephone').removeClass("validate[required]");
					$('#phone').removeClass("validate[required]");
					$('#fax').removeClass("validate[required]");
					$('#email').removeClass("validate[required]");
				}				
			} */
			function checkQuote() {
                    if(event.keyCode == 39) {//single quotes
                    event.keyCode = 0;
                    return false;
                    }
			}
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Customer Masters</h3>    
				</div>
				<form name="saveForm" id="saveForm" action="customerMasterAction.do" method="post">
					<table width="100%" border="0">
						<tr>
							<td width="35%" align="right">Customer Code <span class="mandatory">*</span></td>
							<td colspan="4"><input type="text" style="text-transform:uppercase" onkeypress="return checkQuote();" class="input_field_medium validate[required,custom[onlyLettersNumbersSpace],maxSize[40]]" id="customerSpCode" name="customerSpCode"/></td>
						</tr>
						<tr>
							<td width="35%" align="right">Customer Name <span class="mandatory">*</span></td>
							<td colspan="4"><input type="text" style="text-transform:uppercase" onkeypress="return checkQuote();" class="input_field_medium validate[required,custom[onlyLettersNumbersSpace],maxSize[40]]" id="name1" name="name1"/></td>
						</tr>
						<tr>
							<td align="right">Customer Group <span class="mandatory">*</span></td>
							<td colspan="4">
								<select id="customerGroup" name="customerGroup" style="text-transform:uppercase" class="input_field_mdropdown validate[required]">
									<option value="" >select</option>
					<% 				try {
										Hashtable ht		=	util.getMsCustomerGroupList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										String code			=	"";
										String desc			=	"";
										String customerGroupCode = 	"";
										if(form.getMsCustAcctGrpSpTbl() != null) {
											customerGroupCode	=	form.getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode(); 
										} 
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												code 			= 	listOfIds.get(i).toString();
												desc 		= 	ht.get(code).toString();
												if(code == customerGroupCode) { %>
													<option value="<%=code%>" selected> <%=desc%></option>
					<%							} else {	%>
													<option value="<%=code%>" > <%=desc%></option>
					<%	  						}
											}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									}	%>
								</select>
							</td>
						</tr>
						<tr>
							<td colspan="5" align="left"><fieldset class="step"><legend>Address Details</legend></fieldset></td>
						</tr>
						<tr>
							<td colspan="3"> 
								<table border="0" width="100%">
									<tr><td colspan="2" align="left"><b>Registered Office</b></td></tr>
									<tr>
										<td align="right">Street <span class="mandatory">*</span></td>
										<td><input type="text" style="text-transform:uppercase" onkeypress="return checkQuote();" class="input_field_medium validate[required,custom[onlyAddress],maxSize[40]]" id="street"name="street"/></td>
									</tr>
									<tr>
										<td align="right">City <span class="mandatory">*</span></td>
										<td><input type="text" style="text-transform:uppercase" onkeypress="return checkQuote();" class="input_field_medium validate[required,custom[onlyLetterSp],maxSize[40]]" id="city" name="city"/></td>
									</tr>
									<tr>
										<td align="right">Postal Code <span class="mandatory">*</span></td>
										<td> <input type="text" style="text-transform:uppercase" class="input_field_medium validate[required ,custom[onlyNumbers],minSize[6],maxSize[6]]" id="pincode" name="pincode"/></td>
									</tr>
									<tr>
										<td align="right">Country <span class="mandatory">*</span></td>
										<td>
											<select id="country" name="country" onChange="getStates(this.value,'state')" style="text-transform:uppercase" class="input_field_mdropdown validate[required]">
												<option value="">Select</option>
					<% 							try {
													Hashtable ht		=  (Hashtable) application.getAttribute("countryList");
													ArrayList listOfIds =	(ArrayList)ht.get("Ids");
													Integer id			=	0; 
													String desc			=	"";
													int countryId		=	1001;
													if(form.getMasterCountryTbl() != null) {
														countryId		=	form.getMasterCountryTbl().getCountryId(); 
													} 
													if(listOfIds != null) {
														for(int i=0;i<listOfIds.size();i++) {
															id 			= 	Integer.parseInt(listOfIds.get(i).toString());
															desc 		=	ht.get(id).toString();
															if(id == countryId) {	%>
																<option value="<%=id%>" selected> <%=desc%></option>
					<%										} else {   %>
																<option value="<%=id%>" > <%=desc%></option>
					<%							  			}
														}
													}
												} catch(Exception ex) {
													ex.printStackTrace();
												}	 %>
											</select>
										</td>
									</tr>
									<tr>
										<td align="right">State <span class="mandatory">*</span></td>
										<td>
											<select id="state" name="state" value="" style="text-transform:uppercase" class="input_field_mdropdown validate[required]">
												<option value="">Select</option>
					<% 							try {
													int lid				=	0;											
													if(form.getMasterCountryTbl() != null) {
														lid				=	form.getMasterCountryTbl().getCountryId();
													}
													Hashtable ht		= 	util.getStatesListByCountry(lid);
													ArrayList listOfIds = 	(ArrayList)ht.get("Ids");
													Integer id			=	0;
													String desc			=	"";
													int stateId			=	0;
													if(form.getMasterStateTbl() != null) {
														stateId			=	form.getMasterStateTbl().getStateId();
													}
													if(listOfIds != null) {
														for(int i=0; i<listOfIds.size();i++) {
															id 			= 	Integer.parseInt(listOfIds.get(i).toString());
															desc 		= 	ht.get(id).toString();
															if(id == stateId) { %>
																<option selected="true" value="<%=id%>"> <%=desc%></option>
					<% 										} else {  %>
																<option value="<%=id%>"> <%=desc%></option>
					<% 			   							}		
														}
													}	
												} catch(Exception ex) {
													ex.printStackTrace();
												}	%>						
											</select>
										</td>
									</tr>
									<tr><td colspan="2" align="left"><b>Communication Details</b></td></tr>
									
									<tr>
										<td align="right" class="mobmd">Mobile No. <span class ="mandatory"> * </span></td>
										<td><input type="text" id="mobile" name="mobile" class="input_field_medium validate[[Required],custom[onlyNumbers],minSize[10],maxSize[10]]" /></td>
									</tr>
									
								</table>
							</td>
							<td colspan="2"> 

						<tr>
							<th class="tblFooters" align="right" colSpan="5">
					<%		   	if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("update")) {   %>
									<!-- 	<input type="button" value="View History" onClick="viewHistory()"> -->
										<input name="update" type="submit" value="Update" id="update" class="addPointerEvents" onclick="set('updateCustomerMaster');"/>
										<input type="button" value="Reset" name="reset" id="reset" onclick="loadValues();">
					<%				}
								} else {  	%>
									<input name="save" type="submit" id="save" value="Save" class="addPointerEvents" onclick="set('createCustomerMaster');">
									<input type="reset" value="Reset" name="reset" id="reset" onclick="set('reset');$('#saveForm').validationEngine('hideAll');">
					<% 			} 			%>
								<input type="hidden" name="dispatch" id="dispatch"/>
								<!-- <input type="hidden" name="customerId" id="customerId"/> -->
								<input type="hidden" name="customerSpCode" id="customerSpCode"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>