package androidx.collection;

import androidx.exifinterface.media.ExifInterface;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0011\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0013\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00028\u0000¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00028\u0000¢\u0006\u0002\u0010\u0014J\u0006\u0010\u0016\u001a\u00020\u0012J\b\u0010\u0017\u001a\u00020\u0012H\u0002J\u0016\u0010\u0018\u001a\u00028\u00002\u0006\u0010\u0019\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0002\u0010\u001aJ\u0006\u0010\u001b\u001a\u00020\u001cJ\u000b\u0010\u001d\u001a\u00028\u0000¢\u0006\u0002\u0010\fJ\u000b\u0010\u001e\u001a\u00028\u0000¢\u0006\u0002\u0010\fJ\u000e\u0010\u001f\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u0004J\u000e\u0010!\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u0004J\u0006\u0010\"\u001a\u00020\u0004R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\tR\u0011\u0010\n\u001a\u00028\u00008F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u000e\u001a\u00028\u00008F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\fR\u000e\u0010\u0010\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Landroidx/collection/CircularArray;", ExifInterface.LONGITUDE_EAST, "", "minCapacity", "", "(I)V", "capacityBitmask", "elements", "", "[Ljava/lang/Object;", "first", "getFirst", "()Ljava/lang/Object;", "head", "last", "getLast", "tail", "addFirst", "", "element", "(Ljava/lang/Object;)V", "addLast", "clear", "doubleCapacity", "get", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "(I)Ljava/lang/Object;", "isEmpty", "", "popFirst", "popLast", "removeFromEnd", "count", "removeFromStart", "size", "collection"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension
public final class CircularArray<E> {
    private int capacityBitmask;

    @NotNull
    private E[] elements;
    private int head;
    private int tail;

    @JvmOverloads
    public CircularArray() {
        int r3 = 0;
        this(r3, 1, null);
    }

    private final void doubleCapacity() {
        E[] r3 = this.elements;
        int r4 = r3.length;
        int r5 = this.head;
        int r6 = r4 - r5;
        int r7 = r4 << 1;
        if (r7 < 0) goto L7;
        E[] r8 = (E[]) new Object[r7];
        ArraysKt.n(r3, r8, 0, r5, r4);
        ArraysKt.n(this.elements, r8, r6, 0, this.head);
        this.elements = r8;
        this.head = 0;
        this.tail = r4;
        this.capacityBitmask = r7 - 1;
        return;
    L7:
        throw new RuntimeException("Max array capacity exceeded");
    }

    public final void addFirst(E r3) {
        int r4 = (this.head - 1) & this.capacityBitmask;
        this.head = r4;
        this.elements[r4] = r3;
        if (r4 != this.tail) goto L6;
        doubleCapacity();
        return;
    }

    public final void addLast(E r3) {
        E[] r4 = this.elements;
        int r5 = this.tail;
        r4[r5] = r3;
        int r6 = this.capacityBitmask;
        int r7 = r6 & (r5 + 1);
        this.tail = r7;
        if (r7 != this.head) goto L6;
        doubleCapacity();
        return;
    }

    public final void clear() {
        removeFromStart(size());
    }

    public final E get(int r3) {
        if (r3 >= 0) goto L4;
    L7:
        CollectionPlatformUtils r4 = CollectionPlatformUtils.INSTANCE;
        throw new ArrayIndexOutOfBoundsException();
    L4:
        if (r3 >= size()) goto L7;
        E[] r5 = this.elements;
        int r6 = this.head + r3;
        E r7 = r5[this.capacityBitmask & r6];
        Intrinsics.e(r7);
        return r7;
    }

    public final E getFirst() {
        int r3 = this.head;
        if (r3 == this.tail) goto L6;
        E r4 = this.elements[r3];
        Intrinsics.e(r4);
        return r4;
    L6:
        CollectionPlatformUtils r5 = CollectionPlatformUtils.INSTANCE;
        throw new ArrayIndexOutOfBoundsException();
    }

    public final E getLast() {
        int r3 = this.head;
        int r4 = this.tail;
        if (r3 == r4) goto L6;
        E r5 = this.elements[(r4 - 1) & this.capacityBitmask];
        Intrinsics.e(r5);
        return r5;
    L6:
        CollectionPlatformUtils r6 = CollectionPlatformUtils.INSTANCE;
        throw new ArrayIndexOutOfBoundsException();
    }

