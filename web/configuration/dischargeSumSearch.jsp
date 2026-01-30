<%@page import="org.apache.struts.Globals"%>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@page import="com.cgsl.neura.bean.MedicalDischargeDetailsTbl"%>
<%@page import="com.cgsl.neura.bean.EpisodeDetailsTbl"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@page import="com.cgsl.neura.bean.EpisodeServiceRenderedTbl"%>
<%@page import="com.cgsl.neura.bean.MultiSurAnestOtShedulingTbl"%>
<%@ page import="com.cgsl.neura.bean.EpisodeDetailsTbl"%>
<%@page import="com.cgsl.neura.finance.PaymentDAO"%>
<%@ page import="java.util.HashMap"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.*" %>
<%@ page import="com.cgsl.neura.bean.PaymentDetailsTbl" %>
<%@ page import="com.cgsl.neura.bean.BookBedTbl" %>
<%@ page import="java.text.DecimalFormat"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="com.cgsl.neura.bean.LabResultMcTbl"%>
<%@ page import="com.cgsl.neura.bean.MaterialGroupAmountVO" %>
<%@ page import="com.cgsl.neura.bean.DischargeSummaryNewTbl" %>
<%@ page import="com.cgsl.neura.bean.DischSummServListTbl" %>
<%@ page import="com.cgsl.neura.bean.DischSumNewMedicaTbl" %>
<%@ page import="com.cgsl.neura.bean.PatientDetailsTbl" %>
 
