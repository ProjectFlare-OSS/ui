package ads_mobile_sdk;

import defpackage.bn4;
import defpackage.dk4;
import defpackage.lr4;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ru2 implements lr4 {
    public final String a;
    public final String b;
    public final bn4 c;
    public final dk4 d;
    public final o23 e;

    public ru2(String str, String str2, dk4 dk4Var, bn4 bn4Var, o23 o23Var) {
        this.a = str;
        this.b = str2;
        this.d = dk4Var;
        this.c = bn4Var;
        this.e = o23Var;
    }

    public abstract void a(Method method, dk4 dk4Var);

    @Override // java.util.concurrent.Callable
    public final Object call() {
        try {
            this.e.b();
            Method methodA = ((hh1) this.c).a(this.a, this.b);
            if (methodA != null) {
                a(methodA, this.d);
            }
            this.e.a();
            return null;
        } catch (Throwable th) {
            try {
                this.e.a(th);
                throw th;
            } catch (Throwable th2) {
                this.e.a();
                throw th2;
            }
        }
    }
}
