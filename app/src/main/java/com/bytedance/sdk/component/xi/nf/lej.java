package com.bytedance.sdk.component.xi.nf;

/* JADX INFO: loaded from: classes2.dex */
public abstract class lej implements Comparable<lej>, Runnable {
    public static final int EIGHTH_PRIORITY = 8;
    public static final int FIFTH_PRIORITY = 5;
    public static final int FOURTH_PRIORITY = 4;
    public static final int MAX_PRIORITY = 10;
    public static final int MIN_PRIORITY = 1;
    public static final int NINTH_PRIORITY = 9;
    public static final int SECOND_PRIORITY = 2;
    public static final int SEVENTH_PRIORITY = 7;
    public static final int SIXTH_PRIORITY = 6;
    public static final int THIRD_PRIORITY = 3;
    private long jdl;
    private Runnable lej;
    private String nf;
    private int qam;
    private long sh;
    private long wc;

    public lej(String r3) {
        this.qam = 5;
        this.nf = r3;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(lej r3) {
        return compareTo2(r3);
    }

    public long getAfterTimestamp() {
        return this.wc;
    }

    public long getBeforeTimestamp() {
        return this.jdl;
    }

    public String getName() {
        return this.nf;
    }

    public int getPriority() {
        return this.qam;
    }

    public long getRunTime() {
        return this.wc - this.jdl;
    }

    public long getSubmitTimestamp() {
        return this.sh;
    }

    public Runnable getTarget() {
        return this.lej;
    }

    public long getWaitTime() {
        return this.jdl - this.sh;
    }

    public void setAfterTimestamp(long r3) {
        this.wc = r3;
    }

    public void setBeforeTimestamp(long r3) {
        this.jdl = r3;
    }

    public void setPriority(int r3) {
        this.qam = r3;
    }

    public void setSubmitTimestamp(long r3) {
        this.sh = r3;
    }

    public void setTarget(Runnable r3) {
        this.lej = r3;
    }

    /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
    public int compareTo2(lej r3) {
        if (getPriority() >= r3.getPriority()) goto L7;
        return 1;
    L7:
        if (getPriority() < r3.getPriority()) goto L10;
        return -1;
    L10:
        return 0;
    }

    public lej(String r3, int r4) {
        this.qam = r4;
        this.nf = r3;
    }

    public lej(int r3, String r4, Runnable r5) {
        this.qam = r3;
        this.nf = r4;
        this.lej = r5;
    }

    public lej(String r3, Runnable r4) {
        this.qam = 5;
        this.nf = r3;
        this.lej = r4;
    }
}
