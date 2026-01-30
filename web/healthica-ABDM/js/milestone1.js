const ATRATE = 'sbx';
const OTP_TIME = 60;
const MAX_RESEND = 3;

window.timer_lock = false;
var mode = 'mobile';
var mode = 'aadhaar';
var subMode = 'MOBILE_OTP';
var oldAddress = '';
var linkPhone = '';
var txnId = '';
var interval;
var resend_trial = MAX_RESEND;

function updateVerifyMode(mode) {
	$("#init-log-verify").html('');
    window.mode = mode;
	updateOTPScreen(mode, '');
	$("#loginId-verify").val('');
    loginId = $("#loginId-verify").val();

    if (mode == 'mobile') {
        $("#loginId-verify").attr('placeholder', 'Enter Mobile');
        $("#subMode-verify").addClass('hidden');
        $("#loginId-verify").attr('maxlength', 10).attr('maxlength', 10);

    } else if (mode == 'aadhaar') {
        $("#loginId-verify").attr('placeholder', 'Enter Aadhaar Number');
        $("#subMode-verify").addClass('hidden');
        $("#loginId-verify").attr('maxlength', 18).attr('maxlength', 18);

    } else if (mode = 'abha') {
        $("#loginId-verify").attr('placeholder', 'Enter ABHA Number');
        $("#subMode-verify").removeClass('hidden');
        $("#loginId-verify").attr('maxlength', 23).attr('maxlength', 23);
    }

    formatVerifyInput(window.mode, "#loginId-verify");
}

function formatVerifyInput(mode, target) {
    loginId = $(target).val();
	
	if (target == "#loginId-verify")
		$("#init-log-verify").html('');
	else 
		$("#init-log").html('');

    if (mode == 'mobile') {
        loginId = formatMobile(loginId);
    } else if (mode == 'aadhaar') {
        loginId = formatAadhaarNumber(loginId);
    } else if (mode = 'abha') {
        loginId = formatAbhaNumber(loginId);
    }

    $(target).val(loginId);
}

function updateCreateMode(mode) {
    window.create_mode = create_mode;
    if (mode == 'aadhaar') {
        $("#loginId").attr('placeholder', 'Enter Aadhaar Number');
        $("#subMode").addClass('hidden');
        $("#loginId").attr('maxlength', 18).attr('maxlength', 18);
    }
    formatVerifyInput(window.create_mode, "#loginId");
}

function updateOTPScreen(mmode, message, appendHTML="", flow="create") {
    var img = 'ndhm';
    window.subMode = $("#subMode" + (flow == 'verify' ? '-verify' : '')).val();
    if (mmode == 'aadhaar' || (mmode == 'abha' && window.subMode == 'AADHAAR_OTP'))
        img = 'aadhaar';

    $("#verify-icon" + (flow == 'verify' ? '-verify' : '')).attr('src', BASE_URI + '/healthica-ABDM/img/' + img + '.png')
    $("#verify-msg" + (flow == 'verify' ? '-verify' : '')).text(message).append(appendHTML);
}

async function verifyVeirfyOTP() {
    otp = $("#seqCode-verify").val();
    var validate = isValidOTP(otp);
    if (validate != 'OK') {
        $("#verify-log-verify").html('<span class="text-red">' + validate + '</span>');
        return {status: false, message: validate};
    }
    if (mode == 'mobile') {
        return wrapr.mobileVerifyOTP(window.txnId, otp);
    } else if (mode == 'aadhaar') {
        return wrapr.aadhaarVerifyOTP(window.txnId, otp);
    } else if (mode = 'abha') {
        return wrapr.abhaVerifyOTP(window.txnId, otp);
    }
}

async function sendVerifyOTP() {
    var loginId = $("#loginId-verify").val();
    var validate;
	if (resend_trial == 0) return {status: false, message: 'Too many OTPs sent, please try again later'}
    if (mode == 'mobile') {
        validate = isValidMobile(loginId);
        if (validate != 'OK') {
            return {status: false, message: validate};
        }
        return wrapr.mobileVerifyInit(loginId);
    } else if (mode == 'aadhaar') {
        validate = isValidAadhaar(loginId);
        if (validate != 'OK') {
            return {status: false, message: validate};
        }
        loginId = loginId.replace(/\D/g, '');
        return wrapr.aadhaarVerifyInit(loginId);
    } else if (mode = 'abha') {
        validate = isValidABHANumber(loginId);
        if (validate != 'OK') {
			return {status: false, message: validate};
        }
        loginId = loginId.replace(/\s/g, '');
        return wrapr.abhaVerifyInit(loginId, $("#subMode-verify").val());
    }
}

