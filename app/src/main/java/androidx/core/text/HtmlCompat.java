package androidx.core.text;

import android.annotation.SuppressLint;
import android.text.Html;
import android.text.Spanned;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"InlinedApi"})
public final class HtmlCompat {
    public static final int FROM_HTML_MODE_COMPACT = 63;
    public static final int FROM_HTML_MODE_LEGACY = 0;
    public static final int FROM_HTML_OPTION_USE_CSS_COLORS = 256;
    public static final int FROM_HTML_SEPARATOR_LINE_BREAK_BLOCKQUOTE = 32;
    public static final int FROM_HTML_SEPARATOR_LINE_BREAK_DIV = 16;
    public static final int FROM_HTML_SEPARATOR_LINE_BREAK_HEADING = 2;
    public static final int FROM_HTML_SEPARATOR_LINE_BREAK_LIST = 8;
    public static final int FROM_HTML_SEPARATOR_LINE_BREAK_LIST_ITEM = 4;
    public static final int FROM_HTML_SEPARATOR_LINE_BREAK_PARAGRAPH = 1;
    public static final int TO_HTML_PARAGRAPH_LINES_CONSECUTIVE = 0;
    public static final int TO_HTML_PARAGRAPH_LINES_INDIVIDUAL = 1;

    @RequiresApi(24)
    static class Api24Impl {
        private Api24Impl() {
        }

        static Spanned fromHtml(String r3, int r4) {
            return Html.fromHtml(r3, r4);
        }

        static String toHtml(Spanned r3, int r4) {
            return Html.toHtml(r3, r4);
        }

        static Spanned fromHtml(String r3, int r4, Html.ImageGetter r5, Html.TagHandler r6) {
            return Html.fromHtml(r3, r4, r5, r6);
        }
    }

    private HtmlCompat() {
    }

    @NonNull
    public static Spanned fromHtml(@NonNull String r3, int r4) {
        return Api24Impl.fromHtml(r3, r4);
    }

    @NonNull
    public static String toHtml(@NonNull Spanned r3, int r4) {
        return Api24Impl.toHtml(r3, r4);
    }

    @NonNull
    public static Spanned fromHtml(@NonNull String r3, int r4, @Nullable Html.ImageGetter r5, @Nullable Html.TagHandler r6) {
        return Api24Impl.fromHtml(r3, r4, r5, r6);
    }
}
