package com.google.firebase.logger;

import androidx.annotation.VisibleForTesting;
import com.google.android.gms.cast.MediaError;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\b&\u0018\u0000 \u00022\u00020\u0001:\u0004\u0003\u0004\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/google/firebase/logger/Logger;", "", "a", "AndroidLogger", "FakeLogger", "Level", "Companion", "com.google.firebase-firebase-common"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class Logger {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Companion f44175a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ConcurrentHashMap f44176b = null;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/google/firebase/logger/Logger$AndroidLogger;", "Lcom/google/firebase/logger/Logger;", "com.google.firebase-firebase-common"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension
    private static final class AndroidLogger extends Logger {

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f44177a = null;

            static {
                int[] r3 = new int[Level.values().length];
                r3[Level.f44178b.ordinal()] = 1;     // Catch: NoSuchFieldError -> L10
            L15:
                r3[Level.f44179c.ordinal()] = 2;     // Catch: NoSuchFieldError -> L11
            L23:
                r3[Level.f44180d.ordinal()] = 3;     // Catch: NoSuchFieldError -> L12
            L17:
                r3[Level.f44181e.ordinal()] = 4;     // Catch: NoSuchFieldError -> L13
            L19:
                r3[Level.f44182f.ordinal()] = 5;     // Catch: NoSuchFieldError -> L14
            L8:
                f44177a = r3;
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/google/firebase/logger/Logger$Companion;", "", "<init>", "()V", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lcom/google/firebase/logger/Logger;", "loggers", "Ljava/util/concurrent/ConcurrentHashMap;", "com.google.firebase-firebase-common"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/google/firebase/logger/Logger$FakeLogger;", "Lcom/google/firebase/logger/Logger;", "com.google.firebase-firebase-common"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @VisibleForTesting
    @SourceDebugExtension
    public static final class FakeLogger extends Logger {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/google/firebase/logger/Logger$Level;", "", "", HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, "<init>", "(Ljava/lang/String;II)V", "a", "I", "getPriority$com_google_firebase_firebase_common", "()I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "d", "e", "f", "com.google.firebase-firebase-common"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final enum Level extends Enum<Level> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Level f44178b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Level f44179c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Level f44180d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final Level f44181e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final Level f44182f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final /* synthetic */ Level[] f44183g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f44184h = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f44185a;

        static {
            f44178b = new Level("VERBOSE", 0, 2);
            f44179c = new Level("DEBUG", 1, 3);
            f44180d = new Level("INFO", 2, 4);
            f44181e = new Level("WARN", 3, 5);
            f44182f = new Level(MediaError.ERROR_TYPE_ERROR, 4, 6);
            Level[] r3 = d();
            f44183g = r3;
            f44184h = EnumEntriesKt.a(r3);
        }

        private Level(String r3, int r4, int r5) {
            super(r3, r4);
            this.f44185a = r5;
        }

        private static final /* synthetic */ Level[] d() {
            return new Level[]{f44178b, f44179c, f44180d, f44181e, f44182f};
        }

        public static Level valueOf(String r3) {
            return (Level) Enum.valueOf(Level.class, r3);
        }

        public static Level[] values() {
            return (Level[]) f44183g.clone();
        }
    }

    static {
        f44175a = new Companion(null);
        f44176b = new ConcurrentHashMap();
    }
}
