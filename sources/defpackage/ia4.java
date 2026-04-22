package defpackage;

import android.view.View;
import android.widget.Spinner;
import com.google.android.material.chip.ChipGroup;
import com.tombayley.volumepanel.R;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ia4 extends o33 {
    public final Spinner u;
    public final View v;
    public final ChipGroup w;

    public ia4(View view) {
        super(view);
        this.u = (Spinner) view.findViewById(R.id.sort_by_spinner);
        this.v = view.findViewById(R.id.filter_btn);
        this.w = (ChipGroup) view.findViewById(R.id.filter_chip_group);
    }
}
