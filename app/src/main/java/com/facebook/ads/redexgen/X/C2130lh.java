package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import androidx.mediarouter.media.MediaRouter;
import com.facebook.ads.internal.util.process.ProcessUtils;
import com.vungle.ads.internal.protos.Sdk;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.lh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2130lh {
    public static byte[] A00;
    public static String[] A01;
    public static final Object A02 = null;
    public static final String A03 = null;
    public static final Map<String, Integer> A04 = null;
    public static final Set<String> A05 = null;
    public static final AtomicInteger A06 = null;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 9 out of bounds for length 9
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static C2132lj A01(String r6, C2097lA r7, Map<String, String> r8) {
        C2132lj r5 = null;
        C2116lT r3 = new C2116lT(r6, r8, true);     // Catch: Exception -> L5
        r5 = new C2132lj(r7.A09().A01(), r7.A09().A02(), r3.A02());     // Catch: Exception -> L5
        A0C(r5, r7);     // Catch: Exception -> L5
        return r5;
    L8:
        return r5;
    }

    public static String A02(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static JSONArray A04(C2097lA r10, int r11) {
        JSONArray r3 = new JSONArray();
        Object r9 = A02;
        monitor-enter(r9);
        FileInputStream r4 = null;
        InputStreamReader r5 = null;
        BufferedReader r8 = null;
    L33:
        e = move-exception;
        r10.A08().A4j(e);     // Catch: Throwable -> L46
        if (r8 != null) goto L61;
    L37:
        if (r5 == null) goto L39;
        r5.close();     // Catch: IOException -> L41 Throwable -> L56
    L39:
        if (r4 == null) goto L44;
        r4.close();     // Catch: IOException -> L41 Throwable -> L56
    L41:
        e = e;
        InterfaceC2127le r6 = r10.A08();     // Catch: Throwable -> L56
    L43:
        r6.A4j(e);     // Catch: Throwable -> L56
    L44:
        monitor-exit(r9);     // Catch: Throwable -> L56
        return r3;
    L61:
        r8.close();     // Catch: IOException -> L41 Throwable -> L56
        goto L37
    L6:
        if (new File(r10.getFilesDir(), ProcessUtils.getProcessSpecificName(A02(281, 9, 51), r10)).exists() == false) goto L23;
        r4 = r10.openFileInput(ProcessUtils.getProcessSpecificName(A02(281, 9, 51), r10));     // Catch: JSONException -> L31 Throwable -> L33 Throwable -> L46
        r5 = new InputStreamReader(r4);     // Catch: JSONException -> L31 Throwable -> L33 Throwable -> L46
        r8 = new BufferedReader(r5);     // Catch: JSONException -> L31 Throwable -> L33 Throwable -> L46
    L8:
        String r7 = r8.readLine();     // Catch: JSONException -> L31 Throwable -> L33 Throwable -> L46
        if (r7 == null) goto L23;
        if (r11 == 0) goto L23;
        JSONObject r12 = new JSONObject(r7);     // Catch: JSONException -> L31 Throwable -> L33 Throwable -> L46
        if (r12.has(A02(MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_VOLUME_CHANGED, 7, 27)) == true) goto L14;
        r12.put(A02(MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_VOLUME_CHANGED, 7, 27), String.valueOf(0));     // Catch: JSONException -> L31 Throwable -> L33 Throwable -> L46
    L14:
        String r13 = r12.getString(A02(343, 2, Sdk.SDKError.Reason.ASSET_FAILED_INSUFFICIENT_SPACE_VALUE));     // Catch: JSONException -> L31 Throwable -> L33 Throwable -> L46
        if (A05.contains(r13) == true) goto L8;
        int r14 = r12.getInt(A02(MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_VOLUME_CHANGED, 7, 27));     // Catch: JSONException -> L31 Throwable -> L33 Throwable -> L46
        if (A04.containsKey(r13) == false) goto L20;
        r12.put(A02(MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_VOLUME_CHANGED, 7, 27), String.valueOf(A04.get(r13)));     // Catch: JSONException -> L31 Throwable -> L33 Throwable -> L46
    L19:
        r3.put(r12);     // Catch: JSONException -> L31 Throwable -> L33 Throwable -> L46
        if (r11 <= 0) goto L8;
        r11 = r11 - 1;     // Catch: JSONException -> L31 Throwable -> L33 Throwable -> L46
        goto L8
    L20:
        A0E(r13, r14);     // Catch: JSONException -> L31 Throwable -> L33 Throwable -> L46
    L23:
        if (r8 != null) goto L63;
    L25:
        if (r5 == null) goto L27;
        r5.close();     // Catch: IOException -> L29 Throwable -> L56
    L27:
        if (r4 == null) goto L44;
        r4.close();     // Catch: IOException -> L29 Throwable -> L56
    L29:
        e = e;
        r6 = r10.A08();     // Catch: Throwable -> L56
        goto L43
    L63:
        r8.close();     // Catch: IOException -> L29 Throwable -> L56
    L46:
        th = move-exception;
        if (0 != 0) goto L65;
    L49:
        if (0 == 0) goto L51;
        r5.close();     // Catch: IOException -> L53 Throwable -> L56
    L51:
        if (0 == 0) goto L55;
        r4.close();     // Catch: IOException -> L53 Throwable -> L56
    L53:
        e = move-exception;
        r10.A08().A4j(e);     // Catch: Throwable -> L56
    L55:
        throw th;     // Catch: Throwable -> L56
    L65:
        r8.close();     // Catch: IOException -> L53 Throwable -> L56
    L56:
        th = move-exception;
        throw th;
    }

    public static void A06() {
        A00 = new byte[]{7, 95, 83, 55, 1, 28, 3, 48, 28, 6, 29, 7, 22, 1, 73, 83, 63, 29, 18, 91, 8, 92, 24, 25, 16, 25, 8, 25, 92, 24, 25, 30, 9, 27, 92, 25, 10, 25, 18, 8, 15, 92, 26, 21, 16, 25, 82, 14, 44, 35, 106, 57, 109, 41, 40, 33, 40, 57, 40, 109, 43, 36, 33, 40, 108, 119, 118, 113, 102, 116, 108, 99, 97, 118, 117, 42, 25, 10, 1, 27, 44, 0, 26, 1, 27, 41, 45, 46, 26, 11, 6, 10, 1, 12, 10, 33, 10, 27, 24, 0, 29, 4, 31, 58, 61, 40, 42, 111, 43, 42, 45, 58, 40, 111, 42, 57, 42, 33, 59, 60, 111, 41, 38, 35, 42, 97, 69, 9, 38, 35, 42, 111, 60, 38, 53, 42, 117, 111, 111, 87, 85, 76, 76, 89, 88, 28, 89, 74, 89, 82, 72, 79, 18, 40, 16, 18, 11, 11, 18, 21, 28, 91, 24, 20, 9, 9, 14, 11, 15, 30, 31, 91, 31, 30, 25, 14, 28, 91, 30, 13, 30, 21, 15, 91, 23, 18, 21, 30, 85, 98, 68, 79, 95, 88, 81, 22, 66, 89, 22, 67, 70, 82, 87, 66, 83, 22, 67, 88, 68, 83, 85, 89, 68, 82, 83, 82, 22, 82, 83, 84, 67, 81, 122, 89, 81, 115, 64, 83, 88, 66, 24, 22, 87, 82, 82, 95, 88, 81, 22, 66, 89, 22, 121, 88, 81, 89, 95, 88, 81, 115, 64, 83, 88, 66, 24, 58, 17, 0, 8, 21, 6, 19, 19, 2, 10, 23, 19, 88, 93, 72, 93, 127, 126, 68, 119, 116, 124, 124, 114, 117, 124, 43, 42, 45, 58, 40, 35, 32, 40, 60, 91, 84, 83, 84, 78, 85, 88, 89, 29, 88, 75, 88, 83, 73, 29, 78, 85, 82, 72, 81, 89, 29, 83, 82, 73, 29, 95, 88, 29, 72, 77, 89, 92, 73, 88, 89, 29, 73, 82, 29, 114, 83, 90, 82, 84, 83, 90, 120, 75, 88, 83, 73, 19, 107, 102, 126, 104, 126, 126, 100, 98, 99, 82, 100, 105, 72, 94, 72, 72, 82, 84, 85, 100, 79, 82, 86, 94, 105, 113, 115, 106, 106, 127, 126, 95, 108, 127, 116, 110, 105, 58, 39, 58, 49, 55, 32, 54, 59, 50, 39, 75, 77, 90, 76, 65, 72, 93, 103, 91, 87, 92, 93, 119, 106, 110, 102, 85, 88, 81, 68};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static boolean A0G(C2097lA r14) {
        JSONArray r8 = new JSONArray();
        Object r13 = A02;
        monitor-enter(r13);
        int r7 = 0;
        FileInputStream r4 = null;
        InputStreamReader r5 = null;
        BufferedReader r12 = null;
        FileOutputStream r3 = null;
    L64:
        th = move-exception;
        if (0 != 0) goto L80;
    L67:
        if (0 == 0) goto L69;
        r5.close();     // Catch: IOException -> L73 Throwable -> L77
    L69:
        if (0 == 0) goto L71;
        r4.close();     // Catch: IOException -> L73 Throwable -> L77
    L71:
        if (0 == 0) goto L75;
        r3.close();     // Catch: IOException -> L73 Throwable -> L77
    L73:
        e = move-exception;
        r14.A08().A4j(e);     // Catch: Throwable -> L77
    L75:
        A05.clear();     // Catch: Throwable -> L77
        A04.clear();     // Catch: Throwable -> L77
        throw th;     // Catch: Throwable -> L77
    L80:
        r12.close();     // Catch: IOException -> L73 Throwable -> L77
    L48:
        e = move-exception;
        r14.A08().A4j(e);     // Catch: Throwable -> L64
        if (r12 != null) goto L86;
    L52:
        if (r5 == null) goto L54;
        r5.close();     // Catch: IOException -> L58 Throwable -> L77
    L54:
        if (r4 == null) goto L56;
        r4.close();     // Catch: IOException -> L58 Throwable -> L77
    L56:
        if (r3 == null) goto L60;
        r3.close();     // Catch: IOException -> L58 Throwable -> L77
    L58:
        e = move-exception;
        r14.A08().A4j(e);     // Catch: Throwable -> L77
    L60:
        A05.clear();     // Catch: Throwable -> L77
        A04.clear();     // Catch: Throwable -> L77
        monitor-exit(r13);     // Catch: Throwable -> L77
        return false;
    L86:
        r12.close();     // Catch: IOException -> L58 Throwable -> L77
        goto L52
    L6:
        if (new File(r14.getFilesDir(), ProcessUtils.getProcessSpecificName(A02(281, 9, 51), r14)).exists() == false) goto L29;
        r4 = r14.openFileInput(ProcessUtils.getProcessSpecificName(A02(281, 9, 51), r14));     // Catch: JSONException -> L46 Throwable -> L48 Throwable -> L64
        r5 = new InputStreamReader(r4);     // Catch: JSONException -> L46 Throwable -> L48 Throwable -> L64
        r12 = new BufferedReader(r5);     // Catch: JSONException -> L46 Throwable -> L48 Throwable -> L64
    L8:
        String r6 = r12.readLine();     // Catch: JSONException -> L46 Throwable -> L48 Throwable -> L64
        if (r6 == null) goto L25;
        JSONObject r9 = new JSONObject(r6);     // Catch: JSONException -> L46 Throwable -> L48 Throwable -> L64
        String r10 = r9.getString(A02(343, 2, Sdk.SDKError.Reason.ASSET_FAILED_INSUFFICIENT_SPACE_VALUE));     // Catch: JSONException -> L46 Throwable -> L48 Throwable -> L64
        if (A05.contains(r10) == true) goto L8;
        if (A04.containsKey(r10) == true) goto L14;
        r8.put(r9);     // Catch: JSONException -> L46 Throwable -> L48 Throwable -> L64
        goto L8
    L14:
        Integer r11 = A04.get(r10);     // Catch: JSONException -> L46 Throwable -> L48 Throwable -> L64
        if (r11 == null) goto L23;
        int r15 = r11.intValue();     // Catch: JSONException -> L46 Throwable -> L48 Throwable -> L64
    L17:
        Integer r16 = Integer.valueOf(r15);     // Catch: JSONException -> L46 Throwable -> L48 Throwable -> L64
        int r17 = AbstractC2207mx.A02(r14);     // Catch: JSONException -> L46 Throwable -> L48 Throwable -> L64
        if (r17 <= (-1)) goto L22;
        if (r16.intValue() <= (r17 - 1)) goto L22;
        A0D(r10);     // Catch: JSONException -> L46 Throwable -> L48 Throwable -> L64
        r7 = r7 + 1;     // Catch: JSONException -> L46 Throwable -> L48 Throwable -> L64
    L22:
        r9.put(A02(MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_VOLUME_CHANGED, 7, 27), String.valueOf(r16));     // Catch: JSONException -> L46 Throwable -> L48 Throwable -> L64
        r8.put(r9);     // Catch: JSONException -> L46 Throwable -> L48 Throwable -> L64
        goto L8
    L23:
        r15 = 0;
        goto L17
    L25:
        StringBuilder r18 = new StringBuilder();     // Catch: JSONException -> L46 Throwable -> L48 Throwable -> L64
        int r19 = r8.length();     // Catch: JSONException -> L46 Throwable -> L48 Throwable -> L64
        int r20 = 0;
    L26:
        if (r20 >= r19) goto L28;
        r18.append(r8.getJSONObject(r20).toString()).append('\n');     // Catch: JSONException -> L46 Throwable -> L48 Throwable -> L64
        r20 = r20 + 1;     // Catch: JSONException -> L46 Throwable -> L48 Throwable -> L64
        goto L26
    L28:
        r3 = r14.openFileOutput(ProcessUtils.getProcessSpecificName(A02(281, 9, 51), r14), 0);     // Catch: JSONException -> L46 Throwable -> L48 Throwable -> L64
        r3.write(r18.toString().getBytes());     // Catch: JSONException -> L46 Throwable -> L48 Throwable -> L64
    L29:
        A09(r14, A00(r14));     // Catch: JSONException -> L46 Throwable -> L48 Throwable -> L64
        if (r7 <= 0) goto L32;
        r14.A08().ABz(A02(271, 10, 103), AbstractC2128lf.A2Y, new C2129lg(A02(138, 15, 64), A02(367, 16, 102) + r7));     // Catch: JSONException -> L46 Throwable -> L48 Throwable -> L64
    L32:
        if (r12 != null) goto L82;
    L34:
        if (r5 == null) goto L36;
        r5.close();     // Catch: IOException -> L40 Throwable -> L77
    L36:
        if (r4 == null) goto L38;
        r4.close();     // Catch: IOException -> L40 Throwable -> L77
    L38:
        if (r3 == null) goto L42;
        r3.close();     // Catch: IOException -> L40 Throwable -> L77
    L40:
        e = move-exception;
        r14.A08().A4j(e);     // Catch: Throwable -> L77
    L42:
        A05.clear();     // Catch: Throwable -> L77
        A04.clear();     // Catch: Throwable -> L77
        monitor-exit(r13);     // Catch: Throwable -> L77
        return true;
    L82:
        r12.close();     // Catch: IOException -> L40 Throwable -> L77
    L77:
        th = move-exception;
        throw th;
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 18 out of bounds for length 18
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static boolean A0H(C2097lA r17) {
        Object r16 = A02;
        monitor-enter(r16);
        int r9 = 0;
        FileInputStream r5 = null;
        InputStreamReader r8 = null;
        BufferedReader r15 = null;
        FileOutputStream r3 = null;
        FileInputStream r4 = null;
        FileOutputStream r7 = null;
        String r6 = ProcessUtils.getProcessSpecificName(A02(281, 9, 51), r17);     // Catch: IOException -> L91 Throwable -> L111
        File r10 = new File(r17.getFilesDir(), r6);     // Catch: IOException -> L91 Throwable -> L111
        String r11 = r6 + A02(255, 5, 25);     // Catch: IOException -> L91 Throwable -> L111
        A0A(r17, r11);     // Catch: IOException -> L91 Throwable -> L111
        if (r10.exists() == false) goto L70;
        r7 = r17.openFileOutput(r11, 32768);     // Catch: IOException -> L91 Throwable -> L111
        r5 = r17.openFileInput(r6);     // Catch: IOException -> L91 Throwable -> L111
        r8 = new InputStreamReader(r5);     // Catch: Throwable -> L66 IOException -> L68
    L156:
        r15 = new BufferedReader(r8);     // Catch: Throwable -> L62 IOException -> L64
    L155:
        String r12 = r15.readLine();     // Catch: Throwable -> L58 IOException -> L60
        if (r12 == null) goto L49;
        JSONObject r13 = new JSONObject(r12);     // Catch: JSONException -> L35 Throwable -> L58 IOException -> L60
        String r14 = r13.getString(A02(343, 2, Sdk.SDKError.Reason.ASSET_FAILED_INSUFFICIENT_SPACE_VALUE));     // Catch: JSONException -> L35 Throwable -> L58 IOException -> L60
        if (A05.contains(r14) == true) goto L155;
        if (A04.containsKey(r14) == false) goto L32;
        Integer r18 = A04.get(r14);     // Catch: JSONException -> L30 Throwable -> L45 IOException -> L47
        if (r18 != null) goto L153;
        int r19 = 0;
    L22:
        Integer r110 = Integer.valueOf(r19);     // Catch: JSONException -> L30 Throwable -> L45 IOException -> L47
        int r111 = AbstractC2207mx.A02(r17);     // Catch: JSONException -> L30 Throwable -> L45 IOException -> L47
        if (r111 <= (-1)) goto L29;
        if (r110.intValue() <= (r111 - 1)) goto L29;
        A0D(r14);     // Catch: JSONException -> L33 Throwable -> L54 IOException -> L56
        r9 = r9 + 1;     // Catch: JSONException -> L33 Throwable -> L54 IOException -> L56
    L33:
        e = e;
    L37:
        if (r17.A05().AB6() == false) goto L155;
        Log.e(A03, A02(153, 36, 7), e);     // Catch: Throwable -> L54 IOException -> L56
    L56:
        e = e;
    L92:
        r17.A08().A4j(e);     // Catch: Throwable -> L111
        if (r15 != null) goto L137;
    L95:
        if (r8 == null) goto L97;
        r8.close();     // Catch: IOException -> L105 Throwable -> L130
    L97:
        if (r5 == null) goto L99;
        r5.close();     // Catch: IOException -> L105 Throwable -> L130
    L99:
        if (r3 == null) goto L101;
        r3.close();     // Catch: IOException -> L105 Throwable -> L130
    L101:
        if (r4 == null) goto L103;
        r4.close();     // Catch: IOException -> L105 Throwable -> L130
    L103:
        if (r7 == null) goto L107;
        r7.close();     // Catch: IOException -> L105 Throwable -> L130
    L105:
        e = move-exception;
        r17.A08().A4j(e);     // Catch: Throwable -> L130
    L107:
        A05.clear();     // Catch: Throwable -> L130
        A04.clear();     // Catch: Throwable -> L130
        monitor-exit(r16);     // Catch: Throwable -> L130
        return false;
    L137:
        r15.close();     // Catch: IOException -> L105 Throwable -> L130
    L54:
        th = th;
    L114:
        if (r15 != null) goto L139;
    L116:
        if (r8 == null) goto L118;
        r8.close();     // Catch: IOException -> L126 Throwable -> L130
    L118:
        if (r5 == null) goto L120;
        r5.close();     // Catch: IOException -> L126 Throwable -> L130
    L120:
        if (r3 == null) goto L122;
        r3.close();     // Catch: IOException -> L126 Throwable -> L130
    L122:
        if (r4 == null) goto L124;
        r4.close();     // Catch: IOException -> L126 Throwable -> L130
    L124:
        if (r7 == null) goto L128;
        r7.close();     // Catch: IOException -> L126 Throwable -> L130
    L126:
        e = move-exception;
        r17.A08().A4j(e);     // Catch: Throwable -> L130
    L128:
        A05.clear();     // Catch: Throwable -> L130
        A04.clear();     // Catch: Throwable -> L130
        throw th;     // Catch: Throwable -> L130
    L139:
        r15.close();     // Catch: IOException -> L126 Throwable -> L130
        goto L116
    L43:
        e = e;
    L27:
        e = e;
    L113:
        th = th;
    L29:
        r13.put(A02(MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_VOLUME_CHANGED, 7, 27), String.valueOf(r110));     // Catch: JSONException -> L33 Throwable -> L54 IOException -> L56
        r7.write((r13.toString() + '\n').getBytes());     // Catch: JSONException -> L33 Throwable -> L54 IOException -> L56
        goto L155
    L153:
        r19 = r18.intValue();     // Catch: JSONException -> L19 Throwable -> L39 IOException -> L41
    L41:
        e = e;
    L19:
        e = e;
    L39:
        th = th;
    L47:
        e = e;
    L30:
        e = e;
    L45:
        th = th;
        goto L114
    L32:
        r7.write((r13.toString() + '\n').getBytes());     // Catch: JSONException -> L33 Throwable -> L54 IOException -> L56
        goto L155
    L35:
        e = e;
        goto L37
    L49:
        r4 = r17.openFileInput(r11);     // Catch: Throwable -> L54 IOException -> L56
        r3 = r17.openFileOutput(r6, 0);     // Catch: Throwable -> L54 IOException -> L56
        byte[] r20 = new byte[1024];     // Catch: Throwable -> L54 IOException -> L56
    L50:
        int r21 = r4.read(r20);     // Catch: Throwable -> L54 IOException -> L56
        if (r21 <= 0) goto L53;
        r3.write(r20, 0, r21);     // Catch: Throwable -> L54 IOException -> L56
        goto L50
    L53:
        r4.close();     // Catch: Throwable -> L54 IOException -> L56
        r7.close();     // Catch: Throwable -> L54 IOException -> L56
        A0A(r17, r11);     // Catch: Throwable -> L54 IOException -> L56
    L60:
        e = e;
    L58:
        th = th;
        goto L114
    L64:
        e = e;
    L62:
        th = th;
    L68:
        e = e;
    L66:
        th = th;
    L70:
        A09(r17, A00(r17));     // Catch: IOException -> L91 Throwable -> L111
        if (r9 <= 0) goto L73;
        r17.A08().ABz(A02(271, 10, 103), AbstractC2128lf.A2Y, new C2129lg(A02(138, 15, 64), A02(367, 16, 102) + r9));     // Catch: IOException -> L91 Throwable -> L111
    L73:
        if (r15 != null) goto L141;
    L75:
        if (r8 == null) goto L77;
        r8.close();     // Catch: IOException -> L85 Throwable -> L130
    L77:
        if (r5 == null) goto L79;
        r5.close();     // Catch: IOException -> L85 Throwable -> L130
    L79:
        if (r3 == null) goto L81;
        r3.close();     // Catch: IOException -> L85 Throwable -> L130
    L81:
        if (r4 == null) goto L83;
        r4.close();     // Catch: IOException -> L85 Throwable -> L130
    L83:
        if (r7 == null) goto L87;
        r7.close();     // Catch: IOException -> L85 Throwable -> L130
    L85:
        e = move-exception;
        r17.A08().A4j(e);     // Catch: Throwable -> L130
    L87:
        A05.clear();     // Catch: Throwable -> L130
        A04.clear();     // Catch: Throwable -> L130
        monitor-exit(r16);     // Catch: Throwable -> L130
        return true;
    L141:
        r15.close();     // Catch: IOException -> L85 Throwable -> L130
    L130:
        th = move-exception;
        throw th;
    L91:
        e = e;
    L111:
        th = th;
        goto L114
    }

    static {
        A01 = new String[]{"TEIgz1GSUxi0w6HxI", "WqDufwBE7AlvD41n6qdN4YbCXU2LtDad", "95AkSvnB6didgYS0", "q9Pm9O4XheyxpjJIaV85netzFUNpUTJ1", "laKi0sQOm1cRNFPmXQKezZzTFfBBOlTJ", "R9By8R7rHrFXxi8d0eZrOpOQKJFwFXXr", "DNKj97yZe49oXEmfRz7aINNiwqbkjDQZ", "HsAQREGxpVIGFVt11mTJ2r8ajNtMZb1h"};
        A06();
        A03 = C2130lh.class.getName();
        A02 = new Object();
        A05 = Collections.synchronizedSet(new HashSet());
        A04 = Collections.synchronizedMap(new HashMap());
        A06 = new AtomicInteger();
    }

    public C2130lh() {
    }

    public static int A00(Context r5) {
        return r5.getSharedPreferences(ProcessUtils.getProcessSpecificName(A02(65, 10, 79), r5), 0).getInt(A02(75, 10, 19), 0) - A05.size();
    }

    public static JSONArray A03(C2097lA r3) {
        return A04(r3, -1);
    }

    public static JSONObject A05(C2132lj r5) throws JSONException {
        JSONObject r4 = new JSONObject();
        String r3 = UUID.randomUUID().toString();
        r4.put(A02(343, 2, Sdk.SDKError.Reason.ASSET_FAILED_INSUFFICIENT_SPACE_VALUE), r3);
        r4.put(A02(406, 4, 93), r5.A03());
        String r6 = C2418qS.A03(r5.A01());
        r4.put(A02(402, 4, 127), r6);
        String r7 = C2418qS.A03(r5.A00());
        r4.put(A02(355, 12, 71), r7);
        r4.put(A02(345, 10, Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE), r5.A02());
        if (r5.A04() == null) goto L7;
        JSONObject r8 = new JSONObject(r5.A04());
    L5:
        r4.put(A02(267, 4, 64), r8);
        String r9 = String.valueOf(0);
        r4.put(A02(MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_VOLUME_CHANGED, 7, 27), r9);
        return r4;
    L7:
        r8 = new JSONObject();
        goto L5
    }

    public static void A07(Context r5) {
        Object r4 = A02;
        monitor-enter(r4);
        File r3 = new File(r5.getFilesDir(), ProcessUtils.getProcessSpecificName(A02(281, 9, 51), r5));     // Catch: Throwable -> L10
        if (r3.exists() == false) goto L7;
        r3.delete();     // Catch: Throwable -> L10
    L7:
        A09(r5, 0);     // Catch: Throwable -> L10
        A05.clear();     // Catch: Throwable -> L10
        A04.clear();     // Catch: Throwable -> L10
        monitor-exit(r4);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public static void A08(Context r5) {
        A09(r5, r5.getSharedPreferences(ProcessUtils.getProcessSpecificName(A02(65, 10, 79), r5), 0).getInt(A02(75, 10, 19), 0) + 1);
    }

    public static void A09(Context r5, int r6) {
        int r4 = 0;
        SharedPreferences sharedPreferences = r5.getSharedPreferences(ProcessUtils.getProcessSpecificName(A02(65, 10, 79), r5), 0);
        SharedPreferences.Editor r3 = sharedPreferences.edit();
        if (r6 >= 0) goto L6;
    L4:
        r3.putInt(A02(75, 10, 19), r4).apply();
        return;
    L6:
        r4 = r6;
        goto L4
    }

    public static void A0A(C2097lA r3, String r4) {
        File r5 = new File(r3.getFilesDir(), r4);
        if (r5.exists() == true) goto L5;
        return;
    L5:
        if (r5.delete() == true) goto L9;
        r3.A08().A4j(new RuntimeException(A02(47, 18, 49)));
        return;
    }

    public static void A0B(C0951Hb r3, String r4) {
        Integer r5 = A04.get(r4);
        if (r5 == null) goto L5;
        A04.remove(r4);
    L8:
        Map<String, Integer> r6 = A04;
        Integer attempt = Integer.valueOf(r5.intValue() + 1);
        r6.put(r4, attempt);
        return;
    L5:
        if (r3.A05().AB6() == false) goto L7;
        Log.e(A03, A02(189, 66, 74));
    L7:
        r5 = 0;
        goto L8
    }

    public static void A0C(C2132lj r8, C2097lA r9) {
        if (r8 == null) goto L27;
        if (r9 == null) goto L30;
        Object r7 = A02;
        monitor-enter(r7);
        String r4 = ProcessUtils.getProcessSpecificName(A02(281, 9, 51), r9);     // Catch: Exception -> L20 Throwable -> L24
        File r3 = new File(r9.getFilesDir(), r4);     // Catch: Exception -> L20 Throwable -> L24
        if (r3.exists() == false) goto L19;
        int debugLogFileSizeLimit = AbstractC2207mx.A07(r9);     // Catch: Exception -> L20 Throwable -> L24
        long r5 = r3.length();     // Catch: Exception -> L20 Throwable -> L24
        if (debugLogFileSizeLimit <= 0) goto L19;
        if (r5 <= debugLogFileSizeLimit) goto L19;
        boolean r6 = r3.delete();     // Catch: Exception -> L20 Throwable -> L24
        A09(r9, 0);     // Catch: Exception -> L20 Throwable -> L24
        A05.clear();     // Catch: Exception -> L20 Throwable -> L24
        A04.clear();     // Catch: Exception -> L20 Throwable -> L24
        if (r6 == false) goto L18;
        Map<String, String> r10 = r9.A04().A69();     // Catch: Exception -> L20 Throwable -> L24
        r10.put(A02(383, 7, 62), A02(271, 10, 103));     // Catch: Exception -> L20 Throwable -> L24
        r10.put(A02(390, 12, 68), String.valueOf(2401));     // Catch: Exception -> L20 Throwable -> L24
        A01(A02(102, 36, 51) + r5 + A02(1, 15, 15) + A06.getAndIncrement(), r9, r10);     // Catch: Exception -> L20 Throwable -> L24
        monitor-exit(r7);     // Catch: Throwable -> L24
        return;
    L18:
        String processSpecificName = A02(85, 17, 19);     // Catch: Exception -> L20 Throwable -> L24
        Log.e(processSpecificName, A02(16, 31, 0));     // Catch: Exception -> L20 Throwable -> L24
    L19:
        JSONObject r11 = A05(r8);     // Catch: Exception -> L20 Throwable -> L24
        FileOutputStream outputStream = r9.openFileOutput(r4, 32768);     // Catch: Exception -> L20 Throwable -> L24
        outputStream.write((r11.toString() + A02(0, 1, Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE)).getBytes());     // Catch: Exception -> L20 Throwable -> L24
        outputStream.close();     // Catch: Exception -> L20 Throwable -> L24
        A08(r9);     // Catch: Exception -> L20 Throwable -> L24
    L22:
        monitor-exit(r7);     // Catch: Throwable -> L24
        return;
    L20:
        e = move-exception;
        r9.A08().A4j(e);     // Catch: Throwable -> L24
    L24:
        th = move-exception;
        throw th;
    L30:
        return;
    }

    public static void A0D(String r3) {
        A04.remove(r3);
        A05.add(r3);
    }

    public static void A0E(String r4, int r5) {
        if (A05.contains(r4) == true) goto L14;
        boolean r3 = A04.containsKey(r4);
        if (A01[7].charAt(23) == 'F') goto L12;
        A01[6] = "rEqe91lv7lznGuMpeMm8YlOivWfc8wjs";
        if (r3 == false) goto L9;
        A04.remove(r4);
    L9:
        A04.put(r4, Integer.valueOf(r5));
        return;
    L12:
        throw new RuntimeException();
    L14:
        throw new RuntimeException(A02(290, 53, 65));
    }

    public static boolean A0F(C2097lA r3) {
        if (AbstractC2207mx.A0O(r3) == true) goto L5;
        boolean r4 = A0G(r3);
        String[] r5 = A01;
        String r6 = r5[0];
        String r7 = r5[5];
        if (r6.length() == r7.length()) goto L11;
        String[] r8 = A01;
        r8[3] = "3ABJ1YchwKShiC4YrWnTlA0erUDCQvCN";
        r8[1] = "wuaZskSkctYpKQ1vHIoiu3NDqUJM9HRQ";
        return r4;
    L11:
        throw new RuntimeException();
    L5:
        return A0H(r3);
    }

    public static boolean A0I(String r3) {
        if (A05.contains(r3) == false) goto L5;
    L6:
        return true;
    L5:
        if (A04.containsKey(r3) == true) goto L6;
        return false;
    }
}
