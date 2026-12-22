package ltd.cmyr.demo.config;

import org.springframework.boot.jackson.autoconfigure.JsonMapperBuilderCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.text.SimpleDateFormat;
import java.util.TimeZone;

@Configuration
public class JsonConfig {

    @Bean
    public JsonMapperBuilderCustomizer dateConverter() {
        return builder -> {
            TimeZone utc = TimeZone.getTimeZone("UTC");
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
            dateFormat.setTimeZone(utc);
            builder.defaultDateFormat(dateFormat);
            builder.defaultTimeZone(utc);
        };
    }
}
