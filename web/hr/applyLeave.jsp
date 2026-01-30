<%@page import="com.cgsl.neura.hrBean.EmpLeaveQuotaTbl"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%	SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>..::Neura::..</title>
</head>
<body>
<script type="text/javascript" src="js/validations.js"></script>
<script type="text/javaScript" src="js/ajax.js"></script>
<jsp:useBean id="getLeave" class="com.cgsl.neura.hrBean.EmpLeaveQuotaTbl" scope="page" />
<script>
	$(function() {
		var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
		previousValue = "";
		$( "#employeeId" ).autocomplete({
			minLength: 3,
			source: "employeeLeaveAction.do?dispatch=searchEmployeeLeaveDetails",
			open: function(event, ui) {
			$(this).autocomplete("widget").css({
				"width": 600
			});					
			},
			select: function( event, ui ) {
				$("#employeeId").val( ui.item.id );												
				document.getElementById("employeeId").readOnly=true;
				$("#employeeName").val( ui.item.name );
				document.getElementById("employeeName").readOnly=true;
				$("#department").val( ui.item.departmentId );												
				document.getElementById("department").readOnly=true;
				$("#position").val( ui.item.positionId );
				document.getElementById("position").readOnly=true;
				$("#cl").val( ui.item.casualLeave );												
				document.getElementById("cl").readOnly=true;
				$("#sl").val( ui.item.sickLeave );
				document.getElementById("sl").readOnly=true;
				$("#compOff").val( ui.item.compoff );
				document.getElementById("compOff").readOnly=true;						
				$("#annleave").val( ui.item.annualLeave );
				document.getElementById("annleave").readOnly=true;
				$("#oppLeave").val( ui.item.optionalLeave );
				document.getElementById("oppLeave").readOnly=true;
				$("#genLeave").val( ui.item.generalLeave );
				document.getElementById("genLeave").readOnly=true;
				return false;
			},
			change: function( event, ui ) {
				if(ui.item==null){
					document.getElementById("employeeId").value='';
					document.getElementById("employeeName").value='';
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
		$("#fromDate").datepicker({
			minDate: 0,    
			dateFormat: 'dd/mm/yy',
			onSelect: function (dateStr) {
				var min = $(this).datepicker('getDate'); // Get selected date
				$("#toDate").datepicker('option', 'minDate', min || '0'); // Set other min, default to today
				document.getElementById("getDetails").disabled = false;
			}
		});

		$("#toDate").datepicker({
			minDate: '0',   
			dateFormat: 'dd/mm/yy',
			onSelect: function (dateStr) {
				var max = $(this).datepicker('getDate'); // Get selected date
				$('#datepicker').datepicker('option', 'maxDate', max || '+1Y+6M'); // Set other max, default to +18 months	
				document.getElementById("getDetails").disabled = false;
			}
		});
	});
	$('#fromDate').change(function() {
		var date2 = $('#fromDate').datepicker('getDate'); 
		date2.setDate(date2.getDate()+1); 
		$('.hder').datepicker('setDate', date2);
	});
	function leaveDynamicCal(iteration) {
		$('#date'+iteration).datepicker({ 
			maxDate: new Date,
			dateFormat: 'dd/mm/yy',
			changeMonth: true,
			changeYear: true,
			yearRange: "-100:+0"
		});
		
    }
	function date_day(date,day) {											
		var tbl 		= document.getElementById('leaveTbl');
		var iteration	= tbl.rows.length;							
		var row = tbl.insertRow(iteration);												
		var cell0 = row.insertCell(0);						
		var el0=document.createElement("input");
		el0.onclick= function(){calculateCheckedRowCount(iteration)};
		el0.type=	"checkbox";
		el0.id="checkBox"+iteration;
		el0.name="checkBox"+iteration;						
		cell0.appendChild(el0);
		
		var cell1 = row.insertCell(1);
		var el1=document.createElement("input");
		el1.type=	"text";
		el1.id="date"+iteration;
		el1.name="date"+iteration;	
		el1.setAttribute("readOnly","true");
		el1.value= date;												
		cell1.appendChild(el1);
		
		var cell2 = row.insertCell(2);
		var el2=document.createElement("input");
		el2.type=	"text";
		el2.id="day"+iteration;
		el2.name="day"+iteration;
		el2.setAttribute("readOnly","true");
		el2.value= day;
		cell2.appendChild(el2);
		
		    var cell3		= 	row.insertCell(3);											
		var el4 		= 	document.createElement('select');
		el4.onchange    =    function() { applyV(iteration)};
		el4.name 		= 	'leaveDuration' + iteration;
		el4.id 			= 	'leaveDuration' + iteration;
		 var objOption0 	=	document.createElement('option') ;
			objOption0.text	=	"select"; 
			objOption0.value=	"";
		el4.options.add(objOption0) 
		var objOption4 	=	document.createElement('option') ;
		objOption4.text	=	"Full Day"; 
		objOption4.value=	"Full Day";
		objOption4.selected=true;
		el4.options.add(objOption4)
			
		var objOption5 	=	document.createElement('option') ;
		objOption5.text	=	"Half Day"; 
		objOption5.value=	"Half Day";
		
		el4.options.add(objOption5)	
		el4.setAttribute('class','input_field_medium validate[required]');						
		cell3.appendChild(el4);	
		
		    var cell3		= 	row.insertCell(4);											
			var el3 		= 	document.createElement('select');
			el3.onchange    =    function() { applyV()};
			el3.name 		= 	'leaveType' + iteration;
			el3.id 			= 	'leaveType' + iteration;
			el3.setAttribute('class','input_field_color');														 
			 var objOption0 	=	document.createElement('option') ;
			objOption0.text	=	"select";
			objOption0.value=	"select";							
			el3.options.add(objOption0) 
			var objOption4 	=	document.createElement('option') ;
			objOption4.text	=	"LOP"; 
			objOption4.value=	"LOP";
			el3.options.add(objOption4)
			var objOption1 	=	document.createElement('option') ;
			objOption1.text	=	"comp off";
			objOption1.value=	"comp off";							
			el3.options.add(objOption1)
			var objOption2 	=	document.createElement('option') ;
			objOption2.text	=	"sick leave"; 
			objOption2.value=	"sick leave";
			el3.options.add(objOption2)
			var objOption3 	=	document.createElement('option') ;
			objOption3.text	=	"casul leave"; 
			objOption3.value=	"casul leave";
			var objOption5 	=	document.createElement('option') ;
			objOption5.text	=	"Annual leave"; 
			objOption5.value=	"Annual leave";
			
			var objOption6 	=	document.createElement('option') ;
			objOption6.text	=	"general leave"; 
			objOption6.value=	"general leave";
				
			var objOption7 	=	document.createElement('option') ;
			objOption7.text	=	"optional leave"; 
			objOption7.value=	"optional leave";
			el3.options.add(objOption4)
			el3.options.add(objOption5)				
			el3.options.add(objOption3)	
			el3.options.add(objOption1)
			el3.options.add(objOption2)
			el3.options.add(objOption6)
			el3.options.add(objOption7)
			el3.setAttribute('class','input_field_medium validate[required]');						
			cell3.appendChild(el3);	
		document.getElementById("leaveTblLength").value=iteration;	
	}
    
   function addRow() {
		var start = $("#fromDate").datepicker("getDate");
		var end = $("#toDate").datepicker("getDate");
		var days = (end - start) / (1000 * 60 * 60 * 24);
		$("#days").val(days+1);
		var count = $('#days').val();
		var dates = new Array(count);
		var doc	=	document.getElementById("fromDate").value;						
		if(dates!=null && dates>0){
			myArray		=	new Array();
			myArray[0]	=	"Sunday";
			myArray[1]	=	"Monday";
			myArray[2]	=	"Tuesday";
			myArray[3]	=	"Wednesday";
			myArray[4]	=	"Thursday";
			myArray[5]	=	"Friday";
			myArray[6]	=	"Saturday";
			for(var i=0;i<parseInt(dates);i++){
				var val 		= doc.split("/");
				var finalVal	=	val[1]+'/'+val[0]+'/'+val[2];
				var someDate 	= new Date(finalVal);
				someDate.setDate(someDate.getDate() + parseInt(i));
				var day	=	myArray[someDate.getDay()];
				var dd1 = someDate.getDate();
				var mm1 = someDate.getMonth() + 1;
				var y1 = someDate.getFullYear();
				var collector = dd1 + '/'+ mm1 + '/'+ y1;
				collector = collector.split("/");
				if (collector[0].length != 2) {
					if (collector[0].length == 1) {
						collector[0] = "0" + collector[0];
					}
				}
				if(collector[1].length != 2){
					if (collector[1].length == 1) {
						collector[1] = "0" + collector[1];
					}
				}
				var test1	=	collector.join('/');
				if(i==0){
					date_day(doc,day);
				}else{
					date_day(test1,day);
				}
			}
		}else{
			jQuery.blockUI( { 
			theme:     true, 
			title:    'Leave Application', 
			message:  'Please Select Date', 
			timeout:   2000 
			});
			return false;
		}
    }	
	   
	   
		   
	   $(document).ready(function() {								   
		   $("#leaveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
			<%	     if (request.getAttribute("empLeaveBean")!= null) { 
				          getLeave =	(EmpLeaveQuotaTbl)request.getAttribute("empLeaveBean");
						if(getLeave.getCl().toString()!=null) { %>	
						   document.getElementById("cl").value='<%=getLeave.getCl()%>';						
			<%	    	} else { %>						                
							document.getElementById("cl").value='';							
			<%      	}if(getLeave.getSl().toString()!=null){%>
							document.getElementById("sl").value='<%=getLeave.getSl()%>';
			<%			}else{%>   
							document.getElementById("sl").value='';
			<%			}if(getLeave.getCompOff()!=null){%>
							document.getElementById("compOff").value='<%=getLeave.getCompOff()%>';
			<%			}else{%>
							document.getElementById("compOff").value='';
			<%			}if(getLeave.getGeneralLeave()!=null){%>
							document.getElementById("genLeave").value='<%=getLeave.getGeneralLeave()%>';
			<%			}else{%>
							document.getElementById("genLeave").value='';
			<%			}if(getLeave.getAl()!=null){%>
							document.getElementById("annleave").value='<%=getLeave.getAl()%>';
			<%			}else{%>
							document.getElementById("annleave").value='';
			<%			}if(getLeave.getOptionalLeave()!=null){%>
							document.getElementById("oppLeave").value='<%=getLeave.getOptionalLeave()%>';
			<%			}else{%>
							document.getElementById("oppLeave").value='';
			<%			}if(getLeave.getEmployeeName()!=null){%>
							document.getElementById("employeeName").value='<%=getLeave.getEmployeeProfDetailsTbl().getFirstName()%>';
			<%			}else{%>
							document.getElementById("employeeName").value='';
			<%			}if(getLeave.getEmployeeProfDetailsTbl()!=null){%>
							document.getElementById("employeeId").value='<%=getLeave.getEmployeeProfDetailsTbl().getEmployeeId()%>';
			<%			}else{%>
							document.getElementById("employeeId").value='';
			<%			}if(getLeave.getEmployeeProfDetailsTbl().getMasterHrDepartmentTbl()!=null){%>
							document.getElementById("department").value='<%=getLeave.getEmployeeProfDetailsTbl().getMasterHrDepartmentTbl().getDeptHrDesc()%>';
			<%			}else{%>
							document.getElementById("department").value='';
			<%			}if(getLeave.getEmployeeProfDetailsTbl().getMasterHrDepartmentTbl()!=null){%>
							document.getElementById("position").value='<%=getLeave.getEmployeeProfDetailsTbl().getMasterPositionTbl().getPositionDesc()%>';
               <%			}else{%>
							document.getElementById("position").value='';
               <%			} %>
			
			<%	}%> 
			<%	if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status");  %>
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Leave Application', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
				<%	}	%>
				verifyHrId();
		 });  
		function getLeaveDatesList(){
			if(document.getElementById("employeeId").value == ''){
				jQuery.blockUI({ 
					theme:     true, 
					title:    'Apply Leave', 
			 		message:  "please specify the EmployeeId",
					timeout:   3000 
				});
				return false;
			}else if(document.getElementById("reasonForLeave").value==''){
				jQuery.blockUI({ 
					theme:     true, 
					title:    'Apply Leave', 
			 		message:  "please Specify the Reason For Leave",
					timeout:   3000 
				});
				return false;
			}
			if(parseInt(document.getElementById("leaveTblLength").value)>0){
				var len	=	document.getElementById("leaveTblLength").value;
				for(var i=1;parseInt(i)<=parseInt(len);i++){
					document.getElementById("leaveTbl").deleteRow(1);
				}
				document.getElementById("leaveTblLength").value=0;
			}
			if(document.getElementById('fromDate').value!='' && document.getElementById('toDate').value!=''){
				var jqxhr = $.post("employeeLeaveAction.do?dispatch=checkLeaveDates",$("#leaveForm" ).serialize(),{type: "data",success: function (data){} })
				.done(function(responseText) {
					if(responseText=="No Data"){
						addRow();
					}else{
						$('<div></div>').appendTo('body').html('<div><h5>'+responseText+'</h5></div>').dialog({
							modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
							width: 'auto', resizable: false,
							buttons: {
								Ok: function () {
									$(this).dialog("close");
									window.close();
								}
							},
							close: function (event, ui) {
								$(this).remove();
								window.close();
							}
						});
					}
						
				})
		    }else{
			    jQuery.blockUI( { 
					theme:     true, 
					title:    'Leave Application', 
					message:  'Please Select Date', 
					timeout:   2000 
				});
				return false;
		    }
			document.getElementById("getDetails").disabled = true;
		}
		function setLeaves(target) {		
			document.leaveForm.dispatch.value=target;
			document.leaveForm.submit();						 
		}		  			  
	
		function setApply(target) {
	    	var length = document.getElementById('leaveTblLength').value;
			var count = document.getElementById('checkedRowCount').value;	
			for(var i=1;i<=length;i++){
				if(document.getElementById('checkBox'+i).checked == true){
					$('#leaveType'+i).addClass("validate[required]");	
					$('#reasonForLeave').addClass("validate[required]");	
				}else{
					var dno=document.getElementById('leaveType'+i);
			        dno.removeAttribute("class");
			        var ano=document.getElementById('reasonForLeave');
			        ano.removeAttribute("class");
				}
			}
			if(parseInt(count)>0){
				if(parseFloat(length)>0){
					var flag = true;
					for(var i=1;i<=length;i++){
						if(document.getElementById("leaveDuration"+i).value==''){
							jQuery.blockUI({ 
								theme:     true, 
								title:    'Apply Leave', 
						 		message:  "please Specify the Leave Duration",
								timeout:   3000 
							});
							flag = false;
							return false;
						}else if(document.getElementById("leaveType"+i).value == 'select'){
							jQuery.blockUI({ 
								theme:     true, 
								title:    'Apply Leave', 
							 	message:  "please Specify the Leave Type",
								timeout:   3000 
							});
							flag = false;
							return false;
						}
					}
					
					for(var i=1;i<=length;i++){
						if(document.getElementById('checkBox'+i).checked && document.getElementById("leaveType"+i).value != 'select' && flag){	
							document.leaveForm.dispatch.value=target;
				  			document.leaveForm.submit();
						}else{
							document.getElementById("checkBox"+i).checked=false;
						}
					}
				}	
      		}else if(document.getElementById("employeeId").value==''){
				jQuery.blockUI({ 
					theme:     true, 
					title:    'Apply Leave', 
			 		message:  "please specify the EmployeeId",
					timeout:   3000 
				});
			}else if(length<=0){
				jQuery.blockUI({ 
					theme:     true, 
					title:    'Apply Leave', 
			 		message:  " select Dates for Leave",
					timeout:   3000 
				});
			}else if(document.getElementById("reasonForLeave").value==''){
				jQuery.blockUI({ 
					theme:     true, 
					title:    'Apply Leave', 
			 		message:  "please specify the Reason For Leave",
					timeout:   3000 
				});
			}else{
				jQuery.blockUI({ 
					theme:     true, 
					title:    'Apply Leave', 
					message:  "please select atleast one row",
					timeout:   3000 
				});
				return false;
			}
      	}	
		
	  function applyV() {					  			 
		var sl = document.getElementById("sl").value;
		var cl = document.getElementById("cl").value;
		var comp_off = document.getElementById("compOff").value;
		var annleave = document.getElementById("annleave").value;
		var genLeave = document.getElementById("genLeave").value;	
		var oppLeave = document.getElementById("oppLeave").value;
		var len	=	document.getElementById("leaveTblLength").value;
		var cl1=0;
		var sl1=0;
		var al1=0;var oll=0;var gll=0;
		var compOff1=0;					
		for(var i=1;i<=len;i++){
			if(document.getElementById("leaveDuration"+i).value=="Full Day"){
				if(document.getElementById("leaveType"+i).value=="comp off") {							
					compOff1 = compOff1 +1;
					if(compOff1>comp_off){							
						window.alert("Exceeding the selected leaves");
						document.getElementById("leaveType"+i).value="select";
					}
				}
				if(document.getElementById("leaveType"+i).value=="sick leave") {
					sl1 = sl1 +1; 
					if(sl1>sl){
						window.alert("Exceeding the selected leaves");
						document.getElementById("leaveType"+i).value="select";								
					}
				}
				if(document.getElementById("leaveType"+i).value=="casul leave") {
					cl1 = cl1 +1; 
					if(cl1>cl){
						window.alert("Exceeding the selected leaves ");
						document.getElementById("leaveType"+i).value="select";
					}							
				}
				if(document.getElementById("leaveType"+i).value=="Annual leave") {
					al1 = al1 +1; 
					if(al1>annleave){
						window.alert("Exceeding the selected leaves ");
						document.getElementById("leaveType"+i).value="select";
					}							
				}
				if(document.getElementById("leaveType"+i).value=="optional leave") {
					oll = oll +1; 
					if(oll>oppLeave){
						window.alert("Exceeding the selected leaves ");
						document.getElementById("leaveType"+i).value="select";
					}							
				}
				if(document.getElementById("leaveType"+i).value=="general leave") {
					gll = gll +1; 
					if(gll>genLeave){
						window.alert("Exceeding the selected leaves ");
						document.getElementById("leaveType"+i).value="select";
					}							
				}
			}
			else{
				if(document.getElementById("leaveType"+i).value=="comp off") {							
					compOff1 = compOff1 +0.5;
					if(compOff1>comp_off){							
						window.alert("Exceeding the selected leaves");
						document.getElementById("leaveType"+i).value="select";
					}
				}
				if(document.getElementById("leaveType"+i).value=="sick leave") {
					sl1 = sl1 +0.5; 
					if(sl1>sl){
						window.alert("Exceeding the selected leaves");
						document.getElementById("leaveType"+i).value="select";								
					}
				}
				if(document.getElementById("leaveType"+i).value=="casul leave") {
					cl1 = cl1 +0.5; 
					if(cl1>cl){
						window.alert("Exceeding the selected leaves ");
						document.getElementById("leaveType"+i).value="select";
					}							
				}
				if(document.getElementById("leaveType"+i).value=="Annual leave") {
					al1 = al1 +0.5; 
					if(al1>annleave){
						window.alert("Exceeding the selected leaves ");
						document.getElementById("leaveType"+i).value="select";
					}							
				}
				if(document.getElementById("leaveType"+i).value=="optional leave") {
					oll = oll +0.5; 
					if(oll>oppLeave){
						window.alert("Exceeding the selected leaves ");
						document.getElementById("leaveType"+i).value="select";
					}							
				}
				if(document.getElementById("leaveType"+i).value=="general leave") {
					gll = gll +0.5; 
					if(gll>genLeave){
						window.alert("Exceeding the selected leaves ");
						document.getElementById("leaveType"+i).value="select";
					}							
				}
			}
		}	
} 
	 
	   	function allCheckBox(){
		  var tblLength = document.getElementById("leaveTblLength").value
		  if(tblLength!=0){
			  for(var i=1;i<=tblLength;i++){
				if(document.getElementById("checkboxall").checked){
					document.getElementById("checkBox"+i).checked=true;
					calculateCheckedRowCount(i);
				 }else{
					document.getElementById("checkBox"+i).checked=false;
					calculateCheckedRowCount(i);
				 }
			  }
		  }else{
				alert("No records Exists");
				document.getElementById('checkboxall').checked=false;
		  }
		}
		
		function calculateCheckedRowCount(i){
			var tblLength = document.getElementById("leaveTblLength").value;
			var count = document.getElementById('checkedRowCount').value;
			
			if(document.getElementById('checkBox'+i).checked){
				count = parseInt(count)+1;
				if(tblLength==count){
					document.getElementById("checkboxall").checked=true;
				}
			}else{
				count = parseInt(count)-1;
				document.getElementById("checkboxall").checked=false;
			}
			document.getElementById('checkedRowCount').value = count;
		} 			  		 
				
				function clearVal() {
					document.getElementById("employeeId").value='';
					document.getElementById("employeeName").value='';
					document.getElementById("department").value='';
					document.getElementById("position").value='';
					document.getElementById("cl").value='';
					document.getElementById("sl").value='';
					document.getElementById("compOff").value='';
					document.getElementById("employeeId").readOnly	=	false;
					document.getElementById("annleave").value='';
					document.getElementById("oppLeave").value='';
					document.getElementById("genLeave").value='';
					document.getElementById("reasonForLeave").value='';
					document.getElementById("fromDate").value='';
					document.getElementById("toDate").value='';
					location.reload();
				}
				function verifyHrId(){
					var d11 ="";
					$.ajax({
						type: "POST",
						url: "ajaxAction.do?dispatch=getLoginDetails",dataType:"json",success: function(data){
							if(data.Messages.length){
								$.each(data.Messages, function(i,data){
								if(data!="" && data!=null){
									if(data.info!="Admin" && data.info!="EmpHrIdNotAvailable"){
										$("#employeeId").val( data.id );												
										document.getElementById("employeeId").readOnly=true;
										$("#employeeName").val( data.name );
										document.getElementById("employeeName").readOnly=true;
										$("#department").val( data.departmentId );												
										document.getElementById("department").readOnly=true;
										$("#position").val( data.positionId );
										document.getElementById("position").readOnly=true;
										$("#cl").val( data.casualLeave );												
										document.getElementById("cl").readOnly=true;
										$("#sl").val( data.sickLeave );
										document.getElementById("sl").readOnly=true;
										$("#compOff").val( data.compoff );
										document.getElementById("compOff").readOnly=true;	
										$("#annleave").val( data.annualLeave );
										document.getElementById("annleave").readOnly=true;	
										$("#oppLeave").val( data.optionalLeave );
										document.getElementById("oppLeave").readOnly=true;	
										$("#genLeave").val( data.generalLeave );
										document.getElementById("genLeave").readOnly=true;	
										document.getElementById("clear").disabled=true;
            							if(data.status!="Active"){
											document.getElementById("employeeId").value='';
											document.getElementById("employeeName").value='';
											document.getElementById("department").value='';
											document.getElementById("position").value='';
											document.getElementById("cl").value='';
											document.getElementById("sl").value='';
											document.getElementById("annleave").value='';
											document.getElementById("oppLeave").value='';
											document.getElementById("genLeave").value='';
											document.getElementById("reasonForLeave").value='';
											document.getElementById("fromDate").value='';
											document.getElementById("toDate").value='';
						                    document.getElementById("employeeId").readOnly	=	true;
											return false;
										}
									}else if(data.info=="EmpHrIdNotAvailable"){
										document.getElementById("employeeId").readOnly=false;	
									}else{
										document.getElementById("employeeId").readOnly=false;		
									}
								}else{
									document.getElementById("employeeId").readOnly=true;	
								}
							});
						}
					}
				}); 
			}
</script>


		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Apply Leave</h3>    
				</div>
				<form name="leaveForm"  id="leaveForm"  method="post" action="employeeLeaveAction.do"> 
					<table width="100%" border="0">
						<tr>
							<td width="8%" align="right">Employee Id<span class="mandatory">*</span></td>
							<td width="8%"><input type="text" name="employeeId" id="employeeId" class="validate[required]" />
								
							</td>	
                             <td ><input type="button" name="clear" id="clear" value="Clear" onclick="clearVal();" /> 	</td>						
							<td width="10%" align="right"> Employee Name</td>
							<td width="25%"><input type="text" name="employeeName" id="employeeName" /> </td>	
							
							<td width="8%" align="right">Department</td>
							<td><input type="text" name="department" id="department" /> </td>
						</tr><tr></tr><tr></tr><tr></tr>
						<tr>
								
							<td width="8" align="right">Position</td>
							<td><input type="text" name="position" id="position" /> </td>	
							<td></td>
							<td align="right">Casual Leaves</td>							
							 <td><input type="text" id="cl" name="cl"  readOnly /></td>	
                             						 
							 <td align="right">Sick Leaves</td>							
							 <td><input type="text" id="sl" name="sl"  readOnly /></td>								
						</tr>
						<tr></tr><tr></tr><tr></tr>
						<tr>
											 
							 <td align="right">Comp Offs</td>							
							 <td><input type="text" id="compOff" name="compOff" readOnly /></td>	
							 <td></td>
							 <td align="right">Annual Leaves</td>
							<td> <input  type="text" id="annleave" name="annleave" readOnly /	></td>	
							<td align="center">Optional Leaves</td>
							<td> <input style="width: 20%;"  type="text" id="oppLeave" name="oppLeave" readOnly>General Leaves <input style="width: 20%;"  type="text" id="genLeave" name="genLeave" readOnly><span></span></td>	
							  
								
								
						</tr> 
						<tr></tr><tr></tr><tr></tr>
						<tr>	
                               <td  align="right">From Date<span class="mandatory">*</span></td>
							 <td><input type="text" name="fromDate" id="fromDate" readonly autocomplete='off' class="validate[required]" /> </td>	
<td></td>				   								
							  <td align="right">To Date<span class="mandatory">*</span></td>							
							 <td><input type="text" id="toDate" name="toDate" readonly autocomplete='off' class="validate[required]"/></td>	
							
							 <td align="right">Reason For Leave<span class="mandatory">*</span></td>							
							 <td><textarea id="reasonForLeave" name="reasonForLeave"   maxlength='499' class="validate[required] text-input" /></textarea></td>
                                            <td><input type="hidden" id="days" name="days"/></td>
							 
						</tr><tr></tr><tr></tr><tr></tr><tr></tr><tr></tr>  
						<tr  ><td></td><td></td><td></td><td></td><td  >
							 <input align="center"  type="button" style="background: #51fd26d4;" name="getDetails" id="getDetails" value="Add" style="height:25px;width:85px" onClick="getLeaveDatesList();"> </td></tr>
						
						<tr>
						
						<tr>
						<tr>
							<td colspan="10">
								<table id="leaveTbl" width="100%">
									<thead>
										<tr class="hder" >
											<th>Check Box<input type="checkbox" id="checkboxall" name="checkboxall" value="" onclick='allCheckBox();'></th>
											<th>Date</th>
											<th>Day</th>
											<th>Leave Duration<span class="mandatory">*</span></th>	
											<th>Leave Type<span class="mandatory">*</span></th>										
										</tr>
									</thead>
									<input name="leaveTblLength" id="leaveTblLength" type="hidden" value="0" />
								</table>
							</td>
						</tr>	
						<tr>
							<td colspan="10" align="right">
								<input type="button" id="apply" name="apply" value="Apply" onclick="setApply('saveLeavesOfEmployee');" >
							</td>
						</tr>
					</table>
					<input type="hidden" id="dispatch" name="dispatch" />		
					<input type="hidden" name="checkedRowCount" id="checkedRowCount" value="0" />
				</form>
			</div>
		</div>
	</body>
</html>