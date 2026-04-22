package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class y63 {
    public s53 a;
    public wy2 b;
    public String d;
    public vd1 e;
    public c73 g;
    public a73 h;
    public a73 i;
    public a73 j;
    public long k;
    public long l;
    public oe m;
    public int c = -1;
    public te2 f = new te2(25);

    public static void b(a73 a73Var, String str) {
        if (a73Var != null) {
            if (a73Var.g != null) {
                xw.o(str.concat(".body != null"));
                return;
            }
            if (a73Var.h != null) {
                xw.o(str.concat(".networkResponse != null"));
            } else if (a73Var.i != null) {
                xw.o(str.concat(".cacheResponse != null"));
            } else {
                if (a73Var.j == null) {
                    return;
                }
                xw.o(str.concat(".priorResponse != null"));
            }
        }
    }

    public final a73 a() {
        int i = this.c;
        if (i < 0) {
            m23.i(this.c, "code < 0: ");
            return null;
        }
        s53 s53Var = this.a;
        if (s53Var == null) {
            xw.p("request == null");
            return null;
        }
        wy2 wy2Var = this.b;
        if (wy2Var == null) {
            xw.p("protocol == null");
            return null;
        }
        String str = this.d;
        if (str != null) {
            return new a73(s53Var, wy2Var, str, i, this.e, this.f.q(), this.g, this.h, this.i, this.j, this.k, this.l, this.m);
        }
        xw.p("message == null");
        return null;
    }
}
