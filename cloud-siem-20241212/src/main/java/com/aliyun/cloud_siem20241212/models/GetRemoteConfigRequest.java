// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloud_siem20241212.models;

import com.aliyun.tea.*;

public class GetRemoteConfigRequest extends TeaModel {
    /**
     * <p>The language of the response message. Set the value to zh for Chinese or en for English. Explicitly specifying this parameter is recommended.</p>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The region where the data management center of Cloud Threat Detection and Response (CTDR) is located. Use cn-hangzhou for the Chinese mainland and ap-southeast-1 for regions outside the Chinese mainland.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The resource query conditions in the format of a JSON object string. When querying oss_buckets, use regionId to specify the OSS region. This parameter can be omitted when querying oss_regions. When querying kafka_topics or s3_buckets, use secretId to specify the ID of the configured credential.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;regionId&quot;:&quot;cn-hangzhou&quot;}</p>
     */
    @NameInMap("RemoteConfigParameter")
    public String remoteConfigParameter;

    /**
     * <p>The type of resource to query. For example, set the value to oss_regions to query OSS regions, oss_buckets to query OSS buckets, kafka_topics to query Kafka topics, or s3_buckets to query Amazon S3 buckets.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>oss_buckets</p>
     */
    @NameInMap("RemoteConfigType")
    public String remoteConfigType;

    /**
     * <p>The UID of the member account specified when the administrator switches to the member account view.</p>
     * 
     * <strong>example:</strong>
     * <p>113091674488****</p>
     */
    @NameInMap("RoleFor")
    public Long roleFor;

    public static GetRemoteConfigRequest build(java.util.Map<String, ?> map) throws Exception {
        GetRemoteConfigRequest self = new GetRemoteConfigRequest();
        return TeaModel.build(map, self);
    }

    public GetRemoteConfigRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public GetRemoteConfigRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public GetRemoteConfigRequest setRemoteConfigParameter(String remoteConfigParameter) {
        this.remoteConfigParameter = remoteConfigParameter;
        return this;
    }
    public String getRemoteConfigParameter() {
        return this.remoteConfigParameter;
    }

    public GetRemoteConfigRequest setRemoteConfigType(String remoteConfigType) {
        this.remoteConfigType = remoteConfigType;
        return this;
    }
    public String getRemoteConfigType() {
        return this.remoteConfigType;
    }

    public GetRemoteConfigRequest setRoleFor(Long roleFor) {
        this.roleFor = roleFor;
        return this;
    }
    public Long getRoleFor() {
        return this.roleFor;
    }

}
