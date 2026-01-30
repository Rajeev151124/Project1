package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterTestParametersTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterTestParametersTbl  extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer testParamId;
	private MasterUomSpTbl masterUomSpTbl;
	private String parameterLongDesc;
	private String resultType;
	private String qualitativeResult;
	private String paramShortDesc;
	private Byte isText;
	private Set labResultTbls = new HashSet(0);
	private Set labTestTbls = new HashSet(0);
	private Set parametersValueTbls = new HashSet(0);
	private Set assignParametersTbls = new HashSet(0);
	private String generatedBy;
	private String updatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private Date updatedDatetime;
	private Byte nablValue;
	//*** Added by Sunayana Mehar ***
	private String tatHours;
	
	// Property accessors

	public Integer getTestParamId() {
		return this.testParamId;
	}

	public String getTatHours() {
		return this.tatHours;
	}

	public void setTatHours(String tatHours) {
		this.tatHours = tatHours;
	}

	public void setTestParamId(Integer testParamId) {
		this.testParamId = testParamId;
	}


	public MasterUomSpTbl getMasterUomSpTbl() {
		return masterUomSpTbl;
	}

	public void setMasterUomSpTbl(MasterUomSpTbl masterUomSpTbl) {
		this.masterUomSpTbl = masterUomSpTbl;
	}

	public String getParameterLongDesc() {
		return this.parameterLongDesc;
	}

	public void setParameterLongDesc(String parameterLongDesc) {
		this.parameterLongDesc = parameterLongDesc;
	}

	public String getResultType() {
		return this.resultType;
	}

	public void setResultType(String resultType) {
		this.resultType = resultType;
	}

	public String getQualitativeResult() {
		return this.qualitativeResult;
	}

	public void setQualitativeResult(String qualitativeResult) {
		this.qualitativeResult = qualitativeResult;
	}

	public String getParamShortDesc() {
		return this.paramShortDesc;
	}

	public void setParamShortDesc(String paramShortDesc) {
		this.paramShortDesc = paramShortDesc;
	}

	public Byte getIsText() {
		return this.isText;
	}

	public void setIsText(Byte isText) {
		this.isText = isText;
	}

	public Set getLabResultTbls() {
		return this.labResultTbls;
	}

	public void setLabResultTbls(Set labResultTbls) {
		this.labResultTbls = labResultTbls;
	}

	public Set getLabTestTbls() {
		return this.labTestTbls;
	}

	public void setLabTestTbls(Set labTestTbls) {
		this.labTestTbls = labTestTbls;
	}

	public Set getParametersValueTbls() {
		return this.parametersValueTbls;
	}

	public void setParametersValueTbls(Set parametersValueTbls) {
		this.parametersValueTbls = parametersValueTbls;
	}

	public Set getAssignParametersTbls() {
		return this.assignParametersTbls;
	}

	public void setAssignParametersTbls(Set assignParametersTbls) {
		this.assignParametersTbls = assignParametersTbls;
	}

	public String getGeneratedBy() {
		return this.generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public String getUpdatedBy() {
		return this.updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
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

	public Date getUpdatedDatetime() {
		return this.updatedDatetime;
	}

	public void setUpdatedDatetime(Date updatedDatetime) {
		this.updatedDatetime = updatedDatetime;
	}

	public Byte getNablValue() {
		return nablValue;
	}

	public void setNablValue(Byte nablValue) {
		this.nablValue = nablValue;
	}
}