<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MasterSchemeTbl" %>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Date"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<%@ page import="com.cgsl.neura.bean.MultiModePaymentDetailsTbl" %>
<%@ page import="javax.servlet.http.HttpSession" %>
<%@ page import="java.text.DecimalFormat" %>
<jsp:useBean id="userForm" class="com.cgsl.neura.bean.UserProfilesTbl" scope="page" />
<% TokenProcessor tp		=	TokenProcessor.getInstance();
	Utility util 			= 	Utility.getInstance();
	SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdf1	=	new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdfDateTime	=	new SimpleDateFormat("yyyy-MM-dd HH:mm");
	SimpleDateFormat sdfDateTime1	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
	SimpleDateFormat sdfDateTime2	=	new SimpleDateFormat("yyyy-MM-dd HH:mm");
	SimpleDateFormat sdfDateTime3	=	new SimpleDateFormat("dd-MM-yyyy HH:mm");
	DecimalFormat df     	= 	new DecimalFormat("#0.00");
	Integer loginUserId	= 0;
	HttpSession userSession	=	request.getSession(false);
	if(userSession.getAttribute("LoginDetails") != null) {
		userForm = (UserProfilesTbl)userSession.getAttribute("LoginDetails");
		loginUserId = userForm.getUserId();
	}
	tp.saveToken(request);HttpSession	session1					=	request.getSession(false);
	String userName		=	session1.getAttribute("LoginUser").toString();
	Hashtable storeHt = null;
