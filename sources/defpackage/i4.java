package defpackage;

import android.R;
import android.content.res.TypedArray;
import android.os.Message;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.preference.Preference;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class i4 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i4(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Message message;
        Message message2;
        Message message3;
        int i = this.a;
        Message messageObtain = null;
        messageObtain = null;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((c5) obj).a();
                break;
            case 1:
                za zaVar = (za) obj;
                if (view == zaVar.i && (message3 = zaVar.k) != null) {
                    messageObtain = Message.obtain(message3);
                } else if (view == zaVar.l && (message2 = zaVar.n) != null) {
                    messageObtain = Message.obtain(message2);
                } else if (view == zaVar.o && (message = zaVar.q) != null) {
                    messageObtain = Message.obtain(message);
                }
                if (messageObtain != null) {
                    messageObtain.sendToTarget();
                }
                zaVar.F.obtainMessage(1, zaVar.b).sendToTarget();
                break;
            case 2:
                nv nvVar = (nv) obj;
                if (nvVar.k && nvVar.isShowing()) {
                    if (!nvVar.m) {
                        TypedArray typedArrayObtainStyledAttributes = nvVar.getContext().obtainStyledAttributes(new int[]{R.attr.windowCloseOnTouchOutside});
                        nvVar.l = typedArrayObtainStyledAttributes.getBoolean(0, true);
                        typedArrayObtainStyledAttributes.recycle();
                        nvVar.m = true;
                    }
                    if (nvVar.l) {
                        nvVar.cancel();
                    }
                    break;
                }
                break;
            case 3:
                ((Preference) obj).B(view);
                break;
            default:
                u04 u04Var = ((Toolbar) obj).L;
                b82 b82Var = u04Var != null ? u04Var.b : null;
                if (b82Var != null) {
                    b82Var.collapseActionView();
                }
                break;
        }
    }
}
