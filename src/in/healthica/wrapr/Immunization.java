package in.healthica.wrapr;

import java.util.Date;

public class Immunization {

	
	private String brandName;
	private String status = "completed";
	private String vaccineCode;
    private String doseNumber;
    private String occurrence;
    private String lotNumber;
    private String commonName;
    
    public Immunization(String commonName, String brandName, String vaccineCode, String doseNumber, String lotNumber, String occurrence) {
    	this.commonName = commonName;
    	this.brandName = brandName;
    	this.vaccineCode = vaccineCode;
    	this.doseNumber = doseNumber;
    	this.lotNumber = lotNumber;
    	this.occurrence = occurrence;
    }
	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getVaccineCode() {
		return vaccineCode;
	}

	public void setVaccineCode(String vaccineCode) {
		this.vaccineCode = vaccineCode;
	}

	public String getDoseNumber() {
		return doseNumber;
	}

	public void setDoseNumber(String doseNumber) {
		this.doseNumber = doseNumber;
	}

	public String getOccurrence() {
		return occurrence;
	}
	public void setOccurrence(String occurrence) {
		this.occurrence = occurrence;
	}
	public String getLotNumber() {
		return lotNumber;
	}

	public void setLotNumber(String lotNumber) {
		this.lotNumber = lotNumber;
	}

	public String getCommonName() {
		return commonName;
	}

	public void setCommonName(String commonName) {
		this.commonName = commonName;
	}

	public String getBrandName() {
		return brandName;
	}

	public void setBrandName(String brandName) {
		this.brandName = brandName;
	}
	
	
}
