package com.example.metrics;

import java.io.File;
import java.util.Map;

/**
 * PulseMeter CLI entry point.
 *
 * Starter behavior prints instance identity and increments a counter.
 * After you fix the Singleton, the identity should be stable across the app.
 */
public class App {

    public static void main(String[] args) throws Exception {
        String propsPath = findPropertiesFile();

        MetricsLoader loader = new MetricsLoader();
        MetricsRegistry loaded = loader.loadFromFile(propsPath);

        // In a correct design, loader should populate the SAME singleton instance.
        MetricsRegistry global = MetricsRegistry.getInstance();

        System.out.println("Loaded registry instance  : " + System.identityHashCode(loaded));
        System.out.println("Global registry instance  : " + System.identityHashCode(global));

        global.increment("REQUESTS_TOTAL");
        System.out.println("\nREQUESTS_TOTAL = " + global.getCount("REQUESTS_TOTAL"));

        System.out.println("\nAll counters:");
        for (Map.Entry<String, Long> e : global.getAll().entrySet()) {
            System.out.println("  " + e.getKey() + " = " + e.getValue());
        }

        System.out.println("\nTIP: Run ConcurrencyCheck / ReflectionAttack / SerializationCheck for validations.");
    }

    private static String findPropertiesFile() {
        String[] searchPaths = {
            "metrics.properties",
            "src/metrics.properties",
            "../metrics.properties",
            "singleton-metrics/src/metrics.properties"
        };

        for (String path : searchPaths) {
            File f = new File(path);
            if (f.exists()) {
                return f.getAbsolutePath();
            }
        }

        throw new RuntimeException("Could not find metrics.properties in any standard location");
    }
}
