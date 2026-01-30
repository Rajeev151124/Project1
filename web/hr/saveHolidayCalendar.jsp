<%@page import="com.cgsl.neura.hrBean.EmpSalaryAddPaymentTbl"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.hrBean.MasterHrHolidayCalendarTbl" %>

	<head>
		<script>
		<%
		
		
		SimpleDateFormat sdf   =   new SimpleDateFormat("dd/MM/yyyy");
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function set(target) {
				document.saveForm.dispatch.value	=	target;	
				document.saveForm.submit();
			}
						
			$(function() {
				$("#holidayDate").datepicker({
					minDate: 0,    
					dateFormat: 'dd/mm/yy',
					onSelect: function (dateStr) {
						var min = $(this).datepicker('getDate'); // Get selected date
						$("#toDate").datepicker('option', 'minDate', min || '0'); // Set other min, default to today
					}
				});
			});				
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
		<%		if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Holiday Calendar', 
			            message:  '<%=status%>', 
			            timeout:   3000 
			        });
		<%		}			
			 if(request.getAttribute("HolidayList")==null){%>
				set('getHolidaysData');
				//$('#saveForm').trigger('submit');				
				//holidayList();
				<%} else{%>
				getHolidays();
				<%}%>
			});
						
			    function addRow(){
					var holiDt= document.getElementById("holidayDate").value;
					var holiDesc= document.getElementById("holidayDesc").value;
				
					var val 		= holiDt.split("/");
					var finalVal	=	val[1]+'/'+val[0]+'/'+val[2];
								
					var d=new Date(finalVal);
					var weekday=new Array(7);
					weekday[0]="Sunday";
					weekday[1]="Monday";
					weekday[2]="Tuesday";
					weekday[3]="Wednesday";
					weekday[4]="Thursday";
					weekday[5]="Friday";
					weekday[6]="Saturday";
					var n = weekday[d.getDay()];
				
					var mlastRow=document.getElementById('holidayTbl').rows.length-1;
					var tbl = document.getElementById('holidayTbl');
					var lastRow = tbl.rows.length;
					// if there's no header row in the table, then iteration = lastRow + 1
					if(lastRow < 20){
					//if(lastRow < 7){
						var iteration = lastRow-1;
						var row = tbl.insertRow(lastRow);
						if(lastRow ==0)
						$(row).addClass('hder');
					
						if(mlastRow==-1) {
							var cell0 = row.insertCell(0);
							var textNode = document.createTextNode('S.No.');
							cell0.appendChild(textNode);
							
						//	var cell1 = row.insertCell(1);
						//	var textNode = document.createTextNode('Code');
						//	cell1.appendChild(textNode);
							
							var cell2 = row.insertCell(1);
							var textNode = document.createTextNode('Date');
							cell2.appendChild(textNode);
							
							var cell3 = row.insertCell(2);
							var textNode = document.createTextNode('Occasion');
							cell3.appendChild(textNode);
							
							var cell4 = row.insertCell(3);
							var textNode = document.createTextNode('Day');
							cell4.appendChild(textNode);
							
							var cell5 = row.insertCell(4);
							var textNode = document.createTextNode('Delete');
							cell5.appendChild(textNode);
							
							var iteration = 0;
							var row = tbl.insertRow(1);
							mlastRow=0;
						}
						document.getElementById('holidayTblLength').value=iteration;
						if(mlastRow>=0){
							  
                            var cell0 = row.insertCell(0);
							var el0 = document.createElement('input');
							el0.type = 'text';
							el0.name = 'hID' + iteration;
							el0.id = 'hID' + iteration;
							el0.value=iteration+1;
							el0.readOnly='true';
						//	el0.className	=	"input_field_medium validate[optional,custom[onlyLetterSp],maxSize[40]]";											
							cell0.align	=	'center'
							cell0.appendChild(el0);	

							
							// create a new cell   --0 //text filed size  
						//	var cell1 = row.insertCell(1);
						//	var el1 = document.createElement('input');
						//	el1.type = 'text';
						//	el1.name = 'holidayId' + iteration;
						//	el1.id = 'holidayId' + iteration;
						//	el1.value=iteration+1;
						//	el1.readOnly='true';
						//	el0.className	=	"input_field_medium validate[optional,custom[onlyLetterSp],maxSize[40]]";											
						//	cell1.align	=	'center'
						//	cell1.appendChild(el1);	
							// create a new cell   --1 //text field validation 
							var cell12	= 	row.insertCell(1);
							var el1 = document.createElement('input');
							el1.type = 'hidden';
							el1.name = 'holidayId' + iteration;
							el1.id = 'holidayId' + iteration;
							var el2 		= 	document.createElement('input');
							el2.type		=	'text';
							el2.name 		= 	'holidayDate' + iteration;
							el2.id 			= 	'holidayDate' + iteration;
							el2.value       =    holiDt;
							el2.readOnly    =    'true';
						//	el1.className	=	"input_field_medium validate[optional,custom[custdate],future[#holidayDate"+iteration+"],past[now]] text-input datepicker";  												
							cell12.align	=	'center'
                            cell12.appendChild(el1);							
							cell12.appendChild(el2);
							// create a new cell   --2 //text field validation 
							var cell13 		= 	row.insertCell(2);
							var el3 		= 	document.createElement('input');
							el3.type		=	'text';
							el3.name 		= 	'holidayDesc' + iteration;
							el3.id 			= 	'holidayDesc' + iteration;
							el3.value       =    holiDesc;
							el3.readOnly    =    'true';
					//		el2.className	=	"input_field_medium validate[optional,custom[custdate],future[#holidayDate"+iteration+"],past[now]] text-input datepicker";  												
							cell13.align	=	'center'											
							cell13.appendChild(el3);
							// create a new cell   --3 //text field validation 
							var cell14		= 	row.insertCell(3);
							var el4		    = 	document.createElement('input');
							el4.type		=	'text';		
                        	el4.value       =    n;		
                        	el4.readOnly    =    'true';
							el4.name 		= 	'holidayDay' + iteration;
							el4.id 			= 	'holidayDay' + iteration;										
							cell14.align	=	'center'							
							cell14.appendChild(el4);
							
							var cell15 = row.insertCell(4);
							var el15 = document.createElement('img');
							el15.name = 'rowDel' + iteration;
							el15.id = 'rowDel' + iteration;
							el15.src="images/delete.png";
							el15.onclick = function(){deleteRecordFromExpDtsTbl(iteration)};
							cell15.appendChild(el15);
							
							$('#saveForm').validationEngine();
							document.getElementById("holidayDate").value='';
							document.getElementById("holidayDesc").value='';
						}
					}else{
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Holiday Calendar', 
							message:  'Can Not Allow More Than 20 Rows ', 
							timeout:   2000 
						});
					}	
				}
				
				function Add(){
					if(document.getElementById("holidayDate").value==""){
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Holiday Calender', 
							message:  'Select Date ', 
							timeout:   2000 
						});
						return false;
					}else if(document.getElementById("holidayDesc").value==""){
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Holiday Calender', 
							message:  'Enter Holiday Description', 
							timeout:   2000 
						});
						return false;
					}else{
						addRow();
					}
				}

				//Delete from holiday list 
				function deleteRecordFromExpDtsTbl(index) {
					var dd =	document.getElementById('holidayId'+index).value    ;	
					 $.ajax({		
						 type: "POST",					 
						 url: "saveHolidayCalendarAction.do?dispatch=deleteHolidayDate&holiday="+dd,						
						 success: function(){                        
							 set('getHolidaysData');	 
						 }
						});
						
				}	
				
			       function getHolidays(){
					<%	System.out.println("-----in sfs-----"+request.getAttribute("HolidayList"));		
					if(request.getAttribute("HolidayList")!=null){							
						ArrayList HolidayList =(ArrayList)request.getAttribute("HolidayList");
						if(HolidayList!=null && HolidayList.size()>0){
							Iterator mit = HolidayList.iterator();
							int k = 0;							
							while(mit.hasNext()){
								MasterHrHolidayCalendarTbl holiBean	=	(MasterHrHolidayCalendarTbl)mit.next(); 
								if(k>=0){%>
									addRow();
		<%						}if(holiBean.getHolidayId()!=null){%>
									document.getElementById("holidayId<%=k%>").value	 =	'<%=holiBean.getHolidayId()%>';
		<%						}if(holiBean.getHolidayDt()!=null){%>
									document.getElementById("holidayDate<%=k%>").value	 =	'<%=sdf.format(holiBean.getHolidayDt())%>';
		<%						}if(holiBean.getHolidayDesc()!=null){%>
									document.getElementById("holidayDesc<%=k%>").value	 =	'<%=holiBean.getHolidayDesc()%>';
		<%						}if(holiBean.getHolidayDay()!=null){%>
									document.getElementById("holidayDay<%=k%>").value	 =	'<%=holiBean.getHolidayDay()%>';
		<%						}
								k++;								
							}%>											
							
		<%				}
					} 	   %>
				}
				
			       
			     
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Holiday Calendar</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="saveHolidayCalendarAction.do" method="post">			
					<table width="100%">								
						
						<tr>
							<td colspan="2" align="right">Date<span class="mandatory">*</span></td>
							<td colspan="2" align="left"><input type="text" id="holidayDate" name="holidayDate"  maxlength="10" class="input_field_medium validate[optional] text-input datepicker"/></td>
						</tr>
						<tr>
							<td colspan="2" align="right">Occasion<span class="mandatory">*</span></td>
							<td colspan="2" align="left"><input type="text" id="holidayDesc" name="holidayDesc"  maxlength="50"  class="input_field_medium validate[optional,custom[onlyLetterSp],maxSize[50]]" /></td>
						</tr>
						<tr>
						<td	 align="right" colspan="6"><input align="left" type="button" id="addBtn" name="addBtn" value="Add Row" onClick="Add()"/></td>
						</tr>
						<tr>
					    	<input type="hidden" id="holidayTblLength" name="holidayTblLength" value="0">
					    </tr>
						<tr>
						<td colspan="6">
							<table width="100%" border="0" id="holidayTbl">
							</table>
						</td>
					   </tr>						
					   <tr>
							<th class="tblFooters" align="right" colspan="4">
					<%			if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("update")) {	%>
										<input type="submit" id="save" name="save" value="Save" onclick="set('saveHolidays');$('#saveForm').validationEngine('hideAll');" />
					<%				}
								} else {	%>
									<input type="submit" id="save" name="save" value="Save" onclick="set('saveHolidays');$('#saveForm').validationEngine('hideAll');" />
									
					<% 			}  	%>
								<input type="hidden" id="dispatch" name="dispatch" />
								<input type="hidden" id="holidayId" name="holidayId" />
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>