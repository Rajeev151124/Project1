<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MasterConditionTypesTbl" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util = Utility.getInstance(); %>
<jsp:useBean id="form" class="com.cgsl.neura.bean.MasterConditionTypesTbl" scope="page" />
	<head>
		<script type="text/javascript" src="js/ajax.js"></script>
		<script>
		
			function set(target) {
				document.saveForm.dispatch.value	=	target;	
			}
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function viewHistory() {
				var value			=	document.getElementById('conditionTypesId').value;
				targetWin = window.open('changeViewHistory.jsp?name=Condition TypesId&id='+value+'&tbl=master_condition_types_tbl','127','width=500,height=300');
				targetWin.focus();
			}

			function loadValues() {
		<%		if(request.getAttribute("formBean") != null) {
					form 			=	(MasterConditionTypesTbl) request.getAttribute("formBean");
					if(form.getConditionTypesId() != null) { %>
						document.getElementById("conditionTypesId").value		=	'<%=form.getConditionTypesId()%>';
		<%			} if(form.getConditionTypesName() != null) { %>	
						document.getElementById("conditionTypesName").value		=	'<%=form.getConditionTypesName()%>';
		<%			} if(form.getMasterPricingTypeTbl() != null) {	%>
						$("select[name='pricingTypeId'] option[value='<%=form.getMasterPricingTypeTbl().getPricingTypeId()%>']").attr("selected", true);
		<%			} if(request.getAttribute("buttonText") != null) {	
						if(request.getAttribute("buttonText").equals("update")) {	%>	
							document.getElementById("conditionTypesId").readOnly= 	true;
							$('#conditionTypesId').removeClass('validate[required,custom[onlyLetterNumber],minSize[4],maxSize[4],ajax[ajaxCodeCheckingCall]]');
		<%				}
					}
				} %>
			}
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
		<%		if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Condition Types', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
		<%		}	%>
				loadValues();
			});
			
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Condition Types</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="conditionTypesAction.do" method="post">			
					<table width="100%">
						<tr>
							<td width="50%" align="right">Pricing Type<span class="mandatory">*</span></td>
							<td align="left"><select id="pricingTypeId" name="pricingTypeId" class="input_field_mdropdown validate[required]">
								<option value="">Select</option>
					<% 			try{
									Hashtable ht		= 	util.getPricingTypeList();
									ArrayList listOfIds =	(ArrayList) ht.get("Ids");
									Integer id			=	0;
									String desc			=	"";
									int pricingTypeId 	= 	0;											
									if(form.getMasterPricingTypeTbl() != null) {
										pricingTypeId	=	form.getMasterPricingTypeTbl().getPricingTypeId(); 
									} 
									if(listOfIds != null) {
										for(int i=0;i<listOfIds.size();i++) {
											id 			= 	Integer.parseInt(listOfIds.get(i).toString());
											desc 		= 	ht.get(id).toString();
											if(pricingTypeId == id) {  %>
												<option value="<%=id%>" selected="selected"> <%=desc%></option>
					<%						} else {  %>
												<option value="<%=id%>" > <%=desc%></option>
					<%						}
										} 
									}
								} catch (Exception e) {
									e.printStackTrace();
								}	%>
							</select></td>
						</tr>
						<tr>
							<td align="right">Condition Type Id<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="conditionTypesId" name="conditionTypesId" class="input_field_medium validate[required,custom[onlyLetterNumber],minSize[4],maxSize[4],ajax[ajaxCodeCheckingCall]]" maxlength="4"/></td>
						</tr>
						<tr>
							<td align="right">Condition Type Description<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="conditionTypesName" name="conditionTypesName" class="input_field_medium validate[required,custom[onlyLettersNumbersSpace],maxSize[40],ajax[ajaxDescCheckingCall]]"  maxlength="40"/></td>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colspan="2">
					<%			if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("update")) {	%>
										<input type="button" value="View History" onclick="viewHistory()">
										<input type="submit" id="update" name="update" value="Update" onclick="set('updateConditionTypes')" />
										<input type="button" id="reset" name="reset" value="Reset" onclick="loadValues();"/>
					<%				}
								} else {	%>
									<input type="submit" id="save" name="save" value="Save" onclick="set('saveConditionTypes');" />
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
					<% 			}  	%>
								<input type="hidden" id="dispatch" name="dispatch" />
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>