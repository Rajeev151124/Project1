var serverLink = "http://202.65.129.140:9001/";
//aadhaar submit btn start here
function addAbhaAddress(){
	document.getElementById("submitAadhar").disabled = true;
	var aadharNum = document.getElementById('aadharNum').value;
	var agreeChk = document.getElementById('agreeChk').checked;
	if (!aadharNum) {
		alert("Please enter the aadhaar number ");
		document.getElementById("submitAadhar").disabled = false;
		// document.getElementById("aadharNum").disabled = false;
		// document.getElementById("submitAadhar").disabled = false;
		return;
	}
	if (aadharNum.length !== 12) {
		alert("Please enter valid 12-digit aadhaar number");
		document.getElementById("submitAadhar").disabled = false;
		// document.getElementById("aadharNum").disabled = false;
		// document.getElementById("submitAadhar").disabled = false;

		return; 
	}
	if (!agreeChk) {
		alert("Please click the checkbox to agree");
		document.getElementById("submitAadhar").disabled = false;
		return;
	}
	//document.getElementById('aadharNum').value = '';

		$.ajax({
				url:serverLink+"v3/abhaCreation/requestOTPByAadhaar",
				type: 'post',
				data: aadharNum,      
				contentType:"text/plain",	
				success: function (data){
					const addharSub = JSON.parse(data);
					console.log("typeOf==="+typeof(addharSub))
					console.log("total data==123==="+ JSON.stringify(addharSub));
					if(addharSub.status != 503){
						//console.log("===txnID==="+txnId.txnId);
						document.getElementById("aadhaarOtp").style.display="table-row";
						$("#aadhaarOtpTd").addClass("widthSet");
						document.getElementById("addharSubMsg").innerHTML= addharSub.message;
						$.cookie("txnId", addharSub.txnId);
						document.getElementById("aadharNum").disabled = true;
						document.getElementById("submitAadhar").disabled = true;
						
					}
					else{
						alert("Please re-enter Aadhaar Number");
						document.getElementById("submitAadhar").disabled		=	false;
					}
					document.getElementById("submitAadhar").disabled = true;
				
				},
				error: function (data){
					alert("Please enter the valid aadhaar number / Try after sometime");
					document.getElementById("submitAadhar").disabled		=	false;
					console.log("txnId Creation Failed=="+JSON.stringify(data)+", please try again.");        
				}

			});
		
}
//aadhaar submit btn start here	
//enter Otp submit btn start here
function aadhaarOtp(){
	document.getElementById("submitOtp").disabled = true;
	var aadharOtp = document.getElementById('aadharNumOTP').value;
	var aadharRegisterNum = document.getElementById('aadharRegisterNum').value;
	var numberMatch = document.getElementById('aadharRegisterNum').innerHTML;
	var mobileNumberFlow = document.getElementById("mobileNumberFlow").value
		if (!aadharOtp) {
			alert("Please enter OTP");
			document.getElementById('mobileNumberFlow').style.display = 'none';
			document.getElementById("submitOtp").disabled = false;
			return false;
		}
		if (aadharOtp.length !== 6) {
			alert("Please enter valid 6-digit aadhaar OTP");
			document.getElementById("aadharNumOTP").disabled = false;
			document.getElementById("submitOtp").disabled = false;
			document.getElementById('mobileNumberFlow').style.display = 'none';
			return false;
		}
		if (!aadharRegisterNum || aadharRegisterNum.length < 10) {
			document.getElementById('mobileNumberFlow').style.display = 'none';
			// alert("Please enter 10 digit mobile number");
			document.getElementById('aadhar_message').textContent = "Please enter valid 10 digit mobile number";
			document.getElementById("submitOtp").disabled = false;
			return false; 
		}
		const isAllSame = aadharRegisterNum.length > 0 && aadharRegisterNum.split('').every(digit => digit === aadharRegisterNum[0]);

		if (isAllSame) {
			alert("Mobile number cannot consist of all the same digits.") 
			document.getElementById('mobileNumberFlow').style.display = 'none';
			document.getElementById("aadharRegisterNum").disabled = false;
			document.getElementById("submitOtp").disabled = false;
			document.getElementById('aadharRegisterNum').value = ""; 
			
			return;
		}
		 if(aadharOtp != null && aadharOtp != ''){			
				$.ajax({
					url: serverLink+"v3/abhaCreation/enrollByAadhaar",
					type: 'post',
					data: '{"txnId":"'+$.cookie("txnId")+'","otpValue": "'+aadharOtp+'","mobile": "'+aadharRegisterNum+'"}',       
					contentType:"application/json; charset=utf-8",	
					success: function (data){ 
					$("#mobileOTPORAlredy").addClass("widthSet");
					const otpSub = JSON.parse(data);
						console.log("Otp Submit==="+typeof(otpSub));					
						console.log("Otp Submit==="+JSON.stringify(otpSub));

						// if(otpSub.authResult =="failed"){
						// 	alert("Entered OTP is either expired or incorrect");
						// 	return false;
						// }
						$.cookie("vieProXtoken", otpSub.tokens.token);
						console.log("x-token otp time==="+$.cookie("vieProXtoken"));
					//alert(otpSub.isNew+"======"+otpSub.ABHAProfile.mobile);
							//	if(otpSub.message == "This account already exist"){
							//	if(otpSub.isNew == false && otpSub.ABHAProfile.mobile == aadharRegisterNum){
								if(otpSub.isNew == false && otpSub.ABHAProfile.mobile == aadharRegisterNum ){
								//	alert("if");
									document.getElementById('AlredyExist').style.display='table-row';
									document.getElementById("abhaNumFetch").innerHTML= otpSub.ABHAProfile.ABHANumber;
									document.getElementById('mobileNumberFlow').style.display='none';	
									document.getElementById("aadharNumOTP").disabled = true;
									document.getElementById("resendOTP").style.pointerEvents = "none";
									document.getElementById("aadharRegisterNum").disabled = true;
									document.getElementById("submitOtp").disabled = true;
								}else{
									//alert("else");
									var mobileNumber = document.getElementById('aadharRegisterNum').value;
									document.getElementById('AlredyExist').style.display='none';
									document.getElementById("mobileNumberFlow").style.display= "table-row";
									document.getElementById("mobileNumberId").style.display= "table-row";
									document.getElementById("mobileNumber").value= mobileNumber;
									document.getElementById("mobileNumber").disabled = true;
									document.getElementById("aadharNumOTP").disabled = true;
									document.getElementById("resendOTP").style.pointerEvents = "none";
									document.getElementById("aadharRegisterNum").disabled = true;
									document.getElementById("submitOtp").disabled = true;
								}	
					},
					error: function (data){
						alert("Invalid OTP");
						document.getElementById('aadharNumOTP').value = ""; 
						document.getElementById('aadharRegisterNum').value = ""; 
						document.getElementById("aadharNumOTP").disabled = false;
						document.getElementById("aadharRegisterNum").disabled = false;
						document.getElementById('mobileNumberFlow').style.display='none';
						console.log("submit OTP  Failed "+JSON.stringify(data)+", please try again.");   
						document.getElementById("submitOtp").disabled = false;
					}

					});
							
			}else{
				alert("Please enter OTP");
				document.getElementById('submitOtp').disabled=false;	
				document.getElementById('mobileNumberFlow').style.display = 'none';
			}
}


