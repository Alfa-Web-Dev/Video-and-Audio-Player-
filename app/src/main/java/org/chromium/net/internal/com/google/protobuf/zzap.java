package org.chromium.net.internal.com.google.protobuf;

import org.chromium.net.internal.com.google.protobuf.GeneratedMessageLite;
import org.chromium.net.internal.com.google.protobuf.zzap;

/* JADX INFO: loaded from: classes7.dex */
public class zzap<MessageType extends GeneratedMessageLite<MessageType, BuilderType>, BuilderType extends zzap<MessageType, BuilderType>> extends zzb<MessageType, BuilderType> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final GeneratedMessageLite f98387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected GeneratedMessageLite f98388b;

    protected zzap(GeneratedMessageLite r3) {
        this.f98387a = r3;
        if (r3.r() == true) goto L7;
        this.f98388b = r3.i();
        return;
    L7:
        throw new IllegalArgumentException("Default instance must be immutable.");
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzb
    public final /* bridge */ /* synthetic */ zzb c() {
        return e();
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzb
    public final /* bridge */ /* synthetic */ Object clone() {
        return e();
    }

    public final zzap e() {
        zzap r3 = this.f98387a.f();
        r3.f98388b = g();
        return r3;
    }

    public final GeneratedMessageLite f() {
        GeneratedMessageLite r3 = g();
        if (r3.zzw() == false) goto L6;
        return r3;
    L6:
        throw new zzcm(r3);
    }

    public final GeneratedMessageLite g() {
        if (this.f98388b.r() == false) goto L5;
        this.f98388b.m();
        return this.f98388b;
    L5:
        return this.f98388b;
    }

    protected final void i() {
        if (this.f98388b.r() == true) goto L6;
        GeneratedMessageLite r3 = this.f98387a.i();
        GeneratedMessageLite r4 = this.f98388b;
        zzca.a().b(r3.getClass()).zze(r3, r4);
        this.f98388b = r3;
        return;
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzbr
    public final /* bridge */ /* synthetic */ zzbs zzt() {
        return g();
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzbt
    public final boolean zzw() {
        return GeneratedMessageLite.q(this.f98388b, false);
    }
}
