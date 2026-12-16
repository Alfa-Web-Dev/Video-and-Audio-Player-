package com.iab.omid.library.inmobi.walking.async;

import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final HashSet<String> f45732c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final JSONObject f45733d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final long f45734e;

    public a(b.InterfaceC0203b r3, HashSet<String> r4, JSONObject r5, long r6) {
        super(r3);
        this.f45732c = new HashSet(r4);
        this.f45733d = r5;
        this.f45734e = r6;
    }
}
