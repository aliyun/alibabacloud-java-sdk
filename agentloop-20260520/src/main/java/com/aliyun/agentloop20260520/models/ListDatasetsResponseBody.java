// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class ListDatasetsResponseBody extends TeaModel {
    /**
     * <p>The list of datasets on the current page.</p>
     */
    @NameInMap("datasets")
    public java.util.List<ListDatasetsResponseBodyDatasets> datasets;

    /**
     * <p>The maximum number of entries to return for this request.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The token for the next page of query results. If the total number of returned entries exceeds the maxResults limit, the data is truncated. You can use nextToken to query the next page of data.</p>
     * 
     * <strong>example:</strong>
     * <p>umaQfI7x758Ns4TgWrj8yA3fYlnk7dJgsfhMrSViRY8=</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>90F52F93-8800-5A71-8737-18F34BA90166</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The total number of records.</p>
     * 
     * <strong>example:</strong>
     * <p>33</p>
     */
    @NameInMap("total")
    public Integer total;

    public static ListDatasetsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListDatasetsResponseBody self = new ListDatasetsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListDatasetsResponseBody setDatasets(java.util.List<ListDatasetsResponseBodyDatasets> datasets) {
        this.datasets = datasets;
        return this;
    }
    public java.util.List<ListDatasetsResponseBodyDatasets> getDatasets() {
        return this.datasets;
    }

    public ListDatasetsResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListDatasetsResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListDatasetsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListDatasetsResponseBody setTotal(Integer total) {
        this.total = total;
        return this;
    }
    public Integer getTotal() {
        return this.total;
    }

    public static class ListDatasetsResponseBodyDatasets extends TeaModel {
        /**
         * <p>The name of the AgentSpace.</p>
         * 
         * <strong>example:</strong>
         * <p>sop-agent</p>
         */
        @NameInMap("agentSpace")
        public String agentSpace;

        /**
         * <p>The time when the resource was created, in RFC 3339 format.</p>
         * <p>Use the UTC time format: yyyy-MM-ddTHH:mm:ssZ</p>
         * 
         * <strong>example:</strong>
         * <p>2026-01-19T02:11:02Z</p>
         */
        @NameInMap("createTime")
        public String createTime;

        /**
         * <p>The name of the dataset.</p>
         * 
         * <strong>example:</strong>
         * <p>product_faq_dataset</p>
         */
        @NameInMap("datasetName")
        public String datasetName;

        /**
         * <p>The description of the dataset.</p>
         * 
         * <strong>example:</strong>
         * <p>Product FAQ dataset for semantic search</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>Indicates whether the dataset is favorited.</p>
         */
        @NameInMap("isFavorite")
        public Boolean isFavorite;

        /**
         * <p>The labels of the dataset.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *     &quot;Agent&quot;: [&quot;Member Marketing&quot;]
         * }</p>
         */
        @NameInMap("labels")
        public java.util.Map<String, java.util.List<String>> labels;

        /**
         * <p>The region ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-shanghai</p>
         */
        @NameInMap("regionId")
        public String regionId;

        /**
         * <p>The data retention period in days.</p>
         * 
         * <strong>example:</strong>
         * <p>7</p>
         */
        @NameInMap("ttlDays")
        public Integer ttlDays;

        /**
         * <p>The time when the resource was last updated, in RFC 3339 format.</p>
         * <p>Use the UTC time format: yyyy-MM-ddTHH:mm:ssZ</p>
         * 
         * <strong>example:</strong>
         * <p>2026-05-18T02:21:32Z</p>
         */
        @NameInMap("updateTime")
        public String updateTime;

        public static ListDatasetsResponseBodyDatasets build(java.util.Map<String, ?> map) throws Exception {
            ListDatasetsResponseBodyDatasets self = new ListDatasetsResponseBodyDatasets();
            return TeaModel.build(map, self);
        }

        public ListDatasetsResponseBodyDatasets setAgentSpace(String agentSpace) {
            this.agentSpace = agentSpace;
            return this;
        }
        public String getAgentSpace() {
            return this.agentSpace;
        }

        public ListDatasetsResponseBodyDatasets setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public ListDatasetsResponseBodyDatasets setDatasetName(String datasetName) {
            this.datasetName = datasetName;
            return this;
        }
        public String getDatasetName() {
            return this.datasetName;
        }

        public ListDatasetsResponseBodyDatasets setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public ListDatasetsResponseBodyDatasets setIsFavorite(Boolean isFavorite) {
            this.isFavorite = isFavorite;
            return this;
        }
        public Boolean getIsFavorite() {
            return this.isFavorite;
        }

        public ListDatasetsResponseBodyDatasets setLabels(java.util.Map<String, java.util.List<String>> labels) {
            this.labels = labels;
            return this;
        }
        public java.util.Map<String, java.util.List<String>> getLabels() {
            return this.labels;
        }

        public ListDatasetsResponseBodyDatasets setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public ListDatasetsResponseBodyDatasets setTtlDays(Integer ttlDays) {
            this.ttlDays = ttlDays;
            return this;
        }
        public Integer getTtlDays() {
            return this.ttlDays;
        }

        public ListDatasetsResponseBodyDatasets setUpdateTime(String updateTime) {
            this.updateTime = updateTime;
            return this;
        }
        public String getUpdateTime() {
            return this.updateTime;
        }

    }

}
