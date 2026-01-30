var labparams = [];

const loadDiagonsticForm = async () => {
    labparams = [];

    var testEngine = new Bloodhound({
        datumTokenizer: Bloodhound.tokenizers.obj.whitespace('name'),
        queryTokenizer: Bloodhound.tokenizers.whitespace,
        remote: {
            url: healthicaURL + 'lab/search/%QUERY',
            wildcard: '%QUERY'
        },
        prepare: function(query, settings) {
            settings.headers = {
                'Authorization':  'Bearer ' + sessionStorage.getItem('token')
            };
            return settings;
        }
    });



    $('.lab-typeahead').typeahead(
        {
            hint: true,
            highlight: true,
            minLength: 1
        },
        {
            name: 'tests',
            display: 'displayText',
            source: testEngine,
            templates: {
                suggestion: function(data) {
                    return '<div><small>' + data.name + '</strong></small></div>';
                }
            }
        }
    );

    $('.lab-typeahead').bind('typeahead:select', function(ev, suggestion) {
        addTestFields(suggestion);
    });

    $("#save-testllab").on('click', async(e) => {
        const record = getTestParam();
        if (record === false) return;
        record.want_link = $("#do-link-abha")[0].checked;
        uplaodRecord(record, 'DiagnosticReport');
    });
}


function delTestFields(e)
{
    for (let i = 0; i < labparams.length; i++)
        labparams[i].value = $("#labparam-"+i).val();

    const id = e.currentTarget.attributes['data-id'].value;
    popAtIndex(labparams, parseInt(id));
    loadTestFields();
}

function addTestFields(test)
{
    var newParams = [];
    for (let i = 0; i < test.params.length; i++)
    {
        const param = test.params[i];
        newParams.push({
            name: param.name,
            datatype:  param.datatype,
            unit: param.unit,
            greaterthan: param.greaterthan,
            lessthan: param.lessthan,
            applicableto: param.applicableto,
            valuelist: param.valuelist,
            value: ''
        });
    }

    for (let i = 0; i < labparams.length; i++)
        labparams[i].value = $("#labparam-"+i).val();

    labparams.push(...newParams);
    loadTestFields();
}

function loadTestFields()
{
    var html = '';
    for (let i = 0; i < labparams.length; i++) {
        const test = labparams[i];
        if (test.applicableto == 'M') comment = 'Male';
        else if (test.applicableto == 'F') comment = 'Female';
        else comment = '';

        if (test.greaterthan == null && test.lessthan !== null)
            comment += ' > ' + test.lessthan;

        else if (test.greaterthan != null && test.lessthan == null)
            comment += ' < ' + test.greaterthan

        else if (test.greaterthan != null && test.lessthan != null)
            comment += ' ' +test.lessthan + ' - ' + test.greaterthan;
        
        html += `<tr><td>`+(i+1)+`</td>
        <td>`+test.name+`</td>
        <td><input type="text" value="`+(test?.value !== undefined ? test.value : '')+`" id="labparam-`+i+`" class="input-block-level"></td>
        <td>`+(test?.unit == undefined ? '' : test.unit)+`</td>
        <td>`+comment+`</td>
        <td class="labparam-del-btn" data-id="`+i+`"><button class="btn btn-danger"><i class="icon-trash mt-3px icon-white"></i></button></td>
        </tr>`;
    }
    $("#observation-table").html(html);
    $(".labparam-del-btn").unbind('click', delTestFields).on('click', delTestFields);
}


async function uplaodRecord(record, hitype)
{
//    toggleUpload('Uploading...');
	const records = [
		{
			id: document.getElementById("serRenID").value,
			title: document.getElementById("matDesc").value,
		}
	]
    const patient = {
        id: document.getElementById("patientId").InnerHTML,
        name: document.getElementById("patName").InnerHTML,
        gender: document.getElementById("gender").InnerHTML,
        birthYear: document.getElementById("FullYear").value,
        abhaAddress: document.getElementById("abhaAddress").InnerHTML,
        abhaNumber: document.getElementById("abhaNumber").InnerHTML
    }
    const link = await wrapr.linkRecord('Records for '+formatDate(new Date()), patient, records, hitype);
    
    if (link.status === false) {

        return;
    }
}