function loadVerifyPage() {
    window.mode = 'mobile';
    window.subMode = 'MOBILE_OTP';
    $("#mode-0-verify")[0].checked = true;
    updateVerifyMode(window.mode);
	$("#resend-button-verify").attr('disabled', true);
	$("#viewCard").attr('disabled', true);
	$("#init-button-verify").html('Verify').attr('disabled', false);
	resend_trial = MAX_RESEND;
	$("#init-log-verify").text('');
	$("#verify-log-verify").text('');

	clear_OTP_timer("#resend-button-verify");
	$(".allowOnlyInt").unbind().on('input', e => { e.currentTarget.value = e.currentTarget.value.replace(/\D/g, "") }); 
	
    $(".auth-mode-verify").unbind().on('input', e => {
        updateVerifyMode(e.currentTarget.parentElement.attributes.mode.value);
    });
	
	$("#back-verify").unbind().on('click', e => {
		showmpage("#verify-init", "verify");
		loadVerifyPage();
	});
	
    $("#loginId-verify").unbind().on('input', e => formatVerifyInput(window.mode, '#loginId-verify'));
    $("#form-init-verify").unbind().on('submit', async (e) => {
        e.preventDefault(); e.stopImmediatePropagation();
		$("#init-log-verify").text('');
		$("#verify-log-verify").text('');
		$("#select-log-verify").text('');
		$("#seqCode-verify").val('');
		 
        $("#init-button-verify").html('Verifying').attr('disabled', true);
        const result = await sendVerifyOTP();
        if (result?.status !== true) {
            $("#init-log-verify").text(result.message ?? 'Unable to send OTP');
	        $("#init-button-verify").html('Verify').attr('disabled', false);
		} else {
            window.txnId = result.txnId;
            updateOTPScreen(window.mode, result.message, "", "verify");
	        start_OTP_timer("#resend-button-verify");
			showmpage("#verify-verify", "verify");
		}
    });

    $("#resend-button-verify").unbind().on('click', async (e) => {
        if (window.timer_lock) return;
        $("#resend-button-verify").html('Resending').attr('disabled', true);
        const result = await sendVerifyOTP();
        if (result?.status !== true) {
	        $("#resend-button-verify").html('Resend').attr('disabled', false);
			$("#verify-log-verify").text(result?.message ?? 'Unable to Resend OTP');
        } else {
			resend_trial -= 1;
            window.txnId = result.txnId;
            start_OTP_timer("#resend-button-verify");
			updateOTPScreen(window.mode, result.message, `<br><span class="text-warning">${resend_trial} attempts left</span>`, "verify");
		}
    });

    $("#form-verify-verify").unbind().on('submit', async (e) => {
        e.preventDefault(); e.stopImmediatePropagation();
        $("#verify-button-verify").html('Verifying').attr('disabled', true);
        const result = await verifyVeirfyOTP();
        $("#verify-button-verify").html('Verify').attr('disabled', false);

        if (result?.status !== true) {
            $("#verify-log-verify").removeClass('text-green').addClass('text-red');
            $("#verify-log-verify").text(result?.message ?? 'Unbale to verify OTP');
        } else {
            if (mode == 'mobile') {
                tenderAccounts(result.accounts);
                showmpage("#verify-select", 'verify');
            } else {
                $("#verify-log-verify").removeClass('text-red').addClass('text-green');
                $("#verify-log-verify").text(result.message);
               // window.location = BASE_URI + "/patient/abha/" + window.txnId;
			   fillProfileForm(window.txnId);
            }
        }
    });

    $("#form-select-verify").unbind().on('submit', async (e) => {
        e.preventDefault(); e.stopImmediatePropagation();
        var select = $(".account-selected");
        $("#select-log-verify").text('');
        if (select.length != 1) {
            $("#select-log-verify").text('Please select a account');
            return;
        }
        const ABHA = $(".account-selected")[0].attributes['ABHA'].value;

        $("#select-button-verify").html('Selecting').attr('disabled', false);
        const result = await wrapr.verifySelectABHAno(window.txnId, ABHA);
        $("#select-button-verify").html('Select').attr('disabled', false);

        if (result?.status !== true) {
            $("#select-log-verify").removeClass('text-green').addClass('text-red');
            $("#select-log-verify").text(result?.message ?? 'Unable to select profile');
        } else {
            $("#select-log-verify").removeClass('text-red').addClass('text-green');
            $("#select-log-verify").text(result.message);
          //  window.location = BASE_URI + "/patient/abha/" + window.txnId;
		  fillProfileForm(window.txnId);

        }
    });
}

