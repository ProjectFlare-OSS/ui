package defpackage;

import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.flexbox.FlexboxLayout;
import com.tombayley.volumepanel.R;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ui1 extends o33 {
    public final AppCompatTextView u;
    public final FlexboxLayout v;

    public ui1(View view) {
        super(view);
        View viewFindViewById = view.findViewById(R.id.title);
        viewFindViewById.getClass();
        this.u = (AppCompatTextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.icon_area);
        viewFindViewById2.getClass();
        this.v = (FlexboxLayout) viewFindViewById2;
    }
}
