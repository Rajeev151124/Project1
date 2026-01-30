		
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
</style>
</head>

<body>
	<div id="content">
		<div id="wrapper">
		<!--	<div style="" id="titletxt">
				<h3>Patient Registration</h3>
			</div>-->
			
	<div class="container-lg p-4">
      <div class="car"></div>
      <div class="card mb-4">
          <div class="card-header">
              <strong>
                  <span>Shared Patients</span>
              </strong>
              <div>
                  <button onclick="location.reload()" id="consent-refresh" class="btn btn-primary"><i class="icon-repeat mt-3px icon-white"></i> Refresh</button>
              </div>
          </div>
          <div class="card-body">
              <div class="example overflow-x-scroll">
                  <div class="tab-content rounded-bottom">
                      <div class="tab-pane px-3 active preview" role="tabpanel" id="preview-557">
	<form name="sharedScreen"  id="sharedScreen" action="sharedAction.do" method=get>                          
						 <table class="table custom-table table-striped align-middle" style="width:100%">
                              <thead>
                                  <tr>
                                      <th class="text-center">Token</th>
                                      <th>Name</th>
                                      <th>Info</th>
                                      <th>ABHA</th>
                                      <th class="text-end">Action</th>
                                  </tr>
                              </thead>
                              <tbody id="shared-all-body">
                                  <!--  <tr>
                                          <td class="text-center"><span class="text-white badge badge-success">100</span><br>
                                              10:46 AM</td>
                                          <td>
                                              <div class="d-flex">
                                                  <div>
                                                      <b>SOUBHIK BISWAS</b><br>AA00001
                                                  </div>
                                              </div>
                                          </td>
                                          <td>8272905341<br>20 yrs</td>
                                          <td>91-7182-8065-4077<br>soubhikbiswas_2004@sbx</td>
                                          <td class="text-end">
                                              <div class="patient-act-buttons">
                                                  <a href="/patient/profile/AA00001" class="btn btn-primary"><i class="icon-user mt-3px icon-white"></i> </a>
                                              </div>
                                          </td>
                                      </tr> -->
                                                              </tbody>
                          </table>
						  <input type="hidden" id="dispatch" name="dispatch" /> 
						  <input type="hidden" id="abhaNo" name="abhaNo" /> 
						  <input type="hidden" id="shareProfileId" name="shareProfileId" /> 
						  </form>
                      </div>
                  </div>
              </div>
          </div>
      </div>
  </div>
	
	
		<!--</div>-->
	</div>
	</div>
	
	<!-- healthica Abdm start here -->	
	  <script src="healthica-ABDM/js/jquery.js"></script>
        <script src="healthica-ABDM/js/jquery.cookie.js"></script>
        <script src="healthica-ABDM/js/bootstrap.min.js"></script>
        <script src="healthica-ABDM/js/typeahead.min.js"></script>
		<script>

$(document).ready(function(){
	//alert(123);
  $.ajax({
	  url: "sharedAction.do?dispatch=searchSharedProfileData",
					dataType:"json",
					success: function(data){
						console.log(JSON.stringify(data));
						if(data.Messages.length){
					$.each(data.Messages, function(i,data){
						
							var trTable='<tr><td class="text-center"><span class="text-white badge badge-success">'+data.tokenNo+'</span><br></td><td><div class="d-flex"><div><b>'+data.name+'</b><br>'+data.gender+'</div></div></td><td>'+data.mobile+'<br>'+data.dob+' </td><td>'+data.abhaNum+'<br>'+data.abhaAddrss+'</td><td class="text-end"><div class="patient-act-buttons"><a href="javascript:void(0)" id="'+i+'" class="btn btn-primary" onclick="shareData(this);"><i class="icon-user mt-3pxicon-white"></i> </a></div></td><input type="hidden" value="'+data.abdmSharedId+'" id="abdmShareId'+i+'"><input type="hidden" value="'+data.abhaNum+'" id="abhaNum'+i+'"></tr>';
							$("#shared-all-body").append(trTable);
							});
						}
					}
					});
					
				
});


function shareData(val){
	var id = val.id;
	var abhaNum = document.getElementById("abhaNum"+id).value;
	var abdmShareId = document.getElementById("abdmShareId"+id).value;
	
	 document.getElementById("abhaNo").value	=	abhaNum;
	document.getElementById("shareProfileId").value	=	abdmShareId;
	document.sharedScreen.dispatch.value	=	'display';
	$('#sharedScreen').trigger('submit'); 
	
	
	/* $.ajax({
	  url: "sharedAction.do?dispatch=display&abhaNo="+abhaNum+"&shareProfileId="+abdmShareId,
					dataType:"json",
					success: function(data){
						//console.log(JSON.stringify(data));
						
						alert("true");
							
							
						}
					
					}); */
	
	//alert(abhaNum+"======"+abdmShareId);
	
}
</script>
		<!-- healthica Abdm start here -->	
</body>