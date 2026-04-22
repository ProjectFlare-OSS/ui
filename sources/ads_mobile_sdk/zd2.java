package ads_mobile_sdk;

import defpackage.as4;
import defpackage.d25;
import defpackage.lz2;
import defpackage.p6;
import defpackage.pl3;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zd2 implements d25 {
    public final defpackage.al a;
    public final int b;
    public final p6 c;

    public zd2(defpackage.al alVar, int i, p6 p6Var) {
        alVar.getClass();
        p6Var.getClass();
        this.a = alVar;
        this.b = i;
        this.c = p6Var;
    }

    @Override // defpackage.d25
    public final void a(pl3 pl3Var) {
        pl3Var.getClass();
        int i = this.b;
        if (i > 0) {
            pl3Var.w1 = Integer.valueOf(i);
        }
        pl3Var.T = new lz2(this.a);
        pl3Var.j1 = this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zd2)) {
            return false;
        }
        zd2 zd2Var = (zd2) obj;
        return defpackage.um1.d(this.a, zd2Var.a) && this.b == zd2Var.b && defpackage.um1.d(this.c, zd2Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + as4.b(this.b, this.a.hashCode() * 31);
    }

    public final String toString() {
        return "QualitySignal(appStats=" + this.a + ", numberOfRegisteredWebViews=" + this.b + ", adUnitQualitySignals=" + this.c + ")";
    }
}
