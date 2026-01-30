package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

/**
 * BloodBagDetailsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class BloodBagDetailsTbl implements java.io.Serializable {

	// Fields

	private String bagId;
	private DonorDetailsTbl donorDetailsTbl;
	private MasterBloodGroupTbl masterBloodGroupTbl;
	private MasterBloodSupplierTbl masterBloodSupplierTbl;
	private String bloodComponent;
	private Date collectionDate;
	private Date expiryDate;
	private String recipientId;
	private Long reservedDetails;
	private String status;
	private Set bloodBagTestTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public BloodBagDetailsTbl() {
	}

	/** full constructor */
	public BloodBagDetailsTbl(DonorDetailsTbl donorDetailsTbl,
			MasterBloodGroupTbl masterBloodGroupTbl,
			MasterBloodSupplierTbl masterBloodSupplierTbl,
			String bloodComponent, Date collectionDate, Date expiryDate,
			String recipientId, Long reservedDetails, String status,
			Set bloodBagTestTbls) {
		this.donorDetailsTbl = donorDetailsTbl;
		this.masterBloodGroupTbl = masterBloodGroupTbl;
		this.masterBloodSupplierTbl = masterBloodSupplierTbl;
		this.bloodComponent = bloodComponent;
		this.collectionDate = collectionDate;
		this.expiryDate = expiryDate;
		this.recipientId = recipientId;
		this.reservedDetails = reservedDetails;
		this.status = status;
		this.bloodBagTestTbls = bloodBagTestTbls;
	}

	// Property accessors

	public String getBagId() {
		return this.bagId;
	}

	public void setBagId(String bagId) {
		this.bagId = bagId;
	}

	public DonorDetailsTbl getDonorDetailsTbl() {
		return this.donorDetailsTbl;
	}

	public void setDonorDetailsTbl(DonorDetailsTbl donorDetailsTbl) {
		this.donorDetailsTbl = donorDetailsTbl;
	}

	public MasterBloodGroupTbl getMasterBloodGroupTbl() {
		return this.masterBloodGroupTbl;
	}

	public void setMasterBloodGroupTbl(MasterBloodGroupTbl masterBloodGroupTbl) {
		this.masterBloodGroupTbl = masterBloodGroupTbl;
	}

	public MasterBloodSupplierTbl getMasterBloodSupplierTbl() {
		return this.masterBloodSupplierTbl;
	}

	public void setMasterBloodSupplierTbl(
			MasterBloodSupplierTbl masterBloodSupplierTbl) {
		this.masterBloodSupplierTbl = masterBloodSupplierTbl;
	}

	public String getBloodComponent() {
		return this.bloodComponent;
	}

	public void setBloodComponent(String bloodComponent) {
		this.bloodComponent = bloodComponent;
	}

	public Date getCollectionDate() {
		return this.collectionDate;
	}

	public void setCollectionDate(Date collectionDate) {
		this.collectionDate = collectionDate;
	}

	public Date getExpiryDate() {
		return this.expiryDate;
	}

	public void setExpiryDate(Date expiryDate) {
		this.expiryDate = expiryDate;
	}

	public String getRecipientId() {
		return this.recipientId;
	}

	public void setRecipientId(String recipientId) {
		this.recipientId = recipientId;
	}

	public Long getReservedDetails() {
		return this.reservedDetails;
	}

	public void setReservedDetails(Long reservedDetails) {
		this.reservedDetails = reservedDetails;
	}

	public String getStatus() {
		return this.status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Set getBloodBagTestTbls() {
		return this.bloodBagTestTbls;
	}

	public void setBloodBagTestTbls(Set bloodBagTestTbls) {
		this.bloodBagTestTbls = bloodBagTestTbls;
	}

}