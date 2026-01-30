package com.cgsl.neura.utility;

import java.io.Serializable;
import java.util.ArrayList;
@SuppressWarnings({"serial","rawtypes"})
public class EntityWithMessage implements Serializable {

    private ArrayList objects;
    private String billNo;
    private String  message;

    public EntityWithMessage(){
    }

    public EntityWithMessage(ArrayList objects,String message){
        this.objects = objects;
        this.message = message;
    }

	public ArrayList getObjects() {
		return objects;
	}

	public void setObjects(ArrayList objects) {
		this.objects = objects;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getBillNo() {
		return billNo;
	}

	public void setBillNo(String billNo) {
		this.billNo = billNo;
	}
	
}