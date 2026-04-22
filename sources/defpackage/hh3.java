package defpackage;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hh3 implements xg3 {
    public final qh3 a;

    public hh3(qh3 qh3Var) {
        qh3Var.getClass();
        this.a = qh3Var;
    }

    @Override // defpackage.xg3
    public final Object getDefaultValue() {
        return new gh3(this.a.a(null), null, null);
    }

    @Override // defpackage.xg3
    public final Object readFrom(InputStream inputStream, ee0 ee0Var) throws pf0 {
        try {
            np1 np1Var = np1.d;
            String str = new String(w22.u(inputStream), e20.a);
            np1Var.getClass();
            return (gh3) np1Var.a(gh3.Companion.serializer(), str);
        } catch (Exception e) {
            throw new pf0("Cannot parse session data", e);
        }
    }

    @Override // defpackage.xg3
    public final Object writeTo(Object obj, OutputStream outputStream, ee0 ee0Var) throws IOException {
        byte[] bytes = np1.d.b(gh3.Companion.serializer(), (gh3) obj).getBytes(e20.a);
        bytes.getClass();
        ((FileOutputStream) ((dx) outputStream).b).write(bytes);
        return y44.a;
    }
}
