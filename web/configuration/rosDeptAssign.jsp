<%@page import="com.cgsl.neura.bean.RosDeptAssgnTbl"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Vector"%>
<%@ page import="java.util.StringTokenizer"%>
<%@ page import="com.cgsl.neura.utility.*" %>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<% Utility util = Utility.getInstance(); %>
<%	TokenProcessor tp		=	TokenProcessor.getInstance();
	tp.saveToken(request);	%>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.RosDeptAssgnTbl" scope="page" />
	<head>
	<style>
                .pointerEvents{
                pointer-events:none !important;
                }
		</style>
		<script>
		
			function set(target){
				<%	if(request.getAttribute("search") != null && !request.getAttribute("search").equals("")) {%>
					document.saveForm.search.value 	= 	"Y";
						if(target == 'reset' && document.getElementById('deptID')!=null && document.getElementById('deptID').value!=""){
							target = 'searchRosAssign';
						}
				<%	}	%> 	
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 3000)
				document.saveForm.dispatch.value=target;
			}
			
			function removeAssignValidations() {
				$('#genItems').removeClass('validate[required]');
			}
			
			function addAssignValidations() {
				$('#genItems').addClass('validate[required]');
			}
			
			function resetAssignValidations() {
				$('#deptID').removeClass('validate[required]');
				$('#genItems').removeClass('validate[required]');
			}
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
				<% 	Vector listOfParamVec = new Vector();
				try{
					if(request.getAttribute("ListOfParameters")!=null){
						String str = request.getAttribute("ListOfParameters").toString();
						StringTokenizer st = new StringTokenizer(str,",");
						while(st.hasMoreTokens()){
							listOfParamVec.add(st.nextToken());
						}
					} 
				}catch(Exception e){e.printStackTrace();}
				if(request.getAttribute("TestParamAssignBean")!=null){
					bean = (RosDeptAssgnTbl)request.getAttribute("TestParamAssignBean");
				}	
				if(request.getAttribute("Success")!=null){
					String msg = request.getAttribute("Success").toString();%>
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Review Systems Assign to  Department', 
						message:  '<%=msg%>', 
						timeout:   2000 
					});
		<%	 	}%>
				if(document.getElementById('genItems') == null || document.getElementById('genItems').value == "")
					document.getElementById('deptID').value = "";
			});
			
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Review of Systems  Assignment to Department</h3>    
				</div>
				<form name="saveForm" id="saveForm" action="rosAssign.do" method="post">
					<table width="100%">
						<tr >
							<td width="35%" align=right>Department <span class="mandatory">*</span> </td>
							<td width="65%">
								<select id="deptID" name="deptID" class="input_field_mdropdown validate[required]">
									<option value="">Select</option>
<% 									try{
									Hashtable ht= util.getDepartmentList();
									ArrayList listOfIds =(ArrayList)ht.get("Ids");
									int id=0; String desc="";int testId=0;
									for(int i=0;i<listOfIds.size();i++){
										id = Integer.parseInt(listOfIds.get(i).toString());
										desc = ht.get(id).toString();
										if(bean.getMasterDepartmentTbl()!=null){
											testId=bean.getMasterDepartmentTbl().getDeptId();
										}
										if(id==testId){ %>
											<option value="<%=id%>" selected > <%=desc%></option>
<%											}else{ %> 
											<option value="<%=id%>" > <%=desc%></option>
<%											}
									}
								}catch(Exception ex){ex.printStackTrace();} %>
								</select>&nbsp;&nbsp;&nbsp;
								<input type="submit" name=search value=Search id=search onclick="removeAssignValidations();set('searchRosAssign');"/> </td>
						</tr>
						<tr >
							<td align=right>Review of Systems  <span class="mandatory">*</span> </td>
							<% 			Hashtable ht			= util.getRosList();
										ArrayList listOfIds 	=	(ArrayList) ht.get("Ids");
										int listSize			=	0;
										if(listOfIds != null ){
											listSize			=	listOfIds.size();
										}		%> 	
							<td >
								<select class="input_field_ldropdown validate[required]" id="genItems" multiple="multiple" name="genItems" size="<%=listSize%>">
									
<% 										try{
										String id=""; String desc="";
										for(int i=0;i<listOfIds.size();i++){
											id = listOfIds.get(i).toString();
											desc = ht.get(Integer.parseInt(id)).toString();
											if(listOfParamVec.contains(id)){ %>
												<option value="<%=id%>" selected="selected"> <%=desc%></option>
<%												}else{%>					   
												<option value="<%=id%>" > <%=desc%></option>
<%												}   	
										}
									}catch(Exception ex){ex.printStackTrace();} %>
								</select>[use Ctrl to select multiple Options]
							</td>
						</tr>
						<tr>
							<TH class=tblFooters align=right  colSpan=2>
<% 								if(request.getAttribute("update")!=null){
									if(request.getAttribute("update").equals("update")){%>
									<input name="update" type="submit" id="update" value="Update"  class="addPointerEvents"  onclick="addAssignValidations();set('updateRosAssign');"/>
<%									}}else{%>
									<input name="save" type="submit" id="save" value="Save" class="addPointerEvents"  onclick="addAssignValidations();set('saveRosAssign');"/>
<%									}%>
								<input name="reset" type="submit" value="Reset" id="reset" onclick="resetAssignValidations();set('resetRos');"/>
								<input type="hidden" name="dispatch" id="dispatch"/> 
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</TH>  
						</tr>
					</table>
				</form>			
			</div>
		</div>
	</body>