<%@ page import="com.cgsl.neura.bean.ABDMVitalsTbl"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% 
Utility util = Utility.getInstance(); 
String epiId=request.getParameter("episodeId"); %>	

<link href="healthica-ABDM/css/colors.css" rel="stylesheet">
  <link href="healthica-ABDM/css/bootstrap.css" rel="stylesheet">
  <link href="healthica-ABDM/css/style.css" rel="stylesheet">
  <link href="healthica-ABDM/css/bootstrap-responsive.css" rel="stylesheet">
  <script src="healthica-ABDM/js/jquery.js"></script>
<script src="healthica-ABDM/js/jquery.cookie.js"></script>
<script src="healthica-ABDM/js/bootstrap.min.js"></script>
<script src="healthica-ABDM/js/typeahead.min.js"></script>
  
  <script src="healthica-ABDM/js/helper.js"></script>
  <script src="healthica-ABDM/js/main.js"></script>
  <script src="healthica-ABDM/js/system.js"></script>
  <script src="healthica-ABDM/js/wrapr.js"></script>
  <style>
  #patientBannerTable {
    color: #000;
    background: #f3acac;
}
#patientBannerTable tr td:first-child {
	width: 115px;
}
#patientBannerTable tr td:nth-child(3) label, #patientBannerTable tr td:nth-child(6) label, #patientBannerTable tr td:nth-child(9) label {
	font-weight:bold;
}
#patientBannerTable tr td:nth-child(4) {
	width: 125px;
}
  </style>
  <script>
$( document ).ready(function() {
	
	  loadValues();
 document.getElementById("patId").innerHTML = window.opener.document.getElementById('patId').innerHTML;
 document.getElementById("patName").innerHTML = window.opener.document.getElementById('patName').innerHTML;
 document.getElementById("abhaName").value = window.opener.document.getElementById('abhaName').value;
 document.getElementById("visit").innerHTML = window.opener.document.getElementById('visit').innerHTML;
 document.getElementById("years").innerHTML = window.opener.document.getElementById('years').innerHTML;
 document.getElementById("gender").innerHTML = window.opener.document.getElementById('gender').innerHTML;
 document.getElementById("bloodGroup").innerHTML = window.opener.document.getElementById('bloodGroup').innerHTML;
 document.getElementById("speciality").innerHTML = window.opener.document.getElementById('speciality').innerHTML;
 document.getElementById("doctor").innerHTML = window.opener.document.getElementById('doctor').innerHTML;
 document.getElementById("dateOfAdmission").innerHTML = window.opener.document.getElementById('dateOfAdmission').innerHTML;
 document.getElementById("payrCategory").innerHTML = window.opener.document.getElementById('payrCategory').innerHTML;
 document.getElementById("abhaAddress").innerHTML = window.opener.document.getElementById('abhaAddress').innerHTML;
 document.getElementById("abhaNumber").innerHTML = window.opener.document.getElementById('abhaNumber').innerHTML;
 document.getElementById("phoneNo").value = window.opener.document.getElementById('phoneNo').value;
  document.getElementById("FullYear").value = window.opener.document.getElementById('FullYear').value;

 if(document.getElementById("abhaAddress").innerHTML =='' || document.getElementById("abhaNumber").innerHTML =='' ){
						document.getElementById('show-abha-link').style.display="none";
						
					}else{
						document.getElementById('show-abha-link').style.display="inline-block";
					}
 
 $('#saveWellness').on('click', function (event) {
		document.getElementById('saveWellness').disabled	=	true;
		var patId= window.opener.document.getElementById('patId').innerHTML;
        var epdId= window.opener.document.getElementById('visit').innerHTML;
			var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=saveWellnessRecord&patientId="+patId+"&episodeId="+epdId,$( "#wellnessForm" ).serialize(), {type: "data",success: function (data) {	}	})
								.done(function(responseText) { 
									alert(responseText);		
									document.getElementById('saveWellness').disabled	=	false;
									document.getElementById('saveWellness').value = 'Update';
								}) 
								wellnesLinkLab();
	});
  });
 // $('#saveWellness').on('click', 'button', function() {