<% DecimalFormat df     	= 	new DecimalFormat("#0.00");%>
<%Utility util = Utility.getInstance();
ArrayList roleList = null;int userRoleId=0;
DischargeSummaryNewTbl 	dischargeBean=null;
String finalDiag="";
%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.EpisodeServiceRenderedTbl" scope="page" />
<jsp:useBean id="bean" class="com.cgsl.neura.bean.MedicalDischargeDetailsTbl" scope="page" />
	<head>
		<link type="text/css" rel="stylesheet" href="css/clinicalBeds.css"/>
		<link type="text/css" rel="stylesheet" href="css/style.css"/>
		<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
		<link type="text/css" rel="stylesheet" href="css/basic.css" media="screen"/>
		<link type="text/css" rel="stylesheet" href="css/generic.css" media="screen"/>
		<link rel="stylesheet" type="text/css" href="css/jquery-ui.css">
		<link type="text/css" rel="stylesheet" href="grid/media/dataTables/data_table.css"/>
		<link type="text/css" rel="stylesheet" href="grid/media/dataTables/data_table_jui.css"/>
		<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
		<link type="text/css" rel="stylesheet" href="css/template.css"/>
		<script src="autocompleteManager/cgslJquery.js"></script>    
		<script src="autocompleteManager/jquery-ui.js"></script>
		<script src="js/jquery.ui.timepicker.js"></script>
		<script type="text/javascript" src="grid/scripts/jquery.dataTables.min.js"></script>
		<script type="text/javascript" src="grid/scripts/jquery.dataTables.editable.js"></script>
		<script type="text/javascript" src="grid/scripts/jquery.jeditable.js" type="text/javascript"></script>
		<script type="text/javascript" src="webcam_files/jquery.js"></script>
		<script type="text/javascript" src="webcam_files/prettify.js"></script>
		<script src="webcam_files/default.js"></script>
		<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.blockUI.js"></script>
		<script type="text/javascript" src="js/jquery.session.js"></script>
		<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
		<script language ="JavaScript" SRC="js/timepicker.js"></script>
		<script language="javaScript" type="text/javascript" src="js/episodeajax.js"></script>
		<script language="javaScript" type="text/javascript" src="healthica-ABDM/js/wrapr.js"></script>
		<script language="javaScript" type="text/javascript" src="healthica-ABDM/js/helper.js"></script>
		<script language="javaScript" type="text/javascript" src="healthica-ABDM/js/system.js"></script>

				<style>
				.wrapperTable{
					background-color: #FFF; 
					background-image: url(images/cgsl_logo_watermark.jpg);
					background-repeat: no-repeat;
					background-position: center;
					}
					.textareaWidth{
					width:250px;
					}
				</style>
				<style>
				.amount1{
				padding-right:70px;
				}
				</style>
				<style>
                .pointerEvents{
                pointer-events:none !important;
                }
				.patientBanner {
					background: #ffbebb;
					height:auto;
				 background-repeat: repeat !important;
				}
				.patientbannerRight{
					background: #eac7c5;
					height:auto;
				}
				</style>
	<script>
	<%if(request.getAttribute("status")!=null){
				 String status =(String)request.getAttribute("status");%>	
					 $('<div></div>').appendTo('body')
						 .html('<div><h6><%=status%> <br></h6></div>')
						 .dialog({
						 modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
							 width: 'auto', resizable: false,
							 buttons: {
								 Close: function () {
									 window.close();
									 $(this).dialog("close");
									  window.opener.getInitiateDischargePatients();
								 }
							 },
							 close: function (event, ui) {
								 window.close();
								 $(this).remove();
								 window.opener.getInitiateDischargePatients();
							 }
						 });
						<% } %>
	
			var wind=""; 
			function printFile(newDisId){
				wind = window.open("Prints/DischargeSummary"+newDisId+".pdf","Report","toolbar=yes,scrollbars=yes,height=650, width=700,resizable=yes,top=10,left=10,menubar=yes");
				wind.window.focus();
			}
			function RecordUncheckedPharmacyData(val){
			//alert('Phr'+val);
			var jqxhr = $.post("ajaxAction.do?dispatch=searchExistedBed&serviceRenderedId="+val+"&patientId= ", {success: function (data){} })
					.done(function(responseText) { 
						
						});
			}
			function RecordUncheckedServiceData(val){
			//alert('Ser'+val);
			var jqxhr = $.post("ajaxAction.do?dispatch=searchExistedBed&serviceRenderedId="+val+"&patientId= ", {success: function (data){} })
					.done(function(responseText) { 
						
						});
			}
		$(function() {
			
			 <%   
				if(request.getAttribute("newDisId")!=null){
					String id = request.getAttribute("newDisId").toString(); %>
					printFile('<%=id%>');
		<%		}  %>
		
			var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
			previousValue = "";
			
			
			$( "#serviceName" ).autocomplete({
				minLength: 3,
				open: function(event, ui) {
					$(this).autocomplete("widget").css({
						"width": 600
					});					
				},
				source: "ajaxAction.do?dispatch=searchServicesForModifyPrice",
				select: function( event, ui ) {
					$( "#serviceName" ).val( ui.item.matName);
					$( "#serviceId" ).val( ui.item.matId);
					$( "#matGrpId" ).val( ui.item.matGrpId);
					document.getElementById("serviceName").readOnly=true;
					if($("#matGrpId").val()=="218" || $("#matGrpId").val()=="136" || $("#matGrpId").val()=="144" || $("#matGrpId").val()=="149" || $("#matGrpId").val()=="150" || $("#matGrpId").val()=="151" || $("#matGrpId").val()=="152" || $("#matGrpId").val()=="41"){	
					document.getElementById('docRow').style.display='table-row';
					}
					else{
						//document.getElementById('docRow').style.display='none';
						//document.getElementById('consultingDoctor').value="";
					}
					return false;
				},
				change: function( event, ui ) {
					if(ui.item==null){
						document.getElementById("serviceName").value='';
						document.getElementById("serviceId").value='';
						return false;
					}else{
						document.getElementById("serviceName").readOnly=true;
					}
				}
			}).data( "uiAutocomplete" )._renderItem = function( ul, item ) {
				return $( "<li>" )
				.append( "<a>" + item.matName + "-" +item.matGrpName+ "-" +item.matDeptName+"</a>" )
				.appendTo( ul );
				
			};	
			
			$( "#drugs" ).autocomplete({
			   
				minLength: 3,
				source: "ajaxAction.do?dispatch=searchDrugs",
				open: function(event, ui) {
					$(this).autocomplete("widget").css({
						"width": 600
					});					
				},
				select: function( event, ui ) {
					$( "#drugs" ).val( ui.item.name);
					$( "#drugsID" ).val( ui.item.id);
					//alert(ui.item.name);
					//alert(ui.item.id);
					document.getElementById('tblDrugs').style.display='table';
					document.getElementById('mediSuggestId').style.display='table';
					addRowToDrugsTable(ui.item);
					
					return false;
				},
				change: function( event, ui ) {
					if(ui.item==null){
						document.getElementById("drugs").value='';
						//document.getElementById("drugsID").value='';
						return false;
					}else{
						document.getElementById("drugs").readOnly=true;
					}
				}

			}).data( "uiAutocomplete" )._renderItem = function( ul, item ) {
				return $( "<li>" )
				.append( "<a>" + item.name +"</a>" )
				.appendTo( ul );											
			};
			
			
		
		});
		
		function deleteDocPrice(){
		}
		function radResult(value){
			var url="doctorWorkListAction.do?dispatch=getRadiologyResult&patientId="+document.getElementById('patientId').value+"&episodeId="+document.getElementById('episodeId').value+"&id="+value;
			var targetWin = window.open(url,'123','scrollbars=yes;dialogWidth:1300; dialogHeight:650;');
		}
		function resetPatientValue(){
			document.getElementById("patientId").value='';
			document.getElementById("episodeId").value='';
			document.getElementById("episodeType").value='';
		}
		function restValues(){
			$('#serviceDisplay').empty();
			document.getElementById("patientId").value	=	'';
			document.getElementById("episodeId").value	=	'';
			document.getElementById("patientName").value=	'';
			document.getElementById("gender").value		=	'';
			document.getElementById("age").value		=	'';
		}
		
		function resetServiceValue(){
			//alert("Hiii");
			document.getElementById('serviceId').value="";
			document.getElementById('serviceName').value="";
			document.getElementById('serviceName').readOnly=false;
			
		}
		
		function getServicePriceandUOM() {
			if(document.getElementById("patientId").value==""){
				//alert("select Patient ID");
				resetServiceValue();
				return false;
			} 
			var str			=	document.getElementById('serviceId').value;
			var str1		= document.getElementById('matGrpId').value;
			if(str == "") {
				jQuery.blockUI( { 
					theme:     true, 
					title:    'Modify Service Price', 
					message:  'Select Service', 
					timeout:   2000 
				});
				return false;
			}
			if(str1 == "") {
				jQuery.blockUI( { 
					theme:     true, 
					title:    'Modify Service Price', 
					message:  'Select Service', 
					timeout:   2000 
				});
				return false;
			}
			if(str=="BEDC000001"){
				getBedDetailsForModifyPrice("","","","");
			}else if(str1=="218" || str1=="136" || str1=="144" || str1=="149" || str1=="150" || str1=="151" || str1=="152" || str1=="41"){	 
				//if(str=="DROP000021" || str=="PC0026" || str=="PC0025" || str=="PC0008" || str=="PC0006" || str=="PC0022" || str=="PC0007" || str=="DOCFEE" || str=="PC0001" || str=="PC0023" || str=="PC0024" || str=="PC0010" || str=="PC0009" || str=="PC0002" || str=="PC0003" || str=="PC0004" || str=="PC0019" || str=="PC0027" || str=="PC0028" || str=="PC0029" || str=="PC0030" || str=="PC0031" || str=="PC0042" || str=="PC0032"){
				if(document.getElementById('consultingDoctor').value!=""){
					if(str1=="41"){
						getDoctorServicePriceFromPayer("","","",document.getElementById('consultingDoctor').value,"",$('#patientId').val(),$('#episodeId').val(),"","");
					}else{
						getServicePriceForProfessionalCharges(str,"","","",$('#patientId').val(),$('#episodeId').val(),"","",document.getElementById('consultingDoctor').value);
					}
					
				}else{
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Modify Service Price', 
						message:  'Select Doctor', 
						timeout:   2000 
					});
					return false;
				}
			}else{
				getServicePrice(str,"","","",$('#patientId').val(),$('#episodeId').val(),"","");
			}
		}
		function resetDrugValue(){
			document.getElementById('drugsID').value="";
			document.getElementById('drugs').value="";
			document.getElementById('drugs').readOnly=false;
		}
		function resetConsumableValues(){
			document.getElementById('consumablesID').value="";
			document.getElementById('Consumables').value="";
			document.getElementById('Consumables').readOnly=false;
		}
			function addServiceRows(result) {
			jQuery.unblockUI();
			//var orderedItems	=	document.getElementById('previousOrders').value;
			var items			=	result.split("#");
			//var n 				= 	orderedItems.indexOf(items[4]);
			var preViousFalg	=	false;
			var currentFalg		=	false;
			/*if(parseInt(n)>=0){
				preViousFalg=true;
			}*/
			
				
			if(preViousFalg || currentFalg){
				placeOrder(result);
			}else{
				placeOrder(result);
			}
		}
		function placeOrder(result) {
			document.getElementById("serviceTbl").style.display ="table";
			document.getElementById("investSuggestId").style.display ="table";
			var items		=	result.split("#");
			//alert("Resulr Gopi");
			//console.log("Gopi"+result);
			var mlastRow	=	document.getElementById('serviceTbl').rows.length;
			var tbl 		= 	document.getElementById('serviceTbl');
			var lastRow 	= 	tbl.rows.length;
			// if there's no header row in the table, then iteration = lastRow + 1
			var iteration 	= 	lastRow;
			var row 		= 	tbl.insertRow(lastRow);		
			if(lastRow==0) {
				$(row).addClass('hder'); 
				var cell0 = row.insertCell(0);
				var textNode = document.createTextNode('S.No');
				cell0.appendChild(textNode);
				var cell20 = row.insertCell(1);
				var textNode = document.createTextNode('Service Group');
				cell20.appendChild(textNode);
				var cell01 = row.insertCell(2);
				var textNode = document.createTextNode('Department');
				cell01.appendChild(textNode);
				var cell212 = row.insertCell(3);
				
				var cell26 = row.insertCell(10);
				var textNode = document.createTextNode('Delete');
				cell26.appendChild(textNode);
				
				var iteration = 1;
				var row = tbl.insertRow(1);
				mlastRow=0;
			}
			var cell0 		= 	row.insertCell(0);
			var el0			=	document.createElement("div");
			el0.id			=	"serSno"+iteration;
			el0.name		=	"serSno"+iteration;
			var textNode 	= 	document.createTextNode(iteration);
			el0.appendChild(textNode);
			cell0.appendChild(el0);										
			var el11 		= 	document.createElement('input') ;
			el11.type		=	'hidden';
			el11.name		=	'payerPlan'+iteration;
			el11.id			=	'payerPlan'+iteration;
			el11.value		=	items[9];
			cell0.appendChild(el11);
			
			var el11a 		= 	document.createElement('input') ;
			el11a.type		=	'hidden';
			el11a.name		=	'matBillHeadsCode'+iteration;
			el11a.id		=	'matBillHeadsCode'+iteration;
			el11a.value		=	items[18];
			cell0.appendChild(el11a);
			var el11b 		= 	document.createElement('input') ;
			el11b.type		=	'hidden';
			el11b.name		=	'matMtposMara'+iteration;
			el11b.id		=	'matMtposMara'+iteration;
			el11b.value		=	items[19];
			cell0.appendChild(el11b);
			
			var cell2 		= 	row.insertCell(1);
			var el21 		= 	document.createElement('input') ;
			el21.type		=	'text';
			el21.name		=	'serviceGroup'+iteration;
			el21.id			=	'serviceGroup'+iteration;
			el21.value		=	items[1];
			cell2.appendChild(el21);				
			var cell3 		=	row.insertCell(2);
			
			var el31 		= 	document.createElement('input') ;
			el31.type		=	'text';
			el31.name		=	'department'+iteration;
			el31.id			=	'department'+iteration;
			el31.value		=	'BIO-CHEMISTRY DEPT';
			cell3.appendChild(el31);
			
			var cell4 		= 	row.insertCell(3);
			
			var el41 		= 	document.createElement('input') ;
			el41.type		=	'hidden';
			el41.name		=	'service'+iteration;
			el41.id			=	'service'+iteration;
			el41.value		=	items[4];
			cell4.appendChild(el41);	 
			var el45 		= 	document.createElement('input') ;
			el45.type		=	'text';
			el45.name		=	'serviceAlias'+iteration;
			el45.id			=	'serviceAlias'+iteration;
			el45.value		=	items[5];
			cell4.appendChild(el45);
			
			var cell5 = row.insertCell(4);
			var el6 = document.createElement('input');
			el6.type		=	'checkbox';
			el6.name = 'invServicesOne' + iteration;
			el6.id = 'invServicesOne'+iteration;
			//el6.src = "images/delete.png";
			//el6.onclick = function(event) {
				//deleteRecordFromServicesTable(event.target.id)
			//};
			cell5.appendChild(el6);
											
			document.getElementById('serviceTblLength').value	=	iteration;
			
			//dynamicCal(iteration);
			resetServiceValue();
			$("#orderForm").validationEngine();
		}
		
		function dynamicCal(iteration) {
			$('#orderDate'+iteration).datepicker({
				maxDate: new Date,
				dateFormat: 'dd/mm/yy',
			});
		} 
		function dynamicCals(iteration) {
			$('#date'+iteration).datepicker({
				maxDate: new Date,
				dateFormat: 'dd/mm/yy',
			});
		}
        function consuumablesDynamicCals(iteration) {
			$('#cdate'+iteration).datepicker({
				maxDate: new Date,
				dateFormat: 'dd/mm/yy',
			});
		} 		
		function changeAutoCompleteSource(val) {
			if(val) {
				$("#drugs").autocomplete( "option", "source", "ajaxAction.do?dispatch=searchFavDrugs" );
				document.getElementById("favImage").value	=	"1";
			} else {
				$("#drugs").autocomplete( "option", "source", "ajaxAction.do?dispatch=searchDrugs" );
				document.getElementById("favImage").value	=	"0";
			}
		}	
		

	function addRowToDrugsTable(data) {
	//	alert(JSON.stringify(data));
	//	console.log(data);
		var mlastRow=document.getElementById('tblDrugs').rows.length-1;
		var aRow1 = document.getElementById('txtRow1'+mlastRow);
		var tbl = document.getElementById('tblDrugs');
		var lastRow = tbl.rows.length;
		var iteration = lastRow;
		var row = tbl.insertRow(lastRow);
			var cell0 = row.insertCell(0);
			var el0=document.createElement("div");
			el0.id="drugsSno"+iteration;
			el0.name="drugsSno"+iteration;
			var textNode = document.createTextNode(iteration);
			el0.appendChild(textNode);
			cell0.appendChild(el0);
			//create a cell for Favourite
			
			var cell2 = row.insertCell(1);
			
			var eldh = document.createElement('input');
			eldh.type = 'hidden';
			eldh.name = 'hDeptId' + iteration;
			eldh.id = 'hDeptId' + iteration;
			eldh.value = data.dept;
			
			var elsh = document.createElement('input');
			elsh.type = 'hidden';
			elsh.name = 'hSerGrpId' + iteration;
			elsh.id = 'hSerGrpId' + iteration;
			elsh.value = data.serviceGroup;
			
			var el2h = document.createElement('input');
			el2h.type = 'text';
			el2h.name = 'hdrugss' + iteration;
			el2h.id = 'hdrugss' + iteration;
			el2h.value = data.name;
		/* 	var el2 = document.createElement('input');
			el2.type = 'text';
			el2.name = 'drugs' + iteration;
			el2.id = 'drugs' + iteration;
			el2.setAttribute('class','input_field_color');
			el2.size = 15;
			el2.readonly=true;
			el2.value= data.id; */
		//	cell2.appendChild(el2);
			cell2.appendChild(el2h);
			cell2.appendChild(eldh);
			cell2.appendChild(elsh);
			// create a new cell   --3
			var cell3 = row.insertCell(2);
			var el3 = document.createElement('input');
			el3.type = 'text';
			el3.name = 'molecules' + iteration;
			el3.id = 'molecules' + iteration;
			el3.value = data.generic;
			var textNode 	= 	document.createTextNode( data.generic);
			el3.appendChild(textNode);
			cell3.appendChild(el3);
			// create a new cell   --4
			var cell4 = row.insertCell(3);
			var el4 = document.createElement('input');
			el4.type = 'text';
			el4.name = 'category' + iteration;
			el4.id = 'category' + iteration;
			el4.value = 'Pharmacy';
			cell4.appendChild(el4);
			var cell5 = row.insertCell(4);
			var el5 = document.createElement('select');
			el5.name = 'duration' + iteration;
			el5.id = 'duration' + iteration;
			
			var objOption1 = document.createElement('option') ;
			objOption1.text="OD";
			objOption1.value="OD";
			el5.options.add(objOption1)
			var objOption2 = document.createElement('option') ;
			objOption2.text="BD";
			objOption2.value="BD";
			el5.options.add(objOption2)
			var objOption3 = document.createElement('option') ;
			objOption3.text="TID";
			objOption3.value="TD";
			el5.options.add(objOption3)
			var objOption4 = document.createElement('option') ;
			objOption4.text="QID"; 
			objOption4.value="QD";
			el5.options.add(objOption4)
			var objOption5 = document.createElement('option') ;
			objOption5.text="HS"; 
			objOption5.value="HS";
			el5.options.add(objOption5)
			var objOption6 = document.createElement('option') ;
			objOption6.text="SOS"; 
			objOption6.value="SOS";
			el5.options.add(objOption6)
			var objOption7 = document.createElement('option') ;
			objOption7.text="STAT"; 
			objOption7.value="STAT";
			el5.options.add(objOption7)
			
			el5.onchange = function() { checkDosage(this.value,iteration)};
			//el5.className	=	"validate[required]";
			cell5.appendChild(el5);
			
			var cell7 = row.insertCell(5);
			var el7 = document.createElement('select');
			el7.name = 'quantity' + iteration;
			el7.id = 'quantity' + iteration;
			el7.readOnly=true;
			el7.setAttribute('class','input_field_color');
			for(i=1;i<14;i++){
				var objOption0 = document.createElement('option') ;
				objOption0.text=i; 
				objOption0.value=i;
				el7.options.add(objOption0)
			}
			
			el7.className	=	"validate[required]";
			cell7.appendChild(el7);
			// create a new cell   --8
			var cell6 = row.insertCell(6);
			var el6 = document.createElement('select');
			el6.name = 'durationUom' + iteration;
			el6.id = 'durationUom' + iteration;
			el6.setAttribute('class','input_field_color');
			var objOption1 = document.createElement('option') ;
			objOption1.text="Day(s)";
			objOption1.value="Day(s)";
			el6.options.add(objOption1)
			var objOption2 = document.createElement('option') ;
			objOption2.text="Week(s)";
			objOption2.value="Week(s)";
			el6.options.add(objOption2)
			var objOption3 = document.createElement('option') ;
			objOption3.text="Month(s)";
			objOption3.value="Month(s)";
			el6.options.add(objOption3)
			var objOption4 = document.createElement('option') ;
			objOption4.text="Year(s)";
			objOption4.value="Year(s)";
			el6.options.add(objOption4)
			
			el6.className	=	"validate[required]";
			cell6.appendChild(el6);
			// create a new cell   --9
			var cell8 = row.insertCell(7);
			var el8 = document.createElement('input');
			el8.type = 'text';
			el8.name = 'strength' + iteration;
			el8.id = 'strength' + iteration;
			el8.setAttribute('class','input_field_color');
			el8.size = 3;
			el8.value = document.getElementById('strength').value;
			el8.readOnly=true;
			cell8.setAttribute("style","display:none;");
			cell8.appendChild(el8);
			// create a new cell   --10
			var cell9 = row.insertCell(8);
			var el9 = document.createElement('input');
			el9.type = 'hidden';
			el9.name = 'ie' + iteration;
			el9.id = 'ie' + iteration;
			el9.setAttribute('class','input_field_color');
			el9.size = 3;
			el9.readOnly=true;
			cell9.setAttribute("style","display:none;");
			cell9.appendChild(el9);
			//alert("Chee");
			var cell10 = row.insertCell(9);
			var el10 = document.createElement('input');
			el10.type = 'checkbox';
			el10.name = 'medSuggestionOne' + iteration;
			el10.id = 'medSuggestionOne'+iteration;
			//el10.id = 0;
			//el10.src = "images/delete.png";
			//el10.onclick = function(event) {
				//deleteRecordFromDrugsTable(event.target.id)
			//};
			cell10.appendChild(el10);
			document.getElementById('drugstablelength').value=iteration;
			
		document.getElementById('drugs').value="";
		document.getElementById('drugs').readOnly=false;
		document.getElementById('drugsID').value="";
		$("#orderForm").validationEngine();
	}
	    function dateFormat(date, format) {
				// Calculate date parts and replace instances in format string accordingly
				format = format.replace("DD", (date.getDate() < 10 ? '0' : '') + date.getDate()); // Pad with '0' if needed
				format = format.replace("MM", (date.getMonth() < 9 ? '0' : '') + (date.getMonth() + 1)); // Months are zero-based
				format = format.replace("YYYY", date.getFullYear());
				return format;
			}
	
		function checkDosage(val,i) {
			var dUom	=	'durationUom'+i;
			var uom 	= 	'duration'+i;
			var dosageQty = 'dosageQty'+i;
			var duration = 'duration'+i;
			if(val == "SOS"|| val == "STAT") {
				$("select[name='"+dUom+"'] option[value='Day(s)']").attr("selected", true);
				$("select[name='"+dUom+"'] option[value!='Day(s)']").attr("disabled", true);
				if(val == "STAT") {
					$("select[name='"+uom+"'] option[value='1']").attr("selected", true);
					$("select[name='"+uom+"'] option[value!='1']").attr("disabled", true);
				} else {
					$("select[name='"+uom+"'] option[value!='1']").attr("disabled", false);
					$("select[name='"+uom+"'] option[value='0']").attr("selected", true);
				}
			} else if(val == "HS") {
				$("select[name='"+uom+"'] option[value='1']").attr("selected", true);
				$("select[name='"+uom+"'] option[value!='1']").attr("disabled", true);
				$("select[name='"+dUom+"'] option[value='']").attr("selected", true);
				$("select[name='"+dUom+"'] option[value!='Day(s)']").attr("disabled", false);
			} else if(val == "ADVBYDOC"){
				$("select[name='"+dosageQty+"'] option[value='1']").attr("selected", true);
				$("select[name='"+dosageQty+"'] option[value!='1']").attr("disabled", true);
				$("select[name='"+duration+"'] option[value='1']").attr("selected", true);
				$("select[name='"+duration+"'] option[value!='1']").attr("disabled", true);
				$("select[name='"+dUom+"'] option[value='']").attr("selected", true);
				$("select[name='"+dUom+"'] option[value!='Day(s)']").attr("disabled", true);
				//document.getElementById("hf"+i).disabled = true;
				//$('#predescription'+i).addClass("validate[required]");
			} else {
				$("select[name='"+dosageQty+"'] option[value='1']").attr("selected", true);
				$("select[name='"+dosageQty+"'] option[value!='1']").attr("disabled", false);
				$("select[name='"+duration+"'] option[value='1']").attr("selected", true);
				$("select[name='"+duration+"'] option[value!='1']").attr("disabled", false);
				$("select[name='"+dUom+"'] option[value='']").attr("selected", true);
				$("select[name='"+dUom+"'] option[value!='Day(s)']").attr("disabled", false);
			}
			calQuantity(val,i);
		}
	    function calQuantity(val,i) {
			var dUom		=	document.getElementById('durationUom'+i).value;
			var uom 		= 	document.getElementById('duration'+i).value;
			var dosage 		=	document.getElementById('duration'+i).value;
			var calDosage 	= 	0;
			var calDUom		=	0;
			if(dosage != "") {  
				if(dosage == "OD") {
					calDosage 	= 	1;
				} else if(dosage == "BD") {
					calDosage 	= 	2;
				} else if(dosage == "TD") {
					calDosage 	= 	3;
				} else if(dosage == "QD") {
					calDosage 	= 	4;
				} else if(dosage == "HS") {
					calDosage 	= 	1;
				} else if(dosage == "SOS") {
					calDosage 	= 	1;
				} else if(dosage == "STAT") {
					calDosage 	= 	1;
				} else if(dosage == "ADVBYDOC") {
					calDosage 	= 	1;
				}
				if(dUom != "") {
					if(dUom == "Day(s)") {
						calDUom = 	1;
					} else if(dUom == "Week(s)") {
						calDUom = 	7;
					} else if(dUom == "Month(s)") {
						calDUom = 	30;
					} else if(dUom == "Year(s)") {
						calDUom = 	365;
					}
					
				}
			}									
		}
		
		function reArangeId(num){ 
			$('#orderDate'+num).datepicker("destroy");										
		}
		//Added By Bimal
		//this function its Showing the Allert from DischargeSummary for DeathSummary where DischargeType=Deceased
			function getUrlVars() {
			var vars = {};
			var parts = window.location.href.replace(/[?&]+([^=&]+)=([^&]*)/gi, function(m,key,value) {
			vars[key] = value;
		});
		return vars;
		}
		
		
		
		function getOTSheduleData(patientId,episodeId){
			
			<%if(request.getAttribute("Otlist") != null && !request.getAttribute("Otlist").equals("")) {
				  ArrayList	Otlist	=	(ArrayList)request.getAttribute("Otlist");
				  if(Otlist.size()>0){
					  Iterator itr	=	Otlist.iterator();	
					  int ep	=	1;
					  while(itr.hasNext()){
							MultiSurAnestOtShedulingTbl ot	=	(MultiSurAnestOtShedulingTbl)itr.next();%>
							document.getElementById("serviceTbl").style.display ="table";
							//document.getElementById("investId").style.display ="table";
							var mlastRow	=	document.getElementById('serviceTbl').rows.length;
							var tbl 		= 	document.getElementById('serviceTbl');
							var lastRow 	= 	tbl.rows.length;
							var iteration 	= 	lastRow;
							var row 		= 	tbl.insertRow(lastRow);		
							if(lastRow==0) {
								$(row).addClass('hder'); 
								var cell0 = row.insertCell(0);
								var textNode = document.createTextNode('S.No');
								cell0.appendChild(textNode);
								var cell20 = row.insertCell(1);
								var textNode = document.createTextNode('Service Group');
								cell20.appendChild(textNode);
								var cell01 = row.insertCell(2);
								var textNode = document.createTextNode('Department');
								cell01.appendChild(textNode);

								var cell26 = row.insertCell(3);
								var textNode = document.createTextNode('Delete');
								cell26.appendChild(textNode);
								
								var iteration = 1;
								var row = tbl.insertRow(1);
								mlastRow=0;
							}
							var cell0 		= 	row.insertCell(0);
							var el0			=	document.createElement("div");
							el0.id			=	"serSno"+iteration;
							el0.name		=	"serSno"+iteration;
							var textNode 	= 	document.createTextNode(iteration);
							el0.appendChild(textNode);
							cell0.appendChild(el0);										
							var el11 		= 	document.createElement('input') ;
							el11.type		=	'hidden';
							el11.name		=	'payerPlan'+iteration;
							el11.id			=	'payerPlan'+iteration;
							el11.value		=	'<%=ot.getEpisodePayerPlanTbl().getEpisodePayerPlanId()%>';
							cell0.appendChild(el11);
							
							var el11a 		= 	document.createElement('input') ;
							el11a.type		=	'hidden';
							el11a.name		=	'matBillHeadsCode'+iteration;
							el11a.id		=	'matBillHeadsCode'+iteration;
							el11a.value		=	'<%=ot.getMsMatServiceHeaderSpTbl().getMasterBillHeadsTbl().getBillHeadsId()%>';
							cell0.appendChild(el11a);
							var el11b 		= 	document.createElement('input') ;
							el11b.type		=	'hidden';
							el11b.name		=	'matMtposMara'+iteration;
							el11b.id		=	'matMtposMara'+iteration;
							el11b.value		=	'<%=ot.getMsMatServiceHeaderSpTbl().getMtposMara()%>';
							cell0.appendChild(el11b);
							
							var cell2 		= 	row.insertCell(1);
							var el2 		= 	document.createTextNode('<%=ot.getMsMatServiceHeaderSpTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc()%>');
							cell2.appendChild(el2);
							var el21 		= 	document.createElement('input') ;
							el21.type		=	'hidden';
							el21.name		=	'serviceGroup'+iteration;
							el21.id			=	'serviceGroup'+iteration;
							//alert("service One");
							
							cell2.appendChild(el21);				
							var cell3 		=	row.insertCell(2);
							var el3 		=	document.createTextNode('BIO-CHEMISTRY DEPT');
							cell3.appendChild(el3); 
							var el31 		= 	document.createElement('input') ;
							el31.type		=	'hidden';
							el31.name		=	'department'+iteration;
							el31.id			=	'department'+iteration;
							
							cell3.appendChild(el31);
							
							var cell212 		= 	row.insertCell(3);
							var el211 		= 	document.createTextNode('<%=ot.getEmpDetailsTblByAdditionalSurgeonId1().getFirstName()%> (<%=ot.getEmpDesc()%>)');
							cell212.appendChild(el211);
							var el211 		= 	document.createElement('input') ;
							el211.type		=	'hidden';
							el211.name		=	'doctorNames'+iteration;
							el211.id			='doctorNames'+iteration;
							el211.size		=8;
							<%if(ot.getMsMatServiceHeaderSpTbl()!= null) { %>
							el211.value	 	 = '<%=ot.getEmpDetailsTblByAdditionalSurgeonId1().getEmployeeId()%>' ;
							<%}else{ %>
							el211.value		=	"";
							<% } %>
							cell212.appendChild(el211);	
							
							var cell4 		= 	row.insertCell(4);
							var el4 	    = 	document.createTextNode('<%=ot.getMsMatServiceHeaderSpTbl().getMaterialDesc()%>');
							cell4.appendChild(el4);
							
							var el41 		= 	document.createElement('input') ;
							el41.type		=	'hidden';
							el41.name		=	'service'+iteration;
							el41.id			=	'service'+iteration;
							el41.value		=	'<%=ot.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()%>';
							cell4.appendChild(el41);	
							
															
							document.getElementById('serviceTblLength').value	=	iteration;		
			<%ep++;  } 
						}
	            }
			%>  
		}
	</script>

		<!--Eod of*************************************** Code*****************************************-->
		<script>
		
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			$(function() {
				$('#deathDate1').datepicker({ 
					maxDate: new Date,
					changeMonth: true,
					changeYear: true,
					dateFormat: 'dd/mm/yy'
				});
				$('#deathTime1').timepicker();
			});
			async function set(target){
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 3000)
				//alert("Gopi");
				var drugTbLength=document.getElementById('drugstablelength').value;
				if(target=="updateCompleteDischarge"){
					for(var i = 1; i<=drugTbLength; i++){
						//alert("For");
					document.getElementById('duration'+i).disabled=false;
					document.getElementById('quantity'+i).disabled=false;
					document.getElementById('durationUom'+i).disabled=false;
				}
				}
				
				var formStatus=$('#searchForm').validationEngine('validate');
				await dischargeLinkLab();
				//alert(formStatus);
				if(formStatus){
					document.searchForm.dispatch.value=target;
					$("#searchForm")[0].submit();
				}
				$("#searchForm").submit();
			}

