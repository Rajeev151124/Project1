<%@ page import="com.cgsl.neura.bean.MasterRateTypeTbl"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.bean.AmbulanceLogSheetTbl"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<script type="text/javascript" src="js/jquery.blockUI.js"></script>
<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
		<script src="autocompleteManager/cgslJquery.js"></script>  
		<script src="autocompleteManager/jquery-ui.js"></script>
		<script src="js/jquery.ui.timepicker.js"></script>
		<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
		
		<link type="text/css" rel="stylesheet" href="css/style.css"/>
		<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
		<link type="text/css" rel="stylesheet" href="css/basic.css" media="screen"/>
		<link type="text/css" rel="stylesheet" href="css/generic.css" media="screen"/>
		<link rel="stylesheet" type="text/css" href="css/jquery-ui.css">
		<link type="text/css" rel="stylesheet" href="grid/media/dataTables/data_table.css"/>
		<link type="text/css" rel="stylesheet" href="grid/media/dataTables/data_table_jui.css"/>
		<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
		<link type="text/css" rel="stylesheet" href="css/template.css"/>
		<script src="autocompleteManager/cgslJquery.js"></script>    
		<script src="autocompleteManager/jquery-ui.js"></script>
		<script src="js/jquery.ui.timepicker.js"></script>
		<script type="text/javascript" src="grid/scripts/jquery.dataTables.min.js"></script>
		<script type="text/javascript" src="grid/scripts/jquery.dataTables.editable.js"></script>
		<script type="text/javascript" src="grid/scripts/jquery.jeditable.js" type="text/javascript"></script>
		<script type="text/javascript" src="webcam_files/jquery.js"></script>
		<script type="text/javascript" src="webcam_files/prettify.js"></script>
		<script src="webcam_files/default.js"></script>
		<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.blockUI.js"></script>
		<script type="text/javascript" src="js/jquery.session.js"></script>
		<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
		<script language ="JavaScript" SRC="js/timepicker.js"></script>
		
<jsp:useBean id="form" class="com.cgsl.neura.bean.AmbulanceLogSheetTbl" scope="page" />

