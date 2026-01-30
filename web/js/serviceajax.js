var xmlHttp1;
var dfieldName;
function getServiceGroupPrice(str,pId,eId,name) {
	if( name == 0){
	  dfieldName ='amount2';
	}else{	
	  dfieldName ='amount'+name;	  
	}
	var price=str;
	var patientId=pId;
	var episodeId=eId;
	xmlHttp1=GetXmlHttpObject();
	if (xmlHttp1==null) {
		//alert ("Your browser does not support AJAX!");
		return;
	} 
	else {	
		var url="js/discServiceGroupPrice.jsp?serviceGroup="+price+"&patientId="+patientId+"&episodeId="+episodeId;		
		xmlHttp1.onreadystatechange=matChanged1;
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
function getDepartmentPrice(str,pId,eId,serID,name) {
	if(name == 0){
		dfieldName = 'amount2';
	}else{
	   dfieldName = 'amount'+name;
	}
	var price=str;
	var patientId=pId;
	var episodeId=eId;
	var sgpID = serID;	
	xmlHttp1=GetXmlHttpObject();
	if (xmlHttp1==null) {
		//alert ("Your browser does not support AJAX!");
		return;
	} 
	else {	
		var url="js/discDepartmentPrice.jsp?department="+price+"&sgrpID="+sgpID+"&patientId="+patientId+"&episodeId="+episodeId;		
		xmlHttp1.onreadystatechange=matChanged1;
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
function matChanged1() { 
   if(xmlHttp1.readyState==4)  { 
		var combo	=	document.getElementById(dfieldName);  
		var results	=	xmlHttp1.responseXML.getElementsByTagName("tag")[0];
		if(results!=""){
			if(results.childNodes!=""){
			var items	=	results.childNodes[0].nodeValue.split(",");
			//combo.value	=	items[0];
			}
		}
       jQuery.unblockUI();		
    }
}
function GetXmlHttpObject() {
	var xmlHttp1=null;
	try {
	  // Firefox, Opera 8.0+, Safari
	  xmlHttp1=new XMLHttpRequest();
	}
	catch (e) {
	  // Internet Explorer
	  try
	    {
	 //   alert("Msxml2.XMLHTTP");
	    xmlHttp1=new ActiveXObject("Msxml2.XMLHTTP");
	    }
	  catch (e)
	    {	    
	    alert("Microsoft.XMLHTTP");
	    xmlHttp1=new ActiveXObject("Microsoft.XMLHTTP");
	    }
	  }	
	return xmlHttp1;
}
