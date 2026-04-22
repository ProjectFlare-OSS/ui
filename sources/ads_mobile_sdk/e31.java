package ads_mobile_sdk;

import defpackage.xg3;
import defpackage.y44;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class e31 implements xg3 {
    public static final e31 a = new e31();
    public static final y21 b = y21.p();

    @Override // defpackage.xg3
    public final Object getDefaultValue() {
        return b;
    }

    @Override // defpackage.xg3
    public final Object readFrom(InputStream inputStream, defpackage.ee0 ee0Var) {
        try {
            y21 y21VarA = y21.a(inputStream);
            y21VarA.getClass();
            return y21VarA;
        } catch (Exception unused) {
            fp0.c("Stored data has been corrupted", null);
            y21 y21Var = b;
            y21Var.getClass();
            return y21Var;
        }
    }

    @Override // defpackage.xg3
    public final Object writeTo(Object obj, OutputStream outputStream, defpackage.ee0 ee0Var) throws IOException {
        ((y21) obj).a(outputStream);
        return y44.a;
    }
}
