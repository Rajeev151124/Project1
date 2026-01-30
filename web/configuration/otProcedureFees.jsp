<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%Utility util=Utility.getInstance();%>
<%@ page import="com.cgsl.neura.bean.MasterOtProcedureFeesTbl"%>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.MasterOtProcedureFeesTbl" scope="page" />
	<head>
		<script>
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function set(target)  {
				document.saveForm.dispatch.value=target;
			}
			
			function loadValues(){
			<%	if(request.getAttribute("formBean") != null) {
					bean 	=	(MasterOtProcedureFeesTbl) request.getAttribute("formBean");
					if(bean.getFirstProcPer() != null) { %>
						$("#firstProcPer").val('<%=bean.getFirstProcPer()%>');
				<%	} if(bean.getSecondProcPer() != null) { %>	
						$("#secondProcPer").val('<%=bean.getSecondProcPer()%>');
				<%	} if(bean.getThirdProcPer() != null) { %>	
						$("#thirdProcPer").val('<%=bean.getThirdProcPer()%>');
				<%	} if(bean.getOtProcedureFeesId() != null) { %>	
						$("#assignmentId").val('<%=bean.getOtProcedureFeesId()%>');
				<%	} 
				} 	%>
			}
			$(document).ready(function(){
				 // binds form submission and fields to the validation engine
				 $("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
				 <%	String locStatus = "";
					if(request.getAttribute("status")!=null){
						locStatus =(String)request.getAttribute("status"); 
					}if(!locStatus.equals("")) {%>
						jQuery.blockUI( { 
						theme:     true, 
						title:    'OT Continuous Procedure Fee', 
						message:  '<%=locStatus%>', 
						timeout:   2000 
					});
				<%	} %>
				 loadValues();
			});
			
		</script>
	</head>
	<body>
<div id="content">            
            <div id="wrapper">
			<div style="" id="titletxt">
               <h3>OT Continuous Procedure Fees Configuration</h3>    
            </div>	
		<form id="saveForm" name="saveForm" method="post" action="otprocFeesAction.do">
			<table width="100%" border="0">				
				<tr >
					<td align=right width="10%">First Procedure Fee<span class="mandatory">*</span></td>
					<td align="left" >
						<input type="text" name="firstProcPer" id="firstProcPer" size="5" class="input_field_medium validate[required,custom[number],minSize[1],maxSize[4]]"/>%
					</td>
				</tr>
				<tr>
					<td align=right width="50%">Second Procedure Fee<span class="mandatory">*</span></td>
					<td align="left" >
						<input type="text" name="secondProcPer" id="secondProcPer" size="5" class="input_field_medium validate[required,custom[number],minSize[1],maxSize[4]]"/>%
					</td>
				</tr>
				<tr>
					<td align=right width="50%">Third Procedure Fee<span class="mandatory">*</span></td>
					<td align="left" >
						<input type="text" name="thirdProcPer" id="thirdProcPer" size="5" class="input_field_medium validate[required,custom[number],minSize[1],maxSize[4]]"/>%
					</td>
				</tr>
				<tr>
					<td class="tblFooters" align="right" colspan="2">
					<%	if(request.getAttribute("buttonText")!=null){	
							if(request.getAttribute("buttonText").equals("update")) { %>
								<input name="update" type="submit" value="Update" id="update" onclick="set('update');"/>
								<input name="reset" type="button" value="Reset" id="reset" onclick="loadValues();"/>
						<%		}
						} else { %>
							<input name="save" type="submit" id="save" value="Save" onclick="set('save');"/>
							<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
					<% 	}  %>
					<input type="hidden" name="dispatch" id="dispatch"/> </td>
					<input type="hidden" id="assignmentId" name="assignmentId" />
					<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
				</tr>
			</table>
		</form>
		</div>
		</div>
	</body>