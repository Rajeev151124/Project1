package com.cgsl.neura.bean;

import java.util.Date;

/**
 * PostOpChecklistTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class PostOpChecklistTbl implements java.io.Serializable {

	// Fields

	private Integer postOpChecklistId;
	private OtWorklistTbl otWorklistTbl;
	private String temp;
	private String tempDesc;
	private String pulse;
	private String pulseDesc;
	private String respRate;
	private String respRateDesc;
	private String bp;
	private String bpDesc;
	private String preOpAntibioticsGiven;
	private String preOpAntibioticsGivenDesc;
	private String typeOfAnesthesia;
	private String typeOfAnesthesiaDesc;
	private String conciousness;
	private String conciousnessDesc;
	private String o2Suppliment;
	private String o2SupplimentDesc;
	private String etTube;
	private String etTubeDesc;
	private String airway;
	private String airwayDesc;
	private String ivFluid;
	private String ivFluidDesc;
	private String painScore;
	private String painScoreDesc;
	private String drainsOrTubes;
	private String drainsOrTubesDesc;
	private String foleysCatheter;
	private String foleysCatheterDesc;
	private String skinIntact;
	private String skinIntactDesc;
	private String postOpAnalgesics;
	private String postOpAnalgesicsDesc;
	private String epiduralCatheter;
	private String epiduralCatheterDesc;
	private String generatedBy;
	private Date generatedDate;
	private String signOff;

	// Constructors

	/** default constructor */
	public PostOpChecklistTbl() {
	}

	/** minimal constructor */
	public PostOpChecklistTbl(Integer postOpChecklistId) {
		this.postOpChecklistId = postOpChecklistId;
	}

	/** full constructor */
	public PostOpChecklistTbl(Integer postOpChecklistId,
			OtWorklistTbl otWorklistTbl, String temp, String tempDesc,
			String pulse, String pulseDesc, String respRate,
			String respRateDesc, String bp, String bpDesc,
			String preOpAntibioticsGiven, String preOpAntibioticsGivenDesc,
			String typeOfAnesthesia, String typeOfAnesthesiaDesc,
			String conciousness, String conciousnessDesc, String o2Suppliment,
			String o2SupplimentDesc, String etTube, String etTubeDesc,
			String airway, String airwayDesc, String ivFluid,
			String ivFluidDesc, String painScore, String painScoreDesc,
			String drainsOrTubes, String drainsOrTubesDesc,
			String foleysCatheter, String foleysCatheterDesc,
			String skinIntact, String skinIntactDesc, String postOpAnalgesics,
			String postOpAnalgesicsDesc, String epiduralCatheter,
			String epiduralCatheterDesc, String generatedBy, Date generatedDate) {
		this.postOpChecklistId = postOpChecklistId;
		this.otWorklistTbl = otWorklistTbl;
		this.temp = temp;
		this.tempDesc = tempDesc;
		this.pulse = pulse;
		this.pulseDesc = pulseDesc;
		this.respRate = respRate;
		this.respRateDesc = respRateDesc;
		this.bp = bp;
		this.bpDesc = bpDesc;
		this.preOpAntibioticsGiven = preOpAntibioticsGiven;
		this.preOpAntibioticsGivenDesc = preOpAntibioticsGivenDesc;
		this.typeOfAnesthesia = typeOfAnesthesia;
		this.typeOfAnesthesiaDesc = typeOfAnesthesiaDesc;
		this.conciousness = conciousness;
		this.conciousnessDesc = conciousnessDesc;
		this.o2Suppliment = o2Suppliment;
		this.o2SupplimentDesc = o2SupplimentDesc;
		this.etTube = etTube;
		this.etTubeDesc = etTubeDesc;
		this.airway = airway;
		this.airwayDesc = airwayDesc;
		this.ivFluid = ivFluid;
		this.ivFluidDesc = ivFluidDesc;
		this.painScore = painScore;
		this.painScoreDesc = painScoreDesc;
		this.drainsOrTubes = drainsOrTubes;
		this.drainsOrTubesDesc = drainsOrTubesDesc;
		this.foleysCatheter = foleysCatheter;
		this.foleysCatheterDesc = foleysCatheterDesc;
		this.skinIntact = skinIntact;
		this.skinIntactDesc = skinIntactDesc;
		this.postOpAnalgesics = postOpAnalgesics;
		this.postOpAnalgesicsDesc = postOpAnalgesicsDesc;
		this.epiduralCatheter = epiduralCatheter;
		this.epiduralCatheterDesc = epiduralCatheterDesc;
		this.generatedBy = generatedBy;
		this.generatedDate = generatedDate;
	}

	// Property accessors

	public Integer getPostOpChecklistId() {
		return this.postOpChecklistId;
	}

	public void setPostOpChecklistId(Integer postOpChecklistId) {
		this.postOpChecklistId = postOpChecklistId;
	}

	public OtWorklistTbl getOtWorklistTbl() {
		return this.otWorklistTbl;
	}

	public void setOtWorklistTbl(OtWorklistTbl otWorklistTbl) {
		this.otWorklistTbl = otWorklistTbl;
	}

	public String getTemp() {
		return this.temp;
	}

	public void setTemp(String temp) {
		this.temp = temp;
	}

	public String getTempDesc() {
		return this.tempDesc;
	}

	public void setTempDesc(String tempDesc) {
		this.tempDesc = tempDesc;
	}

	public String getPulse() {
		return this.pulse;
	}

	public void setPulse(String pulse) {
		this.pulse = pulse;
	}

	public String getPulseDesc() {
		return this.pulseDesc;
	}

	public void setPulseDesc(String pulseDesc) {
		this.pulseDesc = pulseDesc;
	}

	public String getRespRate() {
		return this.respRate;
	}

	public void setRespRate(String respRate) {
		this.respRate = respRate;
	}

	public String getRespRateDesc() {
		return this.respRateDesc;
	}

	public void setRespRateDesc(String respRateDesc) {
		this.respRateDesc = respRateDesc;
	}

	public String getBp() {
		return this.bp;
	}

	public void setBp(String bp) {
		this.bp = bp;
	}

	public String getBpDesc() {
		return this.bpDesc;
	}

	public void setBpDesc(String bpDesc) {
		this.bpDesc = bpDesc;
	}

	public String getPreOpAntibioticsGiven() {
		return this.preOpAntibioticsGiven;
	}

	public void setPreOpAntibioticsGiven(String preOpAntibioticsGiven) {
		this.preOpAntibioticsGiven = preOpAntibioticsGiven;
	}

	public String getPreOpAntibioticsGivenDesc() {
		return this.preOpAntibioticsGivenDesc;
	}

	public void setPreOpAntibioticsGivenDesc(String preOpAntibioticsGivenDesc) {
		this.preOpAntibioticsGivenDesc = preOpAntibioticsGivenDesc;
	}

	public String getTypeOfAnesthesia() {
		return this.typeOfAnesthesia;
	}

	public void setTypeOfAnesthesia(String typeOfAnesthesia) {
		this.typeOfAnesthesia = typeOfAnesthesia;
	}

	public String getTypeOfAnesthesiaDesc() {
		return this.typeOfAnesthesiaDesc;
	}

	public void setTypeOfAnesthesiaDesc(String typeOfAnesthesiaDesc) {
		this.typeOfAnesthesiaDesc = typeOfAnesthesiaDesc;
	}

	public String getConciousness() {
		return this.conciousness;
	}

	public void setConciousness(String conciousness) {
		this.conciousness = conciousness;
	}

	public String getConciousnessDesc() {
		return this.conciousnessDesc;
	}

	public void setConciousnessDesc(String conciousnessDesc) {
		this.conciousnessDesc = conciousnessDesc;
	}

	public String getO2Suppliment() {
		return this.o2Suppliment;
	}

	public void setO2Suppliment(String o2Suppliment) {
		this.o2Suppliment = o2Suppliment;
	}

	public String getO2SupplimentDesc() {
		return this.o2SupplimentDesc;
	}

	public void setO2SupplimentDesc(String o2SupplimentDesc) {
		this.o2SupplimentDesc = o2SupplimentDesc;
	}

	public String getEtTube() {
		return this.etTube;
	}

	public void setEtTube(String etTube) {
		this.etTube = etTube;
	}

	public String getEtTubeDesc() {
		return this.etTubeDesc;
	}

	public void setEtTubeDesc(String etTubeDesc) {
		this.etTubeDesc = etTubeDesc;
	}

	public String getAirway() {
		return this.airway;
	}

	public void setAirway(String airway) {
		this.airway = airway;
	}

	public String getAirwayDesc() {
		return this.airwayDesc;
	}

	public void setAirwayDesc(String airwayDesc) {
		this.airwayDesc = airwayDesc;
	}

	public String getIvFluid() {
		return this.ivFluid;
	}

	public void setIvFluid(String ivFluid) {
		this.ivFluid = ivFluid;
	}

	public String getIvFluidDesc() {
		return this.ivFluidDesc;
	}

	public void setIvFluidDesc(String ivFluidDesc) {
		this.ivFluidDesc = ivFluidDesc;
	}

	public String getPainScore() {
		return this.painScore;
	}

	public void setPainScore(String painScore) {
		this.painScore = painScore;
	}

	public String getPainScoreDesc() {
		return this.painScoreDesc;
	}

	public void setPainScoreDesc(String painScoreDesc) {
		this.painScoreDesc = painScoreDesc;
	}

	public String getDrainsOrTubes() {
		return this.drainsOrTubes;
	}

	public void setDrainsOrTubes(String drainsOrTubes) {
		this.drainsOrTubes = drainsOrTubes;
	}

	public String getDrainsOrTubesDesc() {
		return this.drainsOrTubesDesc;
	}

	public void setDrainsOrTubesDesc(String drainsOrTubesDesc) {
		this.drainsOrTubesDesc = drainsOrTubesDesc;
	}

	public String getFoleysCatheter() {
		return this.foleysCatheter;
	}

	public void setFoleysCatheter(String foleysCatheter) {
		this.foleysCatheter = foleysCatheter;
	}

	public String getFoleysCatheterDesc() {
		return this.foleysCatheterDesc;
	}

	public void setFoleysCatheterDesc(String foleysCatheterDesc) {
		this.foleysCatheterDesc = foleysCatheterDesc;
	}

	public String getSkinIntact() {
		return this.skinIntact;
	}

	public void setSkinIntact(String skinIntact) {
		this.skinIntact = skinIntact;
	}

	public String getSkinIntactDesc() {
		return this.skinIntactDesc;
	}

	public void setSkinIntactDesc(String skinIntactDesc) {
		this.skinIntactDesc = skinIntactDesc;
	}

	public String getPostOpAnalgesics() {
		return this.postOpAnalgesics;
	}

	public void setPostOpAnalgesics(String postOpAnalgesics) {
		this.postOpAnalgesics = postOpAnalgesics;
	}

	public String getPostOpAnalgesicsDesc() {
		return this.postOpAnalgesicsDesc;
	}

	public void setPostOpAnalgesicsDesc(String postOpAnalgesicsDesc) {
		this.postOpAnalgesicsDesc = postOpAnalgesicsDesc;
	}

	public String getEpiduralCatheter() {
		return this.epiduralCatheter;
	}

	public void setEpiduralCatheter(String epiduralCatheter) {
		this.epiduralCatheter = epiduralCatheter;
	}

	public String getEpiduralCatheterDesc() {
		return this.epiduralCatheterDesc;
	}

	public void setEpiduralCatheterDesc(String epiduralCatheterDesc) {
		this.epiduralCatheterDesc = epiduralCatheterDesc;
	}

	public String getGeneratedBy() {
		return this.generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public String getSignOff() {
		return signOff;
	}

	public void setSignOff(String signOff) {
		this.signOff = signOff;
	}

}