package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class gh3 {
    public static final fh3 Companion = new fh3();
    public static final er1[] d;
    public final kh3 a;
    public final d04 b;
    public final Map c;

    static {
        zr3 zr3Var = zr3.a;
        d = new er1[]{null, null, new fx1(gx2.a)};
    }

    public /* synthetic */ gh3(int i, kh3 kh3Var, d04 d04Var, Map map) {
        if (1 != (i & 1)) {
            q74.Y(i, 1, eh3.a.d());
            throw null;
        }
        this.a = kh3Var;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = d04Var;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = map;
        }
    }

    public static gh3 a(gh3 gh3Var, kh3 kh3Var, d04 d04Var, Map map, int i) {
        if ((i & 1) != 0) {
            kh3Var = gh3Var.a;
        }
        if ((i & 2) != 0) {
            d04Var = gh3Var.b;
        }
        if ((i & 4) != 0) {
            map = gh3Var.c;
        }
        gh3Var.getClass();
        kh3Var.getClass();
        return new gh3(kh3Var, d04Var, map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gh3)) {
            return false;
        }
        gh3 gh3Var = (gh3) obj;
        return um1.d(this.a, gh3Var.a) && um1.d(this.b, gh3Var.b) && um1.d(this.c, gh3Var.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        d04 d04Var = this.b;
        int iHashCode2 = (iHashCode + (d04Var == null ? 0 : Long.hashCode(d04Var.a))) * 31;
        Map map = this.c;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "SessionData(sessionDetails=" + this.a + ", backgroundTime=" + this.b + ", processDataMap=" + this.c + ')';
    }

    public gh3(kh3 kh3Var, d04 d04Var, Map map) {
        kh3Var.getClass();
        this.a = kh3Var;
        this.b = d04Var;
        this.c = map;
    }
}
