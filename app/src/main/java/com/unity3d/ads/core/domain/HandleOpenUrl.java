package com.unity3d.ads.core.domain;

import com.unity3d.ads.core.data.model.AdObject;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001JX\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\u0018\b\u0002\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\u0003H¦B¢\u0006\u0002\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/unity3d/ads/core/domain/HandleOpenUrl;", "", "invoke", "", "adObject", "Lcom/unity3d/ads/core/data/model/AdObject;", "url", "", "packageName", "action", "extras", "", HandleInvocationsFromAdViewer.KEY_USE_ACTIVITY_FOR_RESULT, "(Lcom/unity3d/ads/core/data/model/AdObject;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface HandleOpenUrl {

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Object invoke$default(HandleOpenUrl r8, AdObject r9, String r10, String r11, String r12, Map r13, boolean r14, Continuation r15, int r16, Object r17) {
            if (r17 != null) goto L15;
            if ((r16 & 8) == 0) goto L6;
            r12 = "android.intent.action.VIEW";
        L6:
            String r4 = r12;
            if ((r16 & 16) == 0) goto L9;
            r13 = null;
        L9:
            Map r5 = r13;
            if ((r16 & 32) == 0) goto L13;
            r14 = false;
        L13:
            return r8.invoke(r9, r10, r11, r4, r5, r14, r15);
        L15:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: invoke");
        }
    }

    @Nullable
    Object invoke(@NotNull AdObject r3, @NotNull String r4, @Nullable String r5, @Nullable String r6, @Nullable Map<String, ? extends Object> r7, boolean r8, @NotNull Continuation<? super Boolean> r9);
}