    public final boolean isEmpty() {
        if (this.head != this.tail) goto L6;
        return true;
    L6:
        return false;
    }

    public final E popFirst() {
        int r3 = this.head;
        if (r3 == this.tail) goto L6;
        E[] r4 = this.elements;
        E r5 = r4[r3];
        r4[r3] = null;
        this.head = (r3 + 1) & this.capacityBitmask;
        return r5;
    L6:
        CollectionPlatformUtils r6 = CollectionPlatformUtils.INSTANCE;
        throw new ArrayIndexOutOfBoundsException();
    }

    public final E popLast() {
        int r3 = this.head;
        int r4 = this.tail;
        if (r3 == r4) goto L6;
        int r5 = this.capacityBitmask & (r4 - 1);
        E[] r6 = this.elements;
        E r7 = r6[r5];
        r6[r5] = null;
        this.tail = r5;
        return r7;
    L6:
        CollectionPlatformUtils r8 = CollectionPlatformUtils.INSTANCE;
        throw new ArrayIndexOutOfBoundsException();
    }

    public final void removeFromEnd(int r6) {
        if (r6 > 0) goto L5;
        return;
    L5:
        if (r6 > size()) goto L21;
        int r3 = this.tail;
        if (r6 >= r3) goto L9;
        int r4 = r3 - r6;
    L10:
        int r5 = r4;
    L12:
        if (r5 >= r3) goto L14;
        this.elements[r5] = null;
        r5 = r5 + 1;
        goto L12
    L14:
        int r7 = this.tail;
        int r8 = r7 - r4;
        int r9 = r6 - r8;
        this.tail = r7 - r8;
        if (r9 <= 0) goto L25;
        int r10 = this.elements.length;
        this.tail = r10;
        int r11 = r10 - r9;
        int r12 = r11;
    L17:
        if (r12 >= r10) goto L19;
        this.elements[r12] = null;
        r12 = r12 + 1;
        goto L17
    L19:
        this.tail = r11;
        return;
    L25:
        return;
    L9:
        r4 = 0;
        goto L10
    L21:
        CollectionPlatformUtils r13 = CollectionPlatformUtils.INSTANCE;
        throw new ArrayIndexOutOfBoundsException();
    }

    public final void removeFromStart(int r5) {
        if (r5 > 0) goto L5;
        return;
    L5:
        if (r5 > size()) goto L19;
        int r3 = this.elements.length;
        int r4 = this.head;
        if (r5 >= (r3 - r4)) goto L10;
        r3 = r4 + r5;
    L10:
        if (r4 >= r3) goto L12;
        this.elements[r4] = null;
        r4 = r4 + 1;
        goto L10
    L12:
        int r6 = this.head;
        int r7 = r3 - r6;
        int r8 = r5 - r7;
        int r9 = r6 + r7;
        this.head = this.capacityBitmask & r9;
        if (r8 <= 0) goto L24;
        int r10 = 0;
    L15:
        if (r10 >= r8) goto L17;
        this.elements[r10] = null;
        r10 = r10 + 1;
        goto L15
    L17:
        this.head = r8;
        return;
    L24:
        return;
    L19:
        CollectionPlatformUtils r11 = CollectionPlatformUtils.INSTANCE;
        throw new ArrayIndexOutOfBoundsException();
    }

    public final int size() {
        return (this.tail - this.head) & this.capacityBitmask;
    }

    @JvmOverloads
    public CircularArray(int r3) {
        if (r3 < 1) goto L14;
        if (r3 > 1073741824) goto L12;
        if (Integer.bitCount(r3) == 1) goto L9;
        r3 = Integer.highestOneBit(r3 - 1) << 1;
    L9:
        this.capacityBitmask = r3 - 1;
        this.elements = (E[]) new Object[r3];
        return;
    L12:
        throw new IllegalArgumentException("capacity must be <= 2^30");
    L14:
        throw new IllegalArgumentException("capacity must be >= 1");
    }

    public /* synthetic */ CircularArray(int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 1) == 0) goto L5;
        r3 = 8;
    L5:
        this(r3);
    }
}
