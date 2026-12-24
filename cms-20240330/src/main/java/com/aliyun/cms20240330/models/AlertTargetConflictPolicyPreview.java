// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class AlertTargetConflictPolicyPreview extends TeaModel {
    /**
     * <p>CREATE_OBS、UPDATE_OBS、KEEP_OBS、REQUIRES_REVIEW；未能确定动作时为 null。类型不可修改的已批准分支为 KEEP_OBS，并附 TYPE_IMMUTABLE_KEEP_OBS 警告。</p>
     * 
     * <strong>if can be null:</strong>
     * <p>true</p>
     */
    @NameInMap("action")
    public String action;

    /**
     * <p>真实字符串数组，完整保留期望配置的等价候选引用，绑定当前版本同一对象；未能确定时允许 null，不字符串化、不以实际保留引用替代。</p>
     * 
     * <strong>if can be null:</strong>
     * <p>true</p>
     */
    @NameInMap("desiredCandidateRefs")
    public java.util.List<String> desiredCandidateRefs;

    /**
     * <p>可确定的期望配置来源 CMS、ARMS、OBS；用于与内容等价不写、类型约束保留 OBS 的实际结果区分，未确定时为 null。</p>
     * 
     * <strong>if can be null:</strong>
     * <p>true</p>
     */
    @NameInMap("desiredSource")
    public String desiredSource;

    /**
     * <p>使用回退时为 KEEP_LATEST；未回退为 null，不补默认值掩盖未决。</p>
     * 
     * <strong>if can be null:</strong>
     * <p>true</p>
     */
    @NameInMap("fallbackPolicy")
    public String fallbackPolicy;

    /**
     * <p>布尔值，仅完整输入确认首选来源缺失才为 true；首选存在但矛盾、解析失败或不可写不能当作缺失回退。</p>
     */
    @NameInMap("fallbackUsed")
    public Boolean fallbackUsed;

    /**
     * <p>当前结果中的不透明目标身份键，与原 List/Get 的对象关联；不是裸标识、物理行 ID 或授权凭据。</p>
     */
    @NameInMap("objectKey")
    public String objectKey;

    /**
     * <p>CONTACT、CONTACT_GROUP、ALERT_ROBOT、WEBHOOK；不包含排班，同标识不同类型或 custom 为独立身份。</p>
     */
    @NameInMap("objectType")
    public String objectType;

    /**
     * <p>ISO 8601 格式，包含时区；本身份最后完整评估时间，切换策略不更新该时间。</p>
     */
    @NameInMap("observedAt")
    public String observedAt;

    /**
     * <p>首选策略对应 CMS、ARMS 或 OBS；KEEP_LATEST 无单一首选或无法确定时为 null，不把 CMS 源枚举改为 CMS1.0。</p>
     * 
     * <strong>if can be null:</strong>
     * <p>true</p>
     */
    @NameInMap("preferredSource")
    public String preferredSource;

    /**
     * <p>安全警告码，例如 CONFIG_QUALITY、TYPE_IMMUTABLE_KEEP_OBS；无警告为 null。策略可确定保留不代表质量已解决。</p>
     * 
     * <strong>if can be null:</strong>
     * <p>true</p>
     */
    @NameInMap("qualityWarning")
    public String qualityWarning;

    /**
     * <p>后端保存的安全决策码，例如 PREFERRED_SOURCE_PRESENT、PREFERRED_SOURCE_ABSENT、CONTENT_EQUAL、DIRECT_ROBOT_PREFERRED、SAME_SOURCE_DIFFERENCE、SAME_SOURCE_TIME_AMBIGUOUS、RESULT_REDETECTION_REQUIRED。不在页面复制策略算法。</p>
     */
    @NameInMap("reason")
    public String reason;

    /**
     * <p>真实字符串数组，保留所有等价原点，引用必须属于当前结果同一对象候选集。无法确定时允许 null；空数组不表示删除成功，不转为 JSON 字符串。</p>
     * 
     * <strong>if can be null:</strong>
     * <p>true</p>
     */
    @NameInMap("retainedCandidateRefs")
    public java.util.List<String> retainedCandidateRefs;

    /**
     * <p>CMS、ARMS、OBS；KEEP_OBS 指向实际保持不写的 OBS。表示配置来源而非物理权威表，无法确定时为 null。</p>
     * 
     * <strong>if can be null:</strong>
     * <p>true</p>
     */
    @NameInMap("retainedSource")
    public String retainedSource;

    /**
     * <p>AVAILABLE：该条决策可准确表达；UNAVAILABLE：依据缺失或候选未决，不任选第一条；NOT_ENABLED：能力未启用。AVAILABLE 不代表整户迁移或 VERIFY 通过。</p>
     */
    @NameInMap("state")
    public String state;

    public static AlertTargetConflictPolicyPreview build(java.util.Map<String, ?> map) throws Exception {
        AlertTargetConflictPolicyPreview self = new AlertTargetConflictPolicyPreview();
        return TeaModel.build(map, self);
    }

    public AlertTargetConflictPolicyPreview setAction(String action) {
        this.action = action;
        return this;
    }
    public String getAction() {
        return this.action;
    }

    public AlertTargetConflictPolicyPreview setDesiredCandidateRefs(java.util.List<String> desiredCandidateRefs) {
        this.desiredCandidateRefs = desiredCandidateRefs;
        return this;
    }
    public java.util.List<String> getDesiredCandidateRefs() {
        return this.desiredCandidateRefs;
    }

    public AlertTargetConflictPolicyPreview setDesiredSource(String desiredSource) {
        this.desiredSource = desiredSource;
        return this;
    }
    public String getDesiredSource() {
        return this.desiredSource;
    }

    public AlertTargetConflictPolicyPreview setFallbackPolicy(String fallbackPolicy) {
        this.fallbackPolicy = fallbackPolicy;
        return this;
    }
    public String getFallbackPolicy() {
        return this.fallbackPolicy;
    }

    public AlertTargetConflictPolicyPreview setFallbackUsed(Boolean fallbackUsed) {
        this.fallbackUsed = fallbackUsed;
        return this;
    }
    public Boolean getFallbackUsed() {
        return this.fallbackUsed;
    }

    public AlertTargetConflictPolicyPreview setObjectKey(String objectKey) {
        this.objectKey = objectKey;
        return this;
    }
    public String getObjectKey() {
        return this.objectKey;
    }

    public AlertTargetConflictPolicyPreview setObjectType(String objectType) {
        this.objectType = objectType;
        return this;
    }
    public String getObjectType() {
        return this.objectType;
    }

    public AlertTargetConflictPolicyPreview setObservedAt(String observedAt) {
        this.observedAt = observedAt;
        return this;
    }
    public String getObservedAt() {
        return this.observedAt;
    }

    public AlertTargetConflictPolicyPreview setPreferredSource(String preferredSource) {
        this.preferredSource = preferredSource;
        return this;
    }
    public String getPreferredSource() {
        return this.preferredSource;
    }

    public AlertTargetConflictPolicyPreview setQualityWarning(String qualityWarning) {
        this.qualityWarning = qualityWarning;
        return this;
    }
    public String getQualityWarning() {
        return this.qualityWarning;
    }

    public AlertTargetConflictPolicyPreview setReason(String reason) {
        this.reason = reason;
        return this;
    }
    public String getReason() {
        return this.reason;
    }

    public AlertTargetConflictPolicyPreview setRetainedCandidateRefs(java.util.List<String> retainedCandidateRefs) {
        this.retainedCandidateRefs = retainedCandidateRefs;
        return this;
    }
    public java.util.List<String> getRetainedCandidateRefs() {
        return this.retainedCandidateRefs;
    }

    public AlertTargetConflictPolicyPreview setRetainedSource(String retainedSource) {
        this.retainedSource = retainedSource;
        return this;
    }
    public String getRetainedSource() {
        return this.retainedSource;
    }

    public AlertTargetConflictPolicyPreview setState(String state) {
        this.state = state;
        return this;
    }
    public String getState() {
        return this.state;
    }

}
