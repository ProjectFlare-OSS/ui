package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ax extends zc0 {
    public static final String h = g02.g("BrdcstRcvrCnstrntTrckr");
    public final ni g;

    public ax(Context context, x24 x24Var) {
        super(context, x24Var);
        this.g = new ni(2, this);
    }

    @Override // defpackage.zc0
    public final void d() {
        g02.e().b(h, getClass().getSimpleName().concat(": registering receiver"), new Throwable[0]);
        this.b.registerReceiver(this.g, f());
    }

    @Override // defpackage.zc0
    public final void e() {
        g02.e().b(h, getClass().getSimpleName().concat(": unregistering receiver"), new Throwable[0]);
        this.b.unregisterReceiver(this.g);
    }

    public abstract IntentFilter f();

    public abstract void g(Intent intent);
}
