package androidx.collection;

import androidx.collection.internal.ContainerHelpersKt;
import androidx.exifinterface.media.ExifInterface;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u001b\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a.\u0010\u0002\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u0002H\u0004H\u0080\b¢\u0006\u0002\u0010\t\u001a\u0019\u0010\n\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u0005H\u0080\b\u001a!\u0010\u000b\u001a\u00020\f\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0080\b\u001a&\u0010\r\u001a\u00020\f\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00052\u0006\u0010\b\u001a\u0002H\u0004H\u0080\b¢\u0006\u0002\u0010\u000e\u001a'\u0010\u000f\u001a\u0004\u0018\u0001H\u0004\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000¢\u0006\u0002\u0010\u0010\u001a-\u0010\u000f\u001a\u0002H\u0004\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u0002H\u0004H\u0000¢\u0006\u0002\u0010\u0012\u001a!\u0010\u0013\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0080\b\u001a&\u0010\u0014\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00052\u0006\u0010\b\u001a\u0002H\u0004H\u0080\b¢\u0006\u0002\u0010\u0015\u001a\u0019\u0010\u0016\u001a\u00020\f\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u0005H\u0080\b\u001a!\u0010\u0017\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00052\u0006\u0010\u0018\u001a\u00020\u0007H\u0080\b\u001a.\u0010\u0019\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u0002H\u0004H\u0080\b¢\u0006\u0002\u0010\t\u001a)\u0010\u001a\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00052\u000e\u0010\u001b\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\u00040\u0005H\u0080\b\u001a0\u0010\u001c\u001a\u0004\u0018\u0001H\u0004\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u0002H\u0004H\u0080\b¢\u0006\u0002\u0010\u0012\u001a \u0010\u001d\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000\u001a+\u0010\u001d\u001a\u00020\f\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0001H\u0080\b\u001a!\u0010\u001e\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00052\u0006\u0010\u0018\u001a\u00020\u0007H\u0080\b\u001a)\u0010\u001f\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00052\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0007H\u0080\b\u001a0\u0010!\u001a\u0004\u0018\u0001H\u0004\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u0002H\u0004H\u0080\b¢\u0006\u0002\u0010\u0012\u001a6\u0010!\u001a\u00020\f\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\"\u001a\u0002H\u00042\u0006\u0010#\u001a\u0002H\u0004H\u0080\b¢\u0006\u0002\u0010$\u001a.\u0010%\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00052\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\b\u001a\u0002H\u0004H\u0080\b¢\u0006\u0002\u0010\t\u001a\u0019\u0010&\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u0005H\u0080\b\u001a\u0019\u0010'\u001a\u00020(\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u0005H\u0080\b\u001a&\u0010)\u001a\u0002H\u0004\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00052\u0006\u0010\u0018\u001a\u00020\u0007H\u0080\b¢\u0006\u0002\u0010\u0010\u001a\u0018\u0010*\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u0005H\u0002\u001a:\u0010+\u001a\u0002H,\"\u0004\b\u0000\u0010\u0004\"\n\b\u0001\u0010,*\u0004\u0018\u0001H\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u0002H,H\u0082\b¢\u0006\u0002\u0010\u0012\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"DELETED", "", "commonAppend", "", ExifInterface.LONGITUDE_EAST, "Landroidx/collection/SparseArrayCompat;", "key", "", "value", "(Landroidx/collection/SparseArrayCompat;ILjava/lang/Object;)V", "commonClear", "commonContainsKey", "", "commonContainsValue", "(Landroidx/collection/SparseArrayCompat;Ljava/lang/Object;)Z", "commonGet", "(Landroidx/collection/SparseArrayCompat;I)Ljava/lang/Object;", "defaultValue", "(Landroidx/collection/SparseArrayCompat;ILjava/lang/Object;)Ljava/lang/Object;", "commonIndexOfKey", "commonIndexOfValue", "(Landroidx/collection/SparseArrayCompat;Ljava/lang/Object;)I", "commonIsEmpty", "commonKeyAt", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "commonPut", "commonPutAll", "other", "commonPutIfAbsent", "commonRemove", "commonRemoveAt", "commonRemoveAtRange", "size", "commonReplace", "oldValue", "newValue", "(Landroidx/collection/SparseArrayCompat;ILjava/lang/Object;Ljava/lang/Object;)Z", "commonSetValueAt", "commonSize", "commonToString", "", "commonValueAt", "gc", "internalGet", "T", "collection"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension
public final class SparseArrayCompatKt {

