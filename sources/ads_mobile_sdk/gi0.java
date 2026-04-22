package ads_mobile_sdk;

import defpackage.jm4;
import defpackage.wx4;
import defpackage.zk4;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class gi0 extends ix2 {
    public final ExecutorService b;
    public final jm4 c;
    public final defpackage.m91 d;

    public gi0(File file, ExecutorService executorService, jm4 jm4Var, defpackage.m91 m91Var) {
        super(file);
        this.b = executorService;
        this.c = jm4Var;
        this.d = m91Var;
    }

    @Override // ads_mobile_sdk.ix2
    public final defpackage.my1 a() {
        return wx4.K(new defpackage.oa0(10, this), this.b);
    }

    public final /* synthetic */ Void b(Object obj) {
        synchronized (this) {
            defpackage.cf1.n(this.a);
            File file = new File(this.a.getParent(), this.a.getName() + ".temp");
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    this.c.a(obj, fileOutputStream);
                    fileOutputStream.close();
                    if (!file.renameTo(this.a)) {
                        throw new IOException("Failed to rename file.");
                    }
                } catch (Throwable th) {
                    try {
                        fileOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException e) {
                file.delete();
                throw e;
            }
        }
        return null;
    }

    @Override // ads_mobile_sdk.ix2
    public final defpackage.my1 a(Object obj) {
        return wx4.K(new defpackage.pa0(4, this, obj), this.b);
    }

    public final Object b() {
        Object objA;
        synchronized (this) {
            try {
                try {
                    try {
                        FileInputStream fileInputStream = new FileInputStream(this.a);
                        try {
                            objA = this.c.a(fileInputStream);
                            fileInputStream.close();
                        } catch (Throwable th) {
                            try {
                                fileInputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } catch (IOException e) {
                        return this.d.apply(new zk4(e));
                    }
                } catch (FileNotFoundException unused) {
                    return this.c.a();
                }
            } catch (zk4 e2) {
                return this.d.apply(e2);
            }
        }
        return objA;
    }
}
