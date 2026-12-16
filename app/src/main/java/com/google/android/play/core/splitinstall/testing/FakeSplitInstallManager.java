package com.google.android.play.core.splitinstall.testing;

import ads_mobile_sdk.dh4;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.play.core.splitinstall.SplitInstallException;
import com.google.android.play.core.splitinstall.SplitInstallManager;
import com.google.android.play.core.splitinstall.SplitInstallRequest;
import com.google.android.play.core.splitinstall.SplitInstallSessionState;
import com.google.android.play.core.splitinstall.SplitInstallStateUpdatedListener;
import com.google.android.play.core.splitinstall.internal.zzbs;
import com.google.android.play.core.splitinstall.internal.zzbw;
import com.google.android.play.core.splitinstall.internal.zzbx;
import com.google.android.play.core.splitinstall.internal.zzby;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public class FakeSplitInstallManager implements SplitInstallManager {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final long f34766p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ int f34767q = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f34768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f34769b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.play.core.splitinstall.zzs f34770c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final zzby f34771d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final zzbs f34772e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.play.core.splitinstall.internal.zzt f34773f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.play.core.splitinstall.internal.zzt f34774g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Executor f34775h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.google.android.play.core.splitinstall.zzg f34776i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final File f34777j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final AtomicReference f34778k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Set f34779l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Set f34780m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final AtomicBoolean f34781n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final zzj f34782o;

    static {
        f34766p = TimeUnit.SECONDS.toMillis(1);
    }

    FakeSplitInstallManager(Context r6, File r7, com.google.android.play.core.splitinstall.zzs r8, zzby r9) {
        Executor r3 = com.google.android.play.core.splitcompat.zzd.a();
        zzbs r4 = new zzbs(r6);
        zzj r5 = zzj.f34811a;
        this.f34768a = new Handler(Looper.getMainLooper());
        this.f34778k = new AtomicReference();
        this.f34779l = Collections.synchronizedSet(new HashSet());
        this.f34780m = Collections.synchronizedSet(new HashSet());
        this.f34781n = new AtomicBoolean(false);
        this.f34769b = r6;
        this.f34777j = r7;
        this.f34770c = r8;
        this.f34771d = r9;
        this.f34775h = r3;
        this.f34772e = r4;
        this.f34782o = r5;
        this.f34774g = new com.google.android.play.core.splitinstall.internal.zzt();
        this.f34773f = new com.google.android.play.core.splitinstall.internal.zzt();
        this.f34776i = com.google.android.play.core.splitinstall.zzo.f34918a;
    }

    static /* bridge */ /* synthetic */ void e(FakeSplitInstallManager r3, List r4, List r5, List r6, long r7, boolean r8) {
        r3.q(r4, r5, r6, r7, true);
    }

    static /* bridge */ /* synthetic */ void f(FakeSplitInstallManager r3, List r4, List r5, long r6) {
        r3.s(r4, r5, r6);
    }

    static /* synthetic */ boolean k(FakeSplitInstallManager r8, int r9, int r10) {
        return r8.t(6, r10, null, null, null, null, null);
    }

    private final Task l(final int r3) {
        o(new zzp(r3));
        return Tasks.forException(new SplitInstallException(r3));
    }

    private final com.google.android.play.core.splitinstall.zzk m() {
        PackageInfo r3 = this.f34769b.getPackageManager().getPackageInfo(this.f34769b.getPackageName(), 128);     // Catch: PackageManager.NameNotFoundException -> L8
        com.google.android.play.core.splitinstall.zzk r4 = this.f34770c.a(r3.applicationInfo.metaData);
        if (r4 == null) goto L7;
        return r4;
    L7:
        throw new IllegalStateException("Language information could not be found. Make sure you are using the target application context, not the tests context, and the app is built as a bundle.");
    L8:
        e = move-exception;
        throw new IllegalStateException("App is not found in PackageManager", e);
    }

    private final SplitInstallSessionState n() {
        return (SplitInstallSessionState) this.f34778k.get();
    }

    private final synchronized SplitInstallSessionState o(zzr r4) {
        monitor-enter(this);
        SplitInstallSessionState r3 = n();     // Catch: Throwable -> L13
        SplitInstallSessionState r5 = r4.a(r3);     // Catch: Throwable -> L13
        AtomicReference r6 = this.f34778k;     // Catch: Throwable -> L13
    L5:
        if (dh4.a(r6, r3, r5) == true) goto L6;
        if (r6.get() == r3) goto L5;
        monitor-exit(this);
        return null;
    L6:
        monitor-exit(this);
        return r5;
    L13:
        th = move-exception;
        throw th;
    }

    private static String p(String r3) {
        return r3.split("\\.config\\.", 2)[0];
    }

    private final void q(List r10, List r11, List r12, long r13, boolean r15) {
        this.f34776i.zza().a(r10, new zzq(this, r11, r12, r13, r15, r10));
    }

    private final void r(final SplitInstallSessionState r3) {
        this.f34768a.post(new zzf(this, r3));
    }

    private final void s(List r9, List r10, long r11) {
        this.f34779l.addAll(r9);
        this.f34780m.addAll(r10);
        Long r3 = Long.valueOf(r11);
        t(5, 0, r3, r3, null, null, null);
    }

    private final boolean t(final int r9, final int r10, final Long r11, final Long r12, final List r13, final Integer r14, final List r15) {
        SplitInstallSessionState r16 = o(new zzg(r14, r9, r10, r11, r12, r13, r15));
        if (r16 == null) goto L6;
        r(r16);
        return true;
    L6:
        return false;
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final Task a(SplitInstallRequest r23) {
        final SplitInstallRequest r3 = r23;
        SplitInstallSessionState r4 = o(new zzk(r3));     // Catch: zzbx -> L66
        if (r4 == null) goto L70;
        int r5 = r4.h();     // Catch: zzbx -> L66
        final ArrayList r8 = new ArrayList();
        Iterator r6 = r3.a().iterator();
    L8:
        if (r6.hasNext() == false) goto L10;
        r8.add(((Locale) r6.next()).getLanguage());
        goto L8
    L10:
        HashSet r7 = new HashSet();
        final ArrayList r9 = new ArrayList();
        File[] r10 = this.f34777j.listFiles(zzl.f34813a);
        if (r10 == null) goto L64;
        int r11 = 0;
        long r12 = 0;
    L14:
        if (r11 >= r10.length) goto L50;
        File r14 = r10[r11];
        String r15 = zzbw.a(r14);
        String r13 = p(r15);
        r7.add(r15);
        if (r3.b().contains(r13) == false) goto L40;
        String r16 = p(r15);
        HashSet r17 = new HashSet(this.f34772e.a());
        Map r18 = m().a(Arrays.asList(new String[]{r16}));
        HashSet r19 = new HashSet();
        Iterator r110 = r18.values().iterator();
    L19:
        if (r110.hasNext() == false) goto L21;
        r19.addAll((Set) r110.next());
        r5 = r5;
        goto L19
    L21:
        int r21 = r5;
        HashSet r20 = new HashSet();
        Iterator r22 = r17.iterator();
    L23:
        if (r22.hasNext() == false) goto L29;
        String r24 = (String) r22.next();
        File[] r111 = r10;
        if (r24.contains("_") == false) goto L28;
        r24 = r24.split("_", -1)[0];
    L28:
        r20.add(r24);
        r10 = r111;
        r18 = r18;
        goto L23
    L29:
        File[] r112 = r10;
        r20.addAll(this.f34780m);
        r20.addAll(r8);
        HashSet r25 = new HashSet();
        Iterator r26 = r18.entrySet().iterator();
    L31:
        if (r26.hasNext() == false) goto L36;
        Map.Entry r27 = (Map.Entry) r26.next();
        if (r20.contains(r27.getKey()) == false) goto L31;
        r25.addAll((Collection) r27.getValue());
        goto L31
    L36:
        if (r19.contains(r15) == true) goto L38;
    L48:
        r12 = r12 + r14.length();
        r9.add(r14);
    L49:
        r11 = r11 + 1;
        r3 = r23;
        r10 = r112;
        r5 = r21;
        goto L14
    L38:
        if (r25.contains(r15) == true) goto L48;
    L41:
        List r28 = r23.a();
        ArrayList r29 = new ArrayList(this.f34779l);
        r29.addAll(Arrays.asList(new String[]{"", TtmlNode.RUBY_BASE}));
        Map r30 = m().a(r29);
        Iterator r31 = r28.iterator();
    L43:
        if (r31.hasNext() == false) goto L49;
        Locale r32 = (Locale) r31.next();
        if (r30.containsKey(r32.getLanguage()) == false) goto L43;
        if (((Set) r30.get(r32.getLanguage())).contains(r15) == false) goto L43;
    L40:
        r21 = r5;
        r112 = r10;
        goto L41
    L50:
        int r210 = r5;
        Log.i("FakeSplitInstallManager", "availableSplits " + r7.toString() + " want " + String.valueOf(r23.b()));
        if (r23.b().size() != 1) goto L54;
        Integer r33 = (Integer) ((zzv) this.f34771d.zza()).b().get(r23.b().get(0));
        if (r33 == null) goto L54;
    L55:
        if (r33 == null) goto L59;
        return l(r33.intValue());
    L59:
        if (r7.containsAll(new HashSet(r23.b())) == false) goto L61;
        Long r34 = Long.valueOf(r12);
        List r35 = r23.b();
        Integer r36 = Integer.valueOf(r210);
        t(1, 0, 0L, r34, r35, r36, r8);
        this.f34775h.execute(new zzm(this, r9, r8));
        return Tasks.forResult(r36);
    L61:
        return l(-2);
    L54:
        r33 = ((zzv) this.f34771d.zza()).a();
        goto L55
    L64:
        Log.w("FakeSplitInstallManager", "Specified splits directory does not exist.");
        return l(-5);
    L70:
        return l(-100);
    L66:
        e = move-exception;
        return l(((SplitInstallException) e.f(SplitInstallException.class)).d());
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final void b(SplitInstallStateUpdatedListener r3) {
        this.f34774g.b(r3);
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final void c(SplitInstallStateUpdatedListener r3) {
        this.f34774g.a(r3);
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final Set d() {
        HashSet r3 = new HashSet();
        r3.addAll(this.f34770c.c());
        r3.addAll(this.f34779l);
        return r3;
    }

    final /* synthetic */ void g(final long r16, final List r18, final List r19, final List r20) {
        int r3 = 0;
        long r4 = 0;
    L4:
        if (r3 >= 3) goto L14;
        r4 = Math.min(r16, r4 + (r16 / 3));
        t(2, 0, Long.valueOf(r4), Long.valueOf(r16), null, null, null);
        SystemClock.sleep(f34766p);
        SplitInstallSessionState r5 = n();
        if (r5.i() == 9) goto L13;
        if (r5.i() == 7) goto L20;
        if (r5.i() == 6) goto L21;
        r3 = r3 + 1;
        goto L4
    L21:
        return;
    L20:
        return;
    L13:
        return;
    L14:
        this.f34775h.execute(new zzd(this, r18, r19, r20, r16));
    }

    final /* synthetic */ void h(SplitInstallSessionState r3) {
        this.f34773f.c(r3);
        this.f34774g.c(r3);
    }

    final /* synthetic */ void i(List r9, List r10, List r11, long r12) {
        if (this.f34781n.get() == false) goto L7;
        t(6, -6, null, null, null, null, null);
        return;
    L7:
        if (this.f34776i.zza() == null) goto L10;
        q(r9, r10, r11, r12, false);
        return;
    L10:
        s(r10, r11, r12);
    }

    final /* synthetic */ void j(List r8, final List r9) {
        final ArrayList r4 = new ArrayList();
        final ArrayList r5 = new ArrayList();
        Iterator r10 = r8.iterator();
    L4:
        if (r10.hasNext() == false) goto L6;
        File r3 = (File) r10.next();
        String r6 = zzbw.a(r3);
        Uri r7 = Uri.fromFile(r3);
        Intent r11 = new Intent("android.intent.action.VIEW");
        r11.setDataAndType(r7, this.f34769b.getContentResolver().getType(r7));
        r11.addFlags(1);
        r11.putExtra("module_name", p(r6));
        r11.putExtra("split_id", r6);
        r4.add(r11);
        r5.add(p(zzbw.a(r3)));
        goto L4
    L6:
        SplitInstallSessionState r12 = n();
        if (r12 != null) goto L9;
        return;
    L9:
        final long r13 = r12.j();
        this.f34775h.execute(new zzi(this, r13, r4, r5, r9));
    }
}
