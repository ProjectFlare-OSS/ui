package ads_mobile_sdk;

import defpackage.cr4;
import defpackage.no4;
import defpackage.st4;
import defpackage.z34;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class uq2 {
    public final no4 a;
    public final long b;
    public final long c;
    public final String d;

    public uq2(no4 no4Var, long j, long j2, String str) {
        this.a = no4Var;
        this.b = j;
        this.c = j2;
        this.d = str;
    }

    public static uq2 a(no4 no4Var, byte[] bArr, boolean z) throws st4, cr4 {
        byte[] bArr2;
        id3 id3Var = (id3) no4Var;
        id3Var.a();
        pe3 pe3Var = id3Var.a;
        int length = bArr.length;
        if (length == 0) {
            bArr2 = new byte[0];
        } else {
            byte[] bArr3 = new byte[length];
            System.arraycopy(bArr, 0, bArr3, 0, length);
            bArr2 = bArr3;
        }
        pe3Var.c.b = new yd3(bArr2);
        List list = (List) id3Var.a(Optional.empty());
        long jLongValue = ((Long) list.get(0)).longValue();
        long jLongValue2 = ((Long) list.get(1)).longValue();
        long jLongValue3 = ((Long) list.get(2)).longValue();
        id3Var.a(jLongValue, Optional.empty());
        StringBuilder sb = new StringBuilder("3.878096153.");
        sb.append(defpackage.dr.d.c(no4.b()));
        sb.append(z ? "-s" : "");
        return new uq2(id3Var, jLongValue2, jLongValue3, sb.toString());
    }

    public final void b(HashMap map) throws st4, cr4 {
        ((id3) this.a).a(this.c, Optional.of(map));
    }

    public final String a(HashMap map) {
        return z34.c(true).c((byte[]) ((id3) this.a).a(this.b, Optional.of(map)));
    }
}
