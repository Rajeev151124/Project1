<%@ taglib uri = "http://java.sun.com/jsp/jstl/core" prefix = "c" %>
<%@ page import="java.util.*"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.bean.OTRoasterVO"%>
<%@ page import="com.cgsl.neura.bean.OTSchedulingSlotVO"%>
<%@ page import="com.cgsl.neura.bean.OtShedulingTbl"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.utility.Utility"%>
<%
	Utility util = Utility.getInstance();
%>

<!DOCTYPE html>
<HTML lang=en dir=ltr xml:lang="en" xmlns="http://www.w3.org/1999/xhtml">
<HEAD>
<TITLE>OT Schedule Details</TITLE>
<META http-equiv=Content-Type content="text/html; charset=utf-8">
<LINK href="css/his.css.css" type=text/css rel=stylesheet>
<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
<link rel="stylesheet" type="text/css" href="css/jquery-ui.css">
<script type="text/javascript" src="js/cgslJquery.js"></script>
<script type="text/javascript" src="js/jquery.blockUI.js"></script>
<link type="text/css" rel="stylesheet" href="css/generic.css"/>
<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
<link type="text/css" rel="stylesheet" href="css/style.css"/>
<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
<link type="text/css" rel="stylesheet" href="css/template.css"/>
<link rel="stylesheet" type="text/css" href="css/jquery-ui.css">		
<script src="autocompleteManager/cgslJquery.js"></script>
<script src="autocompleteManager/jquery-ui.js"></script>
<script src="js/jquery.ui.timepicker.js"></script>

<script type="text/javascript" src="js/jquery-tCGSL.js" charset="utf-8"></script>
<link type="text/css" rel="stylesheet" href="css/jquery-tCGSL.css">
<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
<script type="text/javascript" src="js/jquery.blockUI.js"></script>
<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
<%
	ArrayList timeList = new ArrayList();
	if (request.getAttribute("slots") != null) {
		timeList = (ArrayList) request.getAttribute("slots");
	}
%>
<style>
                .pointerEvents{
                pointer-events:none !important;
                }
		</style>
