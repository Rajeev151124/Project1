<%@ page import="com.cgsl.neura.bean.RosterDetailedTbl" %>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@page import="org.apache.struts.Globals"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Iterator"%>
<%@ page import ="java.text.SimpleDateFormat" %>
<%! @SuppressWarnings("rawtypes") %>
<% Utility util = Utility.getInstance(); %>
<jsp:useBean id="form" class="com.cgsl.neura.bean.RosterDetailedTbl" scope="page" />
	<head>
		<style>
                .pointerEvents{
                pointer-events:none !important;
                }
		</style>
		<script type="text/javascript" src="js/ajax.js"></script>
		<script>
		
			<%	TokenProcessor tp		=	TokenProcessor.getInstance();
				tp.saveToken(request);	%>
		
			$(function() {
				$('#fromDate').datepicker({ 
					minDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
					yearRange: "0:+100"
				});
				$('#toDate').datepicker({ 
				 	minDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
					yearRange: "0:+100"
				});
			});
			
			function set(target){		
					$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 3000)
				document.rosterUpdation.dispatch.value	=	target;
			}
			
			$(document).ready(function(){
				$("#department option[value='1525']").hide();
				$("#rosterUpdation").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});	
		<%		if(request.getAttribute("status")!=null) {
					String status 	=	(String)request.getAttribute("status");   %>
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Roster', 
						message:  '<%=status%>', 
						timeout:   2500 
					});
		<%		}	%>
				loadValues();
			});

			function loadValues(){
			<%	if(request.getAttribute("formBean")!=null){
					form	=	(RosterDetailedTbl)request.getAttribute("formBean");
					SimpleDateFormat sdf = 	new SimpleDateFormat("dd/MM/yyyy");
					if(form.getRosterHeaderTbl()!=null && form.getRosterHeaderTbl().getFromDate()!=null ){%>
						document.getElementById("fromDate").value='<%=sdf.format(form.getRosterHeaderTbl().getFromDate())%>';
				<%	}
					if(form.getRosterHeaderTbl()!=null && form.getRosterHeaderTbl().getToDate()!=null ){%>
						document.getElementById("toDate").value='<%=sdf.format(form.getRosterHeaderTbl().getToDate())%>';
				<%	}	
				}%>
			}

			function checkDate(){
				var fromHour	=	document.getElementById('fromHour').value;
				var toHour		=	document.getElementById('toHour').value;
				var fromTime	=	document.getElementById('fromMin').value;
				var toTime		=	document.getElementById('toMin').value;
				if(parseInt(fromHour)>parseInt(toHour)){
					alert("From Hour should be less than To Hour");
					document.getElementById('toHour').value="";
				}else if(parseInt(fromHour)==parseInt(toHour)){
					if(parseInt(fromTime)>parseInt(toTime)){
						alert("From Minutes should be less than To Minutes");
						document.getElementById('toMin').value="";
					}
				}
				emptyBreakTiming();
			}
			
			function emptyBreakTiming(){
				document.getElementById('firstToHour').value="";
				document.getElementById('firstToMin').value="";
				document.getElementById('firstFromHour').value="";
				document.getElementById('firstFromMin').value="";
				$('#firstToHour').removeClass("validate[required]");
				$('#firstFromHour').removeClass("validate[required]");
				$('#firstToMin').removeClass("validate[required]");
				$('#firstFromMin').removeClass("validate[required]");
				
				document.getElementById('secndToHour').value="";
				document.getElementById('secndToMin').value="";
				document.getElementById('secndFromHour').value="";
				document.getElementById('secndFromMin').value="";
				$('#secndToHour').removeClass("validate[required]");
				$('#secndFromHour').removeClass("validate[required]");
				$('#secndToMin').removeClass("validate[required]");
				$('#secndFromMin').removeClass("validate[required]");
				
				document.getElementById('thirdToHour').value="";
				document.getElementById('thirdToMin').value="";
				document.getElementById('thirdFromHour').value="";
				document.getElementById('thirdFromMin').value="";
				$('#thirdToHour').removeClass("validate[required]");
				$('#thirdFromHour').removeClass("validate[required]");
				$('#thirdToMin').removeClass("validate[required]");
				$('#thirdFromMin').removeClass("validate[required]");
			}
			
			function checkIntervalGap( breakTime ){
				var fromHour	=	document.getElementById('fromHour').value;
				var toHour		=	document.getElementById('toHour').value;
				var fromTime	=	document.getElementById('fromMin').value;
				var toTime		=	document.getElementById('toMin').value;
				
				var bfromHour	=	document.getElementById(breakTime+'FromHour').value;
				var btoHour		=	document.getElementById(breakTime+'ToHour').value;
				var bfromMin	=	document.getElementById(breakTime+'FromMin').value;
				var btoMin		=	document.getElementById(breakTime+'ToMin').value;
				var slotDiff	=	document.getElementById('maxPatients').value;
				var flag		=	"false";
				
				/*if(bfromMin==""){
					bfromMin=0;
				}
				if(btoMin==""){
					btoMin=0;
				}*/
				if(fromTime==""){
					fromTime=0;
				}
				if(toTime==""){
					toTime=0;
				}
				//Before Break timing main timings should be entered
				if(fromHour=="" || toHour==""){
					alert("Please Enter Main From Time and To Time");
					flag="true";
					document.getElementById(breakTime+'ToHour').value="";
					document.getElementById(breakTime+'ToMin').value="";
					document.getElementById(breakTime+'FromHour').value="";
					document.getElementById(breakTime+'FromMin').value="";
					return;
				}
				//Before adding break timings slots intervval should be there
				if(slotDiff==""){
					alert('Please Enter Slots Interval First');
					document.getElementById(breakTime+'ToHour').value="";
					document.getElementById(breakTime+'ToMin').value="";
					document.getElementById(breakTime+'FromHour').value="";
					document.getElementById(breakTime+'FromMin').value="";
					flag		=	"true";
					return;
				}
				
				//Maintaining sequence of break timing and arranging them  in increasing order
				if(breakTime=="first"){
					if(bfromHour==fromHour && bfromMin==fromTime && btoHour==toHour && btoMin==toTime){
						document.getElementById('firstToHour').value="";
						document.getElementById('firstToMin').value="";
						document.getElementById('firstFromHour').value="";
						document.getElementById('firstFromMin').value="";
						alert("Break Timings Should not Match with Main Timings");
						flag="true";
						return;
					}
				}else if(breakTime=="secnd"){
					if($('#firstFromHour').val()=="" || $('#firstToHour').val()==""){
						alert("Please Enter First Break Values");
						document.getElementById('secndToHour').value="";
						document.getElementById('secndToMin').value="";
						document.getElementById('secndFromHour').value="";
						document.getElementById('secndFromMin').value="";
						flag="true";
						return;	
					}else{
						if(parseInt(bfromHour) <= parseInt($('#firstToHour').val())){
							if(parseInt(bfromHour) == parseInt($('#firstToHour').val())){
								if(parseInt(bfromMin) <= parseInt($('#firstToMin').val())){
									document.getElementById('secndFromHour').value="";
									document.getElementById('secndFromMin').value="";
									alert("Second Break Time Should Be Greater Than First Break Time");
									flag="true";
									return;
								}
							}else{	
								document.getElementById('secndFromHour').value="";
								alert("Second Break Time Should Be Greater Than First Break Time");
								flag="true";
								return;
							}	
						}
					}	
				}else if(breakTime=="third"){
					if($('#secndFromHour').val()=="" || $('#secndToHour').val()==""){
						alert("Please Enter Second Break Values");
						document.getElementById('thirdToHour').value="";
						document.getElementById('thirdToMin').value="";
						document.getElementById('thirdFromHour').value="";
						document.getElementById('thirdFromMin').value="";
						flag="true";
						return;	
					}else{
						if(parseInt(bfromHour) <= parseInt($('#secndToHour').val())){
							if(parseInt(bfromHour) == parseInt($('#secndToHour').val())){
								if(parseInt(bfromMin) <= parseInt($('#secndToMin').val())){
									document.getElementById('thirdFromHour').value="";
									document.getElementById('thirdFromMin').value="";
									alert("Third Break Time Should Be Greater Than Second Break Time");
									flag="true";
									return;
								}
							}else{
								document.getElementById('thirdFromHour').value="";
								alert("Third Break Time Should Be Greater Than Second Break Time");
								flag="true";
								return;
							}	
						}
					}
				}
				
				//removing and adding validations
				if(bfromHour!=''){
					$('#'+breakTime+'FromHour').addClass("validate[required]");
					$('#'+breakTime+'ToHour').addClass("validate[required]");
					$('#'+breakTime+'FromMin').addClass("validate[required]");
					$('#'+breakTime+'ToMin').addClass("validate[required]");
				}else{
					if(btoHour!=""){
						$('#'+breakTime+'FromHour').addClass("validate[required]");
						$('#'+breakTime+'ToHour').addClass("validate[required]");
						$('#'+breakTime+'FromMin').addClass("validate[required]");
						$('#'+breakTime+'ToMin').addClass("validate[required]");
					}else{
						$('#'+breakTime+'FromHour').removeClass("validate[required]");
						$('#'+breakTime+'ToHour').removeClass("validate[required]");
						$('#'+breakTime+'FromMin').removeClass("validate[required]");
						$('#'+breakTime+'ToMin').removeClass("validate[required]");
					}
				}
				
				//Checking between Break Times
				if(parseInt(bfromHour)>parseInt(btoHour)){
					alert("Break From Hour should be less than Break To Hour");
					document.getElementById(breakTime+'ToHour').value="";
					flag		=	"true";
					return;
				}else if(parseInt(bfromHour)==parseInt(btoHour)){
					if(parseInt(bfromMin)>=parseInt(btoMin)){
						alert("Break From Minutes should be less than Break To Minutes");
						document.getElementById(breakTime+'ToMin').value="";
						flag	=	"true";
						return;
					}
				}
				//Checking between Break From Time and Main From time
				if(parseInt(bfromHour)<parseInt(fromHour)){
					alert("Break From Hour should be Greater than Main Hour");
					document.getElementById(breakTime+'FromHour').value="";
					flag	=	"true";
					return;
				}else if(parseInt(bfromHour)==parseInt(fromHour)){
					if(parseInt(bfromMin)<parseInt(fromTime)){
						alert("Break From Minutes should be Greater than Main From Minutes");
						document.getElementById(breakTime+'FromMin').value="";
						flag	=	"true";
						return;
					}
				}
				//checking between Break To Time and Main To Time
				if(parseInt(btoHour)>parseInt(toHour)){
					alert("Break To Hour should be Less than Main To Hour");
					document.getElementById(breakTime+'ToHour').value="";
					flag	=	"true";
					return;
				}else if(parseInt(btoHour)==parseInt(toHour)){
					if(parseInt(btoMin)>parseInt(toTime)){
						alert("Break To Minutes should be Lesser than Main To Minutes");
						document.getElementById(breakTime+'ToMin').value="";
						flag	=	"true";
						return;
					}
				}
				//Checking between Break From time and Main to Time
				if(parseInt(bfromHour)>parseInt(toHour)){
					alert("Break From Hour should be Less than Main To Hour");
					document.getElementById(breakTime+'FromHour').value="";
					flag	=	"true";
					return;
				}else if(parseInt(bfromHour)==parseInt(toHour)){
					if(parseInt(bfromMin)>parseInt(toTime)){
						alert("Break From Minutes should be Less than Main To Minutes");
						document.getElementById(breakTime+'FromMin').value="";
						flag	=	"true";
						return;
					}
				}
				
				if(flag=="false"){
					var mainFrmMin	=	(parseInt(fromHour)*60)+parseInt(fromTime);
					var mainToMin	=	(parseInt(toHour)*60)+parseInt(toTime);
					
					var fmin	=	(parseInt(bfromHour)*60)+parseInt(bfromMin);
					var tmin	=	(parseInt(btoHour)*60)+parseInt(btoMin);
					
					var mainDiff	=	(parseInt(fmin)-parseInt(mainFrmMin))%parseInt(slotDiff);
					var betwnDiff	=	(parseInt(tmin)-parseInt(fmin))%parseInt(slotDiff);
					
					if(parseInt(mainDiff)>0 || parseInt(betwnDiff)>0){
						alert('Difference should be in multiple');
						document.getElementById(breakTime+'ToHour').value="";
						document.getElementById(breakTime+'ToMin').value="";
					}
					//console.log("----mainDiff----"+mainDiff);
					//console.log("----betwnDiff----"+betwnDiff);
				}
			}

			function checkTimes(target)  {
				// toDay Date
				var date 		= 	new Date();
				var cur_date 	= 	date.getDate();
				var cur_month 	= 	date.getMonth();
				cur_month 		= 	cur_month + 1;
				if(cur_month < 10) {
					cur_month	=	"0"+cur_month;
				}
				if(cur_date < 10) {
					cur_date	=	"0"+cur_date;
				}
				var cur_year 	= 	date.getFullYear();
				var curDate		= 	cur_date + '/'+ cur_month + '/'+ cur_year;
				// current times
				var curHour		=	date.getHours();
				var curMin		=	date.getMinutes();
				// from time : to time
				var fromDate 	=	document.getElementById("fromDate").value;
				var fromHour	= 	document.getElementById("fromHour").value;
				var fromMin		= 	document.getElementById("fromMin").value;
				var toHour		= 	document.getElementById("toHour").value;
				var toMin		= 	document.getElementById("toMin").value;	
				if(fromDate == curDate) {
					if(parseInt(fromHour) <= parseInt(curHour)) {
						if(parseInt(fromHour) == parseInt(curHour)) {
							if(parseInt(fromMin) < parseInt(curMin)) {
								jQuery.blockUI({ 
									theme:     true, 
									title:    'Roaster Creation', 
									message:  'From Minute must be Greater than Current Minute', 
									timeout:   2000 
								});
								return false;
							}
						} else {
							jQuery.blockUI({ 
								theme:     true, 
								title:    'Roaster Creation', 
								message:  'From Hour must be Greater than Current Hour', 
								timeout:   2000 
							});
							return false;
						}
					}
					if(parseInt(toHour) <= parseInt(fromHour)) {
						if(parseInt(toHour) == parseInt(fromHour)) {
							if(parseInt(toMin) < parseInt(fromMin)) {
								jQuery.blockUI({ 
									theme:     true, 
									title:    'Roaster Creation', 
									message:  'To Minute must be Greater than From Minute', 
									timeout:   2000 
								});
								return false;
							} else if(parseInt(toMin) == parseInt(fromMin)) {
								jQuery.blockUI({ 
									theme:     true, 
									title:    'Roaster Creation', 
									message:  'From Time and To Time should not be Equal', 
									timeout:   2000 
								});
								return false;
							}
						} else {
							jQuery.blockUI({ 
								theme:     true, 
								title:    'Roaster Creation', 
								message:  'To Hour must be Greater than From Hour', 
								timeout:   2000 
							});
							return false;
						}
					}
				}
				set(target);
			}	
			
				function getEmpTypeByDept(deptID,doctorfield)
		{ 
				if(deptID==""){
					alert("Please Select valid Speciality Type");
			return false;
			}
				var deptID 		=	deptID;
				fieldName 		=	doctorfield;
				xmlHttp=GetXmlHttpObject();
			if (xmlHttp==null)
			{
				alert ("Your browser does not support AJAX!");
				return;
			} 
			else
				{
					var url        =   "ajaxAction.do?dispatch=getEmpTypeByDept&deptID="+deptID;
					xmlHttp.onreadystatechange=stateChanged;
						xmlHttp.open("GET",url,true);
						xmlHttp.send(null);
						jQuery.blockUI({ css: { 
					border: 'none', 
					padding: '10px', 
					backgroundColor: '#000', 
					'-webkit-border-radius': '10px', 
					'-moz-border-radius': '10px', 
					opacity: .5, 
					color: '#fff'
					} });
				}
		}

		function getRoaster(str,str1,name)
			{
			   if(str==""){ 
			   alert("Please Select valid Resource Type");
			return false;
			}
				var roaster	=	str;
				var deptID	=	str1;
				fieldName 	=	name;
				xmlHttp		=	GetXmlHttpObject();
				if (xmlHttp==null)
				{
					alert ("Your browser does not support AJAX!");
					return;
				} 
				else{
					var url = "ajaxAction.do?dispatch=getRoaster1&deptID="+deptID+"&resourceType="+roaster;
					xmlHttp.onreadystatechange=stateChanged;
					xmlHttp.open("GET",url,true);
					xmlHttp.send(null);
					jQuery.blockUI({ css: { 
					border: 'none', 
					padding: '10px', 
					backgroundColor: '#000', 
					'-webkit-border-radius': '10px', 
					'-moz-border-radius': '10px', 
					opacity: .5, 
					color: '#fff'
					} });
				}	
					
			}

			
			
		</script>
	</head>	
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Multiple Roster Updation</h3>    
				</div>
				<form name="rosterUpdation" id="rosterUpdation" action="multiRosterUpdationAction.do" method="post">
					<div id="items">
						<table width="100%">	
							<tr id="deptRow">
								<td align=right width="37%" >Speciality <span class="mandatory">*</span></td>
								<td  width="51%" >
									<select id="department" name="department" onChange="getEmpTypeByDept(this.value,'resourceType')" class="input_field_mdropdown validate[required]">
										<option value="">Select</option>
							<% 			try{
											Hashtable ht		= 	util.getDepartmentListByCondition();
											ArrayList listOfIds =	(ArrayList) ht.get("Ids");
											int id			=	0;
											String desc			=	"";
											int deptId 			= 	0;											
											if(form.getRosterHeaderTbl() != null && form.getRosterHeaderTbl().getEmpDetailsTbl()!=null && form.getRosterHeaderTbl().getEmpDetailsTbl().getMasterDepartmentTblByDeptId()!=null) {
												deptId			=	form.getRosterHeaderTbl().getEmpDetailsTbl().getMasterDepartmentTblByDeptId().getDeptId();
											} 
											if(listOfIds != null) {
												for(int i=0;i<listOfIds.size();i++) {
													id 			= 	Integer.parseInt(listOfIds.get(i).toString());
													desc 		= 	ht.get(id).toString();
													if(deptId == id) { %>
														<option value="<%=id%>" selected="selected"> <%=desc%></option>
							<%						} else {  %>
														<option value="<%=id%>" > <%=desc%></option>
							<%						}
												} 
											}
										} catch (Exception e) {
											e.printStackTrace();
										}	%>
									</select> 
								</td>
							</tr>
							<tr id="resTypeRow">
								<td width="37%" align="right">Resource Type <span class="mandatory">*</span></td>
								<td width="51%">
									<select id="resourceType" name="resourceType" onChange="getRoaster(this.value,document.rosterUpdation.department.value,'resource')" class="input_field_mdropdown validate[required]">
										<option value="">Select</option>
							<% 			try{
											Hashtable ht		= 	util.getEmpTypeList();
											ArrayList listOfIds =	(ArrayList) ht.get("Ids");
											Integer id			=	0;
											String desc			=	"";
											int empTypeID 			= 	0;											
											if(form.getRosterHeaderTbl() != null && form.getRosterHeaderTbl().getEmpDetailsTbl()!=null && form.getRosterHeaderTbl().getEmpDetailsTbl().getMasterEmpTypeTbl()!=null ) {
												empTypeID		=	form.getRosterHeaderTbl().getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId(); 
											} 
											if(listOfIds != null) {
												for(int i=0;i<listOfIds.size();i++) {
													id 			= 	Integer.parseInt(listOfIds.get(i).toString());
													desc 		= 	ht.get(id).toString();
													if(empTypeID == id) {  %>
														<option value="<%=id%>" selected="selected"> <%=desc%></option>
								<%					} else {  %>
														<option value="<%=id%>" > <%=desc%></option>
								<%					}
												} 
											}
										} catch (Exception e) {
											e.printStackTrace();
										}	%>
									</select>
								</td>
							</tr>
							<tr>
								<td align=right>Resource Name <span class="mandatory">*</span></td>
								<td>
									<select id="resource" name="resource" class="input_field_mdropdown validate[required]">
										<option value="">Select</option>
									<%	long	empID	=	0;
										if(form.getRosterHeaderTbl() != null && form.getRosterHeaderTbl().getEmpDetailsTbl()!=null ) {
											empID		=	form.getRosterHeaderTbl().getEmpDetailsTbl().getEmployeeId(); 
											String resourceName	=	util.getEmpNameFromEmpId(empID);%>
											<option value="<%=empID%>" selected="selected"><%=resourceName%></option>
									<%	} 	%>
									</select>
								</td>	
							</tr>
							<tr id="fullDateRow">
								<td align=right>Date [From <span class="mandatory">*</span> - To <span class="mandatory">*</span> ]</td>
								<td>
									<input type="text" class="input_field_medium validate[required,custom[custdate],future[now]] text-input datepicker" id="fromDate" name="fromDate" value="" maxlength="10" readOnly="true" />
									&nbsp;- &nbsp;			  
									<input type="text" class="input_field_medium validate[required,custom[custdate],future[#fromDate]] text-input datepicker" id="toDate" name="toDate" value="" maxlength="10" readOnly="true" /> 
								</td>
							</tr>
							<tr>
								<td align=right>Time [From <span class="mandatory">*</span> - To <span class="mandatory">*</span> ]</td>
								<td >
								<%	SimpleDateFormat sdf1 = new SimpleDateFormat("HH:mm:ss");
									int hours = 0, mins =0; 
									if(form.getFromTime() != null && !form.getFromTime().equals("")) {
										String time =  sdf1.format(form.getFromTime());
										if(time!=null && !time.equals("") ){
											String t[] = time.split(":");
											hours = Integer.parseInt(t[0]);
											mins = Integer.parseInt(t[1]);
										}	
									}	%>
									<select id="fromHour" name="fromHour" class="input_field_color validate[required]" onChange="checkDate();">
										<option value=""></option>
									<%	for(int hh=1;hh<=23;hh++){
											if(hh==hours){			  %>
												<option selected value="<%=hh%>"><%=hh%></option>
										<%	}else{	%>
												<option value="<%=hh%>"><%=hh%></option>
										<%	}
										}	%>
									</select> &nbsp;(hh)&nbsp;
									<select id="fromMin" name="fromMin" class="input_field_color validate[required]" onChange="checkDate();">
										<option value=""></option>
									<%	for(int ss=0;ss<=59;ss++){
											if(ss==mins){	%>
												<option selected value="<%=ss%>"><%=ss%></option>
										<%	}else{	%>
												<option value="<%=ss%>"><%=ss%></option>
										<%	}
										}	%>
									</select>&nbsp; (mm)&nbsp;&nbsp;/
								<%	int hours1 = 0, mins1 =0; 
									if(form.getToTime() != null && !form.getToTime().equals("")) {				
										String time1 = sdf1.format(form.getToTime());;
										if(time1!=null && !time1.equals("") ){
											String t1[] = time1.split(":");
											hours1 = Integer.parseInt(t1[0]);
											mins1 = Integer.parseInt(t1[1]);
										}
									}  %>
									<select id="toHour" name="toHour" class="input_field_color validate[required]" onChange="checkDate();">
										<option value=""></option>
									<%	for(int hh=1;hh<=23;hh++){						
											if(hh==hours1){	  %>
												<option selected value="<%=hh%>"><%=hh%></option>
										<%	}else{	%>
												<option value="<%=hh%>"><%=hh%></option>
										<%	}
										}	%>
									</select> &nbsp;(hh)&nbsp;
									<select id="toMin" name="toMin" class="input_field_color validate[required]" onChange="checkDate();">
										<option value=""></option>
									<%	for(int ss=0;ss<=59;ss++){		  
											if(ss==mins1) {%>
												<option selected value="<%=ss%>"><%=ss%></option>
										<%	}else{	%>
												<option value="<%=ss%>"><%=ss%></option>
										<%	}
										}	%>
									</select> &nbsp; (mm)
								</td>
							</tr>
							<tr>
								<td align=right>Slots Interval (In min.) <span class="mandatory">*</span></td>
								<td >
								<%	if(form.getMaxPatients() != null) {%>
										<input type="text" class="input_field_medium validate[required,custom[onlyNumbers],minSize[1],maxSize[2]]" id="maxPatients" maxlength="8" name="maxPatients" value="<%=form.getMaxPatients()%>" onchange="emptyBreakTiming()" />
								<%	}else { %>
										<input type="text" class="input_field_medium validate[required,custom[onlyNumbers],minSize[1],maxSize[2]]" id="maxPatients" maxlength="8" name="maxPatients" value="" onchange="emptyBreakTiming()" />
								<%	} %>
								</td>
							</tr>
							<tr>
								<td align=right>First Break [From- To]</td>
								<td>
						<%			int hours3=-1, mins3=-1 ; 
									if(form.getBreak1FromTime() != null && !form.getBreak1FromTime().equals("")) {
										String time3 =  sdf1.format(form.getBreak1FromTime());
										if(time3!=null && !time3.equals("")){
											String t3[] = time3.split(":");
											//System.out.println("t[]:"+t3[0]+":"+t3[1]);
											hours3 = Integer.parseInt(t3[0]);
											mins3 = Integer.parseInt(t3[1]);
										}	
									}	%>
									<select id="firstFromHour" name="firstFromHour" class="input_field_color" onChange="checkIntervalGap('first');">
										<option value=""></option>
						<%				for(int hh3=1;hh3<=23;hh3++){
											if(hh3==hours3){			  %>
												<option selected value="<%=hh3%>"><%=hh3%></option>
						<%					}else{	%>
												<option value="<%=hh3%>"><%=hh3%></option>
						<%					}
										}	%>
									</select> &nbsp;(hh)&nbsp;
									<select id="firstFromMin" name="firstFromMin" class="input_field_color" onChange="checkIntervalGap('first');">
										<option value=""></option>
						<%				for(int ss3=0;ss3<=59;ss3++){
											if(ss3==mins3){	%>
												<option selected value="<%=ss3%>"><%=ss3%></option>
						<%					}else{	%>
												<option value="<%=ss3%>"><%=ss3%></option>
						<%					}
										}	%>
									</select>&nbsp; (mm)&nbsp;&nbsp;/
						<%			int hours4=-1 , mins4=-1; 
									if(form.getBreak1ToTime() != null && !form.getBreak1ToTime().equals("")) {				
										String time4 = sdf1.format(form.getBreak1ToTime());;
										if(time4!=null && !time4.equals("")){
											String t4[] = time4.split(":");
											//System.out.println("t[]:"+t4[0]+":"+t4[1]);
											hours4 = Integer.parseInt(t4[0]);
											mins4 = Integer.parseInt(t4[1]);
										}
									}  %>
									<select id="firstToHour" name="firstToHour" class="input_field_color" onChange="checkIntervalGap('first');">
										<option value=""></option>
						<%				for(int hh4=1;hh4<=23;hh4++){						
											if(hh4==hours4){	  %>
												<option selected value="<%=hh4%>"><%=hh4%></option>
						<%					}else{	%>
												<option value="<%=hh4%>"><%=hh4%></option>
						<%					}
										}	%>
									</select> &nbsp;(hh)&nbsp;
									<select id="firstToMin" name="firstToMin" class="input_field_color" onChange="checkIntervalGap('first');">
										<option value=""></option>
						<%				for(int ss4=0;ss4<=59;ss4++){		  
											if(ss4==mins4) {%>
												<option selected value="<%=ss4%>"><%=ss4%></option>
						<%					}else{	%>
												<option value="<%=ss4%>"><%=ss4%></option>
						<%					}
										}	%>
									</select> &nbsp; (mm) </td>
							</tr>
							<tr>
								<td align=right>Second Break [From - To]</td>
								<td>
						<%			int hours5=-1, mins5=-1; 
									if(form.getBreak2FromTime() != null && !form.getBreak2FromTime().equals("")) {
										String time5 =  sdf1.format(form.getBreak2FromTime());
										if( time5!=null && !time5.equals("")){
											String t5[] = time5.split(":");
											//System.out.println("t[]:"+t[0]+":"+t[1]);
											hours5 = Integer.parseInt(t5[0]);
											mins5 = Integer.parseInt(t5[1]);
										}	
									}	%>
									<select id="secndFromHour" name="secndFromHour" class="input_field_color " onChange="checkIntervalGap('secnd');">
										<option value=""></option>
						<%				for(int hh5=1;hh5<=23;hh5++){
											if(hh5==hours5){			  %>
												<option selected value="<%=hh5%>"><%=hh5%></option>
						<%					}else{	%>
												<option value="<%=hh5%>"><%=hh5%></option>
						<%					}
										}	%>
									</select> &nbsp;(hh)&nbsp;
									<select id="secndFromMin" name="secndFromMin" class="input_field_color" onChange="checkIntervalGap('secnd');">
										<option value=""></option>
						<%				for(int ss5=0;ss5<=59;ss5++){
											if(ss5==mins5){	%>
												<option selected value="<%=ss5%>"><%=ss5%></option>
						<%					}else{	%>
												<option value="<%=ss5%>"><%=ss5%></option>
						<%					}
										}	%>
									</select>&nbsp; (mm)&nbsp;&nbsp;/
						<%			int hours16=-1, mins16=-1; 
									if(form.getBreak2ToTime() != null && !form.getBreak2ToTime().equals("")) {				
										String time16 = sdf1.format(form.getBreak2ToTime());;
										if(time16!=null && !time16.equals("")){
											String t16[] = time16.split(":");
											//System.out.println("t[]:"+t6[0]+":"+t6[1]);
											hours16 = Integer.parseInt(t16[0]);
											mins16 = Integer.parseInt(t16[1]);
										}
									}  %>
									<select id="secndToHour" name="secndToHour" class="input_field_color" onChange="checkIntervalGap('secnd');">
										<option value=""></option>
						<%				for(int hh6=1;hh6<=23;hh6++){						
											if(hh6==hours16){	  %>
												<option selected value="<%=hh6%>"><%=hh6%></option>
						<%					}else{	%>
												<option value="<%=hh6%>"><%=hh6%></option>
						<%					}
										}	%>
									</select> &nbsp;(hh)&nbsp;
									<select id="secndToMin" name="secndToMin" class="input_field_color" onChange="checkIntervalGap('secnd');">
										<option value=""></option>
						<%				for(int ss6=0;ss6<=59;ss6++){		  
											if(ss6==mins16) {%>
												<option selected value="<%=ss6%>"><%=ss6%></option>
						<%					}else{	%>
												<option value="<%=ss6%>"><%=ss6%></option>
						<%					}
										}	%>
									</select> &nbsp; (mm) </td>
							</tr>
							<tr>
								<td align=right>Third Break [From - To]</td>
								<td>
						<%			int hours7=-1, mins7=-1; 
									if(form.getBreak3FromTime() != null && !form.getBreak3FromTime().equals("")) {
										String time7 =  sdf1.format(form.getBreak3FromTime());
										if( time7!=null && !time7.equals("")){
											String t7[] = time7.split(":");
											//System.out.println("t[]:"+t[0]+":"+t[1]);
											hours7 = Integer.parseInt(t7[0]);
											mins7 = Integer.parseInt(t7[1]);
										}	
									}	%>
									<select id="thirdFromHour" name="thirdFromHour" class="input_field_color" onChange="checkIntervalGap('third');">
										<option value=""></option>
						<%				for(int hh7=1;hh7<=23;hh7++){
											if(hh7==hours7){			  %>
												<option selected value="<%=hh7%>"><%=hh7%></option>
						<%					}else{	%>
												<option value="<%=hh7%>"><%=hh7%></option>
						<%					}
										}	%>
									</select> &nbsp;(hh)&nbsp;
									<select id="thirdFromMin" name="thirdFromMin" class="input_field_color" onChange="checkIntervalGap('third');">
										<option value=""></option>
						<%				for(int ss7=0;ss7<=59;ss7++){
											if(ss7==mins7){	%>
												<option selected value="<%=ss7%>"><%=ss7%></option>
						<%					}else{	%>
												<option value="<%=ss7%>"><%=ss7%></option>
						<%					}
										}	%>
									</select>&nbsp; (mm)&nbsp;&nbsp;/
						<%			int hours18=-1, mins18=-1; 
									if(form.getBreak3ToTime() != null && !form.getBreak3ToTime().equals("")) {				
										String time18 = sdf1.format(form.getBreak3ToTime());
										if( time18!=null && !time18.equals("")){
											String t18[] = time18.split(":");
											//System.out.println("t[]:"+t[0]+":"+t[1]);
											hours18 = Integer.parseInt(t18[0]);
											mins18 = Integer.parseInt(t18[1]);
										}
									}  %>
									<select id="thirdToHour" name="thirdToHour" class="input_field_color" onChange="checkIntervalGap('third');">
										<option value=""></option>
						<%				for(int hh8=1;hh8<=23;hh8++){						
											if(hh8==hours18){	  %>
												<option selected value="<%=hh8%>"><%=hh8%></option>
						<%					}else{	%>
												<option value="<%=hh8%>"><%=hh8%></option>
						<%					}
										}	%>
									</select> &nbsp;(hh)&nbsp;
									<select id="thirdToMin" name="thirdToMin" class="input_field_color" onChange="checkIntervalGap('third');">
										<option value=""></option>
						<%				for(int ss8=0;ss8<=59;ss8++){		  
											if(ss8==mins18) {%>
												<option selected value="<%=ss8%>"><%=ss8%></option>
						<%					}else{	%>
												<option value="<%=ss8%>"><%=ss8%></option>
						<%					}
										}	%>
									</select> &nbsp; (mm) </td>
							</tr>
							<tr>
								<td class=tblFooters align=right colSpan=5>
									<input type="submit" onClick="return checkTimes('mutlipleRosterUpdates');" class="addPointerEvents" value="Update Roster" size="8"/> 
									<input type="reset" id="reset" name ="reset" value="Reset" onclick="$('#rosterUpdation').validationEngine('hideAll');set('reset')"/>
									<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
									<input type="hidden" id="dispatch" name="dispatch"/>	
								</td>
							</tr>
						</table>
					</div>	
				</FORM>
			</div>
		</div>
	</body>