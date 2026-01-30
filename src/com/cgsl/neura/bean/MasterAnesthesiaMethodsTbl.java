package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * MasterAnesthesiaMethodsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterAnesthesiaMethodsTbl extends ActionForm implements java.io.Serializable {

	private static final long serialVersionUID = 1644379545906946970L;
	private Integer anesthesiaMethodId;
	private String anesthesiaMethodDesc;

	// Constructors

	/** default constructor */
	public MasterAnesthesiaMethodsTbl() {
	}

	/** full constructor */
	public MasterAnesthesiaMethodsTbl(String anesthesiaMethodDesc) {
		this.anesthesiaMethodDesc = anesthesiaMethodDesc;
	}

	// Property accessors

	public Integer getAnesthesiaMethodId() {
		return this.anesthesiaMethodId;
	}

	public void setAnesthesiaMethodId(Integer anesthesiaMethodId) {
		this.anesthesiaMethodId = anesthesiaMethodId;
	}

	public String getAnesthesiaMethodDesc() {
		return this.anesthesiaMethodDesc;
	}

	public void setAnesthesiaMethodDesc(String anesthesiaMethodDesc) {
		this.anesthesiaMethodDesc = anesthesiaMethodDesc;
	}

}