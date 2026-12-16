package kotlinx.serialization.json.internal;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.StructureKind;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0015\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0003J\r\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0003J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0015R\u001e\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0018R\u0016\u0010\u001c\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u001bR\u0016\u0010\u001e\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u001d¨\u0006 "}, d2 = {"Lkotlinx/serialization/json/internal/JsonPath;", "", "<init>", "()V", "", "e", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "sd", "c", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "g", "(I)V", "key", "f", "(Ljava/lang/Object;)V", "d", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "a", "()Ljava/lang/String;", InAppPurchaseConstants.METHOD_TO_STRING, "", "[Ljava/lang/Object;", "currentObjectPath", "", "[I", "indicies", "I", "currentDepth", "Tombstone", "kotlinx-serialization-json"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class JsonPath {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object[] f93303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f93304b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f93305c;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lkotlinx/serialization/json/internal/JsonPath$Tombstone;", "", "<init>", "()V", "kotlinx-serialization-json"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class Tombstone {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Tombstone f93306a = null;

        static {
            f93306a = new Tombstone();
        }

        private Tombstone() {
        }
    }

    public JsonPath() {
        this.f93303a = new Object[8];
        int[] r3 = new int[8];
        int r4 = 0;
    L4:
        if (r4 >= 8) goto L6;
        r3[r4] = -1;
        r4 = r4 + 1;
        goto L4
    L6:
        this.f93304b = r3;
        this.f93305c = -1;
    }

    private final void e() {
        int r3 = this.f93305c * 2;
        Object[] r4 = Arrays.copyOf(this.f93303a, r3);
        Intrinsics.g(r4, "copyOf(...)");
        this.f93303a = r4;
        int[] r5 = Arrays.copyOf(this.f93304b, r3);
        Intrinsics.g(r5, "copyOf(...)");
        this.f93304b = r5;
    }

    public final String a() {
        StringBuilder r3 = new StringBuilder();
        r3.append("$");
        int r4 = this.f93305c + 1;
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L18;
        Object r6 = this.f93303a[r5];
        if ((r6 instanceof SerialDescriptor) == false) goto L15;
        SerialDescriptor r7 = (SerialDescriptor) r6;
        if (Intrinsics.c(r7.getKind(), StructureKind.LIST.f92959a) == true) goto L9;
        int r8 = this.f93304b[r5];
        if (r8 < 0) goto L17;
        r3.append(".");
        r3.append(r7.f(r8));
    L17:
        r5 = r5 + 1;
        goto L3
    L9:
        if (this.f93304b[r5] == (-1)) goto L17;
        r3.append("[");
        r3.append(this.f93304b[r5]);
        r3.append("]");
        goto L17
    L15:
        if (r6 == Tombstone.f93306a) goto L17;
        r3.append("[");
        r3.append("'");
        r3.append(r6);
        r3.append("'");
        r3.append("]");
        goto L17
    L18:
        String r9 = r3.toString();
        Intrinsics.g(r9, "toString(...)");
        return r9;
    }

    public final void b() {
        int r3 = this.f93305c;
        int[] r4 = this.f93304b;
        if (r4[r3] != (-2)) goto L5;
        r4[r3] = -1;
        this.f93305c = r3 - 1;
    L5:
        int r5 = this.f93305c;
        if (r5 == (-1)) goto L9;
        this.f93305c = r5 - 1;
        return;
    }

    public final void c(SerialDescriptor r3) {
        Intrinsics.h(r3, "sd");
        int r4 = this.f93305c + 1;
        this.f93305c = r4;
        if (r4 != this.f93303a.length) goto L5;
        e();
    L5:
        this.f93303a[r4] = r3;
    }

    public final void d() {
        int[] r3 = this.f93304b;
        int r4 = this.f93305c;
        if (r3[r4] != (-2)) goto L6;
        this.f93303a[r4] = Tombstone.f93306a;
        return;
    }

    public final void f(Object r4) {
        int[] r3 = this.f93304b;
        int r5 = this.f93305c;
        if (r3[r5] == (-2)) goto L7;
        int r6 = r5 + 1;
        this.f93305c = r6;
        if (r6 != this.f93303a.length) goto L7;
        e();
    L7:
        Object[] r7 = this.f93303a;
        int r8 = this.f93305c;
        r7[r8] = r4;
        this.f93304b[r8] = -2;
    }

    public final void g(int r3) {
        this.f93304b[this.f93305c] = r3;
    }

    public String toString() {
        return a();
    }
}
