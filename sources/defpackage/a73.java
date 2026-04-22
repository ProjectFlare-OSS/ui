package defpackage;

import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class a73 implements Closeable {
    public final s53 a;
    public final wy2 b;
    public final String c;
    public final int d;
    public final vd1 e;
    public final ge1 f;
    public final c73 g;
    public final a73 h;
    public final a73 i;
    public final a73 j;
    public final long k;
    public final long l;
    public final oe m;

    public a73(s53 s53Var, wy2 wy2Var, String str, int i, vd1 vd1Var, ge1 ge1Var, c73 c73Var, a73 a73Var, a73 a73Var2, a73 a73Var3, long j, long j2, oe oeVar) {
        s53Var.getClass();
        wy2Var.getClass();
        str.getClass();
        this.a = s53Var;
        this.b = wy2Var;
        this.c = str;
        this.d = i;
        this.e = vd1Var;
        this.f = ge1Var;
        this.g = c73Var;
        this.h = a73Var;
        this.i = a73Var2;
        this.j = a73Var3;
        this.k = j;
        this.l = j2;
        this.m = oeVar;
    }

    public static String b(a73 a73Var, String str) {
        a73Var.getClass();
        String strA = a73Var.f.a(str);
        if (strA == null) {
            return null;
        }
        return strA;
    }

    public final boolean c() {
        int i = this.d;
        return 200 <= i && i < 300;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        c73 c73Var = this.g;
        if (c73Var != null) {
            c73Var.close();
        } else {
            xw.p("response is not eligible for a body and must not be closed");
        }
    }

    public final y63 d() {
        y63 y63Var = new y63();
        y63Var.a = this.a;
        y63Var.b = this.b;
        y63Var.c = this.d;
        y63Var.d = this.c;
        y63Var.e = this.e;
        y63Var.f = this.f.c();
        y63Var.g = this.g;
        y63Var.h = this.h;
        y63Var.i = this.i;
        y63Var.j = this.j;
        y63Var.k = this.k;
        y63Var.l = this.l;
        y63Var.m = this.m;
        return y63Var;
    }

    public final String toString() {
        return "Response{protocol=" + this.b + ", code=" + this.d + ", message=" + this.c + ", url=" + this.a.a + '}';
    }
}
