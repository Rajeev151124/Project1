package com.cgsl.neura.bean;


/**
 * MasterStockTypeTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterStockTypeTbl  implements java.io.Serializable {

	// Fields

	private Integer stockTypeId;
	private String stockTypeDesc;
	
	// Constructors

	/** default constructor */
	public MasterStockTypeTbl() {
	}

	/** full constructor */
	public MasterStockTypeTbl(String stockTypeDesc) {
		this.stockTypeDesc = stockTypeDesc;
	}

	// Property accessors

	public Integer getStockTypeId() {
		return this.stockTypeId;
	}

	public void setStockTypeId(Integer stockTypeId) {
		this.stockTypeId = stockTypeId;
	}

	public String getStockTypeDesc() {
		return this.stockTypeDesc;
	}

	public void setStockTypeDesc(String stockTypeDesc) {
		this.stockTypeDesc = stockTypeDesc;
	}
}