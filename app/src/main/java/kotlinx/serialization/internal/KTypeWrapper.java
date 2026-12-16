package kotlinx.serialization.internal;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KType;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u001a\u001a\u0004\u0018\u00010\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lkotlinx/serialization/internal/KTypeWrapper;", "Lkotlin/reflect/KType;", "origin", "<init>", "(Lkotlin/reflect/KType;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "a", "Lkotlin/reflect/KType;", "", "Lkotlin/reflect/KTypeProjection;", CampaignEx.JSON_KEY_AD_K, "()Ljava/util/List;", "arguments", "Lkotlin/reflect/KClassifier;", "j", "()Lkotlin/reflect/KClassifier;", "classifier", "p", "()Z", "isMarkedNullable", "kotlinx-serialization-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class KTypeWrapper implements KType {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final KType f93032a;

    public KTypeWrapper(KType r3) {
        Intrinsics.h(r3, "origin");
        this.f93032a = r3;
    }

    public boolean equals(Object r5) {
        if (r5 != null) goto L5;
        return false;
    L5:
        KType r3 = this.f93032a;
        KClassifier r4 = null;
        if ((r5 instanceof KTypeWrapper) == false) goto L8;
        KTypeWrapper r6 = (KTypeWrapper) r5;
    L9:
        if (r6 == null) goto L11;
        KType r7 = r6.f93032a;
    L13:
        if (Intrinsics.c(r3, r7) == true) goto L15;
        return false;
    L15:
        KClassifier r8 = j();
        if ((r8 instanceof KClass) == true) goto L18;
    L29:
        return false;
    L18:
        if ((r5 instanceof KType) == false) goto L20;
        KType r9 = (KType) r5;
    L21:
        if (r9 == null) goto L23;
        r4 = r9.j();
    L23:
        if (r4 == null) goto L29;
        if ((r4 instanceof KClass) == false) goto L29;
        return Intrinsics.c(JvmClassMappingKt.b((KClass) r8), JvmClassMappingKt.b((KClass) r4));
    L20:
        r9 = null;
        goto L21
    L11:
        r7 = null;
        goto L13
    L8:
        r6 = null;
        goto L9
    }

    public int hashCode() {
        return this.f93032a.hashCode();
    }

    @Override // kotlin.reflect.KType
    public KClassifier j() {
        return this.f93032a.j();
    }

    @Override // kotlin.reflect.KType
    public List k() {
        return this.f93032a.k();
    }

    @Override // kotlin.reflect.KType
    public boolean p() {
        return this.f93032a.p();
    }

    public String toString() {
        return "KTypeWrapper: " + this.f93032a;
    }
}
