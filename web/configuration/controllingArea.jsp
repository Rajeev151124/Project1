<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MasterControlAreaTbl" %>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Hashtable"%>
<%@page import="com.cgsl.neura.utility.Utility"%>
<% Utility util = Utility.getInstance(); %>
<%!@SuppressWarnings("unchecked")%>
<jsp:useBean id="gl" class="com.cgsl.neura.bean.MasterControlAreaTbl" scope="page" />
	<head>
		<script type="text/javascript" src="js/ajax.js"></script>
		<script>
		
			function set(target) {
				document.saveForm.dispatch.value=target;
			}
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function setStatus() {
				if(document.insertForm.relevantCashflow.checked) {
					document.insertForm.relevantCashflow.value	=	true;
				}else {
					document.insertForm.relevantCashflow.value	=	false;
				}
			}
			
			function getvaluesforCA(items){	
				if(items != "") {
					var output=items.toString();
					var gl=output.split(",");	
					document.getElementById('chartOfAccountsId').value=gl[0];
					var glid=gl[1].toString();
					var glName=glid.split(":");				
					if(glName[0] != undefined) {
						document.getElementById('chartOfAccountsDesc').value=glName[0];
					}else {
						document.getElementById('chartOfAccountsDesc').value="";
					}
					var fy=glName[1].toString();
					var fyid=fy.split("~");
					document.getElementById('fiscalYearVariantID').value=fyid[0];
					if(fyid[1] != undefined) {
						document.getElementById('fyVariantDesc').value=fyid[1];
					}else {
						document.getElementById('fyVariantDesc').value="";
					}
				} else {
					document.getElementById('chartOfAccountsId').value		=	"";
					document.getElementById('chartOfAccountsDesc').value	=	"";
					document.getElementById('fiscalYearVariantID').value	=	"";
					document.getElementById('fyVariantDesc').value			=	"";
				}
			}			
			
			function viewHistory() {
				var value	=	document.getElementById('controlAreaId').value;
				targetWin = window.open('changeViewHistory.jsp?name=controlArea Code&id='+value+'&tableName=master_control_area_tbl','127','width=500,height=300')
				targetWin.focus();
			}

			function loadValues() {
		<%		if(request.getAttribute("cAform")!=null){
						gl =(MasterControlAreaTbl)request.getAttribute("cAform");
					}if(gl.getControlAreaCode()!=null){ %>	
					  document.getElementById("controlAreaCode").value='<%=gl.getControlAreaCode()%>';
					  document.getElementById("controlAreaId").value	= '<%=gl.getControlAreaId()%>';
				  
                <%	}if(gl.getControlAreaDesc()!=null){ %>		
					  document.getElementById("controlAreaDesc").value='<%=gl.getControlAreaDesc()%>';
				
                <%	}if(gl.getMasterCurrencyTbl()!=null && gl.getMasterCurrencyTbl().getCurrencyId()!=null){ %>		
					  document.getElementById("currencyType").value='<%=gl.getMasterCurrencyTbl().getCurrencyId()%>';	
                
                <%	}if(gl.getMasterCostCenterHierarchyTbl()!=null && gl.getMasterCostCenterHierarchyTbl().getCostCenterHierarchyId()!=null){ %>		
					  document.getElementById("costCenterHierarchyId").value='<%=gl.getMasterCostCenterHierarchyTbl().getCostCenterHierarchyId()%>';	   
				
                <%	}if(gl.getChartOfAccountsTbl()!=null && gl.getChartOfAccountsTbl().getChartOfAccountsId()!=null ){ %>		
				      document.getElementById("chartOfAccountsDesc").value='<%=gl.getChartOfAccountsTbl().getChartOfAccountsDesc()%>';
		        
                <%	}if(gl.getMasterFyVariantTbl()!=null && gl.getMasterFyVariantTbl().getFyVariantId()!=null){ %>		
			          document.getElementById("fyVariantDesc").value='<%=gl.getMasterFyVariantTbl().getFyVariantDesc()%>';
		        
                <%	}if(request.getAttribute("buttonText")!=null) {	
						if(request.getAttribute("buttonText").equals("update")){ %>	
							document.getElementById("serviceEntity").readOnly	= true;
				<%	}
					} 	%>
			}
			
			$(document).ready(function(){
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
				<%	String locStatus = "";
					if(request.getAttribute("message")!=null){
						locStatus =(String)request.getAttribute("message"); 
						//System.out.println("locasttatus"+locStatus);
					}if(!locStatus.equals("")) {%>
						jQuery.blockUI({ 
			            theme:     true, 
			            title:    'CONTROLLING AREA', 
			            message:  '<%=locStatus%>', 
			            timeout:   2000 
			        });
				<%	}  %>
				loadValues();
			});
			
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Controlling Area</h3>    
				</div>
				<form name="saveForm"  id="saveForm" action="controlAction.do" method="post">
					<table width="100%">
						<tr>
							<td width="50%" align="right">Service Entity <span class="mandatory">*</span></td>
							<td><select id="serviceEntity" name="serviceEntity" onchange="getServiceEntityFromControllingArea(this.value)" class="input_field_mdropdown validate[required]" >
								<option value="">Select</option>
