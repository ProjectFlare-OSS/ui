package ads_mobile_sdk;

import defpackage.sp3;
import defpackage.xg3;
import defpackage.y44;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qp2 implements xg3 {
    public static final qp2 a = new qp2();
    public static final hp2 b = hp2.o();

    @Override // defpackage.xg3
    public final Object getDefaultValue() {
        return b;
    }

    @Override // defpackage.xg3
    public final Object readFrom(InputStream inputStream, defpackage.ee0 ee0Var) {
        try {
            hp2 hp2VarA = hp2.a(inputStream);
            hp2VarA.getClass();
            return hp2VarA;
        } catch (Exception e) {
            sp3 sp3Var = fp0.a;
            fp0.c("Stored shared settings data has been corrupted: " + e, null);
            hp2 hp2Var = b;
            hp2Var.getClass();
            return hp2Var;
        }
    }

    @Override // defpackage.xg3
    public final Object writeTo(Object obj, OutputStream outputStream, defpackage.ee0 ee0Var) throws IOException {
        ((hp2) obj).a(outputStream);
        return y44.a;
    }
}
