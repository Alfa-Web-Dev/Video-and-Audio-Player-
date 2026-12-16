package com.facebook.ads.redexgen.X;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.RemoteException;
import android.support.customtabs.ICustomTabsService;
import android.util.Log;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Io, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC0990Io {
    public static byte[] A03;
    public final ComponentName A00;
    public final Context A01;
    public final ICustomTabsService A02;

    static {
        A05();
    }

    public static String A02(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A03, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 56);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 9 out of bounds for length 9
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static String A04(Context r6, List<String> r7, boolean r8) {
        PackageManager r9 = r6.getPackageManager();
        if (r7 != null) goto L18;
        List<String> r4 = new ArrayList();
    L5:
        Uri r3 = Uri.parse(A02(316, 7, 1));
        Intent r5 = new Intent(A02(196, 26, Sdk.SDKError.Reason.TPAT_ERROR_VALUE), r3);
        if (r8 == true) goto L12;
        ResolveInfo r10 = r9.resolveActivity(r5, 0);
        if (r10 == null) goto L12;
        String r11 = r10.activityInfo.packageName;
        r4 = new ArrayList(r4.size() + 1);
        r4.add(r11);
        if (r7 == null) goto L12;
        r4.addAll(r7);
    L12:
        Intent r12 = new Intent(A02(Sdk.SDKError.Reason.INVALID_WATERFALL_PLACEMENT_ID_VALUE, 51, 98));
        Iterator<String> r13 = r4.iterator();
    L14:
        if (r13.hasNext() == false) goto L20;
        String r14 = r13.next();
        r12.setPackage(r14);
        if (r9.resolveService(r12, 0) == null) goto L14;
        return r14;
    L20:
        if (Build.VERSION.SDK_INT < 30) goto L27;
        Log.w(A02(0, 16, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE), A02(48, 148, 25));
        return null;
    L27:
        return null;
    L18:
        r4 = r7;
        goto L5
    }

    public static void A05() {
        A03 = new byte[]{12, 58, 60, 59, 32, 34, 27, 46, 45, 60, 12, 35, 38, 42, 33, 59, 77, 123, 108, 104, 119, 125, 123, 62, 87, 112, 106, 123, 112, 106, 109, 62, 115, 107, 109, 106, 62, 124, 123, 62, 123, 102, 110, 114, 119, 125, 119, 106, 116, 79, 64, 67, 77, 68, 1, 85, 78, 1, 71, 72, 79, 69, 1, 64, 79, 88, 1, 98, 84, 82, 85, 78, 76, 1, 117, 64, 67, 82, 1, 81, 64, 66, 74, 64, 70, 68, 82, 13, 1, 88, 78, 84, 1, 76, 64, 88, 1, 79, 68, 68, 69, 1, 85, 78, 1, 64, 69, 69, 1, 64, 1, 29, 80, 84, 68, 83, 72, 68, 82, 31, 1, 68, 77, 68, 76, 68, 79, 85, 1, 85, 78, 1, 88, 78, 84, 83, 1, 76, 64, 79, 72, 71, 68, 82, 85, 15, 1, 114, 68, 68, 1, 85, 73, 68, 1, 69, 78, 66, 82, 1, 71, 78, 83, 1, 98, 84, 82, 85, 78, 76, 117, 64, 67, 82, 98, 77, 72, 68, 79, 85, 2, 70, 68, 85, 113, 64, 66, 74, 64, 70, 68, 111, 64, 76, 68, 15, 32, 47, 37, 51, 46, 40, 37, 111, 40, 47, 53, 36, 47, 53, 111, 32, 34, 53, 40, 46, 47, 111, 23, 8, 4, 22, 59, 52, 62, 40, 53, 51, 62, 116, 41, 47, 42, 42, 53, 40, 46, 116, 57, 47, 41, 46, 53, 55, 46, 59, 56, 41, 116, 59, 57, 46, 51, 53, 52, 116, 25, 47, 41, 46, 53, 55, 14, 59, 56, 41, 9, 63, 40, 44, 51, 57, 63, 119, 120, 114, 100, 121, 127, 114, 56, 101, 99, 102, 102, 121, 100, 98, 56, 117, 99, 101, 98, 121, 123, 98, 119, 116, 101, 56, 115, 110, 98, 100, 119, 56, 69, 83, 69, 69, 95, 89, 88, 73, 95, 82, 81, 77, 77, 73, 3, 22, 22};
    }

    public AbstractC0990Io(ICustomTabsService r3, ComponentName r4, Context r5) {
        this.A02 = r3;
        this.A00 = r4;
        this.A01 = r5;
    }

    private BinderC0989In A00(IX r3) {
        return new BinderC0989In(this, r3);
    }

    private JQ A01(IX r7, PendingIntent r8) {
        BinderC0989In r5 = A00(r7);
        if (r8 == null) goto L5;
        Bundle r3 = new Bundle();     // Catch: RemoteException -> L10
        r3.putParcelable(A02(273, 43, 46), r8);     // Catch: RemoteException -> L10
        boolean r4 = this.A02.newSessionWithExtras(r5, r3);     // Catch: RemoteException -> L10
    L6:
        if (r4 == true) goto L9;
        return null;
    L9:
        return new JQ(this.A02, r5, this.A00, r8);
    L5:
        r4 = this.A02.newSession(r5);     // Catch: RemoteException -> L10
    L10:
        return null;
    }

    public static String A03(Context r3, List<String> packages) {
        return A04(r3, packages, false);
    }

    public static boolean A06(Context r3, String r4, JF r5) {
        r5.A05(r3.getApplicationContext());
        Intent r6 = new Intent(A02(Sdk.SDKError.Reason.INVALID_WATERFALL_PLACEMENT_ID_VALUE, 51, 98));
        if (r4.isEmpty() == true) goto L7;
        r6.setPackage(r4);
        return r3.bindService(r6, r5, 33);
    L7:
        throw new IllegalArgumentException(A02(16, 32, 38));
    }

    public final JQ A07(IX r3) {
        return A01(r3, null);
    }

    public final boolean A08(long r3) {
        return this.A02.warmup(r3);
    L4:
        return false;
    }
}