<html>
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
		<title>..:: Neura - Ambulance Log Sheet ::..</title>
	    <script>
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
		    SimpleDateFormat sdft	=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		    SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat  sdf3 	=   new SimpleDateFormat("HH:mm");
            tp.saveToken(request);
            Utility util = Utility.getInstance();
		%>
			function set(target) {
				document.saveForm.dispatch.value=target;
				
			}
			function loadValues() {
				<%	if(request.getAttribute("AmbulanceLogSheetTblBean") != null) {
					form =(AmbulanceLogSheetTbl)request.getAttribute("AmbulanceLogSheetTblBean"); 
				}
					%>
					
					document.getElementById('ambulanceId').value='<%=form.getAmbulanceId()%>';
					
					<%if(form.getAmbulanceDate()!=null){%>
						document.getElementById('alsDate1').value='<%=sdf.format(form.getAmbulanceDate())%>';
					<%}%>
						<%if(form.getVehicleNo()!=null){%>
						document.getElementById('vehicleNo1').value='<%=form.getVehicleNo()%>';
					<%}%>
					<%if(form.getTripDetails()!=null){%>
						document.getElementById('tripDetails1').value='<%=form.getTripDetails()%>';
					<%}%>
					<%if(form.getOpeningKM()!=null){%>
						document.getElementById('openKms1').value='<%=form.getOpeningKM()%>';
					<%}%>
					<%if(form.getClosingKM()!=null){%>
						document.getElementById('closeKms1').value='<%=form.getClosingKM()%>';
					<%}%>
					<%if(form.getDepartedTime()!=null){%>
						document.getElementById('departTime1').value='<%=sdf3.format(form.getDepartedTime())%>';
					<%}%>
					<%if(form.getReturnTime()!=null){%>
						document.getElementById('returnTime1').value='<%=sdf3.format(form.getReturnTime())%>';
					<%}%>
					<%if(form.getDriversSign()!=null){%>
						document.getElementById('driverName1').value='<%=form.getDriversSign()%>';
					<%}%>
					<%if(form.getNsgOfficerSign()!=null){%>
						document.getElementById('nsgName1').value='<%=form.getNsgOfficerSign()%>';
					<%}%>
					<%if(form.getCmoName()!=null){%>
						document.getElementById('cmoName1').value='<%=form.getCmoName()%>';
					<%}%>
					<%if(form.getRemarks()!=null){%>
						document.getElementById('remarks1').value='<%=form.getRemarks().replaceAll("\\r\\n|\\r|\\n", " ")%>';
					<%}%>
					
				
			}
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			  <%if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status");   	%>
						jQuery.blockUI({ 
							theme:     true, 
							title:    ' Ambulance', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
			 <% } %>
				loadValues();
			});
			
			
		</script>
		<script>
		let lineNo =2;
		$(document).ready(function () {
			$(".add-row").click(function () {
				//markup = "<tr><td>This is row "+ lineNo + "</td></tr>";
				
				markup = '<tr class="prasentRow"><td><input type="text" name="alsDate'+lineNo+'" id="alsDate'+lineNo+'" class="textBox datePick validate[required]"  placeholder="Date"/></td><td><input type="text" name="vehicleNo'+lineNo+'" id="vehicleNo'+lineNo+'" class="textBox validate[required]" placeholder="VEHICLE NO"/></td>							<td><input type="text" name="tripDetails'+lineNo+'" id="tripDetails'+lineNo+'" class="textBox validate[required]" placeholder="TRIP DETAILS"/></td><td><input type="text" name="openKms'+lineNo+'" id="openKms'+lineNo+'" class="textBox validate[required]"  placeholder="OPENING K.M" /></td>	<td><input type="text" name="closeKms'+lineNo+'" id="closeKms'+lineNo+'" class="textBox validate[required]"  placeholder="CLOSING K.M" /></td><td><input type="text" name="departTime'+lineNo+'" id="departTime'+lineNo+'" class="textBox validate[required]"  placeholder="DEPARTED TIME" /></td><td><input type="text" name="returnTime'+lineNo+'" id="returnTime'+lineNo+'" class="textBox validate[required]"  placeholder="RETURN TIME" /></td>							<td><input type="text" name="driverName'+lineNo+'" id="driverName'+lineNo+'" class="textBox validate[required]"  placeholder="DRIVERS Sign" /></td><td><input type="text" name="nsgName'+lineNo+'" id="nsgName'+lineNo+'" class="textBox validate[required]"  placeholder="Nsg. Officer Sign" /></td><td><input type="text" name="cmoName'+lineNo+'" id="cmoName'+lineNo+'" class="textBox validate[required]"  placeholder="CMO/MO Sign" /></td><td><input type="text" name="remarks'+lineNo+'" id="remarks" class="textBox validate[required]"  placeholder="REMARKS" /></td> <td><input type="button" name="delete" id="delete" value="Delete" class="delete">	</tr>';
				tableBody = $(".midTable tbody");
				tableBody.append(markup);
				lineNo++;
				//alert(lineNo);
				document.getElementById('serviceTblLength').value=lineNo;
				//alert(document.getElementById('serviceTblLength').value);
				$('#departTime' + (lineNo - 1)).timepicker();
				$('#returnTime' + (lineNo - 1)).timepicker();
				
			});
			
			
			/// datetime set start here
	var today = new Date();
//var date = today.getDate()+'/'+(today.getMonth()+1)+'/'+today.getFullYear();
//var time = today.getHours() + ":" + today.getMinutes() + ":" + today.getSeconds();
//var dateTime = date+' '+time;
var date = (today.getDate() < 10 ? '0' : '') + today.getDate() + '/' + 
           (today.getMonth() + 1 < 10 ? '0' : '') + (today.getMonth() + 1) + '/' + 
           today.getFullYear();
var dateTime = date;
  document.getElementById("alsDate1").value = dateTime;
  // datetime set end here
 $('body').on('focus',".datePick", function(){
    $(this).datepicker({
      changeMonth: true,
      changeYear: true,
	  maxDate: 0,
	  dateFormat: 'dd/mm/yy'
    });
	});
	 $('#departTime1').timepicker();
			    $("#returnTime1").timepicker();
	
	
	
	
	//dynamic date datpicker start here
	//document.getElementById("temBoxD"+lineNo).value = dateTime;
	
//$('body').on('focus',".datePick", function(){
 //   $(this).datepicker();
//});
	
			
			// Delete row on delete button click start here
	$(document).on("click", ".delete", function(){
        $(this).parents(".midTable tr").remove();
		$(".add-new").removeAttr("disabled");
    });
	// Delete row on delete button click start here
	//Yearfetch code start
	var  months = ["January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"];
var d = new Date();
var monthName=months[d.getMonth()];
document.getElementById("yearFetch").innerHTML = monthName+"-"+today.getFullYear();
//Yearfetch code end
		});
	function loadValuess(){
		location.reload();
	}
	
