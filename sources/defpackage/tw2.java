package defpackage;

import java.security.GeneralSecurityException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class tw2 extends ThreadLocal {
    public final /* synthetic */ ig a;

    public tw2(ig igVar) {
        this.a = igVar;
    }

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        ig igVar = this.a;
        try {
            vw0 vw0Var = vw0.c;
            Mac mac = (Mac) vw0Var.a.i((String) igVar.c);
            mac.init((SecretKeySpec) igVar.d);
            return mac;
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException(e);
        }
    }
}
