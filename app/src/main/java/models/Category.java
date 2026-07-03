package models;

import java.io.Serializable;

public class Category implements Serializable {
    private String cateID;
    private String cateName;
    private String cateDesc;

    public Category() {
    }

    public Category(String cateID, String cateName, String cateDesc) {
        this.cateID = cateID;
        this.cateName = cateName;
        this.cateDesc = cateDesc;
    }

    public String getCateID() {
        return cateID;
    }

    public void setCateID(String cateID) {
        this.cateID = cateID;
    }

    public String getCateName() {
        return cateName;
    }

    public void setCateName(String cateName) {
        this.cateName = cateName;
    }

    public String getCateDesc() {
        return cateDesc;
    }

    public void setCateDesc(String cateDesc) {
        this.cateDesc = cateDesc;
    }

    @Override
    public String toString() {
        return "Category{" +
                "cateID='" + cateID + '\'' +
                ", cateName='" + cateName + '\'' +
                ", cateDesc='" + cateDesc + '\'' +
                '}';
    }
}
