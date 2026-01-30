<%@ page import="com.cgsl.neura.bean.AssignParametersTbl" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Vector"%>
<%@ page import="java.util.StringTokenizer"%>
<%@ page import="com.cgsl.neura.utility.*" %>
<% Utility util = Utility.getInstance(); %>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.AssignParametersTbl" scope="page" />
	<head>
		<script>
		
			function set(target){
				document.saveForm.dispatch.value=target;
			}
			
			function removeAssignValidations() {
				$('#testParameters').removeClass('validate[required]');
			}
			
			function addAssignValidations() {
				$('#testParameters').addClass('validate[required]');
			}
			
			function resetAssignValidations() {
				$('#testID').removeClass('validate[required]');
				$('#testParameters').removeClass('validate[required]');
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
					bean = (AssignParametersTbl)request.getAttribute("TestParamAssignBean");
				}	
				if(request.getAttribute("Success")!=null){
					String msg = request.getAttribute("Success").toString();%>
					jQuery.blockUI( { 
						theme:     true, 
						title:    'TEST PARAMETER ASSIGNMENT', 
						message:  '<%=msg%>', 
						timeout:   2000 
					});
		<%	 	}%>
				
			});
			
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Test Parameters Assignment</h3>    
				</div>
				<form name="saveForm" id="saveForm" action="testParameterAssign.do" method="post">
					<table width="100%">
						<tr >
							<td width="35%" align=right>Test ID  <span class="mandatory">*</span> </td>
							<td width="65%">
								<select id="testID" name="testID" class="input_field_mdropdown validate[required]">
									<option value="">Select</option>
<% 									try{
									Hashtable ht= util.getTestList();
									ArrayList listOfIds =(ArrayList)ht.get("Ids");
									int id=0; String desc="";int testId=0;
									for(int i=0;i<listOfIds.size();i++){
										id = Integer.parseInt(listOfIds.get(i).toString());
										desc = ht.get(id).toString();
										if(bean.getMasterTestTbl()!=null){
											testId=bean.getMasterTestTbl().getTestId();
										}
										if(id==testId){ %>
											<option value="<%=id%>" selected > <%=desc%></option>
<%											}else{ %> 
											<option value="<%=id%>" > <%=desc%></option>
<%											}
									}
								}catch(Exception ex){ex.printStackTrace();} %>
								</select>&nbsp;&nbsp;&nbsp;
								<input type="submit" name=search value=Search id=search onclick="removeAssignValidations();set('search');"/> </td>
						</tr>
						<tr >
							<td align=right>Test Parameters  <span class="mandatory">*</span> </td>
							<% 			Hashtable ht			= util.getTestParametersList();
										ArrayList listOfIds 	=	(ArrayList) ht.get("Ids");
										int listSize			=	0;
										if(listOfIds != null ){
											listSize			=	listOfIds.size();
										}		%> 	
							<td >
								<select class="input_field_ldropdown validate[required]" id="testParameters" multiple="multiple" name="testParameters" size="25" style="width: 300px;">
									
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
									<input name="update" type="submit" id="update" value="Update"  onclick="addAssignValidations();set('update');"/>
<%									}}else{%>
									<input name="save" type="submit" id="save" value="Save" onclick="addAssignValidations();set('save');"/>
<%									}%>
								<input name="reset" type="submit" value="Reset" id="reset" onclick="resetAssignValidations();set('reset');"/>
								<input type="hidden" name="dispatch" id="dispatch"/> 
							</TH>  
						</tr>
					</table>
				</form>			
			</div>
		</div>
	</body>