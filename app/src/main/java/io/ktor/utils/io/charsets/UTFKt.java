package io.ktor.utils.io.charsets;

import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.muxer.MuxerUtil;
import com.inmobi.media.core.config.models.AdConfig;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.nio.ByteBuffer;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0019\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0003\u001a\u001f\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a-\u0010\u000b\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\n\u001a\u00020\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a+\u0010\r\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\r\u0010\f\u001a+\u0010\u000e\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u000e\u0010\f\u001a\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0017\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0014\u0010\u0012\u001a\u0017\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0017\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0017\u0010\u0016\u001a'\u0010\u001a\u001a\u00020\u00192\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0017\u0010!\u001a\u00020\u001d2\u0006\u0010\r\u001a\u00020 H\u0002¢\u0006\u0004\b!\u0010\"¨\u0006#"}, d2 = {"", "numberOfChars", "requireBytes", "", "d", "(II)J", "Ljava/nio/ByteBuffer;", "", "out", "offset", "length", "a", "(Ljava/nio/ByteBuffer;[CII)J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "cp", "", "g", "(I)Z", "codePoint", CmcdData.STREAMING_FORMAT_HLS, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(I)I", "e", "arrayLength", "", "f", "(III)Ljava/lang/Throwable;", "value", "", "j", "(I)Ljava/lang/Void;", "", CampaignEx.JSON_KEY_AD_K, "(B)Ljava/lang/Void;", "ktor-io"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class UTFKt {
    public static final long a(ByteBuffer r3, char[] r4, int r5, int r6) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "out");
        if (r3.hasArray() == false) goto L7;
        return b(r3, r4, r5, r6);
    L7:
        return c(r3, r4, r5, r6);
    }

    private static final long b(ByteBuffer r16, char[] r17, int r18, int r19) {
        byte[] r4 = r16.array();
        int r5 = r16.arrayOffset() + r16.position();
        int r6 = r16.remaining() + r5;
        if (r5 > r6) goto L128;
        if (r6 > r4.length) goto L126;
        int r7 = r18 + r19;
        if (r7 > r17.length) goto L124;
        int r8 = r18;
        boolean r9 = false;
    L10:
        if (r5 >= r6) goto L105;
        if (r8 >= r7) goto L105;
        int r14 = r5 + 1;
        byte r15 = r4[r5];
        if (r15 >= 0) goto L14;
        if ((r15 & 224) != 192) goto L44;
        if (r14 >= r6) goto L30;
        int r3 = r5 + 2;
        char r12 = (char) ((r4[r14] & 63) | ((r15 & 31) << 6));
        if (r12 != '\r') goto L34;
        r9 = true;
        boolean r13 = true;
    L40:
        if (r13 == false) goto L41;
        r17[r8] = r12;
        r8 = r8 + 1;
        r5 = r3;
        goto L10
    L41:
        r16.position(r5 - r16.arrayOffset());
        long r10 = d(r8 - r18, -1);
    L106:
        int r11 = (int) (MuxerUtil.UNSIGNED_INT_MAX_VALUE & r10);
        if (r11 != (-1)) goto L118;
        int r20 = (int) (r10 >> 32);
        if (r9 == true) goto L111;
        r16.position(r16.position() + 1);
        if (r20 <= 0) goto L122;
        int r21 = r20 - 1;
        if (r17[r21] != '\r') goto L122;
        return d(r21, -1);
    L122:
        return r10;
    L111:
        return d(r20 - 1, -1);
    L118:
        if (r11 != 0) goto L122;
        if (r9 == false) goto L122;
        int r22 = (int) (r10 >> 32);
        r16.position(r16.position() - 1);
        return d(r22 - 1, 2);
    L34:
        if (r12 != '\n') goto L37;
        r9 = false;
    L36:
        r13 = false;
        goto L40
    L37:
        if (r9 == true) goto L36;
        r13 = true;
        goto L40
    L30:
        r16.position(r5 - r16.arrayOffset());
        r10 = d(r8 - r18, 2);
        goto L106
    L44:
        if ((r15 & 240) != 224) goto L69;
        if ((r6 - r14) < 2) goto L47;
        byte r110 = r4[r14];
        int r111 = r5 + 3;
        int r112 = r15 & 15;
        int r23 = r4[r5 + 2] & 63;
        int r24 = r23 | (((r110 & 63) << 6) | (r112 << 12));
        if (r112 != 0) goto L51;
    L55:
        char r25 = (char) r24;
        if (r25 != '\r') goto L59;
        r9 = true;
        boolean r113 = true;
    L65:
        if (r113 == false) goto L66;
        r17[r8] = r25;
        r8 = r8 + 1;
        r5 = r111;
        goto L10
    L66:
        r16.position((r5 - 1) - r16.arrayOffset());
        r10 = d(r8 - r18, -1);
        goto L106
    L59:
        if (r25 != '\n') goto L62;
        r9 = false;
    L61:
        r113 = false;
        goto L65
    L62:
        if (r9 == true) goto L61;
        r113 = true;
        goto L65
    L51:
        if (g(r24) == true) goto L55;
        j(r24);
        throw new KotlinNothingValueException();
    L47:
        r16.position(r5 - r16.arrayOffset());
        r10 = d(r8 - r18, 3);
        goto L106
    L69:
        if ((r15 & 248) != 240) goto L103;
        if ((r6 - r14) < 3) goto L72;
        byte r114 = r4[r14];
        r14 = r5 + 4;
        int r26 = (r4[r5 + 2] & 63) << 6;
        int r27 = (r26 | (((r114 & 63) << 12) | ((r15 & 7) << 18))) | (r4[r5 + 3] & 63);
        if (h(r27) == false) goto L101;
        if ((r7 - r8) < 2) goto L100;
        char r115 = (char) e(r27);
        char r28 = (char) i(r27);
        if (r115 != '\r') goto L80;
        r9 = true;
        boolean r116 = true;
        char r117 = '\n';
    L87:
        if (r116 == false) goto L99;
        if (r28 != '\r') goto L90;
        r9 = true;
        boolean r118 = true;
    L96:
        if (r118 == false) goto L99;
        int r29 = r8 + 1;
        r17[r8] = r115;
        r8 = r8 + 2;
        r17[r29] = r28;
    L26:
        r5 = r14;
        goto L10
    L90:
        if (r28 != r117) goto L93;
        r9 = false;
    L92:
        r118 = false;
        goto L96
    L93:
        if (r9 == true) goto L92;
        r118 = true;
    L99:
        r16.position(r5 - r16.arrayOffset());
        r10 = d(r8 - r18, -1);
        goto L106
    L80:
        r117 = '\n';
        if (r115 != '\n') goto L84;
        r9 = false;
    L83:
        r116 = false;
        goto L87
    L84:
        if (r9 == true) goto L83;
        r116 = true;
        goto L87
    L100:
        r16.position(r5 - r16.arrayOffset());
        r10 = d(r8 - r18, 0);
        goto L106
    L101:
        j(r27);
        throw new KotlinNothingValueException();
    L72:
        r16.position(r5 - r16.arrayOffset());
        r10 = d(r8 - r18, 4);
        goto L106
    L103:
        k(r15);
        throw new KotlinNothingValueException();
    L14:
        char r119 = (char) r15;
        if (r119 != '\r') goto L17;
        r9 = true;
        boolean r120 = true;
    L23:
        if (r120 == false) goto L24;
        r17[r8] = r119;
        r8 = r8 + 1;
        goto L26
    L24:
        r16.position(r5 - r16.arrayOffset());
        r10 = d(r8 - r18, -1);
        goto L106
    L17:
        if (r119 != '\n') goto L20;
        r9 = false;
    L19:
        r120 = false;
        goto L23
    L20:
        if (r9 == true) goto L19;
        r120 = true;
    L105:
        r16.position(r5 - r16.arrayOffset());
        r10 = d(r8 - r18, 0);
        goto L106
    L124:
        throw f(r18, r19, r17.length);
    L126:
        throw new IllegalArgumentException("Failed requirement.");
    L128:
        throw new IllegalArgumentException("Failed requirement.");
    }

    private static final long c(ByteBuffer r17, char[] r18, int r19, int r20) {
        int r4 = r19 + r20;
        if (r4 > r18.length) goto L119;
        int r5 = r19;
        boolean r6 = false;
    L6:
        if (r17.hasRemaining() == false) goto L100;
        if (r5 >= r4) goto L100;
        byte r7 = r17.get();
        if (r7 >= 0) goto L10;
        if ((r7 & 224) == 192) goto L26;
        if ((r7 & 240) == 224) goto L43;
        if ((r7 & 248) != 240) goto L98;
        if (r17.remaining() < 3) goto L68;
        int r8 = ((((r7 & 7) << 18) | ((r17.get() & 63) << 12)) | ((r17.get() & 63) << 6)) | (r17.get() & 63);
        if (h(r8) == false) goto L96;
        if ((r4 - r5) < 2) goto L95;
        char r13 = (char) e(r8);
        char r9 = (char) i(r8);
        if (r13 != '\r') goto L77;
        r6 = true;
    L76:
        boolean r15 = r6;
    L82:
        if (r15 == false) goto L94;
        if (r9 != '\r') goto L86;
        r6 = true;
    L85:
        boolean r12 = r6;
    L91:
        if (r12 == false) goto L94;
        int r10 = r5 + 1;
        r18[r5] = r13;
        r5 = r5 + 2;
        r18[r10] = r9;
        goto L6
    L86:
        if (r9 != '\n') goto L88;
        r6 = false;
        goto L85
    L88:
        if (r6 == false) goto L90;
        r12 = false;
        goto L91
    L90:
        r12 = true;
    L94:
        r17.position(r17.position() - 4);
        long r3 = d(r5 - r19, -1);
    L101:
        int r11 = (int) (MuxerUtil.UNSIGNED_INT_MAX_VALUE & r3);
        if (r11 != (-1)) goto L113;
        int r14 = (int) (r3 >> 32);
        if (r6 == true) goto L106;
        r17.position(r17.position() + 1);
        if (r14 <= 0) goto L117;
        int r16 = r14 - 1;
        if (r18[r16] != '\r') goto L117;
        return d(r16, -1);
    L117:
        return r3;
    L106:
        return d(r14 - 1, -1);
    L113:
        if (r11 != 0) goto L117;
        if (r6 == false) goto L117;
        int r21 = (int) (r3 >> 32);
        r17.position(r17.position() - 1);
        return d(r21 - 1, 2);
    L77:
        if (r13 != '\n') goto L79;
        r6 = false;
        goto L76
    L79:
        if (r6 == false) goto L81;
        r15 = false;
        goto L82
    L81:
        r15 = true;
        goto L82
    L95:
        r17.position(r17.position() - 4);
        r3 = d(r5 - r19, 0);
        goto L101
    L96:
        j(r8);
        throw new KotlinNothingValueException();
    L68:
        r17.position(r17.position() - 1);
        r3 = d(r5 - r19, 4);
        goto L101
    L98:
        k(r7);
        throw new KotlinNothingValueException();
    L43:
        if (r17.remaining() < 2) goto L44;
        int r22 = r7 & 15;
        int r110 = ((r22 << 12) | ((r17.get() & 63) << 6)) | (r17.get() & 63);
        if (r22 != 0) goto L48;
    L52:
        char r23 = (char) r110;
        if (r23 != '\r') goto L56;
        r6 = true;
    L55:
        boolean r111 = r6;
    L61:
        if (r111 == false) goto L62;
        int r24 = r5 + 1;
        r18[r5] = r23;
    L22:
        r5 = r24;
        goto L6
    L62:
        r17.position(r17.position() - 3);
        r3 = d(r5 - r19, -1);
        goto L101
    L56:
        if (r23 != '\n') goto L58;
        r6 = false;
        goto L55
    L58:
        if (r6 == false) goto L60;
        r111 = false;
        goto L61
    L60:
        r111 = true;
        goto L61
    L48:
        if (g(r110) == true) goto L52;
        j(r110);
        throw new KotlinNothingValueException();
    L44:
        r17.position(r17.position() - 1);
        r3 = d(r5 - r19, 3);
        goto L101
    L26:
        if (r17.hasRemaining() == false) goto L27;
        char r25 = (char) (((r7 & 31) << 6) | (r17.get() & 63));
        if (r25 != '\r') goto L32;
        r6 = true;
    L31:
        boolean r112 = r6;
    L37:
        if (r112 == false) goto L38;
        r24 = r5 + 1;
        r18[r5] = r25;
        goto L22
    L38:
        r17.position(r17.position() - 2);
        r3 = d(r5 - r19, -1);
        goto L101
    L32:
        if (r25 != '\n') goto L34;
        r6 = false;
        goto L31
    L34:
        if (r6 == false) goto L36;
        r112 = false;
        goto L37
    L36:
        r112 = true;
        goto L37
    L27:
        r17.position(r17.position() - 1);
        r3 = d(r5 - r19, 2);
        goto L101
    L10:
        char r26 = (char) r7;
        if (r26 != '\r') goto L14;
        r6 = true;
    L13:
        boolean r113 = r6;
    L19:
        if (r113 == false) goto L20;
        r24 = r5 + 1;
        r18[r5] = r26;
        goto L22
    L20:
        r17.position(r17.position() - 1);
        r3 = d(r5 - r19, -1);
        goto L101
    L14:
        if (r26 != '\n') goto L16;
        r6 = false;
        goto L13
    L16:
        if (r6 == false) goto L18;
        r113 = false;
        goto L19
    L18:
        r113 = true;
    L100:
        r3 = d(r5 - r19, 0);
        goto L101
    L119:
        throw f(r19, r20, r18.length);
    }

    public static final long d(int r4, int r5) {
        long r3 = ((long) r4) << 32;
        return (((long) r5) & MuxerUtil.UNSIGNED_INT_MAX_VALUE) | r3;
    }

    private static final int e(int r3) {
        return (r3 >>> 10) + 55232;
    }

    private static final Throwable f(int r3, int r4, int r5) {
        return new IndexOutOfBoundsException(r3 + " (offset) + " + r4 + " (length) > " + r5 + " (array.length)");
    }

    private static final boolean g(int r3) {
        if ((r3 >>> 16) != 0) goto L6;
        return true;
    L6:
        return false;
    }

    private static final boolean h(int r3) {
        if (r3 > 1114111) goto L6;
        return true;
    L6:
        return false;
    }

    private static final int i(int r3) {
        return (r3 & AnalyticsListener.EVENT_DRM_KEYS_LOADED) + 56320;
    }

    private static final Void j(int r3) {
        throw new IllegalArgumentException("Malformed code-point " + Integer.toHexString(r3) + " found");
    }

    private static final Void k(byte r4) {
        StringBuilder r3 = new StringBuilder();
        r3.append("Unsupported byte code, first byte is 0x");
        String r5 = Integer.toString(r4 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED, CharsKt.a(16));
        Intrinsics.g(r5, "toString(this, checkRadix(radix))");
        r3.append(kotlin.text.StringsKt.G0(r5, 2, '0'));
        throw new IllegalStateException(r3.toString().toString());
    }
}
