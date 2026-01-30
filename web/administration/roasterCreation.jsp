<%@ page import="com.cgsl.neura.bean.RosterDetailedTbl" %>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Iterator"%>
<%@ page import ="java.text.SimpleDateFormat" %>
<%@ page import="java.text.DateFormat" %>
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
		<%	TokenProcessor tp		=	TokenProcessor.getInstance();
				tp.saveToken(request);	%>
		
		<script>
		document.addEventListener('keydown', function (event) {
    if ((event.key === 'F5') || (event.ctrlKey && event.shiftKey && event.key === 'R' || (event.ctrlKey && event.key === 'r'))) {
        event.preventDefault(); 
       // alert('Page reload is disabled!');
    }
});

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
			
			function addRow(target) {
				var formStatus = $('#createRoaster').validationEngine('validate');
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
					//alert("date1"+date1);
					//alert("date2"+date2);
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
				}else{
					if(parseInt(toHour) == parseInt(fromHour)) {
							if(parseInt(toMin) == parseInt(fromMin)) {
								jQuery.blockUI({ 
									theme:     true, 
									title:    'Roaster Creation', 
									message:  'From Time and To TIme Should Not be Equal', 
									timeout:   2000 
								});
								return false;
							}
					}
				}
				document.createRoaster.isAdded.value	=	'Y';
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
					$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 3000)
				  document.createRoaster.dispatch.value	=	target;
				  var formStatus = $('#createRoaster').validationEngine('validate');
				  if(formStatus) {
					document.createRoaster.submit();
				  }else{
					  document.getElementById('save').disabled=false;
				  }	
				 // document.forms['createRoaster'].reset;
				  //console.log("after submit")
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
				$("#createRoaster").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});	
				$("#department option[value='1525']").hide();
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
			<%	}if(request.getAttribute("isAdded")!=null && request.getAttribute("isAdded").equals("Y")) {%>
					document.createRoaster.isAdded.value	=	'Y';
			<%	}else{%>
					document.createRoaster.isAdded.value	=	'N';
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
				document.getElementById('firstToHour').value="0";
				document.getElementById('firstToMin').value="0";
				document.getElementById('firstFromHour').value="0";
				document.getElementById('firstFromMin').value="0";
				$('#firstToHour').removeClass("validate[required]");
				$('#firstFromHour').removeClass("validate[required]");
				$('#firstToMin').removeClass("validate[required]");
				$('#firstFromMin').removeClass("validate[required]");
				
				document.getElementById('secndToHour').value="0";
				document.getElementById('secndToMin').value="0";
				document.getElementById('secndFromHour').value="0";
				document.getElementById('secndFromMin').value="0";
				$('#secndToHour').removeClass("validate[required]");
				$('#secndFromHour').removeClass("validate[required]");
				$('#secndToMin').removeClass("validate[required]");
				$('#secndFromMin').removeClass("validate[required]");
				
				document.getElementById('thirdToHour').value="0";
				document.getElementById('thirdToMin').value="0";
				document.getElementById('thirdFromHour').value="0";
				document.getElementById('thirdFromMin').value="0";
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
						document.getElementById('firstToHour').value="0";
						document.getElementById('firstToMin').value="0";
						document.getElementById('firstFromHour').value="0";
						document.getElementById('firstFromMin').value="0";
						alert("Break Timings Should not Match with Main Timings");
						flag="true";
						return;
					}
				}else if(breakTime=="secnd"){
					if($('#firstFromHour').val()=="" || $('#firstToHour').val()==""){
						alert("Please Enter First Break Values");
						document.getElementById('secndToHour').value="0";
						document.getElementById('secndToMin').value="0";
						document.getElementById('secndFromHour').value="0";
						document.getElementById('secndFromMin').value="0";
						flag="true";
						return;	
					}else{
						if(parseInt(bfromHour) <= parseInt($('#firstToHour').val())){
							if(parseInt(bfromHour) == parseInt($('#firstToHour').val())){
								if(parseInt(bfromMin)!=0 && parseInt(bfromMin) <= parseInt($('#firstToMin').val())){
									document.getElementById('secndFromHour').value="0";
									document.getElementById('secndFromMin').value="0";
									alert("Second Break Time Should Be Greater Than First Break Time");
									flag="true";
									return;
								}
							}else{	
								document.getElementById('secndFromHour').value="0";
								alert("Second Break Time Should Be Greater Than First Break Time");
								flag="true";
								return;
							}	
						}
					}	
				}else if(breakTime=="third"){
					if($('#secndFromHour').val()=="" || $('#secndToHour').val()==""){
						alert("Please Enter Second Break Values");
						document.getElementById('thirdToHour').value="0";
						document.getElementById('thirdToMin').value="0";
						document.getElementById('thirdFromHour').value="0";
						document.getElementById('thirdFromMin').value="0";
						flag="true";
						return;	
					}else{
						if(parseInt(bfromHour) <= parseInt($('#secndToHour').val())){
							if(parseInt(bfromHour) == parseInt($('#secndToHour').val())){
								if(parseInt(bfromMin)!=0 && parseInt(bfromMin) <= parseInt($('#secndToMin').val())){
									document.getElementById('thirdFromHour').value="0";
									document.getElementById('thirdFromMin').value="0";
									alert("Third Break Time Should Be Greater Than Second Break Time");
									flag="true";
									return;
								}
							}else{
								document.getElementById('thirdFromHour').value="0";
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
					document.getElementById("roomRow").style="display:none";
					document.getElementById("aaRow").style="display:none";
					document.getElementById("resource").multiple="multiple";
					document.getElementById("resource").onchange="";
					document.getElementById("roomtype").value="";
					document.getElementById("activityArea").value="";
					if(pos!="load"){
						document.getElementById("department").value="";
					}
					document.getElementById("department").onchange=function(){getEmpTypeByDeptForConsultationRoster(this.value,'resourceType')};
				}else{
					document.getElementById("roomRow").style="table-row";
					document.getElementById("aaRow").style="table-row";
					document.getElementById("resource").onchange=function(){getRoomTypeByResource(this.value,document.createRoaster.department.value,'roomtype')};
					document.getElementById("resource").multiple="";
					if(pos!="load"){
						document.getElementById("department").value="";
					}	
					document.getElementById("department").onchange=function(){getEmpTypeByDeptForOTRoster(this.value,'resourceType')};
				}
			}
			
			function difference(){
				//alert("hello");
					var fromDate =	document.getElementById("fromDate").value;
					var toDate  =	document.getElementById("toDate").value;
					var t1 = fromDate;
					var t2 = toDate;
					var day = new Date();
					var x=t1.split("/");     
					var y=t2.split("/");
					var date1=new Date(x[2],(x[1]-1),x[0]);
					var date2=new Date(y[2],(y[1]-1),y[0]);
					//alert("date1"+date1);
					//alert("date2"+date2);
					var one_day=1000*60*60*24; 
					var month1=x[1]-1;
					var month2=y[1]-1;
					var _Diff=Math.ceil((date2.getTime()-date1.getTime())/(one_day)); 
					if(_Diff>90){
						alert("Roastering can be done only upto 3 months* difference"+_Diff+"days");
					    document.getElementById("fromDate").value="";
						document.getElementById("toDate").value="";
					}
			}
			
			function getEmpTypeByDeptForConsultationRoster(deptID,doctorfield)
		{ 		
				if(deptID==""){ //Added condition for select option in Speciality dropdown
			alert("Please Select valid Speciality");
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
					var url        =   "ajaxAction.do?dispatch=getEmpTypeByDeptForConsultationRoster&deptID="+deptID;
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
			function getRoasterName(value){
				if(value=="" || value=="Select"){
					alert("Please Select valid Resource Name");
					document.getElementById("resource").value="";
					document.getElementById("resource").focus();
					return false;
				}
			}
		function getRoaster1(str,str1,name)
			{
			   if(str=="" || str=="Select"){ //Added condition for select option in Speciality dropdown
			alert("Please Select valid Resource Type");
			document.getElementById("resourceType").value="";
			document.getElementById("resource").value="";
			document.getElementById("resourceType").focus();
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
			
			function refresh(){
				//window.location.reload();
			   // return false;
			   var select = document.getElementById("resource");
			   while (select.options.length > 1) {
			       select.remove(1);
			   }
			   if(document.createRoaster.isAdded.value == 'Y'){
				   setTimeout(function(){
					   var previousUrl = document.referrer;
						if (previousUrl) {
						  window.location.href = previousUrl;
						}
				   },0);
			   }else{
				   document.getElementById("createRoaster").reset();
			   }
			   
			   //document.getElementById("resource").innerHTML="";
			}
			function clearDropdown(dropdown){
				dropdown.innerHTML="";
				dropdown.add(new Option("Select",""));
			}		
			function checkValidations(){
				var checkFlag=false;
				var formStatus = $('#createRoaster').validationEngine('validate');
			    var len=document.getElementById("table123").value;
				for (k = 1; k <= len; k++) {
					//alert(document.getElementById("check123"+k).checked);
					if(document.getElementById("check123"+k).checked){
						checkFlag=true;
					}else{
						
					}
				}
				if(checkFlag){
				 // document.createRoaster.dispatch.value	=	'createRoster';
				  //$("#createRoaster")[0].submit();
				  return true;
				}else{
					alert("Plese select at least one check box");
					return false;
				}
				if(formStatus){
					return true;
				}
		    }
			function validateDateRange() {
    var fromDate = document.getElementById("fromDate").value;
    var toDate = document.getElementById("toDate").value;

    function parseDate(str) {
        var parts = str.split('/');
        return new Date(parts[2], parts[1] - 1, parts[0]);
    }

    if (fromDate && toDate) {
        var from = parseDate(fromDate);
        var to = parseDate(toDate);

        if (from > to) {
            alert("From Date cannot be later than To Date.");
            document.getElementById("fromDate").value = "";
        } else if (to < from) {
            alert("To Date cannot be earlier than From Date.");
            document.getElementById("toDate").value = "";
        }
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
					<h3>Roster</h3>    
				</div>
				<form name="createRoaster" id="createRoaster" action="rosterCreation.do" method="post">
					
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
									RosterDetailedTbl rosterDetails=(RosterDetailedTbl)it1.next();									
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
								form =(RosterDetailedTbl)request.getAttribute("roster");
								String DATE_FORMAT      =   "dd/MM/yyyy";
								java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat(DATE_FORMAT);
								if(form.getRosterHeaderTbl() != null) {
									fromDate = sdf.format(form.getRosterHeaderTbl().getFromDate());	
									toDate   = sdf.format(form.getRosterHeaderTbl().getToDate());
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
						<tr style="display:none;">
							<td width="37%" align="right">
								<input name="condition" type="radio" id="condition1" value="consultation" onchange="hideFields(this.value,'frm')" checked="true"/>Consultation
							</td>
							<td width="51%" align="left">
								<input name="condition" type="radio" id="condition2" value="ot" onchange="hideFields(this.value,'frm')"/>OT
							</td>
						</tr>
					</table>
					<div id="items">
						<table width="100%">	
							<tr id="deptRow">
								<td align=right width="37%" >Speciality <span class="mandatory">*</span></td>
								<td  width="51%" >
									<select id="department" name="department" onChange="getEmpTypeByDeptForConsultationRoster(this.value,'resourceType')" class="input_field_mdropdown validate[required]">
										<option value="">Select</option>
							<% 			try{
											Hashtable ht		= 	util.getDepartmentListForRoster();
											ArrayList listOfIds =	(ArrayList) ht.get("Ids");
											int id			=	0;
											String desc			=	"";
											int deptId 			= 	0;											
											if(form.getRosterHeaderTbl() != null && form.getRosterHeaderTbl().getMasterDepartmentTbl()!=null) {
												deptId		=	form.getRosterHeaderTbl().getMasterDepartmentTbl().getDeptId();												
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
							<tr id="resTypeRow">
								<td width="37%" align="right">Resource Type <span class="mandatory">*</span></td>
								<td width="51%">
									<select id="resourceType" name="resourceType" onChange="getRoaster1(this.value,document.createRoaster.department.value,'resource')" class="input_field_mdropdown validate[required]">
										<option value="">Select</option>
							<% 			try{
											Hashtable ht		= 	util.getEmpTypeList();
											ArrayList listOfIds =	(ArrayList) ht.get("Ids");
											Integer id			=	0;
											String desc			=	"";
											int empTypeID 			= 	0;											
											if(form.getRosterHeaderTbl() != null) {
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
									<select id="resource" name="resource" class="input_field_mdropdown validate[required]" multiple="multiple" onChange="getRoasterName(this.value)">
										<option value="">Select</option>
								<%		if(empId!=null && empId.length>0){
											for(int j=0;j<empId.length;j++){
												String resourceName	=	util.getEmpNameFromEmpId(Long.parseLong(empId[j]));%>
												<option value="<%=empId[j]%>" selected="selected"><%=resourceName%></option>
										<%	}
										}
										else { %>						
											<option value=""></option>
						<%				} 	%>					
									</select>
								</td>	
							</tr>
							<tr id="roomRow" style="display:none">
								<td align=right>Room Type <span class="mandatory">*</span></td>
								<td>
									<select id="roomtype" name="roomtype" onChange="getWard(this.value,'activityArea')" class="input_field_mdropdown validate[required]">
										<option value="">Select</option>
								<%		if(form.getRosterHeaderTbl()!=null && form.getRosterHeaderTbl().getMasterWardTbl()!=null) {	
											String roomTypeName	=	util.getWardNameFromWardId(form.getRosterHeaderTbl().getMasterWardTbl().getWardId());	%>
											<option value="<%=form.getRosterHeaderTbl().getMasterWardTbl().getWardId() %>" selected="selected"><%=roomTypeName%></option>
						<%				} else { %>						
											<option value=""></option>
						<%				}	%>					
									</select>
								</td>
							</tr>
							<tr id="aaRow" style="display:none">
								<td align=right>Activity Area <span class="mandatory">*</span></td>
								<td>
									<select id="activityArea" name="activityArea" class="input_field_mdropdown validate[required]">
										<option value="">Select</option>
						<%				if(form.getRosterHeaderTbl()!=null && form.getRosterHeaderTbl().getMasterActivityAreaTbl()!=null) {	
											String activityAreaName	=	util.getActivityAreaNameFromActivityAreaId(form.getRosterHeaderTbl().getMasterActivityAreaTbl().getActivityAreaId());	%>
											<option value="<%=form.getRosterHeaderTbl().getMasterActivityAreaTbl().getActivityAreaId() %>" selected="selected"><%=activityAreaName%></option>
						<%				} else { %>						
											<option value=""></option>
						<%				}	%>	
									</select> 
								</td>
							</tr>
							<tr>
								<td align=right>Date [From <span class="mandatory">*</span> - To <span class="mandatory">*</span> ]</td>
								<td>
									<input type="text" class="input_field_medium validate[required,custom[custdate],future[now]] text-input datepicker" id="fromDate" name="fromDate" onChange="validateDateRange()" value="<%=fromDate%>" maxlength="10" />
									&nbsp;- &nbsp;			  
									<input type="text" class="input_field_medium validate[required,custom[custdate],future[#fromDate]] text-input datepicker" id="toDate" name="toDate" onChange="validateDateRange()" value="<%=toDate%>" maxlength="10" onchange="difference()" /> 
								</td>
							</tr>
							<tr>
								<td align=right>Days <span class="mandatory">*</span></td>
								<td valign="middle" >
									<table width="100%" border="0" cellpadding="0" cellspacing="0">
										<tr><td><input type="checkbox" name="day"  id="a" value="8" onClick="SetAllCheckBoxes('createRoaster','items',this.checked);" >All</td></tr>
										<tr>
											<td><input type="checkbox" name="day" id="monday"  onclick="Setdeselect('createRoaster','items',this.unchecked);" value=1 <%=check%> class="validate[minCheckbox[1]] checkbox">Monday&nbsp;&nbsp;&nbsp;&nbsp;
												<input type="checkbox" name="day" id="tuesday"  onclick="Setdeselect('createRoaster','items',this.unchecked);"  value=2 <%=check1%> class="validate[minCheckbox[1]] checkbox">Tuesday&nbsp;&nbsp;&nbsp;
												<input type="checkbox" name="day" id="wednessday"  onclick="Setdeselect('createRoaster','items',this.unchecked);" value=3 <%=check2%> class="validate[minCheckbox[1]] checkbox">Wednesday&nbsp;&nbsp;&nbsp;
											</td>
										</tr>
										<tr>
											<td>
												<input type="checkbox" name="day" id="thursday" onClick="Setdeselect('createRoaster','items',this.unchecked);" value=4 <%=check3%> class="validate[minCheckbox[1]] checkbox">Thursday&nbsp;&nbsp;
												<input type="checkbox" name="day" id="friday" onClick="Setdeselect('createRoaster','items',this.unchecked);" value=5 <%=check4%> class="validate[minCheckbox[1]] checkbox">Friday&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
												<input type="checkbox" name="day" id="saturday" onClick="Setdeselect('createRoaster','items',this.unchecked);" value=6 <%=check5%> class="validate[minCheckbox[1]] checkbox">Saturday&nbsp;&nbsp;&nbsp;
												<input type="checkbox" name="day" id="sunday" onClick="Setdeselect('createRoaster','items',this.unchecked);"  value=0 <%=check6%> class="validate[minCheckbox[1]] checkbox">Sunday
											</td>
										</tr>
									</table>
								</td>
							</tr>
						</table>
					</div>
					<div>
						<table width="100%">
							<tr>
								<td align=right width="37%" >Time [From <span class="mandatory">*</span> - To <span class="mandatory">*</span> ]</td>
								<td width="51%" >
						<%			SimpleDateFormat sdf1 = new SimpleDateFormat("HH:mm:ss");
									int hours = -1, mins =0; 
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
						<%				for(int hh=0;hh<=23;hh++){
											if(hh==hours){			  %>
												<option selected value="<%=hh%>"><%=hh%></option>
						<%					}else{	%>
												<option value="<%=hh%>"><%=hh%></option>
						<%					}
										}	%>
									</select> &nbsp;(hh)&nbsp;
									<select id="fromMin" name="fromMin" class="input_field_color validate[required]" onChange="checkDate();">
										<option value=""></option>
						<%				for(int ss=0;ss<=59;ss++){
											if(ss==mins){	%>
												<option selected value="<%=ss%>"><%=ss%></option>
						<%					}else{	%>
												<option value="<%=ss%>"><%=ss%></option>
						<%					}
										}	%>
									</select>&nbsp; (mm)&nbsp;&nbsp;/
						<%			int hours1 =-1, mins1 =0; 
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
						<%				for(int hh=0;hh<=23;hh++){						
											if(hh==hours1){	  %>
												<option selected value="<%=hh%>"><%=hh%></option>
						<%					}else{	%>
												<option value="<%=hh%>"><%=hh%></option>
						<%					}
										}	%>
									</select> &nbsp;(hh)&nbsp;
									<select id="toMin" name="toMin" class="input_field_color validate[required]" onChange="checkDate();">
										<option value=""></option>
						<%				for(int ss=0;ss<=59;ss++){		  
											if(ss==mins1) {%>
												<option selected value="<%=ss%>"><%=ss%></option>
						<%					}else{	%>
												<option value="<%=ss%>"><%=ss%></option>
						<%					}
										}	%>
									</select> &nbsp; (mm) </td>
							</tr>
							<tr>
								<td align=right>Slots Interval (In min.) <span class="mandatory">*</span></td>
								<td >
						<%			if(form.getMaxPatients() != null) {%>
										<input type="text" class="input_field_medium validate[required,custom[onlyNumberStartWithOne],minSize[1],maxSize[2]]" id="maxPatients" maxlength="8" name="maxPatients" value="<%=form.getMaxPatients()%>" onchange="emptyBreakTiming()" />
						<%			}else { %>
										<input type="text" class="input_field_medium validate[required,custom[onlyNumberStartWithOne],minSize[1],maxSize[2]]" id="maxPatients" maxlength="8" name="maxPatients" value="" onchange="emptyBreakTiming()" />
						<%			} %>
								</td>
							</tr>
							<tr style="display:none">
								<td align=right>First Break [From- To]</td>
								<td>
						<%			int hours3=-1, mins3=-1 ; 
									if(form.getBreak1FromTime() != null && !form.getBreak1FromTime().equals("")) {
										String time3 =  sdf1.format(form.getBreak1FromTime());
										if(time3!=null && !time3.equals("")){
											String t3[] = time3.split(":");											
											hours3 = Integer.parseInt(t3[0]);
											mins3 = Integer.parseInt(t3[1]);
										}	
									}	%>
									<select id="firstFromHour" name="firstFromHour" class="input_field_color" onChange="checkIntervalGap('first');">
										<option value="<%=0%>"><%=0%></option>
						<%				for(int hh3=1;hh3<=23;hh3++){
											if(hh3==hours3){			  %>
												<option selected value="<%=hh3%>"><%=hh3%></option>
						<%					}else{	%>
												<option value="<%=hh3%>"><%=hh3%></option>
						<%					}
										}	%>
									</select> &nbsp;(hh)&nbsp;
									<select id="firstFromMin" name="firstFromMin" class="input_field_color" onChange="checkIntervalGap('first');">
										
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
											hours4 = Integer.parseInt(t4[0]);
											mins4 = Integer.parseInt(t4[1]);
										}
									}  %>
									<select id="firstToHour" name="firstToHour" class="input_field_color" onChange="checkIntervalGap('first');">
										<option value="<%=0%>"><%=0%></option>
						<%				for(int hh4=1;hh4<=23;hh4++){						
											if(hh4==hours4){	  %>
												<option selected value="<%=hh4%>"><%=hh4%></option>
						<%					}else{	%>
												<option value="<%=hh4%>"><%=hh4%></option>
						<%					}
										}	%>
									</select> &nbsp;(hh)&nbsp;
									<select id="firstToMin" name="firstToMin" class="input_field_color" onChange="checkIntervalGap('first');">
										
						<%				for(int ss4=0;ss4<=59;ss4++){		  
											if(ss4==mins4) {%>
												<option selected value="<%=ss4%>"><%=ss4%></option>
						<%					}else{	%>
												<option value="<%=ss4%>"><%=ss4%></option>
						<%					}
										}	%>
									</select> &nbsp; (mm) </td>
							</tr>
							<tr  style="display:none">
								<td align=right>Second Break [From - To]</td>
								<td>
						<%			int hours5=-1, mins5=-1; 
									if(form.getBreak2FromTime() != null && !form.getBreak2FromTime().equals("")) {
										String time5 =  sdf1.format(form.getBreak2FromTime());
										if( time5!=null && !time5.equals("")){
											String t5[] = time5.split(":");
											
											hours5 = Integer.parseInt(t5[0]);
											mins5 = Integer.parseInt(t5[1]);
										}	
									}	%>
									<select id="secndFromHour" name="secndFromHour" class="input_field_color " onChange="checkIntervalGap('secnd');">
										<option value="<%=0%>"><%=0%></option>
						<%				for(int hh5=1;hh5<=23;hh5++){
											if(hh5==hours5){			  %>
												<option selected value="<%=hh5%>"><%=hh5%></option>
						<%					}else{	%>
												<option value="<%=hh5%>"><%=hh5%></option>
						<%					}
										}	%>
									</select> &nbsp;(hh)&nbsp;
									<select id="secndFromMin" name="secndFromMin" class="input_field_color" onChange="checkIntervalGap('secnd');">
										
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
											hours16 = Integer.parseInt(t16[0]);
											mins16 = Integer.parseInt(t16[1]);
										}
									}  %>
									<select id="secndToHour" name="secndToHour" class="input_field_color" onChange="checkIntervalGap('secnd');">
										<option value="<%=0%>"><%=0%></option>
						<%				for(int hh6=1;hh6<=23;hh6++){						
											if(hh6==hours16){	  %>
												<option selected value="<%=hh6%>"><%=hh6%></option>
						<%					}else{	%>
												<option value="<%=hh6%>"><%=hh6%></option>
						<%					}
										}	%>
									</select> &nbsp;(hh)&nbsp;
									<select id="secndToMin" name="secndToMin" class="input_field_color" onChange="checkIntervalGap('secnd');">
										
						<%				for(int ss6=0;ss6<=59;ss6++){		  
											if(ss6==mins16) {%>
												<option selected value="<%=ss6%>"><%=ss6%></option>
						<%					}else{	%>
												<option value="<%=ss6%>"><%=ss6%></option>
						<%					}
										}	%>
									</select> &nbsp; (mm) </td>
							</tr>
							<tr  style="display:none">
								<td align=right>Third Break [From - To]</td>
								<td>
						<%			int hours7=-1, mins7=-1; 
									if(form.getBreak3FromTime() != null && !form.getBreak3FromTime().equals("")) {
										String time7 =  sdf1.format(form.getBreak3FromTime());
										if( time7!=null && !time7.equals("")){
											String t7[] = time7.split(":");
											
											hours7 = Integer.parseInt(t7[0]);
											mins7 = Integer.parseInt(t7[1]);
										}	
									}	%>
									<select id="thirdFromHour" name="thirdFromHour" class="input_field_color" onChange="checkIntervalGap('third');">
										<option value="<%=0%>"><%=0%></option>
						<%				for(int hh7=1;hh7<=23;hh7++){
											if(hh7==hours7){			  %>
												<option selected value="<%=hh7%>"><%=hh7%></option>
						<%					}else{	%>
												<option value="<%=hh7%>"><%=hh7%></option>
						<%					}
										}	%>
									</select> &nbsp;(hh)&nbsp;
									<select id="thirdFromMin" name="thirdFromMin" class="input_field_color" onChange="checkIntervalGap('third');">
										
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
											hours18 = Integer.parseInt(t18[0]);
											mins18 = Integer.parseInt(t18[1]);
										}
									}  %>
									<select id="thirdToHour" name="thirdToHour" class="input_field_color" onChange="checkIntervalGap('third');">
										<option value="<%=0%>"><%=0%></option>
						<%				for(int hh8=1;hh8<=23;hh8++){						
											if(hh8==hours18){	  %>
												<option selected value="<%=hh8%>"><%=hh8%></option>
						<%					}else{	%>
												<option value="<%=hh8%>"><%=hh8%></option>
						<%					}
										}	%>
									</select> &nbsp;(hh)&nbsp;
									<select id="thirdToMin" name="thirdToMin" class="input_field_color" onChange="checkIntervalGap('third');">
										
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
								<td align=right>Force Booking</td>
								<td >
						<%			if(form.getIsForceBookAllowed() != null && form.getIsForceBookAllowed().equals("1") ) {%>
										<input type="checkbox" id="forceBookAllowed" name="forceBookAllowed" checked />
						<%			}else { %>
										<input type="checkbox" id="forceBookAllowed" name="forceBookAllowed" />
						<%			} %>
								</td>
							</tr>
							<tr>
								<td class=tblFooters align=right colSpan=5>
						<%			if(request.getAttribute("buttonText") != null) {	
										if(request.getAttribute("buttonText").equals("update")) {	%>
											<input type="submit" name="update" id="update" value="Update" class="addPointerEvents" onclick="return addRow('updateRoster');">
											<input type="reset" id="reset" name ="reset" value="Reset" onclick="refresh();" />	
						<%				}
									} else {	%>
										<input type="button" class="addPointerEvents" onClick="return addRow('addRows');$('#createRoaster').validationEngine('hideAll');" value="Add" size="8"/> 
										<input type="reset" id="reset" name ="reset" value="Reset" onclick="refresh();" />
						<%			}	%>
								</td>
							</tr>
						</table>
						<table width="100%" cellpadding="0" cellspacing="0" border="0">
							<tr>
								<td>
									<table id="mainTable" border="0" cellspacing="1" cellpadding="0" width="100%">
						<%				if(rosList.size()!=0){%>	
											<tr class="hder">
												<td>&nbsp;</td>
												<td>Department</td>
												<td>Resource Type</td>
												<td>Resource Name</td>
												<td style="display:none">Room Type</td>
												<td style="display:none">Activity Area</td>
												<td>From Time</td>
												<td>To Time</td>
												<td>From Date</td>
												<td>To Date</td>
												<td>Slots Interval</td>
												<td>Day</td>
											</tr>				
						<%	    			int kk=1;
											int ii=1;
											Iterator it=rosList.iterator();
										
											while(it.hasNext()){							
												RosterDetailedTbl rvo12=(RosterDetailedTbl)it.next();
														%>
												<tr id="<%=ii%>">
													<td bgcolor="#FFF" height="20"><input type="checkbox" id="check123<%=ii%>" name="check123<%=ii%>" value="<%=ii%>" onClick="checkValue1(this.value)" checked="true"/></td>
													<input type="hidden" id="table123" name="table123" value="<%=rosList.size()%>"/>
													<input type="hidden" name="checkRow" id="checkRow" value=""/>
													<input type="hidden" name="checkRowValue" id="checkRowValue" value=""/>
						<%         					try{
														if(rvo12.getRosterHeaderTbl().getMasterDepartmentTbl()!=null){
															String desc1= util.getDepartmentNameFromDepartmentId(rvo12.getRosterHeaderTbl().getMasterDepartmentTbl().getDeptId());	%>
															<td>	<%=desc1%>		</td>
						<%            					}else{	%>
															<td> </td>	
						<%								}
													}catch(Exception ex){ex.printStackTrace();}
													String r= util.getResourceTypeNameFromID(rvo12.getRosterHeaderTbl().getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId());	%>
													<td>	<%=r%>						</td>
						<%							String desc2= util.getEmpNameFromEmpId(rvo12.getRosterHeaderTbl().getEmpDetailsTbl().getEmployeeId());		%>
													<td>	<%=desc2%>					</td>
						<%							if(rvo12.getRosterHeaderTbl().getMasterWardTbl()!=null){
														String room=     util.getRoomTypeDescFromRoomid(rvo12.getRosterHeaderTbl().getMasterWardTbl().getWardId()); %>
														<td style="display:none">	<%=room%>					</td>
						<%							}else{%>
														<td style="display:none"> </td>	
						<%							}
													if(rvo12.getRosterHeaderTbl().getMasterActivityAreaTbl()!=null){
														String act=     util.getActivityAreaNameFromActivityAreaId(rvo12.getRosterHeaderTbl().getMasterActivityAreaTbl().getActivityAreaId());	%>
														<td style="display:none">	<%=act%>					</td>
						<%							}else{%>
														<td style="display:none"> </td>
						<%							}	%>	
						<%                      	DateFormat timeFormatter		=	new SimpleDateFormat("HH:mm");%>
													<td>	<%=timeFormatter.format(timeFormatter.parse(rvo12.getFTime()))%>	</td>
													<td>	<%=timeFormatter.format(timeFormatter.parse(rvo12.getTTime()))%>		</td>
						<%							SimpleDateFormat formatter 	 		= 	new SimpleDateFormat("dd/MM/yyyy");		%>
													<td>	<%= formatter.format(rvo12.getRosterHeaderTbl().getFromDate())%>	</td>
													<td>	<%=formatter.format(rvo12.getRosterHeaderTbl().getToDate())%>		</td>
													<td align="center">	<%=rvo12.getRosterHeaderTbl().getMaxPatients()%>	</td>
						<%							String dday="";
													if(rvo12.getDayId()!=null){
														if(rvo12.getDayId()==3){
															dday="Wednesday";
														} if(rvo12.getDayId()==1){
															dday="Monday";
														} if(rvo12.getDayId()==2){
															dday="Tuesday";
														} if(rvo12.getDayId()==4){
															dday="Thursday";
														} if(rvo12.getDayId()==5){
															dday="Friday";
														} if(rvo12.getDayId()==6){
															dday="Saturday";
														} if(rvo12.getDayId()==0){
															dday="Sunday";
														}	%>
														<td>	<%=dday%>			</td>
						<%							}		%>
												</tr>	
											<%	if(rvo12.getRosterHeaderTbl().getMasterDepartmentTbl()!=null){%>
													<input type="hidden" name="department1<%=kk%>" value="<%=rvo12.getRosterHeaderTbl().getMasterDepartmentTbl().getDeptId()%>"/>
											<%	}else{%>
													<input type="hidden" name="department1<%=kk%>" value=""/>
											<%	}%>
												
												<input type="hidden" name="resource1<%=kk%>" value="<%=rvo12.getRosterHeaderTbl().getEmpDetailsTbl().getEmployeeId()%>"/>
												<input type="hidden" name="resourceType1<%=kk%>" value="<%=rvo12.getRosterHeaderTbl().getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId()%>"/>
											<%	if(rvo12.getRosterHeaderTbl().getMasterWardTbl()!=null){%>
													<input type="hidden" name="roomType1<%=kk%>" value="<%=rvo12.getRosterHeaderTbl().getMasterWardTbl().getWardId()%>"/>
											<%	}else{%>
													<input type="hidden" name="roomType1<%=kk%>" value=""/>
											<%	}
												if(rvo12.getRosterHeaderTbl().getMasterActivityAreaTbl()!=null){%>
													<input type="hidden" name="activity1<%=kk%>" value="<%=rvo12.getRosterHeaderTbl().getMasterActivityAreaTbl().getActivityAreaId()%>"/>
											<%	}else{%>
													<input type="hidden" name="activity1<%=kk%>" value=""/>
											<%	}%>
												
												<input type="hidden" name="fromTime1<%=kk%>" value="<%=rvo12.getFTime()%>"/>
												<input type="hidden" name="toTime1<%=kk%>" value="<%=rvo12.getTTime()%>"/>
												<input type="hidden" name="fromDate1<%=kk%>" value="<%=formatter.format(rvo12.getRosterHeaderTbl().getFromDate())%>"/>
												<input type="hidden" name="toDate1<%=kk%>" value="<%=formatter.format(rvo12.getRosterHeaderTbl().getToDate()) %>"/>
												<input type="hidden" name="day1<%=kk%>" value="<%=rvo12.getDayId()%>"/>
												<input type="hidden" name="max1<%=kk%>" value="<%=rvo12.getRosterHeaderTbl().getMaxPatients()%>"/>
											<%	if(rvo12.getBreak1FromTime()!=null && !rvo12.getBreak1FromTime().equals("") && rvo12.getBreak1ToTime()!=null && !rvo12.getBreak1ToTime().equals("") ){ %>
													<input type="hidden" name="break1FrmTime<%=kk%>" value="<%=sdf1.format(rvo12.getBreak1FromTime())%>"/>
													<input type="hidden" name="break1ToTime<%=kk%>" value="<%=sdf1.format(rvo12.getBreak1ToTime())%>"/>
											<%	}else{	%>
													<input type="hidden" name="break1FrmTime<%=kk%>" value=""/>
													<input type="hidden" name="break1ToTime<%=kk%>" value=""/>
											<%	}if(rvo12.getBreak2FromTime()!=null && !rvo12.getBreak2FromTime().equals("") && rvo12.getBreak2ToTime()!=null && !rvo12.getBreak2ToTime().equals("") ){ %>
													<input type="hidden" name="break2FrmTime<%=kk%>" value="<%=sdf1.format(rvo12.getBreak2FromTime())%>"/>
													<input type="hidden" name="break2ToTime<%=kk%>" value="<%=sdf1.format(rvo12.getBreak2ToTime())%>"/>
											<%	}else{	%>
													<input type="hidden" name="break2FrmTime<%=kk%>" value=""/>
													<input type="hidden" name="break2ToTime<%=kk%>" value=""/>	
											<%	}if(rvo12.getBreak3FromTime()!=null && !rvo12.getBreak3FromTime().equals("") && rvo12.getBreak3ToTime()!=null && !rvo12.getBreak3ToTime().equals("") ){ %>
													<input type="hidden" name="break3FrmTime<%=kk%>" value="<%=sdf1.format(rvo12.getBreak3FromTime())%>"/>	
													<input type="hidden" name="break3ToTime<%=kk%>" value="<%=sdf1.format(rvo12.getBreak3ToTime())%>"/>
											<%	}else{	%>
													<input type="hidden" name="break3FrmTime<%=kk%>" value=""/>	
													<input type="hidden" name="break3ToTime<%=kk%>" value=""/>
											<%	}	%>
												<input type="hidden" name="forceBook<%=kk%>" value="<%=rvo12.getIsForceBookAllowed()%>"/>
						 					<% 	kk++;ii++;
											}  %>
											<tr>
												<td align=right colSpan=12>[Uncheck The Row To Not To Save.]
													<!-- <input type="submit" onClick="set('delete');" value="Delete Row"/> -->
													<input type="button" id="save" name="save" class="addPointerEvents" onClick="if(checkValidations()){document.getElementById('save').disabled=true;set('createRoster');}else{document.getElementById('save').disabled=false;return false;}" value="Create Roster"/> 
												</td>
											</tr>
						<%			 	}   %>
										<input type="hidden" id="dispatch" name="dispatch"/>
										<input type="hidden" id="isAdded" name="isAdded" value="N"/>
										<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
									
									</table>
								</td>
							</tr>
						</TABLE>
					</div>
				</FORM>
			</div>
		</div>
	</body>