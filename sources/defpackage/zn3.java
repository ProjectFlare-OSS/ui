package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zn3 {
    public do3 a;
    public long b;
    public boolean c;
    public int d;

    public zn3(long j, do3 do3Var) {
        int iD;
        int iNumberOfTrailingZeros;
        this.a = do3Var;
        this.b = j;
        uc3 uc3Var = fo3.a;
        if (j != 0) {
            do3 do3VarD = d();
            long j2 = do3VarD.c;
            long[] jArr = do3VarD.d;
            if (jArr != null) {
                j = jArr[0];
            } else {
                long j3 = do3VarD.b;
                if (j3 != 0) {
                    iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j3);
                } else {
                    long j4 = do3VarD.a;
                    if (j4 != 0) {
                        j2 += 64;
                        iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j4);
                    }
                }
                j = ((long) iNumberOfTrailingZeros) + j2;
            }
            synchronized (fo3.c) {
                iD = fo3.f.d(j);
            }
        } else {
            iD = -1;
        }
        this.d = iD;
    }

    public static void q(zn3 zn3Var) {
        fo3.b.C(zn3Var);
    }

    public final void a() {
        synchronized (fo3.c) {
            b();
            p();
        }
    }

    public void b() {
        fo3.d = fo3.d.b(g());
    }

    public abstract void c();

    public do3 d() {
        return this.a;
    }

    public abstract q81 e();

    public abstract boolean f();

    public long g() {
        return this.b;
    }

    public int h() {
        return 0;
    }

    public abstract q81 i();

    public final zn3 j() {
        jo2 jo2Var = fo3.b;
        zn3 zn3Var = (zn3) jo2Var.get();
        jo2Var.C(this);
        return zn3Var;
    }

    public abstract void k();

    public abstract void l();

    public abstract void m();

    public abstract void n(hr3 hr3Var);

    public final void o() {
        int i = this.d;
        if (i >= 0) {
            fo3.u(i);
            this.d = -1;
        }
    }

    public void p() {
        o();
    }

    public void r(do3 do3Var) {
        this.a = do3Var;
    }

    public void s(long j) {
        this.b = j;
    }

    public void t(int i) {
        throw new IllegalStateException("Updating write count is not supported for this snapshot");
    }

    public abstract zn3 u(q81 q81Var);
}
