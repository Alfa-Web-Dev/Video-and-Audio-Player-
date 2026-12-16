package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.util.Base64Utils;
import com.google.android.gms.common.util.JsonUtils;
import com.google.android.gms.common.util.MapUtils;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@ShowFirstParty
@KeepForSdk
public abstract class FastJsonResponse {

    @SafeParcelable.Class(creator = "FieldCreator")
    @ShowFirstParty
    @KeepForSdk
    public static class Field<I, O> extends AbstractSafeParcelable {
        public static final zaj CREATOR = null;

        @SafeParcelable.Field(getter = "getTypeIn", id = 2)
        protected final int zaa;

        @SafeParcelable.Field(getter = "isTypeInArray", id = 3)
        protected final boolean zab;

        @SafeParcelable.Field(getter = "getTypeOut", id = 4)
        protected final int zac;

        @SafeParcelable.Field(getter = "isTypeOutArray", id = 5)
        protected final boolean zad;

        @NonNull
        @SafeParcelable.Field(getter = "getOutputFieldName", id = 6)
        protected final String zae;

        @SafeParcelable.Field(getter = "getSafeParcelableFieldId", id = 7)
        protected final int zaf;

        @Nullable
        protected final Class zag;

        @Nullable
        @SafeParcelable.Field(getter = "getConcreteTypeName", id = 8)
        protected final String zah;

        @SafeParcelable.VersionField(getter = "getVersionCode", id = 1)
        private final int zai;
        private zan zaj;

        @Nullable
        @SafeParcelable.Field(getter = "getWrappedConverter", id = 9, type = "com.google.android.gms.common.server.converter.ConverterWrapper")
        private final FieldConverter zak;

        static {
            CREATOR = new zaj();
        }

        @SafeParcelable.Constructor
        Field(@SafeParcelable.Param(id = 1) int r3, @SafeParcelable.Param(id = 2) int r4, @SafeParcelable.Param(id = 3) boolean r5, @SafeParcelable.Param(id = 4) int r6, @SafeParcelable.Param(id = 5) boolean r7, @SafeParcelable.Param(id = 6) String r8, @SafeParcelable.Param(id = 7) int r9, @Nullable @SafeParcelable.Param(id = 8) String r10, @Nullable @SafeParcelable.Param(id = 9) com.google.android.gms.common.server.converter.zaa r11) {
            this.zai = r3;
            this.zaa = r4;
            this.zab = r5;
            this.zac = r6;
            this.zad = r7;
            this.zae = r8;
            this.zaf = r9;
            if (r10 != null) goto L5;
            this.zag = null;
            this.zah = null;
        L6:
            if (r11 != null) goto L9;
            this.zak = null;
            return;
        L9:
            this.zak = r11.zab();
            return;
        L5:
            this.zag = SafeParcelResponse.class;
            this.zah = r10;
            goto L6
        }

        @NonNull
        @KeepForSdk
        public static Field<byte[], byte[]> forBase64(@NonNull String r9, int r10) {
            return new Field(8, false, 8, false, r9, r10, null, null);
        }

        @NonNull
        @KeepForSdk
        public static Field<Boolean, Boolean> forBoolean(@NonNull String r9, int r10) {
            return new Field(6, false, 6, false, r9, r10, null, null);
        }

        @NonNull
        @KeepForSdk
        public static <T extends FastJsonResponse> Field<T, T> forConcreteType(@NonNull String r9, int r10, @NonNull Class<T> r11) {
            return new Field(11, false, 11, false, r9, r10, r11, null);
        }

        @NonNull
        @KeepForSdk
        public static <T extends FastJsonResponse> Field<ArrayList<T>, ArrayList<T>> forConcreteTypeArray(@NonNull String r9, int r10, @NonNull Class<T> r11) {
            return new Field(11, true, 11, true, r9, r10, r11, null);
        }

        @NonNull
        @KeepForSdk
        public static Field<Double, Double> forDouble(@NonNull String r9, int r10) {
            return new Field(4, false, 4, false, r9, r10, null, null);
        }

        @NonNull
        @KeepForSdk
        public static Field<Float, Float> forFloat(@NonNull String r9, int r10) {
            return new Field(3, false, 3, false, r9, r10, null, null);
        }

