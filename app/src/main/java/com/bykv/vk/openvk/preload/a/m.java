package com.bykv.vk.openvk.preload.a;

/* JADX INFO: loaded from: classes2.dex */
final class m<IN> implements b<IN> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b<IN> f25643a;

    public m(b<IN> r3) {
        this.f25643a = r3;
    }

    @Override // com.bykv.vk.openvk.preload.a.b
    public final Object a(IN r3) throws Exception {
        throw new UnsupportedOperationException();
    }

    @Override // com.bykv.vk.openvk.preload.a.b
    public final <O> O b(Class<? extends d<?, O>> r3) {
        return (O) this.f25643a.b(r3);
    }

    @Override // com.bykv.vk.openvk.preload.a.b
    public final <I> I a(Class<? extends d<I, ?>> r3) {
        return (I) this.f25643a.a(r3);
    }
}
