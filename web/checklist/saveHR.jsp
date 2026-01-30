<%@ page import="com.cgsl.neura.bean.MasterRateTypeTbl"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.bean.HealthRegisterDetailsTbl"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Date"%>

<script type="text/javaScript" src="js/ajax.js"></script>
<script type="text/javascript" src="js/validations.js"></script>
<jsp:useBean id="form" class="com.cgsl.neura.bean.HealthRegisterDetailsTbl" scope="page" />
<script>
				$(function(){
				$('#depw,#resDate,#distransferDate,#medExamDate').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					constrainInput: true,
					changeMonth: true,
					changeYear: true
			   });
			    $('#age').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
					yearRange: "-100:+0",
					onClose: function(dateText, inst) {
						$(this).focus();
					}
				});
			   
			});
			
				</script>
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
			Hashtable departmentByCondListHt = 	util.getDepartmentListByCondition();
            
		%>
			function set(target) {
				
				document.saveForm.dispatch.value=target;
				
			}
			
			function loadValues() {
			<%	if(request.getAttribute("HealthRegisterDetailBean") != null) {
					form =(HealthRegisterDetailsTbl)request.getAttribute("HealthRegisterDetailBean"); %>
		
			<%		}%>
			document.getElementById('HealthRegisterId').value='<%=form.getHealthRegisterId()%>';
			
			<%if(form.getWkrName()!=null)	{%>
						document.getElementById('wkrName').value='<%=form.getWkrName()%>'; 
						

					<%		}
			if(form.getDepartment()!=null)	{%>
			
			document.getElementById('deptId').value='<%=form.getDepartment()%>'; 
			

		<%		}
			if (form.getConsName()!=null){%>
			document.getElementById('consName').value='<%=form.getConsName()%>';	
			
			<%		}
			
			if (form.getAge()!=null){%>
						document.getElementById('age').value='<%=form.getAge()%>';	
							<%		}
							
			if (form.getGender()!=null){%>
			document.getElementById('gender').value='<%=form.getGender()%>';	
				<%		}
				
						if (form.getDepw()!=null){%>
						document.getElementById('depw').value='<%=sdf.format(form.getDepw())%>';	
						<%		}
						if(form.getDistransferDate()!=null)	{%>
						document.getElementById('distransferDate').value='<%=sdf.format(form.getDistransferDate())%>'; 
						

					<%		}
						
						if (form.getDistransfer()!=null){%>
						document.getElementById('distransfer').value='<%=form.getDistransfer()%>';	
						<%		} 
						
						if (form.getJobNature()!=null){%>
						document.getElementById('jobNature').value='<%=form.getJobNature()%>';	
						<%		} 
						if (form.getRawMaterials()!=null){%>
						document.getElementById('rawMaterials').value='<%=form.getRawMaterials()%>';	
						<%		} 
						if(form.getMedExamDate()!=null)	{%>
						document.getElementById('medExamDate').value='<%=sdf.format(form.getMedExamDate())%>'; 
						

					<%		}
					if (form.getResult()!=null){ %>
						document.getElementById('result').value='<%=form.getResult()%>';	
						<%		} 
						if (form.getSignSymtoms()!=null){%>
						document.getElementById('signSymtoms').value='<%=form.getSignSymtoms()%>';	
						<%		} 
						if (form.getTestResults()!=null){%>
						document.getElementById('testResults').value='<%=form.getTestResults()%>';	
						<%		}
						if (form.getReason()!=null){%>
						document.getElementById('reason').value='<%=form.getReason()%>';	
						<%		}
						if (form.getFitWork()!=null){%>
						document.getElementById('fitWork').value='<%=form.getFitWork()%>';	
						<%		}
						if(form.getResDate()!=null)	{%>
						document.getElementById('resDate').value='<%=sdf.format(form.getResDate())%>'; 
						

					<%		} %>
							
		}	 
			

			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			  <%if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status");   	%>
						jQuery.blockUI({ 
							theme:     true, 
							title:    ' Health Register Details', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
			 <% } %>
				loadValues();
			});
			function emptyCheck(){
				if (!document.getElementById("wkrName").value &&
					!document.getElementById("consName").value &&
					!document.getElementById("gender").value &&
					!document.getElementById("distransferDate").value &&
					!document.getElementById("jobNature").value &&
					!document.getElementById("medExamDate").value &&
					!document.getElementById("signSymtoms").value &&
					!document.getElementById("reason").value &&
					!document.getElementById("resDate").value &&
					!document.getElementById("fitWork").value &&
					!document.getElementById("testResults").value &&
					!document.getElementById("result").value &&
					!document.getElementById("rawMaterials").value &&
					!document.getElementById("distransfer").value &&
					!document.getElementById("depw").value &&
					!document.getElementById("age").value &&
					!document.getElementById("deptId").value 
					){
					event.preventDefault();
					alert('Please select at least one TextBox/Option.');
				}
			}
			
		</script>
	</head>
	
	<body >
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>HEALTH REGISTER</h3>  
				
				</div>
				<form name="saveForm" id="saveForm" action="saveHRAction.do" method="post">
				
				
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
				
				<br>
			 	<table width="100%">

				<table width="80%" border="0" cellspacing="1" cellpadding="" style="" class="midTable">
					<tr>
						<td width="25%" align="right" style="padding-right: 10px">Name of the Worker</td>
						<td width="25%"><input type="text"  name="wkrName"  id="wkrName" class="textBox" style="width: 150px !important;margin-top:10px;" placeholder="" /></td>
						<td width="25%" align="right" style="padding-right: 10px">Department</td>
						<td>
								<select id="deptId" name="deptId" class="input_field_medium" onchange="getRoasterDocotrsList('consultingDoctor',this.value)">
									<option value="">Select</option>
				<% 					try {
										
										ArrayList listOfIds =	(ArrayList)departmentByCondListHt.get("Ids");
										int id				=	0; 
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	departmentByCondListHt.get(id).toString();	%>
												<option value="<%=desc%>"> <%=desc%></option>					 
				<%							}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
								</select>
							</td>
						
						
					</tr>
						<tr>
						<td width="25%" align="right" style="padding-right: 10px">Name of the Contractor</td>
						<td width="25%"><input type="text"  name="consName"  id="consName" class="textBox" style="width: 150px !important;margin-top:10px;" placeholder="" /></td>
						<td width="25%" align="right" style="padding-right: 10px">Date of Birth</td>
						<td width="25%"><input type="text"  name="age"  id="age" class="input_field_medium validate[custom[custdate]] text-input datepicker" value=""/></td>
						
						
						</tr>
						
					<tr>
					<td width="25%" align="right" style="padding-right: 10px">Gender</td>
						<td width="25%" >
							<select name="gender" id="gender" style="margin-top:10px;" class="input_field_medium">
								<option value="">Select</option>							
								<option  value="Male">Male</option>
								<option  value="Female">Female</option>			
							</select>
						</td>
						<td width="25%" align="right" style="padding-right: 10px">Date Of Employment On Present Work </td>
						<td width="25%"><input type="text"  name="depw"  id="depw" readonly class="input_field_medium validate[custom[custdate]] text-input datepicker" value=""/></td>
													
					</tr>
					<tr>
					<td width="25%" align="right" style="padding-right: 10px"> Date of Leaving Or Transfer To Other Work</td>
						<td width="25%"><input type="text"  name="distransferDate"  id="distransferDate" readonly class="input_field_medium validate[custom[custdate]] text-input datepicker"  value=""/></td>
							<td>Reason For Discharge or Transfer</td>
							<td><textarea name="distransfer" class="input_field_medium validate[maxSize[250]]" id="distransfer" cols="40" rows="3" style="margin-top:10px;  " ></textarea></td>
					</tr>
					<tr>
						<td width="25%" align="right" style="padding-right: 10px">Nature Of Job Or Occupation</td>
						<td width="25%"><input type="text"  name="jobNature"  id="jobNature" class="textBox" style="width: 150px !important;margin-top:10px;" placeholder="" /></td>
						<td width="25%" align="right" style="padding-right: 10px"> Raw Materials Products Or By Products Likely To Be Exposed To </td>
						<td width="25%"><textarea name="rawMaterials" class="input_field_medium validate[maxSize[250]]" id="rawMaterials" cols="40" rows="3"  style="margin-top:10px;" ></textarea></td>
					</tr>
					
					<tr>
				
					<td align="left" colspan="4" style="padding-top: 20px;padding-left:20px"><h3><u>DATES OF MEDICAL EXAMINATION AND THE RESULTS THEREOF</u></h3></td><tr>
					<tr>
						<td width="25%" align="right" style="padding-right: 10px">Date</td>
						<td width="25%"><input type="text"  name="medExamDate"  id="medExamDate" readonly class="input_field_medium validate[custom[custdate]] text-input datepicker" value=""/></td>
						<td width="25%" align="right" style="padding-right: 10px">Result</td>
						<td width="25%">
							<select name="result" id="result" style="margin-top:10px;" >	
								<option value="">select</option>
								<option  value="fit">Fit</option>
								<option  value="unfit">Unfit</option>
							</select>
						</td>
						
					</tr>
					
					<tr>
					<td width="25%" align="right" style="padding-right: 10px"> Signs & Symptoms Observed During Examination </td>
						<td width="25%"><textarea name="signSymtoms" class="input_field_medium validate[maxSize[250]]" id="signSymtoms" cols="40" rows="3"  style="margin-top:10px;" ></textarea></td>
						<td width="25%" align="right" style="padding-right: 10px"> Nature Of Test And Results Thereof </td>
						<td width="25%"><textarea name="testResults" class="input_field_medium validate[maxSize[250]]" id="testResults" cols="40" rows="3"  style="margin-top:10px;" ></textarea></td>
					</tr>
					<tr>
						<td width="25%" align="right" style="padding-right: 10px"> If Declared Unfit For Work,State Period Of Suspension With The Reason </td>
						<td width="25%"><textarea name="reason" class="input_field_medium validate[maxSize[250]]" id="reason" cols="40" rows="3"  style="margin-top:10px;" ></textarea></td>
						<td width="25%" align="right" style="padding-right: 10px"> Whether Certificate Of Unfitness To The Worker </td>
						<td width="25%"><textarea name="fitWork" class="input_field_medium validate[maxSize[250]]"id="fitWork" cols="40" rows="3"  style="margin-top:10px;" ></textarea></td>
					</tr>
					
					<tr>
						<td width="25%" align="right" style="padding-right: 10px">Re-certified Fit To Resume Duty On</td>
							
						<td width="25%"><input type="text"  name="resDate"  id="resDate" readonly class="input_field_medium validate[custom[custdate]] text-input datepicker" value=""/></td>	</td>
					</tr>
						
					
					<tr>
						<th class="tblFooters" align="right" colSpan="2">
								<%	if(request.getAttribute("buttonText")!=null) {	
									if(request.getAttribute("buttonText").equals("update")) {   	%>
										
							<td>	<input name="update" type="submit" value="Update" id="update" onclick="set('saveHR');emptyCheck();"/></td>
									<%	}
									}else {   	%>
							<td>	<input name="save" type="submit" id="save" value="Save" onclick="set('saveHR');emptyCheck();"/></td>

									 <% 	}  %>
							<input type="hidden" name="dispatch" id="dispatch"/> 
							<input type="hidden" name="HealthRegisterId" id="HealthRegisterId"/> 
							<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
						</th>  
					</tr>
							 
				</table>						
			</table>
		</form>
				
			</div>
		</div>
	</body>
</html>