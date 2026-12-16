package org.slf4j.helpers;

/* JADX INFO: loaded from: classes4.dex */
public class FormattingTuple {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static FormattingTuple f99702d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f99703a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Throwable f99704b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object[] f99705c;

    static {
        f99702d = new FormattingTuple(null);
    }

    public FormattingTuple(String r3) {
        this(r3, null, null);
    }

    public FormattingTuple(String r3, Object[] r4, Throwable r5) {
        this.f99703a = r3;
        this.f99704b = r5;
        this.f99705c = r4;
    }
}
