package com.cgsl.neura.bean;
import org.apache.struts.action.ActionForm;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

/**
 * MasterCleaningTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterCleaningTbl extends ActionForm {

	// Fields

	private Long cleaningId;
	private String cleaningCode;
	private String cleaningDesc;
	private String generatedBy;
	private String updatedBy;
	private Date generatedDate;
	private Date updatedDateTime;
	private Set decontaminationZoneTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	/* public MasterCleaningTbl() {
	} */

	/** full constructor */
	/* public MasterCleaningTbl(String cleaningCode, String cleaningDesc,
			Set decontaminationZoneTbls) {
		this.cleaningCode = cleaningCode;
		this.cleaningDesc = cleaningDesc;
		this.decontaminationZoneTbls = decontaminationZoneTbls;
	} */

	// Property accessors

	public Long getCleaningId() {
		return this.cleaningId;
	}

	public void setCleaningId(Long cleaningId) {
		this.cleaningId = cleaningId;
	}

	public String getCleaningCode() {
		return this.cleaningCode;
	}

	public void setCleaningCode(String cleaningCode) {
		this.cleaningCode = cleaningCode;
	}

	public String getCleaningDesc() {
		return this.cleaningDesc;
	}

	public void setCleaningDesc(String cleaningDesc) {
		this.cleaningDesc = cleaningDesc;
	}
	public String getGeneratedBy() {
		return generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public String getUpdatedBy() {
		return updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	public Date getGeneratedDate() {
		return generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public Date getUpdatedDateTime() {
		return updatedDateTime;
	}

	public void setUpdatedDateTime(Date updatedDateTime) {
		this.updatedDateTime = updatedDateTime;
	}

	public Set getDecontaminationZoneTbls() {
		return this.decontaminationZoneTbls;
	}

	public void setDecontaminationZoneTbls(Set decontaminationZoneTbls) {
		this.decontaminationZoneTbls = decontaminationZoneTbls;
	}

}