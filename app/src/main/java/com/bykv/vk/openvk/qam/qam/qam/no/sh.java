package com.bykv.vk.openvk.qam.qam.qam.no;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.os.Build;
import androidx.media3.exoplayer.mediacodec.a0;
import androidx.media3.muxer.WebmConstants;
import java.io.File;
import java.io.FileInputStream;
import java.lang.reflect.Field;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONArray;
import tv.danmaku.ijk.media.player.misc.IMediaFormat;

/* JADX INFO: loaded from: classes2.dex */
public class sh {
    public static int a(File r20) {
        if (r20 != null) goto L5;
    L58:
        return -1;
    L5:
        if (r20.exists() == false) goto L58;
        long r5 = r20.length();
        long r7 = 0;
        if (r5 > 0) goto L10;
        return -1;
    L10:
        FileInputStream r10 = null;
        FileInputStream r11 = new FileInputStream(r20);     // Catch: Throwable -> L41 Exception -> L43
        int r3 = 8;
        byte[] r12 = new byte[8];     // Catch: Throwable -> L25 Exception -> L27
        long r13 = 0;
    L14:
        if (r11.read(r12) != r3) goto L35;
        int r21 = r3;
        long r18 = r7;
        long r8 = ((((((long) r12[1]) & 255) << 16) | ((((long) r12[0]) & 255) << 24)) | ((((long) r12[2]) & 255) << r21)) | (((long) r12[3]) & 255);     // Catch: Throwable -> L25 Exception -> L27
        if (r12[4] == 109) goto L19;
    L29:
        long r14 = r8 - 8;     // Catch: Throwable -> L25 Exception -> L27
        if (r14 <= r18) goto L34;
        if (r11.skip(r14) < r14) goto L35;
    L34:
        r13 = r13 + r8;
        r3 = r21;
        r7 = r18;
        goto L14
    L19:
        if (r12[5] != 111) goto L29;
        if (r12[6] != 111) goto L29;
        if (r12[7] != 118) goto L29;
    L35:
        int r4 = (int) ((r13 * 100.0f) / r5);
        r11.close();     // Catch: Exception -> L38
        return r4;
    L38:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOUE7Un0pRD204=", "becpkAyYbMSPTtJomBis", "XOs5uDPoT86MT/pSgweCJ0PeIoYKqGDIjg==", 148);
        return r4;
    L27:
        e = e;
        r10 = r11;
    L45:
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOUE7Un0pRD204=", "becpkAyYbMSPTtJomBis", "XOs5uDPoT86MT/pSgweCJ0PeIoYKqGDIjg==", 139);     // Catch: Throwable -> L41
        if (r10 != null) goto L65;
    L51:
        return -1;
    L65:
        r10.close();     // Catch: Exception -> L49
    L49:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOUE7Un0pRD204=", "becpkAyYbMSPTtJomBis", "XOs5uDPoT86MT/pSgweCJ0PeIoYKqGDIjg==", 148);
    L25:
        th = move-exception;
        Throwable r6 = th;
        r10 = r11;
    L52:
        if (r10 == null) goto L74;
        r10.close();     // Catch: Exception -> L55
        throw r6;
    L55:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOUE7Un0pRD204=", "becpkAyYbMSPTtJomBis", "XOs5uDPoT86MT/pSgweCJ0PeIoYKqGDIjg==", 148);
        throw r6;
    L74:
        throw r6;
    L41:
        th = move-exception;
        r6 = th;
    L43:
        e = e;
        goto L45
    }

    public static int b(String r6) {
        MediaExtractor r3 = null;
        MediaExtractor r4 = new MediaExtractor();     // Catch: Throwable -> L22
        r4.setDataSource(r6);     // Catch: Throwable -> L13
        int r7 = r4.getTrackCount();     // Catch: Throwable -> L13
        int r5 = 0;
    L5:
        if (r5 >= r7) goto L21;
        MediaFormat r8 = r4.getTrackFormat(r5);     // Catch: Throwable -> L13
        String r9 = r8.getString(IMediaFormat.KEY_MIME);     // Catch: Throwable -> L13
        if (r9 == null) goto L20;
        if ("video/avc".equals(r9) == true) goto L16;
        if ("video/hevc".equals(r9) == false) goto L20;
    L16:
        if (r8.containsKey("level") == false) goto L20;
        int r10 = r8.getInteger("level");     // Catch: Throwable -> L13
        r4.release();
        return r10;
    L20:
        r5 = r5 + 1;
        goto L5
    L21:
        r4.release();
        return -1;
    L13:
        th = th;
        r3 = r4;
    L23:
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOUE7Un0pRD204=", "becpkAyYbMSPTtJomBis", "XOs5uDPoRcKWT9s=", WebmConstants.MkvEbmlElement.CUE_TIME);
        if (r3 == null) goto L38;
        r3.release();
        return -1;
    L38:
        return -1;
    L22:
        th = th;
        goto L23
    }

    private static String c(int r8) {
        Field[] r3 = MediaCodecInfo.CodecProfileLevel.class.getFields();
        int r4 = r3.length;
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L16;
        Field r6 = r3[r5];
        String r7 = r6.getName();
        if (r6.getType() != Integer.TYPE) goto L14;
        if (r7.contains("HEVC") == false) goto L14;
        if (r6.getInt(null) != r8) goto L14;
        return r7;
    L12:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOUE7Un0pRD204=", "becpkAyYbMSPTtJomBis", "XOs5vSaKSuuFXNJRohCtLQ==", 83);
    L14:
        r5 = r5 + 1;
        goto L3
    L16:
        return String.valueOf(r8);
    }

    public static JSONArray d() {
        HashSet r3 = new HashSet();
        MediaCodecInfo[] r4 = new MediaCodecList(1).getCodecInfos();
        int r5 = r4.length;
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L21;
        MediaCodecInfo r7 = r4[r6];
        if (r7.isEncoder() == true) goto L20;
        if (Build.VERSION.SDK_INT >= 29) goto L9;
    L10:
        String[] r8 = r7.getSupportedTypes();
        int r9 = r8.length;
        int r10 = 0;
    L11:
        if (r10 >= r9) goto L20;
        if (r8[r10].equals("video/hevc") == false) goto L19;
        MediaCodecInfo.CodecCapabilities r11 = r7.getCapabilitiesForType("video/hevc");
        if (r11 == null) goto L19;
        MediaCodecInfo.CodecProfileLevel[] r12 = r11.profileLevels;
        int r13 = r12.length;
        int r14 = 0;
    L17:
        if (r14 >= r13) goto L19;
        r3.add(c(r12[r14].level));
        r14 = r14 + 1;
    L19:
        r10 = r10 + 1;
        goto L11
    L9:
        if (a0.a(r7) == false) goto L10;
    L20:
        r6 = r6 + 1;
        goto L3
    L21:
        JSONArray r15 = new JSONArray();
        Iterator r16 = r3.iterator();
    L23:
        if (r16.hasNext() == false) goto L25;
        r15.put((String) r16.next());
        goto L23
    L25:
        return r15;
    }
}
