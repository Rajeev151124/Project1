package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MsMatServiceHeaderSpTbl entity. @author MyEclipse Persistence Tools
 */

public class MsMatServiceHeaderSpTbl extends ActionForm {

	// Fields

	private String materialServiceSpId;
	private MasterMaterialGroupSpTbl masterMaterialGroupSpTbl;
	private MasterDepartmentTbl masterDepartmentTbl;
	private MasterMethodologySpTbl masterMethodologySpTbl;
	private MsMaterialPackGroupSpTbl msMaterialPackGroupSpTbl;
	private MsFormOfDosageSpTbl msFormOfDosageSpTbl;//pharmacy
	private MsMaterialTypeSpTbl msMaterialTypeSpTbl;
	private MasterServiceEntityTbl masterServiceEntityTbl;
	private MasterUomSpTbl masterUomSpTbl;
	private MasterOrderUnitTbl masterOrderUnitTbl;
	private MasterLocationTbl masterLocationTbl;
	private MsLaboratorySpTbl msLaboratorySpTbl;
	private MasterBaseUnitTbl masterBaseUnitTbl;
	private MasterSpecimenSpTbl masterSpecimenSpTbl;
	private MasterValuationClassTbl masterValuationClassTbl;
	private MasterBillHeadsTbl masterBillHeadsTbl;
	//private MsProfitCenterSpTbl msProfitCenterSpTbl;
	private MasterStoreTbl masterStoreTbl;				
	private MasterProfitCenterTbl masterProfitCenterTbl;
	private GoodsReceiveItemTbl goodsReceiveItemTbl;
	private ReservationItemTbl reservationItemTbl;
	//Addeed by Sandy
	private MasterBuyingGroupTbl masterBuyingGroupTbl;
	private MasterMoleculeTbl masterMoleculeTbl;
	private MasterCostCenterTbl masterCostCenterTbl;
	private MasterManufactureTbl masterManufactureTbl;
	
	// added for radiology RSI
	private MasterModalityTbl masterModalityTbl;
	private MasterAeTitleTbl masterAeTitleTbl;
	private MasterHsnGroupTbl masterHsnGroupTbl;
	

	private String materialDesc;
	private String flagMatDelClientLevel;
	
	//For Pharmacy 
	private String productHierarchy;
	private String basicMaterialDesc;
	private String highlyRiskyDrugs;
	private String restrictedAntibiotics;
	private String laslDrug;
	private String narcoticsDrugs;
	
	// addedby suresh for pharmacy
	private String chemo;
	private String formulary;
    private String scheduleH1;
   	private String  itemstrength; 
   	private String rx;
	
	
	private String mtposMara;
	private String cardiacIn;
	private String deleteFlag;
	private String priceControl;
	private Double movingPrice;
	private Double standaredPrice;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private String updatedBy;
	private Date updatedDate;
	private Date updatedDatetime;
	private String interpretation;
	//Addeed by Sandy
	private String isStockable;
	private Byte isBatchMgmt;
	private String radTestResult;
	
	//Machine integration Related Fiels
	private String machineID;
	private String machineServiceCode;
	private String machineServiceName;
	
	private String machineID2;
	private String machineServiceCode2;
	private String machineServiceName2;
	
	//Added by venky
	private MasterDrugCategoryTbl masterDrugCategoryTbl;
	
	
	private Integer packQty ;
	private String StorageConditions;
	private String Schedule;
	private String centralStore;
	//Added by sagar
	private String hsnCode;
	private String isOpenMateral;
	private String grade;//added for getting grade wise srgeon and ansthesia fees
	private String laboratoryMaterialId;
	
	
	public String getGrade() {
		return grade;
	}
	public void setGrade(String grade) {
		this.grade = grade;
	}



