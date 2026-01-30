package com.cgsl.neura.bean;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.Date;

/**
 * MultiSurAnestOtShedulingTbl entity. @author MyEclipse Persistence Tools
 */

public class MultiSurAnestOtShedulingTbl implements java.io.Serializable {

	// Fields

	private Integer multiOtSchedulingId;
	private Integer serviceRenderedId;
	private OtShedulingTbl otShedulingTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;

	private EmpDetailsTbl empDetailsTblBySurgeonId;
	private EmpDetailsTbl empDetailsTblByAnesthetisticId;
	private Date generatedDate;
	private Date generatedTime;
	private Short isService;
	private String status;
	
	private EmpDetailsTbl empDetailsTblByAdditionalSurgeonId1;
	private EmpDetailsTbl empDetailsTblByAdditionalAnesthetisticId1;
	private EmpDetailsTbl empDetailsTblByAdditionalSurgeonId2;
	private EmpDetailsTbl empDetailsTblByAdditionalAnesthetisticId2;
	private EmpDetailsTbl empDetailsTblByAdditionalSurgeonId3;
	private EmpDetailsTbl empDetailsTblByAdditionalAnesthetisticId3;
	private EmpDetailsTbl empDetailsTblByAdditionalSurgeonId4;
	private EmpDetailsTbl empDetailsTblByAdditionalAnesthetisticId4;
	private EmpDetailsTbl empDetailsTblByAdditionalSurgeonId5;
	private EmpDetailsTbl empDetailsTblByAdditionalAnesthetisticId5;
	private MsMatServiceHeaderSpTbl	msMatServiceHeaderSpTbl;
	private String empDesc;
	//Extra param for Modify purpose
	private EpisodePayerPlanTbl episodePayerPlanTbl;
	
	public EpisodePayerPlanTbl getEpisodePayerPlanTbl() {
		return episodePayerPlanTbl;
	}
	public void setEpisodePayerPlanTbl(EpisodePayerPlanTbl episodePayerPlanTbl) {
		this.episodePayerPlanTbl = episodePayerPlanTbl;
	}
	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTbl() {
		return msMatServiceHeaderSpTbl;
	}
	public void setMsMatServiceHeaderSpTbl(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
	}
	public String getEmpDesc() {
		return empDesc;
	}
	public void setEmpDesc(String empDesc) {
		this.empDesc = empDesc;
	}
	public Integer getServiceRenderedId() {
		return serviceRenderedId;
	}
	public void setServiceRenderedId(Integer serviceRenderedId) {
		this.serviceRenderedId = serviceRenderedId;
	}
	public EmpDetailsTbl getEmpDetailsTblBySurgeonId() {
		return empDetailsTblBySurgeonId;
	}
	public void setEmpDetailsTblBySurgeonId(EmpDetailsTbl empDetailsTblBySurgeonId) {
		this.empDetailsTblBySurgeonId = empDetailsTblBySurgeonId;
	}

	public EmpDetailsTbl getEmpDetailsTblByAnesthetisticId() {
		return empDetailsTblByAnesthetisticId;
	}

	public void setEmpDetailsTblByAnesthetisticId(
			EmpDetailsTbl empDetailsTblByAnesthetisticId) {
		this.empDetailsTblByAnesthetisticId = empDetailsTblByAnesthetisticId;
	}
	
	public EmpDetailsTbl getEmpDetailsTblByAdditionalSurgeonId1() {
		return empDetailsTblByAdditionalSurgeonId1;
	}

	public void setEmpDetailsTblByAdditionalSurgeonId1(
			EmpDetailsTbl empDetailsTblByAdditionalSurgeonId1) {
		this.empDetailsTblByAdditionalSurgeonId1 = empDetailsTblByAdditionalSurgeonId1;
	}

	public EmpDetailsTbl getEmpDetailsTblByAdditionalAnesthetisticId1() {
		return empDetailsTblByAdditionalAnesthetisticId1;
	}

	public void setEmpDetailsTblByAdditionalAnesthetisticId1(
			EmpDetailsTbl empDetailsTblByAdditionalAnesthetisticId1) {
		this.empDetailsTblByAdditionalAnesthetisticId1 = empDetailsTblByAdditionalAnesthetisticId1;
	}

	public EmpDetailsTbl getEmpDetailsTblByAdditionalSurgeonId2() {
		return empDetailsTblByAdditionalSurgeonId2;
	}

	public void setEmpDetailsTblByAdditionalSurgeonId2(
			EmpDetailsTbl empDetailsTblByAdditionalSurgeonId2) {
		this.empDetailsTblByAdditionalSurgeonId2 = empDetailsTblByAdditionalSurgeonId2;
	}

	public EmpDetailsTbl getEmpDetailsTblByAdditionalAnesthetisticId2() {
		return empDetailsTblByAdditionalAnesthetisticId2;
	}

	public void setEmpDetailsTblByAdditionalAnesthetisticId2(
			EmpDetailsTbl empDetailsTblByAdditionalAnesthetisticId2) {
		this.empDetailsTblByAdditionalAnesthetisticId2 = empDetailsTblByAdditionalAnesthetisticId2;
	}

	public EmpDetailsTbl getEmpDetailsTblByAdditionalSurgeonId3() {
		return empDetailsTblByAdditionalSurgeonId3;
	}

	public void setEmpDetailsTblByAdditionalSurgeonId3(
			EmpDetailsTbl empDetailsTblByAdditionalSurgeonId3) {
		this.empDetailsTblByAdditionalSurgeonId3 = empDetailsTblByAdditionalSurgeonId3;
	}

