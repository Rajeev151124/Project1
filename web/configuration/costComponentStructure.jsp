<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MasterCostComponentStructureTbl"%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.MasterCostComponentStructureTbl" scope="page"/>
	<head>
		<script>
	<%
		TokenProcessor tp		=	TokenProcessor.getInstance();
		tp.saveToken(request);
	%>
			function loadValues(){
		<%		if(request.getAttribute("formBean")!=null){
					form =(MasterCostComponentStructureTbl)request.getAttribute("formBean");%>
					$("#costComponentStructureCode").val('<%=form.getCostComponentStructureCode()%>');
					$("#costComponentStructureDesc").val('<%=form.getCostComponentStructureDesc()%>');
					$("#costComponentStructureId").val('<%=form.getCostComponentStructureId()%>');
					$("#costComponentStructureCode").readOnly=true;
		<%		}%>
			}

			function viewHistory(){
				var value=document.getElementById('costComponentStructureCode').value;
				targetWin = window.open('changeViewHistory.jsp?name=costComponentStructure Code&id='+value+'&tbl=master_cost_component_structure_tbl','127','width=500,height=300');
				targetWin.focus();
			}
			
			function set(target){
				document.saveForm.dispatch.value=target;
			}
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
		<%		String msg="";
				if(request.getAttribute("message")!=null){
					msg=request.getAttribute("message").toString();
				}
				if(!msg.equals("")){%>
					jQuery.blockUI({ 
			            theme:     true, 
			            title:    'COST COMPONENT STRUCTURE', 
			            message:  '<%=msg%>', 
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
					<h3>Cost Component Structure</h3>    
				</div>
				<form name="saveForm" id="saveForm" method="post" action="structure.do" >			
					<table width="100%">
						<tr>
							<td align=right width="50%">Cost Component Structure Code <span class="mandatory">*</span></td>
							<td ><input type="text" id="costComponentStructureCode" name="costComponentStructureCode" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLetterNumber],minSize[4],maxSize[4],ajax[ajaxCodeCheckingCall]]" maxlength="4" /></td>
						</tr>	
						<tr>
							<td align=right>Cost Component Structure Description <span class="mandatory">*</span></td>
							<td><input type="text" id="costComponentStructureDesc" name="costComponentStructureDesc" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLettersNumbersSpace],maxSize[40],ajax[ajaxDescCheckingCall]]" maxlength="40"/> </td>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colSpan="2">
<%								if(request.getAttribute("buttonText")!=null){	
									if(request.getAttribute("buttonText").equals("update")){%>
										<input type="button" value="View History" onClick="viewHistory()">
										<input name="update" type="submit" value="Update" id="update" onclick="set('updateCostCompStructure');"/>
										<input name="reset" type="Button" value="Reset" id="reset" onclick="loadValues();"/>
		<%							}
								}else{	%>
									<input name="save" type="submit" id="save" value="Save" onclick="set('saveCostCompStructure');"/>
									<input name="reset" type="reset" value="Reset" id="reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
<%								}  %>
								<input type="hidden" name="dispatch" id="dispatch"/>
								<input type="hidden" name="costComponentStructureId" id="costComponentStructureId"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>			
				</form>
			</div>
		</div>
	</body>