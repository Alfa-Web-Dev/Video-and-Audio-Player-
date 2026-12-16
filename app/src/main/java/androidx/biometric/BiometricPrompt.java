package androidx.biometric;

import android.annotation.SuppressLint;
import android.os.Build;
import android.security.identity.IdentityCredential;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProvider;
import java.lang.ref.WeakReference;
import java.security.Signature;
import java.util.concurrent.Executor;
import javax.crypto.Cipher;
import javax.crypto.Mac;

/* JADX INFO: loaded from: classes.dex */
public class BiometricPrompt {
    public static final int AUTHENTICATION_RESULT_TYPE_BIOMETRIC = 2;
    public static final int AUTHENTICATION_RESULT_TYPE_DEVICE_CREDENTIAL = 1;
    public static final int AUTHENTICATION_RESULT_TYPE_UNKNOWN = -1;
    private static final String BIOMETRIC_FRAGMENT_TAG = "androidx.biometric.BiometricFragment";
    static final int BIOMETRIC_SUCCESS = 0;
    public static final int ERROR_CANCELED = 5;
    public static final int ERROR_HW_NOT_PRESENT = 12;
    public static final int ERROR_HW_UNAVAILABLE = 1;
    public static final int ERROR_LOCKOUT = 7;
    public static final int ERROR_LOCKOUT_PERMANENT = 9;
    public static final int ERROR_NEGATIVE_BUTTON = 13;
    public static final int ERROR_NO_BIOMETRICS = 11;
    public static final int ERROR_NO_DEVICE_CREDENTIAL = 14;
    public static final int ERROR_NO_SPACE = 4;
    public static final int ERROR_SECURITY_UPDATE_REQUIRED = 15;
    public static final int ERROR_TIMEOUT = 3;
    public static final int ERROR_UNABLE_TO_PROCESS = 2;
    public static final int ERROR_USER_CANCELED = 10;
    public static final int ERROR_VENDOR = 8;
    private static final String TAG = "BiometricPromptCompat";

    @Nullable
    private FragmentManager mClientFragmentManager;

    public static abstract class AuthenticationCallback {
        public AuthenticationCallback() {
        }

        public void onAuthenticationError(int r3, @NonNull CharSequence r4) {
        }

        public void onAuthenticationFailed() {
        }

        public void onAuthenticationSucceeded(@NonNull AuthenticationResult r3) {
        }
    }

    public static class AuthenticationResult {
        private final int mAuthenticationType;
        private final CryptoObject mCryptoObject;

        AuthenticationResult(CryptoObject r3, int r4) {
            this.mCryptoObject = r3;
            this.mAuthenticationType = r4;
        }

        public int getAuthenticationType() {
            return this.mAuthenticationType;
        }

        @Nullable
        public CryptoObject getCryptoObject() {
            return this.mCryptoObject;
        }
    }

    public static class CryptoObject {

        @Nullable
        private final Cipher mCipher;

        @Nullable
        private final IdentityCredential mIdentityCredential;

        @Nullable
        private final Mac mMac;

        @Nullable
        private final Signature mSignature;

        public CryptoObject(@NonNull Signature r3) {
            this.mSignature = r3;
            this.mCipher = null;
            this.mMac = null;
            this.mIdentityCredential = null;
        }

        @Nullable
        public Cipher getCipher() {
            return this.mCipher;
        }

        @Nullable
        @RequiresApi(30)
        public IdentityCredential getIdentityCredential() {
            return this.mIdentityCredential;
        }

        @Nullable
        public Mac getMac() {
            return this.mMac;
        }

        @Nullable
        public Signature getSignature() {
            return this.mSignature;
        }

        public CryptoObject(@NonNull Cipher r3) {
            this.mSignature = null;
            this.mCipher = r3;
            this.mMac = null;
            this.mIdentityCredential = null;
        }

        public CryptoObject(@NonNull Mac r3) {
            this.mSignature = null;
            this.mCipher = null;
            this.mMac = r3;
            this.mIdentityCredential = null;
        }

