// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetStorageSuggestionDownloadUrlRequest extends TeaModel {
    /**
     * <p>Specifies whether to sort the results in ascending order based on the specified field. Default value: false, which indicates descending order.</p>
     */
    @NameInMap("ascOrder")
    public Boolean ascOrder;

    /**
     * <p>The number of days of inactivity before data is transitioned to long-term storage. A value of -1 indicates that this rule is disabled. If both thresholds are set to -1, platform suggestions are exported.</p>
     * 
     * <strong>example:</strong>
     * <p>180</p>
     */
    @NameInMap("dayToLongTerm")
    public Integer dayToLongTerm;

    /**
     * <p>The number of days of inactivity before data is transitioned to low-frequency storage. A value of -1 indicates that this rule is disabled. If both rules are enabled, the long-term threshold must be greater than the low-frequency threshold.</p>
     * 
     * <strong>example:</strong>
     * <p>30</p>
     */
    @NameInMap("dayToLowFrequency")
    public Integer dayToLowFrequency;

    /**
     * <p>The field used for sorting. Default value: savedPrice. Platform suggestions can be sorted by size, price, suggestedPrice, savedPrice, lastAccessTime, or createTime.</p>
     * 
     * <strong>example:</strong>
     * <p>savedPrice</p>
     */
    @NameInMap("orderColumn")
    public String orderColumn;

    /**
     * <p>The prefix of the partition name or partition expression. If omitted, all partitions are queried.</p>
     * 
     * <strong>example:</strong>
     * <p>ds=20260101</p>
     */
    @NameInMap("partition")
    public String partition;

    /**
     * <p>The schema to which the table belongs. Default value: default.</p>
     * 
     * <strong>example:</strong>
     * <p>default</p>
     */
    @NameInMap("schema")
    public String schema;

    /**
     * <p>The suggested storage type. Valid values: standard, lowfrequency, and longterm.</p>
     * 
     * <strong>example:</strong>
     * <p>lowfrequency</p>
     */
    @NameInMap("suggestType")
    public String suggestType;

    /**
     * <p>The prefix of the table name. If omitted, all tables are queried.</p>
     * 
     * <strong>example:</strong>
     * <p>sales</p>
     */
    @NameInMap("table")
    public String table;

    /**
     * <p>The current storage type. Valid values: standard, lowfrequency, and longterm.</p>
     * 
     * <strong>example:</strong>
     * <p>standard</p>
     */
    @NameInMap("type")
    public String type;

    /**
     * <p>Specifies whether to return an OSS download URL that uses a VPC endpoint. Default value: false.</p>
     */
    @NameInMap("useVpcEndpoint")
    public Boolean useVpcEndpoint;

    public static GetStorageSuggestionDownloadUrlRequest build(java.util.Map<String, ?> map) throws Exception {
        GetStorageSuggestionDownloadUrlRequest self = new GetStorageSuggestionDownloadUrlRequest();
        return TeaModel.build(map, self);
    }

    public GetStorageSuggestionDownloadUrlRequest setAscOrder(Boolean ascOrder) {
        this.ascOrder = ascOrder;
        return this;
    }
    public Boolean getAscOrder() {
        return this.ascOrder;
    }

    public GetStorageSuggestionDownloadUrlRequest setDayToLongTerm(Integer dayToLongTerm) {
        this.dayToLongTerm = dayToLongTerm;
        return this;
    }
    public Integer getDayToLongTerm() {
        return this.dayToLongTerm;
    }

    public GetStorageSuggestionDownloadUrlRequest setDayToLowFrequency(Integer dayToLowFrequency) {
        this.dayToLowFrequency = dayToLowFrequency;
        return this;
    }
    public Integer getDayToLowFrequency() {
        return this.dayToLowFrequency;
    }

    public GetStorageSuggestionDownloadUrlRequest setOrderColumn(String orderColumn) {
        this.orderColumn = orderColumn;
        return this;
    }
    public String getOrderColumn() {
        return this.orderColumn;
    }

    public GetStorageSuggestionDownloadUrlRequest setPartition(String partition) {
        this.partition = partition;
        return this;
    }
    public String getPartition() {
        return this.partition;
    }

    public GetStorageSuggestionDownloadUrlRequest setSchema(String schema) {
        this.schema = schema;
        return this;
    }
    public String getSchema() {
        return this.schema;
    }

    public GetStorageSuggestionDownloadUrlRequest setSuggestType(String suggestType) {
        this.suggestType = suggestType;
        return this;
    }
    public String getSuggestType() {
        return this.suggestType;
    }

    public GetStorageSuggestionDownloadUrlRequest setTable(String table) {
        this.table = table;
        return this;
    }
    public String getTable() {
        return this.table;
    }

    public GetStorageSuggestionDownloadUrlRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

    public GetStorageSuggestionDownloadUrlRequest setUseVpcEndpoint(Boolean useVpcEndpoint) {
        this.useVpcEndpoint = useVpcEndpoint;
        return this;
    }
    public Boolean getUseVpcEndpoint() {
        return this.useVpcEndpoint;
    }

}
