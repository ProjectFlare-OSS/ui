package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class o45 implements c45 {
    @Override // defpackage.c45
    public final Boolean a() {
        return Boolean.FALSE;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return obj instanceof o45;
    }

    @Override // defpackage.c45
    public final String h() {
        return "undefined";
    }

    @Override // defpackage.c45
    public final Iterator k() {
        return null;
    }

    @Override // defpackage.c45
    public final c45 o(String str, k24 k24Var, ArrayList arrayList) {
        throw new IllegalStateException("Undefined has no function ".concat(str));
    }

    @Override // defpackage.c45
    public final Double p() {
        return Double.valueOf(Double.NaN);
    }

    @Override // defpackage.c45
    public final c45 q() {
        return c45.po;
    }
}