//NHA mobile link start here
function nhaMobileLink(){
	document.getElementById('submitMobNum').disabled=true;
var mobileNumber = document.getElementById('mobileNumber').value;

if (mobileNumber.length !== 10) {
	document.getElementById('error_message').textContent = "Please enter valid 10 digit mobile number";
	document.getElementById('submitMobNum').disabled=false;
	return;
}
const isAllSame = mobileNumber.length > 0 && mobileNumber.split('').every(digit => digit === mobileNumber[0]);

    if (isAllSame) {
		alert("Mobile number cannot consist of all the same digits.");
		document.getElementById("mobileNumber").value = '';
			document.getElementById("mobileNumberFlow").style.display = "none";
			document.getElementById('submitMobNum').disabled=false;
		
    } 
		if(aadharNumOTP != null && aadharNumOTP != ''){
		$.ajax({
			url: serverLink+"v3/abhaCreation/requestOTPByMobile",
			type: 'post',
			data: '{"txnId":"'+$.cookie("txnId")+'","mobile": "'+mobileNumber+'"}',       
			contentType:"application/json; charset=utf-8",	
			success: function (data){ 
			const mobileLinked = JSON.parse(data);
		console.log("typeOf==="+typeof(mobileLinked))
			console.log("total data==123==="+ JSON.stringify(mobileLinked));
			console.log("===txnID==="+mobileLinked.mobileLinked);
				document.getElementById("mobileNumberOtpId").style.display = "block";
				document.getElementById("mobOtpSubMsg").innerHTML = mobileLinked.message;
				document.getElementById("mobOtpSubMsg").disabled=true;
				$("#mobileNumberOtpIdAdd").addClass("widthSet");							
			},
			error: function (data){
				console.log("submit Mobile Number Failed "+JSON.stringify(data)+", please try again.");
				document.getElementById('submitMobNum').disabled=false;				
			}

			});
			}else{
			alert("Please enter mobile number");
		document.getElementById('submitMobNum').disabled=true;	
		}
}
//NHA mobile link end here
//NHA mobile OTp start here
function nhaMobileOtp(){
document.getElementById('submitMobNumOtp').disabled=true;	
			var mobileNumberOtp = document.getElementById('mobileNumberOtp').value;
			if (!mobileNumberOtp) {
				alert("Please enter OTP");
				document.getElementById('submitMobNumOtp').disabled=false;	
				return;
			}
			if (mobileNumberOtp.length !== 6) {
				document.getElementById('mobile_message').textContent = "Please enter valid 6-digit NHA OTP";
				document.getElementById('submitMobNumOtp').disabled=false;	
				return;
			}
			document.getElementById("tableAbhafeilds").style.display = "none";
			document.getElementById("tableAbhafeildsTd").style.display = "none";
				$.ajax({
					url: serverLink+"v3/abhaCreation/verifyMobile",
					type: 'post',
					data: '{"txnId":"'+$.cookie("txnId")+'","otpValue": "'+mobileNumberOtp+'"}',
					contentType:"application/json; charset=utf-8",	
					success: function (data){
				document.getElementById('submitMobNumOtp').disabled=true;							
						console.log("datNormal==="+data)
						const NHAotpdata = JSON.parse(data);
						console.log("typeOf OTP==="+typeof(NHAotpdata))
						console.log("===data check==="+JSON.stringify(NHAotpdata));
						if(NHAotpdata.authResult != 'success'){
							alert("Entered OTP is either expired or incorrect");
							document.getElementById("mobileNumberOtp").value= "";
								document.getElementById("tableAbhafeilds").style.display = "none";
								//document.getElementById("mobileNumberOtp").style.display = "none";
								document.getElementById('AlredyExist').style.display='none';
								//document.getElementById("abhaNumFetch").innerHTML= NHAotpdata.accounts[0].ABHANumber;
								document.getElementById('mobileNumberFlow').style.display='table-row';	
								document.getElementById('mobileNumberOtpIdAdd').style.display='table-row';	
								document.getElementById('tableAbhafeildsTd').style.display='none';	
								document.getElementById('submitMobNumOtp').disabled=true;	
								return false;
						}else{
							$("#tableAbhafeildsTd").addClass("widthSet100");
						console.log("===data ABHANumber==="+JSON.stringify(NHAotpdata.accounts[0].name))
						const emptyAbha =NHAotpdata.accounts[0].name;
								if(emptyAbha!= undefined){
								
										multiAbhaCreation();
								}else{
									document.getElementById("tableAbhafeilds").style.display = "none";
									document.getElementById('AlredyExist').style.display='table-row';
									document.getElementById("abhaNumFetch").innerHTML= NHAotpdata.accounts[0].ABHANumber;
									document.getElementById('mobileNumberFlow').style.display='none';	
									document.getElementById('mobileNumberOtpIdAdd').style.display='none';	
									document.getElementById('tableAbhafeildsTd').style.display='none';	
								}
					
						
					}
						//suggestion end here 
						//document.getElementById("SaveDetails").disabled = true;
						//createHealthIdWithPreVerified();
					
					},
					error: function (data){
						alert("Please enter valid OTP")
						console.log("submit Mobile Number Otp  Failed "+JSON.stringify(data)+", please try again.");        
					}

					});	
}
//NHA mobile OTp start here
//abhacreation funtion start here
function multiAbhaCreation(){
	document.getElementById('submitMobNumOtp').disabled=true;	
		//alert("condition false");
								document.getElementById("tableAbhafeilds").style.display = "table";
								//document.getElementById('tableAbhafeildsTd').style.display="";	
								//document.getElementById('tableAbhafeildsTd').style.display="";
							$("#tableAbhafeildsTd").css("display", "");								
								$("#tableAbhafeildsTd").addClass("widthSet");
								
								//suggestion start here
										$.ajax({
											url: serverLink+"v3/abhaCreation/abhaSuggestion",
											type: 'get',
											headers: { "Transaction_id":$.cookie("txnId")},
											//data: '{"txnId":"'+$.cookie("txnId")+'","otpValue": "'+mobileNumberOtp+'"}',
											contentType:"application/json; charset=utf-8",	
											success: function (data){ 
											const suggestionData = JSON.parse(data);
												console.log("typeOf==="+typeof(suggestionData))
											console.log("===data==="+suggestionData);
											document.getElementById("suggestionFetch").innerHTML = suggestionData.abhaAddressList;
											
											document.getElementById("CreateNewAdd").disabled = true;   
											//document.getElementById("SaveDetails").disabled = true;
											//createHealthIdWithPreVerified();
											},
											error: function (data){
												console.log("submit Mobile Number Otp  Failed "+JSON.stringify(data)+", please try again.");
												document.getElementById("CreateNewAdd").disabled = false;        
											}

											});
}
//abhacreation funtion start here





//creatAbhaAddress start here 
function creatAbhaAddress(){
var abhaAddress = document.getElementById('abhaAddress').value; 
				$.ajax({
					url: serverLink+"v3/abhaCreation/addAbhaAddress",
					type: 'post',
					//data: '{ "txnId": "'+$.cookie("txnId")+'"}',
				 data:'{"txnId": "'+$.cookie("txnId")+'","abhaAddress": "'+ abhaAddress +'"}',
					// headers: { "X-CM-ID": "sbx"},	
					contentType:"application/json; charset=utf-8",	
					success: function (data){   
					const phrAddress = JSON.parse(data);
								console.log("===data=="+JSON.stringify(phrAddress))
					//console.log("SaveDetails123 === "+JSON.stringify(dataConvert));
					console.log("create X-token === "+$.cookie("vieProXtoken"));
				//	$.cookie("qrCode", data.token);
					//$.cookie("createABHA", phrAddress.token);
					viewprofile();
					
					},
					error: function (data){
						console.log("submit  Creation Failed "+JSON.stringify(data)+", please try again.");
						document.getElementById("alreadyExits").style.display = "table-row";							
					}

					});	
}
//creatAbhaAddress end here 



//view profile start here
function viewprofile(){
	//debugger;
	document.getElementById("CreateNewAdd").disabled = true;
	document.getElementById("SaveDetails").disabled = true;
	document.getElementById("viewProfileBtn").disabled = true;
	console.log("passTokend checked ==="+$.cookie("vieProXtoken"));
	$.ajax({
					url: serverLink+"v3/account/profile",
					type: 'get',
					headers: { "X-Token": "Bearer "+$.cookie("vieProXtoken")},
							 
					contentType:"application/json; charset=utf-8",	
					success: function (data){ 	
					const profilebody = JSON.parse(data);
						console.log("profileData ==="+typeof(profilebody));					
						console.log("profileData123 ==="+JSON.stringify(profilebody));
						
					
					 document.getElementById('abhaAddress1').value = profilebody.ABHANumber;
						if(profilebody.healthIdNumber != 'null'){
							document.getElementById('abhaAddress1').readOnly = true;
						}
						 
						document.getElementById('abhaId').value = profilebody.preferredAbhaAddress;
						if(profilebody.preferredAbhaAddress != 'null'){
							document.getElementById('abhaId').readOnly = true;
						}
						document.getElementById("firstName").readOnly = true;
						
						document.getElementById('firstName').value = profilebody.firstName;
						document.getElementById("middleName").readOnly = true;
						document.getElementById('middleName').value = profilebody.middleName;
						document.getElementById("lastName").readOnly = true;
						document.getElementById('lastName').value = profilebody.lastName;
						if( profilebody.gender == "F"){
							  $("#gender option[value='1002']").attr("selected",true);
							//  $('#gender').css('pointer-events','none');
							  document.getElementById("gender").style.pointerEvents = "none";
							  document.getElementById("title").style.pointerEvents = "none";
							  $("#title option[value='1004']").attr("selected",true);
						}else if(profilebody.gender == "M"){
							  $("#gender option[value='1001']").attr("selected",true);
							  document.getElementById("gender").style.pointerEvents = "none";
							  document.getElementById("title").style.pointerEvents = "none";
							   $("#title option[value='1001']").attr("selected",true);
						}else{
							
						}
						if(profilebody.email != undefined && profilebody.email != 'null' ){
					document.getElementById('email').value = profilebody.email;
						}else{
							document.getElementById('email').value = ''
						}
						
						document.getElementById('mobile').value = profilebody.mobile;
						document.getElementById("mobile").style.pointerEvents = "none";
						document.getElementById('corrPincode').value = profilebody.pincode;
						document.getElementById('dateOfBirth').readOnly = true;
						 
						var dateOfDay = profilebody.dayOfBirth;
						var dateOfMonth = profilebody.monthOfBirth;
						if(dateOfDay.length ==2){
							dateOfDay = profilebody.dayOfBirth;
						}else{
							dateOfDay = 0+profilebody.dayOfBirth;
						}
						if(dateOfMonth.length ==2){
							dateOfMonth = profilebody.monthOfBirth;
						}else{
							dateOfMonth = 0+profilebody.monthOfBirth;
						}


						document.getElementById('dateOfBirth').value = profilebody.dayOfBirth +"/"+profilebody.monthOfBirth+"/"+profilebody.yearOfBirth;
						if(document.getElementById('dateOfBirth').value != null){
						var formStatus = $('#dateOfBirth').validationEngine('validate');
						document.getElementById("dateOfBirth").style.pointerEvents = "none";
						
						if(!formStatus) {findAgeFromDOB(this.value,'ageYear','ageMonth','ageDays','dateOfBirth','estimatedAge');}
						}
						document.getElementById("dateOfBirth").onblur();
						document.getElementById('ageYear').readOnly = true;
						document.getElementById('ageMonth').readOnly = true;
						document.getElementById('ageDays').readOnly = true;
						document.getElementById('imagePath').style.display='block';
						document.getElementById('photoCard').src = "data:image/png;base64,"+profilebody.profilePhoto;
							var doorNo = profilebody.address;
			var doorno1 = doorNo.split(', ');
					
					//alert(doorno1[0]);
					
					if(doorno1[0] != '' && doorno1[0] != 'null'){
					document.getElementById('corrHsno').value =doorno1[0]; 
					}else{
						document.getElementById('corrHsno').value ='';
					}
						document.getElementById("corrPincode").onblur();
					qrCOde();
					$("#accordion h3:first-child").click();						
					$("#accordion h3~").click();
					},
					error: function (data){
						console.log("submit OTP  Failed "+JSON.stringify(data)+", please try again.");        
					}
			
					});
}
//view profile end here


//step 8 PNG end here
function qrCOde(){
//console.log("Authorization===="+ "Bearer " + $.cookie("abhatoken"));
console.log("x_Token====Bearer "+ $.cookie("qrCode"));
				
					$.ajax({
				//url: "https://healthidsbx.abdm.gov.in/api/v1/account/getPNGCard",
				url: serverLink+"v3/account/getCard",
				type: 'GET',
			//	data: '{"id":"'+userName+'-1338","name":"'+userName+'","type":"HIP","active":true,"alias":["EG"]}',
				headers: { "X-Token": "Bearer " + $.cookie("vieProXtoken") },
				success: function (data){
				  //  alert("Outlet Created");
		//	alert(JSON.stringify(data));
			
					document.getElementById('abdmCard').src = "data:image/png;base64,"+data;
					$("#popABDMCard").css("display", "block");
			//	alert(	document.getElementById('abdmCard').src);
						//document.getElementById('abhaCardData').value = data.mobile;
//alert(JSON.stringify(data))
				},
				error: function (data){
					console.log("PNG Failed, please try again.");        
				}

			});
			
			 
	};

