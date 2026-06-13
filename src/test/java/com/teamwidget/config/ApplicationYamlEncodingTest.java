package com.teamwidget.config;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Properties;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.config.YamlPropertiesFactoryBean;
import org.springframework.core.io.ClassPathResource;

class ApplicationYamlEncodingTest {

    @Test
    void seedStringsAreLoadedFromYamlWithoutMojibake() {
        YamlPropertiesFactoryBean factoryBean = new YamlPropertiesFactoryBean();
        factoryBean.setResources(new ClassPathResource("application.yml"));

        Properties properties = factoryBean.getObject();

        assertThat(properties).isNotNull();
        assertThat(properties.getProperty("app.seed.product-name")).isEqualTo("Демо виджета");
        assertThat(properties.getProperty("app.seed.request-title")).isEqualTo("Демонстрационный запрос команды");
        assertThat(properties.getProperty("app.seed.product-stage")).isEqualTo("MVP / пилот");
    }
}
