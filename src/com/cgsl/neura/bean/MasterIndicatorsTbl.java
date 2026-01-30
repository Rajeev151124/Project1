package com.cgsl.neura.bean;
import org.apache.struts.action.ActionForm;
import java.util.HashSet;
import java.util.Set;

/**
 * MasterIndicatorsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterIndicatorsTbl extends ActionForm {

	// Fields

	private Long indicatorId;
	private String indicatorCode;
	private String indicatorDesc;
	private Set processingAutoclaveTbls = new HashSet(0);
	private Set inspectionAssemblyZoneTbls = new HashSet(0);
	private Set etoProcessingZoneTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	/* public MasterIndicatorsTbl() {
	} */

	/** full constructor */
	/* public MasterIndicatorsTbl(String indicatorCode, String indicatorDesc,
			Set processingAutoclaveTbls, Set inspectionAssemblyZoneTbls,
			Set etoProcessingZoneTbls) {
		this.indicatorCode = indicatorCode;
		this.indicatorDesc = indicatorDesc;
		this.processingAutoclaveTbls = processingAutoclaveTbls;
		this.inspectionAssemblyZoneTbls = inspectionAssemblyZoneTbls;
		this.etoProcessingZoneTbls = etoProcessingZoneTbls;
	} */

	// Property accessors

	public Long getIndicatorId() {
		return this.indicatorId;
	}

	public void setIndicatorId(Long indicatorId) {
		this.indicatorId = indicatorId;
	}

	public String getIndicatorCode() {
		return this.indicatorCode;
	}

	public void setIndicatorCode(String indicatorCode) {
		this.indicatorCode = indicatorCode;
	}

	public String getIndicatorDesc() {
		return this.indicatorDesc;
	}

	public void setIndicatorDesc(String indicatorDesc) {
		this.indicatorDesc = indicatorDesc;
	}

	public Set getProcessingAutoclaveTbls() {
		return this.processingAutoclaveTbls;
	}

	public void setProcessingAutoclaveTbls(Set processingAutoclaveTbls) {
		this.processingAutoclaveTbls = processingAutoclaveTbls;
	}

	public Set getInspectionAssemblyZoneTbls() {
		return this.inspectionAssemblyZoneTbls;
	}

	public void setInspectionAssemblyZoneTbls(Set inspectionAssemblyZoneTbls) {
		this.inspectionAssemblyZoneTbls = inspectionAssemblyZoneTbls;
	}

	public Set getEtoProcessingZoneTbls() {
		return this.etoProcessingZoneTbls;
	}

	public void setEtoProcessingZoneTbls(Set etoProcessingZoneTbls) {
		this.etoProcessingZoneTbls = etoProcessingZoneTbls;
	}

}