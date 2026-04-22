package defpackage;

import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ez2 implements cz2 {
    public final ew2 a;

    public ez2(ew2 ew2Var) {
        this.a = ew2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Iterable] */
    @Override // defpackage.cz2
    public final void a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        List list;
        HashMap map = this.a.a;
        ?? cw2Var = (List) map.get(ew2.b);
        if (bArr.length >= 5) {
            list = (List) map.get(new my(bArr, 5 > bArr.length ? bArr.length : 5));
        } else {
            list = null;
        }
        if (cw2Var == 0 && list == null) {
            cw2Var = new ArrayList();
        } else if (cw2Var == 0) {
            cw2Var = list;
        } else if (list != null) {
            cw2Var = new cw2(list, (List) cw2Var);
        }
        Iterator it = cw2Var.iterator();
        while (it.hasNext()) {
            try {
                ((dz2) it.next()).a.a(bArr, bArr2);
                int length = bArr2.length;
                return;
            } catch (GeneralSecurityException unused) {
            }
        }
        ki4.s("invalid signature");
    }
}
