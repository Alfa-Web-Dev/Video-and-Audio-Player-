package com.inmobi.media;

import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.e6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C2879e6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f48203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f48204b;

    public C2879e6(String r3, ArrayList r4) {
        Intrinsics.h(r4, "eventIDs");
        Intrinsics.h(r3, HandleInvocationsFromAdViewer.KEY_PAYLOAD);
        this.f48203a = r4;
        this.f48204b = r3;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof C2879e6) == true) goto L8;
        return false;
    L8:
        C2879e6 r6 = (C2879e6) r5;
        if (Intrinsics.c(this.f48203a, r6.f48203a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f48204b, r6.f48204b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        int r3 = this.f48203a.hashCode() * 31;
        int r4 = (this.f48204b.hashCode() + r3) * 31;
        return Boolean.hashCode(false) + r4;
    }

    public final String toString() {
        return "EventPayload(eventIDs=" + this.f48203a + ", payload=" + this.f48204b + ", shouldFlushOnFailure=false)";
    }
}
