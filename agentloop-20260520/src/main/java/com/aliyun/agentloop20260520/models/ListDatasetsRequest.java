// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class ListDatasetsRequest extends TeaModel {
    /**
     * <p>Filters datasets by a substring of the dataset name. If omitted, no name filtering is applied. Wildcards are treated as literal characters.</p>
     * 
     * <strong>example:</strong>
     * <p>product_faq_dataset</p>
     */
    @NameInMap("datasetName")
    public String datasetName;

    /**
     * <p>Filters datasets by labels.</p>
     * 
     * <strong>example:</strong>
     * <p>{
     *     &quot;Agent&quot;: [&quot;Member Marketing&quot;]
     * }</p>
     */
    @NameInMap("labels")
    public java.util.Map<String, java.util.List<String>> labels;

    /**
     * <p>The maximum number of entries to return per page. Valid values: 1 to 100. Default value: 100.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token. You do not need to specify this parameter in the first request. For subsequent requests, pass the nextToken returned in the previous response.</p>
     * 
     * <strong>example:</strong>
     * <p>RsfoUqpOJd5nd0F1e4OquY/7dKNGp1JMgsKtvCagmtY=</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    public static ListDatasetsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListDatasetsRequest self = new ListDatasetsRequest();
        return TeaModel.build(map, self);
    }

    public ListDatasetsRequest setDatasetName(String datasetName) {
        this.datasetName = datasetName;
        return this;
    }
    public String getDatasetName() {
        return this.datasetName;
    }

    public ListDatasetsRequest setLabels(java.util.Map<String, java.util.List<String>> labels) {
        this.labels = labels;
        return this;
    }
    public java.util.Map<String, java.util.List<String>> getLabels() {
        return this.labels;
    }

    public ListDatasetsRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListDatasetsRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

}
