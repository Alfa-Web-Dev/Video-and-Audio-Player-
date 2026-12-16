package kotlinx.serialization.internal;

import java.util.Arrays;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorKt;
import kotlinx.serialization.descriptors.SerialKind;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u001a!\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00000\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lkotlinx/serialization/descriptors/SerialDescriptor;", "", "typeParams", "", "a", "(Lkotlinx/serialization/descriptors/SerialDescriptor;[Lkotlinx/serialization/descriptors/SerialDescriptor;)I", "kotlinx-serialization-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension
public final class PluginGeneratedSerialDescriptorKt {
    public static final int a(SerialDescriptor r5, SerialDescriptor[] r6) {
        Intrinsics.h(r5, "<this>");
        Intrinsics.h(r6, "typeParams");
        int r3 = (r5.h().hashCode() * 31) + Arrays.hashCode(r6);
        Iterable r7 = SerialDescriptorKt.a(r5);
        Iterator r8 = r7.iterator();
        int r4 = 1;
        int r9 = 1;
    L3:
        int r10 = 0;
        if (r8.hasNext() == false) goto L9;
        int r11 = r9 * 31;
        String r12 = ((SerialDescriptor) r8.next()).h();
        if (r12 == null) goto L8;
        r10 = r12.hashCode();
    L8:
        r9 = r11 + r10;
        goto L3
    L9:
        Iterator r13 = r7.iterator();
    L11:
        if (r13.hasNext() == false) goto L18;
        int r14 = r4 * 31;
        SerialKind r15 = ((SerialDescriptor) r13.next()).getKind();
        if (r15 == null) goto L15;
        int r16 = r15.hashCode();
    L16:
        r4 = r14 + r16;
        goto L11
    L15:
        r16 = 0;
        goto L16
    L18:
        return (((r3 * 31) + r9) * 31) + r4;
    }
}
