package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class og4 {
    public String a;
    public int b = 1;
    public String c;
    public String d;
    public ak0 e;
    public ak0 f;
    public long g;
    public long h;
    public long i;
    public cd0 j;
    public int k;
    public int l;
    public long m;
    public long n;
    public long o;
    public long p;
    public boolean q;
    public int r;

    static {
        g02.g("WorkSpec");
    }

    public og4(String str, String str2) {
        ak0 ak0Var = ak0.c;
        this.e = ak0Var;
        this.f = ak0Var;
        this.j = cd0.i;
        this.l = 1;
        this.m = 30000L;
        this.p = -1L;
        this.r = 1;
        this.a = str;
        this.c = str2;
    }

    public final long a() {
        int i;
        if (this.b == 1 && (i = this.k) > 0) {
            int i2 = this.l;
            long j = this.m;
            return Math.min(18000000L, i2 == 2 ? j * ((long) i) : (long) Math.scalb(j, i - 1)) + this.n;
        }
        if (!c()) {
            long jCurrentTimeMillis = this.n;
            if (jCurrentTimeMillis == 0) {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            return jCurrentTimeMillis + this.g;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        long j2 = this.n;
        if (j2 == 0) {
            j2 = this.g + jCurrentTimeMillis2;
        }
        long j3 = this.i;
        long j4 = this.h;
        if (j3 != j4) {
            return j2 + j4 + (j2 == 0 ? j3 * (-1) : 0L);
        }
        return j2 + (j2 != 0 ? j4 : 0L);
    }

    public final boolean b() {
        return !cd0.i.equals(this.j);
    }

    public final boolean c() {
        return this.h != 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || og4.class != obj.getClass()) {
            return false;
        }
        og4 og4Var = (og4) obj;
        if (this.g != og4Var.g || this.h != og4Var.h || this.i != og4Var.i || this.k != og4Var.k || this.m != og4Var.m || this.n != og4Var.n || this.o != og4Var.o || this.p != og4Var.p || this.q != og4Var.q || !this.a.equals(og4Var.a) || this.b != og4Var.b || !this.c.equals(og4Var.c)) {
            return false;
        }
        String str = this.d;
        String str2 = og4Var.d;
        if (str != null) {
            if (!str.equals(str2)) {
                return false;
            }
        } else if (str2 != null) {
            return false;
        }
        return this.e.equals(og4Var.e) && this.f.equals(og4Var.f) && this.j.equals(og4Var.j) && this.l == og4Var.l && this.r == og4Var.r;
    }

    public final int hashCode() {
        int iK = s82.k((nm4.q(this.b) + (this.a.hashCode() * 31)) * 31, this.c, 31);
        String str = this.d;
        int iHashCode = (this.f.hashCode() + ((this.e.hashCode() + ((iK + (str != null ? str.hashCode() : 0)) * 31)) * 31)) * 31;
        long j = this.g;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.h;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.i;
        int iQ = (nm4.q(this.l) + ((((this.j.hashCode() + ((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31)) * 31) + this.k) * 31)) * 31;
        long j4 = this.m;
        int i3 = (iQ + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.n;
        int i4 = (i3 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
        long j6 = this.o;
        int i5 = (i4 + ((int) (j6 ^ (j6 >>> 32)))) * 31;
        long j7 = this.p;
        return nm4.q(this.r) + ((((i5 + ((int) (j7 ^ (j7 >>> 32)))) * 31) + (this.q ? 1 : 0)) * 31);
    }

    public final String toString() {
        return pk4.p(new StringBuilder("{WorkSpec: "), this.a, "}");
    }
}
