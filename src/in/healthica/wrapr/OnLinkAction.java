package in.healthica.wrapr;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import com.cgsl.neura.utility.Utility;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.JsonObject;

public class OnLinkAction extends Action {
	static Utility util=Utility.getInstance();
    public ActionForward execute(ActionMapping mapping, ActionForm form, 
            javax.servlet.http.HttpServletRequest request, 
            javax.servlet.http.HttpServletResponse response) throws Exception {
    	
    	// Get JSON Request Body
    	String jsonResponse = request.getReader().lines().collect(Collectors.joining());
    	onLinkRecord(jsonResponse,response);
    	return null;
    }
    
    public static boolean markLinked(String patientId, String recordId) {
    	// TODO: Mark Record Linekd 
    	// update labreport  set abhaLinked = true where patientId and record 
    	String recId = recordId.substring(2);
    	boolean flag= util.updateServiceRecord(patientId,recId);
       return flag;
    }
    public static boolean markImageLinked(String patientId, String recordId) {
    	// TODO: Mark Record Linekd 
    	String recId = recordId.substring(2);
    	boolean flag= util.updateEpisodeRecord(patientId,recId);
       return flag;
    }
    public static boolean markImmunizationLinked(String patientId, String recordId) {
    	// TODO: Mark Record Linekd 
    	String recId = recordId.substring(2);
    	boolean flag= util.updateImmunizationRecord(patientId,recId);
       return flag;
    }
    public static boolean markWellnessLinked(String patientId, String recordId) {
    	// TODO: Mark Record Linekd 
    	String recId = recordId.substring(2);
    	boolean flag= util.updateWellnessRecord(patientId,recId);
       return flag;
    }
    public static boolean buildOPConsultNoteRecord(String patientId, String recordId) {
    	// TODO: Mark Record Linekd 
    	String recId = recordId.substring(2);
    	boolean flag= util.updateOPConsultNoteRecord(patientId,recId);
       return flag;
    }
    public static boolean buildDSRecord(String patientId, String recordId) {
    	// TODO: Mark Record Linekd 
    	String recId = recordId.substring(2);
    	boolean flag= util.updateDSRecord(patientId,recId);
       return flag;
    }
    public static boolean buildPrescriptionRecord(String patientId, String recordId) {
    	// TODO: Mark Record Linekd 
    	String recId = recordId.substring(2);
    	boolean flag= util.updatePrescriptionRecord(patientId,recId);
       return flag;
    }
    public static boolean buildInvoiceRecord(String patientId, String recordId) {
    	// TODO: Mark Record Linekd 
    	String recId = recordId.substring(2);
    	boolean flag= util.updateInvoiceRecord(patientId,recId);
       return flag;
    }
    public static void onLinkRecord(String response,HttpServletResponse res) throws IOException{
    
    	// Map Request
    	ObjectMapper objectMapper = new ObjectMapper();
        JsonNode onlink = objectMapper.readTree(response);
        boolean flag =false;
    	// Loop through records 
    	JsonNode records = onlink.get("records");
    	String patientId = onlink.get("patientId").asText();
    	if (records.isArray()){
    		for(JsonNode record : records){
    			String recordId = record.asText();
    	    	// Mark linked flag
    			 if (recordId.startsWith("DG")) {
    			   flag = markLinked(patientId, recordId);
    			 }else if(recordId.startsWith("HD")) {
    			   flag = markImageLinked(patientId, recordId);
    			 }else if(recordId.startsWith("IM")) {
      			   flag = markImmunizationLinked(patientId, recordId);
      			 }else if(recordId.startsWith("CN")) {//op consult note
      				flag = buildOPConsultNoteRecord(patientId, recordId);
      	        }else if(recordId.startsWith("DS")) {//discharge summry
      	          flag = buildDSRecord(patientId, recordId);
      	        }else if(recordId.startsWith("PS")) {//prescription
      	        	flag = buildPrescriptionRecord(patientId, recordId);
      	        }else if(recordId.startsWith("IV")) {//inovice bill
      	           flag = buildInvoiceRecord(patientId, recordId);
      	        }else if(recordId.startsWith("WR")) {//wellness
      	           flag = markWellnessLinked(patientId, recordId);
      	        }
    		}
    	}
    	
   		JsonObject jsonResponse = new JsonObject();
   		if(flag) {
   			jsonResponse.addProperty("status", true);
   			jsonResponse.addProperty("message", "success");
   			res.setContentType("application/json");
   			res.setStatus(202);
   		}else {
   			jsonResponse.addProperty("status", false);
   			jsonResponse.addProperty("message", "failure");
   			res.setContentType("application/json");
   			res.setStatus(402);
   		}
		
        PrintWriter out = res.getWriter();
        out.print(jsonResponse.toString());
        out.flush();
   }
}
