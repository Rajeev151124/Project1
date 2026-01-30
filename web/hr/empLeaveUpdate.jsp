<%@page import="java.text.SimpleDateFormat"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.hrutility.HrUtility" %>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<%@ page import="com.cgsl.neura.hrBean.EmpMonthAttendanceTbl" %>
<jsp:useBean id="levForm" class="com.cgsl.neura.hrBean.EmpMonthAttendanceTbl" scope="page" />
<% HrUtility util = HrUtility.getInstance(); 
   UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");

   SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");

   %>
 
	<head>
		
		
		<link href="css/tab.webfx.css " type="text/css" rel="stylesheet">
	
		<style>
			A:link {color:black;}
			A:visited {color:black;}
			A:active {color:black;}
			A:hover {color: red;}
		</style>
		
		<script>
		
		
		$(document).ready(function() {
			<% if(request.getAttribute("status")!=null){
					String status =(String)request.getAttribute("status");%>
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Employee Leaves', 
						message:  '<%=status%>', 
						timeout:   2000 
					});
				<%  } %>
			});

		$(function() {
			var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
			previousValue = "";
			$( "#empLevId" ).autocomplete({
				minLength: 3,
				source: "employeeLeaveAction.do?dispatch=searchEmployeeLeaveDetails",
				open: function(event, ui) {
				$(this).autocomplete("widget").css({
					"width": 600
				});					
				},
				select: function( event, ui ) {
					$("#empLevId").val( ui.item.id );												
					document.getElementById("empLevId").readOnly=true;
					$("#empLevName").val( ui.item.name );
					document.getElementById("empLevName").readOnly=true;
					$("#casualLeave").val( ui.item.casualLeave );												
					document.getElementById("casualLeave").readOnly=true;
					$("#sickLeave").val( ui.item.sickLeave );
					document.getElementById("sickLeave").readOnly=true;
					$("#compOff").val( ui.item.compoff );
					document.getElementById("compOff").readOnly=false;						
					return false;
				},
				change: function( event, ui ) {
					if(ui.item==null){
						document.getElementById("empLevId").value='';
						document.getElementById("empLevName").value='';
					//	document.getElementById("empLevName").value='';   earnLeave
						document.getElementById("casualLeave").value='';
						document.getElementById("sickLeave").value='';
						document.getElementById("compOff").value='';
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

			$(function() {
				$('#levStartDate').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
					yearRange: "-100:+0"
			   });
			   
			   $('#levEndDate').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
					yearRange: "-100:+0"
			   });
		   });
		   
			
	    function setLevDts(target){
					
			if(document.getElementById("empLevId").value==''){
					jQuery.blockUI( { 
						theme:     true, 
						title:    ' Leave Details', 
						message:  'Please Select Employee Id', 
						timeout:   2000 
					});
					return false;
			}
		   if(document.getElementById("empLevId").value){
			  document.levperForm.dispatch.value=target;
			  document.levperForm.submit();
			}else{
			  return false;
		    }
		} 

	   
			function getLevDts(){									
			<%			
					    if (request.getAttribute("empLevBean")!= null) { 
					    	levForm =	(EmpMonthAttendanceTbl)request.getAttribute("empLevBean");
							if(levForm.getEmployeeProfDetailsTbl().getEmployeeId()!=null){%>
								document.getElementById("empLevId").value='<%=levForm.getEmployeeProfDetailsTbl().getEmployeeId()%>'
					<%		}else{%>
								document.getElementById("empLevId").value='';
					<%		} %>
					<%		String fullName	=	"";
							fullName = util.getEmpFullName(levForm.getEmployeeProfDetailsTbl());
								  %>
							document.getElementById("empLevName").value	=	'<%=fullName%>';									
					<%		if(levForm.getSl()!=null){%>
								document.getElementById("sickLeave").value='<%=levForm.getSl()%>'
					<%		}else{%>
								document.getElementById("sickLeave").value='';
					<%		}if(levForm.getCl()!=null){%>
								document.getElementById("casualLeave").value='<%=levForm.getCl()%>'
					<%		}else{%>
								document.getElementById("casualLeave").value='';
					<%		}if(levForm.getEmpAttendanceId()!=null){%>
								document.getElementById("leaveEmpId").value='<%=levForm.getEmpAttendanceId()%>'
					<%		}else{%>
								document.getElementById("leaveEmpId").value=''
					<%		} %>
					
					<%	 } else{%>
			
							<%	}%>
			}
			
			function clearId(){
				document.getElementById("empLevId").value='';
				document.getElementById("empLevId").readOnly=false;
			}
	</script>
		
	</head>
	<body>	
	<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Employee Leaves Earned</h3>
				</div>
		<form name="levperForm" id="levperForm"  method="post" action="timeManagementAction.do">	
									<table width="100%" border="0">
										<tr>
											<td colspan="11"> 
												
												
												<table width="100%" border="0">
													<tr>
														<td width="10%" align="right">Employee Id<span class="mandatory">*</span></td>
														<td width="20%"><input type="text" id="empLevId" name="empLevId" size="15" >
														<input type="button" width="10" id="clear" name="clear" value="Clear" onClick="clearId();"></td>
														<td  width="5%" align="right">Employee Name </td>
														<td width="5%"align="left"><input type="text" id="empLevName" name="empLevName" readOnly></td>
													</tr>		
																																					
													
													<tr> 
													<!--	<td  width="25%" align="right">Earned Leave</td>
														<td  width="15%" ><input type="text" size="5" id="earnedLeave" name="earnedLeave"/></td> -->
														<td width="15%" align="right">Comp-off</td>
														<td align="left"><input type="text" size="5" id="compOff" name="compOff" /></td>
													
														<td width="15%" align="right">Sick Leave</td>
														<td align="left"><input type="text" size="5" id="sickLeave" name="sickLeave" readOnly/></td>
														
														<td width="10%" align="right">Casual Leave</td>
														<td align="left"><input type="text" size="5" id="casualLeave" name="casualLeave" readOnly/></td>
													</tr>
													<tr>
														<td colspan="100" align="right">
															<input type="button" width="10" id="Update" name="Update" value="Update" onClick="setLevDts('updateLeavesOfEmployee');">
														</td>
													</tr>
												</table>
											</td>
										</tr>										
									</table>
									<input type="hidden" id="leaveEmpId" name="leaveEmpId" />
										<input type="hidden" id="dispatch" name="dispatch" />
								</form>
							
		
	</body>