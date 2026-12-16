package ads_mobile_sdk;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import android.util.Base64;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class mr2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bx1 f10446a = null;

    static {
        f10446a = new bx1("PhoneskyVerificationUtils");
    }

    public static boolean a(Context r7) {
        boolean r3 = r7.getPackageManager().getApplicationInfo("com.android.vending", 0).enabled;     // Catch: PackageManager.NameNotFoundException -> L32
        if (r3 == true) goto L6;
        f10446a.b("Play Store package is disabled.", new Object[0]);
    L6:
        if (r3 == false) goto L45;
        Signature[] r8 = r7.getPackageManager().getPackageInfo("com.android.vending", 64).signatures;     // Catch: PackageManager.NameNotFoundException -> L31
        if (r8 != null) goto L10;
    L30:
        f10446a.b("Play Store package is not signed -- possibly self-built package. Could not verify.", new Object[0]);
        return false;
    L10:
        if (r8.length == 0) goto L30;
        ArrayList r4 = new ArrayList();
        int r5 = r8.length;
        int r6 = 0;
    L13:
        if (r6 >= r5) goto L29;
        byte[] r9 = r8[r6].toByteArray();
        MessageDigest r10 = MessageDigest.getInstance("SHA-256");     // Catch: NoSuchAlgorithmException -> L17
        r10.update(r9);
        String r11 = Base64.encodeToString(r10.digest(), 11);
    L18:
        r4.add(r11);
        if ("8P1sW0EPJcslw7UzRsiXL64w-O50Ed-RBICtay1g24M".equals(r11) == true) goto L28;
        String r12 = Build.TAGS;
        if (r12.contains("dev-keys") == true) goto L25;
        if (r12.contains("test-keys") == true) goto L25;
    L27:
        r6 = r6 + 1;
    L25:
        if ("GXWy8XF3vIml3_MfnmSmyuKBpT3B0dWbHRR_4cgq-gA".equals(r11) == false) goto L27;
    L28:
        return true;
    L17:
        r11 = "";
        goto L18
    L29:
        f10446a.b("Play Store package certs are not valid. Found these sha256 certs: [" + xj4.a(", ", r4) + "].", new Object[0]);
        return false;
    L31:
        f10446a.b("Play Store package is not found.", new Object[0]);
        return false;
    L45:
        return false;
    L32:
        f10446a.b("Play Store package is not found.", new Object[0]);
        return false;
    }
}
