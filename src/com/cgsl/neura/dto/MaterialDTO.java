package com.cgsl.neura.dto;

public class MaterialDTO {

    private String laboratoryMaterialId;
    private String materialServiceSpId;
    private String materialDesc;

    // Constructor used in HQL projection
    public MaterialDTO(String laboratoryMaterialId, String materialServiceSpId, String materialDesc) {
        this.laboratoryMaterialId = laboratoryMaterialId;
        this.materialServiceSpId = materialServiceSpId;
        this.materialDesc = materialDesc;
    }

    //  Getters and setters
    public String getLaboratoryMaterialId() {
        return laboratoryMaterialId;
    }

    public void setLaboratoryMaterialId(String laboratoryMaterialId) {
        this.laboratoryMaterialId = laboratoryMaterialId;
    }

    public String getMaterialServiceSpId() {
        return materialServiceSpId;
    }

    public void setMaterialServiceSpId(String materialServiceSpId) {
        this.materialServiceSpId = materialServiceSpId;
    }

    public String getMaterialDesc() {
        return materialDesc;
    }

    public void setMaterialDesc(String materialDesc) {
        this.materialDesc = materialDesc;
    }

    @Override
    public String toString() {
        return "MaterialDTO{" +
                "laboratoryMaterialId='" + laboratoryMaterialId + '\'' +
                ", materialServiceSpId='" + materialServiceSpId + '\'' +
                ", materialDesc='" + materialDesc + '\'' +
                '}';
    }
}
