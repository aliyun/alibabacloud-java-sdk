// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class AlertTargetConflictQualityIssue extends TeaModel {
    /**
     * <p>发生配置质量问题的安全候选引用。</p>
     */
    @NameInMap("candidateRef")
    public String candidateRef;

    /**
     * <p>关联字段的安全不透明引用，可为空。</p>
     */
    @NameInMap("fieldRef")
    public String fieldRef;

    /**
     * <p>新检测原样保存并返回业务标识，不脱敏。</p>
     */
    @NameInMap("identifier")
    public String identifier;

    /**
     * <p>安全配置质量规则码，不包含原始配置或解析异常。</p>
     */
    @NameInMap("issueCode")
    public String issueCode;

    /**
     * <p>绑定当前版本的不透明质量提示键。</p>
     */
    @NameInMap("issueKey")
    public String issueKey;

    /**
     * <p>安全通用说明，不包含 URL、动态敏感键、凭证或原始配置。</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>新检测原样保存并返回对象名称，不脱敏；按纯文本展示。</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>关联目标身份的不透明键，不证明本对象同时有内容冲突。</p>
     */
    @NameInMap("objectKey")
    public String objectKey;

    /**
     * <p>CONTACT、CONTACT_GROUP、ALERT_ROBOT 或 WEBHOOK。</p>
     */
    @NameInMap("objectType")
    public String objectType;

    /**
     * <p>ISO 8601 格式，包含时区；生成本提示的完整观察时间。</p>
     */
    @NameInMap("observedAt")
    public String observedAt;

    /**
     * <p>区分独立对象和联系人派生产物的安全原点类型。</p>
     */
    @NameInMap("originKind")
    public String originKind;

    /**
     * <p>本轮读取的 CMS/ARMS 来源或其派生产物；不驱动 OBS-only 质量扫描。</p>
     */
    @NameInMap("source")
    public String source;

    public static AlertTargetConflictQualityIssue build(java.util.Map<String, ?> map) throws Exception {
        AlertTargetConflictQualityIssue self = new AlertTargetConflictQualityIssue();
        return TeaModel.build(map, self);
    }

    public AlertTargetConflictQualityIssue setCandidateRef(String candidateRef) {
        this.candidateRef = candidateRef;
        return this;
    }
    public String getCandidateRef() {
        return this.candidateRef;
    }

    public AlertTargetConflictQualityIssue setFieldRef(String fieldRef) {
        this.fieldRef = fieldRef;
        return this;
    }
    public String getFieldRef() {
        return this.fieldRef;
    }

    public AlertTargetConflictQualityIssue setIdentifier(String identifier) {
        this.identifier = identifier;
        return this;
    }
    public String getIdentifier() {
        return this.identifier;
    }

    public AlertTargetConflictQualityIssue setIssueCode(String issueCode) {
        this.issueCode = issueCode;
        return this;
    }
    public String getIssueCode() {
        return this.issueCode;
    }

    public AlertTargetConflictQualityIssue setIssueKey(String issueKey) {
        this.issueKey = issueKey;
        return this;
    }
    public String getIssueKey() {
        return this.issueKey;
    }

    public AlertTargetConflictQualityIssue setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public AlertTargetConflictQualityIssue setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public AlertTargetConflictQualityIssue setObjectKey(String objectKey) {
        this.objectKey = objectKey;
        return this;
    }
    public String getObjectKey() {
        return this.objectKey;
    }

    public AlertTargetConflictQualityIssue setObjectType(String objectType) {
        this.objectType = objectType;
        return this;
    }
    public String getObjectType() {
        return this.objectType;
    }

    public AlertTargetConflictQualityIssue setObservedAt(String observedAt) {
        this.observedAt = observedAt;
        return this;
    }
    public String getObservedAt() {
        return this.observedAt;
    }

    public AlertTargetConflictQualityIssue setOriginKind(String originKind) {
        this.originKind = originKind;
        return this;
    }
    public String getOriginKind() {
        return this.originKind;
    }

    public AlertTargetConflictQualityIssue setSource(String source) {
        this.source = source;
        return this;
    }
    public String getSource() {
        return this.source;
    }

}