        @RequiresApi(30)
        public CryptoObject(@NonNull IdentityCredential r3) {
            this.mSignature = null;
            this.mCipher = null;
            this.mMac = null;
            this.mIdentityCredential = r3;
        }
    }

    public static class PromptInfo {
        private final int mAllowedAuthenticators;

        @Nullable
        private final CharSequence mDescription;
        private final boolean mIsConfirmationRequired;
        private final boolean mIsDeviceCredentialAllowed;

        @Nullable
        private final CharSequence mNegativeButtonText;

        @Nullable
        private final CharSequence mSubtitle;

        @NonNull
        private final CharSequence mTitle;

        public static class Builder {
            private int mAllowedAuthenticators;

            @Nullable
            private CharSequence mDescription;
            private boolean mIsConfirmationRequired;
            private boolean mIsDeviceCredentialAllowed;

            @Nullable
            private CharSequence mNegativeButtonText;

            @Nullable
            private CharSequence mSubtitle;

            @Nullable
            private CharSequence mTitle;

            public Builder() {
                this.mTitle = null;
                this.mSubtitle = null;
                this.mDescription = null;
                this.mNegativeButtonText = null;
                this.mIsConfirmationRequired = true;
                this.mIsDeviceCredentialAllowed = false;
                this.mAllowedAuthenticators = 0;
            }

            @NonNull
            public PromptInfo build() {
                if (TextUtils.isEmpty(this.mTitle) == true) goto L27;
                if (AuthenticatorUtils.isSupportedCombination(this.mAllowedAuthenticators) == false) goto L25;
                int r3 = this.mAllowedAuthenticators;
                if (r3 == 0) goto L9;
                boolean r4 = AuthenticatorUtils.isDeviceCredentialAllowed(r3);
            L11:
                if (TextUtils.isEmpty(this.mNegativeButtonText) == false) goto L17;
                if (r4 == true) goto L17;
                throw new IllegalArgumentException("Negative text must be set and non-empty.");
            L17:
                if (TextUtils.isEmpty(this.mNegativeButtonText) == true) goto L23;
                if (r4 == false) goto L23;
                throw new IllegalArgumentException("Negative text must not be set if device credential authentication is allowed.");
            L23:
                return new PromptInfo(this.mTitle, this.mSubtitle, this.mDescription, this.mNegativeButtonText, this.mIsConfirmationRequired, this.mIsDeviceCredentialAllowed, this.mAllowedAuthenticators);
            L9:
                r4 = this.mIsDeviceCredentialAllowed;
                goto L11
            L25:
                throw new IllegalArgumentException("Authenticator combination is unsupported on API " + Build.VERSION.SDK_INT + ": " + AuthenticatorUtils.convertToString(this.mAllowedAuthenticators));
            L27:
                throw new IllegalArgumentException("Title must be set and non-empty.");
            }

            @NonNull
            public Builder setAllowedAuthenticators(int r3) {
                this.mAllowedAuthenticators = r3;
                return this;
            }

            @NonNull
            public Builder setConfirmationRequired(boolean r3) {
                this.mIsConfirmationRequired = r3;
                return this;
            }

            @NonNull
            public Builder setDescription(@Nullable CharSequence r3) {
                this.mDescription = r3;
                return this;
            }

            @NonNull
            @Deprecated
            public Builder setDeviceCredentialAllowed(boolean r3) {
                this.mIsDeviceCredentialAllowed = r3;
                return this;
            }

            @NonNull
            public Builder setNegativeButtonText(@NonNull CharSequence r3) {
                this.mNegativeButtonText = r3;
                return this;
            }

            @NonNull
            public Builder setSubtitle(@Nullable CharSequence r3) {
                this.mSubtitle = r3;
                return this;
            }

            @NonNull
            public Builder setTitle(@NonNull CharSequence r3) {
                this.mTitle = r3;
                return this;
            }
        }

