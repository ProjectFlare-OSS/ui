package defpackage;

import android.net.TrafficStats;
import android.os.Trace;
import android.util.Log;
import java.net.HttpURLConnection;
import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;
import java.util.ArrayList;
import java.util.Objects;
import java.util.TreeMap;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.chromium.net.CronetException;
import org.chromium.net.ExperimentalUrlRequest;
import org.chromium.net.InlineExecutionProhibitedException;
import org.chromium.net.UploadDataProvider;
import org.chromium.net.UrlRequest;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xo1 extends ExperimentalUrlRequest {
    public static final /* synthetic */ int z = 0;
    public final uo1 a;
    public final wo1 b;
    public final String c;
    public final TreeMap d;
    public final ArrayList e;
    public final AtomicInteger f;
    public final AtomicBoolean g;
    public final boolean h;
    public final String i;
    public final m64 j;
    public final Executor k;
    public volatile int l;
    public String m;
    public ReadableByteChannel n;
    public x64 o;
    public String p;
    public HttpURLConnection q;
    public vo1 r;
    public final ao1 s;
    public final int t;
    public final k85 u;
    public final long v;
    public int w;
    public int x;
    public boolean y;

    public xo1(ao1 ao1Var, UrlRequest.Callback callback, ThreadPoolExecutor threadPoolExecutor, Executor executor, String str, String str2, boolean z2, boolean z3, int i, boolean z4, int i2, long j, String str3, ArrayList arrayList, UploadDataProvider uploadDataProvider, Executor executor2) {
        m64 m64Var;
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        this.d = treeMap;
        this.e = new ArrayList();
        int i3 = 0;
        this.f = new AtomicInteger(0);
        this.g = new AtomicBoolean(false);
        this.l = -1;
        ud3.b("Cronet JavaUrlRequest#JavaUrlRequest");
        try {
            Objects.requireNonNull(str, "URL is required");
            Objects.requireNonNull(callback, "Listener is required");
            Objects.requireNonNull(threadPoolExecutor, "Executor is required");
            Objects.requireNonNull(executor, "userExecutor is required");
            this.h = z2;
            this.a = new uo1(this, callback, executor);
            this.b = new wo1(new qo1(threadPoolExecutor, z3 ? i : TrafficStats.getThreadStatsTag(), z4, i2));
            this.s = ao1Var;
            this.t = ao1Var.c;
            this.u = ao1Var.d;
            this.m = str;
            this.c = str2;
            this.v = j;
            b(str3);
            this.i = str3;
            f(arrayList);
            if (uploadDataProvider == null) {
                m64Var = null;
            } else {
                if (!treeMap.containsKey("Content-Type")) {
                    throw new IllegalArgumentException("Requests with upload data must have a Content-Type.");
                }
                m64Var = new m64(1, uploadDataProvider);
            }
            this.j = m64Var;
            this.k = (executor2 == null || z2) ? executor2 : new zo1(executor2, i3);
            Trace.endSection();
        } catch (Throwable th) {
            try {
                Trace.endSection();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    public static void a(xo1 xo1Var, String str, Exception exc) {
        Log.e("xo1", "Exception in " + str + " method", exc);
        xo1Var.y = true;
    }

    public static void b(String str) {
        Objects.requireNonNull(str, "Method is required.");
        if ("OPTIONS".equalsIgnoreCase(str) || "GET".equalsIgnoreCase(str) || "HEAD".equalsIgnoreCase(str) || "POST".equalsIgnoreCase(str) || "PUT".equalsIgnoreCase(str) || "DELETE".equalsIgnoreCase(str) || "TRACE".equalsIgnoreCase(str) || "PATCH".equalsIgnoreCase(str)) {
            return;
        }
        xw.l("Invalid http method ".concat(str));
    }

    public final void c(CronetException cronetException) {
        AtomicInteger atomicInteger;
        int i;
        int i2;
        do {
            atomicInteger = this.f;
            i = atomicInteger.get();
            if (i == 0) {
                xw.p("Can't enter error state before start");
                return;
            } else {
                if (i == 6) {
                    return;
                }
                i2 = 7;
                if (i == 7 || i == 8) {
                    return;
                }
            }
        } while (!atomicInteger.compareAndSet(i, 6));
        d(new po1(this, 2), "fireDisconnect");
        e();
        x64 x64Var = this.o;
        uo1 uo1Var = this.a;
        Executor executor = uo1Var.c;
        xo1 xo1Var = uo1Var.d;
        xo1Var.d(new po1(xo1Var, 0), "closeResponseChannel");
        ya0 ya0Var = new ya0(uo1Var, x64Var, cronetException, i2);
        try {
            uo1Var.c(ya0Var, "onFailed");
        } catch (InlineExecutionProhibitedException unused) {
            if (executor != null) {
                ud3.b("Cronet JavaUrlRequest.AsyncUrlRequestCallback#executeOnFallbackExecutor onFailed");
                try {
                    executor.execute(new d5(23, ya0Var));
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
        }
    }

    @Override // org.chromium.net.UrlRequest
    public final void cancel() {
        int andSet = this.f.getAndSet(8);
        int i = 2;
        if (andSet == 1 || andSet == 2 || andSet == 3 || andSet == 4 || andSet == 5) {
            d(new po1(this, i), "fireDisconnect");
            e();
            x64 x64Var = this.o;
            uo1 uo1Var = this.a;
            xo1 xo1Var = uo1Var.d;
            int i2 = 0;
            xo1Var.d(new po1(xo1Var, i2), "closeResponseChannel");
            uo1Var.c(new to1(uo1Var, x64Var, i2), "onCanceled");
        }
    }

    public final void d(Runnable runnable, String str) {
        ud3.b("Cronet JavaUrlRequest#executeOnExecutor ".concat(str));
        try {
            this.b.execute(new ro1(str, runnable, 0));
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

    public final void e() {
        m64 m64Var = this.j;
        if (m64Var == null || !this.g.compareAndSet(false, true)) {
            return;
        }
        try {
            this.k.execute(new no1(this, new g7(13, m64Var), 0));
        } catch (RejectedExecutionException e) {
            Log.e("xo1", "Exception when closing uploadDataProvider", e);
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Failed to find switch 'out' block (already processed)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.calcSwitchOut(SwitchRegionMaker.java:217)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:68)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:112)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:282)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:65)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:125)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public final void f(java.util.ArrayList r9) {
        /*
            r8 = this;
            int r0 = r9.size()
            r1 = 0
            r2 = r1
        L6:
            if (r2 >= r0) goto L78
            java.lang.Object r3 = r9.get(r2)
            int r2 = r2 + 1
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r4 = r3.getKey()
            java.lang.String r4 = (java.lang.String) r4
            r5 = r1
        L17:
            int r6 = r4.length()
            if (r5 >= r6) goto L49
            char r6 = r4.charAt(r5)
            r7 = 44
            if (r6 == r7) goto L69
            r7 = 47
            if (r6 == r7) goto L69
            r7 = 123(0x7b, float:1.72E-43)
            if (r6 == r7) goto L69
            r7 = 125(0x7d, float:1.75E-43)
            if (r6 == r7) goto L69
            switch(r6) {
                case 39: goto L69;
                case 40: goto L69;
                case 41: goto L69;
                default: goto L34;
            }
        L34:
            switch(r6) {
                case 58: goto L69;
                case 59: goto L69;
                case 60: goto L69;
                case 61: goto L69;
                case 62: goto L69;
                case 63: goto L69;
                case 64: goto L69;
                default: goto L37;
            }
        L37:
            switch(r6) {
                case 91: goto L69;
                case 92: goto L69;
                case 93: goto L69;
                default: goto L3a;
            }
        L3a:
            boolean r7 = java.lang.Character.isISOControl(r6)
            if (r7 != 0) goto L69
            boolean r6 = java.lang.Character.isWhitespace(r6)
            if (r6 != 0) goto L69
            int r5 = r5 + 1
            goto L17
        L49:
            java.lang.Object r4 = r3.getValue()
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String r5 = "\r\n"
            boolean r4 = r4.contains(r5)
            if (r4 != 0) goto L69
            java.lang.Object r4 = r3.getKey()
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r3 = r3.getValue()
            java.lang.String r3 = (java.lang.String) r3
            java.util.TreeMap r5 = r8.d
            r5.put(r4, r3)
            goto L6
        L69:
            java.lang.Object r8 = r3.getKey()
            java.lang.String r8 = (java.lang.String) r8
            java.lang.String r9 = "Invalid header with headername: "
            java.lang.String r8 = defpackage.s82.p(r9, r8)
            defpackage.xw.l(r8)
        L78:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xo1.f(java.util.ArrayList):void");
    }

    @Override // org.chromium.net.UrlRequest
    public final void followRedirect() {
        g(3, 1, new cd(15, this));
    }

    public final void g(int i, int i2, Runnable runnable) {
        AtomicInteger atomicInteger = this.f;
        if (!atomicInteger.compareAndSet(i, i2)) {
            int i3 = atomicInteger.get();
            if (i3 == 8 || i3 == 6) {
                return;
            }
            zz0.k("Invalid state transition - expected ", vk5.D(i), " but was ", vk5.D(i3));
            return;
        }
        ud3.b("Cronet JavaUrlRequest#transitionStates " + vk5.D(i) + " -> " + vk5.D(i2));
        try {
            runnable.run();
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

    @Override // org.chromium.net.UrlRequest
    public final void getStatus(UrlRequest.StatusListener statusListener) {
        int i = this.f.get();
        int i2 = this.l;
        int i3 = 0;
        switch (i) {
            case 0:
            case 6:
            case 7:
            case 8:
                i2 = -1;
                break;
            case 1:
                break;
            case 2:
            case 3:
            case 4:
                i2 = 0;
                break;
            case 5:
                i2 = 14;
                break;
            default:
                xw.p(pk4.k(i, "Switch is exhaustive: "));
                return;
        }
        uo1 uo1Var = this.a;
        s84 s84Var = new s84(statusListener);
        uo1Var.getClass();
        uo1Var.c(new so1(i2, i3, s84Var), "sendStatus");
    }

    @Override // org.chromium.net.UrlRequest
    public final boolean isDone() {
        int i = this.f.get();
        return i == 7 || i == 6 || i == 8;
    }

    @Override // org.chromium.net.UrlRequest
    public final void read(ByteBuffer byteBuffer) {
        if (!byteBuffer.isDirect()) {
            xw.l("byteBuffer must be a direct ByteBuffer.");
        } else if (!byteBuffer.hasRemaining()) {
            xw.l("ByteBuffer is already full.");
        } else {
            g(4, 5, new ma(19, this, new h7(12, this, byteBuffer)));
        }
    }

    @Override // org.chromium.net.UrlRequest
    public final void start() {
        this.l = 10;
        this.s.e.incrementAndGet();
        g(0, 1, new po1(this, 3));
    }
}
