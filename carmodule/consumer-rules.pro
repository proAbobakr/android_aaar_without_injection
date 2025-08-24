# Consumer proguard rules for CarModule AAR

# Keep all public API classes and methods
-keep public class com.carmodule.library.CarModuleEntry {
    public *;
}

-keep public class com.carmodule.library.data.model.** {
    *;
}