package ads_mobile_sdk;

import defpackage.ki4;
import defpackage.mj4;
import defpackage.ui4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class re1 implements mj4 {
    public final mj4[] a;

    public re1(mj4... mj4VarArr) {
        this.a = mj4VarArr;
    }

    @Override // defpackage.mj4
    public final boolean a(Class cls) {
        for (mj4 mj4Var : this.a) {
            if (mj4Var.a(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.mj4
    public final ui4 b(Class cls) {
        for (mj4 mj4Var : this.a) {
            if (mj4Var.a(cls)) {
                return mj4Var.b(cls);
            }
        }
        ki4.t("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }
}
