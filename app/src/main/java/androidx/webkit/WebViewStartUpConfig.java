package androidx.webkit;

import androidx.annotation.RestrictTo;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.function.BiConsumer;

/* JADX INFO: loaded from: classes2.dex */
public final class WebViewStartUpConfig {
    private final Executor mExecutor;
    private final Set<String> mProfilesToLoadDuringStartup;
    private final boolean mShouldRunUiThreadStartUpTasks;

    public static final class Builder {
        private final Executor mExecutor;
        private Set<String> mProfilesToLoadDuringStartup;
        private boolean mShouldRunUiThreadStartUpTasks;

        public Builder(Executor r3) {
            this.mShouldRunUiThreadStartUpTasks = true;
            this.mProfilesToLoadDuringStartup = null;
            this.mExecutor = r3;
        }

        public WebViewStartUpConfig build() {
            Set<String> r3 = this.mProfilesToLoadDuringStartup;
            if (r3 == null) goto L10;
            if (this.mShouldRunUiThreadStartUpTasks == true) goto L10;
            throw new IllegalStateException("Can't specify profiles to load without running UI thread startup tasks");
        L10:
            return new WebViewStartUpConfig(this.mExecutor, this.mShouldRunUiThreadStartUpTasks, r3);
        }

        public Builder setProfilesToLoadDuringStartup(Set<String> r3) {
            this.mProfilesToLoadDuringStartup = new HashSet(r3);
            return this;
        }

        public Builder setShouldRunUiThreadStartUpTasks(boolean r3) {
            this.mShouldRunUiThreadStartUpTasks = r3;
            return this;
        }
    }

    WebViewStartUpConfig(Executor r3, boolean r4, Set<String> r5) {
        this.mExecutor = r3;
        this.mShouldRunUiThreadStartUpTasks = r4;
        this.mProfilesToLoadDuringStartup = r5;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void accept(BiConsumer<Integer, Object> r3) {
        r3.accept(0, this.mExecutor);
        if (this.mShouldRunUiThreadStartUpTasks == true) goto L6;
        r3.accept(1, Boolean.FALSE);
    L6:
        if (this.mProfilesToLoadDuringStartup == null) goto L9;
        r3.accept(2, this.mProfilesToLoadDuringStartup);
        return;
    }

    public Executor getBackgroundExecutor() {
        return this.mExecutor;
    }

    public Set<String> getProfilesToLoadDuringStartup() {
        return this.mProfilesToLoadDuringStartup;
    }

    public boolean shouldRunUiThreadStartUpTasks() {
        return this.mShouldRunUiThreadStartUpTasks;
    }
}