function tenderAccounts(accounts) {
    var html = '';
    accounts.forEach(account => {
        if (account.gender == 'M') gender = 'Male';
        else if (account.gender == 'F') gender = 'Female';
        else gender = account.gender;

        html += `<div class="media account" ABHA="` + account.ABHANumber + `">
            <a class="pull-left" href="#">
                <img src="data:image/png;base64, `+ account.profilePhoto + `" class="verify-profile-img">
            </a>
            <div class="media-body">
                <strong>`+ account.name + `</strong>
                <div>` + gender + ' ' + account.dob + `</div>
                <div class="text-green">`+ account.ABHANumber + `</div>
            </div>
        </div>`
    });
    $("#accounts").html(html);
    $(".account").unbind().on('click', e => {
        $(".account").removeClass('account-selected');
        $(e.delegateTarget).addClass('account-selected');
    })
}

async function sendCreateOTP() {
    var loginId = $("#loginId").val();
    var validate = isValidAadhaar(loginId);
    if (validate != 'OK') return { status: false, message: validate };
    if ($("#agreeChk")[0].checked !== true) {
		return { status: false, message: 'Please accept the T&C to Continue' };
    }
    // if (mode == 'aadhaar') {
    loginId = loginId.replace(/\D/g, '');
    return wrapr.aadhaarCreateInit(loginId);
}

async function verifyCreateOTP() {
    otp = $("#seqCode").val();
    mobile = $("#mobileLinkNo").val();

    var validate = isValidOTP(otp);
    if (validate != 'OK') return { status: false, message: validate };

    validate = isValidMobile(mobile);
    if (validate != 'OK') return { status: false, message: validate };

    window.linkPhone = mobile;
    if (window.create_mode == 'aadhaar') {
        return wrapr.aadhaarCreateOTP(window.txnId, otp, mobile);
    }
}

function checkNewABHA() {
    const valid = isValidABHA($("#newAddress").val());
    $("#newAddr-button").attr('disabled', valid != 'OK')
    if (valid != 'OK') $("#new-log").text(valid);
    else $("#new-log").text('');
}

async function loadSuggestions() {
    $("#oldAddress").text(window.oldAddress);

    const result = await wrapr.createSuggestions(window.txnId);
    if (result.status != true) {
        $("#new-log").text('Unable to load suggestions');
        return;
    } else {
        html = "";
        result.suggestions.forEach(suggest => {
            html += `<span class="label label-success suggestion">` + suggest + `</span>`;
        });
        $("#suggestions").html(html);
    }

    $(".suggestion").unbind().on('click', e => {
        const addr = e.delegateTarget.innerText;
        $("#newAddress").val(addr);
        checkNewABHA();
    });
}

function start_OTP_timer(elem, preText = 'Resend in ') {
    if (window.timer_lock) return false;
    window.timer_lock = true;
    timeout = OTP_TIME * 1000;
    interval = setInterval(function () {
        timeout -= 1000;
        sec = timeout / 1000;
        if (sec <= 0) {
            $(elem).html(`Resend`);
            clearInterval(interval);
			$(elem).attr('disabled', false);
            window.timer_lock = false;
        } else{ $(elem).html(preText+ sec + "s");
		$(elem).attr('disabled', true);
			  }
    }, 1000);
	
}

function clear_OTP_timer(elem) {
	if (interval !== undefined) clearInterval(interval);
	window.timer_lock = false;
	$(elem).html(`Resend`);
}

async function loadABHACard() {
    const result = await wrapr.ABHACard(window.txnId);
    const card = result.card; // base64 encoded jpg
    document.getElementById('abdmCard').src = "data:image/png;base64," + card;
    console.log(card);
    //document.getElementById('popUpMainDiv').style.display ='block'; 
    $("#popUpMainDiv").css("display", "block");

}

//close card start here 
function closeCard() {
    $("#popUpMainDiv").css("display", "none");
    //$("#popABDMPdfCard").css("display", "none");
    //$("#accordion h3:nth-child(2)").click();

}
//close card end here

