package androidx.core.view.accessibility;

import android.annotation.SuppressLint;
import android.os.Parcelable;
import android.view.View;
import android.view.accessibility.AccessibilityRecord;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.ReplaceWith;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class AccessibilityRecordCompat {
    private final AccessibilityRecord mRecord;

    @Deprecated
    public AccessibilityRecordCompat(Object r3) {
        this.mRecord = (AccessibilityRecord) r3;
    }

    @Deprecated
    public static AccessibilityRecordCompat obtain(AccessibilityRecordCompat r3) {
        return new AccessibilityRecordCompat(AccessibilityRecord.obtain(r3.mRecord));
    }

    @Deprecated
    public boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof AccessibilityRecordCompat) == true) goto L8;
        return false;
    L8:
        AccessibilityRecordCompat r5 = (AccessibilityRecordCompat) r4;
        AccessibilityRecord r3 = this.mRecord;
        if (r3 != null) goto L15;
        if (r5.mRecord != null) goto L13;
        return true;
    L13:
        return false;
    L15:
        return r3.equals(r5.mRecord);
    }

    @Deprecated
    public int getAddedCount() {
        return this.mRecord.getAddedCount();
    }

    @Deprecated
    public CharSequence getBeforeText() {
        return this.mRecord.getBeforeText();
    }

    @Deprecated
    public CharSequence getClassName() {
        return this.mRecord.getClassName();
    }

    @Deprecated
    public CharSequence getContentDescription() {
        return this.mRecord.getContentDescription();
    }

    @Deprecated
    public int getCurrentItemIndex() {
        return this.mRecord.getCurrentItemIndex();
    }

    @Deprecated
    public int getFromIndex() {
        return this.mRecord.getFromIndex();
    }

    @Deprecated
    public Object getImpl() {
        return this.mRecord;
    }

    @Deprecated
    public int getItemCount() {
        return this.mRecord.getItemCount();
    }

    @Deprecated
    public int getMaxScrollX() {
        return getMaxScrollX(this.mRecord);
    }

    @Deprecated
    public int getMaxScrollY() {
        return getMaxScrollY(this.mRecord);
    }

    @Deprecated
    public Parcelable getParcelableData() {
        return this.mRecord.getParcelableData();
    }

    @Deprecated
    public int getRemovedCount() {
        return this.mRecord.getRemovedCount();
    }

    @Deprecated
    public int getScrollX() {
        return this.mRecord.getScrollX();
    }

    @Deprecated
    public int getScrollY() {
        return this.mRecord.getScrollY();
    }

    @SuppressLint({"KotlinPropertyAccess"})
    @Deprecated
    public AccessibilityNodeInfoCompat getSource() {
        return AccessibilityNodeInfoCompat.wrapNonNullInstance(this.mRecord.getSource());
    }

    @Deprecated
    public List<CharSequence> getText() {
        return this.mRecord.getText();
    }

    @Deprecated
    public int getToIndex() {
        return this.mRecord.getToIndex();
    }

    @Deprecated
    public int getWindowId() {
        return this.mRecord.getWindowId();
    }

    @Deprecated
    public int hashCode() {
        AccessibilityRecord r3 = this.mRecord;
        if (r3 != null) goto L7;
        return 0;
    L7:
        return r3.hashCode();
    }

    @Deprecated
    public boolean isChecked() {
        return this.mRecord.isChecked();
    }

    @Deprecated
    public boolean isEnabled() {
        return this.mRecord.isEnabled();
    }

    @Deprecated
    public boolean isFullScreen() {
        return this.mRecord.isFullScreen();
    }

    @Deprecated
    public boolean isPassword() {
        return this.mRecord.isPassword();
    }

    @Deprecated
    public boolean isScrollable() {
        return this.mRecord.isScrollable();
    }

    @Deprecated
    public void recycle() {
        this.mRecord.recycle();
    }

    @Deprecated
    public void setAddedCount(int r3) {
        this.mRecord.setAddedCount(r3);
    }

    @Deprecated
    public void setBeforeText(CharSequence r3) {
        this.mRecord.setBeforeText(r3);
    }

    @Deprecated
    public void setChecked(boolean r3) {
        this.mRecord.setChecked(r3);
    }

    @Deprecated
    public void setClassName(CharSequence r3) {
        this.mRecord.setClassName(r3);
    }

    @Deprecated
    public void setContentDescription(CharSequence r3) {
        this.mRecord.setContentDescription(r3);
    }

    @Deprecated
    public void setCurrentItemIndex(int r3) {
        this.mRecord.setCurrentItemIndex(r3);
    }

    @Deprecated
    public void setEnabled(boolean r3) {
        this.mRecord.setEnabled(r3);
    }

    @Deprecated
    public void setFromIndex(int r3) {
        this.mRecord.setFromIndex(r3);
    }

    @Deprecated
    public void setFullScreen(boolean r3) {
        this.mRecord.setFullScreen(r3);
    }

    @Deprecated
    public void setItemCount(int r3) {
        this.mRecord.setItemCount(r3);
    }

    @Deprecated
    public void setMaxScrollX(int r3) {
        setMaxScrollX(this.mRecord, r3);
    }

    @Deprecated
    public void setMaxScrollY(int r3) {
        setMaxScrollY(this.mRecord, r3);
    }

    @Deprecated
    public void setParcelableData(Parcelable r3) {
        this.mRecord.setParcelableData(r3);
    }

    @Deprecated
    public void setPassword(boolean r3) {
        this.mRecord.setPassword(r3);
    }

    @Deprecated
    public void setRemovedCount(int r3) {
        this.mRecord.setRemovedCount(r3);
    }

    @Deprecated
    public void setScrollX(int r3) {
        this.mRecord.setScrollX(r3);
    }

    @Deprecated
    public void setScrollY(int r3) {
        this.mRecord.setScrollY(r3);
    }

    @Deprecated
    public void setScrollable(boolean r3) {
        this.mRecord.setScrollable(r3);
    }

    @SuppressLint({"KotlinPropertyAccess"})
    @Deprecated
    public void setSource(View r3) {
        this.mRecord.setSource(r3);
    }

    @Deprecated
    public void setToIndex(int r3) {
        this.mRecord.setToIndex(r3);
    }

    @ReplaceWith(expression = "record.getMaxScrollX()")
    @Deprecated
    public static int getMaxScrollX(@NonNull AccessibilityRecord r3) {
        return r3.getMaxScrollX();
    }

    @ReplaceWith(expression = "record.getMaxScrollY()")
    @Deprecated
    public static int getMaxScrollY(@NonNull AccessibilityRecord r3) {
        return r3.getMaxScrollY();
    }

    @Deprecated
    public static AccessibilityRecordCompat obtain() {
        return new AccessibilityRecordCompat(AccessibilityRecord.obtain());
    }

    @ReplaceWith(expression = "record.setMaxScrollX(maxScrollX)")
    @Deprecated
    public static void setMaxScrollX(@NonNull AccessibilityRecord r3, int r4) {
        r3.setMaxScrollX(r4);
    }

    @ReplaceWith(expression = "record.setMaxScrollY(maxScrollY)")
    @Deprecated
    public static void setMaxScrollY(@NonNull AccessibilityRecord r3, int r4) {
        r3.setMaxScrollY(r4);
    }

    @Deprecated
    public void setSource(View r3, int r4) {
        setSource(this.mRecord, r3, r4);
    }

    @ReplaceWith(expression = "record.setSource(root, virtualDescendantId)")
    @Deprecated
    public static void setSource(@NonNull AccessibilityRecord r3, @Nullable View r4, int r5) {
        r3.setSource(r4, r5);
    }
}
