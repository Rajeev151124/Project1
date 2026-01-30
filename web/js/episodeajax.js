	var xmlHttp;
	var fieldName;
	var stateValue				=	"";

	function GetXmlHttpObject() {
		var xmlHttp				=	null;
		try  {
			xmlHttp				=	new XMLHttpRequest();  // Firefox, Opera 8.0+, Safari
		} catch (e) { 		
			try {
				xmlHttp			=	new ActiveXObject("Msxml2.XMLHTTP");  // Internet Explorer
			} catch (e) {
				xmlHttp			=	new ActiveXObject("Microsoft.XMLHTTP");
			}
		}
		return xmlHttp;
	}

	function getPayerPlan(str,name)	{
		var customergroup		=	str;
		fieldName	 			= 	name;		
		xmlHttp					=	GetXmlHttpObject();
		if(xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url       	 	=   "ajaxAction.do?dispatch=getPayerPlan&customergroup="+customergroup;
			xmlHttp.onreadystatechange	=	stateChangedGeneric;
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
	
	function getInsuranceCompaniesByPayer(str,name)	{
		var payerId				=	str;
		fieldName	 			= 	name;		
		xmlHttp					=	GetXmlHttpObject();
		if(xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url       	 	=   "ajaxAction.do?dispatch=getInsuranceCompaniesByPayer&payerId="+payerId;
			xmlHttp.onreadystatechange	=	stateChangedGeneric;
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
	function stateChangedSelect(){
		if (xmlHttp.readyState == 4) { 
			var combo			=	document.getElementById(fieldName);
			combo.options.length=	0;
			var results			=	xmlHttp.responseXML.getElementsByTagName("tag")[0];
			if(results.childNodes[0] != null) {
				var items		=	results.childNodes[0].nodeValue.split(",");
				var count		=	items.length;
				var i			=	0;
				var j			=	1;
				combo.options[0]= 	new Option('Select');
				while(i<count) {
					var options	=	items[i];
					//	combo.options[i]=new Option(items[i]);
					var m 		= 	new Option(items[i+1],items[i]);
					combo.options[j]=	m;
					if(stateValue != "" && stateValue == items[i+1]) {
						combo.options[j].selected 	= 	true;
					}
					i 			= 	i + 2;
					j 			= 	j + 1;
				}
			}
			jQuery.unblockUI();	
		}
	}
	function stateChanged() { 
		if (xmlHttp.readyState == 4) { 
			var combo			=	document.getElementById(fieldName);
			combo.options.length=	0;
			var results			=	xmlHttp.responseXML.getElementsByTagName("tag")[0];
			if(results.childNodes[0] != null) {
				var items		=	results.childNodes[0].nodeValue.split(",");
				var count		=	items.length;
				var i			=	0;
				var j			=	1;
				//combo.options[0]= 	new Option('');
				combo.options[0] 	= 	new Option('Select','Select');
				while(i<count) {
					var options	=	items[i];
					//	combo.options[i]=new Option(items[i]);
					var m 		= 	new Option(items[i+1],items[i]);
					combo.options[j]=	m;
					if(stateValue != "" && stateValue == items[i+1]) {
						combo.options[j].selected 	= 	true;
					}
					i 			= 	i + 2;
					j 			= 	j + 1;
				}
			}
			jQuery.unblockUI();	
		}
	}
	
	function stateChangedforDoctor() { 
		if (xmlHttp.readyState == 4) { 
			var combo			=	document.getElementById(fieldName);
			combo.options.length=	0;
			var results			=	xmlHttp.responseXML.getElementsByTagName("tag")[0];
			if(results.childNodes[0] != null) {
				var items		=	results.childNodes[0].nodeValue.split(",");
				var count		=	items.length;
				var i			=	0;
				var j			=	1;
				//combo.options[0]= 	new Option('');
				combo.options[0] 	= 	new Option('Select','');
				while(i<count) {
					var options	=	items[i];
					//	combo.options[i]=new Option(items[i]);
					var m 		= 	new Option(items[i+1],items[i]);
					combo.options[j]=	m;
					if(stateValue != "" && stateValue == items[i+1]) {
						combo.options[j].selected 	= 	true;
					}
					i 			= 	i + 2;
					j 			= 	j + 1;
				}
			}
			jQuery.unblockUI();	
		}
	}
	function getServicePrice(str,payerName,name,payerGrp,patientId,episodeId,rateType,interPatCat)	{
	//	alert(str+"---"+payerName+"----"+name+"---"+payerGrp+"----"+patientId+"---"+episodeId+"---"+rateType+"---"+interPatCat);
		var service				=	str;
		var payer				=	name;
		xmlHttp					=	GetXmlHttpObject();
		if(xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url        		=   "ajaxAction.do?dispatch=getServicePriceFromPayer&service="+service+"&payer="+payerName+"&payerPlan="+payer+"&payerGroup="+payerGrp+"&patientId="+patientId+"&episodeId="+episodeId+"&rateType="+rateType+"&interPatCat="+interPatCat;
			xmlHttp.onreadystatechange	=	matChangedSer3;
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
	
	
	function getServicePriceForProfessionalCharges(str,payerName,name,payerGrp,patientId,episodeId,rateType,interPatCat,doctorId)	{
		//alert(str+"---"+payerName+"----"+name+"---"+payerGrp+"----"+patientId+"---"+episodeId+"---"+rateType+"---"+interPatCat);
		var service				=	str;
		var payer				=	name;
		var doctorId			=	doctorId;
		xmlHttp					=	GetXmlHttpObject();
		if(xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url        		=   "ajaxAction.do?dispatch=getServicePriceFromPayer&service="+service+"&payer="+payerName+"&payerPlan="+payer+"&payerGroup="+payerGrp+"&patientId="+patientId+"&episodeId="+episodeId+"&rateType="+rateType+"&interPatCat="+interPatCat+"&doctorId="+doctorId;
			xmlHttp.onreadystatechange	=	matChangedSer1;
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
	function getHelthCheckPriceForClinical(str,payerName,name,payerGrp,patientId,episodeId,rateType,interPatCat)	{
		var service				=	str;
		var payer				=	name;
		xmlHttp					=	GetXmlHttpObject();
		if(xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url        		=   "ajaxAction.do?dispatch=getHelthCheckPriceForClinical&service="+service+"&payer="+payerName+"&payerPlan="+payer+"&payerGrp="+payerGrp+"&patientId="+patientId+"&episodeId="+episodeId+"&rateType="+rateType+"&interPatCat="+interPatCat;
			xmlHttp.onreadystatechange	=	matChangedSer3;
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
	

	function getRadioServicePrice(str,payerName,name,payerGrp,patientId,episodeId,rateType,interPatCat)	{
		
		var service				=	str;
		var payer				=	name;
		xmlHttp					=	GetXmlHttpObject();
		if(xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url        		=   "ajaxAction.do?dispatch=getServicePriceFromPayer&service="+service+"&payer="+payerName+"&payerPlan="+payer+"&payerGroup="+payerGrp+"&patientId="+patientId+"&episodeId="+episodeId+"&rateType="+rateType+"&interPatCat="+interPatCat;
			xmlHttp.onreadystatechange	=	matChangedSer2;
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

	
	function getRadioCheckPriceForClinical(str,payerName,name,payerGrp,patientId,episodeId,rateType,interPatCat)	{
		var service				=	str;
		var payer				=	name;
		xmlHttp					=	GetXmlHttpObject();
		if(xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url        		=   "ajaxAction.do?dispatch=getHelthCheckPriceForClinical&service="+service+"&payer="+payerName+"&payerPlan="+payer+"&payerGrp="+payerGrp+"&patientId="+patientId+"&episodeId="+episodeId+"&rateType="+rateType+"&interPatCat="+interPatCat;
			xmlHttp.onreadystatechange	=	matChangedSer2;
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

	
	function matChangedSer1() {   
		if (xmlHttp.readyState == 4) { 
		 	var results					=	xmlHttp.responseText;
          	if(results != null && results !="") {
				var items		=	results.split("@");
				var count		=	items.length;
				var i			=	0;
				while(i<count) {
					var serviceGroup	=	items[i].split("#");
					if(serviceGroup[0] != 1003) {
						addServiceRows(items[i]);
					} else {
						addPharmacyRows(items[i]);
					}
					i++;
				}
                document.getElementById('serviceId').value				=	"";
				jQuery.unblockUI();
			}else{
				jQuery.blockUI( { 
					theme:     true, 
					title:    'Episode', 
					message:  'Service not attached to Selected Payer Plan', 
					timeout:   3000 
			    });
			}
			
		}
	}
	
	function matChangedSer3() { 
		if (xmlHttp.readyState == 4) { 
		 	var results					=	xmlHttp.responseText;
          	if(results != null && results !="") {
				var items		=	results.split("@");
				var count		=	items.length;
				var i			=	0;
				while(i<count) {
					var serviceGroup	=	items[i].split("#");
					if(serviceGroup[0] != 1003) {
						addServiceRows(items[i]);
					} else {
						addPharmacyRows(items[i]);
					}
					i++;
				}
				document.getElementById('serviceId').value				=	"";
				jQuery.unblockUI();
			}else{
				jQuery.blockUI( { 
					theme:     true, 
					title:    'Episode', 
					message:  'Service not attached to Selected Payer Plan', 
					timeout:   3000 
			    });
			}
			
		}
	}
	
	function matChangedSer2() { 		
		if (xmlHttp.readyState == 4) { 
			var results					=	xmlHttp.responseText;		
			if(results != null && results !="") {
				var items		=	results.split("@");
				var count		=	items.length;
				var i			=	0;
				while(i<count) {
					var serviceGroup	=	items[i].split("#");
					if(serviceGroup[0] != 1003) {
						addRadiotheraphyServiceRows(items[i]);
					} else {
						addPharmacyRows(items[i]);
					}
					i++;
				}
				document.getElementById('radioTheraphyserviceId').value				=	"";
				jQuery.unblockUI();
			}else{
				
				jQuery.blockUI( { 
					theme:     true, 
					title:    'Episode', 
					message:  'Service not attached to Selected Payer Plan', 
					timeout:   3000 
			    });
			}
			
		}
	}


	function getProcedureService(str,name)	{
		var service				=	str;
		var payer				=	name;
		xmlHttp					=	GetXmlHttpObject();
		if(xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url        		=   "ajaxAction.do?dispatch=getProcedureService&service="+service;
			xmlHttp.onreadystatechange	=	matChangedProcedure;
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
	
	function matChangedProcedure() {   
		if (xmlHttp.readyState == 4) { 
			var results			=	xmlHttp.responseXML.getElementsByTagName("tag")[0];
			if(results.childNodes[0] != null){ 
				var items		=	results.childNodes[0].nodeValue.split("@");
				var count		=	items.length;
				var i			=	0;
				while(i<count) {
					var serviceGroup	=	items[i].split("#");
						addRowProceduresTable(items[i]);
					i++;
				}
				document.getElementById('procedureId').value				=	"";
				jQuery.unblockUI();
			}else{
				jQuery.blockUI( { 
					theme:     true, 
					title:    'Episode', 
					message:  'Service not assign to Department and Doctor', 
					timeout:   3000 
			    });
			}
			
		}
	}

	function getBedDetails(payer,payerTarrif,customerGrp,interPatCat) {
		var patientId			=	document.getElementById("patientId").value;
		if(patientId == "") {
			alert("Please Select Patient");
			return false;
		}
		if(document.getElementById('wardNumber').value != "" && document.getElementById('bedNumber').value != "") {
			return false;
		}
		xmlHttp					=	GetXmlHttpObject();
		if(xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url        		=   "ajaxAction.do?dispatch=getBedDetails&patientId="+patientId+"&payer="+payer+"&payerTarrif="+payerTarrif+"&customerGrp="+customerGrp+"&interPatCat="+interPatCat;
			xmlHttp.onreadystatechange	=	getBedandWardDetails;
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
	
	function getBedandWardDetails() { 
		if (xmlHttp.readyState == 4) { 
			var results			=	xmlHttp.responseXML.getElementsByTagName("tag")[0];
			if(results.childNodes[0]!=null){
				var items		=	results.childNodes[0].nodeValue.split(",");
				if(items[0] == "0" && items[1] == "0" && items[2] == "0" && items[3] == "0") {
		
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Episode', 
						message:  'Bed is not booked for Current Date', 
						timeout:   3000 
					});
				} else if(items[4] == "0"){
					
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Episode', 
						message:  'Bed Price is not configured for this payer', 
						timeout:   3000 
					});
				}else{
					document.getElementById('bedNumber').value			=	items[0];
					document.getElementById('wardNumber').value			=	items[1];
					document.getElementById('bedBookingId').value		=	items[2];
					document.getElementById('rateTypeForBookBeds').value=	items[3];
					var items		=	items[4].split("@");
					var count		=	items.length;
					var i			=	0;
					while(i<count) {
						var serviceGroup	=	items[i].split("#");
						addServiceRows(items[i]);
						i++;
					}
					jQuery.unblockUI();
				}
			}
			//jQuery.unblockUI();
		}
	}
	
	function getBedDetailsForModifyPrice(payer,payerTarrif,customerGrp,interPatCat) {
		var patientId			=	document.getElementById("patientId").value;
		if(patientId == "") {
			alert("Please Select Patient");
			return false;
		}
		xmlHttp					=	GetXmlHttpObject();
		if(xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url        		=   "ajaxAction.do?dispatch=getBedDetails&patientId="+patientId+"&payer="+payer+"&payerTarrif="+payerTarrif+"&customerGrp="+customerGrp+"&interPatCat="+interPatCat;
			xmlHttp.onreadystatechange	=	getBedDetailsForModify;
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
	
	function getBedDetailsForModify() { 
		if (xmlHttp.readyState == 4) { 
			var results			=	xmlHttp.responseXML.getElementsByTagName("tag")[0];
			if(results.childNodes[0]!=null){
				var items		=	results.childNodes[0].nodeValue.split(",");
				if(items[4] == "0"){
					//alert("Bed Price is not configured for this payer");
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Episode', 
						message:  'Bed Price is not configured for this payer', 
						timeout:   3000 
					});
				}else{
					var items		=	items[4].split("@");
					var count		=	items.length;
					var i			=	0;
					while(i<count) {
						var serviceGroup	=	items[i].split("#");
						addServiceRows(items[i]);
						i++;
					}
					jQuery.unblockUI();
				}
			}
			//jQuery.unblockUI();
		}
	}
	
	function getServiceAjax(str) {
		if(str.length > 2) {
			document.getElementById('rotating_arrow').style.display	=	"inline";
			var service			=	str;
			xmlHttp				=	GetXmlHttpObject();
			if (xmlHttp == null) {
				alert ("Your browser does not support AJAX!");
				return;
			} else {
				var url        	=   "ajaxAction.do?dispatch=getServiceListAjax&service="+service;
				xmlHttp.onreadystatechange	=	serviceget;
				xmlHttp.open("GET",url,true);
				xmlHttp.send(null);
			}
		} else{
			document.getElementById('rotating_arrow').style.display	=	"none";
			document.getElementById('suggestions').style.display	=	"none";
		}
	}
	
	function serviceget() { 
		if (xmlHttp.readyState == 4)  { 
			var results			=	xmlHttp.responseText;
			document.getElementById('suggestions').style.display	=	"inline";
			document.getElementById('autoSuggestionsList').innerHTML=	results;
			document.getElementById('rotating_arrow').style.display	=	"none";
		}
	}
	
	function fill(thisValue) {
		document.getElementById('serviceId').value					=	thisValue;
		document.getElementById('suggestions').style.display		=	"none";
		document.getElementById('rotating_arrow').style.display		=	"none";
	}
	
	/*  unused methods*/
	function getServiceDocAjax(str){
		if(str.length>1){
			document.getElementById('rotating_arrow').style.display="inline";
			var service=str;
			xmlHttp=GetXmlHttpObject();
			if (xmlHttp==null)	{
				alert ("Your browser does not support AJAX!");
				return;
			} else{
				var url="js/serviceDocListAjax.jsp?service="+service;
				xmlHttp.onreadystatechange=serviceget;
				xmlHttp.open("GET",url,true);
				xmlHttp.send(null);
			}
		} else{
			document.getElementById('rotating_arrow').style.display="none";
			document.getElementById('suggestions').style.display="none";
		}
	}
	function getReferralSource(refID) {
		fieldName 			= 	refID;
		xmlHttp				=	GetXmlHttpObject();
		if (xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url        	=   "ajaxAction.do?dispatch=getReferralSourceList";
			xmlHttp.onreadystatechange	=	stateChangedRS;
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
	
	function stateChangedRS() { 
		if (xmlHttp.readyState == 4) { 
			var combo					=	document.getElementById(fieldName);
			combo.options.length		=	0;
			var results					=	xmlHttp.responseXML.getElementsByTagName("tag")[0];
			if(results != null) {
				if(results.childNodes[0] != null) { 
					var items			=	results.childNodes[0].nodeValue.split(",");
					var count			=	items.length;
					var i				=	0;
					var j				=	1;
					combo.options[0] 	= 	new Option('','');
					while(i < count) {
						//var options	=	items[i];			
						var m 			= 	new Option(items[i+1],items[i]);
						combo.options[j]=	m;
						if(stateValue!="" && stateValue == items[i+1]){
							combo.options[j].selected 	= 	true;
						}
						i 				= 	i + 2;
						j 				= 	j + 1;
					}
				}
			}
			jQuery.unblockUI();
		}
	}
	
	function getDoctorListForDept(deptID,doctorfield){ 
	if(deptId==""){
        return false;
    }
		var deptID 		=	deptID;
		fieldName 		=	doctorfield;
		xmlHttp=GetXmlHttpObject();
		if (xmlHttp==null){
				alert ("Your browser does not support AJAX!");
				return;
		}else{
			var url        =   "ajaxAction.do?dispatch=getDoctorListForDept&deptID="+deptID;
			xmlHttp.onreadystatechange=stateChangedSelect;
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
	
	function getDoctorServicePriceFromPayer(payerGrp,payer,str,doctorId,epRateType,patientId,episodeId,docDeptId,interPatCat)	{
		var payerPlan				=	str;
		var doctorId				=	doctorId;
		
		xmlHttp					=	GetXmlHttpObject();
		if(xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url        		=   "ajaxAction.do?dispatch=getDoctorServicePriceFromPayer&payer="+payer+"&payerPlan="+payerPlan+"&doctorId="+doctorId+"&epRateType="+epRateType+"&payerGrp="+payerGrp+"&patientId="+patientId+"&episodeId="+episodeId+"&docDeptId="+docDeptId+"&interPatCat="+interPatCat;    
			xmlHttp.onreadystatechange	=	matChangedDoctor;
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
	
	function matChangedDoctor() {   
		if (xmlHttp.readyState == 4) { 
			var results			=	xmlHttp.responseXML.getElementsByTagName("tag")[0];
			if(results.childNodes[0] != null){ 
				var items		=	results.childNodes[0].nodeValue.split("@");
				var count		=	items.length;
				var i			=	0;
				//alert(items[i]);
				while(i<count) {
					var serviceGroup	=	items[i].split("#");
						addServiceRows(items[i]);
					i++;
				}
				jQuery.unblockUI();	
			}else{
				deleteDocPrice();
				document.getElementById('consultingDoctor').value		=	"";
				//alert('Consulting not assigned to Selected Payer Plan');
				jQuery.blockUI( { 
					theme:     true, 
					title:    'Episode', 
					message:  'Consulting not assigned to Selected Payer Plan', 
					timeout:   3000 
			    });
			}
			//jQuery.unblockUI();
		}
	}
	
	
	function getRoasterDocotrsList(ccName,deptId) {
		fieldName 			= 	ccName;
		var dept			=	deptId;
		var episodeType		=	document.getElementById("episodeType").value;
		xmlHttp				=	GetXmlHttpObject();
		if (xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			if(episodeType=="ipd" && dept!="" || episodeType=="emg" && dept!="")
			{
				var url        =   "ajaxAction.do?dispatch=getDoctorListForDeptIpd&id="+dept;
			}else{
				var url        	=   "ajaxAction.do?dispatch=getRoasterDocotrsList&id="+dept;
			}
			
			xmlHttp.onreadystatechange	=	stateChangedDoc;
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
	
	function getRoasterDocotrsList1(ccName,deptId) {
		fieldName 			= 	ccName;
		var dept			=	deptId;
		xmlHttp				=	GetXmlHttpObject();
		if (xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url        	=   "ajaxAction.do?dispatch=getRoasterDocotrsList&id="+dept;
			xmlHttp.onreadystatechange	=	stateChangedDoc;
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

	function stateChangedDoc() { 
		if (xmlHttp.readyState == 4) { 
			var combo					=	document.getElementById(fieldName);
			combo.options.length		=	0;
			var results					=	xmlHttp.responseXML.getElementsByTagName("tag")[0];
			if(results.childNodes[0] != null) { 
				var items			=	results.childNodes[0].nodeValue.split(",");
				var count			=	items.length;
				var i				=	0;
				var j				=	1;
				combo.options[0] 	= 	new Option('','');
				while(i < count) {				
					var m 			= 	new Option(items[i+1],items[i]);
					combo.options[j]=	m;
					if(stateValue!="" && stateValue == items[i+1]){
						combo.options[j].selected 	= 	true;
					}
					i 				= 	i + 2;
					j 				= 	j + 1;
				}
				//jQuery.unblockUI();
			}/*else{
				//alert('Rostering Not Done For Doctor');
				jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Discharge Summary', 
			            message:  'Consulting Not Assigned', 
			            timeout:   3000 
			        });
			}*/
			jQuery.unblockUI();
		}
	}
	function stateChangedDocForEpisode() { 
		if (xmlHttp.readyState == 4) { 
			var combo					=	document.getElementById(fieldName);
			var results					=	xmlHttp.responseXML.getElementsByTagName("tag")[0];
			if(results.childNodes[0] != null) { 
				var items			=	results.childNodes[0].nodeValue.split(",");
				var count			=	items.length;
				var i				=	0;
				var j				=	1;
				combo.options[0] 	= 	new Option('','');
				while(i < count) {				
					var m 			= 	new Option(items[i+1],items[i]);
					combo.options[j]=	m;
					if(stateValue!="" && stateValue == items[i+1]){
						combo.options[j].selected 	= 	true;
					}
					i 				= 	i + 2;
					j 				= 	j + 1;
				}
				jQuery.unblockUI();
			}else{
				jQuery.unblockUI();
			}
		}
	}
	function getRateTypeForEpisodeType(ccName,episodeTyp) {
		fieldName 			= 	ccName;
		var epiTyp			=	episodeTyp;
		xmlHttp				=	GetXmlHttpObject();
		if (xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url        	=   "ajaxAction.do?dispatch=getRateTypeForEpisodeType&id="+epiTyp;
			xmlHttp.onreadystatechange	=	stateChangedDocRtype;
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

	function stateChangedDocRtype() { 
		if (xmlHttp.readyState == 4) { 
			var combo					=	document.getElementById(fieldName);
			combo.options.length		=	0;
			var results					=	xmlHttp.responseXML.getElementsByTagName("tag")[0];
			if(results.childNodes[0] != null) { 
				var items			=	results.childNodes[0].nodeValue.split(",");
				//console.log("items--"+items);
				var count			=	items.length;
				var i				=	0;
				var j				=	1;
				combo.options[0] 	= 	new Option('','');
				while(i < count) {				
					var m 			= 	new Option(items[i+1],items[i]);
					combo.options[j]=	m;
					console.log("****"+items[i+1]);
					if(items[i+1]=="OPD GENERAL"){
						combo.options[j].selected 	= 	true;
					}else if(items[i+1]=="HEALTH CHECK"){
						combo.options[j].selected 	= 	true;
					}else if(items[i+1]=="DIAGNOSTIC"){
						combo.options[j].selected 	= 	true;
					}else if(items[i+1]==" PROCEDURES"){
						console.log("proc");
						combo.options[j].selected 	= 	true;
					}else if(items[i+1]=="RADIOTHERAPY"){
						combo.options[j].selected 	= 	true;
					}else if(items[i+1]=="FREE CONSULTATION"){
						combo.options[j].selected 	= 	true;
					}
					//if(j==1){
					//	combo.options[1].selected 	= 	true;
					//}
					i 				= 	i + 2;
					j 				= 	j + 1;
				}
				jQuery.unblockUI();
			}else{
				jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Episode', 
			            message:  'Rate Type Not Assigned To Episode Type', 
			            timeout:   3000 
			        });
			}
			//jQuery.unblockUI();
		}
	}
	function getPriorityZone(treatmentId,priorityVal) {
		fieldName 			= 	treatmentId;
		var priority			=	priorityVal;
		xmlHttp			=	GetXmlHttpObject();
		if (xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url        	=   "ajaxAction.do?dispatch=getEmergencyRatetypeList&priority="+priority;
			xmlHttp.onreadystatechange	=	stateChangedRatetype;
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
	function stateChangedRatetype() { 
		if (xmlHttp.readyState == 4) { 
			var combo					=	document.getElementById(fieldName);
			combo.options.length		=	0;
			var results					=	xmlHttp.responseXML.getElementsByTagName("tag")[0];
			if(results.childNodes[0] != null) { 
				var items			=	results.childNodes[0].nodeValue.split(",");
				var count			=	items.length;
				var i				=	0;
				var j				=	1;
				combo.options[0] 	= 	new Option('','');
				while(i < count) {				
					var m 			= 	new Option(items[i+1],items[i]);
					combo.options[j]=	m;
					if(stateValue!="" && stateValue == items[i+1]){
						combo.options[j].selected 	= 	true;
					}
					i 				= 	i + 2;
					j 				= 	j + 1;
				}
			}
			jQuery.unblockUI();
		}
	}
	
	function getEmgBedDetails(payer,customerGrp,interPatCat) {
		var patientId			=	document.getElementById("patientId").value;
		if(patientId == "") {
			//alert("Please Select Patient");
			jQuery.blockUI( { 
				theme:     true, 
				title:    'Episode', 
				message:  'Please Select Patient', 
				timeout:   3000 
			});
			return false;
		}
		if(document.getElementById('emgbedNumber').value != "" && document.getElementById('emgbedNumber').value != "") {
			return false;
		}
		xmlHttp					=	GetXmlHttpObject();
		if(xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url        		=   "ajaxAction.do?dispatch=getEmgBedDetails&patientId="+patientId+"&payer="+payer+"&customerGrp="+customerGrp+"&interPatCat="+interPatCat;
			xmlHttp.onreadystatechange	=	getEmgBedandWardDetails;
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
	
	function getEmgBedandWardDetails() { 
		if (xmlHttp.readyState == 4) { 
			var results			=	xmlHttp.responseXML.getElementsByTagName("tag")[0];
			if(results.childNodes[0]!=null){
				var items		=	results.childNodes[0].nodeValue.split(",");
				if(items[0] == "0" && items[1] == "0"&& items[2] == "0") {
					//alert("Bed is not booked for Current Date");
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Episode', 
						message:  'Bed is not booked for Current Date', 
						timeout:   3000 
					});
				//jQuery.unblockUI();
				}else{
					document.getElementById('emgbedNumber').value		 =	items[0];
					document.getElementById('rateTypeForBookBeds').value =	items[1];
					document.getElementById('bedBookingId').value		 =	items[2];
				}
			}
			jQuery.unblockUI();
		}
	}
	function getEmgBedDetailsInUpdate(payer,customerGrp,interPatCat) {
		var patientId			=	document.getElementById("patientId").value;
		if(patientId == "") {
			jQuery.blockUI( { 
				theme:     true, 
				title:    'Episode', 
				message:  'Please Select Patient', 
				timeout:   3000 
			});
			return false;
		}
		xmlHttp					=	GetXmlHttpObject();
		if(xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url        		=   "ajaxAction.do?dispatch=getEmgBedDetails&patientId="+patientId+"&payer="+payer+"&customerGrp="+customerGrp+"&interPatCat="+interPatCat;
			xmlHttp.onreadystatechange	=	getEmgBedandWardDetailsInUpdate;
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
	
	function getEmgBedandWardDetailsInUpdate() { 
		if (xmlHttp.readyState == 4) { 
			var results			=	xmlHttp.responseXML.getElementsByTagName("tag")[0];
			if(results.childNodes[0]!=null){
				var items		=	results.childNodes[0].nodeValue.split(",");
				if(items[0] == "0" && items[1] == "0"&& items[2] == "0") {
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Episode', 
						message:  'Bed is not booked for Current Date', 
						timeout:   3000 
					});
				}else{
					document.getElementById('emgbedNumber').value		 =	items[0];
					document.getElementById('rateTypeForBookBeds').value =	items[1];
					document.getElementById('bedBookingId').value		 =	items[2];
					if(items[3]=="R"){
						document.getElementById("priorityzone1").checked=true;
						document.getElementById('erPriorityDesc').value = "Critical";
					}else if(items[3]=="Y"){
						document.getElementById("priorityzone2").checked=true;
						document.getElementById('erPriorityDesc').value = "Urgent";
					}else if(items[3]=="G"){
						document.getElementById("priorityzone3").checked=true;
						document.getElementById('erPriorityDesc').value = "Non-critical";
					}
					$("#treatmentId option[value="+items[1]+"]").attr("selected",true);
					$("#treatmentId option[value!="+items[1]+"]").attr("disabled","disabled");
				}
			}
			jQuery.unblockUI();
		}
	}
	function stateChangedGeneric() { 
		if (xmlHttp.readyState == 4) { 
			var combo					=	document.getElementById(fieldName);
			combo.options.length		=	0;
			var results					=	xmlHttp.responseText;		
			if(results != null && results !="") {
					var items			=	results.split("~");		
					var count			=	items.length;
					var i				=	0;
					var j				=	1;
					combo.options[0] 	= 	new Option('','');
					while(i < count) {
						var m 			= 	new Option(items[i+1],items[i]);
						combo.options[j]=	m;
						if(stateValue!="" && stateValue == items[i+1]){
							combo.options[j].selected 	= 	true;
						}
						i 				= 	i + 2;
						j 				= 	j + 1;
					}
				}
			jQuery.unblockUI();	
		}
	}
	
	function getTransferRoomDetails() {
		var patientId			=	document.getElementById("patientId").value;
		if(patientId == "") {
			alert("Please Select Patient");
			return false;
		}
		if(document.getElementById('roomTransfer').value != "" && document.getElementById('roomTransfer').value != "") {
			return false;
		}
		xmlHttp					=	GetXmlHttpObject();
		if(xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url        		=   "ajaxAction.do?dispatch=getRoomDetails&patientId="+patientId+"";
			xmlHttp.onreadystatechange	=	getTransferRoomDetailsFare;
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
	function getTransferRoomDetailsFare() { 
		if (xmlHttp.readyState == 4) { 
			var results			=	xmlHttp.responseXML.getElementsByTagName("tag")[0];
			if(results.childNodes[0]!=null){
				var items		=	results.childNodes[0].nodeValue.split(",");
				if(items[0] == "0" && items[1] == "0" && items[2] == "0" && items[3] == "0") {
		
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Episode', 
						message:  'Room is not booked for Current Date', 
						timeout:   3000 
					});
				} else if(items[4] == "0"){
					
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Episode', 
						message:  'Room Price is not configured for this payer', 
						timeout:   3000 
					});
				}else{
					document.getElementById('roomTransfer').value			=	items[0];
					var items		=	items[4].split("@");
					var count		=	items.length;
					var i			=	0;
					while(i<count) {
						var serviceGroup	=	items[i].split("#");
						addServiceRows(items[i]);
						i++;
					}
					jQuery.unblockUI();
				}
			}
			//jQuery.unblockUI();
		}
	}
	function getRoomDetails() {
		var patientId			=	document.getElementById("patientId").value;
		if(patientId == "") {
			alert("Please Select Patient");
			return false;
		}
		if(document.getElementById('room').value != "" && document.getElementById('room').value != "") {
			return false;
		}
		xmlHttp					=	GetXmlHttpObject();
		if(xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url        		=   "ajaxAction.do?dispatch=getRoomDetails&patientId="+patientId+"";
			xmlHttp.onreadystatechange	=	getRoomDetailsFare;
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
	function getRoomDetailsFare() { 
		if (xmlHttp.readyState == 4) { 
			var results			=	xmlHttp.responseXML.getElementsByTagName("tag")[0];
			if(results.childNodes[0]!=null){
				var items		=	results.childNodes[0].nodeValue.split(",");
				if(items[0] == "0" && items[1] == "0" && items[2] == "0" && items[3] == "0") {
		
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Episode', 
						message:  'Room is not booked for Current Date', 
						timeout:   3000 
					});
				} else if(items[4] == "0"){
					
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Episode', 
						message:  'Room Price is not configured for this payer', 
						timeout:   3000 
					});
				}else{
					document.getElementById('room').value			=	items[0];
					document.getElementById('bookingId').value		=	items[2];
					document.getElementById('nods').value			=	items[4];
					var items		=	items[5].split("@");
					var count		=	items.length;
					var i			=	0;
					while(i<count) {
						var serviceGroup	=	items[i].split("#");
						addServiceRows(items[i]);
						i++;
					}
					jQuery.unblockUI();
				}
			}
			//jQuery.unblockUI();
		}
	}
	//added by varshini
	function getOnlineReg(str,payerName,name,payerGrp,patientId,episodeId,rateType,interPatCat)	{
		//	alert(str+"---"+payerName+"----"+name+"---"+payerGrp+"----"+patientId+"---"+episodeId+"---"+rateType+"---"+interPatCat);
			var service				=	str;
			var payer				=	name;
			xmlHttp					=	GetXmlHttpObject();
			if(xmlHttp == null) {
				alert ("Your browser does not support AJAX!");
				return;
			} else {
				var url        		=   "ajaxAction.do?dispatch=getServicePriceFromPayer&service="+service+"&payer="+payerName+"&payerPlan="+payer+"&payerGroup="+payerGrp+"&patientId="+patientId+"&episodeId="+episodeId+"&rateType="+rateType+"&interPatCat="+interPatCat;
				xmlHttp.onreadystatechange	=	onlineReg1;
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
		
	//added by varshini
	function onlineReg1() {   
		if (xmlHttp.readyState == 4) { 
		 	var results					=	xmlHttp.responseText;
			//document.getElementById('onlineTblLength').value = 0;
			if(document.getElementById("onlineTblLength").value>0 || document.getElementById("onlineTblLength").value!=""){
				$("#onlineTbl tr:last").remove();
				document.getElementById("onlineTblLength").value=0;
			}
          	if(results != null && results !="") {
				console.log('------------'+document.getElementById('onlineTblLength').value);
				var items		=	results.split("@");
				var count		=	items.length;
				var i			=	0;
				while(i<count) {
					var serviceGroup	=	items[i].split("#");
					addOnlineRegRows(items[i]);
					i++;
				}
				document.getElementById("onlineId1").style.display	=	"table-row";
				jQuery.unblockUI();
				
			}else{
				document.getElementById("online2").checked=true;
				document.getElementById("onlineId1").style.display	=	"none";
				jQuery.blockUI( { 
					theme:     true, 
					title:    'Episode', 
					message:  'Price not attached to Selected Payer Plan', 
					timeout:   3000 
			    });
			}
			
		}
	}
	
	//sagar

	function getOPDServicePrice(payerGrp,payer,str,doctorId,epRateType,patientId,episodeId,docDeptId,interPatCat)	{
		var payerPlan				=	str;
		var doctorId				=	doctorId;
		
		xmlHttp					=	GetXmlHttpObject();
		if(xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url        		=   "ajaxAction.do?dispatch=getOPDServicePrice&payer="+payer+"&payerPlan="+payerPlan+"&doctorId="+doctorId+"&epRateType="+epRateType+"&payerGrp="+payerGrp+"&patientId="+patientId+"&episodeId="+episodeId+"&docDeptId="+docDeptId+"&interPatCat="+interPatCat;    
			xmlHttp.onreadystatechange	=	matChangedDoctor1;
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
	
	function matChangedDoctor1() {   
		if (xmlHttp.readyState == 4) { 
			var results			=	xmlHttp.responseXML.getElementsByTagName("tag")[0];
			if(results.childNodes[0] != null){ 
				var items		=	results.childNodes[0].nodeValue.split("@");
				var count		=	items.length;
				var i			=	0;
				while(i<count) {
					var serviceGroup	=	items[i].split("#");
						addServiceRows1(items[i]);
					i++;
				}
				jQuery.unblockUI();	
			}else{
				deleteDocPrice();
				document.getElementById('consultingDoctor').value		=	"";
				//alert('Consulting not assigned to Selected Payer Plan');
				jQuery.blockUI( { 
					theme:     true, 
					title:    'Episode', 
					message:  'Consulting not assigned to Selected Payer Plan', 
					timeout:   3000 
			    });
			}
			//jQuery.unblockUI();
		}
	}
		//function getIPBedDetails(payerGrp,payer,payerTariff,bedId,interPatCat)	{
		function getIPBedDetails()	{
			//alert("basjb");
			//var payerPlan				=	str;
		//	var doctorId				=	doctorId;
			
			xmlHttp					=	GetXmlHttpObject();
			if(xmlHttp == null) {
				alert ("Your browser does not support AJAX!");
				return;
			} else {
				var url        		=   "ajaxAction.do?dispatch=fetchBedPriceDetails&customerGrp="+payerGrp+"&payer="+payer+"&payerTarrif="+payerTariff+"&bedID="+bedId+"&interPatCat="+interPatCat;    
				xmlHttp.onreadystatechange	=	matChangedBedDetails;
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
		
		function getStoresGrGoods(str,name){
			var profit=str;
			fieldName = name;
			xmlHttp=GetXmlHttpObject();
			if (xmlHttp==null)
			{
				alert ("Your browser does not support AJAX!");
				return;
			} 
			else
			{
				//var url="js/stores.jsp?locationId="+profit;
				var url							=	"ajaxAction.do?dispatch=stores&locationId="+profit;
				xmlHttp.onreadystatechange=stateChangedGr;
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
		function stateChangedGr() {
		if (xmlHttp.readyState == 4) { 
			var combo					=	document.getElementById(fieldName);
			combo.options.length		=	0;
			var results					=	xmlHttp.responseXML.getElementsByTagName("tag")[0];	
			
			if(results != null) {
				if(results.childNodes[0] != null) { 
					var items			=	results.childNodes[0].nodeValue.split(",");		
					var count			=	items.length;
					var i				=	0;
					var j				=	1;
					var mm          =   new Option('','');
					combo.options[0]    =	mm;
					console.log('Gopi--'+items);
					while(i < count) {
						//var options	=	items[i];	
						var m 			= 	new Option(items[i+1],items[i]);
						combo.options[j]=	m;
						//console.log('****varshini**--'+m);
						
						combo.options[0].selected 	= 	true;
						if(stateValue!="" && stateValue == items[i]){
							//combo.options[j].selected 	= 	true;
						}
						i 				= 	i + 2;
						j 				= 	j + 1;
					}
				}
			}
			jQuery.unblockUI();	
		}
	}
		function getDoctorServicePriceMatrixFromPayer(payerGrp, payer, str, doctorId, epRateType, patientId, episodeId, docDeptId, interPatCat) {
		    var payerPlan = str;

		    xmlHttp = GetXmlHttpObject();

		    if (xmlHttp == null) {
		        alert("Your browser does not support AJAX!");
		        return;
		    } else {
		        var url = "ajaxAction.do?dispatch=getDoctorServicePriceMatrixFromPayer&payer=" + payer + "&payerPlan=" + payerPlan + "&doctorId=" + doctorId + "&epRateType=" + epRateType + "&payerGrp=" + payerGrp + "&patientId=" + patientId + "&episodeId=" + episodeId + "&docDeptId=" + docDeptId + "&interPatCat=" + interPatCat;

		        xmlHttp.onreadystatechange = matChangedDoctorForOpd;
		        xmlHttp.open("GET", url, true);
		        xmlHttp.send(null);

		        jQuery.blockUI({
		            css: {
		                border: 'none',
		                padding: '10px',
		                backgroundColor: '#000',
		                '-webkit-border-radius': '10px',
		                '-moz-border-radius': '10px',
		                opacity: .5,
		                color: '#fff'
		            }
		        });
		    }
		}

		function matChangedDoctorForOpd() {
		    if (xmlHttp.readyState == 4) {
		        var results = xmlHttp.responseXML.getElementsByTagName("tag")[0];
				if (results.childNodes[0] != null) {
		            var items = results.childNodes[0].nodeValue.split("@");
		            var itemCount = items.length;
		            var index = 0;
					while (index < itemCount) {
		                var serviceGroup = items[index].split("#");
		                addServiceRows(items[index]);
		                index++;
		            }

		            jQuery.unblockUI();
		        } else {
		            deleteDocPrice();
		            document.getElementById('consultingDoctor').value = "";
		            jQuery.blockUI({
		                theme: true,
		                title: 'Episode',
		                message: 'Consulting not assigned to Selected Payer Plan',
		                timeout: 3000
		            });
		        }
		    }
		}

function getServicePriceMatrix(str,payerName,name,payerGrp,patientId,episodeId,rateType,interPatCat)	{
			//	alert(str+"---"+payerName+"----"+name+"---"+payerGrp+"----"+patientId+"---"+episodeId+"---"+rateType+"---"+interPatCat);
				var service				=	str;
				var payer				=	name;
				xmlHttp					=	GetXmlHttpObject();
				if(xmlHttp == null) {
					alert ("Your browser does not support AJAX!");
					return;
				} else {
					var url        		=   "ajaxAction.do?dispatch=getServicePriceMatrixFromPayer&service="+service+"&payer="+payerName+"&payerPlan="+payer+"&payerGroup="+payerGrp+"&patientId="+patientId+"&episodeId="+episodeId+"&rateType="+rateType+"&interPatCat="+interPatCat;
					xmlHttp.onreadystatechange	=	matChangedSer3;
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
			
//Added by Vittal

function getHelthCheckPriceForClinical1(str,payerName,name,payerGrp,patientId,episodeId,rateType,interPatCat)	{
		var service				=	str;
		var payer				=	name;
		xmlHttp					=	GetXmlHttpObject();
		if(xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url        		=   "ajaxAction.do?dispatch=getHelthCheckPriceForClinical&service="+service+"&payer="+payerName+"&payerPlan="+payer+"&payerGrp="+payerGrp+"&patientId="+patientId+"&episodeId="+episodeId+"&rateType="+rateType+"&interPatCat="+interPatCat;
			xmlHttp.onreadystatechange	=	matChangedSer4;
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
		
		
	function matChangedSer4() { 
		if (xmlHttp.readyState == 4) { 
		 	var results					=	xmlHttp.responseText;
          	if(results != null && results !="") {
				var items		=	results.split("@");
				var count		=	items.length;
				var i			=	0;
				while(i<count) {
					var serviceGroup	=	items[i].split("#");
					if(serviceGroup[0] != 1003) {
						addRadiotheraphyServiceRows(items[i]);
					} else {
						addPharmacyRows(items[i]);
					}
					i++;
				}
				document.getElementById('serviceId').value				=	"";
				jQuery.unblockUI();
			}else{
				jQuery.blockUI( { 
					theme:     true, 
					title:    'Episode', 
					message:  'Service not attached to Selected Payer Plan', 
					timeout:   3000 
			    });
			}
			
		}
	}		
	function getDoctorServicePriceFromPayerwithzerofee(payerGrp,payer,str,doctorId,epRateType,patientId,episodeId,docDeptId,interPatCat,zerofee)	{
		
		var payerPlan				=	str;
		var doctorId				=	doctorId;
		
		xmlHttp					=	GetXmlHttpObject();
		if(xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url        		=   "ajaxAction.do?dispatch=getDoctorServicePriceFromPayerwithzeroFee&payer="+payer+"&payerPlan="+payerPlan+"&doctorId="+doctorId+"&epRateType="+epRateType+"&payerGrp="+payerGrp+"&patientId="+patientId+"&episodeId="+episodeId+"&docDeptId="+docDeptId+"&interPatCat="+interPatCat+"&zerofee="+zerofee;    
			xmlHttp.onreadystatechange	=	matChangedDoctor;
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
	
	function getDeptListForToCrossReferral(val){
		document.getElementById('toSpecialityName').value="";
		document.getElementById('toDoctorName').value="";
		getDepartmentListFromMedicalDiscipline(val,'toSpecialityName');
	}	
	function getDepartmentListFromMedicalDiscipline(str,serId)	{
		if(str == ""){
			return false;
		}
		var disId	  		=	str;
		fieldName	 		= 	serId;		
		xmlHttp				=	GetXmlHttpObject();
		// Add this block to avoid unnecessary AJAX when 'Select' is chosen
		if (!disId || disId.trim() === "") {
			// Optionally clear the dependent dropdown
			document.getElementById(fieldName).innerHTML = '<option value="">Select</option>';
			// Remove the UI block if set
			jQuery.unblockUI();
			return;
		}

		if(xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url1        =   "ajaxAction.do?dispatch=getDepartmentListFromMedicalDiscipline&id="+disId;
			xmlHttp.onreadystatechange	=	stateChanged;
			xmlHttp.open("GET",url1,true);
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
	function stateChanged() { 
		if (xmlHttp.readyState == 4) { 
			var combo			=	document.getElementById(fieldName);
			combo.options.length=	0;
			var results			=	xmlHttp.responseXML.getElementsByTagName("tag")[0];
			if(results.childNodes[0] != null) {
				var items		=	results.childNodes[0].nodeValue.split(",");
				var count		=	items.length;
				var i			=	0;
				var j			=	1;
				combo.options[0]= 	new Option('');
				while(i<count) {
					var options	=	items[i];
					//	combo.options[i]=new Option(items[i]);
					var m 		= 	new Option(items[i+1],items[i]);
					combo.options[j]=	m;
					if(stateValue != "" && stateValue == items[i+1]) {
						combo.options[j].selected 	= 	true;
					}
					i 			= 	i + 2;
					j 			= 	j + 1;
				}
			}
			jQuery.unblockUI();	
		}
	}
	function getMasterTableIdsAndNamesForDeptAndMedDescId(str,serId)	{
		console.log("---------episodeajax------");
		var disId	  		=	str;
		fieldName	 		= 	serId;
		var medicalDisciplineId	=	document.getElementById('medicalDiscipline').value;
		xmlHttp				=	GetXmlHttpObject();
		// Add this block to avoid unnecessary AJAX when 'Select' is chosen
		if (!disId || disId.trim() === "") {
			// Optionally clear the dependent dropdown
			document.getElementById(fieldName).innerHTML = '<option value="">Select</option>';
			// Remove the UI block if set
			jQuery.unblockUI();
			return;
		}
		if(xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url1        =   "ajaxAction.do?dispatch=getMasterTableIdsAndNamesForDeptAndMedDescId&id="+disId+"&medicalDisciplineId="+medicalDisciplineId;
			xmlHttp.onreadystatechange	=	stateChangedforDoctor;
			xmlHttp.open("GET",url1,true);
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
	
	function getDoctorServicePriceFromPayerMedicalDisp(payerGrp,payer,str,doctorId,epRateType,patientId,episodeId,docDeptId,interPatCat,medDispId,patCatogory)	{
		//alert("mm"+medDispId);
		var payerPlan				=	str;
		var doctorId				=	doctorId;
		
		xmlHttp					=	GetXmlHttpObject();
		if(xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url        		=   "ajaxAction.do?dispatch=getDoctorServicePriceFromPayerMedicalDiscipline&payer="+payer+"&payerPlan="+payerPlan+"&doctorId="+doctorId+"&epRateType="+epRateType+"&payerGrp="+payerGrp+"&patientId="+patientId+"&episodeId="+episodeId+"&docDeptId="+docDeptId+"&interPatCat="+interPatCat+"&medDispId="+medDispId+"&patCatogory="+patCatogory;    
			xmlHttp.onreadystatechange	=	matChangedDoctor;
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
	
	function matChangedDoctor() {   
		if (xmlHttp.readyState == 4) { 
			var results			=	xmlHttp.responseXML.getElementsByTagName("tag")[0];
			if(results.childNodes[0] != null){ 
				var items		=	results.childNodes[0].nodeValue.split("@");
				var count		=	items.length;
				var i			=	0;
				while(i<count) {
					var serviceGroup	=	items[i].split("#");
						addServiceRows(items[i]);
					i++;
				}
				jQuery.unblockUI();	
			}else{
				deleteDocPrice();
				document.getElementById('consultingDoctor').value		=	"";
				jQuery.blockUI( { 
					theme:     true, 
					title:    'Episode', 
					message:  'Consulting not assigned to Selected Payer Plan', 
					timeout:   3000 
			    });
			}
		}
	}
	
	function changeDepartmentSelectionForToCrossRefferal(val){
		getMasterTableIdsAndNamesForDeptAndMedDescId1(val,'toDoctorName');
		//getMasterTableIdsAndNamesForDeptAndMedDescIdForToCrossReferral(val,'toDoctorName');
	}
	function getMasterTableIdsAndNamesForDeptAndMedDescId1(str,serId)	{
		console.log("---------episodeajax------");
		var disId	  		=	str;
		fieldName	 		= 	serId;
		var medicalDisciplineId	=	document.getElementById('toMedicalDiscipline').value;
		xmlHttp				=	GetXmlHttpObject();
		if(xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url1        =   "ajaxAction.do?dispatch=getMasterTableIdsAndNamesForDeptAndMedDescId&id="+disId+"&medicalDisciplineId="+medicalDisciplineId;
			xmlHttp.onreadystatechange	=	stateChanged;
			xmlHttp.open("GET",url1,true);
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
	