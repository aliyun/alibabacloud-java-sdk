// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class ModelSelectionDelta extends TeaModel {
    /**
     * <p>The actual source model IDs to add to the unique ModelAPI. Already selected IDs are not added again.</p>
     */
    @NameInMap("addModelCardIds")
    public java.util.List<String> addModelCardIds;

    /**
     * <p>The model group IDs to add to the enabled scope. The models are enabled based on the current members of the group.</p>
     */
    @NameInMap("addModelGroupIds")
    public java.util.List<String> addModelGroupIds;

    /**
     * <p>The model IDs for which to disable direct invocation entry points. Other models can still use them as fallbacks or logical model targets.</p>
     */
    @NameInMap("closeModelCardIds")
    public java.util.List<String> closeModelCardIds;

    /**
     * <p>The actual source model IDs to remove from the unique ModelAPI. This does not delete the models from the source, and you cannot clear the API or remove fallback models that are still referenced by other entry points.</p>
     */
    @NameInMap("removeModelCardIds")
    public java.util.List<String> removeModelCardIds;

    /**
     * <p>The model group IDs to remove from the enabled scope. Models that are still included in other selections remain enabled.</p>
     */
    @NameInMap("removeModelGroupIds")
    public java.util.List<String> removeModelGroupIds;

    public static ModelSelectionDelta build(java.util.Map<String, ?> map) throws Exception {
        ModelSelectionDelta self = new ModelSelectionDelta();
        return TeaModel.build(map, self);
    }

    public ModelSelectionDelta setAddModelCardIds(java.util.List<String> addModelCardIds) {
        this.addModelCardIds = addModelCardIds;
        return this;
    }
    public java.util.List<String> getAddModelCardIds() {
        return this.addModelCardIds;
    }

    public ModelSelectionDelta setAddModelGroupIds(java.util.List<String> addModelGroupIds) {
        this.addModelGroupIds = addModelGroupIds;
        return this;
    }
    public java.util.List<String> getAddModelGroupIds() {
        return this.addModelGroupIds;
    }

    public ModelSelectionDelta setCloseModelCardIds(java.util.List<String> closeModelCardIds) {
        this.closeModelCardIds = closeModelCardIds;
        return this;
    }
    public java.util.List<String> getCloseModelCardIds() {
        return this.closeModelCardIds;
    }

    public ModelSelectionDelta setRemoveModelCardIds(java.util.List<String> removeModelCardIds) {
        this.removeModelCardIds = removeModelCardIds;
        return this;
    }
    public java.util.List<String> getRemoveModelCardIds() {
        return this.removeModelCardIds;
    }

    public ModelSelectionDelta setRemoveModelGroupIds(java.util.List<String> removeModelGroupIds) {
        this.removeModelGroupIds = removeModelGroupIds;
        return this;
    }
    public java.util.List<String> getRemoveModelGroupIds() {
        return this.removeModelGroupIds;
    }

}
