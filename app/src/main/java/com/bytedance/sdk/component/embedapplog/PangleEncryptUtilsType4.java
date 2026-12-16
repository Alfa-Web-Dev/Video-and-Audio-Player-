package com.bytedance.sdk.component.embedapplog;

import android.util.Log;
import android.util.Pair;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.bytedance.sdk.openadsdk.gow.lej;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
class PangleEncryptUtilsType4 {
    PangleEncryptUtilsType4() {
    }

    static Pair<Integer, String> decrypt(String r4) {
        Pair<Integer, String> r5 = PglCryptUtils.getInstance().cypher4Decrypt(r4);     // Catch: Throwable -> L4
        return new Pair(Integer.valueOf(getCryptFailedReason(((Integer) r5.first).intValue())), r5.second);
    L4:
        th = move-exception;
        lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4kcoi1f7z2FD7Nu", "a+8jkg+5TMmDWM5NmCS0IVf9GYwTuT0=", "X+suhxqsfQ==", 98);
        Log.e("pangle-encrypt", "decrypt exception " + th.getMessage());
        return new Pair(2, null);
    }

    static JSONObject encrypt(JSONObject r7, IDefaultEncrypt r8) {
        Pair<Integer, JSONObject> r4 = PglCryptUtils.getInstance().cypher4Encrypt(r7);     // Catch: Throwable -> L5
    L7:
        if (r4 != null) goto L9;
    L13:
        if (r8 == null) goto L27;
        if (r4 != null) goto L16;
        int r5 = 0;
    L24:
        return r8.encrypt(r7, r5);
    L19:
        e = move-exception;
        lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4kcoi1f7z2FD7Nu", "a+8jkg+5TMmDWM5NmCS0IVf9GYwTuT0=", "XuAuhxqsfQ==", 32);
        return null;
    L16:
        r5 = getCryptFailedReason(((Integer) r4.first).intValue());
        goto L24
    L27:
        return null;
    L9:
        if (((Integer) r4.first).intValue() != 0) goto L13;
        Object r6 = r4.second;
        if (r6 == null) goto L13;
        return (JSONObject) r6;
    L5:
        th = move-exception;
        lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4kcoi1f7z2FD7Nu", "a+8jkg+5TMmDWM5NmCS0IVf9GYwTuT0=", "XuAuhxqsfQ==", 21);
        Log.e("pangle-encrypt", "encrypt exception " + th.getMessage());
        r4 = null;
        goto L7
    }

    static JSONObject encryptType4WithNoWrapBase64(JSONObject r8, IDefaultEncrypt r9) {
        JSONObject r4 = null;
        if (r8 != null) goto L34;
    L8:
        Pair<Integer, String> r5 = null;
    L9:
        if (r5 != null) goto L11;
    L21:
        if (r9 == null) goto L40;
        if (r5 != null) goto L24;
        int r3 = 0;
    L30:
        return r9.encrypt(r8, r3);
    L27:
        e = move-exception;
        lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4kcoi1f7z2FD7Nu", "a+8jkg+5TMmDWM5NmCS0IVf9GYwTuT0=", "XuAuhxqsffOZWtIJuxi0IHXhGocCrEvGk0+BCQ==", 64);
        return null;
    L24:
        r3 = getCryptFailedReason(((Integer) r5.first).intValue());
        goto L30
    L40:
        return null;
    L11:
        if (((Integer) r5.first).intValue() != 0) goto L21;
        if (r5.second == null) goto L21;
        JSONObject r10 = new JSONObject();     // Catch: Throwable -> L19
        r10.put(PglCryptUtils.KEY_MESSAGE, r5.second);     // Catch: Throwable -> L17
        r10.put("cypher", 4);     // Catch: Throwable -> L17
        return r10;
    L17:
        th = th;
        r4 = r10;
    L20:
        lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4kcoi1f7z2FD7Nu", "a+8jkg+5TMmDWM5NmCS0IVf9GYwTuT0=", "XuAuhxqsffOZWtIJuxi0IHXhGocCrEvGk0+BCQ==", 56);
        Log.e("pangle-encrypt", "encrypt json exception " + th.getMessage());
        return r4;
    L19:
        th = th;
        goto L20
    L34:
        r5 = PglCryptUtils.getInstance().cypher4EncryptWithNoWrapBase64(r8.toString());     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4kcoi1f7z2FD7Nu", "a+8jkg+5TMmDWM5NmCS0IVf9GYwTuT0=", "XuAuhxqsffOZWtIJuxi0IHXhGocCrEvGk0+BCQ==", 47);
        Log.e("pangle-encrypt", "encrypt exception " + th.getMessage());
        goto L8
    }

    static Pair<Integer, byte[]> encryptWithoutBase64(byte[] r5) {
        byte[] r3 = null;
        if (r5 != null) goto L23;
        return null;
    L23:
        Pair<Integer, byte[]> r6 = PglCryptUtils.getInstance().cypher4Encrypt(r5);     // Catch: Throwable -> L7
    L9:
        int r4 = 0;
        if (r6 != null) goto L12;
    L18:
        if (r6 == null) goto L22;
        r4 = getCryptFailedReason(((Integer) r6.first).intValue());
    L22:
        return new Pair(Integer.valueOf(r4), r3);
    L12:
        if (((Integer) r6.first).intValue() != 0) goto L18;
        Object r7 = r6.second;
        if (r7 == null) goto L18;
        if (((byte[]) r7).length <= 0) goto L18;
        r3 = (byte[]) r7;
    L7:
        th = move-exception;
        lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4kcoi1f7z2FD7Nu", "a+8jkg+5TMmDWM5NmCS0IVf9GYwTuT0=", "XuAuhxqsffCJXt9SmQWCKUjre8E=", 81);
        Log.e("pangle-encrypt", "encrypt exception " + th.getMessage());
        r6 = null;
        goto L9
    }

    private static int getCryptFailedReason(int r3) {
        switch(r3) {
            case 501: goto L13;
            case 502: goto L11;
            case 503: goto L9;
            case 504: goto L7;
            case 505: goto L5;
            case 506: goto L5;
            default: goto L3;
        };
    L3:
        return 0;
    L5:
        return 2;
    L7:
        return 3;
    L9:
        return 1;
    L11:
        return 4;
    L13:
        return 6;
    }
}
