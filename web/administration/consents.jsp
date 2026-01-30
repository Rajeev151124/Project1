		
<head>
<link href="healthica-ABDM/css/colors.css" rel="stylesheet">
    <link href="healthica-ABDM/css/bootstrap.css" rel="stylesheet">
    <link href="healthica-ABDM/css/style.css" rel="stylesheet">
    <link href="css/jquery-ui.css" rel="stylesheet">
    <link href="healthica-ABDM/css/bootstrap-responsive.css" rel="stylesheet">
    <link href="css/cgslTable.css" rel="stylesheet">
	<script src="healthica-ABDM/js/helper.js"></script>
    <script src="healthica-ABDM/js/main.js"></script>
    <script src="healthica-ABDM/js/claim.js"></script>
    <script src="healthica-ABDM/js/system.js"></script>
    <script src="healthica-ABDM/js/wrapr.js"></script>
    <script src="healthica-ABDM/js/milestone1.js"></script>
    <script src="healthica-ABDM/js/milestone2.js"></script>
    <script src="healthica-ABDM/js/milestone3.js"></script>

   <style>
#content{
	text-align: unset !important;
}
.dataTable{
border-color:#edecec
}
  .pagination {
	width: auto;
		   margin: 20px 8px;
}
.modal-body small{
font-size: 15px !important;
}
.noRecords{
  font-size: 14px;
font-weight: bold;
}
#hi-types-info small span{
margin-bottom:5px;
margin-left:5px;
}
.pagination ul > .active > a{
    background-color: #1d4ed8;
}

</style>
</head>

