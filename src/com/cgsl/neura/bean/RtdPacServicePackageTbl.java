package com.cgsl.neura.bean;
import org.apache.struts.action.ActionForm;

/**
 * RtdPacServicePackageTbl entity. @author MyEclipse Persistence Tools
 */

public class RtdPacServicePackageTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Long rtdPacServicePackId;
	private RtdPackageHdrTbl rtdPackageHdrTbl;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	private Double quantity;

	

	// Property accessors

	public Long getRtdPacServicePackId() {
		return this.rtdPacServicePackId;
	}

	public void setRtdPacServicePackId(Long rtdPacServicePackId) {
		this.rtdPacServicePackId = rtdPacServicePackId;
	}

	public RtdPackageHdrTbl getRtdPackageHdrTbl() {
		return this.rtdPackageHdrTbl;
	}

	public void setRtdPackageHdrTbl(RtdPackageHdrTbl rtdPackageHdrTbl) {
		this.rtdPackageHdrTbl = rtdPackageHdrTbl;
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