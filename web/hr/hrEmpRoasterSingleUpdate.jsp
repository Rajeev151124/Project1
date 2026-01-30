<%@ page import="com.cgsl.neura.hrBean.HrEmpRoasterDetailTbl" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="com.cgsl.neura.hrutility.HrUtility" %>
<%@ page import="java.util.Iterator"%>
<%@ page import ="java.text.SimpleDateFormat" %>
<%! @SuppressWarnings("rawtypes") %>
<% Utility util = Utility.getInstance(); 
   HrUtility util1 = HrUtility.getInstance(); 
   SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");%>
<jsp:useBean id="form" class="com.cgsl.neura.hrBean.HrEmpRoasterDetailTbl" scope="page" />
	<head>
		<script type="text/javascript" src="js/ajax.js"></script>
		<style>
			.div {
				border-collapse: collapse;
				border-color:#4CAF50;
				border: 2px solid #4CAF50;
			}
			.div th {
				background-color: #4CAF50;
				color: white;
			}
			.div tr > td
			{
			  nth-child(even){background-color: #f2f2f2};
			  padding-bottom: 0.5em;
			}
		</style>
		<script>
			
			$(function() {
				$("#fromDate").datepicker({
					minDate: 0,    
					dateFormat: 'dd/mm/yy',
					onSelect: function (dateStr) {
						var min = $(this).datepicker('getDate'); // Get selected date
						$("#toDate").datepicker('option', 'minDate', min || '0'); // Set other min, default to today
					}
				});

				$("#toDate").datepicker({
					minDate: '0',   
					dateFormat: 'dd/mm/yy',
					onSelect: function (dateStr) {
						var max = $(this).datepicker('getDate'); // Get selected date
						$('#datepicker').datepicker('option', 'maxDate', max || '+1Y+6M'); // Set other max, default to +18 months
						var start = $("#fromDate").datepicker("getDate");
						var end = $("#toDate").datepicker("getDate");
						var days = (end - start) / (1000 * 60 * 60 * 24);
						$("#days").val(days+1);
					}
				});
			});
			
			
			
			$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#empId" ).autocomplete({
					minLength: 3,
					source: "hrAjaxAction.do?dispatch=searchEmployeeDetails",
					open: function(event, ui) {
					$(this).autocomplete("widget").css({
						"width": 600
					});					
					},
					select: function( event, ui ) {
						$("#empId").val( ui.item.id );												
						document.getElementById("empId").readOnly=true;
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("empId").value='';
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
					.append( "<a>" + item.id + "-" + item.name + "</a>" )
					.appendTo( ul );
					
				};	
			});
			function clearEmpId(){
				document.getElementById("empId").value		=	"";
				document.getElementById("empId").readOnly	=	false;
				/*if(document.getElementById("qualificationDtsTblLength").value>0){
					var len	=	document.getElementById("qualificationDtsTblLength").value;
					for(var i=0;parseInt(i)<=parseInt(len);i++){
						document.getElementById("qualificationDsTbl").deleteRow(1);
					}
					document.getElementById("qualificationDtsTblLength").value=0;
				}*/
			}
			function set(target){
				var formStatus = $('#updateRoaster').validationEngine('validate');
				if(document.getElementById("empId").value==""){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Roster Update', 
						message:  'Select Employee Id First', 
						timeout:   2000 
					});
					return false;
				}
				if(document.getElementById("fromDate").value=="" || document.getElementById("toDate").value==""){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Roster Update', 
						message:  'Please Select Date', 
						timeout:   2000 
					});
					return false;
				}
				if(target=="updateRosterDtsForSingleEmployee"){
					var count = document.getElementById('checkedRowCount').value;
					if(parseInt(count)>0){
						if(formStatus) {
							document.updateRoaster.dispatch.value	=	target;
							document.updateRoaster.submit();
						}
					}else{
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Roster Update', 
							message:  'please select atleast one row', 
							timeout:   2000 
						});
						return false;
					}
				}else{
					if(formStatus) {
						document.updateRoaster.dispatch.value	=	target;
						document.updateRoaster.submit();
					}
				}	
			}
			function getRosterDts(){									
	<%			if(request.getAttribute("RosterDtsList")!=null){
					ArrayList RosterDtsList =(ArrayList)request.getAttribute("RosterDtsList");
					if(RosterDtsList!=null && RosterDtsList.size()>0){
						Iterator mit = RosterDtsList.iterator();
						int k = 1;
						while(mit.hasNext()){
							HrEmpRoasterDetailTbl empQualDtsBean	=	(HrEmpRoasterDetailTbl)mit.next();%>
							addRowForRosterDts();
	<%						if(empQualDtsBean.getHrEmpRoasterHeaderTbl().getMasterShiftTimingTbl()!=null){%>
								$("#shiftId<%=k%> option[value='<%=empQualDtsBean.getMasterShiftTimingTbl().getEmpShiftId()%>']").attr("selected","selected");
	<%						}
							if(empQualDtsBean.getRosterDate()!=null){%>
								document.getElementById("rosterDate<%=k%>").value	 =	'<%=sdf.format(empQualDtsBean.getRosterDate())%>';
								document.getElementById("rosterDate<%=k%>").readOnly	 =	true;
	<%						}if(empQualDtsBean.getRosterDetailId()!=null){%>
								document.getElementById("rosterDetailId<%=k%>").value	 =	'<%=(empQualDtsBean.getRosterDetailId())%>';
	<%						}
							%>
	<%					 k++;
						}%>											
						//document.getElementById("quaSave").disabled		=	true;
	<%				}else{%>
						//document.getElementById("quaUpdate").disabled	=	true;
	<%				}%>
					document.getElementById("empId").value	 	=	'<%=request.getAttribute("empId")%>';
					document.getElementById("fromDate").value	 	=	'<%=request.getAttribute("fromDate")%>';
					document.getElementById("toDate").value	 	=	'<%=request.getAttribute("toDate")%>';
	<%			}else{ %>
					/*addRowForQuaDts();
					document.getElementById("quaUpdate").disabled	=	true;*/
	<%			}  	   %>
			}
			$(document).ready(function() {
				document.getElementById('checkedRowCount').value=0;
				$("#updateRoaster").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
				<%		if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Roster Update', 
						message:  '<%=status%>', 
						timeout:   2000 
					});
		<%		}%>		
				getRosterDts();
				//document.getElementById('mainTableLength').value	=	"";
			});
			
			function addRowForRosterDts(){
				var mlastRow=document.getElementById('mainTable').rows.length-1;
				var tbl = document.getElementById('mainTable');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
					$(row).addClass('hder');
				if(mlastRow==-1) {
						var cell0 = row.insertCell(0);
						var textNode = document.createTextNode('Check');
						var el0 = document.createElement('input');
						el0.type = 'checkbox';
						el0.name = 'checkboxall';
						el0.id = 'checkboxall';
						el0.onclick= function(){allCheckBox()};						
						cell0.appendChild(textNode);
						cell0.appendChild(el0);
						
						var cell1 = row.insertCell(1);
						var textNode = document.createTextNode('Roster Date');
						cell1.appendChild(textNode);
							
						var cell2 = row.insertCell(2);
						var textNode = document.createTextNode('Shift Time');
						cell2.appendChild(textNode);
						
						var iteration = 1;
						var row = tbl.insertRow(1);
						mlastRow=0;
				}
				document.getElementById('mainTableLength').value=iteration;
				if(mlastRow>=0) {
					// if there's no header row in the table, then iteration = lastRow + 1 
					// create a new cell  --0 or Index
					var cell0 = row.insertCell(0);
					var el0 = document.createElement('input');
					el0.type = 'checkbox';
					el0.name = 'check' + iteration;
					el0.id = 'check' + iteration;
					el0.onclick= function(){calculateCheckedRowCount(iteration)};
					cell0.align	=	'center'
					cell0.appendChild(el0);
					
					var cell1 = row.insertCell(1);
					var el1=document.createElement("input");
					el1.type	=	'text';
					el1.id="rosterDate"+iteration;
					el1.name="rosterDate"+iteration;					
					var el1h = document.createElement('input');
					el1h.type="hidden";
					el1h.id="rosterDetailId"+ iteration;
					el1h.name="rosterDetailId"+ iteration;
					cell1.align='center'
					cell1.appendChild(el1);
					cell1.appendChild(el1h);
					
					// create a new cell  --2					
					
					var cell2 = row.insertCell(2);
					var el2 = document.createElement('SELECT');
					el2.name = 'shiftId' + iteration;
					el2.id = 'shiftId' + iteration;
					var objOption 	= 	document.createElement('option') ;  
					objOption.text	=	"Select"; 
					objOption.value	=	"";
					el2.options.add(objOption) 
		<% 			try {
						Hashtable ht			=	 util1.getShiftSchedule();
						ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");										
							int id				=	0; 
							String desc			=	"";
						for(int i=0;i<listOfIds.size();i++) {
							id 			        = 	Integer.parseInt(listOfIds.get(i).toString());
							desc 				= 	ht.get(id).toString();	%>
							var objOption1 		= 	document.createElement('option') ;  
							objOption1.text		=	"<%=desc%>"; 
							objOption1.value	=	"<%=id%>";
							el2.options.add(objOption1);
			<%	
						}
					} catch (Exception ex) {
						ex.printStackTrace();
					}	%>					
					cell2.align='center'
					cell2.appendChild(el2); 					
					$("#updateRoaster").validationEngine();
				}
			}
			function calculateCheckedRowCount(i){
				var mainTblLength = document.getElementById("mainTableLength").value;
				var count = document.getElementById('checkedRowCount').value;
				
				if(document.getElementById('check'+i).checked){
					count = parseInt(count)+1;
					if(mainTblLength==count){
						document.getElementById("checkboxall").checked=true;
					}
				}else{
					count = parseInt(count)-1;
					document.getElementById("checkboxall").checked=false;
				}
				document.getElementById('checkedRowCount').value = count;
			}
			function allCheckBox(){
			  var mainTblLength = document.getElementById("mainTableLength").value
			  for(var i=1;i<=mainTblLength;i++){
				if(document.getElementById("checkboxall").checked){
					document.getElementById("check"+i).checked=true;
					calculateCheckedRowCount(i);
				 }else{
					document.getElementById("check"+i).checked=false;
					calculateCheckedRowCount(i);
				 }
			  }
			 
			}
		</script>
	</head>	
	
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Employee Roster Update</h3>    
				</div>
				<form name="updateRoaster" id="updateRoaster" action="empRoasterUpdateAction.do" method="post">
					<div id="items">
						<table width="100%">	
							<tr id="deptRow">
								<td align=right width="37%" >Employee Id <span class="mandatory">*</span></td>
								<td  width="51%" >
									<input type="text" id="empId" name="empId" class="input_field_medium"/>
									&nbsp;  &nbsp;
									<input type="button" id="clear" name="clear" value="Clear" onclick="clearEmpId();" /> 
								</td>
							</tr>
							<tr></tr><tr></tr><tr></tr><tr></tr>
							<tr>
								<td align=right>Date [From <span class="mandatory">*</span> - To <span class="mandatory">*</span> ]</td>
								<td>
									<input type="text" id="fromDate" name="fromDate" maxlength="10" />
									&nbsp;- &nbsp;			  
									<input type="text" id="toDate" name="toDate" maxlength="10" /> 
									&nbsp;  &nbsp;
									<input type="button" id="search" name="search" value="Search" onclick="set('searchRosterDtsForSingleEmployee');"/> 
								</td>
							</tr>					
						</table>
						<br><br><br><br>
					</div>
					<div>
						<table width="100%" border="0">
							<tr>
								<td>
									<table id="mainTable" border="0" class="div" width="40%" align="center">
									</table>
								</td>
							</tr>
							<tr>
								<input type="hidden" id="mainTableLength" name="mainTableLength" value="0">
							</tr>
						</table>
						<table width="100%">
						<tr>
							<th class="tblFooters" align="right"  colSpan="5">
						   <%	if(request.getAttribute("buttonText")!=null){	
									if(request.getAttribute("buttonText").equals("update")){ %>
										<input name="update" type="button" id="update" value="Update " onclick="set('updateRosterDtsForSingleEmployee')" />
								<%	}
								} else{	%>
								 <%  }  %>
								<input type="hidden" name="dispatch" id="dispatch"/>								
								<input type="hidden" name="checkedRowCount" id="checkedRowCount" value="0" />
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />	
							</th>
						</tr>
					</table>
					</div>
				</FORM>
			</div>
		</div>
	</body>