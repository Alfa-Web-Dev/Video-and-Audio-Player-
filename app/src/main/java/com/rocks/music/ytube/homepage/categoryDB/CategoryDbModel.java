package com.rocks.music.ytube.homepage.categoryDB;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import com.google.gson.annotations.SerializedName;
import com.rocks.music.ytube.homepage.database.Keys;
import java.lang.annotation.Annotation;

/* JADX INFO: loaded from: classes6.dex */
@Entity(tableName = Keys.CATEGORY_TABLE_NAME)
public class CategoryDbModel implements SerializedName {

    @NonNull
    @PrimaryKey
    @ColumnInfo(name = "catId")
    public String catId;

    @ColumnInfo(name = "catName")
    public String catName;

    @ColumnInfo(name = "timeStamp")
    public long timeStamp;

    public CategoryDbModel() {
    }

    @Override // com.google.gson.annotations.SerializedName
    public String[] alternate() {
        return new String[0];
    }

    @Override // java.lang.annotation.Annotation
    public Class<? extends Annotation> annotationType() {
        return null;
    }

    @NonNull
    public String getCatId() {
        return this.catId;
    }

    public String getCatName() {
        return this.catName;
    }

    public long getTimeStamp() {
        return this.timeStamp;
    }

    public void setCatId(@NonNull String r3) {
        this.catId = r3;
    }

    public void setCatName(String r3) {
        this.catName = r3;
    }

    public void setTimeStamp(long r3) {
        this.timeStamp = r3;
    }

    @Override // java.lang.annotation.Annotation
    public String toString() {
        return "YtubeVideoItem{videoId='" + this.catId + "', videoChannelId='" + this.catName + "'}";
    }

    @Override // com.google.gson.annotations.SerializedName
    public String value() {
        return null;
    }
}