async function fillProfileForm(txnId) {	
	$("#viewCard").attr('disabled', false);
//Rahiman code start here 
	$("#option1").prop('checked', false);
	$("#option2").prop('checked', false);
	document.getElementById('createDiv').style.display = 'none';
    document.getElementById('verifyDiv').style.display = 'none';
	$("#page-init").removeClass('hidden');
	$("#page-verify").addClass('hidden');
	$("#page-link").addClass('hidden');
	$("#page-create").addClass('hidden');
	$("#verify-init").removeClass('hidden');
	$("#verify-verify").addClass('hidden');
	$("#verify-select").addClass('hidden');
	
	 document.getElementById('loginId').value = '';
	$("#agreeChk").prop('checked', false);
	 document.getElementById('seqCode').value = '';
	document.getElementById('mobileLinkNo').value = '';
	document.getElementById('linkPhone').value = '';
	document.getElementById('linkOTP').value = '';
	document.getElementById('linkPhone').value = '';
	document.getElementById('loginId-verify').value = '';
	document.getElementById('seqCode-verify').value = '';
	//Rahiman code start here 	

    const result = await wrapr.profile(txnId);
    const profile = result.profile;
	//console.log(JSON.stringify(profile.profilePhoto));
    $("#abhaId").val(profile.preferredAbhaAddress);
    $("#abhaId").addClass('pointerEvents');
    $("#abhaAddress1").val(profile.ABHANumber);
    $("#abhaAddress1").addClass('pointerEvents');
    $("#firstName").val(profile.firstName);
    $("#firstName").addClass('pointerEvents');
    $("#middleName").val(profile.middleName);
    $("#middleName").addClass('pointerEvents');
    $("#lastName").val(profile.lastName);
    $("#lastName").addClass('pointerEvents');

    if (profile.gender == "F") {
        $("#gender option[value='1002']").attr("selected", true);
        $("#title option[value='1004']").attr("selected", true);
        $('#gender').addClass('pointerEvents');
        $('#title').addClass('pointerEvents');
    } else if (profile.gender == "M") {
        $("#gender option[value='1001']").attr("selected", true);
        $("#title option[value='1001']").attr("selected", true);
        $('#gender').addClass('pointerEvents');
        $('#title').addClass('pointerEvents');
    } else {
    }
    $("#email").val(profile.email);
    $("#email").addClass('pointerEvents');
    $("#mobile").val(profile.mobile);
    $("#mobile").addClass('pointerEvents');

    var dateOfDay = profile.dayOfBirth;
    var dateOfMonth = profile.monthOfBirth;
    if (dateOfDay.length == 2) {
        dateOfDay = profile.dayOfBirth;
    } else {
        dateOfDay = 0 + profile.dayOfBirth;
    }
    if (dateOfMonth.length == 2) {
        dateOfMonth = profile.monthOfBirth;
    } else {
        dateOfMonth = 0 + profile.monthOfBirth;
    }
    $("#dateOfBirth").val(dateOfDay + "/" + dateOfMonth + "/" + profile.yearOfBirth);
    var formStatus = $('#dateOfBirth').validationEngine('validate');
   if(document.getElementById('dateOfBirth').value != null){

			if(!formStatus) {findAgeFromDOB(this.value,'ageYear','ageMonth','ageDays','dateOfBirth','estimatedAge');}
					document.getElementById("dateOfBirth").onblur();
					document.getElementById("dateOfBirth").style.pointerEvents = "none";
					}				
		document.getElementById('ageYear').readOnly = true;
		document.getElementById('ageMonth').readOnly = true;
		document.getElementById('ageDays').readOnly = true;


    var doorNo = profile.address;
    var doorno1 = doorNo.split(', ');

    if (doorno1[0] != '' && doorno1[0] != 'null') {
        $("#corrHsno").val(doorno1[0]);
        $("#permanentHouseNo").val(doorno1[0]);
    } else if (doorno1[1] != '' && doorno1[1] != 'null') {
        $("#corrStreet").val(doorno1[1]);
        $("#permanentStreet").val(doorno1[1]);
    } else {

    }
    //document.getElementById("corrPincode").onblur();

    $("#corrPincode").val(profile.pincode);
    $("#permanentPinCode").val(profile.pincode);
	$("#dateOfBirth").addClass('pointerEvents');
						$("#ageYear").addClass('pointerEvents');
						$("#ageMonth").addClass('pointerEvents');
						$("#ageDays").addClass('pointerEvents');
						
						document.getElementById('ageYear').readOnly = true;
						document.getElementById('ageMonth').readOnly = true;
						document.getElementById('ageDays').readOnly = true;
						
						document.getElementById("permanentPinCode").onblur();
						document.getElementById("corrPincode").onblur();
						
   // $("#imagePath").attr("display","block");
   // document.getElementById('photoCard').src = "data:image/png;base64," + profile.profilePhoto;
						var photoCard = document.getElementById('photoCard');
						if (photoCard) {
						    photoCard.src = "data:image/png;base64," + profile.profilePhoto;
						} else {
						    console.error("Element with ID 'photoCard' not found.");
						}
    
$("#imagePath").css("display", "block");
	$("#init-button").html('Verify');
	$("#init-button").prop('disabled' , false);
	
$("#init-button-verify").html('Verify');
$("#init-button-verify").prop('disabled' , false);

$("#init-button").prop('disabled' , false);
    // added by anilkumar for the Aadhaarimage 
    const base64Image = "data:image/png;base64," + profile.profilePhoto;
    console.log(base64Image);
    document.getElementById('imageFromAadhaar').value = base64Image;
	

}

