package com.cgsl.neura.bean;

/**
 * PatientIoTimingTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class PatientIoTimingTbl implements java.io.Serializable {

	// Fields

	private Integer id;
	private PatientIoDetailsTbl patientIoDetailsTbl;
	private String ioTakenTime;
	private String infusion;
	private Integer influsionVolume;
	private String enteralFeeds;
	private Integer feedVolume;
	private String oralIntake;
	private Integer oralIntakeVolume;
	private String bloodProducts;
	private Integer bloodProductsVolume;
	private String othersIntakes;
	private Integer othersIntakesVolume;
	private String inputRemarks;
	private String urineOutput;
	private Integer urineOutputVolume;
	private String vomits;
	private Integer vomitsVolume;
	private String looseStools;
	private Integer looseStoolsVolume;
	private String drains;
	private Integer drainsVolume;
	private String aspirate;
	private Integer rtAspirateVolume;
	private String othersOutputs;
	private Integer othersOutputsVolume;
	private String outputRemarks;

	// Constructors
	// EXTRA fields 
	private String fromTime="";
	private String count1="";
	
	public String getFromTime() {
		return fromTime;
	}

	public void setFromTime(String fromTime) {
		this.fromTime = fromTime;
	}

	public String getCount1() {
		return count1;
	}

	public void setCount1(String count1) {
		this.count1 = count1;
	}

	/** default constructor */
	public PatientIoTimingTbl() {
	}

	/** full constructor */
	public PatientIoTimingTbl(PatientIoDetailsTbl patientIoDetailsTbl,
			String ioTakenTime, String othersIntakes, String urineOutput,
			String vomits, String looseStools, String othersOutputs,
			Integer influsionVolume, Integer feedVolume,
			Integer oralIntakeVolume,
			Integer bloodProductsVolume, Integer othersIntakesVolume,
			Integer drainsVolume, Integer urineOutputVolume,
			Integer rtAspirateVolume, Integer vomitsVolume,
			Integer looseStoolsVolume, Integer othersOutputsVolume) {
		this.patientIoDetailsTbl = patientIoDetailsTbl;
		this.ioTakenTime = ioTakenTime;
		this.othersIntakes = othersIntakes;
		this.urineOutput = urineOutput;
		this.vomits = vomits;
		this.looseStools = looseStools;
		this.othersOutputs = othersOutputs;
		this.influsionVolume = influsionVolume;
		this.feedVolume = feedVolume;
		this.oralIntakeVolume = oralIntakeVolume;
		this.bloodProductsVolume = bloodProductsVolume;
		this.othersIntakesVolume = othersIntakesVolume;
		this.drainsVolume = drainsVolume;
		this.urineOutputVolume = urineOutputVolume;
		this.rtAspirateVolume = rtAspirateVolume;
		this.vomitsVolume = vomitsVolume;
		this.looseStoolsVolume = looseStoolsVolume;
		this.othersOutputsVolume = othersOutputsVolume;
	}

	// Property accessors

	public Integer getId() {
		return this.id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public PatientIoDetailsTbl getPatientIoDetailsTbl() {
		return this.patientIoDetailsTbl;
	}

	public void setPatientIoDetailsTbl(PatientIoDetailsTbl patientIoDetailsTbl) {
		this.patientIoDetailsTbl = patientIoDetailsTbl;
	}

	public String getIoTakenTime() {
		return ioTakenTime;
	}

	public void setIoTakenTime(String ioTakenTime) {
		this.ioTakenTime = ioTakenTime;
	}

	public String getInfusion() {
		return infusion;
	}

	public void setInfusion(String infusion) {
		this.infusion = infusion;
	}

	public Integer getInflusionVolume() {
		return influsionVolume;
	}

	public void setInflusionVolume(Integer influsionVolume) {
		this.influsionVolume = influsionVolume;
	}

	public String getEnteralFeeds() {
		return enteralFeeds;
	}

	public void setEnteralFeeds(String enteralFeeds) {
		this.enteralFeeds = enteralFeeds;
	}

	public Integer getFeedVolume() {
		return feedVolume;
	}

	public void setFeedVolume(Integer feedVolume) {
		this.feedVolume = feedVolume;
	}

	public String getOralIntake() {
		return oralIntake;
	}

	public void setOralIntake(String oralIntake) {
		this.oralIntake = oralIntake;
	}

	public Integer getOralIntakeVolume() {
		return oralIntakeVolume;
	}

	public void setOralIntakeVolume(Integer oralIntakeVolume) {
		this.oralIntakeVolume = oralIntakeVolume;
	}

	public String getBloodProducts() {
		return bloodProducts;
	}

	public void setBloodProducts(String bloodProducts) {
		this.bloodProducts = bloodProducts;
	}

	public Integer getBloodProductsVolume() {
		return bloodProductsVolume;
	}

	public void setBloodProductsVolume(Integer bloodProductsVolume) {
		this.bloodProductsVolume = bloodProductsVolume;
	}

	public String getOthersIntakes() {
		return othersIntakes;
	}

	public void setOthersIntakes(String othersIntakes) {
		this.othersIntakes = othersIntakes;
	}

	public Integer getOthersIntakesVolume() {
		return othersIntakesVolume;
	}

	public void setOthersIntakesVolume(Integer othersIntakesVolume) {
		this.othersIntakesVolume = othersIntakesVolume;
	}

	public String getInputRemarks() {
		return inputRemarks;
	}

	public void setInputRemarks(String inputRemarks) {
		this.inputRemarks = inputRemarks;
	}

	public String getUrineOutput() {
		return urineOutput;
	}

	public void setUrineOutput(String urineOutput) {
		this.urineOutput = urineOutput;
	}

	public Integer getUrineOutputVolume() {
		return urineOutputVolume;
	}

	public void setUrineOutputVolume(Integer urineOutputVolume) {
		this.urineOutputVolume = urineOutputVolume;
	}

	public String getVomits() {
		return vomits;
	}

	public void setVomits(String vomits) {
		this.vomits = vomits;
	}

	public Integer getVomitsVolume() {
		return vomitsVolume;
	}

	public void setVomitsVolume(Integer vomitsVolume) {
		this.vomitsVolume = vomitsVolume;
	}

	public String getLooseStools() {
		return looseStools;
	}

	public void setLooseStools(String looseStools) {
		this.looseStools = looseStools;
	}

	public Integer getLooseStoolsVolume() {
		return looseStoolsVolume;
	}

	public void setLooseStoolsVolume(Integer looseStoolsVolume) {
		this.looseStoolsVolume = looseStoolsVolume;
	}

	public String getDrains() {
		return drains;
	}

	public void setDrains(String drains) {
		this.drains = drains;
	}

	public Integer getDrainsVolume() {
		return drainsVolume;
	}

	public void setDrainsVolume(Integer drainsVolume) {
		this.drainsVolume = drainsVolume;
	}

	public String getAspirate() {
		return aspirate;
	}

	public void setAspirate(String aspirate) {
		this.aspirate = aspirate;
	}

	public Integer getRtAspirateVolume() {
		return rtAspirateVolume;
	}

	public void setRtAspirateVolume(Integer rtAspirateVolume) {
		this.rtAspirateVolume = rtAspirateVolume;
	}

	public String getOthersOutputs() {
		return othersOutputs;
	}

	public void setOthersOutputs(String othersOutputs) {
		this.othersOutputs = othersOutputs;
	}

	public Integer getOthersOutputsVolume() {
		return othersOutputsVolume;
	}

	public void setOthersOutputsVolume(Integer othersOutputsVolume) {
		this.othersOutputsVolume = othersOutputsVolume;
	}

	public String getOutputRemarks() {
		return outputRemarks;
	}

	public void setOutputRemarks(String outputRemarks) {
		this.outputRemarks = outputRemarks;
	}
}