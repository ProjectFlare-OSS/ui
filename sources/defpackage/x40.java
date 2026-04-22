package defpackage;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class x40 {
    public int a;
    public Object b;

    public x40(int i) {
        this.a = i;
    }

    public static int t(int i, FileInputStream fileInputStream) throws IOException {
        if ((i & UserMetadata.MAX_ROLLOUT_ASSIGNMENTS) == 0) {
            return i;
        }
        int i2 = i & 127;
        int i3 = 7;
        while (i3 < 32) {
            int i4 = fileInputStream.read();
            if (i4 == -1) {
                throw dn1.e();
            }
            i2 |= (i4 & 127) << i3;
            if ((i4 & UserMetadata.MAX_ROLLOUT_ASSIGNMENTS) == 0) {
                return i2;
            }
            i3 += 7;
        }
        while (i3 < 64) {
            int i5 = fileInputStream.read();
            if (i5 == -1) {
                throw dn1.e();
            }
            if ((i5 & UserMetadata.MAX_ROLLOUT_ASSIGNMENTS) == 0) {
                return i2;
            }
            i3 += 7;
        }
        throw dn1.c();
    }

    public abstract int A();

    public abstract int B();

    public abstract long C();

    public abstract boolean D(int i);

    public void E() throws en1 {
        int iA;
        do {
            iA = A();
            if (iA == 0) {
                return;
            }
            int i = this.a;
            if (i >= 100) {
                throw new en1("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            }
            this.a = i + 1;
            this.a--;
        } while (D(iA));
    }

    public abstract void a(int i);

    public abstract int b();

    public abstract boolean c();

    public abstract void d(de4 de4Var);

    public abstract void e(de4 de4Var);

    public abstract ue4 f(ue4 ue4Var, List list);

    public abstract ps3 g(de4 de4Var, ps3 ps3Var);

    public abstract void h(int i);

    public abstract int i(int i);

    public abstract boolean k();

    public abstract jy l();

    public abstract double m();

    public abstract int n();

    public abstract int o();

    public abstract long p();

    public abstract float q();

    public abstract int r();

    public abstract long s();

    public abstract int u();

    public abstract long v();

    public abstract int w();

    public abstract long x();

    public abstract String y();

    public abstract String z();
}
