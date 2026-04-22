package ads_mobile_sdk;

import defpackage.il4;
import defpackage.kj4;
import defpackage.wx4;
import java.io.File;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class dy2 implements kj4 {
    public final q82 a;
    public final ExecutorService b;
    public final n33 c;

    public dy2(q82 q82Var, ExecutorService executorService, n33 n33Var) {
        this.a = q82Var;
        this.b = executorService;
        this.c = n33Var;
    }

    @Override // defpackage.go4
    public final defpackage.my1 a() {
        return this.c.a(zg0.EVENT_ID_DG_STORAGE_GET_METADATA, (defpackage.my1) wx4.K(new il4(this, 0), this.b));
    }

    @Override // defpackage.kj4
    public final defpackage.my1 b() {
        return this.c.a(zg0.EVENT_ID_DG_STORAGE_GET_PROGRAM, (defpackage.my1) wx4.K(new il4(this, 1), this.b));
    }

    @Override // defpackage.go4
    public final defpackage.my1 c() {
        return wx4.G(Boolean.TRUE);
    }

    public final b92 d() {
        b92 b92VarA = this.a.a(1);
        return b92VarA == null ? b92.q() : b92VarA;
    }

    public final p82 e() {
        q82 q82Var = this.a;
        b92 b92VarA = q82Var.a(1);
        if (b92VarA == null) {
            q82Var.e.b(zg0.EVENT_ID_DG_STORAGE_PROGRAM_CACHE_GET_PROGRAM_BYTECODE_NOT_FOUND);
            return null;
        }
        String strR = b92VarA.r().r();
        File fileH = wx4.h(strR, q82Var.a(), "pcam.jar");
        fileH.getClass();
        if (!fileH.exists()) {
            fileH = wx4.h(strR, q82Var.a(), "pcam");
            fileH.getClass();
        }
        File fileH2 = wx4.h(strR, q82Var.a(), "pcopt");
        fileH2.getClass();
        File fileH3 = wx4.h(strR, q82Var.a(), "pcbc");
        fileH3.getClass();
        return new p82(b92VarA.r(), fileH, fileH3, fileH2);
    }

    @Override // defpackage.go4
    public final defpackage.my1 a(b92 b92Var, byte[] bArr) {
        return this.c.a(zg0.EVENT_ID_DG_STORAGE_UPDATE_PROGRAM_BYTECODE, (defpackage.my1) wx4.K(new defpackage.mn0(this, b92Var, bArr, 1), this.b));
    }

    public final /* synthetic */ Void b(b92 b92Var, byte[] bArr) {
        this.a.a(b92Var, null, bArr);
        return null;
    }

    public final /* synthetic */ Void b(b92 b92Var, byte[] bArr, byte[] bArr2) {
        this.a.a(b92Var, bArr, bArr2);
        return null;
    }

    @Override // defpackage.go4
    public final defpackage.my1 a(final b92 b92Var, final byte[] bArr, final byte[] bArr2) {
        return this.c.a(zg0.EVENT_ID_DG_STORAGE_UPDATE_VM_AND_PROGRAM_BYTECODE, (defpackage.my1) wx4.K(new Callable() { // from class: hl4
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.b(b92Var, bArr, bArr2);
            }
        }, this.b));
    }
}
