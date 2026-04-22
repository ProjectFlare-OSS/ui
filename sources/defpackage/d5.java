package defpackage;

import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d5 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d5(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    private final void a() {
        wo1 wo1Var = (wo1) this.b;
        synchronized (wo1Var.c) {
            try {
                if (wo1Var.d) {
                    return;
                }
                Runnable runnable = (Runnable) wo1Var.c.pollFirst();
                wo1Var.d = runnable != null;
                while (runnable != null) {
                    try {
                        runnable.run();
                        synchronized (wo1Var.c) {
                            runnable = (Runnable) wo1Var.c.pollFirst();
                            wo1Var.d = runnable != null;
                        }
                    } catch (Throwable th) {
                        synchronized (wo1Var.c) {
                            wo1Var.d = false;
                            try {
                                wo1Var.a.execute(wo1Var.b);
                            } catch (RejectedExecutionException unused) {
                            }
                            throw th;
                        }
                    }
                }
            } finally {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:196:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x04bc  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0590  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x04bf A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instruction units count: 1984
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d5.run():void");
    }
}
