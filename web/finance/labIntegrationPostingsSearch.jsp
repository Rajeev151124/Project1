<%@ page import="java.util.Date"%>
<%@ page import="java.text.SimpleDateFormat"%>
	<head>
	<style>
	.notRequired{
		display:none
	}
	</style>
		<script type="text/javascript">
			$(function() {
				$('#fromDate').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
				});
				$('#toDate').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
				});
			});
			function validateDates() {
				$.validationEngineLanguage.allRules.dateCompare = {
					"regex": "none",
					"alertText": "* To Date cannot be earlier than From Date"
				};
				var from = $("#fromDate").val();
				var to = $("#toDate").val();
				// Remove previous error
				$("#dateError").remove();

				if (from !== "" && to !== "") {
					// Convert from dd/mm/yyyy - yyyy-mm-dd
					var f = from.split("/").reverse().join("-");
					var t = to.split("/").reverse().join("-");

					var fromDate = new Date(f);
					var toDate = new Date(t);

					if (toDate < fromDate) {
						 $("#toDate").validationEngine("showPrompt",
						"* Date Past "+$("#toDate").val(),
						"error",
						"topRight",
						true
					);
					 // Auto hide after ValidationEngine standard duration (3 seconds)
					setTimeout(function () {
						$("#toDate").validationEngine("hide");
					}, 3000);
						return false;
					}else{
						 $("#toDate").validationEngine("hide");
					}
				}
				return true;
			}
			var oTable;
			$(document).ready(function () {
				$("#fromDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
				$("#toDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
				$("#fromDate, #toDate").on("change", function () {
					validateDates();
				});
				grid_refresh1();
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
			<%	if(request.getAttribute("receiptId") != null){
					String id = request.getAttribute("receiptId").toString(); %>

					
			<%	}	%>
			<%	if(request.getAttribute("printStockId") != null){
					String id = request.getAttribute("printStockId").toString(); %>
					printBillOPD('<%=id%>');
			<%	}	%>
			<%	if(request.getAttribute("pdfId") != null){	
					String id = request.getAttribute("pdfId").toString(); %>
					printBillIPD('<%=id%>');
			<%	}	%>			
			});
			
			function printBill(printPatientId){
				wind = window.open("Prints/PaymentWaterMark"+printPatientId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				wind.window.focus();
			}
			function duplicatePrint(recId){
			var wind1="";
			wind1 = window.open("Prints/Payment"+recId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");		
			wind1.window.focus();
			}
			
			function printBillOPD(id){
				wind = window.open("Prints/"+id+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				wind.window.focus();
			}
			
			function printBillIPD(printStockIssueId){
				wind = window.open("Prints/Pharmacy"+printStockIssueId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				wind.window.focus();
			}

			$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#patientID" ).autocomplete({
					minLength: 4,
					source: "ajaxAction.do?dispatch=searchPatientForBillReprint",
					open: function(event, ui) {
					$(this).autocomplete("widget").css({
						"width": 600
					});					
					},
					select: function( event, ui ) {
						$(" #patientID ").val( ui.item.id );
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
					.append( "<a>" + item.id + "-" + item.name + "-" + item.gender+ "-" + item.age+"-" + item.mobile+"</a>" )
					.appendTo( ul );
					
				};	
				
			});
			
			function postLabServicesFun(orderId){
				$.ajax({
					type: "POST",
					url: "labIntegrationPostingsAction.do?dispatch=labServicesReposting&orderId="+orderId,
					dataType:"json",
					success: function(data){
                            if(data.message.length){
								alert(data.message);
							}
					}
				});
			}
			function grid_refresh1() {	
			
				var fromDate=document.getElementById('fromDate').value;
				var toDate=document.getElementById('toDate').value;
				var patId=document.getElementById('patientID').value;
				if(document.getElementById('patientID1').value!=null && document.getElementById('patientID1').value!=''){
				var patId=document.getElementById('patientID1').value;	
				}
				document.getElementById('Find').value="Original";
				var oTable1 = $("#patient1").dataTable();
				oTable1.fnDestroy();
				oTable	=	$("#patient1").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "labIntegrationPostingsAction.do?dispatch=searchBillReprint1&fromDate="+fromDate+"&toDate="+toDate+"&patId="+patId+"",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"aoColumns": [	{  "sName": "Id",
													"bSearchable": true,
													"bSortable": true,
													"bVisible": true },
												{ "sName": "patId" },
												{ "sName": "patName" },
												{ "sName": "EpisodeId" },
												{ "sName": "BillNo" },
												{
													"aTargets": [0],
													"fnCreatedCell" : function(nTd, sData, oData, iRow, iCol){																											
															var b = $('<button type="button" id="dup" name="dup" >View Services</button>');
															b.button();
															b.on('click',function(){
																//alert(oData[3]);
																window.open('labIntegrationServices.jsp?patientId='+oData[3], 'check1', 'width=458,height=444,left=850,top=100,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');
																
															});
															$(nTd).empty();
															$(nTd).prepend(b);
													},
													"bSortable": false
												},
												{
													"aTargets": [0],
													"fnCreatedCell" : function(nTd, sData, oData, iRow, iCol){																											
															var b = $('<button type="button" id="dup" name="dup" >Post Lab Services</button>');
															b.button();
															b.on('click',function(){
																postLabServicesFun(oData[3]);
															});
															$(nTd).empty();
															$(nTd).prepend(b);
													},
													"bSortable": false
												}
												
											  ]
							});			  
			}
			
			function MM_openBrWindow(theURL,winName,features) { 	
				targetWin 			= 	window.open(theURL,winName,features);
				if(targetWin != null ) {
					targetWin.focus();
				}	
			}
			
			function dateFormat(date, format) {
				format = format.replace("DD", (date.getDate() < 10 ? '0' : '') + date.getDate());
				format = format.replace("MM", (date.getMonth() < 9 ? '0' : '') + (date.getMonth() + 1)); 
				format = format.replace("YYYY", date.getFullYear());
				return format;
			}
			
			$(function() {
				$("#search").click(function(e) {
					var formStatus = $('#searchForm').validationEngine('validate');
					if(!formStatus || !validateDates()) {
						 e.preventDefault();   // prevent calling the method
						return false;					
					}
					grid_refresh1();
				});
				$("#search1").click(function() {
					var formStatus = $('#searchForm').validationEngine('validate');
					
				});
			});
			
			$(function(){
			  var myTable = $('#patient').DataTable();
					   function handleSearchInput(event) {
						var searchTerm = $(this).val();
						if (/[!@#$%^&*()_='",]/.test(searchTerm)) {
							$(this).val("");  
							myTable.search('');  
							myTable.draw(); 
							return; 
						}
						myTable.search(searchTerm).draw();
					}
					$('.dataTables_filter input').on('input', handleSearchInput);
			});
			function resetValues(){
				document.getElementById("patientID").value='';
				document.getElementById("patientID").readOnly= false;
				document.getElementById("patientID1").value='';
				document.getElementById("patientID1").readOnly= false;
			}
			
        </script>
    </head>
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Lab Integration Postings</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="labIntegrationPostingsAction.do" method="post">			
					<div id="container">
						<div>
							<table>
								<tr>
									<td>From Date</td>
									<td><input type="text" id="fromDate" readOnly  name="fromDate" class="input_field_medium validate[custom[custdate],past[now]] text-input datepicker"/></td>
									<td>To Date</td>
									<td style="padding-right: 20px;"><input type="text" id="toDate" readOnly  name="toDate" class="input_field_medium validate[required,custom[custdate]] text-input datepicker"/></td>
									
									<td align="center" class="notRequired"><font color=red>(OR)</font></td>
									<td class="notRequired"><label>Patient ID</label></td>
									<td class="notRequired">  
										<input type="text" id="patientID" name="patientID" class="input_field_medium"/>
									</td>
									<td align="center" class="notRequired"><font color=red>(OR)</font></td>
									<td class="notRequired"><label>Patient ID</label></td>
									<td class="notRequired">  
										<input type="text" id="patientID1" name="patientID1" class="input_field_medium"/>
									</td>
									<td align="center" class="notRequired"><font color=red>(Without Autofetch)</font></td>									
									<td style="padding-right: 9px;"><input type="button" id="search" name="search" value="Search"/></td>
									<td class="notRequired"><input type="button" id="patClear" name="patClear" value="Clear" onclick="resetValues()"/></td>
								</tr>
							</table>
						</div>
						
						
						<div id="demo_jui">
							<table id="patient1" class="display" width="100%">
								<thead>
									<tr>
										<th width="10%">Patient Id</th>
										<th width="10%">Patient Name</th>
										<th width="10%">Visit Id</th>
										<th width="10%">Order Id</th>
										<th width="10%">Bill No</th>
										<th width="10%">Services</th>
										<th width="10%">Post</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="patientId" id="patientId"/>
					<input type="hidden" name="episodeId" id="episodeId"/>
					<input type="hidden" name="receiptId" id="receiptId"/>
					<input type="hidden" name="episodeType" id="episodeType"/>
					<input type="hidden" name="billno" id="billno"/>
					<input type="hidden" id="billdate" name="billdate">
					<input type="hidden" name="printStockId" id="printStockId"/>
						<input type="hidden" name='Find' id="Find" />
						<input type="hidden" name='FindDup' id="FindDup" />
				</form>
			</div>
		</div>
    </body>