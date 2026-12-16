package androidx.print;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.print.PageRange;
import android.print.PrintAttributes;
import android.print.PrintDocumentAdapter;
import android.print.PrintDocumentInfo;
import android.print.PrintManager;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class PrintHelper {

    @SuppressLint({"InlinedApi"})
    public static final int COLOR_MODE_COLOR = 2;

    @SuppressLint({"InlinedApi"})
    public static final int COLOR_MODE_MONOCHROME = 1;
    static final boolean IS_MIN_MARGINS_HANDLING_CORRECT = false;
    private static final String LOG_TAG = "PrintHelper";
    private static final int MAX_PRINT_SIZE = 3500;
    public static final int ORIENTATION_LANDSCAPE = 1;
    public static final int ORIENTATION_PORTRAIT = 2;
    static final boolean PRINT_ACTIVITY_RESPECTS_ORIENTATION = false;
    public static final int SCALE_MODE_FILL = 2;
    public static final int SCALE_MODE_FIT = 1;
    int mColorMode;
    final Context mContext;
    BitmapFactory.Options mDecodeOptions;
    final Object mLock;
    int mOrientation;
    int mScaleMode;

    public interface OnPrintFinishCallback {
        void onFinish();
    }

    @RequiresApi(19)
    private class PrintBitmapAdapter extends PrintDocumentAdapter {
        private PrintAttributes mAttributes;
        private final Bitmap mBitmap;
        private final OnPrintFinishCallback mCallback;
        private final int mFittingMode;
        private final String mJobName;
        final /* synthetic */ PrintHelper this$0;

        PrintBitmapAdapter(PrintHelper r3, String r4, int r5, Bitmap r6, OnPrintFinishCallback r7) {
            this.this$0 = r3;
            this.mJobName = r4;
            this.mFittingMode = r5;
            this.mBitmap = r6;
            this.mCallback = r7;
        }

        @Override // android.print.PrintDocumentAdapter
        public void onFinish() {
            OnPrintFinishCallback r3 = this.mCallback;
            if (r3 == null) goto L6;
            r3.onFinish();
            return;
        }

        @Override // android.print.PrintDocumentAdapter
        public void onLayout(PrintAttributes r3, PrintAttributes r4, CancellationSignal r5, PrintDocumentAdapter.LayoutResultCallback r6, Bundle r7) {
            this.mAttributes = r4;
            r6.onLayoutFinished(new PrintDocumentInfo.Builder(this.mJobName).setContentType(1).setPageCount(1).build(), !r4.equals(r3));
        }

        @Override // android.print.PrintDocumentAdapter
        public void onWrite(PageRange[] r8, ParcelFileDescriptor r9, CancellationSignal r10, PrintDocumentAdapter.WriteResultCallback r11) {
            this.this$0.writeBitmap(this.mAttributes, this.mFittingMode, this.mBitmap, r9, r10, r11);
        }
    }

    @RequiresApi(19)
    private class PrintUriAdapter extends PrintDocumentAdapter {
        PrintAttributes mAttributes;
        Bitmap mBitmap;
        final OnPrintFinishCallback mCallback;
        final int mFittingMode;
        final Uri mImageFile;
        final String mJobName;
        AsyncTask<Uri, Boolean, Bitmap> mLoadBitmap;
        final /* synthetic */ PrintHelper this$0;

        PrintUriAdapter(PrintHelper r3, String r4, Uri r5, OnPrintFinishCallback r6, int r7) {
            this.this$0 = r3;
            this.mJobName = r4;
            this.mImageFile = r5;
            this.mCallback = r6;
            this.mFittingMode = r7;
            this.mBitmap = null;
        }

        void cancelLoad() {
            Object r3 = this.this$0.mLock;
            monitor-enter(r3);
            PrintHelper r4 = this.this$0;     // Catch: Throwable -> L7
            if (r4.mDecodeOptions == null) goto L9;
            r4.mDecodeOptions = null;     // Catch: Throwable -> L7
        L9:
            monitor-exit(r3);     // Catch: Throwable -> L7
            return;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // android.print.PrintDocumentAdapter
        public void onFinish() {
            super.onFinish();
            cancelLoad();
            AsyncTask<Uri, Boolean, Bitmap> r3 = this.mLoadBitmap;
            if (r3 == null) goto L5;
            r3.cancel(true);
        L5:
            OnPrintFinishCallback r4 = this.mCallback;
            if (r4 == null) goto L8;
            r4.onFinish();
        L8:
            Bitmap r5 = this.mBitmap;
            if (r5 == null) goto L12;
            r5.recycle();
            this.mBitmap = null;
            return;
        }

        @Override // android.print.PrintDocumentAdapter
        public void onLayout(final PrintAttributes r7, final PrintAttributes r8, final CancellationSignal r9, final PrintDocumentAdapter.LayoutResultCallback r10, Bundle r11) {
            monitor-enter(this);
            this.mAttributes = r8;     // Catch: Throwable -> L15
            monitor-exit(this);     // Catch: Throwable -> L15
            if (r9.isCanceled() == false) goto L10;
            r10.onLayoutCancelled();
            return;
        L10:
            if (this.mBitmap == null) goto L13;
            r10.onLayoutFinished(new PrintDocumentInfo.Builder(this.mJobName).setContentType(1).setPageCount(1).build(), !r8.equals(r7));
            return;
        L13:
            this.mLoadBitmap = new AnonymousClass1(this, r9, r8, r7, r10).execute(new Uri[0]);
            return;
        L15:
            th = th;
        L24:
            throw th;
        L20:
            th = th;
            goto L24
        }

        @Override // android.print.PrintDocumentAdapter
        public void onWrite(PageRange[] r8, ParcelFileDescriptor r9, CancellationSignal r10, PrintDocumentAdapter.WriteResultCallback r11) {
            this.this$0.writeBitmap(this.mAttributes, this.mFittingMode, this.mBitmap, r9, r10, r11);
        }
    }

    static {
        PRINT_ACTIVITY_RESPECTS_ORIENTATION = true;
        IS_MIN_MARGINS_HANDLING_CORRECT = true;
    }

    public PrintHelper(@NonNull Context r3) {
        this.mDecodeOptions = null;
        this.mLock = new Object();
        this.mScaleMode = 2;
        this.mColorMode = 2;
        this.mOrientation = 1;
        this.mContext = r3;
    }

    static Bitmap convertBitmapForColorMode(Bitmap r5, int r6) {
        if (r6 == 1) goto L5;
        return r5;
    L5:
        Bitmap r7 = Bitmap.createBitmap(r5.getWidth(), r5.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas r3 = new Canvas(r7);
        Paint r4 = new Paint();
        ColorMatrix r8 = new ColorMatrix();
        r8.setSaturation(0.0f);
        r4.setColorFilter(new ColorMatrixColorFilter(r8));
        r3.drawBitmap(r5, 0.0f, 0.0f, r4);
        r3.setBitmap(null);
        return r7;
    }

    @RequiresApi(19)
    private static PrintAttributes.Builder copyAttributes(PrintAttributes r3) {
        PrintAttributes.Builder r4 = new PrintAttributes.Builder().setMediaSize(r3.getMediaSize()).setResolution(r3.getResolution()).setMinMargins(r3.getMinMargins());
        if (r3.getColorMode() == 0) goto L6;
        r4.setColorMode(r3.getColorMode());
    L6:
        if (r3.getDuplexMode() == 0) goto L8;
        r4.setDuplexMode(r3.getDuplexMode());
    L8:
        return r4;
    }

    static Matrix getMatrix(int r3, int r4, RectF r5, int r6) {
        Matrix r7 = new Matrix();
        float r8 = r3;
        float r9 = r5.width() / r8;
        if (r6 != 2) goto L5;
        float r10 = Math.max(r9, r5.height() / r4);
    L6:
        r7.postScale(r10, r10);
        r7.postTranslate((r5.width() - (r8 * r10)) / 2.0f, (r5.height() - (r4 * r10)) / 2.0f);
        return r7;
    L5:
        r10 = Math.min(r9, r5.height() / r4);
        goto L6
    }

    static boolean isPortrait(Bitmap r3) {
        if (r3.getWidth() > r3.getHeight()) goto L6;
        return true;
    L6:
        return false;
    }

    private Bitmap loadBitmap(Uri r5, BitmapFactory.Options r6) throws FileNotFoundException {
        if (r5 == null) goto L25;
        Context r3 = this.mContext;
        if (r3 == null) goto L25;
        InputStream r4 = null;
        InputStream r7 = r3.getContentResolver().openInputStream(r5);     // Catch: Throwable -> L17
        Bitmap r8 = BitmapFactory.decodeStream(r7, null, r6);     // Catch: Throwable -> L15
        if (r7 != null) goto L30;
    L14:
        return r8;
    L30:
        r7.close();     // Catch: IOException -> L12
        return r8;
    L12:
        e = move-exception;
        Log.w(LOG_TAG, "close fail ", e);
    L15:
        th = th;
        r4 = r7;
    L18:
        if (r4 != null) goto L32;
    L23:
        throw th;
    L32:
        r4.close();     // Catch: IOException -> L21
    L21:
        e = move-exception;
        Log.w(LOG_TAG, "close fail ", e);
    L17:
        th = th;
    L25:
        throw new IllegalArgumentException("bad argument to loadBitmap");
    }

    public static boolean systemSupportsPrint() {
        return true;
    }

    public int getColorMode() {
        return this.mColorMode;
    }

    public int getOrientation() {
        int r3 = this.mOrientation;
        if (r3 != 0) goto L6;
        return 1;
    L6:
        return r3;
    }

    public int getScaleMode() {
        return this.mScaleMode;
    }

    Bitmap loadConstrainedBitmap(Uri r8) throws FileNotFoundException {
        if (r8 == null) goto L44;
        if (this.mContext == null) goto L44;
        BitmapFactory.Options r3 = new BitmapFactory.Options();
        r3.inJustDecodeBounds = true;
        loadBitmap(r8, r3);
        int r4 = r3.outWidth;
        int r5 = r3.outHeight;
        if (r4 <= 0) goto L42;
        if (r5 <= 0) goto L42;
        int r6 = Math.max(r4, r5);
        int r7 = 1;
    L11:
        if (r6 <= MAX_PRINT_SIZE) goto L13;
        r6 = r6 >>> 1;
        r7 = r7 << 1;
        goto L11
    L13:
        if (r7 <= 0) goto L42;
        if ((Math.min(r4, r5) / r7) <= 0) goto L42;
        Object r9 = this.mLock;
        monitor-enter(r9);
        BitmapFactory.Options r10 = new BitmapFactory.Options();     // Catch: Throwable -> L39
        this.mDecodeOptions = r10;     // Catch: Throwable -> L39
        r10.inMutable = true;     // Catch: Throwable -> L39
        r10.inSampleSize = r7;     // Catch: Throwable -> L39
        monitor-exit(r9);     // Catch: Throwable -> L39
        Bitmap r11 = loadBitmap(r8, r10);     // Catch: Throwable -> L30
        Object r12 = this.mLock;
        monitor-enter(r12);
        this.mDecodeOptions = null;     // Catch: Throwable -> L27
        monitor-exit(r12);     // Catch: Throwable -> L27
        return r11;
    L27:
        th = move-exception;
        throw th;
    L30:
        th = move-exception;
        monitor-enter(this.mLock);
        this.mDecodeOptions = null;     // Catch: Throwable -> L36
        throw th;
    L36:
        th = move-exception;
        throw th;
    L39:
        th = move-exception;
        throw th;
    L42:
        return null;
    L44:
        throw new IllegalArgumentException("bad argument to getScaledBitmap");
    }

    public void printBitmap(@NonNull String r3, @NonNull Bitmap r4) {
        printBitmap(r3, r4, null);
    }

    public void setColorMode(int r3) {
        this.mColorMode = r3;
    }

    public void setOrientation(int r3) {
        this.mOrientation = r3;
    }

    public void setScaleMode(int r3) {
        this.mScaleMode = r3;
    }

    @RequiresApi(19)
    void writeBitmap(final PrintAttributes r12, final int r13, final Bitmap r14, final ParcelFileDescriptor r15, final CancellationSignal r16, final PrintDocumentAdapter.WriteResultCallback r17) {
        if (IS_MIN_MARGINS_HANDLING_CORRECT == false) goto L5;
        final PrintAttributes r5 = r12;
    L6:
        new AnonymousClass1(this, r16, r5, r14, r12, r13, r15, r17).execute(new Void[0]);
        return;
    L5:
        r5 = copyAttributes(r12).setMinMargins(new PrintAttributes.Margins(0, 0, 0, 0)).build();
        goto L6
    }

    public void printBitmap(@NonNull String r9, @NonNull Bitmap r10, @Nullable OnPrintFinishCallback r11) {
        if (r10 != null) goto L4;
        return;
    L4:
        PrintManager r3 = (PrintManager) this.mContext.getSystemService("print");
        if (isPortrait(r10) == false) goto L7;
        PrintAttributes.MediaSize r4 = PrintAttributes.MediaSize.UNKNOWN_PORTRAIT;
    L8:
        PrintAttributes r5 = new PrintAttributes.Builder().setMediaSize(r4).setColorMode(this.mColorMode).build();
        r3.print(r9, new PrintBitmapAdapter(this, r9, this.mScaleMode, r10, r11), r5);
        return;
    L7:
        r4 = PrintAttributes.MediaSize.UNKNOWN_LANDSCAPE;
        goto L8
    }

    public void printBitmap(@NonNull String r3, @NonNull Uri r4) throws FileNotFoundException {
        printBitmap(r3, r4, null);
    }

    public void printBitmap(@NonNull String r7, @NonNull Uri r8, @Nullable OnPrintFinishCallback r9) throws FileNotFoundException {
        PrintUriAdapter r3 = new PrintUriAdapter(this, r7, r8, r9, this.mScaleMode);
        PrintManager r10 = (PrintManager) this.mContext.getSystemService("print");
        PrintAttributes.Builder r11 = new PrintAttributes.Builder();
        r11.setColorMode(this.mColorMode);
        int r12 = this.mOrientation;
        if (r12 == 1) goto L9;
        if (r12 == 0) goto L9;
        if (r12 != 2) goto L10;
        r11.setMediaSize(PrintAttributes.MediaSize.UNKNOWN_PORTRAIT);
    L10:
        r10.print(r7, r3, r11.build());
        return;
    L9:
        r11.setMediaSize(PrintAttributes.MediaSize.UNKNOWN_LANDSCAPE);
        goto L10
    }
}
