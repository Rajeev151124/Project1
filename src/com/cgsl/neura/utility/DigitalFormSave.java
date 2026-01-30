package com.cgsl.neura.utility;

public class DigitalFormSave {
/*	Utility util=Utility.getInstance();
	//format the XML in your String
	public String formatXML(String unformattedXml) {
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
	}
		 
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
		
	public static String getFormName(String formNumber){
		String formName="";
		try{
			// TODO Auto-generated method stub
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
					 "<GetFormName xmlns=\"http://ppod.fruits.dk/DocumentService\">"+
					 "<Ticket>"+"0919f4e9-1062-4bae-8375-6b8367231a0a"+"</Ticket>"+
					 "<TransactionID>"+formNumber+"</TransactionID>"+
					 "</GetFormName>"+
					 "</soap:Body>"+
					 "</soap:Envelope>";
			 byte[] buffer = new byte[xmlInput.length()];
			 buffer = xmlInput.getBytes();
			 bout.write(buffer);
			 byte[] b = bout.toByteArray();
			 String SOAPAction = "http://ppod.fruits.dk/DocumentService/GetFormName";
			 // Set the appropriate HTTP parameters.
			 httpConn.setRequestProperty("Content-Length", String.valueOf(b.length));
			 httpConn.setRequestProperty("Content-Type", "text/xml; charset=utf-8");
			 httpConn.setRequestProperty("SOAPAction", SOAPAction);
			 httpConn.setRequestMethod("POST");
			 httpConn.setDoOutput(true);
			 httpConn.setDoInput(true);
			 OutputStream out = httpConn.getOutputStream();
			 //Write the content of the request to the outputstream of the HTTP Connection.
			 out.write(b);
			 out.close();
			 InputStreamReader isr = new InputStreamReader(httpConn.getInputStream());
			 BufferedReader in = new BufferedReader(isr);
			 //Write the SOAP message response to a String.
			 while ((responseString = in.readLine()) != null) {
				 outputString = outputString + responseString;
			 }
			 DigitalFormSave getNewTransactions = new DigitalFormSave();
			 //String formattedSOAPResponse = getNewTransactions.formatXML(outputString);
			 
			 //Parse the String output to a org.w3c.dom.Document and be able to reach every node with the org.w3c.dom API.
			 Document document = getNewTransactions.parseXmlFile(outputString);
			 NodeList nodeLst = document.getElementsByTagName("GetFormNameResult");
			String transactionResult = nodeLst.item(0).getTextContent();
			 formName=transactionResult;
			 
		}catch(Exception e){
			e.printStackTrace();
		}
		 return formName;
	}
		
	public static void getRenderedPDF(String formNumber){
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
		 		"<GetRenderedPDF xmlns=\"http://ppod.fruits.dk/DocumentService\">"+
		 		"<Ticket>"+"0919f4e9-1062-4bae-8375-6b8367231a0a"+"</Ticket>"+
		 		"<TransactionID>"+formNumber+"</TransactionID>"+
		 		"</GetRenderedPDF>"+
		 		"</soap:Body>"+
		 		"</soap:Envelope>";
			 
			 byte[] buffer = new byte[xmlInput.length()];
			 buffer = xmlInput.getBytes();
			 bout.write(buffer);
			 byte[] b = bout.toByteArray();
			 String SOAPAction = "http://ppod.fruits.dk/DocumentService/GetRenderedPDF";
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
			 InputStreamReader isr = new InputStreamReader(httpConn.getInputStream());
			 BufferedReader in = new BufferedReader(isr);
			 //Write the SOAP message response to a String.
			 while ((responseString = in.readLine()) != null) {
				 outputString = outputString + responseString;
			 }
			 DigitalFormSave getNewTransactions = new DigitalFormSave();
			 String formattedSOAPResponse = getNewTransactions.formatXML(outputString);
			 
		}catch(Exception e){
			e.printStackTrace();
		}
	}
	public static boolean savePatientReportXml(String formNumber){
		 boolean parseFlag = false;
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
		 		"<GetXML xmlns=\"http://ppod.fruits.dk/DocumentService\">"+
		 		"<Ticket>"+"0919f4e9-1062-4bae-8375-6b8367231a0a"+"</Ticket>"+
		 		"<TransactionID>"+formNumber+"</TransactionID>"+
		 		"</GetXML>"+
		 		"</soap:Body>"+
		 		"</soap:Envelope>";
			 
			 byte[] buffer = new byte[xmlInput.length()];
			 buffer = xmlInput.getBytes();
			 bout.write(buffer);
			 byte[] b = bout.toByteArray();
			 String SOAPAction = "http://ppod.fruits.dk/DocumentService/GetXML";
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
			 InputStreamReader isr = new InputStreamReader(httpConn.getInputStream());
			 BufferedReader in = new BufferedReader(isr);
			 //Write the SOAP message response to a String.
			 while ((responseString = in.readLine()) != null) {
				 outputString = outputString + responseString;
			 }
			 DigitalFormSave getNewTransactions = new DigitalFormSave();
			 //String formattedSOAPResponse = getNewTransactions.formatXML(outputString);
			 Document document = getNewTransactions.parseXmlFile(outputString);
			 NodeList nodeLst = document.getElementsByTagName("GetXMLResult");
			 String transactionResult = nodeLst.item(0).getTextContent();
			String formattedResponse = getNewTransactions.formatXML(transactionResult);
			
			 Document doc = getNewTransactions.parseXmlFile(transactionResult);
			 //log.info ("Root element of the doc is " + doc.getDocumentElement().getNodeName());
				try{
					Session session = HibernateUtil.getSessionFactory().getCurrentSession();
					session.beginTransaction();
					doc.getDocumentElement().normalize();
					NodeList listOfPersons = doc.getElementsByTagName("Page");
					for(int s=0; s<listOfPersons.getLength(); s++){
						PatientClinicalRecordTbl cl	=	new PatientClinicalRecordTbl();
						Node firstPersonNode = listOfPersons.item(s);
						SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
						String pageId=formNumber;//listOfPersons.item(s).getAttributes().getNamedItem("PageID").getNodeValue();
						String createdTime=listOfPersons.item(s).getAttributes().getNamedItem("CreationTime").getNodeValue();
						String penStartTime=listOfPersons.item(s).getAttributes().getNamedItem("PenStartTime").getNodeValue();
						String penId=listOfPersons.item(s).getAttributes().getNamedItem("PenID").getNodeValue();
						
						cl.setPageId(pageId);
						cl.setPenId(penId);
						cl.setPageStartTime(sdf.parse(penStartTime));
						cl.setGeneratedDate(sdf.parse(createdTime));
						if(firstPersonNode.getNodeType() == Node.ELEMENT_NODE){
							Element patEle = (Element)firstPersonNode;
							NodeList patNode = patEle.getElementsByTagName("PatientID");
							Element nameElement =(Element)patNode.item(0);
							NodeList patList = nameElement.getChildNodes();
							String patname="";
							if(patList.item(0)!=null && !patList.item(0).equals("")){
								patname=((Node)patList.item(0)).getNodeValue();
							}
							patname="REGN"+patname;
							List patCheckList=session.createQuery("from PatientDetailsTbl where patientId='"+patname+"'").list();
							if(patCheckList.size()>0){
								PatientDetailsTbl pat	=new PatientDetailsTbl();
								pat.setPatientId(patname);
								cl.setPatientDetailsTbl(pat);
								cl.setDigPatientId(patname);
								
								NodeList epdList = patEle.getElementsByTagName("EpisodeID");
								Element epdElement =(Element)epdList.item(0);
								NodeList textLNList = epdElement.getChildNodes();
								String epdId= "";
								EpisodeDetailsTbl ep=new EpisodeDetailsTbl();
								if(textLNList.item(0)!=null && !textLNList.item(0).equals("")){
									epdId= ((Node)textLNList.item(0)).getNodeValue();
								}
								String epdType=(String)session.createQuery("select episodeType from EpisodeDetailsTbl where patientDetailsTbl.patientId='"+patname+"' and status='open'").uniqueResult();
								if(epdType.equalsIgnoreCase("opd")){
									epdId="OPED"+epdId;
								}else if(epdType.equalsIgnoreCase("ipd")){
									epdId="IPED"+epdId;
								}else if(epdType.equalsIgnoreCase("emg")){
									epdId="EMED"+epdId;
								}else if(epdType.equalsIgnoreCase("amb")){
									epdId="AMED"+epdId;
								}
								
								if(epdId!=null && !epdId.equalsIgnoreCase("")){
									ep=(EpisodeDetailsTbl)session.createQuery("from EpisodeDetailsTbl where patientDetailsTbl.patientId='"+patname+"' and episodeId='"+epdId+"' and status='open'").uniqueResult();
								}else{
									ep=(EpisodeDetailsTbl)session.createQuery("from EpisodeDetailsTbl where patientDetailsTbl.patientId='"+patname+"' and status='open'").uniqueResult();
								}
								if(ep!=null){
									cl.setEpisodeDetailsTbl(ep);
									cl.setDigEpisodeId(epdId);
									cl.setEmpDetailsTbl(ep.getEmpDetailsTbl());
									String crId="";
									PatientClinicalRecordTbl pcr	=	(PatientClinicalRecordTbl)session.createQuery("from PatientClinicalRecordTbl where pageId='"+cl.getPageId()+"'").uniqueResult();
									int year = Calendar.getInstance().get(Calendar.YEAR);
									if(pcr!=null){
										crId=pcr.getDcId();
									}else{
										 NumberRangesTbl nrange=new NumberRangesTbl();
										 nrange=(NumberRangesTbl)session.createQuery(" from NumberRangesTbl n where n.masterServiceEntityTbl.serviceEntityId=1001 and year="+year+" and n.masterDocumentTypeTbl.documentTypeId=(select d.masterDocumentTypeTbl.documentTypeId from DocumentTransactionTbl d where d.masterTransactionTypesTbl.transactionTypeId=1019)").uniqueResult();	
										 if(nrange!=null){
											 if(nrange.getCurrentNo().equals("000000")){
												 crId=nrange.getPrefix()+nrange.getFromNo();
											 }else if(Long.parseLong(nrange.getCurrentNo())<Long.parseLong(nrange.getToNo())){
												 crId=nrange.getPrefix()+String.valueOf(Long.parseLong(nrange.getCurrentNo())+1);
											 }
										 }
										 long currentRunNo=Long.parseLong(crId.substring(4));
										 Query qry = session.createQuery("update NumberRangesTbl n set n.currentNo="+currentRunNo+" where n.masterServiceEntityTbl.serviceEntityId=1001 and year="+year+" and n.masterDocumentTypeTbl.documentTypeId=(select d.masterDocumentTypeTbl.documentTypeId from DocumentTransactionTbl d where d.masterTransactionTypesTbl.transactionTypeId=1019)");
										 qry.executeUpdate();	
									}
									cl.setDcId(crId);
									cl.setGeneratedTime(new Date());
									cl.setTransactionId(Long.parseLong(formNumber));
									cl.setIsChiefComplaints((byte)1);
									cl.setIsDiagonisis((byte)1);
									cl.setIsServices((byte)1);
									cl.setIsDrugs((byte)1);
									session.merge(cl);
									
									long firstChiefId=0;
									long secondChiefId=0;
									int chiefInc=1;		
									List chiefIdList=session.createQuery("from PatientCheifComplaintsTbl where pageId='"+pageId+"'").list();
									Iterator chiefIt=chiefIdList.iterator();
									while(chiefIt.hasNext()){
										PatientCheifComplaintsTbl patCh=(PatientCheifComplaintsTbl)chiefIt.next();
										if(chiefInc==1){
											firstChiefId=patCh.getId();
										}
										if(chiefInc==2){
											secondChiefId=patCh.getId();
										}
										chiefInc++;
									}
									PatientCheifComplaintsTbl patCheif1	=	new PatientCheifComplaintsTbl();
									patCheif1.setDcId(crId);
									patCheif1.setPatientDetailsTbl(pat);
									patCheif1.setEpisodeDetailsTbl(ep);
									patCheif1.setPageId(pageId);
									if(firstChiefId!=0){
										patCheif1.setId(firstChiefId);
									}
									NodeList ch1List = patEle.getElementsByTagName("chiefcode1");
									Element ch1Element =(Element)ch1List.item(0);
									NodeList ch1LNList = ch1Element.getChildNodes();
									String ch1Id= "";
									if(ch1LNList.item(0)!=null){
										ch1Id= ((Node)ch1LNList.item(0)).getNodeValue();
										MasterCheifComplaintsTbl chief1=new MasterCheifComplaintsTbl();
										chief1.setChiefComplaintId(Integer.parseInt(ch1Id));
										patCheif1.setMasterCheifComplaintsTbl(chief1);
										patCheif1.setDigChiefComplaintId(Integer.parseInt(ch1Id));
									}
									
									NodeList hisCh1List = patEle.getElementsByTagName("chiefhistory1");
									Element hisCh1Element =(Element)hisCh1List.item(0);
									NodeList hisCh1LNList = hisCh1Element.getChildNodes();
									String hisCh1Id= "";
									if(hisCh1LNList.item(0)!=null){
										hisCh1Id= ((Node)hisCh1LNList.item(0)).getNodeValue();
										MasterHistoryChiefComplaintsTbl hisChief1=new MasterHistoryChiefComplaintsTbl();
										hisChief1.setHistoryChiefComplaintId(Integer.parseInt(hisCh1Id));
										patCheif1.setMasterHistoryChiefComplaintsTbl(hisChief1);
										patCheif1.setDigHistoryChiefComplaintId(Integer.parseInt(hisCh1Id));
									}
									
									if((ch1Id!=null && !ch1Id.equalsIgnoreCase("")) || (hisCh1Id!=null && !hisCh1Id.equalsIgnoreCase("")) ){
										session.merge(patCheif1);
									}
									
									//Saving Secong Chief Complaints 
									PatientCheifComplaintsTbl patCheif2	=	new PatientCheifComplaintsTbl();
									if(secondChiefId!=0){
										patCheif2.setId(secondChiefId);
									}else if(firstChiefId!=0){
										patCheif2.setId(firstChiefId);
									}
									patCheif2.setPatientDetailsTbl(pat);
									patCheif2.setEpisodeDetailsTbl(ep);
									patCheif2.setDcId(crId);
									patCheif2.setPageId(pageId);
									NodeList ch2List = patEle.getElementsByTagName("chiefcode2");
									Element ch2Element =(Element)ch2List.item(0);
									NodeList ch2LNList = ch2Element.getChildNodes();
									String ch2Id= "";
									if(ch2LNList.item(0)!=null){
										ch2Id= ((Node)ch2LNList.item(0)).getNodeValue();
										MasterCheifComplaintsTbl chief2=new MasterCheifComplaintsTbl();
										chief2.setChiefComplaintId(Integer.parseInt(ch2Id));
										patCheif2.setMasterCheifComplaintsTbl(chief2);
										patCheif2.setDigChiefComplaintId(Integer.parseInt(ch2Id));
									}
									
									
									NodeList hisCh2List = patEle.getElementsByTagName("chiefhistory2");
									Element hisCh2Element =(Element)hisCh2List.item(0);
									NodeList hisCh2LNList = hisCh2Element.getChildNodes();
									String hisCh2Id= "";
									if(hisCh2LNList.item(0)!=null){
										hisCh2Id= ((Node)hisCh2LNList.item(0)).getNodeValue();
										MasterHistoryChiefComplaintsTbl hisChief2=new MasterHistoryChiefComplaintsTbl();
										hisChief2.setHistoryChiefComplaintId(Integer.parseInt(hisCh2Id));
										patCheif2.setMasterHistoryChiefComplaintsTbl(hisChief2);
										patCheif2.setDigHistoryChiefComplaintId(Integer.parseInt(hisCh2Id));
									}
									
									
									if((ch2Id!=null && !ch2Id.equalsIgnoreCase("")) || (hisCh2Id!=null && !hisCh2Id.equalsIgnoreCase(""))){
										session.merge(patCheif2);
									}
									
									long firstPdId=0;
									long secondPdId=0;
									int pdInc=1;		
									List pdIdList=session.createQuery("from PatientDiagnosisTbl where pageId='"+pageId+"' and diagnosisType='Provisional'").list();
									Iterator pdIt=pdIdList.iterator();
									while(pdIt.hasNext()){
										PatientDiagnosisTbl patCh=(PatientDiagnosisTbl)pdIt.next();
										if(pdInc==1){
											firstPdId=patCh.getId();
										}
										if(pdInc==2){
											secondPdId=patCh.getId();
										}
										pdInc++;
									}
									
									//First Provisional Diagnosis
									PatientDiagnosisTbl pDiag1=new PatientDiagnosisTbl();
									if(firstPdId!=0){
										pDiag1.setId(firstPdId);
									}
									pDiag1.setPatientDetailsTbl(pat);
									pDiag1.setEpisodeDetailsTbl(ep);
									pDiag1.setProcessId(crId);
									pDiag1.setDiagnosisType("Provisional");
									pDiag1.setCaptureFrom("ClinicalRecord");
									pDiag1.setPageId(pageId);
									String pDiag1Code= "";
									
									
									NodeList pDiag11List = patEle.getElementsByTagName("provisioncode11");
									Element pDiag11Element =(Element)pDiag11List.item(0);
									NodeList pDiag11LNList = pDiag11Element.getChildNodes();
									String pDiag11Code= "";
									if(pDiag11LNList.item(0)!=null && !pDiag11LNList.item(0).equals("")){
										pDiag11Code= ((Node)pDiag11LNList.item(0)).getNodeValue();
									}
									
									NodeList pDiag12List = patEle.getElementsByTagName("provisioncode12");
									Element pDiag12Element =(Element)pDiag12List.item(0);
									NodeList pDiag12LNList = pDiag12Element.getChildNodes();
									String pDiag12Code= "";
									if(pDiag12LNList.item(0)!=null && !pDiag12LNList.item(0).equals("")){
										pDiag12Code= ((Node)pDiag12LNList.item(0)).getNodeValue();
									}
									
									NodeList pDiag13List = patEle.getElementsByTagName("provisioncode12-1");
									Element pDiag13Element =(Element)pDiag13List.item(0);
									NodeList pDiag13LNList = pDiag13Element.getChildNodes();
									String pDiag13Code= "";
									if(pDiag13LNList.item(0)!=null && !pDiag13LNList.item(0).equals("")){
										pDiag13Code= ((Node)pDiag13LNList.item(0)).getNodeValue();
									}
									if(pDiag13Code!=null && !pDiag13Code.equalsIgnoreCase("")){
										pDiag1Code=pDiag11Code+pDiag12Code+"."+pDiag13Code;
									}else{
										pDiag1Code=pDiag11Code+pDiag12Code;
									}
									if((pDiag1Code!=null && !pDiag1Code.equalsIgnoreCase(""))){
										MasterIcdCodesTbl pDiag1Id=(MasterIcdCodesTbl)session.createQuery("from MasterIcdCodesTbl where icdCodeShortDesc='"+pDiag1Code+"'").uniqueResult();	
										if(pDiag1Id!=null){
											pDiag1.setMasterIcdCodesTbl(pDiag1Id);
											pDiag1.setDescription(pDiag1Id.getIcdCodeLongDesc());
										}
										pDiag1.setDigIcdCode(pDiag1Code);
										session.merge(pDiag1);
									}
									
	
									//Second Provisional Diagnosis
									PatientDiagnosisTbl pDiag2=new PatientDiagnosisTbl();
									if(secondPdId!=0){
										pDiag2.setId(secondPdId);
									}else if(firstPdId!=0){
										pDiag2.setId(firstPdId);
									}
									pDiag2.setPatientDetailsTbl(pat);
									pDiag2.setEpisodeDetailsTbl(ep);
									pDiag2.setProcessId(crId);
									pDiag2.setDiagnosisType("Provisional");
									pDiag2.setCaptureFrom("ClinicalRecord");
									pDiag2.setPageId(pageId);
									String pDiag2Code= "";
									
									String pDiag21Code= "";
									NodeList pDiag21List = patEle.getElementsByTagName("provisioncode21");
									Element pDiag21Element =(Element)pDiag21List.item(0);
									NodeList pDiag21LNList = pDiag21Element.getChildNodes();
									if(pDiag21LNList.item(0)!=null && !pDiag21LNList.item(0).equals("")){
										pDiag21Code= ((Node)pDiag21LNList.item(0)).getNodeValue();
										
									}
									String pDiag22Code= "";
									NodeList pDiag22List = patEle.getElementsByTagName("provisioncode22");
									Element pDiag22Element =(Element)pDiag22List.item(0);
									NodeList pDiag22LNList = pDiag22Element.getChildNodes();
									if(pDiag22LNList.item(0)!=null && !pDiag22LNList.item(0).equals("")){
										pDiag22Code= ((Node)pDiag22LNList.item(0)).getNodeValue();
									}
									String pDiag23Code= "";
									NodeList pDiag23List = patEle.getElementsByTagName("provisioncode23");
									Element pDiag23Element =(Element)pDiag23List.item(0);
									NodeList pDiag23LNList = pDiag23Element.getChildNodes();
									if(pDiag23LNList.item(0)!=null && !pDiag23LNList.item(0).equals("")){
										pDiag23Code= ((Node)pDiag23LNList.item(0)).getNodeValue();
									}
									if(pDiag23Code!=null && !pDiag23Code.equals("")){
										pDiag2Code=pDiag21Code+pDiag22Code+"."+pDiag23Code;
									}else{
										pDiag2Code=pDiag21Code+pDiag22Code;
									}
									if((pDiag2Code!=null && !pDiag2Code.equalsIgnoreCase(""))){
										MasterIcdCodesTbl pDiag2Id=(MasterIcdCodesTbl)session.createQuery("from MasterIcdCodesTbl where icdCodeShortDesc='"+pDiag2Code+"'").uniqueResult();	
										if(pDiag2Id!=null){
											pDiag2.setMasterIcdCodesTbl(pDiag2Id);
											pDiag2.setDescription(pDiag2Id.getIcdCodeLongDesc());
										}
										pDiag2.setDigIcdCode(pDiag2Code);
										session.merge(pDiag2);
									}
									
									long firstFdId=0;
									long secondFdId=0;
									int fdInc=1;		
									List fdIdList=session.createQuery("from PatientDiagnosisTbl where pageId='"+pageId+"' and diagnosisType='Final'").list();
									Iterator fdIt=fdIdList.iterator();
									while(fdIt.hasNext()){
										PatientDiagnosisTbl patCh=(PatientDiagnosisTbl)fdIt.next();
										if(fdInc==1){
											firstFdId=patCh.getId();
										}
										if(fdInc==2){
											secondFdId=patCh.getId();
										}
										fdInc++;
									}
									//First Final Diagnosis
									
									PatientDiagnosisTbl fDiag1=new PatientDiagnosisTbl();
									if(firstFdId!=0){
										fDiag1.setId(firstFdId);
									}
									fDiag1.setPatientDetailsTbl(pat);
									fDiag1.setEpisodeDetailsTbl(ep);
									fDiag1.setProcessId(crId);
									fDiag1.setDiagnosisType("Final");
									fDiag1.setCaptureFrom("ClinicalRecord");
									fDiag1.setPageId(pageId);
									String fDiag1Code= "";
									
									String fDiag11Code= "";
									NodeList fDiag11List = patEle.getElementsByTagName("finalcode11");
									Element fDiag11Element =(Element)fDiag11List.item(0);
									NodeList fDiag11LNList = fDiag11Element.getChildNodes();
									if(fDiag11LNList.item(0)!=null && !fDiag11LNList.item(0).equals("")){
										fDiag11Code= ((Node)fDiag11LNList.item(0)).getNodeValue();
									}
									String fDiag12Code= "";
									NodeList fDiag12List = patEle.getElementsByTagName("finalcode12");
									Element fDiag12Element =(Element)fDiag12List.item(0);
									NodeList fDiag12LNList = fDiag12Element.getChildNodes();
									if(fDiag12LNList.item(0)!=null && !fDiag12LNList.item(0).equals("")){
										fDiag12Code= ((Node)fDiag12LNList.item(0)).getNodeValue();
									}
									String fDiag13Code= "";
									NodeList fDiag13List = patEle.getElementsByTagName("finalcode13");
									Element fDiag13Element =(Element)fDiag13List.item(0);
									NodeList fDiag13LNList = fDiag13Element.getChildNodes();
									if(fDiag13LNList.item(0)!=null && !fDiag13LNList.item(0).equals("")){
										fDiag13Code= ((Node)fDiag13LNList.item(0)).getNodeValue();
									}
									if(fDiag13Code!=null && !fDiag13Code.equalsIgnoreCase("")){
										fDiag1Code=fDiag11Code+fDiag12Code+"."+fDiag13Code;
									}else{
										fDiag1Code=fDiag11Code+fDiag12Code;
									}
									if((fDiag1Code!=null && !fDiag1Code.equalsIgnoreCase(""))){
										MasterIcdCodesTbl fDiag1Id=(MasterIcdCodesTbl)session.createQuery("from MasterIcdCodesTbl where icdCodeShortDesc='"+fDiag1Code+"'").uniqueResult();	
										if(fDiag1Id!=null){
											fDiag1.setMasterIcdCodesTbl(fDiag1Id);
											fDiag1.setDescription(fDiag1Id.getIcdCodeLongDesc());
										}
										fDiag1.setDigIcdCode(fDiag1Code);
										session.merge(fDiag1);
									}
									
									//Second Provisional Diagnosis
									PatientDiagnosisTbl fDiag2=new PatientDiagnosisTbl();
									if(secondFdId!=0){
										fDiag2.setId(secondFdId);
									}else if(firstFdId!=0){
										fDiag2.setId(firstFdId);
									}
									fDiag2.setPatientDetailsTbl(pat);
									fDiag2.setEpisodeDetailsTbl(ep);
									fDiag2.setProcessId(crId);
									fDiag2.setDiagnosisType("Final");
									fDiag2.setCaptureFrom("ClinicalRecord");
									fDiag2.setPageId(pageId);
									String fDiag2Code= "";
									
									String fDiag21Code= "";
									NodeList fDiag21List = patEle.getElementsByTagName("finalcode21");
									Element fDiag21Element =(Element)fDiag21List.item(0);
									NodeList fDiag21LNList = fDiag21Element.getChildNodes();
									if(fDiag21LNList.item(0)!=null && !fDiag21LNList.item(0).equals("")){
										fDiag21Code= ((Node)fDiag21LNList.item(0)).getNodeValue();
									}
									String fDiag22Code= "";
									NodeList fDiag22List = patEle.getElementsByTagName("finalcode22");
									Element fDiag22Element =(Element)fDiag22List.item(0);
									NodeList fDiag22LNList = fDiag22Element.getChildNodes();
									if(fDiag22LNList.item(0)!=null && !fDiag22LNList.item(0).equals("")){
										fDiag22Code= ((Node)fDiag22LNList.item(0)).getNodeValue();
									}
									String fDiag23Code= "";
									NodeList fDiag23List = patEle.getElementsByTagName("finalcode23");
									Element fDiag23Element =(Element)fDiag23List.item(0);
									NodeList fDiag23LNList = fDiag23Element.getChildNodes();
									if(fDiag23LNList.item(0)!=null && !fDiag23LNList.item(0).equals("")){
										fDiag23Code= ((Node)fDiag23LNList.item(0)).getNodeValue();
									}
									if(fDiag23Code!=null && !fDiag23Code.equalsIgnoreCase("")){
										fDiag2Code=fDiag21Code+fDiag22Code+"."+fDiag23Code;
									}else{
										fDiag2Code=fDiag21Code+fDiag22Code;
									}
									if((fDiag2Code!=null && !fDiag2Code.equalsIgnoreCase(""))){
										MasterIcdCodesTbl fDiag2Id=(MasterIcdCodesTbl)session.createQuery("from MasterIcdCodesTbl where icdCodeShortDesc='"+fDiag2Code+"'").uniqueResult();	
										if(fDiag2Id!=null){
											fDiag2.setMasterIcdCodesTbl(fDiag2Id);
											fDiag2.setDescription(fDiag2Id.getIcdCodeLongDesc());
										}
										fDiag2.setDigIcdCode(fDiag2Code);
										session.merge(fDiag2);
									}
									
									int firstSerId=0;
									int secondSerId=0;
									int serInc=1;		
									List serIdList=session.createQuery("from EpisodeServiceRenderedTbl where pageId='"+pageId+"'").list();
									Iterator serIt=serIdList.iterator();
									while(serIt.hasNext()){
										EpisodeServiceRenderedTbl patCh=(EpisodeServiceRenderedTbl)serIt.next();
										if(serInc==1){
											firstSerId=patCh.getServiceRenderedId();
										}
										if(serInc==2){
											secondSerId=patCh.getServiceRenderedId();
										}
										serInc++;
									}
									
									//Saving Services1
									EpisodeServiceRenderedTbl service1=new EpisodeServiceRenderedTbl();
									if(firstSerId!=0){
										service1.setServiceRenderedId(firstSerId);
									}
									service1.setPatientDetailsTbl(pat);
									service1.setEpisodeDetailsTbl(ep);
									service1.setProcessId(crId);
									service1.setCaptureFrom("ClinicalRecord");
									service1.setGeneratedTime(new Date());
									service1.setPageId(pageId);
									service1.setGeneratedDate(new Date());
									
									NodeList ser1List = patEle.getElementsByTagName("servicecode1");
									Element ser1Element =(Element)ser1List.item(0);
									NodeList ser1LNList = ser1Element.getChildNodes();
									String serviceId1= "";
									if(ser1LNList.item(0)!=null && !ser1LNList.item(0).equals("")){
										serviceId1= ((Node)ser1LNList.item(0)).getNodeValue();
									}
									if((serviceId1!=null && !serviceId1.equalsIgnoreCase(""))){
										MasterMaterialServiceHeaderTbl matSer=new MasterMaterialServiceHeaderTbl();
										matSer=(MasterMaterialServiceHeaderTbl)session.createQuery("from MasterMaterialServiceHeaderTbl where materialServiceId='"+serviceId1+"'").uniqueResult();
										if(matSer!=null){
											service1.setMasterMaterialServiceHeaderTbl(matSer);
											ConditionRecordsServiceTbl conSer1=(ConditionRecordsServiceTbl)session.createQuery(" from ConditionRecordsServiceTbl where masterMaterialServiceHeaderTbl.materialServiceId="+Integer.parseInt(serviceId1)+" and masterPayerPlanTbl.payerPlanId=1001").uniqueResult();
											if(conSer1!=null){
												service1.setMasterServiceMaterialGroupTbl(matSer.getMasterServiceMaterialGroupTbl());
												service1.setMasterDepartmentTbl(matSer.getMasterDepartmentTbl());
												service1.setMasterPayerPlanTbl(conSer1.getMasterPayerPlanTbl());
												service1.setMinAmount(conSer1.getMinAmount());
												service1.setServicePrice(conSer1.getPrice());
												service1.setQuantity(1);
												service1.setServiceAvail((byte)0);
												service1.setDeleteFlag((byte)1);
												service1.setPaymentFlag((byte)0);
												service1.setConfirmedQty(0);
												service1.setBomId(0);
												service1.setDiscountFlag((byte)0);
												service1.setPriority((byte)0);
											}else{
											}
										}
										if(serviceId1!=null && !serviceId1.equalsIgnoreCase("")){
											service1.setDigServiceMaterialId(Integer.parseInt(serviceId1));
										}
										session.merge(service1);
									}
									
									
									//Saving service2
									EpisodeServiceRenderedTbl service2=new EpisodeServiceRenderedTbl();
									if(secondSerId!=0){
										service2.setServiceRenderedId(secondSerId);
									}else if(firstSerId!=0){
										service2.setServiceRenderedId(firstSerId);
									}
									service2.setPatientDetailsTbl(pat);
									service2.setEpisodeDetailsTbl(ep);
									service2.setProcessId(crId);
									service2.setCaptureFrom("ClinicalRecord");
									service2.setPageId(pageId);
									service2.setGeneratedDate(new Date());
									service2.setGeneratedTime(new Date());
									NodeList ser2List = patEle.getElementsByTagName("servicecode2");
									Element ser2Element =(Element)ser2List.item(0);
									NodeList ser2LNList = ser2Element.getChildNodes();
									String serviceId2= "";
									if(ser2LNList.item(0)!=null && !ser2LNList.item(0).equals("")){
										serviceId2= ((Node)ser2LNList.item(0)).getNodeValue();
									}
									
									if((serviceId2!=null && !serviceId2.equalsIgnoreCase(""))){
										MasterMaterialServiceHeaderTbl matSer=new MasterMaterialServiceHeaderTbl();
										matSer=(MasterMaterialServiceHeaderTbl)session.createQuery("from MasterMaterialServiceHeaderTbl where materialServiceId='"+serviceId2+"'").uniqueResult();
										if(matSer!=null){
											service2.setMasterMaterialServiceHeaderTbl(matSer);
											ConditionRecordsServiceTbl conSer1=(ConditionRecordsServiceTbl)session.createQuery(" from ConditionRecordsServiceTbl where masterMaterialServiceHeaderTbl.materialServiceId="+Integer.parseInt(serviceId2)+" and masterPayerPlanTbl.payerPlanId=1001").uniqueResult();
											if(conSer1!=null){
												service2.setMasterServiceMaterialGroupTbl(matSer.getMasterServiceMaterialGroupTbl());
												service2.setMasterDepartmentTbl(matSer.getMasterDepartmentTbl());
												service2.setMasterPayerPlanTbl(conSer1.getMasterPayerPlanTbl());
												service2.setMinAmount(conSer1.getMinAmount());
												service2.setServicePrice(conSer1.getPrice());
												service2.setQuantity(1);
												service2.setServiceAvail((byte)0);
												service2.setDeleteFlag((byte)1);
												service2.setPaymentFlag((byte)0);
												service2.setConfirmedQty(0);
												service2.setBomId(0);
												service2.setDiscountFlag((byte)0);
												service2.setPriority((byte)0);
											}else{
												
											}
											
										}
										
										if(serviceId2!=null && !serviceId2.equalsIgnoreCase("")){
											service2.setDigServiceMaterialId(Integer.parseInt(serviceId2));
										}
										session.merge(service2);
									}
									if(ep.getEpisodeType().equalsIgnoreCase("IPD")){
										int firstDrgId=0;
										int secondDrgId=0;
										int drgInc=1;		
										List drgIdList=session.createQuery("from EpisodeServiceRenderedTbl where pageId='"+pageId+"' and masterServiceMaterialGroupTbl.serviceMaterialGroupId!=1003").list();
										Iterator drgIt=drgIdList.iterator();
										while(drgIt.hasNext()){
											EpisodeServiceRenderedTbl patCh=(EpisodeServiceRenderedTbl)drgIt.next();
											if(drgInc==1){
												firstDrgId=patCh.getServiceRenderedId();
											}
											if(drgInc==2){
												secondDrgId=patCh.getServiceRenderedId();
											}
											drgInc++;
										}
										//Saving Drug1
										
										EpisodeServiceRenderedTbl drug1=new EpisodeServiceRenderedTbl();
										if(firstDrgId!=0){
											drug1.setServiceRenderedId(firstDrgId);
										}
										drug1.setPatientDetailsTbl(pat);
										drug1.setEpisodeDetailsTbl(ep);
										drug1.setProcessId(crId);
										drug1.setCaptureFrom("ClinicalRecord");
										drug1.setPageId(pageId);
										drug1.setGeneratedDate(new Date());
										drug1.setGeneratedTime(new Date());
										NodeList drg1List = patEle.getElementsByTagName("drugcode1");
										Element drg1Element =(Element)drg1List.item(0);
										NodeList drg1LNList = drg1Element.getChildNodes();
										String drugId1= "";
										if(drg1LNList.item(0)!=null && !drg1LNList.item(0).equals("")){
											drugId1= ((Node)drg1LNList.item(0)).getNodeValue();
										}
										NodeList dsg1List = patEle.getElementsByTagName("dosage1");
										Element dsg1Element =(Element)dsg1List.item(0);
										NodeList dsg1LNList = dsg1Element.getChildNodes();
										String dosageId1= "";
										if(dsg1LNList.item(0)!=null && !dsg1LNList.item(0).equals("")){
											dosageId1= ((Node)dsg1LNList.item(0)).getNodeValue();
										}
										NodeList dur1List = patEle.getElementsByTagName("duration1");
										Element dur1Element =(Element)dur1List.item(0);
										NodeList dur1LNList = dur1Element.getChildNodes();
										String durationId1= "";
										if(dur1LNList.item(0)!=null && !dur1LNList.item(0).equals("")){
											durationId1= ((Node)dur1LNList.item(0)).getNodeValue();
										}
										if((drugId1!=null  && !drugId1.equalsIgnoreCase(""))){
											MasterMaterialServiceHeaderTbl matSer=new MasterMaterialServiceHeaderTbl();
											matSer=(MasterMaterialServiceHeaderTbl)session.createQuery("from MasterMaterialServiceHeaderTbl where materialServiceId='"+drugId1+"'").uniqueResult();
											if(matSer!=null){
												drug1.setMasterMaterialServiceHeaderTbl(matSer);
												ConditionRecordsServiceTbl conSer1=(ConditionRecordsServiceTbl)session.createQuery(" from ConditionRecordsServiceTbl where masterMaterialServiceHeaderTbl.materialServiceId="+Integer.parseInt(drugId1)+" and masterPayerPlanTbl.payerPlanId=1001").uniqueResult();
												if(conSer1!=null){
													drug1.setMasterServiceMaterialGroupTbl(matSer.getMasterServiceMaterialGroupTbl());
													drug1.setMasterDepartmentTbl(matSer.getMasterDepartmentTbl());
													drug1.setMasterPayerPlanTbl(conSer1.getMasterPayerPlanTbl());
													drug1.setMinAmount(conSer1.getMinAmount());
													drug1.setServicePrice(conSer1.getPrice());
													drug1.setServiceAvail((byte)0);
													drug1.setDeleteFlag((byte)1);
													drug1.setPaymentFlag((byte)0);
													drug1.setConfirmedQty(0);
													drug1.setDosage(dosageId1);
													drug1.setDurationUom(durationId1);
													if(drug1.getDurationUom()!=null && !drug1.getDurationUom().equalsIgnoreCase("") && drug1.getDosage()!=null){
														int duration=0;
														if(drug1.getDosage().equalsIgnoreCase("OD")){
															duration=1;
														}else if(drug1.getDosage().equalsIgnoreCase("OW")){
															duration=7;
														}else if(drug1.getDosage().equalsIgnoreCase("OM")){
															duration=30;
														}else{
															duration=1;
														}
														drug1.setQuantity(duration*Integer.parseInt(drug1.getDurationUom()));
													}else{
														drug1.setQuantity(0);
													}
													drug1.setBomId(0);
													drug1.setDiscountFlag((byte)0);
													drug1.setPriority((byte)0);
												}else{
													
												}
											}
											if(drugId1!=null && !drugId1.equals("")){
												drug1.setDigServiceMaterialId(Integer.parseInt(drugId1));
											}
											session.merge(drug1);
										}
										
										
										//Saving drug2
										EpisodeServiceRenderedTbl drug2=new EpisodeServiceRenderedTbl();
										if(secondDrgId!=0){
											drug2.setServiceRenderedId(secondDrgId);
										}else if(firstDrgId!=0){
											drug2.setServiceRenderedId(firstDrgId);
										}
										drug2.setPatientDetailsTbl(pat);
										drug2.setEpisodeDetailsTbl(ep);
										drug2.setProcessId(crId);
										drug2.setCaptureFrom("ClinicalRecord");
										drug2.setPageId(pageId);
										drug2.setGeneratedTime(new Date());
										drug2.setGeneratedDate(new Date());
										NodeList drg2List = patEle.getElementsByTagName("drugcode2");
										Element drg2Element =(Element)drg2List.item(0);
										NodeList drg2LNList = drg2Element.getChildNodes();
										String drugId2= "";
										if(drg2LNList.item(0)!=null && !drg2LNList.item(0).equals("")){
											drugId2= ((Node)drg2LNList.item(0)).getNodeValue();
										}
										NodeList dsg2List = patEle.getElementsByTagName("dosage2");
										Element dsg2Element =(Element)dsg2List.item(0);
										NodeList dsg2LNList = dsg2Element.getChildNodes();
										String dosageId2= "";
										if(dsg2LNList.item(0)!=null && !dsg2LNList.item(0).equals("")){
											dosageId2= ((Node)dsg2LNList.item(0)).getNodeValue();
										}
										NodeList dur2List = patEle.getElementsByTagName("duration2");
										Element dur2Element =(Element)dur2List.item(0);
										NodeList dur2LNList = dur2Element.getChildNodes();
										String durationId2= "";
										if(dur2LNList.item(0)!=null && !dur2LNList.item(0).equals("")){
											durationId2= ((Node)dur2LNList.item(0)).getNodeValue();
										}
										if((drugId2!=null && !drugId2.equals(""))){
											MasterMaterialServiceHeaderTbl matSer=new MasterMaterialServiceHeaderTbl();
											matSer=(MasterMaterialServiceHeaderTbl)session.createQuery("from MasterMaterialServiceHeaderTbl where materialServiceId='"+drugId2+"'").uniqueResult();
											if(matSer!=null){
												drug2.setMasterMaterialServiceHeaderTbl(matSer);
												ConditionRecordsServiceTbl conSer1=(ConditionRecordsServiceTbl)session.createQuery(" from ConditionRecordsServiceTbl where masterMaterialServiceHeaderTbl.materialServiceId="+Integer.parseInt(drugId2)+" and masterPayerPlanTbl.payerPlanId=1001").uniqueResult();
												if(conSer1!=null){
													drug2.setMasterServiceMaterialGroupTbl(matSer.getMasterServiceMaterialGroupTbl());
													drug2.setMasterDepartmentTbl(matSer.getMasterDepartmentTbl());
													drug2.setMasterPayerPlanTbl(conSer1.getMasterPayerPlanTbl());
													drug2.setMinAmount(conSer1.getMinAmount());
													drug2.setServicePrice(conSer1.getPrice());
													drug2.setServiceAvail((byte)0);
													drug2.setDeleteFlag((byte)1);
													drug2.setPaymentFlag((byte)0);
													drug2.setConfirmedQty(0);
													drug2.setDosage(dosageId2);
													drug2.setDurationUom(durationId2);
													if(drug2.getDurationUom()!=null && !drug2.getDurationUom().equals("") && drug2.getDosage()!=null){
														int duration=0;
														if(drug2.getDosage().equalsIgnoreCase("OD")){
															duration=1;
														}else if(drug2.getDosage().equalsIgnoreCase("OW")){
															duration=7;
														}else if(drug2.getDosage().equalsIgnoreCase("OM")){
															duration=30;
														}else{
															duration=1;
														}
														drug2.setQuantity(duration*Integer.parseInt(drug2.getDurationUom()));
													}else{
														drug2.setQuantity(0);
													}
													drug2.setBomId(0);
													drug2.setDiscountFlag((byte)0);
													drug2.setPriority((byte)0);
												}else{
													
												}
											}
											if(drugId2!=null && !drugId2.equalsIgnoreCase("")){
												drug2.setDigServiceMaterialId(Integer.parseInt(drugId2));
											}
											session.merge(drug2);
										}
									}else{
										long firstDrgId=0;
										long secondDrgId=0;
										int drgInc=1;		
										List drgIdList=session.createQuery("from PatientPrescribeDrugsTbl where pageId='"+pageId+"'").list();
										Iterator drgIt=drgIdList.iterator();
										while(drgIt.hasNext()){
											PatientPrescribeDrugsTbl patCh=(PatientPrescribeDrugsTbl)drgIt.next();
											if(drgInc==1){
												firstDrgId=patCh.getId();
											}
											if(drgInc==2){
												secondDrgId=patCh.getId();
											}
											drgInc++;
										}
										//For patients of OPD Episode Type 
										//Saving Drug1
										
										PatientPrescribeDrugsTbl drug1=new PatientPrescribeDrugsTbl();
										if(firstDrgId!=0){
											drug1.setId(firstDrgId);
										}
										drug1.setPatientDetailsTbl(pat);
										drug1.setEpisodeDetailsTbl(ep);
										drug1.setProcessId(crId);
										drug1.setCaptureFrom("ClinicalRecord");
										drug1.setPageId(pageId);
										drug1.setGeneratedDate(new Date());
										NodeList drg1List = patEle.getElementsByTagName("drugcode1");
										Element drg1Element =(Element)drg1List.item(0);
										NodeList drg1LNList = drg1Element.getChildNodes();
										String drugId1= "";
										if(drg1LNList.item(0)!=null && !drg1LNList.item(0).equals("")){
											drugId1= ((Node)drg1LNList.item(0)).getNodeValue();
										}
										
										
										
										NodeList dsg1List = patEle.getElementsByTagName("dosage1");
										Element dsg1Element =(Element)dsg1List.item(0);
										NodeList dsg1LNList = dsg1Element.getChildNodes();
										String dosageId1= "";
										if(dsg1LNList.item(0)!=null && !dsg1LNList.item(0).equals("")){
											dosageId1= ((Node)dsg1LNList.item(0)).getNodeValue();
										}
										
										NodeList dur1List = patEle.getElementsByTagName("duration1");
										Element dur1Element =(Element)dur1List.item(0);
										NodeList dur1LNList = dur1Element.getChildNodes();
										String durationId1= "";
										if(dur1LNList.item(0)!=null && !dur1LNList.item(0).equals("")){
											durationId1= ((Node)dur1LNList.item(0)).getNodeValue();
										}
										if((drugId1!=null  && !drugId1.equalsIgnoreCase(""))){
											MasterMaterialServiceHeaderTbl matSer=new MasterMaterialServiceHeaderTbl();
											matSer=(MasterMaterialServiceHeaderTbl)session.createQuery("from MasterMaterialServiceHeaderTbl where materialServiceId='"+drugId1+"'").uniqueResult();
											if(matSer!=null){
												drug1.setMasterMaterialServiceHeaderTbl(matSer);
												drug1.setPaymentFlag((byte)0);
												drug1.setDuration(dosageId1);
												drug1.setDurationUom(durationId1);
												drug1.setDigDuration(dosageId1);
												drug1.setDigDurationUom(durationId1);
												if(drug1.getDurationUom()!=null && !drug1.getDurationUom().equalsIgnoreCase("") && drug1.getDuration()!=null){
													int duration=0;
													if(drug1.getDuration().equalsIgnoreCase("OD")){
														duration=1;
													}else if(drug1.getDuration().equalsIgnoreCase("OW")){
														duration=7;
													}else if(drug1.getDuration().equalsIgnoreCase("OM")){
														duration=30;
													}else{
														duration=1;
													}
													int qty1=duration*Integer.parseInt(drug1.getDurationUom());
													drug1.setQuantity(qty1);
												}else{
													drug1.setQuantity(0);
												}
											}
											if(drugId1!=null && !drugId1.equalsIgnoreCase("")){
												drug1.setDigServiceMaterialId(Integer.parseInt(drugId1));
											}
											session.merge(drug1);
										}
										
										//Saving drug2
										PatientPrescribeDrugsTbl drug2=new PatientPrescribeDrugsTbl();
										if(secondDrgId!=0){
											drug2.setId(secondDrgId);
										}else if(firstDrgId!=0){
											drug2.setId(firstDrgId);
										}
										drug2.setPatientDetailsTbl(pat);
										drug2.setEpisodeDetailsTbl(ep);
										drug2.setProcessId(crId);
										drug2.setCaptureFrom("ClinicalRecord");
										drug2.setPageId(pageId);
										drug2.setGeneratedDate(new Date());
										
										NodeList drg2List = patEle.getElementsByTagName("drugcode2");
										Element drg2Element =(Element)drg2List.item(0);
										NodeList drg2LNList = drg2Element.getChildNodes();
										String drugId2= "";
										if(drg2LNList.item(0)!=null && !drg2LNList.item(0).equals("")){
											drugId2= ((Node)drg2LNList.item(0)).getNodeValue();
											//drugId2= drugId2.replaceAll("l", "1");
										}
										
										NodeList dsg2List = patEle.getElementsByTagName("dosage2");
										Element dsg2Element =(Element)dsg2List.item(0);
										NodeList dsg2LNList = dsg2Element.getChildNodes();
										String dosageId2= "";
										if(dsg2LNList.item(0)!=null && !dsg2LNList.item(0).equals("")){
											dosageId2= ((Node)dsg2LNList.item(0)).getNodeValue();
										}
										
										NodeList dur2List = patEle.getElementsByTagName("duration2");
										Element dur2Element =(Element)dur2List.item(0);
										NodeList dur2LNList = dur2Element.getChildNodes();
										String durationId2= "";
										if(dur2LNList.item(0)!=null && !dur2LNList.item(0).equals("")){
											durationId2= ((Node)dur2LNList.item(0)).getNodeValue();
										}
										if((drugId2!=null && !drugId2.equals(""))){
											MasterMaterialServiceHeaderTbl matSer=new MasterMaterialServiceHeaderTbl();
											matSer=(MasterMaterialServiceHeaderTbl)session.createQuery("from MasterMaterialServiceHeaderTbl where materialServiceId='"+drugId2+"'").uniqueResult();
											if(matSer!=null){
												drug2.setMasterMaterialServiceHeaderTbl(matSer);
												drug2.setPaymentFlag((byte)0);
												drug2.setDuration(dosageId2);
												drug2.setDurationUom(durationId2);
												drug2.setDigDuration(dosageId2);
												drug2.setDigDurationUom(durationId2);
												if(drug2.getDurationUom()!=null && !drug2.getDurationUom().equals("") && drug2.getDuration()!=null){
													int duration=0;
													if(drug2.getDuration().equalsIgnoreCase("OD")){
														duration=1;
													}else if(drug2.getDuration().equalsIgnoreCase("OW")){
														duration=7;
													}else if(drug2.getDuration().equalsIgnoreCase("OM")){
														duration=30;
													}else{
														duration=1;
													}
													int qty1=duration*Integer.parseInt(drug2.getDurationUom());
													drug2.setQuantity(qty1);
												}else{
													drug2.setQuantity(0);
												}
											}
											
											if(drugId2!=null && !drugId2.equalsIgnoreCase("")){
												int drgId2=Integer.parseInt(drugId2);
												drug2.setDigServiceMaterialId(drgId2);
											}
											session.merge(drug2);
										}
									}
								}else{
									
								}	
							}else{
								
							}
							parseFlag = true;
						}
					}
					session.beginTransaction().commit();
			 }catch(Exception e){
				 e.printStackTrace();
			 }
		}catch(Exception e){
			e.printStackTrace();
		}
		return parseFlag;
	}
		
	
	public static boolean savePatientScreeningXml(String formNumber){
		 boolean parseFlag = false;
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
		 		"<GetXML xmlns=\"http://ppod.fruits.dk/DocumentService\">"+
		 		"<Ticket>"+"0919f4e9-1062-4bae-8375-6b8367231a0a"+"</Ticket>"+
		 		"<TransactionID>"+formNumber+"</TransactionID>"+
		 		"</GetXML>"+
		 		"</soap:Body>"+
		 		"</soap:Envelope>";
			 
			 byte[] buffer = new byte[xmlInput.length()];
			 buffer = xmlInput.getBytes();
			 bout.write(buffer);
			 byte[] b = bout.toByteArray();
			 String SOAPAction = "http://ppod.fruits.dk/DocumentService/GetXML";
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
			 InputStreamReader isr = new InputStreamReader(httpConn.getInputStream());
			 BufferedReader in = new BufferedReader(isr);
			 //Write the SOAP message response to a String.
			 while ((responseString = in.readLine()) != null) {
				 outputString = outputString + responseString;
			 }
			 DigitalFormSave getNewTransactions = new DigitalFormSave();
			 //String formattedSOAPResponse = getNewTransactions.formatXML(outputString);
			 Document document = getNewTransactions.parseXmlFile(outputString);
			 NodeList nodeLst = document.getElementsByTagName("GetXMLResult");
			 String transactionResult = nodeLst.item(0).getTextContent();
			String formattedResponse = getNewTransactions.formatXML(transactionResult);
			
			 Document doc = getNewTransactions.parseXmlFile(transactionResult);
			 //log.info ("Root element of the doc is " + doc.getDocumentElement().getNodeName());
				try{
					Session session = HibernateUtil.getSessionFactory().getCurrentSession();
					session.beginTransaction();
					doc.getDocumentElement().normalize();
					NodeList listOfPersons = doc.getElementsByTagName("Page");
					for(int s=0; s<listOfPersons.getLength(); s++){
						PatientScreeningTbl cl	=	new PatientScreeningTbl();
						Node firstPersonNode = listOfPersons.item(s);
						SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
						String pageId=formNumber;//listOfPersons.item(s).getAttributes().getNamedItem("PageID").getNodeValue();
						String createdTime=listOfPersons.item(s).getAttributes().getNamedItem("CreationTime").getNodeValue();
						String penStartTime=listOfPersons.item(s).getAttributes().getNamedItem("PenStartTime").getNodeValue();
						String penId=listOfPersons.item(s).getAttributes().getNamedItem("PenID").getNodeValue();
						
						cl.setPageId(pageId);
						cl.setPenId(penId);
						cl.setPageStartTime(sdf.parse(penStartTime));
						cl.setGeneratedDate(sdf.parse(createdTime));
						if(firstPersonNode.getNodeType() == Node.ELEMENT_NODE){
							
							Element ele = (Element)firstPersonNode;
							NodeList conNode = ele.getElementsByTagName("consent_taken");
							Element conElement =(Element)conNode.item(0);
							NodeList conList = conElement.getChildNodes();
							String conName="";
							if(conList.item(0)!=null && !conList.item(0).equals("")){
								conName=((Node)conList.item(0)).getNodeValue();
								if(conName.equalsIgnoreCase("True")){
									NodeList patNode = ele.getElementsByTagName("PatientID");
									Element nameElement =(Element)patNode.item(0);
									NodeList patList = nameElement.getChildNodes();
									String patname="";
									if(patList.item(0)!=null && !patList.item(0).equals("")){
										patname=((Node)patList.item(0)).getNodeValue();
									}
									patname="REGN"+patname;
									List patCheckList=session.createQuery("from PatientDetailsTbl where patientId='"+patname+"'").list();
									if(patCheckList.size()>0){
										PatientDetailsTbl pat	=new PatientDetailsTbl();
										pat.setPatientId(patname);
										cl.setPatientDetailsTbl(pat);
										cl.setDigPatientId(patname);
										NodeList epdList = ele.getElementsByTagName("EpisodeID");
										Element epdElement =(Element)epdList.item(0);
										NodeList textLNList = epdElement.getChildNodes();
										String epdId= "";
										EpisodeDetailsTbl ep=new EpisodeDetailsTbl();
										if(textLNList.item(0)!=null && !textLNList.item(0).equals("")){
											epdId= ((Node)textLNList.item(0)).getNodeValue();
										}
										if(epdId!=null && !epdId.equalsIgnoreCase("")){
											ep=(EpisodeDetailsTbl)session.createQuery("from EpisodeDetailsTbl where patientDetailsTbl.patientId='"+patname+"' and status='open'").uniqueResult();
											cl.setEpisodeDetailsTbl(ep);
										}
										epdId="OPED"+epdId;
										cl.setDigEpisodeId(epdId);
										String crId="";
										PatientScreeningTbl pcr	=	(PatientScreeningTbl)session.createQuery("from PatientScreeningTbl where pageId='"+cl.getPageId()+"'").uniqueResult();
										int year = Calendar.getInstance().get(Calendar.YEAR);
										if(pcr!=null){
											crId=pcr.getPatientScreeningId();
										}else{
											 NumberRangesTbl nrange=new NumberRangesTbl();
											 nrange=(NumberRangesTbl)session.createQuery(" from NumberRangesTbl n where n.masterServiceEntityTbl.serviceEntityId=1001 and year="+year+" and n.masterDocumentTypeTbl.documentTypeId=(select d.masterDocumentTypeTbl.documentTypeId from DocumentTransactionTbl d where d.masterTransactionTypesTbl.transactionTypeId=2163)").uniqueResult();	
											 if(nrange!=null){
												 if(nrange.getCurrentNo().equals("000000")){
													 crId=nrange.getPrefix()+nrange.getFromNo();
												 }else if(Long.parseLong(nrange.getCurrentNo())<Long.parseLong(nrange.getToNo())){
													 crId=nrange.getPrefix()+String.valueOf(Long.parseLong(nrange.getCurrentNo())+1);
												 }
												 long currentRunNo=Long.parseLong(crId.substring(4));
												 Query qry = session.createQuery("update NumberRangesTbl n set n.currentNo="+currentRunNo+" where n.masterServiceEntityTbl.serviceEntityId=1001 and year="+year+" and n.masterDocumentTypeTbl.documentTypeId=(select d.masterDocumentTypeTbl.documentTypeId from DocumentTransactionTbl d where d.masterTransactionTypesTbl.transactionTypeId=2163)");
												 qry.executeUpdate();
											 }
										}
										//Prevoius Screening Done Before
										String screeningYes=ele.getElementsByTagName("psdb_yes").item(0).getTextContent();
										String screeningNo=ele.getElementsByTagName("psdb_no").item(0).getTextContent();
										if(screeningYes.equalsIgnoreCase("True")){
											cl.setIsPrevScreening((byte)1);
										}else if(screeningNo.equalsIgnoreCase("True")){
											cl.setIsPrevScreening((byte)0);
										}else{
											cl.setIsPrevScreening(null);
										}
										//Ecthnic Back Gound
										String ethnic="";
										String ethnicWhite=ele.getElementsByTagName("ethnic_white").item(0).getTextContent();
										String ethnicAA=ele.getElementsByTagName("ethnic_african_american").item(0).getTextContent();
										String ethniAI=ele.getElementsByTagName("ethnic_americanindians").item(0).getTextContent();
										String ethnicAsian=ele.getElementsByTagName("ethnic_asian").item(0).getTextContent();
										String ethnicUnknown=ele.getElementsByTagName("ethnic_unknown").item(0).getTextContent();
										if(ethnicWhite.equalsIgnoreCase("True")){
											ethnic="WHITE";
										}
										if(ethnicAA.equalsIgnoreCase("True")){
											ethnic 	= ethnic+(ethnic.equals("") ? "" :",");
											ethnic=ethnic+"AFRICAN AMERICAN";
										}
										if(ethniAI.equalsIgnoreCase("True")){
											ethnic 	= ethnic+(ethnic.equals("") ? "" :",");
											ethnic=ethnic+"AMERICAN INDIANS";
										}
										if(ethnicAsian.equalsIgnoreCase("True")){
											ethnic 	= ethnic+(ethnic.equals("") ? "" :",");
											ethnic=ethnic+"ASIAN";
										}
										if(ethnicUnknown.equalsIgnoreCase("True")){
											ethnic 	= ethnic+(ethnic.equals("") ? "" :",");
											ethnic=ethnic+"UNKNOWN";
										}
										cl.setEthnicScreening(ethnic);
										//Previous Investigations Done Before
										String preInvDoneYes=ele.getElementsByTagName("preinvestigation_yes").item(0).getTextContent();;
										String	preInvDoneNo=ele.getElementsByTagName("preinvestigation_no").item(0).getTextContent();;	
										if(preInvDoneYes.equalsIgnoreCase("True")){
											cl.setIsPrevInvestigationDone((byte)1);
										}else if(preInvDoneNo.equalsIgnoreCase("True")){
											cl.setIsPrevInvestigationDone((byte)0);
										}else{
											cl.setIsPrevInvestigationDone(null);
										}
										//Prevoiud Investigations
										//if(cl.getIsPrevInvestigationDone()!=null && cl.getIsPrevInvestigationDone()==1){
											String bloodSugar=ele.getElementsByTagName("previnvestigation_bloodsugar").item(0).getTextContent();
											String bpMonitor=ele.getElementsByTagName("previnvestigation_bpmonitoring").item(0).getTextContent();
											String thdEcho=ele.getElementsByTagName("previnvestigation_3decho").item(0).getTextContent();
											String mamogram=ele.getElementsByTagName("previnvestigation_mammogram").item(0).getTextContent();
											String ecg=ele.getElementsByTagName("previnvestigation_ecg").item(0).getTextContent();
											String twdEcho=ele.getElementsByTagName("previnvestigation_2decho").item(0).getTextContent();
											String papMear=ele.getElementsByTagName("previnvestigation_papssmear").item(0).getTextContent();
											String usg=ele.getElementsByTagName("previnvestigation_usg").item(0).getTextContent();
											String previousInvDone="";
											if(bloodSugar.equalsIgnoreCase("True")){
												previousInvDone="BLOOD SUGAR";
											}
											if(bpMonitor.equalsIgnoreCase("True")){
												previousInvDone 	= previousInvDone+(previousInvDone.equals("") ? "" :",");
												previousInvDone=previousInvDone+"B.P MONITORING";
											}
											if(thdEcho.equalsIgnoreCase("True")){
												previousInvDone 	= previousInvDone+(previousInvDone.equals("") ? "" :",");
												previousInvDone=previousInvDone+"3D ECHO";
											}
											if(mamogram.equalsIgnoreCase("True")){
												previousInvDone 	= previousInvDone+(previousInvDone.equals("") ? "" :",");
												previousInvDone=previousInvDone+"MAMMOGRAM";
											}
											if(ecg.equalsIgnoreCase("True")){
												previousInvDone 	= previousInvDone+(previousInvDone.equals("") ? "" :",");
												previousInvDone=previousInvDone+"ECG";
											}
											if(twdEcho.equalsIgnoreCase("True")){
												previousInvDone 	= previousInvDone+(previousInvDone.equals("") ? "" :",");
												previousInvDone=previousInvDone+"2D ECHO";
											}
											if(papMear.equalsIgnoreCase("True")){
												previousInvDone 	= previousInvDone+(previousInvDone.equals("") ? "" :",");
												previousInvDone=previousInvDone+"PAP'S SMEAR";
											}
											if(usg.equalsIgnoreCase("True")){
												previousInvDone 	= previousInvDone+(previousInvDone.equals("") ? "" :",");
												previousInvDone=previousInvDone+"USG";
											}
											cl.setPreInvestigationDone(previousInvDone);
										//}
										//Risk Level
										String riskHigh=ele.getElementsByTagName("risk_high").item(0).getTextContent();
										String riskMedium=ele.getElementsByTagName("risk_medium").item(0).getTextContent();
										String riskLow=ele.getElementsByTagName("rsik_low").item(0).getTextContent();	
										if(riskHigh.equalsIgnoreCase("True")){
											cl.setRisk("HIGH");
										}else if(riskMedium.equalsIgnoreCase("True")){
											cl.setRisk("MEDIUM");
										}else if(riskLow.equalsIgnoreCase("True")){
											cl.setRisk("LOW");
										}
										
										//Risk FOR 
										String riskFor="";
										String diabetes=ele.getElementsByTagName("risk_for_diabetes").item(0).getTextContent();
										String cancer=ele.getElementsByTagName("risk_for_cancer").item(0).getTextContent();
										String hypertension=ele.getElementsByTagName("risk_for_hypertension").item(0).getTextContent();
										String cvd=ele.getElementsByTagName("risk_fro_cvd").item(0).getTextContent();
										String stroke=ele.getElementsByTagName("risk_for_stroke").item(0).getTextContent();
										String cad=ele.getElementsByTagName("risk_for_cad").item(0).getTextContent();
										String riskOther="";
										if(ele.getElementsByTagName("risk_for_others").item(0)!=null){
											riskOther=ele.getElementsByTagName("risk_for_others").item(0).getTextContent();
										}
										if(diabetes.equalsIgnoreCase("True")){
											riskFor		="DIABETES";
										}
										if(cancer.equalsIgnoreCase("True")){
											riskFor 	= riskFor+(riskFor.equals("") ? "" :",");
											riskFor		=riskFor+"CANCER";
										}
										if(hypertension.equalsIgnoreCase("True")){
											riskFor 	= riskFor+(riskFor.equals("") ? "" :",");
											riskFor		=riskFor+"HYPERTENSION";
										}
										if(cvd.equalsIgnoreCase("True")){
											riskFor 	= riskFor+(riskFor.equals("") ? "" :",");
											riskFor		=riskFor+"CVD";
										}
										if(stroke.equalsIgnoreCase("True")){
											riskFor 	= riskFor+(riskFor.equals("") ? "" :",");
											riskFor		=riskFor+"STROKE";
										}
										if(cad.equalsIgnoreCase("True")){
											riskFor 	= riskFor+(riskFor.equals("") ? "" :",");
											riskFor		=riskFor+"CAD";
										}
										if(riskOther.equalsIgnoreCase("True")){
											riskFor 	= riskFor+(riskFor.equals("") ? "" :",");
											riskFor		=riskFor+riskOther;
										}
										cl.setRiskFor(riskFor);
										
										//Councelling Needed
										String counsellingYes=ele.getElementsByTagName("counsellingneeded_yes").item(0).getTextContent();
										String counsellingNo=ele.getElementsByTagName("counsellingneeded_no").item(0).getTextContent();	
										if(counsellingYes.equalsIgnoreCase("True")){
											cl.setCounsellingNeed((byte)1);
										}else if(counsellingNo.equalsIgnoreCase("True")){
											cl.setCounsellingNeed((byte)0);
										}else{
											cl.setCounsellingNeed(null);
										}	
										//Follow up date
										if(ele.getElementsByTagName("followup_date").item(0)!=null && !ele.getElementsByTagName("followup_date").item(0).equals("")){
											String reviewDate=ele.getElementsByTagName("followup_date").item(0).getTextContent();
											if(reviewDate!=null && !reviewDate.equalsIgnoreCase("")){
												String day=reviewDate.substring(0,2);
												String mon=reviewDate.substring(2,4);
												String yea=reviewDate.substring(4,8);
												String followUpDate=day+"/"+mon+"/"+yea;
												SimpleDateFormat ssdf=new SimpleDateFormat("dd/MM/yyyy");
												cl.setReviewDate(ssdf.parse(followUpDate));
											}
										}
										
										cl.setPatientScreeningId(crId);
										cl.setTransactionId(Long.parseLong(formNumber));
										session.merge(cl);
										
										
										//Patient MedicalBack Ground
										PatientMedicalBackgroundTbl med=new PatientMedicalBackgroundTbl();
										PatientMedicalBackgroundTbl pmed=(PatientMedicalBackgroundTbl)session.createQuery("from PatientMedicalBackgroundTbl p where p.patientScreeningTbl.patientScreeningId='"+cl.getPatientScreeningId()+"'").uniqueResult();
										if(pmed!=null){
											med.setPatientMedicalBackgroundId(pmed.getPatientMedicalBackgroundId());
										}
										med.setPatientScreeningTbl(cl);
										String brProblemYes=ele.getElementsByTagName("breastproblem_yes").item(0).getTextContent();
										String brProblemNo=ele.getElementsByTagName("breastproblem_no").item(0).getTextContent();
										if(brProblemYes.equalsIgnoreCase("True")){
											med.setHasBreastProblem((byte)1);
										}else if(brProblemNo.equalsIgnoreCase("True")){
											med.setHasBreastProblem((byte)0);
										}else{
											med.setHasBreastProblem(null);
										}
										String mamogramYes=ele.getElementsByTagName("mammogram_yes").item(0).getTextContent();
										String mamogramNo=ele.getElementsByTagName("mammogram_no").item(0).getTextContent();
										if(mamogramYes.equalsIgnoreCase("True")){
											med.setMammogramDone((byte)1);
										}else if(mamogramNo.equalsIgnoreCase("True")){
											med.setMammogramDone((byte)0);
										}else{
											med.setMammogramDone(null);
										}
										String papssmearYes=ele.getElementsByTagName("papssmear_yes").item(0).getTextContent();
										String papssmearNo=ele.getElementsByTagName("papssmear_no").item(0).getTextContent();
										if(papssmearYes.equalsIgnoreCase("True")){
											med.setHadPapsSmear((byte)1);
										}else if(papssmearNo.equalsIgnoreCase("True")){
											med.setHadPapsSmear((byte)0);
										}else{
											med.setHadPapsSmear(null);
										}
										String bowelHabitYes=ele.getElementsByTagName("bowelhabit_yes").item(0).getTextContent();
										String bowelHabitNo=ele.getElementsByTagName("bowelhabit_no").item(0).getTextContent();
										if(bowelHabitYes.equalsIgnoreCase("True")){
											med.setIrregularBowelHabit((byte)1);
										}else if(bowelHabitNo.equalsIgnoreCase("True")){
											med.setIrregularBowelHabit((byte)0);
										}else{
											med.setIrregularBowelHabit(null);
										}
										String cronicCoughYes=ele.getElementsByTagName("chroniccough_yes").item(0).getTextContent();
										String cronicCoughNo=ele.getElementsByTagName("chroniccough_no").item(0).getTextContent();
										if(cronicCoughYes.equalsIgnoreCase("True")){
											med.setChronicCough((byte)1);
										}else if(cronicCoughNo.equalsIgnoreCase("True")){
											med.setChronicCough((byte)0);
										}else{
											med.setChronicCough(null);
										}
										if(ele.getElementsByTagName("age_coitus").item(0)!=null && !ele.getElementsByTagName("age_coitus").item(0).equals("")){
											String ageOfFirstCo=ele.getElementsByTagName("age_coitus").item(0).getTextContent();
											if(ageOfFirstCo!=null && !ageOfFirstCo.equalsIgnoreCase("")){
												med.setAgeOfFirstCoitus(Integer.parseInt(ageOfFirstCo));
											}
										}
										med.setGeneratedDate(new Date());
										session.merge(med);
										Saving in patient History Table
										
										
										//Patient Personal History 1003
										PatientPersonalHistoryTbl patHDiet=new PatientPersonalHistoryTbl();
										String dietVeg=ele.getElementsByTagName("dt_vegetarian").item(0).getTextContent();
										String dietNonVeg=ele.getElementsByTagName("dt_nonvegetarian").item(0).getTextContent();
										String dietMix=ele.getElementsByTagName("dt_mixed").item(0).getTextContent();
										boolean patDietFlag=false;
										String patDietText="";
										if(dietVeg.equalsIgnoreCase("True")){
											patDietFlag=true;
											patDietText="Vegetarian";
										}else if(dietNonVeg.equalsIgnoreCase("True")){
											patDietFlag=true;
											patDietText="Non Vegetarian";
										}else if(dietMix.equalsIgnoreCase("True")){
											patDietFlag=true;
											patDietText="Mixed";
										}
										PatientPersonalHistoryTbl prePatHDiet = (PatientPersonalHistoryTbl)session.createQuery("from PatientPersonalHistoryTbl p where p.masterPersonalHistoryTbl.personalHistoryId=1003 and p.dcId='"+cl.getPatientScreeningId()+"'").uniqueResult();
										if(patDietFlag){
											if(prePatHDiet!=null){
												patHDiet.setId(prePatHDiet.getId());
											}
											MasterPersonalHistoryTbl perHis =new MasterPersonalHistoryTbl();
											perHis.setPersonalHistoryId(1003);
											patHDiet.setMasterPersonalHistoryTbl(perHis);
											patHDiet.setDescription(patDietText);
											patHDiet.setPatientDetailsTbl(pat);
											patHDiet.setEpisodeDetailsTbl(ep);
											patHDiet.setDcId(cl.getPatientScreeningId());
											session.merge(patHDiet);
										}else if(prePatHDiet!=null){
											session.delete(prePatHDiet);
										}
										
										//Patient Personal History 1001
										PatientPersonalHistoryTbl patHTob=new PatientPersonalHistoryTbl();
										String tobbaco=ele.getElementsByTagName("tobacco_yes").item(0).getTextContent();
										if(tobbaco.equalsIgnoreCase("True")){
											PatientPersonalHistoryTbl prePatHTob = (PatientPersonalHistoryTbl)session.createQuery("from PatientPersonalHistoryTbl p where p.masterPersonalHistoryTbl.personalHistoryId=1001 and p.dcId='"+cl.getPatientScreeningId()+"'").uniqueResult();
											if(prePatHDiet!=null){
												patHTob.setId(prePatHTob.getId());
											}
											MasterPersonalHistoryTbl perHis =new MasterPersonalHistoryTbl();
											perHis.setPersonalHistoryId(1001);
											patHTob.setMasterPersonalHistoryTbl(perHis);
											patHTob.setPatientDetailsTbl(pat);
											patHTob.setEpisodeDetailsTbl(ep);
											patHTob.setDcId(cl.getPatientScreeningId());
											session.merge(patHTob);
										}else if(prePatHTob!=null){
											session.delete(prePatHTob);
											
										}
										
										//Patient Personal History 1004
										PatientPersonalHistoryTbl patHAlc=new PatientPersonalHistoryTbl();
										String alchohol=ele.getElementsByTagName("alcohol_yes").item(0).getTextContent();
										if(alchohol.equalsIgnoreCase("True")){
											PatientPersonalHistoryTbl prePatHAlc = (PatientPersonalHistoryTbl)session.createQuery("from PatientPersonalHistoryTbl p where p.masterPersonalHistoryTbl.personalHistoryId=1004 and p.dcId='"+cl.getPatientScreeningId()+"'").uniqueResult();
											if(prePatHAlc!=null){
												patHAlc.setId(prePatHAlc.getId());
											}
											String social=ele.getElementsByTagName("alcohol_social").item(0).getTextContent();
											String regular=ele.getElementsByTagName("alcohol_regular").item(0).getTextContent();
											String alchoholDesc="";
											if(regular.equalsIgnoreCase("True")){
												alchoholDesc="REGULAR";
											}else if(social.equalsIgnoreCase("True")){
												alchoholDesc="SOCIAL";
											}
											MasterPersonalHistoryTbl perHis =new MasterPersonalHistoryTbl();
											perHis.setPersonalHistoryId(1004);
											patHAlc.setMasterPersonalHistoryTbl(perHis);
											patHAlc.setPatientDetailsTbl(pat);
											patHAlc.setEpisodeDetailsTbl(ep);
											patHAlc.setDcId(cl.getPatientScreeningId());
											patHAlc.setDescription(alchoholDesc);
											session.merge(patHAlc);
										}else if(prePatHTob!=null){
											session.delete(prePatHTob);
											
										}
										
										//Patient Personal History 1005
										PatientPersonalHistoryTbl patHDrug=new PatientPersonalHistoryTbl();
										String drug=ele.getElementsByTagName("recreationaldrugs_yes").item(0).getTextContent();
										if(drug.equalsIgnoreCase("True")){
											PatientPersonalHistoryTbl prePatHDrug = (PatientPersonalHistoryTbl)session.createQuery("from PatientPersonalHistoryTbl p where p.masterPersonalHistoryTbl.personalHistoryId=1005 and p.dcId='"+cl.getPatientScreeningId()+"'").uniqueResult();
											if(prePatHDrug!=null){
												patHDrug.setId(prePatHDrug.getId());
											}
											MasterPersonalHistoryTbl perHis =new MasterPersonalHistoryTbl();
											perHis.setPersonalHistoryId(1005);
											patHDrug.setMasterPersonalHistoryTbl(perHis);
											patHDrug.setPatientDetailsTbl(pat);
											patHDrug.setEpisodeDetailsTbl(ep);
											patHDrug.setDcId(cl.getPatientScreeningId());
											session.merge(patHDrug);
										}else if(prePatHTob!=null){
											session.delete(prePatHTob);
											
										}
										
										//Patient Personal History 1008
										PatientPersonalHistoryTbl patHpartner=new PatientPersonalHistoryTbl();
										String partnerSingle=ele.getElementsByTagName("partner_single").item(0).getTextContent();
										String partnerdouble=ele.getElementsByTagName("partner_multiple").item(0).getTextContent();
										boolean patPartnerFlag=false;
										String patPartnetText="";
										if(partnerSingle.equalsIgnoreCase("True")){
											patPartnerFlag=true;
											patPartnetText="SINGLE";
										}else if(partnerdouble.equalsIgnoreCase("True")){
											patPartnerFlag=true;
											patPartnetText="MULTIPLE";
										}
										PatientPersonalHistoryTbl prePatHPartner = (PatientPersonalHistoryTbl)session.createQuery("from PatientPersonalHistoryTbl p where p.masterPersonalHistoryTbl.personalHistoryId=1008 and p.dcId='"+cl.getPatientScreeningId()+"'").uniqueResult();
										if(patPartnerFlag){
											if(prePatHPartner!=null){
												patHpartner.setId(prePatHPartner.getId());
											}
											MasterPersonalHistoryTbl perHis =new MasterPersonalHistoryTbl();
											perHis.setPersonalHistoryId(1008);
											patHpartner.setMasterPersonalHistoryTbl(perHis);
											patHpartner.setDescription(patPartnetText);
											patHpartner.setPatientDetailsTbl(pat);
											patHpartner.setEpisodeDetailsTbl(ep);
											patHpartner.setDcId(cl.getPatientScreeningId());
											session.merge(patHpartner);
										}else if(prePatHPartner!=null){
											session.delete(prePatHPartner);
										}
										
										//Saving Vitals of patient
										PatientVitalsTbl patPrevVital=(PatientVitalsTbl)session.createQuery("from PatientVitalsTbl p where p.patientScreeningTbl.patientScreeningId='"+cl.getPatientScreeningId()+"'").uniqueResult();
										PatientVitalsTbl patVital=new PatientVitalsTbl();
										boolean vitalFlag=false;
										if(ele.getElementsByTagName("pulse").item(0)!=null && !ele.getElementsByTagName("pulse").item(0).equals("")){
											String vitalPulse=ele.getElementsByTagName("pulse").item(0).getTextContent();
											if(vitalPulse!=null && !vitalPulse.equalsIgnoreCase("")){
												patVital.setPulseRate(Integer.parseInt(vitalPulse));
												vitalFlag=true;
											}
										}
										if(ele.getElementsByTagName("bp-1").item(0)!=null && !ele.getElementsByTagName("bp-1").item(0).equals("")){
											String bp1=ele.getElementsByTagName("bp-1").item(0).getTextContent();
											if(bp1!=null && !bp1.equalsIgnoreCase("")){
												patVital.setBpSbp(Integer.parseInt(bp1));
												vitalFlag=true;
											}
										
										}
										if(ele.getElementsByTagName("bp-2").item(0)!=null && !ele.getElementsByTagName("bp-2").item(0).equals("")){
											String bp2=ele.getElementsByTagName("bp-2").item(0).getTextContent();
											if(bp2!=null && !bp2.equalsIgnoreCase("")){
												patVital.setBpDbp(Integer.parseInt(bp2));
												vitalFlag=true;
											}
										}
										if(ele.getElementsByTagName("rr").item(0)!=null && !ele.getElementsByTagName("rr").item(0).equals("")){
											String respiratoryRate=ele.getElementsByTagName("rr").item(0).getTextContent();
											if(respiratoryRate!=null && !respiratoryRate.equalsIgnoreCase("")){
												patVital.setRespiratoryRate(Integer.parseInt(respiratoryRate));
												vitalFlag=true;
											}
										}
										if(ele.getElementsByTagName("heart_rate").item(0)!=null && !ele.getElementsByTagName("heart_rate").item(0).equals("")){
											String heartRate=ele.getElementsByTagName("heart_rate").item(0).getTextContent();
											if(heartRate!=null && !heartRate.equalsIgnoreCase("")){
												patVital.setHeartRate(Integer.parseInt(heartRate));
												vitalFlag=true;
											}
										}
										if(ele.getElementsByTagName("temp").item(0)!=null && !ele.getElementsByTagName("temp").item(0).equals("")){
											String temp=ele.getElementsByTagName("temp").item(0).getTextContent();
											if(temp!=null && !temp.equalsIgnoreCase("")){
												patVital.setTemperature(Double.parseDouble(temp));
												vitalFlag=true;
											}
										}
										
										if(vitalFlag){
											patVital.setPatientDetailsTbl(pat);
											patVital.setEpisodeDetailsTbl(ep);
											patVital.setGeneratedDate(new Date());
											patVital.setGeneratedBy("Digital Pen");
											patVital.setGeneratedTime(new Date());
											patVital.setVitalDate(new Date());
											SimpleDateFormat hsdf=new SimpleDateFormat("HH:mm:SS");
											patVital.setVitalTime(hsdf.format(new Date()));
											BookBedTbl bed=(BookBedTbl)session.createQuery("from BookBedTbl b where b.patientDetailsTbl.patientId='"+pat.getPatientId()+"' and b.episodeDetailsTbl.episodeId='"+ep.getEpisodeId()+"'").uniqueResult();
											if(bed!=null){
												patVital.setMasterBedTbl(bed.getMasterBedTbl());
												patVital.setMasterWardTbl(bed.getMasterWardTbl());
												patVital.setMasterDepartmentTbl(bed.getMasterDepartmentTbl());
												patVital.setEmpDetailsTblByConsultantId(bed.getEmpDetailsTbl());
											}
											patVital.setPatientScreeningTbl(cl);
											if(patPrevVital!=null){
												patVital.setId(patPrevVital.getId());
												session.merge(patVital);
											}else{ 
												String vitalId="";
												 NumberRangesTbl nrange=new NumberRangesTbl();
												 nrange=(NumberRangesTbl)session.createQuery(" from NumberRangesTbl n where n.masterServiceEntityTbl.serviceEntityId=1001 and year="+year+" and n.masterDocumentTypeTbl.documentTypeId=(select d.masterDocumentTypeTbl.documentTypeId from DocumentTransactionTbl d where d.masterTransactionTypesTbl.transactionTypeId=1018)").uniqueResult();	
												 if(nrange!=null){
													 if(nrange.getCurrentNo().equals("000000")){
														 vitalId=nrange.getPrefix()+nrange.getFromNo();
													 }else if(Long.parseLong(nrange.getCurrentNo())<Long.parseLong(nrange.getToNo())){
														 vitalId=nrange.getPrefix()+String.valueOf(Long.parseLong(nrange.getCurrentNo())+1);
													 }
													 long currentRunNo=Long.parseLong(vitalId.substring(4));
													 Query qry = session.createQuery("update NumberRangesTbl n set n.currentNo="+currentRunNo+" where n.masterServiceEntityTbl.serviceEntityId=1001 and year="+year+" and n.masterDocumentTypeTbl.documentTypeId=(select d.masterDocumentTypeTbl.documentTypeId from DocumentTransactionTbl d where d.masterTransactionTypesTbl.transactionTypeId=1018)");
													 qry.executeUpdate();
													 patVital.setId(vitalId);
													 session.save(patVital);
												 }
											}
										}else if(patPrevVital!=null){
											session.delete(patVital);
										}
										
										Patient Family Histor Details Saving.
										//Not done update----
										//Family History HyperTension
										String hypTenFam=ele.getElementsByTagName("R03_0").item(0).getTextContent();
										if(hypTenFam.equalsIgnoreCase("True")){
											MasterIcdCodesTbl hypTenIcd=(MasterIcdCodesTbl)session.createQuery("from MasterIcdCodesTbl i where i.icdCodeShortDesc='R03.0'").uniqueResult();
											// Hypertension Father
											String fatHypTen=ele.getElementsByTagName("R03_0_1012").item(0).getTextContent();
											PatientFamilyHistoryTbl prefatHis=(PatientFamilyHistoryTbl)session.createQuery("from PatientFamilyHistoryTbl p where p.dcId='"+cl.getPatientScreeningId()+"' and p.relation='Father' and p.masterIcdCodesTbl.icdCodeId="+hypTenIcd.getIcdCodeId()+"").uniqueResult();
											if(fatHypTen.equalsIgnoreCase("True")){
												PatientFamilyHistoryTbl fatHis=new PatientFamilyHistoryTbl();
												if(prefatHis!=null){
													fatHis.setId(prefatHis.getId());
												}
												fatHis.setPatientDetailsTbl(pat);
												fatHis.setEpisodeDetailsTbl(ep);
												fatHis.setMasterIcdCodesTbl(hypTenIcd);
												fatHis.setDcId(cl.getPatientScreeningId());
												fatHis.setRelation("Father");
												fatHis.setDescription("");
												session.merge(fatHis);
											}else if(prefatHis!=null){
												session.delete(prefatHis);
											}
											
											// Hypertension Mother
											String motHypTen=ele.getElementsByTagName("R03_0_1002").item(0).getTextContent();
											PatientFamilyHistoryTbl premotHis=(PatientFamilyHistoryTbl)session.createQuery("from PatientFamilyHistoryTbl p where p.dcId='"+cl.getPatientScreeningId()+"' and p.relation='Mother' and p.masterIcdCodesTbl.icdCodeId="+hypTenIcd.getIcdCodeId()+"").uniqueResult();
											if(motHypTen.equalsIgnoreCase("True")){
												PatientFamilyHistoryTbl motHis=new PatientFamilyHistoryTbl();
												if(premotHis!=null){
													motHis.setId(premotHis.getId());
												}
												motHis.setPatientDetailsTbl(pat);
												motHis.setEpisodeDetailsTbl(ep);
												motHis.setMasterIcdCodesTbl(hypTenIcd);
												motHis.setDcId(cl.getPatientScreeningId());
												motHis.setRelation("Mother");
												motHis.setDescription("");
												session.merge(motHis);
											}else if(premotHis!=null){
												session.delete(premotHis);
											}
											
											// Hypertension Mat Grand Father
											String matGfHypTen=ele.getElementsByTagName("R03_0_1013").item(0).getTextContent();
											PatientFamilyHistoryTbl prematGfHis=(PatientFamilyHistoryTbl)session.createQuery("from PatientFamilyHistoryTbl p where p.dcId='"+cl.getPatientScreeningId()+"' and p.relation='Maternal Grand Father' and p.masterIcdCodesTbl.icdCodeId="+hypTenIcd.getIcdCodeId()+"").uniqueResult();
											if(matGfHypTen.equalsIgnoreCase("True")){
												PatientFamilyHistoryTbl matGfHis=new PatientFamilyHistoryTbl();
												if(prematGfHis!=null){
													matGfHis.setId(prematGfHis.getId());
												}
												matGfHis.setPatientDetailsTbl(pat);
												matGfHis.setEpisodeDetailsTbl(ep);
												matGfHis.setMasterIcdCodesTbl(hypTenIcd);
												matGfHis.setDcId(cl.getPatientScreeningId());
												matGfHis.setRelation("Maternal Grand Father");
												matGfHis.setDescription("");
												session.merge(matGfHis);
											}else if(prematGfHis!=null){
												session.delete(prematGfHis);
											}
											
											// Hypertension Mat Grand Mother
											String matGmHypTen=ele.getElementsByTagName("R03_0_1014").item(0).getTextContent();
											PatientFamilyHistoryTbl prematGmHis=(PatientFamilyHistoryTbl)session.createQuery("from PatientFamilyHistoryTbl p where p.dcId='"+cl.getPatientScreeningId()+"' and p.relation='Maternal Grand Mother' and p.masterIcdCodesTbl.icdCodeId="+hypTenIcd.getIcdCodeId()+"").uniqueResult();
											if(matGmHypTen.equalsIgnoreCase("True")){
												PatientFamilyHistoryTbl matGmHis=new PatientFamilyHistoryTbl();
												if(prematGmHis!=null){
													matGmHis.setId(prematGmHis.getId());
												}
												matGmHis.setPatientDetailsTbl(pat);
												matGmHis.setEpisodeDetailsTbl(ep);
												matGmHis.setMasterIcdCodesTbl(hypTenIcd);
												matGmHis.setDcId(cl.getPatientScreeningId());
												matGmHis.setRelation("Maternal Grand Mother");
												matGmHis.setDescription("");
												session.merge(matGmHis);
											}else if(prematGmHis!=null){
												session.delete(prematGmHis);
											}
											
											// Hypertension Pat Grand Father
											String patGfHypTen=ele.getElementsByTagName("R03_0_1015").item(0).getTextContent();
											PatientFamilyHistoryTbl prepatGfHis=(PatientFamilyHistoryTbl)session.createQuery("from PatientFamilyHistoryTbl p where p.dcId='"+cl.getPatientScreeningId()+"' and p.relation='Paternal Grand Father' and p.masterIcdCodesTbl.icdCodeId="+hypTenIcd.getIcdCodeId()+"").uniqueResult();
											if(patGfHypTen.equalsIgnoreCase("True")){
												PatientFamilyHistoryTbl patGfHis=new PatientFamilyHistoryTbl();
												if(prepatGfHis!=null){
													patGfHis.setId(prepatGfHis.getId());
												}
												patGfHis.setPatientDetailsTbl(pat);
												patGfHis.setEpisodeDetailsTbl(ep);
												patGfHis.setMasterIcdCodesTbl(hypTenIcd);
												patGfHis.setDcId(cl.getPatientScreeningId());
												patGfHis.setRelation("Paternal Grand Father");
												patGfHis.setDescription("");
												session.merge(patGfHis);
											}else if(prepatGfHis!=null){
												session.delete(prepatGfHis);
											}
											
											// Hypertension Pat Grand Mother
											String patGmHypTen=ele.getElementsByTagName("R03_0_1016").item(0).getTextContent();
											PatientFamilyHistoryTbl prepatGmHis=(PatientFamilyHistoryTbl)session.createQuery("from PatientFamilyHistoryTbl p where p.dcId='"+cl.getPatientScreeningId()+"' and p.relation='Paternal Grand Mother' and p.masterIcdCodesTbl.icdCodeId="+hypTenIcd.getIcdCodeId()+"").uniqueResult();
											if(patGmHypTen.equalsIgnoreCase("True")){
												PatientFamilyHistoryTbl patGmHis=new PatientFamilyHistoryTbl();
												if(prepatGmHis!=null){
													patGmHis.setId(prepatGmHis.getId());
												}
												patGmHis.setPatientDetailsTbl(pat);
												patGmHis.setEpisodeDetailsTbl(ep);
												patGmHis.setMasterIcdCodesTbl(hypTenIcd);
												patGmHis.setDcId(cl.getPatientScreeningId());
												patGmHis.setRelation("Paternal Grand Mother");
												patGmHis.setDescription("");
												session.merge(patGmHis);
											}else if(prepatGmHis!=null){
												session.delete(prepatGmHis);
											}
										}
										
										
										//Family DIABETES MELLITUS
										String diaMelFam=ele.getElementsByTagName("R73_0").item(0).getTextContent();
										if(diaMelFam.equalsIgnoreCase("True")){
											MasterIcdCodesTbl hypTenIcd=(MasterIcdCodesTbl)session.createQuery("from MasterIcdCodesTbl i where i.icdCodeShortDesc='R73.0'").uniqueResult();
											
											// DIABETES MELLITUS Father
											String fatHypTen=ele.getElementsByTagName("R73_0_1012").item(0).getTextContent();
											PatientFamilyHistoryTbl prefatHis=(PatientFamilyHistoryTbl)session.createQuery("from PatientFamilyHistoryTbl p where p.dcId='"+cl.getPatientScreeningId()+"' and p.relation='Father' and p.masterIcdCodesTbl.icdCodeId="+hypTenIcd.getIcdCodeId()+"").uniqueResult();
											if(fatHypTen.equalsIgnoreCase("True")){
												PatientFamilyHistoryTbl fatHis=new PatientFamilyHistoryTbl();
												if(prefatHis!=null){
													fatHis.setId(prefatHis.getId());
												}
												fatHis.setPatientDetailsTbl(pat);
												fatHis.setEpisodeDetailsTbl(ep);
												fatHis.setMasterIcdCodesTbl(hypTenIcd);
												fatHis.setDcId(cl.getPatientScreeningId());
												fatHis.setRelation("Father");
												fatHis.setDescription("");
												session.merge(fatHis);
											}else if(prefatHis!=null){
												session.delete(prefatHis);
											}
											
											// DIABETES MELLITUS Mother
											String motHypTen=ele.getElementsByTagName("R73_0_1002").item(0).getTextContent();
											PatientFamilyHistoryTbl premotHis=(PatientFamilyHistoryTbl)session.createQuery("from PatientFamilyHistoryTbl p where p.dcId='"+cl.getPatientScreeningId()+"' and p.relation='Mother' and p.masterIcdCodesTbl.icdCodeId="+hypTenIcd.getIcdCodeId()+"").uniqueResult();
											if(motHypTen.equalsIgnoreCase("True")){
												PatientFamilyHistoryTbl motHis=new PatientFamilyHistoryTbl();
												if(premotHis!=null){
													motHis.setId(premotHis.getId());
												}
												motHis.setPatientDetailsTbl(pat);
												motHis.setEpisodeDetailsTbl(ep);
												motHis.setMasterIcdCodesTbl(hypTenIcd);
												motHis.setDcId(cl.getPatientScreeningId());
												motHis.setRelation("Mother");
												motHis.setDescription("");
												session.merge(motHis);
											}else if(premotHis!=null){
												session.delete(premotHis);
											}
											
											// DIABETES MELLITUS Mat Grand Father
											String matGfHypTen=ele.getElementsByTagName("R73_0_1013").item(0).getTextContent();
											PatientFamilyHistoryTbl prematGfHis=(PatientFamilyHistoryTbl)session.createQuery("from PatientFamilyHistoryTbl p where p.dcId='"+cl.getPatientScreeningId()+"' and p.relation='Maternal Grand Father' and p.masterIcdCodesTbl.icdCodeId="+hypTenIcd.getIcdCodeId()+"").uniqueResult();
											if(matGfHypTen.equalsIgnoreCase("True")){
												PatientFamilyHistoryTbl matGfHis=new PatientFamilyHistoryTbl();
												if(prematGfHis!=null){
													matGfHis.setId(prematGfHis.getId());
												}
												matGfHis.setPatientDetailsTbl(pat);
												matGfHis.setEpisodeDetailsTbl(ep);
												matGfHis.setMasterIcdCodesTbl(hypTenIcd);
												matGfHis.setDcId(cl.getPatientScreeningId());
												matGfHis.setRelation("Maternal Grand Father");
												matGfHis.setDescription("");
												session.merge(matGfHis);
											}else if(prematGfHis!=null){
												session.delete(prematGfHis);
											}
											
											// DIABETES MELLITUS Mat Grand Mother
											String matGmHypTen=ele.getElementsByTagName("R73_0_1014").item(0).getTextContent();
											PatientFamilyHistoryTbl prematGmHis=(PatientFamilyHistoryTbl)session.createQuery("from PatientFamilyHistoryTbl p where p.dcId='"+cl.getPatientScreeningId()+"' and p.relation='Maternal Grand Mother' and p.masterIcdCodesTbl.icdCodeId="+hypTenIcd.getIcdCodeId()+"").uniqueResult();
											if(matGmHypTen.equalsIgnoreCase("True")){
												PatientFamilyHistoryTbl matGmHis=new PatientFamilyHistoryTbl();
												if(prematGmHis!=null){
													matGmHis.setId(prematGmHis.getId());
												}
												matGmHis.setPatientDetailsTbl(pat);
												matGmHis.setEpisodeDetailsTbl(ep);
												matGmHis.setMasterIcdCodesTbl(hypTenIcd);
												matGmHis.setDcId(cl.getPatientScreeningId());
												matGmHis.setRelation("Maternal Grand Mother");
												matGmHis.setDescription("");
												session.merge(matGmHis);
											}else if(prematGmHis!=null){
												session.delete(prematGmHis);
											}
											
											// DIABETES MELLITUS Pat Grand Father
											String patGfHypTen=ele.getElementsByTagName("R73_0_1015").item(0).getTextContent();
											PatientFamilyHistoryTbl prepatGfHis=(PatientFamilyHistoryTbl)session.createQuery("from PatientFamilyHistoryTbl p where p.dcId='"+cl.getPatientScreeningId()+"' and p.relation='Paternal Grand Father' and p.masterIcdCodesTbl.icdCodeId="+hypTenIcd.getIcdCodeId()+"").uniqueResult();
											if(patGfHypTen.equalsIgnoreCase("True")){
												PatientFamilyHistoryTbl patGfHis=new PatientFamilyHistoryTbl();
												if(prepatGfHis!=null){
													patGfHis.setId(prepatGfHis.getId());
												}
												patGfHis.setPatientDetailsTbl(pat);
												patGfHis.setEpisodeDetailsTbl(ep);
												patGfHis.setMasterIcdCodesTbl(hypTenIcd);
												patGfHis.setDcId(cl.getPatientScreeningId());
												patGfHis.setRelation("Paternal Grand Father");
												patGfHis.setDescription("");
												session.merge(patGfHis);
											}else if(prepatGfHis!=null){
												session.delete(prepatGfHis);
											}
											
											// DIABETES MELLITUS Pat Grand Mother
											String patGmHypTen=ele.getElementsByTagName("R73_0_1016").item(0).getTextContent();
											PatientFamilyHistoryTbl prepatGmHis=(PatientFamilyHistoryTbl)session.createQuery("from PatientFamilyHistoryTbl p where p.dcId='"+cl.getPatientScreeningId()+"' and p.relation='Paternal Grand Mother' and p.masterIcdCodesTbl.icdCodeId="+hypTenIcd.getIcdCodeId()+"").uniqueResult();
											if(patGmHypTen.equalsIgnoreCase("True")){
												PatientFamilyHistoryTbl patGmHis=new PatientFamilyHistoryTbl();
												if(prepatGmHis!=null){
													patGmHis.setId(prepatGmHis.getId());
												}
												patGmHis.setPatientDetailsTbl(pat);
												patGmHis.setEpisodeDetailsTbl(ep);
												patGmHis.setMasterIcdCodesTbl(hypTenIcd);
												patGmHis.setDcId(cl.getPatientScreeningId());
												patGmHis.setRelation("Paternal Grand Mother");
												patGmHis.setDescription("");
												session.merge(patGmHis);
											}else if(prepatGmHis!=null){
												session.delete(prepatGmHis);
											}
										}
										
										//Family OBESITY
										String obesityFam=ele.getElementsByTagName("E66_9").item(0).getTextContent();
										if(obesityFam.equalsIgnoreCase("True")){
											MasterIcdCodesTbl hypTenIcd=(MasterIcdCodesTbl)session.createQuery("from MasterIcdCodesTbl i where i.icdCodeShortDesc='E66.9'").uniqueResult();
											
											// OBESITY Father
											String fatHypTen=ele.getElementsByTagName("E66_9_1012").item(0).getTextContent();
											PatientFamilyHistoryTbl prefatHis=(PatientFamilyHistoryTbl)session.createQuery("from PatientFamilyHistoryTbl p where p.dcId='"+cl.getPatientScreeningId()+"' and p.relation='Father' and p.masterIcdCodesTbl.icdCodeId="+hypTenIcd.getIcdCodeId()+"").uniqueResult();
											if(fatHypTen.equalsIgnoreCase("True")){
												PatientFamilyHistoryTbl fatHis=new PatientFamilyHistoryTbl();
												if(prefatHis!=null){
													fatHis.setId(prefatHis.getId());
												}
												fatHis.setPatientDetailsTbl(pat);
												fatHis.setEpisodeDetailsTbl(ep);
												fatHis.setMasterIcdCodesTbl(hypTenIcd);
												fatHis.setDcId(cl.getPatientScreeningId());
												fatHis.setRelation("Father");
												fatHis.setDescription("");
												session.merge(fatHis);
											}else if(prefatHis!=null){
												session.delete(prefatHis);
											}
											
											// OBESITY Mother
											String motHypTen=ele.getElementsByTagName("E66_9_1002").item(0).getTextContent();
											PatientFamilyHistoryTbl premotHis=(PatientFamilyHistoryTbl)session.createQuery("from PatientFamilyHistoryTbl p where p.dcId='"+cl.getPatientScreeningId()+"' and p.relation='Mother' and p.masterIcdCodesTbl.icdCodeId="+hypTenIcd.getIcdCodeId()+"").uniqueResult();
											if(motHypTen.equalsIgnoreCase("True")){
												PatientFamilyHistoryTbl motHis=new PatientFamilyHistoryTbl();
												if(premotHis!=null){
													motHis.setId(premotHis.getId());
												}
												motHis.setPatientDetailsTbl(pat);
												motHis.setEpisodeDetailsTbl(ep);
												motHis.setMasterIcdCodesTbl(hypTenIcd);
												motHis.setDcId(cl.getPatientScreeningId());
												motHis.setRelation("Mother");
												motHis.setDescription("");
												session.merge(motHis);
											}else if(premotHis!=null){
												session.delete(premotHis);
											}
											
											// OBESITY Mat Grand Father
											String matGfHypTen=ele.getElementsByTagName("E66_9_1013").item(0).getTextContent();
											PatientFamilyHistoryTbl prematGfHis=(PatientFamilyHistoryTbl)session.createQuery("from PatientFamilyHistoryTbl p where p.dcId='"+cl.getPatientScreeningId()+"' and p.relation='Maternal Grand Father' and p.masterIcdCodesTbl.icdCodeId="+hypTenIcd.getIcdCodeId()+"").uniqueResult();
											if(matGfHypTen.equalsIgnoreCase("True")){
												PatientFamilyHistoryTbl matGfHis=new PatientFamilyHistoryTbl();
												if(prematGfHis!=null){
													matGfHis.setId(prematGfHis.getId());
												}
												matGfHis.setPatientDetailsTbl(pat);
												matGfHis.setEpisodeDetailsTbl(ep);
												matGfHis.setMasterIcdCodesTbl(hypTenIcd);
												matGfHis.setDcId(cl.getPatientScreeningId());
												matGfHis.setRelation("Maternal Grand Father");
												matGfHis.setDescription("");
												session.merge(matGfHis);
											}else if(prematGfHis!=null){
												session.delete(prematGfHis);
											}
											
											// OBESITY Mat Grand Mother
											String matGmHypTen=ele.getElementsByTagName("E66_9_1014").item(0).getTextContent();
											PatientFamilyHistoryTbl prematGmHis=(PatientFamilyHistoryTbl)session.createQuery("from PatientFamilyHistoryTbl p where p.dcId='"+cl.getPatientScreeningId()+"' and p.relation='Maternal Grand Mother' and p.masterIcdCodesTbl.icdCodeId="+hypTenIcd.getIcdCodeId()+"").uniqueResult();
											if(matGmHypTen.equalsIgnoreCase("True")){
												PatientFamilyHistoryTbl matGmHis=new PatientFamilyHistoryTbl();
												if(prematGmHis!=null){
													matGmHis.setId(prematGmHis.getId());
												}
												matGmHis.setPatientDetailsTbl(pat);
												matGmHis.setEpisodeDetailsTbl(ep);
												matGmHis.setMasterIcdCodesTbl(hypTenIcd);
												matGmHis.setDcId(cl.getPatientScreeningId());
												matGmHis.setRelation("Maternal Grand Mother");
												matGmHis.setDescription("");
												session.merge(matGmHis);
											}else if(prematGmHis!=null){
												session.delete(prematGmHis);
											}
											
											// OBESITY Pat Grand Father
											String patGfHypTen=ele.getElementsByTagName("E66_9_1015").item(0).getTextContent();
											PatientFamilyHistoryTbl prepatGfHis=(PatientFamilyHistoryTbl)session.createQuery("from PatientFamilyHistoryTbl p where p.dcId='"+cl.getPatientScreeningId()+"' and p.relation='Paternal Grand Father' and p.masterIcdCodesTbl.icdCodeId="+hypTenIcd.getIcdCodeId()+"").uniqueResult();
											if(patGfHypTen.equalsIgnoreCase("True")){
												PatientFamilyHistoryTbl patGfHis=new PatientFamilyHistoryTbl();
												if(prepatGfHis!=null){
													patGfHis.setId(prepatGfHis.getId());
												}
												patGfHis.setPatientDetailsTbl(pat);
												patGfHis.setEpisodeDetailsTbl(ep);
												patGfHis.setMasterIcdCodesTbl(hypTenIcd);
												patGfHis.setDcId(cl.getPatientScreeningId());
												patGfHis.setRelation("Paternal Grand Father");
												patGfHis.setDescription("");
												session.merge(patGfHis);
											}else if(prepatGfHis!=null){
												session.delete(prepatGfHis);
											}
											
											// OBESITY Pat Grand Mother
											String patGmHypTen=ele.getElementsByTagName("E66_9_1016").item(0).getTextContent();
											PatientFamilyHistoryTbl prepatGmHis=(PatientFamilyHistoryTbl)session.createQuery("from PatientFamilyHistoryTbl p where p.dcId='"+cl.getPatientScreeningId()+"' and p.relation='Paternal Grand Mother' and p.masterIcdCodesTbl.icdCodeId="+hypTenIcd.getIcdCodeId()+"").uniqueResult();
											if(patGmHypTen.equalsIgnoreCase("True")){
												PatientFamilyHistoryTbl patGmHis=new PatientFamilyHistoryTbl();
												if(prepatGmHis!=null){
													patGmHis.setId(prepatGmHis.getId());
												}
												patGmHis.setPatientDetailsTbl(pat);
												patGmHis.setEpisodeDetailsTbl(ep);
												patGmHis.setMasterIcdCodesTbl(hypTenIcd);
												patGmHis.setDcId(cl.getPatientScreeningId());
												patGmHis.setRelation("Paternal Grand Mother");
												patGmHis.setDescription("");
												session.merge(patGmHis);
											}else if(prepatGmHis!=null){
												session.delete(prepatGmHis);
											}
										}
										
										//Family C V D
										String cvdFam=ele.getElementsByTagName("Z03_5").item(0).getTextContent();
										if(cvdFam.equalsIgnoreCase("True")){
											MasterIcdCodesTbl hypTenIcd=(MasterIcdCodesTbl)session.createQuery("from MasterIcdCodesTbl i where i.icdCodeShortDesc='Z03.5'").uniqueResult();
											
											// C V D Father
											String fatHypTen=ele.getElementsByTagName("Z03_5_1012").item(0).getTextContent();
											PatientFamilyHistoryTbl prefatHis=(PatientFamilyHistoryTbl)session.createQuery("from PatientFamilyHistoryTbl p where p.dcId='"+cl.getPatientScreeningId()+"' and p.relation='Father' and p.masterIcdCodesTbl.icdCodeId="+hypTenIcd.getIcdCodeId()+"").uniqueResult();
											if(fatHypTen.equalsIgnoreCase("True")){
												PatientFamilyHistoryTbl fatHis=new PatientFamilyHistoryTbl();
												if(prefatHis!=null){
													fatHis.setId(prefatHis.getId());
												}
												fatHis.setPatientDetailsTbl(pat);
												fatHis.setEpisodeDetailsTbl(ep);
												fatHis.setMasterIcdCodesTbl(hypTenIcd);
												fatHis.setDcId(cl.getPatientScreeningId());
												fatHis.setRelation("Father");
												fatHis.setDescription("");
												session.merge(fatHis);
											}else if(prefatHis!=null){
												session.delete(prefatHis);
											}
											
											// C V D Mother
											String motHypTen=ele.getElementsByTagName("Z03_5_1002").item(0).getTextContent();
											PatientFamilyHistoryTbl premotHis=(PatientFamilyHistoryTbl)session.createQuery("from PatientFamilyHistoryTbl p where p.dcId='"+cl.getPatientScreeningId()+"' and p.relation='Mother' and p.masterIcdCodesTbl.icdCodeId="+hypTenIcd.getIcdCodeId()+"").uniqueResult();
											if(motHypTen.equalsIgnoreCase("True")){
												PatientFamilyHistoryTbl motHis=new PatientFamilyHistoryTbl();
												if(premotHis!=null){
													motHis.setId(premotHis.getId());
												}
												motHis.setPatientDetailsTbl(pat);
												motHis.setEpisodeDetailsTbl(ep);
												motHis.setMasterIcdCodesTbl(hypTenIcd);
												motHis.setDcId(cl.getPatientScreeningId());
												motHis.setRelation("Mother");
												motHis.setDescription("");
												session.merge(motHis);
											}else if(premotHis!=null){
												session.delete(premotHis);
											}
											
											// C V D Mat Grand Father
											String matGfHypTen=ele.getElementsByTagName("Z03_5_1013").item(0).getTextContent();
											PatientFamilyHistoryTbl prematGfHis=(PatientFamilyHistoryTbl)session.createQuery("from PatientFamilyHistoryTbl p where p.dcId='"+cl.getPatientScreeningId()+"' and p.relation='Maternal Grand Father' and p.masterIcdCodesTbl.icdCodeId="+hypTenIcd.getIcdCodeId()+"").uniqueResult();
											if(matGfHypTen.equalsIgnoreCase("True")){
												PatientFamilyHistoryTbl matGfHis=new PatientFamilyHistoryTbl();
												if(prematGfHis!=null){
													matGfHis.setId(prematGfHis.getId());
												}
												matGfHis.setPatientDetailsTbl(pat);
												matGfHis.setEpisodeDetailsTbl(ep);
												matGfHis.setMasterIcdCodesTbl(hypTenIcd);
												matGfHis.setDcId(cl.getPatientScreeningId());
												matGfHis.setRelation("Maternal Grand Father");
												matGfHis.setDescription("");
												session.merge(matGfHis);
											}else if(prematGfHis!=null){
												session.delete(prematGfHis);
											}
											
											// C V D Mat Grand Mother
											String matGmHypTen=ele.getElementsByTagName("Z03_5_1014").item(0).getTextContent();
											PatientFamilyHistoryTbl prematGmHis=(PatientFamilyHistoryTbl)session.createQuery("from PatientFamilyHistoryTbl p where p.dcId='"+cl.getPatientScreeningId()+"' and p.relation='Maternal Grand Mother' and p.masterIcdCodesTbl.icdCodeId="+hypTenIcd.getIcdCodeId()+"").uniqueResult();
											if(matGmHypTen.equalsIgnoreCase("True")){
												PatientFamilyHistoryTbl matGmHis=new PatientFamilyHistoryTbl();
												if(prematGmHis!=null){
													matGmHis.setId(prematGmHis.getId());
												}
												matGmHis.setPatientDetailsTbl(pat);
												matGmHis.setEpisodeDetailsTbl(ep);
												matGmHis.setMasterIcdCodesTbl(hypTenIcd);
												matGmHis.setDcId(cl.getPatientScreeningId());
												matGmHis.setRelation("Maternal Grand Mother");
												matGmHis.setDescription("");
												session.merge(matGmHis);
											}else if(prematGmHis!=null){
												session.delete(prematGmHis);
											}
											
											// C V D Pat Grand Father
											String patGfHypTen=ele.getElementsByTagName("Z03_5_1015").item(0).getTextContent();
											PatientFamilyHistoryTbl prepatGfHis=(PatientFamilyHistoryTbl)session.createQuery("from PatientFamilyHistoryTbl p where p.dcId='"+cl.getPatientScreeningId()+"' and p.relation='Paternal Grand Father' and p.masterIcdCodesTbl.icdCodeId="+hypTenIcd.getIcdCodeId()+"").uniqueResult();
											if(patGfHypTen.equalsIgnoreCase("True")){
												PatientFamilyHistoryTbl patGfHis=new PatientFamilyHistoryTbl();
												if(prepatGfHis!=null){
													patGfHis.setId(prepatGfHis.getId());
												}
												patGfHis.setPatientDetailsTbl(pat);
												patGfHis.setEpisodeDetailsTbl(ep);
												patGfHis.setMasterIcdCodesTbl(hypTenIcd);
												patGfHis.setDcId(cl.getPatientScreeningId());
												patGfHis.setRelation("Paternal Grand Father");
												patGfHis.setDescription("");
												session.merge(patGfHis);
											}else if(prepatGfHis!=null){
												session.delete(prepatGfHis);
											}
											
											// C V D Pat Grand Mother
											String patGmHypTen=ele.getElementsByTagName("Z03_5_1016").item(0).getTextContent();
											PatientFamilyHistoryTbl prepatGmHis=(PatientFamilyHistoryTbl)session.createQuery("from PatientFamilyHistoryTbl p where p.dcId='"+cl.getPatientScreeningId()+"' and p.relation='Paternal Grand Mother' and p.masterIcdCodesTbl.icdCodeId="+hypTenIcd.getIcdCodeId()+"").uniqueResult();
											if(patGmHypTen.equalsIgnoreCase("True")){
												PatientFamilyHistoryTbl patGmHis=new PatientFamilyHistoryTbl();
												if(prepatGmHis!=null){
													patGmHis.setId(prepatGmHis.getId());
												}
												patGmHis.setPatientDetailsTbl(pat);
												patGmHis.setEpisodeDetailsTbl(ep);
												patGmHis.setMasterIcdCodesTbl(hypTenIcd);
												patGmHis.setDcId(cl.getPatientScreeningId());
												patGmHis.setRelation("Paternal Grand Mother");
												patGmHis.setDescription("");
												session.merge(patGmHis);
											}else if(prepatGmHis!=null){
												session.delete(prepatGmHis);
											}
										}
										
										
										//Family C A D
										String cadFam=ele.getElementsByTagName("L25_1").item(0).getTextContent();
										if(cadFam.equalsIgnoreCase("True")){
											MasterIcdCodesTbl hypTenIcd=(MasterIcdCodesTbl)session.createQuery("from MasterIcdCodesTbl i where i.icdCodeShortDesc='L25.1'").uniqueResult();
											
											// C A D Father
											String fatHypTen=ele.getElementsByTagName("L25_1_1012").item(0).getTextContent();
											PatientFamilyHistoryTbl prefatHis=(PatientFamilyHistoryTbl)session.createQuery("from PatientFamilyHistoryTbl p where p.dcId='"+cl.getPatientScreeningId()+"' and p.relation='Father' and p.masterIcdCodesTbl.icdCodeId="+hypTenIcd.getIcdCodeId()+"").uniqueResult();
											if(fatHypTen.equalsIgnoreCase("True")){
												PatientFamilyHistoryTbl fatHis=new PatientFamilyHistoryTbl();
												if(prefatHis!=null){
													fatHis.setId(prefatHis.getId());
												}
												fatHis.setPatientDetailsTbl(pat);
												fatHis.setEpisodeDetailsTbl(ep);
												fatHis.setMasterIcdCodesTbl(hypTenIcd);
												fatHis.setDcId(cl.getPatientScreeningId());
												fatHis.setRelation("Father");
												fatHis.setDescription("");
												session.merge(fatHis);
											}else if(prefatHis!=null){
												session.delete(prefatHis);
											}
											
											// C A D Mother
											String motHypTen=ele.getElementsByTagName("L25_1_1002").item(0).getTextContent();
											PatientFamilyHistoryTbl premotHis=(PatientFamilyHistoryTbl)session.createQuery("from PatientFamilyHistoryTbl p where p.dcId='"+cl.getPatientScreeningId()+"' and p.relation='Mother' and p.masterIcdCodesTbl.icdCodeId="+hypTenIcd.getIcdCodeId()+"").uniqueResult();
											if(motHypTen.equalsIgnoreCase("True")){
												PatientFamilyHistoryTbl motHis=new PatientFamilyHistoryTbl();
												if(premotHis!=null){
													motHis.setId(premotHis.getId());
												}
												motHis.setPatientDetailsTbl(pat);
												motHis.setEpisodeDetailsTbl(ep);
												motHis.setMasterIcdCodesTbl(hypTenIcd);
												motHis.setDcId(cl.getPatientScreeningId());
												motHis.setRelation("Mother");
												motHis.setDescription("");
												session.merge(motHis);
											}else if(premotHis!=null){
												session.delete(premotHis);
											}
											
											// C A D Mat Grand Father
											String matGfHypTen=ele.getElementsByTagName("L25_1_1013").item(0).getTextContent();
											PatientFamilyHistoryTbl prematGfHis=(PatientFamilyHistoryTbl)session.createQuery("from PatientFamilyHistoryTbl p where p.dcId='"+cl.getPatientScreeningId()+"' and p.relation='Maternal Grand Father' and p.masterIcdCodesTbl.icdCodeId="+hypTenIcd.getIcdCodeId()+"").uniqueResult();
											if(matGfHypTen.equalsIgnoreCase("True")){
												PatientFamilyHistoryTbl matGfHis=new PatientFamilyHistoryTbl();
												if(prematGfHis!=null){
													matGfHis.setId(prematGfHis.getId());
												}
												matGfHis.setPatientDetailsTbl(pat);
												matGfHis.setEpisodeDetailsTbl(ep);
												matGfHis.setMasterIcdCodesTbl(hypTenIcd);
												matGfHis.setDcId(cl.getPatientScreeningId());
												matGfHis.setRelation("Maternal Grand Father");
												matGfHis.setDescription("");
												session.merge(matGfHis);
											}else if(prematGfHis!=null){
												session.delete(prematGfHis);
											}
											
											// C A D Mat Grand Mother
											String matGmHypTen=ele.getElementsByTagName("L25_1_1014").item(0).getTextContent();
											PatientFamilyHistoryTbl prematGmHis=(PatientFamilyHistoryTbl)session.createQuery("from PatientFamilyHistoryTbl p where p.dcId='"+cl.getPatientScreeningId()+"' and p.relation='Maternal Grand Mother' and p.masterIcdCodesTbl.icdCodeId="+hypTenIcd.getIcdCodeId()+"").uniqueResult();
											if(matGmHypTen.equalsIgnoreCase("True")){
												PatientFamilyHistoryTbl matGmHis=new PatientFamilyHistoryTbl();
												if(prematGmHis!=null){
													matGmHis.setId(prematGmHis.getId());
												}
												matGmHis.setPatientDetailsTbl(pat);
												matGmHis.setEpisodeDetailsTbl(ep);
												matGmHis.setMasterIcdCodesTbl(hypTenIcd);
												matGmHis.setDcId(cl.getPatientScreeningId());
												matGmHis.setRelation("Maternal Grand Mother");
												matGmHis.setDescription("");
												session.merge(matGmHis);
											}else if(prematGmHis!=null){
												session.delete(prematGmHis);
											}
											
											// C A D Pat Grand Father
											String patGfHypTen=ele.getElementsByTagName("L25_1_1015").item(0).getTextContent();
											PatientFamilyHistoryTbl prepatGfHis=(PatientFamilyHistoryTbl)session.createQuery("from PatientFamilyHistoryTbl p where p.dcId='"+cl.getPatientScreeningId()+"' and p.relation='Paternal Grand Father' and p.masterIcdCodesTbl.icdCodeId="+hypTenIcd.getIcdCodeId()+"").uniqueResult();
											if(patGfHypTen.equalsIgnoreCase("True")){
												PatientFamilyHistoryTbl patGfHis=new PatientFamilyHistoryTbl();
												if(prepatGfHis!=null){
													patGfHis.setId(prepatGfHis.getId());
												}
												patGfHis.setPatientDetailsTbl(pat);
												patGfHis.setEpisodeDetailsTbl(ep);
												patGfHis.setMasterIcdCodesTbl(hypTenIcd);
												patGfHis.setDcId(cl.getPatientScreeningId());
												patGfHis.setRelation("Paternal Grand Father");
												patGfHis.setDescription("");
												session.merge(patGfHis);
											}else if(prepatGfHis!=null){
												session.delete(prepatGfHis);
											}
											
											// C A D Pat Grand Mother
											String patGmHypTen=ele.getElementsByTagName("L25_1_1016").item(0).getTextContent();
											PatientFamilyHistoryTbl prepatGmHis=(PatientFamilyHistoryTbl)session.createQuery("from PatientFamilyHistoryTbl p where p.dcId='"+cl.getPatientScreeningId()+"' and p.relation='Paternal Grand Mother' and p.masterIcdCodesTbl.icdCodeId="+hypTenIcd.getIcdCodeId()+"").uniqueResult();
											if(patGmHypTen.equalsIgnoreCase("True")){
												PatientFamilyHistoryTbl patGmHis=new PatientFamilyHistoryTbl();
												if(prepatGmHis!=null){
													patGmHis.setId(prepatGmHis.getId());
												}
												patGmHis.setPatientDetailsTbl(pat);
												patGmHis.setEpisodeDetailsTbl(ep);
												patGmHis.setMasterIcdCodesTbl(hypTenIcd);
												patGmHis.setDcId(cl.getPatientScreeningId());
												patGmHis.setRelation("Paternal Grand Mother");
												patGmHis.setDescription("");
												session.merge(patGmHis);
											}else if(prepatGmHis!=null){
												session.delete(prepatGmHis);
											}
										}
										
										//Family CANCER
										String cancerFam=ele.getElementsByTagName("C80").item(0).getTextContent();
										if(cancerFam.equalsIgnoreCase("True")){
											MasterIcdCodesTbl hypTenIcd=(MasterIcdCodesTbl)session.createQuery("from MasterIcdCodesTbl i where i.icdCodeShortDesc='C80'").uniqueResult();
											
											// CANCER Father
											String fatHypTen=ele.getElementsByTagName("C80_1012").item(0).getTextContent();
											PatientFamilyHistoryTbl prefatHis=(PatientFamilyHistoryTbl)session.createQuery("from PatientFamilyHistoryTbl p where p.dcId='"+cl.getPatientScreeningId()+"' and p.relation='Father' and p.masterIcdCodesTbl.icdCodeId="+hypTenIcd.getIcdCodeId()+"").uniqueResult();
											if(fatHypTen.equalsIgnoreCase("True")){
												PatientFamilyHistoryTbl fatHis=new PatientFamilyHistoryTbl();
												if(prefatHis!=null){
													fatHis.setId(prefatHis.getId());
												}
												fatHis.setPatientDetailsTbl(pat);
												fatHis.setEpisodeDetailsTbl(ep);
												fatHis.setMasterIcdCodesTbl(hypTenIcd);
												fatHis.setDcId(cl.getPatientScreeningId());
												fatHis.setRelation("Father");
												fatHis.setDescription("");
												session.merge(fatHis);
											}else if(prefatHis!=null){
												session.delete(prefatHis);
											}
											
											// CANCER Mother
											String motHypTen=ele.getElementsByTagName("C80_1002").item(0).getTextContent();
											PatientFamilyHistoryTbl premotHis=(PatientFamilyHistoryTbl)session.createQuery("from PatientFamilyHistoryTbl p where p.dcId='"+cl.getPatientScreeningId()+"' and p.relation='Mother' and p.masterIcdCodesTbl.icdCodeId="+hypTenIcd.getIcdCodeId()+"").uniqueResult();
											if(motHypTen.equalsIgnoreCase("True")){
												PatientFamilyHistoryTbl motHis=new PatientFamilyHistoryTbl();
												if(premotHis!=null){
													motHis.setId(premotHis.getId());
												}
												motHis.setPatientDetailsTbl(pat);
												motHis.setEpisodeDetailsTbl(ep);
												motHis.setMasterIcdCodesTbl(hypTenIcd);
												motHis.setDcId(cl.getPatientScreeningId());
												motHis.setRelation("Mother");
												motHis.setDescription("");
												session.merge(motHis);
											}else if(premotHis!=null){
												session.delete(premotHis);
											}
											
											// CANCER Mat Grand Father
											String matGfHypTen=ele.getElementsByTagName("C80_1013").item(0).getTextContent();
											PatientFamilyHistoryTbl prematGfHis=(PatientFamilyHistoryTbl)session.createQuery("from PatientFamilyHistoryTbl p where p.dcId='"+cl.getPatientScreeningId()+"' and p.relation='Maternal Grand Father' and p.masterIcdCodesTbl.icdCodeId="+hypTenIcd.getIcdCodeId()+"").uniqueResult();
											if(matGfHypTen.equalsIgnoreCase("True")){
												PatientFamilyHistoryTbl matGfHis=new PatientFamilyHistoryTbl();
												if(prematGfHis!=null){
													matGfHis.setId(prematGfHis.getId());
												}
												matGfHis.setPatientDetailsTbl(pat);
												matGfHis.setEpisodeDetailsTbl(ep);
												matGfHis.setMasterIcdCodesTbl(hypTenIcd);
												matGfHis.setDcId(cl.getPatientScreeningId());
												matGfHis.setRelation("Maternal Grand Father");
												matGfHis.setDescription("");
												session.merge(matGfHis);
											}else if(prematGfHis!=null){
												session.delete(prematGfHis);
											}
											
											// CANCER Mat Grand Mother
											String matGmHypTen=ele.getElementsByTagName("C80_1014").item(0).getTextContent();
											PatientFamilyHistoryTbl prematGmHis=(PatientFamilyHistoryTbl)session.createQuery("from PatientFamilyHistoryTbl p where p.dcId='"+cl.getPatientScreeningId()+"' and p.relation='Maternal Grand Mother' and p.masterIcdCodesTbl.icdCodeId="+hypTenIcd.getIcdCodeId()+"").uniqueResult();
											if(matGmHypTen.equalsIgnoreCase("True")){
												PatientFamilyHistoryTbl matGmHis=new PatientFamilyHistoryTbl();
												if(prematGmHis!=null){
													matGmHis.setId(prematGmHis.getId());
												}
												matGmHis.setPatientDetailsTbl(pat);
												matGmHis.setEpisodeDetailsTbl(ep);
												matGmHis.setMasterIcdCodesTbl(hypTenIcd);
												matGmHis.setDcId(cl.getPatientScreeningId());
												matGmHis.setRelation("Maternal Grand Mother");
												matGmHis.setDescription("");
												session.merge(matGmHis);
											}else if(prematGmHis!=null){
												session.delete(prematGmHis);
											}
											
											// CANCER Pat Grand Father
											String patGfHypTen=ele.getElementsByTagName("C80_1015").item(0).getTextContent();
											PatientFamilyHistoryTbl prepatGfHis=(PatientFamilyHistoryTbl)session.createQuery("from PatientFamilyHistoryTbl p where p.dcId='"+cl.getPatientScreeningId()+"' and p.relation='Paternal Grand Father' and p.masterIcdCodesTbl.icdCodeId="+hypTenIcd.getIcdCodeId()+"").uniqueResult();
											if(patGfHypTen.equalsIgnoreCase("True")){
												PatientFamilyHistoryTbl patGfHis=new PatientFamilyHistoryTbl();
												if(prepatGfHis!=null){
													patGfHis.setId(prepatGfHis.getId());
												}
												patGfHis.setPatientDetailsTbl(pat);
												patGfHis.setEpisodeDetailsTbl(ep);
												patGfHis.setMasterIcdCodesTbl(hypTenIcd);
												patGfHis.setDcId(cl.getPatientScreeningId());
												patGfHis.setRelation("Paternal Grand Father");
												patGfHis.setDescription("");
												session.merge(patGfHis);
											}else if(prepatGfHis!=null){
												session.delete(prepatGfHis);
											}
											
											// CANCER Pat Grand Mother
											String patGmHypTen=ele.getElementsByTagName("C80_1016").item(0).getTextContent();
											PatientFamilyHistoryTbl prepatGmHis=(PatientFamilyHistoryTbl)session.createQuery("from PatientFamilyHistoryTbl p where p.dcId='"+cl.getPatientScreeningId()+"' and p.relation='Paternal Grand Mother' and p.masterIcdCodesTbl.icdCodeId="+hypTenIcd.getIcdCodeId()+"").uniqueResult();
											if(patGmHypTen.equalsIgnoreCase("True")){
												PatientFamilyHistoryTbl patGmHis=new PatientFamilyHistoryTbl();
												if(prepatGmHis!=null){
													patGmHis.setId(prepatGmHis.getId());
												}
												patGmHis.setPatientDetailsTbl(pat);
												patGmHis.setEpisodeDetailsTbl(ep);
												patGmHis.setMasterIcdCodesTbl(hypTenIcd);
												patGmHis.setDcId(cl.getPatientScreeningId());
												patGmHis.setRelation("Paternal Grand Mother");
												patGmHis.setDescription("");
												session.merge(patGmHis);
											}else if(prepatGmHis!=null){
												session.delete(prepatGmHis);
											}
										}
										
										Investigations Advised
										
										//F B S
										String fbsService=ele.getElementsByTagName("fbs_1023").item(0).getTextContent();
										if(fbsService.equalsIgnoreCase("True")){
											ConditionRecordsServiceTbl ser=(ConditionRecordsServiceTbl)session.createQuery("from ConditionRecordsServiceTbl c where c.masterMaterialServiceHeaderTbl.materialServiceId=1023 and c.masterPayerPlanTbl.payerPlanId=1001 and c.masterConditionTypesTbl.conditionTypesId=1001").uniqueResult();
											if(ser!=null){
												EpisodeServiceRenderedTbl preepd=(EpisodeServiceRenderedTbl)session.createQuery("from EpisodeServiceRenderedTbl e where e.masterMaterialServiceHeaderTbl.materialServiceId=1023 and e.processId='"+cl.getPatientScreeningId()+"'").uniqueResult();
												EpisodeServiceRenderedTbl epd=new EpisodeServiceRenderedTbl();
												if(preepd!=null){
													epd.setServiceRenderedId(preepd.getServiceRenderedId());
												}
												MasterMaterialServiceHeaderTbl mat=new MasterMaterialServiceHeaderTbl();
												mat.setMaterialServiceId(1023);
												epd.setMasterMaterialServiceHeaderTbl(mat);
												epd.setEpisodeDetailsTbl(ep);
												epd.setMasterServiceMaterialGroupTbl(ser.getMasterServiceMaterialGroupTbl());
												epd.setMasterDepartmentTbl(ser.getMasterDepartmentTbl());
												epd.setPatientDetailsTbl(pat);
												epd.setMasterPayerPlanTbl(ser.getMasterPayerPlanTbl());
												epd.setServicePrice(ser.getPrice());
												epd.setMinAmount(ser.getMinAmount());
												epd.setQuantity(1);
												epd.setServiceAvail((byte)0);
												epd.setGeneratedBy("Digital");
												epd.setGeneratedDate(new Date());
												epd.setGeneratedTime(new Date());
												epd.setProcessId(cl.getPatientScreeningId());
												epd.setCaptureFrom("ScreeningForm");
												epd.setIsCompletelyPaid((byte)0);
												epd.setConfirmedQty(0);
												epd.setDeleteFlag((byte)1);
												epd.setPaymentFlag((byte)0);
												epd.setPriority((byte)0);
												epd.setDiscountFlag((byte)0);
												epd.setBomId(0);
												epd.setPageId(pageId);
												session.merge(epd);
											}else{
												
											}
										}
										
										//ECG
										String ecgService=ele.getElementsByTagName("ecg_1029").item(0).getTextContent();
										if(ecgService.equalsIgnoreCase("True")){
											ConditionRecordsServiceTbl ser=(ConditionRecordsServiceTbl)session.createQuery("from ConditionRecordsServiceTbl c where c.masterMaterialServiceHeaderTbl.materialServiceId=1029 and c.masterPayerPlanTbl.payerPlanId=1001 and c.masterConditionTypesTbl.conditionTypesId=1001").uniqueResult();
											if(ser!=null){
												EpisodeServiceRenderedTbl preepd=(EpisodeServiceRenderedTbl)session.createQuery("from EpisodeServiceRenderedTbl e where e.masterMaterialServiceHeaderTbl.materialServiceId=1029 and e.processId='"+cl.getPatientScreeningId()+"'").uniqueResult();
												EpisodeServiceRenderedTbl epd=new EpisodeServiceRenderedTbl();
												if(preepd!=null){
													epd.setServiceRenderedId(preepd.getServiceRenderedId());
												}
												MasterMaterialServiceHeaderTbl mat=new MasterMaterialServiceHeaderTbl();
												mat.setMaterialServiceId(1029);
												epd.setMasterMaterialServiceHeaderTbl(mat);
												epd.setEpisodeDetailsTbl(ep);
												epd.setMasterServiceMaterialGroupTbl(ser.getMasterServiceMaterialGroupTbl());
												epd.setMasterDepartmentTbl(ser.getMasterDepartmentTbl());
												epd.setPatientDetailsTbl(pat);
												epd.setMasterPayerPlanTbl(ser.getMasterPayerPlanTbl());
												epd.setServicePrice(ser.getPrice());
												epd.setMinAmount(ser.getMinAmount());
												epd.setQuantity(1);
												epd.setServiceAvail((byte)0);
												epd.setGeneratedBy("Digital");
												epd.setGeneratedDate(new Date());
												epd.setGeneratedTime(new Date());
												epd.setProcessId(cl.getPatientScreeningId());
												epd.setCaptureFrom("ScreeningForm");
												epd.setIsCompletelyPaid((byte)0);
												epd.setConfirmedQty(0);
												epd.setDeleteFlag((byte)1);
												epd.setPaymentFlag((byte)0);
												epd.setPriority((byte)0);
												epd.setDiscountFlag((byte)0);
												epd.setBomId(0);
												epd.setPageId(pageId);
												session.merge(epd);
											}else{
												
											}
										}
										
										//PAP'S SMEAR
										String papService=ele.getElementsByTagName("papssmear_1020").item(0).getTextContent();
										if(papService.equalsIgnoreCase("True")){
											ConditionRecordsServiceTbl ser=(ConditionRecordsServiceTbl)session.createQuery("from ConditionRecordsServiceTbl c where c.masterMaterialServiceHeaderTbl.materialServiceId=1020 and c.masterPayerPlanTbl.payerPlanId=1001 and c.masterConditionTypesTbl.conditionTypesId=1001").uniqueResult();
											if(ser!=null){
												EpisodeServiceRenderedTbl preepd=(EpisodeServiceRenderedTbl)session.createQuery("from EpisodeServiceRenderedTbl e where e.masterMaterialServiceHeaderTbl.materialServiceId=1020 and e.processId='"+cl.getPatientScreeningId()+"'").uniqueResult();
												EpisodeServiceRenderedTbl epd=new EpisodeServiceRenderedTbl();
												if(preepd!=null){
													epd.setServiceRenderedId(preepd.getServiceRenderedId());
												}
												MasterMaterialServiceHeaderTbl mat=new MasterMaterialServiceHeaderTbl();
												mat.setMaterialServiceId(1020);
												epd.setMasterMaterialServiceHeaderTbl(mat);
												epd.setEpisodeDetailsTbl(ep);
												epd.setMasterServiceMaterialGroupTbl(ser.getMasterServiceMaterialGroupTbl());
												epd.setMasterDepartmentTbl(ser.getMasterDepartmentTbl());
												epd.setPatientDetailsTbl(pat);
												epd.setMasterPayerPlanTbl(ser.getMasterPayerPlanTbl());
												epd.setServicePrice(ser.getPrice());
												epd.setMinAmount(ser.getMinAmount());
												epd.setQuantity(1);
												epd.setServiceAvail((byte)0);
												epd.setGeneratedBy("Digital");
												epd.setGeneratedDate(new Date());
												epd.setGeneratedTime(new Date());
												epd.setProcessId(cl.getPatientScreeningId());
												epd.setCaptureFrom("ScreeningForm");
												epd.setIsCompletelyPaid((byte)0);
												epd.setConfirmedQty(0);
												epd.setDeleteFlag((byte)1);
												epd.setPaymentFlag((byte)0);
												epd.setPriority((byte)0);
												epd.setDiscountFlag((byte)0);
												epd.setBomId(0);
												epd.setPageId(pageId);
												session.merge(epd);
											}else{
												
											}
										}
										
										//MAMMOGRAM
										String mamogramService=ele.getElementsByTagName("mammogram_1021").item(0).getTextContent();
										if(mamogramService.equalsIgnoreCase("True")){
											ConditionRecordsServiceTbl ser=(ConditionRecordsServiceTbl)session.createQuery("from ConditionRecordsServiceTbl c where c.masterMaterialServiceHeaderTbl.materialServiceId=1021 and c.masterPayerPlanTbl.payerPlanId=1001 and c.masterConditionTypesTbl.conditionTypesId=1001").uniqueResult();
											if(ser!=null){
												EpisodeServiceRenderedTbl preepd=(EpisodeServiceRenderedTbl)session.createQuery("from EpisodeServiceRenderedTbl e where e.masterMaterialServiceHeaderTbl.materialServiceId=1021 and e.processId='"+cl.getPatientScreeningId()+"'").uniqueResult();
												EpisodeServiceRenderedTbl epd=new EpisodeServiceRenderedTbl();
												if(preepd!=null){
													epd.setServiceRenderedId(preepd.getServiceRenderedId());
												}
												MasterMaterialServiceHeaderTbl mat=new MasterMaterialServiceHeaderTbl();
												mat.setMaterialServiceId(1021);
												epd.setMasterMaterialServiceHeaderTbl(mat);
												epd.setEpisodeDetailsTbl(ep);
												epd.setMasterServiceMaterialGroupTbl(ser.getMasterServiceMaterialGroupTbl());
												epd.setMasterDepartmentTbl(ser.getMasterDepartmentTbl());
												epd.setPatientDetailsTbl(pat);
												epd.setMasterPayerPlanTbl(ser.getMasterPayerPlanTbl());
												epd.setServicePrice(ser.getPrice());
												epd.setMinAmount(ser.getMinAmount());
												epd.setQuantity(1);
												epd.setServiceAvail((byte)0);
												epd.setGeneratedBy("Digital");
												epd.setGeneratedDate(new Date());
												epd.setGeneratedTime(new Date());
												epd.setProcessId(cl.getPatientScreeningId());
												epd.setCaptureFrom("ScreeningForm");
												epd.setIsCompletelyPaid((byte)0);
												epd.setConfirmedQty(0);
												epd.setDeleteFlag((byte)1);
												epd.setPaymentFlag((byte)0);
												epd.setPriority((byte)0);
												epd.setDiscountFlag((byte)0);
												epd.setBomId(0);
												epd.setPageId(pageId);
												session.merge(epd);
											}else{
												
											}
										}
										
										//RBS
										String rbsService=ele.getElementsByTagName("rbs_1001").item(0).getTextContent();
										if(rbsService.equalsIgnoreCase("True")){
											ConditionRecordsServiceTbl ser=(ConditionRecordsServiceTbl)session.createQuery("from ConditionRecordsServiceTbl c where c.masterMaterialServiceHeaderTbl.materialServiceId=1001 and c.masterPayerPlanTbl.payerPlanId=1001 and c.masterConditionTypesTbl.conditionTypesId=1001").uniqueResult();
											if(ser!=null){
												EpisodeServiceRenderedTbl preepd=(EpisodeServiceRenderedTbl)session.createQuery("from EpisodeServiceRenderedTbl e where e.masterMaterialServiceHeaderTbl.materialServiceId=1001 and e.processId='"+cl.getPatientScreeningId()+"'").uniqueResult();
												EpisodeServiceRenderedTbl epd=new EpisodeServiceRenderedTbl();
												if(preepd!=null){
													epd.setServiceRenderedId(preepd.getServiceRenderedId());
												}
												MasterMaterialServiceHeaderTbl mat=new MasterMaterialServiceHeaderTbl();
												mat.setMaterialServiceId(1001);
												epd.setMasterMaterialServiceHeaderTbl(mat);
												epd.setEpisodeDetailsTbl(ep);
												epd.setMasterServiceMaterialGroupTbl(ser.getMasterServiceMaterialGroupTbl());
												epd.setMasterDepartmentTbl(ser.getMasterDepartmentTbl());
												epd.setPatientDetailsTbl(pat);
												epd.setMasterPayerPlanTbl(ser.getMasterPayerPlanTbl());
												epd.setServicePrice(ser.getPrice());
												epd.setMinAmount(ser.getMinAmount());
												epd.setQuantity(1);
												epd.setServiceAvail((byte)0);
												epd.setGeneratedBy("Digital");
												epd.setGeneratedDate(new Date());
												epd.setGeneratedTime(new Date());
												epd.setProcessId(cl.getPatientScreeningId());
												epd.setCaptureFrom("ScreeningForm");
												epd.setIsCompletelyPaid((byte)0);
												epd.setConfirmedQty(0);
												epd.setDeleteFlag((byte)1);
												epd.setPaymentFlag((byte)0);
												epd.setPriority((byte)0);
												epd.setDiscountFlag((byte)0);
												epd.setBomId(0);
												epd.setPageId(pageId);
												session.merge(epd);
											}else{
												
											}
										}
										
										//2D ECHO
										String tdEchoService=ele.getElementsByTagName("n2decho_1024").item(0).getTextContent();
										if(tdEchoService.equalsIgnoreCase("True")){
											ConditionRecordsServiceTbl ser=(ConditionRecordsServiceTbl)session.createQuery("from ConditionRecordsServiceTbl c where c.masterMaterialServiceHeaderTbl.materialServiceId=1024 and c.masterPayerPlanTbl.payerPlanId=1001 and c.masterConditionTypesTbl.conditionTypesId=1001").uniqueResult();
											if(ser!=null){
												EpisodeServiceRenderedTbl preepd=(EpisodeServiceRenderedTbl)session.createQuery("from EpisodeServiceRenderedTbl e where e.masterMaterialServiceHeaderTbl.materialServiceId=1024 and e.processId='"+cl.getPatientScreeningId()+"'").uniqueResult();
												EpisodeServiceRenderedTbl epd=new EpisodeServiceRenderedTbl();
												if(preepd!=null){
													epd.setServiceRenderedId(preepd.getServiceRenderedId());
												}
												MasterMaterialServiceHeaderTbl mat=new MasterMaterialServiceHeaderTbl();
												mat.setMaterialServiceId(1024);
												epd.setMasterMaterialServiceHeaderTbl(mat);
												epd.setEpisodeDetailsTbl(ep);
												epd.setMasterServiceMaterialGroupTbl(ser.getMasterServiceMaterialGroupTbl());
												epd.setMasterDepartmentTbl(ser.getMasterDepartmentTbl());
												epd.setPatientDetailsTbl(pat);
												epd.setMasterPayerPlanTbl(ser.getMasterPayerPlanTbl());
												epd.setServicePrice(ser.getPrice());
												epd.setMinAmount(ser.getMinAmount());
												epd.setQuantity(1);
												epd.setServiceAvail((byte)0);
												epd.setGeneratedBy("Digital");
												epd.setGeneratedDate(new Date());
												epd.setGeneratedTime(new Date());
												epd.setProcessId(cl.getPatientScreeningId());
												epd.setCaptureFrom("ScreeningForm");
												epd.setIsCompletelyPaid((byte)0);
												epd.setConfirmedQty(0);
												epd.setDeleteFlag((byte)1);
												epd.setPaymentFlag((byte)0);
												epd.setPriority((byte)0);
												epd.setDiscountFlag((byte)0);
												epd.setBomId(0);
												epd.setPageId(pageId);
												session.merge(epd);
											}else{
												
											}
										}
										
										//PP
										String ppService=ele.getElementsByTagName("pp_1022").item(0).getTextContent();
										if(ppService.equalsIgnoreCase("True")){
											ConditionRecordsServiceTbl ser=(ConditionRecordsServiceTbl)session.createQuery("from ConditionRecordsServiceTbl c where c.masterMaterialServiceHeaderTbl.materialServiceId=1022 and c.masterPayerPlanTbl.payerPlanId=1001 and c.masterConditionTypesTbl.conditionTypesId=1001").uniqueResult();
											if(ser!=null){
												EpisodeServiceRenderedTbl preepd=(EpisodeServiceRenderedTbl)session.createQuery("from EpisodeServiceRenderedTbl e where e.masterMaterialServiceHeaderTbl.materialServiceId=1022 and e.processId='"+cl.getPatientScreeningId()+"'").uniqueResult();
												EpisodeServiceRenderedTbl epd=new EpisodeServiceRenderedTbl();
												if(preepd!=null){
													epd.setServiceRenderedId(preepd.getServiceRenderedId());
												}
												MasterMaterialServiceHeaderTbl mat=new MasterMaterialServiceHeaderTbl();
												mat.setMaterialServiceId(1022);
												epd.setMasterMaterialServiceHeaderTbl(mat);
												epd.setEpisodeDetailsTbl(ep);
												epd.setMasterServiceMaterialGroupTbl(ser.getMasterServiceMaterialGroupTbl());
												epd.setMasterDepartmentTbl(ser.getMasterDepartmentTbl());
												epd.setPatientDetailsTbl(pat);
												epd.setMasterPayerPlanTbl(ser.getMasterPayerPlanTbl());
												epd.setServicePrice(ser.getPrice());
												epd.setMinAmount(ser.getMinAmount());
												epd.setQuantity(1);
												epd.setServiceAvail((byte)0);
												epd.setGeneratedBy("Digital");
												epd.setGeneratedDate(new Date());
												epd.setGeneratedTime(new Date());
												epd.setProcessId(cl.getPatientScreeningId());
												epd.setCaptureFrom("ScreeningForm");
												epd.setIsCompletelyPaid((byte)0);
												epd.setConfirmedQty(0);
												epd.setDeleteFlag((byte)1);
												epd.setPaymentFlag((byte)0);
												epd.setPriority((byte)0);
												epd.setDiscountFlag((byte)0);
												epd.setBomId(0);
												epd.setPageId(pageId);
												session.merge(epd);
											}else{
												
											}
										}
										
										//S.CREATININE
										String sCreatinineService=ele.getElementsByTagName("screatinine_1026").item(0).getTextContent();
										if(sCreatinineService.equalsIgnoreCase("True")){
											ConditionRecordsServiceTbl ser=(ConditionRecordsServiceTbl)session.createQuery("from ConditionRecordsServiceTbl c where c.masterMaterialServiceHeaderTbl.materialServiceId=1026 and c.masterPayerPlanTbl.payerPlanId=1001 and c.masterConditionTypesTbl.conditionTypesId=1001").uniqueResult();
											if(ser!=null){
												EpisodeServiceRenderedTbl preepd=(EpisodeServiceRenderedTbl)session.createQuery("from EpisodeServiceRenderedTbl e where e.masterMaterialServiceHeaderTbl.materialServiceId=1026 and e.processId='"+cl.getPatientScreeningId()+"'").uniqueResult();
												EpisodeServiceRenderedTbl epd=new EpisodeServiceRenderedTbl();
												if(preepd!=null){
													epd.setServiceRenderedId(preepd.getServiceRenderedId());
												}
												MasterMaterialServiceHeaderTbl mat=new MasterMaterialServiceHeaderTbl();
												mat.setMaterialServiceId(1026);
												epd.setMasterMaterialServiceHeaderTbl(mat);
												epd.setEpisodeDetailsTbl(ep);
												epd.setMasterServiceMaterialGroupTbl(ser.getMasterServiceMaterialGroupTbl());
												epd.setMasterDepartmentTbl(ser.getMasterDepartmentTbl());
												epd.setPatientDetailsTbl(pat);
												epd.setMasterPayerPlanTbl(ser.getMasterPayerPlanTbl());
												epd.setServicePrice(ser.getPrice());
												epd.setMinAmount(ser.getMinAmount());
												epd.setQuantity(1);
												epd.setServiceAvail((byte)0);
												epd.setGeneratedBy("Digital");
												epd.setGeneratedDate(new Date());
												epd.setGeneratedTime(new Date());
												epd.setProcessId(cl.getPatientScreeningId());
												epd.setCaptureFrom("ScreeningForm");
												epd.setIsCompletelyPaid((byte)0);
												epd.setConfirmedQty(0);
												epd.setDeleteFlag((byte)1);
												epd.setPaymentFlag((byte)0);
												epd.setPriority((byte)0);
												epd.setDiscountFlag((byte)0);
												epd.setBomId(0);
												epd.setPageId(pageId);
												session.merge(epd);
											}else{
												
											}
										}
										//S.UREA
										String sUreaService=ele.getElementsByTagName("surea_1027").item(0).getTextContent();
										if(sUreaService.equalsIgnoreCase("True")){
											ConditionRecordsServiceTbl ser=(ConditionRecordsServiceTbl)session.createQuery("from ConditionRecordsServiceTbl c where c.masterMaterialServiceHeaderTbl.materialServiceId=1027 and c.masterPayerPlanTbl.payerPlanId=1001 and c.masterConditionTypesTbl.conditionTypesId=1001").uniqueResult();
											if(ser!=null){
												EpisodeServiceRenderedTbl preepd=(EpisodeServiceRenderedTbl)session.createQuery("from EpisodeServiceRenderedTbl e where e.masterMaterialServiceHeaderTbl.materialServiceId=1027 and e.processId='"+cl.getPatientScreeningId()+"'").uniqueResult();
												EpisodeServiceRenderedTbl epd=new EpisodeServiceRenderedTbl();
												if(preepd!=null){
													epd.setServiceRenderedId(preepd.getServiceRenderedId());
												}
												MasterMaterialServiceHeaderTbl mat=new MasterMaterialServiceHeaderTbl();
												mat.setMaterialServiceId(1027);
												epd.setMasterMaterialServiceHeaderTbl(mat);
												epd.setEpisodeDetailsTbl(ep);
												epd.setMasterServiceMaterialGroupTbl(ser.getMasterServiceMaterialGroupTbl());
												epd.setMasterDepartmentTbl(ser.getMasterDepartmentTbl());
												epd.setPatientDetailsTbl(pat);
												epd.setMasterPayerPlanTbl(ser.getMasterPayerPlanTbl());
												epd.setServicePrice(ser.getPrice());
												epd.setMinAmount(ser.getMinAmount());
												epd.setQuantity(1);
												epd.setServiceAvail((byte)0);
												epd.setGeneratedBy("Digital");
												epd.setGeneratedDate(new Date());
												epd.setGeneratedTime(new Date());
												epd.setProcessId(cl.getPatientScreeningId());
												epd.setCaptureFrom("ScreeningForm");
												epd.setIsCompletelyPaid((byte)0);
												epd.setConfirmedQty(0);
												epd.setDeleteFlag((byte)1);
												epd.setPaymentFlag((byte)0);
												epd.setPriority((byte)0);
												epd.setDiscountFlag((byte)0);
												epd.setBomId(0);
												epd.setPageId(pageId);
												session.merge(epd);
											}else{
												
											}
										}
										
										//3D ECHO
										String thEchoService=ele.getElementsByTagName("n3decho_1025").item(0).getTextContent();
										if(thEchoService.equalsIgnoreCase("True")){
											ConditionRecordsServiceTbl ser=(ConditionRecordsServiceTbl)session.createQuery("from ConditionRecordsServiceTbl c where c.masterMaterialServiceHeaderTbl.materialServiceId=1025 and c.masterPayerPlanTbl.payerPlanId=1001 and c.masterConditionTypesTbl.conditionTypesId=1001").uniqueResult();
											if(ser!=null){
												EpisodeServiceRenderedTbl preepd=(EpisodeServiceRenderedTbl)session.createQuery("from EpisodeServiceRenderedTbl e where e.masterMaterialServiceHeaderTbl.materialServiceId=1025 and e.processId='"+cl.getPatientScreeningId()+"'").uniqueResult();
												EpisodeServiceRenderedTbl epd=new EpisodeServiceRenderedTbl();
												if(preepd!=null){
													epd.setServiceRenderedId(preepd.getServiceRenderedId());
												}
												MasterMaterialServiceHeaderTbl mat=new MasterMaterialServiceHeaderTbl();
												mat.setMaterialServiceId(1025);
												epd.setMasterMaterialServiceHeaderTbl(mat);
												epd.setEpisodeDetailsTbl(ep);
												epd.setMasterServiceMaterialGroupTbl(ser.getMasterServiceMaterialGroupTbl());
												epd.setMasterDepartmentTbl(ser.getMasterDepartmentTbl());
												epd.setPatientDetailsTbl(pat);
												epd.setMasterPayerPlanTbl(ser.getMasterPayerPlanTbl());
												epd.setServicePrice(ser.getPrice());
												epd.setMinAmount(ser.getMinAmount());
												epd.setQuantity(1);
												epd.setServiceAvail((byte)0);
												epd.setGeneratedBy("Digital");
												epd.setGeneratedDate(new Date());
												epd.setGeneratedTime(new Date());
												epd.setProcessId(cl.getPatientScreeningId());
												epd.setCaptureFrom("ScreeningForm");
												epd.setIsCompletelyPaid((byte)0);
												epd.setConfirmedQty(0);
												epd.setDeleteFlag((byte)1);
												epd.setPaymentFlag((byte)0);
												epd.setPriority((byte)0);
												epd.setDiscountFlag((byte)0);
												epd.setBomId(0);
												epd.setPageId(pageId);
												session.merge(epd);
											}else{
												
											}
										}
										
										//BP MONITORING
										String bpMonitorService=ele.getElementsByTagName("bpmonitoring_1028").item(0).getTextContent();
										if(bpMonitorService.equalsIgnoreCase("True")){
											ConditionRecordsServiceTbl ser=(ConditionRecordsServiceTbl)session.createQuery("from ConditionRecordsServiceTbl c where c.masterMaterialServiceHeaderTbl.materialServiceId=1028 and c.masterPayerPlanTbl.payerPlanId=1001 and c.masterConditionTypesTbl.conditionTypesId=1001").uniqueResult();
											if(ser!=null){
												EpisodeServiceRenderedTbl preepd=(EpisodeServiceRenderedTbl)session.createQuery("from EpisodeServiceRenderedTbl e where e.masterMaterialServiceHeaderTbl.materialServiceId=1028 and e.processId='"+cl.getPatientScreeningId()+"'").uniqueResult();
												EpisodeServiceRenderedTbl epd=new EpisodeServiceRenderedTbl();
												if(preepd!=null){
													epd.setServiceRenderedId(preepd.getServiceRenderedId());
												}
												MasterMaterialServiceHeaderTbl mat=new MasterMaterialServiceHeaderTbl();
												mat.setMaterialServiceId(1028);
												epd.setMasterMaterialServiceHeaderTbl(mat);
												epd.setEpisodeDetailsTbl(ep);
												epd.setMasterServiceMaterialGroupTbl(ser.getMasterServiceMaterialGroupTbl());
												epd.setMasterDepartmentTbl(ser.getMasterDepartmentTbl());
												epd.setPatientDetailsTbl(pat);
												epd.setMasterPayerPlanTbl(ser.getMasterPayerPlanTbl());
												epd.setServicePrice(ser.getPrice());
												epd.setMinAmount(ser.getMinAmount());
												epd.setQuantity(1);
												epd.setServiceAvail((byte)0);
												epd.setGeneratedBy("Digital");
												epd.setGeneratedDate(new Date());
												epd.setGeneratedTime(new Date());
												epd.setProcessId(cl.getPatientScreeningId());
												epd.setCaptureFrom("ScreeningForm");
												epd.setIsCompletelyPaid((byte)0);
												epd.setConfirmedQty(0);
												epd.setDeleteFlag((byte)1);
												epd.setPaymentFlag((byte)0);
												epd.setPriority((byte)0);
												epd.setDiscountFlag((byte)0);
												epd.setBomId(0);
												epd.setPageId(pageId);
												session.merge(epd);
											}else{
												
											}
										}
									}else{
										
									}
								}else{
									
								}
							}
							parseFlag = true;
						}
					}
					session.beginTransaction().commit();
			 }catch(Exception e){
				 e.printStackTrace();
			 }
		}catch(Exception e){
			e.printStackTrace();
		}
		return parseFlag;
	}
	
	public static boolean saveClinicalRecordGeneralXml(String formNumber){
		 boolean parseFlag = false;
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
		 		"<GetXML xmlns=\"http://ppod.fruits.dk/DocumentService\">"+
		 		"<Ticket>"+"0919f4e9-1062-4bae-8375-6b8367231a0a"+"</Ticket>"+
		 		"<TransactionID>"+formNumber+"</TransactionID>"+
		 		"</GetXML>"+
		 		"</soap:Body>"+
		 		"</soap:Envelope>";
			 
			 byte[] buffer = new byte[xmlInput.length()];
			 buffer = xmlInput.getBytes();
			 bout.write(buffer);
			 byte[] b = bout.toByteArray();
			 String SOAPAction = "http://ppod.fruits.dk/DocumentService/GetXML";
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
			 InputStreamReader isr = new InputStreamReader(httpConn.getInputStream());
			 BufferedReader in = new BufferedReader(isr);
			 //Write the SOAP message response to a String.
			 while ((responseString = in.readLine()) != null) {
				 outputString = outputString + responseString;
			 }
			 DigitalFormSave getNewTransactions = new DigitalFormSave();
			 //String formattedSOAPResponse = getNewTransactions.formatXML(outputString);
			 Document document = getNewTransactions.parseXmlFile(outputString);
			 NodeList nodeLst = document.getElementsByTagName("GetXMLResult");
			 String transactionResult = nodeLst.item(0).getTextContent();
			String formattedResponse = getNewTransactions.formatXML(transactionResult);
			
			 Document doc = getNewTransactions.parseXmlFile(transactionResult);
			 //log.info ("Root element of the doc is " + doc.getDocumentElement().getNodeName());
				try{
					Session session = HibernateUtil.getSessionFactory().getCurrentSession();
					session.beginTransaction();
					doc.getDocumentElement().normalize();
					NodeList listOfPersons = doc.getElementsByTagName("Page");
					for(int s=0; s<listOfPersons.getLength(); s++){
						PatientClinicalRecordTbl cl	=	new PatientClinicalRecordTbl();
						Node firstPersonNode = listOfPersons.item(s);
						SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
						String pageId=formNumber;//listOfPersons.item(s).getAttributes().getNamedItem("PageID").getNodeValue();
						String createdTime=listOfPersons.item(s).getAttributes().getNamedItem("CreationTime").getNodeValue();
						String penStartTime=listOfPersons.item(s).getAttributes().getNamedItem("PenStartTime").getNodeValue();
						String penId=listOfPersons.item(s).getAttributes().getNamedItem("PenID").getNodeValue();
						
						cl.setPageId(pageId);
						cl.setPenId(penId);
						cl.setPageStartTime(sdf.parse(penStartTime));
						cl.setGeneratedDate(sdf.parse(createdTime));
						if(firstPersonNode.getNodeType() == Node.ELEMENT_NODE){
							Element ele = (Element)firstPersonNode;
							NodeList patNode = ele.getElementsByTagName("PatientID");
							Element nameElement =(Element)patNode.item(0);
							NodeList patList = nameElement.getChildNodes();
							String patname="";
							if(patList.item(0)!=null && !patList.item(0).equals("")){
								patname=((Node)patList.item(0)).getNodeValue();
							}
							patname="REGN"+patname;
							List patCheckList=session.createQuery("from PatientDetailsTbl where patientId='"+patname+"'").list();
							if(patCheckList.size()>0){
								PatientDetailsTbl pat	=new PatientDetailsTbl();
								pat.setPatientId(patname);
								cl.setPatientDetailsTbl(pat);
								cl.setDigPatientId(patname);
								NodeList epdList = ele.getElementsByTagName("EpisodeID");
								Element epdElement =(Element)epdList.item(0);
								NodeList textLNList = epdElement.getChildNodes();
								String epdId= "";
								EpisodeDetailsTbl ep=new EpisodeDetailsTbl();
								if(textLNList.item(0)!=null && !textLNList.item(0).equals("")){
									epdId= ((Node)textLNList.item(0)).getNodeValue();
								}
								String epdType=(String)session.createQuery("select episodeType from EpisodeDetailsTbl where patientDetailsTbl.patientId='"+patname+"' and status='open'").uniqueResult();
								if(epdType.equalsIgnoreCase("opd")){
									epdId="OPED"+epdId;
								}else if(epdType.equalsIgnoreCase("ipd")){
									epdId="IPED"+epdId;
								}else if(epdType.equalsIgnoreCase("emg")){
									epdId="EMED"+epdId;
								}else if(epdType.equalsIgnoreCase("amb")){
									epdId="AMED"+epdId;
								}
								if(epdId!=null && !epdId.equalsIgnoreCase("")){
									ep=(EpisodeDetailsTbl)session.createQuery("from EpisodeDetailsTbl where patientDetailsTbl.patientId='"+patname+"' and episodeId='"+epdId+"' and status='open'").uniqueResult();
								}else{
									ep=(EpisodeDetailsTbl)session.createQuery("from EpisodeDetailsTbl where patientDetailsTbl.patientId='"+patname+"' and status='open'").uniqueResult();
								}
								if(ep!=null ){
									ep=(EpisodeDetailsTbl)session.createQuery("from EpisodeDetailsTbl where patientDetailsTbl.patientId='"+patname+"' and status='open'").uniqueResult();
									cl.setEpisodeDetailsTbl(ep);
									cl.setDigEpisodeId(ep.getEpisodeId());
									String crId="";
									PatientClinicalRecordTbl pcr	=	(PatientClinicalRecordTbl)session.createQuery("from PatientClinicalRecordTbl where pageId='"+cl.getPageId()+"'").uniqueResult();
									int year = Calendar.getInstance().get(Calendar.YEAR);
									if(pcr!=null){
										crId=pcr.getDcId();
									}else{
										 NumberRangesTbl nrange=new NumberRangesTbl();
										 nrange=(NumberRangesTbl)session.createQuery(" from NumberRangesTbl n where n.masterServiceEntityTbl.serviceEntityId=1001 and year="+year+" and n.masterDocumentTypeTbl.documentTypeId=(select d.masterDocumentTypeTbl.documentTypeId from DocumentTransactionTbl d where d.masterTransactionTypesTbl.transactionTypeId=1019)").uniqueResult();	
										 if(nrange!=null){
											 if(nrange.getCurrentNo().equals("000000")){
												 crId=nrange.getPrefix()+nrange.getFromNo();
											 }else if(Long.parseLong(nrange.getCurrentNo())<Long.parseLong(nrange.getToNo())){
												 crId=nrange.getPrefix()+String.valueOf(Long.parseLong(nrange.getCurrentNo())+1);
											 }
										 }
										 long currentRunNo=Long.parseLong(crId.substring(4));
										 Query qry = session.createQuery("update NumberRangesTbl n set n.currentNo="+currentRunNo+" where n.masterServiceEntityTbl.serviceEntityId=1001 and year="+year+" and n.masterDocumentTypeTbl.documentTypeId=(select d.masterDocumentTypeTbl.documentTypeId from DocumentTransactionTbl d where d.masterTransactionTypesTbl.transactionTypeId=1019)");
										 qry.executeUpdate();	
									}
									cl.setDcId(crId);
									cl.setGeneratedTime(new Date());
									cl.setTransactionId(Long.parseLong(formNumber));
									cl.setIsChiefComplaints((byte)1);
									cl.setIsDiagonisis((byte)1);
									cl.setIsServices((byte)1);
									cl.setIsDrugs((byte)1);
									session.merge(cl);
									
									//Saving Cheif Compliants.
									//Saving Fever
									String fever=ele.getElementsByTagName("n1003").item(0).getTextContent();
									if(fever!=null && fever.equalsIgnoreCase("True")){
										PatientCheifComplaintsTbl patCheif	=	new PatientCheifComplaintsTbl();
										patCheif.setDcId(crId);
										patCheif.setPatientDetailsTbl(pat);
										patCheif.setEpisodeDetailsTbl(ep);
										patCheif.setPageId(pageId);
										MasterCheifComplaintsTbl ch=(MasterCheifComplaintsTbl)session.createQuery("from MasterCheifComplaintsTbl where chiefComplaintId=1003").uniqueResult();
										patCheif.setMasterCheifComplaintsTbl(ch);
										patCheif.setDigChiefComplaintId(ch.getChiefComplaintId());
										PatientCheifComplaintsTbl prePatCheif=(PatientCheifComplaintsTbl)session.createQuery("from PatientCheifComplaintsTbl where pageId='"+pageId+"' and masterCheifComplaintsTbl.chiefComplaintId="+ch.getChiefComplaintId()+"").uniqueResult();
										if(prePatCheif!=null){
											patCheif.setId(prePatCheif.getId());
										}
										session.merge(patCheif);
									}
									//Saving Fever with chills
									String feverWithC=ele.getElementsByTagName("n1031").item(0).getTextContent();
									if(feverWithC!=null && feverWithC.equalsIgnoreCase("True")){
										PatientCheifComplaintsTbl patCheif	=	new PatientCheifComplaintsTbl();
										patCheif.setDcId(crId);
										patCheif.setPatientDetailsTbl(pat);
										patCheif.setEpisodeDetailsTbl(ep);
										patCheif.setPageId(pageId);
										MasterCheifComplaintsTbl ch=(MasterCheifComplaintsTbl)session.createQuery("from MasterCheifComplaintsTbl where chiefComplaintId=1031").uniqueResult();
										patCheif.setMasterCheifComplaintsTbl(ch);
										patCheif.setDigChiefComplaintId(ch.getChiefComplaintId());
										PatientCheifComplaintsTbl prePatCheif=(PatientCheifComplaintsTbl)session.createQuery("from PatientCheifComplaintsTbl where pageId='"+pageId+"' and masterCheifComplaintsTbl.chiefComplaintId="+ch.getChiefComplaintId()+"").uniqueResult();
										if(prePatCheif!=null){
											patCheif.setId(prePatCheif.getId());
										}
										session.merge(patCheif);
									}
									//Saving Fever with Eruption
									String feverWithE=ele.getElementsByTagName("n1032").item(0).getTextContent();
									if(feverWithE!=null && feverWithE.equalsIgnoreCase("True")){
										PatientCheifComplaintsTbl patCheif	=	new PatientCheifComplaintsTbl();
										patCheif.setDcId(crId);
										patCheif.setPatientDetailsTbl(pat);
										patCheif.setEpisodeDetailsTbl(ep);
										patCheif.setPageId(pageId);
										MasterCheifComplaintsTbl ch=(MasterCheifComplaintsTbl)session.createQuery("from MasterCheifComplaintsTbl where chiefComplaintId=1032").uniqueResult();
										patCheif.setMasterCheifComplaintsTbl(ch);
										patCheif.setDigChiefComplaintId(ch.getChiefComplaintId());
										PatientCheifComplaintsTbl prePatCheif=(PatientCheifComplaintsTbl)session.createQuery("from PatientCheifComplaintsTbl where pageId='"+pageId+"' and masterCheifComplaintsTbl.chiefComplaintId="+ch.getChiefComplaintId()+"").uniqueResult();
										if(prePatCheif!=null){
											patCheif.setId(prePatCheif.getId());
										}
										session.merge(patCheif);
									}
									//Saving Vomiting
									String vomiting=ele.getElementsByTagName("n1033").item(0).getTextContent();
									if(vomiting!=null && vomiting.equalsIgnoreCase("True")){
										PatientCheifComplaintsTbl patCheif	=	new PatientCheifComplaintsTbl();
										patCheif.setDcId(crId);
										patCheif.setPatientDetailsTbl(pat);
										patCheif.setEpisodeDetailsTbl(ep);
										patCheif.setPageId(pageId);
										MasterCheifComplaintsTbl ch=(MasterCheifComplaintsTbl)session.createQuery("from MasterCheifComplaintsTbl where chiefComplaintId=1033").uniqueResult();
										patCheif.setMasterCheifComplaintsTbl(ch);
										patCheif.setDigChiefComplaintId(ch.getChiefComplaintId());
										PatientCheifComplaintsTbl prePatCheif=(PatientCheifComplaintsTbl)session.createQuery("from PatientCheifComplaintsTbl where pageId='"+pageId+"' and masterCheifComplaintsTbl.chiefComplaintId="+ch.getChiefComplaintId()+"").uniqueResult();
										if(prePatCheif!=null){
											patCheif.setId(prePatCheif.getId());
										}
										session.merge(patCheif);
									}
									//Saving Pain in Abdomin
									String painInAbd=ele.getElementsByTagName("n1030").item(0).getTextContent();
									if(painInAbd!=null && painInAbd.equalsIgnoreCase("True")){
										PatientCheifComplaintsTbl patCheif	=	new PatientCheifComplaintsTbl();
										patCheif.setDcId(crId);
										patCheif.setPatientDetailsTbl(pat);
										patCheif.setEpisodeDetailsTbl(ep);
										patCheif.setPageId(pageId);
										MasterCheifComplaintsTbl ch=(MasterCheifComplaintsTbl)session.createQuery("from MasterCheifComplaintsTbl where chiefComplaintId=1030").uniqueResult();
										patCheif.setMasterCheifComplaintsTbl(ch);
										patCheif.setDigChiefComplaintId(ch.getChiefComplaintId());
										PatientCheifComplaintsTbl prePatCheif=(PatientCheifComplaintsTbl)session.createQuery("from PatientCheifComplaintsTbl where pageId='"+pageId+"' and masterCheifComplaintsTbl.chiefComplaintId="+ch.getChiefComplaintId()+"").uniqueResult();
										if(prePatCheif!=null){
											patCheif.setId(prePatCheif.getId());
										}
										session.merge(patCheif);
									}
									//Saving Loose Stool
									String looseStool=ele.getElementsByTagName("n1034").item(0).getTextContent();
									if(looseStool!=null && looseStool.equalsIgnoreCase("True")){
										PatientCheifComplaintsTbl patCheif	=	new PatientCheifComplaintsTbl();
										patCheif.setDcId(crId);
										patCheif.setPatientDetailsTbl(pat);
										patCheif.setEpisodeDetailsTbl(ep);
										patCheif.setPageId(pageId);
										MasterCheifComplaintsTbl ch=(MasterCheifComplaintsTbl)session.createQuery("from MasterCheifComplaintsTbl where chiefComplaintId=1034").uniqueResult();
										patCheif.setMasterCheifComplaintsTbl(ch);
										patCheif.setDigChiefComplaintId(ch.getChiefComplaintId());
										PatientCheifComplaintsTbl prePatCheif=(PatientCheifComplaintsTbl)session.createQuery("from PatientCheifComplaintsTbl where pageId='"+pageId+"' and masterCheifComplaintsTbl.chiefComplaintId="+ch.getChiefComplaintId()+"").uniqueResult();
										if(prePatCheif!=null){
											patCheif.setId(prePatCheif.getId());
										}
										session.merge(patCheif);
									}
									//Saving Nausea
									String nausea=ele.getElementsByTagName("n1035").item(0).getTextContent();
									if(nausea!=null && nausea.equalsIgnoreCase("True")){
										PatientCheifComplaintsTbl patCheif	=	new PatientCheifComplaintsTbl();
										patCheif.setDcId(crId);
										patCheif.setPatientDetailsTbl(pat);
										patCheif.setEpisodeDetailsTbl(ep);
										patCheif.setPageId(pageId);
										MasterCheifComplaintsTbl ch=(MasterCheifComplaintsTbl)session.createQuery("from MasterCheifComplaintsTbl where chiefComplaintId=1035").uniqueResult();
										patCheif.setMasterCheifComplaintsTbl(ch);
										patCheif.setDigChiefComplaintId(ch.getChiefComplaintId());
										PatientCheifComplaintsTbl prePatCheif=(PatientCheifComplaintsTbl)session.createQuery("from PatientCheifComplaintsTbl where pageId='"+pageId+"' and masterCheifComplaintsTbl.chiefComplaintId="+ch.getChiefComplaintId()+"").uniqueResult();
										if(prePatCheif!=null){
											patCheif.setId(prePatCheif.getId());
										}
										session.merge(patCheif);
									}
									//Saving Breathlessness
									String breathlessness=ele.getElementsByTagName("n1036").item(0).getTextContent();
									if(breathlessness!=null && breathlessness.equalsIgnoreCase("True")){
										PatientCheifComplaintsTbl patCheif	=	new PatientCheifComplaintsTbl();
										patCheif.setDcId(crId);
										patCheif.setPatientDetailsTbl(pat);
										patCheif.setEpisodeDetailsTbl(ep);
										patCheif.setPageId(pageId);
										MasterCheifComplaintsTbl ch=(MasterCheifComplaintsTbl)session.createQuery("from MasterCheifComplaintsTbl where chiefComplaintId=1036").uniqueResult();
										patCheif.setMasterCheifComplaintsTbl(ch);
										patCheif.setDigChiefComplaintId(ch.getChiefComplaintId());
										PatientCheifComplaintsTbl prePatCheif=(PatientCheifComplaintsTbl)session.createQuery("from PatientCheifComplaintsTbl where pageId='"+pageId+"' and masterCheifComplaintsTbl.chiefComplaintId="+ch.getChiefComplaintId()+"").uniqueResult();
										if(prePatCheif!=null){
											patCheif.setId(prePatCheif.getId());
										}
										session.merge(patCheif);
									}
									//Saving Weight Loss
									String weightLoss=ele.getElementsByTagName("n1010").item(0).getTextContent();
									if(weightLoss!=null && weightLoss.equalsIgnoreCase("True")){
										PatientCheifComplaintsTbl patCheif	=	new PatientCheifComplaintsTbl();
										patCheif.setDcId(crId);
										patCheif.setPatientDetailsTbl(pat);
										patCheif.setEpisodeDetailsTbl(ep);
										patCheif.setPageId(pageId);
										MasterCheifComplaintsTbl ch=(MasterCheifComplaintsTbl)session.createQuery("from MasterCheifComplaintsTbl where chiefComplaintId=1010").uniqueResult();
										patCheif.setMasterCheifComplaintsTbl(ch);
										patCheif.setDigChiefComplaintId(ch.getChiefComplaintId());
										PatientCheifComplaintsTbl prePatCheif=(PatientCheifComplaintsTbl)session.createQuery("from PatientCheifComplaintsTbl where pageId='"+pageId+"' and masterCheifComplaintsTbl.chiefComplaintId="+ch.getChiefComplaintId()+"").uniqueResult();
										if(prePatCheif!=null){
											patCheif.setId(prePatCheif.getId());
										}
										session.merge(patCheif);
									}
									//Saving Body Aches 
									String bodyAches=ele.getElementsByTagName("n1037").item(0).getTextContent();
									if(bodyAches!=null && bodyAches.equalsIgnoreCase("True")){
										PatientCheifComplaintsTbl patCheif	=	new PatientCheifComplaintsTbl();
										patCheif.setDcId(crId);
										patCheif.setPatientDetailsTbl(pat);
										patCheif.setEpisodeDetailsTbl(ep);
										patCheif.setPageId(pageId);
										MasterCheifComplaintsTbl ch=(MasterCheifComplaintsTbl)session.createQuery("from MasterCheifComplaintsTbl where chiefComplaintId=1037").uniqueResult();
										patCheif.setMasterCheifComplaintsTbl(ch);
										patCheif.setDigChiefComplaintId(ch.getChiefComplaintId());
										PatientCheifComplaintsTbl prePatCheif=(PatientCheifComplaintsTbl)session.createQuery("from PatientCheifComplaintsTbl where pageId='"+pageId+"' and masterCheifComplaintsTbl.chiefComplaintId="+ch.getChiefComplaintId()+"").uniqueResult();
										if(prePatCheif!=null){
											patCheif.setId(prePatCheif.getId());
										}
										session.merge(patCheif);
									}
									//Saving Loss of Appetite 
									String lossofAppetite=ele.getElementsByTagName("n1038").item(0).getTextContent();
									if(lossofAppetite!=null && lossofAppetite.equalsIgnoreCase("True")){
										PatientCheifComplaintsTbl patCheif	=	new PatientCheifComplaintsTbl();
										patCheif.setDcId(crId);
										patCheif.setPatientDetailsTbl(pat);
										patCheif.setEpisodeDetailsTbl(ep);
										patCheif.setPageId(pageId);
										MasterCheifComplaintsTbl ch=(MasterCheifComplaintsTbl)session.createQuery("from MasterCheifComplaintsTbl where chiefComplaintId=1038").uniqueResult();
										patCheif.setMasterCheifComplaintsTbl(ch);
										patCheif.setDigChiefComplaintId(ch.getChiefComplaintId());
										PatientCheifComplaintsTbl prePatCheif=(PatientCheifComplaintsTbl)session.createQuery("from PatientCheifComplaintsTbl where pageId='"+pageId+"' and masterCheifComplaintsTbl.chiefComplaintId="+ch.getChiefComplaintId()+"").uniqueResult();
										if(prePatCheif!=null){
											patCheif.setId(prePatCheif.getId());
										}
										session.merge(patCheif);
									}
									//Saving Cold & Cough 
									String coldCough=ele.getElementsByTagName("n1039").item(0).getTextContent();
									if(coldCough!=null && coldCough.equalsIgnoreCase("True")){
										PatientCheifComplaintsTbl patCheif	=	new PatientCheifComplaintsTbl();
										patCheif.setDcId(crId);
										patCheif.setPatientDetailsTbl(pat);
										patCheif.setEpisodeDetailsTbl(ep);
										patCheif.setPageId(pageId);
										MasterCheifComplaintsTbl ch=(MasterCheifComplaintsTbl)session.createQuery("from MasterCheifComplaintsTbl where chiefComplaintId=1039").uniqueResult();
										patCheif.setMasterCheifComplaintsTbl(ch);
										patCheif.setDigChiefComplaintId(ch.getChiefComplaintId());
										PatientCheifComplaintsTbl prePatCheif=(PatientCheifComplaintsTbl)session.createQuery("from PatientCheifComplaintsTbl where pageId='"+pageId+"' and masterCheifComplaintsTbl.chiefComplaintId="+ch.getChiefComplaintId()+"").uniqueResult();
										if(prePatCheif!=null){
											patCheif.setId(prePatCheif.getId());
										}
										session.merge(patCheif);
									}
									//Saving Headache 
									String headache=ele.getElementsByTagName("n1013").item(0).getTextContent();
									if(headache!=null && headache.equalsIgnoreCase("True")){
										PatientCheifComplaintsTbl patCheif	=	new PatientCheifComplaintsTbl();
										patCheif.setDcId(crId);
										patCheif.setPatientDetailsTbl(pat);
										patCheif.setEpisodeDetailsTbl(ep);
										patCheif.setPageId(pageId);
										MasterCheifComplaintsTbl ch=(MasterCheifComplaintsTbl)session.createQuery("from MasterCheifComplaintsTbl where chiefComplaintId=1013").uniqueResult();
										patCheif.setMasterCheifComplaintsTbl(ch);
										patCheif.setDigChiefComplaintId(ch.getChiefComplaintId());
										PatientCheifComplaintsTbl prePatCheif=(PatientCheifComplaintsTbl)session.createQuery("from PatientCheifComplaintsTbl where pageId='"+pageId+"' and masterCheifComplaintsTbl.chiefComplaintId="+ch.getChiefComplaintId()+"").uniqueResult();
										if(prePatCheif!=null){
											patCheif.setId(prePatCheif.getId());
										}
										session.merge(patCheif);
									}
									//Saving Throat Pain 
									String throatPain=ele.getElementsByTagName("n1040").item(0).getTextContent();
									if(throatPain!=null && throatPain.equalsIgnoreCase("True")){
										PatientCheifComplaintsTbl patCheif	=	new PatientCheifComplaintsTbl();
										patCheif.setDcId(crId);
										patCheif.setPatientDetailsTbl(pat);
										patCheif.setEpisodeDetailsTbl(ep);
										patCheif.setPageId(pageId);
										MasterCheifComplaintsTbl ch=(MasterCheifComplaintsTbl)session.createQuery("from MasterCheifComplaintsTbl where chiefComplaintId=1040").uniqueResult();
										patCheif.setMasterCheifComplaintsTbl(ch);
										patCheif.setDigChiefComplaintId(ch.getChiefComplaintId());
										PatientCheifComplaintsTbl prePatCheif=(PatientCheifComplaintsTbl)session.createQuery("from PatientCheifComplaintsTbl where pageId='"+pageId+"' and masterCheifComplaintsTbl.chiefComplaintId="+ch.getChiefComplaintId()+"").uniqueResult();
										if(prePatCheif!=null){
											patCheif.setId(prePatCheif.getId());
										}
										session.merge(patCheif);
									}
									
									//End of Cheif Compliants.
									
									//Saving Vitals of patient
									PatientVitalsTbl patPrevVital=(PatientVitalsTbl)session.createQuery("from PatientVitalsTbl p where p.patientScreeningTbl.patientScreeningId='"+cl.getDcId()+"'").uniqueResult();
									PatientVitalsTbl patVital=new PatientVitalsTbl();
									boolean vitalFlag=false;
									if(ele.getElementsByTagName("pulse-1").item(0)!=null && !ele.getElementsByTagName("pulse-1").item(0).equals("")){
										String vitalPulse=ele.getElementsByTagName("pulse-1").item(0).getTextContent();
										if(vitalPulse!=null && !vitalPulse.equalsIgnoreCase("")){
											patVital.setPulseRate(Integer.parseInt(vitalPulse));
											vitalFlag=true;
										}
									}
									if(ele.getElementsByTagName("bp-2").item(0)!=null && !ele.getElementsByTagName("bp-2").item(0).equals("")){
										String bp1=ele.getElementsByTagName("bp-2").item(0).getTextContent();
										if(bp1!=null && !bp1.equalsIgnoreCase("")){
											patVital.setBpSbp(Integer.parseInt(bp1));
											vitalFlag=true;
										}
									
									}
									if(ele.getElementsByTagName("bp-3").item(0)!=null && !ele.getElementsByTagName("bp-3").item(0).equals("")){
										String bp2=ele.getElementsByTagName("bp-3").item(0).getTextContent();
										if(bp2!=null && !bp2.equalsIgnoreCase("")){
											patVital.setBpDbp(Integer.parseInt(bp2));
											vitalFlag=true;
										}
									}
									if(ele.getElementsByTagName("rr-1").item(0)!=null && !ele.getElementsByTagName("rr-1").item(0).equals("")){
										String respiratoryRate=ele.getElementsByTagName("rr-1").item(0).getTextContent();
										if(respiratoryRate!=null && !respiratoryRate.equalsIgnoreCase("")){
											patVital.setRespiratoryRate(Integer.parseInt(respiratoryRate));
											vitalFlag=true;
										}
									}
									if(ele.getElementsByTagName("heart_rate-1").item(0)!=null && !ele.getElementsByTagName("heart_rate-1").item(0).equals("")){
										String heartRate=ele.getElementsByTagName("heart_rate-1").item(0).getTextContent();
										if(heartRate!=null && !heartRate.equalsIgnoreCase("")){
											patVital.setHeartRate(Integer.parseInt(heartRate));
											vitalFlag=true;
										}
									}
									if(ele.getElementsByTagName("temp-1").item(0)!=null && !ele.getElementsByTagName("temp-1").item(0).equals("")){
										String temp=ele.getElementsByTagName("temp-1").item(0).getTextContent();
										if(temp!=null && !temp.equalsIgnoreCase("")){
											patVital.setTemperature(Double.parseDouble(temp));
											vitalFlag=true;
										}
									}
									
									if(vitalFlag){
										patVital.setPatientDetailsTbl(pat);
										patVital.setEpisodeDetailsTbl(ep);
										patVital.setGeneratedDate(new Date());
										patVital.setGeneratedBy("Digital Pen");
										patVital.setGeneratedTime(new Date());
										patVital.setVitalDate(new Date());
										SimpleDateFormat hsdf=new SimpleDateFormat("HH:mm:SS");
										patVital.setVitalTime(hsdf.format(new Date()));
										BookBedTbl bed=(BookBedTbl)session.createQuery("from BookBedTbl b where b.patientDetailsTbl.patientId='"+pat.getPatientId()+"' and b.episodeDetailsTbl.episodeId='"+ep.getEpisodeId()+"'").uniqueResult();
										if(bed!=null){
											patVital.setMasterBedTbl(bed.getMasterBedTbl());
											patVital.setMasterWardTbl(bed.getMasterWardTbl());
											patVital.setMasterDepartmentTbl(bed.getMasterDepartmentTbl());
											patVital.setEmpDetailsTblByConsultantId(bed.getEmpDetailsTbl());
										}
										patVital.setPatientClinicalRecordTbl(cl);
										if(patPrevVital!=null){
											patVital.setId(patPrevVital.getId());
											session.merge(patVital);
										}else{ 
											String vitalId="";
											 NumberRangesTbl nrange=new NumberRangesTbl();
											 nrange=(NumberRangesTbl)session.createQuery(" from NumberRangesTbl n where n.masterServiceEntityTbl.serviceEntityId=1001 and year="+year+" and n.masterDocumentTypeTbl.documentTypeId=(select d.masterDocumentTypeTbl.documentTypeId from DocumentTransactionTbl d where d.masterTransactionTypesTbl.transactionTypeId=1018)").uniqueResult();	
											 if(nrange!=null){
												 if(nrange.getCurrentNo().equals("000000")){
													 vitalId=nrange.getPrefix()+nrange.getFromNo();
												 }else if(Long.parseLong(nrange.getCurrentNo())<Long.parseLong(nrange.getToNo())){
													 vitalId=nrange.getPrefix()+String.valueOf(Long.parseLong(nrange.getCurrentNo())+1);
												 }
												 long currentRunNo=Long.parseLong(vitalId.substring(4));
												 Query qry = session.createQuery("update NumberRangesTbl n set n.currentNo="+currentRunNo+" where n.masterServiceEntityTbl.serviceEntityId=1001 and year="+year+" and n.masterDocumentTypeTbl.documentTypeId=(select d.masterDocumentTypeTbl.documentTypeId from DocumentTransactionTbl d where d.masterTransactionTypesTbl.transactionTypeId=1018)");
												 qry.executeUpdate();
												 patVital.setId(vitalId);
												 session.save(patVital);
											 }
										}
									}
									//End of Saving Vitals of patient
									
									//Saving of Provisional diagnosis
									//Bacillary Dysentry Provisional Diagnosis
									String pbd=ele.getElementsByTagName("A03_9").item(0).getTextContent();
									if(pbd!=null && pbd.equalsIgnoreCase("True")){
										MasterIcdCodesTbl pDiag1Id=(MasterIcdCodesTbl)session.createQuery("from MasterIcdCodesTbl where icdCodeShortDesc='A03.9'").uniqueResult();	
										if(pDiag1Id!=null){
											PatientDiagnosisTbl pDiag=new PatientDiagnosisTbl();
											pDiag.setPatientDetailsTbl(pat);
											pDiag.setEpisodeDetailsTbl(ep);
											pDiag.setProcessId(crId);
											pDiag.setDiagnosisType("Provisional");
											pDiag.setCaptureFrom("ClinicalRecord");
											pDiag.setPageId(pageId);
											pDiag.setMasterIcdCodesTbl(pDiag1Id);
											pDiag.setDescription(pDiag1Id.getIcdCodeLongDesc());
											pDiag.setDigIcdCode("");
											PatientDiagnosisTbl pd=(PatientDiagnosisTbl)session.createQuery("from PatientDiagnosisTbl p where p.processId='"+cl.getDcId()+"' and p.pageId='"+cl.getPageId()+"' and p.masterIcdCodesTbl.icdCodeId='"+pDiag1Id.getIcdCodeId()+"' and p.diagnosisType='Provisional'").uniqueResult();
											if(pd!=null){
												pDiag.setId(pd.getId());
											}
											session.merge(pDiag);
										}else{
											
										}
									}
									//Viral Hepatitis Provisional Diagnosis
									String vh=ele.getElementsByTagName("P35_3").item(0).getTextContent();
									if(vh!=null && vh.equalsIgnoreCase("True")){
										MasterIcdCodesTbl pDiag1Id=(MasterIcdCodesTbl)session.createQuery("from MasterIcdCodesTbl where icdCodeShortDesc='P35.3'").uniqueResult();	
										if(pDiag1Id!=null){
											PatientDiagnosisTbl pDiag=new PatientDiagnosisTbl();
											pDiag.setPatientDetailsTbl(pat);
											pDiag.setEpisodeDetailsTbl(ep);
											pDiag.setProcessId(crId);
											pDiag.setDiagnosisType("Provisional");
											pDiag.setCaptureFrom("ClinicalRecord");
											pDiag.setPageId(pageId);
											pDiag.setMasterIcdCodesTbl(pDiag1Id);
											pDiag.setDescription(pDiag1Id.getIcdCodeLongDesc());
											pDiag.setDigIcdCode("");
											PatientDiagnosisTbl pd=(PatientDiagnosisTbl)session.createQuery("from PatientDiagnosisTbl p where p.processId='"+cl.getDcId()+"' and p.pageId='"+cl.getPageId()+"' and p.masterIcdCodesTbl.icdCodeId='"+pDiag1Id.getIcdCodeId()+"' and p.diagnosisType='Provisional'").uniqueResult();
											if(pd!=null){
												pDiag.setId(pd.getId());
											}
											session.merge(pDiag);
										}else{
											
										}
									}
									//Persistance Fever Provisional Diagnosis
									String pf=ele.getElementsByTagName("Z24_3").item(0).getTextContent();
									if(pf!=null && pf.equalsIgnoreCase("True")){
										MasterIcdCodesTbl pDiag1Id=(MasterIcdCodesTbl)session.createQuery("from MasterIcdCodesTbl where icdCodeShortDesc='Z24.3'").uniqueResult();	
										if(pDiag1Id!=null){
											PatientDiagnosisTbl pDiag=new PatientDiagnosisTbl();
											pDiag.setPatientDetailsTbl(pat);
											pDiag.setEpisodeDetailsTbl(ep);
											pDiag.setProcessId(crId);
											pDiag.setDiagnosisType("Provisional");
											pDiag.setCaptureFrom("ClinicalRecord");
											pDiag.setPageId(pageId);
											pDiag.setMasterIcdCodesTbl(pDiag1Id);
											pDiag.setDescription(pDiag1Id.getIcdCodeLongDesc());
											pDiag.setDigIcdCode("");
											PatientDiagnosisTbl pd=(PatientDiagnosisTbl)session.createQuery("from PatientDiagnosisTbl p where p.processId='"+cl.getDcId()+"' and p.pageId='"+cl.getPageId()+"' and p.masterIcdCodesTbl.icdCodeId='"+pDiag1Id.getIcdCodeId()+"' and p.diagnosisType='Provisional'").uniqueResult();
											if(pd!=null){
												pDiag.setId(pd.getId());
											}
											session.merge(pDiag);
										}else{
											
										}
									}
									//Malaria Provisional Diagnosis
									String mal=ele.getElementsByTagName("P37_4").item(0).getTextContent();
									if(mal!=null && mal.equalsIgnoreCase("True")){
										MasterIcdCodesTbl pDiag1Id=(MasterIcdCodesTbl)session.createQuery("from MasterIcdCodesTbl where icdCodeShortDesc='P37.4'").uniqueResult();	
										if(pDiag1Id!=null){
											PatientDiagnosisTbl pDiag=new PatientDiagnosisTbl();
											pDiag.setPatientDetailsTbl(pat);
											pDiag.setEpisodeDetailsTbl(ep);
											pDiag.setProcessId(crId);
											pDiag.setDiagnosisType("Provisional");
											pDiag.setCaptureFrom("ClinicalRecord");
											pDiag.setPageId(pageId);
											pDiag.setMasterIcdCodesTbl(pDiag1Id);
											pDiag.setDescription(pDiag1Id.getIcdCodeLongDesc());
											pDiag.setDigIcdCode("");
											PatientDiagnosisTbl pd=(PatientDiagnosisTbl)session.createQuery("from PatientDiagnosisTbl p where p.processId='"+cl.getDcId()+"' and p.pageId='"+cl.getPageId()+"' and p.masterIcdCodesTbl.icdCodeId='"+pDiag1Id.getIcdCodeId()+"' and p.diagnosisType='Provisional'").uniqueResult();
											if(pd!=null){
												pDiag.setId(pd.getId());
											}
											session.merge(pDiag);
										}else{
											
										}
									}
									//Dengue Provisional Diagnosis
									String den=ele.getElementsByTagName("A90").item(0).getTextContent();
									if(den!=null && den.equalsIgnoreCase("True")){
										MasterIcdCodesTbl pDiag1Id=(MasterIcdCodesTbl)session.createQuery("from MasterIcdCodesTbl where icdCodeShortDesc='A90'").uniqueResult();	
										if(pDiag1Id!=null){
											PatientDiagnosisTbl pDiag=new PatientDiagnosisTbl();
											pDiag.setPatientDetailsTbl(pat);
											pDiag.setEpisodeDetailsTbl(ep);
											pDiag.setProcessId(crId);
											pDiag.setDiagnosisType("Provisional");
											pDiag.setCaptureFrom("ClinicalRecord");
											pDiag.setPageId(pageId);
											pDiag.setMasterIcdCodesTbl(pDiag1Id);
											pDiag.setDescription(pDiag1Id.getIcdCodeLongDesc());
											pDiag.setDigIcdCode("");
											PatientDiagnosisTbl pd=(PatientDiagnosisTbl)session.createQuery("from PatientDiagnosisTbl p where p.processId='"+cl.getDcId()+"' and p.pageId='"+cl.getPageId()+"' and p.masterIcdCodesTbl.icdCodeId='"+pDiag1Id.getIcdCodeId()+"' and p.diagnosisType='Provisional'").uniqueResult();
											if(pd!=null){
												pDiag.setId(pd.getId());
											}
											session.merge(pDiag);
										}else{
											
										}
									}
									//Chikenguniya Provisional Diagnosis
									String chi=ele.getElementsByTagName("A92_0").item(0).getTextContent();
									if(chi!=null && chi.equalsIgnoreCase("True")){
										MasterIcdCodesTbl pDiag1Id=(MasterIcdCodesTbl)session.createQuery("from MasterIcdCodesTbl where icdCodeShortDesc='A92.0'").uniqueResult();	
										if(pDiag1Id!=null){
											PatientDiagnosisTbl pDiag=new PatientDiagnosisTbl();
											pDiag.setPatientDetailsTbl(pat);
											pDiag.setEpisodeDetailsTbl(ep);
											pDiag.setProcessId(crId);
											pDiag.setDiagnosisType("Provisional");
											pDiag.setCaptureFrom("ClinicalRecord");
											pDiag.setPageId(pageId);
											pDiag.setMasterIcdCodesTbl(pDiag1Id);
											pDiag.setDescription(pDiag1Id.getIcdCodeLongDesc());
											pDiag.setDigIcdCode("");
											PatientDiagnosisTbl pd=(PatientDiagnosisTbl)session.createQuery("from PatientDiagnosisTbl p where p.processId='"+cl.getDcId()+"' and p.pageId='"+cl.getPageId()+"' and p.masterIcdCodesTbl.icdCodeId='"+pDiag1Id.getIcdCodeId()+"' and p.diagnosisType='Provisional'").uniqueResult();
											if(pd!=null){
												pDiag.setId(pd.getId());
											}
											session.merge(pDiag);
										}else{
											
										}
									}
									//Measles Provisional Diagnosis
									String mea=ele.getElementsByTagName("Z24_4").item(0).getTextContent();
									if(mea!=null && mea.equalsIgnoreCase("True")){
										MasterIcdCodesTbl pDiag1Id=(MasterIcdCodesTbl)session.createQuery("from MasterIcdCodesTbl where icdCodeShortDesc='Z24.4'").uniqueResult();	
										if(pDiag1Id!=null){
											PatientDiagnosisTbl pDiag=new PatientDiagnosisTbl();
											pDiag.setPatientDetailsTbl(pat);
											pDiag.setEpisodeDetailsTbl(ep);
											pDiag.setProcessId(crId);
											pDiag.setDiagnosisType("Provisional");
											pDiag.setCaptureFrom("ClinicalRecord");
											pDiag.setPageId(pageId);
											pDiag.setMasterIcdCodesTbl(pDiag1Id);
											pDiag.setDescription(pDiag1Id.getIcdCodeLongDesc());
											pDiag.setDigIcdCode("");
											PatientDiagnosisTbl pd=(PatientDiagnosisTbl)session.createQuery("from PatientDiagnosisTbl p where p.processId='"+cl.getDcId()+"' and p.pageId='"+cl.getPageId()+"' and p.masterIcdCodesTbl.icdCodeId='"+pDiag1Id.getIcdCodeId()+"' and p.diagnosisType='Provisional'").uniqueResult();
											if(pd!=null){
												pDiag.setId(pd.getId());
											}
											session.merge(pDiag);
										}else{
											
										}
									}
									//Chikenpox Provisional Diagnosis
									String che=ele.getElementsByTagName("P35_8").item(0).getTextContent();
									if(che!=null && che.equalsIgnoreCase("True")){
										MasterIcdCodesTbl pDiag1Id=(MasterIcdCodesTbl)session.createQuery("from MasterIcdCodesTbl where icdCodeShortDesc='P35.8'").uniqueResult();	
										if(pDiag1Id!=null){
											PatientDiagnosisTbl pDiag=new PatientDiagnosisTbl();
											pDiag.setPatientDetailsTbl(pat);
											pDiag.setEpisodeDetailsTbl(ep);
											pDiag.setProcessId(crId);
											pDiag.setDiagnosisType("Provisional");
											pDiag.setCaptureFrom("ClinicalRecord");
											pDiag.setPageId(pageId);
											pDiag.setMasterIcdCodesTbl(pDiag1Id);
											pDiag.setDescription(pDiag1Id.getIcdCodeLongDesc());
											pDiag.setDigIcdCode("");
											PatientDiagnosisTbl pd=(PatientDiagnosisTbl)session.createQuery("from PatientDiagnosisTbl p where p.processId='"+cl.getDcId()+"' and p.pageId='"+cl.getPageId()+"' and p.masterIcdCodesTbl.icdCodeId='"+pDiag1Id.getIcdCodeId()+"' and p.diagnosisType='Provisional'").uniqueResult();
											if(pd!=null){
												pDiag.setId(pd.getId());
											}
											session.merge(pDiag);
										}else{
											
										}
									}
									//Meningitis Provisional Diagnosis
									String men=ele.getElementsByTagName("G03_9").item(0).getTextContent();
									if(men!=null && men.equalsIgnoreCase("True")){
										MasterIcdCodesTbl pDiag1Id=(MasterIcdCodesTbl)session.createQuery("from MasterIcdCodesTbl where icdCodeShortDesc='G03.9'").uniqueResult();	
										if(pDiag1Id!=null){
											PatientDiagnosisTbl pDiag=new PatientDiagnosisTbl();
											pDiag.setPatientDetailsTbl(pat);
											pDiag.setEpisodeDetailsTbl(ep);
											pDiag.setProcessId(crId);
											pDiag.setDiagnosisType("Provisional");
											pDiag.setCaptureFrom("ClinicalRecord");
											pDiag.setPageId(pageId);
											pDiag.setMasterIcdCodesTbl(pDiag1Id);
											pDiag.setDescription(pDiag1Id.getIcdCodeLongDesc());
											pDiag.setDigIcdCode("");
											PatientDiagnosisTbl pd=(PatientDiagnosisTbl)session.createQuery("from PatientDiagnosisTbl p where p.processId='"+cl.getDcId()+"' and p.pageId='"+cl.getPageId()+"' and p.masterIcdCodesTbl.icdCodeId='"+pDiag1Id.getIcdCodeId()+"' and p.diagnosisType='Provisional'").uniqueResult();
											if(pd!=null){
												pDiag.setId(pd.getId());
											}
											session.merge(pDiag);
										}else{
											
										}
									}
									//Pneumonia Provisional Diagnosis
									String pne=ele.getElementsByTagName("P23_8").item(0).getTextContent();
									if(pne!=null && pne.equalsIgnoreCase("True")){
										MasterIcdCodesTbl pDiag1Id=(MasterIcdCodesTbl)session.createQuery("from MasterIcdCodesTbl where icdCodeShortDesc='P23.8'").uniqueResult();	
										if(pDiag1Id!=null){
											PatientDiagnosisTbl pDiag=new PatientDiagnosisTbl();
											pDiag.setPatientDetailsTbl(pat);
											pDiag.setEpisodeDetailsTbl(ep);
											pDiag.setProcessId(crId);
											pDiag.setDiagnosisType("Provisional");
											pDiag.setCaptureFrom("ClinicalRecord");
											pDiag.setPageId(pageId);
											pDiag.setMasterIcdCodesTbl(pDiag1Id);
											pDiag.setDescription(pDiag1Id.getIcdCodeLongDesc());
											pDiag.setDigIcdCode("");
											PatientDiagnosisTbl pd=(PatientDiagnosisTbl)session.createQuery("from PatientDiagnosisTbl p where p.processId='"+cl.getDcId()+"' and p.pageId='"+cl.getPageId()+"' and p.masterIcdCodesTbl.icdCodeId='"+pDiag1Id.getIcdCodeId()+"' and p.diagnosisType='Provisional'").uniqueResult();
											if(pd!=null){
												pDiag.setId(pd.getId());
											}
											session.merge(pDiag);
										}else{
											
										}
									}
									//Diptheria Provisional Diagnosis
									String dip=ele.getElementsByTagName("Z23_6").item(0).getTextContent();
									if(dip!=null && dip.equalsIgnoreCase("True")){
										MasterIcdCodesTbl pDiag1Id=(MasterIcdCodesTbl)session.createQuery("from MasterIcdCodesTbl where icdCodeShortDesc='Z23.6'").uniqueResult();	
										if(pDiag1Id!=null){
											PatientDiagnosisTbl pDiag=new PatientDiagnosisTbl();
											pDiag.setPatientDetailsTbl(pat);
											pDiag.setEpisodeDetailsTbl(ep);
											pDiag.setProcessId(crId);
											pDiag.setDiagnosisType("Provisional");
											pDiag.setCaptureFrom("ClinicalRecord");
											pDiag.setPageId(pageId);
											pDiag.setMasterIcdCodesTbl(pDiag1Id);
											pDiag.setDescription(pDiag1Id.getIcdCodeLongDesc());
											pDiag.setDigIcdCode("");
											PatientDiagnosisTbl pd=(PatientDiagnosisTbl)session.createQuery("from PatientDiagnosisTbl p where p.processId='"+cl.getDcId()+"' and p.pageId='"+cl.getPageId()+"' and p.masterIcdCodesTbl.icdCodeId='"+pDiag1Id.getIcdCodeId()+"' and p.diagnosisType='Provisional'").uniqueResult();
											if(pd!=null){
												pDiag.setId(pd.getId());
											}
											session.merge(pDiag);
										}else{
											
										}
									}
									//Disease of Digestive System Provisional Diagnosis
									String dis=ele.getElementsByTagName("K59_1").item(0).getTextContent();
									if(dis!=null && dis.equalsIgnoreCase("True")){
										MasterIcdCodesTbl pDiag1Id=(MasterIcdCodesTbl)session.createQuery("from MasterIcdCodesTbl where icdCodeShortDesc='K59.1'").uniqueResult();	
										if(pDiag1Id!=null){
											PatientDiagnosisTbl pDiag=new PatientDiagnosisTbl();
											pDiag.setPatientDetailsTbl(pat);
											pDiag.setEpisodeDetailsTbl(ep);
											pDiag.setProcessId(crId);
											pDiag.setDiagnosisType("Provisional");
											pDiag.setCaptureFrom("ClinicalRecord");
											pDiag.setPageId(pageId);
											pDiag.setMasterIcdCodesTbl(pDiag1Id);
											pDiag.setDescription(pDiag1Id.getIcdCodeLongDesc());
											pDiag.setDigIcdCode("");
											PatientDiagnosisTbl pd=(PatientDiagnosisTbl)session.createQuery("from PatientDiagnosisTbl p where p.processId='"+cl.getDcId()+"' and p.pageId='"+cl.getPageId()+"' and p.masterIcdCodesTbl.icdCodeId='"+pDiag1Id.getIcdCodeId()+"' and p.diagnosisType='Provisional'").uniqueResult();
											if(pd!=null){
												pDiag.setId(pd.getId());
											}
											session.merge(pDiag);
										}else{
											
										}
									}
									//End of provisional diagnosis
									
									//Saving of Final diagnosis
									//Bacillary Dysentry Final Diagnosis
									String pbd1=ele.getElementsByTagName("A03_9-1").item(0).getTextContent();
									if(pbd1!=null && pbd1.equalsIgnoreCase("True")){
										MasterIcdCodesTbl pDiag1Id=(MasterIcdCodesTbl)session.createQuery("from MasterIcdCodesTbl where icdCodeShortDesc='A03.9'").uniqueResult();	
										if(pDiag1Id!=null){
											PatientDiagnosisTbl pDiag=new PatientDiagnosisTbl();
											pDiag.setPatientDetailsTbl(pat);
											pDiag.setEpisodeDetailsTbl(ep);
											pDiag.setProcessId(crId);
											pDiag.setDiagnosisType("Final");
											pDiag.setCaptureFrom("ClinicalRecord");
											pDiag.setPageId(pageId);
											pDiag.setMasterIcdCodesTbl(pDiag1Id);
											pDiag.setDescription(pDiag1Id.getIcdCodeLongDesc());
											pDiag.setDigIcdCode("");
											PatientDiagnosisTbl pd=(PatientDiagnosisTbl)session.createQuery("from PatientDiagnosisTbl p where p.processId='"+cl.getDcId()+"' and p.pageId='"+cl.getPageId()+"' and p.masterIcdCodesTbl.icdCodeId='"+pDiag1Id.getIcdCodeId()+"' and p.diagnosisType='Final'").uniqueResult();
											if(pd!=null){
												pDiag.setId(pd.getId());
											}
											session.merge(pDiag);
										}else{
											
										}
									}
									//Viral Hepatitis Final Diagnosis
									String vh1=ele.getElementsByTagName("P35_3-1").item(0).getTextContent();
									if(vh1!=null && vh1.equalsIgnoreCase("True")){
										MasterIcdCodesTbl pDiag1Id=(MasterIcdCodesTbl)session.createQuery("from MasterIcdCodesTbl where icdCodeShortDesc='P35.3'").uniqueResult();	
										if(pDiag1Id!=null){
											PatientDiagnosisTbl pDiag=new PatientDiagnosisTbl();
											pDiag.setPatientDetailsTbl(pat);
											pDiag.setEpisodeDetailsTbl(ep);
											pDiag.setProcessId(crId);
											pDiag.setDiagnosisType("Final");
											pDiag.setCaptureFrom("ClinicalRecord");
											pDiag.setPageId(pageId);
											pDiag.setMasterIcdCodesTbl(pDiag1Id);
											pDiag.setDescription(pDiag1Id.getIcdCodeLongDesc());
											pDiag.setDigIcdCode("");
											PatientDiagnosisTbl pd=(PatientDiagnosisTbl)session.createQuery("from PatientDiagnosisTbl p where p.processId='"+cl.getDcId()+"' and p.pageId='"+cl.getPageId()+"' and p.masterIcdCodesTbl.icdCodeId='"+pDiag1Id.getIcdCodeId()+"' and p.diagnosisType='Final'").uniqueResult();
											if(pd!=null){
												pDiag.setId(pd.getId());
											}
											session.merge(pDiag);
										}else{
											
										}
									}
									//Persistance Fever Final Diagnosis
									String pf1=ele.getElementsByTagName("Z24_3-1").item(0).getTextContent();
									if(pf1!=null && pf1.equalsIgnoreCase("True")){
										MasterIcdCodesTbl pDiag1Id=(MasterIcdCodesTbl)session.createQuery("from MasterIcdCodesTbl where icdCodeShortDesc='Z24.3'").uniqueResult();	
										if(pDiag1Id!=null){
											PatientDiagnosisTbl pDiag=new PatientDiagnosisTbl();
											pDiag.setPatientDetailsTbl(pat);
											pDiag.setEpisodeDetailsTbl(ep);
											pDiag.setProcessId(crId);
											pDiag.setDiagnosisType("Final");
											pDiag.setCaptureFrom("ClinicalRecord");
											pDiag.setPageId(pageId);
											pDiag.setMasterIcdCodesTbl(pDiag1Id);
											pDiag.setDescription(pDiag1Id.getIcdCodeLongDesc());
											pDiag.setDigIcdCode("");
											PatientDiagnosisTbl pd=(PatientDiagnosisTbl)session.createQuery("from PatientDiagnosisTbl p where p.processId='"+cl.getDcId()+"' and p.pageId='"+cl.getPageId()+"' and p.masterIcdCodesTbl.icdCodeId='"+pDiag1Id.getIcdCodeId()+"' and p.diagnosisType='Final'").uniqueResult();
											if(pd!=null){
												pDiag.setId(pd.getId());
											}
											session.merge(pDiag);
										}else{
											
										}
									}
									//Malaria Final Diagnosis
									String mal1=ele.getElementsByTagName("P37_4-1").item(0).getTextContent();
									if(mal1!=null && mal1.equalsIgnoreCase("True")){
										MasterIcdCodesTbl pDiag1Id=(MasterIcdCodesTbl)session.createQuery("from MasterIcdCodesTbl where icdCodeShortDesc='P37.4'").uniqueResult();	
										if(pDiag1Id!=null){
											PatientDiagnosisTbl pDiag=new PatientDiagnosisTbl();
											pDiag.setPatientDetailsTbl(pat);
											pDiag.setEpisodeDetailsTbl(ep);
											pDiag.setProcessId(crId);
											pDiag.setDiagnosisType("Final");
											pDiag.setCaptureFrom("ClinicalRecord");
											pDiag.setPageId(pageId);
											pDiag.setMasterIcdCodesTbl(pDiag1Id);
											pDiag.setDescription(pDiag1Id.getIcdCodeLongDesc());
											pDiag.setDigIcdCode("");
											PatientDiagnosisTbl pd=(PatientDiagnosisTbl)session.createQuery("from PatientDiagnosisTbl p where p.processId='"+cl.getDcId()+"' and p.pageId='"+cl.getPageId()+"' and p.masterIcdCodesTbl.icdCodeId='"+pDiag1Id.getIcdCodeId()+"' and p.diagnosisType='Final'").uniqueResult();
											if(pd!=null){
												pDiag.setId(pd.getId());
											}
											session.merge(pDiag);
										}else{
											
										}
									}
									//Dengue Final Diagnosis
									String den1=ele.getElementsByTagName("A90-1").item(0).getTextContent();
									if(den1!=null && den1.equalsIgnoreCase("True")){
										MasterIcdCodesTbl pDiag1Id=(MasterIcdCodesTbl)session.createQuery("from MasterIcdCodesTbl where icdCodeShortDesc='A90'").uniqueResult();	
										if(pDiag1Id!=null){
											PatientDiagnosisTbl pDiag=new PatientDiagnosisTbl();
											pDiag.setPatientDetailsTbl(pat);
											pDiag.setEpisodeDetailsTbl(ep);
											pDiag.setProcessId(crId);
											pDiag.setDiagnosisType("Final");
											pDiag.setCaptureFrom("ClinicalRecord");
											pDiag.setPageId(pageId);
											pDiag.setMasterIcdCodesTbl(pDiag1Id);
											pDiag.setDescription(pDiag1Id.getIcdCodeLongDesc());
											pDiag.setDigIcdCode("");
											PatientDiagnosisTbl pd=(PatientDiagnosisTbl)session.createQuery("from PatientDiagnosisTbl p where p.processId='"+cl.getDcId()+"' and p.pageId='"+cl.getPageId()+"' and p.masterIcdCodesTbl.icdCodeId='"+pDiag1Id.getIcdCodeId()+"' and p.diagnosisType='Final'").uniqueResult();
											if(pd!=null){
												pDiag.setId(pd.getId());
											}
											session.merge(pDiag);
										}else{
											
										}
									}
									//Chikenguniya Final Diagnosis
									String chi1=ele.getElementsByTagName("A92_0-1").item(0).getTextContent();
									if(chi1!=null && chi1.equalsIgnoreCase("True")){
										MasterIcdCodesTbl pDiag1Id=(MasterIcdCodesTbl)session.createQuery("from MasterIcdCodesTbl where icdCodeShortDesc='A92.0'").uniqueResult();	
										if(pDiag1Id!=null){
											PatientDiagnosisTbl pDiag=new PatientDiagnosisTbl();
											pDiag.setPatientDetailsTbl(pat);
											pDiag.setEpisodeDetailsTbl(ep);
											pDiag.setProcessId(crId);
											pDiag.setDiagnosisType("Final");
											pDiag.setCaptureFrom("ClinicalRecord");
											pDiag.setPageId(pageId);
											pDiag.setMasterIcdCodesTbl(pDiag1Id);
											pDiag.setDescription(pDiag1Id.getIcdCodeLongDesc());
											pDiag.setDigIcdCode("");
											PatientDiagnosisTbl pd=(PatientDiagnosisTbl)session.createQuery("from PatientDiagnosisTbl p where p.processId='"+cl.getDcId()+"' and p.pageId='"+cl.getPageId()+"' and p.masterIcdCodesTbl.icdCodeId='"+pDiag1Id.getIcdCodeId()+"' and p.diagnosisType='Final'").uniqueResult();
											if(pd!=null){
												pDiag.setId(pd.getId());
											}
											session.merge(pDiag);
										}else{
											
										}
									}
									//Measles Final Diagnosis
									String mea1=ele.getElementsByTagName("Z24_4-1").item(0).getTextContent();
									if(mea1!=null && mea1.equalsIgnoreCase("True")){
										MasterIcdCodesTbl pDiag1Id=(MasterIcdCodesTbl)session.createQuery("from MasterIcdCodesTbl where icdCodeShortDesc='Z24.4'").uniqueResult();	
										if(pDiag1Id!=null){
											PatientDiagnosisTbl pDiag=new PatientDiagnosisTbl();
											pDiag.setPatientDetailsTbl(pat);
											pDiag.setEpisodeDetailsTbl(ep);
											pDiag.setProcessId(crId);
											pDiag.setDiagnosisType("Final");
											pDiag.setCaptureFrom("ClinicalRecord");
											pDiag.setPageId(pageId);
											pDiag.setMasterIcdCodesTbl(pDiag1Id);
											pDiag.setDescription(pDiag1Id.getIcdCodeLongDesc());
											pDiag.setDigIcdCode("");
											PatientDiagnosisTbl pd=(PatientDiagnosisTbl)session.createQuery("from PatientDiagnosisTbl p where p.processId='"+cl.getDcId()+"' and p.pageId='"+cl.getPageId()+"' and p.masterIcdCodesTbl.icdCodeId='"+pDiag1Id.getIcdCodeId()+"' and p.diagnosisType='Final'").uniqueResult();
											if(pd!=null){
												pDiag.setId(pd.getId());
											}
											session.merge(pDiag);
										}else{
											
										}
									}
									//Chikenpox Final Diagnosis
									String che1=ele.getElementsByTagName("P35_8-1").item(0).getTextContent();
									if(che1!=null && che1.equalsIgnoreCase("True")){
										MasterIcdCodesTbl pDiag1Id=(MasterIcdCodesTbl)session.createQuery("from MasterIcdCodesTbl where icdCodeShortDesc='P35.8'").uniqueResult();	
										if(pDiag1Id!=null){
											PatientDiagnosisTbl pDiag=new PatientDiagnosisTbl();
											pDiag.setPatientDetailsTbl(pat);
											pDiag.setEpisodeDetailsTbl(ep);
											pDiag.setProcessId(crId);
											pDiag.setDiagnosisType("Final");
											pDiag.setCaptureFrom("ClinicalRecord");
											pDiag.setPageId(pageId);
											pDiag.setMasterIcdCodesTbl(pDiag1Id);
											pDiag.setDescription(pDiag1Id.getIcdCodeLongDesc());
											pDiag.setDigIcdCode("");
											PatientDiagnosisTbl pd=(PatientDiagnosisTbl)session.createQuery("from PatientDiagnosisTbl p where p.processId='"+cl.getDcId()+"' and p.pageId='"+cl.getPageId()+"' and p.masterIcdCodesTbl.icdCodeId='"+pDiag1Id.getIcdCodeId()+"' and p.diagnosisType='Final'").uniqueResult();
											if(pd!=null){
												pDiag.setId(pd.getId());
											}
											session.merge(pDiag);
										}else{
											
										}
									}
									//Meningitis Final Diagnosis
									String men1=ele.getElementsByTagName("G03_9-1").item(0).getTextContent();
									if(men1!=null && men1.equalsIgnoreCase("True")){
										MasterIcdCodesTbl pDiag1Id=(MasterIcdCodesTbl)session.createQuery("from MasterIcdCodesTbl where icdCodeShortDesc='G03.9'").uniqueResult();	
										if(pDiag1Id!=null){
											PatientDiagnosisTbl pDiag=new PatientDiagnosisTbl();
											pDiag.setPatientDetailsTbl(pat);
											pDiag.setEpisodeDetailsTbl(ep);
											pDiag.setProcessId(crId);
											pDiag.setDiagnosisType("Final");
											pDiag.setCaptureFrom("ClinicalRecord");
											pDiag.setPageId(pageId);
											pDiag.setMasterIcdCodesTbl(pDiag1Id);
											pDiag.setDescription(pDiag1Id.getIcdCodeLongDesc());
											pDiag.setDigIcdCode("");
											PatientDiagnosisTbl pd=(PatientDiagnosisTbl)session.createQuery("from PatientDiagnosisTbl p where p.processId='"+cl.getDcId()+"' and p.pageId='"+cl.getPageId()+"' and p.masterIcdCodesTbl.icdCodeId='"+pDiag1Id.getIcdCodeId()+"' and p.diagnosisType='Final'").uniqueResult();
											if(pd!=null){
												pDiag.setId(pd.getId());
											}
											session.merge(pDiag);
										}else{
											
										}
									}
									//Pneumonia Final Diagnosis
									String pne1=ele.getElementsByTagName("P23_8-1").item(0).getTextContent();
									if(pne1!=null && pne1.equalsIgnoreCase("True")){
										MasterIcdCodesTbl pDiag1Id=(MasterIcdCodesTbl)session.createQuery("from MasterIcdCodesTbl where icdCodeShortDesc='P23.8'").uniqueResult();	
										if(pDiag1Id!=null){
											PatientDiagnosisTbl pDiag=new PatientDiagnosisTbl();
											pDiag.setPatientDetailsTbl(pat);
											pDiag.setEpisodeDetailsTbl(ep);
											pDiag.setProcessId(crId);
											pDiag.setDiagnosisType("Final");
											pDiag.setCaptureFrom("ClinicalRecord");
											pDiag.setPageId(pageId);
											pDiag.setMasterIcdCodesTbl(pDiag1Id);
											pDiag.setDescription(pDiag1Id.getIcdCodeLongDesc());
											pDiag.setDigIcdCode("");
											PatientDiagnosisTbl pd=(PatientDiagnosisTbl)session.createQuery("from PatientDiagnosisTbl p where p.processId='"+cl.getDcId()+"' and p.pageId='"+cl.getPageId()+"' and p.masterIcdCodesTbl.icdCodeId='"+pDiag1Id.getIcdCodeId()+"' and p.diagnosisType='Final'").uniqueResult();
											if(pd!=null){
												pDiag.setId(pd.getId());
											}
											session.merge(pDiag);
										}else{
											
										}
									}
									//Diptheria Final Diagnosis
									String dip1=ele.getElementsByTagName("Z23_6-1").item(0).getTextContent();
									if(dip1!=null && dip1.equalsIgnoreCase("True")){
										MasterIcdCodesTbl pDiag1Id=(MasterIcdCodesTbl)session.createQuery("from MasterIcdCodesTbl where icdCodeShortDesc='Z23.6'").uniqueResult();	
										if(pDiag1Id!=null){
											PatientDiagnosisTbl pDiag=new PatientDiagnosisTbl();
											pDiag.setPatientDetailsTbl(pat);
											pDiag.setEpisodeDetailsTbl(ep);
											pDiag.setProcessId(crId);
											pDiag.setDiagnosisType("Final");
											pDiag.setCaptureFrom("ClinicalRecord");
											pDiag.setPageId(pageId);
											pDiag.setMasterIcdCodesTbl(pDiag1Id);
											pDiag.setDescription(pDiag1Id.getIcdCodeLongDesc());
											pDiag.setDigIcdCode("");
											PatientDiagnosisTbl pd=(PatientDiagnosisTbl)session.createQuery("from PatientDiagnosisTbl p where p.processId='"+cl.getDcId()+"' and p.pageId='"+cl.getPageId()+"' and p.masterIcdCodesTbl.icdCodeId='"+pDiag1Id.getIcdCodeId()+"' and p.diagnosisType='Final'").uniqueResult();
											if(pd!=null){
												pDiag.setId(pd.getId());
											}
											session.merge(pDiag);
										}else{
											
										}
									}
									//Disease of Digestive System Final Diagnosis
									String dis1=ele.getElementsByTagName("K59_1-1").item(0).getTextContent();
									if(dis1!=null && dis1.equalsIgnoreCase("True")){
										MasterIcdCodesTbl pDiag1Id=(MasterIcdCodesTbl)session.createQuery("from MasterIcdCodesTbl where icdCodeShortDesc='K59.1'").uniqueResult();	
										if(pDiag1Id!=null){
											PatientDiagnosisTbl pDiag=new PatientDiagnosisTbl();
											pDiag.setPatientDetailsTbl(pat);
											pDiag.setEpisodeDetailsTbl(ep);
											pDiag.setProcessId(crId);
											pDiag.setDiagnosisType("Final");
											pDiag.setCaptureFrom("ClinicalRecord");
											pDiag.setPageId(pageId);
											pDiag.setMasterIcdCodesTbl(pDiag1Id);
											pDiag.setDescription(pDiag1Id.getIcdCodeLongDesc());
											pDiag.setDigIcdCode("");
											PatientDiagnosisTbl pd=(PatientDiagnosisTbl)session.createQuery("from PatientDiagnosisTbl p where p.processId='"+cl.getDcId()+"' and p.pageId='"+cl.getPageId()+"' and p.masterIcdCodesTbl.icdCodeId='"+pDiag1Id.getIcdCodeId()+"' and p.diagnosisType='Final'").uniqueResult();
											if(pd!=null){
												pDiag.setId(pd.getId());
											}
											session.merge(pDiag);
										}else{
											
										}
									}
									
									//End of final diagnosis.
									
									//Start Of Investigations
									
									//Saving Ultrasound Sonography
									String usg=ele.getElementsByTagName("n1050").item(0).getTextContent();
									if(usg!=null && usg.equalsIgnoreCase("True")){
										MasterMaterialServiceHeaderTbl matSer=new MasterMaterialServiceHeaderTbl();
										matSer=(MasterMaterialServiceHeaderTbl)session.createQuery("from MasterMaterialServiceHeaderTbl where materialServiceDesc='Ultrasound Sonography'").uniqueResult();
										if(matSer!=null){
											ConditionRecordsServiceTbl conSer=(ConditionRecordsServiceTbl)session.createQuery(" from ConditionRecordsServiceTbl where masterMaterialServiceHeaderTbl.materialServiceId="+matSer.getMaterialServiceId()+" and masterPayerPlanTbl.payerPlanId=1001").uniqueResult();
											if(conSer!=null){
												EpisodeServiceRenderedTbl service=new EpisodeServiceRenderedTbl();
												service.setMasterMaterialServiceHeaderTbl(matSer);
												service.setMasterServiceMaterialGroupTbl(matSer.getMasterServiceMaterialGroupTbl());
												service.setMasterDepartmentTbl(matSer.getMasterDepartmentTbl());
												service.setMasterPayerPlanTbl(conSer.getMasterPayerPlanTbl());
												service.setMinAmount(conSer.getMinAmount());
												service.setServicePrice(conSer.getPrice());
												service.setQuantity(1);
												service.setServiceAvail((byte)0);
												service.setDeleteFlag((byte)1);
												service.setPaymentFlag((byte)0);
												service.setConfirmedQty(0);
												service.setBomId(0);
												service.setDiscountFlag((byte)0);
												service.setPriority((byte)0);
												service.setPatientDetailsTbl(pat);
												service.setEpisodeDetailsTbl(ep);
												service.setProcessId(crId);
												service.setCaptureFrom("ClinicalRecord");
												service.setGeneratedTime(new Date());
												service.setPageId(pageId);
												service.setGeneratedDate(new Date());
												EpisodeServiceRenderedTbl preService=(EpisodeServiceRenderedTbl)session.createQuery("from EpisodeServiceRenderedTbl where pageId='"+pageId+"' and masterMaterialServiceHeaderTbl.materialServiceId='"+matSer.getMaterialServiceId()+"'").uniqueResult();
												if(preService!=null){
													service.setServiceRenderedId(preService.getServiceRenderedId());
												}
												session.merge(service);
											}else{
												
											}
										}else{
											
										}
									}
									
									//Saving Blood Smear
									String bloodSmear=ele.getElementsByTagName("n1053").item(0).getTextContent();
									if(bloodSmear!=null && bloodSmear.equalsIgnoreCase("True")){
										MasterMaterialServiceHeaderTbl matSer=new MasterMaterialServiceHeaderTbl();
										matSer=(MasterMaterialServiceHeaderTbl)session.createQuery("from MasterMaterialServiceHeaderTbl where materialServiceDesc='Blood Smear'").uniqueResult();
										if(matSer!=null){
											ConditionRecordsServiceTbl conSer=(ConditionRecordsServiceTbl)session.createQuery(" from ConditionRecordsServiceTbl where masterMaterialServiceHeaderTbl.materialServiceId="+matSer.getMaterialServiceId()+" and masterPayerPlanTbl.payerPlanId=1001").uniqueResult();
											if(conSer!=null){
												EpisodeServiceRenderedTbl service=new EpisodeServiceRenderedTbl();
												service.setMasterMaterialServiceHeaderTbl(matSer);
												service.setMasterServiceMaterialGroupTbl(matSer.getMasterServiceMaterialGroupTbl());
												service.setMasterDepartmentTbl(matSer.getMasterDepartmentTbl());
												service.setMasterPayerPlanTbl(conSer.getMasterPayerPlanTbl());
												service.setMinAmount(conSer.getMinAmount());
												service.setServicePrice(conSer.getPrice());
												service.setQuantity(1);
												service.setServiceAvail((byte)0);
												service.setDeleteFlag((byte)1);
												service.setPaymentFlag((byte)0);
												service.setConfirmedQty(0);
												service.setBomId(0);
												service.setDiscountFlag((byte)0);
												service.setPriority((byte)0);
												service.setPatientDetailsTbl(pat);
												service.setEpisodeDetailsTbl(ep);
												service.setProcessId(crId);
												service.setCaptureFrom("ClinicalRecord");
												service.setGeneratedTime(new Date());
												service.setPageId(pageId);
												service.setGeneratedDate(new Date());
												EpisodeServiceRenderedTbl preService=(EpisodeServiceRenderedTbl)session.createQuery("from EpisodeServiceRenderedTbl where pageId='"+pageId+"' and masterMaterialServiceHeaderTbl.materialServiceId='"+matSer.getMaterialServiceId()+"'").uniqueResult();
												if(preService!=null){
													service.setServiceRenderedId(preService.getServiceRenderedId());
												}
												session.merge(service);
											}else{
												
											}
										}else{
											
										}
									}
									
									//Saving Chest X-Ray
									String chestXray=ele.getElementsByTagName("n1011").item(0).getTextContent();
									if(chestXray!=null && chestXray.equalsIgnoreCase("True")){
										MasterMaterialServiceHeaderTbl matSer=new MasterMaterialServiceHeaderTbl();
										matSer=(MasterMaterialServiceHeaderTbl)session.createQuery("from MasterMaterialServiceHeaderTbl where materialServiceDesc='Chest X-Ray'").uniqueResult();
										if(matSer!=null){
											ConditionRecordsServiceTbl conSer=(ConditionRecordsServiceTbl)session.createQuery(" from ConditionRecordsServiceTbl where masterMaterialServiceHeaderTbl.materialServiceId="+matSer.getMaterialServiceId()+" and masterPayerPlanTbl.payerPlanId=1001").uniqueResult();
											if(conSer!=null){
												EpisodeServiceRenderedTbl service=new EpisodeServiceRenderedTbl();
												service.setMasterMaterialServiceHeaderTbl(matSer);
												service.setMasterServiceMaterialGroupTbl(matSer.getMasterServiceMaterialGroupTbl());
												service.setMasterDepartmentTbl(matSer.getMasterDepartmentTbl());
												service.setMasterPayerPlanTbl(conSer.getMasterPayerPlanTbl());
												service.setMinAmount(conSer.getMinAmount());
												service.setServicePrice(conSer.getPrice());
												service.setQuantity(1);
												service.setServiceAvail((byte)0);
												service.setDeleteFlag((byte)1);
												service.setPaymentFlag((byte)0);
												service.setConfirmedQty(0);
												service.setBomId(0);
												service.setDiscountFlag((byte)0);
												service.setPriority((byte)0);
												service.setPatientDetailsTbl(pat);
												service.setEpisodeDetailsTbl(ep);
												service.setProcessId(crId);
												service.setCaptureFrom("ClinicalRecord");
												service.setGeneratedTime(new Date());
												service.setPageId(pageId);
												service.setGeneratedDate(new Date());
												EpisodeServiceRenderedTbl preService=(EpisodeServiceRenderedTbl)session.createQuery("from EpisodeServiceRenderedTbl where pageId='"+pageId+"' and masterMaterialServiceHeaderTbl.materialServiceId='"+matSer.getMaterialServiceId()+"'").uniqueResult();
												if(preService!=null){
													service.setServiceRenderedId(preService.getServiceRenderedId());
												}
												session.merge(service);
											}else{
												
											}
										}else{
											
										}
									}
									
									//Saving ESR
									String esr=ele.getElementsByTagName("vsg-3").item(0).getTextContent();
									if(esr!=null && esr.equalsIgnoreCase("True")){
										MasterMaterialServiceHeaderTbl matSer=new MasterMaterialServiceHeaderTbl();
										matSer=(MasterMaterialServiceHeaderTbl)session.createQuery("from MasterMaterialServiceHeaderTbl where materialServiceDesc='ESR'").uniqueResult();
										if(matSer!=null){
											ConditionRecordsServiceTbl conSer=(ConditionRecordsServiceTbl)session.createQuery(" from ConditionRecordsServiceTbl where masterMaterialServiceHeaderTbl.materialServiceId="+matSer.getMaterialServiceId()+" and masterPayerPlanTbl.payerPlanId=1001").uniqueResult();
											if(conSer!=null){
												EpisodeServiceRenderedTbl service=new EpisodeServiceRenderedTbl();
												service.setMasterMaterialServiceHeaderTbl(matSer);
												service.setMasterServiceMaterialGroupTbl(matSer.getMasterServiceMaterialGroupTbl());
												service.setMasterDepartmentTbl(matSer.getMasterDepartmentTbl());
												service.setMasterPayerPlanTbl(conSer.getMasterPayerPlanTbl());
												service.setMinAmount(conSer.getMinAmount());
												service.setServicePrice(conSer.getPrice());
												service.setQuantity(1);
												service.setServiceAvail((byte)0);
												service.setDeleteFlag((byte)1);
												service.setPaymentFlag((byte)0);
												service.setConfirmedQty(0);
												service.setBomId(0);
												service.setDiscountFlag((byte)0);
												service.setPriority((byte)0);
												service.setPatientDetailsTbl(pat);
												service.setEpisodeDetailsTbl(ep);
												service.setProcessId(crId);
												service.setCaptureFrom("ClinicalRecord");
												service.setGeneratedTime(new Date());
												service.setPageId(pageId);
												service.setGeneratedDate(new Date());
												EpisodeServiceRenderedTbl preService=(EpisodeServiceRenderedTbl)session.createQuery("from EpisodeServiceRenderedTbl where pageId='"+pageId+"' and masterMaterialServiceHeaderTbl.materialServiceId='"+matSer.getMaterialServiceId()+"'").uniqueResult();
												if(preService!=null){
													service.setServiceRenderedId(preService.getServiceRenderedId());
												}
												session.merge(service);
											}else{
												
											}
										}else{
											
										}
									}
									
									//Saving FBS
									String fbs=ele.getElementsByTagName("n1023").item(0).getTextContent();
									if(fbs!=null && fbs.equalsIgnoreCase("True")){
										MasterMaterialServiceHeaderTbl matSer=new MasterMaterialServiceHeaderTbl();
										matSer=(MasterMaterialServiceHeaderTbl)session.createQuery("from MasterMaterialServiceHeaderTbl where materialServiceDesc='FBS'").uniqueResult();
										if(matSer!=null){
											ConditionRecordsServiceTbl conSer=(ConditionRecordsServiceTbl)session.createQuery(" from ConditionRecordsServiceTbl where masterMaterialServiceHeaderTbl.materialServiceId="+matSer.getMaterialServiceId()+" and masterPayerPlanTbl.payerPlanId=1001").uniqueResult();
											if(conSer!=null){
												EpisodeServiceRenderedTbl service=new EpisodeServiceRenderedTbl();
												service.setMasterMaterialServiceHeaderTbl(matSer);
												service.setMasterServiceMaterialGroupTbl(matSer.getMasterServiceMaterialGroupTbl());
												service.setMasterDepartmentTbl(matSer.getMasterDepartmentTbl());
												service.setMasterPayerPlanTbl(conSer.getMasterPayerPlanTbl());
												service.setMinAmount(conSer.getMinAmount());
												service.setServicePrice(conSer.getPrice());
												service.setQuantity(1);
												service.setServiceAvail((byte)0);
												service.setDeleteFlag((byte)1);
												service.setPaymentFlag((byte)0);
												service.setConfirmedQty(0);
												service.setBomId(0);
												service.setDiscountFlag((byte)0);
												service.setPriority((byte)0);
												service.setPatientDetailsTbl(pat);
												service.setEpisodeDetailsTbl(ep);
												service.setProcessId(crId);
												service.setCaptureFrom("ClinicalRecord");
												service.setGeneratedTime(new Date());
												service.setPageId(pageId);
												service.setGeneratedDate(new Date());
												EpisodeServiceRenderedTbl preService=(EpisodeServiceRenderedTbl)session.createQuery("from EpisodeServiceRenderedTbl where pageId='"+pageId+"' and masterMaterialServiceHeaderTbl.materialServiceId='"+matSer.getMaterialServiceId()+"'").uniqueResult();
												if(preService!=null){
													service.setServiceRenderedId(preService.getServiceRenderedId());
												}
												session.merge(service);
											}else{
												
											}
										}else{
											
										}
									}
									
									//Saving Stool test & Culture
									String stTest=ele.getElementsByTagName("n1052").item(0).getTextContent();
									if(stTest!=null && stTest.equalsIgnoreCase("True")){
										MasterMaterialServiceHeaderTbl matSer=new MasterMaterialServiceHeaderTbl();
										matSer=(MasterMaterialServiceHeaderTbl)session.createQuery("from MasterMaterialServiceHeaderTbl where materialServiceDesc='Stool test & Culture'").uniqueResult();
										if(matSer!=null){
											ConditionRecordsServiceTbl conSer=(ConditionRecordsServiceTbl)session.createQuery(" from ConditionRecordsServiceTbl where masterMaterialServiceHeaderTbl.materialServiceId="+matSer.getMaterialServiceId()+" and masterPayerPlanTbl.payerPlanId=1001").uniqueResult();
											if(conSer!=null){
												EpisodeServiceRenderedTbl service=new EpisodeServiceRenderedTbl();
												service.setMasterMaterialServiceHeaderTbl(matSer);
												service.setMasterServiceMaterialGroupTbl(matSer.getMasterServiceMaterialGroupTbl());
												service.setMasterDepartmentTbl(matSer.getMasterDepartmentTbl());
												service.setMasterPayerPlanTbl(conSer.getMasterPayerPlanTbl());
												service.setMinAmount(conSer.getMinAmount());
												service.setServicePrice(conSer.getPrice());
												service.setQuantity(1);
												service.setServiceAvail((byte)0);
												service.setDeleteFlag((byte)1);
												service.setPaymentFlag((byte)0);
												service.setConfirmedQty(0);
												service.setBomId(0);
												service.setDiscountFlag((byte)0);
												service.setPriority((byte)0);
												service.setPatientDetailsTbl(pat);
												service.setEpisodeDetailsTbl(ep);
												service.setProcessId(crId);
												service.setCaptureFrom("ClinicalRecord");
												service.setGeneratedTime(new Date());
												service.setPageId(pageId);
												service.setGeneratedDate(new Date());
												EpisodeServiceRenderedTbl preService=(EpisodeServiceRenderedTbl)session.createQuery("from EpisodeServiceRenderedTbl where pageId='"+pageId+"' and masterMaterialServiceHeaderTbl.materialServiceId='"+matSer.getMaterialServiceId()+"'").uniqueResult();
												if(preService!=null){
													service.setServiceRenderedId(preService.getServiceRenderedId());
												}
												session.merge(service);
											}else{
												
											}
										}else{
											
										}
									}
									
									//Saving Complete Blood Picture
									String cbp=ele.getElementsByTagName("vsg-5").item(0).getTextContent();
									if(cbp!=null && cbp.equalsIgnoreCase("True")){
										MasterMaterialServiceHeaderTbl matSer=new MasterMaterialServiceHeaderTbl();
										matSer=(MasterMaterialServiceHeaderTbl)session.createQuery("from MasterMaterialServiceHeaderTbl where materialServiceDesc='Complete Blood Picture'").uniqueResult();
										if(matSer!=null){
											ConditionRecordsServiceTbl conSer=(ConditionRecordsServiceTbl)session.createQuery(" from ConditionRecordsServiceTbl where masterMaterialServiceHeaderTbl.materialServiceId="+matSer.getMaterialServiceId()+" and masterPayerPlanTbl.payerPlanId=1001").uniqueResult();
											if(conSer!=null){
												EpisodeServiceRenderedTbl service=new EpisodeServiceRenderedTbl();
												service.setMasterMaterialServiceHeaderTbl(matSer);
												service.setMasterServiceMaterialGroupTbl(matSer.getMasterServiceMaterialGroupTbl());
												service.setMasterDepartmentTbl(matSer.getMasterDepartmentTbl());
												service.setMasterPayerPlanTbl(conSer.getMasterPayerPlanTbl());
												service.setMinAmount(conSer.getMinAmount());
												service.setServicePrice(conSer.getPrice());
												service.setQuantity(1);
												service.setServiceAvail((byte)0);
												service.setDeleteFlag((byte)1);
												service.setPaymentFlag((byte)0);
												service.setConfirmedQty(0);
												service.setBomId(0);
												service.setDiscountFlag((byte)0);
												service.setPriority((byte)0);
												service.setPatientDetailsTbl(pat);
												service.setEpisodeDetailsTbl(ep);
												service.setProcessId(crId);
												service.setCaptureFrom("ClinicalRecord");
												service.setGeneratedTime(new Date());
												service.setPageId(pageId);
												service.setGeneratedDate(new Date());
												EpisodeServiceRenderedTbl preService=(EpisodeServiceRenderedTbl)session.createQuery("from EpisodeServiceRenderedTbl where pageId='"+pageId+"' and masterMaterialServiceHeaderTbl.materialServiceId='"+matSer.getMaterialServiceId()+"'").uniqueResult();
												if(preService!=null){
													service.setServiceRenderedId(preService.getServiceRenderedId());
												}
												session.merge(service);
											}else{
												
											}
										}else{
											
										}
									}
									
									//Saving Widal Test
									String widalTest=ele.getElementsByTagName("n1051").item(0).getTextContent();
									if(widalTest!=null && widalTest.equalsIgnoreCase("True")){
										MasterMaterialServiceHeaderTbl matSer=new MasterMaterialServiceHeaderTbl();
										matSer=(MasterMaterialServiceHeaderTbl)session.createQuery("from MasterMaterialServiceHeaderTbl where materialServiceDesc='Widal Test'").uniqueResult();
										if(matSer!=null){
											ConditionRecordsServiceTbl conSer=(ConditionRecordsServiceTbl)session.createQuery(" from ConditionRecordsServiceTbl where masterMaterialServiceHeaderTbl.materialServiceId="+matSer.getMaterialServiceId()+" and masterPayerPlanTbl.payerPlanId=1001").uniqueResult();
											if(conSer!=null){
												EpisodeServiceRenderedTbl service=new EpisodeServiceRenderedTbl();
												service.setMasterMaterialServiceHeaderTbl(matSer);
												service.setMasterServiceMaterialGroupTbl(matSer.getMasterServiceMaterialGroupTbl());
												service.setMasterDepartmentTbl(matSer.getMasterDepartmentTbl());
												service.setMasterPayerPlanTbl(conSer.getMasterPayerPlanTbl());
												service.setMinAmount(conSer.getMinAmount());
												service.setServicePrice(conSer.getPrice());
												service.setQuantity(1);
												service.setServiceAvail((byte)0);
												service.setDeleteFlag((byte)1);
												service.setPaymentFlag((byte)0);
												service.setConfirmedQty(0);
												service.setBomId(0);
												service.setDiscountFlag((byte)0);
												service.setPriority((byte)0);
												service.setPatientDetailsTbl(pat);
												service.setEpisodeDetailsTbl(ep);
												service.setProcessId(crId);
												service.setCaptureFrom("ClinicalRecord");
												service.setGeneratedTime(new Date());
												service.setPageId(pageId);
												service.setGeneratedDate(new Date());
												EpisodeServiceRenderedTbl preService=(EpisodeServiceRenderedTbl)session.createQuery("from EpisodeServiceRenderedTbl where pageId='"+pageId+"' and masterMaterialServiceHeaderTbl.materialServiceId='"+matSer.getMaterialServiceId()+"'").uniqueResult();
												if(preService!=null){
													service.setServiceRenderedId(preService.getServiceRenderedId());
												}
												session.merge(service);
											}else{
												
											}
										}else{
											
										}
									}
									
									//Saving Urine CUE
									String cue=ele.getElementsByTagName("vsg-4").item(0).getTextContent();
									if(cue!=null && cue.equalsIgnoreCase("True")){
										MasterMaterialServiceHeaderTbl matSer=new MasterMaterialServiceHeaderTbl();
										matSer=(MasterMaterialServiceHeaderTbl)session.createQuery("from MasterMaterialServiceHeaderTbl where materialServiceDesc='Urine CUE'").uniqueResult();
										if(matSer!=null){
											ConditionRecordsServiceTbl conSer=(ConditionRecordsServiceTbl)session.createQuery(" from ConditionRecordsServiceTbl where masterMaterialServiceHeaderTbl.materialServiceId="+matSer.getMaterialServiceId()+" and masterPayerPlanTbl.payerPlanId=1001").uniqueResult();
											if(conSer!=null){
												EpisodeServiceRenderedTbl service=new EpisodeServiceRenderedTbl();
												service.setMasterMaterialServiceHeaderTbl(matSer);
												service.setMasterServiceMaterialGroupTbl(matSer.getMasterServiceMaterialGroupTbl());
												service.setMasterDepartmentTbl(matSer.getMasterDepartmentTbl());
												service.setMasterPayerPlanTbl(conSer.getMasterPayerPlanTbl());
												service.setMinAmount(conSer.getMinAmount());
												service.setServicePrice(conSer.getPrice());
												service.setQuantity(1);
												service.setServiceAvail((byte)0);
												service.setDeleteFlag((byte)1);
												service.setPaymentFlag((byte)0);
												service.setConfirmedQty(0);
												service.setBomId(0);
												service.setDiscountFlag((byte)0);
												service.setPriority((byte)0);
												service.setPatientDetailsTbl(pat);
												service.setEpisodeDetailsTbl(ep);
												service.setProcessId(crId);
												service.setCaptureFrom("ClinicalRecord");
												service.setGeneratedTime(new Date());
												service.setPageId(pageId);
												service.setGeneratedDate(new Date());
												EpisodeServiceRenderedTbl preService=(EpisodeServiceRenderedTbl)session.createQuery("from EpisodeServiceRenderedTbl where pageId='"+pageId+"' and masterMaterialServiceHeaderTbl.materialServiceId='"+matSer.getMaterialServiceId()+"'").uniqueResult();
												if(preService!=null){
													service.setServiceRenderedId(preService.getServiceRenderedId());
												}
												session.merge(service);
											}else{
												
											}
										}else{
											
										}
									}
									
									//Saving Urine IGM
									String igm=ele.getElementsByTagName("vsg-7").item(0).getTextContent();
									if(igm!=null && igm.equalsIgnoreCase("True")){
										MasterMaterialServiceHeaderTbl matSer=new MasterMaterialServiceHeaderTbl();
										matSer=(MasterMaterialServiceHeaderTbl)session.createQuery("from MasterMaterialServiceHeaderTbl where materialServiceDesc='IGM'").uniqueResult();
										if(matSer!=null){
											ConditionRecordsServiceTbl conSer=(ConditionRecordsServiceTbl)session.createQuery(" from ConditionRecordsServiceTbl where masterMaterialServiceHeaderTbl.materialServiceId="+matSer.getMaterialServiceId()+" and masterPayerPlanTbl.payerPlanId=1001").uniqueResult();
											if(conSer!=null){
												EpisodeServiceRenderedTbl service=new EpisodeServiceRenderedTbl();
												service.setMasterMaterialServiceHeaderTbl(matSer);
												service.setMasterServiceMaterialGroupTbl(matSer.getMasterServiceMaterialGroupTbl());
												service.setMasterDepartmentTbl(matSer.getMasterDepartmentTbl());
												service.setMasterPayerPlanTbl(conSer.getMasterPayerPlanTbl());
												service.setMinAmount(conSer.getMinAmount());
												service.setServicePrice(conSer.getPrice());
												service.setQuantity(1);
												service.setServiceAvail((byte)0);
												service.setDeleteFlag((byte)1);
												service.setPaymentFlag((byte)0);
												service.setConfirmedQty(0);
												service.setBomId(0);
												service.setDiscountFlag((byte)0);
												service.setPriority((byte)0);
												service.setPatientDetailsTbl(pat);
												service.setEpisodeDetailsTbl(ep);
												service.setProcessId(crId);
												service.setCaptureFrom("ClinicalRecord");
												service.setGeneratedTime(new Date());
												service.setPageId(pageId);
												service.setGeneratedDate(new Date());
												EpisodeServiceRenderedTbl preService=(EpisodeServiceRenderedTbl)session.createQuery("from EpisodeServiceRenderedTbl where pageId='"+pageId+"' and masterMaterialServiceHeaderTbl.materialServiceId='"+matSer.getMaterialServiceId()+"'").uniqueResult();
												if(preService!=null){
													service.setServiceRenderedId(preService.getServiceRenderedId());
												}
												session.merge(service);
											}else{
												
											}
										}else{
											
										}
									}
									
									//Saving Urine RBS
									String rbs=ele.getElementsByTagName("n1001").item(0).getTextContent();
									if(rbs!=null && rbs.equalsIgnoreCase("True")){
										MasterMaterialServiceHeaderTbl matSer=new MasterMaterialServiceHeaderTbl();
										matSer=(MasterMaterialServiceHeaderTbl)session.createQuery("from MasterMaterialServiceHeaderTbl where materialServiceDesc='RBS'").uniqueResult();
										if(matSer!=null){
											ConditionRecordsServiceTbl conSer=(ConditionRecordsServiceTbl)session.createQuery(" from ConditionRecordsServiceTbl where masterMaterialServiceHeaderTbl.materialServiceId="+matSer.getMaterialServiceId()+" and masterPayerPlanTbl.payerPlanId=1001").uniqueResult();
											if(conSer!=null){
												EpisodeServiceRenderedTbl service=new EpisodeServiceRenderedTbl();
												service.setMasterMaterialServiceHeaderTbl(matSer);
												service.setMasterServiceMaterialGroupTbl(matSer.getMasterServiceMaterialGroupTbl());
												service.setMasterDepartmentTbl(matSer.getMasterDepartmentTbl());
												service.setMasterPayerPlanTbl(conSer.getMasterPayerPlanTbl());
												service.setMinAmount(conSer.getMinAmount());
												service.setServicePrice(conSer.getPrice());
												service.setQuantity(1);
												service.setServiceAvail((byte)0);
												service.setDeleteFlag((byte)1);
												service.setPaymentFlag((byte)0);
												service.setConfirmedQty(0);
												service.setBomId(0);
												service.setDiscountFlag((byte)0);
												service.setPriority((byte)0);
												service.setPatientDetailsTbl(pat);
												service.setEpisodeDetailsTbl(ep);
												service.setProcessId(crId);
												service.setCaptureFrom("ClinicalRecord");
												service.setGeneratedTime(new Date());
												service.setPageId(pageId);
												service.setGeneratedDate(new Date());
												EpisodeServiceRenderedTbl preService=(EpisodeServiceRenderedTbl)session.createQuery("from EpisodeServiceRenderedTbl where pageId='"+pageId+"' and masterMaterialServiceHeaderTbl.materialServiceId='"+matSer.getMaterialServiceId()+"'").uniqueResult();
												if(preService!=null){
													service.setServiceRenderedId(preService.getServiceRenderedId());
												}
												session.merge(service);
											}else{
												
											}
										}else{
											
										}
									}
									
									//Saving Urine Liver Function test
									String lTest=ele.getElementsByTagName("n1054").item(0).getTextContent();
									if(lTest!=null && lTest.equalsIgnoreCase("True")){
										MasterMaterialServiceHeaderTbl matSer=new MasterMaterialServiceHeaderTbl();
										matSer=(MasterMaterialServiceHeaderTbl)session.createQuery("from MasterMaterialServiceHeaderTbl where materialServiceDesc='Liver Function Test'").uniqueResult();
										if(matSer!=null){
											ConditionRecordsServiceTbl conSer=(ConditionRecordsServiceTbl)session.createQuery(" from ConditionRecordsServiceTbl where masterMaterialServiceHeaderTbl.materialServiceId="+matSer.getMaterialServiceId()+" and masterPayerPlanTbl.payerPlanId=1001").uniqueResult();
											if(conSer!=null){
												EpisodeServiceRenderedTbl service=new EpisodeServiceRenderedTbl();
												service.setMasterMaterialServiceHeaderTbl(matSer);
												service.setMasterServiceMaterialGroupTbl(matSer.getMasterServiceMaterialGroupTbl());
												service.setMasterDepartmentTbl(matSer.getMasterDepartmentTbl());
												service.setMasterPayerPlanTbl(conSer.getMasterPayerPlanTbl());
												service.setMinAmount(conSer.getMinAmount());
												service.setServicePrice(conSer.getPrice());
												service.setQuantity(1);
												service.setServiceAvail((byte)0);
												service.setDeleteFlag((byte)1);
												service.setPaymentFlag((byte)0);
												service.setConfirmedQty(0);
												service.setBomId(0);
												service.setDiscountFlag((byte)0);
												service.setPriority((byte)0);
												service.setPatientDetailsTbl(pat);
												service.setEpisodeDetailsTbl(ep);
												service.setProcessId(crId);
												service.setCaptureFrom("ClinicalRecord");
												service.setGeneratedTime(new Date());
												service.setPageId(pageId);
												service.setGeneratedDate(new Date());
												EpisodeServiceRenderedTbl preService=(EpisodeServiceRenderedTbl)session.createQuery("from EpisodeServiceRenderedTbl where pageId='"+pageId+"' and masterMaterialServiceHeaderTbl.materialServiceId='"+matSer.getMaterialServiceId()+"'").uniqueResult();
												if(preService!=null){
													service.setServiceRenderedId(preService.getServiceRenderedId());
												}
												session.merge(service);
											}else{
												
											}
										}else{
											
										}
									}
									//End of Investigations
									
									//Start of Prescription.
									
									if(!ep.getEpisodeType().equalsIgnoreCase("OPD")){
										//Saving Oxloxacin
										String oxo=ele.getElementsByTagName("n1055").item(0).getTextContent();
										if(oxo!=null && oxo.equalsIgnoreCase("True")){
											MasterMaterialServiceHeaderTbl matSer=new MasterMaterialServiceHeaderTbl();
											matSer=(MasterMaterialServiceHeaderTbl)session.createQuery("from MasterMaterialServiceHeaderTbl where materialServiceDesc='Oxloxacin'").uniqueResult();
											if(matSer!=null){
												EpisodeServiceRenderedTbl drug=new EpisodeServiceRenderedTbl();
												drug.setMasterMaterialServiceHeaderTbl(matSer);
												ConditionRecordsServiceTbl conSer=(ConditionRecordsServiceTbl)session.createQuery(" from ConditionRecordsServiceTbl where masterMaterialServiceHeaderTbl.materialServiceId="+matSer.getMaterialServiceId()+" and masterPayerPlanTbl.payerPlanId=1001").uniqueResult();
												if(conSer!=null){
													drug.setMasterServiceMaterialGroupTbl(matSer.getMasterServiceMaterialGroupTbl());
													drug.setMasterDepartmentTbl(matSer.getMasterDepartmentTbl());
													drug.setMasterPayerPlanTbl(conSer.getMasterPayerPlanTbl());
													drug.setMinAmount(conSer.getMinAmount());
													drug.setServicePrice(conSer.getPrice());
													drug.setServiceAvail((byte)0);
													drug.setDeleteFlag((byte)1);
													drug.setPaymentFlag((byte)0);
													drug.setConfirmedQty(0);
													drug.setPatientDetailsTbl(pat);
													drug.setEpisodeDetailsTbl(ep);
													drug.setProcessId(crId);
													drug.setCaptureFrom("ClinicalRecord");
													drug.setPageId(pageId);
													drug.setGeneratedTime(new Date());
													drug.setGeneratedDate(new Date());
													drug.setBomId(0);
													drug.setDiscountFlag((byte)0);
													drug.setPriority((byte)0);
													drug.setDigServiceMaterialId(matSer.getMaterialServiceId());
													String qty=ele.getElementsByTagName("n1055_qty").item(0).getTextContent();
													if(qty!=null && !qty.equalsIgnoreCase("")){
														drug.setQuantity(Integer.parseInt(qty));
													}else{
														drug.setQuantity(0);
													}
													if(drug.getQuantity()!=0){
														int count=0;
														String mon=ele.getElementsByTagName("n1055_morning").item(0).getTextContent();
														String aft=ele.getElementsByTagName("n1055_afternoon").item(0).getTextContent();
														String nit=ele.getElementsByTagName("n1055_night").item(0).getTextContent();
														if(mon!=null && mon.equalsIgnoreCase("True")){
															count=count+1;
														}
														if(aft!=null && aft.equalsIgnoreCase("True")){
															count=count+1;
														}
														if(nit!=null && nit.equalsIgnoreCase("True")){
															count=count+1;
														}
														if(count!=0){
															if(count==1){
																drug.setDosage("OD");
															}else if(count==2){
																drug.setDosage("BD");
															}else if(count==3){
																drug.setDosage("TD");
															}
															double days=Math.ceil(drug.getQuantity()/count);
															if(days>30){
																drug.setDurationUom("Months");
															}else if(days>7){
																drug.setDurationUom("Weeks");
															}else{
																drug.setDurationUom("Days");
															}
														}else{
															drug.setDosage("");
															drug.setDurationUom("");
														}
													}else{
														drug.setDosage("");
														drug.setDurationUom("");
													}
													EpisodeServiceRenderedTbl preEpd=(EpisodeServiceRenderedTbl)session.createQuery("from EpisodeServiceRenderedTbl where pageId='"+pageId+"' and masterMaterialServiceHeaderTbl.materialServiceId='"+matSer.getMaterialServiceId()+"'").uniqueResult();
													if(preEpd!=null){
														drug.setServiceRenderedId(preEpd.getServiceRenderedId());
													}
													session.merge(drug);
												}else{
													
												}
											}else{
												
											}
										}
										
										//Saving Ceftriaxone
										String cef=ele.getElementsByTagName("n1056").item(0).getTextContent();
										if(cef!=null && cef.equalsIgnoreCase("True")){
											MasterMaterialServiceHeaderTbl matSer=new MasterMaterialServiceHeaderTbl();
											matSer=(MasterMaterialServiceHeaderTbl)session.createQuery("from MasterMaterialServiceHeaderTbl where materialServiceDesc='Ceftriaxone'").uniqueResult();
											if(matSer!=null){
												EpisodeServiceRenderedTbl drug=new EpisodeServiceRenderedTbl();
												drug.setMasterMaterialServiceHeaderTbl(matSer);
												ConditionRecordsServiceTbl conSer=(ConditionRecordsServiceTbl)session.createQuery(" from ConditionRecordsServiceTbl where masterMaterialServiceHeaderTbl.materialServiceId="+matSer.getMaterialServiceId()+" and masterPayerPlanTbl.payerPlanId=1001").uniqueResult();
												if(conSer!=null){
													drug.setMasterServiceMaterialGroupTbl(matSer.getMasterServiceMaterialGroupTbl());
													drug.setMasterDepartmentTbl(matSer.getMasterDepartmentTbl());
													drug.setMasterPayerPlanTbl(conSer.getMasterPayerPlanTbl());
													drug.setMinAmount(conSer.getMinAmount());
													drug.setServicePrice(conSer.getPrice());
													drug.setServiceAvail((byte)0);
													drug.setDeleteFlag((byte)1);
													drug.setPaymentFlag((byte)0);
													drug.setConfirmedQty(0);
													drug.setPatientDetailsTbl(pat);
													drug.setEpisodeDetailsTbl(ep);
													drug.setProcessId(crId);
													drug.setCaptureFrom("ClinicalRecord");
													drug.setPageId(pageId);
													drug.setGeneratedTime(new Date());
													drug.setGeneratedDate(new Date());
													drug.setBomId(0);
													drug.setDiscountFlag((byte)0);
													drug.setPriority((byte)0);
													drug.setDigServiceMaterialId(matSer.getMaterialServiceId());
													String qty=ele.getElementsByTagName("n1056_qty").item(0).getTextContent();
													if(qty!=null && !qty.equalsIgnoreCase("")){
														drug.setQuantity(Integer.parseInt(qty));
													}else{
														drug.setQuantity(0);
													}
													if(drug.getQuantity()!=0){
														int count=0;
														String mon=ele.getElementsByTagName("n1056_morning").item(0).getTextContent();
														String aft=ele.getElementsByTagName("n1056_afternoon").item(0).getTextContent();
														String nit=ele.getElementsByTagName("n1056_night").item(0).getTextContent();
														if(mon!=null && mon.equalsIgnoreCase("True")){
															count=count+1;
														}
														if(aft!=null && aft.equalsIgnoreCase("True")){
															count=count+1;
														}
														if(nit!=null && nit.equalsIgnoreCase("True")){
															count=count+1;
														}
														if(count!=0){
															if(count==1){
																drug.setDosage("OD");
															}else if(count==2){
																drug.setDosage("BD");
															}else if(count==3){
																drug.setDosage("TD");
															}
															double days=Math.ceil(drug.getQuantity()/count);
															if(days>30){
																drug.setDurationUom("Months");
															}else if(days>7){
																drug.setDurationUom("Weeks");
															}else{
																drug.setDurationUom("Days");
															}
														}else{
															drug.setDosage("");
															drug.setDurationUom("");
														}
													}else{
														drug.setDosage("");
														drug.setDurationUom("");
													}
													EpisodeServiceRenderedTbl preEpd=(EpisodeServiceRenderedTbl)session.createQuery("from EpisodeServiceRenderedTbl where pageId='"+pageId+"' and masterMaterialServiceHeaderTbl.materialServiceId='"+matSer.getMaterialServiceId()+"'").uniqueResult();
													if(preEpd!=null){
														drug.setServiceRenderedId(preEpd.getServiceRenderedId());
													}
													session.merge(drug);
												}else{
													
												}
											}else{
												
											}
										}
										
										//Saving UDCA
										String udca=ele.getElementsByTagName("n1057").item(0).getTextContent();
										if(udca!=null && udca.equalsIgnoreCase("True")){
											MasterMaterialServiceHeaderTbl matSer=new MasterMaterialServiceHeaderTbl();
											matSer=(MasterMaterialServiceHeaderTbl)session.createQuery("from MasterMaterialServiceHeaderTbl where materialServiceDesc='UDCA'").uniqueResult();
											if(matSer!=null){
												EpisodeServiceRenderedTbl drug=new EpisodeServiceRenderedTbl();
												drug.setMasterMaterialServiceHeaderTbl(matSer);
												ConditionRecordsServiceTbl conSer=(ConditionRecordsServiceTbl)session.createQuery(" from ConditionRecordsServiceTbl where masterMaterialServiceHeaderTbl.materialServiceId="+matSer.getMaterialServiceId()+" and masterPayerPlanTbl.payerPlanId=1001").uniqueResult();
												if(conSer!=null){
													drug.setMasterServiceMaterialGroupTbl(matSer.getMasterServiceMaterialGroupTbl());
													drug.setMasterDepartmentTbl(matSer.getMasterDepartmentTbl());
													drug.setMasterPayerPlanTbl(conSer.getMasterPayerPlanTbl());
													drug.setMinAmount(conSer.getMinAmount());
													drug.setServicePrice(conSer.getPrice());
													drug.setServiceAvail((byte)0);
													drug.setDeleteFlag((byte)1);
													drug.setPaymentFlag((byte)0);
													drug.setConfirmedQty(0);
													drug.setPatientDetailsTbl(pat);
													drug.setEpisodeDetailsTbl(ep);
													drug.setProcessId(crId);
													drug.setCaptureFrom("ClinicalRecord");
													drug.setPageId(pageId);
													drug.setGeneratedTime(new Date());
													drug.setGeneratedDate(new Date());
													drug.setBomId(0);
													drug.setDiscountFlag((byte)0);
													drug.setPriority((byte)0);
													drug.setDigServiceMaterialId(matSer.getMaterialServiceId());
													String qty=ele.getElementsByTagName("n1057_qty").item(0).getTextContent();
													if(qty!=null && !qty.equalsIgnoreCase("")){
														drug.setQuantity(Integer.parseInt(qty));
													}else{
														drug.setQuantity(0);
													}
													if(drug.getQuantity()!=0){
														int count=0;
														String mon=ele.getElementsByTagName("n1057_morning").item(0).getTextContent();
														String aft=ele.getElementsByTagName("n1057_afternoon").item(0).getTextContent();
														String nit=ele.getElementsByTagName("n1057_night").item(0).getTextContent();
														if(mon!=null && mon.equalsIgnoreCase("True")){
															count=count+1;
														}
														if(aft!=null && aft.equalsIgnoreCase("True")){
															count=count+1;
														}
														if(nit!=null && nit.equalsIgnoreCase("True")){
															count=count+1;
														}
														if(count!=0){
															if(count==1){
																drug.setDosage("OD");
															}else if(count==2){
																drug.setDosage("BD");
															}else if(count==3){
																drug.setDosage("TD");
															}
															double days=Math.ceil(drug.getQuantity()/count);
															if(days>30){
																drug.setDurationUom("Months");
															}else if(days>7){
																drug.setDurationUom("Weeks");
															}else{
																drug.setDurationUom("Days");
															}
														}else{
															drug.setDosage("");
															drug.setDurationUom("");
														}
													}else{
														drug.setDosage("");
														drug.setDurationUom("");
													}
													EpisodeServiceRenderedTbl preEpd=(EpisodeServiceRenderedTbl)session.createQuery("from EpisodeServiceRenderedTbl where pageId='"+pageId+"' and masterMaterialServiceHeaderTbl.materialServiceId='"+matSer.getMaterialServiceId()+"'").uniqueResult();
													if(preEpd!=null){
														drug.setServiceRenderedId(preEpd.getServiceRenderedId());
													}
													session.merge(drug);
												}else{
													
												}
											}else{
												
											}
										}
										
										//Saving Cefine
										String cefine=ele.getElementsByTagName("n1058").item(0).getTextContent();
										if(cefine!=null && cefine.equalsIgnoreCase("True")){
											MasterMaterialServiceHeaderTbl matSer=new MasterMaterialServiceHeaderTbl();
											matSer=(MasterMaterialServiceHeaderTbl)session.createQuery("from MasterMaterialServiceHeaderTbl where materialServiceDesc='Cefine'").uniqueResult();
											if(matSer!=null){
												EpisodeServiceRenderedTbl drug=new EpisodeServiceRenderedTbl();
												drug.setMasterMaterialServiceHeaderTbl(matSer);
												ConditionRecordsServiceTbl conSer=(ConditionRecordsServiceTbl)session.createQuery(" from ConditionRecordsServiceTbl where masterMaterialServiceHeaderTbl.materialServiceId="+matSer.getMaterialServiceId()+" and masterPayerPlanTbl.payerPlanId=1001").uniqueResult();
												if(conSer!=null){
													drug.setMasterServiceMaterialGroupTbl(matSer.getMasterServiceMaterialGroupTbl());
													drug.setMasterDepartmentTbl(matSer.getMasterDepartmentTbl());
													drug.setMasterPayerPlanTbl(conSer.getMasterPayerPlanTbl());
													drug.setMinAmount(conSer.getMinAmount());
													drug.setServicePrice(conSer.getPrice());
													drug.setServiceAvail((byte)0);
													drug.setDeleteFlag((byte)1);
													drug.setPaymentFlag((byte)0);
													drug.setConfirmedQty(0);
													drug.setPatientDetailsTbl(pat);
													drug.setEpisodeDetailsTbl(ep);
													drug.setProcessId(crId);
													drug.setCaptureFrom("ClinicalRecord");
													drug.setPageId(pageId);
													drug.setGeneratedTime(new Date());
													drug.setGeneratedDate(new Date());
													drug.setBomId(0);
													drug.setDiscountFlag((byte)0);
													drug.setPriority((byte)0);
													drug.setDigServiceMaterialId(matSer.getMaterialServiceId());
													String qty=ele.getElementsByTagName("n1058_qty").item(0).getTextContent();
													if(qty!=null && !qty.equalsIgnoreCase("")){
														drug.setQuantity(Integer.parseInt(qty));
													}else{
														drug.setQuantity(0);
													}
													if(drug.getQuantity()!=0){
														int count=0;
														String mon=ele.getElementsByTagName("n1058_morning").item(0).getTextContent();
														String aft=ele.getElementsByTagName("n1058_afternoon").item(0).getTextContent();
														String nit=ele.getElementsByTagName("n1058_night").item(0).getTextContent();
														if(mon!=null && mon.equalsIgnoreCase("True")){
															count=count+1;
														}
														if(aft!=null && aft.equalsIgnoreCase("True")){
															count=count+1;
														}
														if(nit!=null && nit.equalsIgnoreCase("True")){
															count=count+1;
														}
														if(count!=0){
															if(count==1){
																drug.setDosage("OD");
															}else if(count==2){
																drug.setDosage("BD");
															}else if(count==3){
																drug.setDosage("TD");
															}
															double days=Math.ceil(drug.getQuantity()/count);
															if(days>30){
																drug.setDurationUom("Months");
															}else if(days>7){
																drug.setDurationUom("Weeks");
															}else{
																drug.setDurationUom("Days");
															}
														}else{
															drug.setDosage("");
															drug.setDurationUom("");
														}
													}else{
														drug.setDosage("");
														drug.setDurationUom("");
													}
													EpisodeServiceRenderedTbl preEpd=(EpisodeServiceRenderedTbl)session.createQuery("from EpisodeServiceRenderedTbl where pageId='"+pageId+"' and masterMaterialServiceHeaderTbl.materialServiceId='"+matSer.getMaterialServiceId()+"'").uniqueResult();
													if(preEpd!=null){
														drug.setServiceRenderedId(preEpd.getServiceRenderedId());
													}
													session.merge(drug);
												}else{
													
												}
											}else{
												
											}
										}
										
										//Saving Acyclovir
										String acyclovir=ele.getElementsByTagName("n1060").item(0).getTextContent();
										if(acyclovir!=null && acyclovir.equalsIgnoreCase("True")){
											MasterMaterialServiceHeaderTbl matSer=new MasterMaterialServiceHeaderTbl();
											matSer=(MasterMaterialServiceHeaderTbl)session.createQuery("from MasterMaterialServiceHeaderTbl where materialServiceDesc='Acyclovir'").uniqueResult();
											if(matSer!=null){
												EpisodeServiceRenderedTbl drug=new EpisodeServiceRenderedTbl();
												drug.setMasterMaterialServiceHeaderTbl(matSer);
												ConditionRecordsServiceTbl conSer=(ConditionRecordsServiceTbl)session.createQuery(" from ConditionRecordsServiceTbl where masterMaterialServiceHeaderTbl.materialServiceId="+matSer.getMaterialServiceId()+" and masterPayerPlanTbl.payerPlanId=1001").uniqueResult();
												if(conSer!=null){
													drug.setMasterServiceMaterialGroupTbl(matSer.getMasterServiceMaterialGroupTbl());
													drug.setMasterDepartmentTbl(matSer.getMasterDepartmentTbl());
													drug.setMasterPayerPlanTbl(conSer.getMasterPayerPlanTbl());
													drug.setMinAmount(conSer.getMinAmount());
													drug.setServicePrice(conSer.getPrice());
													drug.setServiceAvail((byte)0);
													drug.setDeleteFlag((byte)1);
													drug.setPaymentFlag((byte)0);
													drug.setConfirmedQty(0);
													drug.setPatientDetailsTbl(pat);
													drug.setEpisodeDetailsTbl(ep);
													drug.setProcessId(crId);
													drug.setCaptureFrom("ClinicalRecord");
													drug.setPageId(pageId);
													drug.setGeneratedTime(new Date());
													drug.setGeneratedDate(new Date());
													drug.setBomId(0);
													drug.setDiscountFlag((byte)0);
													drug.setPriority((byte)0);
													drug.setDigServiceMaterialId(matSer.getMaterialServiceId());
													String qty=ele.getElementsByTagName("n1060_qty").item(0).getTextContent();
													if(qty!=null && !qty.equalsIgnoreCase("")){
														drug.setQuantity(Integer.parseInt(qty));
													}else{
														drug.setQuantity(0);
													}
													if(drug.getQuantity()!=0){
														int count=0;
														String mon=ele.getElementsByTagName("n1060_morning").item(0).getTextContent();
														String aft=ele.getElementsByTagName("n1060_afternoon").item(0).getTextContent();
														String nit=ele.getElementsByTagName("n1060_night").item(0).getTextContent();
														if(mon!=null && mon.equalsIgnoreCase("True")){
															count=count+1;
														}
														if(aft!=null && aft.equalsIgnoreCase("True")){
															count=count+1;
														}
														if(nit!=null && nit.equalsIgnoreCase("True")){
															count=count+1;
														}
														if(count!=0){
															if(count==1){
																drug.setDosage("OD");
															}else if(count==2){
																drug.setDosage("BD");
															}else if(count==3){
																drug.setDosage("TD");
															}
															double days=Math.ceil(drug.getQuantity()/count);
															if(days>30){
																drug.setDurationUom("Months");
															}else if(days>7){
																drug.setDurationUom("Weeks");
															}else{
																drug.setDurationUom("Days");
															}
														}else{
															drug.setDosage("");
															drug.setDurationUom("");
														}
													}else{
														drug.setDosage("");
														drug.setDurationUom("");
													}
													EpisodeServiceRenderedTbl preEpd=(EpisodeServiceRenderedTbl)session.createQuery("from EpisodeServiceRenderedTbl where pageId='"+pageId+"' and masterMaterialServiceHeaderTbl.materialServiceId='"+matSer.getMaterialServiceId()+"'").uniqueResult();
													if(preEpd!=null){
														drug.setServiceRenderedId(preEpd.getServiceRenderedId());
													}
													session.merge(drug);
												}else{
													
												}
											}else{
												
											}
										}
										
										//Saving Choloroquinine
										String choloroquinine=ele.getElementsByTagName("n1059").item(0).getTextContent();
										if(choloroquinine!=null && choloroquinine.equalsIgnoreCase("True")){
											MasterMaterialServiceHeaderTbl matSer=new MasterMaterialServiceHeaderTbl();
											matSer=(MasterMaterialServiceHeaderTbl)session.createQuery("from MasterMaterialServiceHeaderTbl where materialServiceDesc='Choloroquinine'").uniqueResult();
											if(matSer!=null){
												EpisodeServiceRenderedTbl drug=new EpisodeServiceRenderedTbl();
												drug.setMasterMaterialServiceHeaderTbl(matSer);
												ConditionRecordsServiceTbl conSer=(ConditionRecordsServiceTbl)session.createQuery(" from ConditionRecordsServiceTbl where masterMaterialServiceHeaderTbl.materialServiceId="+matSer.getMaterialServiceId()+" and masterPayerPlanTbl.payerPlanId=1001").uniqueResult();
												if(conSer!=null){
													drug.setMasterServiceMaterialGroupTbl(matSer.getMasterServiceMaterialGroupTbl());
													drug.setMasterDepartmentTbl(matSer.getMasterDepartmentTbl());
													drug.setMasterPayerPlanTbl(conSer.getMasterPayerPlanTbl());
													drug.setMinAmount(conSer.getMinAmount());
													drug.setServicePrice(conSer.getPrice());
													drug.setServiceAvail((byte)0);
													drug.setDeleteFlag((byte)1);
													drug.setPaymentFlag((byte)0);
													drug.setConfirmedQty(0);
													drug.setPatientDetailsTbl(pat);
													drug.setEpisodeDetailsTbl(ep);
													drug.setProcessId(crId);
													drug.setCaptureFrom("ClinicalRecord");
													drug.setPageId(pageId);
													drug.setGeneratedTime(new Date());
													drug.setGeneratedDate(new Date());
													drug.setBomId(0);
													drug.setDiscountFlag((byte)0);
													drug.setPriority((byte)0);
													drug.setDigServiceMaterialId(matSer.getMaterialServiceId());
													String qty=ele.getElementsByTagName("n1059_qty").item(0).getTextContent();
													if(qty!=null && !qty.equalsIgnoreCase("")){
														drug.setQuantity(Integer.parseInt(qty));
													}else{
														drug.setQuantity(0);
													}
													if(drug.getQuantity()!=0){
														int count=0;
														String mon=ele.getElementsByTagName("n1059_morning").item(0).getTextContent();
														String aft=ele.getElementsByTagName("n1059_afternoon").item(0).getTextContent();
														String nit=ele.getElementsByTagName("n1059_night").item(0).getTextContent();
														if(mon!=null && mon.equalsIgnoreCase("True")){
															count=count+1;
														}
														if(aft!=null && aft.equalsIgnoreCase("True")){
															count=count+1;
														}
														if(nit!=null && nit.equalsIgnoreCase("True")){
															count=count+1;
														}
														if(count!=0){
															if(count==1){
																drug.setDosage("OD");
															}else if(count==2){
																drug.setDosage("BD");
															}else if(count==3){
																drug.setDosage("TD");
															}
															double days=Math.ceil(drug.getQuantity()/count);
															if(days>30){
																drug.setDurationUom("Months");
															}else if(days>7){
																drug.setDurationUom("Weeks");
															}else{
																drug.setDurationUom("Days");
															}
														}else{
															drug.setDosage("");
															drug.setDurationUom("");
														}
													}else{
														drug.setDosage("");
														drug.setDurationUom("");
													}
													EpisodeServiceRenderedTbl preEpd=(EpisodeServiceRenderedTbl)session.createQuery("from EpisodeServiceRenderedTbl where pageId='"+pageId+"' and masterMaterialServiceHeaderTbl.materialServiceId='"+matSer.getMaterialServiceId()+"'").uniqueResult();
													if(preEpd!=null){
														drug.setServiceRenderedId(preEpd.getServiceRenderedId());
													}
													session.merge(drug);
												}else{
													
												}
											}else{
												
											}
										}
										
										//Saving Paracetamol
										String paracetamol=ele.getElementsByTagName("n1018").item(0).getTextContent();
										if(paracetamol!=null && paracetamol.equalsIgnoreCase("True")){
											MasterMaterialServiceHeaderTbl matSer=new MasterMaterialServiceHeaderTbl();
											matSer=(MasterMaterialServiceHeaderTbl)session.createQuery("from MasterMaterialServiceHeaderTbl where materialServiceDesc='Paracetamol'").uniqueResult();
											if(matSer!=null){
												EpisodeServiceRenderedTbl drug=new EpisodeServiceRenderedTbl();
												drug.setMasterMaterialServiceHeaderTbl(matSer);
												ConditionRecordsServiceTbl conSer=(ConditionRecordsServiceTbl)session.createQuery(" from ConditionRecordsServiceTbl where masterMaterialServiceHeaderTbl.materialServiceId="+matSer.getMaterialServiceId()+" and masterPayerPlanTbl.payerPlanId=1001").uniqueResult();
												if(conSer!=null){
													drug.setMasterServiceMaterialGroupTbl(matSer.getMasterServiceMaterialGroupTbl());
													drug.setMasterDepartmentTbl(matSer.getMasterDepartmentTbl());
													drug.setMasterPayerPlanTbl(conSer.getMasterPayerPlanTbl());
													drug.setMinAmount(conSer.getMinAmount());
													drug.setServicePrice(conSer.getPrice());
													drug.setServiceAvail((byte)0);
													drug.setDeleteFlag((byte)1);
													drug.setPaymentFlag((byte)0);
													drug.setConfirmedQty(0);
													drug.setPatientDetailsTbl(pat);
													drug.setEpisodeDetailsTbl(ep);
													drug.setProcessId(crId);
													drug.setCaptureFrom("ClinicalRecord");
													drug.setPageId(pageId);
													drug.setGeneratedTime(new Date());
													drug.setGeneratedDate(new Date());
													drug.setBomId(0);
													drug.setDiscountFlag((byte)0);
													drug.setPriority((byte)0);
													drug.setDigServiceMaterialId(matSer.getMaterialServiceId());
													String qty=ele.getElementsByTagName("n1018_qty").item(0).getTextContent();
													if(qty!=null && !qty.equalsIgnoreCase("")){
														drug.setQuantity(Integer.parseInt(qty));
													}else{
														drug.setQuantity(0);
													}
													if(drug.getQuantity()!=0){
														int count=0;
														String mon=ele.getElementsByTagName("n1018_morning").item(0).getTextContent();
														String aft=ele.getElementsByTagName("n1018_afternoon").item(0).getTextContent();
														String nit=ele.getElementsByTagName("n1018_night").item(0).getTextContent();
														if(mon!=null && mon.equalsIgnoreCase("True")){
															count=count+1;
														}
														if(aft!=null && aft.equalsIgnoreCase("True")){
															count=count+1;
														}
														if(nit!=null && nit.equalsIgnoreCase("True")){
															count=count+1;
														}
														if(count!=0){
															if(count==1){
																drug.setDosage("OD");
															}else if(count==2){
																drug.setDosage("BD");
															}else if(count==3){
																drug.setDosage("TD");
															}
															double days=Math.ceil(drug.getQuantity()/count);
															if(days>30){
																drug.setDurationUom("Months");
															}else if(days>7){
																drug.setDurationUom("Weeks");
															}else{
																drug.setDurationUom("Days");
															}
														}else{
															drug.setDosage("");
															drug.setDurationUom("");
														}
													}else{
														drug.setDosage("");
														drug.setDurationUom("");
													}
													EpisodeServiceRenderedTbl preEpd=(EpisodeServiceRenderedTbl)session.createQuery("from EpisodeServiceRenderedTbl where pageId='"+pageId+"' and masterMaterialServiceHeaderTbl.materialServiceId='"+matSer.getMaterialServiceId()+"'").uniqueResult();
													if(preEpd!=null){
														drug.setServiceRenderedId(preEpd.getServiceRenderedId());
													}
													session.merge(drug);
												}else{
													
												}
											}else{
												
											}
										}
										
										//Saving Aceclofenac
										String aceclofenac=ele.getElementsByTagName("n1061").item(0).getTextContent();
										if(aceclofenac!=null && aceclofenac.equalsIgnoreCase("True")){
											MasterMaterialServiceHeaderTbl matSer=new MasterMaterialServiceHeaderTbl();
											matSer=(MasterMaterialServiceHeaderTbl)session.createQuery("from MasterMaterialServiceHeaderTbl where materialServiceDesc='Aceclofenac'").uniqueResult();
											if(matSer!=null){
												EpisodeServiceRenderedTbl drug=new EpisodeServiceRenderedTbl();
												drug.setMasterMaterialServiceHeaderTbl(matSer);
												ConditionRecordsServiceTbl conSer=(ConditionRecordsServiceTbl)session.createQuery(" from ConditionRecordsServiceTbl where masterMaterialServiceHeaderTbl.materialServiceId="+matSer.getMaterialServiceId()+" and masterPayerPlanTbl.payerPlanId=1001").uniqueResult();
												if(conSer!=null){
													drug.setMasterServiceMaterialGroupTbl(matSer.getMasterServiceMaterialGroupTbl());
													drug.setMasterDepartmentTbl(matSer.getMasterDepartmentTbl());
													drug.setMasterPayerPlanTbl(conSer.getMasterPayerPlanTbl());
													drug.setMinAmount(conSer.getMinAmount());
													drug.setServicePrice(conSer.getPrice());
													drug.setServiceAvail((byte)0);
													drug.setDeleteFlag((byte)1);
													drug.setPaymentFlag((byte)0);
													drug.setConfirmedQty(0);
													drug.setPatientDetailsTbl(pat);
													drug.setEpisodeDetailsTbl(ep);
													drug.setProcessId(crId);
													drug.setCaptureFrom("ClinicalRecord");
													drug.setPageId(pageId);
													drug.setGeneratedTime(new Date());
													drug.setGeneratedDate(new Date());
													drug.setBomId(0);
													drug.setDiscountFlag((byte)0);
													drug.setPriority((byte)0);
													drug.setDigServiceMaterialId(matSer.getMaterialServiceId());
													String qty=ele.getElementsByTagName("n1061_qty").item(0).getTextContent();
													if(qty!=null && !qty.equalsIgnoreCase("")){
														drug.setQuantity(Integer.parseInt(qty));
													}else{
														drug.setQuantity(0);
													}
													if(drug.getQuantity()!=0){
														int count=0;
														String mon=ele.getElementsByTagName("n1061_morning").item(0).getTextContent();
														String aft=ele.getElementsByTagName("n1061_afternoon").item(0).getTextContent();
														String nit=ele.getElementsByTagName("n1061_night").item(0).getTextContent();
														if(mon!=null && mon.equalsIgnoreCase("True")){
															count=count+1;
														}
														if(aft!=null && aft.equalsIgnoreCase("True")){
															count=count+1;
														}
														if(nit!=null && nit.equalsIgnoreCase("True")){
															count=count+1;
														}
														if(count!=0){
															if(count==1){
																drug.setDosage("OD");
															}else if(count==2){
																drug.setDosage("BD");
															}else if(count==3){
																drug.setDosage("TD");
															}
															double days=Math.ceil(drug.getQuantity()/count);
															if(days>30){
																drug.setDurationUom("Months");
															}else if(days>7){
																drug.setDurationUom("Weeks");
															}else{
																drug.setDurationUom("Days");
															}
														}else{
															drug.setDosage("");
															drug.setDurationUom("");
														}
													}else{
														drug.setDosage("");
														drug.setDurationUom("");
													}
													EpisodeServiceRenderedTbl preEpd=(EpisodeServiceRenderedTbl)session.createQuery("from EpisodeServiceRenderedTbl where pageId='"+pageId+"' and masterMaterialServiceHeaderTbl.materialServiceId='"+matSer.getMaterialServiceId()+"'").uniqueResult();
													if(preEpd!=null){
														drug.setServiceRenderedId(preEpd.getServiceRenderedId());
													}
													session.merge(drug);
												}else{
													
												}
											}else{
												
											}
										}
										
										//Saving Alprazolam
										String alprazolam=ele.getElementsByTagName("n1062").item(0).getTextContent();
										if(alprazolam!=null && alprazolam.equalsIgnoreCase("True")){
											MasterMaterialServiceHeaderTbl matSer=new MasterMaterialServiceHeaderTbl();
											matSer=(MasterMaterialServiceHeaderTbl)session.createQuery("from MasterMaterialServiceHeaderTbl where materialServiceDesc='Alprazolam'").uniqueResult();
											if(matSer!=null){
												EpisodeServiceRenderedTbl drug=new EpisodeServiceRenderedTbl();
												drug.setMasterMaterialServiceHeaderTbl(matSer);
												ConditionRecordsServiceTbl conSer=(ConditionRecordsServiceTbl)session.createQuery(" from ConditionRecordsServiceTbl where masterMaterialServiceHeaderTbl.materialServiceId="+matSer.getMaterialServiceId()+" and masterPayerPlanTbl.payerPlanId=1001").uniqueResult();
												if(conSer!=null){
													drug.setMasterServiceMaterialGroupTbl(matSer.getMasterServiceMaterialGroupTbl());
													drug.setMasterDepartmentTbl(matSer.getMasterDepartmentTbl());
													drug.setMasterPayerPlanTbl(conSer.getMasterPayerPlanTbl());
													drug.setMinAmount(conSer.getMinAmount());
													drug.setServicePrice(conSer.getPrice());
													drug.setServiceAvail((byte)0);
													drug.setDeleteFlag((byte)1);
													drug.setPaymentFlag((byte)0);
													drug.setConfirmedQty(0);
													drug.setPatientDetailsTbl(pat);
													drug.setEpisodeDetailsTbl(ep);
													drug.setProcessId(crId);
													drug.setCaptureFrom("ClinicalRecord");
													drug.setPageId(pageId);
													drug.setGeneratedTime(new Date());
													drug.setGeneratedDate(new Date());
													drug.setBomId(0);
													drug.setDiscountFlag((byte)0);
													drug.setPriority((byte)0);
													drug.setDigServiceMaterialId(matSer.getMaterialServiceId());
													String qty=ele.getElementsByTagName("n1062_qty").item(0).getTextContent();
													if(qty!=null && !qty.equalsIgnoreCase("")){
														drug.setQuantity(Integer.parseInt(qty));
													}else{
														drug.setQuantity(0);
													}
													if(drug.getQuantity()!=0){
														int count=0;
														String mon=ele.getElementsByTagName("n1062_morning").item(0).getTextContent();
														String aft=ele.getElementsByTagName("n1062_afternoon").item(0).getTextContent();
														String nit=ele.getElementsByTagName("n1062_night").item(0).getTextContent();
														if(mon!=null && mon.equalsIgnoreCase("True")){
															count=count+1;
														}
														if(aft!=null && aft.equalsIgnoreCase("True")){
															count=count+1;
														}
														if(nit!=null && nit.equalsIgnoreCase("True")){
															count=count+1;
														}
														if(count!=0){
															if(count==1){
																drug.setDosage("OD");
															}else if(count==2){
																drug.setDosage("BD");
															}else if(count==3){
																drug.setDosage("TD");
															}
															double days=Math.ceil(drug.getQuantity()/count);
															if(days>30){
																drug.setDurationUom("Months");
															}else if(days>7){
																drug.setDurationUom("Weeks");
															}else{
																drug.setDurationUom("Days");
															}
														}else{
															drug.setDosage("");
															drug.setDurationUom("");
														}
													}else{
														drug.setDosage("");
														drug.setDurationUom("");
													}
													EpisodeServiceRenderedTbl preEpd=(EpisodeServiceRenderedTbl)session.createQuery("from EpisodeServiceRenderedTbl where pageId='"+pageId+"' and masterMaterialServiceHeaderTbl.materialServiceId='"+matSer.getMaterialServiceId()+"'").uniqueResult();
													if(preEpd!=null){
														drug.setServiceRenderedId(preEpd.getServiceRenderedId());
													}
													session.merge(drug);
												}else{
													
												}
											}else{
												
											}
										}
										
										//Saving Ibubrufin
										String ibubrufin=ele.getElementsByTagName("n1063").item(0).getTextContent();
										if(ibubrufin!=null && ibubrufin.equalsIgnoreCase("True")){
											MasterMaterialServiceHeaderTbl matSer=new MasterMaterialServiceHeaderTbl();
											matSer=(MasterMaterialServiceHeaderTbl)session.createQuery("from MasterMaterialServiceHeaderTbl where materialServiceDesc='Ibubrufin'").uniqueResult();
											if(matSer!=null){
												EpisodeServiceRenderedTbl drug=new EpisodeServiceRenderedTbl();
												drug.setMasterMaterialServiceHeaderTbl(matSer);
												ConditionRecordsServiceTbl conSer=(ConditionRecordsServiceTbl)session.createQuery(" from ConditionRecordsServiceTbl where masterMaterialServiceHeaderTbl.materialServiceId="+matSer.getMaterialServiceId()+" and masterPayerPlanTbl.payerPlanId=1001").uniqueResult();
												if(conSer!=null){
													drug.setMasterServiceMaterialGroupTbl(matSer.getMasterServiceMaterialGroupTbl());
													drug.setMasterDepartmentTbl(matSer.getMasterDepartmentTbl());
													drug.setMasterPayerPlanTbl(conSer.getMasterPayerPlanTbl());
													drug.setMinAmount(conSer.getMinAmount());
													drug.setServicePrice(conSer.getPrice());
													drug.setServiceAvail((byte)0);
													drug.setDeleteFlag((byte)1);
													drug.setPaymentFlag((byte)0);
													drug.setConfirmedQty(0);
													drug.setPatientDetailsTbl(pat);
													drug.setEpisodeDetailsTbl(ep);
													drug.setProcessId(crId);
													drug.setCaptureFrom("ClinicalRecord");
													drug.setPageId(pageId);
													drug.setGeneratedTime(new Date());
													drug.setGeneratedDate(new Date());
													drug.setBomId(0);
													drug.setDiscountFlag((byte)0);
													drug.setPriority((byte)0);
													drug.setDigServiceMaterialId(matSer.getMaterialServiceId());
													String qty=ele.getElementsByTagName("n1063_qty").item(0).getTextContent();
													if(qty!=null && !qty.equalsIgnoreCase("")){
														drug.setQuantity(Integer.parseInt(qty));
													}else{
														drug.setQuantity(0);
													}
													if(drug.getQuantity()!=0){
														int count=0;
														String mon=ele.getElementsByTagName("n1063_morning").item(0).getTextContent();
														String aft=ele.getElementsByTagName("n1063_afternoon").item(0).getTextContent();
														String nit=ele.getElementsByTagName("n1063_night").item(0).getTextContent();
														if(mon!=null && mon.equalsIgnoreCase("True")){
															count=count+1;
														}
														if(aft!=null && aft.equalsIgnoreCase("True")){
															count=count+1;
														}
														if(nit!=null && nit.equalsIgnoreCase("True")){
															count=count+1;
														}
														if(count!=0){
															if(count==1){
																drug.setDosage("OD");
															}else if(count==2){
																drug.setDosage("BD");
															}else if(count==3){
																drug.setDosage("TD");
															}
															double days=Math.ceil(drug.getQuantity()/count);
															if(days>30){
																drug.setDurationUom("Months");
															}else if(days>7){
																drug.setDurationUom("Weeks");
															}else{
																drug.setDurationUom("Days");
															}
														}else{
															drug.setDosage("");
															drug.setDurationUom("");
														}
													}else{
														drug.setDosage("");
														drug.setDurationUom("");
													}
													EpisodeServiceRenderedTbl preEpd=(EpisodeServiceRenderedTbl)session.createQuery("from EpisodeServiceRenderedTbl where pageId='"+pageId+"' and masterMaterialServiceHeaderTbl.materialServiceId='"+matSer.getMaterialServiceId()+"'").uniqueResult();
													if(preEpd!=null){
														drug.setServiceRenderedId(preEpd.getServiceRenderedId());
													}
													session.merge(drug);
												}else{
													
												}
											}else{
												
											}
										}
									}else{
										
										//Saving Oxloxacin
										String oxo=ele.getElementsByTagName("n1055").item(0).getTextContent();
										if(oxo!=null && oxo.equalsIgnoreCase("True")){
											MasterMaterialServiceHeaderTbl matSer=new MasterMaterialServiceHeaderTbl();
											matSer=(MasterMaterialServiceHeaderTbl)session.createQuery("from MasterMaterialServiceHeaderTbl where materialServiceDesc='Oxloxacin'").uniqueResult();
											if(matSer!=null){
												PatientPrescribeDrugsTbl drug=new PatientPrescribeDrugsTbl();
												drug.setPatientDetailsTbl(pat);
												drug.setEpisodeDetailsTbl(ep);
												drug.setProcessId(crId);
												drug.setCaptureFrom("ClinicalRecord");
												drug.setPageId(pageId);
												drug.setGeneratedDate(new Date());
												drug.setMasterMaterialServiceHeaderTbl(matSer);
												drug.setPaymentFlag((byte)0);
												drug.setDigServiceMaterialId(matSer.getMaterialServiceId());
												String qty=ele.getElementsByTagName("n1055_qty").item(0).getTextContent();
												if(qty!=null && !qty.equalsIgnoreCase("")){
													drug.setQuantity(Integer.parseInt(qty));
												}else{
													drug.setQuantity(0);
												}
												if(drug.getQuantity()!=0){
													int count=0;
													String mon=ele.getElementsByTagName("n1055_morning").item(0).getTextContent();
													String aft=ele.getElementsByTagName("n1055_afternoon").item(0).getTextContent();
													String nit=ele.getElementsByTagName("n1055_night").item(0).getTextContent();
													if(mon!=null && mon.equalsIgnoreCase("True")){
														count=count+1;
													}
													if(aft!=null && aft.equalsIgnoreCase("True")){
														count=count+1;
													}
													if(nit!=null && nit.equalsIgnoreCase("True")){
														count=count+1;
													}
													if(count!=0){
														if(count==1){
															drug.setDuration("OD");
														}else if(count==2){
															drug.setDuration("BD");
														}else if(count==3){
															drug.setDuration("TD");
														}
														double days=Math.ceil(drug.getQuantity()/count);
														if(days>30){
															drug.setDurationUom("Months");
														}else if(days>7){
															drug.setDurationUom("Weeks");
														}else{
															drug.setDurationUom("Days");
														}
													}else{
														drug.setDuration("");
														drug.setDurationUom("");
													}
												}else{
													drug.setDuration("");
													drug.setDurationUom("");
												}
												PatientPrescribeDrugsTbl preDrug=(PatientPrescribeDrugsTbl)session.createQuery("from PatientPrescribeDrugsTbl where pageId='"+pageId+"' and masterMaterialServiceHeaderTbl.materialServiceId="+matSer.getMaterialServiceId()+"").uniqueResult();
												if(preDrug!=null){
													drug.setId(preDrug.getId());
												}
												session.merge(drug);
											}else{
												
											}
										}
										
										//Saving Ceftriaxone
										String ceftriaxone=ele.getElementsByTagName("n1056").item(0).getTextContent();
										if(ceftriaxone!=null && ceftriaxone.equalsIgnoreCase("True")){
											MasterMaterialServiceHeaderTbl matSer=new MasterMaterialServiceHeaderTbl();
											matSer=(MasterMaterialServiceHeaderTbl)session.createQuery("from MasterMaterialServiceHeaderTbl where materialServiceDesc='Ceftriaxone'").uniqueResult();
											if(matSer!=null){
												PatientPrescribeDrugsTbl drug=new PatientPrescribeDrugsTbl();
												drug.setPatientDetailsTbl(pat);
												drug.setEpisodeDetailsTbl(ep);
												drug.setProcessId(crId);
												drug.setCaptureFrom("ClinicalRecord");
												drug.setPageId(pageId);
												drug.setGeneratedDate(new Date());
												drug.setMasterMaterialServiceHeaderTbl(matSer);
												drug.setPaymentFlag((byte)0);
												drug.setDigServiceMaterialId(matSer.getMaterialServiceId());
												String qty=ele.getElementsByTagName("n1056_qty").item(0).getTextContent();
												if(qty!=null && !qty.equalsIgnoreCase("")){
													drug.setQuantity(Integer.parseInt(qty));
												}else{
													drug.setQuantity(0);
												}
												if(drug.getQuantity()!=0){
													int count=0;
													String mon=ele.getElementsByTagName("n1056_morning").item(0).getTextContent();
													String aft=ele.getElementsByTagName("n1056_afternoon").item(0).getTextContent();
													String nit=ele.getElementsByTagName("n1056_night").item(0).getTextContent();
													if(mon!=null && mon.equalsIgnoreCase("True")){
														count=count+1;
													}
													if(aft!=null && aft.equalsIgnoreCase("True")){
														count=count+1;
													}
													if(nit!=null && nit.equalsIgnoreCase("True")){
														count=count+1;
													}
													if(count!=0){
														if(count==1){
															drug.setDuration("OD");
														}else if(count==2){
															drug.setDuration("BD");
														}else if(count==3){
															drug.setDuration("TD");
														}
														double days=Math.ceil(drug.getQuantity()/count);
														if(days>30){
															drug.setDurationUom("Months");
														}else if(days>7){
															drug.setDurationUom("Weeks");
														}else{
															drug.setDurationUom("Days");
														}
													}else{
														drug.setDuration("");
														drug.setDurationUom("");
													}
												}else{
													drug.setDuration("");
													drug.setDurationUom("");
												}
												PatientPrescribeDrugsTbl preDrug=(PatientPrescribeDrugsTbl)session.createQuery("from PatientPrescribeDrugsTbl where pageId='"+pageId+"' and masterMaterialServiceHeaderTbl.materialServiceId="+matSer.getMaterialServiceId()+"").uniqueResult();
												if(preDrug!=null){
													drug.setId(preDrug.getId());
												}
												session.merge(drug);
											}else{
												
											}
										}
										
										//Saving UDCA
										String udca=ele.getElementsByTagName("n1057").item(0).getTextContent();
										if(udca!=null && udca.equalsIgnoreCase("True")){
											MasterMaterialServiceHeaderTbl matSer=new MasterMaterialServiceHeaderTbl();
											matSer=(MasterMaterialServiceHeaderTbl)session.createQuery("from MasterMaterialServiceHeaderTbl where materialServiceDesc='UDCA'").uniqueResult();
											if(matSer!=null){
												PatientPrescribeDrugsTbl drug=new PatientPrescribeDrugsTbl();
												drug.setPatientDetailsTbl(pat);
												drug.setEpisodeDetailsTbl(ep);
												drug.setProcessId(crId);
												drug.setCaptureFrom("ClinicalRecord");
												drug.setPageId(pageId);
												drug.setGeneratedDate(new Date());
												drug.setMasterMaterialServiceHeaderTbl(matSer);
												drug.setPaymentFlag((byte)0);
												drug.setDigServiceMaterialId(matSer.getMaterialServiceId());
												String qty=ele.getElementsByTagName("n1057_qty").item(0).getTextContent();
												if(qty!=null && !qty.equalsIgnoreCase("")){
													drug.setQuantity(Integer.parseInt(qty));
												}else{
													drug.setQuantity(0);
												}
												if(drug.getQuantity()!=0){
													int count=0;
													String mon=ele.getElementsByTagName("n1057_morning").item(0).getTextContent();
													String aft=ele.getElementsByTagName("n1057_afternoon").item(0).getTextContent();
													String nit=ele.getElementsByTagName("n1057_night").item(0).getTextContent();
													if(mon!=null && mon.equalsIgnoreCase("True")){
														count=count+1;
													}
													if(aft!=null && aft.equalsIgnoreCase("True")){
														count=count+1;
													}
													if(nit!=null && nit.equalsIgnoreCase("True")){
														count=count+1;
													}
													if(count!=0){
														if(count==1){
															drug.setDuration("OD");
														}else if(count==2){
															drug.setDuration("BD");
														}else if(count==3){
															drug.setDuration("TD");
														}
														double days=Math.ceil(drug.getQuantity()/count);
														if(days>30){
															drug.setDurationUom("Months");
														}else if(days>7){
															drug.setDurationUom("Weeks");
														}else{
															drug.setDurationUom("Days");
														}
													}else{
														drug.setDuration("");
														drug.setDurationUom("");
													}
												}else{
													drug.setDuration("");
													drug.setDurationUom("");
												}
												PatientPrescribeDrugsTbl preDrug=(PatientPrescribeDrugsTbl)session.createQuery("from PatientPrescribeDrugsTbl where pageId='"+pageId+"' and masterMaterialServiceHeaderTbl.materialServiceId="+matSer.getMaterialServiceId()+"").uniqueResult();
												if(preDrug!=null){
													drug.setId(preDrug.getId());
												}
												session.merge(drug);
											}else{
												
											}
										}
										
										//Saving cefine
										String cefine=ele.getElementsByTagName("n1058").item(0).getTextContent();
										if(cefine!=null && cefine.equalsIgnoreCase("True")){
											MasterMaterialServiceHeaderTbl matSer=new MasterMaterialServiceHeaderTbl();
											matSer=(MasterMaterialServiceHeaderTbl)session.createQuery("from MasterMaterialServiceHeaderTbl where materialServiceDesc='Cefine'").uniqueResult();
											if(matSer!=null){
												PatientPrescribeDrugsTbl drug=new PatientPrescribeDrugsTbl();
												drug.setPatientDetailsTbl(pat);
												drug.setEpisodeDetailsTbl(ep);
												drug.setProcessId(crId);
												drug.setCaptureFrom("ClinicalRecord");
												drug.setPageId(pageId);
												drug.setGeneratedDate(new Date());
												drug.setMasterMaterialServiceHeaderTbl(matSer);
												drug.setPaymentFlag((byte)0);
												drug.setDigServiceMaterialId(matSer.getMaterialServiceId());
												String qty=ele.getElementsByTagName("n1058_qty").item(0).getTextContent();
												if(qty!=null && !qty.equalsIgnoreCase("")){
													drug.setQuantity(Integer.parseInt(qty));
												}else{
													drug.setQuantity(0);
												}
												if(drug.getQuantity()!=0){
													int count=0;
													String mon=ele.getElementsByTagName("n1058_morning").item(0).getTextContent();
													String aft=ele.getElementsByTagName("n1058_afternoon").item(0).getTextContent();
													String nit=ele.getElementsByTagName("n1058_night").item(0).getTextContent();
													if(mon!=null && mon.equalsIgnoreCase("True")){
														count=count+1;
													}
													if(aft!=null && aft.equalsIgnoreCase("True")){
														count=count+1;
													}
													if(nit!=null && nit.equalsIgnoreCase("True")){
														count=count+1;
													}
													if(count!=0){
														if(count==1){
															drug.setDuration("OD");
														}else if(count==2){
															drug.setDuration("BD");
														}else if(count==3){
															drug.setDuration("TD");
														}
														double days=Math.ceil(drug.getQuantity()/count);
														if(days>30){
															drug.setDurationUom("Months");
														}else if(days>7){
															drug.setDurationUom("Weeks");
														}else{
															drug.setDurationUom("Days");
														}
													}else{
														drug.setDuration("");
														drug.setDurationUom("");
													}
												}else{
													drug.setDuration("");
													drug.setDurationUom("");
												}
												PatientPrescribeDrugsTbl preDrug=(PatientPrescribeDrugsTbl)session.createQuery("from PatientPrescribeDrugsTbl where pageId='"+pageId+"' and masterMaterialServiceHeaderTbl.materialServiceId="+matSer.getMaterialServiceId()+"").uniqueResult();
												if(preDrug!=null){
													drug.setId(preDrug.getId());
												}
												session.merge(drug);
											}else{
												
											}
										}
										
										//Saving Acyclovir
										String acyclovir=ele.getElementsByTagName("n1060").item(0).getTextContent();
										if(acyclovir!=null && acyclovir.equalsIgnoreCase("True")){
											MasterMaterialServiceHeaderTbl matSer=new MasterMaterialServiceHeaderTbl();
											matSer=(MasterMaterialServiceHeaderTbl)session.createQuery("from MasterMaterialServiceHeaderTbl where materialServiceDesc='Acyclovir'").uniqueResult();
											if(matSer!=null){
												PatientPrescribeDrugsTbl drug=new PatientPrescribeDrugsTbl();
												drug.setPatientDetailsTbl(pat);
												drug.setEpisodeDetailsTbl(ep);
												drug.setProcessId(crId);
												drug.setCaptureFrom("ClinicalRecord");
												drug.setPageId(pageId);
												drug.setGeneratedDate(new Date());
												drug.setMasterMaterialServiceHeaderTbl(matSer);
												drug.setPaymentFlag((byte)0);
												drug.setDigServiceMaterialId(matSer.getMaterialServiceId());
												String qty=ele.getElementsByTagName("n1060_qty").item(0).getTextContent();
												if(qty!=null && !qty.equalsIgnoreCase("")){
													drug.setQuantity(Integer.parseInt(qty));
												}else{
													drug.setQuantity(0);
												}
												if(drug.getQuantity()!=0){
													int count=0;
													String mon=ele.getElementsByTagName("n1060_morning").item(0).getTextContent();
													String aft=ele.getElementsByTagName("n1060_afternoon").item(0).getTextContent();
													String nit=ele.getElementsByTagName("n1060_night").item(0).getTextContent();
													if(mon!=null && mon.equalsIgnoreCase("True")){
														count=count+1;
													}
													if(aft!=null && aft.equalsIgnoreCase("True")){
														count=count+1;
													}
													if(nit!=null && nit.equalsIgnoreCase("True")){
														count=count+1;
													}
													if(count!=0){
														if(count==1){
															drug.setDuration("OD");
														}else if(count==2){
															drug.setDuration("BD");
														}else if(count==3){
															drug.setDuration("TD");
														}
														double days=Math.ceil(drug.getQuantity()/count);
														if(days>30){
															drug.setDurationUom("Months");
														}else if(days>7){
															drug.setDurationUom("Weeks");
														}else{
															drug.setDurationUom("Days");
														}
													}else{
														drug.setDuration("");
														drug.setDurationUom("");
													}
												}else{
													drug.setDuration("");
													drug.setDurationUom("");
												}
												PatientPrescribeDrugsTbl preDrug=(PatientPrescribeDrugsTbl)session.createQuery("from PatientPrescribeDrugsTbl where pageId='"+pageId+"' and masterMaterialServiceHeaderTbl.materialServiceId="+matSer.getMaterialServiceId()+"").uniqueResult();
												if(preDrug!=null){
													drug.setId(preDrug.getId());
												}
												session.merge(drug);
											}else{
												
											}
										}
										
										//Saving Choloroquinine
										String choloroquinine=ele.getElementsByTagName("n1059").item(0).getTextContent();
										if(choloroquinine!=null && choloroquinine.equalsIgnoreCase("True")){
											MasterMaterialServiceHeaderTbl matSer=new MasterMaterialServiceHeaderTbl();
											matSer=(MasterMaterialServiceHeaderTbl)session.createQuery("from MasterMaterialServiceHeaderTbl where materialServiceDesc='Choloroquinine'").uniqueResult();
											if(matSer!=null){
												PatientPrescribeDrugsTbl drug=new PatientPrescribeDrugsTbl();
												drug.setPatientDetailsTbl(pat);
												drug.setEpisodeDetailsTbl(ep);
												drug.setProcessId(crId);
												drug.setCaptureFrom("ClinicalRecord");
												drug.setPageId(pageId);
												drug.setGeneratedDate(new Date());
												drug.setMasterMaterialServiceHeaderTbl(matSer);
												drug.setPaymentFlag((byte)0);
												drug.setDigServiceMaterialId(matSer.getMaterialServiceId());
												String qty=ele.getElementsByTagName("n1059_qty").item(0).getTextContent();
												if(qty!=null && !qty.equalsIgnoreCase("")){
													drug.setQuantity(Integer.parseInt(qty));
												}else{
													drug.setQuantity(0);
												}
												if(drug.getQuantity()!=0){
													int count=0;
													String mon=ele.getElementsByTagName("n1059_morning").item(0).getTextContent();
													String aft=ele.getElementsByTagName("n1059_afternoon").item(0).getTextContent();
													String nit=ele.getElementsByTagName("n1059_night").item(0).getTextContent();
													if(mon!=null && mon.equalsIgnoreCase("True")){
														count=count+1;
													}
													if(aft!=null && aft.equalsIgnoreCase("True")){
														count=count+1;
													}
													if(nit!=null && nit.equalsIgnoreCase("True")){
														count=count+1;
													}
													if(count!=0){
														if(count==1){
															drug.setDuration("OD");
														}else if(count==2){
															drug.setDuration("BD");
														}else if(count==3){
															drug.setDuration("TD");
														}
														double days=Math.ceil(drug.getQuantity()/count);
														if(days>30){
															drug.setDurationUom("Months");
														}else if(days>7){
															drug.setDurationUom("Weeks");
														}else{
															drug.setDurationUom("Days");
														}
													}else{
														drug.setDuration("");
														drug.setDurationUom("");
													}
												}else{
													drug.setDuration("");
													drug.setDurationUom("");
												}
												PatientPrescribeDrugsTbl preDrug=(PatientPrescribeDrugsTbl)session.createQuery("from PatientPrescribeDrugsTbl where pageId='"+pageId+"' and masterMaterialServiceHeaderTbl.materialServiceId="+matSer.getMaterialServiceId()+"").uniqueResult();
												if(preDrug!=null){
													drug.setId(preDrug.getId());
												}
												session.merge(drug);
											}else{
												
											}
										}
										
										//Saving Paracetamol
										String paracetamol=ele.getElementsByTagName("n1018").item(0).getTextContent();
										if(paracetamol!=null && paracetamol.equalsIgnoreCase("True")){
											MasterMaterialServiceHeaderTbl matSer=new MasterMaterialServiceHeaderTbl();
											matSer=(MasterMaterialServiceHeaderTbl)session.createQuery("from MasterMaterialServiceHeaderTbl where materialServiceDesc='Paracetamol'").uniqueResult();
											if(matSer!=null){
												PatientPrescribeDrugsTbl drug=new PatientPrescribeDrugsTbl();
												drug.setPatientDetailsTbl(pat);
												drug.setEpisodeDetailsTbl(ep);
												drug.setProcessId(crId);
												drug.setCaptureFrom("ClinicalRecord");
												drug.setPageId(pageId);
												drug.setGeneratedDate(new Date());
												drug.setMasterMaterialServiceHeaderTbl(matSer);
												drug.setPaymentFlag((byte)0);
												drug.setDigServiceMaterialId(matSer.getMaterialServiceId());
												String qty=ele.getElementsByTagName("n1018_qty").item(0).getTextContent();
												if(qty!=null && !qty.equalsIgnoreCase("")){
													drug.setQuantity(Integer.parseInt(qty));
												}else{
													drug.setQuantity(0);
												}
												if(drug.getQuantity()!=0){
													int count=0;
													String mon=ele.getElementsByTagName("n1018_morning").item(0).getTextContent();
													String aft=ele.getElementsByTagName("n1018_afternoon").item(0).getTextContent();
													String nit=ele.getElementsByTagName("n1018_night").item(0).getTextContent();
													if(mon!=null && mon.equalsIgnoreCase("True")){
														count=count+1;
													}
													if(aft!=null && aft.equalsIgnoreCase("True")){
														count=count+1;
													}
													if(nit!=null && nit.equalsIgnoreCase("True")){
														count=count+1;
													}
													if(count!=0){
														if(count==1){
															drug.setDuration("OD");
														}else if(count==2){
															drug.setDuration("BD");
														}else if(count==3){
															drug.setDuration("TD");
														}
														double days=Math.ceil(drug.getQuantity()/count);
														if(days>30){
															drug.setDurationUom("Months");
														}else if(days>7){
															drug.setDurationUom("Weeks");
														}else{
															drug.setDurationUom("Days");
														}
													}else{
														drug.setDuration("");
														drug.setDurationUom("");
													}
												}else{
													drug.setDuration("");
													drug.setDurationUom("");
												}
												PatientPrescribeDrugsTbl preDrug=(PatientPrescribeDrugsTbl)session.createQuery("from PatientPrescribeDrugsTbl where pageId='"+pageId+"' and masterMaterialServiceHeaderTbl.materialServiceId="+matSer.getMaterialServiceId()+"").uniqueResult();
												if(preDrug!=null){
													drug.setId(preDrug.getId());
												}
												session.merge(drug);
											}else{
												
											}
										}
										
										//Saving Aceclofenac
										String aceclofenac=ele.getElementsByTagName("n1061").item(0).getTextContent();
										if(aceclofenac!=null && aceclofenac.equalsIgnoreCase("True")){
											MasterMaterialServiceHeaderTbl matSer=new MasterMaterialServiceHeaderTbl();
											matSer=(MasterMaterialServiceHeaderTbl)session.createQuery("from MasterMaterialServiceHeaderTbl where materialServiceDesc='Aceclofenac'").uniqueResult();
											if(matSer!=null){
												PatientPrescribeDrugsTbl drug=new PatientPrescribeDrugsTbl();
												drug.setPatientDetailsTbl(pat);
												drug.setEpisodeDetailsTbl(ep);
												drug.setProcessId(crId);
												drug.setCaptureFrom("ClinicalRecord");
												drug.setPageId(pageId);
												drug.setGeneratedDate(new Date());
												drug.setMasterMaterialServiceHeaderTbl(matSer);
												drug.setPaymentFlag((byte)0);
												drug.setDigServiceMaterialId(matSer.getMaterialServiceId());
												String qty=ele.getElementsByTagName("n1061_qty").item(0).getTextContent();
												if(qty!=null && !qty.equalsIgnoreCase("")){
													drug.setQuantity(Integer.parseInt(qty));
												}else{
													drug.setQuantity(0);
												}
												if(drug.getQuantity()!=0){
													int count=0;
													String mon=ele.getElementsByTagName("n1061_morning").item(0).getTextContent();
													String aft=ele.getElementsByTagName("n1061_afternoon").item(0).getTextContent();
													String nit=ele.getElementsByTagName("n1061_night").item(0).getTextContent();
													if(mon!=null && mon.equalsIgnoreCase("True")){
														count=count+1;
													}
													if(aft!=null && aft.equalsIgnoreCase("True")){
														count=count+1;
													}
													if(nit!=null && nit.equalsIgnoreCase("True")){
														count=count+1;
													}
													if(count!=0){
														if(count==1){
															drug.setDuration("OD");
														}else if(count==2){
															drug.setDuration("BD");
														}else if(count==3){
															drug.setDuration("TD");
														}
														double days=Math.ceil(drug.getQuantity()/count);
														if(days>30){
															drug.setDurationUom("Months");
														}else if(days>7){
															drug.setDurationUom("Weeks");
														}else{
															drug.setDurationUom("Days");
														}
													}else{
														drug.setDuration("");
														drug.setDurationUom("");
													}
												}else{
													drug.setDuration("");
													drug.setDurationUom("");
												}
												PatientPrescribeDrugsTbl preDrug=(PatientPrescribeDrugsTbl)session.createQuery("from PatientPrescribeDrugsTbl where pageId='"+pageId+"' and masterMaterialServiceHeaderTbl.materialServiceId="+matSer.getMaterialServiceId()+"").uniqueResult();
												if(preDrug!=null){
													drug.setId(preDrug.getId());
												}
												session.merge(drug);
											}else{
												
											}
										}
										
										//Saving Alprazolam
										String alprazolam=ele.getElementsByTagName("n1062").item(0).getTextContent();
										if(alprazolam!=null && alprazolam.equalsIgnoreCase("True")){
											MasterMaterialServiceHeaderTbl matSer=new MasterMaterialServiceHeaderTbl();
											matSer=(MasterMaterialServiceHeaderTbl)session.createQuery("from MasterMaterialServiceHeaderTbl where materialServiceDesc='Alprazolam'").uniqueResult();
											if(matSer!=null){
												PatientPrescribeDrugsTbl drug=new PatientPrescribeDrugsTbl();
												drug.setPatientDetailsTbl(pat);
												drug.setEpisodeDetailsTbl(ep);
												drug.setProcessId(crId);
												drug.setCaptureFrom("ClinicalRecord");
												drug.setPageId(pageId);
												drug.setGeneratedDate(new Date());
												drug.setMasterMaterialServiceHeaderTbl(matSer);
												drug.setPaymentFlag((byte)0);
												drug.setDigServiceMaterialId(matSer.getMaterialServiceId());
												String qty=ele.getElementsByTagName("n1062_qty").item(0).getTextContent();
												if(qty!=null && !qty.equalsIgnoreCase("")){
													drug.setQuantity(Integer.parseInt(qty));
												}else{
													drug.setQuantity(0);
												}
												if(drug.getQuantity()!=0){
													int count=0;
													String mon=ele.getElementsByTagName("n1062_morning").item(0).getTextContent();
													String aft=ele.getElementsByTagName("n1062_afternoon").item(0).getTextContent();
													String nit=ele.getElementsByTagName("n1062_night").item(0).getTextContent();
													if(mon!=null && mon.equalsIgnoreCase("True")){
														count=count+1;
													}
													if(aft!=null && aft.equalsIgnoreCase("True")){
														count=count+1;
													}
													if(nit!=null && nit.equalsIgnoreCase("True")){
														count=count+1;
													}
													if(count!=0){
														if(count==1){
															drug.setDuration("OD");
														}else if(count==2){
															drug.setDuration("BD");
														}else if(count==3){
															drug.setDuration("TD");
														}
														double days=Math.ceil(drug.getQuantity()/count);
														if(days>30){
															drug.setDurationUom("Months");
														}else if(days>7){
															drug.setDurationUom("Weeks");
														}else{
															drug.setDurationUom("Days");
														}
													}else{
														drug.setDuration("");
														drug.setDurationUom("");
													}
												}else{
													drug.setDuration("");
													drug.setDurationUom("");
												}
												PatientPrescribeDrugsTbl preDrug=(PatientPrescribeDrugsTbl)session.createQuery("from PatientPrescribeDrugsTbl where pageId='"+pageId+"' and masterMaterialServiceHeaderTbl.materialServiceId="+matSer.getMaterialServiceId()+"").uniqueResult();
												if(preDrug!=null){
													drug.setId(preDrug.getId());
												}
												session.merge(drug);
											}else{
												
											}
										}
										
										//Saving Ibubrufin
										String ibubrufin=ele.getElementsByTagName("n1063").item(0).getTextContent();
										if(ibubrufin!=null && ibubrufin.equalsIgnoreCase("True")){
											MasterMaterialServiceHeaderTbl matSer=new MasterMaterialServiceHeaderTbl();
											matSer=(MasterMaterialServiceHeaderTbl)session.createQuery("from MasterMaterialServiceHeaderTbl where materialServiceDesc='Ibubrufin'").uniqueResult();
											if(matSer!=null){
												PatientPrescribeDrugsTbl drug=new PatientPrescribeDrugsTbl();
												drug.setPatientDetailsTbl(pat);
												drug.setEpisodeDetailsTbl(ep);
												drug.setProcessId(crId);
												drug.setCaptureFrom("ClinicalRecord");
												drug.setPageId(pageId);
												drug.setGeneratedDate(new Date());
												drug.setMasterMaterialServiceHeaderTbl(matSer);
												drug.setPaymentFlag((byte)0);
												drug.setDigServiceMaterialId(matSer.getMaterialServiceId());
												String qty=ele.getElementsByTagName("n1063_qty").item(0).getTextContent();
												if(qty!=null && !qty.equalsIgnoreCase("")){
													drug.setQuantity(Integer.parseInt(qty));
												}else{
													drug.setQuantity(0);
												}
												if(drug.getQuantity()!=0){
													int count=0;
													String mon=ele.getElementsByTagName("n1063_morning").item(0).getTextContent();
													String aft=ele.getElementsByTagName("n1063_afternoon").item(0).getTextContent();
													String nit=ele.getElementsByTagName("n1063_night").item(0).getTextContent();
													if(mon!=null && mon.equalsIgnoreCase("True")){
														count=count+1;
													}
													if(aft!=null && aft.equalsIgnoreCase("True")){
														count=count+1;
													}
													if(nit!=null && nit.equalsIgnoreCase("True")){
														count=count+1;
													}
													if(count!=0){
														if(count==1){
															drug.setDuration("OD");
														}else if(count==2){
															drug.setDuration("BD");
														}else if(count==3){
															drug.setDuration("TD");
														}
														double days=Math.ceil(drug.getQuantity()/count);
														if(days>30){
															drug.setDurationUom("Months");
														}else if(days>7){
															drug.setDurationUom("Weeks");
														}else{
															drug.setDurationUom("Days");
														}
													}else{
														drug.setDuration("");
														drug.setDurationUom("");
													}
												}else{
													drug.setDuration("");
													drug.setDurationUom("");
												}
												PatientPrescribeDrugsTbl preDrug=(PatientPrescribeDrugsTbl)session.createQuery("from PatientPrescribeDrugsTbl where pageId='"+pageId+"' and masterMaterialServiceHeaderTbl.materialServiceId="+matSer.getMaterialServiceId()+"").uniqueResult();
												if(preDrug!=null){
													drug.setId(preDrug.getId());
												}
												session.merge(drug);
											}else{
												
											}
										}
									}
									
									//Ending of Prescription
									
									
									
								}else{
									
								}
							}else{
								
							}
								
							parseFlag = true;
						}
					}
					session.beginTransaction().commit();
			 }catch(Exception e){
				 e.printStackTrace();
			 }
		}catch(Exception e){
			e.printStackTrace();
		}
		return parseFlag;
	}
	public static void markTransactionHandled(String formNumber){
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
		 		"<MarkTransactionAsHandled xmlns=\"http://ppod.fruits.dk/DocumentService\">"+
		 		"<Ticket>"+"0919f4e9-1062-4bae-8375-6b8367231a0a"+"</Ticket>"+
		 		"<TransactionID>"+formNumber+"</TransactionID>"+
		 		"</MarkTransactionAsHandled>"+
		 		"</soap:Body>"+
		 		"</soap:Envelope>";
			 
			 byte[] buffer = new byte[xmlInput.length()];
			 buffer = xmlInput.getBytes();
			 bout.write(buffer);
			 byte[] b = bout.toByteArray();
			 String SOAPAction = "http://ppod.fruits.dk/DocumentService/MarkTransactionAsHandled";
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
			 InputStreamReader isr = new InputStreamReader(httpConn.getInputStream());
			 BufferedReader in = new BufferedReader(isr);
			 //Write the SOAP message response to a String.
			 while ((responseString = in.readLine()) != null) {
				 outputString = outputString + responseString;
			 }
			 //DigitalFormSave getNewTransactions = new DigitalFormSave();
			 //String formattedSOAPResponse = getNewTransactions.formatXML(outputString);
			 
		}catch(Exception e){
			e.printStackTrace();
		}
	}
	
	public static void getNewTransactions(){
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
		 		"<GetNewTransactions xmlns=\"http://ppod.fruits.dk/DocumentService\">"+
		 		"<Ticket>"+"0919f4e9-1062-4bae-8375-6b8367231a0a"+"</Ticket>"+
		 		"</GetNewTransactions>"+
		 		"</soap:Body>"+
		 		"</soap:Envelope>";
			 
			byte[] buffer = new byte[xmlInput.length()];
			buffer = xmlInput.getBytes();
			bout.write(buffer);
			byte[] b = bout.toByteArray();
			String SOAPAction = "http://ppod.fruits.dk/DocumentService/GetNewTransactions";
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
			//Read the response.
			InputStreamReader isr = new InputStreamReader(httpConn.getInputStream());
			BufferedReader in = new BufferedReader(isr);
			//Write the SOAP message response to a String.
			while ((responseString = in.readLine()) != null) {
				outputString = outputString + responseString;
			}
			
			DigitalFormSave getNewTransactions = new DigitalFormSave();
			//Parse the String output to a org.w3c.dom.Document and be able to reach every node with the org.w3c.dom API.
			Document document = getNewTransactions.parseXmlFile(outputString);
			NodeList nodeLst = document.getElementsByTagName("int");
			for(int i=0;i<nodeLst.getLength();i++){
				String transactionResult =nodeLst.item(i).getTextContent();
				String formName=DigitalFormSave.getFormName(transactionResult);
				if(formName.equalsIgnoreCase("Patient Report Form")){
					//DigitalFormSave.getRenderedPDF(transactionResult);
					boolean flag=DigitalFormSave.savePatientReportXml(transactionResult);
					if(flag){
						DigitalFormSave.markTransactionHandled(transactionResult);
					}
				}else if(formName.equalsIgnoreCase("Screening Form")){
					//DigitalFormSave.getRenderedPDF(transactionResult);
					boolean flag=DigitalFormSave.savePatientScreeningXml(transactionResult);
					if(flag){
						DigitalFormSave.markTransactionHandled(transactionResult);
					}
				}else if(formName.equalsIgnoreCase("ClinicalRecordGeneral")){
					//DigitalFormSave.getRenderedPDF(transactionResult);
					boolean flag=DigitalFormSave.saveClinicalRecordGeneralXml(transactionResult);
					if(flag){
						DigitalFormSave.markTransactionHandled(transactionResult);
					}
				}
			}
		
		}catch(Exception e){
			e.printStackTrace();
		}
	}
	public static void getUpdatedTransactions(){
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
		 		"<GetUpdatedTransactions xmlns=\"http://ppod.fruits.dk/DocumentService\">"+
		 		"<Ticket>"+"0919f4e9-1062-4bae-8375-6b8367231a0a"+"</Ticket>"+
		 		"</GetUpdatedTransactions>"+
		 		"</soap:Body>"+
		 		"</soap:Envelope>";
			 
			byte[] buffer = new byte[xmlInput.length()];
			buffer = xmlInput.getBytes();
			bout.write(buffer);
			byte[] b = bout.toByteArray();
			String SOAPAction = "http://ppod.fruits.dk/DocumentService/GetUpdatedTransactions";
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
			//Read the response.
			InputStreamReader isr = new InputStreamReader(httpConn.getInputStream());
			BufferedReader in = new BufferedReader(isr);
			//Write the SOAP message response to a String.
			while ((responseString = in.readLine()) != null) {
				outputString = outputString + responseString;
			}
			
			DigitalFormSave getNewTransactions = new DigitalFormSave();
			//Parse the String output to a org.w3c.dom.Document and be able to reach every node with the org.w3c.dom API.
			Document document = getNewTransactions.parseXmlFile(outputString);
			NodeList nodeLst = document.getElementsByTagName("int");
			for(int i=0;i<nodeLst.getLength();i++){
				String transactionResult =nodeLst.item(i).getTextContent();
				String formName=DigitalFormSave.getFormName(transactionResult);
				if(formName.equalsIgnoreCase("Patient Report Form")){
					//DigitalFormSave.getRenderedPDF(transactionResult);
					boolean flag=DigitalFormSave.savePatientReportXml(transactionResult);
					if(flag){
						DigitalFormSave.markTransactionHandled(transactionResult);
					}
				}else if(formName.equalsIgnoreCase("Screening Form")){
					DigitalFormSave.getRenderedPDF(transactionResult);
					boolean flag=DigitalFormSave.savePatientScreeningXml(transactionResult);
					if(flag){
						DigitalFormSave.markTransactionHandled(transactionResult);
					}
				}else if(formName.equalsIgnoreCase("ClinicalRecordGeneral")){
					//DigitalFormSave.getRenderedPDF(transactionResult);
					boolean flag=DigitalFormSave.saveClinicalRecordGeneralXml(transactionResult);
					if(flag){
						DigitalFormSave.markTransactionHandled(transactionResult);
					}
				}
			}
		
		}catch(Exception e){
			e.printStackTrace();
		}
	}
	
	final static ScheduledExecutorService scheduler =   Executors.newScheduledThreadPool(1);
	static ScheduledFuture<?> beeperHandle = null;
	public static void getTransactions(){	
		
		Runnable beeper = new Runnable() {
			public void run() {
				getNewTransactions();
				getUpdatedTransactions();
			}
		};
		beeperHandle =	scheduler.scheduleAtFixedRate(beeper, 30, 30, TimeUnit.SECONDS);
	}
	public static void main(String[] args) throws Exception {
		
		getNewTransactions();
		getUpdatedTransactions();
	}
	public static void stopTransactions(){
		
		scheduler.schedule(new Runnable() { public void run() { beeperHandle.cancel(true); } }, 0,TimeUnit.SECONDS);
	}*/
}
