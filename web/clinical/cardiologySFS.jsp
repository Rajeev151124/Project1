<head>
	<link type="text/css" rel="stylesheet" href="css/generic.css"/>
	<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
	<link type="text/css" rel="stylesheet" href="css/style.css"/>
	<link type="text/css" rel="stylesheet" href="css/template.css"/>	
	<script type="text/javascript" src="js/cgslJquery.js" ></script>
	<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
</head>
<body id="dt_example">
	<div id="content">
		<div id="wrapper">
			<div style="" id="titletxt">
				<h3>Cardiology Result</h3>
			</div>
			<form  name="clinicalForm" id="clinicalForm">
				<table id="searchData"  border="0" align="center" width="100%">
					<tr>
						<% if(request.getAttribute("result") != null ) {
							out.print("<td>"+request.getAttribute("result")+"</td>");
						}%>
					</tr>
				</table>
			</form>
		</div>
	</div>
</body>
