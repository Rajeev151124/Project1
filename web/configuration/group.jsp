<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@ page import="com.cgsl.neura.bean.MasterGroupTbl" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util = Utility.getInstance(); %>
<%	TokenProcessor tp		=	TokenProcessor.getInstance();
	tp.saveToken(request);	%>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.MasterGroupTbl" scope="page" />	
<%!@SuppressWarnings("unchecked")%>
	<head>
		<style>
                .pointerEvents{
                pointer-events:none !important;
                }
		</style>
		<script type="text/javascript" src="js/ajax.js"></script>
		<script>
		
			function set(target) {
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 20000)
				document.saveForm.dispatch.value	=	target;	
			}
			
			function viewHistory() {
				var value	=	document.getElementById('groupId').value;				
				targetWin = window.open('changeViewHistory.jsp?name=Group Code&id='+value+'&tbl=master_group_tbl','127','width=500,height=300');
				targetWin.focus();
			}
			
			function loadValues() {
		<% 		if(request.getAttribute("groupbean") != null && request.getAttribute("groupbean") != "") {
					bean 	=	(MasterGroupTbl)request.getAttribute("groupbean");  %>
					$("#groupCode").val('<%=bean.getGroupCode()%>') ;				
					$("#groupDesc").val('<%=bean.getGroupDesc()%>');
					$("#streetAddress").val('<%=bean.getStreetAddress()%>');
					$("#poBoxNo").val('<%=bean.getPoBoxNo()%>');
					$("#postalCode").val('<%=bean.getPostalCode()%>');
					$("#city").val('<%=bean.getCity()%>');				
					$("select[name='countryId'] option[value='<%=bean.getMasterCountryTbl().getCountryId()%>']").attr("selected", true);
					$("select[name='stateId'] option[value='<%=bean.getMasterStateTbl().getStateId()%>']").attr("selected", true);
					if(document.getElementById('stateId').options.length == 0) {
						getStates(<%=bean.getMasterCountryTbl().getCountryId()%>,'stateId');
						setStateValue(<%=bean.getMasterCountryTbl().getCountryId()%>); // for ajax loading
					}
		<%  	} if(request.getAttribute("buttonText") != null) {	
					if(request.getAttribute("buttonText").equals("update")) {   	%> 
						document.getElementById("groupCode").readOnly	= 	true;
						$('#groupCode').removeClass('validate[required,custom[onlyLetterNumber],ajax[ajaxCodeCheckingCall],minSize[4],maxSize[4]]');
		<%   	  	}
				}	%>
			}
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
		<%		if(request.getAttribute("status")!=null) {
					String status 	=	(String)request.getAttribute("status");   %>
					jQuery.blockUI({ 
						theme:     true, 
						title:    'GROUP', 
						message:  '<%=status%>', 
						timeout:   2000 
					});
		<%		}%>
			   loadValues();
			});
			
			function setStateValue(state) {
				//$("select[name='stateId'] option[value='"+state+"']").attr("selected", true);
				setTimeout(function(){$("select[name='stateId'] option[value='"+state+"']").attr("selected", true);},1000);
			}
			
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
					<h3>Group</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="groupAction.do" method="post">
					<table width="100%">
						<tr>
							<td colspan="2" align="left">
								<fieldset class="step">
									<legend>Group Details</legend>
								</fieldset>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Group Code <span class="mandatory">*</span></td>
							<td width="50%">									
								<input type="text" id="groupCode" name="groupCode" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLetterNumber],minSize[4],maxSize[4]]" maxlength="4" />								
								<input type="hidden" id="groupId" size="4" name="groupId" maxlength="4" style="text-transform:uppercase" value="<%=bean.getGroupId()%>" />
							</td>
						</tr>	
						<tr>
							<td align="right">Group Name <span class="mandatory">*</span></td>
							<td><input type="text" id="groupDesc" name="groupDesc" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLettersNumbersSpace],maxSize[40]]" maxlength="40" /> </td>
						</tr>
						<tr>
							<td colspan="2">
								<fieldset class="step">
									<legend>Additional Data</legend>
								</fieldset>
							</td>
						</tr>
						<tr>
							<td align="right">Street <span class="mandatory">*</span></td>
							<td><input type="text" id="streetAddress" name="streetAddress" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyAddress],maxSize[40]]" onkeypress="return checkQuote();" maxlength="40"/></td>
						</tr>  
						<tr>
							<td align="right" >PO Box </td>
							<td><input type="text" id="poBoxNo" name="poBoxNo" style="text-transform:uppercase" class="input_field_medium validate[optional,custom[onlyNumbers],minSize[2],maxSize[6]]" maxlength="6"/></td>
						</tr>  
						<tr>
							<td align="right">Postal Code <span class="mandatory">*</span> </td>
							<td><input type="text" id="postalCode" name="postalCode" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyNumbers],minSize[6],maxSize[6]]" maxlength="6" /></td>
						</tr>  
						<tr>
							<td align="right">City <span class="mandatory">*</span></td>
							<td><input type="text" id="city" name="city" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLetterSp],maxSize[20]]" onkeypress="return checkQuote();" maxlength="20" /></td>
						</tr>
						<tr>
							<td align="right">Country <span class="mandatory">*</span></td>
							<td><select id="countryId" name="countryId" style="text-transform:uppercase" class="input_field_mdropdown validate[required]" onchange="getStates(this.value,'stateId')">
								<option value="">Select</option>
		<% 						try {
									Hashtable ht=  (Hashtable) application.getAttribute("countryList");
									ArrayList listOfIds =	(ArrayList)ht.get("Ids");
									Integer id=0; String desc="";Integer countryID = 0;											
									if(bean.getMasterCountryTbl()  != null) {
										countryID	=	bean.getMasterCountryTbl().getCountryId(); 
									}
									if(listOfIds!=null) {
										for(int i=0;i<listOfIds.size();i++) {
											id 			= 	Integer.parseInt(listOfIds.get(i).toString());
											desc 		= 	ht.get(id).toString();
											if(countryID.equals(id)) {  %>		
												<option value="<%=id%>" selected> <%=desc%></option>
		<%									} else {     %>
												<option value="<%=id%>" > <%=desc%></option>
		<%									}
										 } 
									}
								} catch(Exception ex) {
									ex.printStackTrace();
								}	%>
							</select></td>
						</tr>
						<tr>
							<td align="right" >State <span class="mandatory">*</span></td>
							<td><select id="stateId" name="stateId" style="text-transform:uppercase" class="input_field_mdropdown validate[required]">
								<option value="">Select</option>
		<%						try {
									int lid				=	0;											
									if(bean.getMasterCountryTbl() != null) {
										lid				=	bean.getMasterCountryTbl().getCountryId();
									}		
									Hashtable ht		= 	util.getStatesListByCountry(lid);
									ArrayList listOfIds = 	(ArrayList)ht.get("Ids");
									Integer id=0; String desc="";Integer stateId=0;
									if(bean.getMasterStateTbl() != null) {
										stateId				=	bean.getMasterStateTbl().getStateId();
									}
									for(int i=0; i<listOfIds.size();i++) {
										id 				= 	Integer.parseInt(listOfIds.get(i).toString());
										desc 			= 	ht.get(id).toString();
										if(id.equals(stateId)) { %>
											<option selected="true" value="<%=id%>"> <%=desc%></option>
		<%								}else {  %>
											<option value="<%=id%>"> <%=desc%></option>
		<%			 					}		
									}
								} catch(Exception ex) {
									ex.printStackTrace();
								}	%>
							</select></td>
						</tr>
						<tr>
							<td align="right" >Language</td>
							<td ><select id="languageId" name="languageId" style="text-transform:uppercase" class="input_field_mdropdown validate[optional]">
								<option value="">Select</option>
		<%						try {
									Hashtable ht=  (Hashtable) application.getAttribute("languageList");
									ArrayList listOfIds =	(ArrayList)ht.get("Ids");
									Integer id=0; String desc="";Integer languageID = 0;
									if(bean.getMasterLanguageTbl() != null) {
										languageID	=	bean.getMasterLanguageTbl().getLanguageId();
									}
									if(listOfIds!=null) {
										for(int i=0;i<listOfIds.size();i++) {
											id 			= 	Integer.parseInt(listOfIds.get(i).toString());
											desc 		= 	ht.get(id).toString();
											if(languageID.equals(id)) {  %>
												<option value="<%=id%>" selected><%=desc%></option>
		<%									}else {      %>
												<option value="<%=id%>"><%=desc%></option>
		<%									}
										} 
									}
								} catch(Exception ex) {
									ex.printStackTrace();
								}	%>
							</select></td>
						</tr>
						<tr>
							<td align="right" >Currency </td>
							<td ><select id="currencyId" name="currencyId" style="text-transform:uppercase" class="input_field_mdropdown validate[optional]">
									<option value="">Select</option>
		<%							try {
										Hashtable ht		= 	util.getCurrencyList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										Integer id=0; String desc="";Integer currencyID = 0;
										if(bean.getMasterCurrencyTbl() != null) {
											currencyID	=	bean.getMasterCurrencyTbl().getCurrencyId(); 
										}
										if(listOfIds!=null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();
												if(currencyID.equals(id)) {  %>
													<option value="<%=id%>" selected><%=desc%></option>
		<%										}else {     %>
													<option value="<%=id%>" ><%=desc%></option>
		<%										}
											}
										} 	
									} catch(Exception ex) {
										ex.printStackTrace();
									} %>
							</select></td>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colSpan="2">
		<%						if(request.getAttribute("buttonText")!=null) {	
									if(request.getAttribute("buttonText").equals("update")) {   	%>
										<input type="button" value="View History" onClick="viewHistory()" />
										<input name="update" type="submit" value="Update" id="update" class="addPointerEvents"  onclick="set('update');"/>
										<input type="button" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');loadValues();"/>
		<%							}
								}else {   	%>
									<input name="save" type="submit" id="save" value="Save" class="addPointerEvents"  onclick="set('save');"/>
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
		<% 						}  %>
								<input type="hidden" name="dispatch" id="dispatch"/> 
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>  
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>