package androidx.core.text;

import android.text.Spannable;
import android.text.SpannableString;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\u001a\r\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0086\b\u001a%\u0010\u0003\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0086\n\u001a\u001d\u0010\u0003\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\bH\u0086\n\u001a\r\u0010\u000b\u001a\u00020\u0002*\u00020\fH\u0086\b¨\u0006\r"}, d2 = {"clearSpans", "", "Landroid/text/Spannable;", "set", "start", "", "end", "span", "", "range", "Lkotlin/ranges/IntRange;", "toSpannable", "", "core-ktx_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension
public final class SpannableStringKt {
    public static final void clearSpans(@NotNull Spannable r4) {
        int r3 = 0;
        Object[] r5 = r4.getSpans(0, r4.length(), Object.class);
        int r6 = r5.length;
    L3:
        if (r3 >= r6) goto L5;
        r4.removeSpan(r5[r3]);
        r3 = r3 + 1;
        goto L3
    }

    public static final void set(@NotNull Spannable r3, int r4, int r5, @NotNull Object r6) {
        r3.setSpan(r6, r4, r5, 17);
    }

    @NotNull
    public static final Spannable toSpannable(@NotNull CharSequence r3) {
        return SpannableString.valueOf(r3);
    }

    public static final void set(@NotNull Spannable r3, @NotNull IntRange r4, @NotNull Object r5) {
        r3.setSpan(r5, r4.p().intValue(), r4.o().intValue(), 17);
    }
}
