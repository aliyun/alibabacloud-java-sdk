// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aiad20261022.models;

import com.aliyun.tea.*;

public class ConfirmUploadRequest extends TeaModel {
    /**
     * <p>上传记录业务句柄；值是服务端返回的字符串，不是自增主键。</p>
     * <p>This parameter is required.</p>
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
