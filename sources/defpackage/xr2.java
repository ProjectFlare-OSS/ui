package defpackage;

import android.content.Intent;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xr2 {
    public final boolean a;
    public final long b;
    public final Intent[] c;

    public xr2(boolean z, long j, Intent[] intentArr) {
        this.a = z;
        this.b = j;
        this.c = intentArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xr2)) {
            return false;
        }
        xr2 xr2Var = (xr2) obj;
        return this.a == xr2Var.a && this.b == xr2Var.b && um1.d(this.c, xr2Var.c);
    }

    public final int hashCode() {
        int iH = pk4.h(Boolean.hashCode(this.a) * 31, this.b, 31);
        Intent[] intentArr = this.c;
        return iH + (intentArr == null ? 0 : Arrays.hashCode(intentArr));
    }

    public final String toString() {
        String string = Arrays.toString(this.c);
        StringBuilder sb = new StringBuilder("PermissionGrantData(isUserTryingToGrant=");
        sb.append(this.a);
        sb.append(", timeStarted=");
        sb.append(this.b);
        return pk4.q(sb, ", returnIntents=", string, ")");
    }
}
