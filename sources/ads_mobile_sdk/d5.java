package ads_mobile_sdk;

import android.content.Context;
import defpackage.cw4;
import defpackage.hw4;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class d5 implements hw4 {
    public final cw4 a;

    public d5(e41 e41Var) {
        this.a = e41Var;
    }

    @Override // defpackage.nv4
    public final Object get() {
        File dir = ((Context) this.a.get()).getDir("yqzdkcache", 0);
        defpackage.cf1.h(dir);
        return dir;
    }
}
