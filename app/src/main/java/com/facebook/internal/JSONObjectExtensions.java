package com.facebook.internal;

import androidx.annotation.RestrictTo;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0016\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0001H\u0007¨\u0006\u0004"}, d2 = {"optStringOrNull", "", "Lorg/json/JSONObject;", "name", "facebook-core_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@JvmName
public final class JSONObjectExtensions {
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @Nullable
    public static final String optStringOrNull(@NotNull JSONObject r3, @NotNull String r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "name");
        Object r5 = r3.opt(r4);
        if (r5 != null) goto L5;
        return null;
    L5:
        return r5.toString();
    }
}
