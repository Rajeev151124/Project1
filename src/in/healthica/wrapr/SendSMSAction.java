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

public class SendSMSAction extends Action  {
	static Utility util=Utility.getInstance();

    public ActionForward execute(ActionMapping mapping, ActionForm form, 
            javax.servlet.http.HttpServletRequest request, 
            javax.servlet.http.HttpServletResponse response) throws Exception {
    	
    	// Get JSON Request Body
    	String jsonResponse = request.getReader().lines().collect(Collectors.joining());
    	sendSMS(jsonResponse,response);
    	return null;
    }
    
    public static void sendSMS(String response,HttpServletResponse res) throws IOException{
    
    	// Map Request
    	ObjectMapper objectMapper = new ObjectMapper();
        JsonNode sms = objectMapper.readTree(response);
        
    	// Loop through records 
    	String mobile = sms.get("mobile").asText();
    	String template = sms.get("template").asText();
    	if(template!=null && template!="" && template.equals("user-link")) {
    		template = "1207170651314157700";
    	}
    	String otp = sms.get("otp").asText();
    	// TODO: send SMS through your gateway
    	String message = "Dear Customer " +otp+" is your verification code for Linking Care COntext with ABHA. Powered by CRANE GLOBAL SOLUTIONS LIMITED";
    	boolean flag = util.smsMethodABDM(mobile, message,template);
    	JsonObject jsonResponse = new JsonObject();
    	if(flag) {
	    	jsonResponse.addProperty("status", true);
			jsonResponse.addProperty("message", "success");
			res.setStatus(202);
    	}
    	else {
	    	jsonResponse.addProperty("status", false);
			jsonResponse.addProperty("message", "failure");
			res.setStatus(402);
    	}
		
		res.setContentType("application/json");
        PrintWriter out = res.getWriter();
        out.print(jsonResponse.toString());
        out.flush();
   }
}
