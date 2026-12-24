// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListEventMetaCacheValuesRequest extends TeaModel {
    /**
     * <p>The metadata field type to query. Valid values: <code>label</code>, <code>annotation</code>, and <code>resource.tag</code>. Default value: <code>label</code>.</p>
     * 
     * <strong>example:</strong>
     * <p>label</p>
     */
    @NameInMap("fieldType")
    public String fieldType;

    /**
     * <p>The metadata key name for which to query the value list.</p>
     * 
     * <strong>example:</strong>
     * <p>_cms_rule_id</p>
     */
    @NameInMap("key")
    public String key;

    /**
     * <p>The keyword used for fuzzy matching of metadata values.</p>
     * 
     * <strong>example:</strong>
     * <p>rule-abc</p>
     */
    @NameInMap("keyword")
    public String keyword;

    /**
     * <p>The maximum number of entries to return for a single request. Valid values: 1 to 200. Default value: 100.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The pagination cursor. Do not specify this parameter for the first request. To query subsequent pages, specify the nextToken value returned in the previous response.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJ0eXBlIjoiZ3JvdXBieSIsImN1cnNvciI6InJ1bGUteHl6LTQ1NiJ9</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The workspace ID. If this parameter is not specified, the query is performed across workspaces.</p>
     * 
     * <strong>example:</strong>
     * <p>default-cms-cn-hangzhou-278432</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static ListEventMetaCacheValuesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListEventMetaCacheValuesRequest self = new ListEventMetaCacheValuesRequest();
        return TeaModel.build(map, self);
    }

    public ListEventMetaCacheValuesRequest setFieldType(String fieldType) {
        this.fieldType = fieldType;
        return this;
    }
    public String getFieldType() {
        return this.fieldType;
    }

    public ListEventMetaCacheValuesRequest setKey(String key) {
        this.key = key;
        return this;
    }
    public String getKey() {
        return this.key;
    }

    public ListEventMetaCacheValuesRequest setKeyword(String keyword) {
        this.keyword = keyword;
        return this;
    }
    public String getKeyword() {
        return this.keyword;
    }

    public ListEventMetaCacheValuesRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListEventMetaCacheValuesRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListEventMetaCacheValuesRequest setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

}
