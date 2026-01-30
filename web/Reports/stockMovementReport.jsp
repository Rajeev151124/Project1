<%@page import="com.cgsl.neura.bean.PaymentDetailsTbl"%>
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
<%@ page import="java.util.Set"%>
<%@ page import="com.cgsl.neura.bean.IpdFinalReportVO" %>
<%@ page import="java.text.DecimalFormat" %>
<%@ page import="java.text.NumberFormat" %>
<%@ page import="java.math.RoundingMode" %>
<%@ page import="java.util.Calendar"%>
<%@ page import="java.util.Hashtable"%>

<%		
	TokenProcessor tp		=	TokenProcessor.getInstance();
	Utility util 			= 	Utility.getInstance();
	SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
	
	SimpleDateFormat sdf3	=	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat  sdf1  = new SimpleDateFormat("dd/MM/yyyy");
	DecimalFormat df = new DecimalFormat("#0.00");
	tp.saveToken(request);
	ArrayList list	=	new ArrayList();
		if(request.getAttribute("paymentCategoryList")!=null){
			list	=	(ArrayList)request.getAttribute("paymentCategoryList");
		}
		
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
			function MM_openBrWindow(theURL,winName,features) { 	
				targetWin 			= 	window.open(theURL,winName,features);
				if(targetWin != null ) {
					targetWin.focus();
				}	
			}
			$(document).ready(function () {
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
				<%	Date fromDate		= null;
					Date toDate			= null;
					String storeId      	= null;	
					 String material         = "";
					if(request.getAttribute("fromDate")!=null && !request.getAttribute("fromDate").equals("")){
						fromDate	=	(Date)request.getAttribute("fromDate");%>
						document.getElementById('fromDate').value='<%=sdf1.format(fromDate)%>';
						document.getElementById('frDate').value='<%=sdf.format(fromDate)%>';
				<%	}
					if(request.getAttribute("toDate")!=null && !request.getAttribute("toDate").equals("")){
						toDate	=	(Date)request.getAttribute("toDate");%>
						document.getElementById('toDate').value='<%=sdf1.format(toDate)%>';
						document.getElementById('tDate').value='<%=sdf.format(toDate)%>';
				<%	}
				if(request.getAttribute("storeId")!=null && !request.getAttribute("storeId").equals("")){
							storeId	=	(String)request.getAttribute("storeId");%>
							$("select[name='storeId'] option[value='<%=storeId%>']").attr("selected", true);
							$("select[name='storeId'] option[value!='<%=storeId%>']").attr("disabled", true);
					<%	}
				if(request.getAttribute("materialDesc")!=null && !request.getAttribute("materialDesc").equals("")){
					material		=	request.getAttribute("materialDesc").toString();%>;
					document.getElementById('materialDesc').value='<%=material%>';
					
			<%	}
					if(request.getAttribute("displayTable")!=null && !request.getAttribute("displayTable").equals("")){	%>
						finalReport();
						document.getElementById('FinalReportTbl').style.display	=	"table";
						document.getElementById("rprtText").innerHTML='STOCK MOVEMENT REPORT';
				<%	}%>	
			}		
			);			
			function finalReport(){	
			var	str = 'Stock Movement Report';
				$("#pdf").live('click',function()
			{
				generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#FinalReportTbl','<%=userName%>');
			});
					$("#FinalReportTbl").dataTable( {
						"oTableTools" : {
							"sSwfPath" : "grid/media/swf/copy_csv_xls_pdf.swf",
							"aButtons" : [ {
								"sExtends" : "xls",
								"sTitle" : str.toUpperCase()
										+ "  From Date  "
										+ document.getElementById('frDate').value,
								"bShowAll" : false
							} ]
						},	
							"sDom": 'W T<"clear">lfrtip',
							"bJQueryUI": true,
							"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
							"sPaginationType": "full_numbers",
							"aoColumns": [	{  "sName": "SNO" },
											//{  "sName": "COUNTRY NAME" },
											{ "sName": "IP" },
											{ "sName": "OP" },
											{ "sName": "TOTAL FOR THE DAY" },
											{ "sName": "CREDIT"},
											{ "sName": "TOTAL"},
											{ "sName": "CASH"},
											{ "sName": "CREDIT"},
											{ "sName": "PHARMACY"},
											{ "sName": "PHARMACY"},
{ "sName": "PHARMACY"},
{ "sName": "PHARMACY"},	
{ "sName": "PHARMACY"},											
											
											{ "sName": "UNIT NAME"}
											],
								 
				 "fnFooterCallback": function ( nRow, aaData, iStart, iEnd, aiDisplay ) {
								var row	=	aiDisplay.toString().split(",");
								
								var totalBillAmt1 = 0;
								var totalBillAmt2 = 0;
								var totalBillAmt3 = 0;
								var totalBillAmt4 = 0;
								var totalBillAmt5 = 0;
								var totalBillAmt6 = 0;
								var totalBillAmt7 = 0;
								var totalBillAmt8 = 0;
								var totalBillAmt9 = 0;
								var totalBillAmt10 = 0;
								var totalBillAmt11 = 0;
								
								
							
								if(row.length>=1 && aiDisplay.toString()!=""){
									for ( var i=0 ; i<row.length; i++ ){
										 totalBillAmt1 += aaData[row[i]][3]*1;	
										  totalBillAmt2 += aaData[row[i]][4]*1;
											totalBillAmt3 += aaData[row[i]][5]*1; 
											totalBillAmt4 += aaData[row[i]][6]*1; 
											totalBillAmt5 += aaData[row[i]][7]*1; 
											 totalBillAmt6 += aaData[row[i]][8]*1;
											 totalBillAmt7 += aaData[row[i]][9]*1;
											totalBillAmt8 += aaData[row[i]][10]*1;
											totalBillAmt9 += aaData[row[i]][11]*1;
											totalBillAmt10 += aaData[row[i]][12]*1;
											totalBillAmt11 += aaData[row[i]][13]*1;
											
											
										   
											
											
										
									}
									document.getElementById("totalBillAmt1").innerHTML=totalBillAmt1.toFixed(2);
									document.getElementById("totalBillAmt2").innerHTML=totalBillAmt2.toFixed(2);
									document.getElementById("totalBillAmt3").innerHTML=totalBillAmt3.toFixed(2);
									document.getElementById("totalBillAmt4").innerHTML=totalBillAmt4.toFixed(2);
									document.getElementById("totalBillAmt5").innerHTML=totalBillAmt5.toFixed(2);
									document.getElementById("totalBillAmt6").innerHTML=totalBillAmt6.toFixed(2);
									document.getElementById("totalBillAmt7").innerHTML=totalBillAmt7.toFixed(2);
									document.getElementById("totalBillAmt8").innerHTML=totalBillAmt8.toFixed(2);
									document.getElementById("totalBillAmt9").innerHTML=totalBillAmt9.toFixed(2);
									document.getElementById("totalBillAmt10").innerHTML=totalBillAmt10.toFixed(2);
									document.getElementById("totalBillAmt11").innerHTML=totalBillAmt11.toFixed(2);
									
									
									
									
								}
							  }			 
				});
			} 

			function closeWin(){
				if(wind && wind.open() && !wind.closed)wind.close();
			}
			
			function exportToExcelFun() {
			var str="Stock Movement Report";
				
						$j('#FinalReportTbl').table2excel({
							include: ".noExl",
							name: "Excel Document Name",
							filename: str.toUpperCase()
									+ "  From Date  "
									+ document.getElementById('frDate').value
									+ "  To Date  "
									+ document.getElementById('tDate').value+ ".xls",
							fileext: ".xls",
							exclude_img: true,
							exclude_links: true,
							exclude_inputs: true
							
						});
				
			}
			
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
			
			
			
		</script>
		
	</head>
	<body>
		<div id="content">            
			<div id="wrapper_report">
				<div style="" id="titletxt">
					<h3>STOCK MOVEMENT REPORT</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="stockMovementReportAction.do" method="post">	
				<table>
					<tr>
					<% 	Date d= new Date();
							Calendar cal2					=	Calendar.getInstance();
							String currDate=sdf1.format(d);%>
						<td>From Date<span class="mandatory">*</span></td>
						<td>
							<input type="text" id="fromDate" name="fromDate" style="background-color: #ECF6C3;" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker" value='<%=currDate%>'/>
							<input type="hidden" name="frDate" id="frDate"/>
						</td>
						<td>To Date<span class="mandatory">*</span></td>
						<td>
							<input type="text" id="toDate" name="toDate" style="background-color: #ECF6C3;" class="input_field_medium validate[required,custom[custdate],future[#fromDate],past[now]] text-input datepicker"value='<%=currDate%>'/>
							<input type="hidden" name="tDate" id="tDate"/>
						</td>
					</tr>
					<tr>					
						<td>Store Id<span class="mandatory">*</span></td>
						<td>
							<select name="storeId" id="storeId" style="background-color: #ECF6C3;width:180px;" class=" input_field_ldropdown validate[required]" >
								<option value="">Select</option>
						<%		try {
									Hashtable ht		= 	util.getStoreList();
									ArrayList listOfIds =	(ArrayList)ht.get("Ids");
									Integer id			=	0;
									String desc			=	"";
									if(listOfIds != null && listOfIds.size()>0){
										int listOfIdsSize	=	listOfIds.size();
										for(int i=0;i<listOfIdsSize;i++) {
											id 			= 	Integer.parseInt(listOfIds.get(i).toString());
											desc 		= 	ht.get(id).toString();	%>
											<option value="<%=id%>"> <%=desc%></option>				 
						<%				}
									}ht.clear();
								}catch(Exception ex) {
									ex.printStackTrace();
								} 	%>
							</select>
						</td>
						
							<td>Material Name<span class="mandatory">*</span></td>
						   <td><input type="text" id="materialDesc" name="materialDesc"  style="background-color: #ECF6C3;width:160px;" class="input_field_large validate[]"/>
							<input type="hidden" id="materialId" name="materialId" /><input type="hidden" id="genericName" name="genericName" />
						</td>
					</tr>
				</table>	
				<table width="100%">								
					<tr>
						<th class="tblFooters" align="right" colspan="2">
							<input type="submit" id="printReport" name="printReport" value="Search"/>
							<input type="reset" id="reset" name="reset" value="Reset" />
						</th>
					</tr>
				</table>
				
				<table>
					<tr>
						<td><h3 id="rprtText"></h3></td>
					</tr>
				</table>
				
				<input type="button" id="exportToExcel" name="exportToExcel"  value="Export to Excel" align="right" style="text-align: right;float:right;" onclick="exportToExcelFun()">
				
				<div id="demo_jui">
					<table id="FinalReportTbl" name="FinalReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No</th>
								<th>Material Id</th>
								<th>Material Desc</th>
								<th>Opening Stock Qty</th>
						        <th>Dept Receive Qty</th>
								<th>Purchase Qty</th>
								<th>Stock Recon Inward</th>
								<th>Dept Issue </th>
								<th>Dept Issue Price</th>
								<th>Sale Qty</th>
								<th>Sale Value </th>
								<th >Consumption Qty</th>
								<th>Stock Recon  Outward (P)</th>
								<th>Closing Stock</th>
								
							</tr>
						</thead>
						<tbody>
						<% if(list!=null && list.size()>0){%>
						<% int j=0;
								for (int i = 0; i < list.size(); i++){
									Object[] obj = (Object[])list.get(i);
									j++;%>
									<tr>
									<%	if(obj!=null){%>
											<td><%=j%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>0 && obj[0]!=null){%>
											<td><%=obj[0].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>1 && obj[1]!=null){%>
											<td><%=obj[1].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>2 && obj[2]!=null){%>
											<td><%=obj[2].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>3&& obj[3]!=null){%>
											<td><%=obj[3].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>4 && obj[4]!=null){%>
											<td><%=obj[4].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>5 && obj[5]!=null){%>
											<td><%=obj[5].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>6 && obj[6]!=null){%>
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
									<%	}if(obj.length>9 && obj[9]!=null){%>
											<td><%=obj[9].toString()%></td>
									<%	}else{%>
									<td></td>
									<%	}if(obj.length>10 && obj[10]!=null){%>
											<td><%=obj[10].toString()%></td>
									<%	}else{%>
									<td></td>
									<%	}if(obj.length>11 && obj[11]!=null){%>
											<td><%=obj[11].toString()%></td>
									<%	}else{%>
									<td></td>
									
									<%	}if(obj.length>12 && obj[12]!=null){%>
											<td><%=obj[12].toString()%></td>
									<%	}else{%>
									<td></td>
									
									<%	}%>											
									</tr>
						<%		}list.clear();%>
						
						<%}%>	
						</tbody>
						<tfoot>
								<tr>
									<td></td>
									<td></td>
									<td><b>Total</b></td>
									<td id="totalBillAmt1" style="font-weight:bold;" align="centre"></td>
									<td id="totalBillAmt2" style="font-weight:bold;" align="centre"></td>
									<td id="totalBillAmt3" style="font-weight:bold;" align="centre"></td>
									<td id="totalBillAmt4" style="font-weight:bold;" align="centre"></td>
									<td id="totalBillAmt5" style="font-weight:bold;" align="centre"></td>
									<td id="totalBillAmt6" style="font-weight:bold;" align="centre"></td>
									<td id="totalBillAmt7" style="font-weight:bold;" align="centre"></td>
									<td id="totalBillAmt8" style="font-weight:bold;" align="centre"></td>
									<td id="totalBillAmt9" style="font-weight:bold;" align="centre"></td>
									<td id="totalBillAmt10" style="font-weight:bold;" align="centre"></td>
									<td id="totalBillAmt11" style="font-weight:bold;" align="centre"></td>
									
									
								
								</tr>
							</tfoot>
							<input type="hidden" name="dispatch" id="dispatch"/>	
					</table>
				</div>	
				<style type="text/css">
					#FinalReportTbl td, th {
						font-size: 10px;
					}
				</style>
				</form>
			</div>
		</div>
	</body>
	