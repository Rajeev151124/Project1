package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;
import org.apache.struts.action.ActionForm;

/**
 * MsPlantSpTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MsPlantSpTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String plantSpCode;
	private String plantSpDesc;
	private Set msMatServiceHeaderSpTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MsPlantSpTbl() {
	}

	/** minimal constructor */
	public MsPlantSpTbl(String plantSpCode) {
		this.plantSpCode = plantSpCode;
	}

	/** full constructor */
	public MsPlantSpTbl(String plantSpCode, String plantSpDesc,
			Set msMatServiceHeaderSpTbls) {
		this.plantSpCode = plantSpCode;
		this.plantSpDesc = plantSpDesc;
		this.msMatServiceHeaderSpTbls = msMatServiceHeaderSpTbls;
	}

	// Property accessors

	public String getPlantSpCode() {
		return this.plantSpCode;
	}

	public void setPlantSpCode(String plantSpCode) {
		this.plantSpCode = plantSpCode;
	}

	public String getPlantSpDesc() {
		return this.plantSpDesc;
	}

	public void setPlantSpDesc(String plantSpDesc) {
		this.plantSpDesc = plantSpDesc;
	}

	public Set getMsMatServiceHeaderSpTbls() {
		return this.msMatServiceHeaderSpTbls;
	}

	public void setMsMatServiceHeaderSpTbls(Set msMatServiceHeaderSpTbls) {
		this.msMatServiceHeaderSpTbls = msMatServiceHeaderSpTbls;
	}

}