//Discharge link start here
async function dischargeLinkLab() {
				console.log("episode==="+document.getElementById("visit").innerHTML+"==="+"patId==="+document.getElementById("patId").innerHTML+"==="+"patName==="+document.getElementById("abhaName").value+"==="+"gender==="+document.getElementById("gender").innerHTML+"==="+"FullYear==="+document.getElementById("FullYear").value+"==="+"abhaAddress"+document.getElementById("abhaAddress").innerHTML+"==="+"abhaNumber==="+document.getElementById("abhaNumber").innerHTML);

if(document.getElementById('BooleanFlag').value != "true" && (document.getElementById("abhaAddress").innerHTML !='' ||  document.getElementById("abhaNumber").innerHTML !='')){
	if(document.getElementById("adbmM2DS").checked == true )
	{
		const records = [
		{
			id: "DS"+document.getElementById("visit").innerHTML,
			title: "Discharge Summary",
		}
		]
		const patient = {
			id: document.getElementById("patId").innerHTML,
			name: document.getElementById("abhaName").value,
			gender: document.getElementById("gender").innerHTML,
			birthYear: document.getElementById("FullYear").value,
			abhaAddress: document.getElementById("abhaAddress").innerHTML,
			abhaNumber: document.getElementById("abhaNumber").innerHTML
		}

		const link = await wrapr.linkRecord('Records for '+formatDate(new Date()), patient, records, 'DischargeSummary');
    
		if (link.status === false) {
			alert("Unable to link Record");
		}

	} else{
		const deeplink = await wrapr.deeplinkRecord(document.getElementById("mobileAppend").value);
		if (deeplink.status === false) {
			alert("Unable to deep link Record");
		}
	}
}	
}
//Discharge link end here



			function enable(value){
				if(value=="Death"){
					document.getElementById("deathDateAndTimeRow").style.display="table-row";
					document.getElementById("causeOfDeathRow").style.display="table-row";
				}else{
					document.getElementById("deathDateAndTimeRow").style.display="none";
					document.getElementById("causeOfDeathRow").style.display="none";
				}
			}
			
			 $(document).ready(function(){
				
			<%if(request.getAttribute("serviceDetails") != null && !request.getAttribute("serviceDetails").equals("")) {
				  ArrayList<DischSummServListTbl>	serviceDetails	=	(ArrayList<DischSummServListTbl>)request.getAttribute("serviceDetails");
				  if(serviceDetails.size()>0){
					  Iterator itr1	=	serviceDetails.iterator();	
					  int ep1	=	1;
					  while(itr1.hasNext()){
						  
							DischSummServListTbl ot1	=	(DischSummServListTbl)itr1.next();%>
							document.getElementById('serviceTbl').style.display='table';
							document.getElementById('investSuggestId').style.display='table';
							var mlastRow	=	document.getElementById('serviceTbl').rows.length;
							var tbl 		= 	document.getElementById('serviceTbl');
							var lastRow 	= 	tbl.rows.length;
							var iteration 	= 	lastRow;
							//alert("===iteration===="+iteration);
							var row 		= 	tbl.insertRow(lastRow);		
							
							var cell0 		= 	row.insertCell(0);
							var el0			=	document.createElement("div");
							el0.id			=	"serSno"+iteration;
							el0.name		=	"serSno"+iteration;
							var textNode 	= 	document.createTextNode(iteration);
							el0.appendChild(textNode);
							cell0.appendChild(el0);										
							
							
							var cell2 		= 	row.insertCell(1);
							var el21 		= 	document.createElement('input') ;
							el21.type		=	'text';
							el21.name		=	'serviceGroup'+iteration;
							el21.id			=	'serviceGroup'+iteration;
							el21.readOnly=true;
							el21.value		=	'<%=ot1.getServiceGroup()%>';
							cell2.appendChild(el21);				
							var cell3 		=	row.insertCell(2);
							var el31 		= 	document.createElement('input') ;
							el31.type		=	'text';
							el31.name		=	'department'+iteration;
							el31.id			=	'department'+iteration;
							el31.readOnly=true;
							el31.value		=	'BIO-CHEMISTRY DEPT';
							cell3.appendChild(el31);
							
							var cell4 		= 	row.insertCell(3);
							var el41 		= 	document.createElement('input') ;
							el41.type		=	'text';
							el41.name		=	'serviceAlias'+iteration;
							el41.id			=	'serviceAlias'+iteration;
							el41.readOnly=true;
							el41.value		=	'<%=ot1.getServiceName()%>';
							cell4.appendChild(el41);	
							
							
							var cell6 = row.insertCell(4);
							var el6 = document.createElement('input');
							el6.type		=	'checkbox';
							el6.name = 'invServices' + iteration;
							el6.id = 'invServices'+iteration;
							//el6.src = "images/delete.png";
							//el6.onclick = function(event) {
								//alert(el6.id);
								//deleteRecordFromServicesTable(event.target.id)
							//};
							cell6.appendChild(el6);
							
							var cell5 = row.insertCell(5);
							var el46 = document.createElement('input');
							el46.type = 'hidden';
							el46.name = 'dischSummServListId' + iteration;
							el46.id = 'dischSummServListId' + iteration;
							el46.value='<%=ot1.getDischSummServListId()%>'
							cell5.appendChild(el46);
							
							
							
							
															
							document.getElementById('serviceTblLength').value	=	iteration;		
			<%ep1++;    } 
					}
	            }
				if(request.getAttribute("Medicinedetails") != null && !request.getAttribute("Medicinedetails").equals("")) {
				  ArrayList<DischSumNewMedicaTbl>	Medicinedetails	=	(ArrayList<DischSumNewMedicaTbl>)request.getAttribute("Medicinedetails");
				  System.out.println("#####################################");
			       if(Medicinedetails.size()>0){
					  Iterator itr2	=	Medicinedetails.iterator();	
					  int ep1	=	1;
					  while(itr2.hasNext()){
							DischSumNewMedicaTbl ot2	=	(DischSumNewMedicaTbl)itr2.next();%>
							
					document.getElementById('tblDrugs').style.display='table';
					document.getElementById('mediSuggestId').style.display='table';
					
		
		
		var tbl = document.getElementById('tblDrugs');
		var lastRow = tbl.rows.length;
		var icr = lastRow;
		var row = tbl.insertRow(lastRow);
		
				
			var cell0 = row.insertCell(0);
			var el0=document.createElement("div");
			el0.id="drugsSno"+icr;
			el0.name="drugsSno"+icr;
			var textNode = document.createTextNode(icr);
			el0.appendChild(textNode);
			cell0.appendChild(el0);
			//create a cell for Favourite
			var cell11 = row.insertCell(1);
			var el11h = document.createElement('input');
			el11h.type = 'text';
			el11h.name = 'hdrugss' + icr;
			el11h.id = 'hdrugss' + icr;
			el11h.readOnly=true;
			el11h.value='<%=ot2.getDrugs()%>'
			cell11.appendChild(el11h);
														
			// create a new cell  --2
			var cell2 = row.insertCell(2);
			
			var el2 = document.createElement('input');
			el2.type = 'text';
			el2.name = 'molecules' + icr;
			el2.id = 'molecules' + icr;
			el2.readOnly=true;
			el2.setAttribute('class','input_field_color');
			el2.size = 15;
			el2.readonly=true;
			el2.value= '<%=ot2.getGeneric()%>';
			cell2.appendChild(el2);
			// create a new cell   --3
			var cell3 = row.insertCell(3);
			var el3 = document.createElement('input');
			el3.type = 'text';
			el3.name = 'category' + icr;
			el3.id = 'category' + icr;
			el3.readOnly=true;
			el3.value = 'Pharmacy';
			var textNode 	= 	document.createTextNode('');
			el3.appendChild(textNode);
			cell3.appendChild(el3);
			
			var cell5 = row.insertCell(4);
			var el5 = document.createElement('select');
			el5.name = 'duration' + icr;
			el5.id = 'duration' + icr;
			
			el5.setAttribute('class','input_field_color');
			//alert('<%=ot2.getDuration()%>');
			<%if(ot2.getDuration()==null || ot2.getDuration()==1){%>
			var objOption1 = document.createElement('option') ;
			objOption1.text="OD";
			objOption1.value="OD";
			el5.options.add(objOption1)
			<%}else if(ot2.getDuration()==2){%>
			var objOption2 = document.createElement('option') ;
			objOption2.text="BD";
			objOption2.value="BD";
			el5.options.add(objOption2)
			<%}else if(ot2.getDuration()==3){%>
			var objOption3 = document.createElement('option') ;
			objOption3.text="TID";
			objOption3.value="TD";
			el5.options.add(objOption3)
			<%}else if(ot2.getDuration()==4){%>
			var objOption4 = document.createElement('option') ;
			objOption4.text="QID"; 
			objOption4.value="QD";
			el5.options.add(objOption4)
			<%}else if(ot2.getDuration()==5){%>
			var objOption5 = document.createElement('option') ;
			objOption5.text="HS"; 
			objOption5.value="HS";
			el5.options.add(objOption5)
			<%}else if(ot2.getDuration()==6){%>
			var objOption6 = document.createElement('option') ;
			objOption6.text="SOS"; 
			objOption6.value="SOS";
			el5.options.add(objOption6)
			<%}else if(ot2.getDuration()==7){%>
			var objOption7 = document.createElement('option') ;
			objOption7.text="STAT"; 
			objOption7.value="STAT";
			el5.options.add(objOption7)
			<%}%>
			
			
			
			
			
			
			
			
			el5.onchange = function() { checkDosage(this.value,icr)};
			//el5.className	=	"validate[required]";
			el5.disabled=true;
			cell5.appendChild(el5);
			
			
			var cell7 = row.insertCell(5);
			var el7 = document.createElement('select');
			el7.name = 'quantity' + icr;
			el7.id = 'quantity' + icr;
			el7.disabled=true;
			el7.setAttribute('class','input_field_color');
			//for(i=1;i<14;i++){
				var objOption0 = document.createElement('option') ;
				objOption0.text='<%=ot2.getDosageQuantity()%>'; 
				objOption0.value='<%=ot2.getDosageQuantity()%>'; 
				el7.options.add(objOption0)
			//}
			
			el7.className	=	"validate[required]";
			cell7.appendChild(el7);
			// create a new cell   --8
			
			var cell6 = row.insertCell(6);
			var el6 = document.createElement('select');
			el6.name = 'durationUom' + icr;
			el6.id = 'durationUom' + icr;
			el6.disabled=true;
			el6.setAttribute('class','input_field_color');
			
			<%
			String s = ot2.getDurationUom().toString();
			//System.out.println("*****************************"+ot2.getDurationUom().substring(0,2));
			
			if(ot2.getDurationUom()!=null && ot2.getDurationUom().equals("Day(s)")){%>
		//	alert('<%=ot2.getDurationUom()%>');
			var objOption1 = document.createElement('option') ;
			objOption1.text="Day(s)";
			objOption1.value="Day(s)";
			el6.options.add(objOption1)
			
			<%}else if(ot2.getDurationUom()!=null && ot2.getDurationUom().equals("Week(s)")){%>
			var objOption2 = document.createElement('option') ;
			objOption2.text="Week(s)";
			objOption2.value="Week(s)";
			el6.options.add(objOption2)
			<%}else if(ot2.getDurationUom()!=null && ot2.getDurationUom().equals("Month(s))")){%>
			var objOption3 = document.createElement('option') ;
			objOption3.text="Month(s)";
			objOption3.value="Month(s)";
			el6.options.add(objOption3)
			<%}else if(ot2.getDurationUom()!=null && ot2.getDurationUom().equals("Year(s))")){%>
			var objOption4 = document.createElement('option') ;
			objOption4.text="Year(s)";
			objOption4.value="Year(s)";
			el6.options.add(objOption4)
			<%}%>
			
			
			cell6.appendChild(el6);
			// create a new cell   --9
			
			var stamp = new Date();
			var cell13 = row.insertCell(7);
			var el6 = document.createElement('input');
			el6.type = 'checkbox';
			el6.name = 'medSuggestion' + icr;
			el6.id ='medSuggestion' +icr;
			//el10.id = 0;
			//el6.src = "images/delete.png";
			//el6.onclick = function(event) {
				//deleteRecordFromDrugsTable(event.target.id)
			//};
			cell13.appendChild(el6);
			
			var cell12 = row.insertCell(8);
			var el11h = document.createElement('input');
			el11h.type = 'hidden';
			el11h.name = 'dischSumNewMedicaId' + icr;
			el11h.id = 'dischSumNewMedicaId' + icr;
			el11h.value='<%=ot2.getDischSumNewMedicaId()%>'
			cell11.appendChild(el11h);
			document.getElementById('drugstablelength').value=icr;		  
			<%	   }
				   }
				 }
			%> 
			
						 $("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
					
					<%  if(request.getAttribute("dischargeid")!=null){
							String disID=(String)request.getAttribute("dischargeid");%>
							 document.getElementById("dischargeId").value		=	  '<%=disID%>';
					 <%	}if(request.getAttribute("medOth")!=null && !request.getAttribute("medOth").equals("")){
						String medOth=(String)request.getAttribute("medOth");%>
						 document.getElementById("othersSuggMedis").value		=	  '<%=medOth%>';
					 <%}if(request.getAttribute("serOth")!=null && !request.getAttribute("serOth").equals("")){
						String serOth=(String)request.getAttribute("serOth");%>
						
						 document.getElementById("othersSuggServices").value		=	  '<%=serOth%>';
					 <%}%>
					 
						<%
						SimpleDateFormat sdf 	= 	new SimpleDateFormat(util.getDateFormat());
				 SimpleDateFormat sdfv 	= 	new SimpleDateFormat("dd/MM/yyyy");
						 if(request.getAttribute("searchmedicalbean")!=null){
				 SimpleDateFormat sdf1 	= 	new SimpleDateFormat(util.getDateFormat());
				 SimpleDateFormat sdfv1 	= 	new SimpleDateFormat("dd/MM/yyyy");
				 bean =(MedicalDischargeDetailsTbl)request.getAttribute("searchmedicalbean"); %>
					 document.getElementById("dischargeId").value		=	  '<%=bean.getDischargeId()%>';
			<%		 }
					if(request.getAttribute("dischargeSummaryDisplay")!=null){
					
					dischargeBean =(DischargeSummaryNewTbl)request.getAttribute("dischargeSummaryDisplay"); %>
					//alert("HelloMs"+'<%=dischargeBean.getNewDischargeSummaryId()%>');
					document.getElementById("newDischargeSummaryId").value ='<%=dischargeBean.getNewDischargeSummaryId()%>';
					document.getElementById("dischargeType").value		=	  '<%=dischargeBean.getDischargeDesc()%>';
				
				getData(document.getElementById("dischargeType").value);
				
			<%	
			
				 if(dischargeBean.getFinalDignosisDesc()!=null){			 
				String str = dischargeBean.getFinalDignosisDesc().replaceAll("\\r\\n|\\r|\\n", " ");
				 %>
							document.getElementById("finaldig").value	 =	'<%=str%>';
	  <%				} 
	  if(dischargeBean.getDigitalFlag()!=null && dischargeBean.getDigitalFlag()==1){%>
	  //alert('<%=dischargeBean.getDigitalFlag()%>');
	  document.getElementById('digitalFlag').checked="true";
	  <%}%>
	  
	  
	 <%	  if(dischargeBean.getIcdDesc()!=null){ 
String str1 = dischargeBean.getIcdDesc().replaceAll("\\r\\n|\\r|\\n", " ");
str1=str1.replace("'", "\\'");
	 %>
document.getElementById('icsdesc').value='<%=str1%>';
							//getIcdDesc();
	  <%				} %>
	  
	<%	   if(dischargeBean.getChiefComplaintDesc()!=null){ 
String str2 = dischargeBean.getChiefComplaintDesc().replaceAll("\\r\\n|\\r|\\n", " ");	%>
							document.getElementById("complaintadmin").value	 =	"<%=str2%>";
	  <%				} %>
	  
	  
	 <%	 if(dischargeBean.getPastHistoryDesc()!=null){   
	 String str3 = dischargeBean.getPastHistoryDesc().replaceAll("\\r\\n|\\r|\\n", " ");
	 %>
							document.getElementById("pastHistory").value	 =	"<%=str3%>";
	  <%				} %>
	  
	  
	  <%	 if(dischargeBean.getHisAllergyDesc()!=null){   
	  String str4 = dischargeBean.getHisAllergyDesc().replaceAll("\\r\\n|\\r|\\n", " ");
	  %>
							document.getElementById("historyOfAllergy").value	 =	"<%=str4%>";
	  <%				} %>
	  
	  
	 <%	  if(dischargeBean.getPhysicaladmin()!=null){  
	 String str5 = dischargeBean.getPhysicaladmin().replaceAll("\\r\\n|\\r|\\n", " ");
	 %>
							document.getElementById("physicaladmin").value	 =	"<%=str5%>";
							//getPhysicaladmin();
	  <%				} %>
	  
	  <%	 if(dischargeBean.getTempBasedDesc()!=null){   
	  String str6 = dischargeBean.getTempBasedDesc().replaceAll("\\r\\n|\\r|\\n", " ");
	  %>
							document.getElementById("tempbaseresult").value	 =	"<%=str6%>";
							//getTempBasedDesc();
	  <%				} %>
	  
	  
	<%	  if(dischargeBean.getInHospCourse()!=null){  
String str7 = dischargeBean.getInHospCourse().replaceAll("\\r\\n|\\r|\\n", " ");	%>
							document.getElementById("inHospCourse").value	 =	"<%=str7%>";
							//getInHospCourse();
	  <%				} %>
	  
	 <%	 if(dischargeBean.getProcDesc()!=null){   
	 String str8 = dischargeBean.getProcDesc().replaceAll("\\r\\n|\\r|\\n", " ");%>
							document.getElementById("procudure").value	 =	"<%=str8%>";
							//getProcDesc();
	  <%				} %>
	  1
<%		   if(dischargeBean.getRefDoctors()!=null){   
String str9 = dischargeBean.getRefDoctors().replaceAll("\\r\\n|\\r|\\n", " ");%>

							document.getElementById("refDoctors").value	 =	"<%=str9%>";
							//getRefDoctors();
	  <%				} %>
	 // alert("TRANSFUSSION1");
	<%	   if(dischargeBean.getTransfusion()!=null){  
String str10 = dischargeBean.getTransfusion().replaceAll("\\r\\n|\\r|\\n", " ");	%>
	//alert("TRANSFUSSION");
							document.getElementById("transfusion").value	 =	"<%=str10%>";
							//getConditionDisc();
	  <%				} %>
	 <%	  if(dischargeBean.getOperativeNoteDesc()!=null){  
String str11 = dischargeBean.getOperativeNoteDesc().replaceAll("\\r\\n|\\r|\\n", " ");	 %>
							document.getElementById("operativeNotedetailImpl").value	 =	'<%=str11%>';//getOperativeNoteDesc();
	  <%				} %>
	<%	   if(dischargeBean.getDamaDischarge()!=null){  
String str12 = dischargeBean.getDamaDischarge().replaceAll("\\r\\n|\\r|\\n", " ");	%>
							document.getElementById("damaDischarge").value	 =	'<%=str12%>';
							//getDamaDischarge();
	  <%				} %>
	<%	   if(dischargeBean.getDietSpecified()!=null){   
	String str13 = dischargeBean.getDietSpecified().replaceAll("\\r\\n|\\r|\\n", " ");	%>
							document.getElementById("dietSpecified").value	 =	'<%=str13%>';
							//dietSpecified();
	  <%				} %>
	  <%	 if(dischargeBean.getReview()!=null){   
	  String str14 = dischargeBean.getReview().replaceAll("\\r\\n|\\r|\\n", " ");
	  %>
							document.getElementById("review").value	 =	'<%=str14%>';
							//getReview();
	  <%				} %>
	 <%	  if(dischargeBean.getOperativeNoteDesc()!=null){   
	 String str15 = dischargeBean.getOperativeNoteDesc().replaceAll("\\r\\n|\\r|\\n", " ");
	 %>
							document.getElementById("operativeNotedetailImpl").value	 =	'<%=str15%>';//getOperativeNoteDesc();
	  <%				} %>	
			<%	} %>
		
		<%	if(request.getAttribute("dischargeSummaryDisplay")!=null){
				DischargeSummaryNewTbl dsntbl= new DischargeSummaryNewTbl();
				dsntbl =(DischargeSummaryNewTbl)request.getAttribute("dischargeSummaryDisplay"); 
				EpisodeDetailsTbl epForm=dsntbl.getEpisodeDetailsTbl();%>
					 document.getElementById("visit").innerHTML				=	'<%=epForm.getEpisodeId()%>';
					 document.getElementById("episodeId").value					=	'<%=epForm.getEpisodeId()%>';
					document.getElementById("episodeType").value					=	'<%=epForm.getEpisodeType()%>';	
				 <%		if(epForm.getMasterBedTbl()!=null){%>
						 document.getElementById("bedId").value = '<%=epForm.getMasterBedTbl().getBedId()%>';
			 <%		}

System.out.println("name*****"+dsntbl.getPatientDetailsTbl().getPatientId());
PatientDetailsTbl pdtbl =null;
if(epForm.getEpisodeId()!=null && dsntbl.getPatientDetailsTbl().getPatientId()!=null){
	pdtbl=(PatientDetailsTbl)util.getObjectWithOneResult("PatientDetailsTbl","patientId",dsntbl.getPatientDetailsTbl().getPatientId(),0,0l);
}
if(pdtbl!=null){
	epForm.setPatientDetailsTbl(pdtbl);
}		 
			  if(epForm.getPatientDetailsTbl()!=null) {
			   String imagePath=	epForm.getPatientDetailsTbl().getPatientImagePath();
						 String patFullName ="";
						 patFullName = util.getPatientFullName(epForm.getPatientDetailsTbl());%>
						 document.getElementById("patId").innerHTML		=	'<%=epForm.getPatientDetailsTbl().getPatientId()%>';
						 document.getElementById("patientId").value				=	'<%=epForm.getPatientDetailsTbl().getPatientId()%>';
						 document.getElementById("patName").innerHTML		=	'<%=patFullName%>';
						 
						 //Rahiman added here

<%if(epForm.getDischargeSummaryLinked() != null  && epForm.getDischargeSummaryLinked().equals("true")) { %>

document.getElementById('BooleanFlag').value='<%=epForm.getDischargeSummaryLinked()%>';
document.getElementById('adbmM2DS').disabled=true;
document.getElementById('adbmM2DS').checked=true;
<%}else{%>
document.getElementById('BooleanFlag').value='<%=epForm.getDischargeSummaryLinked()%>';
document.getElementById('adbmM2DS').disabled=false;
<%}%>

<%String abhaName = "";
if(epForm.getPatientDetailsTbl().getFirstName()!=null){
						abhaName = epForm.getPatientDetailsTbl().getFirstName();
					}if(epForm.getPatientDetailsTbl().getMiddleName()!=null){
						abhaName = abhaName+" "+epForm.getPatientDetailsTbl().getMiddleName();
					}if(epForm.getPatientDetailsTbl().getLastName()!=null){
						abhaName = abhaName+" "+epForm.getPatientDetailsTbl().getLastName();
					}%>	
					document.getElementById("abhaName").value="<%=abhaName%>";
					
//Rahiman Ended here
						 
						 
			<%  if(epForm.getPatientDetailsTbl().getDob() != null) { %>
							
			 <%			}  
			   String admittingDoctorFullName = "";
						if(epForm.getEmpDetailsTbl() != null) { 
							 admittingDoctorFullName = util.getDoctorFullName(epForm.getEmpDetailsTbl());%>
							 document.getElementById("admittingDoctor").innerHTML		=	'<%=admittingDoctorFullName%>';
			 <%			}	%>
			  
			<%  if(epForm.getGeneratedDate()!= null) { %>
							 document.getElementById("dateOfAdmission").innerHTML		=	'<%=sdfv.format(epForm.getGeneratedDate())%>';
							 document.getElementById("admDate").value				=	'<%=sdfv.format(epForm.getGeneratedDate())%>';
			 <%			}	
			 String age1="";
			 SimpleDateFormat sdfGen 	= 	new SimpleDateFormat(util.getDateFormat());
			 String str1 = util.convertDatetoAgeForClosedEncounters(sdfGen.format(epForm.getPatientDetailsTbl().getDob()),epForm.getGeneratedTime());
								if(str1.equals("")){
									str1 = "0 Days";
								}else{
									String[] splited = str1.split("\\s+");//Split the string by Spaces
									if(splited.length>=2){
										age1	=	splited[0]+" "+splited[1];
									}else {
										age1	=	"0 Yrs";
									}	
								}%>
								var dateSplit= "<%=epForm.getPatientDetailsTbl().getDob()%>";
								dateSplit = dateSplit.split('-');
//alert(dateSplit[0]);
document.getElementById("FullYear").value		=	dateSplit[0];
								document.getElementById("years").innerHTML		=	'<%=age1%>';
			 
			  
			   document.getElementById("gender").innerHTML			=	'<%=epForm.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()%>';
			   
			   //abha address and number added start here 
			<% if(epForm.getPatientDetailsTbl().getAbhaNumber()!=null){%>
								//fName	=	epiBean.getPatientDetailsTbl().getAbhaNumber();
					document.getElementById("abhaNumber").innerHTML		= '<%=epForm.getPatientDetailsTbl().getAbhaNumber()%>';
							<%} %>
<% if(epForm.getPatientDetailsTbl().getAbhaAddress()!=null){%>
								//fName	=	epiBean.getPatientDetailsTbl().getAbhaNumber();
					document.getElementById("abhaAddress").innerHTML		= '<%=epForm.getPatientDetailsTbl().getAbhaAddress()%>';
							<%} %>
<%			if(epForm.getPatientDetailsTbl().getMobile()!=null){%>
						document.getElementById("mobileAppend").value =	'<%=epForm.getPatientDetailsTbl().getMobile()%>';
						<%} %>
			//abha address and number added end here 
			   
			   
			   <%
			   BookBedTbl bbtbl =(BookBedTbl)util.getObjectWithOneResult("BookBedTbl", "episodeDetailsTbl.episodeId", epForm.getEpisodeId(), 0, 0);
			   %>
			   
			   <%if(bbtbl!=null){%>
				document.getElementById("bedNameView").innerHTML			=	'<%=bbtbl.getMasterBedTbl().getBedName()%>';			
				document.getElementById("nursingStationView").innerHTML		=	'<%=bbtbl.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationDesc()%>';
			   <%}%>
			<%  if(epForm.getPatientDetailsTbl().getMasterBloodGroupTbl() != null){%>
							 document.getElementById("bloodGroup").innerHTML		=	'<%=epForm.getPatientDetailsTbl().getMasterBloodGroupTbl().getBloodGroupDesc()%>';
			 <%			}  
			  if(epForm.getPatientDetailsTbl().getPhotoIdCard() != null) {
							 byte[] patIdCardImage;
							 patIdCardImage=Base64.encodeBase64(epForm.getPatientDetailsTbl().getPhotoIdCard());%>
							document.getElementById('imagePath').style.display='block';
							 createThumbNailForPhoto('<%=new String(patIdCardImage)%>')
			 <%			}else{
			   if(epForm.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equalsIgnoreCase("Female")) {  %>
								document.getElementById("pic").innerHTML	=	'<img src="images/femaleImage.jpeg" alt="Photo" width="60" height="60" />';
								 photoCard.setAttribute("src", "images/femaleImage.jpeg");
			 <%				} else {%>
								 photoCard.setAttribute("src", "images/maleImage.jpeg");
			 <%				}
						 } 
						 String doctorFullName = "";
						 if(epForm.getEmpDetailsTbl()!=null){
							 doctorFullName = util.getDoctorFullName(epForm.getEmpDetailsTbl());%>
							 document.getElementById("doctor").innerHTML				=	'<%=doctorFullName%>';
							 document.getElementById("consDoctorId").value			=	'<%=epForm.getEmpDetailsTbl().getEmployeeId()%>'
							 document.getElementById("consDoctorName").value			=	'<%=doctorFullName%>';
			 <%			} 
			 if(epForm.getMasterDepartmentTbl()!=null){%>
							 document.getElementById("speciality").innerHTML				=	'<%=epForm.getMasterDepartmentTbl().getDepartmentDesc()%>';		
			 <%			} 
			 if(epForm!=null && epForm.getEpisodeType()!=null){
						System.out.println("ep"+epForm.getBedName());%>
							 
					 <%	}  %>
					<%}%>
					
				<%	if(request.getAttribute("buttonText")!=null && !request.getAttribute("buttonText").equals("")){  
					 if(bean.getDischargeType()!=null){ %>
					// alert("Hiii"+'<%=dischargeBean.getDischargeDesc() %> ');
						 $("select[name='dischargeType'] option[value='<%=dischargeBean.getDischargeDesc() %> ']").attr("selected", true);
						// $("select[name='dischargeType'] option[value!='<%=dischargeBean.getDischargeDesc() %> ']").attr("disabled", true);
			 <%		}if(bean.getDischargeStatus()!=null) { %>
						 $("select[name='dischargeStatus'] option[value='<%=bean.getDischargeStatus() %>']").attr("selected", true);
						 $("select[name='dischargeStatus'] option[value!='<%=bean.getDischargeStatus() %>']").attr("disabled", true);
			 <%		}%>
					// document.getElementById('cancel').style.display='table-row'
					 //document.getElementById('reason').style.display='table-row'
					<%}
					if(bean!=null && bean.getDeathDate()!=null){ %>
					 document.getElementById("deathDate1").value = '<%=sdfv.format(bean.getDeathDate())%>';
					 document.getElementById('deathDateAndTimeRow').style.display='table-row';
					 document.getElementById("deathDate1").disabled = true;
			 <%	}  %>
				<% if(bean!=null && bean.getDeathTime()!=null){%>
					 document.getElementById("deathTime1").value = '<%=new SimpleDateFormat("HH:mm").format(bean.getDeathTime())%>';
					 document.getElementById('deathDateAndTimeRow').style.display='table-row';
					 document.getElementById("deathTime1").disabled = true;
		 <%	}	%>
				<% if(bean!=null && bean.getCauseOfDeath()!=null){	
				 String causeOfDeath	=	"";
					 causeOfDeath = bean.getCauseOfDeath().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");%>
					var causeOfDeath1 = "<%=causeOfDeath%>";
					while(causeOfDeath1.contains('br/>')) {
					while(causeOfDeath1.indexOf('<br/>') != -1) {	
						 causeOfDeath1 = causeOfDeath1.replace('<br/>', '\n');
					 }
					 document.getElementById("causeOfDeath").value = causeOfDeath1;
					 document.getElementById("causeOfDeath").disabled = true;
					 document.getElementById('causeOfDeathRow').style.display='table-row';					 
					}
					
				<%}%>
					
			<%		}   %>
					
			if(document.getElementById("abhaAddress").innerHTML =='' || document.getElementById("abhaNumber").innerHTML =='' ){
						document.getElementById('adbmM2DS').style.display="none";
						document.getElementById('linkAbha').style.display="none";
						
					}else{
						document.getElementById('adbmM2DS').style.display="inline-block";
						document.getElementById('linkAbha').style.display="inline-block";
					} 		
			 
					 });  			
		
		//hari
		
	//	function getData(value);
		
		
			
			<!-- //1871 to tll upto here -->
			function iCDSearchS(){
				
							var url='ICDSearchSFS.jsp?purpose=icsdesc';
							window.open(url,'123','scrollbars=yes;dialogWidth:1300; dialogHeight:650;');
			}
			
			function createThumbNailForPhoto(imag){
				imag = 'data:image/png;base64,'+imag;
				photoCard.setAttribute("src", imag);
			}
			
			function fetchData1(){
									
									$.ajax({
										type: "POST",
										url: "ajaxAction.do?dispatch=getPatientFinalDiag&patientId="+document.getElementById("patientId").value+"&episodeId="+document.getElementById("episodeId").value,
										dataType:"json",
										success: function(data){
										//alert("FinalDiag......"+data);
										if(data.Messages){
										document.getElementById("finaldig").value=data.Messages.digDescription;
										}else{
										jQuery.blockUI( { 
											theme:     true, 
											title:    'Discharge summary', 
											message:  'No Data found', 
											timeout:   2000 
										});
										 }
										 }
									});
			}
						function fetchData2(){
									
									$.ajax({
										type: "POST",
										url: "ajaxAction.do?dispatch=getPatientFinalDiag&patientId="+document.getElementById("patientId").value+"&episodeId="+document.getElementById("episodeId").value,
										dataType:"json",
										success: function(data){
										//alert("ICD......"+data);
										if(data.Messages){
										
										//document.getElementById("finaldig").value=data.Messages.digDescription;
										document.getElementById("icsdesc").value=data.Messages.icdCodeLongDesc;
										}else{
										jQuery.blockUI( { 
											theme:     true, 
											title:    'Discharge summary', 
											message:  'No Data found', 
											timeout:   2000 
										});
										 }
										 }
									});
			}		
			function fetchData3(){
												
				$.ajax({
					type: "POST",
					url: "ajaxAction.do?dispatch=getComplaintAtTheTimeOfAdmission&patientId="+document.getElementById("patientId").value+"&episodeId="+document.getElementById("episodeId").value,
					dataType:"json",
					success: function(data){
					//alert("Complaints......"+data);
					if(data.Messages){
					
					//document.getElementById("finaldig").value=data.Messages.digDescription;
					document.getElementById("complaintadmin").value=data.Messages.chiefComplaintDesc;
					}else{
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Discharge summary', 
						message:  'No Data found', 
						timeout:   2000 
					});
					 }
					 }
				});
						}	
			function fetchData4(){
												
				$.ajax({
					type: "POST",
					url: "ajaxAction.do?dispatch=getPastHistory&patientId="+document.getElementById("patientId").value+"&episodeId="+document.getElementById("episodeId").value,
					dataType:"json",
					success: function(data){
					//alert("PAST HISTORY......"+data);
					if(data.Messages){
					document.getElementById("pastHistory").value=data.Messages.description;
					}else{
					//alert("data.Messages.description......"+data.Messages.description);
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Discharge summary', 
						message:  'No Data found', 
						timeout:   2000 
					});
					 }
					 }
				});
						}	
				function fetchData5(){
				$.ajax({
					type: "POST",
					url: "ajaxAction.do?dispatch=getHistoryOfAllergy&patientId="+document.getElementById("patientId").value+"&episodeId="+document.getElementById("episodeId").value,
					dataType:"json",
					success: function(data){
					//alert("HISTORY OF ALLERGY......"+data);
					if(data.Messages){
					document.getElementById("historyOfAllergy").value=data.Messages.discription;
					}else{
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Discharge summary', 
						message:  'No Data found', 
						timeout:   2000 
					});
					 }
					 }
				});
						}	
				function fetchData6(){
				$.ajax({
					type: "POST",
					url: "ajaxAction.do?dispatch=getProcedure&patientId="+document.getElementById("patientId").value+"&episodeId="+document.getElementById("episodeId").value,
					dataType:"json",
					success: function(data){
					//alert("Procudure DONE......"+data);
					if(data.Messages){
					document.getElementById("procudure").value=data.Messages.procedureDone;
					}else{
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Discharge summary', 
						message:  'No Data found', 
						timeout:   2000 
					});
					 }
					 }
				});
						}	
			function fetchData7(){					
				$.ajax({
					type: "POST",
					url: "ajaxAction.do?dispatch=getProcedure&patientId="+document.getElementById("patientId").value+"&episodeId="+document.getElementById("episodeId").value,
					dataType:"json",
					success: function(data){
					//alert("Operative NOTES......"+data);
					if(data.Messages){
					document.getElementById("operativeNotedetailImpl").value=data.Messages.operativeSteps;
					}else{
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Discharge summary', 
						message:  'No Data found', 
						timeout:   2000 
					});
					 }
					 }
				});
						}	
	function fetchData8(){
	$.ajax({
		type: "POST",
		url: "ajaxAction.do?dispatch=getVitals&patientId="+document.getElementById("patientId").value+"&episodeId="+document.getElementById("episodeId").value,
		dataType:"json",
		success: function(data){
		//alert("Vitals......"+data);
		if(data.Messages){
		console.log(data.Messages)
		a="";
		for(i=0;i<data.Messages.length;i++){
		if(a==""){
		a = "bpSbp:"+data.Messages[i].bpSbp+" bpDbp:"+data.Messages[i].bpDbp +  " heartRate:"+data.Messages[i].heartRate +  " pulseRate:"+data.Messages[i].pulseRate + " temperature:"+data.Messages[i].temperature;
		//alert( "bpSbp:"+data.Messages[i].bpSbp+" bpDbp:"+data.Messages[i].bpDbp +  " heartRate:"+data.Messages[i].heartRate +  " pulseRate:"+data.Messages[i].pulseRate + " temperature:"+data.Messages[i].temperature);
		}else{
		a = a+" bpSbp:"+data.Messages[i].bpSbp+" bpDbp: "+data.Messages[i].bpDbp+" heartRate: "+data.Messages[i].heartRate+" pulseRate: "+data.Messages[i].pulseRate+" temperature: "+data.Messages[i].temperature;
		}
		}
		document.getElementById("vitalsOnAdmission").value=a
		}else{
		jQuery.blockUI( { 
			theme:     true, 
			title:    'Discharge summary', 
			message:  'No Data found', 
			timeout:   2000 
		});
		 }
		 }
	});
}

