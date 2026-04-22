package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class be1 {
    public static final ly d;
    public static final ly e;
    public static final ly f;
    public static final ly g;
    public static final ly h;
    public static final ly i;
    public final ly a;
    public final ly b;
    public final int c;

    static {
        ly lyVar = ly.d;
        d = xm5.n(":");
        e = xm5.n(":status");
        f = xm5.n(":method");
        g = xm5.n(":path");
        h = xm5.n(":scheme");
        i = xm5.n(":authority");
    }

    public be1(ly lyVar, ly lyVar2) {
        lyVar.getClass();
        lyVar2.getClass();
        this.a = lyVar;
        this.b = lyVar2;
        this.c = lyVar2.a() + lyVar.a() + 32;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof be1)) {
            return false;
        }
        be1 be1Var = (be1) obj;
        return um1.d(this.a, be1Var.a) && um1.d(this.b, be1Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return this.a.h() + ": " + this.b.h();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public be1(String str, String str2) {
        this(xm5.n(str), xm5.n(str2));
        str.getClass();
        str2.getClass();
        ly lyVar = ly.d;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public be1(ly lyVar, String str) {
        this(lyVar, xm5.n(str));
        lyVar.getClass();
        str.getClass();
        ly lyVar2 = ly.d;
    }
}
