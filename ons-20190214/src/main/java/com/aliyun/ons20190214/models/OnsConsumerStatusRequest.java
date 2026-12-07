// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ons20190214.models;

import com.aliyun.tea.*;

public class OnsConsumerStatusRequest extends TeaModel {
    /**
     * <p>Specifies whether to query detailed information. Valid values:</p>
     * <ul>
     * <li><p><strong>true</strong>: Queries detailed information. You can obtain the <strong>ConsumerConnectionInfoList</strong> and <strong>DetailInTopicList</strong> response parameters.</p>
     * </li>
     * <li><p><strong>false</strong>: Does not query detailed information. The <strong>ConsumerConnectionInfoList</strong> and <strong>DetailInTopicList</strong> response parameters are empty. This is the default value.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Detail")
    public Boolean detail;

    /**
     * <p>The ID of the consumer group to query.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>GID_test_group_id</p>
     */
    @NameInMap("GroupId")
    public String groupId;

    /**
     * <p>The instance ID corresponding to the group ID to query.</p>
     * 
     * <strong>example:</strong>
     * <p>MQ_INST_111111111111_DOxxxxxx</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>Specifies whether to print Jstack information. Valid values:</p>
     * <ul>
     * <li><p><strong>true</strong>: Prints Jstack information. You can obtain the stack information from the <strong>Jstack</strong> response parameter.</p>
     * <blockquote>
     * <p>To print Jstack information, make sure that the <strong>Detail</strong> request parameter is set to <strong>true</strong>.</p>
     * </blockquote>
     * </li>
     * <li><p><strong>false</strong>: Does not print Jstack information. The <strong>Jstack</strong> response parameter is empty. This is the default value.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("NeedJstack")
    public Boolean needJstack;

    public static OnsConsumerStatusRequest build(java.util.Map<String, ?> map) throws Exception {
        OnsConsumerStatusRequest self = new OnsConsumerStatusRequest();
        return TeaModel.build(map, self);
    }

    public OnsConsumerStatusRequest setDetail(Boolean detail) {
        this.detail = detail;
        return this;
    }
    public Boolean getDetail() {
        return this.detail;
    }

    public OnsConsumerStatusRequest setGroupId(String groupId) {
        this.groupId = groupId;
        return this;
    }
    public String getGroupId() {
        return this.groupId;
    }

    public OnsConsumerStatusRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public OnsConsumerStatusRequest setNeedJstack(Boolean needJstack) {
        this.needJstack = needJstack;
        return this;
    }
    public Boolean getNeedJstack() {
        return this.needJstack;
    }

}
