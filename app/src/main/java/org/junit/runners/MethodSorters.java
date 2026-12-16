package org.junit.runners;

import java.util.Comparator;
import org.junit.internal.MethodSorter;

/* JADX INFO: loaded from: classes4.dex */
public final enum MethodSorters extends Enum<MethodSorters> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final MethodSorters f99498b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final MethodSorters f99499c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final MethodSorters f99500d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ MethodSorters[] f99501e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Comparator f99502a;

    static {
        MethodSorters r3 = new MethodSorters("NAME_ASCENDING", 0, MethodSorter.f99316b);
        f99498b = r3;
        MethodSorters r4 = new MethodSorters("JVM", 1, null);
        f99499c = r4;
        MethodSorters r5 = new MethodSorters("DEFAULT", 2, MethodSorter.f99315a);
        f99500d = r5;
        f99501e = new MethodSorters[]{r3, r4, r5};
    }

    private MethodSorters(String r3, int r4, Comparator r5) {
        super(r3, r4);
        this.f99502a = r5;
    }

    public static MethodSorters valueOf(String r3) {
        return (MethodSorters) Enum.valueOf(MethodSorters.class, r3);
    }

    public static MethodSorters[] values() {
        return (MethodSorters[]) f99501e.clone();
    }

    public Comparator d() {
        return this.f99502a;
    }
}
