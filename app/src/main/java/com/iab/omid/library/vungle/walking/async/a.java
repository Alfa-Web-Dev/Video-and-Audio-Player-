package com.iab.omid.library.vungle.walking.async;

import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashSet<String> f46165c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final JSONObject f46166d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f46167e;

    public a(b.InterfaceC0218b r3, HashSet<String> r4, JSONObject r5, long r6) {
        super(r3);
        this.f46165c = new HashSet(r4);
        this.f46166d = r5;
        this.f46167e = r6;
    }
}
