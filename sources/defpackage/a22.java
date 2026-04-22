package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class a22 {
    public final f12 a;
    public final Throwable b;

    public a22(f12 f12Var) {
        this.a = f12Var;
        this.b = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a22)) {
            return false;
        }
        a22 a22Var = (a22) obj;
        f12 f12Var = this.a;
        if (f12Var != null && f12Var == a22Var.a) {
            return true;
        }
        Throwable th = this.b;
        if (th == null || a22Var.b == null) {
            return false;
        }
        return th.toString().equals(th.toString());
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public a22(Throwable th) {
        this.b = th;
        this.a = null;
    }
}
