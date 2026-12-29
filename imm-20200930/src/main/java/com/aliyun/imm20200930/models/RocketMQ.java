// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.imm20200930.models;

import com.aliyun.tea.*;

public class RocketMQ extends TeaModel {
    /**
     * <p>The ID of the RocketMQ instance. This parameter is required if you use RocketMQ for message notifications.</p>
     * 
     * <strong>example:</strong>
     * <p>MQ_INST_11111111111_BYcNy2Nc</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The name of the RocketMQ topic. This parameter is required if you use RocketMQ for message notifications.</p>
     * 
     * <strong>example:</strong>
     * <p>topic1</p>
     */
    @NameInMap("TopicName")
    public String topicName;

    public static RocketMQ build(java.util.Map<String, ?> map) throws Exception {
        RocketMQ self = new RocketMQ();
        return TeaModel.build(map, self);
    }

    public RocketMQ setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public RocketMQ setTopicName(String topicName) {
        this.topicName = topicName;
        return this;
    }
    public String getTopicName() {
        return this.topicName;
    }

}
