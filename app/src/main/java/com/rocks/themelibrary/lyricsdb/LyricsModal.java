package com.rocks.themelibrary.lyricsdb;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import com.google.gson.annotations.SerializedName;
import java.lang.annotation.Annotation;

/* JADX INFO: loaded from: classes6.dex */
@Entity(tableName = "lyrics_Table")
@Keep
public class LyricsModal implements SerializedName {

    @ColumnInfo(name = "extra")
    String extra;

    @ColumnInfo(name = "extra1")
    String extra1;

    @NonNull
    @PrimaryKey
    @ColumnInfo(name = "id")
    public long id;

    @ColumnInfo(name = "lyrics")
    String lyricls;

    public LyricsModal(long r3, String r4, String r5, String r6) {
        this.id = r3;
        this.lyricls = r4;
        this.extra = r5;
        this.extra1 = r6;
    }

    @Override // com.google.gson.annotations.SerializedName
    public String[] alternate() {
        return new String[0];
    }

    @Override // java.lang.annotation.Annotation
    public Class<? extends Annotation> annotationType() {
        return null;
    }

    public String getExtra() {
        return this.extra;
    }

    public String getExtra1() {
        return this.extra1;
    }

    public long getId() {
        return this.id;
    }

    public String getLyricls() {
        return this.lyricls;
    }

    @Override // com.google.gson.annotations.SerializedName
    public String value() {
        return null;
    }
}
