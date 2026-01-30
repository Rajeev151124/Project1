<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MasterDietTypeTbl" %>
<jsp:useBean id="form" class="com.cgsl.neura.bean.MasterDietTypeTbl" scope="page" />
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
				var value=document.getElementById('dietTypeCode').value;
				targetWin = window.open('changeViewHistory.jsp?name=Diet Type Code&id='+value+'&tbl=master_diet_type_tbl','127','width=500,height=300');
				targetWin.focus();
			} */
			
			
			function loadValues() {
			<%	if(request.getAttribute("formBean") != null) {
					form 	=	(MasterDietTypeTbl) request.getAttribute("formBean");
					 if(form.getDietTypeCode() != null) { %>
						$("#dietTypeCode").val('<%=form.getDietTypeCode()%>');
			<%		} if(form.getDietTypeDesc() != null) { %>	
						$("#dietTypeDesc").val('<%=form.getDietTypeDesc()%>');
			<%		} if(form.getIsBreakFast() != null && form.getIsBreakFast().toString().equals("1")) { %>
						$("#breakfast").prop('checked', true);			
			<%		} 
			
			if(form.getActiveStatus()!=null){%>
			//alert('<%=form.getActiveStatus()%>');
			var val1="";
			<%if(form.getActiveStatus()==0){%>
			val1 = 'inactive';
			//alert(val1);
			<%}else{%>
			val1 = 'active';
			<%}%>
						$("select[name='Status'] option[value='"+val1+"']").attr("selected", true);
			<%		}
			
			
			
			if(request.getAttribute("buttonText") != null) {	
						if(request.getAttribute("buttonText").equals("update")) {	%>	
							document.getElementById("dietTypeCode").readOnly	= 	true;
							$("#dietTypeId").val('<%=form.getDietTypeId()%>');
			<%			}
					}	
				}%>
			}
			
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
		<%		if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Diet Type', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
		<%		}	%>		
				loadValues();
				
					$('#dietTypeDesc').on('keypress', function (e) {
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
					<h3>Diet Type</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="saveDietTypeAction.do" method="post">			
					<table width="100%">								
						<tr>
							<td align="right">Diet Type Code<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="dietTypeCode" name="dietTypeCode" style="text-transform:uppercase" onkeypress="return Validate(event)"; class="input_field_medium validate[required,custom[onlyLetterNumber],minSize[4]]" maxlength="4" oninput="filterInput(this)"/></td>
						</tr>
						<tr>
							<td align="right">Diet Type Name<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="dietTypeDesc" name="dietTypeDesc" style="text-transform:uppercase" onkeypress="return Validate(event)"; class="input_field_medium validate[required]" maxlength="40"/></td>
						</tr>
						<tr>
							<td align="right">Breakfast</td>
							<td align="left"><input type="checkbox" id="breakfast" name="breakfast" /></td>
						</tr>
						
						<tr>
										<td align=right> Active Status<span class="mandatory">*</span></td>  
										<td><SELECT id="Status" name="Status" style="text-transform:uppercase" class="input_field_mdropdown validate[required]">
											<!-- <option  value="">Select</option> -->
											<option value="active"> Active</option>
											<option value="inactive"> In Active</option>
											</SELECT>
										
									</tr>
									
						<tr>
							<th class="tblFooters" align="right" colspan="2">
					<%			if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("update")) {	%>
										<!--  <input type="button" value="View History" onclick="viewHistory()"> -->
										<input type="submit" id="update" class="addPointerEvents" name="update" value="Update" onclick="set('update')" />
										<input type="button" id="reset" name="reset" value="Reset" onclick="loadValues();"/>
					<%				}
								} else {	%>
									<input type="submit" id="save" class="addPointerEvents" name="save" value="Save" onclick="set('save');" />
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
					<% 			}  	%>
								<input type="hidden" id="dispatch" name="dispatch" />
								<input type="hidden" id="dietTypeId" name="dietTypeId" />
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>