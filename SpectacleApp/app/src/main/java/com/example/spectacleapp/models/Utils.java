package com.example.spectacleapp.models;

import android.content.Context;

import com.example.spectacleapp.R;

public class Utils {
    public static int getDrawableResIdFromImageUrl(Context context, String imageUrl) {
        if (imageUrl == null || imageUrl.isEmpty()) return R.drawable.image_not_found;

        String imageName = imageUrl.substring(imageUrl.lastIndexOf("/") + 1, imageUrl.lastIndexOf("."));
        return context.getResources().getIdentifier(imageName.toLowerCase(), "drawable", context.getPackageName());
    }
}

