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

public class ShareProfileAction extends Action {
	static Utility util=Utility.getInstance();
    @Override
    public ActionForward execute(ActionMapping mapping, ActionForm form, 
            javax.servlet.http.HttpServletRequest request, 
            javax.servlet.http.HttpServletResponse response) throws Exception {
    	
    	// Get JSON Request Body
    	String jsonResponse = request.getReader().lines().collect(Collectors.joining());
    	saveShareProfile(jsonResponse,response);
    	return null;
    }
    
    public static void saveShareProfile(String response,HttpServletResponse res) throws IOException{
    	
    	ObjectMapper objectMapper = new ObjectMapper();
        JsonNode jsonNode = objectMapper.readTree(response);
        
        // Get current server time.
        long serverTime 					=	System.currentTimeMillis(); 
		java.util.Date resultdate 			=	new java.util.Date(serverTime);
		
        // Map the JSON response to a Java object (User)
        ABDMSharedProfileDetailsTbl shareProfile = new ABDMSharedProfileDetailsTbl();
        shareProfile.setClientId(jsonNode.get("client").asText());
        shareProfile.setFacilityId(jsonNode.get("facilityId").asText());
        shareProfile.setAbhaAddress(jsonNode.get("abhaAddress").asText());
        shareProfile.setAbhaNumber(jsonNode.get("abhaNumber").asText());
        shareProfile.setName(jsonNode.get("name").asText());
        shareProfile.setLatitude(jsonNode.get("latitude").asDouble());
        shareProfile.setLongitude(jsonNode.get("longitude").asDouble());
        shareProfile.setGender(jsonNode.get("gender").asText());
        shareProfile.setDob(jsonNode.get("dob").asText());
        shareProfile.setMobile(jsonNode.get("mobile").asText());
          
        JsonNode address = jsonNode.get("address");
        shareProfile.setLine(address.get("line").asText());
        shareProfile.setDistrict(address.get("district").asText());
        shareProfile.setState(address.get("state").asText());
        shareProfile.setPincode(address.get("pincode").asText());
        
        // Generate token and save
        long tokenNo = util.getTokenNum();
        int tokenNum = (int)tokenNo;
        shareProfile.setTokenNo(tokenNum);
        shareProfile.setGeneratedDate(resultdate);
        boolean flag = util.save(shareProfile);

        // Build response body
   		JsonObject jsonResponse = new JsonObject();
		jsonResponse.addProperty("status", flag);
		jsonResponse.addProperty("token", String.valueOf(tokenNum));
		res.setContentType("application/json");
		res.setStatus(flag ? 202 : 404);
        PrintWriter out = res.getWriter();
        out.print(jsonResponse.toString());
        out.flush();
    }
}
