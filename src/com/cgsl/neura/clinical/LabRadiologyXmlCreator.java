package com.cgsl.neura.clinical;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.apache.commons.net.ftp.FTPClient;
import org.apache.log4j.Logger;
import org.hibernate.Session;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

import com.cgsl.neura.bean.AssignParametersTbl;
import com.cgsl.neura.bean.BookBedTbl;
import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.MasterTestPanelTbl;
import com.cgsl.neura.bean.MasterTestTbl;
import com.cgsl.neura.bean.MasterTestgroupTestTbl;
import com.cgsl.neura.bean.PackageGroupTestTbl;
import com.cgsl.neura.bean.PanelGroupTestVo;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.PatientDiagnosisTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;


/**
 * June 20, 2014
 * @author Govindaraju V
 * @version
 */
@SuppressWarnings({"unchecked","unlikely-arg-type","rawtypes"})

public class LabRadiologyXmlCreator {
	Utility util 				= 	Utility.getInstance();
	org.apache.log4j.Logger log	=	Logger.getLogger(LabRadiologyXmlCreator.class);
	public void createRadiologyXMLFile(EpisodeServiceRenderedTbl episode) {
				
		
		
		
		Date currDate	=	new Date();
		SimpleDateFormat sdf	=	new SimpleDateFormat("yyyyMMdd");
		SimpleDateFormat sdf1	=	new SimpleDateFormat("yyyyMMddHHmmss");
		SimpleDateFormat sdf2	=	new SimpleDateFormat("yyyyMMdd-HHmmssSSS");
		
		try {
			
			DocumentBuilderFactory docFactory = DocumentBuilderFactory.newInstance();
			DocumentBuilder docBuilder = docFactory.newDocumentBuilder();
		
			Document doc = docBuilder.newDocument();
			Element HL7Message= doc.createElement("HL7Message");
			doc.appendChild(HL7Message);
			
			Element MSH = doc.createElement("MSH");
			HL7Message.appendChild(MSH);
			
			Element Fieldsaperator = doc.createElement("MSH.1");
			Fieldsaperator.appendChild(doc.createTextNode("|"));
			MSH.appendChild(Fieldsaperator);
 
		
			Element Encodingcharacters = doc.createElement("MSH.2");
			Encodingcharacters.appendChild(doc.createTextNode("^~\\&"));//Anil
			MSH.appendChild(Encodingcharacters);
	 
			Element SendingApplications = doc.createElement("MSH.3");
			MSH.appendChild(SendingApplications);
		
			Element SendingApplication = doc.createElement("MSH.3.1");
			SendingApplication.appendChild(doc.createTextNode("HIS"));
			SendingApplications.appendChild(SendingApplication);
	 
			
			Element SendingFacilities = doc.createElement("MSH.4");
			MSH.appendChild(SendingFacilities);
	
			Element SendingFacility = doc.createElement("MSH.4.1");
			SendingFacility.appendChild(doc.createTextNode("CGSL-NEURAHIS"));
			SendingFacilities.appendChild(SendingFacility);
			
			Element RecivingApplications = doc.createElement("MSH.5");
			MSH.appendChild(RecivingApplications);
	 
			Element RecivingApplication = doc.createElement("MSH.5.1");
			RecivingApplication.appendChild(doc.createTextNode("RIS"));
			RecivingApplications.appendChild(RecivingApplication);
			
			Element RecivingFacilities= doc.createElement("MSH.6");
			MSH.appendChild(RecivingFacilities);
			
			Element RecivingFacility = doc.createElement("MSH.6.1");
			//RecivingFacility.appendChild(doc.createTextNode("RADSPA"));
			RecivingFacility.appendChild(doc.createTextNode("MEDSYNAPSE"));
			RecivingFacilities.appendChild(RecivingFacility);
			
			Element Dateandtimeofmessage= doc.createElement("MSH.7");
			MSH.appendChild(Dateandtimeofmessage);
			
			Element Datetimeofmessage = doc.createElement("MSH.7.1");
			Datetimeofmessage.appendChild(doc.createTextNode(sdf1.format(currDate)));//dynamic //
			Dateandtimeofmessage.appendChild(Datetimeofmessage);
			
			Element security = doc.createElement("MSH.8");
			MSH.appendChild(security);
			
			Element MessageType = doc.createElement("MSH.9");
			MSH.appendChild(MessageType);
		
			Element Type = doc.createElement("MSH.9.1");
			Type.appendChild(doc.createTextNode("ORM"));//dynamic name:MSHEVENTTYPE eg:ADT//
			MessageType.appendChild(Type);
			
			Element MessageEventType = doc.createElement("MSH.9.2");
			MessageEventType.appendChild(doc.createTextNode("O01"));//sub field of MSHEVENTTYPE ^A01/
			MessageType.appendChild(MessageEventType);
					
			Element MessagecontrolID = doc.createElement("MSH.10");
			MSH.appendChild(MessagecontrolID);
			Element MessagecontrolID1 = doc.createElement("MSH.10.1");
			MessagecontrolID1.appendChild(doc.createTextNode(episode.getServiceRenderedId().toString()));//dynamic length:20 eg:YK003000P1//service Render Id
			MessagecontrolID.appendChild(MessagecontrolID1);
			
			Element ProcessingID = doc.createElement("MSH.11");
			MSH.appendChild(ProcessingID);
			Element ProcessingID1 = doc.createElement("MSH.11.1");
			ProcessingID1.appendChild(doc.createTextNode("p"));
			ProcessingID.appendChild(ProcessingID1);
			
			Element VersionID = doc.createElement("MSH.12");
			MSH.appendChild(VersionID);
			Element VersionID1 = doc.createElement("MSH.12.1");
			VersionID1.appendChild(doc.createTextNode("2.3"));
			VersionID.appendChild(VersionID1);
			
			Element Sequencenumber = doc.createElement("MSH.13");
			MSH.appendChild(Sequencenumber);
			Element Sequencenumber1 = doc.createElement("MSH.13.1");
			Sequencenumber1.appendChild(doc.createTextNode("1"));
			Sequencenumber.appendChild(Sequencenumber1);
			
			Element Continuationpointer = doc.createElement("MSH.14");
			MSH.appendChild(Continuationpointer);
			
			
			Element Acceptacknowledgementtype1 = doc.createElement("MSH.15");
			MSH.appendChild(Acceptacknowledgementtype1);
			
			Element Acceptacknowledgementtype2 = doc.createElement("MSH.16");
			MSH.appendChild(Acceptacknowledgementtype2);
			
			Element Acceptacknowledgementtype3 = doc.createElement("MSH.17");
			MSH.appendChild(Acceptacknowledgementtype3);
			Element Sequencenumber22 = doc.createElement("MSH.17.1");
			Sequencenumber22.appendChild(doc.createTextNode("91"));
			Acceptacknowledgementtype3.appendChild(Sequencenumber22);
			
			
			Element Acceptacknowledgementtype4 = doc.createElement("MSH.18");
			MSH.appendChild(Acceptacknowledgementtype4);
			
			Element Acceptacknowledgementtype5 = doc.createElement("MSH.19");
			MSH.appendChild(Acceptacknowledgementtype5);
			
			Element Acceptacknowledgementtype6 = doc.createElement("MSH.20");
			MSH.appendChild(Acceptacknowledgementtype6);
			/*Element Acceptacknowledgementtype1 = doc.createElement("MSH.15.1");
			Acceptacknowledgementtype1.appendChild(doc.createTextNode("NE"));
			Acceptacknowledgementtype.appendChild(Acceptacknowledgementtype1);*/
	
			/* 
		  	Element Event = doc.createElement("EVN");
			HL7Message.appendChild(Event);
			
			Element Eventtypecode = doc.createElement("EVN.1");
			Event.appendChild(Eventtypecode);
	
			Element Eventtypecode1 = doc.createElement("EVN.1.1");
			Eventtypecode1.appendChild(doc.createTextNode("001"));//Event type code length:3//
			Eventtypecode.appendChild(Eventtypecode1);
			*/
			
			
			
			/*Element daeTimeOfEvent = doc.createElement("Datetimeofevent");  Not there in Final3
			Event.appendChild(daeTimeOfEvent);
	
			Element daeTimeOfEvent1 = doc.createElement("Datetimeofevent.1");
			daeTimeOfEvent1.appendChild(doc.createTextNode(sdf1.format(currDate)));//Event type code length:3//
			daeTimeOfEvent.appendChild(daeTimeOfEvent1);
			
			Element daeTimeOfPlannedEvent = doc.createElement("Datetimeplannedevent");
			Event.appendChild(daeTimeOfPlannedEvent);
	
			Element daeTimeOfPlannedEvent1 = doc.createElement("Datetimeplannedevent.1");
			daeTimeOfPlannedEvent1.appendChild(doc.createTextNode(sdf1.format(currDate)));//Event type code length:3//
			daeTimeOfPlannedEvent.appendChild(daeTimeOfPlannedEvent1);*/
		
			
			
			
			Element pid = doc.createElement("PID");
			HL7Message.appendChild(pid);
			
			Element setid = doc.createElement("PID.1");
			setid.appendChild(doc.createTextNode("1"));
			pid.appendChild(setid);
			
					
			/*Element Patientid = doc.createElement("PID.2");
			pid.appendChild(Patientid);*/
			
			
	
			Element HISID = doc.createElement("PID.3");
			pid.appendChild(HISID);
			
			Element HISIDOFPATIENT = doc.createElement("PID.3.1");
			String patId	=	episode.getPatientDetailsTbl().getPatientId();
			//String id		=	"GK0000"+patId.substring(4);
			
			HISIDOFPATIENT.appendChild(doc.createTextNode(patId));//dynamic length=80//
			HISID.appendChild(HISIDOFPATIENT);
			
			Element AlternatepatientID = doc.createElement("PID.4");
			pid.appendChild(AlternatepatientID);
			
			Element Patientname = doc.createElement("PID.5");
			pid.appendChild(Patientname);//lngth:255 upto degree//
			
			Element Familyname = doc.createElement("PID.5.1");
			
			if(episode.getPatientDetailsTbl().getLastName()!=null && !episode.getPatientDetailsTbl().getLastName().equals("") ){
				Familyname.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getLastName()));//dynamic Sur Name Initials//
			}else{
				Familyname.appendChild(doc.createTextNode("."));
			}
			Patientname.appendChild(Familyname);
			
			
			Element givenname = doc.createElement("PID.5.2");
			if(episode.getPatientDetailsTbl().getFirstName()!=null && !episode.getPatientDetailsTbl().getFirstName().equals("") ){
				String name	=	episode.getPatientDetailsTbl().getFirstName();
				if(episode.getPatientDetailsTbl().getMiddleName()!=null && !episode.getPatientDetailsTbl().getMiddleName().equals("")){
					name	=	name+" "+episode.getPatientDetailsTbl().getMiddleName();
				}
				givenname.appendChild(doc.createTextNode(name));//dynamic First Name//
			}else{
				givenname.appendChild(doc.createTextNode(""));
			}
			Patientname.appendChild(givenname);
			
