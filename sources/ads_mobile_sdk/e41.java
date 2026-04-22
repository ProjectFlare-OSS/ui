package ads_mobile_sdk;

import defpackage.hw4;
import defpackage.ki4;
import defpackage.xk4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class e41 implements hw4, xk4 {
    public static final e41 b = new e41(null);
    public final Object a;

    public e41(Object obj) {
        this.a = obj;
    }

    public static e41 a(Object obj) {
        if (obj != null) {
            return new e41(obj);
        }
        ki4.q("instance cannot be null");
        return null;
    }

    @Override // defpackage.nv4
    public final Object get() {
        return this.a;
    }
}
