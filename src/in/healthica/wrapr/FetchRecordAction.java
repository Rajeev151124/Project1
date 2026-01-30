package in.healthica.wrapr;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import com.cgsl.neura.bean.ABDMVitalsTbl;
import com.cgsl.neura.bean.AllergyDetailsTbl;
import com.cgsl.neura.bean.DischSumNewMedicaTbl;
import com.cgsl.neura.bean.DischargeSummaryNewTbl;
import com.cgsl.neura.bean.DocCrossReferralTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.LabOrganResultTbl;
import com.cgsl.neura.bean.LabResultMcTbl;
import com.cgsl.neura.bean.MultiModePaymentDetailsTbl;
import com.cgsl.neura.bean.PatientClinicalImagesTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.PatientDiagnosisTbl;
import com.cgsl.neura.bean.PatientFamilyHistoryTbl;
import com.cgsl.neura.bean.PatientFollowupAdviseTbl;
import com.cgsl.neura.bean.PatientMedicationHistoryTbl;
import com.cgsl.neura.bean.PatientMenstrualHistoryTbl;
import com.cgsl.neura.bean.PatientObstetricHistoryTbl;
import com.cgsl.neura.bean.PatientOccupationalHistoryTbl;
import com.cgsl.neura.bean.PatientPersonalHistoryTbl;
import com.cgsl.neura.bean.PatientPhysicianAdviceTbl;
import com.cgsl.neura.bean.PatientPrescribeDrugsTbl;
import com.cgsl.neura.bean.PatientSurgicalHistoryTbl;
import com.cgsl.neura.bean.PatientVitalsTbl;
import com.cgsl.neura.bean.PediatricImmunizationItemTbl;
import com.cgsl.neura.bean.PharStockIssueHeaderTbl;
import com.cgsl.neura.bean.PharmacyStockIssueItemTbl;
import com.cgsl.neura.bean.RadiologyPatientResultAuthorizationTbl;
import com.cgsl.neura.bean.RadiologyPatientResultTbl;
import com.cgsl.neura.bean.ShedulingDetailsTbl;
import com.cgsl.neura.bean.TurnAroundConsTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.utility.Utility;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.JsonObject;

public class FetchRecordAction extends Action {
	static Utility util=Utility.getInstance();
    public ActionForward execute(ActionMapping mapping, ActionForm form, 
            javax.servlet.http.HttpServletRequest request, 
            javax.servlet.http.HttpServletResponse response) throws Exception {
    	
    	// Get JSON Request Body
    	String jsonResponse = request.getReader().lines().collect(Collectors.joining());
    	fetchRecord(jsonResponse,response);
    	return null;
    }
    
    public static Boolean recordExists(String patientId, String recordId) {
    	return true;
    }
    
