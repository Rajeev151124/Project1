package com.cgsl.neura.bean;
import java.util.Date;

import org.apache.struts.action.ActionForm;

public class PatientSatisfactionTbl extends ActionForm implements java.io.Serializable {

	private Long satisfactionId;
	private Boolean frStaffCourtesy;
	private Boolean frStaffPromptness;
	private Boolean admStaffEfficiency;
	private Boolean admStaffCourtesy;
	private Boolean admStaffProfessionalism;
	private Boolean admResponseTime;
	private Boolean dischargeProcedure;
	private Boolean billingProcess;
	private Boolean clRoom;
	private Boolean clToilets;
	private Boolean clBed;
	private Boolean clLinens;
	private Boolean clClothes;
	private Boolean clPublicAreas;
	private Boolean clOtherAreas;
	private Boolean nurResponsiveness;
	private Boolean nurCourteousness;
	private Boolean nurEfficiency;
	private Boolean foodQuality;
	private Boolean foodQuantity;
	private Boolean foodPresentation;
	private Boolean foodTimelyServices;
	private Boolean foodVariety;
	private Boolean foodAttanetionPaid;
	private Boolean labDiagServices;
	private Boolean radDiagServices;
	private Boolean pharServices;
	private Boolean houskeepingCourteousness;
	private Boolean sercurityCourteousness;
	private Boolean liftServices;
	private Boolean promptness;
	private Boolean docJunProfessionalism;
	private Boolean docJunResponsiveness;
	private Boolean docJunInetraction;
	private Boolean docSenConsulPromptness;
	private Boolean docSenConsulProfessionalism;
	private Boolean docSenConsulCourteousness;
	private Boolean totalExperience;
	private Date generatedDate;

	public PatientSatisfactionTbl() {
	}

	public PatientSatisfactionTbl(Boolean frStaffCourtesy,
			Boolean frStaffPromptness, Boolean admStaffEfficiency,
			Boolean admStaffCourtesy, Boolean admStaffProfessionalism,
			Boolean admResponseTime, Boolean dischargeProcedure,
			Boolean billingProcess, Boolean clRoom, Boolean clToilets,
			Boolean clBed, Boolean clLinens, Boolean clClothes,
			Boolean clPublicAreas, Boolean clOtherAreas,
			Boolean nurResponsiveness, Boolean nurCourteousness,
			Boolean nurEfficiency, Boolean foodQuality, Boolean foodQuantity,
			Boolean foodPresentation, Boolean foodTimelyServices,
			Boolean foodVariety, Boolean foodAttanetionPaid,
			Boolean labDiagServices, Boolean radDiagServices,
			Boolean pharServices, Boolean houskeepingCourteousness,
			Boolean sercurityCourteousness, Boolean liftServices,
			Boolean promptness, Boolean docJunProfessionalism,
			Boolean docJunResponsiveness, Boolean docJunInetraction,
			Boolean docSenConsulPromptness,
			Boolean docSenConsulProfessionalism,
			Boolean docSenConsulCourteousness, Boolean totalExperience,
			Date generatedDate) {
		this.frStaffCourtesy = frStaffCourtesy;
		this.frStaffPromptness = frStaffPromptness;
		this.admStaffEfficiency = admStaffEfficiency;
		this.admStaffCourtesy = admStaffCourtesy;
		this.admStaffProfessionalism = admStaffProfessionalism;
		this.admResponseTime = admResponseTime;
		this.dischargeProcedure = dischargeProcedure;
		this.billingProcess = billingProcess;
		this.clRoom = clRoom;
		this.clToilets = clToilets;
		this.clBed = clBed;
		this.clLinens = clLinens;
		this.clClothes = clClothes;
		this.clPublicAreas = clPublicAreas;
		this.clOtherAreas = clOtherAreas;
		this.nurResponsiveness = nurResponsiveness;
		this.nurCourteousness = nurCourteousness;
		this.nurEfficiency = nurEfficiency;
		this.foodQuality = foodQuality;
		this.foodQuantity = foodQuantity;
		this.foodPresentation = foodPresentation;
		this.foodTimelyServices = foodTimelyServices;
		this.foodVariety = foodVariety;
		this.foodAttanetionPaid = foodAttanetionPaid;
		this.labDiagServices = labDiagServices;
		this.radDiagServices = radDiagServices;
		this.pharServices = pharServices;
		this.houskeepingCourteousness = houskeepingCourteousness;
		this.sercurityCourteousness = sercurityCourteousness;
		this.liftServices = liftServices;
		this.promptness = promptness;
		this.docJunProfessionalism = docJunProfessionalism;
		this.docJunResponsiveness = docJunResponsiveness;
		this.docJunInetraction = docJunInetraction;
		this.docSenConsulPromptness = docSenConsulPromptness;
		this.docSenConsulProfessionalism = docSenConsulProfessionalism;
		this.docSenConsulCourteousness = docSenConsulCourteousness;
		this.totalExperience = totalExperience;
		this.generatedDate = generatedDate;
	}

