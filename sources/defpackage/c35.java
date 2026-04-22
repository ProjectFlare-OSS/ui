package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class c35 extends Exception {
    public final pb0 a;

    public c35(pb0 pb0Var) {
        n95.d("ResolvableConnectionException can only be created with a connection result containing a resolution.", (pb0Var.g == 0 || pb0Var.h == null) ? false : true);
        this.a = pb0Var;
    }
}