        @NonNull
        @KeepForSdk
        public static Field<Integer, Integer> forInteger(@NonNull String r9, int r10) {
            return new Field(0, false, 0, false, r9, r10, null, null);
        }

        @NonNull
        @KeepForSdk
        public static Field<Long, Long> forLong(@NonNull String r9, int r10) {
            return new Field(2, false, 2, false, r9, r10, null, null);
        }

        @NonNull
        @KeepForSdk
        public static Field<String, String> forString(@NonNull String r9, int r10) {
            return new Field(7, false, 7, false, r9, r10, null, null);
        }

        @NonNull
        @KeepForSdk
        public static Field<HashMap<String, String>, HashMap<String, String>> forStringMap(@NonNull String r9, int r10) {
            return new Field(10, false, 10, false, r9, r10, null, null);
        }

        @NonNull
        @KeepForSdk
        public static Field<ArrayList<String>, ArrayList<String>> forStrings(@NonNull String r9, int r10) {
            return new Field(7, true, 7, true, r9, r10, null, null);
        }

        @NonNull
        @KeepForSdk
        public static Field withConverter(@NonNull String r9, int r10, @NonNull FieldConverter<?, ?> r11, boolean r12) {
            r11.zaa();
            r11.zab();
            return new Field(7, r12, 0, false, r9, r10, null, r11);
        }

        @KeepForSdk
        public int getSafeParcelableFieldId() {
            return this.zaf;
        }

        @NonNull
        public final String toString() {
            Objects.ToStringHelper r3 = Objects.toStringHelper(this).add("versionCode", Integer.valueOf(this.zai)).add("typeIn", Integer.valueOf(this.zaa)).add("typeInArray", Boolean.valueOf(this.zab)).add("typeOut", Integer.valueOf(this.zac)).add("typeOutArray", Boolean.valueOf(this.zad)).add("outputFieldName", this.zae).add("safeParcelFieldId", Integer.valueOf(this.zaf)).add("concreteTypeName", zab());
            Class r4 = this.zag;
            if (r4 == null) goto L5;
            r3.add("concreteType.class", r4.getCanonicalName());
        L5:
            FieldConverter r5 = this.zak;
            if (r5 == null) goto L9;
            r3.add("converterName", r5.getClass().getCanonicalName());
        L9:
            return r3.toString();
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NonNull Parcel r5, int r6) {
            int r3 = this.zai;
            int r4 = SafeParcelWriter.beginObjectHeader(r5);
            SafeParcelWriter.writeInt(r5, 1, r3);
            SafeParcelWriter.writeInt(r5, 2, this.zaa);
            SafeParcelWriter.writeBoolean(r5, 3, this.zab);
            SafeParcelWriter.writeInt(r5, 4, this.zac);
            SafeParcelWriter.writeBoolean(r5, 5, this.zad);
            SafeParcelWriter.writeString(r5, 6, this.zae, false);
            SafeParcelWriter.writeInt(r5, 7, getSafeParcelableFieldId());
            SafeParcelWriter.writeString(r5, 8, zab(), false);
            SafeParcelWriter.writeParcelable(r5, 9, zae(), r6, false);
            SafeParcelWriter.finishObjectHeader(r5, r4);
        }

        @NonNull
        public final Field zaa() {
            return new Field(this.zai, this.zaa, this.zab, this.zac, this.zad, this.zae, this.zaf, this.zah, zae());
        }

        @Nullable
        final String zab() {
            String r3 = this.zah;
            if (r3 != null) goto L6;
            return null;
        L6:
            return r3;
        }

        public final boolean zac() {
            if (this.zak == null) goto L6;
            return true;
        L6:
            return false;
        }

        public final void zad(zan r3) {
            this.zaj = r3;
        }

        @Nullable
        final com.google.android.gms.common.server.converter.zaa zae() {
            FieldConverter r3 = this.zak;
            if (r3 != null) goto L7;
            return null;
        L7:
            return com.google.android.gms.common.server.converter.zaa.zaa(r3);
        }

