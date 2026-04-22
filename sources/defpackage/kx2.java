package defpackage;

import android.content.Context;
import android.os.Process;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class kx2 {
    public final Context a;
    public final aw3 b;
    public final int c;
    public final aw3 d;
    public final aw3 e;
    public boolean f;

    public kx2(Context context, s74 s74Var) {
        context.getClass();
        s74Var.getClass();
        this.a = context;
        final int i = 0;
        this.b = new aw3(new o81(this) { // from class: jx2
            public final /* synthetic */ kx2 b;

            {
                this.b = this;
            }

            @Override // defpackage.o81
            public final Object invoke() {
                int i2 = i;
                kx2 kx2Var = this.b;
                switch (i2) {
                    case 0:
                        return ((lx2) kx2Var.e.getValue()).a;
                    default:
                        return rd.p(kx2Var.a);
                }
            }
        });
        this.c = Process.myPid();
        this.d = new aw3(new b7(8, s74Var));
        final int i2 = 1;
        this.e = new aw3(new o81(this) { // from class: jx2
            public final /* synthetic */ kx2 b;

            {
                this.b = this;
            }

            @Override // defpackage.o81
            public final Object invoke() {
                int i22 = i2;
                kx2 kx2Var = this.b;
                switch (i22) {
                    case 0:
                        return ((lx2) kx2Var.e.getValue()).a;
                    default:
                        return rd.p(kx2Var.a);
                }
            }
        });
    }

    public final String a() {
        return (String) this.b.getValue();
    }

    public final Map b(Map map) {
        aw3 aw3Var = this.d;
        if (map != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(map);
            linkedHashMap.put(a(), new ix2(Process.myPid(), (String) aw3Var.getValue()));
            return y32.P(linkedHashMap);
        }
        Map mapSingletonMap = Collections.singletonMap(a(), new ix2(Process.myPid(), (String) aw3Var.getValue()));
        mapSingletonMap.getClass();
        return mapSingletonMap;
    }
}
