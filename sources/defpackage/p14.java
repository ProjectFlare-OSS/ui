package defpackage;

import ads_mobile_sdk.cu;
import ads_mobile_sdk.kn;
import ads_mobile_sdk.yd3;
import android.os.Looper;
import com.google.firebase.analytics.connector.internal.AnalyticsConnectorRegistrar;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class p14 implements xe0, j40, tp4, kq4, qj4, t80, w55 {
    public static p14 b;
    public static final /* synthetic */ p14 c = new p14(11);
    public static final /* synthetic */ p14 d = new p14(12);
    public static final /* synthetic */ p14 e = new p14(13);
    public static final /* synthetic */ p14 f = new p14(14);
    public static final /* synthetic */ p14 g = new p14(15);
    public static final /* synthetic */ p14 h = new p14(16);
    public static final /* synthetic */ p14 i = new p14(17);
    public static final /* synthetic */ p14 j = new p14(18);
    public static final /* synthetic */ p14 k = new p14(19);
    public static final /* synthetic */ p14 l = new p14(20);
    public static final /* synthetic */ p14 m = new p14(21);
    public static final /* synthetic */ p14 n = new p14(22);
    public static final /* synthetic */ p14 o = new p14(23);
    public static final /* synthetic */ p14 p = new p14(24);
    public static final /* synthetic */ p14 q = new p14(25);
    public static final /* synthetic */ p14 r = new p14(26);
    public static final /* synthetic */ p14 s = new p14(27);
    public static final /* synthetic */ p14 t = new p14(28);
    public static final /* synthetic */ p14 u = new p14(29);
    public final /* synthetic */ int a;

    public /* synthetic */ p14(boolean z) {
        this.a = 7;
    }

    public static final boolean c() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    @Override // defpackage.kq4
    public yd3 a(yd3 yd3Var, int i2, int i3) {
        byte[] bArr;
        if (i2 >= 0 && i2 <= i3) {
            byte[] bArr2 = yd3Var.a;
            if (i3 <= bArr2.length) {
                if (i2 > i3 || i3 > bArr2.length) {
                    throw new IndexOutOfBoundsException();
                }
                int i4 = i3 - i2;
                if (i4 == 0) {
                    bArr = new byte[0];
                } else {
                    byte[] bArr3 = new byte[i4];
                    System.arraycopy(bArr2, i2, bArr3, 0, i4);
                    bArr = bArr3;
                }
                return new yd3(bArr);
            }
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // defpackage.j40
    public long b() {
        return System.currentTimeMillis();
    }

    @Override // defpackage.w55
    public Object f() {
        switch (this.a) {
            case 12:
                return new Boolean(((Boolean) zt5.b.b()).booleanValue());
            case 13:
                return new Boolean(((Boolean) yu5.a.b()).booleanValue());
            case 14:
                List list = nd5.a;
                Boolean bool = (Boolean) pw5.a.b();
                bool.getClass();
                return bool;
            case 15:
                List list2 = nd5.a;
                nt5.b.get();
                return (String) rt5.l.b();
            case 16:
                List list3 = nd5.a;
                nt5.b.get();
                return Integer.valueOf((int) ((Long) rt5.o0.b()).longValue());
            case 17:
                List list4 = nd5.a;
                nt5.b.get();
                return Integer.valueOf((int) ((Long) rt5.r.b()).longValue());
            case 18:
                List list5 = nd5.a;
                nt5.b.get();
                return (String) rt5.M.b();
            case 19:
                List list6 = nd5.a;
                nt5.b.get();
                Long l2 = (Long) rt5.A.b();
                l2.getClass();
                return l2;
            case 20:
                List list7 = nd5.a;
                nt5.b.get();
                Long l3 = (Long) rt5.L.b();
                l3.getClass();
                return l3;
            case 21:
                List list8 = nd5.a;
                nt5.b.get();
                return Integer.valueOf((int) ((Long) rt5.P.b()).longValue());
            case 22:
                List list9 = nd5.a;
                nt5.b.get();
                Long l4 = (Long) rt5.R.b();
                l4.getClass();
                return l4;
            case 23:
                List list10 = nd5.a;
                nt5.b.get();
                Long l5 = (Long) rt5.f.b();
                l5.getClass();
                return l5;
            case 24:
                List list11 = nd5.a;
                nt5.b.get();
                Long l6 = (Long) rt5.h0.b();
                l6.getClass();
                return l6;
            case 25:
                List list12 = nd5.a;
                nt5.b.get();
                Long l7 = (Long) rt5.z.b();
                l7.getClass();
                return l7;
            case 26:
                List list13 = nd5.a;
                nt5.b.get();
                Long l8 = (Long) rt5.F.b();
                l8.getClass();
                return l8;
            case 27:
                List list14 = nd5.a;
                nt5.b.get();
                Long l9 = (Long) rt5.t0.b();
                l9.getClass();
                return l9;
            case 28:
                List list15 = nd5.a;
                nt5.b.get();
                Long l10 = (Long) rt5.m.b();
                l10.getClass();
                return l10;
            default:
                List list16 = nd5.a;
                nt5.b.get();
                Long l11 = (Long) rt5.G.b();
                l11.getClass();
                return l11;
        }
    }

    @Override // defpackage.t80
    public /* synthetic */ Object x(q7 q7Var) {
        return AnalyticsConnectorRegistrar.lambda$getComponents$0(q7Var);
    }

    public /* synthetic */ p14(int i2) {
        this.a = i2;
    }

    @Override // defpackage.tp4
    public Object a(int i2) {
        kn knVar;
        switch (this.a) {
            case 5:
                cu cuVarA = cu.a(i2);
                return cuVarA == null ? cu.UNRECOGNIZED : cuVarA;
            default:
                if (i2 != 0) {
                    knVar = i2 != 1 ? null : kn.COLLECTED_BIDDING_SIGNAL;
                } else {
                    knVar = kn.UNKNOWN;
                }
                return knVar == null ? kn.UNKNOWN : knVar;
        }
    }

    @Override // defpackage.kq4
    public byte a(yd3 yd3Var, int i2) {
        return yd3Var.a(i2);
    }

    @Override // defpackage.kq4
    public kq4 a() {
        return new p14(false);
    }

    @Override // defpackage.qj4
    public byte[] a(byte[] bArr, int i2, int i3) {
        return Arrays.copyOfRange(bArr, i2, i3 + i2);
    }
}
