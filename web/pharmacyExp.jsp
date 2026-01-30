<%@page import="com.google.gson.JsonArray"%>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@ page import="com.cgsl.neura.bean.PatientDetailsTbl" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<%@ page import=" java.lang.Math" %>
<%@ page import="java.util.*"%>
<%@ page import="java.text.SimpleDateFormat"%>
<% Utility util = Utility.getInstance(); 
   
       SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
   Date curDate = new Date();
SimpleDateFormat sdf1= new SimpleDateFormat("dd/MM/yy");
sdf1.format(new Date());
   String fromDate			= sdf1.format(new Date());
   
   %>

<html>
	<head>
		
	

	<script src="autocompleteManager/cgslJquery.js"></script>    
	<script src="autocompleteManager/jquery-ui.js"></script>

	
	
	
	<script src="js/descOTajax.js"></script>
	<script language="javaScript" type="text/javascript" src="js/generic.js"></script>
	<link href="css/tab.webfx.css " type="text/css" rel="stylesheet">
	<script language="javaScript" type="text/javaScript" src="js/tabpane.js"></script>
	
		<script type="text/javaScript" src="js/ajax.js"></script>
		<style>
			A:link {color:black;}
			A:visited {color:black;}
			A:active {color:black;}
			A:hover {color: red;}
		.hder {
    font-family: Calibri;

    color: #0c0c0c;
    background-color: rgb(164, 199, 191);
    text-align: center;
}	
td			
{
  padding-top: 3px;
  padding-bottom: 3px;
}
 .table th, .table th {
        font-size: 19px;
    }
td 
{
    height: 25px; 
    width: 25px;
}

#cssTable td 
{
    text-align: center; 
    vertical-align: middle;
}
td {
    font-size: 10px;
    font-size: 1.5vw;
}

tr {
    font-size: 10px;
    font-size: 1.5vw;
}
h2 {
        font-size: calc(1.325rem + 0.9vw);
    }
body
{
    background:rgb(187 190 197);;
}
		</style >
		<script>
$(document).ready(function() {

           test();
           test2();
             test3();
});

</script>
	</head>
	<body>
		<div id="content">
			<div id="wrapper">
				<div style="" id="titletxt">
					<h5>Near Expiry</h5>
				</div> 
				<form name="saveForm" id="saveForm"  >
					<div class="webfx-main-body">
                
						
						<div class="tab-pane" id="article-tab" >
							<script type="text/javascript">
								tabPane = new WebFXTabPane( document.getElementById( "article-tab" ), true );
                                     
               
                                         
							</script>
							
							<div class="tab-page" id="usage-page"  >
                                    
								<h2 id="tab1" class="tab"><font size="00"><b>< 1 Months</b></font></h2>
								<script type="text/javascript">
									tabPane.addTabPage( document.getElementById( "usage-page" ) );

function test(){

var patientId = '122008';
var today = new Date();
var dd = String(today.getDate()).padStart(2, '0');
var mm = String(today.getMonth() + 1).padStart(2, '0'); //January is 0!
var yyyy = today.getFullYear();

today = dd + '/' + mm + '/' + yyyy;

var now = new Date();
var data1=new Date(now.setDate(now.getDate() + 30));
var dd2 = String(data1.getDate()).padStart(2, '0');
var mm2 = String(data1.getMonth() + 1).padStart(2, '0'); //January is 0!
var yyyy2 = data1.getFullYear();
data1 = dd2 + '/' + mm2 + '/' + yyyy2;
var fromDate=today;
var toDate=data1;


$.ajax({
				type: "POST",
				url: "clinicalRecordAjaxAction.do?dispatch=getPharmacyNearExp&fromDate30="+fromDate+"&toDate30="+toDate,
				dataType:"json",
				success: function(data){
                                    if(data.Allergies.length){
							$("#30DaysExpiry1").empty();
							var count=0;
							$.each(data.Allergies, function(i,data){
								//console.log("Message ID---------:"+i);
								i++;
											 $("#30DaysExpiry1").append("<tr style='text-align: left; vertical-align: middle;' class='read'><td><b>"+i+".</b></td><td><b>"+data.matDesc+"</b></td><td style='text-align:center'><b>"+data.batchNo+"</b></td><td style='text-align:right'><b>"+data.expDate+"</b></td><td style='text-align:right'><b>"+data.quantity+"</b></td></tr>");		 	
							});
							
						}
				}
			});
}
				</script>
								
											<table width="100%" border="0">
	                                    <table  align="left" id="30DaysExpiry" class="hder" width="100%">
										<th style="text-align:left"  width="25%"><font size="1" face = "arial, verdana, sans-serif" >S.No</font></th><th style="text-align:left" width="30%" ><font size="1" face = "arial, verdana, sans-serif" >Material Name</font></th><th style="text-align:left" width="20%"><font size="1" face = "arial, verdana, sans-serif" >Batch No</font></th>  
                                           		<th style="text-align:center" width="25%"><font size="1" face = "arial, verdana, sans-serif" color="black" >Expiry</font></th><th ></th> 	<th style="text-align:center" ><font size="1" face = "arial, verdana, sans-serif" >Stock Quantity</font></th> 						
										<table id="30DaysExpiry1" class="display" width="100%">
										
										</table>
												</table>
								</table>
								
							</div>
							<div class="tab-page" id="api-page">
								<h2 id="tab2" class="tab"><font size="00"><b>< 2 Months</b></font></h2>
								<script type="text/javascript">
											
									tabPane.addTabPage( document.getElementById( "api-page" ) );
