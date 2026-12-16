package com.mbridge.msdk.dycreator.bus;

/* JADX INFO: loaded from: classes5.dex */
final class Subscription {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f53242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final SubscriberMethod f53243b;

    Subscription(Object r3, SubscriberMethod r4) {
        this.f53242a = r3;
        this.f53243b = r4;
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof Subscription) == false) goto L10;
        Subscription r5 = (Subscription) r4;
        if (this.f53242a != r5.f53242a) goto L10;
        if (this.f53243b.equals(r5.f53243b) == false) goto L10;
        return true;
    L10:
        return false;
    }

    public int hashCode() {
        return this.f53242a.hashCode() + this.f53243b.f53239d.hashCode();
    }
}
