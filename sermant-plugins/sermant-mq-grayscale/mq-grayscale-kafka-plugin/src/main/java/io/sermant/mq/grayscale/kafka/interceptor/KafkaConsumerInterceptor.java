package io.sermant.mq.grayscale.kafka.interceptor;

import io.sermant.core.config.ConfigManager;
import io.sermant.core.plugin.agent.entity.ExecuteContext;
import io.sermant.core.plugin.agent.interceptor.AbstractInterceptor;
import io.sermant.core.plugin.config.ServiceMeta;

import java.util.Map;

public class KafkaConsumerInterceptor extends AbstractInterceptor {
    @Override
    public ExecuteContext before(ExecuteContext context) throws Exception {
        Object argument = context.getArguments()[0];
        if (!(argument instanceof String[])) {
            return context;
        }

        String[] topics = (String[]) argument;
        if (topics == null || topics.length == 0) {
            return context;
        }

        Map<String, String> parameters = ConfigManager.getConfig(ServiceMeta.class).getParameters();
        String casLaneTag = parameters.get("cas_lane_tag");
        if (parameters == null || "base".equals(parameters.getOrDefault("cas_lane_tag", "base"))) {
            return context;
        }

        for (int i = 0; i < topics.length; i++) {
            if (topics[i].endsWith("-" + casLaneTag)) {
                continue;
            }
            topics[i] = topics[i] + "-" + casLaneTag;
        }
        context.getArguments()[0] = topics;
        return context;
    }

    @Override
    public ExecuteContext after(ExecuteContext context) throws Exception {
        return null;
    }
}
