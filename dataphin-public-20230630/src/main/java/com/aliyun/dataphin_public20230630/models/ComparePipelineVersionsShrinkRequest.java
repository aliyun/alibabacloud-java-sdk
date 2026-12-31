// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class ComparePipelineVersionsShrinkRequest extends TeaModel {
    /**
     * <p>Specifies the pipeline and version numbers to be compared. If only PipelineId is provided, the current draft and the online version are compared.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("CompareCommand")
    public String compareCommandShrink;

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
     * <p>The operator user ID.</p>
     * 
     * <strong>example:</strong>
     * <p>30001011</p>
     */
    @NameInMap("OpUserId")
    public String opUserId;

    public static ComparePipelineVersionsShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        ComparePipelineVersionsShrinkRequest self = new ComparePipelineVersionsShrinkRequest();
        return TeaModel.build(map, self);
    }

    public ComparePipelineVersionsShrinkRequest setCompareCommandShrink(String compareCommandShrink) {
        this.compareCommandShrink = compareCommandShrink;
        return this;
    }
    public String getCompareCommandShrink() {
        return this.compareCommandShrink;
    }

    public ComparePipelineVersionsShrinkRequest setContextShrink(String contextShrink) {
        this.contextShrink = contextShrink;
        return this;
    }
    public String getContextShrink() {
        return this.contextShrink;
    }

    public ComparePipelineVersionsShrinkRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public ComparePipelineVersionsShrinkRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

}
