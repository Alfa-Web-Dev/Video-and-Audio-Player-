package com.google.android.gms.common.server.response;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.util.ArrayUtils;
import com.google.android.gms.common.util.Base64Utils;
import com.google.android.gms.common.util.JsonUtils;
import com.google.android.gms.common.util.MapUtils;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
@SafeParcelable.Class(creator = "SafeParcelResponseCreator")
public class SafeParcelResponse extends FastSafeParcelableJsonResponse {

    @NonNull
    @KeepForSdk
    public static final Parcelable.Creator<SafeParcelResponse> CREATOR = null;

    @SafeParcelable.VersionField(getter = "getVersionCode", id = 1)
    private final int zaa;

    @SafeParcelable.Field(getter = "getParcel", id = 2)
    private final Parcel zab;
    private final int zac;

    @SafeParcelable.Field(getter = "getFieldMappingDictionary", id = 3)
    private final zan zad;

    @Nullable
    private final String zae;
    private int zaf;
    private int zag;

    static {
        CREATOR = new zaq();
    }

    @SafeParcelable.Constructor
    SafeParcelResponse(@SafeParcelable.Param(id = 1) int r3, @SafeParcelable.Param(id = 2) Parcel r4, @SafeParcelable.Param(id = 3) zan r5) {
        this.zaa = r3;
        this.zab = (Parcel) Preconditions.checkNotNull(r4);
        this.zac = 2;
        this.zad = r5;
        if (r5 != null) goto L6;
        String r6 = null;
    L5:
        this.zae = r6;
        this.zaf = 2;
        return;
    L6:
        r6 = r5.zaf();
        goto L5
    }

    @NonNull
    @KeepForSdk
    public static <T extends FastJsonResponse & SafeParcelable> SafeParcelResponse from(@NonNull T r3) {
        String r4 = (String) Preconditions.checkNotNull(r3.getClass().getCanonicalName());
        zan r5 = new zan(r3.getClass());
        zaF(r5, r3);
        r5.zab();
        r5.zaa();
        return new SafeParcelResponse(r3, r5, r4);
    }

    private static void zaF(zan r3, FastJsonResponse r4) {
        Class<?> r5 = r4.getClass();
        if (r3.zae(r5) == true) goto L19;
        Map<String, FastJsonResponse.Field<?, ?>> r6 = r4.getFieldMappings();
        r3.zac(r5, r6);
        Iterator<String> r7 = r6.keySet().iterator();
    L6:
        if (r7.hasNext() == false) goto L26;
        FastJsonResponse.Field<?, ?> r8 = r6.get(r7.next());
        Class r9 = r8.zag;
        if (r9 == null) goto L6;
        zaF(r3, (FastJsonResponse) r9.newInstance());     // Catch: IllegalAccessException -> L11 InstantiationException -> L13
    L11:
        e = move-exception;
        throw new IllegalStateException("Could not access object of type ".concat(String.valueOf(((Class) Preconditions.checkNotNull(r8.zag)).getCanonicalName())), e);
    L13:
        e = move-exception;
        throw new IllegalStateException("Could not instantiate an object of type ".concat(String.valueOf(((Class) Preconditions.checkNotNull(r8.zag)).getCanonicalName())), e);
    L26:
        return;
    }

    private final void zaG(FastJsonResponse.Field r3) {
        if (r3.zaf == (-1)) goto L17;
        Parcel r4 = this.zab;
        if (r4 == null) goto L15;
        int r5 = this.zaf;
        if (r5 == 0) goto L12;
        if (r5 != 1) goto L11;
        return;
    L11:
        throw new IllegalStateException("Attempted to parse JSON with a SafeParcelResponse object that is already filled with data.");
    L12:
        this.zag = SafeParcelWriter.beginObjectHeader(r4);
        this.zaf = 1;
        return;
    L15:
        throw new IllegalStateException("Internal Parcel object is null.");
    L17:
        throw new IllegalStateException("Field does not have a valid safe parcelable field id.");
    }

