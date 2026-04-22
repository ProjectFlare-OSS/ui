package ads_mobile_sdk;

import java.io.Closeable;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class wv0 implements Closeable {
    public final int a;
    public final String b;
    public final Map c;
    public final wh2 d;
    public final String e;

    public wv0(int i, String str, Map map, wh2 wh2Var, String str2) {
        this.a = i;
        this.b = str;
        this.c = map;
        this.d = wh2Var;
        this.e = str2;
    }

    public final wh2 a() {
        return this.d;
    }

    public final int b() {
        return this.a;
    }

    public final String c() {
        return this.b;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    public final String d() {
        return this.e;
    }

    public final boolean e() {
        int i = this.a;
        return 200 <= i && i < 300;
    }

    public /* synthetic */ wv0(int i, String str, Map map, wh2 wh2Var, String str2, int i2) {
        this(i, str, map, wh2Var, str2);
    }
}
