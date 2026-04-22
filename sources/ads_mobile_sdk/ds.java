package ads_mobile_sdk;

import defpackage.ki4;
import defpackage.uj4;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ds {
    public int a;
    public int b;
    public es c;

    public static ds a(InputStream inputStream) {
        if (inputStream != null) {
            return new cs(inputStream);
        }
        uj4 uj4Var = new uj4(o41.a, 0, 0, false);
        try {
            uj4Var.d(0);
            return uj4Var;
        } catch (sa1 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static int b(int i) {
        return (-(i & 1)) ^ (i >>> 1);
    }

    public abstract int a();

    public abstract void a(int i);

    public abstract boolean b();

    public abstract void c(int i);

    public abstract boolean c();

    public abstract int d(int i);

    public abstract eo d();

    public abstract double e();

    public abstract boolean e(int i);

    public abstract int f();

    public abstract int g();

    public abstract long h();

    public abstract float i();

    public abstract int j();

    public abstract long k();

    public abstract int l();

    public abstract long m();

    public abstract int n();

    public abstract long o();

    public abstract String p();

    public abstract String q();

    public abstract int r();

    public abstract int s();

    public abstract long t();

    public final void u() throws sa1 {
        int iR;
        do {
            iR = r();
            if (iR == 0) {
                return;
            }
            int i = this.a;
            int i2 = this.b;
            if (i + i2 >= 100) {
                ki4.l("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
                return;
            } else {
                this.b = i2 + 1;
                this.b--;
            }
        } while (e(iR));
    }

    public static long a(long j) {
        return (-(j & 1)) ^ (j >>> 1);
    }
}
