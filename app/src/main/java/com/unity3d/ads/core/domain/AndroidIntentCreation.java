package com.unity3d.ads.core.domain;

import android.content.Intent;
import android.net.Uri;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00072\u0016\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000bH\u0096\u0002¨\u0006\r"}, d2 = {"Lcom/unity3d/ads/core/domain/AndroidIntentCreation;", "Lcom/unity3d/ads/core/domain/IntentCreation;", "<init>", "()V", "invoke", "Landroid/content/Intent;", "url", "", "packageName", "action", "extras", "", "", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class AndroidIntentCreation implements IntentCreation {
    public AndroidIntentCreation() {
    }

    @Override // com.unity3d.ads.core.domain.IntentCreation
    @NotNull
    public Intent invoke(@NotNull String r4, @Nullable String r5, @Nullable String r6, @Nullable Map<String, ? extends Object> r7) {
        Intrinsics.h(r4, "url");
        Intent r3 = new Intent();
        if (r5 != null) goto L5;
    L10:
        if (r6 != null) goto L12;
    L17:
        Uri r8 = Uri.parse(r4);
        Intrinsics.g(r8, "parse(this)");
        r3.setData(r8);
        if (r7 == null) goto L37;
        Iterator<Map.Entry<String, ? extends Object>> r9 = r7.entrySet().iterator();
    L21:
        if (r9.hasNext() == false) goto L37;
        Map.Entry<String, ? extends Object> r10 = r9.next();
        String r11 = r10.getKey();
        Object r12 = r10.getValue();
        if ((r12 instanceof String) == true) goto L24;
        if ((r12 instanceof Integer) == true) goto L27;
        if ((r12 instanceof Boolean) == true) goto L30;
        if ((r12 instanceof Float) == true) goto L33;
        if ((r12 instanceof Double) == false) goto L21;
        r3.putExtra(r11, ((Number) r12).doubleValue());
        goto L21
    L33:
        r3.putExtra(r11, ((Number) r12).floatValue());
        goto L21
    L30:
        r3.putExtra(r11, ((Boolean) r12).booleanValue());
        goto L21
    L27:
        r3.putExtra(r11, ((Number) r12).intValue());
        goto L21
    L24:
        r3.putExtra(r11, (String) r12);
    L37:
        return r3;
    L12:
        if (r6.length() > 0) goto L15;
        r6 = null;
    L15:
        if (r6 == null) goto L17;
        r3.setAction(r6);
        goto L17
    L5:
        if (r5.length() > 0) goto L8;
        r5 = null;
    L8:
        if (r5 == null) goto L10;
        r3.setPackage(r5);
        goto L10
    }
}
