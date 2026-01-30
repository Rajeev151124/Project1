<%@page import="com.cgsl.neura.bean.MasterMedicalInstructionTbl"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.configuration.MedicalInstructionDAO"%>
<jsp:useBean id="form"  class="com.cgsl.neura.bean.MasterMedicalInstructionTbl" scope="page" />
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
                $('#saveForm').trigger('submit');
			}
		<% 
		     MedicalInstructionDAO dao=new MedicalInstructionDAO();
		     String cst=dao.fetch();
			  String cno="";
	 		       cno=cst;
         %>
		
			function loadValues() {			
		<%		if(request.getAttribute("formBean") != null) {
					form 	=	(MasterMedicalInstructionTbl) request.getAttribute("formBean");
				} if(form.getMedicalInstructionId() != null && !form.getMedicalInstructionId().equals("") ) { %>
					    document.getElementById("medicalInstructionId").value = '<%=form.getMedicalInstructionId()%>';
		<%if(form.getMedicalInstructionDesc()!=null){
							String radremarks= form.getMedicalInstructionDesc();
							       radremarks = radremarks.replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>").replaceAll("\\\\", ">>222>>");%>
								   var notes= '<%=radremarks%>';
							       var ss2="'";							
							       var ss3="\\";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						 } while(notes.indexOf('>>222>>') != -1){
							notes = notes.replace('>>222>>',ss3 );
						 } 
							 document.getElementById("medicalInstructionDesc").value= notes;
						<%}%>
		<%		} if(form.getMedicalInstructionCode()!=null && !form.getMedicalInstructionCode().equals("")){ %>
	                    document.getElementById("medicalInstructionCode").value=	'<%=form.getMedicalInstructionCode()%>';
          <%    }  %>  
			    }
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
		<%		if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Medical Instruction', 
			            message:  '<%=status%>', 
			            timeout:   3000 
			        });
		<%		}	%>		
				loadValues();
			});
			
		function checkQuote() {
			if(event.keyCode == 34 || event.keyCode == 39 || event.keyCode == 92 || event.keyCode == 60 || event.keyCode == 62 || event.keyCode == 96 || event.keyCode == 126 || event.keyCode == 124) {
				event.keyCode = 0;
				return false;
			}
		}	
	 function validate(input) {
         input.value = input.value.replace(/[^A-Za-z0-9 ]/g, '');
		 if(event.keyCode == 34 || event.keyCode == 39 || event.keyCode == 92 || event.keyCode == 60 || event.keyCode == 62 || event.keyCode == 96 || event.keyCode == 126 || event.keyCode == 124) {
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
					<h3>Medical Instruction</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="saveMedicalInstructionAction.do" method="post">			
					<table width="100%">								
						<tr>
							<td align="right">Medical Instruction Code<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="medicalInstructionCode" name="medicalInstructionCode" class="input_field_medium validate[required]" readonly value="<%=cno%>" maxlength="4"/></td>
						</tr>
						<tr>
							<td align="right">Medical Instruction Description<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="medicalInstructionDesc" name="medicalInstructionDesc" style="text-transform: uppercase;" pattern="[A-Za-z0-9 ]+" 
         title="Only numbers, letters, and spaces are allowed."  class="input_field_medium validate[required]" style="width: 250px;" onkeyup="validate(this)" maxlength="99"/></td>
						</tr>

						<tr>
							<th class="tblFooters" align="right" colspan="2">
					<%			if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("update")) {	%>
										<input type="button" id="update" name="update" value="Update" class="addPointerEvents" onclick="set('update')" />
										<input type="button" id="updateReset" name="updateReset"  value="Reset" onclick="loadValues();" />
					<%				}
								} else {	%>
									<input type="button" id="save" name="save" value="Save" class="addPointerEvents" onclick="set('save');" />
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
					<% 			}  	%>
								<input type="hidden" id="dispatch" name="dispatch" />
								<input type="hidden" id="medicalInstructionId" name="medicalInstructionId" />
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>