package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

/**
 * MasterAnesthesiaTypeTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterAnesthesiaTypeTbl implements java.io.Serializable {

	// Fields

	private Integer anesthesiaTypeId;
	private String anesthesiaTypeDesc;
	private Set anesthesiaIntraOpTbls = new HashSet(0);
	private Set masterInhalationAgentTbls = new HashSet(0);
	private Set masterEttSizeTbls = new HashSet(0);
	private Set masterAntisialogogueTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterAnesthesiaTypeTbl() {
	}

	/** full constructor */
	public MasterAnesthesiaTypeTbl(String anesthesiaTypeDesc,
			Set anesthesiaIntraOpTbls, Set masterInhalationAgentTbls,
			Set masterEttSizeTbls, Set masterAntisialogogueTbls) {
		this.anesthesiaTypeDesc = anesthesiaTypeDesc;
		this.anesthesiaIntraOpTbls = anesthesiaIntraOpTbls;
		this.masterInhalationAgentTbls = masterInhalationAgentTbls;
		this.masterEttSizeTbls = masterEttSizeTbls;
		this.masterAntisialogogueTbls = masterAntisialogogueTbls;
	}

	// Property accessors

	public Integer getAnesthesiaTypeId() {
		return this.anesthesiaTypeId;
	}

	public void setAnesthesiaTypeId(Integer anesthesiaTypeId) {
		this.anesthesiaTypeId = anesthesiaTypeId;
	}

	public String getAnesthesiaTypeDesc() {
		return this.anesthesiaTypeDesc;
	}

	public void setAnesthesiaTypeDesc(String anesthesiaTypeDesc) {
		this.anesthesiaTypeDesc = anesthesiaTypeDesc;
	}

	public Set getAnesthesiaIntraOpTbls() {
		return this.anesthesiaIntraOpTbls;
	}

	public void setAnesthesiaIntraOpTbls(Set anesthesiaIntraOpTbls) {
		this.anesthesiaIntraOpTbls = anesthesiaIntraOpTbls;
	}

	public Set getMasterInhalationAgentTbls() {
		return this.masterInhalationAgentTbls;
	}

	public void setMasterInhalationAgentTbls(Set masterInhalationAgentTbls) {
		this.masterInhalationAgentTbls = masterInhalationAgentTbls;
	}

	public Set getMasterEttSizeTbls() {
		return this.masterEttSizeTbls;
	}

	public void setMasterEttSizeTbls(Set masterEttSizeTbls) {
		this.masterEttSizeTbls = masterEttSizeTbls;
	}

	public Set getMasterAntisialogogueTbls() {
		return this.masterAntisialogogueTbls;
	}

	public void setMasterAntisialogogueTbls(Set masterAntisialogogueTbls) {
		this.masterAntisialogogueTbls = masterAntisialogogueTbls;
	}

}