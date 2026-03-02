package io.sermant.mq.grayscale.kafka.interceptor;

import io.sermant.core.config.ConfigManager;
import io.sermant.core.plugin.agent.entity.ExecuteContext;
import io.sermant.core.plugin.agent.interceptor.AbstractInterceptor;
import io.sermant.core.plugin.config.ServiceMeta;

import java.util.Map;

public class KafkaProducerInterceptor extends AbstractInterceptor {
    @Override
    public ExecuteContext before(ExecuteContext context) throws Exception {
        Object argument = context.getArguments()[0];
        if (!(argument instanceof String)) {
            return context;
        }
        ServiceMeta serviceMeta = ConfigManager.getConfig(ServiceMeta.class);
        Map<String, String> parameters = serviceMeta.getParameters();
        if (parameters != null && !"base".equals(parameters.getOrDefault("cas_lane_tag", "base"))) {
            String topic = (String) argument;
            context.getArguments()[0] = topic + "-" + parameters.get("cas_lane_tag");
        }
        return context;
    }

    @Override
    public ExecuteContext after(ExecuteContext context) throws Exception {
        return context;
    }
}
