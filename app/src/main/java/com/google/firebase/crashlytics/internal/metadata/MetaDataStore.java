package com.google.firebase.crashlytics.internal.metadata;

import com.google.ads.mediation.vungle.VungleConstants;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import com.google.firebase.crashlytics.internal.persistence.FileStore;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
class MetaDataStore {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Charset f42228b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final FileStore f42229a;

    static {
        f42228b = Charset.forName("UTF-8");
    }

    public MetaDataStore(FileStore r3) {
        this.f42229a = r3;
    }

    private static Map e(String r4) {
        JSONObject r3 = new JSONObject(r4);
        HashMap r5 = new HashMap();
        Iterator<String> r6 = r3.keys();
    L4:
        if (r6.hasNext() == false) goto L6;
        String r7 = r6.next();
        r5.put(r7, p(r3, r7));
        goto L4
    L6:
        return r5;
    }

    private static List f(String r7) {
        JSONArray r8 = new JSONObject(r7).getJSONArray("rolloutsState");
        ArrayList r3 = new ArrayList();
        int r4 = 0;
    L4:
        if (r4 >= r8.length()) goto L11;
        String r5 = r8.getString(r4);
        r3.add(RolloutAssignment.a(r5));     // Catch: Exception -> L8
    L10:
        r4 = r4 + 1;
    L8:
        e = move-exception;
        Logger.f().l("Failed de-serializing rollouts state. " + r5, e);
        goto L10
    L11:
        return r3;
    }

    private String g(String r3) {
        return p(new JSONObject(r3), VungleConstants.KEY_USER_ID);
    }

    private static String h(Map r3) {
        return new JSONObject(r3).toString();
    }

    private static String l(List r6) {
        HashMap r3 = new HashMap();
        JSONArray r4 = new JSONArray();
        int r5 = 0;
    L4:
        if (r5 >= r6.size()) goto L11;
        r4.put(new JSONObject(RolloutAssignment.f42256a.encode(r6.get(r5))));     // Catch: JSONException -> L8
    L10:
        r5 = r5 + 1;
    L8:
        e = move-exception;
        Logger.f().l("Exception parsing rollout assignment!", e);
        goto L10
    L11:
        r3.put("rolloutsState", r4);
        return new JSONObject(r3).toString();
    }

    private static void m(File r3) {
        if (r3.exists() == true) goto L5;
        return;
    L5:
        if (r3.delete() == false) goto L9;
        Logger.f().g("Deleted corrupt file: " + r3.getAbsolutePath());
        return;
    }

    private static void n(File r3, String r4) {
        if (r3.exists() == true) goto L5;
        return;
    L5:
        if (r3.delete() == false) goto L9;
        Logger.f().g(String.format("Deleted corrupt file: %s\nReason: %s", new Object[]{r3.getAbsolutePath(), r4}));
        return;
    }

    private static String o(final String r3) {
        return new AnonymousClass1(r3).toString();
    }

    private static String p(JSONObject r3, String r4) {
        if (r3.isNull(r4) == false) goto L5;
        return null;
    L5:
        return r3.optString(r4, null);
    }

    public File a(String r3) {
        return this.f42229a.q(r3, "internal-keys");
    }

    public File b(String r3) {
        return this.f42229a.q(r3, "keys");
    }

    public File c(String r3) {
        return this.f42229a.q(r3, "rollouts-state");
    }

    public File d(String r3) {
        return this.f42229a.q(r3, "user-data");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.io.Closeable] */
    Map i(String r7, boolean r8) {
        if (r8 == false) goto L5;
        File r9 = a(r7);
    L7:
        if (r9.exists() == false) goto L29;
        ?? r3 = (r9.length() > 0 ? 1 : (r9.length() == 0 ? 0 : -1));
        if (r3 == 0) goto L29;
        FileInputStream r4 = new FileInputStream(r9);     // Catch: Throwable -> L20 Exception -> L22
        Map r10 = e(CommonUtils.B(r4));     // Catch: Throwable -> L16 Exception -> L18
        CommonUtils.f(r4, "Failed to close user metadata file.");
        return r10;
    L18:
        Exception e3 = e;
    L24:
        Logger.f().l("Error deserializing user metadata.", e3);     // Catch: Throwable -> L16
        m(r9);     // Catch: Throwable -> L16
        CommonUtils.f(r4, "Failed to close user metadata file.");
        return Collections.EMPTY_MAP;
    L16:
        Throwable th = th;
    L27:
        CommonUtils.f(r3, "Failed to close user metadata file.");
        throw th;
    L22:
        e = move-exception;
        r4 = null;
        e3 = e;
    L20:
        th = move-exception;
        r3 = 0;
        th = th;
    L29:
        n(r9, "The file has a length of zero for session: " + r7);
        return Collections.EMPTY_MAP;
    L5:
        r9 = b(r7);
        goto L7
    }

