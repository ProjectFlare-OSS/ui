package defpackage;

import java.net.ProxySelector;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class rh2 {
    public io2 A;
    public o14 a = new o14(14);
    public te2 b = new te2(5, 5);
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public tk3 e = new tk3(15);
    public boolean f = true;
    public ju0 g;
    public boolean h;
    public boolean i;
    public ke1 j;
    public tx k;
    public ProxySelector l;
    public ju0 m;
    public SocketFactory n;
    public SSLSocketFactory o;
    public X509TrustManager p;
    public List q;
    public List r;
    public jh2 s;
    public p00 t;
    public qg0 u;
    public int v;
    public int w;
    public int x;
    public int y;
    public long z;

    public rh2() {
        ju0 ju0Var = ju0.b;
        this.g = ju0Var;
        this.h = true;
        this.i = true;
        this.j = ke1.f;
        this.k = tx.r;
        this.m = ju0Var;
        SocketFactory socketFactory = SocketFactory.getDefault();
        socketFactory.getClass();
        this.n = socketFactory;
        this.q = sh2.C;
        this.r = sh2.B;
        this.s = jh2.a;
        this.t = p00.c;
        this.w = 10000;
        this.x = 10000;
        this.y = 10000;
        this.z = 1024L;
    }

    public final void a(long j) {
        TimeUnit.MILLISECONDS.getClass();
        byte[] bArr = k74.a;
        if (j < 0) {
            throw new IllegalStateException("timeout".concat(" < 0").toString());
        }
        if (j > 2147483647L) {
            xw.o("timeout".concat(" too large."));
        } else if (j != 0 || j <= 0) {
            this.v = (int) j;
        } else {
            xw.o("timeout".concat(" too small."));
        }
    }
}
