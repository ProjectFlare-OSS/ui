package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class oh {
    public final int a;
    public final ly2 b;
    public final fh c;
    public final String d;

    public oh(ly2 ly2Var, fh fhVar, String str) {
        this.b = ly2Var;
        this.c = fhVar;
        this.d = str;
        this.a = Arrays.hashCode(new Object[]{ly2Var, fhVar, str});
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof oh)) {
            return false;
        }
        oh ohVar = (oh) obj;
        return mk5.A(this.b, ohVar.b) && mk5.A(this.c, ohVar.c) && mk5.A(this.d, ohVar.d);
    }

    public final int hashCode() {
        return this.a;
    }
}
