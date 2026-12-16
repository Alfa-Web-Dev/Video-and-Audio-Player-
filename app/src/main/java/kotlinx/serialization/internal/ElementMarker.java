package kotlinx.serialization.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: loaded from: classes7.dex */
@CoreFriendModuleApi
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0016\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0006\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\u001dB)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0005¢\u0006\u0004\b\u0014\u0010\u0011J\r\u0010\u0015\u001a\u00020\u0005¢\u0006\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0016R&\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001b¨\u0006\u001e"}, d2 = {"Lkotlinx/serialization/internal/ElementMarker;", "", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlin/Function2;", "", "", "readIfAbsent", "<init>", "(Lkotlinx/serialization/descriptors/SerialDescriptor;Lkotlin/jvm/functions/Function2;)V", "elementsCount", "", "e", "(I)[J", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)V", "c", "()I", "a", "d", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "Lkotlin/jvm/functions/Function2;", "", "J", "lowerMarks", "[J", "highMarksArray", "Companion", "kotlinx-serialization-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ElementMarker {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Companion f93006e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final long[] f93007f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SerialDescriptor f93008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function2 f93009b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f93010c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long[] f93011d;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0016\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lkotlinx/serialization/internal/ElementMarker$Companion;", "", "<init>", "()V", "EMPTY_HIGH_MARKS", "", "kotlinx-serialization-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    static {
        f93006e = new Companion(null);
        f93007f = new long[0];
    }

    public ElementMarker(SerialDescriptor r3, Function2 r4) {
        Intrinsics.h(r3, "descriptor");
        Intrinsics.h(r4, "readIfAbsent");
        this.f93008a = r3;
        this.f93009b = r4;
        int r5 = r3.e();
        long r6 = 0;
        if (r5 > 64) goto L9;
        if (r5 == 64) goto L7;
        r6 = (-1) << r5;
    L7:
        this.f93010c = r6;
        this.f93011d = f93007f;
        return;
    L9:
        this.f93010c = 0;
        this.f93011d = e(r5);
    }

    private final void b(int r7) {
        int r3 = (r7 >>> 6) - 1;
        long[] r4 = this.f93011d;
        r4[r3] = r4[r3] | (1 << (r7 & 63));
    }

    private final int c() {
        int r3 = this.f93011d.length;
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L12;
        int r5 = r4 + 1;
        int r6 = r5 * 64;
        long r7 = this.f93011d[r4];
    L6:
        if (r7 == (-1)) goto L11;
        int r8 = Long.numberOfTrailingZeros(~r7);
        r7 = r7 | (1 << r8);
        int r9 = r8 + r6;
        if (((Boolean) this.f93009b.invoke(this.f93008a, Integer.valueOf(r9))).booleanValue() == false) goto L6;
        this.f93011d[r4] = r7;
        return r9;
    L11:
        this.f93011d[r4] = r7;
        r4 = r5;
        goto L3
    L12:
        return -1;
    }

    private final long[] e(int r5) {
        long[] r3 = new long[(r5 - 1) >>> 6];
        if ((r5 & 63) == 0) goto L5;
        r3[ArraysKt.j0(r3)] = (-1) << r5;
    L5:
        return r3;
    }

    public final void a(int r5) {
        if (r5 >= 64) goto L6;
        this.f93010c |= 1 << r5;
        return;
    L6:
        b(r5);
    }

    public final int d() {
        int r3 = this.f93008a.e();
    L3:
        long r4 = this.f93010c;
        if (r4 == (-1)) goto L9;
        int r5 = Long.numberOfTrailingZeros(~r4);
        this.f93010c |= 1 << r5;
        if (((Boolean) this.f93009b.invoke(this.f93008a, Integer.valueOf(r5))).booleanValue() == false) goto L3;
        return r5;
    L9:
        if (r3 > 64) goto L11;
        return -1;
    L11:
        return c();
    }
}
