// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListArtifactsRequest extends TeaModel {
    /**
     * <p>The archive filter condition for managed dashboards. This parameter requires managedOnly to be set to true. A value of true queries archived dashboards, and a value of false queries unarchived dashboards. If omitted, dashboards in both states are returned.</p>
     */
    @NameInMap("archived")
    public Boolean archived;

    /**
     * <p>Filters the results by conversation ID to return only the artifacts generated in the specified conversation. If left empty, all artifacts of the current account are returned.</p>
     * 
     * <strong>example:</strong>
     * <p>123456789012****#cn-shanghai#1ee04bea-0488-46b6-b85b-827e3cd37e55</p>
     */
    @NameInMap("conversationId")
    public String conversationId;

    /**
     * <p>Specifies whether to return only managed dashboards. Default value: false. If set to true, you can use the archived parameter to filter dashboards by archive status.</p>
     */
    @NameInMap("managedOnly")
    public Boolean managedOnly;

    /**
     * <p>The maximum number of artifacts to return in the current request. Valid values: 1 to 200. Default value: 50.</p>
     * 
     * <strong>example:</strong>
     * <p>50</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token. Leave this parameter empty for the first query. For subsequent queries, pass the nextToken value returned in the previous response. If the returned nextToken is empty, no more data is available.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJvZmZzZXQiOjUwfQ==</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The file path of the shared report for a system task, which is obtained from the artifact list of the same system task conversation. If you specify this parameter, you must also specify conversationId.</p>
     * 
     * <strong>example:</strong>
     * <p>artifacts/1000000000000000#cn-shanghai#ma-exec-01jf8t2k6z1r3h5n7q9xb2cd4e/8f3e4a1c7b582d0690e2f431-m.md</p>
     */
    @NameInMap("reportPath")
    public String reportPath;

    /**
     * <p>Searches for records whose artifact titles contain the specified text. The text can be up to 200 characters in length. The filter conditions from the initial query are retained during pagination.</p>
     * 
     * <strong>example:</strong>
     * <p>Order Dashboard</p>
     */
    @NameInMap("search")
    public String search;

    /**
     * <p>Filters the results by artifact type. Valid values: dataset, table, chart, dashboard, report, sql, python, maxframe, and udf. If left empty, artifacts of all types are returned.</p>
     * 
     * <strong>example:</strong>
     * <p>report</p>
     */
    @NameInMap("type")
    public String type;

    public static ListArtifactsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListArtifactsRequest self = new ListArtifactsRequest();
        return TeaModel.build(map, self);
    }

    public ListArtifactsRequest setArchived(Boolean archived) {
        this.archived = archived;
        return this;
    }
    public Boolean getArchived() {
        return this.archived;
    }

    public ListArtifactsRequest setConversationId(String conversationId) {
        this.conversationId = conversationId;
        return this;
    }
    public String getConversationId() {
        return this.conversationId;
    }

    public ListArtifactsRequest setManagedOnly(Boolean managedOnly) {
        this.managedOnly = managedOnly;
        return this;
    }
    public Boolean getManagedOnly() {
        return this.managedOnly;
    }

    public ListArtifactsRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListArtifactsRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListArtifactsRequest setReportPath(String reportPath) {
        this.reportPath = reportPath;
        return this;
    }
    public String getReportPath() {
        return this.reportPath;
    }

    public ListArtifactsRequest setSearch(String search) {
        this.search = search;
        return this;
    }
    public String getSearch() {
        return this.search;
    }

    public ListArtifactsRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

}