//close card start here 
function closeCard(){
$("#popABDMCard").css("display", "none");
$("#popABDMPdfCard").css("display", "none");
$("#accordion h3:nth-child(2)").click();

}
//close card end here	
//donload card start here 
function downloadOption() {
			 var img = document.getElementById("abdmCard").src ;
			 var a  = document.createElement('a');
				a.href = img;
				a.download = 'ABHA Card.png';
				a.click()
			
};
//donload card end here 







$(document).ready(function(){

//var serverLink = "http://localhost:9191/";
//var serverLink = "http://199.166.155.90:2021/";
var serverLink = "http://202.65.129.140:9001/";
//var serverLink = "https://199.166.155.150:8443/";
//var serverLink = "https://202.65.129.139:8443/";
var serverSubLink = "v1/registration/aadhaar/";


//step 2 resend OTP start here
		 $( "#resendOTP" ).click(function() {
					var aadharNum = document.getElementById('aadharNum').value;
					$.ajax({
							url: serverLink+serverSubLink+"resendAadhaarOtp",
							type: 'post',
							data: '{"txnId": "'+$.cookie("txnId")+'"}',       
							contentType:"application/json; charset=utf-8",	
							success: function (data){       
							//alert("Aadhar transient id === "+JSON.stringify(data));
							},
							error: function (data){
								console.log("txnId Creation Failed"+JSON.stringify(data)+", please try again.");        
							}

						});
		});
//step 2 resend OTP end here

//step 3 submitOtp start here
	$( "#submitOtp" ).click(function() {
		/* var aadharOtp = document.getElementById('aadharNumOTP').value;
		var aadharRegisterNum = document.getElementById('aadharRegisterNum').value;
		var numberMatch = document.getElementById('aadharRegisterNum').innerHTML;
		
		 if(aadharOtp != null && aadharOtp != ''){			
				$.ajax({
					url: serverLink+"v3/abhaCreation/enrollByAadhaar",
					type: 'post',
					data: '{"txnId":"'+$.cookie("txnId")+'","otpValue": "'+aadharOtp+'","mobile": "'+aadharRegisterNum+'"}',       
					contentType:"application/json; charset=utf-8",	
					success: function (data){ 	
					const otpSub = JSON.parse(data);
						console.log("Otp Submit==="+typeof(otpSub));					
						console.log("Otp Submit==="+JSON.stringify(otpSub));
								if(otpSub.message != "This account already exist"){
									document.getElementById('AlredyExist').style.display='table-row';
									document.getElementById("abhaNumFetch").innerHTML= otpSub.ABHAProfile.ABHANumber;
									document.getElementById('mobileNumberFlow').style.display='none';
									$.cookie("vieProXtoken", otpSub.tokens.token);
									
								}else{
									var mobileNumber = document.getElementById('aadharRegisterNum').value;
									document.getElementById('AlredyExist').style.display='none';
									document.getElementById("mobileNumber").value= mobileNumber;
									
								}	
					
					
					},
					error: function (data){
						console.log("submit OTP  Failed "+JSON.stringify(data)+", please try again.");        
					}

					});
							
			}else{
				alert("Please Enter OTP");
				document.getElementById('submitOtp').disabled=true;	
			} */
	});
//step 3 submitOtp end here

//alredy exit profile botton start here
$( "#viewProfileBtn" ).click(function() {
	
	
});
//alredy exit profile botton end here

//Abha link OTP check	start here 

//Abha link OTP check	end here 



















//step 6 verifyMobileOTP start here	
$("#verifyBtn").click(function() {
				var abhaAddress = document.getElementById('abhaAddress').value;
			//	alert("abc");
			//var tokenForX= "Bearer"+$.cookie('qrCode')
				$.ajax({
					url: serverLink+"v1/phr/search/isExist?phrAddress="+abhaAddress,
					type: 'GET',
					//data: '{"healthId": "'+abhaAddress+'"}',
					//data: '{"healthId": "'+abhaAddress+'@sbx"}',
					headers: { "X-Token": "Bearer "+$.cookie('qrCode')},	
					contentType:"application/json; charset=utf-8",	
					success: function (data){  
						const availCheck = JSON.parse(data);
					console.log("typeOf==="+typeof(availCheck))
					console.log("total data==123==="+ JSON.stringify(availCheck));
					//console.log("===txnID==="+mobileLinked.body.mobileLinked);				
							if(availCheck == true){
								//alert("if");
								 document.getElementById("SaveDetails").disabled = true;
									document.getElementById('alreadyExits').style.display='block';
									document.getElementById('available').style.display='none'; 
								}else{
								//	alert("if else");
								 document.getElementById("SaveDetails").disabled = false;
									document.getElementById('alreadyExits').style.display='none';
									document.getElementById('available').style.display='block'; 
																		}
					},
					error: function (data){
						console.log("submit verification Failed "+JSON.stringify(data)+", please try again.");        
					}

					});
	}); 
//step 6 verifyMobileOTP end here


//step 8 PNG end here

//step 10 Fetch Mode start here	
$("#AbhaVerifyBtn").click(function() {
				var abhaAddress = document.getElementById('abhaAddreSSAddInput').value;
			//	alert("abc");
		//	alert("===="+abhaAddress);
			if(abhaAddress!= null && abhaAddress != ''){
				$.ajax({
					url: serverLink+"v0.5/users/auth/fetch-modes",
					type: 'post',
					//data: '{"healthId": "'+abhaAddress+'"}',
					data: '{"id": "'+abhaAddress+'@sbx"}', 
					headers: { "X-CM-ID": "sbx"},
					contentType:"application/json; charset=utf-8",	
					success: function (data){       
						//	alert(JSON.stringify(data))
					},
					error: function (data){
						console.log("submit verification Failed "+JSON.stringify(data)+", please try again.");        
					}

					});
			}else{
				alert("Please enter ABHA Address");
				document.getElementById('abhaAddreSSAddBtn').disabled=true;
			}
	});
	
	
	$("#DemographyDetailsBtn").click(function() {
		var abhaAddressVerify = document.getElementById('abhaAddreSSAddInput').value;
			var authmodSelect = document.getElementById('authmodSelect').value;
				var nameAbha = document.getElementById('nameAbha').value;
				var genderAbha = document.getElementById('genderAbha').value;
				var dobAbha = document.getElementById('dobAbha').value;
				var mobAbha = document.getElementById('mobAbha').value;
			//	alert("abc");
				$.ajax({
					url: serverLink+"v0.5/users/auth/confirm",
					type: 'post',
					//data: '{"healthId": "'+abhaAddress+'"}',
					data: '{"healthId": "'+abhaAddressVerify+'@sbx","credential": { "authCode": "","demographic":{"name": "'+nameAbha+'", "gender": "'+genderAbha+'","dateOfBirth": "'+dobAbha+'", "identifier": {"type": "MOBILE","value": "'+mobAbha+'"}        }    } }', 
					headers: { "X-CM-ID": "sbx"},
					contentType:"application/json; charset=utf-8",	
					success: function (data){       
					//alert(JSON.stringify(data))
					document.getElementById("abhaAddreSSAddInput").value = abhaAddressVerify;
			patListFunBtnData(abhaAddressVerify);
			
					},
					error: function (data){
						console.log("submit verification Failed "+JSON.stringify(data)+", please try again.");        
					}

					});
	});
	
//step 10 Fetch Modeend here





$( "#mobileAadharOtpBtnFetch" ).click(function() {
	var mobileAadharOtpFetch = document.getElementById('mobileAadharOtpFetch').value;
	 if(mobileAadharOtpFetch != null && mobileAadharOtpFetch != ''){ 
	
 // $("#popUpMainDiv").css("display", "block");
	//$("#DemographyDetails").css("display", "block");
	$("#aadharNumId").css("display", "none");
	$("#tableAbhafeilds").css("display", "none");
	$("#tableAbhaVerify").css("display", "none");
	$("#authMethods").css("display", "none");
	$("#authMethodsotp").css("display", "none");
	$("#newPatientList").css("display", "none");
	$("#VerifyMethods").css("display", "none");
	$("#VerifyMethodsotp").css("display", "none");
	var abhaId = document.getElementById('abhaAddreSSAddInput').value;
	var abhaAddressVerify = document.getElementById('abhaAddreSSAddInput').value;
	 //alert(abhaAddressVerify);
	
	//mobileAadharOtpFetch
	$.ajax({
					url: serverLink+"v0.5/users/auth/confirm",
					type: 'post',
					//data: '{"healthId": "'+abhaAddress+'"}',
				//	data: '{"healthId": "'+abhaAddressVerify+'@sbx","timestamp": "","credential": { "authCode":"'+mobileAadharOtpFetch+'",{"demographic":{"name": "", "gender": "","dateOfBirth": "''", "identifier": {"type": "MOBILE","value": ""}        }    }} }', 
	data: '{"healthId": "'+abhaAddressVerify+'@sbx","credential": { "authCode": "'+mobileAadharOtpFetch+'"}}' ,	
					headers: { "X-CM-ID": "sbx"},
					contentType:"application/json; charset=utf-8",	
					success: function (data){       
							//alert(JSON.stringify(data))
				patListFunBtnData(abhaAddressVerify);
				
				//alert("Data Save in DB");
					},
					error: function (data){
						console.log("submit verification Failed "+JSON.stringify(data)+", please try again.");        
					}

					});
	 }else{
		 alert("Please enter OTP");
				document.getElementById('mobileAadharOtpBtnFetch').disabled=true;	
	 }
});

$('#aadharNumOTP').focus(function () {
if(document.getElementById('aadharNumOTP').value != null){
			document.getElementById('submitOtp').disabled=false;		
			}else{
				document.getElementById('submitOtp').disabled=true;	
			}
});


$('#mobileAadharOtpVerify').focus(function () {
if(document.getElementById('mobileAadharOtpVerify').value != null){
			document.getElementById('mobileAadharOtpBtnVerify').disabled=false;		
			}else{
				document.getElementById('mobileAadharOtpBtnVerify').disabled=true;	
			}
});

$('#mobileAadharOtpFetch').focus(function () {
if(document.getElementById('mobileAadharOtpFetch').value != null){
			document.getElementById('mobileAadharOtpBtnFetch').disabled=false;		
			}else{
				document.getElementById('mobileAadharOtpBtnFetch').disabled=true;	
			}

});

$('#abhaAddressVerify').focus(function () {
if(document.getElementById('abhaAddressVerify').value != null){
			document.getElementById('AbhaVerifyBtn').disabled=false;		
			}else{
				document.getElementById('AbhaVerifyBtn').disabled=true;	
			}
});

});
function patListFunBtnData(sbxAdd){
 $("#popUpMainDiv").css("display", "none");
//alert("tt===="+sbxAdd);
var sbxAddGet='';
if(sbxAddGet == ''){
	sbxAddGet=sbxAdd;
	//alert(sbxAddGet+"===12");
}else{
	sbxAddGet = document.getElementById("abhaAddreSSAddInput").value;
	//alert(sbxAddGet+"===123");
}


	//alert("---"+sbxAdd);
$.ajax({
	
				url: "patientRegistrationAction.do?dispatch=getTreatmentHistory&sbxAdd="+sbxAddGet,
				type: 'GET',
					dataType:"json",
				success: function (data){	
				console.log(JSON.stringify(data));
				if(data.TreatmentData.length){
					
					
					
						var length =data.TreatmentData.length;
						//alert(length);
						$.each(data.TreatmentData, function(i,data){
							
							//console.log(JSON.stringify(data.dataConfirm == undefined));
							 if(data.dataConfirm == undefined){
								
							} else{
								const dataConvert = JSON.parse(data.dataConfirm);
								console.log("===data=="+JSON.stringify(dataConvert))
							console.log(JSON.stringify("===data1=="+dataConvert.auth.patient.id))
								document.getElementById('abhaId').value = dataConvert.auth.patient.id;
						if(dataConvert.auth.patient.id != 'null'){
							document.getElementById('abhaId').readOnly = true;
						}
						
						var healthIdNumber='';
			 if(dataConvert.auth.patient.identifiers.length==1){
				healthIdNumber = ''
			}else{
				healthIdNumber = dataConvert.auth.patient.identifiers[1].value;
			}
						
						
						
						document.getElementById('abhaAddress1').value = healthIdNumber; 
						if(healthIdNumber != 'null'){
							document.getElementById('abhaAddress1').readOnly = true;
						}
						
						/* var firstName='';
						var midName='';
						var LastName='';
						var fullName = dataConvert.auth.patient.name;
						if(fullName != 'null'){
						const myName = fullName.split(" ");
						firstName = myName[0];
						midName = myName[1];
						} */
						
						
						document.getElementById('firstName').value = dataConvert.auth.patient.name;
						if(dataConvert.auth.patient.name != 'null'){
						document.getElementById('firstName').readOnly = true;
						}
						document.getElementById('middleName').value = dataConvert.auth.patient.name;
						if(dataConvert.auth.patient.name != 'null'){
						document.getElementById('middleName').readOnly = true;
						}
						document.getElementById('lastName').value = dataConvert.auth.patient.name;
						if(dataConvert.auth.patient.name != 'null'){
						document.getElementById('lastName').readOnly = true;
						}
						if( dataConvert.auth.patient.gender == "F"){
							  $("#gender option[value='1002']").attr("selected",true);
							  $("#title option[value='1004']").attr("selected",true);
							  $('#gender').css('pointer-events','none');
							  $('#gender').prop('disabled', true);
							  $('#title').css('pointer-events','none');
						}else if(dataConvert.auth.patient.gender == "M"){
							  $("#gender option[value='1001']").attr("selected",true);
							   $("#title option[value='1001']").attr("selected",true);
							   $('#gender').css('pointer-events','none');
							   $('#gender').prop('disabled', true);
							  $('#title').css('pointer-events','none');
						}else{
							
						}
						//document.getElementById('email').value = data.email;
						document.getElementById('mobile').value = dataConvert.auth.patient.identifiers[0].value;
						//document.getElementById('corrPincode').value = data.pincode;
						document.getElementById('dateOfBirth').value = dataConvert.auth.patient.dayOfBirth+'/' + dataConvert.auth.patient.monthOfBirth+'/' + dataConvert.auth.patient.yearOfBirth;
						$('#dateOfBirth').css('pointer-events','none');
						/* if(document.getElementById('dateOfBirth').value != null){
						var formStatus = $('#dateOfBirth').validationEngine('validate');
						if(!formStatus) {findAgeFromDOB(this.value,'ageYear','ageMonth','ageDays','dateOfBirth','estimatedAge');}
						} */
						//document.getElementById('imagePath').style.display='block';
						//document.getElementById('photoCard').src = "data:image/png;base64,"+data.profilePhoto;
							}
								
						});
						
					}
				
				
				},
				error: function (data){
					console.log("PNG Failed, please try again.");        
				}
			
			});
}



