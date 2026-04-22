package androidx.work;

import android.content.Context;
import defpackage.bi3;
import defpackage.xw;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ListenableWorker {
    public final Context a;
    public final WorkerParameters b;
    public volatile boolean c;
    public boolean d;
    public boolean e;

    public ListenableWorker(Context context, WorkerParameters workerParameters) {
        if (context == null) {
            xw.l("Application Context is null");
            throw null;
        }
        if (workerParameters == null) {
            xw.l("WorkerParameters is null");
            throw null;
        }
        this.a = context;
        this.b = workerParameters;
    }

    public boolean a() {
        return this.e;
    }

    public void b() {
    }

    public abstract bi3 c();

    public final void e() {
        this.c = true;
        b();
    }
}