        PromptInfo(@NonNull CharSequence r3, @Nullable CharSequence r4, @Nullable CharSequence r5, @Nullable CharSequence r6, boolean r7, boolean r8, int r9) {
            this.mTitle = r3;
            this.mSubtitle = r4;
            this.mDescription = r5;
            this.mNegativeButtonText = r6;
            this.mIsConfirmationRequired = r7;
            this.mIsDeviceCredentialAllowed = r8;
            this.mAllowedAuthenticators = r9;
        }

        public int getAllowedAuthenticators() {
            return this.mAllowedAuthenticators;
        }

        @Nullable
        public CharSequence getDescription() {
            return this.mDescription;
        }

        @NonNull
        public CharSequence getNegativeButtonText() {
            CharSequence r3 = this.mNegativeButtonText;
            if (r3 == null) goto L5;
            return r3;
        L5:
            return "";
        }

        @Nullable
        public CharSequence getSubtitle() {
            return this.mSubtitle;
        }

        @NonNull
        public CharSequence getTitle() {
            return this.mTitle;
        }

        public boolean isConfirmationRequired() {
            return this.mIsConfirmationRequired;
        }

        @Deprecated
        public boolean isDeviceCredentialAllowed() {
            return this.mIsDeviceCredentialAllowed;
        }
    }

    private static class ResetCallbackObserver implements LifecycleObserver {

        @NonNull
        private final WeakReference<BiometricViewModel> mViewModelRef;

        ResetCallbackObserver(@NonNull BiometricViewModel r3) {
            this.mViewModelRef = new WeakReference(r3);
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
        public void resetCallback() {
            if (this.mViewModelRef.get() == null) goto L6;
            this.mViewModelRef.get().resetClientCallback();
            return;
        }
    }

    public BiometricPrompt(@NonNull FragmentActivity r3, @NonNull AuthenticationCallback r4) {
        if (r3 == null) goto L10;
        if (r4 == null) goto L8;
        init(r3.getSupportFragmentManager(), getViewModel(r3), null, r4);
        return;
    L8:
        throw new IllegalArgumentException("AuthenticationCallback must not be null.");
    L10:
        throw new IllegalArgumentException("FragmentActivity must not be null.");
    }

    private static void addObservers(@NonNull Fragment r3, @Nullable BiometricViewModel r4) {
        if (r4 == null) goto L5;
        r3.getLifecycle().addObserver(new ResetCallbackObserver(r4));
        return;
    }

    private void authenticateInternal(@NonNull PromptInfo r3, @Nullable CryptoObject r4) {
        FragmentManager r5 = this.mClientFragmentManager;
        if (r5 != null) goto L7;
        Log.e(TAG, "Unable to start authentication. Client fragment manager was null.");
        return;
    L7:
        if (r5.isStateSaved() == false) goto L10;
        Log.e(TAG, "Unable to start authentication. Called after onSaveInstanceState().");
        return;
    L10:
        findOrAddBiometricFragment(this.mClientFragmentManager).authenticate(r3, r4);
    }

    @Nullable
    private static BiometricFragment findBiometricFragment(@NonNull FragmentManager r3) {
        return (BiometricFragment) r3.findFragmentByTag(BIOMETRIC_FRAGMENT_TAG);
    }

    @NonNull
    private static BiometricFragment findOrAddBiometricFragment(@NonNull FragmentManager r3) {
        BiometricFragment r4 = findBiometricFragment(r3);
        if (r4 != null) goto L6;
        BiometricFragment r5 = BiometricFragment.newInstance();
        r3.beginTransaction().add(r5, BIOMETRIC_FRAGMENT_TAG).commitAllowingStateLoss();
        r3.executePendingTransactions();
        return r5;
    L6:
        return r4;
    }

    @Nullable
    private static BiometricViewModel getViewModel(@Nullable FragmentActivity r3) {
        if (r3 != null) goto L4;
        return null;
    L4:
        return (BiometricViewModel) new ViewModelProvider(r3).get(BiometricViewModel.class);
    }