//new patient list start here 
function patListFunBtn(){
	$("#treatmentHistoryPP tr").remove();
$.ajax({
				
				url: "patientRegistrationAction.do?dispatch=getTreatmentHistory",
				type: 'GET',
					dataType:"json",
				success: function (data){
				//alert(JSON.stringify(data));
					//const dataConvert = JSON.parse(data.Treatment.dataConfirm);
					//console.log("dataConvert======"+JSON.stringify(data));
					
					
					
				if(data.Treatment.length){
						var length =data.Treatment.length;
						//alert(length);
						$.each(data.Treatment, function(i,data){
							console.log(JSON.stringify(data.dataConfirm == undefined));
							 if(data.dataConfirm == undefined){
								
							} else{
								const dataConvert = JSON.parse(data.dataConfirm);
								addnewPatientList(dataConvert)
								//console.log(JSON.stringify(dataConvert.auth.patient.name));
							}
							
						//console.log(JSON.stringify(data.Treatment.dataConfirm));	
						//	alert(JSON.stringify(dataConvert));
						});
					}
					//alert(JSON.stringify(data.auth));
					//	alert(data.Treatment.length);
				//	const converData = JSON.parse(data);					
		
//console.log("---- "+JSON.stringify(converData));
//console.log("--sdsd-- "+JSON.stringify(converData.auth));

				},
				error: function (data){
					console.log("PNG Failed, please try again.");        
				}

			}); 
			
			}; 
				 
function addnewPatientList(val){
//alert(JSON.stringify(val));
 var mlastRow=document.getElementById('treatmentHistoryPP').rows.length-1;
		var tbl = document.getElementById('treatmentHistoryPP');
		var lastRow = tbl.rows.length;
		var iteration = lastRow;
		var row = tbl.insertRow(lastRow);
		if(lastRow ==0)
			$(row).addClass('hder'); 
		if(mlastRow==-1) {
			var cell0 = row.insertCell(0);
			var textNode = document.createTextNode('ABHA Address');
			cell0.appendChild(textNode);
			var cell1 = row.insertCell(1);
			var textNode = document.createTextNode('ABHA Number');
			cell1.appendChild(textNode);
			var cell5 = row.insertCell(2);
			var textNode = document.createTextNode('Name');
			cell5.appendChild(textNode);
			var cell6 = row.insertCell(3);
			var textNode = document.createTextNode('Gender');
			cell6.appendChild(textNode);
			var cell6 = row.insertCell(4);
			var textNode = document.createTextNode('Adrress');
			cell6.appendChild(textNode);
			var cell6 = row.insertCell(5);
			var textNode = document.createTextNode('DOB');
			cell6.appendChild(textNode);
			var cell6 = row.insertCell(6);
			var textNode = document.createTextNode('Action');
			cell6.appendChild(textNode);
			
			var iteration = 1;
			var row = tbl.insertRow(1);
			mlastRow=0;
		}
		document.getElementById('treatmentHistoryLenPP').value=iteration;
	console.log("val===="+JSON.stringify(val.profile.patient.healthIdNumber));	
		if(mlastRow>=0){
			var cell0 		= 	row.insertCell(0);
			var el0 		= 	document.createTextNode(val.profile.patient.healthId);
			cell0.name 		= 	'healthId' + iteration;
			cell0.id 			= 	'healthId' + iteration;
			
			cell0.appendChild(el0); 
			//var healthIdNumber='';
			//alert(val.profile.patient.identifiers.length);
			// if(val.profile.patient.identifiers.length==1){
				//healthIdNumber = ''
			//}else{
				//healthIdNumber = val.profile.patient.identifiers[2].value;
				//healthIdNumber = val.profile.patient.healthIdNumber;
			//}
			//var healthIdNumber = val.auth.patient.identifiers[1].value;
			//alert("==="+healthIdNumber);
			var cell1 		=	row.insertCell(1);
			var el1 		= 	document.createTextNode(val.profile.patient.healthIdNumber);
			cell1.name 		= 	'healthIdNumber' + iteration;
			cell1.id 			= 	'healthIdNumber' + iteration;
			cell1.appendChild(el1);	
			
			var cell5 		= 	row.insertCell(2);
			var el5 		= 	document.createTextNode(val.profile.patient.name);
			cell5.name 		= 	'patientName' + iteration;
			cell5.id 			= 	'patientName' + iteration;
			
			cell5.appendChild(el5);
			
			var cell6 		=	row.insertCell(3);
			var el6 		= 	document.createTextNode(val.profile.patient.gender);
			cell6.name 		= 	'patientGender' + iteration;
			cell6.id 			= 	'patientGender' + iteration;
			
			cell6.appendChild(el6);	
			var addRess = '';
			//alert(val.profile.patient.address);
			if(val.profile.patient.address ==undefined){
				addRess = '';
			}else{
			addRess = val.profile.patient.address.district+',' + val.profile.patient.address.state;	
			}
			var cell7 		=	row.insertCell(4);
			var el7 		= 	document.createTextNode(addRess);
			//el7.type 		= 	'text';
			cell7.name 		= 	'patientAdrress' + iteration;
			cell7.id 			= 	'patientAdrress' + iteration;				
			cell7.appendChild(el7);	

			var cell8 		=	row.insertCell(5);
			var el8 		= 	document.createTextNode(val.profile.patient.dayOfBirth+'-' + val.profile.patient.monthOfBirth+'-' + val.profile.patient.yearOfBirth);
			//el8.type 		= 	'text';
			cell8.name 		= 	'patientDOB' + iteration;
			cell8.id 			= 	'patientDOB' + iteration;	
var dobSet = document.createElement('input');				
dobSet.type = 'hidden';				
dobSet.value = val.profile.patient.yearOfBirth+'-'+ val.profile.patient.monthOfBirth+'-'+val.profile.patient.dayOfBirth;	
dobSet.id="dobSet"+ iteration;		
var mobSet = document.createElement('input');				
mobSet.type = 'hidden';				
mobSet.value = val.profile.patient.identifiers[0].value;	
mobSet.id="mobSet"+ iteration;		

//healthIdNumber = val.auth.patient.identifiers[1].value;
			cell8.appendChild(el8);	
			cell8.appendChild(dobSet);	
			cell8.appendChild(mobSet);	
			
			var cell9 		=	row.insertCell(6);
			var el9 		= 	document.createElement('input');
			el9.type 		= 	'button';
			el9.value 		= 	'Verify';
			el9.name 		= 	iteration;
			el9.onclick = function(){patentVerifyBtn((this.name))};
			el9.id 			= 	'verifyBtn' + iteration;	
			
			cell9.appendChild(el9);	
			
			}	
}

