<%@page import="com.cgsl.neura.bean.MasterIndicatorsTbl"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.MasterIndicatorsTbl" scope="page" />
	<head>
		<style>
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
				document.saveForm.dispatch.value	=	target;	
				
			}
			
			function filterInput(input) {
			    // Remove special characters and enforce uppercase
			    input.value = input.value.replace(/[^a-zA-Z0-9]/g, '');
			}
			
			function filterInput1(input) {
			    // Remove special characters and enforce uppercase
			    input.value = input.value.replace(/[^a-zA-Z0-9]/g, '');
			}
			
			
			function viewHistory() {
				var value=document.getElementById('indicatorsCode').value;
				targetWin = window.open('changeViewHistory.jsp?name=indicators Code ID&id='+value+'&tbl=master_indicators_tbl','127','width=500,height=300');
				targetWin.focus();
			}
			
			function loadValues() {
		<%		if(request.getAttribute("formBean") != null) {
						form 	=	(MasterIndicatorsTbl)request.getAttribute("formBean");
				} if(form.getIndicatorCode() != null) { %>
					$("#indicatorCode").val('<%=form.getIndicatorCode()%>');
		<%		} if(form.getIndicatorDesc() != null) { %>	
				var descIndicator = "<%=form.getIndicatorDesc()%>".replace(/'/g, "\'");  
				$("#indicatorDesc").val(descIndicator);
		<%		} if(request.getAttribute("buttonText") != null) {	
					if(request.getAttribute("buttonText").equals("update")) {	%>	
						document.getElementById("indicatorCode").readOnly= 	true;
						$("#indicatorId").val('<%=form.getIndicatorId()%>');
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
			            title:    'Indicators', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
		<%		}	%>		
				loadValues();

$('#indicatorDesc').on('keypress', function (e) {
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
					<h3>Indicators</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="saveIndicatorsAction.do" method="post">			
					<table width="100%">								
						<tr>
							<td width="50%" align="right">Indicators Code<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="indicatorCode" name="indicatorCode" class="input_field_medium validate[required,custom[onlyLetterNumber],minSize[4],maxSize[6]]" maxlength="6" style="text-transform:uppercase" oninput="filterInput(this)" /></td>
						</tr>
						<tr>
							<td align="right">Indicators Description<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="indicatorDesc" name="indicatorDesc" style="text-transform:uppercase" class="input_field_medium validate[required]" maxlength="40"  oninput="filterInput1(this)"/></td>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colspan="2">
					<%			if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("update")) {	%>
										<!-- <input type="button" value="View History" onclick="viewHistory()"> -->
										<input type="submit" id="update" name="update" value="Update" onclick="set('update')" />
										<input type="button" id="reset" name="reset" value="Reset" onclick="loadValues();"/>
					<%				}
								} else {	%>
									<input type="submit" id="save" name="save" value="Save" onclick="set('save');" />
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
					<% 			}  	%>
								<input type="hidden" id="dispatch" name="dispatch" />
								<input type="hidden" id="indicatorId" name="indicatorId" value=""/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>