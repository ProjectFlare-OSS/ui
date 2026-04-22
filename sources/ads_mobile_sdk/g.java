package ads_mobile_sdk;

import defpackage.ki4;
import defpackage.mk4;
import defpackage.s82;
import defpackage.xt4;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g implements mk4 {
    public transient int a = 0;

    public abstract int a(xt4 xt4Var);

    public final byte[] a() {
        try {
            int iA = ((ro0) this).a((xt4) null);
            byte[] bArr = new byte[iA];
            boolean z = is.b;
            fs fsVar = new fs(bArr, iA);
            ((ro0) this).a(fsVar);
            fsVar.a();
            return bArr;
        } catch (IOException e) {
            ki4.m(a("byte array"), e);
            return null;
        }
    }

    public final String a(String str) {
        return s82.r("Serializing ", getClass().getName(), " to a ", str, " threw an IOException (should never happen).");
    }

    public final void a(OutputStream outputStream) throws IOException {
        ro0 ro0Var = (ro0) this;
        int iA = ro0Var.a((xt4) null);
        boolean z = is.b;
        if (iA > 4096) {
            iA = 4096;
        }
        hs hsVar = new hs(outputStream, iA);
        ro0Var.a(hsVar);
        int i = hsVar.e;
        if (i > 0) {
            outputStream.write(hsVar.c, 0, i);
            hsVar.e = 0;
        }
    }
}
