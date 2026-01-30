<%@ page import="com.cgsl.neura.bean.Stage3MaternalDetailsTbl"%>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.Stage3MaternalDetailsTbl" scope="page" />

<html>
	<head>
<style>
	
	 .pointerEvents{
                pointer-events:none !important;
                }
	</style>
		<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
		<title>..:: Neura - Maternity Stage 3 ::..</title>
	    <script>
		
		    function goto1(str){
			    if(str == "manual"){
			    //	document.getElementById("manualPlacentalDelivary").value="";
			    	document.getElementById("tab3").style.display="inline-table";
			    }else if(str=="spontaneous"){
			   		document.getElementById("tab3").style.display="none";
			   		document.getElementById("manualPlacentalDelivary").value="";
			    }else if( str=="placentalAnamoly1")	{
					document.getElementById("tab").style.display="inline-table";
				} else {
					document.getElementById("tab").style.display="none";
					document.getElementById("placentalAnamolyType").value="";
				}
		    }
function set(target){
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 6000);
				document.saveForm.dispatch.value	=	target;	
			}			
		    
			function MM_openBrWindow(theURL,winName,features) { //v2.0
				window.open(theURL,winName,features);
			}
			function PopupCenter(pageURL, title,w,h,criteria) {
				var pageURL				=	""+pageURL+"?criteria="+criteria+"&stage=stage3";
				var left 				= 	(screen.width/2)-(w/2)+85;
				var top 				= 	(screen.height/2)-(h/2)-32;
				var targetWin 			= 	window.open (pageURL, title, 'toolbar=no, location=no, directories=no, status=no, menubar=no, scrollbars=yes, resizable=no, copyhistory=no, width='+w+', height='+h+', top='+top+', left='+left);
				targetWin.focus();
			}
			function GetValueFromChild(id,firstName,episodeId,epiosdeType,EpsiodeDate,Status,gender,dob) {
				document.getElementById("patientId").value=id;
				document.getElementById("name").value=firstName;
				document.getElementById("patientId").focus();
				document.getElementById("episodeId").value=episodeId;
			}
			
			$(document).ready(function() {
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
				<%	if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status");   	%>
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Maternity Stage-3', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
				<%	} %>
					loadValues();
			});
			
			function loadValues(){
						<%if(request.getAttribute("epiStatus")!=null ){
					String epiStatus  = (String) request.getAttribute("epiStatus");
					if(epiStatus.equalsIgnoreCase("close")){%>
					document.getElementById("update").disabled=true;
					<%}}%>
			<% if(request.getAttribute("stag3Bean")!=null){
				bean =(Stage3MaternalDetailsTbl)request.getAttribute("stag3Bean");
				if(bean!=null){
				System.out.println(bean.getSutureType()+"-----");
					if(bean.getPatientDetailsTbl()!=null){  %>
						document.getElementById("patientId").value	 =	'<%=bean.getPatientDetailsTbl().getPatientId()%>';
		<%				if(bean.getPatientDetailsTbl().getFirstName()!=null && bean.getPatientDetailsTbl().getLastName()!=null){  %>
							document.getElementById("name").value	 =	'<%=bean.getPatientDetailsTbl().getFirstName()+" "+bean.getPatientDetailsTbl().getLastName()%>';
		<%				}
					}if(bean.getStage3Id()!=null){ %>
						document.getElementById("stage3Id").value	 	 =	'<%=bean.getStage3Id()%>';
		<%			}if(bean.getEpisodeDetailsTbl()!=null){	%>
						document.getElementById("episodeId").value	 =	'<%=bean.getEpisodeDetailsTbl().getEpisodeId()%>';
		<%			}if(bean.getPlacentalCondition()!=null	&&	bean.getPlacentalCondition().equalsIgnoreCase("Complete"))	{%>
						document.getElementById("placentalCondition1").click();
		<%			} else{%>
						document.getElementById("placentalCondition2").click();
		<%			}%>
		<%			if(bean.getSutureType()!=null	&&	bean.getSutureType().equalsIgnoreCase("SilkThread"))	{%>
		
						document.getElementById("sutureType1").click();
		<%			} else if(bean.getSutureType()!=null	&&	bean.getSutureType().equalsIgnoreCase("catgut"))	{%>
						document.getElementById("sutureType2").click();
		<%			} else if(bean.getSutureType()!=null	&&	bean.getSutureType().equalsIgnoreCase("prolene")){%>
						document.getElementById("sutureType3").click();
		<%			}%>
									
				<%}%>
		<%if(bean.getPlacentalDeliveryType()!=null	&&	bean.getPlacentalDeliveryType().equalsIgnoreCase("Manual")) {%>
						document.getElementById("Manual").click();
		<%				if(bean.getManualPlacentalDelivery()!=null){ %>
							document.getElementById("manualPlacentalDelivary").value	 =	'<%=bean.getManualPlacentalDelivery()%>';
		<%				}
					} if(bean.getPlacentalDeliveryType()!=null	&&	bean.getPlacentalDeliveryType().equalsIgnoreCase("Spontaneous")) {%>
						document.getElementById("Spontaneous").click();
		<%			}if(bean.getPlacentalAnomaly()!=null && bean.getPlacentalAnomaly()==1){ %>
						document.getElementById("placentalAnamoly1").click();
		<%          	if(bean.getPlacentalAnomalyType()!=null){ %>
							document.getElementById("placentalAnamolyType").value	 =	'<%=bean.getPlacentalAnomalyType()%>';
		<%				}
					} else{ %>
						document.getElementById("placentalAnamoly2").click();
		<%			}	
					String delNotes="";
					if(bean.getDeliveryNotes()!=null){
						
						delNotes=bean.getDeliveryNotes().replace("\"", "");
					}%>	
						
					var deliveryNotes = "<%=delNotes.replaceAll("[\r]", "").replaceAll("[\n]", "<br/>")%>";
					while(deliveryNotes.includes('br/>')) {  
						deliveryNotes = deliveryNotes.replace('<br/>', '\n');
					} 
					document.getElementById("remarks").value = deliveryNotes;
	
				
		<%	  } %>
				
			}
			
				function refresh(){
						location.reload();
					}
			
			function removeValidations() {
				$('#episodeId').removeClass('validate[required]');
				$('#remarks').removeClass('validate[required]');
			}	
		</script>
	</head>
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Maternity Stage-3 Details</h3>    
				</div>		
				<form name="saveForm"  id="saveForm" action="stage3Action.do" method="post"> 
					<table width="100%">
					  <tbody>
						<tr>
							<td width="50%" align="right">Patient ID<span class="mandatory"> *</span></td>
					<%	if(request.getAttribute("buttonText")!=null && request.getAttribute("buttonText").equals("update")){ %>
							<td>
								<input name="patientId"  type="text"  id="patientId"  size="15" maxlength="15" class="input_field_medium validate[required]" readOnly="readOnly"/>
							</td>
					<% }else{ %>
							<td>
								<input name="patientId"  type="text"  id="patientId"  size="15" maxlength="15" class="input_field_medium validate[required]" readOnly="readOnly"/>
									<a href="javascript:PopupCenter('patientOpenSFS.jsp','111',835,650,'search'); ">
											<img border="0" src="images/icon_sfs.gif" class="icon">
									</a>
								<input name="fetch" type="submit" id="fetch" value="Fetch details..." onclick="set('fetch');removeValidations()" style="display:none;"//>
							</td>
					<% } %>
							<input type="hidden" name="stage3Id" id="stage3Id" value=""/>
						</tr> 
						<tr>
							<td width="50%" align="right">Episode ID<span class="mandatory"> *</span></td>
							<td ><input name="episodeId" type="text" id="episodeId"  size="15" maxlength="15" value="" class="input_field_medium validate[required]" readOnly="readOnly"/>
							</td>
						</tr>		
						<tr>
							<td width="50%" align="right">Patient Name</td>
							<td><input name="name" type="text" id="name"  size="15" maxlength="15" readOnly /></td>
						</tr> 						
						<tr>
							<td width="50%" align="right">Placental Condition</td>
							<td>
								<input name="placentalCondition" type="radio" id="placentalCondition1" value="Complete"/>Complete&nbsp;&nbsp;
								<input name="placentalCondition" type="radio" id="placentalCondition2" value="Incomplete" />Incomplete&nbsp;
							</td>
						</tr> 	
						<tr>
							<td width="50%" align="right">Placental Delivery Type</td>
							<td>
								<input name="placentalDelivaryType" type="radio" id="Manual" value="Manual" onClick="goto1('manual');" />Manual&nbsp;&nbsp;
								<input name="placentalDelivaryType" type="radio" id="Spontaneous"  value="Spontaneous" onClick="goto1('spontaneous');" />Spontaneous&nbsp;
							</td>
						</tr>
						</tbody>
					</table>
						
					<table width="100%" id="tab3" style="display:none">
						<tr>
							<td  align="right" width="50%">Manual Placental Delivery:</td>
							<td><select  id="manualPlacentalDelivary" name="manualPlacentalDelivary">
								 <option value="" Selected ="true">Select</option>										
								 <option value="Fundal Pressure" >Fundal Pressure</option>
								 <option value="Brandt Andraws Method" >Brandt Andraws Method</option>  
							</select></td>
						</tr>
					</table>
					<table width="100%" >
						<tr>
							<td width="50%" align="right">Suture Type</td>
							<td>
								<input name="sutureType" type="radio" id="sutureType1" value="SilkThread"/>SilkThread&nbsp;&nbsp;
								<input name="sutureType" type="radio" id="sutureType2" value="catgut" />catgut&nbsp;
								<input name="sutureType" type="radio" id="sutureType3" value="prolene" />prolene&nbsp;
							</td>
						</tr> 
						<tr>
							<td width="50%" align="right">Placental Anamoly</td>
							<td> 
								<input name="placentalAnamoly" type="radio" id="placentalAnamoly1" onClick="goto1('placentalAnamoly1')" value="Yes"/>Yes&nbsp;&nbsp;
								<input name="placentalAnamoly" type="radio" id="placentalAnamoly2" onClick="goto1('placentalAnamoly2')" value="No" />No&nbsp;
							</td>
						</tr> 
						<tr>
						<td colspan="2">
							<table width="100%" id="tab" style="display:none">
							  <tr>
								<td width="50%" align=right>Placental Anomaly Type:</td>
								<td width="50%"  ><select  id="placentalAnamolyType" name="placentalAnamolyType">
														<option value="" Selected ="true">Select</option>
														<option value="Meconium Stained" >Meconium Stained</option>
														<option value="Missing Seccunturiate Lobe" >Missing Seccunturiate Lobe</option>
													</select>
								</td>	
							</tr>
							</table>
						</td>
						</tr>
						<tr>
							<td width="50%" align="right">Delivery Notes<span class="mandatory"> *</span></td>
							<td>
								<textarea name="remarks" id="remarks"  class="input_field_medium validate[required]" style="overflow:auto" maxlength="1000" rows="4" cols="30"></textarea>
							</td>
						</tr> 
					</table>
					<table width="100%">
						<tbody>  
							<tr>
								 <th width="100%" class="tblFooters" align="right" >
						<%			if(request.getAttribute("buttonText")!=null && request.getAttribute("buttonText").equals("update")){ %>
										<input name="update" type="submit" value="Update" id="update" class="addPointerEvents" onclick="set('update');"/>
										<input name="reset" type="button" id="reset" value="Reset" onclick="refresh()""/>
						<%			}else {	%>
										<input name="save" type="submit" id="save" value="Save" class="addPointerEvents" onclick="set('save');"/>
										<input name="reset" type="reset" id="reset" value="Reset" onclick="$('#saveForm').validationEngine('hide');"/>
						<%			}  %> 
									<input name="dispatch" type="hidden" id="dispatch"/>
				
								  </th>
							</tr>
						</tbody>
					</table>
				</form>
			</div>
		</div>
	</body>
</html>