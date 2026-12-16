package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;

/* JADX INFO: loaded from: classes4.dex */
final class Month implements Comparable<Month>, Parcelable {
    public static final Parcelable.Creator<Month> CREATOR = null;
    final int daysInMonth;
    final int daysInWeek;

    @NonNull
    private final Calendar firstOfMonth;

    @Nullable
    private String longName;
    final int month;
    final long timeInMillis;
    final int year;

    static {
        CREATOR = new AnonymousClass1();
    }

    private Month(@NonNull Calendar r4) {
        r4.set(5, 1);
        Calendar r5 = UtcDates.getDayCopy(r4);
        this.firstOfMonth = r5;
        this.month = r5.get(2);
        this.year = r5.get(1);
        this.daysInWeek = r5.getMaximum(7);
        this.daysInMonth = r5.getActualMaximum(5);
        this.timeInMillis = r5.getTimeInMillis();
    }

    @NonNull
    static Month create(long r3) {
        Calendar r4 = UtcDates.getUtcCalendar();
        r4.setTimeInMillis(r3);
        return new Month(r4);
    }

    @NonNull
    static Month current() {
        return new Month(UtcDates.getTodayCalendar());
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(@NonNull Month r3) {
        return compareTo2(r3);
    }

    int daysFromStartOfWeekToFirstOfMonth(int r3) {
        int r4 = this.firstOfMonth.get(7);
        if (r3 > 0) goto L6;
        r3 = this.firstOfMonth.getFirstDayOfWeek();
    L6:
        int r5 = r4 - r3;
        if (r5 < 0) goto L9;
        return r5;
    L9:
        return r5 + this.daysInWeek;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof Month) == true) goto L8;
        return false;
    L8:
        Month r6 = (Month) r5;
        if (this.month == r6.month) goto L11;
    L13:
        return false;
    L11:
        if (this.year != r6.year) goto L13;
        return true;
    }

    long getDay(int r3) {
        Calendar r4 = UtcDates.getDayCopy(this.firstOfMonth);
        r4.set(5, r3);
        return r4.getTimeInMillis();
    }

    int getDayOfMonth(long r3) {
        Calendar r4 = UtcDates.getDayCopy(this.firstOfMonth);
        r4.setTimeInMillis(r3);
        return r4.get(5);
    }

    @NonNull
    String getLongName() {
        if (this.longName != null) goto L6;
        this.longName = DateStrings.getYearMonth(this.firstOfMonth.getTimeInMillis());
    L6:
        return this.longName;
    }

    long getStableId() {
        return this.firstOfMonth.getTimeInMillis();
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.month), Integer.valueOf(this.year)});
    }

    @NonNull
    Month monthsLater(int r3) {
        Calendar r4 = UtcDates.getDayCopy(this.firstOfMonth);
        r4.add(2, r3);
        return new Month(r4);
    }

    int monthsUntil(@NonNull Month r3) {
        if ((this.firstOfMonth instanceof GregorianCalendar) == false) goto L7;
        return ((r3.year - this.year) * 12) + (r3.month - this.month);
    L7:
        throw new IllegalArgumentException("Only Gregorian calendars are supported.");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r3, int r4) {
        r3.writeInt(this.year);
        r3.writeInt(this.month);
    }

    /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
    public int compareTo2(@NonNull Month r3) {
        return this.firstOfMonth.compareTo(r3.firstOfMonth);
    }

    @NonNull
    static Month create(int r3, int r4) {
        Calendar r5 = UtcDates.getUtcCalendar();
        r5.set(1, r3);
        r5.set(2, r4);
        return new Month(r5);
    }
}
