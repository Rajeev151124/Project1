var currentConsents = [];
var consentPage = { page: 1, max: 20, maxPage: 1 }
var autoRefreshPullRecords = true;
var recordPullTrail = 0;
let SearchTimer;
var SearchTimeoutVal = 800;

function consentAction(e) {
    const action = e.delegateTarget.attributes['action'].value;

    const targetId = e.delegateTarget.attributes['data-id'].value;

    if (action == 'info') {
        const select = window.currentConsents.consents[targetId];

        consentLog = '';
        select.log.forEach(log => {
            consentLog += `<tr><td><small>` + log[0] + `</small></td><td><small>` + log[1] + `</small></td></tr>`;
        });

        var consentInfo = `<small>
        <div><strong><span id="info-name">`+ (select.name ?? '') + `</span></strong></div>
        <div><span id="info-abha">`+ (select.abha_address ?? '') + `</span></div>
        <div><span id="info-abhano">`+ (select.abha_number ?? '') + `</span></div>
        <div>From Date: <span id="info-from">`+ (select.from_date ?? '') + `</span></div>
        <div>To Date: <span id="info-to">`+ (select.to_date ?? '') + `</span></div>
        <div>Expiry: <span id="info-expiry">`+ (select.expiry ?? '') + `</span></div>
        <div>Health Info Types:
            <div id="hi-types-info">`+ mk_hi_badges_full(select.status, select.requested_hi, select.granted_hi) + `</div>
        </div>
        <div>
            <table class="table table-striped  custom-table  mt-4">
                <tbody id="info-log">`+ consentLog + `</tbody>
            </table>
        </div>
        </small>`;
        $("#consent-info").html(consentInfo);
        $("#consentInfoModel").modal('show');
    }

}

async function loadConsentTable(refreshing = false) {
    const showLoading = setTimeout(() => {
        const loadElem = document.createElement('tr');
        loadElem.innerHTML = `<td colspan="7" class="text-center">`+(refreshing ? 'Refreshing' : 'Loading')+` ...</td>`
        $("#consent-list").prepend(loadElem);
    }, 200);
    window.consentPage.max = parseInt($("#entry_per_page").val());
    const consents = await wrapr.listConsent(window.consentPage, $("#consent_search").val());
    clearTimeout(showLoading);
    html = '';
    window.currentConsents = consents;
    window.consentPage.page = consents.page.current;
    window.consentPage.maxPage = consents.page.max;
    i = 0;
    consents.consents.forEach(consent => {
        actionButtons = '';
        if (consent.status == 'GRANTED') {
            actionButtons += `<a href="record.do?id=`+consent.id+`">
                <button action="view" data-id="`+ consent.id + `" class="btn btn-warning consent-action-btn btn-sm">
                    <i class="icon-folder-open icon-white"></i>
                </button></a>`;
        }
        html += `<tr><td class="consent-name">` + (consent.name ? `<strong>` + consent.name + `</strong><br>` : '') + consent.abha_address + `</td>
        <td>`+ consent.status + `</td>
        <td class="hi-types">`+ mk_hi_badges(consent.status, consent.requested_hi, consent.granted_hi) + `</td>
        <td class="consent-from">`+ consent.from_date.replace(" ", "<br>") + `</td>
        <td class="consent-to">`+ consent.to_date.replace(" ", "<br>") + `</td>
        <td class="consent-expiry">`+ consent.expiry.replace(" ", "<br>") + `</td>
        <td class="consent-buts text-right">
                `+actionButtons+`
                <button action="info" data-id="`+ i.toString() + `" class="btn btn-primary consent-action-btn btn-sm">
                    <i class="icon-info-sign icon-white"></i>
                </svg></button>
        </td></tr>`;
        i += 1;
    });
	if (consents.consents.length == 0)
	{
		// show no record
		html = "<tr><td colspan='7' class='text-center noRecords'>No Records Found</td></tr>";
        window.consentPage.page = 1;
        window.consentPage.maxPage = 1;
	}
    $('.consent-pagination').bootpag({ total: window.consentPage.maxPage, maxVisible:10, page: window.consentPage.page, leaps: true,
       firstLastUse: true,
       first: 'First',
       last: 'Last',
       wrapClass: 'pagination',
       activeClass: 'active',
       disabledClass: 'disabled',
       nextClass: 'next',
       prevClass: 'prev',
       lastClass: 'last',
       firstClass: 'first' });
     $(window).scrollTop(0);
    await $("#consent-list").html(html);
    $(".hi-types>small").tooltip();
    $(".consent-action-btn").unbind('click', consentAction).on('click', consentAction);
}

