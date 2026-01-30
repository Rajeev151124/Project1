package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterPeriphralPulsesTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterPeriphralPulsesTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer periphralPulsesId;
	private String periphralPulsesDesc;
	private Set otPoaTbls = new HashSet(0);
	private Set preAnesthesiaCheckupTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterPeriphralPulsesTbl() {
	}

	/** full constructor */
	public MasterPeriphralPulsesTbl(String periphralPulsesDesc, Set otPoaTbls
			,Set preAnesthesiaCheckupTbls
			) {
		this.periphralPulsesDesc = periphralPulsesDesc;
		this.otPoaTbls = otPoaTbls;
		this.preAnesthesiaCheckupTbls = preAnesthesiaCheckupTbls;
	}

	// Property accessors

	public Integer getPeriphralPulsesId() {
		return this.periphralPulsesId;
	}

	public void setPeriphralPulsesId(Integer periphralPulsesId) {
		this.periphralPulsesId = periphralPulsesId;
	}

	public String getPeriphralPulsesDesc() {
		return this.periphralPulsesDesc;
	}

	public void setPeriphralPulsesDesc(String periphralPulsesDesc) {
		this.periphralPulsesDesc = periphralPulsesDesc;
	}

	public Set getOtPoaTbls() {
		return this.otPoaTbls;
	}

	public void setOtPoaTbls(Set otPoaTbls) {
		this.otPoaTbls = otPoaTbls;
	}

	public Set getPreAnesthesiaCheckupTbls() {
		return this.preAnesthesiaCheckupTbls;
	}

	public void setPreAnesthesiaCheckupTbls(Set preAnesthesiaCheckupTbls) {
		this.preAnesthesiaCheckupTbls = preAnesthesiaCheckupTbls;
	}

}