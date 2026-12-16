package kotlin.uuid;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.HexExtensionsKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0010\t\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u001a3\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003H\u0001¢\u0006\u0004\b\b\u0010\t\u001a\u001b\u0010\f\u001a\u00020\u0007*\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\nH\u0001¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0017\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\nH\u0001¢\u0006\u0004\b\u0013\u0010\u0011\u001a\u001b\u0010\u0015\u001a\u00020\n*\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"", "", "dst", "", "dstOffset", "startIndex", "endIndex", "", "g", "(J[BIII)V", "", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "f", "(Ljava/lang/String;I)V", "hexDashString", "Lkotlin/uuid/Uuid;", "j", "(Ljava/lang/String;)Lkotlin/uuid/Uuid;", "hexString", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "maxLength", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;I)Ljava/lang/String;", "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/uuid/UuidKt")
@SourceDebugExtension
class UuidKt__UuidKt extends UuidKt__UuidJVMKt {
    public static final /* synthetic */ String e(String r3, int r4) {
        return h(r3, r4);
    }

    public static final void f(String r3, int r4) {
        Intrinsics.h(r3, "<this>");
        if (r3.charAt(r4) != '-') goto L6;
        return;
    L6:
        throw new IllegalArgumentException(("Expected '-' (hyphen) at index " + r4 + ", but was '" + r3.charAt(r4) + '\'').toString());
    }

    public static final void g(long r4, byte[] r6, int r7, int r8, int r9) {
        Intrinsics.h(r6, "dst");
        int r10 = 7 - r8;
        int r11 = 8 - r9;
        if (r11 > r10) goto L7;
    L4:
        int r3 = HexExtensionsKt.d()[(int) ((r4 >> (r10 << 3)) & 255)];
        int r5 = r7 + 1;
        r6[r7] = (byte) (r3 >> 8);
        r7 = r7 + 2;
        r6[r5] = (byte) r3;
        if (r10 == r11) goto L9;
        r10 = r10 - 1;
        goto L4
    L9:
        return;
    }

    private static final String h(String r3, int r4) {
        if (r3.length() > r4) goto L5;
        return r3;
    L5:
        StringBuilder r5 = new StringBuilder();
        Intrinsics.f(r3, "null cannot be cast to non-null type java.lang.String");
        String r6 = r3.substring(0, r4);
        Intrinsics.g(r6, "substring(...)");
        r5.append(r6);
        r5.append("...");
        return r5.toString();
    }

    public static final Uuid i(String r10) {
        Intrinsics.h(r10, "hexString");
        long r3 = HexExtensionsKt.f(r10, 0, 16, null, 4, null);
        long r4 = HexExtensionsKt.f(r10, 16, 32, null, 4, null);
        return Uuid.f91044c.a(r3, r4);
    }

    public static final Uuid j(String r14) {
        Intrinsics.h(r14, "hexDashString");
        long r3 = HexExtensionsKt.f(r14, 0, 8, null, 4, null);
        f(r14, 8);
        long r4 = HexExtensionsKt.f(r14, 9, 13, null, 4, null);
        f(r14, 13);
        long r10 = HexExtensionsKt.f(r14, 14, 18, null, 4, null);
        f(r14, 18);
        long r12 = HexExtensionsKt.f(r14, 19, 23, null, 4, null);
        f(r14, 23);
        long r5 = r4 << 16;
        long r6 = (r5 | (r3 << 32)) | r10;
        long r7 = r12 << 48;
        long r8 = r7 | HexExtensionsKt.f(r14, 24, 36, null, 4, null);
        return Uuid.f91044c.a(r6, r8);
    }
}
