package defpackage;

import android.content.Context;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class aa5 implements w55, wf5, ps0 {
    public static final /* synthetic */ aa5 b = new aa5(0);
    public static final /* synthetic */ aa5 c = new aa5(1);
    public static final /* synthetic */ aa5 d = new aa5(2);
    public static final /* synthetic */ aa5 e = new aa5(3);
    public static final /* synthetic */ aa5 f = new aa5(4);
    public static final /* synthetic */ aa5 g = new aa5(5);
    public static final /* synthetic */ aa5 h = new aa5(6);
    public static final /* synthetic */ aa5 i = new aa5(7);
    public static final /* synthetic */ aa5 j = new aa5(8);
    public static final /* synthetic */ aa5 k = new aa5(9);
    public static final /* synthetic */ aa5 l = new aa5(10);
    public static final /* synthetic */ aa5 m = new aa5(11);
    public static final /* synthetic */ aa5 n = new aa5(12);
    public static final /* synthetic */ aa5 o = new aa5(13);
    public static final /* synthetic */ aa5 p = new aa5(14);
    public static final /* synthetic */ aa5 q = new aa5(15);
    public static final /* synthetic */ aa5 r = new aa5(16);
    public static final /* synthetic */ aa5 s = new aa5(17);
    public static final /* synthetic */ aa5 t = new aa5(19);
    public static final /* synthetic */ aa5 u = new aa5(20);
    public static final /* synthetic */ aa5 v = new aa5(21);
    public static final /* synthetic */ aa5 w = new aa5(22);
    public final /* synthetic */ int a;

    public /* synthetic */ aa5(int i2) {
        this.a = i2;
    }

    @Override // defpackage.wf5
    public ah5 b(Class cls) {
        throw new IllegalStateException("This should never be called.");
    }

    @Override // defpackage.wf5
    /* JADX INFO: renamed from: c */
    public boolean mo25c(Class cls) {
        return false;
    }

    @Override // defpackage.ps0
    public os0 e(Context context, String str, ns0 ns0Var) {
        int iA;
        os0 os0Var = new os0();
        int iD = ns0Var.d(context, str);
        os0Var.a = iD;
        int i2 = 1;
        int i3 = 0;
        if (iD != 0) {
            iA = ns0Var.a(context, str, false);
            os0Var.b = iA;
        } else {
            iA = ns0Var.a(context, str, true);
            os0Var.b = iA;
        }
        int i4 = os0Var.a;
        if (i4 == 0) {
            if (iA == 0) {
                i2 = 0;
            }
            os0Var.c = i2;
            return os0Var;
        }
        i3 = i4;
        if (i3 >= iA) {
            i2 = -1;
        }
        os0Var.c = i2;
        return os0Var;
    }

    @Override // defpackage.w55
    public Object f() {
        switch (this.a) {
            case 0:
                List list = nd5.a;
                kv5.b.get();
                return (String) nv5.f.b();
            case 1:
                List list2 = nd5.a;
                kv5.b.get();
                Long l2 = (Long) nv5.e.b();
                l2.getClass();
                return l2;
            case 2:
                List list3 = nd5.a;
                kv5.b.get();
                Double d2 = (Double) nv5.c.b();
                d2.getClass();
                return d2;
            case 3:
                List list4 = nd5.a;
                nt5.b.get();
                return Integer.valueOf((int) ((Long) rt5.q.b()).longValue());
            case 4:
                List list5 = nd5.a;
                nt5.b.get();
                Long l3 = (Long) rt5.d0.b();
                l3.getClass();
                return l3;
            case 5:
                List list6 = nd5.a;
                nt5.b.get();
                return Integer.valueOf((int) ((Long) rt5.x.b()).longValue());
            case 6:
                List list7 = nd5.a;
                nt5.b.get();
                return (String) rt5.Y.b();
            case 7:
                List list8 = nd5.a;
                nt5.b.get();
                return (String) rt5.D.b();
            case 8:
                List list9 = nd5.a;
                nt5.b.get();
                return (String) rt5.b0.b();
            case 9:
                List list10 = nd5.a;
                nt5.b.get();
                return Integer.valueOf((int) ((Long) rt5.W.b()).longValue());
            case 10:
                List list11 = nd5.a;
                nt5.b.get();
                return Integer.valueOf((int) ((Long) rt5.v.b()).longValue());
            case 11:
                List list12 = nd5.a;
                nt5.b.get();
                return Integer.valueOf((int) ((Long) rt5.B.b()).longValue());
            case 12:
                List list13 = nd5.a;
                nt5.b.get();
                return Integer.valueOf((int) ((Long) rt5.i0.b()).longValue());
            case 13:
                List list14 = nd5.a;
                Boolean bool = (Boolean) tw5.a.b();
                bool.getClass();
                return bool;
            case 14:
                List list15 = nd5.a;
                Boolean bool2 = (Boolean) lu5.a.b();
                bool2.getClass();
                return bool2;
            case 15:
                List list16 = nd5.a;
                Boolean bool3 = (Boolean) lu5.b.b();
                bool3.getClass();
                return bool3;
            case 16:
                List list17 = nd5.a;
                ov5.b.get();
                Boolean bool4 = (Boolean) qv5.f.b();
                bool4.getClass();
                return bool4;
            case 17:
                List list18 = nd5.a;
                ov5.b.get();
                Boolean bool5 = (Boolean) qv5.h.b();
                bool5.getClass();
                return bool5;
            case 18:
            default:
                return new Boolean(((Boolean) jw5.a.b()).booleanValue());
            case 19:
                List list19 = nd5.a;
                Boolean bool6 = (Boolean) eu5.a.b();
                bool6.getClass();
                return bool6;
            case 20:
                List list20 = nd5.a;
                Boolean bool7 = (Boolean) xv5.a.b();
                bool7.getClass();
                return bool7;
            case 21:
                return new Boolean(((Boolean) bv5.a.b()).booleanValue());
        }
    }
}
