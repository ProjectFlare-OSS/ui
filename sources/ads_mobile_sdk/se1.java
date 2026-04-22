package ads_mobile_sdk;

import defpackage.mj4;
import defpackage.vt4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class se1 {
    public static final vt4 b = new vt4();
    public final mj4 a;

    public se1(re1 re1Var) {
        this.a = (mj4) o41.a(re1Var, "messageInfoFactory");
    }

    public static re1 a() {
        mj4 mj4Var;
        if (jc.b) {
            mj4Var = b;
        } else {
            try {
                mj4Var = (mj4) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
            } catch (Exception unused) {
                mj4Var = b;
            }
        }
        return new re1(oo0.a, mj4Var);
    }

    public se1() {
        this(a());
    }
}
