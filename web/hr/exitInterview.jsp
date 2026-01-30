<%@ page import="com.cgsl.neura.bean.PatientDetailsTbl"%>
<%@ page import="com.cgsl.neura.hrBean.EmpSalaryDetailsTbl"%>
<%@ page import="java.util.HashMap"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.*" %>
<%@ page import="java.text.DecimalFormat"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="java.util.Date"%>

<% DecimalFormat df     	= 	new DecimalFormat("#0.00");%>
<%Utility util = Utility.getInstance();%>
<style>
.amount1{
padding-right:70px;
}
</style>
	<script>
		$(document).ready(function(){ 
			
			$("#lettersForm").validationEngine({autoHidePrompt:true, autoHidePromptDelay:1000});
		});			
		
	</script>
	<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
	<script>
			window.onload = function() {
	<%			SimpleDateFormat  sdf  	=   new SimpleDateFormat(util.getDateFormat());	
				SimpleDateFormat  sdf1 	=   new SimpleDateFormat("dd-MMM-yy");
				SimpleDateFormat  sdf3 	=   new SimpleDateFormat("dd-MM-yy");
				SimpleDateFormat  sdf2 	=   new SimpleDateFormat("dd/MM/yyyy HH:mm");	
				String empName		    =	"";
				Date dt			        = new Date();
				String department		=	"";
				String designation		=	"";				
				String empId			=	"";				
				String amount			=	"";	
				EmpSalaryDetailsTbl salBean = null;	
				double amt				=	0;			
			    String doj = "";
                Date enddate = null;
				 Date startdate= null;
				String mode				=	"";
				String bank				=	" ";
				String num				=	"";
				String mobile			=	"";
				long id					=	0;
				String gender			=	"";
				String receiptNo		=	"";
				String age				=	"";
				String payDate			=	"";
				String patientId		=	"";
		//		PatientDetailsTbl  bean	=	null; 
				
				String fromStation ="";
				String toStation = "";
				 String mole1	= "";
				 String mole2 	= "";
				 String gendt = "";
				 String reportStation = "";
				 
				 if(request.getParameter("receiptId")!=null && !request.getParameter("receiptId").equals("")){
					 
					 empId  =	request.getParameter("receiptId");					 
					 
					 salBean	=	(EmpSalaryDetailsTbl)util.getObject("EmpSalaryDetailsTbl", "employeeProfDetailsTbl", empId, 0, 0);
				 }				 
				 
			
				if(salBean != null) {
					
					 if(salBean.getEmployeeProfDetailsTbl()!=null){
						 empName				=	salBean.getFirstName().toUpperCase();
					 }
					 if(salBean.getGrandTotal()!=null){
						 amt				=	salBean.getGrandTotal();
					 }
					  if(salBean.getEmployeeProfDetailsTbl().getMasterHrDepartmentTbl()!=null){
						  department				=	salBean.getEmployeeProfDetailsTbl().getMasterHrDepartmentTbl().getDeptHrDesc();
					 }
					  if(salBean.getEmployeeProfDetailsTbl().getMasterDesignationTbl()!=null){
						  designation				=	salBean.getEmployeeProfDetailsTbl().getMasterDesignationTbl().getDesignDesc();
					 }
					 if(salBean.getEmployeeProfDetailsTbl()!=null){
						  doj				=	salBean.getEmployeeProfDetailsTbl().getDateOfJoining().toString();
					 }
					 if(salBean.getEndDate()!=null){
						  enddate				=	salBean.getEndDate();
				    }
					if(salBean.getStartDate()!=null){
						  startdate				=	salBean.getStartDate();

				    }
				}
				%>
				window.print();
			}
	
		</script>
	
	
	
	
	<body >
		<div id="content" >            
			<div id="wrapper" style="overflow:scroll;width:100%;overflow:auto">
				<div style="" id="titletxt">				
				</div>	
				<table width="100%" border="0">
					<tr><td><u><%=util.getHospitalFullName()%></u></td></tr>
					<tr><td align="centre">(<%= util.getStreetAddress() +" "+ util.getMainAddress() %>)</td></tr>
					<tr><td><u>EXIT INTERVIEW</u></td></tr>
				</table>
						<tr>
					<p>This exit interview survey focuses on the issues that come into play when an employee decides to leave the company. The survey will help employees understand the factors that are involved. It focuses on issues dealing with the manager, Job, and overall satisfaction.</p></tr>
			
				</div>
	 <div>
		<table width="100%" border="0">
			<tr>
				<td>Employee Name: </td>
				<td><%=empName%></td>
				<td>Ecode :</td>
				<td><%=empId%></td>
			</tr>
			<tr>
				<td>Department: </td>
				<td><%=department%></td>
				<td>Designation :</td>
				<td><%=designation%></td>
			</tr>
			<tr>
				<td>Date of Joining: </td>
				<%if(startdate!=null){%>
				<td><%=sdf3.format(startdate)%></td>
				<%}else{%>
				<td></td>
				<%}%>
				<td>Date of Leaving :</td>
				<%if(enddate!=null){%>
				<td><%=sdf3.format(enddate)%></td>
				<%}else{%>
				<td></td>
				<%}%>
			</tr>
			<tr>
				<td>Date of Releaving: </td>
				<%if(enddate!=null){%>
				<td><%=sdf3.format(enddate)%></td>
				<%}else{%>
				<td></td>
				<%}%>
			</tr>
			</table>
			
			
		<table>
			<tr><td>____________________________________________________________________</td></tr>
			<tr><td><p><b>Please place X mark beside your leaving the job</b></p></td></tr>	
			
		</table>
	</div>
	
	<div>
		<table width="100%" border="1" cellspacing="0">
			<tr>
				<td><b>Reason </b></td>
				<td><b>Rating</b></td>
				<td><b>Reason</b></td>
				<td><b>Rating</b></td>
			</tr>
			<tr>
				<td>Better Prospects </td>
				<td></td>
				<td>Dissatisfied with type of Work</td>
				<td></td>
			</tr>
			<tr>
				<td>Dissatisfied with Pay </td>
				<td></td>
				<td>Work Pressure</td>
				<td></td>
			</tr>
			<tr>
				<td>Family Reasons</td>
				<td></td>
				<td>Dissatisfied with supervisor</td>
				<td></td>
			</tr>
			<tr>
				<td>Health Reasons </td>
				<td></td>
				<td>Education</td>
				<td></td>
			</tr>
			<tr>
				<td>Relocation </td>
				<td></td>
				<td>Growth Opportunities</td>
				<td></td>
			</tr>
			
		</table>
		
		<div>
	    <tr>
			<td><p><b>Please rate your supervisor using this scale:</b></p></td></tr>
		<tr> 
		<td>	1 Always  </td>
		<td>	2 Usually </td>
		<td>	3 Seldom  </td>
		<td>	4 Never	  </td>
		
		</tr>
		</div>
		
		
		<table width="100%" border="1" cellspacing="0">
			<tr>
				<td><b>Reason </b></td>
				<td><b>Rating</b></td>
				<td><b>Reason</b></td>
				<td><b>Rating</b></td>
			</tr>
			<tr>
				<td>Resolved complaints and concerns promptly </td>
				<td></td>
				<td>Built Team work</td>
				<td></td>
			</tr>
			<tr>
				<td>Encouraged cooperation </td>
				<td></td>
				<td>Coached, trained and developed you</td>
				<td></td>
			</tr>
			<tr>
				<td>Recognized Accomplishments</td>
				<td></td>
				<td>Clearly communicated expectations</td>
				<td></td>
			</tr>
			
			
		</table>
	</div>
	<div>
	<p>	What did you like most about your last job?</p>
	<br>
	<p>	What did you like least about your last job?</p>
	<br>
	<p>	Would you be open to the idea of returning to our company? Why/Why not?</p>
	<br>
	<p>	Do you think the company lives up to its values? __Yes __No</p>
	<br>
	<p>	Any Comments you would like to give:</p>
	
	</div>
	
	
	<div>
	
					<table align="right" border="0">
					<tr><td >Employee Signature</td></tr>
					</table>
					<table align="left" border="0">
					<tr><td>Summary of the Interviewer</td></tr>
					</br></br></br></br></br>
					</table>
					<table align="right" border="0">
					<tr><td>Signature of the Interviewer </td></tr>
					</table>
	</div>
	
		</div> 
	</body>	
