package com.facebook.ads.redexgen.X;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import androidx.media3.muxer.WebmConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class NF {
    public static byte[] A00;
    public static String[] A01;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static int A00(SQLiteDatabase r9, int r10, String r11) throws NC {
        /*  JADX ERROR: Simple mode code generation failed
            java.lang.IndexOutOfBoundsException: Index 0 out of bounds for length 0
            	at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
            	at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
            	at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
            	at java.base/java.util.Objects.checkIndex(Objects.java:385)
            	at java.base/java.util.ArrayList.get(ArrayList.java:427)
            	at jadx.core.codegen.MethodGen.generateSimpleCode(MethodGen.java:354)
            	at jadx.core.codegen.MethodGen.addSimpleMethodCode(MethodGen.java:316)
            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:279)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
            */
        /*
            r2 = 159(0x9f, float:2.23E-43)
            r1 = 17
            r0 = 85
            java.lang.String r0 = A01(r2, r1, r0)     // Catch: android.database.SQLException -> L65
            r4 = r9
            boolean r0 = com.facebook.ads.redexgen.X.N1.A19(r4, r0)     // Catch: android.database.SQLException -> L65
            r3 = -1
            if (r0 != 0) goto L13
            return r3
        L13:
            r2 = 159(0x9f, float:2.23E-43)
            r1 = 17
            r0 = 85
            java.lang.String r5 = A01(r2, r1, r0)     // Catch: android.database.SQLException -> L65
            r2 = 244(0xf4, float:3.42E-43)
            r1 = 7
            r0 = 108(0x6c, float:1.51E-43)
            java.lang.String r0 = A01(r2, r1, r0)     // Catch: android.database.SQLException -> L65
            java.lang.String[] r6 = new java.lang.String[]{r0}     // Catch: android.database.SQLException -> L65
            r2 = 183(0xb7, float:2.56E-43)
            r1 = 32
            r0 = 119(0x77, float:1.67E-43)
            java.lang.String r7 = A01(r2, r1, r0)     // Catch: android.database.SQLException -> L65
            java.lang.String[] r8 = A05(r10, r11)     // Catch: android.database.SQLException -> L65
            r9 = 0
            r10 = 0
            r11 = 0
            android.database.Cursor r2 = r4.query(r5, r6, r7, r8, r9, r10, r11)     // Catch: android.database.SQLException -> L65
            int r0 = r2.getCount()     // Catch: java.lang.Throwable -> L59
            if (r0 != 0) goto L4b
            if (r2 == 0) goto L4a
            r2.close()     // Catch: android.database.SQLException -> L65
        L4a:
            return r3
        L4b:
            r2.moveToNext()     // Catch: java.lang.Throwable -> L59
            r0 = 0
            int r0 = r2.getInt(r0)     // Catch: java.lang.Throwable -> L59
            if (r2 == 0) goto L58
            r2.close()     // Catch: android.database.SQLException -> L65
        L58:
            return r0
        L59:
            r1 = move-exception
            if (r2 == 0) goto L64
            r2.close()     // Catch: java.lang.Throwable -> L60
            goto L64
        L60:
            r0 = move-exception
            r1.addSuppressed(r0)     // Catch: android.database.SQLException -> L65
        L64:
            throw r1     // Catch: android.database.SQLException -> L65
        L65:
            r1 = move-exception
            com.facebook.ads.redexgen.X.NC r0 = new com.facebook.ads.redexgen.X.NC
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.NF.A00(android.database.sqlite.SQLiteDatabase, int, java.lang.String):int");
    }

    public static String A01(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A00, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        String[] r9 = A01;
        if (r9[1].length() != r9[0].length()) goto L6;
        String[] r10 = A01;
        r10[7] = "K3mSfW6ZaDJyERBWeusPDDDtkHvUypbC";
        r10[2] = "QT09LhxLn0O919cOkmk7SYqwUT8kyBfb";
        if (r7 >= r8) goto L11;
        r3[r7] = (byte) ((r3[r7] - r6) - 83);
        r7 = r7 + 1;
        goto L3
    L11:
        return new String(r3);
    L6:
        throw new RuntimeException();
    }

    public static void A02() {
        A00 = new byte[]{-17, -2, -15, -19, 0, -15, -52, 0, -19, -18, -8, -15, -52, -11, -14, -52, -6, -5, 0, -52, -15, 4, -11, -1, 0, -1, -52, -15, 36, 27, -4, 24, 13, 37, 17, 30, 2, 17, 30, 31, 21, 27, 26, 31, -52, -44, 18, 17, 13, 32, 33, 30, 17, -52, -11, -6, 0, -15, -13, -15, -2, -52, -6, -5, 0, -52, -6, 1, -8, -8, -40, 21, 26, 31, 32, 13, 26, 15, 17, 11, 33, 21, 16, -52, 0, -15, 4, 0, -52, -6, -5, 0, -52, -6, 1, -8, -8, -40, 34, 17, 30, 31, 21, 27, 26, -52, -11, -6, 0, -15, -13, -15, -2, -52, -6, -5, 0, -52, -6, 1, -8, -8, -40, -4, -2, -11, -7, -19, -2, 5, -52, -9, -15, 5, -52, -44, 18, 17, 13, 32, 33, 30, 17, -40, -52, 21, 26, 31, 32, 13, 26, 15, 17, 11, 33, 21, 16, -43, -43, -19, 32, 23, -8, 20, 9, 33, 13, 26, -2, 13, 26, 27, 17, 23, 22, 27, 47, 46, 42, 61, 62, 59, 46, 48, 47, 43, 62, 63, 60, 47, -22, 7, -22, 9, -22, 11, 24, 14, -22, 51, 56, 61, 62, 43, 56, 45, 47, 41, 63, 51, 46, -22, 7, -22, 9, 46, 54, 54, 46, -11, 44, 63, 54, -11, 43, 40, 59, 40, 41, 40, 58, 44, 5, 10, 15, 16, -3, 10, -1, 1, -5, 17, 5, 0, 53, 36, 49, 50, 40, 46, 45};
    }

    static {
        A01 = new String[]{"KgCm6W2elLLZb0kLSCRIMIZIMt", "tzFwHHyrLqnIVhlBhrnLmq9jcs", "Dvwl2PDhKYSeIEHpVeewSiyXfi5uyeGS", "Z7ViszcMclBZj", "URVSwx4oRQjVAhuJ0fCKAaSmLbJJnkw4", "q2EatZWDXsw5ex2Swx", "YggFO2406BNuk7mxe4tC6dlSnrHv4h6h", "Jhqg7vWPGKpZ2KaSVA1BKgOLhaMAysK2"};
        A02();
        C1045Ku.A03(A01(215, 17, 116));
    }

    public static void A03(SQLiteDatabase r4, int r5, String r6) throws NC {
        String r3 = A01(WebmConstants.MkvEbmlElement.CHANNELS, 17, 85);
    L8:
        e = move-exception;
        throw new NC(e);
    L4:
        if (N1.A19(r4, r3) == true) goto L6;
        return;
    L6:
        r4.delete(r3, A01(WebmConstants.MkvEbmlElement.CUE_TRACK_POSITIONS, 32, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE), A05(r5, r6));     // Catch: SQLException -> L8
    }

    public static void A04(SQLiteDatabase r4, int r5, String r6, int r7) throws NC {
        r4.execSQL(A01(0, WebmConstants.MkvEbmlElement.CHANNELS, 89));     // Catch: SQLException -> L4
        ContentValues r3 = new ContentValues();     // Catch: SQLException -> L4
        r3.put(A01(WebmConstants.MkvEbmlElement.PIXEL_WIDTH, 7, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE), Integer.valueOf(r5));     // Catch: SQLException -> L4
        r3.put(A01(232, 12, 73), r6);     // Catch: SQLException -> L4
        r3.put(A01(IjkMediaMeta.FF_PROFILE_H264_HIGH_444_PREDICTIVE, 7, 108), Integer.valueOf(r7));     // Catch: SQLException -> L4
        r4.replaceOrThrow(A01(WebmConstants.MkvEbmlElement.CHANNELS, 17, 85), null, r3);     // Catch: SQLException -> L4
        return;
    L4:
        e = move-exception;
        throw new NC(e);
    }

    public static String[] A05(int r3, String r4) {
        return new String[]{Integer.toString(r3), r4};
    }
}
