<%@page import="com.cgsl.neura.bean.EpisodeDocumentsUploadTbl"%>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@page import="com.cgsl.neura.bean.PatientDetailsTbl"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.EpisodePayerPlanTbl"%>
<%@ page import="com.cgsl.neura.bean.EpisodeServiceRenderedTbl"%>
<%@ page import="com.cgsl.neura.bean.EpisodeTagTbl"%>
<%@ page import="com.cgsl.neura.bean.BookBedTbl"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.Date"%>
<%@ page import ="java.text.SimpleDateFormat" %>
<%@ page import ="java.text.DecimalFormat" %>
<%@ page import ="java.text.NumberFormat" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%Utility util = Utility.getInstance(); %>
<%	SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
  	SimpleDateFormat sdfDB=	new SimpleDateFormat("yyyy-MM-dd");	
	SimpleDateFormat sdfT	=	new SimpleDateFormat("dd/MM/yyyy hh:mm a");
%>
	<head>
		<script>
		<%
                        TokenProcessor tp                =        TokenProcessor.getInstance();
                        tp.saveToken(request);
                %>
		function checkTest(id,t){
			//alert("check");
			var fileId=id;
			if(t==true){
				test.push(fileId);
			}else{
				var index = test.indexOf(id);
				test.splice(index,1);	
			}
			console.log(test);
			dis();
		}
		function dis(){
			//alert("dis");
			if(test.length>0){
					$("#cancel").prop("disabled", false);
				}else{
					$("#cancel").prop("disabled", true);
				}
		}
		function checkServiceAvaileHealthCheck(iteration){
			
		var totalHealthCheckLength	=	document.getElementById('healthCheckServiceTblLength').value;
		//alert(totalHealthCheckLength);
		if(document.getElementById('healthPackageIdBOM'+iteration).value =="" && document.getElementById('hserviceAvailed'+iteration).value==1){
			jQuery.blockUI({ 
				theme:     true, 
				title:    'Episode', 
				message:  'Process Already Started For This Service, So Cannot be Cancel Service', 
				timeout:   2000 
			});
			document.getElementById('htxtRow1'+iteration).checked=true;
			return false;
		}else if(document.getElementById('healthPackageIdBOM'+iteration).value !=""){
			for(var i=1;i <= totalHealthCheckLength;i++){
				if((document.getElementById('healthPackageIdBOM'+iteration).value == document.getElementById('healthPackageIdBOM'+i).value) && (document.getElementById('hserviceAvailed'+i).value==1)){
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Episode', 
						message:  'Process Already Started For Package,Cannot be Cancel Service', 
						timeout:   2000 
					});
					document.getElementById('htxtRow1'+iteration).checked=true;
					//document.getElementById('htxtRow1'+iteration).disabled;
					return false;
				}
			}
		}
		if(document.getElementById('healthPackageIdBOM'+iteration).value !=""){
			//For HealthChecks
			if(!document.getElementById('htxtRow1'+iteration).checked){
				for(var i=1;i <= totalHealthCheckLength;i++){
					if((document.getElementById('healthPackageIdBOM'+iteration).value == document.getElementById('healthPackageIdBOM'+i).value)){
						document.getElementById('htxtRow1'+i).checked	=	false;
						if(i==1){
							checkTest(document.getElementById('healthPackageIdBOM'+iteration).value,true);
						}
						
						if(document.getElementById('hserviceItemID'+i).value=="DROP000021"){
							$('#hdoctorIdForSer'+i).removeClass('validate[required]');
							$('#hreasonForCancelSer'+i).addClass('validate[optional,custom[onlyLetterSp],maxSize[100]]');
						}
					}
				}
			}else{
				//alert("else");
				for(var i=1;i <= totalHealthCheckLength;i++){
					if((document.getElementById('healthPackageIdBOM'+iteration).value == document.getElementById('healthPackageIdBOM'+i).value)){
						document.getElementById('htxtRow1'+i).checked	=	true;
						if(i==1){
							checkTest(document.getElementById('healthPackageIdBOM'+iteration).value,false);
						}
						if(document.getElementById('hserviceItemID'+i).value=="DROP000021"){
							$('#hdoctorIdForSer'+i).addClass('validate[required]');
							$('#hreasonForCancelSer'+i).removeClass('validate[optional,custom[onlyLetterSp],maxSize[100]]');
						}
					}
				}
			}
		}else{
			//For individual Services
			if(!document.getElementById('htxtRow1'+iteration).checked){
				$('#hreasonForCancelSer'+iteration).addClass('validate[required,custom[onlyLetterSp],maxSize[100]]');
			}else{
				$('#hreasonForCancelSer'+i).removeClass('validate[optional,custom[onlyLetterSp],maxSize[100]]');
			}
		}
	}
		function addRowHealthCheckTable(result,val) {
			//alert(val);
		var items		=	result.split("#");
		var mlastRow	=	document.getElementById('healthCheckServiceTbl').rows.length-1;
		var tbl 		= 	document.getElementById('healthCheckServiceTbl');
		var lastRow 	= 	tbl.rows.length;
		var iteration 	= 	lastRow;
		//alert(iteration);
		var row 		= 	tbl.insertRow(lastRow);		
		var cell0 		= 	row.insertCell(0);
		var textNode 	= 	document.createTextNode(iteration);
		cell0.appendChild(textNode);  
		var cell1 		= 	row.insertCell(1);
		var el1 		= 	document.createElement('input');
		el1.type 		= 	'Checkbox';
		el1.name 		= 	'htxtRow1' + iteration;
		el1.id 			= 	'htxtRow1' + iteration;
		cell1.appendChild(el1);
		el1.checked		=	true;
		el1.onchange	=	function(){checkServiceAvaileHealthCheck(iteration)}
		var cell2 		= 	row.insertCell(2);
		//var el2 		= 	document.createTextNode(items[1]);
		//cell2.appendChild(el2);
		var el2=document.createElement("div");
		el2.id="hgrpDesc"+iteration;
		el2.name="hgrpDesc"+iteration;
		var textNode = document.createTextNode(items[1]);
		el2.appendChild(textNode);
		cell2.appendChild(el2);
		
		var el21 		= 	document.createElement('input') ;
		el21.type		=	'hidden';
		el21.name		=	'hserviceGroupID'+iteration;
		el21.id			=	'hserviceGroupID'+iteration;
		el21.value		=	items[0];
		cell2.appendChild(el21);				
		var cell3 		=	row.insertCell(3);
		//var el3 		=	document.createTextNode(items[3]);
		//cell3.appendChild(el3); 
		var el3=document.createElement("div");
		el3.id="hdeptDesc"+iteration;
		el3.name="hdeptDesc"+iteration;
		var textNode = document.createTextNode(items[3]);
		el3.appendChild(textNode);
		cell3.appendChild(el3);
		
		var el31 		= 	document.createElement('input') ;
		el31.type		=	'hidden';
		el31.name		=	'hserviceDepartmentID'+iteration;
		el31.id			=	'hserviceDepartmentID'+iteration;
		el31.value		=	items[2];
		cell3.appendChild(el31);
		var cell4 		= 	row.insertCell(4);
		//var el4 	= 	document.createTextNode(items[5]);
		//cell4.appendChild(el4);
		var el4=document.createElement("div");
		el4.id="hmatSerDesc"+iteration;
		el4.name="hmatSerDesc"+iteration;
		var textNode = document.createTextNode(items[5]);
		el4.appendChild(textNode);
		cell4.appendChild(el4);
		var el41 		= 	document.createElement('input') ;
		el41.type		=	'hidden';
		el41.name		=	'hserviceItemID'+iteration;
		el41.id			=	'hserviceItemID'+iteration;
		el41.value		=	items[4];
		cell4.appendChild(el41);	 
		var cell5 		= 	row.insertCell(5);
		//var el5 		= 	document.createTextNode(items[7]);
		//cell5.appendChild(el5);
		var el5=document.createElement("div");
		el5.id="hservicePriceVal"+iteration;
		el5.name="hservicePriceVal"+iteration;
		var textNode = document.createTextNode(items[7]);
		el5.appendChild(textNode);
		cell5.appendChild(el5);
		
		var el51 		= 	document.createElement('input');
		el51.type 		= 	'hidden';
		el51.name 		= 	'hservicePrice' + iteration;
		el51.id 		= 	'hservicePrice' + iteration;
		el51.value		=	items[7];
		cell5.appendChild(el51);
		var cell6 		= 	row.insertCell(6);
		if(result!=""){
			var el6		 	= 	document.createElement('input');
			el6.className	=	'input_field_text';
			el6.type		=	'text';
			el6.name 		= 	'hserviceQuantity' + iteration;
			el6.id 			= 	'hserviceQuantity' + iteration;
			el6.value		=	'1';
			el6.size		=	'2';
			el6.readOnly=true;
			el6.className	=	"input_field_text validate[optional,custom[onlyNumbers]]";	
			cell6.appendChild(el6); 
		}else{
			var el6=document.createElement("div");
			el6.id="hserviceQuantity"+iteration;
			el6.name="hserviceQuantity"+iteration;
			var textNode = document.createTextNode("1");
			el6.appendChild(textNode);
			cell6.appendChild(el6);
		}	
		
		var cell7 		= 	row.insertCell(7);
		//var el7 		=	document.createTextNode(items[6]);
		//cell7.appendChild(el7);
		var el7=document.createElement("div");
		el7.id="huomSer"+iteration;
		el7.name="huomSer"+iteration;
		var textNode = document.createTextNode(items[6]);
		el7.appendChild(textNode);
		cell7.appendChild(el7);
		//cell7.appendChild(el7);				
		var netPrice	=	parseInt(items[7])*el6.value;
		var cell8 		= 	row.insertCell(8);
		//var el8 		= 	document.createTextNode(netPrice);
		//cell8.appendChild(el8);
		var el8=document.createElement("div");
		el8.id="hnetPrice"+iteration;
		el8.name="hnetPrice"+iteration;
		var textNode = document.createTextNode(netPrice);
		el8.appendChild(textNode);
		cell8.appendChild(el8);
		
		var cell10 		= 	row.insertCell(9);
		var el10 		= 	document.createElement('input');
		el10.type 		= 	'checkbox';
		el10.name 		= 	'hservicePriority' + iteration;
		el10.id 		= 	'hservicePriority' + iteration;
		cell10.appendChild(el10);
		var cell11 		= 	row.insertCell(10);	
		if(val=="DROP000021"){
			if(result!=""){
				var el11 		= 	document.createElement('SELECT');
				el11.name 		= 	'hdoctorIdForSer' + iteration;
				el11.id 		= 	'hdoctorIdForSer' + iteration;
				el11.className	=	"input_field_mdropdown validate[required]";	
				el11.onfocus	=function(){getRoasterDocotrsList('hdoctorIdForSer' + iteration,document.getElementById('hserviceDepartmentID'+iteration).value)};
				el11.value 		= 	items[8];
				el11.onchange	=	function(){getDoctorAvailableHelthCheck('hdoctorIdForSer' + iteration,this.value)};
				cell11.appendChild(el11);
			}else{
				var el11=document.createElement("div");
				el11.id="hdoctorIdForSer"+iteration;
				el11.name="hdoctorIdForSer"+iteration;
				var textNode = document.createTextNode(items[6]);
				el11.appendChild(textNode);
				cell11.appendChild(el11);
			}
		}else{
			var el11=document.createElement("div");
			cell11.appendChild(el11);
		}
		var cell10 		= 	row.insertCell(11);
		if(val=="DROP000021"){
			var el10 		= 	document.createElement('input');
			el10.type 		= 	'checkbox';
			el10.name 		= 	'hprimaryConsult' + iteration;
			el10.id 		= 	'hprimaryConsult' + iteration;
			el10.onclick=function(){checkPrimaryDoctorCheckBox(iteration,this.value)};
			cell10.appendChild(el10);
		}else{
			var el10=document.createElement("div");
			cell10.appendChild(el10);
		}
		
		//Order Id
		var cell17 		= 	row.insertCell(12);
		var el17=document.createElement("div");
		el17.id="hlckOrderId"+iteration;
		el17.name="hlckOrderId"+iteration;
		cell17.appendChild(el17);
		//Capture From
		var cell18 		= 	row.insertCell(13);
		var el18=document.createElement("div");
		el18.id="hlckCaptureFrom"+iteration;
		el18.name="hlckCaptureFrom"+iteration;
		cell18.appendChild(el18);
		//Generated Time
		var cell19 		= 	row.insertCell(14);
		var el19=document.createElement("div");
		el19.id="hlckGeneratedTime"+iteration;
		el19.name="hlckGeneratedTime"+iteration;
		cell19.appendChild(el19);
		//Reason For Cancel
		var cell20 		= 	row.insertCell(15);
		if(result==""){
			var el12g 		= 	document.createElement('input');
			el12g.type 		= 	'text';
			el12g.name 		= 	'hreasonForCancelSer' + iteration;
			el12g.id 		= 	'hreasonForCancelSer' + iteration;
			el12g.size		=	40;
		}else{
			var el12g 		= 	document.createElement('input');
			el12g.type 		= 	'hidden';
			el12g.name 		= 	'hreasonForCancelSer' + iteration;
			el12g.id 		= 	'hreasonForCancelSer' + iteration;
		}
		cell20.appendChild(el12g);
		var cell12 		= 	row.insertCell(16);
		var el12 		= 	document.createElement('input');
		el12.type 		= 	'hidden';
		el12.name 		= 	'hpayerLineID' + iteration;
		el12.id 		= 	'hpayerLineID' + iteration;
		el12.value 		= 	items[9];
		cell12.appendChild(el12);
		var cell13 		= 	row.insertCell(17);
		var el13 		= 	document.createElement('input');
		el13.type 		= 	'hidden';
		el13.name 		= 	'healthPackageIdBOM' + iteration;
		el13.id 		= 	'healthPackageIdBOM' + iteration;
		el13.value 		= 	items[10];
		cell13.appendChild(el13);
		
		var cell14		= 	row.insertCell(18);
		var el14 		= 	document.createElement('input');
		el14.type 		= 	'hidden';
		el14.name 		= 	'hserviceRenderedId' + iteration;
		el14.id 		= 	'hserviceRenderedId' + iteration;
		el14.value 		= 	"";
		cell14.appendChild(el14);
		
		var cell15 		= 	row.insertCell(19);
		var el15 		= 	document.createElement('input');
		el15.type 		= 	'hidden';
		el15.name 		= 	'hserviceAvailed' + iteration;
		el15.id 		= 	'hserviceAvailed' + iteration;
		
		cell15.appendChild(el15);
		var cell16 		= 	row.insertCell(20);
		var el46 		= 	document.createElement('input') ;
		el46.type		=	'hidden';
		el46.name		=	'hserviceAlias'+iteration;
		el46.id			=	'hserviceAlias'+iteration;
		el46.value		=	items[5];
		cell16.appendChild(el46);	 
		
		var cell17		= 	row.insertCell(21);
		var el47 		= 	document.createElement('input') ;
		el47.type		=	'hidden';
		el47.name		=	'hserviceCode'+iteration;
		el47.id			=	'hserviceCode'+iteration;
		el47.value		=	items[11];
		cell17.appendChild(el47);	
		$.ajax({
			type: "GET",
			url: "ajaxAction.do?dispatch=getDoctorsList",
			dataType:"json",
			success: function(data){
				if(data.Routes.length){
					$.each(data.Routes, function(i,data){
						 $('#hdoctorIdForSer'+iteration).append($('<option>', { 
							value: data.employeeId,
							text : data.firstName 
						}));
					});
				}
			}
		});
		document.saveForm.healthCheckServiceTblLength.value	=	lastRow;
		
	}
			function set(target) {
				if(target=="healthcheckcancellation"){
					document.getElementById('tmp').value = test;
					document.getElementById('hari').value = document.getElementById('remarksTest').value; 
					//alert(document.getElementById('hari').value);
					console.log(test);
				}
				document.saveForm.dispatch.value				=	target;
				
			}
			var test =[];
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
		<%		if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'HealthCheck Cancellationn', 
			            message:  '<%=status%>', 
			            timeout:   3000 
			        });
		<%		}	%>		
				loadValues();
			});
			
			function loadValues() {
			//alert("ghiiii");	
				//dis();			
				<%	
				String patientId="";
				String episodeId ="";
				if(request.getAttribute("patientId")!=null){
						patientId	=	(String)request.getAttribute("patientId");	%>
						document.getElementById("patientId").value  	= 	'<%=patientId%>';
			<%	}
				if(request.getAttribute("episodeId")!=null){
						episodeId	=	(String)request.getAttribute("episodeId");	%>
						document.getElementById("episodeId").value  	= 	'<%=episodeId%>';
				<%	}	
				if(request.getAttribute("episodeHealthCheckList") != null) {
					
					ArrayList	checkList	=	(ArrayList)request.getAttribute("episodeHealthCheckList");
						if(checkList.size()>0){  
							Iterator checkListIt	=	checkList.iterator();	
							int ep	=	1;
							while(checkListIt.hasNext()){
								EpisodeServiceRenderedTbl epSer		=	(EpisodeServiceRenderedTbl)checkListIt.next(); 
								if(epSer.getMsMatServiceHeaderSpTbl() != null) { 	%>
									addRowHealthCheckTable('','<%=epSer.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()%>');
						<%		}else{
						}
								if(epSer.getServiceRenderedId() != null) { 	%>
									document.getElementById("patientName").value  	= 	'<%=epSer.getPatientDetailsTbl().getFirstName()+" "+epSer.getPatientDetailsTbl().getLastName()%>';
									document.getElementById("hserviceRenderedId<%=ep%>").value    = 	'<%=epSer.getServiceRenderedId()%>';
						<%		}if(epSer.getMasterMaterialGroupSpTbl() != null) { 	%>
									document.getElementById("hserviceGroupID<%=ep%>").value	 	    = 	'<%=epSer.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()%>';
									document.getElementById("hgrpDesc<%=ep%>").innerHTML	 	        = 	'<%=epSer.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc()%>';
						<%		}if(epSer.getMasterDepartmentTbl() != null) { 	%>
									document.getElementById("hserviceDepartmentID<%=ep%>").value  	= 	'<%=epSer.getMasterDepartmentTbl().getDeptId()%>';
									document.getElementById("hdeptDesc<%=ep%>").innerHTML	 	    = 	'<%=epSer.getMasterDepartmentTbl().getDepartmentDesc()%>';
						<%		}if(epSer.getMsMatServiceHeaderSpTbl() != null) { 	%>
									document.getElementById("hserviceItemID<%=ep%>").value			= 	'<%=epSer.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()%>';
									document.getElementById("hmatSerDesc<%=ep%>").innerHTML	 	    = 	'<%=epSer.getMsMatServiceHeaderSpTbl().getMaterialDesc()%>';
						<%		}if(epSer.getMatServiceHeaderSpTblForBOM() != null) { 	%>
									document.getElementById("healthPackageIdBOM<%=ep%>").value			= 	'<%=epSer.getMatServiceHeaderSpTblForBOM().getMaterialServiceSpId()%>';
									document.getElementById("healthPackageIdBOM<%=ep%>").innerHTML	 	    = 	'<%=epSer.getMatServiceHeaderSpTblForBOM().getMaterialDesc()%>';
						<%		}else{ %>
									document.getElementById("healthPackageIdBOM<%=ep%>").value			= 	"";
									document.getElementById("healthPackageIdBOM<%=ep%>").innerHTML	 	= 	"";
						<%		}if(epSer.getServiceAlias()!= null && !epSer.getServiceAlias().equals("")) { 	%>
									document.getElementById("hserviceAlias<%=ep%>").value			= 	'<%=epSer.getServiceAlias()%>';
									document.getElementById("hmatSerDesc<%=ep%>").innerHTML	 	    = 	'<%=epSer.getServiceAlias()%>';
						<%		}else{%>
									document.getElementById("hserviceAlias<%=ep%>").value			= 	'<%=epSer.getMsMatServiceHeaderSpTbl().getMaterialDesc()%>';
									document.getElementById("hmatSerDesc<%=ep%>").innerHTML	 	    = 	'<%=epSer.getMsMatServiceHeaderSpTbl().getMaterialDesc()%>';
						<%		}if(epSer.getServicePrice() != null) { 	%>
									document.getElementById("hservicePrice<%=ep%>").value			= 	'<%=epSer.getServicePrice()%>';
									document.getElementById("hservicePriceVal<%=ep%>").innerHTML	 	 = 	'<%=epSer.getServicePrice()%>';
						<%		}if(epSer.getQuantity() != null) { 	%>
									document.getElementById("hserviceQuantity<%=ep%>").innerHTML			= 	'<%=epSer.getQuantity()%>';
									//document.getElementById("hserviceQuantity<%=ep%>").readOnly = true;  
									document.getElementById("hnetPrice<%=ep%>").innerHTML	 	 = 	'<%=epSer.getServicePrice() * epSer.getQuantity()%>';
						<%		}if(epSer.getMsMatServiceHeaderSpTbl()!= null && epSer.getMsMatServiceHeaderSpTbl().getMasterUomSpTbl() != null) { 	%>
									document.getElementById("huomSer<%=ep%>").innerHTML			= 	'<%=epSer.getMsMatServiceHeaderSpTbl().getMasterUomSpTbl().getUomSpDesc()%>';
									document.getElementById("huomSer<%=ep%>").readOnly = true;
						<%		}if(epSer.getPriority() != null && epSer.getPriority()==(byte)1) { 	%>
									document.getElementById("hservicePriority<%=ep%>").checked=true;
									document.getElementById("hservicePriority<%=ep%>").disabled		=	true;
						<%		}else{ %>
									document.getElementById("hservicePriority<%=ep%>").checked=false;
									document.getElementById("hservicePriority<%=ep%>").disabled		=	true;
						<%		}if(epSer.getMsCustomerSpTbl()!= null) { 	%>
									document.getElementById("hpayerLineID<%=ep%>").value			= 	'<%=epSer.getMsCustomerSpTbl().getCustomerSpCode()%>';
						<%		}if(epSer.getEmpDetailsTblForProcHealthCheck()!= null) { 	%>
									document.getElementById("hdoctorIdForSer<%=ep%>").innerHTML			= 	'<%=epSer.getEmpDetailsTblForProcHealthCheck().getFirstName()%>';
						<%		}if(epSer.getServiceAvail()!= null && epSer.getServiceAvail()==(byte)1) { 	%>
									document.getElementById("hserviceAvailed<%=ep%>").value			= 	'1';
						<%		}else{ %>
									document.getElementById("hserviceAvailed<%=ep%>").value			= 	'0';
						<%		}
								if(epSer.getMsMatServiceHeaderSpTbl()!=null && epSer.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equals("DROP000021")){
									if(epSer.getIsPrimaryConsultant()!= null && epSer.getIsPrimaryConsultant()==(byte)1) { 	%>
										document.getElementById("hprimaryConsult<%=ep%>").checked		= 	true;
										document.getElementById("hprimaryConsult<%=ep%>").disabled		=	true;
							<%		}else{ %>
										document.getElementById("hprimaryConsult<%=ep%>").disabled		=	true;
							<%		}
								}if(epSer.getOrderId()!= null){%>
									document.getElementById("hlckOrderId<%=ep%>").innerHTML			= 	'<%=epSer.getOrderId()%>';
						<%		}if(epSer.getCaptureFrom()!= null){
									if(epSer.getCaptureFrom().equalsIgnoreCase("Episode")){%>
										document.getElementById("hlckCaptureFrom<%=ep%>").innerHTML = 'Encounter';
								<%	}else{%>
										document.getElementById("hlckCaptureFrom<%=ep%>").innerHTML			= 	'<%=epSer.getCaptureFrom()%>';
								<%	}
								}if(epSer.getGeneratedTime()!= null){%>
									document.getElementById("hlckGeneratedTime<%=ep%>").innerHTML			= 	'<%=sdfT.format(epSer.getGeneratedTime())%>';
						<%		}
							ep++;
							}
						}
					}%>
			}
			$(function() {
			var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
			previousValue = "";
			$( "#patientId" ).autocomplete({
				minLength: 6,
				source: "ajaxAction.do?dispatch=searchPatientForHealthCheckCancellation",
				open: function(event, ui) {
					$(this).autocomplete("widget").css({
						"width": 300
					});					
					},		
				select: function( event, ui ) {
					$(" #patientId ").val( ui.item.patientId );
					document.getElementById("patientId").readOnly=true;
					$(" #patientName").val( ui.item.name );
					document.getElementById("patientName").readOnly=true;
					$(" #episodeId").val( ui.item.episodeId );
					document.getElementById("episodeId").readOnly=true;
					return false;
				},
				change: function( event, ui ) {
					if(ui.item==null){
						document.getElementById("patientId").value='';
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
				.append( "<a>" + item.episodeId + "-" + item.name + "</a>" )
				.appendTo( ul );
				
			};	
		});
		
			function coClear() {
			document.getElementById("patientId").value="";
			document.getElementById("patientId").readOnly=false;
			 document.getElementById("patientName").value="";
			document.getElementById("episodeId").value="";
		}
		function mandatoryRemarks(value) {
	
			if(document.getElementById.value="Cancel"){		// mandatory upon clicking Cancel Button
				$('.remarksTest span').remove();				
				$('#remarksTest').addClass("validate[required]");	
				$('.remarksTest').append("<span class='mandatory'>*</span>");
			}else { //no mandatory for Cancel							
				$('.remarksTest span').remove();				
				$('#remarksTest').removeClass("validate[required]");	
				$('.remarksTest').removeClass("<span class='mandatory'>*</span>");
			}
			
		}
		
			</script>
	</head>
	<body>
	 	<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
				   <h3>HealthCheckCancellation </h3>    
				</div>
				<form id="saveForm" name="saveForm" action="healthCheckCancellationAction.do" method="post">
					<table width="100%" border="0">
						<tr>
						
							<td align="right" width="40%">Patient Id<span class="mandatory">*</span></td>
							<td width="60%"><input type="text" id="patientId" name="patientId" size="40" class="input_field_medium validate[required]" />
							<input type="button" width="10" id="clear" name="clear" value="Clear" onClick="coClear()"></td>
							</td>
						</tr>
						<tr>
							<td align="right" width="40%">Episode Id</td>
							<td width="60%">
							<input type="text" name="episodeId" id="episodeId" class="input_field_medium"/>
							</td>
						</tr>
						<tr>
							<td align="right" width="40%">Patient Name</td>
							<td width="60%">
							<input type="text" id="patientName" name="patientName" class="input_field_medium"  />
							</td>
						</tr>
						<tr>
							<th align="right" colspan="2">
 								<input type="submit" id="search" name="search" value="Search"  onClick= "set('displayHealthCheckServices');" /> 
							</th>
						</tr>
						<TR>
									<td colspan="2" align="left"><fieldset class="step"><legend>Health Check </legend></fieldset></td>
						</tr>
						<tr id ="healthCheckRowId" ">
							<td colspan="4">
								<div style="width:100%; height:200px; overflow:scroll; border:1px solid;"> 
									<table width="150%" border="0" id="healthCheckServiceTbl" name="healthCheckServiceTbl">
										<tr class="hder">
											<td colspan="2">S.No</td>
											<td>Service Group</td>
											<td>Department</td>
											<td>Service</td>
											<td>Unit Price</td>
											<td>Quantity</td>
											<td>UOM</td>
											<td>Net Price</td>
											<td>Stat</td>
											<td>Doctor</td>
											<td>Primary Doctor</td>
											<td>Order Id</td>
											<td>Capture From</td>
											<td>Generated Date</td>
											<td>Reason For Cancel</td>
										</tr>
									</table>
									<input type="hidden" name="healthCheckServiceTblLength" id="healthCheckServiceTblLength" value=""/>
								</div>
							</td>
						</tr>
						<input type="hidden" id="dispatch" name="dispatch"/>
						<input type="hidden" id="tmp" name="tmp"/>
						<input type="hidden" id="hari" name="hari"/>
						<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
						<tr>
						<th  align="right" colspan="8">
						<input type="submit" name="cancel" disabled value="Cancel" id="cancel" onclick="set('healthcheckcancellation'); mandatoryRemarks(this.value)"/>
						</th>
						</tr>
					<table>
					<tr><td align="right" class="remarks" >Remarks</td>
						<td colspan="3"><textarea style="border: outset;overflow:auto; " class="input_field_medium "   name="remarksTest" id="remarksTest" rows="3" cols="40"></textarea></td>                        									      
						</tr>											
						<tr>
							<th align="right" colspan="2">												
							</th>
						</tr>
						 </table>
						 </form>
			
	</body>
