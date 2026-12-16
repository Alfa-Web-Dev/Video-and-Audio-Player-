package com.rocks.music.notification.database;

import androidx.room.Entity;
import com.google.gson.annotations.SerializedName;
import com.rocks.music.ytube.homepage.database.Keys;

/* JADX INFO: loaded from: classes6.dex */
@Entity(tableName = Keys.NOTIFICATION_TABLE_NAME)
public class NotificationDbModel implements SerializedName {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f66970b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f66971c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f66972d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f66973e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f66974f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f66975g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f66976h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f66977i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f66978j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f66979k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f66980l;

    public NotificationDbModel() {
        this.f66980l = false;
    }

    @Override // com.google.gson.annotations.SerializedName
    public String[] alternate() {
        return new String[0];
    }

    @Override // java.lang.annotation.Annotation
    public Class annotationType() {
        return null;
    }

    @Override // com.google.gson.annotations.SerializedName
    public String value() {
        return null;
    }
}
