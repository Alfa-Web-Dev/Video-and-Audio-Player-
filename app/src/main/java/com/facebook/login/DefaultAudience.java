package com.facebook.login;

import com.facebook.internal.NativeProtocol;
import com.rareprob.adsengine.ListAdTypeShortCode;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/facebook/login/DefaultAudience;", "", "nativeProtocolAudience", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getNativeProtocolAudience", "()Ljava/lang/String;", ListAdTypeShortCode.NONE, "ONLY_ME", "FRIENDS", "EVERYONE", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final enum DefaultAudience extends Enum<DefaultAudience> {
    private static final /* synthetic */ DefaultAudience[] $VALUES = null;
    public static final DefaultAudience EVERYONE = null;
    public static final DefaultAudience FRIENDS = null;
    public static final DefaultAudience NONE = null;
    public static final DefaultAudience ONLY_ME = null;

    @Nullable
    private final String nativeProtocolAudience;

    private static final /* synthetic */ DefaultAudience[] $values() {
        return new DefaultAudience[]{NONE, ONLY_ME, FRIENDS, EVERYONE};
    }

    static {
        NONE = new DefaultAudience(ListAdTypeShortCode.NONE, 0, null);
        ONLY_ME = new DefaultAudience("ONLY_ME", 1, NativeProtocol.AUDIENCE_ME);
        FRIENDS = new DefaultAudience("FRIENDS", 2, NativeProtocol.AUDIENCE_FRIENDS);
        EVERYONE = new DefaultAudience("EVERYONE", 3, NativeProtocol.AUDIENCE_EVERYONE);
        $VALUES = $values();
    }

    private DefaultAudience(String r3, int r4, String r5) {
        super(r3, r4);
        this.nativeProtocolAudience = r5;
    }

    public static DefaultAudience valueOf(String r3) {
        return (DefaultAudience) Enum.valueOf(DefaultAudience.class, r3);
    }

    public static DefaultAudience[] values() {
        return (DefaultAudience[]) $VALUES.clone();
    }

    @Nullable
    public final String getNativeProtocolAudience() {
        return this.nativeProtocolAudience;
    }
}