//wellness link start here
	window.linked = false;
			async function wellnesLinkLab() {
				if (window.linked) return false;
	window.linked = true;
				console.log("episode==="+document.getElementById("visit").innerHTML+"==="+"patId==="+document.getElementById("patId").innerHTML+"==="+"patName==="+document.getElementById("abhaName").value+"==="+"gender==="+document.getElementById("gender").innerHTML+"==="+"FullYear==="+document.getElementById("FullYear").value+"==="+"abhaAddress==="+window.opener.document.getElementById("abhaAddress").innerHTML+"==="+"abhaNumber==="+window.opener.document.getElementById("abhaNumber").innerHTML);
				
	if(document.getElementById('BooleanFlag').value != "true"){			
	if(document.getElementById("do-link-abha").checked == true )
	{
		const records = [
		{
			id: "WR"+document.getElementById("visit").innerHTML,
			title: "Wellness Report",
		}
		]
		const patient = {
			id: document.getElementById("patId").innerHTML,
			name: document.getElementById("abhaName").value,
			gender: document.getElementById("gender").innerHTML,
			birthYear: window.opener.document.getElementById("FullYear").value,
			abhaAddress: document.getElementById("abhaAddress").innerHTML,
			abhaNumber: document.getElementById("abhaNumber").innerHTML
		}
		
		const link = await wrapr.linkRecord('Records for '+formatDate(new Date()), patient, records, 'WellnessRecord');
		console.log(link);
		if (link.status === false) {
			alert("Unable to link Record");
			return false;
		} else {
			document.getElementById("do-link-abha").checked = true;
			document.getElementById('do-link-abha').disabled = true;
		}

	} else {
		const deeplink = await wrapr.deeplinkRecord(document.getElementById("phoneNo").value);
		if (deeplink.status === false) {
			alert("Unable to deep link Record");
			return false;
		}
	}
}
	//set(target);
	//$("#imageUploadForm").submit()
}
			//wellness link end here	 

	function loadValues(){
		<%	ABDMVitalsTbl avt = (ABDMVitalsTbl)util.getObjectWithOrderBy("ABDMVitalsTbl","episodeDetailsTbl.episodeId", epiId,"generatedTime"); %>
		
		
	<%	if(avt!=null){%>


<%if(avt.getEpisodeDetailsTbl().getWellnessLinked() != null) { %>

document.getElementById('BooleanFlag').value='<%=avt.getEpisodeDetailsTbl().getWellnessLinked()%>';
document.getElementById('do-link-abha').disabled=true;
document.getElementById('do-link-abha').checked=true;
<%}else{%>
    document.getElementById('BooleanFlag').value='<%=avt.getEpisodeDetailsTbl().getWellnessLinked()%>';
document.getElementById('do-link-abha').disabled=false;
<%}%>
//Rahiman added code end here
			
		    document.getElementById("saveWellness").value = 'Update';
			document.getElementById("bmi").value = '<%=avt.getBmi()%>';
			document.getElementById("bodyFat").value='<%=avt.getBodyFat()%>';
			document.getElementById("boneMass").value='<%=avt.getBoneMass()%>';
			document.getElementById("muscleMass").value='<%=avt.getMuscleMass()%>';
			document.getElementById("basalMetabolicRate").value='<%=avt.getBaselMetabolicRate()%>';
			document.getElementById("food").value='<%=avt.getFood()%>';
			document.getElementById("pattern").value='<%=avt.getPattern()%>';
			document.getElementById("allergic").value='<%=avt.getAllergic()%>';
			document.getElementById("calorieIntake").value='<%=avt.getCaloriesIntake()%>';
			document.getElementById("remarks").value='<%=avt.getRemarks()%>';
			document.getElementById("phyActvityPat").value='<%=avt.getPhyActivityPattern()%>';
			document.getElementById("calorieBurn").value='<%=avt.getCaloriesBurn()%>';
			document.getElementById("footSteps").value='<%=avt.getFootSteps()%>';
			document.getElementById("respiratoryRate").value='<%=avt.getRespiratoryRate()%>';
			document.getElementById("smokingHabit").value='<%=avt.getSmokingHabit()%>';
			document.getElementById("alcohol").value='<%=avt.getAlcohol()%>';
			document.getElementById("oralTobacco").value='<%=avt.getOralTobacco()%>';
			document.getElementById("substance").value='<%=avt.getSubstance()%>';
			document.getElementById("sleepDur").value='<%=avt.getSleepDuration()%>';
			document.getElementById("lifeStyleRemarks").value='<%=avt.getLifeStyleRemarks()%>';
		<%}%>
		if(document.getElementById('BooleanFlag').value =='false'){
	document.getElementById('do-link-abha').checked=false;
	document.getElementById('do-link-abha').disabled=false;
}

        
	}
  </script>
  <div id="content">
  <div id="wrapper1">
  <table width="100%">
					<tr>
						<td>
							<div id="patientBanner" >
								<table width="100%" id="patientBannerTable" border="0" cellspacing="0" cellpadding="0" >
									<tr align="left">
										<td >Patient Name</td>
										<td >:</td><td> <strong><label id="patName" value=""></label></strong></td>
										<td >Patient ID</td>
										<td >:</td><td><strong><label id="patId" value=""></label></strong></td>
										<td >Encounter ID</td>
										<td >:</td><td><strong><label id="visit" value=""></label></strong></td>
										<td rowspan="4" align="right"><div id="photoCard1" ><img id="photoCard" width="80" height="80"></div></td>
									</tr>
									<tr align="left">
										<td>Age</td>
										<td>:</td><td><strong><label id="years" value=""></label></strong></td>
										<td>Gender </td>
										<td>:</td><td><strong><label id="gender" value=""></label></strong></td>
										<td>Blood Group</td>
										<td>:</td><td><strong><label id="bloodGroup" value=""></label></strong></td>
										<td></td>
									</tr>
									<tr align="left">
										<td>Speciality</td>
										<td>:</td><td><strong><label id="speciality" value=""></label></strong></td>
										<td>Consulting Doctor</td>
										<td>:</td><td><strong><label id="doctor" value=""></label></strong></td>
										<td>Visit Date</td>
										<td>:</td><td><strong><label id="dateOfAdmission" value=""></label></strong></td>
										<td></td>
									</tr>
									<tr>
									<td align="left">Category</td>
									<td align="left">:</td><td><strong><label class="payerLabelChange" id="payrCategory" value=""></label></strong><input type="hidden" id="phoneNo" name="phoneNo" /></td>
									
									<td align="left">ABHA Address</td>
													<td align="left">:</td><td><strong><label id="abhaAddress" name="abhaAddress"></label></strong></td>
													<td align="left">ABHA Number</td>
													<td align="left">:</td><td><strong><label id="abhaNumber" name="abhaNumber"></label></strong></td>
									
									</tr>
									<tr><td></td><td></td><td></td><td></td><td></td><td></td><td></td></tr>
								</table>
							</div>
							<!--<div id="patientbannerRight" class="patientbannerRight"></div>-->
						</td>
					</tr>
				</table>
				
				
				<div class="container-lg p-4">
    <div class="card mb-4 p-4">
        <div class="card-body">
            <div>
                <form id="wellnessForm" name="wellnessForm" class="row-fluid" >
                    
                    
                    <h5>Vitals</h5>
                    <div class="row-fluid">
                        <div class="span3 wellparam" wellclass="BodyMeasurement">
                            <label class="form-label">Body Mass Index</label>
                            <input class="flex-1 input-block-level" type="text" id="bmi" name="bmi">
                        </div>
                        <div class="span3 wellparam" wellclass="GeneralAssessment">
                            <label class="form-label">Body Fat</label>
                            <div class="input-append input-append-custom w-100">
                                <input class="flex-1 input-block-level" type="text" id="bodyFat" name="bodyFat">
                                <span class="add-on atrate">%</span>
                            </div>
                        </div>
                        <div class="span3 wellparam" wellclass="GeneralAssessment">
                            <label class="form-label">Bone Mass</label>
                            <div class="input-append input-append-custom w-100">
                                <input class="flex-1 input-block-level" type="text" id="boneMass" name="boneMass">
                                <span class="add-on atrate">kg</span>
                            </div>
                        </div>
                        <div class="span3 wellparam" wellclass="GeneralAssessment">
                            <label class="form-label">Muscle Mass</label>
                            <div class="input-append input-append-custom w-100">
                                <input class="flex-1 input-block-level " type="text" id="muscleMass" name="muscleMass">
                                <span class="add-on atrate">kg</span>
                            </div>
                        </div>
                    </div>
                    <div class="row-fluid">
                        <div class="span3 wellparam" wellclass="GeneralAssessment">
                            <label class="form-label">Basal Metabolic Rate</label>
                            <input class="flex-1 input-block-level" type="text" id="basalMetabolicRate" name="basalMetabolicRate">
                        </div>
                        <div class="span3 wellparam hidden" wellclass="WomenHealth">
                            <label class="form-label">Last Menstrual Period</label>
                            <input type="date" autocomplete="off" class="input-block-level" placeholder="Enter wellness name" value="Wellness Report"  id="lastMensPeriod" name="lastMensPeriod">
                        </div>
                    </div>
                    <h5>Diet Pattern</h5>
                    <div class="row-fluid">
                        <div class="span3 wellparam" wellclass="OtherObservations">
                            <label class="form-label">Food</label>
                            <select class="w-100" id="food" name="food">
                                <option value="None">None</option>
                                <option value="Veg">Veg</option>
                                <option value="Non Veg">Non Veg</option>
                                <option value="Only Egg">Only Egg</option>
                            </select>
                        </div>
                        <div class="span3 wellparam" wellclass="OtherObservations">
                            <label class="form-label">Pattern</label>
                            <select class="w-100"  id="pattern" name="pattern">
                                <option value="None">None</option>
                                <option value="Regular">Regular</option>
                                <option value="Spicy">Spicy</option>
                                <option value="Bland">Bland</option>
                            </select>
                        </div>
                        <div class="span3 wellparam" wellclass="OtherObservations">
                            <label class="form-label">Allergic</label>
                            <select class="w-100" id="allergic" name="allergic">
                                <option value="None">None</option>
                                <option value="Prawns">Prawns</option>
                                <option value="Nuts">Nuts</option>
                                <option value="Egg">Egg</option>
                                <option value="Other">Other</option>
                            </select>
                        </div>
                        <div class="span3 hidden" id="other-allergy">
                            <label class="form-label">Other Allergy</label>
                            <input type="text" id="otherAllergy" name="otherAllergy" autocomplete="off" class="input-block-level" placeholder="Other Allergy" >
                        </div>
                    </div>
                    <div class="row-fluid">
                        <div class="span3 wellparam" wellclass="OtherObservations">
                            <label class="form-label">Calories Intake</label>
                            <div class="input-append input-append-custom w-100">
                                <input class="flex-1 input-block-level " type="text"  id="calorieIntake" name="calorieIntake">
                                <span class="add-on atrate">kcal</span>
                            </div>
                        </div>
                        <div class="span3 wellparam" wellclass="OtherObservations">
                            <label class="form-label">Remarks</label>
                            <input type="text" autocomplete="off" class="input-block-level" placeholder="Additional Remarks"  id="remarks" name="remarks">
                        </div>
                    </div>
                    <h5>Physical Activity</h5>
                    <div class="row-fluid">
                        <div class="span3 wellparam" wellclass="PhysicalActivity">
                            <label class="form-label">Pattern</label>
                            <select class="w-100"  id="phyActvityPat" name="phyActvityPat">
                                <option value="None">None</option>
                                <option value="Extremely active">Extremely active</option>
                                <option value="Moderately active">Moderately active</option>
                                <option value="Sedentary">Sedentary</option>
                            </select>
                        </div>
                        <div class="span3 wellparam" wellclass="PhysicalActivity">
                            <label class="form-label">Calories Burned</label>
                            <div class="input-append input-append-custom w-100">
                                <input class="flex-1 input-block-level " type="text"  id="calorieBurn" name="calorieBurn">
                                <span class="add-on atrate">kcal</span>
                            </div>
                        </div>
                        <div class="span3 wellparam" wellclass="PhysicalActivity">
                            <label class="form-label">Footsteps</label>
                            <input class="flex-1 input-block-level " type="text"  id="footSteps" name="footSteps">
                        </div>
                        <div class="span3 wellparam" wellclass="PhysicalActivity">
                            <label class="form-label">Respiratory Rate</label>
                            <div class="input-append input-append-custom w-100">
                                <input class="flex-1 input-block-level" type="text"  id="respiratoryRate" name="respiratoryRate">
                                <span class="add-on atrate">/min</span>
                            </div>
                        </div>
                    </div>
                    <h5>Lifestyle</h5>
                    <div class="row-fluid">
                        <div class="span3 wellparam" wellclass="Lifestyle">
                            <label class="form-label">Smoking habit</label>
                            <select class="w-100"  id="smokingHabit" name="smokingHabit">
                                <option value="None">None</option>
                                <option value="Heavy">Heavy</option>
                                <option value="Moderate">Moderate</option>
                                <option value="Low">Low</option>
                                <option value="Quit">Quit</option>
                            </select>
                        </div>
                        <div class="span3 wellparam" wellclass="Lifestyle">
                            <label class="form-label">Alcohol</label>
                            <select class="w-100"  id="alcohol" name="alcohol">
                                <option value="None">None</option>
                                <option value="Heavy">Heavy</option>
                                <option value="Moderate">Moderate</option>
                                <option value="Low">Low</option>
                                <option value="Quit">Quit</option>
                            </select>
                        </div>
                        <div class="span3 wellparam" wellclass="Lifestyle">
                            <label class="form-label">Oral Tobacco</label>
                            <select class="w-100"  id="oralTobacco" name="oralTobacco">
                                <option value="None">None</option>
                                <option value="Heavy">Heavy</option>
                                <option value="Moderate">Moderate</option>
                                <option value="Low">Low</option>
                                <option value="Quit">Quit</option>
                            </select>
                        </div>
                        <div class="span3 wellparam" wellclass="Lifestyle">
                            <label class="form-label">Substance</label>
                            <select class="w-100" id="substance" name="substance">
                                <option value="None">None</option>
                                <option value="Heavy">Heavy</option>
                                <option value="Moderate">Moderate</option>
                                <option value="Low">Low</option>
                                <option value="Quit">Quit</option>
                            </select>
                        </div>
                    </div>
                    <div class="row-fluid">
                        <div class="span3 wellparam" wellclass="Lifestyle">
                            <label class="form-label">Sleep Duration</label>
                            <div class="input-append input-append-custom w-100">
                                <input class="flex-1 input-block-level" type="text" id="sleepDur" name="sleepDur">
                                <span class="add-on atrate">hours</span>
                            </div>
                        </div>
                        <div class="span3 wellparam" wellclass="Lifestyle">
                            <label class="form-label">Remarks</label>
                            <input type="text" autocomplete="off" class="input-block-level" placeholder="Additional Remarks"  id="lifeStyleRemarks" name="lifeStyleRemarks">
                        </div>
                    </div>
                    <div class="flex justify-between">
                        <p>
                            <label class="checkbox" for="do-link-abha" id="show-abha-link">
                                <input type="checkbox" id="do-link-abha" name="" >Link with ABHA
                            </label>
                        </p>
                        <p>
                           <input type="button" name="saveWellness" id="saveWellness" value="Save"  />
                        </p>
                    </div>
                    <input type="hidden" id="dispatch" name="dispatch" />
                    <input type="hidden" id="FullYear" name="FullYear" />
                    <input type="hidden" id="abhaName" name="abhaName" />
<input type="hidden" id="BooleanFlag" name="BooleanFlag" >
                </form>
            </div>
        </div>
    </div>
</div>
				
				</div>
				</div>
				<script src="healthica-ABDM/js/jquery.js"></script>
<script src="healthica-ABDM/js/jquery.cookie.js"></script>
<script src="healthica-ABDM/js/bootstrap.min.js"></script>
<script src="healthica-ABDM/js/typeahead.min.js"></script>