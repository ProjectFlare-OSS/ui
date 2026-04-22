package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import androidx.work.impl.foreground.SystemForegroundService;
import com.jaredrummler.android.colorpicker.ColorPanelView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vr implements Runnable {
    public final /* synthetic */ int a;
    public int b;
    public final Object c;

    public vr(List list, int i, Throwable th) {
        this.a = 3;
        vl5.l(list, "initCallbacks cannot be null");
        this.c = new ArrayList(list);
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        Object obj = this.c;
        switch (i) {
            case 0:
                ((yr) obj).h.x(this.b, 4);
                break;
            case 1:
                int i2 = this.b;
                ei4 ei4Var = (ei4) ((gj2) obj).a;
                if (ei4Var != null) {
                    ei4Var.v(i2);
                }
                break;
            case 2:
                ((ColorPanelView) obj).setColor(this.b);
                break;
            case 3:
                ArrayList arrayList = (ArrayList) obj;
                int size = arrayList.size();
                int i3 = 0;
                if (this.b == 1) {
                    while (i3 < size) {
                        ((av0) arrayList.get(i3)).b();
                        i3++;
                    }
                } else {
                    while (i3 < size) {
                        ((av0) arrayList.get(i3)).a();
                        i3++;
                    }
                }
                break;
            case 4:
                ((SystemForegroundService) obj).e.cancel(this.b);
                break;
            case 5:
                ((RecyclerView) obj).m0(this.b);
                break;
            default:
                ((xz4) obj).f(this.b);
                break;
        }
    }

    public vr(int i, jb4 jb4Var) {
        this.a = 5;
        this.b = i;
        this.c = jb4Var;
    }

    public /* synthetic */ vr(int i, int i2, Object obj) {
        this.a = i2;
        this.c = obj;
        this.b = i;
    }

    public vr(yr yrVar) {
        this.a = 0;
        this.c = yrVar;
        this.b = -1;
    }
}
