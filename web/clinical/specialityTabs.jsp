<!-- Begining OF Speciality -->
 

<style>
	
.heading{
	text-align: center;
    margin: 10px;
    font-size: 14px;
    font-weight: bold;
}
.teethImage_plan img {
    border: none;
    box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
    padding: 3px 26px;
    width: 19px;
}
.tableResponsive{
	margin: 10px;
}
#wrapper1 form legend {
	margin-bottom: 10px;
}
label{
	display: block;
}
.dentalAdvice{
	margin-top: 10px;
    margin-bottom: 10px;
    text-align: left;
}
.sight{
	border-collapse: collapse;
	width: 100px;
	margin-top: 10px;

	    
}
.sight tr td,.sight tr th{
		padding: 5px;
		border: 1px solid;
}
.sight tr td .input_field_color{
		width:100px;
}
.sight tr:nth-child(2) td:first-child,.sight tr:nth-child(2) th:first-child,.sight tr:nth-child(1) td:first-child,.sight tr:nth-child(3) td:first-child,.sight tr:nth-child(4) td:first-child{
		padding: 5px;
		border: 0px solid;
}
</style>
<script>
$('#DentalTreatRecord').live('click', function (event) {
	var patId=document.getElementById("patientId").value;
	var epdId=document.getElementById("episodeId").value;
	alert("=patId="+patId+"=epdId="+epdId);
	var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=saveDentalTreatment&patientId="+patId+"&episodeId="+epdId,$( "#dentalTreatmentPlanForm" ).serialize(), {type: "data",success: function (data) {	}	})
							.done(function(responseText) { 
								jQuery.blockUI( { 
									theme:     true, 
									title:    'Dental Treatment Form Saved', 
									message:  responseText, 
									timeout:   2000 
								});
							}) 
});
$('#DentalTreatSignOff').live('click', function (event) {
	var patId=document.getElementById("patientId").value;
	var epdId=document.getElementById("episodeId").value;
	alert("=patId="+patId+"=epdId="+epdId);
	var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=saveDentalTreatment&patientId="+patId+"&episodeId="+epdId+"&signOff=1",$( "#dentalTreatmentPlanForm" ).serialize(), {type: "data",success: function (data) {	}	})
							.done(function(responseText) { 
								jQuery.blockUI( { 
									theme:     true, 
									title:    'Dental Treatment Form Saved', 
									message:  responseText, 
									timeout:   2000 
								});
								    document.getElementById("DentalTreatRecord").style.display = "none";
									document.getElementById("DentalTreatSignOff").style.display = "none";
							}) 
});
$('#opthamologyRecord').live('click', function (event) {
	var patId=document.getElementById("patientId").value;
	var epdId=document.getElementById("episodeId").value;
	alert("=patId="+patId+"=epdId="+epdId);
	var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=saveOpthalamicOpNotesData&patientId="+patId+"&episodeId="+epdId,$( "#opthalamicOpForm" ).serialize(), {type: "data",success: function (data) {	}	})
							.done(function(responseText) { 
								jQuery.blockUI( { 
									theme:     true, 
									title:    'Opthamology Form Saved', 
									message:  responseText, 
									timeout:   2000 
								});
							}) 
});
$('#opthamologySignOff').live('click', function (event) {
	var patId=document.getElementById("patientId").value;
	var epdId=document.getElementById("episodeId").value;
	alert("=patId="+patId+"=epdId="+epdId);
	var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=saveOpthalamicOpNotesData&patientId="+patId+"&episodeId="+epdId+"&signOff=1",$( "#opthalamicOpForm" ).serialize(), {type: "data",success: function (data) {	}	})
							.done(function(responseText) { 
								jQuery.blockUI( { 
									theme:     true, 
									title:    'Opthamology Form Saved', 
									message:  responseText, 
									timeout:   2000 
								});
								    document.getElementById("opthamologyRecord").style.display = "none";
									document.getElementById("opthamologySignOff").style.display = "none";
							}) 
});
$(document).ready(function() {
 searchDTF();
 searchOpthamology();
});
function searchOpthamology(){
	var patId=document.getElementById('patientId').value;
	var epdId=document.getElementById('episodeId').value;
$.ajax({
		type: "GET",
		url: "ajaxAction.do?dispatch=searchOpthamology&episodeId="+epdId,
		dataType:"json",
		success: function(data){
			if(data.Messages.length){
				$.each(data.Messages, function(i,data){
					//alert("==============="+data.right1);
			//		if(data.signOff=="" || data.signOff=="0"){
					 $("#detailsOpthalimic1 option[value='"+data.parameter1+"']").attr("selected",true);
					 $("#detailsOpthalimic2 option[value='"+data.parameter2+"']").attr("selected",true);
					 $("#detailsOpthalimic3 option[value='"+data.parameter3+"']").attr("selected",true);
					 $("#detailsOpthalimic4 option[value='"+data.parameter4+"']").attr("selected",true);
					 $("#detailsOpthalimic5 option[value='"+data.parameter5+"']").attr("selected",true);
					 $("#detailsOpthalimic6 option[value='"+data.parameter6+"']").attr("selected",true);
					 $("#detailsOpthalimic7 option[value='"+data.parameter7+"']").attr("selected",true);
					document.getElementById("right1").value=data.right1;
					document.getElementById("right2").value=data.right2;
					document.getElementById("right3").value=data.right3;
					document.getElementById("right4").value=data.right4;
					document.getElementById("right5").value=data.right5;
					document.getElementById("right6").value=data.right6;
					document.getElementById("right7").value=data.right7;
					document.getElementById("left1").value=data.left1;
					document.getElementById("left2").value=data.left2;
					document.getElementById("left3").value=data.left3;
					document.getElementById("left4").value=data.left4;
					document.getElementById("left5").value=data.left5;
					document.getElementById("left6").value=data.left6;
					document.getElementById("left7").value=data.left7;
					
					document.getElementById("right_sphere_dv").value=data.rightSphereDv;
					document.getElementById("right_cyl_dv").value=data.rightCylDv;
					document.getElementById("right_axis_dv").value=data.rightAxisDv;
					document.getElementById("right_visual_dv").value=data.rightVisualAcutyDv;
					document.getElementById("left_sphere_dv").value=data.leftSphereDv;
					document.getElementById("left_cyl_dv").value=data.leftCylDv;
					document.getElementById("left_axis_dv").value=data.leftAxisDv;
					document.getElementById("left_visual_dv").value=data.leftVisualAcutyDv;
					document.getElementById("right_sphere_nv").value=data.rightSphereNv;
					document.getElementById("right_cyl_nv").value=data.rightCylNv;
					document.getElementById("right_axis_nv").value=data.rightAxisNv;
					document.getElementById("right_visual_nv").value=data.rightVisualAcutyNv;
					document.getElementById("left_sphere_nv").value=data.leftSphereNv;
					document.getElementById("left_cyl_nv").value=data.leftCylNv;
					document.getElementById("left_axis_nv").value=data.leftAxisNv;
					document.getElementById("left_visual_nv").value=data.leftVisualAcutyNv;
				//	alert("=======remarks==="+data.remarks);
					document.getElementById("remarks").value=data.remarks;
				//	}
				});
			}
		}
	});
}
let selectedValues3 = "";
let selectedValues4 = "";
function searchDTF(){
	var patId=document.getElementById("patientId").value;
	var epdId=document.getElementById("episodeId").value;
	$.ajax({
														type: "GET",
														url: "ajaxAction.do?dispatch=searchDTF&patientId="+patId+"&episodeId="+epdId,
														dataType:"json",
														success: function(data){
															if(data.Messages.length){
																$.each(data.Messages, function(i,data){
																	if(data!=""){
																		if(data.signOff=="1"){
																			document.getElementById("DentalTreatRecord").style.display = "none";
									document.getElementById("DentalTreatSignOff").style.display = "none";
																		}
																		// For String and Integer types
if (data.denTreRight != "null" && data.denTreRight != "") {
selectedValues3=data.denTreRight;
document.getElementById('denTreRight').value = data.denTreRight;
var ids = data.denTreRight.split("@");

//Iterate over the array of IDs
ids.forEach(function(id) {
// Get the DOM element by ID and set checked to true
var element = document.getElementById("checkbox0"+id);
if (element) {
    element.checked = true; // For checkboxes
    // or
    // element.selected = true; // For select options, if applicable
}
});
}

if (data.denTreLeft != "null" && data.denTreLeft != "") {
selectedValues4=data.denTreLeft;
document.getElementById('denTreLeft').value = data.denTreLeft;
var ids = data.denTreLeft.split("@");

//Iterate over the array of IDs
ids.forEach(function(id) {
// Get the DOM element by ID and set checked to true
var element = document.getElementById("checkbox00"+id);
if (element) {
    element.checked = true; // For checkboxes
    // or
    // element.selected = true; // For select options, if applicable
}
});

}

if (data.cheOnePsrOdeR != "null" && data.cheOnePsrOdeR != "") {
document.getElementById('cheOnePsrOdeR').value = data.cheOnePsrOdeR;
}

if (data.cheOnePsrOdeL != "null" && data.cheOnePsrOdeL != "") {
document.getElementById('cheOnePsrOdeL').value = data.cheOnePsrOdeL;
}


//For Byte types
if (data.cheOneGing != "null" && data.cheOneGing != "" && data.cheOneGing == "1") {
document.getElementById('cheOneGingNor').checked = true;
}
if (data.cheOneGing != "null" && data.cheOneGing != "" && data.cheOneGing == "2") {
document.getElementById('cheOneGingInf').checked = true;
}
if (data.cheOneGing != "null" && data.cheOneGing != "" && data.cheOneGing == "3") {
document.getElementById('cheOneGingHiInf').checked = true;
}

if (data.cheOneDep != "null" && data.cheOneDep != "" && data.cheOneDep == "1") {
document.getElementById('cheOneDepSli').checked = true;
}if (data.cheOneDep != "null" && data.cheOneDep != "" && data.cheOneDep == "2") {
document.getElementById('cheOneDepMod').checked = true;
}if (data.cheOneDep != "null" && data.cheOneDep != "" && data.cheOneDep == "3") {
document.getElementById('cheOneDepHea').checked = true;
}

if (data.cheOneSta != "null" && data.cheOneSta != "" && data.cheOneSta == "1") {
document.getElementById('cheOneStaSli').checked = true;
}if (data.cheOneSta != "null" && data.cheOneSta != "" && data.cheOneSta == "2") {
document.getElementById('cheOneStaMod').checked = true;
}if (data.cheOneSta != "null" && data.cheOneSta != "" && data.cheOneSta == "3") {
document.getElementById('cheOneStaHea').checked = true;
}

if (data.cheOneProsPre != "null" && data.cheOneProsPre != "" && data.cheOneProsPre == "1") {
document.getElementById('cheOneProsPreF').checked = true;
}if (data.cheOneProsPre != "null" && data.cheOneProsPre != "" && data.cheOneProsPre == "2") {
document.getElementById('cheOneProsPreP').checked = true;
}

if (data.cheOneProsNeed != "null" && data.cheOneProsNeed != "" && data.cheOneProsNeed == "1") {
document.getElementById('cheOneProsNeedF').checked = true;
}if (data.cheOneProsNeed != "null" && data.cheOneProsNeed != "" && data.cheOneProsNeed == "2") {
document.getElementById('cheOneProsNeedP').checked = true;
}

if (data.headNeckLip != "null" && data.headNeckLip != "" && data.headNeckLip == "1") {
document.getElementById('headNeckLipN').checked = true;
}if (data.headNeckLip != "null" && data.headNeckLip != "" && data.headNeckLip == "2") {
document.getElementById('headNeckLipA').checked = true;
}

if (data.headNeckBucMuc != "null" && data.headNeckBucMuc != "" && data.headNeckBucMuc == "1") {
document.getElementById('headNeckBucMucN').checked = true;
}if (data.headNeckBucMuc != "null" && data.headNeckBucMuc != "" && data.headNeckBucMuc == "2") {
document.getElementById('headNeckBucMucA').checked = true;
}

if (data.headNeckPhar != "null" && data.headNeckPhar != "" && data.headNeckPhar == "1") {
document.getElementById('headNeckPharN').checked = true;
}if (data.headNeckPhar != "null" && data.headNeckPhar != "" && data.headNeckPhar == "2") {
document.getElementById('headNeckPharA').checked = true;
}

if (data.headNeckHardPal != "null" && data.headNeckHardPal != "" && data.headNeckHardPal == "1") {
document.getElementById('headNeckHardPalN').checked = true;
}if (data.headNeckHardPal != "null" && data.headNeckHardPal != "" && data.headNeckHardPal == "2") {
document.getElementById('headNeckHardPalA').checked = true;
}

if (data.headNeckSoftPal != "null" && data.headNeckSoftPal != "" && data.headNeckSoftPal == "1") {
document.getElementById('headNeckSoftPalN').checked = true;
}if (data.headNeckSoftPal != "null" && data.headNeckSoftPal != "" && data.headNeckSoftPal == "2") {
document.getElementById('headNeckSoftPalA').checked = true;
}

if (data.headNeckTong != "null" && data.headNeckTong != "" && data.headNeckTong == "1") {
document.getElementById('headNeckTongN').checked = true;
}if (data.headNeckTong != "null" && data.headNeckTong != "" && data.headNeckTong == "2") {
document.getElementById('headNeckTongA').checked = true;
}

if (data.headNeckSub != "null" && data.headNeckSub != "" && data.headNeckSub == "1") {
document.getElementById('headNeckSubN').checked = true;
}if (data.headNeckSub != "null" && data.headNeckSub != "" && data.headNeckSub == "2") {
document.getElementById('headNeckSubA').checked = true;
}

if (data.headNeckTmg != "null" && data.headNeckTmg != "" && data.headNeckTmg == "1") {
document.getElementById('headNeckTmgN').checked = true;
}if (data.headNeckTmg != "null" && data.headNeckTmg != "" && data.headNeckTmg == "2") {
document.getElementById('headNeckTmgA').checked = true;
}

if (data.headNeckNecNod != "null" && data.headNeckNecNod != "" && data.headNeckNecNod == "1") {
document.getElementById('headNeckNecNodN').checked = true;
}if (data.headNeckNecNod != "null" && data.headNeckNecNod != "" && data.headNeckNecNod == "2") {
document.getElementById('headNeckNecNodA').checked = true;
}



																	}
																});
															}
														}
													});
}
function den_tre_left(selectedValue4){ 
    let checkbox = document.getElementById("checkbox00"+selectedValue4); // Get the checkbox element
	if (checkbox.checked) { // If checked, add the value
        if (selectedValues4.length > 0) {
            selectedValues4 += '@'; // Add the delimiter
        }
        selectedValues4 += selectedValue4;
    } else { // If unchecked, remove the value
    	
        let valueToRemove = selectedValue4.toString();
        let regex = new RegExp('@?' + valueToRemove); // Match the value with or without a leading '@'
        selectedValues4 = selectedValues4.replace(regex, ''); // Remove the value
        // Clean up any leading or trailing '@' after removal
        if (selectedValues4.startsWith('@')) {
            selectedValues4 = selectedValues4.substring(1);
        }
        if (selectedValues4.endsWith('@')) {
            selectedValues4 = selectedValues4.slice(0, -1);
        }
    }
	document.getElementById('denTreLeft').value=selectedValues4;
}
function den_tre_right(selectedValue3){
    let checkbox = document.getElementById("checkbox0"+selectedValue3); // Get the checkbox element
	if (checkbox.checked) { // If checked, add the value
        if (selectedValues3.length > 0) {
            selectedValues3 += '@'; // Add the delimiter
        }
        selectedValues3 += selectedValue3;
    } else { // If unchecked, remove the value
        let valueToRemove = selectedValue3.toString();
        let regex = new RegExp('@?' + valueToRemove); // Match the value with or without a leading '@'
        selectedValues3 = selectedValues3.replace(regex, ''); // Remove the value
        // Clean up any leading or trailing '@' after removal
        if (selectedValues3.startsWith('@')) {
            selectedValues3 = selectedValues3.substring(1);
        }
        if (selectedValues3.endsWith('@')) {
            selectedValues3 = selectedValues3.slice(0, -1);
        }
    }
	document.getElementById('denTreRight').value=selectedValues3;
}
</script>
<div class="tab-page" id="speciality_op">
	<h2 id="tab9" class="tab">Speciality</h2>
	<script type="text/javascript">	tabPane.addTabPage( document.getElementById( "speciality_op" ) );	</script>

