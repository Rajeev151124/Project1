<%@ page import="java.util.Date"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.BloodBankCrossMatchTbl" scope="page" />
	<head>
		<script type="text/javascript">
		
			/*$(function() {
				$('#fromDate').datepicker({
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true
				});
				$('#toDate').datepicker({
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true
				});
			});*/

		$('#discardWl tbody tr').live('click', function (event) {
			//$('#bloodGrpType').removeClass('validate[required,custom[custdate],past[now]]');
			//$('#componentType').removeClass('validate[required,custom[custdate],future[#bloodGrpType],past[now]]');		
			var aData = oTable3.fnGetData(this); // get datarow
			/*assign a value to display*/
			if (null != aData) {  // null if we clicked on title row
				//document.getElementById("predonorId").value	=	aData[0];
				var url='discardAction.do?dispatch=getComponentDetails&componentId='+aData[0]+'&preDonorId='+aData[2]+'&componentType='+aData[3];
				var targetWin = window.open(url,'123','scrollbars=yes;dialogWidth:800; dialogHeight:550;');
			}
		});
		
		function gridRefresh1() {
					var bloodGrpType=	document.getElementById("bloodGrpType").value;
					var componentId	=	document.getElementById("componentId").value;
					var oTable2 = $("#discardWl").dataTable();
					oTable2.fnDestroy();
					oTable3		=	$("#discardWl").dataTable({
												"bServerSide": true,
												"sAjaxSource": "discardWlAction.do?dispatch=stockAvailableDiscard&bloodGrpType="+bloodGrpType+"&componentId="+componentId,
												"bProcessing": true,
												"sPaginationType": "full_numbers",
												"bJQueryUI": true,
									} );
			}
			$('#search').live('click', function (event) {
			var formStatus = $('#searchForm').validationEngine('validate');
				if(formStatus) {
				gridRefresh1();
				}
				//gridSampleCollected()
			});
			
			//Blood Bank
			$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#componentType" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchServicesForBloodBank",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 600
						});					
						},
					select: function( event, ui ) {
						$(" #componentId ").val( ui.item.matId );
						$(" #componentType ").val( ui.item.matName );
						//document.getElementById("componentType").readOnly=true;
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("componentId").value='';
							document.getElementById("componentType").value='';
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
					.append( "<a>" + item.matId + "-" + item.matName +"</a>" )
					.appendTo( ul );
					
				};	
				
			});
			
			/* Ajax Data grid*/
			//var oTableOpd;
			var oTable3;
			$(document).ready(function () {
				document.getElementById("bloodGrpType").value	=	"";
				document.getElementById("componentId").value	=	"";
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
				gridRefresh1();
			});
			
			function refresh(){
				gridRefresh1();
			}
			function resetServiceValues(){
				document.getElementById("componentId").value='';
				document.getElementById("componentId").readOnly=false;
				document.getElementById("componentType").value='';
				document.getElementById("componentType").readOnly=false;
			}
			
		</script>
	</head>
	<body id="dt_example">
		<div id="content">
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Stock Level Discard WL Search</h3>
				</div>
				<form id="searchForm" name="searchForm" action="discardWlAction" method="post">
					<div id="container">
						<div>
							<table>
								<tr>
									<td style="white-space: nowrap;">Select Blood Group:<span class="mandatory">*</span></td>
									<td>
										<select name="bloodGrpType" id="bloodGrpType" class="input_field_mdropdown validate[required]">
											<option  value="">Select</option>
											<% try{
												Hashtable ht=  (Hashtable)application.getAttribute("bloodGroupList");
												ArrayList listOfIds =(ArrayList)ht.get("Ids");
												Integer id=0;
												String desc="";
												int bloodGroupId=0;
												 if(form.getMasterBloodGroupTbl() != null) {
													bloodGroupId		=	form.getMasterBloodGroupTbl().getBloodGroupId(); 
												}
												for(int i=0;i<listOfIds.size();i++){
													id = Integer.parseInt(listOfIds.get(i).toString());
													desc = ht.get(id).toString();
													if(id==bloodGroupId){ %>
													<option selected="true" value="<%=id%>" > <%=desc%></option>
												<%  	}	else {  %>
													   <option value="<%=id%>" > <%=desc%></option>
												 <%     }	
												 } 
												 }catch(Exception ex){ex.printStackTrace();} %>
										</select>
									</td>
									<td></td>
									<td style="white-space: nowrap;">Component Type:</td>
									<td>
										<td><input type="text" id="componentType" name="componentType"  /></td>
										<td></td>
										<td><input type="hidden" id="componentId" name="componentId"  /></td>
										<td><input type="button" id="componentClear" name="componentClear" value="Clear" onclick="resetServiceValues()"/></td>
									</td><td></td>
									<td></td>
									<td></td>
									<td>
										<td><input type="button" id="search" name="search" value="Search" /></td>
									</td>
									<td align="right" width="53%"><a href="javascript:refresh();" ><b>Refresh</b></a></td>
								</tr>
							</table>
						</div>
						<div id="demo_jui">
							<table width="100%">
								<tbody>
									<tr align="left">
										<td>
											<fieldset class="step">
												<legend>Discard WL</legend>
											</fieldset>
										</td>
									</tr>
								</tbody>
							</table>
							<table id="discardWl" class="display" width="100%">
								<thead>
									<tr>
										<th>Component Id</th>
										<th>Blood Group</th>
										<th>Unit Number</th>
										<th>Component Type</th>
										<th>Exp Date</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="donationId" id="donationId"/>
					<input type="hidden" name="componentId" id="componentId"/>
				</form>
			</div>
		</div>