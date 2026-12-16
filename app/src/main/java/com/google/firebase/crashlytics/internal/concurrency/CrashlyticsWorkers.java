package com.google.firebase.crashlytics.internal.concurrency;

import android.os.Looper;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.firebase.crashlytics.internal.Logger;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 \u00112\u00020\u0001:\u0001\u0012B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\tR\u0014\u0010\u000e\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\r\u0010\tR\u0014\u0010\u0010\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/google/firebase/crashlytics/internal/concurrency/CrashlyticsWorkers;", "", "Ljava/util/concurrent/ExecutorService;", "backgroundExecutorService", "blockingExecutorService", "<init>", "(Ljava/util/concurrent/ExecutorService;Ljava/util/concurrent/ExecutorService;)V", "Lcom/google/firebase/crashlytics/internal/concurrency/CrashlyticsWorker;", "a", "Lcom/google/firebase/crashlytics/internal/concurrency/CrashlyticsWorker;", "common", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "diskWrite", "c", "dataCollect", "d", "network", "e", "Companion", "com.google.firebase-firebase-crashlytics"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CrashlyticsWorkers {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Companion f42195e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static boolean f42196f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CrashlyticsWorker f42197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CrashlyticsWorker f42198b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CrashlyticsWorker f42199c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CrashlyticsWorker f42200d;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0006J+\u0010\u000e\u001a\u00020\r2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0012\u0010\u0003R\u001c\u0010\u0016\u001a\n \u0013*\u0004\u0018\u00010\u000b0\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R(\u0010\u0017\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0017\u0010\u0018\u0012\u0004\b\u001c\u0010\u0003\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/google/firebase/crashlytics/internal/concurrency/CrashlyticsWorkers$Companion;", "", "<init>", "()V", "", "r", "()Z", CampaignEx.JSON_KEY_AD_Q, "p", "Lkotlin/Function0;", "isCorrectThread", "", "failureMessage", "", CmcdData.OBJECT_TYPE_MANIFEST, "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", CampaignEx.JSON_KEY_AD_K, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "g", "kotlin.jvm.PlatformType", "o", "()Ljava/lang/String;", "threadName", "enforcement", "Z", "n", CmcdData.STREAMING_FORMAT_SS, "(Z)V", "getEnforcement$annotations", "com.google.firebase-firebase-crashlytics"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public static /* synthetic */ String a() {
            return l();
        }

        public static /* synthetic */ String b() {
            return j();
        }

        public static /* synthetic */ String c() {
            return h();
        }

        public static final /* synthetic */ boolean d(Companion r3) {
            return r3.p();
        }

        public static final /* synthetic */ boolean e(Companion r3) {
            return r3.q();
        }

        public static final /* synthetic */ boolean f(Companion r3) {
            return r3.r();
        }

        private static final String h() {
            return "Must be called on a background thread, was called on " + CrashlyticsWorkers.f42195e.o() + '.';
        }

        private static final String j() {
            return "Must be called on a blocking thread, was called on " + CrashlyticsWorkers.f42195e.o() + '.';
        }

        private static final String l() {
            return "Must not be called on a main thread, was called on " + CrashlyticsWorkers.f42195e.o() + '.';
        }

        private final void m(Function0 r3, Function0 r4) {
            if (((Boolean) r3.invoke()).booleanValue() == true) goto L6;
            Logger.f().b((String) r4.invoke());
            n();
            return;
        }

        private final String o() {
            return Thread.currentThread().getName();
        }

        private final boolean p() {
            String r3 = o();
            Intrinsics.g(r3, "<get-threadName>(...)");
            return StringsKt.g0(r3, "Firebase Background Thread #", false, 2, null);
        }

        private final boolean q() {
            String r3 = o();
            Intrinsics.g(r3, "<get-threadName>(...)");
            return StringsKt.g0(r3, "Firebase Blocking Thread #", false, 2, null);
        }

        private final boolean r() {
            if (Looper.getMainLooper().isCurrentThread() == true) goto L6;
            return true;
        L6:
            return false;
        }

        public final void g() {
            m(new CrashlyticsWorkers$Companion$checkBackgroundThread$1(this), new d());
        }

        public final void i() {
            m(new CrashlyticsWorkers$Companion$checkBlockingThread$1(this), new f());
        }

        public final void k() {
            m(new CrashlyticsWorkers$Companion$checkNotMainThread$1(this), new e());
        }

        public final boolean n() {
            return CrashlyticsWorkers.a();
        }

        public final void s(boolean r3) {
            CrashlyticsWorkers.b(r3);
        }

        private Companion() {
        }
    }

    static {
        f42195e = new Companion(null);
    }

    public CrashlyticsWorkers(ExecutorService r3, ExecutorService r4) {
        Intrinsics.h(r3, "backgroundExecutorService");
        Intrinsics.h(r4, "blockingExecutorService");
        this.f42197a = new CrashlyticsWorker(r3);
        this.f42198b = new CrashlyticsWorker(r3);
        this.f42199c = new CrashlyticsWorker(r3);
        this.f42200d = new CrashlyticsWorker(r4);
    }

    public static final /* synthetic */ boolean a() {
        return f42196f;
    }

    public static final /* synthetic */ void b(boolean r3) {
        f42196f = r3;
    }

    public static final void c() {
        f42195e.g();
    }

    public static final void d() {
        f42195e.i();
    }

    public static final void e() {
        f42195e.k();
    }

    public static final void f(boolean r3) {
        f42195e.s(r3);
    }
}
