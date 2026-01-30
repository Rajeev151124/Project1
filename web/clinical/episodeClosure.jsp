	<head>
		<title>..:: Neura - Episode Closure::..</title>	
		<script>
			
			function set(target) {
				document.closeForm.dispatch.value			=	target;
			}
			
			function closure(target) {
				if(target == 'closureHourConfig') {
					if(document.getElementById('hours').value == "" || document.getElementById('hours').value == "0") {
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Episode Closure', 
							message:  'Enter Hours !', 
							timeout:   2000 
						});
						return false;
					}
				}else if(document.getElementById('closureEpisodeId').value == "" && document.getElementById('episodeId').value == "") {
					
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Episode Closure', 
							message:  'Enter Episode Id', 
							timeout:   2000 
						});
						document.getElementById('closureEpisodeId').focus();
						return false;
					}else{
						if(document.getElementById('closureEpisodeId').value != "" && document.getElementById('episodeId').value != ""){
							
							jQuery.blockUI( { 
							theme:     true, 
							title:    'Episode Closure', 
							message:  'Please Enter only one Episode Id', 
							timeout:   2000 
						});
						resetServiceValues();
						document.getElementById('closureEpisodeId').focus();
						return false;
						}
					}
					/*if((document.getElementById('closureEpisodeId').value).substring(0,2).toUpperCase() != 'OP') {
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Episode Closure', 
							message:  'Enter OPD Episode only', 
							timeout:   2000 
						});
						document.getElementById('closureEpisodeId').focus();
						return false;
					}
					if((document.getElementById('closureEpisodeId').value).length != 14) {
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Episode Closure', 
							message:  'Enter proper Episode Id', 
							timeout:   2000 
						});
						document.getElementById('closureEpisodeId').focus();
						return false;
					}*/
					set(target);
				}	
				
		
			
			window.onload = function() {
			<%	if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Episode Closure', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
			<%	}	%>
			}
			
			$(document).ready(function () {
				$('#closeForm').validationEngine();
				var jqxhr = $.post("ajaxAction.do?dispatch=getClosureHour", {type: "data",success: function (data){} })
							.done(function(responseText) {
								$("#hours").val(responseText);
							})
			});
			
			$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#closureEpisodeId" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchEpisodeForClosureOrReopen",
					open: function(event, ui) {
					$(this).autocomplete("widget").css({
						"width": 630
					});					
					},
					select: function( event, ui ) {
						$(" #closureEpisodeId ").val( ui.item.epsiodeId );
						document.getElementById("closureEpisodeId").readOnly=true;
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("closureEpisodeId").value='';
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
					.append( "<a>" + item.patientId + "-" + item.patName + "-" + item.epsiodeId+ "-" + item.status+ "-" + item.genDate + "-" + item.conDocName+"</a>" )
					.appendTo( ul );
					
				};	
				
			});
			
			function resetServiceValues(){
				document.getElementById("closureEpisodeId").value='';
				document.getElementById("episodeId").value='';
				document.getElementById("closureEpisodeId").readOnly=false;
				document.getElementById("episodeId").readOnly=false;
			}
		
		</script>
	</head>
	<body>
	 	<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
				   <h3>Closure Time Configuration </h3>    
				</div>
				<form id="closeForm" name="closeForm" action="episodeClosureAction.do" method="post">
					<table width="100%" border="0">
						<tr>
							<td width="25%">Hours <span class="mandatory">*</span><input type="text" class="input_field_text validate[custom[onlyNumbers],maxSize[2]]" name="hours" id="hours" value=""/></td>
							<td><input type="submit" id="save" name="save" value="Save" disabled onclick="return closure('closureHourConfig');" /></td>
						</tr>
						<tr><th height="10px" colspan="2"></th></tr>
						<tr>
							<td colspan="2" align="left"><fieldset class="step"><legend></legend></fieldset></td>
						</tr>
						<tr><th height="10px" colspan="2"></th></tr>
						<tr>
							<td>Close OPD Episodes </td>
							<td><input type="submit" name="closureSave" value="Yes" onclick="set('opdEpisodeClosure')" disabled /> </td>
						</tr>
						<tr><th height="10px" colspan="2"></th></tr>
						<tr>
							<td colspan="2" align="left"><fieldset class="step"><legend></legend></fieldset></td>
						</tr>
						<tr><th height="10px" colspan="2"></th></tr>
						<tr>
							<td colspan="2"><input type="text" class="input_field_stext validate[custom[onlyLetterNumber],maxSize[14]]" name="closureEpisodeId" id="closureEpisodeId"/> (Patient Encounter-ID)
							<input type="text" class="input_field_stext validate[custom[onlyLetterNumber],maxSize[14]]" name="episodeId" id="episodeId" align="left" /> (Visit-ID)<font color="red"> (With-Out Auto Search)</td>

						</tr>
						<tr>
							<td>Action&nbsp;&nbsp;&nbsp;
								<input type="radio" name="opdClosure" value="open"/> Re-Open
								<input type="radio" name="opdClosure" value="close" checked="checked"/> Close 
							</td>
							<td>
								<input type="button" id="patClear" name="patClear" value="Clear" onclick="resetServiceValues()"/>
								<input type="submit" name="closureSave" value="Execute" onclick="return closure('opdEpisodeReOpen')"  /> 
							</td>
						</tr>
						<tr><th height="10px" colspan="2"></th></tr>
						<tr>
							<td colspan="2" align="left"><fieldset class="step"><legend></legend></fieldset></td>
						</tr>
					</table>
					<input type="hidden" id="dispatch" name="dispatch"/> 
				</form>
			</div>
		</div>
	</body>