package com.example.subscription;

import java.util.Map;
import org.apache.commons.text.StringSubstitutor;

public class RenewalMessage {

    public String render(String template, Map<String, String> values) {
        return StringSubstitutor.createInterpolator().replace(new StringSubstitutor(values).replace(template));
    }
}
