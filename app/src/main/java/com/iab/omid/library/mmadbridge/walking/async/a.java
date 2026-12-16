package com.iab.omid.library.mmadbridge.walking.async;

import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final HashSet<String> f45867c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final JSONObject f45868d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final long f45869e;

    public a(b.InterfaceC0207b r3, HashSet<String> r4, JSONObject r5, long r6) {
        super(r3);
        this.f45867c = new HashSet(r4);
        this.f45868d = r5;
        this.f45869e = r6;
    }
}
