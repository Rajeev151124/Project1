   
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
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
	SimpleDateFormat sdfDate=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	Date d = new Date();
	String currDate=sdf.format(d);
	tp.saveToken(request);
	
%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.EmpDetailsTbl" scope="page" />

<head>
		<script language="javaScript" type="text/javascript" src="js/dateValidate.js"></script>
		<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
        <script type="text/javascript">
			
			
			var oTable;
			$(document).ready(function () {
				var oTable1 = $("#masterEquipment").dataTable();
			   oTable1.fnDestroy();
				oTable	=	$("#masterEquipment").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "searchUpdateEquipmentMasterAction.do?dispatch=searchEquipmentMasterDetails",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"fnRowCallback": function( nRow, aData, iDisplayIndex,iDisplayIndexFull) {
									
											if(aData[0] != "" & aData[0] != "0"){
												$('td:eq(6)', nRow).html('<a href="#fractionDetailsAction"> Update </a>'),
												$('td:eq(6)', nRow).addClass('clickable').click(function() {
												 var url='searchUpdateMaster.jsp?equipmentId='+aData[0]+'&insuranceVal='+aData[6];
												var targetWin = window.open(url,'_blank','scrollbars=yes,width=1500,height=1500;');
												location.reload(true)
												});
								         }	
									}
							});
			});
							
		
		</script>
    </head>
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Search/Update Equipment Master</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="searchUpdateEquipmentMasterAction.do" method="post">			
					<div id="container">
						<div id="demo_jui">
							<table id="masterEquipment" class="display" width="100%">
								<thead>
									<tr>
									    <th width="25%">Equipment Code</th>
										<th width="25%">Equipment Description</th>
										<th width="25%">Department</th>
										<th width="25%">Manufacturer</th>
										<th width="25%">Model</th>
										<th width="25%">Status</th>
										<th width="25%">Update</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>	
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name ="equipmentId" id="equipmentId"/>		
                    <input type="hidden" name="insuranceVal" id="insuranceVal"/>					
				</form>
			</div>
		</div>
    </body>