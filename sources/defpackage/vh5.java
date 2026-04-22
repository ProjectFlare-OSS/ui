package defpackage;

import java.lang.Thread;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vh5 implements Thread.UncaughtExceptionHandler {
    public final String a;
    public final /* synthetic */ ci5 b;

    public vh5(ci5 ci5Var, String str) {
        this.b = ci5Var;
        this.a = str;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final synchronized void uncaughtException(Thread thread, Throwable th) {
        if5 if5Var = ((ji5) this.b.b).f;
        ji5.l(if5Var);
        if5Var.g.c(th, this.a);
    }
}