<script>	

			function getResources(){
				var listsize = <%=timeList.size()%>;				
				var flag = false;
				for(i=0;i<listsize-1;i++){
					var check = document.getElementById("cb"+i).checked;
					if(check == true){
						flag = true;
						break;
					}
				}
				if(!flag){
					jQuery.blockUI( {
						theme:     true,
						title:    'OT Scheduling Details',
						message:  'Please Select Atleat One Slot',
						timeout:   2000
					});
					//alert("Select atleat one slot");
					return false;
				}
				else{
					var innerFlag = true;
					var listsize = <%=timeList.size()%>;
					var aa = new Array(listsize);
					var previous = "";
					var now = "";
					// Checking for continuos slots selection
					for(ii=0;ii<aa.length-1;ii++){
						var va = document.getElementById("cb"+ii).value;
						//console.log("-----------va------------"+va);
						var arr = va.split("to");
						var ftime = arr[0];
						var ttime = arr[1];
						//console.log("--------------from-----------"+ftime);
						//console.log("--------------to-----------"+ttime);
						var check = document.getElementById("cb"+ii).checked;
						if(check==true){
							var farr = ftime.split(":");
							var fary = farr[1].split(" ");
							//console.log("--ii----"+ii+"---------previous-------"+previous);
							//console.log("--ii----"+ii+"-------------now-------"+now);
							if(fary[1]=="am"){
								if(previous==""){
									previous = farr[0] ;
									now = farr[0];
								}else{
									previous = now;
									now = farr[0];
								}
							} else{
								if(previous==""){
									//previous = parseInt(farr[0]) + 12 ;
									if(parseInt(farr[0])==12){
										now = parseInt(farr[0]);
										previous = parseInt(farr[0]);
									}else{
										now = parseInt(farr[0]) + 12;
										previous = parseInt(farr[0]) + 12 ;
									}
									//now = parseInt(farr[0]) + 12;
								}else{
									previous = now;
									if(parseInt(farr[0])==12){
										now = parseInt(farr[0]);
									}else{
										now = parseInt(farr[0]) + 12;
									}
								}
							}
						//	alert("diff"+(now-previous));
							if(now-previous>1){
								innerFlag = false;
								break;
							}
						}
					}
					if(!innerFlag){
						jQuery.blockUI( {
							theme:     true,
							title:    'OT Scheduling Details',
							message:  'Please Select Continous Slots For Booking',
							timeout:   2000
						});
						//alert("Select continous slots for booking");
						return false;
					} else{
						var ft = "";
						var tt = "";
						var date = document.getElementById("slotDate").value;
						var aID = document.getElementById("activityAreaID").value;
						//alert("date : "+date+"activity id : "+aID);
						// Getting from time
						for(ii=0;ii<aa.length-1;ii++){
							var va = document.getElementById("cb"+ii).value;
							var arr = va.split("to");
							var ftime = arr[0];
							var check = document.getElementById("cb"+ii).checked;
							if(check==true){
								var farr = ftime.split(":");
								var fary = farr[1].split(" ");
								if(fary[1]=="am"){
									ft = farr[0]+":00:00";
									break;
								}else{
									var ftemp = 12;
									if(farr[0] != 12) {
										ftemp=	parseInt(farr[0]) + 12;
									}	
									ft = ftemp+":00:00";
									break;
								}
							}
						}
						document.getElementById("sfromTime").value = ft;
						// Gettint to time
						var tt1 = "";
						for(ii=0;ii<aa.length-1;ii++){
							var va = document.getElementById("cb"+ii).value;
							var arr = va.split("to");
							var ttime = arr[1];
							var check = document.getElementById("cb"+ii).checked;
							if(check==true){
								var tarr = ttime.split(":");
								var tary = tarr[1].split(" ");
								if(tary[1]=="am"){
									if(tt1=="")
										tt1 = tarr[0];
									else
										tt1 = tt1+","+tarr[0];
								}else{
									var temp = 0;
									if(parseInt(tarr[0]) == 12){
										temp = parseInt(tarr[0]);
									} else {
										temp = parseInt(tarr[0]) + 12;
									}	
									if(tt1=="")
										tt1 = temp;
									else
										tt1 = tt1+","+temp;
								}
							}
						}
						if(tt1.length>2){
							var ttArr = tt1.split(",");
							tt = ttArr[ttArr.length-1]+":00:00";
						} else {
							tt = tt1+":00:00";
						}
						document.getElementById("stoTime").value = tt;
						$('#tblroaster').show();
						$('#tblequip').show();
						//getOtSchSurgeonList(aID,date,ft,tt,'surgeonName')
						//getOtSchSurgeonDoctorList(aID,date,ft,tt,'surgeonName')
					//	getOtSchAnesthetisticList(aID,date,ft,tt,'anesthetisticName');
					}	// End of else (if they select continous slots)	
				}	// End of else (if they select atleast on slot)
			}	// End of getResources()	
			function set(target) {
				var surName = document.getElementById("surgeonName").value;
				var nurName = document.getElementById("nurseName").value;
				var tecName = document.getElementById("technicianName").value;
				var aneName = document.getElementById("anesthetisticName").value;
				if(surName==""){
					jQuery.blockUI( {
						theme:     true,
						title:    'OT Scheduling Details',
						message:  'Please Select Surgeon',
						timeout:   2000
					});
					//alert("Select Surgeon");
					document.getElementById("surgeonName").focus();
					return false;
				}		
				if(nurName==""){
					jQuery.blockUI( {
						theme:     true,
						title:    'OT Scheduling Details',
						message:  'Please Select Nurse',
						timeout:   2000
					});
					//alert("Select Nurse");
					document.getElementById("nurseName").focus();
					return false;
				}	
				if(tecName==""){
					jQuery.blockUI( {
						theme:     true,
						title:    'OT Scheduling Details',
						message:  'Please Select Technician',
						timeout:   2000
					});
					//alert("Select Technician");
					document.getElementById("technicianName").focus();
					return false;
				}	
				if(aneName==""){
					jQuery.blockUI( {
						theme:     true,
						title:    'OT Scheduling Details',
						message:  'Please Select Anesthetistic',
						timeout:   2000
					});
					//alert("Select Anesthetistic");
					document.getElementById("anesthetisticName").focus();
					return false;
				}	
				//Ashok -> to avoid multiple times clicking on button 
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                  $('.addPointerEvents').removeClass('pointerEvents');
                   }, 3000)
				document.cal.dispatch.value=target;
				return true;
			}      
			function MM_openBrWindow1(theURL,winName,features) { 
				targetWin = window.open(theURL,winName,features);
				targetWin.focus();
			}	
			function displayBookingStatus() {
			//	document.getElementById("book").style.display="none";
			//	document.getElementById("getResources").style.display="none";
			}
			
			function resetEmpDetails(){
				//console.log("-LEN--------"+document.getElementById("surgeonName").options.length);
				/*document.getElementById("surgeonName").value="";
				document.getElementById("nurseName").value="";
				document.getElementById("technicianName").value="";
				document.getElementById("anesthetisticName").value="";
				for(var l=1;l<document.getElementById("surgeonName").options.length;l++){
					document.getElementById("surgeonName").remove(l);
				}
				for(var i=1;i<document.getElementById("nurseName").options.length;i++){
					document.getElementById("nurseName").remove(i);
				}
				for(var j=1;j<document.getElementById("technicianName").options.length;j++){
					document.getElementById("technicianName").remove(j);
				}
				for(var k=1;k<document.getElementById("anesthetisticName").options.length;k++){
					document.getElementById("anesthetisticName").remove(k);
				}*/
			}
				function addSurgeonName(){
				var mlastRow=document.getElementById('multiSurgeonTbllength').value;
				var count= parseInt(mlastRow)+1;
				var tbl = document.getElementById('multiSurgeonTbl');
				var lastRow = tbl.rows.length;
				if(count <=5){
				    var iteration = count;
					var row = tbl.insertRow(lastRow);
					
					var cell0		= 	row.insertCell(0);
				    var el1=document.createElement("div");
				    el1.id="Additional Surgeon";
				    el1.name="Additional Surgeon";
				    var textNode = document.createTextNode("Additional Surgeon");
				    el1.appendChild(textNode);
				    cell0.appendChild(el1);
					
					var cell11		= 	row.insertCell(1);
					var el0 		= 	document.createElement('SELECT');
					el0.name 		= 	'additionalsurgeonName' + iteration;
					el0.id 			= 	'additionalsurgeonName' + iteration;
					cell11.align	=	'center'
					var objOption 	= 	document.createElement('option') ;  
					objOption.text	=	"Select"; 
					objOption.value	=	"";
					el0.options.add(objOption)						
					<%try {
				Hashtable ht = util.getSurgeonListForOT();
				ArrayList listOfIds = (ArrayList) ht.get("Ids");
				Integer id = 0;
				String desc = "";
				for (int ii = 0; ii < listOfIds.size(); ii++) {
					id = Integer.parseInt(listOfIds.get(ii).toString());
					desc = ht.get(id).toString();%>
								var objOption1 		= 	document.createElement('option') ;  
								objOption1.text		=	"<%=desc%>"; 
								objOption1.value	=	"<%=id%>";
								el0.options.add(objOption1)
			<%}
			} catch (Exception ex) {
				ex.printStackTrace();
			}%>			
					cell11.appendChild(el0);
					//create a cell for delete --7
				var cell11 = row.insertCell(2);
				var el11 = document.createElement('img');
				el11.name = 'rowDel' + iteration;
				el11.id = 'rowDel' + iteration;
				el11.src="images/delete.png";
				el11.onclick = function(){deleteRecordFromTable(iteration)};
				cell11.appendChild(el11);
				document.getElementById('multiSurgeonTbllength').value =iteration;
				
				}else{
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Add Mode', 
						message:  'Can Not Allow More Than 5 Additional Surgeon ', 
						timeout:   2000 
					});
					
				}
			}
	//Delete from Services Table
	function deleteRecordFromTable(index) {
		document.getElementById('rowDel' + index).onclick	=	"";
		$('<div></div>').appendTo('body')
			.html('<div><h6>Do you want to Delete?</h6></div>')
			.dialog({
				modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
				width: 'auto', resizable: false,
				buttons: {
					No: function () {
						
						$(this).dialog("close");
						document.getElementById('rowDel' + index).onclick			=	function(){deleteRecordFromTable(index)};
					},
					Yes: function () {
						var length=document.getElementById('multiSurgeonTbl').rows.length;
						document.getElementById("multiSurgeonTbl").deleteRow(index-1);
						for(var i=index+1;i<=length;i++) {
							(function(i) {
								var j	=	i-1;
								document.getElementById('additionalsurgeonName'+i).id		=	'additionalsurgeonName' + j;
								document.getElementById('additionalsurgeonName'+j).name		=	'additionalsurgeonName' + j;
							
								document.getElementById('rowDel' + i).id			=	'rowDel' + j;
								document.getElementById('rowDel' + j).name			=	'rowDel' + j;
								document.getElementById('rowDel' + j).onclick		=	function(){deleteRecordFromTable(j)};
							}(i));	
						}
						document.getElementById('multiSurgeonTbllength').value		=	length-1;
						if(document.getElementById('multiSurgeonTbllength').value == 0) {
							document.getElementById("multiSurgeonTbl").style.display ="none";
						}
						$(this).remove();
					}
				},
				close: function (event, ui) {
					$(this).remove();
					if(document.getElementById('multiSurgeonTbllength').value != 0){
						document.getElementById('rowDel' + index).onclick			=	function(){deleteRecordFromTable(index)};
					}
				}
			});
	}	
			
			function addAnaesthetistName(){
				var mlastRow=document.getElementById('multiAnaesthetistTbllength').value;
				var count= parseInt(mlastRow)+1;
				var tbl = document.getElementById('multiAnaesthetistTbl');
				var lastRow = tbl.rows.length;
				if(count <=5){
				    var iteration = count;
					var row = tbl.insertRow(lastRow);
					
					var cell0		= 	row.insertCell(0);
				    var el1=document.createElement("div");
				    el1.id="Additional Anaesthetist";
				    el1.name="Additional Anaesthetist";
				    var textNode = document.createTextNode("Additional Anaesthetist");
				    el1.appendChild(textNode);
				    cell0.appendChild(el1);
					
					var cell11		= 	row.insertCell(1);
					var el0 		= 	document.createElement('SELECT');
					el0.name 		= 	'additionalAnaesthetist' + iteration;
					el0.id 			= 	'additionalAnaesthetist' + iteration;
					cell11.align	=	'center'
					var objOption 	= 	document.createElement('option') ;  
					objOption.text	=	"Select"; 
					objOption.value	=	"";
					el0.options.add(objOption)						
					<%try {
				Hashtable ht = util.getMastersForOTResourcess("anesthetisticName");
				ArrayList listOfIds = (ArrayList) ht.get("Ids");
				Integer id = 0;
				String desc = "";
				for (int ii = 0; ii < listOfIds.size(); ii++) {
					id = Integer.parseInt(listOfIds.get(ii).toString());
					desc = ht.get(id).toString();%>
					var objOption1 		= 	document.createElement('option') ;  
					objOption1.text		=	"<%=desc%>"; 
					objOption1.value	=	"<%=id%>";
					el0.options.add(objOption1)
			<%}
				} catch (Exception ex) {
					ex.printStackTrace();
				}%>
				cell11.appendChild(el0);
					//create a cell for delete --7
				var cell11 = row.insertCell(2);
				var el11 = document.createElement('img');
				el11.name = 'rowDel' + iteration;
				el11.id = 'rowDel' + iteration;
				el11.src="images/delete.png";
				el11.onclick = function(){deleteRecordFromAnaesthetistTable(iteration)};
				cell11.appendChild(el11);
				document.getElementById('multiAnaesthetistTbllength').value = iteration;

		} else {
			jQuery.blockUI({
				theme : true,
				title : 'Add Mode',
				message : 'Can Not Allow More Than 5 Additional Anaesthetist ',
				timeout : 2000
			});
		}
	}
	//Delete from  Table
	function deleteRecordFromAnaesthetistTable(index) {
		document.getElementById('rowDel' + index).onclick	=	"";
		$('<div></div>').appendTo('body')
			.html('<div><h6>Do you want to Delete?</h6></div>')
			.dialog({
				modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
				width: 'auto', resizable: false,
				buttons: {
					No: function () {
						
						$(this).dialog("close");
						document.getElementById('rowDel' + index).onclick			=	function(){deleteRecordFromAnaesthetistTable(index)};
					},
					Yes: function () {
						var length=document.getElementById('multiAnaesthetistTbl').rows.length;
						document.getElementById("multiAnaesthetistTbl").deleteRow(index-1);
						for(var i=index+1;i<=length;i++) {
							(function(i) {
								var j	=	i-1;
								document.getElementById('additionalAnaesthetist'+i).id		=	'additionalAnaesthetist' + j;
								document.getElementById('additionalAnaesthetist'+j).name	=	'additionalAnaesthetist' + j;
							
								document.getElementById('rowDel' + i).id			=	'rowDel' + j;
								document.getElementById('rowDel' + j).name			=	'rowDel' + j;
								document.getElementById('rowDel' + j).onclick		=	function(){deleteRecordFromAnaesthetistTable(j)};
							}(i));	
						}
						document.getElementById('multiAnaesthetistTbllength').value		=	length-1;
						if(document.getElementById('multiAnaesthetistTbllength').value == 0) {
							document.getElementById("multiAnaesthetistTbl").style.display ="none";
						}
						$(this).remove();
					}
				},
				close: function (event, ui) {
					$(this).remove();
					if(document.getElementById('multiAnaesthetistTbllength').value != 0){
						document.getElementById('rowDel' + index).onclick			=	function(){deleteRecordFromAnaesthetistTable(index)};
					}
				}
			});
	}	
