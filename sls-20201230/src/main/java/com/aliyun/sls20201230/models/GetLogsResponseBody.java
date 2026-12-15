// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class GetLogsResponseBody extends TeaModel {
    /**
     * <p>The returned data.</p>
     * 
     * <strong>example:</strong>
     * <p>[{
     *     &quot;remote_addr&quot;: &quot;198.51.XXX.XXX&quot;,
     *     &quot;status&quot;: &quot;500&quot;,
     *     &quot;request_method&quot;: &quot;GET&quot;,
     *     &quot;request_uri&quot;: &quot;/api/v1/users&quot;,
     *     &quot;<strong>source</strong>&quot;: &quot;192.168.1.1&quot;,
     *     &quot;<strong>time</strong>&quot;: &quot;1649902984&quot;,
     *     &quot;<strong>tag</strong>:<strong>hostname</strong>&quot;: &quot;web-server-01&quot;
     * }]</p>
     */
    @NameInMap("data")
    public java.util.List<java.util.Map<String, String>> data;

    /**
     * <p>The metadata.</p>
     */
    @NameInMap("meta")
    public GetLogsResponseBodyMeta meta;

    public static GetLogsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetLogsResponseBody self = new GetLogsResponseBody();
        return TeaModel.build(map, self);
    }

    public GetLogsResponseBody setData(java.util.List<java.util.Map<String, String>> data) {
        this.data = data;
        return this;
    }
    public java.util.List<java.util.Map<String, String>> getData() {
        return this.data;
    }

    public GetLogsResponseBody setMeta(GetLogsResponseBodyMeta meta) {
        this.meta = meta;
        return this;
    }
    public GetLogsResponseBodyMeta getMeta() {
        return this.meta;
    }

    public static class GetLogsResponseBodyMetaPhraseQueryInfo extends TeaModel {
        /**
         * <p>The starting offset after index filtering for the current scan results.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("beginOffset")
        public Long beginOffset;

        /**
         * <p>The ending offset after index filtering for the current scan results.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("endOffset")
        public Long endOffset;

        /**
         * <p>The end time after index filtering for the current scan results.</p>
         * <p>The time is in the UNIX timestamp format, in milliseconds. It indicates the number of milliseconds that have elapsed since 00:00:00 UTC on January 1, 1970.</p>
         * 
         * <strong>example:</strong>
         * <p>1760530000000</p>
         */
        @NameInMap("endTime")
        public Long endTime;

        /**
         * <p>Indicates whether all logs have been scanned.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("scanAll")
        public Boolean scanAll;

        public static GetLogsResponseBodyMetaPhraseQueryInfo build(java.util.Map<String, ?> map) throws Exception {
            GetLogsResponseBodyMetaPhraseQueryInfo self = new GetLogsResponseBodyMetaPhraseQueryInfo();
            return TeaModel.build(map, self);
        }

        public GetLogsResponseBodyMetaPhraseQueryInfo setBeginOffset(Long beginOffset) {
            this.beginOffset = beginOffset;
            return this;
        }
        public Long getBeginOffset() {
            return this.beginOffset;
        }

        public GetLogsResponseBodyMetaPhraseQueryInfo setEndOffset(Long endOffset) {
            this.endOffset = endOffset;
            return this;
        }
        public Long getEndOffset() {
            return this.endOffset;
        }

        public GetLogsResponseBodyMetaPhraseQueryInfo setEndTime(Long endTime) {
            this.endTime = endTime;
            return this;
        }
        public Long getEndTime() {
            return this.endTime;
        }

        public GetLogsResponseBodyMetaPhraseQueryInfo setScanAll(Boolean scanAll) {
            this.scanAll = scanAll;
            return this;
        }
        public Boolean getScanAll() {
            return this.scanAll;
        }

    }

    public static class GetLogsResponseBodyMeta extends TeaModel {
        /**
         * <p>The SQL part after the vertical bar (|) in the query statement.</p>
         * 
         * <strong>example:</strong>
         * <p>select *</p>
         */
        @NameInMap("aggQuery")
        public String aggQuery;

        /**
         * <p>The meta.columnTypes field provides a mapping from column names to data types (string, long, double, or json).</p>
         */
        @NameInMap("columnTypes")
        public java.util.List<String> columnTypes;

        /**
         * <p>The number of log lines returned by this query request.</p>
         * 
         * <strong>example:</strong>
         * <p>6</p>
         */
        @NameInMap("count")
        public Integer count;

        /**
         * <p>The number of CPU cores used.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("cpuCores")
        public Integer cpuCores;

        /**
         * <p>The core-hours consumed by Dedicated SQL.</p>
         * 
         * <strong>example:</strong>
         * <p>0.002</p>
         */
        @NameInMap("cpuSec")
        public Double cpuSec;

        /**
         * <p>The time consumed by this query, in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("elapsedMillisecond")
        public Long elapsedMillisecond;

        /**
         * <p>Indicates whether the query is an SQL query.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("hasSQL")
        public Boolean hasSQL;

        /**
         * <p>The highlighted content.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;remote_addr&quot;:&quot;<em>198.51.XXX.XXX</em>&quot;,&quot;request_method&quot;:&quot;<em>GET</em>&quot;,&quot;status&quot;:&quot;<em>500</em>&quot;}]</p>
         */
        @NameInMap("highlights")
        public java.util.List<java.util.Map<String, ?>> highlights;

        /**
         * <p>Specifies whether to enable nanosecond-level ordering.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("isAccurate")
        public Boolean isAccurate;

        /**
         * <p>The list of result column names.</p>
         */
        @NameInMap("keys")
        public java.util.List<String> keys;

        /**
         * <p>The limit on the number of entries. This parameter is returned if the SQL statement does not contain a LIMIT clause.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("limited")
        public Integer limited;

        /**
         * <p>The query mode enumeration. Valid values:
         * 0: Standard query (including SQL)
         * 1: Phrase query
         * 2: SCAN
         * 3: SCAN SQL</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("mode")
        public Integer mode;

        /**
         * <p>The phrase query information.</p>
         */
        @NameInMap("phraseQueryInfo")
        public GetLogsResponseBodyMetaPhraseQueryInfo phraseQueryInfo;

        /**
         * <p>The volume of logs processed in the query.</p>
         * 
         * <strong>example:</strong>
         * <p>10000</p>
         */
        @NameInMap("processedBytes")
        public Long processedBytes;

        /**
         * <p>The number of rows processed in this query.</p>
         * 
         * <strong>example:</strong>
         * <p>10000</p>
         */
        @NameInMap("processedRows")
        public Long processedRows;

        /**
         * <p>Indicates whether the query results are complete.</p>
         * 
         * <strong>example:</strong>
         * <p>Complete</p>
         */
        @NameInMap("progress")
        public String progress;

        /**
         * <p>The amount of scanned data returned during a scan, in bytes.</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         */
        @NameInMap("scanBytes")
        public Long scanBytes;

        /**
         * <p>The observable data type.</p>
         * 
         * <strong>example:</strong>
         * <p>None</p>
         */
        @NameInMap("telementryType")
        public String telementryType;

        /**
         * <p>The type and aggregation information of the columns.</p>
         */
        @NameInMap("terms")
        public java.util.List<java.util.Map<String, ?>> terms;

        /**
         * <p>The part before the vertical bar (|) in the query statement.</p>
         * 
         * <strong>example:</strong>
         * <p>status: 200 and request_method: GET</p>
         */
        @NameInMap("whereQuery")
        public String whereQuery;

        public static GetLogsResponseBodyMeta build(java.util.Map<String, ?> map) throws Exception {
            GetLogsResponseBodyMeta self = new GetLogsResponseBodyMeta();
            return TeaModel.build(map, self);
        }

        public GetLogsResponseBodyMeta setAggQuery(String aggQuery) {
            this.aggQuery = aggQuery;
            return this;
        }
        public String getAggQuery() {
            return this.aggQuery;
        }

        public GetLogsResponseBodyMeta setColumnTypes(java.util.List<String> columnTypes) {
            this.columnTypes = columnTypes;
            return this;
        }
        public java.util.List<String> getColumnTypes() {
            return this.columnTypes;
        }

        public GetLogsResponseBodyMeta setCount(Integer count) {
            this.count = count;
            return this;
        }
        public Integer getCount() {
            return this.count;
        }

        public GetLogsResponseBodyMeta setCpuCores(Integer cpuCores) {
            this.cpuCores = cpuCores;
            return this;
        }
        public Integer getCpuCores() {
            return this.cpuCores;
        }

        public GetLogsResponseBodyMeta setCpuSec(Double cpuSec) {
            this.cpuSec = cpuSec;
            return this;
        }
        public Double getCpuSec() {
            return this.cpuSec;
        }

        public GetLogsResponseBodyMeta setElapsedMillisecond(Long elapsedMillisecond) {
            this.elapsedMillisecond = elapsedMillisecond;
            return this;
        }
        public Long getElapsedMillisecond() {
            return this.elapsedMillisecond;
        }

        public GetLogsResponseBodyMeta setHasSQL(Boolean hasSQL) {
            this.hasSQL = hasSQL;
            return this;
        }
        public Boolean getHasSQL() {
            return this.hasSQL;
        }

        public GetLogsResponseBodyMeta setHighlights(java.util.List<java.util.Map<String, ?>> highlights) {
            this.highlights = highlights;
            return this;
        }
        public java.util.List<java.util.Map<String, ?>> getHighlights() {
            return this.highlights;
        }

        public GetLogsResponseBodyMeta setIsAccurate(Boolean isAccurate) {
            this.isAccurate = isAccurate;
            return this;
        }
        public Boolean getIsAccurate() {
            return this.isAccurate;
        }

        public GetLogsResponseBodyMeta setKeys(java.util.List<String> keys) {
            this.keys = keys;
            return this;
        }
        public java.util.List<String> getKeys() {
            return this.keys;
        }

        public GetLogsResponseBodyMeta setLimited(Integer limited) {
            this.limited = limited;
            return this;
        }
        public Integer getLimited() {
            return this.limited;
        }

        public GetLogsResponseBodyMeta setMode(Integer mode) {
            this.mode = mode;
            return this;
        }
        public Integer getMode() {
            return this.mode;
        }

        public GetLogsResponseBodyMeta setPhraseQueryInfo(GetLogsResponseBodyMetaPhraseQueryInfo phraseQueryInfo) {
            this.phraseQueryInfo = phraseQueryInfo;
            return this;
        }
        public GetLogsResponseBodyMetaPhraseQueryInfo getPhraseQueryInfo() {
            return this.phraseQueryInfo;
        }

        public GetLogsResponseBodyMeta setProcessedBytes(Long processedBytes) {
            this.processedBytes = processedBytes;
            return this;
        }
        public Long getProcessedBytes() {
            return this.processedBytes;
        }

        public GetLogsResponseBodyMeta setProcessedRows(Long processedRows) {
            this.processedRows = processedRows;
            return this;
        }
        public Long getProcessedRows() {
            return this.processedRows;
        }

        public GetLogsResponseBodyMeta setProgress(String progress) {
            this.progress = progress;
            return this;
        }
        public String getProgress() {
            return this.progress;
        }

        public GetLogsResponseBodyMeta setScanBytes(Long scanBytes) {
            this.scanBytes = scanBytes;
            return this;
        }
        public Long getScanBytes() {
            return this.scanBytes;
        }

        public GetLogsResponseBodyMeta setTelementryType(String telementryType) {
            this.telementryType = telementryType;
            return this;
        }
        public String getTelementryType() {
            return this.telementryType;
        }

        public GetLogsResponseBodyMeta setTerms(java.util.List<java.util.Map<String, ?>> terms) {
            this.terms = terms;
            return this;
        }
        public java.util.List<java.util.Map<String, ?>> getTerms() {
            return this.terms;
        }

        public GetLogsResponseBodyMeta setWhereQuery(String whereQuery) {
            this.whereQuery = whereQuery;
            return this;
        }
        public String getWhereQuery() {
            return this.whereQuery;
        }

    }

}
