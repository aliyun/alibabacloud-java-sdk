// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class CreateSessionScanMessageRequest extends TeaModel {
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
    public java.util.List<String> referenceFileIds;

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
    public java.util.List<CreateSessionScanMessageRequestSegments> segments;

    /**
     * <p>The codes of referenced skills. You can specify up to 20 codes, which must be consistent with the ordered reference segments.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;sales-report&quot;]</p>
     */
    @NameInMap("skillCodes")
    public java.util.List<String> skillCodes;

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

    public static CreateSessionScanMessageRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateSessionScanMessageRequest self = new CreateSessionScanMessageRequest();
        return TeaModel.build(map, self);
    }

    public CreateSessionScanMessageRequest setAppToken(String appToken) {
        this.appToken = appToken;
        return this;
    }
    public String getAppToken() {
        return this.appToken;
    }

    public CreateSessionScanMessageRequest setConfirmationTurnId(String confirmationTurnId) {
        this.confirmationTurnId = confirmationTurnId;
        return this;
    }
    public String getConfirmationTurnId() {
        return this.confirmationTurnId;
    }

    public CreateSessionScanMessageRequest setContent(String content) {
        this.content = content;
        return this;
    }
    public String getContent() {
        return this.content;
    }

    public CreateSessionScanMessageRequest setOpsUserCode(String opsUserCode) {
        this.opsUserCode = opsUserCode;
        return this;
    }
    public String getOpsUserCode() {
        return this.opsUserCode;
    }

    public CreateSessionScanMessageRequest setOpsUserId(String opsUserId) {
        this.opsUserId = opsUserId;
        return this;
    }
    public String getOpsUserId() {
        return this.opsUserId;
    }

    public CreateSessionScanMessageRequest setReferenceFileIds(java.util.List<String> referenceFileIds) {
        this.referenceFileIds = referenceFileIds;
        return this;
    }
    public java.util.List<String> getReferenceFileIds() {
        return this.referenceFileIds;
    }

    public CreateSessionScanMessageRequest setRequestKey(String requestKey) {
        this.requestKey = requestKey;
        return this;
    }
    public String getRequestKey() {
        return this.requestKey;
    }

    public CreateSessionScanMessageRequest setSegments(java.util.List<CreateSessionScanMessageRequestSegments> segments) {
        this.segments = segments;
        return this;
    }
    public java.util.List<CreateSessionScanMessageRequestSegments> getSegments() {
        return this.segments;
    }

    public CreateSessionScanMessageRequest setSkillCodes(java.util.List<String> skillCodes) {
        this.skillCodes = skillCodes;
        return this;
    }
    public java.util.List<String> getSkillCodes() {
        return this.skillCodes;
    }

    public CreateSessionScanMessageRequest setTargetSkillCode(String targetSkillCode) {
        this.targetSkillCode = targetSkillCode;
        return this;
    }
    public String getTargetSkillCode() {
        return this.targetSkillCode;
    }

    public CreateSessionScanMessageRequest setTaskKey(String taskKey) {
        this.taskKey = taskKey;
        return this;
    }
    public String getTaskKey() {
        return this.taskKey;
    }

    public CreateSessionScanMessageRequest setTenantId(String tenantId) {
        this.tenantId = tenantId;
        return this;
    }
    public String getTenantId() {
        return this.tenantId;
    }

    public static class CreateSessionScanMessageRequestSegments extends TeaModel {
        /**
         * <p>The text content. This parameter cannot be empty and can contain up to 20,000 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>Summarize the reasons by position</p>
         */
        @NameInMap("content")
        public String content;

        /**
         * <p>The display name of the skill reference segment.</p>
         * 
         * <strong>example:</strong>
         * <p>Sales Report</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The unique code of the skill.</p>
         * 
         * <strong>example:</strong>
         * <p>sales-report</p>
         */
        @NameInMap("skillCode")
        public String skillCode;

        /**
         * <p>The type of the reference segment. Valid values: text: text. skill: skill.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>text</p>
         */
        @NameInMap("type")
        public String type;

        public static CreateSessionScanMessageRequestSegments build(java.util.Map<String, ?> map) throws Exception {
            CreateSessionScanMessageRequestSegments self = new CreateSessionScanMessageRequestSegments();
            return TeaModel.build(map, self);
        }

        public CreateSessionScanMessageRequestSegments setContent(String content) {
            this.content = content;
            return this;
        }
        public String getContent() {
            return this.content;
        }

        public CreateSessionScanMessageRequestSegments setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public CreateSessionScanMessageRequestSegments setSkillCode(String skillCode) {
            this.skillCode = skillCode;
            return this;
        }
        public String getSkillCode() {
            return this.skillCode;
        }

        public CreateSessionScanMessageRequestSegments setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

}
