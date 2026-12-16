package androidx.test.internal.util;

import androidx.annotation.VisibleForTesting;
import com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource;
import cz.msebera.android.httpclient.message.TokenParser;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;

/* JADX INFO: loaded from: classes2.dex */
public final class ProcSummary {
    public final String cmdline;
    public final String name;
    public final String parent;
    public final String pid;
    public final String realUid;
    public final long startTime;

    /* JADX INFO: renamed from: androidx.test.internal.util.ProcSummary$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    @VisibleForTesting
    static class Builder {
        private String cmdline;
        private String name;
        private String parent;
        private String pid;
        private String realUid;
        private long startTime;

        Builder() {
        }

        static /* synthetic */ String access$000(Builder r3) {
            return r3.name;
        }

        static /* synthetic */ String access$100(Builder r3) {
            return r3.pid;
        }

        static /* synthetic */ String access$200(Builder r3) {
            return r3.realUid;
        }

        static /* synthetic */ String access$300(Builder r3) {
            return r3.parent;
        }

        static /* synthetic */ String access$400(Builder r3) {
            return r3.cmdline;
        }

        static /* synthetic */ long access$500(Builder r3) {
            return r3.startTime;
        }

        ProcSummary build() {
            return new ProcSummary(this, null);
        }

        Builder withCmdline(String r3) {
            this.cmdline = r3;
            return this;
        }

        Builder withName(String r3) {
            this.name = r3;
            return this;
        }

        Builder withParent(String r4) {
            Integer.parseInt(r4);     // Catch: NumberFormatException -> L5
            this.parent = r4;
            return this;
        L6:
            throw new IllegalArgumentException("not a pid: " + r4);
        }

        Builder withPid(String r4) {
            Integer.parseInt(r4);     // Catch: NumberFormatException -> L5
            this.pid = r4;
            return this;
        L6:
            throw new IllegalArgumentException("not a pid: " + r4);
        }

        Builder withRealUid(String r4) {
            Integer.parseInt(r4);     // Catch: NumberFormatException -> L5
            this.realUid = r4;
            return this;
        L6:
            throw new IllegalArgumentException("not a uid: " + r4);
        }

        Builder withStartTime(long r3) {
            this.startTime = r3;
            return this;
        }
    }

    public static class SummaryException extends RuntimeException {
        public SummaryException(String r3, Throwable r4) {
            super(r3, r4);
        }

        public SummaryException(String r3) {
            super(r3);
        }
    }

    /* synthetic */ ProcSummary(Builder r3, AnonymousClass1 r4) {
        this(r3);
    }

    @VisibleForTesting
    static ProcSummary parse(String r7, String r8, String r9) {
        String[] r3 = r7.substring(r7.lastIndexOf(41) + 2).split(" ", -1);
        String r10 = r8.substring(r8.indexOf("\nUid:") + 1);
        String[] r11 = r10.substring(0, r10.indexOf(10)).split("\\s", -1);
        return new Builder().withPid(r7.substring(0, r7.indexOf(32))).withName(r7.substring(r7.indexOf(40) + 1, r7.lastIndexOf(41))).withParent(r3[1]).withRealUid(r11[1]).withCmdline(r9.trim().replace(0, TokenParser.SP)).withStartTime(Long.parseLong(r3[19])).build();
    }

    private static final String readToString(File r7) {
        StringBuilder r3 = new StringBuilder();
        char[] r4 = new char[1024];
        InputStreamReader r5 = null;
        InputStreamReader r6 = new InputStreamReader(new FileInputStream(r7));     // Catch: Throwable -> L17 IOException -> L19 RuntimeException -> L21
    L38:
        int r8 = r6.read(r4, 0, 1024);     // Catch: Throwable -> L8 IOException -> L10 RuntimeException -> L12
        if (r8 == (-1)) goto L14;
        r3.append(r4, 0, r8);     // Catch: Throwable -> L8 IOException -> L10 RuntimeException -> L12
        goto L38
    L14:
        String r9 = r3.toString();     // Catch: Throwable -> L8 IOException -> L10 RuntimeException -> L12
        r6.close();     // Catch: IOException -> L30
    L16:
        return r9;
    L10:
        e = e;
    L24:
        throw new SummaryException("Could not read: " + r7, e);     // Catch: Throwable -> L17
    L12:
        e = e;
    L26:
        throw new SummaryException("Error reading: " + r7, e);     // Catch: Throwable -> L17
    L8:
        th = th;
        r5 = r6;
    L27:
        if (r5 != null) goto L32;
    L29:
        throw th;
    L32:
        r5.close();     // Catch: IOException -> L31
    L17:
        th = th;
    L19:
        e = e;
    L21:
        e = e;
        goto L26
    }

    public static ProcSummary summarize(String r5) {
        return parse(readToString(new File(new File("/proc", r5), AndroidDynamicDeviceInfoDataSource.KEY_STAT_CONTENT)), readToString(new File(new File("/proc", r5), "status")), readToString(new File(new File("/proc", r5), "cmdline")));
    }

    public boolean equals(Object r6) {
        if (r6 != null) goto L6;
        return false;
    L6:
        if ((r6 instanceof ProcSummary) == true) goto L8;
        return false;
    L8:
        ProcSummary r7 = (ProcSummary) r6;
        if (r7.name.equals(this.name) == true) goto L11;
    L22:
        return false;
    L11:
        if (r7.pid.equals(this.pid) == false) goto L22;
        if (r7.parent.equals(this.parent) == false) goto L22;
        if (r7.realUid.equals(this.realUid) == false) goto L22;
        if (r7.cmdline.equals(this.cmdline) == false) goto L22;
        if (r7.startTime != this.startTime) goto L22;
        return true;
    }

    public int hashCode() {
        return this.pid.hashCode();
    }

    public String toString() {
        return String.format("ProcSummary(name: '%s', cmdline: '%s', pid: '%s', parent: '%s', realUid: '%s', startTime: %d)", new Object[]{this.name, this.cmdline, this.pid, this.parent, this.realUid, Long.valueOf(this.startTime)});
    }

    private ProcSummary(Builder r3) {
        this.name = (String) Checks.checkNotNull(Builder.access$000(r3));
        this.pid = (String) Checks.checkNotNull(Builder.access$100(r3));
        this.realUid = (String) Checks.checkNotNull(Builder.access$200(r3));
        this.parent = (String) Checks.checkNotNull(Builder.access$300(r3));
        this.cmdline = (String) Checks.checkNotNull(Builder.access$400(r3));
        this.startTime = Builder.access$500(r3);
    }
}
