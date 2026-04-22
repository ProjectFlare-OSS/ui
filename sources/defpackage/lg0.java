package defpackage;

import android.util.Log;
import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.chromium.net.CronetEngine;
import org.chromium.net.UploadDataProvider;
import org.chromium.net.UrlRequest;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class lg0 implements hm1, AutoCloseable {
    public final i63 a;
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final ScheduledThreadPoolExecutor c;

    public lg0(i63 i63Var) {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1);
        this.c = scheduledThreadPoolExecutor;
        this.a = i63Var;
        scheduledThreadPoolExecutor.scheduleAtFixedRate(new d5(15, this), 500L, 500L, TimeUnit.MILLISECONDS);
    }

    public final a73 b(a73 a73Var, q13 q13Var) {
        c73 c73Var = a73Var.g;
        c73Var.getClass();
        if (c73Var instanceof kg0) {
            return a73Var;
        }
        y63 y63VarD = a73Var.d();
        y63VarD.g = new kg0(this, c73Var, q13Var);
        return y63VarD.a();
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.c.shutdown();
    }

    @Override // defpackage.hm1
    public final a73 intercept(gm1 gm1Var) throws IOException {
        UploadDataProvider x53Var;
        v13 v13Var = (v13) gm1Var;
        if (v13Var.a.m) {
            zz0.j("Canceled");
            return null;
        }
        s53 s53Var = v13Var.e;
        i63 i63Var = this.a;
        int i = v13Var.g;
        int i2 = v13Var.h;
        i63Var.getClass();
        mh2 mh2Var = new mh2(i);
        CronetEngine cronetEngine = i63Var.a;
        ih1 ih1Var = s53Var.a;
        ge1 ge1Var = s53Var.c;
        UrlRequest.Builder builderAllowDirectExecutor = cronetEngine.newUrlRequestBuilder(ih1Var.i, mh2Var, ep0.a).allowDirectExecutor();
        builderAllowDirectExecutor.setHttpMethod(s53Var.b);
        for (int i3 = 0; i3 < ge1Var.size(); i3++) {
            builderAllowDirectExecutor.addHeader(ge1Var.b(i3), ge1Var.d(i3));
        }
        v53 v53Var = s53Var.d;
        if (v53Var != null) {
            e72 e72VarB = v53Var.b();
            if (e72VarB != null) {
                builderAllowDirectExecutor.addHeader("Content-Type", e72VarB.a);
            }
            if (ge1Var.a("Content-Length") == null && v53Var.a() != -1) {
                builderAllowDirectExecutor.addHeader("Content-Length", String.valueOf(v53Var.a()));
            }
            if (v53Var.a() != 0) {
                String strA = ge1Var.a("Content-Type");
                if (e72VarB == null && (strA == null || strA.trim().isEmpty())) {
                    Log.w("CronetTransportForOkHttp", "Cronet OkHttp transport was passed a request body with a missing or empty Content-Type header. This is not supported by Cronet. Content-Type has been overridden to \"application/octet-stream\"", new Exception());
                    builderAllowDirectExecutor.addHeader("Content-Type", "application/octet-stream");
                }
                l92 l92Var = i63Var.d;
                long jA = v53Var.a();
                if (jA == -1 || jA > 1048576) {
                    x53Var = new x53(v53Var, new l64(), (ExecutorService) ((s42) l92Var.c).b, i2);
                } else {
                    u11 u11Var = (u11) l92Var.b;
                    long jA2 = v53Var.a();
                    if (jA2 < 0 || jA2 > 1048576) {
                        StringBuilder sb = new StringBuilder(String.valueOf(jA2).length() + 50);
                        sb.append("Expected definite length less than 1048576but got ");
                        sb.append(jA2);
                        throw new IOException(sb.toString());
                    }
                    x53Var = new w53(u11Var, jA2, v53Var);
                }
                builderAllowDirectExecutor.setUploadDataProvider(x53Var, i63Var.b);
            }
        }
        UrlRequest urlRequestBuild = builderAllowDirectExecutor.build();
        io2 io2Var = new io2(urlRequestBuild, new jo2(i63Var, s53Var, mh2Var));
        this.b.put(v13Var.a, urlRequestBuild);
        try {
            urlRequestBuild.start();
            return b(io2Var.r(), ((v13) gm1Var).a);
        } catch (IOException | RuntimeException e) {
            this.b.remove(v13Var.a);
            throw e;
        }
    }
}
