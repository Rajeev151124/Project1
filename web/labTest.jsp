<html>
<head>
	<link type="text/css" rel="stylesheet" href="css/generic.css"/>
	<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
	<link type="text/css" rel="stylesheet" href="css/style.css"/>
	<link type="text/css" rel="stylesheet" href="css/template.css"/>	
	<script type="text/javascript" src="js/cgslJquery.js" ></script>
	<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
	<style>
		.Results {
			background: -moz-linear-gradient(center top , #59a351, #379234) repeat scroll 0 0 rgba(0, 0, 0, 0);
			border-bottom: 1px solid #2a7e2b;
			border-top: 1px solid #7d8dbd;
			color: white;
			display: block;
			font-family: Verdana;
			font-weight: bold;
			padding: 3px 0;
			text-align: left;
			vertical-align: middle;
		}
		#wrapper1 {
			background-color: #fff;
			border: 2px solid #ffffff;
			height: auto;
			min-height:100%;
			width: 100%;
		}
		tr.spaceUnder > td {
		  padding-bottom: 1em;
		}
		
		tr:nth-child(2n) {
			background-color: #FFEBCD;
		}

		
	
	</style>
	
</head>
<body id="dt_example">
	<div id="content">
		<div id="wrapper1">
			<!--<div style="" id="titletxt">
				<h3></h3>
			</div>-->
			<form  name="clinicalForm" id="clinicalForm">
				<table  id="resultsTbl" name="resultsTbl" width="100%">
					<input type="hidden" id="labResultId" name="labResultId" value="" />
					<input type="hidden" id="testGrpId" name="testGrpId" value="" />
					<input type="hidden" id="date" name="date" value="" />
					<input type="hidden" id="patientId" name="patientId" value="" />
					<input type="hidden" id="episodeId" name="episodeId" value="" />
					<input type="hidden" id="fromDate" name="fromDate" value="" />
					<input type="hidden" id="toDate" name="toDate" value="" />
				</table>
			</form>
		</div>
	</div>
	<script>
		$(document).ready(function () {
		<%	if(request.getParameter("resultId")!=null && !request.getParameter("resultId").equals("")){%>
				document.getElementById('labResultId').value='<%=request.getParameter("resultId")%>';
		<%	}if(request.getParameter("grpDate")!=null && !request.getParameter("grpDate").equals("")){%>
				document.getElementById('date').value='<%=request.getParameter("grpDate")%>';
		<%	}if(request.getParameter("testGrpId")!=null && !request.getParameter("testGrpId").equals("")){%>
				document.getElementById('testGrpId').value='<%=request.getParameter("testGrpId")%>';
		<%	}if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){%>
				document.getElementById('patientId').value='<%=request.getParameter("patientId")%>';
		<%	}if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){%>
				document.getElementById('episodeId').value='<%=request.getParameter("episodeId")%>';
		<%	}if(request.getParameter("fromDate")!=null && !request.getParameter("fromDate").equals("")){%>
				document.getElementById('fromDate').value='<%=request.getParameter("fromDate")%>';
		<%	}if(request.getParameter("toDate")!=null && !request.getParameter("toDate").equals("")){%>
				document.getElementById('toDate').value='<%=request.getParameter("toDate")%>';
		<%	}%>
			getResults();
		});
		function getResults(){
			$.ajax({
				type: "POST",
				url: "clinicalRecordAjaxAction.do?dispatch=getLabResults&resultId="+document.getElementById('labResultId').value+"&grpDate="+document.getElementById('date').value+"&testGrpId="+document.getElementById('testGrpId').value+"&patientId="+document.getElementById('patientId').value+"&episodeId="+document.getElementById('episodeId').value+"&fromDate="+document.getElementById('fromDate').value+"&toDate="+document.getElementById('toDate').value,
				dataType:"json",
				success: function(data){
					$('#resultsTbl').empty();
					if(data.Results.length){
						var grp="";
						var dates="";
						var i=1;
						$.each(data.Results, function(key,val){	
							$.each(val["servArray"], function(ke, va){
								if(grp=="" || grp!=va.testGrpName){
									grp=	va.testGrpName;
									if(va.testGrpName!=""){
										k="<tr class=spaceUnder><td></td><td width=50% ><b>"+va.testGrpName+"</b></td><td ><b>"+va.time+"</b></td></tr></br>"
										$("#resultsTbl").append(k);
										k="";
									}
								}
								if(va.testGrpName!=""){
									k="<tr ><td width=10%><input type=checkbox id=test"+i+" name=test"+i+" /></td><td width=50% >"+va.testDesc+"</td><td width=40%>"+va.time+"</td></tr>";
									$("#resultsTbl").append(k);
									k="";
									if(va.resultType=='Template'){
										k="<tr class=spaceUnder><td></td><td>RESULT:</td><td><a href=javascript:labTemplateResult('"+va.labResultId+"')><img src=images/flow_text.gif></a></td></tr>";
										$("#resultsTbl").append(k);
										k="";
									}else if(va.resultType=='Fixed'){
										k="<tr class=spaceUnder><td></td><td>RESULT:"+va.result+"</td></tr>";
										$("#resultsTbl").append(k);
										k="";
									}else{
										if(va.prefix=='H' || va.prefix=='HA'){
											k="<tr class=spaceUnder><td></td><td>RESULT:<a href=# title=Normal&nbsp;Range&nbsp;:-&nbsp;"+va.range+"&#013;Performed&nbsp;By&nbsp;:-&nbsp;"+va.reportedBy+" >"+va.result+"</a></td><td width=2%><img src=images/highValue_icon.gif></td></tr>";
											$("#resultsTbl").append(k);
											k="";
										}else if(va.prefix=='L' || va.prefix=='LA'){
											k="<tr class=spaceUnder><td></td><td>RESULT:<a href=# title=Normal&nbsp;Range&nbsp;:-&nbsp;"+va.range+"&#013;Performed&nbsp;By&nbsp;:-&nbsp;"+va.reportedBy+">"+va.result+"</a></td><td width=2%><img src=images/lowValue_icon.gif></td></tr>";
											$("#resultsTbl").append(k);
											k="";
										}else{
											k="<tr class=spaceUnder ><td></td><td>RESULT:<a href=# title=Normal&nbsp;Range&nbsp;:-&nbsp;"+va.range+"&#013;Performed&nbsp;By&nbsp;:-&nbsp;"+va.reportedBy+">"+va.result+"</a></td><td width=2%><img src=images/rightValue_icon.gif></td></tr>";
											$("#resultsTbl").append(k);
											k="";
										}
									}
								}else{
									k="<tr ><td width=10%><input type=checkbox id=test"+i+" name=test"+i+" /></td><td width=50% ><b>"+va.testDesc+"</b></td><td width=40% >"+va.time+"</td></tr>";
									$("#resultsTbl").append(k);
									k="";
									if(va.resultType=='Template'){
										k="<tr class=spaceUnder><td></td><td>RESULT:&nbsp;&nbsp;</td><td><a href=javascript:labTemplateResult('"+va.labResultId+"')><img src=images/flow_text.gif></a></td></tr>";
										$("#resultsTbl").append(k);
										k="";
									}else if(va.resultType=='Fixed'){
										k="<tr class=spaceUnder><td></td><td>RESULT:&nbsp;&nbsp;"+va.result+"</td></tr>";
										$("#resultsTbl").append(k);
										k="";
									}else{
										if(va.prefix=='H' || va.prefix=='HA'){
											k="<tr class=spaceUnder><td></td><td width=50%>RESULT:&nbsp;&nbsp;<a href=# title=Normal&nbsp;Range&nbsp;:-&nbsp;"+va.range+"&#013;Performed&nbsp;By&nbsp;:-&nbsp;"+va.reportedBy+" >"+va.result+"</a></td><td width=2% ><img src=images/highValue_icon.gif></td></tr>";
											$("#resultsTbl").append(k);
											k="";
										}else if(va.prefix=='L' || va.prefix=='LA'){
											k="<tr class=spaceUnder ><td></td><td width=50% >RESULT:&nbsp;&nbsp;<a href=# title=Normal&nbsp;Range&nbsp;:-&nbsp;"+va.range+"&#013;Performed&nbsp;By&nbsp;:-&nbsp;"+va.reportedBy+">"+va.result+"</a></td><td width=2% ><img src=images/lowValue_icon.gif></td></tr>";
											$("#resultsTbl").append(k);
											k="";
										}else{
											k="<tr class=spaceUnder><td></td><td width=50% >RESULT:&nbsp;&nbsp;<a href=# title=Normal&nbsp;Range&nbsp;:-&nbsp;"+va.range+"&#013;Performed&nbsp;By&nbsp;:-&nbsp;"+va.reportedBy+">"+va.result+"</a></td><td width=2% ><img src=images/rightValue_icon.gif></td></tr>";
											$("#resultsTbl").append(k);
											k="";
										}
									}
								}
								i++;
							});
						});
					}
				}
			});
		}
		function labTemplateResult(labResultId){
			var url="doctorWorkListAction.do?dispatch=getLabTemplateResult&resultId="+labResultId;
			var targetWin = window.open(url,'123','scrollbars=yes;dialogWidth:700; dialogHeight:600; dialogLeft:150px; dialogTop:70px;');
		}
	</script>
</body>
</html>