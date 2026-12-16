package androidx.media3.extractor.jpeg;

import androidx.annotation.Nullable;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.XmlPullParserUtil;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: classes2.dex */
final class XmpMotionPhotoDescriptionParser {
    private static final String[] DESCRIPTION_MICRO_VIDEO_OFFSET_ATTRIBUTE_NAMES = null;
    private static final String[] DESCRIPTION_MOTION_PHOTO_PRESENTATION_TIMESTAMP_ATTRIBUTE_NAMES = null;
    private static final String[] MOTION_PHOTO_ATTRIBUTE_NAMES = null;
    private static final String TAG = "MotionPhotoXmpParser";

    static {
        MOTION_PHOTO_ATTRIBUTE_NAMES = new String[]{"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};
        DESCRIPTION_MOTION_PHOTO_PRESENTATION_TIMESTAMP_ATTRIBUTE_NAMES = new String[]{"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};
        DESCRIPTION_MICRO_VIDEO_OFFSET_ATTRIBUTE_NAMES = new String[]{"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};
    }

    private XmpMotionPhotoDescriptionParser() {
    }

    public static boolean isMotionPhotoXmp(@Nullable String r6) {
        if (r6 != null) goto L5;
        return false;
    L5:
        String[] r3 = MOTION_PHOTO_ATTRIBUTE_NAMES;
        int r4 = r3.length;
        int r5 = 0;
    L6:
        if (r5 >= r4) goto L12;
        if (r6.contains(r3[r5] + "=\"1\"") == true) goto L9;
        r5 = r5 + 1;
        goto L6
    L9:
        return true;
    L12:
        return false;
    }

    @Nullable
    public static MotionPhotoDescription parse(String r3) throws IOException {
        return parseInternal(r3);
    L4:
        Log.w(TAG, "Ignoring unexpected XMP metadata");
        return null;
    }

    @Nullable
    private static MotionPhotoDescription parseInternal(String r6) throws XmlPullParserException, IOException {
        XmlPullParser r3 = XmlPullParserFactory.newInstance().newPullParser();
        r3.setInput(new StringReader(r6));
        r3.next();
        if (XmlPullParserUtil.isStartTag(r3, "x:xmpmeta") == false) goto L25;
        ImmutableList<MotionPhotoDescription.ContainerItem> r4 = ImmutableList.F();
        long r5 = -9223372036854775807L;
    L5:
        r3.next();
        if (XmlPullParserUtil.isStartTag(r3, "rdf:Description") == false) goto L12;
        if (parseMotionPhotoFlagFromDescription(r3) == false) goto L9;
        r5 = parseMotionPhotoPresentationTimestampUsFromDescription(r3);
        r4 = parseMicroVideoOffsetFromDescription(r3);
    L18:
        if (XmlPullParserUtil.isEndTag(r3, "x:xmpmeta") == false) goto L5;
        if (r4.isEmpty() == false) goto L23;
        return null;
    L23:
        return new MotionPhotoDescription(r5, r4);
    L9:
        return null;
    L12:
        if (XmlPullParserUtil.isStartTag(r3, "Container:Directory") == false) goto L15;
        r4 = parseMotionPhotoV1Directory(r3, "Container", "Item");
        goto L18
    L15:
        if (XmlPullParserUtil.isStartTag(r3, "GContainer:Directory") == false) goto L18;
        r4 = parseMotionPhotoV1Directory(r3, "GContainer", "GContainerItem");
        goto L18
    L25:
        throw ParserException.createForMalformedContainer("Couldn't find xmp metadata", null);
    }

    private static ImmutableList<MotionPhotoDescription.ContainerItem> parseMicroVideoOffsetFromDescription(XmlPullParser r11) {
        String[] r3 = DESCRIPTION_MICRO_VIDEO_OFFSET_ATTRIBUTE_NAMES;
        int r4 = r3.length;
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L10;
        String r6 = XmlPullParserUtil.getAttributeValue(r11, r3[r5]);
        if (r6 != null) goto L6;
        r5 = r5 + 1;
        goto L3
    L6:
        long r7 = Long.parseLong(r6);
        return ImmutableList.H(new MotionPhotoDescription.ContainerItem("image/jpeg", "Primary", 0, 0), new MotionPhotoDescription.ContainerItem("video/mp4", "MotionPhoto", r7, 0));
    L10:
        return ImmutableList.F();
    }

    private static boolean parseMotionPhotoFlagFromDescription(XmlPullParser r5) {
        String[] r3 = MOTION_PHOTO_ATTRIBUTE_NAMES;
        int r4 = r3.length;
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L11;
        String r7 = XmlPullParserUtil.getAttributeValue(r5, r3[r6]);
        if (r7 != null) goto L7;
        r6 = r6 + 1;
        goto L3
    L7:
        if (Integer.parseInt(r7) != 1) goto L9;
        return true;
    L9:
        return false;
    L11:
        return false;
    }

    private static long parseMotionPhotoPresentationTimestampUsFromDescription(XmlPullParser r7) {
        String[] r3 = DESCRIPTION_MOTION_PHOTO_PRESENTATION_TIMESTAMP_ATTRIBUTE_NAMES;
        int r4 = r3.length;
        int r5 = 0;
    L4:
        if (r5 >= r4) goto L12;
        String r6 = XmlPullParserUtil.getAttributeValue(r7, r3[r5]);
        if (r6 != null) goto L7;
        r5 = r5 + 1;
        goto L4
    L7:
        long r8 = Long.parseLong(r6);
        if (r8 != (-1)) goto L10;
        return -9223372036854775807L;
    L10:
        return r8;
    L12:
        return -9223372036854775807L;
    }

    private static ImmutableList<MotionPhotoDescription.ContainerItem> parseMotionPhotoV1Directory(XmlPullParser r13, String r14, String r15) throws XmlPullParserException, IOException {
        ImmutableList.Builder r3 = ImmutableList.u();
        String r4 = r14 + ":Item";
        String r16 = r14 + ":Directory";
    L3:
        r13.next();
        if (XmlPullParserUtil.isStartTag(r13, r4) == false) goto L19;
        String r7 = XmlPullParserUtil.getAttributeValue(r13, r15 + ":Mime");
        String r8 = XmlPullParserUtil.getAttributeValue(r13, r15 + ":Semantic");
        String r5 = XmlPullParserUtil.getAttributeValue(r13, r15 + ":Length");
        String r6 = XmlPullParserUtil.getAttributeValue(r13, r15 + ":Padding");
        if (r7 == null) goto L17;
        if (r8 == null) goto L17;
        long r9 = 0;
        if (r5 == null) goto L12;
        long r10 = Long.parseLong(r5);
    L13:
        if (r6 == null) goto L15;
        r9 = Long.parseLong(r6);
    L15:
        r3.i(new MotionPhotoDescription.ContainerItem(r7, r8, r10, r9));
        goto L19
    L12:
        r10 = 0;
    L17:
        return ImmutableList.F();
    L19:
        if (XmlPullParserUtil.isEndTag(r13, r16) == false) goto L3;
        return r3.m();
    }
}
