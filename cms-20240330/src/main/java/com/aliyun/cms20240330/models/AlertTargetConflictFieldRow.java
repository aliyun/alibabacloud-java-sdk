// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class AlertTargetConflictFieldRow extends TeaModel {
    /**
     * <p>按检测时的真实内容比较；旧结果即使两侧遮罩值相同，本字段仍可能为 true。</p>
     */
    @NameInMap("different")
    public Boolean different;

    /**
     * <p>用于定位保存字段行的不透明引用；与 pathSegments 中的字段路径原文分开，不是业务值。</p>
     */
    @NameInMap("fieldRef")
    public String fieldRef;

    /**
     * <p>检测时保存的字段标签；新检测不脱敏，供纯文本渲染。</p>
     */
    @NameInMap("label")
    public String label;

    /**
     * <p>保存的左侧候选字段存在性、显示值和历史兼容遮罩标志；新检测保留原值及类型，masked 固定为 false。</p>
     */
    @NameInMap("left")
    public AlertTargetConflictFieldValue left;

    /**
     * <p>检测时保存的字段路径段，包含静态字段名与动态键原文；新检测不脱敏，不替换为安全别名。</p>
     */
    @NameInMap("pathSegments")
    public java.util.List<String> pathSegments;

    /**
     * <p>保存的右侧候选字段存在性、显示值和历史兼容遮罩标志；新检测保留原值及类型，masked 固定为 false。</p>
     */
    @NameInMap("right")
    public AlertTargetConflictFieldValue right;

    public static AlertTargetConflictFieldRow build(java.util.Map<String, ?> map) throws Exception {
        AlertTargetConflictFieldRow self = new AlertTargetConflictFieldRow();
        return TeaModel.build(map, self);
    }

    public AlertTargetConflictFieldRow setDifferent(Boolean different) {
        this.different = different;
        return this;
    }
    public Boolean getDifferent() {
        return this.different;
    }

    public AlertTargetConflictFieldRow setFieldRef(String fieldRef) {
        this.fieldRef = fieldRef;
        return this;
    }
    public String getFieldRef() {
        return this.fieldRef;
    }

    public AlertTargetConflictFieldRow setLabel(String label) {
        this.label = label;
        return this;
    }
    public String getLabel() {
        return this.label;
    }

    public AlertTargetConflictFieldRow setLeft(AlertTargetConflictFieldValue left) {
        this.left = left;
        return this;
    }
    public AlertTargetConflictFieldValue getLeft() {
        return this.left;
    }

    public AlertTargetConflictFieldRow setPathSegments(java.util.List<String> pathSegments) {
        this.pathSegments = pathSegments;
        return this;
    }
    public java.util.List<String> getPathSegments() {
        return this.pathSegments;
    }

    public AlertTargetConflictFieldRow setRight(AlertTargetConflictFieldValue right) {
        this.right = right;
        return this;
    }
    public AlertTargetConflictFieldValue getRight() {
        return this.right;
    }

}
