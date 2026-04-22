package defpackage;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class du {
    public boolean a;
    public boolean b;
    public Object c;
    public Object d;

    public du(int i) {
        switch (i) {
            case 1:
                this.a = true;
                break;
            default:
                this.c = ei4.r("com.snapchat.android");
                this.d = ei4.s("com.instagram.modal.TransparentModalActivity", "com.whatsapp.status.playback.StatusPlaybackActivity");
                break;
        }
    }

    public rb0 a() {
        return new rb0(this.a, this.b, (String[]) this.c, (String[]) this.d);
    }

    public void b(g30... g30VarArr) {
        if (!this.a) {
            xw.l("no cipher suites for cleartext connections");
            return;
        }
        ArrayList arrayList = new ArrayList(g30VarArr.length);
        for (g30 g30Var : g30VarArr) {
            arrayList.add(g30Var.a);
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        c((String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public void c(String... strArr) {
        if (!this.a) {
            xw.l("no cipher suites for cleartext connections");
        } else if (strArr.length != 0) {
            this.c = (String[]) strArr.clone();
        } else {
            xw.l("At least one cipher suite is required");
        }
    }

    public void d(p04... p04VarArr) {
        if (!this.a) {
            xw.l("no TLS versions for cleartext connections");
            return;
        }
        ArrayList arrayList = new ArrayList(p04VarArr.length);
        for (p04 p04Var : p04VarArr) {
            arrayList.add(p04Var.a);
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        e((String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public void e(String... strArr) {
        if (!this.a) {
            xw.l("no TLS versions for cleartext connections");
        } else if (strArr.length != 0) {
            this.d = (String[]) strArr.clone();
        } else {
            xw.l("At least one TLS version is required");
        }
    }
}
