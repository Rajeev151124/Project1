<html>
    <head>
        <title>..:: Neura - Material SFS ::..</title>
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
		} %>		
        <script type="text/javascript"> 
		 
			/*--row click event to capture row value which is invisible--*/
			$('#goodsMaterial tbody tr').live('click', function (event) {        
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#goodsMaterial tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("materialId").value	=	aData[1]; 
				}
				window.opener.getMaterialIdFromMaterialSFS(aData[0],'<%=lno%>',aData[1],aData[2],aData[3],aData[4],aData[5],aData[6],aData[7],aData[8],aData[9],aData[10],aData[11],aData[12],aData[13],aData[14],aData[15],aData[16],aData[17],aData[18],aData[19]); //MaterialId, lineNo, MaterialName,quantity,batchno,expiry date,store,purchase rate,mrp,tax%,tax Amt,cgstId,cgstAmt,cgstPer,sgstId,sgstAmt,sgstPer,igstId,igstAmt,igstPer
				window.close();
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#goodsMaterial").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "goodsMaterialSearchAction.do?dispatch=searchMaterialSFS",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"aoColumns": [	
								              	//{ "sName": "matdocid","bVisible": false },
								              	{  "sName": "Id",
													"bSearchable": false,
													"bSortable": false,
													"bVisible": true },
												{ "sName": "material_name" },
												{ "sName": "quantity" },
                                                { "sName": "batchno" },		
                                                { "sName": "expiryDate" },		
                                                { "sName": "store" },
												{ "sName": "purchaseRate","bVisible": false  },
                                                { "sName": "mrp","bVisible": false  }
                                            	/*,{ "sName": "taxId","bVisible": false  },
                                                { "sName": "taxAmount","bVisible": false  },
                                                { "sName": "cgstId","bVisible": false  },
                                                { "sName": "cgstPer","bVisible": false  },
                                                { "sName": "cgstAmt","bVisible": false  },
                                                { "sName": "sgstId","bVisible": false  },
                                                { "sName": "sgstPer","bVisible": false  },
                                                { "sName": "sgstAmt","bVisible": false  },
                                                { "sName": "igstId","bVisible": false  },
                                                { "sName": "igstPer","bVisible": false  },
                                                { "sName": "igstAmt","bVisible": false  } */
											 ]
							});
			});
			
			
			
        </script>
    </head>
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Material SFS</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="goodsMaterialSearchAction.do" method="post">
					<div id="container" style="width:100%; height:97%; overflow:scroll; border:1px solid">
						<div id="demo_jui">
							<table id="goodsMaterial" class="display" width="100%">
								<thead>
									<tr>
									  <!--  <th style="display:none">MatDocId</th> -->
										<th>Material Id</th>
										<th>Material Name</th>
										<th>Quantity</th>
										<th>Batch No</th>
										<th>Expiry Date</th>
										<th>Store</th>
									    <th style="display:none">purchase rate</th> 
									    <th style="display:none">mrp</th>
									<!--<th style="display:none">VATTax(%)</th> 
									    <th style="display:none">VAT Amount</th>
									    <th style="display:none">CGST ID</th>
										<th style="display:none">CGST(%)</th>
										<th style="display:none">CGST Amount</th>
										<th style="display:none">SGST ID</th>
										<th style="display:none">SGST(%)</th>
										<th style="display:none">SGST Amount</th>
										<th style="display:none">IGST ID</th>
										<th style="display:none">IGST(%)</th>
										<th style="display:none">IGST Amount</th> -->
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>	
					<div align="right">
						<input type="hidden" name="dispatch" id="dispatch"/>
						<input type="hidden" name="materialId" id="materialId"/>
						<input type="hidden" name="lineNo" id="lineNo" value="<%=lno%>"/>	
						<input type="hidden" name="storeId" id="storeId" value=""/>						
					</div>
				</form>
			</div>
		</div>
    </body>
</html>	