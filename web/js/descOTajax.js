var xmlHttp1;
var dfieldName;
var stateValue="";

	// To get description 
	function getDescriptionFromId(id,name,purpose,length) {
		dfieldName = name+length;
		xmlHttp1=GetXmlHttpObject();
		if (xmlHttp1==null){
			alert ("Your browser does not support AJAX!");
			return;
		} else	{
			var url="js/descriptionfromid.jsp?id="+id+"&purpose="+purpose;
			xmlHttp1.onreadystatechange=getDescription;
			xmlHttp1.open("GET",url,true);
			xmlHttp1.send(null);
		}
	}

	// To get service price 
	function getSerPriceFromSerId(id,name,purpose,length,patientID,episodeID) {
		dfieldName = name+length;
		xmlHttp1=GetXmlHttpObject();
		if (xmlHttp1==null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url="js/descriptionfromid.jsp?id="+id+"&purpose="+purpose+"&patientID="+patientID+"&episodeID="+episodeID;
			xmlHttp1.onreadystatechange=getDescription;
			xmlHttp1.open("GET",url,true);
			xmlHttp1.send(null);
		}
	}

	function getClinicalDescriptionFromId(id,name,purpose,length) {
		dfieldName = name+length;
		xmlHttp1=GetXmlHttpObject();
		if (xmlHttp1==null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else	{
			var url = "ajaxAction.do?dispatch=getClinicalDescriptionFromId&id="+id+"&purpose="+purpose;
			xmlHttp1.onreadystatechange=getDescription;
			xmlHttp1.open("GET",url,true);
			xmlHttp1.send(null);
		}
	}

	// To get service price 
	function getClinicalSerPriceFromSerId(id,name,purpose,length,patientID,episodeID) {
		dfieldName = name+length;
		xmlHttp1=GetXmlHttpObject();
		if (xmlHttp1==null)	{
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url = "ajaxAction.do?dispatch=getClinicalDescriptionFromId&id="+id+"&purpose="+purpose+"&patientID="+patientID+"&episodeID="+episodeID;
			xmlHttp1.onreadystatechange=getDescription;
			xmlHttp1.open("GET",url,true);
			xmlHttp1.send(null);
		}
	}

	function getDescription() { 
		if(xmlHttp1.readyState== 4) { 
			var txtfield=document.getElementById(dfieldName);
			var results=xmlHttp1.responseXML.getElementsByTagName("desc")[0];
			var items=results.childNodes[0].nodeValue;
			txtfield.value = items;
		}
	}

	function GetXmlHttpObject() {
		var xmlHttp1=null;
		try  {
			// Firefox, Opera 8.0+, Safari
			xmlHttp1=new XMLHttpRequest();
		} catch (e) {
			// Internet Explorer
			try  {
				xmlHttp1=new ActiveXObject("Msxml2.XMLHTTP");
			} catch (e) {
				alert("Microsoft.XMLHTTP");
				xmlHttp1=new ActiveXObject("Microsoft.XMLHTTP");
			}
		}
		return xmlHttp1;
	}

	function getScheduleDetailsFromPatId(id,name,purpose,length) {
		dfieldName = name+length;
		xmlHttp2=GetXmlHttpObject();
		if (xmlHttp2==null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url = "ajaxAction.do?dispatch=getClinicalDescriptionFromId&id="+id+"&purpose="+purpose;
			xmlHttp2.onreadystatechange=getSchedule;
			xmlHttp2.open("GET",url,true);
			xmlHttp2.send(null);
		}
	}

	function getSchedule() {
		if (xmlHttp2.readyState==4) { 
			var txtfield=document.getElementById(dfieldName);
			var results=xmlHttp2.responseXML.getElementsByTagName("desc")[0];
			if(results.childNodes[0]!=null) {
				var noOfRows=results.childNodes[0].nodeValue.split("@");
				for(i=1;i<=noOfRows.length;i++){
					addScheduleRows(noOfRows.length);
					var items=noOfRows[i-1].split(",");
					var count=items.length;
					document.getElementById("tblSchedule").style.display="inline";
					txtfield.value = items;
					document.getElementById("doctor"+i).value 		= 	items[0];
					document.getElementById("scheduleTime"+i).value = 	items[1] +" - "+items[2];
					document.getElementById("scheduleDate"+i).value = 	items[3];
				}
				document.getElementById("getDetails").disabled		= 	true;
			} else {
				alert("No follow up details");
			}
		}
	}

	function GetXmlHttpObject() {
		var xmlHttp2=null;
		try {
			// Firefox, Opera 8.0+, Safari
			xmlHttp2=new XMLHttpRequest();
		} catch (e) {
			// Internet Explorer
			try {
				xmlHttp2=new ActiveXObject("Msxml2.XMLHTTP");
			} catch (e) {
				alert("Microsoft.XMLHTTP");
				xmlHttp2=new ActiveXObject("Microsoft.XMLHTTP");
			}
		}
		return xmlHttp2;
	}

	//Govind
	function getClinicalSerPriceMinPriceFromSerId(id,name,purpose,length,patientID,episodeID,minacc){
		dfieldName = name+length;
		dfieldName2 = minacc+length;
		//alert(dfieldName2);
		xmlHttp1=GetXmlHttpObject();
		if (xmlHttp1==null)	{
			alert ("Your browser does not support AJAX!");
			return;
		}else {
			var url = "ajaxAction.do?dispatch=getSerMinPriceFromId&id="+id+"&purpose="+purpose+"&patientID="+patientID+"&episodeID="+episodeID;
			xmlHttp1.onreadystatechange=getDescriptionMinSer;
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
								}
							});
		}
	}

	function getDescriptionMinSer(){ 
		if(xmlHttp1.readyState== 4) { 
			var txtfield=document.getElementById(dfieldName);
			var txtfield2=document.getElementById(dfieldName2);
			var results=xmlHttp1.responseXML.getElementsByTagName("desc")[0];
			if(results.childNodes[0]!=null){
				var items=results.childNodes[0].nodeValue;
				var item=items.split(",");
				if(item[0]!=null){
					txtfield.value = item[0];
				}
				if(item[1]!=null){
					txtfield2.value	= item[1];
				}
			}else{
				txtfield.value = "";
				txtfield2.value	="";
			}
			jQuery.unblockUI();	
		}
	}