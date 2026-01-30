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
			
			function set(target){
				if(target=="displayReceiptWithoutLogo"){
					document.saveForm.logoStatus.value="withoutLogo";
					target="labPrint";
				}else if(target=="labPrint"){
					document.saveForm.logoStatus.value="";
				}else if(target == "dispalyDirectTestPrintWithoutLogo") {
					   document.saveForm.directPrintlogoStatus.value="directPrintwithoutLogo";
					   target="directTestPrint";
				}
				document.saveForm.dispatch.value=target;
			}
			var arr = new Array();
			function loadValues() {
				
				
		<%		if(request.getAttribute("resultlabList") != null && !request.getAttribute("resultlabList").equals("")) {
					ArrayList	labList	=	(ArrayList)request.getAttribute("resultlabList");
					Iterator serListIt	=	labList.iterator();	
					int ep	=	1;
					while(serListIt.hasNext()){
						LabResultMcTbl labVo		=	(LabResultMcTbl)serListIt.next(); 
						if(labVo.getStatus()!=null){	%>
							addRowOfContainers('<%=labVo.getStatus()%>');
				<%		}
						if(labVo.getPatientDetailsTbl()!= null) { 	%>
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
				}%>
			}
			
			$(function(){
				$(function() {
				  $('#dateFrom').datepicker({ 
					 	maxDate: new Date,
						dateFormat: 'dd/mm/yy',
						//constrainInput: true,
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
						//constrainInput: true,
						changeMonth: true,
						changeYear: true
				   });
				});
			});
			function dateFormat(date, format) {
					// Calculate date parts and replace instances in format string accordingly
					format = format.replace("DD", (date.getDate() < 10 ? '0' : '') + date.getDate()); // Pad with '0' if needed
					format = format.replace("MM", (date.getMonth() < 9 ? '0' : '') + (date.getMonth() + 1)); // Months are zero-based
					format = format.replace("YYYY", date.getFullYear());
					return format;
				}
			$(document).ready(function() {
				
				 var popups = [];
				 $("#dateFrom").val(dateFormat(new Date(), "DD/MM/YYYY"));
				$("#dateTo").val(dateFormat(new Date(), "DD/MM/YYYY"));
				
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
				
		<%		if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Lab Print Details', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
		<%		}	%>		
				loadValues();
		<%		if(request.getAttribute("PatId") != null ) {%>
					document.getElementById("patientID").value    = 	'<%=request.getAttribute("PatId").toString()%>';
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
		<%      }if(request.getAttribute("printFormId") != null && !request.getAttribute("printFormId").equals("")) {
					String printName	=	(String)request.getAttribute("printFormId");	%>
					printFile('<%=printName%>');
		<%		}if(request.getAttribute("tempList")!= null){ 
			        ArrayList	tempList	=	(ArrayList)request.getAttribute("tempList");
					for(int i=0;i<tempList.size();i++){ %>
						var url		=	'LabTemplatePrint.jsp?resultId='+<%=tempList.get(i).toString()%>;
				        popups.push(window.open(url,'','scrollbars=yes, resizable=yes,height=800, width=700'));
		<%			}
					
		        }     %>
				
				$("#logout").click(function(){
				var st=confirm("Are you sure you want to log out");
				if(st){
					set2('logout');
				}else{
					return false;
				}
			});
				
			});

			var wind=""; 
			function printFile(printName){
				wind = window.open("Prints/"+printName+".pdf","Report","toolbar=yes,scrollbars=yes,height=650, width=700,resizable=yes,top=10,left=10,menubar=yes");
				wind.window.focus();
			}
			
			function closeWin(){
				if(wind && wind.open() && !wind.closed)wind.close();
			}
			
			//Auto Complete Manager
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
					 .append( "<a>" + item.id + "-" + item.name + "-" + item.gender+ "-" + item.age+"</a>" )
					.appendTo( ul );
					
				};	
			});
			
			//*** Auto complete manager by sunayana mehar ***
			$(function() {
			var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
			previousValue = "";
			$( "#serviceName" ).autocomplete({
				minLength: 3,
				source: "ajaxAction.do?dispatch=searchServicesForClinicalRecord",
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
					var textNode3 = document.createTextNode('Encounter ID');
					cell3.appendChild(textNode3);  
					
					var cell4 = row.insertCell(3);
					var textNode4 = document.createTextNode('Order ID');
					cell4.appendChild(textNode4);
					
					/*var cell4 = row.insertCell(4);
					var textNode4 = document.createTextNode('BarcodeID');
					cell4.appendChild(textNode4);*/
					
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
					var sp1 = document.createElement("span");
					sp1.className="mandatory";
					var sptxt1 = document.createTextNode("*");
					sp1.appendChild(sptxt1);
                    cell7.className	=	"hder";
					var textNode7 = document.createTextNode('Issued To');
					cell7.appendChild(textNode7);
					cell7.appendChild(sp1);	
					var cell61 = row.insertCell(8);
					var textNode61 = document.createTextNode('Print');
					cell61.appendChild(textNode61);
					
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('containerDetailsTblLength').value=iteration;
				if(mlastRow>=0){
					// if there's no header row in the table, then iteration = lastRow + 1 
					// create a new cell  --0 or Index
					
					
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
					
					/*var cell312 		= 	row.insertCell(4);
					var el1312 		= 	document.createElement('input');
					el1312.type 	= 	'hidden';
					el1312.name 	= 	'barcodeId' + iteration;
					el1312.id 		= 	'barcodeId' + iteration;
					el1312.size		=	13;
					el1312.readOnly	=	true;
					cell312.appendChild(el1312);
					
					var el1312h    	= 	document.createElement('label');
					el1312h.name 	= 	'barcodeIdh' + iteration;
					el1312h.id 		= 	'barcodeIdh' + iteration;
					cell312.appendChild(el1312h);*/
					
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
					// new for print
					var el151 		= 	document.createElement('input');
					el151.type 		= 	'hidden';
					el151.name 		= 	'mtposMara' + iteration;
					el151.id 		= 	'mtposMara' + iteration;
					//el151.size		=	5;
					cell4.appendChild(el151);
					
					var el152 		= 	document.createElement('input');
					el152.type 		= 	'hidden';
					el152.name 		= 	'deptIDprint' + iteration;
					el152.id 		= 	'deptIDprint' + iteration;
					//el152.size		=	5;
					cell4.appendChild(el152);
					// end print
					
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
					if(status=="Authorized"){
						var el18h    	= 	document.createElement('label');
						el18h.name 		= 	'statustexth' + iteration;
						el18h.id 		= 	'statustexth' + iteration;
						cell8.appendChild(el18h);
						cell8.setAttribute('bgColor','sky blue');
					}else if(status=="Issued"){
						var el18h    	= 	document.createElement('label');
						el18h.name 		= 	'statustexth' + iteration;
						el18h.id 		= 	'statustexth' + iteration;
						cell8.appendChild(el18h);
						cell8.setAttribute('bgColor','green');
					}else if(status=="Pending"){
						var el18h    	= 	document.createElement('label');
						el18h.name 		= 	'statustexth' + iteration;
						el18h.id 		= 	'statustexth' + iteration;
						cell8.appendChild(el18h);
						cell8.setAttribute('bgColor','red');
					}
					
					if(status=="Authorized"){
						var cell7 		= 	row.insertCell(7);
						var el17 		= 	document.createElement('input');
						el17.readOnly   =   true;
						el17.name 		= 	'issuedTo' + iteration;
						el17.id 		= 	'issuedTo' + iteration;
						el17.className	=	"input_field_medium validate[optional]"; 
						cell7.appendChild(el17);
						var cell81 		= 	row.insertCell(8);
						var el181 		= 	document.createElement('input');
						el181.type 		= 	'checkbox';
						el181.name 		= 	'checkVal' + iteration;
						el181.id 		= 	'checkVal' + iteration;
						el181.onclick	=	function(){checkPrintCheckBoxSamePat(iteration,document.getElementById("patientId"+iteration).value,document.getElementById("episodeId"+iteration).value, document.getElementById("orderId"+iteration).value, document.getElementById("deptIDprint"+iteration).value  )}
						cell81.appendChild(el181);
					}else if(status=="Issued"){
						var cell7 		= 	row.insertCell(7);
						var el17 		= 	document.createElement('input');
						el17.name 		= 	'issuedTo' + iteration;
						el17.id 		= 	'issuedTo' + iteration;
						el17.readOnly	=	true;
						cell7.appendChild(el17);
						
						var cell81 		= 	row.insertCell(8);
						var el181 		= 	document.createElement('input');
						el181.type 		= 	'checkbox';
						el181.name 		= 	'checkVal' + iteration;
						el181.id 		= 	'checkVal' + iteration;
						el181.onclick	=	function(){checkPrintCheckBoxSamePat(iteration,document.getElementById("patientId"+iteration).value,document.getElementById("episodeId"+iteration).value, document.getElementById("orderId"+iteration).value, document.getElementById("deptIDprint"+iteration).value  )}
						cell81.appendChild(el181);
					} else if(status=="Pending"){
						var cell7 		= 	row.insertCell(7);
						var el17 		= 	document.createElement('input');
						el17.name 		= 	'issuedTo' + iteration;
						el17.id 		= 	'issuedTo' + iteration;
						el17.readOnly	=	true;
						cell7.appendChild(el17);
						
						var cell81 		= 	row.insertCell(8);
						var el181 		= 	document.createElement('input');
						el181.type 		= 	'checkbox';
						el181.name 		= 	'checkVal' + iteration;
						el181.id 		= 	'checkVal' + iteration;
						el181.disabled	=	true;
						cell81.appendChild(el181);
					}
				}
			}
			
			function checkValidation(){
				if(document.getElementById("patientID").value!="" || document.getElementById("dateFrom").value!="" || document.getElementById("dateTo").value!="" || document.getElementById("deptId").value!="" || document.getElementById("serviceName").value!="" || document.getElementById("orderID").value!=""){
					return true;
				}
				jQuery.blockUI( { 
					theme:     true, 
					title:    'Lab Print Details', 
					message:  'Please Select Any One Option', 
					timeout:   2000 
				});
				return false;
			}
			
		/*	function resultSaveFun(patientId,episodeId,orderId,serviceRenId,barcodeId){
				//alert("**-"+patientId+"---"+episodeId+"--"+orderId+"--"+serviceRenId);
				document.getElementById("patientId").value = patientId;
				document.getElementById("episodeId").value = episodeId;
				document.getElementById("orderId").value   = orderId;
				//document.getElementById("barcodeId").value = barcodeId;
				document.getElementById("serRendId").value = serviceRenId;
				document.saveForm.dispatch.value	=	'labPrint';
				$('#saveForm').trigger('submit');
			}
		*/
		   
			
				function test(target){
					var a	=	document.getElementById('containerDetailsTblLength').value;
					var b;
					var count = 0; 
					var flag = true;
					if(target=='directTestPrint' || target=='dispalyDirectTestPrintWithoutLogo') {
						for(b=1;b<=a;b++){						
							if(document.getElementById('checkVal'+b).checked) {
								var patId = document.getElementById('patientId'+b).value;
								checkPrintCheckBoxSameSPL(target,patId);
								flag = true;
							}
						}
						formStatus = $('#saveForm').validationEngine('validate');
					   if(formStatus){
							var a	=	document.getElementById('containerDetailsTblLength').value;
							var b, c;
							for(b=1;b<=a;b++){
								for(c=1;c<=a;c++){
									if(document.getElementById('checkVal'+b).checked && document.getElementById('checkVal'+c).checked) {
										if((document.getElementById('orderId'+b).value!=document.getElementById('orderId'+c).value 
												|| document.getElementById('deptIDprint'+b).value!=document.getElementById('deptIDprint'+c).value 
												|| document.getElementById('episodeId'+b).value!=document.getElementById('episodeId'+c).value) 
												&& document.getElementById('patientId'+b).value == document.getElementById('patientId'+c).value){
											jQuery.blockUI( { 
												theme:     true, 
												title:    'Lab Print Details', 
												message:  'Only For Same Patient with same encounter, order and department You Can Give Multiple Prints', 
												timeout:   3000 
											});
											flag = false;
										}
									}
								}
							}
						}
						return flag;
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Lab Print Details', 
							message:  'Please Check At Least One CheckBox', 
							timeout:   3000 
						});
						return false;
					}
				}
			
				function checkPrintCheckBox(target){
					var a	=	document.getElementById('containerDetailsTblLength').value;
					var b;
					var count = 0; 
					var count1=0;
					var flag=false;
					if(target == 'labPrint' || target == 'displayReceiptWithoutLogo') {
						$('#directPrintIssued').removeClass("validate[required]");
						for(b=1;b<=a;b++){						
							if(document.getElementById('checkVal'+b).checked) {
								flag=true;
								$('#issuedTo'+b).addClass("validate[]");
								if(b==a){
									return true;
								}
							}else{
								$('#issuedTo'+b).removeClass("validate[required]");
								$('#issuedTo'+b).addClass("validate[optional]");
							}
						}
						if(!flag){
							jQuery.blockUI( { 
							  theme:     true, 
							  title:    'Lab Print Details', 
							  message:  'Please Check Only One Check Box', 
							  timeout:   2000 
							});
							return false;  
						}
					}  else {	
						$('#directPrintIssued').removeClass("validate[required]");					
						 for(b=1;b<=a;b++){				
							$('#issuedTo'+b).removeClass("validate[required]");					 
							if(document.getElementById('checkVal'+b).checked) {
								count++;
							}
						}
						if(target =="labPrintPreview" && count>1) {
						  jQuery.blockUI( { 
							  theme:     true, 
							  title:    'Lab Print Details', 
							  message:  'Please Check Only One Check Box', 
							  timeout:   3000 
							});		
							return false;					
						}else if(count!=1) {
							jQuery.blockUI( { 
								theme:     true, 
								title:    'Lab Print Details', 
								message:  'Please Check At Least One Check Box', 
								timeout:   3000 
							});
							return false;  				
						}
					}
				}
			
		function checkPrintCheckBoxSameSPL(target,patId){
			var a	=	document.getElementById('containerDetailsTblLength').value;
			var b;
			var splID = "";
			var orderSpdID ="";
			var flag = false;
			var patietId = patId;
			if(target=='directTestPrint' || target=='dispalyDirectTestPrintWithoutLogo') {
				document.getElementById('directPrintIssued').value= patietId;
				$('#directPrintIssued').addClass("validate[required]");	
			}else {
				$('#directPrintIssued').removeClass("validate[required]");				
			}
			for(b=1;b<=a;b++){
				if(document.getElementById('checkVal'+b).checked){
					flag = true;
					if(document.getElementById('checkVal'+b).checked && document.getElementById('mtposMara'+b).value=="LEIS" ){
						if(document.getElementById('orderId'+b).value!=""){
							if(orderSpdID=="" && splID==""){
								orderSpdID	=	 document.getElementById('orderId'+b).value;
								splID		=	 document.getElementById('deptIDprint'+b).value;
							}else if(orderSpdID==document.getElementById('orderId'+b).value && splID==document.getElementById('deptIDprint'+b).value){
								//same means ok 
							}else{
								jQuery.blockUI( { 
									theme:     true, 
									title:    'Lab Print Details', 
									message:  'Please Select Same Order and Speciality Services', 
									timeout:   3000 
								});
								return false;
								
							}
						}
					}/* else{
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Lab Print Details', 
							message:  'Please Click Print Button For GROUP OR Panel Services', 
							timeout:   3000 
						});
						return false;
					} */// check end
				}
				return true;
			}  //for end 
		
				jQuery.blockUI( { 
					theme:     true, 
					title:    'Lab Print Details', 
					message:  'Please Check At Least One CheckBox', 
					timeout:   3000 
				});
				return false;
			
		}
		
			
			function checkPrintCheckBoxSamePat(iteration,patID,episodeID,orderID,deptIDprint){
				var a	=	document.getElementById('containerDetailsTblLength').value;
				var b;
				for(b=1;b<=a;b++){
					if(document.getElementById('checkVal'+b).checked) {
					if(iteration!=b && document.getElementById('patientId'+b).value!=patID){
							document.getElementById('checkVal'+iteration).checked=false;
								jQuery.blockUI( { 
									theme:     true, 
									title:    'Lab Print Details', 
									message:  'Only For Same Patient You Can Give Multiple Prints', 
									timeout:   3000 
								});
						}
						if(document.getElementById('episodeId'+b).value!=episodeID && document.getElementById('patientId'+b).value == patID){
								document.getElementById('checkVal'+iteration).checked=false;
								jQuery.blockUI( { 
									theme:     true, 
									title:    'Lab Print Details', 
									message:  'Only For Same Patient with same encounter You Can Give Multiple Prints', 
									timeout:   3000 
								});
						}
						/* if((document.getElementById('orderId'+b).value!=orderID 
								|| document.getElementById('deptIDprint'+b).value!=deptIDprint 
								|| document.getElementById('episodeId'+b).value!=episodeID) 
								&& document.getElementById('patientId'+b).value == patID){
							document.getElementById('checkVal'+iteration).checked=false;
							jQuery.blockUI( { 
								theme:     true, 
								title:    'Lab Print Details', 
								message:  'Only For Same Patient with same encounter, order and department You Can Give Multiple Prints', 
								timeout:   3000 
							});
							return false;
						} */
					}
				}
			}
			
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Lab Print Search</h3>    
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
							<td><input  type="text" name="dateFrom" id="dateFrom" class="input_field_medium validate[custom[custdate]] text-input datepicker" value=""/>	-  <input type="text"  name="dateTo" id="dateTo" class="input_field_medium validate[custom[custdate],future[#dateFrom]] text-input datepicker " value=""/></td>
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
							<td align="right" width="47%" >Order ID</td>
							<td width=53%><input type="text" size="25" class="input_field_medium" name="orderID" id="orderID">&nbsp;&nbsp;
							</td>
						</tr>
						<tr>
							<td align="right" colspan="2">
								<input type="submit" id="searchResult" name="searchResult" value="Search" onclick="set('searchLabPrint');return checkValidation();" />
								<input type="hidden" id="patientId" name="patientId" />
								<input type="hidden" id="serviceId" name="serviceId" />
								<input type="hidden" id="dispatch" name="dispatch" />
								<input type="hidden" id="episodeId" name="episodeId" />
								<input type="hidden" id="orderId"   name="orderId" />
								<input type="hidden" id="barcodeId"  name="barcodeId" />
								<input type="hidden" id="serRendId"  name="serRendId" />
								<input type="hidden" id="logoStatus"  name="logoStatus" />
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
									
									<td align="LEFT">
									<input type="submit" id="directPrintWithoutLogo" name="directPrintWithoutLogo" value=" For Combined Print " onclick="set('dispalyDirectTestPrintWithoutLogo');return test('dispalyDirectTestPrintWithoutLogo');"  /> 
									<input type="submit" id="print" name="print" value="DirectTestPrint"  style="visibility:hidden;" disabled onclick="set('directTestPrint');return test('directTestPrint');" /><br><input type="text" id="directPrintIssued"  name="directPrintIssued" class="input_field_medium validate[optional]" placeholder="Issuing to person" readOnly /></td>
									<td align="right"> <input type="submit" id="print" name="print" value="Print"  style="visibility:hidden;" disabled onclick="set('labPrint');return checkPrintCheckBox('labPrint');" /> 
									<input type="submit" id="printPreview" name="printPreview" value="Print Preview" onclick="set('labPrintPreview');return checkPrintCheckBox('labPrintPreview');" /> 
									<input type="submit" id="printWithoutLogo" name="printWithoutLogo" value="Lab Print Out" onclick="set('displayReceiptWithoutLogo');return checkPrintCheckBox('displayReceiptWithoutLogo');"/>
									</td>
							<%	} %>
							
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>