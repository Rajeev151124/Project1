package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

/**
 * MasterBloodSupplierTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterBloodSupplierTbl implements java.io.Serializable {

	// Fields

	private Integer bloodSupplierId;
	private MasterStateTbl masterStateTbl;
	private MasterCountryTbl masterCountryTbl;
	private String bloodSupplierDesc;
	private String address1;
	private String address2;
	private String city;
	private Set bloodBagDetailsTbls = new HashSet(0);
	
	// Constructors

	/** default constructor */
	public MasterBloodSupplierTbl() {
	}

	/** full constructor */
	public MasterBloodSupplierTbl(MasterStateTbl masterStateTbl,
			MasterCountryTbl masterCountryTbl, String bloodSupplierDesc,
			String address1, String address2, String city,
			Set bloodBagDetailsTbls) {
		this.masterStateTbl = masterStateTbl;
		this.masterCountryTbl = masterCountryTbl;
		this.bloodSupplierDesc = bloodSupplierDesc;
		this.address1 = address1;
		this.address2 = address2;
		this.city = city;
		this.bloodBagDetailsTbls = bloodBagDetailsTbls;
	}

	// Property accessors

	public Integer getBloodSupplierId() {
		return this.bloodSupplierId;
	}

	public void setBloodSupplierId(Integer bloodSupplierId) {
		this.bloodSupplierId = bloodSupplierId;
	}

	public MasterStateTbl getMasterStateTbl() {
		return this.masterStateTbl;
	}

	public void setMasterStateTbl(MasterStateTbl masterStateTbl) {
		this.masterStateTbl = masterStateTbl;
	}

	public MasterCountryTbl getMasterCountryTbl() {
		return this.masterCountryTbl;
	}

	public void setMasterCountryTbl(MasterCountryTbl masterCountryTbl) {
		this.masterCountryTbl = masterCountryTbl;
	}

	public String getBloodSupplierDesc() {
		return this.bloodSupplierDesc;
	}

	public void setBloodSupplierDesc(String bloodSupplierDesc) {
		this.bloodSupplierDesc = bloodSupplierDesc;
	}

	public String getAddress1() {
		return this.address1;
	}

	public void setAddress1(String address1) {
		this.address1 = address1;
	}

	public String getAddress2() {
		return this.address2;
	}

	public void setAddress2(String address2) {
		this.address2 = address2;
	}

	public String getCity() {
		return this.city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public Set getBloodBagDetailsTbls() {
		return this.bloodBagDetailsTbls;
	}

	public void setBloodBagDetailsTbls(Set bloodBagDetailsTbls) {
		this.bloodBagDetailsTbls = bloodBagDetailsTbls;
	}
}