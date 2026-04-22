package defpackage;

import android.content.Context;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class dh implements Serializable {
    public static final String c = System.getProperty("line.separator");
    public String a = null;
    public final /* synthetic */ int b;

    public dh(int i) {
        this.b = i;
    }

    public static String a(Context context, int i) {
        BufferedReader bufferedReader;
        StringBuilder sb;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(context.getResources().openRawResource(i), "UTF-8"));
            try {
                sb = new StringBuilder();
            } finally {
            }
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                String string = sb.toString();
                bufferedReader.close();
                return string;
            }
            sb.append(line);
            sb.append(c);
            throw new IllegalStateException(e);
        }
    }
}