<!---------------1---------------------->
<!--------------------------------Dental plan start--------------------------->
<div class="" id="dentalTreatmentPlan" style="display:none">
	<form id="dentalTreatmentPlanForm" name="dentalTreatmentPlanForm" method="POST" >
		<div id="dentalplan">
			<table>
				<tr><td colspan="2" width="25%" class="heading">Dental Treatment Plan</td></tr>
				<tr><td colspan="2"><fieldset class="step"><legend>Right</legend></fieldset></td></tr>
				<tr><td colspan="2">
					<div class="teethImage_plan" id="">
						<span><img src="images/teeth/18.png" alt="teeth18"></span><span><img src="images/teeth/17.png" alt="teeth17"></span><span><img src="images/teeth/16.png" alt="teeth16"></span><span><img src="images/teeth/15.png" alt="teeth15"></span><span><img src="images/teeth/14.png" alt="teeth14"></span><span><img src="images/teeth/13.png" alt="teeth13"></span><span><img src="images/teeth/12.png" alt="teeth12"></span><span><img src="images/teeth/11.png" alt="teeth11"></span><span><img src="images/teeth/21.png" alt="teeth21"></span><span><img src="images/teeth/22.png" alt="teeth22"></span><span><img src="images/teeth/23.png" alt="teeth23"></span><span><img src="images/teeth/24.png" alt="teeth24"></span><span><img src="images/teeth/25.png" alt="teeth25"></span><span><img src="images/teeth/26.png" alt="teeth26"></span><span><img src="images/teeth/27.png" alt="teeth27"></span><span><img src="images/teeth/28.png" alt="teeth28"></span>
					</div>
				</td></tr>
				<tr><td colspan="2">
					<div class="custom-checkbox-wrapper" id="ck-button">
						<!-- (change)="onChange($event.target.value ,$event.target.checked)" -->
						
					   <input type="checkbox" name="_1" class="custom-checkbox" id="checkbox001" onClick="den_tre_right('01')"><label for="checkbox001" class="custom-checkbox-label">01</label>
					   <input type="checkbox" name="_2" class="custom-checkbox" id="checkbox002" onClick="den_tre_right('02')"><label for="checkbox002" class="custom-checkbox-label">02</label>
					   <input type="checkbox" name="_3" class="custom-checkbox" id="checkbox003" onClick="den_tre_right('03')"><label for="checkbox003" class="custom-checkbox-label">03</label>
					   <input type="checkbox" name="_4" class="custom-checkbox" id="checkbox004" onClick="den_tre_right('04')"><label for="checkbox004" class="custom-checkbox-label">04</label>
					   <input type="checkbox" name="_5" class="custom-checkbox" id="checkbox005" onClick="den_tre_right('05')"><label for="checkbox005" class="custom-checkbox-label">05</label>
					   <input type="checkbox" name="_6" class="custom-checkbox" id="checkbox006" onClick="den_tre_right('06')"><label for="checkbox006" class="custom-checkbox-label">06</label>
					   <input type="checkbox" name="_7" class="custom-checkbox" id="checkbox007" onClick="den_tre_right('07')"><label for="checkbox007" class="custom-checkbox-label">07</label>
					   <input type="checkbox" name="_8" class="custom-checkbox" id="checkbox008" onClick="den_tre_right('08')"><label for="checkbox008" class="custom-checkbox-label">08</label>
					   <input type="checkbox" name="_9" class="custom-checkbox" id="checkbox009" onClick="den_tre_right('09')"><label for="checkbox009" class="custom-checkbox-label">09</label>
					   <input type="checkbox" name="_10" class="custom-checkbox" id="checkbox0010" onClick="den_tre_right('010')"><label for="checkbox0010" class="custom-checkbox-label">10</label>
					   <input type="checkbox" name="_11" class="custom-checkbox" id="checkbox0011" onClick="den_tre_right('011')"><label for="checkbox0011" class="custom-checkbox-label">11</label>
					   <input type="checkbox" name="_12" class="custom-checkbox" id="checkbox0012" onClick="den_tre_right('012')"><label for="checkbox0012" class="custom-checkbox-label">12</label>
					   <input type="checkbox" name="_13" class="custom-checkbox" id="checkbox0013" onClick="den_tre_right('013')"><label for="checkbox0013" class="custom-checkbox-label">13</label>
					   <input type="checkbox" name="_14" class="custom-checkbox" id="checkbox0014" onClick="den_tre_right('014')"><label for="checkbox0014" class="custom-checkbox-label">14</label>
					   <input type="checkbox" name="_15" class="custom-checkbox" id="checkbox0015" onClick="den_tre_right('015')"><label for="checkbox0015" class="custom-checkbox-label">15</label>
					   <input type="checkbox" name="_16" class="custom-checkbox" id="checkbox0016" onClick="den_tre_right('016')"><label for="checkbox0016" class="custom-checkbox-label">16</label>
				   </div>
				</td></tr>
				<tr><td colspan="2"><fieldset class="step"><legend>Left</legend></fieldset></td></tr>
				<tr><td colspan="2">
					<div class="custom-checkbox-wrapper" id="ck-button" style="margin-bottom: -10px;">
						<!-- (change)="onChange($event.target.value ,$event.target.checked)" -->
					   <input type="checkbox" name="_32" class="custom-checkbox" id="checkbox0032" onClick="den_tre_left(32)"><label for="checkbox0032" class="custom-checkbox-label">32</label>
					   <input type="checkbox" name="_31" class="custom-checkbox" id="checkbox0031" onClick="den_tre_left(31)"><label for="checkbox0031" class="custom-checkbox-label">31</label>
					   <input type="checkbox" name="_30" class="custom-checkbox" id="checkbox0030" onClick="den_tre_left(30)"><label for="checkbox0030" class="custom-checkbox-label">30</label>
					   <input type="checkbox" name="_29" class="custom-checkbox" id="checkbox0029" onClick="den_tre_left(29)"><label for="checkbox0029" class="custom-checkbox-label">29</label>
					   <input type="checkbox" name="_28" class="custom-checkbox" id="checkbox0028" onClick="den_tre_left(28)"><label for="checkbox0028" class="custom-checkbox-label">28</label>
					   <input type="checkbox" name="_27" class="custom-checkbox" id="checkbox0027" onClick="den_tre_left(27)"><label for="checkbox0027" class="custom-checkbox-label">27</label>
					   <input type="checkbox" name="_26" class="custom-checkbox" id="checkbox0026" onClick="den_tre_left(26)"><label for="checkbox0026" class="custom-checkbox-label">26</label>
					   <input type="checkbox" name="_25" class="custom-checkbox" id="checkbox0025" onClick="den_tre_left(25)"><label for="checkbox0025" class="custom-checkbox-label">25</label>
					   <input type="checkbox" name="_24" class="custom-checkbox" id="checkbox0024" onClick="den_tre_left(24)"><label for="checkbox0024" class="custom-checkbox-label">24</label>
					   <input type="checkbox" name="_23" class="custom-checkbox" id="checkbox0023" onClick="den_tre_left(23)"><label for="checkbox0023" class="custom-checkbox-label">23</label>
					   <input type="checkbox" name="_22" class="custom-checkbox" id="checkbox0022" onClick="den_tre_left(22)"><label for="checkbox0022" class="custom-checkbox-label">22</label>
					   <input type="checkbox" name="_21" class="custom-checkbox" id="checkbox0021" onClick="den_tre_left(21)"><label for="checkbox0021" class="custom-checkbox-label">21</label>
					   <input type="checkbox" name="_20" class="custom-checkbox" id="checkbox0020" onClick="den_tre_left(20)"><label for="checkbox0020" class="custom-checkbox-label">20</label>
					   <input type="checkbox" name="_19" class="custom-checkbox" id="checkbox0019" onClick="den_tre_left(19)"><label for="checkbox0019" class="custom-checkbox-label">19</label>
					   <input type="checkbox" name="_18" class="custom-checkbox" id="checkbox0018" onClick="den_tre_left(18)"><label for="checkbox0018" class="custom-checkbox-label">18</label>
					   <input type="checkbox" name="_17" class="custom-checkbox" id="checkbox0017" onClick="den_tre_left(17)"><label for="checkbox0017" class="custom-checkbox-label">17</label>
				   </div>
				</td></tr>
				<tr><td colspan="2">
					<div class="teethImage" id="" style="margin-top: 10px;">
						<span><img src="images/teeth/48.png" alt="teeth48"></span>
						<span><img src="images/teeth/47.png" alt="teeth47"></span>
						<span><img src="images/teeth/46.png" alt="teeth46"></span>
						<span><img src="images/teeth/45.png" alt="teeth45"></span>
						<span><img src="images/teeth/44.png" alt="teeth44"></span>
						<span><img src="images/teeth/43.png" alt="teeth43"></span>
						<span><img src="images/teeth/42.png" alt="teeth42"></span>
						<span><img src="images/teeth/41.png" alt="teeth41"></span>
						<span><img src="images/teeth/31.png" alt="teeth31"></span>
						<span><img src="images/teeth/32.png" alt="teeth32"></span>
						<span><img src="images/teeth/33.png" alt="teeth33"></span>
						<span><img src="images/teeth/34.png" alt="teeth34"></span>
						<span><img src="images/teeth/35.png" alt="teeth35"></>
						<span><img src="images/teeth/36.png" alt="teeth36"></span>
						<span><img src="images/teeth/37.png" alt="teeth37"></span>
						<span><img src="images/teeth/38.png" alt="teeth38"></span>
				  </div>
				</td></tr>
				<tr><td colspan="2"><fieldset class="step"><legend>Check One</legend></fieldset></td></tr>
				<table class="tableResponsive" border="1" width="100%">
					<tbody>
					
					<tr class="checkbox-group" data-group="1">
						<td>Gingivia</td>
						<td> <input  type="checkbox"   id="cheOneGingNor" name="cheOneGingNor"> <span>Normal</span></td>
						<td> <input  type="checkbox"   id="cheOneGingInf" name="cheOneGingInf" > <span>Inflamed</span></td>
						<td> <input  type="checkbox"  id="cheOneGingHiInf" name="cheOneGingHiInf"> <span>Highly Inflamed</span></td>
						</tr>
						<tr class="checkbox-group" data-group="2">
							<td>Deposit</td>
							<td> <input  type="checkbox"  id="cheOneDepSli" name="cheOneDepSli"> <span>Slight</span></td>
							<td> <input  type="checkbox"   id="cheOneDepMod" name="cheOneDepMod"> <span>Moderate</span></td>
							<td> <input  type="checkbox"  id="cheOneDepHea" name="cheOneDepHea"> <span>Heavy</span></td>
						</tr>
						<tr class="checkbox-group" data-group="3">
							<td>Stain</td>
							<td> <input  type="checkbox"  id="cheOneStaSli" name="cheOneStaSli"> <span>Slight</span></td>
							<td> <input  type="checkbox"  id="cheOneStaMod" name="cheOneStaMod"> <span>Moderate</span></td>
							<td> <input  type="checkbox"  id="cheOneStaHea" name="cheOneStaHea"> <span>Heavy</span></td>
						</tr>
						<tr class="checkbox-group" data-group="4">
							<td>Prosthesis Present</td>
							<td> <input  type="checkbox"  id="cheOneProsPreF" name="cheOneProsPreF"> <span>F/F</span></td>
							<td colspan="2"> <input  type="checkbox"  id="cheOneProsPreP" name="cheOneProsPreP"> <span>P/P</span></td>
						</tr>
						<tr class="checkbox-group" data-group="4">
							<td>Prosthesis Needed</td>
							<td> <input  type="checkbox"  id="cheOneProsNeedF" name="cheOneProsNeedF"> <span>F/F</span></td>
							<td colspan="2"> <input  type="checkbox"  id="cheOneProsNeedP" name="cheOneProsNeedP"> <span>P/P</span></td>
						</tr>
						<tr>
							<td>PSR ode:</td>
							<td colspan="2"><span>R:</span>  <input type="number" class="" name="cheOnePsrOdeR" id="cheOnePsrOdeR"></td>
							<td><span>L:</span><input type="number" class="" id="cheOnePsrOdeL" name="cheOnePsrOdeL"> </td>
						</tr>
						</tbody>
						</table>
						<tr><td colspan="2"><fieldset class="step"><legend>Head and Neck</legend></fieldset></td></tr>
						<table class="tableResponsive" border="1" width="100%">
						<tr class="checkbox-group" data-group="5">
							<td colspan="2">Lips</td>
							<td> <input  type="checkbox"  id="headNeckLipN" name="headNeckLipN"> <span>Normal</span></td>
							<td colspan="2"> <input  type="checkbox"  id="headNeckLipA" name="headNeckLipA" > <span>Abnormal</span></td>
						</tr>
						<tr class="checkbox-group" data-group="6">
							<td colspan="2">Buccal mucosa</td>
							<td> <input  type="checkbox"  id="headNeckBucMucN" name="headNeckBucMucN"> <span>Normal</span></td>
							<td colspan="2"> <input  type="checkbox"  id="headNeckBucMucA" name="headNeckBucMucA"> <span>Abnormal</span></td>
						</tr>
						<tr class="checkbox-group" data-group="7">
							<td colspan="2">Pharynx</td>
							<td> <input  type="checkbox"  id="headNeckPharN" name="headNeckPharN"> <span>Normal</span></td>
							<td colspan="2"> <input  type="checkbox"  id="headNeckPharA" name="headNeckPharA"> <span>Abnormal</span></td>
						</tr>
						<tr class="checkbox-group" data-group="8">
							<td colspan="2">hard Palate</td>
							<td> <input  type="checkbox"  id="headNeckHardPalN" name="headNeckHardPalN" > <span>Normal</span></td>
							<td colspan="2"> <input  type="checkbox"  id="headNeckHardPalA" name="headNeckHardPalA" > <span>Abnormal</span></td>
						</tr>
						<tr class="checkbox-group" data-group="9">
							<td colspan="2">Soft Palate</td>
							<td> <input  type="checkbox"  id="headNeckSoftPalN" name="headNeckSoftPalN"> <span>Normal</span></td>
							<td colspan="2"> <input  type="checkbox" id="headNeckSoftPalA" name="headNeckSoftPalA"> <span>Abnormal</span></td>
						</tr>
						<tr class="checkbox-group" data-group="10">
							<td colspan="2">Tongue</td>
							<td> <input  type="checkbox" id="headNeckTongN" name="headNeckTongN"> <span>Normal</span></td>
							<td colspan="2"> <input  type="checkbox"  id="headNeckTongA" name="headNeckTongA"> <span>Abnormal</span></td>
						</tr>
						<tr class="checkbox-group" data-group="11">
							<td colspan="2">Sublingual</td>
							<td> <input  type="checkbox" id="headNeckSubN" name="headNeckSubN"> <span>Normal</span></td>
							<td colspan="2"> <input  type="checkbox" id="headNeckSubA" name="headNeckSubA"> <span>Abnormal</span></td>
						</tr>
						<tr class="checkbox-group" data-group="12">
							<td colspan="2">TMG</td>
							<td> <input  type="checkbox"id="headNeckTmgN" name="headNeckTmgN"> <span>Normal</span></td>
							<td colspan="2"> <input  type="checkbox" id="headNeckTmgA" name="headNeckTmgA"> <span>Abnormal</span></td>
						</tr>
						<tr class="checkbox-group" data-group="13">
							<td colspan="2">Neck Nodes</td>
							<td> <input  type="checkbox" id="headNeckNecNodN" name="headNeckNecNodN"> <span>Normal</span></td>
							<td colspan="2"> <input  type="checkbox" id="headNeckNecNodA" name="headNeckNecNodA"> <span>Abnormal</span></td>
						</tr>
					</tbody>
				  </table>
				  <tr>
					<td><button mat-raised-button color="primary" type="button" id="DentalTreatRecord" name="DentalTreatRecord" class="neura_pharmacybill" >Record</button></td>
      				<td><button mat-raised-button color="primary" type="button" id="DentalTreatSignOff" name="DentalTreatSignOff" class="neura_generatebill">SignOff</button></td>
					  <input type="hidden" id="denTreLeft" name="denTreLeft" >
					  <input type="hidden" id="denTreRight" name="denTreRight" >
					  <input type="hidden" id="dispatch" name="dispatch">
					  <input type="hidden" name="patientId" id="patientId" />
                      <input type="hidden" id="episodeId" name="episodeId" />
					  
				</tr>
			</table>
		</div>
	</form>
