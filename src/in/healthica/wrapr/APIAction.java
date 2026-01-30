package in.healthica.wrapr;
import com.cgsl.neura.utility.PropertiesCache;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonObject;

import org.apache.log4j.Logger;
import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.PrintWriter;

public class APIAction  extends DispatchAction {
	org.apache.log4j.Logger log				=	Logger.getLogger(APIAction.class);

    public ActionForward refreshToken(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
        PropertiesCache props = PropertiesCache.getInstance();
        
        JsonObject authData = WrapR.login(
        		props.getProperty("wrapr_baseURL"),
        		props.getProperty("wrapr_clientId"),
        		props.getProperty("wrapr_clientSecret"), 
        		props.getProperty("wrapr_hfr"),  // TODO: Make the HFR Id dynamic
        		"*"
        );
        
        response.setContentType("application/json");
        
        PrintWriter out = response.getWriter();
        out.print(authData.toString());
        out.flush();

        return null;
    }
}
