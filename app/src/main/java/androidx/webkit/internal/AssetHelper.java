package androidx.webkit.internal;

import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPInputStream;

/* JADX INFO: loaded from: classes2.dex */
public class AssetHelper {
    public static final String DEFAULT_MIME_TYPE = "text/plain";
    private final Context mContext;

    public AssetHelper(Context r3) {
        this.mContext = r3;
    }

    public static String getCanonicalDirPath(File r3) throws IOException {
        String r4 = r3.getCanonicalPath();
        String r5 = File.separator;
        if (r4.endsWith(r5) == false) goto L5;
        return r4;
    L5:
        return r4 + r5;
    }

    public static File getCanonicalFileIfChild(File r3, String r4) throws IOException {
        String r5 = getCanonicalDirPath(r3);
        String r6 = new File(r3, r4).getCanonicalPath();
        if (r6.startsWith(r5) == true) goto L5;
        return null;
    L5:
        return new File(r6);
    }

    public static File getDataDir(Context r3) {
        return r3.getDataDir();
    }

    private int getFieldId(String r3, String r4) {
        String r5 = this.mContext.getPackageName();
        return this.mContext.getResources().getIdentifier(r4, r3, r5);
    }

    private int getValueType(int r4) {
        TypedValue r3 = new TypedValue();
        this.mContext.getResources().getValue(r4, r3, true);
        return r3.type;
    }

    public static String guessMimeType(String r3) {
        String r4 = MimeUtil.getMimeFromFileName(r3);
        if (r4 != null) goto L6;
        return "text/plain";
    L6:
        return r4;
    }

    private static InputStream handleSvgzStream(String r3, InputStream r4) throws IOException {
        if (r3.endsWith(".svgz") == true) goto L5;
        return r4;
    L5:
        return new GZIPInputStream(r4);
    }

    public static InputStream openFile(File r3) throws FileNotFoundException, IOException {
        FileInputStream r4 = new FileInputStream(r3);
        return handleSvgzStream(r3.getPath(), r4);
    }

    private static String removeLeadingSlash(String r3) {
        if (r3.length() > 1) goto L5;
        return r3;
    L5:
        if (r3.charAt(0) == '/') goto L7;
        return r3;
    L7:
        return r3.substring(1);
    }

    public InputStream openAsset(String r3) throws IOException {
        String r4 = removeLeadingSlash(r3);
        return handleSvgzStream(r4, this.mContext.getAssets().open(r4, 2));
    }

    public InputStream openResource(String r6) throws Resources.NotFoundException, IOException {
        String r7 = removeLeadingSlash(r6);
        String[] r3 = r7.split("/", -1);
        if (r3.length != 2) goto L14;
        String r4 = r3[0];
        String r5 = r3[1];
        int r8 = r5.lastIndexOf(46);
        if (r8 == (-1)) goto L7;
        r5 = r5.substring(0, r8);
    L7:
        int r9 = getFieldId(r4, r5);
        int r10 = getValueType(r9);
        if (r10 != 3) goto L12;
        return handleSvgzStream(r7, this.mContext.getResources().openRawResource(r9));
    L12:
        throw new IOException(String.format("Expected %s resource to be of TYPE_STRING but was %d", new Object[]{r7, Integer.valueOf(r10)}));
    L14:
        throw new IllegalArgumentException("Incorrect resource path: " + r7);
    }
}
