package ads_mobile_sdk;

import defpackage.ep0;
import defpackage.j41;
import defpackage.kj4;
import defpackage.tq4;
import defpackage.wx4;
import defpackage.xj4;
import defpackage.xk4;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class lx2 implements kj4 {
    public final ix2 a;
    public final ix2 b;
    public final ix2 c;
    public final ix2 d;
    public final xk4 e;
    public final xk4 f;
    public final File g;
    public final ExecutorService h;
    public final n33 i;

    public lx2(ix2 ix2Var, ix2 ix2Var2, xk4 xk4Var, ix2 ix2Var3, ix2 ix2Var4, xk4 xk4Var2, File file, ExecutorService executorService, n33 n33Var) {
        this.a = ix2Var;
        this.c = ix2Var2;
        this.e = xk4Var;
        this.b = ix2Var3;
        this.d = ix2Var4;
        this.f = xk4Var2;
        this.g = file;
        this.h = executorService;
        this.i = n33Var;
    }

    @Override // defpackage.go4
    public final defpackage.my1 a(b92 b92Var, byte[] bArr, byte[] bArr2) {
        return wx4.R(j41.s(wx4.n(this.i.a(zg0.EVENT_ID_DG_STORAGE_UPDATE_VM, ((ix2) this.f.get()).a(bArr)), this.i.a(zg0.EVENT_ID_DG_STORAGE_UPDATE_PROGRAM_BYTECODE, this.d.a(bArr2)))), new tq4(this, b92Var, 1), ep0.a);
    }

    @Override // defpackage.kj4
    public final defpackage.my1 b() {
        return this.i.a(zg0.EVENT_ID_DG_STORAGE_GET_PROGRAM, (defpackage.my1) wx4.Q(j41.s(this.a.a()), new xj4(3, this), ep0.a));
    }

    @Override // defpackage.go4
    public final defpackage.my1 c() {
        return wx4.K(new defpackage.oa0(12, this), this.h);
    }

    public final boolean d() {
        try {
            File file = this.b.a;
            if (!file.exists()) {
                this.b.a.delete();
                ((ix2) this.f.get()).a.delete();
                this.d.a.delete();
                return false;
            }
            File file2 = ((ix2) this.f.get()).a;
            File file3 = ((ix2) this.e.get()).a;
            try {
                if (file2.exists()) {
                    File parentFile = file3.getParentFile();
                    if (parentFile != null) {
                        wx4.k(parentFile);
                    }
                    defpackage.cf1.n(file3);
                    defpackage.cf1.D(file2, file3);
                }
                File file4 = this.d.a;
                File file5 = this.c.a;
                try {
                    if (file4.exists()) {
                        defpackage.cf1.n(file5);
                        defpackage.cf1.D(file4, file5);
                    }
                    File file6 = this.a.a;
                    try {
                        if (file.exists()) {
                            defpackage.cf1.n(file6);
                            defpackage.cf1.D(file, file6);
                        }
                        this.b.a.delete();
                        ((ix2) this.f.get()).a.delete();
                        this.d.a.delete();
                        return true;
                    } catch (IOException | SecurityException e) {
                        n33 n33Var = this.i;
                        zg0 zg0Var = zg0.EVENT_ID_UNSPECIFIED;
                        ((fe1) n33Var.a).a(15312, -1L, e, null);
                        this.b.a.delete();
                        ((ix2) this.f.get()).a.delete();
                        this.d.a.delete();
                        return false;
                    }
                } catch (IOException | SecurityException e2) {
                    n33 n33Var2 = this.i;
                    zg0 zg0Var2 = zg0.EVENT_ID_UNSPECIFIED;
                    ((fe1) n33Var2.a).a(15311, -1L, e2, null);
                    this.b.a.delete();
                    ((ix2) this.f.get()).a.delete();
                    this.d.a.delete();
                    return false;
                }
            } catch (IOException e3) {
                e = e3;
                Throwable th = e;
                n33 n33Var3 = this.i;
                zg0 zg0Var3 = zg0.EVENT_ID_UNSPECIFIED;
                ((fe1) n33Var3.a).a(15310, -1L, th, null);
                this.b.a.delete();
                ((ix2) this.f.get()).a.delete();
                this.d.a.delete();
                return false;
            } catch (SecurityException e4) {
                e = e4;
                Throwable th2 = e;
                n33 n33Var32 = this.i;
                zg0 zg0Var32 = zg0.EVENT_ID_UNSPECIFIED;
                ((fe1) n33Var32.a).a(15310, -1L, th2, null);
                this.b.a.delete();
                ((ix2) this.f.get()).a.delete();
                this.d.a.delete();
                return false;
            }
        } catch (Throwable th3) {
            this.b.a.delete();
            ((ix2) this.f.get()).a.delete();
            this.d.a.delete();
            throw th3;
        }
    }

    public final p82 a(b92 b92Var) {
        if (b92Var == null || b92Var.equals(b92.q())) {
            return null;
        }
        return new p82(b92Var.r(), ((ix2) this.e.get()).a, this.c.a, this.g);
    }

    public final defpackage.my1 a(b92 b92Var, Void r3) {
        return this.i.a(zg0.EVENT_ID_DG_STORAGE_UPDATE_METADATA, this.b.a(b92Var));
    }

    public final defpackage.my1 a(b92 b92Var, List list) {
        return this.i.a(zg0.EVENT_ID_DG_STORAGE_UPDATE_METADATA, this.b.a(b92Var));
    }

    @Override // defpackage.go4
    public final defpackage.my1 a(b92 b92Var, byte[] bArr) {
        return wx4.R(j41.s(this.i.a(zg0.EVENT_ID_DG_STORAGE_UPDATE_PROGRAM_BYTECODE, this.d.a(bArr))), new tq4(this, b92Var, 0), ep0.a);
    }

    @Override // defpackage.go4
    public final defpackage.my1 a() {
        return this.i.a(zg0.EVENT_ID_DG_STORAGE_GET_METADATA, this.a.a());
    }
}
