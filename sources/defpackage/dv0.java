package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.emoji2.text.EmojiCompatInitializer;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class dv0 implements im0 {
    public final /* synthetic */ tv1 a;

    public dv0(EmojiCompatInitializer emojiCompatInitializer, tv1 tv1Var) {
        this.a = tv1Var;
    }

    @Override // defpackage.im0
    public final void e(bw1 bw1Var) {
        (Build.VERSION.SDK_INT >= 28 ? ja0.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new gv0(0), 500L);
        this.a.b(this);
    }
}