var count = 0;
var desc1 = "";
			function GetICDValueFromChild(id,purpose,code,desc) {
			//alert(id+"------"+purpose+"----------"+code+"------"+desc);
				 if(purpose  =="finDiag"){
					document.getElementById("finaldig").value=id;
					//document.getElementById("finalDiagnosis").value=code;
					//document.getElementById("finaldesc").value=desc;
				} else if(purpose  =="icsdesc"){
					//document.getElementById("icsdesc").value=id;
					//document.getElementById("icsdesc").value=code;
					if(desc1==""){
						count = 1;
						desc1 = count+") "+code+"-"+desc
					}else{
						count = count+1;
						desc1 = desc1+"\n"+count+") "+code+"-"+desc
					}
					if(desc1!=""){
					document.getElementById("icsdesc").value=desc1;
					}
				}
				
			}
			//Click to view Result 
			$('#resultsView').live('click', function (event) {
			var url='resultsFullView.jsp?patientId='+document.getElementById('patientId').value+'&episodeId='+document.getElementById('episodeId').value;
			var targetWin = window.open(url,'123','scrollbars=yes;dialogWidth:700; dialogHeight:600; dialogLeft:150px; dialogTop:70px;');
		});
		//click to radiology 
		
		function getData(value){
		//alert(value);
		 if (value=="ds") {
		var dischargeTypevalue = getUrlVars()["dischargeType"];
			if (dischargeTypevalue="Deceased") {
			alert(dischargeTypevalue);
			} 
		}
		
		//alert("out side if");
		var tNoteEqual = value.toUpperCase() === "tNote".toUpperCase();
		var dischargeSummaryEqual = value.toUpperCase() === "dischargeSummary".toUpperCase();
		var domaEqual = value.toUpperCase() === "doma".toUpperCase();
		var dsEqual = value.toUpperCase() === "ds".toUpperCase();
		// this code write for if u want to change from one discharge type to transfer,DeathSummary&Dama for cleaned data on TextArea
		document.getElementById('finaldig').value="";
		document.getElementById('icsdesc').value="";
		document.getElementById('complaintadmin').value="";
		document.getElementById('pastHistory').value="";
		document.getElementById('physicaladmin').value="";
		document.getElementById('historyOfAllergy').value="";
		document.getElementById('tempbaseresult').value="";
		document.getElementById('inHospCourse').value="";
		document.getElementById('procudure').value="";
		document.getElementById('refDoctors').value="";
		document.getElementById('transfusion').value="";
		document.getElementById('operativeNotedetailImpl').value="";
		document.getElementById('conditionDisc').value="";
		document.getElementById('damaDischarge').value="";
		document.getElementById('conditionTransfer').value="";
		document.getElementById('dietSpecified').value="";
		document.getElementById('foodDrugInteraction').value="";
		document.getElementById('review').value="";
		document.getElementById('vitalsOnAdmission').value="";
		document.getElementById('timeDateCriticalSituation').value="";
		document.getElementById('declaredToBeCritical').value="";
		document.getElementById('furMngtAftDeclCritical').value="";
		document.getElementById('terminalResuscitation').value="";
		document.getElementById('caseSummary').value="";
		document.getElementById('causeOfDeathCertificate').value="";
		
		if(tNoteEqual){
			//alert("in if---");
			$("#ihcTNote").hide();
			$("#dama").hide();
			$("#disch").hide();
			$("#dischtranfer").show();
			$("#fdi").hide();
			$("#codc").hide();
			$("#cases").hide();
			$("#terminal").hide();
			$("#fmadc").hide();
			$("#wdtbc").hide();
			$("#tdcos").hide();
			$("#voa").hide();
			$("#serviceDisplay").show();
			$("#serviceDisplay2").show();
			$("#final").show();
			$("#icd").show();
			$("#cattoa").show();
			$("#phs").show();
			$("#hol").show();
			$("#pfta").show();
			$("#tbs").show();
			$("#proceed").show();
			$("#rftd").show();
			$("#tfn").show();
			$("#ondi").show();
			$("#dischtranfer").show();
			$("#dsd").show();
			$("#rev").show();
		}else if(dischargeSummaryEqual){
			//alert("in if---");
			$("#ihcTNote").show();
			$("#dama").hide();
			$("disch").show();
			$("#dischtranfer").hide();
			$("#fdi").hide();
			$("#codc").hide();
			$("#cases").hide();
			$("#terminal").hide();
			$("#fmadc").hide();
			$("#wdtbc").hide();
			$("#tdcos").hide();
			$("#voa").hide();
			$("#serviceDisplay").show();
			$("#serviceDisplay2").show();
			$("#final").show();
			$("#icd").show();
			$("#cattoa").show();
			$("#phs").show();
			$("#hol").show();
			$("#pfta").show();
			$("#tbs").show();
			$("#proceed").show();
			$("#rftd").show();
			$("#tfn").show();
			$("#ondi").show();
			$("#disch").show();
			$("#dsd").show();
			$("#rev").show();
		}else if(domaEqual){
			//alert("in if---");
			$("#final").show();
			$("#icd").show();
			$("#cattoa").show();
			$("#phs").show();
			$("#hol").show();
			$("#pfta").show();
			$("#tbs").show();
			$("#ihcTNote").show();
			$("#proceed").show();
			$("#rftd").show();
			$("#tfn").show();
			$("#ondi").show();
			$("#dama").show();
			$("#dsd").show();
			$("#rev").show();
			$("#disch").hide();
			$("#dischtranfer").hide();
			$("#fdi").hide();
			$("#codc").hide();
			$("#cases").hide();
			$("#terminal").hide();
			$("#fmadc").hide();
			$("#wdtbc").hide();
			$("#tdcos").hide();
			$("#voa").hide();
			$("#serviceDisplay").show();
			$("#serviceDisplay2").show();
			
		}else if(dsEqual){
			$("#dama").hide();
			$("#phs").hide();
			$("#final").hide();
			$("#phs").hide();
			$("#hol").hide();
			$("#proceed").hide();
			$("#tfn").hide();
			$("#ondi").hide();
			$("#disch").hide();
			$("#dsd").hide();
			$("#rev").hide();
			$("#ihcTNote").hide();
			$("#tbs").hide();
			$("#pfta").hide();
			$("#serviceDisplay").hide();
			$("#serviceDisplay2").hide();
			$("#dischtranfer").hide();
			$("#codc").show();
			$("#cases").show();
			$("#terminal").show();
			$("#fmadc").show();
			$("#wdtbc").show();
			$("#tdcos").show();
			$("#voa").show();
		}
		}
		//bimal
  function displayStatus() {
	self.close();
 }
 function displayStatus1() {
	self.close();
 }
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper" style="overflow:unset !important;background-image:none !important;" >
			
				<form name="searchForm" id="searchForm" action="searchDischargeSummaryNew.do" method="post">
					<table width="100%">
						<tr>
							<td>
								<div id="patientBanner" class="patientBanner">
									<table width="100%" border="0" cellspacing="0" cellpadding="0" class="ptBannerTxtClr">
										<tr>
											<td width="10%">Patient Name</td>
											<td width="25%">:&nbsp;&nbsp;<strong><label id="patName" value=""></label></strong></td>
											<td width="10%">Patient ID</td>
											<td width="20%">:&nbsp;&nbsp;<strong><label id="patId" value=""></label></strong></td>
											<td width="10%">Encounter ID</td>
											<td width="25%">:&nbsp;&nbsp;<strong><label id="visit" value=""></label></strong></td>
											<td width="20%" rowspan="3" align="right"><div ><img id="photoCard" width="60" height="60"></div></td>
										</tr>
										<tr>
											<td>Age</td>
											<td>:&nbsp;&nbsp;<strong><label id="years" value=""></label></strong></td>
											<td>Gender </td>
											<td>:&nbsp;&nbsp;<strong><label id="gender" value=""></label></strong></td>
											<td>Blood Group</td>
											<td>:&nbsp;&nbsp;<strong><label id="bloodGroup" value=""></label></strong></td>
											<td></td>
										</tr>
										<tr>
											<td>Speciality</td>
											<td>:&nbsp;&nbsp;<strong><label id="speciality" value=""></label></strong></td>
											<td>Attending Doctor</td>
											<td>:&nbsp;&nbsp;<strong><label id="doctor" value=""></label></strong></td>
											<td>Admitting Doctor</td>
											<td>:&nbsp;&nbsp;<strong><label id="admittingDoctor" value=""></label></strong></td>
											<td></td>
										</tr>
										<tr>
											<td>Date of Admission</td>
											<td>:&nbsp;&nbsp;<strong><label id="dateOfAdmission" value=""></label></strong></td>
											<td>Nursing Station</td>
											<td>:&nbsp;&nbsp;<strong><label id="nursingStationView" value=""></label></strong></td>
											<td>Bed</td>
											<td>:&nbsp;&nbsp;<strong><label id="bedNameView" value=""></label></strong></td>
											
											<td></td>
										</tr>
										<tr>
										<td align="left">ABHA Address</td>
													<td align="left">:&nbsp;&nbsp;<strong><label id="abhaAddress" name="abhaAddress"></label></strong>
													<input type="hidden" id="mobileAppend" name="mobileAppend">
													</td>
													<td align="left">ABHA Number</td>
													<td align="left">:&nbsp;&nbsp;<strong><label id="abhaNumber" name="abhaNumber"></label></strong></td>
									</tr>
										
									</table>
								</div>
								<div id="patientbannerRight" class="patientbannerRight"></div>
							</td>
						</tr>
					</table>	
					<table>
						<input type="hidden" name="patientId" id="patientId"/>
						<input type="hidden" id="episodeId"  name="episodeId" />	
						<input type="hidden" id="bedId" name="bedId"/>
						<input type="hidden" id="dischargeId" name="dischargeId"/>
						<input type="hidden" id="newDischargeSummaryId" name="newDischargeSummaryId"/>
						<input type="hidden" id="admDate"  name="admDate" />
						<input type="hidden"  name="consDoctorName" id="consDoctorName"/>
						<input type="hidden"  name="consDoctorId" id="consDoctorId"/>
						<input type="hidden" id="FullYear" name="FullYear"/>
						</tr>
					</table>
					<div style="" id="titletxt"><h2>SUMMARY TYPE : <span class="mandatory">*
					<select name="dischargeType" id="dischargeType"   class="input_field_mdropdown validate[required]" onchange="getData(this.value)">
									<option value="">Select</option>
									<option value="dischargeSummary">Discharge Summary</option>
									<option value="tNote">Transfer Note</option>
									<option value="doma">Discharge on Medical Advice</option>
									<option value="ds">Death Summary</option>
								</select>
					</span></td></h2>
					</div>
					<br>
				<div class="wrapperTable">
					<table width="auto" border="0" cellpadding="5" cellspacing="0px" style="padding:20px;  ">
					
												<tr style="padding:20px;" id="final"name="final"style="visibility:hidden">
													<td align="left" valign="middle" width="auto"><h4>FINAL DIAGNOSIS:</h4></td>
													
										<td>
												<textarea  id="finaldig" name="finaldig" style="text-transform:capitalize;" class="input_field_medium " maxlength="4999"/ ></textarea>
										</td>
												
														<td align="left" valign="top" width="auto" ><input type="button" id="filter" name="filter" value="Fetch Data"  onCLick="fetchData1()"/></td>													
												</tr>
												<tr style="padding:20px;" "id="icd" name="icd" style="visibility:hidden">
													<td align="left" valign="middle" width="auto"><h4>ICD DESCRIPTION:</h4></td>
													<td>
														<textarea  id="icsdesc" name="icsdesc" style="text-transform:capitalize;" class="input_field_medium " maxlength="4999"/ ></textarea>
													</td>
													<td align="left" valign="top" width="auto" ><input type="button" id="filter" name="filter" value="Fetch Data"  onCLick="fetchData2()"/></td>													
													<td align="left" valign="top" width="auto"><input type="button" id="filterOne" name="filterOne" value="Search ICD"  onCLick="iCDSearchS()"/></td>
													<!--<div dir="ltr" class="codeSnippetContainerTabSingle"><a>Search ICD</a><a id="afocus" href="javascript:iCDSearchSFS(); "></a></div>-->
												</tr>
												
												<tr style="padding:20px;" "id="cattoa" name="cattoa" style="visibility:hidden">
													<td align="left" valign="middle" width="auto"><h4>COMPLAINT AT THE TIME OF ADMISSION :</h4></td>
													<td>
														<textarea  id="complaintadmin" name="complaintadmin" style="text-transform:capitalize;" class="input_field_medium " maxlength="4999"/ ></textarea>
													</td>
													
													<td align="left" valign="top" width="auto" ><input type="button" id="filter" name="filter" value="Fetch Data"  onCLick="fetchData3()"/></td>													
													<!--	<td align="left" valign="top" width="auto"><button>Fetch Data</button></td>		-->										
												</tr>
												<tr style="padding:20px;" id="phs" name="phs" style="visibility:hidden">
													<td align="left" valign="middle" width="auto"><h4>PAST HISTORY :</h4></td>
													<td>
														<textarea  id="pastHistory" name="pastHistory" style="text-transform:capitalize;" class="input_field_medium " maxlength="4999"/ ></textarea>
													</td>
													<td align="left" valign="top" width="auto" ><input type="button" id="filter" name="filter" value="Fetch Data"  onCLick="fetchData4()"/></td>													
														
												</tr>
												<tr style="padding:20px;" id="hol" name="hol"style="visibility:hidden">
													<td align="left" valign="middle" width="auto"><h4>HISTORY OF ALLERGY :</h4></td>
													<td>
														<textarea  id="historyOfAllergy" name="historyOfAllergy" style="text-transform:capitalize;" class="input_field_medium " maxlength="4999"/ ></textarea>
													</td>
													<td align="left" valign="top" width="auto" ><input type="button" id="filter" name="filter" value="Fetch Data"  onCLick="fetchData5()"/></td>													
														
												</tr>
												<tr style="padding:20px;" id="pfta" name="pfta" style="visibility:hidden">
													<td align="left" valign="middle" width="auto"><h4>PHYSICAL FINDING AT THE TIME OF ADMISSION:</h4></td>
													<td>
														<textarea  id="physicaladmin" name="physicaladmin" style="text-transform:capitalize;" class="input_field_medium " maxlength="4999"/ ></textarea>
													</td>										
												</tr>
											<tr style="padding:20px;" id="tbs" name="tbs"style="visibility:hidden">
													<td align="left" valign="middle" width="auto"><h4>TREATMENT AND INVESTIGATIONS DONE:</h4></td>
													<td>
														<textarea  id="tempbaseresult" name="tempbaseresult" style="text-transform:capitalize;" class="input_field_medium " maxlength="4999"/ ></textarea>
													</td>
											<td><a href="#labResultsTreeView" id="resultsView"> Click to View Result</a></td>	
											<td><a href="javascript:radResult()" id="radResult">Click to View Radiology Result</a></td>														
											</tr>
												<tr style="padding:20px;" id="ihcTNote" name="ihcTNote" style="visibility:hidden">
													<td align="left" valign="middle" width="auto"><h4>IN HOSPITAL COURSE:</h4></td>
													<td>
														<textarea  id="inHospCourse" name="inHospCourse" style="text-transform:capitalize;" class="input_field_medium " maxlength="4999"/ ></textarea>
													</td>											
												</tr>
												<tr style="padding:20px;" id="proceed"name="proceed" style ="visibility:hidden">
													<td align="left" valign="middle" width="auto"><h4>PROCEDURE:</h4></td>
													<td>
														<textarea  id="procudure" name="procudure" style="text-transform:capitalize;" class="input_field_medium " maxlength="4999"/ ></textarea>
													</td>	
												<td align="left" valign="top" width="auto" ><input type="button" id="filter" name="filter" value="Fetch Data"  onCLick="fetchData6()"/></td>																										
												</tr>
												
												<tr style="padding:20px;" id="rftd"name="rftd" style ="visibility:hidden">
													<td align="left" valign="middle" width="auto"><h4>REFFERED TO DOCTOR(S):</h4></td>
													<td>
														<textarea  id="refDoctors" name="refDoctors" style="text-transform:capitalize;" class="input_field_medium " maxlength="4999"/ ></textarea>
													</td>
												</tr>
												<tr style="padding:20px;"id="tfn"name="tfn"style="visibility:hidden">
													<td align="left" valign="middle" width="auto"><h4>TRANSFUSSION:</h4></td>
													<td>
														<textarea  id="transfusion" name="transfusion" style="text-transform:capitalize;" class="input_field_medium " maxlength="4999"/ ></textarea>
													</td>
												</tr>
												<tr style="padding:20px;" id="ondi"name="ondi" style="visibility:hidden">
													<td align="left" valign="middle" width="auto"><h4>OPERATIVE NOTES WITH DATE & DETAILS OF IMPLANTS:</h4></td>
													<td>
														<textarea  id="operativeNotedetailImpl" name="operativeNotedetailImpl" style="text-transform:capitalize;" class="input_field_medium " maxlength="4999"/ ></textarea>
													</td>
												<td align="left" valign="top" width="auto" ><input type="button" id="filter" name="filter" value="Fetch Data"  onCLick="fetchData7()"/></td>													
												</tr>
												<tr style="padding:20px;" id="dama" name="dama" style="visibility:hidden"> 
													<td align="left" valign="middle" width="auto"><h4>CONDITION AT THE TIME OF DAMA:</h4></td>
													<td>
														<textarea  id="conditionDisc" name="conditionDisc" style="text-transform:capitalize;" class="input_field_medium " maxlength="4999"/ ></textarea>
													</td>
												</tr> 
												<tr style="padding:20px;" id="disch" id="disch" name="disch" style="visibility:hidden">
													<td align="left" valign="middle" width="auto"><h4>CONDITION AT THE TIME OF DISCHARGE:</h4></td>
													<td>
														<textarea  id="damaDischarge" name="damaDischarge" style="text-transform:capitalize;" class="input_field_medium " maxlength="4999"/ ></textarea>
													</td>
												</tr>
												<tr style="padding:20px;" id="dischtranfer" name="dischtranfer" style="visibility:hidden">
													<td align="left" valign="middle" width="auto"><h4>CONDITION AT THE TIME OF TRANSFER:</h4></td>
													<td>
														<textarea  id="conditionTransfer" name="conditionTransfer" style="text-transform:capitalize;" class="input_field_medium " maxlength="4999"/ ></textarea>
													</td>
												</tr>
												<tr style="padding:20px;" id="dsd" name="dsd" style="visibility:hidden">
													<td align="left" valign="middle" width="auto"><h4>DIET SPECFIED:</h4></td>
													<td>
														<textarea  id="dietSpecified" name="dietSpecified" style="text-transform:capitalize;" class="input_field_medium " maxlength="4999"/ ></textarea>
													</td>
												</tr>
												<tr style="padding:20px;" id="fdi" name"fdi" style="visibility:hidden">
													<td align="left" valign="middle" width="auto"><h4>FOOD-DRUG INTERACTION:</h4></td>
													<td>
														<textarea  id="foodDrugInteraction" name="foodDrugInteraction" style="text-transform:capitalize;" class="input_field_medium " maxlength="4999"/ ></textarea>
													</td>
												</tr>
												<tr style="padding:20px;"id="rev" name="rev" style="visibility:hidden">
													<td align="left" valign="middle" width="auto"><h4>REVIEW :</h4></td>
													<td>
														<textarea  id="review" name="review" style="text-transform:capitalize;" class="input_field_medium " maxlength="4999" / ></textarea>
													</td>
												</tr>
												<!-- <tr>
												<td>
												<h4>DISCHARGE TYPE : <span class="mandatory">*
												<select  style='position:relative;left:238px'>
																<option value="">Select</option>
																<option value="N">N</option>
																<option value="R">R</option>
															</select>
												</span></td></h4>
												</tr> -->
											
												<tr style="padding:20px;" id="voa" name="voa" style="visibility:hidden">
													<td align="left" valign="middle" width="auto"><h4>VITALS ON ADMISSION :</h4></td>
													<td>
														<textarea  id="vitalsOnAdmission" name="vitalsOnAdmission" style="text-transform:capitalize;" class="input_field_medium " maxlength="4999"/ ></textarea>
													</td>
												<td align="left" valign="top" width="auto" ><input type="button" id="filter" name="filter" value="Fetch Data"  onCLick="fetchData8()"/></td>													
												</tr>
												<tr style="padding:20px;" id="tdcos" name="tdcos" style="visibility:hidden">
													<td align="left" valign="middle" width="auto"><h4>TIME/DATE OF CRITICAL SITUATION :</h4></td>
													<td>
														<textarea  id="timeDateCriticalSituation" name="timeDateCriticalSituation" style="text-transform:capitalize;" class="input_field_medium " maxlength="4999"/ ></textarea>
													</td>
												</tr>
												<tr style="padding:20px;" id="wdtbc" name="wdtbc" style="visibility:hidden">
													<td align="left" valign="middle" width="auto"><h4>WHERE DECLARED TO BE CRITICAL :</h4></td>
													<td>
														<textarea  id="declaredToBeCritical" name="declaredToBeCritical" style="text-transform:capitalize;" class="input_field_medium " maxlength="4999"/ ></textarea>
													</td>
												</tr>
												<tr style="padding:20px;" id="fmadc" name="fmadc" style="visibility:hidden">
													<td align="left" valign="middle" width="auto"><h4>FURTHER MANAGEMENT AFTER DECLARING CRITICAL :</h4></td>
													<td>
														<textarea  id="furMngtAftDeclCritical" name="furMngtAftDeclCritical" style="text-transform:capitalize;" class="input_field_medium " maxlength="4999"/ ></textarea>
													</td>
												</tr>
												<tr style="padding:20px;" id="terminal" name="terminal" style="visibility:hidden">
													<td align="left" valign="middle" width="auto"><h4>TERMINAL RESUSCITATION :</h4></td>
													<td>
														<textarea  id="terminalResuscitation" name="terminalResuscitation" style="text-transform:capitalize;" class="input_field_medium " maxlength="4999"/ ></textarea>
													</td>
												</tr>
												<tr style="padding:20px;" id="cases" name="cases" style="visibility:hidden">
													<td align="left" valign="middle" width="auto"><h4>CASE SUMMARY:</h4></td>
													<td>
														<textarea  id="caseSummary" name="caseSummary" style="text-transform:capitalize;" class="input_field_medium " maxlength="4999"/ ></textarea>
													</td>
												</tr>
												<tr style="padding:20px;" id="codc" name="codc" style="visibility:hidden">
													<td align="left" valign="middle" width="auto"><h4>CAUSE OF DEATH AS PER DEATH CERTIFICATE :</h4></td>
													<td>
														<textarea  id="causeOfDeathCertificate" name="causeOfDeathCertificate" style="text-transform:capitalize;" class="input_field_medium " maxlength="4999"/ ></textarea>
													</td>
												</tr>
							</table>
							<body>
						<!-- 	<table width="100%" border='0' cellspacing="2" cellpadding="2" id="serviceDisplay" name="serviceDisplay" style="visibility:hidden">-->
						<table width="100%" border='0' cellspacing="2" cellpadding="2" id="serviceDisplay2">
						<%if(request.getAttribute("tmpList1")!=null && !request.getAttribute("tmpList1").equals("")){
							ArrayList<EpisodeServiceRenderedTbl>	tempList	=	(ArrayList<EpisodeServiceRenderedTbl>)request.getAttribute("tmpList1");
							int i=0;
							SimpleDateFormat sdf1=new SimpleDateFormat("dd/MM/yyyy");
							ArrayList grpList=new ArrayList();
							grpList.add("29");
							grpList.add("38");
							grpList.add("166");%>
						<tr><td colspan="11"><fieldset class="step"><legend>Applied Investigations</legend></fieldset></td></tr>
							<tr class="hder" width="100%"><td width="1%"></td><td width="2%">S.No</td><td width="10%">Service Group</td><td width="19%">Service Name</td>
							<!--td width="15%">Service Alias</td-->
							<td width="10%">   Result Value / UOM  </td>
							<!--td width="10%">Service Price</td-->
							<td  width="5%">Qty</td><td  width="5%">Date</td><td width="10%">Generated By</td>
							<!--<td width="5%">Remove</td>-->
							</tr>
							<%for(EpisodeServiceRenderedTbl bean1 : tempList){%>
							<%if(!bean1.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc().equals("PHARMACY")){%>
								<tr>
									<%if(bean1.getDsNoteFlag()!=null && bean1.getDsNoteFlag().toString().equalsIgnoreCase("1")){%>
									    <td align="center"><input type="checkbox"  id="checkIdService<%=i%>" name="checkIdService<%=i%>" onClick="RecordUncheckedPharmacyData('<%=bean1.getServiceRenderedId()%>')" value='<%=bean1.getServiceRenderedId()%>'></td>
									<%}else{%>
									    <td align="center"><input type="checkbox"  id="checkIdService<%=i%>" name="checkIdService<%=i%>" checked onClick="RecordUncheckedPharmacyData('<%=bean1.getServiceRenderedId()%>')" value='<%=bean1.getServiceRenderedId()%>'></td>
									<%}%>
									<td align="center"><%=++i%></td>
									<%if(bean1.getMasterMaterialGroupSpTbl()!=null){%>
										<td align="center"><%=bean1.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc()%></td>
									<%}else{%>
										<td align="center"></td>
									<%}%>
									
									<%String matName="";
									if(bean1.getMsMatServiceHeaderSpTbl()!=null){
										if(bean1.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("BEDC000001")){
											if(bean1.getMsServicePackRateTbl()!=null){
												matName=bean1.getMsMatServiceHeaderSpTbl().getMaterialDesc()+"("+bean1.getMsServicePackRateTbl().getMasterRateTypeTbl().getRateTypeDesc()+")";
											}else{
												matName=bean1.getMsMatServiceHeaderSpTbl().getMaterialDesc();
											}
										}else if(bean1.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("DROP000021") || bean1.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("MAT16000812") || bean1.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("MAT16000813") ){
											matName = bean1.getMsMatServiceHeaderSpTbl().getMaterialDesc()+"-"+util.getDoctorFullName(bean1.getEmpDetailsTblOnBehalfOrderBy());
										}else{
											matName=bean1.getMsMatServiceHeaderSpTbl().getMaterialDesc();
										}
									}%>
									<td align="center"><%=matName%></td>
									<%String serAlais="";
									String resultT="";
									if(bean1.getServiceAlias()!=null && !bean1.getServiceAlias().equalsIgnoreCase("")){
										serAlais=bean1.getServiceAlias();
									}
									String serviceCode="",units="";
									
									LabResultMcTbl manualresult		=	(LabResultMcTbl)util.getObjectWithOneResult("LabResultMcTbl", "episodeServiceRenderedTbl.serviceRenderedId", bean1.getServiceRenderedId().toString(),0, 0);
									
									if(manualresult!=null ){
										resultT=manualresult.getMasterTestParametersTbl().getResultType();
									}
									if(resultT!=null && resultT.equalsIgnoreCase("Value") || resultT.equalsIgnoreCase("text")){
										serviceCode= manualresult.getManualResult();
										
										if(manualresult.getMasterTestParametersTbl()!=null && manualresult.getMasterTestParametersTbl().getMasterUomSpTbl()!=null){
										units=" "+manualresult.getMasterTestParametersTbl().getMasterUomSpTbl().getUomSpDesc();
									}else if(manualresult.getMasterTestTbl()!=null && manualresult.getMasterTestTbl().getMasterUomSpTbl()!=null){
										units=" "+manualresult.getMasterTestTbl().getMasterUomSpTbl().getUomSpDesc();
									}
										
									}
									
								if(units!=null && !units.trim().equalsIgnoreCase("")){%>
									<td align="center"><input type="text" 	class="input_field_large validate[optional]" id="modifySerCode<%=i%>" size="10" name="modifySerCode<%=i%>"  value="<%=serviceCode%>" readOnly /><span><%=units%></span></td>
								<%}else{%>
									<td align="center"><input type="text" 	class="input_field_large validate[optional]" id="modifySerCode<%=i%>" size="10" name="modifySerCode<%=i%>"  value="<%=serviceCode%>" readOnly />
									<span>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</span></td>
								<%}
								if(bean1.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc().equals("PHARMACY")){%>
								
									<%}%>
									<td align="center" ><%=bean1.getConfirmedQty() %></td>
									
									<td align="right" ><%=sdf1.format(bean1.getGeneratedDate()) %></td>
									<%if(bean1.getGeneratedBy()!=null && !bean1.getGeneratedBy().equalsIgnoreCase("")){%>
										<td align="center" ><%=bean1.getGeneratedBy() %></td>
									<%}else{%>
										<td align="center" >N/A</td>
									<%}%>
									<%String disabled="";
									if(bean1.getMasterMaterialGroupSpTbl()!=null && grpList.contains(bean1.getMasterMaterialGroupSpTbl().getMaterialGroupSpId())){
										disabled="disabled";
									}if(roleList!=null && roleList.size()>0 && !roleList.contains(userRoleId)){
										disabled="disabled";
									}%>
									<!--<td align="center"><input type="checkbox" 	id="deleteService<%=i%>" size="10" name="deleteService<%=i%>" /></td>-->
								</tr>
							<%}%>
								<input type="hidden" id="serviceRenderId<%=i%>" name="serviceRenderId<%=i%>" value="<%=bean1.getServiceRenderedId()%>" >								
						<%	} %>
								<input type="hidden" id="noofServices" name="noofServices" value="<%=i%>" >
							<!--	<tr>
									  <td colspan="11"><fieldset class="step"><legend>Service Order</legend></fieldset></td>
									</tr>  -->
									<tr>
									  <td width="100%" colspan="11">
										<table width="100%">
										  <tr>
									 <%if(request.getAttribute("otDuration") != null && !request.getAttribute("otDuration").equals("")){
											    ArrayList duration=(ArrayList)request.getAttribute("otDuration");
											    Iterator<ArrayList> itr      = duration.iterator();
										   %>
										
											<td>
											   <table>
											<%if(duration.size()>0){%>
											      <th class="hder">Ot</th>
												  <th class="hder">Check In</th>
												  <th class="hder">Check Out</th>
												  <th class="hder">Duration(h/m)</th>
											   <%while(itr.hasNext()){
													      ArrayList inner = itr.next(); 
												  %>
											     <tr>
												  <td width="15%"><input type="text" 	class="input_field_medium" id="ot" readonly="readonly" name="ot"  value="<%=inner.get(0)%>"/></td>
											      <td width="15%"><input type="text" 	class="input_field_medium" id="checkin" readonly="readonly" name="checkin"  value="<%=inner.get(1)%>"/></td>
											      <td width="15%"><input type="text" 	class="input_field_medium" id="checkout" readonly="readonly" name="checkout" value="<%=inner.get(2)%>"/></td>
											      <td width="15%"><input type="text" 	class="input_field_medium" id="duration" readonly="readonly" name="duration" value="<%=inner.get(3)%>" /></td>
                                                </tr>
											  <%} 
											}%>
										      </table>
										  </td>
									  <%}else{%>
										   
										  <%}%>
										 </tr>
										  <tr  id="docRow" name ="docRow" style="display:none;">
											<td align="right">Doctor</td>
											<td>
												<select id="consultingDoctor" name="consultingDoctor" class="input_field_medium validate[optional]" >
													<option value="">Select</option>
											<%		try {
														Hashtable ht		= 	util.getDoctorList();
														ArrayList listOfIds =	(ArrayList)ht.get("Ids");
														int id				=	0; 
														String desc			=	"";
														if(listOfIds != null) {
															for(int j=0;j<listOfIds.size();j++) {
																id 			= 	Integer.parseInt(listOfIds.get(j).toString());
																desc 		= 	ht.get(id).toString();	%>
																<option value="<%=id%>"> <%=desc%></option>					 
								<%							}
														}
													} catch(Exception ex) {
														ex.printStackTrace();
													} 	%>
												</select>
											</td>
										  </tr>
										</table></td>
									</tr>
									
									
									
					<%	}else{
						//System.out.println("----else tempList-1--");
					}%>
									<tr><td><input type="hidden" id="empRoleId" name="empRoleId"/></td>
									</tr>
			</table>
					<%if(request.getAttribute("tmpList")!=null && !request.getAttribute("tmpList").equals("")){
							ArrayList<EpisodeServiceRenderedTbl>	tempList	=	(ArrayList<EpisodeServiceRenderedTbl>)request.getAttribute("tmpList");
							int k=0;
							SimpleDateFormat sdf1=new SimpleDateFormat("dd/MM/yyyy");
							ArrayList grpList=new ArrayList();
							grpList.add("29");
							grpList.add("38");
							grpList.add("166");
							if(tempList!=null){%>
								<table id ='listOfPhar' style="display:none;"><tr><td colspan="11"><fieldset class="step"><legend>Applied Medications</legend></fieldset></td></tr>
							<tr class="hder" width="100%"><td></td><td>S.No</td><td width="15%">Service Group</td><td width="20%">Service Name</td>
							<!--td width="15%">Service Alias</td-->
							<td width="20%">   Dosage   |   Days  </td>
							<!--td width="10%">Service Price</td-->
							<td  width="15%">Qty</td><td  width="15%">Date</td><td width="15%">Generated By</td>
							<!--<td width="10%">Remove</td>-->
							</tr></table>
							<%}
							for(EpisodeServiceRenderedTbl bean1 : tempList){
								
								if(bean1.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc().equals("PHARMACY")){%>
							 <script>
							 document.getElementById('listOfPhar').style.display='table';
							 </script>
							 <table width="100%" border='0' cellspacing="2" cellpadding="2" id="serviceDisplay">
								<script>
							
										document.getElementById('listOfPhar').style.display='table';					 
										var tbl = document.getElementById('listOfPhar');
										var lastRow = tbl.rows.length;
										var icr = lastRow-1;
										var row = tbl.insertRow(lastRow);
										
											var cell2Check = row.insertCell(0);
											var el2c = document.createElement('input');
											el2c.type = 'checkbox';
											el2c.name = 'checkId' + icr;
											el2c.id = 'checkId' + icr;
											<%if(bean1.getDsNoteFlag()!=null && bean1.getDsNoteFlag().toString().equalsIgnoreCase("1")){%>
											el2c.checked=false;
											<%}else{%>
											el2c.checked=true;
											<%}%>
											el2c.value='<%=bean1.getServiceRenderedId()%>';
											
											el2c.onclick=function(){RecordUncheckedServiceData(this.value)};
											el2c.setAttribute('class','input_field_color');
											cell2Check.appendChild(el2c);
											
											var cell0 = row.insertCell(1);
											var el0=document.createElement("div");
											el0.id="drugsSno"+icr;
											el0.name="drugsSno"+icr;
											var textNode = document.createTextNode(icr);
											el0.appendChild(textNode);
											cell0.appendChild(el0);
											//create a cell for Favourite
											var cell11 = row.insertCell(2);
											var el11h = document.createElement('input');
											el11h.type = 'text';
											el11h.name = 'hdrugss2' + icr;
											el11h.id = 'hdrugss2' + icr;
											el11h.readOnly=true;
											el11h.value='<%=bean1.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc()%>'
											cell11.appendChild(el11h);
																		


											<%String matName="";
																	if(bean1.getMsMatServiceHeaderSpTbl()!=null){
																		if(bean1.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("BEDC000001")){
																			if(bean1.getMsServicePackRateTbl()!=null){
																				matName=bean1.getMsMatServiceHeaderSpTbl().getMaterialDesc()+"("+bean1.getMsServicePackRateTbl().getMasterRateTypeTbl().getRateTypeDesc()+")";
																			}else{
																				matName=bean1.getMsMatServiceHeaderSpTbl().getMaterialDesc();
																			}
																		}else if(bean1.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("DROP000021") || bean1.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("MAT16000812") || bean1.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("MAT16000813") ){
																			matName = bean1.getMsMatServiceHeaderSpTbl().getMaterialDesc()+"-"+util.getDoctorFullName(bean1.getEmpDetailsTblOnBehalfOrderBy());
																		}else{
																			matName=bean1.getMsMatServiceHeaderSpTbl().getMaterialDesc();
																		}
																	}
																	String serviceCode="";
																	if(bean1.getDosage()!=null ){ 
																		serviceCode= "	"+bean1.getDosage()+"	|	"+bean1.getPharmacyDuration()+"-"+bean1.getDurationUom();
																	}%>
																	
											// create a new cell  --2
											var cell2 = row.insertCell(3);
											var el2 = document.createElement('input');
											el2.type = 'text';
											el2.name = 'molecules2' + icr;
											el2.id = 'molecules2' + icr;
											el2.readOnly=true;
											el2.setAttribute('class','input_field_color');
											el2.size = 15;
											el2.readonly=true;
											el2.value= '<%=matName%>';
											cell2.appendChild(el2);
											
											// create a new cell   --3
											var cell3 = row.insertCell(4);
											var el3 = document.createElement('input');
											el3.type = 'text';
											el3.name = 'category2' + icr;
											el3.id = 'category2' + icr;
											el3.readOnly=true;
											el3.value = '<%=serviceCode%>';
											cell3.appendChild(el3);
											
											var cell5 = row.insertCell(5);
											var el5 = document.createElement('input');
											el5.type = 'text';
											el5.name = 'quantity2' + icr;
											el5.id = 'quantitys2' + icr;
											el5.readOnly=true;
											el5.value = '<%=bean1.getConfirmedQty()%>';
											cell5.appendChild(el5);
											
											var cell7 = row.insertCell(6);
											var el7 = document.createElement('input');
											el7.name = 'generatedDate2' + icr;
											el7.id = 'generatedDate2' + icr;
											el7.value='<%=sdf1.format(bean1.getGeneratedDate())%>'
											el7.readOnly=true;
											el7.setAttribute('class','input_field_color');
											cell7.appendChild(el7);
											// create a new cell   --8
											
											var cell6 = row.insertCell(7);
											var el6 = document.createElement('input');
											el6.name = 'generatedBy2' + icr;
											el6.id = 'generatedBy2' + icr;
											el6.value='<%=bean1.getGeneratedBy() %>';
											el6.readOnly=true;
											el6.setAttribute('class','input_field_color');
											cell6.appendChild(el6);
											
											// create a new cell   --9
											
											var stamp = new Date();
											var cell13 = row.insertCell(8);
											var el6 = document.createElement('input');
											el6.name = 'deleteMedication2' + icr;
											el6.id ='deleteMedication2'+icr;
											el6.type = "checkbox";
											//cell13.appendChild(el6);
											
											
											
											var el11 		= 	document.createElement('input') ;
											el11.type		=	'hidden';
											el11.name		=	'serviceRenderId2'+icr;
											el11.id			=	'serviceRenderId2'+icr;
											el11.value		=	'<%=bean1.getServiceRenderedId()%>';
											cell13.appendChild(el11);
											</script>
											
											
											
											
							<%}
							} %>
							
							<tr>
								<tr>
									  <td colspan="11"><fieldset class="step"><legend>Investigation Suggest</legend></fieldset></td>
									</tr> 
									<tr>
													<td width="100%">
														<table width="100%">
															<tr >
																<td width="22%" align="right">Services</td>
																<td width="80%" align="left">
																											
																<input type="text" name="serviceName" id="serviceName" size="25" class="input_field_medium"/>
																
                                               <input type="hidden" name="serviceId"  id="serviceId">
											  <input type="hidden" name="matGrpId"  id="matGrpId">
											 <input type="button" id="serviceResetBtn" name="serviceResetBtn" value="Clear" onClick="resetServiceValue()"/>
											  <input type="button" value="Add" onClick="getServicePriceandUOM();"/> 
											  
											  
																
																</td>
															</tr>
														<tr>
																<td width="22%" align="right">Other Suggested Investigations</td>
																<td width="80%" align="left">
																											
																<textarea  name="othersSuggServices" id="othersSuggServices" size="500" class="input_field_medium"></textarea>
																
											  
																
																</td>
														</tr>
														</table>
													</td>	
												</tr>
									</tr>
									
									
									
									
									
									
									<tr>
									  <td width="100%" colspan="11">
										<table width="100%">
										  <tr>
									 <% if(request.getAttribute("otDuration") != null && !request.getAttribute("otDuration").equals("")){
											    ArrayList duration=(ArrayList)request.getAttribute("otDuration");
											    Iterator<ArrayList> itr      = duration.iterator();
										   %>
										  
											<td> 
											   <table>
											<%if(duration.size()>0){%>
											      <th class="hder">Ot</th>
												  <th class="hder">Check In</th>
												  <th class="hder">Check Out</th>
												  <th class="hder">Duration(h/m)</th>
											   <%while(itr.hasNext()){
													      ArrayList inner = itr.next(); 
												  %>
											     <tr>
												  <td width="15%"><input type="text" 	class="input_field_medium" id="ot" readonly="readonly" name="ot"  value="<%=inner.get(0)%>"/></td>
											      <td width="15%"><input type="text" 	class="input_field_medium" id="checkin" readonly="readonly" name="checkin"  value="<%=inner.get(1)%>"/></td>
											      <td width="15%"><input type="text" 	class="input_field_medium" id="checkout" readonly="readonly" name="checkout" value="<%=inner.get(2)%>"/></td>
											      <td width="15%"><input type="text" 	class="input_field_medium" id="duration" readonly="readonly" name="duration" value="<%=inner.get(3)%>" /></td>
                                                </tr>
											  <%} 
											}%>
										      </table>
										  </td>
									  <%}else{%>
										   
											 </td>
										  <%}%>
										 </tr>
										  <tr  id="docRow" style="display:none;">
											<td align="right">Doctor</td>
											<td>
												<select id="consultingDoctor" name="consultingDoctor" class="input_field_medium validate[optional]" >
													<option value="">Select</option>
											<%		try {
														Hashtable ht		= 	util.getDoctorList();
														ArrayList listOfIds =	(ArrayList)ht.get("Ids");
														int id				=	0; 
														String desc			=	"";
														if(listOfIds != null) {
															for(int j=0;j<listOfIds.size();j++) {
																id 			= 	Integer.parseInt(listOfIds.get(j).toString());
																desc 		= 	ht.get(id).toString();	%>
																<option value="<%=id%>"> <%=desc%></option>					 
								<%							}
														}
													} catch(Exception ex) {
														ex.printStackTrace();
													} 	%>
												</select>
											</td>
										  </tr>
										</table></td>
									</tr>
									
									<tr>
										
									</tr>
									<tr>
										<td width="100%" colspan="11">
											<table width="100%">
											<!--	<tr>
													<td ><fieldset class="step"><legend>Consumables Order</legend></fieldset></td>
												</tr> -->
												<tr>
													<td width="100%">
														<table width="100%">
															<tr id="drugsRow">
																<!--<td width="22%" align="right">Consumables</td> -->
																<td width="80%" align="left">
																														
																	<input type="hidden" name="Consumables" id="Consumables" size="25" class="input_field_medium"/>
																				
																	<input type="hidden" id="consumablesID" name="consumablesID"/>
																	<input type="hidden" id="favUser" name="favUser" value="">
																	<input type="hidden" id="favImage" name="favImage" value="">
																	<input type="hidden" id="strength" name="strength"/>
																	<input type="hidden" id="previousOrders" name="previousOrders"/>
																			
																
																</td>
															</tr>
														</table>
													</td>
												</tr>
											</table>
										</td>		
									</tr>
									<tr>
										<td colspan="11"> 
											<table class="odd" id="tblConsumables" border="0" width="100%">
																			  
											</table>
											<input type="hidden" name="consumablestablelength" id="consumablestablelength" />
										</td>
									</tr>
									<!-- <tr>
										<th class='tblFooters' align='right' colspan='11'>
											<input type="button" id="save" name="save" value="Save" onclick="set('updatePrice');">
											
											<input type="submit" id="reset" name="reset" onclick="restValues();" value="Reset"/>
										</th>	
									</tr> -->
					<%	}else{%>
					
						<tr>
								<tr>
									  <td colspan="11"><fieldset class="step"><legend>Investigation Suggest </legend></fieldset></td>
									</tr> 
									<tr>
													<td width="100%">
														<table width="100%">
															<tr id="drugsRow">
																<td width="22%" align="right">Services</td>
																<td width="80%" align="left">
																											
																<input type="text" name="serviceName" id="serviceName" size="25" class="input_field_medium"/>
																
                                               <input type="hidden" name="serviceId"  id="serviceId">
											  <input type="hidden" name="matGrpId"  id="matGrpId">
											 <input type="button" id="serviceResetBtn" name="serviceResetBtn" value="Clear" onClick="resetServiceValue()"/>
											  <input type="button" value="Add" onClick="getServicePriceandUOM();"/> 
											  
											  
																
																</td>
															</tr>
															<tr>
																<td width="22%" align="right">Other Suggested Investigations</td>
																<td width="80%" align="left">
																											
																<textarea  name="othersSuggServices" id="othersSuggServices" size="500" class="input_field_medium"></textarea>
																
											  
																
																</td>
														</tr>
														</table>
													</td>	
												</tr>
									</tr>
									
									<%if(request.getAttribute("dischargeSummaryDisplay")==null){%>
									<tr>
										<td width="100%" colspan="11">
											<table width="100%">
												<tr>
													<td ><fieldset class="step"><legend>Medications Suggest</legend></fieldset></td>
												</tr>
												<tr>
													<td width="100%">
														<table width="100%">
															<tr id="drugsRow">
																<td width="22%" align="right">Medication</td>
																<td width="80%" align="left">
																											
																<input type="text" name="drugs" id="drugs" size="25" class="input_field_medium"/>
																
																<input type="hidden" id="drugsID" name="drugsID"/>
																<input type="hidden" id="favUser" name="favUser" value="">
																<input type="hidden" id="favImage" name="favImage" value="">
																<input type="hidden" id="strength" name="strength"/>
																<input type="hidden" id="previousOrders" name="previousOrders"/>
																
																<!--<input type="hidden" id="medicalDiscipline" name="medicalDiscipline"/>-->
																
																<input type="button" id="drugResetBtn" name="drugResetBtn" value="Clear" onclick="resetDrugValue()"/>
																
																</td>
															</tr>
														</table>
													</td>	
												</tr>
												
											</table>
										</td>
									</tr>
									<%}%>
					<%}%>
					
									<tr><td><input type="hidden" id="empRoleId" name="empRoleId"/></td>
									</tr>
					</table>
					
					<!-- <table width="100%" border='0' cellspacing="2" cellpadding="2" id="serviceDisplay2" name="serviceDisplay2" style="visibility:hidden"> -->
			
			
				<table width="100%" border="0" id="serviceTbl" name="serviceTbl" style="display:none;">
				<fieldset class="step" id='investSuggestId' style="display:none;"><legend>Investigations </legend></fieldset>
									 
										  <tr class="hder">
											<td>S.No</td>
											<td>Service Group</td><input type="hidden" id="hari" name="hari"/>
											<td>Department</td>
											<td>Service Name</td><input type="hidden" id="servicesName" name="servicesName"/>
											<td>Delete</td>
											</tr>
										</table>
										<input type="hidden" name="serviceTblLength" id="serviceTblLength" />
									  
					</table>
					
											<table width="100%">
												<tr>
													<td ><fieldset class="step"><legend>Medications Suggest</legend></fieldset></td>
												</tr>
												<tr>
													<td width="100%">
														<table width="100%">
															<tr id="drugsRow">
																<td width="22%" align="right">Medication</td>
																<td width="80%" align="left">
																											
																<input type="text" name="drugs" id="drugs" size="25" class="input_field_medium"/>
																
																<input type="hidden" id="drugsID" name="drugsID"/>
																<input type="hidden" id="favUser" name="favUser" value="">
																<input type="hidden" id="favImage" name="favImage" value="">
																<input type="hidden" id="strength" name="strength"/>
																<input type="hidden" id="previousOrders" name="previousOrders"/>
																
																<!--<input type="hidden" id="medicalDiscipline" name="medicalDiscipline"/>-->
															
																<input type="button" id="drugResetBtn" name="drugResetBtn" value="Clear" onclick="resetDrugValue()"/>
																
																</td>
															</tr>
															<tr>
																<td width="22%" align="right">Other Suggested Medications</td>
																<td width="80%" align="left">
																											
																<textarea  name="othersSuggMedis" id="othersSuggMedis" size="500" class="input_field_medium"></textarea>
																
											  
																
																</td>
														</tr>
														</table>
													</td>	
												</tr>
											</table>
							
