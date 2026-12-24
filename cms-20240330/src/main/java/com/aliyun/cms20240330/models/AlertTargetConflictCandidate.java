// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class AlertTargetConflictCandidate extends TeaModel {
    /**
     * <p>绑定当前结果版本和 ObjectKey 的不透明引用，不是长期业务 ID 或授权凭据。</p>
     */
    @NameInMap("candidateRef")
    public String candidateRef;

    /**
     * <p>ISO 8601 格式，包含时区；按实际数据库时区和精度解释，不是 DTS 追平时间，可为空。</p>
     */
    @NameInMap("gmtModified")
    public String gmtModified;

    /**
     * <p>新检测原样保存并返回本候选的原标识变体，不脱敏，不用于替代不透明 ObjectKey。</p>
     */
    @NameInMap("identifier")
    public String identifier;

    /**
     * <p>新检测原样保存并返回候选名称，不脱敏；按纯文本展示，不执行其中的 HTML。</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>ISO 8601 格式，包含时区；本次检测最后完整观察该候选的时间。</p>
     */
    @NameInMap("observedAt")
    public String observedAt;

    /**
     * <p>例如 DIRECT_WEBHOOK、CONTACT_CALLBACK；区分独立对象与联系人派生产物。</p>
     */
    @NameInMap("originKind")
    public String originKind;

    /**
     * <p>等价候选可以保留多个原点；新检测的原点业务标识与名称原样保存并返回，不脱敏，不返回物理行 ID。</p>
     */
    @NameInMap("origins")
    public java.util.List<AlertTargetConflictOrigin> origins;

    /**
     * <p>CMS、ARMS 或 OBS；是结果元数据，不是可选择检测范围的客户入参。</p>
     */
    @NameInMap("source")
    public String source;

    public static AlertTargetConflictCandidate build(java.util.Map<String, ?> map) throws Exception {
        AlertTargetConflictCandidate self = new AlertTargetConflictCandidate();
        return TeaModel.build(map, self);
    }

    public AlertTargetConflictCandidate setCandidateRef(String candidateRef) {
        this.candidateRef = candidateRef;
        return this;
    }
    public String getCandidateRef() {
        return this.candidateRef;
    }

    public AlertTargetConflictCandidate setGmtModified(String gmtModified) {
        this.gmtModified = gmtModified;
        return this;
    }
    public String getGmtModified() {
        return this.gmtModified;
    }

    public AlertTargetConflictCandidate setIdentifier(String identifier) {
        this.identifier = identifier;
        return this;
    }
    public String getIdentifier() {
        return this.identifier;
    }

    public AlertTargetConflictCandidate setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public AlertTargetConflictCandidate setObservedAt(String observedAt) {
        this.observedAt = observedAt;
        return this;
    }
    public String getObservedAt() {
        return this.observedAt;
    }

    public AlertTargetConflictCandidate setOriginKind(String originKind) {
        this.originKind = originKind;
        return this;
    }
    public String getOriginKind() {
        return this.originKind;
    }

    public AlertTargetConflictCandidate setOrigins(java.util.List<AlertTargetConflictOrigin> origins) {
        this.origins = origins;
        return this;
    }
    public java.util.List<AlertTargetConflictOrigin> getOrigins() {
        return this.origins;
    }

    public AlertTargetConflictCandidate setSource(String source) {
        this.source = source;
        return this;
    }
    public String getSource() {
        return this.source;
    }

}
