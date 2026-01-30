package com.cgsl.neura.bean;

/**
 * AssgnTemplateEmptypeTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class AssgnTemplateEmptypeTbl implements java.io.Serializable {

	// Fields

	private Integer assgnTemplateEmptypeId;
	private MasterEmpTypeTbl masterEmpTypeTbl;
	private MasterTemplateTbl masterTemplateTbl;

	// Constructors

	/** default constructor */
	public AssgnTemplateEmptypeTbl() {
	}

	/** full constructor */
	public AssgnTemplateEmptypeTbl(MasterEmpTypeTbl masterEmpTypeTbl,
			MasterTemplateTbl masterTemplateTbl) {
		this.masterEmpTypeTbl = masterEmpTypeTbl;
		this.masterTemplateTbl = masterTemplateTbl;
	}

	// Property accessors

	public Integer getAssgnTemplateEmptypeId() {
		return this.assgnTemplateEmptypeId;
	}

	public void setAssgnTemplateEmptypeId(Integer assgnTemplateEmptypeId) {
		this.assgnTemplateEmptypeId = assgnTemplateEmptypeId;
	}

	public MasterEmpTypeTbl getMasterEmpTypeTbl() {
		return this.masterEmpTypeTbl;
	}

	public void setMasterEmpTypeTbl(MasterEmpTypeTbl masterEmpTypeTbl) {
		this.masterEmpTypeTbl = masterEmpTypeTbl;
	}

	public MasterTemplateTbl getMasterTemplateTbl() {
		return this.masterTemplateTbl;
	}

	public void setMasterTemplateTbl(MasterTemplateTbl masterTemplateTbl) {
		this.masterTemplateTbl = masterTemplateTbl;
	}

}