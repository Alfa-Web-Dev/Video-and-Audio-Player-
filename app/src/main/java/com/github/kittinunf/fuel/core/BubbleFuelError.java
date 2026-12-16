package com.github.kittinunf.fuel.core;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004R\u0017\u0010\u0002\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/github/kittinunf/fuel/core/BubbleFuelError;", "Lcom/github/kittinunf/fuel/core/FuelError;", "inner", "<init>", "(Lcom/github/kittinunf/fuel/core/FuelError;)V", "c", "Lcom/github/kittinunf/fuel/core/FuelError;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Lcom/github/kittinunf/fuel/core/FuelError;", "fuel"}, k = 1, mv = {1, 4, 0})
final class BubbleFuelError extends FuelError {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final FuelError f32166c;

    public BubbleFuelError(FuelError r3) {
        Intrinsics.h(r3, "inner");
        super(r3, r3.h());
        this.f32166c = r3;
    }

    public final FuelError i() {
        return this.f32166c;
    }
}
