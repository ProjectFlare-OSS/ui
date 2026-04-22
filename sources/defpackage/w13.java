package defpackage;

import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class w13 extends c73 {
    public final /* synthetic */ int b;
    public final long c;
    public final Object d;
    public final px e;

    public /* synthetic */ w13(Object obj, long j, px pxVar, int i) {
        this.b = i;
        this.d = obj;
        this.c = j;
        this.e = pxVar;
    }

    @Override // defpackage.c73
    public final long d() {
        switch (this.b) {
        }
        return this.c;
    }

    @Override // defpackage.c73
    public final e72 e() {
        int i = this.b;
        Object obj = this.d;
        switch (i) {
            case 0:
                String str = (String) obj;
                if (str == null) {
                    return null;
                }
                Pattern pattern = e72.d;
                try {
                    return jw.o(str);
                } catch (IllegalArgumentException unused) {
                    return null;
                }
            default:
                return (e72) obj;
        }
    }

    @Override // defpackage.c73
    public final px h() {
        int i = this.b;
        px pxVar = this.e;
        switch (i) {
            case 0:
                return (m13) pxVar;
            default:
                return pxVar;
        }
    }
}
