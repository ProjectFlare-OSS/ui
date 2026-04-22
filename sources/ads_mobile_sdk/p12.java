package ads_mobile_sdk;

import android.content.Context;
import defpackage.pk4;
import defpackage.xw;
import java.io.IOException;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class p12 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final gt0 f;
    public final ft0 g;

    static {
        new UUID(0L, 0L).toString();
    }

    public p12(Context context, String str, String str2, String str3) {
        this.f = gt0.a(context);
        this.g = ft0.a(context);
        this.a = str;
        this.b = str.concat("_3p");
        this.c = str2;
        this.d = str2.concat("_3p");
        this.e = str3;
    }

    public final dt0 a(long j) throws IOException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis < 0) {
            xw.p(pk4.p(new StringBuilder(), this.e, ": Invalid negative current timestamp. Updating PAID failed"));
            return null;
        }
        gt0 gt0Var = this.f;
        long j2 = gt0Var.b.getLong(this.c, -1L);
        if (j2 != -1) {
            if (jCurrentTimeMillis < j2) {
                this.f.a(Long.valueOf(jCurrentTimeMillis), this.c);
            } else if (jCurrentTimeMillis >= j2 + j) {
                return a(UUID.randomUUID().toString(), false);
            }
        }
        gt0 gt0Var2 = this.f;
        String string = gt0Var2.b.getString(this.a, null);
        if (string == null) {
            return a(UUID.randomUUID().toString(), false);
        }
        gt0 gt0Var3 = this.f;
        return new dt0(gt0Var3.b.getLong(this.c, -1L), string);
    }

    public final dt0 a(String str, boolean z) throws IOException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis >= 0) {
            this.f.a(Long.valueOf(jCurrentTimeMillis), z ? this.d : this.c);
            this.f.a(str, z ? this.b : this.a);
            return new dt0(jCurrentTimeMillis, str);
        }
        xw.p(pk4.p(new StringBuilder(), this.e, ": Invalid negative current timestamp. Updating PAID failed"));
        return null;
    }
}
