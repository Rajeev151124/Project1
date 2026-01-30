package com.cgsl.neura.bean;

import java.util.Date;
import org.apache.struts.action.ActionForm;

/**
 * MealPlanTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MealPlanTbl extends ActionForm implements java.io.Serializable {

	// Fields
	
	private int mealPlanId;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private String dietPresc="";
	private String mrngCoffee="";
	private String idly="";
	private String upma="";
	private String curry="";
	private String soup="";
	private String biscuits="";
	private String cupRice="";
	private String ricePhulka="";
	private String rice="";
	private String phulka="";
	private String dal="";
	private String vegetables="";
	private String curd="";
	private String salad="";
	private String fruits="";
	private String chicken="";
	private String egg="";
	private String evngCoffee="";
	private String evngFruit="";
	private String cupSprouts="";
	private String bedTimeMilk="";
	private String note="";
	private String sugar="";
	private String oil="";
	private String fluid="";
	private String salt="";
	private String supplement="";
	private Date generatedDate;
	private String generatedBy;
	private String signOff;
	
	// Property accessors


	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return this.episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public int getMealPlanId() {
		return mealPlanId;
	}

	public void setMealPlanId(int mealPlanId) {
		this.mealPlanId = mealPlanId;
	}

	public String getDietPresc() {
		return dietPresc;
	}

	public void setDietPresc(String dietPresc) {
		this.dietPresc = dietPresc;
	}

	public String getMrngCoffee() {
		return mrngCoffee;
	}

	public void setMrngCoffee(String mrngCoffee) {
		this.mrngCoffee = mrngCoffee;
	}

	public String getIdly() {
		return idly;
	}

	public void setIdly(String idly) {
		this.idly = idly;
	}

	public String getUpma() {
		return upma;
	}

	public void setUpma(String upma) {
		this.upma = upma;
	}

	public String getCurry() {
		return curry;
	}

	public void setCurry(String curry) {
		this.curry = curry;
	}

	public String getSoup() {
		return soup;
	}

	public void setSoup(String soup) {
		this.soup = soup;
	}

	public String getBiscuits() {
		return biscuits;
	}

	public void setBiscuits(String biscuits) {
		this.biscuits = biscuits;
	}

	public String getCupRice() {
		return cupRice;
	}

	public void setCupRice(String cupRice) {
		this.cupRice = cupRice;
	}

	public String getRicePhulka() {
		return ricePhulka;
	}

	public void setRicePhulka(String ricePhulka) {
		this.ricePhulka = ricePhulka;
	}

	public String getRice() {
		return rice;
	}

	public void setRice(String rice) {
		this.rice = rice;
	}

	public String getPhulka() {
		return phulka;
	}

	public void setPhulka(String phulka) {
		this.phulka = phulka;
	}

	public String getDal() {
		return dal;
	}

	public void setDal(String dal) {
		this.dal = dal;
	}

	public String getVegetables() {
		return vegetables;
	}

	public void setVegetables(String vegetables) {
		this.vegetables = vegetables;
	}

	public String getCurd() {
		return curd;
	}

	public String getSalad() {
		return salad;
	}

	public void setSalad(String salad) {
		this.salad = salad;
	}

	public void setCurd(String curd) {
		this.curd = curd;
	}

	public String getFruits() {
		return fruits;
	}

	public void setFruits(String fruits) {
		this.fruits = fruits;
	}

	public String getChicken() {
		return chicken;
	}

	public void setChicken(String chicken) {
		this.chicken = chicken;
	}

	public String getEgg() {
		return egg;
	}

	public void setEgg(String egg) {
		this.egg = egg;
	}

	public String getEvngCoffee() {
		return evngCoffee;
	}

	public void setEvngCoffee(String evngCoffee) {
		this.evngCoffee = evngCoffee;
	}

	public String getEvngFruit() {
		return evngFruit;
	}

	public String getCupSprouts() {
		return cupSprouts;
	}

	public void setCupSprouts(String cupSprouts) {
		this.cupSprouts = cupSprouts;
	}

	public void setEvngFruit(String evngFruit) {
		this.evngFruit = evngFruit;
	}



	public String getBedTimeMilk() {
		return bedTimeMilk;
	}

	public void setBedTimeMilk(String bedTimeMilk) {
		this.bedTimeMilk = bedTimeMilk;
	}

	public String getNote() {
		return note;
	}

	public void setNote(String note) {
		this.note = note;
	}

	public String getSugar() {
		return sugar;
	}

	public void setSugar(String sugar) {
		this.sugar = sugar;
	}

	public String getOil() {
		return oil;
	}

	public void setOil(String oil) {
		this.oil = oil;
	}

	public String getFluid() {
		return fluid;
	}

	public void setFluid(String fluid) {
		this.fluid = fluid;
	}

	public String getSalt() {
		return salt;
	}

	public void setSalt(String salt) {
		this.salt = salt;
	}

	public String getSupplement() {
		return supplement;
	}

	public void setSupplement(String supplement) {
		this.supplement = supplement;
	}

	public Date getGeneratedDate() {
		return generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public String getGeneratedBy() {
		return generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public String getSignOff() {
		return signOff;
	}

	public void setSignOff(String signOff) {
		this.signOff = signOff;
	}
	
	

}