    @NotNull
    private static final Object DELETED = null;

    static {
        DELETED = new Object();
    }

    public static final /* synthetic */ void access$gc(SparseArrayCompat r3) {
        gc(r3);
    }

    public static final /* synthetic */ Object access$getDELETED$p() {
        return DELETED;
    }

    public static final <E> void commonAppend(@NotNull SparseArrayCompat<E> r4, int r5, E r6) {
        Intrinsics.h(r4, "<this>");
        int r3 = r4.size;
        if (r3 == 0) goto L9;
        if (r5 > r4.keys[r3 - 1]) goto L9;
        r4.put(r5, r6);
        return;
    L9:
        if (r4.garbage == true) goto L11;
    L13:
        int r7 = r4.size;
        if (r7 < r4.keys.length) goto L16;
        int r8 = ContainerHelpersKt.idealIntArraySize(r7 + 1);
        int[] r9 = Arrays.copyOf(r4.keys, r8);
        Intrinsics.g(r9, "copyOf(this, newSize)");
        r4.keys = r9;
        Object[] r10 = Arrays.copyOf(r4.values, r8);
        Intrinsics.g(r10, "copyOf(this, newSize)");
        r4.values = r10;
    L16:
        r4.keys[r7] = r5;
        r4.values[r7] = r6;
        r4.size = r7 + 1;
        return;
    L11:
        if (r3 < r4.keys.length) goto L13;
        access$gc(r4);
        goto L13
    }

    public static final <E> void commonClear(@NotNull SparseArrayCompat<E> r5) {
        Intrinsics.h(r5, "<this>");
        int r3 = r5.size;
        Object[] r4 = r5.values;
        int r6 = 0;
    L3:
        if (r6 >= r3) goto L5;
        r4[r6] = null;
        r6 = r6 + 1;
        goto L3
    L5:
        r5.size = 0;
        r5.garbage = false;
    }

    public static final <E> boolean commonContainsKey(@NotNull SparseArrayCompat<E> r3, int r4) {
        Intrinsics.h(r3, "<this>");
        if (r3.indexOfKey(r4) < 0) goto L6;
        return true;
    L6:
        return false;
    }

    public static final <E> boolean commonContainsValue(@NotNull SparseArrayCompat<E> r4, E r5) {
        Intrinsics.h(r4, "<this>");
        if (r4.garbage == false) goto L5;
        access$gc(r4);
    L5:
        int r3 = r4.size;
        int r6 = 0;
    L6:
        if (r6 >= r3) goto L11;
        if (r4.values[r6] == r5) goto L12;
        r6 = r6 + 1;
    L12:
        if (r6 < 0) goto L15;
        return true;
    L15:
        return false;
    L11:
        r6 = -1;
        goto L12
    }

    @Nullable
    public static final <E> E commonGet(@NotNull SparseArrayCompat<E> r3, int r4) {
        Intrinsics.h(r3, "<this>");
        int r5 = ContainerHelpersKt.binarySearch(r3.keys, r3.size, r4);
        if (r5 < 0) goto L8;
        E r6 = (E) r3.values[r5];
        if (r6 == DELETED) goto L10;
        return r6;
    L10:
        return null;
    L8:
        return null;
    }

    public static final <E> int commonIndexOfKey(@NotNull SparseArrayCompat<E> r3, int r4) {
        Intrinsics.h(r3, "<this>");
        if (r3.garbage == false) goto L6;
        access$gc(r3);
    L6:
        return ContainerHelpersKt.binarySearch(r3.keys, r3.size, r4);
    }

    public static final <E> int commonIndexOfValue(@NotNull SparseArrayCompat<E> r3, E r4) {
        Intrinsics.h(r3, "<this>");
        if (r3.garbage == false) goto L5;
        access$gc(r3);
    L5:
        int r5 = r3.size;
        int r6 = 0;
    L6:
        if (r6 >= r5) goto L11;
        if (r3.values[r6] == r4) goto L9;
        r6 = r6 + 1;
        goto L6
    L9:
        return r6;
    L11:
        return -1;
    }

