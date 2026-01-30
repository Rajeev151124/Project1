<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.bean.LoginRevenueDashBoardVo" %>
<%@ page import="java.text.DecimalFormat" %>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Date"%>
<%@ page import="java.util.Map"%>
<%@ page import="java.util.HashMap"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.Set"%>
<%@ page import="java.text.DecimalFormat" %>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<%@ page import="javax.servlet.http.HttpSession" %>
<%@ page import="com.cgsl.neura.utility.TimeDiff" %>
<%@ page import="java.util.Calendar" %>
<%@ page import="com.cgsl.neura.login.ExpiryDateCheck" %>

<% ArrayList list	=	null;
   LoginRevenueDashBoardVo v	=	null;
   TokenProcessor tp		=	TokenProcessor.getInstance();
   Utility util 			= 	Utility.getInstance();
	tp.saveToken(request);
	SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdf2	=	new SimpleDateFormat("dd-MMM-yy");
	SimpleDateFormat sdf3	=	new SimpleDateFormat("yyyy-MM-dd");
	SimpleDateFormat sdfDate=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
   int size	=	0;
   DecimalFormat df     	= 	new DecimalFormat("#0.00");
   if(request.getAttribute("revenueList")!=null){
		list	=	(ArrayList)request.getAttribute("revenueList");
		size	=	list.size();
	}
	String url = request.getRequestURL().toString();
	//String baseURL = url.substring(0,url.length()-request.getRquestURI().length)+request.getContextPath()+"/";
	String basePath= request.getContextPath();
	//System.out.println("*******baseURL************"+basePath);
	
	
	%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<head>
	   <link type="text/css" rel="stylesheet" href="css/generic.css"/>
		<link type="text/css" rel="stylesheet" href="css/beds.css"/>
		<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
		<link type="text/css" rel="stylesheet" href="css/style.css"/>
		<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
		<link type="text/css" rel="stylesheet" href="css/template.css"/>
	<script src="autocompleteManager/cgslJquery.js"></script>    
	<script src="autocompleteManager/jquery-ui.js"></script>
 
<style>

	#wrapper1 {
		background-color: #FFFFFF;
		background-image: url("images/cgsl_logo_watermark.jpg");
		background-position: center center;
		background-repeat: no-repeat;
		border-radius: 10px;
		box-shadow: 0 0 3px #AAAAAA;
		height: 100%;
		overflow: scroll;
		width: 100%;
	}
	.generalBlock{
width:95% !important;
margin:0 auto;
}
.specialityBlock{
	width:49.8% !important;
float:Right;
}
.generalBlock h2,.specialityBlock h2{	
background: #abacaf;
    margin: 0;
    padding: 10px;
	color:#ffffff;
	margin: 0px 2px 0px 2px;
}
	 .generalBlock table, .specialityBlock table{
width:100%;
border-collapse: 2px;
border: 0;

}
#generalBlockDiv, .specialityBlockDiv{
width:100%;
height:500px;
max-height:500px;
overflow-x: hidden;
overflow-y: auto;
  border:0;
}
.generalBlock table , .specialityBlock table{
width:100%;
border-collapse: unset; 
border: unset;
height:100%;
}
.generalBlock table tr th,.specialityBlock table tr th {
	background:#ffffff;
	height:60px;
    position: sticky;
    top: 0;
	border-bottom: 2px solid #000000;
    z-index: 1; 
	/*color:#365B6D;*/
	color:#000000;
	font-size:38px;
	text-align:center;
}

.generalBlock table tr { 
      background:#ffffff;
    } 


.generalBlock table thead tr th,.specialityBlock table thead tr th{

}
.generalBlock table tbody tr td,.specialityBlock table tbody tr td{
	min-height:30px;
	padding:8px 5px;
	font-weight:bold;
	font-size:32px;
	height:120px;
}

.generalBlock table  tr th:nth-child(1),.generalBlock table  tr th:nth-child(2),.generalBlock table  tr th:nth-child(4){
	width:25%;
	min-width: 300px;
}

.generalBlock table tbody tr:nth-child(even),.specialityBlock table tbody tr:nth-child(even) {
   background-color:#ffffff;
}


/* width */
.generalBlockDiv::-webkit-scrollbar, .specialityBlockDiv::-webkit-scrollbar {
  width: 5px;
}

/* Track */
.generalBlockDiv::-webkit-scrollbar-track,.specialityBlockDiv::-webkit-scrollbar-track {
  background: #142f7a; 
}
 
/* Handle */
.generalBlockDiv::-webkit-scrollbar-thumb, .specialityBlockDiv::-webkit-scrollbar-thumb {
  background: #888; 
}

/* Handle on hover */
.generalBlockDiv::-webkit-scrollbar-thumb:hover, .specialityBlockDiv::-webkit-scrollbar-thumb:hover {
  background: #555; 
}
.headerDiv{
	display:block;
	clear:both;
margin-bottom: 0px;
background:#6C9286;
}
.headerImg,.headerHeading{
	    vertical-align: middle;
	display:inline-block;
	font-size: 35px;
}
.headerHeading h2{
	color:#ffffff;
}
.vertical-center-3 div img{
	width:100%;
}
#wrapper1{
	overflow:hidden;
	}
