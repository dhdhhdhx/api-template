package top.zyp.api.infrastructure.wechat;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * 微信配置属性
 *
 * @author mqxu
 */
@Data
@Component
@ConfigurationProperties(prefix = "wechat")
public class WechatProperties {
    /**
     * API URL
     */
    private String url;

    /**
     * App ID
     */
    private String appId;

    /**
     * App Secret
     */
    private String appSecret;
}