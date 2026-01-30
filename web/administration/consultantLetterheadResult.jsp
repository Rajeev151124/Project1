<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
<style>
#docDetails{
	width:80%;
	position:absolute !important;
	top:10%;
	left:10%;
	right:10%;
}
#name{	
	font-weight:bold;
	font-size:1.5em;
	color:#800000;
	
}
#qual{
	margin-left:7%;
	font-size:1.1em;
	color:blue;
	font-weight:bold;
	
}
#desc{
	font-size:1em;
	margin-bottom:5px;
	font-weight:bold;
}
#mob{
	font-size:15px;
}
</style>
<script>
var docDeatils={}
window.onload = function() {
	
	var queryString = window.location.search;
	var urlParams = new URLSearchParams(queryString);
	
			 docDeatils={
					firstName:urlParams.get('firstName1'),
					middleName:urlParams.get('middleName'),
					mobileNo:urlParams.get('mobileNo'),
					desc:urlParams.get('desc'),
					qualification:urlParams.get('qualification'),
					regNo:urlParams.get('regNo')
					
				}
			document.getElementById('name').innerHTML= docDeatils.firstName+' '+docDeatils.middleName;
			document.getElementById('qual').innerHTML= docDeatils.qualification;
			document.getElementById('desc').innerHTML= docDeatils.desc;
			console.log(docDeatils.desc);
			document.getElementById('mob').innerHTML= 'Cell  :'+docDeatils.mobileNo;
			document.getElementById('regNo').innerHTML='Reg.No  :'+docDeatils.regNo;
	
}
</script>
</head>
<body>
<div><table><br><br><br><br></table></div>
<span id="name"></span>
<div id="qual"></div>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<div id="desc"></div>
<div id ="regNo"></div>
<span id="mob"></span>
<hr style="background-color:black;height:5px;">


</body>
</html>