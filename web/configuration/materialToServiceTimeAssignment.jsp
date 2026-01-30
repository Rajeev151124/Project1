<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MasterDietItemTbl" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Vector"%>
<%@ page import="java.util.StringTokenizer"%>
<%@ page import="com.cgsl.neura.utility.*" %>
<% Utility util = Utility.getInstance(); %>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.MasterDietItemTbl" scope="page" />
	<head>
		<script>
		
			function set(target){
				document.saveForm.dispatch.value=target;
			}
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function removeAssignValidations() {
				$('#serviceTime').removeClass('validate[required]');
			}
			
			function addAssignValidations() {
				$('#serviceTime').addClass('validate[required]');
			}
			
			function resetAssignValidations() {
				$('#materialId').removeClass('validate[required]');
				$('#serviceTime').removeClass('validate[required]');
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
				if(request.getAttribute("formBean")!=null){
					bean = (MasterDietItemTbl)request.getAttribute("formBean");
				}	
				if(request.getAttribute("status")!=null){
					String msg = request.getAttribute("status").toString();%>
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Material Service Time Assignment', 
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
					<h3>Material Service Time Assignment</h3>    
				</div>
				<form name="saveForm" id="saveForm" action="materialServiceTimeAssign.do" method="post">
					<table width="100%">
						<tr >
							<td width="35%" align=right>Material<span class="mandatory">*</span> </td>
							<td width="65%">
								<select id="materialId" name="materialId" class="input_field_mdropdown validate[required]">
									<option value="">Select</option>
<% 									try{
									Hashtable ht= util.getMaterialListForDiet();
									ArrayList listOfIds =(ArrayList)ht.get("Ids");
									int id=0; String desc="";int testId=0;
									for(int i=0;i<listOfIds.size();i++){
										id = Integer.parseInt(listOfIds.get(i).toString());
										desc = ht.get(id).toString();
										if(bean.getMasterMaterialServiceHeaderTbl()!=null){
											testId=bean.getMasterMaterialServiceHeaderTbl().getMaterialServiceId();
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
						<tr>
							<td align=right>Service Time<span class="mandatory">*</span> </td>
							<% 			Hashtable ht			= util.getServiceTimes();
										ArrayList listOfIds 	=	(ArrayList) ht.get("Ids");
										int listSize			=	0;
										if(listOfIds != null ){
											listSize			=	listOfIds.size();
										}		%> 	
							<td >
								<select class="input_field_mdropdown validate[required]" id="serviceTime" multiple="multiple" name="serviceTime" size="<%=listSize%>">
									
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
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</TH>  
						</tr>
					</table>
				</form>			
			</div>
		</div>
	</body>