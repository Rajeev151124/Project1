package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterTransferTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterTransferTbl  extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer transferId;
	private String transferDesc;
	// private Set nursingPostOpTbls = new HashSet(0);
	private Set nursingIntraOpTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterTransferTbl() {
	}

	/** full constructor */
	public MasterTransferTbl(String transferDesc,
			//Set nursingPostOpTbls,
			Set nursingIntraOpTbls) {
		this.transferDesc = transferDesc;
		//this.nursingPostOpTbls = nursingPostOpTbls;
		this.nursingIntraOpTbls = nursingIntraOpTbls;
	}

	// Property accessors

	public Integer getTransferId() {
		return this.transferId;
	}

	public void setTransferId(Integer transferId) {
		this.transferId = transferId;
	}

	public String getTransferDesc() {
		return this.transferDesc;
	}

	public void setTransferDesc(String transferDesc) {
		this.transferDesc = transferDesc;
	}

	/*public Set getNursingPostOpTbls() {
		return this.nursingPostOpTbls;
	}

	public void setNursingPostOpTbls(Set nursingPostOpTbls) {
		this.nursingPostOpTbls = nursingPostOpTbls;
	}*/

	public Set getNursingIntraOpTbls() {
		return this.nursingIntraOpTbls;
	}

	public void setNursingIntraOpTbls(Set nursingIntraOpTbls) {
		this.nursingIntraOpTbls = nursingIntraOpTbls;
	}

}