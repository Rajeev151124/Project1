package com.cgsl.neura.bean;


/**
 * MasterIntraOpComplicationsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterIntraOpComplicationsTbl implements java.io.Serializable {

	// Fields

	private Integer intraOpComplicationsId;
	private String intraOpComplicationsDesc;
	//private Set anesthesiaIntraOpTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterIntraOpComplicationsTbl() {
	}

	/** full constructor */
	public MasterIntraOpComplicationsTbl(String intraOpComplicationsDesc
		//,Set anesthesiaIntraOpTbls
		) {
		this.intraOpComplicationsDesc = intraOpComplicationsDesc;
		//this.anesthesiaIntraOpTbls = anesthesiaIntraOpTbls;
	}

	// Property accessors

	public Integer getIntraOpComplicationsId() {
		return this.intraOpComplicationsId;
	}

	public void setIntraOpComplicationsId(Integer intraOpComplicationsId) {
		this.intraOpComplicationsId = intraOpComplicationsId;
	}

	public String getIntraOpComplicationsDesc() {
		return this.intraOpComplicationsDesc;
	}

	public void setIntraOpComplicationsDesc(String intraOpComplicationsDesc) {
		this.intraOpComplicationsDesc = intraOpComplicationsDesc;
	}

/*	public Set getAnesthesiaIntraOpTbls() {
		return this.anesthesiaIntraOpTbls;
	}

	public void setAnesthesiaIntraOpTbls(Set anesthesiaIntraOpTbls) {
		this.anesthesiaIntraOpTbls = anesthesiaIntraOpTbls;
	}*/

}