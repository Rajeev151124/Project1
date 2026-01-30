<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Vector"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.StringTokenizer"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="com.cgsl.neura.utility.AjaxAction" %>
<% Utility util = Utility.getInstance();%>

<jsp:useBean id="form" class="com.cgsl.neura.bean.MasterDepartmentTbl" scope="page" />
	<head>
		<script type="text/javascript" src="js/ajax.js"></script>
		<script>
		
	$('#search').live('click', function (event) {
			var empId = $('#employeeId').val();
			if(empId == 0 || empId==""|| empId=="null"){
				jQuery.blockUI({ 
							theme:     true, 
							title:    'Consultant Letterhead', 
							message:  'Please Select Consultant Name', 
							timeout:   2000 
						});
			}
		});	
	window.onload = function() {
		
		//alert(document.getElementById("employeeId").value);
		//printPatient()
	}		
	var docDeatils={};
	var queryString='';
	var  tempDocDetails='';
		function getdocdetails(a) {
				tempDocDetails=a.options[a.selectedIndex].text;
				if(tempDocDetails != 'Select'){
					var partDetails=tempDocDetails.split('-');
					console.log(partDetails[3]);
				 docDeatils={
					firstName:partDetails[0],
					middleName:partDetails[1],
					mobileNo:partDetails[2],
					desc:partDetails[3],
					qualification:partDetails[4],
					regNo:partDetails[5]
				}
				}
			}
function printDocDetails(){
	if(tempDocDetails !='Select'){
		queryString = 'demo =&'+'firstName1='+docDeatils.firstName+'&middleName='+docDeatils.middleName+'&mobileNo='+docDeatils.mobileNo+'&desc='+docDeatils.desc+'&qualification='+docDeatils.qualification+'&regNo='+docDeatils.regNo;
	window.open('administration/consultantLetterheadResult.jsp?'+queryString,'windowOpenTab', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
	
	}
	
}			

			
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
				   <h3>Consultant Letterhead</h3>    
				</div>
				<form name="assignForm" id="assignForm" action="" method="post">
					<table width="100%">								
						<tr>
							<td width="50%" align="right">Consultant Name <span class="mandatory">*</span></td>
							<td align="left" >
							<select name="employeeId" id="employeeId" class="input_field_mdropdown validate[required]" onchange=getdocdetails(this)>
							
							<!-- <td width="50%"><select class="input_field_mdropdown validate[required]" id="employeeId" name="employeeId" onchange="getDepartmentFromEmployeeConsultant(this.value,'departmentId')"> -->
								<option value="">Select</option>
								<% try{
												Hashtable ht= util.getDepartmentFromEmployeeConsultant();
												ArrayList listOfIds =(ArrayList)ht.get("Ids");
												int id=0; String desc=""; String fullName;String mobileNo;String departmentDesc; int contId=0;
												//int id=0; int contId=0;
												if(listOfIds!=null){
													for(int i=0;i< listOfIds.size();i++){
														id = Integer.parseInt(listOfIds.get(i).toString());
														desc = ht.get(id).toString();%>
														<option value="<%=id%>"><%=desc%></option>
										<% 			} 
												}
											}catch(Exception ex){} %>
										</select>&nbsp;
							<!--<input type="submit" name="search" id="search" value="Search" onclick="removeAssignValidations();set('searchEmployeeToAssign');"/>-->
					<input type="button" id="search" name="print" value="Print" onclick="printDocDetails()">
							</td>
						</tr>
						
					</table>
				</form>
			</div>
		</div>
	</body>