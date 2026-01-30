package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterCostEltCategoryTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterCostEltCategoryTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer categoryId;
	private String categoryDesc;
	private String CFlag;
	private Set masterSecCostElementTbls = new HashSet(0);
	private Set masterPriCostElementTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterCostEltCategoryTbl() {
	}

	/** full constructor */
	public MasterCostEltCategoryTbl(String categoryDesc, String CFlag,
			Set masterSecCostElementTbls, Set masterPriCostElementTbls) {
		this.categoryDesc = categoryDesc;
		this.CFlag = CFlag;
		this.masterSecCostElementTbls = masterSecCostElementTbls;
		this.masterPriCostElementTbls = masterPriCostElementTbls;
	}

	// Property accessors

	public Integer getCategoryId() {
		return this.categoryId;
	}

	public void setCategoryId(Integer categoryId) {
		this.categoryId = categoryId;
	}

	public String getCategoryDesc() {
		return this.categoryDesc;
	}

	public void setCategoryDesc(String categoryDesc) {
		this.categoryDesc = categoryDesc;
	}

	public String getCFlag() {
		return this.CFlag;
	}

	public void setCFlag(String CFlag) {
		this.CFlag = CFlag;
	}

	public Set getMasterSecCostElementTbls() {
		return this.masterSecCostElementTbls;
	}

	public void setMasterSecCostElementTbls(Set masterSecCostElementTbls) {
		this.masterSecCostElementTbls = masterSecCostElementTbls;
	}

	public Set getMasterPriCostElementTbls() {
		return this.masterPriCostElementTbls;
	}

	public void setMasterPriCostElementTbls(Set masterPriCostElementTbls) {
		this.masterPriCostElementTbls = masterPriCostElementTbls;
	}

}