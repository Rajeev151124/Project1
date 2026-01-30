package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterCustomerAccountGroupTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterCustomerAccountGroupTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer cagId;
	private String cagCode;
	private String cagDesc;
	private String prefix;
	private Long fromNo;
	private Long toNo;
	private Long currentNo;
	private Set masterCustomerTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterCustomerAccountGroupTbl() {
	}

	/** minimal constructor */
	public MasterCustomerAccountGroupTbl(String cagCode, Long fromNo,
			Long toNo, Long currentNo) {
		this.cagCode = cagCode;
		this.fromNo = fromNo;
		this.toNo = toNo;
		this.currentNo = currentNo;
	}

	/** full constructor */
	public MasterCustomerAccountGroupTbl(String cagCode, String cagDesc,
			String prefix, Long fromNo, Long toNo, Long currentNo,
			Set masterCustomerTbls) {
		this.cagCode = cagCode;
		this.cagDesc = cagDesc;
		this.prefix = prefix;
		this.fromNo = fromNo;
		this.toNo = toNo;
		this.currentNo = currentNo;
		this.masterCustomerTbls = masterCustomerTbls;
	}

	// Property accessors

	public Integer getCagId() {
		return this.cagId;
	}

	public void setCagId(Integer cagId) {
		this.cagId = cagId;
	}

	public String getCagCode() {
		return this.cagCode;
	}

	public void setCagCode(String cagCode) {
		this.cagCode = cagCode;
	}

	public String getCagDesc() {
		return this.cagDesc;
	}

	public void setCagDesc(String cagDesc) {
		this.cagDesc = cagDesc;
	}

	public String getPrefix() {
		return this.prefix;
	}

	public void setPrefix(String prefix) {
		this.prefix = prefix;
	}

	public Long getFromNo() {
		return this.fromNo;
	}

	public void setFromNo(Long fromNo) {
		this.fromNo = fromNo;
	}

	public Long getToNo() {
		return this.toNo;
	}

	public void setToNo(Long toNo) {
		this.toNo = toNo;
	}

	public Long getCurrentNo() {
		return this.currentNo;
	}

	public void setCurrentNo(Long currentNo) {
		this.currentNo = currentNo;
	}

	public Set getMasterCustomerTbls() {
		return this.masterCustomerTbls;
	}

	public void setMasterCustomerTbls(Set masterCustomerTbls) {
		this.masterCustomerTbls = masterCustomerTbls;
	}

}