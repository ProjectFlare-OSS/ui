package defpackage;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.tombayley.volumepanel.R;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class pv extends i93 {
    public final String l0;

    public pv() {
        this(null);
        if (z()) {
            h0();
        }
    }

    @Override // defpackage.w61
    public final View G(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        if (bundle == null) {
            return (LinearLayout) ps3.f(layoutInflater.inflate(R.layout.style_creator_sheet_loading, viewGroup, false)).b;
        }
        h0();
        return null;
    }

    @Override // defpackage.w61
    public final void S(View view, Bundle bundle) {
        view.getClass();
        ((AppCompatTextView) ps3.f(view).c).setText(this.l0);
    }

    public pv(String str) {
        this.l0 = str;
    }
}
