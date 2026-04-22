package defpackage;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.app.AlertController$RecycleListView;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class va implements AdapterView.OnItemClickListener {
    public final /* synthetic */ AlertController$RecycleListView a;
    public final /* synthetic */ za b;
    public final /* synthetic */ wa c;

    public va(wa waVar, AlertController$RecycleListView alertController$RecycleListView, za zaVar) {
        this.c = waVar;
        this.a = alertController$RecycleListView;
        this.b = zaVar;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        wa waVar = this.c;
        boolean[] zArr = waVar.u;
        AlertController$RecycleListView alertController$RecycleListView = this.a;
        if (zArr != null) {
            zArr[i] = alertController$RecycleListView.isItemChecked(i);
        }
        waVar.y.onClick(this.b.b, i, alertController$RecycleListView.isItemChecked(i));
    }
}
