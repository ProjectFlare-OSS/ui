package defpackage;

import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class jz0 {
    public static final /* synthetic */ int c = 0;
    public final tn3 a = tn3.g();
    public boolean b;

    static {
        new jz0(0);
    }

    public jz0(int i) {
        a();
        a();
    }

    public static void b(c50 c50Var, uf4 uf4Var, int i, Object obj) {
        if (uf4Var == uf4.d) {
            c50Var.B(i, 3);
            ((y1) obj).b(c50Var);
            c50Var.B(i, 4);
        }
        c50Var.B(i, uf4Var.b);
        switch (uf4Var.ordinal()) {
            case 0:
                c50Var.u(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                c50Var.s(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                c50Var.F(((Long) obj).longValue());
                break;
            case 3:
                c50Var.F(((Long) obj).longValue());
                break;
            case 4:
                c50Var.w(((Integer) obj).intValue());
                break;
            case 5:
                c50Var.u(((Long) obj).longValue());
                break;
            case 6:
                c50Var.s(((Integer) obj).intValue());
                break;
            case 7:
                c50Var.m(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof jy)) {
                    c50Var.A((String) obj);
                } else {
                    c50Var.q((jy) obj);
                }
                break;
            case 9:
                ((y1) obj).b(c50Var);
                break;
            case 10:
                y1 y1Var = (y1) obj;
                c50Var.D(((la1) y1Var).a(null));
                y1Var.b(c50Var);
                break;
            case 11:
                if (!(obj instanceof jy)) {
                    byte[] bArr = (byte[]) obj;
                    int length = bArr.length;
                    c50Var.D(length);
                    c50Var.n(bArr, 0, length);
                } else {
                    c50Var.q((jy) obj);
                }
                break;
            case 12:
                c50Var.D(((Integer) obj).intValue());
                break;
            case 13:
                c50Var.w(((Integer) obj).intValue());
                break;
            case 14:
                c50Var.s(((Integer) obj).intValue());
                break;
            case 15:
                c50Var.u(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                c50Var.D((iIntValue >> 31) ^ (iIntValue << 1));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                c50Var.F((jLongValue >> 63) ^ (jLongValue << 1));
                break;
        }
    }

    public final void a() {
        if (this.b) {
            return;
        }
        tn3 tn3Var = this.a;
        int size = tn3Var.a.size();
        for (int i = 0; i < size; i++) {
            Map.Entry entryC = tn3Var.c(i);
            if (entryC.getValue() instanceof la1) {
                la1 la1Var = (la1) entryC.getValue();
                la1Var.getClass();
                qy2 qy2Var = qy2.c;
                qy2Var.getClass();
                qy2Var.a(la1Var.getClass()).b(la1Var);
                la1Var.h();
            }
        }
        if (!tn3Var.c) {
            if (tn3Var.a.size() > 0) {
                tn3Var.c(0).getKey().getClass();
                ki4.p();
                return;
            } else {
                Iterator it = tn3Var.d().iterator();
                if (it.hasNext()) {
                    ((Map.Entry) it.next()).getKey().getClass();
                    ki4.p();
                    return;
                }
            }
        }
        if (!tn3Var.c) {
            tn3Var.b = tn3Var.b.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(tn3Var.b);
            tn3Var.e = tn3Var.e.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(tn3Var.e);
            tn3Var.c = true;
        }
        this.b = true;
    }

    public final Object clone() {
        jz0 jz0Var = new jz0();
        tn3 tn3Var = this.a;
        if (tn3Var.a.size() > 0) {
            Map.Entry entryC = tn3Var.c(0);
            if (entryC.getKey() != null) {
                ki4.p();
                return null;
            }
            entryC.getValue();
            throw null;
        }
        Iterator it = tn3Var.d().iterator();
        if (!it.hasNext()) {
            return jz0Var;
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
        if (obj instanceof jz0) {
            return this.a.equals(((jz0) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public jz0() {
    }
}
