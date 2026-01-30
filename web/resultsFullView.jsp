<html>
<head>
	<style>
		#wrapper1 {
			background-color: #fff;
			border: 2px solid #ffffff;
			border-radius: 10px;
			box-shadow: 0 0 3px #aaaaaa;
			height: auto;
			min-height:100%;
			width: 100%;
			overflow: auto;
			height: 100%;
		}
		TD.COLUMNHEADERCENTERICONS14 {
			BORDER-BOTTOM: #70bb67 1px solid;
			BORDER-LEFT: #70bb67 2px solid;
			PADDING-BOTTOM: 3px;
			BACKGROUND-COLOR: #f0f7eb;
			PADDING-LEFT: 3px;
			PADDING-RIGHT: 3px;
			BORDER-COLLAPSE: collapse;
			FONT-FAMILY: Verdana;
			COLOR: #000000;
			FONT-SIZE: 8pt;
			FONT-WEIGHT: bold;
			PADDING-TOP: 3px
		}
		.gridData {
				background-color: #DADADA;
				height:18px;
				font-family: Verdana, Arial, Helvetica, sans-serif;
				font-size: 8pt;
				color: #000000;
				font-weight:normal;
				text-align:left;
				padding-left:10px;
				padding-right:10px;
				vertical-align:middle;
				border-bottom:1px;
				border-top:0px;
				border-left:0px;
				border-right:0px;
				border-style:solid;
				border-color:#EEEEEE;
		}
		tr.spaceUnder td {
			padding-top: 15px;
		}
	</style>
	<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
	<link type="text/css" rel="stylesheet" href="css/style.css"/>
	<script src="autocompleteManager/cgslJquery.js"></script>    
	<script src="autocompleteManager/jquery-ui.js"></script>
	<script>
		
		$(document).ready(function() {
			document.getElementById('episodeId').value='<%=request.getParameter("episodeId")%>';
			document.getElementById('patientId').value='<%=request.getParameter("patientId")%>';
			getResults();
		});
		
		function getResults(){
			$.ajax({
				type: "POST",
				url: "clinicalRecordAjaxAction.do?dispatch=getResults&patientId="+document.getElementById('patientId').value+"&episodeId="+document.getElementById('episodeId').value,
				dataType:"json",
				success: function(data){
					$('#resultsTbl').empty();
					if(data.Results.length){
						$.each(data.Results, function(key,val){	
							if(val.servGroupName =='Lab Services'){
								k="<tr><td colspan='5' class='COLUMNHEADERCENTERICONS14'>"+val.servGroupName+"</td></tr>"
								$("#resultsTbl").append(k);
								k="";
								var grp="";
								var d="";
								$.each(val["servArray"], function(ke, va){
									if(d=="" || d!=va.date){
										d=va.date;
										k="<tr class=hder><td colspan='5' ><center><b>"+va.date+"</b></center></td></tr>";
										$("#resultsTbl").append(k);
										k="";
									}
									if(grp=="" || grp!=va.testGrpName){
										grp=	va.testGrpName;
										if(va.testGrpName!=""){
											k="<tr class=spaceUnder><td colSpan='2'><b>"+va.testGrpName+"</b></td><td colSpan='3' align=right><b>"+va.dateAndTime+"</b></td></tr>"
										}else{
											k="<tr><td colSpan='4'><b>"+va.testGrpName+"</b></td><td></td></tr>"
										}
										$("#resultsTbl").append(k);
										k="";
									}else{
										k="<tr><td></td></tr>"
										$("#resultsTbl").append(k);
										k="";
									}
									if(va.testGrpName!=""){
										if(va.prefix=='H' || va.prefix=='HA'){
											if(va.resultType=='Template'){
												k="<tr><td width=5%><a href=javascript:displayRow('"+va.labResultId+"') ><img id=plus src=images/icon_plus.jpg></a></td><td colspan='2'>"+va.testDesc+"</td><td><a href=javascript:labTemplateResult('"+va.labResultId+"')><img src=images/flow_text.gif></a></td><td></td></tr>"
											}else if(va.resultType=='Fixed'){
												k="<tr><td width=5%><a href=javascript:displayRow('"+va.labResultId+"') ><img id=plus src=images/icon_plus.jpg></a></td><td colspan='3'>"+va.testDesc+"</td><td>"+va.result+"</td><td></td><td></td></tr>"
											}else{
												k="<tr><td width=5%><a href=javascript:displayRow('"+va.labResultId+"') ><img id=plus src=images/icon_plus.jpg></a></td><td width=45%>"+va.testDesc+"</td><td width=50%>"+va.result+"</td><td width=2%><img src=images/highValue_icon.gif></td><td width=2%><a href=javascript:graphSFS('"+va.episodeId+"','"+va.testId+"') title=Graph><img src=images/graph_icon.gif></a></td></tr>"
											}
										}else if(va.prefix=='L' || va.prefix=='LA'){
											if(va.resultType=='Template'){
												k="<tr><td><a href=javascript:displayRow('"+va.labResultId+"') ><img id=plus src=images/icon_plus.jpg></a></td><td colspan='2'>"+va.testDesc+"</td><td><a href=javascript:labTemplateResult('"+va.labResultId+"')><img src=images/flow_text.gif></a></td><td></td></tr>"
											}else if(va.resultType=='Fixed'){
												k="<tr><td><a href=javascript:displayRow('"+va.labResultId+"') ><img id=plus src=images/icon_plus.jpg></a></td><td colspan='3'>"+va.testDesc+"</td><td>"+va.result+"</td><td></td><td></td></tr>"
											}else{
												k="<tr><td><a href=javascript:displayRow('"+va.labResultId+"') ><img id=plus src=images/icon_plus.jpg></a></td><td width=45%>"+va.testDesc+"</td><td width=50%>"+va.result+"</td><td width=2%><img src=images/lowValue_icon.gif></td><td width=2%><a href=javascript:graphSFS('"+va.episodeId+"','"+va.testId+"') title=Graph><img src=images/graph_icon.gif></a></td></tr>"
											}
										}else{
											if(va.resultType=='Template'){
												k="<tr><td><a href=javascript:displayRow('"+va.labResultId+"') ><img id=plus src=images/icon_plus.jpg></a></td><td colspan='2'>"+va.testDesc+"</td><td><a href=javascript:labTemplateResult('"+va.labResultId+"')><img src=images/flow_text.gif></a></td><td></td></tr>"
											}else if(va.resultType=='Fixed'){
												k="<tr><td><a href=javascript:displayRow('"+va.labResultId+"') ><img id=plus src=images/icon_plus.jpg></a></td><td colspan='3'>"+va.testDesc+"</td><td>"+va.result+"</td><td></td><td></td></tr>"
											}else{
												k="<tr><td><a href=javascript:displayRow('"+va.labResultId+"') ><img id=plus src=images/icon_plus.jpg></a></td><td width=45%>"+va.testDesc+"</td><td width=50%>"+va.result+"</td><td width=2%><img src=images/rightValue_icon.gif></td><td width=2%><a href=javascript:graphSFS('"+va.episodeId+"','"+va.testId+"') title=Graph><img src=images/graph_icon.gif></a></td></tr>"
											}
										}
										$("#resultsTbl").append(k);
										k="";
										if(va.resultType=='Template' || va.resultType=='Fixed'){
											k="<tr id="+va.labResultId+" style=display:none><td colSpan='5' class=gridData>Reported By :"+va.reportedBy+" <br/>Patient Class:"+va.patientType+"</td></tr>";
										}else{
											k="<tr id="+va.labResultId+" style=display:none><td colSpan='5' class=gridData>Normal Range :"+va.range+" <br/> Reported By :"+va.reportedBy+" <br/>Patient Class:"+va.patientType+"</td></tr>";
										}
										$("#resultsTbl").append(k);
										k="";
									}else{
										if(va.prefix=='H' || va.prefix=='HA'){
											if(va.resultType=='Template'){
												k="<tr><td><a href=javascript:displayRow('"+va.labResultId+"') ><img id=plus src=images/icon_plus.jpg></a></td><td colspan='2'><b>"+va.testDesc+"</b></td><td><a href=javascript:labTemplateResult('"+va.labResultId+"')><img src=images/flow_text.gif></a></td><td></td></tr>"
											}else if(va.resultType=='Fixed'){
												k="<tr><td><a href=javascript:displayRow('"+va.labResultId+"') ><img id=plus src=images/icon_plus.jpg></a></td><td colspan='2'><b>"+va.testDesc+"</b></td><td>"+va.result+"</td><td></td></tr>"
											}else{
												k="<tr><td><a href=javascript:displayRow('"+va.labResultId+"') ><img id=plus src=images/icon_plus.jpg></a></td><td width=45%><b>"+va.testDesc+"</b></td><td width=50%>"+va.result+"</td><td width=2%><img src=images/highValue_icon.gif></td><td width=2%><a href=javascript:graphSFS('"+va.episodeId+"','"+va.testId+"') title=Graph><img src=images/graph_icon.gif></a></td></tr>"
											}
										}else if(va.prefix=='L' || va.prefix=='LA'){
											if(va.resultType=='Template'){
												k="<tr><td><a href=javascript:displayRow('"+va.labResultId+"') ><img id=plus src=images/icon_plus.jpg></a></td><td colspan='2'><b>"+va.testDesc+"</b></td><td><a href=javascript:labTemplateResult('"+va.labResultId+"')><img src=images/flow_text.gif></a></td><td></td></tr>"
											}else if(va.resultType=='Fixed'){
												k="<tr><td><a href=javascript:displayRow('"+va.labResultId+"') ><img id=plus src=images/icon_plus.jpg></a></td><td colspan='2'><b>"+va.testDesc+"</b></td><td>"+va.result+"</td><td></td></tr>"
											}else{
												k="<tr><td><a href=javascript:displayRow('"+va.labResultId+"') ><img id=plus src=images/icon_plus.jpg></a></td><td width=45%><b>"+va.testDesc+"</b></td><td width=50%>"+va.result+"</td><td width=2%><img src=images/lowValue_icon.gif></td><td width=2%><a href=javascript:graphSFS('"+va.episodeId+"','"+va.testId+"') title=Graph><img src=images/graph_icon.gif></a></td></tr>"
											}	
										}else {
											if(va.resultType=='Template'){
												k="<tr><td><a href=javascript:displayRow('"+va.labResultId+"') ><img id=plus src=images/icon_plus.jpg></a></td><td colspan='2'><b>"+va.testDesc+"</b></td><td><a href=javascript:labTemplateResult('"+va.labResultId+"')><img src=images/flow_text.gif></a></td><td></td></tr>"
											}else if(va.resultType=='Fixed'){
												k="<tr><td><a href=javascript:displayRow('"+va.labResultId+"') ><img id=plus src=images/icon_plus.jpg></a></td><td colspan='2'><b>"+va.testDesc+"</b></td><td>"+va.result+"</td><td></td></tr>"
											}else{
												k="<tr><td><a href=javascript:displayRow('"+va.labResultId+"') ><img id=plus src=images/icon_plus.jpg></a></td><td width=45%><b>"+va.testDesc+"</b></td><td width=50%>"+va.result+"</td><td width=2%><img src=images/rightValue_icon.gif></td><td width=2%><a href=javascript:graphSFS('"+va.episodeId+"','"+va.testId+"') title=Graph><img src=images/graph_icon.gif></a></td></tr>"
											}
										}
										$("#resultsTbl").append(k);
										k="";
										if(va.resultType=='Template' || va.resultType=='Fixed'){
											k="<tr id="+va.labResultId+" style=display:none><td colSpan='5' class=gridData>Reported By :"+va.reportedBy+" <br/> Patient Class:"+va.patientType+"</td></tr>";
										}else{
											k="<tr id="+va.labResultId+" style=display:none><td colSpan='5' class=gridData>Normal Range :"+va.range+" <br/> Reported By :"+va.reportedBy+" <br/> Patient Class:"+va.patientType+"</td></tr>";
										}
										$("#resultsTbl").append(k);
										k="";
									}	
								});
							}else if(val.servGroupName =='RADIOLOGY'){
								//alert("Kukki");
								k="<tr><td colspan='5' class='COLUMNHEADERCENTERICONS14'>"+val.servGroupName+"</td></tr>"
								$("#resultsTbl").append(k);
								k="";
								$.each(val["servArray"], function(ke, va){
									if(va.pageId == 'Verified'){
									//	alert("v");
										k="<tr><td></td><td>"+va.service+"</td><td><b>"+va.date+"</b></td><td><a href=javascript:radilogySFS('"+va.patResultId+"')><img src=images/radiology_icon.png></a></td><td><a href=javascript:radResult('"+va.patResultId+"')><img src=images/radiologyResult_icon.png></a><div id=rad123 class='"+va.patResultId+"' style=display:none>'"+va.result+"'</div></td></tr>";
									}else{
									//	alert("e");
										k="<tr><td></td><td>"+va.service+"</td><td><b>"+va.date+"</b></td><td><a href=javascript:radilogySFS('"+va.serviceId+"')><img src=images/radiology_icon.png></a></td><td><a href=javascript:radResult('"+va.serviceId+"')><img src=images/radiologyResult_icon.png></td></tr>";
									}
									$("#resultsTbl").append(k);
									k="";
								});
							}else if(val.servGroupName =='CARDIOLOGY'){
								k="<tr><td colspan='5' class='COLUMNHEADERCENTERICONS14'>"+val.servGroupName+"</td></tr>"
								$("#resultsTbl").append(k);
								k="";
								$.each(val["servArray"], function(ke, va){
									k="<tr><td></td><td>"+va.service+"</td><td><b>"+va.date+"</b></td><td><a href=javascript:cardiologyResult('"+va.cardId+"','"+va.servId+"')><img src=images/radiologyResult_icon.png></a><div id=rad123 class='"+va.cardId+"' style=display:none>'"+va.result+"'</div></td></tr>";
									$("#resultsTbl").append(k);
									k="";
								});
							}else{
								k="<tr><td colspan='5' class='COLUMNHEADERCENTERICONS14'>"+val.servGroupName+"</td></tr>"
								$("#resultsTbl").append(k);
								k="";
								$.each(val["servArray"], function(ke, va){
									k="<tr><td></td><td>"+va.service+"</td><td><b>"+va.date+"</b></td><td><img src=images/flow_text.gif></td></tr>";
									$("#resultsTbl").append(k);
									k="";
								});
							}
						});
					}
				}
			});
		}
		
		function displayRow(result){
			var res='#'+result
			$(res).toggle();
		}
		function graphSFS(episodeId,testId){
			var url='graphSFS.jsp?episodeId='+episodeId+'&testId='+testId;
			window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
		}
		function radilogySFS(value){
			
			value = value;
			var url='http://191.191.192.1/Launch_Viewer.asp?Username=hisuser&Password=hisuser&AccessionNumber='+value;
			window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
		}
		function radResult(value){
			//alert("Hii");
			var url="doctorWorkListAction.do?dispatch=getRadiologyResult&patientId="+document.getElementById('patientId').value+"&episodeId="+document.getElementById('episodeId').value+"&id="+value;
			var targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
		}
		function labTemplateResult(labResultId){
			var url="doctorWorkListAction.do?dispatch=getLabTemplateResult&resultId="+labResultId;
			var targetWin = window.open(url,'123','scrollbars=yes;dialogWidth:1000; dialogHeight:650;');
		}
		function cardiologyResult(result,servId){
			var url="doctorWorkListAction.do?dispatch=getCardiologyResult&patientId="+document.getElementById('patientId').value+"&episodeId="+document.getElementById('episodeId').value+"&cardId="+result+"&servId="+servId;
			var targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
		}
	</script>

</head>
<body>
	<div id="content">            
        <div id="wrapper1">
		<div style="height:auto" id="titletxt">
				<b><h3>Results(Lab,Radiology and Cardiology)</h3></b>
			</div>
			<form  name="clinicalForm" id="clinicalForm">
				<table id="searchData"  border="0" align="center" width="100%">
					<tr>
						<td>
							<table width="100%" id="resultsTbl" name="resultsTbl">
													
							</table>	
						</td>
					</tr>
					<input type="hidden" id="episodeId" name="episodeId"/>
					<input type="hidden" id="patientId" name="patientId"/>
				</table>
			</form>
		</div>		
	</div>
</body>
</html>