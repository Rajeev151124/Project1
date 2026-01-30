<%@page import="com.cgsl.neura.bean.LabHistoSampleGenTbl"%>
<%@page import="com.cgsl.neura.utility.Utility"%>
<%@page import="java.util.Iterator"%>
<%@page import="java.util.ArrayList"%>
<%@ page import="java.util.Hashtable"%>
<head>
		<link type="text/css" rel="stylesheet" href="css/generic.css"/>
		<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
		<link type="text/css" rel="stylesheet" href="css/style.css"/>
		<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
		<link type="text/css" rel="stylesheet" href="css/template.css"/>
		<link rel="stylesheet" type="text/css" href="css/jquery-ui.css">		
		<script src="autocompleteManager/cgslJquery.js"></script>
		
		<script type="text/javascript" src="js/jquery-tCGSL.js" charset="utf-8"></script>
		<link type="text/css" rel="stylesheet" href="css/jquery-tCGSL.css">
		<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.blockUI.js"></script>
		<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
		<script>
		<%
			Utility util = Utility.getInstance();
		%>
			function set(target) {
				document.saveForm.dispatch.value	=	target;	
				var formStatus = $('#saveForm').validationEngine('validate');
				if(formStatus) {
					document.saveForm.submit();
				}
			}
								
			function loadValues() {
		<%		if(request.getAttribute("histoSampList")!=null) {
			                Hashtable	ht = (Hashtable)request.getAttribute("histoSampList");
					        int ep	 =	1;
						    String val=	"0"; %>
							addRowOfContainers('<%=val%>','');
							document.getElementById("pendingID").style.display			 =	"table-row";
					<%		if(ht.get("patientId")!= null) { %>
								document.getElementById("patientIdhC<%=ep%>").innerHTML   = 	'<%=ht.get("patientId")%>';
					<%		}if(ht.get("episodeId")!= null) { 	%>
								document.getElementById("episodeIdhC<%=ep%>").innerHTML 	 = 	'<%=ht.get("episodeId")%>';
					<%		}if(ht.get("service")!= null) { 	%>
								document.getElementById("servicehC<%=ep%>").innerHTML	 = 	'<%=ht.get("service")%>';
					<%		}if(ht.get("orderId")!= null) { 	%>
								document.getElementById("orderIdhC<%=ep%>").innerHTML = 	'<%=ht.get("orderId")%>';
					<%		}if(ht.get("serviceId")!=null){ %>
						        document.getElementById("serviceIdC<%=ep%>").value	 = 	'<%=ht.get("serviceId")%>';
				    <%      }if(ht.get("sampleId")!=null){ %>
						        document.getElementById("sampleId").value	 = 	'<%=ht.get("sampleId")%>';
					<%      }if(ht.get("histoPStatus")!=null){ %>
						        document.getElementById("histoPStatus").value	 = 	'<%=ht.get("histoPStatus")%>';
					<%      }
				} 
				
				if(request.getAttribute("collectedList") != null) {
					ArrayList<LabHistoSampleGenTbl>	detailList	=	(ArrayList<LabHistoSampleGenTbl>)request.getAttribute("collectedList");
					Iterator detailIt	=	detailList.iterator();	
					int pe	=	1;
					while(detailIt.hasNext()){
						LabHistoSampleGenTbl slabVo		=	(LabHistoSampleGenTbl)detailIt.next();
						String val=	"0"; %>
						addRowOfCollected('<%=val%>','');
							document.getElementById("colletedID").style.display			 =	"table-row";
					<%		if(slabVo.getEpisodeServiceRenderedTbl()!= null){
								if(slabVo.getEpisodeServiceRenderedTbl().getPatientDetailsTbl()!= null) { %>
									document.getElementById("patientIdhC<%=pe%>").innerHTML   = 	'<%=slabVo.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getPatientId()%>';
						<%		}if(slabVo.getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl()!= null) { 	%>
									document.getElementById("episodeIdhC<%=pe%>").innerHTML 	 = 	'<%=slabVo.getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl().getEpisodeId()%>';
									document.getElementById("episodeIdC<%=pe%>").value 	 = 	'<%=slabVo.getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl().getEpisodeId()%>';
						<%		}if(slabVo.getEpisodeServiceRenderedTbl().getServiceAlias()!= null) { 	%>
									document.getElementById("servicehC<%=pe%>").innerHTML	 = 	'<%=slabVo.getEpisodeServiceRenderedTbl().getServiceAlias()%>';
									document.getElementById("serviceC<%=pe%>").value	 = 	'<%=slabVo.getEpisodeServiceRenderedTbl().getServiceAlias()%>';
						<%		}if(slabVo.getEpisodeServiceRenderedTbl().getOrderId()!= null) { 	%>
									document.getElementById("orderIdhC<%=pe%>").innerHTML = 	'<%=slabVo.getEpisodeServiceRenderedTbl().getOrderId()%>';
									document.getElementById("orderIdC<%=pe%>").value = 	'<%=slabVo.getEpisodeServiceRenderedTbl().getOrderId()%>';
						<%		}if(slabVo.getSampleGenId()!=null){ %>
									document.getElementById("barcode<%=pe%>").innerHTML	 = 	'<%=slabVo.getSampleGenId()%>';
									document.getElementById("barcodeC<%=pe%>").value	 = 	'<%=slabVo.getSampleGenId()%>';
						<%      }
					        }
							pe++;
					} %>
				    opener.document.getElementById("clickRefresh").click();  
			<%	} %>
			}
			
			$(document).ready(function() {
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
				loadValues();
				<%if(request.getAttribute("onLoadPrint") != null && request.getAttribute("onLoadPrint") == "Y"){%>
					rePrintFun('ready');
				<%}%>
			});
			
			function addRowOfContainers(val,colr) {
				var mlastRow=document.getElementById('containerDetailsTbl').rows.length-1;
				var tbl = document.getElementById('containerDetailsTbl');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
				$(row).addClass('hder'); 
				if(mlastRow==-1) {
					
					var cell1 = row.insertCell(0);
					var textNode1 = document.createTextNode('Check');
					cell1.appendChild(textNode1);
					
					//var cell2 = row.insertCell(1);
					//var textNode2 = document.createTextNode('Color');
					//cell2.appendChild(textNode2);
					
					var cell2 = row.insertCell(1);
					var textNode2 = document.createTextNode('PatientID');
					cell2.appendChild(textNode2);
					
					var cell3 = row.insertCell(2);
					var textNode3 = document.createTextNode('EncounterID');
					cell3.appendChild(textNode3);  
					
					var cell4 = row.insertCell(3);
					var textNode4 = document.createTextNode('OrderID');
					cell4.appendChild(textNode4);
					
					var cell5 = row.insertCell(4);
					var textNode5 = document.createTextNode('Service');
					cell5.appendChild(textNode5);
					
					var cell6 = row.insertCell(5);
					var textNode6 = document.createTextNode('No.of Samplets Received');
					var closeSpan = document.createElement("span");
					closeSpan.setAttribute("class","mandatory");
					closeSpan.textContent = "*";
					cell6.appendChild(textNode6);
					cell6.appendChild(closeSpan);
					
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('containerDetailsTblLength').value=iteration;
				if(mlastRow>=0){
					// if there's no header row in the table, then iteration = lastRow + 1 
					// create a new cell  --0 or Index
					if(val == '1'){
						$(row).addClass('withPriorityCss');
					}
					var cell11 		= 	row.insertCell(0);
					var el111 		= 	document.createElement('input');
					el111.type 		= 	'checkbox';
					el111.name 		= 	'labcheckIDC' + iteration;
					el111.id 		= 	'labcheckIDC' + iteration;
					el111.checked   =   true;
					cell11.appendChild(el111);
					
					var el11 		= 	document.createElement('input');
					el11.type 		= 	'hidden';
					el11.name 		= 	'serviceIdC' + iteration;
					el11.id 		= 	'serviceIdC' + iteration;
					el11.size		=	13;
					cell11.appendChild(el11);
					
					var el13 		= 	document.createElement('input');
					el13.type 		= 	'hidden';
					el13.name 		= 	'sampleId';
					el13.id 		= 	'sampleId';
					el13.size		=	13;
					cell11.appendChild(el13);
					
					var el131 		= 	document.createElement('input');
					el131.type 		= 	'hidden';
					el131.name 		= 	'histoPStatus';
					el131.id 		= 	'histoPStatus';
					el131.size		=	13;
					cell11.appendChild(el131);
					
					var cell1 		= 	row.insertCell(1);
					var el11h 		= 	document.createElement('label');
					el11h.name 		= 	'patientIdhC' + iteration;
					el11h.id 		= 	'patientIdhC' + iteration;
					cell1.appendChild(el11h);
					
					var cell3 		= 	row.insertCell(2);
					/* var el13 		= 	document.createElement('input');
					el13.type 		= 	'hidden';
					el13.name 		= 	'episodeIdC' + iteration;
					el13.id 		= 	'episodeIdC' + iteration;
					el13.size		=	13;
					cell3.appendChild(el13); */
					
					var el13h    	= 	document.createElement('label');
					el13h.name 		= 	'episodeIdhC' + iteration;
					el13h.id 		= 	'episodeIdhC' + iteration;
					cell3.appendChild(el13h);
					
					var cell31 		= 	row.insertCell(3);
					/*var el131 		= 	document.createElement('input');
					el131.type 		= 	'hidden';
					el131.name 		= 	'orderIdC' + iteration;
					el131.id 		= 	'orderIdC' + iteration;
					el131.size		=	13;
					cell31.appendChild(el131);*/
					
					var el131h    	= 	document.createElement('label');
					el131h.name 	= 	'orderIdhC' + iteration;
					el131h.id 		= 	'orderIdhC' + iteration;
					cell31.appendChild(el131h);
					
					var cell4 		= 	row.insertCell(4);					
					/*cell4.setAttribute('bgcolor',colr);
					var el14 		= 	document.createElement('input');
					el14.type 		= 	'hidden';
					el14.name 		= 	'serviceC' + iteration;
					el14.id 		= 	'serviceC' + iteration;
					cell4.appendChild(el14);*/
					
					var el14h    	= 	document.createElement('label');
					el14h.name 		= 	'servicehC' + iteration;
					el14h.id 		= 	'servicehC' + iteration;
					cell4.appendChild(el14h);
					
					/*var el15 		= 	document.createElement('input');
					el15.type 		= 	'hidden';
					el15.name 		= 	'containerIdC' + iteration;
					el15.id 		= 	'containerIdC' + iteration;
					el15.size		=	5;
					cell4.appendChild(el15);*/
					
					var cell8 		= 	row.insertCell(5);
					var el18 		= 	document.createElement('input');
					el18.name 		= 	'noOfSampC' + iteration;
					el18.id 		= 	'noOfSampC' + iteration;
					el18.maxLength	=	2;
					el18.setAttribute('class','input_field_medium validate[required,custom[onlyNumbers]]');
					el18.onchange = function(){return checkQuote(iteration)};
					el18.size		=	6;
					cell8.appendChild(el18);
				}
			}
			function checkQuote(it) {
                if(document.getElementById("noOfSampC"+it).value == 0) {
                	jQuery.blockUI( { 
    			        theme:     true, 
    			        title:    'Lab', 
    			        message:  'No.of Samplets Received Should not be Zero', 
    			        timeout:   3000 
    			    });
                	document.getElementById("noOfSampC"+it).value = "";
    				return false;
                }else
                	return true;
			}
			function addRowOfCollected(val,colr) {
				var mlastRow=document.getElementById('containerDetailsColletedTbl').rows.length-1;
				var tbl = document.getElementById('containerDetailsColletedTbl');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
				$(row).addClass('hder'); 
				if(mlastRow==-1) {
					
					var cell1 = row.insertCell(0);
					var textNode1 = document.createTextNode('Check');
					cell1.appendChild(textNode1);
					
					//var cell2 = row.insertCell(1);
					//var textNode2 = document.createTextNode('Color');
					//cell2.appendChild(textNode2);
					
					var cell2 = row.insertCell(1);
					var textNode2 = document.createTextNode('PatientID');
					cell2.appendChild(textNode2);
					
					var cell3 = row.insertCell(2);
					var textNode3 = document.createTextNode('EncounterID');
					cell3.appendChild(textNode3);  
					
					var cell4 = row.insertCell(3);
					var textNode4 = document.createTextNode('OrderID');
					cell4.appendChild(textNode4);
					
					var cell5 = row.insertCell(4);
					var textNode5 = document.createTextNode('Service');
					cell5.appendChild(textNode5);
					
					var cell6 = row.insertCell(5);
					var textNode6 = document.createTextNode('Barcode');
					cell6.appendChild(textNode6);
					
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('containerColletedTblLength').value=iteration;
				if(mlastRow>=0){
					if(val == '1'){
							$(row).addClass('withPriorityCss');
					}
					// if there's no header row in the table, then iteration = lastRow + 1 
					// create a new cell  --0 or Index
					var cell11 		= 	row.insertCell(0);
					var el111 		= 	document.createElement('input');
					el111.type 		= 	'checkbox';
					el111.name 		= 	'labcheckIDC' + iteration;
					el111.id 		= 	'labcheckIDC' + iteration;
					cell11.appendChild(el111);
					
					var cell1 		= 	row.insertCell(1);
					/*var el11 		= 	document.createElement('input');
					el11.type 		= 	'hidden';
					el11.name 		= 	'patientIdC' + iteration;
					el11.id 		= 	'patientIdC' + iteration;
					el11.size		=	13;
					cell1.appendChild(el11);*/
					
					var el11h 		= 	document.createElement('label');
					el11h.name 		= 	'patientIdhC' + iteration;
					el11h.id 		= 	'patientIdhC' + iteration;
					cell1.appendChild(el11h);
					
					var cell3 		= 	row.insertCell(2);
					var el13 		= 	document.createElement('input');
					el13.type 		= 	'hidden';
					el13.name 		= 	'episodeIdC' + iteration;
					el13.id 		= 	'episodeIdC' + iteration;
					el13.size		=	13;
					cell3.appendChild(el13);
					
					var el13h    	= 	document.createElement('label');
					el13h.name 		= 	'episodeIdhC' + iteration;
					el13h.id 		= 	'episodeIdhC' + iteration;
					cell3.appendChild(el13h);
					
					var cell31 		= 	row.insertCell(3);
					var el131 		= 	document.createElement('input');
					el131.type 		= 	'hidden';
					el131.name 		= 	'orderIdC' + iteration;
					el131.id 		= 	'orderIdC' + iteration;
					el131.size		=	13;
					cell31.appendChild(el131);
					
					var el131h    	= 	document.createElement('label');
					el131h.name 	= 	'orderIdhC' + iteration;
					el131h.id 		= 	'orderIdhC' + iteration;
					cell31.appendChild(el131h);
					
					var cell4 		= 	row.insertCell(4);					
					cell4.setAttribute('bgcolor',colr);
					var el14 		= 	document.createElement('input');
					el14.type 		= 	'hidden';
					el14.name 		= 	'serviceC' + iteration;
					el14.id 		= 	'serviceC' + iteration;
					cell4.appendChild(el14);
					
					var el14h    	= 	document.createElement('label');
					el14h.name 		= 	'servicehC' + iteration;
					el14h.id 		= 	'servicehC' + iteration;
					cell4.appendChild(el14h);
					
					/*var el15 		= 	document.createElement('input');
					el15.type 		= 	'hidden';
					el15.name 		= 	'containerIdC' + iteration;
					el15.id 		= 	'containerIdC' + iteration;
					el15.size		=	5;
					cell4.appendChild(el15);*/
					
					var cell8 		= 	row.insertCell(5);
					var el18 		= 	document.createElement('input');
					el18.type 		= 	'hidden';
					el18.name 		= 	'barcodeC' + iteration;
					el18.id 		= 	'barcodeC' + iteration;
					cell8.appendChild(el18);
					
					var el18h    	= 	document.createElement('label');
					el18h.name 		= 	'barcode' + iteration;
					el18h.id 		= 	'barcode' + iteration;
					cell8.appendChild(el18h);
			
				}
			}
			
			function rePrintFun(val){
				    var a = document.getElementById('containerColletedTblLength').value; 
					var flag = 0;
				    var b;
				    var arr = [];
				    var popups = [];
					for(b=1;b<=a;b++){
						if(document.getElementById('labcheckIDC'+b).checked || val == 'ready') {
							
							var episodeId = document.getElementById('episodeIdC'+b).value;
							var orderID = document.getElementById('orderIdC'+b).value;
							var bcode = document.getElementById('barcodeC'+b).value;
							var cName = document.getElementById('serviceC'+b).value;
							var str = episodeId+","+orderID+","+bcode+","+cName;
							arr.push(str);
						}
					}
					console.log("---length--"+arr.length);
					if(arr.length == 0 && val == 'rePrint'){
						jQuery.blockUI({
							theme:     true, 
							title:    'Lab', 
							message:  'Please Check Atleast One', 
							timeout:   2000 
						});
						return false;
					}
					for(var i=0;i<arr.length;i++){
						var res = arr[i].split(",");
						var url		=	'labBarcodePrint.jsp?barCodeId='+res[2]+'&orderId='+res[1]+'&episodeId='+res[0]+'&containerName='+res[3];
						popups.push(window.open(url,'','width=200, height=100'));
					}
			}
			
			function validationCheckPending(){
				var tbllen 		= 	document.saveForm.containerDetailsTblLength.value;
				for (i=1;i<=tbllen;i++){
					if(document.getElementById('labcheckIDC'+i).checked) {
						set('insertHistoSample');
						return true;
					}
				}
				jQuery.blockUI( { 
			        theme:     true, 
			        title:    'Lab', 
			        message:  'Please Check Atleast One', 
			        timeout:   3000 
			    });
				return false;
			}
			
			function validationCheckCollected(){
				var tbllen 		= 	document.saveForm.containerColletedTblLength.value;
				for (i=1;i<=tbllen;i++){
					if(document.getElementById('labcheckIDC'+i).checked) {
						return true;
					}
				}
				jQuery.blockUI( { 
			        theme:     true, 
			        title:    'Lab', 
			        message:  'Please Check Atleast One', 
			        timeout:   3000 
			    });
				return false;
			}
			
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Histopathology Sample Collection</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="labHistoSampCollect.do" method="post">			
					<table width="100%">
						<tr align="center">
							<td colspan="11" align="left"><fieldset class="step"><legend>Sample Pending</legend></fieldset></td>
						</tr>
						<tr>
							<td colspan="2">
								<table id="containerDetailsTbl" border="0" width="100%">
									<input type="hidden" name="containerDetailsTblLength" id="containerDetailsTblLength" />
								</table>
							</td>
						</tr>
						<tr id="pendingID" style="display:none">
							<td colspan="2">
									<input type="button" id="insertSample" name="insertSample" value="Collect Sample" onclick="return validationCheckPending();" />
									<input type="hidden" id="dispatch" name="dispatch" />
							</td>
						</tr>
						<tr align="center">
							<td colspan="11" align="left"><fieldset class="step"><legend>Histopathology Sample Collected</legend></fieldset></td>
						</tr>
						<tr>
							<td colspan="2">
								<table id="containerDetailsColletedTbl" border="0" width="100%">
									<input type="hidden" name="containerColletedTblLength" id="containerColletedTblLength" />
								</table>
							</td>
						</tr>
						<tr id="colletedID" style="display:none">
							 <td align="right" colspan="2">
								<input type="button" id="rePrint" name="rePrint" value="Re-Print" onclick="rePrintFun('rePrint')" />
							</td> 
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>