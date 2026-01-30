
<%@ page import="com.cgsl.neura.bean.EpisodeServiceRenderedTbl"%>
<%@ page import="com.cgsl.neura.bean.RtFractionIssueDetalisTbl"%>
<%@ page import="org.apache.struts.Globals"%>
<%@ page import="org.apache.struts.util.TokenProcessor"%>
<%@ page import="org.apache.struts.taglib.html.Constants"%>
<%@ page import="org.apache.struts.action.Action"%>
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
<%@ page import="com.cgsl.neura.bean.FinancialReportVO" %>
<%@ page import="com.cgsl.neura.bean.SpecialityWiseSummaryVO" %>
<%@ page import="com.cgsl.neura.bean.GenericVO" %>
<%@ page import="java.text.DecimalFormat" %>
<jsp:useBean id="rtForm" class="com.cgsl.neura.bean.RtFractionIssueDetalisTbl" scope="page" />
<%		
	TokenProcessor tp		=	TokenProcessor.getInstance();
	Utility util 			= 	Utility.getInstance();
	SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
	DecimalFormat df     	= 	new DecimalFormat("#0.00");
	tp.saveToken(request);
	ArrayList<RtFractionIssueDetalisTbl> list	=	new ArrayList();

		if(request.getAttribute("radiotheraphyList")!=null){
			list	=	(ArrayList<RtFractionIssueDetalisTbl>) request.getAttribute("radiotheraphyList");
			System.out.println("-------lst size------"+list.size());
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
		
		
			window.onload = function() {
			document.getElementById("radiotheraphyNo").value = '';
			document.getElementById("orderId").value = '';
				
			}   
	
	
	
		$(function() {
		    var validOptions = ["/", "[", "]", "!", "@", "#", "$", "%", "^", "&", "*", "(", ")", "_", "=", "'", '"', ",", "/", ":", ";", ".", "?"];
		    var previousValue = "";

		    $("#radiotheraphyNo").autocomplete({
		        minLength: 3,
		        source: "ajaxAction.do?dispatch=searchRadiotheraphyNo",  // Backend endpoint for fetching results
		        open: function(event, ui) {
		            $(this).autocomplete("widget").css({
		                "width": 600
		            });
		        },
		        select: function(event, ui) {
		            $("#radiotheraphyNo").val(ui.item.radiotheraphyNo);  // Set Radiotherapy No.
		            document.getElementById("radiotheraphyNo").readOnly = true;
		            $("#episodeId").val(ui.item.episodeId);                // Set Episode ID
		            $("#orderId").val(ui.item.orderId);                    // Set Order ID
		            document.getElementById("orderId").readOnly = true;
		            return false;
		        },
		        change: function(event, ui) {
		            if (ui.item == null) {
					document.getElementById("radiotheraphyNo").value = '';
					document.getElementById("orderId").value = '';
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
		            this.value = previousValue;
		        } else {
		            previousValue = this.value;
		        }
		    }).data("uiAutocomplete")._renderItem = function(ul, item) {
		        return $("<li>")
		            .append("<a>" + item.radiotheraphyNo + " - " + item.patientName + " - " + item.episodeId + " - " + item.orderId + "</a>")
		            .appendTo(ul);
		    };
		});

			function printReports() {
				var fromDate1		=	document.getElementById("fromDate").value;
				var toDate1			=	document.getElementById("toDate").value;
			}
			function printFronOfficeReports() {
				var queryString 	= 	"";	
				var fromDate		=	document.getElementById("fromDate").value;
				var toDate			=	document.getElementById("toDate").value;
				queryString 		= 	queryString +"fromDate="+fromDate+"&toDate="+toDate;   
			}
			function MM_openBrWindow(theURL,winName,features) { 	
				targetWin 			= 	window.open(theURL,winName,features);
				if(targetWin != null ) {
					targetWin.focus();
				}	
			}
			$(document).ready(function () {
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
			<%	String adjDeCategory= "";				
				if(request.getAttribute("AdjDetCategory")!=null && !request.getAttribute("AdjDetCategory").equals("")){
					adjDeCategory	=	(String)request.getAttribute("AdjDetCategory");%>
					document.getElementById("rprtText").innerHTML='Radiotherapy Fractions REPORT';
			<%  }if(!adjDeCategory.equals("") && adjDeCategory.equals("RTReport")){%>
					adjReport();
					document.getElementById('radiotheraphyReportTbl').style.display	=	"table";
			<%	}if(request.getAttribute("radiotheraphyNo")!=null && !request.getAttribute("radiotheraphyNo").equals("")){	%>
					document.getElementById("radiotheraphyNo").value='<%=request.getAttribute("radiotheraphyNo").toString()%>';
					//alert("radiotheraphyNo"+document.getElementById("radiotheraphyNo").value);
			<%}%>	
			
	
			});			
			function adjReport(){
				var str = 'Radiotheraphy Report';
				$("#pdf").live('click',function()
				{
					generatePDF(true,str+' ','Radiotheraphy No : '+ document.getElementById('radiotheraphyNo').value ,'#radiotheraphyReportTbl','<%=userName%>');
				});	
				$("#radiotheraphyReportTbl").dataTable( {
					"oTableTools": {
					"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
					"aButtons": [
										{
											"sExtends": "xls",
											"sTitle": "Adjusted Deposit Report"+"  Radiotheraphy No  "+document.getElementById('radiotheraphyNo').value,
											"bShowAll": false
										}
									]
								},
					"sDom": 'W T<"clear">lfrtip',
					"bJQueryUI": true,
					"sPaginationType": "full_numbers",
					"aoColumns": [	{  "sName": "sno" },
									{  "sName": "Date" },
									{ "sName": "Code" }
								 ] 
					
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
					<h3>Radiotherapy Fraction Details Report</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="radiotheraphyFractionAction.do" method="post">	
				<table>
					
					<tr>						
						<td>Radiotherapy No.</td>
						<td>
							<input type="text" id="radiotheraphyNo" name="radiotheraphyNo" class="input_field_medium validate[optional]" onkeyup="this.value = this.value.toUpperCase();" />							
						</td>
						<td>Order No.</td>
						<td>
							<input type="text" id="orderId" name="orderId"  class="input_field_medium validate[optional]" onkeyup="this.value = this.value.toUpperCase();" />							
						</td>
						
						</tr>
				</table>	
				<table width="100%">								
					<tr>
						<th class="tblFooters" align="right" colspan="2">
							<input type="submit" id="printReport" name="printReport" value="Search"/>
							<input type="reset" id="reset" name="reset" value="Reset" />
							<input type="hidden" id="AdjCategory" name="AdjCategory" value="RTReport"/>
							<input type="hidden" id="doctorName" name="doctorName" />
							<input type ="hidden" id="rtNo" name="rtNo"/>
						<!-- 	<input type="hidden" id="orderId" name="orderId"/>-->
							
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
					<table id="radiotheraphyReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No</th>
								<th>Date</th>
								<th>Services</th>
							<!-- 	<th>Code</th>-->
							</tr>
						</thead>
						<tbody>
						<% 
							int i=0;
								for(RtFractionIssueDetalisTbl bean:list){	
									i++;
//									%>
								<tr>
							  		<%	if(bean!=null){%>
									<td><%=i%></td>
									<%	}else{%>
											<td></td>
									<%	}%>	
									<%	if(bean.getGeneratedDate()!=null && !bean.getGeneratedDate().equals("")){%>
											<td><%=sdf1.format(bean.getGeneratedDate())%></td>
									<%	}else{%>
											<td></td>
									<%	}%>	
									<%	if(bean.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()!=null && !bean.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc().equals("")){%>
											<td><%=bean.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()%></td>
									<%	}else{%>
											<td></td>
									<%	}%>			
									
								</tr>
						<%		
							}%>	 
						
						
 
						</tbody>
					</table>
				</div>
				<style type="text/css">
					#radiotheraphyReportTbl td, th {
						font-size: 10px;
					}
				</style>
				</form>
			</div>
		</div>
	</body>
	