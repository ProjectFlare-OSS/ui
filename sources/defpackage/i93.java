package defpackage;

import android.app.Dialog;
import android.os.Bundle;
import com.tombayley.volumepanel.R;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class i93 extends ov {
    @Override // defpackage.to0
    public final int d0() {
        return R.style.BottomSheetDialog;
    }

    @Override // defpackage.ov, defpackage.ti, defpackage.to0
    public Dialog e0(Bundle bundle) {
        return new h93(W(), R.style.BottomSheetDialog);
    }
}
