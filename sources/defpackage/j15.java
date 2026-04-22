package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class j15 implements fh {
    public static final j15 c;
    public final boolean a;
    public final String b;

    static {
        ps3 ps3Var = new ps3(19, false);
        ps3Var.b = Boolean.FALSE;
        c = new j15(ps3Var);
    }

    public j15(ps3 ps3Var) {
        this.a = ((Boolean) ps3Var.b).booleanValue();
        this.b = (String) ps3Var.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof j15)) {
            return false;
        }
        j15 j15Var = (j15) obj;
        return mk5.A(null, null) && this.a == j15Var.a && mk5.A(this.b, j15Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{null, Boolean.valueOf(this.a), this.b});
    }
}
