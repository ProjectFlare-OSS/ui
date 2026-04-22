package defpackage;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.channels.Channels;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jo1 implements yo1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ lo1 b;

    public /* synthetic */ jo1(lo1 lo1Var, int i) {
        this.a = i;
        this.b = lo1Var;
    }

    @Override // defpackage.yo1
    /* JADX INFO: renamed from: run */
    public final void mo20run() throws IOException {
        int i = this.a;
        lo1 lo1Var = this.b;
        switch (i) {
            case 0:
                vo1 vo1Var = (vo1) lo1Var;
                int i2 = 1;
                if (vo1Var.k == null) {
                    vo1Var.m.l = 10;
                    vo1Var.i.setDoOutput(true);
                    vo1Var.i.connect();
                    vo1Var.m.l = 12;
                    OutputStream outputStream = vo1Var.i.getOutputStream();
                    vo1Var.l = outputStream;
                    vo1Var.k = Channels.newChannel(outputStream);
                }
                lo1Var.a.set(0);
                lo1Var.b(new jo1(lo1Var, i2), "readFromProvider");
                break;
            default:
                lo1Var.d.read(lo1Var, lo1Var.e);
                lo1Var.c.execute(new d5(22, lo1Var));
                break;
        }
    }
}
