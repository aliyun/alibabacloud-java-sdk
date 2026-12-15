// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloud_siem20241212.models;

import com.aliyun.tea.*;

public class GetDataIngestionResponseBody extends TeaModel {
    /**
     * <p>The data ingestion details.</p>
     */
    @NameInMap("DataIngestion")
    public GetDataIngestionResponseBodyDataIngestion dataIngestion;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>9AAA9ED9-78F4-5021-86DC-D51C7511****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GetDataIngestionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetDataIngestionResponseBody self = new GetDataIngestionResponseBody();
        return TeaModel.build(map, self);
    }

    public GetDataIngestionResponseBody setDataIngestion(GetDataIngestionResponseBodyDataIngestion dataIngestion) {
        this.dataIngestion = dataIngestion;
        return this;
    }
    public GetDataIngestionResponseBodyDataIngestion getDataIngestion() {
        return this.dataIngestion;
    }

    public GetDataIngestionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetDataIngestionResponseBodyDataIngestion extends TeaModel {
        /**
         * <p>The activation time. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1733269771123</p>
         */
        @NameInMap("ActiveTime")
        public Long activeTime;

        /**
         * <p>The number of associated security capabilities.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("CapacityCount")
        public Integer capacityCount;

        /**
         * <p>The creation time. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1733269771123</p>
         */
        @NameInMap("CreateTime")
        public Long createTime;

        /**
         * <p>The data ingestion ID.</p>
         * 
         * <strong>example:</strong>
         * <p>alibaba_cloud_sas_netstat_ingestion_173326****</p>
         */
        @NameInMap("DataIngestionId")
        public String dataIngestionId;

        /**
         * <p>The data ingestion mode. Valid values:</p>
         * <ul>
         * <li>realtime</li>
         * <li>scan.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>realtime</p>
         */
        @NameInMap("DataIngestionMode")
        public String dataIngestionMode;

        /**
         * <p>Specifies whether the data ingestion mode can be edited.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("DataIngestionModeEditable")
        public Boolean dataIngestionModeEditable;

        /**
         * <p>The data ingestion state. Valid values:</p>
         * <ul>
         * <li>ingested</li>
         * <li>uningested</li>
         * <li>abnormal.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>ingested</p>
         */
        @NameInMap("DataIngestionState")
        public String dataIngestionState;

        /**
         * <p>The status code for the abnormal data ingestion state.</p>
         * 
         * <strong>example:</strong>
         * <p>UserUnauthorized</p>
         */
        @NameInMap("DataIngestionStateCode")
        public String dataIngestionStateCode;

        /**
         * <p>The accessed state of the data ingestion. Valid values:</p>
         * <ul>
         * <li>enabled: Enabled.</li>
         * <li>disabled: Disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>enabled</p>
         */
        @NameInMap("DataIngestionStatus")
        public String dataIngestionStatus;

        /**
         * <p>The data ingestion template ID.</p>
         * 
         * <strong>example:</strong>
         * <p>alibaba_cloud_sas_netstat_ingestion</p>
         */
        @NameInMap("DataIngestionTemplateId")
        public String dataIngestionTemplateId;

        /**
         * <p>The data ingestion type. Valid values:</p>
         * <ul>
         * <li>preset</li>
         * <li>custom.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>preset</p>
         */
        @NameInMap("DataIngestionType")
        public String dataIngestionType;

        /**
         * <p>Specifies whether the data source can be edited.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("DataSourceEditable")
        public Boolean dataSourceEditable;

        /**
         * <p>The data source ID.</p>
         * 
         * <strong>example:</strong>
         * <p>ds-scpfegri73oyoknbc90c</p>
         */
        @NameInMap("DataSourceId")
        public String dataSourceId;

        /**
         * <p>Specifies whether the normalization rule can be edited.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("NormalizationRuleEditable")
        public Boolean normalizationRuleEditable;

        /**
         * <p>The normalization rule ID.</p>
         * 
         * <strong>example:</strong>
         * <p>nr-0aywiqdtaqdvwac7xkbjsf3a</p>
         */
        @NameInMap("NormalizationRuleId")
        public String normalizationRuleId;

        /**
         * <p>The product ID.</p>
         * 
         * <strong>example:</strong>
         * <p>alibaba_cloud_sas</p>
         */
        @NameInMap("ProductId")
        public String productId;

        /**
         * <p>The data source ID for the real-time mode.</p>
         * 
         * <strong>example:</strong>
         * <p>ds-scpfegri73oyoknbc90c</p>
         */
        @NameInMap("RealtimeDataSourceId")
        public String realtimeDataSourceId;

        /**
         * <p>The data source ID for the scan mode.</p>
         * 
         * <strong>example:</strong>
         * <p>ds-scpfegri73oyoknbc90c</p>
         */
        @NameInMap("ScanDataSourceId")
        public String scanDataSourceId;

        /**
         * <p>The stream job ID.</p>
         * 
         * <strong>example:</strong>
         * <p>73a78aa245e3b1299d6ceed093de7bd8</p>
         */
        @NameInMap("StreamJobId")
        public String streamJobId;

        /**
         * <p>The update time. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1733269771123</p>
         */
        @NameInMap("UpdateTime")
        public Long updateTime;

        public static GetDataIngestionResponseBodyDataIngestion build(java.util.Map<String, ?> map) throws Exception {
            GetDataIngestionResponseBodyDataIngestion self = new GetDataIngestionResponseBodyDataIngestion();
            return TeaModel.build(map, self);
        }

        public GetDataIngestionResponseBodyDataIngestion setActiveTime(Long activeTime) {
            this.activeTime = activeTime;
            return this;
        }
        public Long getActiveTime() {
            return this.activeTime;
        }

        public GetDataIngestionResponseBodyDataIngestion setCapacityCount(Integer capacityCount) {
            this.capacityCount = capacityCount;
            return this;
        }
        public Integer getCapacityCount() {
            return this.capacityCount;
        }

        public GetDataIngestionResponseBodyDataIngestion setCreateTime(Long createTime) {
            this.createTime = createTime;
            return this;
        }
        public Long getCreateTime() {
            return this.createTime;
        }

        public GetDataIngestionResponseBodyDataIngestion setDataIngestionId(String dataIngestionId) {
            this.dataIngestionId = dataIngestionId;
            return this;
        }
        public String getDataIngestionId() {
            return this.dataIngestionId;
        }

        public GetDataIngestionResponseBodyDataIngestion setDataIngestionMode(String dataIngestionMode) {
            this.dataIngestionMode = dataIngestionMode;
            return this;
        }
        public String getDataIngestionMode() {
            return this.dataIngestionMode;
        }

        public GetDataIngestionResponseBodyDataIngestion setDataIngestionModeEditable(Boolean dataIngestionModeEditable) {
            this.dataIngestionModeEditable = dataIngestionModeEditable;
            return this;
        }
        public Boolean getDataIngestionModeEditable() {
            return this.dataIngestionModeEditable;
        }

        public GetDataIngestionResponseBodyDataIngestion setDataIngestionState(String dataIngestionState) {
            this.dataIngestionState = dataIngestionState;
            return this;
        }
        public String getDataIngestionState() {
            return this.dataIngestionState;
        }

        public GetDataIngestionResponseBodyDataIngestion setDataIngestionStateCode(String dataIngestionStateCode) {
            this.dataIngestionStateCode = dataIngestionStateCode;
            return this;
        }
        public String getDataIngestionStateCode() {
            return this.dataIngestionStateCode;
        }

        public GetDataIngestionResponseBodyDataIngestion setDataIngestionStatus(String dataIngestionStatus) {
            this.dataIngestionStatus = dataIngestionStatus;
            return this;
        }
        public String getDataIngestionStatus() {
            return this.dataIngestionStatus;
        }

        public GetDataIngestionResponseBodyDataIngestion setDataIngestionTemplateId(String dataIngestionTemplateId) {
            this.dataIngestionTemplateId = dataIngestionTemplateId;
            return this;
        }
        public String getDataIngestionTemplateId() {
            return this.dataIngestionTemplateId;
        }

        public GetDataIngestionResponseBodyDataIngestion setDataIngestionType(String dataIngestionType) {
            this.dataIngestionType = dataIngestionType;
            return this;
        }
        public String getDataIngestionType() {
            return this.dataIngestionType;
        }

        public GetDataIngestionResponseBodyDataIngestion setDataSourceEditable(Boolean dataSourceEditable) {
            this.dataSourceEditable = dataSourceEditable;
            return this;
        }
        public Boolean getDataSourceEditable() {
            return this.dataSourceEditable;
        }

        public GetDataIngestionResponseBodyDataIngestion setDataSourceId(String dataSourceId) {
            this.dataSourceId = dataSourceId;
            return this;
        }
        public String getDataSourceId() {
            return this.dataSourceId;
        }

        public GetDataIngestionResponseBodyDataIngestion setNormalizationRuleEditable(Boolean normalizationRuleEditable) {
            this.normalizationRuleEditable = normalizationRuleEditable;
            return this;
        }
        public Boolean getNormalizationRuleEditable() {
            return this.normalizationRuleEditable;
        }

        public GetDataIngestionResponseBodyDataIngestion setNormalizationRuleId(String normalizationRuleId) {
            this.normalizationRuleId = normalizationRuleId;
            return this;
        }
        public String getNormalizationRuleId() {
            return this.normalizationRuleId;
        }

        public GetDataIngestionResponseBodyDataIngestion setProductId(String productId) {
            this.productId = productId;
            return this;
        }
        public String getProductId() {
            return this.productId;
        }

        public GetDataIngestionResponseBodyDataIngestion setRealtimeDataSourceId(String realtimeDataSourceId) {
            this.realtimeDataSourceId = realtimeDataSourceId;
            return this;
        }
        public String getRealtimeDataSourceId() {
            return this.realtimeDataSourceId;
        }

        public GetDataIngestionResponseBodyDataIngestion setScanDataSourceId(String scanDataSourceId) {
            this.scanDataSourceId = scanDataSourceId;
            return this;
        }
        public String getScanDataSourceId() {
            return this.scanDataSourceId;
        }

        public GetDataIngestionResponseBodyDataIngestion setStreamJobId(String streamJobId) {
            this.streamJobId = streamJobId;
            return this;
        }
        public String getStreamJobId() {
            return this.streamJobId;
        }

        public GetDataIngestionResponseBodyDataIngestion setUpdateTime(Long updateTime) {
            this.updateTime = updateTime;
            return this;
        }
        public Long getUpdateTime() {
            return this.updateTime;
        }

    }

}
