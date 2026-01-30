package com.cgsl.neura.bean;

/**
 * MatRouteAssgnTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MatRouteAssgnTbl implements java.io.Serializable {

	// Fields

	private MasterRouteTbl masterRouteTbl;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;

	// Property accessors

	public MasterRouteTbl getMasterRouteTbl() {
		return this.masterRouteTbl;
	}

	public void setMasterRouteTbl(MasterRouteTbl masterRouteTbl) {
		this.masterRouteTbl = masterRouteTbl;
	}

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTbl() {
		return this.msMatServiceHeaderSpTbl;
	}

	public void setMsMatServiceHeaderSpTbl(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
	}

}