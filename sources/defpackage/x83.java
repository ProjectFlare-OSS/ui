package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class x83 implements yu3, xu3 {
    public static final TreeMap i = new TreeMap();
    public final int a;
    public volatile String b;
    public final long[] c;
    public final double[] d;
    public final String[] e;
    public final byte[][] f;
    public final int[] g;
    public int h;

    public x83(int i2) {
        this.a = i2;
        int i3 = i2 + 1;
        this.g = new int[i3];
        this.c = new long[i3];
        this.d = new double[i3];
        this.e = new String[i3];
        this.f = new byte[i3][];
    }

    public static final x83 b(int i2, String str) {
        TreeMap treeMap = i;
        synchronized (treeMap) {
            Map.Entry entryCeilingEntry = treeMap.ceilingEntry(Integer.valueOf(i2));
            if (entryCeilingEntry == null) {
                x83 x83Var = new x83(i2);
                x83Var.b = str;
                x83Var.h = i2;
                return x83Var;
            }
            treeMap.remove(entryCeilingEntry.getKey());
            x83 x83Var2 = (x83) entryCeilingEntry.getValue();
            x83Var2.getClass();
            x83Var2.b = str;
            x83Var2.h = i2;
            return x83Var2;
        }
    }

    @Override // defpackage.xu3
    public final void G(int i2) {
        this.g[i2] = 1;
    }

    @Override // defpackage.xu3
    public final void a(int i2, long j) {
        this.g[i2] = 2;
        this.c[i2] = j;
    }

    public final void c() {
        TreeMap treeMap = i;
        synchronized (treeMap) {
            treeMap.put(Integer.valueOf(this.a), this);
            if (treeMap.size() > 15) {
                int size = treeMap.size() - 10;
                Iterator it = treeMap.descendingKeySet().iterator();
                it.getClass();
                while (true) {
                    int i2 = size - 1;
                    if (size <= 0) {
                        break;
                    }
                    it.next();
                    it.remove();
                    size = i2;
                }
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // defpackage.xu3
    public final void g(int i2, String str) {
        str.getClass();
        this.g[i2] = 4;
        this.e[i2] = str;
    }

    @Override // defpackage.xu3
    public final void l(int i2, double d) {
        this.g[i2] = 3;
        this.d[i2] = d;
    }

    @Override // defpackage.yu3
    public final String q() {
        String str = this.b;
        if (str != null) {
            return str;
        }
        xw.p("Required value was null.");
        return null;
    }

    @Override // defpackage.yu3
    public final void u(xu3 xu3Var) {
        int i2 = this.h;
        if (1 > i2) {
            return;
        }
        int i3 = 1;
        while (true) {
            int i4 = this.g[i3];
            if (i4 == 1) {
                xu3Var.G(i3);
            } else if (i4 == 2) {
                xu3Var.a(i3, this.c[i3]);
            } else if (i4 == 3) {
                xu3Var.l(i3, this.d[i3]);
            } else if (i4 == 4) {
                String str = this.e[i3];
                if (str == null) {
                    xw.l("Required value was null.");
                    return;
                }
                xu3Var.g(i3, str);
            } else if (i4 == 5) {
                byte[] bArr = this.f[i3];
                if (bArr == null) {
                    xw.l("Required value was null.");
                    return;
                }
                xu3Var.v(i3, bArr);
            }
            if (i3 == i2) {
                return;
            } else {
                i3++;
            }
        }
    }

    @Override // defpackage.xu3
    public final void v(int i2, byte[] bArr) {
        this.g[i2] = 5;
        this.f[i2] = bArr;
    }
}
