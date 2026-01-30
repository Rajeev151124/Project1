package com.cgsl.neura.bean;
import org.apache.struts.action.ActionForm;
/**
 * RtdPacServicePackPatTbl entity. @author MyEclipse Persistence Tools
 */

public class RtdPacServicePackPatTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Long rtdPacServicePackPatId;
	private RtdPackageHdrPatientTbl rtdPackageHdrPatientTbl;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	private Double quantity;

	// Constructors

	/** default constructor */
	public RtdPacServicePackPatTbl() {
	}

	/** full constructor */
	public RtdPacServicePackPatTbl(
			RtdPackageHdrPatientTbl rtdPackageHdrPatientTbl,
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl, Double quantity) {
		this.rtdPackageHdrPatientTbl = rtdPackageHdrPatientTbl;
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
		this.quantity = quantity;
	}

	// Property accessors

	public Long getRtdPacServicePackPatId() {
		return this.rtdPacServicePackPatId;
	}

	public void setRtdPacServicePackPatId(Long rtdPacServicePackPatId) {
		this.rtdPacServicePackPatId = rtdPacServicePackPatId;
	}

	public RtdPackageHdrPatientTbl getRtdPackageHdrPatientTbl() {
		return this.rtdPackageHdrPatientTbl;
	}

	public void setRtdPackageHdrPatientTbl(
			RtdPackageHdrPatientTbl rtdPackageHdrPatientTbl) {
		this.rtdPackageHdrPatientTbl = rtdPackageHdrPatientTbl;
	}

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTbl() {
		return this.msMatServiceHeaderSpTbl;
	}

	public void setMsMatServiceHeaderSpTbl(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
	}

	public Double getQuantity() {
		return this.quantity;
	}

	public void setQuantity(Double quantity) {
		this.quantity = quantity;
	}

}