<table width="100%" border="0" id="tblDrugs" name="tblDrugs" style="display:none;"><fieldset class="step" id="mediSuggestId"style="display:none;"><legend>Medications </legend></fieldset>
										  <tr class="hder">
											<td>S.No</td>
											<td>Drugs</td>
											<td>Generic</td>
											<td>Category</td>
											<td>Frequency</td>
											<td>Dosage/Qty</td>
											<td>Duration UOM</td>
											<td>Delete</td>
											</tr>
</table>
										<input type="hidden" name="drugstablelength" id="drugstablelength" />
					<table>	
									<tr>
												<td align="right" style="padding-right:150px;padding-bottom:20px;">Approved :
												<input type="checkbox" id="digitalFlag" name="digitalFlag" style="margin-top: 15px;" >(For Doctor Digital Signature)</td>
									</tr>
					<tr>
						<td>
						<!-- Abdm Check box start here -->
								<input type="checkbox" name="adbmM2DS" id="adbmM2DS" ><lable id="linkAbha">Link with ABHA</lable>
								<!-- Abdm Check box end here -->
								</td>
						</tr><tr>
						<td class="tblFooters"  style="padding-right:150px;padding-bottom:100px;">
						
								&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;
								<%	if(request.getAttribute("buttonText") != null) {	
										if(request.getAttribute("buttonText").equals("update")) {	%>
											<input type="button" name="update" id="update" value="Update" class="addPointerEvents" onClick="set('updateCompleteDischarge');"> 
											<colspan="4"> <input type="button" name="exit" value="Exit" onClick="displayStatus1()"/>
								<%		}
									} else {	%>
								<input type="button" name="save" id="save" value="Save" class="addPointerEvents" onClick="set('saveCompleteDischarge');">
								<!--<input type="submit" name="exit" id="exit" value="Exit">-->
								<colspan="4"> <input type="button" name="exit" value="Exit" onClick="displayStatus()"/>
								<!--<input type="Reset" name="reset" id="reset" value="Reset">-->
								<%	}%>										
							</td>
						</tr>
					
					
					</table>
				</div>
					<input type="hidden" id="dispatch" name="dispatch"/>
					<input type="hidden" id="causeOfDeath" name="causeOfDeath"/>
					<input type="hidden" id="causeOfDeathRow" name="causeOfDeathRow"/>
					<input type="hidden" id="episodeType" name="episodeType"/>
					<input type="hidden" id="service" name="service"/>
						<input type="hidden" id="serviceAlias" name="serviceAlias"/>
						<input type="hidden" id="attendingDoctorId" name="attendingDoctorId"/>
					<input type="hidden" id="pic" name="pic"/>
					<input type='hidden' id='noofMedications' name='noofMedications' >
					<input type="hidden" id="abhaName" name="abhaName" value="">
					<input type="hidden" id="BooleanFlag" name="BooleanFlag" value="">
						<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
					</table>
				</form>
			</div>
		</div>
	</body>