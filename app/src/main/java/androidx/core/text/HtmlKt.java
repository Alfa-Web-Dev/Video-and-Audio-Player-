package androidx.core.text;

import android.text.Html;
import android.text.Spanned;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a/\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0086\b\u001a\u0017\u0010\t\u001a\u00020\u0002*\u00020\u00012\b\b\u0002\u0010\n\u001a\u00020\u0004H\u0086\b¨\u0006\u000b"}, d2 = {"parseAsHtml", "Landroid/text/Spanned;", "", "flags", "", "imageGetter", "Landroid/text/Html$ImageGetter;", "tagHandler", "Landroid/text/Html$TagHandler;", "toHtml", "option", "core-ktx_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class HtmlKt {
    @NotNull
    public static final Spanned parseAsHtml(@NotNull String r3, int r4, @Nullable Html.ImageGetter r5, @Nullable Html.TagHandler r6) {
        return HtmlCompat.fromHtml(r3, r4, r5, r6);
    }

    public static /* synthetic */ Spanned parseAsHtml$default(String r3, int r4, Html.ImageGetter r5, Html.TagHandler r6, int r7, Object r8) {
        if ((r7 & 1) == 0) goto L6;
        r4 = 0;
    L6:
        if ((r7 & 2) == 0) goto L9;
        r5 = null;
    L9:
        if ((r7 & 4) == 0) goto L12;
        r6 = null;
    L12:
        return HtmlCompat.fromHtml(r3, r4, r5, r6);
    }

    @NotNull
    public static final String toHtml(@NotNull Spanned r3, int r4) {
        return HtmlCompat.toHtml(r3, r4);
    }

    public static /* synthetic */ String toHtml$default(Spanned r3, int r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r4 = 0;
    L6:
        return HtmlCompat.toHtml(r3, r4);
    }
}
