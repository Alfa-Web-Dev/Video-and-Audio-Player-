package androidx.appcompat.widget;

import android.content.res.AssetFileDescriptor;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Movie;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import androidx.annotation.RequiresApi;
import androidx.core.content.res.ResourcesCompat;
import java.io.IOException;
import java.io.InputStream;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
class ResourcesWrapper extends Resources {
    private final Resources mResources;

    public ResourcesWrapper(Resources r4) {
        super(r4.getAssets(), r4.getDisplayMetrics(), r4.getConfiguration());
        this.mResources = r4;
    }

    @Override // android.content.res.Resources
    public XmlResourceParser getAnimation(int r3) throws Resources.NotFoundException {
        return this.mResources.getAnimation(r3);
    }

    @Override // android.content.res.Resources
    public boolean getBoolean(int r3) throws Resources.NotFoundException {
        return this.mResources.getBoolean(r3);
    }

    @Override // android.content.res.Resources
    public int getColor(int r3) throws Resources.NotFoundException {
        return this.mResources.getColor(r3);
    }

    @Override // android.content.res.Resources
    public ColorStateList getColorStateList(int r3) throws Resources.NotFoundException {
        return this.mResources.getColorStateList(r3);
    }

    @Override // android.content.res.Resources
    public Configuration getConfiguration() {
        return this.mResources.getConfiguration();
    }

    @Override // android.content.res.Resources
    public float getDimension(int r3) throws Resources.NotFoundException {
        return this.mResources.getDimension(r3);
    }

    @Override // android.content.res.Resources
    public int getDimensionPixelOffset(int r3) throws Resources.NotFoundException {
        return this.mResources.getDimensionPixelOffset(r3);
    }

    @Override // android.content.res.Resources
    public int getDimensionPixelSize(int r3) throws Resources.NotFoundException {
        return this.mResources.getDimensionPixelSize(r3);
    }

    @Override // android.content.res.Resources
    public DisplayMetrics getDisplayMetrics() {
        return this.mResources.getDisplayMetrics();
    }

    @Override // android.content.res.Resources
    public Drawable getDrawable(int r3) throws Resources.NotFoundException {
        return this.mResources.getDrawable(r3);
    }

    final Drawable getDrawableCanonical(int r3) throws Resources.NotFoundException {
        return super.getDrawable(r3);
    }

    @Override // android.content.res.Resources
    public Drawable getDrawableForDensity(int r3, int r4) throws Resources.NotFoundException {
        return ResourcesCompat.getDrawableForDensity(this.mResources, r3, r4, null);
    }

    @Override // android.content.res.Resources
    public float getFraction(int r3, int r4, int r5) {
        return this.mResources.getFraction(r3, r4, r5);
    }

    @Override // android.content.res.Resources
    public int getIdentifier(String r3, String r4, String r5) {
        return this.mResources.getIdentifier(r3, r4, r5);
    }

    @Override // android.content.res.Resources
    public int[] getIntArray(int r3) throws Resources.NotFoundException {
        return this.mResources.getIntArray(r3);
    }

    @Override // android.content.res.Resources
    public int getInteger(int r3) throws Resources.NotFoundException {
        return this.mResources.getInteger(r3);
    }

    @Override // android.content.res.Resources
    public XmlResourceParser getLayout(int r3) throws Resources.NotFoundException {
        return this.mResources.getLayout(r3);
    }

    @Override // android.content.res.Resources
    public Movie getMovie(int r3) throws Resources.NotFoundException {
        return this.mResources.getMovie(r3);
    }

    @Override // android.content.res.Resources
    public String getQuantityString(int r3, int r4, Object... r5) throws Resources.NotFoundException {
        return this.mResources.getQuantityString(r3, r4, r5);
    }

    @Override // android.content.res.Resources
    public CharSequence getQuantityText(int r3, int r4) throws Resources.NotFoundException {
        return this.mResources.getQuantityText(r3, r4);
    }

    @Override // android.content.res.Resources
    public String getResourceEntryName(int r3) throws Resources.NotFoundException {
        return this.mResources.getResourceEntryName(r3);
    }

    @Override // android.content.res.Resources
    public String getResourceName(int r3) throws Resources.NotFoundException {
        return this.mResources.getResourceName(r3);
    }

    @Override // android.content.res.Resources
    public String getResourcePackageName(int r3) throws Resources.NotFoundException {
        return this.mResources.getResourcePackageName(r3);
    }

