package com.yalantis.ucrop.task;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.net.Uri;
import android.os.AsyncTask;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.exifinterface.media.ExifInterface;
import com.yalantis.ucrop.callback.BitmapCropCallback;
import com.yalantis.ucrop.model.CropParameters;
import com.yalantis.ucrop.model.ExifInfo;
import com.yalantis.ucrop.model.ImageState;
import com.yalantis.ucrop.util.BitmapLoadUtils;
import com.yalantis.ucrop.util.FileUtils;
import com.yalantis.ucrop.util.ImageHeaderParser;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes6.dex */
public class BitmapCropTask extends AsyncTask<Void, Void, Throwable> {
    private static final String TAG = "BitmapCropTask";
    private int cropOffsetX;
    private int cropOffsetY;
    private final Bitmap.CompressFormat mCompressFormat;
    private final int mCompressQuality;
    private final WeakReference<Context> mContext;
    private final BitmapCropCallback mCropCallback;
    private final RectF mCropRect;
    private int mCroppedImageHeight;
    private int mCroppedImageWidth;
    private float mCurrentAngle;
    private final RectF mCurrentImageRect;
    private float mCurrentScale;
    private final ExifInfo mExifInfo;
    private final String mImageInputPath;
    private final String mImageOutputPath;
    private final int mMaxResultImageSizeX;
    private final int mMaxResultImageSizeY;
    private Bitmap mViewBitmap;

    public BitmapCropTask(@NonNull Context r3, @Nullable Bitmap r4, @NonNull ImageState r5, @NonNull CropParameters r6, @Nullable BitmapCropCallback r7) {
        this.mContext = new WeakReference(r3);
        this.mViewBitmap = r4;
        this.mCropRect = r5.getCropRect();
        this.mCurrentImageRect = r5.getCurrentImageRect();
        this.mCurrentScale = r5.getCurrentScale();
        this.mCurrentAngle = r5.getCurrentAngle();
        this.mMaxResultImageSizeX = r6.getMaxResultImageSizeX();
        this.mMaxResultImageSizeY = r6.getMaxResultImageSizeY();
        this.mCompressFormat = r6.getCompressFormat();
        this.mCompressQuality = r6.getCompressQuality();
        this.mImageInputPath = r6.getImageInputPath();
        this.mImageOutputPath = r6.getImageOutputPath();
        this.mExifInfo = r6.getExifInfo();
        this.mCropCallback = r7;
    }

    private boolean crop() throws IOException {
        if (this.mMaxResultImageSizeX <= 0) goto L15;
        if (this.mMaxResultImageSizeY <= 0) goto L15;
        float r3 = this.mCropRect.width() / this.mCurrentScale;
        float r4 = this.mCropRect.height() / this.mCurrentScale;
        int r5 = this.mMaxResultImageSizeX;
        if (r3 <= r5) goto L9;
    L10:
        float r6 = Math.min(r5 / r3, this.mMaxResultImageSizeY / r4);
        Bitmap r7 = this.mViewBitmap;
        Bitmap r8 = Bitmap.createScaledBitmap(r7, Math.round(r7.getWidth() * r6), Math.round(this.mViewBitmap.getHeight() * r6), false);
        Bitmap r9 = this.mViewBitmap;
        if (r9 == r8) goto L13;
        r9.recycle();
    L13:
        this.mViewBitmap = r8;
        this.mCurrentScale /= r6;
        goto L15
    L9:
        if (r4 > this.mMaxResultImageSizeY) goto L10;
    L15:
        if (this.mCurrentAngle == 0.0f) goto L20;
        Matrix r10 = new Matrix();
        r10.setRotate(this.mCurrentAngle, this.mViewBitmap.getWidth() / 2, this.mViewBitmap.getHeight() / 2);
        Bitmap r11 = this.mViewBitmap;
        Bitmap r12 = Bitmap.createBitmap(r11, 0, 0, r11.getWidth(), this.mViewBitmap.getHeight(), r10, true);
        Bitmap r13 = this.mViewBitmap;
        if (r13 == r12) goto L19;
        r13.recycle();
    L19:
        this.mViewBitmap = r12;
    L20:
        this.cropOffsetX = Math.round((this.mCropRect.left - this.mCurrentImageRect.left) / this.mCurrentScale);
        this.cropOffsetY = Math.round((this.mCropRect.top - this.mCurrentImageRect.top) / this.mCurrentScale);
        this.mCroppedImageWidth = Math.round(this.mCropRect.width() / this.mCurrentScale);
        int r14 = Math.round(this.mCropRect.height() / this.mCurrentScale);
        this.mCroppedImageHeight = r14;
        boolean r15 = shouldCrop(this.mCroppedImageWidth, r14);
        Log.i(TAG, "Should crop: " + r15);
        if (r15 == false) goto L27;
        ExifInterface r16 = new ExifInterface(this.mImageInputPath);
        saveImage(Bitmap.createBitmap(this.mViewBitmap, this.cropOffsetX, this.cropOffsetY, this.mCroppedImageWidth, this.mCroppedImageHeight));
        if (this.mCompressFormat.equals(Bitmap.CompressFormat.JPEG) == false) goto L29;
        ImageHeaderParser.copyExif(r16, this.mCroppedImageWidth, this.mCroppedImageHeight, this.mImageOutputPath);
        return true;
    L29:
        return true;
    L27:
        FileUtils.copyFile(this.mImageInputPath, this.mImageOutputPath);
        return false;
    }

