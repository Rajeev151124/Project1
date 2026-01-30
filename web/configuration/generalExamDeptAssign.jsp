<%@page import="com.cgsl.neura.bean.GeneralExamDeptAssgnTbl"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Vector"%>
<%@ page import="java.util.StringTokenizer"%>
<%@ page import="com.cgsl.neura.utility.*" %>
<% Utility util = Utility.getInstance(); %>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.GeneralExamDeptAssgnTbl" scope="page" />
	<head>
		<style>
                .pointerEvents{
                pointer-events:none !important;
                }
		</style>
		<script>
		
			function set(target){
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
				$("#deptID option[value='1525']").hide();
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
					bean = (GeneralExamDeptAssgnTbl)request.getAttribute("TestParamAssignBean");
				}	
				if(request.getAttribute("Success")!=null){
					String msg = request.getAttribute("Success").toString();%>
					jQuery.blockUI( { 
						theme:     true, 
						title:    'General Examination Assign to  Department', 
						message:  '<%=msg%>', 
						timeout:   2000 
					});
		<%	 	}%>
				
			});
			function resetFormAndPreventSubmit() {
                 document.getElementById('assignForm').reset();
                       removeAssignValidations();
            }
			
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>General Examinations Assignment</h3>    
				</div>
				<form name="saveForm" id="saveForm" action="genExamAssign.do" method="post">
					<table width="100%">
						<tr >
							<td width="35%" align=right>Department <span class="mandatory">*</span> </td>
							<td width="65%">
								<select id="deptID" name="deptID" style="text-transform:uppercase" class="input_field_mdropdown validate[required]">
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
								<input type="submit" name=search value=Search id=search onclick="removeAssignValidations();set('searchGenExamAssign');"/> </td>
						</tr>
						<tr >
							<td align=right>General Examination  <span class="mandatory">*</span> </td>
							<% 			Hashtable ht			= util.getGeneralExaminationList();
										ArrayList listOfIds 	=	(ArrayList) ht.get("Ids");
										int listSize			=	0;
										if(listOfIds != null ){
											listSize			=	listOfIds.size();
										}		%> 	
							<td >
								<select class="input_field_ldropdown validate[required]" id="genItems" style="text-transform:uppercase" multiple="multiple" name="genItems" size="<%=listSize%>">
									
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
									<input name="update" type="submit" id="update" value="Update"  class="addPointerEvents" onclick="addAssignValidations();set('updateGenExamAssign');"/>
<%									}}else{%>
									<input name="save" type="submit" id="save" value="Save" class="addPointerEvents" onclick="addAssignValidations();set('saveGenExamAssign');"/>
<%									}%>
								  <input type="reset" id="reset" name="reset" value="Reset" onclick="resetFormAndPreventSubmit();"/>

								<input type="hidden" name="dispatch" id="dispatch"/> 
							</TH>  
						</tr>
					</table>
				</form>			
			</div>
		</div>
	</body>