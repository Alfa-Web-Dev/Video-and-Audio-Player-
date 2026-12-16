package io.ktor.util;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\n\u001a\u00028\u0000\"\b\b\u0000\u0010\u0005*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR,\u0010\u0011\u001a\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00040\f8\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lio/ktor/util/ConcurrentSafeAttributes;", "Lio/ktor/util/AttributesJvmBase;", "<init>", "()V", "", "T", "Lio/ktor/util/AttributeKey;", "key", "Lkotlin/Function0;", "block", "g", "(Lio/ktor/util/AttributeKey;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Ljava/util/concurrent/ConcurrentHashMap;", "a", "Ljava/util/concurrent/ConcurrentHashMap;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Ljava/util/concurrent/ConcurrentHashMap;", "map", "ktor-utils"}, k = 1, mv = {1, 6, 0}, xi = 48)
final class ConcurrentSafeAttributes extends AttributesJvmBase {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentHashMap f83844a;

    public ConcurrentSafeAttributes() {
        this.f83844a = new ConcurrentHashMap();
    }

    @Override // io.ktor.util.Attributes
    public Object g(AttributeKey r3, Function0 r4) {
        Intrinsics.h(r3, "key");
        Intrinsics.h(r4, "block");
        Object r5 = i().get(r3);
        if (r5 == null) goto L5;
        return r5;
    L5:
        Object r6 = r4.invoke();
        Object r7 = i().putIfAbsent(r3, r6);
        if (r7 != null) goto L8;
        return r6;
    L8:
        return r7;
    }

    @Override // io.ktor.util.AttributesJvmBase
    public /* bridge */ /* synthetic */ Map h() {
        return i();
    }

    protected ConcurrentHashMap i() {
        return this.f83844a;
    }
}
