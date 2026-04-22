package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class jp0 extends Exception {
    public final Throwable a;

    public jp0(Throwable th, bf0 bf0Var, ye0 ye0Var) {
        super("Coroutine dispatcher " + bf0Var + " threw an exception, context = " + ye0Var, th);
        this.a = th;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.a;
    }
}