    public List j(String r8) {
        File r3 = c(r8);
        if (r3.exists() == true) goto L5;
    L24:
        n(r3, "The file has a length of zero for session: " + r8);
        return Collections.EMPTY_LIST;
    L5:
        if (r3.length() == 0) goto L24;
        FileInputStream r4 = null;
        FileInputStream r5 = new FileInputStream(r3);     // Catch: Throwable -> L16 Exception -> L18
        List r6 = f(CommonUtils.B(r5));     // Catch: Throwable -> L12 Exception -> L14
        Logger.f().b("Loaded rollouts state:\n" + r6 + "\nfor session " + r8);     // Catch: Throwable -> L12 Exception -> L14
        CommonUtils.f(r5, "Failed to close rollouts state file.");
        return r6;
    L14:
        e = e;
        r4 = r5;
    L19:
        Logger.f().l("Error deserializing rollouts state.", e);     // Catch: Throwable -> L16
        m(r3);     // Catch: Throwable -> L16
        CommonUtils.f(r4, "Failed to close rollouts state file.");
        return Collections.EMPTY_LIST;
    L12:
        th = th;
        r4 = r5;
    L22:
        CommonUtils.f(r4, "Failed to close rollouts state file.");
        throw th;
    L18:
        e = e;
    L16:
        th = th;
        goto L22
    }

    public String k(String r9) {
        File r3 = d(r9);
        FileInputStream r4 = null;
        if (r3.exists() == true) goto L5;
    L24:
        Logger.f().b("No userId set for session " + r9);
        m(r3);
        return null;
    L5:
        if (r3.length() == 0) goto L24;
        FileInputStream r5 = new FileInputStream(r3);     // Catch: Throwable -> L15 Exception -> L17
        String r6 = g(CommonUtils.B(r5));     // Catch: Throwable -> L11 Exception -> L13
        Logger.f().b("Loaded userId " + r6 + " for session " + r9);     // Catch: Throwable -> L11 Exception -> L13
        CommonUtils.f(r5, "Failed to close user metadata file.");
        return r6;
    L13:
        e = e;
    L19:
        Logger.f().l("Error deserializing user metadata.", e);     // Catch: Throwable -> L11
        m(r3);     // Catch: Throwable -> L11
        CommonUtils.f(r5, "Failed to close user metadata file.");
        return null;
    L11:
        th = th;
        r4 = r5;
    L22:
        CommonUtils.f(r4, "Failed to close user metadata file.");
        throw th;
    L17:
        e = e;
        r5 = null;
    L15:
        th = th;
        goto L22
    }

    public void q(String r3, Map r4) {
        r(r3, r4, false);
    }

    public void r(String r6, Map r7, boolean r8) {
        if (r8 == false) goto L5;
        File r9 = a(r6);
    L6:
        BufferedWriter r10 = null;
        String r11 = h(r7);     // Catch: Throwable -> L15 Exception -> L17
        BufferedWriter r3 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(r9), f42228b));     // Catch: Throwable -> L15 Exception -> L17
        r3.write(r11);     // Catch: Throwable -> L11 Exception -> L13
        r3.flush();     // Catch: Throwable -> L11 Exception -> L13
        CommonUtils.f(r3, "Failed to close key/value metadata file.");
        return;
    L13:
        e = e;
        r10 = r3;
    L18:
        Logger.f().l("Error serializing key/value metadata.", e);     // Catch: Throwable -> L15
        m(r9);     // Catch: Throwable -> L15
        CommonUtils.f(r10, "Failed to close key/value metadata file.");
        return;
    L11:
        th = th;
        r10 = r3;
    L21:
        CommonUtils.f(r10, "Failed to close key/value metadata file.");
        throw th;
    L15:
        th = th;
    L17:
        e = e;
        goto L18
    L5:
        r9 = b(r6);
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.Closeable] */
    public void s(String r7, List r8) {
        File r3 = c(r7);
        ?? r4 = r8.isEmpty();
        if (r4 == 0) goto L24;
        n(r3, "Rollout state is empty for session: " + r7);
        return;
    L24:
        String r9 = l(r8);     // Catch: Throwable -> L15 Exception -> L17
        BufferedWriter r5 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(r3), f42228b));     // Catch: Throwable -> L15 Exception -> L17
        r5.write(r9);     // Catch: Throwable -> L11 Exception -> L13
        r5.flush();     // Catch: Throwable -> L11 Exception -> L13
        CommonUtils.f(r5, "Failed to close rollouts state file.");
        return;
    L13:
        Exception e3 = e;
    L19:
        Logger.f().l("Error serializing rollouts state.", e3);     // Catch: Throwable -> L11
        m(r3);     // Catch: Throwable -> L11
        CommonUtils.f(r5, "Failed to close rollouts state file.");
        return;
    L11:
        Throwable th = th;
    L22:
        CommonUtils.f(r4, "Failed to close rollouts state file.");
        throw th;
    L17:
        e = move-exception;
        r5 = null;
        e3 = e;
    L15:
        th = move-exception;
        r4 = 0;
        th = th;
        goto L22
    }

    public void t(String r6, String r7) {
        File r8 = d(r6);
        BufferedWriter r3 = null;
        String r9 = o(r7);     // Catch: Throwable -> L11 Exception -> L13
        BufferedWriter r4 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(r8), f42228b));     // Catch: Throwable -> L11 Exception -> L13
        r4.write(r9);     // Catch: Throwable -> L7 Exception -> L9
        r4.flush();     // Catch: Throwable -> L7 Exception -> L9
        CommonUtils.f(r4, "Failed to close user metadata file.");
        return;
    L9:
        e = e;
        r3 = r4;
    L14:
        Logger.f().l("Error serializing user metadata.", e);     // Catch: Throwable -> L11
        CommonUtils.f(r3, "Failed to close user metadata file.");
        return;
    L7:
        th = th;
        r3 = r4;
    L17:
        CommonUtils.f(r3, "Failed to close user metadata file.");
        throw th;
    L13:
        e = e;
    L11:
        th = th;
        goto L17
    }
}
