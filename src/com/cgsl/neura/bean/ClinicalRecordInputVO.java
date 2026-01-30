package com.cgsl.neura.bean;

import java.util.ArrayList;

import org.apache.struts.action.ActionForm;

public class ClinicalRecordInputVO extends ActionForm{

	private static final long serialVersionUID = -7696652344475040721L;
	private PatientClinicalRecordTbl pcr;
	private ArrayList chiefComList;
	private ArrayList medicalHistoryList;
	private ArrayList familyHistoryList;
	private ArrayList personalHistoryList;
	private ArrayList occHistoryList;
	private ArrayList menstrualHistoryList;
	private ArrayList obstreticHistoryList;
	private ArrayList preBirthList;
	private ArrayList vitalsList;
	private ArrayList genExaList;
	private ArrayList rosList;
	private ArrayList proDiagList;
	private ArrayList finDiagList;
	private ArrayList ipInstList;
	private ArrayList servicesList;
	private ArrayList drugsList;
	private ArrayList imageList;
	
	public PatientClinicalRecordTbl getPcr() {
		return pcr;
	}
	public void setPcr(PatientClinicalRecordTbl pcr) {
		this.pcr = pcr;
	}
	public ArrayList getChiefComList() {
		return chiefComList;
	}
	public void setChiefComList(ArrayList chiefComList) {
		this.chiefComList = chiefComList;
	}
	public ArrayList getMedicalHistoryList() {
		return medicalHistoryList;
	}
	public void setMedicalHistoryList(ArrayList medicalHistoryList) {
		this.medicalHistoryList = medicalHistoryList;
	}
	public ArrayList getFamilyHistoryList() {
		return familyHistoryList;
	}
	public void setFamilyHistoryList(ArrayList familyHistoryList) {
		this.familyHistoryList = familyHistoryList;
	}
	public ArrayList getPersonalHistoryList() {
		return personalHistoryList;
	}
	public void setPersonalHistoryList(ArrayList personalHistoryList) {
		this.personalHistoryList = personalHistoryList;
	}
	public ArrayList getOccHistoryList() {
		return occHistoryList;
	}
	public void setOccHistoryList(ArrayList occHistoryList) {
		this.occHistoryList = occHistoryList;
	}
	public ArrayList getMenstrualHistoryList() {
		return menstrualHistoryList;
	}
	public void setMenstrualHistoryList(ArrayList menstrualHistoryList) {
		this.menstrualHistoryList = menstrualHistoryList;
	}
	public ArrayList getObstreticHistoryList() {
		return obstreticHistoryList;
	}
	public void setObstreticHistoryList(ArrayList obstreticHistoryList) {
		this.obstreticHistoryList = obstreticHistoryList;
	}
	public ArrayList getPreBirthList() {
		return preBirthList;
	}
	public void setPreBirthList(ArrayList preBirthList) {
		this.preBirthList = preBirthList;
	}
	public ArrayList getVitalsList() {
		return vitalsList;
	}
	public void setVitalsList(ArrayList vitalsList) {
		this.vitalsList = vitalsList;
	}
	public ArrayList getGenExaList() {
		return genExaList;
	}
	public void setGenExaList(ArrayList genExaList) {
		this.genExaList = genExaList;
	}
	public ArrayList getRosList() {
		return rosList;
	}
	public void setRosList(ArrayList rosList) {
		this.rosList = rosList;
	}
	public ArrayList getProDiagList() {
		return proDiagList;
	}
	public void setProDiagList(ArrayList proDiagList) {
		this.proDiagList = proDiagList;
	}
	public ArrayList getFinDiagList() {
		return finDiagList;
	}
	public void setFinDiagList(ArrayList finDiagList) {
		this.finDiagList = finDiagList;
	}
	public ArrayList getIpInstList() {
		return ipInstList;
	}
	public void setIpInstList(ArrayList ipInstList) {
		this.ipInstList = ipInstList;
	}
	public ArrayList getServicesList() {
		return servicesList;
	}
	public void setServicesList(ArrayList servicesList) {
		this.servicesList = servicesList;
	}
	public ArrayList getDrugsList() {
		return drugsList;
	}
	public void setDrugsList(ArrayList drugsList) {
		this.drugsList = drugsList;
	}
	public ArrayList getImageList() {
		return imageList;
	}
	public void setImageList(ArrayList imageList) {
		this.imageList = imageList;
	}
		
}