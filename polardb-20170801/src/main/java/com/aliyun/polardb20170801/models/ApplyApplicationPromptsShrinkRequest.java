// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.polardb20170801.models;

import com.aliyun.tea.*;

public class ApplyApplicationPromptsShrinkRequest extends TeaModel {
    /**
     * <p>The application ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>pa-**************</p>
     */
    @NameInMap("ApplicationId")
    public String applicationId;

    /**
     * <p>The list of prompt IDs to disable. You must specify at least one non-empty list for EnabledPromptIds or DisabledPromptIds. Otherwise, the InvalidApplicationPromptId.Malformed error is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;papt-************&quot;]</p>
     */
    @NameInMap("DisabledPromptIds")
    public String disabledPromptIdsShrink;

    /**
     * <p>The list of prompt IDs to enable. You must specify at least one non-empty list for EnabledPromptIds or DisabledPromptIds. Otherwise, the InvalidApplicationPromptId.Malformed error is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;papt-************&quot;]</p>
     */
    @NameInMap("EnabledPromptIds")
    public String enabledPromptIdsShrink;

    public static ApplyApplicationPromptsShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        ApplyApplicationPromptsShrinkRequest self = new ApplyApplicationPromptsShrinkRequest();
        return TeaModel.build(map, self);
    }

    public ApplyApplicationPromptsShrinkRequest setApplicationId(String applicationId) {
        this.applicationId = applicationId;
        return this;
    }
    public String getApplicationId() {
        return this.applicationId;
    }

    public ApplyApplicationPromptsShrinkRequest setDisabledPromptIdsShrink(String disabledPromptIdsShrink) {
        this.disabledPromptIdsShrink = disabledPromptIdsShrink;
        return this;
    }
    public String getDisabledPromptIdsShrink() {
        return this.disabledPromptIdsShrink;
    }

    public ApplyApplicationPromptsShrinkRequest setEnabledPromptIdsShrink(String enabledPromptIdsShrink) {
        this.enabledPromptIdsShrink = enabledPromptIdsShrink;
        return this;
    }
    public String getEnabledPromptIdsShrink() {
        return this.enabledPromptIdsShrink;
    }

}
