function titleCase(st) {
    return st.toLowerCase().split(" ").reduce((s, c) =>
        s + "" + (c.charAt(0).toUpperCase() + c.slice(1) + " "), '');
}
async function downloadImageString(filename, image) {
    var a = document.createElement("a");
    a.href = image;
    a.download = filename;
    a.click()
}

async function downloadImage(filename, imageSrc) {
    const image = await fetch(imageSrc)
    const imageBlog = await image.blob()
    const imageURL = URL.createObjectURL(imageBlog);

    const link = document.createElement('a');
    link.href = imageURL;
    link.download = filename;
    document.body.appendChild(link);
    link.click();
    document.body.removeChild(link);
}

function formatHPR(number) {
    const cleanInput = number.replace(/[^a-zA-Z0-9]/g, '');
    const pattern = /^([0-9a-zA-Z]{0,2})?(\d{0,4})?(\d{0,4})?(\d{0,4})?$/;
    const formattedNumber = cleanInput.replace(pattern, (match, p1, p2, p3, p4) => {
        return [p1, p2, p3, p4].filter(group => group !== undefined).join('-');
    });
    return formattedNumber;
}

function isNumeric(value) {
    return /^-?\d+$/.test(value);
}

function formatAbhaNumber(number) {
    const filtered = number.replace(/[^a-zA-Z0-9_.]/g, '');
    if (!isNumeric(filtered)) return filtered;
    const cleanNumber = number.replace(/\D/g, '').substr(0, 14);

    const pattern = /^(\d{2})?(\d{0,4})?(\d{0,4})?(\d{0,4})?$/;
    const formattedNumber = cleanNumber.replace(pattern, (match, p1, p2, p3, p4) => {
        return [p1, p2, p3, p4].filter(group => group !== undefined).join(' - ');
    });

    return formattedNumber;
}

function formatAadhaarNumber(number) {
    const cleanNumber = number.replace(/\D/g, '').substr(0, 12);
    const pattern = /^(\d{0,4})?(\d{0,4})?(\d{0,4})?$/;
    const formattedNumber = cleanNumber.replace(pattern, (match, p1, p2, p3) => {
        return [p1, p2, p3].filter(group => group !== undefined).join(' - ');
    });

    return formattedNumber;
}

function formatClean(number) {
    return number.replace(/\s/g, '');
}

function formatMobile(number) {
    return number.replace(/\D/g, '');
}

function popAtIndex(array, index) {
    if (index > -1 && index < array.length) {
        return array.splice(index, 1)[0];
    } else {
        return undefined;
    }
}

function toggleUpload(title) {
    $("#upload-single-tick").hide();
    $("#upload-double-tick").hide();
    $("#upload-ing").show();
    $("#upload-cross").hide();
    $("#uploadModal").modal('show');

    color1 = 'var(--color-emerald)';
    color2 = 'var(--color-sky-blue)';
    if (title !== undefined) $("#upload-name").text(title);
    if (document.documentElement.style.getPropertyValue('--upload-color1') == color1) {
        document.documentElement.style.setProperty('--upload-color1', color2);
        document.documentElement.style.setProperty('--upload-color2', color1);
    } else {
        document.documentElement.style.setProperty('--upload-color1', color1);
        document.documentElement.style.setProperty('--upload-color2', color2);
    }
}

function doubleTickUpload(text) {
    $("#upload-single-tick").hide();
    $("#upload-double-tick").show();
    $("#upload-ing").hide();
    $("#upload-cross").hide();
    $("#uploadModal").modal('show');
    $("#upload-name").html(text)
}

function singleTickUpload(text) {
    $("#upload-single-tick").show();
    $("#upload-double-tick").hide();
    $("#upload-cross").hide();
    $("#upload-ing").hide();
    $("#uploadModal").modal('show');
    $("#upload-name").html(text)
}

function errorUpload(text) {
    $("#upload-single-tick").hide();
    $("#upload-double-tick").hide();
    $("#upload-cross").show();
    $("#upload-ing").hide();
    $("#uploadModal").modal('show');
    $("#upload-name").html(text)
}

