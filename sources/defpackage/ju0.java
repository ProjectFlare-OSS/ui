package defpackage;

import android.graphics.Color;
import android.webkit.WebView;
import androidx.preference.PreferenceCategory;
import androidx.preference.PreferenceGroup;
import com.tombayley.volumepanel.R;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import org.chromium.support_lib_boundary.ProfileStoreBoundaryInterface;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class ju0 implements je0, z74, xe0, t80, sh1, id4, lo3, xg3 {
    public final /* synthetic */ int a;
    public static final ju0 b = new ju0(1);
    public static final ju0 c = new ju0(2);
    public static final ju0 d = new ju0(3);
    public static final ju0 e = new ju0(4);
    public static final /* synthetic */ ju0 f = new ju0(5);
    public static final ju0 g = new ju0(7);
    public static final ju0 h = new ju0(8);
    public static final ju0 i = new ju0(9);
    public static final f23 j = new f23(Float.NaN, Float.NaN, Float.NaN, Float.NaN);
    public static final ju0 k = new ju0(12);
    public static final String[] l = new String[0];
    public static final ju0 m = new ju0(14);
    public static final /* synthetic */ ju0 n = new ju0(15);
    public static final /* synthetic */ ju0 o = new ju0(17);
    public static final ju0 p = new ju0(18);
    public static final ju0 q = new ju0(19);
    public static final dh3 r = new dh3(null, null, null, null, null);
    public static final ju0 s = new ju0(20);
    public static final ju0 t = new ju0(21);
    public static final ju0 u = new ju0(22);
    public static final ju0 v = new ju0(23);
    public static final ju0 w = new ju0(24);
    public static final ju0 x = new ju0(25);
    public static final ju0 y = new ju0(26);
    public static final ju0 z = new ju0(27);
    public static final ju0 A = new ju0(28);
    public static final ju0 B = new ju0(29);

    public /* synthetic */ ju0(int i2) {
        this.a = i2;
    }

    public static gl0 a(xg3 xg3Var, ce0 ce0Var, o81 o81Var) {
        xg3Var.getClass();
        return new gl0(new rz0(xg3Var, yc.o, o81Var), ei4.r(new i5(cw0.a, null, 10)), new m51(11), ce0Var);
    }

    public static void d(PreferenceGroup preferenceGroup, s42 s42Var) {
        preferenceGroup.getClass();
        s42Var.getClass();
        ArrayList arrayListM = vk5.m(wg3.class);
        ArrayList arrayListM2 = vk5.m(k63.class);
        ArrayList arrayListM3 = vk5.m(j63.class);
        int size = preferenceGroup.O.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object objM = preferenceGroup.M(i2);
            objM.getClass();
            if (objM instanceof PreferenceCategory) {
                d((PreferenceGroup) objM, s42Var);
            }
            if (objM instanceof li1) {
                li1 li1Var = (li1) objM;
                jg jgVarB = li1Var.b();
                String str = (String) jgVarB.c;
                if (str == null) {
                    um1.w("customStyleDataKey");
                    throw null;
                }
                boolean zContains = arrayListM.contains(str);
                String str2 = (String) jgVarB.c;
                if (!zContains) {
                    if (str2 == null) {
                        um1.w("customStyleDataKey");
                        throw null;
                    }
                    throw new RuntimeException(cs3.B("\n                            Keys incorrectly configured. Make sure they match.\n                            Key = " + str2 + "\n                        "));
                }
                if (str2 == null) {
                    um1.w("customStyleDataKey");
                    throw null;
                }
                boolean zContains2 = arrayListM3.contains(str2);
                String str3 = (String) jgVarB.c;
                if (str3 == null) {
                    um1.w("customStyleDataKey");
                    throw null;
                }
                boolean zContains3 = arrayListM2.contains(str3);
                if (zContains2) {
                    jgVarB.b = s42Var;
                    li1Var.a(ki1.a);
                } else if (zContains3) {
                    jgVarB.b = s42Var;
                    li1Var.a(ki1.b);
                } else {
                    li1Var.a(ki1.c);
                }
            }
        }
    }

    public static void z(PreferenceGroup preferenceGroup) {
        preferenceGroup.getClass();
        int size = preferenceGroup.O.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object objM = preferenceGroup.M(i2);
            objM.getClass();
            if (objM instanceof PreferenceCategory) {
                z((PreferenceGroup) objM);
            }
            if (objM instanceof sl2) {
                ((sl2) objM).setIsLocked(false);
            }
        }
    }

    public boolean b() {
        return this instanceof a42;
    }

    public void c(float f2, float f3, float f4, hj3 hj3Var) {
        hj3Var.c(f2, 0.0f);
    }

    @Override // defpackage.id4
    public WebViewProviderBoundaryInterface createWebView(WebView webView) {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // defpackage.sh1
    public int e() {
        return R.drawable.one_ui_4_volume_voice_call;
    }

    @Override // defpackage.sh1
    public int f(int i2) {
        return i2 == 0 ? R.drawable.one_ui_4_volume_ring_0 : (1 > i2 || i2 >= 51) ? R.drawable.one_ui_4_volume_ring_2 : R.drawable.one_ui_4_volume_ring_1;
    }

    @Override // defpackage.sh1
    public int g() {
        return R.drawable.one_ui_4_volume_ring_vibrate;
    }

    @Override // defpackage.xg3
    public /* bridge */ /* synthetic */ Object getDefaultValue() {
        return r;
    }

    @Override // defpackage.id4
    public ProfileStoreBoundaryInterface getProfileStore() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // defpackage.id4
    public StaticsBoundaryInterface getStatics() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // defpackage.id4
    public WebkitToCompatConverterBoundaryInterface getWebkitToCompatConverter() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // defpackage.sh1
    public int h(int i2) {
        return i2 == 0 ? R.drawable.ic_one_ui_brightness_off : R.drawable.ic_one_ui_brightness;
    }

    @Override // defpackage.je0
    public Object i(Object obj) {
        switch (this.a) {
            case 2:
                return (v53) obj;
            default:
                ((c73) obj).close();
                return null;
        }
    }

    @Override // defpackage.sh1
    public int j(int i2) {
        return i2 == 0 ? R.drawable.one_ui_4_volume_media_bt_off : R.drawable.one_ui_4_volume_media_bt;
    }

    @Override // defpackage.sh1
    public int k(int i2) {
        return i2 == 0 ? R.drawable.one_ui_4_volume_system_off : R.drawable.one_ui_4_volume_system;
    }

    @Override // defpackage.id4
    public void l(rl5 rl5Var, qs3 qs3Var) {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // defpackage.sh1
    public int m() {
        return R.drawable.one_ui_4_volume_ring_0;
    }

    @Override // defpackage.sh1
    public int n() {
        return R.drawable.ic_one_ui_settings;
    }

    @Override // defpackage.lo3
    public boolean o(Object obj, Object obj2) {
        return obj == obj2;
    }

    @Override // defpackage.sh1
    public int p(int i2) {
        return i2 == 0 ? R.drawable.ic_android_volume_cast_off : R.drawable.ic_android_volume_cast_connected;
    }

    @Override // defpackage.id4
    public String[] q() {
        return l;
    }

    @Override // defpackage.sh1
    public int r(int i2) {
        return i2 == 0 ? R.drawable.one_ui_4_volume_ringer_mute : R.drawable.one_ui_4_volume_ringer_ring;
    }

    @Override // defpackage.xg3
    public Object readFrom(InputStream inputStream, ee0 ee0Var) throws pf0 {
        try {
            np1 np1Var = np1.d;
            String str = new String(w22.u(inputStream), e20.a);
            np1Var.getClass();
            return (dh3) np1Var.a(dh3.Companion.serializer(), str);
        } catch (Exception e2) {
            throw new pf0("Cannot parse session configs", e2);
        }
    }

    @Override // defpackage.sh1
    public int s() {
        return R.drawable.ic_one_ui_brightness_auto;
    }

    @Override // defpackage.sh1
    public int t(int i2) {
        return i2 == 0 ? R.drawable.ic_one_ui_4_volume_alarm_off : R.drawable.ic_one_ui_4_volume_alarm;
    }

    public String toString() {
        switch (this.a) {
            case 18:
                return "ReferentialEqualityPolicy";
            default:
                return super.toString();
        }
    }

    @Override // defpackage.sh1
    public int u() {
        return R.drawable.ic_one_ui_settings;
    }

    @Override // defpackage.sh1
    public int v(int i2) {
        return i2 == 0 ? R.drawable.one_ui_4_volume_media_0 : (1 > i2 || i2 >= 51) ? R.drawable.one_ui_4_volume_media_2 : R.drawable.one_ui_4_volume_media_1;
    }

    @Override // defpackage.sh1
    public int w() {
        return R.drawable.one_ui_4_volume_voice_call_bt;
    }

    @Override // defpackage.xg3
    public Object writeTo(Object obj, OutputStream outputStream, ee0 ee0Var) throws IOException {
        byte[] bytes = np1.d.b(dh3.Companion.serializer(), (dh3) obj).getBytes(e20.a);
        bytes.getClass();
        ((FileOutputStream) ((dx) outputStream).b).write(bytes);
        return y44.a;
    }

    @Override // defpackage.t80
    public Object x(q7 q7Var) {
        switch (this.a) {
            case 8:
                Object objH = q7Var.h(new kz2(up.class, Executor.class));
                objH.getClass();
                return w22.n((Executor) objH);
            default:
                Object objH2 = q7Var.h(new kz2(q44.class, Executor.class));
                objH2.getClass();
                return w22.n((Executor) objH2);
        }
    }

    @Override // defpackage.z74
    public Object y(kq1 kq1Var, float f2) {
        boolean z2 = kq1Var.K() == 1;
        if (z2) {
            kq1Var.b();
        }
        double dQ = kq1Var.q();
        double dQ2 = kq1Var.q();
        double dQ3 = kq1Var.q();
        double dQ4 = kq1Var.K() == 7 ? kq1Var.q() : 1.0d;
        if (z2) {
            kq1Var.d();
        }
        if (dQ <= 1.0d && dQ2 <= 1.0d && dQ3 <= 1.0d) {
            dQ *= 255.0d;
            dQ2 *= 255.0d;
            dQ3 *= 255.0d;
            if (dQ4 <= 1.0d) {
                dQ4 *= 255.0d;
            }
        }
        return Integer.valueOf(Color.argb((int) dQ4, (int) dQ, (int) dQ2, (int) dQ3));
    }
}
