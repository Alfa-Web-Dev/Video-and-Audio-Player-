package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.logging.Level;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.DataTypes;
import org.jaudiotagger.tag.id3.AbstractTagItem;
import org.jaudiotagger.tag.id3.ID3v23Frames;
import org.jaudiotagger.tag.id3.ID3v24Frames;

/* JADX INFO: loaded from: classes5.dex */
public class FrameBodyTDRC extends AbstractFrameBodyTextInfo implements ID3v24FrameBody {
    private static final int PRECISION_DAY = 3;
    private static final int PRECISION_HOUR = 2;
    private static final int PRECISION_MINUTE = 1;
    private static final int PRECISION_MONTH = 4;
    private static final int PRECISION_SECOND = 0;
    private static final int PRECISION_YEAR = 5;
    private static SimpleDateFormat formatDateIn;
    private static SimpleDateFormat formatDateOut;
    private static SimpleDateFormat formatHoursOut;
    private static SimpleDateFormat formatMonthOut;
    private static SimpleDateFormat formatTimeIn;
    private static SimpleDateFormat formatTimeOut;
    private static SimpleDateFormat formatYearIn;
    private static SimpleDateFormat formatYearOut;
    private static final List<SimpleDateFormat> formatters = null;
    private String date;
    private boolean hoursOnly;
    private boolean monthOnly;
    private String originalID;
    private String time;
    private String year;