    private void saveImage(@NonNull Bitmap r5) throws FileNotFoundException {
        Context r3 = this.mContext.get();
        if (r3 != null) goto L5;
        return;
    L5:
        OutputStream r4 = null;
        r4 = r3.getContentResolver().openOutputStream(Uri.fromFile(new File(this.mImageOutputPath)));     // Catch: Throwable -> L9
        r5.compress(this.mCompressFormat, this.mCompressQuality, r4);     // Catch: Throwable -> L9
        r5.recycle();     // Catch: Throwable -> L9
        BitmapLoadUtils.close(r4);
        return;
    L9:
        th = move-exception;
        BitmapLoadUtils.close(r4);
        throw th;
    }

    private boolean shouldCrop(int r3, int r4) {
        int r5 = Math.round(Math.max(r3, r4) / 1000.0f) + 1;
        if (this.mMaxResultImageSizeX > 0) goto L5;
    L6:
        float r6 = r5;
        if (Math.abs(this.mCropRect.left - this.mCurrentImageRect.left) <= r6) goto L9;
    L19:
        return true;
    L9:
        if (Math.abs(this.mCropRect.top - this.mCurrentImageRect.top) > r6) goto L19;
        if (Math.abs(this.mCropRect.bottom - this.mCurrentImageRect.bottom) > r6) goto L19;
        if (Math.abs(this.mCropRect.right - this.mCurrentImageRect.right) > r6) goto L19;
        if (this.mCurrentAngle != 0.0f) goto L19;
        return false;
    L5:
        if (this.mMaxResultImageSizeY > 0) goto L19;
        goto L6
    }

    @Override // android.os.AsyncTask
    @Nullable
    protected /* bridge */ /* synthetic */ Throwable doInBackground(Void[] r3) {
        return doInBackground2(r3);
    }

    @Override // android.os.AsyncTask
    protected /* bridge */ /* synthetic */ void onPostExecute(@Nullable Throwable r3) {
        onPostExecute2(r3);
    }

    @Nullable
    /* JADX INFO: renamed from: doInBackground, reason: avoid collision after fix types in other method */
    protected Throwable doInBackground2(Void... r3) {
        Bitmap r4 = this.mViewBitmap;
        if (r4 != null) goto L7;
        return new NullPointerException("ViewBitmap is null");
    L7:
        if (r4.isRecycled() == false) goto L11;
        return new NullPointerException("ViewBitmap is recycled");
    L11:
        if (this.mCurrentImageRect.isEmpty() == true) goto L13;
        crop();     // Catch: Throwable -> L16
        this.mViewBitmap = null;     // Catch: Throwable -> L16
        return null;
    L16:
        th = move-exception;
        return th;
    L13:
        return new NullPointerException("CurrentImageRect is empty");
    }

    /* JADX INFO: renamed from: onPostExecute, reason: avoid collision after fix types in other method */
    protected void onPostExecute2(@Nullable Throwable r8) {
        BitmapCropCallback r3 = this.mCropCallback;
        if (r3 == null) goto L9;
        if (r8 != null) goto L7;
        Uri r4 = Uri.fromFile(new File(this.mImageOutputPath));
        this.mCropCallback.onBitmapCropped(r4, this.cropOffsetX, this.cropOffsetY, this.mCroppedImageWidth, this.mCroppedImageHeight);
        return;
    L7:
        r3.onCropFailure(r8);
        return;
    }
}
