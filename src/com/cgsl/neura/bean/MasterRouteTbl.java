package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

/**
 * MasterRouteTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterRouteTbl implements java.io.Serializable {

	// Fields

	private String routeCode;
	private String routeShortDesc;
	private String routeLongDesc;
	private Set matRouteAssgnTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterRouteTbl() {
	}

	/** minimal constructor */
	public MasterRouteTbl(String routeCode) {
		this.routeCode = routeCode;
	}

	/** full constructor */
	public MasterRouteTbl(String routeCode, String routeShortDesc,
			String routeLongDesc, Set matRouteAssgnTbls) {
		this.routeCode = routeCode;
		this.routeShortDesc = routeShortDesc;
		this.routeLongDesc = routeLongDesc;
		this.matRouteAssgnTbls = matRouteAssgnTbls;
	}

	// Property accessors

	public String getRouteCode() {
		return this.routeCode;
	}

	public void setRouteCode(String routeCode) {
		this.routeCode = routeCode;
	}

	public String getRouteShortDesc() {
		return this.routeShortDesc;
	}

	public void setRouteShortDesc(String routeShortDesc) {
		this.routeShortDesc = routeShortDesc;
	}

	public String getRouteLongDesc() {
		return this.routeLongDesc;
	}

	public void setRouteLongDesc(String routeLongDesc) {
		this.routeLongDesc = routeLongDesc;
	}

	public Set getMatRouteAssgnTbls() {
		return this.matRouteAssgnTbls;
	}

	public void setMatRouteAssgnTbls(Set matRouteAssgnTbls) {
		this.matRouteAssgnTbls = matRouteAssgnTbls;
	}

}