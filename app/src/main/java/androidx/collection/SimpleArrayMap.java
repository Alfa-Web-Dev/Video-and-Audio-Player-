package androidx.collection;

import androidx.collection.internal.ContainerHelpersKt;
import androidx.exifinterface.media.ExifInterface;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b)\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003B!\b\u0016\u0012\u0018\u0010\u0004\u001a\u0014\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0006\b\u0001\u0012\u00028\u0001\u0018\u00010\u0000¢\u0006\u0002\u0010\u0005B\u0011\b\u0007\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u0015\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\u0014J\u0010\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0007H\u0016J\u0013\u0010\u0019\u001a\u00020\u00122\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003H\u0096\u0002J\u0018\u0010\u001b\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0013\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\u001cJ\u001f\u0010\u001d\u001a\u00028\u00012\b\u0010\u0013\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u001e\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\u001fJ,\u0010 \u001a\u0002H!\"\n\b\u0002\u0010!*\u0004\u0018\u00018\u00012\b\u0010\u0013\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u001e\u001a\u0002H!H\u0082\b¢\u0006\u0002\u0010\u001fJ\b\u0010\"\u001a\u00020\u0007H\u0016J\u001d\u0010#\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00028\u00002\u0006\u0010$\u001a\u00020\u0007H\u0002¢\u0006\u0002\u0010%J\u0015\u0010&\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010'J\b\u0010(\u001a\u00020\u0007H\u0002J\u0017\u0010)\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00028\u0001H\u0001¢\u0006\u0004\b*\u0010'J\b\u0010+\u001a\u00020\u0012H\u0016J\u0015\u0010,\u001a\u00028\u00002\u0006\u0010-\u001a\u00020\u0007H\u0016¢\u0006\u0002\u0010.J\u001f\u0010/\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0013\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\u001fJ \u00100\u001a\u00020\u00102\u0016\u0010\u0004\u001a\u0012\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0006\b\u0001\u0012\u00028\u00010\u0000H\u0016J\u001f\u00101\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0013\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\u001fJ\u0017\u00102\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u001cJ\u001d\u00102\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00028\u0001H\u0016¢\u0006\u0002\u00103J\u0015\u00104\u001a\u00028\u00012\u0006\u0010-\u001a\u00020\u0007H\u0016¢\u0006\u0002\u0010.J\u001f\u00105\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0013\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\u001fJ%\u00105\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00028\u00002\u0006\u00106\u001a\u00028\u00012\u0006\u00107\u001a\u00028\u0001H\u0016¢\u0006\u0002\u00108J\u001d\u00109\u001a\u00028\u00012\u0006\u0010-\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010:J\b\u0010\u000e\u001a\u00020\u0007H\u0016J\b\u0010;\u001a\u00020<H\u0016J\u0015\u0010=\u001a\u00028\u00012\u0006\u0010-\u001a\u00020\u0007H\u0016¢\u0006\u0002\u0010.R\u0018\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006>"}, d2 = {"Landroidx/collection/SimpleArrayMap;", "K", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "", "map", "(Landroidx/collection/SimpleArrayMap;)V", "capacity", "", "(I)V", "array", "", "[Ljava/lang/Object;", "hashes", "", "size", "clear", "", "containsKey", "", "key", "(Ljava/lang/Object;)Z", "containsValue", "value", "ensureCapacity", "minimumCapacity", "equals", "other", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", "getOrDefault", "defaultValue", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "getOrDefaultInternal", "T", "hashCode", "indexOf", "hash", "(Ljava/lang/Object;I)I", "indexOfKey", "(Ljava/lang/Object;)I", "indexOfNull", "indexOfValue", "__restricted$indexOfValue", "isEmpty", "keyAt", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "(I)Ljava/lang/Object;", "put", "putAll", "putIfAbsent", "remove", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "removeAt", "replace", "oldValue", "newValue", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z", "setValueAt", "(ILjava/lang/Object;)Ljava/lang/Object;", InAppPurchaseConstants.METHOD_TO_STRING, "", "valueAt", "collection"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension
public class SimpleArrayMap<K, V> {

    @NotNull
    private Object[] array;

    @NotNull
    private int[] hashes;
    private int size;

    @JvmOverloads
    public SimpleArrayMap() {
        int r3 = 0;
        this(r3, 1, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final <T extends V> T getOrDefaultInternal(Object r3, T r4) {
        int r5 = indexOfKey(r3);
        if (r5 >= 0) goto L5;
        return r4;
    L5:
        return (T) this.array[(r5 << 1) + 1];
    }

    private final int indexOf(K r6, int r7) {
        int r3 = this.size;
        if (r3 != 0) goto L6;
        return -1;
    L6:
        int r4 = ContainerHelpersKt.binarySearch(this.hashes, r3, r7);
        if (r4 >= 0) goto L10;
    L11:
        return r4;
    L10:
        if (Intrinsics.c(r6, this.array[r4 << 1]) == true) goto L11;
        int r5 = r4 + 1;
    L13:
        if (r5 >= r3) goto L20;
        if (this.hashes[r5] != r7) goto L20;
        if (Intrinsics.c(r6, this.array[r5 << 1]) == true) goto L18;
        r5 = r5 + 1;
        goto L13
    L18:
        return r5;
    L20:
        int r8 = r4 - 1;
    L21:
        if (r8 < 0) goto L29;
        if (this.hashes[r8] != r7) goto L29;
        if (Intrinsics.c(r6, this.array[r8 << 1]) == true) goto L26;
        r8 = r8 - 1;
        goto L21
    L26:
        return r8;
    L29:
        return ~r5;
    }

    private final int indexOfNull() {
        int r3 = this.size;
        if (r3 != 0) goto L6;
        return -1;
    L6:
        int r4 = ContainerHelpersKt.binarySearch(this.hashes, r3, 0);
        if (r4 >= 0) goto L10;
    L11:
        return r4;
    L10:
        if (this.array[r4 << 1] == null) goto L11;
        int r5 = r4 + 1;
    L13:
        if (r5 >= r3) goto L20;
        if (this.hashes[r5] != 0) goto L20;
        if (this.array[r5 << 1] == null) goto L18;
        r5 = r5 + 1;
        goto L13
    L18:
        return r5;
    L20:
        int r6 = r4 - 1;
    L21:
        if (r6 < 0) goto L29;
        if (this.hashes[r6] != 0) goto L29;
        if (this.array[r6 << 1] == null) goto L26;
        r6 = r6 - 1;
        goto L21
    L26:
        return r6;
    L29:
        return ~r5;
    }

    @JvmName
    public final int __restricted$indexOfValue(V r6) {
        int r3 = this.size * 2;
        Object[] r4 = this.array;
        if (r6 != null) goto L11;
        int r7 = 1;
    L5:
        if (r7 >= r3) goto L18;
        if (r4[r7] == null) goto L9;
        r7 = r7 + 2;
        goto L5
    L9:
        return r7 >> 1;
    L18:
        return -1;
    L11:
        int r5 = 1;
    L12:
        if (r5 >= r3) goto L24;
        if (Intrinsics.c(r6, r4[r5]) == true) goto L16;
        r5 = r5 + 2;
        goto L12
    L16:
        return r5 >> 1;
    L24:
        return -1;
    }

    public void clear() {
        if (this.size <= 0) goto L6;
        this.hashes = ContainerHelpersKt.EMPTY_INTS;
        this.array = ContainerHelpersKt.EMPTY_OBJECTS;
        this.size = 0;
    L6:
        if (this.size > 0) goto L9;
        return;
    L9:
        throw new ConcurrentModificationException();
    }

    public boolean containsKey(K r3) {
        if (indexOfKey(r3) < 0) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean containsValue(V r3) {
        if (__restricted$indexOfValue(r3) < 0) goto L6;
        return true;
    L6:
        return false;
    }

    public void ensureCapacity(int r4) {
        int r3 = this.size;
        int[] r5 = this.hashes;
        if (r5.length >= r4) goto L6;
        int[] r6 = Arrays.copyOf(r5, r4);
        Intrinsics.g(r6, "copyOf(this, newSize)");
        this.hashes = r6;
        Object[] r7 = Arrays.copyOf(this.array, r4 * 2);
        Intrinsics.g(r7, "copyOf(this, newSize)");
        this.array = r7;
    L6:
        if (this.size != r3) goto L9;
        return;
    L9:
        throw new ConcurrentModificationException();
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L44;
        return true;
    L44:
        if ((r8 instanceof SimpleArrayMap) == false) goto L25;
        if (size() == ((SimpleArrayMap) r8).size()) goto L11;
        return false;
    L11:
        SimpleArrayMap r9 = (SimpleArrayMap) r8;     // Catch: Throwable -> L43
        int r3 = this.size;     // Catch: Throwable -> L43
        int r4 = 0;
    L12:
        if (r4 >= r3) goto L23;
        K r5 = keyAt(r4);     // Catch: Throwable -> L43
        V r6 = valueAt(r4);     // Catch: Throwable -> L43
        Object r7 = r9.get(r5);     // Catch: Throwable -> L43
        if (r6 != null) goto L20;
        if (r7 != null) goto L18;
        if (r9.containsKey(r5) == false) goto L18;
    L22:
        r4 = r4 + 1;     // Catch: Throwable -> L43
    L18:
        return false;
    L20:
        if (Intrinsics.c(r6, r7) == true) goto L22;
        return false;
    L23:
        return true;
    L25:
        if ((r8 instanceof Map) == false) goto L42;
        if (size() == ((Map) r8).size()) goto L29;
        return false;
    L29:
        int r10 = this.size;     // Catch: Throwable -> L43
        int r11 = 0;
    L30:
        if (r11 >= r10) goto L41;
        K r12 = keyAt(r11);     // Catch: Throwable -> L43
        V r13 = valueAt(r11);     // Catch: Throwable -> L43
        Object r14 = ((Map) r8).get(r12);     // Catch: Throwable -> L43
        if (r13 != null) goto L38;
        if (r14 != null) goto L36;
        if (((Map) r8).containsKey(r12) == false) goto L36;
    L40:
        r11 = r11 + 1;
    L36:
        return false;
    L38:
        if (Intrinsics.c(r13, r14) == true) goto L40;
        return false;
    L41:
        return true;
    L42:
        return false;
    }

    @Nullable
    public V get(K r3) {
        int r4 = indexOfKey(r3);
        if (r4 >= 0) goto L5;
        return null;
    L5:
        return (V) this.array[(r4 << 1) + 1];
    }

    /* JADX WARN: Multi-variable type inference failed */
    public V getOrDefault(@Nullable Object r3, V r4) {
        int r5 = indexOfKey(r3);
        if (r5 >= 0) goto L5;
        return r4;
    L5:
        return (V) this.array[(r5 << 1) + 1];
    }

    public int hashCode() {
        int[] r3 = this.hashes;
        Object[] r4 = this.array;
        int r5 = this.size;
        int r6 = 1;
        int r7 = 0;
        int r8 = 0;
    L3:
        if (r7 >= r5) goto L9;
        Object r9 = r4[r6];
        int r10 = r3[r7];
        if (r9 == null) goto L7;
        int r11 = r9.hashCode();
    L8:
        r8 = r8 + (r11 ^ r10);
        r7 = r7 + 1;
        r6 = r6 + 2;
        goto L3
    L7:
        r11 = 0;
        goto L8
    L9:
        return r8;
    }

    public int indexOfKey(K r3) {
        if (r3 != null) goto L6;
        return indexOfNull();
    L6:
        return indexOf(r3, r3.hashCode());
    }

    public boolean isEmpty() {
        if (this.size > 0) goto L6;
        return true;
    L6:
        return false;
    }

    public K keyAt(int r3) {
        if (r3 < 0) goto L8;
        if (r3 >= this.size) goto L8;
        return (K) this.array[r3 << 1];
    L8:
        throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + r3).toString());
    }

    @Nullable
    public V put(K r8, V r9) {
        int r3 = this.size;
        if (r8 == null) goto L5;
        int r4 = r8.hashCode();
    L6:
        if (r8 == null) goto L8;
        int r5 = indexOf(r8, r4);
    L9:
        if (r5 < 0) goto L12;
        int r10 = (r5 << 1) + 1;
        Object[] r6 = this.array;
        V r7 = (V) r6[r10];
        r6[r10] = r9;
        return r7;
    L12:
        int r11 = ~r5;
        int[] r12 = this.hashes;
        if (r3 < r12.length) goto L26;
        int r13 = 8;
        if (r3 < 8) goto L18;
        r13 = (r3 >> 1) + r3;
    L21:
        int[] r14 = Arrays.copyOf(r12, r13);
        Intrinsics.g(r14, "copyOf(this, newSize)");
        this.hashes = r14;
        Object[] r15 = Arrays.copyOf(this.array, r13 << 1);
        Intrinsics.g(r15, "copyOf(this, newSize)");
        this.array = r15;
        if (r3 == this.size) goto L26;
        throw new ConcurrentModificationException();
    L18:
        if (r3 >= 4) goto L21;
        r13 = 4;
    L26:
        if (r11 >= r3) goto L28;
        int[] r16 = this.hashes;
        int r17 = r11 + 1;
        ArraysKt.l(r16, r16, r17, r11, r3);
        Object[] r18 = this.array;
        ArraysKt.n(r18, r18, r17 << 1, r11 << 1, this.size << 1);
    L28:
        int r19 = this.size;
        if (r3 != r19) goto L35;
        int[] r20 = this.hashes;
        if (r11 >= r20.length) goto L35;
        r20[r11] = r4;
        Object[] r21 = this.array;
        int r22 = r11 << 1;
        r21[r22] = r8;
        r21[r22 + 1] = r9;
        this.size = r19 + 1;
        return null;
    L35:
        throw new ConcurrentModificationException();
    L8:
        r5 = indexOfNull();
        goto L9
    L5:
        r4 = 0;
        goto L6
    }

    public void putAll(@NotNull SimpleArrayMap<? extends K, ? extends V> r5) {
        Intrinsics.h(r5, "map");
        int r3 = r5.size;
        ensureCapacity(this.size + r3);
        int r4 = 0;
        if (this.size != 0) goto L7;
        if (r3 <= 0) goto L9;
        ArraysKt.l(r5.hashes, this.hashes, 0, 0, r3);
        ArraysKt.n(r5.array, this.array, 0, 0, r3 << 1);
        this.size = r3;
        return;
    L9:
        return;
    L7:
        if (r4 >= r3) goto L11;
        put(r5.keyAt(r4), r5.valueAt(r4));
        r4 = r4 + 1;
        goto L7
    }

    @Nullable
    public V putIfAbsent(K r3, V r4) {
        V r5 = get(r3);
        if (r5 == null) goto L5;
        return r5;
    L5:
        return put(r3, r4);
    }

    @Nullable
    public V remove(K r3) {
        int r4 = indexOfKey(r3);
        if (r4 >= 0) goto L5;
        return null;
    L5:
        return removeAt(r4);
    }

    public V removeAt(int r11) {
        if (r11 < 0) goto L33;
        int r3 = this.size;
        if (r11 >= r3) goto L33;
        Object[] r4 = this.array;
        int r5 = r11 << 1;
        V r6 = (V) r4[r5 + 1];
        if (r3 > 1) goto L9;
        clear();
        return r6;
    L9:
        int r7 = r3 - 1;
        int[] r8 = this.hashes;
        int r9 = 8;
        if (r8.length > 8) goto L12;
    L23:
        if (r11 >= r7) goto L25;
        int r10 = r11 + 1;
        ArraysKt.l(r8, r8, r11, r10, r3);
        Object[] r12 = this.array;
        ArraysKt.n(r12, r12, r5, r10 << 1, r3 << 1);
    L25:
        Object[] r13 = this.array;
        int r14 = r7 << 1;
        r13[r14] = null;
        r13[r14 + 1] = null;
    L27:
        if (r3 != this.size) goto L31;
        this.size = r7;
        return r6;
    L31:
        throw new ConcurrentModificationException();
    L12:
        if (r3 >= (r8.length / 3)) goto L23;
        if (r3 <= 8) goto L15;
        r9 = r3 + (r3 >> 1);
    L15:
        int[] r15 = Arrays.copyOf(r8, r9);
        Intrinsics.g(r15, "copyOf(this, newSize)");
        this.hashes = r15;
        Object[] r16 = Arrays.copyOf(this.array, r9 << 1);
        Intrinsics.g(r16, "copyOf(this, newSize)");
        this.array = r16;
        if (r3 != this.size) goto L22;
        if (r11 <= 0) goto L19;
        ArraysKt.l(r8, this.hashes, 0, 0, r11);
        ArraysKt.n(r4, this.array, 0, 0, r5);
    L19:
        if (r11 >= r7) goto L27;
        int r17 = r11 + 1;
        ArraysKt.l(r8, this.hashes, r11, r17, r3);
        ArraysKt.n(r4, this.array, r5, r17 << 1, r3 << 1);
        goto L27
    L22:
        throw new ConcurrentModificationException();
    L33:
        throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + r11).toString());
    }

    @Nullable
    public V replace(K r3, V r4) {
        int r5 = indexOfKey(r3);
        if (r5 >= 0) goto L5;
        return null;
    L5:
        return setValueAt(r5, r4);
    }

    public V setValueAt(int r3, V r4) {
        if (r3 < 0) goto L8;
        if (r3 >= this.size) goto L8;
        int r5 = (r3 << 1) + 1;
        Object[] r6 = this.array;
        V r7 = (V) r6[r5];
        r6[r5] = r4;
        return r7;
    L8:
        throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + r3).toString());
    }

    public int size() {
        return this.size;
    }

    @NotNull
    public String toString() {
        if (isEmpty() == false) goto L6;
        return "{}";
    L6:
        StringBuilder r3 = new StringBuilder(this.size * 28);
        r3.append('{');
        int r4 = this.size;
        int r5 = 0;
    L7:
        if (r5 >= r4) goto L19;
        if (r5 <= 0) goto L10;
        r3.append(", ");
    L10:
        K r6 = keyAt(r5);
        if (r6 == r3) goto L13;
        r3.append(r6);
    L14:
        r3.append('=');
        V r7 = valueAt(r5);
        if (r7 == r3) goto L17;
        r3.append(r7);
    L18:
        r5 = r5 + 1;
        goto L7
    L17:
        r3.append("(this Map)");
        goto L18
    L13:
        r3.append("(this Map)");
        goto L14
    L19:
        r3.append('}');
        String r8 = r3.toString();
        Intrinsics.g(r8, "StringBuilder(capacity).…builderAction).toString()");
        return r8;
    }

    public V valueAt(int r3) {
        if (r3 < 0) goto L8;
        if (r3 >= this.size) goto L8;
        return (V) this.array[(r3 << 1) + 1];
    L8:
        throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + r3).toString());
    }

    @JvmOverloads
    public SimpleArrayMap(int r3) {
        if (r3 != 0) goto L5;
        int[] r4 = ContainerHelpersKt.EMPTY_INTS;
    L6:
        this.hashes = r4;
        if (r3 != 0) goto L9;
        Object[] r5 = ContainerHelpersKt.EMPTY_OBJECTS;
    L10:
        this.array = r5;
        return;
    L9:
        r5 = new Object[r3 << 1];
        goto L10
    L5:
        r4 = new int[r3];
        goto L6
    }

    public boolean remove(K r3, V r4) {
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

    public boolean replace(K r3, V r4, V r5) {
        int r6 = indexOfKey(r3);
        if (r6 >= 0) goto L5;
        return false;
    L5:
        if (Intrinsics.c(r4, valueAt(r6)) == false) goto L10;
        setValueAt(r6, r5);
        return true;
    L10:
        return false;
    }

    public /* synthetic */ SimpleArrayMap(int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 1) == 0) goto L5;
        r3 = 0;
    L5:
        this(r3);
    }

    public SimpleArrayMap(@Nullable SimpleArrayMap<? extends K, ? extends V> r4) {
        int r3 = 0;
        this(r3, 1, null);
        if (r4 == null) goto L6;
        putAll(r4);
        return;
    }
}
