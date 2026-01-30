package in.healthica.wrapr;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.JsonObject;

public class PingAction extends DispatchAction{
	
    public static void ping(String response,HttpServletResponse res) throws IOException{
    	ObjectMapper objectMapper = new ObjectMapper();
        JsonNode ping = objectMapper.readTree(response);
        
		JsonObject jsonResponse = new JsonObject();
		jsonResponse.addProperty("status", true);
		jsonResponse.addProperty("message", ping.get("message").asText());
		res.setContentType("application/json");
		res.setStatus(202);

	    PrintWriter out = res.getWriter();
	    out.print(jsonResponse.toString());
	    out.flush();
	}
	
    public ActionForward execute(ActionMapping mapping, ActionForm form, 
            javax.servlet.http.HttpServletRequest request, 
            javax.servlet.http.HttpServletResponse response) throws Exception {
    	
    	// Get JSON Request Body
    	String jsonResponse = request.getReader().lines().collect(Collectors.joining());
    	ping(jsonResponse,response);
    	return null;
    }
    
}