	public String getLaboratoryMaterialId() {
		return laboratoryMaterialId;
	}
	public void setLaboratoryMaterialId(String laboratoryMaterialId) {
		this.laboratoryMaterialId = laboratoryMaterialId;
	}
	public String getIsOpenMateral() {
		return isOpenMateral;
	}
	public void setIsOpenMateral(String isOpenMateral) {
		this.isOpenMateral = isOpenMateral;
	}
	public MasterHsnGroupTbl getMasterHsnGroupTbl() {		
		return masterHsnGroupTbl;		
	}		
	public void setMasterHsnGroupTbl(MasterHsnGroupTbl masterHsnGroupTbl) {		
		this.masterHsnGroupTbl = masterHsnGroupTbl;		
	}		
			
	public String getHsnCode() {		
		return hsnCode;		
	}		
		
	public void setHsnCode(String hsnCode) {		
		this.hsnCode = hsnCode;
	}
	//private MasterMachineTbl masterMachineTbl;
	
	
	// Property accessors
	
	/*public MasterProfitCenterTbl getMasterProfitCenterTbl() {
		return masterProfitCenterTbl;
	}

	public void setMasterProfitCenterTbl(MasterProfitCenterTbl masterProfitCenterTbl) {
		this.masterProfitCenterTbl = masterProfitCenterTbl;
	}*/
	
	
   	
   	
   



	



	public String getMaterialServiceSpId() {
		return this.materialServiceSpId;
	}
	
	

	public String getChemo() {
		return this.chemo;
	}

	public void setChemo(String chemo) {
		this.chemo = chemo;
	}

	public String getFormulary() {
		return this.formulary;
	}

	public void setFormulary(String formulary) {
		this.formulary = formulary;
	}

	public String getScheduleH1() {
		return this.scheduleH1;
	}

	public void setScheduleH1(String scheduleH1) {
		this.scheduleH1 = scheduleH1;
	}

	public String getItemstrength() {
		return this.itemstrength;
	}
	

	public void setItemstrength(String itemstrength) {
		this.itemstrength = itemstrength;
	}

	public MasterManufactureTbl getMasterManufactureTbl() {
		return masterManufactureTbl;
	}

	public void setMasterManufactureTbl(MasterManufactureTbl masterManufactureTbl) {
		this.masterManufactureTbl = masterManufactureTbl;
	}

	public void setMaterialServiceSpId(String materialServiceSpId) {
		this.materialServiceSpId = materialServiceSpId;
	}

	public MasterMaterialGroupSpTbl getMasterMaterialGroupSpTbl() {
		return this.masterMaterialGroupSpTbl;
	}

	public void setMasterMaterialGroupSpTbl(
			MasterMaterialGroupSpTbl masterMaterialGroupSpTbl) {
		this.masterMaterialGroupSpTbl = masterMaterialGroupSpTbl;
	}

	public MasterDepartmentTbl getMasterDepartmentTbl() {
		return this.masterDepartmentTbl;
	}

	public void setMasterDepartmentTbl(MasterDepartmentTbl masterDepartmentTbl) {
		this.masterDepartmentTbl = masterDepartmentTbl;
	}

	public MasterMethodologySpTbl getMasterMethodologySpTbl() {
		return this.masterMethodologySpTbl;
	}

	public void setMasterMethodologySpTbl(
			MasterMethodologySpTbl masterMethodologySpTbl) {
		this.masterMethodologySpTbl = masterMethodologySpTbl;
	}

	public MsMaterialPackGroupSpTbl getMsMaterialPackGroupSpTbl() {
		return this.msMaterialPackGroupSpTbl;
	}

	public void setMsMaterialPackGroupSpTbl(
			MsMaterialPackGroupSpTbl msMaterialPackGroupSpTbl) {
		this.msMaterialPackGroupSpTbl = msMaterialPackGroupSpTbl;
	}

	public MsFormOfDosageSpTbl getMsFormOfDosageSpTbl() {
		return this.msFormOfDosageSpTbl;
	}

	public void setMsFormOfDosageSpTbl(MsFormOfDosageSpTbl msFormOfDosageSpTbl) {
		this.msFormOfDosageSpTbl = msFormOfDosageSpTbl;
	}

	public MsMaterialTypeSpTbl getMsMaterialTypeSpTbl() {
		return this.msMaterialTypeSpTbl;
	}

