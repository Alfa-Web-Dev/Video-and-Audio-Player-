package com.google.android.gms.common.api;

import android.accounts.Account;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Api.ApiOptions;
import com.google.android.gms.common.api.internal.ConnectionCallbacks;
import com.google.android.gms.common.api.internal.OnConnectionFailedListener;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.IAccountAccessor;
import com.google.android.gms.common.internal.Preconditions;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class Api<O extends ApiOptions> {
    private final AbstractClientBuilder zaa;
    private final ClientKey zab;
    private final String zac;

    @KeepForSdk
    public static abstract class AbstractClientBuilder<T extends Client, O> extends BaseClientBuilder<T, O> {
        public AbstractClientBuilder() {
        }

        @NonNull
        @KeepForSdk
        @Deprecated
        public T buildClient(@NonNull Context r3, @NonNull Looper r4, @NonNull ClientSettings r5, @NonNull O r6, @NonNull GoogleApiClient.ConnectionCallbacks r7, @NonNull GoogleApiClient.OnConnectionFailedListener r8) {
            return (T) buildClient(r3, r4, r5, r6, r7, r8);
        }

        @NonNull
        @KeepForSdk
        public T buildClient(@NonNull Context r3, @NonNull Looper r4, @NonNull ClientSettings r5, @NonNull O r6, @NonNull ConnectionCallbacks r7, @NonNull OnConnectionFailedListener r8) {
            throw new UnsupportedOperationException("buildClient must be implemented");
        }
    }

    @KeepForSdk
    public interface AnyClient {
    }

    @KeepForSdk
    public static class AnyClientKey<C extends AnyClient> {
        public AnyClientKey() {
        }
    }

    public interface ApiOptions {

        @NonNull
        public static final NoOptions NO_OPTIONS = null;

        public interface HasAccountOptions extends HasOptions, NotRequiredOptions {
            @NonNull
            Account getAccount();
        }

        public interface HasGoogleSignInAccountOptions extends HasOptions {
            @Nullable
            GoogleSignInAccount getGoogleSignInAccount();
        }

        public interface HasOptions extends ApiOptions {
        }

        public static final class NoOptions implements NotRequiredOptions {
            private NoOptions() {
                throw null;
            }

            /* synthetic */ NoOptions(byte[] r3) {
            }
        }

        public interface NotRequiredOptions extends ApiOptions {
        }

        public interface Optional extends HasOptions, NotRequiredOptions {
        }

        static {
            NO_OPTIONS = new NoOptions(null);
        }
    }

    @VisibleForTesting
    @KeepForSdk
    public static abstract class BaseClientBuilder<T extends AnyClient, O> {

        @KeepForSdk
        public static final int API_PRIORITY_GAMES = 1;

        @KeepForSdk
        public static final int API_PRIORITY_OTHER = Integer.MAX_VALUE;

        @KeepForSdk
        public static final int API_PRIORITY_PLUS = 2;

        public BaseClientBuilder() {
        }

        @NonNull
        @KeepForSdk
        public List<Scope> getImpliedScopes(@Nullable O r3) {
            return Collections.EMPTY_LIST;
        }

        @KeepForSdk
        public int getPriority() {
            return Integer.MAX_VALUE;
        }
    }

    @KeepForSdk
    public interface Client extends AnyClient {
        @KeepForSdk
        void connect(@NonNull BaseGmsClient.ConnectionProgressReportCallbacks r3);

        @KeepForSdk
        void disconnect();

        @KeepForSdk
        void disconnect(@NonNull String r3);

        @KeepForSdk
        void dump(@NonNull String r3, @Nullable FileDescriptor r4, @NonNull PrintWriter r5, @Nullable String[] r6);

        @NonNull
        @KeepForSdk
        Feature[] getAvailableFeatures();

        @NonNull
        @KeepForSdk
        String getEndpointPackageName();

        @Nullable
        @KeepForSdk
        String getLastDisconnectMessage();

        @KeepForSdk
        int getMinApkVersion();

        @KeepForSdk
        void getRemoteService(@Nullable IAccountAccessor r3, @Nullable Set<Scope> r4);

        @NonNull
        @KeepForSdk
        Feature[] getRequiredFeatures();

        @NonNull
        @KeepForSdk
        Set<Scope> getScopesForConnectionlessNonSignIn();

        @Nullable
        @KeepForSdk
        IBinder getServiceBrokerBinder();

        @NonNull
        @KeepForSdk
        Intent getSignInIntent();

        @KeepForSdk
        boolean isConnected();

        @KeepForSdk
        boolean isConnecting();

        @KeepForSdk
        void onUserSignOut(@NonNull BaseGmsClient.SignOutCallbacks r3);

        @KeepForSdk
        boolean providesSignIn();

        @KeepForSdk
        boolean requiresAccount();

        @KeepForSdk
        boolean requiresGooglePlayServices();

        @KeepForSdk
        boolean requiresSignIn();
    }

    @KeepForSdk
    public static final class ClientKey<C extends Client> extends AnyClientKey<C> {
        public ClientKey() {
        }
    }

    @KeepForSdk
    public <C extends Client> Api(@NonNull String r3, @NonNull AbstractClientBuilder<C, O> r4, @NonNull ClientKey<C> r5) {
        Preconditions.checkNotNull(r4, "Cannot construct an Api with a null ClientBuilder");
        Preconditions.checkNotNull(r5, "Cannot construct an Api with a null ClientKey");
        this.zac = r3;
        this.zaa = r4;
        this.zab = r5;
    }

    @NonNull
    public final BaseClientBuilder zaa() {
        return this.zaa;
    }

    @NonNull
    public final AbstractClientBuilder zab() {
        return this.zaa;
    }

    @NonNull
    public final AnyClientKey zac() {
        return this.zab;
    }

    @NonNull
    public final String zad() {
        return this.zac;
    }
}
