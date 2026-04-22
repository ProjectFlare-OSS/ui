package defpackage;

import android.database.Cursor;
import android.os.Build;
import android.os.Bundle;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.ListIterator;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class w22 {
    public static boolean b;
    public static sx c;
    public static final rk3[] a = new rk3[1];
    public static final ee0[] d = new ee0[0];
    public static final char[] e = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public static final char[] f = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static final lz3 g = new lz3(0, new long[0], new Object[0]);
    public static final ii4 h = new ii4(19);
    public static final String[] i = {"ga_conversion", "engagement_time_msec", "exposure_time", "ad_event_id", "ad_unit_id", "ga_error", "ga_error_value", "ga_error_length", "ga_event_origin", "ga_screen", "ga_screen_class", "ga_screen_id", "ga_previous_screen", "ga_previous_class", "ga_previous_id", "manual_tracking", "message_device_time", "message_id", "message_name", "message_time", "message_tracking_id", "message_type", "previous_app_version", "previous_os_version", "topic", "update_with_analytics", "previous_first_open_count", "system_app", "system_app_update", "previous_install_count", "ga_event_id", "ga_extra_params_ct", "ga_group_name", "ga_list_length", "ga_index", "ga_event_name", "campaign_info_source", "cached_campaign", "deferred_analytics_collection", "ga_session_number", "ga_session_id", "campaign_extra_referrer", "app_in_background", "firebase_feature_rollouts", "customer_type", "firebase_conversion", "firebase_error", "firebase_error_value", "firebase_error_length", "firebase_event_origin", "firebase_screen", "firebase_screen_class", "firebase_screen_id", "firebase_previous_screen", "firebase_previous_class", "firebase_previous_id", "session_number", "session_id"};
    public static final String[] j = {"_c", "_et", "_xt", "_aeid", "_ai", "_err", "_ev", "_el", "_o", "_sn", "_sc", "_si", "_pn", "_pc", "_pi", "_mst", "_ndt", "_nmid", "_nmn", "_nmt", "_nmtid", "_nmc", "_pv", "_po", "_nt", "_uwa", "_pfo", "_sys", "_sysu", "_pin", "_eid", "_epc", "_gn", "_ll", "_i", "_en", "_cis", "_cc", "_dac", "_sno", "_sid", "_cer", "_aib", "_ffr", "_ct", "_c", "_err", "_ev", "_el", "_o", "_sn", "_sc", "_si", "_pn", "_pc", "_pi", "_sno", "_sid"};
    public static final String[] k = {"items"};
    public static final String[] l = {"affiliation", "coupon", "creative_name", "creative_slot", "currency", "_ct", "discount", "index", "item_id", "item_brand", "item_category", "item_category2", "item_category3", "item_category4", "item_category5", "item_list_name", "item_list_id", "item_name", "item_variant", "location_id", "payment_type", "price", "promotion_id", "promotion_name", "quantity", "shipping", "shipping_tier", "tax", "transaction_id", "value", "item_list", "checkout_step", "checkout_option", "item_location_id"};

    public static void A(int i2, int i3) {
        String strU;
        if (i2 < 0 || i2 >= i3) {
            if (i2 < 0) {
                strU = cf1.U("%s (%s) must not be negative", "index", Integer.valueOf(i2));
            } else {
                if (i3 < 0) {
                    xw.l(pk4.k(i3, "negative size: "));
                    return;
                }
                strU = cf1.U("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i2), Integer.valueOf(i3));
            }
            throw new IndexOutOfBoundsException(strU);
        }
    }

    public static void B(int i2, int i3) {
        if (i2 < 0 || i2 > i3) {
            ki4.o(G(i2, "index", i3));
        }
    }

    public static void C(int i2, int i3) {
        String strE;
        if (i2 < 0 || i2 >= i3) {
            if (i2 < 0) {
                strE = jw.E("%s (%s) must not be negative", "index", Integer.valueOf(i2));
            } else {
                if (i3 < 0) {
                    ki4.c(String.valueOf(i3).length() + 15, i3, "negative size: ");
                    return;
                }
                strE = jw.E("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i2), Integer.valueOf(i3));
            }
            throw new IndexOutOfBoundsException(strE);
        }
    }

    public static void D(int i2, int i3, int i4) {
        if (i2 < 0 || i3 < i2 || i3 > i4) {
            throw new IndexOutOfBoundsException((i2 < 0 || i2 > i4) ? G(i2, "start index", i4) : (i3 < 0 || i3 > i4) ? G(i3, "end index", i4) : cf1.U("end index (%s) must not be less than start index (%s)", Integer.valueOf(i3), Integer.valueOf(i2)));
        }
    }

    public static void E(int i2, int i3, int i4) {
        if (i2 < 0 || i3 < i2 || i3 > i4) {
            throw new IndexOutOfBoundsException((i2 < 0 || i2 > i4) ? F(i2, "start index", i4) : (i3 < 0 || i3 > i4) ? F(i3, "end index", i4) : jw.E("end index (%s) must not be less than start index (%s)", Integer.valueOf(i3), Integer.valueOf(i2)));
        }
    }

    public static String F(int i2, String str, int i3) {
        if (i2 < 0) {
            return jw.E("%s (%s) must not be negative", str, Integer.valueOf(i2));
        }
        if (i3 >= 0) {
            return jw.E("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i2), Integer.valueOf(i3));
        }
        ki4.c(String.valueOf(i3).length() + 15, i3, "negative size: ");
        return null;
    }

    public static String G(int i2, String str, int i3) {
        if (i2 < 0) {
            return cf1.U("%s (%s) must not be negative", str, Integer.valueOf(i2));
        }
        if (i3 >= 0) {
            return cf1.U("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i2), Integer.valueOf(i3));
        }
        xw.l(pk4.k(i3, "negative size: "));
        return null;
    }

    public static sd2 a(xd2 xd2Var) {
        xd2Var.getClass();
        ud2 ud2Var = (ud2) xd2Var;
        int i2 = pl4.b[ud2Var.n.ordinal()];
        if (i2 != 1 && i2 != 2 && i2 != 3 && i2 != 4 && i2 != 5) {
            ki4.a();
            return null;
        }
        int i3 = pl4.a[ud2Var.o.ordinal()];
        if (i3 == 1 || i3 == 2 || i3 == 3 || i3 == 4) {
            return new sd2();
        }
        ki4.a();
        return null;
    }

    public static Bundle b(rr rrVar, o72 o72Var) {
        rrVar.getClass();
        o72Var.getClass();
        Bundle bundle = (Bundle) rrVar.h.get(o72Var.getClass().getName());
        return bundle == null ? new Bundle() : bundle;
    }

    public static Bundle c(fq1 fq1Var) {
        fq1Var.getClass();
        Bundle bundle = new Bundle();
        for (String str : (hx1) fq1Var.a.keySet()) {
            try {
                str.getClass();
                String strS = fq1Var.A(str).s();
                strS.getClass();
                bundle.putString(str, strS);
            } catch (IllegalStateException unused) {
            }
        }
        bundle.remove("max_ad_content_rating");
        return bundle;
    }

    public static String d(fq1 fq1Var, d63 d63Var) {
        fq1Var.getClass();
        if (!fq1Var.a.containsKey("max_ad_content_rating")) {
            return d63Var.a.a;
        }
        String strS = fq1Var.A("max_ad_content_rating").s();
        strS.getClass();
        return strS;
    }

    public static final int e(int i2, int i3) {
        return i2 << (((i3 % 10) * 3) + 1);
    }

    public static String f(byte[] bArr) {
        int length = bArr.length;
        char[] cArr = new char[length + length];
        int i2 = 0;
        for (byte b2 : bArr) {
            char[] cArr2 = f;
            cArr[i2] = cArr2[(b2 & 255) >>> 4];
            cArr[i2 + 1] = cArr2[b2 & 15];
            i2 += 2;
        }
        return new String(cArr);
    }

    public static String g(byte[] bArr) {
        int length = bArr.length;
        StringBuilder sb = new StringBuilder(length + length);
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = (bArr[i2] & 240) >>> 4;
            char[] cArr = e;
            sb.append(cArr[i3]);
            sb.append(cArr[bArr[i2] & 15]);
        }
        return sb.toString();
    }

    public static final int h(rb3 rb3Var, String str) {
        rb3Var.getClass();
        int columnCount = rb3Var.getColumnCount();
        int i2 = 0;
        while (true) {
            if (i2 >= columnCount) {
                i2 = -1;
                break;
            }
            if (str.equals(rb3Var.getColumnName(i2))) {
                break;
            }
            i2++;
        }
        if (i2 >= 0) {
            return i2;
        }
        String strO = s82.o('`', "`", str);
        int columnCount2 = rb3Var.getColumnCount();
        int i3 = 0;
        while (true) {
            if (i3 >= columnCount2) {
                i3 = -1;
                break;
            }
            if (strO.equals(rb3Var.getColumnName(i3))) {
                break;
            }
            i3++;
        }
        if (i3 >= 0) {
            return i3;
        }
        if (Build.VERSION.SDK_INT <= 25 && str.length() != 0) {
            int columnCount3 = rb3Var.getColumnCount();
            String strConcat = ".".concat(str);
            String strO2 = s82.o('`', ".", str);
            for (int i4 = 0; i4 < columnCount3; i4++) {
                String columnName = rb3Var.getColumnName(i4);
                if (columnName.length() >= str.length() + 2 && (is3.F(columnName, strConcat, false) || (columnName.charAt(0) == '`' && is3.F(columnName, strO2, false)))) {
                    return i4;
                }
            }
        }
        return -1;
    }

    public static final long i() {
        return Thread.currentThread().getId();
    }

    public static byte[] j(String str) {
        if (str.length() % 2 != 0) {
            xw.l("Expected a string of even length");
            return null;
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = i2 * 2;
            int iDigit = Character.digit(str.charAt(i3), 16);
            int iDigit2 = Character.digit(str.charAt(i3 + 1), 16);
            if (iDigit == -1 || iDigit2 == -1) {
                xw.l("input is not hexadecimal");
                return null;
            }
            bArr[i2] = (byte) ((iDigit * 16) + iDigit2);
        }
        return bArr;
    }

    public static final void l(lb3 lb3Var) throws Exception {
        lb3Var.getClass();
        mx1 mx1VarI = ei4.i();
        rb3 rb3VarR = lb3Var.R("SELECT name FROM sqlite_master WHERE type = 'trigger'");
        while (rb3VarR.N()) {
            try {
                mx1VarI.add(rb3VarR.C(0));
            } finally {
            }
        }
        rj2.k(rb3VarR, null);
        ListIterator listIterator = ei4.f(mx1VarI).listIterator(0);
        while (true) {
            ff1 ff1Var = (ff1) listIterator;
            if (!ff1Var.hasNext()) {
                return;
            }
            String str = (String) ff1Var.next();
            if (is3.K(str, "room_fts_content_sync_", false)) {
                sg0.v(lb3Var, "DROP TRIGGER IF EXISTS ".concat(str));
            }
        }
    }

    public static final bf0 n(Executor executor) {
        bf0 bf0Var;
        np0 np0Var = executor instanceof np0 ? (np0) executor : null;
        return (np0Var == null || (bf0Var = np0Var.a) == null) ? new yx0(executor) : bf0Var;
    }

    public static synchronized rk3 o() {
        rk3 rk3VarB;
        rk3 rk3Var;
        try {
            rk3[] rk3VarArr = a;
            synchronized (rk3VarArr) {
                try {
                    rk3VarB = rk3VarArr[0];
                    rk3Var = null;
                    if (rk3VarB != null && rk3VarB.a < 0) {
                        rk3VarArr[0] = null;
                        rk3VarB = null;
                    }
                } finally {
                }
            }
            if (rk3VarB == null) {
                if (b) {
                    throw new qf2("The main shell died during initialization");
                }
                b = true;
                if (c == null) {
                    sx sxVar = new sx();
                    sxVar.a = 20L;
                    c = sxVar;
                }
                sx sxVar2 = c;
                sxVar2.getClass();
                try {
                    rk3 rk3VarB2 = sxVar2.b("su");
                    if (rk3VarB2.a >= 1) {
                        rk3Var = rk3VarB2;
                    }
                } catch (qf2 unused) {
                }
                if (rk3Var == null) {
                    synchronized (q74.class) {
                        q74.b = 0;
                    }
                    rk3VarB = sxVar2.b("sh");
                } else {
                    rk3VarB = rk3Var;
                }
                b = false;
            }
        } catch (Throwable th) {
            throw th;
        }
        return rk3VarB;
    }

    public static final int p(rb3 rb3Var, String str) {
        rb3Var.getClass();
        int iH = h(rb3Var, str);
        if (iH >= 0) {
            return iH;
        }
        int columnCount = rb3Var.getColumnCount();
        ArrayList arrayList = new ArrayList(columnCount);
        for (int i2 = 0; i2 < columnCount; i2++) {
            arrayList.add(rb3Var.getColumnName(i2));
        }
        xw.m("Column '", str, "' does not exist. Available columns: [", l50.T(arrayList, null, null, null, 0, null, 63), 93);
        return 0;
    }

    public static final boolean q(float[] fArr) {
        return fArr.length >= 16 && fArr[0] == 1.0f && fArr[1] == 0.0f && fArr[2] == 0.0f && fArr[3] == 0.0f && fArr[4] == 0.0f && fArr[5] == 1.0f && fArr[6] == 0.0f && fArr[7] == 0.0f && fArr[8] == 0.0f && fArr[9] == 0.0f && fArr[10] == 1.0f && fArr[11] == 0.0f && fArr[12] == 0.0f && fArr[13] == 0.0f && fArr[14] == 0.0f && fArr[15] == 1.0f;
    }

    public static boolean r(aq3... aq3VarArr) {
        for (aq3 aq3Var : aq3VarArr) {
            if (aq3Var.isRunning()) {
                return true;
            }
        }
        return false;
    }

    public static final Object s(s83 s83Var, boolean z, boolean z2, q81 q81Var) {
        s83Var.a();
        s83Var.b();
        ye0 ye0Var = (ye0) s83Var.h.get();
        if (ye0Var == null) {
            ye0Var = zv0.a;
        }
        return a74.B(new vj0(ye0Var, s83Var, z2, z, q81Var, null));
    }

    public static final Cursor t(s83 s83Var, x83 x83Var) {
        s83Var.getClass();
        s83Var.a();
        s83Var.b();
        return s83Var.j().y().p(x83Var);
    }

    public static final byte[] u(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.max(UserMetadata.MAX_INTERNAL_KEY_SIZE, inputStream.available()));
        byte[] bArr = new byte[UserMetadata.MAX_INTERNAL_KEY_SIZE];
        int i2 = inputStream.read(bArr);
        while (i2 >= 0) {
            byteArrayOutputStream.write(bArr, 0, i2);
            i2 = inputStream.read(bArr);
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        byteArray.getClass();
        return byteArray;
    }

    public static final z80 v(int i2, a91 a91Var, q90 q90Var) {
        Object objE = q90Var.E();
        if (objE == l90.a) {
            objE = new z80(i2, true, a91Var);
            q90Var.W(objE);
        }
        z80 z80Var = (z80) objE;
        if (!z80Var.c.equals(a91Var)) {
            z80Var.c = a91Var;
            if (z80Var.b) {
                x13 x13Var = z80Var.d;
                if (x13Var != null) {
                    ca0 ca0Var = x13Var.a;
                    if (ca0Var != null) {
                        ca0Var.n(x13Var, null);
                    }
                    z80Var.d = null;
                }
                ArrayList arrayList = z80Var.e;
                if (arrayList != null) {
                    int size = arrayList.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        x13 x13Var2 = (x13) arrayList.get(i3);
                        ca0 ca0Var2 = x13Var2.a;
                        if (ca0Var2 != null) {
                            ca0Var2.n(x13Var2, null);
                        }
                    }
                    arrayList.clear();
                }
            }
        }
        return z80Var;
    }

    public static final String w(Object obj) {
        return (obj.getClass().isAnonymousClass() ? obj.getClass().getName() : obj.getClass().getSimpleName()) + '@' + String.format("%07x", Arrays.copyOf(new Object[]{Integer.valueOf(System.identityHashCode(obj))}, 1));
    }

    public static final void x() {
        throw new UnsupportedOperationException();
    }

    public static Class y(Class cls) {
        return cls == Integer.TYPE ? Integer.class : cls == Float.TYPE ? Float.class : cls == Byte.TYPE ? Byte.class : cls == Double.TYPE ? Double.class : cls == Long.TYPE ? Long.class : cls == Character.TYPE ? Character.class : cls == Boolean.TYPE ? Boolean.class : cls == Short.TYPE ? Short.class : cls == Void.TYPE ? Void.class : cls;
    }

    public static final Object z(ge0 ge0Var) {
        Object obj;
        ye0 context = ge0Var.getContext();
        vl5.n(context);
        ee0 ee0VarT = y25.t(ge0Var);
        kp0 kp0Var = ee0VarT instanceof kp0 ? (kp0) ee0VarT : null;
        lf0 lf0Var = lf0.a;
        y44 y44Var = y44.a;
        if (kp0Var == null) {
            obj = y44Var;
        } else {
            bf0 bf0Var = kp0Var.d;
            if (z34.O(bf0Var, context)) {
                kp0Var.f = y44Var;
                kp0Var.c = 1;
                bf0Var.V(context, kp0Var);
            } else {
                ye0 ye0VarPlus = context.plus(new di4(di4.b));
                kp0Var.f = y44Var;
                kp0Var.c = 1;
                bf0Var.V(ye0VarPlus, kp0Var);
            }
            obj = lf0Var;
        }
        return obj == lf0Var ? obj : y44Var;
    }

    public abstract String k(byte[] bArr, int i2, int i3);

    public abstract int m(String str, byte[] bArr, int i2, int i3);
}
