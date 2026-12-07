// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ons20190214.models;

import com.aliyun.tea.*;

public class OnsConsumerAccumulateRequest extends TeaModel {
    /**
     * <p>Specifies whether to query the details of each topic. Valid values:</p>
     * <ul>
     * <li><p><strong>true</strong>: queries the details and returns the details of the <strong>DetailInTopicList</strong> parameter.</p>
     * </li>
     * <li><p><strong>false</strong>: does not query the details. This is the default value. The <strong>DetailInTopicList</strong> parameter is empty.</p>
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
     * <p>GID_test_consumer_id</p>
     */
    @NameInMap("GroupId")
    public String groupId;

    /**
     * <p>The instance ID.</p>
     * 
     * <strong>example:</strong>
     * <p>MQ_INST_111111111111_DOxxxxxx</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    public static OnsConsumerAccumulateRequest build(java.util.Map<String, ?> map) throws Exception {
        OnsConsumerAccumulateRequest self = new OnsConsumerAccumulateRequest();
        return TeaModel.build(map, self);
    }

    public OnsConsumerAccumulateRequest setDetail(Boolean detail) {
        this.detail = detail;
        return this;
    }
    public Boolean getDetail() {
        return this.detail;
    }

    public OnsConsumerAccumulateRequest setGroupId(String groupId) {
        this.groupId = groupId;
        return this;
    }
    public String getGroupId() {
        return this.groupId;
    }

    public OnsConsumerAccumulateRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

}
