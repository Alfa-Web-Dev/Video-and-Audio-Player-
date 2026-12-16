package com.google.android.material.datepicker;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.R;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
class DaysOfWeekAdapter extends BaseAdapter {
    private static final int CALENDAR_DAY_STYLE = 0;
    private static final int NARROW_FORMAT = 4;

    @NonNull
    private final Calendar calendar;
    private final int daysInWeek;
    private final int firstDayOfWeek;

    static {
        if (Build.VERSION.SDK_INT < 26) goto L5;
        int r3 = 4;
    L6:
        CALENDAR_DAY_STYLE = r3;
        return;
    L5:
        r3 = 1;
        goto L6
    }

    public DaysOfWeekAdapter() {
        Calendar r3 = UtcDates.getUtcCalendar();
        this.calendar = r3;
        this.daysInWeek = r3.getMaximum(7);
        this.firstDayOfWeek = r3.getFirstDayOfWeek();
    }

    private int positionToDayOfWeek(int r3) {
        int r4 = r3 + this.firstDayOfWeek;
        int r5 = this.daysInWeek;
        if (r4 > r5) goto L5;
        return r4;
    L5:
        return r4 - r5;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.daysInWeek;
    }

    @Override // android.widget.Adapter
    @Nullable
    public /* bridge */ /* synthetic */ Object getItem(int r3) {
        return getItem(r3);
    }

    @Override // android.widget.Adapter
    public long getItemId(int r3) {
        return 0;
    }

    @Override // android.widget.Adapter
    @Nullable
    @SuppressLint({"WrongConstant"})
    public View getView(int r4, @Nullable View r5, @NonNull ViewGroup r6) {
        TextView r3 = (TextView) r5;
        if (r5 != null) goto L5;
        r3 = (TextView) LayoutInflater.from(r6.getContext()).inflate(R.layout.mtrl_calendar_day_of_week, r6, false);
    L5:
        this.calendar.set(7, positionToDayOfWeek(r4));
        Locale r7 = r3.getResources().getConfiguration().locale;
        r3.setText(this.calendar.getDisplayName(7, CALENDAR_DAY_STYLE, r7));
        r3.setContentDescription(String.format(r6.getContext().getString(R.string.mtrl_picker_day_of_week_column_header), new Object[]{this.calendar.getDisplayName(7, 2, Locale.getDefault())}));
        return r3;
    }

    @Override // android.widget.Adapter
    @Nullable
    public Integer getItem(int r3) {
        if (r3 < this.daysInWeek) goto L7;
        return null;
    L7:
        return Integer.valueOf(positionToDayOfWeek(r3));
    }

    public DaysOfWeekAdapter(int r3) {
        Calendar r4 = UtcDates.getUtcCalendar();
        this.calendar = r4;
        this.daysInWeek = r4.getMaximum(7);
        this.firstDayOfWeek = r3;
    }
}
