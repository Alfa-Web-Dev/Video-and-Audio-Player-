package kotlinx.serialization.json.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.internal.ElementMarker;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R$\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\b8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0019"}, d2 = {"Lkotlinx/serialization/json/internal/JsonElementMarker;", "", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "<init>", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "", "e", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Z", "", "c", "(I)V", "d", "()I", "Lkotlinx/serialization/internal/ElementMarker;", "a", "Lkotlinx/serialization/internal/ElementMarker;", "origin", "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "()Z", "isUnmarkedNull", "kotlinx-serialization-json"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class JsonElementMarker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ElementMarker f93289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f93290b;

    public JsonElementMarker(SerialDescriptor r3) {
        Intrinsics.h(r3, "descriptor");
        this.f93289a = new ElementMarker(r3, new JsonElementMarker$origin$1(this));
    }

    public static final /* synthetic */ boolean a(JsonElementMarker r3, SerialDescriptor r4, int r5) {
        return r3.e(r4, r5);
    }

    private final boolean e(SerialDescriptor r3, int r4) {
        if (r3.i(r4) == false) goto L5;
    L7:
        boolean r5 = false;
    L8:
        this.f93290b = r5;
        return r5;
    L5:
        if (r3.d(r4).b() == false) goto L7;
        r5 = true;
        goto L8
    }

    public final boolean b() {
        return this.f93290b;
    }

    public final void c(int r3) {
        this.f93289a.a(r3);
    }

    public final int d() {
        return this.f93289a.d();
    }
}
