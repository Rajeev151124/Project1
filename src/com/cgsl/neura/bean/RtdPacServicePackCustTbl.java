package com.cgsl.neura.bean;
import org.apache.struts.action.ActionForm;
/**
 * RtdPacServicePackCustTbl entity. @author MyEclipse Persistence Tools
 */

public class RtdPacServicePackCustTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Long rtdPacServicePackCustId;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	private RtdPackageHdrCustTbl rtdPackageHdrCustTbl;
	private Double quantity;

	

	// Property accessors

	public Long getRtdPacServicePackCustId() {
		return this.rtdPacServicePackCustId;
	}

	public void setRtdPacServicePackCustId(Long rtdPacServicePackCustId) {
		this.rtdPacServicePackCustId = rtdPacServicePackCustId;
	}

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTbl() {
		return this.msMatServiceHeaderSpTbl;
	}

	public void setMsMatServiceHeaderSpTbl(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
	}

	public RtdPackageHdrCustTbl getRtdPackageHdrCustTbl() {
		return this.rtdPackageHdrCustTbl;
	}

	public void setRtdPackageHdrCustTbl(
			RtdPackageHdrCustTbl rtdPackageHdrCustTbl) {
		this.rtdPackageHdrCustTbl = rtdPackageHdrCustTbl;
	}

	public Double getQuantity() {
		return this.quantity;
	}

	public void setQuantity(Double quantity) {
		this.quantity = quantity;
	}

}