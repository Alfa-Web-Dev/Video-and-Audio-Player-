package com.yalantis.ucrop.model;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes6.dex */
public class CropParameters {
    private Bitmap.CompressFormat mCompressFormat;
    private int mCompressQuality;
    private ExifInfo mExifInfo;
    private String mImageInputPath;
    private String mImageOutputPath;
    private int mMaxResultImageSizeX;
    private int mMaxResultImageSizeY;

    public CropParameters(int r3, int r4, Bitmap.CompressFormat r5, int r6, String r7, String r8, ExifInfo r9) {
        this.mMaxResultImageSizeX = r3;
        this.mMaxResultImageSizeY = r4;
        this.mCompressFormat = r5;
        this.mCompressQuality = r6;
        this.mImageInputPath = r7;
        this.mImageOutputPath = r8;
        this.mExifInfo = r9;
    }

    public Bitmap.CompressFormat getCompressFormat() {
        return this.mCompressFormat;
    }

    public int getCompressQuality() {
        return this.mCompressQuality;
    }

    public ExifInfo getExifInfo() {
        return this.mExifInfo;
    }

    public String getImageInputPath() {
        return this.mImageInputPath;
    }

    public String getImageOutputPath() {
        return this.mImageOutputPath;
    }

    public int getMaxResultImageSizeX() {
        return this.mMaxResultImageSizeX;
    }

    public int getMaxResultImageSizeY() {
        return this.mMaxResultImageSizeY;
    }
}
