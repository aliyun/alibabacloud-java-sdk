// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class CreateLogStoreRequest extends TeaModel {
    /**
     * <p>Specifies whether to record the <strong>public IP address</strong> and <strong>log receiving time</strong>. Default value: false.</p>
     * <ul>
     * <li>true: enables the feature to record the public IP address and log receiving time. After this feature is enabled, Simple Log Service automatically adds the public IP address of the device from which the logs originate and the time when the logs arrive at the server to the tag field of the logs.</li>
     * <li>false: disables the feature to record the public IP address and log receiving time.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("appendMeta")
    public Boolean appendMeta;

    /**
     * <p>Specifies whether to enable automatic sharding. After this feature is enabled, if the log write traffic continuously exceeds the limit, automatic sharding is triggered to improve the write capacity. When you enable automatic sharding, you must configure the maxSplitShard parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("autoSplit")
    public Boolean autoSplit;

    /**
     * <p>Specifies whether to enable log modification and deletion.</p>
     */
    @NameInMap("enableModify")
    public Boolean enableModify;

    /**
     * <p>Specifies whether to enable the WebTracking feature. Default value: false. You can use the WebTracking feature to collect and analyze user behavior data in browsers or mini programs, such as page views, purchase records, and time on site.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("enable_tracking")
    public Boolean enableTracking;

    /**
     * <p>The encryption configuration structure, which includes the enable, encrypt_type, and user_cmk_info parameters. For more information, see <a href="https://help.aliyun.com/document_detail/409461.html">EncryptConf</a>.</p>
     * <p>Example 1 (Enable default encryption configuration):</p>
     * <pre><code>{
     *     &quot;enable&quot;: true,
     *     &quot;encrypt_conf&quot;: &quot;default&quot;
     * }
     * </code></pre>
     * <p>Example 2 (Enable BYOK encryption):</p>
     * <pre><code>{
     *     &quot;enable&quot;: true,
     *     &quot;encrypt_conf&quot;: &quot;default&quot;,
     *     &quot;user_cmk_info&quot;: {
     *         &quot;cmk_key_id&quot;: &quot;xxxxx&quot;,
     *         &quot;arn&quot;: &quot;acs:ram::112340000000:role/rolename&quot;,
     *         &quot;region&quot;: &quot;cn-hangzhou&quot;
     *     }
     * }
     * </code></pre>
     */
    @NameInMap("encrypt_conf")
    public EncryptConf encryptConf;

    /**
     * <p>The retention period of data in the hot tier of the Logstore. Unit: days. Minimum value: 7. The maximum value cannot exceed the value of the ttl parameter. By default, all data is stored in the hot tier within the ttl period.</p>
     * <p>When the storage time of data exceeds the configured hot data retention period, the data is transitioned to the infrequent access (IA) tier. When you enable the IA tier, the hot data retention period must be at least 7 days. For more information, see <a href="https://help.aliyun.com/document_detail/308645.html">Intelligent tiering</a>.</p>
     * <p>Examples:</p>
     * <ul>
     * <li>Scenario 1 (Enable only the hot tier for 30 days): <code>{&quot;ttl&quot;: 30}</code> or <code>{&quot;ttl&quot;: 30, &quot;hot_ttl&quot;: 30}</code></li>
     * <li>Scenario 2 (Enable the hot tier for 7 days and the IA tier for 23 days): <code>{&quot;ttl&quot;: 30, &quot;hot_ttl&quot;: 7}</code></li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>60</p>
     */
    @NameInMap("hot_ttl")
    public Integer hotTtl;

    /**
     * <p>The IA tier. No minimum retention period is required, but data must be retained for at least 30 days before being transitioned to the archive tier.</p>
     * <p>When the log retention period is greater than the sum of the hot tier retention period and the IA tier retention period, the remaining retention period is applied to the archive tier.</p>
     * <p>Examples:</p>
     * <ul>
     * <li>Scenario 1 (Enable the hot tier for 7 days and the IA tier for 23 days): <code>{&quot;ttl&quot;: 30, &quot;hot_ttl&quot;: 7}</code></li>
     * <li>Scenario 2 (Enable the hot tier for 7 days, the IA tier for 30 days, and the archive tier for 60 days): <code>{&quot;ttl&quot;: 97, &quot;hot_ttl&quot;: 7, &quot;infrequentAccessTTL&quot;: 30}</code></li>
     * <li>Scenario 3 (Enable the hot tier for 60 days, the IA tier for 0 days, and the archive tier for 60 days): <code>{&quot;ttl&quot;: 120, &quot;hot_ttl&quot;: 60, &quot;infrequentAccessTTL&quot;: 0}</code></li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>30</p>
     */
    @NameInMap("infrequentAccessTTL")
    public Integer infrequentAccessTTL;

    /**
     * <p>The name of the Logstore. The name must meet the following rules:</p>
     * <ul>
     * <li>The Logstore name must be unique within the same project.</li>
     * <li>The name can contain only lowercase letters, digits, hyphens (-), and underscores (_).</li>
     * <li>The name must start and end with a lowercase letter or a digit.</li>
     * <li>The name must be 2 to 63 characters in length.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>my-logstore</p>
     */
    @NameInMap("logstoreName")
    public String logstoreName;

    /**
     * <p>The maximum number of shards for automatic sharding. Minimum value: 1. Maximum value: 256.</p>
     * <blockquote>
     * <p>This parameter is required when the autoSplit parameter is set to true.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>64</p>
     */
    @NameInMap("maxSplitShard")
    public Integer maxSplitShard;

    /**
     * <p>Simple Log Service provides two types of Logstores: Standard and Query.</p>
     * <ul>
     * <li><strong>standard</strong>: supports the all-in-one data analytics feature of Simple Log Service. It is suitable for scenarios such as real-time monitoring, interactive analysis, and building a complete observability system.</li>
     * <li><strong>query</strong>: supports high-performance queries. The index traffic fee is about half of that of the Standard type, but SQL analysis is not supported. It is suitable for scenarios with large data volumes, long storage periods (weeks or months), and no log analysis requirements.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>standard</p>
     */
    @NameInMap("mode")
    public String mode;

    /**
     * <p>The ID of the write processor.</p>
     * 
     * <strong>example:</strong>
     * <p>processor-nginx-parser-001</p>
     */
    @NameInMap("processorId")
    public String processorId;

    /**
     * <p>The ID of the resource group. After you specify this parameter, the Logstore is associated with the resource group.</p>
     * 
     * <strong>example:</strong>
     * <p>rg-xxxxxxxx</p>
     */
    @NameInMap("resourceGroupId")
    public String resourceGroupId;

    /**
     * <p>The number of shards.</p>
     * <blockquote>
     * <p>This operation does not support updating the number of shards. You can modify the number of shards only by calling the SplitShard or MergeShards operation.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("shardCount")
    public Integer shardCount;

    /**
     * <p>The hash write configuration. When data is written, logs are routed to shards based on the configured hash policy. Before configuration, ensure that the hash ranges of the shards are even. This may affect the write capacity, so configure it with caution.</p>
     */
    @NameInMap("shardingPolicy")
    public ShardingPolicy shardingPolicy;

    /**
     * <p>The observable data type. Default value: log data. Valid values:</p>
     * <ul>
     * <li><strong>None</strong>: log data. This is the default value.</li>
     * <li><strong>Metrics</strong>: time series data.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>None</p>
     */
    @NameInMap("telemetryType")
    public String telemetryType;

    /**
     * <p>The data retention period. Unit: days. Valid values: 1 to 3650. A value of 3650 indicates permanent retention.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("ttl")
    public Integer ttl;

    public static CreateLogStoreRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateLogStoreRequest self = new CreateLogStoreRequest();
        return TeaModel.build(map, self);
    }

    public CreateLogStoreRequest setAppendMeta(Boolean appendMeta) {
        this.appendMeta = appendMeta;
        return this;
    }
    public Boolean getAppendMeta() {
        return this.appendMeta;
    }

    public CreateLogStoreRequest setAutoSplit(Boolean autoSplit) {
        this.autoSplit = autoSplit;
        return this;
    }
    public Boolean getAutoSplit() {
        return this.autoSplit;
    }

    public CreateLogStoreRequest setEnableModify(Boolean enableModify) {
        this.enableModify = enableModify;
        return this;
    }
    public Boolean getEnableModify() {
        return this.enableModify;
    }

    public CreateLogStoreRequest setEnableTracking(Boolean enableTracking) {
        this.enableTracking = enableTracking;
        return this;
    }
    public Boolean getEnableTracking() {
        return this.enableTracking;
    }

    public CreateLogStoreRequest setEncryptConf(EncryptConf encryptConf) {
        this.encryptConf = encryptConf;
        return this;
    }
    public EncryptConf getEncryptConf() {
        return this.encryptConf;
    }

    public CreateLogStoreRequest setHotTtl(Integer hotTtl) {
        this.hotTtl = hotTtl;
        return this;
    }
    public Integer getHotTtl() {
        return this.hotTtl;
    }

    public CreateLogStoreRequest setInfrequentAccessTTL(Integer infrequentAccessTTL) {
        this.infrequentAccessTTL = infrequentAccessTTL;
        return this;
    }
    public Integer getInfrequentAccessTTL() {
        return this.infrequentAccessTTL;
    }

    public CreateLogStoreRequest setLogstoreName(String logstoreName) {
        this.logstoreName = logstoreName;
        return this;
    }
    public String getLogstoreName() {
        return this.logstoreName;
    }

    public CreateLogStoreRequest setMaxSplitShard(Integer maxSplitShard) {
        this.maxSplitShard = maxSplitShard;
        return this;
    }
    public Integer getMaxSplitShard() {
        return this.maxSplitShard;
    }

    public CreateLogStoreRequest setMode(String mode) {
        this.mode = mode;
        return this;
    }
    public String getMode() {
        return this.mode;
    }

    public CreateLogStoreRequest setProcessorId(String processorId) {
        this.processorId = processorId;
        return this;
    }
    public String getProcessorId() {
        return this.processorId;
    }

    public CreateLogStoreRequest setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public CreateLogStoreRequest setShardCount(Integer shardCount) {
        this.shardCount = shardCount;
        return this;
    }
    public Integer getShardCount() {
        return this.shardCount;
    }

    public CreateLogStoreRequest setShardingPolicy(ShardingPolicy shardingPolicy) {
        this.shardingPolicy = shardingPolicy;
        return this;
    }
    public ShardingPolicy getShardingPolicy() {
        return this.shardingPolicy;
    }

    public CreateLogStoreRequest setTelemetryType(String telemetryType) {
        this.telemetryType = telemetryType;
        return this;
    }
    public String getTelemetryType() {
        return this.telemetryType;
    }

    public CreateLogStoreRequest setTtl(Integer ttl) {
        this.ttl = ttl;
        return this;
    }
    public Integer getTtl() {
        return this.ttl;
    }

}