    @Override // android.content.res.Resources
    public String getResourceTypeName(int r3) throws Resources.NotFoundException {
        return this.mResources.getResourceTypeName(r3);
    }

    @Override // android.content.res.Resources
    public String getString(int r3) throws Resources.NotFoundException {
        return this.mResources.getString(r3);
    }

    @Override // android.content.res.Resources
    public String[] getStringArray(int r3) throws Resources.NotFoundException {
        return this.mResources.getStringArray(r3);
    }

    @Override // android.content.res.Resources
    public CharSequence getText(int r3) throws Resources.NotFoundException {
        return this.mResources.getText(r3);
    }

    @Override // android.content.res.Resources
    public CharSequence[] getTextArray(int r3) throws Resources.NotFoundException {
        return this.mResources.getTextArray(r3);
    }

    @Override // android.content.res.Resources
    public void getValue(int r3, TypedValue r4, boolean r5) throws Resources.NotFoundException {
        this.mResources.getValue(r3, r4, r5);
    }

    @Override // android.content.res.Resources
    public void getValueForDensity(int r3, int r4, TypedValue r5, boolean r6) throws Resources.NotFoundException {
        this.mResources.getValueForDensity(r3, r4, r5, r6);
    }

    @Override // android.content.res.Resources
    public XmlResourceParser getXml(int r3) throws Resources.NotFoundException {
        return this.mResources.getXml(r3);
    }

    @Override // android.content.res.Resources
    public TypedArray obtainAttributes(AttributeSet r3, int[] r4) {
        return this.mResources.obtainAttributes(r3, r4);
    }

    @Override // android.content.res.Resources
    public TypedArray obtainTypedArray(int r3) throws Resources.NotFoundException {
        return this.mResources.obtainTypedArray(r3);
    }

    @Override // android.content.res.Resources
    public InputStream openRawResource(int r3) throws Resources.NotFoundException {
        return this.mResources.openRawResource(r3);
    }

    @Override // android.content.res.Resources
    public AssetFileDescriptor openRawResourceFd(int r3) throws Resources.NotFoundException {
        return this.mResources.openRawResourceFd(r3);
    }

    @Override // android.content.res.Resources
    public void parseBundleExtra(String r3, AttributeSet r4, Bundle r5) throws XmlPullParserException {
        this.mResources.parseBundleExtra(r3, r4, r5);
    }

    @Override // android.content.res.Resources
    public void parseBundleExtras(XmlResourceParser r3, Bundle r4) throws XmlPullParserException, IOException {
        this.mResources.parseBundleExtras(r3, r4);
    }

    @Override // android.content.res.Resources
    public void updateConfiguration(Configuration r3, DisplayMetrics r4) {
        super.updateConfiguration(r3, r4);
        Resources r5 = this.mResources;
        if (r5 == null) goto L6;
        r5.updateConfiguration(r3, r4);
        return;
    }

    @Override // android.content.res.Resources
    @RequiresApi(21)
    public Drawable getDrawable(int r3, Resources.Theme r4) throws Resources.NotFoundException {
        return ResourcesCompat.getDrawable(this.mResources, r3, r4);
    }

    @Override // android.content.res.Resources
    @RequiresApi(21)
    public Drawable getDrawableForDensity(int r3, int r4, Resources.Theme r5) {
        return ResourcesCompat.getDrawableForDensity(this.mResources, r3, r4, r5);
    }

    @Override // android.content.res.Resources
    public String getQuantityString(int r3, int r4) throws Resources.NotFoundException {
        return this.mResources.getQuantityString(r3, r4);
    }

    @Override // android.content.res.Resources
    public String getString(int r3, Object... r4) throws Resources.NotFoundException {
        return this.mResources.getString(r3, r4);
    }

    @Override // android.content.res.Resources
    public CharSequence getText(int r3, CharSequence r4) {
        return this.mResources.getText(r3, r4);
    }

    @Override // android.content.res.Resources
    public void getValue(String r3, TypedValue r4, boolean r5) throws Resources.NotFoundException {
        this.mResources.getValue(r3, r4, r5);
    }

    @Override // android.content.res.Resources
    public InputStream openRawResource(int r3, TypedValue r4) throws Resources.NotFoundException {
        return this.mResources.openRawResource(r3, r4);
    }
}
