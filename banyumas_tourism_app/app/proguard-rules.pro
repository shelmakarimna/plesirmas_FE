# Keep Glide configuration
-keep public class * implements com.bumptech.glide.module.GlideModule
-keep class * extends com.bumptech.glide.module.AppGlideModule {
 <init>(...);
}
-keep public enum com.bumptech.glide.load.ImageHeaderParser$** {
  **[] $VALUES;
  public *;
}
-keep class com.bumptech.glide.load.data.ParcelFileDescriptorRewinder {
  *** rewind();
}

# Keep DataStore
-keep class androidx.datastore.** { *; }
-keepclassmembers class androidx.datastore.** { *; }

# Keep ViewModel
-keep class androidx.lifecycle.** { *; }
-keepclassmembers class androidx.lifecycle.** { *; }

# Keep Navigation
-keep class androidx.navigation.** { *; }
-keepclassmembers class androidx.navigation.** { *; }

# Keep Material Components
-keep class com.google.android.material.** { *; }
-keepclassmembers class com.google.android.material.** { *; }

# Keep Kotlin metadata
-keep class kotlin.Metadata { *; }

# Keep our app classes
-keep class com.banyumas.tourism.** { *; }
-keepclassmembers class com.banyumas.tourism.** { *; }

# Keep data classes
-keepclassmembers class com.banyumas.tourism.model.** {
    <init>(...);
    *** <fields>;
}

# Optimization
-optimizationpasses 5
-dontusemixedcaseclassnames
-verbose
-dontwarn **.$Lambda$*
-dontwarn **.*Lambda*
