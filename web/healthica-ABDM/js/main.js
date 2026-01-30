const BASE_URI = "/NEURA6";
const healthicaURL = "https://api.hltd.in/sys/";

function loadProfilePage()
{
    $(".record-entry .profile-record-view").unbind().on('click', async(e) => {
        const mrid = e.delegateTarget.parentElement.parentElement.attributes['data-id'].value;
        const result = await system.fetchRecord(mrid);
        if (result.status === true) 
        {
            const html = Dacha(result);
            $("#record-data").html(html)
            $("#recordViewModal").modal('show');
        }
    });
}