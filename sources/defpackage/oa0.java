package defpackage;

import ads_mobile_sdk.do0;
import ads_mobile_sdk.f83;
import ads_mobile_sdk.fy2;
import ads_mobile_sdk.gi0;
import ads_mobile_sdk.je;
import ads_mobile_sdk.lx2;
import ads_mobile_sdk.vh0;
import ads_mobile_sdk.wh;
import android.text.TextUtils;
import android.util.Pair;
import com.google.firebase.crashlytics.internal.common.CrashlyticsCore;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.Callable;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class oa0 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ oa0(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws IOException {
        FileInputStream fileInputStreamOpenFileInput;
        int i = this.a;
        int i2 = 1;
        FileInputStream fileInputStream = null;
        ta0 ta0VarA = null;
        Object obj = this.b;
        switch (i) {
            case 0:
                fb0 fb0Var = (fb0) obj;
                synchronized (fb0Var) {
                    try {
                        fileInputStreamOpenFileInput = fb0Var.a.openFileInput(fb0Var.b);
                    } catch (FileNotFoundException | JSONException unused) {
                        fileInputStreamOpenFileInput = null;
                    } catch (Throwable th) {
                        th = th;
                    }
                    try {
                        int iAvailable = fileInputStreamOpenFileInput.available();
                        byte[] bArr = new byte[iAvailable];
                        fileInputStreamOpenFileInput.read(bArr, 0, iAvailable);
                        ta0VarA = ta0.a(new JSONObject(new String(bArr, "UTF-8")));
                        fileInputStreamOpenFileInput.close();
                    } catch (FileNotFoundException | JSONException unused2) {
                        if (fileInputStreamOpenFileInput != null) {
                            fileInputStreamOpenFileInput.close();
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        fileInputStream = fileInputStreamOpenFileInput;
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                        throw th;
                    }
                    break;
                }
                return ta0VarA;
            case 1:
                return ((CrashlyticsCore) obj).lambda$checkForPreviousCrash$10();
            case 2:
                return new fo1((JsReplyProxyBoundaryInterface) obj);
            case 3:
                return k12.d((ByteArrayInputStream) obj, null);
            case 4:
                return ((d53) obj).a();
            case 5:
                x53 x53Var = (x53) obj;
                l64 l64Var = x53Var.b;
                l64Var.getClass();
                l13 l13Var = new l13(l64Var);
                x53Var.a.c(l13Var);
                l13Var.flush();
                if (l64Var.b.getAndSet(true)) {
                    xw.p("Already closed");
                } else {
                    try {
                        ((ai3) ((Pair) l64Var.a.take()).second).m(k64.b);
                    } catch (InterruptedException unused3) {
                        Thread.currentThread().interrupt();
                        zz0.j("Interrupted while waiting for a read to finish!");
                    }
                }
                return null;
            case 6:
                rk3 rk3Var = (rk3) obj;
                ok3 ok3Var = rk3Var.d;
                pk3 pk3Var = rk3Var.c;
                try {
                    rk3Var.b.exitValue();
                    throw new IOException("Created process has terminated");
                } catch (IllegalThreadStateException unused4) {
                    ei4.h(ok3Var);
                    ei4.h(rk3Var.e);
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(ok3Var));
                    try {
                        Charset charset = StandardCharsets.UTF_8;
                        pk3Var.write("echo SHELL_TEST\n".getBytes(charset));
                        pk3Var.flush();
                        String line = bufferedReader.readLine();
                        if (TextUtils.isEmpty(line) || !line.contains("SHELL_TEST")) {
                            throw new IOException("Created process is not a shell");
                        }
                        pk3Var.write("id\n".getBytes(charset));
                        pk3Var.flush();
                        String line2 = bufferedReader.readLine();
                        if (TextUtils.isEmpty(line2) || !line2.contains("uid=0")) {
                            i2 = 0;
                        } else {
                            synchronized (q74.class) {
                                q74.b = 2;
                                String property = System.getProperty("user.dir");
                                StringBuilder sb = new StringBuilder("'");
                                int length = property.length();
                                for (int i3 = 0; i3 < length; i3++) {
                                    char cCharAt = property.charAt(i3);
                                    if (cCharAt == '\'') {
                                        sb.append("'\\''");
                                    } else {
                                        sb.append(cCharAt);
                                    }
                                }
                                sb.append('\'');
                                pk3Var.write(("cd " + sb.toString() + "\n").getBytes(StandardCharsets.UTF_8));
                                pk3Var.flush();
                            }
                        }
                        bufferedReader.close();
                        return Integer.valueOf(i2);
                    } catch (Throwable th3) {
                        try {
                            bufferedReader.close();
                            break;
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                        }
                        throw th3;
                    }
                }
            case 7:
                return ((do0) obj).c();
            case 8:
                return ((f83) obj).b();
            case 9:
                return ((fy2) obj).e();
            case 10:
                return ((gi0) obj).b();
            case 11:
                return ((je) obj).b();
            case 12:
                return Boolean.valueOf(((lx2) obj).d());
            case 13:
                return (wh) ((xk4) obj).get();
            default:
                return ((vh0) obj).c();
        }
    }
}
