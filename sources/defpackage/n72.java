package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class n72 {
    public final int a;
    public final Bundle b;

    public n72(int i, Bundle bundle) {
        if (i == 0) {
            throw null;
        }
        this.a = i;
        this.b = bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof n72)) {
            return false;
        }
        n72 n72Var = (n72) obj;
        return this.a == n72Var.a && this.b.equals(n72Var.b);
    }
}
