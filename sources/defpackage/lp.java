package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class lp {
    public static final /* synthetic */ AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(lp.class, "notCompletedCount$volatile");
    public final ym0[] a;
    private volatile /* synthetic */ int notCompletedCount$volatile;

    public lp(ym0[] ym0VarArr) {
        this.a = ym0VarArr;
        this.notCompletedCount$volatile = ym0VarArr.length;
    }
}
