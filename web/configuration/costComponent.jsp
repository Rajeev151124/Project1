<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MasterCostComponentTbl"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility ut = Utility.getInstance(); %>
<jsp:useBean id="form" class="com.cgsl.neura.bean.MasterCostComponentTbl" scope="page" />
	<head>
		<script>
		
			function set(target){
				document.saveForm.dispatch.value=target;
			}
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function viewHistory(){
				var value=document.getElementById('costComponentCode').value;
				targetWin = window.open('changeViewHistory.jsp?name=costComponent Code&id='+value+'&tbl=master_cost_component_tbl','127','width=500,height=300');
				targetWin.focus();
			}
			
			function loadValues(){
		<%		if(request.getAttribute("formBean")!=null){
					form =(MasterCostComponentTbl)request.getAttribute("formBean");%>
					document.getElementById("costComponentCode").value='<%=form.getCostComponentCode()%>';
					document.getElementById("costComponentDesc").value='<%=form.getCostComponentDesc()%>';
					document.getElementById("costComponentId").value='<%=form.getCostComponentId()%>';
					document.getElementById("costComponentCode").readOnly=true;
		<%		}%>
			}
			
			$(document).ready(function() {
				loadValues();
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
				<%			String msg="";
				if(request.getAttribute("message")!=null){
					msg=request.getAttribute("message").toString();
				}
				if(!msg.equals("")){%>
					jQuery.blockUI({ 
						theme:     true, 
						title:    'COST COMPONENT', 
						message:  '<%=msg%>', 
						timeout:   2000 
					});
		<%		}	%>	
			});
			
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Cost Component</h3>    
				</div>
				<form name="saveForm" id="saveForm" method="post" action="component.do">
					<table width="100%">
						<tr>
							<td width="50%" align="right">Cost Component Structure</td>
							<td>
								<select id="costStructId" name="costStructId" class="input_field_mdropdown">	
									<option  value=""></option>		
			<% 						try{
										Hashtable ht= ut.getCostComponentStructureList();
										ArrayList listOfIds =(ArrayList)ht.get("Ids");
										int id=0; String desc="";int costId=0;
										for(int i=0;i<listOfIds.size();i++){
											id = Integer.parseInt(listOfIds.get(i).toString());
											desc = ht.get(id).toString();
											if(form.getMasterCostComponentStructureTbl()!=null){
												costId=form.getMasterCostComponentStructureTbl().getCostComponentStructureId();
											}
											if(costId==id){%>
												<option selected value="<%=id%>" > <%=desc%></option>
			<%								}else{%>
												<option value="<%=id%>" > <%=desc%></option>
			<%								}
										}
									}catch(Exception ex){ex.printStackTrace();} %>	
								</select>
							</td>
						</tr>
						<tr>
							<td align="right"><span>Cost Component Code</span><span class="mandatory"> *</span></td>
							<td><input type="text" id="costComponentCode" name="costComponentCode" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLetterNumber],minSize[4],maxSize[4],ajax[ajaxCodeCheckingCall]]" maxlength="4"  / >	</td>					
						</tr>
						<tr>
							<td align="right"><span>Cost Component Description</span><span class="mandatory"> *</span></td>
							<td><input type="text" id="costComponentDesc" name="costComponentDesc" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLettersNumbersSpace],maxSize[40],ajax[ajaxDescCheckingCall]]"  maxlength="40"/>    </td>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colSpan="2">
			<%					if(request.getAttribute("buttonText")!=null){	
									if(request.getAttribute("buttonText").equals("update")){%>
										<input type="button" value="View History" onclick="viewHistory()" />
										<input name="update" type="submit" value="Update" id="update" onclick="set('updateCostComponent');"/>
										<input name="reset" type="button" value="Reset" id="reset" onclick="loadValues();"/>
			<%						}
								}else{%>
									<input name="save" type="submit" id="save" value="Save" onclick="set('saveCostComponent');"/>
									<input name="reset" type="reset" value="Reset" id="reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
			<%					}  %>
								<input type="hidden" name="dispatch" id="dispatch"/>
								<input type="hidden" name="costComponentId" id="costComponentId"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />	
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>	
	</body>