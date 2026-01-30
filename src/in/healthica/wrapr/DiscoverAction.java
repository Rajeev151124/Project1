package in.healthica.wrapr;

import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import com.cgsl.neura.bean.ABDMVitalsTbl;
import com.cgsl.neura.bean.DischargeSummaryNewTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.PatientClinicalImagesTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.PatientPrescribeDrugsTbl;
import com.cgsl.neura.bean.PediatricImmunizationItemTbl;
import com.cgsl.neura.bean.PharmacyStockIssueHeaderTbl;
import com.cgsl.neura.utility.Utility;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

public class DiscoverAction extends Action {
    static Utility util = Utility.getInstance();

    public ActionForward execute(ActionMapping mapping, ActionForm form,
                                 javax.servlet.http.HttpServletRequest request,
                                 javax.servlet.http.HttpServletResponse response) throws Exception {

        // Get JSON Request Body
        String jsonResponse = request.getReader().lines().collect(Collectors.joining());
        discoverPatient(jsonResponse, response);
        return null;
    }

    public static String findByABHANumber(String abhano) {
        // TODO: DB CALL
        PatientDetailsTbl pdt = (PatientDetailsTbl) util.getObject("PatientDetailsTbl", "abhaNumber", abhano, 0, 0l);

        if (pdt != null && pdt.getPatientId() != null)
            return pdt.getPatientId();
        else return "";
    }

    public static String findByABHAAddress(String abhaAddr) {
        // TODO: DB CALL
        PatientDetailsTbl pdt = (PatientDetailsTbl) util.getObject("PatientDetailsTbl", "abhaAddress", abhaAddr, 0, 0l);

        if (pdt != null && pdt.getPatientId() != null)
            return pdt.getPatientId();
        else return "";
    }

    public static String findByDemographics(String mobile, String name, String gender, Integer birthYear) {
        // TODO: DB CALL
        // 1. search all patients with mobile
        // 2. elimiante by gender
        // 2. eliminate by name
        // 3. eliminate by age
        ArrayList<PatientDetailsTbl> list = new ArrayList<PatientDetailsTbl>();
        String patientId = "";
        list = util.getPatientData(mobile, name, gender, birthYear);
        if (list != null && list.size() > 0) {
            for (PatientDetailsTbl p : list) {
                patientId = p.getPatientId();
            }
        }
        //	if (mobile == "8272905341") return "AA00003";
        if (patientId != null && !patientId.equals(""))
            return patientId;
        else return "";
    }


