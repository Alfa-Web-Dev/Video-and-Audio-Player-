package com.google.common.escape;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Function;
import com.google.errorprone.annotations.DoNotMock;

/* JADX INFO: loaded from: classes4.dex */
@DoNotMock
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class Escaper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Function f37261a;

    protected Escaper() {
        this.f37261a = new a(this);
    }

    public abstract String a(String r3);
}