	public Long getSatisfactionId() {
		return this.satisfactionId;
	}

	public void setSatisfactionId(Long satisfactionId) {
		this.satisfactionId = satisfactionId;
	}

	public Boolean getFrStaffCourtesy() {
		return this.frStaffCourtesy;
	}

	public void setFrStaffCourtesy(Boolean frStaffCourtesy) {
		this.frStaffCourtesy = frStaffCourtesy;
	}

	public Boolean getFrStaffPromptness() {
		return this.frStaffPromptness;
	}

	public void setFrStaffPromptness(Boolean frStaffPromptness) {
		this.frStaffPromptness = frStaffPromptness;
	}

	public Boolean getAdmStaffEfficiency() {
		return this.admStaffEfficiency;
	}

	public void setAdmStaffEfficiency(Boolean admStaffEfficiency) {
		this.admStaffEfficiency = admStaffEfficiency;
	}

	public Boolean getAdmStaffCourtesy() {
		return this.admStaffCourtesy;
	}

	public void setAdmStaffCourtesy(Boolean admStaffCourtesy) {
		this.admStaffCourtesy = admStaffCourtesy;
	}

	public Boolean getAdmStaffProfessionalism() {
		return this.admStaffProfessionalism;
	}

	public void setAdmStaffProfessionalism(Boolean admStaffProfessionalism) {
		this.admStaffProfessionalism = admStaffProfessionalism;
	}

	public Boolean getAdmResponseTime() {
		return this.admResponseTime;
	}

	public void setAdmResponseTime(Boolean admResponseTime) {
		this.admResponseTime = admResponseTime;
	}

	public Boolean getDischargeProcedure() {
		return this.dischargeProcedure;
	}

	public void setDischargeProcedure(Boolean dischargeProcedure) {
		this.dischargeProcedure = dischargeProcedure;
	}

	public Boolean getBillingProcess() {
		return this.billingProcess;
	}

	public void setBillingProcess(Boolean billingProcess) {
		this.billingProcess = billingProcess;
	}

	public Boolean getClRoom() {
		return this.clRoom;
	}

	public void setClRoom(Boolean clRoom) {
		this.clRoom = clRoom;
	}

	public Boolean getClToilets() {
		return this.clToilets;
	}

	public void setClToilets(Boolean clToilets) {
		this.clToilets = clToilets;
	}

	public Boolean getClBed() {
		return this.clBed;
	}

	public void setClBed(Boolean clBed) {
		this.clBed = clBed;
	}

	public Boolean getClLinens() {
		return this.clLinens;
	}

	public void setClLinens(Boolean clLinens) {
		this.clLinens = clLinens;
	}

	public Boolean getClClothes() {
		return this.clClothes;
	}

	public void setClClothes(Boolean clClothes) {
		this.clClothes = clClothes;
	}

	public Boolean getClPublicAreas() {
		return this.clPublicAreas;
	}

	public void setClPublicAreas(Boolean clPublicAreas) {
		this.clPublicAreas = clPublicAreas;
	}

	public Boolean getClOtherAreas() {
		return this.clOtherAreas;
	}

	public void setClOtherAreas(Boolean clOtherAreas) {
		this.clOtherAreas = clOtherAreas;
	}

	public Boolean getNurResponsiveness() {
		return this.nurResponsiveness;
	}

	public void setNurResponsiveness(Boolean nurResponsiveness) {
		this.nurResponsiveness = nurResponsiveness;
	}

	public Boolean getNurCourteousness() {
		return this.nurCourteousness;
	}

	public void setNurCourteousness(Boolean nurCourteousness) {
		this.nurCourteousness = nurCourteousness;
	}

	public Boolean getNurEfficiency() {
		return this.nurEfficiency;
	}

