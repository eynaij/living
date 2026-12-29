package com.qingying;

import android.content.ContentUris;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import android.util.LruCache;
import android.util.Size;
import android.widget.ImageView;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc */
/* loaded from: classes.dex */
public final class ThumbLoader {
    private static final LruCache<String, Bitmap> CACHE = new LruCache<String, Bitmap>(8388608) { // from class: com.qingying.ThumbLoader.1
        public AnonymousClass1(int i) {
            super(i);
        }

        @Override // android.util.LruCache
        public int sizeOf(String str, Bitmap bitmap) {
            return bitmap.getByteCount();
        }
    };
    private static final ExecutorService POOL = Executors.newFixedThreadPool(3);
    private static final Handler MAIN = new Handler(Looper.getMainLooper());

    /* compiled from: r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc */
    /* renamed from: com.qingying.ThumbLoader$1 */
    /* loaded from: classes.dex */
    public class AnonymousClass1 extends LruCache<String, Bitmap> {
        public AnonymousClass1(int i) {
            super(i);
        }

        @Override // android.util.LruCache
        public int sizeOf(String str, Bitmap bitmap) {
            return bitmap.getByteCount();
        }
    }

    private ThumbLoader() {
    }

    public static /* synthetic */ void lambda$load$0(String str, ImageView imageView, Bitmap bitmap) {
        if (str.equals(imageView.getTag()) && bitmap != null) {
            imageView.setImageBitmap(bitmap);
        }
    }

    public static /* synthetic */ void lambda$load$1(long j, Context context, String str, ImageView imageView) {
        Bitmap thumbnail;
        Bitmap bitmap = null;
        try {
            Uri withAppendedId = ContentUris.withAppendedId(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, j);
            if (Build.VERSION.SDK_INT >= 29) {
                thumbnail = context.getContentResolver().loadThumbnail(withAppendedId, new Size(256, 256), null);
            } else {
                thumbnail = MediaStore.Video.Thumbnails.getThumbnail(context.getContentResolver(), j, 1, null);
            }
            bitmap = thumbnail;
        } catch (Exception unused) {
        }
        if (bitmap != null) {
            CACHE.put(str, bitmap);
        }
        MAIN.post(new j0(str, imageView, bitmap, 0));
    }

    public static void load(Context context, final ImageView imageView, final long j) {
        final String valueOf = String.valueOf(j);
        imageView.setTag(valueOf);
        Bitmap bitmap = CACHE.get(valueOf);
        if (bitmap != null) {
            imageView.setImageBitmap(bitmap);
            return;
        }
        imageView.setImageResource(R.drawable.ic_video);
        final Context applicationContext = context.getApplicationContext();
        POOL.execute(new Runnable() { // from class: com.qingying.i0
            @Override // java.lang.Runnable
            public final void run() {
                ThumbLoader.lambda$load$1(j, applicationContext, valueOf, imageView);
            }
        });
    }
}
