
package com.cgsl.neura.hrBean;

import org.apache.struts.action.ActionForm;

public class EmployeeDetailsVO extends ActionForm{
	private String EmployeeId="";
	private String EmpName="";
	private Double presentDays;
	private Double weekOffs;
	private Double  totalWorkedDays;
	private Double lopDays;
	private Double el;
	private Double sl;
	private Double cl;
	private Double ml;
	private Long grandTotal;
	private Double totalAmount;
	private Double totalDeduction;
	private Double totalDeduction1;
	private String designDesc="";
	private String deptHrDesc="";
	private Long bankAc;
	private String bankBranch="";
	private Long houseRent;
	private Long convAllowance;
	private Long eduAllowance;
	private Long medicalAllowance;
	private Long transportAllowance;
	private Long mealCoupon;
	private Long otherAllowance;
	private Long splAllowance;
	private Long basicSalary;
	private Long Epf;
	private Long employeePf;
	private Long professionalTax;
	private Long insurance;
	private Long tds;
	private Long otherDeduction;
	private String pfNo="";
	private String dateOfJoining="";
	private Double TotalDaysofpresentMonth;
	private Double PerDaySalary;
	private Double totalmonthsalary;
	private Double totalmonthLop;
	private Long AMOUNT1;
	private Double AMOUNT2;
	private Long AMOUNT3;
	private Double NetPay;
	private Long TotalSalary;
	private String  arrears = "";
	private String otherAddAllowance = "" ;
	private String extraHourAllowance = "";
	
