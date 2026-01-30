<%@page import="com.cgsl.neura.bean.LabSampleMcTbl"%>
<%@page import="java.util.Iterator"%>
<%@page import="com.cgsl.neura.bean.RadiologyPatientResultTbl"%>
<%@ page import	=	"com.cgsl.neura.bean.RadiologyPatResTbl" %>
<%@page import="java.util.ArrayList"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="java.util.Date"%>

<head>
		<style>
			tr.withPriorityCss{
				background-color:#FFA500;
			}
			 .pointerEvents{
                pointer-events:none !important;
                }
		</style>
		<script>
		<%	
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
			Utility util = Utility.getInstance();
			SimpleDateFormat sdf 	= 	new SimpleDateFormat(util.getDateFormat());
			SimpleDateFormat sdf1 	= 	new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat sdfT	=	new SimpleDateFormat("dd/MM/yyyy hh:mma");
			Date d= new Date();
			String currDate=sdf1.format(d);
		%>
			function set(target) {
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                  $('.addPointerEvents').removeClass('pointerEvents');
                   }, 3000)
				//alert("-------"+target)
				document.radiologyacknowledge.dispatch.value	=	target;	
			}
		function loadValues() {
	<%		if(request.getAttribute("radioPrintSearch") != null && !request.getAttribute("radioPrintSearch").equals("")) {
				ArrayList	radiologyList	=	(ArrayList)request.getAttribute("radioPrintSearch");
				Iterator serListIt	=	radiologyList.iterator();	
				int ep	=	1;
				while(serListIt.hasNext()){
					RadiologyPatientResultTbl radiologyVo		=	(RadiologyPatientResultTbl)serListIt.next();  	
						if(radiologyVo.getRadiologyPatientAcknowledgementTbl()!=null && radiologyVo.getRadiologyPatientAcknowledgementTbl().getEpisodeServiceRenderedTbl()!=null) { %>
							addRowOfContainers('<%=radiologyVo.getRadiologyPatientAcknowledgementTbl().getEpisodeServiceRenderedTbl().getPriority()%>','<%=radiologyVo.getPatientResultId()%>','<%=request.getAttribute("SC")%>');							
					<%		if(radiologyVo.getPatientDetailsTbl()!= null) { 	%>
								document.getElementById("patientIdh<%=ep%>").innerHTML    = 	'<%=radiologyVo.getPatientDetailsTbl().getPatientId()%>';
					<%		}	String patName=	"";
								if(radiologyVo.getPatientDetailsTbl().getFirstName()!= null){ 
									patName = radiologyVo.getPatientDetailsTbl().getFirstName();
								}if(radiologyVo.getPatientDetailsTbl().getLastName()!= null){ 
									patName = patName +" " +radiologyVo.getPatientDetailsTbl().getLastName();
								}%>
								document.getElementById("patNameh<%=ep%>").innerHTML    = 	'<%=patName%>';
					<%		if(radiologyVo.getEpisodeDetailsTbl() != null) { 	%>
								document.getElementById("episodeID<%=ep%>").innerHTML  	 = 	'<%=radiologyVo.getEpisodeDetailsTbl().getEpisodeId()%>';
					<%	    }if(radiologyVo.getRadiologyPatientAcknowledgementTbl()!=null && radiologyVo.getRadiologyPatientAcknowledgementTbl().getMsMatServiceHeaderSpTbl()!=null) { 	%>
								document.getElementById("testNameID<%=ep%>").innerHTML  	 = 	'<%=radiologyVo.getRadiologyPatientAcknowledgementTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc() %>';
					<%		}if(request.getAttribute("SC").toString().equalsIgnoreCase("Pending")) { 	%>	
								document.getElementById("statusID<%=ep%>").innerHTML    = 	'<%=radiologyVo.getStatus()%>';
					<%      }if(radiologyVo.getGeneratedDate()!=null && radiologyVo.getGeneratedDate()!=null) { 	%>
								document.getElementById("generatedDate<%=ep%>").innerHTML  	 = 	'<%=sdf1.format(radiologyVo.getGeneratedDate()) %>';
					<%		}
						}
						ep++;
				}
			}
			if(request.getAttribute("risPrintSearch") != null && !request.getAttribute("risPrintSearch").equals("")) {
				ArrayList	radiologyList	=	(ArrayList)request.getAttribute("risPrintSearch");
				Iterator serListIt	=	radiologyList.iterator();	
				int ep	=	1;
				while(serListIt.hasNext()){
					RadiologyPatResTbl radiologyVo		=	(RadiologyPatResTbl)serListIt.next();  	
						if(radiologyVo.getEpisodeServiceRenderedTbl()!=null) { %>
							addRowOfContainers('<%=radiologyVo.getEpisodeServiceRenderedTbl().getPriority()%>','<%=radiologyVo.getPatientResultId()%>','<%=request.getAttribute("SC")%>');						
					<%		if(radiologyVo.getPatientDetailsTbl()!= null) { 	%>
								document.getElementById("patientIdh<%=ep%>").innerHTML    = 	'<%=radiologyVo.getPatientDetailsTbl().getPatientId()%>';
					<%		}	String patName=	"";
								if(radiologyVo.getPatientDetailsTbl().getFirstName()!= null){ 
									patName = radiologyVo.getPatientDetailsTbl().getFirstName();
								}if(radiologyVo.getPatientDetailsTbl().getLastName()!= null){ 
									patName = patName +" " +radiologyVo.getPatientDetailsTbl().getLastName();
								}%>
								document.getElementById("patNameh<%=ep%>").innerHTML    = 	'<%=patName%>';
					<%		if(radiologyVo.getEpisodeDetailsTbl() != null) { 	%>
								document.getElementById("episodeID<%=ep%>").innerHTML  	 = 	'<%=radiologyVo.getEpisodeDetailsTbl().getEpisodeId()%>';
					<%	    }if(radiologyVo.getEpisodeServiceRenderedTbl()!=null && radiologyVo.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl()!=null) { 	%>
								document.getElementById("testNameID<%=ep%>").innerHTML  	 = 	'<%=radiologyVo.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc() %>';
					<%		}if(request.getAttribute("SC").toString().equalsIgnoreCase("Pending")) { 	%>	
								document.getElementById("statusID<%=ep%>").innerHTML    = 	'<%=radiologyVo.getStatus()%>';
				<%    		  }if(radiologyVo.getEpisodeServiceRenderedTbl()!=null && radiologyVo.getEpisodeServiceRenderedTbl().getGeneratedDate()!=null) { 	%>
								document.getElementById("generatedDate<%=ep%>").innerHTML  	 = 	'<%=sdf1.format(radiologyVo.getEpisodeServiceRenderedTbl().getGeneratedDate()) %>';
				<%		}
						}
						ep++;
				}
			}else{
					  if(request.getAttribute("SC")==null){%>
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
			//	alert("doc ready");
				$("#radiologyacknowledge").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
		<%		if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Radiology Print Detail', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
		<%		}	%>		
				
		<%		if(request.getAttribute("PatId") != null ) {%>
					document.getElementById("patientID").value    = 	'<%=request.getAttribute("PatId").toString()%>';
		<%		}if(request.getAttribute("radiologyfromDate") != null ) {%>
					document.getElementById("dateFrom").value    = 	'<%=sdf1.format((Date)request.getAttribute("radiologyfromDate"))%>';
		<%		}if(request.getAttribute("radiologytoDate") != null ) {%>
					document.getElementById("dateTo").value    = 	'<%=sdf1.format((Date)request.getAttribute("radiologytoDate"))%>';
		<%      }if(request.getAttribute("radiologytestName") != null)  { %>
			        document.getElementById("testNameID").value    = 	'<%=request.getAttribute("radiologytestName").toString()%>';	
		<%		}if(request.getAttribute("radiologydeptID") != null ) {%>
					//document.getElementById("testTypeID").value    = 	'<%=request.getAttribute("radiologydeptID").toString()%>';
		<%		}	if(request.getAttribute("SC") != null ) {
					String sType	=	 request.getAttribute("SC").toString();
					if(sType.equalsIgnoreCase("Pending")){ %>
						document.getElementById("status1").checked=true;
		<%			}else if(sType.equalsIgnoreCase("Printable")){ %>
						document.getElementById("status2").checked=true;
		<%			}else if(sType.equalsIgnoreCase("risPrint")){ %>
						document.getElementById("status3").checked=true;
		<%			}  
				}    %>
				loadValues();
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
			//Added by srikar for checkbox condition
			function setUniqueId(){
				document.getElementById("print").disabled=false;
				var a	=	document.getElementById('containerDetailsTblLength').value;
				var count=0;
				for(b=1;b<=a;b++){
					if(document.getElementById('printCheckID'+b).checked) {
						//arr.push(document.getElementById('printCheckID'+b).value);
						count++;
						if(count>1){
							//alert("Please Select One Check Box At A Time");
						jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Radiology Print Detail', 
			            message:  'Please Select Only One Check Box', 
			            timeout:   2000 
						});
							document.getElementById('printCheckID'+b).checked=false;
							return false;
						}
					}else{
						
					}
                }
				
 	        }
			//End here
		   
		   function openResult(uid){
			   var a	=	document.getElementById('containerDetailsTblLength').value;
			   var flag = 0;
			   var b;
			   var arr = [];
			   var popups = [];
				for(b=1;b<=a;b++){
					if(document.getElementById('printCheckID'+b).checked) {
						arr.push(document.getElementById('printCheckID'+b).value);
					}
                }
				console.log("---length--"+arr.length);
				 if(arr.length==0) {
							jQuery.blockUI( { 
								theme:     true, 
								title:    'Radiology Print Detail', 
								message:  'Please Check At Least One Check Box', 
								timeout:   3000 
							});
							return false;  				
						}
				//var radioVal = document.getElementById('status').value;
				var radioVal = document.querySelector('input[name = status]:checked').value;
				if(radioVal=='risPrint'){
				for(var i=0;i<arr.length;i++){					
					var url		=	'radiologyRisPrintResult.jsp?uniqueID='+arr[i];
				    popups.push(window.open(url, 'windowOpenTab', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0'));
				}
				}else{
					for(var i=0;i<arr.length;i++){
					var url		=	'radiologyPrintResult.jsp?uniqueID='+arr[i];
				    popups.push(window.open(url,'windowOpenTab','scrollbars=yes, resizable=yes,height=800, width=700'));
				}
				}
			   }
				
			function addRowOfContainers(val,uniqueID,status) {
				//alert("***** addRowOfContainers *******"+val+"======"+uniqueID+"========="+status);
				var mlastRow=document.getElementById('containerDetailsTbl').rows.length-1;
				var tbl = document.getElementById('containerDetailsTbl');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
				$(row).addClass('hder'); 
				if(mlastRow==-1) {
					var cell0 = row.insertCell(0);
					cell0.width="1%";
					var textNode0 = document.createTextNode('Check');
					cell0.appendChild(textNode0);
					
					var cell1 = row.insertCell(1);
					cell1.width="9%";
					var textNode1 = document.createTextNode('Patient ID');
					cell1.appendChild(textNode1);
					
					var cell2 = row.insertCell(2);
					cell2.width="15%";
					var textNode2 = document.createTextNode('Patient Name');
					cell2.appendChild(textNode2);
					
					var cell3 = row.insertCell(3);
					cell3.width="15%";
					var textNode3 = document.createTextNode('Episode ID');
					cell3.appendChild(textNode3);
					
					var cell4 = row.insertCell(4);
					cell4.width="15%";
					var textNode4 = document.createTextNode('Test Name');
					cell4.appendChild(textNode4);
					
					var cell7 = row.insertCell(5);
					cell7.width="15%";
					var textNode7 = document.createTextNode('Generated Date');
					cell7.appendChild(textNode7);
					
					if(status=="Pending"){
						var cell6 = row.insertCell(6);
						cell6.width="15%";
						var textNode6 = document.createTextNode('Status');
						cell6.appendChild(textNode6);
					}
					
					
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
					if(status=="Printable"){
						var cel0 		= 	row.insertCell(0);
						var el0 		= 	document.createElement('input');
						el0.type 		= 	'checkbox';
						el0.name 		= 	'printCheckID' + iteration;
						el0.id 		    = 	'printCheckID' + iteration;
						el0.value       =    uniqueID;
						el0.onclick	    =	function(){setUniqueId()}
						cel0.appendChild(el0);
					}else if(status=="risPrint"){
						var cel0 		= 	row.insertCell(0);
						var el0 		= 	document.createElement('input');
						el0.type 		= 	'checkbox';
						el0.name 		= 	'printCheckID' + iteration;
						el0.id 		    = 	'printCheckID' + iteration;
						el0.value       =    uniqueID;
						el0.onclick	    =	function(){setUniqueId()}
						cel0.appendChild(el0);
					}else{
						var cel0 		= 	row.insertCell(0);
						var el0 		= 	document.createElement('input');
						el0.type 		= 	'checkbox';
						el0.name 		= 	'printCheckID' + iteration;
						el0.id 		    = 	'printCheckID' + iteration;
						el0.disabled	    =	true;
						cel0.appendChild(el0);
					}
					var cel1 		= 	row.insertCell(1);
					var el1 		= 	document.createElement('label');
					el1.name 		= 	'patientIdh' + iteration;
					el1.id 		    = 	'patientIdh' + iteration;
					el1.size		=	13;
					el1.readOnly	=	true;				
					cel1.appendChild(el1);
					
					var cel2 	= 	row.insertCell(2);
					var el2     = 	document.createElement('label');
					el2.name 	= 	'patNameh' + iteration;
					el2.id 		= 	'patNameh' + iteration;
					cel2.appendChild(el2);
					
					var cel3 		= 	row.insertCell(3);
					var el3     = 	document.createElement('label');
					el3.name 	= 	'episodeID' + iteration;
					el3.id 		= 	'episodeID' + iteration;
					cel3.appendChild(el3);
					
			        var cel4 	= 	row.insertCell(4);
					var el4     = 	document.createElement('label');
					el4.name 	= 	'testNameID' + iteration;
					el4.id 		= 	'testNameID' + iteration;
					cel4.appendChild(el4);
					
					var cel7 	= 	row.insertCell(5);
					var el7     = 	document.createElement('label');
					el7.name 	= 	'generatedDate' + iteration;
					el7.id 		= 	'generatedDate' + iteration;
					cel7.appendChild(el7);
					
					if(status=="Pending"){
						var cel6 	= 	row.insertCell(6);
						var el6     = 	document.createElement('label');
						el6.name 	= 	'statusID' + iteration;
						el6.id 		= 	'statusID' + iteration;
						cel6.appendChild(el6);
					}
					
					
				}
			}
			
			function vendorEnable(id){
				//alert(id);
				if(document.getElementById("outSouuce"+id).checked ){
					document.getElementById("vendorID"+id).disabled=false;				
				}else{
					document.getElementById("vendorID"+id).value="";				
					document.getElementById("vendorID"+id).disabled=true;					
				} 
			}
			
			function patientIdDisable(id){
				document.getElementById("labcheckID"+id).disabled=true;
			}
			
			function checkValidation(){
				if(document.getElementById("patientID").value!="" || document.getElementById("dateFrom").value!="" || document.getElementById("dateTo").value!="" ||document.getElementById("testNameID").value!=""){
					return true;
				}
				jQuery.blockUI( { 
					theme:     true, 
					title:    'Radiology Print Detail', 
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
					<h3>Radiology Print Result</h3>    
				</div>
				<form id="radiologyacknowledge" name="radiologyacknowledge" action="radiologyPrintAction.do" method="post">			
					<table width="100%">
						<tr>
							<td align="right" width="47%" >Patient ID</td>
							<td width=53%><input type="text" maxlength="14" name="patientID"  id="patientID"  />&nbsp;&nbsp;
								<input type="button" id="patClear" name="patClear" value="Clear" onclick="resetServiceValue()"/> 
							</td>
						</tr>
						<tr>
							<td align="right" width=47%>Date [From - To] </td>
							<td><input type="text" name="dateFrom" id="dateFrom" class="input_field_medium validate[custom[custdate]] text-input datepicker" onkeydown="return false" value="<%=currDate%>" />	-  <input type="text" name="dateTo" id="dateTo" class="input_field_medium validate[custom[custdate],future[#dateFrom]] text-input datepicker " onkeydown="return false" value="<%=currDate%>" /></td>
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
								<input type="radio"  id="status2" name="status" value="Printable"checked="true" >Printable  &nbsp;&nbsp;
								<input type="radio"  id="status1" name="status" value="Pending" >Pending&nbsp;&nbsp;
								<input type="radio"  id="status3" name="status" value="risPrint" >RIS Print  &nbsp;&nbsp;
							</td>
						</tr>
						<tr>
							<td align="right" colspan="2">
								<input type="submit" name="submit" id="searchSample" value= "Search" onclick="set('radioPrintSearch'); return checkValidation();" />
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
							<input type="button" name="print" id ="print" value="Print" disabled name="print" class="addPointerEvents" onclick="openResult(document.getElementById('uniqueid').value)" />
							<input type="hidden" name="uniqueid"  id ="uniqueid"/>
							<input type="hidden" id="testNameID" name="testNameID" />
							<input type="hidden" id="dispatch" name="dispatch" />
							<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</td>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>