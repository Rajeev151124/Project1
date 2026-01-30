package com.cgsl.neura.hrBean;

import java.sql.Timestamp;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

/**
 * MasterShiftTimingTbl entity. @author MyEclipse Persistence Tools
 */

public class MasterShiftTimingTbl implements java.io.Serializable {

	// Fields

	private Integer empShiftId;
	private String shiftCode;
	private String shiftName;
	private String shiftTiming;
	private String fromTime;
	private String toTime;
	private String breakFrom;
	private String breakTo;
	private Set empShiftDetailsTimingsTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterShiftTimingTbl() {
	}

	/** minimal constructor */
	public MasterShiftTimingTbl(Integer empShiftId) {
		this.empShiftId = empShiftId;
	}

	/** full constructor */
	public MasterShiftTimingTbl(Integer empShiftId, String shiftCode,
			String shiftName, String shiftTiming, String fromTime,
			String toTime, String breakFrom, String breakTo,
			Set empShiftDetailsTimingsTbls) {
		this.empShiftId = empShiftId;
		this.shiftCode = shiftCode;
		this.shiftName = shiftName;
		this.shiftTiming = shiftTiming;
		this.fromTime = fromTime;
		this.toTime = toTime;
		this.breakFrom = breakFrom;
		this.breakTo = breakTo;
		this.empShiftDetailsTimingsTbls = empShiftDetailsTimingsTbls;
	}

	// Property accessors
	public Integer getEmpShiftId() {
		return empShiftId;
	}

	public void setEmpShiftId(Integer empShiftId) {
		this.empShiftId = empShiftId;
	}

	public String getShiftCode() {
		return shiftCode;
	}

	public void setShiftCode(String shiftCode) {
		this.shiftCode = shiftCode;
	}

	public String getShiftName() {
		return shiftName;
	}

	public void setShiftName(String shiftName) {
		this.shiftName = shiftName;
	}

	public String getShiftTiming() {
		return shiftTiming;
	}

	public void setShiftTiming(String shiftTiming) {
		this.shiftTiming = shiftTiming;
	}

	public String getFromTime() {
		return fromTime;
	}

	public void setFromTime(String fromTime) {
		this.fromTime = fromTime;
	}

	public String getToTime() {
		return toTime;
	}

	public void setToTime(String toTime) {
		this.toTime = toTime;
	}

	public String getBreakFrom() {
		return breakFrom;
	}

	public void setBreakFrom(String breakFrom) {
		this.breakFrom = breakFrom;
	}

	public String getBreakTo() {
		return breakTo;
	}

	public void setBreakTo(String breakTo) {
		this.breakTo = breakTo;
	}

	public Set getEmpShiftDetailsTimingsTbls() {
		return empShiftDetailsTimingsTbls;
	}

	public void setEmpShiftDetailsTimingsTbls(Set empShiftDetailsTimingsTbls) {
		this.empShiftDetailsTimingsTbls = empShiftDetailsTimingsTbls;
	}

	

}