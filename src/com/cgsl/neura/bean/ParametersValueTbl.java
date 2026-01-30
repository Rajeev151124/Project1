package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;
import com.cgsl.neura.bean.MasterTestParametersTbl;
/**
 * ParametersValueTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class ParametersValueTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Long parametersValueId;
	private MasterTestParametersTbl masterTestParametersTbl;
	private MasterHumanTypeTbl masterHumanTypeTbl;
	private Long fromAge;
	private Long toAge;
	private String unitFromAge;
	private String unitToAge;
	private String operator1;
	private String operator2;
	private String operator3;
	private String operator4;
	private String prefix;
	private Double value1;
	private Double value2;
	private String suffix;
	private Date generatedDate;
	private Date updatedDate;
	private Date updatedBy;
	private String prefixDesc;
			
	// Property accessors

	public Long getParametersValueId() {
		return this.parametersValueId;
	}

	public void setParametersValueId(Long parametersValueId) {
		this.parametersValueId = parametersValueId;
	}

	public MasterTestParametersTbl getMasterTestParametersTbl() {
		return this.masterTestParametersTbl;
	}

	public void setMasterTestParametersTbl(
			MasterTestParametersTbl masterTestParametersTbl) {
		this.masterTestParametersTbl = masterTestParametersTbl;
	}

	public MasterHumanTypeTbl getMasterHumanTypeTbl() {
		return this.masterHumanTypeTbl;
	}

	public void setMasterHumanTypeTbl(MasterHumanTypeTbl masterHumanTypeTbl) {
		this.masterHumanTypeTbl = masterHumanTypeTbl;
	}

	public Long getFromAge() {
		return this.fromAge;
	}

	public void setFromAge(Long fromAge) {
		this.fromAge = fromAge;
	}

	public Long getToAge() {
		return this.toAge;
	}

	public void setToAge(Long toAge) {
		this.toAge = toAge;
	}

	public String getUnitFromAge() {
		return this.unitFromAge;
	}

	public void setUnitFromAge(String unitFromAge) {
		this.unitFromAge = unitFromAge;
	}

	public String getUnitToAge() {
		return this.unitToAge;
	}

	public void setUnitToAge(String unitToAge) {
		this.unitToAge = unitToAge;
	}

	public String getOperator1() {
		return this.operator1;
	}

	public void setOperator1(String operator1) {
		this.operator1 = operator1;
	}

	public String getOperator2() {
		return this.operator2;
	}

	public void setOperator2(String operator2) {
		this.operator2 = operator2;
	}

	public String getOperator3() {
		return this.operator3;
	}

	public void setOperator3(String operator3) {
		this.operator3 = operator3;
	}

	public String getOperator4() {
		return this.operator4;
	}

	public void setOperator4(String operator4) {
		this.operator4 = operator4;
	}

	public String getPrefix() {
		return this.prefix;
	}

	public void setPrefix(String prefix) {
		this.prefix = prefix;
	}

	public Double getValue1() {
		return this.value1;
	}

	public void setValue1(Double value1) {
		this.value1 = value1;
	}

	public Double getValue2() {
		return this.value2;
	}

	public void setValue2(Double value2) {
		this.value2 = value2;
	}

	public String getSuffix() {
		return this.suffix;
	}

	public void setSuffix(String suffix) {
		this.suffix = suffix;
	}

	public Date getGeneratedDate() {
		return generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public Date getUpdatedDate() {
		return updatedDate;
	}

	public void setUpdatedDate(Date updatedDate) {
		this.updatedDate = updatedDate;
	}

	public Date getUpdatedBy() {
		return updatedBy;
	}

	public void setUpdatedBy(Date updatedBy) {
		this.updatedBy = updatedBy;
	}

	public String getPrefixDesc() {
		return prefixDesc;
	}

	public void setPrefixDesc(String prefixDesc) {
		this.prefixDesc = prefixDesc;
	}
	
	

}