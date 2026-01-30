<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="com.cgsl.neura.bean.HousekeepingProcessTbl"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.Date"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%	Utility util = Utility.getInstance();
	SimpleDateFormat sdf1=new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	SimpleDateFormat upSdf=new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdft	=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
	HttpSession session1							=	request.getSession(false);
	UserProfilesTbl user	=	(UserProfilesTbl)session1.getAttribute("LoginDetails");	%>
	<head>
		<link type="text/css" rel="stylesheet" href="css/generic.css"/>
		<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
		<link type="text/css" rel="stylesheet" href="css/style.css"/>
		<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
		<link type="text/css" rel="stylesheet" href="css/template.css"/>
		<link rel="stylesheet" type="text/css" href="css/jquery-ui.css">		
		<script src="autocompleteManager/cgslJquery.js"></script>
		<script src="autocompleteManager/jquery-ui.js"></script>
		<script src="js/jquery.ui.timepicker.js"></script>
		<script type="text/javascript" src="js/jquery-tCGSL.js" charset="utf-8"></script>
		<link type="text/css" rel="stylesheet" href="css/jquery-tCGSL.css">
		<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.blockUI.js"></script>
		<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
		<script>			
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			

			function set(target) {
				document.saveForm.dispatch.value	=	target;	
			}
			
			function loadValues(){
				<%if(request.getAttribute("maintainceProcessId")!=null && !request.getAttribute("maintainceProcessId").equals("")){
					System.out.println("----------------maintainProceddId-----"+request.getAttribute("maintainceProcessId").toString());%>
					document.getElementById("maintainceProcessId").value='<%=request.getAttribute("maintainceProcessId").toString()%>';
				//	alert("maintainceProcessId"+document.getElementById("maintainceProcessId").value);
					
			<%	}%>

			<%ArrayList<HousekeepingProcessTbl> hkProcessTbl=null;
			if(request.getAttribute("houseKeepingList")!=null && !request.getAttribute("houseKeepingList").equals("")){
				System.out.println("-------------------houseKeepingList------------------------");
				hkProcessTbl=(ArrayList<HousekeepingProcessTbl>)request.getAttribute("houseKeepingList");
				for(HousekeepingProcessTbl hkpTbl:hkProcessTbl){%>
				document.getElementById("maintainceProcessId").value='<%=hkpTbl.getMaintainceProcessId()%>';
				document.getElementById("maintenanceDoneRemarks").value='<%=hkpTbl.getMaintenanceDoneRemarks()%>';
				document.getElementById("estimatedCost").value='<%=hkpTbl.getAmount() %>';
				document.getElementById("noOfPersons").value='<%=hkpTbl.getNoOfPersons() %>';
				document.getElementById("bedId").value='<%=hkpTbl.getMasterBedTbl().getBedId() %>';
				
			<%}}%>

			
			}

			$(document).ready(function(){
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
			<%	String msg="";
				if(request.getAttribute("status")!=null){
					msg=request.getAttribute("status").toString();%>
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Maintenance Item', 
						message:  '<%=msg%>', 
						timeout:   2000 
					});
					window.close();
		<%		} %>
			
				loadValues();
				
			});
	</script>							
<body>
<div id="content">            
     <div id="wrapper">
		<div style="" id="titletxt">
            <h3>Action Taken</h3>    
        </div>
	
<form name="saveForm" id="saveForm" action="maintenanceWork.do" method="post">
 <table  border="0" width="100%">
				
					<tr>
						<td width="50%" align="right" >Details of Maintenance Done<span class="mandatory">*</span></td>
						<td><textarea rows="4" cols="30" id="maintenanceDoneRemarks" name="maintenanceDoneRemarks" class="input_field_medium validate[required,custom[onlyLetterSp]]"></textarea></td>
					</tr>
					<tr>
						<td align="right" >Estimated cost of Repair(Rs)<span class="mandatory">*</span></td>
						<td><input type="text" id="estimatedCost" name="estimatedCost"  class="input_field_medium validate[required,custom[onlyNumbers]]" maxlength="40"  /></td>
						
					</tr>					
					<tr>
						<td  align="right">No of Persons involved <span class="mandatory">*</span></td>
						<td><input type="text" id="noOfPersons" name="noOfPersons"  class="input_field_medium validate[required,custom[onlyNumbers]]" maxlength="40" /></td>
						
					</tr>
					
					<tr>
						<td></td>
						<td align="right">
						<%if(request.getAttribute("houseKeepingList")!=null){  %>
						<input type="submit" name="authorize" id="authorize" value="Authorize" onClick="set('authorizationService');">
						<%}else{ %>
							<input type="submit" name="save" id="save" value="Submit" onClick="set('saveConfirmService');" >
						<%} %>	
							
							<input type="hidden" name="dispatch" id="dispatch">
							<input type="hidden" name="maintainceProcessId" id="maintainceProcessId"/>
							<input type="hidden" name="bedId" id="bedId"/>
						</td>
					</tr>
			</table>
	</form>
</div>
</div>	
</body>
</html>