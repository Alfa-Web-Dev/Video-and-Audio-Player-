package com.mbridge.msdk.tracker.network.toolbox;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected static final Comparator<byte[]> f57108e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<byte[]> f57109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<byte[]> f57110b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f57111c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f57112d;

    class a implements Comparator<byte[]> {
        a() {
        }

        public int a(byte[] r3, byte[] r4) {
            return r3.length - r4.length;
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(byte[] r3, byte[] r4) {
            return a(r3, r4);
        }
    }

    static {
        f57108e = new a();
    }

    public c(int r3) {
        this.f57109a = new ArrayList();
        this.f57110b = new ArrayList(64);
        this.f57111c = 0;
        this.f57112d = r3;
    }

    public synchronized byte[] a(int r4) {
        monitor-enter(this);
        int r3 = 0;
    L19:
    L11:
        th = move-exception;
        throw th;
    L5:
        if (r3 >= this.f57110b.size()) goto L14;
        byte[] r5 = this.f57110b.get(r3);     // Catch: Throwable -> L11
        if (r5.length >= r4) goto L8;
        r3 = r3 + 1;
        goto L19
    L8:
        this.f57111c -= r5.length;     // Catch: Throwable -> L11
        this.f57110b.remove(r3);     // Catch: Throwable -> L11
        this.f57109a.remove(r5);     // Catch: Throwable -> L11
        monitor-exit(this);
        return r5;
    L14:
        byte[] r6 = new byte[r4];     // Catch: Throwable -> L11
        monitor-exit(this);
        return r6;
    }

    public synchronized void a(byte[] r3) {
        monitor-enter(this);
        if (r3 != null) goto L18;
    L16:
        monitor-exit(this);
        return;
    L18:
    L13:
        th = move-exception;
        throw th;
    L5:
        if (r3.length > this.f57112d) goto L16;
        this.f57109a.add(r3);     // Catch: Throwable -> L13
        int r4 = Collections.binarySearch(this.f57110b, r3, f57108e);     // Catch: Throwable -> L13
        if (r4 >= 0) goto L10;
        r4 = (-r4) - 1;     // Catch: Throwable -> L13
    L10:
        this.f57110b.add(r4, r3);     // Catch: Throwable -> L13
        this.f57111c += r3.length;     // Catch: Throwable -> L13
        a();     // Catch: Throwable -> L13
        monitor-exit(this);
    }

    private synchronized void a() {
        monitor-enter(this);
    L13:
    L7:
        th = move-exception;
        throw th;
    L4:
        if (this.f57111c <= this.f57112d) goto L9;
        byte[] r3 = this.f57109a.remove(0);     // Catch: Throwable -> L7
        this.f57110b.remove(r3);     // Catch: Throwable -> L7
        this.f57111c -= r3.length;     // Catch: Throwable -> L7
        goto L13
    L9:
        monitor-exit(this);
    }
}
