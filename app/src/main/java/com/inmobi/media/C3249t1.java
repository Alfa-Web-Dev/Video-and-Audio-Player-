package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;
import org.jaudiotagger.tag.id3.AbstractID3v1Tag;

/* JADX INFO: renamed from: com.inmobi.media.t1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3249t1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f49272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f49273b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Boolean f49274c;

    public C3249t1() {
        String r3 = C3249t1.class.getSimpleName();
        this.f49272a = r3;
        Intrinsics.g(r3, AbstractID3v1Tag.TAG);
    }

    public final void a(boolean r3) {
        Intrinsics.g(this.f49272a, AbstractID3v1Tag.TAG);
        this.f49274c = Boolean.valueOf(r3);
    }
}
