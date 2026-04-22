package defpackage;

import java.io.IOException;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class cv5 {
    public static final /* synthetic */ int c = 0;
    public final ix5 a = new ix5();
    public boolean b;

    static {
        new cv5(0);
    }

    public cv5(int i) {
        a();
        a();
    }

    public static void b(mu5 mu5Var, sx5 sx5Var, int i, Object obj) throws IOException {
        if (sx5Var == sx5.e) {
            mu5Var.B0(i, 3);
            ((kt5) obj).a(mu5Var);
            mu5Var.B0(i, 4);
            return;
        }
        mu5Var.B0(i, sx5Var.b);
        wx5 wx5Var = wx5.a;
        switch (sx5Var.ordinal()) {
            case 0:
                mu5Var.x0(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                mu5Var.v0(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                mu5Var.F0(((Long) obj).longValue());
                break;
            case 3:
                mu5Var.F0(((Long) obj).longValue());
                break;
            case 4:
                mu5Var.z0(((Integer) obj).intValue());
                break;
            case 5:
                mu5Var.x0(((Long) obj).longValue());
                break;
            case 6:
                mu5Var.v0(((Integer) obj).intValue());
                break;
            case 7:
                byte bBooleanValue = ((Boolean) obj).booleanValue();
                if (mu5Var.o == mu5Var.n) {
                    mu5Var.n0();
                }
                byte[] bArr = mu5Var.m;
                int i2 = mu5Var.o;
                bArr[i2] = bBooleanValue;
                mu5Var.o = i2 + 1;
                break;
            case 8:
                if (!(obj instanceof au5)) {
                    mu5Var.A0((String) obj);
                } else {
                    mu5Var.t0((au5) obj);
                }
                break;
            case 9:
                ((kt5) obj).a(mu5Var);
                break;
            case 10:
                kt5 kt5Var = (kt5) obj;
                mu5Var.D0(kt5Var.c());
                kt5Var.a(mu5Var);
                break;
            case 11:
                if (!(obj instanceof au5)) {
                    byte[] bArr2 = (byte[]) obj;
                    int length = bArr2.length;
                    mu5Var.D0(length);
                    mu5Var.G0(length, bArr2);
                } else {
                    mu5Var.t0((au5) obj);
                }
                break;
            case 12:
                mu5Var.D0(((Integer) obj).intValue());
                break;
            case 13:
                mu5Var.z0(((Integer) obj).intValue());
                break;
            case 14:
                mu5Var.v0(((Integer) obj).intValue());
                break;
            case 15:
                mu5Var.x0(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                mu5Var.D0((iIntValue >> 31) ^ (iIntValue + iIntValue));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                mu5Var.F0((jLongValue >> 63) ^ (jLongValue + jLongValue));
                break;
        }
    }

    public final void a() {
        if (this.b) {
            return;
        }
        ix5 ix5Var = this.a;
        int i = ix5Var.b;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = ix5Var.c(i2).b;
            if (obj instanceof lv5) {
                lv5 lv5Var = (lv5) obj;
                ax5.c.a(lv5Var.getClass()).a(lv5Var);
                lv5Var.j();
            }
        }
        Iterator it = ix5Var.a().iterator();
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            if (value instanceof lv5) {
                lv5 lv5Var2 = (lv5) value;
                ax5.c.a(lv5Var2.getClass()).a(lv5Var2);
                lv5Var2.j();
            }
        }
        if (!ix5Var.d) {
            if (ix5Var.b > 0) {
                ix5Var.c(0).a.getClass();
                ki4.p();
                return;
            } else {
                Iterator it2 = ix5Var.a().iterator();
                if (it2.hasNext()) {
                    ((Map.Entry) it2.next()).getKey().getClass();
                    ki4.p();
                    return;
                }
            }
        }
        if (!ix5Var.d) {
            ix5Var.c = ix5Var.c.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(ix5Var.c);
            ix5Var.f = ix5Var.f.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(ix5Var.f);
            ix5Var.d = true;
        }
        this.b = true;
    }

    public final Object clone() {
        cv5 cv5Var = new cv5();
        ix5 ix5Var = this.a;
        if (ix5Var.b > 0) {
            ix5Var.c(0).a.getClass();
            ki4.p();
            return null;
        }
        Iterator it = ix5Var.a().iterator();
        if (!it.hasNext()) {
            return cv5Var;
        }
        Map.Entry entry = (Map.Entry) it.next();
        if (entry.getKey() != null) {
            ki4.p();
            return null;
        }
        entry.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof cv5) {
            return this.a.equals(((cv5) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public cv5() {
    }
}
