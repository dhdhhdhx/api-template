package top.zyp.api.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Knife4j 配置
 *
 * @author mqxu
 */
@Configuration
public class Knife4jConfig {

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API Template 接口文档")
                        .description("Spring Boot API 项目脚手架接口文档")
                        .version("1.0.0")
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://www.apache.org/licenses/LICENSE-2.0")));
    }

    @Bean
    public GroupedOpenApi authApi() {
        String[] paths = {"/**"};
        String[] packagedToMatch = {"top.zyp.api.module.auth"};
        return GroupedOpenApi.builder()
                .group("1")
                .displayName("Auth API")
                .pathsToMatch(paths)
                .packagesToScan(packagedToMatch).build();
    }

    @Bean
    public GroupedOpenApi userApi() {
        String[] paths = {"/**"};
        String[] packagedToMatch = {"top.zyp.api.module.user"};
        return GroupedOpenApi.builder()
                .group("2")
                .displayName("User API")
                .pathsToMatch(paths)
                .packagesToScan(packagedToMatch).build();
    }
}