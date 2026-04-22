package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class u24 implements t24 {
    public final Set a;
    public final cp b;
    public final w24 c;

    public u24(Set set, cp cpVar, w24 w24Var) {
        this.a = set;
        this.b = cpVar;
        this.c = w24Var;
    }

    public final v24 a(String str, kw0 kw0Var, x14 x14Var) {
        Set set = this.a;
        if (set.contains(kw0Var)) {
            return new v24(this.b, str, kw0Var, x14Var, this.c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", kw0Var, set));
    }
}
