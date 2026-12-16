package androidx.browser.trusted;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public interface TrustedWebActivityDisplayMode {
    public static final String KEY_ID = "androidx.browser.trusted.displaymode.KEY_ID";

    public static class BrowserMode implements TrustedWebActivityDisplayMode {
        private static final int ID = 2;

        public BrowserMode() {
        }

        @Override // androidx.browser.trusted.TrustedWebActivityDisplayMode
        public Bundle toBundle() {
            Bundle r3 = new Bundle();
            r3.putInt(TrustedWebActivityDisplayMode.KEY_ID, 2);
            return r3;
        }
    }

    public static class DefaultMode implements TrustedWebActivityDisplayMode {
        private static final int ID = 0;

        public DefaultMode() {
        }

        @Override // androidx.browser.trusted.TrustedWebActivityDisplayMode
        public Bundle toBundle() {
            Bundle r3 = new Bundle();
            r3.putInt(TrustedWebActivityDisplayMode.KEY_ID, 0);
            return r3;
        }
    }

    public static class ImmersiveMode implements TrustedWebActivityDisplayMode {
        private static final int ID = 1;
        public static final String KEY_CUTOUT_MODE = "androidx.browser.trusted.displaymode.KEY_CUTOUT_MODE";
        public static final String KEY_STICKY = "androidx.browser.trusted.displaymode.KEY_STICKY";
        private final boolean mIsSticky;
        private final int mLayoutInDisplayCutoutMode;

        public ImmersiveMode(boolean r3, int r4) {
            this.mIsSticky = r3;
            this.mLayoutInDisplayCutoutMode = r4;
        }

        static TrustedWebActivityDisplayMode fromBundle(Bundle r3) {
            return new ImmersiveMode(r3.getBoolean(KEY_STICKY), r3.getInt(KEY_CUTOUT_MODE));
        }

        public boolean isSticky() {
            return this.mIsSticky;
        }

        public int layoutInDisplayCutoutMode() {
            return this.mLayoutInDisplayCutoutMode;
        }

        @Override // androidx.browser.trusted.TrustedWebActivityDisplayMode
        public Bundle toBundle() {
            Bundle r3 = new Bundle();
            r3.putInt(TrustedWebActivityDisplayMode.KEY_ID, 1);
            r3.putBoolean(KEY_STICKY, this.mIsSticky);
            r3.putInt(KEY_CUTOUT_MODE, this.mLayoutInDisplayCutoutMode);
            return r3;
        }
    }

    public static class MinimalUiMode implements TrustedWebActivityDisplayMode {
        private static final int ID = 3;

        public MinimalUiMode() {
        }

        @Override // androidx.browser.trusted.TrustedWebActivityDisplayMode
        public Bundle toBundle() {
            Bundle r3 = new Bundle();
            r3.putInt(TrustedWebActivityDisplayMode.KEY_ID, 3);
            return r3;
        }
    }

    static TrustedWebActivityDisplayMode fromBundle(Bundle r3) {
        int r4 = r3.getInt(KEY_ID);
        if (r4 == 1) goto L15;
        if (r4 == 2) goto L13;
        if (r4 == 3) goto L11;
        return new DefaultMode();
    L11:
        return new MinimalUiMode();
    L13:
        return new BrowserMode();
    L15:
        return ImmersiveMode.fromBundle(r3);
    }

    Bundle toBundle();
}
