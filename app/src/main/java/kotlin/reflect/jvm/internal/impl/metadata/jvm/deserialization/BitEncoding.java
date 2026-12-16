package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import com.inmobi.media.core.config.models.AdConfig;

/* JADX INFO: loaded from: classes7.dex */
public class BitEncoding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final boolean f89256a = false;

    static {
        String r3 = System.getProperty("kotlin.jvm.serialization.use8to7");     // Catch: SecurityException -> L4
    L5:
        f89256a = "true".equals(r3);
        return;
    L4:
        r3 = null;
        goto L5
    }

    private static /* synthetic */ void a(int r19) {
        if (r19 == 1) goto L11;
        if (r19 == 3) goto L11;
        if (r19 == 6) goto L11;
        if (r19 == 8) goto L11;
        if (r19 == 10) goto L11;
        if (r19 == 12) goto L11;
        if (r19 == 14) goto L11;
        String r8 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
    L13:
        if (r19 == 1) goto L21;
        if (r19 == 3) goto L21;
        if (r19 == 6) goto L21;
        if (r19 == 8) goto L21;
        if (r19 == 10) goto L21;
        if (r19 == 12) goto L21;
        if (r19 == 14) goto L21;
        int r10 = 3;
    L22:
        Object[] r11 = new Object[r10];
        if (r19 == 1) goto L31;
        if (r19 == 3) goto L31;
        if (r19 == 6) goto L31;
        if (r19 == 8) goto L31;
        if (r19 == 10) goto L31;
        if (r19 == 12) goto L31;
        if (r19 == 14) goto L31;
        r11[0] = "data";
    L33:
        if (r19 == 1) goto L47;
        if (r19 == 3) goto L46;
        if (r19 == 6) goto L45;
        if (r19 == 8) goto L44;
        if (r19 == 10) goto L43;
        if (r19 == 12) goto L42;
        if (r19 == 14) goto L41;
        r11[1] = "kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/BitEncoding";
    L48:
        switch(r19) {
            case 1: goto L57;
            case 2: goto L56;
            case 3: goto L57;
            case 4: goto L55;
            case 5: goto L54;
            case 6: goto L57;
            case 7: goto L53;
            case 8: goto L57;
            case 9: goto L52;
            case 10: goto L57;
            case 11: goto L51;
            case 12: goto L57;
            case 13: goto L50;
            case 14: goto L57;
            default: goto L49;
        };
    L49:
        r11[2] = "encodeBytes";
        goto L57
    L50:
        r11[2] = "decode7to8";
        goto L57
    L51:
        r11[2] = "combineStringArrayIntoBytes";
        goto L57
    L52:
        r11[2] = "dropMarker";
        goto L57
    L53:
        r11[2] = "decodeBytes";
        goto L57
    L54:
        r11[2] = "splitBytesToStringArray";
        goto L57
    L55:
        r11[2] = "addModuloByte";
        goto L57
    L56:
        r11[2] = "encode8to7";
    L57:
        String r9 = String.format(r8, r11);
        if (r19 == 1) goto L67;
        if (r19 == 3) goto L67;
        if (r19 == 6) goto L67;
        if (r19 == 8) goto L67;
        if (r19 == 10) goto L67;
        if (r19 == 12) goto L67;
        if (r19 == 14) goto L67;
        throw new IllegalArgumentException(r9);
    L67:
        throw new IllegalStateException(r9);
    L41:
        r11[1] = "decode7to8";
        goto L48
    L42:
        r11[1] = "combineStringArrayIntoBytes";
        goto L48
    L43:
        r11[1] = "dropMarker";
        goto L48
    L44:
        r11[1] = "decodeBytes";
        goto L48
    L45:
        r11[1] = "splitBytesToStringArray";
        goto L48
    L46:
        r11[1] = "encode8to7";
        goto L48
    L47:
        r11[1] = "encodeBytes";
    L31:
        r11[0] = "kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/BitEncoding";
    L21:
        r10 = 2;
    L11:
        r8 = "@NotNull method %s.%s must not return null";
        goto L13
    }

    private static void b(byte[] r3, int r4) {
        if (r3 != null) goto L4;
        a(4);
    L4:
        int r5 = r3.length;
        int r6 = 0;
    L5:
        if (r6 >= r5) goto L7;
        r3[r6] = (byte) ((r3[r6] + r4) & 127);
        r6 = r6 + 1;
        goto L5
    }

    private static byte[] c(String[] r10) {
        if (r10 != null) goto L4;
        a(11);
    L4:
        int r3 = r10.length;
        int r4 = 0;
        int r5 = 0;
    L5:
        if (r4 >= r3) goto L7;
        r5 = r5 + r10[r4].length();
        r4 = r4 + 1;
        goto L5
    L7:
        byte[] r6 = new byte[r5];
        int r7 = r10.length;
        int r8 = 0;
        int r9 = 0;
    L8:
        if (r8 >= r7) goto L13;
        String r11 = r10[r8];
        int r12 = r11.length();
        int r13 = 0;
    L10:
        if (r13 >= r12) goto L12;
        r6[r9] = (byte) r11.charAt(r13);
        r13 = r13 + 1;
        r9 = r9 + 1;
        goto L10
    L12:
        r8 = r8 + 1;
        goto L8
    L13:
        return r6;
    }

    private static byte[] d(byte[] r12) {
        if (r12 != null) goto L4;
        a(13);
    L4:
        int r3 = (r12.length * 7) / 8;
        byte[] r4 = new byte[r3];
        int r5 = 0;
        int r6 = 0;
        int r7 = 0;
    L5:
        if (r5 >= r3) goto L11;
        int r8 = r6 + 1;
        int r9 = r7 + 1;
        r4[r5] = (byte) (((r12[r6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >>> r7) + ((r12[r8] & ((1 << r9) - 1)) << (7 - r7)));
        if (r7 != 6) goto L9;
        r6 = r6 + 2;
        r7 = 0;
    L10:
        r5 = r5 + 1;
        goto L5
    L9:
        r6 = r8;
        r7 = r9;
        goto L10
    L11:
        return r4;
    }

    public static byte[] e(String[] r3) {
        if (r3 != null) goto L5;
        a(7);
    L5:
        if (r3.length > 0) goto L7;
    L17:
        byte[] r4 = c(r3);
        b(r4, 127);
        return d(r4);
    L7:
        if (r3[0].isEmpty() == true) goto L17;
        char r5 = r3[0].charAt(0);
        if (r5 != 0) goto L15;
        byte[] r6 = UtfEncodingKt.a(f(r3));
        if (r6 != null) goto L13;
        a(8);
    L13:
        return r6;
    L15:
        if (r5 != 65535) goto L17;
        r3 = f(r3);
        goto L17
    }

    private static String[] f(String[] r3) {
        if (r3 != null) goto L4;
        a(9);
    L4:
        String[] r4 = (String[]) r3.clone();
        r4[0] = r4[0].substring(1);
        return r4;
    }
}