function test2(){

var patientId = '122008';
var today = new Date();
var dd = String(today.getDate()).padStart(2, '0');
var mm = String(today.getMonth() + 1).padStart(2, '0'); //January is 0!
var yyyy = today.getFullYear();

today = dd + '/' + mm + '/' + yyyy;

var now = new Date();
var data1=new Date(now.setDate(now.getDate() + 60));
var dd2 = String(data1.getDate()).padStart(2, '0');
var mm2 = String(data1.getMonth() + 1).padStart(2, '0'); //January is 0!
var yyyy2 = data1.getFullYear();
data1 = dd2 + '/' + mm2 + '/' + yyyy2;
var fromDate=today;
var toDate=data1;


$.ajax({
				type: "POST",
				url: "clinicalRecordAjaxAction.do?dispatch=getPharmacyNearExp&fromDate60="+fromDate+"&toDate60="+toDate,
				dataType:"json",
				success: function(data){
                                    if(data.Allergies.length){
							$("#60DaysExpiry1").empty();
							var count=0;
							$.each(data.Allergies, function(i,data){
								//console.log("Message ID---------:"+i);
								i++;
											 $("#60DaysExpiry1").append("<tr style='text-align: left; vertical-align: middle;' class='read'><td><b>"+i+".</b></td><td><b>"+data.matDesc+"</b></td><td style='text-align:center'><b>"+data.batchNo+"</b></td><td style='text-align:right'><b>"+data.expDate+"</b></td><td style='text-align:right'><b>"+data.quantity+"</b></td></tr>");
											 	
							});
							
						}
				}
			});
}
									
								</script>
								<table width="100%" border="0">
	                                    <table  align="left" id="60DaysExpiry" class="hder" width="100%" >
										<th style="text-align:left"  width="25%"><font size="1" face = "arial, verdana, sans-serif" >S.No</font></th><th style="text-align:left" width="30%" ><font size="1" face = "arial, verdana, sans-serif" >Material Name</font></th><th style="text-align:left" width="20%"><font size="1" face = "arial, verdana, sans-serif" >Batch No</font></th>  
                                           		<th style="text-align:center" width="25%"><font size="1" face = "arial, verdana, sans-serif" color="black" >Expiry</font></th><th ></th> 	<th style="text-align:center" ><font size="1" face = "arial, verdana, sans-serif" >Stock Quantity</font></th>   							
										<table id="60DaysExpiry1" class="display" width="100%">
										
										</table>
													<tbody> </tbody>
												</table>
								</table>
							</div>
							<div class="tab-page" id="use-page" >
								<h2 id="tab3" class="tab"><font size="00"><b>< 3 Months</b></font></h2>
								<script type="text/javascript">
									tabPane.addTabPage( document.getElementById( "use-page" ) );
function test3(){

var patientId = '122008';
var today = new Date();
var dd = String(today.getDate()).padStart(2, '0');
var mm = String(today.getMonth() + 1).padStart(2, '0'); //January is 0!
var yyyy = today.getFullYear();

today = dd + '/' + mm + '/' + yyyy;

var now = new Date();
var data1=new Date(now.setDate(now.getDate() + 90));
var dd2 = String(data1.getDate()).padStart(2, '0');
var mm2 = String(data1.getMonth() + 1).padStart(2, '0'); //January is 0!
var yyyy2 = data1.getFullYear();
data1 = dd2 + '/' + mm2 + '/' + yyyy2;
var fromDate=today;
var toDate=data1;


$.ajax({
				type: "POST",
				url: "clinicalRecordAjaxAction.do?dispatch=getPharmacyNearExp&fromDate90="+fromDate+"&toDate90="+toDate,
				dataType:"json",
				success: function(data){
                                    if(data.Allergies.length){
							$("#90DaysExpiry1").empty();
							var count=0;
							$.each(data.Allergies, function(i,data){
								i++;
								 $("#90DaysExpiry1").append("<tr style='text-align: left; vertical-align: middle;' class='read'><td><b>"+i+".</b></td><td><b>"+data.matDesc+"</b></td><td style='text-align:center'><b>"+data.batchNo+"</b></td><td style='text-align:right'><b>"+data.expDate+"</b></td><td style='text-align:right'><b>"+data.quantity+"</b></td></tr>");											 
							});
							
						}
				}
			});
}
								</script>
								<table width="100%" border="0">
	                                    <table  align="left" id="90DaysExpiry" class="hder" width="100%" style="border-width:1px;border-color:black">
										<th style="text-align:left"  width="25%"><font size="1" face = "arial, verdana, sans-serif" >S.No</font></th><th style="text-align:left" width="30%" ><font size="1" face = "arial, verdana, sans-serif" >Material Name</font></th><th style="text-align:left" width="20%"><font size="1" face = "arial, verdana, sans-serif" >Batch No</font></th>  
                                           		<th style="text-align:center" width="25%"><font size="1" face = "arial, verdana, sans-serif" color="black" >Expiry</font></th><th ></th> 	<th style="text-align:center" ><font size="1" face = "arial, verdana, sans-serif" >Stock Quantity</font></th>    					
										<table id="90DaysExpiry1" class="display" width="100%">
										
										</table>
													<tbody> </tbody>
												</table>
								</table>
							</div>
						</div>
					</div>
				
					
				</form>
			</div>
		</div>
	</body>
</html>