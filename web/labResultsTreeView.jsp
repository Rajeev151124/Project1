
<html>
<head>
	
	<link type="text/css" rel="stylesheet" href="css/jquery-tCGSL.css">
	<link type="text/css" rel="stylesheet" href="css/generic.css"/>
	<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
	<link type="text/css" rel="stylesheet" href="css/style.css"/>
	<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
	<link type="text/css" rel="stylesheet" href="css/template.css"/>	
	<link rel="stylesheet" type="text/css" href="css/jquery-ui.css">
	<script src="autocompleteManager/cgslJquery.js"></script>    
	<script src="autocompleteManager/jquery-ui.js"></script>
	<script type="text/javascript" src="js/jquery.blockUI.js"></script>
	
	<link href="js/src/skin-win7/ui.fancytree.css" rel="stylesheet" type="text/css">
	<script src="js/src/jquery.fancytree.js" type="text/javascript"></script>
	<style>
		#tree {
		  vertical-align: top;
		  width: 250px;
		}
		iframe {
		  border: 0px dotted gray;
		}
		.fancytree-icon{
			display:none !important;
		}
		#wrapper1 {
			background-color: #fff;
			border: 2px solid #ffffff;
			border-radius: 10px;
			box-shadow: 0 0 3px #aaaaaa;
			height: auto;
			min-height:100%;
			width: 100%;
		}
		.gridData{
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
		.COLUMNHEADERCENTERICONS14 {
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
		  .cTContainer { overflow: hidden; padding: 2px; }
    .cTContainer table { table-layout: fixed; border-width: 0px; }
    
    .relativeContainer { position: relative; overflow: hidden;}    
    .fixedTB { position: absolute; z-index: 11; font-weight: bold;} 
    .fixedTB table tr td { background-color: #F1F1F1; }
    .leftContainer { position: absolute; overflow: hidden;  }
    .rightContainer { position: absolute; overflow: hidden;  }
    .leftSBWrapper { position: relative; z-index: 10; }
    .topSBWrapper { position: relative; z-index: 10; width: 100%; }
    .topSBWrapper table tr td { background-color: #F1F1F1; font-weight: bold; }
    .SBWrapper { width: 100%; overflow: auto; }
    
	.cTContainer td { overflow: hidden; padding: 2px 2px; border: 1px solid #000;}
    .leftContainer table tr { background-color: #F1F1F1; }
	.cTContainer table tr:nth-child(2n) {
		background-color: #FFEBCD;
	}

	</style>
	</head>
<body>
	<div id="content">            
		<div id="wrapper1">
			<div style="" id="titletxt">
			   <h3>Lab Results</h3>    
			</div>
			<FORM name="labResults"  id="labResults" >
				<table width="100%">
					<tr>
						<td>From Date
						<input type="text" id="fromDate" name="fromDate" class="input_field_medium validate[custom[custdate]] text-input datepicker" value="" /></td>
						<td>To Date
						<input type="text" id="toDate" name="toDate" class="input_field_medium validate[custom[custdate]] text-input datepicker" value="" /></td>
						<td>View Mode</td>
						<td>
							<input type="radio" id="treeChart" name="viewMode" value="Tree" checked="checked"/>Tree View
							<input type="radio" id="flowChart" name="viewMode" value="Flow" />Flow Chart
						</td>
					</tr>
					<tr>
						<td align="right">Encounter Id</td>
						<td><input type="text" id="episodeId" name="episodeId" /></td>
						<td colSpan="2" align="right">
							<input type="button" id="search" name="search" value="Search" />
							<input type="button" id="clear" name="clear" value="Clear" onClick="reset()" />
						</td>
					</tr>
				</table>
				<div id="tableContainer" class="tableContainer">
				<table id="flowChartTable" style="display:none" width="100%" >
					<tr>
					<td>
						<table width="100%" cellspacing="1" cellpadding="0" align="center" id="resultsTbl"></table>
					</td>
					</tr>
				</table>
				</div>
				
				<table id="treeViewTable" width="100%" >
					<colgroup>
						<col width="300px" valign="top">
						<col width="90%">
					</colgroup>
					<tr >
						<td valign="top">
							<div  class="tree"> </div>
						</td>
						<td>
						  <iframe id="frame" src="" name="contentFrame" width="100%" height="575"
							  scrolling="yes" marginheight="0" marginwidth="0" frameborder="0">
							<p>Your browser does not support iframes</p>
						  </iframe>
						</td>
						<td>
							<input type="hidden" id="patientId" name="patientId" />
						</td>
					</tr>
					<tr>
					<th class="tblFooters" align="right"  colspan="2">
						<input type="button" id="print" name="print" value="Print" style="display:none;" onClick="openPrint()" />
					</th>
					</tr>
				</table> 
			</form>
		</div>
	</div>
	<script>
		$(function() {
			var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
			previousValue = "";
			$('#fromDate').datepicker({
				maxDate: new Date,
				dateFormat: 'dd/mm/yy',
				changeMonth: true,
				changeYear: true,
			});
			$('#toDate').datepicker({
				maxDate: new Date,
				dateFormat: 'dd/mm/yy',
				changeMonth: true,
				changeYear: true,
			});
			$( "#episodeId" ).autocomplete({
				minLength: 3,
				source: "ajaxAction.do?dispatch=searchAllEpisodesForPatient&patientId="+'<%=request.getParameter("patientId")%>',
				open: function(event, ui) {
				$(this).autocomplete("widget").css({
					"width": 500
				});					
				},
				select: function( event, ui ) {
					$( "#episodeId" ).val( ui.item.epsiodeId);
					document.getElementById("episodeId").readOnly=true;
					return false;
				},
				change: function( event, ui ) {
					if(ui.item==null){
						document.getElementById("episodeId").value='';
						return false;
					}else{
						document.getElementById("episodeId").readOnly=true;
					}
				}
			}).keyup(function() {
				var isValid = false;
				for (i in validOptions) {
					if (validOptions[i]==(this.value.slice(-1))) {
						isValid = true;
					}
				}
				if (isValid) {
					this.value = previousValue
				} else {
					previousValue = this.value;
				}
			}).data( "uiAutocomplete" )._renderItem = function( ul, item ) {
				return $( "<li>" )
				.append( "<a>" + item.patientId +"-"+item.patName+"-"+item.epsiodeId+"</a>" )
				.appendTo( ul );
				
			};
			
		});
		
		function openPrint(){
			w = 835;
			h = 650;
			var left 		= 	(screen.width/2)-(w/2)+85;
			var top 		= 	(screen.height/2)-(h/2)-32;
			//window.open('labPrint.jsp','Lab Results Print','toolbar=no, location=no, directories=no, status=no, menubar=no, scrollbars=yes, resizable=no, copyhistory=no, width=835, height=450, top='+top+', left='+left);
		}
		function reset(){
			$('#fromDate').val('');
			$('#toDate').val('');
			$('#episodeId').val('');
			document.getElementById("episodeId").readOnly=false;
		}
		$('#search').live('click', function (event) {
			var fromDate = $('#fromDate').val();
			var toDate	= $('#toDate').val();
			var episodeId	= $('#episodeId').val();
			if( (fromDate=="" && toDate=="") && episodeId=="") {
				jQuery.blockUI({ 
					theme:     true, 
					title:    'Lab Results ', 
					message:  'Please Enter any search criteria', 
					timeout:   2000 
				});
			}else if(episodeId=="" && (fromDate=="" || toDate=="")){
				jQuery.blockUI({ 
					theme:     true, 
					title:    'Lab Results ', 
					message:  'Please Enter Date Peroid From and To', 
					timeout:   2000 
				});
			}else{
				if(document.getElementById('treeChart').checked){
					document.getElementById("flowChartTable").style.display	=	"none";
					document.getElementById("treeViewTable").style.display	=	"table";
					getResultsInTreeView();
					if(episodeId!=""){
						var strLink = "labTest.jsp?patientId="+document.getElementById('patientId').value+"&episodeId="+document.getElementById('episodeId').value;
						document.getElementById("frame").setAttribute("src",strLink);
					}else{
						var strLink = "labTest.jsp?patientId="+document.getElementById('patientId').value+"&fromDate="+fromDate+"&toDate="+toDate;
						document.getElementById("frame").setAttribute("src",strLink);
					}
				}else if(document.getElementById('flowChart').checked){
					document.getElementById("treeViewTable").style.display	=	"none";
					document.getElementById("flowChartTable").style.display	=	"table";
					getResultsInFlowChart();
				}
			}
		});
		function fixedHeaderAndFirstColumn() {
			var outerWidth;	
			$.fn.cTable = function(o) {        
				this.wrap('<div class="cTContainer" />');
				this.wrap('<div class="relativeContainer" />');    
				//Update below template as how you have it in orig table
				var origTableTmpl = '<table cellspacing="1" cellpadding="0" align="center" width="95%" ></table>';            
				//get row 1 and clone it for creating sub tables
				var row1 = this.find('tr').slice(0, o.fRows).clone();
				var r1c1ColSpan = 0;
				for (var i = 0; i < o.fCols; i++ ) {
					r1c1ColSpan += this[0].rows[0].cells[i].colSpan;
				}
				
				//create table with just r1c1 which is fixed for both scrolls
				var tr1c1 = $(origTableTmpl);
				row1.each(function () {            
					var tdct = 0;
					$(this).find('td').filter( function () {
						tdct += this.colSpan;
						return tdct > r1c1ColSpan;
					}).remove();                
				});
				row1.css('outline','thin solid');
				row1.appendTo(tr1c1);
				tr1c1.wrap('<div class="fixedTB" />');
				tr1c1.parent().prependTo(this.closest('.relativeContainer'));
						   
				//create a table with just c1        
				var c1= this.clone().prop({'id': ''});
				c1.find('tr').slice(0, o.fRows).remove();
			//	c1.find('tr').css('outline','thin solid');
				c1.find('tr').css('width','80px');
				c1.find('tr').each(function (idx) {
					var c = 0; 
					$(this).find('td').filter(function () {
						c += this.colSpan;
						return c > r1c1ColSpan;
					}).remove();           
				});
				
				var prependRow = row1.first().clone();
				prependRow.find('td').empty();
				c1.prepend(prependRow).wrap('<div class="leftSBWrapper" />')
				c1.parent().wrap('<div class="leftContainer" />');            
				c1.closest('.leftContainer').insertAfter('.fixedTB');
				
				//create table with just row 1 without col 1
				var r1 = $(origTableTmpl);
				row1 = this.find('tr').slice(0, o.fRows).clone();
				row1.each(function () {
					var tds = $(this).find('td'), tdct = 0;
					tds.filter (function () {
						tdct += this.colSpan;
						return tdct <= r1c1ColSpan;
					}).remove();
				});
				row1.appendTo(r1);
				r1.wrap('<div class="topSBWrapper" />')
				r1.parent().wrap('<div class="rightContainer" />')  
				r1.closest('.rightContainer').appendTo('.relativeContainer');
				
				$('.relativeContainer').css({'width': 'auto', 'height': o.height});
				
				this.wrap('<div class="SBWrapper"> /')        
				this.parent().appendTo('.rightContainer');    
				this.prop({'width': o.width});    
				
				var tw = 0;
				//set width and height of rendered tables
				for (var i = 0; i < o.fCols; i++) {
					tw += $(this[0].rows[0].cells[i]).outerWidth(true);
				}
				tr1c1.width(80);
				// c1.width(tw);
				
				$('.rightContainer').css('left', tr1c1.outerWidth(true));
				
				for (var i = 0; i < o.fRows; i++) {
					var tr1c1Ht = $(c1[0].rows[i]).outerHeight(true);
					var thisHt = $(this[0].rows[i]).outerHeight(true);
					var finHt = (tr1c1Ht > thisHt)?tr1c1Ht:thisHt;
					$(tr1c1[0].rows[i]).height(finHt);
					$(r1[0].rows[i]).height(20.5);
				}
				$('.leftContainer').css({'top': tr1c1.outerHeight(true), 'width': tr1c1.outerWidth(true)});
				
				var rtw = $('.relativeContainer').width() - tw;
				$('.rightContainer').css({'width' : rtw, 'height': o.height, 'max-width': o.width - tw});    
				
				var trs = this.find('tr');
				trs.slice(1, o.fRows).remove();
				trs.slice(0, 1).find('td').empty();
			//	trs.css('outline','thin solid');
				trs.each(function () {
					var c = 0; 
					$(this).find('td').filter(function () {
						c += this.colSpan;
						return c <= r1c1ColSpan;
					}).remove(); 
				});

				r1.width(this.outerWidth(true));

				outerWidth = this.outerWidth(true);
				for (var i = 1; i < c1[0].rows.length; i++) {
					var c1Ht = $(c1[0].rows[i]).outerHeight(true);
					var thisHt = $(this[0].rows[i]).outerHeight(true);
					var finHt = (c1Ht > thisHt)?c1Ht:thisHt;
					$(c1[0].rows[i]).height(finHt);
					$(this[0].rows[i]).height(finHt);
				}

				$('.SBWrapper').css({'height': $('.relativeContainer').height() - $('.topSBWrapper').height()});            
				
				$('.SBWrapper').scroll(function () {
					var rc = $(this).closest('.relativeContainer');
					var lfW = rc.find('.leftSBWrapper');
					var tpW = rc.find('.topSBWrapper');
					
					lfW.css('top', ($(this).scrollTop()*-1));
					tpW.css('left', ($(this).scrollLeft()*-1));        
				});
				$(window).resize(function () {
					$('.rightContainer').width(function () {
						return $(this).closest('.relativeContainer').outerWidth() - $(this).siblings('.leftContainer').outerWidth();
					});
											   
				});
			}
			$('#resultsTbl').cTable({
				width: outerWidth,
				height: 565,
				fCols: 1,
				fRows: 1
			});
		}
		$(document).ready(function() {
			document.getElementById('patientId').value='<%=request.getParameter("patientId")%>';
			document.getElementById('episodeId').value='<%=request.getParameter("episodeId")%>';
			document.getElementById('fromDate').value = window.opener.document.getElementById('admDate').innerHTML;
			var stamp = new Date();
			document.getElementById('toDate').value = ((stamp.getDate() < 10 ? '0' : '') + stamp.getDate())+"/"+((stamp.getMonth() < 9 ? '0' : '') + (stamp.getMonth() + 1))+"/"+(stamp.getFullYear());
			var strLink = "labTest.jsp?patientId="+document.getElementById('patientId').value+"&episodeId="+document.getElementById('episodeId').value;
			document.getElementById("frame").setAttribute("src",strLink);
			getResultsInTreeView();
			document.getElementById('episodeId').value='';
		});
		function getResultsInTreeView(){
			var res='';
			$.ajax({
				type: "POST",
				url: "clinicalRecordAjaxAction.do?dispatch=getLabResults&patientId="+document.getElementById('patientId').value+"&episodeId="+document.getElementById('episodeId').value+"&fromDate="+document.getElementById('fromDate').value+"&toDate="+document.getElementById('toDate').value,
				dataType:"json",
				success: function(data){
					if(data.Results.length){
						$.each(data.Results, function(key,val){	
							if(val.servGroupName =='Lab Services' || val.servGroupName =='Laboratory'){
								var grp="";
								var d="";
								var test = "";
								//res='<ul ><li><a href="labTest.jsp?patientId='+document.getElementById('patientId').value+'&episodeId='+document.getElementById('episodeId').value+'&fromDate='+document.getElementById('fromDate').value+'&toDate='+document.getElementById('toDate').value+'">Laboratory</a><ul>';
								res='<ul ><li>Laboratory<ul>';
								$.each(val["servArray"], function(ke, va){
									if(d=="" || d!=va.date){
										if(d==""){
											res += '<li class="expanded folder">'+va.date+'<ul>';
										}else if(test=="testOnly"){
											grp="";
											res += '</ul><li class="expanded folder">'+va.date+'<ul>';
										}else{
											grp="";
											res += '</ul></li></ul><li class="expanded folder">'+va.date+'<ul>';
										}
										d=va.date;
									}
									if(grp=="" || grp!=va.testGrpName){
										if(va.testGrpName!=""){
											if(grp==""){
												res+='<li><a href="labTest.jsp?testGrpId='+va.testGrpId+'&grpDate='+va.date+'&patientId='+document.getElementById('patientId').value+'">'+va.testGrpName+'</a><ul>'
											}else{
												res += '</ul></li><li><a href="labTest.jsp?testGrpId='+va.testGrpId+'&grpDate='+va.date+'&patientId='+document.getElementById('patientId').value+'">'+va.testGrpName+'</a><ul>'
											}
										}else if(grp!="" && va.testGrpName==""){
											res += '</ul></li>';
											test = "testOnly";
										}
										grp	= va.testGrpName;
									}
									if(va.testGrpName!=""){
										res += '<li><a href="labTest.jsp?resultId='+va.labResultId+' ">'+va.testDesc+'</a></li>'
									}else{
										res += '<li><a href="labTest.jsp?resultId='+va.labResultId+' ">'+va.testDesc+'</a></li>'
									}	
								});
								res += '</li></ul></li></ul>'
								$('#tree').remove();
								var treeHolder = $('<div id="tree"></div>');
								$('.tree').append(treeHolder);
								$('#tree').html(res);

								var fancytreeNode = $('#tree').fancytree({
								  //autoCollapse: true,
									minExpandLevel: 1,
									postinit: function(isReloading, isError) {
										this.reactivate();
									},
									focus: function(event, data) {
									// Auto-activate focused node after 1 seconds
									  data.node.scheduleAction("activate", 1000);
									},
								  
								    activate: function(event, data) {
										var node = data.node;
										if( node.data.href ){
											//window.open(node.data.href, node.data.target);
											// or open target in iframe
											$("[name=contentFrame]").attr("src", node.data.href);
										}
									}
								});

							}
						});
					}
				}
			});
		}
		function getResultsInFlowChart(){
			$.ajax({
				type: "POST",
				url: "clinicalRecordAjaxAction.do?dispatch=getLabResultsInFlowChart&patientId="+document.getElementById('patientId').value+"&episodeId="+document.getElementById('episodeId').value+"&fromDate="+document.getElementById('fromDate').value+"&toDate="+document.getElementById('toDate').value,
				dataType:"json",
				success: function(data){
					$('#flowChartTable').empty();
					var mytable = $('<table width="100%" cellspacing="1" cellpadding="0" align="center"></table>').attr({ id: "resultsTbl" });
					mytable.appendTo("#flowChartTable");
					if(data.Results.length){
						var grp="";
						var dates="";
						var eventId="";
						var i=1;
						var n=0;
						var tbl = "";
						$.each(data.Results, function(key,val){	
								//For Dates
								tbl="<tr><td width='120px' style='align-content: center;'>Event</td>";
								$.each(val["servArray"], function(ke, va){
									if(dates=="" || dates!=va.time){
										tbl += "<td width='120px'>"+va.time+"<input type=hidden id=date"+i+" value="+va.dateAndTime+"></td>";
										dates=va.time;
										i++;
									}
								});
								n=i++;
								tbl += "</tr>";
								$("#resultsTbl").append(tbl);
								tbl="";
								//For generating test Desc and TD's with id
								$.each(val["servArray"], function(ke, va){
									if(grp=="" || grp!=va.testGrpName){
										grp = va.testGrpName;
										if(va.repeat=="no"){
											if(va.testGrpName!=""){
												tbl="<tr><td class=COLUMNHEADERCENTERICONS14 ><b>"+va.testGrpName+"</b></td><td colSpan="+(n-1)+" class=COLUMNHEADERCENTERICONS14></td></tr>"
											}
										}
										$("#resultsTbl").append(tbl);
										tbl="";
									}
									if(va.repeat=="no"){
										if(va.testGrpName!=""){
											tbl="<tr><td style='align-content: center;'>"+va.testDesc+"</td>";
										}else{
											tbl="<tr><td style='align-content: center;'><b>"+va.testDesc+"</b></td>";
										}
										eventId = va.eventId;
										for(var d=1;d<n;d++){
											tbl += "<td id="+eventId+""+document.getElementById('date'+d).value+"></td>";
										}
										tbl += "</tr>";
									}
									$("#resultsTbl").append(tbl);
									tbl="";
								});
								eventId = "";
								$.each(val["servArray"], function(ke, va){
									if(va.resultType=='Template'){
										eventId = va.eventId+""+va.dateAndTime;
										document.getElementById(''+eventId+'').innerHTML = "<a href=javascript:labTemplateResult('"+va.labResultId+"')><img src=images/flow_text.gif></a>";
									}else if(va.resultType=='Fixed'){
										eventId = va.eventId+""+va.dateAndTime;
										document.getElementById(''+eventId+'').innerHTML = va.result;
									}else{
										if(va.prefix=='H' || va.prefix=='HA'){
											eventId = va.eventId+""+va.dateAndTime;
											document.getElementById(''+eventId+'').innerHTML = "<a title=Normal&nbsp;Range&nbsp;:-&nbsp;"+va.range+"&#013;Performed&nbsp;By&nbsp;:-&nbsp;"+va.reportedBy+"><img src=images/highValue_icon.gif>&nbsp;&nbsp;"+va.result+"</a>";
										}else if(va.prefix=='L' || va.prefix=='LA'){
											eventId = va.eventId+""+va.dateAndTime;
											document.getElementById(''+eventId+'').innerHTML = "<a title=Normal&nbsp;Range&nbsp;:-&nbsp;"+va.range+"&#013;Performed&nbsp;By&nbsp;:-&nbsp;"+va.reportedBy+"><img src=images/lowValue_icon.gif>&nbsp;&nbsp;"+va.result+"</a>";
										}else{
											eventId = va.eventId+""+va.dateAndTime;
											document.getElementById(''+eventId+'').innerHTML = "<a title=Normal&nbsp;Range&nbsp;:-&nbsp;"+va.range+"&#013;Performed&nbsp;By&nbsp;:-&nbsp;"+va.reportedBy+"><img src=images/rightValue_icon.gif>&nbsp;&nbsp;"+va.result+"</a>";
										}
									}
								});
								fixedHeaderAndFirstColumn();
						});
					}
				}
			});
		}
		
		function graphSFS(episodeId,testId){
			var url='graphSFS.jsp?episodeId='+episodeId+'&testId='+testId;
			window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
		}
		function labTemplateResult(labResultId){
			var url="doctorWorkListAction.do?dispatch=getLabTemplateResult&resultId="+labResultId;
			var targetWin = window.open(url,'123','scrollbars=yes;dialogWidth:700; dialogHeight:600; dialogLeft:150px; dialogTop:70px;');
		}

	</script>
</body>
 </html>