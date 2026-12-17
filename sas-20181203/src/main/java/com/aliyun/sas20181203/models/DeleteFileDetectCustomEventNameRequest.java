// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DeleteFileDetectCustomEventNameRequest extends TeaModel {
    /**
     * <p>The list of threat label IDs.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("IdList")
    public java.util.List<Long> idList;

    public static DeleteFileDetectCustomEventNameRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteFileDetectCustomEventNameRequest self = new DeleteFileDetectCustomEventNameRequest();
        return TeaModel.build(map, self);
    }

    public DeleteFileDetectCustomEventNameRequest setIdList(java.util.List<Long> idList) {
        this.idList = idList;
        return this;
    }
    public java.util.List<Long> getIdList() {
        return this.idList;
    }

}
