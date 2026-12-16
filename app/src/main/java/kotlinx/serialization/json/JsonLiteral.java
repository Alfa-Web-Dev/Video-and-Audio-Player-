package kotlinx.serialization.json;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.json.internal.StringOpsKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000f\b\u0000\u0018\u00002\u00020\u0001B%\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0017¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001e\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\f¨\u0006\u001f"}, d2 = {"Lkotlinx/serialization/json/JsonLiteral;", "Lkotlinx/serialization/json/JsonPrimitive;", "", "body", "", "isString", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "coerceToInlineType", "<init>", "(Ljava/lang/Object;ZLkotlinx/serialization/descriptors/SerialDescriptor;)V", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Z", "e", "()Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlinx/serialization/descriptors/SerialDescriptor;", "f", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "c", "Ljava/lang/String;", "d", HandleInvocationsFromAdViewer.KEY_PRIVACY_UPDATE_CONTENT, "kotlinx-serialization-json"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension
public final class JsonLiteral extends JsonPrimitive {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f93217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SerialDescriptor f93218b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f93219c;

    public /* synthetic */ JsonLiteral(Object r3, boolean r4, SerialDescriptor r5, int r6, DefaultConstructorMarker r7) {
        if ((r6 & 4) == 0) goto L5;
        r5 = null;
    L5:
        this(r3, r4, r5);
    }

    @Override // kotlinx.serialization.json.JsonPrimitive
    public String d() {
        return this.f93219c;
    }

    @Override // kotlinx.serialization.json.JsonPrimitive
    public boolean e() {
        return this.f93217a;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L17:
        return false;
    L8:
        if (JsonLiteral.class != r5.getClass()) goto L17;
        JsonLiteral r6 = (JsonLiteral) r5;
        if (e() == r6.e()) goto L14;
        return false;
    L14:
        if (Intrinsics.c(d(), r6.d()) == true) goto L16;
        return false;
    L16:
        return true;
    }

    public final SerialDescriptor f() {
        return this.f93218b;
    }

    public int hashCode() {
        return (Boolean.hashCode(e()) * 31) + d().hashCode();
    }

    @Override // kotlinx.serialization.json.JsonPrimitive
    public String toString() {
        if (e() == false) goto L7;
        StringBuilder r3 = new StringBuilder();
        StringOpsKt.c(r3, d());
        String r4 = r3.toString();
        Intrinsics.g(r4, "toString(...)");
        return r4;
    L7:
        return d();
    }

    public JsonLiteral(Object r3, boolean r4, SerialDescriptor r5) {
        Intrinsics.h(r3, "body");
        super(null);
        this.f93217a = r4;
        this.f93218b = r5;
        this.f93219c = r3.toString();
        if (r5 != null) goto L5;
        return;
    L5:
        if (r5.isInline() == false) goto L8;
        return;
    L8:
        throw new IllegalArgumentException("Failed requirement.");
    }
}
