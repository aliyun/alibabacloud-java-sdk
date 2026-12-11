// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hbr20170908.models;

import com.aliyun.tea.*;

public class DeleteBackupClientResourceRequest extends TeaModel {
    /**
     * <p>The list of client IDs. You can specify up to 100 client IDs. The actual data type of this parameter is a list of strings. Specify the value in JSON array format, such as [&quot;c-xxx1&quot;,&quot;c-xxx2&quot;]. If you specify the value in object format, a BadRequest error is returned.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;c-********&quot;]</p>
     */
    @NameInMap("ClientIds")
    @Deprecated
    public java.util.Map<String, ?> clientIds;

    public static DeleteBackupClientResourceRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteBackupClientResourceRequest self = new DeleteBackupClientResourceRequest();
        return TeaModel.build(map, self);
    }

    @Deprecated
    public DeleteBackupClientResourceRequest setClientIds(java.util.Map<String, ?> clientIds) {
        this.clientIds = clientIds;
        return this;
    }
    public java.util.Map<String, ?> getClientIds() {
        return this.clientIds;
    }

}
