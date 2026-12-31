// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class ListPipelineVersionsShrinkRequest extends TeaModel {
    /**
     * <p>The request context information.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Context")
    public String contextShrink;

    /**
     * <p>The tenant ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>30001011</p>
     */
    @NameInMap("OpTenantId")
    public Long opTenantId;

    /**
     * <p>The ID of the operating user.</p>
     * 
     * <strong>example:</strong>
     * <p>30001011</p>
     */
    @NameInMap("OpUserId")
    public String opUserId;

    /**
     * <p>The task identifier used to query submit records. You must specify one and only one of PipelineId, FileId, or NodeId.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("QueryId")
    public String queryIdShrink;

    public static ListPipelineVersionsShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        ListPipelineVersionsShrinkRequest self = new ListPipelineVersionsShrinkRequest();
        return TeaModel.build(map, self);
    }

    public ListPipelineVersionsShrinkRequest setContextShrink(String contextShrink) {
        this.contextShrink = contextShrink;
        return this;
    }
    public String getContextShrink() {
        return this.contextShrink;
    }

    public ListPipelineVersionsShrinkRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public ListPipelineVersionsShrinkRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

    public ListPipelineVersionsShrinkRequest setQueryIdShrink(String queryIdShrink) {
        this.queryIdShrink = queryIdShrink;
        return this;
    }
    public String getQueryIdShrink() {
        return this.queryIdShrink;
    }

}
