package com.google.android.datatransport.runtime;

import com.google.android.datatransport.Encoding;
import com.google.android.datatransport.Event;
import com.google.android.datatransport.Transformer;
import com.google.android.datatransport.Transport;
import com.google.android.datatransport.TransportScheduleCallback;

/* JADX INFO: loaded from: classes3.dex */
final class TransportImpl<T> implements Transport<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TransportContext f33113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f33114b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Encoding f33115c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Transformer f33116d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final TransportInternal f33117e;

    TransportImpl(TransportContext r3, String r4, Encoding r5, Transformer r6, TransportInternal r7) {
        this.f33113a = r3;
        this.f33114b = r4;
        this.f33115c = r5;
        this.f33116d = r6;
        this.f33117e = r7;
    }

    public static /* synthetic */ void c(Exception r3) {
    }

    @Override // com.google.android.datatransport.Transport
    public void a(Event r4, TransportScheduleCallback r5) {
        this.f33117e.a(SendRequest.a().e(this.f33113a).c(r4).f(this.f33114b).d(this.f33116d).b(this.f33115c).a(), r5);
    }

    @Override // com.google.android.datatransport.Transport
    public void b(Event r3) {
        a(r3, new a());
    }

    TransportContext d() {
        return this.f33113a;
    }
}
