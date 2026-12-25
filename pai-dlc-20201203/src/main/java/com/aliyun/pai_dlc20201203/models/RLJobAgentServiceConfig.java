// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pai_dlc20201203.models;

import com.aliyun.tea.*;

public class RLJobAgentServiceConfig extends TeaModel {
    /**
     * <p>是否为作业开通伴生 AgentService，缺省 false</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Enable")
    public Boolean enable;

    /**
     * <p>Name/Value 环境变量列表，不能覆盖平台保留变量。GetRLJob 对 E2B_API_KEY 和平台指定凭据项的 Value 返回 *，其他值保持不变；不保证所有自定义敏感值均会自动脱敏。</p>
     */
    @NameInMap("Env")
    public java.util.List<RLJobAgentServiceEnvVar> env;

    public static RLJobAgentServiceConfig build(java.util.Map<String, ?> map) throws Exception {
        RLJobAgentServiceConfig self = new RLJobAgentServiceConfig();
        return TeaModel.build(map, self);
    }

    public RLJobAgentServiceConfig setEnable(Boolean enable) {
        this.enable = enable;
        return this;
    }
    public Boolean getEnable() {
        return this.enable;
    }

    public RLJobAgentServiceConfig setEnv(java.util.List<RLJobAgentServiceEnvVar> env) {
        this.env = env;
        return this;
    }
    public java.util.List<RLJobAgentServiceEnvVar> getEnv() {
        return this.env;
    }

}
