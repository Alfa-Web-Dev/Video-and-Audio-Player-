package com.bytedance.sdk.openadsdk.core.mug.nf;

import android.text.TextUtils;
import androidx.media3.exoplayer.ExoPlayer;

/* JADX INFO: loaded from: classes3.dex */
public class qam extends lej implements Comparable<qam> {
    public long qam;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.mug.nf.qam$qam, reason: collision with other inner class name */
    public static class C0102qam {
        private lej.EnumC0101lej lej;
        private final long nf;
        private final String qam;

        public C0102qam(String r3, long r4) {
            this.lej = lej.EnumC0101lej.qam;
            this.qam = r3;
            this.nf = r4;
        }

        public qam qam() {
            return new qam(this.nf, this.qam, this.lej, Boolean.FALSE);
        }
    }

    protected qam(long r3, String r4, lej.EnumC0101lej r5, Boolean r6) {
        super(r4, r5, r6);
        this.qam = r3;
    }

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(qam r3) {
        return qam(r3);
    }

    public long qam() {
        return this.qam;
    }

    public String toString() {
        return super.toString();
    }

    public static int qam(String r5) {
        if (TextUtils.isEmpty(r5) == false) goto L5;
        return Integer.MIN_VALUE;
    L5:
        String[] r6 = r5.split(":");
        if (r6.length == 3) goto L14;
    L13:
        return Integer.MIN_VALUE;
    L14:
        return (int) (((Integer.parseInt(r6[0]) * 3600000) + (Integer.parseInt(r6[1]) * ExoPlayer.DEFAULT_STUCK_PLAYING_NOT_ENDING_TIMEOUT_MS)) + (Float.parseFloat(r6[2]) * 1000.0f));
    L11:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CyGF/J91YFJ3Fie", "be8+gSK+esiMX8NYvAOvL0nrPoY3rmjEi0/F", "S+8/hgada9SPRsJJiT6mLkjrOQ==", 39);
        goto L13
    }

    public boolean qam(long r3) {
        if (this.qam <= r3) goto L5;
        return false;
    L5:
        if (sh() == true) goto L10;
        return true;
    L10:
        return false;
    }

    public int qam(qam r5) {
        if (r5 == null) goto L12;
        long r3 = this.qam;
        long r4 = r5.qam;
        if (r3 <= r4) goto L7;
        return 1;
    L7:
        if (r3 >= r4) goto L10;
        return -1;
    L10:
        return 0;
    L12:
        return 1;
    }
}
