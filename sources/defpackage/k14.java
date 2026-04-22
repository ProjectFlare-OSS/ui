package defpackage;

import ads_mobile_sdk.pq0;
import ads_mobile_sdk.td3;
import ads_mobile_sdk.te3;
import ads_mobile_sdk.u00;
import ads_mobile_sdk.ue3;
import android.os.SystemClock;
import android.util.Log;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class k14 implements j40, xe0, tp4, lr2, t35, y64, w55 {
    public static final /* synthetic */ k14 b = new k14(11);
    public static final /* synthetic */ k14 c = new k14(13);
    public static final /* synthetic */ k14 d = new k14(14);
    public static final /* synthetic */ k14 e = new k14(15);
    public static final /* synthetic */ k14 f = new k14(16);
    public static final /* synthetic */ k14 g = new k14(17);
    public static final /* synthetic */ k14 h = new k14(18);
    public static final /* synthetic */ k14 i = new k14(19);
    public static final /* synthetic */ k14 j = new k14(20);
    public static final /* synthetic */ k14 k = new k14(22);
    public static final /* synthetic */ k14 l = new k14(23);
    public static final /* synthetic */ k14 m = new k14(24);
    public static final /* synthetic */ k14 n = new k14(25);
    public static final /* synthetic */ k14 o = new k14(26);
    public static final /* synthetic */ k14 p = new k14(27);
    public static final /* synthetic */ k14 q = new k14(28);
    public static final /* synthetic */ k14 r = new k14(29);
    public final /* synthetic */ int a;

    public /* synthetic */ k14(int i2) {
        this.a = i2;
    }

    public static ue3 e(long j2) {
        return ue3.a((er4) new td3(j2));
    }

    public static void g(long j2, te3 te3Var, boolean z) throws IOException {
        long[] jArr = {2000490107, 1476547902, 1834034217, 268849430, 1839467528, 4368198174L, 449620248, 1652701270, 1629190168};
        long j3 = jArr[0];
        long j4 = jArr[1];
        long j5 = jArr[2];
        long j6 = jArr[3];
        long j7 = jArr[4];
        long j8 = ((((((~j3) & j4) | j5) + ((j3 & j6) | j7)) - jArr[5]) + jArr[6]) ^ (jArr[7] % jArr[8]);
        int iB = k85.b(1027101999, 1121861623, 2097482120, 23637094) ^ 75118620;
        long j9 = z ? (j2 + j2) ^ (j2 >> 63) : j2;
        int i2 = 1;
        while (true) {
            long j10 = j9 & j8;
            j9 >>>= 7;
            boolean z2 = j9 != 0 || i2 < 0;
            int i3 = (int) j10;
            if (z2) {
                i3 = ((i3 | UserMetadata.MAX_ROLLOUT_ASSIGNMENTS) << iB) >> iB;
            }
            te3Var.a.write((byte) i3);
            if (!z2) {
                return;
            } else {
                i2++;
            }
        }
    }

    public static final int h(int i2, long j2) {
        int i3 = rx.g;
        return ((int) (j2 >> (i2 * 15))) & 32767;
    }

    @Override // defpackage.tp4
    public Object a(int i2) {
        switch (this.a) {
            case 6:
                obj = i2 == 0 ? pq0.TAG_UNKNOWN : null;
                return obj == null ? pq0.UNRECOGNIZED : obj;
            default:
                if (i2 == 0) {
                    obj = u00.UNSPECIFIED;
                } else if (i2 == 1) {
                    obj = u00.TAILORED_WARNING_CT_BASE;
                } else if (i2 == 2) {
                    obj = u00.TAILORED_WARNING_CT;
                } else if (i2 == 3) {
                    obj = u00.TAILORED_WARNING_CT_ACCOUNT_INFO;
                } else if (i2 == 4) {
                    obj = u00.TAILORED_WARNING_SUSPICIOUS_BASE;
                } else if (i2 == 5) {
                    obj = u00.TAILORED_WARNING_SUSPICIOUS;
                }
                return obj == null ? u00.UNSPECIFIED : obj;
        }
    }

    @Override // defpackage.j40
    public long b() {
        return SystemClock.elapsedRealtime();
    }

    @Override // defpackage.lr2
    public Object c(k73 k73Var) {
        return ((xb1) k73Var).b;
    }

    @Override // defpackage.t35
    public /* synthetic */ String d(String str, String str2) {
        return null;
    }

    @Override // defpackage.w55
    public Object f() {
        switch (this.a) {
            case 13:
                return new Boolean(((Boolean) ru5.a.b()).booleanValue());
            case 14:
                List list = nd5.a;
                ov5.b.get();
                Boolean bool = (Boolean) qv5.c.b();
                bool.getClass();
                return bool;
            case 15:
                List list2 = nd5.a;
                nt5.b.get();
                return (String) rt5.e.b();
            case 16:
                List list3 = nd5.a;
                nt5.b.get();
                return Integer.valueOf((int) ((Long) rt5.l0.b()).longValue());
            case 17:
                List list4 = nd5.a;
                nt5.b.get();
                return Integer.valueOf((int) ((Long) rt5.q0.b()).longValue());
            case 18:
                List list5 = nd5.a;
                nt5.b.get();
                return (String) rt5.n.b();
            case 19:
                List list6 = nd5.a;
                nt5.b.get();
                Long l2 = (Long) rt5.T.b();
                l2.getClass();
                return l2;
            case 20:
                List list7 = nd5.a;
                nt5.b.get();
                Long l3 = (Long) rt5.J.b();
                l3.getClass();
                return l3;
            case 21:
            default:
                List list8 = nd5.a;
                nt5.b.get();
                return Integer.valueOf((int) ((Long) rt5.t.b()).longValue());
            case 22:
                List list9 = nd5.a;
                nt5.b.get();
                Long l4 = (Long) rt5.S.b();
                l4.getClass();
                return l4;
            case 23:
                List list10 = nd5.a;
                nt5.b.get();
                Long l5 = (Long) rt5.I.b();
                l5.getClass();
                return l5;
            case 24:
                List list11 = nd5.a;
                nt5.b.get();
                Long l6 = (Long) rt5.v0.b();
                l6.getClass();
                return l6;
            case 25:
                List list12 = nd5.a;
                nt5.b.get();
                Long l7 = (Long) rt5.i.b();
                l7.getClass();
                return l7;
            case 26:
                List list13 = nd5.a;
                nt5.b.get();
                Long l8 = (Long) rt5.V.b();
                l8.getClass();
                return l8;
            case 27:
                List list14 = nd5.a;
                nt5.b.get();
                return (String) rt5.h.b();
            case 28:
                List list15 = nd5.a;
                nt5.b.get();
                Long l9 = (Long) rt5.p0.b();
                l9.getClass();
                return l9;
        }
    }

    @Override // defpackage.y64
    public void a(y75 y75Var) {
        Log.e("UserMessagingPlatform", "Failed to load and cache a form, error=".concat(String.valueOf((String) y75Var.c)));
    }
}
