package in.healthica.wrapr;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * PatientDetailsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */
public class ABDMSharedProfileDetailsTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer abdmSharedId;
	private Integer tokenNo;
	private String clientId;
	private String facilityId;
	private String abhaAddress;
	private String abhaNumber;
	private String name;
	private Double latitude;
	private Double longitude;
	private String gender;
	private String dob;
	private String mobile;
	private String address;
	private String line;
	private String district;
	private String state;
	private String pincode;
	private Date generatedDate;
	
	public Integer getAbdmSharedId() {
		return abdmSharedId;
	}
	public void setAbdmSharedId(Integer abdmSharedId) {
		this.abdmSharedId = abdmSharedId;
	}
	public Integer getTokenNo() {
		return tokenNo;
	}
	public void setTokenNo(Integer tokenNo) {
		this.tokenNo = tokenNo;
	}
	public String getClientId() {
		return clientId;
	}
	public void setClientId(String clientId) {
		this.clientId = clientId;
	}
	public String getFacilityId() {
		return facilityId;
	}
	public void setFacilityId(String facilityId) {
		this.facilityId = facilityId;
	}
	public String getAbhaAddress() {
		return abhaAddress;
	}
	public void setAbhaAddress(String abhaAddress) {
		this.abhaAddress = abhaAddress;
	}
	public String getAbhaNumber() {
		return abhaNumber;
	}
	public void setAbhaNumber(String abhaNumber) {
		this.abhaNumber = abhaNumber;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Double getLatitude() {
		return latitude;
	}
	public void setLatitude(Double latitude) {
		this.latitude = latitude;
	}
	public Double getLongitude() {
		return longitude;
	}
	public void setLongitude(Double longitude) {
		this.longitude = longitude;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String getDob() {
		return dob;
	}
	public void setDob(String dob) {
		this.dob = dob;
	}
	public String getMobile() {
		return mobile;
	}
	public void setMobile(String mobile) {
		this.mobile = mobile;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getLine() {
		return line;
	}
	public void setLine(String line) {
		this.line = line;
	}
	public String getDistrict() {
		return district;
	}
	public void setDistrict(String district) {
		this.district = district;
	}
	public String getState() {
		return state;
	}
	public void setState(String state) {
		this.state = state;
	}
	public String getPincode() {
		return pincode;
	}
	public void setPincode(String pincode) {
		this.pincode = pincode;
	}
	public Date getGeneratedDate() {
		return generatedDate;
	}
	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

}