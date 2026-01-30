package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;
import org.apache.struts.upload.FormFile;

/**
 * StockReconciliation entity.
 * 
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings({"serial"})
public class EssencialMedicalTbl  extends ActionForm implements java.io.Serializable {
	private Integer essMedId;
	private String generatedBy;
	private Date generatedDate;
	private Date essencialmeddate;
	private Integer locationId;
	
	
	
	public Integer getLocationId() {
		return locationId;
	}
	public void setLocationId(Integer locationId) {
		this.locationId = locationId;
	}
	public Date getEssencialmeddate() {
		return essencialmeddate;
	}
	public void setEssencialmeddate(Date essencialmeddate) {
		this.essencialmeddate = essencialmeddate;
	}
	public String getAed() {
		return aed;
	}
	public void setAed(String aed) {
		this.aed = aed;
	}
	public String getNebulizationmachine() {
		return nebulizationmachine;
	}
	public void setNebulizationmachine(String nebulizationmachine) {
		this.nebulizationmachine = nebulizationmachine;
	}
	public String getCardiacmonitor() {
		return cardiacmonitor;
	}
	public void setCardiacmonitor(String cardiacmonitor) {
		this.cardiacmonitor = cardiacmonitor;
	}
	public String getStreaminheller() {
		return streaminheller;
	}
	public void setStreaminheller(String streaminheller) {
		this.streaminheller = streaminheller;
	}
	public String getAsuctionappr() {
		return asuctionappr;
	}
	public void setAsuctionappr(String asuctionappr) {
		this.asuctionappr = asuctionappr;
	}
	public String getGlucometerkit() {
		return glucometerkit;
	}
	public void setGlucometerkit(String glucometerkit) {
		this.glucometerkit = glucometerkit;
	}
	public String getLaryngoscope() {
		return laryngoscope;
	}
	public void setLaryngoscope(String laryngoscope) {
		this.laryngoscope = laryngoscope;
	}
	public String getWeighingmachine() {
		return weighingmachine;
	}
	public void setWeighingmachine(String weighingmachine) {
		this.weighingmachine = weighingmachine;
	}
	public String getPulseoximeter() {
		return pulseoximeter;
	}
	public void setPulseoximeter(String pulseoximeter) {
		this.pulseoximeter = pulseoximeter;
	}
	public String getPortableoxygen() {
		return portableoxygen;
	}
	public void setPortableoxygen(String portableoxygen) {
		this.portableoxygen = portableoxygen;
	}
	public String getFumigator() {
		return fumigator;
	}
	public void setFumigator(String fumigator) {
		this.fumigator = fumigator;
	}
	public String getAutoclave() {
		return autoclave;
	}
	public void setAutoclave(String autoclave) {
		this.autoclave = autoclave;
	}
	public String getInfraredlamp() {
		return infraredlamp;
	}
	public void setInfraredlamp(String infraredlamp) {
		this.infraredlamp = infraredlamp;
	}
	public String getOxycyfacemask() {
		return oxycyfacemask;
	}
	public void setOxycyfacemask(String oxycyfacemask) {
		this.oxycyfacemask = oxycyfacemask;
	}
	public String getInstrumentster() {
		return instrumentster;
	}
	public void setInstrumentster(String instrumentster) {
		this.instrumentster = instrumentster;
	}
	public String getResuscitationkit() {
		return resuscitationkit;
	}
	public void setResuscitationkit(String resuscitationkit) {
		this.resuscitationkit = resuscitationkit;
	}
	public String getDressuturkit() {
		return dressuturkit;
	}
	public void setDressuturkit(String dressuturkit) {
		this.dressuturkit = dressuturkit;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getAedfalg() {
		return aedfalg;
	}
	public void setAedfalg(String aedfalg) {
		this.aedfalg = aedfalg;
	}
	public String getNebumachinefalg() {
		return nebumachinefalg;
	}
	public void setNebumachinefalg(String nebumachinefalg) {
		this.nebumachinefalg = nebumachinefalg;
	}
	public String getCardiacmonitorfalg() {
		return cardiacmonitorfalg;
	}
	public void setCardiacmonitorfalg(String cardiacmonitorfalg) {
		this.cardiacmonitorfalg = cardiacmonitorfalg;
	}
	public String getStreaminhellerfalg() {
		return streaminhellerfalg;
	}
	public void setStreaminhellerfalg(String streaminhellerfalg) {
		this.streaminhellerfalg = streaminhellerfalg;
	}
	public String getSuctionapprfalg() {
		return suctionapprfalg;
	}
	public void setSuctionapprfalg(String suctionapprfalg) {
		this.suctionapprfalg = suctionapprfalg;
	}
	public String getGlucokitfalg() {
		return glucokitfalg;
	}
	public void setGlucokitfalg(String glucokitfalg) {
		this.glucokitfalg = glucokitfalg;
	}
	public String getLaryngoscopefalg() {
		return laryngoscopefalg;
	}
	public void setLaryngoscopefalg(String laryngoscopefalg) {
		this.laryngoscopefalg = laryngoscopefalg;
	}
	public String getWeighingmachinefalg() {
		return weighingmachinefalg;
	}
	public void setWeighingmachinefalg(String weighingmachinefalg) {
		this.weighingmachinefalg = weighingmachinefalg;
	}
	public String getPulseoximeterfalg() {
		return pulseoximeterfalg;
	}
	public void setPulseoximeterfalg(String pulseoximeterfalg) {
		this.pulseoximeterfalg = pulseoximeterfalg;
	}
	public String getPortoxyfalg() {
		return portoxyfalg;
	}
	public void setPortoxyfalg(String portoxyfalg) {
		this.portoxyfalg = portoxyfalg;
	}
	public String getFumigatorfalg() {
		return fumigatorfalg;
	}
	public void setFumigatorfalg(String fumigatorfalg) {
		this.fumigatorfalg = fumigatorfalg;
	}
	public String getAutoclavefalg() {
		return autoclavefalg;
	}
	public void setAutoclavefalg(String autoclavefalg) {
		this.autoclavefalg = autoclavefalg;
	}
	public String getInfraredlampfalg() {
		return infraredlampfalg;
	}
	public void setInfraredlampfalg(String infraredlampfalg) {
		this.infraredlampfalg = infraredlampfalg;
	}
	public String getOxycyfacemaskfalg() {
		return oxycyfacemaskfalg;
	}
	public void setOxycyfacemaskfalg(String oxycyfacemaskfalg) {
		this.oxycyfacemaskfalg = oxycyfacemaskfalg;
	}
	public String getInstrumentsterfalg() {
		return instrumentsterfalg;
	}
	public void setInstrumentsterfalg(String instrumentsterfalg) {
		this.instrumentsterfalg = instrumentsterfalg;
	}
	public String getResuscitationkitfalg() {
		return resuscitationkitfalg;
	}
	public void setResuscitationkitfalg(String resuscitationkitfalg) {
		this.resuscitationkitfalg = resuscitationkitfalg;
	}
	public String getDressuturkitfalg() {
		return dressuturkitfalg;
	}
	public void setDressuturkitfalg(String dressuturkitfalg) {
		this.dressuturkitfalg = dressuturkitfalg;
	}
	public String getRemarksfalg() {
		return remarksfalg;
	}
	public void setRemarksfalg(String remarksfalg) {
		this.remarksfalg = remarksfalg;
	}
	private String aed;
	private String nebulizationmachine;
	private String cardiacmonitor;
	private String streaminheller;
	private String asuctionappr;
	private String glucometerkit;
	private String laryngoscope;
	private String weighingmachine;
	private String pulseoximeter;
	private String portableoxygen;
	private String fumigator;
	private String autoclave;
	private String infraredlamp;
	private String oxycyfacemask;
	private String instrumentster;
	private String resuscitationkit;
	private String dressuturkit;
	private String remarks;
	private String aedfalg;
	private String nebumachinefalg;
	private String cardiacmonitorfalg;
	private String streaminhellerfalg;
	private String suctionapprfalg;
	private String glucokitfalg;
	private String laryngoscopefalg;
	private String weighingmachinefalg;
	private String pulseoximeterfalg;
	private String portoxyfalg;
	private String fumigatorfalg;
	private String autoclavefalg;
	private String infraredlampfalg;
	private String oxycyfacemaskfalg;
	private String instrumentsterfalg;
	private String resuscitationkitfalg;
	private String dressuturkitfalg;
	private String remarksfalg;

	
	
	public Integer getEssMedId() {
		return essMedId;
	}
	public void setEssMedId(Integer essMedId) {
		this.essMedId = essMedId;
	}
	
		public String getGeneratedBy() {
		return generatedBy;
	}
	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}
	public Date getGeneratedDate() {
		return generatedDate;
	}
	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}
	private String nursingOfficer;
	public String getNursingOfficer() {
		return nursingOfficer;
	}
	public void setNursingOfficer(String nursingOfficer) {
		this.nursingOfficer = nursingOfficer;
	}
	public String getCmoMd() {
		return cmoMd;
	}
	public void setCmoMd(String cmoMd) {
		this.cmoMd = cmoMd;
	}
	private String cmoMd;

}
