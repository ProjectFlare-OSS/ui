package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class mi0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Bundle c;
    public final /* synthetic */ ri0 d;

    public /* synthetic */ mi0(ri0 ri0Var, String str, Bundle bundle, int i) {
        this.a = i;
        this.d = ri0Var;
        this.b = str;
        this.c = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        Bundle bundle = this.c;
        String str = this.b;
        ri0 ri0Var = this.d;
        switch (i) {
            case 0:
                ri0Var.b.extraCallback(str, bundle);
                break;
            default:
                ri0Var.b.onPostMessage(str, bundle);
                break;
        }
    }
}
