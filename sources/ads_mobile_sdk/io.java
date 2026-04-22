package ads_mobile_sdk;

import android.os.SystemClock;
import defpackage.as4;
import defpackage.mr4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class io {
    public final mr4 a;
    public final long b;

    public io(mr4 mr4Var, long j) {
        mr4Var.getClass();
        this.a = mr4Var;
        this.b = j;
    }

    public final boolean a() {
        int i = defpackage.es0.d;
        this.a.getClass();
        return defpackage.es0.c(as4.H(SystemClock.elapsedRealtime(), defpackage.gs0.MILLISECONDS), this.b) >= 0;
    }

    public /* synthetic */ io(mr4 mr4Var, long j, int i) {
        this(mr4Var, j);
    }
}
