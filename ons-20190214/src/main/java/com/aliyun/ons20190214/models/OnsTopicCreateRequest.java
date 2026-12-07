// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ons20190214.models;

import com.aliyun.tea.*;

public class OnsTopicCreateRequest extends TeaModel {
    /**
     * <p>The ID of the instance where the topic resides.</p>
     * 
     * <strong>example:</strong>
     * <p>MQ_INST_188077086902****_BXSuW61e</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The message type. Valid values:</p>
     * <ul>
     * <li><p><strong>0</strong>: Normal message</p>
     * </li>
     * <li><p><strong>1</strong>: Partitionally ordered message</p>
     * </li>
     * <li><p><strong>4</strong>: Transactional message</p>
     * </li>
     * <li><p><strong>5</strong>: Scheduled and delayed message</p>
     * </li>
     * </ul>
     * <p>For more information, see <a href="https://help.aliyun.com/document_detail/155952.html">Message types</a>.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("MessageType")
    public Integer messageType;

    /**
     * <p>The description of the topic.</p>
     * 
     * <strong>example:</strong>
     * <p>测试</p>
     */
    @NameInMap("Remark")
    public String remark;

    /**
     * <p>The name of the topic to create. The name must meet the following requirements:</p>
     * <ul>
     * <li><p>The name must be 3 to 64 characters long. It can contain only letters, digits, hyphens (-), and underscores (_).</p>
     * </li>
     * <li><p>The name cannot start with CID or GID. These prefixes are reserved for group IDs.</p>
     * </li>
     * <li><p>If the instance has a namespace, the topic name must be unique within the instance. The name cannot match an existing topic name or group ID in the same instance. However, topic names can be reused across different instances. For example, a topic in instance A can have the same name as a topic in instance B.</p>
     * </li>
     * <li><p>If the instance does not have a namespace, the topic name must be globally unique across all instances and regions. The name cannot match any existing topic name or group ID.</p>
     * </li>
     * </ul>
     * <blockquote>
     * <p>To check if an instance has a namespace, go to the <strong>Instance Details</strong> page in the ApsaraMQ for RocketMQ console. The information is in the <strong>Basic Information</strong> section.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>test</p>
     */
    @NameInMap("Topic")
    public String topic;

    public static OnsTopicCreateRequest build(java.util.Map<String, ?> map) throws Exception {
        OnsTopicCreateRequest self = new OnsTopicCreateRequest();
        return TeaModel.build(map, self);
    }

    public OnsTopicCreateRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public OnsTopicCreateRequest setMessageType(Integer messageType) {
        this.messageType = messageType;
        return this;
    }
    public Integer getMessageType() {
        return this.messageType;
    }

    public OnsTopicCreateRequest setRemark(String remark) {
        this.remark = remark;
        return this;
    }
    public String getRemark() {
        return this.remark;
    }

    public OnsTopicCreateRequest setTopic(String topic) {
        this.topic = topic;
        return this;
    }
    public String getTopic() {
        return this.topic;
    }

}
