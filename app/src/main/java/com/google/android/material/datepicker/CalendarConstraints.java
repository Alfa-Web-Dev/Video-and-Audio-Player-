package com.google.android.material.datepicker;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.ObjectsCompat;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class CalendarConstraints implements Parcelable {
    public static final Parcelable.Creator<CalendarConstraints> CREATOR = null;

    @NonNull
    private final Month end;
    private final int firstDayOfWeek;
    private final int monthSpan;

    @Nullable
    private Month openAt;

    @NonNull
    private final Month start;

    @NonNull
    private final DateValidator validator;
    private final int yearSpan;

    public static final class Builder {
        private static final String DEEP_COPY_VALIDATOR_KEY = "DEEP_COPY_VALIDATOR_KEY";
        static final long DEFAULT_END = 0;
        static final long DEFAULT_START = 0;
        private long end;
        private int firstDayOfWeek;
        private Long openAt;
        private long start;
        private DateValidator validator;

        static {
            DEFAULT_START = UtcDates.canonicalYearMonthDay(Month.create(1900, 0).timeInMillis);
            DEFAULT_END = UtcDates.canonicalYearMonthDay(Month.create(2100, 11).timeInMillis);
        }

        public Builder() {
            this.start = DEFAULT_START;
            this.end = DEFAULT_END;
            this.validator = DateValidatorPointForward.from(Long.MIN_VALUE);
        }

        @NonNull
        public CalendarConstraints build() {
            Bundle r3 = new Bundle();
            r3.putParcelable(DEEP_COPY_VALIDATOR_KEY, this.validator);
            Month r4 = Month.create(this.start);
            Month r5 = Month.create(this.end);
            DateValidator r6 = (DateValidator) r3.getParcelable(DEEP_COPY_VALIDATOR_KEY);
            Long r7 = this.openAt;
            if (r7 != null) goto L6;
            Month r8 = null;
        L5:
            Month r9 = r8;
            return new CalendarConstraints(r4, r5, r6, r9, this.firstDayOfWeek, null);
        L6:
            r8 = Month.create(r7.longValue());
            goto L5
        }

        @NonNull
        @CanIgnoreReturnValue
        public Builder setEnd(long r3) {
            this.end = r3;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public Builder setFirstDayOfWeek(int r3) {
            this.firstDayOfWeek = r3;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public Builder setOpenAt(long r3) {
            this.openAt = Long.valueOf(r3);
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public Builder setStart(long r3) {
            this.start = r3;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public Builder setValidator(@NonNull DateValidator r3) {
            Objects.requireNonNull(r3, "validator cannot be null");
            this.validator = r3;
            return this;
        }

        Builder(@NonNull CalendarConstraints r3) {
            this.start = DEFAULT_START;
            this.end = DEFAULT_END;
            this.validator = DateValidatorPointForward.from(Long.MIN_VALUE);
            this.start = CalendarConstraints.access$100(r3).timeInMillis;
            this.end = CalendarConstraints.access$200(r3).timeInMillis;
            this.openAt = Long.valueOf(CalendarConstraints.access$300(r3).timeInMillis);
            this.firstDayOfWeek = CalendarConstraints.access$400(r3);
            this.validator = CalendarConstraints.access$500(r3);
        }
    }

    public interface DateValidator extends Parcelable {
        boolean isValid(long r3);
    }

    static {
        CREATOR = new AnonymousClass1();
    }

    /* synthetic */ CalendarConstraints(Month r3, Month r4, DateValidator r5, Month r6, int r7, AnonymousClass1 r8) {
        this(r3, r4, r5, r6, r7);
    }

    static /* synthetic */ Month access$100(CalendarConstraints r3) {
        return r3.start;
    }

    static /* synthetic */ Month access$200(CalendarConstraints r3) {
        return r3.end;
    }

    static /* synthetic */ Month access$300(CalendarConstraints r3) {
        return r3.openAt;
    }

    static /* synthetic */ int access$400(CalendarConstraints r3) {
        return r3.firstDayOfWeek;
    }

    static /* synthetic */ DateValidator access$500(CalendarConstraints r3) {
        return r3.validator;
    }

    Month clamp(Month r3) {
        if (r3.compareTo2(this.start) >= 0) goto L7;
        return this.start;
    L7:
        if (r3.compareTo2(this.end) > 0) goto L9;
        return r3;
    L9:
        return this.end;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof CalendarConstraints) == true) goto L8;
        return false;
    L8:
        CalendarConstraints r6 = (CalendarConstraints) r5;
        if (this.start.equals(r6.start) == true) goto L11;
    L19:
        return false;
    L11:
        if (this.end.equals(r6.end) == false) goto L19;
        if (ObjectsCompat.equals(this.openAt, r6.openAt) == false) goto L19;
        if (this.firstDayOfWeek != r6.firstDayOfWeek) goto L19;
        if (this.validator.equals(r6.validator) == false) goto L19;
        return true;
    }

    public DateValidator getDateValidator() {
        return this.validator;
    }

    @NonNull
    Month getEnd() {
        return this.end;
    }

    public long getEndMs() {
        return this.end.timeInMillis;
    }

    int getFirstDayOfWeek() {
        return this.firstDayOfWeek;
    }

    int getMonthSpan() {
        return this.monthSpan;
    }

    @Nullable
    Month getOpenAt() {
        return this.openAt;
    }

    @Nullable
    public Long getOpenAtMs() {
        Month r3 = this.openAt;
        if (r3 != null) goto L7;
        return null;
    L7:
        return Long.valueOf(r3.timeInMillis);
    }

    @NonNull
    Month getStart() {
        return this.start;
    }

    public long getStartMs() {
        return this.start.timeInMillis;
    }

    int getYearSpan() {
        return this.yearSpan;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.start, this.end, this.openAt, Integer.valueOf(this.firstDayOfWeek), this.validator});
    }

    boolean isWithinBounds(long r5) {
        if (this.start.getDay(1) > r5) goto L7;
        Month r3 = this.end;
        if (r5 > r3.getDay(r3.daysInMonth)) goto L9;
        return true;
    L9:
        return false;
    L7:
        return false;
    }

    void setOpenAt(@Nullable Month r3) {
        this.openAt = r3;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        r3.writeParcelable(this.start, 0);
        r3.writeParcelable(this.end, 0);
        r3.writeParcelable(this.openAt, 0);
        r3.writeParcelable(this.validator, 0);
        r3.writeInt(this.firstDayOfWeek);
    }

    private CalendarConstraints(@NonNull Month r3, @NonNull Month r4, @NonNull DateValidator r5, @Nullable Month r6, int r7) {
        Objects.requireNonNull(r3, "start cannot be null");
        Objects.requireNonNull(r4, "end cannot be null");
        Objects.requireNonNull(r5, "validator cannot be null");
        this.start = r3;
        this.end = r4;
        this.openAt = r6;
        this.firstDayOfWeek = r7;
        this.validator = r5;
        if (r6 != null) goto L5;
    L9:
        if (r6 != null) goto L11;
    L15:
        if (r7 < 0) goto L21;
        if (r7 > UtcDates.getUtcCalendar().getMaximum(7)) goto L21;
        this.monthSpan = r3.monthsUntil(r4) + 1;
        this.yearSpan = (r4.year - r3.year) + 1;
        return;
    L21:
        throw new IllegalArgumentException("firstDayOfWeek is not valid");
    L11:
        if (r6.compareTo2(r4) <= 0) goto L15;
        throw new IllegalArgumentException("current Month cannot be after end Month");
    L5:
        if (r3.compareTo2(r6) <= 0) goto L9;
        throw new IllegalArgumentException("start Month cannot be after current Month");
    }
}
