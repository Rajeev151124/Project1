<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.WardDeptAssignmentTbl" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Vector"%>
<%@ page import="java.util.StringTokenizer"%>
<%@ page import="com.cgsl.neura.utility.*" %>
<%@ page import="java.util.*"%>
<% Utility util = Utility.getInstance(); %>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.WardDeptAssignmentTbl" scope="page" />
		<style>
                .pointerEvents{
                pointer-events:none !important;
                }
		</style>
		<script>
			function set(target) {    
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 6000)
				document.deptForm.dispatch.value=target;	
			}
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function removeAssignValidations() {
				$('#department').removeClass('validate[required]');
			}
			
			function addAssignValidations() {
				$('#department').addClass('validate[required]');
			}
			
			function resetAssignValidations() {
				$('#department').removeClass('validate[required]');
				$('#wardID').removeClass('validate[required]');
			}
			
			function viewHistory() {
				var value	=	document.getElementById('department').value;				
				targetWin = window.open('changeViewAssignHistory.jsp?name=Department Name&id='+value+'&tbl=WardName','127','width=500,height=300');
				targetWin.focus();
			}
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#deptForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls			   
		<%		if(request.getAttribute("departmentAssignBean")!=null) {
					bean = (WardDeptAssignmentTbl)request.getAttribute("departmentAssignBean");
				}  
				if(request.getAttribute("Success")!=null){
					String msg = request.getAttribute("Success").toString();
					String id="";
					if(request.getAttribute("departmentId")!=null)
					id = request.getAttribute("departmentId").toString();	%>
					jQuery.blockUI({ 
			            theme:     true, 
			            title:    'Department Assign to Ward', 
			            message:  '<%=msg%>'+" "+'<%=id%>', 
			            timeout:   2000 
			        });
		<% 		} 
				Vector listOfParamVec = new Vector();
				try{
					if(request.getAttribute("ListOfDivisions")!=null){%>
					$("select[name='wardID'] option[value!='<%=bean.getMasterWardTbl().getWardId()%>']").attr("disabled", true);		
		<%				String str = request.getAttribute("ListOfDivisions").toString();
						StringTokenizer st = new StringTokenizer(str,",");
						while(st.hasMoreTokens()){
							listOfParamVec.add(st.nextToken());
						}
					} 
				}catch(Exception e){e.printStackTrace();}%>
			});
			
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Assign Ward to Department</h3>    
				</div>			
				<form name="deptForm" id="deptForm" action="wardAssignToDept.do" method="post">
					<table width="100%">
						<tr>
							<td width="40%" align=right>Ward<span class="mandatory">*</span> </td>
							<td>
								<select id="wardID" name="wardID" class="input_field_mdropdown validate[required]">
									<option value="">Select</option>
	<% 								try{	  
										Hashtable ht= util.getWardsList();
										ArrayList listOfIds =(ArrayList)ht.get("Ids");
										String id=""; String desc="";String testId ="";
										for(int i=0;i<listOfIds.size();i++){
											id = listOfIds.get(i).toString();
											desc = ht.get(Integer.parseInt(id)).toString();
											if(bean.getMasterWardTbl()!=null){
												testId = new java.lang.Integer(bean.getMasterWardTbl().getWardId()).toString();
											}
											if(testId.equals(id)){ %>
												<option value="<%=id%>" selected > <%=desc%></option>
	<%										}else{ %>
												<option value="<%=id%>" > <%=desc%></option>
	<%								 }} }catch(Exception ex){ex.printStackTrace();} %>
								</select>
								<input type="submit" name="search" value="Search" id="search" onclick="removeAssignValidations();set('searchWardAssignment');"/>
							</td>
						</tr>
						<tr >
							<td align=right>Department<span class="mandatory">*</span> </td>
	<% 								Hashtable ht			= util.getDepartmentList();
									ArrayList listOfIds 	=	(ArrayList) ht.get("Ids");
									int listSize			=	0;
									if(listOfIds != null ){
											listSize			=	listOfIds.size();
											System.out.println("*************listSize*****----"+listSize);
									}		%>
							<td>
								<select id="department" multiple="multiple" size="25" name="department" size='<%=listSize%>' class="input_field_mdropdown validate[required]">
	<%								 try{	  
										String id=""; String desc="";
										for(int i=0;i<listOfIds.size();i++){
											id = listOfIds.get(i).toString();
											desc = ht.get(Integer.parseInt(id)).toString();
											if(listOfParamVec.contains(id)){ %>
												<option value="<%=id%>" selected > <%=desc%></option>
	<%										}else{%>
												<option value="<%=id%>" > <%=desc%></option>
	<%										} 			
										}
									}catch(Exception ex){ex.printStackTrace();} %>
								</select> [use Ctrl to select multiple Options]
							</td>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colspan="2">
<% 								if(request.getAttribute("update")!=null){
									if(request.getAttribute("update").equals("update")){%>
										<input type="button" value="View History" onClick="viewHistory()" />
										<input name="update" type="submit" id="update" value="Update"  class="addPointerEvents" onclick="addAssignValidations();set('updateWardAssignment');"/>
<%									}
								}else{%>
									<input name="save" type="submit" id="save" value="Save" class="addPointerEvents" onclick="addAssignValidations();set('saveWardAssignment');"/>
<%								}	%>
								<input name="reset" type="submit" value="Reset" id="reset" onclick="removeAssignValidations();set('searchWardAssignment');"/>
								<input type="hidden" name="dispatch" id="dispatch"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>