function delMed(e) {
    const id = e.currentTarget.attributes['data-id'].value;
    popAtIndex(medicines, parseInt(id));
    loadMed();
}

function loadMed() {
    var html = '';
    for (let i = 0; i < medicines.length; i++) {
        const medicine = medicines[i];
        html += `<div class="medicine-item mt-2  p-2 border-0 rounded d-flex justify-content-between"><div>
            <div><strong>`+ medicine.name + `</strong></div>
            <div>`+ medicine.composition + `</div>
            <div>`+ medicine.instruction + `</div>
        </div>
        <div class="med-del-btn align-self-center p-2" data-id="`+ i + `">` + deleteMedSvg + `</div></div>`;
    }
    $("#medicine-list").html(html);
    $(".med-del-btn").unbind('click', delMed).on('click', delMed);
}

function loadAdvice() {
    var html = '';
    for (let i = 0; i < advices.length; i++) {
        const advice = advices[i];
        html += `<div class="labtest-item mt-2  p-2 border-0 rounded d-flex justify-content-between">
        <div class="align-self-center p-2">`+ advice.name + `</div>
        <div class="advice-del-btn align-self-center p-2" data-id="`+ i + `">` + deleteMedSvg + `</div></div>`;
    }
    $("#advice-list").html(html);
    $(".advice-del-btn").unbind('click', delAdvice).on('click', delAdvice);
}

function addAdvice(test) {
    advices.push(test);
    loadAdvice();
}

function delAdvice(e) {
    const id = e.currentTarget.attributes['data-id'].value;
    popAtIndex(advices, parseInt(id));
    loadAdvice();
}

function delTest(e) {
    const id = e.currentTarget.attributes['data-id'].value;
    popAtIndex(labtests, parseInt(id));
    loadTest();
}

function addTest(test) {
    labtests.push(test);
    loadTest();
}

function loadTest() {
    var html = '';
    for (let i = 0; i < labtests.length; i++) {
        const test = labtests[i];
        html += `<div class="labtest-item mt-2  p-2 border-0 rounded d-flex justify-content-between">
        <div class="align-self-center p-2">`+ test.name + `</div>
        <div class="lab-del-btn align-self-center p-2" data-id="`+ i + `">` + deleteMedSvg + `</div></div>`;
    }
    $("#test-list").html(html);
    $(".lab-del-btn").unbind('click', delTest).on('click', delTest);
}

function addMed(test) {
    medicines.push(test);
    loadMed();
}

function addCurrentMed() {
    const medicine = {
        name: $("#med_name").val(),
        composition: $("#med_comp").val(),
        manufacturer: $("#med_manu").text(),
        unit: $("#med_unit").val(),
        frequency: $("#med_freq").val(),
        duration: $("#med_dura").val(),
        remark: $("#med_mark").val(),
        note: $("#med_note").val()
    }

    medicine.instruction = medicine.unit + ' ' + medicine.frequency + ' for ' + medicine.duration + ' days ' + medicine.remark;

    if (medicine.note != '')
        medicine.instruction += ' NOTE: ' + medicine.note;

    addMed(medicine);
}