    public static List<RecordEntry> findRecords(String patientId) {
        // TODO: DB CALL
        List<RecordEntry> records = new ArrayList<>();
        ArrayList<String> duplicates = new ArrayList<String>();
        // diagnostic
        ArrayList<EpisodeServiceRenderedTbl> list = new ArrayList<EpisodeServiceRenderedTbl>();
        list = util.getLabData(patientId);
        if (list != null && list.size() > 0) { // cancle  services
            for (EpisodeServiceRenderedTbl l : list) {
                // here add condition . ok

                if (l.getServiceRenderedId() != null && !l.getServiceRenderedId().equals(""))
                    records.add(new RecordEntry("DG" + l.getServiceRenderedId().toString(), l.getMsMatServiceHeaderSpTbl().getMaterialDesc(), l.getGeneratedTime()));
            }
        }
        ArrayList<EpisodeServiceRenderedTbl> radList = new ArrayList<EpisodeServiceRenderedTbl>();
        radList = util.getRadData(patientId);
        if (radList != null && radList.size() > 0) { // cancle  services
            for (EpisodeServiceRenderedTbl l : radList) {
                // here add condition . ok
                if (l.getServiceRenderedId() != null && !l.getServiceRenderedId().equals(""))
                    records.add(new RecordEntry("DG" + l.getServiceRenderedId().toString(), l.getMsMatServiceHeaderSpTbl().getMaterialDesc(), l.getGeneratedTime()));
            }
        }
        // healthrecord
        ArrayList<PatientClinicalImagesTbl> fetchClinicalImageCountList = null;
        ArrayList<EpisodeDetailsTbl> list1 = new ArrayList<EpisodeDetailsTbl>();
        list1 = util.tableDetails("EpisodeDetailsTbl", "patientDetailsTbl.patientId", patientId);

        if (list1 != null && list1.size() > 0) {
            duplicates = new ArrayList<String>();
            for (EpisodeDetailsTbl l : list1) {
                String episodeId = l.getEpisodeId();
                fetchClinicalImageCountList = util.getHealthDocumentList(episodeId);
                if (!duplicates.contains(l.getEpisodeId())) duplicates.add(l.getEpisodeId());
                else continue;
                //Checking if the health documents are uploaded.
                if (fetchClinicalImageCountList.size() > 0) {
                    // Based on the episode, we need to display the documents.like OP /IP
                    if (l.getEpisodeId() != null && !l.getEpisodeId().equals("")) {
                        if (episodeId.startsWith("OP"))
                            records.add(new RecordEntry("HD" + l.getEpisodeId().toString(), "Documents for OP", l.getGeneratedTime()));
                        else if (episodeId.startsWith("IP"))
                            records.add(new RecordEntry("HD" + l.getEpisodeId().toString(), "Documents for IP", l.getGeneratedTime()));
                        else if (episodeId.startsWith("HC"))
                            records.add(new RecordEntry("HD" + l.getEpisodeId().toString(), "Documents for HC", l.getGeneratedTime()));
                        else if (episodeId.startsWith("DC"))
                            records.add(new RecordEntry("HD" + l.getEpisodeId().toString(), "Documents for DC", l.getGeneratedTime()));
                        else if (episodeId.startsWith("PR"))
                            records.add(new RecordEntry("HD" + l.getEpisodeId().toString(), "Documents for PR", l.getGeneratedTime()));
                        else if (episodeId.startsWith("ER"))
                            records.add(new RecordEntry("HD" + l.getEpisodeId().toString(), "Documents for ER", l.getGeneratedTime()));
                        else if (episodeId.startsWith("RT"))
                            records.add(new RecordEntry("HD" + l.getEpisodeId().toString(), "Documents for RT", l.getGeneratedTime()));
                    }
                }
            }
        }

        //op consult note .. //  after sign off
        ArrayList<EpisodeDetailsTbl> opNoteList = new ArrayList<EpisodeDetailsTbl>();
        opNoteList = util.tableDetails("EpisodeDetailsTbl", "patientDetailsTbl.patientId", patientId);
        if (opNoteList != null && opNoteList.size() > 0) {
            duplicates = new ArrayList<String>();
            for (EpisodeDetailsTbl l : list1) {
                if (!duplicates.contains(l.getEpisodeId())) duplicates.add(l.getEpisodeId());
                else continue;
                String episodeId = l.getEpisodeId();
                if (l.getEpisodeId() != null && !l.getEpisodeId().equals("")) {
                    if (episodeId.startsWith("OP") && l.getSignOfTime() != null)
                        records.add(new RecordEntry("CN" + l.getEpisodeId().toString(), "Consult Note for OP", l.getGeneratedTime()));
                    else if (episodeId.startsWith("HC") && l.getSignOfTime() != null)
                        records.add(new RecordEntry("CN" + l.getEpisodeId().toString(), "Consult Note for HC", l.getGeneratedTime()));
                    else if (episodeId.startsWith("PR") && l.getSignOfTime() != null)
                        records.add(new RecordEntry("CN" + l.getEpisodeId().toString(), "Consult Note for PR", l.getGeneratedTime()));
                }
            }
        }
        // Discharge summary
        ArrayList<DischargeSummaryNewTbl> list4 = new ArrayList<DischargeSummaryNewTbl>();

        list4 = util.tableDetails("DischargeSummaryNewTbl", "patientDetailsTbl.patientId", patientId);
        if (list4 != null && list4.size() > 0) {
            duplicates = new ArrayList<String>();
            for (DischargeSummaryNewTbl l : list4) {
                if (!duplicates.contains(l.getEpisodeDetailsTbl().getEpisodeId()))
                    duplicates.add(l.getEpisodeDetailsTbl().getEpisodeId());
                else continue;
                if (l.getEpisodeDetailsTbl() != null && l.getEpisodeDetailsTbl().getEpisodeId() != null && !l.getEpisodeDetailsTbl().getEpisodeId().equals(""))
                    records.add(new RecordEntry("DS" + l.getEpisodeDetailsTbl().getEpisodeId().toString(), "Discharge Summary", l.getGeneratedTime()));
            }
        }

        //prescription
        ArrayList<PatientPrescribeDrugsTbl> pList = util.tableDetailsWithTwoColumns("PatientPrescribeDrugsTbl", "patientDetailsTbl.patientId", patientId, "isDeleted", "0");
        ArrayList<EpisodeServiceRenderedTbl> eList = util.getEpiMedListByMatGrpPatId(patientId);
        if (pList != null && pList.size() > 0) {
            duplicates = new ArrayList<String>();
            for (PatientPrescribeDrugsTbl l : pList) {
                if (!duplicates.contains(l.getEpisodeDetailsTbl().getEpisodeId()))
                    duplicates.add(l.getEpisodeDetailsTbl().getEpisodeId());
                else continue;
                if (l.getEpisodeDetailsTbl() != null && l.getEpisodeDetailsTbl().getEpisodeId() != null && !l.getEpisodeDetailsTbl().getEpisodeId().equals(""))
                    // need to check
                    records.add(new RecordEntry("PS" + l.getEpisodeDetailsTbl().getEpisodeId().toString(), "Prescription", l.getGeneratedTime()));
            }
        }
        if (eList != null && eList.size() > 0) {
            duplicates = new ArrayList<String>();
            for (EpisodeServiceRenderedTbl l : eList) {
                if (!duplicates.contains(l.getEpisodeDetailsTbl().getEpisodeId()))
                    duplicates.add(l.getEpisodeDetailsTbl().getEpisodeId());
                else continue;
                if (l.getEpisodeDetailsTbl() != null && l.getEpisodeDetailsTbl().getEpisodeId() != null && !l.getEpisodeDetailsTbl().getEpisodeId().equals(""))
                    // need to check
                    records.add(new RecordEntry("PS" + l.getEpisodeDetailsTbl().getEpisodeId().toString(), "Prescription", l.getGeneratedTime()));
            }
        }
        //invoice
        ArrayList<PharmacyStockIssueHeaderTbl> list5 = new ArrayList<PharmacyStockIssueHeaderTbl>();
        list5 = util.tableDetails("PharmacyStockIssueHeaderTbl", "patientDetailsTbl.patientId", patientId);
        if (list5 != null && list5.size() > 0) {
            duplicates = new ArrayList<String>();
            for (PharmacyStockIssueHeaderTbl l : list5) {
                if (!duplicates.contains(l.getEpisodeDetailsTbl().getEpisodeId()))
                    duplicates.add(l.getEpisodeDetailsTbl().getEpisodeId());
                else continue;
                if (l.getEpisodeDetailsTbl() != null && l.getEpisodeDetailsTbl().getEpisodeId() != null && !l.getEpisodeDetailsTbl().getEpisodeId().equals(""))
                    records.add(new RecordEntry("IV" + l.getEpisodeDetailsTbl().getEpisodeId().toString(), "Invoice", l.getGeneratedTime()));
            }
        }
        //wellness
        ArrayList<ABDMVitalsTbl> list6 = new ArrayList<ABDMVitalsTbl>();
        list6 = util.tableDetails("ABDMVitalsTbl", "patientDetailsTbl.patientId", patientId);
        if (list6 != null && list6.size() > 0) {
            duplicates = new ArrayList<String>();
            for (ABDMVitalsTbl l : list6) {
                if (!duplicates.contains(l.getEpisodeDetailsTbl().getEpisodeId()))
                    duplicates.add(l.getEpisodeDetailsTbl().getEpisodeId());
                else continue;
                if (l.getEpisodeDetailsTbl() != null && l.getEpisodeDetailsTbl().getEpisodeId() != null && !l.getEpisodeDetailsTbl().getEpisodeId().equals(""))
                    records.add(new RecordEntry("WR" + l.getEpisodeDetailsTbl().getEpisodeId().toString(), "Wellness", l.getGeneratedTime()));
            }
        }
        
        // Immunization record
        ArrayList<PediatricImmunizationItemTbl> list2 = new ArrayList<PediatricImmunizationItemTbl>();
        list2 = util.tableDetails("PediatricImmunizationItemTbl", "patientDetailsTbl.patientId", patientId);
        if (list2 != null && list2.size() > 0) {
            records.add(new RecordEntry("IM" + patientId, "Immunization Card", new Date()));
        }
        
        // sort according to timestamp
        records.sort(Comparator.comparing(RecordEntry::getTimestamp).reversed());
        
        // remove the timestamp feild
        records.forEach(record -> record.setTimestamp(null));
        
        return records;
    }

