<%@ page import="com.cgsl.neura.bean.MasterRateTypeTbl"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.bean.LinenChangingRegisterTbl"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<jsp:useBean id="form" class="com.cgsl.neura.bean.LinenChangingRegisterTbl" scope="page" />

<html>
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
		<title>..:: Neura - Linen ::..</title>
	    <script>
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
		   
		    SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
            tp.saveToken(request);
            Utility util = Utility.getInstance();
		%>
			function set(target) {
				HistiryYES();
				document.saveForm.dispatch.value=target;
				
			}
			
			function loadValues() {
			<%	if(request.getAttribute("floorCodeFormBean") != null) {
					form =(LinenChangingRegisterTbl)request.getAttribute("floorCodeFormBean"); %>
		
			<%		}%>
			document.getElementById('linenId').value='<%=form.getLinenId()%>';
			//alert("linenId"+'<%=form.getLinenId()%>');
			<%if(form.getLinenDate()!=null)	{%>
						document.getElementById('dateBox').value='<%=sdf.format(form.getLinenDate())%>'; 
						

					<%		}if (form.getManualTraumaCareTrolley()!=null){%>
						document.getElementById('ChangedLT1').value='<%=form.getManualTraumaCareTrolley()%>';	
						
						<%		}if (form.getEmergencyBed1()!=null){%>
						document.getElementById('ChangedLT2').value='<%=form.getEmergencyBed1()%>';	
							<%		}
							
							if (form.getEmergencyBed2()!=null){%>
						document.getElementById('ChangedLT3').value='<%=form.getEmergencyBed2()%>';	
						
						<%		}	
						if (form.getDoctorExamTable()!=null){%>
						document.getElementById('ChangedLT10').value='<%=form.getDoctorExamTable()%>';	
						<%		}
						
						if (form.getRecoveryBed1()!=null){%>
						document.getElementById('ChangedLT4').value='<%=form.getRecoveryBed1()%>';	
						<%		}
						
						if (form.getRecoveryBed2()!=null){%>
						document.getElementById('Changed12').value='<%=form.getRecoveryBed2()%>';	
						<%		}
						
						
							if (form.getOhcTrolleyStretcher()!=null){%>
						document.getElementById('Changed13').value='<%=form.getOhcTrolleyStretcher()%>';	
						<%		}
						
						
						
							if (form.getAmbulanceStretcher()!=null){%>
						document.getElementById('Changed14').value='<%=form.getAmbulanceStretcher()%>';	
						<%		}
						
						
							if (form.getAnyOthers()!=null){%>
						document.getElementById('ChangedLT17').value='<%=form.getAnyOthers()%>';	
						<%		}
						
						
							if (form.getRemarks()!=null){%>
						document.getElementById('ChangedLT8').value='<%=form.getRemarks()%>';	
						<%		}
						
						
							if (form.getChangedBy()!=null){%>
						document.getElementById('temBox').value='<%=form.getChangedBy()%>';	
						<%		}
						
						
						
							if (form.getNsgSupervisorSign()!=null){%>
						document.getElementById('temBox1').value='<%=form.getNsgSupervisorSign()%>';	
						<%		} %>
				
						<%
							if(form.getActFlagOne()!=null && form.getActFlagOne().equals("Changed")){%>
								document.getElementById("ChangedL1").checked = true;
							<%}else{%>
								<%if(form.getActFlagOne()!=null && form.getActFlagOne().equals("Not Changed")){%>
										document.getElementById("Not_ChangedL1").checked = true;
								<%}%>
								
							<%}
						%>
						
						<%
							if(form.getActFlagTwo()!=null && form.getActFlagTwo().equals("Changed")){%>
								document.getElementById("ChangedL2").checked = true;
							<%}else{%>
								<%if(form.getActFlagTwo()!=null && form.getActFlagTwo().equals("Not Changed")){%>
										document.getElementById("Not_ChangedL2").checked = true;
								<%}%>
							<%}
						%>
						
						<%
							if(form.getActFlagThr()!=null && form.getActFlagThr().equals("Changed")){%>
								document.getElementById("ChangedL3").checked = true;
							<%}else{%>
								<%if(form.getActFlagThr()!=null && form.getActFlagThr().equals("Not Changed")){%>
										document.getElementById("Not_ChangedL3").checked = true;
								<%}%>
							<%}
						%>
						
						<%
							if(form.getActFlagFou()!=null && form.getActFlagFou().equals("Changed")){%>
								document.getElementById("ChangedL10").checked = true;
							<%}else{%>
								<%if(form.getActFlagFou()!=null && form.getActFlagFou().equals("Not Changed")){%>
										document.getElementById("Not_ChangedL10").checked = true;
								<%}%>
							<%}
						%>
						
						<%
							if(form.getActFlagFiv()!=null && form.getActFlagFiv().equals("Changed")){%>
								document.getElementById("ChangedL4").checked = true;
							<%}else{%>
								<%if(form.getActFlagFiv()!=null && form.getActFlagFiv().equals("Not Changed")){%>
									document.getElementById("Not_ChangedL4").checked = true;
								<%}%>
							<%}
						%>
						
						<%
							if(form.getActFlagSix()!=null && form.getActFlagSix().equals("Changed")){%>
								document.getElementById("Changed5").checked = true;
							<%}else{%>
								<%if(form.getActFlagSix()!=null && form.getActFlagSix().equals("Not Changed")){%>
										document.getElementById("Not_Changed5").checked = true;
								<%}%>
							<%}
						%>
						
						<%
							if(form.getActFlagSev()!=null && form.getActFlagSev().equals("Changed")){%>
								document.getElementById("Changed6").checked = true;
							<%}else{%>
								<%if(form.getActFlagSev()!=null && form.getActFlagSev().equals("Not Changed")){%>
										document.getElementById("Not_Changed6").checked = true;
								<%}%>
							<%}
						%>
						
						<%
							if(form.getActFlagEig()!=null && form.getActFlagEig().equals("Changed")){%>
								document.getElementById("Changed7").checked = true;
							<%}else{%>
								<%if(form.getActFlagEig()!=null && form.getActFlagEig().equals("Not Changed")){%>
										document.getElementById("Not_Changed7").checked = true;
								<%}%>
							<%}
						%>
						
						<%
							if(form.getActFlagNin()!=null && form.getActFlagNin().equals("Changed")){%>
								document.getElementById("ChangedL17").checked = true;
							<%}else{%>
								<%if(form.getActFlagNin()!=null && form.getActFlagNin().equals("Not Changed")){%>
										document.getElementById("Not_ChangedL17").checked = true;
								<%}%>
							<%}
						%>
						
						<%
							if(form.getActFlagTen()!=null && form.getActFlagTen().equals("Changed")){%>
								document.getElementById("ChangedL8").checked = true;
							<%}else{%>
								<%if(form.getActFlagTen()!=null && form.getActFlagTen().equals("Not Changed")){%>
										document.getElementById("Not_ChangedL8").checked = true;
								<%}%>
							<%}
						%>
				
				
		}	 
			

			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			  <%if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status");   	%>
						jQuery.blockUI({ 
							theme:     true, 
							title:    ' Linen', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
			 <% } %>
				loadValues();
			});
			
			
			function emptyCheck() {
    if (
        !document.getElementById("ChangedL1").checked && !document.getElementById("Not_ChangedL1").checked &&
        !document.getElementById("ChangedL2").checked && !document.getElementById("Not_ChangedL2").checked &&
        !document.getElementById("ChangedL3").checked && !document.getElementById("Not_ChangedL3").checked &&
        !document.getElementById("ChangedL10").checked && !document.getElementById("Not_ChangedL10").checked &&
        !document.getElementById("ChangedL4").checked && !document.getElementById("Not_ChangedL4").checked &&
        !document.getElementById("Changed5").checked && !document.getElementById("Not_Changed5").checked &&
        !document.getElementById("Changed6").checked && !document.getElementById("Not_Changed6").checked &&
        !document.getElementById("Changed7").checked && !document.getElementById("Not_Changed7").checked &&
        !document.getElementById("ChangedL17").checked && !document.getElementById("Not_ChangedL17").checked &&
        !document.getElementById("ChangedL8").checked && !document.getElementById("Not_ChangedL8").checked &&
        !document.getElementById("ChangedLT1").value &&
        !document.getElementById("ChangedLT2").value &&
        !document.getElementById("ChangedLT3").value &&
        !document.getElementById("ChangedLT10").value &&
        !document.getElementById("ChangedLT4").value &&
        !document.getElementById("Changed12").value &&
        !document.getElementById("Changed13").value &&
        !document.getElementById("Changed14").value &&
        !document.getElementById("ChangedLT17").value &&
        !document.getElementById("ChangedLT8").value &&
        !document.getElementById("temBox").value &&
        !document.getElementById("temBox1").value
    ) {
        event.preventDefault(); 
        alert('Please select at least one CheckBox or fill at least one TextBox.');
    }
	
}
		</script>
		
	</head>
	
	<body >
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Linen Changing Register </h3>    
				</div>
				<form name="saveForm" id="saveForm" action="saveLcrAction.do" method="post">
				
				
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
				<br>
				<!-- <table  width="100%" border="0" cellspacing="0" cellpadding="0" >
					<tr><td align="center"><h3>Covid Screening Checklist <input type="text" class="dateTime" id="currentDateTime"></h3></td></tr>
					<tr><td><h3><span style="float: right;padding-right: 50px;" id="currentDateTime"></span></h3></td></tr>
				</table> -->
				<br>
			 	<table>

					<table width="100%" border="0" cellspacing="0" cellpadding="0" style="" class="midTable">
						<tr><td>Date</td><td>:</td>
							<td>
								<input type="text"  name="dateBox"  id="dateBox" class="textBox dateBox" style="width: 200px !important;" placeholder="Date" />
					</td>
					<td>
					
					</td>
				</tr>
						<tr><td>Manual trauma care trolley</td><td>:</td>
							<td>
							<section class="custom">
								<input type="radio" name="ChangeStatus" id="ChangedL1" value="Changed" onclick="HistiryYES()"><label class="col" for="ChangedL1">Changed</label>
								<input type="radio" name="ChangeStatus" id="Not_ChangedL1" value="Not Changed" onclick="HistiryYES()" ><label class=" col" for="Not_ChangedL1">Not Changed</label>
							</section>
						</td>
						<td>
							<textarea name="ChangedLT1" id="ChangedLT1" cols="30" rows="3"></textarea>
						</td>
					</tr>
						<tr><td> Emergency bed 1</td><td>:</td>
							<td>
							<section class="custom">
								<input type="radio" name="ChangeStatus1" id="ChangedL2" value="Changed" onclick="HistiryYES()"><label class="col" for="ChangedL2">Changed</label>
								<input type="radio" name="ChangeStatus1" id="Not_ChangedL2" value="Not Changed" onclick="HistiryYES()"><label class=" col" for="Not_ChangedL2">Not Changed</label>
							</section>
						</td>
						<td>
							<textarea name="ChangedLT2" id="ChangedLT2" cols="30" rows="3"></textarea>
						</td>
					</tr>
						<tr><td>Emergency bed 2</td><td>:</td>
							<td>
							<section class="custom">
								<input type="radio" name="ChangeStatus2" id="ChangedL3" value="Changed" onclick="HistiryYES()"><label class="col" for="Changed3">Changed</label>
								<input type="radio" name="ChangeStatus2" id="Not_ChangedL3" value="Not Changed" onclick="HistiryYES()"><label class=" col" for="Not_Changed3">Not Changed</label>
							</section>
						</td>
						<td>
							<textarea name="ChangedLT3" id="ChangedLT3" cols="30" rows="3"  ></textarea>
						</td>
					</tr>

				</tr>
				<tr><td>Doctor exam table</td><td>:</td>
					<td>
					<section class="custom">
						<input type="radio" name="ChangeStatus3" id="ChangedL10" value="Changed" onclick="HistiryYES()"><label class="col" for="ChangedL10">Changed</label>
						<input type="radio" name="ChangeStatus3" id="Not_ChangedL10" value="Not Changed" onclick="HistiryYES()"><label class=" col" for="Not_ChangedL10">Not Changed</label>
					</section>
				</td>
				<td>
					<textarea name="ChangedLT10" id="ChangedLT10" cols="30" rows="3"></textarea>
				</td>
			</tr>
						<tr>
							<td>Recovery bed1</td><td>:</td>
							<td><section class="custom">
								<input type="radio" name="ChangeStatus4" id="ChangedL4" value="Changed" onclick="HistiryYES()"><label class="col" for="ChangedL4">Changed</label>
								<input type="radio" name="ChangeStatus4" id="Not_ChangedL4" value="Not Changed" onclick="HistiryYES()"><label class=" col" for="Not_ChangedL4">Not Changed</label>
							</section></td>
							<td><textarea name="ChangedLT4" id="ChangedLT4" cols="30" rows="3"  ></textarea></td>
						</tr>
						<tr>
							<td> Recovery bed2</td><td>:</td>
							<td><section class="custom">
								<input type="radio" name="ChangeStatus5" id="Changed5" value="Changed" onclick="HistiryYES()"><label class="col" for="Changed5">Changed</label>
								<input type="radio" name="ChangeStatus5" id="Not_Changed5" value="Not Changed" onclick="HistiryYES()"><label class=" col" for="Not_Changed5">Not Changed</label>
							</section></td>
							<td><textarea name="Changed12" id="Changed12" cols="30" rows="3"  ></textarea></td>
						</tr>
						<tr>
							<td>OHC  Trolley stretcher</td><td>:</td>
							<td><section class="custom">
								<input type="radio" name="ChangeStatus6" id="Changed6" value="Changed" onclick="HistiryYES()"><label class="col" for="Changed6">Changed</label>
								<input type="radio" name="ChangeStatus6" id="Not_Changed6" value="Not Changed" onclick="HistiryYES()"><label class=" col" for="Not_Changed6">Not Changed</label>
							</section></td>
							<td><textarea name="Changed13" id="Changed13" cols="30" rows="3" ></textarea></td>
						</tr>
						<tr>
							<td>Ambulance stretcher</td><td>:</td>
							<td><section class="custom">
								<input type="radio" name="ChangeStatus7" id="Changed7" value="Changed" onclick="HistiryYES()"><label class="col" for="Changed7">Changed</label>
								<input type="radio" name="ChangeStatus7" id="Not_Changed7" value="Not Changed" onclick="HistiryYES()"><label class=" col" for="Not_Changed7">Not Changed</label>
							</section></td>
							<td><textarea name="Changed14" id="Changed14" cols="30" rows="3"  ></textarea></td>
						</tr>
						<tr>
							<td>Any others</td><td>:</td>
							<td><section class="custom">
								<input type="radio" name="ChangeStatus8" id="ChangedL17" value="Changed" onclick="HistiryYES()"><label class="col" for="ChangedL17">Changed</label>
								<input type="radio" name="ChangeStatus8" id="Not_ChangedL17" value="Not Changed" onclick="HistiryYES()"><label class=" col" for="Not_ChangedL17">Not Changed</label>
							</section></td>
							<td><textarea name="ChangedLT17" id="ChangedLT17" cols="30" rows="3"  ></textarea></td>
						</tr>
                        <tr>
							<td> Remarks</td><td>:</td>
							<td><section class="custom">
								<input type="radio" name="ChangeStatus9" id="ChangedL8" value="Changed" onclick="HistiryYES()"><label class="col" for="ChangedL8">Changed</label>
								<input type="radio" name="ChangeStatus9" id="Not_ChangedL8" value="Not Changed" onclick="HistiryYES()"><label class=" col" for="Not_ChangedL8">Not Changed</label>
							</section></td>
							<td><textarea name="ChangedLT8" id="ChangedLT8" cols="30" rows="3"  ></textarea></td>
						</tr>
                        <tr>
							<td>Changed by</td><td>:</td>
							<td><input type="text" name="temBox" id="temBox" class="textBox" style="width: 200px !important;" /></td>
						</tr>
						<tr>
							<td style="text-align: left;">Nsg. Supervisor sign<td>:</td><td> <input type="text" id="temBox1" name="temBox1"  class="textBox" style="width: 200px !important;" /></td>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colSpan="4">
		<%						if(request.getAttribute("buttonText")!=null) {	
									if(request.getAttribute("buttonText").equals("update")) {   	%>
										
										<input name="update" type="submit" value="Update" id="update" onclick="set('update');emptyCheck();"/>
										<!--<input type="button" id="reset" name="reset" value="Reset" onclick="loadValues();"/>-->
										<input type="button" id="preview" name="preview" value="Print"  onClick="openPrintPage()"/>
		<%							}
								}else {   	%>
									<input name="save" type="submit" id="save" value="Save" onclick="set('saveLinen');emptyCheck();"/>
									<!--<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>-->
		<% 						}  %>
								<input type="hidden" name="dispatch" id="dispatch"/> 
								<input type="hidden" name="linenId" id="linenId"/> 
								<input type="hidden" name="field1" id="field1"/>
								<input type="hidden" name="field2" id="field2"/>
								<input type="hidden" name="field3" id="field3"/>
								<input type="hidden" name="field4" id="field4"/>
								<input type="hidden" name="field5" id="field5"/>
								<input type="hidden" name="field6" id="field6"/>
								<input type="hidden" name="field7" id="field7"/>
								<input type="hidden" name="field8" id="field8"/>
								<input type="hidden" name="field9" id="field9"/>
								<input type="hidden" name="field10" id="field10"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>  
						</tr>	 
					</table>						
			    	</table>
				</form>
				
				 <script>
	