	public String getEmployeeId() {
		return EmployeeId;
	}
	public void setEmployeeId(String employeeId) {
		EmployeeId = employeeId;
	}
	public String getEmpName() {
		return EmpName;
	}
	public void setEmpName(String empName) {
		EmpName = empName;
	}
	public Double getPresentDays() {
		return presentDays;
	}
	public void setPresentDays(Double presentDays) {
		this.presentDays = presentDays;
	}
	public Double getWeekOffs() {
		return weekOffs;
	}
	public void setWeekOffs(Double weekOffs) {
		this.weekOffs = weekOffs;
	}
	public Double getTotalWorkedDays() {
		return totalWorkedDays;
	}
	public void setTotalWorkedDays(Double totalWorkedDays) {
		this.totalWorkedDays = totalWorkedDays;
	}
	public Double getLopDays() {
		return lopDays;
	}
	public void setLopDays(Double lopDays) {
		this.lopDays = lopDays;
	}
	public Double getEl() {
		return el;
	}
	public void setEl(Double el) {
		this.el = el;
	}
	public Double getSl() {
		return sl;
	}
	public void setSl(Double sl) {
		this.sl = sl;
	}
	public Double getCl() {
		return cl;
	}
	public void setCl(Double cl) {
		this.cl = cl;
	}
	public Double getMl() {
		return ml;
	}
	public void setMl(Double ml) {
		this.ml = ml;
	}
	public Long getGrandTotal() {
		return grandTotal;
	}
	public void setGrandTotal(Long grandTotal) {
		this.grandTotal = grandTotal;
	}
	public Double getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(Double totalAmount) {
		this.totalAmount = totalAmount;
	}
	public Double getTotalDeduction() {
		return totalDeduction;
	}
	public void setTotalDeduction(Double totalDeduction) {
		this.totalDeduction = totalDeduction;
	}
	public Double getTotalDeduction1() {
		return totalDeduction1;
	}
	public void setTotalDeduction1(Double totalDeduction1) {
		this.totalDeduction1 = totalDeduction1;
	}
	public String getDesignDesc() {
		return designDesc;
	}
	public void setDesignDesc(String designDesc) {
		this.designDesc = designDesc;
	}
	public String getDeptHrDesc() {
		return deptHrDesc;
	}
	public void setDeptHrDesc(String deptHrDesc) {
		this.deptHrDesc = deptHrDesc;
	}
	public Long getBankAc() {
		return bankAc;
	}
	public void setBankAc(Long bankAc) {
		this.bankAc = bankAc;
	}
	public String getBankBranch() {
		return bankBranch;
	}
	public void setBankBranch(String bankBranch) {
		this.bankBranch = bankBranch;
	}
	public Long getHouseRent() {
		return houseRent;
	}
	public void setHouseRent(Long houseRent) {
		this.houseRent = houseRent;
	}
	public Long getConvAllowance() {
		return convAllowance;
	}
	public void setConvAllowance(Long convAllowance) {
		this.convAllowance = convAllowance;
	}
	public Long getEduAllowance() {
		return eduAllowance;
	}
	public void setEduAllowance(Long eduAllowance) {
		this.eduAllowance = eduAllowance;
	}
	public Long getMedicalAllowance() {
		return medicalAllowance;
	}
	public void setMedicalAllowance(Long medicalAllowance) {
		this.medicalAllowance = medicalAllowance;
	}
	public Long getTransportAllowance() {
		return transportAllowance;
	}
	public void setTransportAllowance(Long transportAllowance) {
		this.transportAllowance = transportAllowance;
	}
	public Long getMealCoupon() {
		return mealCoupon;
	}
	public void setMealCoupon(Long mealCoupon) {
		this.mealCoupon = mealCoupon;
	}
	public Long getOtherAllowance() {
		return otherAllowance;
	}
	public void setOtherAllowance(Long otherAllowance) {
		this.otherAllowance = otherAllowance;
	}
	public Long getSplAllowance() {
		return splAllowance;
	}
	public void setSplAllowance(Long splAllowance) {
		this.splAllowance = splAllowance;
	}
	public Long getBasicSalary() {
		return basicSalary;
	}
	public void setBasicSalary(Long basicSalary) {
		this.basicSalary = basicSalary;
	}
	public Long getEpf() {
		return Epf;
	}
	public void setEpf(Long epf) {
		Epf = epf;
	}
	public Long getEmployeePf() {
		return employeePf;
	}
	public void setEmployeePf(Long employeePf) {
		this.employeePf = employeePf;
	}
	public Long getProfessionalTax() {
		return professionalTax;
	}
	public void setProfessionalTax(Long professionalTax) {
		this.professionalTax = professionalTax;
	}
	public Long getInsurance() {
		return insurance;
	}
	public void setInsurance(Long insurance) {
		this.insurance = insurance;
	}
	public Long getTds() {
		return tds;
	}
	public void setTds(Long tds) {
		this.tds = tds;
	}
	public Long getOtherDeduction() {
		return otherDeduction;
	}
	public void setOtherDeduction(Long otherDeduction) {
		this.otherDeduction = otherDeduction;
	}
	public String getPfNo() {
		return pfNo;
	}
	public void setPfNo(String pfNo) {
		this.pfNo = pfNo;
	}
	public String getDateOfJoining() {
		return dateOfJoining;
	}
	public void setDateOfJoining(String dateOfJoining) {
		this.dateOfJoining = dateOfJoining;
	}
	public Double getTotalDaysofpresentMonth() {
		return TotalDaysofpresentMonth;
	}
	public void setTotalDaysofpresentMonth(Double totalDaysofpresentMonth) {
		TotalDaysofpresentMonth = totalDaysofpresentMonth;
	}
	public Double getPerDaySalary() {
		return PerDaySalary;
	}
	public void setPerDaySalary(Double perDaySalary) {
		PerDaySalary = perDaySalary;
	}
	public Double getTotalmonthsalary() {
		return totalmonthsalary;
	}
	public void setTotalmonthsalary(Double totalmonthsalary) {
		this.totalmonthsalary = totalmonthsalary;
	}
	public Double getTotalmonthLop() {
		return totalmonthLop;
	}
	public void setTotalmonthLop(Double totalmonthLop) {
		this.totalmonthLop = totalmonthLop;
	}
	public Long getAMOUNT1() {
		return AMOUNT1;
	}
	public void setAMOUNT1(Long aMOUNT1) {
		AMOUNT1 = aMOUNT1;
	}
	public Double getAMOUNT2() {
		return AMOUNT2;
	}
	public void setAMOUNT2(Double aMOUNT2) {
		AMOUNT2 = aMOUNT2;
	}
	public Double getNetPay() {
		return NetPay;
	}
	public void setNetPay(Double netPay) {
		NetPay = netPay;
	}
	public Long getTotalSalary() {
		return TotalSalary;
	}
	public void setTotalSalary(Long totalSalary) {
		TotalSalary = totalSalary;
	}
	public Long getAMOUNT3() {
		return AMOUNT3;
	}
	public void setAMOUNT3(Long aMOUNT3) {
		AMOUNT3 = aMOUNT3;
	}
	public String getArrears() {
		return arrears;
	}
	public void setArrears(String arrears) {
		this.arrears = arrears;
	}
	public String getOtherAddAllowance() {
		return otherAddAllowance;
	}
	public void setOtherAddAllowance(String otherAddAllowance) {
		this.otherAddAllowance = otherAddAllowance;
	}
	public String getExtraHourAllowance() {
		return extraHourAllowance;
	}
	public void setExtraHourAllowance(String extraHourAllowance) {
		this.extraHourAllowance = extraHourAllowance;
	}
	
	
	
	}
