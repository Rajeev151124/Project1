var xmlHttp;
var fieldName;
var dfieldName;
function getDepartment(str,pId,eId,name,val) {  
    if(val == 0){
        fieldName = name;
    }else{
        fieldName = name+val;
    }
    
	var dept=str;
	var patientId=pId;
	var episodeId=eId;
	xmlHttp=GetXmlHttpObject();
	if (xmlHttp==null)
	{
		alert ("Your browser does not support AJAX!");
		return;
	} 
	else
	{
	
		var url="js/discDepartment.jsp?serviceGroup="+dept+"&patientId="+patientId+"&episodeId="+episodeId;
		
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
function getService(str,pId,eId,sgID,name,val) {   
    if(val == 0){
     fieldName= name;
    }else{
     fieldName= name+val;
    }
	var ser=str;	
	var patientId=pId;
	var episodeId=eId;
	var serGID = sgID;	
	xmlHttp=GetXmlHttpObject();
	if (xmlHttp==null) {
		//alert ("Your browser does not support AJAX!");
		return;
	} 
	else {		
		var url="js/discServices.jsp?department="+ser+"&sergrID="+serGID+"&patientId="+patientId+"&episodeId="+episodeId;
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
function getServicePrice(str,pId,eId,serID,depID,name) {
    if(name == 0) {
      fieldName = 'amount2';
    }else {
      fieldName = 'amount'+name;
    }    
	var price		=	str;
	var patientId	= 	pId;
	var episodeId	=	eId;
	var sgpID 		= 	serID;
	var deptID 		= 	depID;	
	xmlHttp=GetXmlHttpObject();
	if (xmlHttp==null) {
		//alert ("Your browser does not support AJAX!");
		return;
	} else {	
		var url="js/discServicePrice.jsp?serName="+price+"&sgpID="+sgpID+"&deptID="+deptID+"&patientId="+patientId+"&episodeId="+episodeId;		
		xmlHttp.onreadystatechange=matChanged;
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
function stateChanged() { 	
	if (xmlHttp.readyState==4) { 
		var combo=document.getElementById(fieldName);
		combo.options.length=0;
		var results=xmlHttp.responseXML.getElementsByTagName("tag")[0];
		if(results != "") {
		var items=results.childNodes[0].nodeValue.split(",");		
		var count=items.length;
		var i=0;
		var j=1;
		combo.options[0] = new Option('','');
		while(i<count){
			var options=items[i];		
	    	var m = new Option(items[i+1],items[i]);
		    combo.options[j] =m;
		    i = i + 2;
		    j = j + 1;
		}
		}
		jQuery.unblockUI();	
	}	
}
function matChanged()  {       
    if(xmlHttp.readyState==4) { 
        var combo=document.getElementById(fieldName);           
        var results=xmlHttp.responseXML.getElementsByTagName("tag")[0];
		if(results.childNodes!=""){
			var items=results.childNodes[0].nodeValue.split(",");
			combo.value=items[0];	
		}
          //combo.options[0] = new Option('');
          jQuery.unblockUI();	
    }
}
function GetXmlHttpObject() {
	var xmlHttp=null;
	try {
	  // Firefox, Opera 8.0+, Safari
	  xmlHttp=new XMLHttpRequest();
	  }
	catch(e) {
	  // Internet Explorer
	  try {
	 //   alert("Msxml2.XMLHTTP");
	    xmlHttp=new ActiveXObject("Msxml2.XMLHTTP");
	  }
	  catch (e) {	    
	    alert("Microsoft.XMLHTTP");
	    xmlHttp=new ActiveXObject("Microsoft.XMLHTTP");
	    }
	 }
	 return xmlHttp;
}
