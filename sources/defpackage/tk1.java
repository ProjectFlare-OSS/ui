package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class tk1 extends InputConnectionWrapper {
    public final /* synthetic */ g7 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tk1(InputConnection inputConnection, g7 g7Var) {
        super(inputConnection, false);
        this.a = g7Var;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        b93 b93Var = null;
        if (inputContentInfo != null) {
            int i2 = 25;
            if (Build.VERSION.SDK_INT >= 25) {
                b93Var = new b93(i2, new vk1(inputContentInfo));
            }
        }
        if (this.a.i(b93Var, i, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i, bundle);
    }
}
