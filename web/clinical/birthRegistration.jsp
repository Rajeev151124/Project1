<%@page import="java.text.SimpleDateFormat"%>
<%@ page import="java.util.Map"%>
<%@ page import="java.util.HashMap"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.bean.BirthRegistrationTbl" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Hashtable" %>
<%@ page import="com.cgsl.neura.bean.Stage2FoetusDetailsTbl" %>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>

<% Utility util = Utility.getInstance(); 
   SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
 TokenProcessor tp		=	TokenProcessor.getInstance();
    tp.saveToken(request);
%>
 
 <jsp:useBean id="bean" class="com.cgsl.neura.bean.BirthRegistrationTbl" scope="page" />
<html>
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
		<script language="javaScript" type="text/javaScript" src="js/timepicker.js"></script>
		<title>..:: Neura - Birth Registration ::..</title>		
		<style>
		.timePickerCss{
			left :2333px !important;
		}
		</style>
		<script>
		
			function set(target){
				if(target!="fetch"){
					var a =document.getElementById('tablelength').value;
				for(b=1;b<=a;b++){
					if(document.getElementById('babyWeight'+b).value==""){
						alert("Baby weight should not be empty");
						$('#babyWeight'+b).removeClass("input_field_medium validate[optional,custom[amount],minSize[1],maxSize[5]]");
						$('#babyWeight'+b).addClass("input_field_medium validate[required,custom[amount],minSize[1],maxSize[5]]");
						return false;
					}
					/* if(document.getElementById('notofiedBy'+b)!="null" && document.getElementById('notofiedBy'+b).value==""){
						alert("Notofied By Should Not Emepty");
						$('#notofiedBy'+b).addClass("input_field_color validate[optional]");
						$('#notofiedBy'+b).removeClass("input_field_color validate[required]");
						return false;
					} */
				}
				}
				document.regForm.dispatch.value=target;
			}
			
			
			function viewHistory(){
				var value=document.getElementById('birthRegistrationId').value;
				window.open('changeViewHistory.jsp?name=Birth Registration ID&id='+value,'127','width=500,height=300')
			}
			
			
			function getBabyDetails(){
				document.getElementById("refresh").click();
			}
			
			function MM_openBrWindow(theURL,winName,features) { //v2.0
				window.open(theURL,winName,features);
			}
			
			function PopupCenter(pageURL, title,w,h,criteria) {
				var pageURL				=	""+pageURL+"?criteria="+criteria;
				var left 				= 	(screen.width/2)-(w/2)+85;
				var top 				= 	(screen.height/2)-(h/2)-32;
				var targetWin 			= 	window.open (pageURL, title, 'toolbar=no, location=no, directories=no, status=no, menubar=no, scrollbars=yes, resizable=no, copyhistory=no, width='+w+', height='+h+', top='+top+', left='+left);
				targetWin.focus();
			}
			
			function GetValueFromChild(id,firstName,episodeId,epiosdeType,EpsiodeDate,Status,gender,dob) {
				document.getElementById("patientId").value=id;
				document.getElementById("patientId").focus();
				document.getElementById("episodeId").value=epiosdeType;
			}
			
			var stillBirth ="";
			var estimateValue="Yes";
			function stillBirthYes(value){
				stillBirth = value;
				document.getElementById('stillBirthYesTable').style.display="inline";
				document.getElementById('stillBirth_Yes_Estimation_Yes_No').style.display="inline";
				document.getElementById('stillBirth_Yes_Estimation_Yes_Table').style.display="inline";
				if(estimateValue=="Yes"){
					document.getElementById('stillBirth_Yes_Estimation_Yes_Table').style.display="inline";
				}else{
					document.getElementById('stillBirth_Yes_Estimation_Yes_Table').style.display="none";
				}
				document.getElementById('stillBirthNoTable').style.display="none";
				document.getElementById('stillBirth_No_Estimation_Yes_No').style.display="none";
				document.getElementById('stillBirth_No_Estimation_Yes_Table').style.display="none";
				document.getElementById('estimationTable').style.display="inline";
			}
			
			function stillBirthNo(value){
				stillBirth = value;
				document.getElementById('stillBirthNoTable').style.display="inline";
				document.getElementById('stillBirth_No_Estimation_Yes_No').style.display="inline";
				document.getElementById('stillBirth_No_Estimation_Yes_Table').style.display="inline";
				if(estimateValue=="Yes"){
					document.getElementById('stillBirth_No_Estimation_Yes_Table').style.display="inline";
				}else{
					document.getElementById('stillBirth_No_Estimation_Yes_Table').style.display="none"; 
				}
				document.getElementById('stillBirthYesTable').style.display="none";
				document.getElementById('stillBirth_Yes_Estimation_Yes_Table').style.display="none";
				document.getElementById('stillBirth_Yes_Estimation_Yes_No').style.display="none";
				document.getElementById('estimationTable').style.display="inline";
			}
			
			function estimationYesNo(value){
				estimateValue = value;
				if(stillBirth=="Yes" && estimateValue=="Yes"){
				   document.getElementById('stillBirth_Yes_Estimation_Yes_Table').style.display="inline";
				   document.getElementById('stillBirth_Yes_Estimation_Yes_No').style.display="inline";
				   document.getElementById('stillBirth_No_Estimation_Yes_Table').style.display="none";
				   document.getElementById('stillBirth_No_Estimation_Yes_No').style.display="none";
				}else if(stillBirth=="Yes" && estimateValue=="No"){
				   document.getElementById('stillBirth_Yes_Estimation_Yes_No').style.display="inline"; 
				   document.getElementById('stillBirth_Yes_Estimation_Yes_Table').style.display="none";
				   document.getElementById('stillBirth_No_Estimation_Yes_Table').style.display="none";
				   document.getElementById('stillBirth_No_Estimation_Yes_No').style.display="none";
				}else if(stillBirth=="No" && estimateValue=="No"){
				   document.getElementById('stillBirth_Yes_Estimation_Yes_No').style.display="none"; 
				   document.getElementById('stillBirth_Yes_Estimation_Yes_Table').style.display="none";
				   document.getElementById('stillBirth_No_Estimation_Yes_Table').style.display="none";
				   document.getElementById('stillBirth_No_Estimation_Yes_No').style.display="inline";
				}else if(stillBirth=="No" && estimateValue=="Yes"){
				   document.getElementById('stillBirth_Yes_Estimation_Yes_No').style.display="none"; 
				   document.getElementById('stillBirth_Yes_Estimation_Yes_Table').style.display="none";
				   document.getElementById('stillBirth_No_Estimation_Yes_Table').style.display="inline";
				   document.getElementById('stillBirth_No_Estimation_Yes_No').style.display="inline";
				}else{
					document.getElementById('stillBirth_Yes_Estimation_Yes_No').style.display="none"; 
				   document.getElementById('stillBirth_Yes_Estimation_Yes_Table').style.display="none";
				   document.getElementById('stillBirth_No_Estimation_Yes_Table').style.display="none";
				   document.getElementById('stillBirth_No_Estimation_Yes_No').style.display="none";
				}
			}
		
			$(function() {
				$('#fromDate').datepicker({ 
					minDate: new Date,
					dateFormat: 'dd/mm/yy',
			    });
			});
			
			var ControlToSet;
			var theForm = document.frm;
			var CalWidth=180;
			var StartYear = "";
			var EndYear = "";
			var FormatAs;
			var NN4 = (navigator.appName.indexOf("Netscape")>=0 && !document.getElementById)? true : false;
			var NN6 = (document.getElementById && navigator.appName.indexOf("Netscape")>=0 )? true: false;
			var TOP;
			var LEFT;

			if(NN4)document.captureEvents(Event.MOUSEMOVE);

			document.onmousemove = LogPosition;

			function LogPosition(evt){
				if (NN4||NN6){
					LEFT=evt.screenX;
					TOP=evt.screenY-10;
				}
				else{
					LEFT=event.screenX;
					TOP=event.screenY-10;
				}
			}
			function ShowCalendar(CONTROL,START_YEAR,END_YEAR,FORMAT){
				ControlToSet = eval(CONTROL);
				StartYear = START_YEAR;
				EndYear = END_YEAR;
				FormatAs = FORMAT;

				var strFeatures = "width=" + CalWidth + ",height=140" + ",left=" + LEFT + ",top=" + TOP;
				var CalWindow = window.open("img/HTMLCalendar.htm","Calendar", strFeatures)
				CalWindow.focus();
			}
			
			function removeValidations(){
				/*document.getElementById("episodeId").value="";
				document.getElementById("motherName").value="";
				var patientId = document.getElementById("patientID").value;
				if(patientId==""){
					alert("please provide Patient Id and fetch Details");
					document.getElementById("patientID").focus();
					return false;
				}
					return true;*/
					var a =document.getElementById('tablelength').value;
				for(b=1;b<=a;b++){
					
						$('#babyWeight'+b).removeClass("input_field_medium validate[required,custom[amount],minSize[1],maxSize[5]]");
						$('#notofiedBy'+b).removeClass("input_field_color validate[optional]");
						$('#transfer'+b).removeClass("validate[required]");
						
					
				}
					
				$('#episodeId').removeClass('validate[required]');
				$('#plurality').removeClass('validate[required]');
				$('#recordNo').removeClass('validate[required]');		
			}

