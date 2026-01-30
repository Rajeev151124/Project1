package com.cgsl.neura.bean;

/**
 * MasterIvcathTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterIvcathTbl implements java.io.Serializable {

	// Fields

	private Integer ivcathId;
	private String ivcathDesc;

	// Constructors

	/** default constructor */
	public MasterIvcathTbl() {
	}

	/** full constructor */
	public MasterIvcathTbl(String ivcathDesc) {
		this.ivcathDesc = ivcathDesc;
	}

	// Property accessors

	public Integer getIvcathId() {
		return this.ivcathId;
	}

	public void setIvcathId(Integer ivcathId) {
		this.ivcathId = ivcathId;
	}

	public String getIvcathDesc() {
		return this.ivcathDesc;
	}

	public void setIvcathDesc(String ivcathDesc) {
		this.ivcathDesc = ivcathDesc;
	}

}