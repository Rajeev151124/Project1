<%@ page import="java.util.Date"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%! @SuppressWarnings("rawtypes") %>
<% Utility util = Utility.getInstance(); %>
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
		<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
		<link type="text/css" rel="stylesheet" href="css/style.css"/>
		<link href="css/generic.css" type="text/css" rel="stylesheet">
		<script type="text/javascript" src="js/cgslJquery.js" ></script>
		<script type="text/javascript" src="js/jquery.blockUI.js"></script>
		<script type="text/javaScript" src="js/ajax.js"></script>
		<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
		<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
		<script type="text/javascript">
			function set(target){
		        document.saveForm.dispatch.value=target;
	        }
			
		    $(document).ready(function(){
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); 
		<%		if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   	%>
					alert('<%=status%>');
					opener.document.getElementById("clickRefresh").click();
					self.close();
		<%		} %>
			});
		</script>
    </head>
    <body>
		<div id="content">
			<div id="wrapper">
			    <form id="saveForm" name="saveForm" action="updateHistoPStatusAction.do" method="post">
					<div id="container">
					    <div id="demo_jui" style="padding-top: 50px">
						    <table>
								<tr>
									<td align="right"><label id="pathologist">Pathologists</label><span class="mandatory">*</span></td>
									<td>
										<select id="employeID" name="employeID" class="input_field_mdropdown validate[required]">
											<option value="">Select</option>
											<% try {
												Integer deptid = 1224;
												Hashtable ht		= 	util.getEmployeListByDept(deptid);
												ArrayList listOfIds =	(ArrayList)ht.get("Ids");
												int id				=	0; 
												String desc			=	"";
												if(listOfIds != null) {
													for(int i=0;i<listOfIds.size();i++) {
														id 			= 	Integer.parseInt(listOfIds.get(i).toString());
														desc 		= 	ht.get(id).toString();	%>
														<option value="<%=id%>" > <%=id%>-<%=desc%></option>					 
						<%							}
												} 
											} catch(Exception ex) {
												ex.printStackTrace();
											} 	%>
										</select>
									</td>
									<td>
									    <table width="100%">
											<tr>
												<input type="submit" id="save" name="save" value="Save" onclick="set('updateHistoPStatus')"/>
												<input type="hidden" name="sampleId" id="sampleId" value="<%=request.getParameter("sampleId")%>">
												<input type="hidden" name="histoPStatus" id="histoPStatus" value="<%=request.getParameter("histoPStatus")%>">
												<input type="hidden" name="dispatch" value=""/>
											</tr>
								        </table>
									</td>
								</tr>
							</table>
						</div>
					</div>
			    </form>		
            </div>
        </div>
	</body>