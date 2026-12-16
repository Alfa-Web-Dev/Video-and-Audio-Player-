package com.bykv.vk.openvk.preload.geckox.a;

import com.bykv.vk.openvk.preload.geckox.utils.f;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class c {
    public static void a(final String r3) {
        f.a().execute(new AnonymousClass1(r3));
    }

    public static boolean b(String r4) {
        StringBuilder r3 = new StringBuilder();     // Catch: Throwable -> L16
        r3.append(r4);     // Catch: Throwable -> L16
        String r5 = File.separator;     // Catch: Throwable -> L16
        r3.append(r5);     // Catch: Throwable -> L16
        r3.append("update.lock");     // Catch: Throwable -> L16
        com.bykv.vk.openvk.preload.geckox.f.a r6 = com.bykv.vk.openvk.preload.geckox.f.a.a(r3.toString());     // Catch: Throwable -> L16
        if (r6 != null) goto L19;
        return true;
    L19:
        com.bykv.vk.openvk.preload.geckox.f.b r7 = com.bykv.vk.openvk.preload.geckox.f.b.a(r4 + r5 + "select.lock");     // Catch: Throwable -> L10
        com.bykv.vk.openvk.preload.geckox.utils.b.c(new File(r4));     // Catch: Throwable -> L18
    L8:
        r7.a();     // Catch: Throwable -> L10
        r6.a();     // Catch: Throwable -> L16
        return true;
    L10:
        th = move-exception;
        r6.a();     // Catch: Throwable -> L16
        throw th;     // Catch: Throwable -> L16
    L16:
        return false;
    }

    static /* synthetic */ void c(String r4) throws Exception {
        StringBuilder r3 = new StringBuilder();
        r3.append(r4);
        String r5 = File.separator;
        r3.append(r5);
        r3.append("update.lock");
        com.bykv.vk.openvk.preload.geckox.f.a r6 = com.bykv.vk.openvk.preload.geckox.f.a.a(r3.toString());
        if (r6 != null) goto L40;
        return;
    L40:
        com.bykv.vk.openvk.preload.geckox.f.b r7 = com.bykv.vk.openvk.preload.geckox.f.b.a(r4 + r5 + "select.lock");     // Catch: Throwable -> L28
        File[] r8 = new File(r4).listFiles(new AnonymousClass2());     // Catch: Throwable -> L13
        if (r8 != null) goto L8;
    L15:
        List<File> r9 = null;
    L16:
        if (r9 != null) goto L18;
    L30:
        r7.a();     // Catch: Throwable -> L28
        r6.a();
        return;
    L18:
        if (r9.isEmpty() == true) goto L30;
        Iterator<File> r10 = r9.iterator();     // Catch: Throwable -> L13
    L21:
        if (r10.hasNext() == false) goto L25;
        com.bykv.vk.openvk.preload.geckox.f.c.c(r10.next().getAbsolutePath() + File.separator + "using.lock");     // Catch: Throwable -> L13
        goto L21
    L25:
        r7.a();     // Catch: Throwable -> L28
        r6.a();
        return;
    L8:
        if (r8.length == 0) goto L15;
        if (r8.length == 1) goto L15;
        r9 = a(r8);     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        r7.a();     // Catch: Throwable -> L28
        throw th;     // Catch: Throwable -> L28
    L28:
        th = move-exception;
        r6.a();
        throw th;
    }

    private static List<File> a(File[] r14) {
        ArrayList r3 = new ArrayList();
        ArrayList r4 = new ArrayList();
        int r5 = r14.length;
        File r6 = null;
        long r8 = -1;
        int r7 = 0;
    L4:
        if (r7 >= r5) goto L23;
        File r11 = r14[r7];
        String r12 = r11.getName();
        if (r12.endsWith("--updating") == false) goto L9;
        r3.add(r11);
    L22:
        r7 = r7 + 1;
        goto L4
    L9:
        if (r12.endsWith("--pending-delete") == false) goto L43;
        a(r11);
        goto L22
    L43:
        long r13 = Long.parseLong(r12);     // Catch: Exception -> L38
        if (r13 <= r8) goto L19;
        if (r6 != null) goto L41;
    L18:
        r6 = r11;
        r8 = r13;
        goto L22
    L41:
        r4.add(r6);     // Catch: Exception -> L17
    L17:
        r8 = r13;
        goto L21
    L19:
        r4.add(r11);     // Catch: Exception -> L38
    L21:
        a(r11);
        goto L22
    L23:
        Iterator r15 = r3.iterator();
    L25:
        if (r15.hasNext() == false) goto L37;
        File r9 = (File) r15.next();
        String r10 = r9.getName();
        int r16 = r10.indexOf("--updating");
        if (r16 == (-1)) goto L28;
        long r17 = Long.parseLong(r10.substring(0, r16));     // Catch: NumberFormatException -> L32
    L35:
        if (r17 > r8) goto L25;
        a(r9);
    L32:
        e = move-exception;
        e.printStackTrace();
        r17 = -1;
        goto L35
    L28:
        a(r9);
        goto L25
    L37:
        return r4;
    }

    private static void a(final File r3) {
        com.bykv.vk.openvk.preload.geckox.utils.c.a().execute(new AnonymousClass3(r3));
    }
}
