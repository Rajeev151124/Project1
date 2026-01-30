package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MsMaterialPackGroupSpTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MsMaterialPackGroupSpTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String materialPackGroupSpCode;
	private String materialPackGroupSpDesc;
	private Set msMatPackGrpAssgnSpTbls = new HashSet(0);
	private Set msMatServiceHeaderSpTbls = new HashSet(0);
	public String getMaterialPackGroupSpCode() {
		return materialPackGroupSpCode;
	}
	public void setMaterialPackGroupSpCode(String materialPackGroupSpCode) {
		this.materialPackGroupSpCode = materialPackGroupSpCode;
	}
	public String getMaterialPackGroupSpDesc() {
		return materialPackGroupSpDesc;
	}
	public void setMaterialPackGroupSpDesc(String materialPackGroupSpDesc) {
		this.materialPackGroupSpDesc = materialPackGroupSpDesc;
	}
	public Set getMsMatPackGrpAssgnSpTbls() {
		return msMatPackGrpAssgnSpTbls;
	}
	public void setMsMatPackGrpAssgnSpTbls(Set msMatPackGrpAssgnSpTbls) {
		this.msMatPackGrpAssgnSpTbls = msMatPackGrpAssgnSpTbls;
	}
	public Set getMsMatServiceHeaderSpTbls() {
		return msMatServiceHeaderSpTbls;
	}
	public void setMsMatServiceHeaderSpTbls(Set msMatServiceHeaderSpTbls) {
		this.msMatServiceHeaderSpTbls = msMatServiceHeaderSpTbls;
	}

	

}