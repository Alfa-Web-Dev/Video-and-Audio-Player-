package com.apm.insight.j;

import android.content.Context;
import android.os.Handler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<a> f24058a;

    private d(Handler r3, Context r4) {
        this.f24058a = new ArrayList(3);
        if (com.apm.insight.l.a.b(r4) == false) goto L6;
        this.f24058a.add(new c(r3));
        return;
    }

    public static d a(Handler r3, Context r4) {
        return new d(r3, r4);
    }

    public final void a() {
        com.apm.insight.a.a("[ScheduleTaskManager] execute, task size=" + this.f24058a.size());
        Iterator<a> r3 = this.f24058a.iterator();
    L4:
        if (r3.hasNext() == false) goto L8;
        r3.next().a();     // Catch: Throwable -> L9
        goto L4
    }
}
