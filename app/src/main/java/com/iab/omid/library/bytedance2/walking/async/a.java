package com.iab.omid.library.bytedance2.walking.async;

import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final HashSet<String> f45590c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final JSONObject f45591d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final long f45592e;

    public a(b.InterfaceC0198b r3, HashSet<String> r4, JSONObject r5, long r6) {
        super(r3);
        this.f45590c = new HashSet(r4);
        this.f45591d = r5;
        this.f45592e = r6;
    }
}
