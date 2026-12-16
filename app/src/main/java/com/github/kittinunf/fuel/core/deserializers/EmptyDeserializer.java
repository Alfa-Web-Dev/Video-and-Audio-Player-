package com.github.kittinunf.fuel.core.deserializers;

import com.github.kittinunf.fuel.core.Deserializable;
import com.github.kittinunf.fuel.core.Response;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/github/kittinunf/fuel/core/deserializers/EmptyDeserializer;", "Lcom/github/kittinunf/fuel/core/Deserializable;", "", "<init>", "()V", "Lcom/github/kittinunf/fuel/core/Response;", "response", "a", "(Lcom/github/kittinunf/fuel/core/Response;)V", "fuel"}, k = 1, mv = {1, 4, 0})
public final class EmptyDeserializer implements Deserializable<Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EmptyDeserializer f32314a = null;

    static {
        f32314a = new EmptyDeserializer();
    }

    private EmptyDeserializer() {
    }

    public void a(Response r3) {
        Intrinsics.h(r3, "response");
    }

    @Override // com.github.kittinunf.fuel.core.Deserializable
    public /* bridge */ /* synthetic */ Object deserialize(Response r3) {
        a(r3);
        return Unit.f86163a;
    }
}
