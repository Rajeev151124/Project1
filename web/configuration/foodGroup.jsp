<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MasterDietGrpTbl" %>
<jsp:useBean id="form" class="com.cgsl.neura.bean.MasterDietGrpTbl" scope="page" />
	<head>
	<style>
                .pointerEvents{
                pointer-events:none !important;
                }
                html, body {
                overflow-y: auto;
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
			
			/* function viewHistory() {
				var value=document.getElementById('dietGrpCode').value;
				targetWin = window.open('changeViewHistory.jsp?name=Food Group Code&id='+value+'&tbl=master_diet_grp_tbl','127','width=500,height=300');
				targetWin.focus();
			} */
			
			function loadValues() {
				<%		if(request.getAttribute("formBean") != null) {
							form 	=	(MasterDietGrpTbl) request.getAttribute("formBean");
						} if(form.getDietGrpCode() != null) { %>
							$("#dietGrpCode").val('<%=form.getDietGrpCode()%>');
				<%		} if(form.getDietGrpDesc() != null) { %>	
							$("#dietGrpDesc").val('<%=form.getDietGrpDesc()%>');
				<%		} if(request.getAttribute("buttonText") != null) {	
							if(request.getAttribute("buttonText").equals("update")) {	%>	
								document.getElementById("dietGrpCode").readOnly	= 	true;
								$("#dietGrpId").val('<%=form.getDietGrpId()%>');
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
			            title:    'Food Group', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
		<%		}	%>		
				loadValues();
				
					$('#dietGrpDesc').on('keypress', function (e) {
	var ingnore_key_codes = [34, 39,92,124,126,60,62];
    if ($.inArray(e.which, ingnore_key_codes) >= 0) {
        e.preventDefault();
        //$(".error").html("only valid characters are allowed").show();
    } else {
       // $(".error").hide();
		}
	});
	
			});
function Validate(event) {
                                var regex = new RegExp("[a-z A-Z 0-9-+\/|.,()@#&=:;%]");
                                var key = String.fromCharCode(event.charCode ? event.which : event.charCode);
                                if (!regex.test(key)) {
                                        event.preventDefault();
                                        return false;
                                }
                        }
		function filterInput(input) {
		    // Remove special characters and enforce uppercase
		    input.value = input.value.replace(/[^a-zA-Z0-9]/g, '');
		}     
                        
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Food group</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="saveFoodGroupAction.do" method="post">			
					<table width="100%">								
						<tr>
							<td align="right">Food Group Code<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="dietGrpCode" name="dietGrpCode" style="text-transform:uppercase" onkeypress="return Validate(event)"; class="input_field_medium validate[required,custom[onlyLetterNumber],minSize[4]]" maxlength="4" oninput="filterInput(this)"/></td>
						</tr>
						<tr>
							<td align="right">Description<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="dietGrpDesc" name="dietGrpDesc" style="text-transform:uppercase" onkeypress="return Validate(event)"; class="input_field_medium validate[required]" maxlength="40"/></td>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colspan="2">
					<%			if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("update")) {	%>
										<!--  <input type="button" value="View History" onclick="viewHistory()"> -->
										<input type="submit" id="update" name="update" class="addPointerEvents" value="Update" onclick="set('update')" />
										<input type="button" id="reset" name="reset" value="Reset" onclick="loadValues();"/>
					<%				}
								} else {	%>
									<input type="submit" id="save" name="save" class="addPointerEvents" value="Save" onclick="set('save');" />
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
					<% 			}  	%>
								<input type="hidden" id="dispatch" name="dispatch" />
								<input type="hidden" id="dietGrpId" name="dietGrpId" />
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>