package com.cgsl.neura.bean;
import org.apache.struts.action.ActionForm;
/**
 * RtdPacServiceAssgnTbl entity. @author MyEclipse Persistence Tools
 */

public class RtdPacServiceAssgnTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Long rtdPacServiceAssgnId;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTblByMaterialServiceSpId;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTblByMaterialPackageSpId;

	
	// Property accessors

	public Long getRtdPacServiceAssgnId() {
		return this.rtdPacServiceAssgnId;
	}

	public void setRtdPacServiceAssgnId(Long rtdPacServiceAssgnId) {
		this.rtdPacServiceAssgnId = rtdPacServiceAssgnId;
	}

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTblByMaterialServiceSpId() {
		return msMatServiceHeaderSpTblByMaterialServiceSpId;
	}

	public void setMsMatServiceHeaderSpTblByMaterialServiceSpId(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTblByMaterialServiceSpId) {
		this.msMatServiceHeaderSpTblByMaterialServiceSpId = msMatServiceHeaderSpTblByMaterialServiceSpId;
	}

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTblByMaterialPackageSpId() {
		return msMatServiceHeaderSpTblByMaterialPackageSpId;
	}

	public void setMsMatServiceHeaderSpTblByMaterialPackageSpId(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTblByMaterialPackageSpId) {
		this.msMatServiceHeaderSpTblByMaterialPackageSpId = msMatServiceHeaderSpTblByMaterialPackageSpId;
	}
	

}