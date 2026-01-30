package com.cgsl.neura.utility;

import java.io.Serializable;
import java.util.Collection;

@SuppressWarnings({"serial","rawtypes"})
public class EntityWithPageCount implements Serializable {
	private Collection objects;
    private int pageCount;

    public EntityWithPageCount(){
    }

    public EntityWithPageCount(Collection objects,int pageCount){
        this.objects = objects;
        this.pageCount = pageCount;
    }

    public int getPageCount() {
        return pageCount;
    }

    public void setPageCount(int pageCount) {
        this.pageCount = pageCount;
    }

    public Collection getObjects() {
        return objects;
    }

    public void setObjects(Collection objects) {
        this.objects = objects;
    }

}