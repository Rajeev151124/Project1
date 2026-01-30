
var newClaimMode = 'mobile';
var claim = {
    policies: [],
    policy: {
        "sno": "200000105",
        "abhanumber": "91718280654077",
        "mobilenumber": "8272905341",
        "memberid": "Cust0XXXXX085",
        "payerid": "1000003292@hcx",
        "productid": "ProdXX02",
        "productname": "Life Insurance Policy",
        "processingid": "1000003292@hcx"
    },
    patient: {}
}


function updatePolicyMode(mode) {
    window.newClaimMode = mode;
    loginId = $("#loginId").val();

    if (mode == 'mobile') {
        $("#loginId").attr('placeholder', 'Enter Mobile');
        $("#loginId").attr('maxlength', 10).attr('maxlength', 10);

    } else if (mode == 'member') {
        $("#loginId").attr('placeholder', 'Enter Member ID');
        $("#loginId").attr('maxlength', 0).attr('maxlength', -1);

    } else if (mode == 'abha') {
        $("#loginId").attr('placeholder', 'Enter ABHA Numer');
        $("#loginId").attr('minlength', 23).attr('maxlength', 23);
    }

    formatClaimInput(window.newClaimMode);
}

function formatClaimInput(mode)
{
    loginId = $("#loginId").val();
    if (mode == 'mobile') {
        loginId = formatMobile(loginId);
    } else if (mode == 'member') {
        loginId = formatClean(loginId);
    } else if (mode = 'abha') {
        loginId = formatAbhaNumber(loginId);
    }

    $("#loginId").val(loginId);
}

function updateOTPScreen(message) {
    var img = 'ndhm';
    subMode = $("#subMode").val();
    if (mode == 'aadhaar' || (mode == 'abha' && subMode == 'AADHAAR_OTP'))
        img = 'aadhaar';

    $("#verify-icon").attr('src', '/assets/img/' + img + '.png')
    $("#verify-msg").text(message);
}

async function verifyVeirfyOTP() {
    otp = $("#seqCode").val();

    if (mode == 'mobile') {
        return wrapr.mobileVerifyOTP(window.txnId, otp);
    } else if (mode == 'aadhaar') {
        return wrapr.aadhaarVerifyOTP(window.txnId, otp);
    } else if (mode = 'abha') {
        return wrapr.abhaVerifyOTP(window.txnId, otp);
    }
}

async function searchPolicy() {
    var loginId = $("#loginId").val();
    var mode = window.newClaimMode;
    if (mode == 'mobile') {
        return wrapr.searchPolicy('MobileNo', loginId);
    } else if (mode == 'member') {
        return wrapr.searchPolicy('MemberId', loginId);
    } else if (mode = 'abha') {
        loginId = loginId.replace(/\D/g, '');
        return wrapr.searchPolicy('AbhaNumber', loginId);
    }
}

function renderPolicies(policies) {
    var html = '';
    i = 0;
    policies.forEach(policy => {
        html += `<div class="media account" index="` + i.toString() + `">
            <div class="media-body">
                <strong>`+ policy.productname + `</strong>
                <div>` + policy.productid + `</div>
                <div>ABHA Number: `+ formatAbhaNumber(policy.abhanumber).replaceAll(' ', '') + `</div>
                <div>Member ID: `+ policy.memberid + `</div>
                <div>Mobile NO: `+ policy.mobilenumber + `</div>
            </div>
        </div>`;
        i += 1;
    });
    $("#accounts").html(html);
    $(".account").on('click', e => {
        $(".account").removeClass('account-selected');
        $(e.delegateTarget).addClass('account-selected');
        const i = e.delegateTarget.attributes.index.value;
        window.claim.policy = window.claim.policies[i];
    })
}

async function loadClaimForm()
{
    var claim = window.claim;
    $("#policy-name").val(claim.policy.productname ?? '');
    $("#policy-number").val(claim.policy.productid ?? '');

    $("#policyHolder-member").val(claim.policy.memberid ?? '');
    $("#policyHolder-abhano").val(formatAbhaNumber(claim.policy.abhanumber) ?? '');
    $("#policyHolder-phone").val(claim.policy.mobilenumber ?? '');

    if (claim.policy.abhanumber !== undefined) {
        const abhano = formatAbhaNumber(claim.policy.abhanumber).replaceAll(' ', '');
        if (abhano == $("#patient-abhano").val()) {
            $("#relation-self").attr('selected', true);
            $("#patient-relation").attr('disabled', true);
        }

        const profile = await wrapr.searchProfile(claim.policy.mobilenumber, claim.policy.abhanumber);
        if (profile.status == true) {
            if (profile.abha.name !== undefined) {
                $("#policyHolder-name").val(profile.abha.name).attr('disabled', true); 
            }
        }
    }
}

function loadNewClaimPage() {
    window.newClaimMode = 'mobile';
    $("#mode-0")[0].checked = true;
    updatePolicyMode(window.newClaimMode);

    $(".auth-mode").on('input', e => {
        updatePolicyMode(e.currentTarget.parentElement.attributes.mode.value);
    });

    $("#loginId").on('input', e => formatClaimInput(window.newClaimMode));
    
    $("#select-back-button").on('click', e => {
        showmpage("#page-init");
        $("#accounts").html('');
    });

    $("#form-init").on('submit', async (e) => {
        e.preventDefault();
        $("#init-log").text('');
        $("#init-button").button('loading');
        const result = await searchPolicy();
        $("#init-button").button('reset');
        if (result.status !== true) {
            $("#init-log").text(result.message);
        } else {
            window.claim.policies = result.policies;
            renderPolicies(result.policies);
            showmpage("#page-select");
        }
    });

    $("#form-select").on('submit', async (e) => {
        e.preventDefault();
        loadClaimForm();
        showmpage("#page-create");

        var select = $(".account-selected");
        $("#select-log").text('');
        if (select.length != 1) {
            $("#select-log").text('Please select a account');
            return;
        }
        const ABHA = $(".account-selected")[0].attributes['ABHA'].value;

        $("#select-button").button('loading');
        const result = await wrapr.verifySelectABHAno(window.txnId, ABHA);
        $("#select-button").button('reset');

        if (result.status !== true) {
            $("#select-log").removeClass('text-green').addClass('text-red');
            $("#select-log").text(result.message);
        } else {
            $("#select-log").removeClass('text-red').addClass('text-green');
            $("#select-log").text(result.message);
            $.cookie("txnId", window.txnId);
            window.location = BASE_URI + "/patient/profile";

        }
    });
}