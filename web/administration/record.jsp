		
<head>
<link href="healthica-ABDM/css/colors.css" rel="stylesheet">
    <link href="healthica-ABDM/css/bootstrap.css" rel="stylesheet">
    <link href="healthica-ABDM/css/style.css" rel="stylesheet">
    <link href="healthica-ABDM/css/bootstrap-responsive.css" rel="stylesheet">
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
.card-body{
	font-size:13px;
}
.card-body  h6{
	display:inline-block;
	float:left:
}
.backBtn{
	color: #ffffff;
    background:#006dcc;
    padding: 8px;
    float: right;
    margin-right: 10px;
    border-radius: 8px;
}
.backBtn:hover{
color: #ffffff;
    background:#0044cc;
	 text-decoration: none;
}
</style>
</head>

<body>
	<div id="content">
		<div id="wrapper">
		
                        <div class="car"></div>
                <div class="card mb-4">
                    <div class="card-body">
                        <h6>Patient Records</h6><span><a href="consents.do" class="backBtn" id="backBtn"> &larr; Back</a></span>

                        <div class="">
                            <div class="col-sm-4">
                                <div class="">
                                    <div class="col-12">
                                        <span class="profile-lable">Name:</span>
                                        <span class="profile-value" id="name"></span>
                                    </div>
                                    <div class="col-12">
                                        <span class="profile-lable">ABHA Address:</span>
                                        <span class="profile-value" id="abhaAddress"></span>
                                    </div>
                                    <div class="col-12">
                                        <span class="profile-lable">ABHA Number:</span>
                                        <span class="profile-value" id="abhaNumber"></span>
                                    </div>
                                </div>
                            </div>
                            <div class="col-sm-4">
                                <div class="">
                                    <div class="col-12">
                                        <span class="profile-lable">From Date:</span>
                                        <span class="profile-value" id="from-date"></span>
                                    </div>

                                    <div class="col-12">
                                        <span class="profile-lable">To Date:</span>
                                        <span class="profile-value" id="to-date"></span>
                                    </div>
                                    <div class="col-12">
                                        <span class="profile-lable">Expiry Time:</span>
                                        <span class="profile-value" id="expiry-date"></span>
                                    </div>
                                </div>
                            </div>
                            <div class="col-sm-4">
                            </div>
                            <div class="col-sm-12">
                                <div>
                                    <span class="profile-lable">Health Info Types:</span>
                                    <span class="profile-value" id="hi-types-info"></span>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>

                <div class="card mb-4">
                    <div class="card-body">
                        <div class="example">
                            <div id="record-all">
                            </div>
                        </div>
                        <div class="text-center" id="spinDiv" style="display: none;">
                            <small id="spinText">Fetching Records</small>
                            <span id="spinRecord" class="loader loader-sm" role="status"></span>
                        </div>
                    </div>
                </div>
            </div>

            <div class="modal fade" id="recordViewModal" tabindex="-1" aria-labelledby="exampleModalLabel"
                aria-hidden="true" style="display: none;">
                <div class="modal-header border-0">
                    <button type="button" class="close" data-dismiss="modal" aria-hidden="true">x</button>

                    <h5 class="modal-title" id="record-modal-title"></h5>
                </div>

                <div class="modal-content">
                    <div class="modal-body" id="record-data">

                    </div>
                </div>
            </div>

                <script>
                window.onload = () => loadConsentRecords((new URLSearchParams(window.location.search)).get('id'));
            </script>
	
	
		<!--</div>-->
	</div>
	
	<!-- healthica Abdm start here -->	
	  <script src="healthica-ABDM/js/jquery.js"></script>
    <script src="healthica-ABDM/js/jquery.cookie.js"></script>
    <script src="healthica-ABDM/js/bootstrap.min.js"></script>
    <script src="healthica-ABDM/js/typeahead.min.js"></script>
		
		<!-- healthica Abdm start here -->	
</body>