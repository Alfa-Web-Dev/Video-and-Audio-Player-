package androidx.savedstate;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0010\u0018\n\u0002\b\u0003\n\u0002\u0010\u0019\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u0013\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u0016\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0019\b\u0087@\u0018\u00002\u00020\u0001B\u0015\b\u0001\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u000f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0013\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0017\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010\u001f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020 ¢\u0006\u0004\b!\u0010\"J\u001d\u0010#\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020$¢\u0006\u0004\b%\u0010&J\u001d\u0010'\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020(¢\u0006\u0004\b)\u0010*J\u0015\u0010+\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b,\u0010-J'\u0010.\u001a\u00020\b\"\b\b\u0000\u0010/*\u0002002\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u0002H/¢\u0006\u0004\b1\u00102J'\u00103\u001a\u00020\b\"\b\b\u0000\u0010/*\u0002042\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u0002H/¢\u0006\u0004\b5\u00106J\u001d\u00107\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u000208¢\u0006\u0004\b9\u0010:J\u001d\u0010;\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020<¢\u0006\u0004\b=\u0010>J\u001d\u0010?\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b@\u0010AJ#\u0010B\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020$0C¢\u0006\u0004\bD\u0010EJ#\u0010F\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00180C¢\u0006\u0004\bG\u0010EJ'\u0010H\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0010\u0010\u000b\u001a\f\u0012\b\u0012\u00060\u0003j\u0002`\u00040C¢\u0006\u0004\bI\u0010EJ#\u0010J\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0C¢\u0006\u0004\bK\u0010EJ-\u0010L\u001a\u00020\b\"\b\b\u0000\u0010/*\u0002002\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H/0C¢\u0006\u0004\bM\u0010EJ\u001d\u0010N\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020O¢\u0006\u0004\bP\u0010QJ\u001d\u0010R\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020S¢\u0006\u0004\bT\u0010UJ#\u0010V\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00180W¢\u0006\u0004\bX\u0010YJ\u001d\u0010Z\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020[¢\u0006\u0004\b\\\u0010]J\u001d\u0010^\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020_¢\u0006\u0004\b`\u0010aJ\u001d\u0010b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020c¢\u0006\u0004\bd\u0010eJ\u001d\u0010f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020g¢\u0006\u0004\bh\u0010iJ'\u0010j\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0010\u0010\u000b\u001a\f\u0012\b\u0012\u00060\u0003j\u0002`\u00040W¢\u0006\u0004\bk\u0010lJ#\u0010m\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0W¢\u0006\u0004\bn\u0010oJ-\u0010p\u001a\u00020\b\"\b\b\u0000\u0010/*\u0002002\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H/0W¢\u0006\u0004\bq\u0010rJ-\u0010s\u001a\u00020\b\"\b\b\u0000\u0010/*\u0002002\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H/0t¢\u0006\u0004\bu\u0010vJ!\u0010w\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\n\u0010\u000b\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0004\bx\u0010yJ\u0019\u0010z\u001a\u00020\b2\n\u0010{\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0004\b|\u0010}J\u0015\u0010~\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u007f\u0010-J\u0010\u0010\u0080\u0001\u001a\u00020\b¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\u001e\u0010\u0083\u0001\u001a\u00020\u00102\t\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\u0013\u0010\u0087\u0001\u001a\u00020$HÖ\u0001¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J\u0013\u0010\u008a\u0001\u001a\u00020\nHÖ\u0001¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0012\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004X\u0082\u0004¢\u0006\u0002\n\u0000\u0088\u0001\u0002\u0092\u0001\u00060\u0003j\u0002`\u0004¨\u0006\u008d\u0001"}, d2 = {"Landroidx/savedstate/SavedStateWriter;", "", "source", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "constructor-impl", "(Landroid/os/Bundle;)Landroid/os/Bundle;", "putBinder", "", "key", "", "value", "Landroid/os/IBinder;", "putBinder-impl", "(Landroid/os/Bundle;Ljava/lang/String;Landroid/os/IBinder;)V", "putBoolean", "", "putBoolean-impl", "(Landroid/os/Bundle;Ljava/lang/String;Z)V", "putChar", "", "putChar-impl", "(Landroid/os/Bundle;Ljava/lang/String;C)V", "putCharSequence", "", "putCharSequence-impl", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/CharSequence;)V", "putDouble", "", "putDouble-impl", "(Landroid/os/Bundle;Ljava/lang/String;D)V", "putFloat", "", "putFloat-impl", "(Landroid/os/Bundle;Ljava/lang/String;F)V", "putInt", "", "putInt-impl", "(Landroid/os/Bundle;Ljava/lang/String;I)V", "putLong", "", "putLong-impl", "(Landroid/os/Bundle;Ljava/lang/String;J)V", "putNull", "putNull-impl", "(Landroid/os/Bundle;Ljava/lang/String;)V", "putParcelable", "T", "Landroid/os/Parcelable;", "putParcelable-impl", "(Landroid/os/Bundle;Ljava/lang/String;Landroid/os/Parcelable;)V", "putJavaSerializable", "Ljava/io/Serializable;", "putJavaSerializable-impl", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/io/Serializable;)V", "putSize", "Landroid/util/Size;", "putSize-impl", "(Landroid/os/Bundle;Ljava/lang/String;Landroid/util/Size;)V", "putSizeF", "Landroid/util/SizeF;", "putSizeF-impl", "(Landroid/os/Bundle;Ljava/lang/String;Landroid/util/SizeF;)V", "putString", "putString-impl", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;)V", "putIntList", "", "putIntList-impl", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/util/List;)V", "putCharSequenceList", "putCharSequenceList-impl", "putSavedStateList", "putSavedStateList-impl", "putStringList", "putStringList-impl", "putParcelableList", "putParcelableList-impl", "putBooleanArray", "", "putBooleanArray-impl", "(Landroid/os/Bundle;Ljava/lang/String;[Z)V", "putCharArray", "", "putCharArray-impl", "(Landroid/os/Bundle;Ljava/lang/String;[C)V", "putCharSequenceArray", "", "putCharSequenceArray-impl", "(Landroid/os/Bundle;Ljava/lang/String;[Ljava/lang/CharSequence;)V", "putDoubleArray", "", "putDoubleArray-impl", "(Landroid/os/Bundle;Ljava/lang/String;[D)V", "putFloatArray", "", "putFloatArray-impl", "(Landroid/os/Bundle;Ljava/lang/String;[F)V", "putIntArray", "", "putIntArray-impl", "(Landroid/os/Bundle;Ljava/lang/String;[I)V", "putLongArray", "", "putLongArray-impl", "(Landroid/os/Bundle;Ljava/lang/String;[J)V", "putSavedStateArray", "putSavedStateArray-impl", "(Landroid/os/Bundle;Ljava/lang/String;[Landroid/os/Bundle;)V", "putStringArray", "putStringArray-impl", "(Landroid/os/Bundle;Ljava/lang/String;[Ljava/lang/String;)V", "putParcelableArray", "putParcelableArray-impl", "(Landroid/os/Bundle;Ljava/lang/String;[Landroid/os/Parcelable;)V", "putSparseParcelableArray", "Landroid/util/SparseArray;", "putSparseParcelableArray-impl", "(Landroid/os/Bundle;Ljava/lang/String;Landroid/util/SparseArray;)V", "putSavedState", "putSavedState-impl", "(Landroid/os/Bundle;Ljava/lang/String;Landroid/os/Bundle;)V", "putAll", TypedValues.TransitionType.S_FROM, "putAll-impl", "(Landroid/os/Bundle;Landroid/os/Bundle;)V", "remove", "remove-impl", "clear", "clear-impl", "(Landroid/os/Bundle;)V", "equals", "other", "equals-impl", "(Landroid/os/Bundle;Ljava/lang/Object;)Z", "hashCode", "hashCode-impl", "(Landroid/os/Bundle;)I", InAppPurchaseConstants.METHOD_TO_STRING, "toString-impl", "(Landroid/os/Bundle;)Ljava/lang/String;", "savedstate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@JvmInline
public final class SavedStateWriter {

