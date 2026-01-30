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
				SimpleDateFormat  sdf2 	=   new SimpleDateFormat("dd/MM/yyyy HH:mm");	
				String empName		    =	"";
				Date dt			        = new Date();
				String department		=	"";
				String designation		=	"";				
				String empId			=	"";				
				String amount			=	"";	
				EmpSalaryDetailsTbl salBean = null;	
				double amt				=	0;			
			

				String mode				=	"";
				String bank				=	" ";
				String num				=	"";
				;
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
					System.out.println("-------sal 123 ---** bean "+salBean);
				 }				 
				 
			
				if(salBean != null) {
					
					 if(salBean.getEmployeeProfDetailsTbl()!=null){
						 empName				=	salBean.getFirstName().toUpperCase();
					System.out.println("--------emp name -------"+empName);	
					 }
					 if(salBean.getGrandTotal()!=null){
						 amt				=	salBean.getGrandTotal();
					System.out.println("--------ee  amount-------"+amt);
					 }
					  if(salBean.getEmployeeProfDetailsTbl().getMasterHrDepartmentTbl()!=null){
						  department				=	salBean.getEmployeeProfDetailsTbl().getMasterHrDepartmentTbl().getDeptHrDesc();
					System.out.println("--------ee  amount-------"+amt);
					 }
					  if(salBean.getEmployeeProfDetailsTbl().getMasterDesignationTbl()!=null){
						  designation				=	salBean.getEmployeeProfDetailsTbl().getMasterDesignationTbl().getDesignDesc();
					System.out.println("--------ee  amount-------"+amt);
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
						<tr>
							<td align="right">
							Date : <%= sdf1.format(dt)%>
							</td>
						</tr>
					
					<tr>					
					   <td align="center">
					      TO WHOM SO EVER IT MAY CONCERN
					   </td>
					</tr>
				
					  <tr>					
					    <td align="center">
					       <u> <b>Salary Certificate</b></u>
					    </td>
					  </tr>
					  
					  <tr>
					    <td>
					  		This is to certify that Mr/MS <b> <%=empName%> </b> is currently working with our organization in the position of <b> <%=designation %> </b> in the department of <b> <%=department%> </b>. He/she is employed with us since <%=sdf1.format(dt)%>
					  	</td>
					  </tr>
					<br></br>					
			<tr><td align="centre">	He/she withdraws a monthly salary as below:</td></tr>
					
					</br>
					<tr><td>Basic Salary: Rs <%=amt%>/-</td></tr>
					<tr><td>Other Allowances (HRA + Convince +Spl. Allowance +Other Allowance ): Rs<%=amt%>/-</td></tr>
					<tr><td>----------------------------------------------------------------</td></tr>
					<tr><td>Monthly Gross Salary  Rs <%=amt%>/-</td></tr>
					
					
					
					<br>
					<br>
					
					<tr><td>This letter is issued on behalf of the employees personal  request .</td></tr>
					
					<tr><td>Thanking You <br>Regards <br >For Company Name . </td> 

					</tr>
					<br>
					<br>
					
					<tr><td>Manager -HR<td></tr>
					</table>
					
		
							
			
						
			</div>
		</div> 
	</body>	
