// ✅ REQUIRED for Flutter + Android
buildscript {
    repositories {
        google()
        mavenCentral()
    }
    dependencies {
        classpath("com.android.tools.build:gradle:8.0.2")
        classpath("org.jetbrains.kotlin:kotlin-gradle-plugin:1.8.22")
    }
}

// ✅ Repositories for all modules
allprojects {
    repositories {
        google()
        mavenCentral()
    }
}

// ✅ Ensure app module is evaluated first
subprojects {
    project.evaluationDependsOn(":app")
}

// ✅ Clean task
tasks.register<Delete>("clean") {
    delete(rootProject.buildDir)
}
