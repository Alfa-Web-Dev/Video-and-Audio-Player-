package kotlinx.serialization.internal;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import com.unity3d.ads.metadata.MediationMetaData;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.InternalSerializationApi;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.modules.SerializersModule;
import kotlinx.serialization.modules.SerializersModuleBuildersKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b<\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b'\u0018\u0000*\n\b\u0000\u0010\u0002*\u0004\u0018\u00010\u00012\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000e\u001a\u00028\u0000*\u00020\u00072\u0006\u0010\n\u001a\u00020\tH$¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020\u0001H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0017\u0010\u0016J\u001f\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020\u001aH\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020\u001dH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010!\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020 H\u0014¢\u0006\u0004\b!\u0010\"J\u001f\u0010$\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020#H\u0014¢\u0006\u0004\b$\u0010%J\u001f\u0010'\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020&H\u0014¢\u0006\u0004\b'\u0010(J\u001f\u0010)\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020\u000bH\u0014¢\u0006\u0004\b)\u0010*J\u001f\u0010,\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020+H\u0014¢\u0006\u0004\b,\u0010-J\u001f\u0010/\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020.H\u0014¢\u0006\u0004\b/\u00100J'\u00103\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u00101\u001a\u00020\u00072\u0006\u00102\u001a\u00020\tH\u0014¢\u0006\u0004\b3\u00104J\u001f\u00106\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u00105\u001a\u00020\u0007H\u0014¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u00020\u00032\u0006\u00108\u001a\u00020\u0007H\u0016¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\u0012H\u0016¢\u0006\u0004\b;\u0010\u0006J\u000f\u0010<\u001a\u00020\u0012H\u0016¢\u0006\u0004\b<\u0010\u0006J\u0015\u0010=\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b=\u0010>J\u0015\u0010?\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u001a¢\u0006\u0004\b?\u0010@J\u0015\u0010A\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u001d¢\u0006\u0004\bA\u0010BJ\u0015\u0010C\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\t¢\u0006\u0004\bC\u0010DJ\u0015\u0010E\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020 ¢\u0006\u0004\bE\u0010FJ\u0015\u0010G\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020#¢\u0006\u0004\bG\u0010HJ\u0015\u0010I\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020&¢\u0006\u0004\bI\u0010JJ\u0015\u0010K\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020+¢\u0006\u0004\bK\u0010LJ\u0015\u0010M\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020.¢\u0006\u0004\bM\u0010NJ\u001d\u0010O\u001a\u00020\u00122\u0006\u00101\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\bO\u0010PJ\u0017\u0010Q\u001a\u00020\u00042\u0006\u00108\u001a\u00020\u0007H\u0016¢\u0006\u0004\bQ\u0010RJ\u0015\u0010S\u001a\u00020\u00122\u0006\u00108\u001a\u00020\u0007¢\u0006\u0004\bS\u0010TJ\u0017\u0010U\u001a\u00020\u00122\u0006\u00108\u001a\u00020\u0007H\u0014¢\u0006\u0004\bU\u0010TJ%\u0010V\u001a\u00020\u00122\u0006\u00108\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\bV\u0010WJ%\u0010X\u001a\u00020\u00122\u0006\u00108\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u001a¢\u0006\u0004\bX\u0010YJ%\u0010Z\u001a\u00020\u00122\u0006\u00108\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u001d¢\u0006\u0004\bZ\u0010[J%\u0010\\\u001a\u00020\u00122\u0006\u00108\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\\\u0010]J%\u0010^\u001a\u00020\u00122\u0006\u00108\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020 ¢\u0006\u0004\b^\u0010_J%\u0010`\u001a\u00020\u00122\u0006\u00108\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020#¢\u0006\u0004\b`\u0010aJ%\u0010b\u001a\u00020\u00122\u0006\u00108\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020&¢\u0006\u0004\bb\u0010cJ%\u0010d\u001a\u00020\u00122\u0006\u00108\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020+¢\u0006\u0004\bd\u0010eJ%\u0010f\u001a\u00020\u00122\u0006\u00108\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020.¢\u0006\u0004\bf\u0010gJ\u001d\u0010h\u001a\u00020\u00032\u0006\u00108\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\bh\u0010iJA\u0010m\u001a\u00020\u0012\"\n\b\u0001\u0010j*\u0004\u0018\u00010\u00012\u0006\u00108\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\f\u0010l\u001a\b\u0012\u0004\u0012\u00028\u00010k2\u0006\u0010\u0011\u001a\u00028\u0001H\u0016¢\u0006\u0004\bm\u0010nJA\u0010o\u001a\u00020\u0012\"\b\b\u0001\u0010j*\u00020\u00012\u0006\u00108\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\f\u0010l\u001a\b\u0012\u0004\u0012\u00028\u00010k2\b\u0010\u0011\u001a\u0004\u0018\u00018\u0001H\u0016¢\u0006\u0004\bo\u0010nJ\u0017\u0010q\u001a\u00020\u00122\u0006\u0010p\u001a\u00028\u0000H\u0004¢\u0006\u0004\bq\u0010\u0016J\u000f\u0010r\u001a\u00028\u0000H\u0004¢\u0006\u0004\br\u0010sR$\u0010x\u001a\u0012\u0012\u0004\u0012\u00028\u00000tj\b\u0012\u0004\u0012\u00028\u0000`u8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bv\u0010wR\u0014\u0010|\u001a\u00020y8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bz\u0010{R\u0014\u0010~\u001a\u00028\u00008DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b}\u0010sR\u0017\u0010\u0080\u0001\u001a\u0004\u0018\u00018\u00008DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u007f\u0010s¨\u0006\u0081\u0001"}, d2 = {"Lkotlinx/serialization/internal/TaggedEncoder;", "", "Tag", "Lkotlinx/serialization/encoding/Encoder;", "Lkotlinx/serialization/encoding/CompositeEncoder;", "<init>", "()V", "Lkotlinx/serialization/descriptors/SerialDescriptor;", CampaignEx.JSON_KEY_DESC, "", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "", "c", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Z", "v", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Ljava/lang/Object;", ViewHierarchyConstants.TAG_KEY, "value", "", "r", "(Ljava/lang/Object;Ljava/lang/Object;)V", "n", "(Ljava/lang/Object;)V", "o", CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/Object;I)V", "", "f", "(Ljava/lang/Object;B)V", "", "p", "(Ljava/lang/Object;S)V", "", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/lang/Object;J)V", "", "j", "(Ljava/lang/Object;F)V", "", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/Object;D)V", "e", "(Ljava/lang/Object;Z)V", "", "g", "(Ljava/lang/Object;C)V", "", CampaignEx.JSON_KEY_AD_Q, "(Ljava/lang/Object;Ljava/lang/String;)V", "enumDescriptor", MediationMetaData.KEY_ORDINAL, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/Object;Lkotlinx/serialization/descriptors/SerialDescriptor;I)V", "inlineDescriptor", CampaignEx.JSON_KEY_AD_K, "(Ljava/lang/Object;Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/encoding/Encoder;", "descriptor", "encodeInline", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/encoding/Encoder;", "encodeNotNullMark", "encodeNull", "encodeBoolean", "(Z)V", "encodeByte", "(B)V", "encodeShort", "(S)V", "encodeInt", "(I)V", "encodeLong", "(J)V", "encodeFloat", "(F)V", "encodeDouble", "(D)V", "encodeChar", "(C)V", "encodeString", "(Ljava/lang/String;)V", "encodeEnum", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)V", "beginStructure", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/encoding/CompositeEncoder;", "endStructure", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)V", CmcdData.STREAMING_FORMAT_SS, "encodeBooleanElement", "(Lkotlinx/serialization/descriptors/SerialDescriptor;IZ)V", "encodeByteElement", "(Lkotlinx/serialization/descriptors/SerialDescriptor;IB)V", "encodeShortElement", "(Lkotlinx/serialization/descriptors/SerialDescriptor;IS)V", "encodeIntElement", "(Lkotlinx/serialization/descriptors/SerialDescriptor;II)V", "encodeLongElement", "(Lkotlinx/serialization/descriptors/SerialDescriptor;IJ)V", "encodeFloatElement", "(Lkotlinx/serialization/descriptors/SerialDescriptor;IF)V", "encodeDoubleElement", "(Lkotlinx/serialization/descriptors/SerialDescriptor;ID)V", "encodeCharElement", "(Lkotlinx/serialization/descriptors/SerialDescriptor;IC)V", "encodeStringElement", "(Lkotlinx/serialization/descriptors/SerialDescriptor;ILjava/lang/String;)V", "encodeInlineElement", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Lkotlinx/serialization/encoding/Encoder;", "T", "Lkotlinx/serialization/SerializationStrategy;", "serializer", "encodeSerializableElement", "(Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/SerializationStrategy;Ljava/lang/Object;)V", "encodeNullableSerializableElement", "name", "x", "w", "()Ljava/lang/Object;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "a", "Ljava/util/ArrayList;", "tagStack", "Lkotlinx/serialization/modules/SerializersModule;", "getSerializersModule", "()Lkotlinx/serialization/modules/SerializersModule;", "serializersModule", "t", "currentTag", "u", "currentTagOrNull", "kotlinx-serialization-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@InternalSerializationApi
@SourceDebugExtension
public abstract class TaggedEncoder<Tag> implements Encoder, CompositeEncoder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList f93101a;

    public TaggedEncoder() {
        this.f93101a = new ArrayList();
    }

    private final boolean c(SerialDescriptor r3, int r4) {
        x(v(r3, r4));
        return true;
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public CompositeEncoder beginCollection(SerialDescriptor r3, int r4) {
        return Encoder.DefaultImpls.a(this, r3, r4);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public CompositeEncoder beginStructure(SerialDescriptor r3) {
        Intrinsics.h(r3, "descriptor");
        return this;
    }

    public void d(SerializationStrategy r3, Object r4) {
        Encoder.DefaultImpls.c(this, r3, r4);
    }

    protected void e(Object r3, boolean r4) {
        r(r3, Boolean.valueOf(r4));
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void encodeBoolean(boolean r3) {
        e(w(), r3);
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public final void encodeBooleanElement(SerialDescriptor r3, int r4, boolean r5) {
        Intrinsics.h(r3, "descriptor");
        e(v(r3, r4), r5);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void encodeByte(byte r3) {
        f(w(), r3);
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public final void encodeByteElement(SerialDescriptor r3, int r4, byte r5) {
        Intrinsics.h(r3, "descriptor");
        f(v(r3, r4), r5);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void encodeChar(char r3) {
        g(w(), r3);
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public final void encodeCharElement(SerialDescriptor r3, int r4, char r5) {
        Intrinsics.h(r3, "descriptor");
        g(v(r3, r4), r5);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void encodeDouble(double r3) {
        h(w(), r3);
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public final void encodeDoubleElement(SerialDescriptor r3, int r4, double r5) {
        Intrinsics.h(r3, "descriptor");
        h(v(r3, r4), r5);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void encodeEnum(SerialDescriptor r3, int r4) {
        Intrinsics.h(r3, "enumDescriptor");
        i(w(), r3, r4);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void encodeFloat(float r3) {
        j(w(), r3);
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public final void encodeFloatElement(SerialDescriptor r3, int r4, float r5) {
        Intrinsics.h(r3, "descriptor");
        j(v(r3, r4), r5);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public Encoder encodeInline(SerialDescriptor r3) {
        Intrinsics.h(r3, "descriptor");
        return k(w(), r3);
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public final Encoder encodeInlineElement(SerialDescriptor r3, int r4) {
        Intrinsics.h(r3, "descriptor");
        return k(v(r3, r4), r3.d(r4));
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void encodeInt(int r3) {
        l(w(), r3);
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public final void encodeIntElement(SerialDescriptor r3, int r4, int r5) {
        Intrinsics.h(r3, "descriptor");
        l(v(r3, r4), r5);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void encodeLong(long r3) {
        m(w(), r3);
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public final void encodeLongElement(SerialDescriptor r3, int r4, long r5) {
        Intrinsics.h(r3, "descriptor");
        m(v(r3, r4), r5);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public void encodeNotNullMark() {
        n(t());
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public void encodeNull() {
        o(w());
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public void encodeNullableSerializableElement(SerialDescriptor r3, int r4, SerializationStrategy r5, Object r6) {
        Intrinsics.h(r3, "descriptor");
        Intrinsics.h(r5, "serializer");
        if (c(r3, r4) == false) goto L6;
        d(r5, r6);
        return;
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public void encodeSerializableElement(SerialDescriptor r3, int r4, SerializationStrategy r5, Object r6) {
        Intrinsics.h(r3, "descriptor");
        Intrinsics.h(r5, "serializer");
        if (c(r3, r4) == false) goto L6;
        encodeSerializableValue(r5, r6);
        return;
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public void encodeSerializableValue(SerializationStrategy r3, Object r4) {
        Encoder.DefaultImpls.d(this, r3, r4);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void encodeShort(short r3) {
        p(w(), r3);
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public final void encodeShortElement(SerialDescriptor r3, int r4, short r5) {
        Intrinsics.h(r3, "descriptor");
        p(v(r3, r4), r5);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void encodeString(String r3) {
        Intrinsics.h(r3, "value");
        q(w(), r3);
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public final void encodeStringElement(SerialDescriptor r3, int r4, String r5) {
        Intrinsics.h(r3, "descriptor");
        Intrinsics.h(r5, "value");
        q(v(r3, r4), r5);
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public final void endStructure(SerialDescriptor r3) {
        Intrinsics.h(r3, "descriptor");
        if (this.f93101a.isEmpty() == true) goto L5;
        w();
    L5:
        s(r3);
    }

    protected void f(Object r3, byte r4) {
        r(r3, Byte.valueOf(r4));
    }

    protected void g(Object r3, char r4) {
        r(r3, Character.valueOf(r4));
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public SerializersModule getSerializersModule() {
        return SerializersModuleBuildersKt.a();
    }

    protected void h(Object r3, double r4) {
        r(r3, Double.valueOf(r4));
    }

    protected void i(Object r3, SerialDescriptor r4, int r5) {
        Intrinsics.h(r4, "enumDescriptor");
        r(r3, Integer.valueOf(r5));
    }

    protected void j(Object r3, float r4) {
        r(r3, Float.valueOf(r4));
    }

    protected Encoder k(Object r3, SerialDescriptor r4) {
        Intrinsics.h(r4, "inlineDescriptor");
        x(r3);
        return this;
    }

    protected void l(Object r3, int r4) {
        r(r3, Integer.valueOf(r4));
    }

    protected void m(Object r3, long r4) {
        r(r3, Long.valueOf(r4));
    }

    protected void n(Object r3) {
    }

    protected void o(Object r3) {
        throw new SerializationException("null is not supported");
    }

    protected void p(Object r3, short r4) {
        r(r3, Short.valueOf(r4));
    }

    protected void q(Object r3, String r4) {
        Intrinsics.h(r4, "value");
        r(r3, r4);
    }

    protected void r(Object r3, Object r4) {
        Intrinsics.h(r4, "value");
        throw new SerializationException("Non-serializable " + Reflection.b(r4.getClass()) + " is not supported by " + Reflection.b(getClass()) + " encoder");
    }

    protected void s(SerialDescriptor r3) {
        Intrinsics.h(r3, "descriptor");
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public boolean shouldEncodeElementDefault(SerialDescriptor r3, int r4) {
        return CompositeEncoder.DefaultImpls.a(this, r3, r4);
    }

    protected final Object t() {
        return CollectionsKt.D0(this.f93101a);
    }

    protected final Object u() {
        return CollectionsKt.F0(this.f93101a);
    }

    protected abstract Object v(SerialDescriptor r3, int r4);

    protected final Object w() {
        if (this.f93101a.isEmpty() == true) goto L7;
        ArrayList r3 = this.f93101a;
        return r3.remove(CollectionsKt.p(r3));
    L7:
        throw new SerializationException("No tag in stack for requested element");
    }

    protected final void x(Object r3) {
        this.f93101a.add(r3);
    }
}