async function loadConsentPage() {
    loadConsentTable();
    $('.consent-pagination').bootpag({
        total: window.consentPage.maxPage
    }).on("page", async function (event, num) {
        window.consentPage.page = num;
        await loadConsentTable();
    });

    const dates = getMonthDates();
    $('#to_date').val(dates.currentDate);
    $('#from_date').val(dates.firstDayOfMonth);
    $('#expiry_date').val(dates.lastDayOfMonth);
    $('#to_date').attr('max', dates.currentDate);
    $('#from_date').attr('max', dates.currentDate);
    $('#expiry_date').attr('min', dates.currentDate);

     $('#from_date').datepicker({
        changeMonth: true, 
        changeYear: true, 
        dateFormat: "yy-mm-dd",
        maxDate: dates.currentDate                 
    });

    $('#to_date').datepicker({
        changeMonth: true, 
        changeYear: true, 
        dateFormat: "yy-mm-dd",
        maxDate: dates.currentDate
    });
    
    $('#expiry_date').datepicker({
        changeMonth: true, 
        changeYear: true, 
        dateFormat: "yy-mm-dd",
        minDate: dates.currentDate                 
    });
    
    $(".atrate").text('@' + ATRATE);

    $("#consent-form").unbind().on('submit', async (e) => {
        e.preventDefault();
        document.activeElement.blur();
        $("#error-send").text('');
        $('#consent-send').button('loading');
        const hiTypes = getHITypes();
        const result = await wrapr.createConsent(
            $('#abha_address').val(),
            $('#to_date').val(),
            $('#from_date').val(),
            $('#expiry_date').val(),
            $('#expiry_time').val(),
            $('#purpose').val(),
            hiTypes,
        );
        if (result.status === false) {
            $("#error-send").text(result.message ?? 'Something went wrong');
        } else {
            window.consentPage.page = 1;
            await loadConsentTable();
            $("#abha-address").val('');
            $("#newConsentModal").modal('hide');
        }

        $('#consent-send').button('reset');
    });

    $("#consent-new").unbind().on('click', e => {
        $('#abha_address').val('');
        $("#newConsentModal").modal('show');
    });
    
    $("#entry_per_page").unbind().on('change', async(e) => {
        await loadConsentTable();
    });
    
    $("#consent_search").unbind().on('keyup', async(e) => {
        clearTimeout(window.SearchTimer); 
        window.SearchTimer = window.setTimeout(async () => {
            const searchLen = $("#consent_search").val().length;
            if (searchLen > 3 || searchLen == 0) await loadConsentTable();
        }, SearchTimeoutVal);
    }).on('keypress', async(e) => {
        clearTimeout(window.SearchTimer);
    });
    
    $("#consent-refresh").unbind().on(
        'click', async (e) => {
        $("#consent-refresh").html('<i class="icon-repeat mt-3px icon-white"></i> Refreshing')
$("#consent_search").val('');
        await loadConsentTable(true);
        $("#consent-refresh").html('<i class="icon-repeat mt-3px icon-white"></i> Refresh')
    })
}

async function loadConsentInfo(id) {
    const consent = await wrapr.fetchConsentInfo(id);
    if (consent?.status === false) return false;
    if (consent.consent.name) $("#name").text(consent.consent.name);
    $("#abhaAddress").text(consent.consent.abha_address);
    if (consent.consent.abha_number) $("#abhaNumber").text(consent.consent.abha_number);
    $("#from-date").text(consent.consent.from_date);
    $("#to-date").text(consent.consent.to_date);
    $("#expiry-date").text(consent.consent.expiry);
    $("#hi-types-info").html(mk_hi_badges_full(consent.consent.status, consent.consent.requested_hi, consent.consent.granted_hi));
}

async function consentRecordView(e)
{
    const id = e.currentTarget.attributes['data-id'].value;
    const record = consentRecords[id];
    $("#record-modal-title").text(record.meta.title)
    const recordHTML = Dacha(record);
    $("#record-data").html(recordHTML);
    $("#recordViewModal").modal('show');
}

async function loadPullRecords(id) {
    $("#spinDiv").show(); $("#spinRecord").show();
    const records = await wrapr.pullRecords(id);
    $("#spinDiv").hide();
    if (records.status === false) {
        $("#spinRecord").hide();
        $("#spinDiv").show();
        $("#spinText").html('<strong>Unable to fetch Records</strong><br>Please try again later');
        return;
    }

    consentRecords = records.records;
    if (records.pullStatus != 'Done') {
        $("#spinRecord").show(); $("#spinDiv").show();
        $("#spinText").text('Syncing Records');
        recordPullTrail += 1;
        if (recordPullTrail > 10) {
            $("#spinRecord").hide();
            $("#spinDiv").show();
            if (consentRecords.length > 0) {
                $("#spinText").html("<small>We didn't receive all the records. So some might be missing</small>");
            } else {
                $("#spinText").html('<strong>Unable to fetch Records</strong><br>Please try again later');
            }
            return;
        }
    }

    html = '';
    i = 0;
    records.records.forEach(record => {

        html += `<div class="record-entry" data-id="` + i + `"> 
                <div class="row-fluid">
                    <div class="span4">
                        <span class="record-date"><strong>`+ record.meta.facility.name + `</strong></span>
                        <span class="record-author">`+ record.meta.date + `</span>
                    </div>
                    <div class="span4">
                        <span class="record-date"><strong>`+ record.meta.title + `</strong></span>
                        <span class="record-diagonis">`+ hiTypeFull(record.meta.hitype) + `</span>
                    </div>
                    <div class="span4 profile-record-view">
                        <button data-id="`+ i + `" class="btn btn-primary btn-sm con-rec-view">View <div id="spin-rec-` + i + `" class="spinner-border text-white spinner-border-sm hidden" role="status"></button>
                    </div>
                </div>
                </div>`;
        i++;
    });
    $("#record-all").html(html);
    $(".con-rec-view").unbind('click', consentRecordView).on('click', consentRecordView);
    return records.pullStatus != 'Done';
}

async function loadConsentRecords(id) {
    loadConsentInfo(id);
    window.recordPullTrail = 0;
    $("#spinDiv").show();
    $("#spinText").text('Fetching Records');

    async function loadRecords() {
        const shouldRetry = await loadPullRecords(id);
        if (shouldRetry)
            window.autoRefreshPullRecords = setTimeout(loadRecords, 5000);
    }

    loadRecords();
}
$('#backBtn').click(function() {
    location.reload();
});