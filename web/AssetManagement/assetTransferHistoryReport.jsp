<%@page import="com.cgsl.neura.bean.EpisodeServiceRenderedTbl"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Date"%>
<%		
	TokenProcessor tp		=	TokenProcessor.getInstance();
	Utility util 			= 	Utility.getInstance();
	SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdf2	=	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdf3	=	new SimpleDateFormat("dd/MM/yyyy hh:mm");
	tp.saveToken(request);
	ArrayList list	=	null;
	HttpSession	session1					=	request.getSession(false);
	String userName		=	session1.getAttribute("LoginUser").toString();
	
	%>
	<head>
		<script type="text/javascript" src="js/validations.js"></script>
		<script type="text/javascript" src="js/ajax.js"></script>	
		<script type="text/javascript" src="js/pdfmake.js"></script>
		<script type="text/javascript"src="js/vfs_fonts.js"></script>
		<script type="text/javascript"src="js/generic.js"></script>
		
		<script>
			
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
			
			$(document).ready(function () {
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});	
					<%	SimpleDateFormat sdf1=new SimpleDateFormat("dd/MM/yyyy");
						Date fromDate			= null;
						Date toDate			= null;
						String reportCategory	= "";
						if(request.getAttribute("fromDate")!=null && !request.getAttribute("fromDate").equals("")){
							fromDate	=	(Date)request.getAttribute("fromDate");%>
							document.getElementById('fromDate').value='<%=sdf1.format(fromDate)%>';
							document.getElementById('frDate').value='<%=sdf.format(fromDate)%>';
					<%	}
						if(request.getAttribute("toDate")!=null && !request.getAttribute("toDate").equals("")){
							toDate	=	(Date)request.getAttribute("toDate");%>
							document.getElementById('toDate').value='<%=sdf1.format(toDate)%>';
							document.getElementById('tDate').value='<%=sdf.format(toDate)%>';
					<%	} %>
					<%	if(request.getAttribute("reportCategoryList")!=null){
							list	=	(ArrayList)request.getAttribute("reportCategoryList");%>
							assetTransferReport();
							document.getElementById('assetReportTbl').style.display	=	"table";	
					<%	}%>
							
			});			
			
			function assetTransferReport(){	
				str = 'Asset Transfer Report';
				$("#pdf").live('click',function()
				{
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#assetReportTbl','<%=userName%>');
				});
				$("#assetReportTbl").dataTable( {
							"oTableTools": {
								"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
								"aButtons": [
									
									{
										"sExtends": "xls",
										"sTitle": "Asset Transfer Report"+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
										"bShowAll": false
									}
								]
							},
							"sDom": 'W T<"clear">lfrtip',
							"bJQueryUI": true,
							"sPaginationType": "full_numbers",
							"aoColumns": [	{  "sName": "sNo" },
							              	{  "sName": "companyCode" },
											{ "sName": "AssetClass" },
											{ "sName": "AssetName" },
											{ "sName": "SenderLocation"},
											{ "sName": "amount"},
											{ "sName": "receivingLocation"},
											{ "sName": "generatedTime"}
										]
				});
			}
				
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper_report">
				<div style="" id="titletxt">
					<h3>Asset Transfer History  Reports</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="assetTransferHistoryReportAction.do" method="post">		
					<table>
						<tr>
							<td id="fromDateLbl">From Date<span class="mandatory">*</span></td>
							<td><input type="text" id="fromDate" name="fromDate" style="background-color: #ECF6C3;" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker"/>
								<input type="hidden" name="frDate" id="frDate"/></td>
							<td id="toDateLbl">To Date<span class="mandatory">*</span></td>
							<td><input type="text" id="toDate" name="toDate" style="background-color: #ECF6C3;" class="input_field_medium validate[required,custom[custdate],future[#fromDate],past[now]] text-input datepicker"/>
								<input type="hidden" name="tDate" id="tDate"/>
							</td>
							<td style="display:none;">Service Category<span class="mandatory">*</span></td>
							<td style="display:none;"><select style="background-color: #ECF6C3;" name="reportCategory" id="reportCategory" class="validate[required]">	
									<option value="">Select</option>
									<option value="radiology">Radiology</option>
								</select>
							</td>
						</tr>
						
					</table>	
					<table width="100%">								
						<tr>
							<th class="tblFooters" align="right" colspan="2">
								<input type="submit" id="printReport" name="printReport" value="Search" onclick="set('getAssetTransferHistoryReport')" />
								<input type="hidden" id="dispatch" name="dispatch" />
							</th>
						</tr>
					</table>
					<table>
						<tr>
							<td><h3 id="rprtText"></h3></td>
						</tr>
					</table>
					<input type="button" name="PDF" id="pdf" value="PDF to Print" align="right" style="text-align: right;float:right;"/>
					<table id="assetReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No</th>
								<th>Company Code</th>
								<th>Asset Class</th>
								<th>Asset Name</th>
								<th>Sender Location</th>
								<th>Amount</th>
								<th>Receiving Location</th>
								<th>Generated Time</th>
							</tr>
						</thead>
						<tbody>
							<% 	
								if(list!=null && list.size()>0){ 
									int listSize	=	list.size();
									for(int i = 0; i < listSize; i++){
										Object[] ep = (Object[])list.get(i);%>
										<tr>
											<td align="center"><%=i+1%></td>
									<%	if(ep.length>0 && ep[0]!=null){%>
											<td><%=ep[0].toString()%></td>
									<%	}else{ %>
											<td></td>
									<%	}if(ep.length>1 && ep[1]!=null){%>
											<td><%=ep[1].toString()%></td>
									<%	}else{ %>
											<td></td>
									<%	}if(ep.length>2 && ep[2]!=null){%>
											<td><%=ep[2].toString()%></td>
									<%	}else{ %>
											<td></td>
									<%	}if(ep.length>3 && ep[3]!=null){%>
											<td><%=ep[3].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(ep.length>4 && ep[4]!=null){%>
											<td><%=ep[4].toString()%></td>
									<%	}else{ %>
											<td></td>
									<%	}if(ep.length>5 && ep[5]!=null){%>
											<td><%=ep[5].toString()%></td>
									<%	}else{ %>
											<td></td>
									<%	} %>
				                	<% if(ep.length>6 && ep[6]!=null){%>
											<td><%=sdf3.format(ep[6])%></td>
									<%	}else{ %>
											<td></td>
									<%	} %>
									</tr>
								  <%}list.clear();%>
						<%		}%>
						</tbody>
					</table>
					
				</form>
				<style type="text/css">
				#assetReportTbl td, th {
					font-size: 10px;
				}
			</style>
			</div>
			
		</div>
	</body>