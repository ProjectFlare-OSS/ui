package ads_mobile_sdk;

import defpackage.cw4;
import defpackage.hw4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class rv2 implements cw4 {
    public static final Object c = new Object();
    public volatile cw4 a;
    public volatile Object b = c;

    public rv2(hw4 hw4Var) {
        this.a = hw4Var;
    }

    public static cw4 a(hw4 hw4Var) {
        return ((hw4Var instanceof rv2) || (hw4Var instanceof jf0)) ? hw4Var : new rv2(hw4Var);
    }

    @Override // defpackage.nv4
    public final Object get() {
        Object obj = this.b;
        if (obj != c) {
            return obj;
        }
        cw4 cw4Var = this.a;
        if (cw4Var == null) {
            return this.b;
        }
        Object obj2 = cw4Var.get();
        this.b = obj2;
        this.a = null;
        return obj2;
    }
}