	public void setMsMaterialTypeSpTbl(MsMaterialTypeSpTbl msMaterialTypeSpTbl) {
		this.msMaterialTypeSpTbl = msMaterialTypeSpTbl;
	}

	public MasterServiceEntityTbl getMasterServiceEntityTbl() {
		return this.masterServiceEntityTbl;
	}

	public void setMasterServiceEntityTbl(
			MasterServiceEntityTbl masterServiceEntityTbl) {
		this.masterServiceEntityTbl = masterServiceEntityTbl;
	}

	public MasterUomSpTbl getMasterUomSpTbl() {
		return this.masterUomSpTbl;
	}

	public void setMasterUomSpTbl(MasterUomSpTbl masterUomSpTbl) {
		this.masterUomSpTbl = masterUomSpTbl;
	}

	public MasterOrderUnitTbl getMasterOrderUnitTbl() {
		return this.masterOrderUnitTbl;
	}

	public void setMasterOrderUnitTbl(MasterOrderUnitTbl masterOrderUnitTbl) {
		this.masterOrderUnitTbl = masterOrderUnitTbl;
	}

	public MasterLocationTbl getMasterLocationTbl() {
		return this.masterLocationTbl;
	}

	public void setMasterLocationTbl(MasterLocationTbl masterLocationTbl) {
		this.masterLocationTbl = masterLocationTbl;
	}

	public MsLaboratorySpTbl getMsLaboratorySpTbl() {
		return this.msLaboratorySpTbl;
	}

	public void setMsLaboratorySpTbl(MsLaboratorySpTbl msLaboratorySpTbl) {
		this.msLaboratorySpTbl = msLaboratorySpTbl;
	}

	public MasterBaseUnitTbl getMasterBaseUnitTbl() {
		return this.masterBaseUnitTbl;
	}

	public void setMasterBaseUnitTbl(MasterBaseUnitTbl masterBaseUnitTbl) {
		this.masterBaseUnitTbl = masterBaseUnitTbl;
	}

	public MasterSpecimenSpTbl getMasterSpecimenSpTbl() {
		return this.masterSpecimenSpTbl;
	}

	public void setMasterSpecimenSpTbl(MasterSpecimenSpTbl masterSpecimenSpTbl) {
		this.masterSpecimenSpTbl = masterSpecimenSpTbl;
	}

	public MasterValuationClassTbl getMasterValuationClassTbl() {
		return this.masterValuationClassTbl;
	}

	public void setMasterValuationClassTbl(
			MasterValuationClassTbl masterValuationClassTbl) {
		this.masterValuationClassTbl = masterValuationClassTbl;
	}

	public MasterBillHeadsTbl getMasterBillHeadsTbl() {
		return this.masterBillHeadsTbl;
	}

	public void setMasterBillHeadsTbl(MasterBillHeadsTbl masterBillHeadsTbl) {
		this.masterBillHeadsTbl = masterBillHeadsTbl;
	}

/*	public MsProfitCenterSpTbl getMsProfitCenterSpTbl() {
		return this.msProfitCenterSpTbl;
	}

	public void setMsProfitCenterSpTbl(MsProfitCenterSpTbl msProfitCenterSpTbl) {
		this.msProfitCenterSpTbl = msProfitCenterSpTbl;
	}*/
    
	
	public MasterStoreTbl getMasterStoreTbl() {
		return this.masterStoreTbl;
	}

	public MasterProfitCenterTbl getMasterProfitCenterTbl() {
		return masterProfitCenterTbl;
	}

	public void setMasterProfitCenterTbl(MasterProfitCenterTbl masterProfitCenterTbl) {
		this.masterProfitCenterTbl = masterProfitCenterTbl;
	}

	public void setMasterStoreTbl(MasterStoreTbl masterStoreTbl) {
		this.masterStoreTbl = masterStoreTbl;
	}
	
	public MasterBuyingGroupTbl getMasterBuyingGroupTbl() {
		return masterBuyingGroupTbl;
	}

