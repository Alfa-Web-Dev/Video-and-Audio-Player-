package com.facebook.ads.redexgen.X;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class H0 implements InterfaceC2190mg {
    public final List<C2195ml> A00;
    public final boolean A01;
    public final /* synthetic */ C0949Gz A02;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.X.InterfaceC2190mg
    public final synchronized int A76() {
        monitor-enter(this);
        int r3 = 0;
        Iterator<C2195ml> r4 = this.A00.iterator();     // Catch: Throwable -> L10
    L6:
        if (r4.hasNext() == false) goto L8;
        r3 = r3 + r4.next().A01;     // Catch: Throwable -> L10
        goto L6
    L8:
        monitor-exit(this);
        return r3;
    L10:
        th = move-exception;
        throw th;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.H0 != com.facebook.ads.internal.eventstorage.record.RecordFileBasedRecordDatabase<T>$RecordFileBasedFetch */
    public H0(C0949Gz r8, List<C2186mc> r9, boolean r10) throws IOException {
        this.A02 = r8;
        this.A01 = r10;
        this.A00 = new ArrayList();
        Iterator<C2186mc> r6 = r9.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        C2186mc fetch = r6.next();
        C2185mb r5 = fetch.A01();
        this.A00.add(new C2195ml(new C2183mZ(fetch.A00(), r5.A01()), r5.A00() - r5.A01(), r5.A00()));
        goto L4
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.H0 != com.facebook.ads.internal.eventstorage.record.RecordFileBasedRecordDatabase<T>$RecordFileBasedFetch */
    public final C2195ml A00() {
        return this.A00.get(0);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.H0 != com.facebook.ads.internal.eventstorage.record.RecordFileBasedRecordDatabase<T>$RecordFileBasedFetch */
    public final C2195ml A01() {
        return this.A00.get(this.A00.size() - 1);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.H0 != com.facebook.ads.internal.eventstorage.record.RecordFileBasedRecordDatabase<T>$RecordFileBasedFetch */
    @Override // com.facebook.ads.redexgen.X.InterfaceC2190mg
    public final void A6O() throws C2200mq {
        C0949Gz.A04(this.A02, this);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.H0 != com.facebook.ads.internal.eventstorage.record.RecordFileBasedRecordDatabase<T>$RecordFileBasedFetch */
    @Override // com.facebook.ads.redexgen.X.InterfaceC2190mg
    public final boolean ADF() {
        return this.A01;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.H0 != com.facebook.ads.internal.eventstorage.record.RecordFileBasedRecordDatabase<T>$RecordFileBasedFetch */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        C0949Gz.A07(this.A02, this);
    }
}
