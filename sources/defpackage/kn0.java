package defpackage;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kn0 implements on0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ nn0 b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ TimeUnit f;

    public /* synthetic */ kn0(nn0 nn0Var, Runnable runnable, long j, long j2, TimeUnit timeUnit, int i) {
        this.a = i;
        this.b = nn0Var;
        this.c = runnable;
        this.d = j;
        this.e = j2;
        this.f = timeUnit;
    }

    @Override // defpackage.on0
    public final ScheduledFuture a(b93 b93Var) {
        int i = this.a;
        Runnable runnable = this.c;
        nn0 nn0Var = this.b;
        switch (i) {
            case 0:
                return nn0Var.b.scheduleAtFixedRate(new ln0(nn0Var, runnable, b93Var, 0), this.d, this.e, this.f);
            default:
                return nn0Var.b.scheduleWithFixedDelay(new ln0(nn0Var, runnable, b93Var, 2), this.d, this.e, this.f);
        }
    }
}
