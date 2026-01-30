var xmlHttp;
var xmlHttp1; // for second Ajax method
var fieldName;
var stateValue;
var idField	;// for getting the vslue of gl account id used in method getPrimaryCostElementDesc
var iteration;//used in rfq
var purId;//used in rfq
var fieldName2//used in rfq
var processName//used for diffrentiating Contract and RFQ
var estimatedAge//used for findDOBFromAge
function getDescFromId(desc,id){
	var skillsSelect = document.getElementById(""+id+"");
	var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
	document.getElementById(""+desc+"").value=selectedText;
}
//added For generic Based Drugs
function getDrugsBasedOnGeneric(str,name){
		var allergen	=	str;
		fieldName		=	name;
		xmlHttp=GetXmlHttpObject();
		if (xmlHttp==null)
		{
			alert ("Your browser does not support AJAX!");
			return;
		} 
		else
		{
			var url = "ajaxAction.do?dispatch=getDrugsBasedOnGeneric&allergyCategoryID="+allergen;
			xmlHttp.onreadystatechange=stateChangedDrugsBasedOnGeneric;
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
function stateChangedDrugsBasedOnGeneric() { 
	if (xmlHttp.readyState == 4) { 
		var combo					=	document.getElementById(fieldName);
		combo.options.length		=	0;
		var results					=	xmlHttp.responseText;		
		if(results != null && results !="") {
			var items			=	results.split("~");		
			var count			=	items.length;
			var i				=	0;
			var j				=	2;
			combo.options[0] 	= 	new Option('','');
			combo.options[1] 	= 	new Option('Others','others');
			while(i < count) {
				var m 			= 	new Option(items[i+1],items[i]);
				combo.options[j]=	m;
				if(stateValue!="" && stateValue == items[i+1]){
					combo.options[j].selected 	= 	true;
				}
				i 				= 	i + 2;
				j 				= 	j + 1;
			}
		}else{
			combo.options[1] 	= 	new Option('Others','others');
		}
		jQuery.unblockUI();	
	}
}

$(document).ready(function() {
	// Disable autocomplete for all text input fields in the form
	$("input[type=text]").attr("autocomplete", "off");
});
	//Used in group Jayasree.Y
	function getStates(str,state1)	{
		var country	  		=	str;
		fieldName	 		= 	state1;		
		xmlHttp				=	GetXmlHttpObject();
		if(xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url1        =   "ajaxAction.do?dispatch=getStates&country="+country;
			//var url			=	"js/States.jsp?country="+country;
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
	function getStatesForExtPatientId(str,state1)	{
		var country	  		=	str;
		fieldName	 		= 	state1;		
		xmlHttp				=	GetXmlHttpObject();
		if(xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url1        =   "ajaxAction.do?dispatch=getStates&country="+country;
			xmlHttp.onreadystatechange	=	stateChanged;
			xmlHttp.open("GET",url1,true);
			xmlHttp.send(null);
		}
	}
	function getBedName(str,name) {
		var nursingStationId			=	str;
		fieldName 			= 	name; 
		xmlHttp				=	GetXmlHttpObject();
		if (xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url			=	"ajaxAction.do?dispatch=getBedName&nursingStationId="+nursingStationId;
			xmlHttp.onreadystatechange	=	stateChanged;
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
	function getSurgeonList(deptId,name) {
		fieldName 	    = 	name;
		var deptId		=	deptId;
		xmlHttp			=	GetXmlHttpObject();
		if (xmlHttp	==	null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url		=	"ajaxAction.do?dispatch=getSurgeonList&deptId="+deptId;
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
	function getAnesthesiologistList(deptId,name) {
		fieldName 	    = 	name;
		var deptId		=	deptId;
		xmlHttp			=	GetXmlHttpObject();
		if (xmlHttp	==	null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url		=	"ajaxAction.do?dispatch=getAnesthesiologistList&deptId="+deptId;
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
	function getTestNames(str,state1)	{
		var labid	  		=	str;
		fieldName	 		= 	state1;		
		xmlHttp				=	GetXmlHttpObject();
		if(xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url1        =   "ajaxAction.do?dispatch=getTestNames&labid="+labid;
			//var url			=	"js/States.jsp?country="+country;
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
	function getIpdPackagesByPayerandRateType(str,str1,str2,pack)	{/*Anil recent methods*/
		var rateType	  	=	str;
		var payer	  		=	str1;
		var payerTarrif		=	str2;
		fieldName	 		= 	pack;		
		xmlHttp				=	GetXmlHttpObject();
		if(xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url1        =   "ajaxAction.do?dispatch=getIpdPackagesByPayerandRateType&rateType="+rateType+"&payer="+payer+"&payerTarrif="+payerTarrif;
			//var url			=	"js/States.jsp?country="+country;
			xmlHttp.onreadystatechange	=	stateChangedGeneric;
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
	function getGlAccountsFromCostComponent(str,glId)	{
		if(str==""){
			return false;
		}
		var cComId	  		=	str;
		fieldName	 		= 	glId;		
		xmlHttp				=	GetXmlHttpObject();
		if(xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url1        =   "ajaxAction.do?dispatch=getGlAccountsFromCostComponent&id="+cComId;			
			xmlHttp.onreadystatechange	=	ccToGlstateChanged;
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
	function ccToGlstateChanged() { 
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
					combo.options[0] 	= 	new Option('');
					while(i < count) {
						//var options	=	items[i];	
						var com			=	items[i+1].split(":");
						var m 			= 	new Option(com[1],items[i]);
						combo.options[j]=	m;
						combo.options[j].setAttribute("label",com[0]);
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
	function getServiceEntityFromVendor(str,serId)	{
		var venId	  		=	str;
		fieldName	 		= 	serId;		
		xmlHttp				=	GetXmlHttpObject();
		if(xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url1        =   "ajaxAction.do?dispatch=getServiceEntityFromVendor&id="+venId;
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
	function getPurchaseUnitFromVendor(str,purId)	{
		var venId	  		=	str;
		fieldName	 		= 	purId;		
		xmlHttp				=	GetXmlHttpObject();
		if(xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url1        =   "ajaxAction.do?dispatch=getPurchaseUnitFromVendor&id="+venId;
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
	function getLocFromPUandSE(serId,purId)	{
		xmlHttp				=	GetXmlHttpObject();
		if(xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url1        =   "ajaxAction.do?dispatch=getLocFromPUandSE&serId="+serId+"&purId="+purId;
			xmlHttp.onreadystatechange	=	serEntityAndPurUnitstateChanged;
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
	function serEntityAndPurUnitstateChanged(){ 
		if (xmlHttp.readyState==4){ 
			var result=xmlHttp.responseText;
			if(result!=null){
				var items=result.split(",");
				var length=0;
				if(document.getElementById('prTableLength').value!="" && document.getElementById('prTableLength').value!="0"){
					length=document.getElementById('prTableLength').value;
				}
				if(document.getElementById('tablelength').value!="" && document.getElementById('tablelength').value!="0"){
					length=document.getElementById('tablelength').value;
				}
				var k=0;
				var flag=true;
				var aa=0;
				var count=0;
				while(k<items.length-1){
					for(var i=1;i<=length;i++){
						if(document.getElementById('location'+i).value!=""){	
							aa=1;
							if(document.getElementById('location'+i).value==items[k]){
								count++;
							}
						}
					}
				   k++;	
				}
				if(count!=length && aa==1){
					alert("Purchase Unit not assigned to Location");
					document.getElementById('purUnit').value="";
					jQuery.unblockUI();
					return false;
				}
			}else{
				alert("Purchase Unit not assigned to Location");
				document.getElementById('purUnit').value="";
				jQuery.unblockUI();
				return false;
			}
			jQuery.unblockUI();	
		}
	}
	function getServiceWithLocation(value,detail,it,puid){
		fieldName = detail;
		purId=puid;
		iteration=it;
		xmlHttp=GetXmlHttpObject();
		if (xmlHttp==null){
			alert ("Your browser does not support AJAX!");
			return;
		}else{
			var url="ajaxAction.do?dispatch=getLocAndSerEntityId&serId="+value+"&name="+detail+"&puid="+puid;
			xmlHttp.onreadystatechange=serviceChange;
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
	function serviceChange(){ 
		if (xmlHttp.readyState==4){ 
			var result=xmlHttp.responseText;
			var items=result.split(",");
			var length=0;
			if(document.getElementById('prTableLength').value!="" && document.getElementById('prTableLength').value!="0"){
				length=document.getElementById('prTableLength').value;
			}
			if(document.getElementById('tablelength').value!="" && document.getElementById('tablelength').value!="0"){
				length=document.getElementById('tablelength').value;
			}
			var k=0;
			var flag=true;
			var aa=0;
			var count=0;
			if(fieldName=='service'){
				while(k<items.length-1){
					for(var i=1;i<=length;i++){
						if(document.getElementById('location'+i).value!=""){	
							aa=1;
							if(document.getElementById('location'+i).value==items[k]){
								count++;
							}
						}
					}
					k++;	
				}
				if(count!=length && aa==1){
					alert("Location not assigned to selected Service Entity");
					document.getElementById('serviceEntity').value="";
					jQuery.unblockUI();
					return false;
				}
				getPurchaseUnitFromVendor(document.getElementById('vendor').value,'purUnit');
			}
			if(fieldName=='location'){
				if(document.getElementById('serviceEntity').value!=""){	
					if(document.getElementById('serviceEntity').value!=items[0]){
						if(purId=="")
							alert("Service Entity not assigned to selected Location");
						else
							alert("Purchase Unit not assigned to Location");
						document.getElementById('location'+iteration).value="";
						jQuery.unblockUI();
						return false;
					}
				}
				getMaterialStoreCheck(document.getElementById('matId'+iteration).value, iteration,'matGrp'+iteration)
			}
			jQuery.unblockUI();	
		}
	}
	function getMaterialStoreCheck(str,itn,name2){
		var matId=str;
		fieldName2 = name2;
		iteration=itn;   
		xmlHttp=GetXmlHttpObject();
		if (xmlHttp==null){
			alert ("Your browser does not support AJAX!");
			return;
		}else{
			var url        =   "ajaxAction.do?dispatch=getUOMCheckByMaterial&matId="+matId;
			xmlHttp.onreadystatechange=materialStoreChange;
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
	function materialStoreChange(){ 
		if (xmlHttp.readyState==4){
			var length=0;
			if(document.getElementById('prTableLength').value!="" && document.getElementById('prTableLength').value!="0"){
				length=document.getElementById('prTableLength').value;			
			}
			if(document.getElementById('tablelength').value!="" && document.getElementById('tablelength').value!="0"){
				length=document.getElementById('tablelength').value;
			}
			var result=xmlHttp.responseText;
			if(result!=null && result!=""){
				var uom=result.split("-");
				var k=0;
				var aa=0;
				var count=0;
				var count1=0;
				if(uom[2]!=null){
					var locstore=uom[2].split(",");
					while(k<locstore.length){
						if(document.getElementById('location'+iteration).value!=""){
							aa=1;		
							if(document.getElementById('location'+iteration).value==locstore[k]){
								count++;
								getStoreByLocation(document.getElementById('location'+iteration).value,'store'+iteration);			
							}
						}
						k=k+2;	
					}
					if(count<1 && aa==1){
						alert("Material not assigned to Location");
						document.getElementById('location'+iteration).value="";
						document.getElementById('store'+iteration).value="";
						jQuery.unblockUI();
						return false;
					}			
				}
			}else{
				alert("Material not assigned to Location");
				document.getElementById('location'+iteration).value="";
				document.getElementById('store'+iteration).value="";
				jQuery.unblockUI();
				return false;
			}
			jQuery.unblockUI();
		}
	}
	function getStoreByLocation(str,name){
		var location=str;
		fieldName = name;
		//alert(name);
		xmlHttp=GetXmlHttpObject();
		if (xmlHttp==null){
			alert ("Your browser does not support AJAX!");
			return;
		}else{
			var url        =   "ajaxAction.do?dispatch=getStoresListByLocationId&locId="+location;
			xmlHttp.onreadystatechange=stateChangedv;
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
	function getUOM(str,itn,name2,process){
		if(str=='')
			return false;
		var matId=str;
		fieldName2 = name2;
		iteration=itn;  
		processName=process;
		xmlHttp=GetXmlHttpObject();
		if (xmlHttp==null){
			alert ("Your browser does not support AJAX!");
			return;
		}else{
			var url        =   "ajaxAction.do?dispatch=getUOMCheckByMaterial&matId="+matId;
			xmlHttp.onreadystatechange=matUOMstateChanged;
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
	function matUOMstateChanged(){ 
		if (xmlHttp.readyState==4){ 
         	var result2=xmlHttp.responseText;
			var uom=result2.split("-");
			var items2=uom[0].split(",");
			if(processName=='rfq'){
				var combo2=document.getElementById('unitOfMeas'+iteration);
				combo2.options.length=0;
				var count2=items2.length;
				var i2=0;
				var j2=0;
				while(i2<count2){
					var options=items2[i2];
					var m2 = new Option(items2[i2+1],items2[i2]);
					combo2.options[j2] =m2;
					i2 = i2 + 2;
					j2 = j2 + 1;
				}
			}else if(processName=='contract'){
				document.getElementById('unitOfMeas'+iteration).value=items2[0];
				document.getElementById('quantityUomDesc'+iteration).value=items2[1];
				document.getElementById('perUomID'+iteration).value=items2[0];
				document.getElementById('perUomDesc'+iteration).value=items2[1];
				document.getElementById('condQtyUOM1'+iteration).value=items2[0];
				document.getElementById('condQtyUOMDesc'+iteration).value=items2[1];
			}else if(processName=='po'){
				document.getElementById('unitOfMeas'+iteration).value=items2[0];
				document.getElementById('quantityUomDesc'+iteration).value=items2[1];
			}
			
			// FOR Material Group Pick List
			{
				var combo2=document.getElementById(fieldName2);
				combo2.options.length=0;
				var results2=uom[1];
				var items2=results2.split(",");
				//document.getElementById('matDesc'+iteration).value=items2[2];
				var count2=items2.length;
				var i2=0;
				var j2=0;
				//combo2.options[0] = new Option('');
				while(i2<count2){
					var options=items2[i2];
					var m2 = new Option(items2[i2+1],items2[i2]);
					combo2.options[j2] =m2;
					i2 = i2 + 2;
					j2 = j2 + 1;
				}
			}
			jQuery.unblockUI();
		}
	}
	function getStoreCheck(str,itn,name2){
		var matId=str;
		fieldName2 = name2;
		iteration=itn;
		xmlHttp=GetXmlHttpObject();
		if (xmlHttp==null){
			alert ("Your browser does not support AJAX!");
			return;
		}else{
			var url        =   "ajaxAction.do?dispatch=getUOMCheckByMaterial&matId="+matId;
			xmlHttp.onreadystatechange=storeCheckChange;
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
	function storeCheckChange(){ 
		if (xmlHttp.readyState==4){
			var length=0;
			if(document.getElementById('prTableLength').value!="" && document.getElementById('prTableLength').value!="0"){
				length=document.getElementById('prTableLength').value;			
			}
			if(document.getElementById('tablelength').value!="" && document.getElementById('tablelength').value!="0"){
				length=document.getElementById('tablelength').value;
			}
			var result=xmlHttp.responseText;
			var uom=result.split("-");
			var k=0;
			var aa=0;
			var count=0;
			var count1=0;
			var locstore=uom[2].split(",");
			while(k<locstore.length){
				if(document.getElementById('store'+iteration).value!=""){
					aa=1;				
					k++;
					if(document.getElementById('store'+iteration).value==locstore[k]){
						count1++;
					}
				}
				k++;	
			}
			if(count1!=1 && aa==1){
				alert("Material not assigned to Store");
				document.getElementById('store'+iteration).value="";
				jQuery.unblockUI();
				return false;
			}
			jQuery.unblockUI();
		}
	}
	function getServiceEntityAndPayTermsFromVendor(str,serId)	{
		var venId	  		=	str;
		fieldName	 		= 	serId;		
		xmlHttp				=	GetXmlHttpObject();
		if(xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url1        =   "ajaxAction.do?dispatch=getServiceEntityAndPayTermsFromVendor&id="+venId;
			xmlHttp.onreadystatechange	=	stateChangedForPO;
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
	function stateChangedForPO(){ 
		if (xmlHttp.readyState==4){ 
			var combo=document.getElementById(fieldName);
            combo.options.length=0;
			var results=xmlHttp.responseXML.getElementsByTagName("tag")[0];
			if(results.childNodes[0]!=null){
				var it=results.childNodes[0].nodeValue.split("-");
				var items=it[0].split(",");
				var count=items.length;
				var i=0;
				var j=1;
				combo.options[0] = new Option('');
				while(i<count){
					var options=items[i];
					var m = new Option(items[i+1],items[i]);
					combo.options[j] =m;
					i = i + 2;
					j = j + 1;
				}
				var combo=document.getElementById('payment');
				combo.options.length=0;
				if(it[1]!="" && it[1]!=null){
					var items=it[1].split(",");
					var count=items.length;
					var i=0;
					var j=1;
					combo.options[0] = new Option('');
					while(i<count){
						var options=items[i];
						var m = new Option(items[i+1],items[i]);
						combo.options[j] =m;
						i = i + 2;
						j = j + 1;
					}	
				}
			}
			jQuery.unblockUI();
		}
	}
	function getExternalServiceUOM(str, it){
		var matid=str;
		iteration=it;
		xmlHttp=GetXmlHttpObject();
		if (xmlHttp==null){
			alert ("Your browser does not support AJAX!");
			return;
		}else{
			var url        =   "ajaxAction.do?dispatch=getUomAndPriceFromMatId&id="+matid;
			xmlHttp.onreadystatechange=externalUOMChange;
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
	function externalUOMChange(){ 
		if (xmlHttp.readyState==4){ 
		// FOR Quantity UOM Pick List
			{
				var result=xmlHttp.responseText;
				var uom=result.split("-");
				var items=uom[1].split(",");
				document.getElementById('grossPrice'+iteration).value=items[0];
			}
			// FOR Material Group Pick List
			{
				var combo2=document.getElementById('uuom'+iteration);
				combo2.options.length=0;
				var result2=xmlHttp.responseText;
				var uom2=result2.split("-");
				var results2=uom2[0];
				var items2=results2.split(",");
				var count2=items2.length-1;
				var i2=0;
				var j2=0;
				//combo2.options[0] = new Option('');
				while(i2<count2){
				   var options=items2[i2];
				   var m2 = new Option(items2[i2+1],items2[i2]);
				   
				   combo2.options[j2] =m2;
					i2 = i2 + 2;
					j2 = j2 + 1;
				}
			}
			jQuery.unblockUI();
		}
	}
	function getPayTerms(str){  
		var payterms = str; 
		fieldName = name;
		xmlHttp=GetXmlHttpObject();
		if (xmlHttp==null){
			alert ("Your browser does not support AJAX!");
			return;
		}else{
			var url        =   "ajaxAction.do?dispatch=getPayTerms&id="+payterms;
			xmlHttp.onreadystatechange=payResult;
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
			} 	});
		}
	}
	function payResult(){
		if (xmlHttp.readyState==4){ 
			var result=xmlHttp.responseText;
			if(result!=null && result!=""){
				var items=result.split(",");
				document.getElementById('paydays').value=items[0];
				document.getElementById('paypercentage').value=items[1];
			}else{
				document.getElementById('paydays').value="";
				document.getElementById('paypercentage').value="";
			}
			jQuery.unblockUI();	
		}
	}
	function getProcessItems(vendor,from,to,detail){
		xmlHttp=GetXmlHttpObject();
		if (xmlHttp==null){
			alert ("Your browser does not support AJAX!");
			return;
		}else{
			var url        =   "ajaxAction.do?dispatch=getProcessItems&vendor="+vendor+"&from="+from+"&to="+to+"&detail="+detail;
			xmlHttp.onreadystatechange=processChange;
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
			} 	});
		}
	}
	function processChange() { 
		if (xmlHttp.readyState==4){ 
			var results=xmlHttp.responseText;
			var items=results.split(",");
			var i=0;
			if(items[0]==""){
				alert('No Result Found');	
				document.getElementById('first').style.display="inline";
				document.getElementById('second').style.display="none";
				document.getElementById('third').style.display="none";
			}
			while (i<items.length){
				addPostItems(items[i])
				i++;
			}
			jQuery.unblockUI();
		}
	}
	function getBankDetails(vendor,bank){
		xmlHttp=GetXmlHttpObject();
		if (xmlHttp==null){
			alert ("Your browser does not support AJAX!");	
			return;
		}else{
			var url        =   "ajaxAction.do?dispatch=getBankDetails&vendor="+vendor+"&bank="+bank;
			xmlHttp.onreadystatechange=vendorBank;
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
			} 	});
		}
	}
	function vendorBank() { 
		if (xmlHttp.readyState==4){ 	
			var results=xmlHttp.responseText;
			var items=results.split(",");
			var i=0;
			if(items[0]!="no"){
				var dr=items[0].split("-");
				document.getElementById('postGLAccountDrID').value=dr[0];
				document.getElementById('postGLAccountDr').value=dr[1];
				var cr=items[1].split("-");
				document.getElementById('postGLAccountCrID').value=cr[0];
				document.getElementById('postGLAccountCr').value=cr[1];
			}
			jQuery.unblockUI();
		}
	}
	function getPeriodFiscal(value,serId){
		xmlHttp=GetXmlHttpObject();
		if (xmlHttp==null){
			alert ("Your browser does not support AJAX!");
			return;
		}else if(value!=""){
			var date=value.split("/");
			value=date[2]+"-"+date[1]+"-"+date[0];
			var url        =   "ajaxAction.do?dispatch=getPeriodFiscal&value="+value+"&serId="+serId;
			xmlHttp.onreadystatechange=fiscalYear;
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
			} 	});
		}else{
			alert("Please enter posting date");
		}
	}
	function fiscalYear() { 
		if (xmlHttp.readyState==4){ 
			var results=xmlHttp.responseText;
			if(results!=null && results!=""){
				var items=results.split(",");
				var i=0;
				document.getElementById('period').value=items[0];
				document.getElementById('fiscalyear').value=items[1];
			}else{
				alert("please create open close posting period");
			}
			jQuery.unblockUI();
		}
	}
	function getTaxMasterFromServiceEntity(str,taxCode)	{
		var sGroup	  		=	str;
		fieldName	 		= 	taxCode;		
		xmlHttp				=	GetXmlHttpObject();
		if(xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url1        =   "ajaxAction.do?dispatch=getTaxMasterFromServiceEntity&id="+sGroup;			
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
	function getServicesFromMaterialServiceGroup(str,service)	{
		var sGroup	  		=	str;
		fieldName	 		= 	service;		
		xmlHttp				=	GetXmlHttpObject();
		if(xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url1        =   "ajaxAction.do?dispatch=getServicesFromMaterialServiceGroup&id="+sGroup;			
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
	function getDoctorListByDept(ccName,deptId,empId) {
		fieldName 			= 	ccName;
		xmlHttp				=	GetXmlHttpObject();
		if (xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url        	=   "ajaxAction.do?dispatch=getDoctorListByDept&depId="+deptId+"&empId="+empId+"";
			xmlHttp.onreadystatechange	=	stateChangedCC;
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
	}/*end of Anil recent methods*/
	function getDepartmentFromServiceGroup(str,dept)	{
		var sGroup	  		=	str;
		fieldName	 		= 	dept;		
		xmlHttp				=	GetXmlHttpObject();
		if(xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url1        =   "ajaxAction.do?dispatch=getDepartmentFromServiceGroup&sGroup="+sGroup;			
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
	function getDepartmentFromSpServiceGroup(str,dept)	{
		var sGroup	  		=	str;
		fieldName	 		= 	dept;		
		xmlHttp				=	GetXmlHttpObject();
		if(xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url1        =   "ajaxAction.do?dispatch=getDepartmentFromSpServiceGroup&sGroup="+sGroup;			
			xmlHttp.onreadystatechange	=	stateChangedWithSelect;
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
	function getGeneralLedgerDesc(str,coaDesc,coaId)	{	//Used in Account Determination
		var serId	  		=	str;
		fieldName	 		= 	coaDesc;
		idField				=	coaId;
		xmlHttp				=	GetXmlHttpObject();
		if(xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url1        =   "ajaxAction.do?dispatch=getGeneralLedgerDesc&id="+serId;			
			xmlHttp.onreadystatechange	=	generalLedgerStateChanged;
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
	function generalLedgerStateChanged(){ 
		if (xmlHttp.readyState==4){ 
			var txtfield=document.getElementById(fieldName);
			var IdField=document.getElementById(idField);
			var results=xmlHttp.responseXML.getElementsByTagName("tag")[0];
			if(results!=null && results!=""){
				var items=results.childNodes[0].nodeValue.split(",");
				txtfield.value = items[1];
				IdField.value=items[0];
			}
		}
		jQuery.unblockUI();	
	}
	function getStatesandSelect(str,state1,stateValue1){  
		var country=str;
		fieldName = state1;
		stateValue =stateValue1;
		xmlHttp=GetXmlHttpObject();
		if (xmlHttp==null){
			alert ("Your browser does not support AJAX!");
			return;
		}else{
			var url        =   "ajaxAction.do?dispatch=getStates&country="+country;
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
	function getDistricts(str,state1)	{
		var stateId	  		=	str;
		fieldName	 		= 	state1;		
		xmlHttp				=	GetXmlHttpObject();
		if(xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url1        =   "ajaxAction.do?dispatch=getDistricts&stateId="+stateId;
			//var url			=	"js/States.jsp?country="+country;
			xmlHttp.onreadystatechange	=	stateChangedUsingText;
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
	function getDistrictsForExtPatientId(str,state1)	{
		var stateId	  		=	str;
		fieldName	 		= 	state1;		
		xmlHttp				=	GetXmlHttpObject();
		if(xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url1        =   "ajaxAction.do?dispatch=getDistricts&stateId="+stateId;
			xmlHttp.onreadystatechange	=	stateChangedUsingText;
			xmlHttp.open("GET",url1,true);
			xmlHttp.send(null);
		}
	}
	function getDistrictsandSelect(str,state1,stateValue1){  
		var stateId=str;
		fieldName = state1;
		stateValue =stateValue1;
		xmlHttp=GetXmlHttpObject();
		if (xmlHttp==null){
			alert ("Your browser does not support AJAX!");
			return;
		}else{
			var url        =   "ajaxAction.do?dispatch=getDistricts&stateId="+stateId;
			xmlHttp.onreadystatechange=stateChangedUsingText;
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
	function stateChangedUsingText() { 
		if (xmlHttp.readyState == 4) { 
			var combo					=	document.getElementById(fieldName);
			combo.options.length		=	0;
			var results					=	xmlHttp.responseText;	
			console.log(results);
			if(results != null && results!="") {
				//if(results.childNodes[0] != null) { 
					var items			=	results.split("~");		
					var count			=	items.length;
					var i				=	0;
					var j				=	1;
					combo.options[0] 	= 	new Option('','');
					while(i < count) {
						//var options	=	items[i];			
						var m 			= 	new Option(items[i+1],items[i]);
						combo.options[j]=	m;
						if(stateValue!="" && stateValue == items[i]){
							combo.options[j].selected 	= 	true;
						}
						i 				= 	i + 2;
						j 				= 	j + 1;
					}
				//}
			}
			jQuery.unblockUI();	
		}
	}
	function getDoctorsByDepartment(deptId,doctorfield){  
		fieldName = doctorfield;
		xmlHttp=GetXmlHttpObject();
		if (xmlHttp==null){
			alert ("Your browser does not support AJAX!");
			return;
		}else{
			var url="ajaxAction.do?dispatch=getEmpListByDept&deptId="+deptId;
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
	function getWardsByDeptEmp(deptId,docId,wardfield){  
		fieldName = wardfield;
		xmlHttp=GetXmlHttpObject();
		if (xmlHttp==null)	{
			alert ("Your browser does not support AJAX!");
			return;
		}else{
			var url="ajaxAction.do?dispatch=getWardListByDeptandEmployee&deptId="+deptId+"&docId="+docId;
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
	function getRegistrationAmount(str,state1)	{
		var patCategory	  		=	str;
		fieldName	 		= 	state1;		
		xmlHttp				=	GetXmlHttpObject();
		if(xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url1        =   "ajaxAction.do?dispatch=getRegistrationAmount&patientCategory="+patCategory;
			xmlHttp.onreadystatechange	=	amountAssign;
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
	function amountAssign(){ 
		if (xmlHttp.readyState==4){ 
			var results=xmlHttp.responseXML.getElementsByTagName("tag")[0];
			if(results!=null && results!=""){
				if(results.childNodes[0] != null) { 
					var items=results.childNodes[0].nodeValue;
					if(items!=""){
						var str=items.split('@');
						if(document.getElementById("insuranceCompanyId").value!=""){
							document.getElementById("registrationFee").value=0.0;
						}else{
							document.getElementById("registrationFee").value = str[0];
						}
						document.getElementById("glAcc").value = str[1];
					}
				}
			}
			jQuery.unblockUI();	
		}
	}
	function getBedCurrentStatus(bedId){
		xmlHttp=GetXmlHttpObject();
		if (xmlHttp==null){
			alert ("Your browser does not support AJAX!");
			return;
		}else{
			var url1        =   "ajaxAction.do?dispatch=getClinicalDescriptionFromId&id="+bedId+"&purpose=BedStatus";
			xmlHttp.onreadystatechange=getBedStatus;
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
	function getServiceEntityFromControlAreaID(serviceID,state1) {	
		fieldName	 		= 	state1;	
		xmlHttp														=	GetXmlHttpObject();
		if (xmlHttp==null) {
			alert ("Your browser does not support AJAX!");
			return;
		}else {	
			var url        =   "ajaxAction.do?dispatch=getServiceEntityFromControlArea&id="+serviceID;
			xmlHttp.onreadystatechange								=	stateChangedProfits;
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
	function getccHierarchyControlAreaId(controlId,state1) {	
		fieldName	 		= 	state1;	
		xmlHttp														=	GetXmlHttpObject();
		if (xmlHttp==null) {
			alert ("Your browser does not support AJAX!");
			return;
		}else {	
			var url        =   "ajaxAction.do?dispatch=getccHierarchyControlAreaId&id="+controlId;
			xmlHttp.onreadystatechange								=	stateChanged;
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
	function getprofitCenterControlAreaId(controlId,state1) {	
		fieldName	 		= 	state1;	
		xmlHttp														=	GetXmlHttpObject();
		if (xmlHttp==null) {
			alert ("Your browser does not support AJAX!");
			return;
		}else {	
			var url        =   "ajaxAction.do?dispatch=getprofitCenterControlAreaId&id="+controlId;
			xmlHttp.onreadystatechange								=	stateChanged;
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
	function getServiceEntityByProfitHierarchy(profitHieID,state1) {	
		fieldName	 		= 	state1;	
		xmlHttp														=	GetXmlHttpObject();
		if (xmlHttp==null) {
			alert ("Your browser does not support AJAX!");
			return;
		}else {	
			var url        =   "ajaxAction.do?dispatch=getServiceEntityByProfitHierarchy&id="+profitHieID;
			xmlHttp.onreadystatechange								=	stateChanged;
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
	function getCostCenterGroupsByCostHierarchy(costHieID,state1) {	
		fieldName	 		= 	state1;	
		xmlHttp														=	GetXmlHttpObject();
		if (xmlHttp==null) {
			alert ("Your browser does not support AJAX!");
			return;
		}else {	
			var url        =   "ajaxAction.do?dispatch=getCostCenterGroupsByCostHierarchy&id="+costHieID;
			xmlHttp.onreadystatechange								=	stateChanged;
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
	//Used in Account Determination
	function getDocumentTypeFromTransactionType(transId,state1) {	
		fieldName	 		= 	state1;	
		xmlHttp														=	GetXmlHttpObject();
		if (xmlHttp==null) {
			alert ("Your browser does not support AJAX!");
			return;
		}else {	
			var url        =   "ajaxAction.do?dispatch=getDocumentTypeFromTransactionType&id="+transId;
			xmlHttp.onreadystatechange								=	stateChanged;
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
	function getFiscalVariantServiceEntity(serId,state1) {
		fieldName	 		= 	state1;	
		xmlHttp														=	GetXmlHttpObject();
		if (xmlHttp==null) {
			alert ("Your browser does not support AJAX!");
			return;
		}else {	
			var url        =   "ajaxAction.do?dispatch=getFiscalVariantServiceEntity&id="+serId;
			xmlHttp.onreadystatechange								=	stateChanged;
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
	function getServiceEntityListByGroup(serId,state1) {
		fieldName	 		= 	state1;	
		xmlHttp														=	GetXmlHttpObject();
		if (xmlHttp==null) {
			alert ("Your browser does not support AJAX!");
			return;
		}else {	
			var url        =   "ajaxAction.do?dispatch=getServiceEntityListByGroup&id="+serId;
			xmlHttp.onreadystatechange								=	stateChanged;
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
	function getCreditGlAccountByServiceEntity(str,name) {
		fieldName	 		= 	name;	
		xmlHttp														=	GetXmlHttpObject();
		if (xmlHttp==null) {
			alert ("Your browser does not support AJAX!");
			return;
		}else {	
			var url        =   "ajaxAction.do?dispatch=getCreditGlAccountByServiceEntity&id="+str;
			xmlHttp.onreadystatechange								=	stateChanged;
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
	/*
	function getCreditAccount(str,name) {
			   //alert("hai"+str);
			   //alert("hai66666666"+name);
			 fieldName = name;
				var dept=str;
				xmlHttp=GetXmlHttpObject();
				if (xmlHttp==null)
				{
					alert ("Your browser does not support AJAX!");
					return;
				} 
				else
				{
					var url="js/glAccountFromServiceEntity.jsp?servicePick="+dept;
					xmlHttp.onreadystatechange=stateChanged;
					xmlHttp.open("GET",url,true);
					
					xmlHttp.send(null);
				}
			}*/
	function getCostCenterFromControlAreaId(costID,state1) {	
		fieldName	 		= 	state1;	
		xmlHttp														=	GetXmlHttpObject();
		if (xmlHttp==null) {
			alert ("Your browser does not support AJAX!");
			return;
		}else {	
			var url        =   "ajaxAction.do?dispatch=getCostCenterFromControlAreaId&id="+costID;
			xmlHttp.onreadystatechange								=	stateChanged;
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
	function getServiceEntityByCostHierarchy(costHieID,state1) {	
		fieldName	 		= 	state1;	
		xmlHttp														=	GetXmlHttpObject();
		if (xmlHttp==null) {
			alert ("Your browser does not support AJAX!");
			return;
		}else {	
			var url        =   "ajaxAction.do?dispatch=getServiceEntityByCostHierarchy&id="+costHieID;
			xmlHttp.onreadystatechange								=	stateChanged;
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
	
	function matChangedTest() { 
		if (xmlHttp.readyState==4) { 			
			var results												=	xmlHttp.responseXML.getElementsByTagName("tag")[0];
			if(results!=null){
				var items											=	results.childNodes[0].nodeValue.split(",");			
				getvalues(items);
			}
			jQuery.unblockUI();				
		}
	}
	function getBedStatus(){ 
	if (xmlHttp.readyState==4){ 
		var results=xmlHttp.responseXML.getElementsByTagName("desc")[0];
		var items=results.childNodes[0].nodeValue;
		if(items!=""){
			if(items=="O"){
				alert("Already patient occupied the bed. \n Booking cont be cancelled");
				document.getElementById("delete").disabled = true;	
				return false;
			}else{
				document.getElementById("delete").disabled = false;	
			}
		}
		jQuery.unblockUI();	
	}
}
	//Used in Material Creation Jayasree.Y
	function getLocationFromServiceEntity(str,name) {		
		var serviceEntity	=	str;
		fieldName 			= 	name;
		xmlHttp=GetXmlHttpObject();
		if (xmlHttp==null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {		
			var url="js/materialLocation.jsp?serviceEntity="+serviceEntity;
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
	//Used in Material Creation Jayasree.Y
	function getValuesFromMaterialGroup(str) {		
		var materialGroup	=	str;		
		xmlHttp=GetXmlHttpObject();
		if (xmlHttp==null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {		
			var url="js/materialGroupValues.jsp?materialGroup="+materialGroup;
			xmlHttp.onreadystatechange=getMaterialGroupType;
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
	function getMaterialGroupType() {
		if (xmlHttp.readyState==4) {	
	    	var results=xmlHttp.responseXML.getElementsByTagName("tag")[0];
          	if(results.childNodes[0]!=null){ 
				var items=results.childNodes[0].nodeValue.split("@");	
				//alert(items);			
				MaterialTypevalues(items);				
			}
			jQuery.unblockUI();	
		}
	}	
		
	function getGLAccountByServiceEntity(str,name){
		var serviceEntity											=	str;
		fieldName 													= 	name;
		xmlHttp														=	GetXmlHttpObject();
		if(xmlHttp==null){
			alert ("Your browser does not support AJAX!");
			return;
		}else{
			var url													=	"js/glAccounts.jsp?serviceEntity="+serviceEntity;
			xmlHttp.onreadystatechange								=	stateChanged;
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

	//profitcenter heirarchy getting group
	function getProfitCenterGroups(str,name)
	{   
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
			var url       	=   "ajaxAction.do?dispatch=getProfitCenterGroups&profitCenterHierarchyId="+profit;
			xmlHttp.onreadystatechange=stateChangedProfit;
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
	
	// Start of Phani Methods
	
	function GetXmlHttpObject() {
		var xmlHttp			=	null;
		try {
			// Firefox, Opera 8.0+, Safari
			xmlHttp			=	new XMLHttpRequest();
		}catch(e){
			// Internet Explorer
			try{
				xmlHttp		=	new ActiveXObject("Msxml2.XMLHTTP");
			}catch(e){
				//alert("Microsoft.XMLHTTP");
				xmlHttp		=	new ActiveXObject("Microsoft.XMLHTTP");
			}
		}	
		return xmlHttp;
	}	
	
	//used in department assignment and transaction type assignment
	function getLocationName(str,name) {
		if(str == ""){
			return false;
		}
		var serviceEntity	=	str;
		fieldName 			= 	name; 
		xmlHttp				=	GetXmlHttpObject();
		if (xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url			=	"js/location.jsp?serviceEntity="+serviceEntity;
			xmlHttp.onreadystatechange	=	stateChanged;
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
	
	function getDivisionName(str,name) {
		var location		=	str;
		fieldName 			= 	name;
		xmlHttp				=	GetXmlHttpObject();
		if (xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url			=	"js/division.jsp?location="+location;
			xmlHttp.onreadystatechange	=	stateChanged;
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
	
	function getDepartment(str, str1,str2,name) {
		fieldName 			= 	name;
		var division		=	str;
		var serviceEntity	=	str1;
		var location		=	str2;
		xmlHttp				=	GetXmlHttpObject();
		if (xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url			=	"js/divisionFromDepartment.jsp?division="+division+"&serviceEntity="+serviceEntity+"&location="+location;
			xmlHttp.onreadystatechange	=	stateChanged;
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
	
	function getWardName(str,name) {
		var dept			=	str;
		fieldName 			= 	name;
		xmlHttp				=	GetXmlHttpObject();
		if (xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url			=	"js/ward.jsp?dept="+dept;
			xmlHttp.onreadystatechange	=	stateChanged;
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
	
	function getActivityAreaName(str,name) {
		var ward			=	str;
		fieldName 			= 	name;
		xmlHttp				=	GetXmlHttpObject();
		if (xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url			=	"js/activityArea.jsp?ward="+ward;
			xmlHttp.onreadystatechange	=	stateChanged;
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
	
	function getTestsList(str,name) {
		var sampleType		=	str;
		fieldName 			= 	name;
		xmlHttp				=	GetXmlHttpObject();
		if (xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url        	=   "ajaxAction.do?dispatch=getTestListFromSampleType&sampleType="+sampleType;
			xmlHttp.onreadystatechange	=	stateChanged;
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
	
	function getSubStores(str,name) {
		var locationId		=	str;
		fieldName 			= 	name;
		xmlHttp				=	GetXmlHttpObject();
		if (xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url        	=   "ajaxAction.do?dispatch=getSubStoresFromLocation&locationId="+locationId;
			xmlHttp.onreadystatechange	=	stateChanged;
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
	
	function getCentralStore(str,name1,name2) {
		var locationId		=	str;
		fieldName1 			= 	name1;
		fieldName2			=	name2;
		xmlHttp1			=	GetXmlHttpObject1();
		if (xmlHttp1 == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url        	=   "ajaxAction.do?dispatch=getCentralStoreFromLocation&locationId="+locationId;
			xmlHttp1.onreadystatechange	=	matChangedStore;
			xmlHttp1.open("GET",url,true);
			xmlHttp1.send(null);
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
	
	function getPricingProcedure(str,name) {
		var pricingType		=	str;
		fieldName 			= 	name;
		xmlHttp				=	GetXmlHttpObject();
		if (xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url       	=   "ajaxAction.do?dispatch=getPricingProcedure&pricingType="+pricingType;
			xmlHttp.onreadystatechange	=	stateChanged;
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
	
	function getConditionTypes(str,name) {
		var pricingType		=	str;
		fieldName1 			= 	name;
		xmlHttp1			=	GetXmlHttpObject1();
		if (xmlHttp1 == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url        	=   "ajaxAction.do?dispatch=getConditionTypes&pricingType="+pricingType;
			xmlHttp1.onreadystatechange	=	stateChanged1;
			xmlHttp1.open("GET",url,true);
			xmlHttp1.send(null);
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
	
	function getDepartmentFromServiceGroup1(str,name) {
		var serviceGroupId	=	str;
		fieldName 			= 	name;
		xmlHttp				=	GetXmlHttpObject();
		if (xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url        	=   "ajaxAction.do?dispatch=getDepartmentFromServiceGroup1&serviceGroupId="+serviceGroupId;
			xmlHttp.onreadystatechange	=	stateChanged;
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
	
	function getService(str,name) {
		var deptId			=	str;
		fieldName 			= 	name;
		xmlHttp				=	GetXmlHttpObject();
		if (xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url        	=   "ajaxAction.do?dispatch=getServiceFromDepartment&deptId="+deptId;
			xmlHttp.onreadystatechange	=	stateChanged;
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
	
	function getProcedure(str1,str2,name) {
		var deptId			=	str1;
		var sgId			=	str2;
		fieldName 			= 	name;
		xmlHttp				=	GetXmlHttpObject();
		if (xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url        	=   "ajaxAction.do?dispatch=getProcedureFromDepartment&deptId="+deptId+"&sgId="+sgId;
			xmlHttp.onreadystatechange	=	stateChangedForOTProcedure;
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
	
//	function stateChangedForOTProcedure() { 
//		if (xmlHttp.readyState == 4) { 
//			var combo					=	document.getElementById(fieldName);
//			combo.options.length		=	0;
//			var results					=	xmlHttp.responseText;	
//			if(results != null && results !="") {
//				//if(results.childNodes[0] != null) { 
//					var items			=	results.split("~");		
//					var count			=	items.length;
//					var i				=	0;
//					var j				=	1;
//					combo.options[0] 	= 	new Option('Select','Select');
//					while(i < count) {
//						//var options	=	items[i];			
//						var m 			= 	new Option(items[i+1],items[i]);
//						combo.options[j]=	m;
//						if(stateValue!="" && stateValue == items[i+1]){
//							combo.options[j].selected 	= 	true;
//						}
//						i 				= 	i + 2;
//						j 				= 	j + 1;
//					}
//				//}
//			}
//			jQuery.unblockUI();	
//		}
//	}
	
	//Ashok -> default select for dropdown
	function stateChangedForOTProcedure() {
	    if (xmlHttp.readyState == 4) {
	        var combo = document.getElementById(fieldName);
	        combo.options.length = 0; 

	       
	        combo.options[0] = new Option('Select', 'Select');

	        var results = xmlHttp.responseText;

	        if (results != null && results != "") {
	            var items = results.split("~");
	            var count = items.length;
	            var i = 0;
	            var j = 1; 

	           
	            while (i < count) {
	                var m = new Option(items[i + 1], items[i]);
	                combo.options[j] = m;

	                
	                if (stateValue != "" && stateValue == items[i + 1]) {
	                    combo.options[j].selected = true;
	                }

	                i = i + 2; 
	                j = j + 1; 
	            }
	        }

	     
	        if (combo.options.length == 1) { 
	            combo.options[0].selected = true;
	        }

	        
	        jQuery.unblockUI();
	    }
	}


	
	function GetXmlHttpObject1() {
		var xmlHttp1		=	null;
		try {
			// Firefox, Opera 8.0+, Safari
			xmlHttp1		=	new XMLHttpRequest();
		}catch(e){
			// Internet Explorer
			try{
				xmlHttp1	=	new ActiveXObject("Msxml2.XMLHTTP");
			}catch(e){
				//alert("Microsoft.XMLHTTP");
				xmlHttp1	=	new ActiveXObject("Microsoft.XMLHTTP");
			}
		}	
		return xmlHttp1;
	}
	
	function stateChanged1() { 
		if (xmlHttp1.readyState == 4) { 
			var combo					=	document.getElementById(fieldName1);
			combo.options.length		=	0;
			var results					=	xmlHttp1.responseXML.getElementsByTagName("tag")[0];		
			if(results != null) {
				if(results.childNodes[0] != null) { 
					var items			=	results.childNodes[0].nodeValue.split(",");		
					var count			=	items.length;
					var i				=	0;
					var j				=	1;
					combo.options[0] 	= 	new Option('');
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
	
	function matChangedStore() {
		if (xmlHttp1.readyState == 4) { 
			var combo1		=	document.getElementById(fieldName1);
			var combo2		=	document.getElementById(fieldName2);
			var results		=	xmlHttp1.responseXML.getElementsByTagName("tag")[0];
			if(results != null) {
				if(results.childNodes[0] != null) {
					var items	=	results.childNodes[0].nodeValue.split(",");
					combo1.value=	items[1];
					combo2.value=	items[0];
				} else {
					alert('Central Store is Not Assigned For this Location');
				}
			}
			jQuery.unblockUI();				
		}
	}
	// End of calling second ajax method
	
	function stateChanged() { 
		if (xmlHttp.readyState == 4) { 
			var combo					=	document.getElementById(fieldName);
			combo.options.length		=	0;
			var results					=	xmlHttp.responseXML.getElementsByTagName("tag")[0];
			//console.log("====="+results);
			if(results != null) {
				if(results.childNodes[0] != null) { 
					var items			=	results.childNodes[0].nodeValue.split(",");		
					var count			=	items.length;
					var i				=	0;
					var j				=	1;
					//combo.options[0] 	= 	new Option('','');
					combo.options[0] 	= 	new Option('Select','Select');
					while(i < count) {
						//var options	=	items[i];			
						var m 			= 	new Option(items[i+1],items[i]);

						combo.options[j]=	m;
						if(stateValue!="" && stateValue == items[i]){
							
							combo.options[j].selected 	= 	true;
						}
					
						i 				= 	i + 2;
						j 				= 	j + 1;
					}
				}else{
					combo.options[0] 	= 	new Option('Select','Select');    //sohaib
				}
			}
			jQuery.unblockUI();	

if(fieldName == 'nursingStationId'){
$("select[name='nursingStationId'] option[value='"+document.getElementById('nursingStationId').value+"']").attr("selected", true);
//alert(document.getElementById('nursingStationIdText').value);
}
		}
	}
	function stateChangedWithSelect() { 
		if (xmlHttp.readyState == 4) { 
			var combo					=	document.getElementById(fieldName);
			combo.options.length		=	0;
			var results					=	xmlHttp.responseXML.getElementsByTagName("tag")[0];
			//console.log("====="+results);
			if(results != null) {
				if(results.childNodes[0] != null) { 
					var items			=	results.childNodes[0].nodeValue.split(",");		
					var count			=	items.length;
					var i				=	0;
					var j				=	1;
					combo.options[0] 	= 	new Option('Select','Select');
					while(i < count) {
						//var options	=	items[i];			
						var m 			= 	new Option(items[i+1],items[i]);

						combo.options[j]=	m;
						if(stateValue!="" && stateValue == items[i]){
							
							combo.options[j].selected 	= 	true;
						}
					
						i 				= 	i + 2;
						j 				= 	j + 1;
					}
				}
			}else{
				combo.options[0] 	= 	new Option('Select');//ashok
			}
			jQuery.unblockUI();	

if(fieldName == 'nursingStationId'){
$("select[name='nursingStationId'] option[value='"+document.getElementById('nursingStationIdText').value+"']").attr("selected", true);
//alert(document.getElementById('nursingStationIdText').value);
}
		}
	}
	// Pharmacy Stock Issue Methods

	function getDrugDetails(drugId) {
		xmlHttp				=	GetXmlHttpObject();
		if (xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url        	=   "ajaxAction.do?dispatch=getDrugDetails&drugId="+drugId;
			xmlHttp.onreadystatechange	=	stateChangedDrug;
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
	
	function stateChangedDrug() { 
		if (xmlHttp.readyState == 4) {
			var results					=	xmlHttp.responseText;			
			if(results != null) {
				var items				=	results.split(",");		
				var count				=	items.length;
				var i					=	0;
				if(items[0] == "no") {
					alert("Stock Not Available");
					document.getElementById('drugs').value = "";
					jQuery.unblockUI();	
					return false;
				}
				if(items[0] == "not") {
					alert("Drug Id Not Available");
					document.getElementById('drugs').value = "";
					jQuery.unblockUI();	
					return false;
				}
				while(i<count) {
					addPharmacyRows(items[i]);
					i++;	
				}
				document.getElementById('drugs').value = "";
			}
			jQuery.unblockUI();	
		}
	}
	
	//used in department assignment and transaction type assignment
	function getDepartmentFromEmployee(str,name) {
		var empId			=	str;
		fieldName 			= 	name; 
		xmlHttp				=	GetXmlHttpObject();
		if (xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url			=	"ajaxAction.do?dispatch=getDepartmentFromEmployee&employeeId="+empId;
			xmlHttp.onreadystatechange	=	stateChanged;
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
	
	// GL Account Posting Methods

	function getCurrencyFromServiceEntity(str,name) {
		var serviceEntityId	=	str;
		fieldName 			= 	name; 
		xmlHttp				=	GetXmlHttpObject();
		if (xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url			=	"ajaxAction.do?dispatch=getCurrencyFromServiceEntity&serviceEntityId="+serviceEntityId;
			xmlHttp.onreadystatechange	=	stateChanged;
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
	
	function getDocTypeFromServiceEntity(str,name) {
		var serviceEntityId	=	str;
		fieldName1 			= 	name; 
		xmlHttp1			=	GetXmlHttpObject1();
		if (xmlHttp1 == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url			=	"ajaxAction.do?dispatch=getDocTypeFromServiceEntity&serviceEntityId="+serviceEntityId;
			xmlHttp1.onreadystatechange	=	stateChanged1;
			xmlHttp1.open("GET",url,true);		
			xmlHttp1.send(null);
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
	function getGlAccountFromServiceEntity(str,name) {
		var serviceEntityId	=	str;
		fieldName 			= 	name; 
		xmlHttp				=	GetXmlHttpObject();
		if (xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url			=	"ajaxAction.do?dispatch=getGlAccountFromServiceEntity&serviceEntityId="+serviceEntityId;
			xmlHttp.onreadystatechange	=	stateChanged;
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
	function getDocNumberFromDocType(str,name) {
		var docType			=	str;
		fieldName1 			= 	name; 
		xmlHttp1			=	GetXmlHttpObject1();
		if (xmlHttp1 == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url			=	"ajaxAction.do?dispatch=getDocNumberFromDocType&docType="+docType;
			xmlHttp1.onreadystatechange	=	matChangedDocType;
			xmlHttp1.open("GET",url,true);		
			xmlHttp1.send(null);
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
	function matChangedDocType() { 
		if (xmlHttp1.readyState == 4) { 			
			var results		=	xmlHttp1.responseXML.getElementsByTagName("tag")[0];
			if(results != null) {
				var items	=	results.childNodes[0].nodeValue.split(",");
				if(items[0] == 0)	{
					document.getElementById(fieldName1).value	=	"Internal";
				} else {
					document.getElementById(fieldName1).value	=	"External";
				}
			}
			jQuery.unblockUI();				
		}
	}
	function getPostingPeriodFromDate(value,serId){
		xmlHttp				=	GetXmlHttpObject();
		if (xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else if(value != "") {
			var date		=	value.split("/");
			value			=	date[2]+"-"+date[1]+"-"+date[0];
			var url       	=   "ajaxAction.do?dispatch=getPeriodFiscal&value="+value+"&serId="+serId;
			xmlHttp.onreadystatechange	=	matChangedPostingPeriod;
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
	function matChangedPostingPeriod() { 
		if (xmlHttp.readyState == 4) { 			
			var results		=	xmlHttp.responseText;
			if(results != null && results != "") {
				var items	=	results.split(",");
				document.getElementById('period').value		=	items[0];
				document.getElementById('fiscalYear').value	=	items[1];
			}
			jQuery.unblockUI();				
		}
	}
	function getCostCenterFromServiceEntity(str,name) {
		var serviceEntityId	=	str;
		fieldName 			= 	name; 
		xmlHttp				=	GetXmlHttpObject();
		if (xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url			=	"ajaxAction.do?dispatch=getCostCenterFromServiceEntity&serviceEntityId="+serviceEntityId;
			xmlHttp.onreadystatechange	=	stateChanged;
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
	function getMaterial(str,name) {
		var location		=	str;
		fieldName 			= 	name; 
		xmlHttp				=	GetXmlHttpObject();
		if (xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url			=	"ajaxAction.do?dispatch=getMaterialFromLocation&locId="+location;
			xmlHttp.onreadystatechange	=	stateChanged;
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
	function findAgeFromDOB(dob,yr,mon,day,dobField,estimate) {
		xmlHttp				=	GetXmlHttpObject();
		fieldName1			=	yr;
		fieldName2			=	mon;
		fieldName3			=	day;
		fieldName4			=	dobField;
		estimatedAge		=	estimate;
		if (xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url			=	"ajaxAction.do?dispatch=findAgeFromDOB&dob="+dob;
			xmlHttp.onreadystatechange	=	matChangedForAge;
			xmlHttp.open("GET",url,true);
			xmlHttp.send(null);
		}	
	}
	function matChangedForAge() {
		if (xmlHttp.readyState == 4) {
			var results		=	xmlHttp.responseText;
			if(results != null && results != "") {
				var items	=	results.split(",");
				document.getElementById(estimatedAge).value ="";
				if(fieldName1 != "" && fieldName1 != null && fieldName1 != "null") {
					if(items[0] <= 150) {
						document.getElementById(fieldName1).value = items[0];
					} else {
						alert("Age Should not be Greater than 150 Years");
						document.getElementById(fieldName1).value	=	"";
						document.getElementById(fieldName2).value	=	"";
						document.getElementById(fieldName3).value	=	"";
						document.getElementById(fieldName4).value 	=	"";
						return;
					}
				} if(fieldName2 != "" && fieldName2 != null && fieldName2 != "null") {
					document.getElementById(fieldName2).value = items[1];
				}if(fieldName3 != "" && fieldName3 != null && fieldName3 != "null") {
					document.getElementById(fieldName3).value = items[2];
				}
			}
		}
	}
	function findAgeFromDOBForUpdate(dob,yr,mon,day,dobField) {
		xmlHttp				=	GetXmlHttpObject();
		fieldName1			=	yr;
		fieldName2			=	mon;
		fieldName3			=	day;
		fieldName4			=	dobField;
		if (xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url			=	"ajaxAction.do?dispatch=findAgeFromDOB&dob="+dob;
			xmlHttp.onreadystatechange	=	matChangedForAgeForUpdate;
			xmlHttp.open("GET",url,true);
			xmlHttp.send(null);
		}	
	}
	function matChangedForAgeForUpdate() {
		if (xmlHttp.readyState == 4) {
			var results		=	xmlHttp.responseText;
			if(results != null && results != "") {
				var items	=	results.split(",");
				if(fieldName1 != "" && fieldName1 != null && fieldName1 != "null") {
					if(items[0] <= 150) {
						document.getElementById(fieldName1).value = items[0];
					} else {
						alert("Age Should not be Greater than 150 Years");
						document.getElementById(fieldName1).value	=	"";
						document.getElementById(fieldName2).value	=	"";
						document.getElementById(fieldName3).value	=	"";
						document.getElementById(fieldName4).value 	=	"";
						return;
					}
				} if(fieldName2 != "" && fieldName2 != null && fieldName2 != "null") {
					document.getElementById(fieldName2).value = items[1];
				}if(fieldName3 != "" && fieldName3 != null && fieldName3 != "null") {
					document.getElementById(fieldName3).value = items[2];
				}
			}
		}
	}
	function findDOBFromAge(yr,mon,day,dob,ageYr,ageMon,ageDays,estimate) {
		xmlHttp				=	GetXmlHttpObject();
		fieldName1			=	dob;
		fieldName2			=	ageYr;
		fieldName3			=	ageMon;
		fieldName4			=	ageDays;
		estimatedAge		=	estimate;
		if(yr > 150) {
			alert('Year Should not be greater than 150');
			document.getElementById(fieldName2).value = 0;
			yr				=	0;
		}
		if(mon > 11) {
			alert('Month Should not be greater than 11');
			document.getElementById(fieldName3).value = 0;
			mon				=	0;
		}
		if(day > 31) {
			alert('Days Should not be greater than 31');
			document.getElementById(fieldName4).value = 0;
			day				=	0;
		}
		if (xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			document.getElementById("estimatedAge").value="yes";
			var url			=	"ajaxAction.do?dispatch=findDOBFromAge&yr="+yr+"&mon="+mon+"&day="+day;
			xmlHttp.onreadystatechange	=	matChangedForDOB;
			xmlHttp.open("GET",url,true);
			xmlHttp.send(null);
		}	
	}
	function matChangedForDOB() { 
		if (xmlHttp.readyState == 4) {
			var results		=	xmlHttp.responseText;
			if(results != null && results != "") {
				document.getElementById(fieldName1).value = results;
				document.getElementById(estimatedAge).value ='estimated';
			}
		}
	} // End of Phani Methods	
function getWardNameOfNurseAssessment(str,name)
{
var ward=str;
fieldName = name;
	xmlHttp=GetXmlHttpObject();
	if (xmlHttp==null)	{
		alert ("Your browser does not support AJAX!");
		return;
	}else{
		var url="js/nurseassessmentward.jsp?deptID="+ward;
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
function getLocationListByServiceEntity(str,str1)
{  
  	var seEntity=str;
	fieldName = str1;
	xmlHttp=GetXmlHttpObject();
	if (xmlHttp==null)
	{
		alert ("Your browser does not support AJAX!");
		return;
	} 
	else
	{
		var url="js/locationlistbyserviceentity.jsp?serviceEntity="+seEntity;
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
function getEpisodeTypeByLocation(str,str1)
{  
  	var location=str;
	fieldName = str1;
	xmlHttp=GetXmlHttpObject();
	if (xmlHttp==null)
	{
		alert ("Your browser does not support AJAX!");
		return;
	} 
	else
	{
		var url="js/episodelistbylocation.jsp?location="+location;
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
function getDepartmentListByEpisodeType(str,str1)
{  
  	var episodetype=str;
	fieldName = str1;
	xmlHttp=GetXmlHttpObject();
	if (xmlHttp==null)
	{
		alert ("Your browser does not support AJAX!");
		return;
	} 
	else
	{
		var url="js/departmentlistbyepisode.jsp?episodeType="+episodetype;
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
function getDoctorNamesFromDept(deptID,doctorfield)
{  
	fieldName = doctorfield;
	//alert(deptID);
	xmlHttp=GetXmlHttpObject();
	if (xmlHttp==null)
	{
		alert ("Your browser does not support AJAX!");
		return;
	} 
	else
	{
		var url="js/doctornamesfromdept.jsp?departmentName="+deptID;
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

function getCustomer(str,name)
{
	
	var customerGroup=str;
	fieldName = name;
	xmlHttp=GetXmlHttpObject();
	if (xmlHttp==null)
	{
		alert ("Your browser does not support AJAX!");
		return;
	} 
	else
	{
		
		var url="js/payerplancustomer.jsp?customerGroup="+customerGroup;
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
function getPurchaseUnit(str,name)  //Kr
{
fieldName = name;
	var dept=str;
	xmlHttp=GetXmlHttpObject();
	if (xmlHttp==null)
	{
		alert ("Your browser does not support AJAX!");
		return;
	} 
	else
	{
      	var url="js/purchaseunit.jsp?serviceEntityID="+dept;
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

/*function getRoomTypeByResource(deptID,dept1,doctorfield)
{  
	fieldName = doctorfield;
	xmlHttp=GetXmlHttpObject();
	if (xmlHttp==null)
	{
		alert ("Your browser does not support AJAX!");
		return;
	} 
	else
	{
		var url="js/empTypesToWards.jsp?deptID="+deptID+"&purpose="+dept1;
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
	return 0;
}*/
function getOPDEpisodeFromPatientID(patientId)
{
	xmlHttp=GetXmlHttpObject();
	if (xmlHttp==null)
	{
		alert ("Your browser does not support AJAX!");
		return;
	} 
	else
	{
	//	alert("js/clinicaldescriptionfromid.jsp?id="+patientId+"&purpose=OPDEpisode");
		var url="js/clinicaldescriptionfromid.jsp?id="+patientId+"&purpose=OPDEpisode";
		xmlHttp.onreadystatechange=getOPDEpisode;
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
function getOPDEpisode() 
{ 
   if (xmlHttp.readyState==4)
 	{ 
		var results=xmlHttp.responseXML.getElementsByTagName("desc")[0];
		var items=results.childNodes[0].nodeValue;
		//alert("items"+items);
		if(items!=""){
			alert("For this patient open OPD episode is there "+items);
		//	return false;
		}
		jQuery.unblockUI();	
	}
}
function getStates2(str,state1)
{  
  	var country=str;
	fieldName = state1;
	xmlHttp=GetXmlHttpObject();
	if (xmlHttp==null)
	{
		alert ("Your browser does not support AJAX!");
		return;
	} 
	else
	{
		
		var url="js/States2.jsp?country="+country;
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
var qtyValue = "";
function getCaloriesFromDietItem(str,name,value)
{
var dietItem=str;
  
	fieldName = name;
      qtyValue = value;

	xmlHttp=GetXmlHttpObject();
	if (xmlHttp==null)
	{
		alert ("Your browser does not support AJAX!");
		return;
	} 
	else
	{
		
		var url="js/getCaloriesFromDietItem.jsp?dietItem="+dietItem;
		xmlHttp.onreadystatechange=getCaloriesFromDiet;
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
function getCaloriesFromDiet() 
{ 
	
	
	if (xmlHttp.readyState==4)
	{ 
		var combo=document.getElementById(fieldName);
		var results=xmlHttp.responseXML.getElementsByTagName("tag")[0];
		if(results.childNodes[0]!=null){
		   var items=results.childNodes[0].nodeValue.split(",");
		   combo.value = items[0];
               if(qtyValue!=""){
	               var cal = items[0];
	
	         if(cal!=""){
		      combo.value = parseInt(qtyValue * cal);
	        }
             } 
 	  }
 	  jQuery.unblockUI();	
   }	
}
function getOtSchSurgeonList(aID,date,ft,tt,name)
{
	fieldName = name;
	xmlHttp=GetXmlHttpObject();
	if (xmlHttp==null)
	{
		alert ("Your browser does not support AJAX!");
		return;
	} 
	else
	{
		var url="js/otschsurgeon.jsp?aID="+aID+"&date="+date+"&ft="+ft+"&tt="+tt+"&purpose="+name;
		xmlHttp.onreadystatechange=getOtSchSurgeon;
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
//Aswini
function getOtSchSurgeonDoctorList(aID,date,ft,tt,name){
	fieldName = name;
	 var dropdown = $('#' + fieldName);
     $.getJSON("ajaxAction.do?dispatch=getOTMemberList&aID="+aID+"&date="+date+"&ft="+ft+"&tt="+tt+"&purpose="+name, function(opts) {
         $('>option', dropdown).remove(); // Clean old options first.
         if (opts) {
        	 dropdown.append($('<option/>').val("").text("Select Surgeon"));
             $.each(opts, function(key, value) {
                 dropdown.append($('<option/>').val(key).text(value));
             });
         } else {
             dropdown.append($('<option/>').text('Please select ' + fieldName));
         }
     });
}
function getOtSchSurgeon() 
{ 
	if (xmlHttp.readyState==4)
	{ 
		var combo=document.getElementById(fieldName);
		combo.options.length=0;
		var results=xmlHttp.responseXML.getElementsByTagName("tag")[0];
		if(results.childNodes[0]!=null){
		var items=results.childNodes[0].nodeValue.split(",");
		//document.getElementById('txt').innerHTML=items;// document.getElementById("htext").value=items[0];
		var count=items.length;
		var i=0;
		var j=1;
		combo.options[0] = new Option('');
		while(i<count){
			//var options=items[i];
		//	combo.options[i]=new Option(items[i]);
	    	var m = new Option(items[i+1],items[i]);
		    combo.options[j] =m;
		if(stateValue!="" && stateValue == items[i+1]){
		       combo.options[j].selected = true;
		    }
		    i = i + 2;
		    j = j + 1;
		}
		}
		else{
			alert("OT Resources are not roastered");
		}
		jQuery.unblockUI();	
	}
}  
function getOtSchNurseList(aID,date,ft,tt,name)
{
	fieldName = name;
var dropdown = $('#' + fieldName);
$.getJSON("ajaxAction.do?dispatch=getOTMemberList&aID="+aID+"&date="+date+"&ft="+ft+"&tt="+tt+"&purpose="+name, function(opts) {
    $('>option', dropdown).remove(); // Clean old options first.
    if (opts) {
    	 dropdown.append($('<option/>').val("").text("Select Nurse"));
        $.each(opts, function(key, value) {
            dropdown.append($('<option/>').val(key).text(value));
        });
    } else {
        dropdown.append($('<option/>').text('Please select ' + fieldName));
    }
});
}
function getOtSchTechnicianList(aID,date,ft,tt,name)
{
	fieldName = name;
	 var dropdown = $('#' + fieldName);
     $.getJSON("ajaxAction.do?dispatch=getOTMemberList&aID="+aID+"&date="+date+"&ft="+ft+"&tt="+tt+"&purpose="+name, function(opts) {
         $('>option', dropdown).remove(); // Clean old options first.
         if (opts) {
        	 dropdown.append($('<option/>').val("").text("Select Technician"));
             $.each(opts, function(key, value) {
                 dropdown.append($('<option/>').val(key).text(value));
             });
         } else {
             dropdown.append($('<option/>').text('Please select ' + fieldName));
         }
     });
}
function getOtSchAnesthetisticList(aID,date,ft,tt,name)
{
	fieldName = name;
	 var dropdown = $('#' + fieldName);
     $.getJSON("ajaxAction.do?dispatch=getOTMemberList&aID="+aID+"&date="+date+"&ft="+ft+"&tt="+tt+"&purpose="+name, function(opts) {
         $('>option', dropdown).remove(); // Clean old options first.
         if (opts) {
        	 dropdown.append($('<option/>').val("").text("Select Anesthetistic"));
             $.each(opts, function(key, value) {
                 dropdown.append($('<option/>').val(key).text(value));
             });
         } else {
             dropdown.append($('<option/>').text('Please select ' + fieldName));
         }
     });
}
function getLocation(str,name)
{
	var serviceGroup=str;
	fieldName = name;
	xmlHttp=GetXmlHttpObject();
	if (xmlHttp==null)
	{
		alert ("Your browser does not support AJAX!");
		return;
	} 
	else
	{
		var url="js/location.jsp?serviceEntity="+serviceGroup;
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
function getGroup(str,name)
{
	
	var serviceGroup=str;
	fieldName = name;
	xmlHttp=GetXmlHttpObject();
	if (xmlHttp==null)
	{
		alert ("Your browser does not support AJAX!");
		return;
	} 
	else
	{
		
		var url="js/group.jsp?costCenterHierarchyId="+serviceGroup;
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
function getDepartment1(str,name)
{

fieldName = name;
	var dept=str;
	xmlHttp=GetXmlHttpObject();
	if (xmlHttp==null)
	{
		alert ("Your browser does not support AJAX!");
		return;
	} 
	else
	{
		var url="js/DeptFromServiceGroup1.jsp?serviceGroup="+dept;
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
function getMaterialGroups(str,name)
{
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
		var url="js/materialGroup.jsp?locationId="+profit;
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
function getWardDetails(str,name)
{  
  	var dept=str;
	fieldName = name;
	xmlHttp=GetXmlHttpObject();
	if (xmlHttp==null)
	{
		alert ("Your browser does not support AJAX!");
		return;
	} 
	else
	{
		var url="js/wardList.jsp?dept="+dept;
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
function getDrugsListFromCategory(str,state1)
{  
  	var category=str;
	fieldName = state1;
	xmlHttp=GetXmlHttpObject();
	if (xmlHttp==null)
	{
		alert ("Your browser does not support AJAX!");
		return;
	} 
	else
	{
		var url="js/drugMaterialMaster.jsp?category="+category;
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
function getFilmSizeListFromFilmType(str,state1)
{  
  	var filmType=str;
	fieldName = state1;
	xmlHttp=GetXmlHttpObject();
	if (xmlHttp==null)
	{
		alert ("Your browser does not support AJAX!");
		return;
	} 
	else
	{
		var url="js/filmSize.jsp?filmType="+filmType;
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
function getDoctorsByDept(deptID,doctorfield)
{  
	fieldName = doctorfield;
	xmlHttp=GetXmlHttpObject();
	if (xmlHttp==null)
	{
		alert ("Your browser does not support AJAX!");
		return;
	} 
	else
	{
		var url="js/doctors.jsp?deptID="+deptID;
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

function getWardsByDeptDoct(deptID,docID,wardfield)
{  
	fieldName = wardfield;
	xmlHttp=GetXmlHttpObject();
	if (xmlHttp==null)
	{
		alert ("Your browser does not support AJAX!");
		return;
	} 
	else
	{
		var url="js/wards.jsp?deptID="+deptID+"&docID="+docID;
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
function getWard(str,name)
{
var ward=str;

	fieldName = name;
	xmlHttp=GetXmlHttpObject();
	if (xmlHttp==null)
	{
		alert ("Your browser does not support AJAX!");
		return;
	} 
	else
	{
		var url="js/scheduleward.jsp?roomtype="+ward;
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
function getGroupByStructure(str,name)
{
	
	var structureId=str;
	fieldName = name;
	xmlHttp=GetXmlHttpObject();
	if (xmlHttp==null)
	{
		alert ("Your browser does not support AJAX!");
		return;
	} 
	else
	{
		var url="js/costcomponentgroup.jsp?structureId="+structureId;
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
function getGL(str,name)
{ 
	var gl=str;
	fieldName = name;
	xmlHttp=GetXmlHttpObject();
	if (xmlHttp==null)
	{
		alert ("Your browser does not support AJAX!");
		return;
	} 
	else
	{
		var url="js/getsebygl.jsp?glId="+gl;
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
function getRoasterType(str,name)
{
var roaster=str;
	fieldName = name;

	xmlHttp=GetXmlHttpObject();
	if (xmlHttp==null)
	{
		alert ("Your browser does not support AJAX!");
		return;
	} 
	else
	{
		var url="js/roasterType.jsp?department="+roaster;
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

function getEmpNameByType(str,name)
{

var roaster=str;
	fieldName = name;

	xmlHttp=GetXmlHttpObject();
	if (xmlHttp==null)
	{
		alert ("Your browser does not support AJAX!");
		return;
	} 
	else
	{
		var url="js/empNamesToEmpTypeID.jsp?department="+roaster;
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

/*function getRoomTypeByResource(deptID,doctorfield)
{  
  	var deptID = deptID;
  	//alert(deptID);
	fieldName = doctorfield;
	xmlHttp=GetXmlHttpObject();
	if (xmlHttp==null)
	{
		alert ("Your browser does not support AJAX!");
		return;
	} 
	else
	{
		var url="js/empTypesToWards.jsp?deptID="+deptID;
		xmlHttp.onreadystatechange=stateChanged;
		xmlHttp.open("GET",url,true);
		
		xmlHttp.send(null);
	}
}*/
 /*  function getHistory(str,name)
{
//	alert(document.getElementById('tablelength').value);
//	alert(str);
//	alert(name);

	var a= document.getElementById('tablelength').value;
	
	var history=str;
	fieldName = name+a;
	xmlHttp=GetXmlHttpObject();
	if (xmlHttp==null)
	{
		alert ("Your browser does not support AJAX!");
		return;
	} 
	else
	{
	//	alert("js/history.jsp?cheifcomplaint="+history);
		var url="js/history.jsp?cheifcomplaint="+history;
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
} */
function rosChanged() 
{ 
	if (xmlHttp.readyState==4)
	{ 
		var combo=document.getElementById(fieldName);
		combo.options.length=0;
		var results=xmlHttp.responseXML.getElementsByTagName("tag")[0];
		if(results.childNodes[0]!=null){
			var items=results.childNodes[0].nodeValue.split(",");
			//document.getElementById('txt').innerHTML=items;// document.getElementById("htext").value=items[0];
			var count=items.length;
			var i=0;
			var j=1;
			combo.options[0] = new Option('');
			while(i<count){
				//var options=items[i];
			//	combo.options[i]=new Option(items[i]);
				var m = new Option(items[i+1],items[i]);
				combo.options[j] =m;
			if(stateValue!="" && stateValue == items[i+1]){
				   combo.options[j].selected = true;
				}
				i = i + 2;
				j = j + 1;
			}
		}
		else{
			
			alert("No results found");
		}
		jQuery.unblockUI();	
	}
}

function getDoctorsByDept(deptID,doctorfield)
{  
	fieldName = doctorfield;
	xmlHttp=GetXmlHttpObject();
	if (xmlHttp==null)
	{
		alert ("Your browser does not support AJAX!");
		return;
	} 
	else
	{
		var url="js/cancelBeddoctors.jsp?deptID="+deptID;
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

function getWardsByDeptDoct(deptID,docID,wardfield)
{  
	fieldName = wardfield;
	xmlHttp=GetXmlHttpObject();
	if (xmlHttp==null)
	{
		alert ("Your browser does not support AJAX!");
		return;
	} 
	else
	{
		var url="js/cancelBedwards.jsp?deptID="+deptID+"&docID="+docID;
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
/*function showHint(ackID)
{
	xmlHttp=GetXmlHttpObject();
	if (xmlHttp==null)
	{
		alert ("Your browser does not support AJAX!");
		return;
	} 
	else
	{
		
		var url="js/getNoImages.jsp";
		url=url+"?ackID="+ackID;
		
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

}*/
function getActivityArea(str,name)
{
var service=str;
	fieldName = name;
	xmlHttp=GetXmlHttpObject();
	if (xmlHttp==null)
	{
		alert ("Your browser does not support AJAX!");
		return;
	} 
	else
	{
		var url="js/activityArea.jsp?requestedDepartment="+service;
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

/*function getTestName(str,name)
{
	var testName=str;
	fieldName = name;
	xmlHttp=GetXmlHttpObject();
	if (xmlHttp==null)
	{
		alert ("Your browser does not support AJAX!");
		return;
	} 
	else
	{
		var url="js/radiotest.jsp?testTypeID="+testName;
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

}*/
/*function getLocationName(str,name)
{
var entity=str;
fieldName = name;
	xmlHttp=GetXmlHttpObject();
	if (xmlHttp==null)
	{
		alert ("Your browser does not support AJAX!");
		return;
	} 
	else
	{
		var url="js/LocationChoose.jsp?serviceentity="+entity;
		xmlHttp.onreadystatechange=stateChanged;
		xmlHttp.open("GET",url,true);
		
		xmlHttp.send(null);
	}

}*/
function getMaterialDesc(str,name1,name2,name3,name4,name5){
	var matid=str;
	fieldName = name1;
	uomfield = name2;
	groupName=name3;
	pricefield = name4;
	locationField = name5;
      uomValue = "";
    if(matid!=""){   
	xmlHttp=GetXmlHttpObject();
	if (xmlHttp==null)
	{
		alert ("Your browser does not support AJAX!");
		return;
	} 
	else
	{
		var url="js/matdesc.jsp?matid="+matid;
		xmlHttp.onreadystatechange=matChangedPR;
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
}

function getStoresandSelect(str,name,storeValue)
{
   
	var profit=str;
	fieldName = name;
    stateValue =storeValue;
	xmlHttp=GetXmlHttpObject();
	if (xmlHttp==null)
	{
		alert ("Your browser does not support AJAX!");
		return;
	} 
	else
	{
		//var url="js/stores.jsp?locationId="+profit;
		var url = "ajaxAction.do?dispatch=stores&locationId="+profit;
		xmlHttp.onreadystatechange=storeChanged;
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
var groupName;
var uomfiled;
var pricefield;
var locationField;
var locValue;
var uomValue;
function getMaterialDescandLocSelect(str,name1,name2,name3,name4,name5,locVal,uomVal){
	var matid=str;
	fieldName = name1;
	uomfield = name2;
	groupName=name3;
	pricefield = name4;
	locationField = name5;
	locValue = locVal;
	uomValue = uomVal;
    if(matid!=""){
	   xmlHttp=GetXmlHttpObject();
	    if (xmlHttp==null)
	    {
		alert ("Your browser does not support AJAX!");
		return;
	   } 
	  else
	   {
		var url="js/matdesc.jsp?matid="+matid;
		xmlHttp.onreadystatechange=matChangedPR;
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
	
}

function storeChanged() 
{ 
	if (xmlHttp.readyState==4)
	{ 
		var combo=document.getElementById(fieldName);
		combo.options.length=0;
		var results=xmlHttp.responseXML.getElementsByTagName("tag")[0];
		var items=results.childNodes[0].nodeValue.split(",");
		
		var count=items.length;
		var i=0;
		var j=1;
		combo.options[0] = new Option('');
		while(i<count){
			//var options=items[i];
		   	var m = new Option(items[i+1],items[i]);
		    combo.options[j] =m;
            
		if(stateValue!="" && stateValue == items[i]){
                    combo.options[j].selected = true;
		       stateValue = "";
		    }
		    i = i + 2;
		    j = j + 1;
		}
		jQuery.unblockUI();	
	}
}
function getStates1(str,state1)
{  
  	var country=str;
	fieldName = state1;
	xmlHttp=GetXmlHttpObject();
	if (xmlHttp==null)
	{
		alert ("Your browser does not support AJAX!");
		return;
	} 
	else
	{
		
		var url="js/States1.jsp?corcountry="+country;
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
function getDoseOrder(deptID,docID,wardfield)
{  
	fieldName = wardfield;
	xmlHttp=GetXmlHttpObject();
	if (xmlHttp==null)
	{
		alert ("Your browser does not support AJAX!");
		return;
	} 
	else
	{
		var url="js/doseOrder.jsp?inr="+deptID+"&drug="+docID;
		xmlHttp.onreadystatechange=doseResult;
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

function doseResult1()
{
if (xmlHttp.readyState==4)
	{ 
	//alert(xmlHttp.responseTEXT);
		document.getElementById("doseOrdered").value=xmlHttp.responseTEXT;
	jQuery.unblockUI();	
	}
}

function getDoseOrdered(deptID,docID,wardfield)
{  
	fieldName = wardfield;
	xmlHttp=GetXmlHttpObject();
	if (xmlHttp==null)
	{
		alert ("Your browser does not support AJAX!");
		return;
	} 
	else
	{
		var url="js/doseOrdered.jsp?bloodSugar="+deptID+"&insulinOrdered="+docID;
		xmlHttp.onreadystatechange=doseResult1;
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
function doseResult()
{
if (xmlHttp.readyState==4)
	{ 
	document.getElementById("doseOrder").value=xmlHttp.responseTEXT;
	jQuery.unblockUI();	
	}
}
function getDoctorNameFromWard(str,name)
{
var doctorordered=str;
fieldName = name;
	xmlHttp=GetXmlHttpObject();
	if (xmlHttp==null)
	{
		alert ("Your browser does not support AJAX!");
		return;
	} 
	else
	{
		
		var url="js/doctorordered.jsp?wardID="+doctorordered;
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
function getDocumentType(str,name)
{
var servicename=str;
	fieldName = name;
	xmlHttp=GetXmlHttpObject();
	if (xmlHttp==null)
	{
		alert ("Your browser does not support AJAX!");
		return;
	} 
	else
	{
		
		var url="js/documentdescfromservice.jsp?serviceEntity="+servicename;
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
function getCurrentNumber(str,name)
{
var documenttype=str;
//alert(documenttype);
	fieldName = name;

	xmlHttp=GetXmlHttpObject();
	if (xmlHttp==null)
	{
		alert ("Your browser does not support AJAX!");
		return;
	} 
	else
	{		
		var url="js/currentnumber.jsp?documentType="+documenttype;
		xmlHttp.onreadystatechange=getCNumber;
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
function getCNumber()
{
if (xmlHttp.readyState==4)
	{ 
	//alert(xmlHttp.responseTEXT);
	document.getElementById("currentNumber").value=xmlHttp.responseTEXT;
	jQuery.unblockUI();	
	}
}

function getLocationDesc(str,name) {
var locId=str;
fieldName = name; 
	xmlHttp=GetXmlHttpObject();
	if (xmlHttp==null) {
		alert ("Your browser does not support AJAX!");
		return;
	} 
	else {
		var url="js/locationDesc.jsp?locationID="+locId;
		xmlHttp.onreadystatechange=locChange;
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
function locChange()  { 	
	if (xmlHttp.readyState==4) { 		
		var results=xmlHttp.responseXML.getElementsByTagName("tag")[0];
		var items=results.childNodes[0].nodeValue.split(",");
		document.getElementById(fieldName).value=items[0];
		jQuery.unblockUI();	
	}
}
function getAntiDoseOrdered(deptID,docID,wardfield) {  
	fieldName = wardfield;
	xmlHttp=GetXmlHttpObject();
	if (xmlHttp==null)
	{
		alert ("Your browser does not support AJAX!");
		return;
	} 
	else
	{
		var url="js/AntidoseOrdered.jsp?inr="+deptID+"&drug="+docID;
		xmlHttp.onreadystatechange=doseResult;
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
//Start Selected Location Jayasree
function getSelectedLocation(str,purchase) {	
	//alert("Assigned Locations");
	var serviceGroup=str;
	xmlHttp=GetXmlHttpObject();
	if (xmlHttp==null)	{
		alert ("Your browser does not support AJAX!");
		return;
	} else {		
		var url="js/selectedLocation.jsp?serviceEntity="+serviceGroup+"&purchase="+purchase;
		xmlHttp.onreadystatechange=selectedChanged;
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
function selectedChanged(){
	if (xmlHttp.readyState==4){	
    	var results=xmlHttp.responseXML.getElementsByTagName("tag")[0];
         if(results.childNodes[0]!=null){ 
			var items=results.childNodes[0].nodeValue.split("@");
			var count=items.length;					
			var i=0;
			while(i<count) {
				//alert("yyyyyyy"+items[i]);
				values(items[i]);				
				i++;
			}			
		}
		jQuery.unblockUI();	
	}
}
function getLocationPurchase(str,name) {
	var serviceGroup=str;	
	fieldName = name;	
	xmlHttp=GetXmlHttpObject();
	if (xmlHttp==null)	{
		alert ("Your browser does not support AJAX!");
		return;
	} else {		
		var url="js/purchaseunitlocation.jsp?serviceEntity="+serviceGroup;
		xmlHttp.onreadystatechange=stateChangedForMultiselection;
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
//This method for retrive data into multiselection box.
function stateChangedForMultiselection() { 
	if(xmlHttp.readyState==4) { 
		var combo=document.getElementById(fieldName);
		combo.options.length=0;
		var results=xmlHttp.responseXML.getElementsByTagName("tag")[0];			
		if(results.childNodes[0] != null) {				
			var items=results.childNodes[0].nodeValue.split(",");		
			var count=items.length;		
			var i=0;
			var j=0;			
			while(i<count){
				//var options=items[i];		
				var m = new Option(items[i+1],items[i]);
				combo.options[j] =m;
				if(stateValue!="" && stateValue == items[i]){
				   combo.options[j].selected = true;
				}
				i = i + 2;
				j = j + 1;
			}
		}
		jQuery.unblockUI();	
	}
}
	function getServiceEntityFromGeneralLedger(serviceID) {
		xmlHttp														=	GetXmlHttpObject();
		if (xmlHttp==null) {
			alert ("Your browser does not support AJAX!");
			return;
		}else {	
			var url													=	"js/getServiceEntityFromGeneralLedger.jsp?Service_Entity_ID="+serviceID;		
			xmlHttp.onreadystatechange								=	matChangedForCA;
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
	
	function getServiceEntityFromControllingArea(serviceID) {
		if(serviceID !=""){
			xmlHttp														=	GetXmlHttpObject();
			if (xmlHttp==null) {
				alert ("Your browser does not support AJAX!");
				return;
			}else {	
				var url													=	"js/getServiceEntityFromControllingArea.jsp?Service_Entity_ID="+serviceID;		
				xmlHttp.onreadystatechange								=	matChangedForCA;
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
		} else {
			getvaluesforCA("");
		}
	}
	
	function matChangedForCA() { 
		if (xmlHttp.readyState==4) { 
			var results=xmlHttp.responseXML.getElementsByTagName("tag")[0];	
			if(results.childNodes[0]!=null) {			
				var items=results.childNodes[0].nodeValue.split(",");					
				getvaluesforCA(items);				
			}else{
                alert("No Assignment  for this ServiceEntry");
            }				
		}
		jQuery.unblockUI();	
	}
	
/* Phani Ajax Methods in Accounts Module */
	function getAcctType(str1,str2,name){ 
		if(document.getElementById('glAccountCode').value == "" || document.getElementById('glAccountCode').value == "0"){
			alert("Please Enter GL Account Code First");
			document.getElementById('accountGroup').value			=	"";
			return false;
		}
		if(document.getElementById('accountGroup').value==""){
			return false;
		}
		var ag														=	str1;
		var glAccountCode											=	str2;
		fieldName 													= 	name;
		xmlHttp														=	GetXmlHttpObject();
		if (xmlHttp==null){
			alert ("Your browser does not support AJAX!");
			return;
		}else{
			var url													=	"../js/getAcctTypefromAcctGrp.jsp?acctGrp="+ag+"&glAccountCode="+glAccountCode;
			xmlHttp.onreadystatechange								=	matChangedAcctType;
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
		return;
	}
	function matChangedAcctType() { 
		if (xmlHttp.readyState==4) { 
			var combo												=	document.getElementById(fieldName);
			var results												=	xmlHttp.responseXML.getElementsByTagName("tag")[0];	
			if(results!=null){
				var items												=	results.childNodes[0].nodeValue.split(":");
				if(items[1] <1){
					alert("Gl Account Code is out of Account Group Range");
					document.getElementById("glAccountCode").value		=	"";
					document.getElementById("accountGroup").value		=	"";
					document.getElementById("accountType").value		=	"";
				}else{
					combo.value											=	items[0];
				}
			}
			jQuery.unblockUI();	
		}
	}
	function getCCHierarchy(str,name){
		if(document.getElementById("controlAreaId").value==""){
			alert("select Control Area");
			document.getElementById(name).value						=	"";
			return false;
		}
		var ca														=	str;
		fieldName 													= 	name;
		xmlHttp														=	GetXmlHttpObject();
		if (xmlHttp==null){
			alert ("Your browser does not support AJAX!");
			return;
		}else{
			var url													=	"js/getCCHierachyfromControlArea.jsp?controlArea="+ca;
			xmlHttp.onreadystatechange								=	matChanged;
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
		return;
	}
	function matChanged(){ 
        if (xmlHttp.readyState==4){ 
            var combo												=	document.getElementById(fieldName);
            var results												=	xmlHttp.responseXML.getElementsByTagName("tag")[0];
            var items												=	results.childNodes[0].nodeValue.split(",");
            combo.value												=	items[0];
            jQuery.unblockUI();
		}
	}

	// ------------ starting Account Determination ajax mehtods ----------------------
		function getServices(str,name) {
			//alert("hai"+str);
			//alert("hai66666666"+name);
			fieldName = name;
				var dept=str;
				xmlHttp=GetXmlHttpObject();
				if (xmlHttp==null)
				{
					alert ("Your browser does not support AJAX!");
					return;
				} 
				else
				{
			      	//alert("js/serviceEntityFromGroup.jsp?group="+dept);
					var url="js/serviceEntityFromGroup.jsp?group="+dept;
					xmlHttp.onreadystatechange=stateChanged;
					xmlHttp.open("GET",url,true);
					xmlHttp.send(null);
				}
	  	 }
	  	 
	  	 function getAssignLocation(str,name){
				//alert("hai"+str);
				//alert("hai66666666"+name);
				fieldName = name;
					var dept=str;
					xmlHttp=GetXmlHttpObject();
					if (xmlHttp==null)
					{
						alert ("Your browser does not support AJAX!");
						return;
					} 
					else
					{
						var url="js/assignLocationFromServiceEntity.jsp?servicePick="+dept;
						xmlHttp.onreadystatechange=stateChanged;
						xmlHttp.open("GET",url,true);
						xmlHttp.send(null);
					}
			}
	  	 function getDesc(str,name){
			   //alert("hai"+str);
			  // alert("hai66666666"+name);
			//document.getElementById(name).value=str;
				fieldName = name;
				var dept=str;
				xmlHttp1=GetXmlHttpObject();
				if (xmlHttp1==null)
				{
					alert ("Your browser does not support AJAX!");
					return;
				} 
				else
				{
					var url="js/assignCharOfAccFromServiceEntity.jsp?servicePick="+dept;
				      //alert(url);
			        	xmlHttp1.onreadystatechange=getDescription;
					xmlHttp1.open("GET",url,true);
					
					xmlHttp1.send(null);
				}
			}
	  	 
	  	 function getDescription() { 
		   if (xmlHttp1.readyState==4){ 
		 			 //�� alert(dfieldName);
					var txtfield=document.getElementById(fieldName);
					var results=xmlHttp1.responseXML.getElementsByTagName("tag")[0];
				     // alert(results);
		            	 var items=results.childNodes[0].nodeValue.split(",");
					//var items=results.childNodes[0].nodeValue;
				//	alert("items"+items[0]);
					txtfield.value = items[1];
					document.getElementById("hiddengeneralledger").value=items[0];
			  }
		}
		function getDebitAccount(str,name){
				   //alert("hai"+str);
				  // alert("hai66666666"+name);
					fieldName = name;
					var dept=str;
					xmlHttp=GetXmlHttpObject();
					if (xmlHttp==null)
					{
						alert ("Your browser does not support AJAX!");
						return;
					} 
					else
					{
						var url="js/debitacc.jsp?servicePick="+dept;
						xmlHttp.onreadystatechange=stateChanged;
						xmlHttp.open("GET",url,true);
						
						xmlHttp.send(null);
					}
			}
	// ------------ Ending Account Determination ajax mehtods ----------------------
	// -------------- Starting Rosting module ajax methods    ---------------
	
		function getEmpTypeByDept(deptID,doctorfield)
		{ 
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
					var url        =   "ajaxAction.do?dispatch=getEmpTypeByDept&deptID="+deptID;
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
		
		function getEmpTypeByDeptForConsultationRoster(deptID,doctorfield)
		{ 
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
		
		function getEmpTypeByDeptForOTRoster(deptID,doctorfield)
		{ 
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
					var url        =   "ajaxAction.do?dispatch=getEmpTypeByDeptForOTRoster&deptID="+deptID;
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
	
			function getRoaster(str,str1,name)
			{
			   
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
					var url = "ajaxAction.do?dispatch=getRoaster&deptID="+deptID+"&resourceType="+roaster;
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
			
			function getRoomTypeByResource(doctorId,deptId,doctorfield)	{  
				fieldName 		= 		doctorfield;
				xmlHttp			=		GetXmlHttpObject();
				if (xmlHttp==null) {
					alert ("Your browser does not support AJAX!");
					return;
				} else	{					
					var url = "ajaxAction.do?dispatch=getRoomTypeByResource&doctorId="+doctorId+"&deptId="+deptId;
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
		
		function getWard(str,name)
		{				
				var ward	=	str;
				fieldName 	=	name;
				xmlHttp		=	GetXmlHttpObject();
			if (xmlHttp==null)
			{
				alert ("Your browser does not support AJAX!");
				return;
			} 
			else
			{
				//var url="js/scheduleward.jsp?roomtype="+ward;
				var url = "ajaxAction.do?dispatch=getWard&roomtype="+ward;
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
		function getAllergen(str,name,matId)//  -------------- Starting  Clinical   Patient Allergy  module ajax   methods  -----------------	
		{
			var allergen	=	str;
			fieldName		=	name;
			xmlHttp=GetXmlHttpObject();
			if (xmlHttp==null)
			{
				alert ("Your browser does not support AJAX!");
				return;
			} 
			else
			{
			//	var url="js/allergen.jsp?allergyCategoryID="+allergen;
				var url = "ajaxAction.do?dispatch=getAllergen&allergyCategoryID="+allergen;
				xmlHttp.onreadystatechange=stateChangedForAllergen;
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
		
		function stateChangedForAllergen() { 
			if (xmlHttp.readyState == 4) { 
				var combo					=	document.getElementById(fieldName);
				combo.options.length		=	0;
				var results					=	xmlHttp.responseText;		
				if(results != null && results !="") {
					var items			=	results.split("~");		
					var count			=	items.length;
					var i				=	0;
					var j				=	2;
					combo.options[0] 	= 	new Option('','');
					combo.options[1] 	= 	new Option('Others','others');
					while(i < count) {
						var m 			= 	new Option(items[i+1],items[i]);
						combo.options[j]=	m;
						if(stateValue!="" && stateValue == items[i+1]){
							combo.options[j].selected 	= 	true;
						}
						i 				= 	i + 2;
						j 				= 	j + 1;
					}
				}else{
					combo.options[1] 	= 	new Option('Others','others');
				}
				jQuery.unblockUI();	
			}
		}
			
		function getReactions(str,str1,name)
		{
			var allergycategory	=	str1;
			var allergen		=	str;
			fieldName 			=	name;
			xmlHttp				=	GetXmlHttpObject();
				if (xmlHttp==null)
				{
					alert ("Your browser does not support AJAX!");
					return;
				} 
				else
				{
					//var url		=	"js/reactions.jsp?allergyCategoryID="+allergycategory+"&allergenID="+allergen;
					var url = "ajaxAction.do?dispatch=getReactions&allergyCategoryID="+allergycategory + "&allergenID="+allergen;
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
		function getCustomer(str,name) {
		var custmrGp	=	str;
		fieldName 			= 	name; 
		xmlHttp				=	GetXmlHttpObject();
		if (xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url			=	"js/customerAjax.jsp?custmrGp="+custmrGp;
			xmlHttp.onreadystatechange	=	stateChanged;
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
	
	
	function getHistory(str,name){
			var a= document.getElementById('tablelength').value;
			var history=str;
			fieldName = name+a;
			xmlHttp=GetXmlHttpObject();
			if (xmlHttp==null)
			{
				alert ("Your browser does not support AJAX!");
				return;
			} 
			else
			{
			//	alert("js/history.jsp?cheifcomplaint="+history);
				//var url="js/history.jsp?cheifcomplaint="+history;
				var url = "ajaxAction.do?dispatch=getHistory&cheifcomplaint="+history;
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
	
	// To get ros sub level values
		function getRos(id,name,length){
		    //alert("getRos");
			fieldName = name+length;
			xmlHttp=GetXmlHttpObject();
			if (xmlHttp==null)
			{
				alert ("Your browser does not support AJAX!");
				return;
			} 
			else
			{
			//	alert("js/rosmaster.jsp?id="+id+"&purpose="+name);
				//var url="js/rosmaster.jsp?id="+id+"&purpose="+name;
				var url = "ajaxAction.do?dispatch=getRos&id="+id+"&purpose="+name;
				xmlHttp.onreadystatechange=rosChanged;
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
		
		function getDietItems(id,name){
			/* if(id==""){  
				 return false;
			} */
			if(id == "") {  
            var combo = document.getElementById('dietItem'); // Assuming 'dietItem' is the ID for Diet Items dropdown
            combo.options.length = 0;
            combo.options[0] = new Option('Select'); // Set the first option as 'Select'
            return false;
        }
		    //alert("getRos");
			fieldName = name;
			xmlHttp=GetXmlHttpObject();
			if (xmlHttp==null)
			{
				alert ("Your browser does not support AJAX!");
				return;
			} 
			else
			{
				//alert("js/rosmaster.jsp?id="+id+"&purpose="+name);
				//var url="js/rosmaster.jsp?id="+id+"&purpose="+name;
				var url = "ajaxAction.do?dispatch=getDietItems&id="+id+"&purpose="+name;
				xmlHttp.onreadystatechange=dietGrpChanged;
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
		
		function dietGrpChanged() 
		{ 
			if (xmlHttp.readyState==4)
			{ 
				var combo=document.getElementById(fieldName);
				combo.options.length=0;
				var results=xmlHttp.responseXML.getElementsByTagName("tag")[0];
				if(results.childNodes[0]!=null){
					var items=results.childNodes[0].nodeValue.split(",");
					var count=items.length;
					var i=0;
					var j=1;
					combo.options[0] = new Option('Select');
					while(i<count){
					while(items[i+1].includes("adi---purush")){
						items[i+1]=items[i+1].replace('adi---purush','&');
					}
					while(items[i+1].includes("test----testing")){
						items[i+1]=items[i+1].replace('test----testing',',');
					}
						var m = new Option(items[i+1],items[i]);
						combo.options[j] =m;
					if(stateValue!="" && stateValue == items[i+1]){
						   combo.options[j].selected = true;
						}
						i = i + 2;
						j = j + 1;
					}
				}
				else{
					alert("Items are not mapped to this Food Group");   //sohaib
					combo.options[0] = new Option('Select');
				}
				jQuery.unblockUI();	
			}
		}
	 
	 // End   clinical Record under clinical Module methods
	 
/*	 function getClinicalDescriptionFromId(id,name,purpose,length){
			dfieldName 		=	name+length;
		    xmlHttp1		=	GetXmlHttpObject();
			if (xmlHttp1==null)
			{
				alert ("Your browser does not support AJAX!");
				return;
			} 
			else
			{
			
				//var url="js/clinicaldescriptionfromid.jsp?id="+id+"&purpose="+purpose;
				var url1        =   "ajaxAction.do?dispatch=getClinicalDescriptionFromId&id="+id+"&purpose="+purpose;
				xmlHttp1.onreadystatechange=getDescription1;
				xmlHttp1.open("GET",url1,true);
				xmlHttp1.send(null);
				
			}
	}
	 
	function getDescription1() 
{ 
	if(xmlHttp1.readyState== 4) { 
		 alert(getDescription1);
		var txtfield=document.getElementById(dfieldName);
		var results=xmlHttp1.responseXML.getElementsByTagName("desc")[0];
		//	 var items=results.childNodes[0].nodeValue.split(",");
		var items=results.childNodes[0].nodeValue;
		//	alert("items"+items[0]);
		txtfield.value = items;
	}
} */  
 

	function getPurchaseUnit(str,name) {
	//System.out.println("******* ajax method called***************");
		var serEnty	=	str;
		fieldName 			= 	name; 
		xmlHttp				=	GetXmlHttpObject();
		if (xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url			=	"js/purchaseAjax.jsp?serEnty="+serEnty;
			xmlHttp.onreadystatechange	=	stateChanged;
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

	// Radiology ajax methods starts
	function getTestName(str,name){
		if(str==""){
			document.getElementById('testNameID').value="";
			return false;
		}
		var testName=str;
		fieldName = name;
		xmlHttp=GetXmlHttpObject();
		if (xmlHttp==null){
			alert ("Your browser does not support AJAX!");
			return;
		}else{
			//var url="js/radiotest.jsp?testTypeID="+testName;
			var url = "ajaxAction.do?dispatch=getTestName&testTypeID="+testName;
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
	function getFilmsizes(str,name,mat_id){
		var matID=mat_id;
		var fmtypeID = str
		fieldName = name;
		xmlHttp=GetXmlHttpObject();
		if (xmlHttp==null){
			alert ("Your browser does not support AJAX!");
			return;
		}else{
			var url = "ajaxAction.do?dispatch=getFilmsizes&matid="+matID+"&fmtypeid="+fmtypeID;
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
	function showHint(ackID){
		xmlHttp=GetXmlHttpObject();
		if (xmlHttp==null){
			alert ("Your browser does not support AJAX!");
			return;
		}else{
			var url = "ajaxAction.do?dispatch=getNoImages&ackID="+ackID;
			xmlHttp.onreadystatechange=filmStateChanged;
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
	function filmStateChanged(){ 
		if (xmlHttp.readyState==4){ 
			document.getElementById("txtHint").innerHTML=xmlHttp.responseText;
		}
		jQuery.unblockUI();	
	}
 var qtyValue = "";
 function getCaloriesFromDietItem(str,name,value){
	var dietItem=str;
  
		fieldName = name;
  	    qtyValue = value;

		xmlHttp=GetXmlHttpObject();
		if (xmlHttp==null)
		{
			alert ("Your browser does not support AJAX!");
			return;
		} 
		else
		{
			var url="ajaxAction.do?dispatch=getCaloriesFromDietItem&dietItem="+dietItem;
			//var url="js/getCaloriesFromDietItem.jsp?dietItem="+dietItem;
			xmlHttp.onreadystatechange=getCaloriesFromDiet;
			xmlHttp.open("GET",url,true);
		
			xmlHttp.send(null);
		}

	}

	function getCaloriesFromDiet() { 
		if (xmlHttp.readyState==4)	{ 
			var combo=document.getElementById(fieldName);
			var results=xmlHttp.responseXML.getElementsByTagName("tag")[0];
		
			if(results.childNodes[0]!=null){
			   var items=results.childNodes[0].nodeValue.split(",");
			   combo.value = items[0];
       	        if(qtyValue!=""){
	      	         var cal = items[0];
	     	         if(cal!=""){
		  		   	 combo.value = parseInt(qtyValue * cal);
	     	     	 }
         	    } 
 		   }
  	  }	
	}
	
	//Govind function
	
	function getDoseOrdered(deptID,docID,wardfield){  
		var deptID = deptID;
  		var docID = docID;
		fieldName = wardfield;
		xmlHttp=GetXmlHttpObject();
		if (xmlHttp==null) {
			alert ("Your browser does not support AJAX!");
			return;
		}else {
			var url="ajaxAction.do?dispatch=getDoseOrdered&bloodSugar="+deptID+"&insulinOrdered="+docID;
			xmlHttp.onreadystatechange=doseResult1;
			xmlHttp.open("GET",url,true);
			xmlHttp.send(null);
		}
	}
	
	function doseResult1() {
		if (xmlHttp.readyState==4){ 
			//alert(xmlHttp.responseTEXT);
			//alert(xmlHttp.responseTEXT);
			document.getElementById("doseOrdered").value=xmlHttp.responseTEXT;
			
		}
	}
	
	function getAntiDoseOrdered(deptID,docID,wardfield) {  
		var deptID = deptID;
  		var docID = docID;
		fieldName = wardfield;
		xmlHttp=GetXmlHttpObject();
		if (xmlHttp==null) {
				alert ("Your browser does not support AJAX!");
				return;
		} 
		else {
			var url="ajaxAction.do?dispatch=getAntiDoseOrdered&inr="+deptID+"&drug="+docID;
			xmlHttp.onreadystatechange=doseResult;
			xmlHttp.open("GET",url,true);		
			xmlHttp.send(null);
		}
	}
	
	function doseResult() {
		if (xmlHttp.readyState==4){ 
			//alert(xmlHttp.responseTEXT);
			//alert(xmlHttp.responseTEXT);
			document.getElementById("doseOrder").value=xmlHttp.responseTEXT;
			
		}
	}
	function getPrimaryCostElementDesc(str1,str2,name,id){ 
		if(str2 == ""){
			alert("First Select Control Area");
			document.getElementById("primaryCostElementID").value	=	"";
			return false;
		}
		var pri														=	str1;
		var ca														=	str2;
		if(pri.length < 10) {
			alert("Cost Element Code should be 10 Characters");
			return false;
		}
		fieldName 													= 	name;
		idField													=	id;
		xmlHttp														=	GetXmlHttpObject();
		if (xmlHttp==null){
			alert ("Your browser does not support AJAX!");
			return;
		}else{
			var url													=	"ajaxAction.do?dispatch=getPrimaryCostElementDesc&priID="+pri+"&caID="+ca;
			xmlHttp.onreadystatechange								=	matChangedPriDetails;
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
		return;
	}
	function matChangedPriDetails() { 
		if (xmlHttp.readyState==4) { 
			var combo												=	document.getElementById(fieldName);
			var idcombo												=	document.getElementById(idField);
			var results												=	xmlHttp.responseXML.getElementsByTagName("tag")[0];
			if(results!=null && results!=""){
				var items												=	results.childNodes[0].nodeValue.split(":");
				if(items[0] =="null"){
					alert("Primary Cost Element Code Out of Number Range");
					document.getElementById("priCostElCode").value		=	"";
					document.getElementById("priCostEltDesc").value		=	"";
				}else{
					if(items[1] !="Profit and Loss"){
						alert("Account Type is not P&L Account");
						document.getElementById("priCostElCode").value	=	"";
						document.getElementById("priCostEltDesc").value	=	"";
					}else{
						combo.value										=	items[0];
						idcombo.value									=	items[2];
					}	
				}
			}else{
				alert("Primary Cost Element Code Out of Number Range");
				document.getElementById("priCostElCode").value		=	"";
				document.getElementById("priCostEltDesc").value		=	"";
			}
			jQuery.unblockUI();	
		}
	}
	function getSecondaryCostElementDesc(str){ 
		var sec														=	str;
		if(sec.length < 10) {
			alert("Secondary Cost Element Code should be 10 Characters");
			return false;
		}
		fieldName 													= 	name;
		xmlHttp														=	GetXmlHttpObject();
		if (xmlHttp==null){
			alert ("Your browser does not support AJAX!");
			return;
		}else{
			var url													=	"ajaxAction.do?dispatch=getSecondaryCostElementDesc&secID="+sec;
			xmlHttp.onreadystatechange								=	matChangedSecDetails;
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
		return;
	}
	function matChangedSecDetails() { 
		if (xmlHttp.readyState==4) { 
			var results												=	xmlHttp.responseXML.getElementsByTagName("tag")[0];
			var item												=	results.childNodes[0].nodeValue;
			if(results!=null && results!=""){
				if(item !=null && item!="null"){
					alert("Code Exist in Account Group Range");
					document.getElementById("secCostEltCode").value	=	"";
				}
			}
			jQuery.unblockUI();	
		}
	}
	
	
	var dosageField;
	function getDescriptionFromId(id,name,purpose,length) {

		//	alert("id:"+id+"name:"+name+"purpose:"+purpose);
		//	var a= document.getElementById('tablelength').value;
			
		//	var history=str;
		//	dfieldName = name+a;
			dfieldName = name+length;
			dosageField = purpose+length;
			xmlHttp1=GetXmlHttpObject();
			if (xmlHttp1==null)
			{
				alert ("Your browser does not support AJAX!");
				return;
			} 
			else
			{
			//	alert("js/medicaldescriptionfromid1.jsp?id="+id+"&purpose="+purpose);
				var url="ajaxAction.do?dispatch=getMedicalDescriptionFromId&id="+id+"&purpose="+purpose+"&name="+name;
				xmlHttp1.onreadystatechange=getDescription1;
				xmlHttp1.open("GET",url,true);
				
				xmlHttp1.send(null);
			}
	}


	function getDescription1() { 
	   if (xmlHttp1.readyState==4) { 
	  // alert(dfieldName);
				var txtfield=document.getElementById(dfieldName);
				var txtfield1=document.getElementById(dosageField);
				var results=xmlHttp1.responseXML.getElementsByTagName("desc")[0];
				 var items=results.childNodes[0].nodeValue.split(",");
			//	var items=results.childNodes[0].nodeValue;
			//	alert("items====>"+items);
				txtfield.value = items[0];
				txtfield1.value = items[1];
		}
	}

	
	// Purchase Requisition methods ----------------------------start
	
	function getMaterialDesc(str,name1,name2,name3,name4,name5){
	var matid=str;
	fieldName = name1;
	uomfield = name2;
	groupName=name3;
	pricefield = name4;
	locationField = name5;
      uomValue = "";
    if(matid!=""){   
	xmlHttp=GetXmlHttpObject();
	if (xmlHttp==null)
	{
		alert ("Your browser does not support AJAX!");
		return;
	} 
	else
	{
		
	//	var url="js/matdesc.jsp?matid="+matid;
		var url													=	"ajaxAction.do?dispatch=getMaterialDesc&matid="+matid;
		xmlHttp.onreadystatechange=matChangedPR;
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
	
}
	
 function matChangedPR() 
{ 
      
      
      if (xmlHttp.readyState==4)
      { 
           var combo=document.getElementById(fieldName);

            var results=xmlHttp.responseXML.getElementsByTagName("tag")[0];
            var items=results.childNodes[0].nodeValue.split(",");
             combo.value=items[0];
			// combo.readonly;
            var comboUom=document.getElementById(uomfield);
            comboUom.options.length=0;
            var comboGroup=document.getElementById(groupName);
             comboGroup.options.length=0;
            var price=document.getElementById(pricefield);
            price.value = items[3];
            var uomList=items[2].split("-");
	        var count=uomList.length;
		var ii=0;
		var ij=1;
		comboUom.options[0] = new Option('select...');
		while(ii<count){
			//var options=uomList[ii];
                 	var m = new Option(uomList[ii+1],uomList[ii]);
		    comboUom.options[ij] =m;
                if(uomValue != "" && uomValue == uomList[ii]){
                  comboUom.options[ij].selected = true;
		      
		    }
                 if(uomValue=="")
		        comboUom.options[ij].selected = true;

		    ii = ii + 2;
		    ij = ij + 1;
		}
      
	    var groupList=items[1].split("-");

	        var count1=groupList.length;
		var ii=0;
		var ij=1;
		comboGroup.options[0] = new Option('Select....');
		while(ii<count1){
			//var options=groupList[ii];
                	var m = new Option(groupList[ii+1],groupList[ii]);
		    comboGroup.options[ij] =m;
                comboGroup.options[ij].selected = true;
		    ii = ii + 2;
		    ij = ij + 1;
		}
        
        
         var comboLoc=document.getElementById(locationField);
             comboLoc.options.length=0;
        
        var locList=items[4].split("-");

	        var count1=locList.length;
		var ii=0;
		var ij=1;
		comboLoc.options[0] = new Option('Select....');
		while(ii<count1){
			//var options=locList[ii];
		  	var m = new Option(locList[ii+1],locList[ii]);
		    comboLoc.options[ij] =m;
              
		    if(locValue!="" && locValue == locList[ii]){
		        comboLoc.options[ij].selected = true;
		        locValue=="";
		    }
		
		    ii = ii + 2;
		    ij = ij + 1;
		}
	jQuery.unblockUI();	

      }
	}	
	
	function getStores(str,name){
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
		
		// this method used in Goods Transfer Others 
		function GetXmlHttpObject3() {
		var xmlHttp3		=	null;
		try {
			// Firefox, Opera 8.0+, Safari
			xmlHttp3		=	new XMLHttpRequest();
		}catch(e){
			// Internet Explorer
			try{
				xmlHttp3	=	new ActiveXObject("Msxml2.XMLHTTP");
			}catch(e){
				//alert("Microsoft.XMLHTTP");
				xmlHttp3	=	new ActiveXObject("Microsoft.XMLHTTP");
			}
		}	
		return xmlHttp3;
	}
		
		
	
		function getMaterialLocation(str,name){
		  //  alert("from location");
			var profit=str;
			fieldName = name;
			xmlHttp				=	GetXmlHttpObject();
			if (xmlHttp==null)
			{
				alert ("Your browser does not support AJAX!");
				return;
			} 
			else
			{
				//var url="js/stores.jsp?locationId="+profit;
				var url							=	"ajaxAction.do?dispatch=getMaterialLocation&materialId="+profit;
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
			
		
	function GetXmlHttpObject2() {
		var xmlHttp2		=	null;
		try {
			// Firefox, Opera 8.0+, Safari
			xmlHttp2		=	new XMLHttpRequest();
		}catch(e){
			// Internet Explorer
			try{
				xmlHttp2	=	new ActiveXObject("Msxml2.XMLHTTP");
			}catch(e){
				//alert("Microsoft.XMLHTTP");
				xmlHttp2	=	new ActiveXObject("Microsoft.XMLHTTP");
			}
		}	
		return xmlHttp2;
	}
		
		// this used in Goods Transfer other to Location
		function getMaterialToLocation(str,name){
		 // alert(" To location");
			var profit=str;
			fieldName1 = name;
			xmlHttp1			=	GetXmlHttpObject1();
			if (xmlHttp1 == null) {
				alert ("Your browser does not support AJAX!");
				return;
			} else {
				//var url="js/stores.jsp?locationId="+profit;
				var url							=	"ajaxAction.do?dispatch=getMaterialLocation&materialId="+profit;
				xmlHttp1.onreadystatechange=stateChanged1;
				xmlHttp1.open("GET",url,true);
				xmlHttp1.send(null);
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
		
		function stateChanged2() { 
		if (xmlHttp2.readyState == 4) { 
			var combo					=	document.getElementById(fieldName1);
			combo.options.length		=	0;
			var results					=	xmlHttp2.responseXML.getElementsByTagName("tag")[0];		
			if(results != null) {
				if(results.childNodes[0] != null) { 
					var items			=	results.childNodes[0].nodeValue.split(",");		
					var count			=	items.length;
					var i				=	0;
					var j				=	1;
					combo.options[0] 	= 	new Option('');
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
		
		
		var totPr;
		var rcPr;
	  function checkMaterialRecordPR(i,storeid,loc,matId,storeField,totQty,rcValue){
      //alert("HIIIII");
	  totPr=totQty;
	  rcPr=rcValue;
   		fieldName 	=	storeField;
		xmlHttp		=	GetXmlHttpObject();
		if (xmlHttp==null)
		{
			alert ("Your browser does not support AJAX!");
			return;
		} 
		else
		{
			var url							=	"ajaxAction.do?dispatch=checkMaterialRecordForPr&lstore="+storeid+"&matid="+matId+"&loc="+loc+"&i="+i;
			xmlHttp.onreadystatechange=checkMaterialRecordExistPR;
			xmlHttp.open("GET",url,true);
			xmlHttp.send(null);
		}
	}	
	function checkMaterialRecordExistPR(){
		  if (xmlHttp.readyState==4)
		  {   
      		//var combo=document.getElementById(fieldName);
			var results=xmlHttp.responseXML.getElementsByTagName("tag")[0]; 
			var items=results.childNodes[0].nodeValue.split(",");
			var  i=items[1];
			document.getElementById("stock"+i).value=items[0];
			document.getElementById("matMrp"+i).value=items[2];
			document.getElementById("previousVendor"+i).value=items[3];
			document.getElementById("soldQty"+i).value=items[4];
			var rcApPR=parseFloat(items[5]).toFixed(2);
			document.getElementById("rcApprovedPrice"+i).value=rcApPR;
			
			if(totPr!="null" && rcPr!="null" && totPr!="" && rcPr!="" && rcPr==1){
				document.getElementById("totvalue"+i).value=parseFloat(items[5]*totPr).toFixed(2);
			}
			 jQuery.unblockUI();	
		  }
	}	
    function checkMaterialRecord(storeid,loc,matId,storeField){
      //  alert("checkMaterial"+storeid+":"+loc+":"+matId+":"+storeField);
   		fieldName 	=	storeField;
		xmlHttp		=	GetXmlHttpObject();
		if (xmlHttp==null)
		{
			alert ("Your browser does not support AJAX!");
			return;
		} 
		else
		{
			//var url="js/checkMaterialRecord.jsp?store="+storeid+"&matid="+matId+"&loc="+loc;
			var url							=	"ajaxAction.do?dispatch=checkMaterialRecord&lstore="+storeid+"&matid="+matId+"&loc="+loc;
			//	var url="js/reaction.jsp?AllergyCategory ="+AllergyCategory+"&Allergen ="+Allergen;
			xmlHttp.onreadystatechange=checkMaterialRecordExist;
			xmlHttp.open("GET",url,true);
			xmlHttp.send(null);
		}
	}
	function checkMaterialRecordExist(){
		  if (xmlHttp.readyState==4)
		  {    
      		//var combo=document.getElementById(fieldName);
			var results=xmlHttp.responseXML.getElementsByTagName("tag")[0]; 
			var items=results.childNodes[0].nodeValue.split(",");
			if(items[0]=="NotExist"){
			  alert("No Material Exist with this Store");
			   document.getElementById(fieldName).options[0].selected = true;
			}
			 jQuery.unblockUI();	  
		  }
	}		
	// Ramesh
	
	function purchaseUnitAssignment(purchaseID,loc,matId,purchasingUnit){
      // alert("checkMaterial"+storeid+":"+loc+":"+matId+":"+storeField);
   		fieldName 	=	purchasingUnit;
		xmlHttp		=	GetXmlHttpObject();
		if (xmlHttp==null)
		{
			alert ("Your browser does not support AJAX!");
			return;
		} 
		else
		{
			var url							=	"ajaxAction.do?dispatch=checkPurchaseUnitAssignment&purchaseId="+purchaseID+"&matid="+matId+"&loc="+loc;
			xmlHttp.onreadystatechange=checkMaterialPurchaseUnitAssignmentExist;
			xmlHttp.open("GET",url,true);
			xmlHttp.send(null);
		}
	}
	
	function checkMaterialPurchaseUnitAssignmentExist(){
		  if (xmlHttp.readyState==4)
		  {    
			var results=xmlHttp.responseXML.getElementsByTagName("tag")[0]; 
			var items=results.childNodes[0].nodeValue.split(",");
			if(items[0]=="NotExist"){
			  alert("  No Purchase Unit Assignment Exist with this Location");
			   document.getElementById(fieldName).options[0].selected = true;
			}
			 jQuery.unblockUI();	  
		  }
	}
	
 /*  Ajax Methods in Accounts configuration Module */
 
 function getAcctTypeByGroup(str1,name){ 
		if(document.getElementById('accountGroup').value==""){
			return false;
		}
		var glAccountGroup											=	str1;
		fieldName 													= 	name;
		xmlHttp														=	GetXmlHttpObject();
		if (xmlHttp==null){
			alert ("Your browser does not support AJAX!");
			return;
		}else{
			//var url													=	"../js/getAcctTypefromAcctGrp.jsp?acctGrp="+ag+"&glAccountCode="+glAccountCode;
			var url													=	"ajaxAction.do?dispatch=getAcctTypeByGroup&acctGrp="+glAccountGroup;
			xmlHttp.onreadystatechange								=	matChangedAcctType1;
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
		return;
	}
 	function matChangedAcctType1() { 
		if (xmlHttp.readyState==4) { 
			var combo												=	document.getElementById(fieldName);
			var results												=	xmlHttp.responseXML.getElementsByTagName("tag")[0];	
			if(results!=null){
				var items												=	results.childNodes[0].nodeValue.split(":");
				if(items[1] <1){
					document.getElementById("accountType").value		=	"";
				}else{
					combo.value											=	items[0];
				}
			}
			jQuery.unblockUI();	
		}
	}
 	
 	var dosageField1;
 	function getDescriptionFromIdMRoute(id,name,purpose,length,mol,route) {
 		dfieldName = name+length;
 		dfieldName2 = mol+length;
 		dfieldName3 = route+length;
 		dosageField1 = purpose+length;
 		xmlHttp1=GetXmlHttpObject();
 		if (xmlHttp1==null){
 			alert ("Your browser does not support AJAX!");
 			return;
 		} 
 		else {
 			var url="ajaxAction.do?dispatch=getMedicalDescriptionFromIdMID&id="+id+"&purpose="+purpose+"&name="+name;
 			xmlHttp1.onreadystatechange=getDescription2;
 			xmlHttp1.open("GET",url,true);
 			xmlHttp1.send(null);
 		}
 	}

	function getDescription2() { 
		if (xmlHttp1.readyState==4) { 
			var txtfield=document.getElementById(dfieldName);
			var txtfield1=document.getElementById(dosageField1);
			var txtfield2=document.getElementById(dfieldName2);
			var txtfield3=document.getElementById(dfieldName3);
			var results=xmlHttp1.responseXML.getElementsByTagName("desc")[0];
			var items=results.childNodes[0].nodeValue.split(",");
			txtfield.value = items[0];
			if(items[1]!="null" && items[1]!=""){
				txtfield1.value = items[1];
			}else{
				txtfield1.value = "";
			}
			txtfield2.value = items[2];
			txtfield3.value = items[3];
		}
	}
	

	function getTransactionListValue(str,str1,str2,name) {
		//alert(" hai  ");
		var role = str1;
		var loc = str;
		var sentity = str2;
		var role = role+","+loc+","+sentity;
		dfieldName = name;
		xmlHttp1=GetXmlHttpObject();
		if (xmlHttp1==null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {	
			var url="ajaxAction.do?dispatch=getTransactionListValues&role="+str1+"&loc="+str+"&sentity="+str2;
			//var url="js/transactionList.jsp?roleid="+role;
			xmlHttp1.onreadystatechange=getDescriptionTr;
			xmlHttp1.open("GET",url,true);		
			xmlHttp1.send(null);
		}
	}
	
	function getDescriptionTr() { 
		if (xmlHttp1.readyState==4){ 
			var txtfield=document.getElementById(dfieldName);
			var results=xmlHttp1.responseXML.getElementsByTagName("desc")[0];
			if(results.childNodes[0]!=null) { 
				var items=results.childNodes[0].nodeValue;
				txtfield.value = items;
			}	
		}
	}
	
	function getChiefComplaints(ccName) {
		fieldName 			= 	ccName;
		xmlHttp				=	GetXmlHttpObject();
		if (xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url        	=   "ajaxAction.do?dispatch=getChiefComplaints";
			xmlHttp.onreadystatechange	=	stateChangedCC;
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
	
	function getPatientCategoryList(ccName) {
		fieldName 			= 	ccName;
		xmlHttp				=	GetXmlHttpObject();
		if (xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url        	=   "ajaxAction.do?dispatch=getPatientCategoryList";
			xmlHttp.onreadystatechange	=	stateChangedCC;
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
	
	function stateChangedCC() { 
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
	
	function getSurgicalHistory(phName) {
		fieldName 			= 	phName;
		xmlHttp				=	GetXmlHttpObject();
		if (xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url        	=   "ajaxAction.do?dispatch=getSurgicalHistory";
			xmlHttp.onreadystatechange	=	stateChangedPH;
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
	
	function stateChangedPH() { 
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
	
	function getPersonalHistory(phName) {
		fieldName 			= 	phName;
		xmlHttp				=	GetXmlHttpObject();
		if (xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url        	=   "ajaxAction.do?dispatch=getPersonalHistory";
			xmlHttp.onreadystatechange	=	stateChangedPEH;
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
	
	function stateChangedPEH() { 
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
	
	function getOccupationalHistory(phName) {
		fieldName 			= 	phName;
		xmlHttp				=	GetXmlHttpObject();
		if (xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url        	=   "ajaxAction.do?dispatch=getOccupationalHistory";
			xmlHttp.onreadystatechange	=	stateChangedOH;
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
	
	function stateChangedOH() { 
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
	
	function getPayerPlanForPatient(patientId,episodeId,name){
		var patId			=	patientId;
		var epiId			=	episodeId;
		fieldName 			= 	name; 
		stateValue			=	1001;
		xmlHttp				=	GetXmlHttpObject();
		if (xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url			=	"ajaxAction.do?dispatch=getPayerPlanForPatient&patId="+patId+"&epiId="+epiId;
			xmlHttp.onreadystatechange	=	stateChangedForCR;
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
	
	function stateChangedForCR() {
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
						if(stateValue!="" && stateValue == items[i]){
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

	function getCurrentPayerPlan(str1,str2,name) {
		var patId			=	str1;
		var epiId			=	str2;
		fieldName1 			= 	name; 
		xmlHttp1			=	GetXmlHttpObject1();
		if (xmlHttp1 == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url			=	"ajaxAction.do?dispatch=getCurrentPayerPlan&patId="+patId+"&epiId="+epiId;
			xmlHttp1.onreadystatechange	=	matChangedForPayerPlan;
			xmlHttp1.open("GET",url,true);		
			xmlHttp1.send(null);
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

	function matChangedForPayerPlan() {
		if (xmlHttp1.readyState == 4) {
			var results1		=	xmlHttp1.responseText;
			if(results1 != null && results1 != "") {
				document.getElementById(fieldName1).innerHTML = results1;
			}
			jQuery.unblockUI();
		}
	}
	//rahiman started here 
	function getCurrentPayerPlanIP(str1,str2) {
		var patId			=	str1;
		var epiId			=	str2;
		//fieldName1 			= 	name; 
		xmlHttp1			=	GetXmlHttpObject1();
		if (xmlHttp1 == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url			=	"ajaxAction.do?dispatch=getCurrentPayerPlan&patId="+patId+"&epiId="+epiId;
			xmlHttp1.onreadystatechange	=	matChangedForPayerPlanIP;
			xmlHttp1.open("GET",url,true);		
			xmlHttp1.send(null);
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
	
	function matChangedForPayerPlanIP() {
		if (xmlHttp1.readyState == 4) {
			var results1		=	xmlHttp1.responseText;
			if(results1 != null && results1 != "") {
				//alert(results1);
				
					 	let text = results1;
							const orderId = text.split(",");
							var orderIdSplit = orderId[0]; 
							var orderIdSplitId = orderId[1]; 
							
							//alert(orderIdSplitId+"normal alert === "+orderIdSplit);
				
				if(orderIdSplit=="CASH"){
					document.getElementById("cashType").checked = true;					
					document.getElementById("payerId").value = orderIdSplitId;					
					document.getElementById("payerName").value = orderIdSplit;					
				}else{
					document.getElementById("creditType").checked = true;
					document.getElementById("payerId").value = orderIdSplitId;					
					document.getElementById("payerName").value = orderIdSplit;
				}
			}
			jQuery.unblockUI();
		}
	}
	//rahiman end here 
	function getPatientPayerPlans(patientId,episodeId,name){
		var patId			=	patientId;
		var epiId			=	episodeId;
		fieldName 			= 	name; 
		stateValue			=	1001;
		xmlHttp				=	GetXmlHttpObject();
		if (xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url			=	"ajaxAction.do?dispatch=getPayerPlanForPatient&patId="+patId+"&epiId="+epiId;
			xmlHttp.onreadystatechange	=	stateChanged;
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
	
	function makeFavouriteDrug(drug,user) {
		var drugId			=	drug;
		var userId			=	user;
		fieldName			= 	drug;
		xmlHttp				=	GetXmlHttpObject();
		if (xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url			=	"ajaxAction.do?dispatch=makeFavouriteDrug&drugId="+drugId+"&userId="+userId;
			xmlHttp.onreadystatechange	=	matChangedForFavDrug;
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
	
	function makeFavouriteService(drug,user) {
		//alert("====="+drug)
		var drugId			=	drug;
		var userId			=	user;
		fieldName			= 	drug;
		xmlHttp				=	GetXmlHttpObject();
		if (xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url			=	"ajaxAction.do?dispatch=makeFavouriteService&drugId="+drugId+"&userId="+userId;
			xmlHttp.onreadystatechange	=	matChangedForFavService;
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

	function matChangedForFavDrug() {
		if (xmlHttp.readyState == 4) {
			var results1		=	xmlHttp.responseText;
			if(results1 != null && results1 != "") {
				$('<div></div>').appendTo('body')
					.html('<div><h6>'+results1+'</h6></div>')
					.dialog({
						modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
						width: 'auto', resizable: false,
						buttons: {
							ok: function () {
								$(this).dialog("close");
							}
						},
						close: function (event, ui) {
							$(this).remove();
						}
					});
			}
			document.getElementById(fieldName).src		=	"images/favourite_icon.png";
			document.getElementById(fieldName).onclick	=	function(event){makeUnFavouriteDrug(event.target.id,document.getElementById("favUser").value)};
			jQuery.unblockUI();			
		}
	}
	
	
	function matChangedForFavService() {
		if (xmlHttp.readyState == 4) {
			var results1		=	xmlHttp.responseText;
			if(results1 != null && results1 != "") {
				$('<div></div>').appendTo('body')
					.html('<div><h6>'+results1+'</h6></div>')
					.dialog({
						modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
						width: 'auto', resizable: false,
						buttons: {
							ok: function () {
								$(this).dialog("close");
							}
						},
						close: function (event, ui) {
							$(this).remove();
						}
					});
			}
			document.getElementById(fieldName).src		=	"images/favourite_icon.png";
			document.getElementById(fieldName).onclick	=	function(event){makeUnFavouriteService(event.target.id,document.getElementById("favUser").value)};
			jQuery.unblockUI();			
		}
	}
	
	function makeUnFavouriteDrug(drug,user) {
		var drugId			=	drug;
		var userId			=	user;
		fieldName2			= 	drug;
		xmlHttp				=	GetXmlHttpObject();
		if (xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url			=	"ajaxAction.do?dispatch=makeUnFavouriteDrug&drugId="+drugId+"&userId="+userId;
			xmlHttp.onreadystatechange	=	matChangedForUnFavDrug;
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
	
	
	function makeUnFavouriteService(drug,user) {
		var drugId			=	drug;
		var userId			=	user;
		fieldName2			= 	drug;
		xmlHttp				=	GetXmlHttpObject();
		if (xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url			=	"ajaxAction.do?dispatch=makeUnFavouriteService&drugId="+drugId+"&userId="+userId;
			xmlHttp.onreadystatechange	=	matChangedForUnFavService;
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
	
	function matChangedForUnFavDrug() {
		if (xmlHttp.readyState == 4) {
			var results1		=	xmlHttp.responseText;
			if(results1 != null && results1 != "") {
				$('<div></div>').appendTo('body')
					.html('<div><h6>'+results1+'</h6></div>')
					.dialog({
						modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
						width: 'auto', resizable: false,
						buttons: {
							ok: function () {
								$(this).dialog("close");
							}
						},
						close: function (event, ui) {
							$(this).remove();
						}
					});
			}
			document.getElementById(fieldName2).src		=	"images/unfavourite_icon.png";
			document.getElementById(fieldName2).onclick	=	function(event){makeFavouriteDrug(event.target.id,document.getElementById("favUser").value)};
			jQuery.unblockUI();			
		}
	}
	
	function matChangedForUnFavService() {
		if (xmlHttp.readyState == 4) {
			var results1		=	xmlHttp.responseText;
			if(results1 != null && results1 != "") {
				$('<div></div>').appendTo('body')
					.html('<div><h6>'+results1+'</h6></div>')
					.dialog({
						modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
						width: 'auto', resizable: false,
						buttons: {
							ok: function () {
								$(this).dialog("close");
							}
						},
						close: function (event, ui) {
							$(this).remove();
						}
					});
			}
			document.getElementById(fieldName2).src		=	"images/unfavourite_icon.png";
			document.getElementById(fieldName2).onclick	=	function(event){makeFavouriteService(event.target.id,document.getElementById("favUser").value)};
			jQuery.unblockUI();			
		}
	}
	
	function checkFavDrug(drug,user,iteration) {
		var drugId			=	drug;
		var userId			=	user;
		fieldName			= 	drug;
		xmlHttp				=	GetXmlHttpObject();
		if (xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url			=	"ajaxAction.do?dispatch=checkFavDrug&drugId="+drugId+"&userId="+userId;
			xmlHttp.onreadystatechange	=	matChangedForCheckFavDrug;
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
	
	function checkFavService(service,user,iteration) {
		
		var serviceId			=	service;
		var userId			=	user;
		fieldName		= 	service;
		//alert("===="+fieldName)
		xmlHttp				=	GetXmlHttpObject();
		if (xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url			=	"ajaxAction.do?dispatch=checkFavService&serviceId="+serviceId+"&userId="+userId;
			xmlHttp.onreadystatechange	=	matChangedForCheckFavService;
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
	
	
	function matChangedForCheckFavService() {
		// alert("==testing the image path==="+document.getElementById(fieldName).src);
		if (xmlHttp.readyState == 4) {
			var results1		=	xmlHttp.responseText;
			 //alert("results1============"+results1);
			if(results1 != null && results1 != "" && results1 != "0") {
				document.getElementById(fieldName).src="images/favourite_icon.png";
				document.getElementById(fieldName).onclick = function(event){makeUnFavouriteService(event.target.id,document.getElementById("favUser").value)};
			}  else {
				document.getElementById(fieldName).src="images/unfavourite_icon.png";
				document.getElementById(fieldName).onclick = function(event){makeFavouriteService(event.target.id,document.getElementById("favUser").value)};
			} 
			jQuery.unblockUI();			
		}
	}
	function matChangedForCheckFavDrug() {
		
		if (xmlHttp.readyState == 4) {
			//alert("==drugs =="+document.getElementById(fieldName).src);
			var results1		=	xmlHttp.responseText;
			if(results1 != null && results1 != "" && results1 != "0") {
				document.getElementById(fieldName).src="images/favourite_icon.png";
				document.getElementById(fieldName).onclick = function(event){makeUnFavouriteDrug(event.target.id,document.getElementById("favUser").value)};
			} else {
				document.getElementById(fieldName).src="images/unfavourite_icon.png";
				document.getElementById(fieldName).onclick = function(event){makeFavouriteDrug(event.target.id,document.getElementById("favUser").value)};
			}
			jQuery.unblockUI();			
		}
	}
	/*	----------------------Start of ICd code Fav---------------------------- */
	/*function checkFavICDCode(icdCode,user,iteration) {
		console.log('-----iteration----'+iteration);
		var icdId			=	icdCode;
		var userId			=	user;
		fieldName			= 	icdCode;
		xmlHttp				=	GetXmlHttpObject();
		if (xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url			=	"ajaxAction.do?dispatch=checkFavICDCode&icdId="+icdId+"&userId="+userId;
			xmlHttp.onreadystatechange	=	matChangedForCheckFavICDCode;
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
	
	function matChangedForCheckFavICDCode() {
		if (xmlHttp.readyState == 4) {
			var results1		=	xmlHttp.responseText;
			if(results1 != null && results1 != "" && results1 != "0") {
				document.getElementById(fieldName).src="images/favourite_icon.png";
				document.getElementById(fieldName).onclick = function(event){makeUnFavouriteICDCode(event.target.id,document.getElementById("favUser").value)};
			} else {
				document.getElementById(fieldName).src="images/unfavourite_icon.png";
				document.getElementById(fieldName).onclick = function(event){makeFavouriteICDCode(event.target.id,document.getElementById("favUser").value)};
			}
			jQuery.unblockUI();			
		}
	}*/
	
	function makeFavouriteICDCode(icdId,user) {
		var icdId1			=	icdId.substring(2);
		if(icdId1!='others'){
			var userId			=	user;
			fieldName			= 	icdId;
			xmlHttp				=	GetXmlHttpObject();
			if (xmlHttp == null) {
				alert ("Your browser does not support AJAX!");
				return;
			} else {
				var url			=	"ajaxAction.do?dispatch=makeFavouriteICDCode&icdId="+icdId1+"&userId="+userId;
				xmlHttp.onreadystatechange	=	matChangedForFavICDCode;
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
	}

	function matChangedForFavICDCode() {
		if (xmlHttp.readyState == 4) {
			var results1		=	xmlHttp.responseText;
			if(results1 != null && results1 != "") {
				$('<div></div>').appendTo('body')
					.html('<div><h6>'+results1+'</h6></div>')
					.dialog({
						modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
						width: 'auto', resizable: false,
						buttons: {
							ok: function () {
								$(this).dialog("close");
							}
						},
						close: function (event, ui) {
							$(this).remove();
						}
					});
			}
			document.getElementById(fieldName).src		=	"images/favourite_icon.png";
			document.getElementById(fieldName).onclick	=	function(event){makeUnFavouriteICDCode(event.target.id,document.getElementById("favUser").value)};
			jQuery.unblockUI();			
		}
	}
	
	function makeUnFavouriteICDCode(icdId,user) {
		
		var icdId1			=	icdId.substring(2);
		if(icdId1!='others'){
			var userId			=	user;
			fieldName2			= 	icdId;
			xmlHttp				=	GetXmlHttpObject();
			if (xmlHttp == null) {
				alert ("Your browser does not support AJAX!");
				return;
			} else {
				var url			=	"ajaxAction.do?dispatch=makeUnFavouriteICDCode&icdId="+icdId1+"&userId="+userId;
				xmlHttp.onreadystatechange	=	matChangedForUnFavICDCode;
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
	}
	
	function matChangedForUnFavICDCode() {
		if (xmlHttp.readyState == 4) {
			var results1		=	xmlHttp.responseText;
			if(results1 != null && results1 != "") {
				$('<div></div>').appendTo('body')
					.html('<div><h6>'+results1+'</h6></div>')
					.dialog({
						modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
						width: 'auto', resizable: false,
						buttons: {
							ok: function () {
								$(this).dialog("close");
							}
						},
						close: function (event, ui) {
							$(this).remove();
						}
					});
			}
			document.getElementById(fieldName2).src		=	"images/unfavourite_icon.png";
			document.getElementById(fieldName2).onclick	=	function(event){makeFavouriteICDCode(event.target.id,document.getElementById("favUser").value)};
			jQuery.unblockUI();			
		}
	}
	function getICDCodesFromFavourites(str,name){
		var userId				=	str;
		fieldName	 			= 	name;		
		xmlHttp					=	GetXmlHttpObject();
		if(xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url       	 	=   "ajaxAction.do?dispatch=getFavICDCodesForUser&userID="+userId;
			xmlHttp.onreadystatechange	=	stateChangedForUserFavICDCode;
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
	
	function getICDCodesFromDept(str,name){
		var deptId				=	str;
		fieldName	 			= 	name;		
		xmlHttp					=	GetXmlHttpObject();
		if(xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url       	 	=   "ajaxAction.do?dispatch=getICDCodesFromDept&deptID="+deptId;
			xmlHttp.onreadystatechange	=	stateChangedForUserFavICDCode;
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
	
	function stateChangedForUserFavICDCode() { 
		if (xmlHttp.readyState == 4) { 
			$('#icdTable').empty();
			var results=xmlHttp.responseXML.getElementsByTagName("tag")[0];
			if(results.childNodes[0] != null) {
				var items=results.childNodes[0].nodeValue.split("#");
				var count=items.length;
				var i=0;
				var j=1;
				while(i<count){
					addRowToICDTable(items[i],items[i+1]);
					i = i + 2;
				}
			}
			jQuery.unblockUI();	
		}
	}
	
	/* ---------------------------------End Of Fav ICD codes-----------------------------*/
	
	function CalcRecordno(str,name){
		var plurality=str;
		fieldName=name;
		xmlHttp=GetXmlHttpObject();
		if (xmlHttp==null){
			alert ("Your browser does not support AJAX!");
			return;
		}else{
			var url="js/recordno.jsp?plrality="+plurality;
			var url	=	"ajaxAction.do?dispatch=getRecordsNo&plrality="+plurality;
			xmlHttp.onreadystatechange=stateChangedRecord;
			xmlHttp.open("GET",url,true);
			xmlHttp.send(null);
		}
	}
	
	function stateChangedRecord(){ 
		if (xmlHttp.readyState==4){ 
			var combo=document.getElementById(fieldName);
			combo.options.length=0;
			var results=xmlHttp.responseXML.getElementsByTagName("tag")[0];
			var items=results.childNodes[0].nodeValue.split(",");
			//alert(items);
			//document.getElementById('txt').innerHTML=items;
			// document.getElementById("htext").value=items[0];
			var count=items.length;
			var i=0;
			var j=1;
			combo.options[0] = new Option('');
			while(i<count){
				var options=items[i];
				//    combo.options[i]=new Option(items[i]);
				var m = new Option(items[i+1],items[i]);
				combo.options[j] =m;
				i = i + 2;
				j = j + 1;
			}
		}
	}
	
	function getBuildingName(str,name) {
		var locationId		=	str;
		fieldName 			= 	name; 
		xmlHttp				=	GetXmlHttpObject();
		if (xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url			=	"ajaxAction.do?dispatch=getBuilding&locationId="+locationId;
			xmlHttp.onreadystatechange	=	stateChanged;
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
	
	function getFloorName(str,name) {
		var buildingId			=	str;
		fieldName 			= 	name; 
		xmlHttp				=	GetXmlHttpObject();
		if (xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url			=	"ajaxAction.do?dispatch=getFloor&buildingId="+buildingId;
			xmlHttp.onreadystatechange	=	stateChanged;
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
	
	function getNursingName(str,name) {
		var floorId			=	str;
		fieldName 			= 	name; 
		
		xmlHttp				=	GetXmlHttpObject();
		if (xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url			=	"ajaxAction.do?dispatch=getNursing&floorId="+floorId;
			xmlHttp.onreadystatechange	=	stateChangedv;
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
	
	function getSubPanelList(ccName) {
		fieldName 			= 	ccName;
		xmlHttp				=	GetXmlHttpObject();
		if (xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url        	=   "ajaxAction.do?dispatch=getSubPanel";
			xmlHttp.onreadystatechange	=	stateChangedSubPanel;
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

	function stateChangedSubPanel() { 
		if (xmlHttp.readyState == 4) { 
			var combo					=	document.getElementById(fieldName);
			combo.options.length		=	0;
			if(xmlHttp == null || xmlHttp.responseXML == null){
				jQuery.unblockUI();
			}
			var results					=	xmlHttp.responseXML.getElementsByTagName("tag")[0];
			if(results != null) {
				if(results.childNodes[0] != null) { 
					var items			=	results.childNodes[0].nodeValue.split("@");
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
	
	function getTemplateNameAccToTemplateType(str,name,episodeId,recordTemplate) {
		var tempType		=	str;
		fieldName 			= 	name;
		var epId			=	episodeId;	
		xmlHttp				=	GetXmlHttpObject();
		if (xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url			=	"ajaxAction.do?dispatch=getTemplateNameAccToTemplateType&templateType="+tempType+"&episodeID="+epId+"&recordTemplate="+recordTemplate;
			xmlHttp.onreadystatechange	=	stateChanged;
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
	
	function getTemplateNotes(str,name)	{
		var ep	=	str;
		fieldName		=	name;
		xmlHttp=GetXmlHttpObject();
		if (xmlHttp==null){
			alert ("Your browser does not support AJAX!");
			return;
		} 
		else{
			var url = "ajaxAction.do?dispatch=getTemplateNotes&episodeID="+ep;
			xmlHttp.onreadystatechange=stateChangedGeneric;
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
	function getDepartmentListfromGroup(ccName,deptId) {
		
		fieldName 			= 	ccName;
		var dept			=	deptId;
		xmlHttp				=	GetXmlHttpObject();
		if (xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url        	=   "ajaxAction.do?dispatch=getDepartmentListfromGroup&id="+dept;
			xmlHttp.onreadystatechange	=	stateChangedDocument;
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

	function stateChangedDocument() { 
		if (xmlHttp.readyState == 4) { 
			var combo					=	document.getElementById(fieldName);
			combo.options.length		=	0;
			var results					=	xmlHttp.responseXML.getElementsByTagName("tag")[0];
			if(results.childNodes[0] != null) { 
				var items			=	results.childNodes[0].nodeValue.split("~");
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
				//alert('Department Not Done For Doctor');
				jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Episode', 
			            message:  'Department Not Done For Doctor', 
			            timeout:   3000 
			        });
			}
			//jQuery.unblockUI();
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
	var valueAmout;
	var fieldLength;
	function getTaxPercentage(id,vatPrice,subTotal,value,length) {
	    //alert("getRos");
		fieldName  = vatPrice+length;
		fieldName1 = subTotal+length;
		fieldLength = length;
		valueAmout = value;
		xmlHttp=GetXmlHttpObject();
		if (xmlHttp==null)
		{
			alert ("Your browser does not support AJAX!");
			return;
		} 
		else
		{		
			var url = "ajaxAction.do?dispatch=getTaxPercentage&id="+id;
			xmlHttp.onreadystatechange=taxChanged;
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
	//Added By Dharani
	function getEmpTypeByDeptForHrEmployeeRoster(deptID,doctorfield)
	{ 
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
				var url        =   "hrAjaxAction.do?dispatch=getEmpTypeByDeptForHrEmployeeRoster&deptID="+deptID;
				xmlHttp.onreadystatechange=stateChangedForEmp;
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
	function getShiftByDeptForHrEmployeeRoster(deptID,doctorfield)
	{ 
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
				var url        =   "hrAjaxAction.do?dispatch=getShiftByDeptForHrEmployeeRoster&deptID="+deptID;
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
	function getEmpByShiftForHrEmployeeRoster(shiftID,deptID,doctorfield)
	{ 
			var deptID 		=	deptID;
			var shiftID 	=	shiftID;
			fieldName 		=	doctorfield;
			xmlHttp=GetXmlHttpObject();
		if (xmlHttp==null)
		{
			alert ("Your browser does not support AJAX!");
			return;
		} 
		else
			{
				var url        =   "hrAjaxAction.do?dispatch=getEmpByShiftForHrEmployeeRoster&deptID="+deptID+"&shiftID="+shiftID;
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
	function policyDisable(str,itn,name2){
		var matId=str;
		fieldName2 = name2;
		iteration=itn;
		var stId = document.getElementById('store'+itn).value;
		var tbl	=	document.getElementById('prTableLength').rows.length-1;
		if(tbl!=null){
			for(var i=1;i<=tbl;i++){
				if(i!=iteration){
				if(document.getElementById('matId'+i).value!=null && document.getElementById('matId'+i).value!=""){
						document.getElementById('store'+i).value=stId;
						getStoreCheck(document.getElementById('matId'+i).value,i,'matGrp'+i);	
					}
				}
			}
						
		}
	}
	
	function exportToExcelFun(val) {
		if(val=="DoctorWiseSummaryReport"){
			$j('#DoctorWiseSummaryReportTbl').table2excel({
				include: ".noExl",
				name: "Excel Document Name",
				filename:val.toUpperCase()
						+ "  From Date  "
						+ document.getElementById('fromDate').value
						+ "  To Date  "
						+ document.getElementById('toDate').value+ ".xls",
				fileext: ".xls",
				exclude_img: true,
				exclude_links: true,
				exclude_inputs: true
				
			});
		}
		if(val=="FastMovableItemReport"){
			$j('#fastMovableReportTbl').table2excel({
				include: ".noExl",
				name: "Excel Document Name",
				filename:val.toUpperCase()
						+ "  From Date  "
						+ document.getElementById('fromDate').value
						+ "  To Date  "
						+ document.getElementById('toDate').value+ ".xls",
				fileext: ".xls",
				exclude_img: true,
				exclude_links: true,
				exclude_inputs: true
				
			});
		}
		if(val=="IndentWiseSummaryReport"){
			$j('#IndentWiseSummaryReportTbl').table2excel({
				include: ".noExl",
				name: "Excel Document Name",
				filename:val.toUpperCase()
						+ "  From Date  "
						+ document.getElementById('fromDate').value
						+ "  To Date  "
						+ document.getElementById('toDate').value+ ".xls",
				fileext: ".xls",
				exclude_img: true,
				exclude_links: true,
				exclude_inputs: true
				
			});
		}	
		if(val=="TotalPharmacyissueitemforIpd"){
				$j('#TotalPharmacyissueitemforIpdReportTbl').table2excel({
					include: ".noExl",
					name: "Excel Document Name",
					filename: val +  str.toUpperCase()
							+ "  From Date  "
							+ document.getElementById('fromDate').value
							+ "  To Date  "
							+ document.getElementById('toDate').value+ ".xls",
					fileext: ".xls",
					exclude_img: true,
					exclude_links: true,
					exclude_inputs: true
					
				});
		}
		if(val=="GRNDisapprovalItemsReport"){
			$j('#GRNDisapprovalItemsReportTbl').table2excel({
				include: ".noExl",
				name: "Excel Document Name",
				filename:val.toUpperCase()
						+ "  From Date  "
						+ document.getElementById('fromDate').value
						+ "  To Date  "
						+ document.getElementById('toDate').value+ ".xls",
				fileext: ".xls",
				exclude_img: true,
				exclude_links: true,
				exclude_inputs: true
				
			});
	}
		 if(val=="PharmacySaleReportWithGST"){                      
				$j('#pharmacySaleReportWithGstTbl').table2excel({
					include: ".noExl",
					name: "Excel Document Name",
					filename: val +  str.toUpperCase()
							+ "  From Date  "
							+ document.getElementById('fromDate').value
							+ "  To Date  "
							+ document.getElementById('toDate').value+ ".xls",
					fileext: ".xls",
					exclude_img: true,
					exclude_links: true,
					exclude_inputs: true
					
				});
		}
		if(val=="GRNReportWithGst"){
				$j('#grnreportWithGstTbl').table2excel({
					include: ".noExl",
					name: "Excel Document Name",
					filename: val +  str.toUpperCase()
							+ "  From Date  "
							+ document.getElementById('fromDate').value
							+ "  To Date  "
							+ document.getElementById('toDate').value+ ".xls",
					fileext: ".xls",
					exclude_img: true,
					exclude_links: true,
					exclude_inputs: true
					
				});
		}
		if(val=="GRNSummaryReport"){
				$j('#grnSummaryReportTbl').table2excel({
					include: ".noExl",
					name: "Excel Document Name",
					filename: val +  str.toUpperCase()
							+ "  From Date  "
							+ document.getElementById('fromDate').value
							+ "  To Date  "
							+ document.getElementById('toDate').value+ ".xls",
					fileext: ".xls",
					exclude_img: true,
					exclude_links: true,
					exclude_inputs: true
					
				});
		}
		if(val=="GSTPharmacySummaryReport"){
				$j('#GSTPharmacySummaryReportTbl').table2excel({
					include: ".noExl",
					name: "Excel Document Name",
					filename: val +  str.toUpperCase()
							+ "  From Date  "
							+ document.getElementById('fromDate').value
							+ "  To Date  "
							+ document.getElementById('toDate').value+ ".xls",
					fileext: ".xls",
					exclude_img: true,
					exclude_links: true,
					exclude_inputs: true
					
				});
		}
		if(val=="IPPharmacyCancellationReport"){
				$j('#ipPharmacyCancellationTbl').table2excel({
					include: ".noExl",
					name: "Excel Document Name",
					filename: val +  str.toUpperCase()
							+ "  From Date  "
							+ document.getElementById('fromDate').value
							+ "  To Date  "
							+ document.getElementById('toDate').value+ ".xls",
					fileext: ".xls",
					exclude_img: true,
					exclude_links: true,
					exclude_inputs: true
					
				});
		}
		if(val=="ipdDispndDetailedReport"){
				$j('#ipdDispndDetailedReportTbl').table2excel({
					include: ".noExl",
					name: "Excel Document Name",
					filename: val +  str.toUpperCase()
							+ "  From Date  "
							+ document.getElementById('fromDate').value
							+ "  To Date  "
							+ document.getElementById('toDate').value+ ".xls",
					fileext: ".xls",
					exclude_img: true,
					exclude_links: true,
					exclude_inputs: true
					
				});
		}
		if(val=="ipdDrugsPending"){
				$j('#ipdDrugsPendingTbl').table2excel({
					include: ".noExl",
					name: "Excel Document Name",
					filename: val +  str.toUpperCase()
							+ "  From Date  "
							+ document.getElementById('fromDate').value
							+ "  To Date  "
							+ document.getElementById('toDate').value+ ".xls",
					fileext: ".xls",
					exclude_img: true,
					exclude_links: true,
					exclude_inputs: true
					
				});
		}
		if(val=="ipdPrescVsDisp"){
				$j('#ipdPrescVsDispTbl').table2excel({
					include: ".noExl",
					name: "Excel Document Name",
					filename: val +  str.toUpperCase()
							+ "  From Date  "
							+ document.getElementById('fromDate').value
							+ "  To Date  "
							+ document.getElementById('toDate').value+ ".xls",
					fileext: ".xls",
					exclude_img: true,
					exclude_links: true,
					exclude_inputs: true
					
				});
		}
		if(val=="ipdRetailReturnsDrugReport"){
				$j('#ipdRetailReturnsDrugReportTbl').table2excel({
					include: ".noExl",
					name: "Excel Document Name",
					filename: val +  str.toUpperCase()
							+ "  From Date  "
							+ document.getElementById('fromDate').value
							+ "  To Date  "
							+ document.getElementById('toDate').value+ ".xls",
					fileext: ".xls",
					exclude_img: true,
					exclude_links: true,
					exclude_inputs: true
					
				});
		}
		if(val=="MaterialExpiryReport"){
				$j('#materialexpiryreportTbl').table2excel({
					include: ".noExl",
					name: "Excel Document Name",
					filename: str.toUpperCase()
							+ "  From Date  "
							+ document.getElementById('fromDate').value
							+ "  To Date  "
							+ document.getElementById('toDate').value+ ".xls",
					fileext: ".xls",
					exclude_img: true,
					exclude_links: true,
					exclude_inputs: true
					
				});
		}
		if(val=="opdDispndDetailedReport"){
				$j('#opdDispndDetailedReportTbl').table2excel({
					include: ".noExl",
					name: "Excel Document Name",
					filename: val +  str.toUpperCase()
							+ "  From Date  "
							+ document.getElementById('fromDate').value
							+ "  To Date  "
							+ document.getElementById('toDate').value+ ".xls",
					fileext: ".xls",
					exclude_img: true,
					exclude_links: true,
					exclude_inputs: true
					
				});
		}
		if(val=="ipdDispndReport"){
				$j('#ipdDispndReportTbl').table2excel({
					include: ".noExl",
					name: "Excel Document Name",
					filename: val +  str.toUpperCase()
							+ "  From Date  "
							+ document.getElementById('fromDate').value
							+ "  To Date  "
							+ document.getElementById('toDate').value+ ".xls",
					fileext: ".xls",
					exclude_img: true,
					exclude_links: true,
					exclude_inputs: true
					
				});
		}
		if(val=="GeneralOrderSalesReport"){
				$j('#generalOrderSalesReportTbl').table2excel({
					include: ".noExl",
					name: "Excel Document Name",
					filename: val +  str.toUpperCase()
							+ "  From Date  "
							+ document.getElementById('fromDate').value
							+ "  To Date  "
							+ document.getElementById('toDate').value+ ".xls",
					fileext: ".xls",
					exclude_img: true,
					exclude_links: true,
					exclude_inputs: true
					
				});
		}
		if(val=="NonMovableStockReport"){
				$j('#NonMovableStockReportTbl').table2excel({
					include: ".noExl",
					name: "Excel Document Name",
					filename: val +  str.toUpperCase()
							+ "  From Date  "
							+ document.getElementById('fromDate').value
							+ "  To Date  "
							+ document.getElementById('toDate').value+ ".xls",
					fileext: ".xls",
					exclude_img: true,
					exclude_links: true,
					exclude_inputs: true
					
				});
		}
		if(val=="opdDispndReport"){
				$j('#opdDispndReportTbl').table2excel({
					include: ".noExl",
					name: "Excel Document Name",
					filename: val +  str.toUpperCase()
							+ "  From Date  "
							+ document.getElementById('fromDate').value
							+ "  To Date  "
							+ document.getElementById('toDate').value+ ".xls",
					fileext: ".xls",
					exclude_img: true,
					exclude_links: true,
					exclude_inputs: true
					
				});
		}
		if(val=="opdDiscountSalesReport"){
				$j('#opdDiscountSalesReportTbl').table2excel({
					include: ".noExl",
					name: "Excel Document Name",
					filename: val +  str.toUpperCase()
							+ "  From Date  "
							+ document.getElementById('fromDate').value
							+ "  To Date  "
							+ document.getElementById('toDate').value+ ".xls",
					fileext: ".xls",
					exclude_img: true,
					exclude_links: true,
					exclude_inputs: true
					
				});
		}
		if(val=="opdDrugsPending"){
				$j('#opdDrugsPendingTbl').table2excel({
					include: ".noExl",
					name: "Excel Document Name",
					filename: val +  str.toUpperCase()
							+ "  From Date  "
							+ document.getElementById('fromDate').value
							+ "  To Date  "
							+ document.getElementById('toDate').value+ ".xls",
					fileext: ".xls",
					exclude_img: true,
					exclude_links: true,
					exclude_inputs: true
					
				});
		}
		if(val=="opdPrescVsDisp"){
				$j('#opdPrescVsDispTbl').table2excel({
					include: ".noExl",
					name: "Excel Document Name",
					filename: val +  str.toUpperCase()
							+ "  From Date  "
							+ document.getElementById('fromDate').value
							+ "  To Date  "
							+ document.getElementById('toDate').value+ ".xls",
					fileext: ".xls",
					exclude_img: true,
					exclude_links: true,
					exclude_inputs: true
					
				});
		}
		if(val=="opdRetailReturnsBillReport"){
				$j('#opdRetailReturnsBillReportTbl').table2excel({
					include: ".noExl",
					name: "Excel Document Name",
					filename: val +  str.toUpperCase()
							+ "  From Date  "
							+ document.getElementById('fromDate').value
							+ "  To Date  "
							+ document.getElementById('toDate').value+ ".xls",
					fileext: ".xls",
					exclude_img: true,
					exclude_links: true,
					exclude_inputs: true
					
				});
				
		}
		if(val=="opdRetailReturnsDrugReport"){
				$j('#opdRetailReturnsDrugReportTbl').table2excel({
					include: ".noExl",
					name: "Excel Document Name",
					filename: val +  str.toUpperCase()
							+ "  From Date  "
							+ document.getElementById('fromDate').value
							+ "  To Date  "
							+ document.getElementById('toDate').value+ ".xls",
					fileext: ".xls",
					exclude_img: true,
					exclude_links: true,
					exclude_inputs: true
					
				});
				
		}
		if(val=="retailDiscountSalesReport"){
				$j('#retailDiscountSalesReportTbl').table2excel({
					include: ".noExl",
					name: "Excel Document Name",
					filename: val +  str.toUpperCase()
							+ "  From Date  "
							+ document.getElementById('fromDate').value
							+ "  To Date  "
							+ document.getElementById('toDate').value+ ".xls",
					fileext: ".xls",
					exclude_img: true,
					exclude_links: true,
					exclude_inputs: true
					
				});
				
		}
		if(val=="retailPrescriptionReport"){
				$j('#retailPrescriptionReportTbl').table2excel({
					include: ".noExl",
					name: "Excel Document Name",
					filename: val +  str.toUpperCase()
							+ "  From Date  "
							+ document.getElementById('fromDate').value
							+ "  To Date  "
							+ document.getElementById('toDate').value+ ".xls",
					fileext: ".xls",
					exclude_img: true,
					exclude_links: true,
					exclude_inputs: true
					
				});
				
		}
		if(val=="ItemWiseGoodsIssueReport"){
			$j('#itemWiseGoodsIssueReportTbl').table2excel({
				include: ".noExl",
				name: "Excel Document Name",
				filename:val.toUpperCase()
						+ "  From Date  "
						+ document.getElementById('fromDate').value
						+ "  To Date  "
						+ document.getElementById('toDate').value+ ".xls",
				fileext: ".xls",
				exclude_img: true,
				exclude_links: true,
				exclude_inputs: true
				
			});
	    }
		if(val=="ItemWiseReturnReport"){
			$j('#itemWiseReturnReportTbl').table2excel({
				include: ".noExl",
				name: "Excel Document Name",
				filename:val.toUpperCase()
						+ "  From Date  "
						+ document.getElementById('fromDate').value
						+ "  To Date  "
						+ document.getElementById('toDate').value+ ".xls",
				fileext: ".xls",
				exclude_img: true,
				exclude_links: true,
				exclude_inputs: true
				
			});
	   }
		if(val=="retailSalesReport"){
				$j('#retailSalesReportTbl').table2excel({
					include: ".noExl",
					name: "Excel Document Name",
					filename: val +  str.toUpperCase()
							+ "  From Date  "
							+ document.getElementById('fromDate').value
							+ "  To Date  "
							+ document.getElementById('toDate').value+ ".xls",
					fileext: ".xls",
					exclude_img: true,
					exclude_links: true,
					exclude_inputs: true
					
				});
				
		}
		if(val=="StockLedgerReport"){
				$j('#stockLedgerReportTbl').table2excel({
					include: ".noExl",
					name: "Excel Document Name",
					filename: val +  str.toUpperCase()
							+ "  From Date  "
							+ document.getElementById('fromDate').value
							+ "  To Date  "
							+ document.getElementById('toDate').value+ ".xls",
					fileext: ".xls",
					exclude_img: true,
					exclude_links: true,
					exclude_inputs: true
					
				});
				
		}
		
		if(val=="GrnReturnReport"){
			$j('#grnReturnReportTbl').table2excel({
				include: ".noExl",
				name: "Excel Document Name",
				filename: val +  str.toUpperCase()
						+ "  From Date  "
						+ document.getElementById('fromDate').value
						+ "  To Date  "
						+ document.getElementById('toDate').value+ ".xls",
				fileext: ".xls",
				exclude_img: true,
				exclude_links: true,
				exclude_inputs: true
				
			});
			
	     }
		if(val=="IPPharmacyBillingReport"){
			var str =  "IP Pharmacy Billing Report";
			$j('#IPPharmacyBillingReport').table2excel({
				include: ".noExl",
				name: "Excel Document Name",
				filename:   str.toUpperCase()
						+ "  From Date  "
						+ document.getElementById('fromDate').value
						+ "  To Date  "
						+ document.getElementById('toDate').value+ ".xls",
				fileext: ".xls",
				exclude_img: true,
				exclude_links: true,
				exclude_inputs: true
				
			});
			
	    }
		if(val=="PharmacySaleReport"){
			$j('#pharmacySaleReportTbl').table2excel({
				include: ".noExl",
				name: "Excel Document Name",
				filename: val +  str.toUpperCase()
						+ "  From Date  "
						+ document.getElementById('fromDate').value
						+ "  To Date  "
						+ document.getElementById('toDate').value+ ".xls",
				fileext: ".xls",
				exclude_img: true,
				exclude_links: true,
				exclude_inputs: true
				
			});
		}
	}
		
	/////moved the code fron pharmacy.jsp
	function DoctorWiseSummaryReport(){
		str = 'Doctor Wise Summary Report';
		$("#pdf").live('click',function()
		{
			generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#DoctorWiseSummaryReportTbl','<%=userName%>');
		});
			$("#DoctorWiseSummaryReportTbl").dataTable( {
				"oTableTools": {
					"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
					"aButtons": [
										{
											"sExtends": "xls",
											"sTitle": str+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
											"bShowAll": false
										}
									]
								},
				"sDom": 'W <"clear">lfrtip',
				"bJQueryUI": true,
				"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
				"sPaginationType": "full_numbers",
				"aoColumns": [	
					                { "sName": "Doctor" },
									{ "sName": "Amount" }
									
				            ],
							"fnFooterCallback": function ( nRow, aaData, iStart, iEnd, aiDisplay ) {
					var row	=	aiDisplay.toString().split(",");
					var totalAmount = 0;
					if(row.length>=1 && aiDisplay.toString()!=""){
						for ( var i=0 ; i<row.length; i++ )
						{	
							totalAmount += aaData[row[i]][1]*1;
						}
						
						document.getElementById("totalAmou").innerHTML=totalAmount.toFixed(2);
					}else{
						document.getElementById("totalAmou").innerHTML=0;
					}	
				  }	

			});
	}
	/////moved the code fron pharmacy.jsp
	function productInOutwardReport(){
		str = 'Product Inward Outward Report';
		$("#pdf").live('click',function()
		{
			generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#productInwardOutwardReportTbl','<%=userName%>');
		});
			$("#productInwardOutwardReportTbl").dataTable( {
				"oTableTools": {
					"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
					"aButtons": [
										{
											"sExtends": "xls",
											"sTitle": str+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
											"bShowAll": false
										}
									]
								},
				"sDom": 'W T<"clear">lfrtip',
				"bJQueryUI": true,
				"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
				"sPaginationType": "full_numbers",
				"aoColumns": [	
								{ "sName": "sno" },
								{ "sName": "Material Name" },
				              	{ "sName": "Transaction No" },
				              	{ "sName": "Date" },
				              	{ "sName": "Invoice/Patient Name" },
				              	{ "sName": "Vendor/Store" },
				              	{ "sName": "Quantity" },
				              	{ "sName": "Cost Price" },
				              	{ "sName": "Amount" },
								{ "sName": "MRP" }
								
							]
			});
	 }	
	function PharmacySaleReport(){
		str = 'Pharmacy Sale Report';
			$("#pdf").live('click',function()
		{
			generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#pharmacySaleReportTbl','<%=userName%>');
		});
			
			$("#pharmacySaleReportTbl").dataTable( {
				"oTableTools": {
					"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
					"aButtons": [
										{
											"sExtends": "xls",
											"sTitle": "Pharmacy Sale Report"+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
											"bShowAll": false
										}
									]
								},
				"sDom": 'W T<"clear">lfrtip',
				"bJQueryUI": true,
				"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
				"sPaginationType": "full_numbers",
				"aoColumns": [	{ "sName": "SNo" },
								{ "sName": "patient_id" },
								{ "sName": "patient_name" },
								{ "sName": "practitioner" },
								{ "sName": "department" },
								{ "sName": "material_desc" },
								{ "sName": "quantity" },
								{ "sName": "total_amount" },
								{ "sName": "generic_name" },
								{ "sName": "batch_no" },
								{ "sName": "nursing_station" },
								{ "sName": "floor" },
								{ "sName": "date" },
								{ "sName": "generated_by" }
							 ],
								"fnFooterCallback" : function(nRow, aaData, iStart,iEnd, aiDisplay) {
									var row = aiDisplay.toString().split(",");
									var totSaleAmt	 = 0;
									var totQuantity  = 0;
									if (row.length >= 1 && aiDisplay.toString() != "") {
										for ( var i = 0; i < row.length; i++) {
											totQuantity  += aaData[row[i]][6] * 1;
											totSaleAmt   += aaData[row[i]][7] * 1;
										}
										document.getElementById("totQuantity").innerHTML = totQuantity;
										document.getElementById("totSaleAmt").innerHTML  = totSaleAmt.toFixed(2);
									}
								}
			});
							 
		}
	function GSTPharmacySummaryReportFun(){
		str = 'GST Pharmacy Summary Report ';
		$("#pdf").live('click',function()
		{
			generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#GSTPharmacySummaryReportTbl','<%=userName%>');
		});
			$("#GSTPharmacySummaryReportTbl").dataTable( {
				"oTableTools": {
					"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
					"aButtons": [
										{
											"sExtends": "xls",
											"sTitle": str+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
											"bShowAll": false
										}
									]
								},
				"sDom": 'W T<"clear">lfrtip',
				"bJQueryUI": true,
				"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
				"sPaginationType": "full_numbers",
				"aoColumns": [	{ "sName": "sNo" },
								{ "sName": "billDate" },
								{ "sName": "billNo" },
								{ "sName": "pat_id" },
								{ "sName": "episode_id" },
								{ "sName": "pat_name" },
								{ "sName": "payer" },
								{ "sName": "HSN_Code" },
				              	{ "sName": "mat_id" },
				              	{ "sName": "mat_desc" },
				              	{ "sName": "form_of_dosage" },
				              	{ "sName": "Store" },
				              	{ "sName": "tot_Qty" },
				              	{ "sName": "tot_val" },
				              	{ "sName": "tax_val" },
				              	{ "sName": "cgst_per" },
				              	{ "sName": "cgst_amt" },
				              	{ "sName": "sgst_per" },
				              	{ "sName": "sgst_amt" },
				              	{ "sName": "igst_per" },
				              	{ "sName": "igst_amt" }
				            ],
					"fnFooterCallback" : function(nRow, aaData, iStart,iEnd, aiDisplay) {
						var row = aiDisplay.toString().split(",");
						var totAmnt = 0;
						var taxAmnt = 0;
						var cgAmnt = 0;
						var sgAmnt = 0;
						var igAmnt = 0;
						var qty = 0;
						if (row.length >= 1 && aiDisplay.toString() != "") {
							for ( var i = 0; i < row.length; i++) {
								qty += aaData[row[i]][11] * 1;
								totAmnt += aaData[row[i]][19] * 1;
								taxAmnt += aaData[row[i]][12] * 1;
								cgAmnt += aaData[row[i]][14] * 1;
								sgAmnt += aaData[row[i]][16] * 1;
								igAmnt += aaData[row[i]][18] * 1;
								
							}
							document.getElementById("totQty").innerHTML = qty.toFixed(2);
							document.getElementById("totAmnt").innerHTML = totAmnt.toFixed(2);
							document.getElementById("taxAmnt").innerHTML = taxAmnt.toFixed(2);
							document.getElementById("cgAmnt").innerHTML = cgAmnt.toFixed(2);
							document.getElementById("sgAmnt").innerHTML = sgAmnt.toFixed(2);
							document.getElementById("igAmnt").innerHTML = igAmnt.toFixed(2);
						}
					}
			});
	}
	function itemWiseReturnReport(){
		str = 'Item Wise Return Report';
			$("#pdf").live('click',function()
		{
			generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#itemWiseReturnReportTbl','<%=userName%>');
		});
			$("#itemWiseReturnReportTbl").dataTable( {
				"oTableTools": {
					"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
					"aButtons": [
										{
											"sExtends": "xls",
											"sTitle": str+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
											"bShowAll": false
										}
									]
								},
				"sDom": 'W T<"clear">lfrtip',
				"bJQueryUI": true,
				"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
				"sPaginationType": "full_numbers",
				"aoColumns": [	{ "sName": "sno" },
								{ "sName": "returned_id" },
								{ "sName": "store_name" },
								{ "sName": "vendor_name" },
								{ "sName": "material_service_sp_id"},
								{ "sName": "material_service_name" },
								{ "sName": "return_quantity" },
								{ "sName": "return_amount" },
								{ "sName": "reason_for_return" },
								{ "sName": "generated_by" },
								{ "sName": "generated_time" }
							],
						"fnFooterCallback" : function(nRow, aaData, iStart,iEnd, aiDisplay) {
							var row = aiDisplay.toString().split(",");
							var totalAmount = 0;
							if (row.length >= 1 && aiDisplay.toString() != "") {
								for ( var i = 0; i < row.length; i++) {
									totalAmount += aaData[row[i]][7] * 1;
								}
								document.getElementById("totAmountForitem").innerHTML = totalAmount.toFixed(2);
								
							}
						}
			});
		}
	function TotalPharmacyissueitemforIpdReport(){
		str = 'Total Pharmacy & Consumable Issue item for Ipd Report';
		$("#pdf").live('click',function(){
			generatePDF(false,str+' ','Name : '+ document.getElementById('patientName').value ,'#TotalPharmacyissueitemforIpdReportTbl','<%=userName%>');
		});
		$("#TotalPharmacyissueitemforIpdReportTbl").dataTable( {
			"oTableTools": {
				"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
				"aButtons": [
									{
										"sExtends": "xls",
										"sTitle": str+"  Name  :"+document.getElementById('patientName').value,
										"bShowAll": false
									}
								]
							},
			"sDom": 'W T<"clear">lfrtip',
			"bJQueryUI": true,
			"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
			"sPaginationType": "full_numbers",
			"aoColumns": [	{ "sName": "SNo" },
			                { "sName": "patient_name" },
							{ "sName": "patient_id" },
							{ "sName": "episode_id" },
							{ "sName": "payer_name" },
							{ "sName": "status" },
							{ "sName": "admiting Doctor" },
							{ "sName": "medicine_consume" },
							{ "sName": "issue_date" },
							{ "sName": "batch_no" },
							{ "sName": "consume_type" },
							{ "sName": "exp_date" },
							{ "sName": "quantity" },
							{ "sName": "price" },
							{ "sName": "net_price" },
							{ "sName": "hsn_code" },
							{ "sName": "cgst_amt" },
							{ "sName": "cgst_percentage" },
							{ "sName": "sgst_amt" },
							{ "sName": "sgst_percentage" },
							{ "sName": "igst_amt" },
							{ "sName": "igst_percentage" }
						 ],
	 "fnFooterCallback": function ( nRow, aaData, iStart, iEnd, aiDisplay ) {
				      var row	= aiDisplay.toString().split(",");
				      var netAmt = 0.00;
			
				if(row.length>=1 && aiDisplay.toString()!=""){
					for ( var i=0 ; i<row.length; i++ )
					{
						netAmt += (aaData[row[i]][14])*1;
					
					}
					document.getElementById("netAmt").innerHTML = netAmt.toFixed(2);
					
				}
	}
		});
 }	
	function opdDispndReport(){
	str = 'Opd Dispensed Report';
		$("#pdf").live('click',function()
	{
		generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#opdDispndReportTbl','<%=userName%>');
	});
		$("#opdDispndReportTbl").dataTable( {
			"oTableTools": {
				"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
				"aButtons": [
									{
										"sExtends": "xls",
										"sTitle": "Adjusted Deposit Report"+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
										"bShowAll": false
									}
								]
							},
			"sDom": 'W T<"clear">lfrtip',
			"bJQueryUI": true,
			"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
			"sPaginationType": "full_numbers",
			"aoColumns": [	{ "sName": "SNo" },
							{ "sName": "patient_id" },
							{ "sName": "patient_name" },
							{ "sName": "practitioner" },
							{ "sName": "dept" },
							{ "sName": "Date" },
							{ "sName": "tot_amount" }
						 ],
						 
			 "fnFooterCallback": function ( nRow, aaData, iStart, iEnd, aiDisplay ) {
					var row	=	aiDisplay.toString().split(",");
					var TotalMarks = 0;
					if(row.length>=1 && aiDisplay.toString()!=""){
						for ( var i=0 ; i<iEnd; i++ )
						{	
							TotalMarks += aaData[row[i]][6]*1;
						}
						document.getElementById("dailyTot1").innerHTML=TotalMarks.toFixed(2);
					}	
				  }					
		});
	}
	function ipdDispndReport(){
	str = 'IPD DISPENSED REPORT';
	$("#pdf").live('click',function()
	{
		generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#ipdDispndReportTbl','<%=userName%>');
	});
		$("#ipdDispndReportTbl").dataTable( {
			"oTableTools": {
				"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
				"aButtons": [
									{
										"sExtends": "xls",
										"sTitle": str+" From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
										"bShowAll": false
									}
								]
							},
			"sDom": 'W T<"clear">lfrtip',
			"bJQueryUI": true,
			"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
			"sPaginationType": "full_numbers",
			"aoColumns": [	{ "sName": "SNo" },
							{ "sName": "patient_id" },
							{ "sName": "patient_name" },
							{ "sName": "Nursing_stat" },
							{ "sName": "floor" },
							{ "sName": "practitioner" },
							{ "sName": "dept"},
							{ "sName": "date"},
							{ "sName": "totAmnt"}
						 ],
			 "fnFooterCallback": function ( nRow, aaData, iStart, iEnd, aiDisplay ) {
					var row	=	aiDisplay.toString().split(",");
					var TotalMarks = 0;
					if(row.length>=1 && aiDisplay.toString()!=""){
						for ( var i=0 ; i<row.length; i++ )
						{	
							TotalMarks += aaData[row[i]][8]*1;
						}
						document.getElementById("dailyTot2").innerHTML=TotalMarks.toFixed(2);
					}	
				  }					
		});
	}
	function opdDispndDetailedReport(){
	str = 'opd Dispenced Detailed Report';
		$("#pdf").live('click',function()
	{
		generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#opdDispndDetailedReportTbl','<%=userName%>');
	});
		$("#opdDispndDetailedReportTbl").dataTable( {
			"oTableTools": {
				"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
				"aButtons": [
									{
										"sExtends": "xls",
										"sTitle": str+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
										"bShowAll": false
									}
								]
							},
			"sDom": 'W T<"clear">lfrtip',
			"bJQueryUI": true,
			"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
			"sPaginationType": "full_numbers",
			"aoColumns": [	{ "sName": "SNo" },
							{ "sName": "patient_id" },
							{ "sName": "patient_name" },
							{ "sName": "presBy" },
							{ "sName": "dept" },
							{ "sName": "matNo"},
							{ "sName": "genericName" },
							{ "sName": "batch" },
							{ "sName": "amount"},
							{ "sName": "billNo"},
							{ "sName": "date"},
							{ "sName": "user"}
					],
			"fnFooterCallback": function ( nRow, aaData, iStart, iEnd, aiDisplay ) {
					var row	=	aiDisplay.toString().split(",");
					var totAmt = 0;
					if(row.length>=1 && aiDisplay.toString()!=""){
						for ( var i=0 ; i<row.length; i++ )
						{	
							totAmt += aaData[row[i]][8]*1;
						}
						document.getElementById("totAmtop").innerHTML=totAmt.toFixed(2);
					}	
				  }		 
				 		
		});
	}
	function ipdDispndDetailedReport(){
	str = 'IPD Dispenced Details Report';
		$("#pdf").live('click',function()
	{
		generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value +'  store : '+ storePDF,'#ipdDispndDetailedReportTbl','<%=userName%>');
	});
		$("#ipdDispndDetailedReportTbl").dataTable( {
			"oTableTools": {
				"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
				"aButtons": [
									{
										"sExtends": "xls",
										"sTitle": str+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
										"bShowAll": false
									}
								]
							},
			"sDom": 'W T<"clear">lfrtip',
			"bJQueryUI": true,
			"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
			"sPaginationType": "full_numbers",
			"aoColumns": [	{ "sName": "Sno" },
							{ "sName": "Patient ID" },
							{ "sName": "Patient Name" },
							{ "sName": "Practitioner" },
							{ "sName": "Department" },
							{ "sName": "Material Description" },
							{ "sName": "Quantity" },
							{ "sName": "Total Amount" },
							{ "sName": "Generic Name" },
							{ "sName": "Batch No" },
							{ "sName": "Nursing Station" },
							{ "sName": "Floor No" },
							{ "sName": "Date" },
							{ "sName": "Username" }
						],
			"fnFooterCallback": function ( nRow, aaData, iStart, iEnd, aiDisplay ) {
					var row	=	aiDisplay.toString().split(",");
					var TotalMarks = 0;
					if(row.length>=1 && aiDisplay.toString()!=""){
						for ( var i=0 ; i<row.length; i++ )
						{	
							TotalMarks += aaData[row[i]][7]*1;
						}
						document.getElementById("dailyTot3").innerHTML=TotalMarks.toFixed(2);
					}	
				  }							 
		});
	}
	function opdPrescVsDisp(){
	str = 'Opd Prescription Vs Dispenced Report';
		$("#pdf").live('click',function()
	{
		generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#opdPrescVsDispTbl','<%=userName%>');
	});
		$("#opdPrescVsDispTbl").dataTable( {
			"oTableTools": {
				"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
				"aButtons": [
									{
										"sExtends": "xls",
										"sTitle": str+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
										"bShowAll": false
									}
								]
							},
			"sDom": 'W T<"clear">lfrtip',
			"bJQueryUI": true,
			"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
			"sPaginationType": "full_numbers",
			"aoColumns": [	{ "sName": "SNo" },
							{ "sName": "patient_id" },
							{ "sName": "patient_name" },
							{ "sName": "practitioner" },
							{ "sName": "dept" },
							{ "sName": "pres_drug"},
							{ "sName": "pres_qty" },
							{ "sName": "pres_date" },
							{ "sName": "disp_drug"},
							{ "sName": "disp_qty"},
							{ "sName": "batch" },
							{ "sName": "exp_date"},
							{ "sName": "disp_date" },
							{ "sName": "pend_qty" },
							{ "sName": "tot_amnt" }
						 ],
						"fnFooterCallback": function ( nRow, aaData, iStart, iEnd, aiDisplay ) {
							var row	=	aiDisplay.toString().split(",");
							var TotalopdPrescVsDisp = 0;
							if(row.length>=1 && aiDisplay.toString()!=""){
								for ( var i=0 ; i<row.length; i++ ){	
									TotalopdPrescVsDisp += aaData[row[i]][14]*1;
								}
								document.getElementById("TotalopdPrescVsDis").innerHTML=TotalopdPrescVsDisp.toFixed(2);
							}	
						}				
		});
	}
	function ipdPrescVsDisp(){
	str = 'Opd Prescription VS Dispenced Report';
		$("#pdf").live('click',function()
	{
		generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#ipdPrescVsDispTbl','<%=userName%>');
	});
		$("#ipdPrescVsDispTbl").dataTable( {
			"oTableTools": {
				"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
				"aButtons": [
									{
										"sExtends": "xls",
										"sTitle": str+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
										"bShowAll": false
									}
								]
							},
			"sDom": 'W T<"clear">lfrtip',
			"bJQueryUI": true,
			"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
			"sPaginationType": "full_numbers",
			"aoColumns": [	{ "sName": "SNo" },
							{ "sName": "patient_id" },
							{ "sName": "patient_name" },
							{ "sName": "Nursing_st" },
							{ "sName": "floor" },
							{ "sName": "practitioner" },
							{ "sName": "dept" },
							{ "sName": "pres_drug"},
							{ "sName": "pres_qty" },
							{ "sName": "pres_date" },
							{ "sName": "disp_drug"},
							{ "sName": "disp_qty"},
							{ "sName": "disp_date" },
							{ "sName": "pend_qty" },
							{ "sName": "batch" },
							{ "sName": "exp_date"},
							{ "sName": "tot_amnt" },
							{ "sName": "tot_amnt" }
						 ],					 
			 "fnFooterCallback": function ( nRow, aaData, iStart, iEnd, aiDisplay ) {
					var row	=	aiDisplay.toString().split(",");
					var TotalMarks = 0;
					if(row.length>=1 && aiDisplay.toString()!=""){
						for ( var i=0 ; i<row.length; i++ )
						{	
							TotalMarks += aaData[row[i]][16]*1;
						}
						document.getElementById("dailyTot4").innerHTML=TotalMarks.toFixed(2);
					}	
				  }
		});
	}
	function opdDrugsPending(){
	str = 'Opd Drugs Pending Report';
		$("#pdf").live('click',function()
	{
		generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#opdDrugsPendingTbl','<%=userName%>');
	});
		$("#opdDrugsPendingTbl").dataTable( {
			"oTableTools": {
				"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
				"aButtons": [
									{
										"sExtends": "xls",
										"sTitle": str+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
										"bShowAll": false
									}
								]
							},
			"sDom": 'W T<"clear">lfrtip',
			"bJQueryUI": true,
			"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
			"sPaginationType": "full_numbers",
			"aoColumns": [	{ "sName": "SNo" },
							{ "sName": "patient_id" },
							{ "sName": "patient_name" },
							{ "sName": "practitioner" },
							{ "sName": "dept" },
							{ "sName": "pres_drug"},
							{ "sName": "pres_qty" },
							{ "sName": "pres_date" }
						 ],					 
						"fnFooterCallback": function ( nRow, aaData, iStart, iEnd, aiDisplay ) {
							var row	=	aiDisplay.toString().split(",");
							
							var TotalAmount = 0;
							if(row.length>=1 && aiDisplay.toString()!=""){
								for ( var i=0 ; i<row.length; i++ )
								{	
									TotalAmount += aaData[row[i]][6]*1;
								}
								document.getElementById("totAmt").innerHTML=TotalAmount.toFixed(2);
							}	
						}  						 
		});
	}
	function ipdDrugsPending(){
	str = 'Ipd Drugs Pending Report';
		$("#pdf").live('click',function()
	{
		generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#ipdDrugsPendingTbl','<%=userName%>');
	});
		$("#ipdDrugsPendingTbl").dataTable( {
			"oTableTools": {
				"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
				"aButtons": [
									{
										"sExtends": "xls",
										"sTitle": str+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
										"bShowAll": false
									}
								]
							},
			"sDom": 'W T<"clear">lfrtip',
			"bJQueryUI": true,
			"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
			"sPaginationType": "full_numbers",
			"aoColumns": [	{ "sName": "SNo" },
							{ "sName": "patient_id" },
							{ "sName": "patient_name" },
							{ "sName": "Nursing_st" },
							{ "sName": "floor" },
							{ "sName": "practitioner" },
							{ "sName": "dept" },
							{ "sName": "pres_drug"},
							{ "sName": "pres_qty" },
							{ "sName": "pres_date" }
						 ]						 
		});
	}
	function opdDiscountSalesReport(){
	str = 'Opd Discount Sales Report';
	$("#pdf").live('click',function()
	{
		generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#opdDiscountSalesReportTbl','<%=userName%>');
	});
		$("#opdDiscountSalesReportTbl").dataTable( {
			"oTableTools": {
				"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
				"aButtons": [
									{
										"sExtends": "xls",
										"sTitle": str+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
										"bShowAll": false
									}
								]
							},
			"sDom": 'W T<"clear">lfrtip',
			"bJQueryUI": true,
			"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
			"sPaginationType": "full_numbers",
			"aoColumns": [	{ "sName": "SNo" },
							{ "sName": "patient_id" },
							{ "sName": "patient_name" },
							{ "sName": "practitioner" },
							{ "sName": "dept" },
							{ "sName": "bill_no"},
							{ "sName": "tot_amount" },
							{ "sName": "disc_amount" },
							{ "sName": "reason" },
							{ "sName": "date" },
							{ "sName": "user_name" }
						 ],					 
						"fnFooterCallback": function ( nRow, aaData, iStart, iEnd, aiDisplay ) {
							var row	=	aiDisplay.toString().split(",");
							var totalDisAmount = 0;
							var TotalAmount = 0;
							if(row.length>=1 && aiDisplay.toString()!=""){
								for ( var i=0 ; i<row.length; i++ )
								{	
									TotalAmount += aaData[row[i]][6]*1;
									totalDisAmount += aaData[row[i]][7]*1;
								}
								document.getElementById("totAmt").innerHTML=TotalAmount.toFixed(2);
								document.getElementById("totDisAmt").innerHTML=totalDisAmount.toFixed(2);
							}	
						}  
		});
	}
	//retail discount Sales Report
	function retailDiscountSalesReport(){
	str = 'Retail Discount Sales Report';
	$("#pdf").live('click',function()
	{
		generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#retailDiscountSalesReportTbl','<%=userName%>');
	});
		$("#retailDiscountSalesReportTbl").dataTable( {
			"oTableTools": {
				"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
				"aButtons": [
									{
										"sExtends": "xls",
										"sTitle": str+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
										"bShowAll": false
									}
								]
							},
			"sDom": 'W T<"clear">lfrtip',
			"bJQueryUI": true,
			"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
			"sPaginationType": "full_numbers",
			"aoColumns": [	{ "sName": "SNo" },
							{ "sName": "patient_id" },
							{ "sName": "patient_name" },
							{ "sName": "bill_no"},
							{ "sName": "tot_amount" },
							{ "sName": "disc_amount" },
							{ "sName": "reason" },
							{ "sName": "date" },
							{ "sName": "user_name" }
						 ],
						 
						"fnFooterCallback": function ( nRow, aaData, iStart, iEnd, aiDisplay ) {
							var row	=	aiDisplay.toString().split(",");
							var TotalAmount 	= 	0;
							var	TotalDisAmount	=	0;
							if(row.length>=1 && aiDisplay.toString()!=""){
								for ( var i=0 ; i<row.length; i++ )
								{	
									TotalAmount += aaData[row[i]][4]*1;
									TotalDisAmount += aaData[row[i]][5]*1;
								}
								document.getElementById("totAmt1").innerHTML=TotalAmount.toFixed(2);
								document.getElementById("totDisAmt1").innerHTML=TotalDisAmount.toFixed(2);
							}	
						} 						 
		});
	}
	//retail Sales Report
	function retailSalesReport(){
	str = 'Retail Sales Report';
	$("#pdf").live('click',function()
	{
		generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#retailSalesReportTbl','<%=userName%>');
	});
		$("#retailSalesReportTbl").dataTable( {
			"oTableTools": {
				"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
				"aButtons": [
									{
										"sExtends": "xls",
										"sTitle": str+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
										"bShowAll": false
									}
								]
							},
			"sDom": 'W T<"clear">lfrtip',
			"bJQueryUI": true,
			"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
			"sPaginationType": "full_numbers",
			"aoColumns": [	{ "sName": "SNo" },
							{ "sName": "patient_id" },
							{ "sName": "patient_name" },
							{ "sName": "practitioner" },
							{ "sName": "mobile" },
							{ "sName": "bill_no"},
							{ "sName": "tot_amount" },
							{ "sName": "payment_mode" },
							{ "sName": "Generated_by" },
							{ "sName": "date" }
						],
						"fnFooterCallback": function ( nRow, aaData, iStart, iEnd, aiDisplay ) {
							var row	=	aiDisplay.toString().split(",");
							var TotalAmount = 0;
							if(row.length>=1 && aiDisplay.toString()!=""){
								for ( var i=0 ; i<row.length; i++ )
								{	
									TotalAmount += aaData[row[i]][6]*1;
								}
								document.getElementById("retailTot").innerHTML=TotalAmount.toFixed(2);
							}	
						}						 
		});
	}
	function retailPrescriptionReport(){
	str = 'Retail Prescription Report';
	$("#pdf").live('click',function()
	{
		generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#retailPrescriptionReportTbl','<%=userName%>');
	});
		$("#retailPrescriptionReportTbl").dataTable( {
			"oTableTools": {
				"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
				"aButtons": [
									{
										"sExtends": "xls",
										"sTitle": str+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
										"bShowAll": false
									}
								]
							},
			"sDom": 'W T<"clear">lfrtip',
			"bJQueryUI": true,
			"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
			"sPaginationType": "full_numbers",
			"aoColumns": [	{ "sName": "SNo" },
							{ "sName": "patient_id" },
							{ "sName": "patient_name" },
							{ "sName": "mobile" },
							{ "sName": "practitioner" },
							{ "sName": "material Desc" },
							{ "sName": "Generic Name"},
							{ "sName": "Quant" },
							{ "sName": "Batch No" },
							{ "sName": "bill_no"},
							{ "sName": "tot_amount" },
							{ "sName": "date" }
						],
						"fnFooterCallback": function ( nRow, aaData, iStart, iEnd, aiDisplay ) {
							var row	=	aiDisplay.toString().split(",");
							var TotalAmount = 0;
							if(row.length>=1 && aiDisplay.toString()!=""){
								for ( var i=0 ; i<row.length; i++ )
								{	
									TotalAmount += aaData[row[i]][10]*1;
								}
								document.getElementById("retailTot1").innerHTML=TotalAmount.toFixed(2);
							}	
						}						 
		});
	}
	function opdRetailReturnsBillReport(){
	str = 'Opd Retail Returns Bill Report';
	$("#pdf").live('click',function()
	{
		generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#opdRetailReturnsBillReportTbl','<%=userName%>');
	});
		$("#opdRetailReturnsBillReportTbl").dataTable( {
			"oTableTools": {
				"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
				"aButtons": [
									{
										"sExtends": "xls",
										"sTitle": str+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
										"bShowAll": false
									}
								]
							},
			"sDom": 'W T<"clear">lfrtip',
			"bJQueryUI": true,
			"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
			"sPaginationType": "full_numbers",
			"aoColumns": [	{ "sName": "SNo" },
							{ "sName": "patient_id" },
							{ "sName": "patient_name" },
							{ "sName": "Bill No" },
							{ "sName": "Total Amount" },
							{ "sName": "Date" },
							{ "sName": "User Name"}
						],
						"fnFooterCallback": function ( nRow, aaData, iStart, iEnd, aiDisplay ) {
							var row	=	aiDisplay.toString().split(",");
							var TotalAmount = 0;
							if(row.length>=1 && aiDisplay.toString()!=""){
								for ( var i=0 ; i<row.length; i++ )
								{	
									TotalAmount += aaData[row[i]][4]*1;
								}
								document.getElementById("opdReturnTot").innerHTML=TotalAmount.toFixed(2);
							}	
						}						 
		});
	}
	function opdRetailReturnsDrugReport(){
	str = 'Opd Retail Returns Drug Report';
	$("#pdf").live('click',function()
	{
		generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#opdRetailReturnsDrugReportTbl','<%=userName%>');
	});
		$("#opdRetailReturnsDrugReportTbl").dataTable( {
			"oTableTools": {
				"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
				"aButtons": [
									{
										"sExtends": "xls",
										"sTitle": str+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
										"bShowAll": false
									}
								]
							},
			"sDom": 'W T<"clear">lfrtip',
			"bJQueryUI": true,
			"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
			"sPaginationType": "full_numbers",
			"aoColumns": [	{ "sName": "SNo" },
							{ "sName": "patient_id" },
							{ "sName": "patient_name" },
							{ "sName": "Bill No" },
							{ "sName": "Total Amount" },
							{ "sName": "Reason" },
							{ "sName": "Date" },
							{ "sName": "User Name"}
						],
						"fnFooterCallback": function ( nRow, aaData, iStart, iEnd, aiDisplay ) {
							var row	=	aiDisplay.toString().split(",");
							var TotalAmount = 0;
							if(row.length>=1 && aiDisplay.toString()!=""){
								for ( var i=0 ; i<row.length; i++ )
								{	
									TotalAmount += aaData[row[i]][4]*1;
								}
								document.getElementById("opdReturnTot1").innerHTML=TotalAmount.toFixed(2);
							}	
						}		 
		});
	}
	function ipdRetailReturnsDrugReport(){
	str = 'Ipd Returns Drug Report';
	$("#pdf").live('click',function()
	{
		generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#ipdRetailReturnsDrugReportTbl','<%=userName%>');
	});
		$("#ipdRetailReturnsDrugReportTbl").dataTable( {
			"oTableTools": {
				"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
				"aButtons": [
									{
										"sExtends": "xls",
										"sTitle": str+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
										"bShowAll": false
									}
								]
							},
			"sDom": 'W T<"clear">lfrtip',
			"bJQueryUI": true,
			"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
			"sPaginationType": "full_numbers",
			"aoColumns": [	{ "sName": "SNo" },
							{ "sName": "patient_id" },
							{ "sName": "patient_name" },
							{ "sName": "Material Desc" },
							{ "sName": "Nursing stn" },
							{ "sName": "Floor No" },
							{ "sName": "Return Quantity" },
							{ "sName": "Total Amount"},
							{ "sName": "return time"}
						],
						"fnFooterCallback": function ( nRow, aaData, iStart, iEnd, aiDisplay ) {
							var row	=	aiDisplay.toString().split(",");
							var TotalAmount = 0;
							if(row.length>=1 && aiDisplay.toString()!=""){
								for ( var i=0 ; i<row.length; i++ )
								{	
									TotalAmount += aaData[row[i]][7]*1;
								}
								document.getElementById("ipdReturnTot").innerHTML=TotalAmount.toFixed(2);
							}	
						}
		});
	}
	function IndentWiseSummaryReport(){
		str = 'Indent Wise Summary Report';
		$("#pdf").live('click',function()
		{
			generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#IndentWiseSummaryReportTbl','<%=userName%>');
		});
			$("#IndentWiseSummaryReportTbl").dataTable( {
				"oTableTools": {
					"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
					"aButtons": [
										{
											"sExtends": "xls",
											"sTitle": str+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
											"bShowAll": false
										}
									]
								},
				"sDom": 'W <"clear">lfrtip',
				"bJQueryUI": true,
				"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
				"sPaginationType": "full_numbers",
				"aoColumns": [	
					                { "sName": "S.No" },
									{ "sName": "GIN NO" },
									{ "sName": "To Store" },
									{ "sName": "Total Amount" },
									{ "sName": "Issued Date" },
									{ "sName": "Issued By" },
									{ "sName": "Location" }
				            ],
					"fnFooterCallback" : function(nRow, aaData, iStart,iEnd, aiDisplay) {
						var row = aiDisplay.toString().split(",");
						var indentTotAmt = 0;
						if (row.length >= 1 && aiDisplay.toString() != "") {
							for ( var i = 0; i < row.length; i++) {
								indentTotAmt += aaData[row[i]][3] * 1;
							}
							document.getElementById("indentTotAmt").innerHTML = indentTotAmt.toFixed(2);
						}else{
							document.getElementById("indentTotAmt").innerHTML = 0;
						}
					}

			});
	}
	function grnreport(){
		str = 'GRN Report';
		$("#pdf").live('click',function()
		{
			generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#grnreportTbl','<%=userName%>');
		});
			$("#grnreportTbl").dataTable( {
				"oTableTools": {
					"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
					"aButtons": [
										{
											"sExtends": "xls",
											"sTitle": str+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
											"bShowAll": false
										}
									]
								},
				"sDom": 'W T<"clear">lfrtip',
				"bJQueryUI": true,
				"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
				"sPaginationType": "full_numbers",
				"aoColumns": [	{ "sName": "PURCHASE ORDER DATE" },
				              	{ "sName": "PURCHASE NUMBER" },
				              	{ "sName": "CHALLAN" },
				              	{ "sName": "VENDOR" },
				              	{ "sName": "MATERIAL GROUP" },
				              	{ "sName": "DRUG ID" },
				              	{ "sName": "DRUG NAME" },
				              	{ "sName": "GRN" },
				              	{ "sName": "GRN DATE" },
								{ "sName": "BATCH NO" },
								{ "sName": "EXPIRY DATE"},
								{ "sName": "QUANTITY" },
								{ "sName": "COSTING PRICE" },
								{ "sName": "DISCOUNT AMOUNT" },
								{ "sName": "AMOUNT WITH OUT VAT" },
								{ "sName": "VAT PERCENTT" },
								{ "sName": "VAT AMOUNT" },
								{ "sName": "SERVICE PERCENTT" }, 
								{ "sName": "SERVICE AMOUNT" },
								{ "sName": "TOTAL AMOUNT" },
								{ "sName": "MRP" },
								{ "sName": "GENERATED BY" },
								{ "sName": "STORE NAME" }
							],
							"fnFooterCallback" : function(nRow, aaData, iStart,iEnd, aiDisplay) {
								var row = aiDisplay.toString().split(",");
								var costAmount = 0;
								var discAmount = 0;
								var amtWithVat = 0;
								var vatPerc    = 0;
								var vatAmount  = 0;
								var servPerc   = 0;
								var servAmount  = 0;
								var totAmount  = 0;
								var mrp 	   = 0;
								if (row.length >= 1 && aiDisplay.toString() != "") {
									for ( var i = 0; i < row.length; i++) {
										costAmount += aaData[row[i]][12] * 1;
										discAmount += aaData[row[i]][13] * 1;
										amtWithVat += aaData[row[i]][14] * 1;
										vatPerc    += aaData[row[i]][15] * 1;
										vatAmount  += aaData[row[i]][16] * 1;
										servPerc   += aaData[row[i]][17] * 1;
										servAmount += aaData[row[i]][18] * 1;
										totAmount  += aaData[row[i]][19] * 1;
										mrp		   += aaData[row[i]][20] * 1;
									}
									document.getElementById("costAmount").innerHTML = costAmount.toFixed(2);
									document.getElementById("discAmount").innerHTML = discAmount.toFixed(2);
									document.getElementById("amtWithVat").innerHTML = amtWithVat.toFixed(2);
									document.getElementById("vatPerc").innerHTML    = vatPerc.toFixed(2);
									document.getElementById("vatAmount").innerHTML  = vatAmount.toFixed(2);
									document.getElementById("servPerc").innerHTML   = servPerc.toFixed(2);
									document.getElementById("servAmount").innerHTML = servAmount.toFixed(2);
									document.getElementById("totAmount").innerHTML  = (Math.round(totAmount)).toFixed(2);
									document.getElementById("mrp").innerHTML 		= mrp.toFixed(2);
									
								}
							}
			});
	 }
	function grnreportWithGst(){
		str = 'GRN Report With GST';
		$("#pdf").live('click',function()
		{
			generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#grnreportWithGstTbl','<%=userName%>');
		});
			$("#grnreportWithGstTbl").dataTable( {
				"oTableTools": {
					"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
					"aButtons": [
										{
											"sExtends": "xls",
											"sTitle": str+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
											"bShowAll": false
										}
									]
								},
				"sDom": 'W T<"clear">lfrtip',
				"bJQueryUI": true,
				"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
				"sPaginationType": "full_numbers",
				"aoColumns": [	{ "sName": "PURCHASE ORDER DATE" },
				              	{ "sName": "PURCHASE NUMBER" },
				              	{ "sName": "CHALLAN" },
				              	{ "sName": "VENDOR" },
				              	{ "sName": "MATERIAL GROUP" },
				              	{ "sName": "VENDOR GST NUMBER" },
				              	{ "sName": "DRUG ID" },
				              	{ "sName": "DRUG NAME" },
				              	{ "sName": "GRN" },
				              	{ "sName": "GRN DATE" },
								{ "sName": "BATCH NO" },
								{ "sName": "EXPIRY DATE"},
								{ "sName": "QUANTITY" },
								{ "sName": "COSTING PRICE" },
								{ "sName": "DISCOUNT AMOUNT" },
								{ "sName": "AMOUNT WITH OUT VAT" },
								{ "sName": "CGST PERCENTT" },
								{ "sName": "CGST AMOUNT" },
							 	{ "sName": "SGST PERCENTT" }, 
								{ "sName": "SGST AMOUNT" },
								{ "sName": "IGST PERCENTT" },
								{ "sName": "IGST AMOUNT" },
								{ "sName": "TOTAL AMOUNT" },
								{ "sName": "MRP" },
								{ "sName": "GENERATED BY" },
								{ "sName": "STORE NAME" }
							  ],
							"fnFooterCallback" : function(nRow, aaData, iStart,iEnd, aiDisplay) {
								var row = aiDisplay.toString().split(",");
								var costAmount = 0;
								var discAmount = 0;
								var amtWithoutGst = 0;
								var cgstAmount  = 0;
								var sgstAmount  = 0;
								var igstAmount  = 0;
								var totAmount  = 0;
								var mrp 	   = 0;
								var qty =0;
								if (row.length >= 1 && aiDisplay.toString() != "") {
									for ( var i = 0; i < row.length; i++) {
										qty        += aaData[row[i]][12] * 1;
										costAmount += aaData[row[i]][13] * 1;
										discAmount += aaData[row[i]][15] * 1;
										amtWithoutGst += aaData[row[i]][14] * 1;
										cgstAmount  += aaData[row[i]][17] * 1;
										sgstAmount += aaData[row[i]][19] * 1;
										igstAmount += aaData[row[i]][21] * 1;
										totAmount  += aaData[row[i]][22] * 1;
										mrp		   += aaData[row[i]][23] * 1;
									}
									document.getElementById("grnQty").innerHTML = qty.toFixed(2);
									document.getElementById("costAmount1").innerHTML = costAmount.toFixed(2);
									document.getElementById("discAmount1").innerHTML = discAmount.toFixed(2);
									document.getElementById("amtWithoutGst").innerHTML = amtWithoutGst.toFixed(2);
									document.getElementById("totCgstAmount").innerHTML = cgstAmount.toFixed(2);
									document.getElementById("totSgstAmount").innerHTML = sgstAmount.toFixed(2);
									document.getElementById("totIgstAmount").innerHTML = igstAmount.toFixed(2);
									document.getElementById("totAmount1").innerHTML  = (Math.round(totAmount)).toFixed(2);
									document.getElementById("mrp1").innerHTML 		= mrp.toFixed(2);
									
								}
							}
			});
	 }
	
function stateChangedProfit() { 
		if (xmlHttp.readyState == 4) { 
			var combo					=	document.getElementById(fieldName);
			combo.options.length		=	0;
			var results					=	xmlHttp.responseXML.getElementsByTagName("tag")[0];
			//console.log("====="+results);
			if(results != null) {
				if(results.childNodes[0] != null) { 
					var items			=	results.childNodes[0].nodeValue.split(",");		
					var count			=	items.length;
					var i				=	0;
					var j				=	0;
					//combo.options[0] 	= 	new Option('select','select');
					while(i < count) {
						//var options	=	items[i];			
						var m 			= 	new Option(items[i+1],items[i]);

						combo.options[j]=	m;
						if(stateValue!="" && stateValue == items[i]){
							
							combo.options[j].selected 	= 	true;
						}
					
						i 				= 	i + 2;
						j 				= 	j + 1;
					}
				}
			}
			jQuery.unblockUI();	

if(fieldName == 'nursingStationId'){
$("select[name='nursingStationId'] option[value='"+document.getElementById('nursingStationIdText').value+"']").attr("selected", true);
//alert(document.getElementById('nursingStationIdText').value);
}
		}
	}
	
	function stateChangedProfits() { 
		if (xmlHttp.readyState == 4) { 
			var combo					=	document.getElementById(fieldName);
			combo.options.length		=	0;
			var results					=	xmlHttp.responseXML.getElementsByTagName("tag")[0];
			//console.log("====="+results);
			if(results != null) {
				if(results.childNodes[0] != null) { 
					var items			=	results.childNodes[0].nodeValue.split(",");		
					var count			=	items.length;
					var i				=	0;
					var j				=	0;
					//combo.options[0] 	= 	new Option('select','select');
					while(i < count) {
						//var options	=	items[i];			
						var m 			= 	new Option(items[i+1],items[i]);

						combo.options[j]=	m;
						if(stateValue!="" && stateValue == items[i]){
							
							combo.options[j].selected 	= 	true;
						}
					
						i 				= 	i + 2;
						j 				= 	j + 1;
					}
				}
			}
			jQuery.unblockUI();	

if(fieldName == 'nursingStationId'){
$("select[name='nursingStationId'] option[value='"+document.getElementById('nursingStationIdText').value+"']").attr("selected", true);
//alert(document.getElementById('nursingStationIdText').value);
}
		}
	}
function stateChangedProfits() { 
		if (xmlHttp.readyState == 4) { 
			var combo					=	document.getElementById(fieldName);
			combo.options.length		=	0;
			var results					=	xmlHttp.responseXML.getElementsByTagName("tag")[0];
			//console.log("====="+results);
			if(results != null) {
				if(results.childNodes[0] != null) { 
					var items			=	results.childNodes[0].nodeValue.split(",");		
					var count			=	items.length;
					var i				=	0;
					var j				=	0;
					//combo.options[0] 	= 	new Option('select','select');
					while(i < count) {
						//var options	=	items[i];			
						var m 			= 	new Option(items[i+1],items[i]);

						combo.options[j]=	m;
						if(stateValue!="" && stateValue == items[i]){
							
							combo.options[j].selected 	= 	true;
						}
					
						i 				= 	i + 2;
						j 				= 	j + 1;
					}
				}
			}
			jQuery.unblockUI();	

if(fieldName == 'nursingStationId'){
$("select[name='nursingStationId'] option[value='"+document.getElementById('nursingStationIdText').value+"']").attr("selected", true);
//alert(document.getElementById('nursingStationIdText').value);
}
		}
	}
function IPPharmacyBillingReport(){
	str = 'IP Pharmacy Billing Report';
	$("#pdf").live('click',function()
	{
		generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#IPPharmacyBillingReport','<%=userName%>');
	});
		$("#IPPharmacyBillingReport").dataTable( {
			"oTableTools": {
				"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
				"aButtons": [
									{
										"sExtends": "xls",
										"sTitle": str+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
										"bShowAll": false
									}
								]
							},
			"sDom": 'W T<"clear">lfrtip',
			"bJQueryUI": true,
			"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
			"sPaginationType": "full_numbers",
			"aoColumns": [	
							{ "sName": "patient_id" },
							{ "sName": "patient_name" },
							{ "sName": "practitioner" },
							{ "sName": "dept" },
							{ "sName": "bill_no"},
							{ "sName": "tot_amount" },
							{ "sName": "disc_amount" },
							{ "sName": "reason" },
							{ "sName": "date" },
							{ "sName": "date" },
							{ "sName": "date" },
							{ "sName": "date" },
							{ "sName": "user_name" }
						 ],					 
						"fnFooterCallback": function ( nRow, aaData, iStart, iEnd, aiDisplay ) {
							var row	=	aiDisplay.toString().split(",");
							var totalDisAmount = 0;
							var TotalAmount = 0;
							var TotalAmount1 = 0;
							var TotalAmount123 = 0;
							if(row.length>=1 && aiDisplay.toString()!=""){
								for ( var i=0 ; i<row.length; i++ )
								{	
									TotalAmount += aaData[row[i]][6]*1;
									totalDisAmount += aaData[row[i]][7]*1;
									TotalAmount1 += aaData[row[i]][9]*1;
								}
								document.getElementById("netAmt852").innerHTML=TotalAmount.toFixed(2);
								document.getElementById("netAmt8521").innerHTML=totalDisAmount.toFixed(2);
								document.getElementById("netAmt85211").innerHTML=TotalAmount1.toFixed(2);
							}	
						}  
		});
	}

function getFavItemsFromCategory(productCategoryId,str)	{//added by saipriya
	var productCategoryId	  		=	productCategoryId;
	fieldName	 		= 	str;		
	xmlHttp				=	GetXmlHttpObject();
	if(xmlHttp == null) {
		alert ("Your browser does not support AJAX!");
		return;
	} else {
		var url        =   "ajaxAction.do?dispatch=getFavItemsFromCategory&productCategoryId="+productCategoryId;
	
		xmlHttp.onreadystatechange	=	stateChangedForFavItemsFromCategory;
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
	
	
function getFavItemsFromCategory(productCategoryId,str)	{//added by saipriya
	var productCategoryId	  		=	productCategoryId;
	fieldName	 		= 	str;		
	xmlHttp				=	GetXmlHttpObject();
	if(xmlHttp == null) {
		alert ("Your browser does not support AJAX!");
		return;
	} else {
		var url1        =   "ajaxAction.do?dispatch=getFavItemsFromCategory&productCategoryId="+productCategoryId;
		xmlHttp.onreadystatechange	=	stateChangedForFavItemsFromCategory;
		xmlHttp.open("GET",url1,true);
		xmlHttp.send(null);
	}
} 
function stateChangedForFavItemsFromCategory() { //added by saipriya
	if (xmlHttp.readyState == 4) {
		var results					=	xmlHttp.responseXML.getElementsByTagName("tag")[0];	
		if(results != null) {
			if(results.childNodes[0] != null) { 
				var items			=	results.childNodes[0].nodeValue.split(",");		
				var count			=	items.length;
				console.log(results.childNodes[0].nodeValue);
				var childUl=document.getElementById('myul');
				if(childUl.childElementCount > 0){
						$('#myul').empty();
					}
				items.forEach((ele,index)=>{
					var tempitem =ele.split('-');
					console.log(tempitem);
					var ul=document.getElementById('myul');
					console.log(ul.childElementCount);
					
					var listItem = document.createElement('li');
					var imagediv = document.createElement('div');
					var itemBtnDiv = document.createElement('div');
					var bttn = document.createElement("input");
					bttn.type="button";
					bttn.value=tempitem[1];
					bttn.name=tempitem;
					bttn.classList.add("btn", "btnItm");
					bttn.onclick =getItemData;
					itemBtnDiv.setAttribute('class','itemBtn');
					itemBtnDiv.appendChild(bttn);
					console.log(itemBtnDiv);
					listItem.appendChild(itemBtnDiv);
					ul.appendChild(listItem);	
				});
			}
	}
}
}
function stateChangedForFavItemsFromCategory() { 
	if (xmlHttp.readyState == 4) { 
		var results					=	xmlHttp.responseXML.getElementsByTagName("tag")[0];	
		if(results != null) {
			if(results.childNodes[0] != null) { 
				var items			=	results.childNodes[0].nodeValue.split(",");		
				var count			=	items.length;
				console.log(results.childNodes[0].nodeValue);
				var childUl=document.getElementById('myul');
				if(childUl.childElementCount > 0){
						$('#myul').empty();
					}
				items.forEach((ele,index)=>{
					var tempitem =ele.split('-');
					console.log(tempitem);
					var ul=document.getElementById('myul');
					console.log(ul.childElementCount);
					
						var listItem = document.createElement('li');
						var imagediv = document.createElement('div');
						var itemBtnDiv = document.createElement('div');
						var bttn = document.createElement("input");
						bttn.type="button";
						bttn.value=tempitem[1];
						bttn.name=tempitem[0];
						bttn.classList.add("btn", "btnItm");
						bttn.onclick =getItemData;
						itemBtnDiv.setAttribute('class','itemBtn');
						itemBtnDiv.appendChild(bttn);
						console.log(itemBtnDiv);
						imagediv.setAttribute('class','imgDiv');						
						var myImage = document.createElement('img');
						myImage.src="data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAOEAAADhCAMAAAAJbSJIAAAAjVBMVEX///8AAAD5+fnp6enGxsb19fX8/PzS0tLDw8PY2Njm5ubMzMzz8/Pu7u6vr6++vr5YWFiampre3t6Tk5O2trakpKR9fX2Dg4NhYWFnZ2fPz8+xsbGKiopvb2+fn5+pqalQUFAlJSU9PT00NDRHR0cWFhZ1dXUfHx85OTktLS0NDQ1sbGxDQ0MbGxsTExO/1VyqAAATc0lEQVR4nO1dZ4OqPLcVK0VFQcWCYhvLzJz5/z/vkkJ6QlRw5nkv68s5AwhZkOyysgOtVoMGDRo0aNCgQYMGDRo0aNCgQYMGDRo0aNCgQYP/LnpBFqdxFrR/uyH1oDM9OQUm7m+3pnqs9w6Hu/fbLaoW0dmRkP52o6rEApNabqJ8CLaj8RL8dfyfGY4e5jdlGPVisGX0xNlGg3AeJ4tFnA0qa+GLmCN+2z6/eXR/nGKQ8r19Mayumc9jixoTynvyrvrZlzfr0P2Sx7LqtO8GNqGRat/Fcc6Wp+nvCKnT8nJZfRd//brbwS3x1XtzirHVaWJ0mmsSdopNHjZfv9xR8RPU+r6VljyLMfKgO+HQ0Q1svrzaxpewQgQz/RHfzjF3H8aT+DAUWqj6ObQ7v+lzcN86Knb18L99OJI6nnKc0pNM1TT6YN/49YY+iwAbg5lq5wxzipwD+KeTxUr31gMDWT9WQf9dvtzQZ9EuzJ16FKZT9G/mdNF/ZvvlrCccBIKFlbiRBTj/yy19FsuCoWYYJhP075l4jE7qfCRdpkNuco+5Nl7kojfUtaNL3bJmkK3u8J8h28Qgvy/3wifkQ3BRcpVQNwregE8m8piqD7ld4T+7hN3Y30ALOZm1UqfowHpExmFaK7L80ofFNJunq4/8v6kqAm1jM3sQto/mx3xP6pzKvfkIDNTXW/sMcldMOt9wlve9lWK4DJwv8E8YSHv81tSq5cAU3Z5v5QsIgQVdz9Mk3blgUPXHV2fZkQ5LkDfbySeYcRlyZyD/FuLya8Z0MmrRWNnZghRgfXYukuF3HNB0+Rl6DmUdpFNd2Idiiora/BCGXhGxFbjkBtX7lmxOiIai2IPbhKCf3Db8vo63DtZeFHlhiq3ZAylYhVg7Ir5zwxj8iObxBPup2MY7vhPB8R/7fAe71T/pvHlkOnA93xQX1IKpoiWnAMRZE64tLgqdB/HyeN8vcEIbo4She2Uy3P5sqTgleoY4kTqcl5d0mm3cwIs6vboj8rmyLeeo1f9yuG7nXEfs7QABUASjnOjGGJtgpTwfAlG6FDDkNS9iqLniAviIPXN/g9xsOiCQ2WXTiQMDaUCwf3E+SSw0p+HDbXlJ0mTLqa/IoiqhiTUqQaC7aAicBBNtgqcTo4AARjObzIcxX5Ez9HES5kymARMC9EKi24hWjWLe0niZSuDfNJfNB6JHQ638aRRRG1DfnG1rAwXW4u6jHnyIkcPwu5tpmiwSpCXi3t0K5nHytT/+iFcaqxzRYzDfIfdbvCRGHitvcWaRd7CiEXA0fbbcVvtIwmnYg39i4E28+fbAnWU5AIPa4f3hcDhjL9N6NT/ub7VaVwg6nh9flRTzgMyFjjCgmYcP94TtHog1kU/xwS36yp9WZz7RnCbnw4e1PtkLm/b63MHhc67wRFD8m4xB4/2xcpR4rd62DTom8QcJ2PwvZ0MI5smFs+trbxOiuOYVyRHZBzWD/vZlhq0PkOnwJDsJvsgUb++EqfQM8nHm5uPxm/wKbt21eg7WeaN/znXW6s/vOnoA+QVcliEliLrGgMvMngNyC8eYTHv2p3do3PdCBx4ONumSae4+D2R2NH3t4HbdgQVsgZDz0G15JjcIAFmoCOJsLasieYyKk163Ozcq4q+hbkpi6LlZ+nX+gf1oQfP7AWrxFOX1vVPeU0Pj4wMQQlZC8F7c7su8AoYg8GJxWy7i+cxde36nZ4qJh1GYW1LSv6H/POWu7Rv+McM6sBFCL+kU2ydk06EarXFnaoVzP05WgHPgy5Fi7FCVHhx7zp9qflScWvD7Jz4eYkUZcaeqqZvE1BIW50W2ZnkGTKoBW93yglY/G7qfZSeaSvJWMU3JZJb5tlKlxxJlBoHDPWFo0WkHmDqATtuJjONvkmxUCTGJEllOY+fVmIZANbdnwhL3npBOO0CLBRx0lMZxmiSLy9dquZwALFdfeby9G7ueNogikQyXTC/0k0KPoR1uH2SYI4FtWdGHCIfek9lOYQqE2oCTTqt9AJ11tig16hpMwOW/aT8agFj9OgXPaRiE3TyP9UdDq0S2MATiVJvjPJtb+NM4Ti6T45PUnJ/TOe98++sl95oLpl+NBkHU95K9ePy/+3E/WV3ynGK6yzYzFwg1/oik8UX2L3YAz3GeFjd8Q1ptIDZJ5qHXEbzkQHxM/UG2LTOmFIdTEbZKYy57bXZxo6gC0uKUxzv6GZRwNkDO0neTPd427MbSozTiWyZzeVVpHGXKnIbH7WLiBjDG+tm+DbL5b3aXP7Me5KoQ+16FljrYwXkJBe7LdByUDvQ2UaFcmKfI1Rn9/BLlBFV5Kpgifo5VIgS8/cjN4mS7Aq5r9bVI8wgtsiuR6JDhDAqKYPC9Vx44ClPjoFCGLp6YHVsjd1yXKkquPKqAQpex1DOEiMYXXS6sbM4YhPJPAcbwn/GLc6+MioNCZRQ5T8y/6gVT1eBXOvaF8X4ZgU35LXteSh9Tef4DW3k02mzm1PxZIrhi5d0+lt4vLagz3M+emRZps5p/oRXhTNpaWOFkYGW+bXm/VJixJ1+GD5LssNHCgfSvM9tjy8Hr3CrHDnr9sxVTHYfH8oEn6XETLFRGCYVHakZPkJtVx4Be/7QQlf/2s71jnbGot2ngcuPnxgwfmbMBKNullfEqhivrs6mwQif1Y9bb77OygtgxP/vHTm4TmcBmLmWH7wU504e6iS/MzMxJ1/dSts2nWJ+PtWOHw5m9H0Sws0kQYT8/+VBaxddVH/NCrQ3oJVRD4mWahTK+6IjJCC+C3TTbFfA/iudPzcFePGhifbt0cHgXNOBJTjIhHvXE+dsJH9Vt6J6yuw4PncDnTx+86BSwXX5FaDtJ2ZiXchH4P0ZucqVMWaTB7CppFZRLcJg9ID/inUIfm6CXIsuFquQwYtb9wL6zA6NyLOUeS9F7sSPUyNAHcSnxJ7R0jnMxPRy8vhZVbjR3aDQWokaFCCclOn3T42UBtKoJNVA08GBNJh6dHy8WgEeGPuAaFQ5x3UVLqGowWJp8MB/YYkyqizMWBQvDx5eLbMy9PJrrFAiVQst5Sa0HA03nE1Ma3dIHjydRKigcPpWO4yDlRyWAcnlFxB2iiyRjmTx1xaTjZ+jvCmYN88DXQk0WnTzgmIZi5MMXF6mz8s7dSaXomo6Gou8mRaetYBVGZqUmc0kIxXLaZWgKtkkV+s2dRBH2UvkGtwV73XwkVDDltLZSk01zZMs4RPZckEZlUzM6LpRhPR3r8ETtE/kjrGC6YmiltbIMz1K5iAN01LAlbJKWZ2xSTdpCxzms+0D/vYF2PSnP8LDS6TKm5Xu4JZrFK47nRWQodP++JIkT0AqhHnH/sOjYs10wZoSVAiIzROgE43h7ht1zJTG0Vh7oT/qFuUIJ2bKScjarsJ315XvF/mEUBBJDxw/TcddCcaW/KOYvkbcdOuZFGpawWv7JzvBrH7ok9e5b3WA9GER53zPRbNNfIGHygNsUv7FqmHV1WoZyFQBx4H3TNPxI+BWJY6qq3u9H5cqMFcPQkVDsGpj8Gh8LUU0krG4h/Douq3RgYxotQ0WxbWFsdqZMw+N+Qj3gucrVwe4tNWZhVgxbVN4n0xKY2Wqj/RFfo3umLsV/bhW8FqFznevNQWrFkPiUD/pyCRQxGVUbZu0YKxqmlS/ACH/02r4dQ5IBgyqnCJV1/IAdPcdUlkbHL5fmYK9fGbKcm3vXaft2DIk1RQ+uvStmSgNHsV6IoAjrJ9yVu47xtjwOF2alAfBpCpKJHcPC1pANgwW0NlOjoouDXqEjrwxLx59D7miB6UJ6oajtWzLEFok7YpBM82zIYPfRI7wJKc7zM9vGxkGOWPM9z5lrLiwZogBMmnYyJeu4CktURTZCrUMFQNLWD+irbRykHdJi6F9sGQ5Ei4hPrZtr6xzwWcXEY1/Di2+wN/uELswtrP1qA5zS1pYhjH5ECxFqGRLtQEwmSZV4lSCKPPrTJ/bzkKxX1gyBhRCdX6LTpagIKz4vYH0qXyZDQnwSSYTKQqKyhHIiicEntWuLGBFdDBv3Th0LLotZF7Zmfnd4mGFrIjAEt06RDXP6cU/+ybPFCQYUsQXfwCgVGJ5LU1rhgEDFsM1JzaL0CMZnHYvX8eUk7+ylgoy2TzeefYEKuEWidi2siBOH6UrRcasAHvgquydOR0Gei7lrkVvCpWwCQ+BfUyafFG0T2FZpYoERGgearrjwPllMx4YFvDCF5xhGeXK1GrEDUVCl4ROugJAM9aDAUK+X5fBx3K+2SRrv5tl4M5uFEAuR4RTXTTNhhHCpVH+fX8RSeT0MUU55CNTSjE7OHoXUNGEW9RiQQNfzlgzs9DXSLbvOcr84PMSQ1IDNC36siCiMfBhA1vN+M5z9aAQNtpvmWV97kF1k86MBNpad+5IMOUZEFDTbjaERrwIVi2h0WK5GrNjoh9OtBU/0lHYLxkAyEpswhSktma0QKL/TCWOsNeWt32i9ib90K6IBQPbU63Ldn5FnBDMMNlUyJ6MAqvvQqQes4qa8C+2oO44v+4PMUGE3mNobfgd8uBWsilUDXlCXmLHCpjl5a/uDMIsXy+9iWkmhYtD7ted3jDU/qAbQX2iLORmGe90xEobROpwrhjbVDQQBAA7D2l4VCe2ltgCCTRPtzpdNs5m7VrofWkAmmFK47fWVXBrAjqh6uR4EOxVsFzYe9c2lJWR8jI1Mdn2zTuDsP7qdPsPQbsnjh/5u0HyFd33hA13kGeyNp2cY2hVEGnq0rsOnjw3zhxEbGTLVbVbFPG09w7aOIQwOa3zXJ/TD2qSPmc/f25wNjSllskIDeaEcAW6r8X008MJalYv1iDZn81QUEGjQdlFsr/MNg+D8elPNMLSpw0GRmbIog5bN8vEOklArKVHQACiI+mI+JoOyrxZTDlkalvISBhK+6nwPJjA1ek/ATNHYvL15rnhIGLRUjneHe+sO8izAlfUhE1PCZzO7h2JPpWOhRoufRLMf5M8iMo5zJqmzcRco9lTeMFrewcUDyMReH2vzY2hLI4MDZWhTvotiT2Wnp6kFF6Chd/xVUs+mhbkDHkjD7hbnOiu6IQYd0dxmFPrW+yrTvWOadWfSC4tzHfSGkWiJfDyAiNsu7XsOC2NEweT5FnI3OlA50UECQL5Houmuel+4uzNegDGmFg7R8LDJzB0/nlG9f7VVGCJCo0TBxG3l+VPPwJDMPfE9Em0zlVC9Ds/IkCleK28GCrw/lftIdJTKv6j5WxAjs6ujDMvjf+Q91cLgXXmagW33eAlmhlQ0LTd4gcKUFCDFfVzEg6e/av7Ekpkhndsvd/mh4TgiYnAB1NzaiL2CbyNDKgKWV/Qg0Vct7pLTcGMOT6nX+bbSFnDqJoY0nlRbEBZzQ28mp+HGHPaSNX+SJTEy1IrxCsSysSQgZ+GSUexDan478tTIkJlQKW0HCsHU8QM5Czfm7pb37jWMjQwZl1+aiKPYUx2gqM9i2zteg2tkyKjCpTYdhenKBJiuqOXSw/cw9IwM6esByite0KhSxj5ULmUD+P57GPrmqTPKsFTyQ1MTyhSf3ih2NLffw7Bny7A0A7jqGdL4lk3xj+9h2DKnZ3RGpTSLQ4cpw2jKkG5r3+Vt9cAcUx9I20oDU3SYMoweyQyHP/K2mvBhZEjn/UrXQ6DDlPq1zJAx0nUq3hBH0+oIZtVuaWEWOkz90gaRIfWz1zpq9nhMjCaEJhfauWIMbC+VblNkSMsx6ylo43Exzn7S+fcy3XZkYNjhGVL55y1ffUqMb8+x1xM71gzpGtU66mZlTI0KzJc1QzwFoExnOYZEHb7WnBgWyIzBCsOwJLkwMSSW85M549s+EBgay3UYhiWJqmfD8IMa5zo/tcIjMA4GZhyWpE8DwzgkDA+EYO1ekMIzinkMwxLBKLCyNBgWn5+rDr7xlTXMQpqSu959gOF7PyXbM6a2DMMS0+7aM6xXxpfQN44vZrFLSQEhZqjsETzDmvVRGcZ5M6YUuOS9eljALskt0FdO/hIOtGkltW2hoS8zDH/p65x6MDe/xIFhhsoMmDKseRbmCTjWdz80jNZCkbn/8hfHVWAYlhScYIbKGBCHor/1vXF/vRl3I3Uiyr7fo6R9od4e4TqFNzsJDiM3/Ubr0mZrn7V1bJ1wyZKBUGuP0Mrpz9/6ijOFv7lgZe17G88G8KGyBZgluQBmKGsiiOA7knkbDN2UesDbdscumt2bfxpq7NGXjSF+L9pBrPyMSUlxFo5pRH0ZPcE3ZhKWaHdTaRVpSeEXjrwFWRUamdvbPxlrh2EovtJ0OQ30IVegskcLBem/BV/6oMkpkV6DiTBQ2CM4jH/rO/H2CFLx+xQ/i5nM0pPtERDV/oCTsEFH/jbNNXF5aQorUYxwDGTRv+IkbNCVXzT8zX5cHAcH9FXyYGD+uUyiBNFUdiOXED/KIn8oDgaM/14mUY7hRv7QNvr4QI9nmP95r3/SpSYo+utp6hdpCH6k95qLm+uGF0tLuosIAT24Sc11se+A9CJ3DKgzxa+9Hv/vQPUid0DNrbtW7Z3wxDe9uLkZ/S95QRsMN+yi6E2r/cInOP4u1iS0m5sF2P8yOmPoKit/tdzfQpD+q/YtnX8R/7N9tEGDBg0aNGjQoEGDBg0aNGjQoMH/L/wf797mSF1vs0sAAAAASUVORK5CYII=";
						imagediv.appendChild(myImage);
						listItem.appendChild(imagediv);
						listItem.appendChild(itemBtnDiv);
						ul.appendChild(listItem);			
				});
			}
}
}
}
//ashok
function NonMovableStockReport(){
	str = 'Non Movable Stock Report';
	$("#pdf").live('click',function()
	{
		generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#NonMovableStockReportTbl','<%=userName%>');
	});
		$("#NonMovableStockReportTbl").dataTable( {
			"oTableTools": {
				"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
				"aButtons": [
									{
										"sExtends": "xls",
										"sTitle": str+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
										"bShowAll": false
									}
								]
							},
			"sDom": 'W T<"clear">lfrtip',
			"bJQueryUI": true,
			"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
			"sPaginationType": "full_numbers",
			"aoColumns": [	
							{ "sName": "sno" },
							{ "sName": "Material Id" },
							{ "sName": "Material Name" },
			              	{ "sName": "Molecule Desc" },
			              	{ "sName": "Batch No" },
			              	{ "sName": "Exp Date" },
			              	{ "sName": "Quantity" },
			              	{ "sName": "MRP" },
			              	{ "sName": "Store Desc" },
							{ "sName": "Total" },
			              	{ "sName": "Generated Date" },
			              	{ "sName": "Generated By" }
						],
						"fnFooterCallback" : function(nRow, aaData, iStart,iEnd, aiDisplay) {
						var row = aiDisplay.toString().split(",");
						var totAmnt1 = 0;
						if (row.length >= 1 && aiDisplay.toString() != "") {
							for ( var i = 0; i < row.length; i++) {
								totAmnt1 += aaData[row[i]][9] * 1;
							}
							document.getElementById("tottAmountAmnt").innerHTML = totAmnt1.toFixed(2);
						}
				}
		});
 }	
function ItemWiseGoodsIssueReport(){
	str = 'Item Wise Goods Issue Reportt';
		$("#pdf").live('click',function()
	{
		generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#itemWiseGoodsIssueReportTbl','<%=userName%>');
	});
		$("#itemWiseGoodsIssueReportTbl").dataTable( {
			"oTableTools": {
				"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
				"aButtons": [
									{
										"sExtends": "xls",
										"sTitle": str+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
										"bShowAll": false
									}
								]
							},
			"sDom": 'W T<"clear">lfrtip',
			"bJQueryUI": true,
			"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
			"sPaginationType": "full_numbers",
			"aoColumns": [	{ "sName": "SNo" },
							{ "sName": "GIN no" },
							{ "sName": "tostore" },
							{ "sName": "Item Desc" },
							{ "sName": "Bach No" },
							{ "sName": "Exp date"},
							{ "sName": "Issued Qty" },
							{ "sName": "Total Amount" },
							{ "sName": "Issued Date"},
							{ "sName": "Issued By"}
						  ],
							"fnFooterCallback" : function(nRow, aaData, iStart,iEnd, aiDisplay) {
								var row = aiDisplay.toString().split(",");
								var issueQty = 0;
								var totIssueAmt	 = 0;
								if (row.length >= 1 && aiDisplay.toString() != "") {
									for ( var i = 0; i < row.length; i++) {
										issueQty += aaData[row[i]][6] * 1;
										totIssueAmt   += aaData[row[i]][7] * 1;
									}
									document.getElementById("issueQty").innerHTML = issueQty;
									document.getElementById("totIssueAmt").innerHTML = totIssueAmt.toFixed(2);
								}
							}		
		});
	}
function FastMovableItemReportFun(){
	str = 'Fast Movable Item Report';
		$("#pdf").live('click',function()
	{
		generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#fastMovableReportTbl','<%=userName%>');
	});
		
		$("#fastMovableReportTbl").dataTable( {
			"oTableTools": {
				"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
				"aButtons": [
									{
										"sExtends": "xls",
										"sTitle": "Fast Movable Item Report"+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
										"bShowAll": false
									}
								]
							},
			"sDom": 'W T<"clear">lfrtip',
			"bJQueryUI": true,
			"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
			"sPaginationType": "full_numbers",
			"aoColumns": [	{ "sName": "SNo" },
							{ "sName": "material_id" },
							{ "sName": "material_name" },
							{ "sName": "tot_Qty" },
							{ "sName": "store" }
						 ]
		});
	}
//pharmacy
var str = '';
function pharmacySaleReportWithGSTFun(){
	str = 'Pharmacy Sale Report With GST';
	$("#pdf").live('click',function()
	{	generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#pharmacySaleReportWithGstTbl','<%=userName%>');
	});
	var pharmacySaleReportWithGstTbl;
pharmacySaleReportWithGstTbl = $("#pharmacySaleReportWithGstTbl").dataTable( {
		"oTableTools": {
			"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
			"aButtons": [
								{
									"sExtends": "xls",
									"sTitle": str+'  From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,
									"bShowAll": false
								}
							]
						},
		"sDom": 'W T<"clear">lfrtip',
		"bJQueryUI": true,
		"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
		"sPaginationType": "full_numbers",
		"aoColumns": [	{ "sName": "SNo" },
						{ "sName": "Bill Date" },
		                { "sName": "Bill No" },
						{ "sName": "Patient ID" },
						{ "sName": "Episode ID" },
						{ "sName": "Patient Name" },
						{ "sName": "Episode Type" },
						{ "sName": "0% Gross" },
						{ "sName": "Gross" },
						{ "sName": "Cgst" },
						{ "sName": "Sgst" },
						{ "sName": "Gross" },
						{ "sName": "cgst" },
						{ "sName": "Sgst" },
						{ "sName": "Gross" },
						{ "sName": "cgst" },
						{ "sName": "Sgst" },
						{ "sName": "Gross" },
						{ "sName": "cgst" },
						{ "sName": "Sgst" },
						{ "sName": "Total Gross" },
						{ "sName": "Discount Amount" },
						{ "sName": "Bill Amt" },
						{ "sName": "Cgst Amt" },
						{ "sName": "sgst Amt" },
						{ "sName": "Sumofgross" },
						{ "sName": "discountAmt" },
						{ "sName": "netAmt" },
						{ "sName": "totGrossWithGST" }
					 ],
					 "fnFooterCallback" : function(nRow, aaData, iStart,iEnd, aiDisplay) {
					var row = aiDisplay.toString().split(",");
					var zeroGrossAmnt = 0;
					var fiveGrossAmnt = 0;
					var twoFiveCgst = 0;
					var twoFiveSgst = 0;
					var twelveGross = 0;
					var sixCgst = 0;
					var sixSgst = 0;
					var eighteenGross = 0;
					var nineCgst = 0;
					var nineSgst = 0;
					var twoEightGross = 0;
					var fourteenCgst = 0;
					var fourteenSgst = 0;
					var totalGrossWithGst = 0;
					var billAmount = 0;
					var Cgst = 0;
					var sgst = 0;
					var Sumofgross = 0;
					var discountAmt = 0;
					var netAmtt = 0;
					var totGrossWithGST = 0;
					var gross =0;
					if (row.length >= 1 && aiDisplay.toString() != "") {
						for ( var i = 0; i < row.length; i++) {
							zeroGrossAmnt += aaData[row[i]][7] * 1;
							fiveGrossAmnt += aaData[row[i]][8] * 1;
							twoFiveCgst += aaData[row[i]][9] * 1;
							twoFiveSgst += aaData[row[i]][10] * 1;
							twelveGross += aaData[row[i]][11] * 1;
							sixCgst += aaData[row[i]][12] * 1;
							sixSgst += aaData[row[i]][13] * 1;
							eighteenGross += aaData[row[i]][14] * 1;
							nineCgst += aaData[row[i]][15] * 1;
							nineSgst += aaData[row[i]][16] * 1;
							twoEightGross += aaData[row[i]][17] * 1;
							fourteenCgst += aaData[row[i]][18] * 1;
							fourteenSgst += aaData[row[i]][19] * 1;
							totalGrossWithGst += aaData[row[i]][20] * 1;
							gross += aaData[row[i]][21] * 1;
							billAmount += aaData[row[i]][22] * 1;
							Cgst += aaData[row[i]][23] * 1;
							sgst += aaData[row[i]][24] * 1;
							Sumofgross += aaData[row[i]][25] * 1;
							discountAmt += aaData[row[i]][26] * 1;
							netAmtt += aaData[row[i]][27] * 1;
							totGrossWithGST += aaData[row[i]][28] * 1;
							
						}
						document.getElementById("zeroGrossAmnt").innerHTML = zeroGrossAmnt.toFixed(2);
						document.getElementById("zeroGrossAmnt").style.fontWeight = "bold";
						document.getElementById("fiveGrossAmnt").innerHTML = fiveGrossAmnt.toFixed(2);
						document.getElementById("fiveGrossAmnt").style.fontWeight = "bold";
						document.getElementById("twoFiveCgst").innerHTML = twoFiveCgst.toFixed(2);
						document.getElementById("twoFiveCgst").style.fontWeight = "bold";
						document.getElementById("twoFiveSgst").innerHTML = twoFiveSgst.toFixed(2);
						document.getElementById("twoFiveSgst").style.fontWeight = "bold";
						document.getElementById("twelveGross").innerHTML = twelveGross.toFixed(2);
						document.getElementById("twelveGross").style.fontWeight = "bold";
						document.getElementById("sixCgst").innerHTML = sixCgst.toFixed(2);
						document.getElementById("sixCgst").style.fontWeight = "bold";
						document.getElementById("sixSgst").innerHTML = sixSgst.toFixed(2);
						document.getElementById("sixSgst").style.fontWeight = "bold";
						document.getElementById("eighteenGross").innerHTML = eighteenGross.toFixed(2);
						document.getElementById("eighteenGross").style.fontWeight = "bold";
						document.getElementById("nineCgst").innerHTML = nineCgst.toFixed(2);
						document.getElementById("nineCgst").style.fontWeight = "bold";
						document.getElementById("nineSgst").innerHTML = nineSgst.toFixed(2);
						document.getElementById("nineSgst").style.fontWeight = "bold";
						document.getElementById("twoEightGross").innerHTML = twoEightGross.toFixed(2);
						document.getElementById("twoEightGross").style.fontWeight = "bold";
						document.getElementById("fourteenCgst").innerHTML = fourteenCgst.toFixed(2);
						document.getElementById("fourteenCgst").style.fontWeight = "bold";
						document.getElementById("fourteenSgst").innerHTML = fourteenSgst.toFixed(2);
						document.getElementById("fourteenSgst").style.fontWeight = "bold";
						document.getElementById("totalGrossWithGst").innerHTML = totalGrossWithGst.toFixed(2);
						document.getElementById("totalGrossWithGst").style.fontWeight = "bold";
						document.getElementById("Cgst").innerHTML = Cgst.toFixed(2);
						document.getElementById("Cgst").style.fontWeight = "bold";
						document.getElementById("sgst").innerHTML = sgst.toFixed(2);
						document.getElementById("sgst").style.fontWeight = "bold";
						document.getElementById("Sumofgross").innerHTML = Sumofgross.toFixed(2);
						document.getElementById("Sumofgross").style.fontWeight = "bold";
						document.getElementById("discountAmt").innerHTML = discountAmt.toFixed(2);
						document.getElementById("discountAmt").style.fontWeight = "bold";
						document.getElementById("netAmtt").innerHTML = netAmtt.toFixed(2);
						document.getElementById("netAmtt").style.fontWeight = "bold";
						document.getElementById("totGrossWithGST").innerHTML = totGrossWithGST.toFixed(2);
						document.getElementById("totGrossWithGST").style.fontWeight = "bold";
						document.getElementById("gross").innerHTML = gross.toFixed(2);
						document.getElementById("gross").style.fontWeight = "bold";
						document.getElementById("billAmount").innerHTML = billAmount.toFixed(2);
						document.getElementById("billAmount").style.fontWeight = "bold";
					}
				}



	});
//pharmacySaleReportWithGstTbl.fnSetColumnVis( 21, false,false );
//pharmacySaleReportWithGstTbl.fnSetColumnVis( 22, false,false );
}
function productInOutwardReport(){
	str = 'Product Inward Outward Report';
	$("#pdf").live('click',function()
	{
		generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#productInwardOutwardReportTbl','<%=userName%>');
	});
		$("#productInwardOutwardReportTbl").dataTable( {
			"oTableTools": {
				"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
				"aButtons": [
									{
										"sExtends": "xls",
										"sTitle": str+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
										"bShowAll": false
									}
								]
							},
			"sDom": 'W T<"clear">lfrtip',
			"bJQueryUI": true,
			"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
			"sPaginationType": "full_numbers",
			"aoColumns": [	
							{ "sName": "sno" },
							{ "sName": "Material Name" },
			              	{ "sName": "Transaction No" },
			              	{ "sName": "Date" },
			              	{ "sName": "Invoice/Patient Name" },
			              	{ "sName": "Vendor/Store" },
			              	{ "sName": "Quantity" },
			              	{ "sName": "Cost Price" },
			              	{ "sName": "Amount" },
							{ "sName": "MRP" }
							
						]
		});
 }	
function PharmacySaleReport(){
	str = 'Pharmacy Sale Report';
		$("#pdf").live('click',function()
	{
		generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#pharmacySaleReportTbl','<%=userName%>');
	});
		
		$("#pharmacySaleReportTbl").dataTable( {
			"oTableTools": {
				"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
				"aButtons": [
									{
										"sExtends": "xls",
										"sTitle": "Pharmacy Sale Report"+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
										"bShowAll": false
									}
								]
							},
			"sDom": 'W T<"clear">lfrtip',
			"bJQueryUI": true,
			"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
			"sPaginationType": "full_numbers",
			"aoColumns": [	{ "sName": "SNo" },
							{ "sName": "patient_id" },
							{ "sName": "patient_name" },
							{ "sName": "practitioner" },
							{ "sName": "department" },
							{ "sName": "material_desc" },
							{ "sName": "quantity" },
							{ "sName": "total_amount" },
							{ "sName": "generic_name" },
							{ "sName": "batch_no" },
							{ "sName": "nursing_station" },
							{ "sName": "floor" },
							{ "sName": "date" },
							{ "sName": "generated_by" }
						 ],
							"fnFooterCallback" : function(nRow, aaData, iStart,iEnd, aiDisplay) {
								var row = aiDisplay.toString().split(",");
								var totSaleAmt	 = 0;
								var totQuantity  = 0;
								if (row.length >= 1 && aiDisplay.toString() != "") {
									for ( var i = 0; i < row.length; i++) {
										totQuantity  += aaData[row[i]][6] * 1;
										totSaleAmt   += aaData[row[i]][7] * 1;
									}
									document.getElementById("totQuantity").innerHTML = totQuantity;
									document.getElementById("totSaleAmt").innerHTML  = totSaleAmt.toFixed(2);
								}
							}
		});
						 
	}
	
function itemWiseReturnReport(){
	str = 'Item Wise Return Report';
		$("#pdf").live('click',function()
	{
		generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#itemWiseReturnReportTbl','<%=userName%>');
	});
		$("#itemWiseReturnReportTbl").dataTable( {
			"oTableTools": {
				"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
				"aButtons": [
									{
										"sExtends": "xls",
										"sTitle": str+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
										"bShowAll": false
									}
								]
							},
			"sDom": 'W T<"clear">lfrtip',
			"bJQueryUI": true,
			"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
			"sPaginationType": "full_numbers",
			"aoColumns": [	{ "sName": "sno" },
							{ "sName": "returned_id" },
							{ "sName": "store_name" },
							{ "sName": "vendor_name" },
							{ "sName": "material_service_sp_id"},
							{ "sName": "material_service_name" },
							{ "sName": "return_quantity" },
							{ "sName": "return_amount" },
							{ "sName": "reason_for_return" },
							{ "sName": "generated_by" },
							{ "sName": "generated_time" }
						],
					"fnFooterCallback" : function(nRow, aaData, iStart,iEnd, aiDisplay) {
						var row = aiDisplay.toString().split(",");
						var totalAmount = 0;
						if (row.length >= 1 && aiDisplay.toString() != "") {
							for ( var i = 0; i < row.length; i++) {
								totalAmount += aaData[row[i]][7] * 1;
							}
							document.getElementById("totAmountForitem").innerHTML = totalAmount.toFixed(2);
							
						}
					}
		});
	}
function GSTPharmacySummaryReportFun(){
	str = 'GST Pharmacy Summary Report ';
	$("#pdf").live('click',function()
	{
		generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#GSTPharmacySummaryReportTbl','<%=userName%>');
	});
		$("#GSTPharmacySummaryReportTbl").dataTable( {
			"oTableTools": {
				"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
				"aButtons": [
									{
										"sExtends": "xls",
										"sTitle": str+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
										"bShowAll": false
									}
								]
							},
			"sDom": 'W T<"clear">lfrtip',
			"bJQueryUI": true,
			"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
			"sPaginationType": "full_numbers",
			"aoColumns": [	{ "sName": "sNo" },
							{ "sName": "billDate" },
							{ "sName": "billNo" },
							{ "sName": "pat_id" },
							{ "sName": "episode_id" },
							{ "sName": "pat_name" },
							{ "sName": "payer" },
							{ "sName": "HSN_Code" },
			              	{ "sName": "mat_id" },
			              	{ "sName": "mat_desc" },
			              	{ "sName": "form_of_dosage" },
			              	{ "sName": "Store" },
			              	{ "sName": "tot_Qty" },
			              	{ "sName": "tot_val" },
			              	{ "sName": "tax_val" },
			              	{ "sName": "cgst_per" },
			              	{ "sName": "cgst_amt" },
			              	{ "sName": "sgst_per" },
			              	{ "sName": "sgst_amt" },
			              	{ "sName": "igst_per" },
			              	{ "sName": "igst_amt" }
			            ],
				"fnFooterCallback" : function(nRow, aaData, iStart,iEnd, aiDisplay) {
					var row = aiDisplay.toString().split(",");
					var totAmnt = 0;
					var taxAmnt = 0;
					var cgAmnt = 0;
					var sgAmnt = 0;
					var igAmnt = 0;
					var qty = 0;
					if (row.length >= 1 && aiDisplay.toString() != "") {
						for ( var i = 0; i < row.length; i++) {
							qty += aaData[row[i]][11] * 1;
							totAmnt += aaData[row[i]][19] * 1;
							taxAmnt += aaData[row[i]][12] * 1;
							cgAmnt += aaData[row[i]][14] * 1;
							sgAmnt += aaData[row[i]][16] * 1;
							igAmnt += aaData[row[i]][18] * 1;
							
						}
						document.getElementById("totQty").innerHTML = qty.toFixed(2);
						document.getElementById("totAmnt").innerHTML = totAmnt.toFixed(2);
						document.getElementById("taxAmnt").innerHTML = taxAmnt.toFixed(2);
						document.getElementById("cgAmnt").innerHTML = cgAmnt.toFixed(2);
						document.getElementById("sgAmnt").innerHTML = sgAmnt.toFixed(2);
						document.getElementById("igAmnt").innerHTML = igAmnt.toFixed(2);
					}
				}
		});
}
var str = '';
function pharmacySaleReportWithGSTFun(){
	str = 'Pharmacy Sale Report With GST';
	$("#pdf").live('click',function()
	{	generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#pharmacySaleReportWithGstTbl','<%=userName%>');
	});
	var pharmacySaleReportWithGstTbl;
pharmacySaleReportWithGstTbl = $("#pharmacySaleReportWithGstTbl").dataTable( {
		"oTableTools": {
			"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
			"aButtons": [
								{
									"sExtends": "xls",
									"sTitle": str+'  From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,
									"bShowAll": false
								}
							]
						},
		"sDom": 'W T<"clear">lfrtip',
		"bJQueryUI": true,
		"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
		"sPaginationType": "full_numbers",
		"aoColumns": [	{ "sName": "SNo" },
						{ "sName": "Bill Date" },
		                { "sName": "Bill No" },
						{ "sName": "Patient ID" },
						{ "sName": "Episode ID" },
						{ "sName": "Patient Name" },
						{ "sName": "Episode Type" },
						{ "sName": "0% Gross" },
						{ "sName": "Gross" },
						{ "sName": "Cgst" },
						{ "sName": "Sgst" },
						{ "sName": "Gross" },
						{ "sName": "cgst" },
						{ "sName": "Sgst" },
						{ "sName": "Gross" },
						{ "sName": "cgst" },
						{ "sName": "Sgst" },
						{ "sName": "Gross" },
						{ "sName": "cgst" },
						{ "sName": "Sgst" },
						{ "sName": "Total Gross" },
						{ "sName": "Discount Amount" },
						{ "sName": "Bill Amt" },
						{ "sName": "Cgst Amt" },
						{ "sName": "sgst Amt" },
						{ "sName": "Sumofgross" },
						{ "sName": "discountAmt" },
						{ "sName": "netAmt" },
						{ "sName": "totGrossWithGST" }
					 ],
					 "fnFooterCallback" : function(nRow, aaData, iStart,iEnd, aiDisplay) {
					var row = aiDisplay.toString().split(",");
					var zeroGrossAmnt = 0;
					var fiveGrossAmnt = 0;
					var twoFiveCgst = 0;
					var twoFiveSgst = 0;
					var twelveGross = 0;
					var sixCgst = 0;
					var sixSgst = 0;
					var eighteenGross = 0;
					var nineCgst = 0;
					var nineSgst = 0;
					var twoEightGross = 0;
					var fourteenCgst = 0;
					var fourteenSgst = 0;
					var totalGrossWithGst = 0;
					var billAmount = 0;
					var Cgst = 0;
					var sgst = 0;
					var Sumofgross = 0;
					var discountAmt = 0;
					var netAmtt = 0;
					var totGrossWithGST = 0;
					var gross =0;
					if (row.length >= 1 && aiDisplay.toString() != "") {
						for ( var i = 0; i < row.length; i++) {
							zeroGrossAmnt += aaData[row[i]][7] * 1;
							fiveGrossAmnt += aaData[row[i]][8] * 1;
							twoFiveCgst += aaData[row[i]][9] * 1;
							twoFiveSgst += aaData[row[i]][10] * 1;
							twelveGross += aaData[row[i]][11] * 1;
							sixCgst += aaData[row[i]][12] * 1;
							sixSgst += aaData[row[i]][13] * 1;
							eighteenGross += aaData[row[i]][14] * 1;
							nineCgst += aaData[row[i]][15] * 1;
							nineSgst += aaData[row[i]][16] * 1;
							twoEightGross += aaData[row[i]][17] * 1;
							fourteenCgst += aaData[row[i]][18] * 1;
							fourteenSgst += aaData[row[i]][19] * 1;
							totalGrossWithGst += aaData[row[i]][20] * 1;
							gross += aaData[row[i]][21] * 1;
							billAmount += aaData[row[i]][22] * 1;
							Cgst += aaData[row[i]][23] * 1;
							sgst += aaData[row[i]][24] * 1;
							Sumofgross += aaData[row[i]][25] * 1;
							discountAmt += aaData[row[i]][26] * 1;
							netAmtt += aaData[row[i]][27] * 1;
							totGrossWithGST += aaData[row[i]][28] * 1;
							
						}
						document.getElementById("zeroGrossAmnt").innerHTML = zeroGrossAmnt.toFixed(2);
						document.getElementById("zeroGrossAmnt").style.fontWeight = "bold";
						document.getElementById("fiveGrossAmnt").innerHTML = fiveGrossAmnt.toFixed(2);
						document.getElementById("fiveGrossAmnt").style.fontWeight = "bold";
						document.getElementById("twoFiveCgst").innerHTML = twoFiveCgst.toFixed(2);
						document.getElementById("twoFiveCgst").style.fontWeight = "bold";
						document.getElementById("twoFiveSgst").innerHTML = twoFiveSgst.toFixed(2);
						document.getElementById("twoFiveSgst").style.fontWeight = "bold";
						document.getElementById("twelveGross").innerHTML = twelveGross.toFixed(2);
						document.getElementById("twelveGross").style.fontWeight = "bold";
						document.getElementById("sixCgst").innerHTML = sixCgst.toFixed(2);
						document.getElementById("sixCgst").style.fontWeight = "bold";
						document.getElementById("sixSgst").innerHTML = sixSgst.toFixed(2);
						document.getElementById("sixSgst").style.fontWeight = "bold";
						document.getElementById("eighteenGross").innerHTML = eighteenGross.toFixed(2);
						document.getElementById("eighteenGross").style.fontWeight = "bold";
						document.getElementById("nineCgst").innerHTML = nineCgst.toFixed(2);
						document.getElementById("nineCgst").style.fontWeight = "bold";
						document.getElementById("nineSgst").innerHTML = nineSgst.toFixed(2);
						document.getElementById("nineSgst").style.fontWeight = "bold";
						document.getElementById("twoEightGross").innerHTML = twoEightGross.toFixed(2);
						document.getElementById("twoEightGross").style.fontWeight = "bold";
						document.getElementById("fourteenCgst").innerHTML = fourteenCgst.toFixed(2);
						document.getElementById("fourteenCgst").style.fontWeight = "bold";
						document.getElementById("fourteenSgst").innerHTML = fourteenSgst.toFixed(2);
						document.getElementById("fourteenSgst").style.fontWeight = "bold";
						document.getElementById("totalGrossWithGst").innerHTML = totalGrossWithGst.toFixed(2);
						document.getElementById("totalGrossWithGst").style.fontWeight = "bold";
						document.getElementById("Cgst").innerHTML = Cgst.toFixed(2);
						document.getElementById("Cgst").style.fontWeight = "bold";
						document.getElementById("sgst").innerHTML = sgst.toFixed(2);
						document.getElementById("sgst").style.fontWeight = "bold";
						document.getElementById("Sumofgross").innerHTML = Sumofgross.toFixed(2);
						document.getElementById("Sumofgross").style.fontWeight = "bold";
						document.getElementById("discountAmt").innerHTML = discountAmt.toFixed(2);
						document.getElementById("discountAmt").style.fontWeight = "bold";
						document.getElementById("netAmtt").innerHTML = netAmtt.toFixed(2);
						document.getElementById("netAmtt").style.fontWeight = "bold";
						document.getElementById("totGrossWithGST").innerHTML = totGrossWithGST.toFixed(2);
						document.getElementById("totGrossWithGST").style.fontWeight = "bold";
						document.getElementById("gross").innerHTML = gross.toFixed(2);
						document.getElementById("gross").style.fontWeight = "bold";
						document.getElementById("billAmount").innerHTML = billAmount.toFixed(2);
						document.getElementById("billAmount").style.fontWeight = "bold";
					}
				}
	});
}
var str = '';
function IPPharmacyCancellationReportFun(){
	str = 'IP Pharmacy Cancellation Report';
	$("#pdf").live('click',function()
	{	generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#ipPharmacyCancellationTbl','<%=userName%>');
	});
	$("#ipPharmacyCancellationTbl").dataTable( {
		"oTableTools": {
			"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
			"aButtons": [
								{
									"sExtends": "xls",
									"sTitle": str+'  From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,
									"bShowAll": false
								}
							]
						},
		"sDom": 'W T<"clear">lfrtip',
		"bJQueryUI": true,
		"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
		"sPaginationType": "full_numbers",
		"aoColumns": [	{ "sName": "SNo" },
						{ "sName": "patient_id" },
		                { "sName": "patient_name" },
						{ "sName": "episode_id" },
						{ "sName": "admiting Doctor" },
						{ "sName": "material_name" },
						{ "sName": "qty" },
						{ "sName": "genBy" },
						{ "sName": "genDate" },
						{ "sName": "cancelled_by" },
						{ "sName": "cancelled_date" }
					 ]
	});
}
function GRNDisapprovalItemsReport(){
	str = 'GRN Disapproval Items Report';
	$("#pdf").live('click',function()
	{
		generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#GRNDisapprovalItemsReportTbl','<%=userName%>');
	});
		$("#GRNDisapprovalItemsReportTbl").dataTable( {
			"oTableTools": {
				"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
				"aButtons": [
									{
										"sExtends": "xls",
										"sTitle": str+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
										"bShowAll": false
									}
								]
							},
			"sDom": 'W <"clear">lfrtip',
			"bJQueryUI": true,
			"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
			"sPaginationType": "full_numbers",
			"aoColumns": [	{ "sName": "S.No"},
				                { "sName": "GRN Id" },
								{ "sName": "GRN Date" },
								{ "sName": "Invoice No" },
								{ "sName": "Vendor" },
								{ "sName": "Material Group" },
								{ "sName": "Drug Id" },
								{ "sName": "Drug Name" },
								{ "sName": "Batch No" },
								{ "sName": "Tot Qty" },
								{ "sName": "Costing Price" },
								{ "sName": "Amt Without GST" },
								{ "sName": "Disc Amt"},
								{ "sName": "Tot Amt"},
								{ "sName": "MRP"},
								{ "sName": "Expiry Date" },
								{ "sName": "Generated By"},
								{ "sName": "Store"},
								{ "sName": "Location"}
			            ],
				"fnFooterCallback" : function(nRow, aaData, iStart,iEnd, aiDisplay) {
					var row = aiDisplay.toString().split(",");
					var qtyReceived = 0;
					var amount = 0;
					var grossAmount = 0;
					var discountAmt = 0;
					var netAmt = 0;
					var mrp = 0;
					if (row.length >= 1 && aiDisplay.toString() != "") {
						for ( var i = 0; i < row.length; i++) {
							qtyReceived += aaData[row[i]][9] * 1;
							amount += aaData[row[i]][10] * 1;
							grossAmount += aaData[row[i]][11] * 1;
							discountAmt += aaData[row[i]][12] * 1;
							netAmt += aaData[row[i]][13] * 1;
							mrp += aaData[row[i]][14] * 1;
						}
						document.getElementById("qtyReceived").innerHTML = qtyReceived;
						document.getElementById("amount").innerHTML = amount.toFixed(2);
						document.getElementById("grossAmount").innerHTML = grossAmount.toFixed(2);
						document.getElementById("discountAmt").innerHTML = discountAmt.toFixed(2);
						document.getElementById("netAmt").innerHTML = netAmt.toFixed(2);
						document.getElementById("mrp").innerHTML = mrp.toFixed(2);
					}else{
						document.getElementById("qtyReceived").innerHTML = 0;
						document.getElementById("amount").innerHTML = 0;
						document.getElementById("grossAmount").innerHTML = 0;
						document.getElementById("discountAmt").innerHTML = 0;
						document.getElementById("netAmt").innerHTML = 0;
						document.getElementById("mrp").innerHTML = 0;
					}
				}
		});
}
function materialExpiryReport(){
	str = 'Near Expiry Report';
	$("#pdf").live('click',function()
	{
		generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#materialexpiryreportTbl','<%=userName%>');
	});
		$("#materialexpiryreportTbl").dataTable( {
			"oTableTools": {
				"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
				"aButtons": [
									{
										"sExtends": "xls",
										"sTitle": str.toUpperCase()
										+ "  On Date  "
				                        + document.getElementById('frDate').value,
										"bShowAll": false
									}
								]
							},
			"sDom": 'W T<"clear">lfrtip',
			"bJQueryUI": true,
			"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
			"sPaginationType": "full_numbers",
			"aoColumns": [	{ "sName": "material id" },
			                { "sName": "material id" },
							{ "sName": "material id" },
			              	{ "sName": "material name" },
			              	{ "sName": "quantity" },
			              	{ "sName": "mrp" },
			              	{ "sName": "store" },
			              	{ "sName": "location" },
			              	{ "sName": "batchno" },
			              	{ "sName": "production date" },
							{ "sName": "expiry date" },
							{ "sName": "generated by"},
							{ "sName": "generated time" },
						]
		});
 }
 function stockLedgerReportFun(){
	str = 'Stock Ledger Report';
	$("#pdf").live('click',function()
	{
		generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#stockLedgerReportTbl','<%=userName%>');
	});
		$("#stockLedgerReportTbl").dataTable( {
			"oTableTools": {
				"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
				"aButtons": [
									{
										"sExtends": "xls",
										"sTitle": str+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
										"bShowAll": false
									}
								]
							},
			"sDom": 'W T<"clear">lfrtip',
			"bJQueryUI": true,
			"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
			"sPaginationType": "full_numbers",
			"aoColumns": [	{ "sName": "sNo" },
							{ "sName": "date" },
			              	{ "sName": "trn_no" },
			              	{ "sName": "tran_type" },
			              	{ "sName": "Particulars" },
			              	{ "sName": "In_Qty" },
			              	{ "sName": "Out_Qty" },
			              	{ "sName": "On_Hand_Stock" }
			            ]
		});
 }
	function grnReturnReport(){
		str = 'Grn Return Report';
			$("#pdf").live('click',function()
		{
			generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#grnReturnReportTbl','<%=userName%>');
		});
			$("#grnReturnReportTbl").dataTable( {
				"oTableTools": {
					"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
					"aButtons": [
										{
											"sExtends": "xls",
											"sTitle": str+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
											"bShowAll": false
										}
									]
								},
				"sDom": 'W T<"clear">lfrtip',
				"bJQueryUI": true,
				"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
				"sPaginationType": "full_numbers",
				"aoColumns": [	{ "sName": "Id" },
								{ "sName": "po_id" },
								{ "sName": "grn_id" },
								{ "sName": "store_name" },
								{ "sName": "vendor_name" },
								{ "sName": "material_service_sp_id"},
								{ "sName": "material_service_name" },
								{ "sName": "return_amount" },
								{ "sName": "reason_for_return" },
								{ "sName": "generated_by" },
								{ "sName": "generated_time" }
							 ],
							 "fnFooterCallback" : function(nRow, aaData, iStart,iEnd, aiDisplay) {
									var row = aiDisplay.toString().split(",");
									var totalAmount = 0;
									if (row.length >= 1 && aiDisplay.toString() != "") {
										for ( var i = 0; i < row.length; i++) {
											totalAmount += aaData[row[i]][7] * 1;
										}
										document.getElementById("tottAmount").innerHTML = totalAmount.toFixed(2);
									}
								} 
			});
		}
	function GeneralOrderSalesReport(){
		str = 'General Order Sales Report';
			$("#pdf").live('click',function()
		{
			generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#generalOrderSalesReportTbl','<%=userName%>');
		});
			$("#generalOrderSalesReportTbl").dataTable( {
				"oTableTools": {
					"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
					"aButtons": [
										{
											"sExtends": "xls",
											"sTitle": str+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
											"bShowAll": false
										}
									]
								},
				"sDom": 'W T<"clear">lfrtip',
				"bJQueryUI": true,
				"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
				"sPaginationType": "full_numbers",
				"aoColumns": [	{ "sName": "id" },
								{ "sName": "patient_id" },
								{ "sName": "patient_Name" },
								{ "sName": "episode_id" },
								{ "sName": "material_service_sp_id"},
								{ "sName": "material_service_name" },
								{ "sName": "required_qty" },
								{ "sName": "mrp" },
								{ "sName": "total" },
								{ "sName": "batch_no" },
								{ "sName": "exp_date" },
								{ "sName": "generated_time" },
								{ "sName": "generated_by" }
							 ],
                               "fnFooterCallback" : function(nRow, aaData, iStart,iEnd, aiDisplay) {
									var row = aiDisplay.toString().split(",");
									var totalAmount = 0;
									if (row.length >= 1 && aiDisplay.toString() != "") {
										for ( var i = 0; i < row.length; i++) {
											totalAmount += aaData[row[i]][8] * 1;
										}
										document.getElementById("totalAmount").innerHTML = totalAmount.toFixed(2);
										
									}
								}								 
			});
		}
	function grnSummaryReport() {			
		str = 'Grn Summary Report';
		$("#pdf").live('click',function()
		{
			generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#grnSummaryReportTbl','<%=userName%>');
		});
				$("#grnSummaryReportTbl").dataTable( {
				"oTableTools": {
					"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
					"aButtons": [
										{
											"sExtends": "xls",
											"sTitle": str+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
											"bShowAll": false
										}
									]
								},
								"sDom": 'W T<"clear">lfrtip',
								"bJQueryUI": true,
								"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
								"sPaginationType": "full_numbers",
								"aoColumns": [	{  "sName": "Id",
												"bSearchable": true,
												"bSortable": true,
												"bVisible": true },
											{ "sName": "poId" },
											{ "sName": "vendorName" },
											{ "sName": "store" },
											{ "sName": "challanNo" },
											{ "sName": "amount" },
											{ "sName": "genBy" },
											{ "sName": "genDateTime" ,bSortable:false}
											
										  ],
										  "fnFooterCallback" : function(nRow, aaData, iStart,iEnd, aiDisplay) {
												var row = aiDisplay.toString().split(",");
												var totalAmount = 0;
												if (row.length >= 1 && aiDisplay.toString() != "") {
													for ( var i = 0; i < row.length; i++) {
														totalAmount += aaData[row[i]][5] * 1;
													}
													document.getElementById("totalAmount").innerHTML = totalAmount.toFixed(2);					
												}
											}
						});			  
		}
	function productInOutwardReport(){
		str = 'Product Inward Outward Report';
		$("#pdf").live('click',function()
		{
			generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#productInwardOutwardReportTbl','<%=userName%>');
		});
			$("#productInwardOutwardReportTbl").dataTable( {
				"oTableTools": {
					"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
					"aButtons": [
										{
											"sExtends": "xls",
											"sTitle": str+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
											"bShowAll": false
										}
									]
								},
				"sDom": 'W T<"clear">lfrtip',
				"bJQueryUI": true,
				"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
				"sPaginationType": "full_numbers",
				"aoColumns": [	
								{ "sName": "sno" },
								{ "sName": "Material Name" },
				              	{ "sName": "Transaction No" },
				              	{ "sName": "Date" },
				              	{ "sName": "Invoice/Patient Name" },
				              	{ "sName": "Vendor/Store" },
				              	{ "sName": "Quantity" },
				              	{ "sName": "Cost Price" },
				              	{ "sName": "Amount" },
								{ "sName": "MRP" }
								
							]
			});
	 }	
function grnSummaryReport() {			
	str = 'Grn Summary Report';
	$("#pdf").live('click',function()
	{
		generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#grnSummaryReportTbl','<%=userName%>');
	});
			$("#grnSummaryReportTbl").dataTable( {
			"oTableTools": {
				"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
				"aButtons": [
									{
										"sExtends": "xls",
										"sTitle": str+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
										"bShowAll": false
									}
								]
							},
							"sDom": 'W T<"clear">lfrtip',
							"bJQueryUI": true,
							"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
							"sPaginationType": "full_numbers",
							"aoColumns": [	{  "sName": "Id",
											"bSearchable": true,
											"bSortable": true,
											"bVisible": true },
										{ "sName": "poId" },
										{ "sName": "vendorName" },
										{ "sName": "store" },
										{ "sName": "challanNo" },
										{ "sName": "amount" },
										{ "sName": "genBy" },
										{ "sName": "genDateTime" ,bSortable:false}
										
									  ],
									  "fnFooterCallback" : function(nRow, aaData, iStart,iEnd, aiDisplay) {
											var row = aiDisplay.toString().split(",");
											var totalAmount = 0;
											if (row.length >= 1 && aiDisplay.toString() != "") {
												for ( var i = 0; i < row.length; i++) {
													totalAmount += aaData[row[i]][5] * 1;
												}
												document.getElementById("totalAmount").innerHTML = totalAmount.toFixed(2);					
											}
										}
					});			  
	}
function DoctorWiseSummaryReport(){
	str = 'Doctor Wise Summary Report';
	$("#pdf").live('click',function()
	{
		generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#DoctorWiseSummaryReportTbl','<%=userName%>');
	});
		$("#DoctorWiseSummaryReportTbl").dataTable( {
			"oTableTools": {
				"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
				"aButtons": [
									{
										"sExtends": "xls",
										"sTitle": str+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
										"bShowAll": false
									}
								]
							},
			"sDom": 'W <"clear">lfrtip',
			"bJQueryUI": true,
			"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
			"sPaginationType": "full_numbers",
			"aoColumns": [	
				                { "sName": "Doctor" },
								{ "sName": "Amount" }
								
			            ],
						"fnFooterCallback": function ( nRow, aaData, iStart, iEnd, aiDisplay ) {
				var row	=	aiDisplay.toString().split(",");
				var totalAmount = 0;
				if(row.length>=1 && aiDisplay.toString()!=""){
					for ( var i=0 ; i<row.length; i++ )
					{	
						totalAmount += aaData[row[i]][1]*1;
					}
					
					document.getElementById("totalAmou").innerHTML=totalAmount.toFixed(2);
				}else{
					document.getElementById("totalAmou").innerHTML=0;
				}
						}
			  }	);
		}
	function PharmacySaleReport(){
		str = 'Pharmacy Sale Report';
			$("#pdf").live('click',function()
		{
			generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#pharmacySaleReportTbl','<%=userName%>');
		});
			
			$("#pharmacySaleReportTbl").dataTable( {
				"oTableTools": {
					"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
					"aButtons": [
										{
											"sExtends": "xls",
											"sTitle": "Pharmacy Sale Report"+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
											"bShowAll": false
										}
									]
								},
				"sDom": 'W T<"clear">lfrtip',
				"bJQueryUI": true,
				"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
				"sPaginationType": "full_numbers",
				"aoColumns": [	{ "sName": "SNo" },
								{ "sName": "patient_id" },
								{ "sName": "patient_name" },
								{ "sName": "practitioner" },
								{ "sName": "department" },
								{ "sName": "material_desc" },
								{ "sName": "quantity" },
								{ "sName": "total_amount" },
								{ "sName": "generic_name" },
								{ "sName": "batch_no" },
								{ "sName": "nursing_station" },
								{ "sName": "floor" },
								{ "sName": "date" },
								{ "sName": "generated_by" }
							 ],
								"fnFooterCallback" : function(nRow, aaData, iStart,iEnd, aiDisplay) {
									var row = aiDisplay.toString().split(",");
									var totSaleAmt	 = 0;
									var totQuantity  = 0;
									if (row.length >= 1 && aiDisplay.toString() != "") {
										for ( var i = 0; i < row.length; i++) {
											totQuantity  += aaData[row[i]][6] * 1;
											totSaleAmt   += aaData[row[i]][7] * 1;
										}
										document.getElementById("totQuantity").innerHTML = totQuantity;
										document.getElementById("totSaleAmt").innerHTML  = totSaleAmt.toFixed(2);
									}
								}
			});
							 
		}
	function itemWiseReturnReport(){
		str = 'Item Wise Return Report';
			$("#pdf").live('click',function()
		{
			generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#itemWiseReturnReportTbl','<%=userName%>');
		});
			$("#itemWiseReturnReportTbl").dataTable( {
				"oTableTools": {
					"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
					"aButtons": [
										{
											"sExtends": "xls",
											"sTitle": str+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
											"bShowAll": false
										}
									]
								},
				"sDom": 'W T<"clear">lfrtip',
				"bJQueryUI": true,
				"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
				"sPaginationType": "full_numbers",
				"aoColumns": [	{ "sName": "sno" },
								{ "sName": "returned_id" },
								{ "sName": "store_name" },
								{ "sName": "vendor_name" },
								{ "sName": "material_service_sp_id"},
								{ "sName": "material_service_name" },
								{ "sName": "return_quantity" },
								{ "sName": "return_amount" },
								{ "sName": "reason_for_return" },
								{ "sName": "generated_by" },
								{ "sName": "generated_time" }
							],
						"fnFooterCallback" : function(nRow, aaData, iStart,iEnd, aiDisplay) {
							var row = aiDisplay.toString().split(",");
							var totalAmount = 0;
							if (row.length >= 1 && aiDisplay.toString() != "") {
								for ( var i = 0; i < row.length; i++) {
									totalAmount += aaData[row[i]][7] * 1;
								}
								document.getElementById("totAmountForitem").innerHTML = totalAmount.toFixed(2);
								
							}
						}
			});
		}
			function GSTPharmacySummaryReportFun(){
			str = 'GST Pharmacy Summary Report ';
			$("#pdf").live('click',function()
			{
				generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#GSTPharmacySummaryReportTbl','<%=userName%>');
			});
				$("#GSTPharmacySummaryReportTbl").dataTable( {
					"oTableTools": {
						"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
						"aButtons": [
											{
												"sExtends": "xls",
												"sTitle": str+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
												"bShowAll": false
											}
										]
									},
					"sDom": 'W T<"clear">lfrtip',
					"bJQueryUI": true,
					"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
					"sPaginationType": "full_numbers",
					"aoColumns": [	{ "sName": "sNo" },{ "sName": "billDate" },{ "sName": "billNo" },
									{ "sName": "pat_id" },
									{ "sName": "episode_id" },
									{ "sName": "pat_name" },
									{ "sName": "payer" },
									{ "sName": "HSN_Code" },
					              	{ "sName": "mat_id" },
					              	{ "sName": "mat_desc" },
					              	{ "sName": "form_of_dosage" },
					              	{ "sName": "Store" },
					              	{ "sName": "tot_Qty" },
					              	{ "sName": "tot_val" },
					              	{ "sName": "tax_val" },
					              	{ "sName": "cgst_per" },
					              	{ "sName": "cgst_amt" },
					              	{ "sName": "sgst_per" },
					              	{ "sName": "sgst_amt" },
					              	{ "sName": "igst_per" },
					              	{ "sName": "igst_amt" }
					            ],
						"fnFooterCallback" : function(nRow, aaData, iStart,iEnd, aiDisplay) {
							var row = aiDisplay.toString().split(",");
							var totAmnt = 0;
							var taxAmnt = 0;
							var cgAmnt = 0;
							var sgAmnt = 0;
							var igAmnt = 0;
							var qty = 0;
							if (row.length >= 1 && aiDisplay.toString() != "") {
								for ( var i = 0; i < row.length; i++) {
									qty += aaData[row[i]][11] * 1;
									totAmnt += aaData[row[i]][19] * 1;
									taxAmnt += aaData[row[i]][12] * 1;
									cgAmnt += aaData[row[i]][14] * 1;
									sgAmnt += aaData[row[i]][16] * 1;
									igAmnt += aaData[row[i]][18] * 1;
								}
								document.getElementById("totQty").innerHTML = qty.toFixed(2);
								document.getElementById("totAmnt").innerHTML = totAmnt.toFixed(2);
								document.getElementById("taxAmnt").innerHTML = taxAmnt.toFixed(2);
								document.getElementById("cgAmnt").innerHTML = cgAmnt.toFixed(2);
								document.getElementById("sgAmnt").innerHTML = sgAmnt.toFixed(2);
								document.getElementById("igAmnt").innerHTML = igAmnt.toFixed(2);
								}
						}	
									});	
				}
	
function category(value){
	if(value=="MaterialExpiryReport"){
		cancelMandatory();
		document.getElementById('fromDateLbl').style.display	=	"none";
		document.getElementById('fromDateTxt').style.display		=	"none";
		document.getElementById('toDateLbl').style.display	=	"none";
		document.getElementById('toDateTxt').style.display		=	"none";
		document.getElementById('store').style.display	    =	"none";
		document.getElementById('stockLedgerRow').style.display	=	"none";
		document.getElementById('grnStoreId').style.display	    =	"none";
		document.getElementById('noofDaysLbl').style.display	=	"none";
		document.getElementById('noofDaysTxt').style.display	=	"none";
		document.getElementById('fastMovableRow').style.display	=	"none";
		document.getElementById('episodeIdTxt').style.display	=	"none";
		document.getElementById('vdFrom').style.display	    =	"table-cell";
		document.getElementById('vFrom').style.display		=	"table-cell";
		document.getElementById('vdTo').style.display	    =	"table-cell";
		document.getElementById('vTo').style.display		=	"table-cell";
		document.getElementById('directExcel').style.display=	"table-cell";
		document.getElementById('DocWise').style.display	    =	"none";
		dynCalendar();

	}else if(value=="TotalPharmacyissueitemforIpd"){					
		document.getElementById('fromDateLbl').style.display	    =	"none";
		document.getElementById('fromDateTxt').style.display	    =	"none";
		document.getElementById('toDateLbl').style.display	        =	"none";
		document.getElementById('toDateTxt').style.display	        =	"none";					
		document.getElementById('episodeIdTxt').style.display	    =	"block";
		document.getElementById('vdFrom').style.display	    =	"none";
		document.getElementById('vFrom').style.display		=	"none";
		document.getElementById('vdTo').style.display	    =	"none";
		document.getElementById('vTo').style.display		=	"none";
		document.getElementById('DocWise').style.display	    =	"none";
	}else if(value=="StockLedgerReport"){
		document.getElementById('stockLedgerRow').style.display	=	"table-row";
		document.getElementById('store').style.display	    =	"none";
		document.getElementById('grnStoreId').style.display	    =	"none";
		document.getElementById('noofDaysLbl').style.display	=	"none";
		document.getElementById('noofDaysTxt').style.display	=	"none";
		document.getElementById('fastMovableRow').style.display	=	"none";
		document.getElementById('GSTPharmacySummaryRow').style.display	=	"none";
		document.getElementById('episodeIdTxt').style.display	=	"none";
		$('#matname').append("<span class='mandatory'>*</span>");
		$('#materialDesc').addClass("validate[required]");
		$('#materialId').addClass("validate[required]");
		document.getElementById('vdFrom').style.display	    =	"none";
		document.getElementById('vFrom').style.display		=	"none";
		document.getElementById('vdTo').style.display	    =	"none";
		document.getElementById('vTo').style.display		=	"none";
		document.getElementById('fromDateLbl').style.display	    =	"table-cell";
		document.getElementById('fromDateTxt').style.display	    =	"table-cell";
		document.getElementById('toDateLbl').style.display	        =	"table-cell";
		document.getElementById('toDateTxt').style.display	        =	"table-cell";	
		document.getElementById('DocWise').style.display	    =	"none";
	}else if(value=="GRNReport"|| value=="GRNReportWithGst"){
		document.getElementById('grnStoreId').style.display	    =	"table-row";
		document.getElementById('store').style.display	    =	"none";
		document.getElementById('stockLedgerRow').style.display	=	"none";
		document.getElementById('noofDaysLbl').style.display	=	"none";
		document.getElementById('noofDaysTxt').style.display	=	"none";
		document.getElementById('fastMovableRow').style.display	=	"none";
		document.getElementById('directExcel').style.display=	"table-cell";
		document.getElementById('GSTPharmacySummaryRow').style.display	=	"none";
		document.getElementById('episodeIdTxt').style.display	=	"none";
		$('#fromDate').datepicker('option', 'minDate', '18/03/2016');
		document.getElementById('vdFrom').style.display	    =	"none";
		document.getElementById('vFrom').style.display		=	"none";
		document.getElementById('vdTo').style.display	    =	"none";
		document.getElementById('vTo').style.display		=	"none";
		document.getElementById('fromDateLbl').style.display	    =	"table-cell";
		document.getElementById('fromDateTxt').style.display	    =	"table-cell";
		document.getElementById('toDateLbl').style.display	        =	"table-cell";
		document.getElementById('toDateTxt').style.display	        =	"table-cell";
		document.getElementById('DocWise').style.display	    =	"none";
	}else if(value=="ProductInwardOutwardReport"){
		document.getElementById('grnStoreId').style.display	    =	"table-row";
		document.getElementById('store').style.display	    =	"none";
		document.getElementById('stockLedgerRow').style.display	=	"none";
		document.getElementById('noofDaysLbl').style.display	=	"none";
		document.getElementById('noofDaysTxt').style.display	=	"none";
		document.getElementById('fastMovableRow').style.display	=	"none";
		document.getElementById('GSTPharmacySummaryRow').style.display	=	"none";
		document.getElementById('episodeIdTxt').style.display	=	"none";
		document.getElementById('directExcel').style.display=	"table-cell";
		$('#fromDate').datepicker('option', 'minDate', '18/03/2016');
		document.getElementById('vdFrom').style.display	    =	"none";
		document.getElementById('vFrom').style.display		=	"none";
		document.getElementById('vdTo').style.display	    =	"none";
		document.getElementById('vTo').style.display		=	"none";
		document.getElementById('fromDateLbl').style.display	    =	"table-cell";
		document.getElementById('fromDateTxt').style.display	    =	"table-cell";
		document.getElementById('toDateLbl').style.display	        =	"table-cell";
		document.getElementById('toDateTxt').style.display	        =	"table-cell";	
		document.getElementById('DocWise').style.display	    =	"none";
	}else if(value=="ItemWiseGoodsIssueReport"){
		document.getElementById('grnStoreId').style.display	    =	"none";
		document.getElementById('stockLedgerRow').style.display	=	"table-row";
		document.getElementById('store').style.display	    	=	"none";
		document.getElementById('noofDaysLbl').style.display	=	"none";
		document.getElementById('noofDaysTxt').style.display	=	"none";
		document.getElementById('fastMovableRow').style.display	=	"none";
		document.getElementById('episodeIdTxt').style.display	=	"none";
		document.getElementById('directExcel').style.display=	"table-cell";
		document.getElementById('GSTPharmacySummaryRow').style.display	=	"none";
		$('#fromDate').datepicker('option', 'minDate', '18/03/2016');
		document.getElementById('fromDateLbl').style.display	    =	"table-cell";
		document.getElementById('fromDateTxt').style.display	    =	"table-cell";
		document.getElementById('toDateLbl').style.display	        =	"table-cell";
		document.getElementById('toDateTxt').style.display	        =	"table-cell";
		document.getElementById('vdFrom').style.display	    =	"none";
		document.getElementById('vFrom').style.display		=	"none";
		document.getElementById('vdTo').style.display	    =	"none";
		document.getElementById('vTo').style.display		=	"none";
		document.getElementById('DocWise').style.display	    =	"none";
	}else if(value=="NonMovableStockReport"){
		document.getElementById('grnStoreId').style.display	    =	"table-row";
		document.getElementById('noofDaysLbl').style.display	    =	"table-row";
		document.getElementById('noofDaysTxt').style.display	    =	"table-row";
		document.getElementById('store').style.display	    =	"none";
		document.getElementById('stockLedgerRow').style.display	=	"none";
		document.getElementById('fastMovableRow').style.display	=	"none";
		document.getElementById('episodeIdTxt').style.display	=	"none";
		document.getElementById('directExcel').style.display=	"table-cell";
		document.getElementById('GSTPharmacySummaryRow').style.display	=	"none";
		document.getElementById('vdFrom').style.display	    =	"none";
		document.getElementById('vFrom').style.display		=	"none";
		document.getElementById('vdTo').style.display	    =	"none";
		document.getElementById('vTo').style.display		=	"none";
		document.getElementById('fromDateLbl').style.display	    =	"table-cell";
		document.getElementById('fromDateTxt').style.display	    =	"table-cell";
		document.getElementById('toDateLbl').style.display	        =	"table-cell";
		document.getElementById('toDateTxt').style.display	        =	"table-cell";	
		document.getElementById('DocWise').style.display	    =	"none";
		//$('#fromDate').datepicker('option', 'minDate', '18/03/2016');
	}
	else if(value=="GeneralOrderSalesReport"){
		document.getElementById('store').style.display	    =	"table-row";
		document.getElementById('grnStoreId').style.display	    =	"none";
		document.getElementById('stockLedgerRow').style.display	=	"none";
		document.getElementById('noofDaysLbl').style.display	=	"none";
		document.getElementById('noofDaysTxt').style.display	=	"none";
		document.getElementById('fastMovableRow').style.display	=	"none";
		document.getElementById('episodeIdTxt').style.display	=	"none";
		document.getElementById('directExcel').style.display=	"table-cell";
		document.getElementById('GSTPharmacySummaryRow').style.display	=	"none";
		document.getElementById('vdFrom').style.display	    =	"none";
		document.getElementById('vFrom').style.display		=	"none";
		document.getElementById('vdTo').style.display	    =	"none";
		document.getElementById('vTo').style.display		=	"none";
		document.getElementById('fromDateLbl').style.display	    =	"table-cell";
		document.getElementById('fromDateTxt').style.display	    =	"table-cell";
		document.getElementById('toDateLbl').style.display	        =	"table-cell";
		document.getElementById('toDateTxt').style.display	        =	"table-cell";
		document.getElementById('DocWise').style.display	    =	"none";
	}else if(value=="FastMovableItemReport"){
		document.getElementById('fastMovableRow').style.display	=	"table-row";document.getElementById('stockLedgerRow').style.display	=	"none";
		document.getElementById('store').style.display	    	=	"none";document.getElementById('grnStoreId').style.display	    =	"none";document.getElementById('noofDaysLbl').style.display	=	"none";document.getElementById('noofDaysTxt').style.display	=	"none";document.getElementById('episodeIdTxt').style.display	=	"none";document.getElementById('directExcel').style.display=	"table-cell";document.getElementById('GSTPharmacySummaryRow').style.display	=	"none";document.getElementById('vdFrom').style.display	    =	"none";document.getElementById('vFrom').style.display		=	"none";document.getElementById('vdTo').style.display	    =	"none";document.getElementById('vTo').style.display		=	"none";document.getElementById('DocWise').style.display	    =	"none";document.getElementById('fromDateLbl').style.display	    =	"table-cell";document.getElementById('fromDateTxt').style.display	    =	"table-cell";document.getElementById('toDateLbl').style.display	        =	"table-cell";document.getElementById('toDateTxt').style.display	        =	"table-cell";	
	}else if(value=="PharmacySaleReport"){
		document.getElementById('stockLedgerRow').style.display	=	"table-row";
		$('.stockLedgercolumn span').remove();
		$('#storeId').removeClass("validate[required]");
		$('#storeId').addClass("validate[optional]");
		document.getElementById('store').style.display	    	=	"none";
		document.getElementById('grnStoreId').style.display	    =	"none";
		document.getElementById('noofDaysLbl').style.display	=	"none";
		document.getElementById('noofDaysTxt').style.display	=	"none";
		document.getElementById('fastMovableRow').style.display	=	"none";
		document.getElementById('episodeIdTxt').style.display	=	"none";
		document.getElementById('directExcel').style.display=	"table-cell";
		document.getElementById('GSTPharmacySummaryRow').style.display	=	"none";
		document.getElementById('vdFrom').style.display	    =	"none";
		document.getElementById('vFrom').style.display		=	"none";
		document.getElementById('vdTo').style.display	    =	"none";
		document.getElementById('fromDateLbl').style.display	    =	"table-cell";
		document.getElementById('fromDateTxt').style.display	    =	"table-cell";
		document.getElementById('toDateLbl').style.display	        =	"table-cell";
		document.getElementById('toDateTxt').style.display	        =	"table-cell";	
		document.getElementById('DocWise').style.display	    =	"none";
		document.getElementById('vTo').style.display		=	"none";
	}else if(value=="GSTPharmacySummaryReport"){
		document.getElementById('GSTPharmacySummaryRow').style.display	=	"table-row";
		document.getElementById('directExcel').style.display=	"table-cell";
		document.getElementById('stockLedgerRow').style.display	=	"none";
		document.getElementById('grnStoreId').style.display	    =	"none";
		document.getElementById('fastMovableRow').style.display	=	"none";
		document.getElementById('noofDaysLbl').style.display	=	"none";
		document.getElementById('noofDaysTxt').style.display	=	"none";
		document.getElementById('vdFrom').style.display	    =	"none";
		document.getElementById('vFrom').style.display		=	"none";
		document.getElementById('vdTo').style.display	    =	"none";
		document.getElementById('fromDateLbl').style.display	    =	"table-cell";
		document.getElementById('fromDateTxt').style.display	    =	"table-cell";
		document.getElementById('toDateLbl').style.display	        =	"table-cell";
		document.getElementById('toDateTxt').style.display	        =	"table-cell";	
		document.getElementById('DocWise').style.display	    =	"none";
		document.getElementById('vTo').style.display		=	"none";
	}else if(value=="retailSalesReport"){
		document.getElementById('directExcel').style.display	=	"table-cell";
		document.getElementById('GSTPharmacySummaryRow').style.display	=	"none";
		document.getElementById('episodeIdTxt').style.display	=	"none";
		document.getElementById('vdFrom').style.display	    =	"none";
		document.getElementById('vFrom').style.display		=	"none";
		document.getElementById('vdTo').style.display	    =	"none";
		document.getElementById('vTo').style.display		=	"none";
		document.getElementById('fromDateLbl').style.display	    =	"table-cell";
		document.getElementById('fromDateTxt').style.display	    =	"table-cell";
		document.getElementById('toDateLbl').style.display	        =	"table-cell";
		document.getElementById('toDateTxt').style.display	        =	"table-cell";	
		document.getElementById('DocWise').style.display	    =	"none";
	}else if(value=="ipdDispndDetailedReport"){
		document.getElementById('store').style.display	    =	"none";
		document.getElementById('grnStoreId').style.display	    =	"none";
		document.getElementById('directExcel').style.display	=	"table-cell";
		document.getElementById('GSTPharmacySummaryRow').style.display	=	"none";
		document.getElementById('episodeIdTxt').style.display	=	"none";
		document.getElementById('vdFrom').style.display	    =	"none";
		document.getElementById('vFrom').style.display		=	"none";
		document.getElementById('vdTo').style.display	    =	"none";
		document.getElementById('vTo').style.display		=	"none";
		document.getElementById('fromDateLbl').style.display	    =	"table-cell";
		document.getElementById('fromDateTxt').style.display	    =	"table-cell";
		document.getElementById('toDateLbl').style.display	        =	"table-cell";
		document.getElementById('toDateTxt').style.display	        =	"table-cell";
		document.getElementById('DocWise').style.display	    =	"none";
	}else if(value=="opdRetailReturnsDrugReport"){
		document.getElementById('directExcel').style.display	=	"table-cell";
		document.getElementById('GSTPharmacySummaryRow').style.display	=	"none";
		document.getElementById('store').style.display	    	=	"none";
		document.getElementById('episodeIdTxt').style.display	=	"none";
		document.getElementById('vdFrom').style.display	    =	"none";
		document.getElementById('vFrom').style.display		=	"none";
		document.getElementById('vdTo').style.display	    =	"none";
		document.getElementById('vTo').style.display		=	"none";
		document.getElementById('fromDateLbl').style.display	    =	"table-cell";
		document.getElementById('fromDateTxt').style.display	    =	"table-cell";
		document.getElementById('toDateLbl').style.display	        =	"table-cell";
		document.getElementById('toDateTxt').style.display	        =	"table-cell";
		document.getElementById('DocWise').style.display	    =	"none";			
	}else if(value=="ipdRetailReturnsDrugReport"){
		document.getElementById('directExcel').style.display	=	"table-cell";
		document.getElementById('GSTPharmacySummaryRow').style.display	=	"none";
		document.getElementById('store').style.display	    	=	"none";
		document.getElementById('episodeIdTxt').style.display	=	"none";
		document.getElementById('vdFrom').style.display	    =	"none";
		document.getElementById('vFrom').style.display		=	"none";
		document.getElementById('vdTo').style.display	    =	"none";
		document.getElementById('vTo').style.display		=	"none";
		document.getElementById('fromDateLbl').style.display	    =	"table-cell";
		document.getElementById('fromDateTxt').style.display	    =	"table-cell";
		document.getElementById('toDateLbl').style.display	        =	"table-cell";
		document.getElementById('toDateTxt').style.display	        =	"table-cell";	
		document.getElementById('DocWise').style.display	    =	"none";
	}else if(value=="opdPrescVsDisp"){
		document.getElementById('directExcel').style.display	=	"table-cell";
		document.getElementById('GSTPharmacySummaryRow').style.display	=	"none";
		document.getElementById('store').style.display	    	=	"none";
		document.getElementById('episodeIdTxt').style.display	=	"none";
		document.getElementById('vdFrom').style.display	    =	"none";
		document.getElementById('vFrom').style.display		=	"none";
		document.getElementById('vdTo').style.display	    =	"none";
		document.getElementById('fromDateLbl').style.display	    =	"table-cell";
		document.getElementById('fromDateTxt').style.display	    =	"table-cell";
		document.getElementById('toDateLbl').style.display	        =	"table-cell";
		document.getElementById('toDateTxt').style.display	        =	"table-cell";	
		document.getElementById('DocWise').style.display	    =	"none";
		document.getElementById('vTo').style.display		=	"none";
	}else if(value=="ipdPrescVsDisp"){
		document.getElementById('directExcel').style.display	=	"table-cell";
		document.getElementById('GSTPharmacySummaryRow').style.display	=	"none";
		document.getElementById('episodeIdTxt').style.display	=	"none";
		document.getElementById('vdFrom').style.display	    =	"none";
		document.getElementById('vFrom').style.display		=	"none";
		document.getElementById('vdTo').style.display	    =	"none";
		document.getElementById('vTo').style.display		=	"none";
		document.getElementById('fromDateLbl').style.display	    =	"table-cell";
		document.getElementById('fromDateTxt').style.display	    =	"table-cell";
		document.getElementById('toDateLbl').style.display	        =	"table-cell";
		document.getElementById('toDateTxt').style.display	        =	"table-cell";
		document.getElementById('DocWise').style.display	    =	"none";
	}else if(value=="ipdDispndReport"){
		document.getElementById('directExcel').style.display	=	"table-cell";
		document.getElementById('GSTPharmacySummaryRow').style.display	=	"none";
		document.getElementById('store').style.display	    	=	"none";
		document.getElementById('episodeIdTxt').style.display	=	"none";
		document.getElementById('vdFrom').style.display	    =	"none";
		document.getElementById('vFrom').style.display		=	"none";
		document.getElementById('vdTo').style.display	    =	"none";
		document.getElementById('vTo').style.display		=	"none";
		document.getElementById('fromDateLbl').style.display	    =	"table-cell";
		document.getElementById('fromDateTxt').style.display	    =	"table-cell";
		document.getElementById('toDateLbl').style.display	        =	"table-cell";
		document.getElementById('toDateTxt').style.display	        =	"table-cell";
		document.getElementById('DocWise').style.display	    =	"none";
	}else if(value=="opdDispndReport"){
		document.getElementById('directExcel').style.display	=	"table-cell";
		document.getElementById('GSTPharmacySummaryRow').style.display	=	"none";
		document.getElementById('episodeIdTxt').style.display	=	"none";
		document.getElementById('vdFrom').style.display	    =	"none";
		document.getElementById('vFrom').style.display		=	"none";
		document.getElementById('vdTo').style.display	    =	"none";
		document.getElementById('vTo').style.display		=	"none";
		document.getElementById('fromDateLbl').style.display	    =	"table-cell";
		document.getElementById('fromDateTxt').style.display	    =	"table-cell";
		document.getElementById('toDateLbl').style.display	        =	"table-cell";
		document.getElementById('toDateTxt').style.display	        =	"table-cell";
		document.getElementById('DocWise').style.display	    =	"none";
	}else if(value=="opdDispndDetailedReport"){
		document.getElementById('directExcel').style.display	=	"table-cell";

		document.getElementById('GSTPharmacySummaryRow').style.display	=	"none";
		document.getElementById('episodeIdTxt').style.display	=	"none";
		 document.getElementById('vdFrom').style.display	    =	"none";
			document.getElementById('vFrom').style.display		=	"none";
			document.getElementById('vdTo').style.display	    =	"none";
			document.getElementById('vTo').style.display		=	"none";
			document.getElementById('fromDateLbl').style.display	    =	"table-cell";
			document.getElementById('fromDateTxt').style.display	    =	"table-cell";
			document.getElementById('toDateLbl').style.display	        =	"table-cell";
			document.getElementById('toDateTxt').style.display	        =	"table-cell";
				document.getElementById('DocWise').style.display	    =	"none";
	}else if(value=="opdDrugsPending"){
		document.getElementById('directExcel').style.display	=	"table-cell";
		 document.getElementById('vdFrom').style.display	    =	"none";
			document.getElementById('vFrom').style.display		=	"none";
			document.getElementById('vdTo').style.display	    =	"none";
			document.getElementById('vTo').style.display		=	"none";
			document.getElementById('fromDateLbl').style.display	    =	"table-cell";
			document.getElementById('fromDateTxt').style.display	    =	"table-cell";
			document.getElementById('toDateLbl').style.display	        =	"table-cell";
			document.getElementById('toDateTxt').style.display	        =	"table-cell";	
		document.getElementById('GSTPharmacySummaryRow').style.display	=	"none";
		document.getElementById('episodeIdTxt').style.display	=	"none";
		document.getElementById('DocWise').style.display	    =	"none";

	}else if(value=="ipdDrugsPending"){
		document.getElementById('directExcel').style.display	=	"table-cell";
		document.getElementById('vdFrom').style.display	    =	"none";
		document.getElementById('vFrom').style.display		=	"none";
		document.getElementById('vdTo').style.display	    =	"none";
		document.getElementById('vTo').style.display		=	"none";
		document.getElementById('fromDateLbl').style.display	    =	"table-cell";
		document.getElementById('fromDateTxt').style.display	    =	"table-cell";
		document.getElementById('toDateLbl').style.display	        =	"table-cell";
		document.getElementById('toDateTxt').style.display	        =	"table-cell";	
		document.getElementById('GSTPharmacySummaryRow').style.display	=	"none";
		document.getElementById('episodeIdTxt').style.display	=	"none";
		document.getElementById('DocWise').style.display	    =	"none";

	}else if(value=="opdDiscountSalesReport"){
		document.getElementById('directExcel').style.display	=	"table-cell";
		document.getElementById('GSTPharmacySummaryRow').style.display	=	"none";
		document.getElementById('episodeIdTxt').style.display	=	"none";
		document.getElementById('vdFrom').style.display	    =	"none";
		document.getElementById('vFrom').style.display		=	"none";
		document.getElementById('vdTo').style.display	    =	"none";
		document.getElementById('vTo').style.display		=	"none";
		document.getElementById('fromDateLbl').style.display	    =	"table-cell";
		document.getElementById('fromDateTxt').style.display	    =	"table-cell";
		document.getElementById('toDateLbl').style.display	        =	"table-cell";
		document.getElementById('toDateTxt').style.display	        =	"table-cell";	
		document.getElementById('DocWise').style.display	    =	"none";
	}else if(value=="retailPrescriptionReport"){
		document.getElementById('directExcel').style.display	=	"table-cell";
		document.getElementById('vdFrom').style.display	    =	"none";
		document.getElementById('vFrom').style.display		=	"none";
		document.getElementById('vdTo').style.display	    =	"none";
		document.getElementById('vTo').style.display		=	"none";
		document.getElementById('fromDateLbl').style.display	    =	"table-cell";
		document.getElementById('fromDateTxt').style.display	    =	"table-cell";
		document.getElementById('toDateLbl').style.display	        =	"table-cell";
		document.getElementById('toDateTxt').style.display	        =	"table-cell";	
		document.getElementById('GSTPharmacySummaryRow').style.display	=	"none";
		document.getElementById('episodeIdTxt').style.display	=	"none";
		document.getElementById('DocWise').style.display	    =	"none";

	}else if(value=="opdRetailReturnsBillReport"){
		document.getElementById('directExcel').style.display	=	"table-cell";
		document.getElementById('vdFrom').style.display	    =	"none";
		document.getElementById('vFrom').style.display		=	"none";
		document.getElementById('vdTo').style.display	    =	"none";
		document.getElementById('vTo').style.display		=	"none";
		document.getElementById('fromDateLbl').style.display	    =	"table-cell";
		document.getElementById('fromDateTxt').style.display	    =	"table-cell";
		document.getElementById('toDateLbl').style.display	        =	"table-cell";
		document.getElementById('toDateTxt').style.display	        =	"table-cell";	
		document.getElementById('GSTPharmacySummaryRow').style.display	=	"none";
		document.getElementById('episodeIdTxt').style.display	=	"none";
		document.getElementById('DocWise').style.display	    =	"none";

	}else if(value=="retailDiscountSalesReport"){
		document.getElementById('directExcel').style.display	=	"table-cell";
		document.getElementById('vdFrom').style.display	    =	"none";
		document.getElementById('vFrom').style.display		=	"none";
		document.getElementById('vdTo').style.display	    =	"none";
		document.getElementById('vTo').style.display		=	"none";
		document.getElementById('fromDateLbl').style.display	    =	"table-cell";
		document.getElementById('fromDateTxt').style.display	    =	"table-cell";
		document.getElementById('toDateLbl').style.display	        =	"table-cell";
		document.getElementById('toDateTxt').style.display	        =	"table-cell";	
		document.getElementById('GSTPharmacySummaryRow').style.display	=	"none";
		document.getElementById('episodeIdTxt').style.display	=	"none";
		document.getElementById('DocWise').style.display	    =	"none";

	}else if(value=="GrnReturnReport"){
		document.getElementById('directExcel').style.display	=	"table-cell";
		document.getElementById('vdFrom').style.display	    =	"none";
		document.getElementById('vFrom').style.display		=	"none";
		document.getElementById('vdTo').style.display	    =	"none";
		document.getElementById('vTo').style.display		=	"none";
		document.getElementById('fromDateLbl').style.display	    =	"table-cell";
		document.getElementById('fromDateTxt').style.display	    =	"table-cell";
		document.getElementById('toDateLbl').style.display	        =	"table-cell";
		document.getElementById('toDateTxt').style.display	        =	"table-cell";	
		document.getElementById('GSTPharmacySummaryRow').style.display	=	"none";
		document.getElementById('episodeIdTxt').style.display	=	"none";
		document.getElementById('DocWise').style.display	    =	"none";

	}else if(value=="GRNSummaryReport"){
		document.getElementById('directExcel').style.display	=	"table-cell"; document.getElementById('vdFrom').style.display	    =	"none";
		document.getElementById('vFrom').style.display		=	"none";document.getElementById('vdTo').style.display	    =	"none";document.getElementById('vTo').style.display		=	"none";document.getElementById('fromDateLbl').style.display	    =	"table-cell";document.getElementById('fromDateTxt').style.display	    =	"table-cell";document.getElementById('toDateLbl').style.display	        =	"table-cell";document.getElementById('toDateTxt').style.display	        =	"table-cell";document.getElementById('GSTPharmacySummaryRow').style.display	=	"none";document.getElementById('episodeIdTxt').style.display	=	"none";document.getElementById('DocWise').style.display	    =	"none";
	}else if(value=="DoctorWiseSummaryReport"){
		document.getElementById('DocWise').style.display	    =	"table-row";
		document.getElementById('directExcel').style.display	=	"table-cell"; 
		document.getElementById('fromDateLbl').style.display	    =	"table-cell";
		document.getElementById('fromDateTxt').style.display	    =	"table-cell";
		document.getElementById('toDateLbl').style.display	        =	"table-cell";
		document.getElementById('toDateTxt').style.display	        =	"table-cell";
		document.getElementById('fastMovableRow').style.display	=	"none";
		document.getElementById('stockLedgerRow').style.display	=	"none";
		document.getElementById('store').style.display	    	=	"none";
		document.getElementById('noofDaysLbl').style.display	=	"none";
		document.getElementById('noofDaysTxt').style.display	=	"none";
		document.getElementById('GSTPharmacySummaryRow').style.display	=	"none";
		document.getElementById('grndisapp').style.display	    =	"none";
		document.getElementById('grnStoreId').style.display	    =	"none";
	}else if(value=="GRNDisapprovalItemsReport"){
		document.getElementById('DocWise').style.display	    =	"none";
		document.getElementById('grndisapp').style.display	    =	"table-row";
		document.getElementById('stockLedgerRow').style.display	=	"none";
		document.getElementById('store').style.display	    	=	"none";
		document.getElementById('noofDaysLbl').style.display	=	"none";
		document.getElementById('noofDaysTxt').style.display	=	"none";
		document.getElementById('fastMovableRow').style.display	=	"none";
		document.getElementById('GSTPharmacySummaryRow').style.display	=	"none";
		document.getElementById('grnStoreId').style.display	    =	"none";
	}else if(value=="IndentWiseSummaryReport"){
		document.getElementById('stockLedgerRow').style.display	=	"none";
		document.getElementById('store').style.display	    	=	"none";
		document.getElementById('grndisapp').style.display	    =	"none";
		document.getElementById('noofDaysLbl').style.display	=	"none";
		document.getElementById('noofDaysTxt').style.display	=	"none";
		document.getElementById('fastMovableRow').style.display	=	"none";
		document.getElementById('GSTPharmacySummaryRow').style.display	=	"none";
		document.getElementById('grnStoreId').style.display	    =	"none";
		document.getElementById('indentWise').style.display	    =	"table-row";
		document.getElementById('DocWise').style.display	    =	"none";

	}else{
		$('#fromDate').datepicker('option', 'minDate', '10/02/2016');
		document.getElementById('stockLedgerRow').style.display	=	"none";
		document.getElementById('grnStoreId').style.display	    =	"none";
		document.getElementById('fastMovableRow').style.display	=	"none";
		document.getElementById('noofDaysLbl').style.display	=	"none";
		document.getElementById('noofDaysTxt').style.display	=	"none";
		document.getElementById('store').style.display	    	=	"none";
		document.getElementById('directExcel').style.display	=	"none";	
        document.getElementById('episodeIdTxt').style.display	=	"none";	
		document.getElementById('DocWise').style.display	    =	"none";			
	}
}
function GRNDisapprovalItemsReport(){
	str = 'GRN Disapproval Items Report';
	$("#pdf").live('click',function()
	{
		generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#GRNDisapprovalItemsReportTbl','<%=userName%>');
	});
		$("#GRNDisapprovalItemsReportTbl").dataTable( {
			"oTableTools": {
				"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
				"aButtons": [
									{
										"sExtends": "xls",
										"sTitle": str+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
										"bShowAll": false
									}
								]
							},
			"sDom": 'W <"clear">lfrtip',
			"bJQueryUI": true,
			"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
			"sPaginationType": "full_numbers",
			"aoColumns": [	{ "sName": "S.No"},
				                { "sName": "GRN Id" },
								{ "sName": "GRN Date" },
								{ "sName": "Invoice No" },
								{ "sName": "Vendor" },
								{ "sName": "Material Group" },
								{ "sName": "Drug Id" },
								{ "sName": "Drug Name" },
								{ "sName": "Batch No" },
								{ "sName": "Tot Qty" },
								{ "sName": "Costing Price" },
								{ "sName": "Amt Without GST" },
								{ "sName": "Disc Amt"},
								{ "sName": "Tot Amt"},
								{ "sName": "MRP"},
								{ "sName": "Expiry Date" },
								{ "sName": "Generated By"},
								{ "sName": "Store"},
								{ "sName": "Location"}
			            ],
				"fnFooterCallback" : function(nRow, aaData, iStart,iEnd, aiDisplay) {
					var row = aiDisplay.toString().split(",");
					var qtyReceived = 0;
					var amount = 0;
					var grossAmount = 0;
					var discountAmt = 0;
					var netAmt = 0;
					var mrp = 0;
					if (row.length >= 1 && aiDisplay.toString() != "") {
						for ( var i = 0; i < row.length; i++) {
							qtyReceived += aaData[row[i]][9] * 1;
							amount += aaData[row[i]][10] * 1;
							grossAmount += aaData[row[i]][11] * 1;
							discountAmt += aaData[row[i]][12] * 1;
							netAmt += aaData[row[i]][13] * 1;
							mrp += aaData[row[i]][14] * 1;
						}
						document.getElementById("qtyReceived").innerHTML = qtyReceived;
						document.getElementById("amount").innerHTML = amount.toFixed(2);
						document.getElementById("grossAmount").innerHTML = grossAmount.toFixed(2);
						document.getElementById("discountAmt").innerHTML = discountAmt.toFixed(2);
						document.getElementById("netAmt").innerHTML = netAmt.toFixed(2);
						document.getElementById("mrp").innerHTML = mrp.toFixed(2);
					}else{
						document.getElementById("qtyReceived").innerHTML = 0;
						document.getElementById("amount").innerHTML = 0;
						document.getElementById("grossAmount").innerHTML = 0;
						document.getElementById("discountAmt").innerHTML = 0;
						document.getElementById("netAmt").innerHTML = 0;
						document.getElementById("mrp").innerHTML = 0;
					}
				}
		});
}
//added by yamini
function getNursingNameWard() { 
		if (xmlHttp.readyState == 4) { 
			var combo					=	document.getElementById(fieldName);
			combo.options.length		=	0;
			var results					=	xmlHttp.responseXML.getElementsByTagName("tag")[0];
			//console.log("====="+results);
			if(results != null) {
				if(results.childNodes[0] != null) { 
					var items			=	results.childNodes[0].nodeValue.split(",");		
					var count			=	items.length;
					var i				=	0;
					var j				=	1;
					//combo.options[0] 	= 	new Option('','');
					combo.options[0] 	= 	new Option('Select','');
					while(i < count) {
						//var options	=	items[i];			
						var m 			= 	new Option(items[i+1],items[i]);

						combo.options[j]=	m;
						if(stateValue!="" && stateValue == items[i]){
							
							combo.options[j].selected 	= 	true;
						}
					
						i 				= 	i + 2;
						j 				= 	j + 1;
					}
				}else{
					combo.options[0] 	= 	new Option('Select','Select');    //sohaib
				}
			}
			jQuery.unblockUI();	

if(fieldName == 'nursingStationId'){
$("select[name='nursingStationId'] option[value='"+document.getElementById('nursingStationId').value+"']").attr("selected", true);
//alert(document.getElementById('nursingStationIdText').value);
}
		}
	}
function stateChangedv() { 
		if (xmlHttp.readyState == 4) { 
			var combo					=	document.getElementById(fieldName);
			combo.options.length		=	0;
			var results					=	xmlHttp.responseXML.getElementsByTagName("tag")[0];
			//console.log("====="+results);
			if(results != null) {
				if(results.childNodes[0] != null) { 
					var items			=	results.childNodes[0].nodeValue.split(",");		
					var count			=	items.length;
					var i				=	0;
					var j				=	1;
					//combo.options[0] 	= 	new Option('','');
					combo.options[0] 	= 	new Option('Select','');
					while(i < count) {
						//var options	=	items[i];			
						var m 			= 	new Option(items[i+1],items[i]);

						combo.options[j]=	m;
						if(stateValue!="" && stateValue == items[i]){
							
							combo.options[j].selected 	= 	true;
						}
					
						i 				= 	i + 2;
						j 				= 	j + 1;
					}
				}else{
					combo.options[0] 	= 	new Option('Select','');  
				}
			}
			jQuery.unblockUI();	

if(fieldName == 'nursingStationId'){
$("select[name='nursingStationId'] option[value='"+document.getElementById('nursingStationId').value+"']").attr("selected", true);
//alert(document.getElementById('nursingStationIdText').value);
}
		}
	}
function stateChangedForEmp() { 
    if (xmlHttp.readyState == 4) { 
        var combo = document.getElementById(fieldName);
        
        // Ensure that combo is not null
        if (combo) {
            combo.options.length = 0;
            var results = xmlHttp.responseXML.getElementsByTagName("tag")[0];
            
            if (results != null) {
                if (results.childNodes[0] != null) { 
                    var items = results.childNodes[0].nodeValue.split(",");        
                    var count = items.length;
                    var i = 0;
                    var j = 1;
                    combo.options[0] = new Option('Select','Select');
                    
                    while (i < count) {        
                        var m = new Option(items[i+1], items[i]);
                        combo.options[j] = m;
                        
                        if (stateValue != "" && stateValue == items[i]) {
                            combo.options[j].selected = true;
                        }
                        i = i + 2;
                        j = j + 1;
                    }
                } else {
                    combo.options[0] = new Option('Select', 'Select');    // Sohaib
                }
            }
        }
        // Ensure that the UI is unblocked
        jQuery.unblockUI();
        // Specific case handling for 'nursingStationId'
        if (fieldName == 'nursingStationId') {
            $("select[name='nursingStationId'] option[value='" + document.getElementById('nursingStationId').value + "']").attr("selected", true);
        }
    }
}
function getDoctorListByDeptAndMedicine(ccName,deptId,empId,medDecId) {
	fieldName 			= 	ccName;
	xmlHttp				=	GetXmlHttpObject();
	if (xmlHttp == null) {
		alert ("Your browser does not support AJAX!");
		return;
	} else {
		var url        	=   "ajaxAction.do?dispatch=getDeptwiseoctorListByMedicalDescipline&depId="+deptId+"&empId="+empId+"&medDiscpId="+medDecId+"";
		xmlHttp.onreadystatechange	=	stateChangedCC;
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