        @NonNull
        public final FastJsonResponse zaf() throws InstantiationException, IllegalAccessException {
            Class r3 = this.zag;
            Preconditions.checkNotNull(r3);
            if (r3 != SafeParcelResponse.class) goto L7;
            String r4 = this.zah;
            Preconditions.checkNotNull(r4);
            Preconditions.checkNotNull(this.zaj, "The field mapping dictionary must be set if the concrete type is a SafeParcelResponse object.");
            return new SafeParcelResponse(this.zaj, r4);
        L7:
            return (FastJsonResponse) r3.newInstance();
        }

        @NonNull
        public final Map zag() {
            String r3 = this.zah;
            Preconditions.checkNotNull(r3);
            Preconditions.checkNotNull(this.zaj);
            return (Map) Preconditions.checkNotNull(this.zaj.zad(r3));
        }

        @NonNull
        public final Object zah(@Nullable Object r3) {
            FieldConverter r4 = this.zak;
            Preconditions.checkNotNull(r4);
            return Preconditions.checkNotNull(r4.zad(r3));
        }

        @NonNull
        public final Object zai(@NonNull Object r3) {
            FieldConverter r4 = this.zak;
            Preconditions.checkNotNull(r4);
            return r4.zac(r3);
        }

        final /* synthetic */ FieldConverter zaj() {
            return this.zak;
        }

        protected Field(int r3, boolean r4, int r5, boolean r6, @NonNull String r7, int r8, @Nullable Class r9, @Nullable FieldConverter r10) {
            this.zai = 1;
            this.zaa = r3;
            this.zab = r4;
            this.zac = r5;
            this.zad = r6;
            this.zae = r7;
            this.zaf = r8;
            this.zag = r9;
            if (r9 != null) goto L5;
            this.zah = null;
        L6:
            this.zak = r10;
            return;
        L5:
            this.zah = r9.getCanonicalName();
            goto L6
        }
    }

    @ShowFirstParty
    public interface FieldConverter<I, O> {
        int zaa();

        int zab();

        @NonNull
        Object zac(@NonNull Object r3);

        @Nullable
        Object zad(@NonNull Object r3);
    }

    public FastJsonResponse() {
    }

    @NonNull
    protected static final Object zaD(@NonNull Field r3, @Nullable Object r4) {
        if (r3.zaj() != null) goto L5;
        return r4;
    L5:
        return r3.zai(r4);
    }

    private final void zaE(Field r5, @Nullable Object r6) {
        int r3 = r5.zac;
        Object r7 = r5.zah(r6);
        String r4 = r5.zae;
        switch(r3) {
            case 0: goto L32;
            case 1: goto L30;
            case 2: goto L25;
            case 3: goto L4;
            case 4: goto L20;
            case 5: goto L18;
            case 6: goto L13;
            case 7: goto L11;
            case 8: goto L6;
            case 9: goto L6;
            default: goto L4;
        };
    L4:
        StringBuilder r8 = new StringBuilder(String.valueOf(r3).length() + 33);
        r8.append("Unsupported type for conversion: ");
        r8.append(r3);
        throw new IllegalStateException(r8.toString());
    L6:
        if (r7 == null) goto L9;
        setDecodedBytesInternal(r5, r4, (byte[]) r7);
        return;
    L9:
        zaG(r4);
        return;
    L11:
        setStringInternal(r5, r4, (String) r7);
        return;
    L13:
        if (r7 == null) goto L16;
        setBooleanInternal(r5, r4, ((Boolean) r7).booleanValue());
        return;
    L16:
        zaG(r4);
        return;
    L18:
        zaA(r5, r4, (BigDecimal) r7);
        return;
    L20:
        if (r7 == null) goto L23;
        zay(r5, r4, ((Double) r7).doubleValue());
        return;
    L23:
        zaG(r4);
        return;
    L25:
        if (r7 == null) goto L28;
        setLongInternal(r5, r4, ((Long) r7).longValue());
        return;
    L28:
        zaG(r4);
        return;
    L30:
        zat(r5, r4, (BigInteger) r7);
        return;
    L32:
        if (r7 == null) goto L35;
        setIntegerInternal(r5, r4, ((Integer) r7).intValue());
        return;
    L35:
        zaG(r4);
    }

    private static final void zaF(StringBuilder r3, Field r4, Object r5) {
        int r6 = r4.zaa;
        if (r6 != 11) goto L5;
        Class r7 = r4.zag;
        Preconditions.checkNotNull(r7);
        r3.append(((FastJsonResponse) r7.cast(r5)).toString());
        return;
    L5:
        if (r6 != 7) goto L8;
        r3.append("\"");
        r3.append(JsonUtils.escapeString((String) r5));
        r3.append("\"");
        return;
    L8:
        r3.append(r5);
    }

