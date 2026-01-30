<%@page import="com.cgsl.neura.bean.EpisodeServiceRenderedTbl"%>
<%@page import="java.util.ArrayList"%>
<%@page import="java.util.Iterator"%>
<%@page import="java.util.Hashtable"%>
<%@ page import ="java.text.DecimalFormat" %>
<%@ page import ="java.text.NumberFormat" %>
<%@page import="com.cgsl.neura.utility.Utility"%>
<% Utility util = Utility.getInstance(); %>
<% NumberFormat formatter =	 new DecimalFormat("#0.00"); %>
<jsp:useBean id="form" class="com.cgsl.neura.bean.EpisodeServiceRenderedTbl" scope="page" />
	<head>
		<title>..:: Neura - Change Payer Plan ::..</title>
		<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
		<script>
			function set(target){				
				document.displayForm.dispatch.value			=	target;				
			}

			function GetValueFromChild(id,firstName,episodeId,epiosdeType,EpsiodeDate,Status) {				
				document.getElementById("patientId").value	=	id;
				document.getElementById("patientId").readOnly=true;
				document.getElementById("episodeId").value	=	episodeId;
				document.getElementById("episodeId").readOnly=true;
				getCurrentPayerPlan(id,episodeId,'currentPayer');
				getPatientPayerPlans(id,episodeId,'convertPayerId');
				$("#search").click();
			}

			function MM_openBrWindow(theURL,winName,features) { //v2.0
			    window.open(theURL,winName,features);
			}

			/*function PopupCenter(pageURL, title,w,h,criteria) {
				var pageURL				=	""+pageURL+"?criteria="+criteria;
				var left 				= 	(screen.width/2)-(w/2)+85;
				var top 				= 	(screen.height/2)-(h/2)-32;
				var targetWin 			= 	window.open (pageURL, title, 'toolbar=no, location=no, directories=no, status=no, menubar=no, scrollbars=yes, resizable=no, copyhistory=no, width='+w+', height='+h+', top='+top+', left='+left);
				targetWin.focus();
			}*/
			
			$(document).ready(function(){
				$('#displayForm').validationEngine();
			<%	if(request.getAttribute("status") != null) {
					String status 		=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Change Payer Plan', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
			<%	} %>
			});
			$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#patientId" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchOpenEpisodesExceptOPD",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 500
						});					
					},
					select: function( event, ui ) {
						GetValueFromChild(ui.item.patientId,ui.item.patName,ui.item.epsiodeId,ui.item.episodeType,ui.item.date,ui.item.status);
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("patientId").value='';
							document.getElementById("episodeId").value='';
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
					.append( "<a>" + item.patientId + "-" + item.patName + "-" + item.epsiodeId+"</a>" )
					.appendTo( ul );
					
				};	
				
			});
			$(function() {
				$("#search").click(function() {
					$('#convertPayerId').removeClass('validate[required]');
					var formStatus 		= 	$('#displayForm').validationEngine('validate');
					if(formStatus) {
						var patientId	=	document.getElementById('patientId').value;
						var episodeId	=	document.getElementById('episodeId').value;
						var oTable1 	= 	$("#episode").dataTable();
						oTable1.fnDestroy();
						oTable			=	$("#episode").dataTable( {
												"bServerSide": true,
												"sAjaxSource": "changePayerPlanAction.do?dispatch=getEpisodeServiceDetails&patientId="+patientId+"&episodeId="+episodeId+"",
												"bProcessing": true,
												"sPaginationType": "full_numbers",
												"bJQueryUI": true,
												"aoColumns": [	{ "sName": "s_no" },
																{ "sName": "service_group" },
																{ "sName": "department" },
																{ "sName": "service" },
																{ "sName": "payer_plan" },
																{ "sName": "unit_price" },
																{ "sName": "quantity" },
																{ "sName": "net_price" }
															  ]
											});
						document.getElementById('serHdr').style.display		=	"table-row";
						document.getElementById('episode').style.display	=	"table";
						document.getElementById('serVal').style.display		=	"table-row";
					}						
				});
				$("#convert").click(function() {
					$('#convertPayerId').addClass('validate[required]');
					var formStatus 		= 	$('#displayForm').validationEngine('validate');
					if(formStatus) {
						var patientId	=	document.getElementById('patientId').value;
						var episodeId	=	document.getElementById('episodeId').value;
						var payerId		=	document.getElementById('convertPayerId').value;
						$('#currentPayer').empty();
						$('#convertPayerId').empty();
						var oTable1 	= 	$("#episode").dataTable();
						oTable1.fnDestroy();
						oTable			=	$("#episode").dataTable( {
												"bServerSide": true,
												"sAjaxSource": "changePayerPlanAction.do?dispatch=convertPayerDetails&patientId="+patientId+"&episodeId="+episodeId+"&payerId="+payerId+"",
												"bProcessing": true,
												"sPaginationType": "full_numbers",
												"bJQueryUI": true,
												"aoColumns": [	{ "sName": "s_no" },
																{ "sName": "service_group" },
																{ "sName": "department" },
																{ "sName": "service" },
																{ "sName": "payer_plan" },
																{ "sName": "unit_price" },
																{ "sName": "quantity" },
																{ "sName": "net_price" }
															  ]
											});
						document.getElementById('serHdr').style.display		=	"table-row";
						document.getElementById('episode').style.display	=	"table";
						document.getElementById('serVal').style.display		=	"table-row";
						setTimeout(function(){
							getCurrentPayerPlan(patientId,episodeId,'currentPayer');
							getPatientPayerPlans(patientId,episodeId,'convertPayerId');
							jQuery.blockUI( { 
								theme:     true, 
								title:    'Change Payer Plan', 
								message:  'Payer Changed Successfully.', 
								timeout:   2000 
							});
						}, 3000);
					}
				});
			});