    @NotNull
    private final Bundle source;

    @PublishedApi
    private /* synthetic */ SavedStateWriter(Bundle r3) {
        this.source = r3;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ SavedStateWriter m159boximpl(Bundle r3) {
        return new SavedStateWriter(r3);
    }

    /* JADX INFO: renamed from: clear-impl, reason: not valid java name */
    public static final void m160clearimpl(Bundle r3) {
        r3.clear();
    }

    @PublishedApi
    @NotNull
    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static Bundle m161constructorimpl(@NotNull Bundle r3) {
        Intrinsics.h(r3, "source");
        return r3;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m162equalsimpl(Bundle r3, Object r4) {
        if ((r4 instanceof SavedStateWriter) == true) goto L6;
        return false;
    L6:
        if (Intrinsics.c(r3, ((SavedStateWriter) r4).m199unboximpl()) == true) goto L8;
        return false;
    L8:
        return true;
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m163equalsimpl0(Bundle r3, Bundle r4) {
        return Intrinsics.c(r3, r4);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m164hashCodeimpl(Bundle r3) {
        return r3.hashCode();
    }

    /* JADX INFO: renamed from: putAll-impl, reason: not valid java name */
    public static final void m165putAllimpl(Bundle r3, @NotNull Bundle r4) {
        Intrinsics.h(r4, TypedValues.TransitionType.S_FROM);
        r3.putAll(r4);
    }

    /* JADX INFO: renamed from: putBinder-impl, reason: not valid java name */
    public static final void m166putBinderimpl(Bundle r3, @NotNull String r4, @NotNull IBinder r5) {
        Intrinsics.h(r4, "key");
        Intrinsics.h(r5, "value");
        r3.putBinder(r4, r5);
    }

    /* JADX INFO: renamed from: putBoolean-impl, reason: not valid java name */
    public static final void m167putBooleanimpl(Bundle r3, @NotNull String r4, boolean r5) {
        Intrinsics.h(r4, "key");
        r3.putBoolean(r4, r5);
    }

    /* JADX INFO: renamed from: putBooleanArray-impl, reason: not valid java name */
    public static final void m168putBooleanArrayimpl(Bundle r3, @NotNull String r4, @NotNull boolean[] r5) {
        Intrinsics.h(r4, "key");
        Intrinsics.h(r5, "value");
        r3.putBooleanArray(r4, r5);
    }

    /* JADX INFO: renamed from: putChar-impl, reason: not valid java name */
    public static final void m169putCharimpl(Bundle r3, @NotNull String r4, char r5) {
        Intrinsics.h(r4, "key");
        r3.putChar(r4, r5);
    }

    /* JADX INFO: renamed from: putCharArray-impl, reason: not valid java name */
    public static final void m170putCharArrayimpl(Bundle r3, @NotNull String r4, @NotNull char[] r5) {
        Intrinsics.h(r4, "key");
        Intrinsics.h(r5, "value");
        r3.putCharArray(r4, r5);
    }

    /* JADX INFO: renamed from: putCharSequence-impl, reason: not valid java name */
    public static final void m171putCharSequenceimpl(Bundle r3, @NotNull String r4, @NotNull CharSequence r5) {
        Intrinsics.h(r4, "key");
        Intrinsics.h(r5, "value");
        r3.putCharSequence(r4, r5);
    }

    /* JADX INFO: renamed from: putCharSequenceArray-impl, reason: not valid java name */
    public static final void m172putCharSequenceArrayimpl(Bundle r3, @NotNull String r4, @NotNull CharSequence[] r5) {
        Intrinsics.h(r4, "key");
        Intrinsics.h(r5, "value");
        r3.putCharSequenceArray(r4, r5);
    }

    /* JADX INFO: renamed from: putCharSequenceList-impl, reason: not valid java name */
    public static final void m173putCharSequenceListimpl(Bundle r3, @NotNull String r4, @NotNull List<? extends CharSequence> r5) {
        Intrinsics.h(r4, "key");
        Intrinsics.h(r5, "value");
        r3.putCharSequenceArrayList(r4, SavedStateWriterKt.toArrayListUnsafe(r5));
    }

    /* JADX INFO: renamed from: putDouble-impl, reason: not valid java name */
    public static final void m174putDoubleimpl(Bundle r3, @NotNull String r4, double r5) {
        Intrinsics.h(r4, "key");
        r3.putDouble(r4, r5);
    }

    /* JADX INFO: renamed from: putDoubleArray-impl, reason: not valid java name */
    public static final void m175putDoubleArrayimpl(Bundle r3, @NotNull String r4, @NotNull double[] r5) {
        Intrinsics.h(r4, "key");
        Intrinsics.h(r5, "value");
        r3.putDoubleArray(r4, r5);
    }

    /* JADX INFO: renamed from: putFloat-impl, reason: not valid java name */
    public static final void m176putFloatimpl(Bundle r3, @NotNull String r4, float r5) {
        Intrinsics.h(r4, "key");
        r3.putFloat(r4, r5);
    }

    /* JADX INFO: renamed from: putFloatArray-impl, reason: not valid java name */
    public static final void m177putFloatArrayimpl(Bundle r3, @NotNull String r4, @NotNull float[] r5) {
        Intrinsics.h(r4, "key");
        Intrinsics.h(r5, "value");
        r3.putFloatArray(r4, r5);
    }

    /* JADX INFO: renamed from: putInt-impl, reason: not valid java name */
    public static final void m178putIntimpl(Bundle r3, @NotNull String r4, int r5) {
        Intrinsics.h(r4, "key");
        r3.putInt(r4, r5);
    }

    /* JADX INFO: renamed from: putIntArray-impl, reason: not valid java name */
    public static final void m179putIntArrayimpl(Bundle r3, @NotNull String r4, @NotNull int[] r5) {
        Intrinsics.h(r4, "key");
        Intrinsics.h(r5, "value");
        r3.putIntArray(r4, r5);
    }

    /* JADX INFO: renamed from: putIntList-impl, reason: not valid java name */
    public static final void m180putIntListimpl(Bundle r3, @NotNull String r4, @NotNull List<Integer> r5) {
        Intrinsics.h(r4, "key");
        Intrinsics.h(r5, "value");
        r3.putIntegerArrayList(r4, SavedStateWriterKt.toArrayListUnsafe(r5));
    }

    /* JADX INFO: renamed from: putJavaSerializable-impl, reason: not valid java name */
    public static final <T extends Serializable> void m181putJavaSerializableimpl(Bundle r3, @NotNull String r4, @NotNull T r5) {
        Intrinsics.h(r4, "key");
        Intrinsics.h(r5, "value");
        r3.putSerializable(r4, r5);
    }

    /* JADX INFO: renamed from: putLong-impl, reason: not valid java name */
    public static final void m182putLongimpl(Bundle r3, @NotNull String r4, long r5) {
        Intrinsics.h(r4, "key");
        r3.putLong(r4, r5);
    }

    /* JADX INFO: renamed from: putLongArray-impl, reason: not valid java name */
    public static final void m183putLongArrayimpl(Bundle r3, @NotNull String r4, @NotNull long[] r5) {
        Intrinsics.h(r4, "key");
        Intrinsics.h(r5, "value");
        r3.putLongArray(r4, r5);
    }

    /* JADX INFO: renamed from: putNull-impl, reason: not valid java name */
    public static final void m184putNullimpl(Bundle r3, @NotNull String r4) {
        Intrinsics.h(r4, "key");
        r3.putString(r4, null);
    }

    /* JADX INFO: renamed from: putParcelable-impl, reason: not valid java name */
    public static final <T extends Parcelable> void m185putParcelableimpl(Bundle r3, @NotNull String r4, @NotNull T r5) {
        Intrinsics.h(r4, "key");
        Intrinsics.h(r5, "value");
        r3.putParcelable(r4, r5);
    }

    /* JADX INFO: renamed from: putParcelableArray-impl, reason: not valid java name */
    public static final <T extends Parcelable> void m186putParcelableArrayimpl(Bundle r3, @NotNull String r4, @NotNull T[] r5) {
        Intrinsics.h(r4, "key");
        Intrinsics.h(r5, "value");
        r3.putParcelableArray(r4, r5);
    }

    /* JADX INFO: renamed from: putParcelableList-impl, reason: not valid java name */
    public static final <T extends Parcelable> void m187putParcelableListimpl(Bundle r3, @NotNull String r4, @NotNull List<? extends T> r5) {
        Intrinsics.h(r4, "key");
        Intrinsics.h(r5, "value");
        r3.putParcelableArrayList(r4, SavedStateWriterKt.toArrayListUnsafe(r5));
    }

    /* JADX INFO: renamed from: putSavedState-impl, reason: not valid java name */
    public static final void m188putSavedStateimpl(Bundle r3, @NotNull String r4, @NotNull Bundle r5) {
        Intrinsics.h(r4, "key");
        Intrinsics.h(r5, "value");
        r3.putBundle(r4, r5);
    }

    /* JADX INFO: renamed from: putSavedStateArray-impl, reason: not valid java name */
    public static final void m189putSavedStateArrayimpl(Bundle r3, @NotNull String r4, @NotNull Bundle[] r5) {
        Intrinsics.h(r4, "key");
        Intrinsics.h(r5, "value");
        m186putParcelableArrayimpl(r3, r4, r5);
    }

    /* JADX INFO: renamed from: putSavedStateList-impl, reason: not valid java name */
    public static final void m190putSavedStateListimpl(Bundle r3, @NotNull String r4, @NotNull List<Bundle> r5) {
        Intrinsics.h(r4, "key");
        Intrinsics.h(r5, "value");
        m187putParcelableListimpl(r3, r4, r5);
    }

    /* JADX INFO: renamed from: putSize-impl, reason: not valid java name */
    public static final void m191putSizeimpl(Bundle r3, @NotNull String r4, @NotNull Size r5) {
        Intrinsics.h(r4, "key");
        Intrinsics.h(r5, "value");
        r3.putSize(r4, r5);
    }

    /* JADX INFO: renamed from: putSizeF-impl, reason: not valid java name */
    public static final void m192putSizeFimpl(Bundle r3, @NotNull String r4, @NotNull SizeF r5) {
        Intrinsics.h(r4, "key");
        Intrinsics.h(r5, "value");
        r3.putSizeF(r4, r5);
    }

    /* JADX INFO: renamed from: putSparseParcelableArray-impl, reason: not valid java name */
    public static final <T extends Parcelable> void m193putSparseParcelableArrayimpl(Bundle r3, @NotNull String r4, @NotNull SparseArray<T> r5) {
        Intrinsics.h(r4, "key");
        Intrinsics.h(r5, "value");
        r3.putSparseParcelableArray(r4, r5);
    }

    /* JADX INFO: renamed from: putString-impl, reason: not valid java name */
    public static final void m194putStringimpl(Bundle r3, @NotNull String r4, @NotNull String r5) {
        Intrinsics.h(r4, "key");
        Intrinsics.h(r5, "value");
        r3.putString(r4, r5);
    }

    /* JADX INFO: renamed from: putStringArray-impl, reason: not valid java name */
    public static final void m195putStringArrayimpl(Bundle r3, @NotNull String r4, @NotNull String[] r5) {
        Intrinsics.h(r4, "key");
        Intrinsics.h(r5, "value");
        r3.putStringArray(r4, r5);
    }

    /* JADX INFO: renamed from: putStringList-impl, reason: not valid java name */
    public static final void m196putStringListimpl(Bundle r3, @NotNull String r4, @NotNull List<String> r5) {
        Intrinsics.h(r4, "key");
        Intrinsics.h(r5, "value");
        r3.putStringArrayList(r4, SavedStateWriterKt.toArrayListUnsafe(r5));
    }

    /* JADX INFO: renamed from: remove-impl, reason: not valid java name */
    public static final void m197removeimpl(Bundle r3, @NotNull String r4) {
        Intrinsics.h(r4, "key");
        r3.remove(r4);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m198toStringimpl(Bundle r3) {
        return "SavedStateWriter(source=" + r3 + ')';
    }

    public boolean equals(Object r3) {
        return m162equalsimpl(this.source, r3);
    }

    public int hashCode() {
        return m164hashCodeimpl(this.source);
    }

    public String toString() {
        return m198toStringimpl(this.source);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ Bundle m199unboximpl() {
        return this.source;
    }
}
