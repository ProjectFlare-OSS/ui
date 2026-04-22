package defpackage;

import android.app.Activity;
import android.content.ClipData;
import android.os.Build;
import android.text.Selection;
import android.text.Spannable;
import android.view.DragEvent;
import android.view.View;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class cj {
    public static boolean a(DragEvent dragEvent, TextView textView, Activity activity) {
        rd0 b93Var;
        activity.requestDragAndDropPermissions(dragEvent);
        int offsetForPosition = textView.getOffsetForPosition(dragEvent.getX(), dragEvent.getY());
        textView.beginBatchEdit();
        try {
            Selection.setSelection((Spannable) textView.getText(), offsetForPosition);
            ClipData clipData = dragEvent.getClipData();
            if (Build.VERSION.SDK_INT >= 31) {
                b93Var = new b93(clipData, 3);
            } else {
                sd0 sd0Var = new sd0(0);
                sd0Var.b = clipData;
                sd0Var.c = 3;
                b93Var = sd0Var;
            }
            s94.j(textView, b93Var.build());
            textView.endBatchEdit();
            return true;
        } catch (Throwable th) {
            textView.endBatchEdit();
            throw th;
        }
    }

    public static boolean b(DragEvent dragEvent, View view, Activity activity) {
        rd0 b93Var;
        activity.requestDragAndDropPermissions(dragEvent);
        ClipData clipData = dragEvent.getClipData();
        if (Build.VERSION.SDK_INT >= 31) {
            b93Var = new b93(clipData, 3);
        } else {
            sd0 sd0Var = new sd0(0);
            sd0Var.b = clipData;
            sd0Var.c = 3;
            b93Var = sd0Var;
        }
        s94.j(view, b93Var.build());
        return true;
    }
}
