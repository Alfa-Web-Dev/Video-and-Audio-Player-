package androidx.appcompat.view;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.view.LayoutInflater;
import androidx.annotation.RequiresApi;
import androidx.annotation.StyleRes;
import androidx.appcompat.R;

/* JADX INFO: loaded from: classes.dex */
public class ContextThemeWrapper extends ContextWrapper {
    private static Configuration sEmptyConfig;
    private LayoutInflater mInflater;
    private Configuration mOverrideConfiguration;
    private Resources mResources;
    private Resources.Theme mTheme;
    private int mThemeResource;

    public ContextThemeWrapper() {
        super(null);
    }

    private Resources getResourcesInternal() {
        if (this.mResources != null) goto L14;
        Configuration r3 = this.mOverrideConfiguration;
        if (r3 != null) goto L7;
    L12:
        this.mResources = super.getResources();
        goto L14
    L7:
        if (Build.VERSION.SDK_INT >= 26) goto L9;
    L11:
        this.mResources = createConfigurationContext(this.mOverrideConfiguration).getResources();
        goto L14
    L9:
        if (isEmptyConfiguration(r3) == false) goto L11;
    L14:
        return this.mResources;
    }

    private void initializeTheme() {
        if (this.mTheme != null) goto L5;
        boolean r3 = true;
    L6:
        if (r3 == false) goto L10;
        this.mTheme = getResources().newTheme();
        Resources.Theme r4 = getBaseContext().getTheme();
        if (r4 == null) goto L10;
        this.mTheme.setTo(r4);
    L10:
        onApplyThemeResource(this.mTheme, this.mThemeResource, r3);
        return;
    L5:
        r3 = false;
        goto L6
    }

    @RequiresApi(26)
    private static boolean isEmptyConfiguration(Configuration r3) {
        if (r3 != null) goto L6;
        return true;
    L6:
        if (sEmptyConfig != null) goto L9;
        Configuration r4 = new Configuration();
        r4.fontScale = 0.0f;
        sEmptyConfig = r4;
    L9:
        return r3.equals(sEmptyConfig);
    }

    public void applyOverrideConfiguration(Configuration r3) {
        if (this.mResources != null) goto L11;
        if (this.mOverrideConfiguration != null) goto L9;
        this.mOverrideConfiguration = new Configuration(r3);
        return;
    L9:
        throw new IllegalStateException("Override configuration has already been set");
    L11:
        throw new IllegalStateException("getResources() or getAssets() has already been called");
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context r3) {
        super.attachBaseContext(r3);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return getResources().getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return getResourcesInternal();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String r3) {
        if ("layout_inflater".equals(r3) == false) goto L10;
        if (this.mInflater != null) goto L8;
        this.mInflater = LayoutInflater.from(getBaseContext()).cloneInContext(this);
    L8:
        return this.mInflater;
    L10:
        return getBaseContext().getSystemService(r3);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme r3 = this.mTheme;
        if (r3 == null) goto L6;
        return r3;
    L6:
        if (this.mThemeResource != 0) goto L8;
        this.mThemeResource = R.style.Theme_AppCompat_Light;
    L8:
        initializeTheme();
        return this.mTheme;
    }

    public int getThemeResId() {
        return this.mThemeResource;
    }

    protected void onApplyThemeResource(Resources.Theme r3, int r4, boolean r5) {
        r3.applyStyle(r4, true);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int r3) {
        if (this.mThemeResource == r3) goto L6;
        this.mThemeResource = r3;
        initializeTheme();
        return;
    }

    public ContextThemeWrapper(Context r3, @StyleRes int r4) {
        super(r3);
        this.mThemeResource = r4;
    }

    public ContextThemeWrapper(Context r3, Resources.Theme r4) {
        super(r3);
        this.mTheme = r4;
    }
}
