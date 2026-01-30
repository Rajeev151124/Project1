<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.StoreUserAssignTbl"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Vector"%>
<%@ page import="com.cgsl.neura.bean.MasterSchemeTbl" %>
<%@ page import="com.cgsl.neura.bean.MasterLocationTbl" %>
<%@ page import="com.cgsl.neura.bean.PatientDetailsTbl" %>
<%@ page import="com.cgsl.neura.bean.EpisodeDetailsTbl" %>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<%@ page import="com.cgsl.neura.bean.StoreAssignmentTbl" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.Enumeration"%>
<%@ page import="java.util.Set"%>
<%@ page import="java.util.Date"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="com.cgsl.neura.bean.EmpDetailsTbl" %>
<%@ page import="javax.servlet.http.HttpSession" %>
<%@ page import="java.util.StringTokenizer"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util = Utility.getInstance(); %>
<jsp:useBean id="userForm" class="com.cgsl.neura.bean.UserProfilesTbl" scope="page" />
<jsp:useBean id="form" class="com.cgsl.neura.bean.StoreUserAssignTbl" scope="page" />
	<head>	
	<style>
      .pointerEvents{
			pointer-events:none !important;
			}
    </style>
		<script>
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
			SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdf1	=	new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdf2	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
	Integer loginUserId	= 0;
	Integer locationValue=0;
	Integer superAdmin=0;
	String deptDesc="";
	String locationListSize="";
	HttpSession userSession	=	request.getSession(false);
	if(userSession.getAttribute("LoginDetails") != null) {
		userForm = (UserProfilesTbl)userSession.getAttribute("LoginDetails");
		loginUserId = userForm.getUserId();
		EmpDetailsTbl empBean = (EmpDetailsTbl) util.getObject("EmpDetailsTbl", "employeeId",userForm.getEmpDetailsTbl().getEmployeeId().toString(), 0, 0);
		if(empBean!=null && empBean.getIsAdmin()!=null){
			superAdmin = empBean.getIsAdmin();
			locationListSize = util.getLocationListSize();
			
		}
		if(userForm.getMasterLocationTbl()!=null && userForm.getMasterLocationTbl().getLocationId()!=null){
		locationValue = userForm.getMasterLocationTbl().getLocationId();
		}
	}
		%>
		function set(target) {
			$('.addPointerEvents').addClass('pointerEvents');
				   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
		 	    }, 3000);
				document.insertForm.dispatch.value	=	target;
		}
		
		function removeAssignValidations() {
			$('#storeId').removeClass('validate[required]');
		}
		
		function addAssignValidations() {
			$('#storeId').addClass('validate[required]');
		}
			
		function resetAssignValidations() {
			$('#userId').removeClass('validate[required]');
			$('#storeId').removeClass('validate[required]');
		}
		function resetAssignValidationss(){
			location.reload();
		}
		function refresh() {
    document.getElementById('locationId').value = "";  
    document.getElementById('userId').value = "";      
    document.getElementById('storeId').value = "";     
}
		$(document).ready(function() {
			$("#insertForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
		<%		
		if(request.getAttribute("status") != null) {
				String status 			=	(String) request.getAttribute("status");   	%>
				jQuery.blockUI( { 
		            theme:     true, 
		            title:    'Store Assignment', 
		            message:  '<%=status%>', 
		            timeout:   2000 
		        });
		<%	}if(request.getAttribute("formBean") != null) {
				form 					= 	(StoreUserAssignTbl) request.getAttribute("formBean");
			}
			Vector listOfParamVec 		= 	new Vector();
			try {
				if(request.getAttribute("listOfParamVec") != null) {
					String str 			= 	request.getAttribute("listOfParamVec").toString();
					StringTokenizer st	= 	new StringTokenizer(str,",");
					while(st.hasMoreTokens()) {
						listOfParamVec.add(st.nextToken());								
					}
				} 
			} catch (Exception e) {
				e.printStackTrace();
			}%>	
			
		});
			
		function getUserMultiple(str,name) {
		    var locationId = $('#locationId').val();
		    var locationId1=0;
		if(locationId[0]!="null" && locationId[0]!="" && locationId[0]!="undefined" && locationId[0]!=undefined){
			locationId1=locationId[0];
			
		}
		    var locationId2=0;
		if(locationId[1]!="null" && locationId[1]!="" && locationId[1]!="undefined" && locationId[1]!=undefined){
			locationId2=locationId[1];
		}
		fieldName 			= 	name;
		xmlHttp				=	GetXmlHttpObject();
		if (xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url        	=   "ajaxAction.do?dispatch=getUsersListLocTwo&locationId1="+locationId1+"&locationId2="+locationId2;
			xmlHttp.onreadystatechange	=	stateChanged;
			xmlHttp.open("GET",url,true);
			xmlHttp.send(null);
			jQuery.blockUI({ css: { border: 'none', 
									padding: '10px', 
									backgroundColor: '#000', 
									'-webkit-border-radius': '10px', 
									'-moz-border-radius': '10px', 
									opacity: .5, 
									color: '#fff'
								} });
		}
	}	
			
		</script>
	</head>
	<body>
		<div id="content">
			<div id="wrapper">
				<div style="" id="titletxt">			
				   <h3>Assign Store to User</h3>    
				</div>
				<form name="insertForm" id="insertForm" action="assignStoreToUserAction.do" method="post">				
					<table width="100%" border="0">
					<tr>
					<td align="right">Location <span class="mandatory">*</span></td>
							<td>
								<select id="locationId" name="locationId" multiple style="width:180px;" class="input_field_mdropdown validate[required]" onchange="getUserMultiple(this.value,'userId');">
<% 			try {	    
									Hashtable ht		= 	util.getLocationList();
									ArrayList listOfIds =	(ArrayList) ht.get("Ids");
									Integer id			=	0; 
									String desc			=	"";
									int locationId		=	0;
									if(userForm.getMasterLocationTbl() != null) {
										locationId		=	userForm.getMasterLocationTbl().getLocationId(); 
									}
									for(int i=0;i<listOfIds.size();i++) {
										id 				= 	Integer.parseInt(listOfIds.get(i).toString());
										desc 			= 	ht.get(id).toString();
										if(locationId	==	id) {	%>
											<option value="<%=id%>" selected="selected"> <%=desc%></option>
										<%                  } else if (locationId	!=	id){ %>
										<option value="<%=id%>" disabled="selected"> <%=desc%></option>
					<%					} else {	%>
											<option value="<%=id%>" > <%=desc%></option>
					<% 					}				
									}
								} catch (Exception e) {
									e.printStackTrace();
								} 	%> 
								</select> 
							</td>
					</tr>
						<tr>
							<td width="50%" align="right">User <span class="mandatory">*</span></td>
							<td width="50%" align="left"><select class="input_field_mdropdown validate[required]" id="userId" name="userId"/>            
								<option value="">Select</option>
					<% 			try {	    
									Hashtable ht2		= 	util.getUsersListLoc(locationValue);
									ArrayList listOfIds =	(ArrayList) ht2.get("Ids");
									Integer id			=	0; 
									String desc			=	"";
									int userId	=	0;
									if(form.getUserProfilesTbl()!=null && form.getUserProfilesTbl().getUserId() != null) {
										userId	=	form.getUserProfilesTbl().getUserId(); 
									}
									
									for(int i=0;i<listOfIds.size();i++) {
										id 				= 	Integer.parseInt(listOfIds.get(i).toString());
										desc 			= 	ht2.get(id).toString();
										if(userId == id) {	
										%>
											<option value="<%=id%>" selected="selected"> <%=desc%></option>
					<%					} else {	%>
											<option value="<%=id%>" > <%=desc%></option>
					<% 					}				
									}
								} catch (Exception e) {
									e.printStackTrace();
								} 	%>
							</select>
							<input type="submit" id="search" name="search" value="search" onclick="removeAssignValidations();set('searchStoreUser')"/> </td>
						</tr>
						<tr >
							<td align=right>StoreID <span class="mandatory">*</span> </td>
							<% Hashtable ht1		= 	util.getStoreListFromLocationId(locationValue);
							   ArrayList listOfIds1 =	(ArrayList) ht1.get("Ids");
							   int listSize			=	0;
							   if(listOfIds1 != null ){
							listSize			=	listOfIds1.size();
	                        }   %>
							<td><select id="storeId"  multiple="multiple"  name="storeId" size='<%=listSize%>'>
									 <% 			try {	    
									
									Integer id			=	0; 
									String desc			=	"";
									for(int i=0;i<listOfIds1.size();i++) {%>
									
									<%
										id 				= 	Integer.parseInt(listOfIds1.get(i).toString());
										desc 			= 	ht1.get(id).toString();
										if(listOfParamVec.contains(String.valueOf(id))) {%>
											<option value="<%=id%>" selected="selected"> <%=desc%></option>
					<%					} else {	
					%>
											<option value="<%=id%>" > <%=desc%></option>
					<% 					}				
									}
								} catch (Exception e) {
									e.printStackTrace();
								} 	%>
								   </select>[use Ctrl to select multiple Options]
							</td>  
						</tr>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colspan="2">
					<%			if(request.getAttribute("buttonText") != null && request.getAttribute("buttonText").equals("update")) {				%>
									<input type="submit" id="update" name="update" class="addPointerEvents"  value="Update" onclick="addAssignValidations();set('updateStoreToUserAssign');"/>
					<%			} else {	
					%>
									<input type="submit" id="save" name="save" class="addPointerEvents"   value="Save" onclick="addAssignValidations();set('saveStoreUser')"/>
					<% 			}	  %>
								<input type="button" id="reset" name="reset" value="Reset" onclick="refresh();"/>
								<input type="hidden" id="dispatch" name="dispatch"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>	
	</body>