	public EmpDetailsTbl getEmpDetailsTblByAdditionalAnesthetisticId3() {
		return empDetailsTblByAdditionalAnesthetisticId3;
	}

	public void setEmpDetailsTblByAdditionalAnesthetisticId3(
			EmpDetailsTbl empDetailsTblByAdditionalAnesthetisticId3) {
		this.empDetailsTblByAdditionalAnesthetisticId3 = empDetailsTblByAdditionalAnesthetisticId3;
	}

	public EmpDetailsTbl getEmpDetailsTblByAdditionalSurgeonId4() {
		return empDetailsTblByAdditionalSurgeonId4;
	}

	public void setEmpDetailsTblByAdditionalSurgeonId4(
			EmpDetailsTbl empDetailsTblByAdditionalSurgeonId4) {
		this.empDetailsTblByAdditionalSurgeonId4 = empDetailsTblByAdditionalSurgeonId4;
	}

	public EmpDetailsTbl getEmpDetailsTblByAdditionalAnesthetisticId4() {
		return empDetailsTblByAdditionalAnesthetisticId4;
	}

	public void setEmpDetailsTblByAdditionalAnesthetisticId4(
			EmpDetailsTbl empDetailsTblByAdditionalAnesthetisticId4) {
		this.empDetailsTblByAdditionalAnesthetisticId4 = empDetailsTblByAdditionalAnesthetisticId4;
	}

	public EmpDetailsTbl getEmpDetailsTblByAdditionalSurgeonId5() {
		return empDetailsTblByAdditionalSurgeonId5;
	}

	public void setEmpDetailsTblByAdditionalSurgeonId5(
			EmpDetailsTbl empDetailsTblByAdditionalSurgeonId5) {
		this.empDetailsTblByAdditionalSurgeonId5 = empDetailsTblByAdditionalSurgeonId5;
	}

	public EmpDetailsTbl getEmpDetailsTblByAdditionalAnesthetisticId5() {
		return empDetailsTblByAdditionalAnesthetisticId5;
	}

	public void setEmpDetailsTblByAdditionalAnesthetisticId5(
			EmpDetailsTbl empDetailsTblByAdditionalAnesthetisticId5) {
		this.empDetailsTblByAdditionalAnesthetisticId5 = empDetailsTblByAdditionalAnesthetisticId5;
	}

	// Constructors

	/** default constructor */
	public MultiSurAnestOtShedulingTbl() {
	}

	/** full constructor */
	public MultiSurAnestOtShedulingTbl(OtShedulingTbl otShedulingTbl,
			PatientDetailsTbl patientDetailsTbl,
			EpisodeDetailsTbl episodeDetailsTbl, BigDecimal surgeonId,
			BigDecimal anesthetisticId, Date generatedDate,
			Timestamp generatedTime, String additionalSurgeon1Id,
			String additionalSurgeon2Id, String additionalSurgeon3Id,
			String additionalSurgeon4Id, String additionalSurgeon5Id,
			String additionalAnesthetistic1Id,
			String additionalAnesthetistic2Id,
			String additionalAnesthetistic3Id,
			String additionalAnesthetistic4Id,
			String additionalAnesthetistic5Id, Short isService, String status) {
		this.otShedulingTbl = otShedulingTbl;
		this.patientDetailsTbl = patientDetailsTbl;
		this.episodeDetailsTbl = episodeDetailsTbl;
		this.empDetailsTblBySurgeonId = empDetailsTblBySurgeonId;
		this.empDetailsTblByAnesthetisticId = empDetailsTblByAnesthetisticId;
		this.generatedDate = generatedDate;
		this.generatedTime = generatedTime;
		this.empDetailsTblByAdditionalSurgeonId1 = empDetailsTblByAdditionalSurgeonId1;
		this.empDetailsTblByAdditionalSurgeonId2 = empDetailsTblByAdditionalSurgeonId2;
		this.empDetailsTblByAdditionalSurgeonId3 = empDetailsTblByAdditionalSurgeonId3;
		this.empDetailsTblByAdditionalSurgeonId4 = empDetailsTblByAdditionalSurgeonId4;
		this.empDetailsTblByAdditionalSurgeonId5 = empDetailsTblByAdditionalSurgeonId5;
		this.empDetailsTblByAdditionalAnesthetisticId1 = empDetailsTblByAdditionalAnesthetisticId1;
		this.empDetailsTblByAdditionalAnesthetisticId2 = empDetailsTblByAdditionalAnesthetisticId2;
		this.empDetailsTblByAdditionalAnesthetisticId3 = empDetailsTblByAdditionalAnesthetisticId3;
		this.empDetailsTblByAdditionalAnesthetisticId4 = empDetailsTblByAdditionalAnesthetisticId4;
		this.empDetailsTblByAdditionalAnesthetisticId5 = empDetailsTblByAdditionalAnesthetisticId5;
		this.isService = isService;
		this.status = status;
	}

	// Property accessors

	public Integer getMultiOtSchedulingId() {
		return this.multiOtSchedulingId;
	}

	public void setMultiOtSchedulingId(Integer multiOtSchedulingId) {
		this.multiOtSchedulingId = multiOtSchedulingId;
	}

	public OtShedulingTbl getOtShedulingTbl() {
		return this.otShedulingTbl;
	}

	public void setOtShedulingTbl(OtShedulingTbl otShedulingTbl) {
		this.otShedulingTbl = otShedulingTbl;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return this.episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public Date getGeneratedTime() {
		return this.generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}
	public Short getIsService() {
		return this.isService;
	}

	public void setIsService(Short isService) {
		this.isService = isService;
	}

	public String getStatus() {
		return this.status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

}