package com.rocks.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/rocks/model/TabModel;", "Ljava/io/Serializable;", "<init>", "()V", "", "key", "Ljava/lang/String;", "value", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TabModel implements Serializable {

    @SerializedName("key")
    @JvmField
    @Nullable
    public String key;

    @SerializedName("value")
    @JvmField
    @Nullable
    public String value;

    public TabModel() {
    }
}
