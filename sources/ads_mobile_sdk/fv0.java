package ads_mobile_sdk;

import defpackage.dz;
import defpackage.nm4;
import defpackage.o63;
import defpackage.rk4;
import defpackage.yc4;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URI;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fv0 implements rk4 {
    public final ExecutorService a;
    public final String b;
    public final long c;

    public fv0(ExecutorService executorService, String str, long j) {
        this.a = executorService;
        this.b = str;
        this.c = j;
    }

    public final void a(String str, dz dzVar, boolean z, String str2, byte[] bArr) {
        HttpURLConnection httpURLConnection = null;
        try {
            try {
                HttpURLConnection httpURLConnection2 = (HttpURLConnection) URI.create(str).toURL().openConnection();
                try {
                    Objects.requireNonNull(httpURLConnection2);
                    yc4 yc4Var = new yc4(13, httpURLConnection2);
                    ExecutorService executorService = this.a;
                    o63 o63Var = dzVar.c;
                    if (o63Var != null) {
                        o63Var.a(yc4Var, executorService);
                    }
                    httpURLConnection2.setRequestProperty("User-Agent", this.b);
                    httpURLConnection2.setConnectTimeout((int) this.c);
                    httpURLConnection2.setReadTimeout((int) this.c);
                    if (z) {
                        httpURLConnection2.setDoOutput(true);
                        httpURLConnection2.setRequestMethod("POST");
                        if (str2 != null) {
                            httpURLConnection2.setRequestProperty("Content-Type", str2);
                        }
                        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection2.getOutputStream());
                        try {
                            bufferedOutputStream.write(bArr);
                            bufferedOutputStream.close();
                        } catch (Throwable th) {
                            try {
                                bufferedOutputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    }
                    int responseCode = httpURLConnection2.getResponseCode();
                    dzVar.a(new ev0(responseCode, a(httpURLConnection2, responseCode)));
                    httpURLConnection2.disconnect();
                } catch (SocketTimeoutException e) {
                    e = e;
                    httpURLConnection = httpURLConnection2;
                    dzVar.b(new TimeoutException("Timeout: " + e.getMessage()));
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                } catch (Throwable th3) {
                    th = th3;
                    httpURLConnection = httpURLConnection2;
                    dzVar.b(th);
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                }
            } catch (Throwable th4) {
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                throw th4;
            }
        } catch (SocketTimeoutException e2) {
            e = e2;
        } catch (Throwable th5) {
            th = th5;
        }
    }

    public final defpackage.my1 a(String str, boolean z, byte[] bArr, String str2) {
        dz dzVar = new dz();
        dzVar.c = new o63();
        defpackage.fz fzVar = new defpackage.fz(dzVar);
        dzVar.b = fzVar;
        dzVar.a = nm4.class;
        try {
            Object objA = a(str, z, str2, bArr, dzVar);
            if (objA == null) {
                return fzVar;
            }
            dzVar.a = objA;
            return fzVar;
        } catch (Exception e) {
            fzVar.b.l(e);
            return fzVar;
        }
    }

    public final /* synthetic */ Object a(final String str, final boolean z, final String str2, final byte[] bArr, final dz dzVar) {
        this.a.execute(new Runnable() { // from class: om4
            @Override // java.lang.Runnable
            public final void run() {
                this.a.a(str, dzVar, z, str2, bArr);
            }
        });
        return "";
    }

    public static byte[] a(HttpURLConnection httpURLConnection, int i) throws IOException {
        InputStream inputStream = i < 400 ? httpURLConnection.getInputStream() : httpURLConnection.getErrorStream();
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                if (inputStream == null) {
                    byte[] bArr = new byte[0];
                    byteArrayOutputStream.close();
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    return bArr;
                }
                byte[] bArr2 = new byte[4096];
                while (true) {
                    int i2 = inputStream.read(bArr2);
                    if (i2 != -1) {
                        byteArrayOutputStream.write(bArr2, 0, i2);
                    } else {
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        byteArrayOutputStream.close();
                        inputStream.close();
                        return byteArray;
                    }
                }
            } finally {
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }
}