function getPrescription() {
    var record = {};
    $("#complaints").tooltip('hide');
    $("#diagnosis").tooltip('hide');

    record.title = 'Prescription';
    record.type = 'prescription';
    record.beneficiary = window.routeParams.id;
    record.diagnosis = $("#diagnosis").val();
    record.complaints = $("#complaints").val();
    record.history = $("#medical_history").val();
    record.medicines = medicines;
    record.advices = advices;
    record.tests = labtests;

    if ($("#doctitle").val().length > 0)
        record.title = $("#doctitle").val();

    if ($("#followup").val().length > 0)
        record.followup = $("#followup").val();

    if (record.complaints.length == 0) {
        $("#complaints").tooltip('show');
        document.querySelector("#complaints").scrollIntoView({ behavior: "smooth" });
        return false;
    }

    if (record.diagnosis.length == 0) {
        document.querySelector("#diagnosis").scrollIntoView({ behavior: "smooth" });
        $("#diagnosis").tooltip('show');
        return false;
    }

    vitalMap = [
        { 'id': '#height', 'label': 'Height', 'unit': 'cm' },
        { 'id': '#weight', 'label': 'Weight', 'unit': 'kg' },
        { 'id': '#blood_pressure1', 'label': 'Systolic Pressure', 'unit': 'mm Hg' },
        { 'id': '#blood_pressure2', 'label': 'Diastolic Pressure', 'unit': 'mm Hg' },
        { 'id': '#pulse_rate', 'label': 'Pulse Rate', 'unit': '/ minute' },
        { 'id': '#body_temperature', 'label': 'Body Temperature', 'unit': 'F' },
        { 'id': '#spo2', 'label': 'Oxygen Saturation', 'unit': '%' },
    ];

    record.observations = [];
    vitalMap.forEach(elem => {
        const val = $(elem.id).val();
        if (val.length > 0) record.observations.push({
            'name': elem.label,
            'type': 'vital',
            'value': val,
            'unit': elem.unit
        })
    });
    return record;
}
function getTestParam() {
    var record = {};
    $("#test-name").tooltip('hide');
    $("#test-type").tooltip('hide');

    record.type = 'diagnostic';
    record.beneficiary = window.patient.beneficiary;
    record.title = $("#test-title").val();
    record.testType = $("#test-type").val();
    record.remark = $("#remark").val();
    if ($("#referedBy").val() != '')
        record.referedBy = $("#referedBy").val();

    if (record.title.length == 0) {
        $("#test-title").tooltip('show');
        document.querySelector("#test-title").scrollIntoView({ behavior: "smooth" });
        return false;
    }

    if (record.testType.length == 0) {
        document.querySelector("#test-type").scrollIntoView({ behavior: "smooth" });
        $("#test-type").tooltip('show');
        return false;
    }

    record.observations = [];
    for (let i = 0; i < labparams.length; i++) {
        labparams[i].value = $("#labparam-" + i).val();
        if (labparams[i].value == '') continue;
        record.observations.push({
            name: labparams[i].name,
            type: 'labparam',
            value: labparams[i].value + (labparams[i]?.unit === undefined ? '' : ' ' + labparams[i]?.unit)
        });
    }


    return record;
}

async function goPatientsAdd() {
    route('/patients/add');
}

const formatDate = (inputDate) => {
    const date = new Date(inputDate);
    const year = date.getFullYear();
    const month = String(date.getMonth() + 1).padStart(2, '0');
    const day = String(date.getDate()).padStart(2, '0');
    return `${day}-${month}-${year}`;
};

function getMonthDates() {
    const currentDate = new Date();
    const firstDayOfMonth = new Date(currentDate.getFullYear(), currentDate.getMonth(), 1);
    const lastDayOfMonth = new Date(currentDate.getFullYear(), currentDate.getMonth() + 1, 0);

    // Format the dates to yyyy-mm-dd
    const formatDate = (date) => {
        const year = date.getFullYear();
        const month = String(date.getMonth() + 1).padStart(2, '0');
        const day = String(date.getDate()).padStart(2, '0');
        return `${year}-${month}-${day}`;
    };

    return {
        currentDate: formatDate(currentDate),
        firstDayOfMonth: formatDate(firstDayOfMonth),
        lastDayOfMonth: formatDate(lastDayOfMonth)
    }
}

function isWithin5MinutesFromNow(dateInput, timeInput) {
    const [year, month, day] = dateInput.split('-').map(Number);
    const [hour, minute] = timeInput.split(':').map(Number);
    const combinedDateTime = new Date(year, month - 1, day, hour, minute);
    const differenceInMs = combinedDateTime.getTime() - Date.now();

    return Math.abs(differenceInMs) <= 300000;
}

