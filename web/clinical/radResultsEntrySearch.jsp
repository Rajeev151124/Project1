<%@page import="java.util.Iterator"%>
<%@page import="com.cgsl.neura.bean.RadiologyPatientResultTbl"%>
<%@page import="java.util.ArrayList"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="java.util.Date"%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.RadiologyPatientResultTbl" scope="page" />

<head>
		<style>
			tr.withPriorityCss{
				background-color:#FFA500;
			}
		</style>
		<script>
		<%	
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
			Utility util = Utility.getInstance();
			SimpleDateFormat sdf 	= 	new SimpleDateFormat(util.getDateFormat());
			SimpleDateFormat sdf1 	= 	new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat sdfT	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
			Date d= new Date();
			String currDate=sdf1.format(d);
		%>
			function set(target) {
				document.radiologyresultentry.dispatch.value	=	target;	
			}
								
			function loadValues() {
		<%		if(request.getAttribute("radiologySampList") != null && !request.getAttribute("radiologySampList").equals("")) {
					ArrayList	radiologyList	=	(ArrayList)request.getAttribute("radiologySampList");
					Iterator serListIt	=	radiologyList.iterator();	
					int ep	=	1;
					while(serListIt.hasNext()){
						RadiologyPatientResultTbl radiologyVo		=	(RadiologyPatientResultTbl)serListIt.next(); 						
							if(radiologyVo.getRadiologyPatientAcknowledgementTbl()!=null && radiologyVo.getRadiologyPatientAcknowledgementTbl().getEpisodeServiceRenderedTbl()!=null){ %>
								addRowOfContainers('<%=radiologyVo.getRadiologyPatientAcknowledgementTbl().getEpisodeServiceRenderedTbl().getPriority()%>','<%=radiologyVo.getUniqueID()%>','<%=radiologyVo.getResult()%>');
						<%		if(radiologyVo.getPatientResultId()!=null){	%>
										document.getElementById("patientResultId<%=ep%>").value    = 	'<%=radiologyVo.getPatientResultId()%>';
										document.getElementById("patientResultId<%=ep%>").disabled=true;
							<%	}else{ %>
									document.getElementById("patientResultId<%=ep%>").disabled=false;
						<%		}if(radiologyVo.getPatientDetailsTbl()!= null) { 	%>
									document.getElementById("patientId<%=ep%>").value    = 	'<%=radiologyVo.getPatientDetailsTbl().getPatientId()%>';
									document.getElementById("patientIdh<%=ep%>").innerHTML    = 	'<%=radiologyVo.getPatientDetailsTbl().getPatientId()%>';
						<%			String patName=	"";
									String ageG	  = "";
									if(radiologyVo.getPatientDetailsTbl().getFirstName()!= null){ 
										patName = radiologyVo.getPatientDetailsTbl().getFirstName();
									}if(radiologyVo.getPatientDetailsTbl().getLastName()!= null){ 
										patName = patName +" " +radiologyVo.getPatientDetailsTbl().getLastName();
									}%>
									document.getElementById("patNameh<%=ep%>").innerHTML    = 	'<%=patName%>';
						<%    	if(radiologyVo.getPatientDetailsTbl().getDob() != null) {
									ageG	=	util.convertDatetoAgeWithSingleLetter(sdf.format(radiologyVo.getPatientDetailsTbl().getDob()));
								}if(radiologyVo.getPatientDetailsTbl().getMasterGenderTbl() != null) {
									if(radiologyVo.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equals("Male")){
										ageG	=	ageG +"/"+"M";
									}else{
										ageG	=	ageG +"/"+"F";
									}
								}	 %>
									document.getElementById("ageh<%=ep%>").innerHTML    = 	'<%=ageG%>';
						<%		}if(radiologyVo.getEpisodeDetailsTbl() != null) { 	%>
									document.getElementById("episodeId<%=ep%>").value  	 = 	'<%=radiologyVo.getEpisodeDetailsTbl().getEpisodeId()%>';
									document.getElementById("episodeIdh<%=ep%>").innerHTML  	 = 	'<%=radiologyVo.getEpisodeDetailsTbl().getEpisodeId()%>';
						<% String refdoc = null;

							if (radiologyVo != null && radiologyVo.getEpisodeDetailsTbl() != null
									&& radiologyVo.getEpisodeDetailsTbl().getEmpDetailsTbl() != null && radiologyVo
											.getEpisodeDetailsTbl().getEmpDetailsTbl().getMasterTitleTbl() != null) {

								refdoc = radiologyVo.getEpisodeDetailsTbl().getEmpDetailsTbl().getMasterTitleTbl()
										.getTitleDesc() + " "
										+ radiologyVo.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName() + " "
										+ radiologyVo.getEpisodeDetailsTbl().getEmpDetailsTbl().getMiddleName() + " "
										+ radiologyVo.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName();
							}

							if (radiologyVo.getEpisodeDetailsTbl().getEmpDetailsTbl() != null) {%>	
										document.getElementById("refdoc<%=ep%>").innerHTML  	 = 	'<%=radiologyVo.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()%>';
						<%			}
									if(refdoc != null) {  %>	
										document.getElementById("refdoc<%=ep%>").innerHTML  	 = 	'<%=refdoc%>';
					<%				}
								}if(radiologyVo.getRadiologyPatientAcknowledgementTbl().getEpisodeServiceRenderedTbl()!= null) { 	%>
									document.getElementById("serviceName<%=ep%>").value	         = 	'<%=radiologyVo.getRadiologyPatientAcknowledgementTbl().getEpisodeServiceRenderedTbl().getServiceAlias()%>';
									document.getElementById("serviceNameh<%=ep%>").innerHTML	 = 	'<%=radiologyVo.getRadiologyPatientAcknowledgementTbl().getEpisodeServiceRenderedTbl().getServiceAlias()%>';
									document.getElementById("serviceRenderedID<%=ep%>").value	 =  '<%=radiologyVo.getRadiologyPatientAcknowledgementTbl().getEpisodeServiceRenderedTbl().getServiceRenderedId()%>';
									document.getElementById("orderedDate<%=ep%>").innerHTML  	 = 	'<%=sdfT.format(radiologyVo.getRadiologyPatientAcknowledgementTbl().getEpisodeServiceRenderedTbl().getGeneratedTime())%>';
									document.getElementById("orderId<%=ep%>").value	 			 =  '<%=radiologyVo.getRadiologyPatientAcknowledgementTbl().getEpisodeServiceRenderedTbl().getOrderId()%>';
									document.getElementById("orderIdh<%=ep%>").innerHTML  	     = 	'<%=radiologyVo.getRadiologyPatientAcknowledgementTbl().getEpisodeServiceRenderedTbl().getOrderId()%>';
						 <%		}if(radiologyVo.getGeneratedBy() != null) { 	%>
									document.getElementById("statustext<%=ep%>").innerHTML		 = 	'<%=radiologyVo.getGeneratedBy()%>';
						 <%		}if(radiologyVo.getStatus()!= null){  %>
									document.getElementById("statustext<%=ep%>").value		     = 	'<%=radiologyVo.getResult()%>'; 
						<%      }
							}
							ep++;
					}
				}else{
					  if(request.getAttribute("RES")==null){%>
					   $('#searchSample').click();
				<%	  }
				}%>
			}
			
			$(function(){
				$(function() {
				  $('#dateFrom').datepicker({ 
					 	maxDate: new Date,
						dateFormat: 'dd/mm/yy',
						constrainInput: true,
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
						constrainInput: true,
						changeMonth: true,
						changeYear: true
				   });
				});
			});
			
			$(document).ready(function() {
				$("#radiologyresultentry").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
		<%		if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Radiology Result Search', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
		<%		}	%>		
				loadValues();
		<%		if(request.getAttribute("PatId") != null ) {%>
					document.getElementById("patientID").value    = 	'<%=request.getAttribute("PatId").toString()%>';
		<%		}if(request.getAttribute("radiologyfromDate") != null ) {%>
					document.getElementById("dateFrom").value    = 	'<%=sdf1.format((Date)request.getAttribute("radiologyfromDate"))%>';
		<%		}if(request.getAttribute("radiologytoDate") != null ) {%>
					document.getElementById("dateTo").value    = 	'<%=sdf1.format((Date)request.getAttribute("radiologytoDate"))%>';
		<%		}if(request.getAttribute("radiologydeptID") != null ) {%>
					//document.getElementById("deptId").value    = 	'<%=request.getAttribute("radiologydeptID").toString()%>';
		<%		}	if(request.getAttribute("statusType") != null ) {
					String sType	=	 request.getAttribute("statusType").toString();
					if(sType.equalsIgnoreCase("Pending")){ %>
						document.getElementById("status1").checked=true;
		<%			}else if(sType.equalsIgnoreCase("Complete")){ %>
						document.getElementById("status2").checked=true;
		<%			}else if(sType.equalsIgnoreCase("All")){ %>
						document.getElementById("status3").checked=true;
		<%			}  
				}    %>
			});

			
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
				
				 $('#saveAck').click(function() {
				        if ($(this).is(':checked')) {
				            $('#radcheckID').attr('disabled', 'disabled');
				        }
				    });
			});
			
			//Auto Complete Manager
			$(function() {
			var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
			previousValue = "";
			$( "#serviceName" ).autocomplete({
				minLength: 3,
				source: "ajaxAction.do?dispatch=searchRadiologyServices",
				open: function(event, ui) {
					$(this).autocomplete("widget").css({
						"width": 600
					});					
				},
				select: function( event, ui ) {
					$( "#serviceName" ).val( ui.item.matName);
					$( "#testNameID" ).val( ui.item.matId);
					//$( "#matGrpId" ).val( ui.item.matGrpId);
					document.getElementById("serviceName").readOnly=true;
					return false;
				},
				change: function( event, ui ) {
					if(ui.item==null){
						document.getElementById("serviceName").value='';
						document.getElementById("testNameID").value='';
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
				document.getElementById('testNameID').value="";
				document.getElementById('serviceName').value="";
				document.getElementById('serviceName').readOnly=false;
		    }
		
			function addRowOfContainers(val,uniqueID,result) {
				//alert(uniqueID+"=="+result);
				var mlastRow=document.getElementById('containerDetailsTbl').rows.length-1;
				//alert(mlastRow);
				var tbl = document.getElementById('containerDetailsTbl');
				var lastRow = tbl.rows.length;
				//alert(lastRow);
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
				$(row).addClass('hder'); 
				if(mlastRow==-1) {
					
					var cell1 = row.insertCell(0);
					cell1.width="1%";
					var textNode1 = document.createTextNode('Check');
					cell1.appendChild(textNode1);
					
					var cell2 = row.insertCell(1);
					cell2.width="9%";
					var textNode2 = document.createTextNode('Patient ID');
					cell2.appendChild(textNode2);
					
					var cell22 = row.insertCell(2);
					cell22.width="15%";
					var textNode22 = document.createTextNode('Patient Name');
					cell22.appendChild(textNode22);
					
					var cell222 = row.insertCell(3);
					cell222.width="14%";
					var textNode222 = document.createTextNode('Age/Sex   ');
					cell222.appendChild(textNode222);
					
					var cell233 = row.insertCell(4);
					cell233.width="9%";
					var textNode233 = document.createTextNode('Ref. Doctor');
					cell233.appendChild(textNode233);
					
					var cell3 = row.insertCell(5);
					cell3.width="9%";
					var textNode3 = document.createTextNode('Encounter ID');
					cell3.appendChild(textNode3);  
					
					var cell4 = row.insertCell(6);
					cell4.width="9%";
					var textNode4 = document.createTextNode('Order ID');
					cell4.appendChild(textNode4);
					
					// cell41 = row.insertCell(7);
					//cell41.width="9%";
					//var textNode41 = document.createTextNode('BarcodeID');
					//cell41.appendChild(textNode41);
					
					var cell5 = row.insertCell(7);
					cell5.width="11%";
					var textNode5 = document.createTextNode('Service Name');
					cell5.appendChild(textNode5);
					
					var cell8 = row.insertCell(8);
					cell8.width="5%";
					var textNode8 = document.createTextNode('Ordered Date');
					cell8.appendChild(textNode8);
					
					var cell82 = row.insertCell(9);
					cell82.width="5%";
					var textNode82 = document.createTextNode('Result Type');
					cell82.appendChild(textNode82);
					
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
					el111.name 		= 	'radcheckID' + iteration;
					el111.id 		= 	'radcheckID' + iteration;
					el111.onclick	=	function(){resultSaveFun(uniqueID,result,iteration)}
					cell11.appendChild(el111);
					
					var el111p 		= 	document.createElement('input');
					el111p.type 		= 	'hidden';
					el111p.name 		= 	'patientResultId' + iteration;
					el111p.id 			= 	'patientResultId' + iteration;
					el111p.onclick	=	function(){resultSaveFun(uniqueID,result,iteration)}
					el111p.size			=	13;
					el111p.readOnly		=	true;
					cell11.appendChild(el111p);
					
					
					var cell1 		= 	row.insertCell(1);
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
					
					var cell111 		= 	row.insertCell(2);
					var el1111 		= 	document.createElement('input');
					el1111.type 	= 	'hidden';
					el1111.name 	= 	'patName' + iteration;
					el1111.id 		= 	'patName' + iteration;
					//el1111.size		=	13;
					el1111.readOnly	=	true;
					cell111.appendChild(el1111);
					
					var el1111h     = 	document.createElement('label');
					el1111h.name 	= 	'patNameh' + iteration;
					el1111h.id 		= 	'patNameh' + iteration;
					cell111.appendChild(el1111h);
					
					var cell111a 	= 	row.insertCell(3);
					var el1111ha    = 	document.createElement('label');
					el1111ha.name 	= 	'ageh' + iteration;
					el1111ha.id 	= 	'ageh' + iteration;
					el1111ha.size	=	15;
					cell111a.appendChild(el1111ha);
					
					var cell111d 	= 	row.insertCell(4);
					var el1111hd    = 	document.createElement('label');
					el1111hd.name 	= 	'refdoc' + iteration;
					el1111hd.id 	= 	'refdoc' + iteration;
					cell111d.appendChild(el1111hd);
					
					var cell3 		= 	row.insertCell(5);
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
					
					var cell31 		= 	row.insertCell(6);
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
					
					var cell4 		= 	row.insertCell(7);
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
					el15.readOnly	=	true;
					cell4.appendChild(el15);

					var cell12 		= 	row.insertCell(8);
					var el12h 		= 	document.createElement('label');
					el12h.name 		= 	'orderedDate' + iteration;
					el12h.id 		= 	'orderedDate' + iteration;
					cell12.appendChild(el12h);

					var cellg11	    = 	row.insertCell(9);
					var elg11       = 	document.createElement('input');
					elg11.type      = 	'button';
					elg11.name 	    = 	'statustext' + iteration;
					elg11.id 	    = 	'statustext' + iteration;
					elg11.onclick	=	function(){resultSaveFun(uniqueID,result,iteration)}
					cellg11.appendChild(elg11);
						
				}
			}
			function resultSaveFun(uniqueID,result,i){
			  //  alert(uniqueID+"======"+result);
				
				//var url='radDispSaveAction.do?dispatch=display&uniqueID='+uniqueID+'&result='+result;
				//window.open(url,'check','scrollbars=yes;dialogWidth:1000; dialogHeight:650;');
				var a	=	document.getElementById('containerDetailsTblLength').value;
				var count=0;
				for(b=1;b<=a;b++){
				if(document.getElementById('radcheckID'+i).checked){
						//arr.push(document.getElementById('radcheckID'+b).value);
						count++;
						if(count>1){
						//jQuery.blockUI( { 
			          //  theme:     true, 
			           // title:    'Radiology Print Detail', 
			           // message:  'Please Select Only One Check Box', 
			           // timeout:   2000 
						//});
					    document.getElementById('radcheckID'+b).checked=false;
						return false;
					}else{
					}
						var url='radDispSaveAction.do?dispatch=display&uniqueID='+uniqueID+'&result='+result;
						//targetWin = window.open(url,'123','scrollbar=yes;dialogWidth:1000; dialogHeight:650;');
						 var targetWin = window.open(url,'check','scrollbars=yes;dialogWidth:1000; dialogHeight:650;');
                  // Uncheck the checkbox on window close or minimize
                var handleWindowEvents = function() {
                    document.getElementById('radcheckID' + i).checked = false; // Uncheck the checkbox
                    targetWin.removeEventListener('unload', handleWindowEvents);
                    targetWin.removeEventListener('blur', handleWindowEvents);
                };
                targetWin.addEventListener('unload', handleWindowEvents);
                targetWin.addEventListener('blur', handleWindowEvents);
					}else{
						//alert("480---");
						jQuery.blockUI( { 
						theme:     true, 
						title:    'Radiology Result Search', 
						message:  'Please check the check Box', 
						timeout:   2000 
						});
					}
				}
			}
			
			function checkValidation(){
				if(document.getElementById("patientID").value!="" || document.getElementById("dateFrom").value!="" || document.getElementById("dateTo").value!="" || document.getElementById("deptId").value!="" ||document.getElementById("testNameID").value!=""){
					return true;
				}
				jQuery.blockUI( { 
					theme:     true, 
					title:    'Radiology Result Search', 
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
					<h3>Radiology Result Search</h3>    
				</div>
				<form id="radiologyresultentry" name="radiologyresultentry" action="radiologyResults.do" method="post">			
					<table width="100%">
						<tr>
							<td align="right" width="47%" >Patient ID</td>
							<td width=53%><input type="text" maxlength="14" name="patientID"  id="patientID"  />&nbsp;&nbsp;
								<input type="button" id="patClear" name="patClear" value="Clear" onclick="resetServiceValue()"/> 
							</td>
						</tr>
						<tr>
							
							<td align="right" width=47%>Date [From - To] </td>
							<td><input type="text" name="dateFrom" id="dateFrom" class="input_field_medium validate[custom[custdate]] text-input datepicker" onkeydown="return false" value="<%=currDate%>" />	-  <input type="text" name="dateTo" id="dateTo" class="input_field_medium validate[custom[custdate],future[#dateFrom]] text-input datepicker" onkeydown="return false" value="<%=currDate%>" /></td>
						</tr>
						<tr>
                            <td align="right" width="47%" >Service Name</td>
							<td width=53%><input type="text" size="25" class="input_field_medium" name="serviceName" id="serviceName" />&nbsp;&nbsp;
							    <input type="button" id="serviceResetBtn" name="serviceResetBtn" value="Clear" onclick="resetServiceValue1()"/> 
							</td>			           
						</tr>
						<tr>
							<td align="right">Status</td>
							<td>
								<input type="radio"  id="status1" name="status" value="Pending" checked="true">Pending&nbsp;&nbsp;
								<input type="radio"  id="status2" name="status" value="Complete">Complete&nbsp;&nbsp;
								<input type="radio"  id="status3" name="status" value="All">All&nbsp;&nbsp;

							</td>
						</tr>
						<tr>
							<td align="right" colspan="2">
								<input type="submit" id="searchSample" name="searchSample" value="Search" onclick="set('searchResultPending');return checkValidation();" />
								
							</td>
						</tr>
						<tr>
							<td colspan="2"> 
								<div style="width:100%; height:300px; overflow:scroll; border:1px solid;">
									<table id="containerDetailsTbl" border="0" width="112%">
										<input type="hidden" name="containerDetailsTblLength" id="containerDetailsTblLength" />
									</table>
								</div>
							</td>
						</tr>
						<tr>
							<td align="right" colspan="2">
							<input type="hidden" id="dispatch" name="dispatch" />
							    <input type="hidden" id="testNameID" name="testNameID" />
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%=session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</td>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>