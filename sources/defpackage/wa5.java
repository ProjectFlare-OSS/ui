package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wa5 implements Callable {
    public static final /* synthetic */ wa5 a = new wa5();

    @Override // java.util.concurrent.Callable
    public final Object call() {
        mq5 mq5Var = new mq5("internal.platform", 4);
        mq5Var.b.put("getVersion", new mq5("getVersion", 3));
        return mq5Var;
    }
}
