package androidx.work;

import android.content.Context;
import defpackage.bi3;
import defpackage.cd;
import defpackage.qy1;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class Worker extends ListenableWorker {
    public bi3 f;

    public Worker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    @Override // androidx.work.ListenableWorker
    public final bi3 c() {
        this.f = new bi3();
        this.b.c.execute(new cd(29, this));
        return this.f;
    }

    public abstract qy1 g();
}
