package com.example.game_lib;

import androidx.annotation.Keep;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ&\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/example/game_lib/AdsPerSessionData;", "", "firstSession", "", "otherSessions", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "getFirstSession", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getOtherSessions", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/example/game_lib/AdsPerSessionData;", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "", "Game_lib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AdsPerSessionData {

    @SerializedName("first_session")
    @Nullable
    private final Integer firstSession;

    @SerializedName("other_sessions")
    @Nullable
    private final Integer otherSessions;

    public AdsPerSessionData(@Nullable Integer r3, @Nullable Integer r4) {
        this.firstSession = r3;
        this.otherSessions = r4;
    }

    public static /* synthetic */ AdsPerSessionData copy$default(AdsPerSessionData r3, Integer r4, Integer r5, int r6, Object r7) {
        if ((r6 & 1) == 0) goto L6;
        r4 = r3.firstSession;
    L6:
        if ((r6 & 2) == 0) goto L9;
        r5 = r3.otherSessions;
    L9:
        return r3.copy(r4, r5);
    }

    @Nullable
    public final Integer component1() {
        return this.firstSession;
    }

    @Nullable
    public final Integer component2() {
        return this.otherSessions;
    }

    @NotNull
    public final AdsPerSessionData copy(@Nullable Integer r3, @Nullable Integer r4) {
        return new AdsPerSessionData(r3, r4);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof AdsPerSessionData) == true) goto L8;
        return false;
    L8:
        AdsPerSessionData r6 = (AdsPerSessionData) r5;
        if (Intrinsics.c(this.firstSession, r6.firstSession) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.otherSessions, r6.otherSessions) == true) goto L14;
        return false;
    L14:
        return true;
    }

    @Nullable
    public final Integer getFirstSession() {
        return this.firstSession;
    }

    @Nullable
    public final Integer getOtherSessions() {
        return this.otherSessions;
    }

    public int hashCode() {
        Integer r3 = this.firstSession;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = r5 * 31;
        Integer r7 = this.otherSessions;
        if (r7 == null) goto L11;
        r4 = r7.hashCode();
    L11:
        return r6 + r4;
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    @NotNull
    public String toString() {
        return "AdsPerSessionData(firstSession=" + this.firstSession + ", otherSessions=" + this.otherSessions + ")";
    }
}
