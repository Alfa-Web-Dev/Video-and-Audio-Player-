package io.ktor.util.reflect;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002\u0012\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u0006\u001a\u00060\u0004j\u0002`\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0015\u0010\u001e¨\u0006\u001f"}, d2 = {"Lio/ktor/util/reflect/TypeInfo;", "", "Lkotlin/reflect/KClass;", "type", "Ljava/lang/reflect/Type;", "Lio/ktor/util/reflect/Type;", "reifiedType", "Lkotlin/reflect/KType;", "kotlinType", "<init>", "(Lkotlin/reflect/KClass;Ljava/lang/reflect/Type;Lkotlin/reflect/KType;)V", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lkotlin/reflect/KClass;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lkotlin/reflect/KClass;", "Ljava/lang/reflect/Type;", "getReifiedType", "()Ljava/lang/reflect/Type;", "c", "Lkotlin/reflect/KType;", "()Lkotlin/reflect/KType;", "ktor-utils"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class TypeInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final KClass f84105a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Type f84106b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final KType f84107c;

    public TypeInfo(KClass r3, Type r4, KType r5) {
        Intrinsics.h(r3, "type");
        Intrinsics.h(r4, "reifiedType");
        this.f84105a = r3;
        this.f84106b = r4;
        this.f84107c = r5;
    }

    public final KType a() {
        return this.f84107c;
    }

    public final KClass b() {
        return this.f84105a;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof TypeInfo) == true) goto L8;
        return false;
    L8:
        TypeInfo r6 = (TypeInfo) r5;
        if (Intrinsics.c(this.f84105a, r6.f84105a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f84106b, r6.f84106b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f84107c, r6.f84107c) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public int hashCode() {
        int r3 = ((this.f84105a.hashCode() * 31) + this.f84106b.hashCode()) * 31;
        KType r4 = this.f84107c;
        if (r4 != null) goto L5;
        int r5 = 0;
    L7:
        return r3 + r5;
    L5:
        r5 = r4.hashCode();
        goto L7
    }

    public String toString() {
        return "TypeInfo(type=" + this.f84105a + ", reifiedType=" + this.f84106b + ", kotlinType=" + this.f84107c + ')';
    }
}
