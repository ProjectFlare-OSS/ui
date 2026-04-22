package defpackage;

import androidx.appcompat.widget.AppCompatTextView;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class xj extends ye2 {
    public final /* synthetic */ AppCompatTextView d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xj(AppCompatTextView appCompatTextView) {
        super(5, appCompatTextView);
        this.d = appCompatTextView;
    }

    @Override // defpackage.ye2, defpackage.wj
    public final void a(int i) {
        super/*android.widget.TextView*/.setLastBaselineToBottomHeight(i);
    }

    @Override // defpackage.ye2, defpackage.wj
    public final void b(int i) {
        super/*android.widget.TextView*/.setFirstBaselineToTopHeight(i);
    }
}
