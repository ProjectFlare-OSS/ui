package defpackage;

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ua implements AdapterView.OnItemClickListener {
    public final /* synthetic */ za a;
    public final /* synthetic */ wa b;

    public ua(wa waVar, za zaVar) {
        this.b = waVar;
        this.a = zaVar;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        wa waVar = this.b;
        DialogInterface.OnClickListener onClickListener = waVar.s;
        za zaVar = this.a;
        onClickListener.onClick(zaVar.b, i);
        if (waVar.w) {
            return;
        }
        zaVar.b.dismiss();
    }
}
