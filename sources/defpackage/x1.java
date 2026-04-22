package defpackage;

import java.io.IOException;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class x1 implements a92 {
    protected int memoizedHashCode;

    public abstract int b(ld3 ld3Var);

    public final String c(String str) {
        return "Serializing " + getClass().getName() + " to a " + str + " threw an IOException (should never happen).";
    }

    public abstract da1 d();

    public final byte[] e() {
        try {
            int iB = ((ja1) this).b(null);
            byte[] bArr = new byte[iB];
            Logger logger = d50.b;
            z40 z40Var = new z40(bArr, iB);
            g(z40Var);
            if (z40Var.y() == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e) {
            ki4.m(c("byte array"), e);
            return null;
        }
    }

    public final hy f() {
        try {
            int iB = ((ja1) this).b(null);
            hy hyVar = ky.b;
            byte[] bArr = new byte[iB];
            Logger logger = d50.b;
            z40 z40Var = new z40(bArr, iB);
            g(z40Var);
            if (z40Var.y() == 0) {
                return new hy(bArr);
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e) {
            ki4.m(c("ByteString"), e);
            return null;
        }
    }

    public abstract void g(d50 d50Var);
}
