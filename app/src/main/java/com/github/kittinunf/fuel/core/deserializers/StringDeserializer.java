package com.github.kittinunf.fuel.core.deserializers;

import com.github.kittinunf.fuel.core.Deserializable;
import com.github.kittinunf.fuel.core.Response;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\b¨\u0006\n"}, d2 = {"Lcom/github/kittinunf/fuel/core/deserializers/StringDeserializer;", "Lcom/github/kittinunf/fuel/core/Deserializable;", "", "Lcom/github/kittinunf/fuel/core/Response;", "response", "a", "(Lcom/github/kittinunf/fuel/core/Response;)Ljava/lang/String;", "Ljava/nio/charset/Charset;", "Ljava/nio/charset/Charset;", "charset", "fuel"}, k = 1, mv = {1, 4, 0})
public final class StringDeserializer implements Deserializable<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Charset f32315a;

    public String a(Response r3) {
        Intrinsics.h(r3, "response");
        return new String(r3.e(), this.f32315a);
    }

    @Override // com.github.kittinunf.fuel.core.Deserializable
    public /* bridge */ /* synthetic */ Object deserialize(Response r3) {
        return a(r3);
    }
}
