package com.cgsl.neura.bean;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * LabResultTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class LabResultTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String resultId;
	private LabTestTbl labTestTbl;
	//private MasterLabTbl masterLabTbl;
	private MasterMethodologySpTbl masterMethodologySpTbl;
	private MsLaboratorySpTbl msLaboratorySpTbl;
	private MasterTestParametersTbl masterTestParametersTbl;
	private MasterTestgroupTbl masterTestgroupTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private MasterTestTbl masterTestTbl;
	private LabSampleTbl labSampleTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private String result;
	private String comments;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private String authorizedBy;
	private boolean authorization;
	private boolean onHold;
	private String finalComments;
	private String status;
	private boolean deAuthorization;
	private boolean reVerification;
	private boolean isImageLoaded;
	private boolean isSensitiveResult;
	private Integer printCount;
	private String prefixType1;
	private Set pmrTbls = new HashSet(0);
	private Set diabeticChartTbls = new HashSet(0);

       //EXTRA PARAMETERS USED
    private ArrayList<ParametersValueTbl> paramValuesList = null;
	private String no_image="";
	private String criteria = "";
	private String path="";
	private String parameter="";
	private String lowerLimit="";
	private String upperLimit="";
	private String uom="";
	private boolean isQualitative=false;
	private boolean isQuantitative=false;
    private String prefixType;
    private String priority;
	// Constructors

	/** default constructor */
	public LabResultTbl() {
	}

	// Property accessors

	
	public String getPrefixType1() {
		return prefixType1;
	}

	public void setPrefixType1(String prefixType1) {
		this.prefixType1 = prefixType1;
	}
	
	public String getResultId() {
		return this.resultId;
	}

	public void setResultId(String resultId) {
		this.resultId = resultId;
	}

	public LabTestTbl getLabTestTbl() {
		return this.labTestTbl;
	}

	public void setLabTestTbl(LabTestTbl labTestTbl) {
		this.labTestTbl = labTestTbl;
	}

	public MsLaboratorySpTbl getMsLaboratorySpTbl() {
		return this.msLaboratorySpTbl;
	}

	public void setMsLaboratorySpTbl(MsLaboratorySpTbl msLaboratorySpTbl) {
		this.msLaboratorySpTbl = msLaboratorySpTbl;
	}

	public MasterTestParametersTbl getMasterTestParametersTbl() {
		return this.masterTestParametersTbl;
	}

	public void setMasterTestParametersTbl(
			MasterTestParametersTbl masterTestParametersTbl) {
		this.masterTestParametersTbl = masterTestParametersTbl;
	}

	public MasterTestgroupTbl getMasterTestgroupTbl() {
		return this.masterTestgroupTbl;
	}

	public void setMasterTestgroupTbl(MasterTestgroupTbl masterTestgroupTbl) {
		this.masterTestgroupTbl = masterTestgroupTbl;
	}

	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return this.episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}

	public MasterTestTbl getMasterTestTbl() {
		return this.masterTestTbl;
	}

	public void setMasterTestTbl(MasterTestTbl masterTestTbl) {
		this.masterTestTbl = masterTestTbl;
	}

	public LabSampleTbl getLabSampleTbl() {
		return this.labSampleTbl;
	}

	public void setLabSampleTbl(LabSampleTbl labSampleTbl) {
		this.labSampleTbl = labSampleTbl;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public String getResult() {
		return this.result;
	}

	public void setResult(String result) {
		this.result = result;
	}

	public String getComments() {
		return this.comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	public String getGeneratedBy() {
		return this.generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public Date getGeneratedTime() {
		return this.generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	public String getAuthorizedBy() {
		return this.authorizedBy;
	}

	public void setAuthorizedBy(String authorizedBy) {
		this.authorizedBy = authorizedBy;
	}

	public boolean getAuthorization() {
		return this.authorization;
	}

	public void setAuthorization(boolean authorization) {
		this.authorization = authorization;
	}

	public boolean getOnHold() {
		return this.onHold;
	}

	public void setOnHold(boolean onHold) {
		this.onHold = onHold;
	}

	public String getFinalComments() {
		return this.finalComments;
	}

	public void setFinalComments(String finalComments) {
		this.finalComments = finalComments;
	}

	public String getStatus() {
		return this.status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public boolean getDeAuthorization() {
		return this.deAuthorization;
	}

	public void setDeAuthorization(boolean deAuthorization) {
		this.deAuthorization = deAuthorization;
	}

	public boolean getReVerification() {
		return this.reVerification;
	}

	public void setReVerification(boolean reVerification) {
		this.reVerification = reVerification;
	}

	public boolean getIsImageLoaded() {
		return this.isImageLoaded;
	}

	public void setImageLoaded(boolean isImageLoaded) {
		this.isImageLoaded = isImageLoaded;
	}

	public void setSensitiveResult(boolean isSensitiveResult) {
		this.isSensitiveResult = isSensitiveResult;
	}

	public void setIsImageLoaded(boolean isImageLoaded) {
		this.isImageLoaded = isImageLoaded;
	}

	public boolean getIsSensitiveResult() {
		return this.isSensitiveResult;
	}

	public void setIsSensitiveResult(boolean isSensitiveResult) {
		this.isSensitiveResult = isSensitiveResult;
	}

	public Integer getPrintCount() {
		return this.printCount;
	}

	public void setPrintCount(Integer printCount) {
		this.printCount = printCount;
	}

	public Set getPmrTbls() {
		return this.pmrTbls;
	}

	public void setPmrTbls(Set pmrTbls) {
		this.pmrTbls = pmrTbls;
	}

	public Set getDiabeticChartTbls() {
		return this.diabeticChartTbls;
	}

	public void setDiabeticChartTbls(Set diabeticChartTbls) {
		this.diabeticChartTbls = diabeticChartTbls;
	}

        //extra setters and getters

       public boolean isQuantitative() {
		return isQuantitative;
	}

	public void setQuantitative(boolean isQuantitative) {
		this.isQuantitative = isQuantitative;
	}

	public boolean isQualitative() {
		return isQualitative;
	}

	public void setQualitative(boolean isQualitative) {
		this.isQualitative = isQualitative;
	}

	public String getParameter() {
		return parameter;
	}

	public void setParameter(String parameter) {
		this.parameter = parameter;
	}

	public String getLowerLimit() {
		return lowerLimit;
	}

	public void setLowerLimit(String lowerLimit) {
		this.lowerLimit = lowerLimit;
	}

	public String getUpperLimit() {
		return upperLimit;
	}

	public void setUpperLimit(String upperLimit) {
		this.upperLimit = upperLimit;
	}

	public String getUom() {
		return uom;
	}

	public void setUom(String uom) {
		this.uom = uom;
	}

	public String getPath() {
		return path;
	}

	public void setPath(String path) {
		this.path = path;
	}

	public String getCriteria() {
		return criteria;
	}

	public void setCriteria(String criteria) {
		this.criteria = criteria;
	}

	public String getNo_image() {
		return no_image;
	}

	public void setNo_image(String no_image) {
		this.no_image = no_image;
	}

	public String getPrefixType() {
		return prefixType;
	}

	public void setPrefixType(String prefixType) {
		this.prefixType = prefixType;
	}

	public ArrayList<ParametersValueTbl> getParamValuesList() {
		return paramValuesList;
	}

	public void setParamValuesList(ArrayList<ParametersValueTbl> paramValuesList) {
		this.paramValuesList = paramValuesList;
	}

	public MasterMethodologySpTbl getMasterMethodologySpTbl() {
		return masterMethodologySpTbl;
	}

	public void setMasterMethodologySpTbl(
			MasterMethodologySpTbl masterMethodologySpTbl) {
		this.masterMethodologySpTbl = masterMethodologySpTbl;
	}

	public String getPriority() {
		return priority;
	}

	public void setPriority(String priority) {
		this.priority = priority;
	}
	
	
	
	

}