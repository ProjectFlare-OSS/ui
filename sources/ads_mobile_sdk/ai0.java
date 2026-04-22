package ads_mobile_sdk;

import defpackage.ki4;
import defpackage.kn4;
import defpackage.mk4;
import defpackage.qp4;
import defpackage.xt4;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ai0 {
    public final nw2 a;
    public boolean b;

    static {
        new ai0(new qp4()).a();
    }

    public ai0() {
        this.a = nw2.d();
    }

    public static void a(is isVar, dd3 dd3Var, int i, Object obj) {
        if (dd3Var == dd3.e) {
            isVar.g(i, 3);
            ((ro0) ((mk4) obj)).a(isVar);
            isVar.g(i, 4);
        }
        isVar.g(i, dd3Var.b);
        switch (dd3Var.ordinal()) {
            case 0:
                isVar.c(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                isVar.k(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                isVar.d(((Long) obj).longValue());
                break;
            case 3:
                isVar.d(((Long) obj).longValue());
                break;
            case 4:
                isVar.l(((Integer) obj).intValue());
                break;
            case 5:
                isVar.c(((Long) obj).longValue());
                break;
            case 6:
                isVar.k(((Integer) obj).intValue());
                break;
            case 7:
                isVar.a(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof go)) {
                    isVar.a((String) obj);
                } else {
                    isVar.b((go) obj);
                }
                break;
            case 9:
                ((ro0) ((mk4) obj)).a(isVar);
                break;
            case 10:
                isVar.b((mk4) obj);
                break;
            case 11:
                if (!(obj instanceof go)) {
                    byte[] bArr = (byte[]) obj;
                    isVar.a(bArr, bArr.length);
                } else {
                    isVar.b((go) obj);
                }
                break;
            case 12:
                isVar.m(((Integer) obj).intValue());
                break;
            case 13:
                if (!(obj instanceof kn4)) {
                    isVar.l(((Integer) obj).intValue());
                } else {
                    isVar.l(((kn4) obj).getNumber());
                }
                break;
            case 14:
                isVar.k(((Integer) obj).intValue());
                break;
            case 15:
                isVar.c(((Long) obj).longValue());
                break;
            case 16:
                isVar.m(is.j(((Integer) obj).intValue()));
                break;
            case 17:
                isVar.d(is.b(((Long) obj).longValue()));
                break;
        }
    }

    public final Object clone() {
        ai0 ai0Var = new ai0();
        nw2 nw2Var = this.a;
        if (nw2Var.b > 0) {
            nw2Var.a(0).a.getClass();
            ki4.p();
            return null;
        }
        Iterator it = nw2Var.b().iterator();
        if (!it.hasNext()) {
            return ai0Var;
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
        if (obj instanceof ai0) {
            return this.a.equals(((ai0) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public ai0(qp4 qp4Var) {
        this.a = qp4Var;
        a();
    }

    public static int a(dd3 dd3Var, Object obj) {
        int iA;
        int i;
        switch (dd3Var.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                boolean z = is.b;
                return 8;
            case 1:
                ((Float) obj).getClass();
                boolean z2 = is.b;
                return 4;
            case 2:
                return is.a(((Long) obj).longValue());
            case 3:
                return is.a(((Long) obj).longValue());
            case 4:
                return is.a(((Integer) obj).intValue());
            case 5:
                ((Long) obj).getClass();
                boolean z3 = is.b;
                return 8;
            case 6:
                ((Integer) obj).getClass();
                boolean z4 = is.b;
                return 4;
            case 7:
                ((Boolean) obj).getClass();
                boolean z5 = is.b;
                return 1;
            case 8:
                if (obj instanceof go) {
                    return is.a((go) obj);
                }
                boolean z6 = is.b;
                iA = m83.a((String) obj);
                i = is.i(iA);
                break;
                break;
            case 9:
                return ((ro0) ((mk4) obj)).a((xt4) null);
            case 10:
                return is.a((mk4) obj);
            case 11:
                if (obj instanceof go) {
                    return is.a((go) obj);
                }
                boolean z7 = is.b;
                iA = ((byte[]) obj).length;
                i = is.i(iA);
                break;
                break;
            case 12:
                return is.i(((Integer) obj).intValue());
            case 13:
                if (obj instanceof kn4) {
                    return is.a(((kn4) obj).getNumber());
                }
                return is.a(((Integer) obj).intValue());
            case 14:
                ((Integer) obj).getClass();
                boolean z8 = is.b;
                return 4;
            case 15:
                ((Long) obj).getClass();
                boolean z9 = is.b;
                return 8;
            case 16:
                return is.i(is.j(((Integer) obj).intValue()));
            case 17:
                return is.a(is.b(((Long) obj).longValue()));
            default:
                ki4.g("There is no way to get here, but the compiler thinks otherwise.");
                return 0;
        }
        return i + iA;
    }

    public final void a() {
        nw2 nw2Var;
        Map mapUnmodifiableMap;
        Map mapUnmodifiableMap2;
        if (this.b) {
            return;
        }
        int i = this.a.b;
        int i2 = 0;
        while (true) {
            nw2Var = this.a;
            if (i2 >= i) {
                break;
            }
            Object obj = nw2Var.a(i2).b;
            if (obj instanceof ro0) {
                ((ro0) obj).k();
            }
            i2++;
        }
        Iterator it = nw2Var.b().iterator();
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            if (value instanceof ro0) {
                ((ro0) value).k();
            }
        }
        qp4 qp4Var = (qp4) this.a;
        if (!qp4Var.d) {
            if (qp4Var.b <= 0) {
                Iterator it2 = qp4Var.b().iterator();
                if (it2.hasNext()) {
                    ((Map.Entry) it2.next()).getKey().getClass();
                    ki4.p();
                    return;
                }
            } else {
                qp4Var.a(0).a.getClass();
                ki4.p();
                return;
            }
        }
        if (!qp4Var.d) {
            if (qp4Var.c.isEmpty()) {
                mapUnmodifiableMap = Collections.EMPTY_MAP;
            } else {
                mapUnmodifiableMap = Collections.unmodifiableMap(qp4Var.c);
            }
            qp4Var.c = mapUnmodifiableMap;
            if (qp4Var.f.isEmpty()) {
                mapUnmodifiableMap2 = Collections.EMPTY_MAP;
            } else {
                mapUnmodifiableMap2 = Collections.unmodifiableMap(qp4Var.f);
            }
            qp4Var.f = mapUnmodifiableMap2;
            qp4Var.d = true;
        }
        this.b = true;
    }

    public static int a(dd3 dd3Var, int i, Object obj) {
        int iH = is.h(i);
        if (dd3Var == dd3.e) {
            iH *= 2;
        }
        return a(dd3Var, obj) + iH;
    }
}
