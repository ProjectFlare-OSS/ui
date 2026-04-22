package defpackage;

import android.os.Build;
import com.tombayley.volumepanel.R;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ke1 implements hb0, je0, t80, o73, sh1, z74, xg3, lo3, cy3, u94, wf5 {
    public final /* synthetic */ int a;
    public static final ke1 b = new ke1(1);
    public static final ke1 c = new ke1(2);
    public static final xw d = new xw(7);
    public static final ke1 e = new ke1(4);
    public static final ke1 f = new ke1(5);
    public static final ke1 g = new ke1(6);
    public static final ke1 h = new ke1(7);
    public static final ke1 i = new ke1(8);
    public static final ke1 j = new ke1(10);
    public static final ke1 k = new ke1(11);
    public static final ke1 l = new ke1(12);
    public static final ke1 m = new ke1(13);
    public static final ke1 n = new ke1(14);
    public static final ke1 o = new ke1(15);
    public static final ke1 p = new ke1(16);
    public static final ke1 q = new ke1(17);
    public static final ke1 r = new ke1(18);
    public static final ke1 s = new ke1(19);
    public static final ke1 t = new ke1(20);
    public static final ke1 u = new ke1(21);
    public static final ke1 v = new ke1(22);
    public static final ke1 w = new ke1(23);
    public static final ke1 x = new ke1(24);
    public static final ke1 y = new ke1(25);
    public static final ke1 z = new ke1(26);
    public static final ke1 A = new ke1(27);
    public static final ke1 B = new ke1(28);
    public static final ke1 C = new ke1(29);

    public /* synthetic */ ke1(int i2) {
        this.a = i2;
    }

    public static void A(File file) throws IOException {
        File parentFile = file.getParentFile();
        if (parentFile == null) {
            return;
        }
        if (parentFile.exists() && !parentFile.isDirectory() && um1.d(parentFile.getName(), "firebaseSessions") && !parentFile.delete()) {
            zz0.i(parentFile, "Failed to delete conflicting file: ");
            return;
        }
        if (parentFile.isDirectory()) {
            return;
        }
        if (Build.VERSION.SDK_INT < 26) {
            if (parentFile.mkdirs() || parentFile.isDirectory()) {
                return;
            }
            zz0.i(parentFile, "Failed to create directory: ");
            return;
        }
        try {
            Files.createDirectories(parentFile.toPath(), new FileAttribute[0]);
        } catch (Exception e2) {
            throw new IOException("Failed to create directory: " + parentFile, e2);
        }
    }

    public static gl0 z(xg3 xg3Var, vm2 vm2Var, ce0 ce0Var, o81 o81Var) {
        cw0 cw0Var = cw0.a;
        int i2 = 10;
        ee0 ee0Var = null;
        try {
            System.loadLibrary("datastore_shared_counter");
            return new gl0(new rz0(xg3Var, new eb(13, ce0Var), o81Var), ei4.r(new i5(cw0Var, ee0Var, i2)), vm2Var, ce0Var);
        } catch (SecurityException | UnsatisfiedLinkError unused) {
            return new gl0(new rz0(xg3Var, yc.o, o81Var), ei4.r(new i5(cw0Var, ee0Var, i2)), vm2Var, ce0Var);
        }
    }

    @Override // defpackage.cy3
    public float a() {
        return Float.NaN;
    }

    @Override // defpackage.wf5
    public ah5 b(Class cls) {
        if (!gd5.class.isAssignableFrom(cls)) {
            xw.l("Unsupported message type: ".concat(cls.getName()));
            return null;
        }
        try {
            return (ah5) gd5.m(cls.asSubclass(gd5.class)).j(3);
        } catch (Exception e2) {
            ki4.m("Unable to get message info for ".concat(cls.getName()), e2);
            return null;
        }
    }

    @Override // defpackage.wf5
    /* JADX INFO: renamed from: c */
    public boolean mo25c(Class cls) {
        return gd5.class.isAssignableFrom(cls);
    }

    @Override // defpackage.hb0
    public void configure(jw0 jw0Var) {
        um umVar = um.a;
        up1 up1Var = (up1) jw0Var;
        up1Var.a(ss.class, umVar);
        up1Var.a(yn.class, umVar);
        bn bnVar = bn.a;
        up1Var.a(c02.class, bnVar);
        up1Var.a(po.class, bnVar);
        vm vmVar = vm.a;
        up1Var.a(e40.class, vmVar);
        up1Var.a(zn.class, vmVar);
        tm tmVar = tm.a;
        up1Var.a(nc.class, tmVar);
        up1Var.a(wn.class, tmVar);
        an anVar = an.a;
        up1Var.a(zz1.class, anVar);
        up1Var.a(oo.class, anVar);
        wm wmVar = wm.a;
        up1Var.a(z70.class, wmVar);
        up1Var.a(ao.class, wmVar);
        zm zmVar = zm.a;
        up1Var.a(ty0.class, zmVar);
        up1Var.a(jo.class, zmVar);
        ym ymVar = ym.a;
        up1Var.a(sy0.class, ymVar);
        up1Var.a(io.class, ymVar);
        cn cnVar = cn.a;
        up1Var.a(we2.class, cnVar);
        up1Var.a(ro.class, cnVar);
        xm xmVar = xm.a;
        up1Var.a(cy0.class, xmVar);
        up1Var.a(ho.class, xmVar);
    }

    @Override // defpackage.cy3
    public long d() {
        int i2 = s50.g;
        return s50.f;
    }

    @Override // defpackage.sh1
    public int e() {
        switch (this.a) {
            case 11:
                return R.drawable.ic_android_volume_voice;
            default:
                return R.drawable.ic_one_ui_volume_voice_call;
        }
    }

    @Override // defpackage.sh1
    public int f(int i2) {
        switch (this.a) {
            case 11:
                return R.drawable.ic_android_volume_ring;
            default:
                return i2 == 0 ? R.drawable.ic_one_ui_volume_ring_0 : (1 > i2 || i2 >= 51) ? R.drawable.ic_one_ui_volume_ring_2 : R.drawable.ic_one_ui_volume_ring_1;
        }
    }

    @Override // defpackage.sh1
    public int g() {
        switch (this.a) {
            case 11:
                return R.drawable.ic_vibration;
            default:
                return R.drawable.ic_one_ui_volume_ring_vibrate;
        }
    }

    @Override // defpackage.xg3
    public Object getDefaultValue() {
        return new hc2(true);
    }

    @Override // defpackage.sh1
    public int h(int i2) {
        switch (this.a) {
            case 11:
                return i2 == 0 ? R.drawable.android_brightness_off : R.drawable.android_brightness;
            default:
                return i2 == 0 ? R.drawable.ic_one_ui_brightness_off : R.drawable.ic_one_ui_brightness;
        }
    }

    @Override // defpackage.je0
    public Object i(Object obj) {
        return (c73) obj;
    }

    @Override // defpackage.sh1
    public int j(int i2) {
        switch (this.a) {
            case 11:
                return i2 == 0 ? R.drawable.ic_android_volume_media_bt_mute : R.drawable.ic_android_volume_media_bt;
            default:
                return i2 == 0 ? R.drawable.ic_one_ui_volume_media_bt_mute : R.drawable.ic_one_ui_volume_media_bt;
        }
    }

    @Override // defpackage.sh1
    public int k(int i2) {
        switch (this.a) {
            case 11:
                return i2 == 0 ? R.drawable.ic_android_volume_system_off : R.drawable.ic_android_volume_system;
            default:
                return R.drawable.ic_one_ui_settings;
        }
    }

    @Override // defpackage.u94
    public o81 l(i0 i0Var) {
        if (!i0Var.isAttachedToWindow()) {
            v33 v33Var = new v33();
            b71 b71Var = new b71(i0Var, v33Var, 1);
            i0Var.addOnAttachStateChangeListener(b71Var);
            v33Var.a = new wc(8, i0Var, b71Var);
            return new q(14, v33Var);
        }
        bw1 bw1VarJ = um1.j(i0Var);
        if (bw1VarJ != null) {
            return dk0.e(i0Var, bw1VarJ.getLifecycle());
        }
        mk1.c("View tree for " + i0Var + " has no ViewTreeLifecycleOwner");
        throw new x70();
    }

    @Override // defpackage.sh1
    public int m() {
        switch (this.a) {
            case 11:
                return R.drawable.ic_android_volume_ring_off;
            default:
                return R.drawable.ic_one_ui_volume_ring_mute;
        }
    }

    @Override // defpackage.sh1
    public int n() {
        switch (this.a) {
            case 11:
                return R.drawable.ic_android_settings;
            default:
                return R.drawable.ic_one_ui_settings;
        }
    }

    @Override // defpackage.lo3
    public boolean o(Object obj, Object obj2) {
        return um1.d(obj, obj2);
    }

    @Override // defpackage.sh1
    public int p(int i2) {
        switch (this.a) {
            case 11:
                if (i2 == 0) {
                }
                break;
            default:
                if (i2 == 0) {
                }
                break;
        }
        return R.drawable.ic_android_volume_cast_off;
    }

    @Override // defpackage.cy3
    public ji3 q() {
        return null;
    }

    @Override // defpackage.sh1
    public int r(int i2) {
        switch (this.a) {
            case 11:
                return i2 == 0 ? R.drawable.ic_android_volume_notification_off : R.drawable.ic_android_volume_notification;
            default:
                return i2 == 0 ? R.drawable.ic_one_ui_volume_notifications_mute : R.drawable.ic_one_ui_volume_notifications;
        }
    }

    @Override // defpackage.xg3
    public Object readFrom(InputStream inputStream, ee0 ee0Var) throws pf0 {
        byte[] bArr;
        try {
            uv2 uv2VarO = uv2.o((FileInputStream) inputStream);
            hc2 hc2Var = new hc2(false);
            qv2[] qv2VarArr = (qv2[]) Arrays.copyOf(new qv2[0], 0);
            hc2Var.b();
            if (qv2VarArr.length > 0) {
                qv2 qv2Var = qv2VarArr[0];
                throw null;
            }
            Map mapM = uv2VarO.m();
            mapM.getClass();
            for (Map.Entry entry : mapM.entrySet()) {
                String str = (String) entry.getKey();
                yv2 yv2Var = (yv2) entry.getValue();
                str.getClass();
                yv2Var.getClass();
                int iC = yv2Var.C();
                switch (iC == 0 ? -1 : rv2.a[nm4.q(iC)]) {
                    case -1:
                        throw new pf0("Value case is null.", null);
                    case 0:
                    default:
                        ki4.a();
                        return null;
                    case 1:
                        hc2Var.d(new pv2(str), Boolean.valueOf(yv2Var.t()));
                        break;
                    case 2:
                        hc2Var.d(new pv2(str), Float.valueOf(yv2Var.x()));
                        break;
                    case 3:
                        hc2Var.d(new pv2(str), Double.valueOf(yv2Var.w()));
                        break;
                    case 4:
                        hc2Var.d(new pv2(str), Integer.valueOf(yv2Var.y()));
                        break;
                    case 5:
                        hc2Var.d(new pv2(str), Long.valueOf(yv2Var.z()));
                        break;
                    case 6:
                        pv2 pv2Var = new pv2(str);
                        String strA = yv2Var.A();
                        strA.getClass();
                        hc2Var.d(pv2Var, strA);
                        break;
                    case 7:
                        pv2 pv2Var2 = new pv2(str);
                        km1 km1VarN = yv2Var.B().n();
                        km1VarN.getClass();
                        hc2Var.d(pv2Var2, l50.h0(km1VarN));
                        break;
                    case 8:
                        pv2 pv2Var3 = new pv2(str);
                        jy jyVarU = yv2Var.u();
                        int size = jyVarU.size();
                        if (size == 0) {
                            bArr = nm1.b;
                        } else {
                            byte[] bArr2 = new byte[size];
                            jyVarU.e(size, bArr2);
                            bArr = bArr2;
                        }
                        bArr.getClass();
                        hc2Var.d(pv2Var3, bArr);
                        break;
                    case 9:
                        throw new pf0("Value not set.", null);
                }
            }
            return new hc2(new LinkedHashMap(hc2Var.a()), true);
        } catch (en1 e2) {
            throw new pf0("Unable to parse preferences proto.", e2);
        }
    }

    @Override // defpackage.sh1
    public int s() {
        switch (this.a) {
            case 11:
                return R.drawable.android_brightness_auto;
            default:
                return R.drawable.ic_one_ui_brightness_auto;
        }
    }

    @Override // defpackage.sh1
    public int t(int i2) {
        switch (this.a) {
            case 11:
                if (i2 == 0) {
                }
                break;
            default:
                if (i2 == 0) {
                }
                break;
        }
        return R.drawable.android_volume_alarm_off;
    }

    public String toString() {
        switch (this.a) {
            case 19:
                return "StructuralEqualityPolicy";
            default:
                return super.toString();
        }
    }

    @Override // defpackage.sh1
    public int u() {
        switch (this.a) {
            case 11:
                return R.drawable.ic_sliders_horizontal;
            default:
                return R.drawable.ic_one_ui_settings;
        }
    }

    @Override // defpackage.sh1
    public int v(int i2) {
        switch (this.a) {
            case 11:
                return i2 == 0 ? R.drawable.android_volume_media_off : R.drawable.android_volume_media;
            default:
                return i2 == 0 ? R.drawable.ic_one_ui_volume_media_mute : R.drawable.ic_one_ui_volume_media;
        }
    }

    @Override // defpackage.sh1
    public int w() {
        switch (this.a) {
            case 11:
                return R.drawable.android_volume_voice_call_bluetooth;
            default:
                return R.drawable.ic_one_ui_volume_voice_call_bt;
        }
    }

    @Override // defpackage.xg3
    public Object writeTo(Object obj, OutputStream outputStream, ee0 ee0Var) {
        la1 la1VarA;
        Map mapA = ((hc2) obj).a();
        sv2 sv2VarN = uv2.n();
        for (Map.Entry entry : mapA.entrySet()) {
            pv2 pv2Var = (pv2) entry.getKey();
            Object value = entry.getValue();
            String str = pv2Var.a;
            if (value instanceof Boolean) {
                xv2 xv2VarD = yv2.D();
                boolean zBooleanValue = ((Boolean) value).booleanValue();
                xv2VarD.e();
                yv2.q((yv2) xv2VarD.b, zBooleanValue);
                la1VarA = xv2VarD.a();
            } else if (value instanceof Float) {
                xv2 xv2VarD2 = yv2.D();
                float fFloatValue = ((Number) value).floatValue();
                xv2VarD2.e();
                yv2.r((yv2) xv2VarD2.b, fFloatValue);
                la1VarA = xv2VarD2.a();
            } else if (value instanceof Double) {
                xv2 xv2VarD3 = yv2.D();
                double dDoubleValue = ((Number) value).doubleValue();
                xv2VarD3.e();
                yv2.o((yv2) xv2VarD3.b, dDoubleValue);
                la1VarA = xv2VarD3.a();
            } else if (value instanceof Integer) {
                xv2 xv2VarD4 = yv2.D();
                int iIntValue = ((Number) value).intValue();
                xv2VarD4.e();
                yv2.s((yv2) xv2VarD4.b, iIntValue);
                la1VarA = xv2VarD4.a();
            } else if (value instanceof Long) {
                xv2 xv2VarD5 = yv2.D();
                long jLongValue = ((Number) value).longValue();
                xv2VarD5.e();
                yv2.l((yv2) xv2VarD5.b, jLongValue);
                la1VarA = xv2VarD5.a();
            } else if (value instanceof String) {
                xv2 xv2VarD6 = yv2.D();
                xv2VarD6.e();
                yv2.m((yv2) xv2VarD6.b, (String) value);
                la1VarA = xv2VarD6.a();
            } else if (value instanceof Set) {
                xv2 xv2VarD7 = yv2.D();
                vv2 vv2VarO = wv2.o();
                vv2VarO.e();
                wv2.l((wv2) vv2VarO.b, (Set) value);
                xv2VarD7.e();
                yv2.n((yv2) xv2VarD7.b, (wv2) vv2VarO.a());
                la1VarA = xv2VarD7.a();
            } else {
                if (!(value instanceof byte[])) {
                    xw.p("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                    return null;
                }
                xv2 xv2VarD8 = yv2.D();
                byte[] bArr = (byte[]) value;
                jy jyVarD = jy.d(bArr, 0, bArr.length);
                xv2VarD8.e();
                yv2.p((yv2) xv2VarD8.b, jyVarD);
                la1VarA = xv2VarD8.a();
            }
            sv2VarN.getClass();
            str.getClass();
            sv2VarN.e();
            uv2.l((uv2) sv2VarN.b).put(str, (yv2) la1VarA);
        }
        uv2 uv2Var = (uv2) sv2VarN.a();
        int iA = uv2Var.a(null);
        Logger logger = c50.f;
        if (iA > 4096) {
            iA = 4096;
        }
        c50 c50Var = new c50((dx) outputStream, iA);
        uv2Var.b(c50Var);
        if (c50Var.d > 0) {
            c50Var.k();
        }
        return y44.a;
    }

    @Override // defpackage.t80
    public Object x(q7 q7Var) {
        Object objH = q7Var.h(new kz2(jw1.class, Executor.class));
        objH.getClass();
        return w22.n((Executor) objH);
    }

    @Override // defpackage.z74
    public Object y(kq1 kq1Var, float f2) {
        switch (this.a) {
            case 13:
                return Integer.valueOf(Math.round(sq1.d(kq1Var) * f2));
            case 16:
                return sq1.b(kq1Var, f2);
            default:
                boolean z2 = kq1Var.K() == 1;
                if (z2) {
                    kq1Var.b();
                }
                float fQ = (float) kq1Var.q();
                float fQ2 = (float) kq1Var.q();
                while (kq1Var.n()) {
                    kq1Var.W();
                }
                if (z2) {
                    kq1Var.d();
                }
                return new ed3((fQ / 100.0f) * f2, (fQ2 / 100.0f) * f2);
        }
    }
}
