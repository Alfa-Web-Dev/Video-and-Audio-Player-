package com.apm.insight.runtime.a;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.apm.insight.runtime.m;

/* JADX INFO: loaded from: classes2.dex */
final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f24259a;

    class a extends BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private /* synthetic */ d f24262a;

        private a(d r3) {
            this.f24262a = r3;
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context r3, Intent r4) {
            if ("android.intent.action.BATTERY_CHANGED".equals(r4.getAction()) == false) goto L9;
            int r5 = r4.getIntExtra("level", 0);     // Catch: Throwable -> L6
            d.a(this.f24262a, (int) ((r5 * 100.0f) / r4.getIntExtra("scale", 100)));     // Catch: Throwable -> L6
            return;
        L9:
            return;
        }

        /* synthetic */ a(d r3, byte r4) {
            this(r3);
        }
    }

    d(final Context r3) {
        m.a().a(new AnonymousClass1(this, r3));
    }

    static /* synthetic */ int a(d r3, int r4) {
        r3.f24259a = r4;
        return r4;
    }

    public final int a() {
        return this.f24259a;
    }
}