</div>
<!--------------------------------Dental plan end--------------------------->

<!---------------2---------------------->
<div class="" id="dermotology" style="margin-top: 10px;display:none">
	<form id="dermotologyForm" name="dermotologyForm">
		<label class="heading">Dermatology Note</label>
		<table style="margin-top: 20px;">
			<tr >
				<label class="dentalAdvice"></label>
				<textarea  placeholder="Enter Dermatology Note"  name="dermotology_remarks" class="form-control pat_row" style="width: 100%; margin-bottom: 5px;"></textarea>
			</tr>
		</table>
	</form>
</div>


<!--------------------3------------------------------------>
<div class="" id="opthalamicOpMain" style="margin-top: 10px; display: none;">
	<form id="opthalamicOpForm" name="opthalamicOpForm">
		<label class="heading">OPHTHALMIC EXAMINATION</label>
<table>
	<tr><td colspan="2"><fieldset class="step"><legend>Details</legend></fieldset></td></tr>
<tr class="hder"><td width="33%"><label>Parameters</label></td><td width="33%"><label>Right</label></td><td width="33%"><label>Left</label></td></tr>
<tr><td width="33%"><select name="detailsOpthalimic1" id="detailsOpthalimic1" class="input_field_color" >  <option value="">Select</option>   <option value="Uncorrected And Corrected">Uncorrected And Corrected</option>  <option value="Pupillary Reactions">Pupillary Reactions</option> <option value="Eye Movements">Eye Movements</option><option value="Visual Fields">Visual Fields</option><option value="Appearance of external eye">Appearance of external eye</option><option value="Ophthalmoscope">Ophthalmoscope</option> <option value="Slit lamp examination finding">Slit lamp examination finding</option> </select></td><td width="33%"><input type="text" id="right1" name="right1" class="input_field_medium validate[optional,maxSize[100]]" maxlength="100"/></td><td width="33%"><input type="text" id="left1" name="left1" class="input_field_medium validate[optional,maxSize[100]]" maxlength="100"/></td></tr>
<tr><td width="33%"><select name="detailsOpthalimic2" id="detailsOpthalimic2" class="input_field_color" > <option value="">Select</option>   <option value="Uncorrected And Corrected">Uncorrected And Corrected</option>  <option value="Pupillary Reactions">Pupillary Reactions</option> <option value="Eye Movements">Eye Movements</option><option value="Visual Fields">Visual Fields</option><option value="Appearance of external eye">Appearance of external eye</option><option value="Ophthalmoscope">Ophthalmoscope</option> <option value="Slit lamp examination finding">Slit lamp examination finding</option> </select></td><td width="33%"><input type="text" id="right2" name="right2" class="input_field_medium validate[optional,maxSize[100]]" maxlength="100"/></td><td width="33%"><input type="text" id="left2" name="left2" class="input_field_medium validate[optional,maxSize[100]]" maxlength="100"/></td></tr>
<tr><td width="33%"><select name="detailsOpthalimic3" id="detailsOpthalimic3" class="input_field_color" >   <option value="">Select</option>   <option value="Uncorrected And Corrected">Uncorrected And Corrected</option>  <option value="Pupillary Reactions">Pupillary Reactions</option> <option value="Eye Movements">Eye Movements</option><option value="Visual Fields">Visual Fields</option><option value="Appearance of external eye">Appearance of external eye</option><option value="Ophthalmoscope">Ophthalmoscope</option> <option value="Slit lamp examination finding">Slit lamp examination finding</option> </select></td><td width="33%"><input type="text" id="right3" name="right3" class="input_field_medium validate[optional,maxSize[100]]" maxlength="100"/></td><td width="33%"><input type="text" id="left3" name="left3" class="input_field_medium validate[optional,maxSize[100]]" maxlength="100"/></td></tr>
<tr><td width="33%"><select name="detailsOpthalimic4" id="detailsOpthalimic4" class="input_field_color" >   <option value="">Select</option>   <option value="Uncorrected And Corrected">Uncorrected And Corrected</option>  <option value="Pupillary Reactions">Pupillary Reactions</option> <option value="Eye Movements">Eye Movements</option><option value="Visual Fields">Visual Fields</option><option value="Appearance of external eye">Appearance of external eye</option><option value="Ophthalmoscope">Ophthalmoscope</option> <option value="Slit lamp examination finding">Slit lamp examination finding</option> </select></td><td width="33%"><input type="text" id="right4" name="right4" class="input_field_medium validate[optional,maxSize[100]]" maxlength="100"/></td><td width="33%"><input type="text" id="left4" name="left4" class="input_field_medium validate[optional,maxSize[100]]" maxlength="100"/></td></tr>
<tr><td width="33%"><select name="detailsOpthalimic5" id="detailsOpthalimic5" class="input_field_color" > <option value="">Select</option>   <option value="Uncorrected And Corrected">Uncorrected And Corrected</option>  <option value="Pupillary Reactions">Pupillary Reactions</option> <option value="Eye Movements">Eye Movements</option><option value="Visual Fields">Visual Fields</option><option value="Appearance of external eye">Appearance of external eye</option><option value="Ophthalmoscope">Ophthalmoscope</option> <option value="Slit lamp examination finding">Slit lamp examination finding</option> </select></td><td width="33%"><input type="text" id="right5" name="right5" class="input_field_medium validate[optional,maxSize[100]]" maxlength="100"/></td><td width="33%"><input type="text" id="left5" name="left5" class="input_field_medium validate[optional,maxSize[100]]" maxlength="100"/></td></tr>
<tr><td width="33%"><select name="detailsOpthalimic6" id="detailsOpthalimic6" class="input_field_color" ><option value="">Select</option>   <option value="Uncorrected And Corrected">Uncorrected And Corrected</option>  <option value="Pupillary Reactions">Pupillary Reactions</option> <option value="Eye Movements">Eye Movements</option><option value="Visual Fields">Visual Fields</option><option value="Appearance of external eye">Appearance of external eye</option><option value="Ophthalmoscope">Ophthalmoscope</option> <option value="Slit lamp examination finding">Slit lamp examination finding</option> </select></td><td width="33%"><input type="text" id="right6" name="right6" class="input_field_medium validate[optional,maxSize[100]]" maxlength="100"/></td><td width="33%"><input type="text" id="left6" name="left6" class="input_field_medium validate[optional,maxSize[100]]" maxlength="100"/></td></tr>
<tr><td width="33%"><select name="detailsOpthalimic7" id="detailsOpthalimic7" class="input_field_color" ><option value="">Select</option>   <option value="Uncorrected And Corrected">Uncorrected And Corrected</option>  <option value="Pupillary Reactions">Pupillary Reactions</option> <option value="Eye Movements">Eye Movements</option><option value="Visual Fields">Visual Fields</option><option value="Appearance of external eye">Appearance of external eye</option><option value="Ophthalmoscope">Ophthalmoscope</option> <option value="Slit lamp examination finding">Slit lamp examination finding</option> </select></td><td width="33%"><input type="text" id="right7" name="right7" class="input_field_medium validate[optional,maxSize[100]]" maxlength="100"/></td><td width="33%"><input type="text" id="left7" name="left7" class="input_field_medium validate[optional,maxSize[100]]" maxlength="100"/></td></tr><tr><td><input type="button" name="opthalamicOpNotesBtn" id="opthalamicOpNotesBtn" value="Record" style=" background-color: #00FF00;display:none; "/><input type="button" name="opthalamicOpNotesSignOff" id="opthalamicOpNotesSignOff" value="Sign Off" style=" background-color: #00FF00;display:none; "/></td></tr> </table>
<table class="sight">
	<tr>
		<td class="sight_border"></td>
		<td colspan="4" style="background-color: #babaf1;"><b>Right Eye</b></td>
		<td colspan="4" style="background-color: #babaf1;"><b>Left Eye</b></td>
	</tr>
	<tr>
		<th class="sight_border"></th>
		<th>Sphere</th>
		<th>Cyl</th>
		<th>Axis</th>
		<th>Visual Acuity</th>
		<th>Sphere</th>
		<th>Cyl</th>
		<th>Axis</th>
		<th>Visual Acuity</th>
	</tr>
	<tr>
		<td class="sight_border">DV</td>
		<td><input type="text" name="right_sphere_dv" id="right_sphere_dv" class="input_field_color"></td>
		<td><input type="text" name="right_cyl_dv" id="right_cyl_dv" class="input_field_color"></td>
		<td><input type="text" name="right_axis_dv" id="right_axis_dv" class="input_field_color"></td>
		<td><input type="text" name="right_visual_dv" id="right_visual_dv" class="input_field_color"></td>
		<td><input type="text" name="left_sphere_dv" id="left_sphere_dv" class="input_field_color"></td>
		<td><input type="text" name="left_cyl_dv" id="left_cyl_dv" class="input_field_color"></td>
		<td><input type="text" name="left_axis_dv" id="left_axis_dv" class="input_field_color"></td>
		<td><input type="text" name="left_visual_dv" id="left_visual_dv" class="input_field_color"></td>
	</tr>
	<tr>
		<td class="sight_border">NV</td>
		<td><input type="text" name="right_sphere_nv" id="right_sphere_nv" class="input_field_color"></td>
		<td><input type="text" name="right_cyl_nv" id="right_cyl_nv" class="input_field_color"></td>
		<td><input type="text" name="right_axis_nv" id="right_axis_nv" class="input_field_color"></td>
		<td><input type="text" name="right_visual_nv" id="right_visual_nv" class="input_field_color"></td>
		<td><input type="text" name="left_sphere_nv" id="left_sphere_nv" class="input_field_color"></td>
		<td><input type="text" name="left_cyl_nv" id="left_cyl_nv" class="input_field_color"></td>
		<td><input type="text" name="left_axis_nv" id="left_axis_nv" class="input_field_color"></td>
		<td><input type="text" name="left_visual_nv" id="left_visual_nv" class="input_field_color"></td>
	</tr>
</table>
<tr>
	<label class="dentalAdvice">Remarks</label>
	<textarea  placeholder="Enter Remarks"  name="remarks" id="remarks" class="form-control pat_row" style="width: 100%; margin-bottom: 5px;"></textarea>
</tr>
<table>
                <tr>
					<td><button mat-raised-button color="primary" type="button" id="opthamologyRecord" name="opthamologyRecord" class="neura_pharmacybill" >Record</button></td>
      				<td><button mat-raised-button color="primary" type="button" id="opthamologySignOff" name="opthamologySignOff" class="neura_generatebill">SignOff</button></td>
				</tr>
</table>
 
</form>
</div>

</div>


  <!-- Ending of speciality -->


  