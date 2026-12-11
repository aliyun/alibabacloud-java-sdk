// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hbr20170908.models;

import com.aliyun.tea.*;

public class DeleteBackupClientResourceShrinkRequest extends TeaModel {
    /**
     * <p>The list of client IDs. You can specify up to 100 client IDs. The actual data type of this parameter is a list of strings. Specify the value in JSON array format, such as [&quot;c-xxx1&quot;,&quot;c-xxx2&quot;]. If you specify the value in object format, a BadRequest error is returned.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;c-********&quot;]</p>
     */
    @NameInMap("ClientIds")
    @Deprecated
    public String clientIdsShrink;

    public static DeleteBackupClientResourceShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteBackupClientResourceShrinkRequest self = new DeleteBackupClientResourceShrinkRequest();
        return TeaModel.build(map, self);
    }

    @Deprecated
    public DeleteBackupClientResourceShrinkRequest setClientIdsShrink(String clientIdsShrink) {
        this.clientIdsShrink = clientIdsShrink;
        return this;
    }
    public String getClientIdsShrink() {
        return this.clientIdsShrink;
    }

}
