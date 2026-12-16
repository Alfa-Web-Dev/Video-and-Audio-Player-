package androidx.savedstate;

import android.os.Bundle;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\u001a!\u0010\u0000\u001a\u00020\u0001*\u00060\u0002j\u0002`\u00032\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0002¢\u0006\u0002\b\u0005\u001a\u0015\u0010\u0006\u001a\u00020\u0007*\u00060\u0002j\u0002`\u0003H\u0002¢\u0006\u0002\b\b\u001a3\u0010\t\u001a\u00020\n*\u00060\u0002j\u0002`\u00032\n\u0010\u000b\u001a\u00060\fj\u0002`\r2\u0010\u0010\u000e\u001a\f\u0012\b\u0012\u00060\u0002j\u0002`\u00030\u000fH\u0002¢\u0006\u0002\b\u0010¨\u0006\u0011"}, d2 = {"contentDeepEquals", "", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "other", "contentDeepEquals$SavedStateReaderKt__SavedStateReader_androidKt", "contentDeepHashCode", "", "contentDeepHashCode$SavedStateReaderKt__SavedStateReader_androidKt", "contentDeepToString", "", "result", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "processed", "", "contentDeepToString$SavedStateReaderKt__SavedStateReader_androidKt", "savedstate_release"}, k = 5, mv = {2, 0, 0}, xi = 48, xs = "androidx/savedstate/SavedStateReaderKt")
final /* synthetic */ class SavedStateReaderKt__SavedStateReader_androidKt {
    public static final /* synthetic */ boolean access$contentDeepEquals(Bundle r3, Bundle r4) {
        return contentDeepEquals$SavedStateReaderKt__SavedStateReader_androidKt(r3, r4);
    }

    public static final /* synthetic */ int access$contentDeepHashCode(Bundle r3) {
        return contentDeepHashCode$SavedStateReaderKt__SavedStateReader_androidKt(r3);
    }

    public static final /* synthetic */ void access$contentDeepToString(Bundle r3, StringBuilder r4, List r5) {
        contentDeepToString$SavedStateReaderKt__SavedStateReader_androidKt(r3, r4, r5);
    }

    private static final boolean contentDeepEquals$SavedStateReaderKt__SavedStateReader_androidKt(Bundle r6, Bundle r7) {
        if (r6 != r7) goto L6;
        return true;
    L6:
        if (r6.size() == r7.size()) goto L8;
        return false;
    L8:
        Iterator<String> r3 = r6.keySet().iterator();
    L10:
        if (r3.hasNext() == false) goto L91;
        String r4 = r3.next();
        Object r5 = r6.get(r4);
        Object r8 = r7.get(r4);
        if (r5 == r8) goto L10;
        if (Intrinsics.c(r5, r8) == true) goto L10;
        if (r5 == null) goto L90;
        if (r8 == null) goto L90;
        if ((r5 instanceof Bundle) == false) goto L26;
        if ((r8 instanceof Bundle) == false) goto L26;
        if (contentDeepEquals$SavedStateReaderKt__SavedStateReader_androidKt((Bundle) r5, (Bundle) r8) == true) goto L10;
        return false;
    L26:
        if ((r5 instanceof Object[]) == false) goto L33;
        if ((r8 instanceof Object[]) == false) goto L33;
        if (ArraysKt.d((Object[]) r5, (Object[]) r8) == true) goto L10;
        return false;
    L33:
        if ((r5 instanceof byte[]) == false) goto L40;
        if ((r8 instanceof byte[]) == false) goto L40;
        if (Arrays.equals((byte[]) r5, (byte[]) r8) == true) goto L10;
        return false;
    L40:
        if ((r5 instanceof short[]) == false) goto L47;
        if ((r8 instanceof short[]) == false) goto L47;
        if (Arrays.equals((short[]) r5, (short[]) r8) == true) goto L10;
        return false;
    L47:
        if ((r5 instanceof int[]) == false) goto L54;
        if ((r8 instanceof int[]) == false) goto L54;
        if (Arrays.equals((int[]) r5, (int[]) r8) == true) goto L10;
        return false;
    L54:
        if ((r5 instanceof long[]) == false) goto L61;
        if ((r8 instanceof long[]) == false) goto L61;
        if (Arrays.equals((long[]) r5, (long[]) r8) == true) goto L10;
        return false;
    L61:
        if ((r5 instanceof float[]) == false) goto L68;
        if ((r8 instanceof float[]) == false) goto L68;
        if (Arrays.equals((float[]) r5, (float[]) r8) == true) goto L10;
        return false;
    L68:
        if ((r5 instanceof double[]) == false) goto L75;
        if ((r8 instanceof double[]) == false) goto L75;
        if (Arrays.equals((double[]) r5, (double[]) r8) == true) goto L10;
        return false;
    L75:
        if ((r5 instanceof char[]) == false) goto L82;
        if ((r8 instanceof char[]) == false) goto L82;
        if (Arrays.equals((char[]) r5, (char[]) r8) == true) goto L10;
        return false;
    L82:
        if ((r5 instanceof boolean[]) == false) goto L89;
        if ((r8 instanceof boolean[]) == false) goto L89;
        if (Arrays.equals((boolean[]) r5, (boolean[]) r8) == true) goto L10;
        return false;
    L89:
        if (Intrinsics.c(r5, r8) == true) goto L10;
    L90:
        return false;
    L91:
        return true;
    }

    private static final int contentDeepHashCode$SavedStateReaderKt__SavedStateReader_androidKt(Bundle r4) {
        Iterator<String> r3 = r4.keySet().iterator();
        int r5 = 1;
    L4:
        if (r3.hasNext() == false) goto L39;
        Object r6 = r4.get(r3.next());
        if ((r6 instanceof Bundle) == false) goto L9;
        int r7 = contentDeepHashCode$SavedStateReaderKt__SavedStateReader_androidKt((Bundle) r6);
    L38:
        r5 = (r5 * 31) + r7;
        goto L4
    L9:
        if ((r6 instanceof Object[]) == false) goto L12;
        r7 = ArraysKt.b((Object[]) r6);
        goto L38
    L12:
        if ((r6 instanceof byte[]) == false) goto L15;
        r7 = Arrays.hashCode((byte[]) r6);
        goto L38
    L15:
        if ((r6 instanceof short[]) == false) goto L18;
        r7 = Arrays.hashCode((short[]) r6);
        goto L38
    L18:
        if ((r6 instanceof int[]) == false) goto L21;
        r7 = Arrays.hashCode((int[]) r6);
        goto L38
    L21:
        if ((r6 instanceof long[]) == false) goto L24;
        r7 = Arrays.hashCode((long[]) r6);
        goto L38
    L24:
        if ((r6 instanceof float[]) == false) goto L27;
        r7 = Arrays.hashCode((float[]) r6);
        goto L38
    L27:
        if ((r6 instanceof double[]) == false) goto L30;
        r7 = Arrays.hashCode((double[]) r6);
        goto L38
    L30:
        if ((r6 instanceof char[]) == false) goto L33;
        r7 = Arrays.hashCode((char[]) r6);
        goto L38
    L33:
        if ((r6 instanceof boolean[]) == false) goto L35;
        r7 = Arrays.hashCode((boolean[]) r6);
        goto L38
    L35:
        if (r6 == null) goto L37;
        r7 = r6.hashCode();
        goto L38
    L37:
        r7 = 0;
        goto L38
    L39:
        return r5;
    }

    private static final void contentDeepToString$SavedStateReaderKt__SavedStateReader_androidKt(Bundle r5, StringBuilder r6, List<Bundle> r7) {
        if (r7.contains(r5) == false) goto L6;
        r6.append("[...]");
        return;
    L6:
        r7.add(r5);
        r6.append('[');
        Iterator<T> r3 = r5.keySet().iterator();
        int r4 = 0;
    L8:
        if (r3.hasNext() == false) goto L47;
        int r8 = r4 + 1;
        String r9 = (String) r3.next();
        if (r4 == 0) goto L12;
        r6.append(", ");
    L12:
        r6.append(r9 + '=');
        Object r10 = r5.get(r9);
        if (r10 != null) goto L16;
        r6.append("null");
    L46:
        r4 = r8;
        goto L8
    L16:
        if ((r10 instanceof Bundle) == false) goto L19;
        contentDeepToString$SavedStateReaderKt__SavedStateReader_androidKt((Bundle) r10, r6, r7);
        Unit r11 = Unit.f86163a;
        goto L46
    L19:
        if ((r10 instanceof Object[]) == false) goto L22;
        r6.append(ArraysKt.e((Object[]) r10));
        goto L46
    L22:
        if ((r10 instanceof byte[]) == false) goto L25;
        String r12 = Arrays.toString((byte[]) r10);
        Intrinsics.g(r12, "toString(...)");
        r6.append(r12);
        goto L46
    L25:
        if ((r10 instanceof short[]) == false) goto L28;
        String r13 = Arrays.toString((short[]) r10);
        Intrinsics.g(r13, "toString(...)");
        r6.append(r13);
        goto L46
    L28:
        if ((r10 instanceof int[]) == false) goto L31;
        String r14 = Arrays.toString((int[]) r10);
        Intrinsics.g(r14, "toString(...)");
        r6.append(r14);
        goto L46
    L31:
        if ((r10 instanceof long[]) == false) goto L34;
        String r15 = Arrays.toString((long[]) r10);
        Intrinsics.g(r15, "toString(...)");
        r6.append(r15);
        goto L46
    L34:
        if ((r10 instanceof float[]) == false) goto L37;
        String r16 = Arrays.toString((float[]) r10);
        Intrinsics.g(r16, "toString(...)");
        r6.append(r16);
        goto L46
    L37:
        if ((r10 instanceof double[]) == false) goto L40;
        String r17 = Arrays.toString((double[]) r10);
        Intrinsics.g(r17, "toString(...)");
        r6.append(r17);
        goto L46
    L40:
        if ((r10 instanceof char[]) == false) goto L43;
        String r18 = Arrays.toString((char[]) r10);
        Intrinsics.g(r18, "toString(...)");
        r6.append(r18);
        goto L46
    L43:
        if ((r10 instanceof boolean[]) == false) goto L45;
        String r19 = Arrays.toString((boolean[]) r10);
        Intrinsics.g(r19, "toString(...)");
        r6.append(r19);
        goto L46
    L45:
        r6.append(r10.toString());
        goto L46
    L47:
        r6.append(']');
        r7.remove(CollectionsKt.p(r7));
    }
}
