package com.google.firebase.database;

import com.google.android.gms.cast.MediaError;
import com.rareprob.adsengine.ListAdTypeShortCode;

/* JADX INFO: loaded from: classes4.dex */
public interface Logger {

    public static final enum Level extends Enum<Level> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Level f42864a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Level f42865b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Level f42866c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Level f42867d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final Level f42868e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final /* synthetic */ Level[] f42869f = null;

        static {
            f42864a = new Level("DEBUG", 0);
            f42865b = new Level("INFO", 1);
            f42866c = new Level("WARN", 2);
            f42867d = new Level(MediaError.ERROR_TYPE_ERROR, 3);
            f42868e = new Level(ListAdTypeShortCode.NONE, 4);
            f42869f = d();
        }

        private Level(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ Level[] d() {
            return new Level[]{f42864a, f42865b, f42866c, f42867d, f42868e};
        }

        public static Level valueOf(String r3) {
            return (Level) Enum.valueOf(Level.class, r3);
        }

        public static Level[] values() {
            return (Level[]) f42869f.clone();
        }
    }
}
