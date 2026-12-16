package com.google.android.material.color.utilities;

import java.util.function.Function;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class i5 implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MaterialDynamicColors f34074a;

    public /* synthetic */ i5(MaterialDynamicColors r3) {
        this.f34074a = r3;
    }

    @Override // java.util.function.Function
    public final Object apply(Object r3) {
        return this.f34074a.highestSurface((DynamicScheme) r3);
    }
}
