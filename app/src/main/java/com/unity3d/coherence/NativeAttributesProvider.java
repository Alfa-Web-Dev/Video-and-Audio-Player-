package com.unity3d.coherence;

/* JADX INFO: loaded from: classes6.dex */
final class NativeAttributesProvider implements AttributesProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CoherenceLibrary f79954a;

    NativeAttributesProvider(CoherenceLibrary r3) {
        this.f79954a = r3;
    }

    @Override // com.unity3d.coherence.AttributesProvider
    public byte[] a(CommonAttributesConfig r4) {
        if (r4 == null) goto L6;
        return CoherenceBridge.getCommonAttributes(this.f79954a.a(), r4.b(), r4.a());
    L6:
        throw new IllegalArgumentException("config must not be null");
    }
}