    public static JsonObject buildDiagRecord(String patientId, String recordId) {
    	JsonObject record = new JsonObject();
    	String recId = recordId.substring(2);
    	SimpleDateFormat sdf1	=	 new SimpleDateFormat("yyyy-MM-dd");
    	SimpleDateFormat sdf	=	 new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssXXX");
    	// TODO: Fetch record from DB
    	
    	// TODO: Build the JSON Object
        DiagnosticReport report = new DiagnosticReport();
        String genTime="",matDesc="",visitType="",epiId="";Date genT=null;
        EpisodeServiceRenderedTbl esr = (EpisodeServiceRenderedTbl)util.getObject("EpisodeServiceRenderedTbl","serviceRenderedId",recId,0,0l);
           if(esr!=null) {
        	   if(esr.getEpisodeDetailsTbl()!=null && esr.getEpisodeDetailsTbl().getEpisodeId()!=null)
        		   epiId = esr.getEpisodeDetailsTbl().getEpisodeId();
        	   if(esr.getMsMatServiceHeaderSpTbl()!=null && esr.getMsMatServiceHeaderSpTbl().getMaterialDesc()!=null) {
        		   matDesc = esr.getMsMatServiceHeaderSpTbl().getMaterialDesc();
        	   }
           }
           EpisodeDetailsTbl e = (EpisodeDetailsTbl)util.getObject("EpisodeDetailsTbl", "episodeId", epiId, 0, 0l);
           if(e!=null && e.getEpisodeType()!=null) {
        	   if(e.getEpisodeType().equals("opd")) 
				   visitType = "OP";
			   else if(e.getEpisodeType().equals("ipd")) 
				   visitType = "IP";
			   else if(e.getEpisodeType().equals("hlck")) 
				   visitType = "OP";
			   else if(e.getEpisodeType().equals("dac"))
				   visitType = "DC";
			   else if(e.getEpisodeType().equals("rtd")) 
				   visitType = "OP";
			   else if(e.getEpisodeType().equals("diag")) 
				   visitType = "OP";
			   else if(e.getEpisodeType().equals("emg")) 
				   visitType = "EM";
			   else if(e.getEpisodeType().equals("proc")) 
				   visitType = "OP";
			   
        	   if(e.getGeneratedTime()!=null) {
				   genT =   e.getGeneratedTime();
	        	   genTime = sdf.format(genT);
			   }
         	 
           }
        // meta data
        report.setTitle(matDesc);
        // information
        String hospName   = util.getHospitalFullName();
        String mainAdress = util.getMainAddress();
        String hfrId      = util.getABDMHFRId();
        String clientNo   = util.getClientNo();
        String dob="",gender="",patName="",abhaAddress="",abhaNumber="";Date dt=null;
        PatientDetailsTbl pat = (PatientDetailsTbl)util.getObject("PatientDetailsTbl","patientId",patientId,0,0l);
        if(pat!=null) {
        	if(pat.getDob()!=null)
        	dt = pat.getDob();
             // Convert Date to String using the format
            dob = sdf1.format(dt);
            if(pat.getMasterGenderTbl()!=null && pat.getMasterGenderTbl().getGenderDesc()!=null)
        	gender = pat.getMasterGenderTbl().getGenderDesc();
            if(pat.getFirstName()!=null && pat.getLastName()!=null)
        	patName=pat.getFirstName()+" "+pat.getLastName();
            if(pat.getAbhaAddress()!=null)
            	abhaAddress = pat.getAbhaAddress();
            if(pat.getAbhaNumber()!=null)
            	abhaNumber = pat.getAbhaNumber();
        }
        String empName="",empId="",remarks="NA",comments="";
        report.setFacility(new Facility(hospName, mainAdress, clientNo, hfrId));
        ArrayList<LabResultMcTbl> list = util.getDoctorData(patientId,recId);
        ArrayList<RadiologyPatientResultTbl> radiologyList = util.tableDetailsWithTwoColumns("RadiologyPatientResultTbl", "patientDetailsTbl.patientId", patientId, "radiologyPatientAcknowledgementTbl.episodeServiceRenderedTbl.serviceRenderedId", recId);
        if(list!=null && list.size()>0) {
        	for(LabResultMcTbl l : list) {
        		Integer userId = 0;
        		if(l.getFinalRemarks()!=null && !l.getFinalRemarks().equals("")) 
           		 remarks =  l.getFinalRemarks();
        		if(l!=null && l.getUserProfilesTblByUserAuthorizedBy()!=null && l.getUserProfilesTblByUserAuthorizedBy().getUserId()!=null)
        			userId = l.getUserProfilesTblByUserAuthorizedBy().getUserId();
        		UserProfilesTbl u =(UserProfilesTbl)util.getObject("UserProfilesTbl", "userId", "", userId, 0l);
        		if(u!=null) {
        			if(u.getEmpDetailsTbl()!=null && u.getEmpDetailsTbl().getEmpRegNum()!=null && u.getEmpDetailsTbl().getEmpRegNum()!="" && !u.getEmpDetailsTbl().getEmpRegNum().equals("")) {
        				empId = u.getEmpDetailsTbl().getEmpRegNum().toString();
        			}else if(u.getEmpDetailsTbl()!=null && u.getEmpDetailsTbl().getEmployeeId()!=null) {
        				empId = u.getEmpDetailsTbl().getEmployeeId().toString();
        			}
        			if(u.getEmpDetailsTbl().getFirstName()!=null && u.getEmpDetailsTbl().getLastName()!=null) 
        			 empName= u.getEmpDetailsTbl().getFirstName()+" "+u.getEmpDetailsTbl().getLastName();
        		}
        		
        	}
        	report.setTestType("Pathology");
        	report.setRecord(new Record("labreport", "DiagnosticReport", 0.1, recId, genTime,visitType));
        }
        if(radiologyList!=null && radiologyList.size()>0) {
        	for(RadiologyPatientResultTbl l : radiologyList) {
        		String patResId="";
        		if(l.getFinalRadResult()!=null && !l.getFinalRadResult().equals("")) 
           		 remarks =  l.getFinalRadResult();
        		if(l.getComments()!=null && !l.getComments().equals(""))
        			comments = l.getComments();
        		if(l.getPatientResultId()!=null)
        			patResId = l.getPatientResultId();
        		if(patResId!=null && patResId!="") {
        			RadiologyPatientResultAuthorizationTbl r = (RadiologyPatientResultAuthorizationTbl)util.getObject("RadiologyPatientResultAuthorizationTbl", "radiologyPatientResultTbl.patientResultId", patResId, 0, 0l);
        			if(r!=null && r.getUserProfilesTbl()!=null) { 
        				if(r.getUserProfilesTbl().getEmpDetailsTbl()!=null && r.getUserProfilesTbl().getEmpDetailsTbl().getEmpRegNum()!=null && !r.getUserProfilesTbl().getEmpDetailsTbl().getEmpRegNum().equals("") && !r.getUserProfilesTbl().getEmpDetailsTbl().getEmpRegNum().equals(0)) {
        						empId=r.getUserProfilesTbl().getEmpDetailsTbl().getEmpRegNum();
        				}else if(r.getUserProfilesTbl().getEmpDetailsTbl()!=null && r.getUserProfilesTbl().getEmpDetailsTbl().getEmployeeId()!=null) {
        						empId=r.getUserProfilesTbl().getEmpDetailsTbl().getEmployeeId().toString();
        					}
        				if(r.getUserProfilesTbl().getEmpDetailsTbl()!=null && r.getUserProfilesTbl().getEmpDetailsTbl().getFirstName()!=null && r.getUserProfilesTbl().getEmpDetailsTbl().getLastName()!=null) {
        					empName = r.getUserProfilesTbl().getEmpDetailsTbl().getFirstName()+" "+r.getUserProfilesTbl().getEmpDetailsTbl().getLastName();
        				}
        			}
        		}
        	}
        	report.setTestType("Radiology");
        	report.setComment(comments);
        	report.setCustom("crane");
        	report.setRecord(new Record("radiologyreport", "RadiologyReport", 0.1, recId, genTime,visitType));
        }
        report.addAuthor(new Author(empName, "Doctor", empId));
        report.addPatient(new Patient(patName, dob, gender, patientId,abhaNumber,abhaAddress));
        
      
        ArrayList<LabResultMcTbl> list1 =  util.tableDetailsWithTwoColumns("LabResultMcTbl", "patientDetailsTbl.patientId", patientId, "episodeServiceRenderedTbl.serviceRenderedId", recId);
        if(list1!=null && list1.size()>0) {
        	for(LabResultMcTbl l : list1) {
        		 String manualResult="",uomDesc="",paramDesc="",commnts="";
        		if(l.getFinalRemarks()!=null && !l.getFinalRemarks().equals("")) 
        		 remarks =  l.getFinalRemarks();
        		if(l.getFinalComments()!=null && !l.getFinalComments().equals("")) 
        			commnts =  l.getFinalComments();
               if(l.getManualResult()!=null)
            	  manualResult =l.getManualResult();
               if(l.getMasterTestParametersTbl()!=null && l.getMasterTestParametersTbl().getMasterUomSpTbl()!=null)
            	   uomDesc = l.getMasterTestParametersTbl().getMasterUomSpTbl().getUomSpDesc();
               if(l.getMasterTestParametersTbl()!=null && l.getMasterTestParametersTbl().getParameterLongDesc()!=null )
            	   paramDesc =  l.getMasterTestParametersTbl().getParameterLongDesc();
               
                  report.addObservation(new Observation(paramDesc, "labparam", manualResult+" "+uomDesc));
                 
                  ArrayList<LabOrganResultTbl>  labOrganList = util.tableDetails("LabOrganResultTbl", "labResultMcTbl.resultId", l.getResultId().toString());
              	  HashSet<String> tset = new HashSet<String>();
               if(labOrganList!=null && labOrganList.size()>0) {
            	   String antibiotics="",results="",mic="",suspectabilityFor="";
                  for(LabOrganResultTbl labOrganH : labOrganList) {
						if(tset.add(labOrganH.getMasterOrganismTbl().getOrganismDesc())){
							if(suspectabilityFor.equals("") || (!suspectabilityFor.equals("") && !suspectabilityFor.equals(labOrganH.getMasterOrganismTbl().getOrganismDesc()))){
								if(labOrganH.getMasterOrganismTbl()!=null){
									suspectabilityFor = labOrganH.getMasterOrganismTbl().getOrganismDesc();		
									report.addObservation(new Observation("Susceptibility report for", "labparam",suspectabilityFor ));
								} 
							for(LabOrganResultTbl labOrgan : labOrganList) {
									String subOrgName = labOrgan.getMasterOrganismTbl().getOrganismDesc();
									if(subOrgName.equalsIgnoreCase(suspectabilityFor)) {
										if(labOrgan.getMasterAntibioticsTbl()!=null && labOrgan.getMasterAntibioticsTbl().getAntibioticsDesc()!=null)
						            	      antibiotics = labOrgan.getMasterAntibioticsTbl().getAntibioticsDesc();
						            	   if(labOrgan.getResult()!=null) {
								               if(labOrgan.getResult().equalsIgnoreCase("S")){
								            		   results = "Sensitive";
												}else if(labOrgan.getResult().equalsIgnoreCase("MS")){
														results = "Moderately Sensitive";
												}else if(labOrgan.getResult().equalsIgnoreCase("R")){
														results="Resistant";
												}
						            	   }
										if(labOrgan.getMic()!=null){
											 mic=labOrgan.getMic();
										}
										report.addObservation(new Observation(antibiotics, "labparam", results+" "+mic));	
									}
									 
						   }
					     }
					}
				}
        	}   
               report.setComment(commnts);
        }       
     }
        
        // report data 
        report.setRemark(remarks);//authrozie remarks
        record = report.export();
    	return record;
    }
    public static JsonObject buildHealthRecord(String patientId, String recordId) throws IOException {
    	JsonObject record = new JsonObject();
    	String recId = recordId.substring(2);
    	SimpleDateFormat sdf1	=	 new SimpleDateFormat("yyyy-MM-dd");
    	SimpleDateFormat sdf	=	 new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssXXX");
    	// TODO: Build the JSON Object
    	HealthRecord report = new HealthRecord();
        String genTime="",visitType="";Date genT=null;
         EpisodeDetailsTbl e = (EpisodeDetailsTbl)util.getObject("EpisodeDetailsTbl", "episodeId", recId, 0, 0l);
          if(e!=null && e.getEpisodeType()!=null) {
        	  if(e.getEpisodeType().equals("opd")) 
				   visitType = "OP";
			   else if(e.getEpisodeType().equals("ipd")) 
				   visitType = "IP";
			   else if(e.getEpisodeType().equals("hlck")) 
				   visitType = "OP";
			   else if(e.getEpisodeType().equals("dac")) 
				   visitType = "DC";
			   else if(e.getEpisodeType().equals("rtd")) 
				   visitType = "OP";
			   else if(e.getEpisodeType().equals("diag")) 
				   visitType = "OP";
			   else if(e.getEpisodeType().equals("emg")) 
				   visitType = "EM";
			   else if(e.getEpisodeType().equals("proc")) 
				   visitType = "OP";
			   
        	  if(e.getGeneratedTime()!=null) {
				   genT =   e.getGeneratedTime();
	        	   genTime = sdf.format(genT);
			   }
         }
        // meta data
        report.setTitle("Documents");
        report.setRecord(new Record("healthdocument", "HealthDocument", 0.1, "HD"+recId, genTime,visitType));
        
        // information
        String hospName   = util.getHospitalFullName();
        String mainAdress = util.getMainAddress();
        String hfrId      = util.getABDMHFRId();
        String clientNo   = util.getClientNo();
        
        String dob="",gender="",patName="",abhaAddress="",abhaNumber="";Date dt=null;
        PatientDetailsTbl pat = (PatientDetailsTbl)util.getObject("PatientDetailsTbl","patientId",patientId,0,0l);
        if(pat!=null) {
        	if(pat.getDob()!=null) {
	        	dt = pat.getDob();
	            dob = sdf1.format(dt);
        	}
            if(pat.getMasterGenderTbl()!=null && pat.getMasterGenderTbl().getGenderDesc()!=null)
        	    gender = pat.getMasterGenderTbl().getGenderDesc();
            if(pat.getFirstName()!=null && pat.getLastName()!=null)
        	    patName=pat.getFirstName()+" "+pat.getLastName();
            if(pat.getAbhaAddress()!=null)
            	abhaAddress = pat.getAbhaAddress();
            if(pat.getAbhaNumber()!=null)
            	abhaNumber = pat.getAbhaNumber();
        }
        String empName="",empId="",imageName="";
        report.setFacility(new Facility(hospName, mainAdress, clientNo, hfrId));
        ArrayList<PatientClinicalImagesTbl> healthRecordList = util.tableDetails("PatientClinicalImagesTbl", "episodeDetailsTbl.episodeId", recId);
        if(healthRecordList!=null && healthRecordList.size()>0) {
        	for(PatientClinicalImagesTbl l : healthRecordList) {
        		if(l!=null && l.getEmpDetailsTbl()!=null && l.getEmpDetailsTbl().getEmpRegNum()!=null && l.getEmpDetailsTbl().getEmpRegNum()!="" && !l.getEmpDetailsTbl().getEmpRegNum().equals("")) {
    				empId = l.getEmpDetailsTbl().getEmpRegNum().toString();
    			}else if(l!=null && l.getEmpDetailsTbl()!=null && l.getEmpDetailsTbl().getEmployeeId()!=null) {
    				empId = l.getEmpDetailsTbl().getEmployeeId().toString();
    			}
        		if( l!=null && l.getEmpDetailsTbl()!=null && l.getEmpDetailsTbl().getFirstName()!=null && l.getEmpDetailsTbl().getLastName()!=null)
     			   empName = l.getEmpDetailsTbl().getFirstName()+" "+l.getEmpDetailsTbl().getLastName();
        		 
        		report.addAuthor(new Author(empName, "Staff", empId));
        		 if(l!=null && l.getImageName()!=null){
         			imageName = l.getImageName();
         			 String filePath   = util.getPatientClinicalImagesFilePath();
        		            filePath = filePath+"/"+imageName;
	        		 Path path = Paths.get(filePath);
	                 byte[] fileBytes = Files.readAllBytes(path);
	                 String mimeType = Files.probeContentType(path);
	                 String base64Encoded = Base64.getEncoder().encodeToString(fileBytes);
	                 report.addAttachment(new Attachment(base64Encoded,mimeType));
        		 }
        	}
        }
        report.addPatient(new Patient(patName, dob, gender, patientId,abhaNumber,abhaAddress));
        record = report.export();
    	return record;
    }
    public static JsonObject buildImmunizationRecord(String patientId, String recordId) throws IOException {
    	JsonObject record = new JsonObject();
    	SimpleDateFormat sdf1	=	 new SimpleDateFormat("yyyy-MM-dd");
    	SimpleDateFormat sdf	=	 new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssXXX");
    	// TODO: Build the JSON Object
    	ImmunizationRecord report = new ImmunizationRecord();
        String genTime="",empName="",empId="";
        ArrayList<PediatricImmunizationItemTbl> list = util.getLatestImmunizationRecordData(patientId);
        // need to change the time.. 
        PatientDetailsTbl patDetailsTbl = (PatientDetailsTbl)util.getObject("PatientDetailsTbl", "patientId", patientId, 0, 0l);
        if(patDetailsTbl!=null) {
        	genTime = sdf.format(patDetailsTbl.getGeneratedDate());
        }
         if(list!=null && list.size()>0) {
        	 for(PediatricImmunizationItemTbl l : list) {
        		/* if(l!=null && l.getGivenOn()!=null)
        			 genTime = sdf.format(l.getGivenOn());*/
        		 if(l!=null && l.getEmpDetailsTbl()!=null && l.getEmpDetailsTbl().getEmpRegNum()!=null && l.getEmpDetailsTbl().getEmpRegNum()!="" && !l.getEmpDetailsTbl().getEmpRegNum().equals("0")) {
     				empId = l.getEmpDetailsTbl().getEmpRegNum().toString();
     			 }else if(l!=null && l.getEmpDetailsTbl()!=null && l.getEmpDetailsTbl().getEmployeeId()!=null) {
     				empId = l.getEmpDetailsTbl().getEmployeeId().toString();
     			 }
         		 if(l!=null && l.getEmpDetailsTbl()!=null && l.getEmpDetailsTbl().getFirstName()!=null && l.getEmpDetailsTbl().getLastName()!=null) 
        			    empName= l.getEmpDetailsTbl().getFirstName()+" "+l.getEmpDetailsTbl().getLastName();
             }
         }
        // meta data
        report.setTitle("Immunization");
        report.setRecord(new Record("immunization", "Immunization", 0.1, "IM"+patientId, genTime,"OP"));
		report.addAuthor(new Author(empName, "Staff", empId));

        // information
        String hospName   = util.getHospitalFullName();
        String mainAdress = util.getMainAddress();
        String hfrId      = util.getABDMHFRId();
        String clientNo   = util.getClientNo();
        
        String dob="",gender="",patName="",abhaNumber="",abhaAddress="";Date dt=null;
        PatientDetailsTbl pat = (PatientDetailsTbl)util.getObject("PatientDetailsTbl","patientId",patientId,0,0l);
        if(pat!=null) {
        	if(pat.getDob()!=null) {
	        	dt = pat.getDob();
	            dob = sdf1.format(dt);
        	}
            if(pat.getMasterGenderTbl()!=null && pat.getMasterGenderTbl().getGenderDesc()!=null)
        	    gender = pat.getMasterGenderTbl().getGenderDesc();
            if(pat.getFirstName()!=null && pat.getLastName()!=null)
        	    patName=pat.getFirstName()+" "+pat.getLastName();
            if(pat.getAbhaAddress()!=null)
            	abhaAddress = pat.getAbhaAddress();
            if(pat.getAbhaNumber()!=null)
            	abhaNumber = pat.getAbhaNumber();
        }
        String commonName="",brandName="",vaccineCode="",doseNumber="",lotNumber="",occurrence="";
        report.setFacility(new Facility(hospName, mainAdress, clientNo, hfrId));
        ArrayList<PediatricImmunizationItemTbl> immuniRecordList = util.tableDetails("PediatricImmunizationItemTbl", "patientDetailsTbl.patientId", patientId);
        if(immuniRecordList!=null && immuniRecordList.size()>0) {
        	for(PediatricImmunizationItemTbl l : immuniRecordList) {
        		  if(l.getBrandDesc()!=null)
       		    	brandName = l.getBrandDesc();
       		    if(l.getMasterImmunizationVaccineTbl()!=null && l.getMasterImmunizationVaccineTbl().getVaccineDesc()!=null)
       		    	commonName = l.getMasterImmunizationVaccineTbl().getVaccineDesc();
       		    if(l.getMasterImmunizationVaccineTbl()!=null && l.getMasterImmunizationVaccineTbl().getVaccineDesc()!=null)
       		    	vaccineCode = l.getMasterImmunizationVaccineTbl().getVaccineDesc();
       		    if(l.getDosage()!=null)
       		    	doseNumber = l.getDosage();
       		    if(l.getBatch()!=null)
       		    	lotNumber = l.getBatch();
       		    if(l.getGivenOn()!=null)
       		    	occurrence = sdf1.format(l.getGivenOn());
        	     report.addImmunization(new Immunization(commonName, brandName, vaccineCode, doseNumber,lotNumber,occurrence));

        	}
        }
        report.addPatient(new Patient(patName, dob, gender, patientId,abhaNumber,abhaAddress));
        // find all immunizations and add to entry
        record = report.export();
    	return record;
    }
    public static JsonObject buildOPConsultNoteRecord(String patientId, String recordId) throws IOException {
    	JsonObject record = new JsonObject();
    	String recId = recordId.substring(2);
    	SimpleDateFormat sdf1	=	 new SimpleDateFormat("yyyy-MM-dd");
    	SimpleDateFormat sdf2	=	 new SimpleDateFormat("dd-MM-yyyy");
    	SimpleDateFormat sdf	=	 new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssXXX");
    	// TODO: Build the JSON Object
    	OPConsultNoteRecord report = new OPConsultNoteRecord();
        String genTime="",empName="",empId="",visitType="";
        String genetartedDate   = "";
        EpisodeDetailsTbl edt =  (EpisodeDetailsTbl)util.getObject("EpisodeDetailsTbl", "episodeId", recId, 0, 0l);
        String ConsultingDoctor= "";
        if(edt!=null) {
        	 ConsultingDoctor=edt.getEmpDetailsTbl().getEmployeeId().toString();
        	if(edt.getGeneratedTime()!=null)
        		genTime = sdf.format(edt.getGeneratedTime());
        	 if(edt.getEmpDetailsTbl()!=null && edt.getEmpDetailsTbl().getEmpRegNum()!=null && edt.getEmpDetailsTbl().getEmpRegNum()!="" && !edt.getEmpDetailsTbl().getEmpRegNum().equals("")) {
  				empId = edt.getEmpDetailsTbl().getEmpRegNum().toString();
  			 }else if(edt.getEmpDetailsTbl()!=null && edt.getEmpDetailsTbl().getEmployeeId()!=null) {
  				empId = edt.getEmpDetailsTbl().getEmployeeId().toString();
  			 }
        	if(edt.getEmpDetailsTbl()!=null && edt.getEmpDetailsTbl().getFirstName()!=null && edt.getEmpDetailsTbl().getLastName()!=null)
        		empName = edt.getEmpDetailsTbl().getFirstName()+ " " + edt.getEmpDetailsTbl().getLastName();
            if(edt.getEpisodeType()!=null) {
            	 if(edt.getEpisodeType().equals("opd")) 
  				   visitType = "OP";
            	 else if(edt.getEpisodeType().equals("hlck")) 
  				   visitType = "OP";
            	 else if(edt.getEpisodeType().equals("proc")) 
  				   visitType = "OP";
  			   
            }
            
            if (edt.getGeneratedDate() != null) {
                genetartedDate = sdf2.format(edt.getGeneratedDate());
            }
        }
        // meta data
        report.setTitle("OP Consultation");
        report.setRecord(new Record("opconsult", "OPConsultation", 0.1, "CN"+recId, genTime,visitType));
		report.addAuthor(new Author(empName, "Doctor", empId));

        // information
        String hospName   = util.getHospitalFullName();
        String mainAdress = util.getMainAddress();
        String hfrId      = util.getABDMHFRId();
        String clientNo   = util.getClientNo();
        
        String dob="",gender="",patName="",abhaNumber="",abhaAddress="";Date dt=null;
        PatientDetailsTbl pat = (PatientDetailsTbl)util.getObject("PatientDetailsTbl","patientId",patientId,0,0l);
        if(pat!=null) {
        	if(pat.getDob()!=null) {
	        	dt = pat.getDob();
	            dob = sdf1.format(dt);
        	}
            if(pat.getMasterGenderTbl()!=null && pat.getMasterGenderTbl().getGenderDesc()!=null)
        	    gender = pat.getMasterGenderTbl().getGenderDesc();
            if(pat.getFirstName()!=null && pat.getLastName()!=null)
        	    patName=pat.getFirstName()+" "+pat.getLastName();
            if(pat.getAbhaAddress()!=null)
            	abhaAddress = pat.getAbhaAddress();
            if(pat.getAbhaNumber()!=null)
            	abhaNumber = pat.getAbhaNumber();
        }
        
        // added by anilkumar
        String tatIdFromTable ="";
        TurnAroundConsTbl trunAroundTbl = (TurnAroundConsTbl)util.getObjectWithTwoConditions("TurnAroundConsTbl", "empDetailsTbl.employeeId", ConsultingDoctor,"episodeDetailsTbl.episodeId", recId);
        if(trunAroundTbl!=null) {
        	tatIdFromTable=trunAroundTbl.getTatId().toString();
        }
        
        String medHist="",pastMedHist="",occHis="",pastSurgHist="",famHist="",socialHist="";
        report.setFacility(new Facility(hospName, mainAdress, clientNo, hfrId));
        report.addPatient(new Patient(patName, dob, gender, patientId,abhaNumber,abhaAddress));
        @SuppressWarnings("unchecked")
		ArrayList<PatientMedicationHistoryTbl> patMedHistList = (ArrayList<PatientMedicationHistoryTbl>) util.getListObjectWithTwoConditions("PatientMedicationHistoryTbl", "episodeDetailsTbl.episodeId", recId, "turnAroundConsTbl.tatId",tatIdFromTable);
        if(patMedHistList!=null && patMedHistList.size()>0) {
        	for(PatientMedicationHistoryTbl p : patMedHistList) {
        		if(p.getDescription()!=null)
        			if(medHist!="") {
        				medHist = medHist +" ; "+ p.getDescription();
        			}else{
        				medHist = p.getDescription();
        			}
        	}		
        }
        ArrayList<PatientSurgicalHistoryTbl> patSurgHistList = (ArrayList<PatientSurgicalHistoryTbl>) util.getObjectWithThreeConditionsUniqueResult1( "PatientSurgicalHistoryTbl", "episodeDetailsTbl.episodeId", recId, "historyType", "M", "turnAroundConsTbl.tatId", tatIdFromTable);
		if (patSurgHistList != null && patSurgHistList.size() > 0) {
			for (PatientSurgicalHistoryTbl p : patSurgHistList) {
				if (!pastMedHist.isEmpty()) {
					pastMedHist = pastMedHist + " ; " + p.getDescription();
				} else {
					pastMedHist = p.getDescription();
				}
			}
		}
		   ArrayList<PatientSurgicalHistoryTbl> patSurgHistList1 =(ArrayList<PatientSurgicalHistoryTbl>) util.getObjectWithThreeConditionsUniqueResult1("PatientSurgicalHistoryTbl", "episodeDetailsTbl.episodeId", recId,"historyType","S","turnAroundConsTbl.tatId", tatIdFromTable);
	        if(patSurgHistList1!=null && patSurgHistList1.size()>0) {
	        	for(PatientSurgicalHistoryTbl p : patSurgHistList1) {
	        		if(p.getDescription()!=null)
	        			if(pastSurgHist!="") {
	        				pastSurgHist = pastSurgHist +" ; "+ p.getDescription();
	        			}else{
	        				pastSurgHist = p.getDescription();
	        			}
	        	}		
	        }
		ArrayList<PatientFamilyHistoryTbl> patFamHistList = (ArrayList<PatientFamilyHistoryTbl>) util.getListObjectWithTwoConditions("PatientFamilyHistoryTbl", "episodeDetailsTbl.episodeId", recId,"turnAroundConsTbl.tatId", tatIdFromTable);
		if (patFamHistList != null && patFamHistList.size() > 0) {
			for (PatientFamilyHistoryTbl p : patFamHistList) {
				if (p != null && p.getDescription() != null) {
					if (famHist != "") {
						famHist = famHist + " ; " + p.getDescription();
					} else {
						famHist = p.getDescription();
					}
				}

			}
		}
		ArrayList<PatientPersonalHistoryTbl> socHistRecordList = (ArrayList<PatientPersonalHistoryTbl>) util.getListObjectWithTwoConditions("PatientPersonalHistoryTbl", "episodeDetailsTbl.episodeId", recId, "turnAroundConsTbl.tatId", tatIdFromTable);
		if (socHistRecordList != null && socHistRecordList.size() > 0) {
			for (PatientPersonalHistoryTbl p : socHistRecordList) {
				if (p.getDescription() != null) {
					if (socialHist != "") {
						socialHist = socialHist + " ; " + p.getDescription();
					} else {
						socialHist = p.getDescription();
					}
				}
			}
		}
	
		ArrayList<PatientOccupationalHistoryTbl> patOccHistList = (ArrayList<PatientOccupationalHistoryTbl>) util.getListObjectWithTwoConditions("PatientOccupationalHistoryTbl", "episodeDetailsTbl.episodeId", recId , "turnAroundConsTbl.tatId",tatIdFromTable);
		if (patOccHistList != null && patOccHistList.size() > 0) {
			for (PatientOccupationalHistoryTbl p : patOccHistList) {
				if (p.getDescription() != null) {
					if (occHis != "") {
						occHis = occHis + " ; " + p.getDescription();
					} else {
						occHis = p.getDescription();
					}
				}
			}
		}
        String menstHist="",obstHist="",diagHist="",finalDiagHist="",adviceHist="",chiefCompHist="",allergies="",followUpDt="",followUpMsg="";
       
        ArrayList<PatientMenstrualHistoryTbl> menstrualList = (ArrayList<PatientMenstrualHistoryTbl>)  util.getListObjectWithTwoConditions("PatientMenstrualHistoryTbl", "episodeDetailsTbl.episodeId", recId , "turnAroundConsTbl.tatId",tatIdFromTable);
		if (menstrualList != null && menstrualList.size() > 0) {
			for (PatientMenstrualHistoryTbl p : menstrualList) {
				if (p.getMasterMenstrualHistoryTbl() != null
						&& p.getMasterMenstrualHistoryTbl().getMenstrualHistoryDesc() != null) {
					if (menstHist != "") {
						menstHist = menstHist + " ; " + p.getMasterMenstrualHistoryTbl().getMenstrualHistoryDesc();
					} else {
						menstHist = p.getMasterMenstrualHistoryTbl().getMenstrualHistoryDesc();
					}
				}
			}
		}
		 
		ArrayList<PatientObstetricHistoryTbl> obstList = (ArrayList<PatientObstetricHistoryTbl>) util.getListObjectWithTwoConditions("PatientObstetricHistoryTbl", "episodeDetailsTbl.episodeId", recId , "turnAroundConsTbl.tatId",tatIdFromTable);
		if (obstList != null && obstList.size() > 0) {
			for (PatientObstetricHistoryTbl p : obstList) {
				if (p.getRemarks() != null) {
					if (obstHist != "") {
						obstHist = obstHist + " ; " + p.getRemarks();
					} else {
						obstHist = p.getRemarks();
					}
				}
			}

		}
        
        ArrayList<PatientDiagnosisTbl> diagList = (ArrayList<PatientDiagnosisTbl>) util.getObjectWithThreeConditionsUniqueResult1("PatientDiagnosisTbl", "episodeDetailsTbl.episodeId", recId,"diagnosisType","Provisional", "turnAroundConsTbl.tatId",tatIdFromTable);
        if(diagList!=null && diagList.size()>0) {
        	for(PatientDiagnosisTbl p : diagList) {
        		if(p.getMasterIcdCodesDllTbl()!=null && p.getMasterIcdCodesDllTbl().getIcdCodeLongDesc()!=null)
        			if(diagHist!="") {
        				diagHist = diagHist +" ; "+ p.getMasterIcdCodesDllTbl().getIcdCodeLongDesc();
        			}else{
        				diagHist = p.getMasterIcdCodesDllTbl().getIcdCodeLongDesc();
        			}
        	}		
        }
       
        ArrayList<PatientDiagnosisTbl> finalDiagList = (ArrayList<PatientDiagnosisTbl>) util.getObjectWithThreeConditionsUniqueResult1("PatientDiagnosisTbl", "episodeDetailsTbl.episodeId", recId,"diagnosisType","Final", "turnAroundConsTbl.tatId",tatIdFromTable);
        if(finalDiagList!=null && finalDiagList.size()>0) {
        	for(PatientDiagnosisTbl p : finalDiagList) {
        		if(p.getMasterIcdCodesDllTbl()!=null && p.getMasterIcdCodesDllTbl().getIcdCodeLongDesc()!=null)
        			if(finalDiagHist!="") {
        				finalDiagHist = finalDiagHist +" ; "+ p.getMasterIcdCodesDllTbl().getIcdCodeLongDesc();
        			}else{
        				finalDiagHist = p.getMasterIcdCodesDllTbl().getIcdCodeLongDesc();
        			}
        	}		
        }
        ArrayList<PatientPhysicianAdviceTbl> advicesList = (ArrayList<PatientPhysicianAdviceTbl>) util.getListObjectWithTwoConditions("PatientPhysicianAdviceTbl", "episodeDetailsTbl.episodeId", recId, "turnAroundConsTbl.tatId",tatIdFromTable);
        if(advicesList!=null && advicesList.size()>0) {
        	for(PatientPhysicianAdviceTbl p : advicesList) {
        		if(p.getRemarks()!=null)
        			if(adviceHist!="") {
        				adviceHist = adviceHist +" ; "+p.getRemarks();
        			}else{
        				adviceHist = p.getRemarks();
        			}
        	}		
        }
        ArrayList<Object[]> cheifCompList			=	new ArrayList<Object[]>();
        cheifCompList = util.getChiefCompDistinctData(recId, tatIdFromTable);
        if(cheifCompList!=null && cheifCompList.size()>0) {
        	for(Object[] p : cheifCompList) {
        		if(p[0]!=null)
        			if(chiefCompHist!="") {
        				chiefCompHist = chiefCompHist +" ; "+p[0].toString();
        			}else{
        				chiefCompHist = p[0].toString();
        			}
        	}		
        }
        ArrayList<AllergyDetailsTbl> allergyList = util.tableDetails("AllergyDetailsTbl", "patientDetailsTbl.patientId", patientId);
        if(allergyList!=null && allergyList.size()>0) {
        	for(AllergyDetailsTbl p : allergyList) {
        		String allergyCategory ="",allergenDesc="",allergyReaction="";
        			if(p.getStatus()!=null && !p.getStatus().equals("Close")) {
        				if(p.getMasterAllergyCategoryTbl()!=null &&  p.getMasterAllergyCategoryTbl().getAllergyCategoryDesc()!=null) {
        					allergyCategory = p.getMasterAllergyCategoryTbl().getAllergyCategoryDesc();
        				}
        				else if(p.getAllergyCategoryRemarks()!=null){
        					allergyCategory = p.getAllergyCategoryRemarks();
        				}
        				if(p.getMasterAllergenTbl()!=null && p.getMasterAllergenTbl().getAllergenDesc()!=null) {
        					allergenDesc = p.getMasterAllergenTbl().getAllergenDesc();
        				}else if(p.getAllergenRemarks()!=null) {
        					allergenDesc = p.getAllergenRemarks();
        				}
        				if(p.getMasterAllergyReactionsTbl()!=null && p.getMasterAllergyReactionsTbl().getReactionDesc()!=null) {
        					allergyReaction = p.getMasterAllergyReactionsTbl().getReactionDesc();
        				}else if(p.getAllergyReactionRemarks()!=null) {
        					allergyReaction = p.getAllergyReactionRemarks();
        				}
	        			if(allergies!="") {
	        				allergies = allergies +" ; "+allergyCategory+"-"+allergenDesc+"-"+allergyReaction;
	        			}else{
	        				allergies = allergyCategory+"-"+allergenDesc+"-"+allergyReaction;
	        			}
        			}
        	}		
        }
        // TODO: fix stucture
        ArrayList<PatientFollowupAdviseTbl> followUpAdviceList = (ArrayList<PatientFollowupAdviseTbl>) util.getListObjectWithTwoConditions("PatientFollowupAdviseTbl", "episodeDetailsTbl.episodeId", recId , "turnAroundConsTbl.tatId",tatIdFromTable);
        if(followUpAdviceList!=null && followUpAdviceList.size()>0) {
        	for(PatientFollowupAdviseTbl p : followUpAdviceList) {
        		if(p.getRemarks()!=null)
        			if(followUpMsg!="") {
        				followUpMsg = followUpMsg +" ; "+p.getRemarks();
        			}else{
        				followUpMsg = p.getRemarks();
        			}
        	}		
        }
        ArrayList<ShedulingDetailsTbl> shedulingList = util.getLatestFollowUpDt(patientId);
        if(shedulingList!=null && shedulingList.size()>0) {
        	for(ShedulingDetailsTbl p : shedulingList) {
        		if(p.getShedulingDate()!=null)
        				followUpDt = sdf2.format(p.getShedulingDate());
        	}		
        }
        //FollowUpAdvices FollowUpAdvices = new FollowUpAdvices();
        report.setFollowup(followUpDt);
        report.setFollowupMessage(followUpMsg);
     //   report.addFollowUpAdvices(new FollowUpAdvices(followUpDt, followUpMsg));
        
        if (pastMedHist != null && pastMedHist.length() > 0) 
            report.addMedicalHistory("Past Medical History: " + pastMedHist);

        if (pastSurgHist != null && pastSurgHist.length() > 0) 
            report.addMedicalHistory("Past Surgical History: " + pastSurgHist);

        if (famHist != null && famHist.length() > 0) 
            report.addMedicalHistory("Family History: " + famHist);

        if (socialHist != null && socialHist.length() > 0) 
            report.addMedicalHistory("Social History: " + socialHist);

        if (occHis != null && occHis.length() > 0) 
            report.addMedicalHistory("Occupational History: " + occHis);

        if (medHist != null && medHist.length() > 0) 
            report.addMedicalHistory("Medication History: " + medHist);

        if (menstHist != null && menstHist.length() > 0) 
            report.addMedicalHistory("Menstrual History: " + menstHist);

        if (obstHist != null && obstHist.length() > 0) 
            report.addMedicalHistory("Obstetric History: " + obstHist);

        if (diagHist != null && diagHist.length() > 0) 
            report.addDiagnosis("Provisional Diagnosis: " + diagHist);

        if (finalDiagHist != null && finalDiagHist.length() > 0) 
            report.addDiagnosis("Final Diagnosis: " + finalDiagHist);

        if (adviceHist != null && adviceHist.length() > 0) 
            report.addAdvices(adviceHist);

        if (chiefCompHist != null && chiefCompHist.length() > 0) 
            report.addComplaints("Chief Complaints: " + chiefCompHist);

        if (allergies != null && allergies.length() > 0) 
            report.addAllergies("Allergies: " + allergies);

        ArrayList<PatientPrescribeDrugsTbl> drugsList = util.getMedications(recId);
        if(drugsList!=null && drugsList.size()>0) {
        	for(PatientPrescribeDrugsTbl p : drugsList) {
        		 String name="",dosage="";
        		if(p.getMsMatServiceHeaderSpTbl()!=null && p.getMsMatServiceHeaderSpTbl().getMaterialDesc()!=null) {
        				name = p.getMsMatServiceHeaderSpTbl().getMaterialDesc();
        		}
        		if(p.getDosesPeriod()!=null && p.getDosesPeriod()!=""){
        			dosage = p.getDosesPeriod();
        		}else {
        			if(p.getDosage()!=null) {
	        			if(p.getDosage().equals("OD")) {
	        				dosage = "Once Daily";
	        			}else if(p.getDosage().equals("BD")) {
	        				dosage = "Twice Daily";
	        			}else if(p.getDosage().equals("TD")) {
	        				dosage = "Thrice Daily";
	        			}else if(p.getDosage().equals("QD")) {
	        				dosage = "Four times a day";
	        			}else if(p.getDosage().equals("HS")) {
	        				dosage = "Bed Time";
	        			}else if(p.getDosage().equals("SOS")) {
	        				dosage = "When Required";
	        			}else if(p.getDosage().equals("STAT")) {
	        				dosage = "Immediate";
	        			}else if(p.getDosage().equals("ADVBYDOC")) {
	        				dosage = "As Advised by Dr";
	        			}
        			}
        		}
        		report.addMedicines(new Medicines(name, dosage));
        	}		
        }
        String vitalName="",value="",unit="";
        ArrayList<PatientVitalsTbl> vitalsList = util.getLatestVitalsRecordData(recId);
        if(vitalsList!=null && vitalsList.size()>0) {
        	for(PatientVitalsTbl v : vitalsList) {
        		     vitalName  = "Height";
        		     if(v.getHeight()!=null)
		             value =  v.getHeight().toString();
		             unit  = "cm";
            	 report.addPhysicalObservations(new PhysicalObservations(vitalName, value,unit));
            	     vitalName = "Weight";
            	     if(v.getWeight()!=null)
	                 value = v.getWeight().toString();
	                 unit = "kg";
                 report.addPhysicalObservations(new PhysicalObservations(vitalName, value,unit));
	                 vitalName = "Systolic Pressure";
	                 if(v.getBpSbp()!=null)
	                 value = v.getBpSbp().toString();
	                 unit = "mmHg";
                 report.addPhysicalObservations(new PhysicalObservations(vitalName, value,unit));
	                 vitalName = "Diastolic Pressure";
	                 if(v.getBpDbp()!=null)
	                 value = v.getBpDbp().toString();
	                 unit = "mmHg";
                 report.addPhysicalObservations(new PhysicalObservations(vitalName, value,unit));
	                 vitalName = "Pulse Rate";
	                 if(v.getPulseRate()!=null)
	                 value = v.getPulseRate().toString();
	                 unit = "/min";
                 report.addPhysicalObservations(new PhysicalObservations(vitalName, value,unit));
	                 vitalName = "Body Temperature";
	                 if(v.getTemperature()!=null)
	                 value = v.getTemperature().toString();
	                 unit = "F";
                 report.addPhysicalObservations(new PhysicalObservations(vitalName, value,unit));
	                 vitalName = "Oxygen Saturation";
	                 if(v.getSpo()!=null)
	                 value = v.getSpo().toString();
	                 unit = "%";
                 report.addPhysicalObservations(new PhysicalObservations(vitalName, value,unit));
        	}		
        }
        //Added by Anil Kumar for the referral OP consultant note attachment
        DocCrossReferralTbl docCrossReferralTbl = util.getLatestRecordByEpisodeId(patientId);
        if(docCrossReferralTbl!=null) {
        	String PatientId        = "";
        	String EpisodeID        = "";
        	String referalDoctorName= "";
        	if(docCrossReferralTbl.getEpisodeDetailsTbl().getEpisodeId()!=null && docCrossReferralTbl.getPatientDetailsTbl().getPatientId()!=null) {
        		PatientId = docCrossReferralTbl.getPatientDetailsTbl().getPatientId();
        		EpisodeID = docCrossReferralTbl.getEpisodeDetailsTbl().getEpisodeId(); 
        		referalDoctorName= docCrossReferralTbl.getEmpDetailsTblByToDoctor().getEmployeeId().toString();
        		referalDoctorName = util.getEmpNameFromEmpIdUsingTable(referalDoctorName);
        	}
        	String filePath   = util.getPatientReferalDoctorPath();
            filePath = filePath + "\\" + PatientId + "\\" + EpisodeID  + "\\" + "Clinical Referral Reports"+"\\"+ "OPNote_"+ EpisodeID +".pdf";
            Path path = Paths.get(filePath);
            if (Files.exists(path)) {
                System.out.println(" File exists: " + filePath);
                byte[] fileBytes = Files.readAllBytes(path);
                String mimeType = Files.probeContentType(path);
                if (mimeType == null) {
                    mimeType = "application/pdf";  
                }
                String base64Encoded = Base64.getEncoder().encodeToString(fileBytes);
                report.addAttachment(new Attachment(base64Encoded, mimeType,"Refered by   " + referalDoctorName));
                System.out.println("PDF successfully converted to Base64 and attached.");
                
            } else {
                System.out.println("File not found at: " + filePath);
             }
        }
        record = report.export();
    	return record;
    }
    public static JsonObject buildDSRecord(String patientId, String recordId) throws IOException {
    	JsonObject record = new JsonObject();
    	String recId = recordId.substring(2);
    	SimpleDateFormat sdf1	=	 new SimpleDateFormat("yyyy-MM-dd");
    	SimpleDateFormat sdf	=	 new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssXXX");
    	// TODO: Build the JSON Object
    	String genTime="";
    	EpisodeDetailsTbl episodeDetailstbl = (EpisodeDetailsTbl)util.getObject("EpisodeDetailsTbl", "episodeId", recId, 0, 0l);
    	if(episodeDetailstbl!=null) {
    		genTime= sdf.format(episodeDetailstbl.getGeneratedTime());
    	}
    	DischargeSummaryRecord report = new DischargeSummaryRecord();
        String disSumId="",visitType="",empName="",empId="",allergies="",procedures="",complaints="",medHist="",diagnosis="",advices="";
        ArrayList<DischargeSummaryNewTbl> list = util.getLatestDSRecordData(recId);
         if(list!=null && list.size()>0) {
        	 for(DischargeSummaryNewTbl l : list) {
        		 if(l.getNewDischargeSummaryId()!=null)
        			 disSumId = l.getNewDischargeSummaryId();
        		 /*if(l!=null && l.getEpisodeDetailsTbl()!=null && l.getEpisodeDetailsTbl().getGeneratedTime()!=null)
        			 genTime = sdf.format(l.getEpisodeDetailsTbl().getGeneratedTime());*/
        		 if(l!=null && l.getEpisodeDetailsTbl()!=null && l.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null && l.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmpRegNum()!=null && l.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmpRegNum()!="" && !l.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmpRegNum().equals("")) {
       				empId = l.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmpRegNum().toString();
       			 }else if(l!=null && l.getEpisodeDetailsTbl()!=null && l.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null && l.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmployeeId()!=null) {
       				empId = l.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmployeeId().toString();
       			 }
        		 if(l!=null && l.getEpisodeDetailsTbl()!=null && l.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null && l.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()!=null && l.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName()!=null) 
        		    empName= l.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()+" "+l.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName();
        	
        	   if(l.getHisAllergyDesc()!=null)
        		   allergies = l.getHisAllergyDesc();
        	   if(l.getProcDesc()!=null)
        		   procedures=l.getProcDesc();
        	   if(l.getPastHistoryDesc()!=null)
        		   medHist = l.getPastHistoryDesc();
        	   if(l.getFinalDignosisDesc()!=null)
        		   diagnosis = l.getFinalDignosisDesc();
        	   if(l.getChiefComplaintDesc()!=null)
        		   complaints = l.getChiefComplaintDesc();
        	   if(l.getDietSpecified()!=null)
        		   advices = l.getDietSpecified();
        	   if(l.getEpisodeDetailsTbl()!=null && l.getEpisodeDetailsTbl().getEpisodeType()!=null) {
        		   if(l.getEpisodeDetailsTbl().getEpisodeType().equals("opd")) 
    				   visitType = "OP";
    			   else if(l.getEpisodeDetailsTbl().getEpisodeType().equals("ipd")) 
    				   visitType = "IP";
    			   else if(l.getEpisodeDetailsTbl().getEpisodeType().equals("hlck")) 
    				   visitType = "OP";
    			   else if(l.getEpisodeDetailsTbl().getEpisodeType().equals("dac")) 
    				   visitType = "DC";
    			   else if(l.getEpisodeDetailsTbl().getEpisodeType().equals("rtd")) 
    				   visitType = "OP";
    			   else if(l.getEpisodeDetailsTbl().getEpisodeType().equals("diag")) 
    				   visitType = "OP";
    			   else if(l.getEpisodeDetailsTbl().getEpisodeType().equals("emg")) 
    				   visitType = "EM";
    			   else if(l.getEpisodeDetailsTbl().getEpisodeType().equals("proc")) 
    				   visitType = "OP";
    			   
        	 }
        	 }
         }
         String name="",dosage="";
         ArrayList<DischSumNewMedicaTbl> disList = util.tableDetailsWithTwoColumns("DischSumNewMedicaTbl", "dischargeSummaryNewTbl.newDischargeSummaryId", disSumId,"deleteFlag","0");
         if(disList!=null && disList.size()>0) {
        	 for(DischSumNewMedicaTbl l : disList) {
        		 if(l.getDrugs()!=null)
        			 name = l.getDrugs();
        		 if(l.getDosageQuantity()!=null && l.getFrequency()!=null && l.getDuration()!=null && l.getDurationUom()!=null) {
        			if(l.getFrequency().equals("OD")) { 
        		      dosage = l.getDosageQuantity().toString() +" unit for once daily "+l.getDuration().toString()+" "+l.getDurationUom().toString();
        			}else if(l.getFrequency().equals("BD")) { 
          		      dosage = l.getDosageQuantity().toString() +" unit for twice daily "+l.getDuration().toString()+" "+l.getDurationUom().toString();
          			}else if(l.getFrequency().equals("TD")) { 
          		      dosage = l.getDosageQuantity().toString() +" unit for thrice daily "+l.getDuration().toString()+" "+l.getDurationUom().toString();
          			}else if(l.getFrequency().equals("QD")) { 
          		      dosage = l.getDosageQuantity().toString() +" unit for four times a day "+l.getDuration().toString()+" "+l.getDurationUom().toString();
          			}else if(l.getFrequency().equals("HS")) { 
          		      dosage = l.getDosageQuantity().toString() +" unit for Bed Time "+l.getDuration().toString()+" "+l.getDurationUom().toString();
          			}else if(l.getFrequency().equals("SOS")) { 
          		      dosage = l.getDosageQuantity().toString() +" unit for when required "+l.getDuration().toString()+" "+l.getDurationUom().toString();
          			}else if(l.getFrequency().equals("STAT")) { 
            		      dosage = l.getDosageQuantity().toString() +" unit for Immediate "+l.getDuration().toString()+" "+l.getDurationUom().toString();
            		}
        		  report.addMedicines(new Medicines(name, dosage));
        		 }
        	 }
         }	
         String vitalName="",value="",unit="";
         ArrayList<PatientVitalsTbl> vitalsList = util.getLatestVitalsRecordData(recId);
         if(vitalsList!=null && vitalsList.size()>0) {
         	for(PatientVitalsTbl v : vitalsList) {
         		     vitalName  = "Height";
 		             value =  v.getHeight().toString();
 		             unit  = "cm";
             	 report.addPhysicalObservations(new PhysicalObservations(vitalName, value,unit));
             	     vitalName = "Weight";
 	                 value = v.getWeight().toString();
 	                 unit = "kg";
                  report.addPhysicalObservations(new PhysicalObservations(vitalName, value,unit));
 	                 vitalName = "Systolic Pressure";
 	                 value = v.getBpSbp().toString();
 	                 unit = "mmHg";
                  report.addPhysicalObservations(new PhysicalObservations(vitalName, value,unit));
 	                 vitalName = "Diastolic Pressure";
 	                 value = v.getBpDbp().toString();
 	                 unit = "mmHg";
                  report.addPhysicalObservations(new PhysicalObservations(vitalName, value,unit));
 	                 vitalName = "Pulse Rate";
 	                 value = v.getPulseRate().toString();
 	                 unit = "/min";
                  report.addPhysicalObservations(new PhysicalObservations(vitalName, value,unit));
 	                 vitalName = "Body Temperature";
 	                 value = v.getTemperature().toString();
 	                 unit = "F";
                  report.addPhysicalObservations(new PhysicalObservations(vitalName, value,unit));
 	                 vitalName = "Oxygen Saturation";
 	                 value = v.getSpo().toString();
 	                 unit = "%";
                  report.addPhysicalObservations(new PhysicalObservations(vitalName, value,unit));
         	}
         }
         report.addMedicalHistory(medHist);
         report.addProcedure(procedures);
         report.addDiagnosis(diagnosis);
         report.addComplaints(complaints);
         report.addAllergies(allergies);
         report.addAdvices(advices);
           // meta data
        report.setTitle("Discharge");
        report.setRecord(new Record("discharge", "DischargeSummary", 0.1, "DS"+recId, genTime,visitType));
		report.addAuthor(new Author(empName, "Staff", empId));

        // information
        String hospName   = util.getHospitalFullName();
        String mainAdress = util.getMainAddress();
        String hfrId      = util.getABDMHFRId();
        String clientNo   = util.getClientNo();
        
        String dob="",gender="",patName="",abhaNumber="",abhaAddress="";Date dt=null;
        PatientDetailsTbl pat = (PatientDetailsTbl)util.getObject("PatientDetailsTbl","patientId",patientId,0,0l);
        if(pat!=null) {
        	if(pat.getDob()!=null) {
	        	dt = pat.getDob();
	            dob = sdf1.format(dt);
        	}
            if(pat.getMasterGenderTbl()!=null && pat.getMasterGenderTbl().getGenderDesc()!=null)
        	    gender = pat.getMasterGenderTbl().getGenderDesc();
            if(pat.getFirstName()!=null && pat.getLastName()!=null)
        	    patName=pat.getFirstName()+" "+pat.getLastName();
            if(pat.getAbhaAddress()!=null)
            	abhaAddress = pat.getAbhaAddress();
            if(pat.getAbhaNumber()!=null)
            	abhaNumber = pat.getAbhaNumber();
        }
        report.setFacility(new Facility(hospName, mainAdress, clientNo, hfrId));
        
        report.addPatient(new Patient(patName, dob, gender, patientId,abhaNumber,abhaAddress));
        // find all immunizations and add to entry
        record = report.export();
    	return record;
    }
    public static JsonObject buildPrescriptionRecord(String patientId, String recordId) throws IOException {
    	JsonObject record = new JsonObject();
    	String recId = recordId.substring(2);
    	SimpleDateFormat sdf1	=	 new SimpleDateFormat("yyyy-MM-dd");
    	SimpleDateFormat sdf	=	 new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssXXX");
    	// TODO: Build the JSON Object
    	PrescriptionRecord report = new PrescriptionRecord();
       
         String name="",dosage="",genTime="",empName="",empId="",visitType="";
         ArrayList<PatientPrescribeDrugsTbl> pList = util.tableDetailsWithTwoColumns("PatientPrescribeDrugsTbl", "episodeDetailsTbl.episodeId", recId,"isDeleted","0");
         ArrayList<EpisodeServiceRenderedTbl> eList = util.getEpiMedListByMatGrp(recId);
         if(pList!=null && pList.size()>0) {
        	 for(PatientPrescribeDrugsTbl l : pList) {
        	    if(l.getMsMatServiceHeaderSpTbl()!=null && l.getMsMatServiceHeaderSpTbl().getMsMaterialTypeSpTbl()!=null && l.getMsMatServiceHeaderSpTbl().getMaterialDesc()!=null)
        			 name = l.getMsMatServiceHeaderSpTbl().getMaterialDesc();
        	    if(l.getDosageQuantity()!=null &&  l.getDosage()!=null && l.getDuration()!=null && l.getDurationUom()!=null)
        		   if(l.getDosage().equals("OD")) { 
       		          dosage = l.getDosageQuantity().toString() +" unit for once daily "+l.getDuration().toString()+" "+l.getDurationUom().toString();
       			    }else if(l.getDosage().equals("BD")) { 
         		      dosage = l.getDosageQuantity().toString() +" unit for twice daily "+l.getDuration().toString()+" "+l.getDurationUom().toString();
         			}else if(l.getDosage().equals("TD")) { 
         		      dosage = l.getDosageQuantity().toString() +" unit for thrice daily "+l.getDuration().toString()+" "+l.getDurationUom().toString();
         			}else if(l.getDosage().equals("QD")) { 
         		      dosage = l.getDosageQuantity().toString() +" unit for four times a day "+l.getDuration().toString()+" "+l.getDurationUom().toString();
         			}else if(l.getDosage().equals("HS")) { 
         		      dosage = l.getDosageQuantity().toString() +" unit for Bed Time "+l.getDuration().toString()+" "+l.getDurationUom().toString();
         			}else if(l.getDosage().equals("SOS")) { 
         		      dosage = l.getDosageQuantity().toString() +" unit for when required "+l.getDuration().toString()+" "+l.getDurationUom().toString();
         			}else if(l.getDosage().equals("STAT")) { 
           		      dosage = l.getDosageQuantity().toString() +" unit for Immediate "+l.getDuration().toString()+" "+l.getDurationUom().toString();
           		}
        		 report.addMedicines(new Medicines(name, dosage));
        	 }
         }	else if(eList!=null && eList.size()>0) {
        	 for(EpisodeServiceRenderedTbl l : eList) {
             	if(l.getMsMatServiceHeaderSpTbl()!=null && l.getMsMatServiceHeaderSpTbl().getMsMaterialTypeSpTbl()!=null && l.getMsMatServiceHeaderSpTbl().getMaterialDesc()!=null)
             			 name = l.getMsMatServiceHeaderSpTbl().getMaterialDesc();
             	    if(l.getDosageQuantity()!=null &&  l.getDosage()!=null && l.getPharmacyDuration()!=null && l.getDurationUom()!=null)
             		   if(l.getDosage().equals("OD")) { 
            		      dosage = l.getDosageQuantity().toString() +" unit for once daily "+l.getPharmacyDuration().toString()+" "+l.getDurationUom().toString();
            		    }else if(l.getDosage().equals("BD")) { 
              		      dosage = l.getDosageQuantity().toString() +" unit for twice daily "+l.getPharmacyDuration().toString()+" "+l.getDurationUom().toString();
              			}else if(l.getDosage().equals("TD")) { 
              		      dosage = l.getDosageQuantity().toString() +" unit for thrice daily "+l.getPharmacyDuration().toString()+" "+l.getDurationUom().toString();
              			}else if(l.getDosage().equals("QD")) { 
              		      dosage = l.getDosageQuantity().toString() +" unit for four times a day "+l.getPharmacyDuration().toString()+" "+l.getDurationUom().toString();
              			}else if(l.getDosage().equals("HS")) { 
              		      dosage = l.getDosageQuantity().toString() +" unit for Bed Time "+l.getPharmacyDuration().toString()+" "+l.getDurationUom().toString();
              			}else if(l.getDosage().equals("SOS")) { 
              		      dosage = l.getDosageQuantity().toString() +" unit for when required "+l.getPharmacyDuration().toString()+" "+l.getDurationUom().toString();
              			}else if(l.getDosage().equals("STAT")) { 
                		      dosage = l.getDosageQuantity().toString() +" unit for Immediate "+l.getPharmacyDuration().toString()+" "+l.getDurationUom().toString();
                		}
             		 report.addMedicines(new Medicines(name, dosage));
             	 }
        	 
         }
         ArrayList<EpisodeDetailsTbl> list = util.getLatestEpiPSRecordData(recId);
         if(list!=null && list.size()>0) {
        	 for(EpisodeDetailsTbl l : list) {
        		 if(l.getGeneratedTime()!=null)
        			 genTime = sdf.format(l.getGeneratedTime());
        		 if(l!=null && l.getEmpDetailsTbl()!=null && l.getEmpDetailsTbl().getEmpRegNum()!=null && l.getEmpDetailsTbl().getEmpRegNum()!="" && !l.getEmpDetailsTbl().getEmpRegNum().equals("")) {
        				empId = l.getEmpDetailsTbl().getEmpRegNum().toString();
        		 }else if(l!=null && l.getEmpDetailsTbl()!=null && l.getEmpDetailsTbl().getEmployeeId()!=null) {
        				empId = l.getEmpDetailsTbl().getEmployeeId().toString();
        		 }
        		 if(l.getEmpDetailsTbl()!=null && l.getEmpDetailsTbl().getFirstName()!=null && l.getEmpDetailsTbl().getLastName()!=null)
        			 empName = l.getEmpDetailsTbl().getFirstName()+" "+l.getEmpDetailsTbl().getLastName();
        		 if(l.getEpisodeType()!=null) {
        		   if(l.getEpisodeType().equals("opd")) 
      				   visitType = "OP";
      			   else if(l.getEpisodeType().equals("ipd")) 
      				   visitType = "IP";
      			   else if(l.getEpisodeType().equals("dac")) 
      				   visitType = "DC";
      			   else if(l.getEpisodeType().equals("hlck")) 
    				   visitType = "OP";
    			   else if(l.getEpisodeType().equals("rtd")) 
    				   visitType = "OP";
    			   else if(l.getEpisodeType().equals("diag")) 
    				   visitType = "OP";
    			   else if(l.getEpisodeType().equals("emg")) 
    				   visitType = "EM";
    			   else if(l.getEpisodeType().equals("proc")) 
    				   visitType = "OP";
        		 }
        	 }
         }
        // meta data
        report.setTitle("Prescription");
        report.setRecord(new Record("prescription", "Prescription", 0.1, "PS"+recId, genTime,visitType));
		report.addAuthor(new Author(empName, "Staff", empId));

        // information
        String hospName   = util.getHospitalFullName();
        String mainAdress = util.getMainAddress();
        String hfrId      = util.getABDMHFRId();
        String clientNo   = util.getClientNo();
        
        String dob="",gender="",patName="",abhaNumber="",abhaAddress="";Date dt=null;
        PatientDetailsTbl pat = (PatientDetailsTbl)util.getObject("PatientDetailsTbl","patientId",patientId,0,0l);
        if(pat!=null) {
        	if(pat.getDob()!=null) {
	        	dt = pat.getDob();
	            dob = sdf1.format(dt);
        	}
            if(pat.getMasterGenderTbl()!=null && pat.getMasterGenderTbl().getGenderDesc()!=null)
        	    gender = pat.getMasterGenderTbl().getGenderDesc();
            if(pat.getFirstName()!=null && pat.getLastName()!=null)
        	    patName=pat.getFirstName()+" "+pat.getLastName();
            if(pat.getAbhaAddress()!=null)
            	abhaAddress = pat.getAbhaAddress();
            if(pat.getAbhaNumber()!=null)
            	abhaNumber = pat.getAbhaNumber();
        }
        report.setFacility(new Facility(hospName, mainAdress, clientNo, hfrId));
        
        report.addPatient(new Patient(patName, dob, gender, patientId,abhaNumber,abhaAddress));
        // find all immunizations and add to entry
        record = report.export();
    	return record;
    }
    public static JsonObject buildInvoiceRecord(String patientId, String recordId) throws IOException {
    	// TODO IP ISSUE ER ISSUE
    	JsonObject record = new JsonObject();
    	String recId = recordId.substring(2);
    	SimpleDateFormat sdf1	=	 new SimpleDateFormat("yyyy-MM-dd");
    	SimpleDateFormat sdf	=	 new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssXXX");
    	// TODO: Build the JSON Object
    	String genTime="";
    	EpisodeDetailsTbl episodedetailsTbl = (EpisodeDetailsTbl)util.getObject("EpisodeDetailsTbl", "episodeId", recId, 0, 0l);
    	if(episodedetailsTbl!=null) {
    		genTime= sdf.format(episodedetailsTbl.getGeneratedTime());
    	}
    	InvoiceRecord report = new InvoiceRecord();
    	  String empName="",empId="",visitType="",genDt="";
         ArrayList<PharStockIssueHeaderTbl> list = util.getLatestInvoiceMedRecordData(recId);
         if(list!=null && list.size()>0) {
        	 for(PharStockIssueHeaderTbl l : list) {
        	/*	 if(l.getEpisodeDetailsTbl()!=null && l.getEpisodeDetailsTbl().getGeneratedTime()!=null)
        			 genTime = sdf.format(l.getEpisodeDetailsTbl().getGeneratedTime());*/
        		 /*if(l.getGeneratedDate()!=null)
        			 genDt = sdf1.format(l.getGeneratedDate());*/
        		 if(l!=null && l.getEpisodeDetailsTbl()!=null && l.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null && l.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmpRegNum()!=null && l.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmpRegNum()!="" && !l.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmpRegNum().equals("")) {
        				empId = l.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmpRegNum().toString();
        		 }else if(l.getEpisodeDetailsTbl()!=null && l.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null && l.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmployeeId()!=null) {
        				empId = l.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmployeeId().toString();
        		 }
        		 if(l.getEpisodeDetailsTbl()!=null && l.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null && l.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()!=null && l.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName()!=null)
        			 empName = l.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()+" "+l.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName();
        		 if(l.getEpisodeDetailsTbl()!=null && l.getEpisodeDetailsTbl().getEpisodeType()!=null) {
        			if(l.getEpisodeDetailsTbl().getEpisodeType().equals("opd")) 
        			    visitType = "OP";
        			else if(l.getEpisodeDetailsTbl().getEpisodeType().equals("ipd")) 
        			     visitType="IP";
        			else if(l.getEpisodeDetailsTbl().getEpisodeType().equals("dac")) 
            				   visitType = "DC";
        			else if(l.getEpisodeDetailsTbl().getEpisodeType().equals("hlck")) 
          				   visitType = "OP";
        			else if(l.getEpisodeDetailsTbl().getEpisodeType().equals("rtd")) 
          				   visitType = "OP";
        			else if(l.getEpisodeDetailsTbl().getEpisodeType().equals("diag")) 
          				   visitType = "OP";
        			else if(l.getEpisodeDetailsTbl().getEpisodeType().equals("emg")) 
          				   visitType = "EM";
        			else if(l.getEpisodeDetailsTbl().getEpisodeType().equals("proc")) 
          				   visitType = "OP";
        		 }
        	 }
         }
        // information
        String hospName   = util.getHospitalFullName();
        String mainAdress = util.getMainAddress();
        String hfrId      = util.getABDMHFRId();
        String clientNo   = util.getClientNo();
        
        String dob="",gender="",patName="",abhaNumber="",abhaAddress="";Date dt=null;
        PatientDetailsTbl pat = (PatientDetailsTbl)util.getObject("PatientDetailsTbl","patientId",patientId,0,0l);
        if(pat!=null) {
        	if(pat.getDob()!=null) {
	        	dt = pat.getDob();
	            dob = sdf1.format(dt);
        	}
            if(pat.getMasterGenderTbl()!=null && pat.getMasterGenderTbl().getGenderDesc()!=null)
        	    gender = pat.getMasterGenderTbl().getGenderDesc();
            if(pat.getFirstName()!=null && pat.getLastName()!=null)
        	    patName=pat.getFirstName()+" "+pat.getLastName();
            if(pat.getAbhaAddress()!=null)
            	abhaAddress = pat.getAbhaAddress();
            if(pat.getAbhaNumber()!=null)
            	abhaNumber = pat.getAbhaNumber();
        }
       
        report.setRecord(new Record("invoice", "Invoice", 0.1, "IV"+recId, genTime,visitType));
        report.setFacility(new Facility(hospName, mainAdress, clientNo, hfrId));
		report.addAuthor(new Author(empName, "Staff", empId)); // registrations numbers 
        report.addPatient(new Patient(patName, dob, gender, patientId,abhaNumber,abhaAddress));
        report.setTitle("Pharmacy Bill");
        String lotNumber="",matDesc="",reference="",paymentMethod="",name="",expiryOn="",quantity="",mrp="",discount="",gst="0";
        ArrayList<PharStockIssueHeaderTbl> p = util.tableDetails("PharStockIssueHeaderTbl", "episodeDetailsTbl.episodeId", recId);
        ArrayList<Items> medItems = new ArrayList<>();
        
        if(p!=null && p.size()>0) {
        	for(PharStockIssueHeaderTbl psh : p) {
        		 String id = "";
        		 if(psh.getStockIssueId()!=null)
        	         id = psh.getStockIssueId();
        		
        		     if(reference!=null && reference!="") {
        		    	 if(psh.getPaymentDetailsTbl()!=null && psh.getPaymentDetailsTbl().getReceiptId()!=null)
        			    reference = reference+","+psh.getPaymentDetailsTbl().getReceiptId();
        		     }else {
        		    	 if(psh.getPaymentDetailsTbl()!=null && psh.getPaymentDetailsTbl().getReceiptId()!=null)
        		    	reference = psh.getPaymentDetailsTbl().getReceiptId();
        		     }
        		     if(genDt!=null && genDt!="") {
        		    	 genDt = genDt+","+sdf1.format(psh.getGeneratedDate());
		    		 }else {
		    			 genDt = sdf1.format(psh.getGeneratedDate());
		    		 }
        		     if(psh.getPaymentDetailsTbl()!=null && psh.getPaymentDetailsTbl().getReceiptId()!=null){
        		    ArrayList<MultiModePaymentDetailsTbl> m = util.tableDetails("MultiModePaymentDetailsTbl", "paymentDetailsTbl.receiptId", psh.getPaymentDetailsTbl().getReceiptId());
        		     if(m!=null && m.size()>0) {
        		    	 for(MultiModePaymentDetailsTbl mmpd : m) {
        		    		 if(paymentMethod!=null && paymentMethod!="") {
        		    		     paymentMethod = paymentMethod+","+mmpd.getMasterPaymentModeTbl().getPaymentModeDesc();
        		    		 }else {
        		    			 paymentMethod = mmpd.getMasterPaymentModeTbl().getPaymentModeDesc();
        		    		 }
        		    	 }
        		     }
        		    }
        		 ArrayList<PharmacyStockIssueItemTbl> itemsList = util.tableDetails("PharmacyStockIssueItemTbl", "pharStockIssueHeaderTbl.stockIssueId", id);
                            if(itemsList!=null && itemsList.size()>0) {
                            	 for(PharmacyStockIssueItemTbl item : itemsList) {
                            		 if(item.getMsMatServiceHeaderSpTbl()!=null && item.getMsMatServiceHeaderSpTbl().getMaterialDesc()!=null)
                            			 matDesc = item.getMsMatServiceHeaderSpTbl().getMaterialDesc();
                            	     if(item.getBatchNo()!=null)
                            			 lotNumber = item.getBatchNo();
                            	     if(item.getExpDate()!=null)
                            	    	 expiryOn = sdf1.format(item.getExpDate());
                            	     if(item.getConfirmQuantity()!=null)
                            	    	 quantity = item.getConfirmQuantity().toString();
                            	     if(item.getMrp()!=null)
                            	    	 mrp = item.getMrp().toString();
                            	     if(item.getDiscPer()!=null)
                            	    	 discount = item.getDiscPer().toString();
                            	     Items itm = new Items();     	  
                            	    // pass name and all
                            	     itm.setName(matDesc);
                            	     itm.setLotNumber(lotNumber);
                            	     itm.setExpiryOn(expiryOn);
                            	     itm.setQuantity(quantity);
                            	     itm.setMrp(mrp);
                            	     itm.setDiscount(discount);
                            	     itm.setGst(gst);
                            	     
                            	     medItems.add(itm);
                            	 }
                            }
                            
        	}
        	Invoice invoice = new Invoice(reference, paymentMethod, genDt);
        	invoice.addItems("Medicines", medItems);
        	report.setInvoice(invoice);
        }
        
        
        record = report.export();
    	return record;
    }
    public static JsonObject buildWellnessRecord(String patientId, String recordId) throws IOException {
    	JsonObject record = new JsonObject();
    	String recId = recordId.substring(2); //this is  episode id rigght yeap  , we have already the list I thuinnk this is another vital table and actual vital table is seprate check once,ok got it :
    	SimpleDateFormat sdf1	=	 new SimpleDateFormat("yyyy-MM-dd");
    	SimpleDateFormat sdf	=	 new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssXXX");
    	// TODO: Build the JSON Object
    	String genTime="";
    	EpisodeDetailsTbl episodedetailsTbl = (EpisodeDetailsTbl)util.getObject("EpisodeDetailsTbl", "episodeId", recId, 0, 0l);
    	if(episodedetailsTbl!=null) {
    		genTime= sdf.format(episodedetailsTbl.getGeneratedTime());
    	}
    	WellnessRecord report = new WellnessRecord();
    	  String food="",pattern="",allergic="",caloriesIntake="",remarks="",phyPattern="",caloriesBurn="",footSteps="",respiratoryRate="",smoking="",alocohol="",oraltobacco="",substance="",sleepDur="",lifeRemarks="",muscleMass="",baselrate="",empName="",empId="",visitType="",bmi="",bodyFat="",boneMass="";
    	  ArrayList<ABDMVitalsTbl> avtList = util.getVitals(recId);
      	  if(avtList!=null && avtList.size()>0) {
    	  for(ABDMVitalsTbl avt : avtList) {
    		   if(avt.getEpisodeDetailsTbl()!=null && avt.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null && avt.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()!=null && avt.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName()!=null)
    			   empName = avt.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()+" "+avt.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName();
    		   if(avt.getEpisodeDetailsTbl()!=null && avt.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null && avt.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmpRegNum()!=null && avt.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmpRegNum()!="" && !avt.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmpRegNum().equals("")) {
    			   empId = avt.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmpRegNum().toString();
    		   }else if(avt.getEpisodeDetailsTbl()!=null && avt.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null && avt.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmployeeId()!=null) {
    			   empId = avt.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmployeeId().toString();
    	       }   
    		   if(avt.getEpisodeDetailsTbl()!=null && avt.getEpisodeDetailsTbl().getEpisodeType()!=null ) {
    			    if(avt.getEpisodeDetailsTbl().getEpisodeType().equals("opd")) 
    				   visitType = "OP";
    			    else if(avt.getEpisodeDetailsTbl().getEpisodeType().equals("ipd")) 
    				   visitType = "IP";
	       			else if(avt.getEpisodeDetailsTbl().getEpisodeType().equals("dac")) 
	           		   visitType = "DC";
	       			else if(avt.getEpisodeDetailsTbl().getEpisodeType().equals("hlck")) 
	         		   visitType = "OP";
	       			else if(avt.getEpisodeDetailsTbl().getEpisodeType().equals("rtd")) 
	         		   visitType = "OP";
	       			else if(avt.getEpisodeDetailsTbl().getEpisodeType().equals("diag")) 
	         		   visitType = "OP";
	       			else if(avt.getEpisodeDetailsTbl().getEpisodeType().equals("emg")) 
	         		   visitType = "EM";
	       			else if(avt.getEpisodeDetailsTbl().getEpisodeType().equals("proc")) 
	         		   visitType = "OP";
    		   }/*if(avt.getEpisodeDetailsTbl()!=null && avt.getEpisodeDetailsTbl().getGeneratedTime()!=null) {
				   genTime = sdf.format(avt.getEpisodeDetailsTbl().getGeneratedTime());
			   }*/
    		   if(avt.getBmi()!=null)
    			   bmi = avt.getBmi();
    		   if(avt.getBodyFat()!=null)
    			   bodyFat=avt.getBodyFat()+" %";
    		   if(avt.getBoneMass()!=null)
    			   boneMass = avt.getBoneMass()+" kg";
    		   if(avt.getMuscleMass()!=null)
    			   muscleMass = avt.getMuscleMass()+" kg";
    		   if(avt.getBaselMetabolicRate()!=null)
    			   baselrate = avt.getBaselMetabolicRate();
    		   if(avt.getFood()!=null)
    			  food = avt.getFood();
    		   if(avt.getPattern()!=null)
    			  pattern = avt.getPattern();
    		   if(avt.getAllergic()!=null)
     			  allergic = avt.getAllergic();
    		   if(avt.getPhyActivityPattern()!=null)
    			   phyPattern = avt.getPhyActivityPattern();
    		   if(avt.getCaloriesBurn()!=null)
    			   caloriesBurn=avt.getCaloriesBurn()+" kcal";
    		   if(avt.getFootSteps()!=null)
    			   footSteps = avt.getFootSteps();
    		   if(avt.getRespiratoryRate()!=null)
    			   respiratoryRate=avt.getRespiratoryRate()+" /min";
    		   if(avt.getSmokingHabit()!=null)
    			   smoking = avt.getSmokingHabit();
    		   if(avt.getAlcohol()!=null)
    			   alocohol = avt.getAlcohol();
    		   if(avt.getOralTobacco()!=null)
    			   oraltobacco =avt.getOralTobacco();
    		   if(avt.getSubstance()!=null)
    			   substance =avt.getSubstance();
    		   if(avt.getSleepDuration()!=null)
    			   sleepDur=avt.getSleepDuration()+" hours";
    		   if(avt.getLifeStyleRemarks()!=null)
    			   lifeRemarks = avt.getLifeStyleRemarks();
    		   if(avt.getCaloriesIntake()!=null)
    			   caloriesIntake = avt.getCaloriesIntake()+" kcal";
    		   if(avt.getRemarks()!=null)
    			   remarks = avt.getRemarks();
    	  } 
    	 }
      	  
      	  // added for fetch the records vitals
      	String BpDbp = "", HeartRate = "", Temperature = "", Weight = "", Height = "", RespiratoryRate = "", Spo = "", Bmi = "", Cbg = "", PulseRate = "";
      	String  BpSbp="";
      	String TemperatureFrom ="";
      	 ArrayList<PatientVitalsTbl> patientVitalList = util.getPatientAbdmVitals(recId);
      	 if(patientVitalList!=null && patientVitalList.size()>0 ) {
      		 for(PatientVitalsTbl patientVitals : patientVitalList) {
      		  if(patientVitals.getBpDbp()!=null && patientVitals.getBpSbp()!=null   )
      			BpSbp= patientVitals.getBpSbp().toString()+ "/" + patientVitals.getBpDbp().toString()+" "+"mmHg";
      		    if(patientVitals.getHeartRate()!=null)
      			HeartRate = patientVitals.getHeartRate()+"/min";
      		  if(patientVitals.getTemperature()!=null)
      			Temperature = patientVitals.getTemperature()+" "+"F";
      		 if(patientVitals.getTemperatureFrom()!=null)
      			TemperatureFrom = patientVitals.getTemperatureFrom();
      		 if(patientVitals.getWeight()!=null)
      			Weight = patientVitals.getWeight().toString()+" "+"kgs";
      		 if(patientVitals.getHeight()!=null)
      			Height = patientVitals.getHeight().toString()+" "+"cms";
      		 if(patientVitals.getRespiratoryRate()!=null)
      			RespiratoryRate = patientVitals.getRespiratoryRate()+"/min";
      		 if(patientVitals.getSpo()!=null)
      			Spo  =  patientVitals.getSpo()+" "+"%";
      		 if(patientVitals.getBmi()!=null)
      			Bmi = patientVitals.getBmi().toString();
      		  if(patientVitals.getPulseRate()!=null)
      			PulseRate =patientVitals.getPulseRate().toString()+"/min";
      		  if(patientVitals.getCbg()!=null)
      			Cbg = patientVitals.getCbg().toString()+" "+"mg/dl";
      			 
      		 }
      		 
      	 
     }	  
      //   ArrayList<HashMap<String, Object>> BodyMeasurements = new ArrayList<>();
         ArrayList<HashMap<String, Object>> GeneralAssessment = new ArrayList<>();
         ArrayList<HashMap<String, Object>> PhysicalActivity = new ArrayList<>();
         ArrayList<HashMap<String, Object>> OtherObservations = new ArrayList<>();
         ArrayList<HashMap<String, Object>> Lifestyle = new ArrayList<>();
         
         ArrayList<HashMap<String, Object>> VitalSigns = new ArrayList<>();
    
         VitalSigns.add(createParam("Pulse Rate", PulseRate));
         VitalSigns.add(createParam("Temp", Temperature));
         VitalSigns.add(createParam("Heart Rate", HeartRate));
         VitalSigns.add(createParam("Resp", RespiratoryRate));
         VitalSigns.add(createParam("BP", BpSbp));
         VitalSigns.add(createParam("CBG", Cbg));
         VitalSigns.add(createParam("SPO2", Spo));
         VitalSigns.add(createParam("Height", Height));
         VitalSigns.add(createParam("Weight", Weight));
         VitalSigns.add(createParam("BMI", Bmi));
         // like this latest add vitals from current episode .. ok  ilke this i need to set all the vittl recordes ye?ap also the units ok .
    //     BodyMeasurements.add(createParam("Body Mass Index", bmi));
                  
         GeneralAssessment.add(createParam("Body Fat", bodyFat));
         GeneralAssessment.add(createParam("Bone Mass", boneMass));
         GeneralAssessment.add(createParam("Muscle Mass", muscleMass));
         GeneralAssessment.add(createParam("Basal Metabolic Rate", baselrate));
         GeneralAssessment.add(createParam("Body Mass Index", bmi));
         
         OtherObservations.add(createParam("Food", food));
         OtherObservations.add(createParam("Pattern", pattern));
         OtherObservations.add(createParam("Allergic", allergic));
         OtherObservations.add(createParam("Calories Intake", caloriesIntake));
         OtherObservations.add(createParam("Remarks", remarks));

         PhysicalActivity.add(createParam("Pattern", phyPattern));
         PhysicalActivity.add(createParam("Calories Burned", caloriesBurn));
         PhysicalActivity.add(createParam("Footsteps", footSteps));
         PhysicalActivity.add(createParam("Respiratory Rate", respiratoryRate));

         Lifestyle.add(createParam("Smoking habit", smoking));
         Lifestyle.add(createParam("Alcohol", alocohol));
         Lifestyle.add(createParam("Oral Tobacco", oraltobacco));
         Lifestyle.add(createParam("Substance", substance));
         Lifestyle.add(createParam("Sleep Duration", sleepDur));
         Lifestyle.add(createParam("Remarks", lifeRemarks));
         
         report.addWellness("VitalSigns", VitalSigns);

    //     report.addWellness("BodyMeasurements", BodyMeasurements);
         report.addWellness("GeneralAssessment", GeneralAssessment);
         report.addWellness("OtherObservations", OtherObservations);
         report.addWellness("PhysicalActivity", PhysicalActivity);
         report.addWellness("Lifestyle", Lifestyle);

         // information
        String hospName   = util.getHospitalFullName();
        String mainAdress = util.getMainAddress();
        String hfrId      = util.getABDMHFRId();
        String clientNo   = util.getClientNo();
        
        String dob="",gender="",patName="",abhaNumber="",abhaAddress="";Date dt=null;
        PatientDetailsTbl pat = (PatientDetailsTbl)util.getObject("PatientDetailsTbl","patientId",patientId,0,0l);
        if(pat!=null) {
        	if(pat.getDob()!=null) {
	        	dt = pat.getDob();
	            dob = sdf1.format(dt);
        	}
            if(pat.getMasterGenderTbl()!=null && pat.getMasterGenderTbl().getGenderDesc()!=null)
        	    gender = pat.getMasterGenderTbl().getGenderDesc();
            if(pat.getFirstName()!=null && pat.getLastName()!=null)
        	    patName=pat.getFirstName()+" "+pat.getLastName();
            if(pat.getAbhaAddress()!=null)
            	abhaAddress = pat.getAbhaAddress();
            if(pat.getAbhaNumber()!=null)
            	abhaNumber = pat.getAbhaNumber();
        }
       
        report.setRecord(new Record("wellness", "Wellness", 0.1, "WR"+recId, genTime,visitType));
        report.setFacility(new Facility(hospName, mainAdress, clientNo, hfrId));
		report.addAuthor(new Author(empName, "Staff", empId));
        report.addPatient(new Patient(patName, dob, gender, patientId,abhaNumber,abhaAddress));
        report.setTitle("Wellness Report");
      
        record = report.export();
    	return record;
    }
    
