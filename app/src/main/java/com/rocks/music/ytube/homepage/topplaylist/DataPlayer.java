package com.rocks.music.ytube.homepage.topplaylist;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes6.dex */
public class DataPlayer {

    @SerializedName("created_at")
    @Expose
    private String created_at;

    @SerializedName("deleted_at")
    @Expose
    private String deleted_at;

    @SerializedName("id")
    @Expose
    private int id;

    @SerializedName("meta_data")
    @Expose
    private String meta_data;

    @SerializedName("name")
    @Expose
    private String name;

    @SerializedName("playlist_id")
    @Expose
    private String playlist_id;

    @SerializedName("thumbnail")
    @Expose
    private String thumbnail;

    @SerializedName("updated_at")
    @Expose
    private String updated_at;

    public DataPlayer() {
    }

    public String getCreated_at() {
        return this.created_at;
    }

    public String getDeleted_at() {
        return this.deleted_at;
    }

    public int getId() {
        return this.id;
    }

    public String getMeta_data() {
        return this.meta_data;
    }

    public String getName() {
        return this.name;
    }

    public String getPlaylist_id() {
        return this.playlist_id;
    }

    public String getThumbnail() {
        return this.thumbnail;
    }

    public String getUpdated_at() {
        return this.updated_at;
    }

    public void setCreated_at(String r3) {
        this.created_at = r3;
    }

    public void setDeleted_at(String r3) {
        this.deleted_at = r3;
    }

    public void setId(int r3) {
        this.id = r3;
    }

    public void setMeta_data(String r3) {
        this.meta_data = r3;
    }

    public void setName(String r3) {
        this.name = r3;
    }

    public void setPlaylist_id(String r3) {
        this.playlist_id = r3;
    }

    public void setThumbnail(String r3) {
        this.thumbnail = r3;
    }

    public void setUpdated_at(String r3) {
        this.updated_at = r3;
    }
}
