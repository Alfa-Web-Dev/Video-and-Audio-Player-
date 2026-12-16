package org.hamcrest.internal;

import org.hamcrest.Description;
import org.hamcrest.SelfDescribing;

/* JADX INFO: loaded from: classes7.dex */
public class SelfDescribingValue<T> implements SelfDescribing {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object f98736a;

    public SelfDescribingValue(Object r3) {
        this.f98736a = r3;
    }

    @Override // org.hamcrest.SelfDescribing
    public void a(Description r3) {
        r3.c(this.f98736a);
    }
}