// datetime set start here
	var today = new Date();
var date = today.getDate()+'/'+(today.getMonth()+1)+'/'+today.getFullYear();
var time = today.getHours() + ":" + today.getMinutes() + ":" + today.getSeconds();
//var dateTime = date+' '+time;
var dateTime = date;
  document.getElementById("dateBox").value = dateTime;
  // datetime set end here
  $( function() {
    $( ".dateBox" ).datepicker({
      changeMonth: true,
      changeYear: true,
	  minDate: 0,
	  dateFormat: 'dd/mm/yy'
    });
    });
	function openPrintPage()
			{
					window.open('linenPrint.jsp?linenId='+document.getElementById('linenId').value,'Clinical Record','toolbar=no, location=no, directories=no, status=no, menubar=no, scrollbars=yes, resizable=no, copyhistory=no, width=835, height=450');
			}
function HistiryYES() {
				if(document.getElementById("ChangedL1").checked){
					document.getElementById("field1").value="Changed";	
				}if(document.getElementById("Not_ChangedL1").checked){
					document.getElementById("field1").value="Not Changed";
				}
				if(document.getElementById("ChangedL2").checked){
					//alert("field2");
					document.getElementById("field2").value="Changed";	
				}if(document.getElementById("Not_ChangedL2").checked){
					//alert("field2");
					document.getElementById("field2").value="Not Changed";
				}
				if(document.getElementById("ChangedL3").checked){
					//alert("field3");
					document.getElementById("field3").value="Changed";	
				}if(document.getElementById("Not_ChangedL3").checked){
					//alert("field3");
					document.getElementById("field3").value="Not Changed";
				}
				if(document.getElementById("ChangedL10").checked){
					//alert("field10");
					document.getElementById("field10").value="Changed";	
				}if(document.getElementById("Not_ChangedL10").checked){
					//alert("field10");
					document.getElementById("field10").value="Not Changed";
				}
				if(document.getElementById("ChangedL4").checked){
					//alert("field4");
					document.getElementById("field4").value="Changed";	
				}if(document.getElementById("Not_ChangedL4").checked){
					//alert("field4");
					document.getElementById("field4").value="Not Changed";
				}
				if(document.getElementById("Changed5").checked){
					//alert("field5");
					document.getElementById("field5").value="Changed";	
				}if(document.getElementById("Not_Changed5").checked){
					//alert("field5");
					document.getElementById("field5").value="Not Changed";
				}
				if(document.getElementById("Changed6").checked){
					//alert("field6");
					document.getElementById("field6").value="Changed";	
				}if(document.getElementById("Not_Changed6").checked){
					//alert("field6");
					document.getElementById("field6").value="Not Changed";
				}
				if(document.getElementById("Changed7").checked){
					//alert("field7");
					document.getElementById("field7").value="Changed";	
				}if(document.getElementById("Not_Changed7").checked){
					//alert("field7");
					document.getElementById("field7").value="Not Changed";
				}
				
				if(document.getElementById("ChangedL17").checked){
					//alert("field8");
					document.getElementById("field8").value="Changed";	
				}if(document.getElementById("Not_ChangedL17").checked){
					//alert("field8");
					document.getElementById("field8").value="Not Changed";
				}
				if(document.getElementById("ChangedL8").checked){
					//alert("field9");
					document.getElementById("field9").value="Changed";	
				}if(document.getElementById("Not_ChangedL8").checked){
					//alert("field9");
					document.getElementById("field9").value="Not Changed";
				}
}
		</script>
			</div>
		</div>
	</body>
</html>