    private final void zaH(StringBuilder r11, Map r12, Parcel r13) {
        SparseArray r3 = new SparseArray();
        Iterator r14 = r12.entrySet().iterator();
    L4:
        if (r14.hasNext() == false) goto L6;
        Map.Entry r4 = (Map.Entry) r14.next();
        r3.put(((FastJsonResponse.Field) r4.getValue()).getSafeParcelableFieldId(), r4);
        goto L4
    L6:
        r11.append('{');
        int r15 = SafeParcelReader.validateObjectHeader(r13);
        boolean r5 = false;
    L8:
        if (r13.dataPosition() >= r15) goto L83;
        int r6 = SafeParcelReader.readHeader(r13);
        Map.Entry r7 = (Map.Entry) r3.get(SafeParcelReader.getFieldId(r6));
        if (r7 == null) goto L8;
        if (r5 == false) goto L14;
        r11.append(",");
    L14:
        String r8 = (String) r7.getKey();
        FastJsonResponse.Field r9 = (FastJsonResponse.Field) r7.getValue();
        r11.append("\"");
        r11.append(r8);
        r11.append("\":");
        if (r9.zac() == false) goto L38;
        int r10 = r9.zac;
        switch(r10) {
            case 0: goto L36;
            case 1: goto L35;
            case 2: goto L34;
            case 3: goto L33;
            case 4: goto L32;
            case 5: goto L31;
            case 6: goto L30;
            case 7: goto L29;
            case 8: goto L28;
            case 9: goto L28;
            case 10: goto L22;
            case 11: goto L21;
            default: goto L18;
        };
    L22:
        Bundle r16 = SafeParcelReader.createBundle(r13, r6);
        HashMap r17 = new HashMap();
        Iterator<String> r18 = r16.keySet().iterator();
    L24:
        if (r18.hasNext() == false) goto L26;
        String r19 = r18.next();
        r17.put(r19, (String) Preconditions.checkNotNull(r16.getString(r19)));
        goto L24
    L26:
        zaJ(r11, r9, FastJsonResponse.zaD(r9, r17));
    L27:
        r5 = true;
        goto L8
    L28:
        zaJ(r11, r9, FastJsonResponse.zaD(r9, SafeParcelReader.createByteArray(r13, r6)));
        goto L27
    L29:
        zaJ(r11, r9, FastJsonResponse.zaD(r9, SafeParcelReader.createString(r13, r6)));
        goto L27
    L30:
        zaJ(r11, r9, FastJsonResponse.zaD(r9, Boolean.valueOf(SafeParcelReader.readBoolean(r13, r6))));
        goto L27
    L31:
        zaJ(r11, r9, FastJsonResponse.zaD(r9, SafeParcelReader.createBigDecimal(r13, r6)));
        goto L27
    L32:
        zaJ(r11, r9, FastJsonResponse.zaD(r9, Double.valueOf(SafeParcelReader.readDouble(r13, r6))));
        goto L27
    L33:
        zaJ(r11, r9, FastJsonResponse.zaD(r9, Float.valueOf(SafeParcelReader.readFloat(r13, r6))));
        goto L27
    L34:
        zaJ(r11, r9, FastJsonResponse.zaD(r9, Long.valueOf(SafeParcelReader.readLong(r13, r6))));
        goto L27
    L35:
        zaJ(r11, r9, FastJsonResponse.zaD(r9, SafeParcelReader.createBigInteger(r13, r6)));
        goto L27
    L36:
        zaJ(r11, r9, FastJsonResponse.zaD(r9, Integer.valueOf(SafeParcelReader.readInt(r13, r6))));
        goto L27
    L18:
        StringBuilder r110 = new StringBuilder(String.valueOf(r10).length() + 25);
        r110.append("Unknown field out type = ");
        r110.append(r10);
        throw new IllegalArgumentException(r110.toString());
    L21:
        throw new IllegalArgumentException("Method does not accept concrete type.");
    L38:
        if (r9.zad == false) goto L60;
        r11.append("[");
        switch(r9.zac) {
            case 0: goto L57;
            case 1: goto L56;
            case 2: goto L55;
            case 3: goto L54;
            case 4: goto L53;
            case 5: goto L52;
            case 6: goto L51;
            case 7: goto L50;
            case 8: goto L49;
            case 9: goto L49;
            case 10: goto L49;
            case 11: goto L43;
            default: goto L42;
        };
    L43:
        Parcel[] r20 = SafeParcelReader.createParcelArray(r13, r6);
        int r21 = r20.length;
        int r22 = 0;
    L44:
        if (r22 >= r21) goto L58;
        if (r22 <= 0) goto L47;
        r11.append(",");
    L47:
        r20[r22].setDataPosition(0);
        zaH(r11, r9.zag(), r20[r22]);
        r22 = r22 + 1;
    L58:
        r11.append("]");
        goto L27
    L50:
        ArrayUtils.writeStringArray(r11, SafeParcelReader.createStringArray(r13, r6));
        goto L58
    L51:
        ArrayUtils.writeArray(r11, SafeParcelReader.createBooleanArray(r13, r6));
        goto L58
    L52:
        ArrayUtils.writeArray(r11, SafeParcelReader.createBigDecimalArray(r13, r6));
        goto L58
    L53:
        ArrayUtils.writeArray(r11, SafeParcelReader.createDoubleArray(r13, r6));
        goto L58
    L54:
        ArrayUtils.writeArray(r11, SafeParcelReader.createFloatArray(r13, r6));
        goto L58
    L55:
        ArrayUtils.writeArray(r11, SafeParcelReader.createLongArray(r13, r6));
        goto L58
    L56:
        ArrayUtils.writeArray(r11, SafeParcelReader.createBigIntegerArray(r13, r6));
        goto L58
    L57:
        ArrayUtils.writeArray(r11, SafeParcelReader.createIntArray(r13, r6));
        goto L58
    L42:
        throw new IllegalStateException("Unknown field type out.");
    L49:
        throw new UnsupportedOperationException("List of type BASE64, BASE64_URL_SAFE, or STRING_MAP is not supported");
    L60:
        switch(r9.zac) {
            case 0: goto L81;
            case 1: goto L80;
            case 2: goto L79;
            case 3: goto L78;
            case 4: goto L77;
            case 5: goto L76;
            case 6: goto L75;
            case 7: goto L74;
            case 8: goto L73;
            case 9: goto L72;
            case 10: goto L64;
            case 11: goto L63;
            default: goto L62;
        };
    L63:
        Parcel r23 = SafeParcelReader.createParcel(r13, r6);
        r23.setDataPosition(0);
        zaH(r11, r9.zag(), r23);
        goto L27
    L64:
        Bundle r24 = SafeParcelReader.createBundle(r13, r6);
        Set<String> r25 = r24.keySet();
        r11.append("{");
        Iterator<String> r26 = r25.iterator();
        boolean r27 = true;
    L66:
        if (r26.hasNext() == false) goto L71;
        String r28 = r26.next();
        if (r27 == true) goto L70;
        r11.append(",");
    L70:
        r11.append("\"");
        r11.append(r28);
        r11.append("\":\"");
        r11.append(JsonUtils.escapeString(r24.getString(r28)));
        r11.append("\"");
        r27 = false;
        goto L66
    L71:
        r11.append("}");
        goto L27
    L72:
        byte[] r29 = SafeParcelReader.createByteArray(r13, r6);
        r11.append("\"");
        r11.append(Base64Utils.encodeUrlSafe(r29));
        r11.append("\"");
        goto L27
    L73:
        byte[] r30 = SafeParcelReader.createByteArray(r13, r6);
        r11.append("\"");
        r11.append(Base64Utils.encode(r30));
        r11.append("\"");
        goto L27
    L74:
        String r31 = SafeParcelReader.createString(r13, r6);
        r11.append("\"");
        r11.append(JsonUtils.escapeString(r31));
        r11.append("\"");
        goto L27
    L75:
        r11.append(SafeParcelReader.readBoolean(r13, r6));
        goto L27
    L76:
        r11.append(SafeParcelReader.createBigDecimal(r13, r6));
        goto L27
    L77:
        r11.append(SafeParcelReader.readDouble(r13, r6));
        goto L27
    L78:
        r11.append(SafeParcelReader.readFloat(r13, r6));
        goto L27
    L79:
        r11.append(SafeParcelReader.readLong(r13, r6));
        goto L27
    L80:
        r11.append(SafeParcelReader.createBigInteger(r13, r6));
        goto L27
    L81:
        r11.append(SafeParcelReader.readInt(r13, r6));
        goto L27
    L62:
        throw new IllegalStateException("Unknown field type out");
    L83:
        if (r13.dataPosition() != r15) goto L86;
        r11.append('}');
        return;
    L86:
        StringBuilder r32 = new StringBuilder(String.valueOf(r15).length() + 26);
        r32.append("Overread allowed size end=");
        r32.append(r15);
        throw new SafeParcelReader.ParseException(r32.toString(), r13);
    }