    private static final void zaG(String r3) {
        if (Log.isLoggable("FastJsonResponse", 6) == false) goto L6;
        StringBuilder r4 = new StringBuilder(String.valueOf(r3).length() + 58);
        r4.append("Output field (");
        r4.append(r3);
        r4.append(") has a null value, but expected a primitive");
        Log.e("FastJsonResponse", r4.toString());
        return;
    }

    @KeepForSdk
    public <T extends FastJsonResponse> void addConcreteTypeArrayInternal(@NonNull Field r3, @NonNull String r4, @Nullable ArrayList<T> r5) {
        throw new UnsupportedOperationException("Concrete type array not supported");
    }

    @KeepForSdk
    public <T extends FastJsonResponse> void addConcreteTypeInternal(@NonNull Field r3, @NonNull String r4, @NonNull T r5) {
        throw new UnsupportedOperationException("Concrete type not supported");
    }

    @NonNull
    @KeepForSdk
    public abstract Map<String, Field<?, ?>> getFieldMappings();

    @Nullable
    @KeepForSdk
    protected Object getFieldValue(@NonNull Field r7) {
        String r3 = r7.zae;
        if (r7.zag == null) goto L15;
        if (getValueObject(r3) != null) goto L7;
        boolean r8 = true;
    L8:
        Preconditions.checkState(r8, "Concrete field shouldn't be value object: %s", new Object[]{r3});
        char r9 = Character.toUpperCase(r3.charAt(0));     // Catch: Exception -> L11
        String r4 = r3.substring(1);     // Catch: Exception -> L11
        StringBuilder r5 = new StringBuilder((String.valueOf(r9).length() + 3) + String.valueOf(r4).length());     // Catch: Exception -> L11
        r5.append("get");     // Catch: Exception -> L11
        r5.append(r9);     // Catch: Exception -> L11
        r5.append(r4);     // Catch: Exception -> L11
        return getClass().getMethod(r5.toString(), null).invoke(this, null);
    L11:
        e = move-exception;
        throw new RuntimeException(e);
    L7:
        r8 = false;
        goto L8
    L15:
        return getValueObject(r3);
    }

    @Nullable
    @KeepForSdk
    protected abstract Object getValueObject(@NonNull String r3);

    @KeepForSdk
    protected boolean isFieldSet(@NonNull Field r3) {
        if (r3.zac != 11) goto L11;
        if (r3.zad == false) goto L9;
        throw new UnsupportedOperationException("Concrete type arrays not supported");
    L9:
        throw new UnsupportedOperationException("Concrete types not supported");
    L11:
        return isPrimitiveFieldSet(r3.zae);
    }

    @KeepForSdk
    protected abstract boolean isPrimitiveFieldSet(@NonNull String r3);

    @KeepForSdk
    protected void setBooleanInternal(@NonNull Field<?, ?> r3, @NonNull String r4, boolean r5) {
        throw new UnsupportedOperationException("Boolean not supported");
    }

    @KeepForSdk
    protected void setDecodedBytesInternal(@NonNull Field<?, ?> r3, @NonNull String r4, @Nullable byte[] r5) {
        throw new UnsupportedOperationException("byte[] not supported");
    }

    @KeepForSdk
    protected void setIntegerInternal(@NonNull Field<?, ?> r3, @NonNull String r4, int r5) {
        throw new UnsupportedOperationException("Integer not supported");
    }

    @KeepForSdk
    protected void setLongInternal(@NonNull Field<?, ?> r3, @NonNull String r4, long r5) {
        throw new UnsupportedOperationException("Long not supported");
    }

    @KeepForSdk
    protected void setStringInternal(@NonNull Field<?, ?> r3, @NonNull String r4, @Nullable String r5) {
        throw new UnsupportedOperationException("String not supported");
    }

    @KeepForSdk
    protected void setStringMapInternal(@NonNull Field<?, ?> r3, @NonNull String r4, @Nullable Map<String, String> r5) {
        throw new UnsupportedOperationException("String map not supported");
    }

