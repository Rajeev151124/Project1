<%@ page import="java.util.Date"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.utility.Utility"%>
<%@ page import="com.cgsl.neura.hrutility.HrUtility" %>
<% SimpleDateFormat upSdf=new SimpleDateFormat("dd/MM/yyyy"); %>

<%	HrUtility util = HrUtility.getInstance(); 
	Utility util1			= 	Utility.getInstance();
	SimpleDateFormat sdf1   =   new SimpleDateFormat("dd/MM/yyyy");
	//SimpleDateFormat sdf2	=	new SimpleDateFormat(util1.getDateFormat());
	SimpleDateFormat sdf3   =   new SimpleDateFormat("MMM/yyyy");
	Date date				=	new Date();
	ArrayList list	=	new ArrayList();
%>

	<head>
		<script type="text/javascript">	
		
		$(document).ready(function(){
			$("#lettersForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});	
<%	if(request.getAttribute("status") != null) {
					String status 			=	(String) request.getAttribute("status");   
                    System.out.println(status);					%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Employee Personal Letters', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
			   <%	}%>			
			
			<%if(request.getAttribute("empId")!=null){
				String letters = "";
				if(request.getAttribute("Letter")!=null){
					letters = request.getAttribute("Letter").toString();
				}
				String id = request.getAttribute("empId").toString(); %>
				
				printFile1('<%=id%>', '<%=letters%>');
	<%		}  %>	
			
		});
			
		
		/*function printFile1(recId, letters){ 
			var wind1="";
			//wind1 = window.open("Prints/Payment"+recId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
			wind1 = window.open("Prints/Letters"+recId+".pdf","Report1","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
			wind1.window.focus();*/
	function printFile1(recId, letters) {
    var timestamp = new Date().getTime();
    var wind1 = window.open("Prints/Letters/"+letters+recId+".pdf", "Report1", "toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
    wind1.window.focus();
}

		
		$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#employeeId" ).autocomplete({
					minLength: 3,
					source: "hrAjaxAction.do?dispatch=searchEmployeeDetails",
					open: function(event, ui) {
					$(this).autocomplete("widget").css({
						"width": 600
					});					
					},
					select: function( event, ui ) {
						$(" #employeeId").val( ui.item.id );												
						document.getElementById("employeeId").readOnly=true;
					//call();
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("employeeId").value='';													
							return false;
						}
					}
				}).keyup(function() {
					var isValid = false;
					for (i in validOptions) {
						if (validOptions[i]==(this.value.slice(-1))) {
							isValid = true;
						}
					}
					if (isValid) {
						this.value = previousValue
					} else {
						previousValue = this.value;
					}
				}).data( "uiAutocomplete" )._renderItem = function( ul, item ) {
					return $( "<li>" )
					.append( "<a>" + item.id + "-" + item.name +"</a>" )
					.appendTo( ul );
					
				};	
				
			});
			
			
			
			function  selectLetter(target) {
				employeeId = document.getElementById("employeeId").value ;
				empLetters = document.getElementById("empLetters").value ;
				
					if(employeeId && document.getElementById("empLetters").value) {
						var queryString 	= 	"";							
						queryString 		= 	queryString +"&receiptId="+employeeId;   
						
						if(empLetters == 'salarySlip') {							
							document.lettersForm.dispatch.value	=	target;
							document.lettersForm.submit();
						} else if(empLetters == 'appointment') {
							
							document.lettersForm.dispatch.value	=	target;
							document.lettersForm.submit();							
						}else if(empLetters == 'exitInterview') {
							
							window.open('hr/exitInterview.jsp?'+queryString,'','width=750,height=900');	
							window.focus();	
						}else if(empLetters == 'offerLetter') {
							document.lettersForm.dispatch.value	=	target;	
							document.lettersForm.submit();
						}else if(empLetters == 'releaving') {
							document.lettersForm.dispatch.value	=	target;
							document.lettersForm.submit();
						}else if(empLetters == 'experienceLetter') {
							document.lettersForm.dispatch.value	=	target;
							document.lettersForm.submit();
						}else if(empLetters == 'noDue') {
							document.lettersForm.dispatch.value	=	target;
							document.lettersForm.submit();
						}/* else if(empLetters == 'trainingCard') {
							alert("trainingCard");
							window.open('hr/trainingCard.jsp?'+queryString,'','width=750,height=900');	
							window.focus();	
						} */
						
					} 
				
			}
	
		</script>
	</head>
	<body id="dt_example">
		<div id="content">
			<div id="wrapper">
				<div style="" id="titletxt">
				<h3>Employee Personal Letters</h3>
				</div>
				<form id="lettersForm" name="lettersForm" action="empPersonalLettersAction.do" method="post">
					<div id="container">
						<div>
							<table >
								<tbody>
									<tr>
									<td>Employee Id</td>
									<td><input type="text" name="employeeId" id="employeeId" /></td>
										<td width="25%" align="centre">Employee Letters<span class="mandatory">*</span></td>
										<td align="left">
											<select  id="empLetters" name="empLetters" class="input_field_mdropdown validate[required]" >
												<option value="">Select</option>
												<option value="appointment">Appointment Letter</option>	
												<option value="releaving">Releaving Letter</option>	
												<option value="exitInterview">Exit Interview Letter</option>	
												<option value="offerLetter">Offer Letter</option>	
												<option value="experienceLetter">Experience Letter</option>	
												<option value="noDue">No Due Forms</option>	
												<option value="salarySlip">Salary Slip</option>	
											<!-- 	<option value="trainingCard">Training Card</option>	 -->
											</select>
										</td>
										<td><input type="button" id="search" name="search" value="Search" onclick="selectLetter('getRequiredLetter')"/></td>
									</tr>
								</tbody>
							</table>					
						</div>
						
					</div>						
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="empLetterId" id="empLetterId"/>				
				</form>
			</div>
		</div>
			
	</body>