# Consumer ProGuard rules propagated to any module that depends on :core:network.
-keepattributes Signature
-keepclasseswithmembers class * {
    @retrofit2.http.* <methods>;
}
