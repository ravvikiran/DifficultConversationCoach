# Add project specific ProGuard rules here.
# You can control the set of applied configuration files using the
# proguardFiles setting in build.gradle.kts.

# Keep Room entities
-keep class com.cleartalk.app.data.local.entity.** { *; }

# Keep Room DAO
-keep class com.cleartalk.app.data.local.ConversationDao { *; }
-keep class com.cleartalk.app.data.local.ClearTalkDatabase { *; }

# Keep Gson serialization
-keepattributes Signature
-keepattributes *Annotation*
-keepattributes InnerClasses
-keepattributes EnclosingMethod
-keep class com.google.gson.** { *; }
-keep class com.cleartalk.app.model.** { *; }
-keepclassmembers class com.cleartalk.app.model.** { *; }

# Keep Hilt generated classes
-keep class dagger.hilt.** { *; }
-keep class javax.inject.** { *; }
-keep class * extends dagger.hilt.android.internal.managers.ViewComponentManager$FragmentContextWrapper { *; }

# Keep FileProvider
-keep class androidx.core.content.FileProvider { *; }

# Kotlin Coroutines
-keepnames class kotlinx.coroutines.internal.MainDispatcherFactory {}
-keepnames class kotlinx.coroutines.CoroutineExceptionHandler {}
-keepclassmembers class kotlinx.coroutines.** {
    volatile <fields>;
}

# Prevent R8 from stripping enum values used in Room and throughout the app
-keepclassmembers enum * {
    public static **[] values();
    public static ** valueOf(java.lang.String);
}

# Keep Compose runtime
-keep class androidx.compose.runtime.** { *; }