    @KeepForSdk
    protected void setStringsInternal(@NonNull Field<?, ?> r3, @NonNull String r4, @Nullable ArrayList<String> r5) {
        throw new UnsupportedOperationException("String list not supported");
    }

    @NonNull
    @KeepForSdk
    public String toString() {
        Map<String, Field<?, ?>> r3 = getFieldMappings();
        StringBuilder r4 = new StringBuilder(100);
        Iterator<String> r5 = r3.keySet().iterator();
    L4:
        if (r5.hasNext() == false) goto L32;
        String r6 = r5.next();
        Field<?, ?> r7 = r3.get(r6);
        if (isFieldSet(r7) == false) goto L4;
        Object r8 = zaD(r7, getFieldValue(r7));
        if (r4.length() != 0) goto L10;
        r4.append("{");
    L11:
        r4.append("\"");
        r4.append(r6);
        r4.append("\":");
        if (r8 == null) goto L13;
        switch(r7.zac) {
            case 8: goto L30;
            case 9: goto L29;
            case 10: goto L28;
            default: goto L17;
        };
    L28:
        MapUtils.writeStringMapToJson(r4, (HashMap) r8);
        goto L4
    L29:
        r4.append("\"");
        r4.append(Base64Utils.encodeUrlSafe((byte[]) r8));
        r4.append("\"");
        goto L4
    L30:
        r4.append("\"");
        r4.append(Base64Utils.encode((byte[]) r8));
        r4.append("\"");
        goto L4
    L17:
        if (r7.zab == true) goto L18;
        zaF(r4, r7, r8);
        goto L4
    L18:
        ArrayList r9 = (ArrayList) r8;
        r4.append("[");
        int r10 = r9.size();
        int r11 = 0;
    L19:
        if (r11 >= r10) goto L26;
        if (r11 <= 0) goto L22;
        r4.append(",");
    L22:
        Object r12 = r9.get(r11);
        if (r12 == null) goto L25;
        zaF(r4, r7, r12);
    L25:
        r11 = r11 + 1;
        goto L19
    L26:
        r4.append("]");
        goto L4
    L13:
        r4.append("null");
        goto L4
    L10:
        r4.append(",");
        goto L11
    L32:
        if (r4.length() <= 0) goto L34;
        r4.append("}");
    L36:
        return r4.toString();
    L34:
        r4.append("{}");
        goto L36
    }

    protected void zaA(@NonNull Field r3, @NonNull String r4, @Nullable BigDecimal r5) {
        throw new UnsupportedOperationException("BigDecimal not supported");
    }

    protected void zaB(@NonNull Field r3, @NonNull String r4, @Nullable ArrayList r5) {
        throw new UnsupportedOperationException("BigDecimal list not supported");
    }

    protected void zaC(@NonNull Field r3, @NonNull String r4, @Nullable ArrayList r5) {
        throw new UnsupportedOperationException("Boolean list not supported");
    }

    public final void zaa(@NonNull Field r3, int r4) {
        if (r3.zaj() == null) goto L6;
        zaE(r3, Integer.valueOf(r4));
        return;
    L6:
        setIntegerInternal(r3, r3.zae, r4);
    }

    public final void zab(@NonNull Field r3, @Nullable ArrayList r4) {
        if (r3.zaj() == null) goto L6;
        zaE(r3, r4);
        return;
    L6:
        zas(r3, r3.zae, r4);
    }

    public final void zac(@NonNull Field r3, @Nullable BigInteger r4) {
        if (r3.zaj() == null) goto L6;
        zaE(r3, r4);
        return;
    L6:
        zat(r3, r3.zae, r4);
    }

    public final void zad(@NonNull Field r3, @Nullable ArrayList r4) {
        if (r3.zaj() == null) goto L6;
        zaE(r3, r4);
        return;
    L6:
        zau(r3, r3.zae, r4);
    }

    public final void zae(@NonNull Field r3, long r4) {
        if (r3.zaj() == null) goto L6;
        zaE(r3, Long.valueOf(r4));
        return;
    L6:
        setLongInternal(r3, r3.zae, r4);
    }

    public final void zaf(@NonNull Field r3, @Nullable ArrayList r4) {
        if (r3.zaj() == null) goto L6;
        zaE(r3, r4);
        return;
    L6:
        zav(r3, r3.zae, r4);
    }

