<%@ page import="org.hibernate.Session" %>
<%@ page import="java.util.*"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.*" %>
<%@ page import="java.util.HashMap"%>
<%@ page import="java.util.Hashtable"%>
<!DOCTYPE html>
<%	Utility util = Utility.getInstance();	%>
 <head>
    <title>repeate lab test</title>
	<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
	<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
	<link type="text/css" rel="stylesheet" href="css/style.css"/>
	<link href="css/generic.css" type="text/css" rel="stylesheet">
	<script type="text/javascript" src="js/cgslJquery.js" ></script>
	<script type="text/javascript" src="js/jquery.blockUI.js"></script>
	<script type="text/javaScript" src="js/ajax.js"></script>
	<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
	<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
	<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
	<script>
	  function set(target){
		document.saveForm.dispatch.value=target;
	  }
	  $(document).ready(function(){
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); 
		<%		if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   	%>
					alert('<%=status%>');
					self.close();
		<%		} %>
			});
	</script>
 </head>
    <body>
		<div id="content">
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Retest Details</h3>
				</div>
				<form name="saveForm" id="saveForm" action="retestDetailsSave.do" method="post">
				    <div id="details" style="width:100%; height:555px; overflow:scroll; border:0px solid">
						<table width="100%">
							<tr>
								<td align=right>No of times retested:<span class="mandatory">*</span></td>
								<td><input type="text"  id="repeatedTestCount"  name="repeatedTestCount" class="input_field_medium validate[required,custom[number],maxSize[10]]" /></td>  
							</tr>
							<tr>
								<td align=right>Reason for Retesting:<span class="mandatory">*</span></td>
								<td  ><textarea   id="reason" name="reason"  cols="50" rows="5" style="overflow:auto" class="input_field_medium validate[required,maxSize[100]]" maxlength="100"></textarea></td>  
							</tr>
							<tr>
								<td align="right">Suggested By: </td>
								<td><select name="suggestedBy" id="suggestedBy" >
										<option  value="" selected="true">Select</option>
										<option  value="Physician" >Physician</option>
										<option  value="Consultant">Consultant</option>
										<option  value="Lab HOD">Lab HOD</option>
									</select>
								</td>
							</tr>
							<tr><td colspan="2">&nbsp;</td></tr>
							<table width="100%">
								<tr>
									<input type="submit" id="save" name="save" value="Save" onclick="set('saveReTestDetails')"/>
									<input type="reset" id="reset" name="reset" value="Reset" $('#saveForm').validationEngine('hideAll');"/>
									<input type="hidden" name="resultID" id="resultID" value="<%=request.getParameter("resultID")%>">
									<input type="hidden" name="dispatch" value=""/>
								</tr>
							</table>
						</table>
					</div>	
				</form>
			</div>
		</div>
	</body>