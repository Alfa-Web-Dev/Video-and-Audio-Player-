package com.google.android.play.core.splitinstall.internal;

import android.content.res.AssetManager;
import androidx.media3.muxer.MuxerUtil;
import java.io.File;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes4.dex */
public final class zzal {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.play.core.splitcompat.zza f34714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private XmlPullParser f34715b;

    public zzal(com.google.android.play.core.splitcompat.zza r3) {
        this.f34714a = r3;
    }

    public final long a() {
        if (this.f34715b == null) goto L31;
    L4:
        int r3 = this.f34715b.next();
        if (r3 == 2) goto L10;
        if (r3 != 1) goto L4;
    L29:
        throw new XmlPullParserException("Couldn't find manifest entry at top-level.");
    L10:
        if (this.f34715b.getName().equals("manifest") == false) goto L29;
        String r4 = this.f34715b.getAttributeValue("http://schemas.android.com/apk/res/android", "versionCode");
        String r5 = this.f34715b.getAttributeValue("http://schemas.android.com/apk/res/android", "versionCodeMajor");
        if (r4 == null) goto L27;
        int r6 = Integer.parseInt(r4);     // Catch: NumberFormatException -> L23
        if (r5 == null) goto L16;
        return (((long) Integer.parseInt(r5)) << 32) | (r6 & MuxerUtil.UNSIGNED_INT_MAX_VALUE);
    L20:
        e = move-exception;
        throw new XmlPullParserException(String.format("Couldn't parse versionCodeMajor to int: %s", new Object[]{e.getMessage()}));
    L16:
        return r6;
    L23:
        e = move-exception;
        throw new XmlPullParserException(String.format("Couldn't parse versionCode to int: %s", new Object[]{e.getMessage()}));
    L27:
        throw new XmlPullParserException("Manifest entry doesn't contain 'versionCode' attribute.");
    L31:
        throw new XmlPullParserException("Manifest file needs to be loaded before parsing.");
    }

    public final void b(AssetManager r3, File r4) {
        this.f34715b = r3.openXmlResourceParser(com.google.android.play.core.splitcompat.zza.b(r3, r4), "AndroidManifest.xml");
    }
}
