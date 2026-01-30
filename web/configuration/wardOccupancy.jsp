<%@ page import="com.cgsl.neura.bean.MasterWardOccupancyTypeTbl"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.MasterWardOccupancyTypeTbl" scope="page" />
<jsp:useBean id="form" class="com.cgsl.neura.bean.PatientDetailsTbl" scope="page" />

<html>
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
		<title>..:: Neura - Ward Occupancy ::..</title>
	    <script>
		<%TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);%>
			function set(target) {
				document.saveForm.dispatch.value=target;
			}
			
			function loadValues() {
			<%if(request.getAttribute("WardOccupancyFormBean") != null) {
					bean =(MasterWardOccupancyTypeTbl)request.getAttribute("WardOccupancyFormBean");%>
			<%	  	if(bean.getMasterCountryTbl()!=null)	{%>
						document.getElementById('countryId').value='<%=bean.getMasterCountryTbl().getCountryId()%>'; 
			<%		}%>	
			<%    	if(bean.getBusinessTransactionType()!=null)	{%>
						document.getElementById('businessTransactionType').value='<%=bean.getBusinessTransactionType()%>';
						document.getElementById('businessTransactionType').readOnly=true;
			<%		}%>
			<%	  	if(bean.getWardOccupancyTypeDesc()!=null)	{%>
						document.getElementById('wardOccupancyTypeDesc').value='<%=bean.getWardOccupancyTypeDesc()%>'; 
			<%		}%>
					document.getElementById('wardOccupancyId').value='<%=bean.getWardOccupancyId()%>';
	
			<%   }	 %>					
			} 
			
			function viewHistory() {
				var value=document.getElementById('businessTransactionType').value;
				targetWin = window.open('changeViewHistory.jsp?name=Ward Occupancy Business Transaction ID&id='+value+'&tbl=master_ward_occupancy_type_tbl','127','width=500,height=300')
				targetWin.focus();
			}
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			  <%if(request.getAttribute("WardOccupancyStatus") != null) {
						String status 	=	(String) request.getAttribute("WardOccupancyStatus");   	%>
						jQuery.blockUI({ 
							theme:     true, 
							title:    'WardOccupancyBusinessTransactionCode', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
			 <%} %>
				loadValues();
			});
			
		</script>
	</head>
	
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Ward Occupancy Details</h3> 
				</div>
				<form  id="saveForm" name="saveForm" action="wardOccupancyAction.do" method="post">
					<table width="100%">
						
						<tr>
							<td width="50%" align="right">Business Transaction Type <span class="mandatory">*</span></td>
							<td><input type="text" id="businessTransactionType" name="businessTransactionType" class="input_field_medium validate[required,custom[onlyLetterNumber],minSize[4],maxSize[4]]" maxlength="4" /></td>
						<tr>  
							<td align="right" >Ward Occupancy Description <span class="mandatory">*</span></td>
							<td ><input type="text" id="wardOccupancyTypeDesc" name="wardOccupancyTypeDesc" class="input_field_medium validate[required,custom[onlyLettersNumbersSpace],maxSize[40]]"  maxlength="40"/></td>
						</tr>
						<tr>
							<td width="50%" align="right" class="md">Country </td>
							<td><SELECT id="countryId" name="countryId" class="input_field_mdropdown validate[required]" onChange="getStates(this.value,'correspondenceState')">
								<OPTION value="">Select</OPTION>
								<% try{
									 Hashtable ht=  (Hashtable) application.getAttribute("countryList");
									 ArrayList listOfIds =(ArrayList)ht.get("Ids");
									 Integer id=0; String desc="";int countryId=0;
									 if(form.getMasterCountryTbl() != null) {
										countryId		=	form.getMasterCountryTbl().getCountryId(); 
									 } 
									 for(int i=0;i<listOfIds.size();i++){
										id 			= 	Integer.parseInt(listOfIds.get(i).toString());
										desc = ht.get(id).toString();
										if(id==countryId){ %>
										   <option selected="true" value="<%=id%>"> <%=desc%></option>
										  <% }else {  %>
											  <option value="<%=id%>"> <%=desc%></option>
										  <%    }	
									}
							 }catch(Exception ex){ex.printStackTrace();} %>	
							  </SELECT>
							</td>
						<tr> 
						<tr>
							<th class="tblFooters" align="right" colSpan="2">
		<%						if(request.getAttribute("buttonText")!=null) {	
									if(request.getAttribute("buttonText").equals("update")) {   	%>
										<input type="button" value="View History" onClick="viewHistory()" />
										<input name="update" type="submit" value="Update" id="update" onclick="set('update');"/>
										<input type="button" id="reset" name="reset" value="Reset" onclick="loadValues();"/>
		<%							}
								}else {   	%>
									<input name="save" type="submit" id="save" value="Save" onclick="set('save');"/>
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
		<% 						}  %>
								<input type="hidden" name="dispatch" id="dispatch"/> 
								<input type="hidden" name="wardOccupancyId" id="wardOccupancyId"/> 
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>  
						</tr>	 
			    	</table>
				</form>
			</div>
		</div>
	</body>
</html>