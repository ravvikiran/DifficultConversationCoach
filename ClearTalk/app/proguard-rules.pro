# Add project specific ProGuard rules here.
# You can control the set of applied configuration files using the
# proguardFiles setting in build.gradle.kts.

# Keep Room entities
-keep class com.cleartalk.app.data.local.entity.** { *; }

# Keep Gson serialization
-keepattributes Signature
-keepattributes *Annotation*
-keep class com.google.gson.** { *; }
-keep class com.cleartalk.app.model.** { *; }

# Keep Hilt generated classes
-keep class dagger.hilt.** { *; }
-keep class javax.inject.** { *; }
-keep class * extends dagger.hilt.android.internal.managers.ViewComponentManager$FragmentContextWrapper { *; }

# Keep FileProvider
-keep class androidx.core.content.FileProvider { *; }

# Prevent R8 from stripping enum values used in Room
-keepclassmembers enum * {
    public static **[] values();
    public static ** valueOf(java.lang.String);
}