//new patient list end here 

//NewPatient verify button start here
function patentVerifyBtn(rowId){
alert("rowId===="+rowId);
var healthId = document.getElementById('healthId'+rowId).innerHTML;
var dobSet = document.getElementById('dobSet'+rowId).value;
var patientName = document.getElementById('patientName'+rowId).innerHTML;
var mobSet = document.getElementById('mobSet'+rowId).value;
var patientGender = document.getElementById('patientGender'+rowId).innerHTML;
//const splitId = healthId.split("@");
//document.getElementById('abhaId').value =splitId[0];
//alert("=healthId=="+healthId+"=patientName=="+patientName+"=dobSet== "+dobSet+"=mobSet== "+mobSet+"=patientGender=="+patientGender);
//alert("=mobSet=="+mobSet+"=patientGender=="+patientGender);

$.ajax({
							url: serverLink+"v0.5/users/auth/fetch-modes",
							type: 'post',
							data: '{"id": "'+healthId+'"}',      
							headers: { "X-CM-ID": "sbx"},
							contentType:"application/json; charset=utf-8",	
							success: function (data){
								//alert(JSON.stringify(data));
								//verifyBtnDemo(healthId,dobSet,patientName,mobSet,patientGender);
								},
					error: function (data){
						console.log("submit verification Failed "+JSON.stringify(data)+", please try again.");        
					}

					});
					
					$.ajax({
											url: serverLink+"v0.5/users/auth/init",
											type: 'post',
											data: '{"healthId": "'+healthId+'", "authMode": "DEMOGRAPHICS"}',      
											headers: { "X-CM-ID": "sbx"},								
											contentType:"application/json; charset=utf-8",	
											success: function (data1){	
												//alert(JSON.stringify(data1));
													},
									error: function (data1){
										console.log("submit verification Failed "+JSON.stringify(data1)+", please try again.");        
									}

									});
									
												$.ajax({
												url: serverLink+"v0.5/users/auth/confirm",
												type: 'post',
												data: '{"healthId": "'+healthId+'","credential": { "authCode": "","demographic":{"name": "'+patientName+'", "gender": "'+patientGender+'","dateOfBirth": "'+dobSet+'", "identifier": {"type": "MOBILE","value": "'+mobSet+'"}        }    } }', 
												headers: { "X-CM-ID": "sbx"},
												contentType:"application/json; charset=utf-8",	
												success: function (data2){ 
												//document.getElementById("abhaAddreSSAddInput").value = healthId;
									//alert(healthId);
									
									patListFunBtnData(healthId);
												
												},
												error: function (data2){
													console.log("submit verification Failed "+JSON.stringify(data2)+", please try again.");        
												}

												});



//alert(healthId+"====="+document.getElementById('abhaAddressVerify').value);
/* var authModeDemo = "DEMOGRAPHICS"
$.ajax({
			
				url: serverLink+"v0.5/users/auth/init",
					type: 'post',
					//data: '{"healthId": "'+abhaAddress+'"}',
					data: '{"healthId": "'+healthId+'", "authMode": "'+authModeDemo+'"}', 
					headers: { "X-CM-ID": "sbx"},
					contentType:"application/json; charset=utf-8",	
					success: function (data){       
						//	$("#DemographyDetails").css("display", "block");
						//	$("#newPatientList").css("display", "none");
					},
					error: function (data){
						console.log("submit verification Failed "+JSON.stringify(data)+", please try again.");        
					}


			});  */


}
//NewPatient verify button end here


//Creation extraapis start here 
function createHealthIdWithPreVerified(){
console.log("==createHealthIdWithPreVerified=="+$.cookie("txnId"));
$.ajax({
							url: serverLink+"v1/registration/aadhaar/createHealthIdWithPreVerified",
							type: 'post',
							data: '{"txnId": "'+$.cookie("txnId")+'"}',       
							contentType:"application/json; charset=utf-8",	
							success: function (data){
								const jsonConvert = JSON.parse(data);
								//console.log("replace123======="+typeof (jsonConvert));
								
								//console.log("Aadhar 123transient id === "+JSON.stringify(jsonConvert.body.token));	
							
							var tokenGet = jsonConvert.token;
							$.cookie("qrCode", tokenGet);
							console.log("QRcode === "+tokenGet);
								$.ajax({
								url: serverLink+"v1/phr/profile/link/profileDetails",
								type: 'post',
								data: '{"authToken": "'+tokenGet+'"}',   
								headers: { "X-CM-ID": "sbx"},								
								contentType:"application/json; charset=utf-8",	
								success: function (data1){       
								const txtId = JSON.parse(data1);
								//console.log("replace123======="+typeof (jsonConvert));
								
								console.log("Aadhar 123transient id === "+JSON.stringify(txtId.transactionId));
								
								//transactionIdconsole.log("Aadhar transient id === "+JSON.stringify(data1));
								$.cookie("transactionId", txtId.transactionId);
								var transactionIdGet = txtId.transactionId;
								console.log("Aadhar transient id === "+transactionIdGet);
										$.ajax({
										url: serverLink+"v1/phr/registration/phr/suggestion",
										type: 'post',
										data: '{"transactionId": "'+transactionIdGet+'"}',   
										headers: { "X-CM-ID": "sbx"},								
										contentType:"application/json; charset=utf-8",	
										success: function (data2){       
										console.log("Aadhar transient id === "+JSON.stringify(data2));
										},
										error: function (data2){
											console.log("txnId Creation Failed"+JSON.stringify(data2)+", please try again.");        
										}

									});
								
								
								
								},
								error: function (data1){
									console.log("txnId Creation Failed"+JSON.stringify(data1)+", please try again.");        
								}

							});
							
							
							
							
							},
							error: function (data){
								console.log("txnId Creation Failed"+JSON.stringify(data)+", please try again.");        
							}

						});
}
//Creation extraapis end here 

//verfybutton demography calling start here
/* function verifyBtnDemo(healthId,dobSet,patientName,mobSet,patientGender){
	
								$.ajax({
											url: serverLink+"v0.5/users/auth/init",
											type: 'post',
											data: '{"healthId": "'+healthId+'", "authMode": "DEMOGRAPHICS"}',      
											headers: { "X-CM-ID": "sbx"},								
											contentType:"application/json; charset=utf-8",	
											success: function (data1){	
												//alert(JSON.stringify(data1));
													},
									error: function (data1){
										console.log("submit verification Failed "+JSON.stringify(data1)+", please try again.");        
									}

									});
												$.ajax({
												url: serverLink+"v0.5/users/auth/confirm",
												type: 'post',
												data: '{"healthId": "'+healthId+'","credential": { "authCode": "","demographic":{"name": "'+patientName+'", "gender": "'+patientGender+'","dateOfBirth": "'+dobSet+'", "identifier": {"type": "MOBILE","value": "'+mobSet+'"}        }    } }', 
												headers: { "X-CM-ID": "sbx"},
												contentType:"application/json; charset=utf-8",	
												success: function (data2){ 
												document.getElementById("abhaAddreSSAddInput").value = healthId;
									alert(healthId);
									
									patListFunBtnData(healthId);
												
												},
												error: function (data2){
													console.log("submit verification Failed "+JSON.stringify(data2)+", please try again.");        
												}

												});


								
							
			
					
					
} */
//verfybutton demography calling end here


//Varification flow start here 
function onClickInput(item){
if(item=='phone'){
	phone.style.display = "";
	aadhaar.style.display = "none";
	abha.style.display = "none";
	document.getElementById("phoneVry").value='';
	document.getElementById("aadhaarVry").value='';
	document.getElementById("abhaVry").value='';

}
else if(item=='aadhaar'){
	phone.style.display = "none";
	aadhaar.style.display = "";
	abha.style.display = "none";
	document.getElementById("phoneVry").value='';
	document.getElementById("aadhaarVry").value='';
	document.getElementById("abhaVry").value='';
}
else if(item=='abhaNumber'){
	phone.style.display = "none";
	aadhaar.style.display = "none";
	abha.style.display = "";
	document.getElementById("phoneVry").value='';
	document.getElementById("aadhaarVry").value='';
	document.getElementById("abhaVry").value='';
}else{
	
}

}



