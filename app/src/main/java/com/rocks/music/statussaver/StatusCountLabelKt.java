package com.rocks.music.statussaver;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.RelativeSizeSpan;
import kotlin.Metadata;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0003\u001a%\u0010\u0005\u001a\u00020\u0004*\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroid/content/Context;", "", "labelRes", "count", "", "a", "(Landroid/content/Context;II)Ljava/lang/CharSequence;", "videoplayer_freeRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class StatusCountLabelKt {
    public static final CharSequence a(Context r7, int r8, int r9) {
        if (r7 == null) goto L11;
        String r3 = r7.getString(r8, new Object[]{Integer.valueOf(r9)});
        if (r3 == null) goto L13;
        String r4 = String.valueOf(r9);
        int r10 = StringsKt.B0(r3, r4, 0, false, 6, null);
        if (r10 >= 0) goto L9;
        return r3;
    L9:
        SpannableString r11 = new SpannableString(r3);
        r11.setSpan(new RelativeSizeSpan(0.85f), r10, r4.length() + r10, 33);
        return r11;
    L13:
        return "";
    L11:
        return "";
    }
}
