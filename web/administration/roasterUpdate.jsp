<%@ page import="java.util.Hashtable"%>
<%@ page import="com.cgsl.neura.bean.RosterDetailedTbl"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.HashMap"%>
<%@ page import="java.util.Iterator"%>
<%@ page import ="java.text.SimpleDateFormat" %>
<% Utility util = Utility.getInstance(); %>
<jsp:useBean id="form" class="com.cgsl.neura.bean.RosterDetailedTbl" scope="page" />
<style>
                .pointerEvents{
                pointer-events:none !important;
                }
			</style>
<script>	
   function viewHistory(){
		var value=document.getElementById('rosterId').value;
		var value2=document.getElementById('rosterLineId').value;
		targetWin = window.open('changeHistoryRoster.jsp?name=Roster ID&id='+value+'&id1='+value2+'&tableName=roster_header_tbl&tableName1=roster_detailed_tbl','127','width=500,height=300');
		targetWin.focus();
	}
	function mandatory(x) {
		myArray= new Array();
		myArray[0]= "sunday";
		myArray[1]= "monday";
		myArray[2]= "tuesday";
		myArray[3]= "wednesday";
		myArray[4]= "thursday";
		myArray[5]= "friday";
		myArray[6]= "saturday";
		var dept=document.getElementById("department").value
		var restype=document.getElementById("resourceType").value
		var res=document.getElementById("resource").value
		var rtype=document.getElementById("roomtype").value
		var aarea=document.getElementById("activityArea").value
		var maxpatient=document.getElementById("maxPatients").value

		var fromDate=document.getElementById("fromDate").value
		var toDate=document.getElementById("toDate").value
		var fromMin=document.getElementById("fromMin").value
		var toMin=document.getElementById("toMin").value   
		var fromHour=document.getElementById("fromHour").value
		var toHour=document.getElementById("toHour").value 
		var day1=document.getElementById("monday").checked;
		var day2=document.getElementById("tuesday").checked;
		var day3=document.getElementById("wednessday").checked;
		var day4=document.getElementById("thursday").checked;
		var day5=document.getElementById("friday").checked;
		var day6=document.getElementById("saturday").checked;
		var day7=document.getElementById("sunday").checked;
		if(dept==""){
			alert("Please Select Department");
			document.getElementById("department").focus();
			return false;
		}else if(restype==""){
			alert("Please Select ResourceType");
			document.getElementById("resourceType").focus();
			return false;
		}else if(res==""){
			alert("Please Select Resource");
			document.getElementById("resource").focus();
			return false;
		}else if(rtype==""){
			alert("Please Select Roomtype");
			document.getElementById("roomtype").focus();
			return false;
		}else if(aarea==""){
			alert("Please Select ActivityArea");
			document.getElementById("activityArea").focus();
			return false;
		}else if(fromDate==""){
			alert("Enter from date");			
			document.getElementById("fromDate").focus();
			return false;
		}else {
			var cDate = new Date();
			var fDate = new Date();
			var dateArr = fromDate.split("/");
			fDate.setFullYear(dateArr[2],dateArr[1]-1,dateArr[0]);
			//alert('---'+myArray[fDate.getDay()]);
			if(fDate.getTime() < cDate.getTime()){
				alert("Select the From date as Present day");
				document.createRoaster1.fromDate.value = "";
				document.createRoaster1.fromDate.focus();
				return false;
			}		
		}
		if(toDate==""){
			alert("Enter to date");
			document.getElementById("toDate").focus();
			return false;
		}else{
			var fdate = new Date();
			var frmArr = fromDate.split("/");
			fdate.setFullYear(frmArr[2],frmArr[1]-1,frmArr[0]);
			var tDate = new Date();
			var toArr = toDate.split("/");
			tDate.setFullYear(toArr[2],toArr[1]-1,toArr[0]);
			var noofdays=Math.ceil((tDate.getTime()-fDate.getTime())/(24*60*60*1000));
			if(tDate.getTime() < fdate.getTime()){
				alert("To date should be greater than from date");
				document.createRoaster1.toDate.value = "";
				document.createRoaster1.toDate.focus();
				return false;
			}
			var objCheckBoxes = document.getElementsByName('day');
			if(!objCheckBoxes)
			return;
			var countCheckBoxes = objCheckBoxes.length;
			if(noofdays<7)
				for(var i = 0; i < countCheckBoxes; i++)
				if(objCheckBoxes[i].checked){
					if((fDate.getDay()<=objCheckBoxes[i].value) && (tDate.getDay()>=objCheckBoxes[i].value)){
					}else{
						alert('Please select Correct Days');
						return false;
					}
				}
		}			
		if(fromHour==""){
			alert("Please Provide From Hour");
			document.getElementById("fromHour").focus();
			return false;
		}else if(fromMin==""){
			alert("please Provide From Minutes");
			document.getElementById("fromMin").focus();
			return false;
		}else if(toHour==""){
			alert("Please Provide To Hour");
			document.getElementById("toHour").focus();
			return false;
		}else if(toMin==""){
			alert("Please Provide To Minutes");
			document.getElementById("toMin").value 
			return false;
		}else if(parseInt(fromHour)>=parseInt(toHour)){
			alert("Please Proide correct From Hour");
			document.getElementById("fromHour").focus();
			return false;
		}else if(day1==false && day2==false && day3==false && day4==false && day5==false && day6==false&& day7==false){
			alert("Please select the required days");
			return false;
		}else if(maxpatient==""){
			alert("Please provide Max Patients ");
			document.getElementById("maxPatients").focus();
			return false;
		}else{
		
		}
		set(x);		
		return true;		
	}
	function checkTimes() {
		currenthh=new Date().getHours();
		currentmm=new Date().getMinutes();
		currentss=new Date().getSeconds();
		fromtime=document.createRoaster1.fromTime.value
		totime=document.createRoaster1.toTime.value
		var fhh=new Array();
		var thh=new Array();
		ftime=fromtime.split(" ");
		fhh=ftime[0].split(":");
		var fhour=fhh[0];
		fhour=parseInt(fhour);
		var fho=parseInt(fhour);
		fsecond=fhh[1];
		fsecond=parseInt(fsecond);
		var fap=ftime[1];
		if(fap=="am")
			fap=1;
		else
			fap=2;
		ttime=totime.split(" ");
		thh=ttime[0].split(":");
		thour=thh[0];
		thour=parseInt(thour);
		tsecond=thh[1];
		var tap=ttime[1];
		if(tap=="am")
			tap=1;
		else
			tap=2;
		if(currenthh <=12){
			fho=parseInt(fhour);
			thour=parseInt(thour);
		}else{
			fho=parseInt(fhour)+12;
			thour=parseInt(thour)+12;
		}
		if(fho < currenthh){
			alert("from time must be greater than current time");
			document.createRoaster1.fromTime.value=" ";
			document.getElementById("fromTime").focus();
			return false;
		}else if(fho==currenthh) {
			if(fsecond < currentmm) {
				alert("from time must be greater than current time");
				document.createRoaster1.fromTime.value=" ";
				document.getElementById("fromTime").focus();
				return false;
			} else if(tap=="am") {
				if(fho>thour) {
					alert("To time must be greater than from time1");
					document.getElementById("toTime").focus();
					return false;
				} else if(fho==thour){
					if(fsecond > tsecond){
						alert("To time must be greater than from time2");
						document.getElementById("toTime").focus();
						return false;
					}
				} else {
					alert("success");
					return false;
				}
			}
		}
		if(fap==tap){
			if(fho>thour){
				alert(fho);
				alert(thour);
				alert("To time must greater than From time3");
				document.createRoaster1.toTime.value="";
				document.getElementById("toTime").focus();
				return false;
			}else if(fho==thour){
				if(fsecond>tsecond) {
					alert("To time must be greater than from time4");
					document.getElementById("toTime").focus();
					return false;
				}  else if(fsecond==tsecond){
					if(fap>=tap){
						alert("wrong entry");
						document.getElementById("toTime").focus();
						return false;
					}else {
						alert("currect entry");
						return false;
					}
				}
				alert("currect procedure2");
			}
		}else if(fap < tap){
			alert("this is correct");
		}else{
			alert("wrong");
			document.getElementById("toTime").focus();
			return false;
		}
	}
	function checkboxvalidation(){          
		var t1=document.getElementById("fromDate").value;
		var t2=document.getElementById("toDate").value; 
		var one_day=1000*60*60*24; 
		var x=t1.split("/");     
		var y=t2.split("/");
		var date1=new Date(x[2],(x[1]-1),x[0]);
		var date2=new Date(y[2],(y[1]-1),y[0]);
		var month1=x[1]-1;
		var month2=y[1]-1;
		var dd=new Array();  
		D_Diff=Math.ceil((date2.getTime()-date1.getTime())/(one_day)); 
		var k=x[0];
		for(i = 0;i < D_Diff; i++){ 
			if(!document.createRoaster1.selected1.checked)  {    
				var ks=document.getElementById("monday").value;
				if(ks==k) {
					alert("currect check");
					return false;
				}else {   
					if(!document.createRoaster1.selected2.checked){
						var ks=document.getElementById("saturday").value;
						if(ks==k){
							alert("currect check");
							return false;
						}else{
							alert("wrong");
							return true;
						}
					}
				}
				alert("wrong check"); 
			}
		}
		return false;
	}  
	function SetAllCheckBoxes(FormName, AreaID, CheckValue){
		if(!document.forms[FormName])
		return;
		var objCheckBoxes = document.getElementById(AreaID).getElementsByTagName('input');
		if(!objCheckBoxes)
		return;
		var countCheckBoxes = objCheckBoxes.length;
		if(!countCheckBoxes)
			objCheckBoxes.checked = CheckValue;
		else
			for(var i = 0; i < countCheckBoxes; i++)
				objCheckBoxes[i].checked = CheckValue;
	}
	function Setdeselect(FormName, AreaID, CheckValue){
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
	function set(target){     
		$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 3000)
		document.createRoaster1.dispatch.value=target;
		$('#createRoaster1').trigger('submit');
	}
	
	$(document).ready(function(){
		$("#createRoaster1").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});	
	<% 	if(request.getAttribute("status") !=	null) { 				
			String st = (String)request.getAttribute("status");%>
			jQuery.blockUI({ 
				theme:     true, 
				title:    'Roster', 
				message:  '<%=st%>', 
				timeout:   2000 
			});
	<%	}	
		String check="",fromDate="",toDate="",check1="",check2="",check3="",check4="",check5="",check6="",currDate  = "",sch="false";	
		ArrayList daysList=new ArrayList();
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
					} if(rosterDetails.getDayId()== 6){
						check5="checked";
					} if(rosterDetails.getDayId()== 0){
						check6="checked";
					}
				}
			}
		}catch(Exception e){}	
		try{	
			if(request.getAttribute("roster")!=null){
				form =(RosterDetailedTbl)request.getAttribute("roster");				
				String DATE_FORMAT      =   "dd/MM/yyyy";
				java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat(DATE_FORMAT);
				if(form.getRosterHeaderTbl() != null) {
					fromDate = sdf.format(form.getRosterHeaderTbl().getFromDate());	
					toDate   = sdf.format(form.getRosterHeaderTbl().getToDate());
					currDate = sdf.format(form.getDate());
				}
			}
		}
		catch(Exception e){	}%>
	<% 	if(request.getAttribute("scheduled") !=	null && request.getAttribute("scheduled").equals("1")) { %>				
			document.getElementById('maxPatients').readOnly="true";
	<%	}	%>
	});
	
	function checkDate(){
		var fromHour	=	document.getElementById('fromHour').value;
		var toHour		=	document.getElementById('toHour').value;
		var fromTime	=	document.getElementById('fromMin').value;
		var toTime		=	document.getElementById('toMin').value;
		if(parseInt(fromHour)>parseInt(toHour)){
			alert("To Hour should be greater than From Hour");
			document.getElementById('toHour').value="";
		}else if(parseInt(fromHour)==parseInt(toHour)){
			if(parseInt(fromTime)>=parseInt(toTime)){
				alert("To Minutes should be greater than From Minutes");
				document.getElementById('toMin').value="";
			}
			
		}
		emptyBreakTiming();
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
				var fromDate 	=	document.getElementById("cDate").value;
				var empId       =    document.getElementById("resource").value;
				//alert("**"+empId);
				var fromHour	= 	document.getElementById("fromHour").value;
				var fromMin		= 	document.getElementById("fromMin").value;
				var toHour		= 	document.getElementById("toHour").value;
				var toMin		= 	document.getElementById("toMin").value;	
				var rosterId	= 	document.getElementById("rosterId").value;	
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
				if(fromDate!="null" ||fromDate!="") {
					$.ajax({
								type: "POST",
								url: "clinicalRecordAjaxAction.do?dispatch=getExistingRosteredDoctorTimeSlots&fromDate="+fromDate+"&toDate="+fromDate+"&empId="+empId+"&fromHour="+fromHour+"&fromMin="+fromMin+"&toHour="+toHour+"&toMin="+toMin+"&rosterId="+rosterId,
								dataType:"json", 
								success: function(data){ 
									if(data.Messages.length){  
										$.each(data.Messages, function(i,data){
											if(data.scheDetailID=='update'){
												set(target);
											}else{
												
												jQuery.blockUI( { 
													theme:     true, 
													title:    'Update Roster ', 
													message:  'Patients are Scheduled for this Doctor in this slot :-'+data.scheFromTime+'-'+data.scheToTime, 
													timeout:   5000 
												});	
											}
										    
										 });
									}else{
										jQuery.blockUI( { 
											theme:     true, 
											title:    'Update Roster ', 
											message:  'Overlapping Roster Timings', 
											timeout:   1000 
										});		
									}
								}
							});
				}
				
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
	function emptyBreakTiming2(){
		
		document.getElementById('firstToHour').value="0";
		document.getElementById('firstToMin').value="0";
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
	function emptyBreakTiming3(){
		document.getElementById('secndToMin').value="0";
		document.getElementById('secndToHour').value="0";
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
				document.getElementById('firstToHour').value="";
				document.getElementById('firstToMin').value="";
				document.getElementById('firstFromHour').value="";
				document.getElementById('firstFromMin').value="";
				alert("Break Timings Should not Match with Main Timings");
				flag="true";
				return;
			}
		}else if(breakTime=="secnd"){
			if($('#firstFromHour').val()=="0" || $('#firstToHour').val()=="0"){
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
			if($('#secndFromHour').val()=="0" || $('#secndToHour').val()=="0"){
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
		if((bfromHour!=0 && btoHour!=0) && parseInt(bfromHour)>parseInt(btoHour)){
			alert("Break From Hour should be less than Break To Hour");
			document.getElementById(breakTime+'ToHour').value="0";
			flag		=	"true";
			return;
		}else if(parseInt(bfromHour)==parseInt(btoHour)){
			if((bfromMin!=0 && btoMin!=0) && parseInt(bfromMin)>=parseInt(btoMin)){
				alert("Break From Minutes should be less than Break To Minutes");
				document.getElementById(breakTime+'ToMin').value="0";
				flag	=	"true";
				return;
			}
		}
		//Checking between Break From Time and Main From time
		if(parseInt(bfromHour)<parseInt(fromHour)){
			alert("Break From Hour should be Greater than Main Hour");
			document.getElementById(breakTime+'FromHour').value="0";
			flag	=	"true";
			return;
		}else if(parseInt(bfromHour)==parseInt(fromHour)){
			if(parseInt(bfromMin)<parseInt(fromTime)){
				alert("Break From Minutes should be Greater than Main From Minutes");
				document.getElementById(breakTime+'FromMin').value="0";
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
				document.getElementById(breakTime+'ToHour').value="0";
				document.getElementById(breakTime+'ToMin').value="0";
			}
		}
	}
	function refresh(){
			window.location.reload();
		return false;
	}
</script>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div id="titletxt" style="">
				   <h3>Roster Update</h3>    
				</div>
				<form name="createRoaster1" id="createRoaster1" action="roasterUpdate.do" method="post">
					<div id="items">		
						<table width="100%">
							<tr>
								<td align=right>Department </td>
								<td> <%if(form.getRosterHeaderTbl() != null && form.getRosterHeaderTbl().getMasterDepartmentTbl()!=null) { %><span class="mandatory">*</span> <%=util.getDepartmentNameFromDepartmentId(form.getRosterHeaderTbl().getMasterDepartmentTbl().getDeptId())%> <%}%></td>
							</tr>
							<tr>
								<td width="40%" align=right>Resource Type <span class="mandatory">*</span></td>
								<td width="40%" >
									<%if(form.getRosterHeaderTbl() != null) { %> <%=util.getResourceTypeNameFromID(form.getRosterHeaderTbl().getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId())%><%}%>
								</td>
								</td>
							</tr>
							<tr>
								<td align=right>Resource Name <span class="mandatory">*</span></td>
								<td><%if(form.getRosterHeaderTbl() != null) { %> <%=util.getEmpNameFromEmpId(form.getRosterHeaderTbl().getEmpDetailsTbl().getEmployeeId())%><%}%> </td>	
							</tr>
							<tr style="display:none">
								<td align=right>Room Type </td>
								<td><%if(form.getRosterHeaderTbl() != null && form.getRosterHeaderTbl().getMasterWardTbl()!=null) { %><span class="mandatory">*</span> <%=util.getRoomTypeDescFromRoomid(form.getRosterHeaderTbl().getMasterWardTbl().getWardId())%><%}%>  </td>	
							</tr>
							<tr style="display:none">
								<td align=right>Activity Area </td>
								<td><%if(form.getRosterHeaderTbl() != null && form.getRosterHeaderTbl().getMasterActivityAreaTbl()!=null) { %> <span class="mandatory">*</span> <%=util.getActivityAreaNameFromActivityAreaId(form.getRosterHeaderTbl().getMasterActivityAreaTbl().getActivityAreaId())%><%}%>  
								</td>
							</tr>
							<tr>
								<td align=right>Date [From <span class="mandatory">*</span> - To <span class="mandatory">*</span> ]</td>
								<td><%=currDate%></td>
							</tr>
							<tr>
								<td align=right>Days <span class="mandatory">*</span></td>
								<td valign="middle" >
									<table width="100%" border="0" cellpadding="0" cellspacing="0">
										<tr><td><input type="checkbox" name="day"  id="a" value="8" disabled="true" onClick="SetAllCheckBoxes('createRoaster','items',this.checked);" >All</td></tr>
										<tr>
											<td><input type="checkbox" name="day" id="monday"  disabled="true" onclick="Setdeselect('createRoaster','items',this.unchecked);" value=1 <%=check%> >Monday&nbsp;&nbsp;&nbsp;&nbsp;
												<input type="checkbox" name="day" id="tuesday" disabled="true" onclick="Setdeselect('createRoaster','items',this.unchecked);"  value=2 <%=check1%> >Tuesday&nbsp;&nbsp;&nbsp;
												<input type="checkbox" name="day" id="wednessday" disabled="true" onclick="Setdeselect('createRoaster','items',this.unchecked);" value=3 <%=check2%> >Wednesday&nbsp;&nbsp;&nbsp;
											</td>
										</tr>
										<tr>
											<td>
												<input type="checkbox" name="day" id="thursday" disabled="true" onClick="Setdeselect('createRoaster','items',this.unchecked);" value=4 <%=check3%> class="validate[minCheckbox[1]] checkbox">Thursday&nbsp;&nbsp;
												<input type="checkbox" name="day" id="friday" disabled="true" onClick="Setdeselect('createRoaster','items',this.unchecked);" value=5 <%=check4%> class="validate[minCheckbox[1]] checkbox">Friday&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
												<input type="checkbox" name="day" id="saturday" disabled="true" onClick="Setdeselect('createRoaster','items',this.unchecked);" value=6 <%=check5%> class="validate[minCheckbox[1]] checkbox">Saturday&nbsp;&nbsp;&nbsp;
												<input type="checkbox" name="day" id="sunday" disabled="true" onClick="Setdeselect('createRoaster','items',this.unchecked);"  value=0 <%=check6%> class="validate[minCheckbox[1]] checkbox">Sunday
											</td>
										</tr>
									</table>
								</td>
							</tr>
							<tr>
								<td align=right>Time [From <span class="mandatory">*</span> - To <span class="mandatory">*</span> ]</td>
								<td width="51%">
						<%			SimpleDateFormat sdf1 = new SimpleDateFormat("HH:mm:ss");
									int hours = 0, mins =0; 
									if(form.getFromTime() != null && !form.getFromTime().equals("")) {
                                         										
										String time =  sdf1.format(form.getFromTime());
										if(!time.equals("") && time!=null){
											String t[] = time.split(":");
											hours = Integer.parseInt(t[0]);
											if(hours==0){
												//hours=24;
											}
											mins = Integer.parseInt(t[1]);
										}
									}%>
									<select id="fromHour" name="fromHour" class="input_field_color validate[required]" onChange="checkDate();">
									
									  <%  for(int hh=0;hh<24;hh++){
											if(hh==hours){ %>
												<option selected value="<%=hh%>"><%=hh%></option>
										<%	}else if(request.getAttribute("scheduled") !=	null && request.getAttribute("scheduled").equals("1")) {%>
												<option disabled="true" value="<%=hh%>"><%=hh%></option>
										<%	}else{%>
												<option value="<%=hh%>"><%=hh%></option>
										<%	}
										} %>
									</select>
									&nbsp;(hh)&nbsp;
									<select id="fromMin" name="fromMin" class="input_field_color validate[required]" onChange="checkDate();">
										<option value=""></option>
									<%	for(int ss=0;ss<=59;ss++){
											if(ss==mins){%>
												<option selected value="<%=ss%>"><%=ss%></option>
										<%	}else if(request.getAttribute("scheduled") !=	null && request.getAttribute("scheduled").equals("1")) {%>
												<option disabled="true" value="<%=ss%>"><%=ss%></option>
										<%	}else{	%>
												<option value="<%=ss%>"><%=ss%></option>
										<%	}
										} %>
									</select>
									&nbsp; (mm)&nbsp;&nbsp;/
						<%			int hours1 = 0, mins1 =0; 
									if(form.getToTime() != null && !form.getToTime().equals("")) {				
										String time1 = sdf1.format(form.getToTime());;
										if(!time1.equals("") && time1!=null ){
											String t1[] = time1.split(":");
											hours1 = Integer.parseInt(t1[0]);
											if(hours1==0){
												//hours1=24;
											}
											mins1 = Integer.parseInt(t1[1]);
										}
									}%>
									<select id="toHour" name="toHour" class="input_field_color validate[required]" onChange="checkDate();">
										
									  <% for(int hh=0;hh<24;hh++){						
											if(hh==hours1){ %>
										<option selected value="<%=hh%>"><%=hh%></option>
							<%				}else if(request.getAttribute("scheduled") !=	null && request.getAttribute("scheduled").equals("1")) {%>
												<option disabled="true" value="<%=hh%>"><%=hh%></option>
										<%	}else{	%>
										<option value="<%=hh%>"><%=hh%></option>
							<%				} 
										}%>
									</select>
									&nbsp;(hh)&nbsp;
									<select id="toMin" name="toMin" class="input_field_color validate[required]" onChange="checkDate();">
										<option value=""></option>
							<%			for(int ss=0;ss<=59;ss++){		  
											if(ss==mins1) {%>
												<option selected value="<%=ss%>"><%=ss%></option>
							<%				}else if(request.getAttribute("scheduled") !=	null && request.getAttribute("scheduled").equals("1")) {%>
												<option disabled="true" value="<%=ss%>"><%=ss%></option>
										<%	}else{	%>
												<option value="<%=ss%>"><%=ss%></option>
							<%				} 
										}%>
									</select>
									&nbsp; (mm) 
								</td>
							</tr>
							<tr>
								<td align=right>Slots Interval (In min.)<span class="mandatory">*</span></td>
								<td><%if(form.getMaxPatients() != null) {%><input type="text" class="input_field_medium validate[required,custom[onlyNumberStartWithOne],minSize[1],maxSize[2]]" id="maxPatients" maxlength="8" name="maxPatients" value="<%=form.getMaxPatients()%>" onchange="emptyBreakTiming()"  />
								<%}else { %><input type="text" class="input_field_medium validate[required,custom[onlyNumberStartWithOne],minSize[1],maxSize[3]]" id="maxPatients" maxlength="8" name="maxPatients" value="" onchange="emptyBreakTiming()"  />
								<%} if(form.getRosterHeaderTbl() != null) { %>
								<input type="hidden" id="rosterId" name="rosterId" value="<%=form.getRosterHeaderTbl().getRosterId()%>" />
								<input type="hidden" id="rosterLineId" name="rosterLineId" value="<%=form.getRosterDetailedId()%>" />
							<%	if(form.getRosterHeaderTbl().getMasterDepartmentTbl()!=null){	%>
									<input type="hidden" id="department" name="department" value="<%=form.getRosterHeaderTbl().getMasterDepartmentTbl().getDeptId()%>" />
							<%	}else{	%>
									<input type="hidden" id="department" name="department" value="" />
							<%	}	%>
								<input type="hidden" id="resourceType" name="resourceType" value="<%=form.getRosterHeaderTbl().getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId()%>" />
								<input type="hidden" id="resource" name="resource" value="<%=form.getRosterHeaderTbl().getEmpDetailsTbl().getEmployeeId()%>" />
							<%	if(form.getRosterHeaderTbl().getMasterWardTbl()!=null){	%>
									<input type="hidden" id="roomtype" name="roomtype" value="<%=form.getRosterHeaderTbl().getMasterWardTbl().getWardId()%>" />
							<%	}else{	%>
									<input type="hidden" id="roomtype" name="roomtype" value="" />
							<%	}
								if(form.getRosterHeaderTbl().getMasterActivityAreaTbl()!=null){	%>
									<input type="hidden" id="activityArea" name="activityArea" value="<%=form.getRosterHeaderTbl().getMasterActivityAreaTbl().getActivityAreaId()%>" />
							<%	}else{	%>
									<input type="hidden" id="activityArea" name="activityArea" value="" />
							<%	}	%>
								<input type="hidden" id="fromDate" name="fromDate" value="<%=fromDate%>" />
								<input type="hidden" id="toDate" name="toDate" value="<%=toDate%>" />
								<input type="hidden" id="cDate" name="cDate" value="<%=currDate%>" />
								<input type="hidden" id="day" name="day" value="<%=form.getDayId()%>" />
								<input type="hidden" name="forceBook" value="<%=form.getIsForceBookAllowed()%>"/>
								<input type="hidden" name="fullLeave" value="<%=form.getFullLeave()%>"/>
							<%	if(form.getPlFromTime()!=null){%>
									<input type="hidden" name="plFromTime" value="<%=form.getPlFromTime()%>"/>
							<%	}else{%>
									<input type="hidden" name="plFromTime" value=""/>
							<%	}
								if(form.getPlToTime()!=null){%>
									<input type="hidden" name="plToTime" value="<%=form.getPlToTime()%>"/>
							<%	}else{%>
									<input type="hidden" name="plToTime" value=""/>
							<%	}%>
								<% }%>
								</td>
							</tr>
							<tr  style="display:none">
								<td align=right>First Break [From- To]</td>
								<td>
						<%			int hours3 = -1, mins3 =-1; 
									if(form.getBreak1FromTime() != null && !form.getBreak1FromTime().equals("")) {
										String time3 =  sdf1.format(form.getBreak1FromTime());
										if(!time3.equals("") && time3!=null){
											String t3[] = time3.split(":");
											
											hours3 = Integer.parseInt(t3[0]);
											mins3 = Integer.parseInt(t3[1]);
										}	
									}	%>
									<select id="firstFromHour" name="firstFromHour" class="input_field_color" onChange="checkIntervalGap('first');emptyBreakTiming2();">
										<option value="<%=0%>"><%=0%></option>
						<%				for(int hh3=1;hh3<24;hh3++){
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
						<%			int hours4 = -1, mins4 =-1; 
									if(form.getBreak1ToTime() != null && !form.getBreak1ToTime().equals("")) {				
										String time4 = sdf1.format(form.getBreak1ToTime());;
										if(!time4.equals("") && time4!=null ){
											String t4[] = time4.split(":");
											
											hours4 = Integer.parseInt(t4[0]);
											mins4 = Integer.parseInt(t4[1]);
										}
									}  %>
									<select id="firstToHour" name="firstToHour" class="input_field_color" onChange="checkIntervalGap('first');">
										<option value="<%=0%>"><%=0%></option>
						<%				for(int hh4=1;hh4<24;hh4++){						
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
						<%			int hours5 = -1, mins5 =-1; 
									if(form.getBreak2FromTime() != null && !form.getBreak2FromTime().equals("")) {
										String time5 =  sdf1.format(form.getBreak2FromTime());
										if(!time5.equals("") && time5!=null){
											String t5[] = time5.split(":");
											
											hours5 = Integer.parseInt(t5[0]);
											mins5 = Integer.parseInt(t5[1]);
										}	
									}	%>
									<select id="secndFromHour" name="secndFromHour" class="input_field_color " onChange="checkIntervalGap('secnd');emptyBreakTiming3();">
										<option value="<%=0%>"><%=0%></option>
						<%				for(int hh5=1;hh5<24;hh5++){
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
						<%			int hours16 = -1, mins16 =-1; 
									if(form.getBreak2ToTime() != null && !form.getBreak2ToTime().equals("")) {				
										String time16 = sdf1.format(form.getBreak2ToTime());;
										if(!time16.equals("") && time16!=null ){
											String t16[] = time16.split(":");
											
											hours16 = Integer.parseInt(t16[0]);
											mins16 = Integer.parseInt(t16[1]);
										}
									}  %>
									<select id="secndToHour" name="secndToHour" class="input_field_color" onChange="checkIntervalGap('secnd');">
										<option value="<%=0%>"><%=0%></option>
						<%				for(int hh6=1;hh6<24;hh6++){						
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
						<%			int hours7 = -1, mins7 =-1; 
									if(form.getBreak3FromTime() != null && !form.getBreak3FromTime().equals("")) {
										String time7 =  sdf1.format(form.getBreak3FromTime());
										if(!time7.equals("") && time7!=null){
											String t7[] = time7.split(":");
											
											hours7 = Integer.parseInt(t7[0]);
											mins7 = Integer.parseInt(t7[1]);
										}	
									}	%>
									<select id="thirdFromHour" name="thirdFromHour" class="input_field_color" onChange="checkIntervalGap('third');">
										<option value="<%=0%>"><%=0%></option>
						<%				for(int hh7=1;hh7<24;hh7++){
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
						<%			int hours18 = -1, mins18 =-1; 
									if(form.getBreak3ToTime() != null && !form.getBreak3ToTime().equals("")) {				
										String time18 = sdf1.format(form.getBreak3ToTime());
										if(!time18.equals("") && time18!=null ){
											String t18[] = time18.split(":");
											
											hours18 = Integer.parseInt(t18[0]);
											mins18 = Integer.parseInt(t18[1]);
										}
									}  %>
									<select id="thirdToHour" name="thirdToHour" class="input_field_color" onChange="checkIntervalGap('third');">
										<option value="<%=0%>"><%=0%></option>
						<%				for(int hh8=1;hh8<24;hh8++){						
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
								<td>
						<%			if(form.getIsForceBookAllowed() != null && form.getIsForceBookAllowed().equals("1") ) {%>
										<input type="checkbox" id="forceBookAllowed" name="forceBookAllowed" checked />
						<%			}else { %>
										<input type="checkbox" id="forceBookAllowed" name="forceBookAllowed" />
						<%			} %>
								</td>
							</tr>
							<tr>
								<td class=tblFooters align=right colSpan=5>
										<input type="button" name="update" id="update" class="addPointerEvents" value="Update" onclick="checkTimes('updateRoster')">
										<input type="submit" onClick="set('reset');" value="Reset" onclick="refresh();" />
										<input type="button" value="View History" onClick="viewHistory()" >
										<input type="hidden" id="dispatch" name="dispatch"/> 												
								</td>			
							</tr>
						</table>
					</div>
				</form>
			</div>
		</div>
	</body>