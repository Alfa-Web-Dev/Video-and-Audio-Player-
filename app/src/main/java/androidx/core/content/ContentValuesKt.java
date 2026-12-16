package androidx.core.content;

import android.content.ContentValues;
import cz.msebera.android.httpclient.message.TokenParser;
import kotlin.Metadata;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\u001a;\u0010\u0000\u001a\u00020\u00012.\u0010\u0002\u001a\u0018\u0012\u0014\b\u0001\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00040\u0003\"\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004¢\u0006\u0002\u0010\u0007¨\u0006\b"}, d2 = {"contentValuesOf", "Landroid/content/ContentValues;", "pairs", "", "Lkotlin/Pair;", "", "", "([Lkotlin/Pair;)Landroid/content/ContentValues;", "core-ktx_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ContentValuesKt {
    @NotNull
    public static final ContentValues contentValuesOf(@NotNull Pair<String, ? extends Object>... r6) {
        ContentValues r3 = new ContentValues(r6.length);
        int r4 = r6.length;
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L37;
        Pair<String, ? extends Object> r7 = r6[r5];
        String r8 = (String) r7.d();
        Object r9 = r7.g();
        if (r9 != null) goto L8;
        r3.putNull(r8);
    L34:
        r5 = r5 + 1;
        goto L3
    L8:
        if ((r9 instanceof String) == false) goto L11;
        r3.put(r8, (String) r9);
        goto L34
    L11:
        if ((r9 instanceof Integer) == false) goto L14;
        r3.put(r8, (Integer) r9);
        goto L34
    L14:
        if ((r9 instanceof Long) == false) goto L17;
        r3.put(r8, (Long) r9);
        goto L34
    L17:
        if ((r9 instanceof Boolean) == false) goto L20;
        r3.put(r8, (Boolean) r9);
        goto L34
    L20:
        if ((r9 instanceof Float) == false) goto L23;
        r3.put(r8, (Float) r9);
        goto L34
    L23:
        if ((r9 instanceof Double) == false) goto L26;
        r3.put(r8, (Double) r9);
        goto L34
    L26:
        if ((r9 instanceof byte[]) == false) goto L29;
        r3.put(r8, (byte[]) r9);
        goto L34
    L29:
        if ((r9 instanceof Byte) == false) goto L32;
        r3.put(r8, (Byte) r9);
        goto L34
    L32:
        if ((r9 instanceof Short) == false) goto L36;
        r3.put(r8, (Short) r9);
        goto L34
    L36:
        throw new IllegalArgumentException("Illegal value type " + r9.getClass().getCanonicalName() + " for key \"" + r8 + TokenParser.DQUOTE);
    L37:
        return r3;
    }
}
