package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.tombayley.volumepanel.R;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class q04 {
    public static final Typeface a = Typeface.create("sans-serif-condensed", 0);
    public static final int b = 16;
    public static final boolean c = true;
    public static final boolean d = true;
    public static final int e = -1;
    public static final int f = -1;
    public static final int g = -1;
    public static Toast h = null;

    public static Toast a(Context context, CharSequence charSequence, Drawable drawable, int i, int i2, int i3) {
        Toast toastMakeText = Toast.makeText(context, "", i3);
        View viewInflate = ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R.layout.toast_layout, (ViewGroup) null);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.toast_icon);
        TextView textView = (TextView) viewInflate.findViewById(R.id.toast_text);
        NinePatchDrawable ninePatchDrawable = (NinePatchDrawable) rx.y(context, R.drawable.toast_frame);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        ninePatchDrawable.setColorFilter(i, mode);
        viewInflate.setBackground(ninePatchDrawable);
        if (drawable == null) {
            xw.l("Avoid passing 'icon' as null if 'withIcon' is set to true");
            return null;
        }
        if (c) {
            drawable.setColorFilter(i2, mode);
        }
        imageView.setBackground(drawable);
        textView.setText(charSequence);
        textView.setTextColor(i2);
        textView.setTypeface(a);
        textView.setTextSize(2, b);
        toastMakeText.setView(viewInflate);
        if (!d) {
            Toast toast = h;
            if (toast != null) {
                toast.cancel();
            }
            h = toastMakeText;
        }
        int gravity = e;
        if (gravity == -1) {
            gravity = toastMakeText.getGravity();
        }
        int xOffset = f;
        if (xOffset == -1) {
            xOffset = toastMakeText.getXOffset();
        }
        int yOffset = g;
        if (yOffset == -1) {
            yOffset = toastMakeText.getYOffset();
        }
        toastMakeText.setGravity(gravity, xOffset, yOffset);
        return toastMakeText;
    }

    public static Toast b(Context context, int i, int i2) {
        return a(context, context.getString(i), rx.y(context, R.drawable.ic_clear_white_24dp), context.getColor(R.color.errorColor), context.getColor(R.color.defaultTextColor), i2);
    }

    public static Toast c(Context context, int i, int i2) {
        return a(context, context.getString(i), rx.y(context, R.drawable.ic_info_outline_white_24dp), context.getColor(R.color.infoColor), context.getColor(R.color.defaultTextColor), i2);
    }

    public static Toast d(Context context, int i) {
        return a(context, context.getString(i), rx.y(context, R.drawable.ic_check_white_24dp), context.getColor(R.color.successColor), context.getColor(R.color.defaultTextColor), 0);
    }

    public static Toast e(Context context, String str) {
        return a(context, str, rx.y(context, R.drawable.ic_check_white_24dp), context.getColor(R.color.successColor), context.getColor(R.color.defaultTextColor), 0);
    }
}
