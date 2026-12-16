package com.unity3d.ads.core.extensions;

import android.util.Base64;
import com.google.protobuf.ByteString;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a\n\u0010\u0002\u001a\u00020\u0003*\u00020\u0004\u001a\n\u0010\u0005\u001a\u00020\u0004*\u00020\u0003\u001a\u0014\u0010\u0006\u001a\u00020\u0007*\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t\u001a\u0014\u0010\n\u001a\u00020\u0003*\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t\u001a\n\u0010\u000b\u001a\u00020\u0003*\u00020\u0007\u001a\n\u0010\f\u001a\u00020\u0007*\u00020\u0003\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"URL_SAFE_AND_NO_WRAP", "", "toByteString", "Lcom/google/protobuf/ByteString;", "Ljava/util/UUID;", "toUUID", "toBase64", "", "urlSafe", "", "fromBase64", "toISO8859ByteString", "toISO8859String", "unity-ads_defaultRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ProtobufExtensionsKt {
    private static final int URL_SAFE_AND_NO_WRAP = 10;

    @NotNull
    public static final ByteString fromBase64(@NotNull String r3, boolean r4) {
        Intrinsics.h(r3, "<this>");
        if (r4 == false) goto L5;
        int r5 = 10;
    L6:
        ByteString r6 = ByteString.copyFrom(Base64.decode(r3, r5));
        Intrinsics.g(r6, "copyFrom(...)");
        return r6;
    L5:
        r5 = 2;
        goto L6
    }

    public static /* synthetic */ ByteString fromBase64$default(String r3, boolean r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r4 = false;
    L6:
        return fromBase64(r3, r4);
    }

    @NotNull
    public static final String toBase64(@NotNull ByteString r3, boolean r4) {
        Intrinsics.h(r3, "<this>");
        if (r4 == false) goto L5;
        int r5 = 10;
    L6:
        String r6 = Base64.encodeToString(r3.toByteArray(), r5);
        Intrinsics.g(r6, "encodeToString(...)");
        return r6;
    L5:
        r5 = 2;
        goto L6
    }

    public static /* synthetic */ String toBase64$default(ByteString r3, boolean r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r4 = false;
    L6:
        return toBase64(r3, r4);
    }

    @NotNull
    public static final ByteString toByteString(@NotNull UUID r3) {
        Intrinsics.h(r3, "<this>");
        ByteString r4 = ByteString.copyFrom(ByteBuffer.wrap(new byte[16]).order(ByteOrder.BIG_ENDIAN).putLong(r3.getMostSignificantBits()).putLong(r3.getLeastSignificantBits()).array());
        Intrinsics.g(r4, "copyFrom(...)");
        return r4;
    }

    @NotNull
    public static final ByteString toISO8859ByteString(@NotNull String r3) {
        Intrinsics.h(r3, "<this>");
        byte[] r4 = r3.getBytes(Charsets.f90877g);
        Intrinsics.g(r4, "getBytes(...)");
        ByteString r5 = ByteString.copyFrom(r4);
        Intrinsics.g(r5, "copyFrom(...)");
        return r5;
    }

    @NotNull
    public static final String toISO8859String(@NotNull ByteString r3) {
        Intrinsics.h(r3, "<this>");
        String r4 = r3.toString(Charsets.f90877g);
        Intrinsics.g(r4, "toString(...)");
        return r4;
    }

    @NotNull
    public static final UUID toUUID(@NotNull ByteString r5) {
        Intrinsics.h(r5, "<this>");
        ByteBuffer r3 = r5.asReadOnlyByteBuffer();
        Intrinsics.g(r3, "asReadOnlyByteBuffer(...)");
        if (r3.remaining() != 36) goto L7;
        UUID r6 = UUID.fromString(r5.toStringUtf8());
        Intrinsics.g(r6, "fromString(...)");
        return r6;
    L7:
        if (r3.remaining() != 16) goto L11;
        return new UUID(r3.getLong(), r3.getLong());
    L11:
        throw new IllegalArgumentException("Expected 16 byte ByteString or UUID string");
    }
}