/////////////////////////////////////////////////////////////////////
			
			/////////////////////////////////////////////	
		
			function enablefileds(stillBirth,value,iteration){
				if(value=="Yes" ){
					if(stillBirth=="Live Birth"){
						document.getElementById("reasonForEstimation"+iteration).disabled=false;
					}else{
						document.getElementById("reasonForEstimationDeath"+iteration).disabled=false;
						document.getElementById("placeOfDeath"+iteration).disabled=false;
					}
				}else if(value=="No"){
					document.getElementById("reasonForEstimation"+iteration).value="";
					document.getElementById("reasonForEstimation"+iteration).text="Select";
					document.getElementById("reasonForEstimation"+iteration).disabled=true;
					document.getElementById("reasonForEstimationDeath"+iteration).value="";
					document.getElementById("reasonForEstimationDeath"+iteration).text="Select";
					document.getElementById("reasonForEstimationDeath"+iteration).disabled=true;
					document.getElementById("placeOfDeath"+iteration).value="";
					document.getElementById("placeOfDeath"+iteration).text="Select";
					document.getElementById("placeOfDeath"+iteration).disabled=true;
				}
			}
			
			function maternalData(plurarity){
				
				var i;
				if(plurarity=="Single")
					i=1;
				if(plurarity=="Twin")
					i=2;
				if(plurarity=="Triplets")
					i=3;				    
				if(plurarity=="Quintuplets")
					i=4;	 
				if(plurarity=="Pentuplets")
					i=5;
				if(plurarity=="Sextuplets")
					i=6;
				if(plurarity=="Septuplets")
					i=7;
				if(plurarity=="Octuplets")
					i=8;			  			  			  				  			  			  			  
				
				var tbl = document.getElementById('mainTable');
				
				for(var iteration=1;iteration<=i;iteration++)
				{	
					(function(iteration) {
						
						var row = tbl.insertRow(iteration);
						var cell0 = row.insertCell(0);
						var el0 = document.createElement('input');
						el0.type = 'text';
						el0.name = 'recordno' + iteration;
						el0.id 	= 'recordno' + iteration;
						el0.size = 2;
						el0.value	=	iteration;
						el0.readOnly=true;
						cell0.appendChild(el0);
						
						var cell1 = row.insertCell(1);
						var el1 = document.createElement('input');
						el1.type = 'text';
						el1.name = 'stillBirth' + iteration;
						el1.id 	= 'stillBirth' + iteration;
						el1.readOnly=true;
						el1.size=12;
						cell1.appendChild(el1);
						
						var cell2 = row.insertCell(2);
						var el2 = document.createElement('input');
						el2.type = 'text';
						el2.name = 'motherName' + iteration;
						el2.id 	= 'motherName' + iteration;
						el2.readOnly=true;
						cell2.appendChild(el2);
						
						var cell3 	= row.insertCell(3);
						var el3h   	=  document.createElement("input");	
						el3h.type	=	"hidden";
						el3h.id    	= 	'genderId' + iteration;
						el3h.name   = 	'genderId' + iteration;
						var el3 	= document.createElement('input');
						el3.type 	= 'text';
						el3.name 	= 'gender' + iteration;
						el3.id 		= 'gender' + iteration;
						el3.size	= 7;
						el3.style.display='none';
						el3.readOnly=true;
						cell3.appendChild(el3h);
						cell3.appendChild(el3);
						
						var cell03 	= row.insertCell(4);
						var el03h   =  document.createElement("input");	
						el03h.type	=	"hidden";
						el03h.id    = 	'deliveryId' + iteration;
						el03h.name  = 	'deliveryId' + iteration;
						var el03 	= document.createElement('input');
						el03.type 	= 'text';
						el03.name 	= 'delivery' + iteration;
						el03.id 	= 'delivery' + iteration;
						el03.readOnly=true;
						cell03.appendChild(el03h);
						cell03.appendChild(el03);
						
						var cell4 	= row.insertCell(5);
						var el4 	= document.createElement('input');
						el4.type 	= 'text';
						el4.name 	= 'babyWeight' + iteration;
						el4.id 		= 'babyWeight' + iteration;
						el4.setAttribute('class','input_field_medium validate[optional,custom[amount],minSize[1],maxSize[5]]');
						//el4.readOnly=true;
						el4.size	= 5;
						cell4.appendChild(el4);
						
						var cell5 	= row.insertCell(6);
						var el5 	= document.createElement('input');
						el5.type 	= 'text';
						el5.name 	= 'dateOfBirth' + iteration;
						el5.id 		= 'dateOfBirth' + iteration;
						el5.style.display='none';
						el5.size	= 10;
						el5.readOnly=true;
						cell5.appendChild(el5);
						
						var cell6 	= row.insertCell(7);
						var el6 	= document.createElement('input');
						el6.type 	= 'text';
						el6.name 	= 'timeOfBirth' + iteration;
						el6.id 		= 'timeOfBirth' + iteration;
						el6.size	= 8;
						el6.style.display='none';
						el6.readOnly=true;
						cell6.appendChild(el6);
						
						var cell7 	= row.insertCell(8);
						var el7		= document.createElement('input');
						el7.type 	= 'text';
						el7.name 	= 'dateOfDeath' + iteration;
						el7.id 		= 'dateOfDeath' + iteration;
						el7.size	= 10;
						el7.style.display='none';
						el7.readOnly=true;
						cell7.appendChild(el7);
						
						var cell8 	= row.insertCell(9);
						var el8 	= document.createElement('input');
						el8.type 	= 'text';
						el8.name 	= 'timeOfDeath' + iteration;
						el8.id 		= 'timeOfDeath' + iteration;
						el8.size	= 8;	
						el8.style.display='none';
						el8.readOnly=true;
						cell8.appendChild(el8);
						
						var cell9 	= row.insertCell(10);
						var el9 	= document.createElement('SELECT');
						el9.name 	= 'estimation' + iteration;
						el9.id 		= 'estimation' + iteration;
						var objOption = document.createElement('option') ;  
						objOption.text="Select"; 
						objOption.value="";
						el9.options.add(objOption) 
						var objOption1 = document.createElement('option') ;  
						objOption1.text="Yes"; 
						objOption1.value="Yes";
						el9.options.add(objOption1) 
						var objOption2 = document.createElement('option') ;  
						objOption2.text="No"; 
						objOption2.value="No";
						el9.options.add(objOption2);
						el9.onchange	=	function(){enablefileds(document.getElementById("stillBirth"+iteration).value,this.value,iteration)};
						el3.setAttribute('class','input_field_color validate[required]');
						cell9.appendChild(el9);
						
						var cell10 	= row.insertCell(11);
						var el10 	= document.createElement('SELECT');
						el10.name 	= 'reasonForEstimation' + iteration;
						el10.id 	= 'reasonForEstimation' + iteration;
						var objOption = document.createElement('option') ;  
						objOption.text="Select"; 
						objOption.value="";
						el10.options.add(objOption) 
						var objOption1 = document.createElement('option') ;  
						objOption1.text="ACTUAL DOB NOT KNOWN"; 
						objOption1.value="ACTUAL DOB NOT KNOWN";
						el10.options.add(objOption1) 
						var objOption2 = document.createElement('option') ;  
						objOption2.text="NOT SPECIFIED"; 
						objOption2.value="NOT SPECIFIED";
						el10.options.add(objOption2); 
						el10.disabled=true;
						el10.style.display='none';
						el10.setAttribute('class','input_field_color validate[required]');
						cell10.appendChild(el10);
						
						var cell11 	= row.insertCell(12);
						var el11 	= document.createElement('SELECT');
						el11.name 	= 'reasonForEstimationDeath' + iteration;
						el11.id		= 'reasonForEstimationDeath' + iteration;
						var objOption = document.createElement('option') ;  
						objOption.text="Select"; 
						objOption.value="";
						el11.options.add(objOption) 
						var objOption1 = document.createElement('option') ;  
						objOption1.text="ACTUAL DOD NOT KNOWN"; 
						objOption1.value="ACTUAL DOD NOT KNOWN";
						el11.options.add(objOption1) 
						var objOption2 = document.createElement('option') ;  
						objOption2.text="NOT SPECIFIED"; 
						objOption2.value="NOT SPECIFIED";
						el11.options.add(objOption2); 
						el11.style.display='none';
						el11.disabled=true;
						el11.setAttribute('class','input_field_color validate[required]');
						cell11.appendChild(el11);
						
						var cell12 	= row.insertCell(13);
						var el12 	= document.createElement('SELECT');
						el12.name 	= 'placeOfDeath' + iteration;
						el12.id		= 'placeOfDeath' + iteration;
						var objOption 	= 	document.createElement('option') ;  
						objOption.text	=	"Select"; 
						objOption.value	=	"";
						el12.options.add(objOption) 
			<% 			try {
							Hashtable ht			=	util.getPlaceOfDeath();
							ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
							int id					=	0; 
							String desc				=	"";
							for(int i=0;i<listOfIds.size();i++) {
								id 					= 	Integer.parseInt(listOfIds.get(i).toString());
								desc 				= 	ht.get(id).toString();	 %>
								var objOption1 		= 	document.createElement('option') ;  
								objOption1.text		=	"<%=desc%>"; 
								objOption1.value	=	"<%=id%>";
								el12.options.add(objOption1);
			<% 				}
						} catch (Exception ex) {
							ex.printStackTrace();
						}	%> 
						el12.disabled=true;
						el12.style.display='none';
						el12.setAttribute('class','input_field_color validate[required]');
						cell12.appendChild(el12);
						
						var cell13 = row.insertCell(14);
						var el13 = document.createElement('input');
						el13.type = 'checkbox';
						el13.name = 'residence' + iteration;
						el13.id = 'residence' + iteration;
						el13.style.display='none';
						cell13.appendChild(el13);
						
						var cell14 = row.insertCell(15);
						var el14 = document.createElement('input');
						el14.type = 'checkbox';
						el14.name = 'religion' + iteration;
						el14.id = 'religion' + iteration;
						el14.style.display='none';
						cell14.appendChild(el14);
						
						var cell15 = row.insertCell(16);
						var el15 = document.createElement('input');
						el15.type = 'checkbox';
						el15.name = 'contact' + iteration;
						el15.id = 'contact' + iteration;
						el15.style.display='none';
						cell15.appendChild(el15);
						
						var cell16 	= row.insertCell(17);
						var el16 	= document.createElement('SELECT');
						el16.name 	= 'transfer' + iteration;
						el16.id		= 'transfer' + iteration;
						var objOption = document.createElement('option') ;  
						objOption.text="Select"; 
						objOption.value="";
						el16.options.add(objOption) 
						var objOption1 = document.createElement('option') ;  
						objOption1.text="Yes"; 
						objOption1.value="Yes";
						el16.options.add(objOption1) 
						var objOption2 = document.createElement('option') ;  
						objOption2.text="No"; 
						objOption2.value="No";
						el16.options.add(objOption2); 
						el16.style.display='none';
						el16.setAttribute('class','input_field_color validate[required]');
						cell16.appendChild(el16);
						
						var cell17 	= row.insertCell(18);
						var el17 	= document.createElement('SELECT');
						el17.name 	= 'notifiedBy' + iteration;
						el17.id		= 'notifiedBy' + iteration;
						var objOption 	= 	document.createElement('option') ;  
						objOption.text	=	"Select"; 
						objOption.value	=	"";
						el17.options.add(objOption) 
			<% 			try {
							Hashtable ht			=	util.getPlaceOfDeath();
							ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
							int id					=	0; 
							String desc				=	"";
							for(int i=0;i<listOfIds.size();i++) {
								id 					= 	Integer.parseInt(listOfIds.get(i).toString());
								desc 				= 	ht.get(id).toString();	 %>
								var objOption1 		= 	document.createElement('option') ;  
								objOption1.text		=	"<%=desc%>"; 
								objOption1.value	=	"<%=id%>";
								el17.options.add(objOption1);
			<% 				}
						} catch (Exception ex) {
							ex.printStackTrace();
						}	%> 
						el17.style.display='none';
						el17.setAttribute('class','input_field_color validate[optional]');
						cell17.appendChild(el17);
						
						var cell18 	= row.insertCell(19);
						var el18 	= document.createElement('input');
						el18.type 	= 'text';
						el18.name 	= 'notifiedDate' + iteration;
						el18.id 	= 'notifiedDate' + iteration;
						el18.readOnly=true;
						el18.setAttribute('class','input_field_medium validate[custom[custdate],past[now]] text-input datepicker ');
						el18.style.display='none';
						cell18.appendChild(el18);
						mDynCalendar(iteration);
						
						var cell19 	= row.insertCell(20);
						var el19 	= document.createElement('input');
						el19.type 	= 'text';
						el19.name 	= 'notifiedTime' + iteration;
						el19.id 	= 'notifiedTime' + iteration;
						el19.size	=	8;
						el19.readOnly=true;
						el19.onblur=function (){validateDatePicker(this)};
						var el19h 	= document.createElement('img');
						el19h.src	=  'images/timepicker2.gif';
						//el19h.style.width='z-index: 999; position: absolute; visibility: visible; left: 2402px; top: 372px;';
						el19h.id 	= 'timeImg' + iteration;
						el19h.className 	= 'abc' ;
						el19h.width	=	30;
						el19h.height=	20;
						el19h.border=	0;	
						el19h.style	=	'cursor:hand';
						el19h.onclick = function(){selectTime(this,document.getElementById('notifiedTime'+iteration));timePickerCss()};
					
						cell19.appendChild(el19);
						cell19.appendChild(el19h);
					
						var cell20 	= row.insertCell(21);
						var el20 	= document.createElement('input');
						el20.type 	= 'text';
						el20.name 	= 'comment' + iteration;
						el20.id 	= 'comment' + iteration;
						cell20.appendChild(el20);
					}(iteration));
				}
				document.regForm.tablelength.value=i;
				
			}
			function timePickerCss(){
				$("#timepicker").addClass("timePickerCss");

			}
			
			function mDynCalendar(iteration) {
				$('#notifiedDate'+iteration).datepicker({
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
				});
			}
			
			$(document).ready(function() {
				$("#regForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
				
				<%	int plural=0;
					if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status");   	%>
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Birth Registration', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
				<%	}
					if(request.getAttribute("birthBean")!=null){
						bean =(BirthRegistrationTbl)request.getAttribute("birthBean");
						if(bean!=null){
							if(bean.getPatientDetailsTbl()!=null){  %>
								document.getElementById("patientId").value	 =	'<%=bean.getPatientDetailsTbl().getPatientId()%>';
				<%			}if(bean.getBirthRegistrationId()!=null){ %>
								document.getElementById("birthRegistrationId").value	 	 =	'<%=bean.getBirthRegistrationId()%>';
				<%			}if(bean.getEpisodeDetailsTbl()!=null){	%>
								document.getElementById("episodeId").value	 =	'<%=bean.getEpisodeDetailsTbl().getEpisodeId()%>';
				<%			}if(bean.getPlurality()!=null){		  %>
								document.getElementById("plurality").value	 =	'<%=bean.getPlurality()%>';
				<%				if(request.getAttribute("buttonText")!=null && request.getAttribute("buttonText")=="update"){
									int k=1;%>
									maternalData('Single');
									document.getElementById("recordno<%=k%>").value="<%=bean.getRecordNo()%>";
								<%	if(bean.getIsStillBirth()!=null && bean.getIsStillBirth()==0){//live birth%>
										document.getElementById("stillBirth<%=k%>").value="Live Birth";//document.getElementById("genderId<%=k%>").value="<%=bean.getMasterGenderTbl().getGenderId()%>";
										document.getElementById("gender<%=k%>").value="<%=bean.getMasterGenderTbl().getGenderDesc()%>";
										<%	if(bean.getDateOfBirth()!=null){%>
										//alert('<%=bean.getDateOfBirth()%>');
										document.getElementById("dateOfBirth<%=k%>").value="<%=sdf.format(bean.getDateOfBirth())%>";
										<%}%>
										
										//document.getElementById("timeOfBirth<%=k%>").value="<%=bean.getTimeOfBirth()%>";
										document.getElementById("motherName<%=k%>").value="<%=bean.getPatientDetailsTbl().getFirstName()+" "+ bean.getPatientDetailsTbl().getLastName()%>";
										$("select[name='reasonForEstimation<%=k%>'] option[value='<%=bean.getReasonEstimation()%>']").attr("selected", true);
									<%	if(bean.getIsTransferDetails()!=null && bean.getIsTransferDetails()==1){%>
											$("select[name='transfer<%=k%>'] option[value='Yes']").attr("selected", true);	
									<%	}else{%>
											$("select[name='transfer<%=k%>'] option[value='No']").attr("selected", true);	
									<%	}
										if(bean.getIsResidenceAddress()!=null && bean.getIsResidenceAddress()==1){%>
											document.getElementById("residence<%=k%>").checked=true;
									<%	}
										if(bean.getIsReligion()!=null && bean.getIsReligion()==1){%>
											document.getElementById("religion<%=k%>").checked=true;
									<%	}
										if(bean.getIsContactDetails()!=null && bean.getIsContactDetails()==1){%>
											document.getElementById("contact<%=k%>").checked=true;
									<%	}%>
											document.getElementById("timeOfBirth<%=k%>").value="<%=new SimpleDateFormat("HH:mm:ss").format(bean.getTimeOfBirth())%>";
								<%	}else{	%>
document.getElementById("gender<%=k%>").value="<%=bean.getMasterGenderTbl().getGenderDesc()%>";
										document.getElementById("stillBirth<%=k%>").value="Still Birth";
										<%	if(bean.getDateBirthDeath()!=null){%>
										document.getElementById("dateOfDeath<%=k%>").value="<%=sdf.format(bean.getDateBirthDeath())%>";
										<%}%>
										<%	if(bean.getTimeBirthDeath()!=null){%>
										
										document.getElementById("timeOfDeath<%=k%>").value="<%=(bean.getTimeBirthDeath())%>";
										<%}%>
										$("select[name='reasonForEstimationDeath<%=k%>'] option[value='<%=bean.getReasonEstimationDeath()%>']").attr("selected", true);
										<%	if(bean.getMasterDeathPlaceTbl()!=null){%>
										$("select[name='placeOfDeath<%=k%>'] option[value='<%=bean.getMasterDeathPlaceTbl().getDeathPlaceId()%>']").attr("selected", true);
										<%}%>
										<%	if(bean.getMasterNotifiedTbl()!=null){%>
										$("select[name='notifiedBy<%=k%>'] option[value='<%=bean.getMasterNotifiedTbl().getNotifiedId()%>']").attr("selected", true);
										<%}%>
									<%	if(bean.getNotifiedDate()!=null){%>
											document.getElementById("notifiedDate<%=k%>").value="<%=sdf.format(bean.getNotifiedDate())%>";
									<%	}%>
									<%	if(bean.getNotifiedTime()!=null){%>
											document.getElementById("notifiedTime<%=k%>").value="<%=bean.getNotifiedTime()%>";
									<%	}%>		
										document.getElementById("motherName<%=k%>").value="<%=bean.getPatientDetailsTbl().getFirstName()+" "+ bean.getPatientDetailsTbl().getLastName()%>";
								<%	}	%>
								<%	if(bean.getIsEstimation()!=null && bean.getIsEstimation()==1){%>
										$("select[name='estimation<%=k%>'] option[value='Yes']").attr("selected", true);	
								<%	}else{%>
										$("select[name='estimation<%=k%>'] option[value='No']").attr("selected", true);	
								<%	}%>
									document.getElementById("delivery<%=k%>").value="<%=bean.getMasterDeliveryMethodTbl().getDeliveryMethodDesc()%>";
									document.getElementById("babyWeight<%=k%>").value="<%=bean.getBabyWeight()%>";
									<%	if(bean.getComments()!=null){%>
									document.getElementById("comment<%=k%>").value="<%=bean.getComments().replaceAll("[^a-zA-Z]+","")%>";
									<%}%>
									disablefields(<%=k%>);
				<%				}else{%>
									maternalData('<%=bean.getPlurality()%>');
				<%					ArrayList list	=	util.getBirthRegistrationDetails(bean.getPlurality(),bean.getPatientDetailsTbl().getPatientId(),bean.getEpisodeDetailsTbl().getEpisodeId());
				
									if(list!=null && !list.equals("")){
									Iterator it	=	list.iterator();
									int k=1;
									while(it.hasNext()){
										Stage2FoetusDetailsTbl	vo	=	(Stage2FoetusDetailsTbl)it.next();
									%>
										document.getElementById("recordno<%=k%>").value="<%=vo.getRecordNo()%>";
										document.getElementById("stillBirth<%=k%>").value="<%=vo.getOutcomeOfPregnancy()%>";
									<%	if(vo.getOutcomeOfPregnancy().equalsIgnoreCase("Live Birth") || vo.getOutcomeOfPregnancy().equalsIgnoreCase("Still Birth")){%>

											document.getElementById("genderId<%=k%>").value="<%=vo.getMasterGenderTbl().getGenderId()%>";
											document.getElementById("gender<%=k%>").value="<%=vo.getMasterGenderTbl().getGenderDesc()%>";
											<%	if(vo.getDateOfBirth()!=null){%>
											document.getElementById("dateOfBirth<%=k%>").value="<%=sdf.format(vo.getDateOfBirth())%>";
											<%}%>
											<%	if(vo.getDateOfBirth()!=null){%>
											document.getElementById("dateOfDeath<%=k%>").value="<%=sdf.format(vo.getDateOfBirth())%>";
											<%}%>
									<%		
											int hours=vo.getBHours();
											String hoursS="";
											if(hours<10){
												hoursS="0"+vo.getBHours();
											}else{
												hoursS=vo.getBHours().toString();
											}
											int min=vo.getBMin();
											String minS="";
											if(min<10){
												minS="0"+vo.getBMin();
											}else{
												minS=vo.getBMin().toString();
											}
											int sec=vo.getBSec();
											String secS="";
											if(sec<10){
												secS="0"+vo.getBSec();
											}else{
												secS=vo.getBSec().toString();
											}
											String time=hoursS+":"+minS+":"+secS;				
											%>
											document.getElementById("timeOfBirth<%=k%>").value="<%=time%>";
											document.getElementById("timeOfDeath<%=k%>").value="<%=time%>";
											document.getElementById("motherName<%=k%>").value="<%=bean.getPatientDetailsTbl().getFirstName()+" "+ bean.getPatientDetailsTbl().getLastName()%>";
									<%	}else{	%>

									<%	if(vo.getDateOfBirth()!=null){%>
											document.getElementById("dateOfDeath<%=k%>").value="<%=sdf.format(vo.getDateOfBirth())%>";
											<%}%>
									<%		String time=vo.getBHours()+":"+vo.getBMin()+":"+vo.getBSec();				%>
											document.getElementById("timeOfDeath<%=k%>").value="<%=time%>";
									<%	}	%>	
										document.getElementById("delivery<%=k%>").value="<%=vo.getDeliveryDesc()%>";
										document.getElementById("deliveryId<%=k%>").value="<%=vo.getDeliveryId()%>";									
										disablefields(<%=k%>);
					<%					k++;
									}
								  }
								}
							}	
							String plurarity="";
							if(bean.getPlurality()!=null){
								plurarity = bean.getPlurality().toString();
								if(!plurarity.equals("0") && !plurarity.equals("")){
									if(plurarity.equalsIgnoreCase("Single"))
										plural=1;
									if(plurarity.equalsIgnoreCase("Twin"))
											  plural=2;
									if(plurarity.equalsIgnoreCase("Triplets"))
											  plural=3;				    
									if(plurarity.equalsIgnoreCase("Quintuplets"))
											  plural=4;	 
									if(plurarity.equalsIgnoreCase("Pentuplets"))
											  plural=5;
									if(plurarity.equalsIgnoreCase("Sextuplets"))
											  plural=6;
									if(plurarity.equalsIgnoreCase("Septuplets"))
											  plural=7;
									if(plurarity.equalsIgnoreCase("Octuplets"))
											  plural=8;			  			  			  				  			  			  			  
								}
							}
							
						}
					}  %>
					
					
			});
			
			function disablefields(iteration) {
				if(document.getElementById("stillBirth"+iteration).value=='Live Birth'){
					document.getElementById("gender"+iteration).style.display="table";
					document.getElementById("genderId"+iteration).style.display="table";
					document.getElementById("motherName"+iteration).style.display="table";
					document.getElementById("dateOfBirth"+iteration).style.display="table";
					document.getElementById("timeOfBirth"+iteration).style.display="table";
					document.getElementById("reasonForEstimation"+iteration).style.display="table";
					document.getElementById("residence"+iteration).style.display="table";
					document.getElementById("religion"+iteration).style.display="table";
					document.getElementById("contact"+iteration).style.display="table";
					document.getElementById("transfer"+iteration).style.display="table";
					document.getElementById("dateOfDeath"+iteration).style.display="none";
					document.getElementById("timeOfDeath"+iteration).style.display="none";
					document.getElementById("placeOfDeath"+iteration).style.display="none";
					document.getElementById("reasonForEstimationDeath"+iteration).style.display="none";
					document.getElementById("notifiedBy"+iteration).style.display="none";
					document.getElementById("notifiedDate"+iteration).style.display="none";
					document.getElementById("notifiedTime"+iteration).style.display="none";
					document.getElementById("timeImg"+iteration).style.display="none";
				} else {//Still Birth
					document.getElementById("residence"+iteration).style.display="none";
					document.getElementById("religion"+iteration).style.display="none";
					document.getElementById("contact"+iteration).style.display="none";
					document.getElementById("transfer"+iteration).style.display="none";
					document.getElementById("gender"+iteration).style.display="table";
					document.getElementById("genderId"+iteration).style.display="table";
					document.getElementById("motherName"+iteration).style.display="table";
					document.getElementById("dateOfBirth"+iteration).style.display="none";
					document.getElementById("timeOfBirth"+iteration).style.display="none";
					document.getElementById("reasonForEstimation"+iteration).style.display="none";
					document.getElementById("reasonForEstimationDeath"+iteration).style.display="table";
					document.getElementById("dateOfDeath"+iteration).style.display="table";
					document.getElementById("timeOfDeath"+iteration).style.display="table";
					document.getElementById("placeOfDeath"+iteration).style.display="table";
					document.getElementById("notifiedBy"+iteration).style.display="table";
					document.getElementById("notifiedDate"+iteration).style.display="table";
					document.getElementById("notifiedTime"+iteration).style.display="table";
					document.getElementById("timeImg"+iteration).style.display="table";
				}
			}
			function refreshData(){
					location.reload();
							}
		</script>	
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Birth Registration</h3>    
				</div>
				<form name="regForm" id="regForm" action="birthRegistration1.do" method="post">
					<table id="prno">
						<tr align="left">
							<th height="27" colspan="2" align="left"></th>
						</tr>  
						<tr>
							<td width="50%" align="right">Patient ID<span class="mandatory"> *</span></td>
							<td>
								<input type="text"  id="patientId" name="patientId"  size="15" maxlength="15" class="input_field_medium validate[required]" readOnly="readOnly"/>
									<a href="javascript:PopupCenter('patientFemaleIPDSFS.jsp','111',835,650,'search'); ">
											<img border="0" src="images/icon_sfs.gif" class="icon">
									</a>
								<input name="fetch" type="submit" id="fetch" value="Fetch details..." onclick="set('fetch');return removeValidations()"/>
							</td>
							<input type="hidden" name="dispatch" id="dispatch"/>
							<input type="hidden" name="birthRegistrationId" id="birthRegistrationId"/>
						</tr>  
						<tr>
							<td width="50%" align="right">Episode ID<span class="mandatory">*</span></td>
							<td>
								<input type="text" id="episodeId" size="15" maxlength="15"  name="episodeId" class="input_field_medium validate[required]" readOnly />
								<input type="hidden" name="birthID" id="birthID">
							</td>
						</tr> 
						<tr>
							<td width="50%" align="right">Plurality<span class="mandatory">*</span></td>
							<td><input type="text" id="plurality" size="15" maxlength="15"  name="plurality" class="input_field_medium validate[required]" readOnly /></td>
						</tr>
					</table>	
					<table width ="100%" id="mainTable">
						 <thead>
							<tr  class="hder">
								<th>Record No.</th>
								<th>Still Birth</th>
								<th>Mother Name</th>
								<th>Gender</th>
								<th>Delivery Method</th>
								<th>Baby Weight(Kgs)</th>
								<th>Date of Birth</th>
								<th>Time of Birth</th>
								<th>Date of Death</th>
								<th>Time of Death</th>
								<th>Estimation</th>
								<th>Reason For Estimation</th>
								<th>Reason for Death Estimation</th>
								<th>Place Of Death</th>
								<th>Residential Address</th>
								<th>Religion</th>
								<th>Contact Details</th>
								<th>Transfer Details</th>
								<th>Notified By</th>
								<th>Notified Date</th>
								<th>Notified Time</th>
								<th>Comments</th>
							</tr>
						</thead>
						<input name="tablelength" id="tablelength" type="hidden" value="" />
					</table>
					<table width="100%">
						<tr>
							<th class="tblFooters" align="right" colSpan="5">
				<%			if(request.getAttribute("buttonText")!=null && request.getAttribute("buttonText").equals("update")){ %>
								<!--<input name="update" type="submit" value="Update" id="update" onclick="set('update');"/>
								<input type="button" value="View History" onClick="viewHistory()">&nbsp;&nbsp;&nbsp; -->
				<%			}else {	%>
								<input name="save" type="Submit" id="save" value="Save" onclick="set('save');"/>
				<%			}  %>
							<input name="reset" type="button" value="Reset" onclick="refreshData();"/>
							<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							&nbsp;</th>
						</tr>
					</table>
				</form>
			</div>
	    </div>
	</body>
	
</html>
