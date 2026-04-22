package ads_mobile_sdk;

import defpackage.sp3;
import defpackage.xg3;
import defpackage.y44;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fn1 implements xg3 {
    public static final fn1 a = new fn1();
    public static final sm1 b = sm1.q();

    @Override // defpackage.xg3
    public final Object getDefaultValue() {
        return b;
    }

    @Override // defpackage.xg3
    public final Object readFrom(InputStream inputStream, defpackage.ee0 ee0Var) {
        try {
            sm1 sm1VarA = sm1.a(inputStream);
            sm1VarA.getClass();
            return sm1VarA;
        } catch (Exception e) {
            sp3 sp3Var = fp0.a;
            fp0.c("Stored data has been corrupted: " + e, null);
            sm1 sm1Var = b;
            sm1Var.getClass();
            return sm1Var;
        }
    }

    @Override // defpackage.xg3
    public final Object writeTo(Object obj, OutputStream outputStream, defpackage.ee0 ee0Var) throws IOException {
        ((sm1) obj).a(outputStream);
        return y44.a;
    }
}