    public static final <E> boolean commonIsEmpty(@NotNull SparseArrayCompat<E> r3) {
        Intrinsics.h(r3, "<this>");
        if (r3.size() != 0) goto L6;
        return true;
    L6:
        return false;
    }

    public static final <E> int commonKeyAt(@NotNull SparseArrayCompat<E> r3, int r4) {
        Intrinsics.h(r3, "<this>");
        if (r3.garbage == false) goto L6;
        access$gc(r3);
    L6:
        return r3.keys[r4];
    }

    public static final <E> void commonPut(@NotNull SparseArrayCompat<E> r4, int r5, E r6) {
        Intrinsics.h(r4, "<this>");
        int r3 = ContainerHelpersKt.binarySearch(r4.keys, r4.size, r5);
        if (r3 < 0) goto L6;
        r4.values[r3] = r6;
        return;
    L6:
        int r7 = ~r3;
        if (r7 >= r4.size) goto L13;
        if (r4.values[r7] != access$getDELETED$p()) goto L13;
        r4.keys[r7] = r5;
        r4.values[r7] = r6;
        return;
    L13:
        if (r4.garbage == true) goto L15;
    L17:
        int r8 = r4.size;
        if (r8 < r4.keys.length) goto L20;
        int r9 = ContainerHelpersKt.idealIntArraySize(r8 + 1);
        int[] r10 = Arrays.copyOf(r4.keys, r9);
        Intrinsics.g(r10, "copyOf(this, newSize)");
        r4.keys = r10;
        Object[] r11 = Arrays.copyOf(r4.values, r9);
        Intrinsics.g(r11, "copyOf(this, newSize)");
        r4.values = r11;
    L20:
        int r12 = r4.size;
        if ((r12 - r7) == 0) goto L23;
        int[] r13 = r4.keys;
        int r14 = r7 + 1;
        ArraysKt.l(r13, r13, r14, r7, r12);
        Object[] r15 = r4.values;
        ArraysKt.n(r15, r15, r14, r7, r4.size);
    L23:
        r4.keys[r7] = r5;
        r4.values[r7] = r6;
        r4.size++;
        return;
    L15:
        if (r4.size < r4.keys.length) goto L17;
        access$gc(r4);
        r7 = ~ContainerHelpersKt.binarySearch(r4.keys, r4.size, r5);
        goto L17
    }

    public static final <E> void commonPutAll(@NotNull SparseArrayCompat<E> r8, @NotNull SparseArrayCompat<? extends E> r9) {
        Intrinsics.h(r8, "<this>");
        Intrinsics.h(r9, "other");
        int r3 = r9.size();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L25;
        int r5 = r9.keyAt(r4);
        E r6 = r9.valueAt(r4);
        int r7 = ContainerHelpersKt.binarySearch(r8.keys, r8.size, r5);
        if (r7 < 0) goto L7;
        r8.values[r7] = r6;
    L24:
        r4 = r4 + 1;
        goto L3
    L7:
        int r10 = ~r7;
        if (r10 >= r8.size) goto L13;
        if (r8.values[r10] != access$getDELETED$p()) goto L13;
        r8.keys[r10] = r5;
        r8.values[r10] = r6;
    L13:
        if (r8.garbage == true) goto L15;
    L17:
        int r11 = r8.size;
        if (r11 < r8.keys.length) goto L20;
        int r12 = ContainerHelpersKt.idealIntArraySize(r11 + 1);
        int[] r13 = Arrays.copyOf(r8.keys, r12);
        Intrinsics.g(r13, "copyOf(this, newSize)");
        r8.keys = r13;
        Object[] r14 = Arrays.copyOf(r8.values, r12);
        Intrinsics.g(r14, "copyOf(this, newSize)");
        r8.values = r14;
    L20:
        int r15 = r8.size;
        if ((r15 - r10) == 0) goto L23;
        int[] r16 = r8.keys;
        int r17 = r10 + 1;
        ArraysKt.l(r16, r16, r17, r10, r15);
        Object[] r18 = r8.values;
        ArraysKt.n(r18, r18, r17, r10, r8.size);
    L23:
        r8.keys[r10] = r5;
        r8.values[r10] = r6;
        r8.size++;
        goto L24
    L15:
        if (r8.size < r8.keys.length) goto L17;
        access$gc(r8);
        r10 = ~ContainerHelpersKt.binarySearch(r8.keys, r8.size, r5);
        goto L17
    }