    private static final void zaI(StringBuilder r3, int r4, @Nullable Object r5) {
        switch(r4) {
            case 0: goto L16;
            case 1: goto L16;
            case 2: goto L16;
            case 3: goto L16;
            case 4: goto L16;
            case 5: goto L16;
            case 6: goto L16;
            case 7: goto L14;
            case 8: goto L12;
            case 9: goto L10;
            case 10: goto L8;
            case 11: goto L7;
            default: goto L4;
        };
    L4:
        StringBuilder r6 = new StringBuilder(String.valueOf(r4).length() + 15);
        r6.append("Unknown type = ");
        r6.append(r4);
        throw new IllegalArgumentException(r6.toString());
    L8:
        MapUtils.writeStringMapToJson(r3, (HashMap) Preconditions.checkNotNull(r5));
        return;
    L10:
        r3.append("\"");
        r3.append(Base64Utils.encodeUrlSafe((byte[]) r5));
        r3.append("\"");
        return;
    L12:
        r3.append("\"");
        r3.append(Base64Utils.encode((byte[]) r5));
        r3.append("\"");
        return;
    L14:
        r3.append("\"");
        r3.append(JsonUtils.escapeString(Preconditions.checkNotNull(r5).toString()));
        r3.append("\"");
        return;
    L16:
        r3.append(r5);
        return;
    L7:
        throw new IllegalArgumentException("Method does not accept concrete type.");
    }

