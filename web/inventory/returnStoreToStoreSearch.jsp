<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.IndentVO" %>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Date"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Hashtable"%>

<%
	TokenProcessor tp		=	TokenProcessor.getInstance();
	Utility util 			= 	Utility.getInstance();
	SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdf1	=	new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdfDate=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
	Date d = new Date();
	String currDate=sdf.format(d);
	tp.saveToken(request);
	ArrayList<Object[]> list	=	new ArrayList<Object[]>();
%>

	<head>
		<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
		<script type="text/javascript" src="js/validations.js"></script>
		<script type="text/javascript" src="js/ajax.js"></script>
		<script type="text/javascript"src="js/vfs_fonts.js"></script>
		<script type="text/javascript"src="js/generic.js"></script>
		<script type="text/javascript">
			
			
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
					//gridRefresh();	
			});
			
		$(document).ready(function () {
			$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});	
			$('#fromDate').val('<%=currDate%>');
			$('#toDate').val('<%=currDate%>');
			gridRefresh();
		<%	if(request.getAttribute("returnMaterialPrintId")!=null && !request.getAttribute("returnMaterialPrintId").equals("")){
				String recId	=	request.getAttribute("returnMaterialPrintId").toString();%>
				printFile('<%=recId%>');
		<%	}if(request.getAttribute("storeToStoreList")!=null && !request.getAttribute("storeToStoreList").equals("")){
				list	=	(ArrayList)request.getAttribute("storeToStoreList");
			}%>
		<%	if(request.getAttribute("returnMaterialApprovePrintId")!=null && !request.getAttribute("returnMaterialApprovePrintId").equals("")){
				String recId	=	request.getAttribute("returnMaterialApprovePrintId").toString();
				System.out.println("*****************************");
				String args[] =recId.split("-");
				String randomNo = args[1];
				recId =args[0];%>
				printFile1('<%=recId%>','<%=randomNo%>');
        <%}%>				
		
			
		function printFile1(returnId,randomNo){
			wind = window.open("Prints/"+randomNo+"MaterialTransferReturnApprove"+returnId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
			wind.window.focus();
		} 
		});	
		
		function printFile(returnId){
			wind = window.open("Prints/MaterialTransferReturn"+returnId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
			wind.window.focus();
		} 
			
		function search(){
			gridRefresh();
		}
		function gridRefresh() {
			var fromDate=	document.getElementById("fromDate").value;
			var toDate	=	document.getElementById("toDate").value;
			var status	=	document.getElementById("status").value;
			var oTable1 = $("#searchReturn").dataTable();
			oTable1.fnDestroy();
			oTable		=	$("#searchReturn").dataTable({
										//"bServerSide": true,
										//"sAjaxSource": "searchReturnStoretoStoreAction.do?dispatch=searchReturnStoreToStore&fromDate="+fromDate+"&toDate="+toDate+"&status="+status,
										//"bProcessing": true,
										"sPaginationType": "full_numbers",
										"aLengthMenu": [ [10,25, 50, 100,100000], [10,25, 50, 100, "ALL"]],
										"iDisplayLength": 10,
										"bJQueryUI": true,
										"aoColumns": [	{  "sName": "returnHdrId","bSortable": true},										
														{ "sName": "from Strore"},
														{ "sName": "to Store"},
														{ "sName": "Status"},
														{ "sName": "requestedBy"},
														{ "sName": " requestedDate"},														
														{
															"aTargets": [0],
															"fnCreatedCell" : function(nTd, sData, oData, iRow, iCol){
																var b = $('<button style="margin:0">Print</button>');
																b.button();
																b.on('click',function(){
																	document.getElementById("returnHeaderId").value=oData[0];
																	document.searchForm.dispatch.value	=	'printForMaterialReturn';
																	$("#searchForm")[0].submit();
																});
																$(nTd).empty();
																$(nTd).prepend(b);
															
															},"bSortable": false
														},
														{
															"aTargets": [0],
															"fnCreatedCell" : function(nTd, sData, oData, iRow, iCol){
																var approveFlag= oData[7];
																var flag=false;
																if(approveFlag=='Request Raised'){
																	flag =true;
																} 
																var b;
																
																if(flag){
																	b = $("<button style='margin:0'"+(flag ? "disabled":"")+">Print</button>");
																}else{
																	b = $('<button style="margin:0">Print</button>');
																}
																b.button();
																b.on('click',function(){
																	//if(!flag) return;
																	//alert("*click**"+flag);
																	document.getElementById("returnHeaderId").value=oData[0];
																	document.getElementById("returnHeaderApprove").value="Print"
																	document.searchForm.dispatch.value	=	'printForMaterialReturn';
																	$("#searchForm")[0].submit();
																});
																$(nTd).empty();
																$(nTd).prepend(b);
															
															},"bSortable": false
														}
														
														
													],
															
								} );
		}
		
		$('#searchReturn tbody tr').live('dblclick', function (event) {
			var aData = oTable.fnGetData(this); // get datarow
			document.getElementById('returnHeaderId').value	=	aData[0];
			document.searchForm.dispatch.value	=	'displayReturnTransfer';
			$('#searchForm').trigger('submit');
			
		});
		$('#search').live('click', function (event) {
			$('#fromStore').removeClass('validate[required]');
			$('#toStore').removeClass('validate[required]');
			var formStatus = $('#searchForm').validationEngine('validate');
			if(formStatus) {
				document.searchForm.dispatch.value="searchReturnStoreToStore";
			}
		});
		var oTable;
		
		function refresh(){
			gridRefresh();
		}
		
		
	</script>
	</head>
	<body>
		<div id="dialog_form" title="Cancel Bed"></div>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Search Return From Store : To Store</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="searchReturnStoretoStoreAction.do" method="post">	
					<div id="container">	
						<div>
							<table width="100%">
								<tr>
									<td>From Date<span class="mandatory">*</span></td>
									<td><input type="text" id="fromDate" name="fromDate" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker" /></td>
									<td>To Date<span class="mandatory">*</span></td>
									<td><input type="text" id="toDate" name="toDate" class="input_field_medium validate[required,custom[custdate],future[#fromDate],past[now]] text-input datepicker" /></td>
									<td>Status</td>
									<td>
										<select name="status" id="status" class=" input_field_ldropdown" >
											<option value="">Select</option>
											<option value="Request Raised">Request Raised</option>
											<option value="Approved">Approved</option>
											<option value="Partial Approve">Partial Approved/DisApproved</option>
											<option value="Disapproved">Disapproved</option> 
										</select>
									</td>
									<td align="right"><input type="submit" id="search" name="search" value="Search" /></td>
								</tr>
							</table>
						</div>				
						<div id="demo_jui">
							<table id="searchReturn"  class="display" width="100%">
								<thead>
									<tr>
										 <th>S.No.</th>
										 <th>From Store</th>
										 <th>To Store</th>
										 <th>Status</th>
										 <th>Requested By</th>
										 <th>Requested Date/Time</th>
										 <th>Print</th>
										 <th>Ack Print</th>
									</tr>
								</thead>
								<tbody>
								<% if(list!=null && list.size()>0){
								int size	=	list.size();
								for(int i = 0; i < size; i++){ 					    	  
									Object[] ed	=	(Object[])list.get(i);		%>
									<tr>
									<%	
										if(ed[0]!=null && !ed[0].equals("")){%>
											<td><%=ed[0]%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(ed[3]!=null && !ed[3].equals("")){%>
											<td><%=ed[3]%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(ed[4]!=null && !ed[4].equals("")){%>
											<td><%=ed[4]%></td>
									<%	}else{%>
											<td></td>
									<%	}if(ed[9]!=null && !ed[9].equals("")){%>
											<td><%=ed[9]%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(ed[2]!=null && !ed[2].equals("")){%>
											<td><%=ed[2]%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(ed[5]!=null && !ed[5].equals("")){%>
										<td><%=sdfDate.format(ed[5])%></td>
									 <%	}else{%>
										<td></td>
									<%	}%>	
									<td></td>
									<%  System.out.println("*******ed[9]*******"+ed[9]);
										System.out.println("*******ed[10]*******"+ed[10]);
										if(ed[9]!=null && !ed[9].equals("")){System.out.println("*******if]*******"+ed[9]);%>
										  <td><%=ed[9]%></td>
									 <%	}else{%>
										<td></td>
									 <%}%>
									 
									</tr>
							<% 	 }
							} %>
								 </tbody>
							</table>
						</div>
					</div>	
						<input type="hidden" name="dispatch" id="dispatch"/>
						<input type="hidden" name="returnHeaderId" id="returnHeaderId"/>
						<input type="hidden" name="returnHeaderApprove" id="returnHeaderApprove"/>
				</form>
			</div>
		</div>
	</body>

				        
			
			