// var mobile_otp = document.getElementById("mobile_otp");
// var verification = document.getElementById("verification");
// var aadhaar_otp = document.getElementById("aadhaar_otp");
// var abha_otp = document.getElementById("abha_otp");
// var mobile_profiles = document.getElementById("mobile_profiles");
// var aadhaar_profiles = document.getElementById("aadhaar_profiles");
//input fileds variable declaration
$(document).ready(function () {
var mobile_otp = document.getElementById("mobile_otp");
var verification = document.getElementById("verification");
var aadhaar_otp = document.getElementById("aadhaar_otp");
var abha_otp = document.getElementById("abha_otp");
var mobile_profiles = document.getElementById("mobile_profiles");
var aadhaar_profiles = document.getElementById("aadhaar_profiles");
//$("#accordion h3").click();
});
function mobileOtp() {
	document.getElementById('mobileOtpBtn').disabled=true;
var phoneVry = document.getElementById("phoneVry").value;
if (phoneVry.length !== 10) {
	document.getElementById("phone_msg").textContent = "Please enter valid 10-digit mobile number";
	document.getElementById('mobileOtpBtn').disabled=false;
	//alert("Please Enter Valid 10-digit Mobile Number");
	return;
}
const isAllSame = phoneVry.length > 0 && phoneVry.split('').every(digit => digit === phoneVry[0]);

    if (isAllSame) {
		document.getElementById("phone_msg").textContent = "Mobile number cannot consist of all the same digits.";
		document.getElementById('mobileOtpBtn').disabled=false;
    } else {
        document.getElementById("phone_msg").textContent = ""; // Clear error message
    }

if( phoneVry != null &&phoneVry != '' ){

$.ajax({
				url:serverLink+"v3/mobileLogin/requestOTP",
				type: 'post',
				data: phoneVry,      
				contentType:"text/plain",	
				success: function (data){
					console.log("data login==="+data)
					const mobileIDInvalid = JSON.parse(data);
					console.log("typeOf==="+typeof(mobileIDInvalid));
					document.getElementById('mobileOtpBtn').disabled=true;
					if(mobileIDInvalid.loginId != 'Invalid LoginId'){
						mobile_otp.style.display = "block"
						verification.style.display = "none"; 
						const mobileNum = JSON.parse(data);
						//console.log("typeOf==="+typeof(mobileNum))
						console.log("mobileNum data==123==="+ JSON.stringify(mobileNum));
						//alert("==="+JSON.stringify(mobileNum));
						//alert("==="+mobileNum.accounts.length);
						
						
						
						$.cookie("mobTxnId", mobileNum.txnId);
						document.getElementById("mobileOtpMsg").innerHTML= mobileNum.message;
						/* if(mobileNum.accounts.length){
							var length =mobileNum.accounts.length;
							$.each(mobileNum.accounts, function(i,data){
							alert("===="+JSON.stringify(data));
							});
							
							} */
					}
					else{
						alert("Please enter valid mobile number")
						document.getElementById('phoneVry').value = ""; 
						document.getElementById('mobileOtpBtn').disabled=false;
					}
				},
				error: function (data){
					alert("Please enter valid mobile number");
					document.getElementById('mobileOtpBtn').disabled=false;
					document.getElementById('phoneVry').value = ""; 
					console.log("txnId Creation Failed=="+JSON.stringify(data)+", please try again.");        
				}

			});


 
}else{
 mobile_otp.style.display = "none"
verification.style.display = "block"; 
alert("please enter ABHA linked mobile number");	 
}

}
function myAadhaarOtp() {
	document.getElementById('myAadhaarOtpBtn').disabled=true;
var aadhaarVry = document.getElementById("aadhaarVry").value;
if (aadhaarVry.length !== 12) {
	document.getElementById("aadhaar_msg").textContent = "Please enter valid 12-digit aadhaar number";
	//alert("Please Enter Valid 12-digit Aadhaar Number");
	document.getElementById('myAadhaarOtpBtn').disabled=false;
	return;
}

if( aadhaarVry != null &&aadhaarVry != '' ){
$.ajax({
				url:serverLink+"v3/abhaLogin/aadhaar/requestOTP",
				type: 'post',
				data: aadhaarVry,      
				contentType:"text/plain",	
				success: function (data){
					
					console.log("data login==="+data)
					const aadhaarIDInvalid = JSON.parse(data);
					console.log("typeOf==="+typeof(aadhaarIDInvalid))
					
					if(aadhaarIDInvalid.loginId != 'Invalid LoginId' ){
						const adharNum = JSON.parse(data);
						console.log("typeOf==="+typeof(adharNum))
						console.log("adharNum ==123==="+ JSON.stringify(adharNum));
						$.cookie("mobTxnId", adharNum.txnId);
						
						//if(adharNum.error.message !="Aadhaar details not found." || adharNum.error.message != undefined  ){
						
						//adharNum ==123==={"error":{"code":"ABDM-1116","message":"Aadhaar details not found."}}
						aadhaar_otp.style.display = "block"
						verification.style.display = "none";
						document.getElementById("aadhaarOtpMsg").innerHTML= adharNum.message;
						//}else{
						//alert("Please enter valid aadhaar number");
						//document.getElementById("aadhaarVry").value='';	
						//}
					}
					else{
						alert("Please enter valid aadhaar number");
						document.getElementById('myAadhaarOtpBtn').disabled=false;
						document.getElementById("aadhaarVry").value='';
						
					}
					
				},
				error: function (data){
					if (data.responseJSON && data.responseJSON.error.code === "900902") {
						alert("Missing Credentials");
						document.getElementById('myAadhaarOtpBtn').disabled=false;
					} 
					// if (data.responseJSON && data.responseJSON.error.code === "ABDM-1116") {
					// 	alert("Aadhaar details not found.");
					// } 
					else {
						console.log("txnId Creation Failed === " + JSON.stringify(data) + ", please try again.");
						alert("An unexpected error occurred. Please try again.");
						document.getElementById('myAadhaarOtpBtn').disabled=false;
					}
					//console.log("txnId Creation Failed=="+JSON.stringify(data)+", please try again.");        
				}

			});
}else{
aadhaar_otp.style.display = "none"
verification.style.display = "block"; 
alert("please enter aadhaar number");	
document.getElementById('myAadhaarOtpBtn').disabled=false;
 
}


}

function addHypen(val){
val.value = val.value.replace(/\D/g, '');
val.value = val.value.slice(0,2)+"-"+val.value.slice(2,6)+"-"+val.value.slice(6,10)+"-"+val.value.slice(10,16);

}
function numberValidation(val){
var phone = document.getElementById("abhaVry").value;
phone = phone.replace(/[^0-9\-]/g, '');
document.getElementById("abhaVry").value=phone;

}

function abhaOtp() {
	document.getElementById('abhaOtpBtn').disabled=true;
var abhaVry = document.getElementById("abhaVry").value;
if (abhaVry.length != 17) {
	document.getElementById("abha_msg").textContent = "Please enter valid ABHA number";
	document.getElementById('abhaOtpBtn').disabled=false;
	//alert("Please Enter Valid  ABHA Number");
	return;
	
}
if(abhaVry != null && abhaVry != ''){
	
	 $.ajax({
				url:serverLink+"v3/abhaLogin/abdm/requestOTP",
				type: 'post',
				data: abhaVry,      
				contentType:"text/plain",	
				success: function (data){
				abha_otp.style.display = "block";
				verification.style.display = "none";
					const abhaNum = JSON.parse(data);
					console.log("typeOf==="+typeof(abhaNum))
					console.log("abhaNum ==123==="+ JSON.stringify(abhaNum));
					$.cookie("abhaNum", abhaNum.txnId);
					document.getElementById("abhaOtpMsg").innerHTML= abhaNum.message;
				document.getElementById('abhaOtpBtn').disabled=true;
				
				},
				error: function (data){
					alert("Please enter valid ABHA number");
					document.getElementById('abhaOtpBtn').disabled=false;
					document.getElementById("abhaVry").value='';
					console.log("txnId Creation Failed=="+JSON.stringify(data)+", please try again.");        
				}
				});
	
	
}else{
	abha_otp.style.display = "none";
	verification.style.display = "block";
	alert("Enter ABHA number");
	document.getElementById('abhaOtpBtn').disabled=false;
}

}

function abhaProfile(){
	document.getElementById('abhaProfileBtn').disabled=true;
var ABHAotp = document.getElementById("ABHAotp").value;
if (!ABHAotp) {
	alert("Please enter ABHA OTP");
	document.getElementById('abhaProfileBtn').disabled=false;
	return;
}
if (ABHAotp.length !== 6) {
	document.getElementById("abhaOtp_msg").textContent = "Please enter valid 6 digit ABHA OTP";
	document.getElementById('abhaProfileBtn').disabled=false;
	//alert("Please Enter Valid 14-digit Mobile Number");
	return;
}
if(ABHAotp != null && ABHAotp != ''){
	$.ajax({
				url: serverLink+"v3/abhaLogin/abdm/verify",
				type: 'POST',
				data: '{"txnId": "'+$.cookie("abhaNum")+'","otpValue": "'+ABHAotp+'"}',

				contentType:"application/json; charset=utf-8",
				success: function (data){
					//aadhaar_profiles.style.display = "block"
					//aadhaar_otp.style.display = "none"; 
					const ABHAAccount = JSON.parse(data);
					console.log("typeOf==="+typeof(ABHAAccount))
					//console.log("after token proToken ==="+  data);
					console.log("aadhaarAccount ==="+ JSON.stringify(ABHAAccount));

					if(ABHAAccount.authResult =="failed"){
						alert("Entered OTP is either expired or incorrect");
						document.getElementById('abhaProfileBtn').disabled=false;
						document.getElementById("ABHAotp").value='';	
						return false;
					}

					$.cookie("vieProXtoken", ABHAAccount.token);
					
					viewprofile();
					verification.style.display = "block";
					abha_otp.style.display = "none";
										
					
					
				},
				error: function (data){
					console.log("PNG Failed, please try again.");       
document.getElementById('abhaProfileBtn').disabled=false;					
				}

			});
}else{
	alert("Please enter OTP");
	document.getElementById('abhaProfileBtn').disabled=false;
}
}


