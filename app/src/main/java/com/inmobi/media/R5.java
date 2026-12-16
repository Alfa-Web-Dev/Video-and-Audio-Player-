package com.inmobi.media;

import kotlin.enums.EnumEntriesKt;
import org.jaudiotagger.tag.datatype.DataTypes;

/* JADX INFO: loaded from: classes5.dex */
public final enum R5 extends Enum {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final R5 f47340a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ R5[] f47341b = null;

    static {
        R5 r3 = new R5(DataTypes.OBJ_URL, 0);
        f47340a = r3;
        R5[] r4 = {r3, new R5("HTML", 1)};
        f47341b = r4;
        EnumEntriesKt.a(r4);
    }

    public R5(String r3, int r4) {
        super(r3, r4);
    }

    public static R5 valueOf(String r3) {
        return (R5) Enum.valueOf(R5.class, r3);
    }

    public static R5[] values() {
        return (R5[]) f47341b.clone();
    }
}
