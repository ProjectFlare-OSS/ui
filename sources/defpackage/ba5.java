package defpackage;

import android.content.Context;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ba5 implements w55, ns0, ps0, xq5, sw5 {
    public static final /* synthetic */ ba5 b = new ba5(0);
    public static final /* synthetic */ ba5 c = new ba5(1);
    public static final /* synthetic */ ba5 d = new ba5(2);
    public static final /* synthetic */ ba5 e = new ba5(4);
    public static final /* synthetic */ ba5 f = new ba5(5);
    public static final /* synthetic */ ba5 g = new ba5(6);
    public static final /* synthetic */ ba5 h = new ba5(7);
    public static final /* synthetic */ ba5 i = new ba5(8);
    public static final /* synthetic */ ba5 j = new ba5(9);
    public static final /* synthetic */ ba5 k = new ba5(10);
    public static final /* synthetic */ ba5 l = new ba5(11);
    public static final /* synthetic */ ba5 m = new ba5(12);
    public static final /* synthetic */ ba5 n = new ba5(13);
    public static final /* synthetic */ ba5 o = new ba5(15);
    public static final /* synthetic */ ba5 p = new ba5(16);
    public static final /* synthetic */ ba5 q = new ba5(17);
    public static final /* synthetic */ ba5 r = new ba5(18);
    public static final /* synthetic */ ba5 s = new ba5(19);
    public static final /* synthetic */ ba5 t = new ba5(20);
    public static final /* synthetic */ ba5 u = new ba5(21);
    public final /* synthetic */ int a;

    public /* synthetic */ ba5(int i2) {
        this.a = i2;
    }

    public static final lf5 g(Object obj, Object obj2) {
        lf5 lf5Var = (lf5) obj;
        lf5 lf5Var2 = (lf5) obj2;
        if (!lf5Var2.isEmpty()) {
            if (!lf5Var.a) {
                if (lf5Var.isEmpty()) {
                    lf5Var = new lf5();
                } else {
                    lf5 lf5Var3 = new lf5(lf5Var);
                    lf5Var3.a = true;
                    lf5Var = lf5Var3;
                }
            }
            lf5Var.c();
            if (!lf5Var2.isEmpty()) {
                lf5Var.putAll(lf5Var2);
            }
        }
        return lf5Var;
    }

    @Override // defpackage.ns0
    public int a(Context context, String str, boolean z) {
        return qs0.d(context, str, z);
    }

    @Override // defpackage.sw5
    /* JADX INFO: renamed from: b */
    public cx5 mo24b(Class cls) {
        throw new IllegalStateException("This should never be called.");
    }

    @Override // defpackage.xq5
    public or5 c(Class cls) {
        throw new IllegalStateException("This should never be called.");
    }

    @Override // defpackage.ns0
    public int d(Context context, String str) {
        return qs0.a(context, str);
    }

    @Override // defpackage.ps0
    public os0 e(Context context, String str, ns0 ns0Var) {
        os0 os0Var = new os0();
        int iA = ns0Var.a(context, str, true);
        os0Var.b = iA;
        if (iA != 0) {
            os0Var.c = 1;
            return os0Var;
        }
        int iD = ns0Var.d(context, str);
        os0Var.a = iD;
        if (iD != 0) {
            os0Var.c = -1;
        }
        return os0Var;
    }

    @Override // defpackage.w55
    public Object f() {
        switch (this.a) {
            case 0:
                List list = nd5.a;
                nt5.b.get();
                return (String) rt5.g.b();
            case 1:
                List list2 = nd5.a;
                kv5.b.get();
                Long l2 = (Long) nv5.b.b();
                l2.getClass();
                return l2;
            case 2:
                List list3 = nd5.a;
                nt5.b.get();
                return Integer.valueOf((int) ((Long) rt5.s.b()).longValue());
            case 3:
            case 14:
            default:
                return new Boolean(((Boolean) gv5.a.b()).booleanValue());
            case 4:
                List list4 = nd5.a;
                nt5.b.get();
                Long l3 = (Long) rt5.e0.b();
                l3.getClass();
                return l3;
            case 5:
                List list5 = nd5.a;
                nt5.b.get();
                return Integer.valueOf((int) ((Long) rt5.p.b()).longValue());
            case 6:
                List list6 = nd5.a;
                nt5.b.get();
                return (String) rt5.a0.b();
            case 7:
                List list7 = nd5.a;
                nt5.b.get();
                return (String) rt5.w0.b();
            case 8:
                List list8 = nd5.a;
                nt5.b.get();
                return Integer.valueOf((int) ((Long) rt5.r0.b()).longValue());
            case 9:
                List list9 = nd5.a;
                nt5.b.get();
                return Integer.valueOf((int) ((Long) rt5.X.b()).longValue());
            case 10:
                List list10 = nd5.a;
                nt5.b.get();
                Boolean bool = (Boolean) rt5.c.b();
                bool.getClass();
                return bool;
            case 11:
                List list11 = nd5.a;
                Boolean bool2 = (Boolean) ou5.b.b();
                bool2.getClass();
                return bool2;
            case 12:
                List list12 = nd5.a;
                Boolean bool3 = (Boolean) ou5.c.b();
                bool3.getClass();
                return bool3;
            case 13:
                List list13 = nd5.a;
                Boolean bool4 = (Boolean) vw5.a.b();
                bool4.getClass();
                return bool4;
            case 15:
                List list14 = nd5.a;
                Boolean bool5 = (Boolean) fw5.a.b();
                bool5.getClass();
                return bool5;
            case 16:
                List list15 = nd5.a;
                nt5.b.get();
                return Integer.valueOf((int) ((Long) rt5.m0.b()).longValue());
            case 17:
                List list16 = nd5.a;
                ov5.b.get();
                Boolean bool6 = (Boolean) qv5.g.b();
                bool6.getClass();
                return bool6;
            case 18:
                List list17 = nd5.a;
                ov5.b.get();
                Boolean bool7 = (Boolean) qv5.e.b();
                bool7.getClass();
                return bool7;
            case 19:
                List list18 = nd5.a;
                Boolean bool8 = (Boolean) ft5.a.b();
                bool8.getClass();
                return bool8;
            case 20:
                List list19 = nd5.a;
                nt5.b.get();
                return Integer.valueOf((int) ((Long) rt5.n0.b()).longValue());
        }
    }

    @Override // defpackage.xq5
    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean mo0b(Class cls) {
        return false;
    }

    @Override // defpackage.sw5
    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public boolean mo1c(Class cls) {
        return false;
    }
}
