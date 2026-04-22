package defpackage;

import android.os.Parcel;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y95 implements w55, x14, zx5, ps0, a53 {
    public static final /* synthetic */ y95 b = new y95(0);
    public static final /* synthetic */ y95 c = new y95(2);
    public static final /* synthetic */ y95 d = new y95(3);
    public static final /* synthetic */ y95 e = new y95(4);
    public static final /* synthetic */ y95 f = new y95(5);
    public static final /* synthetic */ y95 g = new y95(6);
    public static final /* synthetic */ y95 h = new y95(7);
    public static final /* synthetic */ y95 i = new y95(8);
    public static final /* synthetic */ y95 j = new y95(9);
    public static final /* synthetic */ y95 k = new y95(10);
    public static final /* synthetic */ y95 l = new y95(11);
    public static final /* synthetic */ y95 m = new y95(12);
    public static final /* synthetic */ y95 n = new y95(13);
    public static final /* synthetic */ y95 o = new y95(14);
    public static final /* synthetic */ y95 p = new y95(16);
    public static final /* synthetic */ y95 q = new y95(17);
    public static final /* synthetic */ y95 r = new y95(18);
    public static final /* synthetic */ y95 s = new y95(19);
    public static final /* synthetic */ y95 t = new y95(20);
    public static final /* synthetic */ y95 u = new y95(21);
    public static final /* synthetic */ y95 v = new y95(22);
    public final /* synthetic */ int a;

    public static final uq5 a(Object obj, Object obj2) {
        uq5 uq5VarA = (uq5) obj;
        uq5 uq5Var = (uq5) obj2;
        if (!uq5Var.isEmpty()) {
            if (!uq5VarA.a) {
                uq5VarA = uq5VarA.a();
            }
            uq5VarA.f();
            if (!uq5Var.isEmpty()) {
                uq5VarA.putAll(uq5Var);
            }
        }
        return uq5VarA;
    }

    @Override // defpackage.a53
    public void accept(Object obj, Object obj2) {
        sd5 sd5Var = (sd5) ((i95) obj).getService();
        vr5 vr5Var = new vr5((hx3) obj2);
        sd5Var.getClass();
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken("com.google.android.gms.appset.internal.IAppSetService");
        int i2 = w65.a;
        parcelObtain.writeInt(1);
        rd.M(parcelObtain, rd.L(parcelObtain, 20293));
        parcelObtain.writeStrongBinder(vr5Var);
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            sd5Var.a.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain.recycle();
            parcelObtain2.recycle();
        }
    }

    @Override // defpackage.x14
    public Object apply(Object obj) {
        return ((pm5) obj).b();
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0021 A[PHI: r5
      0x0021: PHI (r5v2 int) = (r5v1 int), (r5v3 int) binds: [B:5:0x001a, B:7:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.ps0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public defpackage.os0 e(android.content.Context r4, java.lang.String r5, defpackage.ns0 r6) {
        /*
            r3 = this;
            int r3 = r3.a
            r0 = -1
            r1 = 1
            switch(r3) {
                case 24: goto L28;
                default: goto L7;
            }
        L7:
            os0 r3 = new os0
            r3.<init>()
            int r2 = r6.d(r4, r5)
            r3.a = r2
            int r4 = r6.a(r4, r5, r1)
            r3.b = r4
            int r5 = r3.a
            if (r5 != 0) goto L21
            r5 = 0
            if (r4 != 0) goto L21
            r0 = r5
            goto L25
        L21:
            if (r5 < r4) goto L24
            goto L25
        L24:
            r0 = r1
        L25:
            r3.c = r0
            return r3
        L28:
            os0 r3 = new os0
            r3.<init>()
            int r2 = r6.d(r4, r5)
            r3.a = r2
            if (r2 == 0) goto L38
            r3.c = r0
            goto L42
        L38:
            int r4 = r6.a(r4, r5, r1)
            r3.b = r4
            if (r4 == 0) goto L42
            r3.c = r1
        L42:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y95.e(android.content.Context, java.lang.String, ns0):os0");
    }

    @Override // defpackage.w55
    public Object f() {
        switch (this.a) {
            case 0:
                List list = nd5.a;
                kv5.b.get();
                Boolean bool = (Boolean) nv5.a.b();
                bool.getClass();
                return bool;
            case 1:
            case 15:
            default:
                return new Boolean(((Boolean) uv5.a.b()).booleanValue());
            case 2:
                List list2 = nd5.a;
                kv5.b.get();
                return Integer.valueOf((int) ((Long) nv5.d.b()).longValue());
            case 3:
                List list3 = nd5.a;
                nt5.b.get();
                return Integer.valueOf((int) ((Long) rt5.u.b()).longValue());
            case 4:
                List list4 = nd5.a;
                nt5.b.get();
                return Integer.valueOf((int) ((Long) rt5.d.b()).longValue());
            case 5:
                List list5 = nd5.a;
                nt5.b.get();
                return Integer.valueOf((int) ((Long) rt5.j0.b()).longValue());
            case 6:
                List list6 = nd5.a;
                nt5.b.get();
                return (String) rt5.c0.b();
            case 7:
                List list7 = nd5.a;
                nt5.b.get();
                Long l2 = (Long) rt5.j.b();
                l2.getClass();
                return l2;
            case 8:
                List list8 = nd5.a;
                nt5.b.get();
                return (String) rt5.k.b();
            case 9:
                List list9 = nd5.a;
                nt5.b.get();
                Long l3 = (Long) rt5.Z.b();
                l3.getClass();
                return l3;
            case 10:
                List list10 = nd5.a;
                nt5.b.get();
                return Integer.valueOf((int) ((Long) rt5.w.b()).longValue());
            case 11:
                List list11 = nd5.a;
                nt5.b.get();
                Boolean bool2 = (Boolean) rt5.C.b();
                bool2.getClass();
                return bool2;
            case 12:
                List list12 = nd5.a;
                Boolean bool3 = (Boolean) ou5.a.b();
                bool3.getClass();
                return bool3;
            case 13:
                List list13 = nd5.a;
                Boolean bool4 = (Boolean) jv5.a.b();
                bool4.getClass();
                return bool4;
            case 14:
                List list14 = nd5.a;
                return Integer.valueOf((int) ((Long) vt5.a.b()).longValue());
            case 16:
                List list15 = nd5.a;
                Boolean bool5 = (Boolean) lw5.a.b();
                bool5.getClass();
                return bool5;
            case 17:
                List list16 = nd5.a;
                ov5.b.get();
                Boolean bool6 = (Boolean) qv5.a.b();
                bool6.getClass();
                return bool6;
            case 18:
                List list17 = nd5.a;
                ov5.b.get();
                Boolean bool7 = (Boolean) qv5.b.b();
                bool7.getClass();
                return bool7;
            case 19:
                List list18 = nd5.a;
                Boolean bool8 = (Boolean) eu5.b.b();
                bool8.getClass();
                return bool8;
            case 20:
                List list19 = nd5.a;
                ov5.b.get();
                Boolean bool9 = (Boolean) qv5.d.b();
                bool9.getClass();
                return bool9;
            case 21:
                List list20 = nd5.a;
                nt5.b.get();
                Long l4 = (Long) rt5.a.b();
                l4.getClass();
                return l4;
        }
    }

    @Override // defpackage.ay5
    public Object g() {
        t85 t85Var = w85.b;
        rd.K(t85Var);
        return new va5(t85Var);
    }

    public /* synthetic */ y95(int i2) {
        this.a = i2;
    }
}
