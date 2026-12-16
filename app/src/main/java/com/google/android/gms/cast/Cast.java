package com.google.android.gms.cast;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.util.VisibleForTesting;
import java.io.IOException;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public final class Cast {
    public static final int ACTIVE_INPUT_STATE_NO = 0;
    public static final int ACTIVE_INPUT_STATE_UNKNOWN = -1;
    public static final int ACTIVE_INPUT_STATE_YES = 1;

    @NonNull
    public static final Api<CastOptions> API = null;

    @NonNull
    public static final CastApi CastApi = null;

    @NonNull
    public static final String EXTRA_APP_NO_LONGER_RUNNING = "com.google.android.gms.cast.EXTRA_APP_NO_LONGER_RUNNING";
    public static final int MAX_MESSAGE_LENGTH = 65536;
    public static final int MAX_NAMESPACE_LENGTH = 128;
    public static final int STANDBY_STATE_NO = 0;
    public static final int STANDBY_STATE_UNKNOWN = -1;
    public static final int STANDBY_STATE_YES = 1;

    @VisibleForTesting
    static final Api.AbstractClientBuilder zza = null;

    public interface ApplicationConnectionResult extends Result {
        @Nullable
        ApplicationMetadata getApplicationMetadata();

        @Nullable
        String getApplicationStatus();

        @Nullable
        String getSessionId();

        boolean getWasLaunched();
    }

    @Deprecated
    public interface CastApi {
        int getActiveInputState(@NonNull GoogleApiClient r3) throws IllegalStateException;

        @Nullable
        ApplicationMetadata getApplicationMetadata(@NonNull GoogleApiClient r3) throws IllegalStateException;

        @Nullable
        String getApplicationStatus(@NonNull GoogleApiClient r3) throws IllegalStateException;

        int getStandbyState(@NonNull GoogleApiClient r3) throws IllegalStateException;

        double getVolume(@NonNull GoogleApiClient r3) throws IllegalStateException;

        boolean isMute(@NonNull GoogleApiClient r3) throws IllegalStateException;

        @NonNull
        PendingResult<ApplicationConnectionResult> joinApplication(@NonNull GoogleApiClient r3);

        @NonNull
        PendingResult<ApplicationConnectionResult> joinApplication(@NonNull GoogleApiClient r3, @NonNull String r4);

        @NonNull
        PendingResult<ApplicationConnectionResult> joinApplication(@NonNull GoogleApiClient r3, @NonNull String r4, @NonNull String r5);

        @NonNull
        PendingResult<ApplicationConnectionResult> launchApplication(@NonNull GoogleApiClient r3, @NonNull String r4);

        @NonNull
        PendingResult<ApplicationConnectionResult> launchApplication(@NonNull GoogleApiClient r3, @NonNull String r4, @NonNull LaunchOptions r5);

        @NonNull
        @Deprecated
        PendingResult<ApplicationConnectionResult> launchApplication(@NonNull GoogleApiClient r3, @NonNull String r4, boolean r5);

        @NonNull
        PendingResult<Status> leaveApplication(@NonNull GoogleApiClient r3);

        void removeMessageReceivedCallbacks(@NonNull GoogleApiClient r3, @NonNull String r4) throws IOException, IllegalArgumentException;

        void requestStatus(@NonNull GoogleApiClient r3) throws IOException, IllegalStateException;

        @NonNull
        PendingResult<Status> sendMessage(@NonNull GoogleApiClient r3, @NonNull String r4, @NonNull String r5);

        void setMessageReceivedCallbacks(@NonNull GoogleApiClient r3, @NonNull String r4, @NonNull MessageReceivedCallback r5) throws IOException, IllegalStateException;

        void setMute(@NonNull GoogleApiClient r3, boolean r4) throws IOException, IllegalStateException;

        void setVolume(@NonNull GoogleApiClient r3, double r4) throws IOException, IllegalArgumentException, IllegalStateException;

        @NonNull
        PendingResult<Status> stopApplication(@NonNull GoogleApiClient r3);

        @NonNull
        PendingResult<Status> stopApplication(@NonNull GoogleApiClient r3, @NonNull String r4);
    }

    public static final class CastOptions implements Api.ApiOptions.HasOptions {
        final CastDevice zza;
        final Listener zzb;
        final Bundle zzc;
        final int zzd;
        final String zze;

        public static final class Builder {
            final CastDevice zza;
            final Listener zzb;
            private int zzc;
            private Bundle zzd;

            public Builder(@NonNull CastDevice r3, @NonNull Listener r4) {
                Preconditions.checkNotNull(r3, "CastDevice parameter cannot be null");
                Preconditions.checkNotNull(r4, "CastListener parameter cannot be null");
                this.zza = r3;
                this.zzb = r4;
                this.zzc = 0;
            }

            static /* bridge */ /* synthetic */ int zza(Builder r3) {
                return r3.zzc;
            }

            static /* bridge */ /* synthetic */ Bundle zzb(Builder r3) {
                return r3.zzd;
            }

            @NonNull
            public CastOptions build() {
                return new CastOptions(this, null);
            }

            @NonNull
            public Builder setVerboseLoggingEnabled(boolean r3) {
                if (r3 == false) goto L6;
                int r4 = 1;
            L4:
                this.zzc = r4;
                return this;
            L6:
                r4 = 0;
                goto L4
            }

            @NonNull
            public final Builder zzc(@NonNull Bundle r3) {
                this.zzd = r3;
                return this;
            }
        }

        /* synthetic */ CastOptions(Builder r3, zzn r4) {
            this.zza = r3.zza;
            this.zzb = r3.zzb;
            this.zzd = Builder.zza(r3);
            this.zzc = Builder.zzb(r3);
            this.zze = UUID.randomUUID().toString();
        }

        @NonNull
        @Deprecated
        public static Builder builder(@NonNull CastDevice r3, @NonNull Listener r4) {
            return new Builder(r3, r4);
        }

        public boolean equals(@Nullable Object r5) {
            if (r5 != this) goto L6;
            return true;
        L6:
            if ((r5 instanceof CastOptions) == true) goto L8;
            return false;
        L8:
            CastOptions r6 = (CastOptions) r5;
            if (Objects.equal(this.zza, r6.zza) == true) goto L11;
        L17:
            return false;
        L11:
            if (Objects.checkBundlesEquality(this.zzc, r6.zzc) == false) goto L17;
            if (this.zzd != r6.zzd) goto L17;
            if (Objects.equal(this.zze, r6.zze) == false) goto L17;
            return true;
        }

        public int hashCode() {
            return Objects.hashCode(new Object[]{this.zza, this.zzc, Integer.valueOf(this.zzd), this.zze});
        }
    }

    public static class Listener {
        public Listener() {
        }

        public void onActiveInputStateChanged(int r3) {
        }

        public void onApplicationDisconnected(int r3) {
        }

        public void onApplicationMetadataChanged(@Nullable ApplicationMetadata r3) {
        }

        public void onApplicationStatusChanged() {
        }

        public void onDeviceNameChanged() {
        }

        public void onStandbyStateChanged(int r3) {
        }

        public void onVolumeChanged() {
        }
    }

    public interface MessageReceivedCallback {
        void onMessageReceived(@NonNull CastDevice r3, @NonNull String r4, @NonNull String r5);
    }

    static {
        zze r3 = new zze();
        zza = r3;
        API = new Api("Cast.API", r3, com.google.android.gms.cast.internal.zzak.zza);
        CastApi = new zzm();
    }

    private Cast() {
    }

    @ShowFirstParty
    public static zzr zza(Context r3, CastOptions r4) {
        return new zzbt(r3, r4);
    }
}
