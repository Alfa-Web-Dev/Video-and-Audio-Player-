package com.bytedance.sdk.component.qgq.lej;

import com.google.android.gms.cast.MediaError;

/* JADX INFO: loaded from: classes2.dex */
public class sh {
    private nf nf;
    private qam qam;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.qgq.lej.sh$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static class lej {
        private static final sh qam = null;

        static {
            qam = new sh(null);
        }

        static /* synthetic */ sh qam() {
            return qam;
        }
    }

    public interface nf {
    }

    public static final enum qam extends Enum<qam> {
        private static final /* synthetic */ qam[] jdl = null;
        public static final qam lej = null;
        public static final qam nf = null;
        public static final qam qam = null;
        public static final qam sh = null;

        static {
            qam r3 = new qam("DEBUG", 0);
            qam = r3;
            qam r4 = new qam("INFO", 1);
            nf = r4;
            qam r5 = new qam(MediaError.ERROR_TYPE_ERROR, 2);
            lej = r5;
            qam r6 = new qam("OFF", 3);
            sh = r6;
            jdl = new qam[]{r3, r4, r5, r6};
        }

        private qam(String r3, int r4) {
            super(r3, r4);
        }

        public static qam valueOf(String r3) {
            return (qam) Enum.valueOf(qam.class, r3);
        }

        public static qam[] values() {
            return (qam[]) jdl.clone();
        }
    }

    /* synthetic */ sh(AnonymousClass1 r3) {
        this();
    }

    public static void qam(qam r3) {
        monitor-enter(sh.class);
        lej.qam().qam = r3;     // Catch: Throwable -> L7
        monitor-exit(sh.class);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    private sh() {
        this.qam = qam.sh;
        this.nf = new com.bytedance.sdk.component.qgq.lej.nf();
    }
}
