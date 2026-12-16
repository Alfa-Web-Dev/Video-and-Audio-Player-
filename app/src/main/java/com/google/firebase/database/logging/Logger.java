package com.google.firebase.database.logging;

import com.google.android.gms.cast.MediaError;
import com.rareprob.adsengine.ListAdTypeShortCode;

/* JADX INFO: loaded from: classes4.dex */
public interface Logger {

    public static final enum Level extends Enum<Level> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Level f43616a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Level f43617b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Level f43618c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Level f43619d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final Level f43620e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final /* synthetic */ Level[] f43621f = null;

        static {
            f43616a = new Level("DEBUG", 0);
            f43617b = new Level("INFO", 1);
            f43618c = new Level("WARN", 2);
            f43619d = new Level(MediaError.ERROR_TYPE_ERROR, 3);
            f43620e = new Level(ListAdTypeShortCode.NONE, 4);
            f43621f = d();
        }

        private Level(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ Level[] d() {
            return new Level[]{f43616a, f43617b, f43618c, f43619d, f43620e};
        }

        public static Level valueOf(String r3) {
            return (Level) Enum.valueOf(Level.class, r3);
        }

        public static Level[] values() {
            return (Level[]) f43621f.clone();
        }
    }

    void a(Level r3, String r4, String r5, long r6);

    Level getLogLevel();
}