function Validate(event) {
                                var regex = new RegExp("[0-9:]");
                                var key = String.fromCharCode(event.charCode ? event.which : event.charCode);
                                if (!regex.test(key)) {
                                        event.preventDefault();
                                        return false;
                                }
                        }
	</script>		
		
		<style>
			.midTable tr:first-child td{
				font-size: 14px !important;
				font-weight: bold;
			}
			.midTable tr th,.midTable tr td{
				padding: 5px;

			}
			.midTable tr th:first-child,.midTable tr td:first-child{
max-width: 100px !important;
			}
			.midTable tr th input,.midTable tr td input{
				max-width: 150px !important;
			}
			.midTable tr th:first-child input,.midTable tr td:first-child input{
				max-width: 100px !important;
			}
		</style>
		
	</head>
	<body >
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Ambulance Log Sheet <span id="yearFetch"></span> </h3>    
				</div>
				<form name="saveForm" id="saveForm" action="saveAlsAction.do" method="post">
				
				<!-- header logo and banner end here -->
				<br>
				<!-- <table  width="100%" border="0" cellspacing="0" cellpadding="0" >
					<tr><td align="center"><h3>Covid Screening Checklist <input type="text" class="dateTime" id="currentDateTime"></h3></td></tr>
					<tr><td><h3><span style="float: right;padding-right: 50px;" id="currentDateTime"></span></h3></td></tr>
				</table> -->
				<br>

					<table width="100%" border="0" cellspacing="0" cellpadding="0" style="" class="midTable">
						<tr>
							<td>Date</td>
							<td>Vehicle No</td>
							<td>TRIP DETAILS</td>
							<td>OPENING K.M</td>
							<td>CLOSING K.M</td>
							<td>DEPARTED TIME</td>
							<td>RETURN TIME</td>
							<td>DRIVERS Sign</td>
							<td>Nsg. Officer Sign</td>
							<td>CMO/MO Sign</td>
							<td>REMARKS</td>
						</tr>
						<tr>
							<td><input type="text" name="alsDate1"  id="alsDate1" class="textBox datePick validate[required]"  placeholder="Date"/></td>
							<td><input type="text" name="vehicleNo1" id="vehicleNo1" class="textBox validate[required]" placeholder="VEHICLE NO"/></td>
							<td><input type="text" name="tripDetails1" id="tripDetails1" class="textBox validate[required]" placeholder="TRIP DETAILS"/></td>
							<td><input type="text" name="openKms1" id="openKms1" class="input_field_medium validate[required,custom[amount]]""  placeholder="OPENING K.M" /></td>
							<td><input type="text" name="closeKms1" id="closeKms1" class="input_field_medium validate[required,custom[amount]]""  placeholder="CLOSING K.M" /></td>
							<td><input type="text" name="departTime1" id="departTime1" class="textBox validate[required]""  onkeypress="return Validate(event)" placeholder="DEPARTED TIME" /></td>
							<td><input type="text" name="returnTime1" id="returnTime1" class="textBox validate[required]""  onkeypress="return Validate(event)" placeholder="RETURN TIME" /></td>
							<td><input type="text" name="driverName1" id="driverName1" class="textBox validate[required]""  placeholder="DRIVERS Sign" /></td>
							<td><input type="text" name="nsgName1" id="nsgName1" class="textBox validate[required]""  placeholder="Nsg. Officer Sign" /></td>
							<td><input type="text" name="cmoName1" id="cmoName1" class="textBox validate[required]""  placeholder="CMO/MO Sign" /></td>
							<td><input type="text" name="remarks1" id="remarks1" class="textBox validate[required]""  placeholder="REMARKS" /></td>
							
							<input type="hidden" name="serviceTblLength" id="serviceTblLength" />
						</tr>
						
						
						
						 
			    	</table>
					<table width="100%" border="0" cellspacing="0" cellpadding="0" style="">
					<tr>
							<th class="tblFooters" align="right" colSpan="2">
		<%						if(request.getAttribute("buttonText")!=null) {	
									if(request.getAttribute("buttonText").equals("update")) {   	%>
										
										<input name="update" type="submit" value="Update" id="update" onclick="set('updateAls');"/>
										<!--<input name="button" type="button" id="addRow" value="Add" class="add-row" />-->	
										<input type="button" id="reset" name="reset" value="Reset" onclick="loadValuess();"/>
		<%							}
								}else {   	%>
									<input name="save" type="submit" id="save" value="Save" onclick="set('saveAls');"/>
									<input name="button" type="button" id="addRow" value="Add" class="add-row" />	
									<input type="reset" id="reset" name="reset" value="Reset" onclick="loadValuess();"/>
		<% 						}  %>
								<input type="hidden" name="dispatch" id="dispatch"/> 
								<input type="hidden" name="ambulanceId" id="ambulanceId"/> 
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>  
						</tr>	 
					</table>
				</form>		
			</div>
		</div>
	</body>
</html>