    @Nullable
    public static final <E> E commonPutIfAbsent(@NotNull SparseArrayCompat<E> r5, int r6, E r7) {
        Intrinsics.h(r5, "<this>");
        E r3 = (E) commonGet(r5, r6);
        if (r3 != null) goto L26;
        int r4 = ContainerHelpersKt.binarySearch(r5.keys, r5.size, r6);
        if (r4 < 0) goto L8;
        r5.values[r4] = r7;
        return r3;
    L8:
        int r8 = ~r4;
        if (r8 >= r5.size) goto L15;
        if (r5.values[r8] != access$getDELETED$p()) goto L15;
        r5.keys[r8] = r6;
        r5.values[r8] = r7;
        return r3;
    L15:
        if (r5.garbage == true) goto L17;
    L19:
        int r9 = r5.size;
        if (r9 < r5.keys.length) goto L22;
        int r10 = ContainerHelpersKt.idealIntArraySize(r9 + 1);
        int[] r11 = Arrays.copyOf(r5.keys, r10);
        Intrinsics.g(r11, "copyOf(this, newSize)");
        r5.keys = r11;
        Object[] r12 = Arrays.copyOf(r5.values, r10);
        Intrinsics.g(r12, "copyOf(this, newSize)");
        r5.values = r12;
    L22:
        int r13 = r5.size;
        if ((r13 - r8) == 0) goto L25;
        int[] r14 = r5.keys;
        int r15 = r8 + 1;
        ArraysKt.l(r14, r14, r15, r8, r13);
        Object[] r16 = r5.values;
        ArraysKt.n(r16, r16, r15, r8, r5.size);
    L25:
        r5.keys[r8] = r6;
        r5.values[r8] = r7;
        r5.size++;
        goto L26
    L17:
        if (r5.size < r5.keys.length) goto L19;
        access$gc(r5);
        r8 = ~ContainerHelpersKt.binarySearch(r5.keys, r5.size, r6);
    L26:
        return r3;
    }

    public static final <E> void commonRemove(@NotNull SparseArrayCompat<E> r3, int r4) {
        Intrinsics.h(r3, "<this>");
        int r5 = ContainerHelpersKt.binarySearch(r3.keys, r3.size, r4);
        if (r5 < 0) goto L8;
        Object[] r6 = r3.values;
        Object r7 = r6[r5];
        Object r8 = DELETED;
        if (r7 == r8) goto L9;
        r6[r5] = r8;
        r3.garbage = true;
        return;
    L9:
        return;
    }

    public static final <E> void commonRemoveAt(@NotNull SparseArrayCompat<E> r3, int r4) {
        Intrinsics.h(r3, "<this>");
        if (r3.values[r4] == access$getDELETED$p()) goto L6;
        r3.values[r4] = access$getDELETED$p();
        r3.garbage = true;
        return;
    }

    public static final <E> void commonRemoveAtRange(@NotNull SparseArrayCompat<E> r3, int r4, int r5) {
        Intrinsics.h(r3, "<this>");
        int r6 = Math.min(r5, r4 + r5);
    L3:
        if (r4 >= r6) goto L5;
        r3.removeAt(r4);
        r4 = r4 + 1;
        goto L3
    }

    @Nullable
    public static final <E> E commonReplace(@NotNull SparseArrayCompat<E> r3, int r4, E r5) {
        Intrinsics.h(r3, "<this>");
        int r6 = r3.indexOfKey(r4);
        if (r6 < 0) goto L6;
        Object[] r7 = r3.values;
        E r8 = (E) r7[r6];
        r7[r6] = r5;
        return r8;
    L6:
        return null;
    }

