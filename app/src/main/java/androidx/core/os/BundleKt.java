package androidx.core.os;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import cz.msebera.android.httpclient.message.TokenParser;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\u001a\u0006\u0010\u0000\u001a\u00020\u0001\u001a;\u0010\u0000\u001a\u00020\u00012.\u0010\u0002\u001a\u0018\u0012\u0014\b\u0001\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00040\u0003\"\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004¢\u0006\u0002\u0010\u0007¨\u0006\b"}, d2 = {"bundleOf", "Landroid/os/Bundle;", "pairs", "", "Lkotlin/Pair;", "", "", "([Lkotlin/Pair;)Landroid/os/Bundle;", "core-ktx_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class BundleKt {
    @NotNull
    public static final Bundle bundleOf(@NotNull Pair<String, ? extends Object>... r9) {
        Bundle r3 = new Bundle(r9.length);
        int r4 = r9.length;
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L95;
        Pair<String, ? extends Object> r6 = r9[r5];
        String r7 = (String) r6.d();
        Object r8 = r6.g();
        if (r8 != null) goto L8;
        r3.putString(r7, null);
    L92:
        r5 = r5 + 1;
        goto L3
    L8:
        if ((r8 instanceof Boolean) == false) goto L11;
        r3.putBoolean(r7, ((Boolean) r8).booleanValue());
        goto L92
    L11:
        if ((r8 instanceof Byte) == false) goto L14;
        r3.putByte(r7, ((Number) r8).byteValue());
        goto L92
    L14:
        if ((r8 instanceof Character) == false) goto L17;
        r3.putChar(r7, ((Character) r8).charValue());
        goto L92
    L17:
        if ((r8 instanceof Double) == false) goto L20;
        r3.putDouble(r7, ((Number) r8).doubleValue());
        goto L92
    L20:
        if ((r8 instanceof Float) == false) goto L23;
        r3.putFloat(r7, ((Number) r8).floatValue());
        goto L92
    L23:
        if ((r8 instanceof Integer) == false) goto L26;
        r3.putInt(r7, ((Number) r8).intValue());
        goto L92
    L26:
        if ((r8 instanceof Long) == false) goto L29;
        r3.putLong(r7, ((Number) r8).longValue());
        goto L92
    L29:
        if ((r8 instanceof Short) == false) goto L32;
        r3.putShort(r7, ((Number) r8).shortValue());
        goto L92
    L32:
        if ((r8 instanceof Bundle) == false) goto L35;
        r3.putBundle(r7, (Bundle) r8);
        goto L92
    L35:
        if ((r8 instanceof CharSequence) == false) goto L38;
        r3.putCharSequence(r7, (CharSequence) r8);
        goto L92
    L38:
        if ((r8 instanceof Parcelable) == false) goto L41;
        r3.putParcelable(r7, (Parcelable) r8);
        goto L92
    L41:
        if ((r8 instanceof boolean[]) == false) goto L44;
        r3.putBooleanArray(r7, (boolean[]) r8);
        goto L92
    L44:
        if ((r8 instanceof byte[]) == false) goto L47;
        r3.putByteArray(r7, (byte[]) r8);
        goto L92
    L47:
        if ((r8 instanceof char[]) == false) goto L50;
        r3.putCharArray(r7, (char[]) r8);
        goto L92
    L50:
        if ((r8 instanceof double[]) == false) goto L53;
        r3.putDoubleArray(r7, (double[]) r8);
        goto L92
    L53:
        if ((r8 instanceof float[]) == false) goto L56;
        r3.putFloatArray(r7, (float[]) r8);
        goto L92
    L56:
        if ((r8 instanceof int[]) == false) goto L59;
        r3.putIntArray(r7, (int[]) r8);
        goto L92
    L59:
        if ((r8 instanceof long[]) == false) goto L62;
        r3.putLongArray(r7, (long[]) r8);
        goto L92
    L62:
        if ((r8 instanceof short[]) == false) goto L65;
        r3.putShortArray(r7, (short[]) r8);
        goto L92
    L65:
        if ((r8 instanceof Object[]) == false) goto L81;
        Class<?> r10 = r8.getClass().getComponentType();
        Intrinsics.e(r10);
        if (Parcelable.class.isAssignableFrom(r10) == false) goto L70;
        Intrinsics.f(r8, "null cannot be cast to non-null type kotlin.Array<android.os.Parcelable>");
        r3.putParcelableArray(r7, (Parcelable[]) r8);
        goto L92
    L70:
        if (String.class.isAssignableFrom(r10) == false) goto L73;
        Intrinsics.f(r8, "null cannot be cast to non-null type kotlin.Array<kotlin.String>");
        r3.putStringArray(r7, (String[]) r8);
        goto L92
    L73:
        if (CharSequence.class.isAssignableFrom(r10) == false) goto L76;
        Intrinsics.f(r8, "null cannot be cast to non-null type kotlin.Array<kotlin.CharSequence>");
        r3.putCharSequenceArray(r7, (CharSequence[]) r8);
        goto L92
    L76:
        if (Serializable.class.isAssignableFrom(r10) == false) goto L79;
        r3.putSerializable(r7, (Serializable) r8);
        goto L92
    L79:
        throw new IllegalArgumentException("Illegal value array type " + r10.getCanonicalName() + " for key \"" + r7 + TokenParser.DQUOTE);
    L81:
        if ((r8 instanceof Serializable) == false) goto L84;
        r3.putSerializable(r7, (Serializable) r8);
        goto L92
    L84:
        if ((r8 instanceof IBinder) == false) goto L87;
        r3.putBinder(r7, (IBinder) r8);
        goto L92
    L87:
        if ((r8 instanceof Size) == false) goto L90;
        BundleApi21ImplKt.putSize(r3, r7, (Size) r8);
        goto L92
    L90:
        if ((r8 instanceof SizeF) == false) goto L94;
        BundleApi21ImplKt.putSizeF(r3, r7, (SizeF) r8);
        goto L92
    L94:
        throw new IllegalArgumentException("Illegal value type " + r8.getClass().getCanonicalName() + " for key \"" + r7 + TokenParser.DQUOTE);
    L95:
        return r3;
    }

    @NotNull
    public static final Bundle bundleOf() {
        return new Bundle(0);
    }
}
