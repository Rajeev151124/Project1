<%@page import="com.cgsl.neura.bean.LoginScrollTbl"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MasterSchemeTbl" %>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Date"%>
<%@ page import="java.util.Map"%>
<%@ page import="java.util.HashMap"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.Set"%>
<%@ page import="java.text.DecimalFormat" %>
<%		
	TokenProcessor tp		=	TokenProcessor.getInstance();
	Utility util 			= 	Utility.getInstance();
	SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdf2	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
	DecimalFormat df     	= 	new DecimalFormat("#0.00");
	tp.saveToken(request);
	ArrayList list	=	new ArrayList();
	String empName = "";
	
		
		HttpSession	session1 =	request.getSession(false);
		String userName		 =	session1.getAttribute("LoginUser").toString();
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
			
			
			
			$(document).ready(function () {
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});	
					<%	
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
					<%	}
						if(request.getAttribute("reportCategory")!=null && !request.getAttribute("reportCategory").equals("")){
							reportCategory	=	(String)request.getAttribute("reportCategory");%>
							$("#reportCategory option[value='<%=reportCategory%>']").attr("selected","selected");
							document.getElementById("rprtText").innerHTML=$("#reportCategory option:selected").text().toUpperCase();
					<%	}if(request.getAttribute("reportCategoryList")!=null){
						
							list	=	(ArrayList)request.getAttribute("reportCategoryList");%>
							loginReport();
							document.getElementById('LoginScrollReportTbl').style.display	=	"table";	
					<%	}if(request.getAttribute("empName")!=null){						
							String	name	=	(String)request.getAttribute("empName");%>
							document.getElementById("userName").value	=	'<%=name%>';		
					<%	}if(request.getAttribute("userId")!=null){						
							Integer	id	=	(Integer)request.getAttribute("userId");%>
							document.getElementById("userId").value	=	'<%=id%>';		
					<%	}%>
							
			});			
			
			function loginReport(){	
				var str = 'Login Scroll Report';
				$("#pdf").click(function()
				{
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#LoginScrollReportTbl','<%=userName%>');
				});
					$("#LoginScrollReportTbl").dataTable( {
						"oTableTools": {
								"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
								"aButtons": [
									{	"sExtends": "xls",
										"sTitle": "Login Scroll Report"+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
										"bShowAll": false
									}
								]
							},	
							"sDom": 'W T<"clear">lfrtip',
							"bJQueryUI": true,
							"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
							"sPaginationType": "full_numbers",
							"aoColumns": [	{  "sName": "sno" },
											{  "sName": "userId" },
											{  "sName": "userName" },
											{ "sName": "checkIn" },
											{ "sName": "checkOut" },
											{ "sName": "ipAddress" },
											{ "sName": "Generated Date"}
										 ],
				});
			} 
			
			
			
			function set(target) {
				document.searchForm.dispatch.value	=	target;	
			}
			
			
		$(function() {
			var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
			previousValue = "";
			$("#userName").autocomplete({
				minLength: 3,
				source: "loginScrollReportAction.do?dispatch=searchUsers",
				open: function(event, ui) {
				$(this).autocomplete("widget").css({
					"width": 600
				});					
				},
				select: function( event, ui ) {
					$("#userId").val( ui.item.id );												
					document.getElementById("userId").readOnly=true;
					$("#userName").val( ui.item.name );
					document.getElementById("userName").readOnly=true;
											
					return false;
				},
				change: function( event, ui ) {
					if(ui.item==null){
						document.getElementById("userId").value='';
						document.getElementById("userName").value='';					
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
				.append( "<a>" + item.id + "-" + item.name +"</a>" )
				.appendTo( ul );
			};	
		});
		
		
		
		function exportToExcelFun() {
			var str="LoginScrollReport";
				if(str=="LoginScrollReport"){
						$j('#LoginScrollReportTbl').table2excel({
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
			}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper_report">
				<div style="" id="titletxt">
					<h3>Login Scroll Report</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="loginScrollReportAction.do" method="post">	
				<table>
					<tr>
						<td>User Name<span class="mandatory">*</span></td>
						<td> <input type="text" id="userName" name="userName" class="input_field_medium validate[required]" style="background-color: #ECF6C3;"/>
							 <input type="hidden" id="userId" name="userId" />	
						</td>
						
						<td>From Date<span class="mandatory">*</span></td>
						<td>
							<input type="text" id="fromDate" name="fromDate" style="background-color: #ECF6C3;" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker"/>
							<input type="hidden" name="frDate" id="frDate"/>
						</td>
						<td>To Date<span class="mandatory">*</span></td>
						<td>
							<input type="text" id="toDate" name="toDate" style="background-color: #ECF6C3;" class="input_field_medium validate[required,custom[custdate],future[#fromDate],past[now]] text-input datepicker"/>
							<input type="hidden" name="tDate" id="tDate"/>
						</td>
					</tr>
				</table>	
				<table width="100%">								
					<tr>
						<th class="tblFooters" align="right" colspan="2">
							<input type="submit" id="search" name="search" value="Search" onclick="set('getLoginDetails')" />
							<input type="reset" id="reset" name="reset" value="Reset" />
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
<input type="button" id="exportToExcel" name="exportToExcel"  value="Excel" align="right" style="text-align: right;float:right;" onclick="exportToExcelFun()">				
				<div id="demo_jui">
					<table id="LoginScrollReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S no</th>
								<th>User Id</th>
								<th>User Name</th>
								<th>Check In</th>
								<th>Check Out</th>
								<th>IP Address</th>
								<th>Generated Date</th>
							</tr>
						</thead>
						<tbody>						
						<% 	
								if(list!=null && list.size()>0){ 
									int listSize	=	list.size();
									for(int i = 0; i < listSize; i++){
										Object[] ep = (Object[])list.get(i);%>
								<tr>	
									<td><%=i+1%></td>						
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
					
								</tr>
								  <%}list.clear();%>
						<%		}%>
						
						</tbody>
					</table>
				</div>
				<style type="text/css">
					#LoginScrollReportTbl td, th {
						font-size: 10px;
					}
				</style>
				
				</form>
			</div>
		</div>
	</body>
	