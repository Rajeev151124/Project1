<%@ page import="com.cgsl.neura.bean.MasterRateTypeTbl"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.bean.HivMopngReportTbl"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Date"%>

<script type="text/javaScript" src="js/ajax.js"></script>
<script type="text/javascript" src="js/validations.js"></script>
<jsp:useBean id="form" class="com.cgsl.neura.bean.HivMopngReportTbl" scope="page" />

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
			
			function mpongreport() {
				var queryString 	= 	"";	 
				var hrId				= 	document.getElementById("hivReportId").value;	 
				queryString 		= 	queryString +"hivReportId="+hrId+"&";   
				MM_openBrWindow('mpongreportreceipt.jsp?'+queryString,'123','scrollbars=yes,width=750,height=900');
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
			<%	if(request.getAttribute("HivMopngReportBean") != null) {
					form =(HivMopngReportTbl)request.getAttribute("HivMopngReportBean");
		
					}%>
			document.getElementById('hivReportId').value='<%=form.getHivReportId()%>';
			
			
			<%if(form.getRq1()!=null)	{%>
						document.getElementById('rq1').value='<%=form.getRq1()%>';

					<%		}
			if (form.getRq2()!=null){%>
			document.getElementById('rq2').value='<%=form.getRq2()%>';	
			
			<%		}
			
			if (form.getRq3()!=null){%>
						document.getElementById('rq3').value='<%=form.getRq3()%>';	
							<%		}
							
			if (form.getRq4()!=null){%>
			document.getElementById('rq4').value='<%=form.getRq4()%>';	
				<%		}
				
						if (form.getRq5()!=null){%>
						document.getElementById('rq5').value='<%=form.getRq5()%>';	
						<%		}
						if(form.getCn1()!=null)	{%>
						document.getElementById('cn1').value='<%=form.getCn1()%>'; 
						
					<%		}
						
						if (form.getCn2()!=null){%>
						document.getElementById('cn2').value='<%=form.getCn2()%>';	
						<%		} 
						
						if (form.getCn3()!=null){%>
						document.getElementById('cn3').value='<%=form.getCn3()%>';	
						<%		} 
						if (form.getCn4()!=null){%>
						document.getElementById('cn4').value='<%=form.getCn4()%>';	
						<%		} 
						if(form.getCn5()!=null)	{%>
						document.getElementById('cn5').value='<%=form.getCn5()%>'; 

					<%		} 
						if(form.getReportingYear()!=null)	{%>
						document.getElementById('repyear').value='<%=form.getReportingYear()%>'; 

					<%		} 
					%>
							
		}	 
			

			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			  <%if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status");   	%>
						jQuery.blockUI({ 
							theme:     true, 
							title:    ' HIV MOPNG REPORT DETAILS', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
			 <% } %>
				loadValues();
			});
			
			
		</script>
	</head>
	
	<body >
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>HIV MOPNG MINISTRY REPORT</h3>  
				
				</div>
				<form name="saveForm" id="saveForm" action="saveHMRAction.do" method="post">
				
				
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
				
				<table align="center" width="100%" style="padding-left:50px" >
				<tr align="left">
				<td>Name of PSU : </td>
				<td>Mangalore Refinery & Petrochemical Limited,<br>Mangalore</td>
				</tr>
				<tr align="left">
				<td >Reporting Year : </td>
				<td><input name="repyear" id="repyear" type="text" required ></td>
				</tr>
				</table>
				<h3 align="left" style="padding-left:50px"><u>INFORMATION ON THE NUMBER OF BENEFICIARIES:</u></h3>
				<table align="center" width="100%" style="padding-left:50px">
				<tr align="left">
				<td><b>Particulars</b></td>
				<td><b>Reporting Quarter</b></td>
				<td><b>Cumulative Number</b></td>
				
				<tr style="padding-bottom:20px">
				<td align="left">Number of person tested for</td>
				<td><input type="text" name="rq1" id="rq1"></td>
				<td><input name="cn1" id="cn1" type="text"  class="input_field_medium validate[custom[integer]]"></td>
				</tr>
				
				<tr>
				<td align="left" >Number of person diagnosed with HIV</td>
				<td><input type="text" name="rq2" id="rq2"></td>
				<td><input name="cn2" id="cn2" type="text" class="input_field_medium validate[custom[integer]]" ></td>
				</tr>
				<tr>
				<td style="padding-bottom:20px">Number of person recieving ART</td>
				<td><input type="text" name="rq3" id="rq3"></td>
				<td><input name="cn3" id="cn3" type="text" class="input_field_medium validate[custom[integer]]"></td>
				</tr>
				<tr>
				<td style="padding-bottom:20px">Number of patients offered HIV <br>viral load test among</td>
				<td><input type="text" name="rq4" id="rq4"></td>
				<td><input name="cn4" id="cn4" type="text" class="input_field_medium validate[custom[integer]]"></td>
				</tr>
				<tr>
				<td>Number of patients virally <br>suppressed (<1000 copies/ml) among</td>
				<td><input type="text" name="rq5" id="rq5"></td>
				<td><input name="cn5" id="cn5" type="text" class="input_field_medium validate[custom[integer]]"></td>
				</tr>
				<br>
			 

				
					<tr>
						<th class="tblFooters" align="right" colSpan="3">
								<%	if(request.getAttribute("buttonText")!=null) {	
									if(request.getAttribute("buttonText").equals("update")) {   	%>
										
							<td>	<input name="update" type="submit" value="Update" id="update" onclick="set('saveHMR');"/></td>
							<td>	<input name="print" type="button" id="print" value="Print" onclick="mpongreport()"/></td>
									<%	}
									}else {   	%>
							<td>	<input name="save" type="submit" id="save" value="Save" onclick="set('saveHMR');"/></td>
							

									<% 	}  %>
							<input type="hidden" name="dispatch" id="dispatch"/> 
							<input type="hidden" name="hivReportId" id="hivReportId"/> 
							<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
						</th>  
					</tr>
							 
				</table>						
			
		</form>
				
			</div>
		</div>
	</body>
</html>