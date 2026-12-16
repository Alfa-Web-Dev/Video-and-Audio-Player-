package com.bytedance.sdk.component.adexpress.qam.nf;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import android.util.Log;
import android.util.LruCache;
import androidx.mediarouter.media.MediaRouter;
import com.google.android.gms.cast.MediaError;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class wc {
    private static volatile wc nf = null;
    public static int qam = 20;
    private volatile ConcurrentHashMap<String, com.bytedance.sdk.component.adexpress.qam.lej.lej> jdl;
    private Set<String> lej;
    private LruCache<String, com.bytedance.sdk.component.adexpress.qam.lej.nf> no;
    private final Object sh;
    private AtomicBoolean wc;

    static {
    }

    private wc() {
        this.sh = new Object();
        this.wc = new AtomicBoolean(false);
        final int r3 = qam;
        this.no = new AnonymousClass1(this, r3);
        this.lej = Collections.synchronizedSet(new HashSet());
    }

    public static void qam(int r3) {
        qam = r3;
    }

    private void sh(String r3) {
        if (TextUtils.isEmpty(r3) == true) goto L21;
        LruCache<String, com.bytedance.sdk.component.adexpress.qam.lej.nf> r4 = this.no;
        if (r4 != null) goto L8;
        return;
    L8:
        if (r4.size() <= 0) goto L22;
        Object r5 = this.sh;
        monitor-enter(r5);
        this.no.remove(r3);     // Catch: Throwable -> L15
        monitor-exit(r5);     // Catch: Throwable -> L15
        return;
    L15:
        th = move-exception;
        throw th;
    L22:
        return;
    }

    void lej(String r5) {
    L15:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJsyYdD2VjCEqErU+s=", "b+M9mSe+QcKMWtJP", "SesgmhW5XcKNWvNcmBA=", 395);
        return;
    L3:
        if (this.jdl != null) goto L5;
        return;
    L5:
        if (this.jdl.isEmpty() == true) goto L24;
        com.bytedance.sdk.component.adexpress.qam.lej.lej r3 = this.jdl.get(r5);     // Catch: Throwable -> L15
        if (r3 != null) goto L11;
        return;
    L11:
        if (TextUtils.isEmpty(r3.qam()) == false) goto L13;
    L17:
        this.jdl.remove(r5);     // Catch: Throwable -> L15
        return;
    L13:
        if (com.bytedance.sdk.component.adexpress.qam.qam.qam.qam().wc() == null) goto L17;
        com.bytedance.sdk.component.adexpress.qam.qam.qam.qam().wc();     // Catch: Throwable -> L15
        goto L17
    }

    Set<String> nf(String r12) {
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
            this = this;
            boolean r0 = android.text.TextUtils.isEmpty(r12)
            r1 = 0
            if (r0 != 0) goto L6d
            com.bytedance.sdk.component.adexpress.qam.qam.qam r0 = com.bytedance.sdk.component.adexpress.qam.qam.qam.qam()
            com.bytedance.sdk.component.adexpress.qam.qam.nf r0 = r0.nf()
            if (r0 != 0) goto L12
            goto L6d
        L12:
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            com.bytedance.sdk.component.adexpress.qam.qam.qam r2 = com.bytedance.sdk.component.adexpress.qam.qam.qam.qam()
            com.bytedance.sdk.component.adexpress.qam.qam.nf r3 = r2.nf()
            java.lang.String[] r7 = new java.lang.String[]{r12}
            r9 = 0
            r10 = 0
            java.lang.String r4 = "template_diff_new"
            r5 = 0
            java.lang.String r6 = "rit=?"
            r8 = 0
            android.database.Cursor r12 = r3.qam(r4, r5, r6, r7, r8, r9, r10)
            if (r12 == 0) goto L6d
            boolean r2 = r12.moveToFirst()     // Catch: java.lang.Throwable -> L4e java.lang.Exception -> L50
            if (r2 == 0) goto L52
        L37:
            java.lang.String r2 = "id"
            int r2 = r12.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L4e java.lang.Exception -> L50
            java.lang.String r2 = r12.getString(r2)     // Catch: java.lang.Throwable -> L4e java.lang.Exception -> L50
            r0.add(r2)     // Catch: java.lang.Throwable -> L4e java.lang.Exception -> L50
            boolean r2 = r12.moveToNext()     // Catch: java.lang.Throwable -> L4e java.lang.Exception -> L50
            if (r2 != 0) goto L37
            r12.close()
            return r0
        L4e:
            r0 = move-exception
            goto L69
        L50:
            r0 = move-exception
            goto L56
        L52:
            r12.close()
            goto L6d
        L56:
            java.lang.String r2 = "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJsyYdD2VjCEqErU+s="
            java.lang.String r3 = "b+M9mSe+QcKMWtJP"
            java.lang.String r4 = "XOs5oQaxecuBXtJ0iDeyJ1bcJIE="
            r5 = 204(0xcc, float:2.86E-43)
            com.bytedance.sdk.openadsdk.gow.lej.qam(r0, r2, r3, r4, r5)     // Catch: java.lang.Throwable -> L4e
            java.lang.String r2 = "TmplDbHelper"
            java.lang.String r3 = ""
            android.util.Log.e(r2, r3, r0)     // Catch: java.lang.Throwable -> L4e
            goto L52
        L69:
            r12.close()
            throw r0
        L6d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.adexpress.qam.nf.wc.nf(java.lang.String):java.util.Set");
    }

    public static wc qam() {
        if (nf != null) goto L16;
        monitor-enter(wc.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (nf != null) goto L11;
        nf = new wc();     // Catch: Throwable -> L9
    L11:
        monitor-exit(wc.class);     // Catch: Throwable -> L9
    L16:
        return nf;
    }

    public static String lej() {
        return new StringBuilder("CREATE TABLE IF NOT EXISTS template_diff_new (_id INTEGER PRIMARY KEY AUTOINCREMENT,rit TEXT ,id TEXT UNIQUE,md5 TEXT ,url TEXT , data TEXT , version TEXT , update_time TEXT)").toString();
    }

    com.bytedance.sdk.component.adexpress.qam.lej.nf qam(String r11) {
        if (TextUtils.isEmpty(r11) == false) goto L5;
    L41:
        return null;
    L5:
        if (com.bytedance.sdk.component.adexpress.qam.qam.qam.qam().nf() == null) goto L41;
        Object r3 = this.sh;
        monitor-enter(r3);
        com.bytedance.sdk.component.adexpress.qam.lej.nf r4 = this.no.get(String.valueOf(r11));     // Catch: Throwable -> L37
        monitor-exit(r3);     // Catch: Throwable -> L37
        if (r4 == null) goto L13;
        return r4;
    L13:
        Cursor r12 = com.bytedance.sdk.component.adexpress.qam.qam.qam.qam().nf().qam("template_diff_new", null, "id=?", new String[]{r11}, null, null, null);
        if (r12 != null) goto L44;
    L36:
        return null;
    L44:
    L25:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJsyYdD2VjCEqErU+s=", "b+M9mSe+QcKMWtJP", "XOs5oQaxecuBXtI=", Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE);     // Catch: Throwable -> L33
    L30:
        r12.close();
    L33:
        th = move-exception;
        r12.close();
        throw th;
    L16:
        if (r12.moveToFirst() == false) goto L30;
    L17:
        String r5 = r12.getString(r12.getColumnIndex("rit"));     // Catch: Throwable -> L25
        String r6 = r12.getString(r12.getColumnIndex("id"));     // Catch: Throwable -> L25
        String r7 = r12.getString(r12.getColumnIndex("md5"));     // Catch: Throwable -> L25
        String r8 = r12.getString(r12.getColumnIndex("url"));     // Catch: Throwable -> L25
        String r9 = r12.getString(r12.getColumnIndex("data"));     // Catch: Throwable -> L25
        String r10 = r12.getString(r12.getColumnIndex("version"));     // Catch: Throwable -> L25
        Long r13 = Long.valueOf(r12.getLong(r12.getColumnIndex("update_time")));     // Catch: Throwable -> L25
        com.bytedance.sdk.component.adexpress.qam.lej.nf r14 = new com.bytedance.sdk.component.adexpress.qam.lej.nf().qam(r5).nf(r6).lej(r7).sh(r8).jdl(r9).wc(r10).qam(r13);     // Catch: Throwable -> L25
        Object r15 = this.sh;     // Catch: Throwable -> L25
        monitor-enter(r15);     // Catch: Throwable -> L25
        this.no.put(r6, r14);     // Catch: Throwable -> L27
        monitor-exit(r15);     // Catch: Throwable -> L27
        this.lej.add(r6);     // Catch: Throwable -> L25
        if (r12.moveToNext() == true) goto L17;
        r12.close();
        return r14;
    L27:
        th = move-exception;
        throw th;     // Catch: Throwable -> L25
    L37:
        th = move-exception;
        throw th;
    }

    List<com.bytedance.sdk.component.adexpress.qam.lej.nf> nf() {
        if (com.bytedance.sdk.component.adexpress.qam.qam.qam.qam().nf() != null) goto L6;
        return null;
    L6:
        boolean r3 = this.wc.get();
        this.wc.set(true);
        ArrayList r4 = new ArrayList();
        Cursor r5 = com.bytedance.sdk.component.adexpress.qam.qam.qam.qam().nf().qam("template_diff_new", null, null, null, null, null, null);
        if (r5 != null) goto L41;
        return r4;
    L41:
    L21:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJsyYdD2VjCEqErU+s=", "b+M9mSe+QcKMWtJP", "XOs5tA+wXcKNWttcmBQ=", MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_CHANGED);     // Catch: Throwable -> L35
        r5.close();
        return r4;
    L35:
        th = move-exception;
        r5.close();
        throw th;
    L9:
        if (r5.moveToNext() == false) goto L30;
        String r6 = r5.getString(r5.getColumnIndex("rit"));     // Catch: Throwable -> L21
        String r7 = r5.getString(r5.getColumnIndex("id"));     // Catch: Throwable -> L21
        String r8 = r5.getString(r5.getColumnIndex("md5"));     // Catch: Throwable -> L21
        String r9 = r5.getString(r5.getColumnIndex("url"));     // Catch: Throwable -> L21
        String r10 = r5.getString(r5.getColumnIndex("data"));     // Catch: Throwable -> L21
        String r11 = r5.getString(r5.getColumnIndex("version"));     // Catch: Throwable -> L21
        Long r12 = Long.valueOf(r5.getLong(r5.getColumnIndex("update_time")));     // Catch: Throwable -> L21
        r4.add(new com.bytedance.sdk.component.adexpress.qam.lej.nf().qam(r6).nf(r7).lej(r8).sh(r9).jdl(r10).wc(r11).qam(r12));     // Catch: Throwable -> L21
        Object r13 = this.sh;     // Catch: Throwable -> L21
        monitor-enter(r13);     // Catch: Throwable -> L21
        this.no.put(r7, (com.bytedance.sdk.component.adexpress.qam.lej.nf) r4.get(r4.size() - 1));     // Catch: Throwable -> L27
        monitor-exit(r13);     // Catch: Throwable -> L27
        this.lej.add(r7);     // Catch: Throwable -> L21
        if (r3 == true) goto L41;
        if (com.bytedance.sdk.component.adexpress.qam.qam.qam.qam().wc() == null) goto L41;
        if (this.jdl != null) goto L23;
        this.jdl = new ConcurrentHashMap();     // Catch: Throwable -> L21
    L23:
        if (r7 == null) goto L41;
        if (this.jdl.contains(r7) == true) goto L41;
        this.jdl.put(r7, new com.bytedance.sdk.component.adexpress.qam.lej.lej(r6, r7, r8));     // Catch: Throwable -> L21
        goto L41
    L27:
        th = move-exception;
        throw th;     // Catch: Throwable -> L21
    L30:
        r5.close();
        return r4;
    }

    void qam(com.bytedance.sdk.component.adexpress.qam.lej.nf r10, boolean r11) {
        if (r10 != null) goto L4;
        return;
    L4:
        if (com.bytedance.sdk.component.adexpress.qam.qam.qam.qam().nf() != null) goto L7;
        return;
    L7:
        if (TextUtils.isEmpty(r10.nf()) == true) goto L64;
        Cursor r3 = com.bytedance.sdk.component.adexpress.qam.qam.qam.qam().nf().qam("template_diff_new", null, "id=?", new String[]{r10.nf()}, null, null, null);
        if (r3 != null) goto L12;
    L14:
        boolean r4 = false;
    L15:
        String r5 = null;
        if (r3 != null) goto L59;
    L25:
        ContentValues r6 = new ContentValues();
        r6.put("rit", r10.qam());
        r6.put("id", r10.nf());
        r6.put("md5", r10.lej());
        r6.put("url", r10.sh());
        r6.put("data", r10.jdl());
        r6.put("version", r10.wc());
        r6.put("update_time", r10.no());
        if (r4 == false) goto L28;
        com.bytedance.sdk.component.adexpress.qam.qam.qam.qam().nf().qam("template_diff_new", r6, "id=?", new String[]{r10.nf()});
    L29:
        Object r7 = this.sh;
        monitor-enter(r7);
        this.no.put(r10.nf(), r10);     // Catch: Throwable -> L50
        monitor-exit(r7);     // Catch: Throwable -> L50
        this.lej.add(r10.nf());
        if (r11 == true) goto L61;
    L41:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJsyYdD2VjCEqErU+s=", "b+M9mSe+QcKMWtJP", "UuA+kBGoRtW1WtNcmBSULVb+IZQXuQ==", MediaError.DetailedErrorCode.SMOOTH_NETWORK);
        return;
    L36:
        if (com.bytedance.sdk.component.adexpress.qam.qam.qam.qam().wc() != null) goto L39;
        return;
    L39:
        if (this.jdl != null) goto L43;
        this.jdl = new ConcurrentHashMap();     // Catch: Throwable -> L41
    L43:
        com.bytedance.sdk.component.adexpress.qam.lej.lej r12 = new com.bytedance.sdk.component.adexpress.qam.lej.lej(r10.qam(), r10.nf(), r10.lej());     // Catch: Throwable -> L41
        this.jdl.put(r10.nf(), r12);     // Catch: Throwable -> L41
        if (r5 == null) goto L46;
        com.bytedance.sdk.component.adexpress.qam.qam.qam.qam().wc();     // Catch: Throwable -> L41
        r12.nf();     // Catch: Throwable -> L41
    L46:
        com.bytedance.sdk.component.adexpress.qam.qam.qam.qam().wc();     // Catch: Throwable -> L41
        r10.qam();     // Catch: Throwable -> L41
        return;
    L61:
        return;
    L50:
        th = move-exception;
        throw th;
    L28:
        com.bytedance.sdk.component.adexpress.qam.qam.qam.qam().nf().qam("template_diff_new", r6);
        goto L29
    L59:
    L20:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJsyYdD2VjCEqErU+s=", "b+M9mSe+QcKMWtJP", "UuA+kBGoRtW1WtNcmBSULVb+IZQXuQ==", 295);
        goto L25
    L18:
        if (r3.moveToFirst() == false) goto L22;
        r5 = r3.getString(r3.getColumnIndex("rit"));     // Catch: Throwable -> L20
    L22:
        r3.close();     // Catch: Throwable -> L20
        goto L25
    L12:
        if (r3.getCount() <= 0) goto L14;
        r4 = true;
        goto L15
    }

    void qam(Set<String> r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        if (r6.isEmpty() == false) goto L6;
        return;
    L6:
        if (com.bytedance.sdk.component.adexpress.qam.qam.qam.qam().nf() == null) goto L18;
        String[] r7 = (String[]) r6.toArray(new String[r6.size()]);
        if (r7.length <= 0) goto L17;
        int r3 = 0;
    L12:
        if (r3 >= r7.length) goto L19;
        sh(r7[r3]);
        com.bytedance.sdk.component.adexpress.qam.qam.qam.qam().nf().qam("template_diff_new", "id=?", new String[]{r7[r3]});
        lej(r7[r3]);
        r3 = r3 + 1;
        goto L12
    L19:
        return;
    L17:
        return;
    }
}
