#include <jni.h>
#include "AdditionJNI.h"

JNIEXPORT jint JNICALL Java_AdditionJNI_add
(JNIEnv *env, jobject obj, jint a, jint b) {
    return a+b;
}