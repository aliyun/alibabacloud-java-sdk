// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class ListPipelineDraftsRequest extends TeaModel {
    /**
     * <p>The draft type. Valid values: DRAFT (unpublished drafts) and PUBLISHED (published snapshots). Default value: DRAFT.</p>
     * 
     * <strong>example:</strong>
     * <p>DRAFT</p>
     */
    @NameInMap("draftType")
    public String draftType;

    /**
     * <p>The maximum number of drafts to return in this request. Default value: 20. Maximum value: 50. If you set this parameter to 0, the default value is used. If you set this parameter to a value greater than 50, the maximum value 50 is used.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The reserved pagination parameter. The current version does not support pagination. Omit this parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>&quot;&quot;</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The name of the associated pipeline. If this parameter is not specified or is empty, newly created drafts are queried.</p>
     * 
     * <strong>example:</strong>
     * <p>my-pipeline</p>
     */
    @NameInMap("pipelineName")
    public String pipelineName;

    public static ListPipelineDraftsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListPipelineDraftsRequest self = new ListPipelineDraftsRequest();
        return TeaModel.build(map, self);
    }

    public ListPipelineDraftsRequest setDraftType(String draftType) {
        this.draftType = draftType;
        return this;
    }
    public String getDraftType() {
        return this.draftType;
    }

    public ListPipelineDraftsRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListPipelineDraftsRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListPipelineDraftsRequest setPipelineName(String pipelineName) {
        this.pipelineName = pipelineName;
        return this;
    }
    public String getPipelineName() {
        return this.pipelineName;
    }

}
