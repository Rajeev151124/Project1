<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.SgLocationAssignmentTbl"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Vector"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.StringTokenizer"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility ut=Utility.getInstance();%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.SgLocationAssignmentTbl" scope="page" />
		<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
		<script>
		
			function set(target) {			    
				document.assignForm.dispatch.value	=	target;
			}
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function removeAssignValidations() {
				$('#materialSerGroupID').removeClass('validate[required]');
			}
			
			function addAssignValidations() {
				$('#materialSerGroupID').addClass('validate[required]');
			}
			
			function resetAssignValidations() {
				$('#locationId').removeClass('validate[required]');
				$('#materialSerGroupID').removeClass('validate[required]');
			}
			
			$(document).ready(function (){
				$('#assignForm').validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
			<%	if(request.getAttribute("status") != null) {
					String status 			=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Material Group To Location Assignment', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
			<%	} if(request.getAttribute("formBean") != null) {
					form 					= 	(SgLocationAssignmentTbl) request.getAttribute("formBean");
				}	
				Vector listOfMaterialGroup 		= 	new Vector();
				try {
					if(request.getAttribute("listOfMaterialGroup") != null) {
						String str 			= 	request.getAttribute("listOfMaterialGroup").toString();
						StringTokenizer st	= 	new StringTokenizer(str,",");
						while(st.hasMoreTokens()) {
							listOfMaterialGroup.add(st.nextToken());			
						}
					} 
				} catch (Exception e) {
					e.printStackTrace();
				}	%>	
			});
			
			function viewHistory(){
				var value	=	document.getElementById('locationId').value;				
				targetWin = window.open('changeViewAssignHistory.jsp?name=Location &id='+value+'&tbl=ServiceMaterialGroupName','127','width=500,height=300');
				targetWin.focus();
			}
			
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Assign Service Material Group To Location</h3>    
				</div>
				<form name="assignForm" method="post" id="assignForm" action="materialGroupToLocationAction.do">			
					<table width="100%">
						<tr>
							<td width="50%" align="right">Location <span class="mandatory"> *</span></td>
							<td width="50%" align="left"><select class="input_field_mdropdown validate[required]" id="locationId" name="locationId"/>            
								<option value="">Select</option>
					<% 			try {	    
									Hashtable ht		= 	ut.getLocationList();
									ArrayList listOfIds =	(ArrayList) ht.get("Ids");
									Integer id			=	0; 
									String desc			=	"";
									int locationID		=	0;
									if(form.getMasterLocationTbl()  != null) {
										locationID	=	form.getMasterLocationTbl().getLocationId(); 
									}
									for(int i=0;i<listOfIds.size();i++) {
										id 				= 	Integer.parseInt(listOfIds.get(i).toString());
										desc 			= 	ht.get(id).toString();
										if(locationID == id) {	%>
											<option value="<%=id%>" selected="selected"> <%=desc%></option>
					<%					} else {	%>
											<option value="<%=id%>" > <%=desc%></option>
					<% 					}				
									}
								} catch (Exception e) {
									e.printStackTrace();
								} 	%>
							</select>
							<input type="submit" name="search" value="search" id="search" onclick="removeAssignValidations();set('searchMaterialGroupToLocAssign');"/> </td>
						</tr>
						<tr>
							<td align="right">Material Service Group <span class="mandatory"> *</span></td>
					<% 			Hashtable ht			= 	ut.getMasterServiceMaterialGroupList();
								ArrayList listOfIds 	=	(ArrayList) ht.get("Ids");
								int listSize			=	0;
								if(listOfIds != null ){
									listSize			=	listOfIds.size();
								}		%> 	
							<td align="left"><select class="input_field_mdropdown validate[required]" id="materialSerGroupID" name="materialSerGroupID" multiple="multiple" size="<%=listSize%>"/>
					<% 			try{
									String id			=	"";
									String desc			=	"";
									for(int i=0;i<listOfIds.size();i++){
										id 				= 	listOfIds.get(i).toString();
										desc 			= 	ht.get(Integer.parseInt(id)).toString();
										if(listOfMaterialGroup.contains(id)) { %>					
											<option value="<%=id%>" selected="selected"> <%=desc%></option>
					<%					} else {	%>
											<option value="<%=id%>" > <%=desc%></option>
					<%					}				
									}
								} catch (Exception e) {
									e.printStackTrace();
								} 	%>
							</select>
						</tr>          
						<tr>
							<th class="tblFooters" align="right" colspan="2">
					<%			if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("update")) {	%>          
										<input type="submit" id="update" name="update" value="Update" onclick="addAssignValidations();set('updateMaterialGroupToLocAssign');"/>
										<input type="button" value="View History" onClick="viewHistory()" />
					<%				}
								} else {	%>
									<input type="submit" id="save" name="save" value="Save" onclick="addAssignValidations();set('saveMaterialGroupToLocAssign')"/>
					<% 			}	  %>
								<input type="submit" id="reset" name="reset" value="Reset" onclick="resetAssignValidations();set('reset');"/>
								<input type="hidden" id="dispatch" name="dispatch"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>			
				</form>
			</div>
		</div>
	</body>