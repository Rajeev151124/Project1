package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

/**
 * MasterCancerStagingTbl entity. @author MyEclipse Persistence Tools
 */

public class MasterCancerStagingTbl implements java.io.Serializable {

	// Fields

	private Long stagingId;
	private Long cancerId;
	private String TCancer;
	private String NCancer;
	private String MCancer;
	private String stagingCancer;
	private Long flag;
	private String figo;
	private Set cancerDetailsTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterCancerStagingTbl() {
	}

	/** minimal constructor */
	public MasterCancerStagingTbl(Long stagingId) {
		this.stagingId = stagingId;
	}

	/** full constructor */
	public MasterCancerStagingTbl(Long stagingId, Long cancerId,
			String TCancer, String NCancer, String MCancer,
			String stagingCancer, Long flag, String figo, Set cancerDetailsTbls) {
		this.stagingId = stagingId;
		this.cancerId = cancerId;
		this.TCancer = TCancer;
		this.NCancer = NCancer;
		this.MCancer = MCancer;
		this.stagingCancer = stagingCancer;
		this.flag = flag;
		this.figo = figo;
		this.cancerDetailsTbls = cancerDetailsTbls;
	}

	// Property accessors

	public Long getStagingId() {
		return this.stagingId;
	}

	public void setStagingId(Long stagingId) {
		this.stagingId = stagingId;
	}

	public Long getCancerId() {
		return this.cancerId;
	}

	public void setCancerId(Long cancerId) {
		this.cancerId = cancerId;
	}

	public String getTCancer() {
		return this.TCancer;
	}

	public void setTCancer(String TCancer) {
		this.TCancer = TCancer;
	}

	public String getNCancer() {
		return this.NCancer;
	}

	public void setNCancer(String NCancer) {
		this.NCancer = NCancer;
	}

	public String getMCancer() {
		return this.MCancer;
	}

	public void setMCancer(String MCancer) {
		this.MCancer = MCancer;
	}

	public String getStagingCancer() {
		return this.stagingCancer;
	}

	public void setStagingCancer(String stagingCancer) {
		this.stagingCancer = stagingCancer;
	}

	public Long getFlag() {
		return this.flag;
	}

	public void setFlag(Long flag) {
		this.flag = flag;
	}

	public String getFigo() {
		return this.figo;
	}

	public void setFigo(String figo) {
		this.figo = figo;
	}

	public Set getCancerDetailsTbls() {
		return this.cancerDetailsTbls;
	}

	public void setCancerDetailsTbls(Set cancerDetailsTbls) {
		this.cancerDetailsTbls = cancerDetailsTbls;
	}

}