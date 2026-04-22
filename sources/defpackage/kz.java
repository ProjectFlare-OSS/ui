package defpackage;

import androidx.work.impl.WorkDatabase;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class kz extends mz {
    public final /* synthetic */ ig4 b;
    public final /* synthetic */ UUID c;

    public kz(ig4 ig4Var, UUID uuid) {
        this.b = ig4Var;
        this.c = uuid;
    }

    @Override // defpackage.mz
    public final void b() {
        ig4 ig4Var = this.b;
        WorkDatabase workDatabase = ig4Var.c;
        workDatabase.c();
        try {
            mz.a(ig4Var, this.c.toString());
            workDatabase.q();
            workDatabase.h();
            kd3.a(ig4Var.b, ig4Var.c, ig4Var.e);
        } catch (Throwable th) {
            workDatabase.h();
            throw th;
        }
    }
}
