<head> 
        <script type="text/javascript">
                        
                        /*--row click event to capture row value which is invisible--*/
                        $('#searchAssetManagementTbl tbody tr').live('click', function (event) { 
                                /*change the color of the row which is selected*/
                                $(oTable.fnSettings().aoData).each(function () {
                                        $(this.nTr).removeClass('row_selected');
                                });
                                $(event.target.parentNode).addClass('row_selected');
                        });
                        
                        $("#searchAssetManagementTbl tbody tr").live('dblclick',function (event) {
                                var aData = oTable.fnGetData(this); // get datarow
                                /*assign a value to display*/
                                if (null != aData) {  // null if we clicked on title row
                                        document.getElementById("searchAssetManagementId").value        =        aData[0];
                                        document.searchForm.dispatch.value                        =        'displayAssetMaster';
                                        $('#searchForm').trigger('submit');
                                }                                
                        });
                        
                        /* Ajax Data grid*/
                        var oTable;
                        $(document).ready(function () {
                                oTable        =        $("#searchAssetManagementTbl").dataTable( {
                                                                "bServerSide": true,
                                                                "sAjaxSource": "searchUpdateAssetMasterAction.do?dispatch=searchAssetMaster",
                                                                "bProcessing": true,
                                                                "sPaginationType": "full_numbers",
                                                                "bJQueryUI": true
                                                        });
                                						oTable.fnSetColumnVis( 0, false, false );
                        });
                        
        </script>
    </head>
        <body id="dt_example">
                <div id="content">            
            <div id="wrapper">
                                <div style="" id="titletxt">
                                   <h3>Asset Management Search</h3>    
                                </div>
                                <form id="searchForm" name="searchForm" action="searchUpdateAssetMasterAction.do" method="post">                        
                                        <div id="container">
                                                <div id="demo_jui">
                                                        	<table id="searchAssetManagementTbl" class="display">
                                                                	<thead>
                                                                       	 	<tr>
                                                                                <th>Asset Management Id</th>
                                                                                <th>Asset Management Desc</th>
                                                                                <th>Asset Location Desc</th>
                                                                                <th>Asset Company Code Desc</th>
                                                                                <th>Asset Class Desc</th>
                                                                       	 	</tr>
                                                                		</thead>
                                                                	<tbody> 
                                                                </tbody>
                                                        </table>
                                                </div>
                                        </div>
                                        <input type="hidden" id="dispatch" name="dispatch"/>
                                        <input type="hidden" id="searchAssetManagementId" name="searchAssetManagementId"/> 
                                </form>
                        </div>
                </div>
    </body>