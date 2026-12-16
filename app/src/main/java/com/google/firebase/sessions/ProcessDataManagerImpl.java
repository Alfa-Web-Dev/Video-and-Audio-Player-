package com.google.firebase.sessions;

import android.content.Context;
import android.os.Process;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Singleton;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@Singleton
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\r\b\u0001\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0015\u001a\u00020\u000f2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\r0\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0017\u001a\u00020\u000f2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\r0\u0012H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ1\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\r0\u00122\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\r\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001b\u0010!\u001a\u00020\u00138VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u001f\u001a\u0004\b\u001d\u0010 R\u001a\u0010&\u001a\u00020\"8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010#\u001a\u0004\b$\u0010%R\u001b\u0010)\u001a\u00020\u00138VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\u001f\u001a\u0004\b(\u0010 R\u001b\u0010,\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001f\u001a\u0004\b*\u0010+R\u0016\u0010.\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010-¨\u0006/"}, d2 = {"Lcom/google/firebase/sessions/ProcessDataManagerImpl;", "Lcom/google/firebase/sessions/ProcessDataManager;", "Landroid/content/Context;", "appContext", "Lcom/google/firebase/sessions/UuidGenerator;", "uuidGenerator", "<init>", "(Landroid/content/Context;Lcom/google/firebase/sessions/UuidGenerator;)V", "", "Lcom/google/firebase/sessions/ProcessDetails;", "j", "()Ljava/util/List;", "processDetails", "Lcom/google/firebase/sessions/ProcessData;", "processData", "", "n", "(Lcom/google/firebase/sessions/ProcessDetails;Lcom/google/firebase/sessions/ProcessData;)Z", "", "", "processDataMap", "c", "(Ljava/util/Map;)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "f", "()V", "e", "(Ljava/util/Map;)Ljava/util/Map;", "a", "Landroid/content/Context;", "Lkotlin/Lazy;", "()Ljava/lang/String;", "myProcessName", "", "I", CampaignEx.JSON_KEY_AD_K, "()I", "myPid", "d", CmcdData.OBJECT_TYPE_MANIFEST, "myUuid", CmcdData.STREAM_TYPE_LIVE, "()Lcom/google/firebase/sessions/ProcessDetails;", "myProcessDetails", "Z", "hasGeneratedSession", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension
public final class ProcessDataManagerImpl implements ProcessDataManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f44825a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Lazy f44826b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f44827c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Lazy f44828d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Lazy f44829e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f44830f;

    public ProcessDataManagerImpl(Context r3, final UuidGenerator r4) {
        Intrinsics.h(r3, "appContext");
        Intrinsics.h(r4, "uuidGenerator");
        this.f44825a = r3;
        this.f44826b = LazyKt.b(new k(this));
        this.f44827c = Process.myPid();
        this.f44828d = LazyKt.b(new l(r4));
        this.f44829e = LazyKt.b(new m(this));
    }

    public static /* synthetic */ ProcessDetails g(ProcessDataManagerImpl r3) {
        return o(r3);
    }

    public static /* synthetic */ String h(ProcessDataManagerImpl r3) {
        return p(r3);
    }

    public static /* synthetic */ String i(UuidGenerator r3) {
        return q(r3);
    }

    private final List j() {
        return ProcessDetailsProvider.f44837a.a(this.f44825a);
    }

    private final ProcessDetails l() {
        return (ProcessDetails) this.f44829e.getValue();
    }

    private final boolean n(ProcessDetails r4, ProcessData r5) {
        if (Intrinsics.c(a(), r4.c()) == false) goto L12;
        if (r4.b() == r5.a()) goto L7;
    L10:
        return true;
    L7:
        if (Intrinsics.c(m(), r5.b()) == false) goto L10;
        return false;
    L12:
        if (r4.b() == r5.a()) goto L14;
        return true;
    L14:
        return false;
    }

    private static final ProcessDetails o(ProcessDataManagerImpl r3) {
        return ProcessDetailsProvider.f44837a.b(r3.f44825a);
    }

    private static final String p(ProcessDataManagerImpl r3) {
        return r3.l().c();
    }

    private static final String q(UuidGenerator r3) {
        String r4 = r3.next().toString();
        Intrinsics.g(r4, "toString(...)");
        return r4;
    }

    @Override // com.google.firebase.sessions.ProcessDataManager
    public String a() {
        return (String) this.f44826b.getValue();
    }

    @Override // com.google.firebase.sessions.ProcessDataManager
    public boolean b(Map r4) {
        Intrinsics.h(r4, "processDataMap");
        ProcessData r5 = (ProcessData) r4.get(a());
        if (r5 != null) goto L6;
        return true;
    L6:
        if (r5.a() == k()) goto L8;
    L12:
        return true;
    L8:
        if (Intrinsics.c(r5.b(), m()) == false) goto L12;
        return false;
    }

    @Override // com.google.firebase.sessions.ProcessDataManager
    public boolean c(Map r7) {
        Intrinsics.h(r7, "processDataMap");
        if (this.f44830f == false) goto L5;
        return false;
    L5:
        List r3 = j();
        ArrayList r4 = new ArrayList();
        Iterator r5 = r3.iterator();
    L7:
        if (r5.hasNext() == false) goto L15;
        ProcessDetails r6 = (ProcessDetails) r5.next();
        ProcessData r8 = (ProcessData) r7.get(r6.c());
        if (r8 == null) goto L11;
        Pair r9 = new Pair(r6, r8);
    L12:
        if (r9 == null) goto L7;
        r4.add(r9);
        goto L7
    L11:
        r9 = null;
        goto L12
    L15:
        if (r4.isEmpty() == false) goto L17;
        return true;
    L17:
        Iterator r10 = r4.iterator();
    L19:
        if (r10.hasNext() == false) goto L23;
        Pair r11 = (Pair) r10.next();
        if (n((ProcessDetails) r11.d(), (ProcessData) r11.g()) == true) goto L19;
        return false;
    L23:
        return true;
    }

    @Override // com.google.firebase.sessions.ProcessDataManager
    public Map d() {
        return ProcessDataManager.DefaultImpls.a(this);
    }

    @Override // com.google.firebase.sessions.ProcessDataManager
    public Map e(Map r5) {
        if (r5 == null) goto L9;
        Map r6 = MapsKt.C(r5);
        if (r6 == null) goto L9;
        r6.put(a(), new ProcessData(Process.myPid(), m()));
        Map r7 = MapsKt.y(r6);
        if (r7 == null) goto L9;
        return r7;
    L9:
        return MapsKt.f(TuplesKt.a(a(), new ProcessData(Process.myPid(), m())));
    }

    @Override // com.google.firebase.sessions.ProcessDataManager
    public void f() {
        this.f44830f = true;
    }

    public int k() {
        return this.f44827c;
    }

    public String m() {
        return (String) this.f44828d.getValue();
    }
}
