package androidx.work;

import java.lang.reflect.Array;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\bH\u0002J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0002J\u001e\u0010\f\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\bH\u0002J\u0016\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010H\u0016¨\u0006\u0011"}, d2 = {"Landroidx/work/ArrayCreatingInputMerger;", "Landroidx/work/InputMerger;", "()V", "concatenateArrayAndNonArray", "", "array", "obj", "valueClass", "Ljava/lang/Class;", "concatenateArrays", "array1", "array2", "createArrayFor", "merge", "Landroidx/work/Data;", "inputs", "", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ArrayCreatingInputMerger extends InputMerger {
    public ArrayCreatingInputMerger() {
    }

    private final Object concatenateArrayAndNonArray(Object r3, Object r4, Class<?> r5) {
        int r6 = Array.getLength(r3);
        Object r7 = Array.newInstance(r5, r6 + 1);
        System.arraycopy(r3, 0, r7, 0, r6);
        Array.set(r7, r6, r4);
        Intrinsics.g(r7, "newArray");
        return r7;
    }

    private final Object concatenateArrays(Object r5, Object r6) {
        int r3 = Array.getLength(r5);
        int r4 = Array.getLength(r6);
        Class<?> r7 = r5.getClass().getComponentType();
        Intrinsics.e(r7);
        Object r8 = Array.newInstance(r7, r3 + r4);
        System.arraycopy(r5, 0, r8, 0, r3);
        System.arraycopy(r6, 0, r8, r3, r4);
        Intrinsics.g(r8, "newArray");
        return r8;
    }

    private final Object createArrayFor(Object r3, Class<?> r4) {
        Object r5 = Array.newInstance(r4, 1);
        Array.set(r5, 0, r3);
        Intrinsics.g(r5, "newArray");
        return r5;
    }

    @Override // androidx.work.InputMerger
    @NotNull
    public Data merge(@NotNull List<Data> r10) {
        Intrinsics.h(r10, "inputs");
        Data.Builder r3 = new Data.Builder();
        HashMap r4 = new HashMap();
        Iterator<Data> r11 = r10.iterator();
    L4:
        if (r11.hasNext() == false) goto L27;
        Map<String, Object> r5 = r11.next().getKeyValueMap();
        Intrinsics.g(r5, "input.keyValueMap");
        Iterator<Map.Entry<String, Object>> r6 = r5.entrySet().iterator();
    L7:
        if (r6.hasNext() == false) goto L4;
        Map.Entry<String, Object> r7 = r6.next();
        String r8 = r7.getKey();
        Object r9 = r7.getValue();
        if (r9 == null) goto L11;
        Class<?> r12 = r9.getClass();
    L12:
        Object r13 = r4.get(r8);
        Intrinsics.g(r8, "key");
        if (r13 == null) goto L15;
        Class<?> r14 = r13.getClass();
        if (Intrinsics.c(r14, r12) == false) goto L22;
        Intrinsics.g(r9, "value");
        r9 = concatenateArrays(r13, r9);
    L24:
        Intrinsics.g(r9, "if (existingValue == nul…      }\n                }");
        r4.put(r8, r9);
        goto L7
    L22:
        if (Intrinsics.c(r14.getComponentType(), r12) == false) goto L26;
        r9 = concatenateArrayAndNonArray(r13, r9, r12);
        goto L24
    L26:
        throw new IllegalArgumentException();
    L15:
        if (r12.isArray() == true) goto L24;
        r9 = createArrayFor(r9, r12);
        goto L24
    L11:
        r12 = String.class;
        goto L12
    L27:
        r3.putAll(r4);
        Data r15 = r3.build();
        Intrinsics.g(r15, "output.build()");
        return r15;
    }
}
