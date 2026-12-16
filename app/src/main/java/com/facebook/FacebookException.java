package com.facebook;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.internal.FeatureManager;
import com.facebook.internal.instrument.errorreport.ErrorReportHandler;
import java.security.SecureRandom;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0005\b\u0016\u0018\u0000 \u00112\u00060\u0001j\u0002`\u0002:\u0001\u0011B\u0007\b\u0016¢\u0006\u0002\u0010\u0003B\u0011\b\u0016\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006B)\b\u0016\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0016\u0010\b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\n0\t\"\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bB\u001b\b\u0016\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u000eB\u0011\b\u0016\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u000fJ\b\u0010\u0010\u001a\u00020\u0005H\u0016¨\u0006\u0012"}, d2 = {"Lcom/facebook/FacebookException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "()V", PglCryptUtils.KEY_MESSAGE, "", "(Ljava/lang/String;)V", IjkMediaMeta.IJKM_KEY_FORMAT, "args", "", "", "(Ljava/lang/String;[Ljava/lang/Object;)V", "throwable", "", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "(Ljava/lang/Throwable;)V", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class FacebookException extends RuntimeException {

    @NotNull
    public static final Companion Companion = null;

    @NotNull
    private static final SecureRandom rand = null;
    public static final long serialVersionUID = 1;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/facebook/FacebookException$Companion;", "", "()V", "rand", "Ljava/security/SecureRandom;", "serialVersionUID", "", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    static {
        Companion = new Companion(null);
        rand = new SecureRandom();
    }

    public FacebookException() {
    }

    private static final void _init_$lambda$0(String r3, boolean r4) {
        if (r4 == false) goto L8;
        ErrorReportHandler.save(r3);     // Catch: Exception -> L5
        return;
    L9:
        return;
    }

    public static /* synthetic */ void a(String r3, boolean r4) {
        _init_$lambda$0(r3, r4);
    }

    @Override // java.lang.Throwable
    @NotNull
    public String toString() {
        String r3 = getMessage();
        if (r3 != null) goto L6;
        return "";
    L6:
        return r3;
    }

    public FacebookException(@Nullable final String r3) {
        super(r3);
        if (r3 != null) goto L5;
        return;
    L5:
        if (FacebookSdk.isInitialized() == true) goto L7;
        return;
    L7:
        if (rand.nextInt(100) <= 50) goto L12;
        FeatureManager.checkFeature(FeatureManager.Feature.ErrorReport, new i(r3));
        return;
    }

    public FacebookException(@Nullable String r3, @NotNull Object... r4) {
        Intrinsics.h(r4, "args");
        if (r3 == null) goto L5;
        Object[] r5 = Arrays.copyOf(r4, r4.length);
        String r6 = String.format(r3, Arrays.copyOf(r5, r5.length));
        Intrinsics.g(r6, "format(this, *args)");
    L6:
        this(r6);
        return;
    L5:
        r6 = null;
        goto L6
    }

    public FacebookException(@Nullable String r3, @Nullable Throwable r4) {
        super(r3, r4);
    }

    public FacebookException(@Nullable Throwable r3) {
        super(r3);
    }
}
