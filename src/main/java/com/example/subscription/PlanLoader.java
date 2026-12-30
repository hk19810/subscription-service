package com.example.subscription;

import java.io.InputStream;
import java.util.Map;
import org.yaml.snakeyaml.Yaml;

public class PlanLoader {

    public Map<String, Object> load(InputStream plans) {
        return new Yaml().load(plans);
    }
}
