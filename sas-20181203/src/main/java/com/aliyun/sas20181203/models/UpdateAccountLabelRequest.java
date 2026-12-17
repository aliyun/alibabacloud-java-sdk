// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class UpdateAccountLabelRequest extends TeaModel {
    /**
     * <p>The label series, which serves as the label key. Known valid values:</p>
     * <ul>
     * <li><strong>SasTest</strong>: The label series for users in the public preview of attack surface management.</li>
     * <li><strong>CaasmTask</strong>: The label series for users who have run CAASM tasks.
     * The set of valid values is managed by dynamic configurations. The actual values are subject to the server.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>SasTest</p>
     */
    @NameInMap("LabelSeries")
    public String labelSeries;

    /**
     * <p>The list of label values. This parameter is used together with LabelSeries. You can specify up to 100 label values.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("LabelTypes")
    public java.util.List<String> labelTypes;

    /**
     * <p>The operation type. Valid values:</p>
     * <ul>
     * <li><strong>create</strong>: Creates a label.</li>
     * <li><strong>delete</strong>: Deletes a label.
     * The values are case-insensitive. If you specify other values, an invalid parameter error is returned.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>create</p>
     */
    @NameInMap("Operation")
    public String operation;

    public static UpdateAccountLabelRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateAccountLabelRequest self = new UpdateAccountLabelRequest();
        return TeaModel.build(map, self);
    }

    public UpdateAccountLabelRequest setLabelSeries(String labelSeries) {
        this.labelSeries = labelSeries;
        return this;
    }
    public String getLabelSeries() {
        return this.labelSeries;
    }

    public UpdateAccountLabelRequest setLabelTypes(java.util.List<String> labelTypes) {
        this.labelTypes = labelTypes;
        return this;
    }
    public java.util.List<String> getLabelTypes() {
        return this.labelTypes;
    }

    public UpdateAccountLabelRequest setOperation(String operation) {
        this.operation = operation;
        return this;
    }
    public String getOperation() {
        return this.operation;
    }

}
