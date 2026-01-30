package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterEpisiotomyTypeTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterEpisiotomyTypeTbl extends ActionForm  implements java.io.Serializable {

	// Fields

	private Integer episiotomyTypeId;
	private String episiotomyTypeDesc;
	private Set stage2MaternalDetailsTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterEpisiotomyTypeTbl() {
	}

	/** full constructor */
	public MasterEpisiotomyTypeTbl(String episiotomyTypeDesc,
			Set stage2MaternalDetailsTbls) {
		this.episiotomyTypeDesc = episiotomyTypeDesc;
		this.stage2MaternalDetailsTbls = stage2MaternalDetailsTbls;
	}

	// Property accessors

	public Integer getEpisiotomyTypeId() {
		return this.episiotomyTypeId;
	}

	public void setEpisiotomyTypeId(Integer episiotomyTypeId) {
		this.episiotomyTypeId = episiotomyTypeId;
	}

	public String getEpisiotomyTypeDesc() {
		return this.episiotomyTypeDesc;
	}

	public void setEpisiotomyTypeDesc(String episiotomyTypeDesc) {
		this.episiotomyTypeDesc = episiotomyTypeDesc;
	}

	public Set getStage2MaternalDetailsTbls() {
		return this.stage2MaternalDetailsTbls;
	}

	public void setStage2MaternalDetailsTbls(Set stage2MaternalDetailsTbls) {
		this.stage2MaternalDetailsTbls = stage2MaternalDetailsTbls;
	}

}