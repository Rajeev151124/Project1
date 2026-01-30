<html>
    <head>
        <link type="text/css" rel="stylesheet" href="grid/media/dataTables/data_table.css"/>
        <link type="text/css" rel="stylesheet" href="grid/media/dataTables/data_table_jui.css"/>
        <link type="text/css" rel="stylesheet" href="grid/media/themes/base/jquery-ui.css" media="all"/>
        <link type="text/css" rel="stylesheet" href="grid/media/themes/smoothness/jquery-ui-1.7.2.custom.css" media="all"/>
		<link type="text/css" rel="stylesheet" href="css/jquery-ui.css">
		<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
		<script type="text/javascript" src="grid/scripts/jquery.js"></script>
        <script type="text/javascript" src="grid/scripts/jquery.dataTables.min.js"></script>
		<script type="text/javascript" src="js/jquery-ui.min.js"></script>
		<script type="text/javascript" src="js/jquery.session.js"></script>
        <script type="text/javascript">
			
			/*--row click event to capture row value which is invisible--*/
			$('#patient tbody tr').live('click', function (event) {        
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#patient tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
			<%		HttpSession session1=	request.getSession(false);
					String purpose 		= 	"";
					if(request.getParameter("purpose")!=null){
						String s = request.getParameter("purpose");
						session1.setAttribute("purpose",s);
						purpose = (String)session1.getAttribute("purpose");
						if(request.getParameter("purpose")=="famHis"){  %>	
							if (null != aData) {  // null if we clicked on title row
								document.getElementById("prID").value	=	aData[0];
								document.getElementById("prID").value=	aData[0];
							}
			<%			}
					}
					String lno	=	"";
					if(request.getParameter("lno") != null) {
						lno		=	request.getParameter("lno").toString(); %>
						window.opener.GetValueFromChild21(aData[0],'<%=lno%>');
				<% 	} else { %>		
						window.opener.GetValueFromChild21(aData[0]);
				<%	}	%>	
					window.close();
				// id,firstName,alias,gender,bloodGroup,DOB,mobile,city,country,state,pinCode
				//window.close();
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#patient").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "puchaseRequisitionSearch.do?dispatch=searchPurchaseRequisition",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"aoColumns": [	{ "sName": "PR NO" },
												{ "sName": "PR Generated Date"},
												{ "sName": "Material ID" },
												{ "sName": "Material Desc" },
												{ "sName": "HSN Code" },
												{ "sName": "Material Group" },
												{ "sName": "Location"},
												{ "sName": "Store" }																							
											  ]
							});
			});
			
        </script>
    </head>
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>PR Search</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="puchaseRequisitionSearch.do" method="post">
					<div id="container" style="width:100%; height:97%; overflow:scroll; border:1px solid">
						<div id="demo_jui">
							<table id="patient" class="display">
								<thead>
									<tr>
										<th width="25%">PR No.</th>
										<th width="25%">PR Generated Date</th>
										<th width="25%">Material Id</th>
										<th width="25%">Material Desc</th>
										<th width="25%">HSN Code</th>
										<th width="25%">Material Group</th>
										<th width="25%">Location</th>
										<th width="25%">Store</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>	
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="prID" id="prID"/> 
				</form>
			</div>
		</div>
    </body>
</html>