function getAccounts() {
document.getElementById('SubmitMobileOTP').disabled=true;
var mobileOtpVry = document.getElementById("mobileOtpVry").value;

if (!mobileOtpVry) {
	alert("Please enter mobile OTP");
	document.getElementById('SubmitMobileOTP').disabled=false;
	return;
}
if (mobileOtpVry.length !== 6) {
	document.getElementById("mobileOtp_msg").textContent = "Please enter valid 6 digit OTP";
	document.getElementById('SubmitMobileOTP').disabled=false;
	//alert("Please Enter Valid 14-digit Mobile Number");
	return;
}

 $.ajax({
				url:serverLink+"v3/mobileLogin/verify",
				type: 'post',
					data: '{"txnId":"'+$.cookie("mobTxnId")+'","otpValue": "'+mobileOtpVry+'","mobile": "'+aadharRegisterNum+'"}',       
					contentType:"application/json; charset=utf-8",	
					success: function (data){ 
						console.log("checkData======="+data);
					 
					document.getElementById('SubmitMobileOTP').disabled=true;
					const mobileTotalData = JSON.parse(data);
					//console.log("typeOf==="+typeof(mobileTotalData))
					//console.log("mobileTotalData data==123==="+ JSON.stringify(mobileTotalData));

					if(mobileTotalData.authResult !="failed"){
						mobile_profiles.style.display = "block";
						mobile_otp.style.display = "none";
					}else{
						alert("Entered OTP is either expired or incorrect");
						document.getElementById('SubmitMobileOTP').disabled=false;
						document.getElementById("mobileOtpVry").value= "";
						return false;
					}

					

					$.cookie("T_Token", mobileTotalData.token);
					console.log("T_TOKEN data==123==="+ $.cookie("T_Token"));
					if(mobileTotalData.accounts.length){
						var length =mobileTotalData.accounts.length;
						$.each(mobileTotalData.accounts, function(i,data){
							
							var imageSet = "data:image/png;base64,"+data.profilePhoto;
						$('#accountsAppend').append('<div class="user_profiles" id="'+i+'" onclick="chooseProfile('+i+');" ><img src="'+imageSet+'" class="profile_img" id="profileImg'+i+'"><div class="profile_name"><p id="profileName'+i+'">'+data.name+'</p> <p class="account_number" id="accountNumber'+i+'">'+data.ABHANumber+'</p></div></div>');
							
						});
						
						}
					
					
					
				
				},
				error: function (data){
					console.log("txnId Creation Failed=="+JSON.stringify(data)+", please try again."); 
					alert("Entered OTP is either expired or incorrect");
					document.getElementById('SubmitMobileOTP').disabled=false;					
					document.getElementById("mobileOtpVry").value= "";					
				}

			});



}

function getProfiles() {
	document.getElementById('submitAadhaarOTP').disabled=true;
var AadhaarotpSet = document.getElementById("Aadhaarotp").value;
if (!AadhaarotpSet) {
	alert("Please enter aadhaar OTP");
	document.getElementById('submitAadhaarOTP').disabled=false;
	return;
}
if (AadhaarotpSet.length !== 6) {
	document.getElementById("aadhaarOtp_msg").textContent = "Please enter valid 6 digit aadhaar OTP";
	document.getElementById('submitAadhaarOTP').disabled=false;
	//alert("Please Enter Valid 14-digit Mobile Number");
	return;
}

if( AadhaarotpSet != null &&AadhaarotpSet != '' ){
$.ajax({
				url: serverLink+"v3/abhaLogin/aadhaar/verify",
				type: 'POST',
				data: '{"txnId": "'+$.cookie("mobTxnId")+'","otpValue": "'+AadhaarotpSet+'"}',
				contentType:"application/json; charset=utf-8",
				success: function (data){
					
					const aadhaarAccount = JSON.parse(data);

					if(aadhaarAccount.authResult !="failed"){
						aadhaar_profiles.style.display = "block"
						aadhaar_otp.style.display = "none"; 
					}else{
						alert("Entered OTP is either expired or incorrect");
						document.getElementById('submitAadhaarOTP').disabled=false;
						document.getElementById("Aadhaarotp").value='';	
						return false;
					}


					console.log("typeOf==="+typeof(aadhaarAccount))
					//console.log("after token proToken ==="+  data);
					console.log("aadhaarAccount ==="+ JSON.stringify(aadhaarAccount));
				$.cookie("vieProXtoken", aadhaarAccount.token);
					//console.log("==tokenafter t===="+$.cookie("vieProXtoken"));
					viewprofile();

mobile_profiles.style.display = "none"; 						
aadhaar_profiles.style.display = "none"; 
verification.style.display = "block";						
				
				},
				error: function (data){
					console.log("PNG Failed, please try again.");
document.getElementById('submitAadhaarOTP').disabled=false;					
				}

			});
}else{
 aadhaar_profiles.style.display = "none"
aadhaar_otp.style.display = "block"; 
alert("please enter aadhaar OTP");
document.getElementById('submitAadhaarOTP').disabled=false;
}
	

}

function chooseProfile(id){
// alert(id);

 var abhaNumber = document.getElementById("accountNumber"+id).innerHTML;
 var txtId = $.cookie("mobTxnId");
 console.log("trans id===="+$.cookie("mobTxnId"));
 //console.log("t tokent id===="+$.cookie("T_Token"));
 
// debugger;
	 $.ajax({
				url: serverLink+"v3/mobileLogin/verifyUser",
				type: 'POST',
				data: '{"ABHANumber":"'+abhaNumber+'","txnId":"'+txtId+'"}',
				headers: {"T-Token": "Bearer "+$.cookie("T_Token")},
				contentType:"application/json; charset=utf-8",
				success: function (data){
					const proToken = JSON.parse(data);
					console.log("typeOf==="+typeof(proToken))
					//console.log("after token proToken ==="+  data);
					console.log("after token proToken ==="+ JSON.stringify(data));
				 /*  
					console.log("typeOf==="+typeof(proToken))
					console.log("after token proToken ==="+ JSON.stringify(proToken));*/
					$.cookie("vieProXtoken", proToken.token);
					console.log("==tokenafter t===="+$.cookie("vieProXtoken"));
					viewprofile();
verification.style.display = "block"; 
					mobile_profiles.style.display = "none";
										
					
				},
				error: function (data){
					console.log("PNG Failed, please try again.");        
				}

			});
 
 
 
 
 
 
}

//Varification flow end here 

//abha address verification flow starts here

function abhaAddressVry() {
var abhaAddress = document.getElementById("abhaAddressC").value;
if (!abhaAddress) {
	alert("Please enter ABHA address");
	return;
}
var abhaVryAddress = document.getElementById("abhaVryAddress"); 
var abhaVerification = document.getElementById("abha_verification");

if (abhaVryAddress.style.display === "none") {
	abhaVryAddress.style.display = "block";
	abhaVerification.style.display = "none";
} else {
	abhaVryAddress.style.display = "none";
	abhaVerification.style.display = "block";
	alert("please enter ABHA address");
}
}

function onClickAbhaVry(item){
var abhaAddress = document.getElementById("abhaAddressC").value;

if(item=='aadhaar_otp'){
	document.getElementById("aadhaarNum_otp").value='';
	$.ajax({
		url: serverLink+"v2/abhaAddress/aadhaar/auth/init",
		type: 'post',
		data: abhaAddress+'@sbx',      
		contentType:"text/plain",
		success: function (data){
			aadhaarVry_otp.style.display = "";
			abhaVry_otp.style.display = "none";

			const AbhaAddress = JSON.parse(data);
			//console.log("typeOf==="+typeof(AbhaAddress))
			console.log("txnID ==="+ JSON.stringify(AbhaAddress));
			if(AbhaAddress.code == 'HIS-422'){
				alert("Either invalid Abha address / try after some time");
				document.getElementById('abha_verification').style.display='block';
				document.getElementById('abhaVryAddress').style.display='none';
				document.getElementById('aadhaarVry_otp').style.display='none';
				document.getElementById('abhaVry_otp').style.display='none';
				document.getElementById('abhaAddressC').value='';
				return false;
			}else{
			$.cookie("txnId", AbhaAddress.txnId);
			}
			//console.log("==tokenafter t===="+$.cookie("vieProXtoken"));
			//console.log("==tokenafter t===="+$.cookie("txtId"));
			//viewprofile();	
			
	
			
		},
		error: function (data){
			console.log("PNG Failed, please try again.");        
		}

	});
}
else if(item=='abhaNumber_otp'){
	document.getElementById("abhaNum_otp").value='';
	$.ajax({
		url: serverLink+"v2/abhaAddress/abdm/auth/init",
		type: 'post',
		data: abhaAddress+'@sbx',      
		contentType:"text/plain",
		success: function (data){
			aadhaarVry_otp.style.display = "none";
			abhaVry_otp.style.display = "";

			const AbhaAddress = JSON.parse(data);
			//console.log("typeOf==="+typeof(AbhaAddress))
			console.log("txnID ==="+ JSON.stringify(AbhaAddress));
			if(AbhaAddress.code == 'HIS-422'){
				alert("Either invalid Abha address / try after some time");
				document.getElementById('abha_verification').style.display='block';
				document.getElementById('abhaVryAddress').style.display='none';
				document.getElementById('aadhaarVry_otp').style.display='none';
				document.getElementById('abhaVry_otp').style.display='none';
				document.getElementById('abhaAddressC').value='';
				return false;
			}else{	
			$.cookie("txnId", AbhaAddress.txnId);
			}
			//console.log("==tokenafter t===="+$.cookie("vieProXtoken"));
			//console.log("==tokenafter t===="+$.cookie("txtId"));
			//viewprofile();					
			
		},
		error: function (data){
			console.log("PNG Failed, please try again.");        
		}

	});
	
}else{
	
}

}