// added by anilkumar 
 function resetvalues(){
	document.getElementById('patientId').value="";
    document.getElementById('patientId').removeAttribute('readonly');
	document.getElementById('episodeId').value="";
	document.getElementById("currentPayer").textContent = "";

}
			
		</script>
	</head>
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
				   <h3>Change Payer Plan</h3>    
				</div>
				<form name="displayForm" id="displayForm" action="changePayerPlanAction.do" method="post">
					<table width="100%">
						<tr>
							<td width="50%" align="right">Patient Id <span class="mandatory">*</span></td>
							<td width="50%">
								<input type="text" id="patientId" name="patientId" class="input_field_medium validate[required]"/>
								<!-- <a href="javascript:PopupCenter('patientIPDSFS.jsp','111',835,650,'search'); ">
									<img border="0" src="images/icon_sfs.gif" class="icon">
								</a> -->
							</td>
						</tr>
						<tr>
							<td align="right">Episode Id <span class="mandatory">*</span></td>
							<td><input type="text" class="input_field_medium" id="episodeId" name="episodeId"  />&nbsp;</td>
						</tr> 
						<tr>
							<!-- <td align="right">Payer Plan Details&nbsp;</td>-->
							<td align="right">Current Payer Plan&nbsp;</td>
							<td><span id="currentPayer"></span></td>		
						</tr>
						<tr>
							<td align="right">Convert Payer Plan to <span class="mandatory">*</span></td>
							<td align="left"><select id="convertPayerId" name="convertPayerId" class="input_field_mdropdown validate[required]">
								<option value="">Select</option>
							</select></td>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colSpan="2">
								<input name="convert" type="button" id="convert" value="Convert" onclick=""/>
								<input type="button" name="reset" id="reset" value="Reset" onclick="resetvalues();"/>
								<input type="hidden" name="search" id="search"/>
								<input type="hidden" name="dispatch" id="dispatch"/> 
							</th>
						</tr>
						<tr id="serHdr" align="center" style="display:none;">
							<td colspan="2" align="left"><fieldset class="step"><legend>Ordered Services</legend></fieldset></td>
						</tr>
						<tr id="serVal1">
							<td colspan="2" width="100%">
								<table id="serVal" style="display:none;">
									<div id="container">
										<div id="demo_jui">
											<table id="episode" class="display" style="display:none;">
												<thead>
													<tr>
														<th>S.No</th>
														<th>Service Group</th>
														<th>Department</th>
														<th>Service</th>
														<th>Payer Plan</th>
														<th>Unit price</th>
														<th>Quantity</th>
														<th>Net Price</th>
													</tr>
												</thead>
												<tbody> </tbody>
											</table>
										</div>
									</div>
								</table>	
							</td>
						</tr>
					</table>
				</form>
			</div>
		</div>	
	</body>