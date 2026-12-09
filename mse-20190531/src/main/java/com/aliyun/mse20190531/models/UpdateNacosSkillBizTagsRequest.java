// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.mse20190531.models;

import com.aliyun.tea.*;

public class UpdateNacosSkillBizTagsRequest extends TeaModel {
    /**
     * <p>The JSON array string of business tags.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;cs&quot;,&quot;qa&quot;,&quot;support&quot;]</p>
     */
    @NameInMap("BizTags")
    public String bizTags;

    /**
     * <p>The ID of the Nacos instance.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>mse-cn-0d9example</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The namespace ID of the destination Nacos instance. Explicitly pass public for the default namespace.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>550e8400-e29b-41d4-a716-446655440000</p>
     */
    @NameInMap("NamespaceId")
    public String namespaceId;

    /**
     * <p>The name of the skill.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>customer-service-skill</p>
     */
    @NameInMap("SkillName")
    public String skillName;

    public static UpdateNacosSkillBizTagsRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateNacosSkillBizTagsRequest self = new UpdateNacosSkillBizTagsRequest();
        return TeaModel.build(map, self);
    }

    public UpdateNacosSkillBizTagsRequest setBizTags(String bizTags) {
        this.bizTags = bizTags;
        return this;
    }
    public String getBizTags() {
        return this.bizTags;
    }

    public UpdateNacosSkillBizTagsRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public UpdateNacosSkillBizTagsRequest setNamespaceId(String namespaceId) {
        this.namespaceId = namespaceId;
        return this;
    }
    public String getNamespaceId() {
        return this.namespaceId;
    }

    public UpdateNacosSkillBizTagsRequest setSkillName(String skillName) {
        this.skillName = skillName;
        return this;
    }
    public String getSkillName() {
        return this.skillName;
    }

}
