package com.cgsl.neura.utility;

import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.StringReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Properties;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.w3c.dom.Document;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

import com.google.gson.JsonArray;
import com.google.gson.JsonParser;
@SuppressWarnings({"unlikely-arg-type"})

public class DrugInteraction {
	Utility util										=	Utility.getInstance();
	
	public Document parseXmlFile(String in) {
	    try {
	        DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
	        DocumentBuilder db = dbf.newDocumentBuilder();
	        InputSource is = new InputSource(new StringReader(in));
	        return db.parse(is);
	    } catch (ParserConfigurationException e) {
	        throw new RuntimeException(e);
	    } catch (SAXException e) {
	        throw new RuntimeException(e);
	    } catch (IOException e) {
	        throw new RuntimeException(e);
	    }
	}
	
	public String getDrugInteraction(String drugs) throws Exception{
		String responseString = "";
		try{
			JsonParser parser	=	new JsonParser();
			String jsonDrug 		= 	drugs;
			Object obj 			= 	parser.parse(jsonDrug);
			JsonArray array 	= 	(JsonArray)obj;
			String str="";
			for(int j=0;j<array.size();j++){
				int loop=j+1;
				str=str+"<Drug"+loop+">"+util.getGenericIdFromMaterialId(Integer.parseInt(array.get(j).toString().replace("\"", "")))+"</Drug"+loop+">";
			}
			String outputString = "";
			Properties property  = new Properties(); 
			InputStream inStream = Thread.currentThread().getContextClassLoader().getResourceAsStream("MailProperties.properties");
			try {     
				property.load(inStream);   
			} catch (IOException e) {    
					e.printStackTrace();    
			}
			String wsURL = property.getProperty("medClikUrl");
			URL url = new URL(wsURL);
			URLConnection connection = url.openConnection();
			connection.setAllowUserInteraction(true);
			HttpURLConnection httpConn = (HttpURLConnection)connection;
			ByteArrayOutputStream bout = new ByteArrayOutputStream();
			String xmlInput =
				    "<soap:Envelope xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xmlns:xsd=\"http://www.w3.org/2001/XMLSchema\" xmlns:soap=\"http://schemas.xmlsoap.org/soap/envelope/\">" +
				    "<soap:Body>"+
			 		"<getDrugInteraction xmlns=\"http://tempuri.org/\">"+str+
			 		"</getDrugInteraction >"+
			 		"</soap:Body>"+
			 		"</soap:Envelope>";
			byte[] buffer = new byte[xmlInput.length()];
			buffer = xmlInput.getBytes();
			bout.write(buffer);
			byte[] b = bout.toByteArray();
			String SOAPAction = "http://tempuri.org/getDrugInteraction";
			// Set the appropriate HTTP parameters.
			httpConn.setRequestProperty("Content-Length",String.valueOf(b.length));
			httpConn.setRequestProperty("Content-Type", "text/xml; charset=utf-8");
			httpConn.setRequestProperty("SOAPAction", SOAPAction);
			httpConn.setRequestMethod("POST");
			httpConn.setDoOutput(true);
			httpConn.setDoInput(true);
			OutputStream out = httpConn.getOutputStream();
			//Write the content of the request to the outputstream of the HTTP Connection.
			out.write(b);
			out.close();
			//Ready with sending the request.
			//Read the response.
			InputStreamReader isr =new InputStreamReader(httpConn.getInputStream());
			BufferedReader in = new BufferedReader(isr);
			//Write the SOAP message response to a String.
			while ((responseString = in.readLine()) != null) {
				outputString = outputString + responseString;
			}
			DrugInteraction getNewTransactions = new DrugInteraction();
			Document document = getNewTransactions.parseXmlFile(outputString);
			NodeList nodeLst = document.getElementsByTagName("getDrugInteractionResult");
			if(nodeLst.item(0)!=null && !nodeLst.item(0).equals("")){
				responseString=nodeLst.item(0).getTextContent();
			}
		}catch(Exception e){
			e.printStackTrace();
			responseString="Drug Interaction Failed";
		}
		return responseString;
	}
}
