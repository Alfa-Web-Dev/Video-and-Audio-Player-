package androidx.webkit;

import androidx.annotation.RestrictTo;
import androidx.webkit.internal.WebViewFeatureInternal;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class UserAgentMetadata {
    public static final int BITNESS_DEFAULT = 0;
    public static final String FORM_FACTOR_AUTOMOTIVE = "Automotive";
    public static final String FORM_FACTOR_DESKTOP = "Desktop";
    public static final String FORM_FACTOR_EINK = "EInk";
    public static final String FORM_FACTOR_MOBILE = "Mobile";
    public static final String FORM_FACTOR_TABLET = "Tablet";
    public static final String FORM_FACTOR_WATCH = "Watch";
    public static final String FORM_FACTOR_XR = "XR";
    private static final Set<String> VALID_FORM_FACTORS = null;
    private final String mArchitecture;
    private int mBitness;
    private final List<BrandVersion> mBrandVersionList;
    private final List<String> mFormFactors;
    private final String mFullVersion;
    private boolean mMobile;
    private final String mModel;
    private final String mPlatform;
    private final String mPlatformVersion;
    private boolean mWow64;

    public static final class BrandVersion {
        private final String mBrand;
        private final String mFullVersion;
        private final String mMajorVersion;

        public static final class Builder {
            private String mBrand;
            private String mFullVersion;
            private String mMajorVersion;

            public Builder() {
            }

            public BrandVersion build() {
                String r3 = this.mBrand;
                if (r3 == null) goto L17;
                if (r3.trim().isEmpty() == true) goto L17;
                String r4 = this.mMajorVersion;
                if (r4 == null) goto L17;
                if (r4.trim().isEmpty() == true) goto L17;
                String r5 = this.mFullVersion;
                if (r5 == null) goto L17;
                if (r5.trim().isEmpty() == true) goto L17;
                return new BrandVersion(this.mBrand, this.mMajorVersion, this.mFullVersion, null);
            L17:
                throw new IllegalStateException("Brand name, major version and full version should not be null or blank.");
            }

            public Builder setBrand(String r3) {
                if (r3.trim().isEmpty() == true) goto L7;
                this.mBrand = r3;
                return this;
            L7:
                throw new IllegalArgumentException("Brand should not be blank.");
            }

            public Builder setFullVersion(String r3) {
                if (r3.trim().isEmpty() == true) goto L7;
                this.mFullVersion = r3;
                return this;
            L7:
                throw new IllegalArgumentException("FullVersion should not be blank.");
            }

            public Builder setMajorVersion(String r3) {
                if (r3.trim().isEmpty() == true) goto L7;
                this.mMajorVersion = r3;
                return this;
            L7:
                throw new IllegalArgumentException("MajorVersion should not be blank.");
            }

            public Builder(BrandVersion r3) {
                this.mBrand = r3.getBrand();
                this.mMajorVersion = r3.getMajorVersion();
                this.mFullVersion = r3.getFullVersion();
            }
        }

        /* synthetic */ BrandVersion(String r3, String r4, String r5, j r6) {
            this(r3, r4, r5);
        }

        public boolean equals(Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof BrandVersion) == true) goto L8;
            return false;
        L8:
            BrandVersion r6 = (BrandVersion) r5;
            if (Objects.equals(this.mBrand, r6.mBrand) == true) goto L11;
        L15:
            return false;
        L11:
            if (Objects.equals(this.mMajorVersion, r6.mMajorVersion) == false) goto L15;
            if (Objects.equals(this.mFullVersion, r6.mFullVersion) == false) goto L15;
            return true;
        }

        public String getBrand() {
            return this.mBrand;
        }

        public String getFullVersion() {
            return this.mFullVersion;
        }

        public String getMajorVersion() {
            return this.mMajorVersion;
        }

        public int hashCode() {
            return Objects.hash(new Object[]{this.mBrand, this.mMajorVersion, this.mFullVersion});
        }

        public String toString() {
            return this.mBrand + "," + this.mMajorVersion + "," + this.mFullVersion;
        }

        private BrandVersion(String r3, String r4, String r5) {
            this.mBrand = r3;
            this.mMajorVersion = r4;
            this.mFullVersion = r5;
        }
    }

    public static final class Builder {
        private String mArchitecture;
        private int mBitness;
        private List<BrandVersion> mBrandVersionList;
        private List<String> mFormFactors;
        private String mFullVersion;
        private boolean mMobile;
        private String mModel;
        private String mPlatform;
        private String mPlatformVersion;
        private boolean mWow64;

        public Builder() {
            this.mBrandVersionList = new ArrayList();
            this.mMobile = true;
            this.mBitness = 0;
            this.mWow64 = false;
            this.mFormFactors = new ArrayList();
        }

        public UserAgentMetadata build() {
            return new UserAgentMetadata(this.mBrandVersionList, this.mFullVersion, this.mPlatform, this.mPlatformVersion, this.mArchitecture, this.mModel, this.mMobile, this.mBitness, this.mWow64, this.mFormFactors, null);
        }

        public Builder setArchitecture(String r3) {
            this.mArchitecture = r3;
            return this;
        }

        public Builder setBitness(int r3) {
            this.mBitness = r3;
            return this;
        }

        public Builder setBrandVersionList(List<BrandVersion> r3) {
            this.mBrandVersionList = r3;
            return this;
        }

        public Builder setFormFactors(List<String> r4) {
            if (WebViewFeatureInternal.USER_AGENT_METADATA_FORM_FACTORS.isSupportedByWebView() == false) goto L15;
            Iterator<String> r3 = r4.iterator();
        L6:
            if (r3.hasNext() == false) goto L12;
            String r5 = r3.next();
            if (UserAgentMetadata.a().contains(r5) == true) goto L6;
            throw new IllegalArgumentException("Invalid form factor: " + r5);
        L12:
            this.mFormFactors = r4;
            return this;
        L15:
            throw WebViewFeatureInternal.getUnsupportedOperationException();
        }

        public Builder setFullVersion(String r3) {
            if (r3 != null) goto L6;
            this.mFullVersion = null;
            return this;
        L6:
            if (r3.trim().isEmpty() == true) goto L10;
            this.mFullVersion = r3;
            return this;
        L10:
            throw new IllegalArgumentException("Full version should not be blank.");
        }

        public Builder setMobile(boolean r3) {
            this.mMobile = r3;
            return this;
        }

        public Builder setModel(String r3) {
            this.mModel = r3;
            return this;
        }

        public Builder setPlatform(String r3) {
            if (r3 != null) goto L6;
            this.mPlatform = null;
            return this;
        L6:
            if (r3.trim().isEmpty() == true) goto L10;
            this.mPlatform = r3;
            return this;
        L10:
            throw new IllegalArgumentException("Platform should not be blank.");
        }

        public Builder setPlatformVersion(String r3) {
            this.mPlatformVersion = r3;
            return this;
        }

        public Builder setWow64(boolean r3) {
            this.mWow64 = r3;
            return this;
        }

        public Builder(UserAgentMetadata r3) {
            this.mBrandVersionList = new ArrayList();
            this.mMobile = true;
            this.mBitness = 0;
            this.mWow64 = false;
            this.mFormFactors = new ArrayList();
            this.mBrandVersionList = r3.getBrandVersionList();
            this.mFullVersion = r3.getFullVersion();
            this.mPlatform = r3.getPlatform();
            this.mPlatformVersion = r3.getPlatformVersion();
            this.mArchitecture = r3.getArchitecture();
            this.mModel = r3.getModel();
            this.mMobile = r3.isMobile();
            this.mBitness = r3.getBitness();
            this.mWow64 = r3.isWow64();
            this.mFormFactors = r3.getFormFactors();
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public @interface FormFactors {
    }

    static {
        VALID_FORM_FACTORS = Collections.unmodifiableSet(new HashSet(Arrays.asList(new String[]{FORM_FACTOR_DESKTOP, FORM_FACTOR_AUTOMOTIVE, FORM_FACTOR_MOBILE, FORM_FACTOR_TABLET, FORM_FACTOR_XR, FORM_FACTOR_EINK, FORM_FACTOR_WATCH})));
    }

    /* synthetic */ UserAgentMetadata(List r3, String r4, String r5, String r6, String r7, String r8, boolean r9, int r10, boolean r11, List r12, j r13) {
        this(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    }

    static /* bridge */ /* synthetic */ Set a() {
        return VALID_FORM_FACTORS;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof UserAgentMetadata) == true) goto L8;
        return false;
    L8:
        UserAgentMetadata r6 = (UserAgentMetadata) r5;
        if (this.mMobile == r6.mMobile) goto L11;
    L29:
        return false;
    L11:
        if (this.mBitness != r6.mBitness) goto L29;
        if (this.mWow64 != r6.mWow64) goto L29;
        if (Objects.equals(this.mBrandVersionList, r6.mBrandVersionList) == false) goto L29;
        if (Objects.equals(this.mFullVersion, r6.mFullVersion) == false) goto L29;
        if (Objects.equals(this.mPlatform, r6.mPlatform) == false) goto L29;
        if (Objects.equals(this.mPlatformVersion, r6.mPlatformVersion) == false) goto L29;
        if (Objects.equals(this.mArchitecture, r6.mArchitecture) == false) goto L29;
        if (Objects.equals(this.mModel, r6.mModel) == false) goto L29;
        if (Objects.equals(this.mFormFactors, r6.mFormFactors) == false) goto L29;
        return true;
    }

    public String getArchitecture() {
        return this.mArchitecture;
    }

    public int getBitness() {
        return this.mBitness;
    }

    public List<BrandVersion> getBrandVersionList() {
        return this.mBrandVersionList;
    }

    public List<String> getFormFactors() {
        return this.mFormFactors;
    }

    public String getFullVersion() {
        return this.mFullVersion;
    }

    public String getModel() {
        return this.mModel;
    }

    public String getPlatform() {
        return this.mPlatform;
    }

    public String getPlatformVersion() {
        return this.mPlatformVersion;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.mBrandVersionList, this.mFullVersion, this.mPlatform, this.mPlatformVersion, this.mArchitecture, this.mModel, Boolean.valueOf(this.mMobile), Integer.valueOf(this.mBitness), Boolean.valueOf(this.mWow64), this.mFormFactors});
    }

    public boolean isMobile() {
        return this.mMobile;
    }

    public boolean isWow64() {
        return this.mWow64;
    }

    private UserAgentMetadata(List<BrandVersion> r3, String r4, String r5, String r6, String r7, String r8, boolean r9, int r10, boolean r11, List<String> r12) {
        this.mBrandVersionList = r3;
        this.mFullVersion = r4;
        this.mPlatform = r5;
        this.mPlatformVersion = r6;
        this.mArchitecture = r7;
        this.mModel = r8;
        this.mMobile = r9;
        this.mBitness = r10;
        this.mWow64 = r11;
        this.mFormFactors = r12;
    }
}
