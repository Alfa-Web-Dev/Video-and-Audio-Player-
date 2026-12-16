package com.inmobi.media;

import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.inmobi.media.k4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3028k4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f48554a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f48555b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f48556c;

    public C3028k4() {
        this.f48554a = new AtomicBoolean(false);
        this.f48555b = new ConcurrentHashMap();
        this.f48556c = new LinkedHashMap();
    }
}
