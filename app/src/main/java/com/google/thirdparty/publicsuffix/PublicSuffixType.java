package com.google.thirdparty.publicsuffix;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;

/* JADX INFO: loaded from: classes5.dex */
@Beta
@GwtCompatible
public final enum PublicSuffixType extends Enum<PublicSuffixType> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final PublicSuffixType f45466c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final PublicSuffixType f45467d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ PublicSuffixType[] f45468e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final char f45469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final char f45470b;

    static {
        f45466c = new PublicSuffixType("PRIVATE", 0, ':', ',');
        f45467d = new PublicSuffixType("REGISTRY", 1, '!', '?');
        f45468e = d();
    }

    private PublicSuffixType(String r3, int r4, char r5, char r6) {
        super(r3, r4);
        this.f45469a = r5;
        this.f45470b = r6;
    }

    private static /* synthetic */ PublicSuffixType[] d() {
        return new PublicSuffixType[]{f45466c, f45467d};
    }

    static PublicSuffixType f(char r5) {
        PublicSuffixType[] r3 = values();
        int r4 = r3.length;
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L12;
        PublicSuffixType r7 = r3[r6];
        if (r7.h() == r5) goto L10;
        if (r7.i() == r5) goto L10;
        r6 = r6 + 1;
    L10:
        return r7;
    L12:
        throw new IllegalArgumentException("No enum corresponding to given code: " + r5);
    }

    public static PublicSuffixType valueOf(String r3) {
        return (PublicSuffixType) Enum.valueOf(PublicSuffixType.class, r3);
    }

    public static PublicSuffixType[] values() {
        return (PublicSuffixType[]) f45468e.clone();
    }

    char h() {
        return this.f45469a;
    }

    char i() {
        return this.f45470b;
    }
}
