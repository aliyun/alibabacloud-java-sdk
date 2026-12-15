// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class GetMetricStoreResponseBody extends TeaModel {
    /**
     * <p>Specifies whether to record the public IP addresses and the time when logs are received.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("appendMeta")
    public Boolean appendMeta;

    /**
     * <p>Specifies whether automatic sharding is enabled.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("autoSplit")
    public Boolean autoSplit;

    /**
     * <p>The time when the Metricstore was created. The value is a UNIX timestamp.</p>
     * 
     * <strong>example:</strong>
     * <p>1698933894</p>
     */
    @NameInMap("createTime")
    public Long createTime;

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
    public GetMetricStoreResponseBodyEncryptConf encryptConf;

    /**
     * <p>The retention period of data in the hot tier. Unit: days.</p>
     * 
     * <strong>example:</strong>
     * <p>60</p>
     */
    @NameInMap("hot_ttl")
    public Integer hotTtl;

    /**
     * <p>The retention period of data in the infrequent access (IA) tier. Unit: days.</p>
     * 
     * <strong>example:</strong>
     * <p>30</p>
     */
    @NameInMap("infrequentAccessTTL")
    public Integer infrequentAccessTTL;

    /**
     * <p>The time when the Metricstore was last updated. The value is a UNIX timestamp.</p>
     * 
     * <strong>example:</strong>
     * <p>1712023974</p>
     */
    @NameInMap("lastModifyTime")
    public Long lastModifyTime;

    /**
     * <p>The maximum number of shards for automatic sharding.</p>
     * 
     * <strong>example:</strong>
     * <p>64</p>
     */
    @NameInMap("maxSplitShard")
    public Integer maxSplitShard;

    /**
     * <p>The type of the Metricstore. Example: prometheus.</p>
     * 
     * <strong>example:</strong>
     * <p>prometheus</p>
     */
    @NameInMap("metricType")
    public String metricType;

    /**
     * <p>The specification type of the Metricstore. Example: standard.</p>
     * 
     * <strong>example:</strong>
     * <p>standard</p>
     */
    @NameInMap("mode")
    public String mode;

    /**
     * <p>The name of the Metricstore.</p>
     * 
     * <strong>example:</strong>
     * <p>my_metric_store</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>The ID of the write processor associated with the Metricstore.</p>
     * 
     * <strong>example:</strong>
     * <p>ingest-processor-1756802123-953901</p>
     */
    @NameInMap("processorId")
    public String processorId;

    /**
     * <p>The number of shards.</p>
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
     * <p>The data retention period. Unit: days.</p>
     * 
     * <strong>example:</strong>
     * <p>7</p>
     */
    @NameInMap("ttl")
    public Integer ttl;

    public static GetMetricStoreResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetMetricStoreResponseBody self = new GetMetricStoreResponseBody();
        return TeaModel.build(map, self);
    }

    public GetMetricStoreResponseBody setAppendMeta(Boolean appendMeta) {
        this.appendMeta = appendMeta;
        return this;
    }
    public Boolean getAppendMeta() {
        return this.appendMeta;
    }

    public GetMetricStoreResponseBody setAutoSplit(Boolean autoSplit) {
        this.autoSplit = autoSplit;
        return this;
    }
    public Boolean getAutoSplit() {
        return this.autoSplit;
    }

    public GetMetricStoreResponseBody setCreateTime(Long createTime) {
        this.createTime = createTime;
        return this;
    }
    public Long getCreateTime() {
        return this.createTime;
    }

    public GetMetricStoreResponseBody setEncryptConf(GetMetricStoreResponseBodyEncryptConf encryptConf) {
        this.encryptConf = encryptConf;
        return this;
    }
    public GetMetricStoreResponseBodyEncryptConf getEncryptConf() {
        return this.encryptConf;
    }

    public GetMetricStoreResponseBody setHotTtl(Integer hotTtl) {
        this.hotTtl = hotTtl;
        return this;
    }
    public Integer getHotTtl() {
        return this.hotTtl;
    }

    public GetMetricStoreResponseBody setInfrequentAccessTTL(Integer infrequentAccessTTL) {
        this.infrequentAccessTTL = infrequentAccessTTL;
        return this;
    }
    public Integer getInfrequentAccessTTL() {
        return this.infrequentAccessTTL;
    }

    public GetMetricStoreResponseBody setLastModifyTime(Long lastModifyTime) {
        this.lastModifyTime = lastModifyTime;
        return this;
    }
    public Long getLastModifyTime() {
        return this.lastModifyTime;
    }

    public GetMetricStoreResponseBody setMaxSplitShard(Integer maxSplitShard) {
        this.maxSplitShard = maxSplitShard;
        return this;
    }
    public Integer getMaxSplitShard() {
        return this.maxSplitShard;
    }

    public GetMetricStoreResponseBody setMetricType(String metricType) {
        this.metricType = metricType;
        return this;
    }
    public String getMetricType() {
        return this.metricType;
    }

    public GetMetricStoreResponseBody setMode(String mode) {
        this.mode = mode;
        return this;
    }
    public String getMode() {
        return this.mode;
    }

    public GetMetricStoreResponseBody setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public GetMetricStoreResponseBody setProcessorId(String processorId) {
        this.processorId = processorId;
        return this;
    }
    public String getProcessorId() {
        return this.processorId;
    }

    public GetMetricStoreResponseBody setShardCount(Integer shardCount) {
        this.shardCount = shardCount;
        return this;
    }
    public Integer getShardCount() {
        return this.shardCount;
    }

    public GetMetricStoreResponseBody setShardingPolicy(ShardingPolicy shardingPolicy) {
        this.shardingPolicy = shardingPolicy;
        return this;
    }
    public ShardingPolicy getShardingPolicy() {
        return this.shardingPolicy;
    }

    public GetMetricStoreResponseBody setTtl(Integer ttl) {
        this.ttl = ttl;
        return this;
    }
    public Integer getTtl() {
        return this.ttl;
    }

    public static class GetMetricStoreResponseBodyEncryptConfUserCmkInfo extends TeaModel {
        /**
         * <p>The ARN of the RAM role.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>acs:ram::13234:role/logsource</p>
         */
        @NameInMap("arn")
        public String arn;

        /**
         * <p>The key ID of the customer master key (CMK).</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>f5136b95-2420-ab31-xxxxxxxxx</p>
         */
        @NameInMap("cmkKeyId")
        public String cmkKeyId;

        /**
         * <p>The region where the customer master key (CMK) resides. This master key is used for encryption.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("regionId")
        public String regionId;

        public static GetMetricStoreResponseBodyEncryptConfUserCmkInfo build(java.util.Map<String, ?> map) throws Exception {
            GetMetricStoreResponseBodyEncryptConfUserCmkInfo self = new GetMetricStoreResponseBodyEncryptConfUserCmkInfo();
            return TeaModel.build(map, self);
        }

        public GetMetricStoreResponseBodyEncryptConfUserCmkInfo setArn(String arn) {
            this.arn = arn;
            return this;
        }
        public String getArn() {
            return this.arn;
        }

        public GetMetricStoreResponseBodyEncryptConfUserCmkInfo setCmkKeyId(String cmkKeyId) {
            this.cmkKeyId = cmkKeyId;
            return this;
        }
        public String getCmkKeyId() {
            return this.cmkKeyId;
        }

        public GetMetricStoreResponseBodyEncryptConfUserCmkInfo setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

    }

    public static class GetMetricStoreResponseBodyEncryptConf extends TeaModel {
        /**
         * <p>Specifies whether data encryption is enabled.</p>
         * <p>This parameter is required.</p>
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
         * <p>The Bring Your Own Key (BYOK) configuration. If this parameter is not configured, the service key of Simple Log Service is used.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *         &quot;cmkKeyId&quot;: &quot;f5136b95-2420-ab31-xxxxxxxxx&quot;,
         *         &quot;arn&quot;: &quot;acs:ram::13234:role/logsource&quot;,
         *         &quot;regionId&quot;: &quot;cn-hangzhou&quot;
         * }</p>
         */
        @NameInMap("userCmkInfo")
        public GetMetricStoreResponseBodyEncryptConfUserCmkInfo userCmkInfo;

        public static GetMetricStoreResponseBodyEncryptConf build(java.util.Map<String, ?> map) throws Exception {
            GetMetricStoreResponseBodyEncryptConf self = new GetMetricStoreResponseBodyEncryptConf();
            return TeaModel.build(map, self);
        }

        public GetMetricStoreResponseBodyEncryptConf setEnable(Boolean enable) {
            this.enable = enable;
            return this;
        }
        public Boolean getEnable() {
            return this.enable;
        }

        public GetMetricStoreResponseBodyEncryptConf setEncryptType(String encryptType) {
            this.encryptType = encryptType;
            return this;
        }
        public String getEncryptType() {
            return this.encryptType;
        }

        public GetMetricStoreResponseBodyEncryptConf setUserCmkInfo(GetMetricStoreResponseBodyEncryptConfUserCmkInfo userCmkInfo) {
            this.userCmkInfo = userCmkInfo;
            return this;
        }
        public GetMetricStoreResponseBodyEncryptConfUserCmkInfo getUserCmkInfo() {
            return this.userCmkInfo;
        }

    }

}