<body>
	<div id="content">
		<div id="wrapper">
		<!--	<div style="" id="titletxt">
				<h3>Patient Registration</h3>
			</div>-->
			
	<div class="container-lg">
                    <div class="card">
                        <div class="card-header">
                            <div>
                                <h5>Consents</h5>
                            </div>
                            <div>
                                <button id="consent-refresh" class="btn btn-primary"><i
                                        class="icon-repeat mt-3px icon-white"></i> Refresh</button>
                                <button id="consent-new" class="btn btn-success"><i
                                        class="icon-plus mt-3px icon-white"></i> New</button>
                            </div>
                        </div>
                        <div class="card-body p-0 ">
						<div id="demo_jui">
						<div class="flex justify-between p-1">
							<div>Show <select id="entry_per_page" class="w-fit">
							<option value="15" selected>15</option>
							<option value="25">25</option>
							<option value="75">75</option>
							<option value="100">100</option>
							</select> entries</div>
							<div>Search: <input type="text" id="consent_search" /></div>
						</div>
                            <table id="consent-table" border="1px"  class="table custom-table table-striped align-middle dataTable"
                                style="width: 100%;" aria-describedby="consent-table_info">
                                <thead>
                                    <tr role="row">
                                        <th style="width: 150px" class="consent-name"><span>Name</span></th>
                                        <th class=""><span>Status</span></th>
                                        <th style="width: 215px" class="hi-types"><span>Health Info Types</span></th>
                                        <th class="consent-from"><span>From Date</span></th>
                                        <th class="consent-to"><span>To Date</span></th>
                                        <th class="consent-expiry"><span>Expiry</span></th>
                                        <th class="text-end consent-buts text-right"><span>Actions</span></th>
                                    </tr>
                                </thead>
                                <tbody id="consent-list">
                                </tbody>
                               <!-- <tfoot>
            <tr>
                <th style="width: 150px" class="consent-name"><span>Name</span></th>
                                        <th style="width: 100px" class=""><span>Status</span></th>
                                        <th style="width: 220px" class="hi-types"><span>Health Info Types</span></th>
                                        <th class="consent-from"><span>From Date</span></th>
                                        <th class="consent-to"><span>To Date</span></th>
                                        <th class="consent-expiry"><span>Expiry</span></th>
                                        <th class="text-end consent-buts text-right"><span>Actions</span></th>
            </tr>
        </tfoot> -->
                            </table>
                        </div>
                        </div>
                        <div class="card-footer">
                            <div class="pagination consent-pagination">
                                <ul class="pagination bootpag">
                                    <li data-lp="1" class="prev disabled"><a href="javascript:void(0);">«</a></li>
                                    <li data-lp="1" class="active"><a href="javascript:void(0);">1</a></li>
                                    <li data-lp="2"><a href="javascript:void(0);">2</a></li>
                                    <li data-lp="2" class="next"><a href="javascript:void(0);">»</a></li>
                                </ul>
                            </div>
                        </div>
                    </div>
                </div>

                <div id="consentInfoModel" class="modal hide fade" tabindex="-1" role="dialog"
                    aria-labelledby="consentInfoLabel" aria-hidden="false" style="display: block;">
                    <div class="modal-header">
                        <button type="button" class="close" data-dismiss="modal" aria-hidden="true">x</button>
                        <h5 class="modal-title" id="modal-title">Consent Info</h5>
                    </div>
                    <div class="modal-body" id="consent-info"><small>
                            <div><strong><span id="info-name"></span></strong></div>
                            <div><span id="info-abha"></span></div>
                            <div><span id="info-abhano"></span></div>
                            <div>From Date: <span id="info-from"></span></div>
                            <div>To Date: <span id="info-to"></span></div>
                            <div>Expiry: <span id="info-expiry">/span></div>
                            <div>Health Info Types:
                                <div id="hi-types-info"></div>
                            </div>
                            <div>
                                <table class="table table-striped  custom-table  mt-4">
                                    <tbody id="info-log">
                                    </tbody>
                                </table>
                            </div>
                        </small></div>
                    <div class="modal-footer flex justify-right">
                        <button id="download-card" class="btn btn-primary" data-dismiss="modal">OK</button>
                    </div>
                </div>

                <!-- New Consent Modal -->
                <div class="modal hide fade" id="newConsentModal" tabindex="-1" aria-labelledby="exampleModalLabel"
                    aria-hidden="true">
                    <div class="modal-dialog">
                        <div class="modal-content">
                            <div class="modal-header" style="border-bottom:none;">
                                <h4>Consent Request</h4>
                            </div>
                            <div class="modal-body">
                                <form id="consent-form" action="consentsAction.do" method="post"
				enctype="multipart/form-data" >
                                    <div class="row-fluid">
                                        <div class="span12">
                                            <div class="">
                                                <label>ABHA Address<span class="text-red">*</span></label>
                                                <div class="input-append input-append-custom w-100">
                                                    <input class="flex-1 input-block-level"
                                                        id="abha_address"  autocomplete="off" type="text" required="true" minlength="8" maxlength="18">
                                                    <span class="add-on atrate">@sbx</span>
                                                </div>
                                            </div>
                                        </div>
                                    </div>
                                    <div class="flex justify-between">
                                        <div class="span6">
                                            <div class="mt-1">
                                                <label class="form-control">Health Info From</label>
                                                <input type="text" class="h-30px cursor-pointer bg-white" id="from_date" autocomplete="off" readonly="true"
                                                    required="">
                                            </div>
                                        </div>

                                        <div class="span6">
                                            <div class="mt-1">
                                                <label>Health Info To</label>
                                                <input type="text" class="h-30px cursor-pointer bg-white" id="to_date" autocomplete="off" value="" readonly="true"
                                                    required="">
                                            </div>
                                        </div>
                                    </div>
                                    <div class="flex justify-between">
                                        <div class="span6">
                                            <div class="mt-1">
                                                <label>Purpose of Request</label>
                                                <select id="purpose" class="form-control" autocomplete="off"
                                                    required="">
                                                    <option value="CAREMGT" selected="">Care Management</option>
                                                    <option value="BTG">Break The Glass</option>
                                                    <option value="PUBHLTH">Public Health</option>
                                                    <option value="DSRCH">Disease Specific Healthcare Research</option>
                                                    <option value="CAREMGT">Care Management</option>
                                                    <option value="PATRQT">Self Requested</option>
                                                </select>
                                            </div>
                                        </div>

                                        <div class="span6">
                                            <div class="form-group mt-1">
                                                <label>Consent Expiry</label>
                                                <input type="text" id="expiry_date" autocomplete="off"
                                                    class="form-control cursor-pointer bg-white" required="" readonly="true">
                                                <input class="mt-2" type="time" id="expiry_time" autocomplete="off" value="23:59"
                                                    min="00:00" class="form-control" required="">
                                            </div>
                                        </div>
                                    </div>
                                    <div class="row-fluid">
                                        <div class="span12">
                                            <div class="form-group mt-1">
                                                <label>Health Info Type<span class="text-red">*</span></label>
                                            </div>
                                            <div class="flex justify-between">
                                                <div class="span6">
                                                    <div>
                                                        <label class="checkbox" for="oc"><input autocomplete="off"
                                                                type="checkbox" id="oc" checked=""
                                                                value="OPConsultation" name="type[]">OP
                                                            Consultation</label>
                                                    </div>
                                                    <div>
                                                        <label class="checkbox" for="ds"><input autocomplete="off"
                                                                type="checkbox" id="ds" checked=""
                                                                value="DischargeSummary" name="type[]">Discharge
                                                            Summary</label>
                                                    </div>
                                                    <div>
                                                        <label class="checkbox" for="ir"><input autocomplete="off"
                                                                type="checkbox" id="ir" checked=""
                                                                value="ImmunizationRecord" name="type[]">Immunization
                                                            Record</label>
                                                    </div>
                                                    <div>
                                                        <label class="checkbox" for="wr"><input autocomplete="off"
                                                                type="checkbox" id="wr" checked=""
                                                                value="WellnessRecord" name="type[]">Wellness
                                                            Record</label>
                                                    </div>
                                                </div>
                                                <div class="span6">
                                                    <div>
                                                        <label class="checkbox" for="dr"><input autocomplete="off"
                                                                type="checkbox" id="dr" checked=""
                                                                value="DiagnosticReport" name="type[]">
                                                            Diagnostic Report</label>
                                                    </div>
                                                    <div>
                                                        <label class="checkbox" for="pr">
                                                            <input autocomplete="off" type="checkbox" id="pr" checked=""
                                                                value="Prescription" name="type[]">Prescription</label>
                                                    </div>
                                                    <div>
                                                        <label class="checkbox" for="hdr">
                                                            <input class="form-control" autocomplete="off"
                                                                type="checkbox" id="hdr" checked=""
                                                                value="HealthDocumentRecord" name="type[]">
                                                            Health Document Record
                                                        </label>
                                                    </div>
                                                </div>
                                            </div>
                                        </div>
                                        <label id="error-send" class="my-2 line-reserve text-red "></label>
                                    </div>
                                    <div class="form-group mt-1">
                                        <label class="my-2 text-danger" id="valid" style="display:none"></label><br>
                                        <div class="flex justify-between">
                                            <span id="close-send" data-dismiss="modal"
                                                class="btn-danger btn text-white">Close</span>
                                            <button id="consent-send" class="submit btn-success btn text-white"
                                                data-loading-text="Requesting"
                                                style="margin-left: 10px !important;">Request</button>
                                        </div>
                                    </div>
                                </form>
                            </div>
                        </div>
                    </div>
                </div>


                <script>
                    window.onload = loadConsentPage
					
                </script>
	
	
		<!--</div>-->
	</div>
	
	<!-- healthica Abdm start here -->	
	  <script src="healthica-ABDM/js/jquery.js"></script>
		<script src="autocompleteManager/jquery-ui.js"> </script>
        <script src="healthica-ABDM/js/jquery.cookie.js"></script>
        <script src="healthica-ABDM/js/bootstrap.min.js"></script>
        <script src="healthica-ABDM/js/typeahead.min.js"></script>
        <script src="js/cgslTable.js"></script>

		<!-- healthica Abdm start here -->	
</body>