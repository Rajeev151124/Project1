package com.cgsl.neura.bean;
import org.apache.struts.action.ActionForm;
/**
 * OrgmsAntibioticsCnfgTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class OrgmsAntibioticsCnfgTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Long oaCnfgId;
	private MasterAntibioticsTbl masterAntibioticsTbl;
	private MasterOrganismTbl masterOrganismTbl;

	// Property accessors

	public Long getOaCnfgId() {
		return this.oaCnfgId;
	}

	public void setOaCnfgId(Long oaCnfgId) {
		this.oaCnfgId = oaCnfgId;
	}

	public MasterAntibioticsTbl getMasterAntibioticsTbl() {
		return this.masterAntibioticsTbl;
	}

	public void setMasterAntibioticsTbl(
			MasterAntibioticsTbl masterAntibioticsTbl) {
		this.masterAntibioticsTbl = masterAntibioticsTbl;
	}

	public MasterOrganismTbl getMasterOrganismTbl() {
		return this.masterOrganismTbl;
	}

	public void setMasterOrganismTbl(MasterOrganismTbl masterOrganismTbl) {
		this.masterOrganismTbl = masterOrganismTbl;
	}

}