<%@page import="java.util.Date"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="com.cgsl.neura.bean.AncNoteItemTbl" %>
<%@ page import="java.text.DecimalFormat"%>
<% DecimalFormat df     	= 	new DecimalFormat("#0.00");%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%Utility util = Utility.getInstance();%>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<jsp:useBean id="anit" class="com.cgsl.neura.bean.AncNoteItemTbl" scope="page" />
<html>
	<head>
		<style>
			@page  
		{ 
			size: auto;   /* auto is the initial value */ 

			/* this affects the margin in the printer settings */ 
			margin: 25mm 10mm 15mm 10mm;
		} 
		#wrapper1 {
			background-color: #fff;
			border: 2px solid #ffffff;
			border-radius: 10px;
			box-shadow: 0 0 3px #aaaaaa;
			height: auto;
			min-height:100%;
			width: 130%;
		}
		TD{font-family: Tahoma; font-size: 13px;}
		tr.spaceUnder td {
			padding-top: 5px;
		}
		tr.spaceUnderHdr td {
			padding-top: 8px;
		}
		.readOnly{
	/* pointer-events: none ;
    border: 0!important;
    box-shadow: none!important; */
}
.notEditable{
	pointer-events: none ;
    /* border: 0!important;
    box-shadow: none!important */;
}
.diettable{
    width: 100%;
}

    .diettable, .diettable th, .diettable td {
  border: 1px solid black;
  border-collapse: collapse;
  text-align: center;
}
.dropsTab{
    width: auto!important;
    margin-bottom: 20px;
}
.dropsTab, .dropsTab th, .dropsTab td {
  border: 0px solid black;
  border-collapse: collapse;
  text-align: left !important;
}
.noBorderBottom{
    border-bottom: 0;
}
.noBorderInTr td{
	 border: 0;
}
.srNo, .srNoTd{
min-width:5px !important;
width:20px!important;
max-width:35px !important;
}
.ancBanTab tr td:nth-child(1n), .ancBanTab tr td:nth-child(4n), .ancBanTab tr td:nth-child(7n){
width:90px !important;
}
.ancBanTab tr td:nth-child(2n), .ancBanTab tr td:nth-child(5n),.ancBanTab tr td:nth-child(8n){
width:10px!important;
}
.ancBanTab tr td:nth-child(3n), .ancBanTab tr td:nth-child(6n),.ancBanTab tr td:nth-child(9n){
width:unset!important;
}
.ancBanTab tr td:nth-child(4n){
width:90px !important;
}.pointerEvents{
			pointer-events:none !important;
			}
		</style>
			<link type="text/css" rel="stylesheet" href="css/generic.css"/>
		<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
		<link type="text/css" rel="stylesheet" href="css/style.css"/>
		<link rel="stylesheet" type="text/css" href="css/jquery-ui.css">
		<link type="text/css" rel="stylesheet" href="css/template.css"/>	
		<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
		<script type="text/javascript" src="js/jquery-1.6.min.js" ></script>
		<script src="js/jquery2.min.js"></script>
		<script src="autocompleteManager/jquery-1.8.3.js"></script>
		<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.blockUI.js"></script>
		<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
			<script src="js/jquery.validationEngine.js"></script>
		
	<script language="javaScript" type="text/javascript" src="js/clinicalRecordLoadScript.js"></script>
	
	<script src="autocompleteManager/jquery-ui.js"></script>
	<script src="js/jquery.ui.timepicker.js"></script>
	<script type="text/javascript" src="grid/scripts/jquery.dataTables.min.js"></script>
	<script type="text/javascript" src="grid/scripts/jquery.dataTables.editable.js"></script>
	<script type="text/javascript" src="grid/scripts/jquery.jeditable.js" type="text/javascript">

	</script>
	
		<script>
		
			 <%	String patId=request.getParameter("patientId");
				String epdId=request.getParameter("episodeId");
				int selectedLoc=0;
			String loc="";
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
										  if(user!=null){
											  selectedLoc	=	user.getMasterLocationTbl().getLocationId();
											 loc=util.getLocationNameFromLocationId(selectedLoc);
											 
										  }
				
			 %>
			 $(document).ready(function () {
				document.getElementById('patientIdPP').innerHTML = '<%=request.getParameter("patientId")%>';
				document.getElementById('episodeId').innerHTML = '<%=request.getParameter("episodeId")%>';
				document.getElementById('patientName').innerHTML = window.opener.document.getElementById('patName').innerHTML;
				document.getElementById('age').innerHTML = window.opener.document.getElementById('years').innerHTML;
				document.getElementById('gender').innerHTML = window.opener.document.getElementById('gender').innerHTML;
				document.getElementById('attndDoc').innerHTML = window.opener.document.getElementById('doctor').innerHTML;
				document.getElementById('attndDocDept').innerHTML = window.opener.document.getElementById('speciality').innerHTML;
				document.getElementById('epdType').value = window.opener.document.getElementById('episodeType').value;
				/* var epType	=	window.opener.document.getElementById('episodeType').value;
				if(epType=='opd' || epType=='hlck' || epType=='proc'){
					document.getElementById('admsnDateTilte').innerHTML =	'Date Of Visit';
					document.getElementById('dischargeDateTilte').style.display = 'none';
					document.getElementById('dischargeDateColaon').style.display = 'none';
					document.getElementById('admsnDate').innerHTML = window.opener.document.getElementById('admissionDateTime').value;
					document.getElementById('dischargeDate').innerHTML = window.opener.document.getElementById('dischargeDateTime').value;
				}else{
					document.getElementById('admsnDateTilte').innerHTML =	'Admission Date';
					document.getElementById('admsnDate').innerHTML = window.opener.document.getElementById('admissionDateTime').value;
					document.getElementById('dischargeDate').innerHTML = window.opener.document.getElementById('dischargeDateTime').value;
				} */
			getPhysiotherapyWhileLoad();
				//addFileRows();
				
				 $('#lmpDate').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
					
				});
				$('#edDate').datepicker({ 
					minDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
					
				});
				$('#tt1').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
					
				});
				$('#tt2').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
					
				});
				//document.getElementById('ancNoteTbl').style.display="table";
						//document.getElementById('print').style.display="inline-block";
				$("#AncNoteForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
			});
			
			function savePage(){
				$('.addPointerEvents').addClass('pointerEvents');
				   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
		 	    }, 3000);
				//alert("=========document======="+document.getElementById('ancNoteHeadId').value);
				var flag = $("#AncNoteForm").validationEngine('validate');
				if(flag){
					var patId=document.getElementById('patientID').value;
					var epdId=document.getElementById('episodeID').value;
					var ancNoteHeadId=document.getElementById('ancNoteHeadId').value;
					 var jqxhr = $.post("clinicalPhysiotherapyAction.do?dispatch=saveAncNote&patientId="+patId+"&episodeId="+epdId+"&ancNoteHeadId="+ancNoteHeadId, $( "#AncNoteForm" ).serialize(),{type: "data",success: function (data) {	}	})
						.done(function(responseText) {
							//alert(responseText);
							jQuery.blockUI({ 
								theme:     true, 
								title:    'Antenatal Care Note', 
								message:  responseText, 
								timeout:   3000 
							});
							//alert("hii");
						getPhysiotherapyWhileLoad();
							//$('#preview').show();
							//document.getElementById('preview').style.display='table';
						});
				}
				
			}
			function signOffPage(){
			var patId=document.getElementById('patientID').value;
				var epdId=document.getElementById('episodeID').value;
					document.getElementById('record').style.display='none';
					document.getElementById('signOffBtn').style.display='none';
					var patId=document.getElementById('patientID').value;
					var ancNoteHeadId=document.getElementById('ancNoteHeadId').value;
					var jqxhr = $.post("clinicalPhysiotherapyAction.do?dispatch=signOffForAncNote&patientId="+patId+"&episodeId="+epdId+"&signOff=yes&ancNoteHeadId="+ancNoteHeadId, $( "#AncNoteForm" ).serialize(),{type: "data",success: function (data) {	}	})
						.done(function(responseText) { 
							$('#AncNoteForm')[0].reset();
						//	getPhysiotherapyWhileLoad();
							alert("Antenatal Care Note Saved successfully");
							disableAllFields();
							$('#preview').show();
						}) 
				
			}
			function getPhysiotherapyWhileLoad(){
				var patId=document.getElementById('patientID').value;
				var epdId=document.getElementById('episodeID').value;
				//alert("=="+document.getElementById('pregnancy').value);
				var preg=document.getElementById('pregnancy').value;
			//	alert("=preg="+preg);
				if(document.getElementById('fileTableLength').value>0){
					$("#fileTable tr").remove();
					document.getElementById("fileTableLength").value=0;
				}
				/* var jqxhr = $.post("ajaxAction.do?dispatch=getEpiStatus", {type: "data", episodeId:epdId,success: function (data){} })
								.done(function(responseText) { 
								//	alert("=responseText==="+responseText);
									document.getElementById("status").value=responseText;
								//	alert("=status==="+document.getElementById("status").value);
								});	 */
				$.ajax({
					type: "GET",
					url: "clinicalPhysiotherapyAction.do?dispatch=getAncNote&episodeId="+epdId+"&patientId="+patId+"&preg="+preg,
					dataType:"json",
					success: function(data){
						console.log(JSON.stringify(data));
						if(data.physiotherapyNote.length){
							var j=1;
							$.each(data.physiotherapyNote, function(i,data){
								//
						addFileRows(data);
								
								document.getElementById('ancNoteHeadId').value=data.ancNoteHeadId;
								$('#lmpDate').val(data.lmpDate);
								$('#tt1').val(data.tt1);
								$('#tt2').val(data.tt2);
								$('#obstHistory').val(data.obstHistory);
							   // alert(data.pregnancy);
								if(data.pregnancy!=null && data.pregnancy!="" && data.pregnancy=="1"){//alert("=1=");
							    $("#pregnancy option[value='"+data.pregnancy+"']").attr("selected","selected");
								}else if(data.pregnancy=="2"){//alert("=11=");
									 $("#pregnancy option[value='"+data.pregnancy+"']").attr("selected","selected");
									 $("#pregnancy option[value='1']").attr("disabled","disabled");
								}else if(data.pregnancy=="3"){//alert("=11=");
									 $("#pregnancy option[value='"+data.pregnancy+"']").attr("selected","selected");
									 $("#pregnancy option[value!='"+data.pregnancy+"']").attr("disabled","disabled");
								}
								//document.getElementById('lmpDate').value=data.lmpDate;
								document.getElementById('edDate').value=data.edDate;
								//document.getElementById('obstHistory').value=data.obstHistory;
								//alert(data.ancNoteItemId);
									if(data.signOff=="1"){
										//disableAllFields();
										$('#record').show();
										$('#signOffBtn').show();
										$('#add').hide();
										$('#preview').show();
										$(".readOnly").addClass('notEditable');
									}
								//} */
							});
							
						}else{
						   addFileRows('');
						}
					}
				});
				
			}
			
			function openPrintPage(){
			var patId=document.getElementById('patientID').value;
			var epdId=document.getElementById('episodeID').value;
			var jqxhr = $.post("clinicalAncNoteAction.do?dispatch=printBill&patientId="+patId+"&episodeId="+epdId, $( "#AncNoteForm" ).serialize(),{type: "data",success: function (data) {}	})
						.done(function(responseText) { 
							 console.log(responseText);
							printFilePdfNote4(responseText);
						})
			
					}
					function printFilePdfNote4(printName){
			window.open("Prints/"+printName+".pdf","Report1","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
		}
				
				/* window.open('physiotherapyNotePrint.jsp?','','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	 */
			jQuery(document).bind("keyup keydown", function(e){
				if(e.ctrlKey && e.keyCode == 80){
					$('#preview').hide();
				}
			});
			function dynCalendar(num) {
				$('#ancDate'+num).datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
					yearRange: "-100:+0",
					onClose: function(dateText, inst) {
						$(this).focus();
					}
			   });
			}
			function addFileRows(dataVal) {
			//	alert('<%=epdId%>');
				
				/* if(document.getElementById("status").value!="" && document.getElementById("status").value!="" && document.getElementById("status").value!="open"){
					$('#lmpDate').datepicker("destroy");	
					$('#edDate').datepicker("destroy");	
				} */	
				 var mlastRow	=	document.getElementById('fileTable').rows.length;
				var tbl 		= 	document.getElementById('fileTable');
				var lastRow 	= 	tbl.rows.length;
				var iteration 	= 	lastRow-1;
				var row 		= 	tbl.insertRow(lastRow);
				if(lastRow ==0)
					$(row).addClass('hder');
				if(mlastRow==0) {
					var cell0 = row.insertCell(0);
					cell0.style.width='30px';
					var textNode = document.createTextNode('S.No.');
					cell0.appendChild(textNode);
					
					var cell1 = row.insertCell(1);
					cell1.style.width='10px';
					var textNode = document.createTextNode('Date');
					cell1.appendChild(textNode);
					
					var cell2 = row.insertCell(2);
					cell2.style.width='100px';
					var textNode = document.createTextNode('Wt (in Kgs)');
					cell2.appendChild(textNode);
					
					var cell3 = row.insertCell(3);
					cell3.style.width='100px';
					var textNode = document.createTextNode('BP (mm Hg)');
					cell3.appendChild(textNode);
					
					var cell4 = row.insertCell(4);
					cell4.style.width='100px';
					var textNode = document.createTextNode('Pallor (HB)');
					cell4.appendChild(textNode);
					
					var cell5 = row.insertCell(5);
					cell5.style.width='100px';
					var textNode = document.createTextNode('Gestational Age in Wks');
					cell5.appendChild(textNode);
					
					var cell6 = row.insertCell(6);
					cell6.style.width='130px';
					var textNode = document.createTextNode('USG');
					cell6.appendChild(textNode);
					
					var cell7 = row.insertCell(7);
					cell7.style.width='200px';
					var textNode = document.createTextNode('Clinically');
					cell7.appendChild(textNode);
					
					var cell8 = row.insertCell(8);
					cell8.style.width='200px';
					var textNode = document.createTextNode('FHS');
					cell8.appendChild(textNode);
					
					var cell9 = row.insertCell(9);
					cell9.style.width='200px';
					var textNode = document.createTextNode('PP');
					cell9.appendChild(textNode);
					
					var cell10 = row.insertCell(10);
					cell10.style.width='200px';
					var textNode = document.createTextNode('FM');
					cell10.appendChild(textNode);
					
					var cell11 = row.insertCell(11);
					cell11.style.width='200px';
					var textNode = document.createTextNode('ADV');
					cell11.appendChild(textNode);
					
					var cell12 = row.insertCell(12);
					var textNode = document.createTextNode('Delete');
					cell12.style.display='none';
					cell12.appendChild(textNode);
					
					var iteration = 0;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('fileTableLength').value=iteration+1;
				if(mlastRow>=0) {
					var cell0 = row.insertCell(0);
					var el0=document.createElement("div");
					el0.style.width='10px';
					el0.id="sno"+iteration;
					el0.name="sno"+iteration;
					var textNode = document.createTextNode(iteration+1);
					el0.appendChild(textNode);
					cell0.appendChild(el0);
					
					var cell1 = row.insertCell(1);
					var el2 = document.createElement('input');
					el2.style.width='75px';
					el2.type = 'text';
					el2.name = 'ancDate' + iteration;
					el2.id = 'ancDate' + iteration;
					el2.readOnly = true;
					if(dataVal.ancDate!="null" && dataVal.ancDate!= "undefined" && dataVal.ancDate!=undefined ){
						el2.setAttribute('class','input_field_medium validate[optional]');
						el2.value=dataVal.ancDate;
					}else{
						el2.value= $.datepicker.formatDate("dd/mm/yy", new Date());
					}
					if(dataVal!= "" && dataVal.episodeId=='<%=epdId%>'){
					}else if(dataVal==""){
					}else{
						$('#ancDate'+iteration).datepicker("destroy");	
					}
					cell1.appendChild(el2);
					
					var cell2 = row.insertCell(2);
					var el3 = document.createElement('input');
					el3.style.width='50px';
					el3.type = 'text';
					el3.name = 'ancWt' + iteration;
					el3.id = 'ancWt' + iteration;
					el3.setAttribute('class','input_field_medium custom[integer]');
					if(dataVal.ancWt != '' && dataVal.ancWt != undefined){
						el3.value=dataVal.ancWt;
					}else {
							el3.value='';
					}
					if(dataVal!= "" && dataVal.episodeId=='<%=epdId%>'){
						el3.readOnly=false;
					}else if(dataVal==""){
						el3.readOnly=false;
					}else{
						el3.readOnly=true;
					}
					cell2.appendChild(el3);
				
					var cell3 = row.insertCell(3);
					var el4 = document.createElement('input');
					el4.style.width='70px';
					el4.type = 'text';
					el4.name = 'ancBp' + iteration;
					el4.id = 'ancBp' + iteration;
					if(dataVal.ancBp != '' && dataVal.ancBp != undefined){
						el4.value=dataVal.ancBp;
					}else {
							el4.value='';
					}
					if(dataVal!= "" && dataVal.episodeId=='<%=epdId%>'){
						el4.readOnly=false;
					}else if(dataVal==""){
						el4.readOnly=false;
					}else{
						el4.readOnly=true;
					}
					cell3.appendChild(el4);
					
					var cell4 = row.insertCell(4);
					var el5 = document.createElement('input');
					el5.style.width='70px';
					el5.type = 'text';
					el5.name = 'ancPallor' + iteration;
					el5.id = 'ancPallor' + iteration;
					if(dataVal.ancPallor != '' && dataVal.ancPallor != undefined){
						el5.value=dataVal.ancPallor;
					}else {
							el5.value='';
					}
					if(dataVal!= "" && dataVal.episodeId=='<%=epdId%>'){
						el5.readOnly=false;
					}else if(dataVal==""){
						el5.readOnly=false;
					}else{
						el5.readOnly=true;
					}
					cell4.appendChild(el5);
					
					var cell5 = row.insertCell(5);
					var el6 = document.createElement('input');
					el6.style.width='100px';
					el6.type = 'text';
					el6.name = 'gestationalAge' + iteration;
					el6.id = 'gestationalAge' + iteration;
					if(dataVal.gestationalAge != '' && dataVal.gestationalAge != undefined){
						el6.value=dataVal.gestationalAge;
					}else {
							el6.value='';
					}
					if(dataVal!= "" && dataVal.episodeId=='<%=epdId%>'){
						el6.readOnly=false;
					}else if(dataVal==""){
						el6.readOnly=false;
					}else{
						el6.readOnly=true;
					}
					cell5.appendChild(el6);
					
					var cell6 = row.insertCell(6);
					var el7 = document.createElement('input');
					el7.style.width='70px';
					el7.type = 'text';
					el7.name = 'usg' + iteration;
					el7.id = 'usg' + iteration;
					if(dataVal.usg != '' && dataVal.usg != undefined){
						el7.value=dataVal.usg;
					}else {
							el7.value='';
					}
					if(dataVal!= "" && dataVal.episodeId=='<%=epdId%>'){
						el7.readOnly=false;
					}else if(dataVal==""){
						el7.readOnly=false;
					}else{
						el7.readOnly=true;
					}
					cell6.appendChild(el7);
					
					var cell7 = row.insertCell(7);
					var el8 = document.createElement('textarea');
					el8.rows=5;
		            el8.columns=24;
					el8.name = 'clinically' + iteration;
					el8.id = 'clinically' + iteration;
					el8.setAttribute('class','input_field_medium validate[required]');
					if(dataVal.clinically != '' && dataVal.clinically != undefined){
						el8.value=dataVal.clinically;
					}else {
							el8.value='';
					}
					if(dataVal!= "" && dataVal.episodeId=='<%=epdId%>'){
						el8.readOnly=false;
					}else if(dataVal==""){
						el8.readOnly=false;
					}else{
						el8.readOnly=true;
					}
					cell7.appendChild(el8);
					
					var cell8 = row.insertCell(8);
					var el9 = document.createElement('input');
					el9.style.width='70px';
					el9.type = 'text';
					el9.name = 'fhs' + iteration;
					el9.id = 'fhs' + iteration;
					if(dataVal.fhs != '' && dataVal.fhs != undefined){
						el9.value=dataVal.fhs;
					}else {
							el9.value='';
					}
					if(dataVal!= "" && dataVal.episodeId=='<%=epdId%>'){
						el9.readOnly=false;
					}else if(dataVal==""){
						el9.readOnly=false;
					}else{
						el9.readOnly=true;
					}
					cell8.appendChild(el9);
					
					var cell9 = row.insertCell(9);
					var e20 = document.createElement('input');
					e20.style.width='70px';
					e20.type = 'text';
					e20.name = 'pp' + iteration;
					e20.id = 'pp' + iteration;
					if(dataVal.pp != '' && dataVal.pp != undefined){
						e20.value=dataVal.pp;
					}else {
							e20.value='';
					}
					if(dataVal!= "" && dataVal.episodeId=='<%=epdId%>'){
						e20.readOnly=false;
					}else if(dataVal==""){
						e20.readOnly=false;
					}else{
						e20.readOnly=true;
					}
					cell9.appendChild(e20);
					
					
					var cell10 = row.insertCell(10);
					var e21 = document.createElement('input');
					e21.style.width='70px';
					e21.type = 'text';
					e21.name = 'fm' + iteration;
					e21.id = 'fm' + iteration;
					if(dataVal.fm != '' && dataVal.fm != undefined){
						e21.value=dataVal.fm;
					}else {
							e21.value='';
					}
					if(dataVal!= "" && dataVal.episodeId=='<%=epdId%>'){
						e21.readOnly=false;
					}else if(dataVal==""){
						e21.readOnly=false;
					}else{
						e21.readOnly=true;
					}
					cell10.appendChild(e21);
					
					var cell11 = row.insertCell(11);
					var e22 = document.createElement('textarea');
					e22.rows=5;
		            e22.columns=24;
					e22.name = 'adv' + iteration;
					e22.id = 'adv' + iteration;
					if(dataVal.adv != '' && dataVal.adv != undefined){
						e22.value=dataVal.adv;
					}else {
							e22.value='';
					}	
                    if(dataVal!= "" && dataVal.episodeId=='<%=epdId%>'){
						e22.readOnly=false;
					}else if(dataVal==""){
						e22.readOnly=false;
					}else{
						e22.readOnly=true;
					}				
					cell11.appendChild(e22);
				
					var cell8 = row.insertCell(12);
					var e23 = document.createElement('img');
					e23.name = 'del' + iteration;
					e23.id = 'del' + iteration;
					e23.src="images/delete.png";
					if(dataVal!="null" && dataVal!='' && dataVal!=undefined){
					}else{
						e23.onclick = function(event){deleteRecordFromTable(iteration+1)};
					}
					cell8.appendChild(e23);
					
					var el71 = document.createElement('input') ;
					el71.type="hidden";
					el71.name = 'ancNoteItemId' + iteration;
					el71.id = 'ancNoteItemId' + iteration;
					if(dataVal.ancNoteItemId != '' && dataVal.ancNoteItemId != undefined){
						el71.value=dataVal.ancNoteItemId;
					}else {
							el71.value='';
					}
					cell8.appendChild(el71);
					var el72 = document.createElement('input') ;
					el72.type="hidden";
					el72.name = 'episodeVal' + iteration;
					el72.id = 'episodeVal' + iteration;
					if(dataVal.episodeId != '' && dataVal.episodeId != undefined){
						el72.value=dataVal.episodeId;
					}else {
						el72.value='<%=epdId%>';
					}
					cell8.appendChild(el72);
				}	
				dynCalendar(iteration);
				$("#saveForm").validationEngine();	
			}
		 function deleteRecordFromTable(index) {
				var ind=parseInt(index)-1;
				document.getElementById('del' + ind).onclick			=	"";
				$('<div></div>').appendTo('body')
					.html('<div><h6><br> Do you want to Delete?</h6></div>')
					.dialog({
						modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
						width: 'auto', resizable: false,
						buttons: {
							No: function () {
								$(this).dialog("close");
								document.getElementById('del' + ind).onclick			=	function(){deleteRecordFromTable(index)};
							},
							Yes: function () {
								var length  	= 	document.getElementById('fileTableLength').value;
								document.getElementById("fileTable").deleteRow(index);
								for(var i=index;i< length; i++) {
									(function(i) {
										var j	=	i-1;
										document.getElementById('ancDate' + i).id			=	'ancDate' + j;
										document.getElementById('ancDate' + j).name		    =	'ancDate' + j;
										document.getElementById('ancWt' + i).id				=	'ancWt' + j;
										document.getElementById('ancWt' + j).name			=	'ancWt' + j;
										document.getElementById('ancBp' + i).id				=	'ancBp' + j;
										document.getElementById('ancBp' + j).name			=	'ancBp' + j;
										document.getElementById('ancPallor' + i).id			=	'ancPallor' + j;
										document.getElementById('ancPallor' + j).name		=	'ancPallor' + j;
										document.getElementById('gestationalAge' + i).id	=	'gestationalAge' + j;
										document.getElementById('gestationalAge' + j).name  =	'gestationalAge' + j;
										document.getElementById('usg' + i).id	            =	'usg' + j;
										document.getElementById('usg' + j).name             =	'usg' + j;
										document.getElementById('clinically' + i).id	    =	'clinically' + j;
										document.getElementById('clinically' + j).name      =	'clinically' + j;
										document.getElementById('fhs' + i).id	            =	'fhs' + j;
										document.getElementById('fhs' + j).name             =	'fhs' + j;
										document.getElementById('pp' + i).id	            =	'pp' + j;
										document.getElementById('pp' + j).name              =	'pp' + j;
										document.getElementById('fm' + i).id	            =	'fm' + j;
										document.getElementById('fm' + j).name              =	'fm' + j;
										document.getElementById('adv' + i).id	            =	'adv' + j;
										document.getElementById('adv' + j).name             =	'adv' + j;
										document.getElementById('ancNoteItemId' + i).id	    =	'ancNoteItemId' + j;
										document.getElementById('ancNoteItemId' + j).name   =	'ancNoteItemId' + j;
										document.getElementById('episodeVal' + i).id	    =	'episodeVal' + j;
										document.getElementById('episodeVal' + j).name      =	'episodeVal' + j;
										document.getElementById('del' + i).id				=	'del' + j;
										document.getElementById('del' + j).name				=	'del' + j;
										document.getElementById('sno' + i).id				=	'sno' + j;
										document.getElementById('sno' + j).name				=	'sno' + j;
										document.getElementById('sno' + j).innerHTML 		=	j+1;
										document.getElementById('del' + j).onclick			=	function(){deleteRecordFromTable(j+1)};
										//reArangeId(j+1);
										dynCalendar(j+1);
									}(i));
								}
								document.getElementById('fileTableLength').value				=	length-1;
								if(document.getElementById('fileTableLength').value == 0) {
									document.getElementById("fileTable").deleteRow(0);
								}
								$(this).remove();
							}
						},
						close: function (event, ui) {
							$(this).remove();
							if(document.getElementById('fileTableLength').value != 0){
								document.getElementById('del' + ind).onclick			=	function(){deleteRecordFromTable(index)};
							}
						}
					});
			} 
			 
				
		</script>
		 <script >
      var myApp = new function () {
        this.printTable = function () {
            var tab = document.getElementById('ancNoteTbl');

            var style = "<style>";
            style = style + "body{margin:0 auto; width:98%; padding-top:10px;}.letterHead { width: 100%;height: 96.5%; position: relative;}";
            style = style + ".diettable{ width: 100%;}  .diettable, .diettable th, .diettable td { border: 1px solid black; border-collapse: collapse; text-align: center;}.dropsTab{ width: auto!important;margin-bottom: 20px;}.dropsTab, .dropsTab th, .dropsTab td { border: 0px solid black;  border-collapse: collapse;  text-align: left !important;}.noBorderBottom{border-bottom: 0;}.noBorderInTr td{ border: 0;}.srNo, .srNoTd{min-width:5px !important;width:20px!important;max-width:35px !important;} .fileTable tbody tr:last-child, .fileTable tr td:last-child{display:none};";

            style = style + ".clearBoth{clear: both;}.printByleft{float: left;}.printByRight{float: right;}";


            style = style + "</style>";
   
	
	
            var win = window.open('', '', 'height=900,width=1024');
            win.document.write(style);  
			
			  
            win.document.write(tab.outerHTML);
			
            win.document.close();
            win.print();
        }
    }
     function getPregnancy(){
		
		 if(document.getElementById("pregnancy").value=="2"){
			  document.getElementById('patientID').value='<%=patId%>';
			  document.getElementById('episodeID').value='<%=epdId%>';
			  document.getElementById('pregnancy').value="2";
			  document.getElementById('lmpDate').value="";
			  document.getElementById('edDate').value="";
			  document.getElementById('obstHistory').value="";
			  document.getElementById('tt1').value="";
			  document.getElementById('tt2').value="";
			  getPhysiotherapyWhileLoad();
			//  addFileRows('');
			
		 }
		  if(document.getElementById("pregnancy").value=="3"){
			  document.getElementById('patientID').value='<%=patId%>';
			  document.getElementById('episodeID').value='<%=epdId%>';
			  document.getElementById('pregnancy').value="3";
			  document.getElementById('lmpDate').value="";
			  document.getElementById('edDate').value="";
			  document.getElementById('obstHistory').value="";
			  document.getElementById('tt1').value="";
			  document.getElementById('tt2').value="";
			  getPhysiotherapyWhileLoad();
			//  addFileRows('');
			
		 }
		 if(document.getElementById("pregnancy").value=="1"){
			  document.getElementById('patientID').value='<%=patId%>';
			  document.getElementById('episodeID').value='<%=epdId%>';
			  document.getElementById('pregnancy').value="1";
			  document.getElementById('lmpDate').value="";
			  document.getElementById('edDate').value="";
			  document.getElementById('obstHistory').value="";
			  document.getElementById('tt1').value="";
			  document.getElementById('tt2').value="";
			  getPhysiotherapyWhileLoad();
			
		 }
	 }		
  function checkPregnancy(){
    if(document.getElementById("pregnancy").value==""){
		     jQuery.blockUI( { 
                 theme:     true, 
				 blockMsgClass: 'positionFixed',
				 title:    'ANC Note', 
				 message:  'Select Pregnancy Details First', 
				 timeout:   2000 
		     });	
	}
  }	  
    </script>
	</head>
	<body>
	  <div id="content">
		<div id="wrapper1">
			<form  name="AncNoteForm" id="AncNoteForm" method="POST">
				<table style="border:0px solid #000;" width="100%" id="ancNoteTbl" >
					<thead  align="left" style="display: table-header-group">
						<tr>
							<th width="100%" colspan="1">
								<table width="100%">
									<tr>
										<td width="100%"><div align="left" id="innerOpdDiv">
										<% if(selectedLoc==1001){%>
										<img  align="left" src="images/Print_logos/logoAndAddress.png" style="margin:5px  5px 0; width:100%;">
										<% }else if(selectedLoc==1004 || selectedLoc==1005){%>
										<img  align="left" src="images/pdf/OHC-Header.jpg" style="margin:5px  5px 0; width:100%;">
										<%}%></div></td>
									</tr>
									<tr><td><h3 align = 'center'><u>Antenatal Care Note</u></h3></td></tr>
								</table>
								<br><br>
								<!-- saisagar code start -->
								<table width="100%" class="ancBanTab">
									<tr>
									        <td ><b>Patient ID</b></td>
											<td >:</td>
											<td ><label id="patientIdPP">-</label></td>
											<td><b>LMP <span class="mandatory">*</span></b></td>
											<td >:</td>
											<td ><input type="text" id="lmpDate" name="lmpDate" style="" readOnly class="input_field_medium validate[required, custom[custdate],past[now]] text-input datepicker" value="" onClick="checkPregnancy();"/></td>
											<td ><b>Pregnancy <span class="mandatory">*</span></b></td>
											<td >:</td>
											<td><select id="pregnancy" name="pregnancy" class="input_field_mdropdown  validate[required]" onChange="getPregnancy();">            
															<option value="">Select</option>
															<option value="1">1</option>
															<option value="2">2</option>									
															<option value="3">3</option>												
											                </select>
											</td>
											</tr>
							<!--	</table>		
									<table width="100%">	-->							
											
											
									
									<tr >
									<td><b>Patient Name</b></td>
									<td >:</td>
									<td ><label id="patientName" name="patientName" style=""></label></td>
									
											<td><b>EDD <span class="mandatory">*</span></b></td>
											<td >:</td>
											<td ><input type="text" id="edDate" name="edDate" style="" readOnly class="input_field_medium validate[required, custom[custdate],future[now]] text-input datepicker" onClick="checkPregnancy();"/></td>
									        <td><b>TT1 </b></td>
											<td >:</td>
											<td><input type="text" id="tt1" name="tt1" style="" readOnly class="input_field_medium validate[optional, custom[custdate]] text-input datepicker" onClick="checkPregnancy();"/></td>
									</tr>
									
									<tr >
											
											<td ><b>Age / Gender</b></td>
											<td >:</td>
									<td><label id="age" name="age" style=""></label> / <label id="gender" name="gender" style=""></label></td>
											<td><b>OBST History <span class="mandatory">*</span></b></td>
											<td >:</td>
											<td><textarea id="obstHistory" name="obstHistory" style="text-transform:capitalize;" class="input_field_medium validate[required]" maxlength="4000" onClick="checkPregnancy();"></textarea></td>
											<td><b>TT2 </b></td>
											<td>:</td>
											<td><input type="text" id="tt2" name="tt2" style="" readOnly class="input_field_medium validate[optional, custom[custdate]] text-input datepicker" onClick="checkPregnancy();"/></td>
											
									</tr>
									</table>
									<table>
									<tr id="tfile">
					<td colspan="4">
						<table id="fileTable" class="fileTable" name="fileTable" width="100%" border="0">							
						</table>
						<input type="hidden" id="fileTableLength" name="fileTableLength" value="0"/>
					</td>
				</tr>
				<tr id="afile" >
					<td colspan="2" align="right">
						<input type="button" id="add" name="add" value="Add Row" onclick="addFileRows('')"/>
					</td>
				</tr>	
								</table>
								<!-- saisagar code end -->
								<table style="border:1px solid #000; font-size:13px margin-bottom:10px;display:none" width="100%" border="0" cellspacing="0" cellpadding="4" >
									<tr>
										<td width="19%" ><b>Patient ID</b></td>
										<td width="4%" >:</td>
										<td width="25%"><label id="patientIdPP">-</label></td>
										
										<td width="19%" ><b>Patient Name</b></td>
										<td width="4%" >:</td>
										<td><label id="patientName">-</label></td>
									</tr>
									<tr >	
										<td><b>Age/Gender</b></td>
										<td>:</td>
										<td><label id="age">-</label> / <label id="gender">-</label></td>
										
										<td><b>Visit ID</b></td>
										<td>:</td>
										<td><label id="episodeId">-</label></td>
									</tr>
									<tr >	
										<td><b>Speciality</b></td>
										<td>:</td>
										<td><label id="attndDocDept"></b></label></td>
										<!-- <td><b>Attending Doctor</b></td> -->
										<td><strong><label id="attendingDoctorLbl">Attending Doctor</label></strong></td>
										<td>:</td>
										<td><label id="attndDoc"></label></td>
									</tr>
									<tr >	
										<td><strong><label id="admsnDateTilte">Admission Date</label></strong></td>
										<td>:</td>
										<td><label id="admsnDate">-</label></td>
										<td><strong><label id="dischargeDateTilte">Discharge Date</label></strong></td>
										<td id="dischargeDateColaon" >:</td>
										<td><label id="dischargeDate"></label></td>
									</tr>
								</table>
								<table id="consultByTbl" style="border:2px solid #000; font-size:14px; margin-top:5px; margin-bottom:5px; display:none;" width="100%" border="0" cellspacing="0" cellpadding="2" >
									<tr>
										<td  width="19%"><b>Consult By</b></td>
										<td width="4%">:</td>
										<td><label id="consultBy"></b></label></td>
									</tr>
								</table>
							</th>
						</tr>
					</thead>
				</table>
				<br><br>
			 	
				<br><br>
			    	<table width="100%" border="0" cellspacing="0" cellpadding="0" style="font-size: 15px;">
						
						<tr> <td align="right" colSpan="2"><label id="geneBy" name="geneBy" /></td></tr>
						<tr>
							<td align="right" colSpan="2">
								<input type="button" id="record" name="record" value="Save" class="addPointerEvents" onClick="savePage()"/>
						<!--		<input type="button" id="signOffBtn" name="signOffBtn" value="Sign Off" onClick= "signOffPage()" />-->
								
<input type="button" id="preview" name="preview" value="Print" onClick="openPrintPage()" style="display"/>							
							</td>
						</tr>
						<tr>
							<input type="hidden" name="epdType" id="epdType"/>
							<input type="hidden" name="ancNoteHeadId" id="ancNoteHeadId"/>
							<input type="hidden" name="signOff" id="signOff" />
							<input type="hidden" name="patientID" id="patientID" value="<%=patId%>" />
							<input type="hidden" maxlength="10" name="episodeID" id="episodeID" value="<%=epdId%>" />
							<input type="hidden" name="generatedBy" id="generatedBy" />
							<input type="hidden" name="generatedDate1" id="generatedDate1" />
							<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />						
						</tr>
					</table>
				</form>
			</div>
		</div>
		<script src="http://malsup.github.io/jquery.blockUI.js"></script>
	</body>
</html>