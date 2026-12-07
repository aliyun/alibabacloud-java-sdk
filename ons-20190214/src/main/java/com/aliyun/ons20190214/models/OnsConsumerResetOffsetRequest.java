// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ons20190214.models;

import com.aliyun.tea.*;

public class OnsConsumerResetOffsetRequest extends TeaModel {
    /**
     * <p>The ID of the consumer group.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>GID_test_consumer_id</p>
     */
    @NameInMap("GroupId")
    public String groupId;

    /**
     * <p>The ID of the instance to which the group ID to be queried belongs.</p>
     * 
     * <strong>example:</strong>
     * <p>MQ_INST_111111111111_DOxxxxxx</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The timestamp to which the consumption offset is reset. This parameter takes effect only when <strong>Type</strong> is set to <strong>1</strong>. Unit: milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1591153871000</p>
     */
    @NameInMap("ResetTimestamp")
    public Long resetTimestamp;

    /**
     * <p>The topic for which the consumption offset is reset.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>test-mq-topic</p>
     */
    @NameInMap("Topic")
    public String topic;

    /**
     * <p>The message clearing type. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: clears all messages. When the consumer group consumes messages under this topic, it skips all currently accumulated (unconsumed) messages and starts consuming from the latest message sent after this point.</li>
     * </ul>
     * <p> This clearing method is invalid for messages for which the program returns &quot;reconsumeLater&quot;, that is, messages that go through the retry process.</p>
     * <ul>
     * <li><strong>1</strong>: clears messages to a specified time. Specify a point in time. Only messages sent after this point in time are consumed.</li>
     * </ul>
     * <p> The start and end times in the optional time range are respectively the production time of the earliest and latest messages stored in the topic. You cannot select a point in time beyond the optional time range.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("Type")
    public Integer type;

    public static OnsConsumerResetOffsetRequest build(java.util.Map<String, ?> map) throws Exception {
        OnsConsumerResetOffsetRequest self = new OnsConsumerResetOffsetRequest();
        return TeaModel.build(map, self);
    }

    public OnsConsumerResetOffsetRequest setGroupId(String groupId) {
        this.groupId = groupId;
        return this;
    }
    public String getGroupId() {
        return this.groupId;
    }

    public OnsConsumerResetOffsetRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public OnsConsumerResetOffsetRequest setResetTimestamp(Long resetTimestamp) {
        this.resetTimestamp = resetTimestamp;
        return this;
    }
    public Long getResetTimestamp() {
        return this.resetTimestamp;
    }

    public OnsConsumerResetOffsetRequest setTopic(String topic) {
        this.topic = topic;
        return this;
    }
    public String getTopic() {
        return this.topic;
    }

    public OnsConsumerResetOffsetRequest setType(Integer type) {
        this.type = type;
        return this;
    }
    public Integer getType() {
        return this.type;
    }

}
