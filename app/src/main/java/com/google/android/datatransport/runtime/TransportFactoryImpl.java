package com.google.android.datatransport.runtime;

import com.google.android.datatransport.Encoding;
import com.google.android.datatransport.Transformer;
import com.google.android.datatransport.Transport;
import com.google.android.datatransport.TransportFactory;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
final class TransportFactoryImpl implements TransportFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f33110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TransportContext f33111b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final TransportInternal f33112c;

    TransportFactoryImpl(Set r3, TransportContext r4, TransportInternal r5) {
        this.f33110a = r3;
        this.f33111b = r4;
        this.f33112c = r5;
    }

    @Override // com.google.android.datatransport.TransportFactory
    public Transport a(String r7, Class r8, Encoding r9, Transformer r10) {
        if (this.f33110a.contains(r9) == false) goto L7;
        return new TransportImpl(this.f33111b, r7, r9, r10, this.f33112c);
    L7:
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", new Object[]{r9, this.f33110a}));
    }
}
