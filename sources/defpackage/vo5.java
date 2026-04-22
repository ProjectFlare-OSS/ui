package defpackage;

import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vo5 {
    public static final /* synthetic */ int c = 0;
    public final yr5 a = new yr5();
    public boolean b;

    static {
        new vo5(0);
    }

    public vo5(int i) {
        a();
        a();
    }

    public static void b(fo5 fo5Var, at5 at5Var, int i, Object obj) throws a50 {
        if (at5Var == at5.d) {
            Charset charset = bq5.a;
            fo5Var.c(i, 3);
            ((mp5) ((fn5) obj)).d(fo5Var);
            fo5Var.c(i, 4);
            return;
        }
        fo5Var.c(i, at5Var.b);
        dt5 dt5Var = dt5.a;
        switch (at5Var.ordinal()) {
            case 0:
                fo5Var.p(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                fo5Var.n(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                fo5Var.o(((Long) obj).longValue());
                break;
            case 3:
                fo5Var.o(((Long) obj).longValue());
                break;
            case 4:
                fo5Var.l(((Integer) obj).intValue());
                break;
            case 5:
                fo5Var.p(((Long) obj).longValue());
                break;
            case 6:
                fo5Var.n(((Integer) obj).intValue());
                break;
            case 7:
                fo5Var.k(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof bo5)) {
                    fo5Var.r((String) obj);
                } else {
                    fo5Var.j((bo5) obj);
                }
                break;
            case 9:
                ((mp5) ((fn5) obj)).d(fo5Var);
                break;
            case 10:
                mp5 mp5Var = (mp5) ((fn5) obj);
                fo5Var.m(mp5Var.j());
                mp5Var.d(fo5Var);
                break;
            case 11:
                if (!(obj instanceof bo5)) {
                    byte[] bArr = (byte[]) obj;
                    int length = bArr.length;
                    fo5Var.m(length);
                    fo5Var.q(length, bArr);
                } else {
                    fo5Var.j((bo5) obj);
                }
                break;
            case 12:
                fo5Var.m(((Integer) obj).intValue());
                break;
            case 13:
                if (!(obj instanceof sp5)) {
                    fo5Var.l(((Integer) obj).intValue());
                } else {
                    fo5Var.l(((sp5) obj).f());
                }
                break;
            case 14:
                fo5Var.n(((Integer) obj).intValue());
                break;
            case 15:
                fo5Var.p(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                fo5Var.m((iIntValue >> 31) ^ (iIntValue + iIntValue));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                fo5Var.o((jLongValue >> 63) ^ (jLongValue + jLongValue));
                break;
        }
    }

    public final void a() {
        if (this.b) {
            return;
        }
        yr5 yr5Var = this.a;
        int i = yr5Var.b;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = yr5Var.a(i2).b;
            if (obj instanceof mp5) {
                mp5 mp5Var = (mp5) obj;
                kr5.c.a(mp5Var.getClass()).e(mp5Var);
                mp5Var.f();
            }
        }
        Iterator it = yr5Var.b().iterator();
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            if (value instanceof mp5) {
                mp5 mp5Var2 = (mp5) value;
                kr5.c.a(mp5Var2.getClass()).e(mp5Var2);
                mp5Var2.f();
            }
        }
        if (!yr5Var.d) {
            if (yr5Var.b > 0) {
                yr5Var.a(0).a.getClass();
                ki4.p();
                return;
            } else {
                Iterator it2 = yr5Var.b().iterator();
                if (it2.hasNext()) {
                    ((Map.Entry) it2.next()).getKey().getClass();
                    ki4.p();
                    return;
                }
            }
        }
        if (!yr5Var.d) {
            yr5Var.c = yr5Var.c.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(yr5Var.c);
            yr5Var.f = yr5Var.f.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(yr5Var.f);
            yr5Var.d = true;
        }
        this.b = true;
    }

    public final Object clone() {
        vo5 vo5Var = new vo5();
        yr5 yr5Var = this.a;
        if (yr5Var.b > 0) {
            yr5Var.a(0).a.getClass();
            ki4.p();
            return null;
        }
        Iterator it = yr5Var.b().iterator();
        if (!it.hasNext()) {
            return vo5Var;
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
        if (obj instanceof vo5) {
            return this.a.equals(((vo5) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public vo5() {
    }
}
