package com.cgsl.neura.bean;

public class BedCountVO {
	private Long availBeds=0l;
	private Long bookedBeds=0l;
	private Long occupiedBeds=0l;
	private Long maintanenceBeds=0l;
	private Integer total=0;
	private String floorDesc="";
	private String roomDesc="";
	private Long roomcleaningBeds=0l;
	
	public Long getAvailBeds() {
		return availBeds;
	}
	public void setAvailBeds(Long availBeds) {
		this.availBeds = availBeds;
	}
	public Long getBookedBeds() {
		return bookedBeds;
	}
	public void setBookedBeds(Long bookedBeds) {
		this.bookedBeds = bookedBeds;
	}
	public Long getMaintanenceBeds() {
		return maintanenceBeds;
	}
	public void setMaintanenceBeds(Long maintanenceBeds) {
		this.maintanenceBeds = maintanenceBeds;
	}
	public Long getOccupiedBeds() {
		return occupiedBeds;
	}
	public void setOccupiedBeds(Long occupiedBeds) {
		this.occupiedBeds = occupiedBeds;
	}
	public Integer getTotal() {
		return total;
	}
	public void setTotal(Integer total) {
		this.total = total;
	}
	public String getFloorDesc() {
		return floorDesc;
	}
	public void setFloorDesc(String floorDesc) {
		this.floorDesc = floorDesc;
	}
	public String getRoomDesc() {
		return roomDesc;
	}
	public void setRoomDesc(String roomDesc) {
		this.roomDesc = roomDesc;
	}
	
	public Long getRoomcleaningBeds() {
		return roomcleaningBeds;
	}
	public void setRoomcleaningBeds(Long roomcleaningBeds) {
		this.roomcleaningBeds = roomcleaningBeds;
	}
	
	
	
	
}
