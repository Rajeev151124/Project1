<%@page import="com.cgsl.neura.hrutility.HrUtility"%>
<%@page import="java.util.ArrayList"%>
<%@page import="java.util.Hashtable"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
	<head>
		<script>
		<% HrUtility util = HrUtility.getInstance();%> 
			
			
			 function set(target){
			   var flag =$("#saveForm").validationEngine('validate');
			   if(flag){
				  document.saveForm.dispatch.value=target;
				  document.saveForm.submit();
			  }else{
				  return false;
			  }
		    }
		
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
		<%		if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Leave Policy', 
			            message:  '<%=status%>', 
			            timeout:   3000 
			        });
		<%		}	%>		

			});

		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Search Update Leave Policy</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="searchPolicyAction.do" method="post">			
					<table width="100%">								
						<tr>
							<td align="right">Employee Type<span class="mandatory">*</span></td>
							<td><select  id="emptype" name="emptype" class="input_field_mdropdown validate[required]" >
				              <option value="">Select</option>
		                              <%try {
					                              Hashtable ht		= 	util.getEmpType();
					                              ArrayList listOfIds =	(ArrayList)ht.get("Ids");
					                              int id				=	0; 
					                              String desc			=	"";
					                              if(listOfIds != null) {
						                             for(int i=0;i<listOfIds.size();i++) {
							                             id 			= 	Integer.parseInt(listOfIds.get(i).toString());
							                             desc 		    = 	ht.get(id).toString();	%>
							                            <option value="<%=id%>"> <%=desc%></option>					 
		                              <%		}}}catch(Exception ex) {
						                          ex.printStackTrace();} 	%> </select>
						     </td>	
						</tr>
						<tr>
							<td align="right">Position/Role</td>
							<td><select  id="position" name="position" class="input_field_mdropdown validate[optional]" >
				              <option value="">Select</option>
		                              <%try {
					                              Hashtable ht		= 	util.getPositionType();
					                              ArrayList listOfIds =	(ArrayList)ht.get("Ids");
					                              int id				=	0; 
					                              String desc			=	"";
					                              if(listOfIds != null) {
						                             for(int i=0;i<listOfIds.size();i++) {
							                             id 			= 	Integer.parseInt(listOfIds.get(i).toString());
							                             desc 		    = 	ht.get(id).toString();	%>
							                            <option value="<%=id%>"> <%=desc%></option>					 
		                              <%		}}}catch(Exception ex) {
						                          ex.printStackTrace();} 	%> </select>
						     </td>	
						</tr>
						<tr>
						<td colspan="5" align="right"><input type="button" name="search" id="search" value="Search" onClick="set('searchLeavePolicy')";></td>
						</tr>
						
					</table>
					<input type="hidden" id="dispatch" name="dispatch" />
				</form>
			</div>
		</div>
	</body>