%>
<%	ArrayList list	=	null;int size=0; 
		if(request.getAttribute("detailsList")!=null){
			list	=	(ArrayList)request.getAttribute("detailsList");
			size	=	list.size();}
	%>
	<head>
		<script type="text/javascript" src="js/validations.js"></script>
		<script type="text/javascript" src="js/ajax.js"></script>
		<script type="text/javascript" src="js/pdfmake.js"></script>
		<script type="text/javascript"src="js/vfs_fonts.js"></script>
		<script type="text/javascript"src="js/generic.js"></script>
		<script src="grid/scripts/jquery.dataTables.min.js"></script>
		<script>
			function test1(visibl) {
				if(visibl=="hide") {
					setElementVisibility(document.getElementById('main'),false,false);	
					setElementVisibility(document.getElementById('sub'),true,true);	
					$("#content_left_panel").css("width","3.5%");   
					$("#content").css("width","97.2%"); 
					$(".copyright").css("padding-left","2.5%");
				}else if(visibl=="show") {
					setElementVisibility(document.getElementById('sub'),false,false);	
					setElementVisibility(document.getElementById('main'),true,true);
					$("#content_left_panel").css("width","15%");
					$("#content").css("width","initial"); 
					$(".copyright").css("padding-left","15px");
				}
			}
			function set(target) {
				document.searchForm.dispatch.value	=	target;	
			}
			$(function() {
				$('#fromDate').datepicker({
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
				});
				$('#toDate').datepicker({
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
				});
			});
			$(function() {
				$( "#materialDesc" ).autocomplete({
					minLength: 2,
					source: "ajaxAction.do?dispatch=getMaterialsByGeneric&generic="+document.getElementById('genericName').value+"&isStockable=yes",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 600
						});					
					},
					select: function( event, ui ) {
						$( "#materialDesc" ).val( ui.item.name);
						$( "#materialId" ).val( ui.item.code);
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("materialDesc").value='';
							document.getElementById("materialId").value='';
							return false;
						}else{
							document.getElementById("materialDesc").readOnly=true;
						}
					}
				}).data( "uiAutocomplete" )._renderItem = function( ul, item ) {
					return $( "<li>" )
					.append( "<a>" + item.name +"</a>" )
					.appendTo( ul );
				};	
			});
			function dynCalendar() {
				$('#validFrom').datepicker({ 
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
				});
				$('#validTo').datepicker({ 
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
				});
			}
			var storePDF='';
			$(document).ready(function () {
				 document.getElementById('episodeIdTxt').style.display	    =	"none";
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});	
					var wind=""; 
					<%	Date fromDate			= null;
						Date toDate				= null;
						String reportCategory	= null;
						String storeIdForDoc = null;
						String visitType  = null;
						if(request.getAttribute("fromDate")!=null && !request.getAttribute("fromDate").equals("")){
							fromDate	=	(Date)request.getAttribute("fromDate");%>
							document.getElementById('fromDate').value='<%=sdf.format(fromDate)%>';
							document.getElementById('frDate').value='<%=sdf.format(fromDate)%>';
					<%	}if(request.getAttribute("toDate")!=null && !request.getAttribute("toDate").equals("")){
							toDate		=	(Date)request.getAttribute("toDate");%>
							document.getElementById('toDate').value='<%=sdf.format(toDate)%>';
							document.getElementById('tDate').value='<%=sdf.format(toDate)%>';
					<%	}if(request.getAttribute("storeIdForDoc")!=null && !request.getAttribute("storeIdForDoc").equals("")){
						storeIdForDoc	=	(String)request.getAttribute("storeIdForDoc");%>
						document.getElementById('storeIdForDoc').value='<%="storeIdForDoc"%>';
				  <%	}if(request.getAttribute("validFrom")!=null && !request.getAttribute("validFrom").equals("")){
							fromDate	=	(Date)request.getAttribute("validFrom");%>
							document.getElementById('validFrom').value='<%=sdf.format(fromDate)%>';
							document.getElementById('frDate').value='<%=sdf.format(fromDate)%>';
					<%	}if(request.getAttribute("validTo")!=null && !request.getAttribute("validTo").equals("")){
							toDate		=	(Date)request.getAttribute("validTo");%>
							document.getElementById('validTo').value='<%=sdf.format(toDate)%>';
							document.getElementById('tDate').value='<%=sdf.format(toDate)%>';
					<%	}if(request.getAttribute("reportCategory")!=null && !request.getAttribute("reportCategory").equals("")){
							reportCategory	=	(String)request.getAttribute("reportCategory");%>
							$("#reportCategory option[value='<%=reportCategory%>']").attr("selected","selected");
							document.getElementById("rprtText").innerHTML=$("#reportCategory option:selected").text().toUpperCase();	
					<%	}	if(reportCategory!=null && reportCategory.equals("opdDispndReport")){%>
							opdDispndReport();
							document.getElementById('opdDispndReportTbl').style.display	=	"table";
					<%  } if(reportCategory!=null && reportCategory.equals("ipdDispndReport")){%>
							ipdDispndReport();
							document.getElementById('ipdDispndReportTbl').style.display	=	"table";
					<%  }if(reportCategory!=null && reportCategory.equals("opdDispndDetailedReport")){%>
							opdDispndDetailedReport();
							document.getElementById('opdDispndDetailedReportTbl').style.display	=	"table";
					<%  }if(reportCategory!=null && reportCategory.equals("ipdDispndDetailedReport")){
							if(request.getAttribute("store")!=null && !request.getAttribute("store").equals("")){
							String storeIdS	=	(String)request.getAttribute("store");%>
							 document.getElementById('store').value='<%=storeIdS%>';
							document.getElementById('store').style.display	=	"none";
							$("#store option[value='<%=storeIdS%>']").attr("selected","selected");
							storePDF = $("#store option:selected").text().toUpperCase(); 
						<%	}%>
							ipdDispndDetailedReport();
							document.getElementById('ipdDispndDetailedReportTbl').style.display	=	"table";
					<%  } if(reportCategory!=null && reportCategory.equals("opdPrescVsDisp")){%>
							opdPrescVsDisp();
							document.getElementById('opdPrescVsDispTbl').style.display	=	"table";
					<%  } if(reportCategory!=null && reportCategory.equals("ipdPrescVsDisp")){%>
							ipdPrescVsDisp();
							document.getElementById('ipdPrescVsDispTbl').style.display	=	"table";
					<%  } if(reportCategory!=null && reportCategory.equals("opdDrugsPending")){%>
							opdDrugsPending();
							document.getElementById('opdDrugsPendingTbl').style.display	=	"table";
					<%  } if(reportCategory!=null && reportCategory.equals("ipdDrugsPending")){%>
							ipdDrugsPending();
							document.getElementById('ipdDrugsPendingTbl').style.display	=	"table";
					<%  } if(reportCategory!=null && reportCategory.equals("opdDiscountSalesReport")){%>
							opdDiscountSalesReport();
							document.getElementById('opdDiscountSalesReportTbl').style.display	=	"table";
					<%  }if(reportCategory!=null && reportCategory.equals("retailDiscountSalesReport")){%>
							retailDiscountSalesReport();
							document.getElementById('retailDiscountSalesReportTbl').style.display	=	"table";
					<%  } if(reportCategory!=null && reportCategory.equals("retailSalesReport")){%>
							retailSalesReport();
							document.getElementById('retailSalesReportTbl').style.display	=	"table";
					<%  }if(reportCategory!=null && reportCategory.equals("retailPrescriptionReport")){%>
							retailPrescriptionReport();
							document.getElementById('retailPrescriptionReportTbl').style.display	=	"table";
					<%  }if(reportCategory!=null && reportCategory.equals("opdRetailReturnsBillReport")){%>
							opdRetailReturnsBillReport();
							document.getElementById('opdRetailReturnsBillReportTbl').style.display	=	"table";
					<%  }if(reportCategory!=null && reportCategory.equals("opdRetailReturnsDrugReport")){%>
							opdRetailReturnsDrugReport();
							document.getElementById('opdRetailReturnsDrugReportTbl').style.display	=	"table";
					<%  }if(reportCategory!=null && reportCategory.equals("ipdRetailReturnsDrugReport")){%>
							ipdRetailReturnsDrugReport();
							document.getElementById('ipdRetailReturnsDrugReportTbl').style.display	=	"table";
					<%  }if(reportCategory!=null && reportCategory.equals("TrendAnalysisReport")){%>
							TrendAnalysisReport();
							document.getElementById('TrendAnalysisReport').style.display	=	"table";
					<%  }if(reportCategory!=null && reportCategory.equals("CrossRefferalReport")){%>
							CrossRefferalReport();
							document.getElementById('CrossRefferalReport').style.display	=	"table";
					<%  } if(reportCategory!=null && reportCategory.equals("ConvertionOPtoIPReport")){%>
							ConvertionOPtoIPReport();
							document.getElementById('ConvertionOPtoIPReport').style.display	=	"table";
					<%  } if(reportCategory!=null && reportCategory.equals("AppointmentSchedulingMasterReport")){%>
							AppointmentSchedulingMasterReport();
							document.getElementById('AppointmentSchedulingMasterReport').style.display	=	"table";
					<%  }if(reportCategory!=null && reportCategory.equals("GRNReport")){
							if(request.getAttribute("grnStoreId")!=null && !request.getAttribute("grnStoreId").equals("")){
								String storeId1	=	(String)request.getAttribute("grnStoreId");%>
								$("#grnStoreId option[value='<%=storeId1%>']").attr("selected","selected");
					<%		}%>
							grnreport();
							category('GRNReport');
							document.getElementById('grnreportTbl').style.display	=	"table";
					<%  }if(reportCategory!=null && reportCategory.equals("GRNReportWithGst")){
							if(request.getAttribute("grnStoreId")!=null && !request.getAttribute("grnStoreId").equals("")){
								String storeId1	=	(String)request.getAttribute("grnStoreId");%>
								$("#grnStoreId option[value='<%=storeId1%>']").attr("selected","selected");
					<%		}%>
							grnreportWithGst();
							category('GRNReportWithGst');
							document.getElementById('grnreportWithGstTbl').style.display	=	"table";
					<%  }if(reportCategory!=null && reportCategory.equals("MaterialExpiryReport")){%>
							category('MaterialExpiryReport');
							materialExpiryReport();
							document.getElementById('materialexpiryreportTbl').style.display	=	"table";
							cancelMandatory();
			    	<%  }if(reportCategory!=null && reportCategory.equals("GrnReturnReport")){%>
							grnReturnReport();
							document.getElementById('grnReturnReportTbl').style.display	=	"table";
					<%  }if(reportCategory!=null && reportCategory.equals("ItemWiseReturnReport")){%>
							itemWiseReturnReport();
							document.getElementById('itemWiseReturnReportTbl').style.display	=	"table";
					<%  }if(reportCategory!=null && reportCategory.equals("GeneralOrderSalesReport")){
							if(request.getAttribute("Storeide")!=null && !request.getAttribute("Storeide").equals("")){
								String storeId1	=	(String)request.getAttribute("Storeide");%>
								$("#store option[value='<%=storeId1%>']").attr("selected","selected");
						<%	}%>
							GeneralOrderSalesReport();
							category('GeneralOrderSalesReport');
							document.getElementById('generalOrderSalesReportTbl').style.display	=	"table";
					<%  } if(reportCategory!=null && reportCategory.equals("GRNSummaryReport")){%>
							grnSummaryReport();
							document.getElementById('grnSummaryReportTbl').style.display	=	"table";
					<%  } if(reportCategory!=null && reportCategory.equals("ProductInwardOutwardReport")){
							if(request.getAttribute("storeId")!=null && !request.getAttribute("storeId").equals("")){
								String storeId1	=	(String)request.getAttribute("storeId");%>
								$("#grnStoreId option[value='<%=storeId1%>']").attr("selected","selected");
						<%	}%>
							productInOutwardReport();
							category('ProductInwardOutwardReport');
							document.getElementById('productInwardOutwardReportTbl').style.display	=	"table";
				<% 		 }  if(reportCategory!=null && reportCategory.equals("ItemWiseGoodsIssueReport")){
								if(request.getAttribute("storeId")!=null && !request.getAttribute("storeId").equals("")){
									String storeId1	=	(String)request.getAttribute("storeId");%>
									$("#storeId option[value='<%=storeId1%>']").attr("selected","selected");
					<%			}%>
								ItemWiseGoodsIssueReport();
								category('ItemWiseGoodsIssueReport');
								document.getElementById('itemWiseGoodsIssueReportTbl').style.display	=	"table";
					<%  	}if(reportCategory!=null && reportCategory.equals("NonMovableStockReport")){
								if(request.getAttribute("grnStoreId")!=null && !request.getAttribute("grnStoreId").equals("")){
									String storeId1	=	(String)request.getAttribute("grnStoreId");%>
									$("#grnStoreId option[value='<%=storeId1%>']").attr("selected","selected");
					<%		}if(request.getAttribute("nDays")!=null && !request.getAttribute("nDays").equals("")){
								int noofDays	=	(Integer)request.getAttribute("nDays");%>
								document.getElementById('nDays').value='<%=noofDays%>';
								document.getElementById('noofDaysLbl').value='<%=noofDays%>';
						<%	}%>
							NonMovableStockReport();
							category('NonMovableStockReport');
							document.getElementById('noofDaysLbl').style.display="table-cell";
							document.getElementById('noofDaysTxt').style.display="table-cell";
							$('#fromDateLbl').hide();$('#toDateLbl').hide();$('#fromDateTxt').hide();$('#toDateTxt').hide();
							document.getElementById('NonMovableStockReportTbl').style.display	=	"table";
					<%  }
						if(reportCategory!=null && reportCategory.equals("StockLedgerReport")){
							if(request.getAttribute("materialService")!=null && !request.getAttribute("materialService").equals("")){%>
								document.getElementById('materialDesc').value='<%=request.getAttribute("materialService").toString()%>'
						<%	}if(request.getAttribute("materialServiceId")!=null && !request.getAttribute("materialServiceId").equals("")){%>
								document.getElementById('materialId').value='<%=request.getAttribute("materialServiceId").toString()%>'
						<%	}if(request.getAttribute("storeId")!=null && !request.getAttribute("storeId").equals("")){
								String storeId1	=	(String)request.getAttribute("storeId");%>
								$("#storeId option[value='<%=storeId1%>']").attr("selected","selected");
						<%	}%>
							category('StockLedgerReport');
							stockLedgerReportFun();
							document.getElementById('stockLedgerReportTbl').style.display	=	"table";
					<%	}
					    if(reportCategory!=null && reportCategory.equals("FastMovableItemReport")){
							if(request.getAttribute("qty")!=null && !request.getAttribute("qty").equals("")){%>
								document.getElementById('quantity').value='<%=request.getAttribute("qty").toString()%>'
						<%	}if(request.getAttribute("storeIdForFastMovable")!=null && !request.getAttribute("storeIdForFastMovable").equals("")){
								Integer storeId1	=	(Integer)request.getAttribute("storeIdForFastMovable");%>
								$("#storeIdForFastMovable option[value='<%=storeId1%>']").attr("selected","selected");
						<%	}%>
							category('FastMovableItemReport');
							FastMovableItemReportFun();
							document.getElementById('fastMovableReportTbl').style.display	=	"table";
				<%		}if(reportCategory!=null && reportCategory.equals("PharmacySaleReport")){
							if(request.getAttribute("storeId")!=null && !request.getAttribute("storeId").equals("")){
								String storeId1	=	(String)request.getAttribute("storeId");%>
								$("#grnStoreId option[value='<%=storeId1%>']").attr("selected","selected");
			         <%		}%>
							PharmacySaleReport();
							category('PharmacySaleReport');
							document.getElementById('pharmacySaleReportTbl').style.display	=	"table";
				<%		}
						if(reportCategory!=null && reportCategory.equals("GSTPharmacySummaryReport")){
							if(request.getAttribute("materialService")!=null && !request.getAttribute("materialService").equals("")){%>
								document.getElementById('materialDesc').value='<%=request.getAttribute("materialService").toString()%>'
				<%			}if(request.getAttribute("materialServiceId")!=null && !request.getAttribute("materialServiceId").equals("")){%>
								document.getElementById('materialId').value='<%=request.getAttribute("materialServiceId").toString()%>'
				<%			}if(request.getAttribute("storeId")!=null && !request.getAttribute("storeId").equals("")){
								String storeId1	=	(String)request.getAttribute("storeId");%>
								$("#storeId option[value='<%=storeId1%>']").attr("selected","selected");
				<%			}%>
							category('GSTPharmacySummaryReport');
							GSTPharmacySummaryReportFun();
							document.getElementById('GSTPharmacySummaryReportTbl').style.display	=	"table";
					<%	}if(reportCategory!=null && reportCategory.equals("TotalPharmacyissueitemforIpd")){
							if(request.getAttribute("epdId")!=null && !request.getAttribute("epdId").equals("")){
								String epdid	=	(String)request.getAttribute("epdId");%>									
								$("#episodeId").val('<%=epdid%>');
				         <%	}if(request.getAttribute("patientName")!=null && !request.getAttribute("patientName").equals("")){
								String pName	=	(String)request.getAttribute("patientName");%>
								$("#patientName").val('<%=pName%>');
					     <%}%>
					        category('TotalPharmacyissueitemforIpd');
							TotalPharmacyissueitemforIpdReport();
							document.getElementById('TotalPharmacyissueitemforIpdReportTbl').style.display	=	"table";
					<%	}else{%>	
							document.getElementById('episodeIdTxt').style.display	=	"none";
					<%	}if(reportCategory!=null && reportCategory.equals("IPPharmacyBillingReport")){%>
						IPPharmacyBillingReport();
						document.getElementById('IPPharmacyBillingReport').style.display	=	"table";
				<%  }if(reportCategory!=null && reportCategory.equals("DoctorWiseSummaryReport")){
							if(request.getAttribute("storeIdForDoc")!=null && !request.getAttribute("storeIdForDoc").equals("")){
								String storeId1	=	(String)request.getAttribute("storeIdForDoc");%>
								$("#storeIdForDoc option[value='<%=storeId1%>']").attr("selected","selected");
				<%	}
		                if(request.getAttribute("visitType")!=null && !request.getAttribute("visitType").equals("")){
		                	visitType	    =	(String)request.getAttribute("visitType");%>
			                document.getElementById('visitType').value='<%=visitType%>';				
				<%	}%>
						category('DoctorWiseSummaryReport');
						DoctorWiseSummaryReport();
						document.getElementById('DoctorWiseSummaryReportTbl').style.display 	=	"table";
				<%} if(reportCategory!=null && reportCategory.equals("GRNDisapprovalItemsReport")){
					if(request.getAttribute("storeIdForGrnDis")!=null && !request.getAttribute("storeIdForGrnDis").equals("")){
						String storeId1	=	(String)request.getAttribute("storeIdForGrnDis");%>
						$("#storeIdForGrnDis option[value='<%=storeId1%>']").attr("selected","selected");
		<%	}%>
				category('GRNDisapprovalItemsReport');
				GRNDisapprovalItemsReport();
				document.getElementById('GRNDisapprovalItemsReportTbl').style.display 	=	"table";
		<%  } if(reportCategory!=null && reportCategory.equals("IPPharmacyCancellationReport")){%>
							IPPharmacyCancellationReportFun();
							document.getElementById('ipPharmacyCancellationTbl').style.display	=	"table";
				<%	}if(reportCategory!=null && reportCategory.equals("PharmacySaleReportWithGST")){%>
							pharmacySaleReportWithGSTFun();
							document.getElementById('pharmacySaleReportWithGstTbl').style.display	=	"table";
				<%	}if(reportCategory!=null && reportCategory.equals("IndentWiseSummaryReport")){
						if(request.getAttribute("storeIdForIndent")!=null && !request.getAttribute("storeIdForIndent").equals("")){
							String storeId1	=	(String)request.getAttribute("storeIdForIndent");%>
							$("#storeIdForIndent option[value='<%=storeId1%>']").attr("selected","selected");
					<%	}%>
							category('IndentWiseSummaryReport');
							IndentWiseSummaryReport();
							document.getElementById('IndentWiseSummaryReportTbl').style.display	=	"table";
		         <% }%>					
			});	
		 function stockLedgerReportFun(){
				str = 'Stock Ledger Report';
				$("#pdf").live('click',function()
				{
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#stockLedgerReportTbl','<%=userName%>');
				});
					$("#stockLedgerReportTbl").dataTable( {
						"oTableTools": {
							"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
							"aButtons": [
												{
													"sExtends": "xls",
													"sTitle": str+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
													"bShowAll": false
												}
											]
										},
						"sDom": 'W T<"clear">lfrtip',
						"bJQueryUI": true,
						"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
						"sPaginationType": "full_numbers",
						"aoColumns": [	{ "sName": "sNo" },
										{ "sName": "date" },
						              	{ "sName": "trn_no" },
						              	{ "sName": "tran_type" },
						              	{ "sName": "Particulars" },
						              	{ "sName": "In_Qty" },
						              	{ "sName": "Out_Qty" },
						              	{ "sName": "On_Hand_Stock" }
						            ]
					});
			 }
			 <%--   grn return report --%>	 
				function grnReturnReport(){
					str = 'Grn Return Report';
						$("#pdf").live('click',function()
					{
						generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#grnReturnReportTbl','<%=userName%>');
					});
						$("#grnReturnReportTbl").dataTable( {
							"oTableTools": {
								"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
								"aButtons": [
													{
														"sExtends": "xls",
														"sTitle": str+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
														"bShowAll": false
													}
												]
											},
							"sDom": 'W T<"clear">lfrtip',
							"bJQueryUI": true,
							"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
							"sPaginationType": "full_numbers",
							"aoColumns": [	{ "sName": "Id" },
											{ "sName": "po_id" },
											{ "sName": "grn_id" },
											{ "sName": "store_name" },
											{ "sName": "vendor_name" },
											{ "sName": "material_service_sp_id"},
											{ "sName": "material_service_name" },
											{ "sName": "return_amount" },
											{ "sName": "reason_for_return" },
											{ "sName": "generated_by" },
											{ "sName": "generated_time" }
										 ],
										 "fnFooterCallback" : function(nRow, aaData, iStart,iEnd, aiDisplay) {
												var row = aiDisplay.toString().split(",");
												var totalAmount = 0;
												if (row.length >= 1 && aiDisplay.toString() != "") {
													for ( var i = 0; i < row.length; i++) {
														totalAmount += aaData[row[i]][7] * 1;
													}
													document.getElementById("tottAmount").innerHTML = totalAmount.toFixed(2);
												}
											} 
						});
					}
			var str = '';
			function IPPharmacyCancellationReportFun(){
				str = 'IP Pharmacy Cancellation Report';
				$("#pdf").live('click',function()
				{	generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#ipPharmacyCancellationTbl','<%=userName%>');
				});
				$("#ipPharmacyCancellationTbl").dataTable( {
					"oTableTools": {
						"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
						"aButtons": [
											{
												"sExtends": "xls",
												"sTitle": str+'  From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,
												"bShowAll": false
											}
										]
									},
					"sDom": 'W T<"clear">lfrtip',
					"bJQueryUI": true,
					"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
					"sPaginationType": "full_numbers",
					"aoColumns": [	{ "sName": "SNo" },
									{ "sName": "patient_id" },
					                { "sName": "patient_name" },
									{ "sName": "episode_id" },
									{ "sName": "admiting Doctor" },
									{ "sName": "material_name" },
									{ "sName": "qty" },
									{ "sName": "genBy" },
									{ "sName": "genDate" },
									{ "sName": "cancelled_by" },
									{ "sName": "cancelled_date" }
								 ]
				});
			}
			function DoctorWiseSummaryReport(){
				str = 'Doctor Wise Summary Report';
				$("#pdf").live('click',function()
				{
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#DoctorWiseSummaryReportTbl','<%=userName%>');
				});
					$("#DoctorWiseSummaryReportTbl").dataTable( {
						"oTableTools": {
							"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
							"aButtons": [
												{
													"sExtends": "xls",
													"sTitle": str+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
													"bShowAll": false
												}
											]
										},
						"sDom": 'W <"clear">lfrtip',
						"bJQueryUI": true,
						"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
						"sPaginationType": "full_numbers",
						"aoColumns": [	
							                { "sName": "Doctor" },
											{ "sName": "Amount" }
											
						            ],
									"fnFooterCallback": function ( nRow, aaData, iStart, iEnd, aiDisplay ) {
							var row	=	aiDisplay.toString().split(",");
							var totalAmount = 0;
							if(row.length>=1 && aiDisplay.toString()!=""){
								for ( var i=0 ; i<row.length; i++ )
								{	
									totalAmount += aaData[row[i]][1]*1;
								}
								document.getElementById("totalAmou").innerHTML=totalAmount.toFixed(2);
							}else{
								document.getElementById("totalAmou").innerHTML=0;
							}	
						  }	
					});
			}
			function GRNDisapprovalItemsReport(){
				str = 'GRN Disapproval Items Report';
				$("#pdf").live('click',function()
				{
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#GRNDisapprovalItemsReportTbl','<%=userName%>');
				});
					$("#GRNDisapprovalItemsReportTbl").dataTable( {
						"oTableTools": {
							"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
							"aButtons": [
												{
													"sExtends": "xls",
													"sTitle": str+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
													"bShowAll": false
												}
											]
										},
						"sDom": 'W <"clear">lfrtip',
						"bJQueryUI": true,
						"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
						"sPaginationType": "full_numbers",
						"aoColumns": [	
							                { "sName": "GRN Id" },
											{ "sName": "GRN Date" },
											{ "sName": "Invoice No" },
											{ "sName": "Vendor" },
											{ "sName": "Material Group" },
											{ "sName": "Drug Id" },
											{ "sName": "Drug Name" },
											{ "sName": "Batch No" },
											{ "sName": "Tot Qty" },
											{ "sName": "Costing Price" },
											{ "sName": "Amt Without GST" },
											{ "sName": "Disc Amt"},
											{ "sName": "Tot Amt"},
											{ "sName": "MRP"},
											{ "sName": "Expiry Date" },
											{ "sName": "Generated By"},
											{ "sName": "Store"},
											{ "sName": "Location"}
						            ],
							"fnFooterCallback" : function(nRow, aaData, iStart,iEnd, aiDisplay) {
								var row = aiDisplay.toString().split(",");
								var qtyReceived = 0;
								var amount = 0;
								var grossAmount = 0;
								var discountAmt = 0;
								var netAmt = 0;
								var mrp = 0;
								if (row.length >= 1 && aiDisplay.toString() != "") {
									for ( var i = 0; i < row.length; i++) {
										qtyReceived += aaData[row[i]][9] * 1;
										amount += aaData[row[i]][10] * 1;
										grossAmount += aaData[row[i]][11] * 1;
										discountAmt += aaData[row[i]][12] * 1;
										netAmt += aaData[row[i]][13] * 1;
										mrp += aaData[row[i]][14] * 1;
									}
									document.getElementById("qtyReceived").innerHTML = qtyReceived;
									document.getElementById("amount").innerHTML = amount.toFixed(2);
									document.getElementById("grossAmount").innerHTML = grossAmount.toFixed(2);
									document.getElementById("discountAmt").innerHTML = discountAmt.toFixed(2);
									document.getElementById("netAmt").innerHTML = netAmt.toFixed(2);
									document.getElementById("mrp").innerHTML = mrp.toFixed(2);
								}else{
									document.getElementById("qtyReceived").innerHTML = 0;
									document.getElementById("amount").innerHTML = 0;
									document.getElementById("grossAmount").innerHTML = 0;
									document.getElementById("discountAmt").innerHTML = 0;
									document.getElementById("netAmt").innerHTML = 0;
									document.getElementById("mrp").innerHTML = 0;
								}
							}
					});
			}
			function materialExpiryReport(){
				str = 'Near Expiry Report';
				$("#pdf").live('click',function()
				{
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#materialexpiryreportTbl','<%=userName%>');
				});
					$("#materialexpiryreportTbl").dataTable( {
						"oTableTools": {
							"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
							"aButtons": [
												{
													"sExtends": "xls",
													"sTitle": str.toUpperCase()
													+ "  On Date  "
							                        + document.getElementById('frDate').value,
													"bShowAll": false
												}
											]
										},
						"sDom": 'W T<"clear">lfrtip',
						"bJQueryUI": true,
						"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
						"sPaginationType": "full_numbers",
						"aoColumns": [	{ "sName": "material id" },
						                { "sName": "material id" },
										{ "sName": "material id" },
						              	{ "sName": "material name" },
						              	{ "sName": "quantity" },
						              	{ "sName": "mrp" },
						              	{ "sName": "store" },
						              	{ "sName": "location" },
						              	{ "sName": "batchno" },
						              	{ "sName": "production date" },
										{ "sName": "expiry date" },
										{ "sName": "generated by"},
										{ "sName": "generated time" },
									]
					});
			 }
			 function stockLedgerReportFun(){
				str = 'Stock Ledger Report';
				$("#pdf").live('click',function()
				{
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#stockLedgerReportTbl','<%=userName%>');
				});
					$("#stockLedgerReportTbl").dataTable( {
						"oTableTools": {
							"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
							"aButtons": [
												{
													"sExtends": "xls",
													"sTitle": str+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
													"bShowAll": false
												}
											]
										},
						"sDom": 'W T<"clear">lfrtip',
						"bJQueryUI": true,
						"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
						"sPaginationType": "full_numbers",
						"aoColumns": [	{ "sName": "sNo" },
										{ "sName": "date" },
						              	{ "sName": "trn_no" },
						              	{ "sName": "tran_type" },
						              	{ "sName": "Particulars" },
						              	{ "sName": "In_Qty" },
						              	{ "sName": "Out_Qty" },
						              	{ "sName": "On_Hand_Stock" }
						            ]
					});
			 }
			 <%--   grn return report --%>	 
				function grnReturnReport(){
					str = 'Grn Return Report';
						$("#pdf").live('click',function()
					{
						generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#grnReturnReportTbl','<%=userName%>');
					});
						$("#grnReturnReportTbl").dataTable( {
							"oTableTools": {
								"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
								"aButtons": [
													{
														"sExtends": "xls",
														"sTitle": str+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
														"bShowAll": false
													}
												]
											},
							"sDom": 'W T<"clear">lfrtip',
							"bJQueryUI": true,
							"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
							"sPaginationType": "full_numbers",
							"aoColumns": [	{ "sName": "Id" },
											{ "sName": "po_id" },
											{ "sName": "grn_id" },
											{ "sName": "store_name" },
											{ "sName": "vendor_name" },
											{ "sName": "material_service_sp_id"},
											{ "sName": "material_service_name" },
											{ "sName": "return_amount" },
											{ "sName": "reason_for_return" },
											{ "sName": "generated_by" },
											{ "sName": "generated_time" }
										 ],
										 "fnFooterCallback" : function(nRow, aaData, iStart,iEnd, aiDisplay) {
												var row = aiDisplay.toString().split(",");
												var totalAmount = 0;
												if (row.length >= 1 && aiDisplay.toString() != "") {
													for ( var i = 0; i < row.length; i++) {
														totalAmount += aaData[row[i]][7] * 1;
													}
													document.getElementById("tottAmount").innerHTML = totalAmount.toFixed(2);
												}
											} 
						});
					}
		<%-- End of Grn Report	 --%>
		          function excel(){
					 alert("231");
				$j('#generalOrderSalesReportTbl').table2excel({
					include: ".noExl",
					name: "Excel Document Name",
					filename: "generalOrderSalesReport"
							+ "  From Date  "
							+ document.getElementById('fromDate').value
							+ "  To Date  "
							+ document.getElementById('toDate').value+ ".xls",
					fileext: ".xls",
					exclude_img: true,
					exclude_links: true,
					exclude_inputs: true
					
				});
				  }
	function category(value){
		if(value=="MaterialExpiryReport"){
			cancelMandatory();
			document.getElementById('fromDateLbl').style.display	=	"none";
			document.getElementById('fromDateTxt').style.display		=	"none";
			document.getElementById('toDateLbl').style.display	=	"none";
			document.getElementById('toDateTxt').style.display		=	"none";
			document.getElementById('store').style.display	    =	"none";
			document.getElementById('stockLedgerRow').style.display	=	"none";
			document.getElementById('grnStoreId').style.display	    =	"none";
			document.getElementById('noofDaysLbl').style.display	=	"none";
			document.getElementById('noofDaysTxt').style.display	=	"none";
			document.getElementById('fastMovableRow').style.display	=	"none";
			document.getElementById('episodeIdTxt').style.display	=	"none";
			document.getElementById('vdFrom').style.display	    =	"table-cell";
			document.getElementById('vFrom').style.display		=	"table-cell";
			document.getElementById('vdTo').style.display	    =	"table-cell";
			document.getElementById('vTo').style.display		=	"table-cell";
			document.getElementById('directExcel').style.display=	"table-cell";
			dynCalendar();}else if(value=="TotalPharmacyissueitemforIpd"){					
			document.getElementById('fromDateLbl').style.display	    =	"none";
			document.getElementById('fromDateTxt').style.display	    =	"none";
			document.getElementById('toDateLbl').style.display	        =	"none";
			document.getElementById('toDateTxt').style.display	        =	"none";					
			document.getElementById('episodeIdTxt').style.display	    =	"block";
			document.getElementById('vdFrom').style.display	    =	"none";
			document.getElementById('vFrom').style.display		=	"none";
			document.getElementById('vdTo').style.display	    =	"none";
			document.getElementById('vTo').style.display		=	"none";	}else if(value=="StockLedgerReport"){
			document.getElementById('stockLedgerRow').style.display	=	"table-row";
			document.getElementById('store').style.display	    =	"none";
			document.getElementById('grnStoreId').style.display	    =	"none";
			document.getElementById('noofDaysLbl').style.display	=	"none";
			document.getElementById('noofDaysTxt').style.display	=	"none";
			document.getElementById('fastMovableRow').style.display	=	"none";
			document.getElementById('GSTPharmacySummaryRow').style.display	=	"none";
			document.getElementById('episodeIdTxt').style.display	=	"none";
			$('#matname').append("<span class='mandatory'>*</span>");
			$('#materialDesc').addClass("validate[required]");
			$('#materialId').addClass("validate[required]");
			document.getElementById('vdFrom').style.display	    =	"none";
			document.getElementById('vFrom').style.display		=	"none";
			document.getElementById('vdTo').style.display	    =	"none";
			document.getElementById('vTo').style.display		=	"none";
			document.getElementById('fromDateLbl').style.display	    =	"table-cell";
			document.getElementById('fromDateTxt').style.display	    =	"table-cell";
			document.getElementById('toDateLbl').style.display	        =	"table-cell";
			document.getElementById('toDateTxt').style.display	        =	"table-cell";	
		}else if(value=="GRNReport"|| value=="GRNReportWithGst"){
			document.getElementById('grnStoreId').style.display	    =	"table-row";
			document.getElementById('store').style.display	    =	"none";
			document.getElementById('stockLedgerRow').style.display	=	"none";
			document.getElementById('noofDaysLbl').style.display	=	"none";
			document.getElementById('noofDaysTxt').style.display	=	"none";
			document.getElementById('fastMovableRow').style.display	=	"none";
			document.getElementById('directExcel').style.display=	"table-cell";
			document.getElementById('GSTPharmacySummaryRow').style.display	=	"none";
			document.getElementById('episodeIdTxt').style.display	=	"none";
			$('#fromDate').datepicker('option', 'minDate', '18/03/2016');
			document.getElementById('vdFrom').style.display	    =	"none";
			document.getElementById('vFrom').style.display		=	"none";
			document.getElementById('vdTo').style.display	    =	"none";
			document.getElementById('vTo').style.display		=	"none";
			document.getElementById('fromDateLbl').style.display	    =	"table-cell";
			document.getElementById('fromDateTxt').style.display	    =	"table-cell";
			document.getElementById('toDateLbl').style.display	        =	"table-cell";
			document.getElementById('toDateTxt').style.display	        =	"table-cell";
		}else if(value=="ProductInwardOutwardReport"){
			document.getElementById('grnStoreId').style.display	    =	"table-row";
			document.getElementById('store').style.display	    =	"none";
			document.getElementById('stockLedgerRow').style.display	=	"none";
			document.getElementById('noofDaysLbl').style.display	=	"none";
			document.getElementById('noofDaysTxt').style.display	=	"none";
			document.getElementById('fastMovableRow').style.display	=	"none";
			document.getElementById('GSTPharmacySummaryRow').style.display	=	"none";
			document.getElementById('episodeIdTxt').style.display	=	"none";
			document.getElementById('directExcel').style.display=	"table-cell";
			$('#fromDate').datepicker('option', 'minDate', '18/03/2016');
			document.getElementById('vdFrom').style.display	    =	"none";
			document.getElementById('vFrom').style.display		=	"none";
			document.getElementById('vdTo').style.display	    =	"none";
			document.getElementById('vTo').style.display		=	"none";
			document.getElementById('fromDateLbl').style.display	    =	"table-cell";
			document.getElementById('fromDateTxt').style.display	    =	"table-cell";
			document.getElementById('toDateLbl').style.display	        =	"table-cell";
			document.getElementById('toDateTxt').style.display	        =	"table-cell";	
		}else if(value=="ItemWiseGoodsIssueReport"){
			document.getElementById('grnStoreId').style.display	    =	"none";
			document.getElementById('stockLedgerRow').style.display	=	"table-row";
			document.getElementById('store').style.display	    	=	"none";
			document.getElementById('noofDaysLbl').style.display	=	"none";
			document.getElementById('noofDaysTxt').style.display	=	"none";
			document.getElementById('fastMovableRow').style.display	=	"none";
			document.getElementById('episodeIdTxt').style.display	=	"none";
			document.getElementById('directExcel').style.display=	"table-cell";
			document.getElementById('GSTPharmacySummaryRow').style.display	=	"none";
			$('#fromDate').datepicker('option', 'minDate', '18/03/2016');
			document.getElementById('fromDateLbl').style.display	    =	"table-cell";
			document.getElementById('fromDateTxt').style.display	    =	"table-cell";
			document.getElementById('toDateLbl').style.display	        =	"table-cell";
			document.getElementById('toDateTxt').style.display	        =	"table-cell";
			document.getElementById('vdFrom').style.display	    =	"none";
			document.getElementById('vFrom').style.display		=	"none";
			document.getElementById('vdTo').style.display	    =	"none";
			document.getElementById('vTo').style.display		=	"none";
		}else if(value=="NonMovableStockReport"){
			document.getElementById('grnStoreId').style.display	    =	"table-row";
			document.getElementById('noofDaysLbl').style.display	    =	"table-row";
			document.getElementById('noofDaysTxt').style.display	    =	"table-row";
			document.getElementById('store').style.display	    =	"none";
			document.getElementById('stockLedgerRow').style.display	=	"none";
			document.getElementById('fastMovableRow').style.display	=	"none";
			document.getElementById('episodeIdTxt').style.display	=	"none";
			document.getElementById('directExcel').style.display=	"table-cell";
			document.getElementById('GSTPharmacySummaryRow').style.display	=	"none";
			document.getElementById('vdFrom').style.display	    =	"none";
			document.getElementById('vFrom').style.display		=	"none";
			document.getElementById('vdTo').style.display	    =	"none";
			document.getElementById('vTo').style.display		=	"none";
			document.getElementById('fromDateLbl').style.display	    =	"table-cell";
			document.getElementById('fromDateTxt').style.display	    =	"table-cell";
			document.getElementById('toDateLbl').style.display	        =	"table-cell";
			document.getElementById('toDateTxt').style.display	        =	"table-cell";	
			//$('#fromDate').datepicker('option', 'minDate', '18/03/2016');
		}else if(value=="GeneralOrderSalesReport"){
			document.getElementById('store').style.display	    =	"table-row";
			document.getElementById('grnStoreId').style.display	    =	"none";
			document.getElementById('stockLedgerRow').style.display	=	"none";
			document.getElementById('noofDaysLbl').style.display	=	"none";
			document.getElementById('noofDaysTxt').style.display	=	"none";
			document.getElementById('fastMovableRow').style.display	=	"none";
			document.getElementById('episodeIdTxt').style.display	=	"none";
			document.getElementById('directExcel').style.display=	"table-cell";
			document.getElementById('GSTPharmacySummaryRow').style.display	=	"none";
			document.getElementById('vdFrom').style.display	    =	"none";
			document.getElementById('vFrom').style.display		=	"none";
			document.getElementById('vdTo').style.display	    =	"none";
			document.getElementById('vTo').style.display		=	"none";
			document.getElementById('fromDateLbl').style.display	    =	"table-cell";
			document.getElementById('fromDateTxt').style.display	    =	"table-cell";
			document.getElementById('toDateLbl').style.display	        =	"table-cell";
			document.getElementById('toDateTxt').style.display	        =	"table-cell";
		}else if(value=="FastMovableItemReport"){
			document.getElementById('fastMovableRow').style.display	=	"table-row";
			document.getElementById('stockLedgerRow').style.display	=	"none";
			document.getElementById('store').style.display	    	=	"none";
			document.getElementById('grnStoreId').style.display	    =	"none";
			document.getElementById('noofDaysLbl').style.display	=	"none";
			document.getElementById('noofDaysTxt').style.display	=	"none";
			document.getElementById('episodeIdTxt').style.display	=	"none";
			document.getElementById('directExcel').style.display=	"table-cell";
			document.getElementById('GSTPharmacySummaryRow').style.display	=	"none";
			document.getElementById('vdFrom').style.display	    =	"none";
			document.getElementById('vFrom').style.display		=	"none";
			document.getElementById('vdTo').style.display	    =	"none";
			document.getElementById('vTo').style.display		=	"none";
			document.getElementById('fromDateLbl').style.display	    =	"table-cell";
			document.getElementById('fromDateTxt').style.display	    =	"table-cell";
			document.getElementById('toDateLbl').style.display	        =	"table-cell";
			document.getElementById('toDateTxt').style.display	        =	"table-cell";	
		}else if(value=="PharmacySaleReport"){
			document.getElementById('stockLedgerRow').style.display	=	"table-row";
			$('.stockLedgercolumn span').remove();
			$('#storeId').removeClass("validate[required]");
			$('#storeId').addClass("validate[optional]");
			document.getElementById('store').style.display	    	=	"none";
			document.getElementById('grnStoreId').style.display	    =	"none";
			document.getElementById('noofDaysLbl').style.display	=	"none";
			document.getElementById('noofDaysTxt').style.display	=	"none";
			document.getElementById('fastMovableRow').style.display	=	"none";
			document.getElementById('episodeIdTxt').style.display	=	"none";
			document.getElementById('directExcel').style.display=	"table-cell";
			document.getElementById('GSTPharmacySummaryRow').style.display	=	"none";
			document.getElementById('vdFrom').style.display	    =	"none";
			document.getElementById('vFrom').style.display		=	"none";
			document.getElementById('vdTo').style.display	    =	"none";
			document.getElementById('fromDateLbl').style.display	    =	"table-cell";
			document.getElementById('fromDateTxt').style.display	    =	"table-cell";
			document.getElementById('toDateLbl').style.display	        =	"table-cell";
			document.getElementById('toDateTxt').style.display	        =	"table-cell";	
			document.getElementById('vTo').style.display		=	"none";
		}else if(value=="GSTPharmacySummaryReport"){
			document.getElementById('GSTPharmacySummaryRow').style.display	=	"table-row";
			document.getElementById('directExcel').style.display=	"table-cell";
			document.getElementById('stockLedgerRow').style.display	=	"none";
			document.getElementById('grnStoreId').style.display	    =	"none";
			document.getElementById('fastMovableRow').style.display	=	"none";
			document.getElementById('noofDaysLbl').style.display	=	"none";
			document.getElementById('noofDaysTxt').style.display	=	"none";
			document.getElementById('vdFrom').style.display	    =	"none";
			document.getElementById('vFrom').style.display		=	"none";
			document.getElementById('vdTo').style.display	    =	"none";
			document.getElementById('fromDateLbl').style.display	    =	"table-cell";
			document.getElementById('fromDateTxt').style.display	    =	"table-cell";
			document.getElementById('toDateLbl').style.display	        =	"table-cell";
			document.getElementById('toDateTxt').style.display	        =	"table-cell";	
			document.getElementById('vTo').style.display		=	"none";
		}else if(value=="retailSalesReport"){
			document.getElementById('directExcel').style.display	=	"table-cell";
			document.getElementById('GSTPharmacySummaryRow').style.display	=	"none";
			document.getElementById('episodeIdTxt').style.display	=	"none";
			document.getElementById('vdFrom').style.display	    =	"none";
			document.getElementById('vFrom').style.display		=	"none";
			document.getElementById('vdTo').style.display	    =	"none";
			document.getElementById('vTo').style.display		=	"none";
			document.getElementById('fromDateLbl').style.display	    =	"table-cell";
			document.getElementById('fromDateTxt').style.display	    =	"table-cell";
			document.getElementById('toDateLbl').style.display	        =	"table-cell";
			document.getElementById('toDateTxt').style.display	        =	"table-cell";	
		}else if(value=="ipdDispndDetailedReport"){
			document.getElementById('store').style.display	    =	"none";
			document.getElementById('grnStoreId').style.display	    =	"none";
			document.getElementById('directExcel').style.display	=	"table-cell";
			document.getElementById('GSTPharmacySummaryRow').style.display	=	"none";
			document.getElementById('episodeIdTxt').style.display	=	"none";
			document.getElementById('vdFrom').style.display	    =	"none";
			document.getElementById('vFrom').style.display		=	"none";
			document.getElementById('vdTo').style.display	    =	"none";
			document.getElementById('vTo').style.display		=	"none";
			document.getElementById('fromDateLbl').style.display	    =	"table-cell";
			document.getElementById('fromDateTxt').style.display	    =	"table-cell";
			document.getElementById('toDateLbl').style.display	        =	"table-cell";
			document.getElementById('toDateTxt').style.display	        =	"table-cell";
		}else if(value=="opdRetailReturnsDrugReport"){
			document.getElementById('directExcel').style.display	=	"table-cell";
			document.getElementById('GSTPharmacySummaryRow').style.display	=	"none";
			document.getElementById('store').style.display	    	=	"none";
			document.getElementById('episodeIdTxt').style.display	=	"none";
			document.getElementById('vdFrom').style.display	    =	"none";
			document.getElementById('vFrom').style.display		=	"none";
			document.getElementById('vdTo').style.display	    =	"none";
			document.getElementById('vTo').style.display		=	"none";
			document.getElementById('fromDateLbl').style.display	    =	"table-cell";
			document.getElementById('fromDateTxt').style.display	    =	"table-cell";
			document.getElementById('toDateLbl').style.display	        =	"table-cell";
			document.getElementById('toDateTxt').style.display	        =	"table-cell";	
		}else if(value=="ipdRetailReturnsDrugReport"){
			document.getElementById('directExcel').style.display	=	"table-cell";
			document.getElementById('GSTPharmacySummaryRow').style.display	=	"none";
			document.getElementById('store').style.display	    	=	"none";
			document.getElementById('episodeIdTxt').style.display	=	"none";
			document.getElementById('vdFrom').style.display	    =	"none";
			document.getElementById('vFrom').style.display		=	"none";
			document.getElementById('vdTo').style.display	    =	"none";
			document.getElementById('vTo').style.display		=	"none";
			document.getElementById('fromDateLbl').style.display	    =	"table-cell";
			document.getElementById('fromDateTxt').style.display	    =	"table-cell";
			document.getElementById('toDateLbl').style.display	        =	"table-cell";
			document.getElementById('toDateTxt').style.display	        =	"table-cell";	
		}else if(value=="opdPrescVsDisp"){
			document.getElementById('directExcel').style.display	=	"table-cell";
			document.getElementById('GSTPharmacySummaryRow').style.display	=	"none";
			document.getElementById('store').style.display	    	=	"none";
			document.getElementById('episodeIdTxt').style.display	=	"none";
			document.getElementById('vdFrom').style.display	    =	"none";
			document.getElementById('vFrom').style.display		=	"none";
			document.getElementById('vdTo').style.display	    =	"none";
			document.getElementById('fromDateLbl').style.display	    =	"table-cell";
			document.getElementById('fromDateTxt').style.display	    =	"table-cell";
			document.getElementById('toDateLbl').style.display	        =	"table-cell";
			document.getElementById('toDateTxt').style.display	        =	"table-cell";	
			document.getElementById('vTo').style.display		=	"none";
		}else if(value=="ipdPrescVsDisp"){
			document.getElementById('directExcel').style.display	=	"table-cell";
			document.getElementById('GSTPharmacySummaryRow').style.display	=	"none";
			document.getElementById('episodeIdTxt').style.display	=	"none";
			document.getElementById('vdFrom').style.display	    =	"none";
			document.getElementById('vFrom').style.display		=	"none";
			document.getElementById('vdTo').style.display	    =	"none";
			document.getElementById('vTo').style.display		=	"none";
			document.getElementById('fromDateLbl').style.display	    =	"table-cell";
			document.getElementById('fromDateTxt').style.display	    =	"table-cell";
			document.getElementById('toDateLbl').style.display	        =	"table-cell";
			document.getElementById('toDateTxt').style.display	        =	"table-cell";
		}else if(value=="ipdDispndReport"){
			document.getElementById('directExcel').style.display	=	"table-cell";
			document.getElementById('GSTPharmacySummaryRow').style.display	=	"none";
			document.getElementById('store').style.display	    	=	"none";
			document.getElementById('episodeIdTxt').style.display	=	"none";
			document.getElementById('vdFrom').style.display	    =	"none";
			document.getElementById('vFrom').style.display		=	"none";
			document.getElementById('vdTo').style.display	    =	"none";
			document.getElementById('vTo').style.display		=	"none";
			document.getElementById('fromDateLbl').style.display	    =	"table-cell";
			document.getElementById('fromDateTxt').style.display	    =	"table-cell";
			document.getElementById('toDateLbl').style.display	        =	"table-cell";
			document.getElementById('toDateTxt').style.display	        =	"table-cell";	
		}else if(value=="opdDispndReport"){
			document.getElementById('directExcel').style.display	=	"table-cell";
			document.getElementById('GSTPharmacySummaryRow').style.display	=	"none";
			document.getElementById('episodeIdTxt').style.display	=	"none";
			document.getElementById('vdFrom').style.display	    =	"none";
			document.getElementById('vFrom').style.display		=	"none";
			document.getElementById('vdTo').style.display	    =	"none";
			document.getElementById('vTo').style.display		=	"none";
			document.getElementById('fromDateLbl').style.display	    =	"table-cell";
			document.getElementById('fromDateTxt').style.display	    =	"table-cell";
			document.getElementById('toDateLbl').style.display	        =	"table-cell";
			document.getElementById('toDateTxt').style.display	        =	"table-cell";	
		}else if(value=="opdDispndDetailedReport"){
			document.getElementById('directExcel').style.display	=	"table-cell";

			document.getElementById('GSTPharmacySummaryRow').style.display	=	"none";
			document.getElementById('episodeIdTxt').style.display	=	"none";
			 document.getElementById('vdFrom').style.display	    =	"none";
				document.getElementById('vFrom').style.display		=	"none";
				document.getElementById('vdTo').style.display	    =	"none";
				document.getElementById('vTo').style.display		=	"none";
				document.getElementById('fromDateLbl').style.display	    =	"table-cell";
				document.getElementById('fromDateTxt').style.display	    =	"table-cell";
				document.getElementById('toDateLbl').style.display	        =	"table-cell";
				document.getElementById('toDateTxt').style.display	        =	"table-cell";	
		}else if(value=="opdDrugsPending"){
			document.getElementById('directExcel').style.display	=	"table-cell";
			 document.getElementById('vdFrom').style.display	    =	"none";
				document.getElementById('vFrom').style.display		=	"none";
				document.getElementById('vdTo').style.display	    =	"none";
				document.getElementById('vTo').style.display		=	"none";
				document.getElementById('fromDateLbl').style.display	    =	"table-cell";
				document.getElementById('fromDateTxt').style.display	    =	"table-cell";
				document.getElementById('toDateLbl').style.display	        =	"table-cell";
				document.getElementById('toDateTxt').style.display	        =	"table-cell";	
			document.getElementById('GSTPharmacySummaryRow').style.display	=	"none";
			document.getElementById('episodeIdTxt').style.display	=	"none";}else if(value=="ipdDrugsPending"){
			document.getElementById('directExcel').style.display	=	"table-cell";
			document.getElementById('vdFrom').style.display	    =	"none";
			document.getElementById('vFrom').style.display		=	"none";
			document.getElementById('vdTo').style.display	    =	"none";
			document.getElementById('vTo').style.display		=	"none";
			document.getElementById('fromDateLbl').style.display	    =	"table-cell";
			document.getElementById('fromDateTxt').style.display	    =	"table-cell";
			document.getElementById('toDateLbl').style.display	        =	"table-cell";
			document.getElementById('toDateTxt').style.display	        =	"table-cell";	
			document.getElementById('GSTPharmacySummaryRow').style.display	=	"none";
			document.getElementById('episodeIdTxt').style.display	=	"none";}else if(value=="opdDiscountSalesReport"){
			document.getElementById('directExcel').style.display	=	"table-cell";
			document.getElementById('GSTPharmacySummaryRow').style.display	=	"none";
			document.getElementById('episodeIdTxt').style.display	=	"none";
			document.getElementById('vdFrom').style.display	    =	"none";
			document.getElementById('vFrom').style.display		=	"none";
			document.getElementById('vdTo').style.display	    =	"none";
			document.getElementById('vTo').style.display		=	"none";
			document.getElementById('fromDateLbl').style.display	    =	"table-cell";
			document.getElementById('fromDateTxt').style.display	    =	"table-cell";
			document.getElementById('toDateLbl').style.display	        =	"table-cell";
			document.getElementById('toDateTxt').style.display	        =	"table-cell";}else if(value=="retailPrescriptionReport"){
			document.getElementById('directExcel').style.display	=	"table-cell";
			document.getElementById('vdFrom').style.display	    =	"none";
			document.getElementById('vFrom').style.display		=	"none";
			document.getElementById('vdTo').style.display	    =	"none";
			document.getElementById('vTo').style.display		=	"none";
			document.getElementById('fromDateLbl').style.display	    =	"table-cell";
			document.getElementById('fromDateTxt').style.display	    =	"table-cell";
			document.getElementById('toDateLbl').style.display	        =	"table-cell";
			document.getElementById('toDateTxt').style.display	        =	"table-cell";	
			document.getElementById('GSTPharmacySummaryRow').style.display	=	"none";
			document.getElementById('episodeIdTxt').style.display	=	"none";
		}else if(value=="opdRetailReturnsBillReport"){
			document.getElementById('directExcel').style.display	=	"table-cell";
			document.getElementById('vdFrom').style.display	    =	"none";
			document.getElementById('vFrom').style.display		=	"none";
			document.getElementById('vdTo').style.display	    =	"none";
			document.getElementById('vTo').style.display		=	"none";
			document.getElementById('fromDateLbl').style.display	    =	"table-cell";
			document.getElementById('fromDateTxt').style.display	    =	"table-cell";
			document.getElementById('toDateLbl').style.display	        =	"table-cell";
			document.getElementById('toDateTxt').style.display	        =	"table-cell";	
			document.getElementById('GSTPharmacySummaryRow').style.display	=	"none";
			document.getElementById('episodeIdTxt').style.display	=	"none";
		}else if(value=="retailDiscountSalesReport"){
			document.getElementById('directExcel').style.display	=	"table-cell";
			document.getElementById('vdFrom').style.display	    =	"none";
			document.getElementById('vFrom').style.display		=	"none";
			document.getElementById('vdTo').style.display	    =	"none";
			document.getElementById('vTo').style.display		=	"none";
			document.getElementById('fromDateLbl').style.display	    =	"table-cell";
			document.getElementById('fromDateTxt').style.display	    =	"table-cell";
			document.getElementById('toDateLbl').style.display	        =	"table-cell";
			document.getElementById('toDateTxt').style.display	        =	"table-cell";	
			document.getElementById('GSTPharmacySummaryRow').style.display	=	"none";
			document.getElementById('episodeIdTxt').style.display	=	"none";
		}else if(value=="GrnReturnReport"){
			document.getElementById('directExcel').style.display	=	"table-cell";
			document.getElementById('vdFrom').style.display	    =	"none";
			document.getElementById('vFrom').style.display		=	"none";
			document.getElementById('vdTo').style.display	    =	"none";
			document.getElementById('vTo').style.display		=	"none";
			document.getElementById('fromDateLbl').style.display	    =	"table-cell";
			document.getElementById('fromDateTxt').style.display	    =	"table-cell";
			document.getElementById('toDateLbl').style.display	        =	"table-cell";
			document.getElementById('toDateTxt').style.display	        =	"table-cell";	
			document.getElementById('GSTPharmacySummaryRow').style.display	=	"none";
			document.getElementById('episodeIdTxt').style.display	=	"none";
		}else if(value=="GRNSummaryReport"){
			document.getElementById('directExcel').style.display	=	"table-cell"; 
			document.getElementById('vdFrom').style.display	    =	"none";
			document.getElementById('vFrom').style.display		=	"none";
			document.getElementById('vdTo').style.display	    =	"none";
			document.getElementById('vTo').style.display		=	"none";
			document.getElementById('fromDateLbl').style.display	    =	"table-cell";
			document.getElementById('fromDateTxt').style.display	    =	"table-cell";
			document.getElementById('toDateLbl').style.display	        =	"table-cell";
			document.getElementById('toDateTxt').style.display	        =	"table-cell";	
			document.getElementById('GSTPharmacySummaryRow').style.display	=	"none";
			document.getElementById('episodeIdTxt').style.display	=	"none";
		}else if(value=="DoctorWiseSummaryReport"){
			document.getElementById('DocWise').style.display	    =	"table-row";
			document.getElementById('directExcel').style.display	=	"table-cell"; 
			document.getElementById('fromDateLbl').style.display	    =	"table-cell";
			document.getElementById('fromDateTxt').style.display	    =	"table-cell";
			document.getElementById('toDateLbl').style.display	        =	"table-cell";
			document.getElementById('toDateTxt').style.display	        =	"table-cell";
			document.getElementById('stockLedgerRow').style.display	=	"none";
			document.getElementById('store').style.display	    	=	"none";
			document.getElementById('noofDaysLbl').style.display	=	"none";
			document.getElementById('noofDaysTxt').style.display	=	"none";
			document.getElementById('fastMovableRow').style.display	=	"none";
			document.getElementById('GSTPharmacySummaryRow').style.display	=	"none";
		}else if(value=="GRNDisapprovalItemsReport"){
			document.getElementById('grndisapp').style.display	    =	"table-row";
			document.getElementById('stockLedgerRow').style.display	=	"none";
			document.getElementById('store').style.display	    	=	"none";
			document.getElementById('noofDaysLbl').style.display	=	"none";
			document.getElementById('noofDaysTxt').style.display	=	"none";
			document.getElementById('fastMovableRow').style.display	=	"none";
			document.getElementById('GSTPharmacySummaryRow').style.display	=	"none";
			document.getElementById('grnStoreId').style.display	    =	"none";
		}else if(value=="IndentWiseSummaryReport"){
			document.getElementById('stockLedgerRow').style.display	=	"none";
			document.getElementById('store').style.display	    	=	"none";
			document.getElementById('grndisapp').style.display	    =	"none";
			document.getElementById('noofDaysLbl').style.display	=	"none";
			document.getElementById('noofDaysTxt').style.display	=	"none";
			document.getElementById('fastMovableRow').style.display	=	"none";
			document.getElementById('GSTPharmacySummaryRow').style.display	=	"none";
			document.getElementById('grnStoreId').style.display	    =	"none";
			document.getElementById('indentWise').style.display	    =	"table-row";
		}else{
			$('#fromDate').datepicker('option', 'minDate', '10/02/2016');
			document.getElementById('stockLedgerRow').style.display	=	"none";
			document.getElementById('grnStoreId').style.display	    =	"none";
			document.getElementById('fastMovableRow').style.display	=	"none";
			document.getElementById('noofDaysLbl').style.display	=	"none";
			document.getElementById('noofDaysTxt').style.display	=	"none";
			document.getElementById('store').style.display	    	=	"none";
			document.getElementById('directExcel').style.display	=	"none";	
	        document.getElementById('episodeIdTxt').style.display	=	"none";					
		}
	}
			function printFile(reportCategory){
				 wind = window.open("Prints/rpt"+reportCategory+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				 wind.window.focus();
			}
		function printFile(reportCategory){
				 wind = window.open("Prints/rpt"+reportCategory+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				 wind.window.focus();
			}
			function printFile(reportCategory){
				 wind = window.open("Prints/rpt"+reportCategory+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				 wind.window.focus();
			}
			function closeWin(){
				if(wind && wind.open() && !wind.closed)wind.close();
			}
			function cancelMandatory(){
				$('#validFrom').removeClass('validate[optional,custom[custdate]] hasDatepicker,mandatory');
				$('#validTo').removeClass('input_field_medium validate[optional,custom[custdate]] text-input datepicker hasDatepicker,mandatory');
					document.getElementById('red').style.display='none';
					document.getElementById('red1').style.display='none';			    
					document.getElementById('validFrom').value='';
					document.getElementById('validTo').value='';
		}		
	function IPPharmacyBillingReport(){
	//str = 'IP Pharmacy Billing Report';
	var fromDate = document.getElementById('frDate').value;
	var toDate = document.getElementById('tDate').value;
	var formatedFrmDate = fromDate.split("-").reverse().join("-");
	var formatedToDate = toDate.split("-").reverse().join("-");
	$("#pdf").live('click',function()
	{
		generatePDF(false,'IP Pharmacy Billing Report'+' ','From : '+ formatedFrmDate +'  To : '+formatedToDate,'#IPPharmacyBillingReport','<%=userName%>');
	});
	$("#IPPharmacyBillingReport").dataTable( {
			"oTableTools": {
				"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
				"aButtons": [
									{
										"sExtends": "xls",
										"sTitle":"  From Date  "+formatedFrmDate+"  To Date  "+formatedToDate,
										"bShowAll": false
									}
								]
							},
			"sDom": 'W T<"clear">lfrtip',
			"bJQueryUI": true,
			"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
			"sPaginationType": "full_numbers",
			"aoColumns": [	
							{ "sName": "patient_id" },
							{ "sName": "patient_name" },
							{ "sName": "practitioner" },
							{ "sName": "dept" },
							{ "sName": "bill_no"},
							{ "sName": "tot_amount" },
							{ "sName": "disc_amount" },
							{ "sName": "reason" },
							{ "sName": "date" },
							{ "sName": "date" },
							{ "sName": "date" },
							{ "sName": "date" },
							{ "sName": "user_name" }
						 ],					 
						"fnFooterCallback": function ( nRow, aaData, iStart, iEnd, aiDisplay ) {
							var row	=	aiDisplay.toString().split(",");
							var totalDisAmount = 0;
							var TotalAmount = 0;
							var TotalAmount1 = 0;
							var TotalAmount123 = 0;
							if(row.length>=1 && aiDisplay.toString()!=""){
								for ( var i=0 ; i<row.length; i++ )
								{	
									TotalAmount += aaData[row[i]][6]*1;
									totalDisAmount += aaData[row[i]][7]*1;
									TotalAmount1 += aaData[row[i]][9]*1;
								}
								document.getElementById("netAmt852").innerHTML=TotalAmount.toFixed(2);
								document.getElementById("netAmt8521").innerHTML=totalDisAmount.toFixed(2);
								document.getElementById("netAmt85211").innerHTML=TotalAmount1.toFixed(2);
							}	
						}  
		});
	}
//Added Aswini 
			$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#episodeId" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=getOpenEpisodeList",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 600
						});					
					},
					select: function( event, ui ) {
						
						$("#episodeId").val( ui.item.epid);
						$("#patientName").val( ui.item.pname);						
						$("#episodeId").readOnly=true;return false;},change: function( event, ui ) {if(ui.item==null){
							document.getElementById("episodeId").value='';
							document.getElementById("patientName").value='';return false;}}}).keyup(function() {
					var isValid = false;for (i in validOptions) {if (validOptions[i]==(this.value.slice(-1))) {isValid = true;
						}}if (isValid) {this.value = previousValue	} else {previousValue = this.value;}}).data( "uiAutocomplete" )._renderItem = function( ul, item ) {	return $( "<li>" )
					.append( "<a>" + item.epid + "-" + item.pname + "-" + item.pid+ "-" + item.mobile+"</a>"  )
					.appendTo( ul );};	});	
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper_report">
				<div style="" id="titletxt">
					<h3>Pharmacy Reports</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="pharmacyReportsAction.do" method="post">		
					<table>
						<tr><td>Report Category<span class="mandatory">*</span></td>
							<td><select style="background-color: #ECF6C3;width:120px;" name="reportCategory" id="reportCategory" class="validate[required]" onChange="category(this.value);">	
									<option value="">Select</option>
							<%		try {
										Hashtable ht		= 	util.getReportsListBasedOnUser(loginUserId,"Pharmacy");
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										String id			=	""; 
										String desc			=	"";
										if(listOfIds != null) {
											int listOfIdsSize=	listOfIds.size();
											for(int i=0;i<listOfIdsSize;i++) {
												id 			= 	listOfIds.get(i).toString();
												desc 		= 	ht.get(id).toString();	%>
												<option value="<%=id.trim()%>"> <%=desc%></option>					 
							<%				}
										
											
										}ht.clear();
									}catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
								</select>
							</td><td id="fromDateLbl">From Date<span class="mandatory">*</span></td>
							<td id="fromDateTxt"><input type="text" id="fromDate" name="fromDate" style="background-color: #ECF6C3;" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker"/></td>
							<td><input type="hidden" name="frDate" id="frDate"/></td>
							<td  id="toDateLbl">To Date<span class="mandatory">*</span></td>
							<td id="toDateTxt"><input type="text" id="toDate" name="toDate" style="background-color: #ECF6C3;" class="input_field_medium validate[required,custom[custdate],future[#fromDate],past[now]] text-input datepicker"/></td>
							<td><input type="hidden" name="tDate" id="tDate"/></td>							
							<td id="vdFrom" style="display:none">From Date<span class="mandatory" id ="red" name="red">*</span></td>
							<td id="vFrom" style="display:none"><input type="text" id="validFrom" name="validFrom" style="background-color: #ECF6C3;" class="input_field_medium validate[optional,custom[custdate]] text-input datepicker"/></td>
							<td><input type="hidden" name="vFDate" id="vFDate"/></td>
							<td id="vdTo" style="display:none">To Date<span class="mandatory" id ="red1" name="red1">*</span></td>
							<td id="vTo" style="display:none"><input type="text" id="validTo" name="validTo" style="background-color: #ECF6C3;"  class="input_field_medium validate[optional,custom[custdate],future[#validFrom]] text-input datepicker"/></td>
							<td><input type="hidden" name="vTDate" id="vTDate"/></td>
							<td id="noofDaysLbl" style="display:none">Noof Days<span  class="mandatory">*</span></td>
							<td style="display:none" id="noofDaysTxt"><input type="text" id="nDays" name="nDays" value="" style="background-color: #ECF6C3;" class="input_field_medium validate[required]"/></td>
							<td>
							<td style="display:none" id="episodeIdTxt">Episode Id<span class="mandatory">*</span><input type="text" id="episodeId" name="episodeId" value="" style="background-color: #ECF6C3;" class="input_field_medium validate[required]"/></td>
							<td><input type="hidden" name="patientName" id="patientName"/></td>	</tr>
						<tr id="DocWise" style="display:none"><td>Store<span class="mandatory">*</span></td>
							<td><select name="storeIdForDoc" id="storeIdForDoc" style="background-color: #ECF6C3;width:180px;" class=" input_field_ldropdown validate[required]"  >
									<option value="">Select</option>
									<%		try {

										Hashtable htd		= 	util.getStoreList();
										ArrayList listOfIdsd =	(ArrayList)htd.get("Ids");
										Integer id			=	0;
	                                    int locId1 = 	0;
                                         int storeId			=	0;
										String desc			=	"";
										if(listOfIdsd != null){for(int i=0;i<listOfIdsd.size();i++) {
												id 			= 	Integer.parseInt(listOfIdsd.get(i).toString());
												desc 		= 	htd.get(id).toString();
												if(id == storeId) {   %>
													<option value="<%=id%>" selected><%=desc%></option>
					<%							} else {   			%>
													<option value="<%=id%>"><%=desc%></option>
					<%					  		}
									  		}
										}
                                         htd.clear();
									}catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
								</select>
							</td>
							<td align="right">Visit Type<span class="mandatory">*</span></td>
							<td><select name="visitType" id="visitType" style="background-color: #ECF6C3;width:180px;" class=" input_field_ldropdown validate[required]" >
									<option value="">Select</option>
									<option value="ipd">IPD</option>
									<option value="opd">OPD</option>
									<option value="retail">Retail</option>
									<option value="emg">Emergency</option>
									<option value="both">Both</option>
							</td>
						</tr><tr id="indentWise" style="display:none">
							<td>From Store<span class="mandatory">*</span></td>
							<td><select name="storeIdForIndent" id="storeIdForIndent" style="background-color: #ECF6C3;width:180px;" class=" input_field_ldropdown validate[required]" >
									<option value="">Select</option>
							<%		try {
										Hashtable ind1		= 	util.getStoreList();
										ArrayList listOfIdsind1 =	(ArrayList)ind1.get("Ids");
										Integer id			=	0;
	                                    int locId1 = 	0;
                                         int storeId			=	0;
										String desc			=	"";           
                               
										if(listOfIdsind1 != null){for(int i=0;i<listOfIdsind1.size();i++) {
												id 			= 	Integer.parseInt(listOfIdsind1.get(i).toString());
												desc 		= 	ind1.get(id).toString();
												if(id == storeId) {   %>
													<option value="<%=id%>" selected><%=desc%></option>
					<%							} else {   			%>
													<option value="<%=id%>"><%=desc%></option>
					<%					  		}}}
                                         ind1.clear();
									}catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
								</select>
							</td>
						</tr><tr id="grndisapp" style="display:none"><td>Storage Location<span class="mandatory">*</span></td>
							<td><select name="storeIdForGrnDis" id="storeIdForGrnDis" style="background-color: #ECF6C3;width:180px;" class=" input_field_ldropdown validate[required]" >
									<option value="">Select</option>
							<%		try {
										Hashtable ht		= 	util.getStoreList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										Integer id			=	0;
	                                    int locId1 = 	0;
                                         int storeId			=	0;
										String desc			=	"";
										if(listOfIds != null){for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();
												if(id == storeId) {   %>
													<option value="<%=id%>" selected><%=desc%></option>
					<%							} else {   			%>
													<option value="<%=id%>"><%=desc%></option>
					<%					  		}
									  		}
										}
                                         ht.clear();
									}catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
								</select>
							</td>
						</tr><tr id="grnStoreId" style="display:none">
							<td>Storage Location<span class="mandatory">*</span></td>
							<td><select name="grnStoreId" id="grnStoreId" style="background-color: #ECF6C3;width:180px;" class=" input_field_ldropdown validate[required]" >
											<option value="">Select</option>
											<%		try {
												storeHt		= 	util.getStoreList();
												ArrayList listOfIds =	(ArrayList)storeHt.get("Ids");
												Integer id			=	0;
												String desc			=	"";
												if(listOfIds != null && listOfIds.size()>0){
													int listOfIdsSize	=	listOfIds.size();
													for(int i=0;i<listOfIdsSize;i++) {
														id 			= 	Integer.parseInt(listOfIds.get(i).toString());
														desc 		= 	storeHt.get(id).toString();	%>
														<option value="<%=id%>"> <%=desc%></option>				 
									<%				}
												}//ht.clear();
											}catch(Exception ex) {
												ex.printStackTrace();
											} 	%>
										</select></td>  </tr>
						<tr id="stockLedgerRow" style="display:none">
							<td id="matname">Material Name</td>
							<td><input type="text" id="materialDesc" name="materialDesc"  style="background-color: #ECF6C3;width:160px;" class="input_field_large validate[optional]"/>
								<input type="hidden" id="materialId" name="materialId" /><input type="hidden" id="genericName" name="genericName" />
							</td>
							<td class="stockLedgercolumn">Storage Location<span  class="mandatory">*</span></td>
							<td><select name="storeId" id="storeId" style="background-color: #ECF6C3;width:180px;" class=" input_field_ldropdown validate[required]" >
									<option value="">Select</option>
							<%		try {
										ArrayList listOfIds =	(ArrayList)storeHt.get("Ids");
										Integer id			=	0;
										String desc			=	"";
										if(listOfIds != null && listOfIds.size()>0){
											int listOfIdsSize	=	listOfIds.size();
											for(int i=0;i<listOfIdsSize;i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	storeHt.get(id).toString();	%>
												<option value="<%=id%>"> <%=desc%></option>				 
							<%				}
										}
									}catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
								</select></td></tr>
						<tr id="fastMovableRow" style="display:none">
							<td>Quantity<span class="mandatory">*</span></td>
							<td><input type="text" id="quantity" name="quantity"  style="background-color: #ECF6C3;width:160px;" class="input_field_small validate[required]"/>
							</td>
							<td>Store</td>
							<td><select name="storeIdForFastMovable" id="storeIdForFastMovable" style="background-color: #ECF6C3;width:180px;" class=" input_field_ldropdown validate[optional]" >
									<option value="">Select</option>
							<%		try {
										ArrayList listOfIds =	(ArrayList)storeHt.get("Ids");
										Integer id			=	0;
										String desc			=	"";
										if(listOfIds != null && listOfIds.size()>0){
											int listOfIdsSize	=	listOfIds.size();
											for(int i=0;i<listOfIdsSize;i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	storeHt.get(id).toString();	%>
												<option value="<%=id%>"> <%=desc%></option>				 
							<%				}
										}
									}catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
								</select></td></tr>
						<tr id="store" style="display:none">
								<td>Store<span class="mandatory">*</span></td>
								<td><select name="store" id="store" style="background-color: #ECF6C3;width:180px;" class=" input_field_ldropdown validate[required]" >
											<option value="">Select</option>
										<%		try {
										//Hashtable ht		= 	util.getStoreList();
										ArrayList listOfIds =	(ArrayList)storeHt.get("Ids");
										Integer id			=	0;
										String desc			=	"";
										if(listOfIds != null && listOfIds.size()>0){
											int listOfIdsSize	=	listOfIds.size();
											for(int i=0;i<listOfIdsSize;i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												System.out.println(id);
												desc 		= 	storeHt.get(id).toString();	%>
												<option value="<%=id%>"> <%=desc%></option>				 
							<%				}
										}
									}catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
									</select></td> </tr>
							<tr id="GSTPharmacySummaryRow" style="display:none">
								<td>Store</td>
								<td><select name="storeGst" id="storeGst" style="background-color: #ECF6C3;width:180px;" class=" input_field_ldropdown validate[optional]" >
										<option value="">Select</option>
								<%		try {
											
											ArrayList listOfIds =	(ArrayList)storeHt.get("Ids");
											Integer id			=	0;
											String desc			=	"";
											if(listOfIds != null && listOfIds.size()>0){
												int listOfIdsSize	=	listOfIds.size();
												for(int i=0;i<listOfIdsSize;i++) {
													id 			= 	Integer.parseInt(listOfIds.get(i).toString());
													desc 		= 	storeHt.get(id).toString();	%>
													<option value="<%=id%>"> <%=desc%></option>				 
								<%				}
											}//ht.clear();
										}catch(Exception ex) {
											ex.printStackTrace();
										} 	%>
									</select>
								</td><td align="right">Form of Dosage</td>
								<td align="left"><select id="formOfDosage" name="formOfDosage" style="background-color: #ECF6C3;width:180px;" class="input_field_mdropdown validate[optional]">
										<option value="">Select</option>
						<% 				try {
											Hashtable ht		= 	util.getFormOfDosageList();
											ArrayList listOfIds =	(ArrayList)ht.get("Ids");
											String id			=	"";
											String desc			=	"";
											if(listOfIds != null) {
												for(int i=0;i<listOfIds.size();i++) {
													id 			= 	listOfIds.get(i).toString();
													desc 		= 	ht.get(id).toString(); %>
													<option value="<%=id%>"><%=desc%></option>
						<%					  	}
											}
										} catch(Exception ex) {
											ex.printStackTrace();
										}  %>
									</select>
								</td>
							</tr>
							</tr>
						</tr>
					</table>
					<table width="100%">								
						<tr><th class="tblFooters" align="right" colspan="2">
								<input type="submit" id="printReport" name="printReport" value="Search" onclick="set('printReports')" />
								<input type="submit" id="directExcel" name="directExcel"  style="display:none" value="Direct Excel" onclick="set('printReportsExcel')" />
								<input type="reset" id="reset" name="reset" value="Reset" />
								<input type="hidden" id="dispatch" name="dispatch" />
								<input type="hidden" id="nDays" name="nDays" />
							</th>
						</tr>
					</table>
					<table>
						<tr>
							<td><h3 id="rprtText"></h3></td>
						</tr>
					</table>
					<input type="button" name="PDF" id="pdf" value="PDF to Print" align="right" style="text-align: right;float:right;"/>
					<input type="button" id="exportToExcel" name="exportToExcel"  value="Excel" align="right" style="text-align: right;float:right;" onclick="exportToExcelFun(document.getElementById('reportCategory').value)">
					<div id="demo_jui">
					<table id="opdDispndReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No</th><th>Patient ID</th><th>Patient Name</th><th>Practitioner</th><th>Department</th><th>Date</th><th>Total Amount (Rs.)</th>
							</tr>
						</thead>
						<tbody>
							<% if(reportCategory!=null && reportCategory.equals("opdDispndReport") && list!=null && list.size()>0){ 
								for (int i = 0; i < size;i++){
									Object[] obj	=	(Object[])list.get(i);	%>
									  <tr>
									<%	if(obj!=null){%>
											<td align="center"><%=i+1%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj[0]!=null){%>
											<td><%=obj[0].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj[1]!=null){
											if(obj[2]!=null){%>
												<td><%=obj[1].toString()+" "+obj[2].toString()%></td>
									<%		}else{%>
												<td><%=obj[1].toString()%></td>
									<%		}%>
									<%	}else{%>
											<td></td>
									<%	}String title		=	"";
										String docName		=	"";
										if(obj.length>8 && obj[8]!=null){
											title	=	obj[8].toString();
										}
										if(obj.length>3 && obj[3]!=null){
											docName	=	(String)obj[3];
										}if(obj.length>4 && obj[4]!=null){
											docName	=	docName + " "+ (String)obj[4];
										}%>
										<td><%=title+" "+docName%></td>
									<%	if(obj[5]!=null){%>
											<td><%=obj[5].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj[6]!=null){%>
											<td><%=util.convertDateFormat((Date)obj[6])%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj[7]!=null){
											String amt	=	df.format(Math.round(Double.parseDouble(obj[7].toString()))).toString();
										%>
										<td align="right"><%=amt%></td>
									<%	}else{%>
											<td align="right">0.00</td>
									<%	}	%>
									  </tr>
						<% 		}%>
						<tfoot>
						<tr>
							<td></td><td></td><td></td><td></td><td></td><td align="right"><b>Total:</b></td></td><td id="dailyTot1" style="font-weight:bold;" align="right"></td>
						</tr>
					</tfoot>
							<%} %>
						</tbody>
					</table>
				<table id="ipdDispndReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No</th><th>Patient ID</th><th>Patient Name</th><th>Nursing Station(code)</th><th>Floor</th><th>Practitioner</th><th>Department</th><th>Date</th><th>Total Amount (Rs.)</th>
							</tr>
						</thead>
						<tbody>
						<%	if(reportCategory!=null && reportCategory.equals("ipdDispndReport") && list!=null && list.size()>0){ 
								for (int i = 0; i < size; i++){
									Object[] obj	=	(Object[])list.get(i);	%>
									<tr>
									<%	if(obj!=null){%>
											<td align="center"><%=i+1%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj[0]!=null){%>
											<td><%=obj[0].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}String patientName	=	"";
										if(obj.length>1 && obj[1]!=null){
											patientName = (String) obj[1];
										}if(obj.length>2 && obj[2]!=null){
											patientName	=	patientName + " "+ (String)obj[2];
										}%>
										<td><%=patientName%></td>
									<%	if(obj.length>8 && obj[8]!=null){%>
											<td align="center"><%=obj[8].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>9 && obj[9]!=null){%>
											<td align="center"><%=obj[9].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}	String title		=	"";
										String presBy		=	"";
										if(obj.length>10 && obj[10]!=null){
											title	=	obj[10].toString();
										}
										if(obj.length>3 && obj[3]!=null){
											presBy	=	(String)obj[3];
										}if(obj.length>4 && obj[4]!=null){
											presBy	=	presBy + " "+ (String)obj[4];
										}%>
										<td><%=title+" "+presBy%></td>
									<%	if(obj.length>5 && obj[5]!=null){%>
											<td><%=obj[5].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>6 && obj[6]!=null){	%>
											<td><%=util.convertDateFormat((Date)obj[6])%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>7 && obj[7]!=null){
											String amt	=	df.format(obj[7]).toString();
										%> 
											<td align="right"><%=amt%></td>
									<%	}else{	%>
											<td align="right">0.00</td>
									<%	}	%>
									</tr>
						<% 		}%><tfoot>
						<tr>
							<td></td><td></td><td></td><td></td><td></td><td></td><td></td><td align="right"><b>Total:</b></td></td><td id="dailyTot2" style="font-weight:bold;" align="right"></td>
						</tr>
					</tfoot>
						<%	} %>
						</tbody>
					</table>
					<table id="opdDispndDetailedReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No</th><th>Patient ID</th><th>Patient Name</th><th>Practitioner</th><th>Department</th><th>Drug</th><th>Generic Name</th><th>Batch No</th><th>Total Amount (Rs.)</th><th>Bill Number</th><th>Date</th><th>Given By</th>
							</tr>
						</thead>
						<tbody>
							<% if(reportCategory!=null && reportCategory.equals("opdDispndDetailedReport") && list!=null && list.size()>0){ 
							 	for (int i = 0; i < size;i++){
									Object[] obj	=	(Object[])list.get(i);	%>
									<tr>
									<%	if(obj!=null){%>
											<td align="center"><%=i+1%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>0 && obj[0]!=null){%>
											<td><%=obj[0].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}String patientName	=	"";
										if(obj.length>1 && obj[1]!=null){
											patientName = (String) obj[1];
										}
										if(obj.length>2 && obj[2]!=null){
											patientName	=	patientName +" "+ (String)obj[2];
										}%>
										<td><%=patientName%></td>
									<%	String employeeName	=	"";
										String title		=	"";
										if(obj.length>13 && obj[13]!=null){
											title = (String) obj[13];
										}if(obj.length>3 && obj[3]!=null){
											employeeName = (String) obj[3];
										}if(obj.length>4 && obj[4]!=null){
											employeeName	=	employeeName +" "+ (String)obj[4];
										}%>
										<td><%=title+" "+employeeName%></td>
									<% if(obj.length>5 && obj[5]!=null){%>
											<td><%=obj[5].toString()%></td>
									<%	}else{	%>
											<td></td>
									<%	}	%>
									<%	if(obj.length>6 && obj[6]!=null){%>
											<td><%=obj[6].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>7 && obj[7]!=null){%>
											<td><%=obj[7].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>8 && obj[8]!=null){%>
											<td><%=obj[8].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>9 && obj[9]!=null){
											String amt	=	df.format(obj[9]).toString();
										%>
											<td><%=amt%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>10 && obj[10]!=null){%>
											<td ><%=obj[10].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>11 && obj[11]!=null){%> 
											<td><%=sdf.format((Date)obj[11])%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>12 && obj[12]!=null){%>
											<td><%=obj[12].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}	%>
									</tr>
						<% 		}%>
						      <tfoot>
									<tr>
										<td></td><td></td><td></td><td></td><td></td><td></td><td></td><td align="right"><b>TotalAmount : </b></td><td id="totAmtop" style="font-weight:bold;" align="left"></td><td></td><td></td><td></td>
									</tr>
								</tfoot>
						<%	} %>
						</tbody>
					</table>
					<table id="ipdDispndDetailedReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No</th><th>Patient ID</th><th>Patient Name</th><th>Practitioner</th><th>Department</th><th>Material Description</th><th>Quantity</th><th>Total Amount (Rs.)</th>	<th>Generic Name</th>	<th>Batch No</th><th>Nursing Station(code)</th>	<th>Floor No</th><th>Date</th><th>user Name</th>
							</tr>
						</thead>
						<tbody>
						<%  if(reportCategory!=null && reportCategory.equals("ipdDispndDetailedReport") && list!=null && list.size()>0){
								for (int i = 0; i < size; i++){
									Object[] obj	=	(Object[])list.get(i);	%>
									<tr>
									<%	if(obj!=null){%>
											<td align="center"><%=i+1%></td>
									<%	}if(obj.length>0 && obj[0]!=null){%>
											<td><%=obj[0].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}String patientName	=	"";
										if(obj.length>1 && obj[1]!=null){
											patientName = (String) obj[1];
										}
										if(obj.length>2 && obj[2]!=null){
											patientName	=	patientName +" "+ (String)obj[2];
										}%>
										<td><%=patientName%></td>
									<%	String title	=	"";
										String pracName	=	"";
										if(obj.length>15 && obj[15]!=null){
											title	=	obj[15].toString();
										}if(obj.length>3 && obj[3]!=null){
											pracName = (String) obj[3];
										}if(obj.length>4 && obj[4]!=null){
											pracName	=	pracName +" "+ (String)obj[4];
										}%>
										<td><%=title+" "+pracName%></td>
									<%	if(obj.length>5 && obj[5]!=null){%>
											<td><%=obj[5].toString()%></td>
									<%  }else{%>
											<td></td>
									<%  }	if(obj.length>6 && obj[6]!=null){%>
											<td><%=obj[6].toString()%></td>
									<%  }else{%>
											<td></td>
									<%  }if(obj.length>14 && obj[14]!=null){%>
											<td><%=obj[14].toString()%></td>
									<%  }else{%>
											<td></td>
									<%  }if(obj.length>7 && obj[7]!=null){
											String totAmt	=	df.format(obj[7]).toString();
										%>
											<td align="right"><%=totAmt%></td>
									<%  }else{%>
											<td align="right">0.00</td>
									<%  }if(obj.length>8 && obj[8]!=null){%>
											<td><%=obj[8].toString()%></td>
									<%  }else{%>
											<td></td>
									<%  }if(obj.length>9 && obj[9]!=null){%>
											<td><%=obj[9].toString()%></td>
									<%  }else{%>
											<td></td>
									<%  }if(obj.length>10 && obj[10]!=null){%>
											<td align="center"><%=obj[10].toString()%></td>
									<%  }else{%>
											<td></td>
									<%  }if(obj.length>11 && obj[11]!=null){%>
											<td align="center"><%=obj[11].toString()%></td>
									<%  }else{%>
											<td></td>
									<%  }if(obj.length>13 && obj[13]!=null){%>
											<td><%=util.convertDateFormat((Date)obj[13])%></td>
									<%  }else{%>
											<td></td>
									<%  }if(obj.length>12 && obj[12]!=null){%>
											<td><%=obj[12].toString()%></td>
									<%  }else{%>
											<td></td>
									<%  }%>
									</tr>
						<% 		}%>
						<tfoot>
							<tr>
								<td></td><td></td><td></td><td></td><td></td><td></td><td align="right"><b>Total:</b></td></td><td id="dailyTot3" style="font-weight:bold;" align="right"></td><td></td><td></td><td></td><td></td><td></td><td></td>
							</tr>
						</tfoot>		
						<%	} %>
						</tbody>
					</table>
					
					<table id="opdPrescVsDispTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No</th>
								<th>Patient ID</th>
								<th>Patient Name</th>
								<th>Practitioner</th>
								<th>Department</th>
								<th>Prescribed Drug</th>
								<th>Qty</th>
								<th>Prescribed Date/Time</th>
								<th>Dispensed Drug</th>
								<th>Qty</th>
								<th>Batch No</th>
								<th>Exp Date</th>
								<th>Dispensed Date/Time</th>
								<th>Pending Qty</th>
								<th>Total Amount (Rs.)</th>
							</tr>
						</thead>
						<tbody>
						<% 	if(reportCategory!=null && reportCategory.equals("opdPrescVsDisp") && list!=null && list.size()>0){ 
								for (int i = 0; i < size; i++){
									Object[] obj	=	(Object[])list.get(i);	%>
									<tr>
									<%	if(obj!=null){%>
											<td align="center"><%=i+1%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.length>0 && obj[0]!=null){%>
											<td><%=obj[0].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										String patientName	=	"";
										if(obj.length>1 && obj[1]!=null){
											patientName = (String) obj[1];
										}
										if(obj.length>2 && obj[2]!=null){
											patientName	=	patientName +" "+ (String)obj[2];
										}%>
										<td><%=patientName%></td>
									<%	String employeeName	=	"";
										String title		=	"";
										if(obj.length>16 && obj[16]!=null){
											title = (String) obj[16];
										}
										if(obj.length>3 && obj[3]!=null){
											employeeName = (String) obj[3];
										}
										if(obj.length>4 && obj[4]!=null){
											employeeName =	employeeName +" "+ (String)obj[4];
										}%>
										<td><%=title+" "+employeeName%></td>
									<%	if(obj.length>5 && obj[5]!=null){%>
											<td><%=obj[5].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.length>6 && obj[6]!=null){%>
											<td><%=obj[6].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.length>7 && obj[7]!=null){%>
											<td><%=obj[7].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.length>8 && obj[8]!=null){%>
											<td><%=obj[8].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.length>9 && obj[9]!=null){%>
											<td><%=obj[9].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.length>10 && obj[10]!=null){%> 
											<td><%=obj[10].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.length>11 && obj[11]!=null){%>
											<td><%=obj[11].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.length>12 && obj[12]!=null){%>
											<td><%=sdf.format((Date)obj[12])%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>13 && obj[13]!=null){%>
											<td><%=sdfDateTime.format((Date)obj[13])%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>15 && obj[15]!=null){%>
											<td><%=obj[15].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>14 && obj[14]!=null){
										String amt	=	df.format(obj[14]).toString();
									%>
											<td align="right"><%=amt%></td>
									<%	}else{%>
											<td align="right">0.00</td>
									<%	}%>
										
									</tr>
						<% 		}%>
								<tfoot>
									<tr>
										<td></td>
										<td></td>
										<td></td>
										<td></td>
										<td></td>
										<td></td>
										<td></td>
										<td></td>
										<td></td>
										<td></td>
										<td></td>
										<td></td>
										<td></td>
										<td align="right"><b>Total:</b></td></td>
										<td id="TotalopdPrescVsDis" style="font-weight:bold;" align="right"></td>
									</tr>
								</tfoot>
							<%} %>
						</tbody>
					</table>
					
					
					<table id="ipdPrescVsDispTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No</th>
								<th>Patient ID</th>
								<th>Patient Name</th>
								<th>Nursing Station(code)</th>
								<th>Floor</th>
								<th>Practitioner</th>
								<th>Department</th>
								<th>Prescribed Drug</th>
								<th>Qty</th>
								<th>Prescribed Date/Time</th>
								<th>Dispensed Drug</th>
								<th>Qty</th>
								<th>Dispensed Date/Time</th>
								<th>Pending Qty</th>
								<th>Batch No</th>
								<th>Exp Date</th>
								<th>Total Amount (Rs.)</th>
								
								<th>IS Alternative Given Material ?</th>
								
							</tr>
						</thead>
						<tbody>
						<% 
                           String matDes ="";
						if(reportCategory!=null && reportCategory.equals("ipdPrescVsDisp") && list!=null && list.size()>0){ 
								for (int i = 0; i < size; i++){
									Object[] obj	=	(Object[])list.get(i);	%>
									<tr>
									<%	if(obj!=null){%>
											<td align="center"><%=i+1%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.length>0 && obj[0]!=null){%>
											<td><%=obj[0].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										String patientName	=	"";
										if(obj.length>1 && obj[1]!=null){
											patientName = (String) obj[1];
										}
										if(obj.length>2 && obj[2]!=null){
											patientName	=	patientName +" "+ (String)obj[2];
										}%>
										<td><%=patientName%></td>
									<%	if(obj.length>6 && obj[6]!=null){%>
											<td align="center"><%=obj[6].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.length>7 && obj[7]!=null){%>
											<td align="center"><%=obj[7].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										String employeeName	=	"";
										String title		=	"";
										if(obj.length>19 && obj[19]!=null){
											title	=	(String) obj[19];
										}
										if(obj.length>3 && obj[3]!=null){
											employeeName = (String) obj[3];
										}
										if(obj.length>4 && obj[4]!=null){
											employeeName =	employeeName +" "+ (String)obj[4];
										}%>
										<td><%=title+" "+employeeName%></td>
									<%	if(obj.length>5 && obj[5]!=null){%>
											<td><%=obj[5].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.length>18 && obj[18]!=null && !obj[18].equals("a")){	
											matDes	=	util.getIDFromDesc("materialServiceSpId","materialDesc","MsMatServiceHeaderSpTbl",obj[18].toString());%>
											<td><%=matDes%></td>
									<%	}else if(obj.length>8 && obj[8]!=null){%>
											<td><%=obj[8].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.length>9 && obj[9]!=null){%>
											<td align="center"><%=obj[9].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.length>10 && obj[10]!=null){%>
											<td><%=sdfDateTime.format((Date)obj[10])%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.length>11 && obj[11]!=null){%>
											<td><%=obj[11].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.length>12 && obj[12]!=null){%> 
											<td><%=obj[12].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.length>13 && obj[13]!=null){%>
											<td><%=sdfDateTime.format((Date)obj[13])%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.length>14 && obj[14]!=null){%>
											<td><%=obj[14].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>15 && obj[15]!=null){%>
											<td><%=obj[15].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>16 && obj[16]!=null){%>
											<td><%=sdf.format((Date)obj[16])%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>17 && obj[17]!=null){
											String amt	=	df.format(obj[17]).toString();
									%>
											<td align="right"><%=amt%></td>
									<%	}else{%>
											<td align="right">0.00</td>
									<%	}if( obj[18]!=null && obj[8]!=null){
									 
									      String matDes1	=	util.getIDFromDesc("materialServiceSpId","materialDesc","MsMatServiceHeaderSpTbl",obj[18].toString());
											if(matDes1.equals(obj[8].toString()) ){
											
											
											}else{
											
											}
									%>
											<td align="center">Y</td>
									<%	}else{%>
											<td align="center">N</td>
									<%	}%>
										
										
									</tr>
						<% 		}%>
						
								<tfoot>
									<tr>
										<td></td>
										<td></td>
										<td></td>
										<td></td>
										<td></td>
										<td></td>
										<td></td>
										<td></td>
										<td></td>
										<td></td>
										<td></td>
										<td></td>
										<td></td>
										<td></td>
										<td></td>
										<td align="right"><b>Total:</b></td></td>
										<td id="dailyTot4" style="font-weight:bold;" align="right"></td>
										<td></td>
									</tr>
								</tfoot>
						<%	} %>
						</tbody>
					</table>
					<table id="GRNDisapprovalItemsReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No</th>
								<th>GRN Id</th>
								<th>GRN Date</th>
								<th>Invoice No</th>
								<th>Vendor</th>
								<th>Material Group</th>
								<th>Drug Id</th>
								<th>Drug Name</th>
								<th>Batch No</th>
								<th>Tot Qty</th>
								<th>Costing Price</th>
								<th>Amt Without GST</th>
								<th>Disc Amt</th>
								<th>Tot Amt</th>
								<th>MRP</th>
								<th>Expiry Date</th>
								<th>Generated By</th>
								<th>Store</th>
							</tr>
						</thead>
						<tbody>
						<%	if(reportCategory!=null && reportCategory.equals("GRNDisapprovalItemsReport") && list!=null && list.size()>0){ 
								for (int i = 0; i < size; i++){
									Object[] obj	=	(Object[])list.get(i);	%>
									<tr>
										<!-- S.No -->
										<td align="left"><%= i + 1 %></td>
										<!-- GRN Id -->
										<td><%= (obj.length > 0 && obj[0]!=null) ? obj[0].toString() : "" %></td>
										<!-- GRN Date -->
										<td><%= (obj.length > 1 && obj[1]!=null) ? sdfDateTime.format((Date)obj[1]) : "" %></td>
										<!-- Invoice No -->
										<td><%= (obj.length > 2 && obj[2]!=null) ? obj[2].toString() : "" %></td>
										<!-- Vendor -->
										<td><%= (obj.length > 3 && obj[3]!=null) ? obj[3].toString() : "" %></td>
										<!-- Material Group -->
										<td><%= (obj.length > 4 && obj[4]!=null) ? obj[4].toString() : "" %></td>
										<!-- Drug Id -->
										<td><%= (obj.length > 5 && obj[5]!=null) ? obj[5].toString() : "" %></td>
										<!-- Drug Name -->
										<td><%= (obj.length > 6 && obj[6]!=null) ? obj[6].toString() : "" %></td>
										<!-- Batch No -->
										<td><%= (obj.length > 7 && obj[7]!=null) ? obj[7].toString() : "" %></td>
										<!-- Tot Qty -->
										<td><%= (obj.length > 9 && obj[9]!=null) ? obj[9].toString() : "" %></td>
										<!-- Costing Price -->
										<td><%= (obj.length > 10 && obj[10]!=null) ? obj[10].toString() : "" %></td>
										<!-- Amt Without GST -->
										<td><%= (obj.length > 11 && obj[11]!=null) ? obj[11].toString() : "" %></td>
										<!-- Disc Amt -->
										<td><%= (obj.length > 12 && obj[12]!=null) ? obj[12].toString() : "" %></td>
										<!-- Tot Amt -->
										<td><%= (obj.length > 13 && obj[13]!=null) ? obj[13].toString() : "" %></td>
										<!-- MRP -->
										<td><%= (obj.length > 14 && obj[14]!=null) ? obj[14].toString() : "" %></td>
										<!-- Expiry Date -->
										<td><%= (obj.length > 8 && obj[8]!=null) ? sdf.format((Date)obj[8]) : "" %></td>
										<!-- Generated By -->
										<td><%= (obj.length > 15 && obj[15]!=null) ? obj[15].toString() : "" %></td>
										<!-- Store -->
										<td><%= (obj.length > 16 && obj[16]!=null) ? obj[16].toString() : "" %></td>
										<!-- Location -->
										<td><%= (obj.length > 17 && obj[17]!=null) ? obj[17].toString() : "" %></td>
									</tr>
						<% 		}
							} %>	 
						
						</tbody>
						<tfoot><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td align="right"><b>Total:</b></td><td id="qtyReceived"></td><td id="amount"></td><td id="grossAmount"></td><td id="discountAmt"></td><td id="netAmt"></td><td id="mrp"></td><td></td><td></td><td></td><td></td></tfoot>
					</table>
					
					<table id="opdDrugsPendingTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No</th>
								<th>Patient ID</th>
								<th>Patient Name</th>
								<th>Practitioner</th>
								<th>Department</th>
								<th>Pending Drug</th>
								<th>Quantity</th>
								<th>Date</th>
							</tr>
						</thead>
						<tbody>
						<%	if(reportCategory!=null && reportCategory.equals("opdDrugsPending") && list!=null && list.size()>0){ 
								for (int i = 0; i < size; i++){
									Object[] obj	=	(Object[])list.get(i);	%>
									<tr>
									<%	if(obj!=null){%>
											<td align="center"><%=i+1%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.length>0 && obj[0]!=null){%>
											<td><%=obj[0].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										String patientName	=	"";
										if(obj.length>1 && obj[1]!=null){
											patientName = (String) obj[1];
										}
										if(obj.length>2 && obj[2]!=null){
											patientName	=	patientName +" "+ (String)obj[2];
										}%>
										<td><%=patientName%></td>
									<%	String employeeName	=	"";
										String title		=	"";
										if(obj.length>9 && obj[9]!=null){
											title = (String) obj[9];
										}
										if(obj.length>3 && obj[3]!=null){
											employeeName = (String) obj[3];
										}
										if(obj.length>4 && obj[4]!=null){
											employeeName =	employeeName +" "+ (String)obj[4];
										}%>
										<td><%=title+" "+employeeName%></td>
									<%	if(obj.length>5 && obj[5]!=null){%>
											<td><%=obj[5].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.length>6 && obj[6]!=null){%>
											<td><%=obj[6].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.length>7 && obj[7]!=null){%>
											<td align="center"><%=obj[7].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.length>8 && obj[8]!=null){%>
											<td><%=sdf.format((Date)obj[8])%></td>
									<%	}else{%>
											<td></td>
									<%	}	%>
									</tr>
						<% 		}%>
						       <tfoot>
									<tr>
										<td></td>
										<td></td>
										<td></td>
										<td></td>
										<td></td>
										<td align="right"><b>Total Qty : </b></td>
										<td id="totAmt" style="font-weight:bold;" align="right"></td>
										
										<td></td>
									</tr>
								</tfoot>
							<% } %>
						</tbody>
					</table>
					
					<table id="ipdDrugsPendingTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No</th>
								<th>Patient ID</th>
								<th>Patient Name</th>
								<th>Nursing Station(code)</th>
								<th>Floor</th>
								<th>Practitioner</th>
								<th>Department</th>
								<th>Pending Drug</th>
								<th>Quantity</th>
								<th>Date</th>
							</tr>
						</thead>
						<tbody>
						<%  if(reportCategory!=null && reportCategory.equals("ipdDrugsPending") && list!=null && list.size()>0){ 
							 	for (int i = 0; i < size;i++){
									Object[] obj	=	(Object[])list.get(i);	%>
									<tr>
									<%	if(obj!=null){%>
											<td align="center"><%=i+1%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.length>0 && obj[0]!=null){%>
											<td><%=obj[0].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										String patientName	=	"";
										if(obj.length>1 && obj[1]!=null){
											patientName = (String) obj[1];
										}
										if(obj.length>2 && obj[2]!=null){
											patientName	=	patientName +" "+ (String)obj[2];
										}%>
										<td><%=patientName%></td>
									<%	if(obj.length>6 && obj[6]!=null){%>
											<td align="center"><%=obj[6].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.length>7 && obj[7]!=null){%>
											<td align="center"><%=obj[7].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										String employeeName	=	"";
										String title		=	"";
										if(obj.length>11 && obj[11]!=null){
											title = (String) obj[11];
										}
										if(obj.length>3 && obj[3]!=null){
											employeeName = (String) obj[3];
										}
										if(obj.length>4 && obj[4]!=null){
											employeeName =	employeeName +" "+ (String)obj[4];
										}%>
										<td><%=title+" "+employeeName%></td>
									<%	if(obj.length>5 && obj[5]!=null){%>
											<td><%=obj[5].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.length>8 && obj[8]!=null){%>
											<td><%=obj[8].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.length>9 && obj[9]!=null){%>
											<td align="center"><%=obj[9].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.length>10 && obj[10]!=null){%>
											<td><%=sdf.format((Date)obj[10])%></td>
									<%	}else{%>
											<td></td>
									<%	}	%>
									</tr>
						<% 		}
							} %>
						</tbody>
					</table>
									
					<table id="opdDiscountSalesReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No</th>
								<th>Patient ID</th>
								<th>Patient Name</th>
								<th>Practitioner</th>
								<th>Department</th>
								<th>Bill Number</th>
								<th>Total Amount (Rs.)</th>
								<th>Disc. Amount (Rs.)</th>
								<th>Reason</th>
								<th>Date</th>
								<th>User Name</th>
							</tr>
						</thead>
						<tbody>
						<%  if(reportCategory!=null && reportCategory.equals("opdDiscountSalesReport") && list!=null && list.size()>0){ 
								for (int i = 0; i < size; i++){
									Object[] obj	=	(Object[])list.get(i);	%>
									<tr>
									<%	if(obj!=null){%>
											<td align="center"><%=i+1%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.length>0 && obj[0]!=null){%>
											<td><%=obj[0].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										String patientName	=	"";
										if(obj.length>1 && obj[1]!=null){
											patientName = (String) obj[1];
										}
										if(obj.length>2 && obj[2]!=null){
											patientName	=	patientName +" "+ (String)obj[2];
										}%>
										<td><%=patientName%></td>
									<%	String employeeName	=	"";
										String title	=	"";
										if(obj.length>12 && obj[12]!=null){
											title = (String) obj[12];
										}
										if(obj.length>3 && obj[3]!=null){
											employeeName = (String) obj[3];
										}
										if(obj.length>4 && obj[4]!=null){
											employeeName =	employeeName +" "+ (String)obj[4];
										}%>
										<td><%=title+" "+employeeName%></td>
									<%	if(obj.length>5 && obj[5]!=null){%>
											<td><%=obj[5].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.length>6 && obj[6]!=null){%>
											<td><%=obj[6].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.length>7 && obj[7]!=null){
											String	totAmt	=	df.format(obj[7]).toString();
										%>
											<td align="right"><%=totAmt%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.length>8 && obj[8]!=null){
											String	disAmt	=	df.format(obj[8]).toString();
										%>
											<td align="right"><%=disAmt%></td>
									<%	}else{%>
											<td>0</td>
									<%	}
										if(obj.length>9 && obj[9]!=null){%>
											<td><%=obj[9].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.length>10 && obj[10]!=null){%>
											<td><%=sdf.format((Date)obj[10])%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.length>11 && obj[11]!=null){%>
											<td><%=obj[11].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}%>
									</tr>
						<% 		}%>
								<tfoot>
									<tr>
										<td></td>
										<td></td>
										<td></td>
										<td></td>
										<td></td>
										<td><b>TotalAmount</b></td>
										<td id="totAmt" style="font-weight:bold;" align="right"></td>
										<td id="totDisAmt" style="font-weight:bold;" align="right"></td>
										<td></td>
										<td></td>
										<td></td>
									</tr>
								</tfoot>
						<%	} %>
						</tbody>
					</table>
					
					<table id="retailDiscountSalesReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No</th>
								<th>Patient ID</th>
								<th>Patient Name</th>
								<th>Bill Number</th>
								<th>Total Amount (Rs.)</th>
								<th>Disc. Amount (Rs.)</th>
								<th>Reason</th>
								<th>Date</th>
								<th>User Name</th>
							</tr>
						</thead>
						<tbody>
						<%  if(reportCategory!=null && reportCategory.equals("retailDiscountSalesReport") && list!=null && list.size()>0){ 
								for (int i = 0; i < size; i++){
									Object[] obj	=	(Object[])list.get(i);	%>
									<tr>
									<%	if(obj!=null){%>
											<td align="center"><%=i+1%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.length>0 && obj[0]!=null){%>
											<td><%=obj[0].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										String patientName	=	"";
										if(obj.length>1 && obj[1]!=null){
											patientName = (String) obj[1];
										}
										if(obj.length>2 && obj[2]!=null){
											patientName	=	patientName +" "+ (String)obj[2];
										}%>
										<td><%=patientName%></td>
									<%	if(obj.length>3 && obj[3]!=null){%>
											<td><%=obj[3].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.length>4 && obj[4]!=null){
											String	totAmt	=	df.format(obj[4]).toString();
										%>
											<td align="right"><%=totAmt%></td>
									<%	}else{%>
											<td align="right">0.00</td>
									<%	}
										if(obj.length>5 && obj[5]!=null){
											String	disAmt	=	df.format(obj[5]).toString();
										%>
											<td align="right"><%=disAmt%></td>
									<%	}else{%>
											<td align="right">0.00</td>
									<%	}
										if(obj.length>6 && obj[6]!=null){%>
											<td><%=obj[6].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.length>7 && obj[7]!=null){%>
											<td><%=sdf.format((Date)obj[7])%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.length>8 && obj[8]!=null){%>
											<td><%=obj[8].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}%>
									</tr>
						<% 		}%>
								<tfoot>
									<tr>
										<td></td>
										<td></td>
										<td></td>
										<td><b>TotalAmount</b></td>
										<td id="totAmt1" style="font-weight:bold;" align="right"></td>
										<td id="totDisAmt1" style="font-weight:bold;" align="right"></td>
										<td></td>
										<td></td>
										<td></td>
									</tr>
								</tfoot>
						<%	} %>
						</tbody>
					</table>
					
					<table id="retailSalesReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No</th>
								<th>Patient ID</th>
								<th>Patient Name</th>
								<th>Mobile</th>
								<th>Practitioner</th>
								<th>Bill Number</th>
								<th>Total Amount (Rs.)</th>
								<th>Payment Mode</th>
								<th>Generated By</th>
								<th>Date/Time</th>
							</tr>
						</thead>
						<tbody>
						<%  if(reportCategory!=null && reportCategory.equals("retailSalesReport") && list!=null && list.size()>0){ 
								for (int i = 0; i < size; i++){
									Object[] obj	=	(Object[])list.get(i);	%>
									<tr>
									<%	if(obj!=null){%>
											<td align="center"><%=i+1%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.length>0 && obj[0]!=null){%>
											<td><%=obj[0].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										String patientName	=	"";
										if(obj.length>1 && obj[1]!=null){
											patientName = (String) obj[1];
										}
										if(obj.length>2 && obj[2]!=null){
											patientName	=	patientName +" "+ (String)obj[2];
										}%>
										<td><%=patientName%></td>
									<%	if(obj.length>7 && obj[7]!=null){%>
											<td><%=obj[7].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.length>3 && obj[3]!=null){%>
											<td><%=obj[3].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.length>4 && obj[4]!=null){%>
											<td><%=obj[4].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.length>5 && obj[5]!=null){
											String	totAmt	=	df.format(obj[5]).toString();
										%>
											<td align="right"><%=totAmt%></td>
									<%	}else{%>
											<td align="right">0.00</td>
									<%	}
										if(obj.length>9 && obj[9]!=null){%>
										
											<td><%=obj[9].toString()%></td>
									<%	}else{
									String payMode="";
									MultiModePaymentDetailsTbl pdtbl =(MultiModePaymentDetailsTbl)util.getObjectWithOneResult("MultiModePaymentDetailsTbl", "paymentDetailsTbl.patientPaymentHeaderTbl.billNo", obj[4].toString(), 0, 0);
									if(pdtbl!=null && !pdtbl.equals("")){
										payMode=pdtbl.getMasterPaymentModeTbl().getPaymentModeDesc();
									}
									if(payMode!=null && !payMode.equals("")){%>
										<td><%=payMode%></td>
									<%}else{%>
										<td></td>
									<%}
									}
										if(obj.length>8 && obj[8]!=null){%>
											<td><%=obj[8].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.length>6 && obj[6]!=null){%>
											<td><%=sdfDateTime1.format((Date)obj[6])%></td>
									<%	}else{%>
											<td></td>
									<%	}	%>
									</tr>
						<% 		}%>
								<tfoot>
									<tr>
										<td></td>
										<td></td>
										<td></td>
										<td></td>
										<td></td>
										<td><b>TotalAmount</b></td>
										<td id="retailTot" style="font-weight:bold;" align="right"></td>
										<td></td>
										<td></td>
										<td></td>
									</tr>
								</tfoot>
						<%	} %>
							
						</tbody>
					</table>
					<table id="retailPrescriptionReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No</th>
								<th>Patient ID</th>
								<th>Patient Name</th>
								<th>Mobile</th>
								<th>Practitioner</th>
								<th>Material Description</th>
								<th>Generic Name</th>
								<th>Quantity</th>
								<th>Batch No</th>
								<th>Bill Number</th>
								<th>Total Amount (Rs.)</th>
								<th>Date</th>
							</tr>
						</thead>
						<tbody>
						<%  if(reportCategory!=null && reportCategory.equals("retailPrescriptionReport") && list!=null && list.size()>0){ 
								for (int i = 0; i < size; i++){
									Object[] obj	=	(Object[])list.get(i);	%>
									<tr>
									<%	if(obj!=null){%>
											<td align="center"><%=i+1%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.length>0 && obj[0]!=null){%>
											<td><%=obj[0].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										String patientName	=	"";
										if(obj.length>1 && obj[1]!=null){
											patientName = (String) obj[1];
										}
										if(obj.length>2 && obj[2]!=null){
											patientName	=	patientName +" "+ (String)obj[2];
										}%>
										<td><%=patientName%></td>
									<%	if(obj.length>3 && obj[3]!=null){%>
											<td><%=obj[3].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.length>4 && obj[4]!=null){%>
											<td><%=obj[4].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.length>5 && obj[5]!=null){%>
											<td><%=obj[5].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.length>6 && obj[6]!=null){%>
											<td><%=obj[6].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.length>11 && obj[11]!=null){%>
											<td><%=obj[11].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.length>7 && obj[7]!=null){%>
											<td><%=obj[7].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.length>8 && obj[8]!=null){%>
											<td><%=obj[8].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.length>9 && obj[9]!=null){
											String	totAmt	=	df.format(obj[9]).toString();
										%>
											<td align="right"><%=totAmt%></td>
									<%	}else{%>
											<td align="right">0.00</td>
									<%	}
										if(obj.length>10 && obj[10]!=null){%>
											<td><%=sdf.format((Date)obj[10])%></td>
									<%	}else{%>
											<td></td>
									<%	}	%>
									</tr>
						<% 		}%>
								<tfoot>
									<tr>
										<td></td>
										<td></td>
										<td></td>
										<td></td>
										<td></td>
										<td></td>
										<td></td>
										<td></td>
										<td></td>
										<td><b>TotalAmount</b></td>
										<td id="retailTot1" style="font-weight:bold;" align="right"></td>
										<td></td>
									</tr>
								</tfoot>
						<%	} %>
							
						</tbody>
					</table>
					
					<table id="opdRetailReturnsBillReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No</th>
								<th>Patient ID</th>
								<th>Patient Name</th>
								<th>Bill No</th>
								<th>Total Amount (Rs.)</th>
								<th>Date</th>
								<th>User Name</th>
							</tr>
						</thead>
						<tbody>
						<%  if(reportCategory!=null && reportCategory.equals("opdRetailReturnsBillReport") && list!=null && list.size()>0){ 
								for (int i = 0; i <size; i++){
									Object[] obj	=	(Object[])list.get(i);	%>
									<tr>
									<%	if(obj!=null){%>
											<td align="center"><%=i+1%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.length>0 && obj[0]!=null){%>
											<td><%=obj[0].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										String patientName	=	"";
										if(obj.length>1 && obj[1]!=null){
											patientName = (String) obj[1];
										}
										if(obj.length>2 && obj[2]!=null){
											patientName	=	patientName +" "+ (String)obj[2];
										}%>
										<td><%=patientName%></td>
									<%	if(obj.length>3 && obj[3]!=null){%>
											<td><%=obj[3].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.length>4 && obj[4]!=null){
											String totAmt	=	df.format(obj[4]).toString();
										%>
											<td align="right"><%=totAmt%></td>
									<%	}else{%>
											<td align="right">0.00</td>
									<%	}
										if(obj.length>5 && obj[5]!=null){%>
											<td><%=sdf.format((Date)obj[5])%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.length>6 && obj[6]!=null){%>
											<td><%=obj[6].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}%>
									</tr>
						<% 		} %>
								<tfoot>
									<tr>
										<td></td>
										<td></td>
										<td></td>
										<td><b>TotalAmount</b></td>
										<td id="opdReturnTot" style="font-weight:bold;" align="right"></td>
										<td></td>
										<td></td>
									</tr>
								</tfoot>
						<%	} %>
							
						</tbody>
					</table>
					
					<table id="opdRetailReturnsDrugReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No</th>
								<th>Patient ID</th>
								<th>Patient Name</th>
								<th>Bill No</th>
								<th>Total Amount (Rs.)</th>
								<th>Reason</th>
								<th>Date</th>
								<th>User Name</th>
							</tr>
						</thead>
						<tbody>
						<%  if(reportCategory!=null && reportCategory.equals("opdRetailReturnsDrugReport") && list!=null && list.size()>0){ 
								for (int i = 0; i < size; i++){
									Object[] obj	=	(Object[])list.get(i);	%>
									<tr>
									<%	if(obj!=null){%>
											<td align="center"><%=i+1%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.length>0 && obj[0]!=null){%>
											<td><%=obj[0].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										String patientName	=	"";
										if(obj.length>1 && obj[1]!=null){
											patientName = (String) obj[1];
										}
										if(obj.length>2 && obj[2]!=null){
											patientName	=	patientName +" "+ (String)obj[2];
										}%>
										<td><%=patientName%></td>
									<%	if(obj.length>3 && obj[3]!=null){%>
											<td><%=obj[3].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.length>4 && obj[4]!=null){
											String totAmt	=	df.format(obj[4]).toString();
										%>
											<td align="right"><%=totAmt%></td>
									<%	}else{%>
											<td align="right">0.00</td>
									<%	}
										if(obj.length>5 && obj[5]!=null){%>
											<td><%=obj[5].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.length>6 && obj[6]!=null){%>
											<td><%=sdf.format((Date)obj[6])%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.length>7 && obj[7]!=null){%>
											<td><%=obj[7].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
									%>
									</tr>
						<% 		}%>
								<tfoot>
									<tr>
										<td></td>
										<td></td>
										<td></td>
										<td><b>TotalAmount</b></td>
										<td id="opdReturnTot1" style="font-weight:bold;" align="right"></td>
										<td></td>
										<td></td>
										<td></td>
									</tr>
								</tfoot>
						<%	} %>
							
						</tbody>
					</table>
					
					<table id="ipdRetailReturnsDrugReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No</th>
								<th>Patient ID</th>
								<th>Patient Name</th>
								<th>Material Description</th>
								<th>Nursing Station(code)</th>
								<th>Floor</th>
								<th>Return Quantity</th>
								<th>Total Amount (Rs.)</th>
								<th>Return Date&Time</th>
							</tr>
						</thead>
						<tbody>
						<%  if(reportCategory!=null && reportCategory.equals("ipdRetailReturnsDrugReport") && list!=null && list.size()>0){ 
								for (int i = 0; i < size; i++){
									Object[] obj	=	(Object[])list.get(i);	%>
									<tr>
									<%	if(obj!=null){%>
											<td align="center"><%=i+1%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.length>0 && obj[0]!=null){%>
											<td><%=obj[0].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										String patientName	=	"";
										if(obj.length>1 && obj[1]!=null){
											patientName = (String) obj[1];
										}
										if(obj.length>2 && obj[2]!=null){
											patientName	=	patientName +" "+ (String)obj[2];
										}%>
										<td><%=patientName%></td>
									<%	if(obj.length>3 && obj[3]!=null){%>
											<td><%=obj[3].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.length>4 && obj[4]!=null){%>
											<td align="center"><%=obj[4].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.length>5 && obj[5]!=null){%>
											<td align="center"><%=obj[5].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.length>6 && obj[6]!=null){%>
											<td align="center"><%=obj[6].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.length>7 && obj[7]!=null){
											String amt	=	df.format(obj[7]).toString();
										%>
											<td align="right"><%=amt%></td>
									<%	}else{%>
											<td align="right">0.00</td>
									<%	}
										if(obj.length>8 && obj[8]!=null){%>
											<td align="center"><%=sdfDateTime.format((Date)obj[8]) %></td>
									<%	}else{%>
											<td></td>
									<%	} %>
									</tr>
						<% 		}%>
								<tfoot>
									<tr>
										<td></td>
										<td></td>
										<td></td>
										<td></td>
										<td></td>
										<td></td>
										<td><b>TotalAmount</b></td>
										<td id="ipdReturnTot" style="font-weight:bold;" align="right"></td>
										<td></td>
									</tr>
								</tfoot>
						<%	} %>
						</tbody>
					</table>
					<table id="grnreportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th style="min-width: 70px;">PURCHASE ORDER DATE</th>
								<th>PURCHASE NUMBER</th>
								<th>CHALLAN</th>
								<th>VENDOR</th>
								<th>Material Group</th>
								<th>DRUG ID</th>
								<th>DRUG NAME</th>
								<th>GRN</th>
								<th style="min-width: 70px;">GRN DATE</th>
								<th>BATCH NO</th>
								<th style="min-width: 70px;">EXPIRY DATE</th>
								<th>QUANTITY</th>
								<th>COSTING PRICE</th>
								<th>DISCOUNT AMOUNT</th>
								<th>AMOUNT WITH OUT VAT</th>
								<th>VAT PERCENTAGE</th>
								<th>VAT AMOUNT</th>
								<th style="display:none">SERVICE TAX PERCENTAGE</th>
							    <th style="display:none">SERVICE TAX AMOUNT</th> 
								<th>TOTAL AMOUNT</th>
								<th>MRP</th>
								<th>GENERATED BY</th>
								<th>STORE</th>
							</tr>
						</thead>
						<tbody>
							<% if(reportCategory!=null && reportCategory.equals("GRNReport") && list!=null && list.size()>0){ 
								for (int i = 0; i < list.size(); i++){
									Object[] obj	=	(Object[])list.get(i);	%>
									<tr>
								<%	if(obj.length>0 && obj[0]!=null){%>						
										<td ><%=obj[0].toString() %></td>
								<%  }else{%>
										<td></td>
								<%  }if(obj.length>1 && obj[1]!=null){%>
										<td><%=obj[1].toString() %></td>
								<%  }else{%>
										<td></td>
								<%  }if(obj.length>2 && obj[2]!=null){%>						
										<td ><%=obj[2].toString() %></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>3 && obj[3]!=null){%>						
										<td ><%=obj[3].toString() %></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>20 && obj[20]!=null){%>						
										<td ><%=obj[20].toString() %></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>4 && obj[4]!=null){%>						
										<td ><%=obj[4].toString() %></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>5 && obj[5]!=null){%>						
										<td ><%=obj[5].toString() %></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>6 && obj[6]!=null){%>						
										<td ><%=obj[6].toString() %></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>7 && obj[7]!=null){%>						
										<td ><%=obj[7].toString() %></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>8 && obj[8]!=null){%>						
										<td ><%=obj[8].toString() %></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>9 && obj[9]!=null){%>						
										<td ><%=obj[9].toString() %></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>10 && obj[10]!=null){%>						
										<td ><%=obj[10].toString() %></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>11 && obj[11]!=null){%>						
										<td ><%=obj[11].toString() %></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>12 && obj[12]!=null){%>						
										<td ><%=obj[12].toString() %></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>13 && obj[13]!=null){%>						
										<td ><%=obj[13].toString() %></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>14 && obj[14]!=null){%>						
										<td ><%=obj[14].toString() %></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>15 && obj[15]!=null){%>						
										<td ><%=obj[15].toString() %></td>
								<%  }else{ %>
										<td></td>
										<%  }if(obj.length>17 && obj[17]!=null){%>						
										<td ><%=obj[17].toString() %></td>
								<%  }else{ %>
										<td></td>
								 <%  }if(obj.length>16 && obj[16]!=null){%>						
										<td ><%=obj[16].toString() %></td>
								<%  }else{ %>
										<td></td>
								
								<%  }if(obj.length>18 && obj[18]!=null){%>						
										<td ><%=obj[18].toString() %></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>19 && obj[19]!=null){%>						
										<td ><%=obj[19].toString() %></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>20 && obj[20]!=null){%>						
										<td ><%=obj[20].toString() %></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>21 && obj[21]!=null){%>						
										<td ><%=obj[21].toString() %></td>
								<%  }else{ %>
										<td></td>
								<%  }%>
								</tr>
								<%  }%>
								
								<%	} %>
							
						</tbody>
						<tfoot><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td align="right"><b>Total:</b></td>
						<td id="costAmount"></td><td id="discAmount"></td><td id="amtWithVat"></td><td id="vatPerc"></td>
						<td id="vatAmount"></td>
					    <td id="servPerc"></td> 
						<td id="servAmount"></td>
						<td id="totAmount"></td>
						<td id="mrp"></td><td></td><td></td></tfoot>
					</table>
					<table id="grnreportWithGstTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>PURCHASE ORDER DATE</th>
								<th>PURCHASE NUMBER</th>
								<th>CHALLAN</th>
								<th>VENDOR</th>
								<th>MATERIAL GROUP</th>
								<th>VENDOR GST NUMBER</th>
								<th>DRUG ID</th>
								<th>DRUG NAME</th>
								<th>GRN</th>
								<th>GRN DATE</th>
								<th>BATCH NO</th>
								<th>EXPIRY DATE</th>
								<th>QUANTITY</th>
								<th>COSTING PRICE</th>
								<th>AMOUNT WITH OUT GST</th>
								<th>DISCOUNT AMOUNT</th>
								<th>CGST PERCENTAGE</th>
								<th>CGST AMOUNT</th>
								<th>SGST PERCENTAGE</th>
								<th>SGST AMOUNT</th>
								<th>IGST PERCENTAGE</th>
								<th>IGST AMOUNT</th>
								<th>TOTAL AMOUNT</th>
								<th>MRP</th>
								<th>GENERATED BY</th>
								<th>STORE</th>
							</tr>
						</thead>
						<tbody>
							<% if(reportCategory!=null && reportCategory.equals("GRNReportWithGst") && list!=null && list.size()>0){ 
								for (int i = 0; i < list.size(); i++){
									Object[] obj	=	(Object[])list.get(i);	%>
									<tr>
								<%	if(obj.length>0 && obj[0]!=null){%>		<!-- v_document_date-->				
										<td ><%=obj[0].toString() %></td>
								<%  }else{%>
										<td></td>
								<%  }if(obj.length>1 && obj[1]!=null){%>    <!-- v_po_id-->		
										<td><%=obj[1].toString() %></td>
								<%  }else{%>
										<td></td>
								<%  }if(obj.length>2 && obj[2]!=null){%>		<!-- v_invoice_no-->						
										<td ><%=obj[2].toString() %></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>3 && obj[3]!=null){%>		<!-- v_vendor_desc-->						
										<td ><%=obj[3].toString() %></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>25 && obj[25]!=null){%>		<!-- v_material_group_sp_desc-->		
										<td ><%=obj[25].toString() %></td> 
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>4 && obj[4]!=null){%>			<!-- v_vendor_GST_number-->					
										<td ><%=obj[4].toString() %></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>5 && obj[5]!=null){%>			<!-- v_material_service_sp_id-->					
										<td ><%=obj[5].toString() %></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>6 && obj[6]!=null){%>			<!-- v_material_desc-->					
										<td ><%=obj[6].toString() %></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>7 && obj[7]!=null){%>			<!-- v_grn_no-->					
										<td ><%=obj[7].toString() %></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>8 && obj[8]!=null){%>			<!-- v_generated_date-->					
										<td ><%=sdf.format((Date)obj[8])%></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>9 && obj[9]!=null){%>			<!-- v_batch_no-->					
										<td ><%=obj[9].toString() %></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>10 && obj[10]!=null){%>				<!-- v_expiry_date-->				
										<td ><%=sdf.format((Date)obj[10]) %></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>11 && obj[11]!=null){%>				<!-- v_quantity-->				
										<td ><%=obj[11].toString() %></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>12 && obj[12]!=null){%>					<!-- v_costing_price-->				
										<td ><%=obj[12].toString() %></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>14 && obj[14]!=null){%>					<!-- v_amount_without_gst-->				
										<td ><%=obj[14].toString() %></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>13 && obj[13]!=null){%>					<!-- v_discount_amt-->				
										<td ><%=obj[13].toString() %></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>18 && obj[18]!=null){%>						<!-- v_cgst_percentage-->			
										<td ><%=obj[18].toString() %></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>15 && obj[15]!=null){%>						<!-- v_total_cgst_amt-->		
										<td ><%=obj[15].toString() %></td>
								<%  }else{ %>
										<td></td>
								 <%  }if(obj.length>19 && obj[19]!=null){%>						<!-- v_sgst_percentage-->	
										<td ><%=obj[19].toString() %></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>16 && obj[16]!=null){%>						<!-- v_total_sgst_amt-->	
										<td ><%=obj[16].toString() %></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>20 && obj[20]!=null){%>						<!-- v_igst_percentage-->	
										<td ><%=obj[20].toString() %></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>17 && obj[17]!=null){%>						<!-- v_total_igst_amt-->	
										<td ><%=obj[17].toString() %></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>21 && obj[21]!=null){%>						<!-- v_total_amount-->	
										<td ><%=obj[21].toString() %></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>22 && obj[22]!=null){%>						<!-- v_mrp-->	
										<td ><%=obj[22].toString() %></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>23 && obj[23]!=null){%>						<!-- v_generated_by-->	
										<td ><%=obj[23].toString() %></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>24 && obj[24]!=null){%>						<!-- v_store-->	
										<td ><%=obj[24].toString() %></td>
								<%  }else{ %>
										<td></td>
								<%  }%>
								</tr>
								<%  }%>
								
								<%	} %>
							
						</tbody>
						<tfoot>
						<td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td>
						<td></td><td>Grand Total:</td>
						<td id="grnQty"></td>
						<td id="costAmount1"></td>
						<td id="amtWithoutGst"></td>
						<td id="discAmount1"></td><td></td>
						<td id="totCgstAmount"></td><td></td>
						<td id="totSgstAmount"></td><td></td>
						<td id="totIgstAmount"></td>
						<td id="totAmount1"></td>
						<td id="mrp1"></td>
						<td></td><td></td>
						</tfoot>
					</table>
					<table id="materialexpiryreportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>MaterialId</th>
								<th>MaterialName</th>
								<th>BatchNo</th>
								<th>Expiry Date</th>
								<th>Quantity</th>
								<th>Mrp</th>
								<th>Store</th>
								<th>Production Date</th>
								<th>Generated By</th>
								<th>Generated Time</th>
								<th>Invoice No</th>
								<th>GRN No</th>
								<th>Supplier Name</th>
							</tr>
						</thead>
						<tbody>
							<% if(reportCategory!=null && reportCategory.equals("MaterialExpiryReport") && list!=null && list.size()>0){ 
								for (int i = 0; i < list.size(); i++){
									Object[] obj	=	(Object[])list.get(i);	%>
									<tr>
								<%	if(obj.length>0 && obj[0]!=null){%>						
										<td ><%=obj[0].toString() %></td>
								<%  }else{%>
										<td></td>
								<%  }if(obj.length>1 && obj[1]!=null){%>
										<td><%=obj[1].toString() %></td>
								<%  }else{%>
										<td></td>
								<%  }if(obj.length>2 && obj[2]!=null){%>						
										<td ><%=obj[2].toString() %></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>3 && obj[3]!=null){%>						
										<td ><%=sdf.format((Date)obj[3]) %></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>4 && obj[4]!=null){%>						
										<td ><%=obj[4].toString() %></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>5 && obj[5]!=null){%>						
										<td ><%=obj[5].toString() %></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>6 && obj[6]!=null){%>						
										<td ><%=obj[6].toString() %></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>7 && obj[7]!=null){%>						
										<td ><%=sdf.format((Date)obj[7])%></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>8 && obj[8]!=null){%>						
										<td ><%=obj[8].toString()%></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>9 && obj[9]!=null){%>						
										<td ><%=sdf.format((Date)obj[9]) %></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>10 && obj[10]!=null){%>						
										<td ><%=obj[10].toString() %></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>11 && obj[11]!=null){%>						
										<td ><%=obj[11].toString() %></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>12 && obj[12]!=null){%>						
										<td ><%=obj[12].toString() %></td>
								<%  }else{ %>
										<td></td>
								
								<%  }%>
								</tr>
								<%  }%>
								
								<%	} %>
							
						</tbody>
					</table>
					<table id="stockLedgerReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No</th>
								<th>Date</th>
								<th>TRN No.</th>
								<th>Transaction Type</th>
								<th>Particulars</th>
								<th>In Quantity</th>
								<th>Out Qty</th>
								<th>On Hand Stock</th>
							</tr>
						</thead>
						<tbody>
							<% if(reportCategory!=null && reportCategory.equals("StockLedgerReport") && list!=null && list.size()>0){ 
									int j = 1;
									for (int i = 0; i < list.size(); i++){
										Object[] obj	=	(Object[])list.get(i);%>
										<tr><td><%=j%></td>
									<%	if(obj.length>1 && obj[1]!=null){%>
											<td><%=sdfDateTime.format((Date)obj[1]) %></td>
									<%  }else{%>
											<td></td>
									<%  }if(obj.length>2 && obj[2]!=null){%>						
											<td ><%=obj[2].toString() %></td>
									<%  }else{ %>
											<td></td>
									<%  }if(obj.length>4 && obj[4]!=null){%>						
											<td ><%=obj[4].toString() %></td>
									<%  }else{ %>
											<td></td>
									<%  }if(obj.length>3 && obj[3]!=null){%>						
											<td ><%=obj[3].toString() %></td>
									<%  }else{ %>
											<td></td>
									<%  }if(obj.length>5 && obj[5]!=null){%>						
											<td ><%=obj[5].toString() %></td>
									<%  }else{ %>
											<td></td>
									<%  }if(obj.length>6 && obj[6]!=null){%>						
											<td ><%=obj[6].toString() %></td>
									<%  }else{ %>
											<td></td>
									<%  }if(obj.length>7 && obj[7]!=null){%>						
											<td ><%=obj[7].toString()%></td>
									<%  }else{ %>
											<td></td>
									<%  }%>
										</tr>
						<%  		j++;
									}%>
							<%	} %>
							
						</tbody>
					</table>
					
					<%--  start of grn return report   --%>
					
					<table id="grnReturnReportTbl" style="display:none" class="display">
						<thead>											
							<tr>
								<th>GR GI RETURN ID</th>
								<th>PO ID</th>
								<th>Grn Id</th>
								<th>Store Name</th>
								<th>Vendor Name</th>
								<th>Material Service Id</th>
								<th>Material Service Name</th>
								<th>Return Amount</th>
								<th>Reason For Return</th>
								<th>Generated By</th>
								<th>Generated Date:Time</th>
							</tr>
						</thead>
						<tbody>
						<%	if(reportCategory!=null && reportCategory.equals("GrnReturnReport") && list!=null && list.size()>0){ 
								for (int i = 0; i < size; i++){
									Object[] obj	=	(Object[])list.get(i);	%>
									<tr>
										<%	if(obj.length>0 && obj[0]!=null){%>						
												<td ><%=obj[0].toString() %></td>
										<%  }else{%>
												<td></td>
										<%  }if(obj.length>1 && obj[1]!=null){%>
												<td><%=obj[1].toString() %></td>
										<%  }else{%>
												<td></td>
										<%  }if(obj.length>2 && obj[2]!=null){%>						
												<td ><%=obj[2].toString() %></td>
										<%  }else{ %>
												<td></td>
										<%  }if(obj.length>3 && obj[3]!=null){%>						
												<td ><%=obj[3].toString()%></td>
										<%  }else{ %>
												<td></td>
										<%  }if(obj.length>4 && obj[4]!=null){%>						
												<td ><%=obj[4].toString() %></td>
										<%  }else{ %>
												<td></td>
										<%  }if(obj.length>5 && obj[5]!=null){%>						
												<td ><%=obj[5].toString() %></td>
										<%  }else{ %>
												<td></td>
										<%  }if(obj.length>6 && obj[6]!=null){%>						
												<td ><%=obj[6].toString() %></td>
										<%  }else{ %>
												<td></td>
										<%  }if(obj.length>7 && obj[7]!=null){%>						
												<td ><%=obj[7].toString()%></td>
										<%  }else{ %>
												<td></td>
										<%  }if(obj.length>8 && obj[8]!=null){%>						
												<td ><%=obj[8].toString() %></td>
										<%  }else{ %>
												<td></td>
										<%  }if(obj.length>9 && obj[9]!=null){%>						
												<td ><%=obj[9].toString() %></td>
										<%  }else{ %>
												<td></td>
										<%  }if(obj.length>10 && obj[10]!=null){%>						
												<td ><%=sdfDateTime.format((Date)obj[10])%></td>
										<%  }else{ %>
												<td></td>
										<%  }%>
										</tr>
						<% 		}
							} %>
						</tbody>
						<tfoot><td></td><td></td><td></td><td></td><td></td><td></td><td align="right"><b>Total:</b></td><td id="tottAmount"></td><td></td><td></td><td></td></tfoot>
					</table>
					<%--  end of grn return report   --%>
					
					<%--  start of GeneralOrderSalesReport  --%>
					
					
					<table id="generalOrderSalesReportTbl" style="display:none" class="display">
						<thead>											
							<tr>
							    <th>Sno</th>
								<th>PatientId</th>
								<th>Patient Name</th>
								<th>EpisodeId</th>
								<th>Material Service Id</th>
								<th>Material Service Name</th>
								<th>ConfirmedQTY</th>
								<th>MRP</th>
								<th>Total</th>
								<th>BatchNo</th>
								<th>Exp Date</th>
								<th>Generated Date:Time</th>
								<th>Generated By</th>
							</tr>
						</thead>
						<tfoot>
							<tr bgcolor="#02FA17" >
								<td ></td><td></td><td></td><td></td><td></td><td></td><td></td><td align="left" style="font-weight:bold;"><b>GrandTotal</b> </td><td align="center" id="totalAmount" style="font-weight:bold;"></td>
								
							</tr>
						</tfoot>
						<tbody>
						<%	if(reportCategory!=null && reportCategory.equals("GeneralOrderSalesReport") && list!=null && list.size()>0){ 
								int j = 1;
									for (int i = 0; i < list.size(); i++){
										Object[] obj	=	(Object[])list.get(i);%>
										<tr><td><%=j%></td>
										<%	if(obj.length>0 && obj[0]!=null){%>						
												<td ><%=obj[0].toString() %></td>
										<%  }else{%>
												<td></td>
										<%	}
										String patientName	=	"";
										if(obj.length>1 && obj[1]!=null){
											patientName = (String) obj[1];
										}
										if(obj.length>2 && obj[2]!=null){
											patientName	=	patientName +" "+ (String)obj[2];
										}%>
										<td><%=patientName%></td>
										<%  if(obj.length>3 && obj[3]!=null){%>						
												<td ><%=obj[3].toString() %></td>
										<%  }else{ %>
												<td></td>
										<%  }if(obj.length>4 && obj[4]!=null){%>						
												<td ><%=obj[4].toString()%></td>
										<%  }else{ %>
												<td></td>
										<%  }if(obj.length>5 && obj[5]!=null){%>						
												<td ><%=obj[5].toString() %></td>
										<%  }else{ %>
												<td></td>
										<%  }if(obj.length>6 && obj[6]!=null){%>						
												<td ><%=obj[6].toString() %></td>
										<%  }else{ %>
												<td></td>
										<%  }if(obj.length>7 && obj[7]!=null){%>						
												<td ><%=obj[7].toString()%></td>
										<%  }else{ %>
												<td></td>
										<%  }if(obj.length>8 && obj[8]!=null){%>						
												<td ><%=obj[8].toString()%></td>
										<%  }else{ %>
												<td></td>
										<%  }if(obj.length>9 && obj[9]!=null){%>						
												<td ><%=obj[9].toString() %></td>
										<%  }else{ %>
												<td></td>
										<%  }if(obj.length>10 && obj[10]!=null){%>						
												<td ><%=sdfDateTime.format((Date)obj[10])%></td>
										<%  }else{ %>
												<td></td>
										<%  }if(obj.length>11 && obj[11]!=null){%>						
												<td ><%=sdfDateTime.format((Date)obj[11]) %></td>
										<%  }else{ %>
												<td></td>
										<%  }if(obj.length>12 && obj[12]!=null){%>						
												<td ><%=obj[12].toString() %></td>
										<%  }else{ %>
												<td></td>
										<%  }%>
										</tr>
						<%  		j++;
									}
							} %>
						</tbody>
						
					</table>
					<%--  end of GeneralOrderSalesReport   --%>
					<%-- start of grn summary report  --%>
					<table id="grnSummaryReportTbl" style="display:none" class="display">
						<thead>											
							<tr>
								<th>GRN No.</th>
								<th >PO No.</th>
								<th  width="15%">Vendor</th>
								<th >Store</th>
								<th width="8%">Invoice No.</th>
								<th width="8%">Amount (Rs.)</th>
								<th width="15%">Gen By</th>
								<th >Gen Date : Time</th>
							</tr>
						</thead>
						<tbody>
						<%	if(reportCategory!=null && reportCategory.equals("GRNSummaryReport") && list!=null && list.size()>0){ 
								for (int i = 0; i < size; i++){
									Object[] obj	=	(Object[])list.get(i);	%>
									<tr>
										<%	if(obj.length>0 && obj[0]!=null){%>						
												<td ><%=obj[0].toString() %></td>
										<%  }else{%>
												<td></td>
										<%  }if(obj.length>1 && obj[1]!=null){%>
												<td><%=obj[1].toString() %></td>
										<%  }else{%>
												<td></td>
										<%  }if(obj.length>2 && obj[2]!=null){%>
												<td ><%=obj[2].toString() %></td>
										<%  }else{ %>
												<td></td>
										<%  }if(obj.length>3 && obj[3]!=null){%>						
												<td ><%=obj[3].toString()%></td>
										<%  }else{ %>
												<td></td>
										<%  }if(obj.length>4 && obj[4]!=null){%>						
												<td ><%=obj[4].toString() %></td>
										<%  }else{ %>
												<td></td>
										<%  }if(obj.length>5 && obj[5]!=null){%>						
												<td ><%=obj[5].toString() %></td>
										<%  }else{ %>
												<td></td>
										<%  }if(obj.length>6 && obj[6]!=null){%>						
												<td ><%=obj[6].toString() %></td>
										<%  }else{ %>
												<td></td>
										<%  }if(obj.length>7 && obj[7]!=null){%>						
												<td ><%=sdfDateTime.format((Date)obj[7])%></td>
										<%  }else{ %>
												<td></td>										
										<%  }%>
										</tr>
						<% 		}
							} %>
						</tbody>
						<tfoot><td></td><td></td><td></td><td></td><td align="right"><b>Total:</b></td></td><td id="totalAmount"></td><td></td><td></td></tfoot>
					</table>
												
						<%-- end of grn summary report  --%>					
						
						<table id="productInwardOutwardReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<td>S.no</td><th>Material Name</th><th>Transaction No</th><th>Date</th>
								<th>Invoice/Patient Name</th><th>Vendor/Store</th><th>Quantity</th>
								<th>Cost Price</th><th>Amount</th><th>MRP</th>
							</tr>
						</thead>
						<tbody>
							<% if(reportCategory!=null && reportCategory.equals("ProductInwardOutwardReport") && list!=null && list.size()>0){ 
								for (int i = 0; i < list.size(); i++){
									Object[] obj	=	(Object[])list.get(i);	%>
									<tr>
									<td><%=i+1%></td>
								<%	if(obj.length>0 && obj[0]!=null){%>	
										<td ><%=obj[0].toString() %></td>
								<%  }else{%>
										<td></td>
								<%  }if(obj.length>1 && obj[1]!=null){%>
										<td><%=obj[1].toString() %></td>
								<%  }else{%>
										<td></td>
								<%  }if(obj.length>2 && obj[2]!=null){%>						
										<td ><%=obj[2]%></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>3 && obj[3]!=null){%>						
										<td ><%=obj[3].toString() %></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>4 && obj[4]!=null){%>						
										<td ><%=obj[4].toString() %></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>5 && obj[5]!=null){%>						
										<td ><%=obj[5].toString() %></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>6 && obj[6]!=null){%>						
										<td ><%=obj[6].toString() %></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>7 && obj[7]!=null){%>						
										<td ><%=obj[7].toString() %></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>8 && obj[8]!=null){%>						
										<td ><%=obj[8].toString() %></td>
								<%  }else{ %>
										<td></td>
								<%  }%>
								</tr>
								<%  }%>
								
								<%	} %>
								</tbody>
					</table>
					<table id="NonMovableStockReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<td>S.no</td><td>Material Id</td><th>Material Name</th><th>Molecule Desc</th><th>Batch No</th>
								<th>Exp Date</th><th>Quantity</th><th>MRP</th><th>Store Desc</th>
								<th>Total</th><th>Generated Date</th><th>Generated By</th>
							</tr>
						</thead>
						<tbody>
							<% if(reportCategory!=null && reportCategory.equals("NonMovableStockReport") && list!=null && list.size()>0){ 
								for (int i = 0; i < list.size(); i++){
									Object[] obj	=	(Object[])list.get(i);	%>
									<tr>
									<td><%=i+1%></td>
								<%	if(obj.length>0 && obj[0]!=null){%>						
										<td ><%=obj[0].toString() %></td>
								<%  }else{%>
										<td></td>
								<%  }if(obj.length>1 && obj[1]!=null){%>
										<td><%=obj[1].toString() %></td>
								<%  }else{%>
										<td></td>
								<%  }if(obj.length>2 && obj[2]!=null){%>						
										<td ><%=obj[2]%></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>3 && obj[3]!=null){%>						
										<td ><%=obj[3].toString() %></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>4 && obj[4]!=null){%>						
										<td ><%=obj[4].toString() %></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>5 && obj[5]!=null){%>						
										<td ><%=obj[5].toString() %></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>6 && obj[6]!=null){%>						
										<td ><%=obj[6].toString() %></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>7 && obj[7]!=null){%>						
										<td ><%=obj[7].toString() %></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>8 && obj[8]!=null){%>						
										<td ><%=obj[8].toString() %></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>9 && obj[9]!=null){%>						
										<td ><%=obj[9].toString() %></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>10 && obj[10]!=null){%>						
										<td ><%=obj[10].toString() %></td>
								<%  }else{ %>
										<td></td>
								<%  }%>
								</tr>
								<%  }%>
								
								<%	} %>
							
						</tbody>
						<tfoot><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td align="right"><b>Total:</b></td><td id="tottAmountAmnt"></td><td></td><td></td></tfoot>
					</table>
					<table id="itemWiseGoodsIssueReportTbl" style="display:none" class="display">
					<thead>
							<tr>
								<th>S.No</th><th>GIN NO</th><th>To Store</th><th>Item Desc</th><th>Bach No</th><th>Exp date</th>
								<th>Issued Qty</th><th>Total Amount</th><th>Issued Date</th><th>Issued By</th>
							</tr>
						</thead>
						<tbody>
						<%	if(reportCategory!=null && reportCategory.equals("ItemWiseGoodsIssueReport") && list!=null && list.size()>0){ 
								for (int i = 0; i < size; i++){
									Object[] obj	=	(Object[])list.get(i);	%>
									<tr>
									<%	if(obj!=null){%>
											<td align="center"><%=i+1%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj[0]!=null){%>
											<td><%=obj[0].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>1 && obj[1]!=null){%>
											<td align="center"><%=obj[1].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>2 && obj[2]!=null){%>
											<td align="center"><%=obj[2].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.length>3 && obj[3]!=null){%>
											<td align="center"><%=obj[3].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>4 && obj[4]!=null){%>
											<td><%=util.convertDateFormat((Date)obj[4])%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>5 && obj[5]!=null){%>
											<td><%=obj[5].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>6 && obj[6]!=null){%>
											<td><%=df.format(obj[6])%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>7 && obj[7]!=null){	%>
											<td><%=util.convertDateFormat((Date)obj[7])%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>8 && obj[8]!=null){%>
											<td><%=obj[8].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}	%>
										
									</tr>
						<% 		}%>
						<%	} %>
						</tbody>
						<tfoot><td></td><td></td><td></td><td></td><td></td><td></td><td id="issueQty" align="left" style="font-weight:bold;"></td><td id="totIssueAmt" align="left" style="font-weight:bold;">Total</td><td></td></tfoot>
					</table>
					<table id="fastMovableReportTbl" style="display:none" class="display">
						<thead><tr><th>S.No</th><th>Material Id</th><th>Material Desc</th><th>Total Qty</th><th>Store</th></tr></thead>
						<tbody>
							<% if(reportCategory!=null && reportCategory.equals("FastMovableItemReport") && list!=null && list.size()>0){ 
									int j = 1;
									for (int i = 0; i < list.size(); i++){
										Object[] obj	=	(Object[])list.get(i);%>
									<tr>
									<%	if(obj!=null){%>
											<td align="left" width="10%"><%=i+1%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>0 && obj[0]!=null){%>						
											<td align="left" width="20%"><%=obj[0].toString() %></td>
									<%  }else{ %>
											<td></td>
									<%	}if(obj.length>1 && obj[1]!=null){%>
											<td><%=obj[1].toString() %></td>
									<%  }else{%>
											<td></td>
									<%  }if(obj.length>2 && obj[2]!=null){%>						
											<td align="center"><%=obj[2].toString() %></td>
									<%  }else{ %>
											<td></td>
									<%  }if(obj.length>3 && obj[3]!=null){%>						
											<td ><%=obj[3].toString() %></td>
									<%  }else{ %>
											<td></td>
									<% }%>
										</tr>
						    <%  j++;
									}%>
							<%	} %>
							</tbody></table>
					<table id="pharmacySaleReportTbl" style="display:none" class="display">
						<thead><tr><th>S.No</th><th>Petient ID</th><th>Patient Name</th><th>Practitioner</th><th>Store</th><th>Material Name</th><th>Quantity</th><th>Total Amount</th><th>Generic Name</th><th>Batch No</th><th>Nursing Station</th><th>Floor</th><th>Date</th><th>Generated By</th></tr></thead>
						<tbody>
							<% if(reportCategory!=null && reportCategory.equals("PharmacySaleReport") && list!=null && list.size()>0){ 
									int j = 1;
									for (int i = 0; i < list.size(); i++){
										Object[] obj	=	(Object[])list.get(i);%>
									<tr>
										<%	if(obj!=null){%>
												<td align="left"><%=i+1%></td>
										<%	}else{%>
												<td></td>
										<%	}if(obj.length>0 && obj[0]!=null){%>						
												<td align="left"><%=obj[0].toString() %></td>
										<%  }else{ %>
												<td></td>
										<%	}if(obj.length>1 && obj[1]!=null){%>
												<td><%=obj[1].toString() %></td>
										<%  }else{%>
												<td></td>
										<%  }if(obj.length>2 && obj[2]!=null){%>						
												<td align="left"><%=obj[2].toString() %></td>
										<%  }else{ %>
												<td></td>
										<%  }if(obj.length>3 && obj[3]!=null){%>						
												<td ><%=obj[3].toString() %></td>
										<%  }else{ %>
												<td></td>
										<%  }if(obj.length>4 && obj[4]!=null){%>						
												<td ><%=obj[4].toString() %></td>
										<%  }else{ %>
												<td></td>
										<%  }if(obj.length>5 && obj[5]!=null){%>						
												<td ><%=obj[5].toString() %></td>
										<%  }else{ %>
												<td></td>
										<%  }if(obj.length>6 && obj[6]!=null){%>						
												<td ><%=obj[6].toString() %></td>
										<%  }else{ %>
												<td></td>
										<%  }if(obj.length>7 && obj[7]!=null){%>						
												<td ><%=obj[7].toString() %></td>
										<%  }else{ %>
												<td></td>
										<%  }if(obj.length>8 && obj[8]!=null){%>						
												<td ><%=obj[8].toString() %></td>
										<%  }else{ %>
												<td></td>
										<%  }if(obj.length>9 && obj[9]!=null){%>						
												<td ><%=obj[9].toString() %></td>
										<%  }else{ %>
												<td></td>
										<%  }if(obj.length>10 && obj[10]!=null){%>						
												<td ><%=obj[10].toString() %></td>
										<%  }else{ %>
												<td></td>
										<%  }if(obj.length>11 && obj[11]!=null){%>						
												<td ><%=sdf.format((Date)obj[11])%></td>
										<%  }else{ %>
												<td></td>
										<%  }if(obj.length>12 && obj[12]!=null){%>						
												<td ><%=obj[12].toString() %></td>
										<%  }else{ %>
												<td></td>
										<%  }%>
									</tr>
						    <%  j++;
									}%>
							<%	} %>
						</tbody><tfoot><td></td><td></td><td></td><td></td><td></td><td align="right"><b>Total:</b></td><td id="totQuantity" align="left" style="font-weight:bold;"></td><td id="totSaleAmt" align="left" style="font-weight:bold;"></td><td></td><td></td><td></td><td></td><td></td><td></td></tfoot></table>
					<table id="itemWiseReturnReportTbl" style="display:none" class="display">
						<thead><tr><th>S.No</th><th>Return Id</th><th>Store Name</th><th>Vendor Name</th><th>Material Service Id</th><th>Material Service Name</th><th>Return Quantity</th><th>Return Amount</th><th>Reason For Return</th><th>Generated By</th><th>Generated Date</th></tr></thead>
						<tbody>
						<%	if(reportCategory!=null && reportCategory.equals("ItemWiseReturnReport") && list!=null && list.size()>0){ 
								for (int i = 0; i < size; i++){
									Object[] obj	=	(Object[])list.get(i);	%>
									<tr>
										<%	if(obj!=null){%>
												<td align="left"><%=i+1%></td>
										<%	}else{%>
												<td></td>
										<%	}if(obj.length>0 && obj[0]!=null){%>						
												<td ><%=obj[0].toString() %></td>
										<%  }else{%>
												<td></td>
										<%  }if(obj.length>1 && obj[1]!=null){%>
												<td><%=obj[1].toString() %></td>
										<%  }else{%>
												<td></td>
										<%  }if(obj.length>2 && obj[2]!=null){%>						
												<td ><%=obj[2].toString() %></td>
										<%  }else{ %>
												<td></td>
										<%  }if(obj.length>3 && obj[3]!=null){%>						
												<td ><%=obj[3].toString()%></td>
										<%  }else{ %>
												<td></td>
										<%  }if(obj.length>4 && obj[4]!=null){%>						
												<td ><%=obj[4].toString() %></td>
										<%  }else{ %>
												<td></td>
										<%  }if(obj.length>5 && obj[5]!=null){%>						
												<td ><%=obj[5].toString() %></td>
										<%  }else{ %>
												<td></td>
										<%  }if(obj.length>6 && obj[6]!=null){%>						
												<td ><%=obj[6].toString() %></td>
										<%  }else{ %>
												<td></td>
										<%  }if(obj.length>7 && obj[7]!=null){%>						
												<td ><%=obj[7].toString()%></td>
										<%  }else{ %>
												<td></td>
										<%  }if(obj.length>8 && obj[8]!=null){%>						
												<td ><%=obj[8].toString() %></td>
										<%  }else{ %>
												<td></td>
										<%  }if(obj.length>9 && obj[9]!=null){%>						
												<td ><%=sdf.format((Date)obj[9])%></td>
										<%  }else{ %>
												<td></td>
										<%  }%>
										</tr>
						<% 		}
							} %>
						</tbody><tfoot><td></td><td></td><td></td><td></td><td></td><td></td><td align="right"><b>Total:</b></td><td id="totAmountForitem"></td><td></td><td></td></tfoot></table>
					<table id="GSTPharmacySummaryReportTbl" style="display:none" class="display">
						<thead><tr><th>S.No</th><th style="min-width: 70px;">Bill Date</th><th>Patient ID</th><th>Episode ID</th><th>Patient Name</th><th>Payer</th><th>HSN Code</th><th>Mat ID</th><th>Mat Description</th><th>Form of Dosage</th><th>Store</th><th>Total Quantity</th><th>Taxable Value</th><th>CGST %</th><th>CGST Amount</th><th>SGST %</th><th>SGST Amount</th><th>IGST %</th><th>IGST Amount</th><th> Total Value</th><th th style="min-width: 70px;">Bill No</th></tr></thead>
						<tbody>
							<% if(reportCategory!=null && reportCategory.equals("GSTPharmacySummaryReport") && list!=null && list.size()>0){ 
									int j = 1;
									for (int i = 0; i < list.size(); i++){
										Object[] obj	=	(Object[])list.get(i);%>
										<tr>
										<td><%=j%></td>
									<%	if(obj.length>18 && obj[18]!=null){%>			<!--Bill date-->				
											<td ><%=obj[18].toString()%></td>
									<%  }else{ %>
											<td></td>
									<%  }if(obj.length>14 && obj[14]!=null){%>			<!--patient id-->		
											<td ><%=obj[14].toString()%></td>
									<%  }else{ %>
											<td></td>
									<%  }if(obj.length>15 && obj[15]!=null){%>			<!--episode id-->		
											<td ><%=obj[15].toString()%></td>
									<%  }else{ %>
											<td></td>
									<%  }if(obj.length>16 && obj[16]!=null){%>			<!--patient name -->		
											<td ><%=obj[16].toString()%></td>
									<%  }else{ %>
											<td></td>
									<%  }if(obj.length>17 && obj[17]!=null){%>			<!-- payer -->			
											<td ><%=obj[17].toString()%></td>
									<%  }else{ %>
											<td></td>
									<%	}if(obj.length>0 && obj[0]!=null){%>			<!--v_hsn_code-->			
											<td ><%=obj[0].toString()%></td>
									<%  }else{ %>
											<td></td>
									<%  }if(obj.length>1 && obj[1]!=null){%>			<!--v_material_service_sp_id-->					                        												
											<td><%=obj[1].toString() %></td>
									<%  }else{%>
											<td></td>
									<%  }if(obj.length>2 && obj[2]!=null){%>				<!-- v_material_desc-->		
											<td ><%=obj[2].toString() %></td>
									<%  }else{ %>
											<td></td>
									<%  }if(obj.length>3 && obj[3]!=null){%>				<!--v_form_of_dosage  -->		
											<td ><%=obj[3].toString() %></td>
									<%  }else{ %>
											<td></td>
									<%  }if(obj.length>4 && obj[4]!=null){%>				<!--v_store_name  -->			
											<td ><%=obj[4].toString() %></td>
									<%  }else{ %>
											<td></td>
									<%  }if(obj.length>5 && obj[5]!=null){%>				<!--v_total_quantity  -->				
											<td ><%=obj[5].toString() %></td>
									<%  }else{ %>
											<td></td>
								
									<%  }if(obj.length>7 && obj[7]!=null){%>				<!--v_taxable_value  -->			
											<td ><%=obj[7].toString()%></td>
									<%  }else{ %>
											<td></td>
									<%  }if(obj.length>8 && obj[8]!=null){%>				<!--v_cgst_percentage  -->			
											<td ><%=obj[8].toString()%></td>
									<%  }else{ %>
											<td></td>
									<%  }if(obj.length>9 && obj[9]!=null){%>				<!-- v_cgst_amount -->			
											<td ><%=obj[9].toString()%></td>
									<%  }else{ %>
											<td></td>
									<%  }if(obj.length>10 && obj[10]!=null){%>					<!--v_sgst_percentage  -->			
											<td ><%=obj[10].toString()%></td>
									<%  }else{ %>
											<td></td>
									<%  }if(obj.length>11 && obj[11]!=null){%>					<!--v_sgst_amount  -->			
											<td ><%=obj[11].toString()%></td>
									<%  }else{ %>
											<td></td>
									<%  }if(obj.length>12 && obj[12]!=null){%>					<!--v_igst_percentage  -->		
											<td ><%=obj[12].toString()%></td>
									<%  }else{ %>
											<td></td>
									<%  }if(obj.length>13 && obj[13]!=null){%>					<!-- v_igst_amount -->			
											<td ><%=obj[13].toString()%></td>
									<%  }else{ %>
											<td></td>
									
									<%  }if(obj.length>6 && obj[6]!=null){%>				    <!--v_total_value  -->			
											<td ><%=obj[6].toString() %></td>
									<%  }else{ %>
											<td></td>
									<%  }if(obj.length>19 && obj[19]!=null){%>			         <!--Bill no-->				
											<td ><%=obj[19].toString()%></td>
									<%  }else{ %>
											<td></td>
									<%  }%>
										</tr>
						<% j++;
									}%>
							<%	} %>
						</tbody>
						<tfoot><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td>
						<td></td><td align="right"><b>Total:</b></td><td id="totQty"></td><td id="taxAmnt"></td><td></td><td id="cgAmnt"></td><td></td><td id="sgAmnt"></td><td></td><td id="igAmnt"></td><td id="totAmnt"></td><td></td></tfoot></table>
					<table id="TotalPharmacyissueitemforIpdReportTbl" style="display:none" class="display">
						<thead>	<tr><th>S.No</th><th>Patient Name</th><th>Patient Id</th><th>Episode Id</th><th>Payer Name</th><th>Status</th><th>Admitting Doctor</th><th>Medicine/Consumable Item</th><th>Issued Date</th><th>Batch NO</th><th>Issued Type</th><th>Expiry Date</th><th>Quantity</th><th>Price</th><th>Net Price</th><th>HSN Code</th><th>CGST Amt</th><th>CGST Percentage</th><th>SGST Amt</th><th>SGST Percentage</th><th>IGST Amt</th><th>IGST Percentage</th></tr></thead>
						<tbody>
						<%	if(reportCategory!=null && reportCategory.equals("TotalPharmacyissueitemforIpd") && list!=null && list.size()>0){ 
								for (int i = 0; i < size; i++){
									Object[] obj	=	(Object[])list.get(i);	%>
	<tr>	<%	if(obj!=null){%>	<td align="left"><%=i+1%></td>	<%	}else{%>	<td></td> <%	}if(obj.length>0 && obj[0]!=null){%>	<td ><%=obj[0].toString() %></td>	<%  }else{%>	<td></td>
<%  }if(obj.length>1 && obj[1]!=null){%>	<td><%=obj[1].toString() %></td>	<%  }else{%>	<td></td>
<%  }if(obj.length>2 && obj[2]!=null){%>	<td ><%=obj[2].toString() %></td>	<%  }else{ %>	<td></td>
<%  }if(obj.length>3 && obj[3]!=null){%>		<td ><%=obj[3].toString()%></td><%  }else{ %><td></td>
<%  }if(obj.length>4 && obj[4]!=null){%>	<td ><%=obj[4].toString() %></td>	<%  }else{ %>
<td></td>	<%  }if(obj.length>5 && obj[5]!=null){%>			<td ><%=obj[5].toString() %></td>	<%  }else{ %>
<td></td>	<%  }if(obj.length>6 && obj[6]!=null){%>			<td ><%=obj[6].toString() %></td>
		<%  }else{ %><td></td>	<%  }if(obj.length>7 && obj[7]!=null){%>	<td ><%=sdfDateTime.format((Date)obj[7])%></td>
<%  }else{ %><td></td>	<%  }if(obj.length>8 && obj[8]!=null){%>		<td ><%=obj[8].toString() %></td>
			<%  }else{ %><td></td><%  }if(obj.length>9 && obj[9]!=null){%>			<td ><%=obj[9].toString()%></td>
		<%  }else{ %><td></td>	<%  }if(obj.length>10 && obj[10]!=null){%>		<td ><%=sdfDateTime.format((Date)obj[10])%></td>	<%  }else{ %>	<td></td><%  }if(obj.length>11 && obj[11]!=null){%>						
		<td ><%=obj[11].toString()%></td><%  }else{ %>	<td></td>	<%  }if(obj.length>12 && obj[12]!=null){%><td ><%=obj[12].toString()%></td>	<%  }else{ %><td></td>	<%  }if(obj.length>13 && obj[13]!=null){%>						
	<td ><%=obj[13].toString()%></td>	<%  }else{ %>	<td></td>	<%  }if(obj.length>14 && obj[14]!=null){%><td ><%=obj[14].toString()%></td><%  }else{ %><td></td>	<%  }if(obj.length>15 && obj[15]!=null){%>						
<td ><%=obj[15].toString()%></td><%  }else{ %>	<td></td>	<%  }if(obj.length>16 && obj[16]!=null){%><td ><%=obj[16].toString()%></td><%  }else{ %>	<td></td>	<%  }if(obj.length>17 && obj[17]!=null){%><td ><%=obj[17].toString()%></td>	<%  }else{ %>	<td></td>	<%  }if(obj.length>18 && obj[18]!=null){%><td ><%=obj[18].toString()%></td><%  }else{ %>	<td></td>	<%  }if(obj.length>19 && obj[19]!=null){%><td ><%=obj[19].toString()%></td><%  }else{ %><td></td>
<%  }if(obj.length>20 && obj[20]!=null){%>						
												<td ><%=obj[20].toString()%></td>
										<%  }else{ %>
												<td></td>
										<%  }%>
										</tr>
						<% 		}
							} %>	</tbody><tfoot><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td align="center"><b>Total</b></td><td id="netAmt" style="font-weight:bold;" align="right"></td><td></td><td></td><td></td><td></td>	<td></td><td></td><td></td></tfoot>	</table>
					<table id="ipPharmacyCancellationTbl" style="display:none" class="display">
						<thead><tr> <th>S.No</th><th>Patient ID</th><th>Patient Name</th><th>Episode ID</th><th>Practitioner</th><th>Material Name</th><th>Quantity</th><th>Generated By</th><th>Generated Date</th><th>Cancelled By</th><th>Cancelled Date</th></tr></thead>
						<tbody>
						<%	if(reportCategory!=null && reportCategory.equals("IPPharmacyCancellationReport") && list!=null && list.size()>0){ 
								for (int i = 0; i < size; i++){
									Object[] obj	=	(Object[])list.get(i);	%>
<tr><%	if(obj!=null){%><td align="center"><%=i+1%></td>	<%	}else{%><td></td>	<%	}if(obj.length>0 && obj[0]!=null){%>
<td><%=obj[0].toString()%></td><%	}else{%>		<td></td>	<%	}if(obj.length>1 && obj[1]!=null){%>
	<td><%=obj[1].toString()%></td>	<%	}else{%><td></td>	<%	}if(obj.length>2 && obj[2]!=null){%>
	<td><%=obj[2].toString()%></td>	<%	}else{%>		<td></td>	<%	}if(obj.length>3 && obj[3]!=null){%>
<td><%=obj[3].toString()%></td>	<%	}else{%>		<td></td>	<%	}if(obj.length>4 && obj[4]!=null){%>
<td><%=obj[4].toString()%></td>	<%	}else{%>		<td></td>	<%	}if(obj.length>5 && obj[5]!=null){%>
<td><%=obj[5].toString()%></td>	<%	}else{%>	<td></td>	<%	}if(obj.length>6 && obj[6]!=null){%>
	<td><%=obj[6].toString()%></td>	<%	}else{%>	<td></td>	<%	}if(obj.length>7 && obj[7]!=null){%>
	<td ><%=sdfDateTime.format((Date)obj[7])%></td>	<%	}else{%>	<td></td>	<%	}if(obj.length>8 && obj[8]!=null){%>
<td><%=obj[8].toString()%></td><%	}else{%>		<td></td>	<%	}if(obj.length>9 && obj[9]!=null){%>
	<td><%=sdfDateTime.format((Date)obj[9])%></td>	<%	}else{%><td></td>	<%	}	%>	</tr>	<% 		}	} %>
						</tbody>
					</table>
						<table id="IndentWiseSummaryReportTbl" style="display:none" class="display"><thead><tr><th>S.No</th><th>GIN NO</th> <th>To Store</th><th>Total Amount</th> <th>Issued Date</th><th>Issued By</th><th>Location</th>							</tr></thead><tbody>
						<%	if(reportCategory!=null && reportCategory.equals("IndentWiseSummaryReport") && list!=null && list.size()>0){ 
								for (int i = 0; i < size; i++){
									Object[] obj	=	(Object[])list.get(i);	%>
									<tr> <%	if(obj!=null){%><td align="left"><%=i+1%></td>
										<%	}else{%><td></td><%  }if(obj.length>0 && obj[0]!=null){%><td><%=obj[0].toString() %></td><%  }else{%><td></td>
										<%  }if(obj.length>1 && obj[1]!=null){%><td><%=obj[1].toString() %></td>
										<%  }else{%><td></td><%	}if(obj.length>2 && obj[2]!=null){
										String amt	=	df.format(obj[2]).toString();%><td><%=amt%></td>
									<%	}else{%><td>0.00</td><%  }if(obj.length>3 && obj[3]!=null){%>	<td><%=sdfDateTime1.format((Date)obj[3]) %></td><%  }else{%><td></td>
										<%}if(obj.length>4 && obj[4]!=null){%><td><%=obj[4].toString() %></td>
										<%  }else{%><td></td>
										 <%  }if(obj.length>5 && obj[5]!=null && obj[5].toString().equals("1001")){%><td > BANJARA HILLS </td>
										<%  }else if(obj.length>5 && obj[5]!=null && obj[5].toString().equals("1004")){%><td > BEGUMPET </td><%  }else{ %><td></td>	  <%}%></tr>
						<% 		}%><%	} %>	 
						</tbody>
						<tfoot><td></td><td></td><td align="right"><b>Total:</b></td><td id="indentTotAmt"></td><td></td><td></td><td></td></tfoot>
					</table>
					<table id="DoctorWiseSummaryReportTbl" style="display:none" class="display">
						<thead>
							<tr><th>Doctor</th>
								<th>Amount</th>						
							</tr>
						</thead>
						<tbody>
						<%	if(reportCategory!=null && reportCategory.equals("DoctorWiseSummaryReport") && list!=null && list.size()>0){ 
								for (int i = 0; i < size; i++){
									Object[] obj	=	(Object[])list.get(i);	%>
									<tr><%  if(obj.length>0 && obj[0]!=null){%>
												<td><%=obj[0].toString() %></td>	<%  }else{%><td></td>
										<%  }if(obj.length>1 && obj[1]!=null){%><td><%=obj[1].toString() %></td>
										<%  }else{%><td></td>	<%}%>	</tr>	<% 		}%><%	} %></tbody>
						<tfoot><td align="right"><b>Total:</b></td><td id="totalAmou"></td></tfoot>
					</table>
					<table id="IPPharmacyBillingReport" style="display:none" class="display">
						<thead>	<tr><th>Patient ID</th><th>Patient Name</th><th>Gender</th><th>Age</th><th>Encounter ID</th>
								<th>Bill No</th><th>Bill Amount</th><th>Paid Amount</th><th>Authorize ID</th><th>Authorize Amount</th><th>Payment Mode</th><th>Generated Date:Time</th><th>Generated By</th>
							</tr></thead><tbody>
						<%	if(reportCategory!=null && reportCategory.equals("IPPharmacyBillingReport") && list!=null && list.size()>0){ 
								for (int i = 0; i < size; i++){
									Object[] obj	=	(Object[])list.get(i);	%>
									<tr>
										<%  if(obj.length>0 && obj[0]!=null){%><td><%=obj[0].toString() %></td>
										<%  }else{%><td></td><%  }if(obj.length>1 && obj[1]!=null){%>						
										<td ><%=obj[1].toString() %></td><%  }else{ %><td></td>
										<%  }if(obj.length>2 && obj[2]!=null){%><td ><%=obj[2].toString()%></td>
										<%  }else{ %><td></td>
										<%	}if(obj.length>3 && obj[3]!=null){
										String age	=	util.convertDatetoAge(sdf1.format((Date)obj[3]));
										int age3=0;int age4=0;int age5=0;
										if(age.contains("Yrs")){
											String age2[]= age.split("Yrs");
											age3=Integer.parseInt(age2[0].trim());%>
												<td><%=age3+"Y"%></td>
									<% 	}else if(age.contains("Yr")){
											String age2[]= age.split("Yr");
											age3=Integer.parseInt(age2[0].trim());%>
												<td><%=age3+"Y"%></td>
									<%  }else if(age.contains("Mons")){
											String age2[]= age.split("Mons");
											age4=Integer.parseInt(age2[0].trim());%>
											<td><%=age4+"M"%></td>
									<%	}else if(age.contains("Mon")){
											String age2[]= age.split("Mon");
											age4=Integer.parseInt(age2[0].trim());%>
											<td><%=age4+"M"%></td>
									<%	}else if(age.contains("Days")){
											String age2[]= age.split("Days");
											age5=Integer.parseInt(age2[0].trim());%>
											<td><%=age5+"D"%></td>
									<%	}else if(age.contains("Day")){
											String age2[]= age.split("Day");
											age5=Integer.parseInt(age2[0].trim());%>
											<td><%=age5+"D"%></td>
									<%	}else{%>
											<td></td>
									<%	}
									}else{%>
										<td></td>
										<%  }if(obj.length>4 && obj[4]!=null){%><td ><%=obj[4].toString() %></td>
										<%  }else{ %><td></td><%  }if(obj.length>5 && obj[5]!=null){%>						
										<td ><%=obj[5].toString() %></td><%  }else{ %><td></td><%  }if(obj.length>6 && obj[6]!=null){%>	<td ><%=obj[6].toString() %></td><%  }else{ %><td></td>
										<%  }if(obj.length>7 && obj[7]!=null){%>	<td ><%=obj[7].toString() %></td>
										<%  }else{ %><td></td>	<%  }if(obj.length>10 && obj[10]!=null){%>	<td ><%=obj[10].toString()%></td><%  }else{ %><td></td>	<%  }if(obj.length>11 && obj[11]!=null){%><td ><%=obj[11].toString()%></td>	<%  }else{ %><td></td><%  }
										if(obj.length>12 && obj[12]!=null){%><td ><%=obj[12].toString()%></td>
										<%  }else{ %><td></td><%  }if(obj.length>8 && obj[8]!=null){%><td ><%=sdfDateTime3.format(sdfDateTime2.parse(obj[8].toString()))%></td><%  }else{ %>	<td></td><%  }if(obj.length>9 && obj[9]!=null){%><td ><%=obj[9].toString()%></td><%  }else{ %><td></td>	<%  }%></tr><% 		}} %></tbody>
						<tfoot><td></td><td></td><td></td><td></td><td></td>
						<td align="right"><b>Total:</b></td>
						<td id="netAmt852" style="font-weight:bold;" align="left"></td>
						<td id="netAmt8521" style="font-weight:bold;" align="left"></td>
						<td></td>
						<td id="netAmt85211" style="font-weight:bold;" align="left"></td>
						<td></td><td></td><td></td></tfoot>
					</table>
<%Double grossZero =0.00;Double grossFive=0.00;Double cgstTwoFive=0.00;	Double sgstTwoFive=0.00;
Double grossTwelve=0.00;Double cgstSix=0.00;Double sgstSix=0.00;Double grossEighteen=0.00;Double cgstNine=0.00;Double sgstNine=0.00;Double grossTwoEight=0.00;Double cgstFourteen=0.00;Double sgstFourteen=0.00;Double totalGrossWithGst=0.00;Double billAmount=0.00;String grossZeroStr="";String grossFiveStr="";String cgstTwoFiveStr="";
String sgstTwoFiveStr="";String grossTwelveStr="";String cgstSixStr="";String sgstSixStr="";String grossEighteenStr="";String cgstNineStr="";String sgstNineStr="";String grossTwoEightStr="";String cgstFourteenStr="";String sgstFourteenStr="";
String totalGrossWithGstStr="";String billAmountStr="";%>
					<table id="pharmacySaleReportWithGstTbl" style="display:none" class="display">
						<thead><tr><th>S.No</th><th>Bill Date</th>
								<th>Bill No</th><th>Patient ID</th><th>Episode ID</th>
								<th>Patient Name</th><th>Episode Type</th><th>Gross(0%)</th><th>Discount</th>
								<th>Gross(5%)</th><th>Discount</th><th>CGST (2.5%)</th><th>SGST (2.5%)</th>
								<th>Gross(12%)</th><th>Discount</th><th>CGST (6%)</th><th>SGST (6%)</th>
								<th>Gross(18%)</th><th>Discount</th><th>CGST (9%)</th><th>SGST (9%)</th>
								<th>Gross(28%)</th><th>Discount</th><th>CGST (14%)</th><th>SGST (14%)</th><th>Sum Of Gross Amt</th>
								<th>Discount Amount</th><th>Net Amt</th><th>Total Gross Amount With GST</th></tr>
						</thead>
						<tbody>
						<%	if(reportCategory!=null && reportCategory.equals("PharmacySaleReportWithGST") && list!=null && list.size()>0){							
								for (int i = 0; i < size; i++){
									Object[] obj	=	(Object[])list.get(i);%>
									<tr>
<%	if(obj!=null){%><td align="center"><%=i+1%></td><%	}else{%><td></td><%	}if(obj.length>0 && obj[0]!=null){%>
<td><%=obj[0].toString()%></td><%	}else{%><td></td><%	}if(obj.length>1 && obj[1]!=null){%><td><%=obj[1].toString()%></td>
<%	}else{%><td></td>	<%	}if(obj.length>2 && obj[2]!=null){%><td><%=obj[2].toString()%></td>  <%	}else{%><td></td>
<%	}if(obj.length>3 && obj[3]!=null){%><td><%=obj[3].toString()%></td>
<%	}else{%><td></td><%	}if(obj.length>4 && obj[4]!=null){%><td><%=obj[4].toString()%></td><%	}else{%>
<td></td><%	}if(obj.length>5 && obj[5]!=null){%><td><%=obj[5].toString()%></td><%	}else{%>
<td></td><%	}if(obj.length>6 && obj[6]!=null){grossZero = grossZero+Double.parseDouble(obj[6].toString());
grossZeroStr= (String)df.format(grossZero);%><td><%=obj[6].toString()%></td><%	}else{%><td></td><%	}if(obj.length>7 && obj[7]!=null){%><td><%=obj[7].toString()%></td><%	}else{%><td></td>
<%	}if(obj.length>8 && obj[8]!=null){grossFive =grossFive+Double.parseDouble(obj[8].toString());
grossFiveStr= (String)df.format(grossFive);%><td ><%=obj[8].toString()%></td><%	}else{%><td></td>
<%	}if(obj.length>9 && obj[9]!=null){%><td><%=obj[9].toString()%></td><%	}else{%><td></td>
<%	}if(obj.length>10 && obj[10]!=null){cgstTwoFive =cgstTwoFive+Double.parseDouble(obj[10].toString());
cgstTwoFiveStr= (String)df.format(cgstTwoFive);%><td><%=obj[10].toString()%></td>
	<%	}else{%><td></td><%	}if(obj.length>11 && obj[11]!=null){	sgstTwoFive =sgstTwoFive+Double.parseDouble(obj[11].toString()); sgstTwoFiveStr= (String)df.format(sgstTwoFive);%><td><%=obj[11].toString()%></td>
<%	}else{%><td></td><%	}if(obj.length>12 && obj[12]!=null){grossTwelve=grossTwelve+Double.parseDouble(obj[12].toString());
grossTwelveStr= (String)df.format(grossTwelve);%><td><%=obj[12].toString()%></td>	<%	}else{%>	<td></td>
<%	}if(obj.length>13 && obj[13]!=null){%>	<td><%=obj[13].toString()%></td><%	}else{%><td></td>
<%	}if(obj.length>14 && obj[14]!=null){cgstSix=cgstSix+Double.parseDouble(obj[14].toString());cgstSixStr= (String)df.format(cgstSix);%><td><%=obj[14].toString()%></td><%	}else{%><td></td>	<%	}if(obj.length>15 && obj[15]!=null){
		sgstSix = sgstSix+Double.parseDouble(obj[15].toString()); sgstSixStr= (String)df.format(sgstSix);%>
<td><%=obj[15].toString()%></td><%	}else{%><td></td><%	}if(obj.length>16 && obj[16]!=null){
										grossEighteen = grossEighteen+Double.parseDouble(obj[16].toString());
										grossEighteenStr= (String)df.format(grossEighteen);%>
<td><%=obj[16].toString()%></td><%	}else{%><%	}if(obj.length>17 && obj[17]!=null){%>
<td><%=obj[17].toString()%></td><%	}else{%><td></td><%	}if(obj.length>18 && obj[18]!=null){
cgstNine =cgstNine+Double.parseDouble(obj[18].toString());cgstNineStr= (String)df.format(cgstNine);%><td><%=obj[18].toString()%></td><%	}else{%><td></td><%	}if(obj.length>19 && obj[19]!=null){sgstNine = sgstNine+Double.parseDouble(obj[19].toString());sgstNineStr= (String)df.format(sgstNine);%><td><%=obj[19].toString()%></td>
<%	}else{%><td></td><%	}if(obj.length>20 && obj[20]!=null){grossTwoEight = grossTwoEight+Double.parseDouble(obj[20].toString());	grossTwoEightStr= (String)df.format(grossTwoEight);%>	<td><%=obj[20].toString()%></td>
<%	}else{%><td></td><%	}if(obj.length>21 && obj[21]!=null){%><td><%=obj[21].toString()%></td>
<%	}else{%><td></td><%	}if(obj.length>22 && obj[22]!=null){cgstFourteen = cgstFourteen+Double.parseDouble(obj[22].toString());cgstFourteenStr= (String)df.format(cgstFourteen);%><td><%=obj[22].toString()%></td>
<%	}else{%><td></td><%	}if(obj.length>23 && obj[23]!=null){sgstFourteen = sgstFourteen+Double.parseDouble(obj[23].toString());	sgstFourteenStr= (String)df.format(sgstFourteen);%>	<td><%=obj[23].toString()%></td>
<%	}else{%><td></td><%	}if(obj.length>24 && obj[24]!=null){%><td><%=obj[24].toString()%></td>	<%	}else{%>	<td></td>
<%	}if(obj.length>25 && obj[25]!=null){%>	<td><%=obj[25].toString()%></td><%	}else{%>	<td></td>
	<%	}if(obj.length>26 && obj[26]!=null){%>	<td><%=obj[26].toString()%></td>	<%	}else{%>	<td></td>
<%	}if(obj.length>27 && obj[27]!=null){	totalGrossWithGst = totalGrossWithGst+Double.parseDouble(obj[27].toString());
	totalGrossWithGstStr= (String)df.format(totalGrossWithGst);%>	<td><%=obj[27].toString()%></td>	<%	}else{%>
<td></td>	<%	}%></tr><% 		}	} %>
						</tbody>
						<tfoot>
						<tr><td></td><td></td><td></td><td></td><td></td><td></td><td><b>Grand Total</b></td>
<td id="zeroGrossAmnt"></td><td id="fiveGrossAmnt"></td><td id="twoFiveCgst"></td><td id="twoFiveSgst"></td><td id="twelveGross"></td><td id="sixCgst"></td><td id="sixSgst"></td><td id="eighteenGross"></td><td id="nineCgst"></td><td id="nineSgst"></td><td id="twoEightGross"></td><td id="fourteenCgst"></td><td id="fourteenSgst"></td><td id="totalGrossWithGst"></td><td id="gross" ></td><td id="billAmount"></td><td id="Cgst" ></td><td id="sgst" ></td><td id="Sumofgross" ></td>
<td id="discountAmt" ></td><td id="netAmtt"></td><td id="totGrossWithGST" ></td>	</tr>	</tfoot></table>
<%if (list!=null && list.size()>0){list.clear();}%></div><style type="text/css">
					#opdDispndReportTbl td, th {font-size: 10px;} #ipdDispndReportTbl td, th {font-size: 10px;
					}#opdDispndDetailedReportTbl td, th {font-size: 10px;} #ipdDispndDetailedReportTbl td, th {
					font-size: 10px;} #opdPrescVsDispTbl td, th {font-size: 10px;} #ipdPrescVsDispTbl td, th {
					font-size: 10px;} #opdDrugsPendingTbl td, th {font-size: 10px;} #ipdDrugsPendingTbl td, th {
					font-size: 10px;} #opdDiscountSalesReportTbl td, th {font-size: 10px;}
					#retailDiscountSalesReportTbl td, th {font-size: 10px;} #retailSalesReportTbl td, th {font-size: 10px;
					} #retailPrescriptionReportTbl td, th {font-size: 10px;}#opdRetailReturnsBillReportTbl td, th {
					font-size: 10px;} #opdRetailReturnsDrugReportTbl td, th {font-size: 10px;} #ipdRetailReturnsDrugReportTbl td, th {font-size: 10px;}	#grnReturnReportTbl td, th { font-size: 10px;} #generalOrderSalesReportTbl td, th {  font-size: 10px;} #NonMovableStockReportTbl td, th { font-size: 10px;} #grnSummaryReportTbl td, th {font-size: 10px;} #productInwardOutwardReportTbl td, th { font-size: 10px;} #itemWiseGoodsIssueReportTbl td, th {  font-size: 10px;
					} #fastMovableReportTbl td, th {    font-size: 10px; } #pharmacySaleReportTbl td, th {  font-size: 10px;
					} #itemWiseReturnReportTbl td, th {    font-size: 10px; 	}#TotalPharmacyissueitemforIpdReportTbl td, th {    font-size: 10px; }#ipPharmacyCancellationTbl td, th {   font-size: 10px; 	} #DoctorWiseSummaryReportTbl td, th {     font-size: 10px; } #IPPharmacyBillingReport td, th {   
					font-size: 10px; } #GRNDisapprovalItemsReportTbl td, th {   font-size: 10px; }
					#IndentWiseSummaryReportTbl td, th {    font-size: 10px; } #pharmacySaleReportWithGstTbl td, th {   
					font-size: 10px; }
				</style></form></div>
