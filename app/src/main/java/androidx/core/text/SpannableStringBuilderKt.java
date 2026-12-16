package androidx.core.text;

import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.SubscriptSpan;
import android.text.style.SuperscriptSpan;
import android.text.style.UnderlineSpan;
import androidx.annotation.ColorInt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0005\u001a\"\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\b\u001a0\u0010\u0007\u001a\u00020\u0004*\u00020\u00042\b\b\u0001\u0010\b\u001a\u00020\t2\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\b\u001a&\u0010\n\u001a\u00020\u0004*\u00020\u00042\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\b\u001a0\u0010\b\u001a\u00020\u0004*\u00020\u00042\b\b\u0001\u0010\b\u001a\u00020\t2\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\b\u001a.\u0010\u000b\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\f\u001a\u00020\r2\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\b\u001a?\u0010\u000b\u001a\u00020\u0004*\u00020\u00042\u0012\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\r0\u000f\"\u00020\r2\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\b¢\u0006\u0002\u0010\u0010\u001a&\u0010\u0011\u001a\u00020\u0004*\u00020\u00042\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\b\u001a.\u0010\u0012\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00142\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\b\u001a&\u0010\u0015\u001a\u00020\u0004*\u00020\u00042\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\b\u001a&\u0010\u0016\u001a\u00020\u0004*\u00020\u00042\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\b\u001a&\u0010\u0017\u001a\u00020\u0004*\u00020\u00042\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\b\u001a&\u0010\u0018\u001a\u00020\u0004*\u00020\u00042\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\b¨\u0006\u0019"}, d2 = {"buildSpannedString", "Landroid/text/SpannedString;", "builderAction", "Lkotlin/Function1;", "Landroid/text/SpannableStringBuilder;", "", "Lkotlin/ExtensionFunctionType;", "backgroundColor", "color", "", "bold", "inSpans", "span", "", "spans", "", "(Landroid/text/SpannableStringBuilder;[Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Landroid/text/SpannableStringBuilder;", "italic", "scale", "proportion", "", "strikeThrough", "subscript", "superscript", "underline", "core-ktx_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension
public final class SpannableStringBuilderKt {
    @NotNull
    public static final SpannableStringBuilder backgroundColor(@NotNull SpannableStringBuilder r3, @ColorInt int r4, @NotNull Function1<? super SpannableStringBuilder, Unit> r5) {
        BackgroundColorSpan r6 = new BackgroundColorSpan(r4);
        int r7 = r3.length();
        r5.invoke(r3);
        r3.setSpan(r6, r7, r3.length(), 17);
        return r3;
    }

    @NotNull
    public static final SpannableStringBuilder bold(@NotNull SpannableStringBuilder r3, @NotNull Function1<? super SpannableStringBuilder, Unit> r4) {
        StyleSpan r5 = new StyleSpan(1);
        int r6 = r3.length();
        r4.invoke(r3);
        r3.setSpan(r5, r6, r3.length(), 17);
        return r3;
    }

    @NotNull
    public static final SpannedString buildSpannedString(@NotNull Function1<? super SpannableStringBuilder, Unit> r3) {
        SpannableStringBuilder r4 = new SpannableStringBuilder();
        r3.invoke(r4);
        return new SpannedString(r4);
    }

    @NotNull
    public static final SpannableStringBuilder color(@NotNull SpannableStringBuilder r3, @ColorInt int r4, @NotNull Function1<? super SpannableStringBuilder, Unit> r5) {
        ForegroundColorSpan r6 = new ForegroundColorSpan(r4);
        int r7 = r3.length();
        r5.invoke(r3);
        r3.setSpan(r6, r7, r3.length(), 17);
        return r3;
    }

    @NotNull
    public static final SpannableStringBuilder inSpans(@NotNull SpannableStringBuilder r5, @NotNull Object[] r6, @NotNull Function1<? super SpannableStringBuilder, Unit> r7) {
        int r3 = r5.length();
        r7.invoke(r5);
        int r8 = r6.length;
        int r4 = 0;
    L3:
        if (r4 >= r8) goto L5;
        r5.setSpan(r6[r4], r3, r5.length(), 17);
        r4 = r4 + 1;
        goto L3
    L5:
        return r5;
    }

    @NotNull
    public static final SpannableStringBuilder italic(@NotNull SpannableStringBuilder r3, @NotNull Function1<? super SpannableStringBuilder, Unit> r4) {
        StyleSpan r5 = new StyleSpan(2);
        int r6 = r3.length();
        r4.invoke(r3);
        r3.setSpan(r5, r6, r3.length(), 17);
        return r3;
    }

    @NotNull
    public static final SpannableStringBuilder scale(@NotNull SpannableStringBuilder r3, float r4, @NotNull Function1<? super SpannableStringBuilder, Unit> r5) {
        RelativeSizeSpan r6 = new RelativeSizeSpan(r4);
        int r7 = r3.length();
        r5.invoke(r3);
        r3.setSpan(r6, r7, r3.length(), 17);
        return r3;
    }

    @NotNull
    public static final SpannableStringBuilder strikeThrough(@NotNull SpannableStringBuilder r3, @NotNull Function1<? super SpannableStringBuilder, Unit> r4) {
        StrikethroughSpan r5 = new StrikethroughSpan();
        int r6 = r3.length();
        r4.invoke(r3);
        r3.setSpan(r5, r6, r3.length(), 17);
        return r3;
    }

    @NotNull
    public static final SpannableStringBuilder subscript(@NotNull SpannableStringBuilder r3, @NotNull Function1<? super SpannableStringBuilder, Unit> r4) {
        SubscriptSpan r5 = new SubscriptSpan();
        int r6 = r3.length();
        r4.invoke(r3);
        r3.setSpan(r5, r6, r3.length(), 17);
        return r3;
    }

    @NotNull
    public static final SpannableStringBuilder superscript(@NotNull SpannableStringBuilder r3, @NotNull Function1<? super SpannableStringBuilder, Unit> r4) {
        SuperscriptSpan r5 = new SuperscriptSpan();
        int r6 = r3.length();
        r4.invoke(r3);
        r3.setSpan(r5, r6, r3.length(), 17);
        return r3;
    }

    @NotNull
    public static final SpannableStringBuilder underline(@NotNull SpannableStringBuilder r3, @NotNull Function1<? super SpannableStringBuilder, Unit> r4) {
        UnderlineSpan r5 = new UnderlineSpan();
        int r6 = r3.length();
        r4.invoke(r3);
        r3.setSpan(r5, r6, r3.length(), 17);
        return r3;
    }

    @NotNull
    public static final SpannableStringBuilder inSpans(@NotNull SpannableStringBuilder r3, @NotNull Object r4, @NotNull Function1<? super SpannableStringBuilder, Unit> r5) {
        int r6 = r3.length();
        r5.invoke(r3);
        r3.setSpan(r4, r6, r3.length(), 17);
        return r3;
    }
}