.divBGGap{
	background-image: url(images/digitatalBGContent.png) !important;
    background-position: center center;
    background-repeat: no-repeat;
    background-size: cover;
	    height: 100%;
		width:100%;
		overflow:hidden;
		
}
.mainChildScreen{
	/*background:#ff0202; */
}
.logout{
	position:absolute;
	right:0;
}
</style>
<script type="text/javascript" src="js/validations.js"></script>
		<script type="text/javascript" src="js/ajax.js"></script>
		<script type="text/javascript" src="js/pdfmake.js"></script>
		<script type="text/javascript"src="js/vfs_fonts.js"></script>	
		<script type="text/javascript"src="js/generic.js"></script>		


	<script type="text/javascript">

<% if(list==null || list.size() ==0){ System.out.println("condition on laod");%>

 window.onload = function(){
	 
 };
 <%} %>
	
	 
	function set(target) {
		document.dashboardRevenueForm.dispatch.value=target;	
	}



	$(document).ready(function () {
			displayScreen();
			//digitalScreanForSpecility()			
			//showDiv();
			//hideDiv1();
			
			var loc = window.location.href; 
						//	alert(loc);
	//var dotDoName = loc.substring(loc.lastIndexOf("digitalDisplay.do") + 1, loc.length);
		var digitalScreen = loc.substring(loc.lastIndexOf("digitalDisplay.do"), loc.length);
		//alert(digitalScreen);
		 if(digitalScreen == "digitalDisplay.do"){
			$('.mainHeader').hide();
			$('.menuPart').hide();
		 }else{
			 
		 }
			}); 
			

			function displayScreen(){
							
						$.ajax({
					type: "post",
					url: "bookSchedule.do?dispatch=digitalScreanForSpecility",
					//url: "bookSchedule.do?dispatch=digitalScreanSearch",
					dataType:"json",
					success: function(data){ //console.log("==gen=="+JSON.stringify(data));
					$('#GeneralTableBody').empty();	
						if(data.digitalScreenForSpacilitySearch.length){
							$.each(data.digitalScreenForSpacilitySearch, function(i,data){
								//console.log("spec===="+JSON.stringify(data));
								//alert("checkingh===="+JSON.stringify(data));
								 var romNo = data.roomNo;
								  data.rosterTimings = data.rosterTimings.replaceAll("@", "</br>")
								if(romNo == 'null'){
								romNo = '';	
								}else{
									romNo = romNo;	
								}
								
								var appendDatavender= "<tr><td>Dr."+data.firstName+" "+data.middleName+" "+data.lastName+"</td><td> "+data.doctordetails+"</td><td align='center'>"+romNo+"</td><td  align='center'>"+data.rosterTimings+"</td><td align='center'>"+data.patientCount+"</td></tr>";
							$('#GeneralTable tbody').append(appendDatavender);  
							
							});
								
						} 
					
					}
					});
					//	console.log(document.getElementById("GeneralTableBody").innerHTML)
					setTimeout(displayScreen, 5000);
			}
			


	
	
	
</script>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
    <div id="content">            
        <div id="wrapper1">
		<div class="divBGGap">
		
			
			
				<div class="mainScreen" id="myDiv" >
					<div class="headerDiv ">
					<a class="logout" id="logout" target="_parent" class="toplinks" style="cursor:pointer" onclick="test()"><img src="images/exit.png" title="Logout" alt="Logout" width="22" height="22"></a>
							<div class="headerImg"><img src="images/Print_logos/idLogo.png"></div>
							<div class="headerHeading"><h2> 
Crane Global Solutions Limited  </h2>    </div>
					</div>
				
					<div class="mainChildScreen">
					<div class="generalBlock">
					<h2 style="display:none">GENERAL</h2>
					<div class="generalBlockDiv" id="generalBlockDiv">
						<table id="GeneralTable"  cellspacing="2px">
								<thead>
									<tr>
										<th><span>DOCTOR NAME</span></th>
										<th><span>DESIGNATION</span></th>
										<th><span>ROOM NO.</span></th>
										<th><span>TIMINGS</span></th>
									<th><span>PATIENT COUNT</span></th>
									</tr>								
							   </thead>
							   <tbody id="GeneralTableBody"></tbody>
						</table>
					</div>
					</div>
					
					
					</div>
					</div>
			
			
		
			
		</div>	
	</div>
 
	
<script src="js/jqueryCGSL2.js"></script>	
<script>
/*var $el = $(".generalBlockDiv");

function anim() {
  var st = $el.scrollTop();
  var sb = $el.prop("scrollHeight")-$el.innerHeight();
  $el.animate({scrollTop: st<sb ? sb : 0}, 10000, anim);
}
anim(); */

$(document).ready(function() {
 // setTimeout(() => {
  pageScroll();
  //}, 500); 
  getWidthHeader('GeneralTable');
  
});

var my_time;
function pageScroll() {
	var objDiv = document.getElementById("generalBlockDiv");
  objDiv.scrollTop = objDiv.scrollTop + 1;  
 // alert(objDiv.scrollTop);
  if ((objDiv.scrollTop + 500) == objDiv.scrollHeight) {
	//  objDiv.scrollTop = 0;
   setTimeout(function () {
                 objDiv.scrollTop = 2;
                   }, 500); 
     //objDiv.scrollTop = 0;
  }
  my_time = setTimeout('pageScroll()', 60);
}

 function getWidthHeader(id_scroll) {
  var colCount = 0;
  $('#' + id_scroll + ' tr:nth-child(1) td').each(function () {
    if ($(this).attr('colspan')) {
      colCount += +$(this).attr('colspan');
    } else {
      colCount++;
    }
  });
}  
</script>
</body>
