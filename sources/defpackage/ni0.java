package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ni0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Bundle b;
    public final /* synthetic */ ri0 c;

    public /* synthetic */ ni0(ri0 ri0Var, Bundle bundle, int i) {
        this.a = i;
        this.c = ri0Var;
        this.b = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        Bundle bundle = this.b;
        ri0 ri0Var = this.c;
        switch (i) {
            case 0:
                ri0Var.b.onMessageChannelReady(bundle);
                break;
            default:
                ri0Var.b.onMinimized(bundle);
                break;
        }
    }
}
