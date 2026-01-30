<%@ page import="com.cgsl.neura.bean.MasterRateTypeTbl"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.bean.NurseShiftHandOverFormTbl"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Date"%>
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
<jsp:useBean id="form" class="com.cgsl.neura.bean.NurseShiftHandOverFormTbl" scope="page" />

<html>
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
		<title>..:: Neura - Linen ::..</title>
	    <script>
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
		   
		    SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
			  SimpleDateFormat sdf1	=	new SimpleDateFormat("HH:mm" );
            tp.saveToken(request);
            Utility util = Utility.getInstance();
			String shiftHandoverId  = request.getParameter("shiftHandoverId");
			
		%>
		
		function checkStatusExist(){
		var shiftType = document.getElementById('shiftType').value;
		var shiftDate = document.getElementById('shiftDate').value;
		//alert(shiftType);
		//alert(shiftDate);
		var jqxhr = $.post("ajaxAction.do?dispatch=checkShiftType&shiftType="+shiftType+"&shiftDate="+shiftDate, {type: "data",success: function (data){} })
										.done(function(responseText) {
											
											var res=responseText.toString();
											if(res=='Exist'){
												alert('Shift Already Exist');
												document.getElementById('shiftType').value='';
											}
										})
			/*$.ajax({
				type: "GET",
				url: "ajaxAction.do?dispatch=checkShiftType&shiftType="+shiftType+"&shiftDate="+shiftDate,
				dataType:"json",
				success: function(str){					
				}
			});*/
		
		}
	
			/*function openPrintPage() {
				var flag = $("#saveForm").validationEngine('validate');
				//alert(flag);
				if(flag){
					
					var shiftHandoverId=document.getElementById('shiftHandoverId').value;
					//alert(shiftHandoverId);
					 var jqxhr = $.post("saveNSHOAction.do?dispatch=saveNurseShiftHandOver&shiftHandoverId="+shiftHandoverId, $( "#saveForm" ).serialize(),{type: "data",success: function (data) {	}	})
						.done(function(responseText) { 
							jQuery.blockUI({ 
								theme:     true, 
								title:    'Nurse Shift HandOver Details saved successfully', 
								message:  responseText, 
								timeout:   3000 
							});
						//	getPhysiotherapyWhileLoad();
							//getDiagnosisWhileLoad();
							//$('#preview').show();
							//document.getElementById('record').disabled=false;
							//document.getElementById('signOffBtn').disabled=false;
						})
						printFile(shiftHandoverId);
				}
			}*/
			function printFile(shiftHandoverId){
				//alert('hiiiiiii');
			 window.open("Prints/"+"NurseShiftHandOverForm"+shiftHandoverId+".pdf","Report1","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
			 window.focus();
		}
			
			function MM_openBrWindow(theURL,winName,features) { 	
				targetWin 			= 	window.open(theURL,winName,features);
				if(targetWin != null ) {
					targetWin.focus();
				}
			}
			function set(target) {
				
				document.saveForm.dispatch.value=target;
				
			}
			
			function loadValues() {
				<%	if(request.getAttribute("NurseShiftHandOverFormTblBean") != null) {
					form =(NurseShiftHandOverFormTbl)request.getAttribute("NurseShiftHandOverFormTblBean"); %>
		
			
			document.getElementById('shiftHandoverId').value='<%=form.getShiftHandoverId()%>';
			<%if (form.getShiftType()!=null){%>
						document.getElementById('shiftType').value='<%=form.getShiftType()%>';
				$("select[name='shiftType'] option[value='<%=form.getShiftType()%>']").attr("selected", true);
				$("select[name='shiftType'] option[value!='<%=form.getShiftType()%>']").attr("disabled", true);
			<%}if(form.getShiftDate()!=null)	{%>
						document.getElementById('shiftDate').value='<%=sdf.format(form.getShiftDate())%>';
						$("#shiftDate").datepicker("destroy");
						document.getElementById('shiftDate').readOnly=true;
					<%		}if (form.getFir()!=null){%>
						document.getElementById('fir').value='<%=form.getFir()%>';	
						
						<%		}if (form.getRemarks()!=null){%>
						document.getElementById('remarks').value='<%=form.getRemarks()%>';	
							<%		}
							
							if (form.getDressingMaterials()!=null){%>
						document.getElementById('dressingMaterials').value='<%=form.getDressingMaterials()%>';	
						
						<%		}	
						if (form.getMedStock()!=null){%>
						document.getElementById('medStock').value='<%=form.getMedStock()%>';	
						<%		}
						
						if (form.getLogiService()!=null){%>
						document.getElementById('logiService').value='<%=form.getLogiService().replaceAll("\\r\\n|\\r|\\n", " ")%>';	
						<%		}
						
						if (form.getLetterDoc()!=null){%>
						document.getElementById('letterDoc').value='<%=form.getLetterDoc()%>';	
						<%		}
						
							if (form.getComplaints()!=null){%>
						document.getElementById('complaints').value='<%=form.getComplaints()%>';	
						<%		}
						
							if (form.getCallEmail()!=null){%>
						document.getElementById('callEmail').value='<%=form.getCallEmail()%>';	
						<%		}
						
						
							if (form.getDutyChange()!=null){%>
						document.getElementById('dutyChange').value='<%=form.getDutyChange()%>';	
						<%		}
						
							if (form.getLaundry()!=null){%>
						document.getElementById('laundry').value='<%=form.getLaundry()%>';	
						<%		}
						
						
							if (form.getAmbulanceCall()!=null){%>
						document.getElementById('ambulanceCall').value='<%=form.getAmbulanceCall()%>';	
						<%		}
						
							if (form.getDeathInfo()!=null){%>
						document.getElementById('deathInfo').value='<%=form.getDeathInfo().replaceAll("\\r\\n|\\r|\\n", " ")%>';	
						<%		} %>
				
						<%if(form.getInfoDoc()!=null && !form.getInfoDoc().equals("")){%>
								document.getElementById("infoDoc").value='<%=form.getInfoDoc().replaceAll("\\r\\n|\\r|\\n", " ")%>';	
						<%}%>
						<%if(form.getGivenName()!=null && !form.getGivenName().equals("")){%>
							document.getElementById("givenName").value='<%=form.getGivenName().replaceAll("\\r\\n|\\r|\\n", " ")%>';	
						<%}%>
						<%if(form.getGivenTime()!=null && !form.getGivenTime().equals("")){%>
							document.getElementById("givenTime").value='<%=sdf1.format(form.getGivenTime())%>';	
						<%}%>
						<%if(form.getRecName()!=null && !form.getRecName().equals("")){%>
							document.getElementById("recName").value='<%=form.getRecName().replaceAll("\\r\\n|\\r|\\n", " ")%>';	
						<%}%>
						<%if(form.getRecTime()!=null && !form.getRecTime().equals("")){%>
							document.getElementById("recTime").value='<%=sdf1.format(form.getRecTime())%>';	
						<%}%>
			<%		}%>
							
		}	 
			

			$(document).ready(function() {
				
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
				// for non ajax calls
			  <%if(request.getAttribute("message") != null) {
						String status 	=	(String) request.getAttribute("message");   	%>
						
						jQuery.blockUI({ 
							theme:     true, 
							title:    ' Nurse Shift HandOver Form', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
			 <% } %>
			 <%if(request.getAttribute("shiftHandoverId") != null) {
						//String shiftHandoverId 	=	(String) request.getAttribute("shiftHandoverId");   	%>
						
						printFile(<%=shiftHandoverId%>);
			 <% } %>
				loadValues();
			});
			$(function(){
				$('#shiftDate').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					constrainInput: true,
					changeMonth: true,
					changeYear: true
			   });
			     $("#givenTime,#recTime").timepicker();
			});
			
		</script>
	</head>
	
	<body >
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Nurse Shift Hand Over Form</h3>  
				
					  
				</div>
				<form name="saveForm" id="saveForm" action="saveNSHOAction.do" method="post">
				
				
				<!-- header logo and banner start here -->
				<table style="border:0px solid #000;" width="100%">
					<thead  align="left" style="display: table-header-group">
						<tr>
							<th width="100%" colspan="1">
								<table width="100%" style="display: none;">
									<tr>
										<td width="100%"><div align="left" id="innerOpdDiv">
										<img  align="left" src="images/pdf/MRPL-Header.jpg" style="margin:5px  5px 0; width:100%;"></div></td>
									</tr>
								</table>
							</th>
						</tr>
					</thead>
				</table>
				<!-- header logo and banner end here -->
				
					<table width="99%"border="0" cellspacing="9px" cellpadding="0" style="padding-left:13px" >
						<tr width="100%">
							<td width="22%">Shift Type<span class="mandatory"> *</span></td>
							<td width="0%">:</td>
							<td width="28%">
								<select name="shiftType" id="shiftType"  onchange="checkStatusExist()" class="input_field_medium validate" required >
									<option value="">select</option>
									<option  value="Shift-A">Shift-A</option>
									<option  value="Shift-B">Shift-B</option>
									<option  value="Shift-C">Shift-C</option>	
								</select>
							</td>
						
						
							<td width="20%">Date</td>
							<td width="5%">:</td>
								<% 	Date d= new Date();
								String currDate=sdf.format(d);%>
							<td>
								<input type="text"  name="shiftDate"  id="shiftDate"  class="input_field_medium validate[custom[custdate]] text-input datepicker" value="<%=currDate%>"/>
							</td>	
						</tr>
						
						<tr>
							<td>FIR</td>
							<td width="2%">:</td>	
							<td>
								<select name="fir" id="fir" class="input_field_medium" >
									<option value="">select</option>
									<option  value="Employee">Employee</option>
									<option  value="Contract">Contract</option>
									<option  value="CISF">CISF</option>
								</select>
							</td>
						</tr>
					</table>
						<table width="99%" border="0" cellspacing="0px" cellpadding="0" style="padding-left:20px" >
						<tr width="100%">
						
							<td> Dressing Materials/Instrument Sterilization</td>
							<td width="2%">:</td>
							<td width="28%"><textarea name="dressingMaterials" id="dressingMaterials" cols="30" rows="4"  style="margin-top:10px;" ></textarea>
							</td>
							
							<td> Medicine Stock Checked</td>
							<td width="5%">:</td>
							<td><textarea name="medStock" id="medStock" cols="30" rows="4"  style="margin-top:10px;" ></textarea></td>
						</tr>
						
					
						<tr width="100%">
							<td> Anything Related To <br>Logistics-Indent Or Service</td>
							<td>:</td>
							<td><textarea name="logiService" id="logiService" cols="30" rows="4"  style="margin-top:10px;" ></textarea></td>
							<td> Any Official Letter Or <br> Documents To Be Signed Or Forwarded</td><td>:</td>
							
							<td><textarea name="letterDoc" id="letterDoc" cols="30" rows="4"  style="margin-top:10px;" ></textarea></td>
						</tr>
						
						<tr>
							
							<td> Any Complaints Electric or Civil</td><td>:</td>
							
							<td><textarea name="complaints" id="complaints" cols="30" rows="4"  style="margin-top:10px;" ></textarea></td>
							<td> Letter or Call or E-mail</td><td>:</td>
							
							<td><textarea name="callEmail" id="callEmail" cols="30" rows="4"  style="margin-top:10px;" ></textarea></td>
						</tr>
						
							<tr>
							<td> Duty Change</td><td>:</td>
							
							<td><textarea name="dutyChange" id="dutyChange" cols="30" rows="4"  style="margin-top:10px;" ></textarea></td>
							<td> Laundry</td><td>:</td>
							
							<td><textarea name="laundry" id="laundry" cols="30" rows="4"  style="margin-top:10px;" ></textarea></td>
						</tr>
						
							<tr>
							<td> Ambulance Call</td><td>:</td>
							
							<td><textarea name="ambulanceCall" id="ambulanceCall" cols="30" rows="4"  style="margin-top:10px;" ></textarea></td>
							<td> Any Death Information</td><td>:</td>
							
							<td><textarea name="deathInfo" id="deathInfo" cols="30" rows="4"  style="margin-top:10px;" ></textarea></td>
						</tr>
						
							<tr>
							<td> Any Official Information From Doctor</td><td>:</td>
							
							<td><textarea name="infoDoc" id="infoDoc" cols="30" rows="4"  style="margin-top:10px;" ></textarea></td>
							<td> Remarks </td>
							<td>:</td>
							<td><textarea name="remarks" id="remarks" cols="30" rows="4"  style="margin-top:10px;" ></textarea></td>
						</tr>
						<tr>
							
						</tr>
						<tr >
							<td >Hand Over Given Name</td><td>:</td>	
							
							<td >
							<input type="text"  name="givenName"  id="givenName" class="textBox" style="width: 200px !important;margin-top:10px;" placeholder="" />
							</td>
							<td>Time</td><td>:</td>
							<td><input type="text" id="givenTime" name="givenTime" class="input_field_small" placeholder="HH:MM" ></td>
						</tr>
						<tr>
							
						</tr>
						<tr >
							<td >Hand Over Receiver Name</td><td>:</td>	
							
							<td >
								<input type="text"  name="recName"  id="recName" class="textBox" style="width: 200px !important;margin-top:10px;" placeholder="" />
							</td>
							<td>Time</td><td>:</td>
							<td><input type="text" id="recTime" name="recTime" class="input_field_small" placeholder="HH:MM" ></td>
						</tr>
						<tr>
							
						</tr>
						<tr>
							<td class="tblFooters" align="right" colSpan="5"></td>
							<%						if(request.getAttribute("buttonText")!=null) {	
									if(request.getAttribute("buttonText").equals("update")) {   	%>
										
										<td><input name="update" type="submit" value="Update" id="update" onclick="set('saveNurseShiftHandOver');"/>
										<input type="submit" id="preview" name="preview" value="Print" style="margin-left:5px;" onClick="set('printNurseShiftHandOverForm');"/>
										</td>
										
										<!--<input type="button" id="reset" name="reset" value="Reset" onclick="loadValues();"/>-->
										<td></td>
		<%							}
								}else {   	%>
									<td align="right"><input name="save" type="submit" id="save" value="Save" onclick="set('saveNurseShiftHandOver');"/>
									<!--<input type="button" id="preview" name="preview" value="Print"  style="margin-left:5px;" onClick="printFile('<%=shiftHandoverId%>')"/>-->
									</td>
									
									<!--<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>-->
		<% 						}  %>
	
								<input type="hidden" name="dispatch" id="dispatch"/> 
								<input type="hidden" name="shiftHandoverId" id="shiftHandoverId"/> 
								
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							
						</tr>	 
					</table>						
			    	
				</form>
				
			</div>
		</div>
	</body>
</html>