package com.example.volumeofshape;

public class modal {
    int imageid;
    String shapename;

    public modal(int imageid, String shapename) {
        this.imageid = imageid;
        this.shapename = shapename;
    }


    public int getImageid() {
        return imageid;
    }

    public void setImageid(int imageid) {
        this.imageid = imageid;
    }

    public String getShapename() {
        return shapename;
    }

    public void setShapename(String shapename) {
        this.shapename = shapename;
    }
}
