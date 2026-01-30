package com.cgsl.neura.bean;
import org.apache.struts.action.ActionForm;
/**
 * LabOrganResultTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class LabOrganResultTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Long labOrganResultId;
	private MasterAntibioticsTbl masterAntibioticsTbl;
	private MasterOrganismTbl masterOrganismTbl;
	private String result;
	private String mic;
	private LabResultMcTbl labResultMcTbl;
	
	// Property accessors

	public Long getLabOrganResultId() {
		return this.labOrganResultId;
	}

	public void setLabOrganResultId(Long labOrganResultId) {
		this.labOrganResultId = labOrganResultId;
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

	public String getResult() {
		return this.result;
	}

	public void setResult(String result) {
		this.result = result;
	}

	public String getMic() {
		return this.mic;
	}

	public void setMic(String mic) {
		this.mic = mic;
	}

	public LabResultMcTbl getLabResultMcTbl() {
		return labResultMcTbl;
	}

	public void setLabResultMcTbl(LabResultMcTbl labResultMcTbl) {
		this.labResultMcTbl = labResultMcTbl;
	}

}