// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class CreateMetricStoreRequest extends TeaModel {
    /**
     * <p>Specifies whether to record public IP addresses. Default value: false.</p>
     * <ul>
     * <li>true: Records public IP addresses.</li>
     * <li>false: Does not record public IP addresses.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("appendMeta")
    public Boolean appendMeta;

    /**
     * <p>Specifies whether to enable automatic sharding.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("autoSplit")
    public Boolean autoSplit;

    /**
     * <p>The data encryption configuration.</p>
     * 
     * <strong>example:</strong>
     * <p>{
     *     &quot;enable&quot;: &quot;true&quot;,
     *     &quot;encryptType&quot;: &quot;default&quot;,
     *     &quot;userCmkInfo&quot;: {
     *         &quot;cmkKeyId&quot;: &quot;f5136b95-2420-ab31-xxxxxxxxx&quot;,
     *         &quot;arn&quot;: &quot;acs:ram::13234:role/logsource&quot;,
     *         &quot;regionId&quot;: &quot;cn-hangzhou&quot;
     *     }
     * }</p>
     */
    @NameInMap("encryptConf")
    public CreateMetricStoreRequestEncryptConf encryptConf;

    /**
     * <p>The retention period of data in the hot tier of the Logstore. Unit: days. Minimum value: 7. The value cannot exceed the value of ttl. A value of -1 indicates that all data is stored in the hot tier within the ttl retention period.</p>
     * <p>When the storage duration of data exceeds the configured retention period of the hot tier, the data is transferred to the infrequent access (IA) tier. For more information, see <a href="https://help.aliyun.com/document_detail/308645.html">Intelligent tiering</a>.</p>
     * 
     * <strong>example:</strong>
     * <p>60</p>
     */
    @NameInMap("hot_ttl")
    public Integer hotTtl;

    /**
     * <p>The retention period of data in the infrequent access (IA) tier. No minimum retention period is required, but data must be retained for at least 30 days before it is transferred to the archive tier.</p>
     * 
     * <strong>example:</strong>
     * <p>30</p>
     */
    @NameInMap("infrequentAccessTTL")
    public Integer infrequentAccessTTL;

    /**
     * <p>The maximum number of shards for automatic sharding. This parameter takes effect only when autoSplit is set to true.</p>
     * 
     * <strong>example:</strong>
     * <p>64</p>
     */
    @NameInMap("maxSplitShard")
    public Integer maxSplitShard;

    /**
     * <p>The metric type of the Metricstore. Only prometheus is supported. Default value: prometheus.</p>
     * 
     * <strong>example:</strong>
     * <p>prometheus</p>
     */
    @NameInMap("metricType")
    public String metricType;

    /**
     * <p>The type of the Metricstore. Only standard is supported. Default value: standard.</p>
     * 
     * <strong>example:</strong>
     * <p>standard</p>
     */
    @NameInMap("mode")
    public String mode;

    /**
     * <p>The name of the Metricstore to create.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>my_metric_store</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>The number of <a href="https://help.aliyun.com/document_detail/28976.html">shards</a> in the Metricstore.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("shardCount")
    public Integer shardCount;

    /**
     * <p>The hash-based write configuration.</p>
     */
    @NameInMap("shardingPolicy")
    public ShardingPolicy shardingPolicy;

    /**
     * <p>The data retention period of the Metricstore. Unit: days.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>7</p>
     */
    @NameInMap("ttl")
    public Integer ttl;

    public static CreateMetricStoreRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateMetricStoreRequest self = new CreateMetricStoreRequest();
        return TeaModel.build(map, self);
    }

    public CreateMetricStoreRequest setAppendMeta(Boolean appendMeta) {
        this.appendMeta = appendMeta;
        return this;
    }
    public Boolean getAppendMeta() {
        return this.appendMeta;
    }

    public CreateMetricStoreRequest setAutoSplit(Boolean autoSplit) {
        this.autoSplit = autoSplit;
        return this;
    }
    public Boolean getAutoSplit() {
        return this.autoSplit;
    }

    public CreateMetricStoreRequest setEncryptConf(CreateMetricStoreRequestEncryptConf encryptConf) {
        this.encryptConf = encryptConf;
        return this;
    }
    public CreateMetricStoreRequestEncryptConf getEncryptConf() {
        return this.encryptConf;
    }

    public CreateMetricStoreRequest setHotTtl(Integer hotTtl) {
        this.hotTtl = hotTtl;
        return this;
    }
    public Integer getHotTtl() {
        return this.hotTtl;
    }

    public CreateMetricStoreRequest setInfrequentAccessTTL(Integer infrequentAccessTTL) {
        this.infrequentAccessTTL = infrequentAccessTTL;
        return this;
    }
    public Integer getInfrequentAccessTTL() {
        return this.infrequentAccessTTL;
    }

    public CreateMetricStoreRequest setMaxSplitShard(Integer maxSplitShard) {
        this.maxSplitShard = maxSplitShard;
        return this;
    }
    public Integer getMaxSplitShard() {
        return this.maxSplitShard;
    }

    public CreateMetricStoreRequest setMetricType(String metricType) {
        this.metricType = metricType;
        return this;
    }
    public String getMetricType() {
        return this.metricType;
    }

    public CreateMetricStoreRequest setMode(String mode) {
        this.mode = mode;
        return this;
    }
    public String getMode() {
        return this.mode;
    }

    public CreateMetricStoreRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public CreateMetricStoreRequest setShardCount(Integer shardCount) {
        this.shardCount = shardCount;
        return this;
    }
    public Integer getShardCount() {
        return this.shardCount;
    }

    public CreateMetricStoreRequest setShardingPolicy(ShardingPolicy shardingPolicy) {
        this.shardingPolicy = shardingPolicy;
        return this;
    }
    public ShardingPolicy getShardingPolicy() {
        return this.shardingPolicy;
    }

    public CreateMetricStoreRequest setTtl(Integer ttl) {
        this.ttl = ttl;
        return this;
    }
    public Integer getTtl() {
        return this.ttl;
    }

    public static class CreateMetricStoreRequestEncryptConfUserCmkInfo extends TeaModel {
        /**
         * <p>The ARN of the RAM role.</p>
         * 
         * <strong>example:</strong>
         * <p>acs:ram::13234:role/logsource</p>
         */
        @NameInMap("arn")
        public String arn;

        /**
         * <p>The ID of the customer master key (CMK).</p>
         * 
         * <strong>example:</strong>
         * <p>f5136b95-2420-ab31-xxxxxxxxx</p>
         */
        @NameInMap("cmkKeyId")
        public String cmkKeyId;

        /**
         * <p>The region where the customer master key (CMK) resides.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("regionId")
        public String regionId;

        public static CreateMetricStoreRequestEncryptConfUserCmkInfo build(java.util.Map<String, ?> map) throws Exception {
            CreateMetricStoreRequestEncryptConfUserCmkInfo self = new CreateMetricStoreRequestEncryptConfUserCmkInfo();
            return TeaModel.build(map, self);
        }

        public CreateMetricStoreRequestEncryptConfUserCmkInfo setArn(String arn) {
            this.arn = arn;
            return this;
        }
        public String getArn() {
            return this.arn;
        }

        public CreateMetricStoreRequestEncryptConfUserCmkInfo setCmkKeyId(String cmkKeyId) {
            this.cmkKeyId = cmkKeyId;
            return this;
        }
        public String getCmkKeyId() {
            return this.cmkKeyId;
        }

        public CreateMetricStoreRequestEncryptConfUserCmkInfo setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

    }

    public static class CreateMetricStoreRequestEncryptConf extends TeaModel {
        /**
         * <p>Specifies whether to enable data encryption.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("enable")
        public Boolean enable;

        /**
         * <p>The encryption algorithm.</p>
         * 
         * <strong>example:</strong>
         * <p>default</p>
         */
        @NameInMap("encryptType")
        public String encryptType;

        /**
         * <p>The bring your own key (BYOK) configuration. If this parameter is not configured, the service key of Simple Log Service is used.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *     &quot;cmkKeyId&quot;: &quot;f5136b95-2420-ab31-xxxxxxxxx&quot;,
         *     &quot;arn&quot;: &quot;acs:ram::13234:role/logsource&quot;,
         *     &quot;regionId&quot;: &quot;cn-hangzhou&quot;
         * }</p>
         */
        @NameInMap("userCmkInfo")
        public CreateMetricStoreRequestEncryptConfUserCmkInfo userCmkInfo;

        public static CreateMetricStoreRequestEncryptConf build(java.util.Map<String, ?> map) throws Exception {
            CreateMetricStoreRequestEncryptConf self = new CreateMetricStoreRequestEncryptConf();
            return TeaModel.build(map, self);
        }

        public CreateMetricStoreRequestEncryptConf setEnable(Boolean enable) {
            this.enable = enable;
            return this;
        }
        public Boolean getEnable() {
            return this.enable;
        }

        public CreateMetricStoreRequestEncryptConf setEncryptType(String encryptType) {
            this.encryptType = encryptType;
            return this;
        }
        public String getEncryptType() {
            return this.encryptType;
        }

        public CreateMetricStoreRequestEncryptConf setUserCmkInfo(CreateMetricStoreRequestEncryptConfUserCmkInfo userCmkInfo) {
            this.userCmkInfo = userCmkInfo;
            return this;
        }
        public CreateMetricStoreRequestEncryptConfUserCmkInfo getUserCmkInfo() {
            return this.userCmkInfo;
        }

    }

}
