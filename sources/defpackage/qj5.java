package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qj5 extends gd5 {
    private static final qj5 zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private hk5 zzh;
    private int zzi;

    static {
        qj5 qj5Var = new qj5();
        zzb = qj5Var;
        gd5.f(qj5.class, qj5Var);
    }

    public static /* synthetic */ void o(qj5 qj5Var, lm5 lm5Var) {
        qj5Var.zzf = lm5Var;
        qj5Var.zze = 7;
    }

    public static /* synthetic */ void p(qj5 qj5Var, jn5 jn5Var) {
        qj5Var.zzf = jn5Var;
        qj5Var.zze = 6;
    }

    public static /* synthetic */ void q(qj5 qj5Var, int i) {
        qj5Var.zzg = i - 1;
        qj5Var.zzd |= 1;
    }

    public static mj5 r() {
        return (mj5) zzb.k();
    }

    public static qj5 s(byte[] bArr) throws be5 {
        gd5 gd5Var = zzb;
        int length = bArr.length;
        qc5 qc5Var = qc5.a;
        int i = fb5.a;
        qc5 qc5Var2 = qc5.a;
        if (length != 0) {
            gd5 gd5Var2 = (gd5) gd5Var.j(4);
            try {
                eh5 eh5VarA = vg5.c.a(gd5Var2.getClass());
                pl plVar = new pl();
                qc5Var2.getClass();
                eh5VarA.g(gd5Var2, bArr, 0, length, plVar);
                eh5VarA.c(gd5Var2);
                gd5Var = gd5Var2;
            } catch (be5 e) {
                throw e;
            } catch (ei5 e2) {
                ki4.u(e2.getMessage());
                return null;
            } catch (IOException e3) {
                if (e3.getCause() instanceof be5) {
                    throw ((be5) e3.getCause());
                }
                throw new be5(e3.getMessage(), e3);
            } catch (IndexOutOfBoundsException unused) {
                ki4.u("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return null;
            }
        }
        if (gd5Var == null || gd5.i(gd5Var, true)) {
            return (qj5) gd5Var;
        }
        ki4.u(new ei5().getMessage());
        return null;
    }

    public static void u(qj5 qj5Var, rk5 rk5Var) {
        qj5Var.zzi = rk5Var.a;
        qj5Var.zzd |= 4;
    }

    public static /* synthetic */ void v(qj5 qj5Var, hk5 hk5Var) {
        qj5Var.zzh = hk5Var;
        qj5Var.zzd |= 2;
    }

    @Override // defpackage.gd5
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ah5(zzb, "\u0004\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0004<\u0000\u0005᠌\u0002\u0006<\u0000\u0007<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", bb5.c, "zzh", sl5.class, "zzi", bb5.e, jn5.class, lm5.class});
        }
        if (i2 == 3) {
            return new qj5();
        }
        if (i2 == 4) {
            return new mj5(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }

    public final lm5 t() {
        return this.zze == 7 ? (lm5) this.zzf : lm5.o();
    }
}
