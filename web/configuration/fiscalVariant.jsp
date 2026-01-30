<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MasterFyVariantTbl" %>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.MasterFyVariantTbl" scope="page" />
	<head>
		<script>
		
			function set(target) {
				document.saveForm.dispatch.value=target;
			}
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function addOption(selectbox,text) {	
				var optn 																= 	document.createElement("OPTION");
				optn.text 																= 	text;
				optn.value 																= 	text;
				var len																	=	selectbox.options.length;
				for(i=0;i<len;i++) {
					if(selectbox.options[i].value==text) {
						selectbox.options[i].selected									= 	true;
					}
				}
			}
			
			function viewHistory(){
				var value=document.getElementById('fyVariantCode').value;
				targetWin = window.open('changeViewHistory.jsp?name=Fiscal Variant&id='+value+'&tbl=master_fy_variant_tbl','127','width=500,height=300')
				targetWin.focus();
			}
			
			function loadValues() {
		<%		if(request.getAttribute("ccform")!=null){
					bean	=	(MasterFyVariantTbl)request.getAttribute("ccform");
					if(bean.getFyVariantDesc() != null && bean.getFyVariantDesc() != "") {
						String[] fiscalYear												=	bean.getFyVariantDesc().split("-");
						String from1													=	fiscalYear[0];
						String to1														=	fiscalYear[1];	%>
						addOption(document.getElementById("fromMonth"),'<%=from1%>');
						addOption(document.getElementById("toMonth"),'<%=to1%>');
			<%		} %>
						document.getElementById("fyVariantId").value='<%=bean.getFyVariantId()%>';
						document.getElementById("fyVariantCode").value='<%=bean.getFyVariantCode()%>';
						document.getElementById("fyVariantCode").readOnly=true;
						document.getElementById("noOfPostingPeriods").value='<%=bean.getNoOfPostingPeriods()%>';
						document.getElementById("noOfSpecialPeriods").value='<%=bean.getNoOfSpecialPeriods()%>';
			<%	} 	%>	
			}
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			<%	if(request.getAttribute("Status")!=null) { 
					String id ="";
					String st = (String)request.getAttribute("Status");
				     if(request.getAttribute("id")!=null) {
				       id =  (String)request.getAttribute("id");}%>	
					jQuery.blockUI( { 
						theme:     true, 
						title:    'FISCAL VARIANT', 
						message:  '<%=st%>'+" "+'<%=id%>', 
						timeout:   2000 
					});
			<%	}	%>
				loadValues();	
			});
			
		</script>
	</head>	
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
				   <h3>Fiscal Year Variant</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="fiscalVariantCreate.do" method="post">
					<table width="100%">								
						<tr>							
							<td align="right">Fiscal Variant Code <span class="mandatory">*</span></td>
							<td>		
								<input type="text" id="fyVariantCode" name="fyVariantCode" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLetterNumber],minSize[4],maxSize[4],ajax[ajaxCodeCheckingCall]]" maxlength="4"  />
							</td>
						</tr>	
						<tr>
							<td align="right">Fiscal Variant Name <span class="mandatory">*</span></td>
							<td>
							<%	String desc = bean.getFyVariantDesc(); 
								String fmonth = "";	
								String tmonth = "";	
								if(desc!=null){
									if(!desc.equals("")) {
										String fName[] = bean.getFyVariantDesc().split("-");
										fmonth  = fName[0];
										tmonth  = fName[1];
									}
								}	%>
								<select name="fromMonth" id="fromMonth" class="input_field_mdropdown validate[required]">
									<option value=""></option>
									<option value="Jan">Jan</option>
									<option value="Feb">Feb</option>
									<option value="Mar">Mar</option>
									<option value="Apr">Apr</option>
									<option value="May">May</option>
									<option value="Jun">Jun</option>
									<option value="Jul">Jul</option>
									<option value="Aug">Aug</option>
									<option value="Sep">Sep</option>
									<option value="Oct">Oct</option>
									<option value="Nov">Nov</option>
									<option value="Dec">Dec</option>
								</select>
								&nbsp;&nbsp;-&nbsp;&nbsp;
								<select name="toMonth" id="toMonth" class="input_field_mdropdown validate[required]">
									<option value=""></option>
									<option value="Jan">Jan</option>
									<option value="Feb">Feb</option>
									<option value="Mar">Mar</option>
									<option value="Apr">Apr</option>
									<option value="May">May</option>
									<option value="Jun">Jun</option>
									<option value="Jul">Jul</option>
									<option value="Aug">Aug</option>
									<option value="Sep">Sep</option>
									<option value="Oct">Oct</option>
									<option value="Nov">Nov</option>
									<option value="Dec">Dec</option>
								</select>
							</td>
						</tr>
						<tr>
							<td align="right">No. of Posting Periods <span class="mandatory">*</span></td>
							<td><input type="text" id="noOfPostingPeriods"  name="noOfPostingPeriods" class="input_field_medium validate[required,custom[onlyNumbers],minSize[1],maxSize[2]]" maxlength="2"/></td>
						</tr>
						<tr>
							<td align="right">No. of Special Periods <span class="mandatory">*</span></td>
							<td><input type="text" id="noOfSpecialPeriods"  name="noOfSpecialPeriods" class="input_field_medium validate[required,custom[onlyNumbers],minSize[1],maxSize[2]]" maxlength="2"/></td>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colSpan="2">
							<%	if(request.getAttribute("buttonText")!=null){	
									if(request.getAttribute("buttonText").equals("update")){   	%>
										<input type="button" value="View History" onclick="viewHistory()">
										<input name="update" type="submit" value="Update" id="update" onclick="set('update');"/>
										<input type="button" id="reset" name="reset" value="Reset" onclick="loadValues();"/>
							<% 		}
								}else{   	%>
									<input type="submit" id="save" name="save" value="Save" onclick="set('fvSave');"/>
									<input type="reset" id="reset" name="reset"  value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
							<% 	}  %>
								<input type="hidden" name="fyVariantId" id="fyVariantId"/>
								<input type="hidden" name="dispatch" id="dispatch"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />						
							</th>  
						</tr>
					</table>		
				</form>
			</div>
		</div>
	</body>