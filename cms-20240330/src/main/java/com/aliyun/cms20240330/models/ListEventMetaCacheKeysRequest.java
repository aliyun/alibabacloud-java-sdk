// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListEventMetaCacheKeysRequest extends TeaModel {
    /**
     * <p>The type of the event metadata field to query. Valid values: <code>label</code> (label, default), <code>annotation</code> (annotation), and <code>resource.tag</code> (resource tag).</p>
     * 
     * <strong>example:</strong>
     * <p>label</p>
     */
    @NameInMap("fieldType")
    public String fieldType;

    /**
     * <p>The keyword used for fuzzy matching of key names. If omitted, key names that meet other filter conditions are returned.</p>
     * 
     * <strong>example:</strong>
     * <p>_cms_rule</p>
     */
    @NameInMap("keyword")
    public String keyword;

    /**
     * <p>The maximum number of key names to return per page. Valid values: 1 to 200. Default value: 100. If a value greater than 200 is specified, it is treated as 200.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The pagination cursor. Omit this parameter for the first query. To query the next page, keep the filter conditions consistent and pass the nextToken value from the previous response exactly as it was returned.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJ0eXBlIjoiZ3JvdXBieSIsImN1cnNvciI6Il9jbXNfcnVsZV9uYW1lIn0</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The ID of the workspace to query. If omitted, the query spans across workspaces within the current query scope.</p>
     * 
     * <strong>example:</strong>
     * <p>default-cms-cn-hangzhou-278432</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static ListEventMetaCacheKeysRequest build(java.util.Map<String, ?> map) throws Exception {
        ListEventMetaCacheKeysRequest self = new ListEventMetaCacheKeysRequest();
        return TeaModel.build(map, self);
    }

    public ListEventMetaCacheKeysRequest setFieldType(String fieldType) {
        this.fieldType = fieldType;
        return this;
    }
    public String getFieldType() {
        return this.fieldType;
    }

    public ListEventMetaCacheKeysRequest setKeyword(String keyword) {
        this.keyword = keyword;
        return this;
    }
    public String getKeyword() {
        return this.keyword;
    }

    public ListEventMetaCacheKeysRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListEventMetaCacheKeysRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListEventMetaCacheKeysRequest setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

}
