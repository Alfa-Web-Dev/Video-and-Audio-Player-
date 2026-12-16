package com.bumptech.glide.load.engine.prefill;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class PreFillQueue {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f24970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f24971b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f24972c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f24973d;

    public boolean a() {
        if (this.f24972c != 0) goto L6;
        return true;
    L6:
        return false;
    }

    public PreFillType b() {
        PreFillType r3 = (PreFillType) this.f24971b.get(this.f24973d);
        Integer r4 = (Integer) this.f24970a.get(r3);
        if (r4.intValue() != 1) goto L5;
        this.f24970a.remove(r3);
        this.f24971b.remove(this.f24973d);
    L6:
        this.f24972c--;
        if (this.f24971b.isEmpty() == false) goto L9;
        int r5 = 0;
    L10:
        this.f24973d = r5;
        return r3;
    L9:
        r5 = (this.f24973d + 1) % this.f24971b.size();
        goto L10
    L5:
        this.f24970a.put(r3, Integer.valueOf(r4.intValue() - 1));
        goto L6
    }
}
