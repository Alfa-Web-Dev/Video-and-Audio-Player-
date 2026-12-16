package com.rocks.lockscreenwidget;

import androidx.palette.graphics.Palette;
import java.util.Collections;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/rocks/lockscreenwidget/Plate;", "", "a", "Companion", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Plate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Companion f61099a = null;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/rocks/lockscreenwidget/Plate$Companion;", "", "<init>", "()V", "Landroidx/palette/graphics/Palette;", "palette", "", "isDark", "", "a", "(Landroidx/palette/graphics/Palette;Z)Ljava/lang/Integer;", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public final Integer a(Palette r3, boolean r4) {
            if (r3 != null) goto L5;
        L40:
            return null;
        L5:
            if (r3.getDarkVibrantSwatch() == null) goto L13;
            if (r4 == false) goto L13;
            Palette.Swatch r5 = r3.getDarkVibrantSwatch();
            if (r5 != null) goto L10;
            return null;
        L10:
            return Integer.valueOf(r5.getRgb());
        L13:
            if (r3.getDarkMutedSwatch() == null) goto L21;
            if (r4 == false) goto L21;
            Palette.Swatch r6 = r3.getDarkMutedSwatch();
            if (r6 != null) goto L18;
            return null;
        L18:
            return Integer.valueOf(r6.getRgb());
        L21:
            if (r3.getLightVibrantSwatch() == null) goto L29;
            if (r4 == true) goto L29;
            Palette.Swatch r7 = r3.getLightVibrantSwatch();
            if (r7 != null) goto L26;
            return null;
        L26:
            return Integer.valueOf(r7.getRgb());
        L29:
            if (r3.getLightMutedSwatch() == null) goto L36;
            if (r4 == true) goto L36;
            Palette.Swatch r8 = r3.getLightMutedSwatch();
            if (r8 != null) goto L34;
            return null;
        L34:
            return Integer.valueOf(r8.getRgb());
        L36:
            List<Palette.Swatch> r9 = r3.getSwatches();
            Intrinsics.g(r9, "getSwatches(...)");
            if (r9.isEmpty() == true) goto L40;
            return Integer.valueOf(((Palette.Swatch) Collections.max(r3.getSwatches(), SwatchComparator.f61103a.a())).getRgb());
        }

        private Companion() {
        }
    }

    static {
        f61099a = new Companion(null);
    }
}
