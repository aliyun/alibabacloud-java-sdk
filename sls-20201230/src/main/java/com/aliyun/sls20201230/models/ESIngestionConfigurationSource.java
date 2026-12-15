// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class ESIngestionConfigurationSource extends TeaModel {
    /**
     * <p>The service instance URL.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="http://es-cluster.example.com:9200">http://es-cluster.example.com:9200</a></p>
     */
    @NameInMap("BootstrapServers")
    public String bootstrapServers;

    /**
     * <p>The import mode. Valid values: historical and incremental.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>incremental</p>
     */
    @NameInMap("ConnectorMode")
    public String connectorMode;

    /**
     * <p>The end time.</p>
     * 
     * <strong>example:</strong>
     * <p>1742032800000</p>
     */
    @NameInMap("EndTime")
    public Long endTime;

    /**
     * <p>The Elasticsearch index list.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>my_application_logs</p>
     */
    @NameInMap("Index")
    public String index;

    /**
     * <p>The maximum data delay in seconds.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>300</p>
     */
    @NameInMap("MaxDataDelaySec")
    public Long maxDataDelaySec;

    /**
     * <p>The interval for checking new data, in seconds.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>3600</p>
     */
    @NameInMap("MinFragRangeSec")
    public Long minFragRangeSec;

    /**
     * <p>The Elasticsearch password.</p>
     * 
     * <strong>example:</strong>
     * <p>Password</p>
     */
    @NameInMap("Password")
    public String password;

    /**
     * <p>The Elasticsearch query.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>&quot;{&quot;match_all&quot;: {}}&quot;</p>
     */
    @NameInMap("Query")
    public String query;

    /**
     * <p>The start time.</p>
     * 
     * <strong>example:</strong>
     * <p>1736666800000</p>
     */
    @NameInMap("StartTime")
    public Long startTime;

    /**
     * <p>The time field.</p>
     * 
     * <strong>example:</strong>
     * <p>@timestamp</p>
     */
    @NameInMap("TimeFieldName")
    public String timeFieldName;

    /**
     * <p>The time field format.</p>
     * 
     * <strong>example:</strong>
     * <p>epochMillis</p>
     */
    @NameInMap("TimeFormat")
    public String timeFormat;

    /**
     * <p>The time zone of the time field.</p>
     * 
     * <strong>example:</strong>
     * <p>GMT+08:00</p>
     */
    @NameInMap("TimeZone")
    public String timeZone;

    /**
     * <p>The Elasticsearch username.</p>
     * 
     * <strong>example:</strong>
     * <p>yourUsername</p>
     */
    @NameInMap("Username")
    public String username;

    /**
     * <p>The VPC-connected instance ID.</p>
     * 
     * <strong>example:</strong>
     * <p>vpc-nn5xxxxx</p>
     */
    @NameInMap("VpcId")
    public String vpcId;

    public static ESIngestionConfigurationSource build(java.util.Map<String, ?> map) throws Exception {
        ESIngestionConfigurationSource self = new ESIngestionConfigurationSource();
        return TeaModel.build(map, self);
    }

    public ESIngestionConfigurationSource setBootstrapServers(String bootstrapServers) {
        this.bootstrapServers = bootstrapServers;
        return this;
    }
    public String getBootstrapServers() {
        return this.bootstrapServers;
    }

    public ESIngestionConfigurationSource setConnectorMode(String connectorMode) {
        this.connectorMode = connectorMode;
        return this;
    }
    public String getConnectorMode() {
        return this.connectorMode;
    }

    public ESIngestionConfigurationSource setEndTime(Long endTime) {
        this.endTime = endTime;
        return this;
    }
    public Long getEndTime() {
        return this.endTime;
    }

    public ESIngestionConfigurationSource setIndex(String index) {
        this.index = index;
        return this;
    }
    public String getIndex() {
        return this.index;
    }

    public ESIngestionConfigurationSource setMaxDataDelaySec(Long maxDataDelaySec) {
        this.maxDataDelaySec = maxDataDelaySec;
        return this;
    }
    public Long getMaxDataDelaySec() {
        return this.maxDataDelaySec;
    }

    public ESIngestionConfigurationSource setMinFragRangeSec(Long minFragRangeSec) {
        this.minFragRangeSec = minFragRangeSec;
        return this;
    }
    public Long getMinFragRangeSec() {
        return this.minFragRangeSec;
    }

    public ESIngestionConfigurationSource setPassword(String password) {
        this.password = password;
        return this;
    }
    public String getPassword() {
        return this.password;
    }

    public ESIngestionConfigurationSource setQuery(String query) {
        this.query = query;
        return this;
    }
    public String getQuery() {
        return this.query;
    }

    public ESIngestionConfigurationSource setStartTime(Long startTime) {
        this.startTime = startTime;
        return this;
    }
    public Long getStartTime() {
        return this.startTime;
    }

    public ESIngestionConfigurationSource setTimeFieldName(String timeFieldName) {
        this.timeFieldName = timeFieldName;
        return this;
    }
    public String getTimeFieldName() {
        return this.timeFieldName;
    }

    public ESIngestionConfigurationSource setTimeFormat(String timeFormat) {
        this.timeFormat = timeFormat;
        return this;
    }
    public String getTimeFormat() {
        return this.timeFormat;
    }

    public ESIngestionConfigurationSource setTimeZone(String timeZone) {
        this.timeZone = timeZone;
        return this;
    }
    public String getTimeZone() {
        return this.timeZone;
    }

    public ESIngestionConfigurationSource setUsername(String username) {
        this.username = username;
        return this;
    }
    public String getUsername() {
        return this.username;
    }

    public ESIngestionConfigurationSource setVpcId(String vpcId) {
        this.vpcId = vpcId;
        return this;
    }
    public String getVpcId() {
        return this.vpcId;
    }

}
