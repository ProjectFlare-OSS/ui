package defpackage;

import android.content.ComponentName;
import android.content.IntentFilter;
import android.content.IntentSender;
import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class x62 {
    public final w62 a;
    public final String b;
    public final String c;
    public String d;
    public String e;
    public Uri f;
    public boolean g;
    public final boolean h;
    public int i;
    public boolean j;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public Bundle s;
    public IntentSender t;
    public l62 u;
    public final ArrayList k = new ArrayList();
    public int r = -1;
    public ArrayList v = new ArrayList();

    public x62(w62 w62Var, String str, String str2, boolean z) {
        this.a = w62Var;
        this.b = str;
        this.c = str2;
        this.h = z;
    }

    public final r62 a() {
        w62 w62Var = this.a;
        w62Var.getClass();
        y62.a();
        return w62Var.a;
    }

    public final boolean b() {
        return this.u != null && this.g;
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0105 A[EDGE_INSN: B:131:0x0105->B:68:0x0105 BREAK  A[LOOP:0: B:35:0x0098->B:137:0x0098], EDGE_INSN: B:132:0x0105->B:68:0x0105 BREAK  A[LOOP:0: B:35:0x0098->B:137:0x0098], EDGE_INSN: B:133:0x0105->B:68:0x0105 BREAK  A[LOOP:0: B:35:0x0098->B:137:0x0098], EDGE_INSN: B:134:0x0105->B:68:0x0105 BREAK  A[LOOP:0: B:35:0x0098->B:137:0x0098, LOOP_LABEL: LOOP:0: B:35:0x0098->B:137:0x0098], EDGE_INSN: B:135:0x0105->B:68:0x0105 BREAK  A[LOOP:0: B:35:0x0098->B:137:0x0098], EDGE_INSN: B:136:0x0105->B:68:0x0105 BREAK  A[LOOP:0: B:35:0x0098->B:137:0x0098, LOOP_LABEL: LOOP:0: B:35:0x0098->B:137:0x0098]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int c(defpackage.l62 r18) {
        /*
            Method dump skipped, instruction units count: 602
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x62.c(l62):int");
    }

    public final boolean d(String str) {
        y62.a();
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((IntentFilter) obj).hasCategory(str)) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MediaRouter.RouteInfo{ uniqueId=");
        sb.append(this.c);
        sb.append(", name=");
        sb.append(this.d);
        sb.append(", description=");
        sb.append(this.e);
        sb.append(", iconUri=");
        sb.append(this.f);
        sb.append(", enabled=");
        sb.append(this.g);
        sb.append(", isSystemRoute=");
        sb.append(this.h);
        sb.append(", connectionState=");
        sb.append(this.i);
        sb.append(", canDisconnect=");
        sb.append(this.j);
        sb.append(", playbackType=");
        sb.append(this.l);
        sb.append(", playbackStream=");
        sb.append(this.m);
        sb.append(", deviceType=");
        sb.append(this.n);
        sb.append(", volumeHandling=");
        sb.append(this.o);
        sb.append(", volume=");
        sb.append(this.p);
        sb.append(", volumeMax=");
        sb.append(this.q);
        sb.append(", presentationDisplayId=");
        sb.append(this.r);
        sb.append(", extras=");
        sb.append(this.s);
        sb.append(", settingsIntent=");
        sb.append(this.t);
        sb.append(", providerPackageName=");
        sb.append(((ComponentName) this.a.d.b).getPackageName());
        if (!this.v.isEmpty()) {
            sb.append(", members=[");
            int size = this.v.size();
            for (int i = 0; i < size; i++) {
                if (i > 0) {
                    sb.append(", ");
                }
                if (this.v.get(i) != this) {
                    sb.append(((x62) this.v.get(i)).c);
                }
            }
            sb.append(']');
        }
        sb.append(" }");
        return sb.toString();
    }
}
