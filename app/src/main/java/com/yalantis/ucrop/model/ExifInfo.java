package com.yalantis.ucrop.model;

/* JADX INFO: loaded from: classes6.dex */
public class ExifInfo {
    private int mExifDegrees;
    private int mExifOrientation;
    private int mExifTranslation;

    public ExifInfo(int r3, int r4, int r5) {
        this.mExifOrientation = r3;
        this.mExifDegrees = r4;
        this.mExifTranslation = r5;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L19:
        return false;
    L8:
        if (getClass() != r5.getClass()) goto L19;
        ExifInfo r6 = (ExifInfo) r5;
        if (this.mExifOrientation == r6.mExifOrientation) goto L14;
        return false;
    L14:
        if (this.mExifDegrees == r6.mExifDegrees) goto L17;
        return false;
    L17:
        if (this.mExifTranslation != r6.mExifTranslation) goto L19;
        return true;
    }

    public int getExifDegrees() {
        return this.mExifDegrees;
    }

    public int getExifOrientation() {
        return this.mExifOrientation;
    }

    public int getExifTranslation() {
        return this.mExifTranslation;
    }

    public int hashCode() {
        return (((this.mExifOrientation * 31) + this.mExifDegrees) * 31) + this.mExifTranslation;
    }

    public void setExifDegrees(int r3) {
        this.mExifDegrees = r3;
    }

    public void setExifOrientation(int r3) {
        this.mExifOrientation = r3;
    }

    public void setExifTranslation(int r3) {
        this.mExifTranslation = r3;
    }
}
