package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public interface p80 {
    default Object a(Class cls) {
        return h(kz2.a(cls));
    }

    default Set b(kz2 kz2Var) {
        return (Set) d(kz2Var).get();
    }

    default az2 c(Class cls) {
        return f(kz2.a(cls));
    }

    az2 d(kz2 kz2Var);

    zm0 e(kz2 kz2Var);

    az2 f(kz2 kz2Var);

    default Object h(kz2 kz2Var) {
        az2 az2VarF = f(kz2Var);
        if (az2VarF == null) {
            return null;
        }
        return az2VarF.get();
    }

    default zm0 i(Class cls) {
        return e(kz2.a(cls));
    }
}
