// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aiad20261022.models;

import com.aliyun.tea.*;

public class ConfirmUploadRequest extends TeaModel {
    /**
     * <p>The upload record ID, which can be used to confirm the upload or reference the file.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>upl_5811457b1f3949239c7183159b67a2ec</p>
     */
    @NameInMap("UploadRecordId")
    public String uploadRecordId;

    public static ConfirmUploadRequest build(java.util.Map<String, ?> map) throws Exception {
        ConfirmUploadRequest self = new ConfirmUploadRequest();
        return TeaModel.build(map, self);
    }

    public ConfirmUploadRequest setUploadRecordId(String uploadRecordId) {
        this.uploadRecordId = uploadRecordId;
        return this;
    }
    public String getUploadRecordId() {
        return this.uploadRecordId;
    }

}