function getHITypes() {
    hiTypes = [];
    ['oc', 'ds', 'ir', 'wr', 'dr', 'pr', 'hdr'].forEach(x => {
        if ($("#" + x)[0].checked) hiTypes.push($("#" + x).val())
    });
    return hiTypes;
}

function Modal(title, msg) {
    $("#modal-title").text(title);
    $("#modal-msg").text(msg);
    $("#saveModal").modal('show');
}


function AlertModal(title, msg) {
    $("#alert-title").text(title);
    $("#alert-msg").text(msg);
    $("#AlertModal").modal('show');

    const closeModal = () => {
        $("#AlertModal").modal('hide');
    }

    $(".alert-close-btn").unbind('click', closeModal).on('click', closeModal);
}


function decodeHtmlEntities(encodedString) {
    let element = document.createElement('div');
    element.innerHTML = encodedString;
    return element.textContent;
}


const mk_hi_badges = (status, req, gran) => {
    html = '';
    const abs = { 'OPConsultation': 'OP', 'ImmunizationRecord': 'IR', 'DiagnosticReport': 'DR', 'WellnessRecord': 'WR', 'DischargeSummary': 'DS', 'Prescription': 'PR', 'HealthDocumentRecord': 'HD' };
    const tlt = { 'OPConsultation': 'OP Consultation', 'ImmunizationRecord': 'Immunization Record', 'DiagnosticReport': 'Diagnostic Report', 'WellnessRecord': 'Wellness Record', 'DischargeSummary': 'Discharge Summary', 'Prescription': 'Prescription', 'HealthDocumentRecord': 'Health Document Record' };
    const color = { 'OPConsultation': '#65a30d', 'ImmunizationRecord': '#ca8a04', 'DiagnosticReport': '#be185d', 'WellnessRecord': '#c2410c', 'DischargeSummary': '#4d7c0f', 'Prescription': '#0369a1', 'HealthDocumentRecord': '#3730a3' };

    req.forEach(badge => {
        var clr = 'blue'
        if (status == 'REQUESTED') clr = '#1d4ed8';
        else if (['DENIED', 'REVOKED'].includes(status)) clr = '#b91c1c';
        else if (status == 'GRANTED') {
            if (gran.includes(badge)) clr = color[badge];
            else clr = 'grey';
        }

        html += '<small data-toggle="tooltip" data-placement="top" title="' + tlt[badge] + '"><span class="label bg-success" style="background: ' + clr + ' !important;">' + abs[badge] + '</span></small>';

    });
    return html;
}
const hiTypeFull = (hitype) => {
    const abs = { 'Invoice': 'Invoice Record', 'OPConsultation': 'OP Consultation', 'ImmunizationRecord': 'Immunization Record', 'DiagnosticReport': 'Diagnostic Report', 'WellnessRecord': 'Wellness Record', 'DischargeSummary': 'Discharge Summary', 'Prescription': 'Prescription', 'PrescriptionRecord': 'Prescription', 'HealthDocumentRecord': 'Health Document Record' };
    if (hitype in abs)
        return abs[hitype];
    else
        return 'Unkown Document'
}
const mk_hi_badges_full = (status, req, gran) => {
    html = '';
    const abs = { 'OPConsultation': 'OP Consultation', 'ImmunizationRecord': 'Immunization Record', 'DiagnosticReport': 'Diagnostic Report', 'WellnessRecord': 'Wellness Record', 'DischargeSummary': 'Discharge Summary', 'Prescription': 'Prescription', 'HealthDocumentRecord': 'Health Document Record' };
    const color = { 'OPConsultation': '#65a30d', 'ImmunizationRecord': '#ca8a04', 'DiagnosticReport': '#be185d', 'WellnessRecord': '#c2410c', 'DischargeSummary': '#4d7c0f', 'Prescription': '#0369a1', 'HealthDocumentRecord': '#3730a3' };

    req.forEach(badge => {
        var clr = 'blue'
        if (status == 'REQUESTED') clr = '#1d4ed8';
        else if (['DENIED', 'REVOKED'].includes(status)) clr = '#b91c1c';
        else if (status == 'GRANTED') {
            if (gran.includes(badge)) clr = color[badge];
            else clr = 'grey';
        }

        html += '<small><span class="label bg-success" style="background: ' + clr + ' !important;">' + abs[badge] + '</span></small>';

    });
    return html;
}

