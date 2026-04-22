package ads_mobile_sdk;

import defpackage.cw4;
import defpackage.xw;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class po2 {
    public static final /* synthetic */ boolean c = true;
    public final List a;
    public final List b = defpackage.dk0.h(0);

    public po2(int i) {
        this.a = defpackage.dk0.h(i);
    }

    public final qo2 a() {
        boolean z = c;
        if (!z && defpackage.dk0.d(this.a)) {
            xw.i("Codegen error?  Duplicates in the provider list");
            return null;
        }
        if (z || !defpackage.dk0.d(this.b)) {
            return new qo2(this.a, this.b);
        }
        xw.i("Codegen error?  Duplicates in the provider list");
        return null;
    }

    public final void a(cw4 cw4Var) {
        if (c || cw4Var != null) {
            this.a.add(cw4Var);
        } else {
            xw.i("Codegen error? Null provider");
        }
    }
}