    private static final void zaJ(StringBuilder r4, FastJsonResponse.Field r5, Object r6) {
        if (r5.zab == false) goto L11;
        ArrayList r7 = (ArrayList) r6;
        r4.append("[");
        int r3 = r7.size();
        int r8 = 0;
    L5:
        if (r8 >= r3) goto L9;
        if (r8 == 0) goto L8;
        r4.append(",");
    L8:
        zaI(r4, r5.zaa, r7.get(r8));
        r8 = r8 + 1;
        goto L5
    L9:
        r4.append("]");
        return;
    L11:
        zaI(r4, r5.zaa, r6);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final <T extends FastJsonResponse> void addConcreteTypeArrayInternal(@NonNull FastJsonResponse.Field r4, @NonNull String r5, @Nullable ArrayList<T> r6) {
        zaG(r4);
        ArrayList r7 = new ArrayList();
        ((ArrayList) Preconditions.checkNotNull(r6)).size();
        int r3 = r6.size();
        int r8 = 0;
    L3:
        if (r8 >= r3) goto L5;
        r7.add(((SafeParcelResponse) r6.get(r8)).zaE());
        r8 = r8 + 1;
        goto L3
    L5:
        SafeParcelWriter.writeParcelList(this.zab, r4.getSafeParcelableFieldId(), r7, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final <T extends FastJsonResponse> void addConcreteTypeInternal(@NonNull FastJsonResponse.Field r3, @NonNull String r4, @NonNull T r5) {
        zaG(r3);
        Parcel r6 = ((SafeParcelResponse) r5).zaE();
        SafeParcelWriter.writeParcel(this.zab, r3.getSafeParcelableFieldId(), r6, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    @Nullable
    public final Map<String, FastJsonResponse.Field<?, ?>> getFieldMappings() {
        zan r3 = this.zad;
        if (r3 != null) goto L7;
        return null;
    L7:
        return r3.zad((String) Preconditions.checkNotNull(this.zae));
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse, com.google.android.gms.common.server.response.FastJsonResponse
    @NonNull
    public final Object getValueObject(@NonNull String r3) {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse, com.google.android.gms.common.server.response.FastJsonResponse
    public final boolean isPrimitiveFieldSet(@NonNull String r3) {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final void setBooleanInternal(@NonNull FastJsonResponse.Field<?, ?> r3, @NonNull String r4, boolean r5) {
        zaG(r3);
        SafeParcelWriter.writeBoolean(this.zab, r3.getSafeParcelableFieldId(), r5);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final void setDecodedBytesInternal(@NonNull FastJsonResponse.Field<?, ?> r3, @NonNull String r4, @Nullable byte[] r5) {
        zaG(r3);
        SafeParcelWriter.writeByteArray(this.zab, r3.getSafeParcelableFieldId(), r5, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final void setIntegerInternal(@NonNull FastJsonResponse.Field<?, ?> r3, @NonNull String r4, int r5) {
        zaG(r3);
        SafeParcelWriter.writeInt(this.zab, r3.getSafeParcelableFieldId(), r5);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final void setLongInternal(@NonNull FastJsonResponse.Field<?, ?> r3, @NonNull String r4, long r5) {
        zaG(r3);
        SafeParcelWriter.writeLong(this.zab, r3.getSafeParcelableFieldId(), r5);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final void setStringInternal(@NonNull FastJsonResponse.Field<?, ?> r3, @NonNull String r4, @Nullable String r5) {
        zaG(r3);
        SafeParcelWriter.writeString(this.zab, r3.getSafeParcelableFieldId(), r5, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final void setStringMapInternal(@NonNull FastJsonResponse.Field<?, ?> r4, @NonNull String r5, @Nullable Map<String, String> r6) {
        zaG(r4);
        Bundle r7 = new Bundle();
        Iterator r3 = ((Map) Preconditions.checkNotNull(r6)).keySet().iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        String r8 = (String) r3.next();
        r7.putString(r8, r6.get(r8));
        goto L4
    L6:
        SafeParcelWriter.writeBundle(this.zab, r4.getSafeParcelableFieldId(), r7, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final void setStringsInternal(@NonNull FastJsonResponse.Field<?, ?> r4, @NonNull String r5, @Nullable ArrayList<String> r6) {
        zaG(r4);
        int r7 = ((ArrayList) Preconditions.checkNotNull(r6)).size();
        String[] r3 = new String[r7];
        int r8 = 0;
    L3:
        if (r8 >= r7) goto L5;
        r3[r8] = r6.get(r8);
        r8 = r8 + 1;
        goto L3
    L5:
        SafeParcelWriter.writeStringArray(this.zab, r4.getSafeParcelableFieldId(), r3, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    @NonNull
    public final String toString() {
        zan r3 = this.zad;
        Preconditions.checkNotNull(r3, "Cannot convert to JSON on client side.");
        Parcel r4 = zaE();
        r4.setDataPosition(0);
        StringBuilder r5 = new StringBuilder(100);
        zaH(r5, (Map) Preconditions.checkNotNull(r3.zad((String) Preconditions.checkNotNull(this.zae))), r4);
        return r5.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel r6, int r7) {
        int r3 = this.zaa;
        int r4 = SafeParcelWriter.beginObjectHeader(r6);
        SafeParcelWriter.writeInt(r6, 1, r3);
        SafeParcelWriter.writeParcel(r6, 2, zaE(), false);
        int r5 = this.zac;
        if (r5 == 0) goto L7;
        if (r5 == 1) goto L6;
        zan r8 = this.zad;
    L8:
        SafeParcelWriter.writeParcelable(r6, 3, r8, r7, false);
        SafeParcelWriter.finishObjectHeader(r6, r4);
        return;
    L6:
        r8 = this.zad;
        goto L8
    L7:
        r8 = null;
        goto L8
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final void zaA(@NonNull FastJsonResponse.Field r3, @NonNull String r4, @Nullable BigDecimal r5) {
        zaG(r3);
        SafeParcelWriter.writeBigDecimal(this.zab, r3.getSafeParcelableFieldId(), r5, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final void zaB(@NonNull FastJsonResponse.Field r4, @NonNull String r5, @Nullable ArrayList r6) {
        zaG(r4);
        int r7 = ((ArrayList) Preconditions.checkNotNull(r6)).size();
        BigDecimal[] r3 = new BigDecimal[r7];
        int r8 = 0;
    L3:
        if (r8 >= r7) goto L5;
        r3[r8] = (BigDecimal) r6.get(r8);
        r8 = r8 + 1;
        goto L3
    L5:
        SafeParcelWriter.writeBigDecimalArray(this.zab, r4.getSafeParcelableFieldId(), r3, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final void zaC(@NonNull FastJsonResponse.Field r4, @NonNull String r5, @Nullable ArrayList r6) {
        zaG(r4);
        int r7 = ((ArrayList) Preconditions.checkNotNull(r6)).size();
        boolean[] r3 = new boolean[r7];
        int r8 = 0;
    L3:
        if (r8 >= r7) goto L5;
        r3[r8] = ((Boolean) r6.get(r8)).booleanValue();
        r8 = r8 + 1;
        goto L3
    L5:
        SafeParcelWriter.writeBooleanArray(this.zab, r4.getSafeParcelableFieldId(), r3, true);
    }

    @NonNull
    public final Parcel zaE() {
        int r3 = this.zaf;
        if (r3 != 0) goto L5;
        Parcel r4 = this.zab;
        int r5 = SafeParcelWriter.beginObjectHeader(r4);
        this.zag = r5;
        SafeParcelWriter.finishObjectHeader(r4, r5);
        this.zaf = 2;
    L10:
        return this.zab;
    L5:
        if (r3 != 1) goto L10;
        SafeParcelWriter.finishObjectHeader(this.zab, this.zag);
        this.zaf = 2;
        goto L10
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final void zas(@NonNull FastJsonResponse.Field r4, @NonNull String r5, @Nullable ArrayList r6) {
        zaG(r4);
        int r7 = ((ArrayList) Preconditions.checkNotNull(r6)).size();
        int[] r3 = new int[r7];
        int r8 = 0;
    L3:
        if (r8 >= r7) goto L5;
        r3[r8] = ((Integer) r6.get(r8)).intValue();
        r8 = r8 + 1;
        goto L3
    L5:
        SafeParcelWriter.writeIntArray(this.zab, r4.getSafeParcelableFieldId(), r3, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final void zat(@NonNull FastJsonResponse.Field r3, @NonNull String r4, @Nullable BigInteger r5) {
        zaG(r3);
        SafeParcelWriter.writeBigInteger(this.zab, r3.getSafeParcelableFieldId(), r5, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final void zau(@NonNull FastJsonResponse.Field r4, @NonNull String r5, @Nullable ArrayList r6) {
        zaG(r4);
        int r7 = ((ArrayList) Preconditions.checkNotNull(r6)).size();
        BigInteger[] r3 = new BigInteger[r7];
        int r8 = 0;
    L3:
        if (r8 >= r7) goto L5;
        r3[r8] = (BigInteger) r6.get(r8);
        r8 = r8 + 1;
        goto L3
    L5:
        SafeParcelWriter.writeBigIntegerArray(this.zab, r4.getSafeParcelableFieldId(), r3, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final void zav(@NonNull FastJsonResponse.Field r5, @NonNull String r6, @Nullable ArrayList r7) {
        zaG(r5);
        int r8 = ((ArrayList) Preconditions.checkNotNull(r7)).size();
        long[] r3 = new long[r8];
        int r4 = 0;
    L3:
        if (r4 >= r8) goto L5;
        r3[r4] = ((Long) r7.get(r4)).longValue();
        r4 = r4 + 1;
        goto L3
    L5:
        SafeParcelWriter.writeLongArray(this.zab, r5.getSafeParcelableFieldId(), r3, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final void zaw(@NonNull FastJsonResponse.Field r3, @NonNull String r4, float r5) {
        zaG(r3);
        SafeParcelWriter.writeFloat(this.zab, r3.getSafeParcelableFieldId(), r5);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final void zax(@NonNull FastJsonResponse.Field r4, @NonNull String r5, @Nullable ArrayList r6) {
        zaG(r4);
        int r7 = ((ArrayList) Preconditions.checkNotNull(r6)).size();
        float[] r3 = new float[r7];
        int r8 = 0;
    L3:
        if (r8 >= r7) goto L5;
        r3[r8] = ((Float) r6.get(r8)).floatValue();
        r8 = r8 + 1;
        goto L3
    L5:
        SafeParcelWriter.writeFloatArray(this.zab, r4.getSafeParcelableFieldId(), r3, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final void zay(@NonNull FastJsonResponse.Field r3, @NonNull String r4, double r5) {
        zaG(r3);
        SafeParcelWriter.writeDouble(this.zab, r3.getSafeParcelableFieldId(), r5);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final void zaz(@NonNull FastJsonResponse.Field r5, @NonNull String r6, @Nullable ArrayList r7) {
        zaG(r5);
        int r8 = ((ArrayList) Preconditions.checkNotNull(r7)).size();
        double[] r3 = new double[r8];
        int r4 = 0;
    L3:
        if (r4 >= r8) goto L5;
        r3[r4] = ((Double) r7.get(r4)).doubleValue();
        r4 = r4 + 1;
        goto L3
    L5:
        SafeParcelWriter.writeDoubleArray(this.zab, r5.getSafeParcelableFieldId(), r3, true);
    }

    private SafeParcelResponse(SafeParcelable r4, zan r5, String r6) {
        this.zaa = 1;
        Parcel r3 = Parcel.obtain();
        this.zab = r3;
        r4.writeToParcel(r3, 0);
        this.zac = 1;
        this.zad = (zan) Preconditions.checkNotNull(r5);
        this.zae = (String) Preconditions.checkNotNull(r6);
        this.zaf = 2;
    }

    public SafeParcelResponse(zan r3, String r4) {
        this.zaa = 1;
        this.zab = Parcel.obtain();
        this.zac = 0;
        this.zad = (zan) Preconditions.checkNotNull(r3);
        this.zae = (String) Preconditions.checkNotNull(r4);
        this.zaf = 0;
    }
}
