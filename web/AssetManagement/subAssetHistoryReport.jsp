
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Date"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="javax.servlet.http.HttpSession" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Hashtable"%>
<%	Utility util 			= 	Utility.getInstance();
	HttpSession userSession	=	request.getSession(false);
	SimpleDateFormat sdf	=	new SimpleDateFormat("yyyy-MM-dd");
	SimpleDateFormat sdf1   =   new SimpleDateFormat("dd-MM-yyyy");
	ArrayList list	=	new ArrayList();
	if(request.getAttribute("list")!=null){
		list	=	(ArrayList)request.getAttribute("list");
		//size	=	list.size();
	}
	%>
	<head>
		<script>
			
			function set() {
				//alert("set");
				document.searchForm.dispatch.value	=	'subAssetHistory';	
					$('#searchForm').trigger('submit'); 
			}
			function PatientHistoryReport(){
				//alert("hi");
				str = '';
				
				$("#inTransitStockTbl").dataTable( {
					"oTableTools" : {
						"sSwfPath" : "grid/media/swf/copy_csv_xls_pdf.swf",
						"aButtons" : [ {
							"sExtends" : "xls",
							"sTitle" : str.toUpperCase()
									+ "  From Date  "
									+ ""
									+ "  To Date  "
									+ "",
							"bShowAll" : false
						} ]
						},
								"sDom": 'W T<"clear">lfrtip',
								"bJQueryUI": true,
								"sPaginationType": "full_numbers",
								"aoColumns": [
												{ "sName": "patient Name" },
												{ "sName": "mobile" },
												{ "sName": "Doc Name" },
												{ "sName": "Scheduling_Date" },
												{ "sName": "Appt. Time" },
												{ "sName": "Ref_No" },
												{ "sName": "Appt. Booked Date&Time" },
												{ "sName": "BookedBy" },
												{ "sName": "AssetName" }
											 ]
												 
				});
			}
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
			//alert("hi1");
				<%if(list!=null && list.size()>0){%>
				PatientHistoryReport();
				document.getElementById('inTransitStockTbl').style.display	=	"table";
		<%  }%> 
				/*oTable	=	$("#inTransitStockTbl").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "createAssetMasterAction.do?dispatch=assetHistory",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true
							});	*/
							//oTable.fnSetColumnVis( 0, false, false );
						setTimeout('set()',100000);
							
							//$('#outpatient').trigger('submit'); 
							
			});
			function refresh(){
				set();
			}
		
	</script>
	</head>
	<body>
		<div id="content"> 
<a href="javascript:refresh();" ><b>Refresh</b>		
			<div id="wrapper_report">
				<div style="" id="titletxt">
					<h3>Sub Asset History</h3> </a>   
				</div>
				<form id="searchForm" name="searchForm" action="subAssetHistoryReportAction.do" method="post">				
					<div id="demo_jui">
					
					<!-- 	<table id="inTransitStockTbl"  class="display"  style="display:none">
						<thead>
							<tr>
							    <th>Company Code</th>
								<th>Party Name</th>
								<th>Asset Class</th>
								<th>Asset Description</th>
								<th>Amount</th>
								<th>Location</th>
								<th>Asset Acquisition Date</th>
								<th>Expiry Date</th>
							</tr>
						</thead>
						<tbody></tbody>
					</table> -->
					<table id="inTransitStockTbl" style="display:none" class="display">
		            <thead>
		                <tr>
							    <th>Company Code</th>
								<th>Party Name</th>
								<th>Asset Class</th>
								<th>Asset Name</th>
								<th>Sub Asset Name</th>
								<th>Amount</th>
								<th>Location</th>
								<th>Asset Acquisition Date</th>
								<th>Sub Asset End Date</th>
							</tr>
		            </thead>
		         	<tbody>
					 <% 
						if(list!=null && list.size()>0){
							//int size=NoShowRptList.size();
							for(int i = 0; i < list.size(); i++){ 					    	  
								Object[] obj	=	(Object[])list.get(i);	%>
								<tr>
								<%if(obj.length>=1 && obj[0]!=null){%>						
										<td ><%=obj[0].toString() %></td>
									<%}else{ %>
										<td></td>
									<%}if(obj.length>=2 && obj[1]!=null){%>								                        												
										<td><%=obj[1].toString() %></td>
									<%}else{%>
										<td></td>
									<%}if(obj.length>=3 && obj[2]!=null){%>
										<td ><%=obj[2].toString() %></td>
									<%}else{%>
										<td></td>
									<%}if(obj.length>=4 && obj[3]!=null){%>
										<td><%=obj[3].toString() %></td>
									<%}else{%>
										<td></td>
									<%}
									if(obj.length>=5 && obj[4]!=null){%>
									<td><%=obj[4].toString() %></td>
									<%}else{%>
										<td></td>
									<%}if(obj.length>=6 && obj[5]!=null){ %>
											<td><%=obj[5].toString() %></td>
									<%}else{%>
										<td></td>
									<%}if(obj.length>=7 && obj[6]!=null){ %>
										<td><%=obj[6].toString() %></td>
									<%}else{%>
										<td></td>
									<%}if(obj.length>=8 && obj[7]!=null){ %>
										<td><%=obj[7].toString() %></td>
									<%}else{%>
										<td></td>
									<%}if(obj.length>=9 && obj[8]!=null){%>
									<td><%=obj[8].toString() %></td>
									<%}else{%>
										<td></td>
									<%}%>
								</tr>
						  <%}
						}%>
		        </table>
				</div>
				<input type="hidden" name="dispatch" id="dispatch"/>
			</form>
		</div>
	</div>
</body>