</script>
<META content="MSHTML 6.00.6000.16609" name=GENERATOR>
<style type="text/css">
<!--
body {
	margin-left: 0px;
	margin-top: 0px;
	margin-right: 0px;
	margin-bottom: 0px;
	scrollball
	=true;
}
-->
</style>
</HEAD>
<body onLoad="displayBookingStatus()">
	<FORM name="cal" action="cale.do" method="post">
		<jsp:useBean id="form1" class="com.cgsl.neura.bean.OTSchedulingSlotVO"
			scope="page" />
		<%
			HttpSession activity = request.getSession(false);
			HttpSession requestList = request.getSession(false);
			String activityAreas = "";
			if (request.getAttribute("activityArea") != null) {
				activityAreas = (String) request.getAttribute("activityArea");
				activity.setAttribute("activityArea", activityAreas);
			}
			String d21 = util.getCurrentDate();
			String d2[] = d21.split("-");
			Calendar cal = Calendar.getInstance();
			cal.set(Integer.parseInt(d2[0]), Integer.parseInt(d2[1]) - 1,
					Integer.parseInt(d2[2]));
			ArrayList dateList = new ArrayList();
			String startMonth = "";
			String calHeader = "";
			if (request.getAttribute("dateList") != null) {
				dateList = (ArrayList) request.getAttribute("dateList");
			}
			OTSchedulingSlotVO startVO = (OTSchedulingSlotVO) dateList.get(0);
			startMonth = startVO.getDate();
			String month[] = { "January", "February", "March", "April", "May",
					"June", "July", "August", "September", "October",
					"November", "December" };
			String splitStartDate[] = startMonth.split("/");
			startMonth = month[Integer.parseInt(splitStartDate[1]) - 1];
			int mm = Integer.parseInt(splitStartDate[1]);//Month
			int nn = Integer.parseInt(splitStartDate[2]);//Year
			calHeader = startMonth + "," + splitStartDate[2];
		%>
		<table class="css" width="70%" align="center" border="1"
			cellpadding="1" cellspacing="1">
			<tbody>
				<%
					if (nn == Integer.parseInt(d2[0])) {
						if (mm != Integer.parseInt(d2[1])) {
				%>
				<tr>
					<td width="50%"><a class="months"
						href="otCal1.do?dispatch=nextCalendar&date=<%=Integer.parseInt(splitStartDate[1])%>,<%=splitStartDate[2]%>">
							PreviousMonth</a></td>
					<%
						}
						} else {
					%>
				
				<tr>
					<td width="50%"><a class="months"
						href="otCal1.do?dispatch=nextCalendar&date=<%=Integer.parseInt(splitStartDate[1])%>,<%=splitStartDate[2]%>">
							PreviousMonth</a></td>
					<%
						}
					%>
					<td align="right" width="50%"><a class="months"
						href="otCal.do?dispatch=normalCalendar&date=<%=Integer.parseInt(splitStartDate[1])%>,<%=splitStartDate[2]%>">
							NextMonth</a></td>
				</tr>
				<tr align="center">
					<td colspan="7" class="tblHeaders"><%=calHeader%></td>
				</tr>
				<tr>
					<td><strong>Sunday</strong></td>
					<td><strong>Monday</strong></td>
					<td><strong>Tuesday</strong></td>
					<td><strong>Wednesday</strong></td>
					<td><strong>Thursday</strong></td>
					<td><strong>Friday</strong></td>
					<td><strong>Saturday</strong></td>
				</tr>
				<%
					Iterator itInner = dateList.iterator();
					int i = 0;
					while (itInner.hasNext()) {
						OTSchedulingSlotVO outputVO = (OTSchedulingSlotVO) itInner
								.next();
						String day = outputVO.getDay();
						Hashtable ht = new Hashtable();
						if (day.equalsIgnoreCase("Sunday")) {
							ht.put(1, outputVO.getDate());
							int t = 2;
							while (itInner.hasNext() && t <= 7) {
								outputVO = (OTSchedulingSlotVO) itInner.next();
								String day1 = outputVO.getDay();
								ht.put(t, outputVO.getDate());
								t++;
							}
						} else if (day.equalsIgnoreCase("Monday")) {
							ht.put(1, "");
							ht.put(2, outputVO.getDate());
							int j = 3;
							while (itInner.hasNext() && j <= 7) {
								outputVO = (OTSchedulingSlotVO) itInner.next();
								String day1 = outputVO.getDay();
								ht.put(j, outputVO.getDate());
								j++;
							}
						} else if (day.equalsIgnoreCase("Tuesday")) {
							ht.put(1, "");
							ht.put(2, "");
							ht.put(3, outputVO.getDate());
							int y = 4;
							while (itInner.hasNext() && y <= 7) {
								outputVO = (OTSchedulingSlotVO) itInner.next();
								String day1 = outputVO.getDay();
								ht.put(y, outputVO.getDate());
								y++;
							}
						} else if (day.equalsIgnoreCase("Wednesday")) {
							ht.put(1, "");
							ht.put(2, "");
							ht.put(3, "");
							ht.put(4, outputVO.getDate());
							int l = 5;
							while (itInner.hasNext() && l <= 7) {
								outputVO = (OTSchedulingSlotVO) itInner.next();
								String day1 = outputVO.getDay();
								ht.put(l, outputVO.getDate());
								l++;
							}
						} else if (day.equalsIgnoreCase("Thursday")) {
							ht.put(1, "");
							ht.put(2, "");
							ht.put(3, "");
							ht.put(4, "");
							ht.put(5, outputVO.getDate());
							int m = 6;
							while (itInner.hasNext() && m <= 7) {
								outputVO = (OTSchedulingSlotVO) itInner.next();
								String day1 = outputVO.getDay();
								ht.put(m, outputVO.getDate());
								m++;
							}
						} else if (day.equalsIgnoreCase("Friday")) {
							ht.put(1, "");
							ht.put(2, "");
							ht.put(3, "");
							ht.put(4, "");
							ht.put(5, "");
							ht.put(6, outputVO.getDate());
							int n = 7;
							while (itInner.hasNext() && n <= 7) {
								outputVO = (OTSchedulingSlotVO) itInner.next();
								String day1 = outputVO.getDay();
								ht.put(n, outputVO.getDate());
								n++;
							}
						} else if (day.equalsIgnoreCase("Saturday")) {
							ht.put(1, "");
							ht.put(2, "");
							ht.put(3, "");
							ht.put(4, "");
							ht.put(5, "");
							ht.put(6, "");
							ht.put(7, outputVO.getDate());
							int o = 8;
							while (itInner.hasNext() && o <= 7) {
								outputVO = (OTSchedulingSlotVO) itInner.next();
								String day1 = outputVO.getDay();
								ht.put(o, outputVO.getDate());
								o++;
							}
						}
						String dt1 = "";
						String css1 = "";
						int i1 = 111;
						try {
							if (ht.size() >= 1) {
								if (ht.get(1) != null
										&& (!ht.get(1).toString().equals(""))) {
									dt1 = ht.get(1).toString();
									//  checking for future dates
									String dt1Arr[] = dt1.split("/");
									Calendar cal1 = Calendar.getInstance();
									cal1.set(Integer.parseInt(dt1Arr[2]),
											Integer.parseInt(dt1Arr[1]) - 1,
											Integer.parseInt(dt1Arr[0]));
									i1 = cal1.compareTo(cal);
								}
								if (i1 > 0 || i1 == 0) {
									//  checking for slots are available or not
									//String status = util.isSlotsAvailable(dt1);By Akshat
									String status = util
											.isSlotsAvailableWith24HrsFormat(dt1);
									if (status.equalsIgnoreCase("Booked"))
										css1 = "bookeddates";
									else
										css1 = "availabledates";
				%>
				<td valign=center align=middle><a class="<%=css1%>"
					href="otSlot.do?dispatch=getSlotDetails&slotDate=<%=dt1%>"><%=dt1%></a>
				</td>
				<%
					} else {
				%>
				<td valign=center align=middle><label class="odd"><%=dt1%></label></td>
				<%
					}
							}
						} catch (Exception e) {
							out.println("");
						}
						String dt2 = "";
						String css2 = "";
						int i2 = 111;
						try {
							if (ht.size() >= 2) {
								if (ht.get(2) != null
										&& (!ht.get(2).toString().equals(""))) {
									dt2 = ht.get(2).toString();
									String dt2Arr[] = dt2.split("/");
									Calendar cal2 = Calendar.getInstance();
									cal2.set(Integer.parseInt(dt2Arr[2]),
											Integer.parseInt(dt2Arr[1]) - 1,
											Integer.parseInt(dt2Arr[0]));
									i2 = cal2.compareTo(cal);
								}
								if (i2 > 0 || i2 == 0) {
									//  checking for slots are available or not
									//String status = util.isSlotsAvailable(dt2);
									String status = util
											.isSlotsAvailableWith24HrsFormat(dt2);
									if (status.equalsIgnoreCase("Booked"))
										css2 = "bookeddates";
									else
										css2 = "availabledates";
				%>
				<td valign=center align=middle><a class="<%=css2%>"
					href="otSlot.do?dispatch=getSlotDetails&slotDate=<%=dt2%>"><%=dt2%></a></td>
				<%
					} else {
				%>
				<td valign=center align=middle><label class="odd"><%=dt2%></label></td>
				<%
					}
							}
						} catch (Exception e) {
							out.println("");
						}
						String dt3 = "";
						String css3 = "";
						int i3 = 111;
						try {
							if (ht.size() >= 3) {
								if (ht.get(3) != null
										&& (!ht.get(3).toString().equals(""))) {
									dt3 = ht.get(3).toString();
									String dt3Arr[] = dt3.split("/");
									Calendar cal3 = Calendar.getInstance();
									cal3.set(Integer.parseInt(dt3Arr[2]),
											Integer.parseInt(dt3Arr[1]) - 1,
											Integer.parseInt(dt3Arr[0]));
									i3 = cal3.compareTo(cal);
								}
								if (i3 > 0 || i3 == 0) {
									//  checking for slots are available or not
									// String status = util.isSlotsAvailable(dt3);
									String status = util
											.isSlotsAvailableWith24HrsFormat(dt3);
									if (status.equalsIgnoreCase("Booked"))
										css3 = "bookeddates";
									else
										css3 = "availabledates";
				%>
				<td valign=center align=middle><a class="<%=css3%>"
					href="otSlot.do?dispatch=getSlotDetails&slotDate=<%=dt3%>"><%=dt3%></a></td>
				<%
					} else {
				%>
				<td valign=center align=middle><label class="odd"><%=dt3%></label></td>
				<%
					}
							}
						} catch (Exception e) {
							out.println("");
						}
						String dt4 = "";
						String css4 = "";
						int i4 = 111;
						try {
							if (ht.size() >= 4) {
								if (ht.get(4) != null
										&& (!ht.get(4).toString().equals(""))) {
									dt4 = ht.get(4).toString();
									String dt4Arr[] = dt4.split("/");
									Calendar cal4 = Calendar.getInstance();
									cal4.set(Integer.parseInt(dt4Arr[2]),
											Integer.parseInt(dt4Arr[1]) - 1,
											Integer.parseInt(dt4Arr[0]));
									i4 = cal4.compareTo(cal);
								}
								if (i4 > 0 || i4 == 0) {
									//  checking for slots are available or not
									// String status = util.isSlotsAvailable(dt4);
									String status = util
											.isSlotsAvailableWith24HrsFormat(dt4);
									if (status.equalsIgnoreCase("Booked"))
										css4 = "bookeddates";
									else
										css4 = "availabledates";
				%>
				<td valign=center align=middle><a class="<%=css4%>"
					href="otSlot.do?dispatch=getSlotDetails&slotDate=<%=dt4%>"><%=dt4%></a></td>
				<%
					} else {
				%>
				<td valign=center align=middle><label class="odd"><%=dt4%></label></td>
				<%
					}
							}
						} catch (Exception e) {
							out.println("");
						}
						String dt5 = "";
						String css5 = "";
						int i5 = 111;
						try {
							if (ht.size() >= 1) {
								if (ht.get(5) != null
										&& (!ht.get(5).toString().equals(""))) {
									dt5 = ht.get(5).toString();

									String dt5Arr[] = dt5.split("/");
									Calendar cal5 = Calendar.getInstance();
									cal5.set(Integer.parseInt(dt5Arr[2]),
											Integer.parseInt(dt5Arr[1]) - 1,
											Integer.parseInt(dt5Arr[0]));
									i5 = cal5.compareTo(cal);
								}
								if (i5 > 0 || i5 == 0) {
									//  checking for slots are available or not
									// String status = util.isSlotsAvailable(dt5);
									String status = util
											.isSlotsAvailableWith24HrsFormat(dt5);
									if (status.equalsIgnoreCase("Booked"))
										css5 = "bookeddates";
									else
										css5 = "availabledates";
				%>
				<td valign=center align=middle><a class="<%=css5%>"
					href="otSlot.do?dispatch=getSlotDetails&slotDate=<%=dt5%>"><%=dt5%></a></td>
				<%
					} else {
				%>
				<td valign=center align=middle><label class="odd"><%=dt5%></label></td>
				<%
					}
							}
						} catch (Exception e) {
							out.println("");
						}
				%></td>
				<%
					String dt6 = "";
						String css6 = "";
						int i6 = 111;
						try {
							if (ht.size() >= 6) {
								if (ht.get(6) != null
										&& (!ht.get(6).toString().equals(""))) {
									dt6 = ht.get(6).toString();

									String dt6Arr[] = dt6.split("/");
									Calendar cal6 = Calendar.getInstance();
									cal6.set(Integer.parseInt(dt6Arr[2]),
											Integer.parseInt(dt6Arr[1]) - 1,
											Integer.parseInt(dt6Arr[0]));
									i6 = cal6.compareTo(cal);
								}
								if (i6 > 0 || i6 == 0) {
									//  checking for slots are available or not
									// String status = util.isSlotsAvailable(dt6);
									String status = util
											.isSlotsAvailableWith24HrsFormat(dt6);
									if (status.equalsIgnoreCase("Booked"))
										css6 = "bookeddates";
									else
										css6 = "availabledates";
				%>
				<td valign=center align=middle><a class="<%=css6%>"
					href="otSlot.do?dispatch=getSlotDetails&slotDate=<%=dt6%>"><%=dt6%></a></td>
				<%
					} else {
				%>
				<td valign=center align=middle><label class="odd"><%=dt6%></label></td>
				<%
					}
							}
						} catch (Exception e) {
							out.println("");
						}
				%></td>
				<%
					String dt7 = "";
						String css7 = "";
						int i7 = 111;
						try {
							if (ht.size() >= 7) {
								if (ht.get(7) != null
										&& (!ht.get(7).toString().equals(""))) {
									dt7 = ht.get(7).toString();

									String dt7Arr[] = dt7.split("/");
									Calendar cal7 = Calendar.getInstance();
									cal7.set(Integer.parseInt(dt7Arr[2]),
											Integer.parseInt(dt7Arr[1]) - 1,
											Integer.parseInt(dt7Arr[0]));
									i7 = cal7.compareTo(cal);
								}
								if (i7 > 0 || i7 == 0) {
									//String status = util.isSlotsAvailable(dt7);
									String status = util
											.isSlotsAvailableWith24HrsFormat(dt7);
									if (status.equalsIgnoreCase("Booked"))
										css7 = "bookeddates";
									else
										css7 = "availabledates";
				%>
				<td valign=center align=middle><a class="<%=css7%>"
					href="otSlot.do?dispatch=getSlotDetails&slotDate=<%=dt7%>"><%=dt7%></a></td>
				<%
					} else {
				%>
				<td valign=center align=middle><label class="odd"><%=dt7%></label></td>
				<%
					}
							}
						} catch (Exception e) {
							out.println("");
						}
				%></td>
				</tr>
				<%
					}
				%>
				<table width="75%" align="center">
					<tr></tr>
					<tr></tr>
					<tr>
						<td width="25%">Schedule Date</td>
						<td width="75%">
							<%
								String dt = "";
								if (request.getAttribute("sloDate123") != null)
									dt = (String) request.getAttribute("sloDate123");
							%> <input type="text" name="slotDate" id="slotDate" value="<%=dt%>"
							readonly="readonly">
						</td>
					</tr>
					<tr></tr>
					<tr></tr>
				</table>
				<%
					String mainSurgeon = "";
					if (requestList.getAttribute("requestList") != null) {
						form1 = (OTSchedulingSlotVO) requestList
								.getAttribute("requestList");
						String patName = util
								.getPatientNameFromId(form1.getPatientId());
						mainSurgeon = form1.getSurgeonName();
						if (form1.getActivityArea() != null) {
						}
						String actArea = util
								.getActivityAreaNameFromActivityAreaId(Integer
										.parseInt(form1.getActivityArea()));
						String reDepart = util
								.getDepartmentNameFromDepartmentId(Integer
										.parseInt(form1.getRequestedDepartment()));
				%>
				<table width="75%" align="center">
					<TR class=odd>
						<TD align=right width="19%">Patient Name</TD>
						<TD><input type="text" name="patientId" id="patientId"
							value="<%=patName%>" readonly="readonly" /> <input type="hidden"
							name="patient" id="patient" value="<%=form1.getPatientId()%>" />
							<input type="hidden" name="otRequestId" id="otRequestId"
							value="<%=form1.getOtRequestID()%>" /></td>
						<TD align=right width="19%">Episode ID</TD> <%
							String episodeId = util.getEpisodeId1(form1.getPatientId());
										
						%>
						<TD><input type="text" name="episodeId" id="episodeId"
							value="<%=util.getEpisodeId1(form1.getPatientId())%>" readonly="readonly" /></td>
					</TR>
					<tr class=odd>
						<TD align=right>OT Room</TD>
						<TD><input type="hidden" name="activityAreaID"
							id="activityAreaID" value="<%=form1.getActivityArea()%>" /> <input
							type="text" name="activityArea" id="activityArea"
							value="<%=actArea%>" readonly="readonly" /></td>
						<TD align=right>Department</TD>
						<TD><input type="text" name="requestedDepartment"
							id="requestedDepartment" value="<%=reDepart%>"
							readonly="readonly" /> <input type="hidden"
							name="requestedDepartmentId" id="requestedDepartmentId"
							value="<%=form1.getRequestedDepartment()%>" /></td>
					</tr>
					<tr class=odd>
						<TD width="19%" height="36" align=right>Procedure</TD>
						<TD><input type="hidden" name="serviceName" id="serviceName"
							value="<%=form1.getServiceName()%>" /> <input type="text"
							name="Input"
							value="<%=util.getServiceSpDescFromId(form1.getServiceName())%>"
							readonly="readonly" /></td>
						<TD align=right width="19%">Surgeon Name</TD>
						<TD><input type="text" name="reqSur" id="reqSur"
							value="<%=mainSurgeon%>" readonly="readonly" /></td>
					</tr>
					<tr class=odd>
						<TD width="19%" height="36" align=right>Requested Start Time</TD>
						<%      String reqSatTime = "";
								String fArrtm[]=form1.getFromTime().split(":");
										int ftm = Integer.parseInt(fArrtm[0]
										);
										if(ftm>24){
											reqSatTime = ""+(ftm-24)+":"+fArrtm[1];
										}
										else{
											reqSatTime = ""+ftm+":"+fArrtm[1];	
										}
						%>
						
						<TD><input type="text" name="startTime"
							value="<%=reqSatTime%>" readonly="readonly" /></td>
						<TD align=right width="19%">Requested End Time</TD>
						<%      String reqEndTime = "";
								String fArretm[]=form1.getSlotTime().split(":");
										int fetm = Integer.parseInt(fArretm[0]);
										if (fetm == 24) {
											reqEndTime = "00:" + fArretm[1];
										} else if (fetm > 24) {
											reqEndTime = "" + (fetm - 24) + ":" + fArretm[1];
										} else {
											reqEndTime = "" + fetm + ":" + fArretm[1];
										}
						%>
						<TD><input type="text" name="endTime" id="endTime"
							value="<%=reqEndTime%>" readonly="readonly" /></td>
						<%
							}
						%>
					</tr>
					<tr>
						<td colspan="4"></td>
					</tr>
					<tr>
						<td colspan="4"></td>
					</tr>
				</table>
				<table class="css" width="75%" align="center" border="0"
					cellpadding="1" cellspacing="1" id="tblslots">
					<THEAD>
						<tr>
							<TH id=th1></TH>
							<TH id=th2>Time</TH>
							<TH id=th5>Status</TH>
						</tr>
					</THEAD>
					<tbody>
						<%
							String status = "Available";
							try {
								for (int ki = 0; ki < timeList.size() - 1; ki++) {
						%>
						<%
							ArrayList scheduleList = new ArrayList();
									HttpSession checkSession1 = request.getSession(false);
									String fromTime = "", toTime = "";
									String status1 = "", fTime[], scheduleId = "";
									/*if(checkSession1.getAttribute("checkTimeList")!=null){
										scheduleList=(ArrayList)checkSession1.getAttribute("checkTimeList");
									}			    
									Iterator statusList=scheduleList.iterator();
									while(statusList.hasNext()){
										OtShedulingTbl time=(OtShedulingTbl)statusList.next();
										status1=time.getStatus();
										
										String fArr[]=time.getStartTime().split(":");
										int ft = Integer.parseInt(fArr[0]);
										if(ft>12){
											fromTime = ""+(ft-12)+":pm";
										}
										else{
											fromTime = ""+ft+":am";	
										}
										String tArr[]=time.getEndTime().split(":");
										int tt = Integer.parseInt(tArr[0]);
										if(tt>12){
											toTime = ""+(tt-12)+":pm";
										}
										else{
											toTime = ""+tt+":am";	
										}
											
										int noOfTimes = tt - ft;
										int dft = ft;
										for(int jj=1;jj<=noOfTimes;jj++){  
										if(dft>12){
												fromTime = ""+(dft-12)+":pm";
											}
											else{
												fromTime = ""+dft+":am";	
											}						
											if(((timeList.get(ki).toString()).equalsIgnoreCase(fromTime))||((timeList.get(ki+1).toString()).equalsIgnoreCase(toTime))){
												if(status1.equalsIgnoreCase("cancel"))
													status="Available";
												else
													status=status1;
												scheduleId=time.getOtShedulingId();
												dft++;
												break;
											}
											else{
												status="Available";
											}
											
										}
										if((timeList.get(ki+1).toString()).equalsIgnoreCase(toTime))
											break;
									}*/
									Hashtable ht = new Hashtable();
									if (checkSession1.getAttribute("scheduledHT") != null) {
										ht = (Hashtable) checkSession1
												.getAttribute("scheduledHT");
									}
									if (ht.size() > 0) {
										ArrayList listOfFromTimes = (ArrayList) ht
												.get("FromTimes");
										String id = "";
										String desc = "";
										for (int j = 0; j < listOfFromTimes.size(); j++) {
											id = listOfFromTimes.get(j).toString();
											desc = ht.get(id).toString();
											if (id.equalsIgnoreCase(timeList.get(ki).toString())) {
												status = desc;
												break;
											} else {
												status = "Available";
											}
										}
									}
									String checked = "", disabled = "", myClass = "";
									if (!status.equalsIgnoreCase("Available")) {
										disabled = "disabled";
										myClass = "bookeddates";
									} else {
										myClass = "availabledates";
									}
									try {
										// Time checking
										Calendar cal1 = Calendar.getInstance();
										SimpleDateFormat sdf = new SimpleDateFormat("hh:mm a");
										SimpleDateFormat sdf1 = new SimpleDateFormat(
												"dd/MM/yyyy");
										String curDate = sdf1.format(cal1.getTime());
										String curTime = sdf.format(cal1.getTime());
										// Current Hour and Min
										String[] curTimes = curTime.split(":");
										String curHr = curTimes[0];
										String[] curPeriod = curTimes[1].split(" ");
										String curMin = curPeriod[0];
										// To Hour and Min
										String[] toTimes = timeList.get(ki + 1).toString()
												.split(":");
										String toHour = toTimes[0];
										String[] toPeriod = toTimes[1].split(" ");
										String toMin = toPeriod[0];
										if (dt.equals(curDate)) {
											if (curPeriod[1].equalsIgnoreCase(toPeriod[1])) {
												if (toPeriod[1].equalsIgnoreCase("PM")) {
													if (Integer.parseInt(toHour) != 12) {
														toHour = String.valueOf(Integer
																.parseInt(toHour) + 12);
													}
													if (Integer.parseInt(curHr) != 12) {
														curHr = String.valueOf(Integer
																.parseInt(curHr) + 12);
													}
												}
												if (Integer.parseInt(toHour) >= Integer
														.parseInt(curHr)) {
													if (Integer.parseInt(toHour) == Integer
															.parseInt(curHr)) {
														if (Integer.parseInt(toMin) > Integer
																.parseInt(curMin)) {
															if (!status.equals("Booked")) {
																status = "Available";
																disabled = "";
																myClass = "availabledates";
															}
														} else {
															if (!status.equals("Booked")) {
																status = "Not Available";
																disabled = "disabled";
																myClass = "scheduleexpireddates";
															}
														}
													} else {
														if (!status.equals("Booked")) {
															status = "Available";
															disabled = "";
															myClass = "availabledates";
														}
													}
												} else {
													if (!status.equals("Booked")) {
														status = "Not Available";
														disabled = "disabled";
														myClass = "scheduleexpireddates";
													}
												}
											} else if ((curPeriod[1].equalsIgnoreCase("PM"))
													&& (toPeriod[1].equalsIgnoreCase("AM"))) {
												if (!status.equals("Booked")) {
													status = "Not Available";
													disabled = "disabled";
													myClass = "scheduleexpireddates";
												}
											} else if ((curPeriod[1].equalsIgnoreCase("AM"))
													&& (toPeriod[1].equalsIgnoreCase("PM"))) {
												if (!status.equals("Booked")) {
													status = "Available";
													disabled = "";
													myClass = "availabledates";
												}
											}
										}
									} catch (Exception e) {
										e.printStackTrace();
									}
						%>
						<tr class="<%=myClass%>">
							<td align="center"><input type="checkbox" <%=disabled%>
								name='<%="cb" + ki%>' id='<%="cb" + ki%>'
								value="<%=timeList.get(ki).toString()%>to<%=timeList.get(ki + 1).toString()%>"
								onclick="resetEmpDetails()" /></td>
							<td align="center"><%=timeList.get(ki).toString()%> to <%=timeList.get(ki + 1).toString()%></td>
							<td><%=status%></td>
							<%
								if (!status.equalsIgnoreCase("Available")) {
							%>
							<TD align=middle style="display: none;"><A
								href="otScheduleCancel.do?id=<%=scheduleId%>"> <IMG
									class=icon title="Cancel" height=16 alt="Cancel the schedule"
									src="img/b_browse.png" width=16></A></TD>
							<%
								} else {
							%>
							<%
								}
							%>
						</tr>
						<%
							}
							} catch (Exception e) {
								out.println("");
							}
						%>
						<tr class="odd">
							<td colspan="3" align="right"><input type="hidden"
								name="sfromTime" id="sfromTime" /> <input type="hidden"
								name="stoTime" id="stoTime" /> <%
 	String disabled = "disabled";
 	if (request.getAttribute("disabled") != null)
 		disabled = "";
 %> <input id="resourceBtn" type="button"
								<%=disabled%> value="Get Resources"
								onClick="return getResources()" /></td>
						</tr>
					</tbody>
				</table>
				<%
					HttpSession ss = request.getSession(true);
					if (ss.getAttribute("roasterDetails") != null) {
						OTRoasterVO rvo = (OTRoasterVO) ss
								.getAttribute("roasterDetails");
				%>
				<table width="75%" align="center" id="tblroaster" style="display:none">
					<tr class=odd>
						<TD width="17%" height="26" align=right>Surgeon <span
							class="mandatory">*</span></TD>
						<TD width="25%">
							<Select name="surgeonName" id="surgeonName">
								<option value="">Select</option>
								<% try{
									Hashtable ht = util.getMastersForOTResourcess("surgeonName");  
									ArrayList listOfIds =(ArrayList)ht.get("Ids");
									int id=0; 
									String desc="";
									for(int i1=0;i1<listOfIds.size();i1++){
										id 			= 	Integer.parseInt(listOfIds.get(i1).toString());
										desc = ht.get(id).toString();%>
											<option value="<%=id%>"> <%=desc%></option>
							<%  	}	
								}catch(Exception ex){
									ex.printStackTrace();
								} %>
							</select>
							
						</td>
						<TD width="22%">Nurse <span class="mandatory">*</span></td>
						<TD width="36%">
						<Select name="nurseName" id="nurseName"><option value="">Select</option>
						<% try{
								Hashtable ht = util.getMastersForOTResourcess("nurseName");  
								ArrayList listOfIds =(ArrayList)ht.get("Ids");
								int id=0; 
								String desc="";
								for(int i1=0;i1<listOfIds.size();i1++){
									id 			= 	Integer.parseInt(listOfIds.get(i1).toString());
									desc = ht.get(id).toString();%>
										<option value="<%=id%>"> <%=desc%></option>
						<%  	}	
							}catch(Exception ex){
								ex.printStackTrace();
							} %>
						</select></td>
					</tr>
					<tr class="odd">
						<td align="right" width="17%">Technician <span class="mandatory">*</span></td>
						<td width="25%">
							<Select name="technicianName" id="technicianName"><option value="">Select</option>
								<% try{
									Hashtable ht = util.getMastersForOTResourcess("technicianName");  
									ArrayList listOfIds =(ArrayList)ht.get("Ids");
									int id=0; 
									String desc="";
									for(int i1=0;i1<listOfIds.size();i1++){
										id 			= 	Integer.parseInt(listOfIds.get(i1).toString());
										desc = ht.get(id).toString();%>
											<option value="<%=id%>"> <%=desc%></option>
							<%  	}	
								}catch(Exception ex){
									ex.printStackTrace();
								} %>
							</select>
						</td>
						<td width="22%">Anaesthetist <span class="mandatory">*</span></td>
						<td width="36%">
							<Select name="anesthetisticName" id="anesthetisticName"><option value="">Select</option>
								<% try{
										Hashtable ht = util.getMastersForOTResourcess("anesthetisticName");  
										ArrayList listOfIds =(ArrayList)ht.get("Ids");
										int id=0; 
										String desc="";
										for(int i1=0;i1<listOfIds.size();i1++){
											id 			= 	Integer.parseInt(listOfIds.get(i1).toString());
											desc = ht.get(id).toString();%>
												<option value="<%=id%>"> <%=desc%></option>
								<%  	}	
									}catch(Exception ex){
										ex.printStackTrace();
									} %>
							</select>
						</td>
					</tr>
				</table>
				<%
					}
				%>
				<table width="75%" align="center" id="tblequip" style="display:none">
					<TR class="odd">
						<TD width="36%" align="right">Equipment Name</TD>
						<TD width="64%"><SELECT id="equpimentName"
							name="equpimentName" multiple="multiple">
								<OPTION value="">Select...</OPTION>
								<%
									try {
										Hashtable ht = util.getEquipmentDetailsList();
										ArrayList listOfIds = (ArrayList) ht.get("Ids");
										String id = "";
										String desc = "";
										for (int ii = 0; ii < listOfIds.size(); ii++) {
											id = listOfIds.get(ii).toString();
											desc = ht.get(id).toString();
								%>
								<option value="<%=id%>"><%=desc%></option>
								<%
									}
									} catch (Exception ex) {
										ex.printStackTrace();
									}
								%>
						</select></TD>
					</tr>
					<tr class="odd">
						<td width="100%">
							<table id="multiSurgeonTbl">
								<tr>
									<TD width="17%" height="16">Additional Surgeon</TD>
									<TD width="25%" align="center"><Select
										name="additionalsurgeonName1" id="additionalsurgeonName1">
											<OPTION value="">Select...</OPTION>
											<%
												try {
													Hashtable ht = util.getSurgeonListForOT();
													ArrayList listOfIds = (ArrayList) ht.get("Ids");
													Integer id = 0;
													String desc = "";
													for (int ii = 0; ii < listOfIds.size(); ii++) {
														id = Integer.parseInt(listOfIds.get(ii).toString());
														desc = ht.get(id).toString();
											%>
											<option value="<%=id%>"><%=desc%></option>
											<%
												}
												} catch (Exception ex) {
													ex.printStackTrace();
												}
											%>
									</select></td>
								</tr>
								<input type="hidden" id="multiSurgeonTbllength"
									name="multiSurgeonTbllength" value="1">
							</table>
						</td>
						<td width="17%"><input type="button" id="btnAdd"
							value="Add Row" onClick="addSurgeonName();" /></td>
					</tr>

					<tr class="odd">
						<td width="100%">
							<table id="multiAnaesthetistTbl">
								<tr>
									<TD width="17%" height="16">Additional Anaesthetist</TD>
									<TD width="25%" align="center"><Select
										name="additionalAnaesthetist1" id="additionalAnaesthetist1">
											<OPTION value="">Select...</OPTION>
											
											<% try{
										Hashtable ht = util.getMastersForOTResourcess("anesthetisticName");  
										ArrayList listOfIds =(ArrayList)ht.get("Ids");
										int id=0; 
										String desc="";
										for(int i1=0;i1<listOfIds.size();i1++){
											id 			= 	Integer.parseInt(listOfIds.get(i1).toString());
											desc = ht.get(id).toString();%>
												<option value="<%=id%>"> <%=desc%></option>
								<%  	}	
									}catch(Exception ex){
										ex.printStackTrace();
									} %>
										
									</select></td>
									<input type="hidden" id="multiAnaesthetistTbllength"
										name="multiAnaesthetistTbllength" value="1">
								</tr>
							</table>
						</td>
						<td width="17%"><input type="button" id="btnAdd"
							value="Add Row" onClick="addAnaesthetistName();" /></td>
					</tr>
					<tr>
						<TD colspan="2" align="right"><input type="submit"
							value="Book" <%=disabled%> class="addPointerEvents" onClick="return set('book');">
							<input type="hidden" name="dispatch" id="dispatch" /></TD>
					</tr>
				</table>
				</FORM>
</BODY>
</HTML>