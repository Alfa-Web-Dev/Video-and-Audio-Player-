package com.google.android.material.timepicker;

import android.content.res.Resources;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import com.google.android.material.R;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
class TimeModel implements Parcelable {
    public static final Parcelable.Creator<TimeModel> CREATOR = null;
    public static final String NUMBER_FORMAT = "%d";
    public static final String ZERO_LEADING_NUMBER_FORMAT = "%02d";
    final int format;
    int hour;
    private final MaxInputValidator hourInputValidator;
    int minute;
    private final MaxInputValidator minuteInputValidator;
    int period;
    int selection;

    static {
        CREATOR = new AnonymousClass1();
    }

    public TimeModel() {
        this(0);
    }

    @Nullable
    public static String formatText(Resources r3, CharSequence r4) {
        return formatText(r3, r4, ZERO_LEADING_NUMBER_FORMAT);
    }

    private static int getPeriod(int r3) {
        if (r3 < 12) goto L6;
        return 1;
    L6:
        return 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof TimeModel) == true) goto L8;
        return false;
    L8:
        TimeModel r6 = (TimeModel) r5;
        if (this.hour == r6.hour) goto L11;
    L17:
        return false;
    L11:
        if (this.minute != r6.minute) goto L17;
        if (this.format != r6.format) goto L17;
        if (this.selection != r6.selection) goto L17;
        return true;
    }

    @StringRes
    public int getHourContentDescriptionResId() {
        if (this.format != 1) goto L7;
        return R.string.material_hour_24h_suffix;
    L7:
        return R.string.material_hour_suffix;
    }

    public int getHourForDisplay() {
        if (this.format == 1) goto L5;
        int r3 = this.hour;
        if ((r3 % 12) != 0) goto L10;
        return 12;
    L10:
        if (this.period == 1) goto L12;
        return r3;
    L12:
        return r3 - 12;
    L5:
        return this.hour % 24;
    }

    public MaxInputValidator getHourInputValidator() {
        return this.hourInputValidator;
    }

    public MaxInputValidator getMinuteInputValidator() {
        return this.minuteInputValidator;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.format), Integer.valueOf(this.hour), Integer.valueOf(this.minute), Integer.valueOf(this.selection)});
    }

    public void setHour(int r4) {
        if (this.format != 1) goto L6;
        this.hour = r4;
        return;
    L6:
        int r3 = 12;
        int r5 = r4 % 12;
        if (this.period == 1) goto L10;
        r3 = 0;
    L10:
        this.hour = r5 + r3;
    }

    public void setHourOfDay(int r3) {
        this.period = getPeriod(r3);
        this.hour = r3;
    }

    public void setMinute(@IntRange(from = 0, to = 59) int r3) {
        this.minute = r3 % 60;
    }

    public void setPeriod(int r4) {
        if (r4 == this.period) goto L14;
        this.period = r4;
        int r3 = this.hour;
        if (r3 < 12) goto L7;
    L10:
        if (r3 < 12) goto L15;
        if (r4 != 0) goto L16;
        this.hour = r3 - 12;
        return;
    L16:
        return;
    L15:
        return;
    L7:
        if (r4 != 1) goto L10;
        this.hour = r3 + 12;
        return;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        r3.writeInt(this.hour);
        r3.writeInt(this.minute);
        r3.writeInt(this.selection);
        r3.writeInt(this.format);
    }

    public TimeModel(int r3) {
        this(0, 0, 10, r3);
    }

    @Nullable
    public static String formatText(Resources r3, CharSequence r4, String r5) {
        return String.format(r3.getConfiguration().locale, r5, new Object[]{Integer.valueOf(Integer.parseInt(String.valueOf(r4)))});
    L4:
        return null;
    }

    public TimeModel(int r3, int r4, int r5, int r6) {
        this.hour = r3;
        this.minute = r4;
        this.selection = r5;
        this.format = r6;
        this.period = getPeriod(r3);
        this.minuteInputValidator = new MaxInputValidator(59);
        if (r6 != 1) goto L5;
        int r7 = 23;
    L6:
        this.hourInputValidator = new MaxInputValidator(r7);
        return;
    L5:
        r7 = 12;
        goto L6
    }

    protected TimeModel(Parcel r4) {
        this(r4.readInt(), r4.readInt(), r4.readInt(), r4.readInt());
    }
}
