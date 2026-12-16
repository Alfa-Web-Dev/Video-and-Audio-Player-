package com.rocks.themelibrary;

import java.io.Serializable;

/* JADX INFO: loaded from: classes6.dex */
public class KeyValueModel implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f74735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f74736b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f74737c;

    public KeyValueModel(String r3, String r4) {
        this.f74735a = r3;
        this.f74736b = r4;
        this.f74737c = 0;
    }

    public String d() {
        return this.f74735a;
    }

    public String g() {
        return this.f74736b;
    }
}