    private static HashMap<String, Object> createParam(String name, Object value) {
        HashMap<String, Object> observation = new HashMap<>();
        observation.put("name", name);
        observation.put("value", value);
        return observation;
    }
    
    
    public static void fetchRecord(String response,HttpServletResponse res) throws IOException{
    
    	// Map Request
    	ObjectMapper objectMapper = new ObjectMapper();
        JsonNode fetch = objectMapper.readTree(response);
   		JsonObject jsonResponse = new JsonObject();

        String patientId = fetch.get("patientId").asText();
        String recordId = fetch.get("recordId").asText();

        // Build Record
        if (!recordExists(patientId, recordId))
        {
    		jsonResponse.addProperty("status", false);
    		jsonResponse.addProperty("message", "No record found");
    		res.setStatus(404);
            PrintWriter out = res.getWriter();
            out.print(jsonResponse.toString());
            out.flush();
            return;
        }
        JsonObject record= new JsonObject();
        if (recordId.startsWith("DG")) {//Lab
        	 record = buildDiagRecord(patientId, recordId);
        }else if(recordId.startsWith("HD")) {//upload images
        	 record = buildHealthRecord(patientId, recordId);
        }else if(recordId.startsWith("IM")) {//immunization or vaccination
       	 record = buildImmunizationRecord(patientId, recordId);
        }else if(recordId.startsWith("CN")) {//op consult note
          	 record = buildOPConsultNoteRecord(patientId, recordId);
        }else if(recordId.startsWith("DS")) {//discharge summry
          record = buildDSRecord(patientId, recordId);
        }else if(recordId.startsWith("PS")) {//prescription
            record = buildPrescriptionRecord(patientId, recordId);
        }else if(recordId.startsWith("IV")) {//inovice bill
            record = buildInvoiceRecord(patientId, recordId);
        }else if(recordId.startsWith("WR")) {//wellness
            record = buildWellnessRecord(patientId, recordId);
        }
       
		jsonResponse.addProperty("status", true);
		jsonResponse.add("record", record);
		res.setContentType("application/json");
		res.setStatus(202);
        PrintWriter out = res.getWriter();
        out.print(jsonResponse.toString());
        out.flush();
   }
}
