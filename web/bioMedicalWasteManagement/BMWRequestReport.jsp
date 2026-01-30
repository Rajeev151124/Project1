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
<%@ page import="com.cgsl.neura.bean.BMWRequestReport" %>
<%@ page import="java.text.DecimalFormat" %>
<%@ page import="java.text.NumberFormat" %>
<%@ page import="java.math.RoundingMode" %>
<%		
	TokenProcessor tp		=	TokenProcessor.getInstance();
	Utility util 			= 	Utility.getInstance();
	SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
	DecimalFormat df = new DecimalFormat("#0.00");
	tp.saveToken(request);
	ArrayList list	=	new ArrayList();

		if(request.getAttribute("bmwList1")!=null){
			list	=	(ArrayList)request.getAttribute("bmwList1");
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
					String color          ="";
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
				if(request.getAttribute("color")!=null && !request.getAttribute("color").equals("")){
						color	=	(String)request.getAttribute("color");%>
						document.getElementById('color').value='<%=color%>';
						document.getElementById('color').value='<%=color%>';
				<%	}
			 	if(request.getAttribute("displayTable1")!=null && !request.getAttribute("displayTable1").equals("")){	%>
						finalReport();
						document.getElementById('FinalReportTbl').style.display	=	"table";
						document.getElementById("rprtText").innerHTML='REQUEST REPORT';
				<%	}%>	
					
			});	
function set(target) {
				
				document.saveForm.dispatch.value=target;
				
			}			
			 function finalReport(){
			var	str = 'Request Report';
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
										+ document.getElementById('frDate').value
										+ "  To Date  "
										+ document.getElementById('tDate').value,
								"bShowAll" : false
							} ]
						},	
							"sDom": 'W <"clear">lfrtip',
							"bJQueryUI": true,
							"sPaginationType": "full_numbers",
							"aoColumns": [	{  "sName": "S.No" },
											{ "sName": "Color" },
											{ "sName": "Quantity" },
											{ "sName": "Weight in Kgs" },
											{ "sName": "Requested by" },
											{ "sName": "Requested From" },
											{  "sName": "Date" }
											],
							"fnFooterCallback": function ( nRow, aaData, iStart, iEnd, aiDisplay ) {
								var row	=	aiDisplay.toString().split(",");
								var totalQuantity = 0;
								var totalWeightinKgs = 0;
								
								if(row.length>=1 && aiDisplay.toString()!=""){
									for ( var i=0 ; i<row.length; i++ ){	
										totalQuantity += aaData[row[i]][2]*1;
										totalWeightinKgs += aaData[row[i]][3]*1;
										
									}
									document.getElementById("totalQuantity").innerHTML=totalQuantity;
									document.getElementById("totalWeightinKgs").innerHTML=totalWeightinKgs;
									
								}
							  }
				});
			} 
			
			function closeWin(){
				if(wind && wind.open() && !wind.closed)wind.close();
			}  
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper_report">
				<div style="" id="titletxt">
					<h3>BMW Request Reports</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="BMWRequestReportAction.do" method="post">	
				<table>
					<tr>
					  <td>Color</td>
					   <td><select style="width:120px;background-color: #ECF6C3;" name="color" id="color" >	
				       <option value="">Select</option>
					   <option value="Red">RED</option>
						<option value="Yellow">YELLOW</option>
						<option value="Blue">BLUE</option>
						<option value="White">WHITE</option>
					  </select>
				      </td>
						<td>From Date<span class="mandatory">*</span></td>
						<td>
							<input type="text" id="fromDate" name="fromDate" style="background-color: #ECF6C3;" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker"/>
							<input type="hidden" name="frDate" id="frDate"/>
						</td>
						<td>To Date<span class="mandatory">*</span></td>
						<td>
							<input type="text" id="toDate" name="toDate" style="background-color: #ECF6C3;" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker"/>
							<input type="hidden" name="tDate" id="tDate"/>
						</td>
					</tr>
				</table>	
				<table width="100%">								
					<tr>
						<th class="tblFooters" align="right" colspan="2">
							<input type="submit" id="search" name="search" value="Search"/>
							<input type="reset" id="reset" name="reset" value="Reset" />
								<input type="hidden" name="dispatch" id="dispatch"/>
						
							
						</th>
					</tr>
				</table>
				<table>
					<tr>
						<td><h3 id="rprtText"></h3></td>
					</tr>
				</table>
				<input type="button" name="PDF" id="pdf" value="PDF to Print" align="right" style="text-align: right;float:right;"/>
				<div id="demo_jui">
					<table id="FinalReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No</th>
								<th>Color</th>
								<th>Quantity</th>
								<th>Weight in kgs</th>
								<th>Requested By</th>
								<th>Requested From</th>
								<th>Date</th>
							</tr>
						</thead>
					<tbody>
						<% if(list!=null && list.size()>0){
							
							int i=0;
								Iterator it 	=	list.iterator();
								while(it.hasNext()){
									i++;
									BMWRequestReport  bean 	=(BMWRequestReport)it.next();
									
									%>

							  <tr>
							  		<%	if(bean!=null){%>
									<td><%=i%></td>
									<%	}else{%>
											<td></td>
									<%	}
									if(bean.getColor()!=null){%>
											<td><%=bean.getColor()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(bean.getQuantity()!=null){%>
											<td><%=bean.getQuantity()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(bean.getWeight()!=null){%>
											<td><%=bean.getWeight()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(bean.getRequestedBy()!=null){%>
											<td><%=bean.getRequestedBy()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(bean.getRequestedFrom()!=null){%>
											<td><%=bean.getRequestedFrom()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(bean.getRequestedDateTime()!=null){%>
											<td><%=bean.getRequestedDateTime()%></td>
									<%	}else{%>
											<td></td>
									<%	}%>	
							 </tr>
						   <%}list.clear();%>
								<tfoot>
								<tr>
									<td></td>
									<td><b>Total</b></td>
									<td id="totalQuantity" style="font-weight:bold;" align="left"></td>
									<td id="totalWeightinKgs" style="font-weight:bold;" align="left"></td>
									<td></td>
									<td ></td>
									<td></td>
								</tr>
							</tfoot> 
						<%}%>	
						</tbody>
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