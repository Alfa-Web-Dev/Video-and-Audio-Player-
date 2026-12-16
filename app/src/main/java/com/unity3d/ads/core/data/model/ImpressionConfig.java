package com.unity3d.ads.core.data.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\b\u0087@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002¨\u0006\u0013"}, d2 = {"Lcom/unity3d/ads/core/data/model/ImpressionConfig;", "", "data", "", "constructor-impl", "(Ljava/lang/String;)Ljava/lang/String;", "getData", "()Ljava/lang/String;", "equals", "", "other", "equals-impl", "(Ljava/lang/String;Ljava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(Ljava/lang/String;)I", InAppPurchaseConstants.METHOD_TO_STRING, "toString-impl", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
public final class ImpressionConfig {

    @NotNull
    private final String data;

    private /* synthetic */ ImpressionConfig(String r3) {
        this.data = r3;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ ImpressionConfig m292boximpl(String r3) {
        return new ImpressionConfig(r3);
    }

    @NotNull
    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static String m293constructorimpl(@NotNull String r3) {
        Intrinsics.h(r3, "data");
        return r3;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m294equalsimpl(String r3, Object r4) {
        if ((r4 instanceof ImpressionConfig) == true) goto L6;
        return false;
    L6:
        if (Intrinsics.c(r3, ((ImpressionConfig) r4).m298unboximpl()) == true) goto L8;
        return false;
    L8:
        return true;
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m295equalsimpl0(String r3, String r4) {
        return Intrinsics.c(r3, r4);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m296hashCodeimpl(String r3) {
        return r3.hashCode();
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m297toStringimpl(String r3) {
        return "ImpressionConfig(data=" + r3 + ')';
    }

    public boolean equals(Object r3) {
        return m294equalsimpl(this.data, r3);
    }

    @NotNull
    public final String getData() {
        return this.data;
    }

    public int hashCode() {
        return m296hashCodeimpl(this.data);
    }

    public String toString() {
        return m297toStringimpl(this.data);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ String m298unboximpl() {
        return this.data;
    }
}
