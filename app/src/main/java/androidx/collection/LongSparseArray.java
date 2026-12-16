package androidx.collection;

import androidx.collection.internal.ContainerHelpersKt;
import androidx.exifinterface.media.ExifInterface;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.Arrays;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001a\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0016\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b \n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0011\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u001d\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0014J\b\u0010\u0015\u001a\u00020\u0010H\u0016J\u000e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0016J\u0010\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0015\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0017J\u0018\u0010\u001b\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0011\u001a\u00020\u0012H\u0096\u0002¢\u0006\u0002\u0010\u001cJ\u001d\u0010\u001b\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0015\u0010 \u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010!J\b\u0010\"\u001a\u00020\u0007H\u0016J\u0010\u0010#\u001a\u00020\u00122\u0006\u0010$\u001a\u00020\u0004H\u0016J\u001d\u0010%\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0014J\u0018\u0010&\u001a\u00020\u00102\u000e\u0010'\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0000H\u0016J\u001f\u0010(\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u001eJ\u0010\u0010)\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u001d\u0010)\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010*J\u0010\u0010+\u001a\u00020\u00102\u0006\u0010$\u001a\u00020\u0004H\u0016J\u001f\u0010,\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u001eJ%\u0010,\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010-\u001a\u00028\u00002\u0006\u0010.\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010/J\u001d\u00100\u001a\u00020\u00102\u0006\u0010$\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0002\u00101J\b\u0010\n\u001a\u00020\u0004H\u0016J\b\u00102\u001a\u000203H\u0016J\u0015\u00104\u001a\u00028\u00002\u0006\u0010$\u001a\u00020\u0004H\u0016¢\u0006\u0002\u00105R\u0012\u0010\u0006\u001a\u00020\u00078\u0000@\u0000X\u0081\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u00020\t8\u0000@\u0000X\u0081\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\n\u001a\u00020\u00048\u0000@\u0000X\u0081\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f8\u0000@\u0000X\u0081\u000e¢\u0006\u0004\n\u0002\u0010\u000e¨\u00066"}, d2 = {"Landroidx/collection/LongSparseArray;", ExifInterface.LONGITUDE_EAST, "", "initialCapacity", "", "(I)V", "garbage", "", "keys", "", "size", "values", "", "", "[Ljava/lang/Object;", "append", "", "key", "", "value", "(JLjava/lang/Object;)V", "clear", "clone", "containsKey", "containsValue", "(Ljava/lang/Object;)Z", "delete", "get", "(J)Ljava/lang/Object;", "defaultValue", "(JLjava/lang/Object;)Ljava/lang/Object;", "indexOfKey", "indexOfValue", "(Ljava/lang/Object;)I", "isEmpty", "keyAt", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "put", "putAll", "other", "putIfAbsent", "remove", "(JLjava/lang/Object;)Z", "removeAt", "replace", "oldValue", "newValue", "(JLjava/lang/Object;Ljava/lang/Object;)Z", "setValueAt", "(ILjava/lang/Object;)V", InAppPurchaseConstants.METHOD_TO_STRING, "", "valueAt", "(I)Ljava/lang/Object;", "collection"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension
public class LongSparseArray<E> implements Cloneable {

    @JvmField
    public /* synthetic */ boolean garbage;

    @JvmField
    public /* synthetic */ long[] keys;

    @JvmField
    public /* synthetic */ int size;

    @JvmField
    public /* synthetic */ Object[] values;

    @JvmOverloads
    public LongSparseArray() {
        int r3 = 0;
        this(r3, 1, null);
    }

    public void append(long r10, E r12) {
        int r3 = this.size;
        if (r3 == 0) goto L9;
        if (r10 > this.keys[r3 - 1]) goto L9;
        put(r10, r12);
        return;
    L9:
        if (this.garbage == false) goto L21;
        long[] r4 = this.keys;
        if (r3 < r4.length) goto L21;
        Object[] r5 = this.values;
        int r6 = 0;
        int r7 = 0;
    L13:
        if (r6 >= r3) goto L20;
        Object r8 = r5[r6];
        if (r8 == LongSparseArrayKt.access$getDELETED$p()) goto L19;
        if (r6 == r7) goto L18;
        r4[r7] = r4[r6];
        r5[r7] = r8;
        r5[r6] = null;
    L18:
        r7 = r7 + 1;
    L19:
        r6 = r6 + 1;
        goto L13
    L20:
        this.garbage = false;
        this.size = r7;
    L21:
        int r9 = this.size;
        if (r9 < this.keys.length) goto L24;
        int r11 = ContainerHelpersKt.idealLongArraySize(r9 + 1);
        long[] r13 = Arrays.copyOf(this.keys, r11);
        Intrinsics.g(r13, "copyOf(this, newSize)");
        this.keys = r13;
        Object[] r14 = Arrays.copyOf(this.values, r11);
        Intrinsics.g(r14, "copyOf(this, newSize)");
        this.values = r14;
    L24:
        this.keys[r9] = r10;
        this.values[r9] = r12;
        this.size = r9 + 1;
    }

    public void clear() {
        int r3 = this.size;
        Object[] r4 = this.values;
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L5;
        r4[r5] = null;
        r5 = r5 + 1;
        goto L3
    L5:
        this.size = 0;
        this.garbage = false;
    }

    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m36clone() {
        return clone();
    }

    public boolean containsKey(long r3) {
        if (indexOfKey(r3) < 0) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean containsValue(E r3) {
        if (indexOfValue(r3) < 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Deprecated
    public void delete(long r3) {
        int r4 = ContainerHelpersKt.binarySearch(this.keys, this.size, r3);
        if (r4 >= 0) goto L5;
        return;
    L5:
        if (this.values[r4] == LongSparseArrayKt.access$getDELETED$p()) goto L9;
        this.values[r4] = LongSparseArrayKt.access$getDELETED$p();
        this.garbage = true;
        return;
    }

    @Nullable
    public E get(long r3) {
        int r4 = ContainerHelpersKt.binarySearch(this.keys, this.size, r3);
        if (r4 >= 0) goto L5;
        return null;
    L5:
        if (this.values[r4] != LongSparseArrayKt.access$getDELETED$p()) goto L8;
        return null;
    L8:
        return (E) this.values[r4];
    }

    public int indexOfKey(long r10) {
        if (this.garbage == false) goto L14;
        int r3 = this.size;
        long[] r4 = this.keys;
        Object[] r5 = this.values;
        int r6 = 0;
        int r7 = 0;
    L5:
        if (r6 >= r3) goto L12;
        Object r8 = r5[r6];
        if (r8 == LongSparseArrayKt.access$getDELETED$p()) goto L11;
        if (r6 == r7) goto L10;
        r4[r7] = r4[r6];
        r5[r7] = r8;
        r5[r6] = null;
    L10:
        r7 = r7 + 1;
    L11:
        r6 = r6 + 1;
        goto L5
    L12:
        this.garbage = false;
        this.size = r7;
    L14:
        return ContainerHelpersKt.binarySearch(this.keys, this.size, r10);
    }

    public int indexOfValue(E r10) {
        int r3 = 0;
        if (this.garbage == false) goto L13;
        int r4 = this.size;
        long[] r5 = this.keys;
        Object[] r6 = this.values;
        int r7 = 0;
        int r8 = 0;
    L5:
        if (r7 >= r4) goto L12;
        Object r9 = r6[r7];
        if (r9 == LongSparseArrayKt.access$getDELETED$p()) goto L11;
        if (r7 == r8) goto L10;
        r5[r8] = r5[r7];
        r6[r8] = r9;
        r6[r7] = null;
    L10:
        r8 = r8 + 1;
    L11:
        r7 = r7 + 1;
        goto L5
    L12:
        this.garbage = false;
        this.size = r8;
    L13:
        int r11 = this.size;
    L14:
        if (r3 >= r11) goto L19;
        if (this.values[r3] == r10) goto L17;
        r3 = r3 + 1;
        goto L14
    L17:
        return r3;
    L19:
        return -1;
    }

    public boolean isEmpty() {
        if (size() != 0) goto L6;
        return true;
    L6:
        return false;
    }

    public long keyAt(int r10) {
        if (r10 < 0) goto L19;
        int r3 = this.size;
        if (r10 >= r3) goto L19;
        if (this.garbage == false) goto L17;
        long[] r4 = this.keys;
        Object[] r5 = this.values;
        int r6 = 0;
        int r7 = 0;
    L8:
        if (r6 >= r3) goto L15;
        Object r8 = r5[r6];
        if (r8 == LongSparseArrayKt.access$getDELETED$p()) goto L14;
        if (r6 == r7) goto L13;
        r4[r7] = r4[r6];
        r5[r7] = r8;
        r5[r6] = null;
    L13:
        r7 = r7 + 1;
    L14:
        r6 = r6 + 1;
        goto L8
    L15:
        this.garbage = false;
        this.size = r7;
    L17:
        return this.keys[r10];
    L19:
        throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + r10).toString());
    }

    public void put(long r10, E r12) {
        int r3 = ContainerHelpersKt.binarySearch(this.keys, this.size, r10);
        if (r3 < 0) goto L6;
        this.values[r3] = r12;
        return;
    L6:
        int r4 = ~r3;
        if (r4 >= this.size) goto L13;
        if (this.values[r4] != LongSparseArrayKt.access$getDELETED$p()) goto L13;
        this.keys[r4] = r10;
        this.values[r4] = r12;
        return;
    L13:
        if (this.garbage == false) goto L25;
        int r5 = this.size;
        long[] r6 = this.keys;
        if (r5 < r6.length) goto L25;
        Object[] r7 = this.values;
        int r8 = 0;
        int r9 = 0;
    L17:
        if (r8 >= r5) goto L24;
        Object r11 = r7[r8];
        if (r11 == LongSparseArrayKt.access$getDELETED$p()) goto L23;
        if (r8 == r9) goto L22;
        r6[r9] = r6[r8];
        r7[r9] = r11;
        r7[r8] = null;
    L22:
        r9 = r9 + 1;
    L23:
        r8 = r8 + 1;
        goto L17
    L24:
        this.garbage = false;
        this.size = r9;
        r4 = ~ContainerHelpersKt.binarySearch(this.keys, r9, r10);
    L25:
        int r13 = this.size;
        if (r13 < this.keys.length) goto L28;
        int r14 = ContainerHelpersKt.idealLongArraySize(r13 + 1);
        long[] r15 = Arrays.copyOf(this.keys, r14);
        Intrinsics.g(r15, "copyOf(this, newSize)");
        this.keys = r15;
        Object[] r16 = Arrays.copyOf(this.values, r14);
        Intrinsics.g(r16, "copyOf(this, newSize)");
        this.values = r16;
    L28:
        int r17 = this.size;
        if ((r17 - r4) == 0) goto L31;
        long[] r18 = this.keys;
        int r19 = r4 + 1;
        ArraysKt.m(r18, r18, r19, r4, r17);
        Object[] r20 = this.values;
        ArraysKt.n(r20, r20, r19, r4, this.size);
    L31:
        this.keys[r4] = r10;
        this.values[r4] = r12;
        this.size++;
    }

    public void putAll(@NotNull LongSparseArray<? extends E> r6) {
        Intrinsics.h(r6, "other");
        int r3 = r6.size();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L5;
        put(r6.keyAt(r4), r6.valueAt(r4));
        r4 = r4 + 1;
        goto L3
    }

    @Nullable
    public E putIfAbsent(long r3, E r4) {
        E r5 = get(r3);
        if (r5 != null) goto L5;
        put(r3, r4);
    L5:
        return r5;
    }

    public void remove(long r3) {
        int r4 = ContainerHelpersKt.binarySearch(this.keys, this.size, r3);
        if (r4 >= 0) goto L5;
        return;
    L5:
        if (this.values[r4] == LongSparseArrayKt.access$getDELETED$p()) goto L9;
        this.values[r4] = LongSparseArrayKt.access$getDELETED$p();
        this.garbage = true;
        return;
    }

    public void removeAt(int r3) {
        if (this.values[r3] == LongSparseArrayKt.access$getDELETED$p()) goto L6;
        this.values[r3] = LongSparseArrayKt.access$getDELETED$p();
        this.garbage = true;
        return;
    }

    @Nullable
    public E replace(long r3, E r4) {
        int r5 = indexOfKey(r3);
        if (r5 < 0) goto L6;
        Object[] r6 = this.values;
        E r7 = (E) r6[r5];
        r6[r5] = r4;
        return r7;
    L6:
        return null;
    }

    public void setValueAt(int r10, E r11) {
        if (r10 < 0) goto L19;
        int r3 = this.size;
        if (r10 >= r3) goto L19;
        if (this.garbage == false) goto L16;
        long[] r4 = this.keys;
        Object[] r5 = this.values;
        int r6 = 0;
        int r7 = 0;
    L8:
        if (r6 >= r3) goto L15;
        Object r8 = r5[r6];
        if (r8 == LongSparseArrayKt.access$getDELETED$p()) goto L14;
        if (r6 == r7) goto L13;
        r4[r7] = r4[r6];
        r5[r7] = r8;
        r5[r6] = null;
    L13:
        r7 = r7 + 1;
    L14:
        r6 = r6 + 1;
        goto L8
    L15:
        this.garbage = false;
        this.size = r7;
    L16:
        this.values[r10] = r11;
        return;
    L19:
        throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + r10).toString());
    }

    public int size() {
        if (this.garbage == false) goto L14;
        int r3 = this.size;
        long[] r4 = this.keys;
        Object[] r5 = this.values;
        int r6 = 0;
        int r7 = 0;
    L5:
        if (r6 >= r3) goto L12;
        Object r8 = r5[r6];
        if (r8 == LongSparseArrayKt.access$getDELETED$p()) goto L11;
        if (r6 == r7) goto L10;
        r4[r7] = r4[r6];
        r5[r7] = r8;
        r5[r6] = null;
    L10:
        r7 = r7 + 1;
    L11:
        r6 = r6 + 1;
        goto L5
    L12:
        this.garbage = false;
        this.size = r7;
    L14:
        return this.size;
    }

    @NotNull
    public String toString() {
        if (size() > 0) goto L6;
        return "{}";
    L6:
        StringBuilder r3 = new StringBuilder(this.size * 28);
        r3.append('{');
        int r4 = this.size;
        int r5 = 0;
    L7:
        if (r5 >= r4) goto L15;
        if (r5 <= 0) goto L10;
        r3.append(", ");
    L10:
        r3.append(keyAt(r5));
        r3.append('=');
        E r6 = valueAt(r5);
        if (r6 == r3) goto L13;
        r3.append(r6);
    L14:
        r5 = r5 + 1;
        goto L7
    L13:
        r3.append("(this Map)");
        goto L14
    L15:
        r3.append('}');
        String r7 = r3.toString();
        Intrinsics.g(r7, "StringBuilder(capacity).…builderAction).toString()");
        return r7;
    }

    public E valueAt(int r10) {
        if (r10 < 0) goto L19;
        int r3 = this.size;
        if (r10 >= r3) goto L19;
        if (this.garbage == false) goto L17;
        long[] r4 = this.keys;
        Object[] r5 = this.values;
        int r6 = 0;
        int r7 = 0;
    L8:
        if (r6 >= r3) goto L15;
        Object r8 = r5[r6];
        if (r8 == LongSparseArrayKt.access$getDELETED$p()) goto L14;
        if (r6 == r7) goto L13;
        r4[r7] = r4[r6];
        r5[r7] = r8;
        r5[r6] = null;
    L13:
        r7 = r7 + 1;
    L14:
        r6 = r6 + 1;
        goto L8
    L15:
        this.garbage = false;
        this.size = r7;
    L17:
        return (E) this.values[r10];
    L19:
        throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + r10).toString());
    }

    @JvmOverloads
    public LongSparseArray(int r3) {
        if (r3 != 0) goto L6;
        this.keys = ContainerHelpersKt.EMPTY_LONGS;
        this.values = ContainerHelpersKt.EMPTY_OBJECTS;
        return;
    L6:
        int r4 = ContainerHelpersKt.idealLongArraySize(r3);
        this.keys = new long[r4];
        this.values = new Object[r4];
    }

    @NotNull
    public LongSparseArray<E> clone() {
        Object r3 = super.clone();
        Intrinsics.f(r3, "null cannot be cast to non-null type androidx.collection.LongSparseArray<E of androidx.collection.LongSparseArray>");
        LongSparseArray<E> r4 = (LongSparseArray) r3;
        r4.keys = (long[]) this.keys.clone();
        r4.values = (Object[]) this.values.clone();
        return r4;
    }

    public E get(long r3, E r5) {
        int r4 = ContainerHelpersKt.binarySearch(this.keys, this.size, r3);
        if (r4 >= 0) goto L5;
    L9:
        return r5;
    L5:
        if (this.values[r4] == LongSparseArrayKt.access$getDELETED$p()) goto L9;
        return (E) this.values[r4];
    }

    public boolean replace(long r3, E r4, E r5) {
        int r6 = indexOfKey(r3);
        if (r6 >= 0) goto L5;
        return false;
    L5:
        if (Intrinsics.c(this.values[r6], r4) == false) goto L10;
        this.values[r6] = r5;
        return true;
    L10:
        return false;
    }

    public boolean remove(long r3, E r4) {
        int r5 = indexOfKey(r3);
        if (r5 >= 0) goto L5;
        return false;
    L5:
        if (Intrinsics.c(r4, valueAt(r5)) == false) goto L10;
        removeAt(r5);
        return true;
    L10:
        return false;
    }

    public /* synthetic */ LongSparseArray(int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 1) == 0) goto L5;
        r3 = 10;
    L5:
        this(r3);
    }
}
