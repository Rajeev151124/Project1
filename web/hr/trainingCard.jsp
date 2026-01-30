<%@page import="java.text.SimpleDateFormat"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.hrutility.HrUtility" %>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<%@ page import="com.cgsl.neura.hrBean.TrainingCardTbl" %>
<jsp:useBean id="form" class="com.cgsl.neura.hrBean.TrainingCardTbl" scope="page" />

<% HrUtility util = HrUtility.getInstance(); 
   UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
   SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
%>
 
	<head>
		<link href="css/tab.webfx.css " type="text/css" rel="stylesheet">
		<script type="text/javascript" src="js/validations.js"></script>
		<script type="text/javaScript" src="js/ajax.js"></script>
		<script src="js/jquery.ui.timepicker.js"></script>
		<style>
			A:link {color:black;}
			A:visited {color:black;}
			A:active {color:black;}
			A:hover {color: red;}
		</style>
		<script>
		$(document).ready(function() {
			getDts();
			$("#trainingForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
			
			<%	if(request.getAttribute("empId")!=null){
						String	empId	=	request.getAttribute("empId").toString(); %>
						document.getElementById('employeeId').value	=	'<%=empId%>';	
			<%	}if(request.getAttribute("empName")!=null){
						String empName	=	(String)request.getAttribute("empName");%>
						document.getElementById('employeeName').value	=	'<%=empName%>';	
			<%	}if(request.getAttribute("dep")!=null){
						String	dep	=	(String)request.getAttribute("dep");%>
						document.getElementById('dept').value	=	'<%=dep%>';	
			<%	}if(request.getAttribute("design")!=null){
						String	design	=	(String)request.getAttribute("design");%>
						document.getElementById('designation').value	=	'<%=design%>';
			<%	}if(request.getAttribute("dojoin")!=null){
						String dojoin	=	(String)request.getAttribute("dojoin");%>
						document.getElementById('doj').value	=	'<%=dojoin%>';	
			<%	}%>
			
			<% if(request.getAttribute("status")!=null){
					String status =(String)request.getAttribute("status");%>
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Training Card', 
						message:  '<%=status%>', 
						timeout:   2000 
					});
				<%  } %>
		});

		$(function() {
			var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
			previousValue = "";
			$("#employeeId").autocomplete({
				minLength: 3,
				source: "trainingCardAction.do?dispatch=searchEmpTraining",
				open: function(event, ui) {
				$(this).autocomplete("widget").css({
					"width": 600
				});					
				},
				select: function( event, ui ) {
					$("#employeeId").val( ui.item.employeeId );												
					document.getElementById("employeeId").readOnly=true;
					$("#employeeName").val( ui.item.employeeName );
					document.getElementById("employeeName").readOnly=true;
					$("#dept").val( ui.item.dept );												
					document.getElementById("dept").readOnly=true;
					$("#designation").val( ui.item.designation );
					document.getElementById("designation").readOnly=true;
					$("#doj").val( ui.item.doj );
					$("#designationId").val( ui.item.designId );
					$("#deptId").val( ui.item.deptHrId );
					document.getElementById("doj").readOnly=false;						
					return false;
				},
				change: function( event, ui ) {
					if(ui.item==null){
						document.getElementById("employeeId").value='';
						document.getElementById("employeeName").value='';					
						document.getElementById("dept").value='';
						document.getElementById("designation").value='';
						document.getElementById("doj").value='';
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
				.append( "<a>" + item.employeeId + "-" + item.employeeName +"</a>" )
				.appendTo( ul );
			};	
		});
	    
		function clearId(){
			document.getElementById("employeeId").value='';
			document.getElementById("employeeId").readOnly=false;
		}
		
		function set(target){
			document.trainingForm.dispatch.value	=	target;
			document.trainingForm.submit();
		}
		
		function addRow(){
			var mlastRow=document.getElementById('addRowId').rows.length-1;
			var tbl = document.getElementById('addRowId');
			var lastRow = tbl.rows.length;
			// if there's no header row in the table, then iteration = lastRow + 1
			if(lastRow < 50){
			//if(lastRow < 7){
				var iteration = lastRow-1;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
				$(row).addClass('hder');
				if(mlastRow==-1) {
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode('S.No.');
					cell0.appendChild(textNode);
					
					var cell1 = row.insertCell(1);
					var textNode = document.createTextNode('Date of Training');
					cell1.appendChild(textNode);
					
					var cell2 = row.insertCell(2);
					var textNode = document.createTextNode('Time');
					cell2.appendChild(textNode);
					
					var cell3 = row.insertCell(3);
					var textNode = document.createTextNode('Location');
					cell3.appendChild(textNode);
					
					var cell4 = row.insertCell(4);
					var textNode = document.createTextNode('Topics');
					cell4.appendChild(textNode);
					
					var cell5 = row.insertCell(5);
					var textNode = document.createTextNode('Trainer');
					cell5.appendChild(textNode);
					
					var cell6 = row.insertCell(6);
					var textNode = document.createTextNode('Remarks');
					cell6.appendChild(textNode);
					
					var iteration = 0;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('trainTblLength').value=iteration;
				if(mlastRow>=0){
					// create a new cell   --0 type of text field
					var cell0 = row.insertCell(0);
					var el1 = document.createElement('input');
						el1.type = 'text';
						el1.name = 'sno' + iteration;
						el1.id 	 = 'sno' + iteration;
						cell0.appendChild(el1);	
						
					// create a new cell   --1 text field value
					var cell1 = row.insertCell(1);
					var el2 = document.createElement('input');
						el2.type = 'text';
						el2.name = 'trainDate' + iteration;
						el2.id = 'trainDate' + iteration;
						el2.placeholder	="DD/MM/YYYY"
						el2.size = '8';
						el2.className	=	"input_field_medium validate[optional,custom[custdate],future[#trainDate"+iteration+"],past[now]] text-input datepicker";  
						cell1.appendChild(el2);
					// create a new cell   --3 //text filed size  
					var cell2 = row.insertCell(2);
					var el3 = document.createElement('input');
					el3.type = 'text';
					el3.name = 'time' + iteration;
					el3.id = 'time' + iteration;
					el3.placeholder	="hh:ss"
					el3.className	=	"input_field_medium validate[optional,custom[onlyNumbers],maxSize[40]]";											
					cell2.align	=	'center'
					cell2.appendChild(el3);	
					// create a new cell   --4 //text field validation 
					var cell13 		= 	row.insertCell(3);
					var el4 		= 	document.createElement('input');
					el4.type		=	'text';
					el4.name 		= 	'location' + iteration;
					el4.id 			= 	'location' + iteration;
					el4.className	=	"input_field_medium validate[optional,custom[onlyLetterSp],maxSize[40]]";												
					cell13.align	=	'center'											
					cell13.appendChild(el4);
					// create a new cell   --5 //text field validation 
					var cell14 		= 	row.insertCell(4);
					var el5 		= 	document.createElement('input');
					el5.type		=	'text';
					el5.name 		= 	'topics' + iteration;
					el5.id 			= 	'topics' + iteration;										
					cell14.align	=	'center'	
					cell14.appendChild(el5);
					
					var cell15 		= 	row.insertCell(5);
					var el6 		= 	document.createElement('input');
					el6.type		=	'text';
					el6.name 		= 	'trainer' + iteration;
					el6.id 			= 	'trainer' + iteration;										
					cell15.align	=	'center'	
					cell15.appendChild(el6);
					
					var cell16 		= 	row.insertCell(6);
					var el7 		= 	document.createElement('input');
					el7.type		=	'text';
					el7.name 		= 	'remarks' + iteration;
					el7.id 			= 	'remarks' + iteration;										
					cell16.align	=	'center'	
					cell16.appendChild(el7);
					trainDynamicCal(iteration);
					$('#trainingForm').validationEngine();
				}
			}else{
				jQuery.blockUI({ 
					theme:     true, 
					title:    'Training Card', 
					message:  'Can Not Allow More Than 50 Rows ', 
					timeout:   2000 
				});
			}	
		}
		
		
		function trainDynamicCal(iteration) {
			$('.datepicker').live('focus', function(){
				$('#trainDate'+iteration).datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
					yearRange: "-100:+0"
				});
			});
		}
		
		
		

		function getDts(){									
			<%	if(request.getAttribute("formBean")!=null){							
					ArrayList formBean =(ArrayList)request.getAttribute("formBean");						
						if(formBean!=null && formBean.size()>0){
							Iterator mit = formBean.iterator();
								int k = 0;
								while(mit.hasNext()){
									TrainingCardTbl empBean	=	(TrainingCardTbl)mit.next();%>
									addRow();
			<%							if(empBean.getDot()!=null){%>
										document.getElementById("sno<%=k%>").value = '<%=k+1%>';
										document.getElementById("trainDate<%=k%>").value	 =	'<%=sdf.format(empBean.getDot())%>';
			<%						}if(empBean.getTiming()!=null){%>
										document.getElementById("time<%=k%>").value	 =	'<%=empBean.getTiming()%>';
			<%						}if(empBean.getLocation()!=null){%>
										document.getElementById("location<%=k%>").value	 =	'<%=empBean.getLocation()%>';
			<%						}if(empBean.getTopic()!=null){%>
										document.getElementById("topics<%=k%>").value	 =	'<%=empBean.getTopic()%>';
			<%						}if(empBean.getTrainer()!=null){%>
										document.getElementById("trainer<%=k%>").value	 =	'<%=empBean.getTrainer()%>';
			<%						}if(empBean.getRemarks()!=null && !empBean.getRemarks().equals("")){ %>												
										document.getElementById("remarks<%=k%>").value =  '<%=empBean.getRemarks()%>';
			<%						}  %>
			<%				 k++;
								}   } 
						}%>	
		}
		
		
		
		<%-- function loadValues() {
			<%		if(request.getAttribute("formBean") != null) {
						form 	=	(TrainingCardTbl) request.getAttribute("formBean");
					} if(form.getEmployeeProfDetailsTbl() != null) { %>
						$("#employeeId").val('<%=form.getEmployeeProfDetailsTbl().getEmployeeId()%>');
						$("#employeeName").val('<%=form.getEmployeeProfDetailsTbl().getFirstName()+form.getEmployeeProfDetailsTbl().getLastName()%>');
			<%		} if(form.getMasterDesignationTbl() != null) { %>	
						$("#designation").val('<%=form.getMasterDesignationTbl().getDesignDesc()%>');
			<%		}if(form.getMasterHrDepartmentTbl() != null) { %>	
						$("#dept").val('<%=form.getMasterHrDepartmentTbl().getDeptHrDesc()%>');
			<%		}if(form.getDoj() != null) { %>	
						$("#doj").val('<%=form.getDoj()%>');
			<%	} 
		} %>
	 }
		 --%>
	</script>
		
	</head>
	<body>	
	<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Training Card</h3>
				</div>
		<form name="trainingForm" id="trainingForm"  method="post" action="trainingCardAction.do">	
			<table width="100%" border="0">
				<tr>
					<td colspan="11"> 
						<table width="100%" border="0">
							<tr>
								<td width="20%" align="center">Employee Id<span class="mandatory">*</span></td>
								<td width="20%" align="left"><input type="text" id="employeeId" name="employeeId" size="15" >
								<input type="button" width="10" id="clear" name="clear" value="Clear" onClick="clearId();"></td>
								<td  width="10%" align="left">Employee Name </td>
								<td align="left"><input type="text" id="employeeName" name="employeeName" readOnly></td>
							</tr>	
							<tr> 
								<td align="center">Department</td>
								<td align="left"><input type="text"  id="dept" name="dept" /></td>
							
								<td align="left">Designation</td>
								<td align="left"><input type="text"  id="designation" name="designation" readOnly/></td>
								
								<td align="left">DOJ</td>
								<td align="left"><input type="text" id="doj" name="doj" readOnly/></td>
							</tr>
							<tr >
								<td colspan="100" align="right">									
									<input type="button" width="10" id="add" name="add" value="Add Row" onclick="addRow()" >
								</td>
							</tr>
							<tr>
								<td colspan="6">
								   <table width="100%" border="0" id="addRowId">
								   </table>
								</td>
							</tr>
							
							<tr>
								<input type="hidden" id="trainTblLength" name="trainTblLength" value="0">
							</tr>
						</table>
					</td>
				</tr>
				<tr>
				<td colspan="100" align="right">									
					<input type="button" width="10" id="save" name="save" value="save" onClick="set('save');">
				</td>
			</tr>				
			</table>
			<input type="hidden" id="trainId" name="trainId" />
			<input type="hidden" id="designationId" name="designationId" />
			<input type="hidden" id="deptId" name="deptId" />
			<input type="hidden" id="dispatch" name="dispatch" />
		</form>
	</div>
	</div>
	</body>