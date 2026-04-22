package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class yz4 {
    public final oh a;
    public final fz0 b;

    public /* synthetic */ yz4(oh ohVar, fz0 fz0Var) {
        this.a = ohVar;
        this.b = fz0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof yz4)) {
            return false;
        }
        yz4 yz4Var = (yz4) obj;
        return mk5.A(this.a, yz4Var.a) && mk5.A(this.b, yz4Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        l92 l92Var = new l92(this);
        l92Var.g(this.a, "key");
        l92Var.g(this.b, "feature");
        return l92Var.toString();
    }
}
