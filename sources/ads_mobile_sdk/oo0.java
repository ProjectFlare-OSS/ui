package ads_mobile_sdk;

import defpackage.ki4;
import defpackage.mj4;
import defpackage.ui4;
import defpackage.xw;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class oo0 implements mj4 {
    public static final oo0 a = new oo0();

    @Override // defpackage.mj4
    public final boolean a(Class cls) {
        return ro0.class.isAssignableFrom(cls);
    }

    @Override // defpackage.mj4
    public final ui4 b(Class cls) {
        if (!ro0.class.isAssignableFrom(cls)) {
            xw.l("Unsupported message type: ".concat(cls.getName()));
            return null;
        }
        try {
            return (ui4) ro0.a(cls.asSubclass(ro0.class)).b();
        } catch (Exception e) {
            ki4.m("Unable to get message info for ".concat(cls.getName()), e);
            return null;
        }
    }
}
