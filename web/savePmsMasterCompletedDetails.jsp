<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="com.cgsl.neura.complaintTrackingSystem.PMSDetailsDAO"%>
<%@ page import="java.util.Date"%>
<%@ page import="com.cgsl.neura.bean.PmsDetailsTbl"%>
<% Utility util = Utility.getInstance(); 
SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
TokenProcessor tp		=	TokenProcessor.getInstance();
tp.saveToken(request); %>

	<head>
		<script type="text/javascript" src="js/ajax.js"></script>
		<script src="https://code.jquery.com/jquery-1.11.0.min.js"></script>
		<script language="javaScript" type="text/javascript" src="js/dateValidate.js"></script>
		<script>
			function set(target) {
				document.saveForm.dispatch.value	=	target;	
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); 
			}
			<%String  time="";
			 PmsDetailsTbl eps	= (PmsDetailsTbl)util.getObject1("PmsDetailsTbl", "pmsId",Integer.parseInt(request.getParameter("pmsId")),0,0l);
                       if(eps!=null){
	                    time=eps.getDownTimeTaken();
              }%>
			  <% String id=request.getParameter("pmsId");%>
			$(document).ready(function() {
			<%	if(request.getAttribute("status") != null) {
					String status 				=	(String) request.getAttribute("status");   	%>
					alert("PMS Completed Details Saved");
			       self.close();
			<%	}  %>
				
			});
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3></h3>    
				</div>
				<form id="saveForm" name="saveForm" action="pMSServiceWorklistAction.do" method="post">	
					<table width="100%">
						<tr >
							<td>
								<tr>
								<td><input type="hidden" class="input_field_medium" name="pmsId" id="pmsId" value="<%=id%>" /></td>
								</tr>
								<tr>
						            <td width="10%">Accessories Used</td><td rowspan="1"><textarea maxlength="100" name="accessoriesUsed" id="accessoriesUsed" cols="40" rows="5" ></textarea></td>
									<td width="60%">Down Time Taken<input type="text" class="input_field_medium" name="downTimeTaken" id="downTimeTaken" value="<%=time%>"/></td>
								</tr> 
								<tr></tr><tr></tr>
								<tr>
						             <td>Spares Replaced</td><td rowspan="1"><textarea maxlength="100" name="sparesReplaced" id="sparesReplaced" cols="40" rows="5" ></textarea></td>
						             <td>Remarks<textarea maxlength="100" name="remarks" id="remarks" cols="40" rows="5" ></textarea></td>
                                </tr>
								<tr></tr><tr></tr>
								<tr>
						        <td>Consumables Used</td><td rowspan="1"><textarea maxlength="100" name="consumablesUsed" id="consumablesUsed" cols="40" rows="5" ></textarea></td>
								<td>Service Done By<input type="text" maxlength="40" class="input_field_medium" name="servicesDoneBy" id="servicesDoneBy" /></td></tr>
                                </tr>
	                                    <tr><td></td></tr><br></br>
							<th class="tblFooters" align="center" colspan="3">
					<%			if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("update")) {	%>
										<input type="submit" id="update" name="update" value="Update" onclick="set('updateComplaintDetails');" />
										<input type="button" id="reset" name="reset" value="Reset" onclick="resetDesc();"/>
					<%				}
								} else {	%>
									<input type="submit" id="save" name="save" value="Save" onclick="set('savePmsCompletedDetails'); " />
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
					<% 			}  	%>
								<input type="hidden" id="dispatch" name="dispatch"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							    </th>
						     </tr>
					     </td>
					</table>
				</form>
			</div>
		</div>
	</body>