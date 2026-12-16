package com.google.android.datatransport;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
final class AutoValue_EventContext extends EventContext {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f32808a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f32809b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f32810c;

    /* JADX INFO: renamed from: com.google.android.datatransport.AutoValue_EventContext$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static final class Builder extends EventContext.Builder {
    }

    @Override // com.google.android.datatransport.EventContext
    public byte[] a() {
        return this.f32809b;
    }

    @Override // com.google.android.datatransport.EventContext
    public byte[] b() {
        return this.f32810c;
    }

    @Override // com.google.android.datatransport.EventContext
    public String c() {
        return this.f32808a;
    }

    public boolean equals(Object r6) {
        if (r6 != this) goto L6;
        return true;
    L6:
        if ((r6 instanceof EventContext) == false) goto L27;
        EventContext r7 = (EventContext) r6;
        String r3 = this.f32808a;
        if (r3 != null) goto L13;
        if (r7.c() != null) goto L27;
    L14:
        byte[] r4 = this.f32809b;
        boolean r5 = r7 instanceof AutoValue_EventContext;
        if (r5 == false) goto L17;
        byte[] r8 = ((AutoValue_EventContext) r7).f32809b;
    L19:
        if (Arrays.equals(r4, r8) == false) goto L27;
        byte[] r9 = this.f32810c;
        if (r5 == false) goto L23;
        byte[] r10 = ((AutoValue_EventContext) r7).f32810c;
    L25:
        if (Arrays.equals(r9, r10) == false) goto L27;
        return true;
    L23:
        r10 = r7.b();
        goto L25
    L17:
        r8 = r7.a();
        goto L19
    L13:
        if (r3.equals(r7.c()) == true) goto L14;
    L27:
        return false;
    }

    public int hashCode() {
        String r3 = this.f32808a;
        if (r3 != null) goto L5;
        int r4 = 0;
    L7:
        return ((((r4 ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f32809b)) * 1000003) ^ Arrays.hashCode(this.f32810c);
    L5:
        r4 = r3.hashCode();
        goto L7
    }

    public String toString() {
        return "EventContext{pseudonymousId=" + this.f32808a + ", experimentIdsClear=" + Arrays.toString(this.f32809b) + ", experimentIdsEncrypted=" + Arrays.toString(this.f32810c) + "}";
    }
}
