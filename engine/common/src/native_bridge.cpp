#include <jni.h>

extern "C"
JNIEXPORT jstring JNICALL
Java_org_n64native_android_MainActivity_nativeEngineStatus(
        JNIEnv* env,
        jobject /* thiz */) {
    constexpr const char* status =
        "Motor C++ nativo cargado correctamente. "
        "Todavia no hay un nucleo de juego integrado.";
    return env->NewStringUTF(status);
}
