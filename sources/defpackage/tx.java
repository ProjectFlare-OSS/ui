package defpackage;

import android.graphics.PointF;
import com.tombayley.volumepanel.R;
import java.io.Closeable;
import java.util.concurrent.Executor;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class tx implements je0, q40, xe0, t80, z74, sh1, lo3 {
    public static final tx A;
    public static final tx B;
    public static final tx C;
    public static final tx D;
    public static final tx E;
    public static final tx F;
    public static final ef4 G;
    public static final tx H;
    public static final tx I;
    public static final tx J;
    public static final tx K;
    public static final tx L;
    public static final tx M;
    public static final tx N;
    public static final tx b = new tx(0);
    public static final zs c = new zs(-1.0f, -1.0f);
    public static final zs d = new zs(0.0f, -1.0f);
    public static final zs e = new zs(1.0f, -1.0f);
    public static final zs f = new zs(-1.0f, 0.0f);
    public static final zs g = new zs(0.0f, 0.0f);
    public static final zs h = new zs(1.0f, 0.0f);
    public static final zs i = new zs(-1.0f, 1.0f);
    public static final zs j = new zs(0.0f, 1.0f);
    public static final zs k = new zs(1.0f, 1.0f);
    public static final tx l;
    public static final tx m;
    public static final tx n;
    public static final ee o;
    public static final ee p;
    public static final /* synthetic */ tx q;
    public static final tx r;
    public static final tx s;
    public static final tx t;
    public static final tx u;
    public static final /* synthetic */ tx v;
    public static final tx w;
    public static final tx x;
    public static final /* synthetic */ tx y;
    public static final /* synthetic */ tx z;
    public final /* synthetic */ int a;

    static {
        new ys(-1.0f);
        new ys(0.0f);
        new xs(-1.0f);
        new xs(0.0f);
        new xs(1.0f);
        l = new tx(2);
        m = new tx(3);
        n = new tx(4);
        o = new ee(1);
        p = new ee(2);
        q = new tx(6);
        r = new tx(7);
        s = new tx(8);
        t = new tx(9);
        u = new tx(10);
        v = new tx(11);
        w = new tx(12);
        x = new tx(13);
        y = new tx(14);
        z = new tx(15);
        A = new tx(16);
        B = new tx(17);
        C = new tx(18);
        D = new tx(19);
        E = new tx(20);
        F = new tx(21);
        G = new ef4();
        H = new tx(23);
        I = new tx(24);
        J = new tx(25);
        K = new tx(26);
        L = new tx(27);
        M = new tx(28);
        N = new tx(29);
    }

    public /* synthetic */ tx(int i2) {
        this.a = i2;
    }

    @Override // defpackage.q40
    public void a(Closeable closeable, Throwable th, Throwable th2) {
        m40.a.log(Level.WARNING, "Suppressing exception thrown when closing " + closeable, th2);
    }

    @Override // defpackage.sh1
    public int e() {
        switch (this.a) {
            case 12:
                return R.drawable.ic_one_ui_volume_voice_call;
            default:
                return R.drawable.oxygenos_volume_voice;
        }
    }

    @Override // defpackage.sh1
    public int f(int i2) {
        switch (this.a) {
            case 12:
                return i2 == 0 ? R.drawable.ic_one_ui_volume_ring_0 : (1 > i2 || i2 >= 51) ? R.drawable.ic_one_ui_volume_ring_2 : R.drawable.ic_one_ui_volume_ring_1;
            default:
                return R.drawable.oxygenos_volume_ringer;
        }
    }

    @Override // defpackage.sh1
    public int g() {
        switch (this.a) {
            case 12:
                return R.drawable.ic_one_ui_volume_ring_vibrate;
            default:
                return R.drawable.oxygenos_volume_ringer_vibrate;
        }
    }

    @Override // defpackage.sh1
    public int h(int i2) {
        switch (this.a) {
            case 12:
                return i2 == 0 ? R.drawable.ic_one_ui_brightness_off : R.drawable.ic_one_ui_brightness;
            default:
                return i2 == 0 ? R.drawable.oxygenos_brightness_low : (1 > i2 || i2 >= 34) ? R.drawable.oxygenos_brightness_high : R.drawable.oxygenos_brightness_medium;
        }
    }

    /* JADX WARN: Finally extract failed */
    @Override // defpackage.je0
    public Object i(Object obj) {
        switch (this.a) {
            case 0:
                return obj.toString();
            case 1:
            default:
                ((c73) obj).close();
                return y44.a;
            case 2:
                c73 c73Var = (c73) obj;
                try {
                    ex exVar = new ex();
                    c73Var.h().F(exVar);
                    w13 w13Var = new w13(c73Var.e(), c73Var.d(), exVar, 1);
                    c73Var.close();
                    return w13Var;
                } catch (Throwable th) {
                    c73Var.close();
                    throw th;
                }
        }
    }

    @Override // defpackage.sh1
    public int j(int i2) {
        switch (this.a) {
            case 12:
                return i2 == 0 ? R.drawable.one_ui_3_volume_media_bt_off : R.drawable.one_ui_3_volume_media_bt;
            default:
                return i2 == 0 ? R.drawable.ic_oxygenos_volume_media_bt_mute : R.drawable.ic_oxygenos_volume_media_bt;
        }
    }

    @Override // defpackage.sh1
    public int k(int i2) {
        switch (this.a) {
            case 12:
                return i2 == 0 ? R.drawable.one_ui_3_volume_system_off : R.drawable.one_ui_3_volume_system;
            default:
                return i2 == 0 ? R.drawable.oxygenos_volume_system_mute : R.drawable.oxygenos_volume_system;
        }
    }

    @Override // defpackage.sh1
    public int m() {
        switch (this.a) {
            case 12:
                return R.drawable.ic_one_ui_volume_ring_mute;
            default:
                return R.drawable.oxygenos_volume_ringer_mute;
        }
    }

    @Override // defpackage.sh1
    public int n() {
        switch (this.a) {
            case 12:
                return R.drawable.ic_one_ui_settings;
            default:
                return R.drawable.oxygenos_volume_setting;
        }
    }

    @Override // defpackage.lo3
    public boolean o(Object obj, Object obj2) {
        return false;
    }

    @Override // defpackage.sh1
    public int p(int i2) {
        switch (this.a) {
            case 12:
                return i2 == 0 ? R.drawable.ic_android_volume_cast_off : R.drawable.ic_android_volume_cast_connected;
            default:
                return i2 == 0 ? R.drawable.oxygenos_volume_remote_mute : R.drawable.oxygenos_volume_remote;
        }
    }

    @Override // defpackage.sh1
    public int r(int i2) {
        switch (this.a) {
            case 12:
                return i2 == 0 ? R.drawable.ic_one_ui_volume_notifications_mute : R.drawable.ic_one_ui_volume_notifications;
            default:
                return i2 == 0 ? R.drawable.ic_android_volume_notification_off : R.drawable.ic_android_volume_notification;
        }
    }

    @Override // defpackage.sh1
    public int s() {
        switch (this.a) {
            case 12:
                return R.drawable.ic_one_ui_brightness_auto;
            default:
                return R.drawable.oxygenos_brightness_auto;
        }
    }

    @Override // defpackage.sh1
    public int t(int i2) {
        switch (this.a) {
            case 12:
                return i2 == 0 ? R.drawable.android_volume_alarm_off : R.drawable.android_volume_alarm;
            default:
                return i2 == 0 ? R.drawable.oxygenos_volume_alarm_mute : R.drawable.oxygenos_volume_alarm;
        }
    }

    public String toString() {
        switch (this.a) {
            case 16:
                return "NeverEqualPolicy";
            default:
                return super.toString();
        }
    }

    @Override // defpackage.sh1
    public int u() {
        switch (this.a) {
            case 12:
                return R.drawable.ic_one_ui_settings;
            default:
                return R.drawable.oxygenos_volume_setting;
        }
    }

    @Override // defpackage.sh1
    public int v(int i2) {
        switch (this.a) {
            case 12:
                return i2 == 0 ? R.drawable.one_ui_3_volume_media_off : R.drawable.one_ui_3_volume_media;
            default:
                return i2 == 0 ? R.drawable.oxygenos_volume_media_mute : R.drawable.oxygenos_volume_media;
        }
    }

    @Override // defpackage.sh1
    public int w() {
        switch (this.a) {
            case 12:
                return R.drawable.ic_one_ui_volume_voice_call_bt;
            default:
                return R.drawable.oxygenos_volume_bt_sco;
        }
    }

    @Override // defpackage.t80
    public Object x(q7 q7Var) {
        Object objH = q7Var.h(new kz2(eu.class, Executor.class));
        objH.getClass();
        return w22.n((Executor) objH);
    }

    @Override // defpackage.z74
    public Object y(kq1 kq1Var, float f2) {
        switch (this.a) {
            case 10:
                return Float.valueOf(sq1.d(kq1Var) * f2);
            default:
                int iK = kq1Var.K();
                if (iK == 1) {
                    return sq1.b(kq1Var, f2);
                }
                if (iK == 3) {
                    return sq1.b(kq1Var, f2);
                }
                if (iK != 7) {
                    xw.l("Cannot convert json to point. Next token is ".concat(nm4.s(iK)));
                    return null;
                }
                PointF pointF = new PointF(((float) kq1Var.q()) * f2, ((float) kq1Var.q()) * f2);
                while (kq1Var.n()) {
                    kq1Var.W();
                }
                return pointF;
        }
    }
}
