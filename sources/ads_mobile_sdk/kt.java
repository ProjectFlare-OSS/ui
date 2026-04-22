package ads_mobile_sdk;

import defpackage.as4;
import java.util.concurrent.AbstractExecutorService;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class kt {
    public static final long i;
    public static final /* synthetic */ int j = 0;
    public final hh0 a;
    public final jt b;
    public final jt c;
    public final hh0 d;
    public final jt e;
    public final hh0 f;
    public final jt g;
    public final jt h;

    static {
        int i2 = defpackage.es0.d;
        i = as4.G(10, defpackage.gs0.SECONDS);
    }

    public kt() {
        gt gtVar = gt.a;
        int iMax = Math.max(2, Math.min(10, Runtime.getRuntime().availableProcessors()));
        long j2 = i;
        hh0 hh0VarA = gtVar.a(iMax, j2, "BG");
        this.a = hh0VarA;
        AbstractExecutorService abstractExecutorServiceA = hh0VarA.a();
        abstractExecutorServiceA.getClass();
        jt jtVar = new jt(abstractExecutorServiceA);
        this.b = jtVar;
        this.c = jtVar;
        hh0 hh0VarA2 = gtVar.a(Math.max(2, Math.min(5, Runtime.getRuntime().availableProcessors())), j2, "Load");
        this.d = hh0VarA2;
        AbstractExecutorService abstractExecutorServiceA2 = hh0VarA2.a();
        abstractExecutorServiceA2.getClass();
        this.e = new jt(abstractExecutorServiceA2);
        hh0 hh0VarA3 = gtVar.a(Math.max(2, Math.min(5, Runtime.getRuntime().availableProcessors())), j2, "WebViewInit");
        this.f = hh0VarA3;
        AbstractExecutorService abstractExecutorServiceA3 = hh0VarA3.a();
        abstractExecutorServiceA3.getClass();
        jt jtVar2 = new jt(abstractExecutorServiceA3);
        this.g = jtVar2;
        this.h = jtVar2;
    }

    public final jt a() {
        return this.c;
    }
}
