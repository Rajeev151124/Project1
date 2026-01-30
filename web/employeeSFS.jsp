<html>
    <head>
        <title>..:: Neura - Employee SFS ::..</title>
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
	<%  String lno	=	"";
		if(request.getParameter("lno") != null) {
			lno		=	request.getParameter("lno").toString();
		} if(request.getAttribute("Linenos") != null) {
			lno 	=	request.getAttribute("Linenos").toString();
		}
		String screen	=	"";
		if(request.getParameter("screen") != null) {
			screen		=	request.getParameter("screen").toString();
		} 	%>		
        <script type="text/javascript"> 
		
			/*--row click event to capture row value which is invisible--*/
			$('#employeeDetails tbody tr').live('click', function (event) {        
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#employeeDetails tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("employeeId").value	=	aData[0]; 
				}
				window.opener.getEmployeeSearchSFS(aData);
				window.close();
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#employeeDetails").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "saveHrEmployee.do?dispatch=searchEmployeeDetailsSFS&screen=<%=screen%>",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
											"aLengthMenu": [[10, 25, 50, 100], [10,25, 50, 100]],
											"iDisplayLength": 10,
											aoColumnDefs  : [
											{
									"aTargets": [1], // ADDED BY VIGNESH FOR DATA TRUNCATION IF DATA LENGTH MORE THAN 20 CHARACTERS
											"fnCreatedCell": function (nTd, sData, oData, iRow, iCol) {
												var fullText = oData[1];
												var truncatedText = fullText.length > 15 ? fullText.substring(0, 15) + '.....' : fullText;
												var link = $('<a>' + truncatedText + '</a>');
												var fullTextShown = false;
												link.on('click', function (e) {
													if (!fullTextShown) {
														link.text(fullText);
														fullTextShown = true;
													} else {
														link.text(truncatedText); 
														fullTextShown = false;
													}
												});

												$(nTd).empty().append(link);
											}
											
				},{
									"aTargets": [2], // ADDED BY VIGNESH FOR DATA TRUNCATION IF DATA LENGTH MORE THAN 20 CHARACTERS
											"fnCreatedCell": function (nTd, sData, oData, iRow, iCol) {
												var fullText = oData[2];
												var truncatedText = fullText.length > 15 ? fullText.substring(0, 15) + '.....' : fullText;
												var link = $('<a>' + truncatedText + '</a>');
												var fullTextShown = false;
												link.on('click', function (e) {
													if (!fullTextShown) {
														link.text(fullText);
														fullTextShown = true;
													} else {
														link.text(truncatedText); 
														fullTextShown = false;
													}
												});

												$(nTd).empty().append(link);
											}
											
				},{
									"aTargets": [3], // ADDED BY VIGNESH FOR DATA TRUNCATION IF DATA LENGTH MORE THAN 20 CHARACTERS
											"fnCreatedCell": function (nTd, sData, oData, iRow, iCol) {
												var fullText = oData[3];
												var truncatedText = fullText.length > 15 ? fullText.substring(0, 15) + '.....' : fullText;
												var link = $('<a>' + truncatedText + '</a>');
												var fullTextShown = false;
												link.on('click', function (e) {
													if (!fullTextShown) {
														link.text(fullText);
														fullTextShown = true;
													} else {
														link.text(truncatedText); 
														fullTextShown = false;
													}
												});

												$(nTd).empty().append(link);
											}
											
				}]
							});
							oTable.fnSetColumnVis( 4, false,false );
							oTable.fnSetColumnVis( 5, false,false );
							oTable.fnSetColumnVis( 6, false,false );
							oTable.fnSetColumnVis( 7, false,false );
							oTable.fnSetColumnVis( 8, false,false );
							oTable.fnSetColumnVis( 9, false,false );
							oTable.fnSetColumnVis( 10, false,false );
							oTable.fnSetColumnVis( 11, false,false );
							oTable.fnSetColumnVis( 12, false,false );
							oTable.fnSetColumnVis( 13, false,false );
							oTable.fnSetColumnVis( 14, false,false );
							oTable.fnSetColumnVis( 15, false,false );
							oTable.fnSetColumnVis( 16, false,false );
							oTable.fnSetColumnVis( 17, false,false );
							oTable.fnSetColumnVis( 18, false,false );
							oTable.fnSetColumnVis( 19, false,false );
							oTable.fnSetColumnVis( 21, false,false );
							oTable.fnSetColumnVis( 22, false,false );
							oTable.fnSetColumnVis( 23, false,false );
							oTable.fnSetColumnVis( 24, false,false );
							oTable.fnSetColumnVis( 25, false,false );
							oTable.fnSetColumnVis( 26, false,false );
							oTable.fnSetColumnVis( 27, false,false );
			});
			
        </script>
    </head>
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Employee Details SFS</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="employeeSearchAction.do" method="post">
					<div id="container" style="width:100%; height:97%; overflow:scroll; border:1px solid">
						<div id="demo_jui">
							<table id="employeeDetails" class="display">
								<thead>
									<tr>
										<th>Employee Id</th>
										<th>Employee Name</th>
										<th>Middle Name</th>
										<th>LastName</th>
										<th>startDate</th>
										<th>end Date</th>
										<th>pf</th>
										<th>tittle</th>
										<th>esi</th>
										<th>dep</th>
										<th>bank ac</th>
										<th>pan</th>
										<th>action type</th>
										<th>position</th>
										<th>desig</th>
										<th>bank branch</th>
										<th>ifsc</th>
										<th>date join</th>
										<th>emp type</th>
										<th>date con</th>
										<th>Status</th>
										<th>photoCard</th>
										<th>Company Id</th>
										<th>Report Manager</th>
										<th>Date of Resignation</th>
										<th>Date of Increment</th>
										<th>UAN</th>
										<th>RM</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>	
					<div align="right">
						<input type="hidden" name="dispatch" id="dispatch"/>
						<input type="hidden" name="employeeId" id="employeeId"/>					
					</div>
				</form>
			</div>
		</div>
    </body>
</html>	