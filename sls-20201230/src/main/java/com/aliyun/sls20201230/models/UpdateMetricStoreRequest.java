// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class UpdateMetricStoreRequest extends TeaModel {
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
    public UpdateMetricStoreRequestEncryptConf encryptConf;

    /**
     * <p>Data retention period of data in the hot tier of the Logstore. Unit: days. Valid values: 7 to 3000. The minimum retention period is 7 days. After data retention period of data in the hot tier expires, the data is moved to the infrequent access (IA) tier. For more information, see <a href="https://help.aliyun.com/document_detail/308645.html">Intelligent tiering</a>.</p>
     * 
     * <strong>example:</strong>
     * <p>60</p>
     */
    @NameInMap("hot_ttl")
    public Integer hotTtl;

    /**
     * <p>The retention period of data in the infrequent access (IA) tier. Unit: days. No minimum retention period is required. Data is moved to the archive tier after it is stored in the IA tier for at least 30 days.</p>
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
     * <p>The type of the Metricstore.</p>
     * 
     * <strong>example:</strong>
     * <p>standard</p>
     */
    @NameInMap("mode")
    public String mode;

    /**
     * <p>The hash write configuration.</p>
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

    public static UpdateMetricStoreRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateMetricStoreRequest self = new UpdateMetricStoreRequest();
        return TeaModel.build(map, self);
    }

    public UpdateMetricStoreRequest setAppendMeta(Boolean appendMeta) {
        this.appendMeta = appendMeta;
        return this;
    }
    public Boolean getAppendMeta() {
        return this.appendMeta;
    }

    public UpdateMetricStoreRequest setAutoSplit(Boolean autoSplit) {
        this.autoSplit = autoSplit;
        return this;
    }
    public Boolean getAutoSplit() {
        return this.autoSplit;
    }

    public UpdateMetricStoreRequest setEncryptConf(UpdateMetricStoreRequestEncryptConf encryptConf) {
        this.encryptConf = encryptConf;
        return this;
    }
    public UpdateMetricStoreRequestEncryptConf getEncryptConf() {
        return this.encryptConf;
    }

    public UpdateMetricStoreRequest setHotTtl(Integer hotTtl) {
        this.hotTtl = hotTtl;
        return this;
    }
    public Integer getHotTtl() {
        return this.hotTtl;
    }

    public UpdateMetricStoreRequest setInfrequentAccessTTL(Integer infrequentAccessTTL) {
        this.infrequentAccessTTL = infrequentAccessTTL;
        return this;
    }
    public Integer getInfrequentAccessTTL() {
        return this.infrequentAccessTTL;
    }

    public UpdateMetricStoreRequest setMaxSplitShard(Integer maxSplitShard) {
        this.maxSplitShard = maxSplitShard;
        return this;
    }
    public Integer getMaxSplitShard() {
        return this.maxSplitShard;
    }

    public UpdateMetricStoreRequest setMode(String mode) {
        this.mode = mode;
        return this;
    }
    public String getMode() {
        return this.mode;
    }

    public UpdateMetricStoreRequest setShardingPolicy(ShardingPolicy shardingPolicy) {
        this.shardingPolicy = shardingPolicy;
        return this;
    }
    public ShardingPolicy getShardingPolicy() {
        return this.shardingPolicy;
    }

    public UpdateMetricStoreRequest setTtl(Integer ttl) {
        this.ttl = ttl;
        return this;
    }
    public Integer getTtl() {
        return this.ttl;
    }

    public static class UpdateMetricStoreRequestEncryptConfUserCmkInfo extends TeaModel {
        /**
         * <p>The ARN of the RAM role.</p>
         * 
         * <strong>example:</strong>
         * <p>acs:ram::13234:role/logsource</p>
         */
        @NameInMap("arn")
        public String arn;

        /**
         * <p>The key ID of the customer master key (CMK).</p>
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

        public static UpdateMetricStoreRequestEncryptConfUserCmkInfo build(java.util.Map<String, ?> map) throws Exception {
            UpdateMetricStoreRequestEncryptConfUserCmkInfo self = new UpdateMetricStoreRequestEncryptConfUserCmkInfo();
            return TeaModel.build(map, self);
        }

        public UpdateMetricStoreRequestEncryptConfUserCmkInfo setArn(String arn) {
            this.arn = arn;
            return this;
        }
        public String getArn() {
            return this.arn;
        }

        public UpdateMetricStoreRequestEncryptConfUserCmkInfo setCmkKeyId(String cmkKeyId) {
            this.cmkKeyId = cmkKeyId;
            return this;
        }
        public String getCmkKeyId() {
            return this.cmkKeyId;
        }

        public UpdateMetricStoreRequestEncryptConfUserCmkInfo setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

    }

    public static class UpdateMetricStoreRequestEncryptConf extends TeaModel {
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
        public UpdateMetricStoreRequestEncryptConfUserCmkInfo userCmkInfo;

        public static UpdateMetricStoreRequestEncryptConf build(java.util.Map<String, ?> map) throws Exception {
            UpdateMetricStoreRequestEncryptConf self = new UpdateMetricStoreRequestEncryptConf();
            return TeaModel.build(map, self);
        }

        public UpdateMetricStoreRequestEncryptConf setEnable(Boolean enable) {
            this.enable = enable;
            return this;
        }
        public Boolean getEnable() {
            return this.enable;
        }

        public UpdateMetricStoreRequestEncryptConf setEncryptType(String encryptType) {
            this.encryptType = encryptType;
            return this;
        }
        public String getEncryptType() {
            return this.encryptType;
        }

        public UpdateMetricStoreRequestEncryptConf setUserCmkInfo(UpdateMetricStoreRequestEncryptConfUserCmkInfo userCmkInfo) {
            this.userCmkInfo = userCmkInfo;
            return this;
        }
        public UpdateMetricStoreRequestEncryptConfUserCmkInfo getUserCmkInfo() {
            return this.userCmkInfo;
        }

    }

}
