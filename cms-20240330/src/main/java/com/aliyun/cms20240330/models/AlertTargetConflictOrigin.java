// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class AlertTargetConflictOrigin extends TeaModel {
    /**
     * <p>ISO 8601 格式，包含时区；不是同步完成时间，可为空。</p>
     */
    @NameInMap("gmtModified")
    public String gmtModified;

    /**
     * <p>新检测原样保存并返回原点业务标识，不脱敏，不返回物理行 ID。</p>
     */
    @NameInMap("identifier")
    public String identifier;

    /**
     * <p>新检测原样保存并返回原点名称，不脱敏；按纯文本展示。</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>独立对象或派生对象的原点类型，例如 DIRECT_WEBHOOK、CONTACT_CALLBACK。</p>
     */
    @NameInMap("originKind")
    public String originKind;

    public static AlertTargetConflictOrigin build(java.util.Map<String, ?> map) throws Exception {
        AlertTargetConflictOrigin self = new AlertTargetConflictOrigin();
        return TeaModel.build(map, self);
    }

    public AlertTargetConflictOrigin setGmtModified(String gmtModified) {
        this.gmtModified = gmtModified;
        return this;
    }
    public String getGmtModified() {
        return this.gmtModified;
    }

    public AlertTargetConflictOrigin setIdentifier(String identifier) {
        this.identifier = identifier;
        return this;
    }
    public String getIdentifier() {
        return this.identifier;
    }

    public AlertTargetConflictOrigin setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public AlertTargetConflictOrigin setOriginKind(String originKind) {
        this.originKind = originKind;
        return this;
    }
    public String getOriginKind() {
        return this.originKind;
    }

}
