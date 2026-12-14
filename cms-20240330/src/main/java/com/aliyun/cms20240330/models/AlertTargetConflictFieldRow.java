// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class AlertTargetConflictFieldRow extends TeaModel {
    /**
     * <p>Indicates whether the actual content differs based on the comparison at the time of detection. For legacy results, this field may still be true even if the masked values on both sides are identical.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("different")
    public Boolean different;

    /**
     * <p>The opaque reference used to locate the saved field row. It is separate from the original field path text in pathSegments and is not a business value.</p>
     * 
     * <strong>example:</strong>
     * <p>config.url</p>
     */
    @NameInMap("fieldRef")
    public String fieldRef;

    /**
     * <p>The field label saved during detection. New detections are not masked and are used for plain text rendering.</p>
     * 
     * <strong>example:</strong>
     * <p>Webhook URL</p>
     */
    @NameInMap("label")
    public String label;

    /**
     * <p>The saved existence, display value, and legacy-compatible masking flag of the left candidate field. New detections retain the original value and type, and the masked flag is fixed to false.</p>
     */
    @NameInMap("left")
    public AlertTargetConflictFieldValue left;

    /**
     * <p>The field path segments saved during detection, which include static field names and original dynamic keys. New detections are not masked or replaced with secure aliases.</p>
     */
    @NameInMap("pathSegments")
    public java.util.List<String> pathSegments;

    /**
     * <p>The saved existence, display value, and legacy-compatible masking flag of the right candidate field. New detections retain the original value and type, and the masked flag is fixed to false.</p>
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
