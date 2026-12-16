package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
public class BaseImplementation {

    @KeepForSdk
    public static abstract class ApiMethodImpl<R extends Result, A extends Api.AnyClient> extends BasePendingResult<R> implements ResultHolder<R> {

        @Nullable
        @KeepForSdk
        private final Api<?> api;

        @KeepForSdk
        private final Api.AnyClientKey<A> clientKey;

        @KeepForSdk
        @Deprecated
        protected ApiMethodImpl(@NonNull Api.AnyClientKey<A> r3, @NonNull GoogleApiClient r4) {
            super((GoogleApiClient) Preconditions.checkNotNull(r4, "GoogleApiClient must not be null"));
            this.clientKey = (Api.AnyClientKey) Preconditions.checkNotNull(r3);
            this.api = null;
        }

        @KeepForSdk
        private void setFailedResult(@NonNull RemoteException r4) {
            setFailedResult(new Status(8, r4.getLocalizedMessage(), null));
        }

        @KeepForSdk
        protected abstract void doExecute(@NonNull A r3) throws RemoteException;

        @Nullable
        @KeepForSdk
        public final Api<?> getApi() {
            return this.api;
        }

        @NonNull
        @KeepForSdk
        public final Api.AnyClientKey<A> getClientKey() {
            return this.clientKey;
        }

        @KeepForSdk
        protected void onSetFailedResult(@NonNull R r3) {
        }

        @KeepForSdk
        public final void run(@NonNull A r3) throws DeadObjectException {
            doExecute(r3);     // Catch: RemoteException -> L4 DeadObjectException -> L7
            return;
        L7:
            e = move-exception;
            setFailedResult(e);
            throw e;
        L4:
            e = move-exception;
            setFailedResult(e);
        }

        @KeepForSdk
        public /* bridge */ /* synthetic */ void setResult(@NonNull Object r3) {
            super.setResult((Result) r3);
        }

        @KeepForSdk
        protected ApiMethodImpl(@NonNull Api<?> r3, @NonNull GoogleApiClient r4) {
            super((GoogleApiClient) Preconditions.checkNotNull(r4, "GoogleApiClient must not be null"));
            Preconditions.checkNotNull(r3, "Api must not be null");
            this.clientKey = r3.zac();
            this.api = r3;
        }

        @Override // com.google.android.gms.common.api.internal.BaseImplementation.ResultHolder
        @KeepForSdk
        public final void setFailedResult(@NonNull Status r3) {
            Preconditions.checkArgument(!r3.isSuccess(), "Failed result must not be success");
            R r4 = createFailedResult(r3);
            setResult(r4);
            onSetFailedResult(r4);
        }

        @KeepForSdk
        @VisibleForTesting
        protected ApiMethodImpl(@NonNull BasePendingResult.CallbackHandler<R> r3) {
            super(r3);
            this.clientKey = new Api.AnyClientKey();
            this.api = null;
        }
    }

    @KeepForSdk
    public interface ResultHolder<R> {
        @KeepForSdk
        void setFailedResult(@NonNull Status r3);

        @KeepForSdk
        void setResult(@NonNull R r3);
    }

    public BaseImplementation() {
    }
}
