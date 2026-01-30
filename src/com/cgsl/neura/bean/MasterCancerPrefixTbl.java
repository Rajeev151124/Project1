package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

/**
 * MasterCancerPrefixTbl entity. @author MyEclipse Persistence Tools
 */

public class MasterCancerPrefixTbl implements java.io.Serializable {

	// Fields

	private Long prefixId;
	private Long stagingId;
	private String prefixCode;
	private String prefixDescription;
	private Long flag;
	private Set cancerDetailsTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterCancerPrefixTbl() {
	}

	/** minimal constructor */
	public MasterCancerPrefixTbl(Long prefixId) {
		this.prefixId = prefixId;
	}

	/** full constructor */
	public MasterCancerPrefixTbl(Long prefixId, Long stagingId,
			String prefixCode, String prefixDescription, Long flag,
			Set cancerDetailsTbls) {
		this.prefixId = prefixId;
		this.stagingId = stagingId;
		this.prefixCode = prefixCode;
		this.prefixDescription = prefixDescription;
		this.flag = flag;
		this.cancerDetailsTbls = cancerDetailsTbls;
	}

	// Property accessors
	public String getPrefixCode() {
		return prefixCode;
	}

	public void setPrefixCode(String prefixCode) {
		this.prefixCode = prefixCode;
	}
	public Long getPrefixId() {
		return this.prefixId;
	}

	public void setPrefixId(Long prefixId) {
		this.prefixId = prefixId;
	}

	public Long getStagingId() {
		return this.stagingId;
	}

	public void setStagingId(Long stagingId) {
		this.stagingId = stagingId;
	}

	public String getPrefixDescription() {
		return this.prefixDescription;
	}

	public void setPrefixDescription(String prefixDescription) {
		this.prefixDescription = prefixDescription;
	}

	public Long getFlag() {
		return this.flag;
	}

	public void setFlag(Long flag) {
		this.flag = flag;
	}

	public Set getCancerDetailsTbls() {
		return this.cancerDetailsTbls;
	}

	public void setCancerDetailsTbls(Set cancerDetailsTbls) {
		this.cancerDetailsTbls = cancerDetailsTbls;
	}

}