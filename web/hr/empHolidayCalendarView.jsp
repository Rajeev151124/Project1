<%@page import="java.text.SimpleDateFormat"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.hrBean.MasterHrHolidayCalendarTbl" %>
<%@ page import="com.cgsl.neura.hrutility.HrUtility" %>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<% HrUtility util = HrUtility.getInstance(); 
   UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");

   
      ArrayList list	=	new ArrayList();
   System.out.println("--------------"+request.getAttribute("holidayList"));
   if(request.getAttribute("holidayList")!=null){
	   list	=	(ArrayList)request.getAttribute("holidayList");
	}   
   SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");

   %>
   <style>
 .holidayColor{
		width:70%; 
		border-collapse:collapse; 
	}
	.holidayColor{
		align: centre;
	}
	.holidayColor td{ 
		padding:7px; border:#4e95f4 1px solid;
	}
	/* provide some minimal visual accomodation for IE8 and below */
	.holidayColor tr{
		background: #b8d1f3;
	}
	/*  Define the background color for all the ODD background rows  */
	.holidayColor tr:nth-child(odd){ 
		background: #b8d1f3;
	}
	/*  Define the background color for all the EVEN background rows  */
	.holidayColor tr:nth-child(even){
		background: #dae5f4;
	}
   </style>
	<head>
		
		<script>
		
		
		$(document).ready(function () {
				$.ajax({
					type: "POST",
					url: "timeManagementAction.do?dispatch=getHolidayList",
					dataType:"json",
					success: function(data){
						if(data.Messages.length){												
							$.each(data.Messages, function(i,data){
								addRowToHolidaysTable(data);
							});
						}else{
							jQuery.blockUI( { 
								theme:     true, 
								title:    'Holiday Calander', 
								message:  'No Holidays', 
								timeout:   2000 
							});
						}
					}
				});
			});	
				
			
			function addRowToHolidaysTable(data) {
				var mlastRow=document.getElementById('holidaytbl').rows.length-1;
				var tbl = document.getElementById('holidaytbl');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
				$(row).addClass('htbl'); 
				
				if(mlastRow==-1) {
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode('S.No.');
					cell0.appendChild(textNode);
					
					var cell1 = row.insertCell(1);
					var textNode = document.createTextNode('Date');
					cell1.appendChild(textNode);
					
					var cell2 = row.insertCell(2);
					var textNode = document.createTextNode('Occasions');
				//	cell2.align="center";
					cell2.appendChild(textNode);
					
					var cell1 = row.insertCell(3);
					var textNode = document.createTextNode('Day');
					cell1.appendChild(textNode);
					
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('HolidayTblLength').value=iteration;
				if(mlastRow>=0){
					// if there's no header row in the table, then iteration = lastRow + 1 
					// create a new cell  --0 or Index
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode(iteration);
					cell0.appendChild(textNode);
					
					var cell1 = row.insertCell(1);
					var textNode = document.createTextNode(data.holidaydt);
					cell1.appendChild(textNode);
					
					var cell2 = row.insertCell(2);
					var textNode = document.createTextNode(data.holidayDesc);
					//cell2.align="center"; 
					cell2.appendChild(textNode);	
					
					var cell2 = row.insertCell(3);
					var textNode = document.createTextNode(data.holidayDay);
					//cell2.align="center"; 
					cell2.appendChild(textNode);	
				}
			}
			</script>
		
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Holiday Calendar</h3>    
				</div>
		<form name="holidayForm" id="holidayForm"  method="post" action="timeManagementAction.do">
							
									<table width="100%" >
									
									<tr height="40"></tr>
										<tr>
											<td colspan="2">
												<table class="holidayColor" align="center" width="100%" id="holidaytbl">
												</table>
												<input type="hidden" name="HolidayTblLength" id="HolidayTblLength" value="0"/>
											</td>
										</tr>	
									</table>
									
									<input type="hidden" id="dispatch" name="dispatch" />
								</form>
			</div>
		</div>
	</body>