package defpackage;

import android.util.Log;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.nio.channels.ReadableByteChannel;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class po1 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ xo1 b;

    public /* synthetic */ po1(xo1 xo1Var, int i) {
        this.a = i;
        this.b = xo1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        int i2 = 1;
        xo1 xo1Var = this.b;
        switch (i) {
            case 0:
                ReadableByteChannel readableByteChannel = xo1Var.n;
                if (readableByteChannel != null) {
                    try {
                        readableByteChannel.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    xo1Var.n = null;
                }
                break;
            case 1:
                xo1Var.x++;
                break;
            case 2:
                vo1 vo1Var = xo1Var.r;
                if (vo1Var != null) {
                    try {
                        if (vo1Var.k != null && vo1Var.j.compareAndSet(false, true)) {
                            vo1Var.k.close();
                        }
                    } catch (IOException e2) {
                        Log.e("xo1", "Exception when closing OutputChannel", e2);
                    }
                }
                HttpURLConnection httpURLConnection = xo1Var.q;
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                    xo1Var.q = null;
                }
                break;
            default:
                xo1Var.e.add(xo1Var.m);
                xo1Var.d(new no1(xo1Var, new oo1(xo1Var, i2), 2), "fireOpenConnection");
                break;
        }
    }
}
