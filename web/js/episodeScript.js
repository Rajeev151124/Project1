
	function getProcedureService() {
		var str			=	document.getElementById('procedureId').value;
		var payerLen	=	document.getElementById('payerTblLength').value;
		var episodeRateType	=	document.getElementById('rateTypeIdEpisode').value;
		var interPatCat	=	document.getElementById('interPatientCategory').value;
		var payer		=	"";
		var payerGrp	=	"";
		var payerTarrif	=	"";
		for(var i=1;i<=payerLen;i++){
		    if(document.getElementById('payerCheck'+i).checked){
				payer		=	document.getElementById('payerPlan'+i).value;
				payerGrp	=	document.getElementById('customerGroup'+i).value;
				payerTarrif =	document.getElementById('payerTarrif'+i).value;
			}
		}
		if(episodeRateType == "") {
			jQuery.blockUI( { 
				theme:     true, 
				title:    'Episode', 
				message:  'Please Select Rate Type', 
				timeout:   3000 
			});
			return false;
		} 
		if(str == "") {
			jQuery.blockUI( { 
				theme:     true, 
				title:    'Episode', 
				message:  'Enter Service Id', 
				timeout:   3000 
			});
			return false;
		} if(payer == "") {
			jQuery.blockUI( { 
				theme:     true, 
				title:    'Episode', 
				message:  'Select Payer Plan', 
				timeout:   3000 
			});
			return false;
		}
		var pLength	=	document.getElementById('procedureServiceTblLength').value;
		if(pLength !=""){
			for(var i=1;i<=pLength;i++){
				if(document.getElementById('ptxtRow1'+i).checked) {
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Episode', 
						message:  'Multiple Procedures Cannot Be Added', 
						timeout:   3000 
					});
					return false;
				}
			}
		}
		if(pLength !=""){
			for(var i=1;i<=pLength;i++){
				if(str == document.getElementById('pserviceItemID'+i).value){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Episode', 
						message:  'Procedure Already Added Select It', 
						timeout:   3000 
					});
					return false;
				}
			}
		}
		
		getProcedurePrice(str,payer,payerTarrif,payerGrp,episodeRateType,interPatCat);
	}
	
	function getProcedurePrice(str,payerName,name,payerGrp,rateType,interPatCat)	{
	//alert("str--"+str+"name-----"+name+"payerGrp---"+payerGrp+"rateType---"+rateType);
		var service				=	str;
		var payer				=	name;
		xmlHttp					=	GetXmlHttpObject();
		if(xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url        		=   "ajaxAction.do?dispatch=getProcedureServicePrice&service="+service+"&payer="+payerName+"&payerPlan="+payer+"&payerGroup="+payerGrp+"&rateType="+rateType+"&interPatCat="+interPatCat;
			xmlHttp.onreadystatechange	=	procedureCheck;
			xmlHttp.open("GET",url,true);
			xmlHttp.send(null);
			jQuery.blockUI({ css: { border: 'none', 
									padding: '10px', 
									backgroundColor: '#000', 
									'-webkit-border-radius': '10px', 
									'-moz-border-radius': '10px', 
									opacity: .5, 
									color: '#fff'
								} });
		}
	}
	
	function procedureCheck() {   
		if (xmlHttp.readyState == 4) { 
			var results			=	xmlHttp.responseXML.getElementsByTagName("tag")[0];
			if(results.childNodes[0] != null){ 
				var items		=	results.childNodes[0].nodeValue.split("@");
				var count		=	items.length;
				var i			=	0;
				while(i<count) {
					var itemsval		=	items[i].split("#");
					addRowProceduresTable(items[i],itemsval[4]);
					i++;
				}
				document.getElementById('procedureId').value		=	"";
				jQuery.unblockUI();
			}else{
				jQuery.blockUI( { 
					theme:     true, 
					title:    'Episode', 
					message:  'Service not attached to Selected Payer Plan', 
					timeout:   5000 
				});
			}
		}
	}
	
	function checkServiceAvaileProcedure(iteration){
		var totalProcLength	=	document.getElementById('procedureServiceTblLength').value;
		for(var i=1;i <= totalProcLength;i++){
			if(iteration==i){
				if(document.getElementById('pserviceAvailed'+i).value==1){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Episode', 
						message:  'Process Already Started For Procedure,Cannot be Cancel Service', 
						timeout:   2000 
					});
					document.getElementById('ptxtRow1'+iteration).checked=true;
					return false;
				}else{
					if(!document.getElementById('ptxtRow1'+iteration).checked){
						document.getElementById('ptxtRow1'+iteration).checked=false;
						$('#pdoctorIdForSer'+i).removeClass('validate[required]');
						$('#preasonForCancelSer'+i).addClass('validate[required,custom[onlyLetterSp],maxSize[100]]');
					}else{
						document.getElementById('ptxtRow1'+iteration).checked=true;
						$('#pdoctorIdForSer'+i).addClass('validate[required]');
						$('#preasonForCancelSer'+i).removeClass('validate[required,custom[onlyLetterSp],maxSize[100]]');
					}
				}
			}
		}
	}
	
	$(function() {
		$( "#procedureName" ).autocomplete({
			minLength: 3,
			source: "ajaxAction.do?dispatch=procedureServicesOnlyEpisode",
			open: function(event, ui) {
				$(this).autocomplete("widget").css({
					"width": 500
				});					
			},
			select: function( event, ui ) {
				$( "#procedureName" ).val( ui.item.matName);
				$( "#procedureId" ).val( ui.item.matId);
				document.getElementById("procedureName").readOnly=true;
				$( "#procMatDeptId" ).val( ui.item.matDeptId);
				$( "#procMatDeptDesc" ).val( ui.item.matDeptName);
				$( "#procMatGrpId" ).val( ui.item.matGrpId);
				$( "#procMatGrpDesc" ).val( ui.item.matGrpName);
				
				return false;
			},
			change: function( event, ui ) {
				if(ui.item==null){
					document.getElementById("procedureName").value='';
					document.getElementById("procedureId").value='';
					return false;
				}else{
					document.getElementById("procedureName").readOnly=true;
				}
			}
		}).data( "uiAutocomplete" )._renderItem = function( ul, item ) {
			return $( "<li>" )
			.append( "<a>" + item.matName +"-"+item.matGrpName+"</a>" )
			.appendTo( ul );
		};	
	});
	
	function resetProcedureValue(){
		document.getElementById('procedureId').value="";
		document.getElementById('procedureName').value="";
		document.getElementById('procedureName').readOnly=false;
		document.getElementById('procMatDeptId').value="";
		document.getElementById('procMatDeptDesc').value="";
		document.getElementById('procMatGrpId').value="";
		document.getElementById('procMatGrpDesc').value="";
	}
											
	function addRowProceduresTable(result,val) {
		var items		=	result.split("#");
		var mlastRow	=	document.getElementById('procedureServiceTbl').rows.length-1;
		var tbl 		= 	document.getElementById('procedureServiceTbl');
		var lastRow 	= 	tbl.rows.length;
		// if there's no header row in the table, then iteration = lastRow + 1
		var iteration 	= 	lastRow;
		var row 		= 	tbl.insertRow(lastRow);		
		var cell0 		= 	row.insertCell(0);
		var textNode 	= 	document.createTextNode(iteration);
		cell0.appendChild(textNode);  
		var cell1 		= 	row.insertCell(1);
		var el1 		= 	document.createElement('input');
		el1.type 		= 	'Checkbox';
		el1.name 		= 	'ptxtRow1' + iteration;
		el1.id 			= 	'ptxtRow1' + iteration;
		cell1.appendChild(el1);
		el1.checked		=	true;
		el1.onchange	=	function(){checkServiceAvaileProcedure(iteration)}
		var cell2 		= 	row.insertCell(2);
		//var el2 		= 	document.createTextNode(matgrpdesc);
		//cell2.appendChild(el2);
		
		var el2=document.createElement("div");
		el2.id="pgrpDesc"+iteration;
		el2.name="pgrpDesc"+iteration;
		var textNode = document.createTextNode(items[1]);
		el2.appendChild(textNode);
		cell2.appendChild(el2);
		
		var el21 		= 	document.createElement('input') ;
		el21.type		=	'hidden';
		el21.name		=	'pserviceGroupID'+iteration;
		el21.id			=	'pserviceGroupID'+iteration;
		el21.value		=	items[0];
		cell2.appendChild(el21);				
		var cell3 		=	row.insertCell(3);
		//var el3 		=	document.createTextNode(matdeptdesc);
		//cell3.appendChild(el3); 
		var el3=document.createElement("div");
		el3.id="pdeptDesc"+iteration;
		el3.name="pdeptDesc"+iteration;
		var textNode = document.createTextNode(items[3]);
		el3.appendChild(textNode);
		cell3.appendChild(el3);
		
		var el31 		= 	document.createElement('input') ;
		el31.type		=	'hidden';
		el31.name		=	'pserviceDepartmentID'+iteration;
		el31.id			=	'pserviceDepartmentID'+iteration;
		el31.value		=	items[2];
		cell3.appendChild(el31);
		var cell4 		= 	row.insertCell(4);
		//var el4 	= 	document.createTextNode(matdesc);
		//cell4.appendChild(el4);
		
		var el4=document.createElement("div");
		el4.id="pmatSerDesc"+iteration;
		el4.name="pmatSerDesc"+iteration;
		var textNode = document.createTextNode(items[5]);
		el4.appendChild(textNode);
		cell4.appendChild(el4);

		var el41 		= 	document.createElement('input') ;
		el41.type		=	'hidden';
		el41.name		=	'pserviceItemID'+iteration;
		el41.id			=	'pserviceItemID'+iteration;
		el41.value		=	items[4];
		cell4.appendChild(el41);	 
		var cell5 		= 	row.insertCell(5);
		//var el5 		= 	document.createTextNode("0");
		//cell5.appendChild(el5);
		
		var el5=document.createElement("div");
		el5.id="pservicePriceVal"+iteration;
		el5.name="pservicePriceVal"+iteration;
		var textNode = document.createTextNode(items[7]);
		el5.appendChild(textNode);
		cell5.appendChild(el5);
		
		var el51 		= 	document.createElement('input');
		el51.type 		= 	'hidden';
		el51.name 		= 	'pservicePrice' + iteration;
		el51.id 		= 	'pservicePrice' + iteration;
		el51.value		=	items[7];
		cell5.appendChild(el51);
		var cell6 		= 	row.insertCell(6);
		if(result!=""){
			var el6		 	= 	document.createElement('input');
			//el6.className	=	'input_field_text';
			el6.type		=	'text';
			el6.name 		= 	'pserviceQuantity' + iteration;
			el6.id 			= 	'pserviceQuantity' + iteration;
			el6.value		=	'1';
			el6.size		=	'2';
			el6.readOnly=true;
			el6.className	=	"input_field_text validate[optional,custom[onlyNumbers]]";	
			cell6.appendChild(el6); 
		}else{
			var el6=document.createElement("div");
			el6.id="pserviceQuantity"+iteration;
			el6.name="pserviceQuantity"+iteration;
			var textNode = document.createTextNode("");
			el6.appendChild(textNode);
			cell6.appendChild(el6);
		}
		var cell7 		= 	row.insertCell(7);
		//var el7 		=	document.createTextNode(0);
		//cell7.appendChild(el7);
		
		var el7=document.createElement("div");
		el7.id="puomSer"+iteration;
		el7.name="puomSer"+iteration;
		var textNode = document.createTextNode(items[6]);
		el7.appendChild(textNode);
		cell7.appendChild(el7);
		//cell7.appendChild(el7);				
		var netPrice	=	parseInt(items[7])*el6.value;
		var cell8 		= 	row.insertCell(8);
		var el8=document.createElement("div");
		el8.id="pnetPrice"+iteration;
		el8.name="pnetPrice"+iteration;
		var textNode = document.createTextNode(netPrice);
		el8.appendChild(textNode);
		cell8.appendChild(el8);
		//var el8 		= 	document.createTextNode(netPrice);
		//cell8.appendChild(el8);
				
		var cell10 		= 	row.insertCell(9);
		var el10 		= 	document.createElement('input');
		el10.type 		= 	'checkbox';
		el10.name 		= 	'pservicePriority' + iteration;
		el10.id 		= 	'pservicePriority' + iteration;
		cell10.appendChild(el10);
		var cell11 		= 	row.insertCell(10);
		if(result!=""){
			var el11 		= 	document.createElement('SELECT');
			//el11.type 		= 	'text';
			el11.name 		= 	'pdoctorIdForSer' + iteration;
			el11.id 		= 	'pdoctorIdForSer' + iteration;
			el11.className	=	'input_field_mdropdown validate[required]' ;
			el11.onfocus	=	function(){getRoasterDocotrsList('pdoctorIdForSer' + iteration,document.getElementById('pserviceDepartmentID'+iteration).value)};
			//el11.value 		= 	items[8];
			el11.onchange	=	function(){getDoctorAvailableProCheck('pdoctorIdForSer' + iteration,this.value,document.getElementById('pserviceDepartmentID'+iteration).value)};
			cell11.appendChild(el11);
		}else {
			var el11=document.createElement("div");
			el11.id="pdoctorIdForSer"+iteration;
			el11.name="pdoctorIdForSer"+iteration;
			var textNode = document.createTextNode("1");
			el11.appendChild(textNode);
			cell11.appendChild(el11);
		}
		// new field
		var cell12g 		= 	row.insertCell(11);
		if(result==""){
			var el12g 		= 	document.createElement('input');
			el12g.type 		= 	'text';
			el12g.name 		= 	'preasonForCancelSer' + iteration;
			el12g.id 		= 	'preasonForCancelSer' + iteration;
			el12g.size		=	40;
		}else{
			var el12g 		= 	document.createElement('input');
			el12g.type 		= 	'hidden';
			el12g.name 		= 	'preasonForCancelSer' + iteration;
			el12g.id 		= 	'preasonForCancelSer' + iteration;
		}
		cell12g.appendChild(el12g);
		
		//Order Id
		var cell17 		= 	row.insertCell(12);
		var el17=document.createElement("div");
		el17.id="procOrderId"+iteration;
		el17.name="procOrderId"+iteration;
		cell17.appendChild(el17);
		//Capture From
		var cell18 		= 	row.insertCell(13);
		var el18=document.createElement("div");
		el18.id="procCaptureFrom"+iteration;
		el18.name="procCaptureFrom"+iteration;
		cell18.appendChild(el18);
		//Generated Time
		var cell19 		= 	row.insertCell(14);
		var el19=document.createElement("div");
		el19.id="procGeneratedTime"+iteration;
		el19.name="procGeneratedTime"+iteration;
		cell19.appendChild(el19);

		var cell12 		= 	row.insertCell(15);
		var el12 		= 	document.createElement('input');
		el12.type 		= 	'hidden';
		el12.name 		= 	'ppayerLineID' + iteration;
		el12.id 		= 	'ppayerLineID' + iteration;
		el12.value 		= 	items[9];
		cell12.appendChild(el12);
		//var cell13 		= 	row.insertCell(12);
		var el13 		= 	document.createElement('input');
		el13.type 		= 	'hidden';
		el13.name 		= 	'pserviceRenderedId' + iteration;
		el13.id 		= 	'pserviceRenderedId' + iteration;
		el13.value 		= 	"";
		cell12.appendChild(el13);
		
		var cell14 		= 	row.insertCell(16);
		var el14 		= 	document.createElement('input');
		el14.type 		= 	'hidden';
		el14.name 		= 	'pserviceAvailed' + iteration;
		el14.id 		= 	'pserviceAvailed' + iteration;
		//el13.value 		= 	items[9];
		cell14.appendChild(el14);
		var cell15 		= 	row.insertCell(17);
		var el45 		= 	document.createElement('input') ;
		el45.type		=	'hidden';
		el45.name		=	'pserviceAlias'+iteration;
		el45.id			=	'pserviceAlias'+iteration;
		el45.value		=	items[5];
		cell15.appendChild(el45);	
		
		var cell16		= 	row.insertCell(18);
		var el46 		= 	document.createElement('input') ;
		el46.type		=	'hidden';
		el46.name		=	'pserviceCode'+iteration;
		el46.id			=	'pserviceCode'+iteration;
		el46.value		=	items[10];
		cell15.appendChild(el46);
		var el466 		= 	document.createElement('input') ;
		el466.type		=	'hidden';
		el466.name		=	'serPackId'+iteration;
		el466.id			=	'serPackId'+iteration;
		el466.value		=	items[11];
		cell15.appendChild(el466);	
		
		$.ajax({
			type: "GET",
			url: "ajaxAction.do?dispatch=getDoctorsList",
			dataType:"json",
			success: function(data){
				if(data.Routes.length){
					$.each(data.Routes, function(i,data){
						 $('#pdoctorIdForSer'+iteration).append($('<option>', { 
							value: data.employeeId,
							text : data.firstName 
						}));
					});
				}
			}
		});
		document.saveForm.procedureServiceTblLength.value	=	lastRow;
		resetProcedureValue();
		$("#saveForm").validationEngine(); 
	}	
	//web service
	function getDoctorAvailableProCheck(iterId,empId,deptId) {
		if(empId!="" && deptId!="") {
			document.getElementById('deptIdAtdHC').value	=	deptId;//same property name used for procedure
			document.getElementById('doctorAtdHC').value	=	empId;
		} else {
			document.getElementById('deptIdAtdHC').value	=	"";
			document.getElementById('doctorAtdHC').value	=	"";
		}
		/*var jqxhr = $.post("ajaxAction.do?dispatch=doctorStatuswithdate&empId="+empId,{type: "data",success: function (data) {	}	})
				.done(function(responseText) { 
					if(responseText=="A"){
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Doctor availability', 
							message:  "Doctor is on Leave", 
							timeout:   3000 
						});
						document.getElementById(""+iterId+"").value	=	"";
					}
				})*/
	}
	
   //For Health Check Start
   
   	function checkServiceAvaileHealthCheck(iteration){
		var totalHealthCheckLength	=	document.getElementById('healthCheckServiceTblLength').value;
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
						if(document.getElementById('hserviceItemID'+i).value=="DROP000021"){
							$('#hdoctorIdForSer'+i).removeClass('validate[required]');
							$('#hreasonForCancelSer'+i).addClass('validate[required,custom[onlyLetterSp],maxSize[100]]');
						}
					}
				}
			}else{
				for(var i=1;i <= totalHealthCheckLength;i++){
					if((document.getElementById('healthPackageIdBOM'+iteration).value == document.getElementById('healthPackageIdBOM'+i).value)){
						document.getElementById('htxtRow1'+i).checked	=	true;
						if(document.getElementById('hserviceItemID'+i).value=="DROP000021"){
							$('#hdoctorIdForSer'+i).addClass('validate[required]');
							$('#hreasonForCancelSer'+i).removeClass('validate[required,custom[onlyLetterSp],maxSize[100]]');
						}
					}
				}
			}
		}else{
			//For individual Services
			if(!document.getElementById('htxtRow1'+iteration).checked){
				$('#hreasonForCancelSer'+iteration).addClass('validate[required,custom[onlyLetterSp],maxSize[100]]');
			}else{
				$('#hreasonForCancelSer'+i).removeClass('validate[required,custom[onlyLetterSp],maxSize[100]]');
			}
		}
	}
	
   $(function() {
		$( "#healthCheckName" ).autocomplete({
			minLength: 3,
			source: "ajaxAction.do?dispatch=searchHealthCheckServices",
			open: function(event, ui) {
				$(this).autocomplete("widget").css({
					"width": 500
				});					
			},
			select: function( event, ui ) {
				$( "#healthCheckName" ).val( ui.item.matName);
				$( "#healthCheckId" ).val( ui.item.matId);
				document.getElementById("healthCheckName").readOnly=true;
				$( "#healthMatDeptId" ).val( ui.item.matDeptId);
				$( "#healthMatDeptDesc" ).val( ui.item.matDeptName);
				$( "#healthMatGrpId" ).val( ui.item.matGrpId);
				$( "#healthMatGrpDesc" ).val( ui.item.matGrpName);
				
				return false;
			},
			change: function( event, ui ) {
				if(ui.item==null){
					document.getElementById("healthCheckName").value='';
					document.getElementById("healthCheckId").value='';
					return false;
				}else{
					document.getElementById("healthCheckName").readOnly=true;
				}
			}
		}).data( "uiAutocomplete" )._renderItem = function( ul, item ) {
			return $( "<li>" )
			.append( "<a>" + item.matName +"-"+item.matGrpName+"</a>" )
			.appendTo( ul );
		};	
	});
	
	function resetHealthCheckValue(){
		document.getElementById('healthCheckId').value="";
		document.getElementById('healthCheckName').value="";
		document.getElementById('healthCheckName').readOnly=false;
		document.getElementById('healthMatDeptId').value="";
		document.getElementById('healthMatDeptDesc').value="";
		document.getElementById('healthMatGrpId').value="";
		document.getElementById('healthMatGrpDesc').value="";
	}
	
	function getHealthCheckService() {
		var str			=	document.getElementById('healthCheckId').value;
		var payerLen	=	document.getElementById('payerTblLength').value;
		var episodeRateType	=	document.getElementById('rateTypeIdEpisode').value;
		var interPatCat	=	document.getElementById('interPatientCategory').value;
		var payer		=	"";
		var payerGrp	=	"";
		var payerTarrif =	"";
		for(var i=1;i<=payerLen;i++){
		    if(document.getElementById('payerCheck'+i).checked){
				payer		=	document.getElementById('payerPlan'+i).value;
				payerGrp	=	document.getElementById('customerGroup'+i).value;
				payerTarrif =	document.getElementById('payerTarrif'+i).value;
			}
		}
		if(episodeRateType == "") {
			jQuery.blockUI( { 
				theme:     true, 
				title:    'Episode', 
				message:  'Please Select Rate Type', 
				timeout:   3000 
			});
			return false;
		} 
		if(str == "") {
			jQuery.blockUI( { 
				theme:     true, 
				title:    'Episode', 
				message:  'Enter Service Id', 
				timeout:   3000 
			});
			return false;
		} if(payer == "") {
			jQuery.blockUI( { 
				theme:     true, 
				title:    'Episode', 
				message:  'Select Payer Plan', 
				timeout:   3000 
			});
			return false;
		}
		var totalHealthCheckLength	=	document.getElementById('healthCheckServiceTblLength').value;
		if(totalHealthCheckLength !=""){
			for(var i=1;i<=totalHealthCheckLength;i++){
				if(str == document.getElementById('hserviceItemID'+i).value){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Episode', 
						message:  'Health Package Already Added Select It', 
						timeout:   3000 
					});
					return false;
				}
			}
		}
		getHelthCheckPrice(str,payer,payerTarrif,payerGrp,episodeRateType,interPatCat);
	}
	
	function getHelthCheckPrice(str,payerName,name,payerGrp,rateType,interPatCat)	{
		var service				=	str;
		var payer				=	name;
		xmlHttp					=	GetXmlHttpObject();
		if(xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url        		=   "ajaxAction.do?dispatch=getHelthCheckPrice&service="+service+"&payer="+payerName+"&payerPlan="+payer+"&payerGrp="+payerGrp+"&rateType="+rateType+"&interPatCat="+interPatCat;
			xmlHttp.onreadystatechange	=	healthCheck;
			xmlHttp.open("GET",url,true);
			xmlHttp.send(null);
			jQuery.blockUI({ css: { border: 'none', 
									padding: '10px', 
									backgroundColor: '#000', 
									'-webkit-border-radius': '10px', 
									'-moz-border-radius': '10px', 
									opacity: .5, 
									color: '#fff'
								} });
		}
	}
	
	function healthCheck() {   
		if (xmlHttp.readyState == 4) { 
			var results			=	xmlHttp.responseText;
			if(results != null && results!=""){ 
				var items		=	results.split("@");
				var count		=	items.length;
				var i			=	0;
				while(i<count) {
					var itemsval		=	items[i].split("#");
					addRowHealthCheckTable(items[i],itemsval[4]);
					i++;
				}
				document.getElementById('healthCheckId').value		=	"";
				jQuery.unblockUI();
			}else{
				jQuery.blockUI( { 
					theme:     true, 
					title:    'Episode', 
					message:  'Service not attached to Selected Payer Plan', 
					timeout:   3000 
				});
			}
			//jQuery.unblockUI();
		}
	}

	function addRowHealthCheckTable(result,val) {
		var items		=	result.split("#");
		var mlastRow	=	document.getElementById('healthCheckServiceTbl').rows.length-1;
		var tbl 		= 	document.getElementById('healthCheckServiceTbl');
		var lastRow 	= 	tbl.rows.length;
		var iteration 	= 	lastRow;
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
		
	/* 	var cell9 		= 	row.insertCell(9);
		var el9 		= 	document.createTextNode(items[8]);
		cell9.appendChild(el9);
		var el91 		= 	document.createElement('input');
		el91.type 		= 	'hidden';
		el91.name 		= 	'serviceMinAmt' + iteration;
		el91.id 		= 	'serviceMinAmt' + iteration;
		el91.value		=	items[8];
		cell9.appendChild(el91); */				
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
				//el11.type 		= 	'text';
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
		//el13.value 		= 	items[9];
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
		resetHealthCheckValue();
		$("#saveForm").validationEngine();
	}
	//web service
	function getDoctorAvailableHelthCheck(iterId,empId) {
		/*var jqxhr = $.post("ajaxAction.do?dispatch=doctorStatuswithdate&empId="+empId,{type: "data",success: function (data) {	}	})
				.done(function(responseText) { 
					if(responseText=="A"){
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Doctor availability', 
							message:  "Doctor is on Leave", 
							timeout:   3000 
						});
						document.getElementById(""+iterId+"").value	=	"";
					}
				})*/
	}
	
	function checkPrimaryDoctorCheckBox(iteration,flag){
		if(document.getElementById('episodeId').value==""){
			var a	=	document.getElementById('healthCheckServiceTblLength').value;
			var b;
			for(b=1;b<=a;b++){
				if(document.getElementById('hserviceItemID'+iteration).value=="DROP000021" && document.getElementById('hserviceItemID'+b).value=="DROP000021"){
					if( iteration!=b && document.getElementById('hprimaryConsult'+b).checked) {
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Episode', 
							message:  'Please Select Only One Primary Doctor', 
							timeout:   3000 
						});
						document.getElementById('hprimaryConsult'+iteration).checked=false;
						return false;
					}
				}
			}
			if(document.getElementById('hprimaryConsult'+iteration).checked) {
				document.getElementById('deptIdAtdHC').value	=	document.getElementById('hserviceDepartmentID'+iteration).value;
				document.getElementById('doctorAtdHC').value	=	document.getElementById('hdoctorIdForSer'+iteration).value;
			}else{
				document.getElementById('deptIdAtdHC').value	=	"";
				document.getElementById('doctorAtdHC').value	=	"";
			}
		}else{
			document.getElementById('hprimaryConsult'+iteration).checked=false;
		}
	}
	 //For Health Check END