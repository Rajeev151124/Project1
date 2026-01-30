<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%Utility util=Utility.getInstance();%>
<%@ page import="com.cgsl.neura.bean.MasterOtDocFeesTbl"%>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.MasterOtDocFeesTbl" scope="page" />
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
					bean 	=	(MasterOtDocFeesTbl) request.getAttribute("formBean");
					if(bean.getAnesthetistPer() != null) { %>
						$("#anaesthetistFeePercentage").val('<%=bean.getAnesthetistPer()%>');
				<%	} if(bean.getAsstsurgeonPer() != null) { %>	
						$("#asstSurgeonFeePercentage").val('<%=bean.getAsstsurgeonPer()%>');
				<%	} if(bean.getOtDocFeesId() != null) { %>	
						$("#assignmentId").val('<%=bean.getOtDocFeesId()%>');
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
						title:    'BED', 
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
               <h3>OT Doctor Fees Configuration</h3>    
            </div>	
		<form id="saveForm" name="saveForm" method="post" action="otDocotrFeeAction.do">
			<table width="100%" border="0">				
				<tr style="display:none">
					<td align=right rowspan="5" width="15%">OT Procedures<span class="mandatory">*</span></td>
					<td align="left" rowspan="5" width="50%">
						<select name="otProcedureId" id="otProcedureId" multiple="multiple" style="height: 100%;" class="input_field_mdropdown validate[required]">
							<option value="">Select</option>
							<% try{
								Hashtable ht= util.getOTProcedure();
								ArrayList listOfIds =(ArrayList)ht.get("Ids");
								String id=""; String desc="";
								if(listOfIds!=null){
									for(int i=0;i< listOfIds.size();i++){
										id = listOfIds.get(i).toString();
										desc = ht.get(id).toString();%>
										<option value="<%=id%>"><%=desc%>---><%=id%></option>
						<% 			} 
								}
							}catch(Exception ex){}%>
						</select>
					</td>
				</tr>
				<tr style="display:none">
					<td align=right width="10%">Surgeon Fee<span class="mandatory">*</span></td>
					<td align="left" >
						<input type="text" name="surgeonFeePercentage" id="surgeonFeePercentage" size="3" class="input_field_medium validate[required,custom[integer],minSize[1],maxSize[3]]"/>%
						<input type="hidden" name="surgeonFeeId" id="surgeonFeeId" value=""/><!-- DRIP000009 -->
					</td>
				</tr>
				<tr>
					<td align=right width="50%">Anaesthetist Fee<span class="mandatory">*</span></td>
					<td align="left" >
						<input type="text" name="anaesthetistFeePercentage" id="anaesthetistFeePercentage" size="5" class="input_field_medium validate[required,custom[number],minSize[1],maxSize[4]]"/>%
						<input type="hidden" name="anaesthetistFeeId" id="anaesthetistFeeId" value=""/><!-- DRIP000015 -->
					</td>
				</tr>
				<tr>
					<td align=right width="50%">Asst. Surgeon Fee<span class="mandatory">*</span></td>
					<td align="left" >
						<input type="text" name="asstSurgeonFeePercentage" id="asstSurgeonFeePercentage" size="5" class="input_field_medium validate[required,custom[number],minSize[1],maxSize[4]]"/>%
						<input type="hidden" name="asstSurgeonFeeId" id="asstSurgeonFeeId" value=""/><!-- DRIP000008 -->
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