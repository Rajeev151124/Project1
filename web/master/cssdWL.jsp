<%@ page import="java.util.Date"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.utility.Utility"%>
<%
	Utility util = Utility.getInstance();
	SimpleDateFormat sdf1 = new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdf2 = new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdf3 = new SimpleDateFormat("MMM/yyyy");
	Date date = new Date();
	ArrayList list = new ArrayList();
%>
<head>
<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
<script type="text/javascript" src="js/validations.js"></script>
<script type="text/javascript" src="js/ajax.js"></script>
<script type="text/javascript" src="js/vfs_fonts.js"></script>
<script type="text/javascript" src="js/generic.js"></script>
<script type="text/javascript">
	var oTable4;
	var oTable;
	var oTable2;

	$(document).ready(function() {
		$("#searchForm").validationEngine({
			autoHidePrompt : true,
			autoHideDelay : 3000,
			fadeDuration : 0.3
		});

		<%if(request.getAttribute("inspectionId")!= null && request.getParameter("status").equalsIgnoreCase("yes") ){
			System.out.println("*****ifinspectionIds****"+request.getAttribute("inspectionId"));%>
		
		<%	String inspectionId=request.getAttribute("inspectionId").toString();
			System.out.println("**************elseinspectionId************"+inspectionId);%>
			printInspection('<%=inspectionId%>');
		<%	}%>

		<%if(request.getAttribute("inspectionIds")!= null && request.getParameter("status").equalsIgnoreCase("yes") ){
				System.out.println("*****ifinspectionIds****"+request.getAttribute("inspectionIds"));%>
			
			<%	String inspectionIds=request.getAttribute("inspectionIds").toString();
				System.out.println("**************elseinspectionId************"+inspectionIds);%>
				printInspection1('<%=inspectionIds%>');
		<%	}%>
		gridRefresh1();
		gridRefresh3();
		gridRefresh2();
		
		
		
	
		
	});
	function printInspection1(inspectionIds) {		
		var queryString 	= 	"";					 
			queryString 		= 	queryString +"inspectionId="+inspectionIds+"";   
			MM_openBrWindows('inspectionBarCard.jsp?'+queryString,'','width=750,height=900');	
		
	}
	
	function printInspection(inspectionId) {		
		var queryString 	= 	"";					 
			queryString 		= 	queryString +"inspectionId="+inspectionId+"";   
			MM_openBrWindows('inspectionBarCodeForIssue.jsp?'+queryString,'','width=750,height=900');	
		
	}
	function MM_openBrWindows(theURL,winName,features) { 	
		targetWin 			= 	window.open(theURL,winName,features);
		if(targetWin != null ) {
			targetWin.focus();
		}	
	}

	$(function() {
		$('#fromDate').datepicker({
			maxDate : new Date,
			dateFormat : 'dd/mm/yy',
			changeMonth : true,
			changeYear : true
		});
		$('#toDate').datepicker({
			maxDate : new Date,
			dateFormat : 'dd/mm/yy',
			changeMonth : true,
			changeYear : true
		});
		gridRefresh1();
		gridRefresh2();
		gridRefresh3();

$( "#fromDate" ).datepicker({dateFormat:"dd/mm/yy"}).datepicker("setDate",new Date());
$( "#toDate" ).datepicker({dateFormat:"dd/mm/yy"}).datepicker("setDate",new Date());

	});
	function search1() {
		var setName1 = $('#setName1').val();
		var SetId1 = $('#setId1').val();
		var setCode1 = $('#setCode1').val();
		var deptId1 = $('#departmentId1').val();

		if ((setName1 == 0 || setName1 == "" || setName1 == "null")
				&& setId1 == "") {

		} else {
			gridRefresh1();
		}
	}
	function search2() {
		var setName2 = $('#setName2').val();
		var setId2 = $('#SetId2').val();
		var setCode2 = $('#setCode2').val();
		//var indentID 		= 	$('#indentHeaderId').val();

		if ((setName2 == 0 || setName2 == "" || setName2 == "null")
				&& setId2 == "") {

		} else {
			gridRefresh2();
		}
	}
	function search3() {
		var setName3 = $('#setName3').val();
		var setId3 = $('#setId3').val();
		var setCode3 = $('#setCode3').val();
		var deptId3 = $('#departmentId3').val();
		//var indentID 		= 	$('#indentHeaderId').val();

		if ((setName3 == 0 || setName3 == "" || setName3 == "null")
				&& setId3 == "") {

		} else {
			gridRefresh3();
		}
	}

	function gridRefresh1() {
		var fromDate = document.getElementById("fromDate").value;
		var toDate = document.getElementById("toDate").value;
		var setName1 = document.getElementById("setName1").value;
		var setId1 = document.getElementById("setId1").value;
		var setCode1 = document.getElementById("setCode1").value;
		var deptId = document.getElementById("departmentId1").value;
		var oTable1 = $("#raisedSetTbl").dataTable();
		oTable1.fnDestroy();
		
		oTable = $("#raisedSetTbl")
				.dataTable(
						{
							"bServerSide" : true,
							"sAjaxSource" : "cssdWlAction.do?dispatch=searchCssdWL&fromDate="
									+ fromDate
									+ "&toDate="
									+ toDate
									+ "&setName1="
									+ setName1
									+ "&setCode1="
									+ setCode1
									+ "&deptId1="
									+ deptId
									+ "&setId1=" + setId1,
							"bProcessing" : true,
							"sPaginationType" : "full_numbers",
							"bJQueryUI" : true,
							"aoColumns" : [ {
								"sName" : "departmentName"
							}, {
								"sName" : "setName1"
							}, {
								"sName" : "setId1"
							
							}, {
								"sName" : "setCode1"
							}, {
								"sName" : "Quantity"
							}, {
								"sName" : "RequestedBy"
							}, {
								"sName" : "D&TofRequest"
							}, {
								"sName" : "Item Issued D&T"
							}, {
								"sName" : "status"
							}, {
								"sName" : "RequestId"
							}, {
								"sName" : "checkVal",
								bVisible:false
							},{
								"sName" : "Issued Quantity"
							}
							],
							"fnRowCallback": function( nRow, aData, iDisplayIndex,iDisplayIndexFull) {
																	$(nRow).children().each(function(index, td) {							
																				if(aData[10] == "1")  {	
																					$('td', nRow).css("background-color", "#FFA500");
																					                   
																				}
																	});                       
																	return nRow;
																},
							"fnDrawCallback" : function() {
								$('#raisedSetTbl tr').on('click',function(e) {
										var data = "";
										if (typeof oTable != 'undefined') {
											data = oTable.fnGetData(this);
										}
										if (data != null) {
											if (data[8] == "Issued") {
												$('#myMenu3').enableContextMenuItems('#recallset');
												
											} else if(data[8] == "Pending"){
												$('#myMenu3').disableContextMenuItems('#recallset');
											}else if(data[8] == "RecallSucess"){
												$('#myMenu3').disableContextMenuItems('#recallset');
												
											}
											$(this).contextMenu(
												{
													menu : 'myMenu3',
													data : data
												},
												function(action,el,pos,data) {
													if (action == "recallset") {
														document.getElementById("requestId").value = data[9];
														document.searchForm.dispatch.value = 'displayrecallset';
														$('#searchForm').trigger('submit');
													} 

												});
										}
									});

							}

						});
						//added by ashok
					var myTable = $('#raisedSetTbl').dataTable();

					$('.dataTables_filter input').on('input', function() {
						var searchTerm = $(this).val();
						
							if (/['<>]/.test(searchTerm)) {
							$(this).val(""); 
							return false;  
						} else {
							myTable.fnFilter(searchTerm); 
						}
					});

	}
	function gridRefresh2() {
		var fromDate = document.getElementById("fromDate").value;
		var toDate = document.getElementById("toDate").value;
		var setName2 = document.getElementById("setName2").value;
		var setId2 = document.getElementById("setId2").value;
		var setCode2 = document.getElementById("setCode2").value;
		var deptId = document.getElementById("departmentId2").value;
		var oTable3 = $("#setForSterilizationTbl").dataTable();
		oTable3.fnDestroy();
		oTable2 = $("#setForSterilizationTbl")
				.dataTable(
						{
							"bServerSide" : true,
							"sAjaxSource" : "cssdWlAction.do?dispatch=searchSetCssdsWL&fromDate="
									+ fromDate
									+ "&toDate="
									+ toDate
									+ "&setName2="
									+ setName2
									+ "&setCode2="
									+ setCode2
									+ "&deptId2="
									+ deptId
									+ "&setId2=" + setId2,
							"bProcessing" : true,
							"sPaginationType" : "full_numbers",
							"bJQueryUI" : true,
							"aoColumns" : [ {
								"sName" : "departmentName"
							}, {
								"sName" : "setName"
							}, {
								"sName" : "setId"
							}, {
								"sName" : "setCode"
							}, {
								"sName" : "SendsetId"
							}, {
								"sName" : "Quantity"
							}, {
								"sName" : "RequestedBy"
							}, {
								"sName" : "D&TofRequest"
							}, {
								"sName" : "TypeofSterilization"
							}, {
								"sName" : "status"
							}, {
								"sName" : "batchNo",
								bVisible:false
							}, ],
							"fnDrawCallback" : function() {
								$('#setForSterilizationTbl tr')
										.on(
												'click',
												function(e) {
													var data = "";
													if (typeof oTable2 != 'undefined') {
														data = oTable2
																.fnGetData(this);
													}
													if (data != null) {
														if (data[8] == "ETO / PLASMA") {
															$('#myMenu2')
																	.disableContextMenuItems(
																			'#autoclave');
															$('#myMenu2')
																	.enableContextMenuItems(
																			'#eto');
														} else if (data[8] == "STEAM") {
															$('#myMenu2')
																	.enableContextMenuItems(
																			'#autoclave');
															$('#myMenu2')
																	.disableContextMenuItems(
																			'#reject,#decontamination,#inspection,#eto');
														}
														if (data[9] == "Pending") {
															$('#myMenu2')
																	.enableContextMenuItems(
																			'#reject');
															$('#myMenu2')
																	.disableContextMenuItems(
																			'#decontamination,#inspection,#autoclave,#eto');
														} else if (data[9] == "Resent") {
															$('#myMenu2')
																	.enableContextMenuItems(
																			'#reject');
															$('#myMenu2')
																	.disableContextMenuItems(
																			'#decontamination,#inspection,#autoclave,#eto');
														} else if (data[9] == "Accepted") {
															$('#myMenu2')
																	.enableContextMenuItems(
																			'#decontamination');
															$('#myMenu2')
																	.disableContextMenuItems(
																			'#reject,#inspection,#autoclave,#eto');
														} else if (data[9] == "Rejected") {
															$('#myMenu2')
																	.disableContextMenuItems(
																			'#reject,#decontamination,#inspection,#autoclave,#eto');
														} else if (data[9] == "Decontamination") {
															$('#myMenu2')
																	.disableContextMenuItems(
																			'#decontamination,#reject,#autoclave,#eto');
															$('#myMenu2')
																	.enableContextMenuItems(
																			'#inspection');
														} else if (data[9] == "Inspection") {
															$('#myMenu2')
																	.disableContextMenuItems(
																			'#inspection,#reject,#decontamination');
														} else if (data[9] == "ETO") {
															$('#myMenu2')
																	.disableContextMenuItems(
																			'#inspection,#reject,#decontamination,#eto');
														} else if (data[9] == "AutoClaveProcess") {
															$('#myMenu2')
																	.enableContextMenuItems(
																			'#autoclave');
															$('#myMenu2')
																	.disableContextMenuItems(
																			'#inspection,#reject,#decontamination,#eto');
														} else if (data[9] == "Miscllaneous") {
															$('#myMenu2')
																	.enableContextMenuItems(
																			'#decontamination');
															$('#myMenu2')
																	.disableContextMenuItems(
																			'#inspection,#eto,#reject,#autoclave');

														}
														$(this)
																.contextMenu(
																		{
																			menu : 'myMenu2',
																			data : data
																		},
																		function(
																				action,
																				el,
																				pos,
																				data) {
																			//console.log(data);	

																			if (action == "reject") {
																				document.getElementById("sendsetId").value = data[4];
																				document.searchForm.dispatch.value = 'displayrejected';
																				$('#searchForm').trigger('submit');
																			} else if (action == "decontamination") {
																				document
																						.getElementById("sendsetId").value = data[4];
																				document.searchForm.dispatch.value = 'displayDecontaminationSet';
																				$(
																						'#searchForm')
																						.trigger(
																								'submit');
																			} else if (action == "inspection") {
																				document
																						.getElementById("sendsetId").value = data[4];
																				document.searchForm.dispatch.value = 'displayInspectionSet';
																				$(
																						'#searchForm')
																						.trigger(
																								'submit');
																			} else if (action == "eto") {
																				document
																						.getElementById("sendsetId").value = data[4];
																				document.searchForm.dispatch.value = 'displayETO';
																				$(
																						'#searchForm')
																						.trigger(
																								'submit');
																			} else if (action == "autoclave") {
																				document
																						.getElementById("sendsetId").value = data[4];
																				document.searchForm.dispatch.value = 'displayAutoClave';
																				$(
																						'#searchForm')
																						.trigger(
																								'submit');
																			}

																		});
													}
												});

							}
						});
						//added by ashok
					var myTable = $('#setForSterilizationTbl').DataTable();
					 function handleSearchInput(event) {
						var searchTerm = $(this).val();

						if (/['<>]/.test(searchTerm)) {
							$(this).val("");  
							myTable.search('');
							myTable.draw(); 
							return; 
						}
						myTable.search(searchTerm).draw();
					}
					$('.dataTables_filter input').on('input', handleSearchInput);	
	}
	function gridRefresh3() {
		var fromDate = document.getElementById("fromDate").value;
		var toDate = document.getElementById("toDate").value;
		var setName3 = document.getElementById("setName3").value;
		var setId3 = document.getElementById("setId3").value;
		var setCode3 = document.getElementById("setCode3").value;
		var deptId = document.getElementById("departmentId3").value;
		//var requestId	=	document.getElementById("requestId").value;
		//var departmentName	=	document.getElementById("departmentName").value;
		var oTable5 = $("#rejectWL").dataTable();
		oTable5.fnDestroy();
		oTable4 = $("#rejectWL")
				.dataTable(
						{
							"bServerSide" : true,
							"sAjaxSource" : "cssdWlAction.do?dispatch=searchRejectedSets&fromDate="
									+ fromDate
									+ "&toDate="
									+ toDate
									+ "&setName3="
									+ setName3
									+ "&setCode3="
									+ setCode3
									+ "&deptId3="
									+ deptId
									+ "&setId3=" + setId3,
							"bProcessing" : true,
							"sPaginationType" : "full_numbers",
							"bJQueryUI" : true,
							"aoColumns" : [ {
								"sName" : "departmentName"
							}, {
								"sName" : "setName"
							}, {
								"sName" : "setId"
							}, {
								"sName" : "setCode"
							}, {
								"sName" : "requestId"
							}, {
								"sName" : "quantity"
							}, {
								"sName" : "rejectedBy"
							}, {
								"sName" : "reason"
							}, {
								"sName" : "requestDate&Time"
							}, {
								"sName" : "Sterilization"
							}, {
								"sName" : "status"
							}

							],
							"fnDrawCallback" : function() {
								$('#rejectWL tr')
										.on(
												'click',
												function(e) {
													var data = "";
													if (typeof oTable4 != 'undefined') {
														data = oTable4
																.fnGetData(this);
														if (data != null) {
															if (data[9] == "ETO / PLASMA") {
																$('#myMenu')
																		.disableContextMenuItems(
																				'#autoClaveProcess');
																$('#myMenu')
																		.enableContextMenuItems(
																				'#etProcess');
															} 	else if (data[9] == "STEAM") {
																$('#myMenu')
																		.enableContextMenuItems(
																				'#autoClaveProcess');
																$('#myMenu')
																		.disableContextMenuItems(
																				'#etProcess,#reject,#inspection,#decontamination');
															}	
															if (data[10] == "Rejected") {
																$('#myMenu')
																		.enableContextMenuItems(
																				'#decontamination');
																$('#myMenu')
																		.disableContextMenuItems(
																				'#reject,#inspection,#autoClaveProcess,#etProcess');
															} else if (data[10] == "Decontamination") {
																$('#myMenu')
																		.disableContextMenuItems(
																				'#decontamination,#reject,,#autoClaveProcess,#etProcess');
																$('#myMenu')
																		.enableContextMenuItems(
																				'#inspection');
															} else if (data[10] == "Inspection") {
																$('#myMenu')
																		.disableContextMenuItems(
																				'#inspection,#reject,#decontamination');
															} else if (data[10] == "ETO") {
																$('#myMenu')
																		.disableContextMenuItems(
																				'#inspection,#reject,#decontamination,#etProcess');
															} else if (data[10] == "AutoClaveProcess") {
																$('#myMenu')
																		.enableContextMenuItems(
																				'#autoClaveProcess');
																$('#myMenu')
																		.disableContextMenuItems(
																				'#inspection,#reject,#decontamination,#etProcess');
															}	else if (data[10] == "Returned") {
																$('#myMenu')
																		.enableContextMenuItems(
																				'#decontamination');
																$('#myMenu')
																		.disableContextMenuItems(
																				'#inspection,#autoClaveProcess,#etProcess');
																
															}   else if (data[10] == "RecallSucess") {
																$('#myMenu')
																		.enableContextMenuItems(
																				'#decontamination');
																$('#myMenu')
																		.disableContextMenuItems(
																				'#inspection,#autoClaveProcess,#etProcess');
																
															}
															$(this)
																	.contextMenu(
																			{
																				menu : 'myMenu',
																				data : data
																			},
																			function(
																					action,
																					el,
																					pos,
																					data) {
																				if (action == "decontamination") {
																					document
																							.getElementById('requestId').value = data[4];
																					document.searchForm.dispatch.value = 'displayDecontamination';
																					$(
																							'#searchForm')
																							.trigger(
																									'submit');
																				} else if (action == "inspection") {
																					document
																							.getElementById('requestId').value = data[4];
																					document.searchForm.dispatch.value = 'displayInspection';
																					$(
																							'#searchForm')
																							.trigger(
																									'submit');
																				} else if (action == "etProcess") {
																					document
																							.getElementById('requestId').value = data[4];
																					document.searchForm.dispatch.value = 'displayETOProcess';
																					$(
																							'#searchForm')
																							.trigger(
																									'submit');
																				} else if (action == "autoClaveProcess") {
																					document
																							.getElementById('requestId').value = data[4];
																					document.searchForm.dispatch.value = 'displayAutoClaveProcess';
																					$(
																							'#searchForm')
																							.trigger(
																									'submit');

																				}
																			});

														}
													}
												});

							}
						});
						//added by ashok
						var myTable = $('#rejectWL').DataTable();
					   function handleSearchInput(event) {
						var searchTerm = $(this).val();

						if (/['<>]/.test(searchTerm)) {
							$(this).val("");  
							myTable.search('');  
							myTable.draw(); 
							return; 
						}
						myTable.search(searchTerm).draw();
					}
					$('.dataTables_filter input').on('input', handleSearchInput);
				    //datatable
						
	}
	$("#raisedSetTbl tbody tr").live('dblclick', function(event) {
		$(oTable.fnSettings().aoData).each(function() {
			$(this.nTr).removeClass('row_selected');
		});
		$(event.target.parentNode).addClass('row_selected');
		var aData = oTable.fnGetData(this); // get datarow
		/*assign a value to display*/
		if (null != aData && aData[8] != 'Accepted') { // null if we clicked on title row
			document.getElementById("requestId").value = aData[9];
			document.searchForm.dispatch.value = 'displayRequestCssd';
			$('#searchForm').trigger('submit');
		}
	});
	$('#search1').live('click', function(event) {
		var formStatus = $('#searchForm').validationEngine('validate');
		if (formStatus) {
			gridRefresh1();
		}
	});
	$('#search2').live('click', function(event) {

		var formStatus = $('#searchForm').validationEngine('validate');
		if (formStatus) {
			gridRefresh2();
		}
	});
	$('#search3').live('click', function(event) {
		//	$('#setName').removeClass('validate[required]');
		//$('#setId').removeClass('validate[required]');
		var formStatus = $('#searchForm').validationEngine('validate');
		if (formStatus) {
			gridRefresh3();
		}
	});
	function refresh() {
		gridRefresh3();
		gridRefresh1();
		gridRefresh2();
	}
	$(function() {
		var validOptions = ["'","|","\\","~","`"];
		previousValue = "";
		$("#setName1").autocomplete({
			minLength : 3,
			source : "ajaxAction.do?dispatch=autoCssdWL",
			open : function(event, ui) {
				$(this).autocomplete("widget").css({
					"width" : 600
				});
			},
			select : function(event, ui) {

				$(" #setName1").val(ui.item.name);
				$(" #setId1").val(ui.item.id);
				$(" #setCode1").val(ui.item.code);
				return false;
			},
			change : function(event, ui) {
				if (ui.item == null) {
					document.getElementById("setName1").value = '';
					document.getElementById("setId1").value = '';
					document.getElementById("setCode1").value = '';
					return false;
				}
			}
		}).keyup(function() {
			var isValid = false;
			for (i in validOptions) {
				if (validOptions[i] == (this.value.slice(-1))) {
					isValid = true;
				}
			}
			if (isValid) {
				this.value = previousValue
			} else {
				previousValue = this.value;
			}
		}).data("uiAutocomplete")._renderItem = function(ul, item) {
			return $("<li>").append("<a>" + item.id + "-" + item.code + "-" + item.name + "</a>")
					.appendTo(ul);

		};

	});
	$(function() {
		var validOptions = ["'","|","\\","~","`"];
		previousValue = "";
		$("#setName2").autocomplete({
			minLength : 3,
			source : "ajaxAction.do?dispatch=autoCssdWL",
			open : function(event, ui) {
				$(this).autocomplete("widget").css({
					"width" : 600
				});
			},
			select : function(event, ui) {

				$(" #setName2").val(ui.item.name);
				$(" #setId2").val(ui.item.id);
				$(" #setCode2").val(ui.item.code);
				return false;
			},
			change : function(event, ui) {
				if (ui.item == null) {
					document.getElementById("setName2").value = '';
					document.getElementById("setId2").value = '';
					document.getElementById("setCode2").value = '';
					return false;
				}
			}
		}).keyup(function() {
			var isValid = false;
			for (i in validOptions) {
				if (validOptions[i] == (this.value.slice(-1))) {
					isValid = true;
				}
			}
			if (isValid) {
				this.value = previousValue
			} else {
				previousValue = this.value;
			}
		}).data("uiAutocomplete")._renderItem = function(ul, item) {
			return $("<li>").append("<a>" + item.id + "-" +item.code + "-" + item.name + "</a>")
					.appendTo(ul);

		};

	});
	$(function() {
		var validOptions = ["'","|","\\","~","`"];
		previousValue = "";
		$("#setName3").autocomplete({
			minLength : 3,
			source : "ajaxAction.do?dispatch=autoCssdWL",
			open : function(event, ui) {
				$(this).autocomplete("widget").css({
					"width" : 600
				});
			},
			select : function(event, ui) {

				$(" #setName3").val(ui.item.name);
				$(" #setId3").val(ui.item.id);
				$(" #setCode3").val(ui.item.code);
				return false;
			},
			change : function(event, ui) {
				if (ui.item == null) {
					document.getElementById("setName3").value = '';
					document.getElementById("setId3").value = '';
					document.getElementById("setCode3").value = '';
					return false;
				}
			}
		}).keyup(function() {
			var isValid = false;
			for (i in validOptions) {
				if (validOptions[i] == (this.value.slice(-1))) {
					isValid = true;
				}
			}
			if (isValid) {
				this.value = previousValue
			} else {
				previousValue = this.value;
			}
		}).data("uiAutocomplete")._renderItem = function(ul, item) {
			return $("<li>").append("<a>" + item.id + "-" +item.code + "-" + item.name + "</a>")
					.appendTo(ul);

		};

	});
	function set(target) {
		document.saveForm.dispatch.value = target;
	}
</script>
</head>
<body id="dt_example">
	<div id="content">
		<div id="wrapper">
			<div style="" id="titletxt">
				<h3>CSSD WorkList</h3>
			</div>
			<form id="searchForm" name="searchForm" action="cssdWlAction.do"
				method="post">
				<div id="container">
					<div>
						<table>
							<tr>
								<td>From Date</td>
								<td><input type="text" id="fromDate" name="fromDate"
									class="input_field_medium validate[custom[custdate],past[now]] text-input datepicker" /></td>
								<td>To Date &nbsp;</td>
								<td><input type="text" id="toDate" name="toDate"
									class="input_field_medium validate[custom[custdate],future[#fromDate],past[now]] text-input datepicker" /></td>
								<td align="right" width="53%"><a
									href="javascript:refresh();"><b>Refresh</b></a></td>
							</tr>
						</table>
						<table width="100%">
							<tbody>
								<tr align="left">
									<td>
										<fieldset class="step">
											<legend>New Set</legend>
										</fieldset>
									</td>
								</tr>
							</tbody>
						</table>
						<table>
							<tr></tr>
							<tr>
								<td>Set Name</td>
								<td><input type="text" id="setName1" name="setName1" /></td>
								<td>Set Code</td>
								<td><input type="hidden" id="setId1" name="setId1" /><input
									type="text" id="setCode1" name="setCode1" readonly=""/></td>
								<td>Ward Name</td>
								<td><select name="departmentId1" id="departmentId1"
									class="input_field_mdropdown validate">
										<option value="">Select</option>
										<%
											try {
												Hashtable ht = util.getWardNames();
												ArrayList listOfIds = (ArrayList) ht.get("Ids");
												String id = "";
												String desc = "";
												for (int i = 0; i < listOfIds.size(); i++) {
													id = listOfIds.get(i).toString();
													desc = ht.get(id).toString();
										%>
										<option value="<%=id%>">
											<%=desc%></option>
										<%
											}
											} catch (Exception e) {
												e.printStackTrace();
											}
										%>
								</select></td>
								<td><input type="button" id="search1" name="search1"
									value="Search" /></td>
							</tr>
						</table>
					</div>
					<div id="demo_jui">
						<table id="raisedSetTbl" class="display" width="100%">
							<thead>
								<tr>
									<th>Ward Name</th>
									<th>Set Name</th>
									<th>Set Id</th>
									<th>Set Code</th>
									<th>Quantity</th>
									<th>Requested By</th>
									<th>D&T of Request</th>
									<th>Item Issued D&T</th>
									<th>Status</th>
									<th>Request Id</th>
									<th>check Val</th>
									<th>Issued Quantity</th>
								</tr>
							</thead>
							<tbody>
							</tbody>
						</table>
						<table width="100%">
							<tbody>
								<tr align="left">
									<td>
										<fieldset class="step">
											<legend>Sets for Sterilization</legend>
										</fieldset>
									</td>
								</tr>
							</tbody>
						</table>
						<table>
							<tr></tr>
							<tr>
								<td>Set Name</td>
								<td><input type="text" id="setName2" name="setName2" /></td>
								<td>Set Code</td>
								<td><input type="hidden" id="setId2" name="setId2" /><input
									type="text" id="setCode2" name="setCode2" readonly="" /></td>
								<td>Ward Name</td>
								<td><select name="departmentId2" id="departmentId2"
									class="input_field_mdropdown validate">
										<option value="">Select</option>
										<%
											try {
												Hashtable ht = util.getWardNames();
												ArrayList listOfIds = (ArrayList) ht.get("Ids");
												String id = "";
												String desc = "";
												for (int i = 0; i < listOfIds.size(); i++) {
													id = listOfIds.get(i).toString();
													desc = ht.get(id).toString();
										%>
										<option value="<%=id%>">
											<%=desc%></option>
										<%
											}
											} catch (Exception e) {
												e.printStackTrace();
											}
										%>
								</select></td>
								<td><input type="button" id="search2" name="search2"
									value="Search" /></td>
							</tr>
						</table>
					</div>
					<div id="demo_jui">
						<table id="setForSterilizationTbl" class="display" width="100%">
							<thead>
								<tr>
									<th>Ward Name</th>
									<th>Set Name</th>
									<th>Set Id</th>
									<th>Set Code</th>
									<th>Send Set Id</th>
									<th>Quantity</th>
									<th>Sent By</th>
									<th>D&T of Request</th>
									<th>Type of Sterilization</th>
									<th>Status</th>
									<th >Batch No.</th>
								</tr>
							</thead>
							<tbody>
							</tbody>
						</table>
						<table width="100%">
							<tbody>
								<tr align="left">
									<td>
										<fieldset class="step">
											<legend>Rejected / Recall / Returned</legend>
										</fieldset>
									</td>
								</tr>
							</tbody>
						</table>
						<table>
							<tr></tr>
							<tr>
								<td>Set Name</td>
								<td><input type="text" id="setName3" name="setName3" /></td>
								<td>Set Code</td>
								<td><input type="hidden" id="setId3" name="setId3" /><input
									type="text" id="setCode3" name="setCode3" readonly=""/></td>
								<td>Ward Name</td>
								<td><select name="departmentId3" id="departmentId3"
									class="input_field_mdropdown validate">
										<option value="">Select</option>
										<%
											try {
												Hashtable ht = util.getWardNames();
												ArrayList listOfIds = (ArrayList) ht.get("Ids");
												String id = "";
												String desc = "";
												for (int i = 0; i < listOfIds.size(); i++) {
													id = listOfIds.get(i).toString();
													desc = ht.get(id).toString();
										%>
										<option value="<%=id%>">
											<%=desc%></option>
										<%
											}
											} catch (Exception e) {
												e.printStackTrace();
											}
										%>
								</select></td>
								<td><input type="button" id="search3" name="search3"
									value="Search" /></td>
							</tr>
						</table>
					</div>
					<div id="demo_jui">
						<table id="rejectWL" class="display" width="100%">
							<thead>
								<tr>
									<th>Ward Name</th>
									<th>Set Name</th>
									<th>Set Id</th>
									<th>Set Code</th>
									<th>Request Id</th>
									<th>Quantity</th>
									<th>Rejected/Recall/Returned By</th>
									<th>Reason</th>
									<th>D&T of Request</th>
									<th>Type of Sterilization</th>
									<th>Status</th>
								</tr>
							</thead>
							<tbody>
							</tbody>
						</table>
					</div>
					<input type="hidden" name="dispatch" id="dispatch" /> <input
						type="hidden" name="requestFrom" id="requestFrom" /> <input
						type="hidden" name="requestId" id="requestId" /> <input
						type="hidden" name="sendsetId" id="sendsetId" />
					<input type="hidden" name="checkVal" id="checkVal" /> 

			</form>
		</div>
	</div>
	</div>
	<ul id="myMenu" class="contextMenu">
		<li><a href="#decontamination">Decontamination</a></li>
		<li><a href="#inspection">Inspection</a></li>
		<li><a href="#etProcess">ETO/PLASMA process</a></li>
		<li><a href="#autoClaveProcess">Autoclave Process</a></li>
	</ul>
	<ul id="myMenu2" class="contextMenu">
		<li><a href="#reject">Accept/Reject</a></li>
		<li><a href="#decontamination">Decontamination</a></li>
		<li><a href="#inspection">Inspection</a></li>
		<li><a href="#eto">ETO/PLASMA</a></li>
		<li><a href="#autoclave">Autoclave Processing</a></li>
	</ul>
	<ul id="myMenu3" class="contextMenu">
		<li><a href="#recallset">Recall Set</a></li>
	</ul>
	<!--	<li ><a href="#miscellaneouseto">Miscellaneouseto</a></li>
			<li ><a href="#miscellaneousautoclave">Miscellaneousautoclave</a></li>-->
</body>