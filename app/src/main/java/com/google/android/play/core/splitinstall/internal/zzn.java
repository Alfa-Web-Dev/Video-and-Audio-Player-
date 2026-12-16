package com.google.android.play.core.splitinstall.internal;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class zzn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f34743a;

    public zzn() {
        this.f34743a = new ArrayList();
    }

    public final List a() {
        ArrayList r3 = new ArrayList();
        Iterator r4 = this.f34743a.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        zzp r5 = (zzp) r4.next();
        Bundle r6 = new Bundle();
        r6.putInt("event_type", r5.a());
        r6.putLong("event_timestamp", r5.b());
        r3.add(r6);
        goto L4
    L6:
        return r3;
    }

    public final void b(int r4) {
        this.f34743a.add(zzp.c(r4, System.currentTimeMillis()));
    }
}
