package io.ktor.util.pipeline;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\u0007¨\u0006\n"}, d2 = {"Lio/ktor/util/pipeline/PipelinePhase;", "", "", "name", "<init>", "(Ljava/lang/String;)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "a", "Ljava/lang/String;", "ktor-utils"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class PipelinePhase {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f84091a;

    public PipelinePhase(String r3) {
        Intrinsics.h(r3, "name");
        this.f84091a = r3;
    }

    public final String a() {
        return this.f84091a;
    }

    public String toString() {
        return "Phase('" + this.f84091a + "')";
    }
}
