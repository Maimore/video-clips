# JNA and UniFFI: reflection, dynamic proxies, struct layouts and
# Rust-to-Kotlin callbacks depend on the original names.
-keep class com.sun.jna.** { *; }
-keep class uniffi.** { *; }
-keep class * implements uniffi.** { *; }

# NativeEngineBridge is loaded by name in EngineFactory.
-keep class app.concat.editor.engine.NativeEngineBridge {
    public <init>(android.content.Context);
}
-keep class app.concat.editor.ConcatNative { *; }

-keepattributes Signature,InnerClasses,EnclosingMethod
-dontwarn java.awt.**