function formatMeredian(data) {
    var timeSplit = data.split(':'),
        hours,
        minutes,
        meridian;
    hours = timeSplit[0];
    minutes = timeSplit[1];
    if (hours > 12) {
        meridian = 'PM';
        hours -= 12;
    } else if (hours < 12) {
        meridian = 'AM';
        if (hours == 0) {
            hours = 12;
        }
    } else {
        meridian = 'PM';
    }
    return hours + ':' + minutes + ' ' + meridian;
}


function currentDate() {
    const now = new Date();

    const year = now.getFullYear();
    const month = String(now.getMonth() + 1).padStart(2, '0'); // Months are zero-indexed
    const day = String(now.getDate()).padStart(2, '0');

    return `${year}-${month}-${day}`;
}

function check_pswd_strength(password) {
    if (password.length < 8) return "must contain 8 characters";
    if (!password.match(/([0-9])/)) return "should contain a digit";
    if (!password.match(/([a-z])/)) return "should contain a lower case alphabet";
    if (!password.match(/([A-Z])/)) return "should contain a upper case alphabet";
    if (!password.match(/([!,%,&,@,#,$,^,*,?,_,~,<,>,])/)) return "should contain a special charecter";
    if (password.length > 12) return "must not exceed 12 characters";
    return "OK"
}


function isValidAadhaar(abhano) {
    abhano = abhano.replace(/\D/g, '');    
     abhano.split('').every(digit => digit === abhano[0]);
    if (abhano.length != 12) return 'Invalid Aadhaar Number';
    else if (['0', '1'].includes(abhano[0])) return 'Invalid Aadhaar Number'
    else if (abhano.split('').every(char => char === abhano[0])) return 'Invalid Aadhaar Number';
    else return 'OK';
}

function isValidABHANumber(abhano) {
    const filtered = abhano.replace(/[^a-zA-Z0-9]/g, '');
    if (!isNumeric(filtered)) return 'OK';

    abhano = abhano.replace(/\D/g, '');
    if (abhano.length != 14) return 'Invalid ABHA Number';
    else if (abhano.split('').every(char => char === abhano[0])) return 'Invalid ABHA Number';
    else return 'OK';
}

function isValidOTP(otp) {
    otp = otp.replace(/\D/g, '');
    if (otp.length != 6) return 'OTP must be 6 digits';
    else if (otp.split('').every(char => char === otp[0])) return 'OTP cannot be 6 consistent digit';
    else return 'OK';
}

function isValidMobile(mobile) {
    mobile = mobile.replace(/\D/g, '');
    if (mobile.length != 10) return 'Invalid Mobile Number';
    else if (mobile.split('').every(char => char === mobile[0])) return 'Invalid Mobile Number';
    else return 'OK';
}

function isValidABHA(abha) {
    var regex = /^[a-zA-Z0-9]+([._]?[a-zA-Z0-9]+)*$/;

    if (abha.length < 8) return "Minimum 8 characters";
    else if (abha.length > 18) return "Maximum 18 characters";
    else if (!regex.test(abha) || (abha.split(".").length - 1) > 1 || (abha.split("_").length - 1) > 1)
        return "only one dot (.) and/or one dash (_) allowed";
    else return "OK";
}

function escapeJsonHtml(json) {
    if (typeof json === 'string') {
        json = JSON.parse(json);
    }

    function escapeHtml(unsafe) {
        return unsafe
            .replace(/&/g, "&amp;")
            .replace(/</g, "&lt;")
            .replace(/>/g, "&gt;")
            .replace(/"/g, "&quot;")
            .replace(/'/g, "&#039;");
    }

    const escapeHtmlInObj = (obj) => {
        for (const key in obj) {
            if (typeof obj[key] === 'string') {
                obj[key] = escapeHtml(obj[key]);
            } else if (typeof obj[key] === 'object' && obj[key] !== null) {
                escapeHtmlInObj(obj[key]);
            }
        }
    };

    escapeHtmlInObj(json);
    return json;
}


function Dacha(obj) {

    let hsections = "<div class=\"ds-sections\">";
    obj.sections.forEach(sec => {
        let title = sec.title ? `<div class=\"ds-title\">${sec.title}</div>` : "";
        let hsection = `<div class=\"ds-section\">\n${title}<div class=\"ds-entries\">`;

        sec.entry.forEach(entry => {
            let hentry = "";
            if (entry === null) return;
            if (entry.type === 'keypair') {
                let hpair = entry.item.map(item => {
                    return `<div class=\"di-keypair\">
                                <div class=\"dx-keypair-key\">${item.key}</div>
                                <div class=\"dx-keypair-value\">${item.value}</div>
                            </div>`;
                }).join("\n");

                hentry += `<div class=\"di-item\">\n${hpair}</div>`;
            }
            else if (entry.type === 'gap') {
                hentry += `<div class=\"di-item di-gap\"></div>`;
            }
            else if (entry.type === 'custom') {
                let hcust = entry.item.map(item => {
                    let styleClass = item.style ? `di-custom-${item.style}` : '';
                    return `<div class=\"dx-custom-text ${styleClass}\">${item.text}</div>`;
                }).join("\n");

                hentry += `<div class=\"di-item di-custom\">\n${hcust}</div>`;
            }
            else if (entry.type === 'link') {
                let url = entry.url ? entry.url : '';
                let text = entry.text ? entry.text : 'Link';
                hentry += `<div class=\"di-item\">\n<a target="_blank" class=\"di-link\" href=\"${url}\">${text}</a></div>`;
            }

            hsection += `<div class=\"de-entry\">\n${hentry}</div>`;
        });

        hsection += "</div>";
        hsections += hsection + "</div>";
    });

    hsections += "</div>";
    return hsections;
}

async function showmpage(target, type) {
    await $(".mpage-"+type).addClass('hidden');
    await $(target).removeClass('hidden');
}


class EAS {
    static async encrypt(data, key) {
        console.log(data, key);
        const cryptoKey = await crypto.subtle.importKey(
            'raw',
            new TextEncoder().encode(key.padEnd(32).substring(0, 32)),
            { name: 'AES-CBC', length: 256 },
            false,
            ['encrypt']
        );

        const iv = crypto.getRandomValues(new Uint8Array(16));

        const encrypted = await crypto.subtle.encrypt(
            { name: 'AES-CBC', iv: iv },
            cryptoKey,
            new TextEncoder().encode(data)
        );

        return btoa(String.fromCharCode(...iv) + String.fromCharCode(...new Uint8Array(encrypted)));
    }

    static async decrypt(encryptedData, key) {
        const decodedData = atob(encryptedData);
        const iv = new Uint8Array(decodedData.slice(0, 16).split('').map(c => c.charCodeAt(0)));
        const encrypted = new Uint8Array(decodedData.slice(16).split('').map(c => c.charCodeAt(0)));

        const cryptoKey = await crypto.subtle.importKey(
            'raw',
            new TextEncoder().encode(key.padEnd(32).substring(0, 32)),
            { name: 'AES-CBC', length: 256 },
            false,
            ['decrypt']
        );

        const decrypted = await crypto.subtle.decrypt(
            { name: 'AES-CBC', iv: iv },
            cryptoKey,
            encrypted
        );

        return new TextDecoder().decode(decrypted);
    }
}

function getURLlast() {
    var url = window.location.href;
    url = url.split('?')[0];
    url = url.replace(/\/$/, "");
    return url.substring(url.lastIndexOf('/') + 1);
}

function isValidDate(dateString) {
    const date = new Date(dateString);
    return date instanceof Date && !isNaN(date.getTime());
}