    private void init(@Nullable FragmentManager r3, @Nullable BiometricViewModel r4, @Nullable Executor r5, @NonNull AuthenticationCallback r6) {
        this.mClientFragmentManager = r3;
        if (r4 == null) goto L8;
        if (r5 == null) goto L6;
        r4.setClientExecutor(r5);
    L6:
        r4.setClientCallback(r6);
        return;
    }

    public void authenticate(@NonNull PromptInfo r4, @NonNull CryptoObject r5) {
        if (r4 == null) goto L20;
        if (r5 == null) goto L18;
        int r3 = AuthenticatorUtils.getConsolidatedAuthenticators(r4, r5);
        if (AuthenticatorUtils.isWeakBiometricAllowed(r3) == true) goto L16;
        if (Build.VERSION.SDK_INT < 30) goto L9;
    L13:
        authenticateInternal(r4, r5);
        return;
    L9:
        if (AuthenticatorUtils.isDeviceCredentialAllowed(r3) == false) goto L13;
        throw new IllegalArgumentException("Crypto-based authentication is not supported for device credential prior to API 30.");
    L16:
        throw new IllegalArgumentException("Crypto-based authentication is not supported for Class 2 (Weak) biometrics.");
    L18:
        throw new IllegalArgumentException("CryptoObject cannot be null.");
    L20:
        throw new IllegalArgumentException("PromptInfo cannot be null.");
    }

    public void cancelAuthentication() {
        FragmentManager r3 = this.mClientFragmentManager;
        if (r3 != null) goto L6;
        Log.e(TAG, "Unable to start authentication. Client fragment manager was null.");
        return;
    L6:
        BiometricFragment r4 = findBiometricFragment(r3);
        if (r4 != null) goto L10;
        Log.e(TAG, "Unable to cancel authentication. BiometricFragment not found.");
        return;
    L10:
        r4.cancelAuthentication(3);
    }

    public BiometricPrompt(@NonNull Fragment r3, @NonNull AuthenticationCallback r4) {
        if (r3 == null) goto L10;
        if (r4 == null) goto L8;
        FragmentActivity r5 = r3.getActivity();
        FragmentManager r6 = r3.getChildFragmentManager();
        BiometricViewModel r7 = getViewModel(r5);
        addObservers(r3, r7);
        init(r6, r7, null, r4);
        return;
    L8:
        throw new IllegalArgumentException("AuthenticationCallback must not be null.");
    L10:
        throw new IllegalArgumentException("Fragment must not be null.");
    }

    public void authenticate(@NonNull PromptInfo r3) {
        if (r3 == null) goto L6;
        authenticateInternal(r3, null);
        return;
    L6:
        throw new IllegalArgumentException("PromptInfo cannot be null.");
    }

    @SuppressLint({"LambdaLast"})
    public BiometricPrompt(@NonNull FragmentActivity r3, @NonNull Executor r4, @NonNull AuthenticationCallback r5) {
        if (r3 == null) goto L13;
        if (r4 == null) goto L11;
        if (r5 == null) goto L9;
        init(r3.getSupportFragmentManager(), getViewModel(r3), r4, r5);
        return;
    L9:
        throw new IllegalArgumentException("AuthenticationCallback must not be null.");
    L11:
        throw new IllegalArgumentException("Executor must not be null.");
    L13:
        throw new IllegalArgumentException("FragmentActivity must not be null.");
    }

    @SuppressLint({"LambdaLast"})
    public BiometricPrompt(@NonNull Fragment r3, @NonNull Executor r4, @NonNull AuthenticationCallback r5) {
        if (r3 == null) goto L13;
        if (r4 == null) goto L11;
        if (r5 == null) goto L9;
        FragmentActivity r6 = r3.getActivity();
        FragmentManager r7 = r3.getChildFragmentManager();
        BiometricViewModel r8 = getViewModel(r6);
        addObservers(r3, r8);
        init(r7, r8, r4, r5);
        return;
    L9:
        throw new IllegalArgumentException("AuthenticationCallback must not be null.");
    L11:
        throw new IllegalArgumentException("Executor must not be null.");
    L13:
        throw new IllegalArgumentException("Fragment must not be null.");
    }
}
