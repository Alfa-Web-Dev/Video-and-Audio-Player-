package com.facebook.internal;

import android.content.Intent;
import com.facebook.CallbackManager;
import com.facebook.FacebookSdk;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \u00122\u00020\u0001:\u0003\u0011\u0012\u0013B\u0005¢\u0006\u0002\u0010\u0002J\"\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0006J\u000e\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u0005R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/facebook/internal/CallbackManagerImpl;", "Lcom/facebook/CallbackManager;", "()V", "callbacks", "", "", "Lcom/facebook/internal/CallbackManagerImpl$Callback;", "onActivityResult", "", "requestCode", "resultCode", "data", "Landroid/content/Intent;", "registerCallback", "", "callback", "unregisterCallback", "Callback", "Companion", "RequestCodeOffset", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class CallbackManagerImpl implements CallbackManager {

    @NotNull
    public static final Companion Companion = null;

    @NotNull
    private static final Map<Integer, Callback> staticCallbacks = null;

    @NotNull
    private final Map<Integer, Callback> callbacks;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&¨\u0006\b"}, d2 = {"Lcom/facebook/internal/CallbackManagerImpl$Callback;", "", "onActivityResult", "", "resultCode", "", "data", "Landroid/content/Intent;", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface Callback {
        boolean onActivityResult(int r3, @Nullable Intent r4);
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u0005H\u0003J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0006H\u0007J\"\u0010\f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0003R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/facebook/internal/CallbackManagerImpl$Companion;", "", "()V", "staticCallbacks", "", "", "Lcom/facebook/internal/CallbackManagerImpl$Callback;", "getStaticCallback", "requestCode", "registerStaticCallback", "", "callback", "runStaticCallback", "", "resultCode", "data", "Landroid/content/Intent;", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public static final /* synthetic */ Callback access$getStaticCallback(Companion r3, int r4) {
            return r3.getStaticCallback(r4);
        }

        public static final /* synthetic */ boolean access$runStaticCallback(Companion r3, int r4, int r5, Intent r6) {
            return r3.runStaticCallback(r4, r5, r6);
        }

        @JvmStatic
        private final synchronized Callback getStaticCallback(int r3) {
            monitor-enter(this);
            Callback r4 = (Callback) CallbackManagerImpl.access$getStaticCallbacks$cp().get(Integer.valueOf(r3));     // Catch: Throwable -> L6
            monitor-exit(this);
            return r4;
        L6:
            th = move-exception;
            throw th;
        }

        @JvmStatic
        private final boolean runStaticCallback(int r3, int r4, Intent r5) {
            Callback r6 = getStaticCallback(r3);
            if (r6 != null) goto L5;
            return false;
        L5:
            return r6.onActivityResult(r4, r5);
        }

        @JvmStatic
        public final synchronized void registerStaticCallback(int r3, @NotNull Callback r4) {
            monitor-enter(this);
            Intrinsics.h(r4, "callback");     // Catch: Throwable -> L10
            if (CallbackManagerImpl.access$getStaticCallbacks$cp().containsKey(Integer.valueOf(r3)) == false) goto L7;
            monitor-exit(this);
            return;
        L7:
            Integer r5 = Integer.valueOf(r3);     // Catch: Throwable -> L10
            CallbackManagerImpl.access$getStaticCallbacks$cp().put(r5, r4);     // Catch: Throwable -> L10
            monitor-exit(this);
            return;
        L10:
            th = move-exception;
            throw th;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0014\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0005\u001a\u00020\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0017"}, d2 = {"Lcom/facebook/internal/CallbackManagerImpl$RequestCodeOffset;", "", "offset", "", "(Ljava/lang/String;II)V", "toRequestCode", "Login", "Share", "Message", "Like", "GameRequest", "AppGroupCreate", "AppGroupJoin", "AppInvite", "DeviceShare", "GamingFriendFinder", "GamingGroupIntegration", "Referral", "GamingContextCreate", "GamingContextSwitch", "GamingContextChoose", "TournamentShareDialog", "TournamentJoinDialog", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final enum RequestCodeOffset extends Enum<RequestCodeOffset> {
        private static final /* synthetic */ RequestCodeOffset[] $VALUES = null;
        public static final RequestCodeOffset AppGroupCreate = null;
        public static final RequestCodeOffset AppGroupJoin = null;
        public static final RequestCodeOffset AppInvite = null;
        public static final RequestCodeOffset DeviceShare = null;
        public static final RequestCodeOffset GameRequest = null;
        public static final RequestCodeOffset GamingContextChoose = null;
        public static final RequestCodeOffset GamingContextCreate = null;
        public static final RequestCodeOffset GamingContextSwitch = null;
        public static final RequestCodeOffset GamingFriendFinder = null;
        public static final RequestCodeOffset GamingGroupIntegration = null;
        public static final RequestCodeOffset Like = null;
        public static final RequestCodeOffset Login = null;
        public static final RequestCodeOffset Message = null;
        public static final RequestCodeOffset Referral = null;
        public static final RequestCodeOffset Share = null;
        public static final RequestCodeOffset TournamentJoinDialog = null;
        public static final RequestCodeOffset TournamentShareDialog = null;
        private final int offset;

        private static final /* synthetic */ RequestCodeOffset[] $values() {
            return new RequestCodeOffset[]{Login, Share, Message, Like, GameRequest, AppGroupCreate, AppGroupJoin, AppInvite, DeviceShare, GamingFriendFinder, GamingGroupIntegration, Referral, GamingContextCreate, GamingContextSwitch, GamingContextChoose, TournamentShareDialog, TournamentJoinDialog};
        }

        static {
            Login = new RequestCodeOffset("Login", 0, 0);
            Share = new RequestCodeOffset("Share", 1, 1);
            Message = new RequestCodeOffset("Message", 2, 2);
            Like = new RequestCodeOffset("Like", 3, 3);
            GameRequest = new RequestCodeOffset("GameRequest", 4, 4);
            AppGroupCreate = new RequestCodeOffset("AppGroupCreate", 5, 5);
            AppGroupJoin = new RequestCodeOffset("AppGroupJoin", 6, 6);
            AppInvite = new RequestCodeOffset("AppInvite", 7, 7);
            DeviceShare = new RequestCodeOffset("DeviceShare", 8, 8);
            GamingFriendFinder = new RequestCodeOffset("GamingFriendFinder", 9, 9);
            GamingGroupIntegration = new RequestCodeOffset("GamingGroupIntegration", 10, 10);
            Referral = new RequestCodeOffset("Referral", 11, 11);
            GamingContextCreate = new RequestCodeOffset("GamingContextCreate", 12, 12);
            GamingContextSwitch = new RequestCodeOffset("GamingContextSwitch", 13, 13);
            GamingContextChoose = new RequestCodeOffset("GamingContextChoose", 14, 14);
            TournamentShareDialog = new RequestCodeOffset("TournamentShareDialog", 15, 15);
            TournamentJoinDialog = new RequestCodeOffset("TournamentJoinDialog", 16, 16);
            $VALUES = $values();
        }

        private RequestCodeOffset(String r3, int r4, int r5) {
            super(r3, r4);
            this.offset = r5;
        }

        public static RequestCodeOffset valueOf(String r3) {
            return (RequestCodeOffset) Enum.valueOf(RequestCodeOffset.class, r3);
        }

        public static RequestCodeOffset[] values() {
            return (RequestCodeOffset[]) $VALUES.clone();
        }

        public final int toRequestCode() {
            return FacebookSdk.getCallbackRequestCodeOffset() + this.offset;
        }
    }

    static {
        Companion = new Companion(null);
        staticCallbacks = new HashMap();
    }

    public CallbackManagerImpl() {
        this.callbacks = new HashMap();
    }

    public static final /* synthetic */ Map access$getStaticCallbacks$cp() {
        return staticCallbacks;
    }

    @JvmStatic
    private static final synchronized Callback getStaticCallback(int r3) {
        monitor-enter(CallbackManagerImpl.class);
        Callback r4 = Companion.access$getStaticCallback(Companion, r3);     // Catch: Throwable -> L7
        monitor-exit(CallbackManagerImpl.class);
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    @JvmStatic
    public static final synchronized void registerStaticCallback(int r3, @NotNull Callback r4) {
        monitor-enter(CallbackManagerImpl.class);
        Companion.registerStaticCallback(r3, r4);     // Catch: Throwable -> L7
        monitor-exit(CallbackManagerImpl.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @JvmStatic
    private static final boolean runStaticCallback(int r3, int r4, Intent r5) {
        return Companion.access$runStaticCallback(Companion, r3, r4, r5);
    }

    @Override // com.facebook.CallbackManager
    public boolean onActivityResult(int r3, int r4, @Nullable Intent r5) {
        Callback r6 = this.callbacks.get(Integer.valueOf(r3));
        if (r6 == null) goto L7;
        return r6.onActivityResult(r4, r5);
    L7:
        return Companion.access$runStaticCallback(Companion, r3, r4, r5);
    }

    public final void registerCallback(int r3, @NotNull Callback r4) {
        Intrinsics.h(r4, "callback");
        Integer r5 = Integer.valueOf(r3);
        this.callbacks.put(r5, r4);
    }

    public final void unregisterCallback(int r3) {
        this.callbacks.remove(Integer.valueOf(r3));
    }
}
