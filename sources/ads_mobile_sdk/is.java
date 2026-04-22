package ads_mobile_sdk;

import defpackage.mk4;
import defpackage.xt4;
import defpackage.xw;
import defpackage.zx4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class is extends zx4 {
    public static final boolean b = g73.e;
    public js a;

    public static int b(int i, long j) {
        return a(b(j)) + h(i);
    }

    public static int c(int i, int i2) {
        return i(j(i2)) + h(i);
    }

    public static int d(int i, int i2) {
        return i(i2) + h(i);
    }

    public static int e(int i) {
        return h(i) + 4;
    }

    public static int f(int i) {
        return h(i) + 4;
    }

    public static int g(int i) {
        return h(i) + 8;
    }

    public static int h(int i) {
        return i(i << 3);
    }

    public static int i(int i) {
        return (352 - (Integer.numberOfLeadingZeros(i) * 9)) >>> 6;
    }

    public static int j(int i) {
        return (i >> 31) ^ (i << 1);
    }

    public final void a() {
        if (b() > 0) {
            xw.p("Did not write as much data as expected.");
        } else {
            if (b() >= 0) {
                return;
            }
            xw.p("Wrote more data than expected.");
        }
    }

    public abstract void a(byte b2);

    public abstract void a(int i, boolean z);

    public abstract void a(String str);

    public abstract void a(byte[] bArr, int i);

    public abstract int b();

    public abstract void b(int i, go goVar);

    public abstract void b(go goVar);

    public abstract void b(String str, int i);

    public abstract void b(mk4 mk4Var);

    public abstract void c(long j);

    public abstract void d(int i, long j);

    public abstract void d(long j);

    public abstract void e(int i, int i2);

    public abstract void e(int i, long j);

    public abstract void f(int i, int i2);

    public abstract void g(int i, int i2);

    public abstract void h(int i, int i2);

    public abstract void k(int i);

    public abstract void l(int i);

    public abstract void m(int i);

    public static int d(int i) {
        return h(i) + 8;
    }

    public static long b(long j) {
        return (j >> 63) ^ (j << 1);
    }

    public static int c(int i) {
        return h(i) + 4;
    }

    public static int b(int i) {
        return h(i) + 8;
    }

    public static int c(int i, long j) {
        return a(j) + h(i);
    }

    public static int b(int i, int i2) {
        return a(i2) + h(i);
    }

    public static int a(int i) {
        return h(i) + 1;
    }

    public static int a(int i, go goVar) {
        return a(goVar) + h(i);
    }

    public static int a(go goVar) {
        int size = goVar.size();
        return i(size) + size;
    }

    public static int a(int i, int i2) {
        return a(i2) + h(i);
    }

    public static int a(int i, long j) {
        return a(j) + h(i);
    }

    public static int a(mk4 mk4Var) {
        int iA = ((ro0) mk4Var).a((xt4) null);
        return i(iA) + iA;
    }

    public static int a(String str, int i) {
        int iH = h(i);
        int iA = m83.a(str);
        return i(iA) + iA + iH;
    }

    public static int a(long j) {
        return (640 - (Long.numberOfLeadingZeros(j) * 9)) >>> 6;
    }
}