	public void setMasterBuyingGroupTbl(MasterBuyingGroupTbl masterBuyingGroupTbl) {
		this.masterBuyingGroupTbl = masterBuyingGroupTbl;
	}

	public MasterMoleculeTbl getMasterMoleculeTbl() {
		return masterMoleculeTbl;
	}

	public void setMasterMoleculeTbl(MasterMoleculeTbl masterMoleculeTbl) {
		this.masterMoleculeTbl = masterMoleculeTbl;
	}

	public MasterCostCenterTbl getMasterCostCenterTbl() {
		return masterCostCenterTbl;
	}

	public void setMasterCostCenterTbl(MasterCostCenterTbl masterCostCenterTbl) {
		this.masterCostCenterTbl = masterCostCenterTbl;
	}

	public String getMaterialDesc() {
		return this.materialDesc;
	}

	public void setMaterialDesc(String materialDesc) {
		this.materialDesc = materialDesc;
	}

	public String getFlagMatDelClientLevel() {
		return this.flagMatDelClientLevel;
	}

	public void setFlagMatDelClientLevel(String flagMatDelClientLevel) {
		this.flagMatDelClientLevel = flagMatDelClientLevel;
	}

	public String getProductHierarchy() {
		return this.productHierarchy;
	}

	public void setProductHierarchy(String productHierarchy) {
		this.productHierarchy = productHierarchy;
	}

	public String getBasicMaterialDesc() {
		return this.basicMaterialDesc;
	}

	public void setBasicMaterialDesc(String basicMaterialDesc) {
		this.basicMaterialDesc = basicMaterialDesc;
	}

	public String getHighlyRiskyDrugs() {
		return this.highlyRiskyDrugs;
	}

	public void setHighlyRiskyDrugs(String highlyRiskyDrugs) {
		this.highlyRiskyDrugs = highlyRiskyDrugs;
	}

	public String getRestrictedAntibiotics() {
		return this.restrictedAntibiotics;
	}

	public void setRestrictedAntibiotics(String restrictedAntibiotics) {
		this.restrictedAntibiotics = restrictedAntibiotics;
	}

	public String getLaslDrug() {
		return this.laslDrug;
	}

	public void setLaslDrug(String laslDrug) {
		this.laslDrug = laslDrug;
	}

	public String getNarcoticsDrugs() {
		return this.narcoticsDrugs;
	}

	public void setNarcoticsDrugs(String narcoticsDrugs) {
		this.narcoticsDrugs = narcoticsDrugs;
	}

	public String getMtposMara() {
		return this.mtposMara;
	}

	public void setMtposMara(String mtposMara) {
		this.mtposMara = mtposMara;
	}

	public String getCardiacIn() {
		return this.cardiacIn;
	}

	public void setCardiacIn(String cardiacIn) {
		this.cardiacIn = cardiacIn;
	}

	public String getDeleteFlag() {
		return this.deleteFlag;
	}

	public void setDeleteFlag(String deleteFlag) {
		this.deleteFlag = deleteFlag;
	}

	public String getPriceControl() {
		return this.priceControl;
	}

	public void setPriceControl(String priceControl) {
		this.priceControl = priceControl;
	}

	public Double getMovingPrice() {
		return this.movingPrice;
	}

	public void setMovingPrice(Double movingPrice) {
		this.movingPrice = movingPrice;
	}

	public Double getStandaredPrice() {
		return this.standaredPrice;
	}