    public final void zag(@NonNull Field r3, float r4) {
        if (r3.zaj() == null) goto L6;
        zaE(r3, Float.valueOf(r4));
        return;
    L6:
        zaw(r3, r3.zae, r4);
    }

    public final void zah(@NonNull Field r3, @Nullable ArrayList r4) {
        if (r3.zaj() == null) goto L6;
        zaE(r3, r4);
        return;
    L6:
        zax(r3, r3.zae, r4);
    }

    public final void zai(@NonNull Field r3, double r4) {
        if (r3.zaj() == null) goto L6;
        zaE(r3, Double.valueOf(r4));
        return;
    L6:
        zay(r3, r3.zae, r4);
    }

    public final void zaj(@NonNull Field r3, @Nullable ArrayList r4) {
        if (r3.zaj() == null) goto L6;
        zaE(r3, r4);
        return;
    L6:
        zaz(r3, r3.zae, r4);
    }

    public final void zak(@NonNull Field r3, @Nullable BigDecimal r4) {
        if (r3.zaj() == null) goto L6;
        zaE(r3, r4);
        return;
    L6:
        zaA(r3, r3.zae, r4);
    }

    public final void zal(@NonNull Field r3, @Nullable ArrayList r4) {
        if (r3.zaj() == null) goto L6;
        zaE(r3, r4);
        return;
    L6:
        zaB(r3, r3.zae, r4);
    }

    public final void zam(@NonNull Field r3, boolean r4) {
        if (r3.zaj() == null) goto L6;
        zaE(r3, Boolean.valueOf(r4));
        return;
    L6:
        setBooleanInternal(r3, r3.zae, r4);
    }

    public final void zan(@NonNull Field r3, @Nullable ArrayList r4) {
        if (r3.zaj() == null) goto L6;
        zaE(r3, r4);
        return;
    L6:
        zaC(r3, r3.zae, r4);
    }

    public final void zao(@NonNull Field r3, @Nullable String r4) {
        if (r3.zaj() == null) goto L6;
        zaE(r3, r4);
        return;
    L6:
        setStringInternal(r3, r3.zae, r4);
    }

    public final void zap(@NonNull Field r3, @Nullable ArrayList r4) {
        if (r3.zaj() == null) goto L6;
        zaE(r3, r4);
        return;
    L6:
        setStringsInternal(r3, r3.zae, r4);
    }

    public final void zaq(@NonNull Field r3, @Nullable byte[] r4) {
        if (r3.zaj() == null) goto L6;
        zaE(r3, r4);
        return;
    L6:
        setDecodedBytesInternal(r3, r3.zae, r4);
    }

    public final void zar(@NonNull Field r3, @Nullable Map r4) {
        if (r3.zaj() == null) goto L6;
        zaE(r3, r4);
        return;
    L6:
        setStringMapInternal(r3, r3.zae, r4);
    }

    protected void zas(@NonNull Field r3, @NonNull String r4, @Nullable ArrayList r5) {
        throw new UnsupportedOperationException("Integer list not supported");
    }

    protected void zat(@NonNull Field r3, @NonNull String r4, @Nullable BigInteger r5) {
        throw new UnsupportedOperationException("BigInteger not supported");
    }

    protected void zau(@NonNull Field r3, @NonNull String r4, @Nullable ArrayList r5) {
        throw new UnsupportedOperationException("BigInteger list not supported");
    }

    protected void zav(@NonNull Field r3, @NonNull String r4, @Nullable ArrayList r5) {
        throw new UnsupportedOperationException("Long list not supported");
    }

    protected void zaw(@NonNull Field r3, @NonNull String r4, float r5) {
        throw new UnsupportedOperationException("Float not supported");
    }

    protected void zax(@NonNull Field r3, @NonNull String r4, @Nullable ArrayList r5) {
        throw new UnsupportedOperationException("Float list not supported");
    }

    protected void zay(@NonNull Field r3, @NonNull String r4, double r5) {
        throw new UnsupportedOperationException("Double not supported");
    }

    protected void zaz(@NonNull Field r3, @NonNull String r4, @Nullable ArrayList r5) {
        throw new UnsupportedOperationException("Double list not supported");
    }
}