    public static final <E> void commonSetValueAt(@NotNull SparseArrayCompat<E> r3, int r4, E r5) {
        Intrinsics.h(r3, "<this>");
        if (r3.garbage == false) goto L5;
        access$gc(r3);
    L5:
        r3.values[r4] = r5;
    }

    public static final <E> int commonSize(@NotNull SparseArrayCompat<E> r3) {
        Intrinsics.h(r3, "<this>");
        if (r3.garbage == false) goto L6;
        access$gc(r3);
    L6:
        return r3.size;
    }

    @NotNull
    public static final <E> String commonToString(@NotNull SparseArrayCompat<E> r4) {
        Intrinsics.h(r4, "<this>");
        if (r4.size() > 0) goto L6;
        return "{}";
    L6:
        StringBuilder r3 = new StringBuilder(r4.size * 28);
        r3.append('{');
        int r5 = r4.size;
        int r6 = 0;
    L7:
        if (r6 >= r5) goto L15;
        if (r6 <= 0) goto L10;
        r3.append(", ");
    L10:
        r3.append(r4.keyAt(r6));
        r3.append('=');
        E r7 = r4.valueAt(r6);
        if (r7 == r4) goto L13;
        r3.append(r7);
    L14:
        r6 = r6 + 1;
        goto L7
    L13:
        r3.append("(this Map)");
        goto L14
    L15:
        r3.append('}');
        String r8 = r3.toString();
        Intrinsics.g(r8, "buffer.toString()");
        return r8;
    }

    public static final <E> E commonValueAt(@NotNull SparseArrayCompat<E> r3, int r4) {
        Intrinsics.h(r3, "<this>");
        if (r3.garbage == false) goto L6;
        access$gc(r3);
    L6:
        return (E) r3.values[r4];
    }

    private static final <E> void gc(SparseArrayCompat<E> r8) {
        int r3 = r8.size;
        int[] r4 = r8.keys;
        Object[] r5 = r8.values;
        int r6 = 0;
        int r7 = 0;
    L3:
        if (r6 >= r3) goto L10;
        Object r9 = r5[r6];
        if (r9 == DELETED) goto L9;
        if (r6 == r7) goto L8;
        r4[r7] = r4[r6];
        r5[r7] = r9;
        r5[r6] = null;
    L8:
        r7 = r7 + 1;
    L9:
        r6 = r6 + 1;
        goto L3
    L10:
        r8.garbage = false;
        r8.size = r7;
    }

    private static final <E, T extends E> T internalGet(SparseArrayCompat<E> r3, int r4, T r5) {
        int r6 = ContainerHelpersKt.binarySearch(r3.keys, r3.size, r4);
        if (r6 < 0) goto L8;
        T r7 = (T) r3.values[r6];
        if (r7 == DELETED) goto L8;
        return r7;
    L8:
        return r5;
    }

    public static final <E> E commonGet(@NotNull SparseArrayCompat<E> r3, int r4, E r5) {
        Intrinsics.h(r3, "<this>");
        int r6 = ContainerHelpersKt.binarySearch(r3.keys, r3.size, r4);
        if (r6 < 0) goto L8;
        E r7 = (E) r3.values[r6];
        if (r7 == DELETED) goto L8;
        return r7;
    L8:
        return r5;
    }

    public static final <E> boolean commonReplace(@NotNull SparseArrayCompat<E> r3, int r4, E r5, E r6) {
        Intrinsics.h(r3, "<this>");
        int r7 = r3.indexOfKey(r4);
        if (r7 >= 0) goto L5;
        return false;
    L5:
        if (Intrinsics.c(r3.values[r7], r5) == false) goto L10;
        r3.values[r7] = r6;
        return true;
    L10:
        return false;
    }

    public static final <E> boolean commonRemove(@NotNull SparseArrayCompat<E> r3, int r4, @Nullable Object r5) {
        Intrinsics.h(r3, "<this>");
        int r6 = r3.indexOfKey(r4);
        if (r6 >= 0) goto L5;
        return false;
    L5:
        if (Intrinsics.c(r5, r3.valueAt(r6)) == false) goto L10;
        r3.removeAt(r6);
        return true;
    L10:
        return false;
    }
}
