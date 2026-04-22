package defpackage;

import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ev0 extends mk5 {
    public final /* synthetic */ mk5 j;
    public final /* synthetic */ ThreadPoolExecutor k;

    public ev0(mk5 mk5Var, ThreadPoolExecutor threadPoolExecutor) {
        this.j = mk5Var;
        this.k = threadPoolExecutor;
    }

    @Override // defpackage.mk5
    public final void Y(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.k;
        try {
            this.j.Y(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // defpackage.mk5
    public final void Z(o14 o14Var) {
        ThreadPoolExecutor threadPoolExecutor = this.k;
        try {
            this.j.Z(o14Var);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
