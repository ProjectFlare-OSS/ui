package ads_mobile_sdk;

import defpackage.xg3;
import defpackage.y44;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bd implements xg3 {
    public static final bd a = new bd();
    public static final tc b = tc.o();

    @Override // defpackage.xg3
    public final Object getDefaultValue() {
        return b;
    }

    @Override // defpackage.xg3
    public final Object readFrom(InputStream inputStream, defpackage.ee0 ee0Var) {
        try {
            tc tcVarA = tc.a(inputStream);
            tcVarA.getClass();
            return tcVarA;
        } catch (Exception unused) {
            tc tcVar = b;
            tcVar.getClass();
            return tcVar;
        }
    }

    @Override // defpackage.xg3
    public final Object writeTo(Object obj, OutputStream outputStream, defpackage.ee0 ee0Var) throws IOException {
        ((tc) obj).a(outputStream);
        return y44.a;
    }
}
