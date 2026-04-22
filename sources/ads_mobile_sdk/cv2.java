package ads_mobile_sdk;

import defpackage.cw4;
import defpackage.hw4;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class cv2 implements hw4 {
    public final cw4 a;
    public final cw4 b;
    public final cw4 c;
    public final cw4 d;
    public final cw4 e;
    public final cw4 f;

    public cv2(cw4 cw4Var, cw4 cw4Var2, cw4 cw4Var3, cw4 cw4Var4, cw4 cw4Var5, cw4 cw4Var6) {
        this.a = cw4Var;
        this.b = cw4Var2;
        this.c = cw4Var3;
        this.d = cw4Var4;
        this.e = cw4Var5;
        this.f = cw4Var6;
    }

    @Override // defpackage.nv4
    public final Object get() {
        return new bv2(jf0.a(this.a), jf0.a(this.b), jf0.a(this.c), (j5) this.d.get(), (ExecutorService) this.e.get(), (n33) this.f.get());
    }
}
