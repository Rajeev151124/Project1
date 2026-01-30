<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="com.cgsl.neura.bean.MasterPatientSchemeTbl" %>
<%@ page import="java.text.SimpleDateFormat" %> 
<jsp:useBean id="form" class="com.cgsl.neura.bean.MasterPatientSchemeTbl" scope="page" />
<% Utility util = Utility.getInstance(); 
   SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
   TokenProcessor tp		=	TokenProcessor.getInstance();
   tp.saveToken(request);
%>
	<head>
		<script>
			function set(target) {
				document.saveForm.dispatch.value	=	target;	
			}
			function PopupCenter(pageURL, title,w,h,criteria) {
				var pageURL				=	""+pageURL+"?criteria="+criteria;
				var left 				= 	(screen.width/2)-(w/2)+85;
				var top 				= 	(screen.height/2)-(h/2)-32;
				var targetWin 			= 	window.open (pageURL, title, 'toolbar=no, location=no, directories=no, status=no, menubar=no, scrollbars=yes, resizable=no, copyhistory=no, width='+w+', height='+h+', top='+top+', left='+left);
				targetWin.focus();
			}
			function GetValueFromChild(id,firstName,episodeId,epiosdeType,EpsiodeDate,Status,gender,dob) {
				document.getElementById("patientId").value=id;
				document.getElementById("patientName").value=firstName;
				document.getElementById("patientId").focus();
			}
			$(function() {
				$('#fromDate').datepicker({ 
					minDate: new Date,
					dateFormat: 'dd/mm/yy',
				});
				$('#toDate').datepicker({ 
					minDate: new Date,
					dateFormat: 'dd/mm/yy',
			   });
			});
			
			function loadValues() {
				<%		if(request.getAttribute("formBean") != null) {
							form 	=	(MasterPatientSchemeTbl) request.getAttribute("formBean");
						}if(form != null){
							if(form.getPatientDetailsTbl() != null){ %>
								$("#patientId").val('<%=form.getPatientDetailsTbl().getPatientId()%>');
				<%			}  if(form.getPatientDetailsTbl()!= null) { %>	
								$("#patientName").val('<%=form.getPatientDetailsTbl().getFirstName()%>');
				<%			}  if(form.getMasterSchemeTbl() != null)  { %>	
								$("#SchemeId option[value='<%=form.getMasterSchemeTbl().getSchemeId()%>']").attr("selected","selected");
								$("#SchemeId option[value!='<%=form.getMasterSchemeTbl().getSchemeId()%>']").attr("disabled","disabled");
				<%			}  if(form.getCardNo() != null)  { %>	
								$("#cardNumber").val('<%=form.getCardNo()%>');
								document.getElementById("cardNumber").readOnly=true;
				<%			}  if(form.getValidityFrom() != null) { %>	
								$("#fromDate").val('<%=sdf.format(form.getValidityFrom())%>');
								$('#fromDate').attr('readonly',true).datepicker("destroy");
				<%			} if(form.getValidityTo() != null) { %>	
								$("#toDate").val('<%=sdf.format(form.getValidityTo())%>');
				<%			}if(form.getPatientSchemeId() != null) { %>	
								$("#patientSchemeId").val('<%=form.getPatientSchemeId()%>');
				<%			} %>	
				<%		}%>
					}
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
		<%		if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Patient Scheme', 
			            message:  '<%=status%>', 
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
					<h3>Patient Scheme</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="patientSchemeAction.do" method="post">			
					<table width="100%">								
						<tr>
						<input type="hidden" id="patientSchemeId" name="patientSchemeId"/>
							<td align="right">Patient ID<span class="mandatory"> *</span></td>
					<%	if(request.getAttribute("buttonText")!=null && request.getAttribute("buttonText").equals("update")){ %>
							<td>
								<input name="patientId"  type="text"  id="patientId"  size="15" maxlength="15" class="input_field_medium validate[required]" readOnly="readOnly"/>
							</td>
					<% }else{ %>
							<td>
								<input name="patientId"  type="text"  id="patientId"  size="15" maxlength="15" class="input_field_medium validate[required]"  readOnly="readOnly"/>
									<a href="javascript:PopupCenter('patientSFS.jsp','111',835,650,'search'); ">
											<img border="0" src="images/icon_sfs.gif" class="icon">
									</a>
							</td>
					<% } %>
						</tr>
						<tr>
							<td align="right">Patient Name</td>
							<td>
								<input name="patientName"  type="text"  id="patientName"  size="15" maxlength="15" class="input_field_medium validate[required]" readOnly="readOnly"/>
							</td>
						</tr>			
						<tr>
						<td align="right">Scheme<span class="mandatory"> *</span></td>							
							<td align="left">
								<select id="SchemeId" name="SchemeId" class="input_field_mdropdown validate[required]">
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getSchemeList();
										ArrayList listOfIds =	(ArrayList) ht.get("Ids");
										Integer id			=	0;
										String desc			=	"";
										int schemeId 		= 	0;											
										if(form.getMasterSchemeTbl() != null) {
											schemeId		=	form.getMasterSchemeTbl().getSchemeId(); 
										} 
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();
												if(schemeId == id) {  %>
													<option value="<%=id%>" selected="selected"> <%=desc%></option>
					<%							} else {  %>
													<option value="<%=id%>" > <%=desc%></option>
					<%							}
											} 
										}
									} catch (Exception e) {
										e.printStackTrace();
									}	%>
								</select>
							</td>
						</tr>
						<tr>
							<td align="right" >Card Number</td>
							<td align="left" >
								<input name="cardNumber"  type="text"  id="cardNumber"  size="45" maxlength="40" class="input_field_medium validate[required]"/>
							</td>
						</tr>
						<tr>						
							<td align="right">From - To Date<span class="mandatory">*</span></td>
							<td><input type="text" id="fromDate" name="fromDate" class="input_field_medium validate[custom[custdate],required] text-input datepicker" maxlength="10" /> - <input type="text" id="toDate" name="toDate" class="input_field_medium validate[custom[custdate],future[#fromDate]] text-input datepicker" maxlength="10" /></td>
						</tr>
						<tr>
							<th class="tblFooters" align="center" colspan="2">
					<%			if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("update")) {	%>
										<input type="submit" id="update" name="update" value="Update" onclick="set('update')" />
										<input type="button" id="reset" name="reset" value="Reset" onclick="loadValues();"/>
					<%				}
								} else {	%>
									<input type="submit" id="save" name="save" value="Save" onclick="set('save');" />
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
					<% 			}  	%>
								<input type="hidden" id="dispatch" name="dispatch" />
								<input type="hidden" id="schemeId" name="schemeId" />
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>