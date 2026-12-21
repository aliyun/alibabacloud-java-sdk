// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class GetExtensionRequest extends TeaModel {
    /**
     * <p>The unique code of the extension. You can obtain the code of a custom extension from PagingInfo.Extensions returned by ListExtensions.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>a12bc3456789426e9f013ab456789def</p>
     */
    @NameInMap("ExtensionCode")
    public String extensionCode;

    public static GetExtensionRequest build(java.util.Map<String, ?> map) throws Exception {
        GetExtensionRequest self = new GetExtensionRequest();
        return TeaModel.build(map, self);
    }

    public GetExtensionRequest setExtensionCode(String extensionCode) {
        this.extensionCode = extensionCode;
        return this;
    }
    public String getExtensionCode() {
        return this.extensionCode;
    }

}
