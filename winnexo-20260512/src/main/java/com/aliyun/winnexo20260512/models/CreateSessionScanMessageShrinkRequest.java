// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class CreateSessionScanMessageShrinkRequest extends TeaModel {
    /**
     * <p>The platform application token issued by the console. If this parameter is passed, the operation is executed as the user specified by opsUserId or opsUserCode.</p>
     * 
     * <strong>example:</strong>
     * <p>wn_app_xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx</p>
     */
    @NameInMap("appToken")
    public String appToken;

    /**
     * <p>The ID of the turn from which the candidate originates when confirming a credit skill candidate. You must also pass the target skill code.</p>
     * 
     * <strong>example:</strong>
     * <p>gen-01</p>
     */
    @NameInMap("confirmationTurnId")
    public String confirmationTurnId;

    /**
     * <p>The text content. This parameter cannot be empty and can contain up to 20,000 characters.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Summarize the reasons by position</p>
     */
    @NameInMap("content")
    public String content;

    /**
     * <p>The proxy user identifier, which corresponds to the identifier configured in the application credentials (winnexo_uid, source_uid, or user attribute code). Pass either this parameter or opsUserId. If both are passed, opsUserId takes precedence.</p>
     * 
     * <strong>example:</strong>
     * <p>alice</p>
     */
    @NameInMap("opsUserCode")
    public String opsUserCode;

    /**
     * <p>The proxy user identifier, which corresponds to the identifier configured in the application credentials (winnexo_uid, source_uid, or user attribute code). Pass either this parameter or opsUserCode. If both are passed, opsUserId takes precedence.</p>
     * 
     * <strong>example:</strong>
     * <p>10001</p>
     */
    @NameInMap("opsUserId")
    public String opsUserId;

    /**
     * <p>The IDs of accessible reference files. You can specify up to 20 IDs.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;file-01&quot;]</p>
     */
    @NameInMap("referenceFileIds")
    public String referenceFileIdsShrink;

    /**
     * <p>The idempotency key for the same submission, which must be 1 to 128 characters in length. Use the original value for retries and a new value for new operations.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>b67af4b4-23e9-4384-8bb1-1199fd2b67c4</p>
     */
    @NameInMap("requestKey")
    public String requestKey;

    /**
     * <p>The ordered text and skill reference segments. You can specify up to 100 segments.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;type&quot;:&quot;text&quot;,&quot;content&quot;:&quot;Summarize the reasons by position&quot;}]</p>
     */
    @NameInMap("segments")
    public String segmentsShrink;

    /**
     * <p>The codes of referenced skills. You can specify up to 20 codes, which must be consistent with the ordered reference segments.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;sales-report&quot;]</p>
     */
    @NameInMap("skillCodes")
    public String skillCodesShrink;

    /**
     * <p>The code of the skill to be analyzed. This parameter can be specified only for credit analysis.</p>
     * 
     * <strong>example:</strong>
     * <p>sales-report</p>
     */
    @NameInMap("targetSkillCode")
    public String targetSkillCode;

    /**
     * <p>The execution ID of a scan, which is returned by the run operation or the execution record list.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>SCAN-20261214-0123456789ab</p>
     */
    @NameInMap("taskKey")
    public String taskKey;

    /**
     * <p>The tenant ID. This is a common parameter. If this parameter is not specified, the default tenant of the caller is used.</p>
     * 
     * <strong>example:</strong>
     * <p>10000</p>
     */
    @NameInMap("tenantId")
    public String tenantId;

    public static CreateSessionScanMessageShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateSessionScanMessageShrinkRequest self = new CreateSessionScanMessageShrinkRequest();
        return TeaModel.build(map, self);
    }

    public CreateSessionScanMessageShrinkRequest setAppToken(String appToken) {
        this.appToken = appToken;
        return this;
    }
    public String getAppToken() {
        return this.appToken;
    }

    public CreateSessionScanMessageShrinkRequest setConfirmationTurnId(String confirmationTurnId) {
        this.confirmationTurnId = confirmationTurnId;
        return this;
    }
    public String getConfirmationTurnId() {
        return this.confirmationTurnId;
    }

    public CreateSessionScanMessageShrinkRequest setContent(String content) {
        this.content = content;
        return this;
    }
    public String getContent() {
        return this.content;
    }

    public CreateSessionScanMessageShrinkRequest setOpsUserCode(String opsUserCode) {
        this.opsUserCode = opsUserCode;
        return this;
    }
    public String getOpsUserCode() {
        return this.opsUserCode;
    }

    public CreateSessionScanMessageShrinkRequest setOpsUserId(String opsUserId) {
        this.opsUserId = opsUserId;
        return this;
    }
    public String getOpsUserId() {
        return this.opsUserId;
    }

    public CreateSessionScanMessageShrinkRequest setReferenceFileIdsShrink(String referenceFileIdsShrink) {
        this.referenceFileIdsShrink = referenceFileIdsShrink;
        return this;
    }
    public String getReferenceFileIdsShrink() {
        return this.referenceFileIdsShrink;
    }

    public CreateSessionScanMessageShrinkRequest setRequestKey(String requestKey) {
        this.requestKey = requestKey;
        return this;
    }
    public String getRequestKey() {
        return this.requestKey;
    }

    public CreateSessionScanMessageShrinkRequest setSegmentsShrink(String segmentsShrink) {
        this.segmentsShrink = segmentsShrink;
        return this;
    }
    public String getSegmentsShrink() {
        return this.segmentsShrink;
    }

    public CreateSessionScanMessageShrinkRequest setSkillCodesShrink(String skillCodesShrink) {
        this.skillCodesShrink = skillCodesShrink;
        return this;
    }
    public String getSkillCodesShrink() {
        return this.skillCodesShrink;
    }

    public CreateSessionScanMessageShrinkRequest setTargetSkillCode(String targetSkillCode) {
        this.targetSkillCode = targetSkillCode;
        return this;
    }
    public String getTargetSkillCode() {
        return this.targetSkillCode;
    }

    public CreateSessionScanMessageShrinkRequest setTaskKey(String taskKey) {
        this.taskKey = taskKey;
        return this;
    }
    public String getTaskKey() {
        return this.taskKey;
    }

    public CreateSessionScanMessageShrinkRequest setTenantId(String tenantId) {
        this.tenantId = tenantId;
        return this;
    }
    public String getTenantId() {
        return this.tenantId;
    }

}
