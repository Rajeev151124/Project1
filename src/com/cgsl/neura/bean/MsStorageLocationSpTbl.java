package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

/**
 * MsStorageLocationSpTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MsStorageLocationSpTbl implements java.io.Serializable {

	// Fields

	private String storageLocationSpId;
	private String storageLocationSpDesc;
	private Set msMatServiceHeaderSpTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MsStorageLocationSpTbl() {
	}

	/** minimal constructor */
	public MsStorageLocationSpTbl(String storageLocationSpId) {
		this.storageLocationSpId = storageLocationSpId;
	}

	/** full constructor */
	public MsStorageLocationSpTbl(String storageLocationSpId,
			String storageLocationSpDesc, Set msMatServiceHeaderSpTbls) {
		this.storageLocationSpId = storageLocationSpId;
		this.storageLocationSpDesc = storageLocationSpDesc;
		this.msMatServiceHeaderSpTbls = msMatServiceHeaderSpTbls;
	}

	// Property accessors

	public String getStorageLocationSpId() {
		return this.storageLocationSpId;
	}

	public void setStorageLocationSpId(String storageLocationSpId) {
		this.storageLocationSpId = storageLocationSpId;
	}

	public String getStorageLocationSpDesc() {
		return this.storageLocationSpDesc;
	}

	public void setStorageLocationSpDesc(String storageLocationSpDesc) {
		this.storageLocationSpDesc = storageLocationSpDesc;
	}

	public Set getMsMatServiceHeaderSpTbls() {
		return this.msMatServiceHeaderSpTbls;
	}

	public void setMsMatServiceHeaderSpTbls(Set msMatServiceHeaderSpTbls) {
		this.msMatServiceHeaderSpTbls = msMatServiceHeaderSpTbls;
	}

}