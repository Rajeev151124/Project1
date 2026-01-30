<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.bean.MasterPatientcategoryTbl" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util=Utility.getInstance();%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.MasterPatientcategoryTbl" scope="page" />
	<head>
		<style>
                .pointerEvents{
                pointer-events:none !important;
                }
		</style>
		<script>
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function set(target) {
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 3000)
				document.saveForm.dispatch.value	=	target;	
			}
			
			/*function viewHistory() {
				var value=document.getElementById('schemeCode').value;
				targetWin = window.open('changeViewHistory.jsp?name=Scheme Code&id='+value+'&tbl=master_scheme_tbl','127','width=500,height=300');
				targetWin.focus();
			}*/
			
			function loadValues() {
		<%		if(request.getAttribute("formBean") != null) {
					form 	=	(MasterPatientcategoryTbl) request.getAttribute("formBean");
				} if(form.getPatientCategoryCode() != null) { %>
					$("#patientCategoryCode").val('<%=form.getPatientCategoryCode()%>');
		<%		} if(form.getPatientCategoryDesc() != null) { %>	
					$("#patientCategoryDesc").val('<%=form.getPatientCategoryDesc()%>');
		<%		} if(form.getAmount() != null) { %>	
					$("#amount").val('<%=form.getAmount()%>');	
		<%		} if(form.getMsGlAccountSpTbl() != null && form.getMsGlAccountSpTbl().getGlAccountSpId() !=null ) { %>	
              		$("#glAccountSpDesc option[value='<%=form.getMsGlAccountSpTbl().getGlAccountSpId()%>']").attr("selected",true);					
		<%		} if(request.getAttribute("buttonText") != null) {	
					if(request.getAttribute("buttonText").equals("update")) {	%>	
						document.getElementById("patientCategoryCode").readOnly	= 	true;
						document.getElementById("patientCategoryDesc").readOnly	= 	true;
						document.getElementById("amount").readOnly	= 	true;
						$("#patientCategoryId").val('<%=form.getPatientCategoryId()%>');
		<%			}
				} %>
			}
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
		<%		if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Patient Category', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
		<%		}	%>		
				loadValues();
			});
		function Validate(event) {
                                var regex = new RegExp("[a-z 0-9 a A-Z ]");
                                var key = String.fromCharCode(event.charCode ? event.which : event.charCode);
                                if (!regex.test(key)) {
                                        event.preventDefault();
                                        return false;
                                }
                        }
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Patient Category</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="updatePatientCategory.do" method="post">			
					<table width="100%">								
						<tr>
							<td width="50%" align="right">Patient Category Code<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="patientCategoryCode" name="patientCategoryCode" style="text-transform:uppercase" onkeypress="return Validate(event)"; class="input_field_medium validate[required]" maxlength="10"/></td>
						</tr>
						<tr>
							<td align="right">Patient Category Description<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="patientCategoryDesc" name="patientCategoryDesc" style="text-transform:uppercase" onkeypress="return Validate(event)"; class="input_field_medium validate[required]" maxlength="40"/></td>
						</tr>
						<tr>
							<td align="right">Amount<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="amount" name="amount" style="text-transform:uppercase" class="input_field_medium validate[required,custom[amount]]" maxlength="40"/></td>
						</tr>
						<tr>
							<td align="right">G/L Account<span class="mandatory">*</span></td>
							<td align="left">
								<select id="glAccountSpDesc" name="glAccountSpDesc" style="text-transform:uppercase" class="input_field_mdropdown validate[required]">
									<option  value="">Select</option>
										<% try{
												 Hashtable ht			=	util.getGlAccountSp() ;
												 ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
												 Integer id=0; String desc="";
												 int glId=0;
												 if(form.getMsGlAccountSpTbl() != null) {
													glId		=	form.getMsGlAccountSpTbl().getGlAccountSpId(); 
												 }
											 	for(int i=0;i<listOfIds.size();i++){
													id = Integer.parseInt(listOfIds.get(i).toString());
													desc = ht.get(id).toString();
													if(id==glId ){%>
														<option selected="true" value="<%=id%>"> <%=desc%></option>
											   <%  	}else {  %>
														<option value="<%=id%>"> <%=desc%></option>
											  <%    }	
										  		} 
										 	}catch(Exception ex){
										 		ex.printStackTrace();
									 		} %>	
								</select>
							</td>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colspan="2">
					<%			if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("update")) {	%>
										<!-- <input type="button" value="View History" onclick="viewHistory()">-->
										<input type="submit" id="update" name="update" value="Update" class="addPointerEvents" onclick="set('update')" />
										<input type="button" id="reset" name="reset" value="Reset" onclick="loadValues();"/>
					<%				}
								} else {	%>
									<input type="submit" id="save" name="save" value="Save" class="addPointerEvents" onclick="set('save');" />
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
					<% 			}  	%>
								<input type="hidden" id="dispatch" name="dispatch" />
								<input type="hidden" id="patientCategoryId" name="patientCategoryId" />
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>