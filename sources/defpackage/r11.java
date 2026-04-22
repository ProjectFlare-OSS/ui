package defpackage;

import android.content.Context;
import java.io.File;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r11 implements o81 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Context b;

    public /* synthetic */ r11(Context context, int i) {
        this.a = i;
        this.b = context;
    }

    @Override // defpackage.o81
    public final Object invoke() throws IOException {
        int i = this.a;
        Context context = this.b;
        switch (i) {
            case 0:
                File fileL = rd.l(context, "firebaseSessions/sessionConfigsDataStore.data");
                ke1.A(fileL);
                return fileL;
            default:
                File fileL2 = rd.l(context, "firebaseSessions/sessionDataStore.data");
                ke1.A(fileL2);
                return fileL2;
        }
    }
}
