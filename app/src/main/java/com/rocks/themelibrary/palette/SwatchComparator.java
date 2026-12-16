package com.rocks.themelibrary.palette;

import java.util.Comparator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 \n2\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J#\u0010\b\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/rocks/themelibrary/palette/SwatchComparator;", "Ljava/util/Comparator;", "Landroidx/palette/graphics/Palette$Swatch;", "<init>", "()V", "o1", "o2", "", "c", "(Landroidx/palette/graphics/Palette$Swatch;Landroidx/palette/graphics/Palette$Swatch;)I", "a", "Companion", "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SwatchComparator implements Comparator<androidx.palette.graphics.Palette.Swatch> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Companion f76433a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static SwatchComparator f76434b;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/rocks/themelibrary/palette/SwatchComparator$Companion;", "", "<init>", "()V", "Lcom/rocks/themelibrary/palette/SwatchComparator;", "a", "()Lcom/rocks/themelibrary/palette/SwatchComparator;", "instance", "sInstance", "Lcom/rocks/themelibrary/palette/SwatchComparator;", "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public final SwatchComparator a() {
            if (SwatchComparator.a() != null) goto L6;
            SwatchComparator.b(new SwatchComparator());
        L6:
            return SwatchComparator.a();
        }

        private Companion() {
        }
    }

    static {
        f76433a = new Companion(null);
    }

    public SwatchComparator() {
    }

    public static final /* synthetic */ SwatchComparator a() {
        return f76434b;
    }

    public static final /* synthetic */ void b(SwatchComparator r3) {
        f76434b = r3;
    }

    public int c(androidx.palette.graphics.Palette.Swatch r3, androidx.palette.graphics.Palette.Swatch r4) {
        Integer r5 = null;
        if (r3 == null) goto L8;
        int r6 = r3.getPopulation();
        if (r4 == null) goto L7;
        r5 = Integer.valueOf(r4.getPopulation());
    L7:
        Intrinsics.e(r5);
        r5 = Integer.valueOf(r6 - r5.intValue());
    L8:
        Intrinsics.e(r5);
        return r5.intValue();
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(androidx.palette.graphics.Palette.Swatch r3, androidx.palette.graphics.Palette.Swatch r4) {
        return c(r3, r4);
    }
}
