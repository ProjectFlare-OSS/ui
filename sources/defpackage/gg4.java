package defpackage;

import androidx.work.impl.WorkDatabase;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class gg4 {
    public final x24 a;
    public final qx2 b;
    public final l35 c;

    static {
        g02.g("WMFgUpdater");
    }

    public gg4(WorkDatabase workDatabase, qx2 qx2Var, x24 x24Var) {
        this.b = qx2Var;
        this.a = x24Var;
        this.c = workDatabase.w();
    }
}