<% 								try {
									Hashtable ht		= 	util.getServiceEntityList();
									ArrayList listOfIds =	(ArrayList)ht.get("Ids");
									Integer  glid=0;String desc=""; int sid=0;
									if(gl.getMasterServiceEntityTbl()!= null) {
										sid=gl.getMasterServiceEntityTbl().getServiceEntityId(); 
									}
									if(listOfIds!=null) {
										for(int i=0;i<listOfIds.size();i++) {
											glid 		= 	Integer.parseInt(listOfIds.get(i).toString());
											desc 		= 	ht.get(glid).toString();	
											if(gl.getMasterServiceEntityTbl()!=null) {
												if(sid==glid) {		%>
													<option value="<%=glid%>" selected> <%=desc%></option>
<%												}	
											}else {		%>
												<option value="<%=glid%>" > <%=desc%></option>
<% 											}
										}
									}
								}catch(Exception ex) {
									ex.printStackTrace();
								}	%>
							</select></td>
						</tr>
						<tr>
							<td align="right">Controlling Area code <span class="mandatory">*</span></td>
							<td>
								<input type="text" id="controlAreaCode" name="controlAreaCode" class="input_field_medium validate[required,custom[onlyLetterNumber],minSize[4],maxSize[4]]" maxlength="4"  />
							</td>
						</tr>
						<tr>
							<td align="right">Controlling Name <span class="mandatory">*</span></td>
							<td><input type="text" id="controlAreaDesc" name="controlAreaDesc" class="input_field_medium validate[required,custom[onlyLettersNumbersSpace],maxSize[40]]" maxlength="40"/></td>
						</tr>
						<tr>
							<td align="right">Currency Type </td>
							<td><select id="currencyType" name="currencyType"  class="input_field_mdropdown validate[required]" >
								<option value="">Select</option>
