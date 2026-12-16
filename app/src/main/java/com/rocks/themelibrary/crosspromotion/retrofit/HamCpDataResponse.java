package com.rocks.themelibrary.crosspromotion.retrofit;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR$\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0004\"\u0004\b\u0010\u0010\u0011R$\u0010\u0012\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0019\u001a\u00020\u00188\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/rocks/themelibrary/crosspromotion/retrofit/HamCpDataResponse;", "Ljava/io/Serializable;", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "response", "Ljava/lang/String;", "getResponse", "setResponse", "(Ljava/lang/String;)V", "status", "Ljava/lang/Integer;", "getStatus", "()Ljava/lang/Integer;", "setStatus", "(Ljava/lang/Integer;)V", "Lcom/rocks/themelibrary/crosspromotion/retrofit/AppDataResponse$AppInfoData;", "appData", "Lcom/rocks/themelibrary/crosspromotion/retrofit/AppDataResponse$AppInfoData;", "d", "()Lcom/rocks/themelibrary/crosspromotion/retrofit/AppDataResponse$AppInfoData;", "setAppData", "(Lcom/rocks/themelibrary/crosspromotion/retrofit/AppDataResponse$AppInfoData;)V", "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HamCpDataResponse implements Serializable {

    @SerializedName("data")
    @Expose
    @NotNull
    private AppDataResponse.AppInfoData appData;

    @SerializedName(PglCryptUtils.KEY_MESSAGE)
    @Expose
    @Nullable
    private String response;

    @SerializedName("status")
    @Expose
    @Nullable
    private Integer status;

    public final AppDataResponse.AppInfoData d() {
        return this.appData;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof HamCpDataResponse) == true) goto L8;
        return false;
    L8:
        HamCpDataResponse r6 = (HamCpDataResponse) r5;
        if (Intrinsics.c(this.response, r6.response) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.status, r6.status) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.appData, r6.appData) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public int hashCode() {
        String r3 = this.response;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = r5 * 31;
        Integer r7 = this.status;
        if (r7 == null) goto L11;
        r4 = r7.hashCode();
    L11:
        return ((r6 + r4) * 31) + this.appData.hashCode();
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    public String toString() {
        return "HamCpDataResponse(response=" + this.response + ", status=" + this.status + ", appData=" + this.appData + ")";
    }
}
