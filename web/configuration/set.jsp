<%@page import="com.cgsl.neura.bean.MasterSetTbl"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.bean.MasterSetTbl"%>
<%@ page import="com.cgsl.neura.bean.MasterDepartmentTbl"%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.MasterSetTbl" scope="page" />
<% Utility util = Utility.getInstance();%>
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
			
			function viewHistory() {
				var value=document.getElementById('setId').value;
				targetWin = window.open('changeViewHistory.jsp?name=Set Code ID&id='+value+'&tbl=master_set_tbl','127','width=500,height=300');
				targetWin.focus();
			}
			
			

			function filterInput(input) {
			    // Remove special characters and enforce uppercase
			    input.value = input.value.replace(/[^a-zA-Z0-9]/g, '');
			}

			
			function loadValues() {
				<%		if(request.getAttribute("formBean") != null) {
							form 	=	(MasterSetTbl)request.getAttribute("formBean");
						}if(form.getSetId() != null) { %>
							$("#setId").val('<%=form.getSetId()%>');
				<%		}
						if(form.getSetCode() != null) { %>
							$("#setCode").val('<%=form.getSetCode()%>');
				<%		}if(form.getSetDesc() != null) { %>				
							var descSet = "<%=form.getSetDesc()%>".replace(/'/g, "\'");        
							$("#setDesc").val(descSet);
				<%		} if(form.getMasterSterilizationTbl()!= null) { %>	
							$("#typeSterilization option[value='<%=form.getMasterSterilizationTbl().getSterlId()%>']").attr("selected",true);
					      $("#typeSterilization option[value!='<%=form.getMasterSterilizationTbl().getSterlId()%>']").attr("disabled","disabled");
				<%		} 
            				if(request.getAttribute("buttonText") != null) {	
							if(request.getAttribute("buttonText").equals("update")) {	%>	
								document.getElementById("setCode").readOnly= 	true;
								$("#setId").val('<%=form.getSetId()%>');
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
			            title:    'Set Materials', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
		<%		}	%>		
				loadValues();
$('#setDesc').on('keypress', function (e) {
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
					<h3>Sets</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="saveSetAction.do" method="post">			
					<table width="100%">								
						<tr>
							<td width="25%" align="right">Set Code<span class="mandatory">*</span></td>
							<td align="left"><input type="hidden" id="setId" name="setId"  class="input_field_medium validate[required,custom[onlyNumbers]]" maxlength="20"  /><input type="text" id="setCode" name="setCode" class="input_field_medium validate[required,custom[onlyLetterNumber],minSize[4],maxSize[6]]" maxlength="6" style="text-transform:uppercase" oninput="filterInput(this)"/></td>
						</tr>
						<tr>
							<td align="right">Description<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="setDesc" name="setDesc" style="text-transform:uppercase" class="input_field_medium validate[required]" maxlength="40"/></td>
						</tr>
						<tr>
							<td width="25%" align="right">Type of Sterilization<span class="mandatory">*</span></td>
							<td  width="25%" >
								<select name="typeSterilization" id="typeSterilization" style="text-transform:uppercase" class="input_field_mdropdown validate[required]">
								<option  value="">Select</option>	
					<% 		try {
								Hashtable ht		= 	util.getMasterSterilization();
									ArrayList listOfIds =	(ArrayList) ht.get("Ids");
									int  id			=   0;
									String desc			=	"";
									for(int i=0;i<listOfIds.size();i++) {
										id 				= Integer.parseInt(listOfIds.get(i).toString());
										desc 			= 	ht.get(id).toString();%>
										<option value="<%=id%>" > <%=desc%></option>			 
					<%				}
								}
							 catch(Exception ex) {
								ex.printStackTrace();
							} 	%>
							
								</select>									
							</td>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colspan="2">
								<%			if(request.getAttribute("buttonText") != null) {	
												if(request.getAttribute("buttonText").equals("update")) {	%>
													<input  type="button" value="View History" onclick="viewHistory()">
													<input type="submit" id="update" name="update" value="Update" onclick="set('update')" />
													<input type="button" id="reset" name="reset" value="Reset" onclick="loadValues();"/>
								<%				}
											} else {	%>
												<input type="submit" id="save" name="save" value="Save" onclick="set('save');" />
												<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
								<% 			}  	%>
								<input type="hidden" id="dispatch" name="dispatch" />
								<input type="hidden" id="setId" name="setId" value=""/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>