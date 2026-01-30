package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterThemeTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterThemeTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer themeId;
	private String themeDesc;
	private Set userProfilesTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterThemeTbl() {
	}

	/** full constructor */
	public MasterThemeTbl(String themeDesc, Set userProfilesTbls) {
		this.themeDesc = themeDesc;
		this.userProfilesTbls = userProfilesTbls;
	}

	// Property accessors

	public Integer getThemeId() {
		return this.themeId;
	}

	public void setThemeId(Integer themeId) {
		this.themeId = themeId;
	}

	public String getThemeDesc() {
		return this.themeDesc;
	}

	public void setThemeDesc(String themeDesc) {
		this.themeDesc = themeDesc;
	}

	public Set getUserProfilesTbls() {
		return this.userProfilesTbls;
	}

	public void setUserProfilesTbls(Set userProfilesTbls) {
		this.userProfilesTbls = userProfilesTbls;
	}

}