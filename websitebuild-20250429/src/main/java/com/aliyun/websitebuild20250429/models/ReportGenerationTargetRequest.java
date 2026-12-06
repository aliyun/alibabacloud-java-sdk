// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class ReportGenerationTargetRequest extends TeaModel {
    /**
     * <p>The ID of the business instance to which the generation task belongs. Required. The value must be 1 to 96 characters in length and can contain letters, digits, periods, underscores, colons, and hyphens.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>WS20261206090000000001</p>
     */
    @NameInMap("BizId")
    public String bizId;

    /**
     * <p>The event ID. It is used only for event association and can vary across different retries of the same task. Required. The value must be 1 to 96 characters in length and can contain letters, digits, periods, underscores, colons, and hyphens.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>event-20261206-001</p>
     */
    @NameInMap("EventId")
    public String eventId;

    /**
     * <p>The target of the generation task. Required. Valid values: WXZ_1_0 and YUNQI_NATIVE.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>YUNQI_NATIVE</p>
     */
    @NameInMap("GenerationTarget")
    public String generationTarget;

    /**
     * <p>The ID of the partner application bound to the business instance in the current environment. Required. The value must be 1 to 96 characters in length and can contain letters, digits, periods, underscores, colons, and hyphens.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>app-example-001</p>
     */
    @NameInMap("ProviderAppId")
    public String providerAppId;

    /**
     * <p>The ID of the generation task in the partner application. Keep this value consistent during retries. Required. The value must be 1 to 96 characters in length and can contain letters, digits, periods, underscores, colons, and hyphens.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>generation-task-001</p>
     */
    @NameInMap("ProviderTaskId")
    public String providerTaskId;

    public static ReportGenerationTargetRequest build(java.util.Map<String, ?> map) throws Exception {
        ReportGenerationTargetRequest self = new ReportGenerationTargetRequest();
        return TeaModel.build(map, self);
    }

    public ReportGenerationTargetRequest setBizId(String bizId) {
        this.bizId = bizId;
        return this;
    }
    public String getBizId() {
        return this.bizId;
    }

    public ReportGenerationTargetRequest setEventId(String eventId) {
        this.eventId = eventId;
        return this;
    }
    public String getEventId() {
        return this.eventId;
    }

    public ReportGenerationTargetRequest setGenerationTarget(String generationTarget) {
        this.generationTarget = generationTarget;
        return this;
    }
    public String getGenerationTarget() {
        return this.generationTarget;
    }

    public ReportGenerationTargetRequest setProviderAppId(String providerAppId) {
        this.providerAppId = providerAppId;
        return this;
    }
    public String getProviderAppId() {
        return this.providerAppId;
    }

    public ReportGenerationTargetRequest setProviderTaskId(String providerTaskId) {
        this.providerTaskId = providerTaskId;
        return this;
    }
    public String getProviderTaskId() {
        return this.providerTaskId;
    }

}
