package com.cgsl.neura.bean;

import java.util.Date;

/**
 * ReviewOfSystemsItemsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class ReviewOfSystemsItemsTbl implements java.io.Serializable {

	// Fields

	private Integer reviewOfSystemsItemsId;
	private MasterReviewSystemsTbl masterReviewSystemsTbl;
	private String description;
	private Date generatedDate;
	private String generatedBy;
	private Date updatedDate;
	private String updatedBy;

	// Constructors

	/** default constructor */
	public ReviewOfSystemsItemsTbl() {
	}

	/** minimal constructor */
	public ReviewOfSystemsItemsTbl(Integer reviewOfSystemsItemsId) {
		this.reviewOfSystemsItemsId = reviewOfSystemsItemsId;
	}

	/** full constructor */
	public ReviewOfSystemsItemsTbl(Integer reviewOfSystemsItemsId,
			MasterReviewSystemsTbl masterReviewSystemsTbl, String description,
			Date generatedDate, String generatedBy, Date updatedDate,
			String updatedBy) {
		this.reviewOfSystemsItemsId = reviewOfSystemsItemsId;
		this.masterReviewSystemsTbl = masterReviewSystemsTbl;
		this.description = description;
		this.generatedDate = generatedDate;
		this.generatedBy = generatedBy;
		this.updatedDate = updatedDate;
		this.updatedBy = updatedBy;
	}

	// Property accessors

	public Integer getReviewOfSystemsItemsId() {
		return this.reviewOfSystemsItemsId;
	}

	public void setReviewOfSystemsItemsId(Integer reviewOfSystemsItemsId) {
		this.reviewOfSystemsItemsId = reviewOfSystemsItemsId;
	}

	public MasterReviewSystemsTbl getMasterReviewSystemsTbl() {
		return this.masterReviewSystemsTbl;
	}

	public void setMasterReviewSystemsTbl(
			MasterReviewSystemsTbl masterReviewSystemsTbl) {
		this.masterReviewSystemsTbl = masterReviewSystemsTbl;
	}

	public String getDescription() {
		return this.description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public String getGeneratedBy() {
		return this.generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public Date getUpdatedDate() {
		return this.updatedDate;
	}

	public void setUpdatedDate(Date updatedDate) {
		this.updatedDate = updatedDate;
	}

	public String getUpdatedBy() {
		return this.updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

}