			Element PID3 = doc.createElement("PID.5.3");
			if(episode.getPatientDetailsTbl().getMasterTitleTbl()!=null && episode.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc()!=null ){
				PID3.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc()));//dynamic First Name//
			}else{
				PID3.appendChild(doc.createTextNode(""));//dynamic Initials
			}
			Patientname.appendChild(PID3);
			
			Element suffix = doc.createElement("PID.5.4");//If captured from front End,then we need to include
			Patientname.appendChild(suffix);
			
			Element patEmpty = doc.createElement("PID.5.5");//If captured from front End,then we need to include
			Patientname.appendChild(patEmpty);
			
			Element degree = doc.createElement("PID.5.6");
			
			Patientname.appendChild(degree);
			
			Element PID5 = doc.createElement("PID.6");//or mothers medain name lngth//
			pid.appendChild(PID5);
			
			Element DOB = doc.createElement("PID.7");
			pid.appendChild(DOB);
			
			Element Dateofbirth = doc.createElement("PID.7.1");//yyyyMMdd
			if(episode.getPatientDetailsTbl().getDob()!=null && !episode.getPatientDetailsTbl().getDob().equals("") ){
				Dateofbirth.appendChild(doc.createTextNode(sdf.format(episode.getPatientDetailsTbl().getDob())));
			}else{
				Dateofbirth.appendChild(doc.createTextNode(""));
			}
			DOB.appendChild(Dateofbirth);
			
			Element Sex = doc.createElement("PID.8");
			pid.appendChild(Sex);
			
			Element SEX = doc.createElement("PID.8.1");
			if(episode.getPatientDetailsTbl().getMasterGenderTbl()!=null && episode.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()!=null ){
				if(episode.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equalsIgnoreCase("Female")){
					SEX.appendChild(doc.createTextNode("F"));
				}else if(episode.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equalsIgnoreCase("Male")){
					SEX.appendChild(doc.createTextNode("M"));
				}
			}else{
				SEX.appendChild(doc.createTextNode("U"));//dynamic lngth:1 values:f,m,u//
			}
			Sex.appendChild(SEX);
			
			
			Element Patientalias = doc.createElement("PID.9");//Patient alias
			pid.appendChild(Patientalias);
			
			Element Race = doc.createElement("PID.10");//Race
			pid.appendChild(Race);
			
			/*Element Race1 = doc.createElement("Race.1");
			Race1.appendChild(doc.createTextNode("R1"));
			Race.appendChild(Race1);
			
			Element Race2 = doc.createElement("Race.2");
			Race2.appendChild(doc.createTextNode("Asian"));
			Race.appendChild(Race2);*/
			
			Element Patientaddress= doc.createElement("PID.11");
			pid.appendChild(Patientaddress);
			
			/*Element Streetandnumber = doc.createElement("PID.11.1");
			if(episode.getPatientDetailsTbl().getCorrHsno()!=null){
				Streetandnumber.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getCorrHsno()));
			}else{
				Streetandnumber.appendChild(doc.createTextNode(""));//dynamic lnth:255,//
			}
			Patientaddress.appendChild(Streetandnumber);*/
			
			/*Element Patient= doc.createElement("PID.11.2");
			Patientaddress.appendChild(Patient);
			
			Element city = doc.createElement("PID.11.3");
			if(episode.getPatientDetailsTbl().getCorrCity()!=null){
				city.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getCorrCity()));
			}else{
				city.appendChild(doc.createTextNode(""));//dynamic lngth:44,//
			}
			Patientaddress.appendChild(city);
			
			Element Patient1= doc.createElement("PID.11.4");//Town
			if(episode.getPatientDetailsTbl().getCorrCity()!=null){
				Patient1.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getCorrCity()));
			}else{
				Patient1.appendChild(doc.createTextNode(""));//dynamic lngth:44,//
			}
			Patientaddress.appendChild(Patient1);
			
			Element ZIP = doc.createElement("PID.11.5");
			if(episode.getPatientDetailsTbl().getCorrPincode()!=null){
				ZIP.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getCorrPincode()));
			}else{
				ZIP.appendChild(doc.createTextNode(""));//dynamic lngth:15//
			}
			Patientaddress.appendChild(ZIP);
			
			Element countrycodev = doc.createElement("PID.11.6");
			if(episode.getPatientDetailsTbl().getMasterCountryTbl()!=null && episode.getPatientDetailsTbl().getMasterCountryTbl().getCountryCode()!=null){
				countrycodev.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getMasterCountryTbl().getCountryCode()));
			}else{
				countrycodev.appendChild(doc.createTextNode(""));//dynamic lngth:3 char//
			}
			Patientaddress.appendChild(countrycodev);*/
				
			Element Countycode2 = doc.createElement("PID.12");//Additional Country Code
			pid.appendChild(Countycode2);
			
			Element Phonenumberhome = doc.createElement("PID.13");
			pid.appendChild(Phonenumberhome);
			
		/*	Element Homephone = doc.createElement("PID.13.1");
			if(episode.getPatientDetailsTbl().getMobile()!=null){
				Homephone.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getMobile()));
			}else{
				Homephone.appendChild(doc.createTextNode(""));//dynamic lngth:40 eg:(07348)9861-44//
			}
			Phonenumberhome.appendChild(Homephone);*/
			
			Element Phonenumberbusiness = doc.createElement("PID.14");//Bussiness Phone number
			pid.appendChild(Phonenumberbusiness);
			
			Element Languagepatient= doc.createElement("PID.15");
			pid.appendChild(Languagepatient);
			/*if(episode.getPatientDetailsTbl().getMasterLanguageTbl()!=null && episode.getPatientDetailsTbl().getMasterLanguageTbl().getLanguageCode()!=null){
				Languagepatient.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getMasterLanguageTbl().getLanguageCode()));
			}else{
				Languagepatient.appendChild(doc.createTextNode(""));//dynamic lngth:10,eg:it for Italian//
			}*/
			
			
			Element Maritalstatus = doc.createElement("PID.16");
			pid.appendChild(Maritalstatus);
			/*if(episode.getPatientDetailsTbl().getMaritalStatus()!=null && episode.getPatientDetailsTbl().getMaritalStatus().equalsIgnoreCase("Married")){
				Maritalstatus.appendChild(doc.createTextNode("v"));
			}else{
				Maritalstatus.appendChild(doc.createTextNode(""));
			}*/
		
			
			Element religion = doc.createElement("PID.17");
			/*if(episode.getPatientDetailsTbl().getMasterReligionTbl()!=null && episode.getPatientDetailsTbl().getMasterReligionTbl().getReligionDesc()!=null){
				religion.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getMasterReligionTbl().getReligionDesc()));
			}else{
				religion.appendChild(doc.createTextNode(""));
			}*/
			pid.appendChild(religion);
			
			Element Patientaccountnumber = doc.createElement("PID.18");
			pid.appendChild(Patientaccountnumber );
			
			
			Element Visitnumberv = doc.createElement("PID.18.1");//Encounter/Episode Id
			if(episode.getEpisodeDetailsTbl()!=null && episode.getEpisodeDetailsTbl().getEpisodeId()!=null){
				Visitnumberv.appendChild(doc.createTextNode(episode.getEpisodeDetailsTbl().getEpisodeId()));
			}else{
				Visitnumberv.appendChild(doc.createTextNode(""));//lngth:20//
			}
			Patientaccountnumber.appendChild(Visitnumberv);
			
			
			/*Element Patientaccountnumberv = doc.createElement("PID.18.1");
			Patientaccountnumberv.appendChild(doc.createTextNode(""));//lngth:20 //Not required(1990834)
			Patientaccountnumber .appendChild(Patientaccountnumberv);*/
			
			Element Socialsecuritynumberpatient = doc.createElement("PID.19");
			pid.appendChild(Socialsecuritynumberpatient);
			
			Element Driverslicensenumberpatient = doc.createElement("PID.20");
			pid.appendChild(Driverslicensenumberpatient);
			
			Element Mothersidentifier = doc.createElement("PID.21");
			pid.appendChild(Mothersidentifier);
			Element Ethnicgroup = doc.createElement("PID.22");
			pid.appendChild(Ethnicgroup);
			Element Birthplace = doc.createElement("PID.23");
			pid.appendChild(Birthplace);
			Element Multiplebirthindicator= doc.createElement("PID.24");
			pid.appendChild(Multiplebirthindicator);
			Element Birthorder= doc.createElement("PID.25");
			pid.appendChild(Birthorder);
				
			Element Citizenship= doc.createElement("PID.26");
			pid.appendChild(Citizenship);
			
			/*Element Citizenshipv = doc.createElement("PID.26.1");
			Citizenshipv.appendChild(doc.createTextNode(""));//dynamic lnth:3,eg:D//Not Required(D)
			Citizenship.appendChild(Citizenshipv);*/
			
			Element Veteransmilitarystatus= doc.createElement("PID.27");
			pid.appendChild(Veteransmilitarystatus);
	
			Element Nationality= doc.createElement("PID.28");
			pid.appendChild(Nationality);
			
			/*Element Nationality1= doc.createElement("PID.28.1");
			if(episode.getPatientDetailsTbl().getMasterNationalityTbl()!=null && episode.getPatientDetailsTbl().getMasterNationalityTbl().getNationalityDesc()!=null){
				Nationality1.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getMasterNationalityTbl().getNationalityDesc()));
			}else{
				Nationality1.appendChild(doc.createTextNode(""));
			}
			Nationality.appendChild(Nationality1);*/
			
			Element PatientDeathDateandTime= doc.createElement("PID.29");
			pid.appendChild(PatientDeathDateandTime);		
	
					
			Element PatientDeathIndicator = doc.createElement("PID.30");
			pid.appendChild(PatientDeathIndicator);
			
			/*Element PatientDeathIndicatorv = doc.createElement("PID.30.1");
			PatientDeathIndicatorv.appendChild(doc.createTextNode(""));//lngth=1//Not Req(N)
			PatientDeathIndicator.appendChild(PatientDeathIndicatorv);*/
					
			
			
			Element pv1 = doc.createElement("PV1");
			HL7Message.appendChild(pv1);
	
			
			Element SetIDpatientvisit = doc.createElement("PV1.1");
			SetIDpatientvisit.appendChild(doc.createTextNode("1"));
			pv1.appendChild(SetIDpatientvisit);
	
			Element Patientclass = doc.createElement("PV1.2");
			pv1.appendChild(Patientclass);
			
			
			Element Patientclassv = doc.createElement("PV1.2.1");
			if(episode.getEpisodeDetailsTbl()!=null && episode.getEpisodeDetailsTbl().getEpisodeType()!=null){
				
				
				if(episode.getEpisodeDetailsTbl().getEpisodeType().equalsIgnoreCase("IPD")){
					Patientclassv.appendChild(doc.createTextNode("I"));//dynamic (inpatient I,Outpatient O, External X,Emergency E,Daycare D)
				}else if(episode.getEpisodeDetailsTbl().getEpisodeType().equalsIgnoreCase("DAC")){
					Patientclassv.appendChild(doc.createTextNode("D"));//dynamic (inpatient I,Outpatient O, External X,Emergency E,Daycare D)
				}else if(episode.getEpisodeDetailsTbl().getEpisodeType().equalsIgnoreCase("emg")){
					Patientclassv.appendChild(doc.createTextNode("E"));//dynamic (inpatient I,Outpatient O, External X,Emergency E,Daycare D)
				}else if(episode.getEpisodeDetailsTbl()!=null && episode.getEpisodeDetailsTbl().getEpisodeType()!=null && episode.getEpisodeDetailsTbl().getEpisodeType().equalsIgnoreCase("opd")){
					Patientclassv.appendChild(doc.createTextNode("O"));//dynamic (inpatient I,Outpatient O, External X,Emergency E,Daycare D)
				}else if(episode.getEpisodeDetailsTbl()!=null && episode.getEpisodeDetailsTbl().getEpisodeType()!=null && episode.getEpisodeDetailsTbl().getEpisodeType().equalsIgnoreCase("diag")){
					Patientclassv.appendChild(doc.createTextNode("G"));//dynamic (inpatient I,Outpatient O, External X,Emergency E,Daycare D)
				}else if(episode.getEpisodeDetailsTbl()!=null && episode.getEpisodeDetailsTbl().getEpisodeType()!=null && episode.getEpisodeDetailsTbl().getEpisodeType().equalsIgnoreCase("hlck")){
					Patientclassv.appendChild(doc.createTextNode("H"));//dynamic (inpatient I,Outpatient O, External X,Emergency E,Daycare D)
				}else if(episode.getEpisodeDetailsTbl()!=null && episode.getEpisodeDetailsTbl().getEpisodeType()!=null && episode.getEpisodeDetailsTbl().getEpisodeType().equalsIgnoreCase("proc")){
					Patientclassv.appendChild(doc.createTextNode("P"));//dynamic (inpatient I,Outpatient O, External X,Emergency E,Daycare D)
				}else{
					Patientclassv.appendChild(doc.createTextNode(""));
				}
			}else{
				Patientclassv.appendChild(doc.createTextNode(""));
			}
			Patientclass.appendChild(Patientclassv);
	
			Element Assignedpatientlocation = doc.createElement("PV1.3");
			pv1.appendChild(Assignedpatientlocation);
			
		/*	Element Referralsource = doc.createElement("PV1.3.1");
			BookBedTbl book	=	null;
			if(episode.getEpisodeDetailsTbl()!=null ){
				book	=(BookBedTbl)util.getObjectWithTwoConditions("BookBedTbl", "episodeDetailsTbl.episodeId", episode.getEpisodeDetailsTbl().getEpisodeId(), "patientDetailsTbl.patientId", episode.getPatientDetailsTbl().getPatientId());
				if(book!=null && book.getMasterBedTbl()!=null && book.getMasterBedTbl().getNursingCategoryTbl()!=null && book.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl()!=null){
					Referralsource.appendChild(doc.createTextNode(book.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationCode()));//dynamic lngth:5 eg:NCH01//Not Required(NCH01)
				}else{
					Referralsource.appendChild(doc.createTextNode(""));
				}
			}else{
				Referralsource.appendChild(doc.createTextNode(""));
			}
			Assignedpatientlocation.appendChild(Referralsource);
	
			Element Assignedpatientlocation1 = doc.createElement("PV1.3.2");//bed no
			if(episode.getEpisodeDetailsTbl()!=null ){
				if(book!=null && book.getMasterBedTbl()!=null && book.getMasterBedTbl().getBedName()!=null){
					Assignedpatientlocation1.appendChild(doc.createTextNode(book.getMasterBedTbl().getBedName()));//dynamic lngth:5 eg:NCH01//Not Required(NCH01)
				}else{
					Assignedpatientlocation1.appendChild(doc.createTextNode(""));
				}
			}else{
				Assignedpatientlocation1.appendChild(doc.createTextNode(""));
			
			}
			Assignedpatientlocation.appendChild(Assignedpatientlocation1);*/
		//	
			
			/*Element Assignedpatientlocation2 = doc.createElement("PV1.3.3");
			Assignedpatientlocation.appendChild(Assignedpatientlocation2);
			Element Assignedpatientlocation3 = doc.createElement("PV1.3.4");
			Assignedpatientlocation.appendChild(Assignedpatientlocation3);
	
			Element Medicallocation = doc.createElement("PV1.3.5");//Dynamic Empty
			Medicallocation.appendChild(doc.createTextNode(""));
			Assignedpatientlocation.appendChild(Medicallocation);*/
	
			Element Admissiontype = doc.createElement("PV1.4");
			pv1.appendChild(Admissiontype);
			
			/*Element Admissiontypev = doc.createElement("PV1.4.1");
			Admissiontypev.appendChild(doc.createTextNode(""));//dynamic lngth=2// Not Required
			Admissiontype.appendChild(Admissiontypev);*/
	
			Element Preadmitnumber = doc.createElement("PV1.5");
			pv1.appendChild(Preadmitnumber);
	
			Element Priorpatientlocation = doc.createElement("PV1.6");
			pv1.appendChild(Priorpatientlocation);
			
			/*Element Priorpatientlocationv = doc.createElement("PV1.6.1");
			if(episode.getEpisodeDetailsTbl()!=null ){
				if(book!=null && book.getMasterBedTbl()!=null && book.getMasterBedTbl().getNursingCategoryTbl()!=null && book.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl()!=null){
					Priorpatientlocationv.appendChild(doc.createTextNode(book.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationCode()));//dynamic lngth:5 eg:NCH01//Not Required(NCH01)
				}else{
					Priorpatientlocationv.appendChild(doc.createTextNode(""));
				}
			}else{
				Priorpatientlocationv.appendChild(doc.createTextNode(""));
			}
			Priorpatientlocation.appendChild(Priorpatientlocationv);*/
	
			Element Attendingdoctor = doc.createElement("PV1.7");
			pv1.appendChild(Attendingdoctor);
			
			Element Referringdoctor = doc.createElement("PV1.8");
			pv1.appendChild(Referringdoctor);
			
			
			/*Element Referringdoctorv = doc.createElement("PV1.8.1");//Dynamic
			if(episode.getEpisodeDetailsTbl()!=null && episode.getEpisodeDetailsTbl().getRefDoctor()!=null){
				Referringdoctorv.appendChild(doc.createTextNode(episode.getEpisodeDetailsTbl().getRefDoctor()));
			}else{
				Referringdoctorv.appendChild(doc.createTextNode(""));
			}
			Referringdoctor.appendChild(Referringdoctorv);*/
	
	
			Element Consultingdoctor = doc.createElement("PV1.9");
			pv1.appendChild(Consultingdoctor);
			
			Element Hospitalservice = doc.createElement("PV1.10");
			pv1.appendChild(Hospitalservice);
	
	
			/*Element Hospitalservicev = doc.createElement("PV1.10.1");
			Hospitalservicev.appendChild(doc.createTextNode("y"));
			Hospitalservice.appendChild(Hospitalservicev);*/
	
			Element Temporarylocation = doc.createElement("PV1.11");
			pv1.appendChild(Temporarylocation);
	
			Element Preadmittestindicator = doc.createElement("PV1.12");
			pv1.appendChild(Preadmittestindicator);
	
			Element Readmissionindicator = doc.createElement("PV1.13");
			pv1.appendChild(Readmissionindicator);
	
			Element Admitsource = doc.createElement("PV1.14");
			pv1.appendChild(Admitsource);
	
			Element Ambulatorystatus = doc.createElement("PV1.15");
			pv1.appendChild(Ambulatorystatus);
			/*Element structuredprocedurerisks = doc.createElement("PV1.15.1");
			structuredprocedurerisks.appendChild(doc.createTextNode("secure"));
			Ambulatorystatus.appendChild(structuredprocedurerisks);*/
			
			Element VIPindicator = doc.createElement("PV1.16");
			pv1.appendChild(VIPindicator);
	
			Element Admittingdoctor = doc.createElement("PV1.17");
			pv1.appendChild(Admittingdoctor);
	
			/*Element AdmittingdoctorID = doc.createElement("PV1.17.1");//Not Required For Out patient(CP0026)
			AdmittingdoctorID.appendChild(doc.createTextNode(""));
			Admittingdoctor.appendChild(AdmittingdoctorID);
	
			Element AdmittingdoctorName = doc.createElement("PV1.17.2");//NA(srikanth)
			AdmittingdoctorName.appendChild(doc.createTextNode(""));
			Admittingdoctor.appendChild(AdmittingdoctorName);	*/
		
			Element Patienttype = doc.createElement("PV1.18");
			pv1.appendChild(Patienttype);
	
			Element Visitnumber = doc.createElement("PV1.19");
			pv1.appendChild(Visitnumber);
			
			/*Element Visitnumberv = doc.createElement("PV1.19.1");//Encounter/Episode Id
			if(episode.getEpisodeDetailsTbl()!=null && episode.getEpisodeDetailsTbl().getEpisodeId()!=null){
				Visitnumberv.appendChild(doc.createTextNode(episode.getEpisodeDetailsTbl().getEpisodeId()));
			}else{
				Visitnumberv.appendChild(doc.createTextNode(""));//lngth:20//
			}
			Visitnumber.appendChild(Visitnumberv);*/
	
			Element Financialclass = doc.createElement("PV1.20");
			pv1.appendChild(Financialclass);
			Element Financialclassv = doc.createElement("PV1.20.1");
			//Financialclassv.appendChild(doc.createTextNode("INSU"));
			Financialclass.appendChild(Financialclassv);
	
			/*Element Chargepriceindicator = doc.createElement("Chargepriceindicator");
			pv1.appendChild(Chargepriceindicator);*/
	
			/*Element Courtesycode = doc.createElement("PV1.21");
			pv1.appendChild(Courtesycode);
	
			Element Creditrating = doc.createElement("PV1.22");
			pv1.appendChild(Creditrating);
	
			Element Contractcode = doc.createElement("PV1.23");
			pv1.appendChild(Contractcode);
	
			Element Contracteffectivedate = doc.createElement("PV1.24");
			pv1.appendChild(Contracteffectivedate);
	
			Element Contractamount= doc.createElement("PV1.25");
			pv1.appendChild(Contractamount);
	
			Element Contractperiod = doc.createElement("PV1.26");
			pv1.appendChild(Contractperiod);
	
			Element Interestcode = doc.createElement("PV1.27");
			pv1.appendChild(Interestcode);
			Element Transfertobaddebtcode = doc.createElement("PV1.28");
			pv1.appendChild(Transfertobaddebtcode);
			Element Transfertobaddebtdate = doc.createElement("PV1.29");
			pv1.appendChild(Transfertobaddebtdate);
		
		
			Element Baddebtagencycode = doc.createElement("PV1.30");
			pv1.appendChild(Baddebtagencycode);
				
			Element Baddebttransferamount = doc.createElement("PV1.31");
			pv1.appendChild(Baddebttransferamount);
				
				
				
			Element Baddebtrecoveryamount = doc.createElement("PV1.32");
			pv1.appendChild(Baddebtrecoveryamount);
				
			Element Deleteaccountindicator = doc.createElement("PV1.33");
			pv1.appendChild(Deleteaccountindicator);
				
			Element Deleteaccountdate = doc.createElement("PV1.34");
			pv1.appendChild(Deleteaccountdate);
			
			Element Dischargedisposition = doc.createElement("PV1.35");
			pv1.appendChild(Dischargedisposition);
			
			Element Dischargedtolocation= doc.createElement("PV1.36");
			pv1.appendChild(Dischargedtolocation);
			
			Element Diettype = doc.createElement("PV1.37");//Discharge Location
			pv1.appendChild(Diettype);
			Element Diettypev = doc.createElement("PV1.37.1");
			Diettypev.appendChild(doc.createTextNode("CH"));
			Diettype.appendChild(Diettypev);
			

			Element Servicingfacility= doc.createElement("PV1.38");//Diet Element...
			pv1.appendChild(Servicingfacility);
			Element Servicingfacilityv = doc.createElement("PV1.38.1");
			Servicingfacilityv.appendChild(doc.createTextNode(""));//(CH)
			Servicingfacility.appendChild(Servicingfacilityv);
			
			
			Element Bedstatus = doc.createElement("PV1.39");
			pv1.appendChild(Bedstatus);
			
			Element Accountstatus = doc.createElement("PV1.40");
			pv1.appendChild(Accountstatus);
			
			Element Priortemporarylocation = doc.createElement("PV1.41");
			pv1.appendChild(Priortemporarylocation);
			
			Element temp = doc.createElement("PV1.42");
			pv1.appendChild(temp);
			
			Element temp1 = doc.createElement("PV1.43");
			pv1.appendChild(temp1);
			
			Element Admitdatetime= doc.createElement("PV1.44");
			pv1.appendChild(Admitdatetime);
			Element Admitdatetimev = doc.createElement("PV1.44.1");
			Admitdatetimev.appendChild(doc.createTextNode(""));//dynamic//NA for Out Patient
			Admitdatetime.appendChild(Admitdatetimev);
			
			
			Element Dischargedatetime = doc.createElement("PV1.45");
			pv1.appendChild(Dischargedatetime );
			
			Element Dischargedatetime1 = doc.createElement("PV1.45.1");
			Dischargedatetime1.appendChild(doc.createTextNode(""));//lngth:20 //Not required(1990834)
			Dischargedatetime .appendChild(Dischargedatetime1);*/
			
			
			//Element Dischargedatetime= doc.createElement("PV1.45");
			//pv1.appendChild(Dischargedatetime);
			
			/*Element Dischargedatetimev = doc.createElement("PV1.45.1");
			Dischargedatetimev.appendChild(doc.createTextNode(""));//dynamic//NA for out Patient
			Dischargedatetime.appendChild(Dischargedatetimev);*/
			
			
			Element ORC = doc.createElement("ORC");
			HL7Message.appendChild(ORC);

			Element Ordercontrol= doc.createElement("ORC.1");
			ORC.appendChild(Ordercontrol);
			
			Element ORDERCODE = doc.createElement("ORC.1.1");
			ORDERCODE.appendChild(doc.createTextNode("NW"));
			Ordercontrol.appendChild(ORDERCODE);
			
			
			Element Placerordernumber = doc.createElement("ORC.2");
			ORC.appendChild(Placerordernumber);
			/*Element Placerordernumberv = doc.createElement("ORC.2.1");//RDB+service render Id
			if(episode.getServiceRenderedId()!=null){
				String orderNo	=	"RDB"+episode.getServiceRenderedId();
				Placerordernumberv.appendChild(doc.createTextNode(orderNo));//dynamic lnth:HIS orderid//
			}else{
				Placerordernumberv.appendChild(doc.createTextNode(""));//dynamic lnth:HIS orderid//
			}
			Placerordernumber.appendChild(Placerordernumberv);*/
			
			Element Fillerordernumber= doc.createElement("ORC.3");
			/*if(episode.getServiceRenderedId()!=null){
				String orderNo	=	"RDB"+episode.getServiceRenderedId();
				Fillerordernumber.appendChild(doc.createTextNode(orderNo));//dynamic lnth:HIS orderid//
			}else{
				Fillerordernumber.appendChild(doc.createTextNode(""));//dynamic lnth:HIS orderid//
			}*/
			ORC.appendChild(Fillerordernumber);
			
			Element Placergroupnumber= doc.createElement("ORC.4");
			ORC.appendChild(Placergroupnumber);

			Element Orderstatus= doc.createElement("ORC.5");
			ORC.appendChild(Orderstatus);
			/*Element Orderstatusv = doc.createElement("ORC.5.1");
			Orderstatusv.appendChild(doc.createTextNode("REG"));//have to change depends on status//
			Orderstatus.appendChild(Orderstatusv);*/
			
			Element Responseflag= doc.createElement("ORC.6");
			ORC.appendChild(Responseflag);
			/*Element Responseflagv = doc.createElement("ORC.6.1");
			Responseflagv.appendChild(doc.createTextNode("D"));
			Responseflag.appendChild(Responseflagv);*/
			
			Element Quantitytiming= doc.createElement("ORC.7");
			ORC.appendChild(Quantitytiming);
			
			/*Element Quantitytiming1= doc.createElement("ORC.7.1");
			Quantitytiming.appendChild(Quantitytiming1);
			
			Element Quantitytiming2= doc.createElement("ORC.7.2");
			Quantitytiming.appendChild(Quantitytiming2);
			
			Element Quantitytiming3= doc.createElement("ORC.7.3");
			Quantitytiming.appendChild(Quantitytiming3);
			
			Element Desiredappointmentdate = doc.createElement("ORC.7.4");
			Desiredappointmentdate.appendChild(doc.createTextNode(""));//dynamic//NA(20140212105500)
			Quantitytiming.appendChild(Desiredappointmentdate);
							
			Element Quantitytiming5= doc.createElement("ORC.7.5");
			Quantitytiming.appendChild(Quantitytiming5);
			
			Element Quantitytiming6= doc.createElement("ORC.7.6");
			Quantitytiming.appendChild(Quantitytiming6);
			
			Element Priority = doc.createElement("ORC.7.7");
			if(episode.getPriority()!=null && episode.getPriority().equals((byte)1)){
				Priority.appendChild(doc.createTextNode("S"));
			}else{
				Priority.appendChild(doc.createTextNode("R"));//dynamic//((1)S-Stat ,U-Urgent,(0)R-Routine)
			}
			Quantitytiming.appendChild(Priority);*/

			Element Parent= doc.createElement("ORC.8");
			ORC.appendChild(Parent);

			
			Element Datetimeoftransaction= doc.createElement("ORC.9");
			ORC.appendChild(Datetimeoftransaction);
			/*Element Datetimeoftransactionv = doc.createElement("ORC.9.1");
			if(episode.getGeneratedDate()!=null){
				Datetimeoftransactionv.appendChild(doc.createTextNode(sdf1.format(currDate)));//dynamic//epi genrtd date(20140212095500)
			}else{
				Datetimeoftransactionv.appendChild(doc.createTextNode(""));
			}
			Datetimeoftransaction.appendChild(Datetimeoftransactionv);*/
			
			Element Enteredby= doc.createElement("ORC.10");
			ORC.appendChild(Enteredby);
			
			Element Verifiedby= doc.createElement("ORC.11");
			ORC.appendChild(Verifiedby);
			
			
			Element Orderingprovider= doc.createElement("ORC.12");
			ORC.appendChild(Orderingprovider);
			
			/*Element StaffIDoftherequestor = doc.createElement("ORC.12.1");//Attending Dr Id
			if(episode.getEpisodeDetailsTbl()!=null && episode.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null && episode.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmpCode()!=null){
				StaffIDoftherequestor.appendChild(doc.createTextNode(episode.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmpCode().toString()));
			}else{
				if(episode.getEpisodeDetailsTbl().getEpisodeType()!=null && episode.getEpisodeDetailsTbl().getEpisodeType().equalsIgnoreCase("diag") && episode.getEpisodeDetailsTbl().getMasterReferralSourceTbl()!=null){
					StaffIDoftherequestor.appendChild(doc.createTextNode(episode.getEpisodeDetailsTbl().getMasterReferralSourceTbl().getReferralSourceId().toString()));
				}else{
					StaffIDoftherequestor.appendChild(doc.createTextNode(""));
				}
			}
			Orderingprovider.appendChild(StaffIDoftherequestor);*/
			
			Element familyname = doc.createElement("ORC.12.2");//Na
			if(episode.getEpisodeDetailsTbl()!=null && episode.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null && episode.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()!=null){
				familyname.appendChild(doc.createTextNode(episode.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName().toString()));
			}else{
				familyname.appendChild(doc.createTextNode(""));
			}
			Orderingprovider.appendChild(familyname);
			
			Element Entererslocation= doc.createElement("ORC.13");
			ORC.appendChild(Entererslocation);
			
		/*	Element docSpeciality = doc.createElement("ORC.13.1");//Na
			if(episode.getEpisodeDetailsTbl()!=null && episode.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null && episode.getEpisodeDetailsTbl().getEmpDetailsTbl().getMasterDepartmentTblByDeptId()!=null){
				docSpeciality.appendChild(doc.createTextNode(episode.getEpisodeDetailsTbl().getEmpDetailsTbl().getMasterDepartmentTblByDeptId().getDepartmentDesc()));
			}else{
				docSpeciality.appendChild(doc.createTextNode(""));
			}
			Entererslocation.appendChild(docSpeciality);*/
			
			
			Element Callbackphonenumber= doc.createElement("ORC.14");
			ORC.appendChild(Callbackphonenumber);
			
			
			Element Ordereffectivedatetime= doc.createElement("ORC.15");
			ORC.appendChild(Ordereffectivedatetime);
			
			Element Ordercontrolcodereason= doc.createElement("ORC.16");
			ORC.appendChild(Ordercontrolcodereason);
			/*Element Ordercontrolcodereasonv = doc.createElement("ORC.16.1");
			if(episode.getReasonForProcedures()!=null){
				Ordercontrolcodereasonv.appendChild(doc.createTextNode(episode.getReasonForProcedures()));//dynamic//Reasn for procedure
			}else{
				Ordercontrolcodereasonv.appendChild(doc.createTextNode(""));
			}
			Ordercontrolcodereason.appendChild(Ordercontrolcodereasonv);*/
			
			
			Element Enteringorganization= doc.createElement("ORC.17");
			ORC.appendChild(Enteringorganization);
			/*Element Enteringorganizationv = doc.createElement("ORC.17.1");
			Enteringorganizationv.appendChild(doc.createTextNode("CH"));
			Enteringorganization.appendChild(Enteringorganizationv);*/
			
			Element Enteringorganizationv1 = doc.createElement("ORC.17.2");
			Enteringorganizationv1.appendChild(doc.createTextNode("CH"));
			Enteringorganization.appendChild(Enteringorganizationv1);
			
			Element Enteringdevice= doc.createElement("ORC.18");
			ORC.appendChild(Enteringdevice);
			/*Element Enteringdevicev = doc.createElement("ORC.18.1");
			Enteringdevicev.appendChild(doc.createTextNode("CHL-TRAIN-02"));
			Enteringdevice.appendChild(Enteringdevicev);*/
			

			Element OBR = doc.createElement("OBR");
			HL7Message.appendChild(OBR);

			Element SetIDobservationrequest= doc.createElement("OBR.1");
			OBR.appendChild(SetIDobservationrequest);
			Element SetIDobservationrequestv = doc.createElement("OBR.1.1");
			SetIDobservationrequestv.appendChild(doc.createTextNode("1"));
			SetIDobservationrequest.appendChild(SetIDobservationrequestv);

			Element Placeordernumber= doc.createElement("OBR.2");
			OBR.appendChild(Placeordernumber);
			
			
			Element HISprocedureID = doc.createElement("OBR.2.1");//RDB+service renderId
			if(episode.getServiceRenderedId()!=null){
				String orderNo	=	"RDB"+episode.getServiceRenderedId();
				HISprocedureID.appendChild(doc.createTextNode(orderNo));
			}else{
				HISprocedureID.appendChild(doc.createTextNode(""));
			}
			Placeordernumber.appendChild(HISprocedureID);
			
											
			Element Filleordernumber= doc.createElement("OBR.3");
			/*if(episode.getServiceRenderedId()!=null){
				String orderNo	=	"RDB"+episode.getServiceRenderedId();
				Filleordernumber.appendChild(doc.createTextNode(orderNo));//dynamic lnth:HIS orderid//
			}else{
				Filleordernumber.appendChild(doc.createTextNode(""));//dynamic lnth:HIS orderid//
			}*/
			OBR.appendChild(Filleordernumber);
			
			
			Element UniversalserviceID= doc.createElement("OBR.4");
			OBR.appendChild(UniversalserviceID);
			Element Procedurecode = doc.createElement("OBR.4.1");
			if(episode.getMsMatServiceHeaderSpTbl()!=null && episode.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()!=null){
				Procedurecode.appendChild(doc.createTextNode(episode.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()));//dynamic//material id
			}else{
				Procedurecode.appendChild(doc.createTextNode(""));
			}
			UniversalserviceID.appendChild(Procedurecode);
			Element Proceduredescription = doc.createElement("OBR.4.2");
			if(episode.getMsMatServiceHeaderSpTbl()!=null && episode.getMsMatServiceHeaderSpTbl().getMaterialDesc()!=null){
				Proceduredescription.appendChild(doc.createTextNode(episode.getMsMatServiceHeaderSpTbl().getMaterialDesc()));//dynamic//material id
			}else{
				Proceduredescription.appendChild(doc.createTextNode(""));
			}
			UniversalserviceID.appendChild(Proceduredescription);
			
			
			
			Element Priority5= doc.createElement("OBR.5");
			OBR.appendChild(Priority5);
			Element obr5 = doc.createElement("OBR.5.1");
			obr5.appendChild(doc.createTextNode("ROUTINE"));//dynamic//Empty(20140211218000)
			Priority5.appendChild(obr5);
			
							
			Element Requesteddatetime= doc.createElement("OBR.6");
			OBR.appendChild(Requesteddatetime);	
			
			/*Element Requesteddatetimev = doc.createElement("OBR.6.1");
			Requesteddatetimev.appendChild(doc.createTextNode(sdf1.format(currDate)));//dynamic//Empty(20140211218000)
			Requesteddatetime.appendChild(Requesteddatetimev);*/
			
			
			
			Element observationdatetime= doc.createElement("OBR.7");
			OBR.appendChild(observationdatetime);	
			
			/*Element observationdatetimev = doc.createElement("OBR.7.1");
			observationdatetimev.appendChild(doc.createTextNode(sdf1.format(currDate)));//dynamic//empty(20140211218000)
			observationdatetime.appendChild(observationdatetimev);*/
			
			
			
			Element observationenddatetime= doc.createElement("OBR.8");
			OBR.appendChild(observationenddatetime);
			
			Element Collectionvolume= doc.createElement("OBR.9");
			OBR.appendChild(Collectionvolume);
			
			Element Collectoridentifier= doc.createElement("OBR.10");
			OBR.appendChild(Collectoridentifier);
			
			
			Element Specimenactioncode= doc.createElement("OBR.11");
			OBR.appendChild(Specimenactioncode);
			
			
			Element Dangercode= doc.createElement("OBR.12");
			OBR.appendChild(Dangercode);	
			
			/*Element RISKS = doc.createElement("OBR.12.1");
			if(episode.getRemarks()!=null){
				RISKS.appendChild(doc.createTextNode(episode.getRemarks()));//dynamic//remarks
			}else{
				RISKS.appendChild(doc.createTextNode(""));
			}
			Dangercode.appendChild(RISKS);
			
			List<PatientDiagnosisTbl> diag	=	util.tableDetailsOrderByIdForString("PatientDiagnosisTbl","episodeDetailsTbl.episodeId",episode.getEpisodeDetailsTbl().getEpisodeId(),"diagnosisType","Provisional","","","generatedDate","desc");
			String diagnosis				=	"";
			if(diag!=null){
				for(PatientDiagnosisTbl diagObj : diag){

					if(diagObj.getMasterIcdCodesTbl()!=null && diagObj.getMasterIcdCodesTbl().getIcdCodeLongDesc()!=null && !diagObj.getMasterIcdCodesTbl().getIcdCodeLongDesc().equals("")){
						if(diagnosis.equals("")){
							diagnosis	=	diagObj.getMasterIcdCodesTbl().getIcdCodeLongDesc();
						}else{
							diagnosis	=	diagnosis+","+diagObj.getMasterIcdCodesTbl().getIcdCodeLongDesc();
						}
					}
					if(diagObj.getDescription()!=null && !diagObj.getDescription().equals("")){
						if(diagnosis.equals("")){
							diagnosis	=	diagObj.getDescription();
						}else{
							diagnosis	=	diagnosis+";"+diagObj.getDescription();
						}
					}
				}
			}*/
			Element Relevantclinicalinformation= doc.createElement("OBR.13");
			OBR.appendChild(Relevantclinicalinformation);	
			/*Element suspecteddiagnosis = doc.createElement("OBR.13.1");
			if(!diagnosis.equals("")){
				if(diagnosis.length()>199){
					diagnosis	=	diagnosis.substring(0, 199);
				}
				
				suspecteddiagnosis.appendChild(doc.createTextNode(diagnosis));
			}else{
				suspecteddiagnosis.appendChild(doc.createTextNode(""));
			}
			Relevantclinicalinformation.appendChild(suspecteddiagnosis);*/
			
			
			Element Specimenreceiveddatetime= doc.createElement("OBR.14");
			OBR.appendChild(Specimenreceiveddatetime);
			
			Element Specimensource1= doc.createElement("OBR.15");
			OBR.appendChild(Specimensource1);
			
			Element Proceduredescription1 = doc.createElement("OBR.15.1");
			if(episode.getMsMatServiceHeaderSpTbl()!=null && episode.getMsMatServiceHeaderSpTbl().getMaterialDesc()!=null){
				Proceduredescription1.appendChild(doc.createTextNode(episode.getMsMatServiceHeaderSpTbl().getMaterialDesc()));//dynamic//material id
			}else{
				Proceduredescription1.appendChild(doc.createTextNode(""));
			}
			Specimensource1.appendChild(Proceduredescription1);
			
			/*Element Ordercallbackphonenumber= doc.createElement("OBR.15");			
			OBR.appendChild(Ordercallbackphonenumber);
			
			Element Ordercallbackphone= doc.createElement("OBR.15.1");
			String aeTitle = "";
			if(episode.getMsMatServiceHeaderSpTbl().getMasterAeTitleTbl()!=null){
				aeTitle = episode.getMsMatServiceHeaderSpTbl().getMasterAeTitleTbl().getAeCode();
			}
			Ordercallbackphone.appendChild(doc.createTextNode(aeTitle));
			Ordercallbackphonenumber.appendChild(Ordercallbackphone);*/
			
			Element Orderingprovider1= doc.createElement("OBR.16");
			OBR.appendChild(Orderingprovider1);
			
			Element Specimensource= doc.createElement("OBR.17");
			OBR.appendChild(Specimensource); 
			/*Element Ordercallbackphonenumber= doc.createElement("OBR.17");			
			OBR.appendChild(Ordercallbackphonenumber);
			
			Element Ordercallbackphone= doc.createElement("OBR.17.1");
			String aeTitle = episode.getMsMatServiceHeaderSpTbl().getMasterAeTitleTbl().getAeDesc();
			Ordercallbackphone.appendChild(doc.createTextNode(aeTitle));
			Ordercallbackphonenumber.appendChild(Ordercallbackphone);*/
			
			Element Placerfield1= doc.createElement("OBR.18");
			OBR.appendChild(Placerfield1);
			
			Element Diagnosticservice1= doc.createElement("OBR.18.1");
			String modality1 = episode.getMsMatServiceHeaderSpTbl().getMasterModalityTbl().getModalityCode();
			Diagnosticservice1.appendChild(doc.createTextNode(modality1));			
			Placerfield1.appendChild(Diagnosticservice1);
			
			Element Placerfield2= doc.createElement("OBR.19");
			OBR.appendChild(Placerfield2);
			Element ProcedureID = doc.createElement("OBR.19.1");
			if(episode.getMsMatServiceHeaderSpTbl()!=null && episode.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()!=null){
				ProcedureID.appendChild(doc.createTextNode(episode.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()));//dynamic//material id
			}else{
				ProcedureID.appendChild(doc.createTextNode(""));
			}
			Placerfield2.appendChild(ProcedureID);
			
			Element Fillerfield1= doc.createElement("OBR.20");
			OBR.appendChild(Fillerfield1);
			
		/*	Element Fillerfield2= doc.createElement("OBR.21");
			OBR.appendChild(Fillerfield2);*/
			
			
			Element Ordercallbackphonenumber= doc.createElement("OBR.21");			
			OBR.appendChild(Ordercallbackphonenumber);
			
			Element Ordercallbackphone= doc.createElement("OBR.21.1");
			String aeTitle = episode.getMsMatServiceHeaderSpTbl().getMasterAeTitleTbl().getAeDesc();
			Ordercallbackphone.appendChild(doc.createTextNode(aeTitle));
			Ordercallbackphonenumber.appendChild(Ordercallbackphone);
			
			
			/*
			Element Ordercallbackphone = doc.createElement("OBR.21.1");
			Ordercallbackphone.appendChild(doc.createTextNode("p"));
			Ordercallbackphonenumber.appendChild(Ordercallbackphone);*/
			
			
			
			Element Resultsreport= doc.createElement("OBR.22");
			OBR.appendChild(Resultsreport);
			
			Element Chargetopractice= doc.createElement("OBR.23");
			OBR.appendChild(Chargetopractice);
			
		
			Element DiagnosticservicesectionID= doc.createElement("OBR.24");			
			OBR.appendChild(DiagnosticservicesectionID);
					
			Element Diagnosticservice= doc.createElement("OBR.24.1");
			String modality = episode.getMsMatServiceHeaderSpTbl().getMasterModalityTbl().getModalityCode();
			Diagnosticservice.appendChild(doc.createTextNode(modality));			
			DiagnosticservicesectionID.appendChild(Diagnosticservice);
			
			

		/*	Element Diagnosticservice = doc.createElement("OBR.21.1");
			Ordercallbackphone.appendChild(doc.createTextNode("123"));
			DiagnosticservicesectionID.appendChild(Diagnosticservice);*/
			
			
			Element Resultstatus= doc.createElement("OBR.25");
			OBR.appendChild(Resultstatus);
			
			Element Parentresult= doc.createElement("OBR.26");
			OBR.appendChild(Parentresult);
			
			Element Quantityortiming= doc.createElement("OBR.27");//dynamic//empty
			OBR.appendChild(Quantityortiming);
		   
			Element Quantityortiming1= doc.createElement("OBR.28");//dynamic//empty
			OBR.appendChild(Quantityortiming1);
			Element Quantityortiming2= doc.createElement("OBR.29");//dynamic//empty
			OBR.appendChild(Quantityortiming2);
			Element Quantityortiming3= doc.createElement("OBR.30");//dynamic//empty
			OBR.appendChild(Quantityortiming3);
			Element ReasonForProc= doc.createElement("OBR.31");//dynamic//empty
			OBR.appendChild(ReasonForProc);
			//Reason For Proc			
			/*Element ReasonForProc1= doc.createElement("OBR.31.1");//dynamic//empty
			OBR.appendChild(ReasonForProc1);
			Element ReasonForProc2= doc.createElement("OBR.31.2");//dynamic//empty
			OBR.appendChild(ReasonForProc2);*/
			Element Quantityortiming5= doc.createElement("OBR.32");//dynamic//empty
			OBR.appendChild(Quantityortiming5);
			Element Quantityortiming6= doc.createElement("OBR.33");//dynamic//empty
			OBR.appendChild(Quantityortiming6);
			Element ScheduledPerformingPhysicianName= doc.createElement("OBR.34");//dynamic//empty
			OBR.appendChild(ScheduledPerformingPhysicianName);
			Element ScheduledPerformingPhysicianName1= doc.createElement("OBR.34.1");//dynamic//empty
			OBR.appendChild(ScheduledPerformingPhysicianName1);
			Element Quantityortiming7= doc.createElement("OBR.35");//dynamic//empty
			OBR.appendChild(Quantityortiming7);
			
			Element ScheduledProcedureStepStartDateTime= doc.createElement("OBR.36");
			OBR.appendChild(ScheduledProcedureStepStartDateTime);	
			
			Element ScheduledProcedureStepStartDateTime1 = doc.createElement("OBR.36.1");
			ScheduledProcedureStepStartDateTime1.appendChild(doc.createTextNode(sdf1.format(currDate)));//dynamic//Empty(20140211218000)
			ScheduledProcedureStepStartDateTime.appendChild(ScheduledProcedureStepStartDateTime1);
			
			
			// write the content into xml file
			TransformerFactory transformerFactory = TransformerFactory.newInstance();
			Transformer transformer = transformerFactory.newTransformer();
			transformer.setOutputProperty(OutputKeys.INDENT, "yes");
			//transformer.setOutputProperty(OutputKeys.METHOD, "xml");
			transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "4");
			DOMSource source = new DOMSource(doc);
			
			
			
			String path1			=	System.getProperty("java.io.tmpdir");//Getting System Temp Folder Location
			String uploadFileName	=	"RAD".concat(sdf2.format(currDate).concat(".txt"));//cuurdate.txt
			StreamResult result 	= new StreamResult(new File(path1,uploadFileName));

	        transformer.transform(source, result);
			
			/*
			 * Transfer To FTP Sender Folder
			 */
			FTPClient client = new FTPClient();
	        FileInputStream fis = null;
	        try {
	        	
	        	String ipAddress	=	util.getPropertyValueByPropertyFileAndPropertyName("mirthProperties.properties","ftpURL");
	        	String userName		=	util.getPropertyValueByPropertyFileAndPropertyName("mirthProperties.properties","userName");
	        	String password		=	util.getPropertyValueByPropertyFileAndPropertyName("mirthProperties.properties","ftpPassword");
	        	
	        	
	        	
	        	client.connect(ipAddress);//FTP URL
	            boolean login	=	client.login(userName, password);//FTP loginId,Password
	            
	            if(login){
	            	
	            	  
	            	//
	                // Create an InputStream of the file to be uploaded
	                //
	            	  
	            	String OS = System.getProperty("os.name", "generic").toLowerCase();
	            	String filePath="";
	            	if(OS.indexOf("nux") >= 0){
	            		filePath = System.getProperty("java.io.tmpdir")+"/"+uploadFileName;
	            	}else{
	            		filePath = System.getProperty("java.io.tmpdir")+uploadFileName;
	            	}
	            	  
	            	
	                fis = new FileInputStream(filePath);
	                //
	                // Store file to server
	                //
	                
	                 
	                
	                boolean uploaded	=	client.storeFile(uploadFileName, fis);
	                
	                  
	                if (uploaded) {  
	                	 
	                	  
	                	fis.close();
	                	File del	=	new File(System.getProperty("java.io.tmpdir"),uploadFileName);
	                	boolean delFlag	=	del.delete();
	                	 
	                	if(delFlag){
	                		
	                		
	                	}else{
	                		
	                	}
	                } else {  
	                	  
	                }
	            }
	            client.logout();
	        } catch (IOException e) {
	        	 
	        	 		
	        	log.error(e);
	            e.printStackTrace();
	        } finally {
	            try {
	                if (fis != null) {
	                    fis.close();
	                }
	                client.disconnect();
	            } catch (IOException e) {
	            	log.error(e);
	                e.printStackTrace();
	            }
	        }
 
		 } catch (Exception pce) {
			 
			 
			pce.printStackTrace();
			log.error(pce);
		 } 
		 //return true;
	}
	public void createLaboratoryXMLFile(EpisodeServiceRenderedTbl episode,ArrayList testList) {
		
		Date currDate	=	new Date();
		SimpleDateFormat sdf	=	new SimpleDateFormat("yyyyMMdd");
		SimpleDateFormat sdf1	=	new SimpleDateFormat("yyyyMMddHHmmss");
		SimpleDateFormat sdf2	=	new SimpleDateFormat("yyyyMMdd-HHmmssSSS");
		
		try {
			DocumentBuilderFactory docFactory = DocumentBuilderFactory.newInstance();
			DocumentBuilder docBuilder = docFactory.newDocumentBuilder();
		
			Document doc = docBuilder.newDocument();
			Element HL7Message= doc.createElement("HL7Message");
			doc.appendChild(HL7Message);
			
			Element MSH = doc.createElement("MSH");
			HL7Message.appendChild(MSH);
			
			Element Fieldsaperator = doc.createElement("MSH.1");
			Fieldsaperator.appendChild(doc.createTextNode("|"));
			MSH.appendChild(Fieldsaperator);

		
			Element Encodingcharacters = doc.createElement("MSH.2");
			Encodingcharacters.appendChild(doc.createTextNode("^~\\&"));//Anil
			MSH.appendChild(Encodingcharacters);
	 
			Element SendingApplications = doc.createElement("MSH.3");
			MSH.appendChild(SendingApplications);
		
			Element SendingApplication = doc.createElement("MSH.3.1");
			SendingApplication.appendChild(doc.createTextNode("CGSL-NueraHMIS"));
			SendingApplications.appendChild(SendingApplication);
	 
			
			Element SendingFacilities = doc.createElement("MSH.4");
			MSH.appendChild(SendingFacilities);

			/*Element SendingFacility = doc.createElement("MSH.4.1");
			SendingFacility.appendChild(doc.createTextNode("CH"));
			SendingFacilities.appendChild(SendingFacility);*/
			
			Element RecivingApplications = doc.createElement("MSH.5");
			MSH.appendChild(RecivingApplications);
	 
			Element RecivingApplication = doc.createElement("MSH.5.1");
			RecivingApplication.appendChild(doc.createTextNode("MEDIINTER"));
			RecivingApplications.appendChild(RecivingApplication);
			
			Element RecivingFacilities= doc.createElement("MSH.6");
			MSH.appendChild(RecivingFacilities);
			
			Element RecivingFacility = doc.createElement("MSH.6.1");
			RecivingFacility.appendChild(doc.createTextNode(""));
			RecivingFacilities.appendChild(RecivingFacility);
			
			Element Dateandtimeofmessage= doc.createElement("MSH.7");
			MSH.appendChild(Dateandtimeofmessage);
			
			Element Datetimeofmessage = doc.createElement("MSH.7.1");
			Datetimeofmessage.appendChild(doc.createTextNode(sdf1.format(currDate)));//dynamic //
			Dateandtimeofmessage.appendChild(Datetimeofmessage);
			
			Element security = doc.createElement("MSH.8");
			MSH.appendChild(security);
			
			Element MessageType = doc.createElement("MSH.9");
			MSH.appendChild(MessageType);
		
			Element Type = doc.createElement("MSH.9.1");
			Type.appendChild(doc.createTextNode("ORM"));//dynamic name:MSHEVENTTYPE eg:ADT//
			MessageType.appendChild(Type);
			
			Element MessageEventType = doc.createElement("MSH.9.2");
			MessageEventType.appendChild(doc.createTextNode("O01"));//sub field of MSHEVENTTYPE ^A01/
			MessageType.appendChild(MessageEventType);
					
			Element MessagecontrolID = doc.createElement("MSH.10");
			MSH.appendChild(MessagecontrolID);
			Element MessagecontrolID1 = doc.createElement("MSH.10.1");
			MessagecontrolID1.appendChild(doc.createTextNode(episode.getServiceRenderedId().toString()));//dynamic length:20 eg:YK003000P1//service Render Id
			MessagecontrolID.appendChild(MessagecontrolID1);
			
			Element ProcessingID = doc.createElement("MSH.11");
			MSH.appendChild(ProcessingID);
			Element ProcessingID1 = doc.createElement("MSH.11.1");
			ProcessingID1.appendChild(doc.createTextNode("T"));
			ProcessingID.appendChild(ProcessingID1);
			
			Element VersionID = doc.createElement("MSH.12");
			MSH.appendChild(VersionID);
			Element VersionID1 = doc.createElement("MSH.12.1");
			VersionID1.appendChild(doc.createTextNode("2.5"));
			VersionID.appendChild(VersionID1);
			
			Element Sequencenumber = doc.createElement("MSH.13");
			MSH.appendChild(Sequencenumber);
			
			/*Element Continuationpointer = doc.createElement("MSH.14");
			MSH.appendChild(Continuationpointer);
			
			
			Element Acceptacknowledgementtype = doc.createElement("MSH.15");
			MSH.appendChild(Acceptacknowledgementtype);
			Element Acceptacknowledgementtype1 = doc.createElement("MSH.15.1");
			Acceptacknowledgementtype1.appendChild(doc.createTextNode("NE"));
			Acceptacknowledgementtype.appendChild(Acceptacknowledgementtype1);*/

			/*Element Event = doc.createElement("EVN");
			HL7Message.appendChild(Event);
			
			Element Eventtypecode = doc.createElement("EVN.1");
			Event.appendChild(Eventtypecode);

			Element Eventtypecode1 = doc.createElement("EVN.1.1");
			Eventtypecode1.appendChild(doc.createTextNode("001"));//Event type code length:3//
			Eventtypecode.appendChild(Eventtypecode1);*/
			
			/*Element daeTimeOfEvent = doc.createElement("Datetimeofevent");  Not there in Final3
			Event.appendChild(daeTimeOfEvent);

			Element daeTimeOfEvent1 = doc.createElement("Datetimeofevent.1");
			daeTimeOfEvent1.appendChild(doc.createTextNode(sdf1.format(currDate)));//Event type code length:3//
			daeTimeOfEvent.appendChild(daeTimeOfEvent1);
			
			Element daeTimeOfPlannedEvent = doc.createElement("Datetimeplannedevent");
			Event.appendChild(daeTimeOfPlannedEvent);

			Element daeTimeOfPlannedEvent1 = doc.createElement("Datetimeplannedevent.1");
			daeTimeOfPlannedEvent1.appendChild(doc.createTextNode(sdf1.format(currDate)));//Event type code length:3//
			daeTimeOfPlannedEvent.appendChild(daeTimeOfPlannedEvent1);*/
		
			
		
			Element pid = doc.createElement("PID");
			HL7Message.appendChild(pid);
			
			
			Element setid = doc.createElement("PID.1");
			pid.appendChild(setid);
			
					
			Element Patientid = doc.createElement("PID.2");
			pid.appendChild(Patientid);
			

			Element HISID = doc.createElement("PID.3");
			pid.appendChild(HISID);
			
			Element HISIDOFPATIENT = doc.createElement("PID.3.1");
			String patId	=	episode.getPatientDetailsTbl().getPatientId();
			/*String id		=	"GK0000"+patId.substring(4);
			*/
			HISIDOFPATIENT.appendChild(doc.createTextNode(patId));//dynamic length=80//
			HISID.appendChild(HISIDOFPATIENT);
			
			Element AlternatepatientID = doc.createElement("PID.4");
			pid.appendChild(AlternatepatientID);
			
			Element Patientname = doc.createElement("PID.5");
			pid.appendChild(Patientname);//lngth:255 upto degree//
			
			Element Familyname = doc.createElement("PID.5.1");
			if(episode.getPatientDetailsTbl().getLastName()!=null && !episode.getPatientDetailsTbl().getLastName().equals("") ){
				Familyname.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getLastName()));//dynamic Sur Name Initials//
			}else{
				Familyname.appendChild(doc.createTextNode(""));
			}
			Patientname.appendChild(Familyname);
			
			
			Element givenname = doc.createElement("PID.5.2");
			if(episode.getPatientDetailsTbl().getFirstName()!=null && !episode.getPatientDetailsTbl().getFirstName().equals("") ){
				givenname.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getFirstName()));//dynamic First Name//
			}else{
				givenname.appendChild(doc.createTextNode(""));
			}
			Patientname.appendChild(givenname);
			
			Element PID3 = doc.createElement("PID.5.3");
			Patientname.appendChild(PID3);
			
			Element suffix = doc.createElement("PID.5.4");//If captured from front End,then we need to include
			if(episode.getPatientDetailsTbl().getMasterTitleTbl()!=null && episode.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc()!=null ){
				suffix.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc()));//dynamic First Name//
			}else{
				suffix.appendChild(doc.createTextNode(""));//dynamic Initials
			}
			Patientname.appendChild(suffix);
			
			Element patEmpty = doc.createElement("PID.5.5");//If captured from front End,then we need to include
			Patientname.appendChild(patEmpty);
			
			Element degree = doc.createElement("PID.5.6");
			/*if(episode.getPatientDetailsTbl().getMasterTitleTbl()!=null && episode.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc()!=null ){
				degree.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc()));//dynamic First Name//
			}else{
				degree.appendChild(doc.createTextNode(""));//dynamic Initials
			}*/
			Patientname.appendChild(degree);
			
			Element PID5 = doc.createElement("PID.6");//or mothers medain name lngth//
			pid.appendChild(PID5);
			
			Element DOB = doc.createElement("PID.7");
			pid.appendChild(DOB);
			
			Element Dateofbirth = doc.createElement("PID.7.1");//yyyyMMdd
			if(episode.getPatientDetailsTbl().getDob()!=null && !episode.getPatientDetailsTbl().getDob().equals("") ){
				Dateofbirth.appendChild(doc.createTextNode(sdf.format(episode.getPatientDetailsTbl().getDob())));
			}else{
				Dateofbirth.appendChild(doc.createTextNode(""));
			}
			DOB.appendChild(Dateofbirth);
			
			Element Sex = doc.createElement("PID.8");
			pid.appendChild(Sex);
			
			Element SEX = doc.createElement("PID.8.1");
			if(episode.getPatientDetailsTbl().getMasterGenderTbl()!=null && episode.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()!=null ){
				if(episode.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equalsIgnoreCase("Female")){
					SEX.appendChild(doc.createTextNode("F"));
				}else if(episode.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equalsIgnoreCase("Male")){
					SEX.appendChild(doc.createTextNode("M"));
				}
			}else{
				SEX.appendChild(doc.createTextNode("U"));//dynamic lngth:1 values:f,m,u//
			}
			Sex.appendChild(SEX);
			
			
			Element Patientalias = doc.createElement("PID.9");//Patient alias
			pid.appendChild(Patientalias);
			
			Element Race = doc.createElement("PID.10");//Race
			pid.appendChild(Race);
			
			/*Element Race1 = doc.createElement("Race.1");
			Race1.appendChild(doc.createTextNode("R1"));
			Race.appendChild(Race1);
			
			Element Race2 = doc.createElement("Race.2");
			Race2.appendChild(doc.createTextNode("Asian"));
			Race.appendChild(Race2);*/
			
			Element Patientaddress= doc.createElement("PID.11");
			pid.appendChild(Patientaddress);
			
			Element Streetandnumber = doc.createElement("PID.11.1");
			/*if(episode.getPatientDetailsTbl().getCorrHsno()!=null){
				Streetandnumber.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getCorrHsno()));
			}else{
				Streetandnumber.appendChild(doc.createTextNode(""));//dynamic lnth:255,//
			}*/
			Patientaddress.appendChild(Streetandnumber);
			
			/*Element Patient= doc.createElement("PID.11.2");
			Patientaddress.appendChild(Patient);
			
			Element city = doc.createElement("PID.11.3");*/
			/*if(episode.getPatientDetailsTbl().getCorrCity()!=null){
				city.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getCorrCity()));
			}else{
				city.appendChild(doc.createTextNode(""));//dynamic lngth:44,//
			}*/
			/*Patientaddress.appendChild(city);
			
			Element Patient1= doc.createElement("PID.11.4");//Town
			if(episode.getPatientDetailsTbl().getCorrCity()!=null){
				Patient1.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getCorrCity()));
			}else{
				Patient1.appendChild(doc.createTextNode(""));//dynamic lngth:44,//
			}
			Patientaddress.appendChild(Patient1);
			
			Element ZIP = doc.createElement("PID.11.5");
			if(episode.getPatientDetailsTbl().getCorrPincode()!=null){
				ZIP.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getCorrPincode()));
			}else{
				ZIP.appendChild(doc.createTextNode(""));//dynamic lngth:15//
			}
			Patientaddress.appendChild(ZIP);
			
			Element countrycodev = doc.createElement("PID.11.6");
			if(episode.getPatientDetailsTbl().getMasterCountryTbl()!=null && episode.getPatientDetailsTbl().getMasterCountryTbl().getCountryCode()!=null){
				countrycodev.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getMasterCountryTbl().getCountryCode()));
			}else{
				countrycodev.appendChild(doc.createTextNode(""));//dynamic lngth:3 char//
			}
			Patientaddress.appendChild(countrycodev);*/
				
			Element Countycode2 = doc.createElement("PID.12");//Additional Country Code
			pid.appendChild(Countycode2);
			
			Element Countycode21 = doc.createElement("PID.12.1");
			Countycode2.appendChild(Countycode21);
			
			Element Phonenumberhome = doc.createElement("PID.13");
			pid.appendChild(Phonenumberhome);
			
			Element Homephone = doc.createElement("PID.13.1");
			/*if(episode.getPatientDetailsTbl().getMobile()!=null){
				Homephone.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getMobile()));
			}else{
				Homephone.appendChild(doc.createTextNode(""));//dynamic lngth:40 eg:(07348)9861-44//
			}*/
			Phonenumberhome.appendChild(Homephone);
			
			Element Phonenumberbusiness = doc.createElement("PID.14");//Bussiness Phone number
			pid.appendChild(Phonenumberbusiness);
			
			Element Languagepatient= doc.createElement("PID.15");
			/*if(episode.getPatientDetailsTbl().getMasterLanguageTbl()!=null && episode.getPatientDetailsTbl().getMasterLanguageTbl().getLanguageCode()!=null){
				Languagepatient.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getMasterLanguageTbl().getLanguageCode()));
			}else{
				Languagepatient.appendChild(doc.createTextNode(""));//dynamic lngth:10,eg:it for Italian//
			}*/
			pid.appendChild(Languagepatient);
			
			Element Maritalstatus = doc.createElement("PID.16");
			/*if(episode.getPatientDetailsTbl().getMaritalStatus()!=null && episode.getPatientDetailsTbl().getMaritalStatus().equalsIgnoreCase("Married")){
				Maritalstatus.appendChild(doc.createTextNode("v"));
			}else{
				Maritalstatus.appendChild(doc.createTextNode(""));
			}*/
			pid.appendChild(Maritalstatus);
			
			Element religion = doc.createElement("PID.17");
			/*if(episode.getPatientDetailsTbl().getMasterReligionTbl()!=null && episode.getPatientDetailsTbl().getMasterReligionTbl().getReligionDesc()!=null){
				religion.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getMasterReligionTbl().getReligionDesc()));
			}else{
				religion.appendChild(doc.createTextNode(""));
			}*/
			pid.appendChild(religion);
			
			Element Patientaccountnumber = doc.createElement("PID.18");
			pid.appendChild(Patientaccountnumber );
			
			Element Patientaccountnumberv = doc.createElement("PID.18.1");
			Patientaccountnumberv.appendChild(doc.createTextNode(""));//lngth:20 //Not required(1990834)
			Patientaccountnumber .appendChild(Patientaccountnumberv);
			
			Element Socialsecuritynumberpatient = doc.createElement("PID.19");
			pid.appendChild(Socialsecuritynumberpatient);
			
			Element Driverslicensenumberpatient = doc.createElement("PID.20");
			pid.appendChild(Driverslicensenumberpatient);
			
			/*Element Mothersidentifier = doc.createElement("PID.21");
			pid.appendChild(Mothersidentifier);
			Element Ethnicgroup = doc.createElement("PID.22");
			pid.appendChild(Ethnicgroup);
			Element Birthplace = doc.createElement("PID.23");
			pid.appendChild(Birthplace);
			Element Multiplebirthindicator= doc.createElement("PID.24");
			pid.appendChild(Multiplebirthindicator);
			Element Birthorder= doc.createElement("PID.25");
			pid.appendChild(Birthorder);
				
			Element Citizenship= doc.createElement("PID.26");
			pid.appendChild(Citizenship);
			
			Element Citizenshipv = doc.createElement("PID.26.1");
			Citizenshipv.appendChild(doc.createTextNode(""));//dynamic lnth:3,eg:D//Not Required(D)
			Citizenship.appendChild(Citizenshipv);
			
			Element Veteransmilitarystatus= doc.createElement("PID.27");
			pid.appendChild(Veteransmilitarystatus);

			Element Nationality= doc.createElement("PID.28");
			pid.appendChild(Nationality);
			
			Element Nationality1= doc.createElement("PID.28.1");
			if(episode.getPatientDetailsTbl().getMasterNationalityTbl()!=null && episode.getPatientDetailsTbl().getMasterNationalityTbl().getNationalityDesc()!=null){
				Nationality1.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getMasterNationalityTbl().getNationalityDesc()));
			}else{
				Nationality1.appendChild(doc.createTextNode(""));
			}
			Nationality.appendChild(Nationality1);
			
			Element PatientDeathDateandTime= doc.createElement("PID.29");
			pid.appendChild(PatientDeathDateandTime);		

					
			Element PatientDeathIndicator = doc.createElement("PID.30");
			pid.appendChild(PatientDeathIndicator);
			
			Element PatientDeathIndicatorv = doc.createElement("PID.30.1");
			PatientDeathIndicatorv.appendChild(doc.createTextNode(""));//lngth=1//Not Req(N)
			PatientDeathIndicator.appendChild(PatientDeathIndicatorv);*/
					

			Element pv1 = doc.createElement("PV1");
			HL7Message.appendChild(pv1);

			
			Element SetIDpatientvisit = doc.createElement("PV1.1");
			pv1.appendChild(SetIDpatientvisit);
			
			Element SetIDpatientvisit1 = doc.createElement("PV1.1.1");
			SetIDpatientvisit.appendChild(SetIDpatientvisit1);

			Element Patientclass = doc.createElement("PV1.2");
			pv1.appendChild(Patientclass);
			
			Element Patientclassv = doc.createElement("PV1.2.1");
			if(episode.getEpisodeDetailsTbl()!=null && episode.getEpisodeDetailsTbl().getEpisodeType()!=null && episode.getEpisodeDetailsTbl().getEpisodeType().equalsIgnoreCase("opd")){
				Patientclassv.appendChild(doc.createTextNode("O"));//dynamic (inpatient I,Outpatient O, External X,Emergency E,Daycare D)
			}else if(episode.getEpisodeDetailsTbl()!=null && episode.getEpisodeDetailsTbl().getEpisodeType()!=null && episode.getEpisodeDetailsTbl().getEpisodeType().equalsIgnoreCase("diag")){
				Patientclassv.appendChild(doc.createTextNode("G"));//dynamic (inpatient I,Outpatient O, External X,Emergency E,Daycare D)
			}else if(episode.getEpisodeDetailsTbl()!=null && episode.getEpisodeDetailsTbl().getEpisodeType()!=null && episode.getEpisodeDetailsTbl().getEpisodeType().equalsIgnoreCase("hlck")){
				Patientclassv.appendChild(doc.createTextNode("H"));//dynamic (inpatient I,Outpatient O, External X,Emergency E,Daycare D)
			}else if(episode.getEpisodeDetailsTbl()!=null && episode.getEpisodeDetailsTbl().getEpisodeType()!=null && episode.getEpisodeDetailsTbl().getEpisodeType().equalsIgnoreCase("proc")){
				Patientclassv.appendChild(doc.createTextNode("P"));//dynamic (inpatient I,Outpatient O, External X,Emergency E,Daycare D)
			}else{
				Patientclassv.appendChild(doc.createTextNode(""));
			}
			Patientclass.appendChild(Patientclassv);

			Element Assignedpatientlocation = doc.createElement("PV1.3");
			pv1.appendChild(Assignedpatientlocation);
			
			Element Referralsource = doc.createElement("PV1.3.1");//Nursing station
			Referralsource.appendChild(doc.createTextNode(""));//dynamic lngth:5 eg:NCH01//Not Required(NCH01)
			Assignedpatientlocation.appendChild(Referralsource);

			Element Assignedpatientlocation1 = doc.createElement("PV1.3.2");//Room
			Assignedpatientlocation.appendChild(Assignedpatientlocation1);

			Element Assignedpatientlocation2 = doc.createElement("PV1.3.3");//Bed
			Assignedpatientlocation.appendChild(Assignedpatientlocation2);
			Element Assignedpatientlocation3 = doc.createElement("PV1.3.4");
			Assignedpatientlocation.appendChild(Assignedpatientlocation3);

			/*Element Medicallocation = doc.createElement("PV1.3.5");//Dynamic Empty
			Medicallocation.appendChild(doc.createTextNode(""));
			Assignedpatientlocation.appendChild(Medicallocation);*/

			Element Admissiontype = doc.createElement("PV1.4");
			pv1.appendChild(Admissiontype);
			
			/*Element Admissiontypev = doc.createElement("PV1.4.1");
			Admissiontypev.appendChild(doc.createTextNode(""));//dynamic lngth=2// Not Required
			Admissiontype.appendChild(Admissiontypev);*/

			Element Preadmitnumber = doc.createElement("PV1.5");
			pv1.appendChild(Preadmitnumber);

			Element Priorpatientlocation = doc.createElement("PV1.6");
			pv1.appendChild(Priorpatientlocation);
			
			/*Element Priorpatientlocationv = doc.createElement("PV1.6.1");
			Priorpatientlocationv.appendChild(doc.createTextNode(""));//dynamic length=12//Not required(W)
			Priorpatientlocation.appendChild(Priorpatientlocationv);*/

			Element Attendingdoctor = doc.createElement("PV1.7");
			pv1.appendChild(Attendingdoctor);
			
			Element Attendingdoctorv = doc.createElement("PV1.7.1");
			if(episode.getEpisodeDetailsTbl()!=null && episode.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null && episode.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmpCode()!=null){
				Attendingdoctorv.appendChild(doc.createTextNode(episode.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmpCode().toString()));
			}else{
				if(episode.getEpisodeDetailsTbl().getEpisodeType()!=null && episode.getEpisodeDetailsTbl().getEpisodeType().equalsIgnoreCase("diag") && episode.getEpisodeDetailsTbl().getMasterReferralSourceTbl()!=null){
					Attendingdoctorv.appendChild(doc.createTextNode(episode.getEpisodeDetailsTbl().getMasterReferralSourceTbl().getReferralSourceId().toString()));
				}else{
					Attendingdoctorv.appendChild(doc.createTextNode(""));
				}
			}
			//Attendingdoctorv.appendChild(doc.createTextNode(""));//dynamic length=12//Not required(W)
			Attendingdoctor.appendChild(Attendingdoctorv);
			
			Element Attendingdoctorv1 = doc.createElement("PV1.7.2");
			if(episode.getEpisodeDetailsTbl()!=null && episode.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null && episode.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()!=null){
				Attendingdoctorv1.appendChild(doc.createTextNode(episode.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName().toString()));
			}else{
				Attendingdoctorv1.appendChild(doc.createTextNode(""));
			}
			Attendingdoctor.appendChild(Attendingdoctorv1);
			
			Element Attendingdoctorv2 = doc.createElement("PV1.7.3");
			Attendingdoctor.appendChild(Attendingdoctorv2);
			
			Element Attendingdoctorv3 = doc.createElement("PV1.7.4");
			Attendingdoctor.appendChild(Attendingdoctorv3);
			
			Element Referringdoctor = doc.createElement("PV1.8");
			pv1.appendChild(Referringdoctor);
			
			/*Element Referringdoctorv = doc.createElement("PV1.8.1");//Dynamic
			if(episode.getEpisodeDetailsTbl()!=null && episode.getEpisodeDetailsTbl().getRefDoctor()!=null){
				Referringdoctorv.appendChild(doc.createTextNode(episode.getEpisodeDetailsTbl().getRefDoctor()));
			}else{
				Referringdoctorv.appendChild(doc.createTextNode(""));
			}
			Referringdoctor.appendChild(Referringdoctorv);*/


			Element Consultingdoctor = doc.createElement("PV1.9");
			pv1.appendChild(Consultingdoctor);
			
			Element Hospitalservice = doc.createElement("PV1.10");
			pv1.appendChild(Hospitalservice);


			/*Element Hospitalservicev = doc.createElement("PV1.10.1");
			Hospitalservicev.appendChild(doc.createTextNode("y"));
			Hospitalservice.appendChild(Hospitalservicev);*/

			Element Temporarylocation = doc.createElement("PV1.11");
			pv1.appendChild(Temporarylocation);

			Element Preadmittestindicator = doc.createElement("PV1.12");
			pv1.appendChild(Preadmittestindicator);

			Element Readmissionindicator = doc.createElement("PV1.13");
			pv1.appendChild(Readmissionindicator);

			Element Admitsource = doc.createElement("PV1.14");
			pv1.appendChild(Admitsource);

			Element Ambulatorystatus = doc.createElement("PV1.15");
			pv1.appendChild(Ambulatorystatus);
			/*Element structuredprocedurerisks = doc.createElement("PV1.15.1");
			structuredprocedurerisks.appendChild(doc.createTextNode("secure"));
			Ambulatorystatus.appendChild(structuredprocedurerisks);*/
			
			Element VIPindicator = doc.createElement("PV1.16");
			pv1.appendChild(VIPindicator);

			Element Admittingdoctor = doc.createElement("PV1.17");
			pv1.appendChild(Admittingdoctor);

			/*Element AdmittingdoctorID = doc.createElement("PV1.17.1");//Not Required For Out patient(CP0026)
			AdmittingdoctorID.appendChild(doc.createTextNode(""));
			Admittingdoctor.appendChild(AdmittingdoctorID);

			Element AdmittingdoctorName = doc.createElement("PV1.17.2");//NA(srikanth)
			AdmittingdoctorName.appendChild(doc.createTextNode(""));
			Admittingdoctor.appendChild(AdmittingdoctorName);	*/
		
			Element Patienttype = doc.createElement("PV1.18");
			pv1.appendChild(Patienttype);

			Element Visitnumber = doc.createElement("PV1.19");
			pv1.appendChild(Visitnumber);
			
			Element Visitnumberv = doc.createElement("PV1.19.1");//Encounter/Episode Id
			if(episode.getEpisodeDetailsTbl()!=null && episode.getEpisodeDetailsTbl().getEpisodeId()!=null){
				Visitnumberv.appendChild(doc.createTextNode(episode.getEpisodeDetailsTbl().getEpisodeId()));
			}else{
				Visitnumberv.appendChild(doc.createTextNode(""));//lngth:20//
			}
			Visitnumber.appendChild(Visitnumberv);

			Element Financialclass = doc.createElement("PV1.20");
			pv1.appendChild(Financialclass);
			/*Element Financialclassv = doc.createElement("PV1.20.1");
			Financialclassv.appendChild(doc.createTextNode("INSU"));
			Financialclass.appendChild(Financialclassv);*/

			/*Element Chargepriceindicator = doc.createElement("Chargepriceindicator");
			pv1.appendChild(Chargepriceindicator);*/

			/*Element Courtesycode = doc.createElement("PV1.21");
			pv1.appendChild(Courtesycode);

			Element Creditrating = doc.createElement("PV1.22");
			pv1.appendChild(Creditrating);

			Element Contractcode = doc.createElement("PV1.23");
			pv1.appendChild(Contractcode);

			Element Contracteffectivedate = doc.createElement("PV1.24");
			pv1.appendChild(Contracteffectivedate);

			Element Contractamount= doc.createElement("PV1.25");
			pv1.appendChild(Contractamount);

			Element Contractperiod = doc.createElement("PV1.26");
			pv1.appendChild(Contractperiod);

			Element Interestcode = doc.createElement("PV1.27");
			pv1.appendChild(Interestcode);
			Element Transfertobaddebtcode = doc.createElement("PV1.28");
			pv1.appendChild(Transfertobaddebtcode);
			Element Transfertobaddebtdate = doc.createElement("PV1.29");
			pv1.appendChild(Transfertobaddebtdate);
		
		
			Element Baddebtagencycode = doc.createElement("PV1.30");
			pv1.appendChild(Baddebtagencycode);
				
			Element Baddebttransferamount = doc.createElement("PV1.31");
			pv1.appendChild(Baddebttransferamount);
				
				
				
			Element Baddebtrecoveryamount = doc.createElement("PV1.32");
			pv1.appendChild(Baddebtrecoveryamount);
				
			Element Deleteaccountindicator = doc.createElement("PV1.33");
			pv1.appendChild(Deleteaccountindicator);
				
			Element Deleteaccountdate = doc.createElement("PV1.34");
			pv1.appendChild(Deleteaccountdate);
			
			Element Dischargedisposition = doc.createElement("PV1.35");
			pv1.appendChild(Dischargedisposition);
			
			Element Dischargedtolocation= doc.createElement("PV1.36");
			pv1.appendChild(Dischargedtolocation);
			
			Element Diettype = doc.createElement("PV1.37");//Discharge Location
			pv1.appendChild(Diettype);
			Element Diettypev = doc.createElement("PV1.37.1");
			Diettypev.appendChild(doc.createTextNode("CH"));
			Diettype.appendChild(Diettypev);
			

			Element Servicingfacility= doc.createElement("PV1.38");//Diet Element...
			pv1.appendChild(Servicingfacility);
			Element Servicingfacilityv = doc.createElement("PV1.38.1");
			Servicingfacilityv.appendChild(doc.createTextNode(""));//(CH)
			Servicingfacility.appendChild(Servicingfacilityv);
			
			
			Element Bedstatus = doc.createElement("PV1.39");
			pv1.appendChild(Bedstatus);
			
			Element Accountstatus = doc.createElement("PV1.40");
			pv1.appendChild(Accountstatus);
			
			Element Priortemporarylocation = doc.createElement("PV1.41");
			pv1.appendChild(Priortemporarylocation);
			
			Element temp = doc.createElement("PV1.42");
			pv1.appendChild(temp);
			
			Element temp1 = doc.createElement("PV1.43");
			pv1.appendChild(temp1);
			
			Element Admitdatetime= doc.createElement("PV1.44");
			pv1.appendChild(Admitdatetime);
			Element Admitdatetimev = doc.createElement("PV1.44.1");
			Admitdatetimev.appendChild(doc.createTextNode(""));//dynamic//NA for Out Patient
			Admitdatetime.appendChild(Admitdatetimev);
			
			
			Element Dischargedatetime = doc.createElement("PV1.45");
			pv1.appendChild(Dischargedatetime );
			
			Element Dischargedatetime1 = doc.createElement("PV1.45.1");
			Dischargedatetime1.appendChild(doc.createTextNode(""));//lngth:20 //Not required(1990834)
			Dischargedatetime .appendChild(Dischargedatetime1);*/
			
			
			//Element Dischargedatetime= doc.createElement("PV1.45");
			//pv1.appendChild(Dischargedatetime);
			
			/*Element Dischargedatetimev = doc.createElement("PV1.45.1");
			Dischargedatetimev.appendChild(doc.createTextNode(""));//dynamic//NA for out Patient
			Dischargedatetime.appendChild(Dischargedatetimev);*/
			//================================New Changes=======================================================
			int i =1;
			if(testList!=null && testList.size()>0){
				Iterator finalIT = testList.iterator();
				while (finalIT.hasNext()) {//For number of tests
					PanelGroupTestVo vo 	=	(PanelGroupTestVo) finalIT.next();
					ArrayList paramList	=	util.getTestParametersList(vo.getTestId());
					
					Iterator it			=	paramList.iterator();
					while(it.hasNext()){//For number of param in each test
						AssignParametersTbl paramBean	=	(AssignParametersTbl)it.next();
						
						Element ORC = doc.createElement("ORC");
						HL7Message.appendChild(ORC);

						Element Ordercontrol= doc.createElement("ORC.1");
						ORC.appendChild(Ordercontrol);
						
						Element ORDERCODE = doc.createElement("ORC.1.1");
						ORDERCODE.appendChild(doc.createTextNode("NW"));
						Ordercontrol.appendChild(ORDERCODE);
						
						
						Element Placerordernumber = doc.createElement("ORC.2");
						ORC.appendChild(Placerordernumber);
						
						Element Placerordernumberv = doc.createElement("ORC.2.1");//RDB+service render Id
						if(episode.getServiceRenderedId()!=null){
							String orderNo	=	"RDB"+episode.getServiceRenderedId();
							Placerordernumberv.appendChild(doc.createTextNode(orderNo));//dynamic lnth:HIS orderid//
						}else{
							Placerordernumberv.appendChild(doc.createTextNode(""));//dynamic lnth:HIS orderid//
						}
						Placerordernumber.appendChild(Placerordernumberv);
						
						Element Placerordernumberv1 = doc.createElement("ORC.2.2");//Order Id
						if(episode.getOrderId()!=null){
							String orderNo1	=	episode.getOrderId();
							Placerordernumberv1.appendChild(doc.createTextNode(orderNo1));
						}else{
							Placerordernumberv1.appendChild(doc.createTextNode(""));
						}
						Placerordernumber.appendChild(Placerordernumberv1);
						
						Element Fillerordernumber= doc.createElement("ORC.3");//Panel
						ORC.appendChild(Fillerordernumber);
						
						Element panelId= doc.createElement("ORC.3.1");
						if(vo.getPanelId()!=null && !vo.getPanelId().equals("")){
							panelId.appendChild(doc.createTextNode(vo.getPanelId()));
						}else{
							panelId.appendChild(doc.createTextNode(""));
						}
						Fillerordernumber.appendChild(panelId);
						
						Element panelDesc= doc.createElement("ORC.3.2");
						if(vo.getPanelName()!=null && !vo.getPanelName().equals("")){
							panelDesc.appendChild(doc.createTextNode(vo.getPanelName()));
						}else{
							panelDesc.appendChild(doc.createTextNode(""));
						}
						Fillerordernumber.appendChild(panelDesc);
						
						
						Element Placergroupnumber= doc.createElement("ORC.4");//Test Group
						ORC.appendChild(Placergroupnumber);
						
						Element testGrpId= doc.createElement("ORC.4.1");
						if(vo.getGroupId()!=null && !vo.getGroupId().equals("")){
							testGrpId.appendChild(doc.createTextNode(vo.getGroupId()));
						}else{
							testGrpId.appendChild(doc.createTextNode(""));
						}
						Placergroupnumber.appendChild(testGrpId);
						
						Element testGrpDesc= doc.createElement("ORC.4.2");
						if(vo.getGroupName()!=null && !vo.getGroupName().equals("")){
							testGrpDesc.appendChild(doc.createTextNode(vo.getGroupName()));
						}else{
							testGrpDesc.appendChild(doc.createTextNode(""));
						}
						Placergroupnumber.appendChild(testGrpDesc);
						
						Element Orderstatus= doc.createElement("ORC.5");//Ordered Service Id and Name
						ORC.appendChild(Orderstatus);
						
						Element serviceId= doc.createElement("ORC.5.1");
						if(vo.getPanelId()!=null && !vo.getPanelId().equals("")){
							serviceId.appendChild(doc.createTextNode(vo.getPanelId()));
						}else if(vo.getGroupId()!=null && !vo.getGroupId().equals("")){
							serviceId.appendChild(doc.createTextNode(vo.getGroupId()));
						}else if(vo.getTestId()!=null && !vo.getTestId().equals("")){
							serviceId.appendChild(doc.createTextNode(vo.getTestId()));
						}else{
							serviceId.appendChild(doc.createTextNode(""));
						}
						Orderstatus.appendChild(serviceId);
						
						Element serviceDesc= doc.createElement("ORC.5.2");
						if(vo.getPanelName()!=null && !vo.getPanelName().equals("")){
							serviceDesc.appendChild(doc.createTextNode(vo.getPanelName()));
						}else if(vo.getGroupName()!=null && !vo.getGroupName().equals("")){
							serviceDesc.appendChild(doc.createTextNode(vo.getGroupName()));
						}else if(vo.getTestName()!=null && !vo.getTestName().equals("")){
							serviceDesc.appendChild(doc.createTextNode(vo.getTestName()));
						}else{
							serviceDesc.appendChild(doc.createTextNode(""));
						}
						Orderstatus.appendChild(serviceDesc);
						
						Element Responseflag= doc.createElement("ORC.6");
						ORC.appendChild(Responseflag);
						/*Element Responseflagv = doc.createElement("ORC.6.1");
						Responseflagv.appendChild(doc.createTextNode("D"));
						Responseflag.appendChild(Responseflagv);*/
						
						Element Quantitytiming= doc.createElement("ORC.7");
						ORC.appendChild(Quantitytiming);
						
						/*Element Quantitytiming1= doc.createElement("ORC.7.1");
						Quantitytiming.appendChild(Quantitytiming1);
						
						Element Quantitytiming2= doc.createElement("ORC.7.2");
						Quantitytiming.appendChild(Quantitytiming2);
						
						Element Quantitytiming3= doc.createElement("ORC.7.3");
						Quantitytiming.appendChild(Quantitytiming3);
						
						Element Desiredappointmentdate = doc.createElement("ORC.7.4");
						Desiredappointmentdate.appendChild(doc.createTextNode(""));//dynamic//NA(20140212105500)
						Quantitytiming.appendChild(Desiredappointmentdate);
										
						Element Quantitytiming5= doc.createElement("ORC.7.5");
						Quantitytiming.appendChild(Quantitytiming5);
						
						Element Priority = doc.createElement("ORC.7.6");
						Priority.appendChild(doc.createTextNode("R"));//dynamic//((1)S-Stat ,U-Urgent,(0)R-Routine)
						Quantitytiming.appendChild(Priority);*/

						Element Parent= doc.createElement("ORC.8");
						ORC.appendChild(Parent);

						
						Element Datetimeoftransaction= doc.createElement("ORC.9");
						ORC.appendChild(Datetimeoftransaction);
						Element Datetimeoftransactionv = doc.createElement("ORC.9.1");
						if(episode.getGeneratedDate()!=null){
							Datetimeoftransactionv.appendChild(doc.createTextNode(sdf1.format(currDate)));//dynamic//epi genrtd date(20140212095500)
						}else{
							Datetimeoftransactionv.appendChild(doc.createTextNode(""));
						}
						Datetimeoftransaction.appendChild(Datetimeoftransactionv);
						
						Element Enteredby= doc.createElement("ORC.10");
						ORC.appendChild(Enteredby);
						
						Element Enteredbyv = doc.createElement("ORC.10.1");
						Enteredby.appendChild(Enteredbyv);
						
						Element Enteredbyv1 = doc.createElement("ORC.10.2");
						Enteredby.appendChild(Enteredbyv1);
						
						/*Element Verifiedby= doc.createElement("ORC.11");
						ORC.appendChild(Verifiedby);
						
						
						Element Orderingprovider= doc.createElement("ORC.12");
						ORC.appendChild(Orderingprovider);
						
						Element StaffIDoftherequestor = doc.createElement("ORC.12.1");//Attending Dr Id
						if(episode.getEpisodeDetailsTbl()!=null && episode.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null && episode.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmpCode()!=null){
							StaffIDoftherequestor.appendChild(doc.createTextNode(episode.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmpCode().toString()));
						}else{
							if(episode.getEpisodeDetailsTbl().getEpisodeType()!=null && episode.getEpisodeDetailsTbl().getEpisodeType().equalsIgnoreCase("diag") && episode.getEpisodeDetailsTbl().getMasterReferralSourceTbl()!=null){
								StaffIDoftherequestor.appendChild(doc.createTextNode(episode.getEpisodeDetailsTbl().getMasterReferralSourceTbl().getReferralSourceId().toString()));
							}else{
								StaffIDoftherequestor.appendChild(doc.createTextNode(""));
							}
						}
						Orderingprovider.appendChild(StaffIDoftherequestor);
						
						Element familyname = doc.createElement("ORC.12.2");//Na
						if(episode.getEpisodeDetailsTbl()!=null && episode.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null && episode.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()!=null){
							familyname.appendChild(doc.createTextNode(episode.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName().toString()));
						}else{
							familyname.appendChild(doc.createTextNode(""));
						}
						//familyname.appendChild(doc.createTextNode(""));//dynamic//
						Orderingprovider.appendChild(familyname);
						
						Element Entererslocation= doc.createElement("ORC.13");
						ORC.appendChild(Entererslocation);
						
						Element Callbackphonenumber= doc.createElement("ORC.14");
						ORC.appendChild(Callbackphonenumber);
						
						
						Element Ordereffectivedatetime= doc.createElement("ORC.15");
						ORC.appendChild(Ordereffectivedatetime);
						
						Element Ordercontrolcodereason= doc.createElement("ORC.16");
						ORC.appendChild(Ordercontrolcodereason);
						Element Ordercontrolcodereasonv = doc.createElement("ORC.16.1");
						if(episode.getReasonForProcedures()!=null){
							Ordercontrolcodereasonv.appendChild(doc.createTextNode(episode.getReasonForProcedures()));//dynamic//Reasn for procedure
						}else{
							Ordercontrolcodereasonv.appendChild(doc.createTextNode(""));
						}
						Ordercontrolcodereason.appendChild(Ordercontrolcodereasonv);
						
						
						Element Enteringorganization= doc.createElement("ORC.17");
						ORC.appendChild(Enteringorganization);
						Element Enteringorganizationv = doc.createElement("ORC.17.1");
						Enteringorganizationv.appendChild(doc.createTextNode("CH"));
						Enteringorganization.appendChild(Enteringorganizationv);
						
						Element Enteringdevice= doc.createElement("ORC.18");
						ORC.appendChild(Enteringdevice);
						Element Enteringdevicev = doc.createElement("ORC.18.1");
						Enteringdevicev.appendChild(doc.createTextNode("CHL-TRAIN-02"));
						Enteringdevice.appendChild(Enteringdevicev);*/
						

						Element OBR = doc.createElement("OBR");
						HL7Message.appendChild(OBR);

						Element SetIDobservationrequest= doc.createElement("OBR.1");
						OBR.appendChild(SetIDobservationrequest);
						Element SetIDobservationrequestv = doc.createElement("OBR.1.1");
						SetIDobservationrequestv.appendChild(doc.createTextNode(String.valueOf(i++)));//sequence
						SetIDobservationrequest.appendChild(SetIDobservationrequestv);

						Element Placeordernumber= doc.createElement("OBR.2");
						if(episode.getPriority()!=null && 1==(byte)episode.getPriority()){
							Placeordernumber.appendChild(doc.createTextNode("High"));
						}else{
							Placeordernumber.appendChild(doc.createTextNode("Low"));
						}
						OBR.appendChild(Placeordernumber);
						
						
						/*Element HISprocedureID = doc.createElement("OBR.2.1");//RDB+service renderId
						if(episode.getServiceRenderedId()!=null){
							String orderNo	=	"RDB"+episode.getServiceRenderedId();
							HISprocedureID.appendChild(doc.createTextNode(orderNo));
						}else{
							HISprocedureID.appendChild(doc.createTextNode(""));
						}
						Placeordernumber.appendChild(HISprocedureID);*/
						
														
						Element Filleordernumber= doc.createElement("OBR.3");//Specimen desc
						if(episode.getMsMatServiceHeaderSpTbl()!=null && episode.getMsMatServiceHeaderSpTbl().getMasterSpecimenSpTbl()!=null && episode.getMsMatServiceHeaderSpTbl().getMasterSpecimenSpTbl().getSpecimenSpDesc()!=null){
							Filleordernumber.appendChild(doc.createTextNode(episode.getMsMatServiceHeaderSpTbl().getMasterSpecimenSpTbl().getSpecimenSpDesc()));//dynamic lnth:HIS orderid//
						}else{
							Filleordernumber.appendChild(doc.createTextNode(""));//dynamic lnth:HIS orderid//
						}
						OBR.appendChild(Filleordernumber);
						
						
						Element UniversalserviceID= doc.createElement("OBR.4");//Test
						OBR.appendChild(UniversalserviceID);
						
						Element Procedurecode = doc.createElement("OBR.4.1");//Test Id
						if(vo.getTestId()!=null && !vo.getTestId().equals("")){
							Procedurecode.appendChild(doc.createTextNode(vo.getTestId()));
						}else{
							Procedurecode.appendChild(doc.createTextNode(""));
						}
						UniversalserviceID.appendChild(Procedurecode);
						
						Element Proceduredescription = doc.createElement("OBR.4.2");//Test Name
						if(vo.getTestName()!=null && !vo.getTestName().equals("")){
							Proceduredescription.appendChild(doc.createTextNode(vo.getTestName()));//dynamic
						}else{
							Proceduredescription.appendChild(doc.createTextNode(""));
						}
						UniversalserviceID.appendChild(Proceduredescription);
						
						Element paramId = doc.createElement("OBR.4.3");//test param id
						if(paramBean!=null && paramBean.getMasterTestParametersTbl()!=null && paramBean.getMasterTestParametersTbl().getTestParamId()!=null){
							paramId.appendChild(doc.createTextNode(paramBean.getMasterTestParametersTbl().getTestParamId().toString()));//dynamic
						}else{
							paramId.appendChild(doc.createTextNode(""));
						}
						UniversalserviceID.appendChild(paramId);
						
						Element paramDesc	= doc.createElement("OBR.4.4");//test param desc
						if(paramBean!=null && paramBean.getMasterTestParametersTbl()!=null && paramBean.getMasterTestParametersTbl().getParameterLongDesc()!=null){
							paramDesc.appendChild(doc.createTextNode(paramBean.getMasterTestParametersTbl().getParameterLongDesc()));//dynamic
						}else{
							paramDesc.appendChild(doc.createTextNode(""));
						}
						UniversalserviceID.appendChild(paramDesc);
						
						Element sequenceNumber= doc.createElement("OBR.5");//Sequence Number of test
						if(vo.getSequenceNo()!=null && !vo.getSequenceNo().equals("")){
							sequenceNumber.appendChild(doc.createTextNode(vo.getSequenceNo()));//dynamic lnth:HIS orderid//
						}else{
							sequenceNumber.appendChild(doc.createTextNode(""));
						}
						OBR.appendChild(sequenceNumber);
					}
				}
			}
			
			
			
			
			
			/*Element Priority5= doc.createElement("OBR.5");
			OBR.appendChild(Priority5);
							
			Element Requesteddatetime= doc.createElement("OBR.6");
			OBR.appendChild(Requesteddatetime);	
			
			Element Requesteddatetimev = doc.createElement("OBR.6.1");
			Requesteddatetimev.appendChild(doc.createTextNode(sdf1.format(currDate)));//dynamic//Empty(20140211218000)
			Requesteddatetime.appendChild(Requesteddatetimev);
			
			
			
			Element observationdatetime= doc.createElement("OBR.7");
			OBR.appendChild(observationdatetime);	
			
			Element observationdatetimev = doc.createElement("OBR.7.1");
			observationdatetimev.appendChild(doc.createTextNode(sdf1.format(currDate)));//dynamic//empty(20140211218000)
			observationdatetime.appendChild(observationdatetimev);
			
			
			
			Element observationenddatetime= doc.createElement("OBR.8");
			OBR.appendChild(observationenddatetime);
			
			Element Collectionvolume= doc.createElement("OBR.9");
			OBR.appendChild(Collectionvolume);
			
			Element Collectoridentifier= doc.createElement("OBR.10");
			OBR.appendChild(Collectoridentifier);
			
			
			Element Specimenactioncode= doc.createElement("OBR.11");
			OBR.appendChild(Specimenactioncode);
			
			Element Dangercode= doc.createElement("OBR.12");
			OBR.appendChild(Dangercode);	
			
			Element RISKS = doc.createElement("OBR.12.1");
			if(episode.getRemarks()!=null){
				RISKS.appendChild(doc.createTextNode(episode.getRemarks()));//dynamic//remarks
			}else{
				RISKS.appendChild(doc.createTextNode(""));
			}
			Dangercode.appendChild(RISKS);
			
			
			Element Relevantclinicalinformation= doc.createElement("OBR.13");
			OBR.appendChild(Relevantclinicalinformation);	
			Element suspecteddiagnosis = doc.createElement("OBR.13.1");
			suspecteddiagnosis.appendChild(doc.createTextNode(""));//dynamic//empty(Positive)
			Relevantclinicalinformation.appendChild(suspecteddiagnosis);
			
			
			Element Specimenreceiveddatetime= doc.createElement("OBR.14");
			OBR.appendChild(Specimenreceiveddatetime);
			
			Element Specimensource= doc.createElement("OBR.15");
			OBR.appendChild(Specimensource);
			
			Element Orderingprovider1= doc.createElement("OBR.16");
			OBR.appendChild(Orderingprovider1);
			
			Element Ordercallbackphonenumber= doc.createElement("OBR.17");
			OBR.appendChild(Ordercallbackphonenumber);
			
			Element Placerfield1= doc.createElement("OBR.18");
			OBR.appendChild(Placerfield1);
			
			Element Placerfield2= doc.createElement("OBR.19");
			OBR.appendChild(Placerfield2);
			
			Element Fillerfield1= doc.createElement("OBR.20");
			OBR.appendChild(Fillerfield1);
			
			Element Fillerfield2= doc.createElement("OBR.21");
			OBR.appendChild(Fillerfield2);
			
			Element Resultsreport= doc.createElement("OBR.22");
			OBR.appendChild(Resultsreport);
			
			Element Chargetopractice= doc.createElement("OBR.23");
			OBR.appendChild(Chargetopractice);
			
			Element DiagnosticservicesectionID= doc.createElement("OBR.24");
			OBR.appendChild(DiagnosticservicesectionID);
			
			Element Resultstatus= doc.createElement("OBR.25");
			OBR.appendChild(Resultstatus);
			
			Element Parentresult= doc.createElement("OBR.26");
			OBR.appendChild(Parentresult);
			
			Element Quantityortiming= doc.createElement("OBR.27");//dynamic//empty
			OBR.appendChild(Quantityortiming);*/
				
			// write the content into xml file
			TransformerFactory transformerFactory = TransformerFactory.newInstance();
			Transformer transformer = transformerFactory.newTransformer();
			transformer.setOutputProperty(OutputKeys.INDENT, "yes");
			//transformer.setOutputProperty(OutputKeys.METHOD, "xml");
			transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "4");
			DOMSource source = new DOMSource(doc);
			
			
			
			String path1			=	System.getProperty("java.io.tmpdir");//Getting System Temp Folder Location
			String uploadFileName	=	"LAB".concat(sdf2.format(currDate).concat(".txt"));//cuurdate.txt
			StreamResult result 	= new StreamResult(new File(path1,uploadFileName));

			transformer.transform(source, result);
			
			/*
			 * Transfer To FTP Sender Folder
			 */
			FTPClient client = new FTPClient();
			FileInputStream fis = null;
			try {
				String ipAddress	=	util.getPropertyValueByPropertyFileAndPropertyName("mirthProperties.properties","ftpURL");
	        	String userName		=	util.getPropertyValueByPropertyFileAndPropertyName("mirthProperties.properties","userName");
	        	String password		=	util.getPropertyValueByPropertyFileAndPropertyName("mirthProperties.properties","ftpPassword");
	            
	        	client.connect(ipAddress);//FTP URL
	            boolean login	=	client.login(userName, password);//FTP loginId,Password
	            if(login){
					
					//
					// Create an InputStream of the file to be uploaded
					//
					String OS = System.getProperty("os.name", "generic").toLowerCase();
					String filePath="";
					if(OS.indexOf("nux") >= 0){
						filePath = System.getProperty("java.io.tmpdir")+"/"+uploadFileName;
					}else{
						filePath = System.getProperty("java.io.tmpdir")+uploadFileName;
					}
					
					fis = new FileInputStream(filePath);
					//
					// Store file to server
					//
					boolean uploaded	=	client.storeFile(uploadFileName, fis);
					if (uploaded) {  
						  
						fis.close();
						File del	=	new File(System.getProperty("java.io.tmpdir"),uploadFileName);
						boolean delFlag	=	del.delete();
						if(delFlag){
							
						}else{
							
						}
					} else {  
						  
					}
				}
				client.logout();
			} catch (IOException e) {
				e.printStackTrace();
			} finally {
				try {
					if (fis != null) {
						fis.close();
					}
					client.disconnect();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}

		 } catch (Exception pce) {
			pce.printStackTrace();
			log.error(pce);
		 } 
		 //return true;
	}
	
	public void getLabFilteredParamList(EpisodeServiceRenderedTbl ep){
		
		
		
		try{
			PackageGroupTestTbl 	ptgtVo	=	null;	
			
			//String orderedSerId	=	ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
			String mtposMaraVal	=	util.getIDFromDesc("materialServiceSpId", "mtposMara", "MsMatServiceHeaderSpTbl", ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId());
			 
			if(mtposMaraVal!=null && !mtposMaraVal.equals("")){
				if(mtposMaraVal.equalsIgnoreCase("ZLEI")){ //Panel
					//ArrayList panel	=	util.tableDetails("MasterTestPanelTbl", "msMatServiceHeaderSpTblByMaterialServicePanel.materialServiceSpId", ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId());
					ArrayList<MasterTestPanelTbl> panel	=	getTestPanelsActiveList(ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId());
					if(panel!=null && panel.size()>0){
						//panelFlag	=	true;
						Iterator panelIt	=	panel.iterator();
						while (panelIt.hasNext()) {
							MasterTestPanelTbl panelObj = (MasterTestPanelTbl) panelIt.next();
							if(panelObj.getMsMatServiceHeaderSpTblByMaterialServiceTest()!=null && panelObj.getMsMatServiceHeaderSpTblByMaterialServiceTest().getMtposMara()!=null && panelObj.getMsMatServiceHeaderSpTblByMaterialServiceTest().getMtposMara().equals("ZER1")){ //TestGroup
								String seq			=	"";
								if(panelObj.getRank()!=null && panelObj.getRank()>=0){
									seq				=	panelObj.getRank().toString();
								}
								//ArrayList grpList	=	util.tableDetails("MasterTestgroupTestTbl", "masterTestgroupTbl.msMatServiceHeaderSpTbl.materialServiceSpId", panelObj.getMsMatServiceHeaderSpTblByMaterialServiceTest().getMaterialServiceSpId());
								ArrayList grpList	=	(ArrayList<MasterTestgroupTestTbl>)getTestGroupActiveList(panelObj.getMsMatServiceHeaderSpTblByMaterialServiceTest().getMaterialServiceSpId());
								Iterator grpItr	=	grpList.iterator();
								while (grpItr.hasNext()) {
									MasterTestgroupTestTbl	grpTest	=	(MasterTestgroupTestTbl) grpItr.next();
									if(grpTest.getMasterTestTbl()!=null){
										ptgtVo	=	new PackageGroupTestTbl();
										ptgtVo.setMsMatServiceHeaderSpTblByMsPanelId(panelObj.getMsMatServiceHeaderSpTblByMaterialServicePanel());
										ptgtVo.setMsMatServiceHeaderSpTblByMsGroupId(grpTest.getMasterTestgroupTbl().getMsMatServiceHeaderSpTbl());
										ptgtVo.setMsMatServiceHeaderSpTblByMsTestId(grpTest.getMasterTestTbl().getMsMatServiceHeaderSpTbl());
										ptgtVo.setPatientDetailsTbl(ep.getPatientDetailsTbl());
										ptgtVo.setEpisodeDetailsTbl(ep.getEpisodeDetailsTbl());
										ptgtVo.setEpisodeServiceRenderedTbl(ep);
										ptgtVo.setOrderId(ep.getOrderId());
										ptgtVo.setSmpBarcodeId("0");
										if(grpTest.getMasterTestTbl()!=null && grpTest.getMasterTestTbl().getMasterContainerTypeTbl()!=null){
											ptgtVo.setMasterContainerTypeTbl(grpTest.getMasterTestTbl().getMasterContainerTypeTbl());
										}
										//ptgtVo.set(grpTest.getMasterTestTbl().getMsLaboratorySpTbl());
										if(grpTest.getMasterTestTbl()!=null && grpTest.getMasterTestTbl().getMsLaboratorySpTbl()!=null){
											ptgtVo.setMsLaboratorySpTbl(grpTest.getMasterTestTbl().getMsLaboratorySpTbl());
										}
										if(grpTest.getMasterTestTbl()!=null && grpTest.getMasterTestTbl().getVolumeRequired()!=null){
											ptgtVo.setVolumeRequired(grpTest.getMasterTestTbl().getVolumeRequired());
										}
										if(grpTest.getMasterTestTbl()!=null && grpTest.getMasterTestTbl().getMasterSampleTypeTbl()!=null){
											ptgtVo.setMasterSampleTypeTbl(grpTest.getMasterTestTbl().getMasterSampleTypeTbl());
											
										}
										if(grpTest.getRank()!=null && grpTest.getRank()>=0){
											if(!seq.equals("")){
												String seq1	="";
												if(grpTest.getRank()<=9  ){
													 seq1	=	seq+".0"+grpTest.getRank().toString();
												}else{
													 seq1	=	seq+"."+grpTest.getRank().toString();
												}
												ptgtVo.setRank(seq1);
											}
										}
										boolean isinserted = util.isRecordPresentInPackageGroupTestTbl(ptgtVo);
										if(!isinserted)
										 util.save(ptgtVo);
										
									}
								}
							}else{ //Tests
								ptgtVo	=	new PackageGroupTestTbl();
								ptgtVo.setMsMatServiceHeaderSpTblByMsPanelId(panelObj.getMsMatServiceHeaderSpTblByMaterialServicePanel());
								ptgtVo.setMsMatServiceHeaderSpTblByMsTestId(panelObj.getMsMatServiceHeaderSpTblByMaterialServiceTest());
								ptgtVo.setPatientDetailsTbl(ep.getPatientDetailsTbl());
								ptgtVo.setEpisodeDetailsTbl(ep.getEpisodeDetailsTbl());
								ptgtVo.setEpisodeServiceRenderedTbl(ep);
								ptgtVo.setSmpBarcodeId("0");
								ptgtVo.setOrderId(ep.getOrderId());
								ArrayList<MasterTestTbl> grpList2	=	(ArrayList<MasterTestTbl>)util.tableDetailsList("MasterTestTbl", "msMatServiceHeaderSpTbl.materialServiceSpId", panelObj.getMsMatServiceHeaderSpTblByMaterialServiceTest().getMaterialServiceSpId(),"","","","");
								
								if(grpList2!=null && grpList2.size()>0){
									Iterator<MasterTestTbl> iii	=	grpList2.iterator();
									while(iii.hasNext()){
										MasterTestTbl	mtt=	(MasterTestTbl)iii.next();
										if(mtt.getMsMatServiceHeaderSpTbl()!=null){
											ptgtVo.setMsMatServiceHeaderSpTblByMsTestId(mtt.getMsMatServiceHeaderSpTbl());
										}
										if(mtt.getMasterContainerTypeTbl()!=null){
											ptgtVo.setMasterContainerTypeTbl(mtt.getMasterContainerTypeTbl());
										}
										if(mtt.getVolumeRequired()!=null){
											ptgtVo.setVolumeRequired(mtt.getVolumeRequired().toString());
										}
										if(mtt.getMasterSampleTypeTbl()!=null){
											ptgtVo.setMasterSampleTypeTbl(mtt.getMasterSampleTypeTbl());
										}
										if(mtt.getMsLaboratorySpTbl()!=null){
											ptgtVo.setMsLaboratorySpTbl(mtt.getMsLaboratorySpTbl());
										}
										if(panelObj.getRank()!=null && panelObj.getRank()>=0){
											ptgtVo.setRank(panelObj.getRank().toString());
										}
									}
								}
								boolean isinserted = util.isRecordPresentInPackageGroupTestTbl(ptgtVo);
								if(!isinserted)
								util.save(ptgtVo);
								
							}
						}
					}
					
				}else if(mtposMaraVal.equalsIgnoreCase("ZER1")){
					//ArrayList grpList	=	util.tableDetails("MasterTestgroupTestTbl", "masterTestgroupTbl.msMatServiceHeaderSpTbl.materialServiceSpId",  ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId());
					ArrayList grpList	=	(ArrayList<MasterTestgroupTestTbl>)getTestGroupActiveList(ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId());
					 
					
					Iterator grpItr	=	grpList.iterator();
					while (grpItr.hasNext()) {
						MasterTestgroupTestTbl	grpTest	=	(MasterTestgroupTestTbl) grpItr.next();
						if(grpTest.getMasterTestTbl()!=null){
							ptgtVo	=	new PackageGroupTestTbl();
							ptgtVo.setMsMatServiceHeaderSpTblByMsGroupId(grpTest.getMasterTestgroupTbl().getMsMatServiceHeaderSpTbl());
							
							ptgtVo.setMsMatServiceHeaderSpTblByMsTestId(grpTest.getMasterTestTbl().getMsMatServiceHeaderSpTbl());
							ptgtVo.setPatientDetailsTbl(ep.getPatientDetailsTbl());
							ptgtVo.setEpisodeDetailsTbl(ep.getEpisodeDetailsTbl());
							ptgtVo.setEpisodeServiceRenderedTbl(ep);
							ptgtVo.setSmpBarcodeId("0");
							ptgtVo.setOrderId(ep.getOrderId());
							if(grpTest.getMasterTestTbl()!=null && grpTest.getMasterTestTbl().getMasterContainerTypeTbl()!=null){
								ptgtVo.setMasterContainerTypeTbl(grpTest.getMasterTestTbl().getMasterContainerTypeTbl());
							}
							//ptgtVo.set(grpTest.getMasterTestTbl().getMsLaboratorySpTbl());
							if(grpTest.getMasterTestTbl()!=null && grpTest.getMasterTestTbl().getMsLaboratorySpTbl()!=null){
								ptgtVo.setMsLaboratorySpTbl(grpTest.getMasterTestTbl().getMsLaboratorySpTbl());
							}
							if(grpTest.getMasterTestTbl()!=null && grpTest.getMasterTestTbl().getVolumeRequired()!=null){
								ptgtVo.setVolumeRequired(grpTest.getMasterTestTbl().getVolumeRequired());
							}
							if(grpTest.getMasterTestTbl()!=null && grpTest.getMasterTestTbl().getMasterSampleTypeTbl()!=null){
								ptgtVo.setMasterSampleTypeTbl(grpTest.getMasterTestTbl().getMasterSampleTypeTbl());
							}
							if(grpTest.getRank()!=null && grpTest.getRank()>=0){
								ptgtVo.setRank(grpTest.getRank().toString());
							}
							boolean isinserted = util.isRecordPresentInPackageGroupTestTbl(ptgtVo);
							if(!isinserted)
							util.save(ptgtVo);
							
						}
					}
				}else{
					//test	=	true;
					ptgtVo	=	new PackageGroupTestTbl();
					ptgtVo.setMsMatServiceHeaderSpTblByMsTestId(ep.getMsMatServiceHeaderSpTbl());
					ptgtVo.setPatientDetailsTbl(ep.getPatientDetailsTbl());
					ptgtVo.setEpisodeDetailsTbl(ep.getEpisodeDetailsTbl());
					ptgtVo.setEpisodeServiceRenderedTbl(ep);
					ptgtVo.setSmpBarcodeId("0");
					ptgtVo.setOrderId(ep.getOrderId());
					ArrayList<MasterTestTbl> grpList2	=	(ArrayList<MasterTestTbl>)util.tableDetailsList("MasterTestTbl", "msMatServiceHeaderSpTbl.materialServiceSpId", ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId(),"","","","");
					
					if(grpList2!=null && grpList2.size()>0){
						Iterator<MasterTestTbl> iii	=	grpList2.iterator();
						while(iii.hasNext()){
							MasterTestTbl	mtt=	(MasterTestTbl)iii.next();
							if(mtt.getMsMatServiceHeaderSpTbl()!=null){
								ptgtVo.setMsMatServiceHeaderSpTblByMsTestId(mtt.getMsMatServiceHeaderSpTbl());
							}
							if(mtt.getMasterContainerTypeTbl()!=null){
								ptgtVo.setMasterContainerTypeTbl(mtt.getMasterContainerTypeTbl());
							}
							if(mtt.getVolumeRequired()!=null){
								ptgtVo.setVolumeRequired(mtt.getVolumeRequired().toString());
							}
							if(mtt.getMasterSampleTypeTbl()!=null){
								ptgtVo.setMasterSampleTypeTbl(mtt.getMasterSampleTypeTbl());
							}
							if(mtt.getMsLaboratorySpTbl()!=null){
								ptgtVo.setMsLaboratorySpTbl(mtt.getMsLaboratorySpTbl());
							}
							ptgtVo.setRank("1");
						}
					}
					boolean isinserted = util.isRecordPresentInPackageGroupTestTbl(ptgtVo);
					if(!isinserted)
					util.save(ptgtVo);
					
				}
				
			}
		}catch(Exception e){
			e.printStackTrace();
			log.error(e);
		}
	}
	//Clinical Xml
	public void createLaboratoryXMLFileForIpd(EpisodeServiceRenderedTbl episode,ArrayList testList) {
		
		
		Date currDate	=	new Date();
		SimpleDateFormat sdf	=	new SimpleDateFormat("yyyyMMdd");
		SimpleDateFormat sdf1	=	new SimpleDateFormat("yyyyMMddHHmmss");
		SimpleDateFormat sdf2	=	new SimpleDateFormat("yyyyMMdd-HHmmssSSS");
		
		try {
			DocumentBuilderFactory docFactory = DocumentBuilderFactory.newInstance();
			DocumentBuilder docBuilder = docFactory.newDocumentBuilder();
		
			Document doc = docBuilder.newDocument();
			Element HL7Message= doc.createElement("HL7Message");
			doc.appendChild(HL7Message);
			
			Element MSH = doc.createElement("MSH");
			HL7Message.appendChild(MSH);
			
			Element Fieldsaperator = doc.createElement("MSH.1");
			Fieldsaperator.appendChild(doc.createTextNode("|"));
			MSH.appendChild(Fieldsaperator);

		
			Element Encodingcharacters = doc.createElement("MSH.2");
			Encodingcharacters.appendChild(doc.createTextNode("^~\\&"));//Anil
			MSH.appendChild(Encodingcharacters);
	 
			Element SendingApplications = doc.createElement("MSH.3");
			MSH.appendChild(SendingApplications);
		
			Element SendingApplication = doc.createElement("MSH.3.1");
			SendingApplication.appendChild(doc.createTextNode("CGSL-NueraHMIS"));
			SendingApplications.appendChild(SendingApplication);
	 
			
			Element SendingFacilities = doc.createElement("MSH.4");
			MSH.appendChild(SendingFacilities);

			/*Element SendingFacility = doc.createElement("MSH.4.1");
			SendingFacility.appendChild(doc.createTextNode("CH"));
			SendingFacilities.appendChild(SendingFacility);*/
			
			Element RecivingApplications = doc.createElement("MSH.5");
			MSH.appendChild(RecivingApplications);
	 
			Element RecivingApplication = doc.createElement("MSH.5.1");
			RecivingApplication.appendChild(doc.createTextNode("MEDIINTER"));
			RecivingApplications.appendChild(RecivingApplication);
			
			Element RecivingFacilities= doc.createElement("MSH.6");
			MSH.appendChild(RecivingFacilities);
			
			Element RecivingFacility = doc.createElement("MSH.6.1");
			RecivingFacility.appendChild(doc.createTextNode(""));
			RecivingFacilities.appendChild(RecivingFacility);
			
			Element Dateandtimeofmessage= doc.createElement("MSH.7");
			MSH.appendChild(Dateandtimeofmessage);
			
			Element Datetimeofmessage = doc.createElement("MSH.7.1");
			Datetimeofmessage.appendChild(doc.createTextNode(sdf1.format(currDate)));//dynamic //
			Dateandtimeofmessage.appendChild(Datetimeofmessage);
			
			Element security = doc.createElement("MSH.8");
			MSH.appendChild(security);
			
			Element MessageType = doc.createElement("MSH.9");
			MSH.appendChild(MessageType);
		
			Element Type = doc.createElement("MSH.9.1");
			Type.appendChild(doc.createTextNode("ORM"));//dynamic name:MSHEVENTTYPE eg:ADT//
			MessageType.appendChild(Type);
			
			Element MessageEventType = doc.createElement("MSH.9.2");
			MessageEventType.appendChild(doc.createTextNode("O01"));//sub field of MSHEVENTTYPE ^A01/
			MessageType.appendChild(MessageEventType);
					
			Element MessagecontrolID = doc.createElement("MSH.10");
			MSH.appendChild(MessagecontrolID);
			Element MessagecontrolID1 = doc.createElement("MSH.10.1");
			MessagecontrolID1.appendChild(doc.createTextNode(episode.getServiceRenderedId().toString()));//dynamic length:20 eg:YK003000P1//service Render Id
			MessagecontrolID.appendChild(MessagecontrolID1);
			
			Element ProcessingID = doc.createElement("MSH.11");
			MSH.appendChild(ProcessingID);
			Element ProcessingID1 = doc.createElement("MSH.11.1");
			ProcessingID1.appendChild(doc.createTextNode("T"));
			ProcessingID.appendChild(ProcessingID1);
			
			Element VersionID = doc.createElement("MSH.12");
			MSH.appendChild(VersionID);
			Element VersionID1 = doc.createElement("MSH.12.1");
			VersionID1.appendChild(doc.createTextNode("2.5"));
			VersionID.appendChild(VersionID1);
			
			Element Sequencenumber = doc.createElement("MSH.13");
			MSH.appendChild(Sequencenumber);
			
			/*Element Continuationpointer = doc.createElement("MSH.14");
			MSH.appendChild(Continuationpointer);
			
			
			Element Acceptacknowledgementtype = doc.createElement("MSH.15");
			MSH.appendChild(Acceptacknowledgementtype);
			Element Acceptacknowledgementtype1 = doc.createElement("MSH.15.1");
			Acceptacknowledgementtype1.appendChild(doc.createTextNode("NE"));
			Acceptacknowledgementtype.appendChild(Acceptacknowledgementtype1);*/

			/*Element Event = doc.createElement("EVN");
			HL7Message.appendChild(Event);
			
			Element Eventtypecode = doc.createElement("EVN.1");
			Event.appendChild(Eventtypecode);

			Element Eventtypecode1 = doc.createElement("EVN.1.1");
			Eventtypecode1.appendChild(doc.createTextNode("001"));//Event type code length:3//
			Eventtypecode.appendChild(Eventtypecode1);*/
			
			/*Element daeTimeOfEvent = doc.createElement("Datetimeofevent");  Not there in Final3
			Event.appendChild(daeTimeOfEvent);

			Element daeTimeOfEvent1 = doc.createElement("Datetimeofevent.1");
			daeTimeOfEvent1.appendChild(doc.createTextNode(sdf1.format(currDate)));//Event type code length:3//
			daeTimeOfEvent.appendChild(daeTimeOfEvent1);
			
			Element daeTimeOfPlannedEvent = doc.createElement("Datetimeplannedevent");
			Event.appendChild(daeTimeOfPlannedEvent);

			Element daeTimeOfPlannedEvent1 = doc.createElement("Datetimeplannedevent.1");
			daeTimeOfPlannedEvent1.appendChild(doc.createTextNode(sdf1.format(currDate)));//Event type code length:3//
			daeTimeOfPlannedEvent.appendChild(daeTimeOfPlannedEvent1);*/
		
			
		
			Element pid = doc.createElement("PID");
			HL7Message.appendChild(pid);
			
			Element setid = doc.createElement("PID.1");
			pid.appendChild(setid);
					
			Element Patientid = doc.createElement("PID.2");
			pid.appendChild(Patientid);
			

			Element HISID = doc.createElement("PID.3");
			pid.appendChild(HISID);
			
			Element HISIDOFPATIENT = doc.createElement("PID.3.1");
			String patId	=	episode.getPatientDetailsTbl().getPatientId();
			/*String id		=	"GK0000"+patId.substring(4);*/
			
			HISIDOFPATIENT.appendChild(doc.createTextNode(patId));//dynamic length=80//
			HISID.appendChild(HISIDOFPATIENT);
			
			Element AlternatepatientID = doc.createElement("PID.4");
			pid.appendChild(AlternatepatientID);
			
			Element Patientname = doc.createElement("PID.5");
			pid.appendChild(Patientname);//lngth:255 upto degree//
			
			Element Familyname = doc.createElement("PID.5.1");
			if(episode.getPatientDetailsTbl().getLastName()!=null && !episode.getPatientDetailsTbl().getLastName().equals("") ){
				Familyname.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getLastName()));//dynamic Sur Name Initials//
			}else{
				Familyname.appendChild(doc.createTextNode(""));
			}
			Patientname.appendChild(Familyname);
			
			
			
			Element givenname = doc.createElement("PID.5.2");
			if(episode.getPatientDetailsTbl().getFirstName()!=null && !episode.getPatientDetailsTbl().getFirstName().equals("") ){
				givenname.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getFirstName()));//dynamic First Name//
			}else{
				givenname.appendChild(doc.createTextNode(""));
			}
			Patientname.appendChild(givenname);
			
			Element PID3 = doc.createElement("PID.5.3");
			Patientname.appendChild(PID3);
			
			Element suffix = doc.createElement("PID.5.4");//If captured from front End,then we need to include
			if(episode.getPatientDetailsTbl().getMasterTitleTbl()!=null && episode.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc()!=null ){
				suffix.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc()));//dynamic First Name//
			}else{
				suffix.appendChild(doc.createTextNode(""));//dynamic Initials
			}
			Patientname.appendChild(suffix);
			
			Element patEmpty = doc.createElement("PID.5.5");//If captured from front End,then we need to include
			Patientname.appendChild(patEmpty);
			
			Element degree = doc.createElement("PID.5.6");
			/*if(episode.getPatientDetailsTbl().getMasterTitleTbl()!=null && episode.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc()!=null ){
				degree.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc()));//dynamic First Name//
			}else{
				degree.appendChild(doc.createTextNode(""));//dynamic Initials
			}*/
			Patientname.appendChild(degree);
			
			Element PID5 = doc.createElement("PID.6");//or mothers medain name lngth//
			pid.appendChild(PID5);
			
			Element DOB = doc.createElement("PID.7");
			pid.appendChild(DOB);
			
			Element Dateofbirth = doc.createElement("PID.7.1");//yyyyMMdd
			if(episode.getPatientDetailsTbl().getDob()!=null && !episode.getPatientDetailsTbl().getDob().equals("") ){
				Dateofbirth.appendChild(doc.createTextNode(sdf.format(episode.getPatientDetailsTbl().getDob())));
			}else{
				Dateofbirth.appendChild(doc.createTextNode(""));
			}
			DOB.appendChild(Dateofbirth);
			
			Element Sex = doc.createElement("PID.8");
			pid.appendChild(Sex);
			
			Element SEX = doc.createElement("PID.8.1");
			if(episode.getPatientDetailsTbl().getMasterGenderTbl()!=null && episode.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()!=null ){
				if(episode.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equalsIgnoreCase("Female")){
					SEX.appendChild(doc.createTextNode("F"));
				}else if(episode.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equalsIgnoreCase("Male")){
					SEX.appendChild(doc.createTextNode("M"));
				}
			}else{
				SEX.appendChild(doc.createTextNode("U"));//dynamic lngth:1 values:f,m,u//
			}
			Sex.appendChild(SEX);
			
			
			Element Patientalias = doc.createElement("PID.9");//Patient alias
			pid.appendChild(Patientalias);
			
			Element Race = doc.createElement("PID.10");//Race
			pid.appendChild(Race);
			
			/*Element Race1 = doc.createElement("Race.1");
			Race1.appendChild(doc.createTextNode("R1"));
			Race.appendChild(Race1);
			
			Element Race2 = doc.createElement("Race.2");
			Race2.appendChild(doc.createTextNode("Asian"));
			Race.appendChild(Race2);*/
			
			Element Patientaddress= doc.createElement("PID.11");
			pid.appendChild(Patientaddress);
			
			Element Streetandnumber = doc.createElement("PID.11.1");
			/*if(episode.getPatientDetailsTbl().getCorrHsno()!=null){
				Streetandnumber.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getCorrHsno()));
			}else{
				Streetandnumber.appendChild(doc.createTextNode(""));//dynamic lnth:255,//
			}*/
			Patientaddress.appendChild(Streetandnumber);
			
			/*Element Patient= doc.createElement("PID.11.2");
			Patientaddress.appendChild(Patient);
			
			Element city = doc.createElement("PID.11.3");*/
			/*if(episode.getPatientDetailsTbl().getCorrCity()!=null){
				city.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getCorrCity()));
			}else{
				city.appendChild(doc.createTextNode(""));//dynamic lngth:44,//
			}*/
			/*Patientaddress.appendChild(city);
			
			Element Patient1= doc.createElement("PID.11.4");//Town
			if(episode.getPatientDetailsTbl().getCorrCity()!=null){
				Patient1.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getCorrCity()));
			}else{
				Patient1.appendChild(doc.createTextNode(""));//dynamic lngth:44,//
			}
			Patientaddress.appendChild(Patient1);
			
			Element ZIP = doc.createElement("PID.11.5");
			if(episode.getPatientDetailsTbl().getCorrPincode()!=null){
				ZIP.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getCorrPincode()));
			}else{
				ZIP.appendChild(doc.createTextNode(""));//dynamic lngth:15//
			}
			Patientaddress.appendChild(ZIP);
			
			Element countrycodev = doc.createElement("PID.11.6");
			if(episode.getPatientDetailsTbl().getMasterCountryTbl()!=null && episode.getPatientDetailsTbl().getMasterCountryTbl().getCountryCode()!=null){
				countrycodev.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getMasterCountryTbl().getCountryCode()));
			}else{
				countrycodev.appendChild(doc.createTextNode(""));//dynamic lngth:3 char//
			}
			Patientaddress.appendChild(countrycodev);*/
				
			Element Countycode2 = doc.createElement("PID.12");//Additional Country Code
			pid.appendChild(Countycode2);
			
			Element Countycode21 = doc.createElement("PID.12.1");
			Countycode2.appendChild(Countycode21);
			
			Element Phonenumberhome = doc.createElement("PID.13");
			pid.appendChild(Phonenumberhome);
			
			Element Homephone = doc.createElement("PID.13.1");
			/*if(episode.getPatientDetailsTbl().getMobile()!=null){
				Homephone.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getMobile()));
			}else{
				Homephone.appendChild(doc.createTextNode(""));//dynamic lngth:40 eg:(07348)9861-44//
			}*/
			Phonenumberhome.appendChild(Homephone);
			
			Element Phonenumberbusiness = doc.createElement("PID.14");//Bussiness Phone number
			pid.appendChild(Phonenumberbusiness);
			
			Element Languagepatient= doc.createElement("PID.15");
			/*if(episode.getPatientDetailsTbl().getMasterLanguageTbl()!=null && episode.getPatientDetailsTbl().getMasterLanguageTbl().getLanguageCode()!=null){
				Languagepatient.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getMasterLanguageTbl().getLanguageCode()));
			}else{
				Languagepatient.appendChild(doc.createTextNode(""));//dynamic lngth:10,eg:it for Italian//
			}*/
			pid.appendChild(Languagepatient);
			
			Element Maritalstatus = doc.createElement("PID.16");
			/*if(episode.getPatientDetailsTbl().getMaritalStatus()!=null && episode.getPatientDetailsTbl().getMaritalStatus().equalsIgnoreCase("Married")){
				Maritalstatus.appendChild(doc.createTextNode("v"));
			}else{
				Maritalstatus.appendChild(doc.createTextNode(""));
			}*/
			pid.appendChild(Maritalstatus);
			
			Element religion = doc.createElement("PID.17");
			/*if(episode.getPatientDetailsTbl().getMasterReligionTbl()!=null && episode.getPatientDetailsTbl().getMasterReligionTbl().getReligionDesc()!=null){
				religion.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getMasterReligionTbl().getReligionDesc()));
			}else{
				religion.appendChild(doc.createTextNode(""));
			}*/
			pid.appendChild(religion);
			
			Element Patientaccountnumber = doc.createElement("PID.18");
			pid.appendChild(Patientaccountnumber );
			
			Element Patientaccountnumberv = doc.createElement("PID.18.1");
			Patientaccountnumberv.appendChild(doc.createTextNode(""));//lngth:20 //Not required(1990834)
			Patientaccountnumber .appendChild(Patientaccountnumberv);
			
			Element Socialsecuritynumberpatient = doc.createElement("PID.19");
			pid.appendChild(Socialsecuritynumberpatient);
			
			Element Driverslicensenumberpatient = doc.createElement("PID.20");
			pid.appendChild(Driverslicensenumberpatient);
			
			/*Element Mothersidentifier = doc.createElement("PID.21");
			pid.appendChild(Mothersidentifier);
			Element Ethnicgroup = doc.createElement("PID.22");
			pid.appendChild(Ethnicgroup);
			Element Birthplace = doc.createElement("PID.23");
			pid.appendChild(Birthplace);
			Element Multiplebirthindicator= doc.createElement("PID.24");
			pid.appendChild(Multiplebirthindicator);
			Element Birthorder= doc.createElement("PID.25");
			pid.appendChild(Birthorder);
				
			Element Citizenship= doc.createElement("PID.26");
			pid.appendChild(Citizenship);
			
			Element Citizenshipv = doc.createElement("PID.26.1");
			Citizenshipv.appendChild(doc.createTextNode(""));//dynamic lnth:3,eg:D//Not Required(D)
			Citizenship.appendChild(Citizenshipv);
			
			Element Veteransmilitarystatus= doc.createElement("PID.27");
			pid.appendChild(Veteransmilitarystatus);

			Element Nationality= doc.createElement("PID.28");
			pid.appendChild(Nationality);
			
			Element Nationality1= doc.createElement("PID.28.1");
			if(episode.getPatientDetailsTbl().getMasterNationalityTbl()!=null && episode.getPatientDetailsTbl().getMasterNationalityTbl().getNationalityDesc()!=null){
				Nationality1.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getMasterNationalityTbl().getNationalityDesc()));
			}else{
				Nationality1.appendChild(doc.createTextNode(""));
			}
			Nationality.appendChild(Nationality1);
			
			Element PatientDeathDateandTime= doc.createElement("PID.29");
			pid.appendChild(PatientDeathDateandTime);		

					
			Element PatientDeathIndicator = doc.createElement("PID.30");
			pid.appendChild(PatientDeathIndicator);
			
			Element PatientDeathIndicatorv = doc.createElement("PID.30.1");
			PatientDeathIndicatorv.appendChild(doc.createTextNode(""));//lngth=1//Not Req(N)
			PatientDeathIndicator.appendChild(PatientDeathIndicatorv);*/
					

			Element pv1 = doc.createElement("PV1");
			HL7Message.appendChild(pv1);

			
			Element SetIDpatientvisit = doc.createElement("PV1.1");
			pv1.appendChild(SetIDpatientvisit);
			
			Element SetIDpatientvisit1 = doc.createElement("PV1.1.1");
			SetIDpatientvisit.appendChild(SetIDpatientvisit1);

			Element Patientclass = doc.createElement("PV1.2");
			pv1.appendChild(Patientclass);
			
			Element Patientclassv = doc.createElement("PV1.2.1");
			if(episode.getEpisodeDetailsTbl()!=null && episode.getEpisodeDetailsTbl().getEpisodeType()!=null){
				if(episode.getEpisodeDetailsTbl().getEpisodeType().equalsIgnoreCase("IPD")){
					Patientclassv.appendChild(doc.createTextNode("I"));//dynamic (inpatient I,Outpatient O, External X,Emergency E,Daycare D)
				}else if(episode.getEpisodeDetailsTbl().getEpisodeType().equalsIgnoreCase("DAC")){
					Patientclassv.appendChild(doc.createTextNode("D"));//dynamic (inpatient I,Outpatient O, External X,Emergency E,Daycare D)
				}else if(episode.getEpisodeDetailsTbl().getEpisodeType().equalsIgnoreCase("emg")){
					Patientclassv.appendChild(doc.createTextNode("E"));//dynamic (inpatient I,Outpatient O, External X,Emergency E,Daycare D)
				}else{
					Patientclassv.appendChild(doc.createTextNode(""));
				}
			}else{
				Patientclassv.appendChild(doc.createTextNode(""));
			}
			Patientclass.appendChild(Patientclassv);

			Element Assignedpatientlocation = doc.createElement("PV1.3");
			pv1.appendChild(Assignedpatientlocation);
			
			Element Referralsource = doc.createElement("PV1.3.1");//Nursing station
			BookBedTbl book	=	null;
			if(episode.getEpisodeDetailsTbl()!=null ){
				book	=(BookBedTbl)util.getObjectWithTwoConditions("BookBedTbl", "episodeDetailsTbl.episodeId", episode.getEpisodeDetailsTbl().getEpisodeId(), "patientDetailsTbl.patientId", episode.getPatientDetailsTbl().getPatientId());
				if(book!=null && book.getMasterBedTbl()!=null && book.getMasterBedTbl().getNursingCategoryTbl()!=null && book.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl()!=null){
					Referralsource.appendChild(doc.createTextNode(book.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationCode()));//dynamic lngth:5 eg:NCH01//Not Required(NCH01)
				}else{
					Referralsource.appendChild(doc.createTextNode(""));
				}
			}else{
				Referralsource.appendChild(doc.createTextNode(""));
			}
			//Referralsource.appendChild(doc.createTextNode(""));
			Assignedpatientlocation.appendChild(Referralsource);

			Element Assignedpatientlocation1 = doc.createElement("PV1.3.2");//Room
			/*if(book!=null && book.getMasterRateTypeTbl()!=null && book.getMasterRateTypeTbl().getRateTypeCode()!=null){
				Assignedpatientlocation1.appendChild(doc.createTextNode(book.getMasterRateTypeTbl().getRateTypeCode()));
			}else{
				Assignedpatientlocation1.appendChild(doc.createTextNode(""));
			}*/
			Assignedpatientlocation.appendChild(Assignedpatientlocation1);

			Element Assignedpatientlocation2 = doc.createElement("PV1.3.3");//Bed
			/*if(book!=null && book.getMasterBedTbl()!=null && book.getMasterBedTbl().getBedCode()!=null){
				Assignedpatientlocation2.appendChild(doc.createTextNode(book.getMasterBedTbl().getBedCode()));
			}else{
				Assignedpatientlocation2.appendChild(doc.createTextNode(""));
			}*/
			Assignedpatientlocation.appendChild(Assignedpatientlocation2);
			
			Element Assignedpatientlocation3 = doc.createElement("PV1.3.4");
			Assignedpatientlocation.appendChild(Assignedpatientlocation3);

			/*Element Medicallocation = doc.createElement("PV1.3.5");//Dynamic Empty
			Medicallocation.appendChild(doc.createTextNode(""));
			Assignedpatientlocation.appendChild(Medicallocation);*/

			Element Admissiontype = doc.createElement("PV1.4");
			pv1.appendChild(Admissiontype);
			
			/*Element Admissiontypev = doc.createElement("PV1.4.1");
			Admissiontypev.appendChild(doc.createTextNode(""));//dynamic lngth=2// Not Required
			Admissiontype.appendChild(Admissiontypev);*/

			Element Preadmitnumber = doc.createElement("PV1.5");
			pv1.appendChild(Preadmitnumber);

			Element Priorpatientlocation = doc.createElement("PV1.6");
			pv1.appendChild(Priorpatientlocation);
			
			/*Element Priorpatientlocationv = doc.createElement("PV1.6.1");
			Priorpatientlocationv.appendChild(doc.createTextNode(""));//dynamic length=12//Not required(W)
			Priorpatientlocation.appendChild(Priorpatientlocationv);*/

			Element Attendingdoctor = doc.createElement("PV1.7");
			pv1.appendChild(Attendingdoctor);
			
			Element Attendingdoctorv = doc.createElement("PV1.7.1");
			if(episode.getEpisodeDetailsTbl()!=null && episode.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null && episode.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmpCode()!=null){
				Attendingdoctorv.appendChild(doc.createTextNode(episode.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmpCode().toString()));
			}else{
				if(episode.getEpisodeDetailsTbl().getEpisodeType()!=null && episode.getEpisodeDetailsTbl().getEpisodeType().equalsIgnoreCase("diag") && episode.getEpisodeDetailsTbl().getMasterReferralSourceTbl()!=null){
					Attendingdoctorv.appendChild(doc.createTextNode(episode.getEpisodeDetailsTbl().getMasterReferralSourceTbl().getReferralSourceId().toString()));
				}else{
					Attendingdoctorv.appendChild(doc.createTextNode(""));
				}
			}
			//Attendingdoctorv.appendChild(doc.createTextNode(""));//dynamic length=12//Not required(W)
			Attendingdoctor.appendChild(Attendingdoctorv);
			
			Element Attendingdoctorv1 = doc.createElement("PV1.7.2");
			if(episode.getEpisodeDetailsTbl()!=null && episode.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null && episode.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()!=null){
				Attendingdoctorv1.appendChild(doc.createTextNode(episode.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName().toString()));
			}else{
				Attendingdoctorv1.appendChild(doc.createTextNode(""));
			}
			Attendingdoctor.appendChild(Attendingdoctorv1);
			
			Element Attendingdoctorv2 = doc.createElement("PV1.7.3");
			Attendingdoctor.appendChild(Attendingdoctorv2);
			
			Element Attendingdoctorv3 = doc.createElement("PV1.7.4");
			Attendingdoctor.appendChild(Attendingdoctorv3);
			
			Element Referringdoctor = doc.createElement("PV1.8");
			pv1.appendChild(Referringdoctor);
			
			/*Element Referringdoctorv = doc.createElement("PV1.8.1");//Dynamic
			if(episode.getEpisodeDetailsTbl()!=null && episode.getEpisodeDetailsTbl().getRefDoctor()!=null){
				Referringdoctorv.appendChild(doc.createTextNode(episode.getEpisodeDetailsTbl().getRefDoctor()));
			}else{
				Referringdoctorv.appendChild(doc.createTextNode(""));
			}
			Referringdoctor.appendChild(Referringdoctorv);*/


			Element Consultingdoctor = doc.createElement("PV1.9");
			pv1.appendChild(Consultingdoctor);
			
			Element Hospitalservice = doc.createElement("PV1.10");
			pv1.appendChild(Hospitalservice);


			/*Element Hospitalservicev = doc.createElement("PV1.10.1");
			Hospitalservicev.appendChild(doc.createTextNode("y"));
			Hospitalservice.appendChild(Hospitalservicev);*/

			Element Temporarylocation = doc.createElement("PV1.11");
			pv1.appendChild(Temporarylocation);

			Element Preadmittestindicator = doc.createElement("PV1.12");
			pv1.appendChild(Preadmittestindicator);

			Element Readmissionindicator = doc.createElement("PV1.13");
			pv1.appendChild(Readmissionindicator);

			Element Admitsource = doc.createElement("PV1.14");
			pv1.appendChild(Admitsource);

			Element Ambulatorystatus = doc.createElement("PV1.15");
			pv1.appendChild(Ambulatorystatus);
			/*Element structuredprocedurerisks = doc.createElement("PV1.15.1");
			structuredprocedurerisks.appendChild(doc.createTextNode("secure"));
			Ambulatorystatus.appendChild(structuredprocedurerisks);*/
			
			Element VIPindicator = doc.createElement("PV1.16");
			pv1.appendChild(VIPindicator);

			Element Admittingdoctor = doc.createElement("PV1.17");
			pv1.appendChild(Admittingdoctor);

			/*Element AdmittingdoctorID = doc.createElement("PV1.17.1");//Not Required For Out patient(CP0026)
			AdmittingdoctorID.appendChild(doc.createTextNode(""));
			Admittingdoctor.appendChild(AdmittingdoctorID);

			Element AdmittingdoctorName = doc.createElement("PV1.17.2");//NA(srikanth)
			AdmittingdoctorName.appendChild(doc.createTextNode(""));
			Admittingdoctor.appendChild(AdmittingdoctorName);	*/
		
			Element Patienttype = doc.createElement("PV1.18");
			pv1.appendChild(Patienttype);

			Element Visitnumber = doc.createElement("PV1.19");
			pv1.appendChild(Visitnumber);
			
			Element Visitnumberv = doc.createElement("PV1.19.1");//Encounter/Episode Id
			if(episode.getEpisodeDetailsTbl()!=null && episode.getEpisodeDetailsTbl().getEpisodeId()!=null){
				Visitnumberv.appendChild(doc.createTextNode(episode.getEpisodeDetailsTbl().getEpisodeId()));
			}else{
				Visitnumberv.appendChild(doc.createTextNode(""));//lngth:20//
			}
			Visitnumber.appendChild(Visitnumberv);

			Element Financialclass = doc.createElement("PV1.20");
			pv1.appendChild(Financialclass);
			/*Element Financialclassv = doc.createElement("PV1.20.1");
			Financialclassv.appendChild(doc.createTextNode("INSU"));
			Financialclass.appendChild(Financialclassv);*/

			/*Element Chargepriceindicator = doc.createElement("Chargepriceindicator");
			pv1.appendChild(Chargepriceindicator);*/

			/*Element Courtesycode = doc.createElement("PV1.21");
			pv1.appendChild(Courtesycode);

			Element Creditrating = doc.createElement("PV1.22");
			pv1.appendChild(Creditrating);

			Element Contractcode = doc.createElement("PV1.23");
			pv1.appendChild(Contractcode);

			Element Contracteffectivedate = doc.createElement("PV1.24");
			pv1.appendChild(Contracteffectivedate);

			Element Contractamount= doc.createElement("PV1.25");
			pv1.appendChild(Contractamount);

			Element Contractperiod = doc.createElement("PV1.26");
			pv1.appendChild(Contractperiod);

			Element Interestcode = doc.createElement("PV1.27");
			pv1.appendChild(Interestcode);
			Element Transfertobaddebtcode = doc.createElement("PV1.28");
			pv1.appendChild(Transfertobaddebtcode);
			Element Transfertobaddebtdate = doc.createElement("PV1.29");
			pv1.appendChild(Transfertobaddebtdate);
		
		
			Element Baddebtagencycode = doc.createElement("PV1.30");
			pv1.appendChild(Baddebtagencycode);
				
			Element Baddebttransferamount = doc.createElement("PV1.31");
			pv1.appendChild(Baddebttransferamount);
				
				
				
			Element Baddebtrecoveryamount = doc.createElement("PV1.32");
			pv1.appendChild(Baddebtrecoveryamount);
				
			Element Deleteaccountindicator = doc.createElement("PV1.33");
			pv1.appendChild(Deleteaccountindicator);
				
			Element Deleteaccountdate = doc.createElement("PV1.34");
			pv1.appendChild(Deleteaccountdate);
			
			Element Dischargedisposition = doc.createElement("PV1.35");
			pv1.appendChild(Dischargedisposition);
			
			Element Dischargedtolocation= doc.createElement("PV1.36");
			pv1.appendChild(Dischargedtolocation);
			
			Element Diettype = doc.createElement("PV1.37");//Discharge Location
			pv1.appendChild(Diettype);
			Element Diettypev = doc.createElement("PV1.37.1");
			Diettypev.appendChild(doc.createTextNode("CH"));
			Diettype.appendChild(Diettypev);
			

			Element Servicingfacility= doc.createElement("PV1.38");//Diet Element...
			pv1.appendChild(Servicingfacility);
			Element Servicingfacilityv = doc.createElement("PV1.38.1");
			Servicingfacilityv.appendChild(doc.createTextNode(""));//(CH)
			Servicingfacility.appendChild(Servicingfacilityv);
			
			
			Element Bedstatus = doc.createElement("PV1.39");
			pv1.appendChild(Bedstatus);
			
			Element Accountstatus = doc.createElement("PV1.40");
			pv1.appendChild(Accountstatus);
			
			Element Priortemporarylocation = doc.createElement("PV1.41");
			pv1.appendChild(Priortemporarylocation);
			
			Element temp = doc.createElement("PV1.42");
			pv1.appendChild(temp);
			
			Element temp1 = doc.createElement("PV1.43");
			pv1.appendChild(temp1);
			
			Element Admitdatetime= doc.createElement("PV1.44");
			pv1.appendChild(Admitdatetime);
			Element Admitdatetimev = doc.createElement("PV1.44.1");
			Admitdatetimev.appendChild(doc.createTextNode(""));//dynamic//NA for Out Patient
			Admitdatetime.appendChild(Admitdatetimev);
			
			
			Element Dischargedatetime = doc.createElement("PV1.45");
			pv1.appendChild(Dischargedatetime );
			
			Element Dischargedatetime1 = doc.createElement("PV1.45.1");
			Dischargedatetime1.appendChild(doc.createTextNode(""));//lngth:20 //Not required(1990834)
			Dischargedatetime .appendChild(Dischargedatetime1);*/
			
			
			//Element Dischargedatetime= doc.createElement("PV1.45");
			//pv1.appendChild(Dischargedatetime);
			
			/*Element Dischargedatetimev = doc.createElement("PV1.45.1");
			Dischargedatetimev.appendChild(doc.createTextNode(""));//dynamic//NA for out Patient
			Dischargedatetime.appendChild(Dischargedatetimev);*/
			
			/*====================================NEW CHANGES==================================*/
			
			int i =1;
			if(testList!=null && testList.size()>0){
				Iterator finalIT = testList.iterator();
				while (finalIT.hasNext()) {//For number of tests
					PanelGroupTestVo vo 	=	(PanelGroupTestVo) finalIT.next();
					ArrayList paramList	=	util.getTestParametersList(vo.getTestId());
					
					Iterator it			=	paramList.iterator();
					while(it.hasNext()){//For number of param in each test
						
						AssignParametersTbl paramBean	=	(AssignParametersTbl)it.next();
						
						Element ORC = doc.createElement("ORC");
						HL7Message.appendChild(ORC);

						Element Ordercontrol= doc.createElement("ORC.1");
						ORC.appendChild(Ordercontrol);
						
						Element ORDERCODE = doc.createElement("ORC.1.1");
						ORDERCODE.appendChild(doc.createTextNode("NW"));
						Ordercontrol.appendChild(ORDERCODE);
						
						
						Element Placerordernumber = doc.createElement("ORC.2");
						ORC.appendChild(Placerordernumber);
						
						Element Placerordernumberv = doc.createElement("ORC.2.1");//RDB+service render Id
						if(episode.getServiceRenderedId()!=null){
							String orderNo	=	"RDB"+episode.getServiceRenderedId();
							Placerordernumberv.appendChild(doc.createTextNode(orderNo));//dynamic lnth:HIS orderid//
						}else{
							Placerordernumberv.appendChild(doc.createTextNode(""));//dynamic lnth:HIS orderid//
						}
						Placerordernumber.appendChild(Placerordernumberv);
						
						Element Placerordernumberv1 = doc.createElement("ORC.2.2");//Order Id
						if(episode.getOrderId()!=null){
							String orderNo1	=	episode.getOrderId();
							Placerordernumberv1.appendChild(doc.createTextNode(orderNo1));
						}else{
							Placerordernumberv1.appendChild(doc.createTextNode(""));
						}
						Placerordernumber.appendChild(Placerordernumberv1);
						
						Element Fillerordernumber= doc.createElement("ORC.3");//Panel
						ORC.appendChild(Fillerordernumber);
						
						Element panelId= doc.createElement("ORC.3.1");
						if(vo.getPanelId()!=null && !vo.getPanelId().equals("")){
							panelId.appendChild(doc.createTextNode(vo.getPanelId()));
						}else{
							panelId.appendChild(doc.createTextNode(""));
						}
						Fillerordernumber.appendChild(panelId);
						
						Element panelDesc= doc.createElement("ORC.3.2");
						if(vo.getPanelName()!=null && !vo.getPanelName().equals("")){
							panelDesc.appendChild(doc.createTextNode(vo.getPanelName()));
						}else{
							panelDesc.appendChild(doc.createTextNode(""));
						}
						Fillerordernumber.appendChild(panelDesc);
						
						
						Element Placergroupnumber= doc.createElement("ORC.4");//Test Group
						ORC.appendChild(Placergroupnumber);
						
						Element testGrpId= doc.createElement("ORC.4.1");
						if(vo.getGroupId()!=null && !vo.getGroupId().equals("")){
							testGrpId.appendChild(doc.createTextNode(vo.getGroupId()));
						}else{
							testGrpId.appendChild(doc.createTextNode(""));
						}
						Placergroupnumber.appendChild(testGrpId);
						
						Element testGrpDesc= doc.createElement("ORC.4.2");
						if(vo.getGroupName()!=null && !vo.getGroupName().equals("")){
							testGrpDesc.appendChild(doc.createTextNode(vo.getGroupName()));
						}else{
							testGrpDesc.appendChild(doc.createTextNode(""));
						}
						Placergroupnumber.appendChild(testGrpDesc);
						
						Element Orderstatus= doc.createElement("ORC.5");//Ordered Service Id and Name
						ORC.appendChild(Orderstatus);
						
						Element serviceId= doc.createElement("ORC.5.1");
						if(vo.getPanelId()!=null && !vo.getPanelId().equals("")){
							serviceId.appendChild(doc.createTextNode(vo.getPanelId()));
						}else if(vo.getGroupId()!=null && !vo.getGroupId().equals("")){
							serviceId.appendChild(doc.createTextNode(vo.getGroupId()));
						}else if(vo.getTestId()!=null && !vo.getTestId().equals("")){
							serviceId.appendChild(doc.createTextNode(vo.getTestId()));
						}else{
							serviceId.appendChild(doc.createTextNode(""));
						}
						Orderstatus.appendChild(serviceId);
						
						Element serviceDesc= doc.createElement("ORC.5.2");
						if(vo.getPanelName()!=null && !vo.getPanelName().equals("")){
							serviceDesc.appendChild(doc.createTextNode(vo.getPanelName()));
						}else if(vo.getGroupName()!=null && !vo.getGroupName().equals("")){
							serviceDesc.appendChild(doc.createTextNode(vo.getGroupName()));
						}else if(vo.getTestName()!=null && !vo.getTestName().equals("")){
							serviceDesc.appendChild(doc.createTextNode(vo.getTestName()));
						}else{
							serviceDesc.appendChild(doc.createTextNode(""));
						}
						Orderstatus.appendChild(serviceDesc);
						
						Element Responseflag= doc.createElement("ORC.6");
						ORC.appendChild(Responseflag);
						/*Element Responseflagv = doc.createElement("ORC.6.1");
						Responseflagv.appendChild(doc.createTextNode("D"));
						Responseflag.appendChild(Responseflagv);*/
						
						Element Quantitytiming= doc.createElement("ORC.7");
						ORC.appendChild(Quantitytiming);
						
						/*Element Quantitytiming1= doc.createElement("ORC.7.1");
						Quantitytiming.appendChild(Quantitytiming1);
						
						Element Quantitytiming2= doc.createElement("ORC.7.2");
						Quantitytiming.appendChild(Quantitytiming2);
						
						Element Quantitytiming3= doc.createElement("ORC.7.3");
						Quantitytiming.appendChild(Quantitytiming3);
						
						Element Desiredappointmentdate = doc.createElement("ORC.7.4");
						Desiredappointmentdate.appendChild(doc.createTextNode(""));//dynamic//NA(20140212105500)
						Quantitytiming.appendChild(Desiredappointmentdate);
										
						Element Quantitytiming5= doc.createElement("ORC.7.5");
						Quantitytiming.appendChild(Quantitytiming5);
						
						Element Priority = doc.createElement("ORC.7.6");
						Priority.appendChild(doc.createTextNode("R"));//dynamic//((1)S-Stat ,U-Urgent,(0)R-Routine)
						Quantitytiming.appendChild(Priority);*/

						Element Parent= doc.createElement("ORC.8");
						ORC.appendChild(Parent);

						
						Element Datetimeoftransaction= doc.createElement("ORC.9");
						ORC.appendChild(Datetimeoftransaction);
						Element Datetimeoftransactionv = doc.createElement("ORC.9.1");
						if(episode.getGeneratedDate()!=null){
							Datetimeoftransactionv.appendChild(doc.createTextNode(sdf1.format(currDate)));//dynamic//epi genrtd date(20140212095500)
						}else{
							Datetimeoftransactionv.appendChild(doc.createTextNode(""));
						}
						Datetimeoftransaction.appendChild(Datetimeoftransactionv);
						
						Element Enteredby= doc.createElement("ORC.10");
						ORC.appendChild(Enteredby);
						
						Element Enteredbyv = doc.createElement("ORC.10.1");
						Enteredby.appendChild(Enteredbyv);
						
						Element Enteredbyv1 = doc.createElement("ORC.10.2");
						Enteredby.appendChild(Enteredbyv1);
						
						/*Element Verifiedby= doc.createElement("ORC.11");
						ORC.appendChild(Verifiedby);
						
						
						Element Orderingprovider= doc.createElement("ORC.12");
						ORC.appendChild(Orderingprovider);
						
						Element StaffIDoftherequestor = doc.createElement("ORC.12.1");//Attending Dr Id
						if(episode.getEpisodeDetailsTbl()!=null && episode.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null && episode.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmpCode()!=null){
							StaffIDoftherequestor.appendChild(doc.createTextNode(episode.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmpCode().toString()));
						}else{
							if(episode.getEpisodeDetailsTbl().getEpisodeType()!=null && episode.getEpisodeDetailsTbl().getEpisodeType().equalsIgnoreCase("diag") && episode.getEpisodeDetailsTbl().getMasterReferralSourceTbl()!=null){
								StaffIDoftherequestor.appendChild(doc.createTextNode(episode.getEpisodeDetailsTbl().getMasterReferralSourceTbl().getReferralSourceId().toString()));
							}else{
								StaffIDoftherequestor.appendChild(doc.createTextNode(""));
							}
						}
						Orderingprovider.appendChild(StaffIDoftherequestor);
						
						Element familyname = doc.createElement("ORC.12.2");//Na
						if(episode.getEpisodeDetailsTbl()!=null && episode.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null && episode.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()!=null){
							familyname.appendChild(doc.createTextNode(episode.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName().toString()));
						}else{
							familyname.appendChild(doc.createTextNode(""));
						}
						//familyname.appendChild(doc.createTextNode(""));//dynamic//
						Orderingprovider.appendChild(familyname);
						
						Element Entererslocation= doc.createElement("ORC.13");
						ORC.appendChild(Entererslocation);
						
						Element Callbackphonenumber= doc.createElement("ORC.14");
						ORC.appendChild(Callbackphonenumber);
						
						
						Element Ordereffectivedatetime= doc.createElement("ORC.15");
						ORC.appendChild(Ordereffectivedatetime);
						
						Element Ordercontrolcodereason= doc.createElement("ORC.16");
						ORC.appendChild(Ordercontrolcodereason);
						Element Ordercontrolcodereasonv = doc.createElement("ORC.16.1");
						if(episode.getReasonForProcedures()!=null){
							Ordercontrolcodereasonv.appendChild(doc.createTextNode(episode.getReasonForProcedures()));//dynamic//Reasn for procedure
						}else{
							Ordercontrolcodereasonv.appendChild(doc.createTextNode(""));
						}
						Ordercontrolcodereason.appendChild(Ordercontrolcodereasonv);
						
						
						Element Enteringorganization= doc.createElement("ORC.17");
						ORC.appendChild(Enteringorganization);
						Element Enteringorganizationv = doc.createElement("ORC.17.1");
						Enteringorganizationv.appendChild(doc.createTextNode("CH"));
						Enteringorganization.appendChild(Enteringorganizationv);
						
						Element Enteringdevice= doc.createElement("ORC.18");
						ORC.appendChild(Enteringdevice);
						Element Enteringdevicev = doc.createElement("ORC.18.1");
						Enteringdevicev.appendChild(doc.createTextNode("CHL-TRAIN-02"));
						Enteringdevice.appendChild(Enteringdevicev);*/
						

						Element OBR = doc.createElement("OBR");
						HL7Message.appendChild(OBR);

						Element SetIDobservationrequest= doc.createElement("OBR.1");
						OBR.appendChild(SetIDobservationrequest);
						Element SetIDobservationrequestv = doc.createElement("OBR.1.1");
						SetIDobservationrequestv.appendChild(doc.createTextNode(String.valueOf(i++)));//sequence
						SetIDobservationrequest.appendChild(SetIDobservationrequestv);

						Element Placeordernumber= doc.createElement("OBR.2");
						if(episode.getPriority()!=null && 1==(byte)episode.getPriority()){
							Placeordernumber.appendChild(doc.createTextNode("High"));
						}else{
							Placeordernumber.appendChild(doc.createTextNode("Low"));
						}
						OBR.appendChild(Placeordernumber);
						
						
						/*Element HISprocedureID = doc.createElement("OBR.2.1");//RDB+service renderId
						if(episode.getServiceRenderedId()!=null){
							String orderNo	=	"RDB"+episode.getServiceRenderedId();
							HISprocedureID.appendChild(doc.createTextNode(orderNo));
						}else{
							HISprocedureID.appendChild(doc.createTextNode(""));
						}
						Placeordernumber.appendChild(HISprocedureID);*/
						
														
						Element Filleordernumber= doc.createElement("OBR.3");//Specimen desc
						if(episode.getMsMatServiceHeaderSpTbl()!=null && episode.getMsMatServiceHeaderSpTbl().getMasterSpecimenSpTbl()!=null && episode.getMsMatServiceHeaderSpTbl().getMasterSpecimenSpTbl().getSpecimenSpDesc()!=null){
							Filleordernumber.appendChild(doc.createTextNode(episode.getMsMatServiceHeaderSpTbl().getMasterSpecimenSpTbl().getSpecimenSpDesc()));//dynamic lnth:HIS orderid//
						}else{
							Filleordernumber.appendChild(doc.createTextNode(""));//dynamic lnth:HIS orderid//
						}
						OBR.appendChild(Filleordernumber);
						
						
						Element UniversalserviceID= doc.createElement("OBR.4");//Test
						OBR.appendChild(UniversalserviceID);
						
						Element Procedurecode = doc.createElement("OBR.4.1");//Test Id
						if(vo.getTestId()!=null && !vo.getTestId().equals("")){
							Procedurecode.appendChild(doc.createTextNode(vo.getTestId()));
						}else{
							Procedurecode.appendChild(doc.createTextNode(""));
						}
						UniversalserviceID.appendChild(Procedurecode);
						
						Element Proceduredescription = doc.createElement("OBR.4.2");//Test Name
						
						if(vo.getTestName()!=null && !vo.getTestName().equals("")){
							Proceduredescription.appendChild(doc.createTextNode(vo.getTestName()));//dynamic
						}else{
							Proceduredescription.appendChild(doc.createTextNode(""));
						}
						UniversalserviceID.appendChild(Proceduredescription);
						
						Element paramId = doc.createElement("OBR.4.3");//test param id
						if(paramBean!=null && paramBean.getMasterTestParametersTbl()!=null && paramBean.getMasterTestParametersTbl().getTestParamId()!=null){
							paramId.appendChild(doc.createTextNode(paramBean.getMasterTestParametersTbl().getTestParamId().toString()));//dynamic
						}else{
							paramId.appendChild(doc.createTextNode(""));
						}
						UniversalserviceID.appendChild(paramId);
						
						Element paramDesc	= doc.createElement("OBR.4.4");//test param desc
						if(paramBean!=null && paramBean.getMasterTestParametersTbl()!=null && paramBean.getMasterTestParametersTbl().getParameterLongDesc()!=null){
							paramDesc.appendChild(doc.createTextNode(paramBean.getMasterTestParametersTbl().getParameterLongDesc()));//dynamic
						}else{
							paramDesc.appendChild(doc.createTextNode(""));
						}
						UniversalserviceID.appendChild(paramDesc);
						
						Element sequenceNumber= doc.createElement("OBR.5");//Sequence Number of test
						if(vo.getSequenceNo()!=null && !vo.getSequenceNo().equals("")){
							sequenceNumber.appendChild(doc.createTextNode(vo.getSequenceNo()));//dynamic lnth:HIS orderid//
						}else{
							sequenceNumber.appendChild(doc.createTextNode(""));
						}
						OBR.appendChild(sequenceNumber);
					}
				}
			}
				
			// write the content into xml file
			TransformerFactory transformerFactory = TransformerFactory.newInstance();
			Transformer transformer = transformerFactory.newTransformer();
			transformer.setOutputProperty(OutputKeys.INDENT, "yes");
			//transformer.setOutputProperty(OutputKeys.METHOD, "xml");
			transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "4");
			DOMSource source = new DOMSource(doc);
			
			
			
			String path1			=	System.getProperty("java.io.tmpdir");//Getting System Temp Folder Location
			String uploadFileName	=	"LAB".concat(sdf2.format(currDate).concat(".txt"));//cuurdate.txt
			StreamResult result 	= new StreamResult(new File(path1,uploadFileName));

			transformer.transform(source, result);
			
			/*
			 * Transfer To FTP Sender Folder
			 */
			FTPClient client = new FTPClient();
			FileInputStream fis = null;
			try {
				String ipAddress	=	util.getPropertyValueByPropertyFileAndPropertyName("mirthProperties.properties","ftpURL");
	        	String userName		=	util.getPropertyValueByPropertyFileAndPropertyName("mirthProperties.properties","userName");
	        	String password		=	util.getPropertyValueByPropertyFileAndPropertyName("mirthProperties.properties","ftpPassword");
	            
	        	client.connect(ipAddress);//FTP URL
	            boolean login	=	client.login(userName, password);//FTP loginId,Password
	            if(login){
					
					//
					// Create an InputStream of the file to be uploaded
					//
					String OS = System.getProperty("os.name", "generic").toLowerCase();
					String filePath="";
					if(OS.indexOf("nux") >= 0){
						filePath = System.getProperty("java.io.tmpdir")+"/"+uploadFileName;
					}else{
						filePath = System.getProperty("java.io.tmpdir")+uploadFileName;
					}
					
					fis = new FileInputStream(filePath);
					//
					// Store file to server
					//
					boolean uploaded	=	client.storeFile(uploadFileName, fis);
					if (uploaded) {  
						  
						fis.close();
						File del	=	new File(System.getProperty("java.io.tmpdir"),uploadFileName);
						boolean delFlag	=	del.delete();
						if(delFlag){
							
						}else{
							
						}
					} else {  
						  
					}
				}
				client.logout();
			} catch (IOException e) {
				e.printStackTrace();
				log.error(e);
			} finally {
				try {
					if (fis != null) {
						fis.close();
					}
					client.disconnect();
				} catch (IOException e) {
					e.printStackTrace();
					log.error(e);
				}
			}

		 } catch (Exception pce) {
			pce.printStackTrace();
			log.error(pce);
		 } 
		 //return true;
	}
		public void createRadiologyXMLFileWhilePatientRegisteration(PatientDetailsTbl pat,String messageType) {
		
		Date currDate	=	new Date();
		SimpleDateFormat sdf	=	new SimpleDateFormat("yyyyMMdd");
		SimpleDateFormat sdf1	=	new SimpleDateFormat("yyyyMMddHHmmss");
		SimpleDateFormat sdf2	=	new SimpleDateFormat("yyyyMMdd-HHmmssSSS");
		 
		try {
			 
			DocumentBuilderFactory docFactory = DocumentBuilderFactory.newInstance();
			DocumentBuilder docBuilder = docFactory.newDocumentBuilder();
		
			Document doc = docBuilder.newDocument();
			Element HL7Message= doc.createElement("HL7Message");
			doc.appendChild(HL7Message);
			
			Element MSH = doc.createElement("MSH");
			HL7Message.appendChild(MSH);
			
			Element Fieldsaperator = doc.createElement("MSH.1");
			Fieldsaperator.appendChild(doc.createTextNode("|"));
			MSH.appendChild(Fieldsaperator);
 
		
			Element Encodingcharacters = doc.createElement("MSH.2");
			Encodingcharacters.appendChild(doc.createTextNode("^~\\&"));//Anil
			MSH.appendChild(Encodingcharacters);
	 
			Element SendingApplications = doc.createElement("MSH.3");
			MSH.appendChild(SendingApplications);
		
			Element SendingApplication = doc.createElement("MSH.3.1");
			SendingApplication.appendChild(doc.createTextNode("CNC"));
			SendingApplications.appendChild(SendingApplication);
			 
			
			Element SendingFacilities = doc.createElement("MSH.4");
			MSH.appendChild(SendingFacilities);
	
			Element SendingFacility = doc.createElement("MSH.4.1");
			SendingFacility.appendChild(doc.createTextNode("CGSL-NueraHMIS"));
			SendingFacilities.appendChild(SendingFacility);
			 
			Element RecivingApplications = doc.createElement("MSH.5");
			MSH.appendChild(RecivingApplications);
			
			Element RecivingApplication = doc.createElement("MSH.5.1");
			RecivingApplication.appendChild(doc.createTextNode("RIS"));
			RecivingApplications.appendChild(RecivingApplication);
			
			Element RecivingFacilities= doc.createElement("MSH.6");
			MSH.appendChild(RecivingFacilities);
			
			Element RecivingFacility = doc.createElement("MSH.6.1");
			RecivingFacility.appendChild(doc.createTextNode("RADSPA"));//Medsynaptic
			RecivingFacilities.appendChild(RecivingFacility);
			
			Element Dateandtimeofmessage= doc.createElement("MSH.7");
			MSH.appendChild(Dateandtimeofmessage);
			
			Element Datetimeofmessage = doc.createElement("MSH.7.1");
			Datetimeofmessage.appendChild(doc.createTextNode(sdf1.format(currDate)));//dynamic //
			Dateandtimeofmessage.appendChild(Datetimeofmessage);
			
			Element security = doc.createElement("MSH.8");
			MSH.appendChild(security);
			 
			Element MessageType = doc.createElement("MSH.9");
			MSH.appendChild(MessageType);
		
			Element Type = doc.createElement("MSH.9.1");
			Type.appendChild(doc.createTextNode("ADT"));//dynamic name:MSHEVENTTYPE eg:ADT//
			MessageType.appendChild(Type);
			
			Element MessageEventType = doc.createElement("MSH.9.2");
			MessageEventType.appendChild(doc.createTextNode(messageType));//sub field of MSHEVENTTYPE ^A01/
			MessageType.appendChild(MessageEventType);
					
			Element MessagecontrolID = doc.createElement("MSH.10");
			MSH.appendChild(MessagecontrolID);
			Element MessagecontrolID1 = doc.createElement("MSH.10.1");
			MessagecontrolID1.appendChild(doc.createTextNode(""));//check
			MessagecontrolID.appendChild(MessagecontrolID1);
			
			Element ProcessingID = doc.createElement("MSH.11");
			MSH.appendChild(ProcessingID);
			Element ProcessingID1 = doc.createElement("MSH.11.1");
			ProcessingID1.appendChild(doc.createTextNode("p"));
			ProcessingID.appendChild(ProcessingID1);
			 
			Element VersionID = doc.createElement("MSH.12");
			MSH.appendChild(VersionID);
			Element VersionID1 = doc.createElement("MSH.12.1");
			VersionID1.appendChild(doc.createTextNode("2.3.1"));
			VersionID.appendChild(VersionID1);
			
			Element Event = doc.createElement("EVN");
			HL7Message.appendChild(Event);
			
			Element Eventtypecode = doc.createElement("EVN.1");
			Event.appendChild(Eventtypecode);
	
			Element Eventtypecode1 = doc.createElement("EVN.1.1");
			Eventtypecode1.appendChild(doc.createTextNode(messageType));//Event type code length:3//
			Eventtypecode.appendChild(Eventtypecode1);
			
			Element Eventtypecode2 = doc.createElement("EVN.2");
			Event.appendChild(Eventtypecode2);
	
			Element Eventtypecode21 = doc.createElement("EVN.2.1");
			Eventtypecode21.appendChild(doc.createTextNode(sdf1.format(currDate)));//Event type code length:3//
			Eventtypecode2.appendChild(Eventtypecode21);
		
			Element pid = doc.createElement("PID");
			HL7Message.appendChild(pid);
			
			Element setid = doc.createElement("PID.1");
			pid.appendChild(setid);
					
			Element Patientid = doc.createElement("PID.2");
			pid.appendChild(Patientid);
			
	
			Element HISID = doc.createElement("PID.3");
			pid.appendChild(HISID);
			
			Element HISIDOFPATIENT = doc.createElement("PID.3.1");
			String patId	=	pat.getPatientId();
			HISIDOFPATIENT.appendChild(doc.createTextNode(patId));//dynamic length=80//
			HISID.appendChild(HISIDOFPATIENT);
			
			Element AlternatepatientID = doc.createElement("PID.4");
			pid.appendChild(AlternatepatientID);
			
			Element Patientname = doc.createElement("PID.5");
			pid.appendChild(Patientname);//lngth:255 upto degree//
			 
			Element Familyname = doc.createElement("PID.5.1");			
			if(pat.getFirstName()!=null && !pat.getFirstName().equals("") ){
				 
				String name	=	pat.getFirstName();
				if(pat.getMiddleName()!=null && !pat.getMiddleName().equals("")){
					name	=	name+" "+pat.getMiddleName();
				}
				Familyname.appendChild(doc.createTextNode(name));//dynamic First Name//
			}else{
				Familyname.appendChild(doc.createTextNode(""));
			}
			Patientname.appendChild(Familyname);			
			
			
			Element givenname = doc.createElement("PID.5.2");			
			if(pat.getLastName()!=null && !pat.getLastName().equals("") ){
				givenname.appendChild(doc.createTextNode(pat.getLastName()));//dynamic Sur Name Initials//
			}else{
				givenname.appendChild(doc.createTextNode("."));
			}
			Patientname.appendChild(givenname);
			
			Element PID3 = doc.createElement("PID.5.3");
			Patientname.appendChild(PID3);
			
			Element suffix = doc.createElement("PID.5.4");//If captured from front End,then we need to include
			Patientname.appendChild(suffix);
			
			Element patEmpty = doc.createElement("PID.5.5");//If captured from front End,then we need to include
			Patientname.appendChild(patEmpty);
			
			Element degree = doc.createElement("PID.5.6");
			if(pat.getMasterTitleTbl()!=null && pat.getMasterTitleTbl().getTitleDesc()!=null ){
				degree.appendChild(doc.createTextNode(pat.getMasterTitleTbl().getTitleDesc()));//dynamic First Name//
			}else{
				degree.appendChild(doc.createTextNode(""));//dynamic Initials
			}
			Patientname.appendChild(degree);
			
			Element PID5 = doc.createElement("PID.6");//or mothers medain name lngth//
			pid.appendChild(PID5);
			
			Element DOB = doc.createElement("PID.7");
			pid.appendChild(DOB);
			 
			Element Dateofbirth = doc.createElement("PID.7.1");//yyyyMMdd
			if(pat.getDob()!=null && !pat.getDob().equals("") ){
				Dateofbirth.appendChild(doc.createTextNode(sdf.format(pat.getDob())));
			}else{
				Dateofbirth.appendChild(doc.createTextNode(""));
			}
			DOB.appendChild(Dateofbirth);
			
			Element Sex = doc.createElement("PID.8");
			pid.appendChild(Sex);
			
			Element SEX = doc.createElement("PID.8.1");
			if(pat.getMasterGenderTbl()!=null && pat.getMasterGenderTbl().getGenderDesc()!=null ){
				if(pat.getMasterGenderTbl().getGenderDesc().equalsIgnoreCase("Female")){
					SEX.appendChild(doc.createTextNode("F"));
				}else if(pat.getMasterGenderTbl().getGenderDesc().equalsIgnoreCase("Male")){
					SEX.appendChild(doc.createTextNode("M"));
				}
			}else{
				SEX.appendChild(doc.createTextNode("U"));//dynamic lngth:1 values:f,m,u//
			}
			Sex.appendChild(SEX);
			
			Element Patientalias = doc.createElement("PID.9");//Patient alias
			pid.appendChild(Patientalias);
			
			Element Race = doc.createElement("PID.10");//Race
			pid.appendChild(Race);
			
			
			Element Patientaddress= doc.createElement("PID.11");
			pid.appendChild(Patientaddress);
			
			Element Streetandnumber = doc.createElement("PID.11.1");
			if(pat.getCorrHsno()!=null){
				Streetandnumber.appendChild(doc.createTextNode(pat.getCorrHsno()));
			}else{
				Streetandnumber.appendChild(doc.createTextNode(""));//dynamic lnth:255,//
			}
			Patientaddress.appendChild(Streetandnumber);
			
			Element Patient= doc.createElement("PID.11.2");
			Patientaddress.appendChild(Patient);
			
			Element city = doc.createElement("PID.11.3");
			Patientaddress.appendChild(city);
			
			Element Patient1= doc.createElement("PID.11.4");//Town
			if(pat.getCorrCity()!=null){
				Patient1.appendChild(doc.createTextNode(pat.getCorrCity()));
			}else{
				Patient1.appendChild(doc.createTextNode(""));//dynamic lngth:44,//
			}
			Patientaddress.appendChild(Patient1);
			
			Element ZIP = doc.createElement("PID.11.5");
			if(pat.getCorrPincode()!=null){
				ZIP.appendChild(doc.createTextNode(pat.getCorrPincode()));
			}else{
				ZIP.appendChild(doc.createTextNode(""));//dynamic lngth:15//
			}
			Patientaddress.appendChild(ZIP);
			 
			Element countrycodev = doc.createElement("PID.11.6");
			if(pat.getMasterCountryTbl()!=null && pat.getMasterCountryTbl().getCountryCode()!=null){
				countrycodev.appendChild(doc.createTextNode(pat.getMasterCountryTbl().getCountryCode()));
			}else{
				countrycodev.appendChild(doc.createTextNode(""));//dynamic lngth:3 char//
			}
			Patientaddress.appendChild(countrycodev);
				
			Element Countycode2 = doc.createElement("PID.12");//Additional Country Code
			pid.appendChild(Countycode2);
			
			Element Phonenumberhome = doc.createElement("PID.13");
			pid.appendChild(Phonenumberhome);
			
			Element Homephone = doc.createElement("PID.13.1");
			if(pat.getMobile()!=null){
				Homephone.appendChild(doc.createTextNode(pat.getMobile()));
			}else{
				Homephone.appendChild(doc.createTextNode(""));//dynamic lngth:40 eg:(07348)9861-44//
			}
			Phonenumberhome.appendChild(Homephone);
			
			Element Phonenumberbusiness = doc.createElement("PID.14");//Bussiness Phone number
			pid.appendChild(Phonenumberbusiness);
			
			Element Languagepatient= doc.createElement("PID.15");
			if(pat.getMasterLanguageTbl()!=null && pat.getMasterLanguageTbl().getLanguageCode()!=null){
				Languagepatient.appendChild(doc.createTextNode(pat.getMasterLanguageTbl().getLanguageCode()));
			}else{
				Languagepatient.appendChild(doc.createTextNode(""));//dynamic lngth:10,eg:it for Italian//
			}
			pid.appendChild(Languagepatient);
			
			Element Maritalstatus = doc.createElement("PID.16");
			if(pat.getMaritalStatus()!=null && pat.getMaritalStatus().equalsIgnoreCase("Married")){
				Maritalstatus.appendChild(doc.createTextNode("v"));
			}else{
				Maritalstatus.appendChild(doc.createTextNode(""));
			}
			pid.appendChild(Maritalstatus);
			 
			Element religion = doc.createElement("PID.17");
			if(pat.getMasterReligionTbl()!=null && pat.getMasterReligionTbl().getReligionDesc()!=null){
				religion.appendChild(doc.createTextNode(pat.getMasterReligionTbl().getReligionDesc()));
			}else{
				religion.appendChild(doc.createTextNode(""));
			}
			pid.appendChild(religion);
	
			Element pv1 = doc.createElement("PV1");
			HL7Message.appendChild(pv1);
			
			Element SetIDpatientvisit = doc.createElement("PV1.1");
			pv1.appendChild(SetIDpatientvisit);
	
			Element Patientclass = doc.createElement("PV1.2");
			pv1.appendChild(Patientclass);
			
			// write the content into xml file
			TransformerFactory transformerFactory = TransformerFactory.newInstance();
			Transformer transformer = transformerFactory.newTransformer();
			transformer.setOutputProperty(OutputKeys.INDENT, "yes");
			//transformer.setOutputProperty(OutputKeys.METHOD, "xml");
			transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "4");
			DOMSource source = new DOMSource(doc);
			
			
			
			String path1			=	System.getProperty("java.io.tmpdir");//Getting System Temp Folder Location
			String uploadFileName	=	"PATRAD".concat(sdf2.format(currDate).concat(".txt"));//cuurdate.txt
			StreamResult result 	= new StreamResult(new File(path1,uploadFileName));
			 
	        transformer.transform(source, result);
			
			/*
			 * Transfer To FTP Sender Folder
			 */
			FTPClient client = new FTPClient();
	        FileInputStream fis = null;
	        try {
	        	 
	        	String ipAddress	=	util.getPropertyValueByPropertyFileAndPropertyName("mirthProperties.properties","ftpURL");
	        	String userName		=	util.getPropertyValueByPropertyFileAndPropertyName("mirthProperties.properties","userName");
	        	String password		=	util.getPropertyValueByPropertyFileAndPropertyName("mirthProperties.properties","ftpPassword");
	            
	        	client.connect(ipAddress);//FTP URL
	            boolean login	=	client.login(userName, password);//FTP loginId,Password
	            
	            if(login){
	            	
	            	//
	                // Create an InputStream of the file to be uploaded
	                //
	            	String OS = System.getProperty("os.name", "generic").toLowerCase();
	            	String filePath="";
	            	if(OS.indexOf("nux") >= 0){
	            		filePath = System.getProperty("java.io.tmpdir")+"/"+uploadFileName;
	            	}else{
	            		filePath = System.getProperty("java.io.tmpdir")+uploadFileName;
	            	}
	            	
	                fis = new FileInputStream(filePath);
	                //
	                // Store file to server
	                //
	                boolean uploaded	=	client.storeFile(uploadFileName, fis);
	                
	                if (uploaded) {  
	                	  
	                	fis.close();
	                	File del	=	new File(System.getProperty("java.io.tmpdir"),uploadFileName);
	                	boolean delFlag	=	del.delete();
	                	if(delFlag){
	                		
	                	}else{
	                		
	                	}
	                } else {  
	                	  
	                }
	            }
	            client.logout();
	        } catch (IOException e) {
	            e.printStackTrace();
	        } finally {
	            try {
	                if (fis != null) {
	                    fis.close();
	                }
	                client.disconnect();
	            } catch (IOException e) {
	                e.printStackTrace();
	            }
	        }
 
		 } catch (Exception pce) {
			pce.printStackTrace();
			log.error(pce);
		 } 
		 //return true;
	}
	

	public String getLabTestParamAssignList(String matSerID){
		LabInterFaceDAO labIntrDao	=	new LabInterFaceDAO();
		
		
		String statusOfTest	=	"DONE";
		String statusOfTest1	=	"";
		try{
			String mtposMaraVal	=	util.getIDFromDesc("materialServiceSpId", "mtposMara", "MsMatServiceHeaderSpTbl",matSerID);
			 
			if(mtposMaraVal!=null && !mtposMaraVal.equals("")){
				if(mtposMaraVal.equalsIgnoreCase("ZLEI")){ //Panel
					//ArrayList panel	=	util.tableDetails("MasterTestPanelTbl", "msMatServiceHeaderSpTblByMaterialServicePanel.materialServiceSpId", matSerID);
					ArrayList<MasterTestPanelTbl> panel	=	getTestPanelsActiveList(matSerID);
					if(panel!=null && panel.size()>0){
						Iterator panelIt	=	panel.iterator();
						while (panelIt.hasNext()) {
							MasterTestPanelTbl panelObj = (MasterTestPanelTbl) panelIt.next();
							if(panelObj.getMsMatServiceHeaderSpTblByMaterialServiceTest()!=null && panelObj.getMsMatServiceHeaderSpTblByMaterialServiceTest().getMtposMara()!=null && panelObj.getMsMatServiceHeaderSpTblByMaterialServiceTest().getMtposMara().equals("ZER1")){ //TestGroup
								//ArrayList grpList	=	util.tableDetails("MasterTestgroupTestTbl", "masterTestgroupTbl.msMatServiceHeaderSpTbl.materialServiceSpId", panelObj.getMsMatServiceHeaderSpTblByMaterialServiceTest().getMaterialServiceSpId());
								ArrayList grpList	=	(ArrayList<MasterTestgroupTestTbl>)getTestGroupActiveList(panelObj.getMsMatServiceHeaderSpTblByMaterialServiceTest().getMaterialServiceSpId());
								Iterator grpItr	=	grpList.iterator();
								while (grpItr.hasNext()) {
									MasterTestgroupTestTbl	grpTest	=	(MasterTestgroupTestTbl) grpItr.next();
									if(grpTest.getMasterTestTbl()!=null){
										Integer paramVal = labIntrDao.getParamID(grpTest.getMasterTestTbl().getTestId());
										if(paramVal!=null && paramVal!=0){
											//Test param Assign already done
											 
										}else{
											if(statusOfTest1.equals("")){
												statusOfTest1 = grpTest.getMasterTestTbl().getTestDesc();
											}else{
												statusOfTest1 = statusOfTest1+", "+grpTest.getMasterTestTbl().getTestDesc();
											}
										}
									}
								}
								if(!statusOfTest1.equals("")){
									//statusOfTest = "Test and Parameter Assignment Not Done for following Service(s) "+statusOfTest1;
									statusOfTest = statusOfTest1;
								}
							}else{ //Tests
								ArrayList<MasterTestTbl> grpList2	=	(ArrayList<MasterTestTbl>)util.tableDetailsList("MasterTestTbl", "msMatServiceHeaderSpTbl.materialServiceSpId", panelObj.getMsMatServiceHeaderSpTblByMaterialServiceTest().getMaterialServiceSpId(),"","","","");
								
								if(grpList2!=null && grpList2.size()>0){
									Iterator<MasterTestTbl> iii	=	grpList2.iterator();
									while(iii.hasNext()){
										MasterTestTbl	mtt=	(MasterTestTbl)iii.next();
										Integer paramVal = labIntrDao.getParamID(mtt.getTestId());
										if(paramVal!=null && paramVal!=0){
											//Test param Assign already done
											 
										}else{
											if(statusOfTest1.equals("")){
												statusOfTest1 = mtt.getTestDesc();
											}else{									
												statusOfTest1 = statusOfTest1+", "+mtt.getTestDesc();
											}
										}
									}
									if(!statusOfTest1.equals("")){
										//statusOfTest = "Test and Parameter Assignment Not Done for following Service(s) "+statusOfTest1;
										statusOfTest = statusOfTest1;
									}
								}
							}
						}
					}
				}else if(mtposMaraVal.equalsIgnoreCase("ZER1")){
				//	ArrayList grpList	=	util.tableDetails("MasterTestgroupTestTbl", "masterTestgroupTbl.msMatServiceHeaderSpTbl.materialServiceSpId",  matSerID);
					ArrayList grpList	=	(ArrayList<MasterTestgroupTestTbl>)getTestGroupActiveList(matSerID);
					 
					
					Iterator grpItr	=	grpList.iterator();
					while (grpItr.hasNext()) {
						MasterTestgroupTestTbl	grpTest	=	(MasterTestgroupTestTbl) grpItr.next();
						if(grpTest.getMasterTestTbl()!=null){
							Integer paramVal = labIntrDao.getParamID(grpTest.getMasterTestTbl().getTestId());
							if(paramVal!=null && paramVal!=0){
								//Test param Assign already done
								 
							}else{
								if(statusOfTest1.equals("")){
									statusOfTest1 = grpTest.getMasterTestTbl().getTestDesc();
								}else{									
									statusOfTest1 = statusOfTest1+", "+grpTest.getMasterTestTbl().getTestDesc();
								}
							}
							
						}
					}
					if(!statusOfTest1.equals("")){
						//statusOfTest = "Test and Parameter Assignment Not Done for following Service(s) "+statusOfTest1;
						statusOfTest = statusOfTest1;
					}
				}else{
					ArrayList<MasterTestTbl> grpList2	=	(ArrayList<MasterTestTbl>)util.tableDetailsList("MasterTestTbl", "msMatServiceHeaderSpTbl.materialServiceSpId", matSerID,"","","","");
					
					if(grpList2!=null && grpList2.size()>0){
						Iterator<MasterTestTbl> iii	=	grpList2.iterator();
						while(iii.hasNext()){
							MasterTestTbl	mtt		=	(MasterTestTbl)iii.next();
							Integer paramVal 		= 	labIntrDao.getParamID(mtt.getTestId());
							if(paramVal!=null && paramVal!=0){
								//Test param Assign already done
								 
							}else{
								if(statusOfTest1.equals("")){
									statusOfTest1 = mtt.getTestDesc();
								}else{									
									statusOfTest1 = statusOfTest1+", "+mtt.getTestDesc();
								}
							}
						}
						if(!statusOfTest1.equals("")){
							//statusOfTest = "Test and Parameter Assignment Not Done for following Service(s) "+statusOfTest1;
							statusOfTest = statusOfTest1;
						}
					}
				}
			}
		}catch(Exception e){
			e.printStackTrace();
			log.error(e);
		}
		return statusOfTest;
	}
	
	/**
	 * Govind
     * @param getting object from table.
     * @return ArrayList.
     */
	public ArrayList getTestGroupActiveList(String serviceID) {
		
		ArrayList<MasterTestgroupTestTbl> list						  =	   null;
		Session session 			  =	   HibernateUtil.getSessionFactory().openSession();
		try {
			list						  =	   new ArrayList();
			session.beginTransaction();	
				
			list 						  =    (ArrayList<MasterTestgroupTestTbl>)session.createQuery("from MasterTestgroupTestTbl g where g.masterTestgroupTbl.msMatServiceHeaderSpTbl.materialServiceSpId ='"+serviceID+"' and  g.activeFlag=1 order by rank asc " ).list();
			
			session.getTransaction().commit();
		}catch(Exception e){
			log.error(e);
			e.printStackTrace();
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}		
		return list;		
	}
	
	/**
	 * Govind
     * @param getting object from table .
     * @return ArrayList.
     */
	public ArrayList getTestPanelsActiveList(String serviceID) {
		
		ArrayList<MasterTestPanelTbl> list						  =	   null;
		Session session 			  =	   HibernateUtil.getSessionFactory().openSession();
		try {
			list						  =	   new ArrayList();
			session.beginTransaction();	
				
			list 						  =    (ArrayList<MasterTestPanelTbl>)session.createQuery("from MasterTestPanelTbl g where g.msMatServiceHeaderSpTblByMaterialServicePanel.materialServiceSpId ='"+serviceID+"' and  g.activeFlag=1 order by rank asc " ).list();
			
			session.getTransaction().commit();
		}catch(Exception e){
			log.error(e);
			e.printStackTrace();
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}		
		return list;		
	}
	public EmpDetailsTbl getEmployeeMobileNumber(Long employeeId) {
		EmpDetailsTbl number = null;
		Session session 			  =	   HibernateUtil.getSessionFactory().openSession();
		try {
			
			session.beginTransaction();	
				
			 number =(EmpDetailsTbl) session.createQuery("from EmpDetailsTbl p where p.employeeId='"+employeeId+"'").uniqueResult();
			
			session.getTransaction().commit();
		}catch(Exception e){
			log.error(e);
			e.printStackTrace();
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}		
		return number;
	}
	public PatientDetailsTbl getPatDetails(String episodeId) {
		PatientDetailsTbl number = null;
		Session session 			  =	   HibernateUtil.getSessionFactory().openSession();
		try {
			
			session.beginTransaction();	
				
			 number =(PatientDetailsTbl) session.createQuery("select p.patientDetailsTbl from EpisodeDetailsTbl p where p.episodeId='"+episodeId+"'").uniqueResult();
			
			session.getTransaction().commit();
		}catch(Exception e){
			log.error(e);
			e.printStackTrace();
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}		
		return number;
	}
	
	//Added by srikar for opd registration scrren
	public void createRadiologyXMLFileFORCancellation(EpisodeServiceRenderedTbl episode) {
		
		
		Date currDate	=	new Date();
		SimpleDateFormat sdf	=	new SimpleDateFormat("yyyyMMdd");
		SimpleDateFormat sdf1	=	new SimpleDateFormat("yyyyMMddHHmmss");
		SimpleDateFormat sdf2	=	new SimpleDateFormat("yyyyMMdd-HHmmssSSS");
		
		try {
			
			DocumentBuilderFactory docFactory = DocumentBuilderFactory.newInstance();
			DocumentBuilder docBuilder = docFactory.newDocumentBuilder();
		
			Document doc = docBuilder.newDocument();
			Element HL7Message= doc.createElement("HL7Message");
			doc.appendChild(HL7Message);
			
			Element MSH = doc.createElement("MSH");
			HL7Message.appendChild(MSH);
			
			Element Fieldsaperator = doc.createElement("MSH.1");
			Fieldsaperator.appendChild(doc.createTextNode("|"));
			MSH.appendChild(Fieldsaperator);
 
		
			Element Encodingcharacters = doc.createElement("MSH.2");
			Encodingcharacters.appendChild(doc.createTextNode("^~\\&"));//Anil
			MSH.appendChild(Encodingcharacters);
	 
			Element SendingApplications = doc.createElement("MSH.3");
			MSH.appendChild(SendingApplications);
		
			Element SendingApplication = doc.createElement("MSH.3.1");
			SendingApplication.appendChild(doc.createTextNode("HIS"));
			SendingApplications.appendChild(SendingApplication);
	 
			
			Element SendingFacilities = doc.createElement("MSH.4");
			MSH.appendChild(SendingFacilities);
	
			Element SendingFacility = doc.createElement("MSH.4.1");
			SendingFacility.appendChild(doc.createTextNode("CGSL-NEURAHIS"));
			SendingFacilities.appendChild(SendingFacility);
			
			Element RecivingApplications = doc.createElement("MSH.5");
			MSH.appendChild(RecivingApplications);
	 
			Element RecivingApplication = doc.createElement("MSH.5.1");
			RecivingApplication.appendChild(doc.createTextNode("RIS"));
			RecivingApplications.appendChild(RecivingApplication);
			
			Element RecivingFacilities= doc.createElement("MSH.6");
			MSH.appendChild(RecivingFacilities);
			
			Element RecivingFacility = doc.createElement("MSH.6.1");
			RecivingFacility.appendChild(doc.createTextNode("RADSPA"));
			RecivingFacilities.appendChild(RecivingFacility);
			
			Element Dateandtimeofmessage= doc.createElement("MSH.7");
			MSH.appendChild(Dateandtimeofmessage);
			
			Element Datetimeofmessage = doc.createElement("MSH.7.1");
			Datetimeofmessage.appendChild(doc.createTextNode(sdf1.format(currDate)));//dynamic //
			Dateandtimeofmessage.appendChild(Datetimeofmessage);
			
			Element security = doc.createElement("MSH.8");
			MSH.appendChild(security);
			
			Element MessageType = doc.createElement("MSH.9");
			MSH.appendChild(MessageType);
		
			Element Type = doc.createElement("MSH.9.1");
			Type.appendChild(doc.createTextNode("ORM"));//dynamic name:MSHEVENTTYPE eg:ADT//
			MessageType.appendChild(Type);
			
			Element MessageEventType = doc.createElement("MSH.9.2");
			MessageEventType.appendChild(doc.createTextNode("001"));//sub field of MSHEVENTTYPE ^A01/
			MessageType.appendChild(MessageEventType);
					
			Element MessagecontrolID = doc.createElement("MSH.10");
			MSH.appendChild(MessagecontrolID);
			Element MessagecontrolID1 = doc.createElement("MSH.10.1");
			MessagecontrolID1.appendChild(doc.createTextNode(episode.getServiceRenderedId().toString()));//dynamic length:20 eg:YK003000P1//service Render Id
			MessagecontrolID.appendChild(MessagecontrolID1);
			
			Element ProcessingID = doc.createElement("MSH.11");
			MSH.appendChild(ProcessingID);
			Element ProcessingID1 = doc.createElement("MSH.11.1");
			ProcessingID1.appendChild(doc.createTextNode("p"));
			ProcessingID.appendChild(ProcessingID1);
			
			Element VersionID = doc.createElement("MSH.12");
			MSH.appendChild(VersionID);
			Element VersionID1 = doc.createElement("MSH.12.1");
			VersionID1.appendChild(doc.createTextNode("2.3"));
			VersionID.appendChild(VersionID1);
			
			Element Sequencenumber = doc.createElement("MSH.13");
			MSH.appendChild(Sequencenumber);
			
			Element Continuationpointer = doc.createElement("MSH.14");
			MSH.appendChild(Continuationpointer);
			
			
			Element Acceptacknowledgementtype = doc.createElement("MSH.15");
			MSH.appendChild(Acceptacknowledgementtype);
			Element Acceptacknowledgementtype1 = doc.createElement("MSH.15.1");
			Acceptacknowledgementtype1.appendChild(doc.createTextNode("NE"));
			Acceptacknowledgementtype.appendChild(Acceptacknowledgementtype1);
	
			/* 
		  	Element Event = doc.createElement("EVN");
			HL7Message.appendChild(Event);
			
			Element Eventtypecode = doc.createElement("EVN.1");
			Event.appendChild(Eventtypecode);
	
			Element Eventtypecode1 = doc.createElement("EVN.1.1");
			Eventtypecode1.appendChild(doc.createTextNode("001"));//Event type code length:3//
			Eventtypecode.appendChild(Eventtypecode1);
			*/
			
			
			
			/*Element daeTimeOfEvent = doc.createElement("Datetimeofevent");  Not there in Final3
			Event.appendChild(daeTimeOfEvent);
	
			Element daeTimeOfEvent1 = doc.createElement("Datetimeofevent.1");
			daeTimeOfEvent1.appendChild(doc.createTextNode(sdf1.format(currDate)));//Event type code length:3//
			daeTimeOfEvent.appendChild(daeTimeOfEvent1);
			
			Element daeTimeOfPlannedEvent = doc.createElement("Datetimeplannedevent");
			Event.appendChild(daeTimeOfPlannedEvent);
	
			Element daeTimeOfPlannedEvent1 = doc.createElement("Datetimeplannedevent.1");
			daeTimeOfPlannedEvent1.appendChild(doc.createTextNode(sdf1.format(currDate)));//Event type code length:3//
			daeTimeOfPlannedEvent.appendChild(daeTimeOfPlannedEvent1);*/
		
			
		
			Element pid = doc.createElement("PID");
			HL7Message.appendChild(pid);
			
			Element setid = doc.createElement("PID.1");
			pid.appendChild(setid);
					
			Element Patientid = doc.createElement("PID.2");
			pid.appendChild(Patientid);
			
	
			Element HISID = doc.createElement("PID.3");
			pid.appendChild(HISID);
			
			Element HISIDOFPATIENT = doc.createElement("PID.3.1");
			String patId	=	episode.getPatientDetailsTbl().getPatientId();
			//String id		=	"GK0000"+patId.substring(4);
			//
			HISIDOFPATIENT.appendChild(doc.createTextNode(patId));//dynamic length=80//
			HISID.appendChild(HISIDOFPATIENT);
			
			Element AlternatepatientID = doc.createElement("PID.4");
			pid.appendChild(AlternatepatientID);
			
			Element Patientname = doc.createElement("PID.5");
			pid.appendChild(Patientname);//lngth:255 upto degree//
			
			Element Familyname = doc.createElement("PID.5.1");
			
			if(episode.getPatientDetailsTbl().getLastName()!=null && !episode.getPatientDetailsTbl().getLastName().equals("") ){
				Familyname.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getLastName()));//dynamic Sur Name Initials//
			}else{
				Familyname.appendChild(doc.createTextNode("."));
			}
			Patientname.appendChild(Familyname);
			
			
			Element givenname = doc.createElement("PID.5.2");
			if(episode.getPatientDetailsTbl().getFirstName()!=null && !episode.getPatientDetailsTbl().getFirstName().equals("") ){
				String name	=	episode.getPatientDetailsTbl().getFirstName();
				if(episode.getPatientDetailsTbl().getMiddleName()!=null && !episode.getPatientDetailsTbl().getMiddleName().equals("")){
					name	=	name+" "+episode.getPatientDetailsTbl().getMiddleName();
				}
				givenname.appendChild(doc.createTextNode(name));//dynamic First Name//
			}else{
				givenname.appendChild(doc.createTextNode(""));
			}
			Patientname.appendChild(givenname);
			
			Element PID3 = doc.createElement("PID.5.3");
			Patientname.appendChild(PID3);
			
			Element suffix = doc.createElement("PID.5.4");//If captured from front End,then we need to include
			Patientname.appendChild(suffix);
			
			Element patEmpty = doc.createElement("PID.5.5");//If captured from front End,then we need to include
			Patientname.appendChild(patEmpty);
			
			Element degree = doc.createElement("PID.5.6");
			if(episode.getPatientDetailsTbl().getMasterTitleTbl()!=null && episode.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc()!=null ){
				degree.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc()));//dynamic First Name//
			}else{
				degree.appendChild(doc.createTextNode(""));//dynamic Initials
			}
			Patientname.appendChild(degree);
			
			Element PID5 = doc.createElement("PID.6");//or mothers medain name lngth//
			pid.appendChild(PID5);
			
			Element DOB = doc.createElement("PID.7");
			pid.appendChild(DOB);
			
			Element Dateofbirth = doc.createElement("PID.7.1");//yyyyMMdd
			if(episode.getPatientDetailsTbl().getDob()!=null && !episode.getPatientDetailsTbl().getDob().equals("") ){
				Dateofbirth.appendChild(doc.createTextNode(sdf.format(episode.getPatientDetailsTbl().getDob())));
			}else{
				Dateofbirth.appendChild(doc.createTextNode(""));
			}
			DOB.appendChild(Dateofbirth);
			
			Element Sex = doc.createElement("PID.8");
			pid.appendChild(Sex);
			
			Element SEX = doc.createElement("PID.8.1");
			if(episode.getPatientDetailsTbl().getMasterGenderTbl()!=null && episode.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()!=null ){
				if(episode.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equalsIgnoreCase("Female")){
					SEX.appendChild(doc.createTextNode("F"));
				}else if(episode.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equalsIgnoreCase("Male")){
					SEX.appendChild(doc.createTextNode("M"));
				}
			}else{
				SEX.appendChild(doc.createTextNode("U"));//dynamic lngth:1 values:f,m,u//
			}
			Sex.appendChild(SEX);
			
			
			Element Patientalias = doc.createElement("PID.9");//Patient alias
			pid.appendChild(Patientalias);
			
			Element Race = doc.createElement("PID.10");//Race
			pid.appendChild(Race);
			
			/*Element Race1 = doc.createElement("Race.1");
			Race1.appendChild(doc.createTextNode("R1"));
			Race.appendChild(Race1);
			
			Element Race2 = doc.createElement("Race.2");
			Race2.appendChild(doc.createTextNode("Asian"));
			Race.appendChild(Race2);*/
			
			Element Patientaddress= doc.createElement("PID.11");
			pid.appendChild(Patientaddress);
			
			Element Streetandnumber = doc.createElement("PID.11.1");
			if(episode.getPatientDetailsTbl().getCorrHsno()!=null){
				Streetandnumber.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getCorrHsno()));
			}else{
				Streetandnumber.appendChild(doc.createTextNode(""));//dynamic lnth:255,//
			}
			Patientaddress.appendChild(Streetandnumber);
			
			Element Patient= doc.createElement("PID.11.2");
			Patientaddress.appendChild(Patient);
			
			Element city = doc.createElement("PID.11.3");
			/*if(episode.getPatientDetailsTbl().getCorrCity()!=null){
				city.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getCorrCity()));
			}else{
				city.appendChild(doc.createTextNode(""));//dynamic lngth:44,//
			}*/
			Patientaddress.appendChild(city);
			
			Element Patient1= doc.createElement("PID.11.4");//Town
			if(episode.getPatientDetailsTbl().getCorrCity()!=null){
				Patient1.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getCorrCity()));
			}else{
				Patient1.appendChild(doc.createTextNode(""));//dynamic lngth:44,//
			}
			Patientaddress.appendChild(Patient1);
			
			Element ZIP = doc.createElement("PID.11.5");
			if(episode.getPatientDetailsTbl().getCorrPincode()!=null){
				ZIP.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getCorrPincode()));
			}else{
				ZIP.appendChild(doc.createTextNode(""));//dynamic lngth:15//
			}
			Patientaddress.appendChild(ZIP);
			
			Element countrycodev = doc.createElement("PID.11.6");
			if(episode.getPatientDetailsTbl().getMasterCountryTbl()!=null && episode.getPatientDetailsTbl().getMasterCountryTbl().getCountryCode()!=null){
				countrycodev.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getMasterCountryTbl().getCountryCode()));
			}else{
				countrycodev.appendChild(doc.createTextNode(""));//dynamic lngth:3 char//
			}
			Patientaddress.appendChild(countrycodev);
				
			Element Countycode2 = doc.createElement("PID.12");//Additional Country Code
			pid.appendChild(Countycode2);
			
			Element Phonenumberhome = doc.createElement("PID.13");
			pid.appendChild(Phonenumberhome);
			
			Element Homephone = doc.createElement("PID.13.1");
			if(episode.getPatientDetailsTbl().getMobile()!=null){
				Homephone.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getMobile()));
			}else{
				Homephone.appendChild(doc.createTextNode(""));//dynamic lngth:40 eg:(07348)9861-44//
			}
			Phonenumberhome.appendChild(Homephone);
			
			Element Phonenumberbusiness = doc.createElement("PID.14");//Bussiness Phone number
			pid.appendChild(Phonenumberbusiness);
			
			Element Languagepatient= doc.createElement("PID.15");
			if(episode.getPatientDetailsTbl().getMasterLanguageTbl()!=null && episode.getPatientDetailsTbl().getMasterLanguageTbl().getLanguageCode()!=null){
				Languagepatient.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getMasterLanguageTbl().getLanguageCode()));
			}else{
				Languagepatient.appendChild(doc.createTextNode(""));//dynamic lngth:10,eg:it for Italian//
			}
			pid.appendChild(Languagepatient);
			
			Element Maritalstatus = doc.createElement("PID.16");
			if(episode.getPatientDetailsTbl().getMaritalStatus()!=null && episode.getPatientDetailsTbl().getMaritalStatus().equalsIgnoreCase("Married")){
				Maritalstatus.appendChild(doc.createTextNode("v"));
			}else{
				Maritalstatus.appendChild(doc.createTextNode(""));
			}
			pid.appendChild(Maritalstatus);
			
			Element religion = doc.createElement("PID.17");
			if(episode.getPatientDetailsTbl().getMasterReligionTbl()!=null && episode.getPatientDetailsTbl().getMasterReligionTbl().getReligionDesc()!=null){
				religion.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getMasterReligionTbl().getReligionDesc()));
			}else{
				religion.appendChild(doc.createTextNode(""));
			}
			pid.appendChild(religion);
			
			Element Patientaccountnumber = doc.createElement("PID.18");
			pid.appendChild(Patientaccountnumber );
			
			Element Patientaccountnumberv = doc.createElement("PID.18.1");
			Patientaccountnumberv.appendChild(doc.createTextNode(""));//lngth:20 //Not required(1990834)
			Patientaccountnumber .appendChild(Patientaccountnumberv);
			
			Element Socialsecuritynumberpatient = doc.createElement("PID.19");
			pid.appendChild(Socialsecuritynumberpatient);
			
			Element Driverslicensenumberpatient = doc.createElement("PID.20");
			pid.appendChild(Driverslicensenumberpatient);
			
			Element Mothersidentifier = doc.createElement("PID.21");
			pid.appendChild(Mothersidentifier);
			Element Ethnicgroup = doc.createElement("PID.22");
			pid.appendChild(Ethnicgroup);
			Element Birthplace = doc.createElement("PID.23");
			pid.appendChild(Birthplace);
			Element Multiplebirthindicator= doc.createElement("PID.24");
			pid.appendChild(Multiplebirthindicator);
			Element Birthorder= doc.createElement("PID.25");
			pid.appendChild(Birthorder);
				
			Element Citizenship= doc.createElement("PID.26");
			pid.appendChild(Citizenship);
			
			Element Citizenshipv = doc.createElement("PID.26.1");
			Citizenshipv.appendChild(doc.createTextNode(""));//dynamic lnth:3,eg:D//Not Required(D)
			Citizenship.appendChild(Citizenshipv);
			
			Element Veteransmilitarystatus= doc.createElement("PID.27");
			pid.appendChild(Veteransmilitarystatus);
	
			Element Nationality= doc.createElement("PID.28");
			pid.appendChild(Nationality);
			
			Element Nationality1= doc.createElement("PID.28.1");
			if(episode.getPatientDetailsTbl().getMasterNationalityTbl()!=null && episode.getPatientDetailsTbl().getMasterNationalityTbl().getNationalityDesc()!=null){
				Nationality1.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getMasterNationalityTbl().getNationalityDesc()));
			}else{
				Nationality1.appendChild(doc.createTextNode(""));
			}
			Nationality.appendChild(Nationality1);
			
			Element PatientDeathDateandTime= doc.createElement("PID.29");
			pid.appendChild(PatientDeathDateandTime);		
	
					
			Element PatientDeathIndicator = doc.createElement("PID.30");
			pid.appendChild(PatientDeathIndicator);
			
			Element PatientDeathIndicatorv = doc.createElement("PID.30.1");
			PatientDeathIndicatorv.appendChild(doc.createTextNode(""));//lngth=1//Not Req(N)
			PatientDeathIndicator.appendChild(PatientDeathIndicatorv);
					
		
			Element pv1 = doc.createElement("PV1");
			HL7Message.appendChild(pv1);
	
			
			Element SetIDpatientvisit = doc.createElement("PV1.1");
			pv1.appendChild(SetIDpatientvisit);
	
			Element Patientclass = doc.createElement("PV1.2");
			pv1.appendChild(Patientclass);
			
			Element Patientclassv = doc.createElement("PV1.2.1");
			if(episode.getEpisodeDetailsTbl()!=null && episode.getEpisodeDetailsTbl().getEpisodeType()!=null){
			
				if(episode.getEpisodeDetailsTbl().getEpisodeType().equalsIgnoreCase("IPD")){
					Patientclassv.appendChild(doc.createTextNode("I"));//dynamic (inpatient I,Outpatient O, External X,Emergency E,Daycare D)
				}else if(episode.getEpisodeDetailsTbl().getEpisodeType().equalsIgnoreCase("DAC")){
					Patientclassv.appendChild(doc.createTextNode("D"));//dynamic (inpatient I,Outpatient O, External X,Emergency E,Daycare D)
				}else if(episode.getEpisodeDetailsTbl().getEpisodeType().equalsIgnoreCase("emg")){
					Patientclassv.appendChild(doc.createTextNode("E"));//dynamic (inpatient I,Outpatient O, External X,Emergency E,Daycare D)
				}else if(episode.getEpisodeDetailsTbl()!=null && episode.getEpisodeDetailsTbl().getEpisodeType()!=null && episode.getEpisodeDetailsTbl().getEpisodeType().equalsIgnoreCase("opd")){
					Patientclassv.appendChild(doc.createTextNode("O"));//dynamic (inpatient I,Outpatient O, External X,Emergency E,Daycare D)
				}else if(episode.getEpisodeDetailsTbl()!=null && episode.getEpisodeDetailsTbl().getEpisodeType()!=null && episode.getEpisodeDetailsTbl().getEpisodeType().equalsIgnoreCase("diag")){
					Patientclassv.appendChild(doc.createTextNode("G"));//dynamic (inpatient I,Outpatient O, External X,Emergency E,Daycare D)
				}else if(episode.getEpisodeDetailsTbl()!=null && episode.getEpisodeDetailsTbl().getEpisodeType()!=null && episode.getEpisodeDetailsTbl().getEpisodeType().equalsIgnoreCase("hlck")){
					Patientclassv.appendChild(doc.createTextNode("H"));//dynamic (inpatient I,Outpatient O, External X,Emergency E,Daycare D)
				}else if(episode.getEpisodeDetailsTbl()!=null && episode.getEpisodeDetailsTbl().getEpisodeType()!=null && episode.getEpisodeDetailsTbl().getEpisodeType().equalsIgnoreCase("proc")){
					Patientclassv.appendChild(doc.createTextNode("P"));//dynamic (inpatient I,Outpatient O, External X,Emergency E,Daycare D)
				}else{
					Patientclassv.appendChild(doc.createTextNode(""));
				}
			}else{
				Patientclassv.appendChild(doc.createTextNode(""));
			}
			Patientclass.appendChild(Patientclassv);
	
			Element Assignedpatientlocation = doc.createElement("PV1.3");
			pv1.appendChild(Assignedpatientlocation);
			
			Element Referralsource = doc.createElement("PV1.3.1");
			BookBedTbl book	=	null;
			if(episode.getEpisodeDetailsTbl()!=null ){
				book	=(BookBedTbl)util.getObjectWithTwoConditions("BookBedTbl", "episodeDetailsTbl.episodeId", episode.getEpisodeDetailsTbl().getEpisodeId(), "patientDetailsTbl.patientId", episode.getPatientDetailsTbl().getPatientId());
				if(book!=null && book.getMasterBedTbl()!=null && book.getMasterBedTbl().getNursingCategoryTbl()!=null && book.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl()!=null){
					Referralsource.appendChild(doc.createTextNode(book.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationCode()));//dynamic lngth:5 eg:NCH01//Not Required(NCH01)
				}else{
					Referralsource.appendChild(doc.createTextNode(""));
				}
			}else{
				Referralsource.appendChild(doc.createTextNode(""));
			}
			Assignedpatientlocation.appendChild(Referralsource);
	
			Element Assignedpatientlocation1 = doc.createElement("PV1.3.2");//bed no
			if(episode.getEpisodeDetailsTbl()!=null ){
				if(book!=null && book.getMasterBedTbl()!=null && book.getMasterBedTbl().getBedName()!=null){
					Assignedpatientlocation1.appendChild(doc.createTextNode(book.getMasterBedTbl().getBedName()));//dynamic lngth:5 eg:NCH01//Not Required(NCH01)
				}else{
					Assignedpatientlocation1.appendChild(doc.createTextNode(""));
				}
			}else{
				Assignedpatientlocation1.appendChild(doc.createTextNode(""));
			
			}
			Assignedpatientlocation.appendChild(Assignedpatientlocation1);
			
			Element Assignedpatientlocation2 = doc.createElement("PV1.3.3");
			Assignedpatientlocation.appendChild(Assignedpatientlocation2);
			Element Assignedpatientlocation3 = doc.createElement("PV1.3.4");
			Assignedpatientlocation.appendChild(Assignedpatientlocation3);
	
			Element Medicallocation = doc.createElement("PV1.3.5");//Dynamic Empty
			Medicallocation.appendChild(doc.createTextNode(""));
			Assignedpatientlocation.appendChild(Medicallocation);
	
			Element Admissiontype = doc.createElement("PV1.4");
			pv1.appendChild(Admissiontype);
			
			Element Admissiontypev = doc.createElement("PV1.4.1");
			Admissiontypev.appendChild(doc.createTextNode(""));//dynamic lngth=2// Not Required
			Admissiontype.appendChild(Admissiontypev);
	
			Element Preadmitnumber = doc.createElement("PV1.5");
			pv1.appendChild(Preadmitnumber);
	
			Element Priorpatientlocation = doc.createElement("PV1.6");
			pv1.appendChild(Priorpatientlocation);
			
			Element Priorpatientlocationv = doc.createElement("PV1.6.1");
			if(episode.getEpisodeDetailsTbl()!=null ){
				if(book!=null && book.getMasterBedTbl()!=null && book.getMasterBedTbl().getNursingCategoryTbl()!=null && book.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl()!=null){
					Priorpatientlocationv.appendChild(doc.createTextNode(book.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationCode()));//dynamic lngth:5 eg:NCH01//Not Required(NCH01)
				}else{
					Priorpatientlocationv.appendChild(doc.createTextNode(""));
				}
			}else{
				Priorpatientlocationv.appendChild(doc.createTextNode(""));
			}
			Priorpatientlocation.appendChild(Priorpatientlocationv);
	
			Element Attendingdoctor = doc.createElement("PV1.7");
			pv1.appendChild(Attendingdoctor);
			
			Element Referringdoctor = doc.createElement("PV1.8");
			pv1.appendChild(Referringdoctor);
			
			Element Referringdoctorv = doc.createElement("PV1.8.1");//Dynamic
			if(episode.getEpisodeDetailsTbl()!=null && episode.getEpisodeDetailsTbl().getRefDoctor()!=null){
				Referringdoctorv.appendChild(doc.createTextNode(episode.getEpisodeDetailsTbl().getRefDoctor()));
			}else{
				Referringdoctorv.appendChild(doc.createTextNode(""));
			}
			Referringdoctor.appendChild(Referringdoctorv);
	
	
			Element Consultingdoctor = doc.createElement("PV1.9");
			pv1.appendChild(Consultingdoctor);
			
			Element Hospitalservice = doc.createElement("PV1.10");
			pv1.appendChild(Hospitalservice);
	
	
			Element Hospitalservicev = doc.createElement("PV1.10.1");
			Hospitalservicev.appendChild(doc.createTextNode("y"));
			Hospitalservice.appendChild(Hospitalservicev);
	
			Element Temporarylocation = doc.createElement("PV1.11");
			pv1.appendChild(Temporarylocation);
	
			Element Preadmittestindicator = doc.createElement("PV1.12");
			pv1.appendChild(Preadmittestindicator);
	
			Element Readmissionindicator = doc.createElement("PV1.13");
			pv1.appendChild(Readmissionindicator);
	
			Element Admitsource = doc.createElement("PV1.14");
			pv1.appendChild(Admitsource);
	
			Element Ambulatorystatus = doc.createElement("PV1.15");
			pv1.appendChild(Ambulatorystatus);
			Element structuredprocedurerisks = doc.createElement("PV1.15.1");
			structuredprocedurerisks.appendChild(doc.createTextNode("secure"));
			Ambulatorystatus.appendChild(structuredprocedurerisks);
			
			Element VIPindicator = doc.createElement("PV1.16");
			pv1.appendChild(VIPindicator);
	
			Element Admittingdoctor = doc.createElement("PV1.17");
			pv1.appendChild(Admittingdoctor);
	
			Element AdmittingdoctorID = doc.createElement("PV1.17.1");//Not Required For Out patient(CP0026)
			AdmittingdoctorID.appendChild(doc.createTextNode(""));
			Admittingdoctor.appendChild(AdmittingdoctorID);
	
			Element AdmittingdoctorName = doc.createElement("PV1.17.2");//NA(srikanth)
			AdmittingdoctorName.appendChild(doc.createTextNode(""));
			Admittingdoctor.appendChild(AdmittingdoctorName);	
		
			Element Patienttype = doc.createElement("PV1.18");
			pv1.appendChild(Patienttype);
	
			Element Visitnumber = doc.createElement("PV1.19");
			pv1.appendChild(Visitnumber);
			
			Element Visitnumberv = doc.createElement("PV1.19.1");//Encounter/Episode Id
			if(episode.getEpisodeDetailsTbl()!=null && episode.getEpisodeDetailsTbl().getEpisodeId()!=null){
				Visitnumberv.appendChild(doc.createTextNode(episode.getEpisodeDetailsTbl().getEpisodeId()));
			}else{
				Visitnumberv.appendChild(doc.createTextNode(""));//lngth:20//
			}
			Visitnumber.appendChild(Visitnumberv);
	
			Element Financialclass = doc.createElement("PV1.20");
			pv1.appendChild(Financialclass);
			Element Financialclassv = doc.createElement("PV1.20.1");
			Financialclassv.appendChild(doc.createTextNode("INSU"));
			Financialclass.appendChild(Financialclassv);
	
			/*Element Chargepriceindicator = doc.createElement("Chargepriceindicator");
			pv1.appendChild(Chargepriceindicator);*/
	
			Element Courtesycode = doc.createElement("PV1.21");
			pv1.appendChild(Courtesycode);
	
			Element Creditrating = doc.createElement("PV1.22");
			pv1.appendChild(Creditrating);
	
			Element Contractcode = doc.createElement("PV1.23");
			pv1.appendChild(Contractcode);
	
			Element Contracteffectivedate = doc.createElement("PV1.24");
			pv1.appendChild(Contracteffectivedate);
	
			Element Contractamount= doc.createElement("PV1.25");
			pv1.appendChild(Contractamount);
	
			Element Contractperiod = doc.createElement("PV1.26");
			pv1.appendChild(Contractperiod);
	
			Element Interestcode = doc.createElement("PV1.27");
			pv1.appendChild(Interestcode);
			Element Transfertobaddebtcode = doc.createElement("PV1.28");
			pv1.appendChild(Transfertobaddebtcode);
			Element Transfertobaddebtdate = doc.createElement("PV1.29");
			pv1.appendChild(Transfertobaddebtdate);
		
		
			Element Baddebtagencycode = doc.createElement("PV1.30");
			pv1.appendChild(Baddebtagencycode);
				
			Element Baddebttransferamount = doc.createElement("PV1.31");
			pv1.appendChild(Baddebttransferamount);
				
				
				
			Element Baddebtrecoveryamount = doc.createElement("PV1.32");
			pv1.appendChild(Baddebtrecoveryamount);
				
			Element Deleteaccountindicator = doc.createElement("PV1.33");
			pv1.appendChild(Deleteaccountindicator);
				
			Element Deleteaccountdate = doc.createElement("PV1.34");
			pv1.appendChild(Deleteaccountdate);
			
			Element Dischargedisposition = doc.createElement("PV1.35");
			pv1.appendChild(Dischargedisposition);
			
			Element Dischargedtolocation= doc.createElement("PV1.36");
			pv1.appendChild(Dischargedtolocation);
			
			Element Diettype = doc.createElement("PV1.37");//Discharge Location
			pv1.appendChild(Diettype);
			Element Diettypev = doc.createElement("PV1.37.1");
			Diettypev.appendChild(doc.createTextNode("CH"));
			Diettype.appendChild(Diettypev);
			

			Element Servicingfacility= doc.createElement("PV1.38");//Diet Element...
			pv1.appendChild(Servicingfacility);
			Element Servicingfacilityv = doc.createElement("PV1.38.1");
			Servicingfacilityv.appendChild(doc.createTextNode(""));//(CH)
			Servicingfacility.appendChild(Servicingfacilityv);
			
			
			Element Bedstatus = doc.createElement("PV1.39");
			pv1.appendChild(Bedstatus);
			
			Element Accountstatus = doc.createElement("PV1.40");
			pv1.appendChild(Accountstatus);
			
			Element Priortemporarylocation = doc.createElement("PV1.41");
			pv1.appendChild(Priortemporarylocation);
			
			Element temp = doc.createElement("PV1.42");
			pv1.appendChild(temp);
			
			Element temp1 = doc.createElement("PV1.43");
			pv1.appendChild(temp1);
			
			Element Admitdatetime= doc.createElement("PV1.44");
			pv1.appendChild(Admitdatetime);
			Element Admitdatetimev = doc.createElement("PV1.44.1");
			Admitdatetimev.appendChild(doc.createTextNode(""));//dynamic//NA for Out Patient
			Admitdatetime.appendChild(Admitdatetimev);
			
			
			Element Dischargedatetime = doc.createElement("PV1.45");
			pv1.appendChild(Dischargedatetime );
			
			Element Dischargedatetime1 = doc.createElement("PV1.45.1");
			Dischargedatetime1.appendChild(doc.createTextNode(""));//lngth:20 //Not required(1990834)
			Dischargedatetime .appendChild(Dischargedatetime1);
			
			
			//Element Dischargedatetime= doc.createElement("PV1.45");
			//pv1.appendChild(Dischargedatetime);
			
			/*Element Dischargedatetimev = doc.createElement("PV1.45.1");
			Dischargedatetimev.appendChild(doc.createTextNode(""));//dynamic//NA for out Patient
			Dischargedatetime.appendChild(Dischargedatetimev);*/
			
			
			Element ORC = doc.createElement("ORC");
			HL7Message.appendChild(ORC);

			Element Ordercontrol= doc.createElement("ORC.1");
			ORC.appendChild(Ordercontrol);
			
			Element ORDERCODE = doc.createElement("ORC.1.1");
			ORDERCODE.appendChild(doc.createTextNode("CA"));
			Ordercontrol.appendChild(ORDERCODE);
			
			
			Element Placerordernumber = doc.createElement("ORC.2");
			ORC.appendChild(Placerordernumber);
			Element Placerordernumberv = doc.createElement("ORC.2.1");//RDB+service render Id
			if(episode.getServiceRenderedId()!=null){
				String orderNo	=	"RDB"+episode.getServiceRenderedId();
				Placerordernumberv.appendChild(doc.createTextNode(orderNo));//dynamic lnth:HIS orderid//
			}else{
				Placerordernumberv.appendChild(doc.createTextNode(""));//dynamic lnth:HIS orderid//
			}
			Placerordernumber.appendChild(Placerordernumberv);
			
			Element Fillerordernumber= doc.createElement("ORC.3");
			if(episode.getServiceRenderedId()!=null){
				String orderNo	=	"RDB"+episode.getServiceRenderedId();
				Fillerordernumber.appendChild(doc.createTextNode(orderNo));//dynamic lnth:HIS orderid//
			}else{
				Fillerordernumber.appendChild(doc.createTextNode(""));//dynamic lnth:HIS orderid//
			}
			ORC.appendChild(Fillerordernumber);
			
			Element Placergroupnumber= doc.createElement("ORC.4");
			ORC.appendChild(Placergroupnumber);

			Element Orderstatus= doc.createElement("ORC.5");
			ORC.appendChild(Orderstatus);
			Element Orderstatusv = doc.createElement("ORC.5.1");
			Orderstatusv.appendChild(doc.createTextNode("REG"));//have to change depends on status//
			Orderstatus.appendChild(Orderstatusv);
			
			Element Responseflag= doc.createElement("ORC.6");
			ORC.appendChild(Responseflag);
			Element Responseflagv = doc.createElement("ORC.6.1");
			Responseflagv.appendChild(doc.createTextNode("D"));
			Responseflag.appendChild(Responseflagv);
			
			Element Quantitytiming= doc.createElement("ORC.7");
			ORC.appendChild(Quantitytiming);
			
			Element Quantitytiming1= doc.createElement("ORC.7.1");
			Quantitytiming.appendChild(Quantitytiming1);
			
			Element Quantitytiming2= doc.createElement("ORC.7.2");
			Quantitytiming.appendChild(Quantitytiming2);
			
			Element Quantitytiming3= doc.createElement("ORC.7.3");
			Quantitytiming.appendChild(Quantitytiming3);
			
			Element Desiredappointmentdate = doc.createElement("ORC.7.4");
			Desiredappointmentdate.appendChild(doc.createTextNode(""));//dynamic//NA(20140212105500)
			Quantitytiming.appendChild(Desiredappointmentdate);
							
			Element Quantitytiming5= doc.createElement("ORC.7.5");
			Quantitytiming.appendChild(Quantitytiming5);
			
			Element Quantitytiming6= doc.createElement("ORC.7.6");
			Quantitytiming.appendChild(Quantitytiming6);
			
			Element Priority = doc.createElement("ORC.7.7");
			if(episode.getPriority()!=null && episode.getPriority().equals((byte)1)){
				Priority.appendChild(doc.createTextNode("S"));
			}else{
				Priority.appendChild(doc.createTextNode("R"));//dynamic//((1)S-Stat ,U-Urgent,(0)R-Routine)
			}
			Quantitytiming.appendChild(Priority);

			Element Parent= doc.createElement("ORC.8");
			ORC.appendChild(Parent);

			
			Element Datetimeoftransaction= doc.createElement("ORC.9");
			ORC.appendChild(Datetimeoftransaction);
			Element Datetimeoftransactionv = doc.createElement("ORC.9.1");
			if(episode.getGeneratedDate()!=null){
				Datetimeoftransactionv.appendChild(doc.createTextNode(sdf1.format(currDate)));//dynamic//epi genrtd date(20140212095500)
			}else{
				Datetimeoftransactionv.appendChild(doc.createTextNode(""));
			}
			Datetimeoftransaction.appendChild(Datetimeoftransactionv);
			
			Element Enteredby= doc.createElement("ORC.10");
			ORC.appendChild(Enteredby);
			
			Element Verifiedby= doc.createElement("ORC.11");
			ORC.appendChild(Verifiedby);
			
			
			Element Orderingprovider= doc.createElement("ORC.12");
			ORC.appendChild(Orderingprovider);
			
			Element StaffIDoftherequestor = doc.createElement("ORC.12.1");//Attending Dr Id
			if(episode.getEpisodeDetailsTbl()!=null && episode.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null && episode.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmpCode()!=null){
				StaffIDoftherequestor.appendChild(doc.createTextNode(episode.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmpCode().toString()));
			}else{
				if(episode.getEpisodeDetailsTbl().getEpisodeType()!=null && episode.getEpisodeDetailsTbl().getEpisodeType().equalsIgnoreCase("diag") && episode.getEpisodeDetailsTbl().getMasterReferralSourceTbl()!=null){
					StaffIDoftherequestor.appendChild(doc.createTextNode(episode.getEpisodeDetailsTbl().getMasterReferralSourceTbl().getReferralSourceId().toString()));
				}else{
					StaffIDoftherequestor.appendChild(doc.createTextNode(""));
				}
			}
			Orderingprovider.appendChild(StaffIDoftherequestor);
			
			Element familyname = doc.createElement("ORC.12.2");//Na
			if(episode.getEpisodeDetailsTbl()!=null && episode.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null && episode.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()!=null){
				familyname.appendChild(doc.createTextNode(episode.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName().toString()));
			}else{
				familyname.appendChild(doc.createTextNode(""));
			}
			Orderingprovider.appendChild(familyname);
			
			Element Entererslocation= doc.createElement("ORC.13");
			ORC.appendChild(Entererslocation);
			
			Element docSpeciality = doc.createElement("ORC.13.1");//Na
			if(episode.getEpisodeDetailsTbl()!=null && episode.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null && episode.getEpisodeDetailsTbl().getEmpDetailsTbl().getMasterDepartmentTblByDeptId()!=null){
				docSpeciality.appendChild(doc.createTextNode(episode.getEpisodeDetailsTbl().getEmpDetailsTbl().getMasterDepartmentTblByDeptId().getDepartmentDesc()));
			}else{
				docSpeciality.appendChild(doc.createTextNode(""));
			}
			Entererslocation.appendChild(docSpeciality);
			
			
			Element Callbackphonenumber= doc.createElement("ORC.14");
			ORC.appendChild(Callbackphonenumber);
			
			
			Element Ordereffectivedatetime= doc.createElement("ORC.15");
			ORC.appendChild(Ordereffectivedatetime);
			
			Element Ordercontrolcodereason= doc.createElement("ORC.16");
			ORC.appendChild(Ordercontrolcodereason);
			Element Ordercontrolcodereasonv = doc.createElement("ORC.16.1");
			if(episode.getReasonForProcedures()!=null){
				Ordercontrolcodereasonv.appendChild(doc.createTextNode(episode.getReasonForProcedures()));//dynamic//Reasn for procedure
			}else{
				Ordercontrolcodereasonv.appendChild(doc.createTextNode(""));
			}
			Ordercontrolcodereason.appendChild(Ordercontrolcodereasonv);
			
			
			Element Enteringorganization= doc.createElement("ORC.17");
			ORC.appendChild(Enteringorganization);
			Element Enteringorganizationv = doc.createElement("ORC.17.1");
			Enteringorganizationv.appendChild(doc.createTextNode("CH"));
			Enteringorganization.appendChild(Enteringorganizationv);
			
			Element Enteringdevice= doc.createElement("ORC.18");
			ORC.appendChild(Enteringdevice);
			Element Enteringdevicev = doc.createElement("ORC.18.1");
			Enteringdevicev.appendChild(doc.createTextNode("CHL-TRAIN-02"));
			Enteringdevice.appendChild(Enteringdevicev);
			

			Element OBR = doc.createElement("OBR");
			HL7Message.appendChild(OBR);

			Element SetIDobservationrequest= doc.createElement("OBR.1");
			OBR.appendChild(SetIDobservationrequest);
			Element SetIDobservationrequestv = doc.createElement("OBR.1.1");
			SetIDobservationrequestv.appendChild(doc.createTextNode("1"));
			SetIDobservationrequest.appendChild(SetIDobservationrequestv);

			Element Placeordernumber= doc.createElement("OBR.2");
			OBR.appendChild(Placeordernumber);
			
			
			Element HISprocedureID = doc.createElement("OBR.2.1");//RDB+service renderId
			if(episode.getServiceRenderedId()!=null){
				String orderNo	=	"RDB"+episode.getServiceRenderedId();
				HISprocedureID.appendChild(doc.createTextNode(orderNo));
			}else{
				HISprocedureID.appendChild(doc.createTextNode(""));
			}
			Placeordernumber.appendChild(HISprocedureID);
			
											
			Element Filleordernumber= doc.createElement("OBR.3");
			if(episode.getServiceRenderedId()!=null){
				String orderNo	=	"RDB"+episode.getServiceRenderedId();
				Filleordernumber.appendChild(doc.createTextNode(orderNo));//dynamic lnth:HIS orderid//
			}else{
				Filleordernumber.appendChild(doc.createTextNode(""));//dynamic lnth:HIS orderid//
			}
			OBR.appendChild(Filleordernumber);
			
		
			Element UniversalserviceID= doc.createElement("OBR.4");
			OBR.appendChild(UniversalserviceID);
			Element Procedurecode = doc.createElement("OBR.4.1");
			if(episode.getMsMatServiceHeaderSpTbl()!=null && episode.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()!=null){
				Procedurecode.appendChild(doc.createTextNode(episode.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()));//dynamic//material id
			}else{
				Procedurecode.appendChild(doc.createTextNode(""));
			}
			UniversalserviceID.appendChild(Procedurecode);
			Element Proceduredescription = doc.createElement("OBR.4.2");
			if(episode.getMsMatServiceHeaderSpTbl()!=null && episode.getMsMatServiceHeaderSpTbl().getMaterialDesc()!=null){
				Proceduredescription.appendChild(doc.createTextNode(episode.getMsMatServiceHeaderSpTbl().getMaterialDesc()));//dynamic//material id
			}else{
				Proceduredescription.appendChild(doc.createTextNode(""));
			}
			UniversalserviceID.appendChild(Proceduredescription);
			
			
			
			Element Priority5= doc.createElement("OBR.5");
			OBR.appendChild(Priority5);
			
							
			Element Requesteddatetime= doc.createElement("OBR.6");
			OBR.appendChild(Requesteddatetime);	
			
			Element Requesteddatetimev = doc.createElement("OBR.6.1");
			Requesteddatetimev.appendChild(doc.createTextNode(sdf1.format(currDate)));//dynamic//Empty(20140211218000)
			Requesteddatetime.appendChild(Requesteddatetimev);
			
			
			
			Element observationdatetime= doc.createElement("OBR.7");
			OBR.appendChild(observationdatetime);	
			
			Element observationdatetimev = doc.createElement("OBR.7.1");
			observationdatetimev.appendChild(doc.createTextNode(sdf1.format(currDate)));//dynamic//empty(20140211218000)
			observationdatetime.appendChild(observationdatetimev);
			
			
			
			Element observationenddatetime= doc.createElement("OBR.8");
			OBR.appendChild(observationenddatetime);
			
			Element Collectionvolume= doc.createElement("OBR.9");
			OBR.appendChild(Collectionvolume);
			
			Element Collectoridentifier= doc.createElement("OBR.10");
			OBR.appendChild(Collectoridentifier);
			
			
			Element Specimenactioncode= doc.createElement("OBR.11");
			OBR.appendChild(Specimenactioncode);
		
			Element Dangercode= doc.createElement("OBR.12");
			OBR.appendChild(Dangercode);	
			
			Element RISKS = doc.createElement("OBR.12.1");
			if(episode.getRemarks()!=null){
				RISKS.appendChild(doc.createTextNode(episode.getRemarks()));//dynamic//remarks
			}else{
				RISKS.appendChild(doc.createTextNode(""));
			}
			Dangercode.appendChild(RISKS);
			
			List<PatientDiagnosisTbl> diag	=	util.tableDetailsOrderByIdForString("PatientDiagnosisTbl","episodeDetailsTbl.episodeId",episode.getEpisodeDetailsTbl().getEpisodeId(),"diagnosisType","Provisional","","","generatedDate","desc");
			String diagnosis				=	"";
			if(diag!=null){
				for(PatientDiagnosisTbl diagObj : diag){

					if(diagObj.getMasterIcdCodesTbl()!=null && diagObj.getMasterIcdCodesTbl().getIcdCodeLongDesc()!=null && !diagObj.getMasterIcdCodesTbl().getIcdCodeLongDesc().equals("")){
						if(diagnosis.equals("")){
							diagnosis	=	diagObj.getMasterIcdCodesTbl().getIcdCodeLongDesc();
						}else{
							diagnosis	=	diagnosis+","+diagObj.getMasterIcdCodesTbl().getIcdCodeLongDesc();
						}
					}
					if(diagObj.getDescription()!=null && !diagObj.getDescription().equals("")){
						if(diagnosis.equals("")){
							diagnosis	=	diagObj.getDescription();
						}else{
							diagnosis	=	diagnosis+";"+diagObj.getDescription();
						}
					}
				}
			}
			Element Relevantclinicalinformation= doc.createElement("OBR.13");
			OBR.appendChild(Relevantclinicalinformation);	
			Element suspecteddiagnosis = doc.createElement("OBR.13.1");
			if(!diagnosis.equals("")){
				/*if(diagnosis.length()>199){
					diagnosis	=	diagnosis.substring(0, 199);
				}*/
				
				suspecteddiagnosis.appendChild(doc.createTextNode(diagnosis));
			}else{
				suspecteddiagnosis.appendChild(doc.createTextNode(""));
			}
			Relevantclinicalinformation.appendChild(suspecteddiagnosis);
			
			
			Element Specimenreceiveddatetime= doc.createElement("OBR.14");
			OBR.appendChild(Specimenreceiveddatetime);
			
			/*Element Specimensource= doc.createElement("OBR.15");
			OBR.appendChild(Specimensource);*/
			
			Element Ordercallbackphonenumber= doc.createElement("OBR.15");			
			OBR.appendChild(Ordercallbackphonenumber);
			
			Element Ordercallbackphone= doc.createElement("OBR.15.1");
			String aeTitle = episode.getMsMatServiceHeaderSpTbl().getMasterAeTitleTbl().getAeCode();
			Ordercallbackphone.appendChild(doc.createTextNode(aeTitle));
			Ordercallbackphonenumber.appendChild(Ordercallbackphone);
			
			Element Orderingprovider1= doc.createElement("OBR.16");
			OBR.appendChild(Orderingprovider1);
			
			Element Specimensource= doc.createElement("OBR.17");
			OBR.appendChild(Specimensource); 
			/*Element Ordercallbackphonenumber= doc.createElement("OBR.17");			
			OBR.appendChild(Ordercallbackphonenumber);
			
			Element Ordercallbackphone= doc.createElement("OBR.17.1");
			String aeTitle = episode.getMsMatServiceHeaderSpTbl().getMasterAeTitleTbl().getAeDesc();
			Ordercallbackphone.appendChild(doc.createTextNode(aeTitle));
			Ordercallbackphonenumber.appendChild(Ordercallbackphone);*/
			
			Element Placerfield1= doc.createElement("OBR.18");
			OBR.appendChild(Placerfield1);
			
			Element Placerfield2= doc.createElement("OBR.19");
			OBR.appendChild(Placerfield2);
			
			Element Fillerfield1= doc.createElement("OBR.20");
			OBR.appendChild(Fillerfield1);
			
			Element Fillerfield2= doc.createElement("OBR.21");
			OBR.appendChild(Fillerfield2);
			
			Element Resultsreport= doc.createElement("OBR.22");
			OBR.appendChild(Resultsreport);
			
			Element Chargetopractice= doc.createElement("OBR.23");
			OBR.appendChild(Chargetopractice);
			
		
			Element DiagnosticservicesectionID= doc.createElement("OBR.24");			
			OBR.appendChild(DiagnosticservicesectionID);
					
			Element Diagnosticservice= doc.createElement("OBR.24.1");
			String modality = episode.getMsMatServiceHeaderSpTbl().getMasterModalityTbl().getModalityCode();
			Diagnosticservice.appendChild(doc.createTextNode(modality));			
			DiagnosticservicesectionID.appendChild(Diagnosticservice);
			
			Element Resultstatus= doc.createElement("OBR.25");
			OBR.appendChild(Resultstatus);
			
			Element Parentresult= doc.createElement("OBR.26");
			OBR.appendChild(Parentresult);
			
			Element Quantityortiming= doc.createElement("OBR.27");//dynamic//empty
			OBR.appendChild(Quantityortiming);
				
			// write the content into xml file
			TransformerFactory transformerFactory = TransformerFactory.newInstance();
			Transformer transformer = transformerFactory.newTransformer();
			transformer.setOutputProperty(OutputKeys.INDENT, "yes");
			//transformer.setOutputProperty(OutputKeys.METHOD, "xml");
			transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "4");
			DOMSource source = new DOMSource(doc);
			
			
			
			String path1			=	System.getProperty("java.io.tmpdir");//Getting System Temp Folder Location
			String uploadFileName	=	"RAD".concat(sdf2.format(currDate).concat(".txt"));//cuurdate.txt
			StreamResult result 	= new StreamResult(new File(path1,uploadFileName));

	        transformer.transform(source, result);
			
			/*
			 * Transfer To FTP Sender Folder
			 */
			FTPClient client = new FTPClient();
	        FileInputStream fis = null;
	        try {
	        	
	        	String ipAddress	=	util.getPropertyValueByPropertyFileAndPropertyName("mirthProperties.properties","ftpURL");
	        	String userName		=	util.getPropertyValueByPropertyFileAndPropertyName("mirthProperties.properties","userName");
	        	String password		=	util.getPropertyValueByPropertyFileAndPropertyName("mirthProperties.properties","ftpPassword");
	            
	        	client.connect(ipAddress);//FTP URL
	            boolean login	=	client.login(userName, password);//FTP loginId,Password
	           
	            if(login){
	            	
	            	//
	                // Create an InputStream of the file to be uploaded
	                //
	            	String OS = System.getProperty("os.name", "generic").toLowerCase();
	            	String filePath="";
	            	if(OS.indexOf("nux") >= 0){
	            		filePath = System.getProperty("java.io.tmpdir")+"/"+uploadFileName;
	            	}else{
	            		filePath = System.getProperty("java.io.tmpdir")+uploadFileName;
	            	}
	            	
	                fis = new FileInputStream(filePath);
	                //
	                // Store file to server
	                //
	                boolean uploaded	=	client.storeFile(uploadFileName, fis);
	               
	                if (uploaded) {  
	                	
	                	  
	                	fis.close();
	                	File del	=	new File(System.getProperty("java.io.tmpdir"),uploadFileName);
	                	boolean delFlag	=	del.delete();
	                
	                	if(delFlag){
	                		
	                		
	                	}else{
	                		
	                	}
	                } else {  
	                	  
	                }
	            }
	            client.logout();
	        } catch (IOException e) {
	            e.printStackTrace();
	        } finally {
	            try {
	                if (fis != null) {
	                    fis.close();
	                }
	                client.disconnect();
	            } catch (IOException e) {
	                e.printStackTrace();
	            }
	        }
 
		 } catch (Exception pce) {
			pce.printStackTrace();
			log.error(pce);
		 } 
		 //return true;
	}
}