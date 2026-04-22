package defpackage;

import android.os.Build;
import android.os.Process;
import android.os.Trace;
import java.time.Duration;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import org.chromium.net.UrlRequest;
import org.chromium.net.impl.ImplVersion;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class uo1 {
    public final r84 a;
    public final Executor b;
    public final Executor c;
    public final /* synthetic */ xo1 d;

    public uo1(xo1 xo1Var, UrlRequest.Callback callback, Executor executor) {
        this.d = xo1Var;
        this.a = new r84(callback);
        if (xo1Var.h) {
            this.b = executor;
            this.c = null;
        } else {
            this.b = new zo1(executor, 0);
            this.c = executor;
        }
    }

    public final pg0 a() {
        Map asMap;
        String str;
        int i;
        long length;
        long length2;
        int i2;
        xo1 xo1Var = this.d;
        x64 x64Var = xo1Var.o;
        if (x64Var != null) {
            asMap = x64Var.g.getAsMap();
            x64 x64Var2 = xo1Var.o;
            str = x64Var2.d;
            i = x64Var2.b;
        } else {
            asMap = Collections.EMPTY_MAP;
            str = "";
            i = 0;
        }
        String str2 = str;
        TreeMap treeMap = xo1Var.d;
        long j = 0;
        if (treeMap == null) {
            length = 0;
        } else {
            length = 0;
            for (Map.Entry entry : treeMap.entrySet()) {
                String str3 = (String) entry.getKey();
                if (str3 != null) {
                    length += (long) str3.length();
                }
                String str4 = (String) entry.getValue();
                if (str4 != null) {
                    length += (long) str4.length();
                }
            }
        }
        if (asMap == null) {
            length2 = 0;
        } else {
            length2 = 0;
            for (Map.Entry entry2 : asMap.entrySet()) {
                String str5 = (String) entry2.getKey();
                if (str5 != null) {
                    length2 += (long) str5.length();
                }
                if (entry2.getValue() != null) {
                    for (String str6 : (List) entry2.getValue()) {
                        if (str6 != null) {
                            length2 += (long) str6.length();
                        }
                    }
                }
            }
        }
        if (asMap.containsKey("Content-Length")) {
            try {
                j = Long.parseLong((String) ((List) asMap.get("Content-Length")).get(0));
            } catch (NumberFormatException unused) {
            }
        } else {
            j = -1;
        }
        long j2 = j;
        Duration durationOfSeconds = Duration.ofSeconds(0L);
        Duration durationOfSeconds2 = Duration.ofSeconds(0L);
        int i3 = xo1Var.f.get();
        if (i3 == 6) {
            i2 = 2;
        } else if (i3 == 7) {
            i2 = 1;
        } else {
            if (i3 != 8) {
                xw.p(pk4.l(i3, "Internal Cronet error: attempted to report metrics but current state (", ") is not a done state!"));
                return null;
            }
            i2 = 3;
        }
        int i4 = i2;
        int i5 = xo1Var.x;
        int i6 = xo1Var.w;
        vo1 vo1Var = xo1Var.r;
        return new pg0(length, -1L, length2, j2, i, durationOfSeconds, durationOfSeconds2, str2, i4, i5, i6, vo1Var != null ? vo1Var.h : 0, xo1Var.y, Process.myUid(), ImplVersion.getCronetVersion());
    }

    public final void b(yo1 yo1Var, String str) {
        xo1 xo1Var = this.d;
        try {
            c(new no1(xo1Var, yo1Var, 1), str);
        } catch (RejectedExecutionException e) {
            xo1Var.c(new ue("Exception posting task to executor", e));
        }
    }

    public final void c(Runnable runnable, String str) {
        ud3.b("Cronet JavaUrlRequest.AsyncUrlRequestCallback#executeOnUserExecutor ".concat(str));
        try {
            this.b.execute(new ro1(str, runnable, 1));
            Trace.endSection();
        } catch (Throwable th) {
            try {
                Trace.endSection();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final void d() {
        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        this.d.d(new d5(24, this), "maybeReportMetrics");
    }
}