<% 								try {
									Hashtable ht		= 	util.getCurrenceTypeMasterList();
									ArrayList listOfIds =	(ArrayList)ht.get("Ids");
									String  glid="";String desc="";String cId="";
									if(gl.getMasterCurrencyTbl()!=null) {
										cId=new java.lang.Long(gl.getMasterCurrencyTbl().getCurrencyId()).toString();
										System.out.println("CurrencyId : "+cId);	
									}
									if(listOfIds!=null) {
										for(int i=0;i<listOfIds.size();i++) {
											glid 		= 	listOfIds.get(i).toString();
											desc 		=	ht.get(Integer.parseInt(glid)).toString();	 
												if(glid.equals(cId)) {		%>
													<option value="<%=glid%>" selected> <%=desc%></option>
<%												} else {	%>
												<option value="<%=glid%>"> <%=desc%></option>
<% 											 }
										}
									}
								}catch(Exception ex) {
									ex.printStackTrace();
								}	 %>
							</select></td>
						</tr>
						<tr>
							<td align="right">Chart Of Accounts <span class="mandatory">*</span></td>
							 <TD width="50%" >
							 <% if(gl.getChartOfAccountsTbl()!=null){ %>
								<input type="text" name="chartOfAccountsDesc" id="chartOfAccountsDesc" class="input_field_medium validate[custom[onlyLettersNumbersSpace],maxSize[40]]" maxlength="40" value="<%=gl.getChartOfAccountsTbl().getChartOfAccountsDesc()%>" readOnly="true" />	
								<input type="hidden" id="chartOfAccountsId" name="chartOfAccountsId" value="<%=gl.getChartOfAccountsTbl().getChartOfAccountsId()%>"  />									 
							<% }else{  %>	
								<input type="text" name="chartOfAccountsDesc" id="chartOfAccountsDesc" class="input_field_medium validate[custom[onlyLettersNumbersSpace],maxSize[40]]" maxlength="40" value=""/>
								<input type="hidden" id="chartOfAccountsId" name="chartOfAccountsId"value="" />										
							 <% }  %>
							 </TD>
						</tr>
						<tr>
							<td align="right">Fiscal Year Variant <span class="mandatory">*</span></td>
							<TD width="50%" >
							<% if(gl.getMasterFyVariantTbl()!=null){ %>
							 <input type="text" name="fyVariantDesc" id="fyVariantDesc" value="<%=gl.getMasterFyVariantTbl().getFyVariantDesc()%>"  readOnly="true" />	
							<input type="hidden" id="fiscalYearVariantID" name="fiscalYearVariantID" class="input_field_medium validate[custom[onlyLettersNumbersSpace],maxSize[40]]" maxlength="40" value="<%=gl.getMasterFyVariantTbl().getFyVariantId()%>" >									 
								<% }else{  %>
							<input type="text" name="fyVariantDesc" id="fyVariantDesc" value="" />
							<INPUT type="hidden" id="fiscalYearVariantID" name="fiscalYearVariantID" class="input_field_medium validate[custom[onlyLettersNumbersSpace],maxSize[40]]" maxlength="40" value="" >
								 <% }  %>
							</TD>
						</tr>
						<tr>
							<td align="right">Cost Center Hierarchy <span class="mandatory">*</span></td>
							<td><select id="costCenterHierarchyId" name="costCenterHierarchyId"  class="input_field_mdropdown validate[required]" >
								<option value="">Select</option>
<% 								try {
									Hashtable ht		= 	util.getCchList();
									ArrayList listOfIds =	(ArrayList)ht.get("Ids");
									String  glid="";String desc="";String cId="";
									if(gl.getMasterCostCenterHierarchyTbl() != null) {
										cId=new java.lang.Long(gl.getMasterCostCenterHierarchyTbl().getCostCenterHierarchyId()).toString();
										System.out.println("cost Id : "+cId);	
									}
									if(listOfIds!=null) {
										for(int i=0;i<listOfIds.size();i++) {
											glid 		= 	listOfIds.get(i).toString();
											desc 		=	ht.get(Integer.parseInt(glid)).toString();	 
											if(glid.equals(cId)) {		%>
												<option value="<%=glid%>" selected> <%=desc%></option>
<%											}
											else {	%>
												<option value="<%=glid%>"> <%=desc%></option>
<% 											}
										}
									}
								}catch(Exception ex) {
									ex.printStackTrace();
								}	 %>
							</select></td>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colspan="2"> 
<%								if(request.getAttribute("buttonText")!=null) {	
									if(request.getAttribute("buttonText").equals("update")) {   	%>
										<input type="button" value="View History" onclick="viewHistory()">
										<input name="update" type="submit" value="Update" id="update" onclick="set('update');"/>
										<input type="button" id="reset" name="reset" value="Reset" onclick="loadValues();"/>
<%								    }
								}else {	  	%>
									<input name="save" type="submit" id="save" value="Save" onclick="set('save');"/>
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
<% 								}  	%>
								<input type="hidden" name="dispatch" id="dispatch"/>
								<input type="hidden" name="company" id="company"/>
								<input type="hidden" name="controlAreaId" id="controlAreaId"/>
								<input type="hidden" name="cType" id="cType"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>	
		</div>	
	</body>