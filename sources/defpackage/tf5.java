package defpackage;

import java.io.IOException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class tf5 implements Runnable {
    public final /* synthetic */ int a = 1;
    public final URL b;
    public final byte[] c;
    public final String d;
    public final Map e;
    public final Object f;
    public final /* synthetic */ wq g;

    public tf5(xf5 xf5Var, String str, URL url, byte[] bArr, Map map, nf5 nf5Var) {
        Objects.requireNonNull(xf5Var);
        this.g = xf5Var;
        n95.g(str);
        n95.j(url);
        this.b = url;
        this.c = bArr;
        this.f = nf5Var;
        this.d = str;
        this.e = map;
    }

    public void a(int i, IOException iOException, byte[] bArr, Map map) {
        ci5 ci5Var = ((ji5) ((lo5) this.g).b).g;
        ji5.l(ci5Var);
        ci5Var.y(new io5(this, i, iOException, bArr, map));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:164:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x02af A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x02ed A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0167 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0143 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0082 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:208:0x00ff A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f9 A[Catch: all -> 0x00fd, LOOP:0: B:40:0x00f3->B:42:0x00f9, LOOP_END, TryCatch #13 {all -> 0x00fd, blocks: (B:39:0x00f1, B:40:0x00f3, B:42:0x00f9, B:45:0x00ff), top: B:188:0x00f1 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x017c  */
    /* JADX WARN: Type inference failed for: r24v0, types: [tf5] */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.util.Map] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 802
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tf5.run():void");
    }

    public tf5(lo5 lo5Var, String str, URL url, byte[] bArr, HashMap map, ho5 ho5Var) {
        Objects.requireNonNull(lo5Var);
        this.g = lo5Var;
        n95.g(str);
        this.b = url;
        this.c = bArr;
        this.f = ho5Var;
        this.d = str;
        this.e = map;
    }
}