function myAadhaarProfile(){
	
	document.getElementById("addharOtpViewP").disabled = true;
var aadhaarNum_otp = document.getElementById("aadhaarNum_otp").value;
if (!aadhaarNum_otp) {
	alert("Please enter aadhaar OTP");
	document.getElementById("addharOtpViewP").disabled = false;
	return;
}
if (aadhaarNum_otp.length !== 6) {
	document.getElementById("aadhaarVryOtp_msg").textContent = "Please enter valid 6 digit aadhaar OTP";
	document.getElementById("addharOtpViewP").disabled = false;
	return;
}
$.ajax({

	url: serverLink+"v2/abhaAddress/aadhaar/auth/confirmWithAadhaarOtp",
	type: 'POST',
	data: '{"otp":"'+aadhaarNum_otp+'","txnId":"'+$.cookie("txnId")+'"}',
	contentType:"application/json; charset=utf-8",
	success: function (data){
		const ABHAproToken = JSON.parse(data);
		//console.log("typeOf==="+typeof(ABHAproToken))
		//console.log("after token proToken ==="+  data);
		console.log("after token proToken ==="+ JSON.stringify(ABHAproToken));
	 /*  
		console.log("typeOf==="+typeof(proToken))
		console.log("after token proToken ==="+ JSON.stringify(proToken));*/
		
		if(ABHAproToken.authResult =="failed"){
			alert("Entered OTP is either expired or incorrect");
			document.getElementById("aadhaarNum_otp").value='';	
			document.getElementById("addharOtpViewP").disabled = false;
			return false;
		}
		if(ABHAproToken.code =="HIS-422"){
			alert("Entered OTP is either expired or incorrect");
			document.getElementById("addharOtpViewP").disabled = false;
			document.getElementById("aadhaarNum_otp").value='';	
			return false;
		}
		
		$.cookie("vieProXtokenPdf", ABHAproToken.token);
		//console.log("==Token ===="+$.cookie("vieProXtokenPdf"));
		viewprofileV2();
	},
	error: function (data){
		console.log("PNG Failed, please try again."); 
document.getElementById("addharOtpViewP").disabled = false;		
	}

});


}
function myAbhaProfile(){
document.getElementById('abhaOtpViewP').disabled=true;
var abhaNum_otp = document.getElementById("abhaNum_otp").value;
if (!abhaNum_otp) {
	alert("Please enter ABHA OTP");
	document.getElementById('abhaOtpViewP').disabled=false;
	return;
}
if (abhaNum_otp.length !== 6) {
	document.getElementById("abhaVryOtp_msg").textContent = "Please enter valid 6 digit ABHA OTP";
	document.getElementById('abhaOtpViewP').disabled=false;
	return;
}

$.ajax({

	url: serverLink+"v2/abhaAddress/abdm/auth/confirmWithMobileOTP",
	type: 'POST',
	data: '{"otp":"'+abhaNum_otp+'","txnId":"'+$.cookie("txnId")+'"}',
	contentType:"application/json; charset=utf-8",
	success: function (data){
		const ABHAproToken = JSON.parse(data);
		console.log("typeOf==="+typeof(ABHAproToken))

		if(ABHAproToken.authResult =="failed"){
			alert("Entered OTP is either expired or incorrect");
			document.getElementById('abhaOtpViewP').disabled=false;
				document.getElementById("abhaNum_otp").value='';	
			return false;
		}
		console.log(ABHAproToken.message)
		if(ABHAproToken.message =="Unauthorized"){
			alert("Entered OTP is either expired or incorrect");
			document.getElementById('abhaOtpViewP').disabled=false;
			document.getElementById("abhaNum_otp").value='';
			return false;
		}
		if(ABHAproToken.code =="HIS-422"){
			alert("Entered OTP is either expired or incorrect");
			document.getElementById('abhaOtpViewP').disabled=false;
			document.getElementById("abhaNum_otp").value='';
			return false;
		}
		$.cookie("vieProXtokenPdf", ABHAproToken.token);
		console.log("==Token===="+$.cookie("vieProXtokenPdf"));
		viewprofileV2();
	},
	error: function (data){
		console.log("PNG Failed, please try again.");     
document.getElementById('abhaOtpViewP').disabled=false;		
	}

});

}
function resendOTPAadhaar(){
$.ajax({
		url: serverLink+"v2/abhaAddress/resentAuthOTP",
		type: 'post',
		data: $.cookie("txnId"),      
		contentType:"text/plain",
		success: function (data){
			//aadhaarVry_otp.style.display = "none";
			//abhaVry_otp.style.display = "";
			console.log("typeOf==="+data);
			//const AbhaAddress = JSON.parse(data);
			//console.log("typeOf==="+typeof(AbhaAddress))
			//console.log("txnID ==="+ JSON.stringify(AbhaAddress));
			//$.cookie("txnId", AbhaAddress.txnId);
			//console.log("==tokenafter t===="+$.cookie("vieProXtoken"));
			//console.log("==tokenafter t===="+$.cookie("txtId"));
			//viewprofile();					
			
		},
		error: function (data){
			console.log("PNG Failed, please try again.");        
		}

	});
}

function resendOTPABHA(){
$.ajax({
		url: serverLink+"v2/abhaAddress/resentAuthOTP",
		type: 'post',
		data: $.cookie("txnId"),      
		contentType:"text/plain",
		success: function (data){
			//aadhaarVry_otp.style.display = "none";
			//abhaVry_otp.style.display = "";
console.log("typeOf==="+data);
			//const AbhaAddress = JSON.parse(data);
			//console.log("typeOf==="+typeof(AbhaAddress))
			//console.log("txnID ==="+ JSON.stringify(AbhaAddress));
			//$.cookie("txnId", AbhaAddress.txnId);
			//console.log("==tokenafter t===="+$.cookie("vieProXtoken"));
			//console.log("==tokenafter t===="+$.cookie("txtId"));
			//viewprofile();					
			
		},
		error: function (data){
			console.log("PNG Failed, please try again.");        
		}

	});
}

//V2 profile card end here
function viewprofileV2(){
//debugger;
//console.log("pdf Token ==="+$.cookie("vieProXtokenPdf"));
 document.getElementById("resendAbhaOTP").style.pointerEvents = "none";
 document.getElementById("resendAadhaarOTP").style.pointerEvents = "none";

$.ajax({
				url: serverLink+"v2/abhaAddress/account/profile",
				type: 'get',
				headers: { "X-Token": "Bearer "+$.cookie("vieProXtokenPdf")},
						 
				contentType:"application/json; charset=utf-8",	
				success: function (data){ 	
				const profilebody = JSON.parse(data);
					//console.log("profileData ==="+typeof(profilebody));
									
					console.log("Total profile Data ==="+JSON.stringify(profilebody));
					
					console.log("Total profile 123 ==="+JSON.stringify(profilebody.healthIdNumber));
				 document.getElementById('abhaAddress1').value = profilebody.healthIdNumber;
					if(profilebody.healthIdNumber != 'null'){
						document.getElementById('abhaAddress1').readOnly = true;
					}
					 
					document.getElementById('abhaId').value = profilebody.healthId;
					if(profilebody.healthId != 'null'){
						document.getElementById('abhaId').readOnly = true;
					}
					document.getElementById("firstName").readOnly = true;
					document.getElementById('firstName').value = profilebody.firstName;
					document.getElementById("middleName").readOnly = true;
					document.getElementById('middleName').value = profilebody.middleName;
					document.getElementById("lastName").readOnly = true;
					document.getElementById('lastName').value = profilebody.lastName;
					if( profilebody.gender == "F"){
						 $("#gender option[value='1002']").attr("selected",true);
						 //  $('#gender').css('pointer-events','none');
							  document.getElementById("gender").style.pointerEvents = "none";
							  document.getElementById("title").style.pointerEvents = "none";
							  $("#title option[value='1004']").attr("selected",true);
						}else if(profilebody.gender == "M"){
							  $("#gender option[value='1001']").attr("selected",true);
							  document.getElementById("gender").style.pointerEvents = "none";
							  document.getElementById("title").style.pointerEvents = "none";
							   $("#title option[value='1001']").attr("selected",true);
						}else{
							
						}
						if(profilebody.email != undefined && profilebody.email != 'null' ){
					document.getElementById('email').value = profilebody.email;
						}else{
							document.getElementById('email').value = ''
						}
					document.getElementById('mobile').value = profilebody.mobile;
					document.getElementById('corrPincode').value = profilebody.pincode;
					document.getElementById('dateOfBirth').readOnly = true;
					var dateOfDay = profilebody.dayOfBirth;
					var dateOfMonth = profilebody.monthOfBirth;
					if(dateOfDay.length ==2){
						dateOfDay = profilebody.dayOfBirth;
					}else{
						dateOfDay = 0+profilebody.dayOfBirth;
					}
					if(dateOfMonth.length ==2){
						dateOfMonth = profilebody.monthOfBirth;
					}else{
						dateOfMonth = 0+profilebody.monthOfBirth;
					}

					//alert(abcde.length);

					document.getElementById('dateOfBirth').value = dateOfDay +"/"+dateOfMonth+"/"+profilebody.yearOfBirth;
					if(document.getElementById('dateOfBirth').value != null){
						
					var formStatus = $('#dateOfBirth').validationEngine('validate');
					
						
					if(!formStatus) {findAgeFromDOB(this.value,'ageYear','ageMonth','ageDays','dateOfBirth','estimatedAge');}
					document.getElementById("dateOfBirth").onblur();
					document.getElementById("dateOfBirth").style.pointerEvents = "none";
					}
					
					
						document.getElementById('ageYear').readOnly = true;
						document.getElementById('ageMonth').readOnly = true;
						document.getElementById('ageDays').readOnly = true;
					document.getElementById('imagePath').style.display='block';
					document.getElementById('photoCard').src = "data:image/png;base64,"+profilebody.profilePhoto;
					
					
				var doorNo = profilebody.address;
			var doorno1 = doorNo.split(', ');
					
					//alert(doorno1[0]);
					
					if(doorno1[0] != '' && doorno1[0] != 'null'){
					document.getElementById('corrHsno').value =doorno1[0]; 
					}else{
						document.getElementById('corrHsno').value ='';
					}
					
					document.getElementById("corrPincode").onblur();
					qrCOdeCard();	
					$("#accordion h3").click();						
				
				},
				error: function (data){
					console.log("submit OTP  Failed "+JSON.stringify(data)+", please try again.");  
					document.getElementById("resendAbhaOTP").style.pointerEvents = "unset";
					document.getElementById("resendAadhaarOTP").style.pointerEvents = "unset";
				}
		
				});
}
//view profile end here

//view card start here 
//step 8 PNG end here
function qrCOdeCard(){
//console.log("Authorization===="+ "Bearer " + $.cookie("vieProXtoken"));
		//debugger;		
					$.ajax({
				//url: "https://healthidsbx.abdm.gov.in/api/v1/account/getPNGCard",
				url: serverLink+"v2/abhaAddress/account/getCard",
				type: 'GET',
			//	data: '{"id":"'+userName+'-1338","name":"'+userName+'","type":"HIP","active":true,"alias":["EG"]}',
				headers: { "X-Token": "Bearer " + $.cookie("vieProXtokenPdf") },
				success: function (data){
				  // alert("Outlet Created===="+data);
			console.log("base64 data==="+JSON.stringify(data));
			
					document.getElementById('abdmPdfCard').data = "data:application/pdf;base64,"+data;
					$("#popABDMPdfCard").css("display", "block");
					
					
			//	alert(	document.getElementById('abdmCard').src);
						//document.getElementById('abhaCardData').value = data.mobile;
//alert(JSON.stringify(data))
				},
				error: function (data){
					console.log("PNG Failed, please try again.");        
				}

			});
			
			 
	};

//vew card end here


//		V2 profile card end here