    static {
        ArrayList r3 = new ArrayList();
        formatters = r3;
        Locale r4 = Locale.UK;
        r3.add(new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", r4));
        r3.add(new SimpleDateFormat("yyyy-MM-dd'T'HH:mm", r4));
        r3.add(new SimpleDateFormat("yyyy-MM-dd'T'HH", r4));
        r3.add(new SimpleDateFormat("yyyy-MM-dd", r4));
        r3.add(new SimpleDateFormat("yyyy-MM", r4));
        r3.add(new SimpleDateFormat("yyyy", r4));
        formatYearIn = new SimpleDateFormat("yyyy", r4);
        formatDateIn = new SimpleDateFormat("ddMM", r4);
        formatTimeIn = new SimpleDateFormat("HHmm", r4);
        formatYearOut = new SimpleDateFormat("yyyy", r4);
        formatDateOut = new SimpleDateFormat("-MM-dd", r4);
        formatMonthOut = new SimpleDateFormat("-MM", r4);
        formatTimeOut = new SimpleDateFormat("'T'HH:mm", r4);
        formatHoursOut = new SimpleDateFormat("'T'HH", r4);
    }

    public FrameBodyTDRC() {
        this.year = "";
        this.time = "";
        this.date = "";
        this.monthOnly = false;
        this.hoursOnly = false;
    }

    private void extractID3v23Formats(Date r4, int r5) {
        AbstractTagItem.logger.fine("Precision is:" + r5 + "for date:" + r4.toString());
        if (r5 != 5) goto L7;
        setYear(formatDateAsYear(r4));
        return;
    L7:
        if (r5 != 4) goto L11;
        setYear(formatDateAsYear(r4));
        setDate(formatDateAsDate(r4));
        this.monthOnly = true;
        return;
    L11:
        if (r5 != 3) goto L15;
        setYear(formatDateAsYear(r4));
        setDate(formatDateAsDate(r4));
        return;
    L15:
        if (r5 != 2) goto L18;
        setYear(formatDateAsYear(r4));
        setDate(formatDateAsDate(r4));
        setTime(formatDateAsTime(r4));
        this.hoursOnly = true;
        return;
    L18:
        if (r5 != 1) goto L21;
        setYear(formatDateAsYear(r4));
        setDate(formatDateAsDate(r4));
        setTime(formatDateAsTime(r4));
        return;
    L21:
        if (r5 != 0) goto L24;
        setYear(formatDateAsYear(r4));
        setDate(formatDateAsDate(r4));
        setTime(formatDateAsTime(r4));
        return;
    }

    private static synchronized String formatAndParse(SimpleDateFormat r3, SimpleDateFormat r4, String r5) {
        monitor-enter(FrameBodyTDRC.class);
        String r6 = r3.format(r4.parse(r5));     // Catch: Throwable -> L7 ParseException -> L9
        monitor-exit(FrameBodyTDRC.class);
        return r6;
    L9:
        AbstractTagItem.logger.warning("Unable to parse:" + r5);     // Catch: Throwable -> L7
        return "";
    L7:
        th = move-exception;
        throw th;
    }

    private static synchronized String formatDateAsDate(Date r3) {
        monitor-enter(FrameBodyTDRC.class);
        String r4 = formatDateIn.format(r3);     // Catch: Throwable -> L7
        monitor-exit(FrameBodyTDRC.class);
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    private static synchronized String formatDateAsTime(Date r3) {
        monitor-enter(FrameBodyTDRC.class);
        String r4 = formatTimeIn.format(r3);     // Catch: Throwable -> L7
        monitor-exit(FrameBodyTDRC.class);
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    private static synchronized String formatDateAsYear(Date r3) {
        monitor-enter(FrameBodyTDRC.class);
        String r4 = formatYearIn.format(r3);     // Catch: Throwable -> L7
        monitor-exit(FrameBodyTDRC.class);
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    public void findMatchingMaskAndExtractV3Values() {
        int r3 = 0;
    L3:
        List<SimpleDateFormat> r4 = formatters;
        if (r3 >= r4.size()) goto L28;
        SimpleDateFormat r5 = r4.get(r3);     // Catch: NumberFormatException -> L12 ParseException -> L20
        monitor-enter(r5);     // Catch: NumberFormatException -> L12 ParseException -> L20
        Date r6 = r4.get(r3).parse(getText());     // Catch: Throwable -> L14
        monitor-exit(r5);     // Catch: Throwable -> L14
        if (r6 == null) goto L18;
        extractID3v23Formats(r6, r3);     // Catch: NumberFormatException -> L12 ParseException -> L20
        return;
    L14:
        th = move-exception;
        throw th;     // Catch: NumberFormatException -> L12 ParseException -> L20
    L12:
        e = move-exception;
        AbstractTagItem.logger.log(Level.WARNING, "Date Formatter:" + formatters.get(r3).toPattern() + "failed to parse:" + getText() + "with " + e.getMessage(), e);
    L18:
        r3 = r3 + 1;
        goto L3
    }

    public String getDate() {
        return this.date;
    }

    public String getFormattedText() {
        StringBuffer r3 = new StringBuffer();
        if (this.originalID == null) goto L5;
        String r4 = this.year;
        if (r4 == null) goto L12;
        if (r4.trim().isEmpty() == true) goto L12;
        r3.append(formatAndParse(formatYearOut, formatYearIn, this.year));
    L12:
        if (this.date.equals("") == true) goto L18;
        if (isMonthOnly() == false) goto L16;
        r3.append(formatAndParse(formatMonthOut, formatDateIn, this.date));
        goto L18
    L16:
        r3.append(formatAndParse(formatDateOut, formatDateIn, this.date));
    L18:
        if (this.time.equals("") == true) goto L24;
        if (isHoursOnly() == false) goto L22;
        r3.append(formatAndParse(formatHoursOut, formatTimeIn, this.time));
        goto L24
    L22:
        r3.append(formatAndParse(formatTimeOut, formatTimeIn, this.time));
    L24:
        return r3.toString();
    L5:
        return getText();
    }

    @Override // org.jaudiotagger.tag.id3.framebody.AbstractID3v2FrameBody, org.jaudiotagger.tag.id3.AbstractTagItem
    public String getIdentifier() {
        return ID3v24Frames.FRAME_ID_YEAR;
    }

    public String getOriginalID() {
        return this.originalID;
    }

    public String getTime() {
        return this.time;
    }

    public String getYear() {
        return this.year;
    }

    public boolean isHoursOnly() {
        return this.hoursOnly;
    }

    public boolean isMonthOnly() {
        return this.monthOnly;
    }

    public void setDate(String r4) {
        AbstractTagItem.logger.finest("Setting date to:" + r4);
        this.date = r4;
    }

    public void setHoursOnly(boolean r3) {
        this.hoursOnly = r3;
    }

    public void setMonthOnly(boolean r3) {
        this.monthOnly = r3;
    }

    public void setTime(String r4) {
        AbstractTagItem.logger.finest("Setting time to:" + r4);
        this.time = r4;
    }

    public void setYear(String r4) {
        AbstractTagItem.logger.finest("Setting year to" + r4);
        this.year = r4;
    }

    public FrameBodyTDRC(FrameBodyTDRC r3) {
        super(r3);
        this.year = "";
        this.time = "";
        this.date = "";
        this.monthOnly = false;
        this.hoursOnly = false;
    }

    public FrameBodyTDRC(FrameBodyTYER r3) {
        this.year = "";
        this.time = "";
        this.date = "";
        this.monthOnly = false;
        this.hoursOnly = false;
        this.originalID = ID3v23Frames.FRAME_ID_V3_TYER;
        this.year = r3.getText();
        setObjectValue(DataTypes.OBJ_TEXT_ENCODING, (byte) 0);
        setObjectValue(DataTypes.OBJ_TEXT, getFormattedText());
    }

    public FrameBodyTDRC(FrameBodyTIME r3) {
        this.year = "";
        this.time = "";
        this.date = "";
        this.monthOnly = false;
        this.hoursOnly = false;
        this.originalID = ID3v23Frames.FRAME_ID_V3_TIME;
        this.time = r3.getText();
        setHoursOnly(r3.isHoursOnly());
        setObjectValue(DataTypes.OBJ_TEXT_ENCODING, (byte) 0);
        setObjectValue(DataTypes.OBJ_TEXT, getFormattedText());
    }

    public FrameBodyTDRC(FrameBodyTDAT r3) {
        this.year = "";
        this.time = "";
        this.date = "";
        this.monthOnly = false;
        this.hoursOnly = false;
        this.originalID = ID3v23Frames.FRAME_ID_V3_TDAT;
        this.date = r3.getText();
        setMonthOnly(r3.isMonthOnly());
        setObjectValue(DataTypes.OBJ_TEXT_ENCODING, (byte) 0);
        setObjectValue(DataTypes.OBJ_TEXT, getFormattedText());
    }

    public FrameBodyTDRC(FrameBodyTRDA r3) {
        this.year = "";
        this.time = "";
        this.date = "";
        this.monthOnly = false;
        this.hoursOnly = false;
        this.originalID = ID3v23Frames.FRAME_ID_V3_TRDA;
        this.date = r3.getText();
        setObjectValue(DataTypes.OBJ_TEXT_ENCODING, (byte) 0);
        setObjectValue(DataTypes.OBJ_TEXT, getFormattedText());
    }

    public FrameBodyTDRC(byte r3, String r4) {
        super(r3, r4);
        this.year = "";
        this.time = "";
        this.date = "";
        this.monthOnly = false;
        this.hoursOnly = false;
        findMatchingMaskAndExtractV3Values();
    }

    public FrameBodyTDRC(ByteBuffer r3, int r4) throws InvalidTagException {
        super(r3, r4);
        this.year = "";
        this.time = "";
        this.date = "";
        this.monthOnly = false;
        this.hoursOnly = false;
        findMatchingMaskAndExtractV3Values();
    }
}
