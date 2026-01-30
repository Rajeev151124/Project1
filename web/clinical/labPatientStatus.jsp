<%@page import="com.cgsl.neura.bean.LabResultMcTbl"%>
<%@page import="java.util.Iterator"%>
<%@page import="com.cgsl.neura.bean.LaboratoryVO"%>
<%@page import="java.util.ArrayList"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="java.util.Date"%>
<head>
		<script>
		<%	
			Utility util 			= 	Utility.getInstance();
			SimpleDateFormat sdf 	= 	new SimpleDateFormat(util.getDateFormat());
			SimpleDateFormat sdf1 	= 	new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat sdfT	=	new SimpleDateFormat("dd/MM/yyyy hh:mma");
		%>
			function set(target) {
				document.saveForm.dispatch.value	=	target;	
			}
								
			function loadValues() {
		<%		if(request.getAttribute("resultlabList") != null && !request.getAttribute("resultlabList").equals("")) {
					ArrayList	labList	=	(ArrayList)request.getAttribute("resultlabList");
					
					Iterator serListIt	=	labList.iterator();	
					int ep	=	1;
					while(serListIt.hasNext()){
						LabResultMcTbl labVo		=	(LabResultMcTbl)serListIt.next(); 
						if(labVo.getStatus()!=null){	%>
							addRowOfContainers('<%=labVo.getStatus()%>');
				<%		}if(labVo.getPatientDetailsTbl()!= null) { 	%>
							document.getElementById("patientId<%=ep%>").value    	= 	'<%=labVo.getPatientDetailsTbl().getPatientId()%>';
							document.getElementById("patientIdh<%=ep%>").innerHTML  = 	'<%=labVo.getPatientDetailsTbl().getPatientId()%>';
				<%			if(labVo.getPatientDetailsTbl().getFirstName()!= null){  %>
								document.getElementById("patName<%=ep%>").value     = 	'<%=labVo.getPatientDetailsTbl().getFirstName()%>';
								document.getElementById("patNameh<%=ep%>").innerHTML= 	'<%=labVo.getPatientDetailsTbl().getFirstName()%>';
				<%			}if(labVo.getPatientDetailsTbl().getMiddleName()!= null){  %>
								document.getElementById("patName<%=ep%>").value        = 	document.getElementById("patName<%=ep%>").value +' '+'<%=labVo.getPatientDetailsTbl().getMiddleName()%>';
								document.getElementById("patNameh<%=ep%>").innerHTML   = 	document.getElementById("patNameh<%=ep%>").innerHTML+' '+'<%=labVo.getPatientDetailsTbl().getMiddleName()%>';
				<%			}if(labVo.getPatientDetailsTbl().getLastName()!= null){  %>
								document.getElementById("patName<%=ep%>").value        = 	document.getElementById("patName<%=ep%>").value +' '+'<%=labVo.getPatientDetailsTbl().getLastName()%>';
								document.getElementById("patNameh<%=ep%>").innerHTML   = 	document.getElementById("patNameh<%=ep%>").innerHTML+' '+'<%=labVo.getPatientDetailsTbl().getLastName()%>';
				<%			}  
						}if(labVo.getEpisodeDetailsTbl() != null) { 	%>
							document.getElementById("episodeId<%=ep%>").value  	 	  = 	'<%=labVo.getEpisodeDetailsTbl().getEpisodeId()%>';
							document.getElementById("episodeIdh<%=ep%>").innerHTML    = 	'<%=labVo.getEpisodeDetailsTbl().getEpisodeId()%>';
				<%		}if(labVo.getEpisodeServiceRenderedTbl()!= null) { 	%>
							document.getElementById("serviceName<%=ep%>").value	 	  = 	'<%=labVo.getEpisodeServiceRenderedTbl().getServiceAlias()%>';
							document.getElementById("serviceNameh<%=ep%>").innerHTML  =  	'<%=labVo.getEpisodeServiceRenderedTbl().getServiceAlias()%>';
							document.getElementById("serviceRenderedID<%=ep%>").value =     '<%=labVo.getEpisodeServiceRenderedTbl().getServiceRenderedId()%>';
							document.getElementById("serviceGenDate<%=ep%>").innerHTML = 	'<%=sdfT.format(labVo.getEpisodeServiceRenderedTbl().getGeneratedTime())%>';
				<%		}if(labVo.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl()!= null) { 	%>
							document.getElementById("materialId<%=ep%>").value	 	  = 	'<%=labVo.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()%>';
				<%		}if(labVo.getStatus()!=null) { 	%>
							document.getElementById("statustext<%=ep%>").value	 	   = 	'<%=labVo.getStatus()%>';
							document.getElementById("statustexth<%=ep%>").innerHTML	   = 	'<%=labVo.getStatus()%>';
				<%		}if(labVo.getOrderId() != null) { 	%>
							document.getElementById("orderId<%=ep%>").value		   	   = 	'<%=labVo.getOrderId()%>';
							document.getElementById("orderIdh<%=ep%>").innerHTML   	   = 	'<%=labVo.getOrderId()%>';
				<%		}if(labVo.getBarcodeId() != null) { 	%>
							document.getElementById("barcodeId<%=ep%>").value		   = 	'<%=labVo.getBarcodeId()%>';
							document.getElementById("barcodeIdh<%=ep%>").innerHTML	   = 	'<%=labVo.getBarcodeId()%>';
				<%		}if(labVo.getMtposmara() != null) { 	%>
							document.getElementById("mtposMara<%=ep%>").value		   	   = 	'<%=labVo.getMtposmara()%>';
				<%		}if(labVo.getDeptIDprint() != null) { 	%>
							document.getElementById("deptIDprint<%=ep%>").value		   	   = 	'<%=labVo.getDeptIDprint()%>';
				<%		}if(labVo.getPrintIssuedTo()!=null){  %>
					        document.getElementById("issuedTo<%=ep%>").value		   	   = 	'<%=labVo.getPrintIssuedTo()%>';
				<%      }
					ep++;
					}
				}
				   %>
				   document.saveForm.screenName.value	=	"patientStatus";	
			}
			
			$(function(){
				$(function() {
				  $('#dateFrom').datepicker({ 
					 	maxDate: new Date,
						dateFormat: 'dd/mm/yy',
						changeMonth: true,
						changeYear: true
				    });
				});
			});
			$(function(){
				$(function() {
				   $('#dateTo').datepicker({ 
						maxDate: new Date,
						dateFormat: 'dd/mm/yy',
						changeMonth: true,
						changeYear: true
				   });
				});
			});
			
			$(document).ready(function() {
				 var popups = [];
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
		<%		if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Rate', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
		<%		}	%>		
				loadValues();
		<%		if(request.getAttribute("PatId") != null ) {%>
					document.getElementById("patientID").value    = 	'<%=request.getAttribute("PatId").toString()%>';
		<%		}if(request.getAttribute("patientId") != null ) {%>
					document.getElementById("patientId").value    = 	'<%=request.getAttribute("patientId").toString()%>';
		<%		}if(request.getAttribute("episodeId") != null ) {%>
					document.getElementById("episodeId").value    = 	'<%=request.getAttribute("episodeId").toString()%>';
		<%		}if(request.getAttribute("labfromDate") != null ) {%>
					document.getElementById("dateFrom").value    = 	'<%=sdf1.format((Date)request.getAttribute("labfromDate"))%>';
		<%		}if(request.getAttribute("labtoDate") != null ) {%>
					document.getElementById("dateTo").value    = 	'<%=sdf1.format((Date)request.getAttribute("labtoDate"))%>';
		<%		}if(request.getAttribute("labdeptID") != null ) {%>
					document.getElementById("deptId").value    = 	'<%=request.getAttribute("labdeptID").toString()%>';
		<%		}if(request.getAttribute("labserviceName")!= null){ %>
			       document.getElementById("serviceName").value    = 	'<%=request.getAttribute("labserviceName").toString()%>';
				   document.getElementById("serviceId").value    = 	'<%=request.getAttribute("labserviceID").toString()%>';
		<%      }if(request.getAttribute("orderID") != null){ %>
			       document.getElementById("orderID").value    = 	'<%=request.getAttribute("orderID").toString()%>';
		<%      }if(request.getAttribute("outlist")!= null){
					 ArrayList	outSourcedList	=	(ArrayList)request.getAttribute("outlist");
					 for(int i=0;i<outSourcedList.size();i++){ %>
					outSourceSFS(<%=outSourcedList.get(i).toString()%>);
		<% 		}  }if(request.getAttribute("printFormId") != null && !request.getAttribute("printFormId").equals("")) {
					String printName	=	(String)request.getAttribute("printFormId");	%>
					printFile('<%=printName%>');
		<%		}if(request.getAttribute("tempList")!= null){ 
			        ArrayList	tempList	=	(ArrayList)request.getAttribute("tempList");
					for(int i=0;i<tempList.size();i++){ 
					    if(request.getAttribute("emercomments")!= null){%>
						var emercomments = "<%=request.getAttribute("emercomments").toString()%>";
						var url		=	'LabTemplatePrint.jsp?resultId='+<%=tempList.get(i).toString()%>+'&emercomments='+emercomments;
						popups.push(window.open(url,'','scrollbars=yes, resizable=yes,height=800, width=700'));
						<%}
						else{%>
						var url		=	'LabTemplatePrint.jsp?resultId='+<%=tempList.get(i).toString()%>;
						 popups.push(window.open(url,'','scrollbars=yes, resizable=yes,height=800, width=700'));
						<%}%>
				       
		<%			}
					
		        }     %>
			});
			function outSourceSFS(RenId){
				var patId	=	document.getElementById('patientId').value;
				var epsId	=	"";
				var serviceRenId	=	RenId;
				var OrderId 	=	"";
				var matId		=	"";
				var deptId		=	"";
					var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=labPrintPreviewForDashBoardOutsourced&patientId="+patId+"&episodeId="+epsId+"&orderId="+OrderId+"&serviceRenderedID="+serviceRenId+"&materialId="+matId+"&deptId="+deptId,$( "#clinicalForm" ).serialize(), {type: "data",success: function (data) {	}	})
							.done(function(responseText) { 
								var result	=	responseText;
								var frozenResultId	=	"";
								if(result.includes("outSource")){
									printFileForOutSourced(responseText);
								}else if(result.includes("Report")){
									jQuery.blockUI( { 
										  theme:     true, 
										  title:    'Report', 
										  message:  responseText, 
										  timeout:   2000 
									});	  
								}else{
									result	=	result.replace("\"", "");
									result	=	result.replace("\"", "");
									result	=	result.replace("[", "");
									result	=	result.replace("]", "");
									queryString 		= 	queryString +"resultId="+result+"&frozenResultId="+frozenResultId+"&";   
									MM_openBrWindow('LabTemplatePrint.jsp?'+queryString,'','width=750,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');
								}
							})
			
			}
			var wind1="";
			function printFileForOutSourced(printName){
				window.open("Prints/"+printName+".pdf","_blank","toolbar=yes,scrollbars=yes,height=650, width=700,resizable=yes,top=10,left=10,menubar=yes");
			}
			var wind=""; 
			function printFile(printName){
				window.open("Prints/"+printName+".pdf","_blank","toolbar=yes,scrollbars=yes,height=650, width=700,resizable=yes,top=10,left=10,menubar=yes");
			}
			
			function closeWin(){
				if(wind && wind.open() && !wind.closed)wind.close();
			}
			
			$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#patientID" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchPatientStatusOpenPrint",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 600,
							"max-height":'200px',
							"overflow-y": 'auto',
							"overflow-x": 'hidden'
						});					
						},
					select: function( event, ui ) {
						$( "#patientID" ).val( ui.item.id );
							document.getElementById("patientID").readOnly=true;
							return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("patientID").value='';
							return false;
						}
					}
				}).keyup(function() {
					var isValid = false;
					for (i in validOptions) {
						if (this.value.includes(validOptions[i])) {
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
					 .append( "<a>" + item.id + "-" + item.name + "-" + item.gender+ "-" + item.age +"</a>" )
					.appendTo( ul );
					
				};	
			});
			
			$(function() {
			var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
			previousValue = "";
			$( "#serviceName" ).autocomplete({
				minLength: 3,
				source: "ajaxAction.do?dispatch=searchServicesForClinicalRecord&screenName=lab",
				open: function(event, ui) {
					$(this).autocomplete("widget").css({
						"width": 600
					});					
				},
				select: function( event, ui ) {
					$( "#serviceName" ).val( ui.item.matName);
					$( "#serviceId" ).val( ui.item.matId);
					document.getElementById("serviceName").readOnly=true;
					return false;
				},
				change: function( event, ui ) {
					if(ui.item==null){
						document.getElementById("serviceName").value='';
						document.getElementById("serviceId").value='';
						return false;
					}else{
						document.getElementById("serviceName").readOnly=true;
					}
				}
			}).keyup(function() {
				var isValid = false;
				for (i in validOptions) {
					if (this.value.includes(validOptions[i])) {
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
				.append( "<a>" + item.matName +"=>"+item.matGrpName+"=>"+item.matDeptName+"</a>" )
				.appendTo( ul );
				
			};	
		});
			
			function resetServiceValue(){
				document.getElementById("patientID").value='';
				document.getElementById("patientID").readOnly=false;
			}
			
			function resetServiceValue1(){
				document.getElementById('serviceId').value="";
				document.getElementById('serviceName').value="";
				document.getElementById('serviceName').readOnly=false;
		    }
			
		
			function addRowOfContainers(status) {
				var mlastRow=document.getElementById('containerDetailsTbl').rows.length-1;
				var tbl = document.getElementById('containerDetailsTbl');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
				$(row).addClass('hder'); 
				if(mlastRow==-1) {
					
					var cell2 = row.insertCell(0);
					var textNode2 = document.createTextNode('Patient ID');
					cell2.appendChild(textNode2);
					
					var cell22 = row.insertCell(1);
					var textNode22 = document.createTextNode('Patient Name');
					cell22.appendChild(textNode22);
					
					var cell3 = row.insertCell(2);
					var textNode3 = document.createTextNode('Visit ID');
					cell3.appendChild(textNode3);  
					
					var cell4 = row.insertCell(3);
					var textNode4 = document.createTextNode('Order ID');
					cell4.appendChild(textNode4);
					
					var cell5 = row.insertCell(4);
					var textNode5 = document.createTextNode('Service Name');
					cell5.appendChild(textNode5);
					
					var cell51 = row.insertCell(5);
					var textNode51 = document.createTextNode('Ordered Date');
					cell51.appendChild(textNode51);
					
					var cell6 = row.insertCell(6);
					var textNode6 = document.createTextNode('Status');
					cell6.appendChild(textNode6);
					
					var cell7 = row.insertCell(7);
					var textNode7 = document.createTextNode('Issued To');
					cell7.appendChild(textNode7);
					
					var cell61 = row.insertCell(8);
					var textNode61 = document.createTextNode('Print');
					cell61.appendChild(textNode61);
					
					var cell62 = row.insertCell(9);
					var textNode62 = document.createTextNode('EmergencyPrint');
					cell62.appendChild(textNode62);
					
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('containerDetailsTblLength').value=iteration;
				if(mlastRow>=0){
					
					var cell1 		= 	row.insertCell(0);
					var el11 		= 	document.createElement('input');
					el11.type 		= 	'hidden';
					el11.name 		= 	'patientId' + iteration;
					el11.id 		= 	'patientId' + iteration;
					el11.size		=	13;
					el11.readOnly	=	true;
					cell1.appendChild(el11);
					
					var el11h 		= 	document.createElement('label');
					el11h.name 		= 	'patientIdh' + iteration;
					el11h.id 		= 	'patientIdh' + iteration;
					cell1.appendChild(el11h);
					
					var cell111 		= 	row.insertCell(1);
					var el1111 		= 	document.createElement('input');
					el1111.type 	= 	'hidden';
					el1111.name 	= 	'patName' + iteration;
					el1111.id 		= 	'patName' + iteration;
					el1111.readOnly	=	true;
					cell111.appendChild(el1111);
					
					var el1111h     = 	document.createElement('label');
					el1111h.name 	= 	'patNameh' + iteration;
					el1111h.id 		= 	'patNameh' + iteration;
					cell111.appendChild(el1111h);
					
					var cell3 		= 	row.insertCell(2);
					var el13 		= 	document.createElement('input');
					el13.type 		= 	'hidden';
					el13.name 		= 	'episodeId' + iteration;
					el13.id 		= 	'episodeId' + iteration;
					el13.size		=	13;
					el13.readOnly	=	true;
					cell3.appendChild(el13);
					
					var el13h    	= 	document.createElement('label');
					el13h.name 		= 	'episodeIdh' + iteration;
					el13h.id 		= 	'episodeIdh' + iteration;
					cell3.appendChild(el13h);
					
					var cell31 		= 	row.insertCell(3);
					var el131 		= 	document.createElement('input');
					el131.type 		= 	'hidden';
					el131.name 		= 	'orderId' + iteration;
					el131.id 		= 	'orderId' + iteration;
					el131.size		=	13;
					el131.readOnly	=	true;
					cell31.appendChild(el131); 
					
					var el131h    	= 	document.createElement('label');
					el131h.name 	= 	'orderIdh' + iteration;
					el131h.id 		= 	'orderIdh' + iteration;
					cell31.appendChild(el131h);
					
					
					var cell4 		= 	row.insertCell(4);
					var el14 		= 	document.createElement('input');
					el14.type 		= 	'hidden';
					el14.name 		= 	'serviceName' + iteration;
					el14.id 		= 	'serviceName' + iteration;
					el14.readOnly	=	true;
					cell4.appendChild(el14);
					
					var el14h    	= 	document.createElement('label');
					el14h.name 		= 	'serviceNameh' + iteration;
					el14h.id 		= 	'serviceNameh' + iteration;
					cell4.appendChild(el14h);
					
					var el15 		= 	document.createElement('input');
					el15.type 		= 	'hidden';
					el15.name 		= 	'serviceRenderedID' + iteration;
					el15.id 		= 	'serviceRenderedID' + iteration;
					el15.size		=	5;
					cell4.appendChild(el15);
					
					var el15h 		= 	document.createElement('input');
					el15h.type 		= 	'hidden';
					el15h.name 		= 	'materialId' + iteration;
					el15h.id 		= 	'materialId' + iteration;
					el15h.size		=	5;
					cell4.appendChild(el15h);
					
					var el151 		= 	document.createElement('input');
					el151.type 		= 	'hidden';
					el151.name 		= 	'mtposMara' + iteration;
					el151.id 		= 	'mtposMara' + iteration;
					cell4.appendChild(el151);
					
					var el152 		= 	document.createElement('input');
					el152.type 		= 	'hidden';
					el152.name 		= 	'deptIDprint' + iteration;
					el152.id 		= 	'deptIDprint' + iteration;
					cell4.appendChild(el152);
					
					var cell412 	= 	row.insertCell(5);
					var el14h12    	= 	document.createElement('label');
					el14h12.name 	= 	'serviceGenDate' + iteration;
					el14h12.id 		= 	'serviceGenDate' + iteration;
					cell412.appendChild(el14h12);
					
					var cell8 		= 	row.insertCell(6);
					var el18 		= 	document.createElement('input');
					el18.type 		= 	'hidden';
					el18.name 		= 	'statustext' + iteration;
					el18.id 		= 	'statustext' + iteration;
					el18.readOnly	=	true;
					cell8.appendChild(el18);
					if(status=="Authorized" || status=="Issued"||status=="SecLevAuthorized"){
						var el18h    	= 	document.createElement('label');
						el18h.name 		= 	'statustexth' + iteration;
						el18h.id 		= 	'statustexth' + iteration;
						
						cell8.appendChild(el18h);
						cell8.setAttribute('bgColor','#2ECC71');
					}else if(status=="Sample Collected"){
						var el18h    	= 	document.createElement('label');
						el18h.name 		= 	'statustexth' + iteration;
						el18h.id 		= 	'statustexth' + iteration;
						cell8.appendChild(el18h);
						cell8.setAttribute('bgColor','1BE8EE');
					}else if(status=="Acknowledged") {
						var el18h    	= 	document.createElement('label');
						el18h.name 		= 	'statustexth' + iteration;
						el18h.id 		= 	'statustexth' + iteration;
						cell8.appendChild(el18h);
						cell8.setAttribute('bgColor','#33beff');
					}else if(status=="Result Entered") {
						var el18h    	= 	document.createElement('label');
						el18h.name 		= 	'statustexth' + iteration;
						el18h.id 		= 	'statustexth' + iteration;
						cell8.appendChild(el18h);
						cell8.setAttribute('bgColor','#E67E22');
					}else{
						var el18h    	= 	document.createElement('label');
						el18h.name 		= 	'statustexth' + iteration;
						el18h.id 		= 	'statustexth' + iteration;
						cell8.appendChild(el18h);
						cell8.setAttribute('bgColor','red');
					}
         				var cell7 		= 	row.insertCell(7);
						var el17 		= 	document.createElement('input');
						el17.name 		= 	'issuedTo' + iteration;
						el17.id 		= 	'issuedTo' + iteration;
						cell7.appendChild(el17);
						
					if( status=="Sample Collected"  || status=="Acknowledged" || status=="Cancelled" || status=="Rejected")  {
						var cell81 		= 	row.insertCell(8);
						var el181 		= 	document.createElement('input');
						el181.type 		= 	'checkbox';
						el181.name 		= 	'checkVal' + iteration;
						el181.id 		= 	'checkVal' + iteration;
						el181.disabled	=	true;
						cell81.appendChild(el181);
					}else{
						var cell81 		= 	row.insertCell(8);
						var el181 		= 	document.createElement('input');
						el181.type 		= 	'checkbox';
						el181.name 		= 	'checkVal' + iteration;
						el181.id 		= 	'checkVal' + iteration;
						el181.onclick	=	function(){checkPrintCheckBoxSamePat(iteration,document.getElementById("patientId"+iteration).value)}
						cell81.appendChild(el181);
					}
					if( status=="Result Entered")  {
						var cell91 		= 	row.insertCell(9);
						var el191 		= 	document.createElement('input');
						el191.type 		= 	'checkbox';
						el191.name 		= 	'emercheckVal' + iteration;
						el191.id 		= 	'emercheckVal' + iteration;
						cell91.appendChild(el191);
					}else{
						var cell91 		= 	row.insertCell(9);
						var el191 		= 	document.createElement('input');
						el191.type 		= 	'checkbox';
						el191.name 		= 	'emercheckVal' + iteration;
						el191.id 		= 	'emercheckVal' + iteration;
						el191.disabled	=	true;
						cell91.appendChild(el191);
					}
				}
			}
			
			function checkValidation(){
				 directPrintIssued.removeAttribute("class");
				if(document.getElementById("patientID").value!="" ||( document.getElementById("dateFrom").value!="" && document.getElementById("dateTo").value!="") || document.getElementById("deptId").value!="" || document.getElementById("serviceName").value!="" || document.getElementById("orderID").value!=""){
					return true;
				}
				jQuery.blockUI( { 
					theme:     true, 
					title:    '', 
					message:  'Please Select Any One Option', 
					timeout:   2000 
				});
				return false;
			}
			
			function checkPrintCheckBox(){
				directPrintIssued.removeAttribute("class");
			   var a	=	document.getElementById('containerDetailsTblLength').value;
				var b;
				for(b=1;b<=a;b++){
					if(document.getElementById('checkVal'+b).checked) {				
				 if((document.getElementById('statustext'+b).value=="SecAuthPending"||document.getElementById('statustext'+b).value=="Pending") || (document.getElementById('statustext'+b).value=="Result Entered")){
						    jQuery.blockUI( { 
								theme:     true, 
								title:    'Lab', 
								message:  'Please Click On Print Preview Button', 
								timeout:   3000 
							});
							return false;
						}
						return true;
					}
				}
				jQuery.blockUI( { 
					theme:     true, 
					title:    'Lab', 
					message:  'Please Check At Least One CheckBox', 
					timeout:   3000 
				});
				return false;
			}
			
			function checkPrintCheckBoxPreview(){
				directPrintIssued.removeAttribute("class");
			  var a	=	document.getElementById('containerDetailsTblLength').value;
				var b;
				var count=0;
				for(b=1;b<=a;b++){
					if(document.getElementById('checkVal'+b).checked) {
						count++;
					}
				}
				if(count==0){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Lab', 
						message:  'Please Check At Least One CheckBox', 
						timeout:   3000 
					});
					return false;
				}else if(count>1){
				    jQuery.blockUI( { 
						theme:     true, 
						title:    'Lab', 
						message:  'Can See Preview For Only One Test', 
						timeout:   3000 
					});
					return false;
				}
				return true;
			}
			
			function checkPrintCheckBoxSameSPL(){
			directPrintIssued.setAttribute('class','input_field_medium validate[required]');	
			var a	=	document.getElementById('containerDetailsTblLength').value;
			var b;
			var splID = "";
			var orderSpdID ="";
			var flag = false;
			for(b=1;b<=a;b++){
				if(document.getElementById('checkVal'+b).checked){
					flag = true;
						if(document.getElementById('orderId'+b).value!=""){
							if(orderSpdID=="" && splID==""){
								orderSpdID	=	 document.getElementById('orderId'+b).value;
								splID		=	 document.getElementById('deptIDprint'+b).value;
							}else if(orderSpdID==document.getElementById('orderId'+b).value && splID==document.getElementById('deptIDprint'+b).value){
								
							}else{
								jQuery.blockUI( { 
									theme:     true, 
									title:    'Lab', 
									message:  'Please Select Same Order and Speciality Services', 
									timeout:   3000 
								});
								return false;
								
							}
						}
				
					if((document.getElementById('statustext'+b).value=="SecAuthPending") || (document.getElementById('statustext'+b).value=="Result Entered")){
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Lab', 
							message:  'Please Click On Print Preview Button', 
							timeout:   3000 
						});
						return false;
					}
				}
				var patientId = document.getElementById('patientId'+b).value;
				document.getElementById('directPrintIssued').value= patientId;
				$('#directPrintIssued').addClass("validate[required]");
				document.saveForm.directPrintlogoStatus.value="directPrintwithoutLogo";
				}
			if(!flag){
				jQuery.blockUI( { 
					theme:     true, 
					title:    'Lab', 
					message:  'Please Check At Least One CheckBox', 
					timeout:   3000 
				});
				return false;
			}
		}
			
			function checkPrintCheckBoxSamePat(iteration,patID){
				var a	=	document.getElementById('containerDetailsTblLength').value;
				var b;
				for(b=1;b<=a;b++){
					if(document.getElementById('checkVal'+b).checked) {
						if(iteration!=b && document.getElementById('patientId'+b).value!=patID){
							document.getElementById('checkVal'+iteration).checked=false;
							jQuery.blockUI( { 
								theme:     true, 
								title:    'Lab', 
								message:  'Only For Same Patient You Can Give Multiple Prints', 
								timeout:   3000 
							});
						}
					}
				}
			}
			
			function checkSearchValidation(){
				if(document.getElementById("patientID").value!="" ||document.getElementById("dateFrom").value!="" || document.getElementById("dateTo").value!="" ||document.getElementById("deptId").value!="" ||document.getElementById("serviceName").value!="" || document.getElementById("orderID").value!=""){
					return true;
				}
				jQuery.blockUI( { 
					theme:     true, 
					title:    'Lab Patient Status', 
					message:  'Please Select Any One Option', 
					timeout:   2000 
				});
				return false;
			}
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Lab Patient Status</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="labPrintAction.do" method="post">			
					<table width="100%">
						<tr>
							<td align="right" width="47%" >Patient ID</td>
							<td width=53%><input type="text" maxlength="14" name="patientID"  id="patientID"  />&nbsp;&nbsp;
								<input type="button" id="patClear" name="patClear" value="Clear" onclick="resetServiceValue()"/> 
							</td>
						</tr>
						<tr>
							<td align="right" width=47%>Date [From - To]</td>
							<td><input  type="text" name="dateFrom" id="dateFrom" readOnly class="input_field_medium validate[custom[custdate]] text-input datepicker" value=""/>	-  <input type="text"  name="dateTo" id="dateTo" readOnly class="input_field_medium validate[custom[custdate],future1[#dateFrom],past[now]] text-input datepicker " value=""/></td>
						</tr>
						<tr>
							<td align="right">Department</td>							
							<td align="left">
								<select id="deptId" name="deptId" class="input_field_mdropdown" >
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getLabDepartmentList();
										ArrayList listOfIds = 	(ArrayList)ht.get("Ids");
										String id				=	""; 
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	listOfIds.get(i).toString();
												desc 		= 	ht.get(id).toString();%>
												<option value="<%=id%>"><%=desc%></option>
					<%					  	}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									}	%>
								</select>
							</td>
						</tr>
						<tr>
							<td align="right" width="47%" >Service Name</td>
							<td width=53%><input type="text" size="25" class="input_field_medium" name="serviceName" id="serviceName">&nbsp;&nbsp;
							<input type="button" id="serviceResetBtn" name="serviceResetBtn" value="Clear" onclick="resetServiceValue1()"/> 
							</td>
						</tr>
						<tr>
							<td align="right" width="47%" >OrderID</td>
							<td width=53%><input type="text" size="25" class="input_field_medium" name="orderID" id="orderID">&nbsp;&nbsp;
							</td>
						</tr>
						<tr>
							<td align="right" colspan="2">
								<input type="submit" id="searchResult" name="searchResult" value="Search" onclick="set('searchLabPrint2');return checkSearchValidation();" />
								<input type="hidden" id="patientId" name="patientId" />
								<input type="hidden" id="serviceId" name="serviceId" />
								<input type="hidden" id="dispatch" name="dispatch" />
								<input type="hidden" id="episodeId" name="episodeId" />
								<input type="hidden" id="orderId"   name="orderId" />
								<input type="hidden" id="barcodeId"  name="barcodeId" />
								<input type="hidden" id="serRendId"  name="serRendId" />
								<input type="hidden" id="screenName" name="screenName" />
								<input type="hidden" id="directPrintlogoStatus"  name="directPrintlogoStatus" />
							</td>
						</tr>
						<tr>
							<td colspan="2">
								<table id="containerDetailsTbl" border="0" width="100%">
									<input type="hidden" name="containerDetailsTblLength" id="containerDetailsTblLength"  value="0"/>
								</table>
							</td>
						</tr>
						<tr>
							
							<% 	if(request.getAttribute("resultlabList") != null && !request.getAttribute("resultlabList").equals("")) { %>
									
									<td align="LEFT"> <input type="submit" id="print" name="print" value="DirectTestPrint" onclick="set('directTestPrint');return checkPrintCheckBoxSameSPL();" />(Same Order and speciality Services click here)<br><input type="text" id="directPrintIssued" name="directPrintIssued" placeholder="Issuing to person"/></td>
									<td align="center"> <input type="submit" id="print" name="print" value="PrintPreview" onclick="set('labPrintPreview');return checkPrintCheckBoxPreview();" /> </td>
									<td align="right"> <input type="submit" id="print" name="print" value="Print" onclick="set('labPrint');return checkPrintCheckBox();" /> </td>
							<%	} %>
							
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>