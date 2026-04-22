package ads_mobile_sdk;

import defpackage.d25;
import defpackage.pk4;
import defpackage.pl3;
import defpackage.u72;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xg1 implements d25 {
    public final long a;
    public final long b;
    public final long c;
    public final int d;

    public xg1(long j, long j2, long j3, int i) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = i;
    }

    @Override // defpackage.d25
    public final void a(pl3 pl3Var) {
        pl3Var.getClass();
        u72 u72Var = pl3Var.f0.c;
        u72Var.a = Long.valueOf(this.a);
        u72Var.b = Long.valueOf(this.b);
        u72Var.c = Long.valueOf(this.c);
        u72Var.d = Integer.valueOf(this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xg1)) {
            return false;
        }
        xg1 xg1Var = (xg1) obj;
        return this.a == xg1Var.a && this.b == xg1Var.b && this.c == xg1Var.c && this.d == xg1Var.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + pk4.h(pk4.h(Long.hashCode(this.a) * 31, this.b, 31), this.c, 31);
    }

    public final String toString() {
        long j = this.a;
        long j2 = this.b;
        long j3 = this.c;
        int i = this.d;
        StringBuilder sb = new StringBuilder("MemorySignal(runtimeFreeMemory=");
        sb.append(j);
        sb.append(", runtimeMaxMemory=");
        sb.append(j2);
        sb.append(", runtimeTotalMemory=");
        sb.append(j3);
        sb.append(", webviewCount=");
        return pk4.n(sb, i, ")");
    }
}
