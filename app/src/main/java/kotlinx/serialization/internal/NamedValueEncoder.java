package kotlinx.serialization.internal;

import androidx.exifinterface.media.ExifInterface;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.InternalSerializationApi;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\r\b'\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\b\u001a\u00020\u0002*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0006H\u0004¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000e\u0010\tJ\u001f\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lkotlinx/serialization/internal/NamedValueEncoder;", "Lkotlinx/serialization/internal/TaggedEncoder;", "", "<init>", "()V", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Ljava/lang/String;", "nestedName", "B", "(Ljava/lang/String;)Ljava/lang/String;", "descriptor", "z", "parentName", "childName", "y", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "kotlinx-serialization-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@InternalSerializationApi
public abstract class NamedValueEncoder extends TaggedEncoder<String> {
    public NamedValueEncoder() {
    }

    protected final String A(SerialDescriptor r3, int r4) {
        Intrinsics.h(r3, "<this>");
        return B(z(r3, r4));
    }

    protected final String B(String r3) {
        Intrinsics.h(r3, "nestedName");
        String r4 = (String) u();
        if (r4 != null) goto L6;
        r4 = "";
    L6:
        return y(r4, r3);
    }

    @Override // kotlinx.serialization.internal.TaggedEncoder
    public /* bridge */ /* synthetic */ Object v(SerialDescriptor r3, int r4) {
        return A(r3, r4);
    }

    protected String y(String r3, String r4) {
        Intrinsics.h(r3, "parentName");
        Intrinsics.h(r4, "childName");
        if (r3.length() != 0) goto L6;
        return r4;
    L6:
        return r3 + '.' + r4;
    }

    protected String z(SerialDescriptor r3, int r4) {
        Intrinsics.h(r3, "descriptor");
        return r3.f(r4);
    }
}