	public void setNurEfficiency(Boolean nurEfficiency) {
		this.nurEfficiency = nurEfficiency;
	}

	public Boolean getFoodQuality() {
		return this.foodQuality;
	}

	public void setFoodQuality(Boolean foodQuality) {
		this.foodQuality = foodQuality;
	}

	public Boolean getFoodQuantity() {
		return this.foodQuantity;
	}

	public void setFoodQuantity(Boolean foodQuantity) {
		this.foodQuantity = foodQuantity;
	}

	public Boolean getFoodPresentation() {
		return this.foodPresentation;
	}

	public void setFoodPresentation(Boolean foodPresentation) {
		this.foodPresentation = foodPresentation;
	}

	public Boolean getFoodTimelyServices() {
		return this.foodTimelyServices;
	}

	public void setFoodTimelyServices(Boolean foodTimelyServices) {
		this.foodTimelyServices = foodTimelyServices;
	}

	public Boolean getFoodVariety() {
		return this.foodVariety;
	}

	public void setFoodVariety(Boolean foodVariety) {
		this.foodVariety = foodVariety;
	}

	public Boolean getFoodAttanetionPaid() {
		return this.foodAttanetionPaid;
	}

	public void setFoodAttanetionPaid(Boolean foodAttanetionPaid) {
		this.foodAttanetionPaid = foodAttanetionPaid;
	}

	public Boolean getLabDiagServices() {
		return this.labDiagServices;
	}

	public void setLabDiagServices(Boolean labDiagServices) {
		this.labDiagServices = labDiagServices;
	}

	public Boolean getRadDiagServices() {
		return this.radDiagServices;
	}

	public void setRadDiagServices(Boolean radDiagServices) {
		this.radDiagServices = radDiagServices;
	}

	public Boolean getPharServices() {
		return this.pharServices;
	}

	public void setPharServices(Boolean pharServices) {
		this.pharServices = pharServices;
	}

	public Boolean getHouskeepingCourteousness() {
		return this.houskeepingCourteousness;
	}

	public void setHouskeepingCourteousness(Boolean houskeepingCourteousness) {
		this.houskeepingCourteousness = houskeepingCourteousness;
	}

	public Boolean getSercurityCourteousness() {
		return this.sercurityCourteousness;
	}

	public void setSercurityCourteousness(Boolean sercurityCourteousness) {
		this.sercurityCourteousness = sercurityCourteousness;
	}

	public Boolean getLiftServices() {
		return this.liftServices;
	}

	public void setLiftServices(Boolean liftServices) {
		this.liftServices = liftServices;
	}

	public Boolean getPromptness() {
		return this.promptness;
	}

	public void setPromptness(Boolean promptness) {
		this.promptness = promptness;
	}

	public Boolean getDocJunProfessionalism() {
		return this.docJunProfessionalism;
	}

	public void setDocJunProfessionalism(Boolean docJunProfessionalism) {
		this.docJunProfessionalism = docJunProfessionalism;
	}

	public Boolean getDocJunResponsiveness() {
		return this.docJunResponsiveness;
	}

	public void setDocJunResponsiveness(Boolean docJunResponsiveness) {
		this.docJunResponsiveness = docJunResponsiveness;
	}

	public Boolean getDocJunInetraction() {
		return this.docJunInetraction;
	}

	public void setDocJunInetraction(Boolean docJunInetraction) {
		this.docJunInetraction = docJunInetraction;
	}

	public Boolean getDocSenConsulPromptness() {
		return this.docSenConsulPromptness;
	}

	public void setDocSenConsulPromptness(Boolean docSenConsulPromptness) {
		this.docSenConsulPromptness = docSenConsulPromptness;
	}

	public Boolean getDocSenConsulProfessionalism() {
		return this.docSenConsulProfessionalism;
	}

	public void setDocSenConsulProfessionalism(
			Boolean docSenConsulProfessionalism) {
		this.docSenConsulProfessionalism = docSenConsulProfessionalism;
	}

	public Boolean getDocSenConsulCourteousness() {
		return this.docSenConsulCourteousness;
	}

	public void setDocSenConsulCourteousness(Boolean docSenConsulCourteousness) {
		this.docSenConsulCourteousness = docSenConsulCourteousness;
	}

	public Boolean getTotalExperience() {
		return this.totalExperience;
	}

	public void setTotalExperience(Boolean totalExperience) {
		this.totalExperience = totalExperience;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

}
