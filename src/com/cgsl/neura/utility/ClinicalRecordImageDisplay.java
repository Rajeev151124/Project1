package com.cgsl.neura.utility;

import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.StringReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

//import org.apache.xml.serialize.OutputFormat;
//import org.apache.xml.serialize.XMLSerializer;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
@SuppressWarnings({"unlikely-arg-type"})
public class ClinicalRecordImageDisplay {
	Utility util										=	Utility.getInstance();
	/*public String formatXML(String unformattedXml) {
	    try {
	        Document document = parseXmlFile(unformattedXml);
	        OutputFormat format = new OutputFormat(document);
	        format.setIndenting(true);
	        format.setIndent(3);
	        format.setOmitXMLDeclaration(true);
	        Writer out = new StringWriter();
	        XMLSerializer serializer = new XMLSerializer(out, format);
	        serializer.serialize(document);
	        return out.toString();
	    } catch (IOException e) {
	        throw new RuntimeException(e);
	    }
	}*/
	 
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
	
	//public static void main(String[] args) throws Exception {
	public String getAttachment(String transactionId) throws Exception{
		String file 		=	"";
		try{
			String responseString = "";
			String outputString = "";
			String wsURL = "http://form.this-tel.com/DocumentService.asmx";
			URL url = new URL(wsURL);
			URLConnection connection = url.openConnection();
			HttpURLConnection httpConn = (HttpURLConnection)connection;
			ByteArrayOutputStream bout = new ByteArrayOutputStream();
			String xmlInput =
					"<soap:Envelope xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xmlns:xsd=\"http://www.w3.org/2001/XMLSchema\" xmlns:soap=\"http://schemas.xmlsoap.org/soap/envelope/\">" +
							 "<soap:Body>"+
							 "<GetAttachments xmlns=\"http://ppod.fruits.dk/DocumentService\">"+
							 "<Ticket>"+"0919f4e9-1062-4bae-8375-6b8367231a0a"+"</Ticket>"+
							 "<TransactionID>"+transactionId+"</TransactionID>"+
							 "</GetAttachments>"+
							 "</soap:Body>"+
							 "</soap:Envelope>";
			byte[] buffer = new byte[xmlInput.length()];
			buffer = xmlInput.getBytes();
			bout.write(buffer);
			byte[] b = bout.toByteArray();
			String SOAPAction = "http://ppod.fruits.dk/DocumentService/GetAttachments";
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
			while ((responseString = in.readLine()) != null) {
				 outputString = outputString + responseString;
			 }
			//Write the SOAP message response to a String.
			ClinicalRecordImageDisplay getNewTransactions = new ClinicalRecordImageDisplay();
			Document document = getNewTransactions.parseXmlFile(outputString);
			NodeList nodeLst = document.getElementsByTagName("Attachment");
			
			if(nodeLst.getLength()>0){
				for(int s=0; s<nodeLst.getLength(); s++){
					Node firstPersonNode = nodeLst.item(s);
					if(firstPersonNode.getNodeType() == Node.ELEMENT_NODE){
						Element patEle = (Element)firstPersonNode;
						NodeList patNode = patEle.getElementsByTagName("File");
						Element nameElement =(Element)patNode.item(0);
						NodeList patList = nameElement.getChildNodes();
						if(patList.item(0)!=null && !patList.item(0).equals("")){
							file=((Node)patList.item(0)).getNodeValue();
						}else{
							file="No Attachment Found";
						}
					}
				}
			}else{
				file="No Attachment Found";
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		return file;
	}
	/*public static void main(String[] args) throws Exception {
		ClinicalRecordImageDisplay img=new ClinicalRecordImageDisplay();
		img.getAttachment("4688");
	}*/
}