async function loadABHACard() {
    $("#viewCard").val('Fetching').attr('disabled', true);
    const result = await wrapr.ABHACard(window.txnId);
    $("#viewCard").val('View Card').attr('disabled', false);
    const card = result.card;
    document.getElementById('abdmCard').src = "data:image/png;base64," + card;
    //document.getElementById('popUpMainDiv').style.display ='block'; 
    $("#popABDMCard").css("display", "block");

}

//close card start here 

function closeCard() {
    $("#popABDMCard").css("display", "none");
    //$("#popABDMPdfCard").css("display", "none");
    //$("#accordion h3:nth-child(2)").click();
}

function popUpTerms(){
	  $("#popUpTermsDiv").css("display", "block");
}

function closeTerms() {
    $("#popUpTermsDiv").css("display", "none");
}

//close card end here

function loadCreatePage() {
	$("#viewCard").attr('disabled', true);
    window.create_mode = 'aadhaar';
    window.subMode = 'AADHAAR_OTP';
    $(".atrate").text('@' + ATRATE);
    $("#mode-0")[0].checked = true;
    updateCreateMode(window.mode);
	clear_OTP_timer("#resend-button");
	resend_trial = MAX_RESEND;
	$("#init-button").html('Verify').attr('disabled', false);
	$("#init-log").text('');
	$("#verify-log").text('');
	$("#resend-button").html('Resend').attr('disabled', true);

    window.timer_lock = false;
    
    $(".allowOnlyInt").unbind().on('input', e => { e.currentTarget.value = e.currentTarget.value.replace(/\D/g, "") }); 
    
    $(".auth-mode").unbind().on('input', e => {
        updateCreateMode(e.currentTarget.parentElement.attributes.mode.value);
    });

    $("#loginId").unbind().on('input', e => formatVerifyInput(window.create_mode, "#loginId"));
	$("#back-create").unbind().on('click', e => {
		showmpage("#page-init", "create");
		$("#loginId").val('');
		$("#seqCode").val('');
		$("#mobileLinkNo").val('');
		$("#agreeChk").prop('checked' , false);
		loadCreatePage();
	});
	
	$("#linkPhone").unbind().on('input', e => {
		$("#sendLinkOTP").html('Send');
	});
	
    $(".createOPT").unbind().on('input', e => {
        const opt = e.delegateTarget.attributes.value.value;
        if (opt == "use") {
            $("#create-box").addClass('hidden');
            $("#newAddr-button").attr('disabled', false);
            $("#new-log").text('');
        } else {
            $("#create-box").removeClass('hidden');
            const valid = isValidABHA($("#newAddress").val());
            $("#newAddr-button").attr('disabled', valid != 'OK')
        }
    });

    $("#newAddress")
        .unbind().on('input', e => checkNewABHA());

    $("#skipLink-button").unbind().on('click', e => {
        loadSuggestions();
        showmpage("#page-create", "create");
    });

    $("#form-init").unbind().on('submit', async (e) => {
        e.preventDefault(); e.stopImmediatePropagation();
		$("#init-log").text('');
		$("#verify-log").text('');
		$("#linkPhone").val('');
		 
        $("#init-button").html('Verifying').attr('disabled', true);
        const result = await sendCreateOTP();
        if (result?.status !== true) {
            $("#init-log").text(result?.message ?? 'Unable to send OTP');
	        $("#init-button").html('Verify').attr('disabled', false);
		} else {
            start_OTP_timer("#resend-button");
            window.txnId = result.txnId;
            updateOTPScreen(window.create_mode, result.message);
            showmpage("#page-verify", "create");
        }
    });

    $("#resend-button").unbind().on('click', async (e) => {
        if (window.timer_lock) return;
		$("#verify-log").text('');
        $("#resend-button").html('Resending').attr('disabled', true);
        const result = await sendCreateOTP();
        if (result.status !== true) {
            $("#verify-log").text(result?.message ?? 'Unable to resend OTP');
	        $("#resend-button").html('Resend').attr('disabled', false);
		} else {
			resend_trial -= 1;
            window.txnId = result.txnId;
            updateOTPScreen(window.create_mode, result.message,`<br><span class="text-warning">${resend_trial} attempts left</span>`);
	        start_OTP_timer("#resend-button");
		}
    });

    $("#form-verify").unbind().on('submit', async (e) => {
        e.preventDefault(); e.stopImmediatePropagation();
        $("#verify-button").html('Verifying').attr('disabled', true);
        const result = await verifyCreateOTP();
        $("#verify-button").html('Verify').attr('disabled', false);

        if (result?.status !== true) {
            $("#verify-log").removeClass('text-green').addClass('text-red');
            $("#verify-log").text(result?.message ?? 'Unable to verify OTP');
        } else {
            window.oldAddress = result.address;
            $("#linkPhone").val(window.linkPhone);
	        clear_OTP_timer("#resend-button");
            showmpage("#page-link", "create");
        }
    });

    $("#sendLinkOTP").unbind().on('click', async (e) => {
        const linkPhone = $("#linkPhone").val().trim();
        var validate = isValidMobile(linkPhone);
        if (validate != 'OK') {
            $("#linkMobileLog").html('<span class="text-red">' + validate + '</span>');
            return;
        }
        $("#linkMobileLog").html('Please wait requesting OTP...');
		if ($("#sendLinkOTP").html() == 'Resend') 
	        $("#sendLinkOTP").html('Resending').attr('disabled', true);
		else
$("#linkPhone").css("margin-left", "77px");
			$("#sendLinkOTP").html('Sending').attr('disabled', true);
		
		clear_OTP_timer("#sendLinkOTP");
        const result = await wrapr.sendLinkMobileOTP(window.txnId, linkPhone);

		//Rahiman added code start
if($("#sendLinkOTP").html() == "Resend"){
	$("#linkPhone").css("margin-left", "74px");
}else if($("#sendLinkOTP").html() == "Resending"){
	$("#linkPhone").css("margin-left", "74px");
}else{
	$("#linkPhone").css("margin-left", "61px");
}
//Rahiman added code end
        if (result?.status !== true) {
			if (result?.message === undefined)
				result.message = 'Unable to send link Mobile OTP';
            $("#linkMobileLog").html('<span class="text-red">' + result.message + '</span>');
        } else {
			start_OTP_timer("#sendLinkOTP", '&#x21BB; in ');
            $("#linkMobileLog").html(result.message);
        }
    });

    $("#form-link").unbind().on('submit', async (e) => {
        e.preventDefault(); e.stopImmediatePropagation();
        const linkOTP = $("#linkOTP").val().trim();
        var validate = isValidOTP(linkOTP);
        if (validate != 'OK') {
            $("#link-log").html('<span class="text-red">' + validate + '</span>');
            return {status: false, message: isValidOTP};
        }
        $("#verifyLink-button").html('Linking').attr('disabled', true);
        const result = await wrapr.verifyLinkMobileOTP(window.txnId, linkOTP);
        $("#verifyLink-button").html('Continue').attr('disabled', false);

        if (result?.status !== true) {
            $("#link-log").removeClass('text-green').addClass('text-red').text(result.message);
            return {status: false, message: result.message};
        } else {
            $("#link-log").removeClass('text-red').addClass('text-green').text(result.message);
            showmpage("#page-create", "create");
            loadSuggestions();
        }
    });

    $("#form-create").unbind().on('submit', async (e) => {
        e.preventDefault(); e.stopImmediatePropagation();
        if ($("#new-opt")[0].checked) {
            $("#newAddr-button").html('Creating').attr('disabled', true);
            const result = await wrapr.createNewAddress(window.txnId, $("#newAddress").val());
            $("#newAddr-button").html('Create').attr('disabled', false);

            if (result?.status !== true) {
                $("#new-log").removeClass('text-green').addClass('text-red');
                $("#new-log").text(result.message);
            } else {
                $("#new-log").removeClass('text-red').addClass('text-green');
                $("#new-log").text(result.message);
		        fillProfileForm(window.txnId);
			}
        } else {
			fillProfileForm(window.txnId);
		}
    });

}