    public static void discoverPatient(String response, HttpServletResponse res) throws IOException {

        // Map Request
        ObjectMapper objectMapper = new ObjectMapper();
        JsonNode discover = objectMapper.readTree(response);
        String matchedBy = "NONE";
        String patientId = "";
        JsonObject jsonResponse = new JsonObject();
        res.setContentType("application/json");

        // Find patient by ABHA Number
        patientId = findByABHANumber(discover.get("abhaNumber").asText());
        if (patientId.length() > 0) matchedBy = "NDHM_HEALTH_NUMBER";

        // Find patient by ABHA Address
        if (patientId.length() == 0) {
            patientId = findByABHAAddress(discover.get("abhaAddress").asText());
            if (patientId.length() > 0) matchedBy = "HEALTH_ID";
        }

        // Find patient by mobile + gender + (first 2 chars name) + dob +/- 2
        if (patientId.length() == 0) {
            String name = discover.get("name").asText();
            name = name.toUpperCase();
            patientId = findByDemographics(
                    discover.get("mobile").asText(),
                    name,
                    discover.get("gender").asText(),
                    discover.get("yearOfBirth").asInt());
            if (patientId.length() > 0) matchedBy = "MOBILE";
        }

        if (patientId.length() == 0) {
            // No patient found
            jsonResponse.addProperty("status", false);
            jsonResponse.addProperty("message", "No patient found");
            res.setStatus(404);
            PrintWriter out = res.getWriter();
            out.print(jsonResponse.toString());
            out.flush();
            return;
        }

        // Find records of patient
        List<RecordEntry> records = findRecords(patientId);
        if (records.size() == 0) {
            jsonResponse.addProperty("status", false);
            jsonResponse.addProperty("message", "No record found");
            res.setStatus(404);
            PrintWriter out = res.getWriter();
            out.print(jsonResponse.toString());
            out.flush();
            return;
        }

        // Build response body
        jsonResponse.addProperty("status", true);
        jsonResponse.addProperty("patientId", patientId);
        jsonResponse.addProperty("matchedBy", matchedBy);
        jsonResponse.addProperty("title", "Records for " + discover.get("name").asText());
        JsonArray jsonArray = new JsonArray();
        Gson gson = new Gson();
        for (RecordEntry record : records) {
            jsonArray.add(gson.toJsonTree(record));
        }
        jsonResponse.add("records", jsonArray);
        res.setStatus(202);
        PrintWriter out = res.getWriter();
        out.print(jsonResponse.toString());
        out.flush();
    }

}
