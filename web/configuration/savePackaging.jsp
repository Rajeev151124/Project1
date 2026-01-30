<%@page import="com.cgsl.neura.bean.MasterPackagingTbl"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Date"%>
<%@ page import="java.text.SimpleDateFormat"%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.MasterPackagingTbl" scope="page" />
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
			
			function viewHistory() {
				var value=document.getElementById('packId').value;
				targetWin = window.open('changeViewHistory.jsp?name=Packaging Code ID&id='+value+'&tbl=master_packaging_tbl','127','width=500,height=300');
				targetWin.focus();
			}
			
			function loadValues() {
		<%		if(request.getAttribute("formBean") != null) {
					form 	=	(MasterPackagingTbl)request.getAttribute("formBean");
			} if(form.getPackCode() != null) { %>
					$("#packCode").val('<%=form.getPackCode()%>');
		<%		} if(form.getPackDesc() != null) { %>	
					$("#packDesc").val('<%=form.getPackDesc()%>');
		<%		} if(form.getValidTo() != null) {
					String[] splited = form.getValidTo().split("\\s+");%>	
					  $("#expDate").val('<%=splited[0]%>');
					 $("#expDate1").val('<%=splited[1]%>'); 
		<%		} if(request.getAttribute("buttonText") != null) {	
					if(request.getAttribute("buttonText").equals("update")) {	%>	
						document.getElementById("packCode").readOnly= 	true;
						$("#packId").val('<%=form.getPackId()%>');
		<%			}
				} %>
			}
			
			function filterInput(input) {
			    // Remove special characters and enforce uppercase
			    input.value = input.value.replace(/[^a-zA-Z0-9]/g, '');
			}
			
			
			function filterInput1(input) {
			    // Remove special characters and enforce uppercase
			    input.value = input.value.replace(/[^a-zA-Z0-9]/g, '');
			}
			
			
			
			
			
			
			
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
		<%		if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Packaging', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
		<%		}	%>		
				loadValues();
				
				$('#packDesc').on('keypress', function (e) {
    var ingnore_key_codes = [34, 39,92,96, 124,126,60,62 ];
    if ($.inArray(e.which, ingnore_key_codes) >= 0) {
        e.preventDefault();
    } else {
        $(".error").hide();
    }
});
$('#packCode').on('keypress', function (e) {
    var ingnore_key_codes = [34, 39,92,96, 124,126,60,62 ];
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
$("#update").click(function(){
	document.getElementById("update").style.pointerEvents = "none";
						 setTimeout(function () {          
                         document.getElementById("update").style.pointerEvents = "unset";
						}, 2000);
});
				
			});

		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Save Packaging</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="savePackagingAction.do" method="post">			
					<table width="100%">								
						<tr>
							<td width="50%" align="right">Packaging Code<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="packCode" name="packCode" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLetterNumber],minSize[4],maxSize[6]]" maxlength="6" oninput="filterInput(this)"   /></td>
						</tr>
						<tr>
							<td align="right">Packaging Description<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="packDesc" name="packDesc" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLettersNumbersSpace]" maxlength="40" oninput="filterInput1(this)" /></td>
						</tr>
						<tr>
							<td align="right">Expiry Date<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="expDate" name="expDate" style="text-transform:capitalize; width:45px;" class="input_field_medium validate[required]" maxlength="5" oninput="this.value = this.value.replace(/[^0-9]/g, '');" />
								<select name="expDate1" id="expDate1"   style="text-transform:uppercase" class="input_field_medium validate[required]">	
									<option  value="">Select</option>
									<option  value="days">Days</option>
									<option  value="months">Months</option>
									<option  value="years">Years</option>
								</select></td>
							<td colspan="2"></td> 
						</tr>
						<tr>
							<th class="tblFooters" align="right" colspan="2">
					<%			if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("update")) {	%>
										<input type="button" value="View History" onclick="viewHistory()">
										<input type="submit" id="update" name="update" value="Update" class="addPointerEvents"  onclick="set('update')" />
										<input type="button" id="reset" name="reset" value="Reset" onclick="loadValues();"/>
					<%				}
								} else {	%>
									<input type="submit" id="save" name="save" value="Save" class="addPointerEvents"  onclick="set('save');" />
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
					<% 			}  	%>
								<input type="hidden" id="dispatch" name="dispatch" />
								<input type="hidden" id="packId" name="packId" value=""/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>