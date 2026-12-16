package com.google.protobuf.kotlin;

import com.google.protobuf.ByteString;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0086\u0002\u001a\n\u0010\u0005\u001a\u00020\u0006*\u00020\u0002\u001a\u0015\u0010\u0007\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0086\u0002\u001a\n\u0010\t\u001a\u00020\u0002*\u00020\n\u001a\n\u0010\t\u001a\u00020\u0002*\u00020\u000b\u001a\n\u0010\f\u001a\u00020\u0002*\u00020\r¨\u0006\u000e"}, d2 = {"get", "", "Lcom/google/protobuf/ByteString;", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "", "isNotEmpty", "", "plus", "other", "toByteString", "Ljava/nio/ByteBuffer;", "", "toByteStringUtf8", "", "java_kotlin-bytestring_lib"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ByteStringsKt {
    public static final byte get(@NotNull ByteString r3, int r4) {
        Intrinsics.h(r3, "<this>");
        return r3.byteAt(r4);
    }

    public static final boolean isNotEmpty(@NotNull ByteString r3) {
        Intrinsics.h(r3, "<this>");
        return !r3.isEmpty();
    }

    @NotNull
    public static final ByteString plus(@NotNull ByteString r3, @NotNull ByteString r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "other");
        ByteString r5 = r3.concat(r4);
        Intrinsics.g(r5, "concat(other)");
        return r5;
    }

    @NotNull
    public static final ByteString toByteString(@NotNull byte[] r3) {
        Intrinsics.h(r3, "<this>");
        ByteString r4 = ByteString.copyFrom(r3);
        Intrinsics.g(r4, "copyFrom(this)");
        return r4;
    }

    @NotNull
    public static final ByteString toByteStringUtf8(@NotNull String r3) {
        Intrinsics.h(r3, "<this>");
        ByteString r4 = ByteString.copyFromUtf8(r3);
        Intrinsics.g(r4, "copyFromUtf8(this)");
        return r4;
    }

    @NotNull
    public static final ByteString toByteString(@NotNull ByteBuffer r3) {
        Intrinsics.h(r3, "<this>");
        ByteString r4 = ByteString.copyFrom(r3);
        Intrinsics.g(r4, "copyFrom(this)");
        return r4;
    }
}
