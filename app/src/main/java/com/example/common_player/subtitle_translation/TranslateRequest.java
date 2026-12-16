package com.example.common_player.subtitle_translation;

import androidx.annotation.Keep;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0004HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/example/common_player/subtitle_translation/TranslateRequest;", "", CampaignEx.JSON_KEY_AD_Q, "", "", TypedValues.AttributesType.S_TARGET, "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "getQ", "()Ljava/util/List;", "getTarget", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "common_player_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TranslateRequest {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    private final List<String> f29961q;

    @NotNull
    private final String target;

    public TranslateRequest(@NotNull List<String> r3, @NotNull String r4) {
        Intrinsics.h(r3, CampaignEx.JSON_KEY_AD_Q);
        Intrinsics.h(r4, TypedValues.AttributesType.S_TARGET);
        this.f29961q = r3;
        this.target = r4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TranslateRequest copy$default(TranslateRequest r3, List r4, String r5, int r6, Object r7) {
        if ((r6 & 1) == 0) goto L6;
        r4 = r3.f29961q;
    L6:
        if ((r6 & 2) == 0) goto L9;
        r5 = r3.target;
    L9:
        return r3.copy(r4, r5);
    }

    @NotNull
    public final List<String> component1() {
        return this.f29961q;
    }

    @NotNull
    public final String component2() {
        return this.target;
    }

    @NotNull
    public final TranslateRequest copy(@NotNull List<String> r3, @NotNull String r4) {
        Intrinsics.h(r3, CampaignEx.JSON_KEY_AD_Q);
        Intrinsics.h(r4, TypedValues.AttributesType.S_TARGET);
        return new TranslateRequest(r3, r4);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof TranslateRequest) == true) goto L8;
        return false;
    L8:
        TranslateRequest r6 = (TranslateRequest) r5;
        if (Intrinsics.c(this.f29961q, r6.f29961q) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.target, r6.target) == true) goto L14;
        return false;
    L14:
        return true;
    }

    @NotNull
    public final List<String> getQ() {
        return this.f29961q;
    }

    @NotNull
    public final String getTarget() {
        return this.target;
    }

    public int hashCode() {
        return (this.f29961q.hashCode() * 31) + this.target.hashCode();
    }

    @NotNull
    public String toString() {
        return "TranslateRequest(q=" + this.f29961q + ", target=" + this.target + ")";
    }
}
