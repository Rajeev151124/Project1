<%@ page import="com.cgsl.neura.hrBean.HrEmpRoasterDetailTbl" %>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="com.cgsl.neura.hrutility.HrUtility" %>
<%@ page import="java.util.Iterator"%>
<%@ page import ="java.text.SimpleDateFormat" %>
<%! @SuppressWarnings("rawtypes") %>
<% Utility util = Utility.getInstance(); 
   HrUtility util1 = HrUtility.getInstance(); %>
<jsp:useBean id="form" class="com.cgsl.neura.hrBean.HrEmpRoasterDetailTbl" scope="page" />
	<head>
		<script type="text/javascript" src="js/ajax.js"></script>
		<script>
			<%	TokenProcessor tp		=	TokenProcessor.getInstance();
				tp.saveToken(request);	%>
		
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
			
			function addRow(target) {
				var formStatus = $('#updateMultiRoaster').validationEngine('validate');
				if(formStatus) {
					myArray		=	new Array();
					myArray[0]	=	"sunday";
					myArray[1]	=	"monday";
					myArray[2]	=	"tuesday";
					myArray[3]	=	"wednesday";
					myArray[4]	=	"thursday";
					myArray[5]	=	"friday";
					myArray[6]	=	"saturday";
					var fromDate =	document.getElementById("fromDate").value;
					var toDate  =	document.getElementById("toDate").value;
					var t1 = fromDate;
					var t2 = toDate;
					var day = new Date();
					var x=t1.split("/");     
					var y=t2.split("/");
					var date1=new Date(x[2],(x[1]-1),x[0]);
					var date2=new Date(y[2],(y[1]-1),y[0]);
					var one_day=1000*60*60*24; 
					var month1=x[1]-1;
					var month2=y[1]-1;
					var _Diff=Math.ceil((date2.getTime()-date1.getTime())/(one_day)); 
					if(_Diff>7)
						_Diff= 7;
					var dates = new Array(_Diff);
					var dat = "";
					var d =0;
					for(var i=0;i<=_Diff;i++){
						d = new Date(date1); 
						var long =d.getTime()+one_day;
						date1 = new Date(long);
						dates[i]=d.getDay();
					}
					var objCheckBoxes = document.getElementsByName('day');	
					var flag = false;
					for(var j = 0 ; j< objCheckBoxes.length; j++) {	
						if(objCheckBoxes[j].checked) {
							for( var k = 0; k< dates.length; k++) {
								if(objCheckBoxes[j].value==dates[k]) {                    
									flag = true;
									break; 
								}		  
							}
							if(flag==false) {            
								dat=dat+"-"+objCheckBoxes[j].value;
							}
							flag=false;
						}
					}	  
					var daysinchar = "";
					if(dat!="" && dat !="-8") {
						var wd = dat.split("-");
						for(i=0;i<wd.length;i++) {
							if(wd[i]!="" && wd[i]==0) {
								if(daysinchar == "") {
									daysinchar = daysinchar + " : "+" Sunday ";
								} else {
									daysinchar = daysinchar+", "+" Sunday ";
								}
							} if(wd[i]!="" && wd[i]==1) {
								if(daysinchar == "") {
									daysinchar = daysinchar + " : "+" Monday ";
								}else {
									daysinchar = daysinchar+", "+" Monday ";
								}
							} if(wd[i]!="" && wd[i]==2) {
								if(daysinchar == "") {
									daysinchar = daysinchar + " : "+" Tuesday ";
								}else {
									daysinchar = daysinchar+", "+" Tuesday ";
								}
							} if(wd[i]!="" && wd[i]==3){
								if(daysinchar == ""){
									daysinchar = daysinchar + " : "+" Wednessday";
								}else {
									daysinchar = daysinchar+", "+" Wednessday ";
								}
							} if(wd[i]!="" && wd[i]==4) {
								if(daysinchar == "") {
									daysinchar = daysinchar + " : "+" Thursday ";
								}else {
									daysinchar = daysinchar+", "+" Thursday ";
								}
							} if(wd[i]!="" && wd[i]==5) {
								if(daysinchar == "") {
									daysinchar = daysinchar + " : "+" Friday ";
								}else {
									daysinchar = daysinchar+", "+" Friday ";
								}
							} if(wd[i]!="" && wd[i]==6) {
								if(daysinchar == "") {
									daysinchar = daysinchar + " : "+" Saturday ";
								}else {
									daysinchar = daysinchar+", "+" Saturday ";
								}
							} if(wd[i]!="" && wd[i]==8) {
								if(daysinchar == "") {
									daysinchar = daysinchar + " : "+" ALL ";
								}else {
									daysinchar = daysinchar+", "+" ALL ";
								}
							}
						}
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Roaster Creation', 
							message:  'Wrong Selection of Days'+daysinchar, 
							timeout:   2000 
						});
						return false; 
					}
					checkTimes(target);  // checking times
				}	
			}
			
			function checkValue1(x){
				document.getElementById("checkRowValue").value=x;
			}
			
			function testValue(){
				var y=document.getElementById("checkRowValue").value;
				if(y==""){
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Roaster Creation', 
						message:  'Please Select Any One Of The Roster For Deleting', 
						timeout:   2000 
					});
					return false;
				}
				return true;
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
				/*var curHour		=	date.getHours();
				var curMin		=	date.getMinutes();*/
				// from time : to time
				/*var fromDate 	=	document.getElementById("fromDate").value;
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
				}*/
				set(target);
			}

		  	function AllCheckBoxes(FormName, AreaID, CheckValue) {
				if(!document.forms[FormName])
				return;
				var objCheckBoxes = document.getElementById(AreaID).getElementsByTagName('input');
				if(!objCheckBoxes)
				return;
				var countCheckBoxes = objCheckBoxes.length;
				if(!countCheckBoxes)
				objCheckBoxes.checked = CheckValue;
				else
				for(var i = 1; i < countCheckBoxes; i++)
				objCheckBoxes[i].checked = CheckValue;
			}
			
			function Setdeselect(FormName, AreaID, CheckValue) {
				if(!document.forms[FormName])
				return;
				var objCheckBoxes = document.getElementById(AreaID).getElementsByTagName('input');
				if(!objCheckBoxes)
				return;
				var countCheckBoxes = objCheckBoxes.length;
				if(!countCheckBoxes)
				objCheckBoxes.checked =0;
				else
				for(var i = 0; i < countCheckBoxes; i++)
				objCheckBoxes[0].checked =0;
			}

			function displaySuccessMessage(Message){
				alert(Message);
			}
			
			function displayStatus(ID){					  
				alert("Successfully Created\n ID "+ID);
				self.close();
			}
			
		    function displayStatus1(status){					      
				alert("Roster already exists");
				self.close();
			} 
			
		    function displayStatus3(status) {
				alert("Already Roster Created For This Resource For This Time and This Day ");
				self.close();
			}
			
			function displayStatus2(status,ID) {
				alert("UpDated SucessFully "+ID);
				self.close();
			}
			
		    function set(target){				          
				  document.updateMultiRoaster.dispatch.value	=	target;
				  var formStatus = $('#updateMultiRoaster').validationEngine('validate');
				  if(formStatus) {
					document.updateMultiRoaster.submit();
				  }	
			}
			
			function dltRow(rowIndex) {
				var tb=document.getElementById("mainTable").deleteRow(rowIndex);
				rowIndex--;
				return;
			}

			function Assign(i1,i2,i3,i4,i5,i6,i7,i8,i9,i10,i11,i12,i13) {
				getEmpTypeByDept(i1,'resourceType');
				document.getElementById('department').value=i1;
				getRoaster(i3,i1,'resource');
				document.getElementById('resourceType').value=i3;
				getRoomTypeByResource(i2,'roomtype');
				document.getElementById('resource').value=i2;
				getWard(i4,'activityArea');
				document.getElementById('roomType').value=i4;
				document.getElementById('activityArea').value=i5;  
				document.getElementById('fromDate').value=i6;
				document.getElementById('toDate').value=i7;
				var time=i9.split(":");
				var toTime=i8.split(":");
				document.getElementById('fromHour').value=time[0];
				document.getElementById('fromMin').value=time[1];
				document.getElementById('toHour').value=toTime[0];
				document.getElementById('toMin').value=toTime[1];
				document.getElementById('maxPatients').value=i11;
				if(i10==5){
					document.getElementById("friday").checked=true;
				} if(i10==6){
					document.getElementById("saturday").checked=true;
				} if(i10==4){
					document.getElementById("thursday").checked=true;
				} if(i10==3){
					document.getElementById("wednessday").checked=true;
				} if(i10==2){
					document.getElementById("tuesday").checked=true;
				} if(i10==1){
					document.getElementById("monday").checked=true;
				} if(i10==0){
					document.getElementById("sunday").checked=true;
				} if(i13==5){
					document.getElementById("friday").checked=true;
				} if(i13==6){
					document.getElementById("saturday").checked=true;
				} if(i13==4){
					document.getElementById("thursday").checked=true;
				} if(i13==3){
					document.getElementById("wednessday").checked=true;
				} if(i13==2){
					document.getElementById("tuesday").checked=true;
				} if(i13==1){
					document.getElementById("monday").checked=true;
				} if(i13==0){
					document.getElementById("sunday").checked=true;
				}
				document.getElementById('checkRow').value=i12;
				dltRow(i12);
			}
			
			function getWardDetailsFromDepartment(str,name) {  
				var dept=str;
				fieldName = name;
				xmlHttp=GetXmlHttpObject();
				if (xmlHttp==null) {
					alert ("Your browser does not support AJAX!");
					return;
				} else	{
					var url="js/wardListFromDepartment.jsp?department="+dept;
					xmlHttp.onreadystatechange=stateChanged;
					xmlHttp.open("GET",url,true);
					xmlHttp.send(null);
				}
			}
			
			function deleteRow(tbl,index) {	
				var table = tbl;			
				table.deleteRow(index);	
			}

			$(document).ready(function(){
				$("#updateMultiRoaster").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});	
		<%		if(request.getAttribute("status")!=null) {
					String status 	=	(String)request.getAttribute("status");   %>
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Roster', 
						message:  '<%=status%>', 
						timeout:   2000 
					});
		<%		}	%>
		<%		if(request.getAttribute("rosterType")!=null){
					String rosterType=(String)request.getAttribute("rosterType");
					if(rosterType.equalsIgnoreCase("consultation")){%>
						document.getElementById("condition1").checked="true";
				<%	}else{	%>
						document.getElementById("condition2").checked="true";
				<%	}%>
					hideFields('<%=rosterType%>',"load");
			<%	}%>
			});		
			
			function SetAllCheckBoxes(FormName, AreaID, CheckValue) {
				if(!document.forms[FormName])
				return;
				var objCheckBoxes 										= 	document.getElementById(AreaID).getElementsByTagName('input');
				if(!objCheckBoxes)
				return;
				var countCheckBoxes 									= 	objCheckBoxes.length;
				if(!countCheckBoxes){
					objCheckBoxes.checked 								= 	CheckValue;
				} else{
					for(var i = 1; i < countCheckBoxes; i++) {
						objCheckBoxes[i].checked 						= 	CheckValue;
					}	
				}		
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
			
			//Will be called on changing of intervals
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
					alert("Please Enter Main From Time and  To Time");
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
			
			function hideFields(val,pos){
				if(val=='consultation'){
					//document.getElementById("roomRow").style="display:none";
					//document.getElementById("aaRow").style="display:none";
					document.getElementById("resource").multiple="multiple";
					document.getElementById("resource").onchange="";
					//document.getElementById("roomtype").value="";
					//document.getElementById("activityArea").value="";
					if(pos!="load"){
						document.getElementById("department").value="";
					}
					document.getElementById("department").onchange=function(){getEmpTypeByDeptForConsultationRoster(this.value,'resourceType')};
				}else{
					//document.getElementById("roomRow").style="table-row";
					//document.getElementById("aaRow").style="table-row";
					document.getElementById("resource").onchange=function(){getRoomTypeByResource(this.value,document.updateMultiRoaster.department.value,'roomtype')};
					document.getElementById("resource").multiple="";
					if(pos!="load"){
						document.getElementById("department").value="";
					}	
					document.getElementById("department").onchange=function(){getEmpTypeByDeptForOTRoster(this.value,'resourceType')};
				}
			}
		</script>
	</head>	
	<% String status="";
		if(request.getAttribute("status")!=null){
			String st = (String)request.getAttribute("status");
			String otId= "";
			if(st.equals("SAVE")){
				if(request.getAttribute("statusId")!=null){
					otId = (String) request.getAttribute("statusId");
					status = "onload = displayStatus('"+st+"','"+otId+"')";
				}
			} else {
				if(st.equals("F")){
					status = "onload = displayStatus1('"+st+"')";
				}
			}
			if(st.equalsIgnoreCase("AL")){
				status = "onload = displayStatus3('"+st+"')";
			}
			if(st.equalsIgnoreCase("UP")){
				if(request.getAttribute("statusId")!=null){
					otId = (String) request.getAttribute("statusId");
					status = "onload = displayStatus2('"+st+"','"+otId+"')";
				}
			}				  
		}	%>
	<body <%=status%>>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Employee Roster</h3>    
				</div>
				<form name="updateMultiRoaster" id="updateMultiRoaster" action="empMultiRoasterUpdateAction.do" method="post">
					
	<% 					String check="",fromDate="",toDate="",check1="",check2="",check3="",check4="",check5="",check6="";
						ArrayList rosList=new ArrayList();
						ArrayList daysList=new ArrayList();
						String rosterType="";
						Hashtable ht1 = new Hashtable();
						HttpSession roster=request.getSession(true);
						HttpSession s=request.getSession(false);
						if(request.getAttribute("ros")!=null){
							rosList=(ArrayList)request.getAttribute("ros");
							request.setAttribute("ros",rosList);
						}
						if(request.getAttribute("rosterType")!=null){
							rosterType=(String)request.getAttribute("rosterType");
						}
						try{		
							if(request.getAttribute("daysList")!=null){
								daysList=(ArrayList)request.getAttribute("daysList");
								
								Iterator it1=daysList.iterator(); 
								while(it1.hasNext()){
									HrEmpRoasterDetailTbl rosterDetails=(HrEmpRoasterDetailTbl)it1.next();									
									if(rosterDetails.getDayId()== 1){
										check="checked";
									} if(rosterDetails.getDayId()== 2){
										check1="checked";
									} if(rosterDetails.getDayId()== 3){
										check2="checked";
									} if(rosterDetails.getDayId()== 4){
										check3="checked";
									} if(rosterDetails.getDayId()== 5){
										check4="checked";
									}	if(rosterDetails.getDayId()== 6){
										check5="checked";
									} if(rosterDetails.getDayId()== 0){
										check6="checked";
									}
								}
							}
						}catch(Exception e){ e.printStackTrace();}	
						try{
							if(request.getAttribute("roster")!=null){
								form =(HrEmpRoasterDetailTbl)request.getAttribute("roster");
								String DATE_FORMAT      =   "dd/MM/yyyy";
								java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat(DATE_FORMAT);
								if(form.getHrEmpRoasterHeaderTbl() != null) {
									fromDate = sdf.format(form.getHrEmpRoasterHeaderTbl().getFromDate());	
									toDate   = sdf.format(form.getHrEmpRoasterHeaderTbl().getToDate());
								}
							}
						}catch(Exception e){ e.printStackTrace();}
						
						String[] empId = null;
						try {
							if(request.getAttribute("empList") != null) {
								String str 			= 	request.getAttribute("empList").toString();
								empId	=	str.split(",");
							} 
						} catch (Exception e) {
							e.printStackTrace();
						}	%>
					<table width="100%">
					</table>
					<div id="items">
						<table width="100%">	
							<tr id="deptRow">
								<td align=right width="37%" >Department <span class="mandatory">*</span></td>
								<td  width="51%" >
									<select id="department" name="department" onChange="getShiftByDeptForHrEmployeeRoster(this.value,'shift1')" class="input_field_mdropdown validate[required]">
										<option value="">Select</option>
							<% 			try{
											Hashtable ht		= 	util1.getDepartmentType();
											ArrayList listOfIds =	(ArrayList) ht.get("Ids");
											int id			=	0;
											String desc			=	"";
											int deptId 			= 	0;											
											if(form.getHrEmpRoasterHeaderTbl() != null && form.getHrEmpRoasterHeaderTbl().getMasterHrDepartmentTbl()!=null) {
												deptId		=	form.getHrEmpRoasterHeaderTbl().getMasterHrDepartmentTbl().getDeptHrId();												
											} 
											if(listOfIds != null) {
												for(int i=0;i<listOfIds.size();i++) {
													id 			= 	Integer.parseInt(listOfIds.get(i).toString());													
													desc 		= 	ht.get(id).toString();
													if(deptId == id) {  %>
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
							<tr>
								<td align="right" width="37%" >Shift <span class="mandatory">*</span></td> 
								<td  width="51%" >
									<select id="shift1" name="shift1" class="input_field_mdropdown validate[required]" onChange="getEmpByShiftForHrEmployeeRoster(this.value,document.getElementById('department').value,'resource')">
										<option value="">Select</option>
							<% 			
										SimpleDateFormat sdf1 = new SimpleDateFormat("HH:mm");
									try{
											Hashtable ht		= 	util1.getShiftSchedule();
											ArrayList listOfIds =	(ArrayList) ht.get("Ids");
											int id			=	0;
											String desc			=	"";
											int deptId 			= 	0;											
											if(form.getHrEmpRoasterHeaderTbl() != null && form.getHrEmpRoasterHeaderTbl().getMasterShiftTimingTbl()!=null) {
												deptId		=	form.getHrEmpRoasterHeaderTbl().getMasterShiftTimingTbl().getEmpShiftId();												
											} 
											if(listOfIds != null) {
												for(int i=0;i<listOfIds.size();i++) {
													id 			= 	Integer.parseInt(listOfIds.get(i).toString());													
													desc 		= 	ht.get(id).toString();
													if(deptId == id) {  %>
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
							<tr id="empName">
								<td align=right>Employee Name <span class="mandatory">*</span></td>
								<td>
									<select id="resource" name="resource" class="input_field_mdropdown validate[required]" multiple="multiple">
										<option value="">Select</option>
								<%		if(empId!=null && empId.length>0){
											for(int j=0;j<empId.length;j++){
												String resourceName	=	util1.getEmpNameFromEmpId((empId[j]));%>
												<option value="<%=empId[j]%>" selected="selected"><%=resourceName%></option>
										<%	}
										}
										else { %>						
											<option value=""></option>
						<%				} 	%>					
									</select>
								</td>	
							</tr>
							<tr>
								<td align="right" width="37%" >Shift <span class="mandatory">*</span></td> 
								<td  width="51%" >
									<select id="shift" name="shift" class="input_field_mdropdown validate[required]">
										<option value="">Select</option>
							<% 			
									try{
											Hashtable ht		= 	util1.getShiftSchedule();
											ArrayList listOfIds =	(ArrayList) ht.get("Ids");
											int id			=	0;
											String desc			=	"";
											int deptId 			= 	0;											
											if(form.getHrEmpRoasterHeaderTbl() != null && form.getHrEmpRoasterHeaderTbl().getMasterShiftTimingTbl()!=null) {
												deptId		=	form.getHrEmpRoasterHeaderTbl().getMasterShiftTimingTbl().getEmpShiftId();												
											} 
											if(listOfIds != null) {
												for(int i=0;i<listOfIds.size();i++) {
													id 			= 	Integer.parseInt(listOfIds.get(i).toString());													
													desc 		= 	ht.get(id).toString();
													if(deptId == id) {  %>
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
							<tr>
								<td align=right>Date [From <span class="mandatory">*</span> - To <span class="mandatory">*</span> ]</td>
								<td>
									<input type="text" id="fromDate" name="fromDate" value="<%=fromDate%>" maxlength="10" />
									&nbsp;- &nbsp;			  
									<input type="text" id="toDate" name="toDate" value="<%=toDate%>" maxlength="10" /> 
								</td>
							</tr>
							<tr>
								<td align=right>Days <span class="mandatory">*</span></td>
								<td valign="middle" >
									<table width="100%" border="0" cellpadding="0" cellspacing="0">
										<tr><td><input type="checkbox" name="day"  id="a" value="8" onClick="SetAllCheckBoxes('updateMultiRoaster','items',this.checked);" >All</td></tr>
										<tr>
											<td><input type="checkbox" name="day" id="monday"  onclick="Setdeselect('updateMultiRoaster','items',this.unchecked);" value=1 <%=check%> class="validate[minCheckbox[1]] checkbox">Monday&nbsp;&nbsp;&nbsp;&nbsp;
												<input type="checkbox" name="day" id="tuesday"  onclick="Setdeselect('updateMultiRoaster','items',this.unchecked);"  value=2 <%=check1%> class="validate[minCheckbox[1]] checkbox">Tuesday&nbsp;&nbsp;&nbsp;
												<input type="checkbox" name="day" id="wednessday"  onclick="Setdeselect('updateMultiRoaster','items',this.unchecked);" value=3 <%=check2%> class="validate[minCheckbox[1]] checkbox">Wednesday&nbsp;&nbsp;&nbsp;
											</td>
										</tr>
										<tr>
											<td>
												<input type="checkbox" name="day" id="thursday" onClick="Setdeselect('updateMultiRoaster','items',this.unchecked);" value=4 <%=check3%> class="validate[minCheckbox[1]] checkbox">Thursday&nbsp;&nbsp;
												<input type="checkbox" name="day" id="friday" onClick="Setdeselect('updateMultiRoaster','items',this.unchecked);" value=5 <%=check4%> class="validate[minCheckbox[1]] checkbox">Friday&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
												<input type="checkbox" name="day" id="saturday" onClick="Setdeselect('updateMultiRoaster','items',this.unchecked);" value=6 <%=check5%> class="validate[minCheckbox[1]] checkbox">Saturday&nbsp;&nbsp;&nbsp;
												<input type="checkbox" name="day" id="sunday" onClick="Setdeselect('updateMultiRoaster','items',this.unchecked);"  value=0 <%=check6%> class="validate[minCheckbox[1]] checkbox">Sunday
											</td>
										</tr>
									</table>
								</td>
							</tr>
							
							<tr>
								<td class=tblFooters align=right colSpan=5>
						<%			if(request.getAttribute("buttonText") != null) {	
										if(request.getAttribute("buttonText").equals("update")) {	%>
											<input type="submit" name="update" id="update" value="Update" onclick="return addRow('updateRoster');">
											<input type="reset" id="reset" name ="reset" value="Reset"/>	
						<%				}
									} else {	%>
										<input type="button" onClick="return addRow('mutlipleRosterUpdates');$('#updateMultiRoaster').validationEngine('hideAll');" value="Update" size="8"/> 
										<input type="reset" id="reset" name ="reset" value="Reset" onclick="$('#updateMultiRoaster').validationEngine('hideAll');"/>
						<%			}	%>
								</td>
							</tr>
							<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							<input type="hidden" id="dispatch" name="dispatch"/>
						</table>
					</div>
				</FORM>
			</div>
		</div>
	</body>