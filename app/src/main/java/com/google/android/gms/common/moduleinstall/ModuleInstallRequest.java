package com.google.android.gms.common.moduleinstall;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.OptionalModuleApi;
import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class ModuleInstallRequest {
    private final List zaa;

    @Nullable
    private final InstallStatusListener zab;

    @Nullable
    private final Executor zac;

    public static class Builder {
        private final List zaa;

        @Nullable
        private InstallStatusListener zab;

        @Nullable
        private Executor zac;

        public Builder() {
            this.zaa = new ArrayList();
        }

        @NonNull
        public Builder addApi(@NonNull OptionalModuleApi r3) {
            this.zaa.add(r3);
            return this;
        }

        @NonNull
        public ModuleInstallRequest build() {
            return new ModuleInstallRequest(this.zaa, this.zab, this.zac, true, null);
        }

        @NonNull
        public Builder setListener(@NonNull InstallStatusListener r3, @Nullable Executor r4) {
            this.zab = r3;
            this.zac = r4;
            return this;
        }

        @NonNull
        public Builder setListener(@NonNull InstallStatusListener r3) {
            return setListener(r3, null);
        }
    }

    /* synthetic */ ModuleInstallRequest(List r3, InstallStatusListener r4, Executor r5, boolean r6, byte[] r7) {
        Preconditions.checkNotNull(r3, "APIs must not be null.");
        Preconditions.checkArgument(!r3.isEmpty(), "APIs must not be empty.");
        if (r5 == null) goto L5;
        Preconditions.checkNotNull(r4, "Listener must not be null when listener executor is set.");
    L5:
        this.zaa = r3;
        this.zab = r4;
        this.zac = r5;
    }

    @NonNull
    public static Builder newBuilder() {
        return new Builder();
    }

    @NonNull
    public List<OptionalModuleApi> getApis() {
        return this.zaa;
    }

    @Nullable
    public InstallStatusListener getListener() {
        return this.zab;
    }

    @Nullable
    public Executor getListenerExecutor() {
        return this.zac;
    }
}