	public void setStandaredPrice(Double standaredPrice) {
		this.standaredPrice = standaredPrice;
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

	public Date getGeneratedTime() {
		return this.generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	public String getUpdatedBy() {
		return this.updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	public Date getUpdatedDate() {
		return this.updatedDate;
	}

	public void setUpdatedDate(Date updatedDate) {
		this.updatedDate = updatedDate;
	}

	public Date getUpdatedDatetime() {
		return this.updatedDatetime;
	}

	public void setUpdatedDatetime(Date updatedDatetime) {
		this.updatedDatetime = updatedDatetime;
	}
	public GoodsReceiveItemTbl getGoodsReceiveItemTbl() {
		return goodsReceiveItemTbl;
	}

	public void setGoodsReceiveItemTbl(GoodsReceiveItemTbl goodsReceiveItemTbl) {
		this.goodsReceiveItemTbl = goodsReceiveItemTbl;
	}
	
	public ReservationItemTbl getReservationItemTbl() {
		return reservationItemTbl;
	}

	public void setReservationItemTbl(ReservationItemTbl reservationItemTbl) {
		this.reservationItemTbl = reservationItemTbl;
	}

	public String getIsStockable() {
		return isStockable;
	}

	public void setIsStockable(String isStockable) {
		this.isStockable = isStockable;
	}

	public Byte getIsBatchMgmt() {
		return isBatchMgmt;
	}

	public void setIsBatchMgmt(Byte isBatchMgmt) {
		this.isBatchMgmt = isBatchMgmt;
	}

	public String getRadTestResult() {
		return radTestResult;
	}

	public void setRadTestResult(String radTestResult) {
		this.radTestResult = radTestResult;
	}

	public String getMachineID() {
		return machineID;
	}

	public void setMachineID(String machineID) {
		this.machineID = machineID;
	}

	public String getMachineServiceCode() {
		return machineServiceCode;
	}

	public void setMachineServiceCode(String machineServiceCode) {
		this.machineServiceCode = machineServiceCode;
	}

	public String getMachineServiceName() {
		return machineServiceName;
	}

	public void setMachineServiceName(String machineServiceName) {
		this.machineServiceName = machineServiceName;
	}

	public String getRx() {
		return rx;
	}



	public void setRx(String rx) {
		this.rx = rx;
	}



	public String getMachineID2() {
		return machineID2;
	}



	public void setMachineID2(String machineID2) {
		this.machineID2 = machineID2;
	}



	public String getMachineServiceCode2() {
		return machineServiceCode2;
	}



	public void setMachineServiceCode2(String machineServiceCode2) {
		this.machineServiceCode2 = machineServiceCode2;
	}



	public String getMachineServiceName2() {
		return machineServiceName2;
	}



	public void setMachineServiceName2(String machineServiceName2) {
		this.machineServiceName2 = machineServiceName2;
	}


	public MasterDrugCategoryTbl getMasterDrugCategoryTbl() {
		return masterDrugCategoryTbl;
	}

	public void setMasterDrugCategoryTbl(MasterDrugCategoryTbl masterDrugCategoryTbl) {
		this.masterDrugCategoryTbl = masterDrugCategoryTbl;
	}



	public MasterModalityTbl getMasterModalityTbl() {
		return masterModalityTbl;
	}



	public void setMasterModalityTbl(MasterModalityTbl masterModalityTbl) {
		this.masterModalityTbl = masterModalityTbl;
	}



	public MasterAeTitleTbl getMasterAeTitleTbl() {
		return masterAeTitleTbl;
	}



	public void setMasterAeTitleTbl(MasterAeTitleTbl masterAeTitleTbl) {
		this.masterAeTitleTbl = masterAeTitleTbl;
	}



	
	/*public MasterMachineTbl getMasterMachineTbl() {
		return masterMachineTbl;
	}

	public void setMasterMachineTbl(MasterMachineTbl masterMachineTbl) {
		this.masterMachineTbl = masterMachineTbl;
	}*/
	public Integer getPackQty() {
		return packQty;
	}



	public void setPackQty(Integer packQty) {
		this.packQty = packQty;
	}



	public String getStorageConditions() {
		return StorageConditions;
	}



	public void setStorageConditions(String storageConditions) {
		StorageConditions = storageConditions;
	}



	public String getSchedule() {
		return Schedule;
	}



	public void setSchedule(String schedule) {
		Schedule = schedule;
	}

	public String getCentralStore() {
		return centralStore;
	}



	public void setCentralStore(String centralStore) {
		this.centralStore = centralStore;
	}
	public String getInterpretation() {
		return interpretation;
	}
	public void setInterpretation(String interpretation) {
		this.interpretation = interpretation;
	}
	
}