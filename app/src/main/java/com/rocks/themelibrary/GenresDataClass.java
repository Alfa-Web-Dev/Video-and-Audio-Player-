package com.rocks.themelibrary;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\"\u0010\f\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004\"\u0004\b\u000f\u0010\u0010R \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/rocks/themelibrary/GenresDataClass;", "", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "genresName", "Ljava/lang/String;", "getGenresName", "setGenresName", "(Ljava/lang/String;)V", "", "Lcom/rocks/themelibrary/GenresDetailsDataClass;", "genresDetailDataClass", "Ljava/util/List;", "a", "()Ljava/util/List;", "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GenresDataClass {

    @SerializedName("genere_data")
    @Expose
    @NotNull
    private final List<GenresDetailsDataClass> genresDetailDataClass;

    @SerializedName("genere_name")
    @Expose
    @NotNull
    private String genresName;

    public final List a() {
        return this.genresDetailDataClass;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof GenresDataClass) == true) goto L8;
        return false;
    L8:
        GenresDataClass r6 = (GenresDataClass) r5;
        if (Intrinsics.c(this.genresName, r6.genresName) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.genresDetailDataClass, r6.genresDetailDataClass) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        return (this.genresName.hashCode() * 31) + this.genresDetailDataClass.hashCode();
    }

    public String toString() {
        return "GenresDataClass(genresName=" + this.genresName + ", genresDetailDataClass=" + this.genresDetailDataClass + ")";
    }
}
