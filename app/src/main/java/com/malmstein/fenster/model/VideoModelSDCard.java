package com.malmstein.fenster.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public class VideoModelSDCard implements Serializable {
    private static final long serialVersionUID = 1;

    @SerializedName("file_path")
    private int id;

    @SerializedName("file_path")
    private String title;

    public VideoModelSDCard() {
    }

    public int getId() {
        return this.id;
    }

    public String getTitle() {
        return this.title;
    }

    public void setId(int r3) {
        this.id = r3;
    }

    public void setTitle(String r3) {
        this.title = r3;
    }
}
